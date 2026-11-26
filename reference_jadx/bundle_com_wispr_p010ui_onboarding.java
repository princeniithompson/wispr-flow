
// ===== FILE: com/wispr/p010ui/onboarding/C2081x5acbad8d.java =====
package com.wispr.p010ui.onboarding;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import com.wispr.p010ui.extension.ContextExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityPermissionState$permissionState$1$1", m19201f = "OnboardingScreen.kt", m19202l = {848}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityPermissionState$permissionState$1$1 */
/* loaded from: classes3.dex */
public final class C2081x5acbad8d extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14387d;

    /* renamed from: e */
    public /* synthetic */ Object f14388e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14389i;

    /* renamed from: v */
    public final /* synthetic */ Context f14390v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityPermissionState$permissionState$1$1$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityPermissionState$permissionState$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14391d;

        /* renamed from: e */
        public final /* synthetic */ Context f14392e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14391d = rt4Var;
            this.f14392e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(nv0Var, this.f14391d, this.f14392e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14391d.setValue(Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(this.f14392e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2081x5acbad8d(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14389i = ec3Var;
        this.f14390v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        C2081x5acbad8d c2081x5acbad8d = new C2081x5acbad8d(this.f14389i, this.f14390v, nv0Var);
        c2081x5acbad8d.f14388e = obj;
        return c2081x5acbad8d;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2081x5acbad8d) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14388e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14387d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, rt4Var, this.f14390v);
            this.f14388e = null;
            this.f14387d = 1;
            if (AbstractC0517u.m1680a(this.f14389i, state, anonymousClass1, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/C2083x59319693.java =====
package com.wispr.p010ui.onboarding;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.bj4;
import p000.cj4;
import p000.ec3;
import p000.ls2;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "Ldj4;", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberLifecycleAwarePermissionState$permissionStatus$2$1", m19201f = "OnboardingScreen.kt", m19202l = {791}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.OnboardingScreenKt$rememberLifecycleAwarePermissionState$permissionStatus$2$1 */
/* loaded from: classes3.dex */
public final class C2083x59319693 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ Activity f14393A;

    /* renamed from: d */
    public int f14394d;

    /* renamed from: e */
    public /* synthetic */ Object f14395e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14396i;

    /* renamed from: v */
    public final /* synthetic */ Context f14397v;

    /* renamed from: w */
    public final /* synthetic */ String f14398w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberLifecycleAwarePermissionState$permissionStatus$2$1$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.OnboardingScreenKt$rememberLifecycleAwarePermissionState$permissionStatus$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14399d;

        /* renamed from: e */
        public final /* synthetic */ Context f14400e;

        /* renamed from: i */
        public final /* synthetic */ String f14401i;

        /* renamed from: v */
        public final /* synthetic */ Activity f14402v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(rt4 rt4Var, Context context, String str, Activity activity, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14399d = rt4Var;
            this.f14400e = context;
            this.f14401i = str;
            this.f14402v = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(this.f14399d, this.f14400e, this.f14401i, this.f14402v, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object bj4Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            Context context = this.f14400e;
            String str = this.f14401i;
            if (ls2.m16226i(context, str) == 0) {
                bj4Var = cj4.f8818a;
            } else {
                Activity activity = this.f14402v;
                bj4Var = new bj4(activity != null ? activity.shouldShowRequestPermissionRationale(str) : false);
            }
            this.f14399d.setValue(bj4Var);
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2083x59319693(ec3 ec3Var, Context context, String str, Activity activity, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14396i = ec3Var;
        this.f14397v = context;
        this.f14398w = str;
        this.f14393A = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        C2083x59319693 c2083x59319693 = new C2083x59319693(this.f14396i, this.f14397v, this.f14398w, this.f14393A, nv0Var);
        c2083x59319693.f14395e = obj;
        return c2083x59319693;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2083x59319693) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14395e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14394d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(rt4Var, this.f14397v, this.f14398w, this.f14393A, null);
            this.f14395e = null;
            this.f14394d = 1;
            if (AbstractC0517u.m1680a(this.f14396i, state, anonymousClass1, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/ComposableSingletons$OnboardingScreenKt.java =====
package com.wispr.p010ui.onboarding;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.nf4;
import p000.qj2;
import p000.xe4;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingScreenKt {
    public static final ComposableSingletons$OnboardingScreenKt INSTANCE = new ComposableSingletons$OnboardingScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$137545064 = new C0303a(false, 137545064, new xn0(26));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_137545064$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_arrow_back, gp0Var, 0), xe4.m20884w(gp0Var, C1966R.string.onboarding_work_answers_back), null, ColorKt.getNeutral900(), gp0Var, 8, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$137545064$ui() {
        return lambda$137545064;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/MayRequireLeavingApp.java =====
package com.wispr.p010ui.onboarding;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/MayRequireLeavingApp;", "", "needAllowingExplicitly", "", "requestedCount", "", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkBarReadyStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$RequestMicPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarReadyStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface MayRequireLeavingApp {
    boolean needAllowingExplicitly(int requestedCount);
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingBackAction.java =====
package com.wispr.p010ui.onboarding;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingBackAction;", "", "<init>", "(Ljava/lang/String;I)V", "AttributionBack", "ExitDialog", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingBackAction {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ OnboardingBackAction[] $VALUES;
    public static final OnboardingBackAction AttributionBack = new OnboardingBackAction("AttributionBack", 0);
    public static final OnboardingBackAction ExitDialog = new OnboardingBackAction("ExitDialog", 1);

    private static final /* synthetic */ OnboardingBackAction[] $values() {
        return new OnboardingBackAction[]{AttributionBack, ExitDialog};
    }

    static {
        OnboardingBackAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private OnboardingBackAction(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static OnboardingBackAction valueOf(String str) {
        return (OnboardingBackAction) Enum.valueOf(OnboardingBackAction.class, str);
    }

    public static OnboardingBackAction[] values() {
        return (OnboardingBackAction[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingContractKt.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.design.ColorKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3775uz;
import p000.b22;
import p000.ba4;
import p000.bj4;
import p000.cj4;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.dj4;
import p000.ej4;
import p000.ir5;
import p000.ra0;
import p000.v12;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006\u001a\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0006\u001a\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0006\u001a\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0006\u001a\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0006\u001a\u0019\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u0006\"\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, m14736d2 = {"Lcom/wispr/ui/onboarding/TiyRep;", "rep", "Lhi;", "buildRepTapMessage", "(Lcom/wispr/ui/onboarding/TiyRep;)Lhi;", "buildRepRecordingMessage", "()Lhi;", "buildTapOnceMessage", "buildRepProcessingMessage", "buildRepFailedMessage", "", "matched", "buildRepCompletedMessage", "(Lcom/wispr/ui/onboarding/TiyRep;Z)Lhi;", "", "requestedCount", "Ldj4;", "micPermissionStatus", "askedEnoughTimes", "(ILdj4;)Z", "buildTapFlowBubbleMessage", "buildOpenSettingsMicMessage", "buildTapOutsideTextboxMessage", "includeDontTapWarning", "buildPressAndHoldThenSpeakMessage", "(Z)Lhi;", "buildPushToTalkErrorMessage", "Lir5;", "normalSpanStyle", "Lir5;", "onboardingHintAccentSpanStyle", "tiyValueAccentSpanStyle", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingContractKt {
    private static final ir5 normalSpanStyle = new ir5(0, 0, b22.f7392L, (v12) null, (w12) null, (x02) null, (String) null, 0, (C3775uz) null, (w66) null, (wh3) null, 0, (d46) null, (ck5) null, 65531);
    private static final ir5 onboardingHintAccentSpanStyle;
    private static final ir5 tiyValueAccentSpanStyle;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    static {
        long wVividPurple = ColorKt.getWVividPurple();
        b22 b22Var = b22.f7394N;
        onboardingHintAccentSpanStyle = new ir5(wVividPurple, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65530);
        tiyValueAccentSpanStyle = new ir5(ColorKt.getTiyHighlightOrange(), 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65530);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean askedEnoughTimes(int i, dj4 dj4Var) {
        boolean z;
        if (!ej4.m10074a(dj4Var)) {
            if (Intrinsics.m14858c(dj4Var, cj4.f8818a)) {
                z = false;
            } else if (dj4Var instanceof bj4) {
                z = ((bj4) dj4Var).f7798a;
            } else {
                ra0.m18540d();
            }
            if (z || i > 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildOpenSettingsMicMessage() {
        C2317fi c2317fi = new C2317fi();
        ir5 ir5Var = normalSpanStyle;
        c2317fi.m10554h(ir5Var);
        c2317fi.m10549c("For Wispr Flow to work,\n");
        c2317fi.m10550d();
        c2317fi.m10554h(onboardingHintAccentSpanStyle);
        c2317fi.m10549c("Open Settings");
        c2317fi.m10550d();
        c2317fi.m10554h(ir5Var);
        c2317fi.m10549c(" to enable mic");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildPressAndHoldThenSpeakMessage(boolean z) {
        C2317fi c2317fi = new C2317fi();
        if (z) {
            c2317fi.m10549c("Don't Tap\n");
        }
        c2317fi.m10554h(onboardingHintAccentSpanStyle);
        c2317fi.m10549c("Press and hold,");
        c2317fi.m10550d();
        c2317fi.m10554h(normalSpanStyle);
        c2317fi.m10549c(" and then speak");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }

    public static /* synthetic */ C2443hi buildPressAndHoldThenSpeakMessage$default(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return buildPressAndHoldThenSpeakMessage(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildPushToTalkErrorMessage() {
        C2317fi c2317fi = new C2317fi();
        c2317fi.m10549c("Sorry, couldn't hear you.\n");
        c2317fi.m10554h(onboardingHintAccentSpanStyle);
        c2317fi.m10549c("Press and hold");
        c2317fi.m10550d();
        c2317fi.m10554h(normalSpanStyle);
        c2317fi.m10549c(" to speak");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildRepCompletedMessage(TiyRep tiyRep, boolean z) {
        C2317fi c2317fi = new C2317fi();
        if (z) {
            int i = WhenMappings.$EnumSwitchMapping$0[tiyRep.ordinal()];
            if (i == 1) {
                ir5 ir5Var = normalSpanStyle;
                c2317fi.m10554h(ir5Var);
                c2317fi.m10549c("Well done, Flow ");
                c2317fi.m10550d();
                c2317fi.m10554h(tiyValueAccentSpanStyle);
                c2317fi.m10549c("formats");
                c2317fi.m10550d();
                c2317fi.m10554h(ir5Var);
                c2317fi.m10549c(" your emails");
                c2317fi.m10550d();
            } else {
                if (i != 2) {
                    ra0.m18540d();
                    return null;
                }
                ir5 ir5Var2 = normalSpanStyle;
                c2317fi.m10554h(ir5Var2);
                c2317fi.m10549c("Great, Flow can ");
                c2317fi.m10550d();
                c2317fi.m10554h(tiyValueAccentSpanStyle);
                c2317fi.m10549c("make a list");
                c2317fi.m10550d();
                c2317fi.m10554h(ir5Var2);
                c2317fi.m10549c(" for you!");
                c2317fi.m10550d();
            }
        } else {
            c2317fi.m10554h(normalSpanStyle);
            c2317fi.m10549c("Flow formats your text");
            c2317fi.m10550d();
        }
        return c2317fi.m10555i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildRepFailedMessage() {
        StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
        ArrayList m11493o = AbstractC2387g.m11493o();
        String m9164n = db0.m9164n(sb, "Sorry, couldn't hear you.\nTap again to speak!");
        ArrayList arrayList = new ArrayList(m11493o.size());
        int size = m11493o.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
        }
        return new C2443hi(m9164n, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildRepProcessingMessage() {
        C2317fi c2317fi = new C2317fi();
        c2317fi.m10554h(new ir5(ColorKt.getNeutral500(), ba4.m2351j(20), b22.f7395O, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65528));
        c2317fi.m10549c("Thinking...");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildRepRecordingMessage() {
        StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
        ArrayList m11493o = AbstractC2387g.m11493o();
        String m9164n = db0.m9164n(sb, "Say something!");
        ArrayList arrayList = new ArrayList(m11493o.size());
        int size = m11493o.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
        }
        return new C2443hi(m9164n, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildRepTapMessage(TiyRep tiyRep) {
        C2317fi c2317fi = new C2317fi();
        int i = WhenMappings.$EnumSwitchMapping$0[tiyRep.ordinal()];
        if (i == 1) {
            c2317fi.m10554h(normalSpanStyle);
            c2317fi.m10549c("Now try writing ");
            c2317fi.m10550d();
            c2317fi.m10554h(tiyValueAccentSpanStyle);
            c2317fi.m10549c("an email");
            c2317fi.m10550d();
        } else {
            if (i != 2) {
                ra0.m18540d();
                return null;
            }
            c2317fi.m10554h(normalSpanStyle);
            c2317fi.m10549c("Try writing ");
            c2317fi.m10550d();
            c2317fi.m10554h(tiyValueAccentSpanStyle);
            c2317fi.m10549c("a to-do list");
            c2317fi.m10550d();
        }
        return c2317fi.m10555i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildTapFlowBubbleMessage() {
        C2317fi c2317fi = new C2317fi();
        c2317fi.m10554h(onboardingHintAccentSpanStyle);
        c2317fi.m10549c("Tap");
        c2317fi.m10550d();
        c2317fi.m10554h(normalSpanStyle);
        c2317fi.m10549c(" the flow bubble");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }

    public static final C2443hi buildTapOnceMessage() {
        StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
        ArrayList m11493o = AbstractC2387g.m11493o();
        String m9164n = db0.m9164n(sb, "Tap once you're done");
        ArrayList arrayList = new ArrayList(m11493o.size());
        int size = m11493o.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
        }
        return new C2443hi(m9164n, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildTapOutsideTextboxMessage() {
        C2317fi c2317fi = new C2317fi();
        ir5 ir5Var = normalSpanStyle;
        c2317fi.m10554h(ir5Var);
        c2317fi.m10549c("Great! Now ");
        c2317fi.m10550d();
        c2317fi.m10554h(onboardingHintAccentSpanStyle);
        c2317fi.m10549c("tap outside");
        c2317fi.m10550d();
        c2317fi.m10554h(ir5Var);
        c2317fi.m10549c(" of the textbox");
        c2317fi.m10550d();
        return c2317fi.m10555i();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$1$1$1$1.java =====
package com.wispr.p010ui.onboarding;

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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$1$1$1$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ VoiceRecorder f14369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$1$1$1$1(VoiceRecorder voiceRecorder, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14369d = voiceRecorder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$1$1$1$1(this.f14369d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$1$1$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        VoiceRecorder.stopRecording$default(this.f14369d, null, 1, null);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$17$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.BatteryScreenVariant;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$17$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$17$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14370d;

    /* renamed from: e */
    public final /* synthetic */ BatteryScreenVariant f14371e;

    /* renamed from: i */
    public final /* synthetic */ String f14372i;

    /* renamed from: v */
    public final /* synthetic */ String f14373v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$17$1(OnboardingViewModel onboardingViewModel, BatteryScreenVariant batteryScreenVariant, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14370d = onboardingViewModel;
        this.f14371e = batteryScreenVariant;
        this.f14372i = str;
        this.f14373v = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$17$1(this.f14370d, this.f14371e, this.f14372i, this.f14373v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$17$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14370d.captureBatteryScreenVariantAssignedOnce(this.f14371e, this.f14372i, this.f14373v);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$20$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$20$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$20$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14374d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$20$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14374d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$20$1(this.f14374d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$20$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14374d.onNotificationsPermissionResolved();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$21$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$21$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$21$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$21$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14375d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$21$1(this.f14375d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$21$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14375d.onWorkQuestionShown();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$22$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.onboarding.work.OnboardingRole;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$22$1 extends FunctionReferenceImpl implements Function1<OnboardingRole, Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$22$1(OnboardingViewModel onboardingViewModel) {
        super(1, onboardingViewModel, OnboardingViewModel.class, "onRoleSelected", "onRoleSelected(Lcom/wispr/ui/onboarding/work/OnboardingRole;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnboardingRole onboardingRole = (OnboardingRole) obj;
        onboardingRole.getClass();
        ((OnboardingViewModel) this.receiver).onRoleSelected(onboardingRole);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$23$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.onboarding.work.OnboardingRoleType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$23$1 extends FunctionReferenceImpl implements Function1<OnboardingRoleType, Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$23$1(OnboardingViewModel onboardingViewModel) {
        super(1, onboardingViewModel, OnboardingViewModel.class, "onRoleTypeSelected", "onRoleTypeSelected(Lcom/wispr/ui/onboarding/work/OnboardingRoleType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnboardingRoleType onboardingRoleType = (OnboardingRoleType) obj;
        onboardingRoleType.getClass();
        ((OnboardingViewModel) this.receiver).onRoleTypeSelected(onboardingRoleType);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$24$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$24$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$24$1(OnboardingViewModel onboardingViewModel) {
        super(1, onboardingViewModel, OnboardingViewModel.class, "onOtherRoleTextChanged", "onOtherRoleTextChanged(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((OnboardingViewModel) this.receiver).onOtherRoleTextChanged(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$25$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$25$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$25$1(OnboardingViewModel onboardingViewModel) {
        super(0, onboardingViewModel, OnboardingViewModel.class, "onAboutYourselfNext", "onAboutYourselfNext()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((OnboardingViewModel) this.receiver).onAboutYourselfNext();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$26$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$26$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$26$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$26$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14376d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$26$1(this.f14376d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$26$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14376d.onWorkQuestionShown();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$27$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.onboarding.work.WorkEnvironment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$27$1 extends FunctionReferenceImpl implements Function1<WorkEnvironment, Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$27$1(OnboardingViewModel onboardingViewModel) {
        super(1, onboardingViewModel, OnboardingViewModel.class, "onWorkEnvironmentSelected", "onWorkEnvironmentSelected(Lcom/wispr/ui/onboarding/work/WorkEnvironment;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WorkEnvironment workEnvironment = (WorkEnvironment) obj;
        workEnvironment.getClass();
        ((OnboardingViewModel) this.receiver).onWorkEnvironmentSelected(workEnvironment);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$28$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$28$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public OnboardingScreenKt$OnboardingScreen$10$2$28$1(OnboardingViewModel onboardingViewModel) {
        super(0, onboardingViewModel, OnboardingViewModel.class, "onWorkEnvironmentNext", "onWorkEnvironmentNext()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((OnboardingViewModel) this.receiver).onWorkEnvironmentNext();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$29$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$29$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$29$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$29$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14377d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$29$1(this.f14377d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$29$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14377d.onAttributionShown();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$32$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$32$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$32$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$32$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14378d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$32$1(this.f14378d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$32$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14378d.onAttributionShown();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$4$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.analytics.MultivariateArm;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$10$2$4$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$10$2$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f14379d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14380e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14381i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$10$2$4$1(boolean z, OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14379d = z;
        this.f14380e = onboardingViewModel;
        this.f14381i = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$10$2$4$1(this.f14379d, this.f14380e, this.f14381i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$10$2$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MultivariateArm OnboardingScreen$lambda$18$2$6;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (this.f14379d) {
            OnboardingScreen$lambda$18$2$6 = OnboardingScreenKt.OnboardingScreen$lambda$18$2$6(this.f14381i);
            this.f14380e.exposeLanguageSuggestionsArm(OnboardingScreen$lambda$18$2$6);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$10$2$5$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.language.Language;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.v52;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingScreenKt$OnboardingScreen$10$2$5$1 extends FunctionReferenceImpl implements v52 {
    public OnboardingScreenKt$OnboardingScreen$10$2$5$1(OnboardingViewModel onboardingViewModel) {
        super(4, onboardingViewModel, OnboardingViewModel.class, "onLanguageSelectionChanged", "onLanguageSelectionChanged(Lcom/wispr/shared/language/Language;ZLcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;Ljava/lang/String;)V", 0);
    }

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Language language = (Language) obj;
        AnalyticsEvent.LanguageAnalyticsEvent.Source source = (AnalyticsEvent.LanguageAnalyticsEvent.Source) obj3;
        language.getClass();
        source.getClass();
        ((OnboardingViewModel) this.receiver).onLanguageSelectionChanged(language, ((Boolean) obj2).booleanValue(), source, (String) obj4);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$11$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$11$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14382d;

    /* renamed from: e */
    public final /* synthetic */ Function0 f14383e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$11$1(OnboardingViewModel onboardingViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14382d = onboardingViewModel;
        this.f14383e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$11$1(this.f14382d, this.f14383e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$11$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14382d.getFlowBubbleUseCase().reinitialize();
        this.f14383e.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$OnboardingScreen$9$1.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.aj4;
import p000.cj4;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$9$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$OnboardingScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ uy3 f14384d;

    /* renamed from: e */
    public final /* synthetic */ aj4 f14385e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14386i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$OnboardingScreen$9$1(uy3 uy3Var, aj4 aj4Var, OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14384d = uy3Var;
        this.f14385e = aj4Var;
        this.f14386i = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingScreenKt$OnboardingScreen$9$1(this.f14384d, this.f14385e, this.f14386i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$OnboardingScreen$9$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        uy3 uy3Var = this.f14384d;
        z = OnboardingScreenKt.tooManyMicRequests(uy3Var.getValue());
        if (z) {
            aj4 aj4Var = this.f14385e;
            if ((aj4Var.getStatus() instanceof cj4) && (uy3Var.getValue() instanceof OnboardingStep.PushToTalkTutorialStep)) {
                FlowLoggerKt.logd("OnboardingScreen", "#onboarding step -> moving back to active");
                this.f14386i.micPermissionGrantedAfterDenials(true, aj4Var.getStatus());
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt$rememberOverlayPermissionState$1$1.java =====
package com.wispr.p010ui.onboarding;

import android.content.Context;
import android.provider.Settings;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberOverlayPermissionState$1$1", m19201f = "OnboardingScreen.kt", m19202l = {766}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt$rememberOverlayPermissionState$1$1 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14403d;

    /* renamed from: e */
    public /* synthetic */ Object f14404e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14405i;

    /* renamed from: v */
    public final /* synthetic */ Context f14406v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.OnboardingScreenKt$rememberOverlayPermissionState$1$1$1", m19201f = "OnboardingScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.OnboardingScreenKt$rememberOverlayPermissionState$1$1$1 */
    final class C20841 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14407d;

        /* renamed from: e */
        public final /* synthetic */ Context f14408e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20841(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14407d = rt4Var;
            this.f14408e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C20841(nv0Var, this.f14407d, this.f14408e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20841) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14407d.setValue(Boolean.valueOf(Settings.canDrawOverlays(this.f14408e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingScreenKt$rememberOverlayPermissionState$1$1(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14405i = ec3Var;
        this.f14406v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        OnboardingScreenKt$rememberOverlayPermissionState$1$1 onboardingScreenKt$rememberOverlayPermissionState$1$1 = new OnboardingScreenKt$rememberOverlayPermissionState$1$1(this.f14405i, this.f14406v, nv0Var);
        onboardingScreenKt$rememberOverlayPermissionState$1$1.f14404e = obj;
        return onboardingScreenKt$rememberOverlayPermissionState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingScreenKt$rememberOverlayPermissionState$1$1) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14404e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14403d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            C20841 c20841 = new C20841(null, rt4Var, this.f14406v);
            this.f14404e = null;
            this.f14403d = 1;
            if (AbstractC0517u.m1680a(this.f14405i, state, c20841, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingScreenKt.java =====
package com.wispr.p010ui.onboarding;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.Lifecycle;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.analytics.MultivariateArm;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.DpSize;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.composable.UserPrivacyPreferences;
import com.wispr.p010ui.onboarding.interactor.LanguageStepSubmission;
import com.wispr.p010ui.onboarding.viewmodel.BatteryScreenVariant;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.shared.language.Language;
import com.wispr.transcription.VoiceRecorder;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.C0673c8;
import p000.C2477ig;
import p000.C3187j7;
import p000.C3226k8;
import p000.C3385l5;
import p000.C3667s6;
import p000.ae1;
import p000.aj4;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.be1;
import p000.bj4;
import p000.c86;
import p000.cj4;
import p000.dd0;
import p000.dj4;
import p000.dt1;
import p000.e34;
import p000.ec3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ih3;
import p000.l74;
import p000.ls2;
import p000.oh3;
import p000.qa7;
import p000.qn3;
import p000.r74;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.tm0;
import p000.uy3;
import p000.vd3;
import p000.vo0;
import p000.vy4;
import p000.x40;
import p000.xk3;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ae\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0019*\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u000bH\u0003¢\u0006\u0004\b#\u0010$\u001a7\u0010'\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020&2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010+\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020&H\u0003¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0003H\u0003¢\u0006\u0004\b-\u0010\u0011¨\u00069²\u0006\u000e\u0010.\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\f\u00100\u001a\u00020/8\nX\u008a\u0084\u0002²\u0006\u0012\u00103\u001a\b\u0012\u0004\u0012\u000202018\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u0002048\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onOnboardingStarted", "onSetupComplete", "onAccessibilitySettingsOpened", "onStartBatteryMonitor", "onStopBatteryMonitor", "OnboardingScreen", "(Lav3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", AudioSharingTelemetry.Content.TEXT, "onClick", "BorderlessButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "SkipBorderlessButtonPreview", "(Lyo0;I)V", "Lcom/wispr/ui/onboarding/OnboardingStep;", "Lcom/wispr/ui/onboarding/OnboardingBackAction;", "backAction", "(Lcom/wispr/ui/onboarding/OnboardingStep;)Lcom/wispr/ui/onboarding/OnboardingBackAction;", "", "showsBackArrow", "(Lcom/wispr/ui/onboarding/OnboardingStep;)Z", "OnboardingStep", "tooManyMicRequests", "(Ljava/lang/Object;)Z", "Lec3;", "lifecycleOwner", "Lzt5;", "rememberOverlayPermissionState", "(Lec3;Lyo0;I)Lzt5;", "permission", "Laj4;", "rememberLifecycleAwarePermissionState", "(Ljava/lang/String;Lyo0;I)Laj4;", "onSettingsClosed", "Lkotlin/Pair;", "rememberAccessibilityPermissionState", "(Lkotlin/jvm/functions/Function0;Lyo0;II)Lkotlin/Pair;", "rememberAccessibilityShortcutEnabledState", "(Lyo0;I)Lzt5;", "rememberNotificationPermissionState", "(Lyo0;I)Lkotlin/Pair;", "OnboardingScreenPreview", "showExitDialog", "", "onboardingProgress", "", "Lcom/wispr/shared/language/Language;", "savedLanguages", "Lcom/wispr/analytics/MultivariateArm;", "languageSuggestionsArm", "hasStartedBatteryMonitor", "Ldj4;", "permissionStatus", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingScreenKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OnboardingBackAction.values().length];
            try {
                iArr[OnboardingBackAction.AttributionBack.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingBackAction.ExitDialog.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BatteryScreenVariant.values().length];
            try {
                iArr2[BatteryScreenVariant.Test.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[BatteryScreenVariant.Control.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final void BorderlessButton(String str, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        str.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1455174892);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        int i4 = i2;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 19) != 18)) {
            DpSize dpSize = DpSize.INSTANCE;
            av3 m482d = AbstractC0074e.m482d(qa7.m18208R(xu3.f42743d, dpSize.m22715getSmallD9Ej5fM() + dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM()), true, null, null, function0, 14);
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
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, new c86(dd0.m9307f(4280097568L), ba4.m2351j(14), new b22(RCHTTPStatusCodes.BAD_REQUEST), null, 0L, 0, 0, ba4.m2351j(21), 16646136), gp0Var2, i4 & 14, 0, 131070);
            gp0Var = gp0Var2;
            i3 = 1;
            gp0Var.m11854q(true);
        } else {
            gp0Var = gp0Var2;
            i3 = 1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3667s6 c3667s6 = new C3667s6(i3);
            c3667s6.f37219e = str;
            c3667s6.f37220i = function0;
            c3667s6.f37221v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3667s6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderlessButton$lambda$1(String str, Function0 function0, int i, yo0 yo0Var, int i2) {
        BorderlessButton(str, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void OnboardingScreen(p000.av3 r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, p000.yo0 r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 4125
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.p010ui.onboarding.OnboardingScreenKt.OnboardingScreen(av3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, yo0, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$10$0(zt5 zt5Var, OnboardingViewModel onboardingViewModel, uy3 uy3Var) {
        int i = WhenMappings.$EnumSwitchMapping$0[backAction((OnboardingStep) zt5Var.getValue()).ordinal()];
        if (i == 1) {
            onboardingViewModel.onAttributionBack();
        } else {
            if (i != 2) {
                ra0.m18540d();
                return null;
            }
            OnboardingScreen$lambda$7(uy3Var, true);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$11$0(uy3 uy3Var) {
        OnboardingScreen$lambda$7(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$12$0(Function1 function1, Activity activity, uy3 uy3Var) {
        OnboardingScreen$lambda$7(uy3Var, false);
        function1.invoke("exit_setup");
        if (activity != null) {
            activity.moveTaskToBack(true);
        }
        return Unit.f27308a;
    }

    private static final float OnboardingScreen$lambda$13(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 OnboardingScreen$lambda$15$0(final VoiceRecorder voiceRecorder, be1 be1Var) {
        be1Var.getClass();
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$lambda$15$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                if (VoiceRecorder.this.getIsRecording()) {
                    VoiceRecorder.stopRecording$default(VoiceRecorder.this, null, 1, null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$16$0(aj4 aj4Var) {
        aj4Var.launchPermissionRequest();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$1$0$0(VoiceRecorder voiceRecorder, CoroutineScope coroutineScope, OnboardingViewModel onboardingViewModel, OnboardingStep.TiyValueRepStep tiyValueRepStep) {
        if (voiceRecorder.getIsRecording()) {
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            BuildersKt.m15240d(coroutineScope, DefaultIoScheduler.f29260e.plus(NonCancellable.f28653d), null, new OnboardingScreenKt$OnboardingScreen$10$1$1$1$1(voiceRecorder, null), 2);
        }
        onboardingViewModel.skipRep(tiyValueRepStep.getRep());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$0$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onEducateVisibilityCompleted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$1$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onEducateBubbleIntroCompleted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$10$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.finishAllSet();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$11$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onEducationAboutPermissionsCompleted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$12$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onDisplayPermissionGranted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$13$0(OnboardingViewModel onboardingViewModel, UserPrivacyPreferences userPrivacyPreferences) {
        userPrivacyPreferences.getClass();
        onboardingViewModel.onPrivacyNoticeAcknowledged(userPrivacyPreferences.isHelpUsImproveOn(), userPrivacyPreferences.isPrivacyModeOn());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$14$0(OnboardingViewModel onboardingViewModel, Function0 function0) {
        if (onboardingViewModel.getHasAgreedToAccessibilityLegal()) {
            function0.invoke();
        } else {
            onboardingViewModel.onRequestAccessibilityOpenSettings();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$15$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAccessibilityShortcutError();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$16$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAccessibilityPermissionGranted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$17$0(OnboardingViewModel onboardingViewModel, Function0 function0) {
        onboardingViewModel.onAccessibilityLegalAgree();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$18$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAccessibilityLegalDisagree();
        return Unit.f27308a;
    }

    private static final boolean OnboardingScreen$lambda$18$2$19(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$2$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onEducateWhatIsFlowCompleted();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$20$0(Function0 function0, OnboardingViewModel onboardingViewModel, String str) {
        function0.invoke();
        onboardingViewModel.onBatteryMonitorStarted(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 OnboardingScreen$lambda$18$2$21$0(final Function1 function1, be1 be1Var) {
        be1Var.getClass();
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$lambda$18$2$21$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                Function1.this.invoke("dispose");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$26$0(Function1 function1) {
        function1.invoke("rearm");
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$27$0(Function1 function1, OnboardingViewModel onboardingViewModel) {
        function1.invoke("granted");
        onboardingViewModel.onBackgroundPermissionResolved();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$28$0(Function1 function1, OnboardingViewModel onboardingViewModel) {
        function1.invoke("skip");
        onboardingViewModel.onBackgroundPermissionResolved();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$29$0(OnboardingViewModel onboardingViewModel, Function0 function0) {
        onboardingViewModel.recordNotificationCTA("allow");
        function0.invoke();
        return Unit.f27308a;
    }

    private static final List<Language> OnboardingScreen$lambda$18$2$3(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$30$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.recordNotificationCTA("skip");
        onboardingViewModel.onNotificationsPermissionResolved();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$41$0(OnboardingViewModel onboardingViewModel, AttributionItem attributionItem) {
        attributionItem.getClass();
        onboardingViewModel.onAttributionPrimarySelected(attributionItem);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$42$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAttributionPrimaryNext();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$45$0(OnboardingViewModel onboardingViewModel, String str) {
        str.getClass();
        onboardingViewModel.onAttributionSecondarySelected(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$46$0(OnboardingViewModel onboardingViewModel, String str) {
        str.getClass();
        onboardingViewModel.onAttributionSecondaryFreeTextChanged(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$47$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAttributionSecondaryNext();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$48$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAttributionBack();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$49$0(OnboardingViewModel onboardingViewModel, String str) {
        str.getClass();
        onboardingViewModel.onAttributionSecondarySelected(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$50$0(OnboardingViewModel onboardingViewModel, String str) {
        str.getClass();
        onboardingViewModel.onAttributionSecondaryFreeTextChanged(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$51$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAttributionSecondaryNext();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$52$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.onAttributionBack();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$53$0(OnboardingViewModel onboardingViewModel, Function0 function0) {
        onboardingViewModel.getFlowBubbleUseCase().destroy();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultivariateArm OnboardingScreen$lambda$18$2$6(zt5 zt5Var) {
        return (MultivariateArm) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$18$2$9$0(OnboardingViewModel onboardingViewModel, String str, LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        onboardingViewModel.onLanguageSetupComplete(languageStepSubmission, str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$20(av3 av3Var, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingScreen(av3Var, function0, function02, function03, function04, function05, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 OnboardingScreen$lambda$3$0(Activity activity, final boolean z, be1 be1Var) {
        WindowManager.LayoutParams attributes;
        be1Var.getClass();
        final Integer num = null;
        final Window window = activity != null ? activity.getWindow() : null;
        if (window != null && (attributes = window.getAttributes()) != null) {
            num = Integer.valueOf(attributes.softInputMode);
        }
        if (z && window != null && num != null) {
            window.setSoftInputMode((num.intValue() & (-241)) | 16);
        }
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$lambda$3$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                Window window2;
                Integer num2;
                if (!z || (window2 = window) == null || (num2 = num) == null) {
                    return;
                }
                window2.setSoftInputMode(num2.intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 OnboardingScreen$lambda$4$0(be1 be1Var) {
        be1Var.getClass();
        BubbleEligibilityGate.INSTANCE.onOnboardingSessionStarted();
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$OnboardingScreen$lambda$4$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                BubbleEligibilityGate.INSTANCE.onOnboardingSessionEnded();
            }
        };
    }

    private static final boolean OnboardingScreen$lambda$6(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void OnboardingScreen$lambda$7(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$9$0(OnboardingViewModel onboardingViewModel, Function0 function0, String str, String str2) {
        str2.getClass();
        if (((Boolean) onboardingViewModel.getHasStartedBatteryMonitor().getValue()).booleanValue()) {
            function0.invoke();
            onboardingViewModel.onBatteryMonitorStopped(str, str2);
        }
        return Unit.f27308a;
    }

    private static final void OnboardingScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-293148631);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new e34(27);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new e34(28);
                gp0Var.m11851o0(m11815Q2);
            }
            OnboardingScreen(null, function0, (Function0) m11815Q2, null, null, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(8);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreenPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        OnboardingScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SkipBorderlessButtonPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(298579448);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(22);
                gp0Var.m11851o0(m11815Q);
            }
            BorderlessButton("Skip", (Function0) m11815Q, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(9);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkipBorderlessButtonPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        SkipBorderlessButtonPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final OnboardingBackAction backAction(OnboardingStep onboardingStep) {
        onboardingStep.getClass();
        return onboardingStep instanceof OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep ? OnboardingBackAction.AttributionBack : OnboardingBackAction.ExitDialog;
    }

    public static final Pair<zt5, Function0<Unit>> rememberAccessibilityPermissionState(Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3 = 1;
        int i4 = i2 & 1;
        Object obj = xo0.f42596a;
        if (i4 != 0) {
            gp0 gp0Var = (gp0) yo0Var;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == obj) {
                m11815Q = new e34(24);
                gp0Var.m11851o0(m11815Q);
            }
            function0 = (Function0) m11815Q;
        }
        gp0 gp0Var2 = (gp0) yo0Var;
        Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var2.m11840j(oh3.f33445a);
        Boolean valueOf = Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(context));
        boolean m11836h = gp0Var2.m11836h(ec3Var) | gp0Var2.m11836h(context);
        Object m11815Q2 = gp0Var2.m11815Q();
        if (m11836h || m11815Q2 == obj) {
            m11815Q2 = new C2081x5acbad8d(ec3Var, context, null);
            gp0Var2.m11851o0(m11815Q2);
        }
        uy3 m987i = AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q2, gp0Var2, 0);
        C3226k8 c3226k8 = new C3226k8(3);
        boolean z = (((i & 14) ^ 6) > 4 && gp0Var2.m11832f(function0)) || (i & 6) == 4;
        Object m11815Q3 = gp0Var2.m11815Q();
        Object obj2 = m11815Q3;
        if (z || m11815Q3 == obj) {
            C3187j7 c3187j7 = new C3187j7(8);
            c3187j7.f25482e = function0;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(c3187j7);
            obj2 = c3187j7;
        }
        xk3 m20327y = vy4.m20327y(c3226k8, (Function1) obj2, gp0Var2, 0);
        boolean m11836h2 = gp0Var2.m11836h(m20327y);
        Object m11815Q4 = gp0Var2.m11815Q();
        Object obj3 = m11815Q4;
        if (m11836h2 || m11815Q4 == obj) {
            dt1 dt1Var = new dt1(i3);
            dt1Var.f16268e = m20327y;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(dt1Var);
            obj3 = dt1Var;
        }
        return new Pair<>(m987i, (Function0) obj3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAccessibilityPermissionState$lambda$2$0(Function0 function0, C0673c8 c0673c8) {
        c0673c8.getClass();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAccessibilityPermissionState$lambda$3$0(xk3 xk3Var) {
        xk3Var.mo11991a(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        return Unit.f27308a;
    }

    public static final zt5 rememberAccessibilityShortcutEnabledState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Object m11815Q = gp0Var.m11815Q();
        tf6 tf6Var = xo0.f42596a;
        if (m11815Q == tf6Var) {
            m11815Q = AbstractC0302h.m985g(Boolean.valueOf(ContextExtensionKt.isAccessibilityShortcutEnabled(context)));
            gp0Var.m11851o0(m11815Q);
        }
        uy3 uy3Var = (uy3) m11815Q;
        boolean m11836h = gp0Var.m11836h(context);
        Object m11815Q2 = gp0Var.m11815Q();
        Object obj = m11815Q2;
        if (m11836h || m11815Q2 == tf6Var) {
            vd3 vd3Var = new vd3(8);
            vd3Var.f40299e = context;
            vd3Var.f40300i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(vd3Var);
            obj = vd3Var;
        }
        tj1.m19488b(context, (Function1) obj, gp0Var);
        boolean m11836h2 = gp0Var.m11836h(context) | gp0Var.m11836h(ec3Var);
        Object m11815Q3 = gp0Var.m11815Q();
        Object obj2 = m11815Q3;
        if (m11836h2 || m11815Q3 == tf6Var) {
            C3385l5 c3385l5 = new C3385l5(27);
            c3385l5.f29830e = ec3Var;
            c3385l5.f29831i = uy3Var;
            c3385l5.f29832v = context;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3385l5);
            obj2 = c3385l5;
        }
        tj1.m19488b(ec3Var, (Function1) obj2, gp0Var);
        return uy3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.ContentObserver, com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityShortcutEnabledState$1$1$observer$1] */
    public static final ae1 rememberAccessibilityShortcutEnabledState$lambda$1$0(final Context context, final uy3 uy3Var, be1 be1Var) {
        be1Var.getClass();
        final Handler handler = new Handler(Looper.getMainLooper());
        final ?? r0 = new ContentObserver(handler) { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityShortcutEnabledState$1$1$observer$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri) {
                super.onChange(selfChange, uri);
                uy3Var.setValue(Boolean.valueOf(ContextExtensionKt.isAccessibilityShortcutEnabled(context)));
            }
        };
        Iterator it = C3246b.m14801j(Settings.Secure.getUriFor("accessibility_shortcut_target_service"), Settings.Secure.getUriFor("accessibility_button_targets")).iterator();
        while (it.hasNext()) {
            context.getContentResolver().registerContentObserver((Uri) it.next(), false, r0);
        }
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityShortcutEnabledState$lambda$1$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                context.getContentResolver().unregisterContentObserver(r0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 rememberAccessibilityShortcutEnabledState$lambda$2$0(final ec3 ec3Var, uy3 uy3Var, Context context, be1 be1Var) {
        be1Var.getClass();
        final tm0 tm0Var = new tm0(2);
        tm0Var.f38694e = uy3Var;
        tm0Var.f38695i = context;
        VarHandle.storeStoreFence();
        ec3Var.getLifecycle().addObserver(tm0Var);
        return new ae1() { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$rememberAccessibilityShortcutEnabledState$lambda$2$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                ec3.this.getLifecycle().removeObserver(tm0Var);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberAccessibilityShortcutEnabledState$lambda$2$0$0(uy3 uy3Var, Context context, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_RESUME) {
            uy3Var.setValue(Boolean.valueOf(ContextExtensionKt.isAccessibilityShortcutEnabled(context)));
        }
    }

    private static final aj4 rememberLifecycleAwarePermissionState(String str, yo0 yo0Var, int i) {
        Object c2083x59319693;
        final String str2;
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Activity activity = (Activity) gp0Var.m11840j(ih3.f21578a);
        Object bj4Var = ls2.m16226i(context, str) == 0 ? cj4.f8818a : new bj4(false);
        int i2 = (i & 14) ^ 6;
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context) | ((i2 > 4 && gp0Var.m11832f(str)) || (i & 6) == 4) | gp0Var.m11836h(activity);
        Object m11815Q = gp0Var.m11815Q();
        tf6 tf6Var = xo0.f42596a;
        if (m11836h || m11815Q == tf6Var) {
            str2 = str;
            c2083x59319693 = new C2083x59319693(ec3Var, context, str2, activity, null);
            gp0Var.m11851o0(c2083x59319693);
        } else {
            c2083x59319693 = m11815Q;
            str2 = str;
        }
        final uy3 m987i = AbstractC0302h.m987i(bj4Var, ec3Var, (Function2) c2083x59319693, gp0Var, 0);
        C3226k8 c3226k8 = new C3226k8(r7);
        Object m11815Q2 = gp0Var.m11815Q();
        if (m11815Q2 == tf6Var) {
            m11815Q2 = new r74(2);
            gp0Var.m11851o0(m11815Q2);
        }
        final xk3 m20327y = vy4.m20327y(c3226k8, (Function1) m11815Q2, gp0Var, 48);
        r7 = (i2 > 4 && gp0Var.m11832f(str2)) || (i & 6) == 4;
        Object m11815Q3 = gp0Var.m11815Q();
        if (r7 || m11815Q3 == tf6Var) {
            m11815Q3 = new aj4(str2, m987i, m20327y) { // from class: com.wispr.ui.onboarding.OnboardingScreenKt$rememberLifecycleAwarePermissionState$1$1
                final /* synthetic */ xk3 $launcher;
                final /* synthetic */ String $permission;
                final /* synthetic */ zt5 $permissionStatus$delegate;
                private final String permission;

                {
                    this.$permission = str2;
                    this.$permissionStatus$delegate = m987i;
                    this.$launcher = m20327y;
                    this.permission = str2;
                }

                public String getPermission() {
                    return this.permission;
                }

                @Override // p000.aj4
                public dj4 getStatus() {
                    dj4 rememberLifecycleAwarePermissionState$lambda$1;
                    rememberLifecycleAwarePermissionState$lambda$1 = OnboardingScreenKt.rememberLifecycleAwarePermissionState$lambda$1(this.$permissionStatus$delegate);
                    return rememberLifecycleAwarePermissionState$lambda$1;
                }

                @Override // p000.aj4
                public void launchPermissionRequest() {
                    this.$launcher.mo11991a(this.$permission);
                }
            };
            gp0Var.m11851o0(m11815Q3);
        }
        return (OnboardingScreenKt$rememberLifecycleAwarePermissionState$1$1) m11815Q3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dj4 rememberLifecycleAwarePermissionState$lambda$1(zt5 zt5Var) {
        return (dj4) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberLifecycleAwarePermissionState$lambda$2$0(boolean z) {
        return Unit.f27308a;
    }

    private static final Pair<zt5, Function0<Unit>> rememberNotificationPermissionState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11831e0(-453700502);
        gp0Var.m11831e0(70813304);
        boolean z = false;
        gp0Var.m11854q(false);
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        Object m11815Q = gp0Var.m11815Q();
        tf6 tf6Var = xo0.f42596a;
        if (m11815Q == tf6Var) {
            m11815Q = AbstractC0302h.m985g(Boolean.valueOf(ls2.m16226i(context, "android.permission.POST_NOTIFICATIONS") == 0));
            gp0Var.m11851o0(m11815Q);
        }
        uy3 uy3Var = (uy3) m11815Q;
        C3226k8 c3226k8 = new C3226k8(z);
        Object m11815Q2 = gp0Var.m11815Q();
        Object obj = m11815Q2;
        if (m11815Q2 == tf6Var) {
            C2477ig c2477ig = new C2477ig(12);
            c2477ig.f21557e = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2477ig);
            obj = c2477ig;
        }
        xk3 m20327y = vy4.m20327y(c3226k8, (Function1) obj, gp0Var, 48);
        boolean m11836h = gp0Var.m11836h(m20327y);
        Object m11815Q3 = gp0Var.m11815Q();
        Object obj2 = m11815Q3;
        if (m11836h || m11815Q3 == tf6Var) {
            dt1 dt1Var = new dt1(2);
            dt1Var.f16268e = m20327y;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(dt1Var);
            obj2 = dt1Var;
        }
        Pair<zt5, Function0<Unit>> pair = new Pair<>(uy3Var, (Function0) obj2);
        gp0Var.m11854q(false);
        return pair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberNotificationPermissionState$lambda$3$0(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberNotificationPermissionState$lambda$4$0(xk3 xk3Var) {
        xk3Var.mo11991a("android.permission.POST_NOTIFICATIONS");
        return Unit.f27308a;
    }

    private static final zt5 rememberOverlayPermissionState(ec3 ec3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        Boolean valueOf = Boolean.valueOf(Settings.canDrawOverlays(context));
        boolean m11836h = ((((i & 14) ^ 6) > 4 && gp0Var.m11836h(ec3Var)) || (i & 6) == 4) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new OnboardingScreenKt$rememberOverlayPermissionState$1$1(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q, gp0Var, (i << 3) & 112);
    }

    public static final boolean showsBackArrow(OnboardingStep onboardingStep) {
        onboardingStep.getClass();
        return Intrinsics.m14858c(onboardingStep, OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <OnboardingStep> boolean tooManyMicRequests(OnboardingStep onboardingstep) {
        Objects.checkIndex(0, 4);
        if (onboardingstep != 0) {
            if (onboardingstep instanceof OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep) {
                return ((OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep) onboardingstep).getRequestedCount() >= 2;
            }
            if (onboardingstep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep) {
                return ((OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep) onboardingstep).getRequestedCount() >= 2;
            }
            if ((onboardingstep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep) && ((OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep) onboardingstep).getRequestedCount() >= 2) {
                return true;
            }
        }
        return false;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/OnboardingStep.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.design.ColorKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3775uz;
import p000.b22;
import p000.ba4;
import p000.cj4;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.dj4;
import p000.ir5;
import p000.sx2;
import p000.v12;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep;", "", "OnboardingIntroStep", "LanguageSetupStep", "TIYOnboardingStep", "TutorialOnboardingStep", "PushToTalkTutorialStep", "TiyValueRepStep", "TiyAllSetStep", "EducateAboutPermissionsStep", "RequestDisplayOnScreenPermissionStep", "RequestAccessibilityPermissionForTextInsertStep", "PreRequestPrivacyNoticeStep", "RequestBackgroundExecutionStep", "OnboardingWrapUpStep", "Lcom/wispr/ui/onboarding/OnboardingStep$EducateAboutPermissionsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$LanguageSetupStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PreRequestPrivacyNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestBackgroundExecutionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestDisplayOnScreenPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyAllSetStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface OnboardingStep {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$EducateAboutPermissionsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class EducateAboutPermissionsStep implements OnboardingStep {
        public static final int $stable = 0;
        public static final EducateAboutPermissionsStep INSTANCE = new EducateAboutPermissionsStep();

        private EducateAboutPermissionsStep() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EducateAboutPermissionsStep);
        }

        public int hashCode() {
            return -2111357518;
        }

        public String toString() {
            return "EducateAboutPermissionsStep";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$LanguageSetupStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class LanguageSetupStep implements OnboardingStep {
        public static final int $stable = 0;
        public static final LanguageSetupStep INSTANCE = new LanguageSetupStep();

        private LanguageSetupStep() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LanguageSetupStep);
        }

        public int hashCode() {
            return -1158018341;
        }

        public String toString() {
            return "LanguageSetupStep";
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "EducateVisibilityStep", "EducateBubbleIntroStep", "EducateWhatIsFlowStep", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateBubbleIntroStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateVisibilityStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateWhatIsFlowStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface OnboardingIntroStep extends OnboardingStep {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateBubbleIntroStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EducateBubbleIntroStep implements OnboardingIntroStep {
            public static final int $stable = 0;
            public static final EducateBubbleIntroStep INSTANCE = new EducateBubbleIntroStep();

            private EducateBubbleIntroStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EducateBubbleIntroStep);
            }

            public int hashCode() {
                return 1196326382;
            }

            public String toString() {
                return "EducateBubbleIntroStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateVisibilityStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EducateVisibilityStep implements OnboardingIntroStep {
            public static final int $stable = 0;
            public static final EducateVisibilityStep INSTANCE = new EducateVisibilityStep();

            private EducateVisibilityStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EducateVisibilityStep);
            }

            public int hashCode() {
                return 6085372;
            }

            public String toString() {
                return "EducateVisibilityStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep$EducateWhatIsFlowStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingIntroStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EducateWhatIsFlowStep implements OnboardingIntroStep {
            public static final int $stable = 0;
            public static final EducateWhatIsFlowStep INSTANCE = new EducateWhatIsFlowStep();

            private EducateWhatIsFlowStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EducateWhatIsFlowStep);
            }

            public int hashCode() {
                return -382757818;
            }

            public String toString() {
                return "EducateWhatIsFlowStep";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PreRequestPrivacyNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PreRequestPrivacyNoticeStep implements OnboardingStep {
        public static final int $stable = 0;
        public static final PreRequestPrivacyNoticeStep INSTANCE = new PreRequestPrivacyNoticeStep();

        private PreRequestPrivacyNoticeStep() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PreRequestPrivacyNoticeStep);
        }

        public int hashCode() {
            return -1891441078;
        }

        public String toString() {
            return "PreRequestPrivacyNoticeStep";
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "RequestAccessibilityPermissionStep", "LegalAccessibilityNoticeStep", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep$LegalAccessibilityNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep$RequestAccessibilityPermissionStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface RequestAccessibilityPermissionForTextInsertStep extends OnboardingStep {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep$LegalAccessibilityNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LegalAccessibilityNoticeStep implements RequestAccessibilityPermissionForTextInsertStep {
            public static final int $stable = 0;
            public static final LegalAccessibilityNoticeStep INSTANCE = new LegalAccessibilityNoticeStep();

            private LegalAccessibilityNoticeStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof LegalAccessibilityNoticeStep);
            }

            public int hashCode() {
                return -1460909136;
            }

            public String toString() {
                return "LegalAccessibilityNoticeStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep$RequestAccessibilityPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestAccessibilityPermissionForTextInsertStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RequestAccessibilityPermissionStep implements RequestAccessibilityPermissionForTextInsertStep {
            public static final int $stable = 0;
            public static final RequestAccessibilityPermissionStep INSTANCE = new RequestAccessibilityPermissionStep();

            private RequestAccessibilityPermissionStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RequestAccessibilityPermissionStep);
            }

            public int hashCode() {
                return 2048920017;
            }

            public String toString() {
                return "RequestAccessibilityPermissionStep";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestBackgroundExecutionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "RequestBackgroundExecutionPermissionStep", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestBackgroundExecutionStep$RequestBackgroundExecutionPermissionStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface RequestBackgroundExecutionStep extends OnboardingStep {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestBackgroundExecutionStep$RequestBackgroundExecutionPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestBackgroundExecutionStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RequestBackgroundExecutionPermissionStep implements RequestBackgroundExecutionStep {
            public static final int $stable = 0;
            public static final RequestBackgroundExecutionPermissionStep INSTANCE = new RequestBackgroundExecutionPermissionStep();

            private RequestBackgroundExecutionPermissionStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RequestBackgroundExecutionPermissionStep);
            }

            public int hashCode() {
                return 1516805063;
            }

            public String toString() {
                return "RequestBackgroundExecutionPermissionStep";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestDisplayOnScreenPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "RequestOnScreenPermissionStep", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestDisplayOnScreenPermissionStep$RequestOnScreenPermissionStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface RequestDisplayOnScreenPermissionStep extends OnboardingStep {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$RequestDisplayOnScreenPermissionStep$RequestOnScreenPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$RequestDisplayOnScreenPermissionStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RequestOnScreenPermissionStep implements RequestDisplayOnScreenPermissionStep {
            public static final int $stable = 0;
            public static final RequestOnScreenPermissionStep INSTANCE = new RequestOnScreenPermissionStep();

            private RequestOnScreenPermissionStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RequestOnScreenPermissionStep);
            }

            public int hashCode() {
                return -1168385898;
            }

            public String toString() {
                return "RequestOnScreenPermissionStep";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyAllSetStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class TiyAllSetStep implements OnboardingStep {
        public static final int $stable = 0;
        public static final TiyAllSetStep INSTANCE = new TiyAllSetStep();

        private TiyAllSetStep() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TiyAllSetStep);
        }

        public int hashCode() {
            return 157376155;
        }

        public String toString() {
            return "TiyAllSetStep";
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "Lhi;", "message", "<init>", "(Lhi;)V", "Lhi;", "getMessage", "()Lhi;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class TIYOnboardingStep implements OnboardingStep {
        public static final int $stable = 8;
        private final C2443hi message;

        private TIYOnboardingStep(C2443hi c2443hi) {
            this.message = c2443hi;
        }

        public C2443hi getMessage() {
            return this.message;
        }

        public /* synthetic */ TIYOnboardingStep(C2443hi c2443hi, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2443hi);
        }
    }

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "Lhi;", "message", "<init>", "(Lhi;)V", "Lhi;", "getMessage", "()Lhi;", "PrePushToTalkTutorialNoticeStep", "PushToTalkBarReadyStep", "PushToTalkRecordingStep", "PushToTalkErrorStep", "PushToTalkProcessingStep", "PushToTalkProcessingFailedStep", "PushToTalkTutorialCompletedStep", "TryItYourselfCompletedStep", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PrePushToTalkTutorialNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkBarReadyStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkErrorStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkProcessingFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkTutorialCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$TryItYourselfCompletedStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class PushToTalkTutorialStep extends TIYOnboardingStep {
        public static final int $stable = 8;
        private final C2443hi message;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PrePushToTalkTutorialNoticeStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PrePushToTalkTutorialNoticeStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            public static final PrePushToTalkTutorialNoticeStep INSTANCE = new PrePushToTalkTutorialNoticeStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private PrePushToTalkTutorialNoticeStep() {
                super(new C2443hi(r3, r4), null);
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PrePushToTalkTutorialNoticeStep);
            }

            public int hashCode() {
                return -2048341351;
            }

            public String toString() {
                return "PrePushToTalkTutorialNoticeStep";
            }
        }

        @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkBarReadyStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "Lcom/wispr/ui/onboarding/MayRequireLeavingApp;", "", "requestedCount", "Ldj4;", "micPermissionStatus", "", "didHoldToDictate", "<init>", "(ILdj4;Z)V", "needAllowingExplicitly", "(I)Z", "component1", "()I", "component2", "()Ldj4;", "component3", "()Z", "copy", "(ILdj4;Z)Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkBarReadyStep;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getRequestedCount", "Ldj4;", "getMicPermissionStatus", "Z", "getDidHoldToDictate", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkBarReadyStep extends PushToTalkTutorialStep implements MayRequireLeavingApp {
            public static final int $stable = 0;
            private final boolean didHoldToDictate;
            private final dj4 micPermissionStatus;
            private final int requestedCount;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PushToTalkBarReadyStep(int i, dj4 dj4Var, boolean z) {
                super(z ? OnboardingContractKt.buildPressAndHoldThenSpeakMessage$default(false, 1, null) : OnboardingContractKt.buildPressAndHoldThenSpeakMessage(true), null);
                dj4Var.getClass();
                this.requestedCount = i;
                this.micPermissionStatus = dj4Var;
                this.didHoldToDictate = z;
            }

            public static /* synthetic */ PushToTalkBarReadyStep copy$default(PushToTalkBarReadyStep pushToTalkBarReadyStep, int i, dj4 dj4Var, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = pushToTalkBarReadyStep.requestedCount;
                }
                if ((i2 & 2) != 0) {
                    dj4Var = pushToTalkBarReadyStep.micPermissionStatus;
                }
                if ((i2 & 4) != 0) {
                    z = pushToTalkBarReadyStep.didHoldToDictate;
                }
                return pushToTalkBarReadyStep.copy(i, dj4Var, z);
            }

            /* renamed from: component1, reason: from getter */
            public final int getRequestedCount() {
                return this.requestedCount;
            }

            /* renamed from: component2, reason: from getter */
            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getDidHoldToDictate() {
                return this.didHoldToDictate;
            }

            public final PushToTalkBarReadyStep copy(int requestedCount, dj4 micPermissionStatus, boolean didHoldToDictate) {
                micPermissionStatus.getClass();
                return new PushToTalkBarReadyStep(requestedCount, micPermissionStatus, didHoldToDictate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PushToTalkBarReadyStep)) {
                    return false;
                }
                PushToTalkBarReadyStep pushToTalkBarReadyStep = (PushToTalkBarReadyStep) other;
                return this.requestedCount == pushToTalkBarReadyStep.requestedCount && Intrinsics.m14858c(this.micPermissionStatus, pushToTalkBarReadyStep.micPermissionStatus) && this.didHoldToDictate == pushToTalkBarReadyStep.didHoldToDictate;
            }

            public final boolean getDidHoldToDictate() {
                return this.didHoldToDictate;
            }

            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            public final int getRequestedCount() {
                return this.requestedCount;
            }

            public int hashCode() {
                return Boolean.hashCode(this.didHoldToDictate) + ((this.micPermissionStatus.hashCode() + (Integer.hashCode(this.requestedCount) * 31)) * 31);
            }

            @Override // com.wispr.p010ui.onboarding.MayRequireLeavingApp
            public boolean needAllowingExplicitly(int requestedCount) {
                boolean askedEnoughTimes;
                askedEnoughTimes = OnboardingContractKt.askedEnoughTimes(requestedCount, this.micPermissionStatus);
                return askedEnoughTimes;
            }

            public String toString() {
                int i = this.requestedCount;
                dj4 dj4Var = this.micPermissionStatus;
                boolean z = this.didHoldToDictate;
                StringBuilder sb = new StringBuilder("PushToTalkBarReadyStep(requestedCount=");
                sb.append(i);
                sb.append(", micPermissionStatus=");
                sb.append(dj4Var);
                sb.append(", didHoldToDictate=");
                return AbstractC2387g.m11489k(sb, z, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkProcessingFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkProcessingFailedStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            public static final PushToTalkProcessingFailedStep INSTANCE = new PushToTalkProcessingFailedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private PushToTalkProcessingFailedStep() {
                super(new C2443hi(r3, r4), null);
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PushToTalkProcessingFailedStep);
            }

            public int hashCode() {
                return 252656042;
            }

            public String toString() {
                return "PushToTalkProcessingFailedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkProcessingStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            public static final PushToTalkProcessingStep INSTANCE = new PushToTalkProcessingStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private PushToTalkProcessingStep() {
                super(r0.m10555i(), null);
                C2317fi c2317fi = new C2317fi();
                c2317fi.m10554h(new ir5(ColorKt.getNeutral500(), ba4.m2351j(20), b22.f7395O, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65528));
                c2317fi.m10549c("Thinking...");
                c2317fi.m10550d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PushToTalkProcessingStep);
            }

            public int hashCode() {
                return -1932350323;
            }

            public String toString() {
                return "PushToTalkProcessingStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "longPressSuccess", "", "<init>", "(Z)V", "getLongPressSuccess", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkRecordingStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            private final boolean longPressSuccess;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public PushToTalkRecordingStep(boolean z) {
                super(r0.m10555i(), null);
                C2443hi buildPressAndHoldThenSpeakMessage;
                C2317fi c2317fi = new C2317fi();
                if (z) {
                    c2317fi.m10549c("");
                } else {
                    buildPressAndHoldThenSpeakMessage = OnboardingContractKt.buildPressAndHoldThenSpeakMessage(true);
                    c2317fi.m10548b(buildPressAndHoldThenSpeakMessage);
                }
                this.longPressSuccess = z;
            }

            public static /* synthetic */ PushToTalkRecordingStep copy$default(PushToTalkRecordingStep pushToTalkRecordingStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = pushToTalkRecordingStep.longPressSuccess;
                }
                return pushToTalkRecordingStep.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getLongPressSuccess() {
                return this.longPressSuccess;
            }

            public final PushToTalkRecordingStep copy(boolean longPressSuccess) {
                return new PushToTalkRecordingStep(longPressSuccess);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PushToTalkRecordingStep) && this.longPressSuccess == ((PushToTalkRecordingStep) other).longPressSuccess;
            }

            public final boolean getLongPressSuccess() {
                return this.longPressSuccess;
            }

            public int hashCode() {
                return Boolean.hashCode(this.longPressSuccess);
            }

            public String toString() {
                return sx2.m19185q("PushToTalkRecordingStep(longPressSuccess=", ")", this.longPressSuccess);
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkTutorialCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkTutorialCompletedStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            public static final PushToTalkTutorialCompletedStep INSTANCE = new PushToTalkTutorialCompletedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private PushToTalkTutorialCompletedStep() {
                super(r0, null);
                C2443hi buildTapOutsideTextboxMessage;
                buildTapOutsideTextboxMessage = OnboardingContractKt.buildTapOutsideTextboxMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PushToTalkTutorialCompletedStep);
            }

            public int hashCode() {
                return -1026723541;
            }

            public String toString() {
                return "PushToTalkTutorialCompletedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$TryItYourselfCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TryItYourselfCompletedStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            public static final TryItYourselfCompletedStep INSTANCE = new TryItYourselfCompletedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private TryItYourselfCompletedStep() {
                super(r0.m10555i(), null);
                ir5 ir5Var;
                ir5 ir5Var2;
                C2317fi c2317fi = new C2317fi();
                ir5Var = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var);
                c2317fi.m10549c("The Flow Bubble will ");
                c2317fi.m10550d();
                c2317fi.m10549c("go away");
                ir5Var2 = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var2);
                c2317fi.m10549c("\nwhen you're done typing!");
                c2317fi.m10550d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TryItYourselfCompletedStep);
            }

            public int hashCode() {
                return -534589377;
            }

            public String toString() {
                return "TryItYourselfCompletedStep";
            }
        }

        private PushToTalkTutorialStep(C2443hi c2443hi) {
            super(c2443hi, null);
            this.message = c2443hi;
        }

        @Override // com.wispr.ui.onboarding.OnboardingStep.TIYOnboardingStep
        public C2443hi getMessage() {
            return this.message;
        }

        public /* synthetic */ PushToTalkTutorialStep(C2443hi c2443hi, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2443hi);
        }

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkErrorStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep;", "Lhi;", "errorMsg", "<init>", "(Lhi;)V", "component1", "()Lhi;", "copy", "(Lhi;)Lcom/wispr/ui/onboarding/OnboardingStep$PushToTalkTutorialStep$PushToTalkErrorStep;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lhi;", "getErrorMsg", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class PushToTalkErrorStep extends PushToTalkTutorialStep {
            public static final int $stable = 0;
            private final C2443hi errorMsg;

            public PushToTalkErrorStep(C2443hi c2443hi) {
                super(c2443hi == null ? OnboardingContractKt.buildPushToTalkErrorMessage() : c2443hi, null);
                this.errorMsg = c2443hi;
            }

            public static /* synthetic */ PushToTalkErrorStep copy$default(PushToTalkErrorStep pushToTalkErrorStep, C2443hi c2443hi, int i, Object obj) {
                if ((i & 1) != 0) {
                    c2443hi = pushToTalkErrorStep.errorMsg;
                }
                return pushToTalkErrorStep.copy(c2443hi);
            }

            /* renamed from: component1, reason: from getter */
            public final C2443hi getErrorMsg() {
                return this.errorMsg;
            }

            public final PushToTalkErrorStep copy(C2443hi errorMsg) {
                return new PushToTalkErrorStep(errorMsg);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PushToTalkErrorStep) && Intrinsics.m14858c(this.errorMsg, ((PushToTalkErrorStep) other).errorMsg);
            }

            public final C2443hi getErrorMsg() {
                return this.errorMsg;
            }

            public int hashCode() {
                C2443hi c2443hi = this.errorMsg;
                if (c2443hi == null) {
                    return 0;
                }
                return c2443hi.hashCode();
            }

            public String toString() {
                return "PushToTalkErrorStep(errorMsg=" + ((Object) this.errorMsg) + ")";
            }

            public /* synthetic */ PushToTalkErrorStep(C2443hi c2443hi, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : c2443hi);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public PushToTalkErrorStep() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\n\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "Lhi;", "message", "<init>", "(Lhi;)V", "Lhi;", "getMessage", "()Lhi;", "TutorialRequestFocusStep", "TutorialFlowBarReadyStep", "RequestMicPermissionStep", "MicRequestDeniedStep", "TutorialFlowBarRecordingStep", "TutorialFlowBarProcessingStep", "TutorialTranscribeFailedStep", "TutorialCompletedStep", "TiyTapOutsideStep", "TiyPopoDisappearsStep", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$MicRequestDeniedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$RequestMicPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TiyPopoDisappearsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TiyTapOutsideStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarReadyStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialRequestFocusStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialTranscribeFailedStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class TutorialOnboardingStep extends TIYOnboardingStep {
        public static final int $stable = 8;
        private final C2443hi message;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$MicRequestDeniedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class MicRequestDeniedStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            public static final MicRequestDeniedStep INSTANCE = new MicRequestDeniedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private MicRequestDeniedStep() {
                super(new C2443hi(r3, r4), null);
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof MicRequestDeniedStep);
            }

            public int hashCode() {
                return 1831535938;
            }

            public String toString() {
                return "MicRequestDeniedStep";
            }
        }

        @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$RequestMicPermissionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "Lcom/wispr/ui/onboarding/MayRequireLeavingApp;", "", "requestedCount", "Ldj4;", "micPermissionStatus", "<init>", "(ILdj4;)V", "", "needAllowingExplicitly", "(I)Z", "component1", "()I", "component2", "()Ldj4;", "copy", "(ILdj4;)Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$RequestMicPermissionStep;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getRequestedCount", "Ldj4;", "getMicPermissionStatus", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class RequestMicPermissionStep extends TutorialOnboardingStep implements MayRequireLeavingApp {
            public static final int $stable = 0;
            private final dj4 micPermissionStatus;
            private final int requestedCount;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public RequestMicPermissionStep(int i, dj4 dj4Var) {
                super(r0 ? OnboardingContractKt.buildOpenSettingsMicMessage() : OnboardingContractKt.buildTapFlowBubbleMessage(), null);
                boolean askedEnoughTimes;
                dj4Var.getClass();
                askedEnoughTimes = OnboardingContractKt.askedEnoughTimes(i, dj4Var);
                this.requestedCount = i;
                this.micPermissionStatus = dj4Var;
            }

            public static /* synthetic */ RequestMicPermissionStep copy$default(RequestMicPermissionStep requestMicPermissionStep, int i, dj4 dj4Var, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = requestMicPermissionStep.requestedCount;
                }
                if ((i2 & 2) != 0) {
                    dj4Var = requestMicPermissionStep.micPermissionStatus;
                }
                return requestMicPermissionStep.copy(i, dj4Var);
            }

            /* renamed from: component1, reason: from getter */
            public final int getRequestedCount() {
                return this.requestedCount;
            }

            /* renamed from: component2, reason: from getter */
            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            public final RequestMicPermissionStep copy(int requestedCount, dj4 micPermissionStatus) {
                micPermissionStatus.getClass();
                return new RequestMicPermissionStep(requestedCount, micPermissionStatus);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RequestMicPermissionStep)) {
                    return false;
                }
                RequestMicPermissionStep requestMicPermissionStep = (RequestMicPermissionStep) other;
                return this.requestedCount == requestMicPermissionStep.requestedCount && Intrinsics.m14858c(this.micPermissionStatus, requestMicPermissionStep.micPermissionStatus);
            }

            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            public final int getRequestedCount() {
                return this.requestedCount;
            }

            public int hashCode() {
                return this.micPermissionStatus.hashCode() + (Integer.hashCode(this.requestedCount) * 31);
            }

            @Override // com.wispr.p010ui.onboarding.MayRequireLeavingApp
            public boolean needAllowingExplicitly(int requestedCount) {
                boolean askedEnoughTimes;
                askedEnoughTimes = OnboardingContractKt.askedEnoughTimes(requestedCount, this.micPermissionStatus);
                return askedEnoughTimes;
            }

            public String toString() {
                return "RequestMicPermissionStep(requestedCount=" + this.requestedCount + ", micPermissionStatus=" + this.micPermissionStatus + ")";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TiyPopoDisappearsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TiyPopoDisappearsStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            public static final TiyPopoDisappearsStep INSTANCE = new TiyPopoDisappearsStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private TiyPopoDisappearsStep() {
                super(r0.m10555i(), null);
                ir5 ir5Var;
                ir5 ir5Var2;
                ir5 ir5Var3;
                C2317fi c2317fi = new C2317fi();
                ir5Var = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var);
                c2317fi.m10549c("The Flow Bubble ");
                c2317fi.m10550d();
                ir5Var2 = OnboardingContractKt.tiyValueAccentSpanStyle;
                c2317fi.m10554h(ir5Var2);
                c2317fi.m10549c("disappears");
                c2317fi.m10550d();
                ir5Var3 = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var3);
                c2317fi.m10549c("\nwhen you're done typing");
                c2317fi.m10550d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TiyPopoDisappearsStep);
            }

            public int hashCode() {
                return -1820474805;
            }

            public String toString() {
                return "TiyPopoDisappearsStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TiyTapOutsideStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TiyTapOutsideStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            public static final TiyTapOutsideStep INSTANCE = new TiyTapOutsideStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private TiyTapOutsideStep() {
                super(r0.m10555i(), null);
                ir5 ir5Var;
                ir5 ir5Var2;
                ir5 ir5Var3;
                C2317fi c2317fi = new C2317fi();
                ir5Var = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var);
                c2317fi.m10549c("Now ");
                c2317fi.m10550d();
                ir5Var2 = OnboardingContractKt.onboardingHintAccentSpanStyle;
                c2317fi.m10554h(ir5Var2);
                c2317fi.m10549c("tap outside");
                c2317fi.m10550d();
                ir5Var3 = OnboardingContractKt.normalSpanStyle;
                c2317fi.m10554h(ir5Var3);
                c2317fi.m10549c(" of the textbox");
                c2317fi.m10550d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TiyTapOutsideStep);
            }

            public int hashCode() {
                return -974031553;
            }

            public String toString() {
                return "TiyTapOutsideStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialCompletedStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            public static final TutorialCompletedStep INSTANCE = new TutorialCompletedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private TutorialCompletedStep() {
                super(new C2443hi(r3, r4), null);
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "Nice, that worked!");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TutorialCompletedStep);
            }

            public int hashCode() {
                return 1502846854;
            }

            public String toString() {
                return "TutorialCompletedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "isHoldToDictate", "", "<init>", "(Z)V", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialFlowBarProcessingStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            private final boolean isHoldToDictate;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public TutorialFlowBarProcessingStep(boolean z) {
                super(r1.m10555i(), null);
                C2317fi c2317fi = new C2317fi();
                c2317fi.m10554h(new ir5(ColorKt.getNeutral500(), ba4.m2351j(20), b22.f7395O, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65528));
                c2317fi.m10549c("Thinking...");
                c2317fi.m10550d();
                this.isHoldToDictate = z;
            }

            /* renamed from: component1, reason: from getter */
            private final boolean getIsHoldToDictate() {
                return this.isHoldToDictate;
            }

            public static /* synthetic */ TutorialFlowBarProcessingStep copy$default(TutorialFlowBarProcessingStep tutorialFlowBarProcessingStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = tutorialFlowBarProcessingStep.isHoldToDictate;
                }
                return tutorialFlowBarProcessingStep.copy(z);
            }

            public final TutorialFlowBarProcessingStep copy(boolean isHoldToDictate) {
                return new TutorialFlowBarProcessingStep(isHoldToDictate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TutorialFlowBarProcessingStep) && this.isHoldToDictate == ((TutorialFlowBarProcessingStep) other).isHoldToDictate;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isHoldToDictate);
            }

            public String toString() {
                return sx2.m19185q("TutorialFlowBarProcessingStep(isHoldToDictate=", ")", this.isHoldToDictate);
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "isHoldToDictate", "", "<init>", "(Z)V", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialFlowBarRecordingStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            private final boolean isHoldToDictate;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public TutorialFlowBarRecordingStep(boolean z) {
                super(new C2443hi(r3, r4), null);
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "Say something!");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
                this.isHoldToDictate = z;
            }

            /* renamed from: component1, reason: from getter */
            private final boolean getIsHoldToDictate() {
                return this.isHoldToDictate;
            }

            public static /* synthetic */ TutorialFlowBarRecordingStep copy$default(TutorialFlowBarRecordingStep tutorialFlowBarRecordingStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = tutorialFlowBarRecordingStep.isHoldToDictate;
                }
                return tutorialFlowBarRecordingStep.copy(z);
            }

            public final TutorialFlowBarRecordingStep copy(boolean isHoldToDictate) {
                return new TutorialFlowBarRecordingStep(isHoldToDictate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TutorialFlowBarRecordingStep) && this.isHoldToDictate == ((TutorialFlowBarRecordingStep) other).isHoldToDictate;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isHoldToDictate);
            }

            public String toString() {
                return sx2.m19185q("TutorialFlowBarRecordingStep(isHoldToDictate=", ")", this.isHoldToDictate);
            }
        }

        private TutorialOnboardingStep(C2443hi c2443hi) {
            super(c2443hi, null);
            this.message = c2443hi;
        }

        @Override // com.wispr.ui.onboarding.OnboardingStep.TIYOnboardingStep
        public C2443hi getMessage() {
            return this.message;
        }

        public /* synthetic */ TutorialOnboardingStep(C2443hi c2443hi, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2443hi);
        }

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialRequestFocusStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "Lhi;", "hintMessage", "<init>", "(Lhi;)V", "component1", "()Lhi;", "copy", "(Lhi;)Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialRequestFocusStep;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lhi;", "getHintMessage", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialRequestFocusStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            private final C2443hi hintMessage;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public TutorialRequestFocusStep(C2443hi c2443hi) {
                super(new C2443hi(r3, r4), null);
                c2443hi.getClass();
                StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                ArrayList m11493o = AbstractC2387g.m11493o();
                String m9164n = db0.m9164n(sb, "");
                ArrayList arrayList = new ArrayList(m11493o.size());
                int size = m11493o.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                }
                this.hintMessage = c2443hi;
            }

            public static /* synthetic */ TutorialRequestFocusStep copy$default(TutorialRequestFocusStep tutorialRequestFocusStep, C2443hi c2443hi, int i, Object obj) {
                if ((i & 1) != 0) {
                    c2443hi = tutorialRequestFocusStep.hintMessage;
                }
                return tutorialRequestFocusStep.copy(c2443hi);
            }

            /* renamed from: component1, reason: from getter */
            public final C2443hi getHintMessage() {
                return this.hintMessage;
            }

            public final TutorialRequestFocusStep copy(C2443hi hintMessage) {
                hintMessage.getClass();
                return new TutorialRequestFocusStep(hintMessage);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TutorialRequestFocusStep) && Intrinsics.m14858c(this.hintMessage, ((TutorialRequestFocusStep) other).hintMessage);
            }

            public final C2443hi getHintMessage() {
                return this.hintMessage;
            }

            public int hashCode() {
                return this.hintMessage.hashCode();
            }

            public String toString() {
                return "TutorialRequestFocusStep(hintMessage=" + ((Object) this.hintMessage) + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public TutorialRequestFocusStep() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* synthetic */ TutorialRequestFocusStep(C2443hi c2443hi, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(c2443hi);
                ir5 ir5Var;
                ir5 ir5Var2;
                if ((i & 1) != 0) {
                    C2317fi c2317fi = new C2317fi();
                    ir5Var = OnboardingContractKt.onboardingHintAccentSpanStyle;
                    c2317fi.m10554h(ir5Var);
                    c2317fi.m10549c("Tap");
                    c2317fi.m10550d();
                    ir5Var2 = OnboardingContractKt.normalSpanStyle;
                    c2317fi.m10554h(ir5Var2);
                    c2317fi.m10549c(" the text box above");
                    c2317fi.m10550d();
                    c2443hi = c2317fi.m10555i();
                }
            }
        }

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialTranscribeFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "Lhi;", "errorMsg", "<init>", "(Lhi;)V", "component1", "()Lhi;", "copy", "(Lhi;)Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialTranscribeFailedStep;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lhi;", "getErrorMsg", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialTranscribeFailedStep extends TutorialOnboardingStep {
            public static final int $stable = 0;
            private final C2443hi errorMsg;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public TutorialTranscribeFailedStep(C2443hi c2443hi) {
                super(r0, null);
                C2443hi c2443hi2;
                if (c2443hi == null) {
                    StringBuilder sb = new StringBuilder(true & true ? 16 : 0);
                    ArrayList m11493o = AbstractC2387g.m11493o();
                    String m9164n = db0.m9164n(sb, "Sorry, couldn't hear you.\nTap again to speak!");
                    ArrayList arrayList = new ArrayList(m11493o.size());
                    int size = m11493o.size();
                    for (int i = 0; i < size; i++) {
                        arrayList.add(((C2280ei) m11493o.get(i)).m10070a(sb.length()));
                    }
                    c2443hi2 = new C2443hi(m9164n, arrayList);
                } else {
                    c2443hi2 = c2443hi;
                }
                this.errorMsg = c2443hi;
            }

            public static /* synthetic */ TutorialTranscribeFailedStep copy$default(TutorialTranscribeFailedStep tutorialTranscribeFailedStep, C2443hi c2443hi, int i, Object obj) {
                if ((i & 1) != 0) {
                    c2443hi = tutorialTranscribeFailedStep.errorMsg;
                }
                return tutorialTranscribeFailedStep.copy(c2443hi);
            }

            /* renamed from: component1, reason: from getter */
            public final C2443hi getErrorMsg() {
                return this.errorMsg;
            }

            public final TutorialTranscribeFailedStep copy(C2443hi errorMsg) {
                return new TutorialTranscribeFailedStep(errorMsg);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TutorialTranscribeFailedStep) && Intrinsics.m14858c(this.errorMsg, ((TutorialTranscribeFailedStep) other).errorMsg);
            }

            public final C2443hi getErrorMsg() {
                return this.errorMsg;
            }

            public int hashCode() {
                C2443hi c2443hi = this.errorMsg;
                if (c2443hi == null) {
                    return 0;
                }
                return c2443hi.hashCode();
            }

            public String toString() {
                return "TutorialTranscribeFailedStep(errorMsg=" + ((Object) this.errorMsg) + ")";
            }

            public /* synthetic */ TutorialTranscribeFailedStep(C2443hi c2443hi, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : c2443hi);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public TutorialTranscribeFailedStep() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\b\u0010\u0012¨\u0006\""}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarReadyStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep;", "Lcom/wispr/ui/onboarding/MayRequireLeavingApp;", "", "requestedCount", "Ldj4;", "micPermissionStatus", "", "isHoldToDictate", "<init>", "(ILdj4;Z)V", "needAllowingExplicitly", "(I)Z", "component1", "()I", "component2", "()Ldj4;", "component3", "()Z", "copy", "(ILdj4;Z)Lcom/wispr/ui/onboarding/OnboardingStep$TutorialOnboardingStep$TutorialFlowBarReadyStep;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getRequestedCount", "Ldj4;", "getMicPermissionStatus", "Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class TutorialFlowBarReadyStep extends TutorialOnboardingStep implements MayRequireLeavingApp {
            public static final int $stable = 0;
            private final boolean isHoldToDictate;
            private final dj4 micPermissionStatus;
            private final int requestedCount;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public TutorialFlowBarReadyStep(int i, dj4 dj4Var, boolean z) {
                super(r0, null);
                boolean askedEnoughTimes;
                C2443hi buildOpenSettingsMicMessage;
                boolean askedEnoughTimes2;
                ir5 ir5Var;
                C2443hi buildTapFlowBubbleMessage;
                dj4Var.getClass();
                if (!Intrinsics.m14858c(dj4Var, cj4.f8818a)) {
                    askedEnoughTimes = OnboardingContractKt.askedEnoughTimes(i, dj4Var);
                    buildOpenSettingsMicMessage = askedEnoughTimes ? OnboardingContractKt.buildOpenSettingsMicMessage() : OnboardingContractKt.buildTapFlowBubbleMessage();
                } else if (z) {
                    C2317fi c2317fi = new C2317fi();
                    ir5Var = OnboardingContractKt.normalSpanStyle;
                    c2317fi.m10554h(ir5Var);
                    c2317fi.m10549c("Don't press and hold\n");
                    c2317fi.m10550d();
                    buildTapFlowBubbleMessage = OnboardingContractKt.buildTapFlowBubbleMessage();
                    c2317fi.m10548b(buildTapFlowBubbleMessage);
                    buildOpenSettingsMicMessage = c2317fi.m10555i();
                } else {
                    askedEnoughTimes2 = OnboardingContractKt.askedEnoughTimes(i, dj4Var);
                    buildOpenSettingsMicMessage = askedEnoughTimes2 ? OnboardingContractKt.buildOpenSettingsMicMessage() : OnboardingContractKt.buildTapFlowBubbleMessage();
                }
                this.requestedCount = i;
                this.micPermissionStatus = dj4Var;
                this.isHoldToDictate = z;
            }

            public static /* synthetic */ TutorialFlowBarReadyStep copy$default(TutorialFlowBarReadyStep tutorialFlowBarReadyStep, int i, dj4 dj4Var, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = tutorialFlowBarReadyStep.requestedCount;
                }
                if ((i2 & 2) != 0) {
                    dj4Var = tutorialFlowBarReadyStep.micPermissionStatus;
                }
                if ((i2 & 4) != 0) {
                    z = tutorialFlowBarReadyStep.isHoldToDictate;
                }
                return tutorialFlowBarReadyStep.copy(i, dj4Var, z);
            }

            /* renamed from: component1, reason: from getter */
            public final int getRequestedCount() {
                return this.requestedCount;
            }

            /* renamed from: component2, reason: from getter */
            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getIsHoldToDictate() {
                return this.isHoldToDictate;
            }

            public final TutorialFlowBarReadyStep copy(int requestedCount, dj4 micPermissionStatus, boolean isHoldToDictate) {
                micPermissionStatus.getClass();
                return new TutorialFlowBarReadyStep(requestedCount, micPermissionStatus, isHoldToDictate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TutorialFlowBarReadyStep)) {
                    return false;
                }
                TutorialFlowBarReadyStep tutorialFlowBarReadyStep = (TutorialFlowBarReadyStep) other;
                return this.requestedCount == tutorialFlowBarReadyStep.requestedCount && Intrinsics.m14858c(this.micPermissionStatus, tutorialFlowBarReadyStep.micPermissionStatus) && this.isHoldToDictate == tutorialFlowBarReadyStep.isHoldToDictate;
            }

            public final dj4 getMicPermissionStatus() {
                return this.micPermissionStatus;
            }

            public final int getRequestedCount() {
                return this.requestedCount;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isHoldToDictate) + ((this.micPermissionStatus.hashCode() + (Integer.hashCode(this.requestedCount) * 31)) * 31);
            }

            public final boolean isHoldToDictate() {
                return this.isHoldToDictate;
            }

            @Override // com.wispr.p010ui.onboarding.MayRequireLeavingApp
            public boolean needAllowingExplicitly(int requestedCount) {
                boolean askedEnoughTimes;
                askedEnoughTimes = OnboardingContractKt.askedEnoughTimes(requestedCount, this.micPermissionStatus);
                return askedEnoughTimes;
            }

            public String toString() {
                int i = this.requestedCount;
                dj4 dj4Var = this.micPermissionStatus;
                boolean z = this.isHoldToDictate;
                StringBuilder sb = new StringBuilder("TutorialFlowBarReadyStep(requestedCount=");
                sb.append(i);
                sb.append(", micPermissionStatus=");
                sb.append(dj4Var);
                sb.append(", isHoldToDictate=");
                return AbstractC2387g.m11489k(sb, z, ")");
            }

            public /* synthetic */ TutorialFlowBarReadyStep(int i, dj4 dj4Var, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, dj4Var, (i2 & 4) != 0 ? false : z);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "OptInNotificationsStep", "AboutYourselfStep", "WorkEnvironmentStep", "AttributionStep", "OnboardingCompletedNotice", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AboutYourselfStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$OnboardingCompletedNotice;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$OptInNotificationsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$WorkEnvironmentStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface OnboardingWrapUpStep extends OnboardingStep {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AboutYourselfStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AboutYourselfStep implements OnboardingWrapUpStep {
            public static final int $stable = 0;
            public static final AboutYourselfStep INSTANCE = new AboutYourselfStep();

            private AboutYourselfStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AboutYourselfStep);
            }

            public int hashCode() {
                return -1263549620;
            }

            public String toString() {
                return "AboutYourselfStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "AttributionPrimaryStep", "AttributionSecondaryStep", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep$AttributionPrimaryStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep$AttributionSecondaryStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public interface AttributionStep extends OnboardingWrapUpStep {

            @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep$AttributionPrimaryStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final /* data */ class AttributionPrimaryStep implements AttributionStep {
                public static final int $stable = 0;
                public static final AttributionPrimaryStep INSTANCE = new AttributionPrimaryStep();

                private AttributionPrimaryStep() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof AttributionPrimaryStep);
                }

                public int hashCode() {
                    return -1460939202;
                }

                public String toString() {
                    return "AttributionPrimaryStep";
                }
            }

            @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep$AttributionSecondaryStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$AttributionStep;", "itemId", "", "<init>", "(Ljava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final /* data */ class AttributionSecondaryStep implements AttributionStep {
                public static final int $stable = 0;
                private final String itemId;

                public AttributionSecondaryStep(String str) {
                    str.getClass();
                    this.itemId = str;
                }

                public static /* synthetic */ AttributionSecondaryStep copy$default(AttributionSecondaryStep attributionSecondaryStep, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = attributionSecondaryStep.itemId;
                    }
                    return attributionSecondaryStep.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getItemId() {
                    return this.itemId;
                }

                public final AttributionSecondaryStep copy(String itemId) {
                    itemId.getClass();
                    return new AttributionSecondaryStep(itemId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof AttributionSecondaryStep) && Intrinsics.m14858c(this.itemId, ((AttributionSecondaryStep) other).itemId);
                }

                public final String getItemId() {
                    return this.itemId;
                }

                public int hashCode() {
                    return this.itemId.hashCode();
                }

                public String toString() {
                    return db0.m9160j("AttributionSecondaryStep(itemId=", this.itemId, ")");
                }
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$OnboardingCompletedNotice;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingCompletedNotice implements OnboardingWrapUpStep {
            public static final int $stable = 0;
            public static final OnboardingCompletedNotice INSTANCE = new OnboardingCompletedNotice();

            private OnboardingCompletedNotice() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingCompletedNotice);
            }

            public int hashCode() {
                return -1665978596;
            }

            public String toString() {
                return "OnboardingCompletedNotice";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$WorkEnvironmentStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WorkEnvironmentStep implements OnboardingWrapUpStep {
            public static final int $stable = 0;
            public static final WorkEnvironmentStep INSTANCE = new WorkEnvironmentStep();

            private WorkEnvironmentStep() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof WorkEnvironmentStep);
            }

            public int hashCode() {
                return 160841954;
            }

            public String toString() {
                return "WorkEnvironmentStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep$OptInNotificationsStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$OnboardingWrapUpStep;", "allowSkipNotificationPermission", "", "<init>", "(Z)V", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OptInNotificationsStep implements OnboardingWrapUpStep {
            public static final int $stable = 0;
            private final boolean allowSkipNotificationPermission;

            public /* synthetic */ OptInNotificationsStep(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? true : z);
            }

            /* renamed from: component1, reason: from getter */
            private final boolean getAllowSkipNotificationPermission() {
                return this.allowSkipNotificationPermission;
            }

            public static /* synthetic */ OptInNotificationsStep copy$default(OptInNotificationsStep optInNotificationsStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = optInNotificationsStep.allowSkipNotificationPermission;
                }
                return optInNotificationsStep.copy(z);
            }

            public final OptInNotificationsStep copy(boolean allowSkipNotificationPermission) {
                return new OptInNotificationsStep(allowSkipNotificationPermission);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OptInNotificationsStep) && this.allowSkipNotificationPermission == ((OptInNotificationsStep) other).allowSkipNotificationPermission;
            }

            public int hashCode() {
                return Boolean.hashCode(this.allowSkipNotificationPermission);
            }

            public String toString() {
                return sx2.m19185q("OptInNotificationsStep(allowSkipNotificationPermission=", ")", this.allowSkipNotificationPermission);
            }

            public OptInNotificationsStep(boolean z) {
                this.allowSkipNotificationPermission = z;
            }

            public OptInNotificationsStep() {
                this(false, 1, null);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\f\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "Lhi;", "message", "Lcom/wispr/ui/onboarding/TiyRep;", "rep", "<init>", "(Lhi;Lcom/wispr/ui/onboarding/TiyRep;)V", "Lhi;", "getMessage", "()Lhi;", "Lcom/wispr/ui/onboarding/TiyRep;", "getRep", "()Lcom/wispr/ui/onboarding/TiyRep;", "EmailTapStep", "EmailRecordingStep", "EmailProcessingStep", "EmailFailedStep", "EmailCompletedStep", "EmailSkippedStep", "NotesTapStep", "NotesRecordingStep", "NotesProcessingStep", "NotesFailedStep", "NotesCompletedStep", "NotesSkippedStep", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailSkippedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailTapStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesSkippedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesTapStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static abstract class TiyValueRepStep extends TIYOnboardingStep {
        public static final int $stable = 8;
        private final C2443hi message;
        private final TiyRep rep;

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "matched", "", "<init>", "(Z)V", "getMatched", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailCompletedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            private final boolean matched;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public EmailCompletedStep(boolean z) {
                super(r1, r0, null);
                C2443hi buildRepCompletedMessage;
                TiyRep tiyRep = TiyRep.EMAIL;
                buildRepCompletedMessage = OnboardingContractKt.buildRepCompletedMessage(tiyRep, z);
                this.matched = z;
            }

            public static /* synthetic */ EmailCompletedStep copy$default(EmailCompletedStep emailCompletedStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = emailCompletedStep.matched;
                }
                return emailCompletedStep.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getMatched() {
                return this.matched;
            }

            public final EmailCompletedStep copy(boolean matched) {
                return new EmailCompletedStep(matched);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EmailCompletedStep) && this.matched == ((EmailCompletedStep) other).matched;
            }

            public final boolean getMatched() {
                return this.matched;
            }

            public int hashCode() {
                return Boolean.hashCode(this.matched);
            }

            public String toString() {
                return sx2.m19185q("EmailCompletedStep(matched=", ")", this.matched);
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailFailedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final EmailFailedStep INSTANCE = new EmailFailedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private EmailFailedStep() {
                super(r0, TiyRep.EMAIL, null);
                C2443hi buildRepFailedMessage;
                buildRepFailedMessage = OnboardingContractKt.buildRepFailedMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailFailedStep);
            }

            public int hashCode() {
                return -870353059;
            }

            public String toString() {
                return "EmailFailedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailProcessingStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final EmailProcessingStep INSTANCE = new EmailProcessingStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private EmailProcessingStep() {
                super(r0, TiyRep.EMAIL, null);
                C2443hi buildRepProcessingMessage;
                buildRepProcessingMessage = OnboardingContractKt.buildRepProcessingMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailProcessingStep);
            }

            public int hashCode() {
                return 1198472499;
            }

            public String toString() {
                return "EmailProcessingStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailRecordingStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final EmailRecordingStep INSTANCE = new EmailRecordingStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private EmailRecordingStep() {
                super(r0, TiyRep.EMAIL, null);
                C2443hi buildRepRecordingMessage;
                buildRepRecordingMessage = OnboardingContractKt.buildRepRecordingMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailRecordingStep);
            }

            public int hashCode() {
                return -1220223703;
            }

            public String toString() {
                return "EmailRecordingStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailSkippedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailSkippedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final EmailSkippedStep INSTANCE = new EmailSkippedStep();

            private EmailSkippedStep() {
                super(new C2443hi(""), TiyRep.EMAIL, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailSkippedStep);
            }

            public int hashCode() {
                return -1169567256;
            }

            public String toString() {
                return "EmailSkippedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$EmailTapStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailTapStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final EmailTapStep INSTANCE = new EmailTapStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private EmailTapStep() {
                super(r1, r0, null);
                C2443hi buildRepTapMessage;
                TiyRep tiyRep = TiyRep.EMAIL;
                buildRepTapMessage = OnboardingContractKt.buildRepTapMessage(tiyRep);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailTapStep);
            }

            public int hashCode() {
                return 975732443;
            }

            public String toString() {
                return "EmailTapStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesCompletedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "matched", "", "<init>", "(Z)V", "getMatched", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesCompletedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            private final boolean matched;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public NotesCompletedStep(boolean z) {
                super(r1, r0, null);
                C2443hi buildRepCompletedMessage;
                TiyRep tiyRep = TiyRep.NOTES;
                buildRepCompletedMessage = OnboardingContractKt.buildRepCompletedMessage(tiyRep, z);
                this.matched = z;
            }

            public static /* synthetic */ NotesCompletedStep copy$default(NotesCompletedStep notesCompletedStep, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = notesCompletedStep.matched;
                }
                return notesCompletedStep.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getMatched() {
                return this.matched;
            }

            public final NotesCompletedStep copy(boolean matched) {
                return new NotesCompletedStep(matched);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotesCompletedStep) && this.matched == ((NotesCompletedStep) other).matched;
            }

            public final boolean getMatched() {
                return this.matched;
            }

            public int hashCode() {
                return Boolean.hashCode(this.matched);
            }

            public String toString() {
                return sx2.m19185q("NotesCompletedStep(matched=", ")", this.matched);
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesFailedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesFailedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final NotesFailedStep INSTANCE = new NotesFailedStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private NotesFailedStep() {
                super(r0, TiyRep.NOTES, null);
                C2443hi buildRepFailedMessage;
                buildRepFailedMessage = OnboardingContractKt.buildRepFailedMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotesFailedStep);
            }

            public int hashCode() {
                return 1606783042;
            }

            public String toString() {
                return "NotesFailedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesProcessingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesProcessingStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final NotesProcessingStep INSTANCE = new NotesProcessingStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private NotesProcessingStep() {
                super(r0, TiyRep.NOTES, null);
                C2443hi buildRepProcessingMessage;
                buildRepProcessingMessage = OnboardingContractKt.buildRepProcessingMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotesProcessingStep);
            }

            public int hashCode() {
                return -152806504;
            }

            public String toString() {
                return "NotesProcessingStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesRecordingStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesRecordingStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final NotesRecordingStep INSTANCE = new NotesRecordingStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private NotesRecordingStep() {
                super(r0, TiyRep.NOTES, null);
                C2443hi buildRepRecordingMessage;
                buildRepRecordingMessage = OnboardingContractKt.buildRepRecordingMessage();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotesRecordingStep);
            }

            public int hashCode() {
                return -986718684;
            }

            public String toString() {
                return "NotesRecordingStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesSkippedStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesSkippedStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final NotesSkippedStep INSTANCE = new NotesSkippedStep();

            private NotesSkippedStep() {
                super(new C2443hi(""), TiyRep.NOTES, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotesSkippedStep);
            }

            public int hashCode() {
                return -1687759453;
            }

            public String toString() {
                return "NotesSkippedStep";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep$NotesTapStep;", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class NotesTapStep extends TiyValueRepStep {
            public static final int $stable = 0;
            public static final NotesTapStep INSTANCE = new NotesTapStep();

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private NotesTapStep() {
                super(r1, r0, null);
                C2443hi buildRepTapMessage;
                TiyRep tiyRep = TiyRep.NOTES;
                buildRepTapMessage = OnboardingContractKt.buildRepTapMessage(tiyRep);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotesTapStep);
            }

            public int hashCode() {
                return 1354405910;
            }

            public String toString() {
                return "NotesTapStep";
            }
        }

        private TiyValueRepStep(C2443hi c2443hi, TiyRep tiyRep) {
            super(c2443hi, null);
            this.message = c2443hi;
            this.rep = tiyRep;
        }

        @Override // com.wispr.ui.onboarding.OnboardingStep.TIYOnboardingStep
        public C2443hi getMessage() {
            return this.message;
        }

        public final TiyRep getRep() {
            return this.rep;
        }

        public /* synthetic */ TiyValueRepStep(C2443hi c2443hi, TiyRep tiyRep, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2443hi, tiyRep);
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/TiyRep.java =====
package com.wispr.p010ui.onboarding;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/onboarding/TiyRep;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL", "NOTES", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TiyRep {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ TiyRep[] $VALUES;
    public static final TiyRep EMAIL = new TiyRep("EMAIL", 0);
    public static final TiyRep NOTES = new TiyRep("NOTES", 1);

    private static final /* synthetic */ TiyRep[] $values() {
        return new TiyRep[]{EMAIL, NOTES};
    }

    static {
        TiyRep[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private TiyRep(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static TiyRep valueOf(String str) {
        return (TiyRep) Enum.valueOf(TiyRep.class, str);
    }

    public static TiyRep[] values() {
        return (TiyRep[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/TiyRepExampleMatch.java =====
package com.wispr.p010ui.onboarding;

import com.wispr.data.experiment.GhostRecoveryConfig;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.text.C3328d;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p000.id3;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\f\u0010\f\u001a\u00020\b*\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, m14736d2 = {"Lcom/wispr/ui/onboarding/TiyRepExampleMatch;", "", "<init>", "()V", "BULLET_MARKERS", "", "", "matches", "", "rep", "Lcom/wispr/ui/onboarding/TiyRep;", "transcript", "hasBulletedLine", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TiyRepExampleMatch {
    public static final int $stable = 0;
    public static final TiyRepExampleMatch INSTANCE = new TiyRepExampleMatch();
    private static final List<String> BULLET_MARKERS = C3246b.m14801j("-", "•", GhostRecoveryConfig.WILDCARD);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    private TiyRepExampleMatch() {
    }

    private final boolean hasBulletedLine(String str) {
        CharSequence charSequence;
        str.getClass();
        id3 id3Var = new id3();
        id3Var.f21466d = str;
        VarHandle.storeStoreFence();
        while (id3Var.hasNext()) {
            String str2 = (String) id3Var.next();
            List<String> list = BULLET_MARKERS;
            if (list == null || !list.isEmpty()) {
                for (String str3 : list) {
                    str2.getClass();
                    int length = str2.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            charSequence = "";
                            break;
                        }
                        if (!CharsKt.m15153b(str2.charAt(i))) {
                            charSequence = str2.subSequence(i, str2.length());
                            break;
                        }
                        i++;
                    }
                    if (C3328d.m15213t(charSequence.toString(), str3, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean matches(TiyRep rep, String transcript) {
        rep.getClass();
        if (transcript != null) {
            boolean m15162G = StringsKt.m15162G(transcript, '\n');
            int i = WhenMappings.$EnumSwitchMapping$0[rep.ordinal()];
            if (i == 1) {
                return m15162G;
            }
            if (i != 2) {
                ra0.m18540d();
                return false;
            }
            if (m15162G && hasBulletedLine(transcript)) {
                return true;
            }
        }
        return false;
    }
}
