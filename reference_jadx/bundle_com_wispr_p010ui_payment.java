
// ===== FILE: com/wispr/p010ui/payment/C2155x2b7f659.java =====
package com.wispr.p010ui.payment;

import com.wispr.data.preferences.UserPreferencesRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$serverPrivacyDeferred$1", m19201f = "PrivacyViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$serverPrivacyDeferred$1 */
/* loaded from: classes3.dex */
final class C2155x2b7f659 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public int f14760d;

    /* renamed from: e */
    public final /* synthetic */ PrivacyViewModel f14761e;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$serverPrivacyDeferred$1$1", m19201f = "PrivacyViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$serverPrivacyDeferred$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public int f14762d;

        /* renamed from: e */
        public final /* synthetic */ PrivacyViewModel f14763e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PrivacyViewModel privacyViewModel, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14763e = privacyViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(this.f14763e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserPreferencesRepository userPreferencesRepository;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14762d;
            if (i != 0) {
                if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            userPreferencesRepository = this.f14763e.userPreferencesRepository;
            this.f14762d = 1;
            Object fetchServerPrivacyMode = userPreferencesRepository.fetchServerPrivacyMode(this);
            return fetchServerPrivacyMode == coroutineSingletons ? coroutineSingletons : fetchServerPrivacyMode;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2155x2b7f659(PrivacyViewModel privacyViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14761e = privacyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2155x2b7f659(this.f14761e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2155x2b7f659) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14760d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f14761e, null);
        this.f14760d = 1;
        Object m15383c = TimeoutKt.m15383c(10000L, anonymousClass1, this);
        return m15383c == coroutineSingletons ? coroutineSingletons : m15383c;
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1.java =====
package com.wispr.p010ui.payment;

import com.wispr.data.enterprise.EnterpriseRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1", m19201f = "PrivacyViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MONGOLIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public int f14756d;

    /* renamed from: e */
    public final /* synthetic */ PrivacyViewModel f14757e;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1$1", m19201f = "PrivacyViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MONGOLIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1$1 */
    final class C21541 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public int f14758d;

        /* renamed from: e */
        public final /* synthetic */ PrivacyViewModel f14759e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21541(PrivacyViewModel privacyViewModel, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14759e = privacyViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new C21541(this.f14759e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21541) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EnterpriseRepository enterpriseRepository;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14758d;
            if (i != 0) {
                if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            enterpriseRepository = this.f14759e.enterpriseRepository;
            this.f14758d = 1;
            Object awaitPrivacyModeLocked = enterpriseRepository.awaitPrivacyModeLocked(this);
            return awaitPrivacyModeLocked == coroutineSingletons ? coroutineSingletons : awaitPrivacyModeLocked;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1(PrivacyViewModel privacyViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14757e = privacyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1(this.f14757e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14756d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        C21541 c21541 = new C21541(this.f14757e, null);
        this.f14756d = 1;
        Object m15383c = TimeoutKt.m15383c(10000L, c21541, this);
        return m15383c == coroutineSingletons ? coroutineSingletons : m15383c;
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel$loadInitialPrivacyState$1.java =====
package com.wispr.p010ui.payment;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.PrivacyViewModel$loadInitialPrivacyState$1", m19201f = "PrivacyViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PUNJABI_VALUE, LanguageOuterClass.Language.LANGUAGE_SOMALI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PrivacyViewModel$loadInitialPrivacyState$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public Object f14751d;

    /* renamed from: e */
    public MutableStateFlow f14752e;

    /* renamed from: i */
    public int f14753i;

    /* renamed from: v */
    public /* synthetic */ Object f14754v;

    /* renamed from: w */
    public final /* synthetic */ PrivacyViewModel f14755w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyViewModel$loadInitialPrivacyState$1(PrivacyViewModel privacyViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14755w = privacyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        PrivacyViewModel$loadInitialPrivacyState$1 privacyViewModel$loadInitialPrivacyState$1 = new PrivacyViewModel$loadInitialPrivacyState$1(this.f14755w, nv0Var);
        privacyViewModel$loadInitialPrivacyState$1.f14754v = obj;
        return privacyViewModel$loadInitialPrivacyState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacyViewModel$loadInitialPrivacyState$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r10 == r1) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Deferred m15238b;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14754v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14753i;
        PrivacyViewModel privacyViewModel = this.f14755w;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = privacyViewModel._isLoading;
            mutableStateFlow.setValue(Boolean.TRUE);
            Deferred m15238b2 = BuildersKt.m15238b(coroutineScope, null, new PrivacyViewModel$loadInitialPrivacyState$1$lockedDeferred$1(privacyViewModel, null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new C2155x2b7f659(privacyViewModel, null), 3);
            mutableStateFlow2 = privacyViewModel._isPrivacyModeLocked;
            this.f14754v = null;
            this.f14751d = m15238b;
            this.f14752e = mutableStateFlow2;
            this.f14753i = 1;
            obj = m15238b2.mo15278q0(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableStateFlow4 = this.f14752e;
                AbstractC3244b.m14748b(obj);
                Boolean bool = (Boolean) obj;
                mutableStateFlow4.setValue(Boolean.valueOf(bool != null ? bool.booleanValue() : true));
                mutableStateFlow5 = privacyViewModel._isLoading;
                mutableStateFlow5.setValue(Boolean.FALSE);
                return Unit.f27308a;
            }
            mutableStateFlow2 = this.f14752e;
            m15238b = (Deferred) this.f14751d;
            AbstractC3244b.m14748b(obj);
        }
        Boolean bool2 = (Boolean) obj;
        mutableStateFlow2.setValue(Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false));
        mutableStateFlow3 = privacyViewModel._initialPrivacyModeOn;
        this.f14754v = null;
        this.f14751d = null;
        this.f14752e = mutableStateFlow3;
        this.f14753i = 2;
        Object mo15278q0 = m15238b.mo15278q0(this);
        if (mo15278q0 != coroutineSingletons) {
            obj = mo15278q0;
            mutableStateFlow4 = mutableStateFlow3;
            Boolean bool3 = (Boolean) obj;
            mutableStateFlow4.setValue(Boolean.valueOf(bool3 != null ? bool3.booleanValue() : true));
            mutableStateFlow5 = privacyViewModel._isLoading;
            mutableStateFlow5.setValue(Boolean.FALSE);
            return Unit.f27308a;
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel.java =====
package com.wispr.p010ui.payment;

import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dp6;
import p000.fp6;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/ui/payment/PrivacyViewModel;", "Ldp6;", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "enterpriseRepository", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "<init>", "(Lcom/wispr/data/enterprise/EnterpriseRepository;Lcom/wispr/data/preferences/UserPreferencesRepository;)V", "", "loadInitialPrivacyState", "()V", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_isPrivacyModeLocked", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "isPrivacyModeLocked", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_initialPrivacyModeOn", "initialPrivacyModeOn", "getInitialPrivacyModeOn", "_isLoading", "isLoading", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PrivacyViewModel extends dp6 {
    private static final long FETCH_TIMEOUT_MS = 10000;
    private final MutableStateFlow<Boolean> _initialPrivacyModeOn;
    private final MutableStateFlow<Boolean> _isLoading;
    private final MutableStateFlow<Boolean> _isPrivacyModeLocked;
    private final EnterpriseRepository enterpriseRepository;
    private final StateFlow<Boolean> initialPrivacyModeOn;
    private final StateFlow<Boolean> isLoading;
    private final StateFlow<Boolean> isPrivacyModeLocked;
    private final UserPreferencesRepository userPreferencesRepository;
    public static final int $stable = 8;

    public PrivacyViewModel(EnterpriseRepository enterpriseRepository, UserPreferencesRepository userPreferencesRepository) {
        enterpriseRepository.getClass();
        userPreferencesRepository.getClass();
        this.enterpriseRepository = enterpriseRepository;
        this.userPreferencesRepository = userPreferencesRepository;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(bool);
        this._isPrivacyModeLocked = m15518a;
        this.isPrivacyModeLocked = FlowKt.m15459b(m15518a);
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(bool);
        this._initialPrivacyModeOn = m15518a2;
        this.initialPrivacyModeOn = FlowKt.m15459b(m15518a2);
        MutableStateFlow<Boolean> m15518a3 = StateFlowKt.m15518a(Boolean.TRUE);
        this._isLoading = m15518a3;
        this.isLoading = FlowKt.m15459b(m15518a3);
        loadInitialPrivacyState();
    }

    private final void loadInitialPrivacyState() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new PrivacyViewModel$loadInitialPrivacyState$1(this, null), 3);
    }

    public final StateFlow<Boolean> getInitialPrivacyModeOn() {
        return this.initialPrivacyModeOn;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    public final StateFlow<Boolean> isPrivacyModeLocked() {
        return this.isPrivacyModeLocked;
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel_Factory.java =====
package com.wispr.p010ui.payment;

import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class PrivacyViewModel_Factory implements xw4 {
    private final xw4 enterpriseRepositoryProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private PrivacyViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.enterpriseRepositoryProvider = xw4Var;
        this.userPreferencesRepositoryProvider = xw4Var2;
    }

    public static PrivacyViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new PrivacyViewModel_Factory(xw4Var, xw4Var2);
    }

    public static PrivacyViewModel newInstance(EnterpriseRepository enterpriseRepository, UserPreferencesRepository userPreferencesRepository) {
        return new PrivacyViewModel(enterpriseRepository, userPreferencesRepository);
    }

    @Override // p000.yw4
    public PrivacyViewModel get() {
        return newInstance((EnterpriseRepository) this.enterpriseRepositoryProvider.get(), (UserPreferencesRepository) this.userPreferencesRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel_HiltModules.java =====
package com.wispr.p010ui.payment;

import p000.dp6;

/* loaded from: classes3.dex */
public final class PrivacyViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(PrivacyViewModel privacyViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private PrivacyViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.payment;

/* loaded from: classes3.dex */
public final class PrivacyViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static PrivacyViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.PrivacyViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.payment;

import com.wispr.p010ui.payment.PrivacyViewModel_HiltModules;
import p000.kt4;
import p000.xw4;

/* loaded from: classes3.dex */
public final class PrivacyViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static PrivacyViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return kt4.f29485a;
    }

    public static boolean provide() {
        return PrivacyViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/payment/PrivacyViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.payment;

/* loaded from: classes3.dex */
public final class PrivacyViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static PrivacyViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.PrivacyViewModel";
}
