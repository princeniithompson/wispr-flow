
// ===== FILE: com/wispr/p010ui/bubble/AutoRevealInteractor$special$$inlined$map$1.java =====
package com.wispr.p010ui.bubble;

import com.wispr.p010ui.bubble.IdleStateConfig;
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
/* loaded from: classes3.dex */
public final class AutoRevealInteractor$special$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.bubble.AutoRevealInteractor$special$$inlined$map$1", m19201f = "AutoRevealInteractor.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.bubble.AutoRevealInteractor$special$$inlined$map$1$1 */
    public static final class C19891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19891(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoRevealInteractor$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.bubble.AutoRevealInteractor$special$$inlined$map$1$2 */
    public static final class C19902<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.bubble.AutoRevealInteractor$special$$inlined$map$1$2", m19201f = "AutoRevealInteractor.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.bubble.AutoRevealInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return C19902.this.emit(null, this);
            }
        }

        public C19902(FlowCollector flowCollector) {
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
                        Boolean valueOf = Boolean.valueOf(((IdleStateConfig) obj) instanceof IdleStateConfig.IdleInvisibleFocusedConfig);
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

    public AutoRevealInteractor$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C19891 c19891;
        int i;
        if (nv0Var instanceof C19891) {
            c19891 = (C19891) nv0Var;
            int i2 = c19891.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19891.label = i2 - Integer.MIN_VALUE;
                Object obj = c19891.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c19891.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C19902 c19902 = new C19902(flowCollector);
                    c19891.L$0 = null;
                    c19891.L$1 = null;
                    c19891.L$2 = null;
                    c19891.label = 1;
                    if (flow.collect(c19902, c19891) == coroutineSingletons) {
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
        c19891 = new C19891(nv0Var);
        Object obj2 = c19891.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c19891.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/AutoRevealInteractor.java =====
package com.wispr.p010ui.bubble;

import com.wispr.p010ui.bubble.IdleStateConfig;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u001a\u0002\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\u0002\b\u0014Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/bubble/AutoRevealInteractor;", "", "applicationScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/ui/di/UIModuleAppScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Ljavax/inject/Inject;", "_idleStateConfig", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/bubble/IdleStateConfig;", "autoRevealStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getAutoRevealStateFlow$ui", "()Lkotlinx/coroutines/flow/StateFlow;", "setIdleStateConfig", "", "value", "ui", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AutoRevealInteractor {
    public static final int $stable = 0;
    private final MutableStateFlow<IdleStateConfig> _idleStateConfig;
    private final StateFlow<Boolean> autoRevealStateFlow;

    public AutoRevealInteractor(CoroutineScope coroutineScope) {
        coroutineScope.getClass();
        MutableStateFlow<IdleStateConfig> m15518a = StateFlowKt.m15518a(IdleStateConfig.IdleDefaultVisibleConfig.INSTANCE);
        this._idleStateConfig = m15518a;
        this.autoRevealStateFlow = FlowKt.m15455G(new AutoRevealInteractor$special$$inlined$map$1(m15518a), coroutineScope, SharingStarted.Companion.f29043a, Boolean.valueOf(m15518a.getValue() instanceof IdleStateConfig.IdleInvisibleFocusedConfig));
    }

    public final StateFlow<Boolean> getAutoRevealStateFlow$ui() {
        return this.autoRevealStateFlow;
    }

    public final void setIdleStateConfig(IdleStateConfig value) {
        value.getClass();
        this._idleStateConfig.setValue(value);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/AutoRevealInteractor_Factory.java =====
package com.wispr.p010ui.bubble;

import kotlinx.coroutines.CoroutineScope;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AutoRevealInteractor_Factory implements xw4 {
    private final xw4 applicationScopeProvider;

    private AutoRevealInteractor_Factory(xw4 xw4Var) {
        this.applicationScopeProvider = xw4Var;
    }

    public static AutoRevealInteractor_Factory create(xw4 xw4Var) {
        return new AutoRevealInteractor_Factory(xw4Var);
    }

    public static AutoRevealInteractor newInstance(CoroutineScope coroutineScope) {
        return new AutoRevealInteractor(coroutineScope);
    }

    @Override // p000.yw4
    public AutoRevealInteractor get() {
        return newInstance((CoroutineScope) this.applicationScopeProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/bubble/BubbleRenderModel.java =====
package com.wispr.p010ui.bubble;

import com.wispr.shared.flow.FlowState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/ui/bubble/BubbleRenderModel;", "", "flowState", "Lcom/wispr/shared/flow/FlowState;", "showCopyButton", "", "isSearchField", "<init>", "(Lcom/wispr/shared/flow/FlowState;ZZ)V", "getFlowState", "()Lcom/wispr/shared/flow/FlowState;", "getShowCopyButton", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BubbleRenderModel {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BubbleRenderModel Initial = new BubbleRenderModel(FlowState.Idle.INSTANCE, false, false);
    private final FlowState flowState;
    private final boolean isSearchField;
    private final boolean showCopyButton;

    public BubbleRenderModel(FlowState flowState, boolean z, boolean z2) {
        flowState.getClass();
        this.flowState = flowState;
        this.showCopyButton = z;
        this.isSearchField = z2;
    }

    public static /* synthetic */ BubbleRenderModel copy$default(BubbleRenderModel bubbleRenderModel, FlowState flowState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            flowState = bubbleRenderModel.flowState;
        }
        if ((i & 2) != 0) {
            z = bubbleRenderModel.showCopyButton;
        }
        if ((i & 4) != 0) {
            z2 = bubbleRenderModel.isSearchField;
        }
        return bubbleRenderModel.copy(flowState, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final FlowState getFlowState() {
        return this.flowState;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowCopyButton() {
        return this.showCopyButton;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsSearchField() {
        return this.isSearchField;
    }

    public final BubbleRenderModel copy(FlowState flowState, boolean showCopyButton, boolean isSearchField) {
        flowState.getClass();
        return new BubbleRenderModel(flowState, showCopyButton, isSearchField);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleRenderModel)) {
            return false;
        }
        BubbleRenderModel bubbleRenderModel = (BubbleRenderModel) other;
        return Intrinsics.m14858c(this.flowState, bubbleRenderModel.flowState) && this.showCopyButton == bubbleRenderModel.showCopyButton && this.isSearchField == bubbleRenderModel.isSearchField;
    }

    public final FlowState getFlowState() {
        return this.flowState;
    }

    public final boolean getShowCopyButton() {
        return this.showCopyButton;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSearchField) + xp5.m20973e(this.flowState.hashCode() * 31, 31, this.showCopyButton);
    }

    public final boolean isSearchField() {
        return this.isSearchField;
    }

    public String toString() {
        FlowState flowState = this.flowState;
        boolean z = this.showCopyButton;
        boolean z2 = this.isSearchField;
        StringBuilder sb = new StringBuilder("BubbleRenderModel(flowState=");
        sb.append(flowState);
        sb.append(", showCopyButton=");
        sb.append(z);
        sb.append(", isSearchField=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/bubble/BubbleRenderModel$Companion;", "", "<init>", "()V", "Initial", "Lcom/wispr/ui/bubble/BubbleRenderModel;", "getInitial", "()Lcom/wispr/ui/bubble/BubbleRenderModel;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BubbleRenderModel getInitial() {
            return BubbleRenderModel.Initial;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/BubbleSizeKt.java =====
package com.wispr.p010ui.bubble;

import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.shared.flow.FlowState;
import java.util.Objects;
import kotlin.Metadata;
import p000.bf1;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a1\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001a\u0010\r\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/shared/flow/FlowState;", "state", "", "showCopyButton", "isMinimized", "useDotStyle", "Lbf1;", "bubbleContentWidthDp", "(Lcom/wispr/shared/flow/FlowState;ZZZ)Lbf1;", "flowBubblePopoTotalWidth", "F", "getFlowBubblePopoTotalWidth", "()F", "flowBubbleReadyWithCopyTotalWidth", "getFlowBubbleReadyWithCopyTotalWidth", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleSizeKt {
    private static final float flowBubblePopoTotalWidth = DimenKt.getFlowBubbleHeight() + (DimenKt.getFlowBubbleElementSpacing() + (DimenKt.getFlowBubblePopoWaveformContainerWidth() + (DimenKt.getFlowBubbleElementSpacing() + DimenKt.getFlowBubbleHeight())));
    private static final float flowBubbleReadyWithCopyTotalWidth = DimenKt.getFlowBubbleHeight() + (DpSize.INSTANCE.m22715getSmallD9Ej5fM() + DimenKt.getFlowBubbleHeight());

    public static final bf1 bubbleContentWidthDp(FlowState flowState, boolean z, boolean z2, boolean z3) {
        flowState.getClass();
        if (z2) {
            return z3 ? bf1.m2458b(DpSize.INSTANCE.m22712getMediumD9Ej5fM()) : bf1.m2458b(DimenKt.getFlowBubbleMinimizedSize());
        }
        Objects.checkIndex(0, 7);
        if ((flowState instanceof FlowState.Idle) || (flowState instanceof FlowState.Ready)) {
            return bf1.m2458b(z ? flowBubbleReadyWithCopyTotalWidth : DimenKt.getFlowBubbleHeight());
        }
        if ((flowState instanceof FlowState.Recording) || (flowState instanceof FlowState.Processing)) {
            return bf1.m2458b(FlowStateExtKt.isHoldToDictate(flowState) ? DimenKt.getFlowBubblePttContainerWidth() : flowBubblePopoTotalWidth);
        }
        if (flowState instanceof FlowState.Error) {
            return null;
        }
        if (flowState instanceof FlowState.Repair) {
            return bf1.m2458b(DimenKt.getFlowBubbleHeight());
        }
        ra0.m18540d();
        return null;
    }

    public static final float getFlowBubblePopoTotalWidth() {
        return flowBubblePopoTotalWidth;
    }

    public static final float getFlowBubbleReadyWithCopyTotalWidth() {
        return flowBubbleReadyWithCopyTotalWidth;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/DictationPhase.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/DictationPhase;", "", "Dictating", "Transcribing", "Lcom/wispr/ui/bubble/DictationPhase$Dictating;", "Lcom/wispr/ui/bubble/DictationPhase$Transcribing;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface DictationPhase {

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/bubble/DictationPhase$Dictating;", "Lcom/wispr/ui/bubble/DictationPhase;", "audioLevel", "", "<init>", "(F)V", "getAudioLevel", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Dictating implements DictationPhase {
        public static final int $stable = 0;
        private final float audioLevel;

        public Dictating(float f) {
            this.audioLevel = f;
        }

        public static /* synthetic */ Dictating copy$default(Dictating dictating, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = dictating.audioLevel;
            }
            return dictating.copy(f);
        }

        /* renamed from: component1, reason: from getter */
        public final float getAudioLevel() {
            return this.audioLevel;
        }

        public final Dictating copy(float audioLevel) {
            return new Dictating(audioLevel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dictating) && Float.compare(this.audioLevel, ((Dictating) other).audioLevel) == 0;
        }

        public final float getAudioLevel() {
            return this.audioLevel;
        }

        public int hashCode() {
            return Float.hashCode(this.audioLevel);
        }

        public String toString() {
            return "Dictating(audioLevel=" + this.audioLevel + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/DictationPhase$Transcribing;", "Lcom/wispr/ui/bubble/DictationPhase;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Transcribing implements DictationPhase {
        public static final int $stable = 0;
        public static final Transcribing INSTANCE = new Transcribing();

        private Transcribing() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Transcribing);
        }

        public int hashCode() {
            return -63973212;
        }

        public String toString() {
            return "Transcribing";
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/FlowBubblePositionInfo.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubblePositionInfo;", "", "isToTheRightOfCenter", "", "isAboveTheCenter", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FlowBubblePositionInfo {
    public static final int $stable = 0;
    private final boolean isAboveTheCenter;
    private final boolean isToTheRightOfCenter;

    public FlowBubblePositionInfo(boolean z, boolean z2) {
        this.isToTheRightOfCenter = z;
        this.isAboveTheCenter = z2;
    }

    public static /* synthetic */ FlowBubblePositionInfo copy$default(FlowBubblePositionInfo flowBubblePositionInfo, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = flowBubblePositionInfo.isToTheRightOfCenter;
        }
        if ((i & 2) != 0) {
            z2 = flowBubblePositionInfo.isAboveTheCenter;
        }
        return flowBubblePositionInfo.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsToTheRightOfCenter() {
        return this.isToTheRightOfCenter;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsAboveTheCenter() {
        return this.isAboveTheCenter;
    }

    public final FlowBubblePositionInfo copy(boolean isToTheRightOfCenter, boolean isAboveTheCenter) {
        return new FlowBubblePositionInfo(isToTheRightOfCenter, isAboveTheCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowBubblePositionInfo)) {
            return false;
        }
        FlowBubblePositionInfo flowBubblePositionInfo = (FlowBubblePositionInfo) other;
        return this.isToTheRightOfCenter == flowBubblePositionInfo.isToTheRightOfCenter && this.isAboveTheCenter == flowBubblePositionInfo.isAboveTheCenter;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAboveTheCenter) + (Boolean.hashCode(this.isToTheRightOfCenter) * 31);
    }

    public final boolean isAboveTheCenter() {
        return this.isAboveTheCenter;
    }

    public final boolean isToTheRightOfCenter() {
        return this.isToTheRightOfCenter;
    }

    public String toString() {
        return "FlowBubblePositionInfo(isToTheRightOfCenter=" + this.isToTheRightOfCenter + ", isAboveTheCenter=" + this.isAboveTheCenter + ")";
    }
}

// ===== FILE: com/wispr/p010ui/bubble/FlowBubbleUIEvent.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0082\u0001\u000e\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "", "DisplayFlowBubble", "StartDictation", "TranscribeAudio", "CancelDictation", "StopDictation", "StopHoldToDictate", "DismissFlowBubble", "RetryDictation", "PasteFromClipboard", "RetryTranscription", "DismissError", "StartDictationFromError", "OpenAccessibilityRepair", "OpenServiceUnresponsiveRepair", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$CancelDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DismissError;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DismissFlowBubble;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DisplayFlowBubble;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$OpenAccessibilityRepair;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$OpenServiceUnresponsiveRepair;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$PasteFromClipboard;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$RetryDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$RetryTranscription;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StartDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StartDictationFromError;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StopDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StopHoldToDictate;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent$TranscribeAudio;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface FlowBubbleUIEvent {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$CancelDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CancelDictation implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final CancelDictation INSTANCE = new CancelDictation();

        private CancelDictation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CancelDictation);
        }

        public int hashCode() {
            return -492260477;
        }

        public String toString() {
            return "CancelDictation";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DismissError;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DismissError implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final DismissError INSTANCE = new DismissError();

        private DismissError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DismissError);
        }

        public int hashCode() {
            return -1738118528;
        }

        public String toString() {
            return "DismissError";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DismissFlowBubble;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DismissFlowBubble implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final DismissFlowBubble INSTANCE = new DismissFlowBubble();

        private DismissFlowBubble() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DismissFlowBubble);
        }

        public int hashCode() {
            return 309033442;
        }

        public String toString() {
            return "DismissFlowBubble";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$DisplayFlowBubble;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DisplayFlowBubble implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final DisplayFlowBubble INSTANCE = new DisplayFlowBubble();

        private DisplayFlowBubble() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DisplayFlowBubble);
        }

        public int hashCode() {
            return 1986820634;
        }

        public String toString() {
            return "DisplayFlowBubble";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$OpenAccessibilityRepair;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class OpenAccessibilityRepair implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final OpenAccessibilityRepair INSTANCE = new OpenAccessibilityRepair();

        private OpenAccessibilityRepair() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenAccessibilityRepair);
        }

        public int hashCode() {
            return 1124548015;
        }

        public String toString() {
            return "OpenAccessibilityRepair";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$OpenServiceUnresponsiveRepair;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class OpenServiceUnresponsiveRepair implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final OpenServiceUnresponsiveRepair INSTANCE = new OpenServiceUnresponsiveRepair();

        private OpenServiceUnresponsiveRepair() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenServiceUnresponsiveRepair);
        }

        public int hashCode() {
            return -71310653;
        }

        public String toString() {
            return "OpenServiceUnresponsiveRepair";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$PasteFromClipboard;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "failedInsertionText", "", "<init>", "(Ljava/lang/String;)V", "getFailedInsertionText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PasteFromClipboard implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        private final String failedInsertionText;

        public PasteFromClipboard(String str) {
            str.getClass();
            this.failedInsertionText = str;
        }

        public static /* synthetic */ PasteFromClipboard copy$default(PasteFromClipboard pasteFromClipboard, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pasteFromClipboard.failedInsertionText;
            }
            return pasteFromClipboard.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFailedInsertionText() {
            return this.failedInsertionText;
        }

        public final PasteFromClipboard copy(String failedInsertionText) {
            failedInsertionText.getClass();
            return new PasteFromClipboard(failedInsertionText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PasteFromClipboard) && Intrinsics.m14858c(this.failedInsertionText, ((PasteFromClipboard) other).failedInsertionText);
        }

        public final String getFailedInsertionText() {
            return this.failedInsertionText;
        }

        public int hashCode() {
            return this.failedInsertionText.hashCode();
        }

        public String toString() {
            return db0.m9160j("PasteFromClipboard(failedInsertionText=", this.failedInsertionText, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$RetryDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class RetryDictation implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final RetryDictation INSTANCE = new RetryDictation();

        private RetryDictation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RetryDictation);
        }

        public int hashCode() {
            return -614068327;
        }

        public String toString() {
            return "RetryDictation";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$RetryTranscription;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "lastRecordingFilePath", "", "<init>", "(Ljava/lang/String;)V", "getLastRecordingFilePath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class RetryTranscription implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        private final String lastRecordingFilePath;

        public RetryTranscription(String str) {
            str.getClass();
            this.lastRecordingFilePath = str;
        }

        public static /* synthetic */ RetryTranscription copy$default(RetryTranscription retryTranscription, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = retryTranscription.lastRecordingFilePath;
            }
            return retryTranscription.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLastRecordingFilePath() {
            return this.lastRecordingFilePath;
        }

        public final RetryTranscription copy(String lastRecordingFilePath) {
            lastRecordingFilePath.getClass();
            return new RetryTranscription(lastRecordingFilePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RetryTranscription) && Intrinsics.m14858c(this.lastRecordingFilePath, ((RetryTranscription) other).lastRecordingFilePath);
        }

        public final String getLastRecordingFilePath() {
            return this.lastRecordingFilePath;
        }

        public int hashCode() {
            return this.lastRecordingFilePath.hashCode();
        }

        public String toString() {
            return db0.m9160j("RetryTranscription(lastRecordingFilePath=", this.lastRecordingFilePath, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StartDictationFromError;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StartDictationFromError implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final StartDictationFromError INSTANCE = new StartDictationFromError();

        private StartDictationFromError() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StartDictationFromError);
        }

        public int hashCode() {
            return -1744111585;
        }

        public String toString() {
            return "StartDictationFromError";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StopDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StopDictation implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final StopDictation INSTANCE = new StopDictation();

        private StopDictation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StopDictation);
        }

        public int hashCode() {
            return -802065797;
        }

        public String toString() {
            return "StopDictation";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StopHoldToDictate;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StopHoldToDictate implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        public static final StopHoldToDictate INSTANCE = new StopHoldToDictate();

        private StopHoldToDictate() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StopHoldToDictate);
        }

        public int hashCode() {
            return 1036974494;
        }

        public String toString() {
            return "StopHoldToDictate";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$StartDictation;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "isHoldToDictate", "", "useGrpcStream", "<init>", "(ZZ)V", "()Z", "getUseGrpcStream", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class StartDictation implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        private final boolean isHoldToDictate;
        private final boolean useGrpcStream;

        public /* synthetic */ StartDictation(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? true : z2);
        }

        public static /* synthetic */ StartDictation copy$default(StartDictation startDictation, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = startDictation.isHoldToDictate;
            }
            if ((i & 2) != 0) {
                z2 = startDictation.useGrpcStream;
            }
            return startDictation.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getUseGrpcStream() {
            return this.useGrpcStream;
        }

        public final StartDictation copy(boolean isHoldToDictate, boolean useGrpcStream) {
            return new StartDictation(isHoldToDictate, useGrpcStream);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartDictation)) {
                return false;
            }
            StartDictation startDictation = (StartDictation) other;
            return this.isHoldToDictate == startDictation.isHoldToDictate && this.useGrpcStream == startDictation.useGrpcStream;
        }

        public final boolean getUseGrpcStream() {
            return this.useGrpcStream;
        }

        public int hashCode() {
            return Boolean.hashCode(this.useGrpcStream) + (Boolean.hashCode(this.isHoldToDictate) * 31);
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return "StartDictation(isHoldToDictate=" + this.isHoldToDictate + ", useGrpcStream=" + this.useGrpcStream + ")";
        }

        public StartDictation(boolean z, boolean z2) {
            this.isHoldToDictate = z;
            this.useGrpcStream = z2;
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/bubble/FlowBubbleUIEvent$TranscribeAudio;", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "isHoldToDictate", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class TranscribeAudio implements FlowBubbleUIEvent {
        public static final int $stable = 0;
        private final boolean isHoldToDictate;
        private final String message;

        public /* synthetic */ TranscribeAudio(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }

        public static /* synthetic */ TranscribeAudio copy$default(TranscribeAudio transcribeAudio, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = transcribeAudio.isHoldToDictate;
            }
            if ((i & 2) != 0) {
                str = transcribeAudio.message;
            }
            return transcribeAudio.copy(z, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsHoldToDictate() {
            return this.isHoldToDictate;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final TranscribeAudio copy(boolean isHoldToDictate, String message) {
            return new TranscribeAudio(isHoldToDictate, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TranscribeAudio)) {
                return false;
            }
            TranscribeAudio transcribeAudio = (TranscribeAudio) other;
            return this.isHoldToDictate == transcribeAudio.isHoldToDictate && Intrinsics.m14858c(this.message, transcribeAudio.message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int hashCode = Boolean.hashCode(this.isHoldToDictate) * 31;
            String str = this.message;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public final boolean isHoldToDictate() {
            return this.isHoldToDictate;
        }

        public String toString() {
            return "TranscribeAudio(isHoldToDictate=" + this.isHoldToDictate + ", message=" + this.message + ")";
        }

        public TranscribeAudio(boolean z, String str) {
            this.isHoldToDictate = z;
            this.message = str;
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/FlowScreenKt.java =====
package com.wispr.p010ui.bubble;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.connectivity.ConnectivityState;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.FloatingBarKt;
import com.wispr.shared.flow.FlowState;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C0670c5;
import p000.C3186j6;
import p000.C3721tk;
import p000.a02;
import p000.av3;
import p000.az1;
import p000.bz1;
import p000.cz1;
import p000.dz0;
import p000.ec4;
import p000.gp0;
import p000.gy3;
import p000.i13;
import p000.in1;
import p000.io0;
import p000.nx3;
import p000.t05;
import p000.tf6;
import p000.u52;
import p000.ug4;
import p000.uy3;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx1;
import p000.zy1;

@Metadata(m14735d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a·\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160\u00152\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00182\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00182\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00182\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00182\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00020\u001eH\u0007¢\u0006\u0004\b#\u0010$¨\u0006'²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002"}, m14736d2 = {"Landroid/content/Context;", "context", "", "showOfflineToast", "(Landroid/content/Context;)V", "Lav3;", "modifier", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "useCase", "Lkotlin/Function3;", "", "onOffsetChange", "screenWidthPx", "screenHeightPx", "marginPx", "shadowPaddingPx", "", "hideCopyButton", PreferenceKeys.KEY_SHRINK_BUBBLE, PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, "Lkotlin/Function2;", "Lcom/wispr/ui/bubble/RecordingToggleResult;", "onRecordingToggled", "Lkotlin/Function0;", "overrideOnTapActiveFlowBar", "overrideOnLongPressActiveFlowBar", "onDragStart", "onDragEnd", "onDictationRejectedOffline", "Lkotlin/Function1;", "onGestureDebounced", "onPressBlockedDuringRetry", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "onUIEvent", "FlowScreen", "(Lav3;Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;Lu52;IIIIZZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;III)V", "Lcom/wispr/connectivity/ConnectivityState;", "connectivityState", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FlowScreen(av3 av3Var, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, u52 u52Var, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, Function2<? super Boolean, ? super Boolean, RecordingToggleResult> function2, Function0<Boolean> function0, Function0<Boolean> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function1<? super Boolean, Unit> function1, Function0<Unit> function06, Function1<? super FlowBubbleUIEvent, Unit> function12, yo0 yo0Var, int i5, int i6, int i7) {
        av3 av3Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Function0<Boolean> function07;
        Function0<Boolean> function08;
        Function0<Unit> function09;
        Function0<Unit> function010;
        Function1<? super Boolean, Unit> function13;
        Function0<Unit> function011;
        gp0 gp0Var;
        Function0<Unit> function012;
        t05 m11860u;
        Function0<Unit> function013;
        Function0<Unit> function014;
        flowBubbleUseCaseImpl.getClass();
        u52Var.getClass();
        function2.getClass();
        function12.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-665427245);
        int i27 = i7 & 1;
        if (i27 != 0) {
            i8 = i5 | 6;
            av3Var2 = av3Var;
        } else if ((i5 & 6) == 0) {
            av3Var2 = av3Var;
            i8 = i5 | (gp0Var2.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= (i5 & 64) == 0 ? gp0Var2.m11832f(flowBubbleUseCaseImpl) : gp0Var2.m11836h(flowBubbleUseCaseImpl) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= gp0Var2.m11836h(u52Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= gp0Var2.m11828d(i) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= gp0Var2.m11828d(i2) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i8 |= gp0Var2.m11828d(i3) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i8 |= gp0Var2.m11828d(i4) ? 1048576 : 524288;
        }
        int i28 = i7 & 128;
        if (i28 != 0) {
            i8 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            i8 |= gp0Var2.m11834g(z) ? 8388608 : 4194304;
        }
        int i29 = i7 & y13.f42929j;
        if (i29 != 0) {
            i8 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            i9 = i29;
            i8 |= gp0Var2.m11834g(z2) ? 67108864 : 33554432;
            i10 = i7 & 512;
            int i30 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
            if (i10 == 0) {
                i8 |= WordLimitSheetLaunch.FLAGS;
            } else if ((i5 & WordLimitSheetLaunch.FLAGS) == 0) {
                i11 = i10;
                i8 |= gp0Var2.m11834g(z3) ? 536870912 : 268435456;
                i12 = i7 & 1024;
                if (i12 != 0) {
                    i14 = i6 | 6;
                    i13 = i12;
                } else if ((i6 & 6) == 0) {
                    i13 = i12;
                    i14 = i6 | (gp0Var2.m11834g(z4) ? 4 : 2);
                } else {
                    i13 = i12;
                    i14 = i6;
                }
                if ((i6 & 48) == 0) {
                    i14 |= gp0Var2.m11836h(function2) ? 32 : 16;
                }
                int i31 = i14;
                i15 = i7 & 4096;
                if (i15 != 0) {
                    i16 = i31 | 384;
                } else if ((i6 & 384) == 0) {
                    i16 = i31 | (gp0Var2.m11836h(function0) ? 256 : 128);
                } else {
                    i16 = i31;
                }
                i17 = i7 & 8192;
                if (i17 != 0) {
                    i18 = i16 | 3072;
                } else {
                    int i32 = i16;
                    if ((i6 & 3072) == 0) {
                        i32 |= gp0Var2.m11836h(function02) ? 2048 : 1024;
                    }
                    i18 = i32;
                }
                i19 = i7 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                if (i19 != 0) {
                    i20 = i18 | 24576;
                } else {
                    i20 = i18;
                    if ((i6 & 24576) == 0) {
                        i20 |= gp0Var2.m11836h(function03) ? 16384 : 8192;
                        i21 = i7 & 32768;
                        if (i21 == 0) {
                            i20 |= 196608;
                        } else if ((i6 & 196608) == 0) {
                            i20 |= gp0Var2.m11836h(function04) ? 131072 : 65536;
                        }
                        i22 = i7 & ETagPayloadStore.CHUNK_CHARS;
                        if (i22 == 0) {
                            i20 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            i20 |= gp0Var2.m11836h(function05) ? 1048576 : 524288;
                        }
                        i23 = i7 & 131072;
                        if (i23 == 0) {
                            i20 |= 12582912;
                        } else if ((i6 & 12582912) == 0) {
                            i20 |= gp0Var2.m11836h(function1) ? 8388608 : 4194304;
                        }
                        i24 = i7 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                        if (i24 == 0) {
                            i20 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            i20 |= gp0Var2.m11836h(function06) ? 67108864 : 33554432;
                        }
                        if ((i6 & WordLimitSheetLaunch.FLAGS) == 0) {
                            if (gp0Var2.m11836h(function12)) {
                                i30 = 536870912;
                            }
                            i20 |= i30;
                        }
                        if (gp0Var2.m11817V(i8 & 1, (i8 & 306783379) == 306783378 || (i20 & 306783379) != 306783378)) {
                            i25 = i3;
                            i26 = i4;
                            gp0Var2.m11820Y();
                            z5 = z;
                            z6 = z2;
                            z7 = z3;
                            z8 = z4;
                            function07 = function0;
                            function08 = function02;
                            function09 = function04;
                            function010 = function05;
                            function13 = function1;
                            function011 = function06;
                            gp0Var = gp0Var2;
                            function012 = function03;
                        } else {
                            av3 av3Var3 = i27 != 0 ? xu3.f42743d : av3Var2;
                            boolean z9 = i28 != 0 ? false : z;
                            boolean z10 = i9 != 0 ? false : z2;
                            boolean z11 = i11 != 0 ? false : z3;
                            boolean z12 = i13 != 0 ? false : z4;
                            Function0<Boolean> function015 = i15 != 0 ? null : function0;
                            Function0<Boolean> function016 = i17 != 0 ? null : function02;
                            Object obj = xo0.f42596a;
                            if (i19 != 0) {
                                Object m11815Q = gp0Var2.m11815Q();
                                if (m11815Q == obj) {
                                    m11815Q = new zx1(4);
                                    gp0Var2.m11851o0(m11815Q);
                                }
                                function013 = (Function0) m11815Q;
                            } else {
                                function013 = function03;
                            }
                            if (i21 != 0) {
                                Object m11815Q2 = gp0Var2.m11815Q();
                                if (m11815Q2 == obj) {
                                    m11815Q2 = new zx1(5);
                                    gp0Var2.m11851o0(m11815Q2);
                                }
                                function014 = (Function0) m11815Q2;
                            } else {
                                function014 = function04;
                            }
                            Function0<Unit> function017 = i22 != 0 ? null : function05;
                            Function0<Unit> function018 = function014;
                            Function1<? super Boolean, Unit> function14 = i23 != 0 ? null : function1;
                            Function0<Unit> function019 = i24 != 0 ? null : function06;
                            Function0<Unit> function020 = function013;
                            Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                            Function0<Unit> function021 = function017;
                            OverlayHapticFeedback rememberOverlayHapticFeedback = OverlayHapticFeedbackKt.rememberOverlayHapticFeedback(gp0Var2, 0);
                            Function1<? super Boolean, Unit> function15 = function14;
                            boolean z13 = FlowScreen$lambda$2(AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getConnectivityStateFlow(), gp0Var2, 0)) instanceof ConnectivityState.Disconnected;
                            uy3 m989k = AbstractC0302h.m989k(((BubbleRenderModel) AbstractC0498a.m1665b(flowBubbleUseCaseImpl.getBubbleRenderModelFlow(), gp0Var2, 0).getValue()).getFlowState(), gp0Var2);
                            boolean m11832f = gp0Var2.m11832f(m989k);
                            Object m11815Q3 = gp0Var2.m11815Q();
                            Object obj2 = m11815Q3;
                            if (m11832f || m11815Q3 == obj) {
                                C3186j6 c3186j6 = new C3186j6(19);
                                c3186j6.f25429e = m989k;
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(c3186j6);
                                obj2 = c3186j6;
                            }
                            Function0 function022 = (Function0) obj2;
                            Object m11815Q4 = gp0Var2.m11815Q();
                            if (m11815Q4 == obj) {
                                m11815Q4 = new ug4(0L);
                                gp0Var2.m11851o0(m11815Q4);
                            }
                            gy3 gy3Var = (gy3) m11815Q4;
                            Object m11815Q5 = gp0Var2.m11815Q();
                            if (m11815Q5 == obj) {
                                m11815Q5 = new ug4(0L);
                                gp0Var2.m11851o0(m11815Q5);
                            }
                            gy3 gy3Var2 = (gy3) m11815Q5;
                            Object m11815Q6 = gp0Var2.m11815Q();
                            if (m11815Q6 == obj) {
                                m11815Q6 = new io0(17);
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(m11815Q6);
                            }
                            C3721tk mo16702a = AbstractC0421m.f4874l.mo16702a(rememberOverlayHapticFeedback);
                            zy1 zy1Var = new zy1();
                            zy1Var.f44897d = av3Var3;
                            zy1Var.f44899e = flowBubbleUseCaseImpl;
                            zy1Var.f44902i = function2;
                            zy1Var.f44903v = u52Var;
                            zy1Var.f44904w = i;
                            zy1Var.f44877A = i2;
                            i25 = i3;
                            zy1Var.f44878B = i25;
                            av3 av3Var4 = av3Var3;
                            i26 = i4;
                            zy1Var.f44879L = i26;
                            zy1Var.f44880M = rememberOverlayHapticFeedback;
                            zy1Var.f44881N = z9;
                            zy1Var.f44882O = z10;
                            boolean z14 = z11;
                            zy1Var.f44883P = z14;
                            boolean z15 = z12;
                            zy1Var.f44884Q = z15;
                            zy1Var.f44885R = function12;
                            boolean z16 = z9;
                            zy1Var.f44886S = function15;
                            zy1Var.f44887T = z13;
                            zy1Var.f44888U = function021;
                            zy1Var.f44889V = context;
                            Function0<Boolean> function023 = function015;
                            zy1Var.f44890W = function023;
                            Function0<Boolean> function024 = function016;
                            zy1Var.f44891X = function024;
                            zy1Var.f44892Y = function020;
                            zy1Var.f44893Z = function018;
                            zy1Var.f44894a0 = function022;
                            zy1Var.f44895b0 = m989k;
                            Function0<Unit> function025 = function019;
                            zy1Var.f44896c0 = function025;
                            zy1Var.f44898d0 = (Function2) m11815Q6;
                            zy1Var.f44900e0 = gy3Var;
                            zy1Var.f44901f0 = gy3Var2;
                            VarHandle.storeStoreFence();
                            nx3.m17255f(mo16702a, i13.m12497E(85727123, zy1Var, gp0Var2), gp0Var2, 48);
                            gp0Var = gp0Var2;
                            function011 = function025;
                            z6 = z10;
                            function012 = function020;
                            function09 = function018;
                            function010 = function021;
                            function13 = function15;
                            function07 = function023;
                            av3Var2 = av3Var4;
                            z7 = z14;
                            z8 = z15;
                            z5 = z16;
                            function08 = function024;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u == null) {
                            az1 az1Var = new az1();
                            az1Var.f7333d = av3Var2;
                            az1Var.f7334e = flowBubbleUseCaseImpl;
                            az1Var.f7335i = u52Var;
                            az1Var.f7336v = i;
                            az1Var.f7337w = i2;
                            az1Var.f7315A = i25;
                            az1Var.f7316B = i26;
                            az1Var.f7317L = z5;
                            az1Var.f7318M = z6;
                            az1Var.f7319N = z7;
                            az1Var.f7320O = z8;
                            az1Var.f7321P = function2;
                            az1Var.f7322Q = function07;
                            az1Var.f7323R = function08;
                            az1Var.f7324S = function012;
                            az1Var.f7325T = function09;
                            az1Var.f7326U = function010;
                            az1Var.f7327V = function13;
                            az1Var.f7328W = function011;
                            az1Var.f7329X = function12;
                            az1Var.f7330Y = i5;
                            az1Var.f7331Z = i6;
                            az1Var.f7332a0 = i7;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = az1Var;
                            return;
                        }
                        return;
                    }
                }
                i21 = i7 & 32768;
                if (i21 == 0) {
                }
                i22 = i7 & ETagPayloadStore.CHUNK_CHARS;
                if (i22 == 0) {
                }
                i23 = i7 & 131072;
                if (i23 == 0) {
                }
                i24 = i7 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                if (i24 == 0) {
                }
                if ((i6 & WordLimitSheetLaunch.FLAGS) == 0) {
                }
                if (gp0Var2.m11817V(i8 & 1, (i8 & 306783379) == 306783378 || (i20 & 306783379) != 306783378)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            i11 = i10;
            i12 = i7 & 1024;
            if (i12 != 0) {
            }
            if ((i6 & 48) == 0) {
            }
            int i312 = i14;
            i15 = i7 & 4096;
            if (i15 != 0) {
            }
            i17 = i7 & 8192;
            if (i17 != 0) {
            }
            i19 = i7 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
            if (i19 != 0) {
            }
            i21 = i7 & 32768;
            if (i21 == 0) {
            }
            i22 = i7 & ETagPayloadStore.CHUNK_CHARS;
            if (i22 == 0) {
            }
            i23 = i7 & 131072;
            if (i23 == 0) {
            }
            i24 = i7 & ETagPayloadStore.WRITE_BUFFER_BYTES;
            if (i24 == 0) {
            }
            if ((i6 & WordLimitSheetLaunch.FLAGS) == 0) {
            }
            if (gp0Var2.m11817V(i8 & 1, (i8 & 306783379) == 306783378 || (i20 & 306783379) != 306783378)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        i9 = i29;
        i10 = i7 & 512;
        int i302 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i7 & 1024;
        if (i12 != 0) {
        }
        if ((i6 & 48) == 0) {
        }
        int i3122 = i14;
        i15 = i7 & 4096;
        if (i15 != 0) {
        }
        i17 = i7 & 8192;
        if (i17 != 0) {
        }
        i19 = i7 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
        if (i19 != 0) {
        }
        i21 = i7 & 32768;
        if (i21 == 0) {
        }
        i22 = i7 & ETagPayloadStore.CHUNK_CHARS;
        if (i22 == 0) {
        }
        i23 = i7 & 131072;
        if (i23 == 0) {
        }
        i24 = i7 & ETagPayloadStore.WRITE_BUFFER_BYTES;
        if (i24 == 0) {
        }
        if ((i6 & WordLimitSheetLaunch.FLAGS) == 0) {
        }
        if (gp0Var2.m11817V(i8 & 1, (i8 & 306783379) == 306783378 || (i20 & 306783379) != 306783378)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final ConnectivityState FlowScreen$lambda$2(zt5 zt5Var) {
        return (ConnectivityState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FlowScreen$lambda$3$0(zt5 zt5Var) {
        return (zt5Var.getValue() instanceof FlowState.Recording) || (zt5Var.getValue() instanceof FlowState.Processing) || (zt5Var.getValue() instanceof FlowState.Error) || (zt5Var.getValue() instanceof FlowState.Repair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FlowScreen$lambda$6$0(long j, boolean z, String str, String str2, uy3 uy3Var) {
        str2.getClass();
        uy3Var.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long longValue = currentTimeMillis - ((Number) uy3Var.getValue()).longValue();
        boolean z2 = longValue >= j;
        if (z2) {
            uy3Var.setValue(Long.valueOf(currentTimeMillis));
            if (z) {
                FlowLoggerKt.logd(str, str2 + " event allowed (" + longValue + "ms since last)");
                return z2;
            }
        } else if (z) {
            FlowLoggerKt.logd(str, str2 + " event ignored - debounced (" + longValue + "ms < " + j + "ms)");
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$7(av3 av3Var, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, Function2 function2, u52 u52Var, int i, int i2, int i3, int i4, OverlayHapticFeedback overlayHapticFeedback, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, Function1 function12, boolean z5, Function0 function0, Context context, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, zt5 zt5Var, Function0 function07, Function2 function22, gy3 gy3Var, boolean z6, String str, gy3 gy3Var2, yo0 yo0Var, int i5) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i5 & 1, (i5 & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new in1(20);
                gp0Var.m11851o0(m11815Q);
            }
            av3 m9695D = dz0.m9695D(av3Var, (Function1) m11815Q);
            boolean m11832f = gp0Var.m11832f(function12) | gp0Var.m11834g(z5) | gp0Var.m11832f(function0) | gp0Var.m11836h(context) | gp0Var.m11832f(function02) | gp0Var.m11836h(overlayHapticFeedback) | gp0Var.m11832f(function2) | gp0Var.m11832f(function1);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11832f || m11815Q2 == tf6Var) {
                bz1 bz1Var = new bz1(0);
                bz1Var.f8322e = function22;
                bz1Var.f8323i = gy3Var;
                bz1Var.f8324v = function12;
                bz1Var.f8325w = z5;
                bz1Var.f8313A = z6;
                bz1Var.f8314B = str;
                bz1Var.f8315L = function0;
                bz1Var.f8316M = context;
                bz1Var.f8317N = function02;
                bz1Var.f8318O = overlayHapticFeedback;
                bz1Var.f8319P = function2;
                bz1Var.f8320Q = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(bz1Var);
                obj = bz1Var;
            }
            Function0 function08 = (Function0) obj;
            boolean m11832f2 = gp0Var.m11832f(function12) | gp0Var.m11834g(z5) | gp0Var.m11832f(function0) | gp0Var.m11836h(context) | gp0Var.m11832f(function03) | gp0Var.m11836h(overlayHapticFeedback) | gp0Var.m11832f(function2) | gp0Var.m11832f(function1);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj2 = m11815Q3;
            if (m11832f2 || m11815Q3 == tf6Var) {
                bz1 bz1Var2 = new bz1(1);
                bz1Var2.f8322e = function22;
                bz1Var2.f8323i = gy3Var2;
                bz1Var2.f8324v = function12;
                bz1Var2.f8325w = z5;
                bz1Var2.f8313A = z6;
                bz1Var2.f8314B = str;
                bz1Var2.f8315L = function0;
                bz1Var2.f8316M = context;
                bz1Var2.f8317N = function03;
                bz1Var2.f8318O = overlayHapticFeedback;
                bz1Var2.f8319P = function2;
                bz1Var2.f8320Q = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(bz1Var2);
                obj2 = bz1Var2;
            }
            Function0 function09 = (Function0) obj2;
            boolean m11832f3 = gp0Var.m11832f(function03) | gp0Var.m11836h(overlayHapticFeedback) | gp0Var.m11832f(function2) | gp0Var.m11832f(function1);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj3 = m11815Q4;
            if (m11832f3 || m11815Q4 == tf6Var) {
                cz1 cz1Var = new cz1();
                cz1Var.f15501d = function03;
                cz1Var.f15502e = z6;
                cz1Var.f15503i = str;
                cz1Var.f15504v = overlayHapticFeedback;
                cz1Var.f15505w = function2;
                cz1Var.f15500A = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(cz1Var);
                obj3 = cz1Var;
            }
            Function0 function010 = (Function0) obj3;
            boolean m11832f4 = gp0Var.m11832f(zt5Var) | gp0Var.m11832f(function07);
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj4 = m11815Q5;
            if (m11832f4 || m11815Q5 == tf6Var) {
                C0670c5 c0670c5 = new C0670c5(1);
                c0670c5.f8452e = zt5Var;
                c0670c5.f8453i = function07;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c0670c5);
                obj4 = c0670c5;
            }
            FloatingBarKt.FloatingBar(m9695D, flowBubbleUseCaseImpl, function2, u52Var, i, i2, i3, i4, 0, 0, overlayHapticFeedback, z, z2, z3, z4, function1, function08, function09, function010, function04, function05, function06, (Function0) obj4, gp0Var, FlowBubbleUseCaseImpl.$stable << 3, OverlayHapticFeedback.$stable, 0, 768);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$7$0$0(a02 a02Var) {
        a02Var.getClass();
        a02Var.mo10a(false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$7$1$0(Function2 function2, gy3 gy3Var, Function1 function1, boolean z, boolean z2, String str, Function0 function0, Context context, Function0 function02, OverlayHapticFeedback overlayHapticFeedback, Function2 function22, Function1 function12) {
        if (!((Boolean) function2.invoke("onTap", gy3Var)).booleanValue()) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            return Unit.f27308a;
        }
        if (z) {
            if (z2) {
                FlowLoggerKt.logd(str, "onTap blocked - offline");
            }
            if (function0 != null) {
                function0.invoke();
            }
            showOfflineToast(context);
            return Unit.f27308a;
        }
        if (function02 != null && ((Boolean) function02.invoke()).booleanValue()) {
            return Unit.f27308a;
        }
        if (z2) {
            FlowLoggerKt.logd(str, "onTap");
        }
        overlayHapticFeedback.mo22815performHapticFeedbackCdsT49E(16);
        FlowBubbleUIEvent followUp = ((RecordingToggleResult) function22.invoke(Boolean.TRUE, Boolean.FALSE)).getFollowUp();
        if (followUp != null) {
            function12.invoke(followUp);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FlowScreen$lambda$7$2$0(Function2 function2, gy3 gy3Var, Function1 function1, boolean z, boolean z2, String str, Function0 function0, Context context, Function0 function02, OverlayHapticFeedback overlayHapticFeedback, Function2 function22, Function1 function12) {
        if (!((Boolean) function2.invoke("onLongPress", gy3Var)).booleanValue()) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            return false;
        }
        if (z) {
            if (z2) {
                FlowLoggerKt.logd(str, "onLongPress blocked - offline");
            }
            if (function0 != null) {
                function0.invoke();
            }
            showOfflineToast(context);
            return false;
        }
        if (function02 != null && ((Boolean) function02.invoke()).booleanValue()) {
            return false;
        }
        if (z2) {
            FlowLoggerKt.logd(str, "onLongPress");
        }
        overlayHapticFeedback.mo22815performHapticFeedbackCdsT49E(0);
        Boolean bool = Boolean.TRUE;
        RecordingToggleResult recordingToggleResult = (RecordingToggleResult) function22.invoke(bool, bool);
        FlowBubbleUIEvent followUp = recordingToggleResult.getFollowUp();
        if (followUp != null) {
            function12.invoke(followUp);
        }
        return recordingToggleResult.getEngagedDictation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$7$3$0(Function0 function0, boolean z, String str, OverlayHapticFeedback overlayHapticFeedback, Function2 function2, Function1 function1) {
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            return Unit.f27308a;
        }
        if (z) {
            FlowLoggerKt.logd(str, "onFingerUpAfterLongPress");
        }
        overlayHapticFeedback.mo22815performHapticFeedbackCdsT49E(13);
        Boolean bool = Boolean.TRUE;
        FlowBubbleUIEvent followUp = ((RecordingToggleResult) function2.invoke(bool, bool)).getFollowUp();
        if (followUp != null) {
            function1.invoke(followUp);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$7$4$0(zt5 zt5Var, Function0 function0) {
        if (FlowStateExtKt.isRetryingError((FlowState) zt5Var.getValue()) && function0 != null) {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowScreen$lambda$8(av3 av3Var, FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, u52 u52Var, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, Function2 function2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function1, Function0 function06, Function1 function12, int i5, int i6, int i7, yo0 yo0Var, int i8) {
        FlowScreen(av3Var, flowBubbleUseCaseImpl, u52Var, i, i2, i3, i4, z, z2, z3, z4, function2, function0, function02, function03, function04, function05, function1, function06, function12, yo0Var, ec4.m9957S(i5 | 1), ec4.m9957S(i6), i7);
        return Unit.f27308a;
    }

    private static final void showOfflineToast(Context context) {
        Toast.makeText(context, context.getString(C1966R.string.flow_bubble_offline_toast), 0).show();
    }
}

// ===== FILE: com/wispr/p010ui/bubble/FlowStateExtKt.java =====
package com.wispr.p010ui.bubble;

import com.wispr.shared.flow.FlowState;
import java.util.Objects;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\"\u0015\u0010\u0003\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m14736d2 = {"isHoldToDictate", "", "Lcom/wispr/shared/flow/FlowState;", "isActionableError", "(Lcom/wispr/shared/flow/FlowState;)Z", "isRetryingError", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowStateExtKt {
    public static final boolean isActionableError(FlowState flowState) {
        flowState.getClass();
        return (flowState instanceof FlowState.Error) && !((FlowState.Error) flowState).getLoading();
    }

    public static final boolean isHoldToDictate(FlowState flowState) {
        flowState.getClass();
        Objects.checkIndex(0, 7);
        if (flowState != null) {
            if (flowState instanceof FlowState.Recording) {
                return ((FlowState.Recording) flowState).isHoldToDictate();
            }
            if (flowState instanceof FlowState.Processing) {
                return ((FlowState.Processing) flowState).isHoldToDictate();
            }
            if ((flowState instanceof FlowState.Idle) || (flowState instanceof FlowState.Ready) || (flowState instanceof FlowState.Error) || (flowState instanceof FlowState.Repair)) {
                return false;
            }
        }
        ra0.m18540d();
        return false;
    }

    public static final boolean isRetryingError(FlowState flowState) {
        flowState.getClass();
        return (flowState instanceof FlowState.Error) && ((FlowState.Error) flowState).getLoading();
    }
}

// ===== FILE: com/wispr/p010ui/bubble/IconHorizontalPos.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/bubble/IconHorizontalPos;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IconHorizontalPos {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ IconHorizontalPos[] $VALUES;
    public static final IconHorizontalPos Left = new IconHorizontalPos("Left", 0);
    public static final IconHorizontalPos Right = new IconHorizontalPos("Right", 1);

    private static final /* synthetic */ IconHorizontalPos[] $values() {
        return new IconHorizontalPos[]{Left, Right};
    }

    static {
        IconHorizontalPos[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private IconHorizontalPos(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static IconHorizontalPos valueOf(String str) {
        return (IconHorizontalPos) Enum.valueOf(IconHorizontalPos.class, str);
    }

    public static IconHorizontalPos[] values() {
        return (IconHorizontalPos[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/bubble/IconVerticalPos.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/bubble/IconVerticalPos;", "", "<init>", "(Ljava/lang/String;I)V", "Top", "Bottom", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IconVerticalPos {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ IconVerticalPos[] $VALUES;
    public static final IconVerticalPos Top = new IconVerticalPos("Top", 0);
    public static final IconVerticalPos Bottom = new IconVerticalPos("Bottom", 1);

    private static final /* synthetic */ IconVerticalPos[] $values() {
        return new IconVerticalPos[]{Top, Bottom};
    }

    static {
        IconVerticalPos[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private IconVerticalPos(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static IconVerticalPos valueOf(String str) {
        return (IconVerticalPos) Enum.valueOf(IconVerticalPos.class, str);
    }

    public static IconVerticalPos[] values() {
        return (IconVerticalPos[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/bubble/IdleStateConfig.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/IdleStateConfig;", "", "IdleDefaultVisibleConfig", "IdleInvisibleFocusClearedConfig", "IdleInvisibleFocusedConfig", "Lcom/wispr/ui/bubble/IdleStateConfig$IdleDefaultVisibleConfig;", "Lcom/wispr/ui/bubble/IdleStateConfig$IdleInvisibleFocusClearedConfig;", "Lcom/wispr/ui/bubble/IdleStateConfig$IdleInvisibleFocusedConfig;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface IdleStateConfig {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/IdleStateConfig$IdleDefaultVisibleConfig;", "Lcom/wispr/ui/bubble/IdleStateConfig;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class IdleDefaultVisibleConfig implements IdleStateConfig {
        public static final int $stable = 0;
        public static final IdleDefaultVisibleConfig INSTANCE = new IdleDefaultVisibleConfig();

        private IdleDefaultVisibleConfig() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IdleDefaultVisibleConfig);
        }

        public int hashCode() {
            return -1694239274;
        }

        public String toString() {
            return "IdleDefaultVisibleConfig";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/IdleStateConfig$IdleInvisibleFocusClearedConfig;", "Lcom/wispr/ui/bubble/IdleStateConfig;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class IdleInvisibleFocusClearedConfig implements IdleStateConfig {
        public static final int $stable = 0;
        public static final IdleInvisibleFocusClearedConfig INSTANCE = new IdleInvisibleFocusClearedConfig();

        private IdleInvisibleFocusClearedConfig() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IdleInvisibleFocusClearedConfig);
        }

        public int hashCode() {
            return 101219584;
        }

        public String toString() {
            return "IdleInvisibleFocusClearedConfig";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/IdleStateConfig$IdleInvisibleFocusedConfig;", "Lcom/wispr/ui/bubble/IdleStateConfig;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class IdleInvisibleFocusedConfig implements IdleStateConfig {
        public static final int $stable = 0;
        public static final IdleInvisibleFocusedConfig INSTANCE = new IdleInvisibleFocusedConfig();

        private IdleInvisibleFocusedConfig() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IdleInvisibleFocusedConfig);
        }

        public int hashCode() {
            return -2100675985;
        }

        public String toString() {
            return "IdleInvisibleFocusedConfig";
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/OverlayHapticFeedback.java =====
package com.wispr.p010ui.bubble;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import kotlin.Metadata;
import p000.fb2;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/bubble/OverlayHapticFeedback;", "Lfb2;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "hapticFeedbackType", "", "performHapticFeedback-CdsT49E", "(I)V", "performHapticFeedback", "Landroid/os/Vibrator;", "vibrator", "Landroid/os/Vibrator;", "", "hasVibrator", "Z", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OverlayHapticFeedback implements fb2 {
    public static final int $stable = 8;
    private final boolean hasVibrator;
    private final Vibrator vibrator;

    public OverlayHapticFeedback(Context context) {
        context.getClass();
        Object systemService = context.getApplicationContext().getSystemService("vibrator_manager");
        systemService.getClass();
        Vibrator defaultVibrator = ((VibratorManager) systemService).getDefaultVibrator();
        defaultVibrator.getClass();
        this.vibrator = defaultVibrator;
        this.hasVibrator = defaultVibrator.hasVibrator();
    }

    @Override // p000.fb2
    /* renamed from: performHapticFeedback-CdsT49E, reason: not valid java name */
    public void mo22815performHapticFeedbackCdsT49E(int hapticFeedbackType) {
        if (this.hasVibrator) {
            VibrationEffect createPredefined = hapticFeedbackType == 0 ? VibrationEffect.createPredefined(5) : hapticFeedbackType == 17 ? VibrationEffect.createPredefined(1) : (hapticFeedbackType == 16 || hapticFeedbackType == 13 || hapticFeedbackType == 21) ? VibrationEffect.createPredefined(0) : (hapticFeedbackType == 23 || hapticFeedbackType == 9) ? VibrationEffect.createPredefined(2) : VibrationEffect.createPredefined(2);
            createPredefined.getClass();
            this.vibrator.vibrate(createPredefined);
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/OverlayHapticFeedbackKt.java =====
package com.wispr.p010ui.bubble;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import kotlin.Metadata;
import p000.gp0;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/OverlayHapticFeedback;", "rememberOverlayHapticFeedback", "(Lyo0;I)Lcom/wispr/ui/bubble/OverlayHapticFeedback;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OverlayHapticFeedbackKt {
    public static final OverlayHapticFeedback rememberOverlayHapticFeedback(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        Object m11815Q = gp0Var.m11815Q();
        if (m11815Q == xo0.f42596a) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            m11815Q = new OverlayHapticFeedback(applicationContext);
            gp0Var.m11851o0(m11815Q);
        }
        return (OverlayHapticFeedback) m11815Q;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/RecordingToggleResult.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/bubble/RecordingToggleResult;", "", "followUp", "Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "engagedDictation", "", "<init>", "(Lcom/wispr/ui/bubble/FlowBubbleUIEvent;Z)V", "getFollowUp", "()Lcom/wispr/ui/bubble/FlowBubbleUIEvent;", "getEngagedDictation", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RecordingToggleResult {
    public static final int $stable = 8;
    private final boolean engagedDictation;
    private final FlowBubbleUIEvent followUp;

    public RecordingToggleResult(FlowBubbleUIEvent flowBubbleUIEvent, boolean z) {
        this.followUp = flowBubbleUIEvent;
        this.engagedDictation = z;
    }

    public static /* synthetic */ RecordingToggleResult copy$default(RecordingToggleResult recordingToggleResult, FlowBubbleUIEvent flowBubbleUIEvent, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            flowBubbleUIEvent = recordingToggleResult.followUp;
        }
        if ((i & 2) != 0) {
            z = recordingToggleResult.engagedDictation;
        }
        return recordingToggleResult.copy(flowBubbleUIEvent, z);
    }

    /* renamed from: component1, reason: from getter */
    public final FlowBubbleUIEvent getFollowUp() {
        return this.followUp;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEngagedDictation() {
        return this.engagedDictation;
    }

    public final RecordingToggleResult copy(FlowBubbleUIEvent followUp, boolean engagedDictation) {
        return new RecordingToggleResult(followUp, engagedDictation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingToggleResult)) {
            return false;
        }
        RecordingToggleResult recordingToggleResult = (RecordingToggleResult) other;
        return Intrinsics.m14858c(this.followUp, recordingToggleResult.followUp) && this.engagedDictation == recordingToggleResult.engagedDictation;
    }

    public final boolean getEngagedDictation() {
        return this.engagedDictation;
    }

    public final FlowBubbleUIEvent getFollowUp() {
        return this.followUp;
    }

    public int hashCode() {
        FlowBubbleUIEvent flowBubbleUIEvent = this.followUp;
        return Boolean.hashCode(this.engagedDictation) + ((flowBubbleUIEvent == null ? 0 : flowBubbleUIEvent.hashCode()) * 31);
    }

    public String toString() {
        return "RecordingToggleResult(followUp=" + this.followUp + ", engagedDictation=" + this.engagedDictation + ")";
    }
}

// ===== FILE: com/wispr/p010ui/bubble/SnoozeConstants.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/bubble/SnoozeConstants;", "", "<init>", "()V", "SHOW_DELAY_MS", "", "EXIT_DURATION_MS", "", "CENTER_BOTTOM_FRACTION", "", "CIRCLE_HALF_DP", "WINDOW_BOTTOM_MARGIN_DP", "WINDOW_WIDTH_DP", "PROXIMITY_THRESHOLD_DP", "MAX_GRAVITY_X_DP", "MAX_GRAVITY_Y_DP", "GRAVITY_EASING_FACTOR", "SNOOZE_DURATION_MS", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SnoozeConstants {
    public static final int $stable = 0;
    public static final float CENTER_BOTTOM_FRACTION = 0.07f;
    public static final int CIRCLE_HALF_DP = 43;
    public static final int EXIT_DURATION_MS = 150;
    public static final float GRAVITY_EASING_FACTOR = 8.0f;
    public static final SnoozeConstants INSTANCE = new SnoozeConstants();
    public static final int MAX_GRAVITY_X_DP = 50;
    public static final int MAX_GRAVITY_Y_DP = 20;
    public static final int PROXIMITY_THRESHOLD_DP = 100;
    public static final long SHOW_DELAY_MS = 250;
    public static final long SNOOZE_DURATION_MS = 600000;
    public static final int WINDOW_BOTTOM_MARGIN_DP = 30;
    public static final int WINDOW_WIDTH_DP = 200;

    private SnoozeConstants() {
    }
}

// ===== FILE: com/wispr/p010ui/bubble/SnoozeStateHolder.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u000f\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0006\u0010\u0011\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/bubble/SnoozeStateHolder;", "", "<init>", "()V", "_isSnoozed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isSnoozed", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "endSnoozeCallback", "Lkotlin/Function0;", "", "setSnoozed", "snoozed", "setEndSnoozeCallback", "callback", "endSnooze", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SnoozeStateHolder {
    public static final int $stable = 0;
    public static final SnoozeStateHolder INSTANCE = new SnoozeStateHolder();
    private static final MutableStateFlow<Boolean> _isSnoozed;
    private static volatile Function0<Unit> endSnoozeCallback;
    private static final StateFlow<Boolean> isSnoozed;

    static {
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(Boolean.FALSE);
        _isSnoozed = m15518a;
        isSnoozed = FlowKt.m15459b(m15518a);
    }

    private SnoozeStateHolder() {
    }

    public final boolean endSnooze() {
        Function0<Unit> function0 = endSnoozeCallback;
        if (function0 == null) {
            return false;
        }
        function0.invoke();
        return true;
    }

    public final StateFlow<Boolean> isSnoozed() {
        return isSnoozed;
    }

    public final void setEndSnoozeCallback(Function0<Unit> callback) {
        endSnoozeCallback = callback;
    }

    public final void setSnoozed(boolean snoozed) {
        _isSnoozed.setValue(Boolean.valueOf(snoozed));
    }
}

// ===== FILE: com/wispr/p010ui/bubble/VisibilityWatchdogDecision.java =====
package com.wispr.p010ui.bubble;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;
import p000.ts3;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/bubble/VisibilityWatchdogDecision;", "", "graceTicks", "", "<init>", "(I)V", "violationTicks", "onTick", "Lcom/wispr/ui/bubble/VisibilityWatchdogDecision$Action;", "isServiceInitialized", "", "hasOverlayPermission", "stateIsVisible", "viewAttached", "ticks", "getTicks", "()I", "Action", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class VisibilityWatchdogDecision {
    public static final int $stable = 8;
    private final int graceTicks;
    private int violationTicks;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/bubble/VisibilityWatchdogDecision$Action;", "", "<init>", "(Ljava/lang/String;I)V", "Skip", "Observed", "Recover", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Action {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action Skip = new Action("Skip", 0);
        public static final Action Observed = new Action("Observed", 1);
        public static final Action Recover = new Action("Recover", 2);

        private static final /* synthetic */ Action[] $values() {
            return new Action[]{Skip, Observed, Recover};
        }

        static {
            Action[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Action(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }
    }

    public VisibilityWatchdogDecision(int i) {
        this.graceTicks = i;
        if (i > 0) {
            return;
        }
        ts3.m19578s(xp5.m20978j(i, "graceTicks must be > 0, got "));
        throw null;
    }

    /* renamed from: getTicks, reason: from getter */
    public final int getViolationTicks() {
        return this.violationTicks;
    }

    public final Action onTick(boolean isServiceInitialized, boolean hasOverlayPermission, boolean stateIsVisible, boolean viewAttached) {
        if (!isServiceInitialized) {
            this.violationTicks = 0;
            return Action.Skip;
        }
        if (!hasOverlayPermission) {
            this.violationTicks = 0;
            return Action.Skip;
        }
        if (!stateIsVisible || viewAttached) {
            this.violationTicks = 0;
            return Action.Skip;
        }
        int i = this.violationTicks + 1;
        this.violationTicks = i;
        if (i < this.graceTicks) {
            return Action.Observed;
        }
        this.violationTicks = 0;
        return Action.Recover;
    }
}
