
// ===== FILE: com/wispr/p010ui/history/HistoryViewModel$loadTranscriptions$1.java =====
package com.wispr.p010ui.history;

import com.wispr.transcription.TranscribeRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.history.HistoryViewModel$loadTranscriptions$1", m19201f = "HistoryViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_CZECH_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class HistoryViewModel$loadTranscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public MutableStateFlow f14185d;

    /* renamed from: e */
    public int f14186e;

    /* renamed from: i */
    public final /* synthetic */ HistoryViewModel f14187i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryViewModel$loadTranscriptions$1(HistoryViewModel historyViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14187i = historyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new HistoryViewModel$loadTranscriptions$1(this.f14187i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HistoryViewModel$loadTranscriptions$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        TranscribeRepository transcribeRepository;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14186e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            HistoryViewModel historyViewModel = this.f14187i;
            mutableStateFlow = historyViewModel._transcriptions;
            transcribeRepository = historyViewModel.transcribeRepository;
            this.f14185d = mutableStateFlow;
            this.f14186e = 1;
            obj = transcribeRepository.getAllTranscriptionHistory(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutableStateFlow2 = mutableStateFlow;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutableStateFlow2 = this.f14185d;
            AbstractC3244b.m14748b(obj);
        }
        mutableStateFlow2.setValue(obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel.java =====
package com.wispr.p010ui.history;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.transcription.TranscribeRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dp6;
import p000.fp6;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/history/HistoryViewModel;", "Ldp6;", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "<init>", "(Lcom/wispr/transcription/TranscribeRepository;)V", "", "loadTranscriptions", "()V", "Lcom/wispr/transcription/TranscribeRepository;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "_transcriptions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "transcriptions", "Lkotlinx/coroutines/flow/StateFlow;", "getTranscriptions", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HistoryViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<List<TranscriptionHistoryEntity>> _transcriptions;
    private final TranscribeRepository transcribeRepository;
    private final StateFlow<List<TranscriptionHistoryEntity>> transcriptions;

    public HistoryViewModel(TranscribeRepository transcribeRepository) {
        transcribeRepository.getClass();
        this.transcribeRepository = transcribeRepository;
        MutableStateFlow<List<TranscriptionHistoryEntity>> m15518a = StateFlowKt.m15518a(EmptyList.f27311d);
        this._transcriptions = m15518a;
        this.transcriptions = FlowKt.m15459b(m15518a);
        loadTranscriptions();
    }

    public final StateFlow<List<TranscriptionHistoryEntity>> getTranscriptions() {
        return this.transcriptions;
    }

    public final void loadTranscriptions() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new HistoryViewModel$loadTranscriptions$1(this, null), 3);
    }
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel_Factory.java =====
package com.wispr.p010ui.history;

import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class HistoryViewModel_Factory implements xw4 {
    private final xw4 transcribeRepositoryProvider;

    private HistoryViewModel_Factory(xw4 xw4Var) {
        this.transcribeRepositoryProvider = xw4Var;
    }

    public static HistoryViewModel_Factory create(xw4 xw4Var) {
        return new HistoryViewModel_Factory(xw4Var);
    }

    public static HistoryViewModel newInstance(TranscribeRepository transcribeRepository) {
        return new HistoryViewModel(transcribeRepository);
    }

    @Override // p000.yw4
    public HistoryViewModel get() {
        return newInstance((TranscribeRepository) this.transcribeRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel_HiltModules.java =====
package com.wispr.p010ui.history;

import p000.dp6;

/* loaded from: classes3.dex */
public final class HistoryViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(HistoryViewModel historyViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private HistoryViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.history;

/* loaded from: classes3.dex */
public final class HistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static HistoryViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.history.HistoryViewModel";
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.history;

import com.wispr.p010ui.history.HistoryViewModel_HiltModules;
import p000.dd2;
import p000.xw4;

/* loaded from: classes3.dex */
public final class HistoryViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static HistoryViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return dd2.f15949a;
    }

    public static boolean provide() {
        return HistoryViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/history/HistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.history;

/* loaded from: classes3.dex */
public final class HistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static HistoryViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.history.HistoryViewModel";
}
