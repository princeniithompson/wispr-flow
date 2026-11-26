// Package bundle: com.wispr.flowapp.coordinator (2 classes)

// ============================================================
// CLASS: com.wispr.flowapp.coordinator.AppClass_015 (orig: a)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.coordinator.AppClass_015
package com.wispr.flowapp.coordinator;

public final class AppClass_015 /* orig: a */ {
    public OnboardingRepository a;
    public AuthenticatorRepository b;
    public LatchingOnboardingStepOrder c;
    public TranscribeRepository d;
    public ContextScope e;
    public AtomicBoolean f;

    public final void a() {
        f.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_b;
        return;
      L_b:
        new OnboardingSignOutResetCoordinator$start$1(this, 0);
        BuildersKt.d(e, 0, 0, new OnboardingSignOutResetCoordinator$start$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.coordinator.OnboardingSignOutResetCoordinator$start$1
// ============================================================
package com.wispr.flowapp.coordinator;

final class OnboardingSignOutResetCoordinator$start$1 extends SuspendLambda {
    public int d;
    public final a e;

    public OnboardingSignOutResetCoordinator$start$1(a p0, nv0 p1) {
        e = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new OnboardingSignOutResetCoordinator$start$1(e, p1);
        return new OnboardingSignOutResetCoordinator$start$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        OnboardingSignOutResetCoordinator$start$1.create(p0, p1);
        OnboardingSignOutResetCoordinator$start$1.invokeSuspend(Unit.a);
        return CoroutineSingletons.d;
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-eq(d, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        b.k0();
        new w6(10);
        e = e;
        VarHandle.storeStoreFence();
        d = 1;
        AuthenticatorRepository.k0(..).collect(new w6(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_34;
        return CoroutineSingletons.d;
      L_34:
        l61.b();
        return 0;
    }

}

