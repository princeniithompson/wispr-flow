
// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCase.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.p010ui.bubble.BubbleRenderModel;
import com.wispr.shared.flow.FlowState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0004J \u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H¦@¢\u0006\u0004\b\f\u0010\u0004J\"\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000eH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000eH¦@¢\u0006\u0004\b!\u0010\u0004R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCase;", "", "", "cancelDictation", "(Lnv0;)Ljava/lang/Object;", "hideFlowBubble", "revealFlowBubble", "", "didLongPress", "useGrpcStream", "startDictation", "(ZZLnv0;)Ljava/lang/Object;", "stopDictation", "holdToDictate", "", "message", "transcribe", "(ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/shared/flow/FlowState$Repair;", "repair", "setRepairState", "(Lcom/wispr/shared/flow/FlowState$Repair;Lnv0;)Ljava/lang/Object;", "focused", "clearRepairToFocusAware", "(ZLnv0;)Ljava/lang/Object;", AudioSharingTelemetry.Content.TEXT, "onTextInserted", "(Ljava/lang/String;)V", "confirmedSuccess", "onInsertionVerificationComplete", "(Z)V", "showCopyButtonWithAutoDismiss", "()V", "getLastTranscribedText", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/ui/bubble/BubbleRenderModel;", "getBubbleRenderModelFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "bubbleRenderModelFlow", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowBubbleUseCase {
    Object cancelDictation(nv0<? super Unit> nv0Var);

    Object clearRepairToFocusAware(boolean z, nv0<? super Unit> nv0Var);

    StateFlow<BubbleRenderModel> getBubbleRenderModelFlow();

    Object getLastTranscribedText(nv0<? super String> nv0Var);

    Object hideFlowBubble(nv0<? super Unit> nv0Var);

    void onInsertionVerificationComplete(boolean confirmedSuccess);

    void onTextInserted(String text);

    Object revealFlowBubble(nv0<? super Unit> nv0Var);

    Object setRepairState(FlowState.Repair repair, nv0<? super Unit> nv0Var);

    void showCopyButtonWithAutoDismiss();

    Object startDictation(boolean z, boolean z2, nv0<? super Unit> nv0Var);

    Object stopDictation(nv0<? super Unit> nv0Var);

    Object transcribe(boolean z, String str, nv0<? super Unit> nv0Var);
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$collectForAudioLevel$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$collectForAudioLevel$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {862}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$collectForAudioLevel$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ StateFlow<Float> $levelFlow;
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$collectForAudioLevel$1(StateFlow<Float> stateFlow, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$collectForAudioLevel$1> nv0Var) {
        super(2, nv0Var);
        this.$levelFlow = stateFlow;
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$collectForAudioLevel$1(this.$levelFlow, this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$collectForAudioLevel$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StateFlow<Float> stateFlow = this.$levelFlow;
            final FlowBubbleUseCaseImpl flowBubbleUseCaseImpl = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$collectForAudioLevel$1.1
                public final Object emit(float f, nv0<? super Unit> nv0Var) {
                    MutableStateFlow mutableStateFlow;
                    mutableStateFlow = FlowBubbleUseCaseImpl.this._audioLevelFlow;
                    mutableStateFlow.setValue(new Float(f));
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit(((Number) obj2).floatValue(), (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.transcription.TranscribeRepository;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {846}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscribeRepository transcribeRepository;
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
        transcribeRepository = this.this$0.transcribeRepository;
        this.label = 1;
        Object latestTranscribedText = transcribeRepository.getLatestTranscribedText(this);
        return latestTranscribedText == coroutineSingletons ? coroutineSingletons : latestTranscribedText;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$getLastTranscribedText$3.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$getLastTranscribedText$3", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {845}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$getLastTranscribedText$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$getLastTranscribedText$3(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$getLastTranscribedText$3> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        FlowBubbleUseCaseImpl$getLastTranscribedText$3 flowBubbleUseCaseImpl$getLastTranscribedText$3 = new FlowBubbleUseCaseImpl$getLastTranscribedText$3(this.this$0, nv0Var);
        flowBubbleUseCaseImpl$getLastTranscribedText$3.L$0 = obj;
        return flowBubbleUseCaseImpl$getLastTranscribedText$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((FlowBubbleUseCaseImpl$getLastTranscribedText$3) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        return "";
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1 flowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1 = new FlowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1(this.this$0, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = TimeoutKt.m15382b(500L, flowBubbleUseCaseImpl$getLastTranscribedText$3$dbText$1, this);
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
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                this.this$0.lastTranscribedText = str;
            }
            return str;
        } catch (TimeoutCancellationException unused) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), "getLastTranscribedText DB query timed out", (Throwable) null, 4, (Object) null);
            return "";
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$handleSystemUIEvent$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1076, 1088, 1100}, m19203m = "handleSystemUIEvent", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$handleSystemUIEvent$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$handleSystemUIEvent$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$handleSystemUIEvent$1> nv0Var) {
        super(nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleSystemUIEvent(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$handleTranscribeResult$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1642, 1662, 1758}, m19203m = "handleTranscribeResult", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$handleTranscribeResult$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$20;
    Object L$21;
    Object L$22;
    Object L$23;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$handleTranscribeResult$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$handleTranscribeResult$1> nv0Var) {
        super(nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleTranscribeResult(null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$handleTranscribeResult$2.java =====
package com.wispr.p010ui.bubble.usecase;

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
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$handleTranscribeResult$2", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1636}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$handleTranscribeResult$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$handleTranscribeResult$2(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$handleTranscribeResult$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$handleTranscribeResult$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$handleTranscribeResult$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.label = 1;
            if (DelayKt.m15300b(2000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        z = this.this$0.pendingVerification;
        if (z) {
            this.this$0.pendingVerification = false;
            this.this$0.showCopyButtonWithAutoDismiss();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$handleTranscribeResult$3.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.transcription.TranscribeRepository;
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
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$handleTranscribeResult$3", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1739, 1740}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$handleTranscribeResult$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$handleTranscribeResult$3(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$handleTranscribeResult$3> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$handleTranscribeResult$3(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$handleTranscribeResult$3) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r5.uploadIfNeeded(r4) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r5.syncMobileWordsThisWeek(r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TranscribeRepository transcribeRepository;
        TranscribeRepository transcribeRepository2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcribeRepository = this.this$0.transcribeRepository;
            this.label = 1;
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
        transcribeRepository2 = this.this$0.transcribeRepository;
        this.label = 2;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$handleTranscribeResult$4.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.data.retention.LocalDataRetentionRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$handleTranscribeResult$4", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1750}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$handleTranscribeResult$4 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$handleTranscribeResult$4$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1751}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$handleTranscribeResult$4$1 */
    public static final class C19931 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;
        final /* synthetic */ FlowBubbleUseCaseImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19931(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super C19931> nv0Var) {
            super(2, nv0Var);
            this.this$0 = flowBubbleUseCaseImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C19931(this.this$0, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19931) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalDataRetentionRepository localDataRetentionRepository;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                localDataRetentionRepository = this.this$0.localDataRetentionRepository;
                this.label = 1;
                if (localDataRetentionRepository.maybeSyncPolicyAfterDictation(this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$handleTranscribeResult$4(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$handleTranscribeResult$4> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$handleTranscribeResult$4(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$handleTranscribeResult$4) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            NonCancellable nonCancellable = NonCancellable.f28653d;
            C19931 c19931 = new C19931(this.this$0, null);
            this.label = 1;
            if (BuildersKt.m15243g(nonCancellable, c19931, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$launchPersistence$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$launchPersistence$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1140}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$launchPersistence$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Function1<nv0<? super Unit>, Object> $block;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowBubbleUseCaseImpl$launchPersistence$1(Function1<? super nv0<? super Unit>, ? extends Object> function1, nv0<? super FlowBubbleUseCaseImpl$launchPersistence$1> nv0Var) {
        super(2, nv0Var);
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$launchPersistence$1(this.$block, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$launchPersistence$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Function1<nv0<? super Unit>, Object> function1 = this.$block;
            this.label = 1;
            if (function1.invoke(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.transcription.TranscribeRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1466}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ TranscriptionHistoryEntity $entry;
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
        this.$entry = transcriptionHistoryEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1(this.this$0, this.$entry, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscribeRepository transcribeRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcribeRepository = this.this$0.transcribeRepository;
            TranscriptionHistoryEntity transcriptionHistoryEntity = this.$entry;
            this.label = 1;
            if (transcribeRepository.insertTranscriptionHistory(transcriptionHistoryEntity, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$saveTranscriptionHistory$1.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.transcription.TranscribeRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$saveTranscriptionHistory$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1422}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$saveTranscriptionHistory$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ TranscriptionHistoryEntity $entry;
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$saveTranscriptionHistory$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, TranscriptionHistoryEntity transcriptionHistoryEntity, nv0<? super FlowBubbleUseCaseImpl$saveTranscriptionHistory$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
        this.$entry = transcriptionHistoryEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$saveTranscriptionHistory$1(this.this$0, this.$entry, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$saveTranscriptionHistory$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscribeRepository transcribeRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcribeRepository = this.this$0.transcribeRepository;
            TranscriptionHistoryEntity transcriptionHistoryEntity = this.$entry;
            this.label = 1;
            if (transcribeRepository.insertTranscriptionHistory(transcriptionHistoryEntity, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1523}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {
    final /* synthetic */ TranscriptionHistoryEntity $entry;
    final /* synthetic */ boolean $skipWordCount;
    final /* synthetic */ String $text;
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, TranscriptionHistoryEntity transcriptionHistoryEntity, boolean z, String str, nv0<? super FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
        this.$entry = transcriptionHistoryEntity;
        this.$skipWordCount = z;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1(this.this$0, this.$entry, this.$skipWordCount, this.$text, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TranscribeRepository transcribeRepository;
        String str;
        TranscribeRepository transcribeRepository2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            transcribeRepository = this.this$0.transcribeRepository;
            TranscriptionHistoryEntity transcriptionHistoryEntity = this.$entry;
            this.label = 1;
            if (transcribeRepository.insertTranscriptionHistory(transcriptionHistoryEntity, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        if (!this.$skipWordCount && (str = this.$text) != null && str.length() != 0) {
            transcribeRepository2 = this.this$0.transcribeRepository;
            transcribeRepository2.incrementLocalWordCount(KotlinExtensionKt.wordCount$default(this.$text, null, 1, null));
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {826}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.label = 1;
            if (DelayKt.m15300b(5000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        mutableStateFlow = this.this$0._showCopyButton;
        mutableStateFlow.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.p010ui.bubble.BubbleRenderModel;
import com.wispr.shared.flow.FlowState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {484}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = this.this$0._flowStateFlow;
            mutableStateFlow2 = this.this$0._showCopyButton;
            mutableStateFlow3 = this.this$0._isSearchField;
            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 m15464g = FlowKt.m15464g(mutableStateFlow, mutableStateFlow2, mutableStateFlow3, new C19941(null));
            final FlowBubbleUseCaseImpl flowBubbleUseCaseImpl = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1.2
                public final Object emit(BubbleRenderModel bubbleRenderModel, nv0<? super Unit> nv0Var) {
                    MutableStateFlow mutableStateFlow4;
                    mutableStateFlow4 = FlowBubbleUseCaseImpl.this._bubbleRenderModelFlow;
                    mutableStateFlow4.setValue(bubbleRenderModel);
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((BubbleRenderModel) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15464g.collect(flowCollector, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/bubble/BubbleRenderModel;", "state", "Lcom/wispr/shared/flow/FlowState;", "showCopyButton", "", "isSearchField"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1$1 */
    public static final class C19941 extends SuspendLambda implements v52 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C19941(nv0<? super C19941> nv0Var) {
            super(4, nv0Var);
        }

        @Override // p000.v52
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((FlowState) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), (nv0<? super BubbleRenderModel>) obj4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowState flowState = (FlowState) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return new BubbleRenderModel(flowState, z, z2);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        public final Object invoke(FlowState flowState, boolean z, boolean z2, nv0<? super BubbleRenderModel> nv0Var) {
            C19941 c19941 = new C19941(nv0Var);
            c19941.L$0 = flowState;
            c19941.Z$0 = z;
            c19941.Z$1 = z2;
            return c19941.invokeSuspend(Unit.f27308a);
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$startFlowStateCombineJob$1.java =====
package com.wispr.p010ui.bubble.usecase;

import android.os.SystemClock;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.shared.flow.FlowErrorType;
import com.wispr.shared.flow.FlowState;
import com.wispr.transcription.DictationStatus;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.w52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startFlowStateCombineJob$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {432}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$startFlowStateCombineJob$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$startFlowStateCombineJob$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$startFlowStateCombineJob$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new FlowBubbleUseCaseImpl$startFlowStateCombineJob$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((FlowBubbleUseCaseImpl$startFlowStateCombineJob$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StateFlow<DictationStatus> status = this.this$0.getDictationStateManager().getStatus();
            mutableStateFlow = this.this$0._uiFlowState;
            mutableStateFlow2 = this.this$0._pendingRepair;
            mutableStateFlow3 = this.this$0._isTextFieldFocused;
            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2 m15465h = FlowKt.m15465h(status, mutableStateFlow, mutableStateFlow2, mutableStateFlow3, new C19961(null));
            final FlowBubbleUseCaseImpl flowBubbleUseCaseImpl = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startFlowStateCombineJob$1.2
                public final Object emit(FlowState flowState, nv0<? super Unit> nv0Var) {
                    MutableStateFlow mutableStateFlow4;
                    MutableStateFlow mutableStateFlow5;
                    FlowBubbleUseCaseImpl.VisibilityEpoch visibilityEpoch;
                    long j;
                    mutableStateFlow4 = FlowBubbleUseCaseImpl.this._flowStateFlow;
                    boolean z = ((flowState instanceof FlowState.Idle) || ((FlowState) mutableStateFlow4.getValue()).getClass() == flowState.getClass()) ? false : true;
                    if (z) {
                        FlowBubbleUseCaseImpl.this.visibilityEpoch = new FlowBubbleUseCaseImpl.VisibilityEpoch(db0.m9156f(), SystemClock.elapsedRealtime());
                    }
                    if (flowState instanceof FlowState.Repair) {
                        j = FlowBubbleUseCaseImpl.this.pendingRepairPromotedAtMs;
                        if (j == 0) {
                            FlowBubbleUseCaseImpl.this.pendingRepairPromotedAtMs = SystemClock.elapsedRealtime();
                        }
                    }
                    mutableStateFlow5 = FlowBubbleUseCaseImpl.this._flowStateFlow;
                    mutableStateFlow5.setValue(flowState);
                    if (z) {
                        FlowBubbleUseCaseImpl flowBubbleUseCaseImpl2 = FlowBubbleUseCaseImpl.this;
                        visibilityEpoch = flowBubbleUseCaseImpl2.visibilityEpoch;
                        flowBubbleUseCaseImpl2.notifyOpportunityOpened(visibilityEpoch, flowState);
                    }
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((FlowState) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15465h.collect(flowCollector, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/shared/flow/FlowState;", "dictationStatus", "Lcom/wispr/transcription/DictationStatus;", "uiState", "pendingRepair", "Lcom/wispr/shared/flow/FlowState$Repair;", "isFocused", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startFlowStateCombineJob$1$1", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl$startFlowStateCombineJob$1$1 */
    public static final class C19961 extends SuspendLambda implements w52 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ boolean Z$0;
        int label;

        public C19961(nv0<? super C19961> nv0Var) {
            super(5, nv0Var);
        }

        public final Object invoke(DictationStatus dictationStatus, FlowState flowState, FlowState.Repair repair, boolean z, nv0<? super FlowState> nv0Var) {
            C19961 c19961 = new C19961(nv0Var);
            c19961.L$0 = dictationStatus;
            c19961.L$1 = flowState;
            c19961.L$2 = repair;
            c19961.Z$0 = z;
            return c19961.invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DictationStatus dictationStatus = (DictationStatus) this.L$0;
            FlowState flowState = (FlowState) this.L$1;
            FlowState.Repair repair = (FlowState.Repair) this.L$2;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            Objects.checkIndex(0, 7);
            if (dictationStatus != null) {
                if ((dictationStatus instanceof DictationStatus.Idle) || (dictationStatus instanceof DictationStatus.Dismissed)) {
                    return repair != null ? z ? repair : FlowState.Idle.INSTANCE : flowState;
                }
                if (dictationStatus instanceof DictationStatus.Initializing) {
                    return new FlowState.Recording(((DictationStatus.Initializing) dictationStatus).isHoldToDictate(), null, 2, null);
                }
                if (dictationStatus instanceof DictationStatus.Listening) {
                    return new FlowState.Recording(((DictationStatus.Listening) dictationStatus).isHoldToDictate(), null, 2, null);
                }
                if (dictationStatus instanceof DictationStatus.Processing) {
                    return new FlowState.Processing(((DictationStatus.Processing) dictationStatus).isHoldToDictate(), null, 2, null);
                }
                if (dictationStatus instanceof DictationStatus.Error) {
                    return new FlowState.Error(new FlowErrorType.FailedToTranscribe(null, null, 3, null), false, 2, null);
                }
            }
            ra0.m18540d();
            return null;
        }

        @Override // p000.w52
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return invoke((DictationStatus) obj, (FlowState) obj2, (FlowState.Repair) obj3, ((Boolean) obj4).booleanValue(), (nv0<? super FlowState>) obj5);
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1.java =====
package com.wispr.p010ui.bubble.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.bubble.usecase.FlowBubbleUseCaseImpl", m19201f = "FlowBubbleUseCaseImpl.kt", m19202l = {1015}, m19203m = "transcribeAndFormatFallback", m19204v = 2)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowBubbleUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, nv0<? super FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1> nv0Var) {
        super(nv0Var);
        this.this$0 = flowBubbleUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transcribeAndFormatFallback(null, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl.java =====
package com.wispr.p010ui.bubble.usecase;

import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FirstExternalDictationActivationGate;
import com.wispr.connectivity.ConnectivityManager;
import com.wispr.connectivity.ConnectivityState;
import com.wispr.data.experiment.ExperimentsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.data.transcription.FallbackReason;
import com.wispr.data.transcription.FileTranscribeResult;
import com.wispr.data.transcription.ServerTranscriptionStats;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.p010ui.accessibility.SystemUIEvent;
import com.wispr.p010ui.accessibility.ViewFocusConfidence;
import com.wispr.p010ui.bubble.AutoRevealInteractor;
import com.wispr.p010ui.bubble.BubbleRenderModel;
import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.FlowStateExtKt;
import com.wispr.p010ui.bubble.IconHorizontalPos;
import com.wispr.p010ui.bubble.IconVerticalPos;
import com.wispr.p010ui.bubble.IdleStateConfig;
import com.wispr.review.ReviewNudgeRepository;
import com.wispr.shared.analytics.ActivationMethod;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.BasetenNetworkMetrics;
import com.wispr.shared.analytics.PasteTextStatus;
import com.wispr.shared.flow.FlowBubbleStyle;
import com.wispr.shared.flow.FlowErrorType;
import com.wispr.shared.flow.FlowState;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.AudioEnqueueResult;
import com.wispr.transcription.DictationReliabilitySnapshot;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.DictationStateManagerKt;
import com.wispr.transcription.FileTranscribeTelemetry;
import com.wispr.transcription.LatencyTracker;
import com.wispr.transcription.StreamStallReason;
import com.wispr.transcription.TranscribeGrpcInteractor;
import com.wispr.transcription.TranscribeGrpcStreamResponse;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeInteractorKt;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.util.FlowLogger;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import com.wispr.util.SensitiveClipKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.u52;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000®\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ä\u00022\u00020\u0001:\u0004å\u0002ä\u0002Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0003\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020!¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020$¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001e¢\u0006\u0004\b,\u0010-J%\u00101\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0/0.¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b5\u00104J\u0010\u00106\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b6\u00104J\u0018\u00109\u001a\u00020\u001e2\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b9\u0010:J\u0018\u0010=\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;H\u0096@¢\u0006\u0004\b=\u0010>J \u0010A\u001a\u00020\u001e2\u0006\u0010?\u001a\u0002072\u0006\u0010@\u001a\u000207H\u0096@¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u001eH\u0096@¢\u0006\u0004\bC\u00104J\"\u0010F\u001a\u00020\u001e2\u0006\u0010D\u001a\u0002072\b\u0010E\u001a\u0004\u0018\u00010\u001cH\u0096@¢\u0006\u0004\bF\u0010GJT\u0010O\u001a\u00020\u001e2\b\u0010H\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010L\u001a\u0004\u0018\u0001072\b\b\u0002\u0010N\u001a\u00020MH\u0086@¢\u0006\u0004\bO\u0010PJ\u001a\u0010Q\u001a\u00020\u001e2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\bQ\u0010RJ \u0010V\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020S2\u0006\u0010U\u001a\u00020\u001cH\u0086@¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u001e¢\u0006\u0004\bX\u0010-J\u0017\u0010Z\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001cH\u0016¢\u0006\u0004\bZ\u0010 J\u0017\u0010\\\u001a\u00020\u001e2\u0006\u0010[\u001a\u000207H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u001eH\u0016¢\u0006\u0004\b^\u0010-J\u0010\u0010_\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b_\u00104J#\u0010e\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020`2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b¢\u0006\u0004\be\u0010fJ\r\u0010h\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u0018\u0010l\u001a\u00020\u001e2\u0006\u0010k\u001a\u00020jH\u0086@¢\u0006\u0004\bl\u0010mJ(\u0010q\u001a\u00020p2\u0006\u0010k\u001a\u00020j2\u000e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010nH\u0086@¢\u0006\u0004\bq\u0010rJ\u0018\u0010t\u001a\u00020\u001e2\u0006\u0010s\u001a\u00020\u001cH\u0086@¢\u0006\u0004\bt\u0010RJ]\u0010|\u001a\u00020\u001e2\b\u0010u\u001a\u0004\u0018\u00010\u001c2\b\u0010v\u001a\u0004\u0018\u00010\u001c2\b\u0010w\u001a\u0004\u0018\u00010\u001c2\b\u0010x\u001a\u0004\u0018\u00010\u001c2\b\u0010y\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010{\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010n¢\u0006\u0004\b|\u0010}J#\u0010\u0080\u0001\u001a\u00020!2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010\u007f\u001a\u00020~H\u0086@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\u001e¢\u0006\u0005\b\u0082\u0001\u0010-J\u0019\u0010\u0082\u0001\u001a\u00020\u001e2\u0007\u0010\u0083\u0001\u001a\u00020!¢\u0006\u0006\b\u0082\u0001\u0010\u0084\u0001J\u001b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0010\u0010\u008a\u0001\u001a\u000207¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u001e¢\u0006\u0005\b\u008c\u0001\u0010-J\u000f\u0010\u008d\u0001\u001a\u00020\u001e¢\u0006\u0005\b\u008d\u0001\u0010-J\u0013\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0090\u0001J\u000f\u0010\u0092\u0001\u001a\u00020\u001e¢\u0006\u0005\b\u0092\u0001\u0010-J$\u0010\u0095\u0001\u001a\u00020\u001e2\u0007\u0010\u0093\u0001\u001a\u0002072\u0007\u0010\u0094\u0001\u001a\u000207H\u0086@¢\u0006\u0005\b\u0095\u0001\u0010BJ,\u0010\u0096\u0001\u001a\u00020p2\u0006\u0010k\u001a\u00020j2\u0010\b\u0002\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010nH\u0086@¢\u0006\u0005\b\u0096\u0001\u0010rJ#\u0010\u009a\u0001\u001a\u00020\u001e2\b\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u001c¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009e\u0001\u001a\u00020\u001e2\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0086@¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u000f\u0010 \u0001\u001a\u00020\u001e¢\u0006\u0005\b \u0001\u0010-J\u000f\u0010¡\u0001\u001a\u00020\u001e¢\u0006\u0005\b¡\u0001\u0010-J\u001d\u0010¤\u0001\u001a\u00020\u001e2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0086@¢\u0006\u0006\b¤\u0001\u0010¥\u0001Jo\u0010\u00ad\u0001\u001a\u00020\u001e2\b\u0010Y\u001a\u0004\u0018\u00010\u001c2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010§\u0001\u001a\u0004\u0018\u00010\u001c2\f\b\u0002\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00012\t\b\u0002\u0010ª\u0001\u001a\u0002072\t\b\u0002\u0010«\u0001\u001a\u0002072\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010\u001c¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0018\u0010¯\u0001\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020S¢\u0006\u0006\b¯\u0001\u0010°\u0001J»\u0002\u0010Â\u0001\u001a\u00020\u001e2\b\u0010Y\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010±\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010²\u0001\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010³\u0001\u001a\u0004\u0018\u00010\u001c2\f\b\u0002\u0010´\u0001\u001a\u0005\u0018\u00010¨\u00012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010¦\u0001\u001a\u0004\u0018\u00010\u001c2\t\b\u0002\u0010µ\u0001\u001a\u0002072\t\b\u0002\u0010¶\u0001\u001a\u0002072\u0017\b\u0002\u0010V\u001a\u0011\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001e\u0018\u00010·\u00012\u001e\b\u0002\u0010¹\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001e\u0018\u00010¸\u00012\u000b\b\u0002\u0010º\u0001\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010L\u001a\u0004\u0018\u0001072\u000b\b\u0002\u0010»\u0001\u001a\u0004\u0018\u00010M2\u000b\b\u0002\u0010¼\u0001\u001a\u0004\u0018\u00010\u001c2\f\b\u0002\u0010¾\u0001\u001a\u0005\u0018\u00010½\u00012&\u0010Á\u0001\u001a!\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002070¿\u0001\u0012\u0007\u0012\u0005\u0018\u00010À\u00010¸\u0001H\u0086@¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0012\u0010Ä\u0001\u001a\u00020`H\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J&\u0010Ê\u0001\u001a\u00020\u001e2\b\u0010Ç\u0001\u001a\u00030Æ\u00012\b\u0010É\u0001\u001a\u00030È\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\bÌ\u0001\u0010-J\u0011\u0010Í\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\bÍ\u0001\u0010-J\u0011\u0010Î\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\bÎ\u0001\u0010-J\u0011\u0010Ï\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\bÏ\u0001\u0010-J\u001c\u0010Ò\u0001\u001a\u0002072\b\u0010Ñ\u0001\u001a\u00030Ð\u0001H\u0002¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J4\u0010Õ\u0001\u001a\u00020\u001e2 \u0010Ô\u0001\u001a\u001b\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001e0¿\u0001\u0012\u0007\u0012\u0005\u0018\u00010À\u00010·\u0001H\u0002¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001b\u0010Ø\u0001\u001a\u00020\u001e2\u0007\u0010×\u0001\u001a\u000207H\u0082@¢\u0006\u0005\bØ\u0001\u0010:JÈ\u0001\u0010â\u0001\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001c2\u0007\u0010Ù\u0001\u001a\u00020M2\u0007\u0010Ú\u0001\u001a\u00020$2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001c2\f\b\u0002\u0010´\u0001\u001a\u0005\u0018\u00010¨\u00012\u000b\b\u0002\u0010Û\u0001\u001a\u0004\u0018\u00010$2\u000b\b\u0002\u0010³\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010Ü\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010Ý\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010Þ\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010º\u0001\u001a\u0004\u0018\u00010$2\f\b\u0002\u0010à\u0001\u001a\u0005\u0018\u00010ß\u00012\u000b\b\u0002\u0010á\u0001\u001a\u0004\u0018\u0001072\u000b\b\u0002\u0010»\u0001\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0006\bâ\u0001\u0010ã\u0001J°\u0001\u0010ä\u0001\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001c2\t\u0010±\u0001\u001a\u0004\u0018\u00010\u001c2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u001c2\u0007\u0010Ù\u0001\u001a\u00020M2\t\u0010³\u0001\u001a\u0004\u0018\u00010\u001c2\n\u0010´\u0001\u001a\u0005\u0018\u00010¨\u00012\t\u0010§\u0001\u001a\u0004\u0018\u00010\u001c2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u001c2\t\u0010Ý\u0001\u001a\u0004\u0018\u00010\u001c2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010¼\u0001\u001a\u0004\u0018\u00010\u001c2\f\b\u0002\u0010¾\u0001\u001a\u0005\u0018\u00010½\u0001H\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001JM\u0010æ\u0001\u001a\u00020\u001e2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010§\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010N\u001a\u00020M2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u0011\u0010è\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0005\bè\u0001\u0010-J\"\u0010é\u0001\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020S2\u0006\u0010Y\u001a\u00020\u001cH\u0002¢\u0006\u0006\bé\u0001\u0010ê\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010ë\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010ì\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010í\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010î\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010ï\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010ð\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010ñ\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010ò\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010ó\u0001R\u001a\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000f\n\u0005\b\u0015\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001R\u001a\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000f\n\u0005\b\u0017\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R\u001c\u0010\u0019\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u000e\n\u0005\b\u0019\u0010ú\u0001\u0012\u0005\bû\u0001\u0010-R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0019\u0010ÿ\u0001\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0019\u0010\u0081\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0018\u0010\u0083\u0002\u001a\u00030À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001b\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001b\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0086\u0002R\u001e\u0010\u0089\u0002\u001a\t\u0012\u0004\u0012\u0002070\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\"\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u0002070b8\u0006¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001e\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u0002070\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u008a\u0002R\"\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u0002070b8\u0006¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u008c\u0002\u001a\u0006\b\u0090\u0002\u0010\u008e\u0002R\u001c\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0019\u0010\u0094\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0082\u0002R\u0018\u0010\u0096\u0002\u001a\u00030\u0095\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u001e\u0010\u0098\u0002\u001a\t\u0012\u0004\u0012\u00020c0\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u008a\u0002R\"\u0010\u0099\u0002\u001a\b\u0012\u0004\u0012\u00020c0b8\u0006¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010\u008c\u0002\u001a\u0006\b\u009a\u0002\u0010\u008e\u0002R\u001c\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0093\u0002R\u001e\u0010\u009c\u0002\u001a\t\u0012\u0004\u0012\u00020g0\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u008a\u0002R\"\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020g0b8\u0006¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u008c\u0002\u001a\u0006\b\u009e\u0002\u0010\u008e\u0002R\u001f\u0010\u009f\u0002\u001a\n\u0012\u0005\u0012\u00030È\u00010\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010\u008a\u0002R \u0010 \u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0002\u0010\u008a\u0002R\u001a\u0010¡\u0002\u001a\u00030Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002RG\u0010¤\u0002\u001a \u0012\u0005\u0012\u00030Æ\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u001e\u0018\u00010£\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002\"\u0006\b¨\u0002\u0010©\u0002R8\u0010ª\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001e\u0018\u00010·\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0002\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010Ö\u0001R\u0019\u0010¯\u0002\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u0019\u0010±\u0002\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010°\u0002R*\u0010²\u0002\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b²\u0002\u0010\u0086\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0005\bµ\u0002\u0010 R\u001e\u0010¶\u0002\u001a\t\u0012\u0004\u0012\u0002070\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010\u008a\u0002R\u001b\u0010·\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010¸\u0002R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010¸\u0002R\u0019\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010¹\u0002R\u001f\u0010º\u0002\u001a\n\u0012\u0005\u0012\u00030È\u00010\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0002\u0010\u008a\u0002R#\u0010»\u0002\u001a\t\u0012\u0005\u0012\u00030È\u00010b8\u0006¢\u0006\u0010\n\u0006\b»\u0002\u0010\u008c\u0002\u001a\u0006\b¼\u0002\u0010\u008e\u0002R\u001c\u0010½\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0002\u0010\u0093\u0002R\u001f\u0010¿\u0002\u001a\n\u0012\u0005\u0012\u00030¾\u00020\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0002\u0010\u008a\u0002R&\u0010À\u0002\u001a\t\u0012\u0005\u0012\u00030¾\u00020b8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÀ\u0002\u0010\u008c\u0002\u001a\u0006\bÁ\u0002\u0010\u008e\u0002R\u001c\u0010Â\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010\u0093\u0002R,\u0010Å\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030Ã\u0002\u0012\u0005\u0012\u00030Ä\u00020.0\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010\u008a\u0002R0\u0010Æ\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030Ã\u0002\u0012\u0005\u0012\u00030Ä\u00020.0b8\u0006¢\u0006\u0010\n\u0006\bÆ\u0002\u0010\u008c\u0002\u001a\u0006\bÇ\u0002\u0010\u008e\u0002R(\u0010È\u0002\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÈ\u0002\u0010\u0082\u0002\u001a\u0006\bÈ\u0002\u0010\u008b\u0001\"\u0005\bÉ\u0002\u0010]R2\u0010Ë\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010Ê\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0002\u0010Ì\u0002\u001a\u0006\bÍ\u0002\u0010Î\u0002\"\u0006\bÏ\u0002\u0010Ð\u0002R#\u0010Ò\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0Ñ\u00028\u0006¢\u0006\u0010\n\u0006\bÒ\u0002\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u0015\u0010Ø\u0002\u001a\u00030Æ\u00018F¢\u0006\b\u001a\u0006\bÖ\u0002\u0010×\u0002R\u001a\u0010Ú\u0002\u001a\b\u0012\u0004\u0012\u0002070b8F¢\u0006\b\u001a\u0006\bÙ\u0002\u0010\u008e\u0002R\u001e\u0010Ý\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Û\u00020Ñ\u00028F¢\u0006\b\u001a\u0006\bÜ\u0002\u0010Õ\u0002R\u001b\u0010à\u0002\u001a\t\u0012\u0005\u0012\u00030Þ\u00020b8F¢\u0006\b\u001a\u0006\bß\u0002\u0010\u008e\u0002R\u001b\u0010ã\u0002\u001a\t\u0012\u0005\u0012\u00030á\u00020b8F¢\u0006\b\u001a\u0006\bâ\u0002\u0010\u008e\u0002¨\u0006æ\u0002"}, m14736d2 = {"Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCase;", "Lcom/wispr/ui/bubble/AutoRevealInteractor;", "autoRevealInteractor", "Lcom/wispr/data/experiment/ExperimentsInteractor;", "experimentsInteractor", "Lcom/wispr/transcription/TranscribeInteractor;", "transcribeInteractor", "Lcom/wispr/transcription/TranscribeGrpcInteractor;", "transcribeGrpcInteractor", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "localDataRetentionRepository", "Lcom/wispr/review/ReviewNudgeRepository;", "reviewNudgeRepository", "Lcom/wispr/connectivity/ConnectivityManager;", "connectivityManager", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Lcom/wispr/ui/bubble/AutoRevealInteractor;Lcom/wispr/data/experiment/ExperimentsInteractor;Lcom/wispr/transcription/TranscribeInteractor;Lcom/wispr/transcription/TranscribeGrpcInteractor;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/data/retention/LocalDataRetentionRepository;Lcom/wispr/review/ReviewNudgeRepository;Lcom/wispr/connectivity/ConnectivityManager;Lcom/wispr/transcription/DictationStateManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "epochId", "", "notifyRenderConfirmed", "(Ljava/lang/String;)V", "", "pendingRepairDurationMs", "()J", "", "contentTextLength", "axContextTimeMs", "updateContextCaptureAnalytics", "(IJ)V", "nounCount", "updateAxContextLength", "(I)V", "clearContextAwarenessAnalytics", "()V", "Lkotlin/Pair;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wispr/transcription/TranscribeGrpcStreamResponse;", "createGrpcSessionChannels", "()Lkotlin/Pair;", "cancelDictation", "(Lnv0;)Ljava/lang/Object;", "hideFlowBubble", "revealFlowBubble", "", "focused", "clearRepairToFocusAware", "(ZLnv0;)Ljava/lang/Object;", "Lcom/wispr/shared/flow/FlowState$Repair;", "repair", "setRepairState", "(Lcom/wispr/shared/flow/FlowState$Repair;Lnv0;)Ljava/lang/Object;", "didLongPress", "useGrpcStream", "startDictation", "(ZZLnv0;)Ljava/lang/Object;", "stopDictation", "holdToDictate", "message", "transcribe", "(ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "lastRecordingFilePath", "transcriptionId", "appName", "appURL", "isHoldToDictate", "Lcom/wispr/shared/analytics/PasteTextStatus;", "pasteTextStatus", "onError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/wispr/shared/analytics/PasteTextStatus;Lnv0;)Ljava/lang/Object;", "showTranscriptionError", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "failedText", "onPasteError", "(Landroid/content/Context;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "recordDictationStartupFailureForNudge", AudioSharingTelemetry.Content.TEXT, "onTextInserted", "confirmedSuccess", "onInsertionVerificationComplete", "(Z)V", "showCopyButtonWithAutoDismiss", "getLastTranscribedText", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/flow/StateFlow;", "", "levelFlow", "collectForAudioLevel", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/StateFlow;)V", "Lcom/wispr/shared/flow/FlowBubbleStyle;", "flowBarStyle", "()Lcom/wispr/shared/flow/FlowBubbleStyle;", "Ljava/io/File;", "file", "transcribeAudioFile", "(Ljava/io/File;Lnv0;)Ljava/lang/Object;", "", "axContextWords", "Lcom/wispr/transcription/TranscribeInteractor$FileTranscribeOutcome;", "transcribeFileForRetry", "(Ljava/io/File;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "filePath", "setRetryLoading", "packageName", "browserUrl", "textBeforeCursor", "textAfterCursor", "selectedText", "nearestTexts", "parsedNames", "sendGrpcContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/wispr/transcription/DictationReliabilitySnapshot;", "reliabilitySnapshot", "connectGrpcStream", "(Ljava/lang/String;Lcom/wispr/transcription/DictationReliabilitySnapshot;Lnv0;)Ljava/lang/Object;", "disconnectGrpcStream", "expectedGeneration", "(J)V", "", "audioData", "Lcom/wispr/transcription/AudioEnqueueResult;", "enqueueAudio", "([B)Lcom/wispr/transcription/AudioEnqueueResult;", "sendCommit", "()Z", "signalEndOfAudio", "warmGrpcConnection", "Lcom/wispr/transcription/StreamStallReason;", "consumeStreamStallReason", "()Lcom/wispr/transcription/StreamStallReason;", "consumeStreamDegradedReason", "markRecordingStop", "isToTheRightOfCenter", "isAboveTheCenter", "updateIconPos", "transcribeAndFormatFallback", "Lcom/wispr/data/transcription/FallbackReason;", "reason", "errorMessage", "setGrpcFallbackInfo", "(Lcom/wispr/data/transcription/FallbackReason;Ljava/lang/String;)V", "Lcom/wispr/ui/accessibility/SystemUIEvent$SystemFocusUIEvent;", "systemUIEvent", "handleSystemUIEvent", "(Lcom/wispr/ui/accessibility/SystemUIEvent$SystemFocusUIEvent;Lnv0;)Ljava/lang/Object;", "destroy", "reinitialize", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "uiEvent", "onUIEvent", "(Lcom/wispr/ui/bubble/FlowBubbleUIEvent;Lnv0;)Ljava/lang/Object;", "audioFilePath", "appBundleId", "", "audioDurationSeconds", "insertionFailed", "skipWordCount", "statusOverride", "saveTranscriptionToHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;ZZLjava/lang/String;Ljava/lang/String;)V", "onCopyButtonClicked", "(Landroid/content/Context;)V", "asrText", "llmText", "detectedLanguage", "audioDuration", "saveHistory", "isFinalInsertion", "Lkotlin/Function1;", "Lkotlin/Function2;", "onSuccess", "fallbackLevel", "serverStatus", "serverFinalizedText", "Lcom/wispr/data/transcription/ServerTranscriptionStats;", "serverStats", "Lnv0;", "", "insertTextOperation", "handleTranscribeResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/wispr/shared/analytics/PasteTextStatus;Ljava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;Lkotlin/jvm/functions/Function2;Lnv0;)Ljava/lang/Object;", "newUseCaseScope", "()Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl$VisibilityEpoch;", "epoch", "Lcom/wispr/shared/flow/FlowState;", "newState", "notifyOpportunityOpened", "(Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl$VisibilityEpoch;Lcom/wispr/shared/flow/FlowState;)V", "startCombineJobs", "startFlowStateCombineJob", "startBubbleRenderModelCombineJob", "recordTerminalFailureForNudge", "Lcom/wispr/ui/accessibility/SystemUIEvent$SystemFocusUIEvent$ViewFocused;", "event", "isHighConfidenceFocus", "(Lcom/wispr/ui/accessibility/SystemUIEvent$SystemFocusUIEvent$ViewFocused;)Z", "block", "launchPersistence", "(Lkotlin/jvm/functions/Function1;)V", "submit", "stopHoldToDictate", "status", "numberOfWords", "characterCount", DiagnosticsEntry.TIMESTAMP_KEY, "fallbackReason", "fallbackErrorMessage", "Lcom/wispr/shared/analytics/BasetenNetworkMetrics;", "basetenNetworkMetrics", "isHoldToDictateOverride", "sendAnalyticsPasteText", "(Ljava/lang/String;Lcom/wispr/shared/analytics/PasteTextStatus;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/wispr/shared/analytics/BasetenNetworkMetrics;Ljava/lang/Boolean;Lcom/wispr/shared/analytics/PasteTextStatus;)V", "saveTranscriptionHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/shared/analytics/PasteTextStatus;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/data/transcription/ServerTranscriptionStats;)V", "saveFailedTranscriptionHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/shared/analytics/PasteTextStatus;Ljava/lang/String;)V", "dismissCopyButton", "copyTextToClipboard", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/wispr/ui/bubble/AutoRevealInteractor;", "Lcom/wispr/data/experiment/ExperimentsInteractor;", "Lcom/wispr/transcription/TranscribeInteractor;", "Lcom/wispr/transcription/TranscribeGrpcInteractor;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "Lcom/wispr/review/ReviewNudgeRepository;", "Lcom/wispr/connectivity/ConnectivityManager;", "getConnectivityManager", "()Lcom/wispr/connectivity/ConnectivityManager;", "Lcom/wispr/transcription/DictationStateManager;", "getDictationStateManager", "()Lcom/wispr/transcription/DictationStateManager;", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDispatcher$annotations", "Lcom/wispr/analytics/FirstExternalDictationActivationGate;", "firstExternalDictationActivationGate", "Lcom/wispr/analytics/FirstExternalDictationActivationGate;", "useCaseScope", "Lkotlinx/coroutines/CoroutineScope;", "isDestroyed", "Z", "stateLock", "Ljava/lang/Object;", "lastTranscribedText", "Ljava/lang/String;", "lastTranscriptionId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_showCopyButton", "Lkotlinx/coroutines/flow/MutableStateFlow;", "showCopyButtonFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getShowCopyButtonFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_isSearchField", "isSearchFieldFlow", "Lkotlinx/coroutines/Job;", "copyButtonTimerJob", "Lkotlinx/coroutines/Job;", "pendingVerification", "Lcom/wispr/transcription/LatencyTracker;", "endToEndLatencyTracker", "Lcom/wispr/transcription/LatencyTracker;", "_audioLevelFlow", "audioLevelFlow", "getAudioLevelFlow", "audioLevelJob", "_barStyleFlow", "barStyleFlow", "getBarStyleFlow", "_uiFlowState", "_pendingRepair", "visibilityEpoch", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl$VisibilityEpoch;", "Lkotlin/Function3;", "onOpportunityOpened", "Lu52;", "getOnOpportunityOpened", "()Lu52;", "setOnOpportunityOpened", "(Lu52;)V", "onBubbleRenderConfirmed", "Lkotlin/jvm/functions/Function1;", "getOnBubbleRenderConfirmed", "()Lkotlin/jvm/functions/Function1;", "setOnBubbleRenderConfirmed", "pendingRepairSetAtMs", "J", "pendingRepairPromotedAtMs", "currentPackageName", "getCurrentPackageName", "()Ljava/lang/String;", "setCurrentPackageName", "_isTextFieldFocused", "axContextLength", "Ljava/lang/Integer;", "Ljava/lang/Long;", "_flowStateFlow", "flowStateFlow", "getFlowStateFlow", "flowStateCombineJob", "Lcom/wispr/ui/bubble/BubbleRenderModel;", "_bubbleRenderModelFlow", "bubbleRenderModelFlow", "getBubbleRenderModelFlow", "bubbleRenderModelCombineJob", "Lcom/wispr/ui/bubble/IconHorizontalPos;", "Lcom/wispr/ui/bubble/IconVerticalPos;", "iconHorizontalPosFlow", "iconPosFlow", "getIconPosFlow", "isDictationStarting", "setDictationStarting", "Lkotlin/Function0;", "onBubbleHiddenDuringDictation", "Lkotlin/jvm/functions/Function0;", "getOnBubbleHiddenDuringDictation", "()Lkotlin/jvm/functions/Function0;", "setOnBubbleHiddenDuringDictation", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "resetPositionFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "getResetPositionFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "getCurrentEpoch", "()Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl$VisibilityEpoch;", "currentEpoch", "getAutoRevealStateFlow", "autoRevealStateFlow", "Lcom/wispr/data/transcription/FileTranscribeResult;", "getFileTranscriptionFlow", "fileTranscriptionFlow", "Lcom/wispr/connectivity/ConnectivityState;", "getConnectivityStateFlow", "connectivityStateFlow", "Lcom/wispr/transcription/TranscribeGrpcInteractor$State;", "getGrpcInteractorState", "grpcInteractorState", "Companion", "VisibilityEpoch", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl implements FlowBubbleUseCase {
    private static final long COPY_BUTTON_TIMEOUT_MS = 5000;
    private static final long DB_QUERY_TIMEOUT_MS = 500;
    private static final long VERIFICATION_SAFETY_TIMEOUT_MS = 2000;
    private final MutableStateFlow<Float> _audioLevelFlow;
    private final MutableStateFlow<FlowBubbleStyle> _barStyleFlow;
    private final MutableStateFlow<BubbleRenderModel> _bubbleRenderModelFlow;
    private final MutableStateFlow<FlowState> _flowStateFlow;
    private final MutableStateFlow<Boolean> _isSearchField;
    private final MutableStateFlow<Boolean> _isTextFieldFocused;
    private final MutableStateFlow<FlowState.Repair> _pendingRepair;
    private final MutableStateFlow<Boolean> _showCopyButton;
    private final MutableStateFlow<FlowState> _uiFlowState;
    private final AnalyticsInteractor analyticsInteractor;
    private final StateFlow<Float> audioLevelFlow;
    private volatile Job audioLevelJob;
    private final AutoRevealInteractor autoRevealInteractor;
    private volatile Integer axContextLength;
    private volatile Long axContextTimeMs;
    private final StateFlow<FlowBubbleStyle> barStyleFlow;
    private volatile Job bubbleRenderModelCombineJob;
    private final StateFlow<BubbleRenderModel> bubbleRenderModelFlow;
    private final ConnectivityManager connectivityManager;
    private volatile Integer contentTextLength;
    private volatile Job copyButtonTimerJob;
    private volatile String currentPackageName;
    private final DictationStateManager dictationStateManager;
    private final CoroutineDispatcher dispatcher;
    private final LatencyTracker endToEndLatencyTracker;
    private final ExperimentsInteractor experimentsInteractor;
    private final FirstExternalDictationActivationGate firstExternalDictationActivationGate;
    private volatile Job flowStateCombineJob;
    private final StateFlow<FlowState> flowStateFlow;
    private final MutableStateFlow<Pair<IconHorizontalPos, IconVerticalPos>> iconHorizontalPosFlow;
    private final StateFlow<Pair<IconHorizontalPos, IconVerticalPos>> iconPosFlow;
    private volatile boolean isDestroyed;
    private volatile boolean isDictationStarting;
    private final StateFlow<Boolean> isSearchFieldFlow;
    private volatile String lastTranscribedText;
    private volatile String lastTranscriptionId;
    private final LocalDataRetentionRepository localDataRetentionRepository;
    private Function0<Unit> onBubbleHiddenDuringDictation;
    private volatile Function1<? super String, Unit> onBubbleRenderConfirmed;
    private volatile u52 onOpportunityOpened;
    private volatile long pendingRepairPromotedAtMs;
    private volatile long pendingRepairSetAtMs;
    private volatile boolean pendingVerification;
    private final MutableSharedFlow<Unit> resetPositionFlow;
    private final ReviewNudgeRepository reviewNudgeRepository;
    private final SharedPrefsManager sharedPrefsManager;
    private final StateFlow<Boolean> showCopyButtonFlow;
    private final Object stateLock;
    private final TranscribeGrpcInteractor transcribeGrpcInteractor;
    private final TranscribeInteractor transcribeInteractor;
    private final TranscribeRepository transcribeRepository;
    private volatile CoroutineScope useCaseScope;
    private volatile VisibilityEpoch visibilityEpoch;
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl$VisibilityEpoch;", "", DiagnosticsEntry.ID_KEY, "", "sentAtMs", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getSentAtMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class VisibilityEpoch {
        public static final int $stable = 0;
        private final String id;
        private final long sentAtMs;

        public VisibilityEpoch(String str, long j) {
            str.getClass();
            this.id = str;
            this.sentAtMs = j;
        }

        public static /* synthetic */ VisibilityEpoch copy$default(VisibilityEpoch visibilityEpoch, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = visibilityEpoch.id;
            }
            if ((i & 2) != 0) {
                j = visibilityEpoch.sentAtMs;
            }
            return visibilityEpoch.copy(str, j);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final long getSentAtMs() {
            return this.sentAtMs;
        }

        public final VisibilityEpoch copy(String id, long sentAtMs) {
            id.getClass();
            return new VisibilityEpoch(id, sentAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VisibilityEpoch)) {
                return false;
            }
            VisibilityEpoch visibilityEpoch = (VisibilityEpoch) other;
            return Intrinsics.m14858c(this.id, visibilityEpoch.id) && this.sentAtMs == visibilityEpoch.sentAtMs;
        }

        public final String getId() {
            return this.id;
        }

        public final long getSentAtMs() {
            return this.sentAtMs;
        }

        public int hashCode() {
            return Long.hashCode(this.sentAtMs) + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "VisibilityEpoch(id=" + this.id + ", sentAtMs=" + this.sentAtMs + ")";
        }
    }

    public FlowBubbleUseCaseImpl(AutoRevealInteractor autoRevealInteractor, ExperimentsInteractor experimentsInteractor, TranscribeInteractor transcribeInteractor, TranscribeGrpcInteractor transcribeGrpcInteractor, SharedPrefsManager sharedPrefsManager, AnalyticsInteractor analyticsInteractor, TranscribeRepository transcribeRepository, LocalDataRetentionRepository localDataRetentionRepository, ReviewNudgeRepository reviewNudgeRepository, ConnectivityManager connectivityManager, DictationStateManager dictationStateManager, CoroutineDispatcher coroutineDispatcher) {
        autoRevealInteractor.getClass();
        experimentsInteractor.getClass();
        transcribeInteractor.getClass();
        transcribeGrpcInteractor.getClass();
        sharedPrefsManager.getClass();
        analyticsInteractor.getClass();
        transcribeRepository.getClass();
        localDataRetentionRepository.getClass();
        reviewNudgeRepository.getClass();
        connectivityManager.getClass();
        dictationStateManager.getClass();
        coroutineDispatcher.getClass();
        this.autoRevealInteractor = autoRevealInteractor;
        this.experimentsInteractor = experimentsInteractor;
        this.transcribeInteractor = transcribeInteractor;
        this.transcribeGrpcInteractor = transcribeGrpcInteractor;
        this.sharedPrefsManager = sharedPrefsManager;
        this.analyticsInteractor = analyticsInteractor;
        this.transcribeRepository = transcribeRepository;
        this.localDataRetentionRepository = localDataRetentionRepository;
        this.reviewNudgeRepository = reviewNudgeRepository;
        this.connectivityManager = connectivityManager;
        this.dictationStateManager = dictationStateManager;
        this.dispatcher = coroutineDispatcher;
        this.firstExternalDictationActivationGate = new FirstExternalDictationActivationGate(sharedPrefsManager);
        this.useCaseScope = newUseCaseScope();
        this.stateLock = new Object();
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(bool);
        this._showCopyButton = m15518a;
        this.showCopyButtonFlow = FlowKt.m15459b(m15518a);
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(bool);
        this._isSearchField = m15518a2;
        this.isSearchFieldFlow = FlowKt.m15459b(m15518a2);
        this.endToEndLatencyTracker = new LatencyTracker();
        MutableStateFlow<Float> m15518a3 = StateFlowKt.m15518a(Float.valueOf(0.0f));
        this._audioLevelFlow = m15518a3;
        this.audioLevelFlow = FlowKt.m15459b(m15518a3);
        MutableStateFlow<FlowBubbleStyle> m15518a4 = StateFlowKt.m15518a(flowBarStyle());
        this._barStyleFlow = m15518a4;
        this.barStyleFlow = FlowKt.m15459b(m15518a4);
        FlowState.Idle idle = FlowState.Idle.INSTANCE;
        this._uiFlowState = StateFlowKt.m15518a(idle);
        this._pendingRepair = StateFlowKt.m15518a(null);
        this.visibilityEpoch = new VisibilityEpoch("", 0L);
        this._isTextFieldFocused = StateFlowKt.m15518a(bool);
        MutableStateFlow<FlowState> m15518a5 = StateFlowKt.m15518a(idle);
        this._flowStateFlow = m15518a5;
        this.flowStateFlow = FlowKt.m15459b(m15518a5);
        MutableStateFlow<BubbleRenderModel> m15518a6 = StateFlowKt.m15518a(BubbleRenderModel.INSTANCE.getInitial());
        this._bubbleRenderModelFlow = m15518a6;
        this.bubbleRenderModelFlow = FlowKt.m15459b(m15518a6);
        startCombineJobs();
        MutableStateFlow<Pair<IconHorizontalPos, IconVerticalPos>> m15518a7 = StateFlowKt.m15518a(new Pair(IconHorizontalPos.Left, IconVerticalPos.Bottom));
        this.iconHorizontalPosFlow = m15518a7;
        this.iconPosFlow = FlowKt.m15459b(m15518a7);
        this.resetPositionFlow = SharedFlowKt.m15509b(0, 1, null, 5);
    }

    private final void copyTextToClipboard(Context context, String text) {
        Object systemService = context.getSystemService("clipboard");
        systemService.getClass();
        ((ClipboardManager) systemService).setPrimaryClip(SensitiveClipKt.sensitivePlainTextClip("Wispr Flow", text));
    }

    private final void dismissCopyButton() {
        this._showCopyButton.setValue(Boolean.FALSE);
        Job job = this.copyButtonTimerJob;
        if (job != null) {
            job.mo15328e(null);
        }
    }

    private static /* synthetic */ void getDispatcher$annotations() {
    }

    private final boolean isHighConfidenceFocus(SystemUIEvent.SystemFocusUIEvent.ViewFocused event) {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, false) ? event.getConfidence() != ViewFocusConfidence.SoftKeyboardVisible : event.getConfidence() != ViewFocusConfidence.EditableFocused;
    }

    private final void launchPersistence(Function1<? super nv0<? super Unit>, ? extends Object> block) {
        if (this.isDestroyed || !CoroutineScopeKt.m15290d(this.useCaseScope)) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "launchPersistence: scope is cancelled, persistence operation dropped", (Throwable) null, 4, (Object) null);
        } else {
            BuildersKt.m15240d(this.useCaseScope, NonCancellable.f28653d, null, new FlowBubbleUseCaseImpl$launchPersistence$1(block, null), 2);
        }
    }

    private final CoroutineScope newUseCaseScope() {
        return CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), this.dispatcher));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOpportunityOpened(VisibilityEpoch epoch, FlowState newState) {
        if (this.isDestroyed) {
            return;
        }
        try {
            u52 u52Var = this.onOpportunityOpened;
            if (u52Var != null) {
                u52Var.invoke(epoch, newState.getClass().getSimpleName(), this.currentPackageName);
            }
        } catch (Exception e) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("notifyOpportunityOpened failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }

    public static /* synthetic */ Object onError$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, String str, String str2, String str3, String str4, Boolean bool, PasteTextStatus pasteTextStatus, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            pasteTextStatus = PasteTextStatus.ERROR;
        }
        return flowBubbleUseCaseImpl.onError(str, str2, str3, str4, bool, pasteTextStatus, nv0Var);
    }

    private final void recordTerminalFailureForNudge() {
        this.reviewNudgeRepository.recordFailedDictation();
    }

    private final void saveFailedTranscriptionHistory(String audioFilePath, String appBundleId, String errorMessage, PasteTextStatus pasteTextStatus, String transcriptionId) {
        long currentTimeMillis = System.currentTimeMillis();
        launchPersistence(new FlowBubbleUseCaseImpl$saveFailedTranscriptionHistory$1(this, new TranscriptionHistoryEntity(transcriptionId == null ? db0.m9156f() : transcriptionId, currentTimeMillis, Long.valueOf(currentTimeMillis), null, null, null, null, null, audioFilePath, appBundleId, pasteTextStatus == PasteTextStatus.EMPTY ? TranscribeRepository.EMPTY_TRANSCRIPTION_STATUS : TranscribeRepository.FAILED_TRANSCRIPTION_STATUS, errorMessage, null, null, currentTimeMillis, false, 0, null, null, null, null, null, 4161536, null), null));
    }

    public static /* synthetic */ void saveFailedTranscriptionHistory$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, String str, String str2, String str3, PasteTextStatus pasteTextStatus, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = "Transcription failed";
        }
        if ((i & 8) != 0) {
            pasteTextStatus = PasteTextStatus.ERROR;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        flowBubbleUseCaseImpl.saveFailedTranscriptionHistory(str, str2, str3, pasteTextStatus, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveTranscriptionHistory(String text, String asrText, String llmText, PasteTextStatus status, String detectedLanguage, Double audioDuration, String appBundleId, String audioFilePath, String fallbackReason, String fallbackErrorMessage, String transcriptionId, String errorMessage, String serverFinalizedText, ServerTranscriptionStats serverStats) {
        this.lastTranscriptionId = transcriptionId;
        long currentTimeMillis = System.currentTimeMillis();
        launchPersistence(new FlowBubbleUseCaseImpl$saveTranscriptionHistory$1(this, new TranscriptionHistoryEntity(transcriptionId == null ? db0.m9156f() : transcriptionId, currentTimeMillis, Long.valueOf(currentTimeMillis), audioDuration, asrText == null ? text : asrText, llmText == null ? text : llmText, text, detectedLanguage, audioFilePath, appBundleId, status.getValue(), errorMessage, fallbackReason, fallbackErrorMessage, currentTimeMillis, false, 0, serverFinalizedText, serverStats != null ? serverStats.getTranscriptOrigin() : null, serverStats != null ? serverStats.getCalledExternalAsr() : null, serverStats != null ? serverStats.getNumWordsCorrected() : null, serverStats != null ? serverStats.getNumDictionaryReplacements() : null, 98304, null), null));
    }

    public static /* synthetic */ void saveTranscriptionToHistory$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, String str, String str2, String str3, Double d, boolean z, boolean z2, String str4, String str5, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            d = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        flowBubbleUseCaseImpl.saveTranscriptionToHistory(str, str2, str3, d, z, z2, str4, str5);
    }

    private final void sendAnalyticsPasteText(String text, PasteTextStatus status, int numberOfWords, String appName, String appURL, Double audioDuration, Integer characterCount, String detectedLanguage, String timestamp, String fallbackReason, String fallbackErrorMessage, Integer fallbackLevel, BasetenNetworkMetrics basetenNetworkMetrics, Boolean isHoldToDictateOverride, PasteTextStatus serverStatus) {
        boolean booleanValue;
        double d = -(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3600000.0d);
        if (isHoldToDictateOverride != null) {
            booleanValue = isHoldToDictateOverride.booleanValue();
        } else {
            Boolean isHoldToDictate = DictationStateManagerKt.isHoldToDictate(this.dictationStateManager.currentStatus());
            booleanValue = isHoldToDictate != null ? isHoldToDictate.booleanValue() : false;
        }
        LinkedHashMap m14840h = C3248c.m14840h(new Pair(AnalyticsEvent.Property.PASTE_TEXT_STATUS.getKey(), status.getValue()), new Pair(AnalyticsEvent.Property.WORD_COUNT.getKey(), Integer.valueOf(numberOfWords)), new Pair(AnalyticsEvent.Property.PLATFORM.getKey(), "android"), new Pair(AnalyticsEvent.Property.TIMEZONE_OFFSET.getKey(), Double.valueOf(d)), new Pair(AnalyticsEvent.Property.ACTIVATION_METHOD.getKey(), (booleanValue ? ActivationMethod.PTT : ActivationMethod.POPO).getValue()));
        if (appName != null) {
            m14840h.put(AnalyticsEvent.Property.APP_NAME.getKey(), appName);
        }
        if (serverStatus != null) {
            m14840h.put(AnalyticsEvent.Property.SERVER_STATUS.getKey(), serverStatus.getValue());
        }
        m14840h.put(AnalyticsEvent.Property.APP_URL.getKey(), appURL == null ? KeepAliveFirstTextInserter.PROBE_NULL : appURL);
        if (characterCount != null) {
            m14840h.put(AnalyticsEvent.Property.CHARACTER_COUNT.getKey(), Integer.valueOf(characterCount.intValue()));
        }
        if (detectedLanguage != null) {
            m14840h.put(AnalyticsEvent.Property.DETECTED_LANGUAGE.getKey(), detectedLanguage);
        }
        if (audioDuration != null) {
            m14840h.put(AnalyticsEvent.Property.AUDIO_DURATION.getKey(), Double.valueOf(audioDuration.doubleValue()));
        }
        if (timestamp != null) {
            m14840h.put(AnalyticsEvent.Property.ORIGINAL_TIMESTAMP.getKey(), timestamp);
        }
        if (fallbackReason != null) {
            m14840h.put(AnalyticsEvent.Property.FALLBACK_REASON.getKey(), fallbackReason);
        }
        if (fallbackErrorMessage != null) {
            m14840h.put(AnalyticsEvent.Property.FALLBACK_ERROR_MESSAGE.getKey(), fallbackErrorMessage);
        }
        if (fallbackLevel != null) {
            m14840h.put(AnalyticsEvent.Property.FALLBACK_LEVEL.getKey(), Integer.valueOf(fallbackLevel.intValue()));
        }
        if (basetenNetworkMetrics != null) {
            for (Map.Entry<String, Object> entry : basetenNetworkMetrics.toMap().entrySet()) {
                String key = entry.getKey();
                m14840h.put(AnalyticsEvent.Property.BASETEN_NETWORK_METRICS.getKey() + "." + key, entry.getValue());
            }
        }
        Integer num = this.axContextLength;
        if (num != null) {
            m14840h.put(AnalyticsEvent.Property.AX_CONTEXT_LENGTH.getKey(), Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.contentTextLength;
        if (num2 != null) {
            m14840h.put(AnalyticsEvent.Property.CONTENT_TEXT_LENGTH.getKey(), Integer.valueOf(num2.intValue()));
        }
        Long l = this.axContextTimeMs;
        if (l != null) {
            m14840h.put(AnalyticsEvent.Property.AX_CONTEXT_TIME.getKey(), Long.valueOf(l.longValue()));
        }
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.FlowBubbleAnalyticsEvent.PasteText(m14840h), null, null, null, null, 30, null);
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(this);
        String value = status.getValue();
        Double valueOf = basetenNetworkMetrics != null ? Double.valueOf(basetenNetworkMetrics.getEndToEndTimeMsecs()) : null;
        StringBuilder sb = new StringBuilder("Analytics paste_text event sent: properties=");
        sb.append(m14840h);
        sb.append(" status=");
        sb.append(value);
        sb.append(", words=");
        sx2.m19165A(numberOfWords, ", appName=", appName, ", appURL=", sb);
        xp5.m20992x(sb, appURL, ", fallbackReason=", fallbackReason, ", endToEndMs=");
        sb.append(valueOf);
        flowLogger.logd(tag, sb.toString());
    }

    public static /* synthetic */ void sendAnalyticsPasteText$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, String str, PasteTextStatus pasteTextStatus, int i, String str2, String str3, Double d, Integer num, String str4, String str5, String str6, String str7, Integer num2, BasetenNetworkMetrics basetenNetworkMetrics, Boolean bool, PasteTextStatus pasteTextStatus2, int i2, Object obj) {
        flowBubbleUseCaseImpl.sendAnalyticsPasteText(str, pasteTextStatus, i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : d, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : str4, (i2 & y13.f42929j) != 0 ? null : str5, (i2 & 512) != 0 ? null : str6, (i2 & 1024) != 0 ? null : str7, (i2 & 2048) != 0 ? null : num2, (i2 & 4096) != 0 ? null : basetenNetworkMetrics, (i2 & 8192) != 0 ? null : bool, (i2 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : pasteTextStatus2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendGrpcContext$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            list = null;
        }
        flowBubbleUseCaseImpl.sendGrpcContext(str, str2, str3, str4, str5, str6, list);
    }

    private final void startBubbleRenderModelCombineJob() {
        Job job = this.bubbleRenderModelCombineJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.bubbleRenderModelCombineJob = BuildersKt.m15240d(this.useCaseScope, null, null, new FlowBubbleUseCaseImpl$startBubbleRenderModelCombineJob$1(this, null), 3);
    }

    private final void startCombineJobs() {
        startFlowStateCombineJob();
        startBubbleRenderModelCombineJob();
    }

    private final void startFlowStateCombineJob() {
        Job job = this.flowStateCombineJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.flowStateCombineJob = BuildersKt.m15240d(this.useCaseScope, null, null, new FlowBubbleUseCaseImpl$startFlowStateCombineJob$1(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object stopHoldToDictate(boolean z, nv0<? super Unit> nv0Var) {
        Object stopDictation;
        return (z || (stopDictation = stopDictation(nv0Var)) != CoroutineSingletons.f27361d) ? Unit.f27308a : stopDictation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object transcribeAndFormatFallback$default(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, File file, List list, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return flowBubbleUseCaseImpl.transcribeAndFormatFallback(file, list, nv0Var);
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object cancelDictation(nv0<? super Unit> nv0Var) {
        Object emit = this._uiFlowState.emit(FlowState.Ready.INSTANCE, nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    public final void clearContextAwarenessAnalytics() {
        this.axContextLength = null;
        this.contentTextLength = null;
        this.axContextTimeMs = null;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object clearRepairToFocusAware(boolean z, nv0<? super Unit> nv0Var) {
        Object value;
        Object obj;
        boolean z2 = this._pendingRepair.getValue() != null;
        this._pendingRepair.setValue(null);
        this.pendingRepairSetAtMs = 0L;
        this.pendingRepairPromotedAtMs = 0L;
        if (!z2) {
            return Unit.f27308a;
        }
        MutableStateFlow<FlowState> mutableStateFlow = this._uiFlowState;
        do {
            value = mutableStateFlow.getValue();
            obj = (FlowState) value;
            Objects.checkIndex(0, 3);
            if (obj != null && ((obj instanceof FlowState.Idle) || (obj instanceof FlowState.Ready))) {
                obj = z ? FlowState.Ready.INSTANCE : FlowState.Idle.INSTANCE;
            }
        } while (!mutableStateFlow.mo15491d(value, obj));
        dismissCopyButton();
        return Unit.f27308a;
    }

    public final void collectForAudioLevel(CoroutineScope scope, StateFlow<Float> levelFlow) {
        scope.getClass();
        levelFlow.getClass();
        Job job = this.audioLevelJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.audioLevelJob = BuildersKt.m15240d(scope, null, null, new FlowBubbleUseCaseImpl$collectForAudioLevel$1(levelFlow, this, null), 3);
    }

    public final Object connectGrpcStream(String str, DictationReliabilitySnapshot dictationReliabilitySnapshot, nv0<? super Long> nv0Var) {
        return this.transcribeGrpcInteractor.connect(str, dictationReliabilitySnapshot, nv0Var);
    }

    public final StreamStallReason consumeStreamDegradedReason() {
        return this.transcribeGrpcInteractor.consumeDegradedReason();
    }

    public final StreamStallReason consumeStreamStallReason() {
        return this.transcribeGrpcInteractor.consumeStallReason();
    }

    public final Pair<Flow<TranscribeGrpcStreamResponse>, Flow<Unit>> createGrpcSessionChannels() {
        return this.transcribeGrpcInteractor.createSessionChannels();
    }

    public final void destroy() {
        synchronized (this.stateLock) {
            try {
                if (this.isDestroyed) {
                    return;
                }
                this.isDestroyed = true;
                this.onBubbleHiddenDuringDictation = null;
                this.onOpportunityOpened = null;
                this.onBubbleRenderConfirmed = null;
                this.endToEndLatencyTracker.reset();
                dismissCopyButton();
                MutableStateFlow<FlowState> mutableStateFlow = this._uiFlowState;
                FlowState.Idle idle = FlowState.Idle.INSTANCE;
                mutableStateFlow.setValue(idle);
                this._pendingRepair.setValue(null);
                this._isTextFieldFocused.setValue(Boolean.FALSE);
                this._flowStateFlow.setValue(idle);
                this.pendingRepairSetAtMs = 0L;
                this.pendingRepairPromotedAtMs = 0L;
                this.visibilityEpoch = new VisibilityEpoch("", 0L);
                this.currentPackageName = null;
                this._bubbleRenderModelFlow.setValue(BubbleRenderModel.INSTANCE.getInitial());
                Job job = this.flowStateCombineJob;
                if (job != null) {
                    job.mo15328e(null);
                }
                this.flowStateCombineJob = null;
                Job job2 = this.bubbleRenderModelCombineJob;
                if (job2 != null) {
                    job2.mo15328e(null);
                }
                this.bubbleRenderModelCombineJob = null;
                try {
                    Job job3 = this.audioLevelJob;
                    if (job3 != null) {
                        job3.mo15328e(null);
                    }
                } catch (Exception e) {
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Error canceling audioLevelJob during destroy", (Throwable) e);
                }
                this.audioLevelJob = null;
                try {
                    this.transcribeInteractor.cleanup();
                } catch (Exception e2) {
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Error during TranscribeInteractor cleanup", (Throwable) e2);
                }
                CoroutineScopeKt.m15288b(this.useCaseScope, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disconnectGrpcStream() {
        this.transcribeGrpcInteractor.disconnect();
    }

    public final AudioEnqueueResult enqueueAudio(byte[] audioData) {
        audioData.getClass();
        return this.transcribeGrpcInteractor.enqueueAudio(audioData);
    }

    public final FlowBubbleStyle flowBarStyle() {
        return this.experimentsInteractor.flowBarStyle();
    }

    public final StateFlow<Float> getAudioLevelFlow() {
        return this.audioLevelFlow;
    }

    public final StateFlow<Boolean> getAutoRevealStateFlow() {
        return this.autoRevealInteractor.getAutoRevealStateFlow$ui();
    }

    public final StateFlow<FlowBubbleStyle> getBarStyleFlow() {
        return this.barStyleFlow;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public StateFlow<BubbleRenderModel> getBubbleRenderModelFlow() {
        return this.bubbleRenderModelFlow;
    }

    public final ConnectivityManager getConnectivityManager() {
        return this.connectivityManager;
    }

    public final StateFlow<ConnectivityState> getConnectivityStateFlow() {
        return this.connectivityManager.getConnectivityState();
    }

    /* renamed from: getCurrentEpoch, reason: from getter */
    public final VisibilityEpoch getVisibilityEpoch() {
        return this.visibilityEpoch;
    }

    public final String getCurrentPackageName() {
        return this.currentPackageName;
    }

    public final DictationStateManager getDictationStateManager() {
        return this.dictationStateManager;
    }

    public final MutableSharedFlow<FileTranscribeResult> getFileTranscriptionFlow() {
        return this.transcribeInteractor.getTranscriptionFlow();
    }

    public final StateFlow<FlowState> getFlowStateFlow() {
        return this.flowStateFlow;
    }

    public final StateFlow<TranscribeGrpcInteractor.State> getGrpcInteractorState() {
        return this.transcribeGrpcInteractor.getState();
    }

    public final StateFlow<Pair<IconHorizontalPos, IconVerticalPos>> getIconPosFlow() {
        return this.iconPosFlow;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object getLastTranscribedText(nv0<? super String> nv0Var) {
        String str = this.lastTranscribedText;
        return str != null ? str : BuildersKt.m15243g(this.dispatcher, new FlowBubbleUseCaseImpl$getLastTranscribedText$3(this, null), nv0Var);
    }

    public final Function0<Unit> getOnBubbleHiddenDuringDictation() {
        return this.onBubbleHiddenDuringDictation;
    }

    public final Function1<String, Unit> getOnBubbleRenderConfirmed() {
        return this.onBubbleRenderConfirmed;
    }

    public final u52 getOnOpportunityOpened() {
        return this.onOpportunityOpened;
    }

    public final MutableSharedFlow<Unit> getResetPositionFlow() {
        return this.resetPositionFlow;
    }

    public final StateFlow<Boolean> getShowCopyButtonFlow() {
        return this.showCopyButtonFlow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a7, code lost:
    
        if (hideFlowBubble(r0) == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0106, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00db, code lost:
    
        if (revealFlowBubble(r0) == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0104, code lost:
    
        if (hideFlowBubble(r0) == r1) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleSystemUIEvent(SystemUIEvent.SystemFocusUIEvent systemFocusUIEvent, nv0<? super Unit> nv0Var) {
        FlowBubbleUseCaseImpl$handleSystemUIEvent$1 flowBubbleUseCaseImpl$handleSystemUIEvent$1;
        int i;
        boolean isHighConfidenceFocus;
        if (nv0Var instanceof FlowBubbleUseCaseImpl$handleSystemUIEvent$1) {
            flowBubbleUseCaseImpl$handleSystemUIEvent$1 = (FlowBubbleUseCaseImpl$handleSystemUIEvent$1) nv0Var;
            int i2 = flowBubbleUseCaseImpl$handleSystemUIEvent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowBubbleUseCaseImpl$handleSystemUIEvent$1.label = i2 - Integer.MIN_VALUE;
                Object obj = flowBubbleUseCaseImpl$handleSystemUIEvent$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = flowBubbleUseCaseImpl$handleSystemUIEvent$1.label;
                int i3 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    this._isSearchField.setValue(Boolean.valueOf((systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocused) && ((SystemUIEvent.SystemFocusUIEvent.ViewFocused) systemFocusUIEvent).isSearchField()));
                    MutableStateFlow<Boolean> mutableStateFlow = this._isTextFieldFocused;
                    Objects.checkIndex(0, 3);
                    if (systemFocusUIEvent != null) {
                        if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared) {
                            isHighConfidenceFocus = false;
                        } else if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocused) {
                            isHighConfidenceFocus = isHighConfidenceFocus((SystemUIEvent.SystemFocusUIEvent.ViewFocused) systemFocusUIEvent);
                        }
                        mutableStateFlow.setValue(Boolean.valueOf(isHighConfidenceFocus));
                        Objects.checkIndex(0, 3);
                        if (systemFocusUIEvent != null) {
                            if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared) {
                                if (!this.isDictationStarting && !this.dictationStateManager.isActive()) {
                                    if (this.flowStateFlow.getValue() instanceof FlowState.Ready) {
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$0 = systemFocusUIEvent;
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.label = 1;
                                    }
                                }
                                return Unit.f27308a;
                            }
                            if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocused) {
                                boolean isHighConfidenceFocus2 = isHighConfidenceFocus((SystemUIEvent.SystemFocusUIEvent.ViewFocused) systemFocusUIEvent);
                                FlowState flowState = (FlowState) this.flowStateFlow.getValue();
                                if (!(flowState instanceof FlowState.Idle) && !FlowStateExtKt.isActionableError(flowState)) {
                                    i3 = 0;
                                }
                                if (i3 != 0 && isHighConfidenceFocus2) {
                                    flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$0 = systemFocusUIEvent;
                                    flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$1 = null;
                                    flowBubbleUseCaseImpl$handleSystemUIEvent$1.Z$0 = isHighConfidenceFocus2;
                                    flowBubbleUseCaseImpl$handleSystemUIEvent$1.I$0 = i3;
                                    flowBubbleUseCaseImpl$handleSystemUIEvent$1.label = 2;
                                } else if (!isHighConfidenceFocus2 && (flowState instanceof FlowState.Ready)) {
                                    if (!this.isDictationStarting && !this.dictationStateManager.isActive()) {
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$0 = systemFocusUIEvent;
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$1 = null;
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.Z$0 = isHighConfidenceFocus2;
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.I$0 = i3;
                                        flowBubbleUseCaseImpl$handleSystemUIEvent$1.label = 3;
                                    }
                                    return Unit.f27308a;
                                }
                            }
                        }
                        ra0.m18540d();
                        return null;
                    }
                    ra0.m18540d();
                    return null;
                }
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                systemFocusUIEvent = (SystemUIEvent.SystemFocusUIEvent) flowBubbleUseCaseImpl$handleSystemUIEvent$1.L$0;
                AbstractC3244b.m14748b(obj);
                Objects.checkIndex(0, 3);
                if (systemFocusUIEvent != null) {
                    if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared) {
                        this.autoRevealInteractor.setIdleStateConfig(IdleStateConfig.IdleInvisibleFocusClearedConfig.INSTANCE);
                    } else if (systemFocusUIEvent instanceof SystemUIEvent.SystemFocusUIEvent.ViewFocused) {
                        this.autoRevealInteractor.setIdleStateConfig(IdleStateConfig.IdleInvisibleFocusedConfig.INSTANCE);
                    }
                    return Unit.f27308a;
                }
                ra0.m18540d();
                return null;
            }
        }
        flowBubbleUseCaseImpl$handleSystemUIEvent$1 = new FlowBubbleUseCaseImpl$handleSystemUIEvent$1(this, nv0Var);
        Object obj3 = flowBubbleUseCaseImpl$handleSystemUIEvent$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = flowBubbleUseCaseImpl$handleSystemUIEvent$1.label;
        int i32 = 1;
        if (i != 0) {
        }
        Objects.checkIndex(0, 3);
        if (systemFocusUIEvent != null) {
        }
        ra0.m18540d();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x046c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, nv0] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleTranscribeResult(String str, String str2, String str3, String str4, String str5, Double d, String str6, String str7, boolean z, boolean z2, Function1<? super String, Unit> function1, Function2<? super String, ? super String, Unit> function2, Integer num, String str8, Boolean bool, PasteTextStatus pasteTextStatus, String str9, ServerTranscriptionStats serverTranscriptionStats, Function2<? super String, ? super nv0<? super Boolean>, ? extends Object> function22, nv0<? super Unit> nv0Var) {
        FlowBubbleUseCaseImpl$handleTranscribeResult$1 flowBubbleUseCaseImpl$handleTranscribeResult$1;
        int i;
        String str10;
        CoroutineSingletons coroutineSingletons;
        PasteTextStatus pasteTextStatus2;
        String str11;
        boolean z3;
        String str12;
        ServerTranscriptionStats serverTranscriptionStats2;
        String str13;
        String str14;
        Boolean bool2;
        boolean z4;
        String str15;
        Integer num2;
        String str16;
        String str17;
        Double d2;
        String str18;
        PasteTextStatus pasteTextStatus3;
        String str19;
        Function2<? super String, ? super String, Unit> function23;
        Boolean bool3;
        boolean z5;
        String str20;
        ServerTranscriptionStats serverTranscriptionStats3;
        String str21;
        Object obj;
        CoroutineSingletons coroutineSingletons2;
        Integer num3;
        String str22;
        String str23;
        boolean z6;
        Function1<? super String, Unit> function12;
        String str24;
        String str25;
        PasteTextStatus pasteTextStatus4;
        boolean booleanValue;
        String str26;
        boolean z7;
        boolean z8;
        PasteTextStatus pasteTextStatus5;
        PasteTextStatus pasteTextStatus6;
        TranscribeGrpcInteractor.FallbackInfo fallbackInfo;
        Integer num4;
        FlowBubbleUseCaseImpl flowBubbleUseCaseImpl;
        int i2;
        ?? r12;
        FallbackReason reason;
        FallbackReason reason2;
        String str27 = str;
        if (nv0Var instanceof FlowBubbleUseCaseImpl$handleTranscribeResult$1) {
            flowBubbleUseCaseImpl$handleTranscribeResult$1 = (FlowBubbleUseCaseImpl$handleTranscribeResult$1) nv0Var;
            int i3 = flowBubbleUseCaseImpl$handleTranscribeResult$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowBubbleUseCaseImpl$handleTranscribeResult$1.label = i3 - Integer.MIN_VALUE;
                Object obj2 = flowBubbleUseCaseImpl$handleTranscribeResult$1.result;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f27361d;
                i = flowBubbleUseCaseImpl$handleTranscribeResult$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj2);
                    if (str27 == null || str27.length() == 0) {
                        str10 = str4;
                        coroutineSingletons = coroutineSingletons3;
                        PasteTextStatus pasteTextStatus7 = PasteTextStatus.EMPTY;
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#insertion handleTranscribeResult: skipping insertion — text is null or empty", (Throwable) null, 4, (Object) null);
                        pasteTextStatus2 = pasteTextStatus7;
                        str11 = str2;
                        z3 = z2;
                        str12 = str9;
                        serverTranscriptionStats2 = serverTranscriptionStats;
                        str13 = "";
                        str14 = str3;
                        bool2 = bool;
                        z4 = z;
                        str15 = str8;
                        num2 = num;
                        str16 = str7;
                        str17 = str6;
                        d2 = d;
                        str18 = str5;
                        pasteTextStatus3 = pasteTextStatus;
                        TranscribeGrpcInteractor.FallbackInfo consumeFallbackInfo = this.transcribeGrpcInteractor.consumeFallbackInfo();
                        if (num2 == null) {
                        }
                        num4 = num2;
                        Double elapsedMsAndReset = this.endToEndLatencyTracker.elapsedMsAndReset();
                        Integer num5 = num4;
                        String str28 = str10;
                        if (elapsedMsAndReset != null) {
                        }
                        if (str13.length() == 0) {
                        }
                        String str29 = str13;
                        BasetenNetworkMetrics basetenNetworkMetrics = r5;
                        int wordCount$default = KotlinExtensionKt.wordCount$default(str29, null, 1, null);
                        if (pasteTextStatus3 == null) {
                        }
                        if (fallbackInfo != null) {
                        }
                        sendAnalyticsPasteText$default(this, str29, pasteTextStatus3 == null ? r6 : pasteTextStatus3, wordCount$default, str28, str17, d2, new Integer(str29.length()), str18, null, (fallbackInfo != null || (reason2 = fallbackInfo.getReason()) == null) ? null : reason2.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, num5, basetenNetworkMetrics, bool2, pasteTextStatus3, y13.f42929j, null);
                        if (z4) {
                        }
                        if (z4) {
                        }
                        i2 = 3;
                        r12 = 0;
                        if (z3) {
                        }
                        if (pasteTextStatus2 == PasteTextStatus.ERROR) {
                        }
                    } else {
                        FlowLogger.INSTANCE.logd(KotlinExtensionKt.tag(this), "#insertion handleTranscribeResult: attempting insertion text_length=" + str27.length());
                        Job job = this.copyButtonTimerJob;
                        if (job != null) {
                            job.mo15328e(null);
                        }
                        this.pendingVerification = true;
                        this.copyButtonTimerJob = BuildersKt.m15240d(this.useCaseScope, null, null, new FlowBubbleUseCaseImpl$handleTranscribeResult$2(this, null), 3);
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$0 = str27;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$1 = str2;
                        str19 = str3;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$2 = str19;
                        str10 = str4;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$3 = str10;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$4 = str5;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$5 = d;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$6 = str6;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$7 = str7;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$8 = function1;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$9 = function2;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$10 = num;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$11 = str8;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$12 = bool;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$13 = pasteTextStatus;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$14 = str9;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$15 = serverTranscriptionStats;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$16 = null;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.L$17 = str27;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$0 = z;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$1 = z2;
                        flowBubbleUseCaseImpl$handleTranscribeResult$1.label = 1;
                        Object invoke = function22.invoke(str27, flowBubbleUseCaseImpl$handleTranscribeResult$1);
                        if (invoke == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        function23 = function2;
                        bool3 = bool;
                        z5 = z2;
                        str20 = str9;
                        serverTranscriptionStats3 = serverTranscriptionStats;
                        str21 = str27;
                        obj = invoke;
                        coroutineSingletons2 = coroutineSingletons3;
                        num3 = num;
                        str22 = str8;
                        str23 = str2;
                        z6 = z;
                        function12 = function1;
                        str24 = str7;
                        str25 = str6;
                        d2 = d;
                        str18 = str5;
                        pasteTextStatus4 = pasteTextStatus;
                    }
                } else if (i == 1) {
                    boolean z9 = flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$1;
                    boolean z10 = flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$0;
                    String str30 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$17;
                    ServerTranscriptionStats serverTranscriptionStats4 = (ServerTranscriptionStats) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$15;
                    String str31 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$14;
                    PasteTextStatus pasteTextStatus8 = (PasteTextStatus) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$13;
                    bool3 = (Boolean) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$12;
                    str22 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$11;
                    Integer num6 = (Integer) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$10;
                    function23 = (Function2) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$9;
                    Function1<? super String, Unit> function13 = (Function1) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$8;
                    String str32 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$7;
                    z5 = z9;
                    String str33 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$6;
                    Double d3 = (Double) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$5;
                    String str34 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$4;
                    String str35 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$3;
                    String str36 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$2;
                    String str37 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$1;
                    str27 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$0;
                    AbstractC3244b.m14748b(obj2);
                    obj = obj2;
                    coroutineSingletons2 = coroutineSingletons3;
                    serverTranscriptionStats3 = serverTranscriptionStats4;
                    str20 = str31;
                    num3 = num6;
                    str25 = str33;
                    d2 = d3;
                    str23 = str37;
                    z6 = z10;
                    str21 = str30;
                    function12 = function13;
                    pasteTextStatus4 = pasteTextStatus8;
                    str18 = str34;
                    str19 = str36;
                    str24 = str32;
                    str10 = str35;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                        return Unit.f27308a;
                    }
                    boolean z11 = flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$1;
                    boolean z12 = flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$0;
                    String str38 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$18;
                    PasteTextStatus pasteTextStatus9 = (PasteTextStatus) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$17;
                    ServerTranscriptionStats serverTranscriptionStats5 = (ServerTranscriptionStats) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$15;
                    String str39 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$14;
                    PasteTextStatus pasteTextStatus10 = (PasteTextStatus) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$13;
                    Boolean bool4 = (Boolean) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$12;
                    str15 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$11;
                    Integer num7 = (Integer) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$10;
                    String str40 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$7;
                    str17 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$6;
                    Double d4 = (Double) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$5;
                    String str41 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$4;
                    String str42 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$3;
                    String str43 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$2;
                    String str44 = (String) flowBubbleUseCaseImpl$handleTranscribeResult$1.L$1;
                    AbstractC3244b.m14748b(obj2);
                    z8 = z11;
                    str23 = str44;
                    z7 = z12;
                    str26 = str38;
                    serverTranscriptionStats2 = serverTranscriptionStats5;
                    str12 = str39;
                    bool2 = bool4;
                    str10 = str42;
                    str19 = str43;
                    coroutineSingletons = coroutineSingletons3;
                    num2 = num7;
                    pasteTextStatus5 = pasteTextStatus9;
                    pasteTextStatus6 = pasteTextStatus10;
                    str18 = str41;
                    str16 = str40;
                    d2 = d4;
                    str11 = str23;
                    str14 = str19;
                    pasteTextStatus2 = pasteTextStatus5;
                    str13 = str26;
                    pasteTextStatus3 = pasteTextStatus6;
                    z3 = z8;
                    z4 = z7;
                    TranscribeGrpcInteractor.FallbackInfo consumeFallbackInfo2 = this.transcribeGrpcInteractor.consumeFallbackInfo();
                    if (num2 == null) {
                        fallbackInfo = consumeFallbackInfo2;
                    } else {
                        if (consumeFallbackInfo2 == null) {
                            fallbackInfo = consumeFallbackInfo2;
                            num4 = null;
                            Double elapsedMsAndReset2 = this.endToEndLatencyTracker.elapsedMsAndReset();
                            Integer num52 = num4;
                            String str282 = str10;
                            BasetenNetworkMetrics basetenNetworkMetrics2 = elapsedMsAndReset2 != null ? new BasetenNetworkMetrics(elapsedMsAndReset2.doubleValue()) : null;
                            PasteTextStatus pasteTextStatus11 = str13.length() == 0 ? PasteTextStatus.EMPTY : PasteTextStatus.FORMATTED;
                            String str292 = str13;
                            BasetenNetworkMetrics basetenNetworkMetrics3 = basetenNetworkMetrics2;
                            int wordCount$default2 = KotlinExtensionKt.wordCount$default(str292, null, 1, null);
                            sendAnalyticsPasteText$default(this, str292, pasteTextStatus3 == null ? pasteTextStatus11 : pasteTextStatus3, wordCount$default2, str282, str17, d2, new Integer(str292.length()), str18, null, (fallbackInfo != null || (reason2 = fallbackInfo.getReason()) == null) ? null : reason2.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, num52, basetenNetworkMetrics3, bool2, pasteTextStatus3, y13.f42929j, null);
                            if (z4) {
                                PasteTextStatus pasteTextStatus12 = pasteTextStatus3 == null ? pasteTextStatus11 : pasteTextStatus3;
                                if (pasteTextStatus3 == null) {
                                    pasteTextStatus3 = pasteTextStatus11;
                                }
                                saveTranscriptionHistory(str292, str11, str14, pasteTextStatus12, str18, d2, str282, str16, (fallbackInfo == null || (reason = fallbackInfo.getReason()) == null) ? null : reason.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, str15, pasteTextStatus3 == PasteTextStatus.ERROR ? "Server reported a transcription error" : null, str12, serverTranscriptionStats2);
                                flowBubbleUseCaseImpl = this;
                            } else {
                                flowBubbleUseCaseImpl = this;
                            }
                            if (z4 || !z3) {
                                i2 = 3;
                                r12 = 0;
                            } else {
                                flowBubbleUseCaseImpl.transcribeRepository.incrementLocalWordCount(wordCount$default2);
                                r12 = 0;
                                i2 = 3;
                                BuildersKt.m15240d(flowBubbleUseCaseImpl.useCaseScope, null, null, new FlowBubbleUseCaseImpl$handleTranscribeResult$3(flowBubbleUseCaseImpl, null), 3);
                            }
                            if (z3) {
                                BuildersKt.m15240d(flowBubbleUseCaseImpl.useCaseScope, r12, r12, new FlowBubbleUseCaseImpl$handleTranscribeResult$4(flowBubbleUseCaseImpl, r12), i2);
                            }
                            if (pasteTextStatus2 == PasteTextStatus.ERROR) {
                                return Unit.f27308a;
                            }
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$0 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$1 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$2 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$3 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$4 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$5 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$6 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$7 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$8 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$9 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$10 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$11 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$12 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$13 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$14 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$15 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$16 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$17 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$18 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$19 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$20 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$21 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$22 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.L$23 = r12;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$0 = z4;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$1 = z3;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.I$0 = wordCount$default2;
                            flowBubbleUseCaseImpl$handleTranscribeResult$1.label = 3;
                            if (flowBubbleUseCaseImpl.revealFlowBubble(flowBubbleUseCaseImpl$handleTranscribeResult$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return Unit.f27308a;
                        }
                        fallbackInfo = consumeFallbackInfo2;
                        num2 = new Integer(1);
                    }
                    num4 = num2;
                    Double elapsedMsAndReset22 = this.endToEndLatencyTracker.elapsedMsAndReset();
                    Integer num522 = num4;
                    String str2822 = str10;
                    if (elapsedMsAndReset22 != null) {
                    }
                    if (str13.length() == 0) {
                    }
                    String str2922 = str13;
                    BasetenNetworkMetrics basetenNetworkMetrics32 = basetenNetworkMetrics2;
                    int wordCount$default22 = KotlinExtensionKt.wordCount$default(str2922, null, 1, null);
                    if (pasteTextStatus3 == null) {
                    }
                    if (fallbackInfo != null) {
                    }
                    sendAnalyticsPasteText$default(this, str2922, pasteTextStatus3 == null ? pasteTextStatus11 : pasteTextStatus3, wordCount$default22, str2822, str17, d2, new Integer(str2922.length()), str18, null, (fallbackInfo != null || (reason2 = fallbackInfo.getReason()) == null) ? null : reason2.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, num522, basetenNetworkMetrics32, bool2, pasteTextStatus3, y13.f42929j, null);
                    if (z4) {
                    }
                    if (z4) {
                    }
                    i2 = 3;
                    r12 = 0;
                    if (z3) {
                    }
                    if (pasteTextStatus2 == PasteTextStatus.ERROR) {
                    }
                }
                PasteTextStatus pasteTextStatus13 = pasteTextStatus4;
                booleanValue = ((Boolean) obj).booleanValue();
                Boolean bool5 = bool3;
                String str45 = str22;
                Integer num8 = num3;
                String str46 = str24;
                String str47 = str25;
                FlowLogger.INSTANCE.logd(KotlinExtensionKt.tag(this), "#insertion handleTranscribeResult: insertion result=" + booleanValue + " text_length=" + str27.length());
                if (booleanValue) {
                    String str48 = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), xp5.m20978j(str27.length(), "#insertion handleTranscribeResult: insertion FAILED — falling back to clipboard text_length="), (Throwable) null, 4, (Object) null);
                    PasteTextStatus pasteTextStatus14 = PasteTextStatus.ERROR;
                    if (function12 != null) {
                        function12.invoke(str27);
                    }
                    recordTerminalFailureForNudge();
                    MutableStateFlow<FlowState> mutableStateFlow = this._uiFlowState;
                    int i4 = 2;
                    FlowState.Error error = new FlowState.Error(new FlowErrorType.FailedToPaste(str27, str48, i4, objArr2 == true ? 1 : 0), false, i4, objArr == true ? 1 : 0);
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$0 = null;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$1 = str23;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$2 = str19;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$3 = str10;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$4 = str18;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$5 = d2;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$6 = str47;
                    str16 = str46;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$7 = str16;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$8 = null;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$9 = null;
                    num2 = num8;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$10 = num2;
                    str15 = str45;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$11 = str15;
                    bool2 = bool5;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$12 = bool2;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$13 = pasteTextStatus13;
                    String str49 = str20;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$14 = str49;
                    str12 = str49;
                    ServerTranscriptionStats serverTranscriptionStats6 = serverTranscriptionStats3;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$15 = serverTranscriptionStats6;
                    serverTranscriptionStats2 = serverTranscriptionStats6;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$16 = null;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$17 = pasteTextStatus14;
                    String str50 = str21;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.L$18 = str50;
                    str26 = str50;
                    boolean z13 = z6;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$0 = z13;
                    z7 = z13;
                    z8 = z5;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$1 = z8;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.Z$2 = booleanValue;
                    flowBubbleUseCaseImpl$handleTranscribeResult$1.label = 2;
                    Object emit = mutableStateFlow.emit(error, flowBubbleUseCaseImpl$handleTranscribeResult$1);
                    coroutineSingletons = coroutineSingletons2;
                    if (emit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str17 = str47;
                    pasteTextStatus5 = pasteTextStatus14;
                    pasteTextStatus6 = pasteTextStatus13;
                    str11 = str23;
                    str14 = str19;
                    pasteTextStatus2 = pasteTextStatus5;
                    str13 = str26;
                    pasteTextStatus3 = pasteTextStatus6;
                    z3 = z8;
                    z4 = z7;
                    TranscribeGrpcInteractor.FallbackInfo consumeFallbackInfo22 = this.transcribeGrpcInteractor.consumeFallbackInfo();
                    if (num2 == null) {
                    }
                    num4 = num2;
                    Double elapsedMsAndReset222 = this.endToEndLatencyTracker.elapsedMsAndReset();
                    Integer num5222 = num4;
                    String str28222 = str10;
                    if (elapsedMsAndReset222 != null) {
                    }
                    if (str13.length() == 0) {
                    }
                    String str29222 = str13;
                    BasetenNetworkMetrics basetenNetworkMetrics322 = basetenNetworkMetrics2;
                    int wordCount$default222 = KotlinExtensionKt.wordCount$default(str29222, null, 1, null);
                    if (pasteTextStatus3 == null) {
                    }
                    if (fallbackInfo != null) {
                    }
                    sendAnalyticsPasteText$default(this, str29222, pasteTextStatus3 == null ? pasteTextStatus11 : pasteTextStatus3, wordCount$default222, str28222, str17, d2, new Integer(str29222.length()), str18, null, (fallbackInfo != null || (reason2 = fallbackInfo.getReason()) == null) ? null : reason2.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, num5222, basetenNetworkMetrics322, bool2, pasteTextStatus3, y13.f42929j, null);
                    if (z4) {
                    }
                    if (z4) {
                    }
                    i2 = 3;
                    r12 = 0;
                    if (z3) {
                    }
                    if (pasteTextStatus2 == PasteTextStatus.ERROR) {
                    }
                } else {
                    PasteTextStatus pasteTextStatus15 = PasteTextStatus.FORMATTED;
                    onTextInserted(str27);
                    if (function23 != null) {
                        function23.invoke(str27, pasteTextStatus15.getValue());
                    }
                    z4 = z6;
                    str13 = str21;
                    pasteTextStatus3 = pasteTextStatus13;
                    str15 = str45;
                    num2 = num8;
                    str16 = str46;
                    str17 = str47;
                    str11 = str23;
                    pasteTextStatus2 = pasteTextStatus15;
                    str14 = str19;
                    coroutineSingletons = coroutineSingletons2;
                    str12 = str20;
                    serverTranscriptionStats2 = serverTranscriptionStats3;
                    bool2 = bool5;
                    z3 = z5;
                    TranscribeGrpcInteractor.FallbackInfo consumeFallbackInfo222 = this.transcribeGrpcInteractor.consumeFallbackInfo();
                    if (num2 == null) {
                    }
                    num4 = num2;
                    Double elapsedMsAndReset2222 = this.endToEndLatencyTracker.elapsedMsAndReset();
                    Integer num52222 = num4;
                    String str282222 = str10;
                    if (elapsedMsAndReset2222 != null) {
                    }
                    if (str13.length() == 0) {
                    }
                    String str292222 = str13;
                    BasetenNetworkMetrics basetenNetworkMetrics3222 = basetenNetworkMetrics2;
                    int wordCount$default2222 = KotlinExtensionKt.wordCount$default(str292222, null, 1, null);
                    if (pasteTextStatus3 == null) {
                    }
                    if (fallbackInfo != null) {
                    }
                    sendAnalyticsPasteText$default(this, str292222, pasteTextStatus3 == null ? pasteTextStatus11 : pasteTextStatus3, wordCount$default2222, str282222, str17, d2, new Integer(str292222.length()), str18, null, (fallbackInfo != null || (reason2 = fallbackInfo.getReason()) == null) ? null : reason2.getKey(), fallbackInfo != null ? fallbackInfo.getErrorMessage() : null, num52222, basetenNetworkMetrics3222, bool2, pasteTextStatus3, y13.f42929j, null);
                    if (z4) {
                    }
                    if (z4) {
                    }
                    i2 = 3;
                    r12 = 0;
                    if (z3) {
                    }
                    if (pasteTextStatus2 == PasteTextStatus.ERROR) {
                    }
                }
            }
        }
        flowBubbleUseCaseImpl$handleTranscribeResult$1 = new FlowBubbleUseCaseImpl$handleTranscribeResult$1(this, nv0Var);
        Object obj22 = flowBubbleUseCaseImpl$handleTranscribeResult$1.result;
        CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.f27361d;
        i = flowBubbleUseCaseImpl$handleTranscribeResult$1.label;
        if (i != 0) {
        }
        PasteTextStatus pasteTextStatus132 = pasteTextStatus4;
        booleanValue = ((Boolean) obj).booleanValue();
        Boolean bool52 = bool3;
        String str452 = str22;
        Integer num82 = num3;
        String str462 = str24;
        String str472 = str25;
        FlowLogger.INSTANCE.logd(KotlinExtensionKt.tag(this), "#insertion handleTranscribeResult: insertion result=" + booleanValue + " text_length=" + str27.length());
        if (booleanValue) {
        }
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object hideFlowBubble(nv0<? super Unit> nv0Var) {
        if (this.dictationStateManager.isActive() || this.isDictationStarting) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "hideFlowBubble called while dictation active (status=" + this.dictationStateManager.currentStatus() + ", isDictationStarting=" + this.isDictationStarting + ") — invoking safety callback", (Throwable) null, 4, (Object) null);
            Function0<Unit> function0 = this.onBubbleHiddenDuringDictation;
            if (function0 != null) {
                function0.invoke();
            }
        }
        dismissCopyButton();
        this._uiFlowState.setValue(FlowState.Idle.INSTANCE);
        return Unit.f27308a;
    }

    /* renamed from: isDictationStarting, reason: from getter */
    public final boolean getIsDictationStarting() {
        return this.isDictationStarting;
    }

    public final StateFlow<Boolean> isSearchFieldFlow() {
        return this.isSearchFieldFlow;
    }

    public final void markRecordingStop() {
        this.endToEndLatencyTracker.mark();
    }

    public final void notifyRenderConfirmed(String epochId) {
        epochId.getClass();
        if (this.isDestroyed) {
            return;
        }
        try {
            Function1<? super String, Unit> function1 = this.onBubbleRenderConfirmed;
            if (function1 != null) {
                function1.invoke(epochId);
            }
        } catch (Exception e) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("notifyRenderConfirmed failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }

    public final void onCopyButtonClicked(Context context) {
        context.getClass();
        boolean z = this.lastTranscribedText != null;
        String str = this.lastTranscribedText;
        if (str != null) {
            copyTextToClipboard(context, str);
        } else {
            Toast.makeText(context, context.getString(C1966R.string.flow_bubble_nothing_to_copy_toast), 0).show();
        }
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.FlowBubbleAnalyticsEvent.CopyButtonTapped(z, this.lastTranscriptionId), null, null, null, null, 30, null);
        dismissCopyButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object onError(String str, String str2, String str3, String str4, Boolean bool, PasteTextStatus pasteTextStatus, nv0<? super Unit> nv0Var) {
        FallbackReason reason;
        saveFailedTranscriptionHistory$default(this, (str == null || str.length() <= 0) ? null : str, null, null, pasteTextStatus, str2, 6, null);
        recordTerminalFailureForNudge();
        TranscribeGrpcInteractor.FallbackInfo consumeFallbackInfo = this.transcribeGrpcInteractor.consumeFallbackInfo();
        sendAnalyticsPasteText$default(this, "", pasteTextStatus, 0, str3, str4, null, null, null, null, (consumeFallbackInfo == null || (reason = consumeFallbackInfo.getReason()) == null) ? null : reason.getKey(), consumeFallbackInfo != null ? consumeFallbackInfo.getErrorMessage() : null, consumeFallbackInfo != null ? new Integer(1) : null, null, bool, null, 20960, null);
        int i = 2;
        Object emit = this._uiFlowState.emit(new FlowState.Error(new FlowErrorType.FailedToTranscribe(str, null, i, 0 == true ? 1 : 0), false, i, 0 == true ? 1 : 0), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public void onInsertionVerificationComplete(boolean confirmedSuccess) {
        if (this.pendingVerification) {
            this.pendingVerification = false;
            Job job = this.copyButtonTimerJob;
            if (job != null) {
                job.mo15328e(null);
            }
            if (confirmedSuccess) {
                this._showCopyButton.setValue(Boolean.FALSE);
            } else {
                showCopyButtonWithAutoDismiss();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object onPasteError(Context context, String str, nv0<? super Unit> nv0Var) {
        copyTextToClipboard(context, str);
        recordTerminalFailureForNudge();
        int i = 2;
        Object emit = this._uiFlowState.emit(new FlowState.Error(new FlowErrorType.FailedToPaste(str, null, i, 0 == true ? 1 : 0), false, i, 0 == true ? 1 : 0), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public void onTextInserted(String text) {
        text.getClass();
        this.reviewNudgeRepository.recordSuccessfulDictation();
        if (text.length() > 0) {
            this.lastTranscribedText = text;
        }
        boolean shouldFire = this.firstExternalDictationActivationGate.shouldFire(text);
        if (SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false, 2, null) && !SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION, false, 2, null)) {
            SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION, true, false, 4, null);
        }
        if (shouldFire) {
            AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.FlowBubbleAnalyticsEvent.FirstExternalDictation.INSTANCE, null, null, null, null, 30, null);
        }
    }

    public final Object onUIEvent(FlowBubbleUIEvent flowBubbleUIEvent, nv0<? super Unit> nv0Var) {
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.CancelDictation.INSTANCE)) {
            Object cancelDictation = cancelDictation(nv0Var);
            return cancelDictation == CoroutineSingletons.f27361d ? cancelDictation : Unit.f27308a;
        }
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.DismissFlowBubble.INSTANCE)) {
            Object hideFlowBubble = hideFlowBubble(nv0Var);
            return hideFlowBubble == CoroutineSingletons.f27361d ? hideFlowBubble : Unit.f27308a;
        }
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE)) {
            Object revealFlowBubble = revealFlowBubble(nv0Var);
            return revealFlowBubble == CoroutineSingletons.f27361d ? revealFlowBubble : Unit.f27308a;
        }
        if (flowBubbleUIEvent instanceof FlowBubbleUIEvent.StartDictation) {
            FlowBubbleUIEvent.StartDictation startDictation = (FlowBubbleUIEvent.StartDictation) flowBubbleUIEvent;
            Object startDictation2 = startDictation(startDictation.isHoldToDictate(), startDictation.getUseGrpcStream(), nv0Var);
            return startDictation2 == CoroutineSingletons.f27361d ? startDictation2 : Unit.f27308a;
        }
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.StopDictation.INSTANCE)) {
            Object stopDictation = stopDictation(nv0Var);
            return stopDictation == CoroutineSingletons.f27361d ? stopDictation : Unit.f27308a;
        }
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.RetryDictation.INSTANCE)) {
            Object revealFlowBubble2 = revealFlowBubble(nv0Var);
            return revealFlowBubble2 == CoroutineSingletons.f27361d ? revealFlowBubble2 : Unit.f27308a;
        }
        if (flowBubbleUIEvent instanceof FlowBubbleUIEvent.TranscribeAudio) {
            FlowBubbleUIEvent.TranscribeAudio transcribeAudio = (FlowBubbleUIEvent.TranscribeAudio) flowBubbleUIEvent;
            Object transcribe = transcribe(transcribeAudio.isHoldToDictate(), transcribeAudio.getMessage(), nv0Var);
            return transcribe == CoroutineSingletons.f27361d ? transcribe : Unit.f27308a;
        }
        if (Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.StopHoldToDictate.INSTANCE)) {
            Object stopHoldToDictate = stopHoldToDictate(true, nv0Var);
            return stopHoldToDictate == CoroutineSingletons.f27361d ? stopHoldToDictate : Unit.f27308a;
        }
        if ((flowBubbleUIEvent instanceof FlowBubbleUIEvent.PasteFromClipboard) || (flowBubbleUIEvent instanceof FlowBubbleUIEvent.RetryTranscription) || Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.DismissError.INSTANCE) || Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.StartDictationFromError.INSTANCE) || Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.OpenAccessibilityRepair.INSTANCE) || Intrinsics.m14858c(flowBubbleUIEvent, FlowBubbleUIEvent.OpenServiceUnresponsiveRepair.INSTANCE)) {
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }

    public final long pendingRepairDurationMs() {
        long j = this.pendingRepairSetAtMs;
        if (j <= 0) {
            return 0L;
        }
        long j2 = this.pendingRepairPromotedAtMs;
        return j2 > 0 ? j2 - j : SystemClock.elapsedRealtime() - j;
    }

    public final void recordDictationStartupFailureForNudge() {
        recordTerminalFailureForNudge();
    }

    public final void reinitialize() {
        synchronized (this.stateLock) {
            if (this.isDestroyed) {
                this.useCaseScope = newUseCaseScope();
                this.isDestroyed = false;
                startCombineJobs();
                this.transcribeInteractor.reinitialize();
            }
        }
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object revealFlowBubble(nv0<? super Unit> nv0Var) {
        this._uiFlowState.setValue(FlowState.Ready.INSTANCE);
        return Unit.f27308a;
    }

    public final void saveTranscriptionToHistory(String text, String audioFilePath, String appBundleId, Double audioDurationSeconds, boolean insertionFailed, boolean skipWordCount, String transcriptionId, String statusOverride) {
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        if (statusOverride == null) {
            str = ((text == null || text.length() == 0) ? PasteTextStatus.EMPTY : PasteTextStatus.FORMATTED).getValue();
        } else {
            str = statusOverride;
        }
        launchPersistence(new FlowBubbleUseCaseImpl$saveTranscriptionToHistory$1(this, new TranscriptionHistoryEntity(transcriptionId == null ? db0.m9156f() : transcriptionId, currentTimeMillis, Long.valueOf(currentTimeMillis), audioDurationSeconds, text, text, text, null, audioFilePath, appBundleId, str, insertionFailed ? "Text insertion failed" : null, null, null, currentTimeMillis, false, 0, null, null, null, null, null, 4161536, null), skipWordCount, text, null));
    }

    public final boolean sendCommit() {
        return this.transcribeGrpcInteractor.sendCommit();
    }

    public final void sendGrpcContext(String packageName, String browserUrl, String textBeforeCursor, String textAfterCursor, String selectedText, String nearestTexts, List<String> parsedNames) {
        this.transcribeGrpcInteractor.sendContext(packageName, browserUrl, textBeforeCursor, textAfterCursor, selectedText, nearestTexts, parsedNames);
    }

    public final void setCurrentPackageName(String str) {
        this.currentPackageName = str;
    }

    public final void setDictationStarting(boolean z) {
        this.isDictationStarting = z;
    }

    public final void setGrpcFallbackInfo(FallbackReason reason, String errorMessage) {
        reason.getClass();
        errorMessage.getClass();
        this.transcribeGrpcInteractor.setFallbackInfo(reason, errorMessage);
    }

    public final void setOnBubbleHiddenDuringDictation(Function0<Unit> function0) {
        this.onBubbleHiddenDuringDictation = function0;
    }

    public final void setOnBubbleRenderConfirmed(Function1<? super String, Unit> function1) {
        this.onBubbleRenderConfirmed = function1;
    }

    public final void setOnOpportunityOpened(u52 u52Var) {
        this.onOpportunityOpened = u52Var;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object setRepairState(FlowState.Repair repair, nv0<? super Unit> nv0Var) {
        dismissCopyButton();
        if (this._pendingRepair.getValue() == null) {
            this.pendingRepairSetAtMs = SystemClock.elapsedRealtime();
            this.pendingRepairPromotedAtMs = 0L;
        }
        this._pendingRepair.setValue(repair);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object setRetryLoading(String str, nv0<? super Unit> nv0Var) {
        Object emit = this._uiFlowState.emit(new FlowState.Error(new FlowErrorType.FailedToTranscribe(str, null, 2, 0 == true ? 1 : 0), true), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public void showCopyButtonWithAutoDismiss() {
        this._showCopyButton.setValue(Boolean.TRUE);
        this.copyButtonTimerJob = BuildersKt.m15240d(this.useCaseScope, null, null, new FlowBubbleUseCaseImpl$showCopyButtonWithAutoDismiss$1(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object showTranscriptionError(String str, nv0<? super Unit> nv0Var) {
        int i = 2;
        Object emit = this._uiFlowState.emit(new FlowState.Error(new FlowErrorType.FailedToTranscribe(str, null, i, 0 == true ? 1 : 0), false, i, 0 == true ? 1 : 0), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    public final void signalEndOfAudio() {
        this.transcribeGrpcInteractor.signalEndOfAudio();
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object startDictation(boolean z, boolean z2, nv0<? super Unit> nv0Var) {
        Object emit;
        dismissCopyButton();
        return (z2 || (emit = this._uiFlowState.emit(new FlowState.Recording(z, null, 2, null), nv0Var)) != CoroutineSingletons.f27361d) ? Unit.f27308a : emit;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object stopDictation(nv0<? super Unit> nv0Var) {
        Object emit = this._uiFlowState.emit(FlowState.Ready.INSTANCE, nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    @Override // com.wispr.p010ui.bubble.usecase.FlowBubbleUseCase
    public Object transcribe(boolean z, String str, nv0<? super Unit> nv0Var) {
        Object emit = this._uiFlowState.emit(new FlowState.Processing(z, str), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transcribeAndFormatFallback(File file, List<String> list, nv0<? super TranscribeInteractor.FileTranscribeOutcome> nv0Var) {
        FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1 flowBubbleUseCaseImpl$transcribeAndFormatFallback$1;
        int i;
        File file2;
        if (nv0Var instanceof FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1) {
            flowBubbleUseCaseImpl$transcribeAndFormatFallback$1 = (FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1) nv0Var;
            int i2 = flowBubbleUseCaseImpl$transcribeAndFormatFallback$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowBubbleUseCaseImpl$transcribeAndFormatFallback$1.label = i2 - Integer.MIN_VALUE;
                FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1 flowBubbleUseCaseImpl$transcribeAndFormatFallback$12 = flowBubbleUseCaseImpl$transcribeAndFormatFallback$1;
                Object obj = flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    TranscribeInteractor transcribeInteractor = this.transcribeInteractor;
                    flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.L$0 = file;
                    flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.L$1 = null;
                    flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.label = 1;
                    obj = TranscribeInteractor.transcribeAndFormat$default(transcribeInteractor, file, list, null, flowBubbleUseCaseImpl$transcribeAndFormatFallback$12, 4, null);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    file2 = file;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    file2 = (File) flowBubbleUseCaseImpl$transcribeAndFormatFallback$12.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                return TranscribeInteractorKt.toFileOutcome((TranscribeInteractor.HttpFallbackOutcome) obj, file2);
            }
        }
        flowBubbleUseCaseImpl$transcribeAndFormatFallback$1 = new FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1(this, nv0Var);
        FlowBubbleUseCaseImpl$transcribeAndFormatFallback$1 flowBubbleUseCaseImpl$transcribeAndFormatFallback$122 = flowBubbleUseCaseImpl$transcribeAndFormatFallback$1;
        Object obj2 = flowBubbleUseCaseImpl$transcribeAndFormatFallback$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = flowBubbleUseCaseImpl$transcribeAndFormatFallback$122.label;
        if (i != 0) {
        }
        return TranscribeInteractorKt.toFileOutcome((TranscribeInteractor.HttpFallbackOutcome) obj2, file2);
    }

    public final Object transcribeAudioFile(File file, nv0<? super Unit> nv0Var) {
        Object transcribeFileAndEmit = this.transcribeInteractor.transcribeFileAndEmit(file, nv0Var);
        return transcribeFileAndEmit == CoroutineSingletons.f27361d ? transcribeFileAndEmit : Unit.f27308a;
    }

    public final Object transcribeFileForRetry(File file, List<String> list, nv0<? super TranscribeInteractor.FileTranscribeOutcome> nv0Var) {
        return this.transcribeInteractor.transcribeFile(file, FileTranscribeTelemetry.Surface.ERROR_CARD_RETRY, list, new Long(TranscribeInteractor.RETRY_HTTP_BUDGET_MS), nv0Var);
    }

    public final void updateAxContextLength(int nounCount) {
        this.axContextLength = Integer.valueOf(nounCount);
    }

    public final void updateContextCaptureAnalytics(int contentTextLength, long axContextTimeMs) {
        this.contentTextLength = Integer.valueOf(contentTextLength);
        this.axContextTimeMs = Long.valueOf(axContextTimeMs);
    }

    public final Object updateIconPos(boolean z, boolean z2, nv0<? super Unit> nv0Var) {
        Object emit = this.iconHorizontalPosFlow.emit(z ? z2 ? new Pair(IconHorizontalPos.Right, IconVerticalPos.Top) : new Pair(IconHorizontalPos.Right, IconVerticalPos.Bottom) : z2 ? new Pair(IconHorizontalPos.Left, IconVerticalPos.Top) : new Pair(IconHorizontalPos.Left, IconVerticalPos.Bottom), nv0Var);
        return emit == CoroutineSingletons.f27361d ? emit : Unit.f27308a;
    }

    public final void warmGrpcConnection() {
        this.transcribeGrpcInteractor.warmConnection();
    }

    public final void disconnectGrpcStream(long expectedGeneration) {
        this.transcribeGrpcInteractor.disconnect(expectedGeneration);
    }

    public FlowBubbleUseCaseImpl(AutoRevealInteractor autoRevealInteractor, ExperimentsInteractor experimentsInteractor, TranscribeInteractor transcribeInteractor, TranscribeGrpcInteractor transcribeGrpcInteractor, SharedPrefsManager sharedPrefsManager, AnalyticsInteractor analyticsInteractor, TranscribeRepository transcribeRepository, LocalDataRetentionRepository localDataRetentionRepository, ReviewNudgeRepository reviewNudgeRepository, ConnectivityManager connectivityManager, DictationStateManager dictationStateManager, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(autoRevealInteractor, experimentsInteractor, transcribeInteractor, transcribeGrpcInteractor, sharedPrefsManager, analyticsInteractor, transcribeRepository, localDataRetentionRepository, reviewNudgeRepository, connectivityManager, dictationStateManager, (i & 2048) != 0 ? Dispatchers.f28594a : coroutineDispatcher);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/usecase/FlowBubbleUseCaseImpl_Factory.java =====
package com.wispr.p010ui.bubble.usecase;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.connectivity.ConnectivityManager;
import com.wispr.data.experiment.ExperimentsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.p010ui.bubble.AutoRevealInteractor;
import com.wispr.review.ReviewNudgeRepository;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.TranscribeGrpcInteractor;
import com.wispr.transcription.TranscribeInteractor;
import com.wispr.transcription.TranscribeRepository;
import kotlinx.coroutines.CoroutineDispatcher;
import p000.xw4;

/* loaded from: classes3.dex */
public final class FlowBubbleUseCaseImpl_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 autoRevealInteractorProvider;
    private final xw4 connectivityManagerProvider;
    private final xw4 dictationStateManagerProvider;
    private final xw4 dispatcherProvider;
    private final xw4 experimentsInteractorProvider;
    private final xw4 localDataRetentionRepositoryProvider;
    private final xw4 reviewNudgeRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 transcribeGrpcInteractorProvider;
    private final xw4 transcribeInteractorProvider;
    private final xw4 transcribeRepositoryProvider;

    private FlowBubbleUseCaseImpl_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12) {
        this.autoRevealInteractorProvider = xw4Var;
        this.experimentsInteractorProvider = xw4Var2;
        this.transcribeInteractorProvider = xw4Var3;
        this.transcribeGrpcInteractorProvider = xw4Var4;
        this.sharedPrefsManagerProvider = xw4Var5;
        this.analyticsInteractorProvider = xw4Var6;
        this.transcribeRepositoryProvider = xw4Var7;
        this.localDataRetentionRepositoryProvider = xw4Var8;
        this.reviewNudgeRepositoryProvider = xw4Var9;
        this.connectivityManagerProvider = xw4Var10;
        this.dictationStateManagerProvider = xw4Var11;
        this.dispatcherProvider = xw4Var12;
    }

    public static FlowBubbleUseCaseImpl_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12) {
        return new FlowBubbleUseCaseImpl_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10, xw4Var11, xw4Var12);
    }

    public static FlowBubbleUseCaseImpl newInstance(AutoRevealInteractor autoRevealInteractor, ExperimentsInteractor experimentsInteractor, TranscribeInteractor transcribeInteractor, TranscribeGrpcInteractor transcribeGrpcInteractor, SharedPrefsManager sharedPrefsManager, AnalyticsInteractor analyticsInteractor, TranscribeRepository transcribeRepository, LocalDataRetentionRepository localDataRetentionRepository, ReviewNudgeRepository reviewNudgeRepository, ConnectivityManager connectivityManager, DictationStateManager dictationStateManager, CoroutineDispatcher coroutineDispatcher) {
        return new FlowBubbleUseCaseImpl(autoRevealInteractor, experimentsInteractor, transcribeInteractor, transcribeGrpcInteractor, sharedPrefsManager, analyticsInteractor, transcribeRepository, localDataRetentionRepository, reviewNudgeRepository, connectivityManager, dictationStateManager, coroutineDispatcher);
    }

    @Override // p000.yw4
    public FlowBubbleUseCaseImpl get() {
        return newInstance((AutoRevealInteractor) this.autoRevealInteractorProvider.get(), (ExperimentsInteractor) this.experimentsInteractorProvider.get(), (TranscribeInteractor) this.transcribeInteractorProvider.get(), (TranscribeGrpcInteractor) this.transcribeGrpcInteractorProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (LocalDataRetentionRepository) this.localDataRetentionRepositoryProvider.get(), (ReviewNudgeRepository) this.reviewNudgeRepositoryProvider.get(), (ConnectivityManager) this.connectivityManagerProvider.get(), (DictationStateManager) this.dictationStateManagerProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }
}
