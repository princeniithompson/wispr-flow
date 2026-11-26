
// ===== FILE: com/wispr/analytics/customerio/CustomerIoFlushPolicy$schedule$2.java =====
package com.wispr.analytics.customerio;

import com.segment.analytics.kotlin.core.C1669b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class CustomerIoFlushPolicy$schedule$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomerIoFlushPolicy$schedule$2(Object obj) {
        super(0, obj, C1669b.class, "flush", "flush()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m22669invoke() {
        ((C1669b) this.receiver).m4913a();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m22669invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoFlushPolicy$start$1.java =====
package com.wispr.analytics.customerio;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.analytics.customerio.CustomerIoFlushPolicy$start$1", m19201f = "CustomerIoFlushPolicy.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_KHMER_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class CustomerIoFlushPolicy$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $flush;
    int label;
    final /* synthetic */ CustomerIoFlushPolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerIoFlushPolicy$start$1(CustomerIoFlushPolicy customerIoFlushPolicy, Function0<Unit> function0, nv0<? super CustomerIoFlushPolicy$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = customerIoFlushPolicy;
        this.$flush = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new CustomerIoFlushPolicy$start$1(this.this$0, this.$flush, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((CustomerIoFlushPolicy$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlow stateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            stateFlow = this.this$0.isForeground;
            C17031 c17031 = new C17031(this.this$0, this.$flush, null);
            this.label = 1;
            if (FlowKt.m15463f(stateFlow, c17031, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "inForeground", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.analytics.customerio.CustomerIoFlushPolicy$start$1$1", m19201f = "CustomerIoFlushPolicy.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SOMALI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.customerio.CustomerIoFlushPolicy$start$1$1 */
    public static final class C17031 extends SuspendLambda implements Function2<Boolean, nv0<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $flush;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ CustomerIoFlushPolicy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17031(CustomerIoFlushPolicy customerIoFlushPolicy, Function0<Unit> function0, nv0<? super C17031> nv0Var) {
            super(2, nv0Var);
            this.this$0 = customerIoFlushPolicy;
            this.$flush = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17031 c17031 = new C17031(this.this$0, this.$flush, nv0Var);
            c17031.Z$0 = ((Boolean) obj).booleanValue();
            return c17031;
        }

        public final Object invoke(boolean z, nv0<? super Unit> nv0Var) {
            return ((C17031) create(Boolean.valueOf(z), nv0Var)).invokeSuspend(Unit.f27308a);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002c -> B:5:0x002f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                boolean r0 = r6.Z$0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f27361d
                int r2 = r6.label
                r3 = 1
                if (r2 == 0) goto L16
                if (r2 != r3) goto Lf
                kotlin.AbstractC3244b.m14748b(r7)
                goto L2f
            Lf:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                p000.ra0.m18551p(r6)
                r6 = 0
                return r6
            L16:
                kotlin.AbstractC3244b.m14748b(r7)
                if (r0 != 0) goto L1e
                kotlin.Unit r6 = kotlin.Unit.f27308a
                return r6
            L1e:
                com.wispr.analytics.customerio.CustomerIoFlushPolicy r7 = r6.this$0
                long r4 = com.wispr.analytics.customerio.CustomerIoFlushPolicy.access$getFlushIntervalMs$p(r7)
                r6.Z$0 = r0
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.m15300b(r4, r6)
                if (r7 != r1) goto L2f
                return r1
            L2f:
                com.wispr.analytics.customerio.CustomerIoFlushPolicy r7 = r6.this$0
                boolean r7 = com.wispr.analytics.customerio.CustomerIoFlushPolicy.access$tryBeginFlush(r7)
                if (r7 == 0) goto L1e
                kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.$flush
                r7.invoke()
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wispr.analytics.customerio.CustomerIoFlushPolicy$start$1.C17031.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (nv0<? super Unit>) obj2);
        }
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoFlushPolicy.java =====
package com.wispr.analytics.customerio;

import android.os.SystemClock;
import com.segment.analytics.kotlin.core.AbstractC1670c;
import com.segment.analytics.kotlin.core.C1669b;
import com.segment.analytics.kotlin.core.Storage$Constants;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import p000.C2467i5;
import p000.C2471i9;
import p000.de4;
import p000.fo0;
import p000.mz1;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 22\u00020\u0001:\u00012BC\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010 R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoFlushPolicy;", "Lmz1;", "Lkotlinx/coroutines/flow/StateFlow;", "", "isForeground", "", "flushIntervalMs", "", "flushAt", "Lcom/wispr/analytics/customerio/CustomerIoUploadHealth;", "health", "Lkotlin/Function0;", "clock", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;JILcom/wispr/analytics/customerio/CustomerIoUploadHealth;Lkotlin/jvm/functions/Function0;)V", "tryBeginFlush", "()Z", "Lcom/segment/analytics/kotlin/core/b;", "analytics", "", "schedule", "(Lcom/segment/analytics/kotlin/core/b;)V", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "", "pendingBatches", "flush", "start$Flow_App_shared", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "start", "unschedule", "()V", "Lcom/segment/analytics/kotlin/core/c;", "event", "updateState", "(Lcom/segment/analytics/kotlin/core/c;)V", "shouldFlush", "reset", "Lkotlinx/coroutines/flow/StateFlow;", "J", "I", "Lcom/wispr/analytics/customerio/CustomerIoUploadHealth;", "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/atomic/AtomicInteger;", "eventCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lkotlinx/coroutines/Job;", "timerJob", "Lkotlinx/coroutines/Job;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoFlushPolicy implements mz1 {
    public static final int FLUSH_AT = 20;
    private final Function0<Long> clock;
    private final AtomicInteger eventCount;
    private final int flushAt;
    private final long flushIntervalMs;
    private final CustomerIoUploadHealth health;
    private final StateFlow<Boolean> isForeground;
    private volatile Function0<? extends Set<String>> pendingBatches;
    private volatile Job timerJob;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long FLUSH_INTERVAL_MS = 300000;
    private static final long MAX_RETRY_DELAY_MS = 3600000;
    private static final long SETTLE_DELAY_MS = 60000;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.analytics.customerio.CustomerIoFlushPolicy$1 */
    public static final /* synthetic */ class C17021 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C17021 INSTANCE = new C17021();

        public C17021() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public /* synthetic */ CustomerIoFlushPolicy(StateFlow stateFlow, long j, int i, CustomerIoUploadHealth customerIoUploadHealth, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateFlow, (i2 & 2) != 0 ? FLUSH_INTERVAL_MS : j, (i2 & 4) != 0 ? 20 : i, (i2 & 8) != 0 ? new CustomerIoUploadHealth(FLUSH_INTERVAL_MS, MAX_RETRY_DELAY_MS, SETTLE_DELAY_MS) : customerIoUploadHealth, (i2 & 16) != 0 ? C17021.INSTANCE : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set schedule$lambda$0(C1669b c1669b) {
        return CollectionsKt.m14786q0(de4.m9401x(c1669b.m4914b().mo2211a(Storage$Constants.Events)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean tryBeginFlush() {
        return this.health.tryBeginFlush(((Number) this.clock.invoke()).longValue(), ((Boolean) this.isForeground.getValue()).booleanValue(), (Set) this.pendingBatches.invoke());
    }

    @Override // p000.mz1
    public void reset() {
        this.eventCount.set(0);
    }

    @Override // p000.mz1
    public void schedule(C1669b analytics) {
        analytics.getClass();
        C2471i9 c2471i9 = analytics.f11262e;
        CoroutineScope m15287a = CoroutineScopeKt.m15287a(((ContextScope) c2471i9.f21332i).f29181d.plus((ExecutorCoroutineDispatcherImpl) c2471i9.f21329A));
        C2467i5 c2467i5 = new C2467i5(22);
        c2467i5.f21241e = analytics;
        VarHandle.storeStoreFence();
        start$Flow_App_shared(m15287a, c2467i5, new CustomerIoFlushPolicy$schedule$2(analytics));
    }

    @Override // p000.mz1
    public boolean shouldFlush() {
        return this.eventCount.get() >= this.flushAt && tryBeginFlush();
    }

    public final synchronized void start$Flow_App_shared(CoroutineScope scope, Function0<? extends Set<String>> pendingBatches, Function0<Unit> flush) {
        scope.getClass();
        pendingBatches.getClass();
        flush.getClass();
        Job job = this.timerJob;
        if (job == null || !job.isActive()) {
            this.pendingBatches = pendingBatches;
            this.timerJob = BuildersKt.m15240d(scope, null, null, new CustomerIoFlushPolicy$start$1(this, flush, null), 3);
        }
    }

    @Override // p000.mz1
    public synchronized void unschedule() {
        try {
            Job job = this.timerJob;
            if (job != null) {
                job.mo15328e(null);
            }
            this.timerJob = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.mz1
    public void updateState(AbstractC1670c event) {
        event.getClass();
        this.eventCount.incrementAndGet();
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoFlushPolicy$Companion;", "", "<init>", "()V", "FLUSH_INTERVAL_MS", "", "getFLUSH_INTERVAL_MS", "()J", "FLUSH_AT", "", "MAX_RETRY_DELAY_MS", "getMAX_RETRY_DELAY_MS", "SETTLE_DELAY_MS", "getSETTLE_DELAY_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getFLUSH_INTERVAL_MS() {
            return CustomerIoFlushPolicy.FLUSH_INTERVAL_MS;
        }

        public final long getMAX_RETRY_DELAY_MS() {
            return CustomerIoFlushPolicy.MAX_RETRY_DELAY_MS;
        }

        public final long getSETTLE_DELAY_MS() {
            return CustomerIoFlushPolicy.SETTLE_DELAY_MS;
        }

        private Companion() {
        }
    }

    public CustomerIoFlushPolicy(StateFlow<Boolean> stateFlow, long j, int i, CustomerIoUploadHealth customerIoUploadHealth, Function0<Long> function0) {
        stateFlow.getClass();
        customerIoUploadHealth.getClass();
        function0.getClass();
        this.isForeground = stateFlow;
        this.flushIntervalMs = j;
        this.flushAt = i;
        this.health = customerIoUploadHealth;
        this.clock = function0;
        this.eventCount = new AtomicInteger(0);
        this.pendingBatches = new fo0(25);
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoInAppEventListener.java =====
package com.wispr.analytics.customerio;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.shared.analytics.AnalyticsEvent;
import io.customer.messaginginapp.type.InAppEventListener;
import io.customer.messaginginapp.type.InAppMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0014¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoInAppEventListener;", "Lio/customer/messaginginapp/type/InAppEventListener;", "presence", "Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "messageShown", "", "message", "Lio/customer/messaginginapp/type/InAppMessage;", "messageDismissed", "errorWithMessage", "messageActionTaken", "actionValue", "", "actionName", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoInAppEventListener implements InAppEventListener {
    private final AnalyticsInteractor analyticsInteractor;
    private final CustomerIoInAppPresence presence;

    public CustomerIoInAppEventListener(CustomerIoInAppPresence customerIoInAppPresence, AnalyticsInteractor analyticsInteractor) {
        customerIoInAppPresence.getClass();
        analyticsInteractor.getClass();
        this.presence = customerIoInAppPresence;
        this.analyticsInteractor = analyticsInteractor;
    }

    @Override // io.customer.messaginginapp.type.InAppEventListener
    public void errorWithMessage(InAppMessage message) {
        Map analyticsProperties;
        message.getClass();
        this.presence.onGone(CustomerIoInAppEventListenerKt.presenceKey(message));
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        analyticsProperties = CustomerIoInAppEventListenerKt.analyticsProperties(message);
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.CustomerIoInAppEvent.Error(analyticsProperties), null, null, null, null, 30, null);
    }

    @Override // io.customer.messaginginapp.type.InAppEventListener
    public void messageActionTaken(InAppMessage message, String actionValue, String actionName) {
        Map analyticsProperties;
        String withoutQueryOrFragment;
        message.getClass();
        actionValue.getClass();
        actionName.getClass();
        analyticsProperties = CustomerIoInAppEventListenerKt.analyticsProperties(message);
        Pair pair = new Pair(AnalyticsEvent.Property.IN_APP_ACTION_NAME.getKey(), actionName);
        String key = AnalyticsEvent.Property.IN_APP_ACTION_VALUE.getKey();
        withoutQueryOrFragment = CustomerIoInAppEventListenerKt.withoutQueryOrFragment(actionValue);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.CustomerIoInAppEvent.ActionTaken(C3248c.m14842j(analyticsProperties, C3248c.m14838f(pair, new Pair(key, withoutQueryOrFragment)))), null, null, null, null, 30, null);
    }

    @Override // io.customer.messaginginapp.type.InAppEventListener
    public void messageDismissed(InAppMessage message) {
        Map analyticsProperties;
        message.getClass();
        this.presence.onGone(CustomerIoInAppEventListenerKt.presenceKey(message));
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        analyticsProperties = CustomerIoInAppEventListenerKt.analyticsProperties(message);
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.CustomerIoInAppEvent.Dismissed(analyticsProperties), null, null, null, null, 30, null);
    }

    @Override // io.customer.messaginginapp.type.InAppEventListener
    public void messageShown(InAppMessage message) {
        Map analyticsProperties;
        message.getClass();
        this.presence.onShown(CustomerIoInAppEventListenerKt.presenceKey(message));
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        analyticsProperties = CustomerIoInAppEventListenerKt.analyticsProperties(message);
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.CustomerIoInAppEvent.Shown(analyticsProperties), null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoInAppEventListenerKt.java =====
package com.wispr.analytics.customerio;

import com.wispr.shared.analytics.AnalyticsEvent;
import io.customer.messaginginapp.type.InAppMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\u0018\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0002H\u0002¨\u0006\u0007"}, m14736d2 = {"presenceKey", "", "Lio/customer/messaginginapp/type/InAppMessage;", "withoutQueryOrFragment", "analyticsProperties", "", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoInAppEventListenerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> analyticsProperties(InAppMessage inAppMessage) {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.IN_APP_MESSAGE_ID.getKey(), inAppMessage.getMessageId());
        String deliveryId = inAppMessage.getDeliveryId();
        if (deliveryId != null) {
            mapBuilder.put(AnalyticsEvent.Property.IN_APP_DELIVERY_ID.getKey(), deliveryId);
        }
        return mapBuilder.m14824b();
    }

    public static final String presenceKey(InAppMessage inAppMessage) {
        inAppMessage.getClass();
        String queueId = inAppMessage.getQueueId();
        return queueId == null ? inAppMessage.getMessageId() : queueId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String withoutQueryOrFragment(String str) {
        return StringsKt.m15184c0(StringsKt.m15184c0(str, '#'), '?');
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoInAppEventListener_Factory.java =====
package com.wispr.analytics.customerio;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class CustomerIoInAppEventListener_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 presenceProvider;

    private CustomerIoInAppEventListener_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.presenceProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static CustomerIoInAppEventListener_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new CustomerIoInAppEventListener_Factory(xw4Var, xw4Var2);
    }

    public static CustomerIoInAppEventListener newInstance(CustomerIoInAppPresence customerIoInAppPresence, AnalyticsInteractor analyticsInteractor) {
        return new CustomerIoInAppEventListener(customerIoInAppPresence, analyticsInteractor);
    }

    @Override // p000.yw4
    public CustomerIoInAppEventListener get() {
        return newInstance((CustomerIoInAppPresence) this.presenceProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoInAppPresence.java =====
package com.wispr.analytics.customerio;

import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.oj5;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fÊ\u0001\u0002\b\u0015¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoInAppPresence;", "", "<init>", "()V", "Ljavax/inject/Inject;", "_visibleMessageKeys", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "visibleMessageKeys", "Lkotlinx/coroutines/flow/StateFlow;", "getVisibleMessageKeys", "()Lkotlinx/coroutines/flow/StateFlow;", "isMessageVisible", "", "()Z", "onShown", "", "messageKey", "onGone", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoInAppPresence {
    private final MutableStateFlow<Set<String>> _visibleMessageKeys;
    private final StateFlow<Set<String>> visibleMessageKeys;

    public CustomerIoInAppPresence() {
        MutableStateFlow<Set<String>> m15518a = StateFlowKt.m15518a(EmptySet.f27313d);
        this._visibleMessageKeys = m15518a;
        this.visibleMessageKeys = FlowKt.m15459b(m15518a);
    }

    public final StateFlow<Set<String>> getVisibleMessageKeys() {
        return this.visibleMessageKeys;
    }

    public final boolean isMessageVisible() {
        return !((Collection) this._visibleMessageKeys.getValue()).isEmpty();
    }

    public final void onGone(String messageKey) {
        Object value;
        messageKey.getClass();
        MutableStateFlow<Set<String>> mutableStateFlow = this._visibleMessageKeys;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, oj5.m17600e(messageKey, (Set) value)));
    }

    public final void onShown(String messageKey) {
        Object value;
        messageKey.getClass();
        MutableStateFlow<Set<String>> mutableStateFlow = this._visibleMessageKeys;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, oj5.m17602g(messageKey, (Set) value)));
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoInAppPresence_Factory.java =====
package com.wispr.analytics.customerio;

import p000.xw4;

/* loaded from: classes2.dex */
public final class CustomerIoInAppPresence_Factory implements xw4 {

    public static final class InstanceHolder {
        static final CustomerIoInAppPresence_Factory INSTANCE = new CustomerIoInAppPresence_Factory();

        private InstanceHolder() {
        }
    }

    public static CustomerIoInAppPresence_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CustomerIoInAppPresence newInstance() {
        return new CustomerIoInAppPresence();
    }

    @Override // p000.yw4
    public CustomerIoInAppPresence get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/analytics/customerio/CustomerIoUploadHealth.java =====
package com.wispr.analytics.customerio;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u0018\u001a\u00020\u0003J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoUploadHealth;", "", "baseRetryDelayMs", "", "maxRetryDelayMs", "settleDelayMs", "<init>", "(JJJ)V", "lastFlushAtMs", "Ljava/lang/Long;", "batchesAtLastFlush", "", "", "lastFlushEvaluated", "", "value", "", "consecutiveFailures", "getConsecutiveFailures", "()I", "tryBeginFlush", "nowMs", "inForeground", "pendingBatches", "retryDelayMs", "evaluateLastFlush", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoUploadHealth {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_DOUBLINGS = 20;
    private final long baseRetryDelayMs;
    private int consecutiveFailures;
    private Long lastFlushAtMs;
    private final long maxRetryDelayMs;
    private final long settleDelayMs;
    private Set<String> batchesAtLastFlush = EmptySet.f27313d;
    private boolean lastFlushEvaluated = true;

    public CustomerIoUploadHealth(long j, long j2, long j3) {
        this.baseRetryDelayMs = j;
        this.maxRetryDelayMs = j2;
        this.settleDelayMs = j3;
    }

    private final void evaluateLastFlush(Set<String> pendingBatches) {
        if (!this.batchesAtLastFlush.isEmpty()) {
            Set<String> set = this.batchesAtLastFlush;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (!pendingBatches.contains((String) it.next())) {
                        this.consecutiveFailures = 0;
                        break;
                    }
                }
            }
            if (!this.lastFlushEvaluated) {
                this.consecutiveFailures++;
            }
        }
        this.lastFlushEvaluated = true;
    }

    public final synchronized int getConsecutiveFailures() {
        return this.consecutiveFailures;
    }

    public final synchronized long retryDelayMs() {
        int i = this.consecutiveFailures;
        if (i == 0) {
            return 0L;
        }
        int i2 = i - 1;
        if (i2 > 20) {
            i2 = 20;
        }
        long j = this.baseRetryDelayMs << i2;
        long j2 = this.maxRetryDelayMs;
        if (j > j2) {
            j = j2;
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        r8.lastFlushAtMs = java.lang.Long.valueOf(r9);
        r8.batchesAtLastFlush = r12;
        r8.lastFlushEvaluated = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean tryBeginFlush(long nowMs, boolean inForeground, Set<String> pendingBatches) {
        pendingBatches.getClass();
        Long l = this.lastFlushAtMs;
        if (l != null && nowMs - l.longValue() < this.settleDelayMs) {
            return false;
        }
        evaluateLastFlush(pendingBatches);
        boolean z = true;
        if (this.consecutiveFailures != 0 && (!inForeground || (l != null && nowMs - l.longValue() < retryDelayMs()))) {
            z = false;
        }
        return z;
    }

    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/analytics/customerio/CustomerIoUploadHealth$Companion;", "", "<init>", "()V", "MAX_DOUBLINGS", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/analytics/customerio/ProcessForegroundState.java =====
package com.wispr.analytics.customerio;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.RunnableC2236da;
import p000.ec3;

@Metadata(m14735d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/analytics/customerio/ProcessForegroundState;", "", "<init>", "()V", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "registered", "Ljava/util/concurrent/atomic/AtomicBoolean;", "observer", "com/wispr/analytics/customerio/ProcessForegroundState$observer$1", "Lcom/wispr/analytics/customerio/ProcessForegroundState$observer$1;", "observe", "Lkotlinx/coroutines/flow/StateFlow;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ProcessForegroundState {
    public static final ProcessForegroundState INSTANCE = new ProcessForegroundState();
    private static final MutableStateFlow<Boolean> state = StateFlowKt.m15518a(Boolean.FALSE);
    private static final AtomicBoolean registered = new AtomicBoolean(false);
    private static final ProcessForegroundState$observer$1 observer = new DefaultLifecycleObserver() { // from class: com.wispr.analytics.customerio.ProcessForegroundState$observer$1
        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ void onCreate(ec3 ec3Var) {
            super.onCreate(ec3Var);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ void onDestroy(ec3 ec3Var) {
            super.onDestroy(ec3Var);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ void onPause(ec3 ec3Var) {
            super.onPause(ec3Var);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ void onResume(ec3 ec3Var) {
            super.onResume(ec3Var);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(ec3 owner) {
            MutableStateFlow mutableStateFlow;
            owner.getClass();
            mutableStateFlow = ProcessForegroundState.state;
            mutableStateFlow.setValue(Boolean.TRUE);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(ec3 owner) {
            MutableStateFlow mutableStateFlow;
            owner.getClass();
            mutableStateFlow = ProcessForegroundState.state;
            mutableStateFlow.setValue(Boolean.FALSE);
        }
    };

    private ProcessForegroundState() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$0() {
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f5621L;
        ProcessLifecycleOwner.f5621L.f5622A.addObserver(observer);
    }

    public final StateFlow<Boolean> observe() {
        if (registered.compareAndSet(false, true)) {
            RunnableC2236da runnableC2236da = new RunnableC2236da(2);
            Looper mainLooper = Looper.getMainLooper();
            if (Intrinsics.m14858c(Looper.myLooper(), mainLooper)) {
                observe$lambda$0();
            } else {
                new Handler(mainLooper).post(runnableC2236da);
            }
        }
        return FlowKt.m15459b(state);
    }
}
