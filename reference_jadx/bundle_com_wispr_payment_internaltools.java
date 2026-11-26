
// ===== FILE: com/wispr/payment/internaltools/InternalOverrideStore.java =====
package com.wispr.payment.internaltools;

import android.content.SharedPreferences;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import p000.fz1;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u0005H$¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0002\u0010!J\u0015\u0010\"\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H$¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010#J\u0015\u0010%\u001a\u00020 2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020 H\u0002J\b\u0010(\u001a\u00020 H\u0002J\b\u0010)\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0012\u0010\u0018\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalOverrideStore;", "S", "", "O", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "gate", "Lcom/wispr/payment/internaltools/InternalToolGate;", "prefKey", "", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/payment/internaltools/InternalToolGate;Ljava/lang/String;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lock", "_selection", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selection", "Lkotlinx/coroutines/flow/StateFlow;", "getSelection", "()Lkotlinx/coroutines/flow/StateFlow;", "_effective", "effective", "getEffective", "effectiveSelection", "Ljava/lang/Object;", "prefsListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "readPersisted", "prefs", "(Lcom/wispr/data/preferences/SharedPrefsManager;)Ljava/lang/Object;", "persist", "", "(Lcom/wispr/data/preferences/SharedPrefsManager;Ljava/lang/Object;)V", "toEffective", "(Ljava/lang/Object;)Ljava/lang/Object;", "normalize", "select", "(Ljava/lang/Object;)V", "reseedFromPrefs", "recompute", "recomputeLocked", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class InternalOverrideStore<S, O> {
    private final MutableStateFlow<O> _effective;
    private final MutableStateFlow<S> _selection;
    private final StateFlow<O> effective;
    private S effectiveSelection;
    private final InternalToolGate gate;
    private final Object lock;
    private final String prefKey;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefsListener;
    private final CoroutineScope scope;
    private final StateFlow<S> selection;
    private final SharedPrefsManager sharedPrefsManager;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.internaltools.InternalOverrideStore$1", m19201f = "InternalOverrideStore.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SINHALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.internaltools.InternalOverrideStore$1 */
    public static final class C19341 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;
        final /* synthetic */ InternalOverrideStore<S, O> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19341(InternalOverrideStore<S, O> internalOverrideStore, nv0<? super C19341> nv0Var) {
            super(2, nv0Var);
            this.this$0 = internalOverrideStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C19341(this.this$0, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19341) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<Boolean> isEnabledFlow = ((InternalOverrideStore) this.this$0).gate.isEnabledFlow();
                final InternalOverrideStore<S, O> internalOverrideStore = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.internaltools.InternalOverrideStore.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit(((Boolean) obj2).booleanValue(), (nv0<? super Unit>) nv0Var);
                    }

                    public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
                        internalOverrideStore.recompute();
                        return Unit.f27308a;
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

    public InternalOverrideStore(SharedPrefsManager sharedPrefsManager, InternalToolGate internalToolGate, String str) {
        sharedPrefsManager.getClass();
        internalToolGate.getClass();
        str.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.gate = internalToolGate;
        this.prefKey = str;
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.scope = m15287a;
        this.lock = new Object();
        MutableStateFlow<S> m15518a = StateFlowKt.m15518a(null);
        this._selection = m15518a;
        this.selection = FlowKt.m15459b(m15518a);
        MutableStateFlow<O> m15518a2 = StateFlowKt.m15518a(null);
        this._effective = m15518a2;
        this.effective = FlowKt.m15459b(m15518a2);
        fz1 fz1Var = new fz1(1);
        fz1Var.f18588b = this;
        VarHandle.storeStoreFence();
        this.prefsListener = fz1Var;
        sharedPrefsManager.registerOnSharedPreferenceChangeListener(fz1Var);
        reseedFromPrefs();
        BuildersKt.m15240d(m15287a, null, null, new C19341(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefsListener$lambda$0(InternalOverrideStore internalOverrideStore, SharedPreferences sharedPreferences, String str) {
        if (Intrinsics.m14858c(str, internalOverrideStore.prefKey)) {
            internalOverrideStore.reseedFromPrefs();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recompute() {
        synchronized (this.lock) {
            recomputeLocked();
        }
    }

    private final void recomputeLocked() {
        S s = (S) this._selection.getValue();
        if (s == null || !this.gate.isEnabled()) {
            s = null;
        }
        if (Intrinsics.m14858c(s, this.effectiveSelection)) {
            return;
        }
        this.effectiveSelection = s;
        this._effective.setValue(s != null ? toEffective(s) : null);
    }

    private final void reseedFromPrefs() {
        synchronized (this.lock) {
            this._selection.setValue(readPersisted(this.sharedPrefsManager));
            recomputeLocked();
        }
    }

    public final StateFlow<O> getEffective() {
        return this.effective;
    }

    public final StateFlow<S> getSelection() {
        return this.selection;
    }

    public S normalize(S selection) {
        selection.getClass();
        return selection;
    }

    public abstract void persist(SharedPrefsManager prefs, S selection);

    public abstract S readPersisted(SharedPrefsManager prefs);

    /* JADX WARN: Multi-variable type inference failed */
    public final void select(S selection) {
        if (selection != null && !this.gate.isEnabled()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Internal simulation ignored: gate is off", (Throwable) null, 4, (Object) null);
            return;
        }
        Object normalize = selection != null ? normalize(selection) : null;
        synchronized (this.lock) {
            this._selection.setValue(normalize);
            recomputeLocked();
            persist(this.sharedPrefsManager, normalize);
        }
        String tag = KotlinExtensionKt.tag(this);
        if (normalize == null) {
            normalize = "off";
        }
        FlowLoggerKt.logd(tag, "Internal simulation set to " + normalize);
    }

    public abstract O toEffective(S selection);
}

// ===== FILE: com/wispr/payment/internaltools/InternalPlanOverrideGate.java =====
package com.wispr.payment.internaltools;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005Ê\u0001\u0002\b\b¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalPlanOverrideGate;", "Lcom/wispr/payment/internaltools/InternalToolGate;", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;)V", "Ljavax/inject/Inject;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InternalPlanOverrideGate extends InternalToolGate {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalPlanOverrideGate(FeatureFlagStateHolder featureFlagStateHolder) {
        super(featureFlagStateHolder, RemoteConfigKeys.AndroidInternalBillingPlansTest);
        featureFlagStateHolder.getClass();
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalPlanOverrideGate_Factory.java =====
package com.wispr.payment.internaltools;

import com.wispr.analytics.FeatureFlagStateHolder;
import p000.xw4;

/* loaded from: classes2.dex */
public final class InternalPlanOverrideGate_Factory implements xw4 {
    private final xw4 featureFlagStateHolderProvider;

    private InternalPlanOverrideGate_Factory(xw4 xw4Var) {
        this.featureFlagStateHolderProvider = xw4Var;
    }

    public static InternalPlanOverrideGate_Factory create(xw4 xw4Var) {
        return new InternalPlanOverrideGate_Factory(xw4Var);
    }

    public static InternalPlanOverrideGate newInstance(FeatureFlagStateHolder featureFlagStateHolder) {
        return new InternalPlanOverrideGate(featureFlagStateHolder);
    }

    @Override // p000.yw4
    public InternalPlanOverrideGate get() {
        return newInstance((FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get());
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalPlanOverrideStore.java =====
package com.wispr.payment.internaltools;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u001a\u0002\b\u000b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0006H\u0014J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0014R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fÊ\u0001\u0002\b\u0019¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalPlanOverrideStore;", "Lcom/wispr/payment/internaltools/InternalOverrideStore;", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "Lcom/wispr/payment/repository/PlanStateOverrideSource;", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "gate", "Lcom/wispr/payment/internaltools/InternalPlanOverrideGate;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/payment/internaltools/InternalPlanOverrideGate;)V", "Ljavax/inject/Inject;", "selectedPreset", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedPreset", "()Lkotlinx/coroutines/flow/StateFlow;", "override", "getOverride", "readPersisted", "prefs", "persist", "", "selection", "toEffective", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InternalPlanOverrideStore extends InternalOverrideStore<SimulatedPlanPreset, PlanState.PlanLoaded> implements PlanStateOverrideSource {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalPlanOverrideStore(SharedPrefsManager sharedPrefsManager, InternalPlanOverrideGate internalPlanOverrideGate) {
        super(sharedPrefsManager, internalPlanOverrideGate, PreferenceKeys.KEY_INTERNAL_PLAN_OVERRIDE);
        sharedPrefsManager.getClass();
        internalPlanOverrideGate.getClass();
    }

    @Override // com.wispr.payment.repository.PlanStateOverrideSource
    public StateFlow<PlanState.PlanLoaded> getOverride() {
        return getEffective();
    }

    public final StateFlow<SimulatedPlanPreset> getSelectedPreset() {
        return getSelection();
    }

    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public void persist(SharedPrefsManager prefs, SimulatedPlanPreset selection) {
        prefs.getClass();
        if (selection == null) {
            SharedPrefsManager.remove$default(prefs, PreferenceKeys.KEY_INTERNAL_PLAN_OVERRIDE, false, 2, null);
        } else {
            SharedPrefsManager.putString$default(prefs, PreferenceKeys.KEY_INTERNAL_PLAN_OVERRIDE, selection.name(), false, 4, null);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public SimulatedPlanPreset readPersisted(SharedPrefsManager prefs) {
        prefs.getClass();
        return SimulatedPlanPreset.INSTANCE.fromName(SharedPrefsManager.getString$default(prefs, PreferenceKeys.KEY_INTERNAL_PLAN_OVERRIDE, null, 2, null));
    }

    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public PlanState.PlanLoaded toEffective(SimulatedPlanPreset selection) {
        selection.getClass();
        return selection.toPlanLoaded(System.currentTimeMillis());
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalPlanOverrideStore_Factory.java =====
package com.wispr.payment.internaltools;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class InternalPlanOverrideStore_Factory implements xw4 {
    private final xw4 gateProvider;
    private final xw4 sharedPrefsManagerProvider;

    private InternalPlanOverrideStore_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.gateProvider = xw4Var2;
    }

    public static InternalPlanOverrideStore_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new InternalPlanOverrideStore_Factory(xw4Var, xw4Var2);
    }

    public static InternalPlanOverrideStore newInstance(SharedPrefsManager sharedPrefsManager, InternalPlanOverrideGate internalPlanOverrideGate) {
        return new InternalPlanOverrideStore(sharedPrefsManager, internalPlanOverrideGate);
    }

    @Override // p000.yw4
    public InternalPlanOverrideStore get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (InternalPlanOverrideGate) this.gateProvider.get());
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalToolGate$isEnabledFlow$1.java =====
package com.wispr.payment.internaltools;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "internal", "tool"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.internaltools.InternalToolGate$isEnabledFlow$1", m19201f = "InternalToolGate.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class InternalToolGate$isEnabledFlow$1 extends SuspendLambda implements u52 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public InternalToolGate$isEnabledFlow$1(nv0<? super InternalToolGate$isEnabledFlow$1> nv0Var) {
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
        InternalToolGate$isEnabledFlow$1 internalToolGate$isEnabledFlow$1 = new InternalToolGate$isEnabledFlow$1(nv0Var);
        internalToolGate$isEnabledFlow$1.Z$0 = z;
        internalToolGate$isEnabledFlow$1.Z$1 = z2;
        return internalToolGate$isEnabledFlow$1.invokeSuspend(Unit.f27308a);
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalToolGate.java =====
package com.wispr.payment.internaltools;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalToolGate;", "", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "toolFlag", "Lcom/wispr/shared/analytics/RemoteConfigKeys;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/shared/analytics/RemoteConfigKeys;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "internalUser", "Lkotlinx/coroutines/flow/StateFlow;", "", "toolEnabled", "isEnabledFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "isEnabled", "()Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class InternalToolGate {
    private final StateFlow<Boolean> internalUser;
    private final StateFlow<Boolean> isEnabledFlow;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> toolEnabled;

    public InternalToolGate(FeatureFlagStateHolder featureFlagStateHolder, RemoteConfigKeys remoteConfigKeys) {
        featureFlagStateHolder.getClass();
        remoteConfigKeys.getClass();
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.scope = m15287a;
        StateFlow<Boolean> flagFlow = featureFlagStateHolder.flagFlow(RemoteConfigKeys.IsWisprFlowUser.getKey(), false);
        this.internalUser = flagFlow;
        StateFlow<Boolean> flagFlow2 = featureFlagStateHolder.flagFlow(remoteConfigKeys.getKey(), false);
        this.toolEnabled = flagFlow2;
        this.isEnabledFlow = FlowKt.m15455G(FlowKt.m15480w(flagFlow, flagFlow2, new InternalToolGate$isEnabledFlow$1(null)), m15287a, SharingStarted.Companion.f29043a, Boolean.valueOf(isEnabled()));
    }

    public final boolean isEnabled() {
        return ((Boolean) this.internalUser.getValue()).booleanValue() && ((Boolean) this.toolEnabled.getValue()).booleanValue();
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalWeeklyLimitGate.java =====
package com.wispr.payment.internaltools;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005Ê\u0001\u0002\b\b¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalWeeklyLimitGate;", "Lcom/wispr/payment/internaltools/InternalToolGate;", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;)V", "Ljavax/inject/Inject;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InternalWeeklyLimitGate extends InternalToolGate {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalWeeklyLimitGate(FeatureFlagStateHolder featureFlagStateHolder) {
        super(featureFlagStateHolder, RemoteConfigKeys.AndroidWeeklyLimitSimulation);
        featureFlagStateHolder.getClass();
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalWeeklyLimitGate_Factory.java =====
package com.wispr.payment.internaltools;

import com.wispr.analytics.FeatureFlagStateHolder;
import p000.xw4;

/* loaded from: classes2.dex */
public final class InternalWeeklyLimitGate_Factory implements xw4 {
    private final xw4 featureFlagStateHolderProvider;

    private InternalWeeklyLimitGate_Factory(xw4 xw4Var) {
        this.featureFlagStateHolderProvider = xw4Var;
    }

    public static InternalWeeklyLimitGate_Factory create(xw4 xw4Var) {
        return new InternalWeeklyLimitGate_Factory(xw4Var);
    }

    public static InternalWeeklyLimitGate newInstance(FeatureFlagStateHolder featureFlagStateHolder) {
        return new InternalWeeklyLimitGate(featureFlagStateHolder);
    }

    @Override // p000.yw4
    public InternalWeeklyLimitGate get() {
        return newInstance((FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get());
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore.java =====
package com.wispr.payment.internaltools;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.wordlimit.WeeklyWordsOverrideSource;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import p000.ny4;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0002\u0010\u0017R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eÊ\u0001\u0002\b\u001b¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore;", "Lcom/wispr/payment/internaltools/InternalOverrideStore;", "", "Lcom/wispr/payment/wordlimit/WeeklyWordsOverrideSource;", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "gate", "Lcom/wispr/payment/internaltools/InternalWeeklyLimitGate;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/payment/internaltools/InternalWeeklyLimitGate;)V", "Ljavax/inject/Inject;", "override", "Lkotlinx/coroutines/flow/StateFlow;", "getOverride", "()Lkotlinx/coroutines/flow/StateFlow;", "readPersisted", "prefs", "(Lcom/wispr/data/preferences/SharedPrefsManager;)Ljava/lang/Integer;", "persist", "", "selection", "(Lcom/wispr/data/preferences/SharedPrefsManager;Ljava/lang/Integer;)V", "toEffective", "(I)Ljava/lang/Integer;", "normalize", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InternalWeeklyLimitOverrideStore extends InternalOverrideStore<Integer, Integer> implements WeeklyWordsOverrideSource {
    public static final int MAX_SIMULATED_WEEKLY_WORDS = 999999;
    private static final int NO_SELECTION = -1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalWeeklyLimitOverrideStore(SharedPrefsManager sharedPrefsManager, InternalWeeklyLimitGate internalWeeklyLimitGate) {
        super(sharedPrefsManager, internalWeeklyLimitGate, PreferenceKeys.KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE);
        sharedPrefsManager.getClass();
        internalWeeklyLimitGate.getClass();
    }

    @Override // com.wispr.payment.wordlimit.WeeklyWordsOverrideSource
    public StateFlow<Integer> getOverride() {
        return getEffective();
    }

    public Integer normalize(int selection) {
        return Integer.valueOf(ny4.m17294f(selection, 0, MAX_SIMULATED_WEEKLY_WORDS));
    }

    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public void persist(SharedPrefsManager prefs, Integer selection) {
        prefs.getClass();
        if (selection == null) {
            SharedPrefsManager.remove$default(prefs, PreferenceKeys.KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE, false, 2, null);
        } else {
            prefs.putInt(PreferenceKeys.KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE, selection.intValue());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public Integer readPersisted(SharedPrefsManager prefs) {
        prefs.getClass();
        Integer valueOf = Integer.valueOf(prefs.getInt(PreferenceKeys.KEY_INTERNAL_WEEKLY_WORDS_OVERRIDE, -1));
        if (valueOf.intValue() >= 0) {
            return valueOf;
        }
        return null;
    }

    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public /* bridge */ /* synthetic */ Integer toEffective(Integer num) {
        return toEffective(num.intValue());
    }

    public Integer toEffective(int selection) {
        return Integer.valueOf(selection);
    }

    @Override // com.wispr.payment.internaltools.InternalOverrideStore
    public /* bridge */ /* synthetic */ Integer normalize(Integer num) {
        return normalize(num.intValue());
    }
}

// ===== FILE: com/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore_Factory.java =====
package com.wispr.payment.internaltools;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class InternalWeeklyLimitOverrideStore_Factory implements xw4 {
    private final xw4 gateProvider;
    private final xw4 sharedPrefsManagerProvider;

    private InternalWeeklyLimitOverrideStore_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.gateProvider = xw4Var2;
    }

    public static InternalWeeklyLimitOverrideStore_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new InternalWeeklyLimitOverrideStore_Factory(xw4Var, xw4Var2);
    }

    public static InternalWeeklyLimitOverrideStore newInstance(SharedPrefsManager sharedPrefsManager, InternalWeeklyLimitGate internalWeeklyLimitGate) {
        return new InternalWeeklyLimitOverrideStore(sharedPrefsManager, internalWeeklyLimitGate);
    }

    @Override // p000.yw4
    public InternalWeeklyLimitOverrideStore get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (InternalWeeklyLimitGate) this.gateProvider.get());
    }
}

// ===== FILE: com/wispr/payment/internaltools/SimulatedPlanPreset.java =====
package com.wispr.payment.internaltools;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001)B[\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006*"}, m14736d2 = {"Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "", "label", "", "detail", CustomerIoInteractor.TRAIT_PLAN, "status", "tier", "source", ProductResponseJsonKeys.STORE, "cancelAtPeriodEnd", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getLabel", "()Ljava/lang/String;", "getDetail", "Ljava/lang/Boolean;", "Basic", "ProMonthly", "ProYearly", "ProTrial", "ProMonthlyPlay", "ProYearlyPlayCancelled", "ProAppStore", "ProOtherStore", "ProWeeklyAppStore", "StudentMonthly", "StudentYearly", "StudentMonthlyOld", "StudentYearlyOld", "StudentWeeklyAppStore", "TeamMonthly", "TeamYearly", PaymentRepository.DISPLAY_NAME_GROWTH, PaymentRepository.DISPLAY_NAME_ENTERPRISE, "UnknownSku", "toPlanLoaded", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "nowMillis", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SimulatedPlanPreset {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SimulatedPlanPreset[] $VALUES;
    public static final SimulatedPlanPreset Basic;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SimulatedPlanPreset Enterprise;
    public static final SimulatedPlanPreset Growth;
    public static final SimulatedPlanPreset ProAppStore;
    public static final SimulatedPlanPreset ProMonthly;
    public static final SimulatedPlanPreset ProMonthlyPlay;
    public static final SimulatedPlanPreset ProOtherStore;
    public static final SimulatedPlanPreset ProTrial;
    public static final SimulatedPlanPreset ProWeeklyAppStore;
    public static final SimulatedPlanPreset ProYearly;
    public static final SimulatedPlanPreset ProYearlyPlayCancelled;
    public static final SimulatedPlanPreset StudentMonthly;
    public static final SimulatedPlanPreset StudentMonthlyOld;
    public static final SimulatedPlanPreset StudentWeeklyAppStore;
    public static final SimulatedPlanPreset StudentYearly;
    public static final SimulatedPlanPreset StudentYearlyOld;
    public static final SimulatedPlanPreset TeamMonthly;
    public static final SimulatedPlanPreset TeamYearly;
    public static final SimulatedPlanPreset UnknownSku;
    private final Boolean cancelAtPeriodEnd;
    private final String detail;
    private final String label;
    private final String plan;
    private final String source;
    private final String status;
    private final String store;
    private final String tier;

    private static final /* synthetic */ SimulatedPlanPreset[] $values() {
        return new SimulatedPlanPreset[]{Basic, ProMonthly, ProYearly, ProTrial, ProMonthlyPlay, ProYearlyPlayCancelled, ProAppStore, ProOtherStore, ProWeeklyAppStore, StudentMonthly, StudentYearly, StudentMonthlyOld, StudentYearlyOld, StudentWeeklyAppStore, TeamMonthly, TeamYearly, Growth, Enterprise, UnknownSku};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String str = null;
        String str2 = null;
        Basic = new SimulatedPlanPreset("Basic", 0, "Basic", "FLOW_BASIC · no active subscription", PaymentRepository.PLAN_BASIC, null, null, str, str2, null, 240, null);
        Object[] objArr = 0 == true ? 1 : 0;
        ProMonthly = new SimulatedPlanPreset("ProMonthly", 1, "Pro monthly", "FLOW_PRO_MONTHLY · active", PaymentRepository.PLAN_PRO_MONTHLY, "active", str, str2, objArr, null, 240, null);
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        ProYearly = new SimulatedPlanPreset("ProYearly", 2, "Pro yearly", "FLOW_PRO_YEARLY · active", PaymentRepository.PLAN_PRO_YEARLY, "active", str2, objArr2, objArr3, null, 240, null);
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        ProTrial = new SimulatedPlanPreset("ProTrial", 3, "Pro trial", "FLOW_PRO_MONTHLY · trialing", PaymentRepository.PLAN_PRO_MONTHLY, PaymentRepository.STATUS_TRIALING, objArr4, objArr5, objArr6, null, 240, null);
        Object[] objArr7 = 0 == true ? 1 : 0;
        ProMonthlyPlay = new SimulatedPlanPreset("ProMonthlyPlay", 4, "Pro monthly via Google Play", "FLOW_PRO_MONTHLY · active · revenuecat / play_store", PaymentRepository.PLAN_PRO_MONTHLY, "active", objArr7, PaymentRepository.SOURCE_REVENUECAT, PaymentRepository.STORE_PLAY, null, 144, null);
        ProYearlyPlayCancelled = new SimulatedPlanPreset("ProYearlyPlayCancelled", 5, "Pro yearly via Google Play, cancelled", "FLOW_PRO_YEARLY · active · revenuecat / play_store · auto-renew off", PaymentRepository.PLAN_PRO_YEARLY, "active", null, PaymentRepository.SOURCE_REVENUECAT, PaymentRepository.STORE_PLAY, Boolean.TRUE, 16, null);
        ProAppStore = new SimulatedPlanPreset("ProAppStore", 6, "Pro yearly via App Store", "FLOW_PRO_YEARLY · active · revenuecat / app_store", PaymentRepository.PLAN_PRO_YEARLY, "active", null, PaymentRepository.SOURCE_REVENUECAT, PaymentRepository.STORE_APP_STORE, null, 144, null);
        ProOtherStore = new SimulatedPlanPreset("ProOtherStore", 7, "Pro monthly via an unknown store", "FLOW_PRO_MONTHLY · active · revenuecat / other", PaymentRepository.PLAN_PRO_MONTHLY, "active", null, PaymentRepository.SOURCE_REVENUECAT, "other", null, 144, null);
        ProWeeklyAppStore = new SimulatedPlanPreset("ProWeeklyAppStore", 8, "Pro weekly via App Store", "FLOW_PRO_WEEKLY · active · revenuecat / app_store", PaymentRepository.PLAN_PRO_WEEKLY, "active", null, PaymentRepository.SOURCE_REVENUECAT, PaymentRepository.STORE_APP_STORE, null, 144, null);
        String str3 = null;
        Object[] objArr8 = 0 == true ? 1 : 0;
        StudentMonthly = new SimulatedPlanPreset("StudentMonthly", 9, "Student monthly", "FLOW_STUDENT_MONTHLY · active", PaymentRepository.PLAN_STUDENT_MONTHLY, "active", null, str3, objArr8, null, 240, null);
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        StudentYearly = new SimulatedPlanPreset("StudentYearly", 10, "Student yearly", "FLOW_STUDENT_YEARLY · active", PaymentRepository.PLAN_STUDENT_YEARLY, "active", str3, objArr9, objArr10, null, 240, null);
        Object[] objArr11 = 0 == true ? 1 : 0;
        Object[] objArr12 = 0 == true ? 1 : 0;
        Object[] objArr13 = 0 == true ? 1 : 0;
        StudentMonthlyOld = new SimulatedPlanPreset("StudentMonthlyOld", 11, "Student monthly (old)", "FLOW_STUDENT_MONTHLY_OLD · active", PaymentRepository.PLAN_STUDENT_MONTHLY_OLD, "active", objArr11, objArr12, objArr13, null, 240, null);
        Object[] objArr14 = 0 == true ? 1 : 0;
        Object[] objArr15 = 0 == true ? 1 : 0;
        Object[] objArr16 = 0 == true ? 1 : 0;
        StudentYearlyOld = new SimulatedPlanPreset("StudentYearlyOld", 12, "Student yearly (old)", "FLOW_STUDENT_YEARLY_OLD · active", PaymentRepository.PLAN_STUDENT_YEARLY_OLD, "active", objArr14, objArr15, objArr16, null, 240, null);
        Object[] objArr17 = 0 == true ? 1 : 0;
        StudentWeeklyAppStore = new SimulatedPlanPreset("StudentWeeklyAppStore", 13, "Student weekly via App Store", "FLOW_PRO_STUDENT_WEEKLY · active · revenuecat / app_store", PaymentRepository.PLAN_STUDENT_WEEKLY, "active", objArr17, PaymentRepository.SOURCE_REVENUECAT, PaymentRepository.STORE_APP_STORE, null, 144, null);
        String str4 = null;
        String str5 = null;
        TeamMonthly = new SimulatedPlanPreset("TeamMonthly", 14, "Team monthly", "FLOW_TEAM_MONTHLY · active", PaymentRepository.PLAN_TEAM_MONTHLY, "active", null, str4, str5, null, 240, null);
        Object[] objArr18 = 0 == true ? 1 : 0;
        TeamYearly = new SimulatedPlanPreset("TeamYearly", 15, "Team yearly", "FLOW_TEAM_YEARLY · active", PaymentRepository.PLAN_TEAM_YEARLY, "active", str4, str5, objArr18, null, 240, null);
        Object[] objArr19 = 0 == true ? 1 : 0;
        Object[] objArr20 = 0 == true ? 1 : 0;
        Growth = new SimulatedPlanPreset(PaymentRepository.DISPLAY_NAME_GROWTH, 16, PaymentRepository.DISPLAY_NAME_GROWTH, "FLOW_BUSINESS_MONTHLY · active · tier business", PaymentRepository.PLAN_BUSINESS_MONTHLY, "active", PaymentRepository.TIER_BUSINESS, objArr19, objArr20, null, 224, null);
        Object[] objArr21 = 0 == true ? 1 : 0;
        Object[] objArr22 = 0 == true ? 1 : 0;
        Enterprise = new SimulatedPlanPreset(PaymentRepository.DISPLAY_NAME_ENTERPRISE, 17, PaymentRepository.DISPLAY_NAME_ENTERPRISE, "FLOW_BUSINESS_YEARLY · active · tier enterprise", PaymentRepository.PLAN_BUSINESS_YEARLY, "active", PaymentRepository.TIER_ENTERPRISE, objArr21, objArr22, null, 224, null);
        Object[] objArr23 = 0 == true ? 1 : 0;
        Object[] objArr24 = 0 == true ? 1 : 0;
        Object[] objArr25 = 0 == true ? 1 : 0;
        UnknownSku = new SimulatedPlanPreset("UnknownSku", 18, "Unknown SKU (fail-open)", "FLOW_FUTURE_SKU · no status → Plan.Unknown; the pill reads \"Free\", nothing is limited or upsold", "FLOW_FUTURE_SKU", null, objArr23, objArr24, objArr25, null, 240, null);
        SimulatedPlanPreset[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    public /* synthetic */ SimulatedPlanPreset(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, str4, str5, (i2 & 16) != 0 ? null : str6, (i2 & 32) != 0 ? null : str7, (i2 & 64) != 0 ? null : str8, (i2 & 128) != 0 ? null : bool);
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SimulatedPlanPreset valueOf(String str) {
        return (SimulatedPlanPreset) Enum.valueOf(SimulatedPlanPreset.class, str);
    }

    public static SimulatedPlanPreset[] values() {
        return (SimulatedPlanPreset[]) $VALUES.clone();
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getLabel() {
        return this.label;
    }

    public final PlanState.PlanLoaded toPlanLoaded(long nowMillis) {
        long j = nowMillis / 1000;
        boolean m14858c = Intrinsics.m14858c(this.status, "active");
        boolean m14858c2 = Intrinsics.m14858c(this.status, PaymentRepository.STATUS_TRIALING);
        PaymentRepository.Companion companion = PaymentRepository.INSTANCE;
        String str = this.plan;
        String str2 = this.status;
        String str3 = this.tier;
        return companion.toPlanLoaded$Flow_App_shared(new SubscriptionDetails(str2, str, null, null, null, null, null, null, null, null, m14858c2 ? Double.valueOf(j + 1209600) : null, null, m14858c ? Double.valueOf(2592000 + j) : null, this.source, this.store, this.cancelAtPeriodEnd, str3, null, 134140, null));
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/payment/internaltools/SimulatedPlanPreset$Companion;", "", "<init>", "()V", "fromName", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "raw", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SimulatedPlanPreset fromName(String raw) {
            Object obj;
            Iterator<E> it = SimulatedPlanPreset.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((SimulatedPlanPreset) obj).name(), raw)) {
                    break;
                }
            }
            return (SimulatedPlanPreset) obj;
        }

        private Companion() {
        }
    }

    private SimulatedPlanPreset(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        this.label = str2;
        this.detail = str3;
        this.plan = str4;
        this.status = str5;
        this.tier = str6;
        this.source = str7;
        this.store = str8;
        this.cancelAtPeriodEnd = bool;
    }
}

// ===== FILE: com/wispr/payment/internaltools/SimulatedPlanPresetKt.java =====
package com.wispr.payment.internaltools;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"DAY_SECONDS", "", "RENEWS_IN_DAYS", "TRIAL_ENDS_IN_DAYS", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SimulatedPlanPresetKt {
    private static final long DAY_SECONDS = 86400;
    private static final long RENEWS_IN_DAYS = 30;
    private static final long TRIAL_ENDS_IN_DAYS = 14;
}

// ===== FILE: com/wispr/payment/internaltools/SimulatedWeeklyLimitPreset.java =====
package com.wispr.payment.internaltools;

import com.wispr.payment.wordlimit.WeeklyWordLimits;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.qm1;
import p000.ra0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Zero", "Warning", "SoftLimit", "HardCap", "wordsUsed", "", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "detail", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SimulatedWeeklyLimitPreset {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ SimulatedWeeklyLimitPreset[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String label;
    public static final SimulatedWeeklyLimitPreset Zero = new SimulatedWeeklyLimitPreset("Zero", 0, "Reset to 0");
    public static final SimulatedWeeklyLimitPreset Warning = new SimulatedWeeklyLimitPreset("Warning", 1, "Warning threshold");
    public static final SimulatedWeeklyLimitPreset SoftLimit = new SimulatedWeeklyLimitPreset("SoftLimit", 2, "Soft limit");
    public static final SimulatedWeeklyLimitPreset HardCap = new SimulatedWeeklyLimitPreset("HardCap", 3, "Hard cap");

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SimulatedWeeklyLimitPreset.values().length];
            try {
                iArr[SimulatedWeeklyLimitPreset.Zero.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SimulatedWeeklyLimitPreset.Warning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SimulatedWeeklyLimitPreset.SoftLimit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SimulatedWeeklyLimitPreset.HardCap.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ SimulatedWeeklyLimitPreset[] $values() {
        return new SimulatedWeeklyLimitPreset[]{Zero, Warning, SoftLimit, HardCap};
    }

    static {
        SimulatedWeeklyLimitPreset[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private SimulatedWeeklyLimitPreset(String str, int i, String str2) {
        this.label = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static SimulatedWeeklyLimitPreset valueOf(String str) {
        return (SimulatedWeeklyLimitPreset) Enum.valueOf(SimulatedWeeklyLimitPreset.class, str);
    }

    public static SimulatedWeeklyLimitPreset[] values() {
        return (SimulatedWeeklyLimitPreset[]) $VALUES.clone();
    }

    public final String detail(WeeklyWordLimits limits) {
        String describe;
        limits.getClass();
        describe = SimulatedWeeklyLimitPresetKt.describe(wordsUsed(limits), limits);
        return describe;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int wordsUsed(WeeklyWordLimits limits) {
        limits.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return limits.getWarningThreshold();
        }
        if (i == 3) {
            return limits.getSoft();
        }
        if (i == 4) {
            return limits.getHard();
        }
        ra0.m18540d();
        return 0;
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001f\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset$Companion;", "", "<init>", "()V", "visible", "", "Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset;", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "forCount", "count", "", "(Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;)Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SimulatedWeeklyLimitPreset forCount(Integer count, WeeklyWordLimits limits) {
            Object obj;
            limits.getClass();
            Iterator<E> it = SimulatedWeeklyLimitPreset.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int wordsUsed = ((SimulatedWeeklyLimitPreset) obj).wordsUsed(limits);
                if (count != null && wordsUsed == count.intValue()) {
                    break;
                }
            }
            return (SimulatedWeeklyLimitPreset) obj;
        }

        public final List<SimulatedWeeklyLimitPreset> visible(WeeklyWordLimits limits) {
            limits.getClass();
            qm1 entries = SimulatedWeeklyLimitPreset.getEntries();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                if (hashSet.add(Integer.valueOf(((SimulatedWeeklyLimitPreset) obj).wordsUsed(limits)))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/payment/internaltools/SimulatedWeeklyLimitPresetKt.java =====
package com.wispr.payment.internaltools;

import com.wispr.payment.wordlimit.DictationGate;
import com.wispr.payment.wordlimit.WeeklyWordLimits;
import com.wispr.payment.wordlimit.WordLimitPolicy;
import com.wispr.payment.wordlimit.WordLimitState;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, m14736d2 = {"describe", "", "wordsUsed", "", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "nextPress", "state", "Lcom/wispr/payment/wordlimit/WordLimitState;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SimulatedWeeklyLimitPresetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String describe(int i, WeeklyWordLimits weeklyWordLimits) {
        String str;
        String format = String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        WordLimitState computeState = WordLimitPolicy.INSTANCE.computeState(true, i, weeklyWordLimits, 0L);
        if (computeState instanceof WordLimitState.Warning) {
            str = "\"approaching your weekly free limit\" card";
        } else if (computeState instanceof WordLimitState.Exhausted) {
            str = "\"reached your weekly limit\" card";
        } else if (computeState instanceof WordLimitState.HardCapped) {
            str = "\"No words remaining\" card";
        } else {
            if (!Intrinsics.m14858c(computeState, WordLimitState.None.INSTANCE) && !Intrinsics.m14858c(computeState, WordLimitState.Unknown.INSTANCE)) {
                ra0.m18540d();
                return null;
            }
            str = "\"Your free usage this week\" bar, no card or notification";
        }
        return format + " words · " + str + " · " + nextPress(computeState);
    }

    private static final String nextPress(WordLimitState wordLimitState) {
        long currentTimeMillis = System.currentTimeMillis();
        DictationGate computeGate = WordLimitPolicy.INSTANCE.computeGate(wordLimitState, 0L, 0L, currentTimeMillis, currentTimeMillis, true, true);
        if (Intrinsics.m14858c(computeGate, DictationGate.Allow.INSTANCE)) {
            return "presses dictate";
        }
        if ((computeGate instanceof DictationGate.Warn) || (computeGate instanceof DictationGate.SoftLimit)) {
            return "next press held once for the notice, then dictates";
        }
        if (computeGate instanceof DictationGate.Block) {
            return "every press held";
        }
        ra0.m18540d();
        return null;
    }
}
