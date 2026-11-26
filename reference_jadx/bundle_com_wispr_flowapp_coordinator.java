
// ===== FILE: com/wispr/flowapp/coordinator/C1831a.java =====
package com.wispr.flowapp.coordinator;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.p010ui.onboarding.order.LatchingOnboardingStepOrder;
import com.wispr.p010ui.onboarding.repository.OnboardingRepository;
import com.wispr.transcription.TranscribeRepository;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* renamed from: com.wispr.flowapp.coordinator.a */
/* loaded from: classes2.dex */
public final class C1831a {

    /* renamed from: a */
    public OnboardingRepository f13785a;

    /* renamed from: b */
    public AuthenticatorRepository f13786b;

    /* renamed from: c */
    public LatchingOnboardingStepOrder f13787c;

    /* renamed from: d */
    public TranscribeRepository f13788d;

    /* renamed from: e */
    public ContextScope f13789e;

    /* renamed from: f */
    public AtomicBoolean f13790f;

    /* renamed from: a */
    public final void m6422a() {
        if (this.f13790f.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.f13789e, null, null, new OnboardingSignOutResetCoordinator$start$1(this, null), 3);
        }
    }
}

// ===== FILE: com/wispr/flowapp/coordinator/OnboardingSignOutResetCoordinator$start$1.java =====
package com.wispr.flowapp.coordinator;

import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3821w6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.coordinator.OnboardingSignOutResetCoordinator$start$1", m19201f = "OnboardingSignOutResetCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MACEDONIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
final class OnboardingSignOutResetCoordinator$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13783d;

    /* renamed from: e */
    public final /* synthetic */ C1831a f13784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingSignOutResetCoordinator$start$1(C1831a c1831a, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13784e = c1831a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingSignOutResetCoordinator$start$1(this.f13784e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((OnboardingSignOutResetCoordinator$start$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13783d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            C1831a c1831a = this.f13784e;
            SharedFlow<Unit> m5136k0 = c1831a.f13786b.m5136k0();
            C3821w6 c3821w6 = new C3821w6(10);
            c3821w6.f41010e = c1831a;
            VarHandle.storeStoreFence();
            this.f13783d = 1;
            if (m5136k0.collect(c3821w6, this) == coroutineSingletons) {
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
