
// ===== FILE: com/wispr/payment/wordlimit/C1940xbef5b89.java =====
package com.wispr.payment.wordlimit;

import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1940xbef5b89 extends AbstractC3249a implements CoroutineExceptionHandler {
    public C1940xbef5b89(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge("WeeklyWordLimitsEnrollment", "Uncaught exception in enrollment scope", exception);
    }
}

// ===== FILE: com/wispr/payment/wordlimit/C1941x48b169f2.java =====
package com.wispr.payment.wordlimit;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1 */
/* loaded from: classes2.dex */
public final class C1941x48b169f2 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C1941x48b169f2.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1$2", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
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
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((Boolean) obj).booleanValue()) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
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
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public C1941x48b169f2(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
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
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                Object obj = anonymousClass1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = anonymousClass1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(flowCollector);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 1;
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
        Object obj2 = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = anonymousClass1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/C1956a.java =====
package com.wispr.payment.wordlimit;

import com.wispr.payment.wordlimit.WordLimitEngine;
import java.util.function.UnaryOperator;

/* renamed from: com.wispr.payment.wordlimit.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1956a implements UnaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f13836a;

    /* renamed from: b */
    public /* synthetic */ long f13837b;

    public /* synthetic */ C1956a(int i) {
        this.f13836a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        WordLimitEngine.Projection onWeeklyBoundary$lambda$0$0;
        HardHoldEpisode onPressHeld$lambda$0;
        switch (this.f13836a) {
            case 0:
                onWeeklyBoundary$lambda$0$0 = WordLimitEngine.onWeeklyBoundary$lambda$0$0(this.f13837b, (WordLimitEngine.Projection) obj);
                return onWeeklyBoundary$lambda$0$0;
            default:
                onPressHeld$lambda$0 = WordLimitEngine.onPressHeld$lambda$0(this.f13837b, (HardHoldEpisode) obj);
                return onPressHeld$lambda$0;
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/C1957b.java =====
package com.wispr.payment.wordlimit;

import com.wispr.payment.wordlimit.WordLimitEngine;
import java.util.function.UnaryOperator;

/* renamed from: com.wispr.payment.wordlimit.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1957b implements UnaryOperator {

    /* renamed from: a */
    public /* synthetic */ int f13838a;

    /* renamed from: b */
    public /* synthetic */ long f13839b;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        WordLimitEngine.Projection reconcileServerLocked$lambda$0;
        reconcileServerLocked$lambda$0 = WordLimitEngine.reconcileServerLocked$lambda$0(this.f13838a, this.f13839b, (WordLimitEngine.Projection) obj);
        return reconcileServerLocked$lambda$0;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/C1958c.java =====
package com.wispr.payment.wordlimit;

import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.transcription.MobileWordsSnapshot;
import java.util.function.UnaryOperator;

/* renamed from: com.wispr.payment.wordlimit.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1958c implements UnaryOperator {

    /* renamed from: a */
    public /* synthetic */ MobileWordsSnapshot f13840a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        WordLimitEngine.Projection onUsageSnapshot$lambda$0$0;
        onUsageSnapshot$lambda$0$0 = WordLimitEngine.onUsageSnapshot$lambda$0$0(this.f13840a, (WordLimitEngine.Projection) obj);
        return onUsageSnapshot$lambda$0$0;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/DictationGate.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/DictationGate;", "", "Allow", "Warn", "SoftLimit", "Block", "Lcom/wispr/payment/wordlimit/DictationGate$Allow;", "Lcom/wispr/payment/wordlimit/DictationGate$Block;", "Lcom/wispr/payment/wordlimit/DictationGate$SoftLimit;", "Lcom/wispr/payment/wordlimit/DictationGate$Warn;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DictationGate {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/DictationGate$Allow;", "Lcom/wispr/payment/wordlimit/DictationGate;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Allow implements DictationGate {
        public static final Allow INSTANCE = new Allow();

        private Allow() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Allow);
        }

        public int hashCode() {
            return 504696104;
        }

        public String toString() {
            return "Allow";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/DictationGate$Block;", "Lcom/wispr/payment/wordlimit/DictationGate;", "wordsUsed", "", "resetEpochMillis", "", "<init>", "(IJ)V", "getWordsUsed", "()I", "getResetEpochMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Block implements DictationGate {
        private final long resetEpochMillis;
        private final int wordsUsed;

        public Block(int i, long j) {
            this.wordsUsed = i;
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ Block copy$default(Block block, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = block.wordsUsed;
            }
            if ((i2 & 2) != 0) {
                j = block.resetEpochMillis;
            }
            return block.copy(i, j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final Block copy(int wordsUsed, long resetEpochMillis) {
            return new Block(wordsUsed, resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Block)) {
                return false;
            }
            Block block = (Block) other;
            return this.wordsUsed == block.wordsUsed && this.resetEpochMillis == block.resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis) + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return "Block(wordsUsed=" + this.wordsUsed + ", resetEpochMillis=" + this.resetEpochMillis + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/DictationGate$SoftLimit;", "Lcom/wispr/payment/wordlimit/DictationGate;", "wordsUsed", "", "resetEpochMillis", "", "<init>", "(IJ)V", "getWordsUsed", "()I", "getResetEpochMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class SoftLimit implements DictationGate {
        private final long resetEpochMillis;
        private final int wordsUsed;

        public SoftLimit(int i, long j) {
            this.wordsUsed = i;
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ SoftLimit copy$default(SoftLimit softLimit, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = softLimit.wordsUsed;
            }
            if ((i2 & 2) != 0) {
                j = softLimit.resetEpochMillis;
            }
            return softLimit.copy(i, j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final SoftLimit copy(int wordsUsed, long resetEpochMillis) {
            return new SoftLimit(wordsUsed, resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SoftLimit)) {
                return false;
            }
            SoftLimit softLimit = (SoftLimit) other;
            return this.wordsUsed == softLimit.wordsUsed && this.resetEpochMillis == softLimit.resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis) + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return "SoftLimit(wordsUsed=" + this.wordsUsed + ", resetEpochMillis=" + this.resetEpochMillis + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/DictationGate$Warn;", "Lcom/wispr/payment/wordlimit/DictationGate;", "wordsRemaining", "", "wordsUsed", "<init>", "(II)V", "getWordsRemaining", "()I", "getWordsUsed", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Warn implements DictationGate {
        private final int wordsRemaining;
        private final int wordsUsed;

        public Warn(int i, int i2) {
            this.wordsRemaining = i;
            this.wordsUsed = i2;
        }

        public static /* synthetic */ Warn copy$default(Warn warn, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = warn.wordsRemaining;
            }
            if ((i3 & 2) != 0) {
                i2 = warn.wordsUsed;
            }
            return warn.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public final Warn copy(int wordsRemaining, int wordsUsed) {
            return new Warn(wordsRemaining, wordsUsed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Warn)) {
                return false;
            }
            Warn warn = (Warn) other;
            return this.wordsRemaining == warn.wordsRemaining && this.wordsUsed == warn.wordsUsed;
        }

        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Integer.hashCode(this.wordsUsed) + (Integer.hashCode(this.wordsRemaining) * 31);
        }

        public String toString() {
            return sx2.m19183o("Warn(wordsRemaining=", this.wordsRemaining, this.wordsUsed, ", wordsUsed=", ")");
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/EnrollResult.java =====
package com.wispr.payment.wordlimit;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/EnrollResult;", "", "Success", "HttpError", "NetworkError", "Lcom/wispr/payment/wordlimit/EnrollResult$HttpError;", "Lcom/wispr/payment/wordlimit/EnrollResult$NetworkError;", "Lcom/wispr/payment/wordlimit/EnrollResult$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface EnrollResult {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/EnrollResult$HttpError;", "Lcom/wispr/payment/wordlimit/EnrollResult;", "code", "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class HttpError implements EnrollResult {
        private final int code;

        public HttpError(int i) {
            this.code = i;
        }

        public static /* synthetic */ HttpError copy$default(HttpError httpError, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = httpError.code;
            }
            return httpError.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final HttpError copy(int code) {
            return new HttpError(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HttpError) && this.code == ((HttpError) other).code;
        }

        public final int getCode() {
            return this.code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        public String toString() {
            return sx2.m19177i(this.code, "HttpError(code=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/EnrollResult$NetworkError;", "Lcom/wispr/payment/wordlimit/EnrollResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NetworkError implements EnrollResult {
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NetworkError);
        }

        public int hashCode() {
            return 282589320;
        }

        public String toString() {
            return "NetworkError";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/EnrollResult$Success;", "Lcom/wispr/payment/wordlimit/EnrollResult;", AuthSignalTelemetry.C1705a.OUTCOME, "", "weeklyWordLimits", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "<init>", "(Ljava/lang/String;Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;)V", "getOutcome", "()Ljava/lang/String;", "getWeeklyWordLimits", "()Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Success implements EnrollResult {
        private final String outcome;
        private final ServedWeeklyWordLimits weeklyWordLimits;

        public Success(String str, ServedWeeklyWordLimits servedWeeklyWordLimits) {
            servedWeeklyWordLimits.getClass();
            this.outcome = str;
            this.weeklyWordLimits = servedWeeklyWordLimits;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, ServedWeeklyWordLimits servedWeeklyWordLimits, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.outcome;
            }
            if ((i & 2) != 0) {
                servedWeeklyWordLimits = success.weeklyWordLimits;
            }
            return success.copy(str, servedWeeklyWordLimits);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* renamed from: component2, reason: from getter */
        public final ServedWeeklyWordLimits getWeeklyWordLimits() {
            return this.weeklyWordLimits;
        }

        public final Success copy(String outcome, ServedWeeklyWordLimits weeklyWordLimits) {
            weeklyWordLimits.getClass();
            return new Success(outcome, weeklyWordLimits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m14858c(this.outcome, success.outcome) && Intrinsics.m14858c(this.weeklyWordLimits, success.weeklyWordLimits);
        }

        public final String getOutcome() {
            return this.outcome;
        }

        public final ServedWeeklyWordLimits getWeeklyWordLimits() {
            return this.weeklyWordLimits;
        }

        public int hashCode() {
            String str = this.outcome;
            return this.weeklyWordLimits.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "Success(outcome=" + this.outcome + ", weeklyWordLimits=" + this.weeklyWordLimits + ")";
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/HardCapLock.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/HardCapLock;", "", "wordsUsed", "", "<init>", "(I)V", "getWordsUsed", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HardCapLock {
    private final int wordsUsed;

    public HardCapLock(int i) {
        this.wordsUsed = i;
    }

    public static /* synthetic */ HardCapLock copy$default(HardCapLock hardCapLock, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hardCapLock.wordsUsed;
        }
        return hardCapLock.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWordsUsed() {
        return this.wordsUsed;
    }

    public final HardCapLock copy(int wordsUsed) {
        return new HardCapLock(wordsUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HardCapLock) && this.wordsUsed == ((HardCapLock) other).wordsUsed;
    }

    public final int getWordsUsed() {
        return this.wordsUsed;
    }

    public int hashCode() {
        return Integer.hashCode(this.wordsUsed);
    }

    public String toString() {
        return sx2.m19177i(this.wordsUsed, "HardCapLock(wordsUsed=", ")");
    }
}

// ===== FILE: com/wispr/payment/wordlimit/HardCapUnlock.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/HardCapUnlock;", "", "heldPresses", "", "msSinceFirstHold", "", "msSinceLastHold", "<init>", "(IJJ)V", "getHeldPresses", "()I", "getMsSinceFirstHold", "()J", "getMsSinceLastHold", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HardCapUnlock {
    private final int heldPresses;
    private final long msSinceFirstHold;
    private final long msSinceLastHold;

    public HardCapUnlock(int i, long j, long j2) {
        this.heldPresses = i;
        this.msSinceFirstHold = j;
        this.msSinceLastHold = j2;
    }

    public static /* synthetic */ HardCapUnlock copy$default(HardCapUnlock hardCapUnlock, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hardCapUnlock.heldPresses;
        }
        if ((i2 & 2) != 0) {
            j = hardCapUnlock.msSinceFirstHold;
        }
        if ((i2 & 4) != 0) {
            j2 = hardCapUnlock.msSinceLastHold;
        }
        return hardCapUnlock.copy(i, j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHeldPresses() {
        return this.heldPresses;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMsSinceFirstHold() {
        return this.msSinceFirstHold;
    }

    /* renamed from: component3, reason: from getter */
    public final long getMsSinceLastHold() {
        return this.msSinceLastHold;
    }

    public final HardCapUnlock copy(int heldPresses, long msSinceFirstHold, long msSinceLastHold) {
        return new HardCapUnlock(heldPresses, msSinceFirstHold, msSinceLastHold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HardCapUnlock)) {
            return false;
        }
        HardCapUnlock hardCapUnlock = (HardCapUnlock) other;
        return this.heldPresses == hardCapUnlock.heldPresses && this.msSinceFirstHold == hardCapUnlock.msSinceFirstHold && this.msSinceLastHold == hardCapUnlock.msSinceLastHold;
    }

    public final int getHeldPresses() {
        return this.heldPresses;
    }

    public final long getMsSinceFirstHold() {
        return this.msSinceFirstHold;
    }

    public final long getMsSinceLastHold() {
        return this.msSinceLastHold;
    }

    public int hashCode() {
        return Long.hashCode(this.msSinceLastHold) + sx2.m19170b(Integer.hashCode(this.heldPresses) * 31, 31, this.msSinceFirstHold);
    }

    public String toString() {
        return "HardCapUnlock(heldPresses=" + this.heldPresses + ", msSinceFirstHold=" + this.msSinceFirstHold + ", msSinceLastHold=" + this.msSinceLastHold + ")";
    }
}

// ===== FILE: com/wispr/payment/wordlimit/HardHoldEpisode.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/HardHoldEpisode;", "", "count", "", "firstAt", "", "lastAt", "<init>", "(IJJ)V", "getCount", "()I", "getFirstAt", "()J", "getLastAt", "plusHold", "nowMillis", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class HardHoldEpisode {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HardHoldEpisode NONE = new HardHoldEpisode(0, 0, 0);
    private final int count;
    private final long firstAt;
    private final long lastAt;

    public HardHoldEpisode(int i, long j, long j2) {
        this.count = i;
        this.firstAt = j;
        this.lastAt = j2;
    }

    public static /* synthetic */ HardHoldEpisode copy$default(HardHoldEpisode hardHoldEpisode, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hardHoldEpisode.count;
        }
        if ((i2 & 2) != 0) {
            j = hardHoldEpisode.firstAt;
        }
        if ((i2 & 4) != 0) {
            j2 = hardHoldEpisode.lastAt;
        }
        return hardHoldEpisode.copy(i, j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component2, reason: from getter */
    public final long getFirstAt() {
        return this.firstAt;
    }

    /* renamed from: component3, reason: from getter */
    public final long getLastAt() {
        return this.lastAt;
    }

    public final HardHoldEpisode copy(int count, long firstAt, long lastAt) {
        return new HardHoldEpisode(count, firstAt, lastAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HardHoldEpisode)) {
            return false;
        }
        HardHoldEpisode hardHoldEpisode = (HardHoldEpisode) other;
        return this.count == hardHoldEpisode.count && this.firstAt == hardHoldEpisode.firstAt && this.lastAt == hardHoldEpisode.lastAt;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getFirstAt() {
        return this.firstAt;
    }

    public final long getLastAt() {
        return this.lastAt;
    }

    public int hashCode() {
        return Long.hashCode(this.lastAt) + sx2.m19170b(Integer.hashCode(this.count) * 31, 31, this.firstAt);
    }

    public final HardHoldEpisode plusHold(long nowMillis) {
        int i = this.count;
        return i == 0 ? new HardHoldEpisode(1, nowMillis, nowMillis) : copy$default(this, i + 1, 0L, nowMillis, 2, null);
    }

    public String toString() {
        return "HardHoldEpisode(count=" + this.count + ", firstAt=" + this.firstAt + ", lastAt=" + this.lastAt + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/HardHoldEpisode$Companion;", "", "<init>", "()V", "NONE", "Lcom/wispr/payment/wordlimit/HardHoldEpisode;", "getNONE", "()Lcom/wispr/payment/wordlimit/HardHoldEpisode;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HardHoldEpisode getNONE() {
            return HardHoldEpisode.NONE;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient$enroll$1.java =====
package com.wispr.payment.wordlimit;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.wordlimit.RemoteWeeklyWordLimitsEnrollClient", m19201f = "WeeklyWordLimitsEnrollClient.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SINDHI_VALUE}, m19203m = "enroll", m19204v = 2)
/* loaded from: classes2.dex */
public final class RemoteWeeklyWordLimitsEnrollClient$enroll$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RemoteWeeklyWordLimitsEnrollClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteWeeklyWordLimitsEnrollClient$enroll$1(RemoteWeeklyWordLimitsEnrollClient remoteWeeklyWordLimitsEnrollClient, nv0<? super RemoteWeeklyWordLimitsEnrollClient$enroll$1> nv0Var) {
        super(nv0Var);
        this.this$0 = remoteWeeklyWordLimitsEnrollClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.enroll(0, this);
    }
}

// ===== FILE: com/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient.java =====
package com.wispr.payment.wordlimit;

import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.models.WeeklyWordLimitsEnrollRequest;
import com.wispr.flow.openapi.models.WeeklyWordLimitsPlatform;
import com.wispr.payment.wordlimit.EnrollResult;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import p000.jk5;
import p000.n55;
import p000.np4;
import p000.nv0;
import p000.o55;
import p000.qk5;
import p000.r96;
import p000.ra0;
import p000.s55;
import p000.u55;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R?\u0010\u001f\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u0019 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u0019\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient;", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient;", "Ly54;", "okHttpClientBuilder", "", "baseUrl", "", "isDebug", "<init>", "(Ly54;Ljava/lang/String;Z)V", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "raw", "Lcom/wispr/payment/wordlimit/EnrollResult;", "decode", "(Ljava/lang/String;)Lcom/wispr/payment/wordlimit/EnrollResult;", "", "attempt", "enroll", "(ILnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollApi;", r96.C3625b.API, "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollApi;", "Lcom/squareup/moshi/JsonAdapter;", "", "kotlin.jvm.PlatformType", "anyAdapter$delegate", "Ly63;", "getAnyAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "anyAdapter", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RemoteWeeklyWordLimitsEnrollClient implements WeeklyWordLimitsEnrollClient {
    public static final int CLIENT_LIMITS_VERSION = 1;

    /* renamed from: anyAdapter$delegate, reason: from kotlin metadata */
    private final y63 anyAdapter;
    private final WeeklyWordLimitsEnrollApi api;

    public RemoteWeeklyWordLimitsEnrollClient(y54 y54Var, String str, boolean z) {
        y54Var.getClass();
        str.getClass();
        this.api = (WeeklyWordLimitsEnrollApi) new jk5(y54Var, null, z, str, 2, null).m14250a(WeeklyWordLimitsEnrollApi.class);
        this.anyAdapter = C3243a.m14746b(new np4(13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter anyAdapter_delegate$lambda$0() {
        return qk5.f35633a.m18317b().m4969a(Object.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0017, code lost:
    
        if ((r4 instanceof kotlin.Result.Failure) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnrollResult decode(String raw) {
        Object m14747a;
        if (raw != null) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a = getAnyAdapter().fromJson(raw);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
        }
        m14747a = null;
        Map map = m14747a instanceof Map ? (Map) m14747a : null;
        if (map == null) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Weekly word limits enroll answered 2xx without a JSON object", (Throwable) null, 4, (Object) null);
            return EnrollResult.NetworkError.INSTANCE;
        }
        Object obj = map.get(AuthSignalTelemetry.C1705a.OUTCOME);
        return new EnrollResult.Success(obj instanceof String ? (String) obj : null, ServedWeeklyWordLimits.INSTANCE.fromResponse(map));
    }

    private final JsonAdapter<Object> getAnyAdapter() {
        return (JsonAdapter) this.anyAdapter.getF27288d();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[Catch: Exception -> 0x002c, IOException -> 0x002e, CancellationException -> 0x0086, TryCatch #2 {IOException -> 0x002e, CancellationException -> 0x0086, Exception -> 0x002c, blocks: (B:11:0x0028, B:12:0x004f, B:14:0x0057, B:16:0x005d, B:17:0x0061, B:20:0x0066, B:25:0x0040), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[Catch: Exception -> 0x002c, IOException -> 0x002e, CancellationException -> 0x0086, TRY_LEAVE, TryCatch #2 {IOException -> 0x002e, CancellationException -> 0x0086, Exception -> 0x002c, blocks: (B:11:0x0028, B:12:0x004f, B:14:0x0057, B:16:0x005d, B:17:0x0061, B:20:0x0066, B:25:0x0040), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object enroll(int i, nv0<? super EnrollResult> nv0Var) {
        RemoteWeeklyWordLimitsEnrollClient$enroll$1 remoteWeeklyWordLimitsEnrollClient$enroll$1;
        int i2;
        o55 o55Var;
        try {
            if (nv0Var instanceof RemoteWeeklyWordLimitsEnrollClient$enroll$1) {
                remoteWeeklyWordLimitsEnrollClient$enroll$1 = (RemoteWeeklyWordLimitsEnrollClient$enroll$1) nv0Var;
                int i3 = remoteWeeklyWordLimitsEnrollClient$enroll$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    remoteWeeklyWordLimitsEnrollClient$enroll$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = remoteWeeklyWordLimitsEnrollClient$enroll$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i2 = remoteWeeklyWordLimitsEnrollClient$enroll$1.label;
                    if (i2 != 0) {
                        AbstractC3244b.m14748b(obj);
                        WeeklyWordLimitsEnrollRequest weeklyWordLimitsEnrollRequest = new WeeklyWordLimitsEnrollRequest(WeeklyWordLimitsPlatform.Android, 1, i);
                        WeeklyWordLimitsEnrollApi weeklyWordLimitsEnrollApi = this.api;
                        remoteWeeklyWordLimitsEnrollClient$enroll$1.L$0 = null;
                        remoteWeeklyWordLimitsEnrollClient$enroll$1.I$0 = i;
                        remoteWeeklyWordLimitsEnrollClient$enroll$1.label = 1;
                        obj = weeklyWordLimitsEnrollApi.enroll(weeklyWordLimitsEnrollRequest, remoteWeeklyWordLimitsEnrollClient$enroll$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                    }
                    n55 n55Var = (n55) obj;
                    o55Var = n55Var.f31929a;
                    if (o55Var.f33011U) {
                        return new EnrollResult.HttpError(o55Var.f33015v);
                    }
                    s55 s55Var = (s55) n55Var.f31930b;
                    return decode(s55Var != null ? s55Var.m18906A() : null);
                }
            }
            if (i2 != 0) {
            }
            n55 n55Var2 = (n55) obj;
            o55Var = n55Var2.f31929a;
            if (o55Var.f33011U) {
            }
        } catch (IOException e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Weekly word limits enroll failed on the network", (Throwable) e);
            return EnrollResult.NetworkError.INSTANCE;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Weekly word limits enroll failed", (Throwable) e3);
            return EnrollResult.NetworkError.INSTANCE;
        }
        remoteWeeklyWordLimitsEnrollClient$enroll$1 = new RemoteWeeklyWordLimitsEnrollClient$enroll$1(this, nv0Var);
        Object obj2 = remoteWeeklyWordLimitsEnrollClient$enroll$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = remoteWeeklyWordLimitsEnrollClient$enroll$1.label;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RemoteWeeklyWordLimitsEnrollClient(AuthenticatorRepository authenticatorRepository) {
        this(r0, r3.getBaseUrl(), r3.getDEBUG());
        authenticatorRepository.getClass();
        y54 y54Var = new y54();
        y54Var.m21169a(authenticatorRepository.getAuthInterceptor());
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient_Factory.java =====
package com.wispr.payment.wordlimit;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class RemoteWeeklyWordLimitsEnrollClient_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private RemoteWeeklyWordLimitsEnrollClient_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static RemoteWeeklyWordLimitsEnrollClient_Factory create(xw4 xw4Var) {
        return new RemoteWeeklyWordLimitsEnrollClient_Factory(xw4Var);
    }

    public static RemoteWeeklyWordLimitsEnrollClient newInstance(AuthenticatorRepository authenticatorRepository) {
        return new RemoteWeeklyWordLimitsEnrollClient(authenticatorRepository);
    }

    @Override // p000.yw4
    public RemoteWeeklyWordLimitsEnrollClient get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/payment/wordlimit/ServedWeeklyWordLimits.java =====
package com.wispr.payment.wordlimit;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00052\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "", "Served", "Absent", "Unusable", "Companion", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Absent;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Served;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Unusable;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface ServedWeeklyWordLimits {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String PLATFORM_KEY = "android";
    public static final String RESPONSE_KEY = "weekly_word_limits";
    public static final int SUPPORTED_SCHEMA_VERSION = 1;

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Absent;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Absent implements ServedWeeklyWordLimits {
        public static final Absent INSTANCE = new Absent();

        private Absent() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Absent);
        }

        public int hashCode() {
            return 159701074;
        }

        public String toString() {
            return "Absent";
        }
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0001J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Companion;", "", "<init>", "()V", "SUPPORTED_SCHEMA_VERSION", "", "RESPONSE_KEY", "", "PLATFORM_KEY", "fromResponse", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", CustomerIOPushNotificationHandler.BODY_KEY, "fromObject", "value", "strictInt", "(Ljava/lang/Object;)Ljava/lang/Integer;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String PLATFORM_KEY = "android";
        public static final String RESPONSE_KEY = "weekly_word_limits";
        public static final int SUPPORTED_SCHEMA_VERSION = 1;

        private Companion() {
        }

        private final Integer strictInt(Object value) {
            Objects.checkIndex(0, 4);
            if (value == null) {
                return null;
            }
            if (value instanceof Integer) {
                return (Integer) value;
            }
            if (value instanceof Long) {
                long longValue = ((Number) value).longValue();
                if (-2147483648L > longValue || longValue > 2147483647L) {
                    value = null;
                }
                Long l = (Long) value;
                if (l != null) {
                    return Integer.valueOf((int) l.longValue());
                }
                return null;
            }
            if (!(value instanceof Double)) {
                return null;
            }
            double doubleValue = ((Number) value).doubleValue();
            if (doubleValue % 1.0d != 0.0d || -2.147483648E9d > doubleValue || doubleValue > 2.147483647E9d) {
                value = null;
            }
            Double d = (Double) value;
            if (d != null) {
                return Integer.valueOf((int) d.doubleValue());
            }
            return null;
        }

        public final ServedWeeklyWordLimits fromObject(Object value) {
            Integer strictInt;
            if (value == null) {
                return Absent.INSTANCE;
            }
            WeeklyWordLimitExperiment weeklyWordLimitExperiment = null;
            Map map = value instanceof Map ? (Map) value : null;
            if (map == null) {
                return Unusable.INSTANCE;
            }
            Integer strictInt2 = strictInt(map.get("schema_version"));
            if (strictInt2 == null || strictInt2.intValue() != 1) {
                return Unusable.INSTANCE;
            }
            Object obj = map.get("android");
            if (obj == null) {
                return Absent.INSTANCE;
            }
            Map map2 = obj instanceof Map ? (Map) obj : null;
            if (map2 != null && (strictInt = strictInt(map2.get("soft"))) != null) {
                int intValue = strictInt.intValue();
                Integer strictInt3 = strictInt(map2.get("hard"));
                if (strictInt3 == null) {
                    return Unusable.INSTANCE;
                }
                WeeklyWordLimits validated = WeeklyWordLimits.INSTANCE.validated(intValue, strictInt3.intValue());
                if (validated == null) {
                    return Unusable.INSTANCE;
                }
                Object obj2 = map2.get("source");
                String str = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = map2.get(ServedWeeklyWordLimitsEntry.SOURCE_EXPERIMENT);
                Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                if (map3 != null) {
                    Object obj4 = map3.get("flag_key");
                    String str2 = obj4 instanceof String ? (String) obj4 : null;
                    if (str2 == null || StringsKt.m15169N(str2)) {
                        str2 = null;
                    }
                    Object obj5 = map3.get("variant");
                    String str3 = obj5 instanceof String ? (String) obj5 : null;
                    if (str3 == null || StringsKt.m15169N(str3)) {
                        str3 = null;
                    }
                    if (str2 != null && str3 != null) {
                        weeklyWordLimitExperiment = new WeeklyWordLimitExperiment(str2, str3);
                    }
                }
                return new Served(new ServedWeeklyWordLimitsEntry(validated, str, weeklyWordLimitExperiment));
            }
            return Unusable.INSTANCE;
        }

        public final ServedWeeklyWordLimits fromResponse(Object body) {
            Map map = body instanceof Map ? (Map) body : null;
            return map == null ? Absent.INSTANCE : fromObject(map.get("weekly_word_limits"));
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Served;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "entry", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimitsEntry;", "<init>", "(Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimitsEntry;)V", "getEntry", "()Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimitsEntry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Served implements ServedWeeklyWordLimits {
        private final ServedWeeklyWordLimitsEntry entry;

        public Served(ServedWeeklyWordLimitsEntry servedWeeklyWordLimitsEntry) {
            servedWeeklyWordLimitsEntry.getClass();
            this.entry = servedWeeklyWordLimitsEntry;
        }

        public static /* synthetic */ Served copy$default(Served served, ServedWeeklyWordLimitsEntry servedWeeklyWordLimitsEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                servedWeeklyWordLimitsEntry = served.entry;
            }
            return served.copy(servedWeeklyWordLimitsEntry);
        }

        /* renamed from: component1, reason: from getter */
        public final ServedWeeklyWordLimitsEntry getEntry() {
            return this.entry;
        }

        public final Served copy(ServedWeeklyWordLimitsEntry entry) {
            entry.getClass();
            return new Served(entry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Served) && Intrinsics.m14858c(this.entry, ((Served) other).entry);
        }

        public final ServedWeeklyWordLimitsEntry getEntry() {
            return this.entry;
        }

        public int hashCode() {
            return this.entry.hashCode();
        }

        public String toString() {
            return "Served(entry=" + this.entry + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits$Unusable;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unusable implements ServedWeeklyWordLimits {
        public static final Unusable INSTANCE = new Unusable();

        private Unusable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unusable);
        }

        public int hashCode() {
            return 1480273834;
        }

        public String toString() {
            return "Unusable";
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/ServedWeeklyWordLimitsEntry.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimitsEntry;", "", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "source", "", ServedWeeklyWordLimitsEntry.SOURCE_EXPERIMENT, "Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "<init>", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Ljava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;)V", "getLimits", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "getSource", "()Ljava/lang/String;", "getExperiment", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "isExperiment", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ServedWeeklyWordLimitsEntry {
    public static final String SOURCE_EXPERIMENT = "experiment";
    private final WeeklyWordLimitExperiment experiment;
    private final WeeklyWordLimits limits;
    private final String source;

    public ServedWeeklyWordLimitsEntry(WeeklyWordLimits weeklyWordLimits, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment) {
        weeklyWordLimits.getClass();
        this.limits = weeklyWordLimits;
        this.source = str;
        this.experiment = weeklyWordLimitExperiment;
    }

    public static /* synthetic */ ServedWeeklyWordLimitsEntry copy$default(ServedWeeklyWordLimitsEntry servedWeeklyWordLimitsEntry, WeeklyWordLimits weeklyWordLimits, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, int i, Object obj) {
        if ((i & 1) != 0) {
            weeklyWordLimits = servedWeeklyWordLimitsEntry.limits;
        }
        if ((i & 2) != 0) {
            str = servedWeeklyWordLimitsEntry.source;
        }
        if ((i & 4) != 0) {
            weeklyWordLimitExperiment = servedWeeklyWordLimitsEntry.experiment;
        }
        return servedWeeklyWordLimitsEntry.copy(weeklyWordLimits, str, weeklyWordLimitExperiment);
    }

    /* renamed from: component1, reason: from getter */
    public final WeeklyWordLimits getLimits() {
        return this.limits;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component3, reason: from getter */
    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    public final ServedWeeklyWordLimitsEntry copy(WeeklyWordLimits limits, String source, WeeklyWordLimitExperiment experiment) {
        limits.getClass();
        return new ServedWeeklyWordLimitsEntry(limits, source, experiment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServedWeeklyWordLimitsEntry)) {
            return false;
        }
        ServedWeeklyWordLimitsEntry servedWeeklyWordLimitsEntry = (ServedWeeklyWordLimitsEntry) other;
        return Intrinsics.m14858c(this.limits, servedWeeklyWordLimitsEntry.limits) && Intrinsics.m14858c(this.source, servedWeeklyWordLimitsEntry.source) && Intrinsics.m14858c(this.experiment, servedWeeklyWordLimitsEntry.experiment);
    }

    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    public final WeeklyWordLimits getLimits() {
        return this.limits;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int hashCode = this.limits.hashCode() * 31;
        String str = this.source;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = this.experiment;
        return hashCode2 + (weeklyWordLimitExperiment != null ? weeklyWordLimitExperiment.hashCode() : 0);
    }

    public final boolean isExperiment() {
        return Intrinsics.m14858c(this.source, SOURCE_EXPERIMENT) && this.experiment != null;
    }

    public String toString() {
        return "ServedWeeklyWordLimitsEntry(limits=" + this.limits + ", source=" + this.source + ", experiment=" + this.experiment + ")";
    }
}

// ===== FILE: com/wispr/payment/wordlimit/ServedWeeklyWordLimitsRule.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimitsRule;", "", "<init>", "()V", "apply", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "record", "served", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "wordsUsedThisWeek", "", "requestStartedAtMillis", "", "nowMillis", "source", "", ServedWeeklyWordLimitsEntry.SOURCE_EXPERIMENT, "Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "appliesImmediately", "", "enforced", "isRaise", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ServedWeeklyWordLimitsRule {
    public static final ServedWeeklyWordLimitsRule INSTANCE = new ServedWeeklyWordLimitsRule();

    private ServedWeeklyWordLimitsRule() {
    }

    public static /* synthetic */ WeeklyWordLimitsRecord apply$default(ServedWeeklyWordLimitsRule servedWeeklyWordLimitsRule, WeeklyWordLimitsRecord weeklyWordLimitsRecord, WeeklyWordLimits weeklyWordLimits, int i, long j, long j2, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str = null;
        }
        if ((i2 & 64) != 0) {
            weeklyWordLimitExperiment = null;
        }
        return servedWeeklyWordLimitsRule.apply(weeklyWordLimitsRecord, weeklyWordLimits, i, j, j2, str, weeklyWordLimitExperiment);
    }

    public final boolean appliesImmediately(WeeklyWordLimits served, WeeklyWordLimits enforced, int wordsUsedThisWeek) {
        served.getClass();
        enforced.getClass();
        return isRaise(served, enforced) || wordsUsedThisWeek < served.getWarningThreshold();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WeeklyWordLimitsRecord apply(WeeklyWordLimitsRecord record, WeeklyWordLimits served, int wordsUsedThisWeek, long requestStartedAtMillis, long nowMillis, String source, WeeklyWordLimitExperiment experiment) {
        WeeklyWordLimits weeklyWordLimits;
        String str;
        String str2;
        String source2;
        WeeklyWordLimits weeklyWordLimits2;
        WeeklyWordLimitExperiment weeklyWordLimitExperiment;
        WeeklyWordLimitExperiment experiment2;
        served.getClass();
        if (record != null && requestStartedAtMillis < record.getObservedAtMillis() && record.getObservedAtMillis() <= nowMillis) {
            return null;
        }
        if (record == null || (weeklyWordLimits = record.baseline(requestStartedAtMillis)) == null) {
            weeklyWordLimits = WeeklyWordLimits.INSTANCE.getDEFAULT();
        }
        if (appliesImmediately(served, weeklyWordLimits, wordsUsedThisWeek)) {
            return new WeeklyWordLimitsRecord(served, null, null, requestStartedAtMillis, source, experiment, null, null, 192, null);
        }
        boolean z = false;
        if (record == null || !record.isPendingDue$Flow_App_shared(requestStartedAtMillis)) {
            str = null;
        } else {
            str = null;
            z = true;
        }
        Long valueOf = Long.valueOf(WordLimitPolicy.INSTANCE.nextLimitsEffectiveFromEpochMillis(requestStartedAtMillis));
        if (z) {
            source2 = record.getPendingSource();
        } else {
            if (record == null) {
                str2 = str;
                if (!z) {
                    experiment2 = record.getPendingExperiment();
                } else {
                    if (record == null) {
                        weeklyWordLimits2 = served;
                        weeklyWordLimitExperiment = str;
                        return new WeeklyWordLimitsRecord(weeklyWordLimits, weeklyWordLimits2, valueOf, requestStartedAtMillis, str2, weeklyWordLimitExperiment, source, experiment);
                    }
                    experiment2 = record.getExperiment();
                }
                weeklyWordLimitExperiment = experiment2;
                weeklyWordLimits2 = served;
                return new WeeklyWordLimitsRecord(weeklyWordLimits, weeklyWordLimits2, valueOf, requestStartedAtMillis, str2, weeklyWordLimitExperiment, source, experiment);
            }
            source2 = record.getSource();
        }
        str2 = source2;
        if (!z) {
        }
        weeklyWordLimitExperiment = experiment2;
        weeklyWordLimits2 = served;
        return new WeeklyWordLimitsRecord(weeklyWordLimits, weeklyWordLimits2, valueOf, requestStartedAtMillis, str2, weeklyWordLimitExperiment, source, experiment);
    }

    public final boolean isRaise(WeeklyWordLimits served, WeeklyWordLimits enforced) {
        served.getClass();
        enforced.getClass();
        return served.getSoft() >= enforced.getSoft() && served.getHard() >= enforced.getHard();
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitExperiment.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "", "flagKey", "", "variant", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFlagKey", "()Ljava/lang/String;", "getVariant", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WeeklyWordLimitExperiment {
    private final String flagKey;
    private final String variant;

    public WeeklyWordLimitExperiment(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.flagKey = str;
        this.variant = str2;
    }

    public static /* synthetic */ WeeklyWordLimitExperiment copy$default(WeeklyWordLimitExperiment weeklyWordLimitExperiment, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = weeklyWordLimitExperiment.flagKey;
        }
        if ((i & 2) != 0) {
            str2 = weeklyWordLimitExperiment.variant;
        }
        return weeklyWordLimitExperiment.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFlagKey() {
        return this.flagKey;
    }

    /* renamed from: component2, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    public final WeeklyWordLimitExperiment copy(String flagKey, String variant) {
        flagKey.getClass();
        variant.getClass();
        return new WeeklyWordLimitExperiment(flagKey, variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyWordLimitExperiment)) {
            return false;
        }
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = (WeeklyWordLimitExperiment) other;
        return Intrinsics.m14858c(this.flagKey, weeklyWordLimitExperiment.flagKey) && Intrinsics.m14858c(this.variant, weeklyWordLimitExperiment.variant);
    }

    public final String getFlagKey() {
        return this.flagKey;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        return this.variant.hashCode() + (this.flagKey.hashCode() * 31);
    }

    public String toString() {
        return db0.m9161k("WeeklyWordLimitExperiment(flagKey=", this.flagKey, ", variant=", this.variant, ")");
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimits.java =====
package com.wispr.payment.wordlimit;

import com.wispr.auth.workos.WorkOsSessionDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "", "soft", "", "hard", "<init>", "(II)V", "getSoft", "()I", "getHard", "warningThreshold", "getWarningThreshold", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WeeklyWordLimits {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WeeklyWordLimits DEFAULT = new WeeklyWordLimits(WorkOsSessionDelegate.f12623z, 1500);
    public static final int WARNING_MARGIN = 200;
    private final int hard;
    private final int soft;

    public WeeklyWordLimits(int i, int i2) {
        this.soft = i;
        this.hard = i2;
    }

    public static /* synthetic */ WeeklyWordLimits copy$default(WeeklyWordLimits weeklyWordLimits, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = weeklyWordLimits.soft;
        }
        if ((i3 & 2) != 0) {
            i2 = weeklyWordLimits.hard;
        }
        return weeklyWordLimits.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSoft() {
        return this.soft;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHard() {
        return this.hard;
    }

    public final WeeklyWordLimits copy(int soft, int hard) {
        return new WeeklyWordLimits(soft, hard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyWordLimits)) {
            return false;
        }
        WeeklyWordLimits weeklyWordLimits = (WeeklyWordLimits) other;
        return this.soft == weeklyWordLimits.soft && this.hard == weeklyWordLimits.hard;
    }

    public final int getHard() {
        return this.hard;
    }

    public final int getSoft() {
        return this.soft;
    }

    public final int getWarningThreshold() {
        return Math.max(0, this.soft - 200);
    }

    public int hashCode() {
        return Integer.hashCode(this.hard) + (Integer.hashCode(this.soft) * 31);
    }

    public String toString() {
        return sx2.m19183o("WeeklyWordLimits(soft=", this.soft, this.hard, ", hard=", ")");
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimits$Companion;", "", "<init>", "()V", "WARNING_MARGIN", "", "DEFAULT", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "getDEFAULT", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "validated", "soft", "hard", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WeeklyWordLimits getDEFAULT() {
            return WeeklyWordLimits.DEFAULT;
        }

        public final WeeklyWordLimits validated(int soft, int hard) {
            if (soft <= 0 || hard <= 0 || soft > hard) {
                return null;
            }
            return new WeeklyWordLimits(soft, hard);
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollApi.java =====
package com.wispr.payment.wordlimit;

import com.wispr.flow.openapi.models.WeeklyWordLimitsEnrollRequest;
import kotlin.Metadata;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;
import p000.s55;
import p000.xb2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollApi;", "", "Lcom/wispr/flow/openapi/models/WeeklyWordLimitsEnrollRequest;", "request", "Ln55;", "Ls55;", "enroll", "(Lcom/wispr/flow/openapi/models/WeeklyWordLimitsEnrollRequest;Lnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WeeklyWordLimitsEnrollApi {
    @xb2({"Content-Type: application/json"})
    @lc4("api/v1/weekly-word-limits/enroll")
    Object enroll(@s30 WeeklyWordLimitsEnrollRequest weeklyWordLimitsEnrollRequest, nv0<? super n55<s55>> nv0Var);
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient;", "", "", "attempt", "Lcom/wispr/payment/wordlimit/EnrollResult;", "enroll", "(ILnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WeeklyWordLimitsEnrollClient {
    Object enroll(int i, nv0<? super EnrollResult> nv0Var);
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {152}, m19203m = "attemptIfDue", m19204v = 2)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WeeklyWordLimitsEnrollmentCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1(WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, nv0<? super WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1> nv0Var) {
        super(nv0Var);
        this.this$0 = weeklyWordLimitsEnrollmentCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object attemptIfDue;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        attemptIfDue = this.this$0.attemptIfDue(this);
        return attemptIfDue;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$clock$1.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class WeeklyWordLimitsEnrollmentCoordinator$clock$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final WeeklyWordLimitsEnrollmentCoordinator$clock$1 INSTANCE = new WeeklyWordLimitsEnrollmentCoordinator$clock$1();

    public WeeklyWordLimitsEnrollmentCoordinator$clock$1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1.java =====
package com.wispr.payment.wordlimit;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {ColorExtractionConstants.COLOR_COMPONENT_MASK, 109}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WeeklyWordLimitsEnrollmentCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1(WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, nv0<? super WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = weeklyWordLimitsEnrollmentCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        if (r7.mo15604g(r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator;
        Throwable th;
        Mutex mutex2;
        Object attemptIfDue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutex = this.this$0.mutex;
                weeklyWordLimitsEnrollmentCoordinator = this.this$0;
                this.L$0 = mutex;
                this.L$1 = weeklyWordLimitsEnrollmentCoordinator;
                this.label = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo15605p(null);
                        throw th;
                    }
                }
                weeklyWordLimitsEnrollmentCoordinator = (WeeklyWordLimitsEnrollmentCoordinator) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                AbstractC3244b.m14748b(obj);
                mutex = mutex3;
            }
            weeklyWordLimitsEnrollmentCoordinator.markDue();
            this.L$0 = mutex;
            this.L$1 = null;
            this.label = 2;
            attemptIfDue = weeklyWordLimitsEnrollmentCoordinator.attemptIfDue(this);
            if (attemptIfDue != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$retry$1.java =====
package com.wispr.payment.wordlimit;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.auth.AuthenticatorRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$retry$1", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {ColorExtractionConstants.COLOR_COMPONENT_MASK, 121}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator$retry$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WeeklyWordLimitsEnrollmentCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator$retry$1(WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, nv0<? super WeeklyWordLimitsEnrollmentCoordinator$retry$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = weeklyWordLimitsEnrollmentCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WeeklyWordLimitsEnrollmentCoordinator$retry$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WeeklyWordLimitsEnrollmentCoordinator$retry$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
    
        if (r7.mo15604g(r6) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator;
        Throwable th;
        Mutex mutex2;
        AuthenticatorRepository authenticatorRepository;
        Object attemptIfDue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutex = this.this$0.mutex;
                weeklyWordLimitsEnrollmentCoordinator = this.this$0;
                this.L$0 = mutex;
                this.L$1 = weeklyWordLimitsEnrollmentCoordinator;
                this.label = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo15605p(null);
                        throw th;
                    }
                }
                weeklyWordLimitsEnrollmentCoordinator = (WeeklyWordLimitsEnrollmentCoordinator) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                AbstractC3244b.m14748b(obj);
                mutex = mutex3;
            }
            authenticatorRepository = weeklyWordLimitsEnrollmentCoordinator.authenticatorRepository;
            String m5142q0 = authenticatorRepository.m5142q0();
            if (m5142q0 != null) {
                weeklyWordLimitsEnrollmentCoordinator.sendPendingExposure(m5142q0);
            }
            this.L$0 = mutex;
            this.L$1 = null;
            this.label = 2;
            attemptIfDue = weeklyWordLimitsEnrollmentCoordinator.attemptIfDue(this);
            if (attemptIfDue != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$start$1.java =====
package com.wispr.payment.wordlimit;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.payment.MonetizationGate;
import com.wispr.shared.analytics.RemoteConfigKeys;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LINGALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WeeklyWordLimitsEnrollmentCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator$start$1(WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, nv0<? super WeeklyWordLimitsEnrollmentCoordinator$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = weeklyWordLimitsEnrollmentCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WeeklyWordLimitsEnrollmentCoordinator$start$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WeeklyWordLimitsEnrollmentCoordinator$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MonetizationGate monetizationGate;
        FeatureFlagStateHolder featureFlagStateHolder;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            monetizationGate = this.this$0.monetizationGate;
            StateFlow<Boolean> isEnabledFlow = monetizationGate.isEnabledFlow();
            featureFlagStateHolder = this.this$0.featureFlagStateHolder;
            C1941x48b169f2 c1941x48b169f2 = new C1941x48b169f2(FlowKt.m15468k(FlowKt.m15480w(isEnabledFlow, featureFlagStateHolder.flagFlow(RemoteConfigKeys.AndroidWordLimitDictationGate.getKey(), true), new C19421(null))));
            final WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1.3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit(((Boolean) obj2).booleanValue(), (nv0<? super Unit>) nv0Var);
                }

                public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
                    WeeklyWordLimitsEnrollmentCoordinator.this.retry();
                    return Unit.f27308a;
                }
            };
            this.label = 1;
            if (c1941x48b169f2.collect(flowCollector, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "monetization", "dictationGate"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$1", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$1$1 */
    public static final class C19421 extends SuspendLambda implements u52 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C19421(nv0<? super C19421> nv0Var) {
            super(3, nv0Var);
        }

        @Override // p000.u52
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (nv0<? super Boolean>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z && z2);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        public final Object invoke(boolean z, boolean z2, nv0<? super Boolean> nv0Var) {
            C19421 c19421 = new C19421(nv0Var);
            c19421.Z$0 = z;
            c19421.Z$1 = z2;
            return c19421.invokeSuspend(Unit.f27308a);
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator$start$2.java =====
package com.wispr.payment.wordlimit;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$2", m19201f = "WeeklyWordLimitsEnrollmentCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator$start$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WeeklyWordLimitsEnrollmentCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator$start$2(WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, nv0<? super WeeklyWordLimitsEnrollmentCoordinator$start$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = weeklyWordLimitsEnrollmentCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WeeklyWordLimitsEnrollmentCoordinator$start$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WeeklyWordLimitsEnrollmentCoordinator$start$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordLimitEngine wordLimitEngine;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            wordLimitEngine = this.this$0.wordLimitEngine;
            FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1 m15475r = FlowKt.m15475r(FlowKt.m15471n(wordLimitEngine.getWordsUsedStateFlow(), 1));
            final WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator$start$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit(((Number) obj2).intValue(), (nv0<? super Unit>) nv0Var);
                }

                public final Object emit(int i2, nv0<? super Unit> nv0Var) {
                    WeeklyWordLimitsEnrollmentCoordinator.this.retry();
                    return Unit.f27308a;
                }
            };
            this.label = 1;
            if (m15475r.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator.java =====
package com.wispr.payment.wordlimit;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.wordlimit.EnrollResult;
import com.wispr.payment.wordlimit.ServedWeeklyWordLimits;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C3916yp;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MBI\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BA\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010%\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00162\u0006\u0010)\u001a\u00020!2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00162\u0006\u0010)\u001a\u00020!2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b.\u0010-J\u0017\u0010/\u001a\u00020\u00162\u0006\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u0010\u0018J\u001f\u00103\u001a\u00020\u00162\u0006\u0010 \u001a\u0002022\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u0018J\r\u00106\u001a\u00020\u0016¢\u0006\u0004\b6\u0010\u0018J\r\u00107\u001a\u00020\u0016¢\u0006\u0004\b7\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R(\u0010A\u001a\b\u0012\u0004\u0012\u00020!0@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;", "", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient;", "enrollClient", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "wordLimitEngine", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/payment/MonetizationGate;", "monetizationGate", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "featureFlagStateHolder", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient;Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/MonetizationGate;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/analytics/AnalyticsInteractor;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient;", "(Lcom/wispr/payment/wordlimit/RemoteWeeklyWordLimitsEnrollClient;Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/MonetizationGate;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "retry", "()V", "markDue", "attemptIfDue", "(Lnv0;)Ljava/lang/Object;", "", "gatesOpen", "()Z", "Lcom/wispr/payment/wordlimit/EnrollResult$Success;", "result", "", "requestStartedAtMillis", "", "userId", "onSuccess", "(Lcom/wispr/payment/wordlimit/EnrollResult$Success;JLjava/lang/String;)V", "sendPendingExposure", "(Ljava/lang/String;)V", "attemptedAtMillis", "", "attempt", "recordRetryableFailure", "(JI)V", "recordUnauthorized", "stampFirstAttempt", "(J)V", "latch", "Lcom/wispr/payment/wordlimit/EnrollResult;", "captureResult", "(Lcom/wispr/payment/wordlimit/EnrollResult;I)V", "start", "onOnboardingCompleted", "onAppForegrounded", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollClient;", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/payment/MonetizationGate;", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function0;", "clock", "Lkotlin/jvm/functions/Function0;", "getClock$Flow_App_shared", "()Lkotlin/jvm/functions/Function0;", "setClock$Flow_App_shared", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator {
    private static final int HTTP_OK = 200;
    private static final int HTTP_SERVER_ERROR = 500;
    private static final int HTTP_UNAUTHORIZED = 401;
    public static final long RETRY_MIN_INTERVAL_MS = 3600000;
    public static final long RETRY_WINDOW_MS = 172800000;
    private final AnalyticsInteractor analyticsInteractor;
    private final AuthenticatorRepository authenticatorRepository;
    private Function0<Long> clock;
    private final WeeklyWordLimitsEnrollClient enrollClient;
    private final FeatureFlagStateHolder featureFlagStateHolder;
    private final MonetizationGate monetizationGate;
    private final Mutex mutex;
    private final CoroutineScope scope;
    private final SharedPrefsManager sharedPrefsManager;
    private final AtomicBoolean started;
    private final WordLimitEngine wordLimitEngine;
    private static final Set<Integer> RETRYABLE_CLIENT_ERRORS = C3916yp.m21332P(new Integer[]{Integer.valueOf(RCHTTPStatusCodes.FORBIDDEN), 408, 429});

    public WeeklyWordLimitsEnrollmentCoordinator(WeeklyWordLimitsEnrollClient weeklyWordLimitsEnrollClient, WordLimitEngine wordLimitEngine, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, MonetizationGate monetizationGate, FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor, CoroutineScope coroutineScope) {
        weeklyWordLimitsEnrollClient.getClass();
        wordLimitEngine.getClass();
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        monetizationGate.getClass();
        featureFlagStateHolder.getClass();
        analyticsInteractor.getClass();
        coroutineScope.getClass();
        this.enrollClient = weeklyWordLimitsEnrollClient;
        this.wordLimitEngine = wordLimitEngine;
        this.sharedPrefsManager = sharedPrefsManager;
        this.authenticatorRepository = authenticatorRepository;
        this.monetizationGate = monetizationGate;
        this.featureFlagStateHolder = featureFlagStateHolder;
        this.analyticsInteractor = analyticsInteractor;
        this.scope = coroutineScope;
        this.clock = WeeklyWordLimitsEnrollmentCoordinator$clock$1.INSTANCE;
        this.mutex = new MutexImpl();
        this.started = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object attemptIfDue(nv0<? super Unit> nv0Var) {
        WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1 weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1;
        int i;
        Object obj;
        String str;
        int i2;
        long j;
        if (nv0Var instanceof WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1) {
            weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1 = (WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1) nv0Var;
            int i3 = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.label = i3 - Integer.MIN_VALUE;
                Object obj2 = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj2);
                    String m5142q0 = this.authenticatorRepository.m5142q0();
                    if (m5142q0 == null || m5142q0.length() == 0 || !this.sharedPrefsManager.isUserBound()) {
                        return Unit.f27308a;
                    }
                    if (this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_LATCHED, false)) {
                        return Unit.f27308a;
                    }
                    long j2 = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_DUE_AT, 0L);
                    if (j2 == 0) {
                        return Unit.f27308a;
                    }
                    long longValue = ((Number) this.clock.invoke()).longValue();
                    obj = null;
                    long j3 = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT, 0L);
                    if (longValue - j2 >= RETRY_WINDOW_MS) {
                        if (j3 > 0) {
                            latch();
                        }
                        return Unit.f27308a;
                    }
                    if (!gatesOpen()) {
                        return Unit.f27308a;
                    }
                    if (j3 > 0) {
                        long j4 = longValue - this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT, 0L);
                        if (0 <= j4 && j4 < 3600000) {
                            return Unit.f27308a;
                        }
                    }
                    int i4 = this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_ATTEMPTS, 0) + 1;
                    WeeklyWordLimitsEnrollClient weeklyWordLimitsEnrollClient = this.enrollClient;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.L$0 = m5142q0;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.J$0 = j2;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.J$1 = longValue;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.J$2 = j3;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.I$0 = i4;
                    weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.label = 1;
                    Object enroll = weeklyWordLimitsEnrollClient.enroll(i4, weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1);
                    if (enroll == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str = m5142q0;
                    obj2 = enroll;
                    i2 = i4;
                    j = longValue;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.I$0;
                    j = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.J$1;
                    str = (String) weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.L$0;
                    AbstractC3244b.m14748b(obj2);
                    obj = null;
                }
                EnrollResult enrollResult = (EnrollResult) obj2;
                if (Intrinsics.m14858c(this.authenticatorRepository.m5142q0(), str) || !this.sharedPrefsManager.isUserBound()) {
                    return Unit.f27308a;
                }
                captureResult(enrollResult, i2);
                if (enrollResult instanceof EnrollResult.Success) {
                    onSuccess((EnrollResult.Success) enrollResult, j, str);
                } else if (enrollResult instanceof EnrollResult.HttpError) {
                    EnrollResult.HttpError httpError = (EnrollResult.HttpError) enrollResult;
                    if (httpError.getCode() == 401) {
                        recordUnauthorized(j, i2);
                    } else if (RETRYABLE_CLIENT_ERRORS.contains(new Integer(httpError.getCode())) || httpError.getCode() >= 500) {
                        recordRetryableFailure(j, i2);
                    } else {
                        latch();
                    }
                } else {
                    if (!Intrinsics.m14858c(enrollResult, EnrollResult.NetworkError.INSTANCE)) {
                        ra0.m18540d();
                        return obj;
                    }
                    recordRetryableFailure(j, i2);
                }
                return Unit.f27308a;
            }
        }
        weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1 = new WeeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1(this, nv0Var);
        Object obj22 = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = weeklyWordLimitsEnrollmentCoordinator$attemptIfDue$1.label;
        if (i != 0) {
        }
        EnrollResult enrollResult2 = (EnrollResult) obj22;
        if (Intrinsics.m14858c(this.authenticatorRepository.m5142q0(), str)) {
        }
        return Unit.f27308a;
    }

    private final void captureResult(EnrollResult result, int attempt) {
        WeeklyWordLimitExperiment experiment;
        String source;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("attempt", Integer.valueOf(attempt));
        if (result instanceof EnrollResult.Success) {
            mapBuilder.put("http_status", 200);
            EnrollResult.Success success = (EnrollResult.Success) result;
            String outcome = success.getOutcome();
            if (outcome != null) {
                mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            }
            ServedWeeklyWordLimits weeklyWordLimits = success.getWeeklyWordLimits();
            ServedWeeklyWordLimits.Served served = weeklyWordLimits instanceof ServedWeeklyWordLimits.Served ? (ServedWeeklyWordLimits.Served) weeklyWordLimits : null;
            ServedWeeklyWordLimitsEntry entry = served != null ? served.getEntry() : null;
            if (entry != null && (source = entry.getSource()) != null) {
                mapBuilder.put("word_limit_source", source);
            }
            if (entry != null && (experiment = entry.getExperiment()) != null) {
                mapBuilder.put("word_limit_variant", experiment.getVariant());
            }
        } else if (result instanceof EnrollResult.HttpError) {
            mapBuilder.put("http_status", Integer.valueOf(((EnrollResult.HttpError) result).getCode()));
        } else {
            if (!Intrinsics.m14858c(result, EnrollResult.NetworkError.INSTANCE)) {
                ra0.m18540d();
                return;
            }
            mapBuilder.put("http_status", 0);
        }
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.MonetizationEvent.WeeklyWordLimitsEnrollResult(mapBuilder.m14824b()), null, null, null, null, 30, null);
    }

    private final boolean gatesOpen() {
        return this.monetizationGate.isEnabled() && ((Boolean) this.featureFlagStateHolder.flagFlow(RemoteConfigKeys.AndroidWordLimitDictationGate.getKey(), true).getValue()).booleanValue();
    }

    private final void latch() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_ENROLL_LATCHED, true, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markDue() {
        String m5142q0 = this.authenticatorRepository.m5142q0();
        if (m5142q0 == null || m5142q0.length() == 0 || !this.sharedPrefsManager.isUserBound() || this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_DUE_AT, 0L) != 0) {
            return;
        }
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_ENROLL_DUE_AT, ((Number) this.clock.invoke()).longValue(), false, 4, null);
    }

    private final void onSuccess(EnrollResult.Success result, long requestStartedAtMillis, String userId) {
        ServedWeeklyWordLimitsEntry entry;
        WeeklyWordLimitExperiment experiment;
        if (!this.wordLimitEngine.applyServedLimits(result.getWeeklyWordLimits(), requestStartedAtMillis, userId)) {
            WordLimitEngine.requestSync$default(this.wordLimitEngine, false, 1, null);
        }
        latch();
        ServedWeeklyWordLimits weeklyWordLimits = result.getWeeklyWordLimits();
        ServedWeeklyWordLimits.Served served = weeklyWordLimits instanceof ServedWeeklyWordLimits.Served ? (ServedWeeklyWordLimits.Served) weeklyWordLimits : null;
        if (served == null || (entry = served.getEntry()) == null || (experiment = entry.getExperiment()) == null) {
            return;
        }
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = entry.isExperiment() ? experiment : null;
        if (weeklyWordLimitExperiment == null) {
            return;
        }
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG, weeklyWordLimitExperiment.getFlagKey(), false, 4, null);
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT, weeklyWordLimitExperiment.getVariant(), false, 4, null);
        sendPendingExposure(userId);
    }

    private final void recordRetryableFailure(long attemptedAtMillis, int attempt) {
        stampFirstAttempt(attemptedAtMillis);
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT, attemptedAtMillis, false, 4, null);
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_ATTEMPTS, attempt);
    }

    private final void recordUnauthorized(long attemptedAtMillis, int attempt) {
        stampFirstAttempt(attemptedAtMillis);
        if (attempt > 1) {
            SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_ENROLL_LAST_ATTEMPT_AT, attemptedAtMillis, false, 4, null);
        }
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_ATTEMPTS, attempt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retry() {
        BuildersKt.m15240d(this.scope, null, null, new WeeklyWordLimitsEnrollmentCoordinator$retry$1(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPendingExposure(String userId) {
        String string$default;
        String string$default2;
        if (this.sharedPrefsManager.isUserBound() && (string$default = SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG, null, 2, null)) != null && (string$default2 = SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT, null, 2, null)) != null && Intrinsics.m14858c(this.analyticsInteractor.distinctId(), userId)) {
            this.analyticsInteractor.captureFeatureFlagExposure(string$default, string$default2);
            SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_FLAG, null, false, 4, null);
            SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPOSURE_VARIANT, null, false, 4, null);
        }
    }

    private final void stampFirstAttempt(long attemptedAtMillis) {
        if (this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT, 0L) == 0) {
            SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_ENROLL_FIRST_ATTEMPT_AT, attemptedAtMillis, false, 4, null);
        }
    }

    public final Function0<Long> getClock$Flow_App_shared() {
        return this.clock;
    }

    public final void onAppForegrounded() {
        retry();
    }

    public final void onOnboardingCompleted() {
        BuildersKt.m15240d(this.scope, null, null, new WeeklyWordLimitsEnrollmentCoordinator$onOnboardingCompleted$1(this, null), 3);
    }

    public final void setClock$Flow_App_shared(Function0<Long> function0) {
        function0.getClass();
        this.clock = function0;
    }

    public final void start() {
        if (this.started.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.scope, null, null, new WeeklyWordLimitsEnrollmentCoordinator$start$1(this, null), 3);
            BuildersKt.m15240d(this.scope, null, null, new WeeklyWordLimitsEnrollmentCoordinator$start$2(this, null), 3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeeklyWordLimitsEnrollmentCoordinator(RemoteWeeklyWordLimitsEnrollClient remoteWeeklyWordLimitsEnrollClient, WordLimitEngine wordLimitEngine, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, MonetizationGate monetizationGate, FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor) {
        this(remoteWeeklyWordLimitsEnrollClient, wordLimitEngine, sharedPrefsManager, authenticatorRepository, monetizationGate, featureFlagStateHolder, analyticsInteractor, CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()).plus(new C1940xbef5b89(CoroutineExceptionHandler.Key.f28577d))));
        remoteWeeklyWordLimitsEnrollClient.getClass();
        wordLimitEngine.getClass();
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        monetizationGate.getClass();
        featureFlagStateHolder.getClass();
        analyticsInteractor.getClass();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinatorKt.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"TAG", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinatorKt {
    private static final String TAG = "WeeklyWordLimitsEnrollment";
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator_Factory.java =====
package com.wispr.payment.wordlimit;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.MonetizationGate;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WeeklyWordLimitsEnrollmentCoordinator_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 enrollClientProvider;
    private final xw4 featureFlagStateHolderProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 wordLimitEngineProvider;

    private WeeklyWordLimitsEnrollmentCoordinator_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        this.enrollClientProvider = xw4Var;
        this.wordLimitEngineProvider = xw4Var2;
        this.sharedPrefsManagerProvider = xw4Var3;
        this.authenticatorRepositoryProvider = xw4Var4;
        this.monetizationGateProvider = xw4Var5;
        this.featureFlagStateHolderProvider = xw4Var6;
        this.analyticsInteractorProvider = xw4Var7;
    }

    public static WeeklyWordLimitsEnrollmentCoordinator_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        return new WeeklyWordLimitsEnrollmentCoordinator_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7);
    }

    public static WeeklyWordLimitsEnrollmentCoordinator newInstance(RemoteWeeklyWordLimitsEnrollClient remoteWeeklyWordLimitsEnrollClient, WordLimitEngine wordLimitEngine, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, MonetizationGate monetizationGate, FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor) {
        return new WeeklyWordLimitsEnrollmentCoordinator(remoteWeeklyWordLimitsEnrollClient, wordLimitEngine, sharedPrefsManager, authenticatorRepository, monetizationGate, featureFlagStateHolder, analyticsInteractor);
    }

    @Override // p000.yw4
    public WeeklyWordLimitsEnrollmentCoordinator get() {
        return newInstance((RemoteWeeklyWordLimitsEnrollClient) this.enrollClientProvider.get(), (WordLimitEngine) this.wordLimitEngineProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (MonetizationGate) this.monetizationGateProvider.get(), (FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsRecord.java =====
package com.wispr.payment.wordlimit;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0006J\u0015\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\"J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jj\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u00062"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "", "applied", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", AudioAfterCommit.SPLIT_PENDING, "pendingEffectiveFromMillis", "", "observedAtMillis", "source", "", ServedWeeklyWordLimitsEntry.SOURCE_EXPERIMENT, "Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "pendingSource", "pendingExperiment", "<init>", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Ljava/lang/Long;JLjava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;Ljava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;)V", "getApplied", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "getPending", "getPendingEffectiveFromMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getObservedAtMillis", "()J", "getSource", "()Ljava/lang/String;", "getExperiment", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "getPendingSource", "getPendingExperiment", "baseline", "atMillis", "isPendingDue", "", "isPendingDue$Flow_App_shared", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Ljava/lang/Long;JLjava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;Ljava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;)Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "equals", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WeeklyWordLimitsRecord {
    private final WeeklyWordLimits applied;
    private final WeeklyWordLimitExperiment experiment;
    private final long observedAtMillis;
    private final WeeklyWordLimits pending;
    private final Long pendingEffectiveFromMillis;
    private final WeeklyWordLimitExperiment pendingExperiment;
    private final String pendingSource;
    private final String source;

    public /* synthetic */ WeeklyWordLimitsRecord(WeeklyWordLimits weeklyWordLimits, WeeklyWordLimits weeklyWordLimits2, Long l, long j, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, String str2, WeeklyWordLimitExperiment weeklyWordLimitExperiment2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(weeklyWordLimits, weeklyWordLimits2, l, j, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : weeklyWordLimitExperiment, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : weeklyWordLimitExperiment2);
    }

    public static /* synthetic */ WeeklyWordLimitsRecord copy$default(WeeklyWordLimitsRecord weeklyWordLimitsRecord, WeeklyWordLimits weeklyWordLimits, WeeklyWordLimits weeklyWordLimits2, Long l, long j, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, String str2, WeeklyWordLimitExperiment weeklyWordLimitExperiment2, int i, Object obj) {
        if ((i & 1) != 0) {
            weeklyWordLimits = weeklyWordLimitsRecord.applied;
        }
        if ((i & 2) != 0) {
            weeklyWordLimits2 = weeklyWordLimitsRecord.pending;
        }
        if ((i & 4) != 0) {
            l = weeklyWordLimitsRecord.pendingEffectiveFromMillis;
        }
        if ((i & 8) != 0) {
            j = weeklyWordLimitsRecord.observedAtMillis;
        }
        if ((i & 16) != 0) {
            str = weeklyWordLimitsRecord.source;
        }
        if ((i & 32) != 0) {
            weeklyWordLimitExperiment = weeklyWordLimitsRecord.experiment;
        }
        if ((i & 64) != 0) {
            str2 = weeklyWordLimitsRecord.pendingSource;
        }
        if ((i & 128) != 0) {
            weeklyWordLimitExperiment2 = weeklyWordLimitsRecord.pendingExperiment;
        }
        long j2 = j;
        Long l2 = l;
        return weeklyWordLimitsRecord.copy(weeklyWordLimits, weeklyWordLimits2, l2, j2, str, weeklyWordLimitExperiment, str2, weeklyWordLimitExperiment2);
    }

    public final WeeklyWordLimits baseline(long atMillis) {
        WeeklyWordLimits weeklyWordLimits;
        return (!isPendingDue$Flow_App_shared(atMillis) || (weeklyWordLimits = this.pending) == null) ? this.applied : weeklyWordLimits;
    }

    /* renamed from: component1, reason: from getter */
    public final WeeklyWordLimits getApplied() {
        return this.applied;
    }

    /* renamed from: component2, reason: from getter */
    public final WeeklyWordLimits getPending() {
        return this.pending;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getPendingEffectiveFromMillis() {
        return this.pendingEffectiveFromMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final long getObservedAtMillis() {
        return this.observedAtMillis;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component6, reason: from getter */
    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPendingSource() {
        return this.pendingSource;
    }

    /* renamed from: component8, reason: from getter */
    public final WeeklyWordLimitExperiment getPendingExperiment() {
        return this.pendingExperiment;
    }

    public final WeeklyWordLimitsRecord copy(WeeklyWordLimits applied, WeeklyWordLimits pending, Long pendingEffectiveFromMillis, long observedAtMillis, String source, WeeklyWordLimitExperiment experiment, String pendingSource, WeeklyWordLimitExperiment pendingExperiment) {
        applied.getClass();
        return new WeeklyWordLimitsRecord(applied, pending, pendingEffectiveFromMillis, observedAtMillis, source, experiment, pendingSource, pendingExperiment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyWordLimitsRecord)) {
            return false;
        }
        WeeklyWordLimitsRecord weeklyWordLimitsRecord = (WeeklyWordLimitsRecord) other;
        return Intrinsics.m14858c(this.applied, weeklyWordLimitsRecord.applied) && Intrinsics.m14858c(this.pending, weeklyWordLimitsRecord.pending) && Intrinsics.m14858c(this.pendingEffectiveFromMillis, weeklyWordLimitsRecord.pendingEffectiveFromMillis) && this.observedAtMillis == weeklyWordLimitsRecord.observedAtMillis && Intrinsics.m14858c(this.source, weeklyWordLimitsRecord.source) && Intrinsics.m14858c(this.experiment, weeklyWordLimitsRecord.experiment) && Intrinsics.m14858c(this.pendingSource, weeklyWordLimitsRecord.pendingSource) && Intrinsics.m14858c(this.pendingExperiment, weeklyWordLimitsRecord.pendingExperiment);
    }

    public final WeeklyWordLimits getApplied() {
        return this.applied;
    }

    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    public final long getObservedAtMillis() {
        return this.observedAtMillis;
    }

    public final WeeklyWordLimits getPending() {
        return this.pending;
    }

    public final Long getPendingEffectiveFromMillis() {
        return this.pendingEffectiveFromMillis;
    }

    public final WeeklyWordLimitExperiment getPendingExperiment() {
        return this.pendingExperiment;
    }

    public final String getPendingSource() {
        return this.pendingSource;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int hashCode = this.applied.hashCode() * 31;
        WeeklyWordLimits weeklyWordLimits = this.pending;
        int hashCode2 = (hashCode + (weeklyWordLimits == null ? 0 : weeklyWordLimits.hashCode())) * 31;
        Long l = this.pendingEffectiveFromMillis;
        int m19170b = sx2.m19170b((hashCode2 + (l == null ? 0 : l.hashCode())) * 31, 31, this.observedAtMillis);
        String str = this.source;
        int hashCode3 = (m19170b + (str == null ? 0 : str.hashCode())) * 31;
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = this.experiment;
        int hashCode4 = (hashCode3 + (weeklyWordLimitExperiment == null ? 0 : weeklyWordLimitExperiment.hashCode())) * 31;
        String str2 = this.pendingSource;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        WeeklyWordLimitExperiment weeklyWordLimitExperiment2 = this.pendingExperiment;
        return hashCode5 + (weeklyWordLimitExperiment2 != null ? weeklyWordLimitExperiment2.hashCode() : 0);
    }

    public final boolean isPendingDue$Flow_App_shared(long atMillis) {
        Long l = this.pendingEffectiveFromMillis;
        return (this.pending == null || l == null || atMillis < l.longValue()) ? false : true;
    }

    public String toString() {
        return "WeeklyWordLimitsRecord(applied=" + this.applied + ", pending=" + this.pending + ", pendingEffectiveFromMillis=" + this.pendingEffectiveFromMillis + ", observedAtMillis=" + this.observedAtMillis + ", source=" + this.source + ", experiment=" + this.experiment + ", pendingSource=" + this.pendingSource + ", pendingExperiment=" + this.pendingExperiment + ")";
    }

    public WeeklyWordLimitsRecord(WeeklyWordLimits weeklyWordLimits, WeeklyWordLimits weeklyWordLimits2, Long l, long j, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, String str2, WeeklyWordLimitExperiment weeklyWordLimitExperiment2) {
        weeklyWordLimits.getClass();
        this.applied = weeklyWordLimits;
        this.pending = weeklyWordLimits2;
        this.pendingEffectiveFromMillis = l;
        this.observedAtMillis = j;
        this.source = str;
        this.experiment = weeklyWordLimitExperiment;
        this.pendingSource = str2;
        this.pendingExperiment = weeklyWordLimitExperiment2;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot.java =====
package com.wispr.payment.wordlimit;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JR\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", AudioAfterCommit.SPLIT_PENDING, "pendingEffectiveFromMillis", "", "source", "", ServedWeeklyWordLimitsEntry.SOURCE_EXPERIMENT, "Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "observed", "", "<init>", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Ljava/lang/Long;Ljava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;Z)V", "getLimits", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "getPending", "getPendingEffectiveFromMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSource", "()Ljava/lang/String;", "getExperiment", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "getObserved", "()Z", "analyticsProperties", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;Ljava/lang/Long;Ljava/lang/String;Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;Z)Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WeeklyWordLimitsSnapshot {
    public static final String SOURCE_FALLBACK = "fallback";
    public static final String SOURCE_UNOBSERVED = "unobserved";
    private final WeeklyWordLimitExperiment experiment;
    private final WeeklyWordLimits limits;
    private final boolean observed;
    private final WeeklyWordLimits pending;
    private final Long pendingEffectiveFromMillis;
    private final String source;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WeeklyWordLimitsSnapshot UNOBSERVED = new WeeklyWordLimitsSnapshot(WeeklyWordLimits.INSTANCE.getDEFAULT(), null, null, null, null, false);

    public WeeklyWordLimitsSnapshot(WeeklyWordLimits weeklyWordLimits, WeeklyWordLimits weeklyWordLimits2, Long l, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, boolean z) {
        weeklyWordLimits.getClass();
        this.limits = weeklyWordLimits;
        this.pending = weeklyWordLimits2;
        this.pendingEffectiveFromMillis = l;
        this.source = str;
        this.experiment = weeklyWordLimitExperiment;
        this.observed = z;
    }

    public static /* synthetic */ WeeklyWordLimitsSnapshot copy$default(WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot, WeeklyWordLimits weeklyWordLimits, WeeklyWordLimits weeklyWordLimits2, Long l, String str, WeeklyWordLimitExperiment weeklyWordLimitExperiment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            weeklyWordLimits = weeklyWordLimitsSnapshot.limits;
        }
        if ((i & 2) != 0) {
            weeklyWordLimits2 = weeklyWordLimitsSnapshot.pending;
        }
        if ((i & 4) != 0) {
            l = weeklyWordLimitsSnapshot.pendingEffectiveFromMillis;
        }
        if ((i & 8) != 0) {
            str = weeklyWordLimitsSnapshot.source;
        }
        if ((i & 16) != 0) {
            weeklyWordLimitExperiment = weeklyWordLimitsSnapshot.experiment;
        }
        if ((i & 32) != 0) {
            z = weeklyWordLimitsSnapshot.observed;
        }
        WeeklyWordLimitExperiment weeklyWordLimitExperiment2 = weeklyWordLimitExperiment;
        boolean z2 = z;
        return weeklyWordLimitsSnapshot.copy(weeklyWordLimits, weeklyWordLimits2, l, str, weeklyWordLimitExperiment2, z2);
    }

    public final Map<String, Object> analyticsProperties() {
        String str;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("weekly_soft_limit", Integer.valueOf(this.limits.getSoft()));
        mapBuilder.put("weekly_hard_limit", Integer.valueOf(this.limits.getHard()));
        if (this.observed) {
            str = this.source;
            if (str == null) {
                str = SOURCE_FALLBACK;
            }
        } else {
            str = SOURCE_UNOBSERVED;
        }
        mapBuilder.put("word_limit_source", str);
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = this.experiment;
        if (weeklyWordLimitExperiment != null) {
            mapBuilder.put("word_limit_variant", weeklyWordLimitExperiment.getVariant());
        }
        return mapBuilder.m14824b();
    }

    /* renamed from: component1, reason: from getter */
    public final WeeklyWordLimits getLimits() {
        return this.limits;
    }

    /* renamed from: component2, reason: from getter */
    public final WeeklyWordLimits getPending() {
        return this.pending;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getPendingEffectiveFromMillis() {
        return this.pendingEffectiveFromMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component5, reason: from getter */
    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getObserved() {
        return this.observed;
    }

    public final WeeklyWordLimitsSnapshot copy(WeeklyWordLimits limits, WeeklyWordLimits pending, Long pendingEffectiveFromMillis, String source, WeeklyWordLimitExperiment experiment, boolean observed) {
        limits.getClass();
        return new WeeklyWordLimitsSnapshot(limits, pending, pendingEffectiveFromMillis, source, experiment, observed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyWordLimitsSnapshot)) {
            return false;
        }
        WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot = (WeeklyWordLimitsSnapshot) other;
        return Intrinsics.m14858c(this.limits, weeklyWordLimitsSnapshot.limits) && Intrinsics.m14858c(this.pending, weeklyWordLimitsSnapshot.pending) && Intrinsics.m14858c(this.pendingEffectiveFromMillis, weeklyWordLimitsSnapshot.pendingEffectiveFromMillis) && Intrinsics.m14858c(this.source, weeklyWordLimitsSnapshot.source) && Intrinsics.m14858c(this.experiment, weeklyWordLimitsSnapshot.experiment) && this.observed == weeklyWordLimitsSnapshot.observed;
    }

    public final WeeklyWordLimitExperiment getExperiment() {
        return this.experiment;
    }

    public final WeeklyWordLimits getLimits() {
        return this.limits;
    }

    public final boolean getObserved() {
        return this.observed;
    }

    public final WeeklyWordLimits getPending() {
        return this.pending;
    }

    public final Long getPendingEffectiveFromMillis() {
        return this.pendingEffectiveFromMillis;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int hashCode = this.limits.hashCode() * 31;
        WeeklyWordLimits weeklyWordLimits = this.pending;
        int hashCode2 = (hashCode + (weeklyWordLimits == null ? 0 : weeklyWordLimits.hashCode())) * 31;
        Long l = this.pendingEffectiveFromMillis;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.source;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        WeeklyWordLimitExperiment weeklyWordLimitExperiment = this.experiment;
        return Boolean.hashCode(this.observed) + ((hashCode4 + (weeklyWordLimitExperiment != null ? weeklyWordLimitExperiment.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "WeeklyWordLimitsSnapshot(limits=" + this.limits + ", pending=" + this.pending + ", pendingEffectiveFromMillis=" + this.pendingEffectiveFromMillis + ", source=" + this.source + ", experiment=" + this.experiment + ", observed=" + this.observed + ")";
    }

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot$Companion;", "", "<init>", "()V", "SOURCE_UNOBSERVED", "", "SOURCE_FALLBACK", "UNOBSERVED", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "getUNOBSERVED", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "of", "record", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WeeklyWordLimitsSnapshot getUNOBSERVED() {
            return WeeklyWordLimitsSnapshot.UNOBSERVED;
        }

        /* renamed from: of */
        public final WeeklyWordLimitsSnapshot m6761of(WeeklyWordLimitsRecord record) {
            return record != null ? new WeeklyWordLimitsSnapshot(record.getApplied(), record.getPending(), record.getPendingEffectiveFromMillis(), record.getSource(), record.getExperiment(), true) : getUNOBSERVED();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WeeklyWordsOverrideSource.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;", "", "override", "Lkotlinx/coroutines/flow/StateFlow;", "", "getOverride", "()Lkotlinx/coroutines/flow/StateFlow;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WeeklyWordsOverrideSource {
    StateFlow<Integer> getOverride();
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$clock$1.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class WordLimitEngine$clock$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final WordLimitEngine$clock$1 INSTANCE = new WordLimitEngine$clock$1();

    public WordLimitEngine$clock$1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$currentDictationGate$1.java =====
package com.wispr.payment.wordlimit;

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
@sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$currentDictationGate$1", m19201f = "WordLimitEngine.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitEngine$currentDictationGate$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine$currentDictationGate$1(WordLimitEngine wordLimitEngine, nv0<? super WordLimitEngine$currentDictationGate$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitEngine$currentDictationGate$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitEngine$currentDictationGate$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.this$0.handleWeeklyBoundaryIfDue(true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$resolvePlan$1.java =====
package com.wispr.payment.wordlimit;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine", m19201f = "WordLimitEngine.kt", m19202l = {397, RCHTTPStatusCodes.FORBIDDEN}, m19203m = "resolvePlan", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitEngine$resolvePlan$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordLimitEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine$resolvePlan$1(WordLimitEngine wordLimitEngine, nv0<? super WordLimitEngine$resolvePlan$1> nv0Var) {
        super(nv0Var);
        this.this$0 = wordLimitEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object resolvePlan;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        resolvePlan = this.this$0.resolvePlan(false, 0L, this);
        return resolvePlan;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$resolvePlan$isBasic$planState$1.java =====
package com.wispr.payment.wordlimit;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.payment.repository.PlanState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/repository/PlanState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$resolvePlan$isBasic$planState$1", m19201f = "WordLimitEngine.kt", m19202l = {RCHTTPStatusCodes.NOT_FOUND}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitEngine$resolvePlan$isBasic$planState$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PlanState>, Object> {
    int label;
    final /* synthetic */ WordLimitEngine this$0;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "Lcom/wispr/payment/repository/PlanState;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$resolvePlan$isBasic$planState$1$1", m19201f = "WordLimitEngine.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$resolvePlan$isBasic$planState$1$1 */
    public static final class C19551 extends SuspendLambda implements Function2<PlanState, nv0<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C19551(nv0<? super C19551> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C19551 c19551 = new C19551(nv0Var);
            c19551.L$0 = obj;
            return c19551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PlanState planState, nv0<? super Boolean> nv0Var) {
            return ((C19551) create(planState, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PlanState planState = (PlanState) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(!(planState instanceof PlanState.PlanLoading));
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine$resolvePlan$isBasic$planState$1(WordLimitEngine wordLimitEngine, nv0<? super WordLimitEngine$resolvePlan$isBasic$planState$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitEngine$resolvePlan$isBasic$planState$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super PlanState> nv0Var) {
        return ((WordLimitEngine$resolvePlan$isBasic$planState$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        StateFlow<PlanState> planStateWithOverrideFlow$Flow_App_shared = this.this$0.paymentRepository.getPlanStateWithOverrideFlow$Flow_App_shared();
        C19551 c19551 = new C19551(null);
        this.label = 1;
        Object m15477t = FlowKt.m15477t(planStateWithOverrideFlow$Flow_App_shared, c19551, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$scheduleSyncAfterResetSettles$1.java =====
package com.wispr.payment.wordlimit;

import java.util.concurrent.atomic.AtomicBoolean;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$scheduleSyncAfterResetSettles$1", m19201f = "WordLimitEngine.kt", m19202l = {871}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitEngine$scheduleSyncAfterResetSettles$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $wait;
    int label;
    final /* synthetic */ WordLimitEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine$scheduleSyncAfterResetSettles$1(long j, WordLimitEngine wordLimitEngine, nv0<? super WordLimitEngine$scheduleSyncAfterResetSettles$1> nv0Var) {
        super(2, nv0Var);
        this.$wait = j;
        this.this$0 = wordLimitEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitEngine$scheduleSyncAfterResetSettles$1(this.$wait, this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitEngine$scheduleSyncAfterResetSettles$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                long longValue = this.$wait + ((Number) this.this$0.getSettleSyncJitterMs$Flow_App_shared().invoke()).longValue();
                this.label = 1;
                if (DelayKt.m15300b(longValue, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            atomicBoolean2 = this.this$0.settleSyncScheduled;
            atomicBoolean2.set(false);
            WordLimitEngine.requestSync$default(this.this$0, false, 1, null);
            this = Unit.f27308a;
            return this;
        } catch (Throwable th) {
            atomicBoolean = this.this$0.settleSyncScheduled;
            atomicBoolean.set(false);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$special$$inlined$CoroutineExceptionHandler$1.java =====
package com.wispr.payment.wordlimit;

import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/payment/wordlimit/WordLimitEngine$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitEngine$special$$inlined$CoroutineExceptionHandler$1 extends AbstractC3249a implements CoroutineExceptionHandler {
    public WordLimitEngine$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge("WordLimitEngine", "Uncaught exception in WordLimitEngine scope", exception);
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine$sync$2.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine", m19201f = "WordLimitEngine.kt", m19202l = {1087, 359, 365}, m19203m = "sync$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitEngine$sync$2 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WordLimitEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine$sync$2(WordLimitEngine wordLimitEngine, nv0<? super WordLimitEngine$sync$2> nv0Var) {
        super(nv0Var);
        this.this$0 = wordLimitEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sync$Flow_App_shared(false, 0L, this);
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine.java =====
package com.wispr.payment.wordlimit;

import android.content.SharedPreferences;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.flow.openapi.models.UserStats;
import com.wispr.history.HistoryRepository;
import com.wispr.history.HistoryStatsResponse;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.payment.wordlimit.DictationGate;
import com.wispr.payment.wordlimit.ServedWeeklyWordLimits;
import com.wispr.payment.wordlimit.WeeklyWordLimits;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.MobileWordsSnapshot;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C3916yp;
import p000.InterfaceC3808vu;
import p000.fz1;
import p000.kt6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Ö\u00012\u00020\u0001:\u0004×\u0001Ö\u0001Ba\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019BY\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b#\u0010$J\"\u0010#\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0080@¢\u0006\u0004\b'\u0010(J'\u0010.\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001e¢\u0006\u0004\b0\u00101J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020%¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020 ¢\u0006\u0004\b6\u00107J\u0017\u00106\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020 ¢\u0006\u0004\b:\u00107J\u0017\u0010:\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b;\u00109J\"\u0010<\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b<\u0010(J\u001f\u0010>\u001a\u00020 2\u0006\u0010=\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020 2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020%H\u0002¢\u0006\u0004\bC\u0010DJ)\u0010E\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bE\u0010/J\u0011\u0010F\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010K\u001a\u00020,2\u0006\u0010L\u001a\u00020,H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020 2\u0006\u0010P\u001a\u00020HH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020 2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020 H\u0002¢\u0006\u0004\bW\u00107J\u0019\u0010X\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bZ\u0010YJ\u0019\u0010\\\u001a\u00020 2\b\u0010[\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u00020 2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b_\u0010`JA\u0010i\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020%2\u0006\u0010b\u001a\u00020%2\b\u0010c\u001a\u0004\u0018\u00010@2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020\u001b2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010l\u001a\u00020 2\u0006\u0010a\u001a\u00020%2\u0006\u0010f\u001a\u00020kH\u0002¢\u0006\u0004\bl\u0010mJ\u001f\u0010o\u001a\u00020 2\u0006\u0010n\u001a\u00020,2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020 H\u0002¢\u0006\u0004\bq\u00107J\u0017\u0010s\u001a\u00020 2\u0006\u0010r\u001a\u00020\u001eH\u0002¢\u0006\u0004\bs\u0010\"J'\u0010u\u001a\u00020 2\u0006\u0010&\u001a\u00020%2\u0006\u0010t\u001a\u00020%2\u0006\u0010r\u001a\u00020\u001eH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bw\u00109J\u000f\u0010x\u001a\u00020 H\u0002¢\u0006\u0004\bx\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010yR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010zR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010{R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010|R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010}R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010~R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u007fR\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0080\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0081\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0082\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0083\u0001R0\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u0084\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R0\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u0084\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0006\b\u008c\u0001\u0010\u0088\u0001\"\u0006\b\u008d\u0001\u0010\u008a\u0001R)\u0010\u0091\u0001\u001a\u0014\u0012\u000f\u0012\r \u0090\u0001*\u0005\u0018\u00010\u008f\u00010\u008f\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0098\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009c\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009b\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0096\u0001R\u0019\u0010¡\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0096\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¦\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0096\u0001R \u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u0092\u0001R\u0018\u0010ª\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010\u009f\u0001R\u0018\u0010«\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010\u009f\u0001R)\u0010\u00ad\u0001\u001a\u0014\u0012\u000f\u0012\r \u0090\u0001*\u0005\u0018\u00010¬\u00010¬\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0092\u0001R\u001f\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030¯\u00010²\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u001f\u0010¸\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010±\u0001R$\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010²\u00018\u0006¢\u0006\u0010\n\u0006\b¹\u0001\u0010´\u0001\u001a\u0006\bº\u0001\u0010¶\u0001R\u0018\u0010¼\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001e\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u00020d0¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R#\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020d0Á\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R \u0010Æ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010À\u0001R%\u0010Ç\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0Á\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010Ã\u0001\u001a\u0006\bÈ\u0001\u0010Å\u0001R\u001e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020g0¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010À\u0001R#\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020g0Á\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ã\u0001\u001a\u0006\bË\u0001\u0010Å\u0001R\u001e\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010À\u0001R#\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0Á\u00018\u0006¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Ã\u0001\u001a\u0006\bÎ\u0001\u0010Å\u0001R\u0018\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001e\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020 0Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Õ\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010¥\u0001¨\u0006Ø\u0001"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitEngine;", "", "Lcom/wispr/history/HistoryRepository;", "historyRepository", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "subscriptionsClient", "Lcom/wispr/payment/repository/PlanStateOverrideSource;", "overrideSource", "Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;", "weeklyWordsOverrideSource", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "featureFlagStateHolder", "Lcom/wispr/payment/MonetizationGate;", "monetizationGate", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lcom/wispr/history/HistoryRepository;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/payment/repository/PlanStateOverrideSource;Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/payment/MonetizationGate;Lkotlinx/coroutines/CoroutineScope;)V", "(Lcom/wispr/history/HistoryRepository;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/payment/repository/PlanStateOverrideSource;Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/payment/MonetizationGate;)V", "Lcom/wispr/payment/wordlimit/DictationGate;", "currentDictationGate", "()Lcom/wispr/payment/wordlimit/DictationGate;", "", "force", "", "requestSync", "(Z)V", "sync", "(ZLnv0;)Ljava/lang/Object;", "", "nowMillis", "sync$Flow_App_shared", "(ZJLnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "served", "requestStartedAtMillis", "", "requestUserId", "applyServedLimits", "(Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;JLjava/lang/String;)Z", "onPressHeld", "()Z", "onPressHeld$Flow_App_shared", "(J)Z", "planAgeMillis", "()J", "recordWarningGateShown", "()V", "recordWarningGateShown$Flow_App_shared", "(J)V", "recordSoftGateShown", "recordSoftGateShown$Flow_App_shared", "resolvePlan", "isBasic", "commitResolvedPlan", "(ZJ)V", "", "serverValue", "asOfMillis", "reconcileServerLocked", "(IJ)V", "applyServedLocked", "weekServerCountLocked", "()Ljava/lang/Integer;", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "readLimitsRecord", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;", "flagKey", "variantKey", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "readExperiment", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/payment/wordlimit/WeeklyWordLimitExperiment;", "record", "writeLimitsRecord", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimitsRecord;)V", "Lcom/wispr/transcription/MobileWordsSnapshot;", "snapshot", "onUsageSnapshot", "(Lcom/wispr/transcription/MobileWordsSnapshot;)V", "maybeRefreshPlanAfterDictation", "resolveLimited", "(J)Ljava/lang/Boolean;", "persistedPlanIsBasic", "simulatedWords", "onSimulatedWords", "(Ljava/lang/Integer;)V", "stampedAtMillis", "recompute", "(Ljava/lang/Long;)V", "seq", "weekStart", "wordsUsed", "Lcom/wispr/payment/wordlimit/WordLimitState;", "state", "gate", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "limits", "publish", "(JJLjava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Lcom/wispr/payment/wordlimit/DictationGate;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;)Z", "Lcom/wispr/payment/wordlimit/DictationGate$Block;", "reportHardCapLockOnce", "(JLcom/wispr/payment/wordlimit/DictationGate$Block;)V", SubscriberAttributeKt.JSON_NAME_KEY, "recordGateShown", "(Ljava/lang/String;J)V", "clearWeeklyMarkersLocked", "resync", "handleWeeklyBoundaryIfDue", "weekStartMillis", "onWeeklyBoundary", "(JJZ)V", "scheduleSyncAfterResetSettles", "clearForAccountBoundary", "Lcom/wispr/history/HistoryRepository;", "Lcom/wispr/payment/repository/PaymentRepository;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "Lcom/wispr/payment/repository/PlanStateOverrideSource;", "Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "Lcom/wispr/payment/MonetizationGate;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function0;", "clock", "Lkotlin/jvm/functions/Function0;", "getClock$Flow_App_shared", "()Lkotlin/jvm/functions/Function0;", "setClock$Flow_App_shared", "(Lkotlin/jvm/functions/Function0;)V", "settleSyncJitterMs", "getSettleSyncJitterMs$Flow_App_shared", "setSettleSyncJitterMs$Flow_App_shared", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection;", "kotlin.jvm.PlatformType", "projection", "Ljava/util/concurrent/atomic/AtomicReference;", "cachedIsBasic", "Ljava/lang/Boolean;", "planResolvedAt", "J", "gateEnabled", "Z", "monetizationEnabled", "markerLock", "Ljava/lang/Object;", "publishLock", "Ljava/util/concurrent/atomic/AtomicLong;", "recomputeSeq", "Ljava/util/concurrent/atomic/AtomicLong;", "publishedSeq", "publishedWeekStart", "handledResetAt", "Ljava/util/concurrent/atomic/AtomicBoolean;", "settleSyncScheduled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastSnapshotGeneration", "I", "appliedSnapshotServerAt", "lastSimulatedWords", "lastPostDictationPlanRefreshAt", "lastPressPlanRefreshAt", "Lcom/wispr/payment/wordlimit/HardHoldEpisode;", "hardHolds", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/payment/wordlimit/HardCapUnlock;", "_hardCapUnlocks", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "hardCapUnlocks", "Lkotlinx/coroutines/flow/SharedFlow;", "getHardCapUnlocks", "()Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/wispr/payment/wordlimit/HardCapLock;", "_hardCapLocks", "hardCapLocks", "getHardCapLocks", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "prefsListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_wordLimitStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "wordLimitStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getWordLimitStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_wordsUsedStateFlow", "wordsUsedStateFlow", "getWordsUsedStateFlow", "_weeklyWordLimitsStateFlow", "weeklyWordLimitsStateFlow", "getWeeklyWordLimitsStateFlow", "_dictationGateStateFlow", "dictationGateStateFlow", "getDictationGateStateFlow", "Lkotlinx/coroutines/sync/Mutex;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/channels/Channel;", "syncRequests", "Lkotlinx/coroutines/channels/Channel;", "pendingForce", "Companion", "Projection", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitEngine {
    public static final long BOUNDARY_RECHECK_MS = 900000;
    private static final ServedWeeklyWordLimitsEntry FALLBACK_ENTRY = new ServedWeeklyWordLimitsEntry(WeeklyWordLimits.INSTANCE.getDEFAULT(), WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, null);
    private static final long PLAN_CACHE_MS = 300000;
    private static final long PLAN_RESOLVE_TIMEOUT_MS = 10000;
    public static final long POST_DICTATION_PLAN_REFRESH_MIN_INTERVAL_MS = 300000;
    public static final long PRESS_PLAN_REFRESH_MIN_INTERVAL_MS = 30000;
    public static final long SETTLE_SYNC_JITTER_MS = 300000;
    private final MutableStateFlow<DictationGate> _dictationGateStateFlow;
    private final MutableSharedFlow<HardCapLock> _hardCapLocks;
    private final MutableSharedFlow<HardCapUnlock> _hardCapUnlocks;
    private final MutableStateFlow<WeeklyWordLimitsSnapshot> _weeklyWordLimitsStateFlow;
    private final MutableStateFlow<WordLimitState> _wordLimitStateFlow;
    private final MutableStateFlow<Integer> _wordsUsedStateFlow;
    private long appliedSnapshotServerAt;
    private final AuthenticatorRepository authenticatorRepository;
    private volatile Boolean cachedIsBasic;
    private Function0<Long> clock;
    private final StateFlow<DictationGate> dictationGateStateFlow;
    private final FeatureFlagStateHolder featureFlagStateHolder;
    private volatile boolean gateEnabled;
    private final AtomicLong handledResetAt;
    private final SharedFlow<HardCapLock> hardCapLocks;
    private final SharedFlow<HardCapUnlock> hardCapUnlocks;
    private final AtomicReference<HardHoldEpisode> hardHolds;
    private final HistoryRepository historyRepository;
    private final AtomicLong lastPostDictationPlanRefreshAt;
    private final AtomicLong lastPressPlanRefreshAt;
    private final AtomicReference<Integer> lastSimulatedWords;
    private int lastSnapshotGeneration;
    private final Object markerLock;
    private volatile boolean monetizationEnabled;
    private final MonetizationGate monetizationGate;
    private final PlanStateOverrideSource overrideSource;
    private final PaymentRepository paymentRepository;
    private final AtomicBoolean pendingForce;
    private volatile long planResolvedAt;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefsListener;
    private final AtomicReference<Projection> projection;
    private final Object publishLock;
    private volatile long publishedSeq;
    private volatile long publishedWeekStart;
    private final AtomicLong recomputeSeq;
    private final CoroutineScope scope;
    private Function0<Long> settleSyncJitterMs;
    private final AtomicBoolean settleSyncScheduled;
    private final SharedPrefsManager sharedPrefsManager;
    private final SubscriptionsClient subscriptionsClient;
    private final Mutex syncMutex;
    private final Channel<Unit> syncRequests;
    private final TranscribeRepository transcribeRepository;
    private final StateFlow<WeeklyWordLimitsSnapshot> weeklyWordLimitsStateFlow;
    private final WeeklyWordsOverrideSource weeklyWordsOverrideSource;
    private final StateFlow<WordLimitState> wordLimitStateFlow;
    private final StateFlow<Integer> wordsUsedStateFlow;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$10", m19201f = "WordLimitEngine.kt", m19202l = {303}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$10 */
    public static final class C194510 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C194510(nv0<? super C194510> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C194510(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C194510) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = WordLimitEngine.this.authenticatorRepository.m5132g0();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.10.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                            WordLimitEngine.this.clearForAccountBoundary();
                        } else if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.a.f40693a)) {
                            WordLimitEngine.requestSync$default(WordLimitEngine.this, false, 1, null);
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (m5132g0.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$11", m19201f = "WordLimitEngine.kt", m19202l = {319}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$11 */
    public static final class C194611 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        public C194611(nv0<? super C194611> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C194611 c194611 = WordLimitEngine.this.new C194611(nv0Var);
            c194611.L$0 = obj;
            return c194611;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C194611) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x006d -> B:5:0x0070). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                WordLimitEngine.this.handledResetAt.compareAndSet(-1L, WordLimitPolicy.INSTANCE.lastWeeklyResetEpochMillis(((Number) WordLimitEngine.this.getClock$Flow_App_shared().invoke()).longValue()));
                if (CoroutineScopeKt.m15290d(coroutineScope)) {
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                WordLimitEngine.this.handleWeeklyBoundaryIfDue(true);
                if (CoroutineScopeKt.m15290d(coroutineScope)) {
                    long longValue = ((Number) WordLimitEngine.this.getClock$Flow_App_shared().invoke()).longValue();
                    long min = Math.min((WordLimitPolicy.INSTANCE.nextWeeklyResetEpochMillis(longValue) - longValue) + 1, 900000L);
                    this.L$0 = coroutineScope;
                    this.J$0 = longValue;
                    this.label = 1;
                    if (DelayKt.m15300b(min, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    WordLimitEngine.this.handleWeeklyBoundaryIfDue(true);
                    if (CoroutineScopeKt.m15290d(coroutineScope)) {
                        return Unit.f27308a;
                    }
                }
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$2", m19201f = "WordLimitEngine.kt", m19202l = {272, 272}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$2 */
    public static final class C19472 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C19472(nv0<? super C19472> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19472(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19472) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0065, code lost:
        
            if (r9.sync(r5, r8) == r0) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0065 -> B:6:0x0018). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ChannelIterator it;
            ChannelIterator channelIterator;
            Object mo15425a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                it = WordLimitEngine.this.syncRequests.iterator();
                this.L$0 = it;
                this.L$1 = null;
                this.label = 1;
                mo15425a = it.mo15425a(this);
                if (mo15425a != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                channelIterator = (ChannelIterator) this.L$0;
                AbstractC3244b.m14748b(obj);
                it = channelIterator;
                this.L$0 = it;
                this.L$1 = null;
                this.label = 1;
                mo15425a = it.mo15425a(this);
                if (mo15425a != coroutineSingletons) {
                    channelIterator = it;
                    obj = mo15425a;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f27308a;
                    }
                    channelIterator.next();
                    WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                    boolean andSet = wordLimitEngine.pendingForce.getAndSet(false);
                    this.L$0 = channelIterator;
                    this.L$1 = null;
                    this.label = 2;
                }
                return coroutineSingletons;
            }
            channelIterator = (ChannelIterator) this.L$0;
            AbstractC3244b.m14748b(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$3", m19201f = "WordLimitEngine.kt", m19202l = {274}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$3 */
    public static final class C19483 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19483(nv0<? super C19483> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19483(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19483) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<MobileWordsSnapshot> mobileWordsFlow = WordLimitEngine.this.transcribeRepository.getMobileWordsFlow();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.3.1
                    public final Object emit(MobileWordsSnapshot mobileWordsSnapshot, nv0<? super Unit> nv0Var) {
                        WordLimitEngine.this.onUsageSnapshot(mobileWordsSnapshot);
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((MobileWordsSnapshot) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (mobileWordsFlow.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$4", m19201f = "WordLimitEngine.kt", m19202l = {275}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$4 */
    public static final class C19494 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19494(nv0<? super C19494> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19494(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19494) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<StoreEntitlement> entitlementStateFlow = WordLimitEngine.this.subscriptionsClient.getEntitlementStateFlow();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.4.1
                    public final Object emit(StoreEntitlement storeEntitlement, nv0<? super Unit> nv0Var) {
                        WordLimitEngine.recompute$default(WordLimitEngine.this, null, 1, null);
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((StoreEntitlement) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (entitlementStateFlow.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$5", m19201f = "WordLimitEngine.kt", m19202l = {279}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$5 */
    public static final class C19505 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19505(nv0<? super C19505> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19505(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19505) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<PlanState> realPlanStateFlow = WordLimitEngine.this.paymentRepository.getRealPlanStateFlow();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.5.1
                    public final Object emit(PlanState planState, nv0<? super Unit> nv0Var) {
                        if (WordLimitEngine.this.monetizationEnabled && (planState instanceof PlanState.PlanLoaded)) {
                            WordLimitEngine.this.commitResolvedPlan(((PlanState.PlanLoaded) planState).isBasic(), ((Number) WordLimitEngine.this.getClock$Flow_App_shared().invoke()).longValue());
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((PlanState) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (realPlanStateFlow.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$6", m19201f = "WordLimitEngine.kt", m19202l = {283}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$6 */
    public static final class C19516 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19516(nv0<? super C19516> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19516(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19516) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<PlanState.PlanLoaded> override = WordLimitEngine.this.overrideSource.getOverride();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.6.1
                    public final Object emit(PlanState.PlanLoaded planLoaded, nv0<? super Unit> nv0Var) {
                        WordLimitEngine.recompute$default(WordLimitEngine.this, null, 1, null);
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((PlanState.PlanLoaded) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (override.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$7", m19201f = "WordLimitEngine.kt", m19202l = {284}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$7 */
    public static final class C19527 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19527(nv0<? super C19527> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19527(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19527) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Integer> override = WordLimitEngine.this.weeklyWordsOverrideSource.getOverride();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.7.1
                    public final Object emit(Integer num, nv0<? super Unit> nv0Var) {
                        WordLimitEngine.this.onSimulatedWords(num);
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((Integer) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (override.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$8", m19201f = "WordLimitEngine.kt", m19202l = {288}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$8 */
    public static final class C19538 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19538(nv0<? super C19538> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19538(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19538) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Boolean> flagFlow = WordLimitEngine.this.featureFlagStateHolder.flagFlow(RemoteConfigKeys.AndroidWordLimitDictationGate.getKey(), true);
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.8.1
                    public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
                        WordLimitEngine.this.gateEnabled = z;
                        WordLimitEngine.recompute$default(WordLimitEngine.this, null, 1, null);
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit(((Boolean) obj2).booleanValue(), (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (flagFlow.collect(flowCollector, this) == coroutineSingletons) {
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
    @sz0(m19200c = "com.wispr.payment.wordlimit.WordLimitEngine$9", m19201f = "WordLimitEngine.kt", m19202l = {294}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.wordlimit.WordLimitEngine$9 */
    public static final class C19549 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19549(nv0<? super C19549> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return WordLimitEngine.this.new C19549(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19549) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Boolean> isEnabledFlow = WordLimitEngine.this.monetizationGate.isEnabledFlow();
                final WordLimitEngine wordLimitEngine = WordLimitEngine.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.wordlimit.WordLimitEngine.9.1
                    public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
                        boolean z2 = WordLimitEngine.this.monetizationEnabled;
                        WordLimitEngine.this.monetizationEnabled = z;
                        WordLimitEngine.recompute$default(WordLimitEngine.this, null, 1, null);
                        if (z && !z2) {
                            WordLimitEngine.this.requestSync(true);
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit(((Boolean) obj2).booleanValue(), (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (isEnabledFlow.collect(flowCollector, this) == coroutineSingletons) {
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

    public WordLimitEngine(HistoryRepository historyRepository, PaymentRepository paymentRepository, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, SubscriptionsClient subscriptionsClient, PlanStateOverrideSource planStateOverrideSource, WeeklyWordsOverrideSource weeklyWordsOverrideSource, TranscribeRepository transcribeRepository, FeatureFlagStateHolder featureFlagStateHolder, MonetizationGate monetizationGate, CoroutineScope coroutineScope) {
        historyRepository.getClass();
        paymentRepository.getClass();
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        subscriptionsClient.getClass();
        planStateOverrideSource.getClass();
        weeklyWordsOverrideSource.getClass();
        transcribeRepository.getClass();
        featureFlagStateHolder.getClass();
        monetizationGate.getClass();
        coroutineScope.getClass();
        this.historyRepository = historyRepository;
        this.paymentRepository = paymentRepository;
        this.sharedPrefsManager = sharedPrefsManager;
        this.authenticatorRepository = authenticatorRepository;
        this.subscriptionsClient = subscriptionsClient;
        this.overrideSource = planStateOverrideSource;
        this.weeklyWordsOverrideSource = weeklyWordsOverrideSource;
        this.transcribeRepository = transcribeRepository;
        this.featureFlagStateHolder = featureFlagStateHolder;
        this.monetizationGate = monetizationGate;
        this.scope = coroutineScope;
        this.clock = WordLimitEngine$clock$1.INSTANCE;
        this.settleSyncJitterMs = new kt6(14);
        this.projection = new AtomicReference<>(Projection.INSTANCE.getEMPTY());
        this.gateEnabled = true;
        this.monetizationEnabled = monetizationGate.isEnabled();
        this.markerLock = new Object();
        this.publishLock = new Object();
        this.recomputeSeq = new AtomicLong(0L);
        this.publishedWeekStart = Long.MIN_VALUE;
        this.handledResetAt = new AtomicLong(-1L);
        this.settleSyncScheduled = new AtomicBoolean(false);
        this.lastSimulatedWords = new AtomicReference<>(null);
        this.lastPostDictationPlanRefreshAt = new AtomicLong(0L);
        this.lastPressPlanRefreshAt = new AtomicLong(0L);
        this.hardHolds = new AtomicReference<>(HardHoldEpisode.INSTANCE.getNONE());
        BufferOverflow bufferOverflow = BufferOverflow.f28680e;
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 4, bufferOverflow, 1);
        this._hardCapUnlocks = m15509b;
        this.hardCapUnlocks = FlowKt.m15458a(m15509b);
        SharedFlowImpl m15509b2 = SharedFlowKt.m15509b(0, 4, bufferOverflow, 1);
        this._hardCapLocks = m15509b2;
        this.hardCapLocks = FlowKt.m15458a(m15509b2);
        fz1 fz1Var = new fz1(2);
        fz1Var.f18588b = this;
        VarHandle.storeStoreFence();
        this.prefsListener = fz1Var;
        MutableStateFlow<WordLimitState> m15518a = StateFlowKt.m15518a(WordLimitState.Unknown.INSTANCE);
        this._wordLimitStateFlow = m15518a;
        this.wordLimitStateFlow = FlowKt.m15459b(m15518a);
        MutableStateFlow<Integer> m15518a2 = StateFlowKt.m15518a(null);
        this._wordsUsedStateFlow = m15518a2;
        this.wordsUsedStateFlow = FlowKt.m15459b(m15518a2);
        MutableStateFlow<WeeklyWordLimitsSnapshot> m15518a3 = StateFlowKt.m15518a(WeeklyWordLimitsSnapshot.INSTANCE.getUNOBSERVED());
        this._weeklyWordLimitsStateFlow = m15518a3;
        this.weeklyWordLimitsStateFlow = FlowKt.m15459b(m15518a3);
        MutableStateFlow<DictationGate> m15518a4 = StateFlowKt.m15518a(DictationGate.Allow.INSTANCE);
        this._dictationGateStateFlow = m15518a4;
        this.dictationGateStateFlow = FlowKt.m15459b(m15518a4);
        this.syncMutex = new MutexImpl();
        this.syncRequests = ChannelKt.m15428a(-1, 6, null);
        this.pendingForce = new AtomicBoolean(false);
        sharedPrefsManager.registerOnSharedPreferenceChangeListener(fz1Var);
        BuildersKt.m15240d(coroutineScope, null, null, new C19472(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19483(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19494(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19505(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19516(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19527(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19538(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C19549(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C194510(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C194611(null), 3);
    }

    private final boolean applyServedLocked(ServedWeeklyWordLimits served, long requestStartedAtMillis, String requestUserId) {
        ServedWeeklyWordLimitsEntry servedWeeklyWordLimitsEntry;
        WeeklyWordLimits weeklyWordLimits;
        WeeklyWordLimits weeklyWordLimits2;
        if (requestUserId == null || requestUserId.length() == 0 || !this.sharedPrefsManager.isUserBound() || !Intrinsics.m14858c(this.authenticatorRepository.m5142q0(), requestUserId)) {
            return false;
        }
        WeeklyWordLimitsRecord readLimitsRecord = readLimitsRecord();
        if (served instanceof ServedWeeklyWordLimits.Served) {
            ServedWeeklyWordLimits.Served served2 = (ServedWeeklyWordLimits.Served) served;
            ServedWeeklyWordLimitsEntry entry = served2.getEntry();
            String source = served2.getEntry().getSource();
            if (source == null) {
                source = WeeklyWordLimitsSnapshot.SOURCE_FALLBACK;
            }
            servedWeeklyWordLimitsEntry = ServedWeeklyWordLimitsEntry.copy$default(entry, null, source, null, 5, null);
        } else if (Intrinsics.m14858c(served, ServedWeeklyWordLimits.Absent.INSTANCE)) {
            if (readLimitsRecord == null) {
                servedWeeklyWordLimitsEntry = FALLBACK_ENTRY;
            } else {
                WeeklyWordLimits pending = readLimitsRecord.getPending();
                if (pending == null) {
                    return false;
                }
                servedWeeklyWordLimitsEntry = new ServedWeeklyWordLimitsEntry(pending, readLimitsRecord.getPendingSource(), readLimitsRecord.getPendingExperiment());
            }
        } else {
            if (!Intrinsics.m14858c(served, ServedWeeklyWordLimits.Unusable.INSTANCE)) {
                ra0.m18540d();
                return false;
            }
            if (readLimitsRecord != null) {
                return false;
            }
            servedWeeklyWordLimitsEntry = FALLBACK_ENTRY;
        }
        Integer weekServerCountLocked = weekServerCountLocked();
        if (readLimitsRecord == null || (weeklyWordLimits = readLimitsRecord.baseline(requestStartedAtMillis)) == null) {
            weeklyWordLimits = WeeklyWordLimits.INSTANCE.getDEFAULT();
        }
        if (weekServerCountLocked == null && !ServedWeeklyWordLimitsRule.INSTANCE.isRaise(servedWeeklyWordLimitsEntry.getLimits(), weeklyWordLimits)) {
            return false;
        }
        WeeklyWordLimitsRecord apply = ServedWeeklyWordLimitsRule.INSTANCE.apply(readLimitsRecord, servedWeeklyWordLimitsEntry.getLimits(), weekServerCountLocked != null ? weekServerCountLocked.intValue() : 0, requestStartedAtMillis, ((Number) this.clock.invoke()).longValue(), servedWeeklyWordLimitsEntry.getSource(), servedWeeklyWordLimitsEntry.getExperiment());
        if (apply == null) {
            return false;
        }
        int soft = apply.getApplied().getSoft();
        if (readLimitsRecord == null || (weeklyWordLimits2 = readLimitsRecord.getApplied()) == null) {
            weeklyWordLimits2 = WeeklyWordLimits.INSTANCE.getDEFAULT();
        }
        if (soft > weeklyWordLimits2.getSoft()) {
            clearWeeklyMarkersLocked();
        }
        writeLimitsRecord(apply);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearForAccountBoundary() {
        synchronized (this.markerLock) {
            this.projection.set(Projection.INSTANCE.getEMPTY());
            this.cachedIsBasic = null;
            this.planResolvedAt = 0L;
            this.appliedSnapshotServerAt = 0L;
        }
        this.lastPressPlanRefreshAt.set(0L);
        this.hardHolds.set(HardHoldEpisode.INSTANCE.getNONE());
        recompute$default(this, null, 1, null);
    }

    private final void clearWeeklyMarkersLocked() {
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT, 0L, false, 4, null);
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT, 0L, false, 4, null);
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT, 0L, false, 4, null);
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT, 0L, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commitResolvedPlan(boolean isBasic, long nowMillis) {
        boolean m14858c;
        synchronized (this.markerLock) {
            m14858c = Intrinsics.m14858c(this.cachedIsBasic, Boolean.valueOf(isBasic));
            this.cachedIsBasic = Boolean.valueOf(isBasic);
            this.planResolvedAt = nowMillis;
            if (this.sharedPrefsManager.isUserBound()) {
                SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PLAN_IS_BASIC, isBasic, false, 4, null);
                SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PLAN_OBSERVED_AT, nowMillis, false, 4, null);
            }
        }
        if (!m14858c && !isBasic) {
            HardHoldEpisode andSet = this.hardHolds.getAndSet(HardHoldEpisode.INSTANCE.getNONE());
            if (andSet.getCount() > 0) {
                MutableSharedFlow<HardCapUnlock> mutableSharedFlow = this._hardCapUnlocks;
                int count = andSet.getCount();
                long firstAt = nowMillis - andSet.getFirstAt();
                if (firstAt < 0) {
                    firstAt = 0;
                }
                long lastAt = nowMillis - andSet.getLastAt();
                mutableSharedFlow.mo15489b(new HardCapUnlock(count, firstAt, lastAt >= 0 ? lastAt : 0L));
            }
        }
        if (m14858c) {
            return;
        }
        recompute$default(this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleWeeklyBoundaryIfDue(boolean resync) {
        long longValue = ((Number) this.clock.invoke()).longValue();
        long lastWeeklyResetEpochMillis = WordLimitPolicy.INSTANCE.lastWeeklyResetEpochMillis(longValue);
        long j = this.handledResetAt.get();
        if (j < 0 || lastWeeklyResetEpochMillis <= j || !this.handledResetAt.compareAndSet(j, lastWeeklyResetEpochMillis)) {
            return;
        }
        onWeeklyBoundary(longValue, lastWeeklyResetEpochMillis, resync);
    }

    private final void maybeRefreshPlanAfterDictation() {
        if (this.monetizationEnabled) {
            long longValue = ((Number) this.clock.invoke()).longValue();
            long j = this.lastPostDictationPlanRefreshAt.get();
            long j2 = longValue - j;
            if ((0 > j2 || j2 >= 300000) && this.lastPostDictationPlanRefreshAt.compareAndSet(j, longValue)) {
                this.paymentRepository.refreshIfStale(300000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HardHoldEpisode onPressHeld$lambda$0(long j, HardHoldEpisode hardHoldEpisode) {
        return hardHoldEpisode.plusHold(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSimulatedWords(Integer simulatedWords) {
        Integer andSet = this.lastSimulatedWords.getAndSet(simulatedWords);
        if (simulatedWords != null && andSet != null && simulatedWords.intValue() < andSet.intValue() && this.sharedPrefsManager.isUserBound()) {
            synchronized (this.markerLock) {
                clearWeeklyMarkersLocked();
            }
        }
        recompute$default(this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUsageSnapshot(MobileWordsSnapshot snapshot) {
        boolean z;
        boolean z2;
        synchronized (this.markerLock) {
            try {
                z = false;
                boolean z3 = snapshot.getGeneration() != this.lastSnapshotGeneration;
                if (z3) {
                    this.lastSnapshotGeneration = snapshot.getGeneration();
                    this.appliedSnapshotServerAt = 0L;
                    this.projection.set(Projection.INSTANCE.getEMPTY());
                }
                if (snapshot.getServerTotal() == null || snapshot.getServerAtMillis() <= this.appliedSnapshotServerAt) {
                    z2 = false;
                } else {
                    this.appliedSnapshotServerAt = snapshot.getServerAtMillis();
                    reconcileServerLocked(snapshot.getServerTotal().intValue(), snapshot.getServerAtMillis());
                    z2 = WordLimitPolicy.INSTANCE.isInResetSettleWindow(snapshot.getServerAtMillis());
                }
                if (!z3 && snapshot.getPending() > this.projection.get().getPendingLocal()) {
                    z = true;
                }
                AtomicReference<Projection> atomicReference = this.projection;
                C1958c c1958c = new C1958c();
                c1958c.f13840a = snapshot;
                VarHandle.storeStoreFence();
                atomicReference.updateAndGet(c1958c);
            } catch (Throwable th) {
                throw th;
            }
        }
        recompute$default(this, null, 1, null);
        if (z2) {
            scheduleSyncAfterResetSettles(((Number) this.clock.invoke()).longValue());
        }
        if (z) {
            maybeRefreshPlanAfterDictation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Projection onUsageSnapshot$lambda$0$0(MobileWordsSnapshot mobileWordsSnapshot, Projection projection) {
        projection.getClass();
        return Projection.copy$default(projection, null, 0L, mobileWordsSnapshot.getPending(), 3, null);
    }

    private final void onWeeklyBoundary(long nowMillis, long weekStartMillis, boolean resync) {
        synchronized (this.markerLock) {
            AtomicReference<Projection> atomicReference = this.projection;
            C1956a c1956a = new C1956a(0);
            c1956a.f13837b = weekStartMillis;
            VarHandle.storeStoreFence();
            atomicReference.updateAndGet(c1956a);
        }
        recompute$default(this, null, 1, null);
        if (resync) {
            scheduleSyncAfterResetSettles(nowMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Projection onWeeklyBoundary$lambda$0$0(long j, Projection projection) {
        return projection.getServerSyncedAt() >= j ? projection : projection.copy(0, j, 0);
    }

    private final Boolean persistedPlanIsBasic(long nowMillis) {
        if (WordLimitPolicy.INSTANCE.isMarkerInCurrentWeek(this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_PLAN_OBSERVED_AT, 0L), nowMillis)) {
            return Boolean.valueOf(this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_WORD_LIMIT_PLAN_IS_BASIC, false));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefsListener$lambda$0(WordLimitEngine wordLimitEngine, SharedPreferences sharedPreferences, String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1954452640) {
                if (hashCode != -1147697579) {
                    if (hashCode != 1918599236 || !str.equals(PreferenceKeys.KEY_WORD_LIMIT_LIMITS_OBSERVED_AT)) {
                        return;
                    }
                } else if (!str.equals(PreferenceKeys.KEY_WORD_LIMIT_PLAN_OBSERVED_AT)) {
                    return;
                }
            } else if (!str.equals(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT)) {
                return;
            }
            recompute$default(wordLimitEngine, null, 1, null);
        }
    }

    private final boolean publish(long seq, long weekStart, Integer wordsUsed, WordLimitState state, DictationGate gate, WeeklyWordLimitsSnapshot limits) {
        synchronized (this.publishLock) {
            if (seq < this.publishedSeq) {
                return false;
            }
            this.publishedSeq = seq;
            this._weeklyWordLimitsStateFlow.setValue(limits);
            this._wordsUsedStateFlow.setValue(wordsUsed);
            this._wordLimitStateFlow.setValue(state);
            this._dictationGateStateFlow.setValue(gate);
            this.publishedWeekStart = weekStart;
            if (!(gate instanceof DictationGate.Block)) {
                this.hardHolds.set(HardHoldEpisode.INSTANCE.getNONE());
            }
            return true;
        }
    }

    private final WeeklyWordLimitExperiment readExperiment(String flagKey, String variantKey) {
        String string$default;
        String string$default2 = SharedPrefsManager.getString$default(this.sharedPrefsManager, flagKey, null, 2, null);
        if (string$default2 == null || (string$default = SharedPrefsManager.getString$default(this.sharedPrefsManager, variantKey, null, 2, null)) == null) {
            return null;
        }
        return new WeeklyWordLimitExperiment(string$default2, string$default);
    }

    private final WeeklyWordLimitsRecord readLimitsRecord() {
        long j;
        WeeklyWordLimits weeklyWordLimits;
        long j2 = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_LIMITS_OBSERVED_AT, 0L);
        WeeklyWordLimits.Companion companion = WeeklyWordLimits.INSTANCE;
        WeeklyWordLimits validated = companion.validated(this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_SOFT, 0), this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_HARD, 0));
        if (validated == null) {
            return null;
        }
        WeeklyWordLimits validated2 = companion.validated(this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_PENDING_SOFT, 0), this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_PENDING_HARD, 0));
        long j3 = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_PENDING_EFFECTIVE_FROM, 0L);
        if (validated2 == null || j3 <= 0) {
            j = j3;
            weeklyWordLimits = null;
        } else {
            j = j3;
            weeklyWordLimits = validated2;
        }
        Long valueOf = Long.valueOf(j);
        return new WeeklyWordLimitsRecord(validated, weeklyWordLimits, (validated2 == null || valueOf.longValue() <= 0) ? null : valueOf, j2, SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_SOURCE, null, 2, null), readExperiment(PreferenceKeys.KEY_WORD_LIMIT_EXPERIMENT_FLAG, PreferenceKeys.KEY_WORD_LIMIT_EXPERIMENT_VARIANT), SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_SOURCE, null, 2, null), readExperiment(PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPERIMENT_FLAG, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPERIMENT_VARIANT));
    }

    private final void recompute(Long stampedAtMillis) {
        Integer num;
        WeeklyWordLimitsRecord readLimitsRecord;
        long j;
        WordLimitState wordLimitState;
        long max;
        long incrementAndGet = this.recomputeSeq.incrementAndGet();
        long longValue = stampedAtMillis != null ? stampedAtMillis.longValue() : ((Number) this.clock.invoke()).longValue();
        WordLimitPolicy wordLimitPolicy = WordLimitPolicy.INSTANCE;
        long lastWeeklyResetEpochMillis = wordLimitPolicy.lastWeeklyResetEpochMillis(longValue);
        if (!this.monetizationEnabled) {
            publish(incrementAndGet, lastWeeklyResetEpochMillis, null, WordLimitState.None.INSTANCE, DictationGate.Allow.INSTANCE, WeeklyWordLimitsSnapshot.INSTANCE.getUNOBSERVED());
            return;
        }
        Projection projection = this.projection.get();
        long j2 = this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT, 0L);
        boolean isTrustedCountMark = wordLimitPolicy.isTrustedCountMark(j2, longValue);
        Integer num2 = (Integer) CollectionsKt.m14766W(C3916yp.m21341v(new Integer[]{projection.getServerBase(), isTrustedCountMark ? Integer.valueOf(this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_USED, 0)) : null}));
        Integer num3 = (Integer) this.weeklyWordsOverrideSource.getOverride().getValue();
        if (num3 == null) {
            num = num2 != null ? Integer.valueOf(num2.intValue() + projection.getPendingLocal()) : null;
        } else {
            num = num3;
        }
        Boolean resolveLimited = resolveLimited(longValue);
        WeeklyWordLimitsSnapshot.Companion companion = WeeklyWordLimitsSnapshot.INSTANCE;
        synchronized (this.markerLock) {
            readLimitsRecord = readLimitsRecord();
        }
        WeeklyWordLimitsSnapshot m6761of = companion.m6761of(readLimitsRecord);
        if (resolveLimited == null || num == null) {
            j = j2;
            wordLimitState = WordLimitState.Unknown.INSTANCE;
        } else {
            j = j2;
            wordLimitState = wordLimitPolicy.computeState(resolveLimited.booleanValue(), num.intValue(), m6761of.getLimits(), wordLimitPolicy.nextWeeklyResetEpochMillis(longValue));
            wordLimitPolicy = wordLimitPolicy;
        }
        WordLimitState wordLimitState2 = wordLimitState;
        if (num3 != null) {
            max = longValue;
        } else {
            max = isTrustedCountMark ? Math.max(projection.getServerSyncedAt(), j) : projection.getServerSyncedAt();
        }
        DictationGate computeGate = wordLimitPolicy.computeGate(wordLimitState2, this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT, 0L), this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT, 0L), max, longValue, this.gateEnabled, m6761of.getObserved() || num3 != null);
        if (publish(incrementAndGet, lastWeeklyResetEpochMillis, num, wordLimitState2, computeGate, m6761of) && (computeGate instanceof DictationGate.Block)) {
            reportHardCapLockOnce(incrementAndGet, (DictationGate.Block) computeGate);
        }
    }

    public static /* synthetic */ void recompute$default(WordLimitEngine wordLimitEngine, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        wordLimitEngine.recompute(l);
    }

    private final void reconcileServerLocked(int serverValue, long asOfMillis) {
        long j;
        int max;
        Projection projection = this.projection.get();
        if (asOfMillis < projection.getServerSyncedAt()) {
            return;
        }
        WordLimitPolicy wordLimitPolicy = WordLimitPolicy.INSTANCE;
        if (wordLimitPolicy.isInResetSettleWindow(asOfMillis)) {
            return;
        }
        int i = this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_USED, 0);
        boolean isWeeklyResetDrop = wordLimitPolicy.isWeeklyResetDrop(i, this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT, 0L), serverValue, asOfMillis);
        if (isWeeklyResetDrop) {
            clearWeeklyMarkersLocked();
        }
        if (isWeeklyResetDrop || serverValue > i) {
            this.sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_USED, serverValue);
            j = asOfMillis;
            SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT, j, false, 4, null);
        } else {
            j = asOfMillis;
        }
        if (isWeeklyResetDrop) {
            max = serverValue;
        } else {
            Integer serverBase = projection.getServerBase();
            max = Math.max(serverValue, serverBase != null ? serverBase.intValue() : 0);
        }
        AtomicReference<Projection> atomicReference = this.projection;
        C1957b c1957b = new C1957b();
        c1957b.f13838a = max;
        c1957b.f13839b = j;
        VarHandle.storeStoreFence();
        atomicReference.updateAndGet(c1957b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Projection reconcileServerLocked$lambda$0(int i, long j, Projection projection) {
        projection.getClass();
        return Projection.copy$default(projection, Integer.valueOf(i), j, 0, 4, null);
    }

    private final void recordGateShown(String key, long nowMillis) {
        if (this.sharedPrefsManager.isUserBound()) {
            SharedPrefsManager.putLong$default(this.sharedPrefsManager, key, nowMillis, false, 4, null);
            recompute(Long.valueOf(nowMillis));
        }
    }

    private final void reportHardCapLockOnce(long seq, DictationGate.Block gate) {
        if (this.sharedPrefsManager.isUserBound()) {
            long resetEpochMillis = gate.getResetEpochMillis();
            synchronized (this.markerLock) {
                if (this.publishedSeq != seq) {
                    return;
                }
                if (this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_HARD_CAP_LOCKED_RESET_AT, 0L) == resetEpochMillis) {
                    return;
                }
                SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_HARD_CAP_LOCKED_RESET_AT, resetEpochMillis, false, 4, null);
                this._hardCapLocks.mo15489b(new HardCapLock(gate.getWordsUsed()));
            }
        }
    }

    public static /* synthetic */ void requestSync$default(WordLimitEngine wordLimitEngine, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        wordLimitEngine.requestSync(z);
    }

    private final Boolean resolveLimited(long nowMillis) {
        boolean booleanValue;
        PlanState.PlanLoaded planLoaded = (PlanState.PlanLoaded) this.overrideSource.getOverride().getValue();
        if (planLoaded != null) {
            booleanValue = planLoaded.isBasic();
        } else {
            Boolean bool = this.cachedIsBasic;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            } else {
                Boolean persistedPlanIsBasic = persistedPlanIsBasic(nowMillis);
                if (persistedPlanIsBasic == null) {
                    return null;
                }
                booleanValue = persistedPlanIsBasic.booleanValue();
            }
        }
        boolean z = false;
        if (booleanValue) {
            StoreEntitlement storeEntitlement = (StoreEntitlement) this.subscriptionsClient.getEntitlementStateFlow().getValue();
            if (!(storeEntitlement != null && storeEntitlement.isProActive())) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x007f, code lost:
    
        if (r7 == r6) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolvePlan(boolean z, long j, nv0<? super Boolean> nv0Var) {
        WordLimitEngine$resolvePlan$1 wordLimitEngine$resolvePlan$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Boolean bool;
        Object fetchSubscriptionDetails$Flow_App_shared;
        SubscriptionDetails subscriptionDetails;
        Object m15383c;
        long j2;
        Boolean bool2;
        String plan;
        boolean isBasic;
        PlanState planState;
        boolean z2 = z;
        long j3 = j;
        if (nv0Var instanceof WordLimitEngine$resolvePlan$1) {
            wordLimitEngine$resolvePlan$1 = (WordLimitEngine$resolvePlan$1) nv0Var;
            int i2 = wordLimitEngine$resolvePlan$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wordLimitEngine$resolvePlan$1.label = i2 - Integer.MIN_VALUE;
                Object obj = wordLimitEngine$resolvePlan$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = wordLimitEngine$resolvePlan$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    bool = this.cachedIsBasic;
                    if (bool != null && !z2) {
                        long j4 = j3 - this.planResolvedAt;
                        if (0 <= j4 && j4 < 300000) {
                            return bool;
                        }
                    }
                    PaymentRepository paymentRepository = this.paymentRepository;
                    wordLimitEngine$resolvePlan$1.L$0 = bool;
                    wordLimitEngine$resolvePlan$1.Z$0 = z2;
                    wordLimitEngine$resolvePlan$1.J$0 = j3;
                    wordLimitEngine$resolvePlan$1.label = 1;
                    fetchSubscriptionDetails$Flow_App_shared = paymentRepository.fetchSubscriptionDetails$Flow_App_shared(wordLimitEngine$resolvePlan$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = wordLimitEngine$resolvePlan$1.J$0;
                        bool2 = (Boolean) wordLimitEngine$resolvePlan$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        planState = (PlanState) obj;
                        Objects.checkIndex(0, 3);
                        if (planState != null) {
                            return bool2;
                        }
                        if (planState instanceof PlanState.PlanHidden) {
                            clearForAccountBoundary();
                            return null;
                        }
                        if (!(planState instanceof PlanState.PlanLoaded)) {
                            return bool2;
                        }
                        long j5 = j2;
                        isBasic = ((PlanState.PlanLoaded) planState).isBasic();
                        j3 = j5;
                        commitResolvedPlan(isBasic, j3);
                        return Boolean.valueOf(isBasic);
                    }
                    long j6 = wordLimitEngine$resolvePlan$1.J$0;
                    boolean z3 = wordLimitEngine$resolvePlan$1.Z$0;
                    Boolean bool3 = (Boolean) wordLimitEngine$resolvePlan$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    z2 = z3;
                    j3 = j6;
                    fetchSubscriptionDetails$Flow_App_shared = obj;
                    bool = bool3;
                }
                subscriptionDetails = (SubscriptionDetails) fetchSubscriptionDetails$Flow_App_shared;
                if (subscriptionDetails == null && (plan = subscriptionDetails.getPlan()) != null && plan.length() != 0) {
                    isBasic = PaymentRepository.INSTANCE.toPlanLoaded$Flow_App_shared(subscriptionDetails).isBasic();
                    commitResolvedPlan(isBasic, j3);
                    return Boolean.valueOf(isBasic);
                }
                WordLimitEngine$resolvePlan$isBasic$planState$1 wordLimitEngine$resolvePlan$isBasic$planState$1 = new WordLimitEngine$resolvePlan$isBasic$planState$1(this, null);
                wordLimitEngine$resolvePlan$1.L$0 = bool;
                wordLimitEngine$resolvePlan$1.L$1 = null;
                wordLimitEngine$resolvePlan$1.Z$0 = z2;
                wordLimitEngine$resolvePlan$1.J$0 = j3;
                wordLimitEngine$resolvePlan$1.label = 2;
                m15383c = TimeoutKt.m15383c(10000L, wordLimitEngine$resolvePlan$isBasic$planState$1, wordLimitEngine$resolvePlan$1);
                if (m15383c != coroutineSingletons) {
                    Boolean bool4 = bool;
                    obj = m15383c;
                    j2 = j3;
                    bool2 = bool4;
                    planState = (PlanState) obj;
                    Objects.checkIndex(0, 3);
                    if (planState != null) {
                    }
                }
                return coroutineSingletons;
            }
        }
        wordLimitEngine$resolvePlan$1 = new WordLimitEngine$resolvePlan$1(this, nv0Var);
        Object obj2 = wordLimitEngine$resolvePlan$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = wordLimitEngine$resolvePlan$1.label;
        if (i != 0) {
        }
        subscriptionDetails = (SubscriptionDetails) fetchSubscriptionDetails$Flow_App_shared;
        if (subscriptionDetails == null) {
        }
        WordLimitEngine$resolvePlan$isBasic$planState$1 wordLimitEngine$resolvePlan$isBasic$planState$12 = new WordLimitEngine$resolvePlan$isBasic$planState$1(this, null);
        wordLimitEngine$resolvePlan$1.L$0 = bool;
        wordLimitEngine$resolvePlan$1.L$1 = null;
        wordLimitEngine$resolvePlan$1.Z$0 = z2;
        wordLimitEngine$resolvePlan$1.J$0 = j3;
        wordLimitEngine$resolvePlan$1.label = 2;
        m15383c = TimeoutKt.m15383c(10000L, wordLimitEngine$resolvePlan$isBasic$planState$12, wordLimitEngine$resolvePlan$1);
        if (m15383c != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    private final void scheduleSyncAfterResetSettles(long nowMillis) {
        long lastWeeklyResetEpochMillis = (WordLimitPolicy.INSTANCE.lastWeeklyResetEpochMillis(nowMillis) + 900000) - nowMillis;
        if (lastWeeklyResetEpochMillis <= 0) {
            requestSync$default(this, false, 1, null);
        } else if (this.settleSyncScheduled.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.scope, null, null, new WordLimitEngine$scheduleSyncAfterResetSettles$1(lastWeeklyResetEpochMillis, this, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long settleSyncJitterMs$lambda$0() {
        Random.f27389d.getClass();
        return Random.f27390e.mo12710g();
    }

    public static /* synthetic */ Object sync$Flow_App_shared$default(WordLimitEngine wordLimitEngine, boolean z, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return wordLimitEngine.sync$Flow_App_shared(z, j, nv0Var);
    }

    public static /* synthetic */ Object sync$default(WordLimitEngine wordLimitEngine, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return wordLimitEngine.sync(z, nv0Var);
    }

    private final Integer weekServerCountLocked() {
        return (Integer) CollectionsKt.m14766W(C3916yp.m21341v(new Integer[]{this.projection.get().getServerBase(), WordLimitPolicy.INSTANCE.isTrustedCountMark(this.sharedPrefsManager.getLong(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_OBSERVED_AT, 0L), ((Number) this.clock.invoke()).longValue()) ? Integer.valueOf(this.sharedPrefsManager.getInt(PreferenceKeys.KEY_WORD_LIMIT_PREV_WORDS_USED, 0)) : null}));
    }

    private final void writeLimitsRecord(WeeklyWordLimitsRecord record) {
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_SOFT, record.getApplied().getSoft());
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_HARD, record.getApplied().getHard());
        SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
        WeeklyWordLimits pending = record.getPending();
        sharedPrefsManager.putInt(PreferenceKeys.KEY_WORD_LIMIT_PENDING_SOFT, pending != null ? pending.getSoft() : 0);
        SharedPrefsManager sharedPrefsManager2 = this.sharedPrefsManager;
        WeeklyWordLimits pending2 = record.getPending();
        sharedPrefsManager2.putInt(PreferenceKeys.KEY_WORD_LIMIT_PENDING_HARD, pending2 != null ? pending2.getHard() : 0);
        SharedPrefsManager sharedPrefsManager3 = this.sharedPrefsManager;
        Long pendingEffectiveFromMillis = record.getPendingEffectiveFromMillis();
        SharedPrefsManager.putLong$default(sharedPrefsManager3, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EFFECTIVE_FROM, pendingEffectiveFromMillis != null ? pendingEffectiveFromMillis.longValue() : 0L, false, 4, null);
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_SOURCE, record.getSource(), false, 4, null);
        SharedPrefsManager sharedPrefsManager4 = this.sharedPrefsManager;
        WeeklyWordLimitExperiment experiment = record.getExperiment();
        SharedPrefsManager.putString$default(sharedPrefsManager4, PreferenceKeys.KEY_WORD_LIMIT_EXPERIMENT_FLAG, experiment != null ? experiment.getFlagKey() : null, false, 4, null);
        SharedPrefsManager sharedPrefsManager5 = this.sharedPrefsManager;
        WeeklyWordLimitExperiment experiment2 = record.getExperiment();
        SharedPrefsManager.putString$default(sharedPrefsManager5, PreferenceKeys.KEY_WORD_LIMIT_EXPERIMENT_VARIANT, experiment2 != null ? experiment2.getVariant() : null, false, 4, null);
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_PENDING_SOURCE, record.getPendingSource(), false, 4, null);
        SharedPrefsManager sharedPrefsManager6 = this.sharedPrefsManager;
        WeeklyWordLimitExperiment pendingExperiment = record.getPendingExperiment();
        SharedPrefsManager.putString$default(sharedPrefsManager6, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPERIMENT_FLAG, pendingExperiment != null ? pendingExperiment.getFlagKey() : null, false, 4, null);
        SharedPrefsManager sharedPrefsManager7 = this.sharedPrefsManager;
        WeeklyWordLimitExperiment pendingExperiment2 = record.getPendingExperiment();
        SharedPrefsManager.putString$default(sharedPrefsManager7, PreferenceKeys.KEY_WORD_LIMIT_PENDING_EXPERIMENT_VARIANT, pendingExperiment2 != null ? pendingExperiment2.getVariant() : null, false, 4, null);
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, PreferenceKeys.KEY_WORD_LIMIT_LIMITS_OBSERVED_AT, record.getObservedAtMillis(), false, 4, null);
    }

    public final boolean applyServedLimits(ServedWeeklyWordLimits served, long requestStartedAtMillis, String requestUserId) {
        boolean applyServedLocked;
        served.getClass();
        synchronized (this.markerLock) {
            applyServedLocked = applyServedLocked(served, requestStartedAtMillis, requestUserId);
        }
        recompute$default(this, null, 1, null);
        return applyServedLocked;
    }

    public final DictationGate currentDictationGate() {
        long lastWeeklyResetEpochMillis = WordLimitPolicy.INSTANCE.lastWeeklyResetEpochMillis(((Number) this.clock.invoke()).longValue());
        long j = this.handledResetAt.get();
        if (0 <= j && j < lastWeeklyResetEpochMillis) {
            BuildersKt.m15240d(this.scope, null, null, new WordLimitEngine$currentDictationGate$1(this, null), 3);
        }
        return lastWeeklyResetEpochMillis <= this.publishedWeekStart ? (DictationGate) this._dictationGateStateFlow.getValue() : DictationGate.Allow.INSTANCE;
    }

    public final Function0<Long> getClock$Flow_App_shared() {
        return this.clock;
    }

    public final StateFlow<DictationGate> getDictationGateStateFlow() {
        return this.dictationGateStateFlow;
    }

    public final SharedFlow<HardCapLock> getHardCapLocks() {
        return this.hardCapLocks;
    }

    public final SharedFlow<HardCapUnlock> getHardCapUnlocks() {
        return this.hardCapUnlocks;
    }

    public final Function0<Long> getSettleSyncJitterMs$Flow_App_shared() {
        return this.settleSyncJitterMs;
    }

    public final StateFlow<WeeklyWordLimitsSnapshot> getWeeklyWordLimitsStateFlow() {
        return this.weeklyWordLimitsStateFlow;
    }

    public final StateFlow<WordLimitState> getWordLimitStateFlow() {
        return this.wordLimitStateFlow;
    }

    public final StateFlow<Integer> getWordsUsedStateFlow() {
        return this.wordsUsedStateFlow;
    }

    public final boolean onPressHeld() {
        return onPressHeld$Flow_App_shared(((Number) this.clock.invoke()).longValue());
    }

    public final boolean onPressHeld$Flow_App_shared(long nowMillis) {
        if (!this.monetizationEnabled) {
            return false;
        }
        int i = 1;
        if (this._dictationGateStateFlow.getValue() instanceof DictationGate.Block) {
            AtomicReference<HardHoldEpisode> atomicReference = this.hardHolds;
            C1956a c1956a = new C1956a(i);
            c1956a.f13837b = nowMillis;
            VarHandle.storeStoreFence();
            atomicReference.updateAndGet(c1956a);
        }
        long j = this.lastPressPlanRefreshAt.get();
        long j2 = nowMillis - j;
        if ((0 <= j2 && j2 < 30000) || !this.lastPressPlanRefreshAt.compareAndSet(j, nowMillis)) {
            return false;
        }
        this.paymentRepository.refresh();
        return true;
    }

    public final long planAgeMillis() {
        long max = Math.max(this.planResolvedAt, this.paymentRepository.getLastLoadedAtMillis());
        if (max <= 0) {
            return -1L;
        }
        long longValue = ((Number) this.clock.invoke()).longValue() - max;
        if (longValue < 0) {
            return 0L;
        }
        return longValue;
    }

    public final void recordSoftGateShown() {
        recordSoftGateShown$Flow_App_shared(((Number) this.clock.invoke()).longValue());
    }

    public final void recordSoftGateShown$Flow_App_shared(long nowMillis) {
        recordGateShown(PreferenceKeys.KEY_WORD_LIMIT_SOFT_GATE_SHOWN_AT, nowMillis);
    }

    public final void recordWarningGateShown() {
        recordWarningGateShown$Flow_App_shared(((Number) this.clock.invoke()).longValue());
    }

    public final void recordWarningGateShown$Flow_App_shared(long nowMillis) {
        recordGateShown(PreferenceKeys.KEY_WORD_LIMIT_WARNING_GATE_SHOWN_AT, nowMillis);
    }

    public final void requestSync(boolean force) {
        if (force) {
            this.pendingForce.set(true);
        }
        this.syncRequests.mo12711d(Unit.f27308a);
    }

    public final void setClock$Flow_App_shared(Function0<Long> function0) {
        function0.getClass();
        this.clock = function0;
    }

    public final void setSettleSyncJitterMs$Flow_App_shared(Function0<Long> function0) {
        function0.getClass();
        this.settleSyncJitterMs = function0;
    }

    public final Object sync(boolean z, nv0<? super Unit> nv0Var) {
        Object sync$Flow_App_shared = sync$Flow_App_shared(z, ((Number) this.clock.invoke()).longValue(), nv0Var);
        return sync$Flow_App_shared == CoroutineSingletons.f27361d ? sync$Flow_App_shared : Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0079, code lost:
    
        if (r2 == r1) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0121 A[Catch: all -> 0x003b, TryCatch #6 {all -> 0x003b, blocks: (B:14:0x0036, B:15:0x0107, B:17:0x0121, B:19:0x0127, B:21:0x012f, B:25:0x0141, B:26:0x0143, B:29:0x0152, B:30:0x0153, B:35:0x015d, B:36:0x015e, B:42:0x0115, B:59:0x015f, B:28:0x0144), top: B:7:0x0022, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012f A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #6 {all -> 0x003b, blocks: (B:14:0x0036, B:15:0x0107, B:17:0x0121, B:19:0x0127, B:21:0x012f, B:25:0x0141, B:26:0x0143, B:29:0x0152, B:30:0x0153, B:35:0x015d, B:36:0x015e, B:42:0x0115, B:59:0x015f, B:28:0x0144), top: B:7:0x0022, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0141 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #6 {all -> 0x003b, blocks: (B:14:0x0036, B:15:0x0107, B:17:0x0121, B:19:0x0127, B:21:0x012f, B:25:0x0141, B:26:0x0143, B:29:0x0152, B:30:0x0153, B:35:0x015d, B:36:0x015e, B:42:0x0115, B:59:0x015f, B:28:0x0144), top: B:7:0x0022, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #5 {all -> 0x0057, blocks: (B:47:0x0052, B:48:0x00d6, B:50:0x00da, B:52:0x00ec, B:62:0x0160), top: B:46:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0160 A[Catch: all -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0057, blocks: (B:47:0x0052, B:48:0x00d6, B:50:0x00da, B:52:0x00ec, B:62:0x0160), top: B:46:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0081 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #4 {all -> 0x0087, blocks: (B:71:0x007d, B:73:0x0081, B:76:0x008b, B:78:0x009d, B:82:0x00a7, B:84:0x00b2, B:85:0x00c1), top: B:70:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008b A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #4 {all -> 0x0087, blocks: (B:71:0x007d, B:73:0x0081, B:76:0x008b, B:78:0x009d, B:82:0x00a7, B:84:0x00b2, B:85:0x00c1), top: B:70:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.wispr.payment.wordlimit.WordLimitEngine$sync$2, nv0] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.wispr.payment.wordlimit.WordLimitEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.wispr.history.HistoryRepository] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sync$Flow_App_shared(boolean z, long j, nv0<? super Unit> nv0Var) {
        ?? r0;
        int i;
        Mutex mutex;
        boolean z2;
        long j2;
        Mutex mutex2;
        Exception e;
        String str;
        Mutex mutex3;
        long j3;
        long j4;
        Object fetchHistoryStats;
        HistoryStatsResponse historyStatsResponse;
        Integer mobileWordsThisWeek;
        UserStats stats;
        try {
            try {
                if (nv0Var instanceof WordLimitEngine$sync$2) {
                    WordLimitEngine$sync$2 wordLimitEngine$sync$2 = (WordLimitEngine$sync$2) nv0Var;
                    int i2 = wordLimitEngine$sync$2.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        wordLimitEngine$sync$2.label = i2 - Integer.MIN_VALUE;
                        r0 = wordLimitEngine$sync$2;
                        Object obj = r0.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = r0.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            ?? r15 = this.syncMutex;
                            r0.L$0 = r15;
                            r0.Z$0 = z;
                            r0.J$0 = j;
                            r0.label = 1;
                            Object mo15604g = r15.mo15604g(r0);
                            mutex = r15;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    j4 = r0.J$1;
                                    j3 = r0.J$0;
                                    str = (String) r0.L$1;
                                    mutex3 = (Mutex) r0.L$0;
                                    try {
                                        AbstractC3244b.m14748b(obj);
                                        mutex3 = mutex3;
                                        historyStatsResponse = (HistoryStatsResponse) obj;
                                        r0 = mutex3;
                                    } catch (CancellationException e2) {
                                        throw e2;
                                    } catch (Exception e3) {
                                        e = e3;
                                        FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Word-limit sync failed to fetch stats", (Throwable) e);
                                        historyStatsResponse = null;
                                        r0 = mutex3;
                                        if (historyStatsResponse != null) {
                                        }
                                        if (mobileWordsThisWeek != null) {
                                        }
                                    }
                                    mobileWordsThisWeek = (historyStatsResponse != null || (stats = historyStatsResponse.getStats()) == null) ? null : stats.getMobileWordsThisWeek();
                                    if (mobileWordsThisWeek != null) {
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Word-limit sync: no mobileWordsThisWeek in stats; keeping last state");
                                        recompute$default(this, null, 1, null);
                                        Unit unit = Unit.f27308a;
                                        r0.mo15605p(null);
                                        return unit;
                                    }
                                    synchronized (this.markerLock) {
                                        reconcileServerLocked(mobileWordsThisWeek.intValue(), j3);
                                        applyServedLocked(historyStatsResponse.getWeeklyWordLimits(), j4, str);
                                    }
                                    recompute$default(this, null, 1, null);
                                    Unit unit2 = Unit.f27308a;
                                    r0.mo15605p(null);
                                    return unit2;
                                }
                                j2 = r0.J$0;
                                z2 = r0.Z$0;
                                mutex2 = (Mutex) r0.L$0;
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    if (((Boolean) obj) != null) {
                                        Unit unit3 = Unit.f27308a;
                                        mutex2.mo15605p(null);
                                        return unit3;
                                    }
                                    String m5142q0 = this.authenticatorRepository.m5142q0();
                                    long longValue = ((Number) this.clock.invoke()).longValue();
                                    try {
                                        ?? r4 = this.historyRepository;
                                        r0.L$0 = mutex2;
                                        r0.L$1 = m5142q0;
                                        r0.Z$0 = z2;
                                        r0.J$0 = j2;
                                        r0.J$1 = longValue;
                                        r0.label = 3;
                                        fetchHistoryStats = r4.fetchHistoryStats(r0);
                                    } catch (CancellationException e4) {
                                        throw e4;
                                    } catch (Exception e5) {
                                        e = e5;
                                        str = m5142q0;
                                        mutex3 = mutex2;
                                        j3 = j2;
                                        j4 = longValue;
                                        FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Word-limit sync failed to fetch stats", (Throwable) e);
                                        historyStatsResponse = null;
                                        r0 = mutex3;
                                        if (historyStatsResponse != null) {
                                        }
                                        if (mobileWordsThisWeek != null) {
                                        }
                                    }
                                    if (fetchHistoryStats != coroutineSingletons) {
                                        obj = fetchHistoryStats;
                                        str = m5142q0;
                                        mutex3 = mutex2;
                                        j3 = j2;
                                        j4 = longValue;
                                        historyStatsResponse = (HistoryStatsResponse) obj;
                                        r0 = mutex3;
                                        if (historyStatsResponse != null) {
                                        }
                                        if (mobileWordsThisWeek != null) {
                                        }
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th) {
                                    th = th;
                                    r0 = mutex2;
                                    r0.mo15605p(null);
                                    throw th;
                                }
                            }
                            j = r0.J$0;
                            z = r0.Z$0;
                            Mutex mutex4 = (Mutex) r0.L$0;
                            AbstractC3244b.m14748b(obj);
                            mutex = mutex4;
                        }
                        if (this.monetizationEnabled) {
                            Unit unit4 = Unit.f27308a;
                            mutex.mo15605p(null);
                            return unit4;
                        }
                        if (Intrinsics.m14858c(this.authenticatorRepository.m5132g0().getValue(), InterfaceC3808vu.b.f40694a)) {
                            clearForAccountBoundary();
                            Unit unit5 = Unit.f27308a;
                            mutex.mo15605p(null);
                            return unit5;
                        }
                        handleWeeklyBoundaryIfDue(false);
                        if (WordLimitPolicy.INSTANCE.isInResetSettleWindow(j)) {
                            scheduleSyncAfterResetSettles(((Number) this.clock.invoke()).longValue());
                        }
                        r0.L$0 = mutex;
                        r0.Z$0 = z;
                        r0.J$0 = j;
                        r0.label = 2;
                        Object resolvePlan = resolvePlan(z, j, r0);
                        if (resolvePlan != coroutineSingletons) {
                            z2 = z;
                            j2 = j;
                            mutex2 = mutex;
                            obj = resolvePlan;
                            if (((Boolean) obj) != null) {
                            }
                        }
                        return coroutineSingletons;
                    }
                }
                if (this.monetizationEnabled) {
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = mutex;
                r0.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        r0 = new WordLimitEngine$sync$2(this, nv0Var);
        Object obj2 = r0.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = r0.label;
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection;", "", "serverBase", "", "serverSyncedAt", "", "pendingLocal", "<init>", "(Ljava/lang/Integer;JI)V", "getServerBase", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getServerSyncedAt", "()J", "getPendingLocal", "()I", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;JI)Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection;", "equals", "", "other", "hashCode", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Projection {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Projection EMPTY = new Projection(null, 0, 0);
        private final int pendingLocal;
        private final Integer serverBase;
        private final long serverSyncedAt;

        public Projection(Integer num, long j, int i) {
            this.serverBase = num;
            this.serverSyncedAt = j;
            this.pendingLocal = i;
        }

        public static /* synthetic */ Projection copy$default(Projection projection, Integer num, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = projection.serverBase;
            }
            if ((i2 & 2) != 0) {
                j = projection.serverSyncedAt;
            }
            if ((i2 & 4) != 0) {
                i = projection.pendingLocal;
            }
            return projection.copy(num, j, i);
        }

        /* renamed from: component1, reason: from getter */
        public final Integer getServerBase() {
            return this.serverBase;
        }

        /* renamed from: component2, reason: from getter */
        public final long getServerSyncedAt() {
            return this.serverSyncedAt;
        }

        /* renamed from: component3, reason: from getter */
        public final int getPendingLocal() {
            return this.pendingLocal;
        }

        public final Projection copy(Integer serverBase, long serverSyncedAt, int pendingLocal) {
            return new Projection(serverBase, serverSyncedAt, pendingLocal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Projection)) {
                return false;
            }
            Projection projection = (Projection) other;
            return Intrinsics.m14858c(this.serverBase, projection.serverBase) && this.serverSyncedAt == projection.serverSyncedAt && this.pendingLocal == projection.pendingLocal;
        }

        public final int getPendingLocal() {
            return this.pendingLocal;
        }

        public final Integer getServerBase() {
            return this.serverBase;
        }

        public final long getServerSyncedAt() {
            return this.serverSyncedAt;
        }

        public int hashCode() {
            Integer num = this.serverBase;
            return Integer.hashCode(this.pendingLocal) + sx2.m19170b((num == null ? 0 : num.hashCode()) * 31, 31, this.serverSyncedAt);
        }

        public String toString() {
            return "Projection(serverBase=" + this.serverBase + ", serverSyncedAt=" + this.serverSyncedAt + ", pendingLocal=" + this.pendingLocal + ")";
        }

        @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection;", "getEMPTY", "()Lcom/wispr/payment/wordlimit/WordLimitEngine$Projection;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Projection getEMPTY() {
                return Projection.EMPTY;
            }

            private Companion() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WordLimitEngine(HistoryRepository historyRepository, PaymentRepository paymentRepository, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, SubscriptionsClient subscriptionsClient, PlanStateOverrideSource planStateOverrideSource, WeeklyWordsOverrideSource weeklyWordsOverrideSource, TranscribeRepository transcribeRepository, FeatureFlagStateHolder featureFlagStateHolder, MonetizationGate monetizationGate) {
        this(historyRepository, paymentRepository, sharedPrefsManager, authenticatorRepository, subscriptionsClient, planStateOverrideSource, weeklyWordsOverrideSource, transcribeRepository, featureFlagStateHolder, monetizationGate, CoroutineScopeKt.m15287a(Dispatchers.f28594a.plus(SupervisorKt.m15376b()).plus(new WordLimitEngine$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.f28577d))));
        historyRepository.getClass();
        paymentRepository.getClass();
        sharedPrefsManager.getClass();
        authenticatorRepository.getClass();
        subscriptionsClient.getClass();
        planStateOverrideSource.getClass();
        weeklyWordsOverrideSource.getClass();
        transcribeRepository.getClass();
        featureFlagStateHolder.getClass();
        monetizationGate.getClass();
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngineKt.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"TAG", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitEngineKt {
    private static final String TAG = "WordLimitEngine";
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitEngine_Factory.java =====
package com.wispr.payment.wordlimit;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.history.HistoryRepository;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WordLimitEngine_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 featureFlagStateHolderProvider;
    private final xw4 historyRepositoryProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 overrideSourceProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 subscriptionsClientProvider;
    private final xw4 transcribeRepositoryProvider;
    private final xw4 weeklyWordsOverrideSourceProvider;

    private WordLimitEngine_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10) {
        this.historyRepositoryProvider = xw4Var;
        this.paymentRepositoryProvider = xw4Var2;
        this.sharedPrefsManagerProvider = xw4Var3;
        this.authenticatorRepositoryProvider = xw4Var4;
        this.subscriptionsClientProvider = xw4Var5;
        this.overrideSourceProvider = xw4Var6;
        this.weeklyWordsOverrideSourceProvider = xw4Var7;
        this.transcribeRepositoryProvider = xw4Var8;
        this.featureFlagStateHolderProvider = xw4Var9;
        this.monetizationGateProvider = xw4Var10;
    }

    public static WordLimitEngine_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10) {
        return new WordLimitEngine_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10);
    }

    public static WordLimitEngine newInstance(HistoryRepository historyRepository, PaymentRepository paymentRepository, SharedPrefsManager sharedPrefsManager, AuthenticatorRepository authenticatorRepository, SubscriptionsClient subscriptionsClient, PlanStateOverrideSource planStateOverrideSource, WeeklyWordsOverrideSource weeklyWordsOverrideSource, TranscribeRepository transcribeRepository, FeatureFlagStateHolder featureFlagStateHolder, MonetizationGate monetizationGate) {
        return new WordLimitEngine(historyRepository, paymentRepository, sharedPrefsManager, authenticatorRepository, subscriptionsClient, planStateOverrideSource, weeklyWordsOverrideSource, transcribeRepository, featureFlagStateHolder, monetizationGate);
    }

    @Override // p000.yw4
    public WordLimitEngine get() {
        return newInstance((HistoryRepository) this.historyRepositoryProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (SubscriptionsClient) this.subscriptionsClientProvider.get(), (PlanStateOverrideSource) this.overrideSourceProvider.get(), (WeeklyWordsOverrideSource) this.weeklyWordsOverrideSourceProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get(), (MonetizationGate) this.monetizationGateProvider.get());
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitNotification.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitNotification;", "", "Warning", "SoftLimit", "LimitReached", "Lcom/wispr/payment/wordlimit/WordLimitNotification$LimitReached;", "Lcom/wispr/payment/wordlimit/WordLimitNotification$SoftLimit;", "Lcom/wispr/payment/wordlimit/WordLimitNotification$Warning;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WordLimitNotification {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitNotification$LimitReached;", "Lcom/wispr/payment/wordlimit/WordLimitNotification;", "resetEpochMillis", "", "<init>", "(J)V", "getResetEpochMillis", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class LimitReached implements WordLimitNotification {
        private final long resetEpochMillis;

        public LimitReached(long j) {
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ LimitReached copy$default(LimitReached limitReached, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = limitReached.resetEpochMillis;
            }
            return limitReached.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final LimitReached copy(long resetEpochMillis) {
            return new LimitReached(resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LimitReached) && this.resetEpochMillis == ((LimitReached) other).resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis);
        }

        public String toString() {
            return sx2.m19179k(this.resetEpochMillis, "LimitReached(resetEpochMillis=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitNotification$SoftLimit;", "Lcom/wispr/payment/wordlimit/WordLimitNotification;", "resetEpochMillis", "", "<init>", "(J)V", "getResetEpochMillis", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class SoftLimit implements WordLimitNotification {
        private final long resetEpochMillis;

        public SoftLimit(long j) {
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ SoftLimit copy$default(SoftLimit softLimit, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = softLimit.resetEpochMillis;
            }
            return softLimit.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final SoftLimit copy(long resetEpochMillis) {
            return new SoftLimit(resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SoftLimit) && this.resetEpochMillis == ((SoftLimit) other).resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis);
        }

        public String toString() {
            return sx2.m19179k(this.resetEpochMillis, "SoftLimit(resetEpochMillis=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitNotification$Warning;", "Lcom/wispr/payment/wordlimit/WordLimitNotification;", "wordsRemaining", "", "<init>", "(I)V", "getWordsRemaining", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Warning implements WordLimitNotification {
        private final int wordsRemaining;

        public Warning(int i) {
            this.wordsRemaining = i;
        }

        public static /* synthetic */ Warning copy$default(Warning warning, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = warning.wordsRemaining;
            }
            return warning.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        public final Warning copy(int wordsRemaining) {
            return new Warning(wordsRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Warning) && this.wordsRemaining == ((Warning) other).wordsRemaining;
        }

        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        public int hashCode() {
            return Integer.hashCode(this.wordsRemaining);
        }

        public String toString() {
            return sx2.m19177i(this.wordsRemaining, "Warning(wordsRemaining=", ")");
        }
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitPolicy.java =====
package com.wispr.payment.wordlimit;

import com.wispr.payment.wordlimit.DictationGate;
import com.wispr.payment.wordlimit.WordLimitState;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J>\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bJ\u0016\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rJ&\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitPolicy;", "", "<init>", "()V", "WEEK_MS", "", "RESET_SETTLE_MS", "LIMITS_RESET_REFERENCE_MS", "computeState", "Lcom/wispr/payment/wordlimit/WordLimitState;", "isBasic", "", "wordsUsed", "", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "resetEpochMillis", "nextLimitsEffectiveFromEpochMillis", "requestStartedAtMillis", "computeGate", "Lcom/wispr/payment/wordlimit/DictationGate;", "state", "warningGateShownAtMillis", "softGateShownAtMillis", "serverSyncedAtMillis", "nowMillis", "gateEnabled", "limitsObserved", "isWeeklyReset", "previousUsed", "currentUsed", "isWeeklyResetDrop", "previousObservedAtMillis", "isMarkerInCurrentWeek", "markerMillis", "isInResetSettleWindow", "millis", "isTrustedCountMark", "nextWeeklyResetEpochMillis", "lastWeeklyResetEpochMillis", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitPolicy {
    public static final WordLimitPolicy INSTANCE = new WordLimitPolicy();
    private static final long LIMITS_RESET_REFERENCE_MS = 344760000;
    public static final long RESET_SETTLE_MS = 900000;
    public static final long WEEK_MS = 604800000;

    private WordLimitPolicy() {
    }

    public final DictationGate computeGate(WordLimitState state, long warningGateShownAtMillis, long softGateShownAtMillis, long serverSyncedAtMillis, long nowMillis, boolean gateEnabled, boolean limitsObserved) {
        state.getClass();
        if (gateEnabled && serverSyncedAtMillis >= lastWeeklyResetEpochMillis(nowMillis) && limitsObserved) {
            if (state instanceof WordLimitState.Warning) {
                if (isMarkerInCurrentWeek(warningGateShownAtMillis, nowMillis)) {
                    return DictationGate.Allow.INSTANCE;
                }
                WordLimitState.Warning warning = (WordLimitState.Warning) state;
                return new DictationGate.Warn(warning.getWordsRemaining(), warning.getWordsUsed());
            }
            if (state instanceof WordLimitState.Exhausted) {
                if (isMarkerInCurrentWeek(softGateShownAtMillis, nowMillis)) {
                    return DictationGate.Allow.INSTANCE;
                }
                WordLimitState.Exhausted exhausted = (WordLimitState.Exhausted) state;
                return new DictationGate.SoftLimit(exhausted.getWordsUsed(), exhausted.getResetEpochMillis());
            }
            if (state instanceof WordLimitState.HardCapped) {
                WordLimitState.HardCapped hardCapped = (WordLimitState.HardCapped) state;
                return new DictationGate.Block(hardCapped.getWordsUsed(), hardCapped.getResetEpochMillis());
            }
            if (Intrinsics.m14858c(state, WordLimitState.None.INSTANCE) || Intrinsics.m14858c(state, WordLimitState.Unknown.INSTANCE)) {
                return DictationGate.Allow.INSTANCE;
            }
            ra0.m18540d();
            return null;
        }
        return DictationGate.Allow.INSTANCE;
    }

    public final WordLimitState computeState(boolean isBasic, int wordsUsed, WeeklyWordLimits limits, long resetEpochMillis) {
        limits.getClass();
        return !isBasic ? WordLimitState.None.INSTANCE : wordsUsed >= limits.getHard() ? new WordLimitState.HardCapped(wordsUsed, resetEpochMillis) : wordsUsed >= limits.getSoft() ? new WordLimitState.Exhausted(wordsUsed, resetEpochMillis) : wordsUsed >= limits.getWarningThreshold() ? new WordLimitState.Warning(wordsUsed, limits.getSoft() - wordsUsed) : WordLimitState.None.INSTANCE;
    }

    public final boolean isInResetSettleWindow(long millis) {
        return millis - lastWeeklyResetEpochMillis(millis) < 900000;
    }

    public final boolean isMarkerInCurrentWeek(long markerMillis, long nowMillis) {
        return markerMillis > 0 && markerMillis <= nowMillis && markerMillis >= lastWeeklyResetEpochMillis(nowMillis);
    }

    public final boolean isTrustedCountMark(long markerMillis, long nowMillis) {
        return isMarkerInCurrentWeek(markerMillis, nowMillis) && !isInResetSettleWindow(markerMillis);
    }

    public final boolean isWeeklyReset(int previousUsed, int currentUsed) {
        return currentUsed < previousUsed;
    }

    public final boolean isWeeklyResetDrop(int previousUsed, long previousObservedAtMillis, int currentUsed, long nowMillis) {
        if (isWeeklyReset(previousUsed, currentUsed)) {
            return previousObservedAtMillis <= 0 || previousObservedAtMillis < lastWeeklyResetEpochMillis(nowMillis) || isInResetSettleWindow(previousObservedAtMillis);
        }
        return false;
    }

    public final long lastWeeklyResetEpochMillis(long nowMillis) {
        return nextWeeklyResetEpochMillis(nowMillis) - 604800000;
    }

    public final long nextLimitsEffectiveFromEpochMillis(long requestStartedAtMillis) {
        return ((Math.floorDiv(requestStartedAtMillis - LIMITS_RESET_REFERENCE_MS, 604800000L) + 1) * 604800000) + LIMITS_RESET_REFERENCE_MS;
    }

    public final long nextWeeklyResetEpochMillis(long nowMillis) {
        ZonedDateTime withNano = Instant.ofEpochMilli(nowMillis).atZone(ZoneOffset.UTC).with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).withHour(23).withMinute(45).withSecond(0).withNano(0);
        if (withNano.toInstant().toEpochMilli() <= nowMillis) {
            withNano = withNano.plusWeeks(1L);
        }
        return withNano.toInstant().toEpochMilli();
    }
}

// ===== FILE: com/wispr/payment/wordlimit/WordLimitState.java =====
package com.wispr.payment.wordlimit;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState;", "", "Unknown", "None", "Warning", "Exhausted", "HardCapped", "Lcom/wispr/payment/wordlimit/WordLimitState$Exhausted;", "Lcom/wispr/payment/wordlimit/WordLimitState$HardCapped;", "Lcom/wispr/payment/wordlimit/WordLimitState$None;", "Lcom/wispr/payment/wordlimit/WordLimitState$Unknown;", "Lcom/wispr/payment/wordlimit/WordLimitState$Warning;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface WordLimitState {

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState$Exhausted;", "Lcom/wispr/payment/wordlimit/WordLimitState;", "wordsUsed", "", "resetEpochMillis", "", "<init>", "(IJ)V", "getWordsUsed", "()I", "getResetEpochMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Exhausted implements WordLimitState {
        private final long resetEpochMillis;
        private final int wordsUsed;

        public Exhausted(int i, long j) {
            this.wordsUsed = i;
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ Exhausted copy$default(Exhausted exhausted, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = exhausted.wordsUsed;
            }
            if ((i2 & 2) != 0) {
                j = exhausted.resetEpochMillis;
            }
            return exhausted.copy(i, j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final Exhausted copy(int wordsUsed, long resetEpochMillis) {
            return new Exhausted(wordsUsed, resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Exhausted)) {
                return false;
            }
            Exhausted exhausted = (Exhausted) other;
            return this.wordsUsed == exhausted.wordsUsed && this.resetEpochMillis == exhausted.resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis) + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return "Exhausted(wordsUsed=" + this.wordsUsed + ", resetEpochMillis=" + this.resetEpochMillis + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState$HardCapped;", "Lcom/wispr/payment/wordlimit/WordLimitState;", "wordsUsed", "", "resetEpochMillis", "", "<init>", "(IJ)V", "getWordsUsed", "()I", "getResetEpochMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class HardCapped implements WordLimitState {
        private final long resetEpochMillis;
        private final int wordsUsed;

        public HardCapped(int i, long j) {
            this.wordsUsed = i;
            this.resetEpochMillis = j;
        }

        public static /* synthetic */ HardCapped copy$default(HardCapped hardCapped, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = hardCapped.wordsUsed;
            }
            if ((i2 & 2) != 0) {
                j = hardCapped.resetEpochMillis;
            }
            return hardCapped.copy(i, j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final HardCapped copy(int wordsUsed, long resetEpochMillis) {
            return new HardCapped(wordsUsed, resetEpochMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HardCapped)) {
                return false;
            }
            HardCapped hardCapped = (HardCapped) other;
            return this.wordsUsed == hardCapped.wordsUsed && this.resetEpochMillis == hardCapped.resetEpochMillis;
        }

        public final long getResetEpochMillis() {
            return this.resetEpochMillis;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Long.hashCode(this.resetEpochMillis) + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return "HardCapped(wordsUsed=" + this.wordsUsed + ", resetEpochMillis=" + this.resetEpochMillis + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState$None;", "Lcom/wispr/payment/wordlimit/WordLimitState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class None implements WordLimitState {
        public static final None INSTANCE = new None();

        private None() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return -926897463;
        }

        public String toString() {
            return "None";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState$Unknown;", "Lcom/wispr/payment/wordlimit/WordLimitState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unknown implements WordLimitState {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unknown);
        }

        public int hashCode() {
            return 1028963097;
        }

        public String toString() {
            return "Unknown";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/payment/wordlimit/WordLimitState$Warning;", "Lcom/wispr/payment/wordlimit/WordLimitState;", "wordsUsed", "", "wordsRemaining", "<init>", "(II)V", "getWordsUsed", "()I", "getWordsRemaining", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Warning implements WordLimitState {
        private final int wordsRemaining;
        private final int wordsUsed;

        public Warning(int i, int i2) {
            this.wordsUsed = i;
            this.wordsRemaining = i2;
        }

        public static /* synthetic */ Warning copy$default(Warning warning, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = warning.wordsUsed;
            }
            if ((i3 & 2) != 0) {
                i2 = warning.wordsRemaining;
            }
            return warning.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        public final Warning copy(int wordsUsed, int wordsRemaining) {
            return new Warning(wordsUsed, wordsRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Warning)) {
                return false;
            }
            Warning warning = (Warning) other;
            return this.wordsUsed == warning.wordsUsed && this.wordsRemaining == warning.wordsRemaining;
        }

        public final int getWordsRemaining() {
            return this.wordsRemaining;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return Integer.hashCode(this.wordsRemaining) + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return sx2.m19183o("Warning(wordsUsed=", this.wordsUsed, this.wordsRemaining, ", wordsRemaining=", ")");
        }
    }
}
