
// ===== FILE: com/wispr/network/C1925x4c803d07.java =====
package com.wispr.network;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.fm1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1 */
/* loaded from: classes2.dex */
public final class C1925x4c803d07 implements Flow<Boolean> {

    /* renamed from: d */
    final /* synthetic */ Flow f13813d;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1", m19201f = "EnterpriseIpBlockInterceptor.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {

        /* renamed from: A */
        Object f13814A;

        /* renamed from: d */
        /* synthetic */ Object f13815d;

        /* renamed from: e */
        int f13816e;

        /* renamed from: v */
        Object f13818v;

        /* renamed from: w */
        Object f13819w;

        public AnonymousClass1(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f13815d = obj;
            this.f13816e |= Integer.MIN_VALUE;
            return C1925x4c803d07.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {

        /* renamed from: d */
        final /* synthetic */ FlowCollector f13820d;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1$2", m19201f = "EnterpriseIpBlockInterceptor.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {

            /* renamed from: A */
            Object f13821A;

            /* renamed from: B */
            Object f13822B;

            /* renamed from: d */
            /* synthetic */ Object f13823d;

            /* renamed from: e */
            int f13824e;

            /* renamed from: i */
            Object f13825i;

            /* renamed from: w */
            Object f13827w;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f13823d = obj;
                this.f13824e |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector) {
            this.f13820d = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.f13824e;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f13824e = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.f13823d;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.f13824e;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.f13820d;
                        Boolean valueOf = Boolean.valueOf(((fm1) obj) == null);
                        anonymousClass1.f13825i = null;
                        anonymousClass1.f13827w = null;
                        anonymousClass1.f13821A = null;
                        anonymousClass1.f13822B = null;
                        anonymousClass1.f13824e = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.f13823d;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.f13824e;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public C1925x4c803d07(Flow flow) {
        this.f13813d = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        AnonymousClass1 anonymousClass1;
        int i;
        if (nv0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) nv0Var;
            int i2 = anonymousClass1.f13816e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.f13816e = i2 - Integer.MIN_VALUE;
                Object obj = anonymousClass1.f13815d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = anonymousClass1.f13816e;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.f13813d;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(flowCollector);
                    anonymousClass1.f13818v = null;
                    anonymousClass1.f13819w = null;
                    anonymousClass1.f13814A = null;
                    anonymousClass1.f13816e = 1;
                    if (flow.collect(anonymousClass2, anonymousClass1) == coroutineSingletons) {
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
        anonymousClass1 = new AnonymousClass1(nv0Var);
        Object obj2 = anonymousClass1.f13815d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = anonymousClass1.f13816e;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/network/EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1.java =====
package com.wispr.network;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.ts2;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1", m19201f = "EnterpriseIpBlockInterceptor.kt", m19202l = {195}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f13828d;

    /* renamed from: e */
    final /* synthetic */ EnterpriseIpBlockInterceptor f13829e;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1$a */
    public static final class C1927a<T> implements FlowCollector {

        /* renamed from: d */
        final /* synthetic */ EnterpriseIpBlockInterceptor f13830d;

        public C1927a(EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor) {
            this.f13830d = enterpriseIpBlockInterceptor;
        }

        /* renamed from: a */
        public final Object m6753a(boolean z, nv0<? super Unit> nv0Var) {
            AtomicBoolean atomicBoolean;
            if (z) {
                atomicBoolean = this.f13830d.signOutInFlight;
                atomicBoolean.set(false);
            }
            return Unit.f27308a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
            return m6753a(((Boolean) obj).booleanValue(), nv0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1(EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor, nv0<? super EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1> nv0Var) {
        super(2, nv0Var);
        this.f13829e = enterpriseIpBlockInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1(this.f13829e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ts2 ts2Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13828d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            ts2Var = this.f13829e.ipBlockStateRepository;
            Flow m15468k = FlowKt.m15468k(new C1925x4c803d07(ts2Var.m19563b()));
            C1927a c1927a = new C1927a(this.f13829e);
            this.f13828d = 1;
            if (m15468k.collect(c1927a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/network/EnterpriseIpBlockInterceptor$handleBlocked$1.java =====
package com.wispr.network;

import com.wispr.auth.EnterpriseIpSignOutTrigger;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.network.EnterpriseIpBlockInterceptor$handleBlocked$1", m19201f = "EnterpriseIpBlockInterceptor.kt", m19202l = {220}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseIpBlockInterceptor$handleBlocked$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f13831d;

    /* renamed from: e */
    private /* synthetic */ Object f13832e;

    /* renamed from: i */
    final /* synthetic */ EnterpriseIpBlockInterceptor f13833i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseIpBlockInterceptor$handleBlocked$1(EnterpriseIpBlockInterceptor enterpriseIpBlockInterceptor, nv0<? super EnterpriseIpBlockInterceptor$handleBlocked$1> nv0Var) {
        super(2, nv0Var);
        this.f13833i = enterpriseIpBlockInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        EnterpriseIpBlockInterceptor$handleBlocked$1 enterpriseIpBlockInterceptor$handleBlocked$1 = new EnterpriseIpBlockInterceptor$handleBlocked$1(this.f13833i, nv0Var);
        enterpriseIpBlockInterceptor$handleBlocked$1.f13832e = obj;
        return enterpriseIpBlockInterceptor$handleBlocked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((EnterpriseIpBlockInterceptor$handleBlocked$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13832e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13831d;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                x63Var = this.f13833i.signOutTrigger;
                EnterpriseIpSignOutTrigger enterpriseIpSignOutTrigger = (EnterpriseIpSignOutTrigger) ((te1) x63Var).get();
                this.f13832e = coroutineScope;
                this.f13831d = 1;
                if (enterpriseIpSignOutTrigger.m5179a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("#ip-block forceSignOutDueToIpBlock failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/network/EnterpriseIpBlockInterceptor.java =====
package com.wispr.network;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.a05;
import p000.db0;
import p000.em1;
import p000.fm1;
import p000.i45;
import p000.mq2;
import p000.o55;
import p000.oq2;
import p000.te1;
import p000.ts2;
import p000.x63;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u001aB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR(\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010 \u0012\u0004\b%\u0010\u0010\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010+¨\u0006-"}, m14736d2 = {"Lcom/wispr/network/EnterpriseIpBlockInterceptor;", "Loq2;", "Lts2;", "ipBlockStateRepository", "Lx63;", "Lcom/wispr/auth/EnterpriseIpSignOutTrigger;", "signOutTrigger", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lts2;Lx63;Lx63;)V", "", "h", "()Z", "", "d", "()V", "Lfm1;", "parsed", "g", "(Lfm1;)V", "Lmq2;", "chain", "Lo55;", "intercept", "(Lmq2;)Lo55;", "a", "Lts2;", "b", "Lx63;", "c", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "e", "()Lkotlinx/coroutines/CoroutineScope;", "i", "(Lkotlinx/coroutines/CoroutineScope;)V", "f", "triggerScope", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "observerStarted", "signOutInFlight", "Ljava/lang/Boolean;", "cachedIsIpAllowlistEnabled", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class EnterpriseIpBlockInterceptor implements oq2 {

    /* renamed from: h */
    private static final C1926a f13804h = new C1926a(null);

    /* renamed from: i */
    @Deprecated
    public static final long f13805i = 65536;

    /* renamed from: a, reason: from kotlin metadata */
    private final ts2 ipBlockStateRepository;

    /* renamed from: b, reason: from kotlin metadata */
    private final x63 signOutTrigger;

    /* renamed from: c, reason: from kotlin metadata */
    private final x63 analyticsInteractor;

    /* renamed from: d, reason: from kotlin metadata */
    private CoroutineScope triggerScope;

    /* renamed from: e, reason: from kotlin metadata */
    private final AtomicBoolean observerStarted;

    /* renamed from: f, reason: from kotlin metadata */
    private final AtomicBoolean signOutInFlight;

    /* renamed from: g, reason: from kotlin metadata */
    private volatile Boolean cachedIsIpAllowlistEnabled;

    public EnterpriseIpBlockInterceptor(ts2 ts2Var, x63 x63Var, x63 x63Var2) {
        ts2Var.getClass();
        x63Var.getClass();
        x63Var2.getClass();
        this.ipBlockStateRepository = ts2Var;
        this.signOutTrigger = x63Var;
        this.analyticsInteractor = x63Var2;
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.triggerScope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e));
        this.observerStarted = new AtomicBoolean(false);
        this.signOutInFlight = new AtomicBoolean(false);
    }

    /* renamed from: d */
    private final void m6747d() {
        if (this.observerStarted.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.triggerScope, null, null, new EnterpriseIpBlockInterceptor$ensureStateObserverStarted$1(this, null), 3);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m6748f() {
    }

    /* renamed from: g */
    private final void m6749g(fm1 parsed) {
        fm1 fm1Var = (fm1) this.ipBlockStateRepository.m19563b().getValue();
        this.ipBlockStateRepository.m19564c(parsed);
        if (Intrinsics.m14858c(fm1Var != null ? fm1Var.m11235f() : null, parsed.m11235f())) {
            return;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#ip-block enterprise IP-allowlist 403 — forcing sign-out (enterpriseId=", parsed.m11235f(), ")"), (Throwable) null, 4, (Object) null);
        if (this.signOutInFlight.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.triggerScope, null, null, new EnterpriseIpBlockInterceptor$handleBlocked$1(this, null), 3);
        }
    }

    /* renamed from: h */
    private final boolean m6750h() {
        Boolean bool = this.cachedIsIpAllowlistEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean isIpAllowlistEnabled = ((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).isIpAllowlistEnabled();
        this.cachedIsIpAllowlistEnabled = Boolean.valueOf(isIpAllowlistEnabled);
        return isIpAllowlistEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final CoroutineScope getTriggerScope() {
        return this.triggerScope;
    }

    /* renamed from: i */
    public final void m6752i(CoroutineScope coroutineScope) {
        coroutineScope.getClass();
        this.triggerScope = coroutineScope;
    }

    @Override // p000.oq2
    public o55 intercept(mq2 chain) {
        String str;
        fm1 m10104b;
        chain.getClass();
        if (!m6750h()) {
            a05 a05Var = (a05) chain;
            return a05Var.m17b(a05Var.f18e);
        }
        m6747d();
        a05 a05Var2 = (a05) chain;
        i45 i45Var = a05Var2.f18e;
        o55 m17b = a05Var2.m17b(i45Var);
        int i = m17b.f33015v;
        if (200 <= i && i < 300) {
            i45 i45Var2 = m17b.f33012d;
            i45Var2.getClass();
            if (i45Var2.f21224c.m20489a("Authorization") != null && this.ipBlockStateRepository.m19563b().getValue() != null) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#ip-block clearing state on authenticated 2xx (" + i45Var.f21222a.m19822b() + ")");
                this.ipBlockStateRepository.m19562a();
                return m17b;
            }
        } else if (400 <= i && i < 500) {
            try {
                str = m17b.m17431w(f13805i).m18906A();
            } catch (Exception e) {
                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), db0.m9159i("#ip-block failed to peek 4xx body: ", e.getMessage()), (Throwable) null, 4, (Object) null);
                str = null;
            }
            if (str != null && (m10104b = em1.f17139a.m10104b(str, i)) != null) {
                m6749g(m10104b);
            }
        }
        return m17b;
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/network/EnterpriseIpBlockInterceptor$a;", "", "<init>", "()V", "", "PEEK_BODY_BYTES", "J", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.network.EnterpriseIpBlockInterceptor$a */
    public static final class C1926a {
        public /* synthetic */ C1926a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1926a() {
        }
    }
}

// ===== FILE: com/wispr/network/FileJsonAdapter.java =====
package com.wispr.network;

import android.util.Base64;
import java.io.File;
import kotlin.Metadata;
import p000.e52;
import p000.tu1;
import p000.v96;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007b\u0002\b\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007b\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/network/FileJsonAdapter;", "", "<init>", "()V", "toJson", "", "file", "Ljava/io/File;", "Lcom/squareup/moshi/ToJson;", "fromJson", "path", "Lcom/squareup/moshi/FromJson;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FileJsonAdapter {
    @e52
    public final File fromJson(String path) {
        if (path != null) {
            return new File(path);
        }
        return null;
    }

    @v96
    public final String toJson(File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        return Base64.encodeToString(tu1.m19591a(file), 2);
    }
}
