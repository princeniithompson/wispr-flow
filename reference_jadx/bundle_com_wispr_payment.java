
// ===== FILE: com/wispr/payment/MonetizationGate.java =====
package com.wispr.payment;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fÊ\u0001\u0002\b\u000f¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/payment/MonetizationGate;", "", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;)V", "Ljavax/inject/Inject;", "isEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "isEnabled", "()Z", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MonetizationGate {
    public static final String VARIANT_CONTROL = "control";
    public static final String VARIANT_TEST = "test";
    private final StateFlow<Boolean> isEnabledFlow;

    public MonetizationGate(FeatureFlagStateHolder featureFlagStateHolder) {
        featureFlagStateHolder.getClass();
        this.isEnabledFlow = new VariantIsTestStateFlow(featureFlagStateHolder.variantFlow(RemoteConfigKeys.AndroidMonetization.getKey()));
    }

    public final boolean isEnabled() {
        return ((Boolean) this.isEnabledFlow.getValue()).booleanValue();
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }
}

// ===== FILE: com/wispr/payment/MonetizationGate_Factory.java =====
package com.wispr.payment;

import com.wispr.analytics.FeatureFlagStateHolder;
import p000.xw4;

/* loaded from: classes2.dex */
public final class MonetizationGate_Factory implements xw4 {
    private final xw4 featureFlagStateHolderProvider;

    private MonetizationGate_Factory(xw4 xw4Var) {
        this.featureFlagStateHolderProvider = xw4Var;
    }

    public static MonetizationGate_Factory create(xw4 xw4Var) {
        return new MonetizationGate_Factory(xw4Var);
    }

    public static MonetizationGate newInstance(FeatureFlagStateHolder featureFlagStateHolder) {
        return new MonetizationGate(featureFlagStateHolder);
    }

    @Override // p000.yw4
    public MonetizationGate get() {
        return newInstance((FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get());
    }
}

// ===== FILE: com/wispr/payment/VariantIsTestStateFlow$collect$$inlined$map$1.java =====
package com.wispr.payment;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class VariantIsTestStateFlow$collect$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.payment.VariantIsTestStateFlow$collect$$inlined$map$1", m19201f = "MonetizationGate.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.payment.VariantIsTestStateFlow$collect$$inlined$map$1$1 */
    public static final class C19281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19281(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VariantIsTestStateFlow$collect$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.payment.VariantIsTestStateFlow$collect$$inlined$map$1$2 */
    public static final class C19292<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.payment.VariantIsTestStateFlow$collect$$inlined$map$1$2", m19201f = "MonetizationGate.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.payment.VariantIsTestStateFlow$collect$$inlined$map$1$2$1, reason: invalid class name */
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
                return C19292.this.emit(null, this);
            }
        }

        public C19292(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(Intrinsics.m14858c((String) obj, "test"));
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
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
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public VariantIsTestStateFlow$collect$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C19281 c19281;
        int i;
        if (nv0Var instanceof C19281) {
            c19281 = (C19281) nv0Var;
            int i2 = c19281.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19281.label = i2 - Integer.MIN_VALUE;
                Object obj = c19281.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c19281.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C19292 c19292 = new C19292(flowCollector);
                    c19281.L$0 = null;
                    c19281.L$1 = null;
                    c19281.L$2 = null;
                    c19281.label = 1;
                    if (flow.collect(c19292, c19281) == coroutineSingletons) {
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
        c19281 = new C19281(nv0Var);
        Object obj2 = c19281.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c19281.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/payment/VariantIsTestStateFlow$collect$1.java =====
package com.wispr.payment;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.VariantIsTestStateFlow", m19201f = "MonetizationGate.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ARMENIAN_VALUE}, m19203m = "collect", m19204v = 2)
/* loaded from: classes2.dex */
public final class VariantIsTestStateFlow$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VariantIsTestStateFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariantIsTestStateFlow$collect$1(VariantIsTestStateFlow variantIsTestStateFlow, nv0<? super VariantIsTestStateFlow$collect$1> nv0Var) {
        super(nv0Var);
        this.this$0 = variantIsTestStateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}

// ===== FILE: com/wispr/payment/VariantIsTestStateFlow.java =====
package com.wispr.payment;

import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/payment/VariantIsTestStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "source", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;)V", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/StateFlow;", "getValue", "()Ljava/lang/Boolean;", "value", "", "getReplayCache", "()Ljava/util/List;", "replayCache", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final class VariantIsTestStateFlow implements StateFlow<Boolean> {
    private final StateFlow<String> source;

    public VariantIsTestStateFlow(StateFlow<String> stateFlow) {
        stateFlow.getClass();
        this.source = stateFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector<? super Boolean> flowCollector, nv0<?> nv0Var) {
        VariantIsTestStateFlow$collect$1 variantIsTestStateFlow$collect$1;
        int i;
        if (nv0Var instanceof VariantIsTestStateFlow$collect$1) {
            variantIsTestStateFlow$collect$1 = (VariantIsTestStateFlow$collect$1) nv0Var;
            int i2 = variantIsTestStateFlow$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                variantIsTestStateFlow$collect$1.label = i2 - Integer.MIN_VALUE;
                Object obj = variantIsTestStateFlow$collect$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = variantIsTestStateFlow$collect$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow m15468k = FlowKt.m15468k(new VariantIsTestStateFlow$collect$$inlined$map$1(this.source));
                    variantIsTestStateFlow$collect$1.L$0 = null;
                    variantIsTestStateFlow$collect$1.label = 1;
                    if (m15468k.collect(flowCollector, variantIsTestStateFlow$collect$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                ra0.m18551p("unreachable: a StateFlow never completes");
                return null;
            }
        }
        variantIsTestStateFlow$collect$1 = new VariantIsTestStateFlow$collect$1(this, nv0Var);
        Object obj2 = variantIsTestStateFlow$collect$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = variantIsTestStateFlow$collect$1.label;
        if (i != 0) {
        }
        ra0.m18551p("unreachable: a StateFlow never completes");
        return null;
    }

    @Override // kotlinx.coroutines.flow.SharedFlow
    public List<Boolean> getReplayCache() {
        return C3245a.m14794c(getValue());
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public Boolean getValue() {
        return Boolean.valueOf(Intrinsics.m14858c(this.source.getValue(), "test"));
    }
}
