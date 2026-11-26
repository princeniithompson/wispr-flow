
// ===== FILE: com/wispr/p010ui/extension/AccessibilityNodeInfoExtensionKt.java =====
package com.wispr.p010ui.extension;

import android.view.accessibility.AccessibilityNodeInfo;
import com.wispr.p010ui.accessibility.BubbleVisibilityPolicy;
import com.wispr.p010ui.accessibility.FocusedNodeFinder;
import com.wispr.p010ui.accessibility.SoftKeyboardStateTracker;
import com.wispr.p010ui.accessibility.SystemUIEvent;
import com.wispr.p010ui.accessibility.ViewClearConfidence;
import com.wispr.p010ui.accessibility.ViewFocusConfidence;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import p000.C3421m4;

@Metadata(m14735d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aZ\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b¨\u0006\r"}, m14736d2 = {"toSystemUIEvent", "Lcom/wispr/ui/accessibility/SystemUIEvent;", "Landroid/view/accessibility/AccessibilityNodeInfo;", "eventType", "", "keyboardState", "Lcom/wispr/ui/accessibility/SoftKeyboardStateTracker$KeyboardState;", "onLogMsg", "Lkotlin/Function1;", "", "", "onPackageNameUpdate", "onViewClassResolved", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityNodeInfoExtensionKt {
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018e, code lost:
    
        if (r2 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0190, code lost:
    
        r28.invoke("#toSystemEvent Editable view focused with keyboard present (" + r27.name() + "), ViewFocused. Type = " + r26 + ", class = " + r5);
        r0 = new com.wispr.ui.accessibility.SystemUIEvent.SystemFocusUIEvent.ViewFocused(com.wispr.p010ui.accessibility.ViewFocusConfidence.EditableFocusedWithKeyboard, false, 2, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01be A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:27:0x00ae, B:29:0x00b4, B:30:0x00bd, B:32:0x00c6, B:34:0x00cc, B:35:0x00d1, B:37:0x00d7, B:38:0x00dd, B:41:0x010d, B:45:0x012f, B:47:0x0135, B:48:0x014e, B:50:0x0154, B:52:0x015d, B:54:0x0165, B:58:0x0172, B:70:0x0190, B:75:0x01be, B:77:0x01e0, B:78:0x0200), top: B:26:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SystemUIEvent toSystemUIEvent(AccessibilityNodeInfo accessibilityNodeInfo, int i, SoftKeyboardStateTracker.KeyboardState keyboardState, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13) {
        boolean z;
        boolean z2;
        SystemUIEvent viewFocusCleared;
        String obj;
        accessibilityNodeInfo.getClass();
        keyboardState.getClass();
        function1.getClass();
        function12.getClass();
        function13.getClass();
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (keyboardState == SoftKeyboardStateTracker.KeyboardState.DISAPPEARING) {
            function1.invoke("Keyboard is dismissing, ViewFocusCleared. Type = " + i);
            function13.invoke(null);
            return new SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared(ViewClearConfidence.KeyboardDisappearing);
        }
        SoftKeyboardStateTracker.KeyboardState keyboardState2 = SoftKeyboardStateTracker.KeyboardState.FULLY_VISIBLE;
        boolean z3 = keyboardState == keyboardState2 || keyboardState == SoftKeyboardStateTracker.KeyboardState.APPEARING;
        boolean z4 = keyboardState == keyboardState2;
        boolean z5 = z3;
        AccessibilityNodeInfo findFocusedNode$default = FocusedNodeFinder.findFocusedNode$default(FocusedNodeFinder.INSTANCE, accessibilityNodeInfo, z5, false, 4, null);
        int i2 = 2;
        if (findFocusedNode$default == null) {
            function13.invoke(null);
            if (z4) {
                function1.invoke("#toSystemEvent No focused node found, BUT keyboard is fully visible. Type = " + i);
                return new SystemUIEvent.SystemFocusUIEvent.ViewFocused(ViewFocusConfidence.SoftKeyboardVisible, false, i2, defaultConstructorMarker);
            }
            function1.invoke("#toSystemEvent No focused node found, ViewFocusCleared. Type = " + i);
            return new SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared(i == 4096 ? ViewClearConfidence.ViewScrolledFocusNotFound : ViewClearConfidence.NoFocusedNodeFound);
        }
        try {
            CharSequence className = findFocusedNode$default.getClassName();
            String obj2 = className != null ? className.toString() : null;
            function13.invoke(obj2);
            CharSequence packageName = findFocusedNode$default.getPackageName();
            if (packageName != null && (obj = packageName.toString()) != null) {
                function12.invoke(obj);
            }
            CharSequence packageName2 = findFocusedNode$default.getPackageName();
            String obj3 = packageName2 != null ? packageName2.toString() : null;
            BubbleVisibilityPolicy bubbleVisibilityPolicy = BubbleVisibilityPolicy.INSTANCE;
            BubbleVisibilityPolicy.Decision evaluate = bubbleVisibilityPolicy.evaluate(findFocusedNode$default.getInputType(), null, obj3, obj2, new BubbleVisibilityPolicy.NodePasswordState.Known(findFocusedNode$default.isPassword()), z5, bubbleVisibilityPolicy.isNotificationReplyContext(obj3, null));
            bubbleVisibilityPolicy.logDecision(evaluate);
            if (!evaluate.getAllow()) {
                function1.invoke("#toSystemEvent Password/numeric/phone input field detected, ViewFocusCleared. Type = " + i + ", class = " + obj2);
                SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared viewFocusCleared2 = new SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared(ViewClearConfidence.ForcedHide);
                if (findFocusedNode$default != accessibilityNodeInfo) {
                    findFocusedNode$default.recycle();
                }
                return viewFocusCleared2;
            }
            if (evaluate.getBaseExcluded()) {
                function1.invoke("#toSystemEvent Excluded field allowed by override=" + evaluate.getOverrideReason() + ", class = " + obj2);
            }
            boolean isEditable = findFocusedNode$default.isEditable();
            boolean z6 = obj2 != null && (StringsKt.m15161F(obj2, "EditText", false) || StringsKt.m15161F(obj2, "TextInputEditText", false) || StringsKt.m15161F(obj2, "AutoCompleteTextView", false));
            if (obj2 != null) {
                z = true;
                if (StringsKt.m15161F(obj2, "WebView", false) && (isEditable || z5)) {
                    z2 = true;
                    if (!isEditable && !z6 && !z2) {
                        z = false;
                    }
                    if (!z) {
                        function1.invoke("#toSystemEvent Editable view focused, ViewFocused. Type = " + i + ", class = " + obj2);
                        viewFocusCleared = new SystemUIEvent.SystemFocusUIEvent.ViewFocused(ViewFocusConfidence.EditableFocused, false, 2, null);
                    } else if (z4) {
                        function1.invoke("#toSystemEvent Keyboard fully visible but no editable view focused, ViewFocused. Type = " + i + ", class = " + obj2);
                        viewFocusCleared = new SystemUIEvent.SystemFocusUIEvent.ViewFocused(ViewFocusConfidence.SoftKeyboardVisible, false, 2, null);
                    } else {
                        function1.invoke("#toSystemEvent Non-editable view focused, ViewFocusCleared. Type = " + i + ", class = " + obj2);
                        viewFocusCleared = new SystemUIEvent.SystemFocusUIEvent.ViewFocusCleared(ViewClearConfidence.NoEditableViewFocused);
                    }
                    if (findFocusedNode$default != accessibilityNodeInfo) {
                        findFocusedNode$default.recycle();
                    }
                    return viewFocusCleared;
                }
            } else {
                z = true;
            }
            z2 = false;
            if (!isEditable) {
                z = false;
            }
            if (!z) {
            }
            if (findFocusedNode$default != accessibilityNodeInfo) {
            }
            return viewFocusCleared;
        } catch (Throwable th) {
            if (findFocusedNode$default != accessibilityNodeInfo) {
                findFocusedNode$default.recycle();
            }
            throw th;
        }
    }

    public static /* synthetic */ SystemUIEvent toSystemUIEvent$default(AccessibilityNodeInfo accessibilityNodeInfo, int i, SoftKeyboardStateTracker.KeyboardState keyboardState, Function1 function1, Function1 function12, Function1 function13, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function13 = new C3421m4(0);
        }
        return toSystemUIEvent(accessibilityNodeInfo, i, keyboardState, function1, function12, function13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSystemUIEvent$lambda$0(String str) {
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/extension/BatteryOptimizationStateKt.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.ec3;
import p000.gp0;
import p000.oh3;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14736d2 = {"Lzt5;", "", "rememberBatteryOptimizationExemptState", "(Lyo0;I)Lzt5;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryOptimizationStateKt {
    public static final zt5 rememberBatteryOptimizationExemptState(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
        Boolean valueOf = Boolean.valueOf(ContextExtensionKt.isBatteryOptimizationExempt(context));
        boolean m11836h = gp0Var.m11836h(ec3Var) | gp0Var.m11836h(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11836h || m11815Q == xo0.f42596a) {
            m11815Q = new C2024xf9547f63(ec3Var, context, null);
            gp0Var.m11851o0(m11815Q);
        }
        return AbstractC0302h.m987i(valueOf, ec3Var, (Function2) m11815Q, gp0Var, 0);
    }
}

// ===== FILE: com/wispr/p010ui/extension/C2024xf9547f63.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.rt4;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lrt4;", "", "", "<anonymous>", "(Lrt4;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.extension.BatteryOptimizationStateKt$rememberBatteryOptimizationExemptState$1$1", m19201f = "BatteryOptimizationState.kt", m19202l = {34}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.extension.BatteryOptimizationStateKt$rememberBatteryOptimizationExemptState$1$1 */
/* loaded from: classes3.dex */
public final class C2024xf9547f63 extends SuspendLambda implements Function2<rt4, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14144d;

    /* renamed from: e */
    public /* synthetic */ Object f14145e;

    /* renamed from: i */
    public final /* synthetic */ ec3 f14146i;

    /* renamed from: v */
    public final /* synthetic */ Context f14147v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.extension.BatteryOptimizationStateKt$rememberBatteryOptimizationExemptState$1$1$1", m19201f = "BatteryOptimizationState.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.extension.BatteryOptimizationStateKt$rememberBatteryOptimizationExemptState$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ rt4 f14148d;

        /* renamed from: e */
        public final /* synthetic */ Context f14149e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(nv0 nv0Var, rt4 rt4Var, Context context) {
            super(2, nv0Var);
            this.f14148d = rt4Var;
            this.f14149e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(nv0Var, this.f14148d, this.f14149e);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            this.f14148d.setValue(Boolean.valueOf(ContextExtensionKt.isBatteryOptimizationExempt(this.f14149e)));
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2024xf9547f63(ec3 ec3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14146i = ec3Var;
        this.f14147v = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        C2024xf9547f63 c2024xf9547f63 = new C2024xf9547f63(this.f14146i, this.f14147v, nv0Var);
        c2024xf9547f63.f14145e = obj;
        return c2024xf9547f63;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2024xf9547f63) create((rt4) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rt4 rt4Var = (rt4) this.f14145e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14144d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Lifecycle.State state = Lifecycle.State.f5618w;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, rt4Var, this.f14147v);
            this.f14145e = null;
            this.f14144d = 1;
            if (AbstractC0517u.m1680a(this.f14146i, state, anonymousClass1, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/extension/CompactCount.java =====
package com.wispr.p010ui.extension;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/extension/CompactCount;", "", "mantissa", "", "scale", "Lcom/wispr/ui/extension/CountScale;", "<init>", "(Ljava/lang/String;Lcom/wispr/ui/extension/CountScale;)V", "getMantissa", "()Ljava/lang/String;", "getScale", "()Lcom/wispr/ui/extension/CountScale;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CompactCount {
    public static final int $stable = 0;
    private final String mantissa;
    private final CountScale scale;

    public CompactCount(String str, CountScale countScale) {
        str.getClass();
        countScale.getClass();
        this.mantissa = str;
        this.scale = countScale;
    }

    public static /* synthetic */ CompactCount copy$default(CompactCount compactCount, String str, CountScale countScale, int i, Object obj) {
        if ((i & 1) != 0) {
            str = compactCount.mantissa;
        }
        if ((i & 2) != 0) {
            countScale = compactCount.scale;
        }
        return compactCount.copy(str, countScale);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMantissa() {
        return this.mantissa;
    }

    /* renamed from: component2, reason: from getter */
    public final CountScale getScale() {
        return this.scale;
    }

    public final CompactCount copy(String mantissa, CountScale scale) {
        mantissa.getClass();
        scale.getClass();
        return new CompactCount(mantissa, scale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompactCount)) {
            return false;
        }
        CompactCount compactCount = (CompactCount) other;
        return Intrinsics.m14858c(this.mantissa, compactCount.mantissa) && this.scale == compactCount.scale;
    }

    public final String getMantissa() {
        return this.mantissa;
    }

    public final CountScale getScale() {
        return this.scale;
    }

    public int hashCode() {
        return this.scale.hashCode() + (this.mantissa.hashCode() * 31);
    }

    public String toString() {
        return "CompactCount(mantissa=" + this.mantissa + ", scale=" + this.scale + ")";
    }
}

// ===== FILE: com/wispr/p010ui/extension/ComposableExtensionKt.java =====
package com.wispr.p010ui.extension;

import android.content.res.Configuration;
import androidx.compose.p001ui.platform.AbstractC0415g;
import kotlin.Metadata;
import p000.bf1;
import p000.gp0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"Lbf1;", "onboardingVideoSize", "(Lyo0;I)F", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableExtensionKt {
    public static final float onboardingVideoSize(yo0 yo0Var, int i) {
        Configuration configuration = (Configuration) ((gp0) yo0Var).m11840j(AbstractC0415g.f4836a);
        float f = configuration.screenWidthDp;
        float f2 = configuration.screenHeightDp;
        if (configuration.orientation != 1) {
            f = f2;
        }
        bf1 m2458b = bf1.m2458b(360.0f);
        bf1 m2458b2 = bf1.m2458b(f);
        if (m2458b.compareTo(m2458b2) > 0) {
            m2458b = m2458b2;
        }
        return m2458b.f7694d;
    }
}

// ===== FILE: com/wispr/p010ui/extension/ContextExtensionKt$awaitWindowFocus$1.java =====
package com.wispr.p010ui.extension;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.extension.ContextExtensionKt", m19201f = "ContextExtension.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_FAROESE_VALUE}, m19203m = "awaitWindowFocus", m19204v = 2)
/* loaded from: classes3.dex */
public final class ContextExtensionKt$awaitWindowFocus$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14150d;

    /* renamed from: e */
    public int f14151e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14150d = obj;
        this.f14151e |= Integer.MIN_VALUE;
        return ContextExtensionKt.awaitWindowFocus(null, 0L, this);
    }
}

// ===== FILE: com/wispr/p010ui/extension/ContextExtensionKt$awaitWindowFocus$2.java =====
package com.wispr.p010ui.extension;

import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import p000.av0;
import p000.ms2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.extension.ContextExtensionKt$awaitWindowFocus$2", m19201f = "ContextExtension.kt", m19202l = {402}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ContextExtensionKt$awaitWindowFocus$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14152d;

    /* renamed from: e */
    public final /* synthetic */ ViewTreeObserver f14153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextExtensionKt$awaitWindowFocus$2(ViewTreeObserver viewTreeObserver, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14153e = viewTreeObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ContextExtensionKt$awaitWindowFocus$2(this.f14153e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContextExtensionKt$awaitWindowFocus$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.ViewTreeObserver$OnWindowFocusChangeListener, com.wispr.ui.extension.ContextExtensionKt$awaitWindowFocus$2$1$listener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14152d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14152d = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(this));
            cancellableContinuationImpl.m15266s();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final ViewTreeObserver viewTreeObserver = this.f14153e;
            ?? r2 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.wispr.ui.extension.ContextExtensionKt$awaitWindowFocus$2$1$listener$1
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public void onWindowFocusChanged(boolean hasFocus) {
                    if (hasFocus) {
                        if (atomicBoolean.compareAndSet(false, true) && viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnWindowFocusChangeListener(this);
                        }
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                            u55 u55Var = Result.f27295e;
                            cancellableContinuation.resumeWith(Unit.f27308a);
                        }
                    }
                }
            };
            viewTreeObserver.addOnWindowFocusChangeListener(r2);
            av0 av0Var = new av0();
            av0Var.f7179d = atomicBoolean;
            av0Var.f7180e = viewTreeObserver;
            av0Var.f7181i = r2;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.m15268u(av0Var);
            if (cancellableContinuationImpl.m15265r() == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/extension/ContextExtensionKt.java =====
package com.wispr.p010ui.extension;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.PowerManager;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import com.wispr.data.flowbar.AccessibilityBindingState;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.p010ui.payment.plan.PlanLinks;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutKt;
import p000.C0629b0;
import p000.ae1;
import p000.be1;
import p000.db0;
import p000.ec4;
import p000.en0;
import p000.gp0;
import p000.ls2;
import p000.nv0;
import p000.ra0;
import p000.t05;
import p000.tj1;
import p000.yo0;
import p000.yu0;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0081@¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u001b\u0010\u001a\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\u0011*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001b\u001a\u0011\u0010!\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b!\u0010\u0013\u001a)\u0010$\u001a\u00020\u0011*\u00020\u00002\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010&\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b&\u0010\u0013\u001a\u0011\u0010'\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b'\u0010\u0013\u001a\u0013\u0010(\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010+\u001a\u00020\u0011*\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b+\u0010,\"\u0014\u0010-\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, m14736d2 = {"Landroid/content/Context;", "Landroid/app/Activity;", "findActivity", "(Landroid/content/Context;)Landroid/app/Activity;", "Len0;", "", "timeoutMs", "", "awaitWindowFocus", "(Len0;JLnv0;)Ljava/lang/Object;", "", "url", "Lkotlin/Function1;", "Landroid/content/ActivityNotFoundException;", "onActivityNotFound", "openInBrowser", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "isAccessibilityServiceEnabled", "(Landroid/content/Context;)Z", "Lcom/wispr/data/flowbar/AccessibilityBindingState;", "readAccessibilityBindingState", "(Landroid/content/Context;)Lcom/wispr/data/flowbar/AccessibilityBindingState;", "isForegroundUser", "Landroid/content/ComponentName;", "serviceComponent", "isServiceEnabledViaAccessibilityManager", "(Landroid/content/Context;Landroid/content/ComponentName;)Z", "Landroid/view/accessibility/AccessibilityManager;", "component", "containsService", "(Landroid/view/accessibility/AccessibilityManager;Landroid/content/ComponentName;)Z", "isServiceEnabledViaSettingsSecure", "isAccessibilityShortcutEnabled", "source", "action", "startFlowServiceIfPermitted", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "hasMicPermission", "isBatteryOptimizationExempt", "LockPortraitOrientationUntilDisposed", "(Landroid/content/Context;Lyo0;I)V", "storeProductId", "openPlaySubscriptionManagement", "(Landroid/content/Context;Ljava/lang/String;)Z", "ACCESSIBILITY_SERVICE_CLASS", "Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ContextExtensionKt {
    private static final String ACCESSIBILITY_SERVICE_CLASS = "com.wispr.flowapp.service.FlowAccessibilityService";

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LockPortraitOrientationUntilDisposed(Context context, yo0 yo0Var, int i) {
        int i2;
        t05 m11860u;
        yu0 yu0Var;
        Object obj;
        context.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1384748733);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(context) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        int i4 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    yu0Var = new yu0(i3);
                    yu0Var.f43751e = context;
                    yu0Var.f43752i = i;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = yu0Var;
                }
                return;
            }
            Unit unit = Unit.f27308a;
            boolean m11836h = gp0Var.m11836h(activity);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C0629b0 c0629b0 = new C0629b0(15);
            c0629b0.f7349e = activity;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c0629b0);
            obj = c0629b0;
            tj1.m19488b(unit, (Function1) obj, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            yu0Var = new yu0(i4);
            yu0Var.f43751e = context;
            yu0Var.f43752i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = yu0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockPortraitOrientationUntilDisposed$lambda$0(Context context, int i, yo0 yo0Var, int i2) {
        LockPortraitOrientationUntilDisposed(context, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 LockPortraitOrientationUntilDisposed$lambda$1$0(final Activity activity, be1 be1Var) {
        be1Var.getClass();
        final int requestedOrientation = activity.getRequestedOrientation();
        activity.setRequestedOrientation(1);
        return new ae1() { // from class: com.wispr.ui.extension.ContextExtensionKt$LockPortraitOrientationUntilDisposed$lambda$1$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                activity.setRequestedOrientation(requestedOrientation);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LockPortraitOrientationUntilDisposed$lambda$2(Context context, int i, yo0 yo0Var, int i2) {
        LockPortraitOrientationUntilDisposed(context, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitWindowFocus(en0 en0Var, long j, nv0<? super Unit> nv0Var) {
        ContextExtensionKt$awaitWindowFocus$1 contextExtensionKt$awaitWindowFocus$1;
        int i;
        if (nv0Var instanceof ContextExtensionKt$awaitWindowFocus$1) {
            contextExtensionKt$awaitWindowFocus$1 = (ContextExtensionKt$awaitWindowFocus$1) nv0Var;
            int i2 = contextExtensionKt$awaitWindowFocus$1.f14151e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                contextExtensionKt$awaitWindowFocus$1.f14151e = i2 - Integer.MIN_VALUE;
                Object obj = contextExtensionKt$awaitWindowFocus$1.f14150d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = contextExtensionKt$awaitWindowFocus$1.f14151e;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (en0Var.hasWindowFocus()) {
                        return Unit.f27308a;
                    }
                    ViewTreeObserver viewTreeObserver = en0Var.getWindow().getDecorView().getViewTreeObserver();
                    if (!viewTreeObserver.isAlive()) {
                        return Unit.f27308a;
                    }
                    ContextExtensionKt$awaitWindowFocus$2 contextExtensionKt$awaitWindowFocus$2 = new ContextExtensionKt$awaitWindowFocus$2(viewTreeObserver, null);
                    contextExtensionKt$awaitWindowFocus$1.f14151e = 1;
                    if (TimeoutKt.m15383c(j, contextExtensionKt$awaitWindowFocus$2, contextExtensionKt$awaitWindowFocus$1) == coroutineSingletons) {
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
        contextExtensionKt$awaitWindowFocus$1 = new ContextExtensionKt$awaitWindowFocus$1(nv0Var);
        Object obj2 = contextExtensionKt$awaitWindowFocus$1.f14150d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = contextExtensionKt$awaitWindowFocus$1.f14151e;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    public static /* synthetic */ Object awaitWindowFocus$default(en0 en0Var, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        return awaitWindowFocus(en0Var, j, nv0Var);
    }

    public static final boolean containsService(AccessibilityManager accessibilityManager, ComponentName componentName) {
        ServiceInfo serviceInfo;
        accessibilityManager.getClass();
        componentName.getClass();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        enabledAccessibilityServiceList.getClass();
        if (enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty()) {
            return false;
        }
        Iterator<T> it = enabledAccessibilityServiceList.iterator();
        while (it.hasNext()) {
            ResolveInfo resolveInfo = ((AccessibilityServiceInfo) it.next()).getResolveInfo();
            if ((resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null) ? false : new ComponentName(serviceInfo.packageName, serviceInfo.name).equals(componentName)) {
                return true;
            }
        }
        return false;
    }

    public static final Activity findActivity(Context context) {
        context.getClass();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static final boolean hasMicPermission(Context context) {
        context.getClass();
        return ls2.m16226i(context, "android.permission.RECORD_AUDIO") == 0;
    }

    public static final boolean isAccessibilityServiceEnabled(Context context) {
        context.getClass();
        ComponentName componentName = new ComponentName(context.getPackageName(), "com.wispr.flowapp.service.FlowAccessibilityService");
        if (isServiceEnabledViaAccessibilityManager(context, componentName)) {
            return true;
        }
        return isServiceEnabledViaSettingsSecure(context, componentName);
    }

    public static final boolean isAccessibilityShortcutEnabled(Context context) {
        context.getClass();
        ComponentName componentName = new ComponentName(context.getPackageName(), "com.wispr.flowapp.service.FlowAccessibilityService");
        Iterator it = C3246b.m14801j("accessibility_shortcut_target_service", "accessibility_button_targets").iterator();
        while (it.hasNext()) {
            String string = Settings.Secure.getString(context.getContentResolver(), (String) it.next());
            if (string != null && string.length() != 0) {
                TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
                simpleStringSplitter.setString(string);
                while (simpleStringSplitter.hasNext()) {
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(simpleStringSplitter.next());
                    if (unflattenFromString != null && unflattenFromString.equals(componentName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isBatteryOptimizationExempt(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return false;
        }
        return powerManager.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public static final boolean isForegroundUser(Context context) {
        context.getClass();
        try {
            Object systemService = context.getSystemService("user");
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            if (userManager != null) {
                return userManager.isUserForeground();
            }
        } catch (Exception unused) {
        }
        return true;
    }

    private static final boolean isServiceEnabledViaAccessibilityManager(Context context, ComponentName componentName) {
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return false;
        }
        return containsService(accessibilityManager, componentName);
    }

    private static final boolean isServiceEnabledViaSettingsSecure(Context context, ComponentName componentName) {
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (string != null && string.length() != 0) {
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(simpleStringSplitter.next());
                if (unflattenFromString != null && unflattenFromString.equals(componentName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void openInBrowser(Context context, String str, Function1<? super ActivityNotFoundException, Unit> function1) {
        context.getClass();
        str.getClass();
        function1.getClass();
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, "No web browser found. Try another way.", 1).show();
            function1.invoke(e);
        }
    }

    public static final boolean openPlaySubscriptionManagement(Context context, String str) {
        context.getClass();
        PlanLinks planLinks = PlanLinks.INSTANCE;
        String packageName = context.getPackageName();
        packageName.getClass();
        Uri parse = Uri.parse(planLinks.playSubscriptionManagement(packageName, str));
        try {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", parse).setPackage(PlayStoreInAppReviewKt.PLAY_STORE_PACKAGE));
                return true;
            } catch (Exception e) {
                FlowLoggerKt.logw(KotlinExtensionKt.tag(context), "Failed to open Play subscription management", (Throwable) e);
                return false;
            }
        } catch (ActivityNotFoundException unused) {
            context.startActivity(new Intent("android.intent.action.VIEW", parse));
            return true;
        } catch (Exception e2) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(context), "Failed to open Play subscription management", (Throwable) e2);
            return false;
        }
    }

    public static final AccessibilityBindingState readAccessibilityBindingState(Context context) {
        Boolean bool;
        context.getClass();
        ComponentName componentName = new ComponentName(context.getPackageName(), "com.wispr.flowapp.service.FlowAccessibilityService");
        Boolean bool2 = null;
        try {
            bool = Boolean.valueOf(isServiceEnabledViaSettingsSecure(context, componentName));
        } catch (Exception e) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(context), db0.m9159i("readAccessibilityBindingState: settings read failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            bool = null;
        }
        try {
            bool2 = Boolean.valueOf(isServiceEnabledViaAccessibilityManager(context, componentName));
        } catch (Exception e2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(context), db0.m9159i("readAccessibilityBindingState: manager read failed: ", e2.getMessage()), (Throwable) null, 4, (Object) null);
        }
        return new AccessibilityBindingState(bool, bool2);
    }

    public static final boolean startFlowServiceIfPermitted(Context context, String str, String str2) {
        context.getClass();
        if (!Settings.canDrawOverlays(context)) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(context), "startFlowServiceIfPermitted: overlay permission missing, skipping start", (Throwable) null, 4, (Object) null);
            return false;
        }
        if (!BubbleEligibilityGate.INSTANCE.getAllowed()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(context), "startFlowServiceIfPermitted: onboarding not complete, skipping start", (Throwable) null, 4, (Object) null);
            return false;
        }
        ServiceStateHolder.INSTANCE.onAuthenticatedReset();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), ServiceStateHolder.SERVICE_CLASS_NAME));
        if (str2 == null) {
            str2 = ServiceStateHolder.ACTION_SHOW;
        }
        intent.setAction(str2);
        if (str != null) {
            intent.putExtra(ServiceStateHolder.EXTRA_SOURCE, str);
        }
        try {
            context.startService(intent);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(context), "startFlowServiceIfPermitted: startService issued (source=" + str + ")");
            return true;
        } catch (IllegalStateException e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(context), "startFlowServiceIfPermitted: background-start restricted: " + e.getMessage(), (Throwable) e);
            return false;
        } catch (SecurityException e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(context), "startFlowServiceIfPermitted: security exception: " + e2.getMessage(), (Throwable) e2);
            return false;
        }
    }

    public static /* synthetic */ boolean startFlowServiceIfPermitted$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return startFlowServiceIfPermitted(context, str, str2);
    }
}

// ===== FILE: com/wispr/p010ui/extension/CountScale.java =====
package com.wispr.p010ui.extension;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/extension/CountScale;", "", "<init>", "(Ljava/lang/String;I)V", "Units", "Thousands", "Millions", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class CountScale {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ CountScale[] $VALUES;
    public static final CountScale Units = new CountScale("Units", 0);
    public static final CountScale Thousands = new CountScale("Thousands", 1);
    public static final CountScale Millions = new CountScale("Millions", 2);

    private static final /* synthetic */ CountScale[] $values() {
        return new CountScale[]{Units, Thousands, Millions};
    }

    static {
        CountScale[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private CountScale(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static CountScale valueOf(String str) {
        return (CountScale) Enum.valueOf(CountScale.class, str);
    }

    public static CountScale[] values() {
        return (CountScale[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/extension/CountedGuard.java =====
package com.wispr.p010ui.extension;

import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0011Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/ui/extension/CountedGuard;", "T", "", "enable", "Lkotlin/Function1;", "", "disable", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "holds", "Ljava/util/WeakHashMap;", "", "acquire", "target", "(Ljava/lang/Object;)V", "release", "ui", "Landroidx/annotation/MainThread;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class CountedGuard<T> {
    public static final int $stable = 8;
    private final Function1<T, Unit> disable;
    private final Function1<T, Unit> enable;
    private final WeakHashMap<T, Integer> holds;

    /* JADX WARN: Multi-variable type inference failed */
    public CountedGuard(Function1<? super T, Unit> function1, Function1<? super T, Unit> function12) {
        function1.getClass();
        function12.getClass();
        this.enable = function1;
        this.disable = function12;
        this.holds = new WeakHashMap<>();
    }

    public final void acquire(T target) {
        target.getClass();
        Integer num = this.holds.get(target);
        int intValue = num != null ? num.intValue() : 0;
        if (intValue == 0) {
            this.enable.invoke(target);
        }
        this.holds.put(target, Integer.valueOf(intValue + 1));
    }

    public final void release(T target) {
        target.getClass();
        Integer num = this.holds.get(target);
        if (num != null) {
            int intValue = num.intValue();
            WeakHashMap<T, Integer> weakHashMap = this.holds;
            if (intValue > 1) {
                weakHashMap.put(target, Integer.valueOf(intValue - 1));
            } else {
                weakHashMap.remove(target);
                this.disable.invoke(target);
            }
        }
    }
}

// ===== FILE: com/wispr/p010ui/extension/DateFormatExtensionKt.java =====
package com.wispr.p010ui.extension;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import p000.gp0;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"", "epochMillis", "Ljava/util/Locale;", DeviceDimensionProvider.KEY_LOCALE, "", "formatMediumDate", "(JLjava/util/Locale;)Ljava/lang/String;", "rememberMediumDate", "(JLyo0;I)Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DateFormatExtensionKt {
    public static final String formatMediumDate(long j, Locale locale) {
        locale.getClass();
        String format = DateFormat.getDateInstance(2, locale).format(new Date(j));
        format.getClass();
        return format;
    }

    public static /* synthetic */ String formatMediumDate$default(long j, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
            locale.getClass();
        }
        return formatMediumDate(j, locale);
    }

    public static final String rememberMediumDate(long j, yo0 yo0Var, int i) {
        Locale locale = Locale.getDefault();
        boolean z = (((i & 14) ^ 6) > 4 && ((gp0) yo0Var).m11830e(j)) || (i & 6) == 4;
        gp0 gp0Var = (gp0) yo0Var;
        boolean m11832f = z | gp0Var.m11832f(locale);
        Object m11815Q = gp0Var.m11815Q();
        if (m11832f || m11815Q == xo0.f42596a) {
            locale.getClass();
            m11815Q = formatMediumDate(j, locale);
            gp0Var.m11851o0(m11815Q);
        }
        return (String) m11815Q;
    }
}

// ===== FILE: com/wispr/p010ui/extension/NumberFormatExtensionKt.java =====
package com.wispr.p010ui.extension;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a(\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14736d2 = {"THOUSAND", "", "MILLION", "PROMOTE_AT", "", "toCompactCount", "Lcom/wispr/ui/extension/CompactCount;", DeviceDimensionProvider.KEY_LOCALE, "Ljava/util/Locale;", "scaled", "value", "scale", "Lcom/wispr/ui/extension/CountScale;", "next", "format", "Ljava/text/NumberFormat;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class NumberFormatExtensionKt {
    private static final int MILLION = 1000000;
    private static final double PROMOTE_AT = 999.95d;
    private static final int THOUSAND = 1000;

    private static final CompactCount scaled(double d, CountScale countScale, CountScale countScale2, NumberFormat numberFormat) {
        if (d >= PROMOTE_AT) {
            String format = numberFormat.format(1L);
            format.getClass();
            return new CompactCount(format, countScale2);
        }
        String format2 = numberFormat.format(d);
        format2.getClass();
        return new CompactCount(format2, countScale);
    }

    public static final CompactCount toCompactCount(int i, Locale locale) {
        locale.getClass();
        NumberFormat numberInstance = NumberFormat.getNumberInstance(locale);
        numberInstance.setMaximumFractionDigits(1);
        if (i < 1000) {
            String format = numberInstance.format(Integer.valueOf(i));
            format.getClass();
            return new CompactCount(format, CountScale.Units);
        }
        if (i < MILLION) {
            return scaled(i / 1000.0d, CountScale.Thousands, CountScale.Millions, numberInstance);
        }
        String format2 = numberInstance.format(i / 1000000.0d);
        format2.getClass();
        return new CompactCount(format2, CountScale.Millions);
    }

    public static /* synthetic */ CompactCount toCompactCount$default(int i, Locale locale, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            locale = Locale.getDefault();
            locale.getClass();
        }
        return toCompactCount(i, locale);
    }
}

// ===== FILE: com/wispr/p010ui/extension/ObscuredTouchNotifier.java =====
package com.wispr.p010ui.extension;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(m14735d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J*\u0010\u000e\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0019\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\r0\rH\u0096\u0001J\u0019\u0010\u001b\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001J\u0019\u0010\u001d\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001J\u0019\u0010\u001e\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\u001f0\u001fH\u0096\u0001J\u0019\u0010 \u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\r0\rH\u0096\u0001J\u0019\u0010!\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\"0\"H\u0096\u0001J\u0019\u0010#\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\"0\"H\u0096\u0001J\t\u0010$\u001a\u00020\u0005H\u0096\u0001J\t\u0010%\u001a\u00020\u0005H\u0096\u0001J$\u0010&\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00152\u0011\b\u0001\u0010'\u001a\u00070\u0013¢\u0006\u0002\b(:\u0002\b)H\u0096\u0001J\u001c\u0010*\u001a\t\u0018\u00010+¢\u0006\u0002\b(2\u0006\u0010\u0019\u001a\u00020\u0015H\u0097\u0001b\u0002\b,J\t\u0010-\u001a\u00020\u0005H\u0096\u0001J$\u0010.\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00152\u0011\b\u0001\u0010'\u001a\u00070/¢\u0006\u0002\b(:\u0002\b)H\u0096\u0001J$\u00100\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00152\u0011\b\u0001\u0010'\u001a\u00070\u0013¢\u0006\u0002\b(:\u0002\b)H\u0096\u0001J$\u00101\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00152\u0011\b\u0001\u0010'\u001a\u00070\u0013¢\u0006\u0002\b(:\u0002\b)H\u0096\u0001J9\u00102\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00152\u0013\b\u0001\u0010'\u001a\t\u0018\u00010+¢\u0006\u0002\b(:\u0002\b,2\u0011\b\u0001\u00103\u001a\u00070\u0013¢\u0006\u0002\b(:\u0002\b)H\u0096\u0001J\t\u00104\u001a\u00020\u000bH\u0096\u0001J\u0019\u00104\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010505H\u0096\u0001J\u0019\u00106\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010707H\u0096\u0001J\u0011\u00108\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000bH\u0096\u0001J$\u00109\u001a\t\u0018\u00010\"¢\u0006\u0002\b(2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010:0:H\u0097\u0001b\u0002\b,J,\u00109\u001a\t\u0018\u00010\"¢\u0006\u0002\b(2\u000e\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010:0:2\u0006\u0010'\u001a\u00020\u0015H\u0097\u0001b\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b<\u0012\b\b=\u0012\u0004\b\u0003\u0010\u0000¨\u0006;"}, m14736d2 = {"Lcom/wispr/ui/extension/ObscuredTouchNotifier;", "Landroid/view/Window$Callback;", "base", "onBlocked", "Lkotlin/Function0;", "", "<init>", "(Landroid/view/Window$Callback;Lkotlin/jvm/functions/Function0;)V", "getBase", "()Landroid/view/Window$Callback;", "dispatchTouchEvent", "", "event", "Landroid/view/MotionEvent;", "onProvideKeyboardShortcuts", "data", "", "Landroid/view/KeyboardShortcutGroup;", "menu", "Landroid/view/Menu;", "deviceId", "", "onPointerCaptureChanged", "hasCapture", "dispatchGenericMotionEvent", "p0", "kotlin.jvm.PlatformType", "dispatchKeyEvent", "Landroid/view/KeyEvent;", "dispatchKeyShortcutEvent", "dispatchPopulateAccessibilityEvent", "Landroid/view/accessibility/AccessibilityEvent;", "dispatchTrackballEvent", "onActionModeFinished", "Landroid/view/ActionMode;", "onActionModeStarted", "onAttachedToWindow", "onContentChanged", "onCreatePanelMenu", "p1", "Lkotlin/jvm/internal/EnhancedNullability;", "Landroid/annotation/NonNull;", "onCreatePanelView", "Landroid/view/View;", "Landroid/annotation/Nullable;", "onDetachedFromWindow", "onMenuItemSelected", "Landroid/view/MenuItem;", "onMenuOpened", "onPanelClosed", "onPreparePanel", "p2", "onSearchRequested", "Landroid/view/SearchEvent;", "onWindowAttributesChanged", "Landroid/view/WindowManager$LayoutParams;", "onWindowFocusChanged", "onWindowStartingActionMode", "Landroid/view/ActionMode$Callback;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ObscuredTouchNotifier implements Window.Callback {
    public static final int $stable = 8;
    private final Window.Callback base;
    private final Function0<Unit> onBlocked;

    public ObscuredTouchNotifier(Window.Callback callback, Function0<Unit> function0) {
        callback.getClass();
        function0.getClass();
        this.base = callback;
        this.onBlocked = function0;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent p0) {
        return this.base.dispatchGenericMotionEvent(p0);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent p0) {
        return this.base.dispatchKeyEvent(p0);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        return this.base.dispatchKeyShortcutEvent(p0);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent p0) {
        return this.base.dispatchPopulateAccessibilityEvent(p0);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        event.getClass();
        if ((event.getFlags() & 1) != 0 && event.getActionMasked() == 0) {
            this.onBlocked.invoke();
        }
        return this.base.dispatchTouchEvent(event);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent p0) {
        return this.base.dispatchTrackballEvent(p0);
    }

    public final Window.Callback getBase() {
        return this.base;
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode p0) {
        this.base.onActionModeFinished(p0);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode p0) {
        this.base.onActionModeStarted(p0);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.base.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.base.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int p0, Menu p1) {
        p1.getClass();
        return this.base.onCreatePanelMenu(p0, p1);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int p0) {
        return this.base.onCreatePanelView(p0);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.base.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int p0, MenuItem p1) {
        p1.getClass();
        return this.base.onMenuItemSelected(p0, p1);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int p0, Menu p1) {
        p1.getClass();
        return this.base.onMenuOpened(p0, p1);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int p0, Menu p1) {
        p1.getClass();
        this.base.onPanelClosed(p0, p1);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean hasCapture) {
        this.base.onPointerCaptureChanged(hasCapture);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int p0, View p1, Menu p2) {
        p2.getClass();
        return this.base.onPreparePanel(p0, p1, p2);
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> data, Menu menu, int deviceId) {
        this.base.onProvideKeyboardShortcuts(data, menu, deviceId);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.base.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams p0) {
        this.base.onWindowAttributesChanged(p0);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean p0) {
        this.base.onWindowFocusChanged(p0);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback p0) {
        return this.base.onWindowStartingActionMode(p0);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent p0) {
        return this.base.onSearchRequested(p0);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback p0, int p1) {
        return this.base.onWindowStartingActionMode(p0, p1);
    }
}

// ===== FILE: com/wispr/p010ui/extension/PermissionPollingKt$awaitGrantAndBringToForeground$1.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.extension.PermissionPollingKt", m19201f = "PermissionPolling.kt", m19202l = {50}, m19203m = "awaitGrantAndBringToForeground-jKevqZI", m19204v = 2)
/* loaded from: classes3.dex */
public final class PermissionPollingKt$awaitGrantAndBringToForeground$1 extends ContinuationImpl {

    /* renamed from: d */
    public Context f14154d;

    /* renamed from: e */
    public /* synthetic */ Object f14155e;

    /* renamed from: i */
    public int f14156i;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14155e = obj;
        this.f14156i |= Integer.MIN_VALUE;
        return PermissionPollingKt.m22833awaitGrantAndBringToForegroundjKevqZI(null, 0L, 0L, null, this);
    }
}

// ===== FILE: com/wispr/p010ui/extension/PermissionPollingKt$awaitGrantAndBringToForeground$granted$1.java =====
package com.wispr.p010ui.extension;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.extension.PermissionPollingKt$awaitGrantAndBringToForeground$granted$1", m19201f = "PermissionPolling.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ESTONIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PermissionPollingKt$awaitGrantAndBringToForeground$granted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public int f14157d;

    /* renamed from: e */
    public final /* synthetic */ Function0 f14158e;

    /* renamed from: i */
    public final /* synthetic */ long f14159i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionPollingKt$awaitGrantAndBringToForeground$granted$1(Function0 function0, long j, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14158e = function0;
        this.f14159i = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PermissionPollingKt$awaitGrantAndBringToForeground$granted$1(this.f14158e, this.f14159i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PermissionPollingKt$awaitGrantAndBringToForeground$granted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14157d;
        if (i != 0 && i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        while (!((Boolean) this.f14158e.invoke()).booleanValue()) {
            this.f14157d = 1;
            if (DelayKt.m15301c(this.f14159i, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Boolean.TRUE;
    }
}

// ===== FILE: com/wispr/p010ui/extension/PermissionPollingKt$pollAndBringBackOnGrant$1.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.extension.PermissionPollingKt$pollAndBringBackOnGrant$1", m19201f = "PermissionPolling.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TIBETAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PermissionPollingKt$pollAndBringBackOnGrant$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14160d;

    /* renamed from: e */
    public final /* synthetic */ Context f14161e;

    /* renamed from: i */
    public final /* synthetic */ long f14162i;

    /* renamed from: v */
    public final /* synthetic */ long f14163v;

    /* renamed from: w */
    public final /* synthetic */ Function0 f14164w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionPollingKt$pollAndBringBackOnGrant$1(Context context, long j, long j2, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14161e = context;
        this.f14162i = j;
        this.f14163v = j2;
        this.f14164w = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PermissionPollingKt$pollAndBringBackOnGrant$1(this.f14161e, this.f14162i, this.f14163v, this.f14164w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PermissionPollingKt$pollAndBringBackOnGrant$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14160d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14160d = 1;
            if (PermissionPollingKt.m22833awaitGrantAndBringToForegroundjKevqZI(this.f14161e, this.f14162i, this.f14163v, this.f14164w, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/extension/PermissionPollingKt.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import android.content.Intent;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import p000.db0;
import p000.dd0;
import p000.nv0;
import p000.ra0;
import p000.wh1;
import p000.xh1;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a<\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m14736d2 = {"Landroid/content/Context;", "context", "Lxh1;", "pollInterval", "timeout", "Lkotlin/Function0;", "", "isGranted", "", "awaitGrantAndBringToForeground-jKevqZI", "(Landroid/content/Context;JJLkotlin/jvm/functions/Function0;Lnv0;)Ljava/lang/Object;", "awaitGrantAndBringToForeground", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "pollAndBringBackOnGrant-ck1zr5g", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;JJLkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/Job;", "pollAndBringBackOnGrant", "", "TAG", "Ljava/lang/String;", "DEFAULT_POLL_INTERVAL", "J", "DEFAULT_POLL_TIMEOUT", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PermissionPollingKt {
    private static final long DEFAULT_POLL_INTERVAL;
    private static final long DEFAULT_POLL_TIMEOUT;
    private static final String TAG = "PermissionPolling";

    static {
        wh1 wh1Var = xh1.f42353e;
        DEFAULT_POLL_INTERVAL = dd0.m9318k0(1, DurationUnit.f28529v);
        DEFAULT_POLL_TIMEOUT = dd0.m9318k0(5, DurationUnit.f28530w);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: awaitGrantAndBringToForeground-jKevqZI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m22833awaitGrantAndBringToForegroundjKevqZI(Context context, long j, long j2, Function0<Boolean> function0, nv0<? super Unit> nv0Var) {
        PermissionPollingKt$awaitGrantAndBringToForeground$1 permissionPollingKt$awaitGrantAndBringToForeground$1;
        int i;
        Boolean bool;
        if (nv0Var instanceof PermissionPollingKt$awaitGrantAndBringToForeground$1) {
            permissionPollingKt$awaitGrantAndBringToForeground$1 = (PermissionPollingKt$awaitGrantAndBringToForeground$1) nv0Var;
            int i2 = permissionPollingKt$awaitGrantAndBringToForeground$1.f14156i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                permissionPollingKt$awaitGrantAndBringToForeground$1.f14156i = i2 - Integer.MIN_VALUE;
                Object obj = permissionPollingKt$awaitGrantAndBringToForeground$1.f14155e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = permissionPollingKt$awaitGrantAndBringToForeground$1.f14156i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    PermissionPollingKt$awaitGrantAndBringToForeground$granted$1 permissionPollingKt$awaitGrantAndBringToForeground$granted$1 = new PermissionPollingKt$awaitGrantAndBringToForeground$granted$1(function0, j, null);
                    permissionPollingKt$awaitGrantAndBringToForeground$1.f14154d = context;
                    permissionPollingKt$awaitGrantAndBringToForeground$1.f14156i = 1;
                    obj = TimeoutKt.m15383c(DelayKt.m15303e(j2), permissionPollingKt$awaitGrantAndBringToForeground$granted$1, permissionPollingKt$awaitGrantAndBringToForeground$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    context = permissionPollingKt$awaitGrantAndBringToForeground$1.f14154d;
                    AbstractC3244b.m14748b(obj);
                }
                bool = (Boolean) obj;
                if (bool == null ? bool.booleanValue() : false) {
                    return Unit.f27308a;
                }
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268566528);
                    context.startActivity(launchIntentForPackage);
                } else {
                    FlowLoggerKt.logw$default(TAG, db0.m9159i("getLaunchIntentForPackage returned null for ", context.getPackageName()), (Throwable) null, 4, (Object) null);
                }
                return Unit.f27308a;
            }
        }
        permissionPollingKt$awaitGrantAndBringToForeground$1 = new PermissionPollingKt$awaitGrantAndBringToForeground$1(nv0Var);
        Object obj2 = permissionPollingKt$awaitGrantAndBringToForeground$1.f14155e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = permissionPollingKt$awaitGrantAndBringToForeground$1.f14156i;
        if (i != 0) {
        }
        bool = (Boolean) obj2;
        if (bool == null ? bool.booleanValue() : false) {
        }
    }

    /* renamed from: awaitGrantAndBringToForeground-jKevqZI$default, reason: not valid java name */
    public static /* synthetic */ Object m22834awaitGrantAndBringToForegroundjKevqZI$default(Context context, long j, long j2, Function0 function0, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = DEFAULT_POLL_INTERVAL;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = DEFAULT_POLL_TIMEOUT;
        }
        return m22833awaitGrantAndBringToForegroundjKevqZI(context, j3, j2, function0, nv0Var);
    }

    /* renamed from: pollAndBringBackOnGrant-ck1zr5g, reason: not valid java name */
    public static final Job m22835pollAndBringBackOnGrantck1zr5g(Context context, CoroutineScope coroutineScope, long j, long j2, Function0<Boolean> function0) {
        context.getClass();
        coroutineScope.getClass();
        function0.getClass();
        return BuildersKt.m15240d(coroutineScope, null, null, new PermissionPollingKt$pollAndBringBackOnGrant$1(context, j, j2, function0, null), 3);
    }

    /* renamed from: pollAndBringBackOnGrant-ck1zr5g$default, reason: not valid java name */
    public static /* synthetic */ Job m22836pollAndBringBackOnGrantck1zr5g$default(Context context, CoroutineScope coroutineScope, long j, long j2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            j = DEFAULT_POLL_INTERVAL;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = DEFAULT_POLL_TIMEOUT;
        }
        return m22835pollAndBringBackOnGrantck1zr5g(context, coroutineScope, j3, j2, function0);
    }
}

// ===== FILE: com/wispr/p010ui/extension/PlayStoreInAppReviewKt.java =====
package com.wispr.p010ui.extension;

import android.content.pm.PackageManager;
import android.os.Build;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.db0;
import p000.ec3;
import p000.en0;
import p000.km4;
import p000.lm4;
import p000.u52;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000e\u001a\u00020\f*\u00020\u00032\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0012\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m14736d2 = {"", "isProbablyEmulator", "()Z", "Len0;", "", "installerPackageName", "(Len0;)Ljava/lang/String;", "installer", "isEmulator", "suppressionToken", "(Ljava/lang/String;Z)Ljava/lang/String;", "Lkotlin/Function3;", "", "onOutcome", "launchPlayStoreInAppReview", "(Len0;Lu52;)V", "TAG", "Ljava/lang/String;", "PLAY_STORE_PACKAGE", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlayStoreInAppReviewKt {
    public static final String PLAY_STORE_PACKAGE = "com.android.vending";
    private static final String TAG = "PlayStoreInAppReview";

    private static final String installerPackageName(en0 en0Var) {
        try {
            return en0Var.getPackageManager().getInstallSourceInfo(en0Var.getPackageName()).getInstallingPackageName();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (kotlin.text.C3328d.m15213t(r1, "generic", false) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean isProbablyEmulator() {
        String str = Build.FINGERPRINT;
        String str2 = Build.MODEL;
        str.getClass();
        if (!C3328d.m15213t(str, "generic", false) && !C3328d.m15213t(str, "unknown", false)) {
            str2.getClass();
            if (!StringsKt.m15161F(str2, "google_sdk", true) && !StringsKt.m15161F(str2, "Emulator", true) && !StringsKt.m15161F(str2, "Android SDK built for", true)) {
                String str3 = Build.MANUFACTURER;
                str3.getClass();
                if (!StringsKt.m15161F(str3, "Genymotion", true)) {
                    String str4 = Build.BRAND;
                    str4.getClass();
                    if (C3328d.m15213t(str4, "generic", false)) {
                        String str5 = Build.DEVICE;
                        str5.getClass();
                    }
                    String str6 = Build.PRODUCT;
                    if (!Intrinsics.m14858c(str6, "google_sdk")) {
                        str6.getClass();
                        if (!StringsKt.m15161F(str6, "sdk_gphone", true)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final void launchPlayStoreInAppReview(en0 en0Var, final u52 u52Var) {
        en0Var.getClass();
        u52Var.getClass();
        final Lifecycle lifecycle = en0Var.getLifecycle();
        if (en0Var.isFinishing() || en0Var.isDestroyed() || !lifecycle.getCurrentState().m1656b(Lifecycle.State.f5617v)) {
            Boolean bool = Boolean.FALSE;
            u52Var.invoke(bool, bool, ReviewSuppressionHint.NOT_STARTABLE);
            return;
        }
        ReviewManager create = ReviewManagerFactory.create(en0Var.getApplicationContext());
        create.getClass();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DefaultLifecycleObserver defaultLifecycleObserver = new DefaultLifecycleObserver() { // from class: com.wispr.ui.extension.PlayStoreInAppReviewKt$launchPlayStoreInAppReview$pauseObserver$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onCreate(ec3 ec3Var) {
                super.onCreate(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(ec3 owner) {
                owner.getClass();
                PlayStoreInAppReviewKt.launchPlayStoreInAppReview$report(atomicBoolean2, ref$ObjectRef, u52Var, lifecycle, atomicBoolean.get(), false, ReviewSuppressionHint.DESTROYED);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(ec3 owner) {
                owner.getClass();
                atomicBoolean.set(true);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onResume(ec3 ec3Var) {
                super.onResume(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onStart(ec3 ec3Var) {
                super.onStart(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onStop(ec3 ec3Var) {
                super.onStop(ec3Var);
            }
        };
        ref$ObjectRef.f27388d = defaultLifecycleObserver;
        lifecycle.addObserver(defaultLifecycleObserver);
        Task<ReviewInfo> requestReviewFlow = create.requestReviewFlow();
        lm4 lm4Var = new lm4();
        lm4Var.f30351d = en0Var;
        lm4Var.f30352e = create;
        lm4Var.f30353i = atomicBoolean2;
        lm4Var.f30354v = ref$ObjectRef;
        lm4Var.f30355w = u52Var;
        lm4Var.f30349A = lifecycle;
        lm4Var.f30350B = atomicBoolean;
        VarHandle.storeStoreFence();
        requestReviewFlow.addOnCompleteListener(lm4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPlayStoreInAppReview$lambda$1(en0 en0Var, ReviewManager reviewManager, AtomicBoolean atomicBoolean, Ref$ObjectRef ref$ObjectRef, u52 u52Var, Lifecycle lifecycle, AtomicBoolean atomicBoolean2, Task task) {
        task.getClass();
        if (en0Var.isFinishing() || en0Var.isDestroyed()) {
            launchPlayStoreInAppReview$report(atomicBoolean, ref$ObjectRef, u52Var, lifecycle, false, false, ReviewSuppressionHint.ACTIVITY_GONE);
            return;
        }
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            ReviewException reviewException = exception instanceof ReviewException ? (ReviewException) exception : null;
            FlowLoggerKt.logw$default(TAG, "requestReviewFlow failed, errorCode=" + (reviewException != null ? Integer.valueOf(reviewException.getErrorCode()) : null), (Throwable) null, 4, (Object) null);
            launchPlayStoreInAppReview$report(atomicBoolean, ref$ObjectRef, u52Var, lifecycle, false, false, ReviewSuppressionHint.REQUEST_FAILED);
            return;
        }
        ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
        if (reviewInfo == null) {
            FlowLoggerKt.logw$default(TAG, "requestReviewFlow succeeded but returned null ReviewInfo", (Throwable) null, 4, (Object) null);
            launchPlayStoreInAppReview$report(atomicBoolean, ref$ObjectRef, u52Var, lifecycle, false, false, ReviewSuppressionHint.NULL_REVIEW_INFO);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Task<Void> launchReviewFlow = reviewManager.launchReviewFlow(en0Var, reviewInfo);
            launchReviewFlow.getClass();
            km4 km4Var = new km4();
            km4Var.f27170d = atomicBoolean2;
            km4Var.f27171e = currentTimeMillis;
            km4Var.f27172i = en0Var;
            km4Var.f27173v = atomicBoolean;
            km4Var.f27174w = ref$ObjectRef;
            km4Var.f27168A = u52Var;
            km4Var.f27169B = lifecycle;
            VarHandle.storeStoreFence();
            launchReviewFlow.addOnCompleteListener(km4Var);
        } catch (Throwable th) {
            FlowLoggerKt.loge(TAG, "launchReviewFlow threw before returning a Task", th);
            launchPlayStoreInAppReview$report(atomicBoolean, ref$ObjectRef, u52Var, lifecycle, false, false, ReviewSuppressionHint.LAUNCH_THREW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPlayStoreInAppReview$lambda$1$0(AtomicBoolean atomicBoolean, long j, en0 en0Var, AtomicBoolean atomicBoolean2, Ref$ObjectRef ref$ObjectRef, u52 u52Var, Lifecycle lifecycle, Task task) {
        String str;
        String str2;
        task.getClass();
        boolean z = atomicBoolean.get();
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (!task.isSuccessful() || z) {
            FlowLoggerKt.logd(TAG, "launchReviewFlow completed in " + currentTimeMillis + "ms, shown=" + z + ", success=" + task.isSuccessful());
            str = z ? "shown" : ReviewSuppressionHint.LAUNCH_TASK_FAILED;
        } else {
            String installerPackageName = installerPackageName(en0Var);
            boolean isProbablyEmulator = isProbablyEmulator();
            String m9160j = installerPackageName == null ? " installer package unknown (PackageManager lookup failed)." : installerPackageName.equals(PLAY_STORE_PACKAGE) ? " installer is Play Store, so cause is likely quota or already-reviewed." : db0.m9160j(" installer is '", installerPackageName, "' (NOT 'com.android.vending'); no-op ReviewInfo is guaranteed — Play Core requires a Play Store install.");
            if (isProbablyEmulator) {
                String str3 = Build.MODEL;
                String str4 = Build.FINGERPRINT;
                str4.getClass();
                str2 = db0.m9161k(" device looks like an emulator (Build.MODEL=", str3, ", FINGERPRINT prefix=", StringsKt.m15184c0(str4, '/'), "); Play sheet is impossible on emulator/installDebug — test with a Play-signed APK on the internal test track on a real device.");
            } else {
                str2 = "";
            }
            FlowLoggerKt.logw$default(TAG, "launchReviewFlow reported success in " + currentTimeMillis + "ms but no pause — sheet suppressed (no-op ReviewInfo or quota)." + m9160j + str2, (Throwable) null, 4, (Object) null);
            str = suppressionToken(installerPackageName, isProbablyEmulator);
        }
        launchPlayStoreInAppReview$report(atomicBoolean2, ref$ObjectRef, u52Var, lifecycle, z, task.isSuccessful(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPlayStoreInAppReview$report(AtomicBoolean atomicBoolean, Ref$ObjectRef<DefaultLifecycleObserver> ref$ObjectRef, u52 u52Var, Lifecycle lifecycle, boolean z, boolean z2, String str) {
        if (atomicBoolean.compareAndSet(false, true)) {
            DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) ref$ObjectRef.f27388d;
            if (defaultLifecycleObserver != null) {
                lifecycle.removeObserver(defaultLifecycleObserver);
            }
            u52Var.invoke(Boolean.valueOf(z), Boolean.valueOf(z2), str);
        }
    }

    private static final String suppressionToken(String str, boolean z) {
        return z ? ReviewSuppressionHint.EMULATOR : Intrinsics.m14858c(str, PLAY_STORE_PACKAGE) ? ReviewSuppressionHint.NO_SHEET_PLAY_INSTALL : ReviewSuppressionHint.NO_OP_INSTALLER;
    }
}

// ===== FILE: com/wispr/p010ui/extension/ReviewSuppressionHint.java =====
package com.wispr.p010ui.extension;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/extension/ReviewSuppressionHint;", "", "<init>", "()V", "SHOWN", "", "NO_SHEET_PLAY_INSTALL", "NO_OP_INSTALLER", "EMULATOR", "REQUEST_FAILED", "NULL_REVIEW_INFO", "LAUNCH_THREW", "LAUNCH_TASK_FAILED", "ACTIVITY_GONE", "NOT_STARTABLE", "DESTROYED", "NO_ACTIVITY", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ReviewSuppressionHint {
    public static final int $stable = 0;
    public static final String ACTIVITY_GONE = "activity_gone";
    public static final String DESTROYED = "destroyed";
    public static final String EMULATOR = "emulator";
    public static final ReviewSuppressionHint INSTANCE = new ReviewSuppressionHint();
    public static final String LAUNCH_TASK_FAILED = "launch_task_failed";
    public static final String LAUNCH_THREW = "launch_threw";
    public static final String NOT_STARTABLE = "not_startable";
    public static final String NO_ACTIVITY = "no_activity";
    public static final String NO_OP_INSTALLER = "no_op_installer";
    public static final String NO_SHEET_PLAY_INSTALL = "no_sheet_play_install";
    public static final String NULL_REVIEW_INFO = "null_review_info";
    public static final String REQUEST_FAILED = "request_failed";
    public static final String SHOWN = "shown";

    private ReviewSuppressionHint() {
    }
}

// ===== FILE: com/wispr/p010ui/extension/SafeUriHandler.java =====
package com.wispr.p010ui.extension;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.widget.Toast;
import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import p000.ck6;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/extension/SafeUriHandler;", "Lck6;", "delegate", "Landroid/content/Context;", "context", "<init>", "(Lck6;Landroid/content/Context;)V", "", "uri", "", "openUri", "(Ljava/lang/String;)V", "Lck6;", "Landroid/content/Context;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SafeUriHandler implements ck6 {
    public static final int $stable = 8;
    private final Context context;
    private final ck6 delegate;

    public SafeUriHandler(ck6 ck6Var, Context context) {
        ck6Var.getClass();
        context.getClass();
        this.delegate = ck6Var;
        this.context = context;
    }

    @Override // p000.ck6
    public void openUri(String uri) {
        uri.getClass();
        try {
            this.delegate.openUri(uri);
        } catch (ActivityNotFoundException e) {
            FlowLoggerKt.loge("SafeUriHandler", "Failed to open URI: " + uri, (Throwable) e);
            Toast.makeText(this.context, "No web browser found. Try another way.", 1).show();
        } catch (IllegalArgumentException e2) {
            FlowLoggerKt.loge("SafeUriHandler", "Failed to open URI: " + uri, (Throwable) e2);
            Toast.makeText(this.context, "No web browser found. Try another way.", 1).show();
        }
    }
}

// ===== FILE: com/wispr/p010ui/extension/SafeUriHandlerKt.java =====
package com.wispr.p010ui.extension;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import kotlin.Metadata;
import p000.ck6;
import p000.gp0;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14736d2 = {"Lck6;", "rememberSafeUriHandler", "(Lyo0;I)Lck6;", "", "TAG", "Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SafeUriHandlerKt {
    private static final String TAG = "SafeUriHandler";

    public static final ck6 rememberSafeUriHandler(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        ck6 ck6Var = (ck6) gp0Var.m11840j(AbstractC0421m.f4880r);
        Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
        boolean m11832f = gp0Var.m11832f(ck6Var) | gp0Var.m11832f(context);
        Object m11815Q = gp0Var.m11815Q();
        if (m11832f || m11815Q == xo0.f42596a) {
            m11815Q = new SafeUriHandler(ck6Var, context);
            gp0Var.m11851o0(m11815Q);
        }
        return (SafeUriHandler) m11815Q;
    }
}

// ===== FILE: com/wispr/p010ui/extension/UniqueKeyed.java =====
package com.wispr.p010ui.extension;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/extension/UniqueKeyed;", "T", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/wispr/ui/extension/UniqueKeyed;", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UniqueKeyed<T> {
    public static final int $stable = 0;
    private final String key;
    private final T value;

    public UniqueKeyed(String str, T t) {
        str.getClass();
        this.key = str;
        this.value = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniqueKeyed copy$default(UniqueKeyed uniqueKeyed, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = uniqueKeyed.key;
        }
        if ((i & 2) != 0) {
            obj = uniqueKeyed.value;
        }
        return uniqueKeyed.copy(str, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final T component2() {
        return this.value;
    }

    public final UniqueKeyed<T> copy(String key, T value) {
        key.getClass();
        return new UniqueKeyed<>(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniqueKeyed)) {
            return false;
        }
        UniqueKeyed uniqueKeyed = (UniqueKeyed) other;
        return Intrinsics.m14858c(this.key, uniqueKeyed.key) && Intrinsics.m14858c(this.value, uniqueKeyed.value);
    }

    public final String getKey() {
        return this.key;
    }

    public final T getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode = this.key.hashCode() * 31;
        T t = this.value;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "UniqueKeyed(key=" + this.key + ", value=" + this.value + ")";
    }
}

// ===== FILE: com/wispr/p010ui/extension/UniqueKeysKt$withUniqueKeys$keys$1.java =====
package com.wispr.p010ui.extension;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 944)
/* loaded from: classes3.dex */
public final class UniqueKeysKt$withUniqueKeys$keys$1<T> implements Function1<T, Object> {
    final /* synthetic */ Function1<T, Object> $keySelector;

    /* JADX WARN: Multi-variable type inference failed */
    public UniqueKeysKt$withUniqueKeys$keys$1(Function1<? super T, ? extends Object> function1) {
        this.$keySelector = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(T t) {
        return this.$keySelector.invoke(t);
    }
}

// ===== FILE: com/wispr/p010ui/extension/UniqueKeysKt.java =====
package com.wispr.p010ui.extension;

import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function1;
import p000.ok0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a]\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0016\b\n\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\b\u0004\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, m14736d2 = {"T", "", "Lkotlin/Function1;", "", "", "onDuplicateKey", "keySelector", "Lcom/wispr/ui/extension/UniqueKeyed;", "withUniqueKeys", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UniqueKeysKt {
    public static final <T> List<UniqueKeyed<T>> withUniqueKeys(List<? extends T> list, Function1<Object, Unit> function1, Function1<? super T, ? extends Object> function12) {
        list.getClass();
        function12.getClass();
        List<Object> ensureUniqueKeys = KotlinExtensionKt.ensureUniqueKeys(list, new UniqueKeysKt$withUniqueKeys$keys$1(function12), function1);
        ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
        int i = 0;
        for (T t : list) {
            int i2 = i + 1;
            if (i < 0) {
                C3246b.m14806o();
                throw null;
            }
            arrayList.add(new UniqueKeyed(ensureUniqueKeys.get(i).toString(), t));
            i = i2;
        }
        return arrayList;
    }

    public static /* synthetic */ List withUniqueKeys$default(List list, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        list.getClass();
        function12.getClass();
        List<Object> ensureUniqueKeys = KotlinExtensionKt.ensureUniqueKeys(list, new UniqueKeysKt$withUniqueKeys$keys$1(function12), function1);
        ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                C3246b.m14806o();
                throw null;
            }
            arrayList.add(new UniqueKeyed(ensureUniqueKeys.get(i2).toString(), obj2));
            i2 = i3;
        }
        return arrayList;
    }
}

// ===== FILE: com/wispr/p010ui/extension/WindowGuards.java =====
package com.wispr.p010ui.extension;

import android.os.SystemClock;
import android.view.Window;
import android.widget.Toast;
import com.wispr.p010ui.C1966R;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import p000.ae5;
import p000.qm6;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/extension/WindowGuards;", "", "<init>", "()V", "secure", "Lcom/wispr/ui/extension/CountedGuard;", "Landroid/view/Window;", "getSecure", "()Lcom/wispr/ui/extension/CountedGuard;", "notifiers", "Ljava/util/WeakHashMap;", "Lcom/wispr/ui/extension/ObscuredTouchNotifier;", "lastBlockedHintAtMs", "", "obscuredTouches", "getObscuredTouches", "onTouchBlocked", "", "window", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WindowGuards {
    public static final int $stable = 0;
    private static long lastBlockedHintAtMs;
    public static final WindowGuards INSTANCE = new WindowGuards();
    private static final CountedGuard<Window> secure = new CountedGuard<>(new qm6(17), new qm6(18));
    private static final WeakHashMap<Window, ObscuredTouchNotifier> notifiers = new WeakHashMap<>();
    private static final CountedGuard<Window> obscuredTouches = new CountedGuard<>(new qm6(19), new qm6(20));

    private WindowGuards() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit obscuredTouches$lambda$0(Window window) {
        window.getClass();
        window.getDecorView().setFilterTouchesWhenObscured(true);
        Window.Callback callback = window.getCallback();
        callback.getClass();
        ae5 ae5Var = new ae5(24);
        ae5Var.f438e = window;
        VarHandle.storeStoreFence();
        ObscuredTouchNotifier obscuredTouchNotifier = new ObscuredTouchNotifier(callback, ae5Var);
        notifiers.put(window, obscuredTouchNotifier);
        window.setCallback(obscuredTouchNotifier);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit obscuredTouches$lambda$0$0(Window window) {
        INSTANCE.onTouchBlocked(window);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit obscuredTouches$lambda$1(Window window) {
        window.getClass();
        window.getDecorView().setFilterTouchesWhenObscured(false);
        ObscuredTouchNotifier remove = notifiers.remove(window);
        if (remove != null && window.getCallback() == remove) {
            window.setCallback(remove.getBase());
        }
        return Unit.f27308a;
    }

    private final void onTouchBlocked(Window window) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - lastBlockedHintAtMs < 3000) {
            return;
        }
        lastBlockedHintAtMs = elapsedRealtime;
        FlowLoggerKt.logw$default("WindowGuards", "#tapjacking tap dropped: another app's window covers a protected screen", (Throwable) null, 4, (Object) null);
        Toast.makeText(window.getContext(), C1966R.string.obscured_touch_blocked_toast, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit secure$lambda$0(Window window) {
        window.getClass();
        window.addFlags(8192);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit secure$lambda$1(Window window) {
        window.getClass();
        window.clearFlags(8192);
        return Unit.f27308a;
    }

    public final CountedGuard<Window> getObscuredTouches() {
        return obscuredTouches;
    }

    public final CountedGuard<Window> getSecure() {
        return secure;
    }
}

// ===== FILE: com/wispr/p010ui/extension/WindowGuardsKt.java =====
package com.wispr.p010ui.extension;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.compose.p001ui.platform.AbstractC0415g;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.C3324a;
import p000.ae1;
import p000.bc1;
import p000.be1;
import p000.bh5;
import p000.ec4;
import p000.gp0;
import p000.gt6;
import p000.ih3;
import p000.ns6;
import p000.qm6;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"", "SecureWindow", "(Lyo0;I)V", "ObscuredTouchFilter", "Landroid/view/View;", "Landroid/view/Window;", "dialogWindow", "(Landroid/view/View;)Landroid/view/Window;", "", "BLOCKED_HINT_INTERVAL_MS", "J", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WindowGuardsKt {
    private static final long BLOCKED_HINT_INTERVAL_MS = 3000;

    public static final void ObscuredTouchFilter(yo0 yo0Var, int i) {
        t05 m11860u;
        ns6 ns6Var;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(281401017);
        int i2 = 0;
        int i3 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            View view = (View) gp0Var.m11840j(AbstractC0415g.f4841f);
            Activity activity = (Activity) gp0Var.m11840j(ih3.f21578a);
            Window window = activity != null ? activity.getWindow() : null;
            boolean m11832f = gp0Var.m11832f(view);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = dialogWindow(view);
                gp0Var.m11851o0(m11815Q);
            }
            Window window2 = (Window) m11815Q;
            if (window2 != null) {
                window = window2;
            } else if (window == null) {
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    ns6Var = new ns6(i3);
                    ns6Var.f32659e = i;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = ns6Var;
                }
                return;
            }
            boolean m11836h = gp0Var.m11836h(window);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                gt6 gt6Var = new gt6(i2);
                gt6Var.f19718e = window;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(gt6Var);
                obj = gt6Var;
            }
            tj1.m19488b(window, (Function1) obj, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ns6Var = new ns6(2);
            ns6Var.f32659e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ns6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObscuredTouchFilter$lambda$1(int i, yo0 yo0Var, int i2) {
        ObscuredTouchFilter(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 ObscuredTouchFilter$lambda$2$0(final Window window, be1 be1Var) {
        be1Var.getClass();
        WindowGuards.INSTANCE.getObscuredTouches().acquire(window);
        return new ae1() { // from class: com.wispr.ui.extension.WindowGuardsKt$ObscuredTouchFilter$lambda$2$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                WindowGuards.INSTANCE.getObscuredTouches().release(window);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObscuredTouchFilter$lambda$3(int i, yo0 yo0Var, int i2) {
        ObscuredTouchFilter(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SecureWindow(yo0 yo0Var, int i) {
        t05 t05Var;
        ns6 ns6Var;
        Window window;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(768477604);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Activity activity = (Activity) gp0Var.m11840j(ih3.f21578a);
            if (activity == null || (window = activity.getWindow()) == null) {
                t05Var = gp0Var.m11860u();
                if (t05Var != null) {
                    ns6Var = new ns6(3);
                    ns6Var.f32659e = i;
                    VarHandle.storeStoreFence();
                    t05Var.f38135d = ns6Var;
                }
                return;
            }
            boolean m11836h = gp0Var.m11836h(window);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            gt6 gt6Var = new gt6(i2);
            gt6Var.f19718e = window;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(gt6Var);
            obj = gt6Var;
            tj1.m19488b(window, (Function1) obj, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        t05Var = gp0Var.m11860u();
        if (t05Var != null) {
            ns6Var = new ns6(4);
            ns6Var.f32659e = i;
            VarHandle.storeStoreFence();
            t05Var.f38135d = ns6Var;
        }
    }

    private static final Unit SecureWindow$lambda$0(int i, yo0 yo0Var, int i2) {
        SecureWindow(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecureWindow$lambda$1(int i, yo0 yo0Var, int i2) {
        SecureWindow(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 SecureWindow$lambda$2$0(final Window window, be1 be1Var) {
        be1Var.getClass();
        WindowGuards.INSTANCE.getSecure().acquire(window);
        return new ae1() { // from class: com.wispr.ui.extension.WindowGuardsKt$SecureWindow$lambda$2$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                WindowGuards.INSTANCE.getSecure().release(window);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecureWindow$lambda$3(int i, yo0 yo0Var, int i2) {
        SecureWindow(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final Window dialogWindow(View view) {
        bc1 bc1Var = (bc1) C3324a.m15144l(C3324a.m15142j(bh5.m2531g(view, new qm6(21)), new Function1<Object, Boolean>() { // from class: com.wispr.ui.extension.WindowGuardsKt$dialogWindow$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof bc1);
            }
        }));
        if (bc1Var != null) {
            return bc1Var.getWindow();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object dialogWindow$lambda$0(Object obj) {
        obj.getClass();
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            return view.getParent();
        }
        return null;
    }
}
