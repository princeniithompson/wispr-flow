
// ===== FILE: com/wispr/data/retention/LocalDataPolicy.java =====
package com.wispr.data.retention;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataPolicy;", "", "wireValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWireValue", "()Ljava/lang/String;", "StoreNormally", "DeleteAfter24h", "NeverStore", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDataPolicy {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ LocalDataPolicy[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String wireValue;
    public static final LocalDataPolicy StoreNormally = new LocalDataPolicy("StoreNormally", 0, "store_normally");
    public static final LocalDataPolicy DeleteAfter24h = new LocalDataPolicy("DeleteAfter24h", 1, "delete_after_24h");
    public static final LocalDataPolicy NeverStore = new LocalDataPolicy("NeverStore", 2, "never_store");

    private static final /* synthetic */ LocalDataPolicy[] $values() {
        return new LocalDataPolicy[]{StoreNormally, DeleteAfter24h, NeverStore};
    }

    static {
        LocalDataPolicy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private LocalDataPolicy(String str, int i, String str2) {
        this.wireValue = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static LocalDataPolicy valueOf(String str) {
        return (LocalDataPolicy) Enum.valueOf(LocalDataPolicy.class, str);
    }

    public static LocalDataPolicy[] values() {
        return (LocalDataPolicy[]) $VALUES.clone();
    }

    public final String getWireValue() {
        return this.wireValue;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataPolicy$Companion;", "", "<init>", "()V", "fromWire", "Lcom/wispr/data/retention/LocalDataPolicy;", "value", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalDataPolicy fromWire(String value) {
            Object obj;
            Iterator<E> it = LocalDataPolicy.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((LocalDataPolicy) obj).getWireValue(), value)) {
                    break;
                }
            }
            LocalDataPolicy localDataPolicy = (LocalDataPolicy) obj;
            return localDataPolicy == null ? LocalDataPolicy.StoreNormally : localDataPolicy;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataPolicyResolution.java =====
package com.wispr.data.retention;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataPolicyResolution;", "", "<init>", "()V", "restrictiveness", "", "Lcom/wispr/data/retention/LocalDataPolicy;", "", "stricterOf", "a", "b", "isMoreRestrictive", "", "target", "current", "availablePolicies", "", "floor", "isLockedByOrg", "parseEnterpriseFloor", "value", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDataPolicyResolution {
    public static final LocalDataPolicyResolution INSTANCE = new LocalDataPolicyResolution();
    private static final Map<LocalDataPolicy, Integer> restrictiveness = C3248c.m14838f(new Pair(LocalDataPolicy.StoreNormally, 0), new Pair(LocalDataPolicy.DeleteAfter24h, 1), new Pair(LocalDataPolicy.NeverStore, 2));

    private LocalDataPolicyResolution() {
    }

    public final List<LocalDataPolicy> availablePolicies(LocalDataPolicy floor) {
        floor.getClass();
        int intValue = ((Number) C3248c.m14836d(restrictiveness, floor)).intValue();
        qm1 entries = LocalDataPolicy.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((Number) C3248c.m14836d(restrictiveness, (LocalDataPolicy) obj)).intValue() >= intValue) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean isLockedByOrg(LocalDataPolicy floor) {
        floor.getClass();
        return floor == LocalDataPolicy.NeverStore;
    }

    public final boolean isMoreRestrictive(LocalDataPolicy target, LocalDataPolicy current) {
        target.getClass();
        current.getClass();
        Map<LocalDataPolicy, Integer> map = restrictiveness;
        return ((Number) C3248c.m14836d(map, target)).intValue() > ((Number) C3248c.m14836d(map, current)).intValue();
    }

    public final LocalDataPolicy parseEnterpriseFloor(Object value) {
        return value instanceof String ? LocalDataPolicy.INSTANCE.fromWire((String) value) : Intrinsics.m14858c(value, Boolean.TRUE) ? LocalDataPolicy.DeleteAfter24h : (Intrinsics.m14858c(value, Boolean.FALSE) || value == null) ? LocalDataPolicy.StoreNormally : LocalDataPolicy.StoreNormally;
    }

    public final LocalDataPolicy stricterOf(LocalDataPolicy a, LocalDataPolicy b) {
        a.getClass();
        b.getClass();
        Map<LocalDataPolicy, Integer> map = restrictiveness;
        return ((Number) C3248c.m14836d(map, a)).intValue() >= ((Number) C3248c.m14836d(map, b)).intValue() ? a : b;
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionGate$isEnabledFlow$1.java =====
package com.wispr.data.retention;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "", "<unused var>", "", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionGate$isEnabledFlow$1", m19201f = "LocalDataRetentionGate.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionGate$isEnabledFlow$1 extends SuspendLambda implements u52 {
    int label;
    final /* synthetic */ LocalDataRetentionGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionGate$isEnabledFlow$1(LocalDataRetentionGate localDataRetentionGate, nv0<? super LocalDataRetentionGate$isEnabledFlow$1> nv0Var) {
        super(3, nv0Var);
        this.this$0 = localDataRetentionGate;
    }

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((String) obj, ((Number) obj2).intValue(), (nv0<? super Boolean>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label == 0) {
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(this.this$0.exposureResolver.peek().isTest());
        }
        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    public final Object invoke(String str, int i, nv0<? super Boolean> nv0Var) {
        return new LocalDataRetentionGate$isEnabledFlow$1(this.this$0, nv0Var).invokeSuspend(Unit.f27308a);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionGate.java =====
package com.wispr.data.retention;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.shared.analytics.RemoteConfigKeys;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\u0002\b\u001b¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataRetentionGate;", "", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "exposureResolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "variantFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getVariantFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "isEnabledFlow", "", "isEnabled", "()Z", "exposeOnSettingsShown", "", "invalidate", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDataRetentionGate {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long STOP_TIMEOUT_MS = 5000;
    private final MultivariateArmResolver exposureResolver;
    private final StateFlow<Boolean> isEnabledFlow;
    private final CoroutineScope scope;
    private final StateFlow<String> variantFlow;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionGate$1", m19201f = "LocalDataRetentionGate.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_OCCITAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.retention.LocalDataRetentionGate$1 */
    public static final class C17911 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C17911(nv0<? super C17911> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return LocalDataRetentionGate.this.new C17911(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17911) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<String> variantFlow = LocalDataRetentionGate.this.getVariantFlow();
                final LocalDataRetentionGate localDataRetentionGate = LocalDataRetentionGate.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.retention.LocalDataRetentionGate.1.1
                    public final Object emit(String str, nv0<? super Unit> nv0Var) {
                        if (str == null) {
                            LocalDataRetentionGate.this.exposureResolver.invalidate();
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((String) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (variantFlow.collect(flowCollector, this) == coroutineSingletons) {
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

    public LocalDataRetentionGate(FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor) {
        featureFlagStateHolder.getClass();
        analyticsInteractor.getClass();
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.scope = m15287a;
        RemoteConfigKeys remoteConfigKeys = RemoteConfigKeys.AndroidLocalDataRetention;
        MultivariateArmResolver multivariateArmResolver = new MultivariateArmResolver(remoteConfigKeys.getKey(), analyticsInteractor, null, null, 12, null);
        this.exposureResolver = multivariateArmResolver;
        StateFlow<String> variantFlow = featureFlagStateHolder.variantFlow(remoteConfigKeys.getKey());
        this.variantFlow = variantFlow;
        this.isEnabledFlow = FlowKt.m15455G(FlowKt.m15480w(variantFlow, FeatureFlagsState.INSTANCE.getLoadSignal(), new LocalDataRetentionGate$isEnabledFlow$1(this, null)), m15287a, SharingStarted.Companion.m15515a(2), Boolean.valueOf(multivariateArmResolver.peek().isTest()));
        BuildersKt.m15240d(m15287a, null, null, new C17911(null), 3);
    }

    public final void exposeOnSettingsShown() {
        this.exposureResolver.resolve();
    }

    public final StateFlow<String> getVariantFlow() {
        return this.variantFlow;
    }

    public final void invalidate() {
        this.exposureResolver.invalidate();
    }

    public final boolean isEnabled() {
        return this.exposureResolver.peek().isTest();
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }

    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataRetentionGate$Companion;", "", "<init>", "()V", "STOP_TIMEOUT_MS", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionGate_Factory.java =====
package com.wispr.data.retention;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LocalDataRetentionGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 featureFlagStateHolderProvider;

    private LocalDataRetentionGate_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.featureFlagStateHolderProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static LocalDataRetentionGate_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new LocalDataRetentionGate_Factory(xw4Var, xw4Var2);
    }

    public static LocalDataRetentionGate newInstance(FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor) {
        return new LocalDataRetentionGate(featureFlagStateHolder, analyticsInteractor);
    }

    @Override // p000.yw4
    public LocalDataRetentionGate get() {
        return newInstance((FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$clock$1.java =====
package com.wispr.data.retention;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class LocalDataRetentionRepository$clock$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final LocalDataRetentionRepository$clock$1 INSTANCE = new LocalDataRetentionRepository$clock$1();

    public LocalDataRetentionRepository$clock$1() {
        super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$effectivePolicyFlow$1.java =====
package com.wispr.data.retention;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/retention/LocalDataPolicy;", "userPolicy", "floor"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$effectivePolicyFlow$1", m19201f = "LocalDataRetentionRepository.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$effectivePolicyFlow$1 extends SuspendLambda implements u52 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public LocalDataRetentionRepository$effectivePolicyFlow$1(nv0<? super LocalDataRetentionRepository$effectivePolicyFlow$1> nv0Var) {
        super(3, nv0Var);
    }

    @Override // p000.u52
    public final Object invoke(LocalDataPolicy localDataPolicy, LocalDataPolicy localDataPolicy2, nv0<? super LocalDataPolicy> nv0Var) {
        LocalDataRetentionRepository$effectivePolicyFlow$1 localDataRetentionRepository$effectivePolicyFlow$1 = new LocalDataRetentionRepository$effectivePolicyFlow$1(nv0Var);
        localDataRetentionRepository$effectivePolicyFlow$1.L$0 = localDataPolicy;
        localDataRetentionRepository$effectivePolicyFlow$1.L$1 = localDataPolicy2;
        return localDataRetentionRepository$effectivePolicyFlow$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalDataPolicy localDataPolicy = (LocalDataPolicy) this.L$0;
        LocalDataPolicy localDataPolicy2 = (LocalDataPolicy) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label == 0) {
            AbstractC3244b.m14748b(obj);
            return LocalDataPolicyResolution.INSTANCE.stricterOf(localDataPolicy, localDataPolicy2);
        }
        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$enforce$1.java =====
package com.wispr.data.retention;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository", m19201f = "LocalDataRetentionRepository.kt", m19202l = {157, 164, 172, 176, 183, 187}, m19203m = "enforce", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$enforce$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$enforce$1(LocalDataRetentionRepository localDataRetentionRepository, nv0<? super LocalDataRetentionRepository$enforce$1> nv0Var) {
        super(nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.enforce(null, null, this);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$enforceForCurrentAccount$1.java =====
package com.wispr.data.retention;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository", m19201f = "LocalDataRetentionRepository.kt", m19202l = {203, 204, 204}, m19203m = "enforceForCurrentAccount", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$enforceForCurrentAccount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$enforceForCurrentAccount$1(LocalDataRetentionRepository localDataRetentionRepository, nv0<? super LocalDataRetentionRepository$enforceForCurrentAccount$1> nv0Var) {
        super(nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.enforceForCurrentAccount(this);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$isEnforceableForAccount$1.java =====
package com.wispr.data.retention;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository", m19201f = "LocalDataRetentionRepository.kt", m19202l = {218}, m19203m = "isEnforceableForAccount", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$isEnforceableForAccount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$isEnforceableForAccount$1(LocalDataRetentionRepository localDataRetentionRepository, nv0<? super LocalDataRetentionRepository$isEnforceableForAccount$1> nv0Var) {
        super(nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object isEnforceableForAccount;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        isEnforceableForAccount = this.this$0.isEnforceableForAccount(null, this);
        return isEnforceableForAccount;
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1.java =====
package com.wispr.data.retention;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository", m19201f = "LocalDataRetentionRepository.kt", m19202l = {262, 263, 264}, m19203m = "maybeSyncPolicyAfterDictation", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1(LocalDataRetentionRepository localDataRetentionRepository, nv0<? super LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1> nv0Var) {
        super(nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.maybeSyncPolicyAfterDictation(this);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$setUserPolicy$1.java =====
package com.wispr.data.retention;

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
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$setUserPolicy$1", m19201f = "LocalDataRetentionRepository.kt", m19202l = {233}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$setUserPolicy$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ String $expectedAccountId;
    final /* synthetic */ LocalDataPolicy $policy;
    int label;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$setUserPolicy$1(LocalDataRetentionRepository localDataRetentionRepository, LocalDataPolicy localDataPolicy, String str, nv0<? super LocalDataRetentionRepository$setUserPolicy$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = localDataRetentionRepository;
        this.$policy = localDataPolicy;
        this.$expectedAccountId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LocalDataRetentionRepository$setUserPolicy$1(this.this$0, this.$policy, this.$expectedAccountId, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((LocalDataRetentionRepository$setUserPolicy$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            LocalDataRetentionRepository localDataRetentionRepository = this.this$0;
            LocalDataPolicy localDataPolicy = this.$policy;
            String str = this.$expectedAccountId;
            this.label = 1;
            if (localDataRetentionRepository.enforce(localDataPolicy, str, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$special$$inlined$flatMapLatest$1.java =====
package com.wispr.data.retention;

import com.wispr.data.enterprise.EnterpriseRepository;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m14736d2 = {"R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "<anonymous>"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$flatMapLatest$1", m19201f = "LocalDataRetentionRepository.kt", m19202l = {189}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$special$$inlined$flatMapLatest$1 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$special$$inlined$flatMapLatest$1(nv0 nv0Var, LocalDataRetentionRepository localDataRetentionRepository) {
        super(3, nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    public final Object invoke(FlowCollector<? super LocalDataPolicy> flowCollector, Boolean bool, nv0<? super Unit> nv0Var) {
        LocalDataRetentionRepository$special$$inlined$flatMapLatest$1 localDataRetentionRepository$special$$inlined$flatMapLatest$1 = new LocalDataRetentionRepository$special$$inlined$flatMapLatest$1(nv0Var, this.this$0);
        localDataRetentionRepository$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        localDataRetentionRepository$special$$inlined$flatMapLatest$1.L$1 = bool;
        return localDataRetentionRepository$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        EnterpriseRepository enterpriseRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            if (((Boolean) this.L$1).booleanValue()) {
                enterpriseRepository = this.this$0.enterpriseRepository;
                flow = enterpriseRepository.getLocalDataFloorFlow();
            } else {
                LocalDataPolicy localDataPolicy = LocalDataPolicy.StoreNormally;
                FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2();
                flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2.f28777d = localDataPolicy;
                VarHandle.storeStoreFence();
                flow = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.m15473p(flowCollector, flow, this) == coroutineSingletons) {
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

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector<? super LocalDataPolicy>) obj, (Boolean) obj2, (nv0<? super Unit>) obj3);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$special$$inlined$flatMapLatest$2.java =====
package com.wispr.data.retention;

import com.wispr.data.enterprise.EnterpriseRepository;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m14736d2 = {"R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "<anonymous>"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$flatMapLatest$2", m19201f = "LocalDataRetentionRepository.kt", m19202l = {189}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$special$$inlined$flatMapLatest$2 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ LocalDataRetentionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalDataRetentionRepository$special$$inlined$flatMapLatest$2(nv0 nv0Var, LocalDataRetentionRepository localDataRetentionRepository) {
        super(3, nv0Var);
        this.this$0 = localDataRetentionRepository;
    }

    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Boolean bool, nv0<? super Unit> nv0Var) {
        LocalDataRetentionRepository$special$$inlined$flatMapLatest$2 localDataRetentionRepository$special$$inlined$flatMapLatest$2 = new LocalDataRetentionRepository$special$$inlined$flatMapLatest$2(nv0Var, this.this$0);
        localDataRetentionRepository$special$$inlined$flatMapLatest$2.L$0 = flowCollector;
        localDataRetentionRepository$special$$inlined$flatMapLatest$2.L$1 = bool;
        return localDataRetentionRepository$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        EnterpriseRepository enterpriseRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            if (((Boolean) this.L$1).booleanValue()) {
                enterpriseRepository = this.this$0.enterpriseRepository;
                flow = enterpriseRepository.getLocalDataFloorResolvedFlow();
            } else {
                Boolean bool = Boolean.TRUE;
                FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2();
                flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2.f28777d = bool;
                VarHandle.storeStoreFence();
                flow = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.m15473p(flowCollector, flow, this) == coroutineSingletons) {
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

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector<? super Boolean>) obj, (Boolean) obj2, (nv0<? super Unit>) obj3);
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$special$$inlined$map$1.java =====
package com.wispr.data.retention;

import java.util.List;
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
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$special$$inlined$map$1 implements Flow<List<? extends LocalDataPolicy>> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$1", m19201f = "LocalDataRetentionRepository.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$1$1 */
    public static final class C17921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17921(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocalDataRetentionRepository$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$1$2 */
    public static final class C17932<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$1$2", m19201f = "LocalDataRetentionRepository.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return C17932.this.emit(null, this);
            }
        }

        public C17932(FlowCollector flowCollector) {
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
                        List<LocalDataPolicy> availablePolicies = LocalDataPolicyResolution.INSTANCE.availablePolicies((LocalDataPolicy) obj);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(availablePolicies, anonymousClass1) == coroutineSingletons) {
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

    public LocalDataRetentionRepository$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C17921 c17921;
        int i;
        if (nv0Var instanceof C17921) {
            c17921 = (C17921) nv0Var;
            int i2 = c17921.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c17921.label = i2 - Integer.MIN_VALUE;
                Object obj = c17921.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c17921.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C17932 c17932 = new C17932(flowCollector);
                    c17921.L$0 = null;
                    c17921.L$1 = null;
                    c17921.L$2 = null;
                    c17921.label = 1;
                    if (flow.collect(c17932, c17921) == coroutineSingletons) {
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
        c17921 = new C17921(nv0Var);
        Object obj2 = c17921.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c17921.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository$special$$inlined$map$2.java =====
package com.wispr.data.retention;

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
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository$special$$inlined$map$2 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$2", m19201f = "LocalDataRetentionRepository.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$2$1 */
    public static final class C17941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17941(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocalDataRetentionRepository$special$$inlined$map$2.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$2$2 */
    public static final class C17952<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$2$2", m19201f = "LocalDataRetentionRepository.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.data.retention.LocalDataRetentionRepository$special$$inlined$map$2$2$1, reason: invalid class name */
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
                return C17952.this.emit(null, this);
            }
        }

        public C17952(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(LocalDataPolicyResolution.INSTANCE.isLockedByOrg((LocalDataPolicy) obj));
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

    public LocalDataRetentionRepository$special$$inlined$map$2(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C17941 c17941;
        int i;
        if (nv0Var instanceof C17941) {
            c17941 = (C17941) nv0Var;
            int i2 = c17941.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c17941.label = i2 - Integer.MIN_VALUE;
                Object obj = c17941.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c17941.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C17952 c17952 = new C17952(flowCollector);
                    c17941.L$0 = null;
                    c17941.L$1 = null;
                    c17941.L$2 = null;
                    c17941.label = 1;
                    if (flow.collect(c17952, c17941) == coroutineSingletons) {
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
        c17941 = new C17941(nv0Var);
        Object obj2 = c17941.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c17941.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository.java =====
package com.wispr.data.retention;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u0010038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e038\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u00106R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0016038\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u00105\u0012\u0004\b:\u0010\u0015R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0016038\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u00106R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160=038\u0006¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\b?\u00106R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0010038\u0006¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\b@\u00106R#\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0010038\u0006¢\u0006\u0012\n\u0004\bA\u00105\u0012\u0004\bC\u0010\u0015\u001a\u0004\bB\u00106¨\u0006E"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataRetentionRepository;", "", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "enterpriseRepository", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/data/retention/LocalDataRetentionGate;", "gate", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/data/preferences/UserPreferencesRepository;Lcom/wispr/data/enterprise/EnterpriseRepository;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/data/retention/LocalDataRetentionGate;Lcom/wispr/auth/AuthenticatorRepository;)V", "", "expectedAccountId", "", "isEnforceableForAccount", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "exposeOnSettingsShown", "()V", "Lcom/wispr/data/retention/LocalDataPolicy;", "userPolicy", "enforce", "(Lcom/wispr/data/retention/LocalDataPolicy;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "enforceForCurrentAccount", "(Lnv0;)Ljava/lang/Object;", "policy", "setUserPolicy", "(Lcom/wispr/data/retention/LocalDataPolicy;)V", "maybeSyncPolicyAfterDictation", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/data/retention/LocalDataRetentionGate;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function0;", "", "clock", "Lkotlin/jvm/functions/Function0;", "getClock$Flow_App_shared", "()Lkotlin/jvm/functions/Function0;", "setClock$Flow_App_shared", "(Lkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/atomic/AtomicLong;", "lastPolicySyncCheckAtMs", "Ljava/util/concurrent/atomic/AtomicLong;", "Lkotlinx/coroutines/flow/StateFlow;", "isEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "variantFlow", "getVariantFlow", "gatedFloorFlow", "getGatedFloorFlow$annotations", "effectivePolicyFlow", "getEffectivePolicyFlow", "", "availablePoliciesFlow", "getAvailablePoliciesFlow", "isOrgLockedFlow", "floorResolvedFlow", "getFloorResolvedFlow", "getFloorResolvedFlow$annotations", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long POLICY_SYNC_MIN_INTERVAL_MS = 300000;

    @Deprecated
    public static final long RETENTION_WINDOW_MS = 86400000;

    @Deprecated
    public static final long STOP_TIMEOUT_MS = 5000;
    private final AuthenticatorRepository authenticatorRepository;
    private final StateFlow<List<LocalDataPolicy>> availablePoliciesFlow;
    private Function0<Long> clock;
    private final StateFlow<LocalDataPolicy> effectivePolicyFlow;
    private final EnterpriseRepository enterpriseRepository;
    private final StateFlow<Boolean> floorResolvedFlow;
    private final LocalDataRetentionGate gate;
    private final StateFlow<LocalDataPolicy> gatedFloorFlow;
    private final StateFlow<Boolean> isEnabledFlow;
    private final StateFlow<Boolean> isOrgLockedFlow;
    private final AtomicLong lastPolicySyncCheckAtMs;
    private final CoroutineScope scope;
    private final TranscribeRepository transcribeRepository;
    private final UserPreferencesRepository userPreferencesRepository;
    private final StateFlow<String> variantFlow;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocalDataPolicy.values().length];
            try {
                iArr[LocalDataPolicy.StoreNormally.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocalDataPolicy.DeleteAfter24h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocalDataPolicy.NeverStore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LocalDataRetentionRepository(UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository, TranscribeRepository transcribeRepository, LocalDataRetentionGate localDataRetentionGate, AuthenticatorRepository authenticatorRepository) {
        userPreferencesRepository.getClass();
        enterpriseRepository.getClass();
        transcribeRepository.getClass();
        localDataRetentionGate.getClass();
        authenticatorRepository.getClass();
        this.userPreferencesRepository = userPreferencesRepository;
        this.enterpriseRepository = enterpriseRepository;
        this.transcribeRepository = transcribeRepository;
        this.gate = localDataRetentionGate;
        this.authenticatorRepository = authenticatorRepository;
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.scope = m15287a;
        this.clock = LocalDataRetentionRepository$clock$1.INSTANCE;
        this.lastPolicySyncCheckAtMs = new AtomicLong(0L);
        this.isEnabledFlow = localDataRetentionGate.isEnabledFlow();
        this.variantFlow = localDataRetentionGate.getVariantFlow();
        StateFlow<LocalDataPolicy> m15455G = FlowKt.m15455G(FlowKt.m15457I(localDataRetentionGate.isEnabledFlow(), new LocalDataRetentionRepository$special$$inlined$flatMapLatest$1(null, this)), m15287a, SharingStarted.Companion.m15515a(2), LocalDataPolicy.StoreNormally);
        this.gatedFloorFlow = m15455G;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(userPreferencesRepository.getLocalDataPolicy(), m15455G, new LocalDataRetentionRepository$effectivePolicyFlow$1(null));
        SharingStarted m15515a = SharingStarted.Companion.m15515a(2);
        LocalDataPolicyResolution localDataPolicyResolution = LocalDataPolicyResolution.INSTANCE;
        this.effectivePolicyFlow = FlowKt.m15455G(m15480w, m15287a, m15515a, localDataPolicyResolution.stricterOf((LocalDataPolicy) userPreferencesRepository.getLocalDataPolicy().getValue(), (LocalDataPolicy) m15455G.getValue()));
        this.availablePoliciesFlow = FlowKt.m15455G(new LocalDataRetentionRepository$special$$inlined$map$1(m15455G), m15287a, SharingStarted.Companion.m15515a(2), localDataPolicyResolution.availablePolicies((LocalDataPolicy) m15455G.getValue()));
        this.isOrgLockedFlow = FlowKt.m15455G(new LocalDataRetentionRepository$special$$inlined$map$2(m15455G), m15287a, SharingStarted.Companion.m15515a(2), Boolean.valueOf(localDataPolicyResolution.isLockedByOrg((LocalDataPolicy) m15455G.getValue())));
        this.floorResolvedFlow = FlowKt.m15455G(FlowKt.m15457I(localDataRetentionGate.isEnabledFlow(), new LocalDataRetentionRepository$special$$inlined$flatMapLatest$2(null, this)), m15287a, SharingStarted.Companion.m15515a(2), Boolean.FALSE);
    }

    public static /* synthetic */ Object enforce$default(LocalDataRetentionRepository localDataRetentionRepository, LocalDataPolicy localDataPolicy, String str, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            localDataPolicy = (LocalDataPolicy) localDataRetentionRepository.userPreferencesRepository.getLocalDataPolicy().getValue();
        }
        return localDataRetentionRepository.enforce(localDataPolicy, str, nv0Var);
    }

    public static /* synthetic */ void getFloorResolvedFlow$annotations() {
    }

    private static /* synthetic */ void getGatedFloorFlow$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isEnforceableForAccount(String str, nv0<? super Boolean> nv0Var) {
        LocalDataRetentionRepository$isEnforceableForAccount$1 localDataRetentionRepository$isEnforceableForAccount$1;
        int i;
        if (nv0Var instanceof LocalDataRetentionRepository$isEnforceableForAccount$1) {
            localDataRetentionRepository$isEnforceableForAccount$1 = (LocalDataRetentionRepository$isEnforceableForAccount$1) nv0Var;
            int i2 = localDataRetentionRepository$isEnforceableForAccount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                localDataRetentionRepository$isEnforceableForAccount$1.label = i2 - Integer.MIN_VALUE;
                Object obj = localDataRetentionRepository$isEnforceableForAccount$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = localDataRetentionRepository$isEnforceableForAccount$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    AuthenticatorRepository authenticatorRepository = this.authenticatorRepository;
                    localDataRetentionRepository$isEnforceableForAccount$1.L$0 = str;
                    localDataRetentionRepository$isEnforceableForAccount$1.label = 1;
                    obj = authenticatorRepository.m5143r0(localDataRetentionRepository$isEnforceableForAccount$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) localDataRetentionRepository$isEnforceableForAccount$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                String str2 = (String) obj;
                return Boolean.valueOf(str == null && str2 != null && str.equals(str2));
            }
        }
        localDataRetentionRepository$isEnforceableForAccount$1 = new LocalDataRetentionRepository$isEnforceableForAccount$1(this, nv0Var);
        Object obj2 = localDataRetentionRepository$isEnforceableForAccount$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = localDataRetentionRepository$isEnforceableForAccount$1.label;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        return Boolean.valueOf(str == null && str22 != null && str.equals(str22));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|68|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x014e, code lost:
    
        if (r11.deleteTranscriptionsOlderThan(r12, r0) == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x009b, code lost:
    
        if (r13 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015d, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015e, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x003d, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0151, code lost:
    
        com.wispr.util.FlowLoggerKt.loge(com.wispr.util.KotlinExtensionKt.tag(r10), "Local data retention enforcement failed", (java.lang.Throwable) r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0105 A[Catch: Exception -> 0x003d, CancellationException -> 0x015d, TryCatch #2 {CancellationException -> 0x015d, Exception -> 0x003d, blocks: (B:13:0x0038, B:17:0x004c, B:18:0x00fd, B:20:0x0105, B:22:0x0111, B:26:0x011f, B:30:0x0131, B:31:0x0136, B:32:0x0137, B:35:0x005d, B:36:0x00ee, B:40:0x0072, B:41:0x00cd, B:43:0x00d7, B:45:0x00da, B:54:0x00b3), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0111 A[Catch: Exception -> 0x003d, CancellationException -> 0x015d, TryCatch #2 {CancellationException -> 0x015d, Exception -> 0x003d, blocks: (B:13:0x0038, B:17:0x004c, B:18:0x00fd, B:20:0x0105, B:22:0x0111, B:26:0x011f, B:30:0x0131, B:31:0x0136, B:32:0x0137, B:35:0x005d, B:36:0x00ee, B:40:0x0072, B:41:0x00cd, B:43:0x00d7, B:45:0x00da, B:54:0x00b3), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7 A[Catch: Exception -> 0x003d, CancellationException -> 0x015d, TryCatch #2 {CancellationException -> 0x015d, Exception -> 0x003d, blocks: (B:13:0x0038, B:17:0x004c, B:18:0x00fd, B:20:0x0105, B:22:0x0111, B:26:0x011f, B:30:0x0131, B:31:0x0136, B:32:0x0137, B:35:0x005d, B:36:0x00ee, B:40:0x0072, B:41:0x00cd, B:43:0x00d7, B:45:0x00da, B:54:0x00b3), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da A[Catch: Exception -> 0x003d, CancellationException -> 0x015d, TryCatch #2 {CancellationException -> 0x015d, Exception -> 0x003d, blocks: (B:13:0x0038, B:17:0x004c, B:18:0x00fd, B:20:0x0105, B:22:0x0111, B:26:0x011f, B:30:0x0131, B:31:0x0136, B:32:0x0137, B:35:0x005d, B:36:0x00ee, B:40:0x0072, B:41:0x00cd, B:43:0x00d7, B:45:0x00da, B:54:0x00b3), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object enforce(LocalDataPolicy localDataPolicy, String str, nv0<? super Unit> nv0Var) {
        LocalDataRetentionRepository$enforce$1 localDataRetentionRepository$enforce$1;
        String str2;
        LocalDataPolicyResolution localDataPolicyResolution;
        LocalDataPolicy stricterOf;
        String str3;
        if (nv0Var instanceof LocalDataRetentionRepository$enforce$1) {
            localDataRetentionRepository$enforce$1 = (LocalDataRetentionRepository$enforce$1) nv0Var;
            int i = localDataRetentionRepository$enforce$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                localDataRetentionRepository$enforce$1.label = i - Integer.MIN_VALUE;
                Object obj = localDataRetentionRepository$enforce$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                switch (localDataRetentionRepository$enforce$1.label) {
                    case 0:
                        AbstractC3244b.m14748b(obj);
                        if (!this.gate.isEnabled()) {
                            return Unit.f27308a;
                        }
                        localDataRetentionRepository$enforce$1.L$0 = localDataPolicy;
                        localDataRetentionRepository$enforce$1.L$1 = str;
                        localDataRetentionRepository$enforce$1.label = 1;
                        obj = isEnforceableForAccount(str, localDataRetentionRepository$enforce$1);
                        break;
                    case 1:
                        str = (String) localDataRetentionRepository$enforce$1.L$1;
                        localDataPolicy = (LocalDataPolicy) localDataRetentionRepository$enforce$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Skipping local data retention enforce — account changed before enforce, or none is readable", (Throwable) null, 4, (Object) null);
                            return Unit.f27308a;
                        }
                        LocalDataPolicyResolution localDataPolicyResolution2 = LocalDataPolicyResolution.INSTANCE;
                        EnterpriseRepository enterpriseRepository = this.enterpriseRepository;
                        localDataRetentionRepository$enforce$1.L$0 = null;
                        localDataRetentionRepository$enforce$1.L$1 = str;
                        localDataRetentionRepository$enforce$1.L$2 = localDataPolicyResolution2;
                        localDataRetentionRepository$enforce$1.L$3 = localDataPolicy;
                        localDataRetentionRepository$enforce$1.label = 2;
                        Object localDataFloorCached = enterpriseRepository.localDataFloorCached(localDataRetentionRepository$enforce$1);
                        if (localDataFloorCached == obj2) {
                            return obj2;
                        }
                        str2 = str;
                        localDataPolicyResolution = localDataPolicyResolution2;
                        obj = localDataFloorCached;
                        stricterOf = localDataPolicyResolution.stricterOf(localDataPolicy, (LocalDataPolicy) obj);
                        if (stricterOf != LocalDataPolicy.StoreNormally) {
                            return Unit.f27308a;
                        }
                        TranscribeRepository transcribeRepository = this.transcribeRepository;
                        localDataRetentionRepository$enforce$1.L$0 = null;
                        localDataRetentionRepository$enforce$1.L$1 = str2;
                        localDataRetentionRepository$enforce$1.L$2 = stricterOf;
                        localDataRetentionRepository$enforce$1.L$3 = null;
                        localDataRetentionRepository$enforce$1.label = 3;
                        if (transcribeRepository.uploadPendingHistory(localDataRetentionRepository$enforce$1) == obj2) {
                            return obj2;
                        }
                        str3 = str2;
                        localDataRetentionRepository$enforce$1.L$0 = null;
                        localDataRetentionRepository$enforce$1.L$1 = null;
                        localDataRetentionRepository$enforce$1.L$2 = stricterOf;
                        localDataRetentionRepository$enforce$1.label = 4;
                        obj = isEnforceableForAccount(str3, localDataRetentionRepository$enforce$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                        if (!((Boolean) obj).booleanValue()) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Skipping local data retention delete — account changed during enforce, or it signed out", (Throwable) null, 4, (Object) null);
                            return Unit.f27308a;
                        }
                        int i2 = WhenMappings.$EnumSwitchMapping$0[stricterOf.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                TranscribeRepository transcribeRepository2 = this.transcribeRepository;
                                long currentTimeMillis = System.currentTimeMillis() - RETENTION_WINDOW_MS;
                                localDataRetentionRepository$enforce$1.L$0 = null;
                                localDataRetentionRepository$enforce$1.L$1 = null;
                                localDataRetentionRepository$enforce$1.L$2 = null;
                                localDataRetentionRepository$enforce$1.label = 5;
                                break;
                            } else {
                                if (i2 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                TranscribeRepository transcribeRepository3 = this.transcribeRepository;
                                localDataRetentionRepository$enforce$1.L$0 = null;
                                localDataRetentionRepository$enforce$1.L$1 = null;
                                localDataRetentionRepository$enforce$1.L$2 = null;
                                localDataRetentionRepository$enforce$1.label = 6;
                                if (transcribeRepository3.deleteAllTranscriptionHistory(true, localDataRetentionRepository$enforce$1) == obj2) {
                                }
                            }
                            return obj2;
                        }
                        return Unit.f27308a;
                    case 2:
                        localDataPolicy = (LocalDataPolicy) localDataRetentionRepository$enforce$1.L$3;
                        localDataPolicyResolution = (LocalDataPolicyResolution) localDataRetentionRepository$enforce$1.L$2;
                        str2 = (String) localDataRetentionRepository$enforce$1.L$1;
                        AbstractC3244b.m14748b(obj);
                        stricterOf = localDataPolicyResolution.stricterOf(localDataPolicy, (LocalDataPolicy) obj);
                        if (stricterOf != LocalDataPolicy.StoreNormally) {
                        }
                        break;
                    case 3:
                        stricterOf = (LocalDataPolicy) localDataRetentionRepository$enforce$1.L$2;
                        str3 = (String) localDataRetentionRepository$enforce$1.L$1;
                        AbstractC3244b.m14748b(obj);
                        localDataRetentionRepository$enforce$1.L$0 = null;
                        localDataRetentionRepository$enforce$1.L$1 = null;
                        localDataRetentionRepository$enforce$1.L$2 = stricterOf;
                        localDataRetentionRepository$enforce$1.label = 4;
                        obj = isEnforceableForAccount(str3, localDataRetentionRepository$enforce$1);
                        if (obj == obj2) {
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 4:
                        stricterOf = (LocalDataPolicy) localDataRetentionRepository$enforce$1.L$2;
                        AbstractC3244b.m14748b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 5:
                    case 6:
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    default:
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        localDataRetentionRepository$enforce$1 = new LocalDataRetentionRepository$enforce$1(this, nv0Var);
        Object obj3 = localDataRetentionRepository$enforce$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        switch (localDataRetentionRepository$enforce$1.label) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if (enforce$default(r1, null, (java.lang.String) r8, r4, 1, null) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r8 != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        if (r8.m5112O(r4) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object enforceForCurrentAccount(nv0<? super Unit> nv0Var) {
        LocalDataRetentionRepository$enforceForCurrentAccount$1 localDataRetentionRepository$enforceForCurrentAccount$1;
        int i;
        if (nv0Var instanceof LocalDataRetentionRepository$enforceForCurrentAccount$1) {
            localDataRetentionRepository$enforceForCurrentAccount$1 = (LocalDataRetentionRepository$enforceForCurrentAccount$1) nv0Var;
            int i2 = localDataRetentionRepository$enforceForCurrentAccount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                localDataRetentionRepository$enforceForCurrentAccount$1.label = i2 - Integer.MIN_VALUE;
                LocalDataRetentionRepository$enforceForCurrentAccount$1 localDataRetentionRepository$enforceForCurrentAccount$12 = localDataRetentionRepository$enforceForCurrentAccount$1;
                Object obj = localDataRetentionRepository$enforceForCurrentAccount$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = localDataRetentionRepository$enforceForCurrentAccount$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!this.gate.isEnabled()) {
                        return Unit.f27308a;
                    }
                    AuthenticatorRepository authenticatorRepository = this.authenticatorRepository;
                    localDataRetentionRepository$enforceForCurrentAccount$12.label = 1;
                } else if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = (LocalDataRetentionRepository) localDataRetentionRepository$enforceForCurrentAccount$12.L$0;
                    AbstractC3244b.m14748b(obj);
                    LocalDataRetentionRepository localDataRetentionRepository = this;
                    localDataRetentionRepository$enforceForCurrentAccount$12.L$0 = null;
                    localDataRetentionRepository$enforceForCurrentAccount$12.label = 3;
                }
                AuthenticatorRepository authenticatorRepository2 = this.authenticatorRepository;
                localDataRetentionRepository$enforceForCurrentAccount$12.L$0 = this;
                localDataRetentionRepository$enforceForCurrentAccount$12.label = 2;
                obj = authenticatorRepository2.m5143r0(localDataRetentionRepository$enforceForCurrentAccount$12);
            }
        }
        localDataRetentionRepository$enforceForCurrentAccount$1 = new LocalDataRetentionRepository$enforceForCurrentAccount$1(this, nv0Var);
        LocalDataRetentionRepository$enforceForCurrentAccount$1 localDataRetentionRepository$enforceForCurrentAccount$122 = localDataRetentionRepository$enforceForCurrentAccount$1;
        Object obj2 = localDataRetentionRepository$enforceForCurrentAccount$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = localDataRetentionRepository$enforceForCurrentAccount$122.label;
        if (i != 0) {
        }
        AuthenticatorRepository authenticatorRepository22 = this.authenticatorRepository;
        localDataRetentionRepository$enforceForCurrentAccount$122.L$0 = this;
        localDataRetentionRepository$enforceForCurrentAccount$122.label = 2;
        obj2 = authenticatorRepository22.m5143r0(localDataRetentionRepository$enforceForCurrentAccount$122);
    }

    public final void exposeOnSettingsShown() {
        this.gate.exposeOnSettingsShown();
    }

    public final StateFlow<List<LocalDataPolicy>> getAvailablePoliciesFlow() {
        return this.availablePoliciesFlow;
    }

    public final Function0<Long> getClock$Flow_App_shared() {
        return this.clock;
    }

    public final StateFlow<LocalDataPolicy> getEffectivePolicyFlow() {
        return this.effectivePolicyFlow;
    }

    public final StateFlow<Boolean> getFloorResolvedFlow() {
        return this.floorResolvedFlow;
    }

    public final StateFlow<String> getVariantFlow() {
        return this.variantFlow;
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }

    public final StateFlow<Boolean> isOrgLockedFlow() {
        return this.isOrgLockedFlow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d5, code lost:
    
        if (enforce$default(r17, null, r2, r3, 1, null) == r6) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object maybeSyncPolicyAfterDictation(nv0<? super Unit> nv0Var) {
        LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1 localDataRetentionRepository$maybeSyncPolicyAfterDictation$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        long j;
        long j2;
        String str;
        long j3;
        long j4;
        if (nv0Var instanceof LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1) {
            localDataRetentionRepository$maybeSyncPolicyAfterDictation$1 = (LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1) nv0Var;
            int i2 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                localDataRetentionRepository$maybeSyncPolicyAfterDictation$1.label = i2 - Integer.MIN_VALUE;
                LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1 localDataRetentionRepository$maybeSyncPolicyAfterDictation$12 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$1;
                obj = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!this.gate.isEnabled()) {
                        return Unit.f27308a;
                    }
                    long longValue = ((Number) this.clock.invoke()).longValue();
                    long j5 = this.lastPolicySyncCheckAtMs.get();
                    if (j5 != 0) {
                        long j6 = longValue - j5;
                        if (0 <= j6 && j6 < 300000) {
                            return Unit.f27308a;
                        }
                    }
                    if (!this.lastPolicySyncCheckAtMs.compareAndSet(j5, longValue)) {
                        return Unit.f27308a;
                    }
                    AuthenticatorRepository authenticatorRepository = this.authenticatorRepository;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$0 = longValue;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$1 = j5;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.label = 1;
                    Object m5143r0 = authenticatorRepository.m5143r0(localDataRetentionRepository$maybeSyncPolicyAfterDictation$12);
                    if (m5143r0 != coroutineSingletons) {
                        obj = m5143r0;
                        j = j5;
                        j2 = longValue;
                    }
                    return coroutineSingletons;
                }
                if (i == 1) {
                    j = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$1;
                    j2 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$0;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    j3 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$1;
                    j4 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$0;
                    str = (String) localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.L$0;
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f27308a;
                    }
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.L$0 = null;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$0 = j4;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$1 = j3;
                    localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.label = 3;
                }
                str = (String) obj;
                UserPreferencesRepository userPreferencesRepository = this.userPreferencesRepository;
                localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.L$0 = str;
                localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$0 = j2;
                localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.J$1 = j;
                localDataRetentionRepository$maybeSyncPolicyAfterDictation$12.label = 2;
                obj = userPreferencesRepository.syncLocalDataPolicyIfChanged(localDataRetentionRepository$maybeSyncPolicyAfterDictation$12);
                if (obj != coroutineSingletons) {
                    j3 = j;
                    j4 = j2;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return coroutineSingletons;
            }
        }
        localDataRetentionRepository$maybeSyncPolicyAfterDictation$1 = new LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1(this, nv0Var);
        LocalDataRetentionRepository$maybeSyncPolicyAfterDictation$1 localDataRetentionRepository$maybeSyncPolicyAfterDictation$122 = localDataRetentionRepository$maybeSyncPolicyAfterDictation$1;
        obj = localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.label;
        if (i != 0) {
        }
        str = (String) obj;
        UserPreferencesRepository userPreferencesRepository2 = this.userPreferencesRepository;
        localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.L$0 = str;
        localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.J$0 = j2;
        localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.J$1 = j;
        localDataRetentionRepository$maybeSyncPolicyAfterDictation$122.label = 2;
        obj = userPreferencesRepository2.syncLocalDataPolicyIfChanged(localDataRetentionRepository$maybeSyncPolicyAfterDictation$122);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    public final void setClock$Flow_App_shared(Function0<Long> function0) {
        function0.getClass();
        this.clock = function0;
    }

    public final void setUserPolicy(LocalDataPolicy policy) {
        policy.getClass();
        String m5142q0 = this.authenticatorRepository.m5142q0();
        this.userPreferencesRepository.setLocalDataPolicy(policy);
        BuildersKt.m15240d(this.scope, null, null, new LocalDataRetentionRepository$setUserPolicy$1(this, policy, m5142q0, null), 3);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataRetentionRepository$Companion;", "", "<init>", "()V", "STOP_TIMEOUT_MS", "", "RETENTION_WINDOW_MS", "POLICY_SYNC_MIN_INTERVAL_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/retention/LocalDataRetentionRepository_Factory.java =====
package com.wispr.data.retention;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LocalDataRetentionRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 enterpriseRepositoryProvider;
    private final xw4 gateProvider;
    private final xw4 transcribeRepositoryProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private LocalDataRetentionRepository_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.userPreferencesRepositoryProvider = xw4Var;
        this.enterpriseRepositoryProvider = xw4Var2;
        this.transcribeRepositoryProvider = xw4Var3;
        this.gateProvider = xw4Var4;
        this.authenticatorRepositoryProvider = xw4Var5;
    }

    public static LocalDataRetentionRepository_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new LocalDataRetentionRepository_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static LocalDataRetentionRepository newInstance(UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository, TranscribeRepository transcribeRepository, LocalDataRetentionGate localDataRetentionGate, AuthenticatorRepository authenticatorRepository) {
        return new LocalDataRetentionRepository(userPreferencesRepository, enterpriseRepository, transcribeRepository, localDataRetentionGate, authenticatorRepository);
    }

    @Override // p000.yw4
    public LocalDataRetentionRepository get() {
        return newInstance((UserPreferencesRepository) this.userPreferencesRepositoryProvider.get(), (EnterpriseRepository) this.enterpriseRepositoryProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (LocalDataRetentionGate) this.gateProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}
