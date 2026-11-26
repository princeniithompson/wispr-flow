
// ===== FILE: com/wispr/p010ui/reporttranscription/C2169x26bfd777.java =====
package com.wispr.p010ui.reporttranscription;

/* renamed from: com.wispr.ui.reporttranscription.ReportTranscriptionViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2169x26bfd777 {
    static ReportTranscriptionViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.reporttranscription.ReportTranscriptionViewModel";
}

// ===== FILE: com/wispr/p010ui/reporttranscription/C2170x984c97d7.java =====
package com.wispr.p010ui.reporttranscription;

import com.wispr.p010ui.reporttranscription.ReportTranscriptionViewModel_HiltModules;
import p000.g45;
import p000.xw4;

/* renamed from: com.wispr.ui.reporttranscription.ReportTranscriptionViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes3.dex */
public final class C2170x984c97d7 implements xw4 {
    public static C2170x984c97d7 create() {
        return g45.f18765a;
    }

    public static boolean provide() {
        return ReportTranscriptionViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/C2171x85c90e23.java =====
package com.wispr.p010ui.reporttranscription;

/* renamed from: com.wispr.ui.reporttranscription.ReportTranscriptionViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2171x85c90e23 {
    static ReportTranscriptionViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.reporttranscription.ReportTranscriptionViewModel";
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ComposableSingletons$ReportTranscriptionScreenKt.java =====
package com.wispr.p010ui.reporttranscription;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.c86;
import p000.do0;
import p000.gp0;
import p000.h76;
import p000.xe4;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$ReportTranscriptionScreenKt {
    public static final ComposableSingletons$ReportTranscriptionScreenKt INSTANCE = new ComposableSingletons$ReportTranscriptionScreenKt();

    /* renamed from: lambda$-1069211459, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45039lambda$1069211459 = new C0303a(false, -1069211459, new do0(18));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1069211459$lambda$0(yo0 yo0Var, int i) {
        c86 c86Var;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.report_transcription_title);
            c86Var = ReportTranscriptionScreenKt.topBarTitleStyle;
            h76.m12055d(m20884w, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86Var, gp0Var, 0, 12582912, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1069211459$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22873getLambda$1069211459$ui() {
        return f45039lambda$1069211459;
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1.java =====
package com.wispr.p010ui.reporttranscription;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.reporttranscription.ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1", m19201f = "ReportTranscriptionScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ ReportTranscriptionViewModel f14827d;

    /* renamed from: e */
    public final /* synthetic */ String f14828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1(ReportTranscriptionViewModel reportTranscriptionViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14827d = reportTranscriptionViewModel;
        this.f14828e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1(this.f14827d, this.f14828e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14827d.initialize(this.f14828e);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1.java =====
package com.wispr.p010ui.reporttranscription;

import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C2455hu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.reporttranscription.ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1", m19201f = "ReportTranscriptionScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14829d;

    /* renamed from: e */
    public final /* synthetic */ ReportTranscriptionViewModel f14830e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14831i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1(ReportTranscriptionViewModel reportTranscriptionViewModel, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14830e = reportTranscriptionViewModel;
        this.f14831i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1(this.f14830e, this.f14831i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14829d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> dismissRequests = this.f14830e.getDismissRequests();
            C2455hu c2455hu = new C2455hu(2);
            c2455hu.f20886e = this.f14831i;
            VarHandle.storeStoreFence();
            this.f14829d = 1;
            if (dismissRequests.collect(c2455hu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1.java =====
package com.wispr.p010ui.reporttranscription;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((ReportTranscriptionViewModel) this.receiver).setFeedbackText(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionScreenKt.java =====
package com.wispr.p010ui.reporttranscription;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.InlineStatusBannerKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.OwnAppBubblePolicyKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2429h4;
import p000.C3423m6;
import p000.C3583q6;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.cd4;
import p000.db7;
import p000.ec4;
import p000.f20;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.kl4;
import p000.ll4;
import p000.ls2;
import p000.mp6;
import p000.np4;
import p000.ol0;
import p000.p02;
import p000.q00;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.ua6;
import p000.uc0;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.vc2;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001aO\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\f2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 ²\u0006\f\u0010\u001c\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"", "transcriptId", DeviceDimensionProvider.KEY_APP_VERSION, "Lcom/wispr/ui/reporttranscription/ReportTranscriptionViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "ReportTranscriptionScreen", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/reporttranscription/ReportTranscriptionViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lcom/wispr/ui/reporttranscription/ReportTranscriptionUiState;", "state", "Lkotlin/Function1;", "onFeedbackTextChanged", "onSend", "ReportTranscriptionComposable", "(Lcom/wispr/ui/reporttranscription/ReportTranscriptionUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "ReportTranscriptionPreview", "(Lyo0;I)V", "ReportTranscriptionReadyPreview", "ReportTranscriptionSendingPreview", "ReportTranscriptionSendingPreviousPreview", "Lwk0;", "ScreenBackground", "J", "Lc86;", "topBarTitleStyle", "Lc86;", "uiState", "currentOnBackPressed", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ReportTranscriptionScreenKt {
    private static final long ScreenBackground = wk0.f41513f;
    private static final c86 topBarTitleStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral900(), 0, b22.f7394N, null, 0, 0, null, 16777210);

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ReportTranscriptionComposable(ReportTranscriptionUiState reportTranscriptionUiState, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        ReportTranscriptionUiState reportTranscriptionUiState2;
        int i3;
        Function1<? super String, Unit> function12;
        int i4;
        Function0<Unit> function03;
        int i5;
        Function0<Unit> function04;
        t05 m11860u;
        Function1<? super String, Unit> function13;
        Function0<Unit> function05;
        Function0<Unit> function06;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1324716861);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            reportTranscriptionUiState2 = reportTranscriptionUiState;
        } else if ((i & 6) == 0) {
            reportTranscriptionUiState2 = reportTranscriptionUiState;
            i3 = (gp0Var.m11832f(reportTranscriptionUiState2) ? 4 : 2) | i;
        } else {
            reportTranscriptionUiState2 = reportTranscriptionUiState;
            i3 = i;
        }
        int i7 = i2 & 2;
        int i8 = 16;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function12 = function1;
            i3 |= gp0Var.m11836h(function12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function03 = function0;
                i3 |= gp0Var.m11836h(function03) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function04 = function02;
                    i3 |= gp0Var.m11836h(function04) ? 2048 : 1024;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                        gp0Var.m11820Y();
                    } else {
                        ReportTranscriptionUiState reportTranscriptionUiState3 = i6 != 0 ? new ReportTranscriptionUiState(null, false, false, 7, null) : reportTranscriptionUiState2;
                        tf6 tf6Var = xo0.f42596a;
                        if (i7 != 0) {
                            Object m11815Q = gp0Var.m11815Q();
                            if (m11815Q == tf6Var) {
                                m11815Q = new kl4(10);
                                gp0Var.m11851o0(m11815Q);
                            }
                            function13 = (Function1) m11815Q;
                        } else {
                            function13 = function12;
                        }
                        if (i4 != 0) {
                            Object m11815Q2 = gp0Var.m11815Q();
                            if (m11815Q2 == tf6Var) {
                                m11815Q2 = new np4(i8);
                                gp0Var.m11851o0(m11815Q2);
                            }
                            function05 = (Function0) m11815Q2;
                        } else {
                            function05 = function03;
                        }
                        if (i5 != 0) {
                            Object m11815Q3 = gp0Var.m11815Q();
                            if (m11815Q3 == tf6Var) {
                                m11815Q3 = new np4(17);
                                gp0Var.m11851o0(m11815Q3);
                            }
                            function06 = (Function0) m11815Q3;
                        } else {
                            function06 = function04;
                        }
                        Object m11815Q4 = gp0Var.m11815Q();
                        if (m11815Q4 == tf6Var) {
                            m11815Q4 = new ug4(0L);
                            gp0Var.m11851o0(m11815Q4);
                        }
                        C3423m6 c3423m6 = new C3423m6(11);
                        c3423m6.f30974e = function05;
                        c3423m6.f30975i = (gy3) m11815Q4;
                        VarHandle.storeStoreFence();
                        C0303a m12497E = i13.m12497E(11512057, c3423m6, gp0Var);
                        long j = ScreenBackground;
                        f20 f20Var = new f20(7);
                        f20Var.f17641i = reportTranscriptionUiState3;
                        f20Var.f17640e = function13;
                        f20Var.f17642v = function06;
                        VarHandle.storeStoreFence();
                        ec4.m9965a(null, m12497E, null, null, null, 0, j, 0L, null, i13.m12497E(-1162232562, f20Var, gp0Var), gp0Var, 806879280, 445);
                        reportTranscriptionUiState2 = reportTranscriptionUiState3;
                        function12 = function13;
                        function03 = function05;
                        function04 = function06;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C2429h4 c2429h4 = new C2429h4(12);
                        c2429h4.f20123v = reportTranscriptionUiState2;
                        c2429h4.f20119B = function12;
                        c2429h4.f20124w = function03;
                        c2429h4.f20118A = function04;
                        c2429h4.f20121e = i;
                        c2429h4.f20122i = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c2429h4;
                        return;
                    }
                    return;
                }
                function04 = function02;
                if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function03 = function0;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function04 = function02;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        function12 = function1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function03 = function0;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function04 = function02;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    private static final long ReportTranscriptionComposable$lambda$4(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void ReportTranscriptionComposable$lambda$5(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$6(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22873getLambda$1069211459$ui = ComposableSingletons$ReportTranscriptionScreenKt.INSTANCE.m22873getLambda$1069211459$ui();
            C3423m6 c3423m6 = new C3423m6(10);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1733203777, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m837d(m22873getLambda$1069211459$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ScreenBackground, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit ReportTranscriptionComposable$lambda$6$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long ReportTranscriptionComposable$lambda$4 = ReportTranscriptionComposable$lambda$4(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(8);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(ReportTranscriptionComposable$lambda$4, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$6$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        ReportTranscriptionComposable$lambda$5(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$7(ReportTranscriptionUiState reportTranscriptionUiState, Function1 function1, Function0 function0, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        cd4Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m9192H = db7.m9192H(qa7.m18206P(AbstractC0119b.f2069c, cd4Var));
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m9192H);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            boolean isSendingPreviousSubmission = reportTranscriptionUiState.isSendingPreviousSubmission();
            xu3 xu3Var = xu3.f42743d;
            if (isSendingPreviousSubmission) {
                gp0Var.m11831e0(-1154295080);
                String m20884w = xe4.m20884w(gp0Var, C1966R.string.report_transcription_previous_sending);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                InlineStatusBannerKt.InlineStatusBanner(m20884w, qa7.m18208R(m626e, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM()), false, gp0Var, 0, 4);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-1153981794);
                gp0Var.m11854q(false);
            }
            String feedbackText = reportTranscriptionUiState.getFeedbackText();
            boolean z = !reportTranscriptionUiState.isSending();
            av3 m621c = ColumnScopeInstance.f2043a.m621c(AbstractC0119b.m626e(xu3Var, 1.0f), 1.0f, true);
            DpSize dpSize2 = DpSize.INSTANCE;
            av3 m18208R = qa7.m18208R(m621c, dpSize2.m22712getMediumD9Ej5fM(), dpSize2.m22712getMediumD9Ej5fM());
            c86 defaultTextStyle = TypeKt.getDefaultTextStyle();
            uc0 uc0Var = new uc0(15);
            uc0Var.f39393e = reportTranscriptionUiState;
            VarHandle.storeStoreFence();
            q00.m18093c(feedbackText, function1, m18208R, z, defaultTextStyle, null, null, false, 0, 0, null, null, null, null, i13.m12497E(-407092735, uc0Var, gp0Var), gp0Var, 0, 196608, 32720);
            ButtonComponentsKt.SendButton(xe4.m20884w(gp0Var, C1966R.string.support_send), xe4.m20884w(gp0Var, C1966R.string.support_sending), qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize2.m22712getMediumD9Ej5fM(), 0.0f, 2), reportTranscriptionUiState.getCanSend(), reportTranscriptionUiState.isSending(), function0, gp0Var, 0, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$7$0$0(ReportTranscriptionUiState reportTranscriptionUiState, Function2 function2, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        function2.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11836h(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 19) != 18)) {
            if (reportTranscriptionUiState.getFeedbackText().length() == 0) {
                gp0Var2.m11831e0(1288055873);
                h76.m12055d(xe4.m20884w(gp0Var2, C1966R.string.report_transcription_hint), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFadedDefaultTextStyle(), gp0Var2, 0, 0, 131070);
                gp0Var = gp0Var2;
                gp0Var.m11854q(false);
            } else {
                gp0Var = gp0Var2;
                gp0Var.m11831e0(1288271137);
                gp0Var.m11854q(false);
            }
            function2.invoke(gp0Var, Integer.valueOf(i2 & 14));
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionComposable$lambda$8(ReportTranscriptionUiState reportTranscriptionUiState, Function1 function1, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        ReportTranscriptionComposable(reportTranscriptionUiState, function1, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ReportTranscriptionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1890943870);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(15);
                gp0Var.m11851o0(m11815Q);
            }
            ReportTranscriptionComposable(null, null, (Function0) m11815Q, null, gp0Var, 384, 11);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(12);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportTranscriptionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ReportTranscriptionReadyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2077097247);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ReportTranscriptionUiState reportTranscriptionUiState = new ReportTranscriptionUiState("It transcribed \"Wispr\" as \"whisper\".", false, false, 6, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(19);
                gp0Var.m11851o0(m11815Q);
            }
            ReportTranscriptionComposable(reportTranscriptionUiState, null, (Function0) m11815Q, null, gp0Var, 390, 10);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(14);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionReadyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportTranscriptionReadyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ReportTranscriptionScreen(String str, String str2, ReportTranscriptionViewModel reportTranscriptionViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        ReportTranscriptionViewModel reportTranscriptionViewModel2;
        gp0 gp0Var;
        int i4;
        int i5;
        gp0 gp0Var2;
        gp0 gp0Var3;
        int i6;
        int i7;
        Object m11815Q;
        boolean m11832f;
        Object m11815Q2;
        boolean z;
        Object m11815Q3;
        int i8;
        ReportTranscriptionViewModel reportTranscriptionViewModel3 = reportTranscriptionViewModel;
        str.getClass();
        str2.getClass();
        function0.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(-672417876);
        if ((i & 6) == 0) {
            i3 = (gp0Var4.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var4.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var4.m11832f(reportTranscriptionViewModel3) : gp0Var4.m11836h(reportTranscriptionViewModel3)) {
                    i8 = 256;
                    i3 |= i8;
                }
            }
            i8 = 128;
            i3 |= i8;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var4.m11836h(function0) ? 2048 : 1024;
        }
        boolean z2 = true;
        if (gp0Var4.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            gp0Var4.m11823a0();
            if ((i & 1) != 0 && !gp0Var4.m11801C()) {
                gp0Var4.m11820Y();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    gp0Var3 = gp0Var4;
                    i5 = 256;
                    reportTranscriptionViewModel2 = reportTranscriptionViewModel3;
                    i4 = 0;
                    gp0Var3.m11856r();
                    OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var3, i4);
                    WindowGuardsKt.SecureWindow(gp0Var3, i4);
                    uy3 m1665b = AbstractC0498a.m1665b(reportTranscriptionViewModel2.getUiState(), gp0Var3, i4);
                    uy3 m989k = AbstractC0302h.m989k(function0, gp0Var3);
                    i6 = (i3 & 896) ^ 384;
                    if (i6 > i5) {
                    }
                    i7 = ((i3 & 14) == 4 ? 1 : 0) | (((i6 > i5 || !gp0Var3.m11836h(reportTranscriptionViewModel2)) && (i3 & 384) != i5) ? i4 : 1);
                    m11815Q = gp0Var3.m11815Q();
                    tf6 tf6Var = xo0.f42596a;
                    if (i7 == 0) {
                    }
                    m11815Q = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1(reportTranscriptionViewModel2, str, null);
                    gp0Var3.m11851o0(m11815Q);
                    tj1.m19490d(gp0Var3, str, (Function2) m11815Q);
                    Unit unit = Unit.f27308a;
                    m11832f = ((i6 <= i5 && gp0Var3.m11836h(reportTranscriptionViewModel2)) || (i3 & 384) == i5) | gp0Var3.m11832f(m989k);
                    m11815Q2 = gp0Var3.m11815Q();
                    if (!m11832f) {
                    }
                    m11815Q2 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1(reportTranscriptionViewModel2, m989k, null);
                    gp0Var3.m11851o0(m11815Q2);
                    tj1.m19490d(gp0Var3, unit, (Function2) m11815Q2);
                    z = ((i6 <= 256 && gp0Var3.m11832f(reportTranscriptionViewModel2)) || (i3 & 384) == 256) | ((i3 & 112) == 32);
                    Object m11815Q4 = gp0Var3.m11815Q();
                    Object obj = m11815Q4;
                    if (!z) {
                    }
                    p02 p02Var = new p02(28);
                    p02Var.f34144e = reportTranscriptionViewModel2;
                    p02Var.f34145i = str2;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(p02Var);
                    obj = p02Var;
                    Function0 function02 = (Function0) obj;
                    ReportTranscriptionUiState ReportTranscriptionScreen$lambda$0 = ReportTranscriptionScreen$lambda$0(m1665b);
                    if (i6 > 256) {
                    }
                    z2 = false;
                    m11815Q3 = gp0Var3.m11815Q();
                    if (!z2) {
                    }
                    ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1 reportTranscriptionScreenKt$ReportTranscriptionScreen$3$1 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1(1, reportTranscriptionViewModel2, ReportTranscriptionViewModel.class, "setFeedbackText", "setFeedbackText(Ljava/lang/String;)V", 0);
                    gp0Var3.m11851o0(reportTranscriptionScreenKt$ReportTranscriptionScreen$3$1);
                    m11815Q3 = reportTranscriptionScreenKt$ReportTranscriptionScreen$3$1;
                    ReportTranscriptionComposable(ReportTranscriptionScreen$lambda$0, (Function1) ((vz2) m11815Q3), function0, function02, gp0Var3, (i3 >> 3) & 896, 0);
                    gp0Var = gp0Var3;
                }
            } else if ((i2 & 4) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var4);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                vc2 m16230n = ls2.m16230n(m19815a, gp0Var4);
                i4 = 0;
                i5 = 256;
                gp0Var2 = gp0Var4;
                reportTranscriptionViewModel3 = (ReportTranscriptionViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(ReportTranscriptionViewModel.class), m19815a, null, m16230n, m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                i3 &= -897;
                reportTranscriptionViewModel2 = reportTranscriptionViewModel3;
                gp0Var3 = gp0Var2;
                gp0Var3.m11856r();
                OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var3, i4);
                WindowGuardsKt.SecureWindow(gp0Var3, i4);
                uy3 m1665b2 = AbstractC0498a.m1665b(reportTranscriptionViewModel2.getUiState(), gp0Var3, i4);
                uy3 m989k2 = AbstractC0302h.m989k(function0, gp0Var3);
                i6 = (i3 & 896) ^ 384;
                i7 = ((i3 & 14) == 4 ? 1 : 0) | (((i6 > i5 || !gp0Var3.m11836h(reportTranscriptionViewModel2)) && (i3 & 384) != i5) ? i4 : 1);
                m11815Q = gp0Var3.m11815Q();
                tf6 tf6Var2 = xo0.f42596a;
                if (i7 == 0 || m11815Q == tf6Var2) {
                    m11815Q = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1(reportTranscriptionViewModel2, str, null);
                    gp0Var3.m11851o0(m11815Q);
                }
                tj1.m19490d(gp0Var3, str, (Function2) m11815Q);
                Unit unit2 = Unit.f27308a;
                m11832f = ((i6 <= i5 && gp0Var3.m11836h(reportTranscriptionViewModel2)) || (i3 & 384) == i5) | gp0Var3.m11832f(m989k2);
                m11815Q2 = gp0Var3.m11815Q();
                if (!m11832f || m11815Q2 == tf6Var2) {
                    m11815Q2 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1(reportTranscriptionViewModel2, m989k2, null);
                    gp0Var3.m11851o0(m11815Q2);
                }
                tj1.m19490d(gp0Var3, unit2, (Function2) m11815Q2);
                z = ((i6 <= 256 && gp0Var3.m11832f(reportTranscriptionViewModel2)) || (i3 & 384) == 256) | ((i3 & 112) == 32);
                Object m11815Q42 = gp0Var3.m11815Q();
                Object obj2 = m11815Q42;
                if (!z || m11815Q42 == tf6Var2) {
                    p02 p02Var2 = new p02(28);
                    p02Var2.f34144e = reportTranscriptionViewModel2;
                    p02Var2.f34145i = str2;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(p02Var2);
                    obj2 = p02Var2;
                }
                Function0 function022 = (Function0) obj2;
                ReportTranscriptionUiState ReportTranscriptionScreen$lambda$02 = ReportTranscriptionScreen$lambda$0(m1665b2);
                if ((i6 > 256 || !gp0Var3.m11836h(reportTranscriptionViewModel2)) && (i3 & 384) != 256) {
                    z2 = false;
                }
                m11815Q3 = gp0Var3.m11815Q();
                if (!z2 || m11815Q3 == tf6Var2) {
                    ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1 reportTranscriptionScreenKt$ReportTranscriptionScreen$3$12 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1(1, reportTranscriptionViewModel2, ReportTranscriptionViewModel.class, "setFeedbackText", "setFeedbackText(Ljava/lang/String;)V", 0);
                    gp0Var3.m11851o0(reportTranscriptionScreenKt$ReportTranscriptionScreen$3$12);
                    m11815Q3 = reportTranscriptionScreenKt$ReportTranscriptionScreen$3$12;
                }
                ReportTranscriptionComposable(ReportTranscriptionScreen$lambda$02, (Function1) ((vz2) m11815Q3), function0, function022, gp0Var3, (i3 >> 3) & 896, 0);
                gp0Var = gp0Var3;
            }
            gp0Var2 = gp0Var4;
            i5 = 256;
            i4 = 0;
            reportTranscriptionViewModel2 = reportTranscriptionViewModel3;
            gp0Var3 = gp0Var2;
            gp0Var3.m11856r();
            OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var3, i4);
            WindowGuardsKt.SecureWindow(gp0Var3, i4);
            uy3 m1665b22 = AbstractC0498a.m1665b(reportTranscriptionViewModel2.getUiState(), gp0Var3, i4);
            uy3 m989k22 = AbstractC0302h.m989k(function0, gp0Var3);
            i6 = (i3 & 896) ^ 384;
            if (i6 > i5) {
            }
            i7 = ((i3 & 14) == 4 ? 1 : 0) | (((i6 > i5 || !gp0Var3.m11836h(reportTranscriptionViewModel2)) && (i3 & 384) != i5) ? i4 : 1);
            m11815Q = gp0Var3.m11815Q();
            tf6 tf6Var22 = xo0.f42596a;
            if (i7 == 0) {
            }
            m11815Q = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$1$1(reportTranscriptionViewModel2, str, null);
            gp0Var3.m11851o0(m11815Q);
            tj1.m19490d(gp0Var3, str, (Function2) m11815Q);
            Unit unit22 = Unit.f27308a;
            m11832f = ((i6 <= i5 && gp0Var3.m11836h(reportTranscriptionViewModel2)) || (i3 & 384) == i5) | gp0Var3.m11832f(m989k22);
            m11815Q2 = gp0Var3.m11815Q();
            if (!m11832f) {
            }
            m11815Q2 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$2$1(reportTranscriptionViewModel2, m989k22, null);
            gp0Var3.m11851o0(m11815Q2);
            tj1.m19490d(gp0Var3, unit22, (Function2) m11815Q2);
            z = ((i6 <= 256 && gp0Var3.m11832f(reportTranscriptionViewModel2)) || (i3 & 384) == 256) | ((i3 & 112) == 32);
            Object m11815Q422 = gp0Var3.m11815Q();
            Object obj22 = m11815Q422;
            if (!z) {
            }
            p02 p02Var22 = new p02(28);
            p02Var22.f34144e = reportTranscriptionViewModel2;
            p02Var22.f34145i = str2;
            VarHandle.storeStoreFence();
            gp0Var3.m11851o0(p02Var22);
            obj22 = p02Var22;
            Function0 function0222 = (Function0) obj22;
            ReportTranscriptionUiState ReportTranscriptionScreen$lambda$022 = ReportTranscriptionScreen$lambda$0(m1665b22);
            if (i6 > 256) {
            }
            z2 = false;
            m11815Q3 = gp0Var3.m11815Q();
            if (!z2) {
            }
            ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1 reportTranscriptionScreenKt$ReportTranscriptionScreen$3$122 = new ReportTranscriptionScreenKt$ReportTranscriptionScreen$3$1(1, reportTranscriptionViewModel2, ReportTranscriptionViewModel.class, "setFeedbackText", "setFeedbackText(Ljava/lang/String;)V", 0);
            gp0Var3.m11851o0(reportTranscriptionScreenKt$ReportTranscriptionScreen$3$122);
            m11815Q3 = reportTranscriptionScreenKt$ReportTranscriptionScreen$3$122;
            ReportTranscriptionComposable(ReportTranscriptionScreen$lambda$022, (Function1) ((vz2) m11815Q3), function0, function0222, gp0Var3, (i3 >> 3) & 896, 0);
            gp0Var = gp0Var3;
        } else {
            gp0 gp0Var5 = gp0Var4;
            gp0Var5.m11820Y();
            reportTranscriptionViewModel2 = reportTranscriptionViewModel3;
            gp0Var = gp0Var5;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2429h4 c2429h4 = new C2429h4(11);
            c2429h4.f20123v = str;
            c2429h4.f20118A = str2;
            c2429h4.f20119B = reportTranscriptionViewModel2;
            c2429h4.f20124w = function0;
            c2429h4.f20121e = i;
            c2429h4.f20122i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2429h4;
        }
    }

    private static final ReportTranscriptionUiState ReportTranscriptionScreen$lambda$0(zt5 zt5Var) {
        return (ReportTranscriptionUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> ReportTranscriptionScreen$lambda$1(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionScreen$lambda$4$0(ReportTranscriptionViewModel reportTranscriptionViewModel, String str) {
        reportTranscriptionViewModel.reportTranscription(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionScreen$lambda$6(String str, String str2, ReportTranscriptionViewModel reportTranscriptionViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        ReportTranscriptionScreen(str, str2, reportTranscriptionViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ReportTranscriptionSendingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(746948376);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ReportTranscriptionUiState reportTranscriptionUiState = new ReportTranscriptionUiState("It transcribed \"Wispr\" as \"whisper\".", true, true);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(14);
                gp0Var.m11851o0(m11815Q);
            }
            ReportTranscriptionComposable(reportTranscriptionUiState, null, (Function0) m11815Q, null, gp0Var, 390, 10);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(11);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionSendingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportTranscriptionSendingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ReportTranscriptionSendingPreviousPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1262252719);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ReportTranscriptionUiState reportTranscriptionUiState = new ReportTranscriptionUiState(null, true, false, 5, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new np4(18);
                gp0Var.m11851o0(m11815Q);
            }
            ReportTranscriptionComposable(reportTranscriptionUiState, null, (Function0) m11815Q, null, gp0Var, 390, 10);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(13);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportTranscriptionSendingPreviousPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportTranscriptionSendingPreviousPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionUiState.java =====
package com.wispr.p010ui.reporttranscription;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bÊ\u0001\u0002\b\u001a¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/reporttranscription/ReportTranscriptionUiState;", "", "feedbackText", "", "isSending", "", "startedHere", "<init>", "(Ljava/lang/String;ZZ)V", "getFeedbackText", "()Ljava/lang/String;", "()Z", "getStartedHere", "canSend", "getCanSend", "isSendingPreviousSubmission", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ReportTranscriptionUiState {
    public static final int $stable = 0;
    private final String feedbackText;
    private final boolean isSending;
    private final boolean startedHere;

    public /* synthetic */ ReportTranscriptionUiState(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ ReportTranscriptionUiState copy$default(ReportTranscriptionUiState reportTranscriptionUiState, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reportTranscriptionUiState.feedbackText;
        }
        if ((i & 2) != 0) {
            z = reportTranscriptionUiState.isSending;
        }
        if ((i & 4) != 0) {
            z2 = reportTranscriptionUiState.startedHere;
        }
        return reportTranscriptionUiState.copy(str, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSending() {
        return this.isSending;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getStartedHere() {
        return this.startedHere;
    }

    public final ReportTranscriptionUiState copy(String feedbackText, boolean isSending, boolean startedHere) {
        feedbackText.getClass();
        return new ReportTranscriptionUiState(feedbackText, isSending, startedHere);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportTranscriptionUiState)) {
            return false;
        }
        ReportTranscriptionUiState reportTranscriptionUiState = (ReportTranscriptionUiState) other;
        return Intrinsics.m14858c(this.feedbackText, reportTranscriptionUiState.feedbackText) && this.isSending == reportTranscriptionUiState.isSending && this.startedHere == reportTranscriptionUiState.startedHere;
    }

    public final boolean getCanSend() {
        return !StringsKt.m15169N(this.feedbackText);
    }

    public final String getFeedbackText() {
        return this.feedbackText;
    }

    public final boolean getStartedHere() {
        return this.startedHere;
    }

    public int hashCode() {
        return Boolean.hashCode(this.startedHere) + xp5.m20973e(this.feedbackText.hashCode() * 31, 31, this.isSending);
    }

    public final boolean isSending() {
        return this.isSending;
    }

    public final boolean isSendingPreviousSubmission() {
        return this.isSending && !this.startedHere;
    }

    public String toString() {
        String str = this.feedbackText;
        boolean z = this.isSending;
        boolean z2 = this.startedHere;
        StringBuilder sb = new StringBuilder("ReportTranscriptionUiState(feedbackText=");
        sb.append(str);
        sb.append(", isSending=");
        sb.append(z);
        sb.append(", startedHere=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }

    public ReportTranscriptionUiState(String str, boolean z, boolean z2) {
        str.getClass();
        this.feedbackText = str;
        this.isSending = z;
        this.startedHere = z2;
    }

    public ReportTranscriptionUiState() {
        this(null, false, false, 7, null);
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionViewModel$reportTranscription$2.java =====
package com.wispr.p010ui.reporttranscription;

import com.wispr.support.submission.SupportSubmissionOutcome;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.reporttranscription.ReportTranscriptionViewModel$reportTranscription$2", m19201f = "ReportTranscriptionViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ReportTranscriptionViewModel$reportTranscription$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14836d;

    /* renamed from: e */
    public final /* synthetic */ Deferred f14837e;

    /* renamed from: i */
    public final /* synthetic */ ReportTranscriptionViewModel f14838i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportTranscriptionViewModel$reportTranscription$2(Deferred deferred, ReportTranscriptionViewModel reportTranscriptionViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14837e = deferred;
        this.f14838i = reportTranscriptionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ReportTranscriptionViewModel$reportTranscription$2(this.f14837e, this.f14838i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReportTranscriptionViewModel$reportTranscription$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14836d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14836d = 1;
            obj = this.f14837e.mo15278q0(this);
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
        if (obj instanceof SupportSubmissionOutcome.Succeeded) {
            ReportTranscriptionViewModel reportTranscriptionViewModel = this.f14838i;
            mutableStateFlow = reportTranscriptionViewModel._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.mo15491d(value, ReportTranscriptionUiState.copy$default((ReportTranscriptionUiState) value, "", false, false, 6, null)));
            mutableSharedFlow = reportTranscriptionViewModel._dismissRequests;
            mutableSharedFlow.mo15489b(Unit.f27308a);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionViewModel.java =====
package com.wispr.p010ui.reporttranscription;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.support.submission.SupportSubmissionKey;
import com.wispr.support.submission.SupportSubmissionManager;
import com.wispr.support.submission.SupportSubmissionOutcome;
import com.wispr.support.submission.SupportSubmissionRequest;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C3821w6;
import p000.dp6;
import p000.fp6;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006!"}, m14736d2 = {"Lcom/wispr/ui/reporttranscription/ReportTranscriptionViewModel;", "Ldp6;", "Lcom/wispr/support/submission/SupportSubmissionManager;", "submissionManager", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionManager;)V", "", "transcriptId", "", "initialize", "(Ljava/lang/String;)V", AudioSharingTelemetry.Content.TEXT, "setFeedbackText", DeviceDimensionProvider.KEY_APP_VERSION, "reportTranscription", "Lcom/wispr/support/submission/SupportSubmissionManager;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/reporttranscription/ReportTranscriptionUiState;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_dismissRequests", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "dismissRequests", "Lkotlinx/coroutines/flow/SharedFlow;", "getDismissRequests", "()Lkotlinx/coroutines/flow/SharedFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ReportTranscriptionViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableSharedFlow<Unit> _dismissRequests;
    private final MutableStateFlow<ReportTranscriptionUiState> _uiState;
    private final SharedFlow<Unit> dismissRequests;
    private final SupportSubmissionManager submissionManager;
    private final MutableStateFlow<String> transcriptId;
    private final StateFlow<ReportTranscriptionUiState> uiState;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.reporttranscription.ReportTranscriptionViewModel$1", m19201f = "ReportTranscriptionViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BRETON_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.reporttranscription.ReportTranscriptionViewModel$1 */
    public static final class C21681 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14832d;

        @Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n"}, m14736d2 = {"<anonymous>", "", "inFlight", "", "Lcom/wispr/support/submission/SupportSubmissionKey;", DiagnosticsEntry.ID_KEY, ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.ui.reporttranscription.ReportTranscriptionViewModel$1$1", m19201f = "ReportTranscriptionViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.ui.reporttranscription.ReportTranscriptionViewModel$1$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements u52 {

            /* renamed from: d */
            public /* synthetic */ Set f14834d;

            /* renamed from: e */
            public /* synthetic */ String f14835e;

            @Override // p000.u52
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (nv0) obj3);
                anonymousClass1.f14834d = (Set) obj;
                anonymousClass1.f14835e = (String) obj2;
                return anonymousClass1.invokeSuspend(Unit.f27308a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                SupportSubmissionKey keyFor;
                Set set = this.f14834d;
                String str = this.f14835e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                AbstractC3244b.m14748b(obj);
                if (str != null) {
                    keyFor = ReportTranscriptionViewModelKt.keyFor(str);
                    if (set.contains(keyFor)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }

        public C21681(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return ReportTranscriptionViewModel.this.new C21681(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21681) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14832d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                ReportTranscriptionViewModel reportTranscriptionViewModel = ReportTranscriptionViewModel.this;
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(reportTranscriptionViewModel.submissionManager.getInFlight(), reportTranscriptionViewModel.transcriptId, new AnonymousClass1(3, null));
                C3821w6 c3821w6 = new C3821w6(12);
                c3821w6.f41010e = reportTranscriptionViewModel;
                VarHandle.storeStoreFence();
                this.f14832d = 1;
                if (m15480w.collect(c3821w6, this) == coroutineSingletons) {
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

    public ReportTranscriptionViewModel(SupportSubmissionManager supportSubmissionManager) {
        supportSubmissionManager.getClass();
        this.submissionManager = supportSubmissionManager;
        MutableStateFlow<ReportTranscriptionUiState> m15518a = StateFlowKt.m15518a(new ReportTranscriptionUiState(null, false, false, 7, null));
        this._uiState = m15518a;
        this.uiState = FlowKt.m15459b(m15518a);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, BufferOverflow.f28680e, 1);
        this._dismissRequests = m15509b;
        this.dismissRequests = FlowKt.m15458a(m15509b);
        this.transcriptId = StateFlowKt.m15518a(null);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21681(null), 3);
    }

    public final SharedFlow<Unit> getDismissRequests() {
        return this.dismissRequests;
    }

    public final StateFlow<ReportTranscriptionUiState> getUiState() {
        return this.uiState;
    }

    public final void initialize(String transcriptId) {
        transcriptId.getClass();
        this.transcriptId.mo15491d(null, transcriptId);
    }

    public final void reportTranscription(String appVersion) {
        Deferred<SupportSubmissionOutcome> submit;
        Object value;
        appVersion.getClass();
        String str = (String) this.transcriptId.getValue();
        if (str == null) {
            return;
        }
        ReportTranscriptionUiState reportTranscriptionUiState = (ReportTranscriptionUiState) this._uiState.getValue();
        if (reportTranscriptionUiState.isSending() || StringsKt.m15169N(reportTranscriptionUiState.getFeedbackText()) || (submit = this.submissionManager.submit(new SupportSubmissionRequest.ReportTranscription(str, reportTranscriptionUiState.getFeedbackText(), appVersion))) == null) {
            return;
        }
        MutableStateFlow<ReportTranscriptionUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, ReportTranscriptionUiState.copy$default((ReportTranscriptionUiState) value, null, false, true, 3, null)));
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new ReportTranscriptionViewModel$reportTranscription$2(submit, this, null), 3);
    }

    public final void setFeedbackText(String text) {
        text.getClass();
        if (((ReportTranscriptionUiState) this._uiState.getValue()).isSending()) {
            return;
        }
        MutableStateFlow<ReportTranscriptionUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            String str = text;
            if (mutableStateFlow.mo15491d(value, ReportTranscriptionUiState.copy$default((ReportTranscriptionUiState) value, str, false, false, 6, null))) {
                return;
            } else {
                text = str;
            }
        }
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionViewModelKt.java =====
package com.wispr.p010ui.reporttranscription;

import com.wispr.support.submission.SupportSubmissionId;
import com.wispr.support.submission.SupportSubmissionKey;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, m14736d2 = {"keyFor", "Lcom/wispr/support/submission/SupportSubmissionKey;", "transcriptId", "", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ReportTranscriptionViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final SupportSubmissionKey keyFor(String str) {
        return new SupportSubmissionKey(SupportSubmissionId.REPORT_TRANSCRIPTION, str);
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionViewModel_Factory.java =====
package com.wispr.p010ui.reporttranscription;

import com.wispr.support.submission.SupportSubmissionManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ReportTranscriptionViewModel_Factory implements xw4 {
    private final xw4 submissionManagerProvider;

    private ReportTranscriptionViewModel_Factory(xw4 xw4Var) {
        this.submissionManagerProvider = xw4Var;
    }

    public static ReportTranscriptionViewModel_Factory create(xw4 xw4Var) {
        return new ReportTranscriptionViewModel_Factory(xw4Var);
    }

    public static ReportTranscriptionViewModel newInstance(SupportSubmissionManager supportSubmissionManager) {
        return new ReportTranscriptionViewModel(supportSubmissionManager);
    }

    @Override // p000.yw4
    public ReportTranscriptionViewModel get() {
        return newInstance((SupportSubmissionManager) this.submissionManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/reporttranscription/ReportTranscriptionViewModel_HiltModules.java =====
package com.wispr.p010ui.reporttranscription;

import p000.dp6;

/* loaded from: classes3.dex */
public final class ReportTranscriptionViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(ReportTranscriptionViewModel reportTranscriptionViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ReportTranscriptionViewModel_HiltModules() {
    }
}
