
// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$enterCompleting$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.p010ui.auth.AuthSessionState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$enterCompleting$1", m19201f = "AuthViewModel.kt", m19202l = {568}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$enterCompleting$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13950d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13951e;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1719c f13952i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$enterCompleting$1(AuthViewModel authViewModel, AbstractC1719c abstractC1719c, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13951e = authViewModel;
        this.f13952i = abstractC1719c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthViewModel$enterCompleting$1(this.f13951e, this.f13952i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthViewModel$enterCompleting$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13950d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f13950d = 1;
            if (DelayKt.m15300b(AuthViewModel.COMPLETING_TIMEOUT_MS, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        AuthViewModel authViewModel = this.f13951e;
        mutableStateFlow = authViewModel._sessionState;
        if (!(mutableStateFlow.getValue() instanceof AuthSessionState.Completing)) {
            return Unit.f27308a;
        }
        boolean z = authViewModel.getAuthenticator().m10274i().getValue() instanceof InterfaceC3808vu.a;
        AbstractC1719c abstractC1719c = this.f13952i;
        if (z) {
            authViewModel.markSignedIn(abstractC1719c);
            return Unit.f27308a;
        }
        AuthViewModel.fail$default(authViewModel, abstractC1719c, new AbstractC1721e.c("Sign-in didn't finish. Please try again.", this.f13952i, null, null, 12, null), "completing_timeout", false, null, 24, null);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$launchInBrowser$2.java =====
package com.wispr.p010ui.auth.viewmodel;

import android.app.Activity;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.data.auth.AuthSessionStore;
import com.wispr.p010ui.auth.AuthClock;
import com.wispr.p010ui.auth.AuthSessionState;
import com.wispr.p010ui.auth.browser.AuthTabLaunch;
import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$launchInBrowser$2", m19201f = "AuthViewModel.kt", m19202l = {276, 281}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$launchInBrowser$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13953d;

    /* renamed from: e */
    public /* synthetic */ Object f13954e;

    /* renamed from: i */
    public final /* synthetic */ AuthViewModel.PendingLaunch f13955i;

    /* renamed from: v */
    public final /* synthetic */ AuthViewModel f13956v;

    /* renamed from: w */
    public final /* synthetic */ Activity f13957w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$launchInBrowser$2$1", m19201f = "AuthViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$launchInBrowser$2$1 */
    final class C19861 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ AuthViewModel f13958d;

        /* renamed from: e */
        public final /* synthetic */ AuthViewModel.PendingLaunch f13959e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19861(AuthViewModel authViewModel, AuthViewModel.PendingLaunch pendingLaunch, nv0 nv0Var) {
            super(2, nv0Var);
            this.f13958d = authViewModel;
            this.f13959e = pendingLaunch;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C19861(this.f13958d, this.f13959e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C19861) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AuthSessionStore authSessionStore;
            AuthClock authClock;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            AuthViewModel authViewModel = this.f13958d;
            authSessionStore = authViewModel.authSessionStore;
            String name = this.f13959e.getProvider().getName();
            authClock = authViewModel.clock;
            authSessionStore.m5763e(name, authClock.wallTimeMs());
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$launchInBrowser$2(AuthViewModel.PendingLaunch pendingLaunch, AuthViewModel authViewModel, Activity activity, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13955i = pendingLaunch;
        this.f13956v = authViewModel;
        this.f13957w = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        AuthViewModel$launchInBrowser$2 authViewModel$launchInBrowser$2 = new AuthViewModel$launchInBrowser$2(this.f13955i, this.f13956v, this.f13957w, nv0Var);
        authViewModel$launchInBrowser$2.f13954e = obj;
        return authViewModel$launchInBrowser$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthViewModel$launchInBrowser$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r3 == r2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0068, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r3, r10, r20) == r2) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        AuthTabLauncher authTabLauncher;
        Object launch;
        long j2;
        boolean z;
        AuthSessionStore authSessionStore;
        long j3;
        MutableStateFlow mutableStateFlow;
        long j4;
        AuthSessionStore authSessionStore2;
        long j5;
        MutableStateFlow mutableStateFlow2;
        AuthClock authClock;
        MutableStateFlow mutableStateFlow3;
        Map baseProperties;
        AuthSessionStore authSessionStore3;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13954e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13953d;
        AuthViewModel.PendingLaunch pendingLaunch = this.f13955i;
        AuthViewModel authViewModel = this.f13956v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            long attemptId = pendingLaunch.getAttemptId();
            j = authViewModel.currentAttemptId;
            if (attemptId != j) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9160j("#auth: dropping a stale ", pendingLaunch.getProvider().getName(), " launch pre-launcher"), (Throwable) null, 4, (Object) null);
                return Unit.f27308a;
            }
            if (!pendingLaunch.isDeviceCode()) {
                DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                C19861 c19861 = new C19861(authViewModel, pendingLaunch, null);
                this.f13954e = coroutineScope;
                this.f13953d = 1;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                launch = obj;
                AuthTabLaunch authTabLaunch = (AuthTabLaunch) launch;
                Objects.checkIndex(0, 3);
                if (authTabLaunch != null) {
                    if (authTabLaunch instanceof AuthTabLaunch.Launched) {
                        long attemptId2 = pendingLaunch.getAttemptId();
                        j5 = authViewModel.currentAttemptId;
                        if (attemptId2 != j5) {
                            authSessionStore3 = authViewModel.authSessionStore;
                            authSessionStore3.m5761c();
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9160j("#auth: ", pendingLaunch.getProvider().getName(), " tab opened after cancel; skipping state write"), (Throwable) null, 4, (Object) null);
                            return Unit.f27308a;
                        }
                        mutableStateFlow2 = authViewModel._sessionState;
                        AbstractC1719c provider = pendingLaunch.getProvider();
                        authClock = authViewModel.clock;
                        mutableStateFlow2.setValue(new AuthSessionState.InBrowser(provider, authClock.elapsedRealtimeMs(), false, pendingLaunch.isDeviceCode(), 4, null));
                        mutableStateFlow3 = authViewModel._pendingLaunch;
                        mutableStateFlow3.setValue(null);
                        authViewModel.rearmedLaunch = false;
                        baseProperties = authViewModel.baseProperties(pendingLaunch.getProvider(), pendingLaunch.isDeviceCode());
                        MapBuilder mapBuilder = new MapBuilder();
                        AuthTabLaunch.Launched launched = (AuthTabLaunch.Launched) authTabLaunch;
                        mapBuilder.put(AnalyticsEvent.Property.AUTH_LAUNCH_MODE.getKey(), launched.getMode().getAnalyticsValue());
                        String handlerPackage = launched.getHandlerPackage();
                        if (handlerPackage != null) {
                            mapBuilder.put(AnalyticsEvent.Property.AUTH_HANDLER_PACKAGE.getKey(), handlerPackage);
                        }
                        mapBuilder.putAll(launched.getReport().analyticsProperties());
                        authViewModel.capture(new AnalyticsEvent.AuthAnalyticsEvent.BrowserLaunched(C3248c.m14842j(baseProperties, mapBuilder.m14824b())));
                    } else if (authTabLaunch instanceof AuthTabLaunch.Failed) {
                        long attemptId3 = pendingLaunch.getAttemptId();
                        j2 = authViewModel.currentAttemptId;
                        if (attemptId3 != j2) {
                            authSessionStore2 = authViewModel.authSessionStore;
                            authSessionStore2.m5761c();
                            return Unit.f27308a;
                        }
                        AuthTabLaunch.Failed failed = (AuthTabLaunch.Failed) authTabLaunch;
                        if (failed.getReason() == AuthTabLauncher.FailureReason.HOST_UNAVAILABLE) {
                            z = authViewModel.rearmedLaunch;
                            if (!z) {
                                authSessionStore = authViewModel.authSessionStore;
                                authSessionStore.m5761c();
                                authViewModel.rearmedLaunch = true;
                                j3 = authViewModel.nextLaunchId;
                                authViewModel.nextLaunchId = j3 + 1;
                                mutableStateFlow = authViewModel._pendingLaunch;
                                j4 = authViewModel.nextLaunchId;
                                mutableStateFlow.setValue(AuthViewModel.PendingLaunch.copy$default(this.f13955i, j4, 0L, null, null, false, 30, null));
                            }
                        }
                        AuthViewModel.fail$default(authViewModel, pendingLaunch.getProvider(), new AbstractC1721e.c("Couldn't open the sign-in page. Please try again.", pendingLaunch.getProvider(), null, null, 12, null), failed.getReason().getAnalyticsValue(), pendingLaunch.isDeviceCode(), null, 16, null);
                    }
                    return Unit.f27308a;
                }
                ra0.m18540d();
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        authTabLauncher = authViewModel.authTabLauncher;
        String url = pendingLaunch.getUrl();
        boolean z2 = !pendingLaunch.isDeviceCode();
        this.f13954e = coroutineScope;
        this.f13953d = 2;
        launch = authTabLauncher.launch(this.f13957w, url, z2, this);
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$signInWithApple$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m14736d2 = {"Lcom/wispr/auth/e;", "<anonymous>", "()Lcom/wispr/auth/e;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$signInWithApple$1", m19201f = "AuthViewModel.kt", m19202l = {118}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$signInWithApple$1 extends SuspendLambda implements Function1<nv0<? super AbstractC1721e>, Object> {

    /* renamed from: d */
    public int f13960d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$signInWithApple$1(AuthViewModel authViewModel, nv0 nv0Var) {
        super(1, nv0Var);
        this.f13961e = authViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new AuthViewModel$signInWithApple$1(this.f13961e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AuthViewModel$signInWithApple$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13960d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        C2293ev authenticator = this.f13961e.getAuthenticator();
        this.f13960d = 1;
        Object m10284s = authenticator.m10284s(this);
        return m10284s == coroutineSingletons ? coroutineSingletons : m10284s;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$signInWithGoogle$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m14736d2 = {"Lcom/wispr/auth/e;", "<anonymous>", "()Lcom/wispr/auth/e;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$signInWithGoogle$1", m19201f = "AuthViewModel.kt", m19202l = {114}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$signInWithGoogle$1 extends SuspendLambda implements Function1<nv0<? super AbstractC1721e>, Object> {

    /* renamed from: d */
    public int f13962d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13963e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$signInWithGoogle$1(AuthViewModel authViewModel, nv0 nv0Var) {
        super(1, nv0Var);
        this.f13963e = authViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new AuthViewModel$signInWithGoogle$1(this.f13963e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AuthViewModel$signInWithGoogle$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13962d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        C2293ev authenticator = this.f13963e.getAuthenticator();
        this.f13962d = 1;
        Object m10286u = authenticator.m10286u(this);
        return m10286u == coroutineSingletons ? coroutineSingletons : m10286u;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$signInWithMicrosoft$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m14736d2 = {"Lcom/wispr/auth/e;", "<anonymous>", "()Lcom/wispr/auth/e;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$signInWithMicrosoft$1", m19201f = "AuthViewModel.kt", m19202l = {116}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$signInWithMicrosoft$1 extends SuspendLambda implements Function1<nv0<? super AbstractC1721e>, Object> {

    /* renamed from: d */
    public int f13964d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$signInWithMicrosoft$1(AuthViewModel authViewModel, nv0 nv0Var) {
        super(1, nv0Var);
        this.f13965e = authViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new AuthViewModel$signInWithMicrosoft$1(this.f13965e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AuthViewModel$signInWithMicrosoft$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13964d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        C2293ev authenticator = this.f13965e.getAuthenticator();
        this.f13964d = 1;
        Object m10287v = authenticator.m10287v(this);
        return m10287v == coroutineSingletons ? coroutineSingletons : m10287v;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$signInWithSso$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m14736d2 = {"Lcom/wispr/auth/e;", "<anonymous>", "()Lcom/wispr/auth/e;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$signInWithSso$1", m19201f = "AuthViewModel.kt", m19202l = {120}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$signInWithSso$1 extends SuspendLambda implements Function1<nv0<? super AbstractC1721e>, Object> {

    /* renamed from: d */
    public int f13966d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13967e;

    /* renamed from: i */
    public final /* synthetic */ String f13968i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$signInWithSso$1(AuthViewModel authViewModel, String str, nv0 nv0Var) {
        super(1, nv0Var);
        this.f13967e = authViewModel;
        this.f13968i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(nv0 nv0Var) {
        return new AuthViewModel$signInWithSso$1(this.f13967e, this.f13968i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AuthViewModel$signInWithSso$1) create((nv0) obj)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13966d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        C2293ev authenticator = this.f13967e.getAuthenticator();
        this.f13966d = 1;
        Object m10288w = authenticator.m10288w(this.f13968i, this);
        return m10288w == coroutineSingletons ? coroutineSingletons : m10288w;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel$startOAuth$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$startOAuth$1", m19201f = "AuthViewModel.kt", m19202l = {170}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthViewModel$startOAuth$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ long f13969A;

    /* renamed from: d */
    public int f13970d;

    /* renamed from: e */
    public /* synthetic */ Object f13971e;

    /* renamed from: i */
    public final /* synthetic */ AuthViewModel f13972i;

    /* renamed from: v */
    public final /* synthetic */ AbstractC1719c f13973v;

    /* renamed from: w */
    public final /* synthetic */ Function1 f13974w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthViewModel$startOAuth$1(AuthViewModel authViewModel, AbstractC1719c abstractC1719c, Function1 function1, long j, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13972i = authViewModel;
        this.f13973v = abstractC1719c;
        this.f13974w = function1;
        this.f13969A = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        AuthViewModel$startOAuth$1 authViewModel$startOAuth$1 = new AuthViewModel$startOAuth$1(this.f13972i, this.f13973v, this.f13974w, this.f13969A, nv0Var);
        authViewModel$startOAuth$1.f13971e = obj;
        return authViewModel$startOAuth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthViewModel$startOAuth$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f13971e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13970d;
        AuthViewModel authViewModel = this.f13972i;
        AbstractC1719c abstractC1719c = this.f13973v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authViewModel.capture(new AnalyticsEvent.AuthAnalyticsEvent.SignInStarted(AuthViewModel.baseProperties$default(authViewModel, abstractC1719c, false, 2, null)));
            this.f13971e = coroutineScope;
            this.f13970d = 1;
            obj = this.f13974w.invoke(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        AbstractC1721e abstractC1721e = (AbstractC1721e) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth viewmodel " + abstractC1719c.getName() + " result = " + f35.f17688a.getOrCreateKotlinClass(abstractC1721e.getClass()).getSimpleName());
        authViewModel.handleAuthResult(this.f13969A, abstractC1719c, abstractC1721e);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel.java =====
package com.wispr.p010ui.auth.viewmodel;

import android.app.Activity;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.data.auth.AuthSessionStore;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.flowapp.sentry.JourneyOutcome;
import com.wispr.p010ui.auth.AuthClock;
import com.wispr.p010ui.auth.AuthSessionState;
import com.wispr.p010ui.auth.AuthSessionStateKt;
import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C0623av;
import p000.C0660bv;
import p000.C2213cu;
import p000.C2255du;
import p000.C2293ev;
import p000.InterfaceC3808vu;
import p000.bw6;
import p000.db0;
import p000.dp6;
import p000.fp6;
import p000.l61;
import p000.nb1;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;
import p000.u01;
import p000.ui4;
import p000.um3;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0004\u008f\u0001\u0090\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0010J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000e¢\u0006\u0004\b6\u0010\u0010J\r\u00107\u001a\u00020\u000e¢\u0006\u0004\b7\u0010\u0010J\r\u00108\u001a\u00020\u000e¢\u0006\u0004\b8\u0010\u0010J5\u0010>\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u001c\u0010=\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:\u0012\u0006\u0012\u0004\u0018\u00010<09H\u0002¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010A\u001a\u00020;H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00192\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00192\u0006\u0010G\u001a\u00020F2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u001cH\u0002¢\u0006\u0004\bK\u0010\u001fJ\u0017\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bR\u0010)J\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bW\u0010)J\u000f\u0010X\u001a\u00020\u000eH\u0002¢\u0006\u0004\bX\u0010\u0010J=\u0010^\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010Z\u001a\u00020Y2\u0006\u0010[\u001a\u00020\u00132\b\b\u0002\u0010\\\u001a\u00020\u00192\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ/\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020<0f2\b\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010\\\u001a\u00020\u0019H\u0002¢\u0006\u0004\bg\u0010hJ#\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020<0f2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010m\u001a\u00020\u000e2\u0006\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bm\u0010nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010o\u001a\u0004\bp\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010sR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010uR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020b0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020b0y8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010xR \u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0y8\u0006¢\u0006\r\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010}R\u0018\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008a\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0085\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0085\u0001¨\u0006\u0091\u0001"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/AuthViewModel;", "Ldp6;", "Lev;", "authenticator", "Lcom/wispr/data/auth/AuthSessionStore;", "authSessionStore", "Lcom/wispr/ui/auth/browser/AuthTabLauncher;", "authTabLauncher", "Lcom/wispr/ui/auth/AuthClock;", "clock", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lev;Lcom/wispr/data/auth/AuthSessionStore;Lcom/wispr/ui/auth/browser/AuthTabLauncher;Lcom/wispr/ui/auth/AuthClock;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "signInWithGoogle", "()V", "signInWithMicrosoft", "signInWithApple", "", CustomerIoInteractor.TRAIT_EMAIL, "signInWithSso", "(Ljava/lang/String;)V", "retryLastProvider", "ssoEmail", "", "retryAfterBrowserFailure", "(Ljava/lang/String;)Z", "", "launchId", "claimLaunch", "(J)Z", "Landroid/app/Activity;", "activity", "Lcom/wispr/ui/auth/viewmodel/AuthViewModel$PendingLaunch;", "launch", "launchInBrowser", "(Landroid/app/Activity;Lcom/wispr/ui/auth/viewmodel/AuthViewModel$PendingLaunch;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/c;", "provider", "onAuthDeepLinkReceived", "(Lcom/wispr/auth/c;)V", "onReturnedFromBrowser", "Lnb1;", JourneyOutcome.FAILURE, "onDeviceCodeFailed", "(Lnb1;)V", "Lu01;", "onDeepLinkFailed", "(Lu01;)V", "Ldu;", "landing", "onAuthErrorLink", "(Ldu;)V", "restorePendingSession", "cancelSession", "clearError", "Lkotlin/Function1;", "Lnv0;", "Lcom/wispr/auth/e;", "", "request", "startOAuth", "(Lcom/wispr/auth/c;Lkotlin/jvm/functions/Function1;)V", "attemptId", "result", "handleAuthResult", "(JLcom/wispr/auth/c;Lcom/wispr/auth/e;)V", "isColdStartFailure", "(Lu01;)Z", "Lcom/wispr/ui/auth/AuthSessionState$InBrowser;", "state", "endAttemptOnErrorLink", "(Lcom/wispr/ui/auth/AuthSessionState$InBrowser;Ldu;)Z", "linkElapsedMs", "isRecentLink", "Lcu;", CustomerIOPushNotificationHandler.DEEP_LINK_KEY, "enterFailedInBrowser", "(Lcu;)V", "bookAbandoned", "(Lcom/wispr/ui/auth/AuthSessionState$InBrowser;)V", "enterCompleting", "Lvu;", "status", "onAuthStatusChanged", "(Lvu;)V", "markSignedIn", "resetToIdle", "Lcom/wispr/auth/e$c;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "stage", "deviceCode", "reason", "fail", "(Lcom/wispr/auth/c;Lcom/wispr/auth/e$c;Ljava/lang/String;ZLjava/lang/String;)V", "enterFailed", "(Lcom/wispr/auth/e$c;)V", "Lcom/wispr/ui/auth/AuthSessionState;", bw6.TERMINAL, "endAttempt", "(Lcom/wispr/ui/auth/AuthSessionState;)V", "", "baseProperties", "(Lcom/wispr/auth/c;Z)Ljava/util/Map;", "elapsedProperties", "(Lcom/wispr/ui/auth/AuthSessionState$InBrowser;)Ljava/util/Map;", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "event", "capture", "(Lcom/wispr/shared/analytics/AnalyticsEvent;)V", "Lev;", "getAuthenticator", "()Lev;", "Lcom/wispr/data/auth/AuthSessionStore;", "Lcom/wispr/ui/auth/browser/AuthTabLauncher;", "Lcom/wispr/ui/auth/AuthClock;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_sessionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "_pendingLaunch", "pendingLaunch", "getPendingLaunch", "Ljava/util/concurrent/atomic/AtomicLong;", "claimedLaunchId", "Ljava/util/concurrent/atomic/AtomicLong;", "nextLaunchId", "J", "rearmedLaunch", "Z", "Lkotlinx/coroutines/Job;", "completingTimeoutJob", "Lkotlinx/coroutines/Job;", "requestJob", "currentAttemptId", "createdAtElapsedMs", "Companion", "PendingLaunch", "bv", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthViewModel extends dp6 {
    public static final int $stable = 8;

    @Deprecated
    public static final long COLD_START_FAILURE_MAX_AGE_MS = 60000;

    @Deprecated
    public static final long COMPLETING_TIMEOUT_MS = 20000;
    private static final C0660bv Companion = new C0660bv();

    @Deprecated
    public static final long NO_LAUNCH_CLAIMED = 0;
    private final MutableStateFlow<PendingLaunch> _pendingLaunch;
    private final MutableStateFlow<AuthSessionState> _sessionState;
    private final AnalyticsInteractor analyticsInteractor;
    private final AuthSessionStore authSessionStore;
    private final AuthTabLauncher authTabLauncher;
    private final C2293ev authenticator;
    private final AtomicLong claimedLaunchId;
    private final AuthClock clock;
    private Job completingTimeoutJob;
    private final long createdAtElapsedMs;
    private long currentAttemptId;
    private long nextLaunchId;
    private final StateFlow<PendingLaunch> pendingLaunch;
    private boolean rearmedLaunch;
    private Job requestJob;
    private final StateFlow<AuthSessionState> sessionState;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$1", m19201f = "AuthViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LINGALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$1 */
    public static final class C19811 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13939d;

        public C19811(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AuthViewModel.this.new C19811(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19811) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13939d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthViewModel authViewModel = AuthViewModel.this;
                SharedFlow<AbstractC1719c> m10272g = authViewModel.getAuthenticator().m10272g();
                C0623av c0623av = new C0623av(0);
                c0623av.f7178e = authViewModel;
                VarHandle.storeStoreFence();
                this.f13939d = 1;
                if (m10272g.collect(c0623av, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$2", m19201f = "AuthViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$2 */
    public static final class C19822 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13941d;

        public C19822(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AuthViewModel.this.new C19822(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19822) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13941d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthViewModel authViewModel = AuthViewModel.this;
                SharedFlow<nb1> m10276k = authViewModel.getAuthenticator().m10276k();
                C0623av c0623av = new C0623av(i2);
                c0623av.f7178e = authViewModel;
                VarHandle.storeStoreFence();
                this.f13941d = 1;
                if (m10276k.collect(c0623av, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$3", m19201f = "AuthViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$3 */
    public static final class C19833 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13943d;

        public C19833(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AuthViewModel.this.new C19833(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19833) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13943d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthViewModel authViewModel = AuthViewModel.this;
                StateFlow<u01> m10275j = authViewModel.getAuthenticator().m10275j();
                C0623av c0623av = new C0623av(2);
                c0623av.f7178e = authViewModel;
                VarHandle.storeStoreFence();
                this.f13943d = 1;
                if (m10275j.collect(c0623av, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$4", m19201f = "AuthViewModel.kt", m19202l = {107}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$4 */
    public static final class C19844 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13945d;

        public C19844(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AuthViewModel.this.new C19844(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19844) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13945d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthViewModel authViewModel = AuthViewModel.this;
                StateFlow<C2255du> m10273h = authViewModel.getAuthenticator().m10273h();
                C0623av c0623av = new C0623av(3);
                c0623av.f7178e = authViewModel;
                VarHandle.storeStoreFence();
                this.f13945d = 1;
                if (m10273h.collect(c0623av, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.auth.viewmodel.AuthViewModel$5", m19201f = "AuthViewModel.kt", m19202l = {110}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.auth.viewmodel.AuthViewModel$5 */
    public static final class C19855 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f13947d;

        public C19855(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return AuthViewModel.this.new C19855(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C19855) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f13947d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthViewModel authViewModel = AuthViewModel.this;
                StateFlow<InterfaceC3808vu> m10274i = authViewModel.getAuthenticator().m10274i();
                C0623av c0623av = new C0623av(4);
                c0623av.f7178e = authViewModel;
                VarHandle.storeStoreFence();
                this.f13947d = 1;
                if (m10274i.collect(c0623av, this) == coroutineSingletons) {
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

    public AuthViewModel(C2293ev c2293ev, AuthSessionStore authSessionStore, AuthTabLauncher authTabLauncher, AuthClock authClock, AnalyticsInteractor analyticsInteractor) {
        c2293ev.getClass();
        authSessionStore.getClass();
        authTabLauncher.getClass();
        authClock.getClass();
        analyticsInteractor.getClass();
        this.authenticator = c2293ev;
        this.authSessionStore = authSessionStore;
        this.authTabLauncher = authTabLauncher;
        this.clock = authClock;
        this.analyticsInteractor = analyticsInteractor;
        MutableStateFlow<AuthSessionState> m15518a = StateFlowKt.m15518a(AuthSessionState.Idle.INSTANCE);
        this._sessionState = m15518a;
        this.sessionState = FlowKt.m15459b(m15518a);
        MutableStateFlow<PendingLaunch> m15518a2 = StateFlowKt.m15518a(null);
        this._pendingLaunch = m15518a2;
        this.pendingLaunch = FlowKt.m15459b(m15518a2);
        this.claimedLaunchId = new AtomicLong(0L);
        this.createdAtElapsedMs = authClock.elapsedRealtimeMs();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19811(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19822(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19833(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19844(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C19855(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> baseProperties(AbstractC1719c provider, boolean deviceCode) {
        MapBuilder mapBuilder = new MapBuilder();
        if (provider != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_PROVIDER.getKey(), provider.getName());
        }
        if (deviceCode) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_METHOD.getKey(), nb1.f32135d);
        }
        return mapBuilder.m14824b();
    }

    public static /* synthetic */ Map baseProperties$default(AuthViewModel authViewModel, AbstractC1719c abstractC1719c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return authViewModel.baseProperties(abstractC1719c, z);
    }

    private final void bookAbandoned(AuthSessionState.InBrowser state) {
        this.authSessionStore.m5761c();
        capture(new AnalyticsEvent.AuthAnalyticsEvent.SignInAbandoned(C3248c.m14842j(C3248c.m14842j(baseProperties(state.getProvider(), state.isDeviceCode()), elapsedProperties(state)), C3248c.m14838f(new Pair(AnalyticsEvent.Property.AUTH_STAGE.getKey(), AuthSessionStateKt.getStageName(state)), new Pair(AnalyticsEvent.Property.AUTH_RESUMED_FROM_PROCESS_DEATH.getKey(), Boolean.valueOf(state.getResumedFromProcessDeath()))))));
        this._sessionState.setValue(AuthSessionState.Idle.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void capture(AnalyticsEvent event) {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, event, null, null, null, null, 30, null);
    }

    private final Map<String, Object> elapsedProperties(AuthSessionState.InBrowser state) {
        return state.getResumedFromProcessDeath() ? C3248c.m14835c() : um3.m19856b(new Pair(AnalyticsEvent.Property.AUTH_ELAPSED_MS.getKey(), Long.valueOf(this.clock.elapsedRealtimeMs() - state.getStartedAtElapsedMs())));
    }

    private final void endAttempt(AuthSessionState terminal) {
        this.authenticator.m10266a();
        Job job = this.completingTimeoutJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.completingTimeoutJob = null;
        this.rearmedLaunch = false;
        this.authSessionStore.m5761c();
        this._pendingLaunch.setValue(null);
        this._sessionState.setValue(terminal);
    }

    private final boolean endAttemptOnErrorLink(AuthSessionState.InBrowser state, C2255du landing) {
        if (state.isDeviceCode() || !Intrinsics.m14858c(landing.m9651f().m8938e(), state.getProvider()) || landing.m9650e() < state.getStartedAtElapsedMs() || !this.authenticator.m10269d(landing)) {
            return false;
        }
        enterFailedInBrowser(landing.m9651f());
        return true;
    }

    private final void enterCompleting(AbstractC1719c provider) {
        if (this.authenticator.m10274i().getValue() instanceof InterfaceC3808vu.a) {
            markSignedIn(provider);
            return;
        }
        this._sessionState.setValue(new AuthSessionState.Completing(provider, false, 2, null));
        Job job = this.completingTimeoutJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.completingTimeoutJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new AuthViewModel$enterCompleting$1(this, provider, null), 3);
    }

    private final void enterFailed(AbstractC1721e.c error) {
        endAttempt(new AuthSessionState.Failed(error));
    }

    private final void enterFailedInBrowser(C2213cu link) {
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: ", link.m8938e().getName(), " sign-in failed in the browser, showing why"), (Throwable) null, 4, (Object) null);
        endAttempt(new AuthSessionState.FailedInBrowser(link.m8938e(), link.m8939f()));
    }

    private final void fail(AbstractC1719c provider, AbstractC1721e.c error, String stage, boolean deviceCode, String reason) {
        enterFailed(error);
        Map<String, Object> baseProperties = baseProperties(provider, deviceCode);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.AUTH_STAGE.getKey(), stage);
        Integer m5235g = error.m5235g();
        if (m5235g != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_HTTP_CODE.getKey(), Integer.valueOf(m5235g.intValue()));
        }
        if (reason == null) {
            reason = error.m5238j();
        }
        if (reason != null) {
            mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason);
        }
        capture(new AnalyticsEvent.AuthAnalyticsEvent.SignInFailed(C3248c.m14842j(baseProperties, mapBuilder.m14824b())));
    }

    public static /* synthetic */ void fail$default(AuthViewModel authViewModel, AbstractC1719c abstractC1719c, AbstractC1721e.c cVar, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str2 = null;
        }
        authViewModel.fail(abstractC1719c, cVar, str, z2, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAuthResult(long attemptId, AbstractC1719c provider, AbstractC1721e result) {
        if (attemptId != this.currentAttemptId) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: dropping a result for a superseded ", provider.getName(), " attempt"), (Throwable) null, 4, (Object) null);
            return;
        }
        Objects.checkIndex(0, 6);
        if (result != null) {
            if (result instanceof AbstractC1721e.e) {
                capture(new AnalyticsEvent.AuthAnalyticsEvent.RedirectReceived(baseProperties$default(this, provider, false, 2, null)));
                long j = this.nextLaunchId + 1;
                this.nextLaunchId = j;
                this._pendingLaunch.setValue(new PendingLaunch(j, attemptId, provider, ((AbstractC1721e.e) result).m5246d(), false, 16, null));
                return;
            }
            if (result instanceof AbstractC1721e.a) {
                capture(new AnalyticsEvent.AuthAnalyticsEvent.RedirectReceived(baseProperties(provider, true)));
                long j2 = this.nextLaunchId + 1;
                this.nextLaunchId = j2;
                this._pendingLaunch.setValue(new PendingLaunch(j2, attemptId, provider, ((AbstractC1721e.a) result).m5222d(), true));
                return;
            }
            if (result instanceof AbstractC1721e.b) {
                enterCompleting(provider);
                return;
            }
            if (result instanceof AbstractC1721e.d) {
                fail$default(this, provider, new AbstractC1721e.c("Unexpected response. Please try again.", provider, null, AbstractC1721e.c.f11923f, 4, null), "request", false, null, 24, null);
                return;
            }
            if (result instanceof AbstractC1721e.c) {
                fail$default(this, provider, (AbstractC1721e.c) result, "request", false, null, 24, null);
                return;
            }
        }
        ra0.m18540d();
    }

    private final boolean isColdStartFailure(u01 failure) {
        long m19645f = failure.m19645f();
        return m19645f != 0 && m19645f == this.authenticator.m10277l() && m19645f <= this.createdAtElapsedMs && isRecentLink(m19645f);
    }

    private final boolean isRecentLink(long linkElapsedMs) {
        long elapsedRealtimeMs = this.clock.elapsedRealtimeMs() - linkElapsedMs;
        return 0 <= elapsedRealtimeMs && elapsedRealtimeMs < 60001;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markSignedIn(AbstractC1719c provider) {
        Job job = this.completingTimeoutJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.completingTimeoutJob = null;
        this._sessionState.setValue(new AuthSessionState.Completing(provider, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAuthStatusChanged(InterfaceC3808vu status) {
        Object value = this._sessionState.getValue();
        AuthSessionState.Completing completing = value instanceof AuthSessionState.Completing ? (AuthSessionState.Completing) value : null;
        if (completing == null) {
            return;
        }
        if ((status instanceof InterfaceC3808vu.a) && !completing.getSignedIn()) {
            markSignedIn(completing.getProvider());
        } else if ((status instanceof InterfaceC3808vu.b) && completing.getSignedIn()) {
            resetToIdle();
        }
    }

    private final void resetToIdle() {
        this.currentAttemptId++;
        Job job = this.requestJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.requestJob = null;
        this.authenticator.m10266a();
        Job job2 = this.completingTimeoutJob;
        if (job2 != null) {
            job2.mo15328e(null);
        }
        this.completingTimeoutJob = null;
        this.rearmedLaunch = false;
        this.authSessionStore.m5761c();
        this._pendingLaunch.setValue(null);
        this._sessionState.setValue(AuthSessionState.Idle.INSTANCE);
    }

    private final void startOAuth(AbstractC1719c provider, Function1<? super nv0<? super AbstractC1721e>, ? extends Object> request) {
        if (AuthSessionStateKt.isAttemptInFlight((AuthSessionState) this._sessionState.getValue())) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: ignoring ", provider.getName(), " tap, an attempt is already in flight"), (Throwable) null, 4, (Object) null);
            return;
        }
        long j = this.currentAttemptId + 1;
        this.currentAttemptId = j;
        this._sessionState.setValue(new AuthSessionState.Requesting(provider));
        this.requestJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new AuthViewModel$startOAuth$1(this, provider, request, j, null), 3);
    }

    public final void cancelSession() {
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (!(authSessionState instanceof AuthSessionState.InBrowser)) {
            resetToIdle();
            return;
        }
        this.authenticator.m10266a();
        AuthSessionState.InBrowser inBrowser = (AuthSessionState.InBrowser) authSessionState;
        if (!inBrowser.isDeviceCode()) {
            onReturnedFromBrowser();
        } else {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: device-code login cancelled from the waiting surface");
            bookAbandoned(inBrowser);
        }
    }

    public final boolean claimLaunch(long launchId) {
        long j;
        do {
            j = this.claimedLaunchId.get();
            if (launchId <= j) {
                return false;
            }
        } while (!this.claimedLaunchId.compareAndSet(j, launchId));
        return true;
    }

    public final void clearError() {
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        Objects.checkIndex(0, 3);
        if (authSessionState == null) {
            return;
        }
        if ((authSessionState instanceof AuthSessionState.Failed) || (authSessionState instanceof AuthSessionState.FailedInBrowser)) {
            resetToIdle();
        }
    }

    public final C2293ev getAuthenticator() {
        return this.authenticator;
    }

    public final StateFlow<PendingLaunch> getPendingLaunch() {
        return this.pendingLaunch;
    }

    public final StateFlow<AuthSessionState> getSessionState() {
        return this.sessionState;
    }

    public final Object launchInBrowser(Activity activity, PendingLaunch pendingLaunch, nv0<? super Unit> nv0Var) {
        Object m15243g = BuildersKt.m15243g(NonCancellable.f28653d, new AuthViewModel$launchInBrowser$2(pendingLaunch, this, activity, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    public final void onAuthDeepLinkReceived(AbstractC1719c provider) {
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (AuthSessionStateKt.isAttemptInFlight(authSessionState)) {
            AbstractC1719c provider2 = AuthSessionStateKt.getProvider(authSessionState);
            if (provider2 != null) {
                provider = provider2;
            } else if (provider == null) {
                return;
            }
            this.authSessionStore.m5761c();
            enterCompleting(provider);
        }
    }

    public final void onAuthErrorLink(C2255du landing) {
        landing.getClass();
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (authSessionState instanceof AuthSessionState.InBrowser) {
            endAttemptOnErrorLink((AuthSessionState.InBrowser) authSessionState, landing);
        } else if (Intrinsics.m14858c(authSessionState, AuthSessionState.Idle.INSTANCE) && isRecentLink(landing.m9650e()) && this.authenticator.m10269d(landing)) {
            enterFailedInBrowser(landing.m9651f());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if (r0.getSignedIn() == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDeepLinkFailed(u01 failure) {
        AbstractC1719c abstractC1719c;
        AbstractC1719c abstractC1719c2;
        failure.getClass();
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (authSessionState instanceof AuthSessionState.Completing) {
            AuthSessionState.Completing completing = (AuthSessionState.Completing) authSessionState;
            abstractC1719c2 = completing.getProvider();
        } else if (Intrinsics.m14858c(authSessionState, AuthSessionState.Idle.INSTANCE)) {
            AbstractC1719c m19647h = failure.m19647h();
            if (isColdStartFailure(failure)) {
                abstractC1719c2 = m19647h;
                abstractC1719c = abstractC1719c2;
            }
            abstractC1719c2 = null;
            abstractC1719c = abstractC1719c2;
        } else {
            abstractC1719c = null;
        }
        if (abstractC1719c != null && this.authenticator.m10270e(failure)) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: ", abstractC1719c.getName(), " deep link refused or not adopted, surfacing the error"), (Throwable) null, 4, (Object) null);
            enterFailed(new AbstractC1721e.c(failure.m19646g(), abstractC1719c, null, null, 12, null));
        }
    }

    public final void onDeviceCodeFailed(nb1 failure) {
        failure.getClass();
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (authSessionState instanceof AuthSessionState.InBrowser) {
            AuthSessionState.InBrowser inBrowser = (AuthSessionState.InBrowser) authSessionState;
            if (inBrowser.isDeviceCode()) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: device-code login failed, surfacing to the waiting surface", (Throwable) null, 4, (Object) null);
                fail(inBrowser.getProvider(), new AbstractC1721e.c(failure.m16903e(), inBrowser.getProvider(), null, null, 12, null), "device_code_poll", true, failure.m16904f());
            }
        }
    }

    public final void onReturnedFromBrowser() {
        AuthSessionState authSessionState = (AuthSessionState) this._sessionState.getValue();
        if (authSessionState instanceof AuthSessionState.InBrowser) {
            AuthSessionState.InBrowser inBrowser = (AuthSessionState.InBrowser) authSessionState;
            if (inBrowser.isDeviceCode()) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: returned from device-code browser; the poll owns the terminal state");
                return;
            }
            C2255du c2255du = (C2255du) this.authenticator.m10273h().getValue();
            if (c2255du == null || !endAttemptOnErrorLink(inBrowser, c2255du)) {
                if (this.authenticator.m10277l() >= inBrowser.getStartedAtElapsedMs()) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: deep link already landed for this attempt, not an abandonment");
                } else {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: returned from browser without a deep link, ending attempt");
                    bookAbandoned(inBrowser);
                }
            }
        }
    }

    public final void restorePendingSession() {
        ui4 m5762d;
        AbstractC1719c m5209a;
        if (!Intrinsics.m14858c(this._sessionState.getValue(), AuthSessionState.Idle.INSTANCE) || (m5762d = this.authSessionStore.m5762d(this.clock.wallTimeMs())) == null || (m5209a = AbstractC1719c.INSTANCE.m5209a(m5762d.m19834e())) == null) {
            return;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: restoring " + m5209a.getName() + " attempt interrupted by process death");
        this._sessionState.setValue(new AuthSessionState.InBrowser(m5209a, this.clock.elapsedRealtimeMs(), true, false, 8, null));
        capture(new AnalyticsEvent.AuthAnalyticsEvent.SignInInterrupted(C3248c.m14842j(baseProperties$default(this, m5209a, false, 2, null), C3248c.m14838f(new Pair(AnalyticsEvent.Property.AUTH_STAGE.getKey(), "process_death"), new Pair(AnalyticsEvent.Property.AUTH_ELAPSED_MS.getKey(), Long.valueOf(this.clock.wallTimeMs() - m5762d.m19835f())), new Pair(AnalyticsEvent.Property.AUTH_RESUMED_FROM_PROCESS_DEATH.getKey(), Boolean.TRUE)))));
    }

    public final boolean retryAfterBrowserFailure(String ssoEmail) {
        AbstractC1719c provider;
        Object value = this._sessionState.getValue();
        AuthSessionState.FailedInBrowser failedInBrowser = value instanceof AuthSessionState.FailedInBrowser ? (AuthSessionState.FailedInBrowser) value : null;
        if (failedInBrowser == null || (provider = failedInBrowser.getProvider()) == null) {
            return false;
        }
        if (AuthSessionStateKt.isRetryableWithoutInput(provider)) {
            retryLastProvider();
        } else {
            if (!provider.equals(AbstractC1719c.f.f11906c) || ssoEmail == null) {
                clearError();
                return true;
            }
            signInWithSso(ssoEmail);
        }
        return false;
    }

    public final void retryLastProvider() {
        AbstractC1719c provider = AuthSessionStateKt.getProvider((AuthSessionState) this._sessionState.getValue());
        resetToIdle();
        if (Intrinsics.m14858c(provider, AbstractC1719c.d.f11904c)) {
            signInWithGoogle();
            return;
        }
        if (Intrinsics.m14858c(provider, AbstractC1719c.a.f11902c)) {
            signInWithApple();
            return;
        }
        if (Intrinsics.m14858c(provider, AbstractC1719c.e.f11905c)) {
            signInWithMicrosoft();
            return;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: no retryable provider for " + provider + ", returning to sign-in", (Throwable) null, 4, (Object) null);
    }

    public final void signInWithApple() {
        startOAuth(AbstractC1719c.a.f11902c, new AuthViewModel$signInWithApple$1(this, null));
    }

    public final void signInWithGoogle() {
        startOAuth(AbstractC1719c.d.f11904c, new AuthViewModel$signInWithGoogle$1(this, null));
    }

    public final void signInWithMicrosoft() {
        startOAuth(AbstractC1719c.e.f11905c, new AuthViewModel$signInWithMicrosoft$1(this, null));
    }

    public final void signInWithSso(String email) {
        email.getClass();
        startOAuth(AbstractC1719c.f.f11906c, new AuthViewModel$signInWithSso$1(this, email, null));
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010\u0015¨\u0006'"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/AuthViewModel$PendingLaunch;", "", "", DiagnosticsEntry.ID_KEY, "attemptId", "Lcom/wispr/auth/c;", "provider", "", "url", "", "isDeviceCode", "<init>", "(JJLcom/wispr/auth/c;Ljava/lang/String;Z)V", "component1", "()J", "component2", "component3", "()Lcom/wispr/auth/c;", "component4", "()Ljava/lang/String;", "component5", "()Z", "copy", "(JJLcom/wispr/auth/c;Ljava/lang/String;Z)Lcom/wispr/ui/auth/viewmodel/AuthViewModel$PendingLaunch;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getAttemptId", "Lcom/wispr/auth/c;", "getProvider", "Ljava/lang/String;", "getUrl", "Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PendingLaunch {
        public static final int $stable = 8;
        private final long attemptId;
        private final long id;
        private final boolean isDeviceCode;
        private final AbstractC1719c provider;
        private final String url;

        public PendingLaunch(long j, long j2, AbstractC1719c abstractC1719c, String str, boolean z) {
            abstractC1719c.getClass();
            str.getClass();
            this.id = j;
            this.attemptId = j2;
            this.provider = abstractC1719c;
            this.url = str;
            this.isDeviceCode = z;
        }

        public static /* synthetic */ PendingLaunch copy$default(PendingLaunch pendingLaunch, long j, long j2, AbstractC1719c abstractC1719c, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = pendingLaunch.id;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = pendingLaunch.attemptId;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                abstractC1719c = pendingLaunch.provider;
            }
            AbstractC1719c abstractC1719c2 = abstractC1719c;
            if ((i & 8) != 0) {
                str = pendingLaunch.url;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                z = pendingLaunch.isDeviceCode;
            }
            return pendingLaunch.copy(j3, j4, abstractC1719c2, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final long getAttemptId() {
            return this.attemptId;
        }

        /* renamed from: component3, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: component4, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getIsDeviceCode() {
            return this.isDeviceCode;
        }

        public final PendingLaunch copy(long id, long attemptId, AbstractC1719c provider, String url, boolean isDeviceCode) {
            provider.getClass();
            url.getClass();
            return new PendingLaunch(id, attemptId, provider, url, isDeviceCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingLaunch)) {
                return false;
            }
            PendingLaunch pendingLaunch = (PendingLaunch) other;
            return this.id == pendingLaunch.id && this.attemptId == pendingLaunch.attemptId && Intrinsics.m14858c(this.provider, pendingLaunch.provider) && Intrinsics.m14858c(this.url, pendingLaunch.url) && this.isDeviceCode == pendingLaunch.isDeviceCode;
        }

        public final long getAttemptId() {
            return this.attemptId;
        }

        public final long getId() {
            return this.id;
        }

        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isDeviceCode) + xp5.m20974f((this.provider.hashCode() + sx2.m19170b(Long.hashCode(this.id) * 31, 31, this.attemptId)) * 31, this.url, 31);
        }

        public final boolean isDeviceCode() {
            return this.isDeviceCode;
        }

        public String toString() {
            long j = this.id;
            long j2 = this.attemptId;
            AbstractC1719c abstractC1719c = this.provider;
            String str = this.url;
            boolean z = this.isDeviceCode;
            StringBuilder m20984p = xp5.m20984p(j, "PendingLaunch(id=", ", attemptId=");
            m20984p.append(j2);
            m20984p.append(", provider=");
            m20984p.append(abstractC1719c);
            m20984p.append(", url=");
            m20984p.append(str);
            m20984p.append(", isDeviceCode=");
            m20984p.append(z);
            m20984p.append(")");
            return m20984p.toString();
        }

        public /* synthetic */ PendingLaunch(long j, long j2, AbstractC1719c abstractC1719c, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, abstractC1719c, str, (i & 16) != 0 ? false : z);
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel_Factory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.auth.AuthSessionStore;
import com.wispr.p010ui.auth.AuthClock;
import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import p000.C2293ev;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AuthViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authSessionStoreProvider;
    private final xw4 authTabLauncherProvider;
    private final xw4 authenticatorProvider;
    private final xw4 clockProvider;

    private AuthViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.authenticatorProvider = xw4Var;
        this.authSessionStoreProvider = xw4Var2;
        this.authTabLauncherProvider = xw4Var3;
        this.clockProvider = xw4Var4;
        this.analyticsInteractorProvider = xw4Var5;
    }

    public static AuthViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new AuthViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static AuthViewModel newInstance(C2293ev c2293ev, AuthSessionStore authSessionStore, AuthTabLauncher authTabLauncher, AuthClock authClock, AnalyticsInteractor analyticsInteractor) {
        return new AuthViewModel(c2293ev, authSessionStore, authTabLauncher, authClock, analyticsInteractor);
    }

    @Override // p000.yw4
    public AuthViewModel get() {
        return newInstance((C2293ev) this.authenticatorProvider.get(), (AuthSessionStore) this.authSessionStoreProvider.get(), (AuthTabLauncher) this.authTabLauncherProvider.get(), (AuthClock) this.clockProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel_HiltModules.java =====
package com.wispr.p010ui.auth.viewmodel;

import p000.dp6;

/* loaded from: classes3.dex */
public final class AuthViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(AuthViewModel authViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private AuthViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.auth.viewmodel;

/* loaded from: classes3.dex */
public final class AuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static AuthViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.AuthViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel_HiltModules;
import p000.AbstractC2220cv;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AuthViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static AuthViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return AbstractC2220cv.f15409a;
    }

    public static boolean provide() {
        return AuthViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/AuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.auth.viewmodel;

/* loaded from: classes3.dex */
public final class AuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static AuthViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.AuthViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/C1987x79e73445.java =====
package com.wispr.p010ui.auth.viewmodel;

/* renamed from: com.wispr.ui.auth.viewmodel.IpAllowlistBlockedViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C1987x79e73445 {
    static IpAllowlistBlockedViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.IpAllowlistBlockedViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/C1988xd8f06af1.java =====
package com.wispr.p010ui.auth.viewmodel;

/* renamed from: com.wispr.ui.auth.viewmodel.IpAllowlistBlockedViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C1988xd8f06af1 {
    static IpAllowlistBlockedViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.IpAllowlistBlockedViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$checkUserStatus$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1731o;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$checkUserStatus$1", m19201f = "EmailAuthViewModel.kt", m19202l = {149, 154}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$checkUserStatus$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13975d;

    /* renamed from: e */
    public /* synthetic */ Object f13976e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f13977i;

    /* renamed from: v */
    public final /* synthetic */ String f13978v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$checkUserStatus$1(EmailAuthViewModel emailAuthViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13977i = emailAuthViewModel;
        this.f13978v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$checkUserStatus$1 emailAuthViewModel$checkUserStatus$1 = new EmailAuthViewModel$checkUserStatus$1(this.f13977i, this.f13978v, nv0Var);
        emailAuthViewModel$checkUserStatus$1.f13976e = obj;
        return emailAuthViewModel$checkUserStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$checkUserStatus$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0083, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r8 == r1) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow3;
        MutableSharedFlow mutableSharedFlow;
        MutableStateFlow mutableStateFlow4;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13976e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13975d;
        EmailAuthViewModel emailAuthViewModel = this.f13977i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = emailAuthViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(null);
            c2293ev = emailAuthViewModel.authenticator;
            this.f13976e = coroutineScope;
            this.f13975d = 1;
            obj = c2293ev.m10268c(this.f13978v, this);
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
        AbstractC1731o abstractC1731o = (AbstractC1731o) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.checkUserStatus() result = " + abstractC1731o);
        mutableStateFlow3 = emailAuthViewModel._isLoading;
        mutableStateFlow3.setValue(Boolean.FALSE);
        if (abstractC1731o instanceof AbstractC1731o.a) {
            mutableStateFlow4 = emailAuthViewModel._errorMessage;
            mutableStateFlow4.setValue(((AbstractC1731o.a) abstractC1731o).m5311d());
        } else {
            mutableSharedFlow = emailAuthViewModel._userStatusResult;
            this.f13976e = null;
            this.f13975d = 2;
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$otpResendUi$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.p010ui.auth.AuthClock;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "state", "Lcom/wispr/ui/auth/viewmodel/OtpResendState;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$otpResendUi$1", m19201f = "EmailAuthViewModel.kt", m19202l = {120, 122, 125}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$otpResendUi$1 extends SuspendLambda implements u52 {

    /* renamed from: A */
    public final /* synthetic */ EmailAuthViewModel f13979A;

    /* renamed from: d */
    public long f13980d;

    /* renamed from: e */
    public long f13981e;

    /* renamed from: i */
    public int f13982i;

    /* renamed from: v */
    public /* synthetic */ FlowCollector f13983v;

    /* renamed from: w */
    public /* synthetic */ OtpResendState f13984w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$otpResendUi$1(EmailAuthViewModel emailAuthViewModel, nv0 nv0Var) {
        super(3, nv0Var);
        this.f13979A = emailAuthViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EmailAuthViewModel$otpResendUi$1 emailAuthViewModel$otpResendUi$1 = new EmailAuthViewModel$otpResendUi$1(this.f13979A, (nv0) obj3);
        emailAuthViewModel$otpResendUi$1.f13983v = (FlowCollector) obj;
        emailAuthViewModel$otpResendUi$1.f13984w = (OtpResendState) obj2;
        return emailAuthViewModel$otpResendUi$1.invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r1.emit(r4, r18) == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(r12 - ((r10 - 1) * 1000), r18) == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009b, code lost:
    
        if (r1.emit(r2, r18) == r3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0078 -> B:13:0x007b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AuthClock authClock;
        long elapsedRealtimeMs;
        long j;
        AuthClock authClock2;
        FlowCollector flowCollector = this.f13983v;
        OtpResendState otpResendState = this.f13984w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13982i;
        EmailAuthViewModel emailAuthViewModel = this.f13979A;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            long availableAtElapsedMs = otpResendState.getAvailableAtElapsedMs();
            authClock = emailAuthViewModel.clock;
            elapsedRealtimeMs = availableAtElapsedMs - authClock.elapsedRealtimeMs();
            if (elapsedRealtimeMs <= 0) {
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            long availableAtElapsedMs2 = otpResendState.getAvailableAtElapsedMs();
            authClock2 = emailAuthViewModel.clock;
            elapsedRealtimeMs = availableAtElapsedMs2 - authClock2.elapsedRealtimeMs();
            if (elapsedRealtimeMs <= 0) {
                j = emailAuthViewModel.secondsCeil(elapsedRealtimeMs);
                OtpResendUi ui = otpResendState.toUi((int) j);
                this.f13983v = flowCollector;
                this.f13984w = otpResendState;
                this.f13980d = elapsedRealtimeMs;
                this.f13981e = j;
                this.f13982i = 1;
            } else {
                OtpResendUi ui2 = otpResendState.toUi(0);
                this.f13983v = null;
                this.f13984w = null;
                this.f13980d = elapsedRealtimeMs;
                this.f13982i = 3;
            }
            return coroutineSingletons;
        }
        j = this.f13981e;
        elapsedRealtimeMs = this.f13980d;
        AbstractC3244b.m14748b(obj);
        this.f13983v = flowCollector;
        this.f13984w = otpResendState;
        this.f13980d = elapsedRealtimeMs;
        this.f13981e = j;
        this.f13982i = 2;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$requestPasswordReset$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1728l;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$requestPasswordReset$1", m19201f = "EmailAuthViewModel.kt", m19202l = {391, 395}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$requestPasswordReset$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13985d;

    /* renamed from: e */
    public /* synthetic */ Object f13986e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f13987i;

    /* renamed from: v */
    public final /* synthetic */ String f13988v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$requestPasswordReset$1(EmailAuthViewModel emailAuthViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13987i = emailAuthViewModel;
        this.f13988v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$requestPasswordReset$1 emailAuthViewModel$requestPasswordReset$1 = new EmailAuthViewModel$requestPasswordReset$1(this.f13987i, this.f13988v, nv0Var);
        emailAuthViewModel$requestPasswordReset$1.f13986e = obj;
        return emailAuthViewModel$requestPasswordReset$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$requestPasswordReset$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (r8.emit(r0, r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r8 == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableSharedFlow mutableSharedFlow;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13986e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13985d;
        EmailAuthViewModel emailAuthViewModel = this.f13987i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = emailAuthViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(null);
            c2293ev = emailAuthViewModel.authenticator;
            this.f13986e = coroutineScope;
            this.f13985d = 1;
            obj = c2293ev.m10279n(this.f13988v, this);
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
        AbstractC1728l abstractC1728l = (AbstractC1728l) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.requestPasswordReset() result = " + abstractC1728l);
        mutableStateFlow3 = emailAuthViewModel._isLoading;
        mutableStateFlow3.setValue(Boolean.FALSE);
        Objects.checkIndex(0, 3);
        if (abstractC1728l != null) {
            if (abstractC1728l instanceof AbstractC1728l.b) {
                mutableSharedFlow = emailAuthViewModel._resetPasswordSuccess;
                Unit unit = Unit.f27308a;
                this.f13986e = null;
                this.f13985d = 2;
            } else if (abstractC1728l instanceof AbstractC1728l.a) {
                mutableStateFlow4 = emailAuthViewModel._errorMessage;
                mutableStateFlow4.setValue(((AbstractC1728l.a) abstractC1728l).m5287d());
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$resendOtp$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1726j;
import com.wispr.p010ui.auth.AuthClock;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$resendOtp$1", m19201f = "EmailAuthViewModel.kt", m19202l = {220}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$resendOtp$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ String f13989A;

    /* renamed from: B */
    public final /* synthetic */ OtpResendState f13990B;

    /* renamed from: d */
    public int f13991d;

    /* renamed from: e */
    public /* synthetic */ Object f13992e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f13993i;

    /* renamed from: v */
    public final /* synthetic */ String f13994v;

    /* renamed from: w */
    public final /* synthetic */ String f13995w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$resendOtp$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, String str3, OtpResendState otpResendState, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13993i = emailAuthViewModel;
        this.f13994v = str;
        this.f13995w = str2;
        this.f13989A = str3;
        this.f13990B = otpResendState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$resendOtp$1 emailAuthViewModel$resendOtp$1 = new EmailAuthViewModel$resendOtp$1(this.f13993i, this.f13994v, this.f13995w, this.f13989A, this.f13990B, nv0Var);
        emailAuthViewModel$resendOtp$1.f13992e = obj;
        return emailAuthViewModel$resendOtp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$resendOtp$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2293ev c2293ev;
        String str;
        AuthClock authClock;
        MutableStateFlow mutableStateFlow;
        OtpResendState copy$default;
        MutableStateFlow mutableStateFlow2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13992e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13991d;
        String str2 = this.f13995w;
        EmailAuthViewModel emailAuthViewModel = this.f13993i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            c2293ev = emailAuthViewModel.authenticator;
            this.f13992e = coroutineScope;
            this.f13991d = 1;
            obj = c2293ev.m10280o(this.f13994v, str2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        AbstractC1726j abstractC1726j = (AbstractC1726j) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.resendOtp() result = " + f35.f17688a.getOrCreateKotlinClass(abstractC1726j.getClass()).getSimpleName());
        str = emailAuthViewModel.otpResendToken;
        if (!Intrinsics.m14858c(str2, str)) {
            return Unit.f27308a;
        }
        authClock = emailAuthViewModel.clock;
        long elapsedRealtimeMs = authClock.elapsedRealtimeMs();
        mutableStateFlow = emailAuthViewModel._otpResendState;
        boolean equals = abstractC1726j.equals(AbstractC1726j.c.f11942a);
        OtpResendState otpResendState = this.f13990B;
        long j = 60000;
        if (equals) {
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.mo15491d(this.f13989A, null);
            copy$default = otpResendState.copy(OtpResendStatus.Sent, elapsedRealtimeMs + 60000, otpResendState.getSendsRemaining() - 1);
        } else if (abstractC1726j instanceof AbstractC1726j.b) {
            Long m5279d = ((AbstractC1726j.b) abstractC1726j).m5279d();
            if (m5279d != null) {
                long longValue = m5279d.longValue();
                if (longValue > 1800) {
                    longValue = 1800;
                }
                j = longValue * 1000;
            }
            copy$default = OtpResendState.copy$default(otpResendState, OtpResendStatus.RateLimited, elapsedRealtimeMs + j, 0, 4, null);
        } else if (abstractC1726j.equals(AbstractC1726j.d.f11943a)) {
            copy$default = OtpResendState.copy$default(otpResendState, OtpResendStatus.SignInAgain, 0L, 0, 6, null);
        } else {
            if (!abstractC1726j.equals(AbstractC1726j.a.f11940a)) {
                ra0.m18540d();
                return null;
            }
            copy$default = OtpResendState.copy$default(otpResendState, OtpResendStatus.Failed, elapsedRealtimeMs + 10000, 0, 4, null);
        }
        mutableStateFlow.setValue(copy$default);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$resendVerificationEmail$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1727k;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$resendVerificationEmail$1", m19201f = "EmailAuthViewModel.kt", m19202l = {409, 413}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$resendVerificationEmail$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13996d;

    /* renamed from: e */
    public /* synthetic */ Object f13997e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f13998i;

    /* renamed from: v */
    public final /* synthetic */ String f13999v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$resendVerificationEmail$1(EmailAuthViewModel emailAuthViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13998i = emailAuthViewModel;
        this.f13999v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$resendVerificationEmail$1 emailAuthViewModel$resendVerificationEmail$1 = new EmailAuthViewModel$resendVerificationEmail$1(this.f13998i, this.f13999v, nv0Var);
        emailAuthViewModel$resendVerificationEmail$1.f13997e = obj;
        return emailAuthViewModel$resendVerificationEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$resendVerificationEmail$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (r8.emit(r0, r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r8 == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableSharedFlow mutableSharedFlow;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13997e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13996d;
        EmailAuthViewModel emailAuthViewModel = this.f13998i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = emailAuthViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(null);
            c2293ev = emailAuthViewModel.authenticator;
            this.f13997e = coroutineScope;
            this.f13996d = 1;
            obj = c2293ev.m10281p(this.f13999v, this);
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
        AbstractC1727k abstractC1727k = (AbstractC1727k) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.resendVerificationEmail() result = " + abstractC1727k);
        mutableStateFlow3 = emailAuthViewModel._isLoading;
        mutableStateFlow3.setValue(Boolean.FALSE);
        Objects.checkIndex(0, 3);
        if (abstractC1727k != null) {
            if (abstractC1727k instanceof AbstractC1727k.b) {
                mutableSharedFlow = emailAuthViewModel._resendVerificationSuccess;
                Unit unit = Unit.f27308a;
                this.f13997e = null;
                this.f13996d = 2;
            } else if (abstractC1727k instanceof AbstractC1727k.a) {
                mutableStateFlow4 = emailAuthViewModel._errorMessage;
                mutableStateFlow4.setValue(((AbstractC1727k.a) abstractC1727k).m5283d());
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$signInWithEmail$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$signInWithEmail$1", m19201f = "EmailAuthViewModel.kt", m19202l = {167, 171, 172}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$signInWithEmail$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14000d;

    /* renamed from: e */
    public /* synthetic */ Object f14001e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f14002i;

    /* renamed from: v */
    public final /* synthetic */ String f14003v;

    /* renamed from: w */
    public final /* synthetic */ String f14004w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$signInWithEmail$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14002i = emailAuthViewModel;
        this.f14003v = str;
        this.f14004w = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$signInWithEmail$1 emailAuthViewModel$signInWithEmail$1 = new EmailAuthViewModel$signInWithEmail$1(this.f14002i, this.f14003v, this.f14004w, nv0Var);
        emailAuthViewModel$signInWithEmail$1.f14001e = obj;
        return emailAuthViewModel$signInWithEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$signInWithEmail$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0091, code lost:
    
        if (r10.emit(r0, r9) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a6, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        if (r10 == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        Object emitOtpRequired;
        MutableSharedFlow mutableSharedFlow;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14001e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14000d;
        EmailAuthViewModel emailAuthViewModel = this.f14002i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = emailAuthViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(null);
            c2293ev = emailAuthViewModel.authenticator;
            this.f14001e = coroutineScope;
            this.f14000d = 1;
            obj = c2293ev.m10285t(this.f14003v, this.f14004w, this);
        } else {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        AbstractC1721e abstractC1721e = (AbstractC1721e) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.signInWithEmail() result = " + f35.f17688a.getOrCreateKotlinClass(abstractC1721e.getClass()).getSimpleName());
        mutableStateFlow3 = emailAuthViewModel._isLoading;
        mutableStateFlow3.setValue(Boolean.FALSE);
        Objects.checkIndex(0, 4);
        if (!(abstractC1721e instanceof AbstractC1721e.b)) {
            if (abstractC1721e instanceof AbstractC1721e.d) {
                String m5242d = ((AbstractC1721e.d) abstractC1721e).m5242d();
                this.f14001e = null;
                this.f14000d = 3;
                emitOtpRequired = emailAuthViewModel.emitOtpRequired(m5242d, this);
            } else if (abstractC1721e instanceof AbstractC1721e.c) {
                mutableStateFlow5 = emailAuthViewModel._errorMessage;
                mutableStateFlow5.setValue(((AbstractC1721e.c) abstractC1721e).m5236h());
            } else {
                mutableStateFlow4 = emailAuthViewModel._errorMessage;
                mutableStateFlow4.setValue("Unexpected response. Please try again.");
            }
            return Unit.f27308a;
        }
        mutableSharedFlow = emailAuthViewModel._signInSuccess;
        Unit unit = Unit.f27308a;
        this.f14001e = null;
        this.f14000d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$signUpWithEmail$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1729m;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$signUpWithEmail$1", m19201f = "EmailAuthViewModel.kt", m19202l = {283, 291, 294}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$signUpWithEmail$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ String f14005A;

    /* renamed from: d */
    public int f14006d;

    /* renamed from: e */
    public /* synthetic */ Object f14007e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f14008i;

    /* renamed from: v */
    public final /* synthetic */ String f14009v;

    /* renamed from: w */
    public final /* synthetic */ String f14010w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$signUpWithEmail$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, String str3, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14008i = emailAuthViewModel;
        this.f14009v = str;
        this.f14010w = str2;
        this.f14005A = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$signUpWithEmail$1 emailAuthViewModel$signUpWithEmail$1 = new EmailAuthViewModel$signUpWithEmail$1(this.f14008i, this.f14009v, this.f14010w, this.f14005A, nv0Var);
        emailAuthViewModel$signUpWithEmail$1.f14007e = obj;
        return emailAuthViewModel$signUpWithEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$signUpWithEmail$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x009e, code lost:
    
        if (r0.emit(r11, r10) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b5, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        if (r10 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r11 == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object emitOtpRequired;
        C2293ev c2293ev2;
        MutableSharedFlow mutableSharedFlow;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14007e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14006d;
        String str = this.f14010w;
        EmailAuthViewModel emailAuthViewModel = this.f14008i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = emailAuthViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(null);
            c2293ev = emailAuthViewModel.authenticator;
            this.f14007e = coroutineScope;
            this.f14006d = 1;
            obj = c2293ev.m10289x(this.f14009v, str, this.f14005A, this);
        } else {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        AbstractC1729m abstractC1729m = (AbstractC1729m) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.signUpWithEmail() result = " + f35.f17688a.getOrCreateKotlinClass(abstractC1729m.getClass()).getSimpleName());
        mutableStateFlow3 = emailAuthViewModel._isLoading;
        mutableStateFlow3.setValue(Boolean.FALSE);
        Objects.checkIndex(0, 4);
        if (!(abstractC1729m instanceof AbstractC1729m.c)) {
            if (abstractC1729m instanceof AbstractC1729m.b) {
                String m5295d = ((AbstractC1729m.b) abstractC1729m).m5295d();
                this.f14007e = null;
                this.f14006d = 3;
                emitOtpRequired = emailAuthViewModel.emitOtpRequired(m5295d, this);
            } else {
                if (!(abstractC1729m instanceof AbstractC1729m.a)) {
                    ra0.m18540d();
                    return null;
                }
                mutableStateFlow4 = emailAuthViewModel._errorMessage;
                mutableStateFlow4.setValue(((AbstractC1729m.a) abstractC1729m).m5291d());
            }
            return Unit.f27308a;
        }
        c2293ev2 = emailAuthViewModel.authenticator;
        c2293ev2.m10283r(str);
        mutableSharedFlow = emailAuthViewModel._signUpSuccess;
        String m5299d = ((AbstractC1729m.c) abstractC1729m).m5299d();
        this.f14007e = null;
        this.f14006d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$startVerificationPolling$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1721e;
import com.wispr.auth.AbstractC1725i;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$startVerificationPolling$1", m19201f = "EmailAuthViewModel.kt", m19202l = {321, 326, 338, 342, 345}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$startVerificationPolling$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public /* synthetic */ Object f14011A;

    /* renamed from: B */
    public final /* synthetic */ EmailAuthViewModel f14012B;

    /* renamed from: L */
    public final /* synthetic */ String f14013L;

    /* renamed from: M */
    public final /* synthetic */ String f14014M;

    /* renamed from: d */
    public String f14015d;

    /* renamed from: e */
    public long f14016e;

    /* renamed from: i */
    public long f14017i;

    /* renamed from: v */
    public int f14018v;

    /* renamed from: w */
    public int f14019w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$startVerificationPolling$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14012B = emailAuthViewModel;
        this.f14013L = str;
        this.f14014M = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$startVerificationPolling$1 emailAuthViewModel$startVerificationPolling$1 = new EmailAuthViewModel$startVerificationPolling$1(this.f14012B, this.f14013L, this.f14014M, nv0Var);
        emailAuthViewModel$startVerificationPolling$1.f14011A = obj;
        return emailAuthViewModel$startVerificationPolling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$startVerificationPolling$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x019d, code lost:
    
        if (r1.emit(r4, r24) == r2) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0186 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #1 {all -> 0x015c, blocks: (B:19:0x012c, B:27:0x0152, B:30:0x015e, B:31:0x016c, B:34:0x0186, B:36:0x0137, B:39:0x013d, B:42:0x0143, B:15:0x0108), top: B:14:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0137 A[Catch: all -> 0x015c, TryCatch #1 {all -> 0x015c, blocks: (B:19:0x012c, B:27:0x0152, B:30:0x015e, B:31:0x016c, B:34:0x0186, B:36:0x0137, B:39:0x013d, B:42:0x0143, B:15:0x0108), top: B:14:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x00d4 -> B:6:0x00da). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C2293ev c2293ev;
        String m10271f;
        long j;
        long currentTimeMillis;
        int i;
        MutableStateFlow mutableStateFlow;
        String str;
        int i2;
        EmailAuthViewModel emailAuthViewModel;
        C2293ev c2293ev2;
        Object m10267b;
        long j2;
        long j3;
        MutableStateFlow mutableStateFlow2;
        Throwable th;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object obj2;
        char c;
        MutableSharedFlow mutableSharedFlow;
        Object emitOtpRequired;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        C2293ev c2293ev3;
        MutableStateFlow mutableStateFlow9;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14011A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i3 = this.f14019w;
        int i4 = 2;
        int i5 = 1;
        EmailAuthViewModel emailAuthViewModel2 = this.f14012B;
        if (i3 == 0) {
            AbstractC3244b.m14748b(obj);
            c2293ev = emailAuthViewModel2.authenticator;
            m10271f = c2293ev.m10271f();
            if (m10271f == null) {
                mutableStateFlow = emailAuthViewModel2._errorMessage;
                mutableStateFlow.setValue("Session expired. Please sign up again.");
                return Unit.f27308a;
            }
            j = 3000;
            currentTimeMillis = System.currentTimeMillis();
            i = 0;
            if (System.currentTimeMillis() - currentTimeMillis < 600000) {
            }
        } else {
            if (i3 == 1) {
                long j4 = this.f14017i;
                i2 = this.f14018v;
                long j5 = this.f14016e;
                str = this.f14015d;
                AbstractC3244b.m14748b(obj);
                currentTimeMillis = j5;
                j = j4;
                emailAuthViewModel = emailAuthViewModel2;
                long min = Math.min((long) (j * 1.5d), 15000L);
                c2293ev2 = emailAuthViewModel.authenticator;
                this.f14011A = coroutineScope;
                this.f14015d = str;
                this.f14016e = currentTimeMillis;
                this.f14018v = i2;
                this.f14017i = min;
                this.f14019w = i4;
                m10267b = c2293ev2.m10267b(this.f14013L, this);
                if (m10267b != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 2) {
                long j6 = this.f14017i;
                i2 = this.f14018v;
                long j7 = this.f14016e;
                String str2 = this.f14015d;
                AbstractC3244b.m14748b(obj);
                j3 = j7;
                emailAuthViewModel = emailAuthViewModel2;
                String str3 = str2;
                j2 = j6;
                m10267b = obj;
                AbstractC1725i abstractC1725i = (AbstractC1725i) m10267b;
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth verification poll result = " + abstractC1725i);
                Objects.checkIndex(0, 4);
                if (abstractC1725i != null) {
                    if (!(abstractC1725i instanceof AbstractC1725i.c)) {
                        long j8 = j2;
                        if (abstractC1725i instanceof AbstractC1725i.a) {
                            int i6 = i2 + 1;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth verification poll error (" + i6 + "/3): " + ((AbstractC1725i.a) abstractC1725i).m5275d());
                            if (i6 >= 3) {
                                mutableStateFlow7 = emailAuthViewModel._errorMessage;
                                mutableStateFlow7.setValue("Unable to reach the server. Please check your connection and try again.");
                                return Unit.f27308a;
                            }
                            emailAuthViewModel2 = emailAuthViewModel;
                            j = j8;
                            i4 = 2;
                            i = i6;
                            m10271f = str3;
                            currentTimeMillis = j3;
                        } else if (abstractC1725i instanceof AbstractC1725i.b) {
                            emailAuthViewModel2 = emailAuthViewModel;
                            m10271f = str3;
                            currentTimeMillis = j3;
                            j = j8;
                            i = 0;
                            i4 = 2;
                        }
                        i5 = 1;
                        if (System.currentTimeMillis() - currentTimeMillis < 600000) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#auth verification polling timed out after 600000ms", (Throwable) null, 4, (Object) null);
                            mutableStateFlow2 = emailAuthViewModel2._errorMessage;
                            mutableStateFlow2.setValue("Verification timed out. Please check your email and try again.");
                            return Unit.f27308a;
                        }
                        this.f14011A = coroutineScope;
                        this.f14015d = m10271f;
                        this.f14016e = currentTimeMillis;
                        this.f14018v = i;
                        this.f14017i = j;
                        this.f14019w = i5;
                        if (DelayKt.m15300b(j, this) != coroutineSingletons) {
                            str = m10271f;
                            i2 = i;
                            emailAuthViewModel = emailAuthViewModel2;
                            long min2 = Math.min((long) (j * 1.5d), 15000L);
                            c2293ev2 = emailAuthViewModel.authenticator;
                            this.f14011A = coroutineScope;
                            this.f14015d = str;
                            this.f14016e = currentTimeMillis;
                            this.f14018v = i2;
                            this.f14017i = min2;
                            this.f14019w = i4;
                            m10267b = c2293ev2.m10267b(this.f14013L, this);
                            if (m10267b != coroutineSingletons) {
                                long j9 = currentTimeMillis;
                                str3 = str;
                                j2 = min2;
                                j3 = j9;
                                AbstractC1725i abstractC1725i2 = (AbstractC1725i) m10267b;
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth verification poll result = " + abstractC1725i2);
                                Objects.checkIndex(0, 4);
                                if (abstractC1725i2 != null) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (str3 == null) {
                        mutableStateFlow9 = emailAuthViewModel._errorMessage;
                        mutableStateFlow9.setValue("Session expired. Please sign up again.");
                        return Unit.f27308a;
                    }
                    try {
                        mutableStateFlow8 = emailAuthViewModel._isLoading;
                        mutableStateFlow8.setValue(Boolean.TRUE);
                        c2293ev3 = emailAuthViewModel.authenticator;
                        String str4 = this.f14014M;
                        this.f14011A = null;
                        this.f14015d = null;
                        this.f14016e = j3;
                        this.f14018v = i2;
                        this.f14017i = j2;
                        this.f14019w = 3;
                        obj2 = c2293ev3.m10285t(str4, str3, this);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        AbstractC1721e abstractC1721e = (AbstractC1721e) obj2;
                        Objects.checkIndex(0, 4);
                        if (abstractC1721e != null) {
                        }
                        if (c == 0) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mutableStateFlow3 = emailAuthViewModel._isLoading;
                        mutableStateFlow3.setValue(Boolean.FALSE);
                        throw th;
                    }
                }
                ra0.m18540d();
                return null;
            }
            try {
                if (i3 != 3) {
                    if (i3 == 4) {
                    } else {
                        if (i3 != 5) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    AbstractC3244b.m14748b(obj);
                    emailAuthViewModel = emailAuthViewModel2;
                    mutableStateFlow4 = emailAuthViewModel._isLoading;
                    mutableStateFlow4.setValue(Boolean.FALSE);
                    return Unit.f27308a;
                }
                long j10 = this.f14017i;
                int i7 = this.f14018v;
                long j11 = this.f14016e;
                AbstractC3244b.m14748b(obj);
                emailAuthViewModel = emailAuthViewModel2;
                j3 = j11;
                j2 = j10;
                i2 = i7;
                obj2 = obj;
                AbstractC1721e abstractC1721e2 = (AbstractC1721e) obj2;
                Objects.checkIndex(0, 4);
                c = abstractC1721e2 != null ? (char) 65535 : abstractC1721e2 instanceof AbstractC1721e.b ? (char) 0 : abstractC1721e2 instanceof AbstractC1721e.d ? (char) 1 : abstractC1721e2 instanceof AbstractC1721e.c ? (char) 2 : (char) 65534;
                if (c == 0) {
                    if (c == 1) {
                        String m5242d = ((AbstractC1721e.d) abstractC1721e2).m5242d();
                        this.f14011A = null;
                        this.f14015d = null;
                        this.f14016e = j3;
                        this.f14018v = i2;
                        this.f14017i = j2;
                        this.f14019w = 5;
                        emitOtpRequired = emailAuthViewModel.emitOtpRequired(m5242d, this);
                        if (emitOtpRequired == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (c != 2) {
                        mutableStateFlow6 = emailAuthViewModel._errorMessage;
                        mutableStateFlow6.setValue("Sign in failed after verification.");
                    } else {
                        mutableStateFlow5 = emailAuthViewModel._errorMessage;
                        mutableStateFlow5.setValue(((AbstractC1721e.c) abstractC1721e2).m5236h());
                    }
                    mutableStateFlow4 = emailAuthViewModel._isLoading;
                    mutableStateFlow4.setValue(Boolean.FALSE);
                    return Unit.f27308a;
                }
                mutableSharedFlow = emailAuthViewModel._emailVerified;
                Unit unit = Unit.f27308a;
                this.f14011A = null;
                this.f14015d = null;
                this.f14016e = j3;
                this.f14018v = i2;
                this.f14017i = j2;
                this.f14019w = 4;
            } catch (Throwable th3) {
                th = th3;
                emailAuthViewModel = emailAuthViewModel2;
                mutableStateFlow3 = emailAuthViewModel._isLoading;
                mutableStateFlow3.setValue(Boolean.FALSE);
                throw th;
            }
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel$verifyOtp$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.auth.AbstractC1732p;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2293ev;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel$verifyOtp$1", m19201f = "EmailAuthViewModel.kt", m19202l = {261, 265}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel$verifyOtp$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14020d;

    /* renamed from: e */
    public /* synthetic */ Object f14021e;

    /* renamed from: i */
    public final /* synthetic */ EmailAuthViewModel f14022i;

    /* renamed from: v */
    public final /* synthetic */ String f14023v;

    /* renamed from: w */
    public final /* synthetic */ String f14024w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailAuthViewModel$verifyOtp$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14022i = emailAuthViewModel;
        this.f14023v = str;
        this.f14024w = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        EmailAuthViewModel$verifyOtp$1 emailAuthViewModel$verifyOtp$1 = new EmailAuthViewModel$verifyOtp$1(this.f14022i, this.f14023v, this.f14024w, nv0Var);
        emailAuthViewModel$verifyOtp$1.f14021e = obj;
        return emailAuthViewModel$verifyOtp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmailAuthViewModel$verifyOtp$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007d, code lost:
    
        if (r9.emit(r0, r8) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        if (r9 == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C2293ev c2293ev;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableSharedFlow mutableSharedFlow;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14021e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14020d;
        EmailAuthViewModel emailAuthViewModel = this.f14022i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            c2293ev = emailAuthViewModel.authenticator;
            this.f14021e = coroutineScope;
            this.f14020d = 1;
            obj = c2293ev.m10290y(this.f14023v, this.f14024w, this);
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
        AbstractC1732p abstractC1732p = (AbstractC1732p) obj;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth emailAuth.verifyOtp() result = " + f35.f17688a.getOrCreateKotlinClass(abstractC1732p.getClass()).getSimpleName());
        mutableStateFlow = emailAuthViewModel._isLoading;
        mutableStateFlow.setValue(Boolean.FALSE);
        Objects.checkIndex(0, 3);
        if (abstractC1732p instanceof AbstractC1732p.b) {
            mutableSharedFlow = emailAuthViewModel._otpVerified;
            Unit unit = Unit.f27308a;
            this.f14021e = null;
            this.f14020d = 2;
        } else {
            if (!(abstractC1732p instanceof AbstractC1732p.a)) {
                ra0.m18540d();
                return null;
            }
            mutableStateFlow2 = emailAuthViewModel._errorMessage;
            mutableStateFlow2.setValue(((AbstractC1732p.a) abstractC1732p).m5319d());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AbstractC1731o;
import com.wispr.p010ui.auth.AuthClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C2293ev;
import p000.C3958zu;
import p000.dp6;
import p000.fp6;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0011J\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0014J%\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0014J\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\rJ\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0011J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0011J\u000f\u0010$\u001a\u00020\u000bH\u0014¢\u0006\u0004\b$\u0010\rJ\u0017\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020/028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00101R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00105R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020:0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010AR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010AR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000e098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010<R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000e0=8\u0006¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bM\u0010AR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010<R\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bO\u0010?\u001a\u0004\bP\u0010AR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010<R\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bR\u0010?\u001a\u0004\bS\u0010AR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010<R\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000b0=8\u0006¢\u0006\f\n\u0004\bU\u0010?\u001a\u0004\bV\u0010AR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010Z\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u00101R#\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0^8\u0006¢\u0006\u0012\n\u0004\b_\u0010`\u0012\u0004\bc\u0010\r\u001a\u0004\ba\u0010b¨\u0006e"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "Ldp6;", "Lev;", "authenticator", "Lcom/wispr/ui/auth/AuthClock;", "clock", "<init>", "(Lev;Lcom/wispr/ui/auth/AuthClock;)V", "Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "currentOtpResendUi", "()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "", "clearError", "()V", "", CustomerIoInteractor.TRAIT_EMAIL, "checkUserStatus", "(Ljava/lang/String;)V", C3958zu.f44749f, "signInWithEmail", "(Ljava/lang/String;Ljava/lang/String;)V", "peekPendingOtpToken", "()Ljava/lang/String;", "pendingAuthenticationToken", "onOtpScreenShown", "resendOtp", "code", "verifyOtp", "fullName", "signUpWithEmail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "userId", "startVerificationPolling", "stopVerificationPolling", "requestPasswordReset", "resendVerificationEmail", "onCleared", "", "ms", "secondsCeil", "(J)J", "token", "emitOtpRequired", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lev;", "Lcom/wispr/ui/auth/AuthClock;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_isLoading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "isLoading", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_errorMessage", "errorMessage", "getErrorMessage", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/auth/o;", "_userStatusResult", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "userStatusResult", "Lkotlinx/coroutines/flow/SharedFlow;", "getUserStatusResult", "()Lkotlinx/coroutines/flow/SharedFlow;", "_signInSuccess", "signInSuccess", "getSignInSuccess", "_otpRequired", "otpRequired", "getOtpRequired", "_otpVerified", "otpVerified", "getOtpVerified", "_signUpSuccess", "signUpSuccess", "getSignUpSuccess", "_emailVerified", "emailVerified", "getEmailVerified", "_resetPasswordSuccess", "resetPasswordSuccess", "getResetPasswordSuccess", "_resendVerificationSuccess", "resendVerificationSuccess", "getResendVerificationSuccess", "Lkotlinx/coroutines/Job;", "verificationPollingJob", "Lkotlinx/coroutines/Job;", "otpResendToken", "Ljava/lang/String;", "Lcom/wispr/ui/auth/viewmodel/OtpResendState;", "_otpResendState", "Lkotlinx/coroutines/flow/Flow;", "otpResendUi", "Lkotlinx/coroutines/flow/Flow;", "getOtpResendUi", "()Lkotlinx/coroutines/flow/Flow;", "getOtpResendUi$annotations", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EmailAuthViewModel extends dp6 {
    private static final long MS_PER_SECOND = 1000;
    public static final long OTP_RESEND_COOLDOWN_MS = 60000;
    public static final long OTP_RESEND_ENTRY_COOLDOWN_MS = 30000;
    private static final long OTP_RESEND_MAX_RETRY_AFTER_S = 1800;
    public static final int OTP_RESEND_MAX_SENDS = 3;
    public static final long OTP_RESEND_RETRY_COOLDOWN_MS = 10000;
    public static final int PASSWORD_MAX_LENGTH = 72;
    public static final int PASSWORD_MIN_LENGTH = 6;
    private static final double VERIFICATION_BACKOFF_MULTIPLIER = 1.5d;
    private static final long VERIFICATION_INITIAL_POLL_INTERVAL_MS = 3000;
    private static final int VERIFICATION_MAX_CONSECUTIVE_ERRORS = 3;
    private static final long VERIFICATION_MAX_DURATION_MS = 600000;
    private static final long VERIFICATION_MAX_POLL_INTERVAL_MS = 15000;
    private final MutableSharedFlow<Unit> _emailVerified;
    private final MutableStateFlow<String> _errorMessage;
    private final MutableStateFlow<Boolean> _isLoading;
    private final MutableSharedFlow<Unit> _otpRequired;
    private final MutableStateFlow<OtpResendState> _otpResendState;
    private final MutableSharedFlow<Unit> _otpVerified;
    private final MutableSharedFlow<Unit> _resendVerificationSuccess;
    private final MutableSharedFlow<Unit> _resetPasswordSuccess;
    private final MutableSharedFlow<Unit> _signInSuccess;
    private final MutableSharedFlow<String> _signUpSuccess;
    private final MutableSharedFlow<AbstractC1731o> _userStatusResult;
    private final C2293ev authenticator;
    private final AuthClock clock;
    private final SharedFlow<Unit> emailVerified;
    private final StateFlow<String> errorMessage;
    private final StateFlow<Boolean> isLoading;
    private final SharedFlow<Unit> otpRequired;
    private String otpResendToken;
    private final Flow<OtpResendUi> otpResendUi;
    private final SharedFlow<Unit> otpVerified;
    private final SharedFlow<Unit> resendVerificationSuccess;
    private final SharedFlow<Unit> resetPasswordSuccess;
    private final SharedFlow<Unit> signInSuccess;
    private final SharedFlow<String> signUpSuccess;
    private final SharedFlow<AbstractC1731o> userStatusResult;
    private Job verificationPollingJob;
    public static final int $stable = 8;

    public EmailAuthViewModel(C2293ev c2293ev, AuthClock authClock) {
        c2293ev.getClass();
        authClock.getClass();
        this.authenticator = c2293ev;
        this.clock = authClock;
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(Boolean.FALSE);
        this._isLoading = m15518a;
        this.isLoading = FlowKt.m15459b(m15518a);
        MutableStateFlow<String> m15518a2 = StateFlowKt.m15518a(null);
        this._errorMessage = m15518a2;
        this.errorMessage = FlowKt.m15459b(m15518a2);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 0, null, 7);
        this._userStatusResult = m15509b;
        this.userStatusResult = FlowKt.m15458a(m15509b);
        SharedFlowImpl m15509b2 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._signInSuccess = m15509b2;
        this.signInSuccess = FlowKt.m15458a(m15509b2);
        SharedFlowImpl m15509b3 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._otpRequired = m15509b3;
        this.otpRequired = FlowKt.m15458a(m15509b3);
        SharedFlowImpl m15509b4 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._otpVerified = m15509b4;
        this.otpVerified = FlowKt.m15458a(m15509b4);
        SharedFlowImpl m15509b5 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._signUpSuccess = m15509b5;
        this.signUpSuccess = FlowKt.m15458a(m15509b5);
        SharedFlowImpl m15509b6 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._emailVerified = m15509b6;
        this.emailVerified = FlowKt.m15458a(m15509b6);
        SharedFlowImpl m15509b7 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._resetPasswordSuccess = m15509b7;
        this.resetPasswordSuccess = FlowKt.m15458a(m15509b7);
        SharedFlowImpl m15509b8 = SharedFlowKt.m15509b(0, 0, null, 7);
        this._resendVerificationSuccess = m15509b8;
        this.resendVerificationSuccess = FlowKt.m15458a(m15509b8);
        MutableStateFlow<OtpResendState> m15518a3 = StateFlowKt.m15518a(new OtpResendState(null, 0L, 0, 7, null));
        this._otpResendState = m15518a3;
        this.otpResendUi = FlowKt.m15457I(m15518a3, new EmailAuthViewModel$otpResendUi$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitOtpRequired(String str, nv0<? super Unit> nv0Var) {
        this.authenticator.m10282q(str);
        MutableSharedFlow<Unit> mutableSharedFlow = this._otpRequired;
        Unit unit = Unit.f27308a;
        Object emit = mutableSharedFlow.emit(unit, nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : unit;
    }

    public static /* synthetic */ void getOtpResendUi$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long secondsCeil(long ms) {
        return (ms + 999) / 1000;
    }

    public final void checkUserStatus(String email) {
        email.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$checkUserStatus$1(this, email, null), 3);
    }

    public final void clearError() {
        this._errorMessage.setValue(null);
    }

    public final OtpResendUi currentOtpResendUi() {
        OtpResendState otpResendState = (OtpResendState) this._otpResendState.getValue();
        long availableAtElapsedMs = otpResendState.getAvailableAtElapsedMs() - this.clock.elapsedRealtimeMs();
        return otpResendState.toUi(availableAtElapsedMs > 0 ? (int) secondsCeil(availableAtElapsedMs) : 0);
    }

    public final SharedFlow<Unit> getEmailVerified() {
        return this.emailVerified;
    }

    public final StateFlow<String> getErrorMessage() {
        return this.errorMessage;
    }

    public final SharedFlow<Unit> getOtpRequired() {
        return this.otpRequired;
    }

    public final Flow<OtpResendUi> getOtpResendUi() {
        return this.otpResendUi;
    }

    public final SharedFlow<Unit> getOtpVerified() {
        return this.otpVerified;
    }

    public final SharedFlow<Unit> getResendVerificationSuccess() {
        return this.resendVerificationSuccess;
    }

    public final SharedFlow<Unit> getResetPasswordSuccess() {
        return this.resetPasswordSuccess;
    }

    public final SharedFlow<Unit> getSignInSuccess() {
        return this.signInSuccess;
    }

    public final SharedFlow<String> getSignUpSuccess() {
        return this.signUpSuccess;
    }

    public final SharedFlow<AbstractC1731o> getUserStatusResult() {
        return this.userStatusResult;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    @Override // p000.dp6
    public void onCleared() {
        super.onCleared();
        stopVerificationPolling();
    }

    public final void onOtpScreenShown(String pendingAuthenticationToken) {
        pendingAuthenticationToken.getClass();
        if (Intrinsics.m14858c(pendingAuthenticationToken, this.otpResendToken)) {
            return;
        }
        this.otpResendToken = pendingAuthenticationToken;
        this._otpResendState.setValue(StringsKt.m15169N(pendingAuthenticationToken) ? new OtpResendState(OtpResendStatus.SignInAgain, 0L, 0, 6, null) : new OtpResendState(null, this.clock.elapsedRealtimeMs() + 30000, 3, 1, null));
    }

    public final String peekPendingOtpToken() {
        return this.authenticator.m10278m();
    }

    public final void requestPasswordReset(String email) {
        email.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$requestPasswordReset$1(this, email, null), 3);
    }

    public final void resendOtp(String email) {
        email.getClass();
        String str = this.otpResendToken;
        if (str == null) {
            return;
        }
        OtpResendState otpResendState = (OtpResendState) this._otpResendState.getValue();
        if (((Boolean) this._isLoading.getValue()).booleanValue() || !otpResendState.getCanSend() || this.clock.elapsedRealtimeMs() < otpResendState.getAvailableAtElapsedMs()) {
            return;
        }
        this._otpResendState.setValue(OtpResendState.copy$default(otpResendState, OtpResendStatus.Sending, 0L, 0, 6, null));
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$resendOtp$1(this, email, str, (String) this._errorMessage.getValue(), otpResendState, null), 3);
    }

    public final void resendVerificationEmail(String email) {
        email.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$resendVerificationEmail$1(this, email, null), 3);
    }

    public final void signInWithEmail(String email, String password) {
        email.getClass();
        password.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$signInWithEmail$1(this, email, password, null), 3);
    }

    public final void signUpWithEmail(String email, String password, String fullName) {
        email.getClass();
        password.getClass();
        fullName.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$signUpWithEmail$1(this, email, password, fullName, null), 3);
    }

    public final void startVerificationPolling(String userId, String email) {
        userId.getClass();
        email.getClass();
        stopVerificationPolling();
        this.verificationPollingJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$startVerificationPolling$1(this, userId, email, null), 3);
    }

    public final void stopVerificationPolling() {
        Job job = this.verificationPollingJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.verificationPollingJob = null;
    }

    public final void verifyOtp(String pendingAuthenticationToken, String code) {
        pendingAuthenticationToken.getClass();
        code.getClass();
        if (((Boolean) this._isLoading.getValue()).booleanValue()) {
            return;
        }
        this._isLoading.setValue(Boolean.TRUE);
        this._errorMessage.setValue(null);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new EmailAuthViewModel$verifyOtp$1(this, code, pendingAuthenticationToken, null), 3);
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel_Factory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.p010ui.auth.AuthClock;
import p000.C2293ev;
import p000.xw4;

/* loaded from: classes3.dex */
public final class EmailAuthViewModel_Factory implements xw4 {
    private final xw4 authenticatorProvider;
    private final xw4 clockProvider;

    private EmailAuthViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.authenticatorProvider = xw4Var;
        this.clockProvider = xw4Var2;
    }

    public static EmailAuthViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new EmailAuthViewModel_Factory(xw4Var, xw4Var2);
    }

    public static EmailAuthViewModel newInstance(C2293ev c2293ev, AuthClock authClock) {
        return new EmailAuthViewModel(c2293ev, authClock);
    }

    @Override // p000.yw4
    public EmailAuthViewModel get() {
        return newInstance((C2293ev) this.authenticatorProvider.get(), (AuthClock) this.clockProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel_HiltModules.java =====
package com.wispr.p010ui.auth.viewmodel;

import p000.dp6;

/* loaded from: classes3.dex */
public final class EmailAuthViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(EmailAuthViewModel emailAuthViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private EmailAuthViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.auth.viewmodel;

/* loaded from: classes3.dex */
public final class EmailAuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static EmailAuthViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel_HiltModules;
import p000.xj1;
import p000.xw4;

/* loaded from: classes3.dex */
public final class EmailAuthViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static EmailAuthViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return xj1.f42407a;
    }

    public static boolean provide() {
        return EmailAuthViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/EmailAuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.auth.viewmodel;

/* loaded from: classes3.dex */
public final class EmailAuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static EmailAuthViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.auth.viewmodel.EmailAuthViewModel";
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/IpAllowlistBlockedViewModel$onSignOut$1.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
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
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.viewmodel.IpAllowlistBlockedViewModel$onSignOut$1", m19201f = "IpAllowlistBlockedViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MACEDONIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class IpAllowlistBlockedViewModel$onSignOut$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14025d;

    /* renamed from: e */
    public /* synthetic */ Object f14026e;

    /* renamed from: i */
    public final /* synthetic */ IpAllowlistBlockedViewModel f14027i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IpAllowlistBlockedViewModel$onSignOut$1(IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14027i = ipAllowlistBlockedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        IpAllowlistBlockedViewModel$onSignOut$1 ipAllowlistBlockedViewModel$onSignOut$1 = new IpAllowlistBlockedViewModel$onSignOut$1(this.f14027i, nv0Var);
        ipAllowlistBlockedViewModel$onSignOut$1.f14026e = obj;
        return ipAllowlistBlockedViewModel$onSignOut$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IpAllowlistBlockedViewModel$onSignOut$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        AnalyticsInteractor analyticsInteractor;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14026e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14025d;
        IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel = this.f14027i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#ip-block onSignOut — signing out and clearing flag");
            authenticatorRepository = ipAllowlistBlockedViewModel.authenticatorRepository;
            this.f14026e = null;
            this.f14025d = 1;
            if (authenticatorRepository.m5129d1(true, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        analyticsInteractor = ipAllowlistBlockedViewModel.analyticsInteractor;
        analyticsInteractor.reset();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/IpAllowlistBlockedViewModel.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.dk0;
import p000.dp6;
import p000.fp6;
import p000.ts2;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/IpAllowlistBlockedViewModel;", "Ldp6;", "Lts2;", "ipBlockStateRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lts2;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "onRetry", "()V", "onSignOut", "onBack", "Lts2;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/analytics/AnalyticsInteractor;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IpAllowlistBlockedViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final AuthenticatorRepository authenticatorRepository;
    private final ts2 ipBlockStateRepository;

    public IpAllowlistBlockedViewModel(ts2 ts2Var, AuthenticatorRepository authenticatorRepository, AnalyticsInteractor analyticsInteractor) {
        ts2Var.getClass();
        authenticatorRepository.getClass();
        analyticsInteractor.getClass();
        this.ipBlockStateRepository = ts2Var;
        this.authenticatorRepository = authenticatorRepository;
        this.analyticsInteractor = analyticsInteractor;
    }

    public final void onBack() {
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#ip-block onBack — clearing flag, AppNavScreen will route to sign-in");
        this.ipBlockStateRepository.m19562a();
    }

    public final void onRetry() {
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#ip-block onRetry — clearing flag, AppNavScreen will route to sign-in");
        this.ipBlockStateRepository.m19562a();
    }

    public final void onSignOut() {
        dk0 m11349a = fp6.m11349a(this);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        BuildersKt.m15240d(m11349a, DefaultIoScheduler.f29260e, null, new IpAllowlistBlockedViewModel$onSignOut$1(this, null), 2);
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/IpAllowlistBlockedViewModel_Factory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import p000.ts2;
import p000.xw4;

/* loaded from: classes3.dex */
public final class IpAllowlistBlockedViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 ipBlockStateRepositoryProvider;

    private IpAllowlistBlockedViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.ipBlockStateRepositoryProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.analyticsInteractorProvider = xw4Var3;
    }

    public static IpAllowlistBlockedViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new IpAllowlistBlockedViewModel_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static IpAllowlistBlockedViewModel newInstance(ts2 ts2Var, AuthenticatorRepository authenticatorRepository, AnalyticsInteractor analyticsInteractor) {
        return new IpAllowlistBlockedViewModel(ts2Var, authenticatorRepository, analyticsInteractor);
    }

    @Override // p000.yw4
    public IpAllowlistBlockedViewModel get() {
        return newInstance((ts2) this.ipBlockStateRepositoryProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/IpAllowlistBlockedViewModel_HiltModules.java =====
package com.wispr.p010ui.auth.viewmodel;

import p000.dp6;

/* loaded from: classes3.dex */
public final class IpAllowlistBlockedViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private IpAllowlistBlockedViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/IpAllowlistBlockedViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.auth.viewmodel;

import com.wispr.p010ui.auth.viewmodel.IpAllowlistBlockedViewModel_HiltModules;
import p000.ss2;
import p000.xw4;

/* loaded from: classes3.dex */
public final class IpAllowlistBlockedViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static IpAllowlistBlockedViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return ss2.f37903a;
    }

    public static boolean provide() {
        return IpAllowlistBlockedViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/OtpResendState.java =====
package com.wispr.p010ui.auth.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/OtpResendState;", "", "status", "Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;", "availableAtElapsedMs", "", "sendsRemaining", "", "<init>", "(Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;JI)V", "getStatus", "()Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;", "getAvailableAtElapsedMs", "()J", "getSendsRemaining", "()I", "canSend", "", "getCanSend", "()Z", "toUi", "Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "secondsRemaining", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OtpResendState {
    public static final int $stable = 0;
    private final long availableAtElapsedMs;
    private final int sendsRemaining;
    private final OtpResendStatus status;

    public /* synthetic */ OtpResendState(OtpResendStatus otpResendStatus, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? OtpResendStatus.Idle : otpResendStatus, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ OtpResendState copy$default(OtpResendState otpResendState, OtpResendStatus otpResendStatus, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            otpResendStatus = otpResendState.status;
        }
        if ((i2 & 2) != 0) {
            j = otpResendState.availableAtElapsedMs;
        }
        if ((i2 & 4) != 0) {
            i = otpResendState.sendsRemaining;
        }
        return otpResendState.copy(otpResendStatus, j, i);
    }

    /* renamed from: component1, reason: from getter */
    public final OtpResendStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAvailableAtElapsedMs() {
        return this.availableAtElapsedMs;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSendsRemaining() {
        return this.sendsRemaining;
    }

    public final OtpResendState copy(OtpResendStatus status, long availableAtElapsedMs, int sendsRemaining) {
        status.getClass();
        return new OtpResendState(status, availableAtElapsedMs, sendsRemaining);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtpResendState)) {
            return false;
        }
        OtpResendState otpResendState = (OtpResendState) other;
        return this.status == otpResendState.status && this.availableAtElapsedMs == otpResendState.availableAtElapsedMs && this.sendsRemaining == otpResendState.sendsRemaining;
    }

    public final long getAvailableAtElapsedMs() {
        return this.availableAtElapsedMs;
    }

    public final boolean getCanSend() {
        OtpResendStatus otpResendStatus;
        return (this.sendsRemaining <= 0 || (otpResendStatus = this.status) == OtpResendStatus.Sending || otpResendStatus == OtpResendStatus.SignInAgain) ? false : true;
    }

    public final int getSendsRemaining() {
        return this.sendsRemaining;
    }

    public final OtpResendStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.sendsRemaining) + sx2.m19170b(this.status.hashCode() * 31, 31, this.availableAtElapsedMs);
    }

    public String toString() {
        return "OtpResendState(status=" + this.status + ", availableAtElapsedMs=" + this.availableAtElapsedMs + ", sendsRemaining=" + this.sendsRemaining + ")";
    }

    public final OtpResendUi toUi(int secondsRemaining) {
        return new OtpResendUi(this.status, secondsRemaining, this.sendsRemaining, getCanSend() && secondsRemaining == 0);
    }

    public OtpResendState(OtpResendStatus otpResendStatus, long j, int i) {
        otpResendStatus.getClass();
        this.status = otpResendStatus;
        this.availableAtElapsedMs = j;
        this.sendsRemaining = i;
    }

    public OtpResendState() {
        this(null, 0L, 0, 7, null);
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/OtpResendStatus.java =====
package com.wispr.p010ui.auth.viewmodel;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "Sending", "Sent", "RateLimited", "Failed", "SignInAgain", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OtpResendStatus {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ OtpResendStatus[] $VALUES;
    public static final OtpResendStatus Idle = new OtpResendStatus("Idle", 0);
    public static final OtpResendStatus Sending = new OtpResendStatus("Sending", 1);
    public static final OtpResendStatus Sent = new OtpResendStatus("Sent", 2);
    public static final OtpResendStatus RateLimited = new OtpResendStatus("RateLimited", 3);
    public static final OtpResendStatus Failed = new OtpResendStatus("Failed", 4);
    public static final OtpResendStatus SignInAgain = new OtpResendStatus("SignInAgain", 5);

    private static final /* synthetic */ OtpResendStatus[] $values() {
        return new OtpResendStatus[]{Idle, Sending, Sent, RateLimited, Failed, SignInAgain};
    }

    static {
        OtpResendStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private OtpResendStatus(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static OtpResendStatus valueOf(String str) {
        return (OtpResendStatus) Enum.valueOf(OtpResendStatus.class, str);
    }

    public static OtpResendStatus[] values() {
        return (OtpResendStatus[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/auth/viewmodel/OtpResendUi.java =====
package com.wispr.p010ui.auth.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "", "status", "Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;", "secondsRemaining", "", "sendsRemaining", "canResend", "", "<init>", "(Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;IIZ)V", "getStatus", "()Lcom/wispr/ui/auth/viewmodel/OtpResendStatus;", "getSecondsRemaining", "()I", "getSendsRemaining", "getCanResend", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OtpResendUi {
    public static final int $stable = 0;
    private final boolean canResend;
    private final int secondsRemaining;
    private final int sendsRemaining;
    private final OtpResendStatus status;

    public /* synthetic */ OtpResendUi(OtpResendStatus otpResendStatus, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? OtpResendStatus.Idle : otpResendStatus, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z);
    }

    public static /* synthetic */ OtpResendUi copy$default(OtpResendUi otpResendUi, OtpResendStatus otpResendStatus, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            otpResendStatus = otpResendUi.status;
        }
        if ((i3 & 2) != 0) {
            i = otpResendUi.secondsRemaining;
        }
        if ((i3 & 4) != 0) {
            i2 = otpResendUi.sendsRemaining;
        }
        if ((i3 & 8) != 0) {
            z = otpResendUi.canResend;
        }
        return otpResendUi.copy(otpResendStatus, i, i2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final OtpResendStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSecondsRemaining() {
        return this.secondsRemaining;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSendsRemaining() {
        return this.sendsRemaining;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCanResend() {
        return this.canResend;
    }

    public final OtpResendUi copy(OtpResendStatus status, int secondsRemaining, int sendsRemaining, boolean canResend) {
        status.getClass();
        return new OtpResendUi(status, secondsRemaining, sendsRemaining, canResend);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtpResendUi)) {
            return false;
        }
        OtpResendUi otpResendUi = (OtpResendUi) other;
        return this.status == otpResendUi.status && this.secondsRemaining == otpResendUi.secondsRemaining && this.sendsRemaining == otpResendUi.sendsRemaining && this.canResend == otpResendUi.canResend;
    }

    public final boolean getCanResend() {
        return this.canResend;
    }

    public final int getSecondsRemaining() {
        return this.secondsRemaining;
    }

    public final int getSendsRemaining() {
        return this.sendsRemaining;
    }

    public final OtpResendStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Boolean.hashCode(this.canResend) + sx2.m19169a(this.sendsRemaining, sx2.m19169a(this.secondsRemaining, this.status.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "OtpResendUi(status=" + this.status + ", secondsRemaining=" + this.secondsRemaining + ", sendsRemaining=" + this.sendsRemaining + ", canResend=" + this.canResend + ")";
    }

    public OtpResendUi(OtpResendStatus otpResendStatus, int i, int i2, boolean z) {
        otpResendStatus.getClass();
        this.status = otpResendStatus;
        this.secondsRemaining = i;
        this.sendsRemaining = i2;
        this.canResend = z;
    }

    public OtpResendUi() {
        this(null, 0, 0, false, 15, null);
    }
}
