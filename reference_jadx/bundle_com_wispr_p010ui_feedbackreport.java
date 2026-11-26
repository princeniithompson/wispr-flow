
// ===== FILE: com/wispr/p010ui/feedbackreport/AttachmentError.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/AttachmentError;", "", "<init>", "(Ljava/lang/String;I)V", "UnsupportedFormat", "TooLarge", "Unreadable", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AttachmentError {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ AttachmentError[] $VALUES;
    public static final AttachmentError UnsupportedFormat = new AttachmentError("UnsupportedFormat", 0);
    public static final AttachmentError TooLarge = new AttachmentError("TooLarge", 1);
    public static final AttachmentError Unreadable = new AttachmentError("Unreadable", 2);

    private static final /* synthetic */ AttachmentError[] $values() {
        return new AttachmentError[]{UnsupportedFormat, TooLarge, Unreadable};
    }

    static {
        AttachmentError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private AttachmentError(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static AttachmentError valueOf(String str) {
        return (AttachmentError) Enum.valueOf(AttachmentError.class, str);
    }

    public static AttachmentError[] values() {
        return (AttachmentError[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/ComposableSingletons$FeedbackReportScreenKt.java =====
package com.wispr.p010ui.feedbackreport;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import coil3.compose.AsyncImagePainter$State$Error;
import coil3.compose.AsyncImagePainter$State$Loading;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.av3;
import p000.bo0;
import p000.c86;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ku4;
import p000.qn3;
import p000.tx5;
import p000.v52;
import p000.vo0;
import p000.x40;
import p000.xn0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$FeedbackReportScreenKt {
    public static final ComposableSingletons$FeedbackReportScreenKt INSTANCE = new ComposableSingletons$FeedbackReportScreenKt();

    /* renamed from: lambda$-861978792, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45013lambda$861978792 = new C0303a(false, -861978792, new xn0(14));
    private static Function2<yo0, Integer, Unit> lambda$682999158 = new C0303a(false, 682999158, new xn0(15));
    private static v52 lambda$1824246193 = new C0303a(false, 1824246193, new bo0(1));

    /* renamed from: lambda$-144681157, reason: not valid java name */
    private static v52 f45012lambda$144681157 = new C0303a(false, -144681157, new bo0(2));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1824246193$lambda$0(tx5 tx5Var, AsyncImagePainter$State$Loading asyncImagePainter$State$Loading, yo0 yo0Var, int i) {
        tx5Var.getClass();
        asyncImagePainter$State$Loading.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 129) != 128)) {
            DpSize dpSize = DpSize.INSTANCE;
            float m22718getXxxLargeD9Ej5fM = dpSize.m22718getXxxLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m636o = AbstractC0119b.m636o(xu3Var, m22718getXxxLargeD9Ej5fM);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            ku4.m15726a(AbstractC0119b.m636o(xu3Var, dpSize.m22712getMediumD9Ej5fM()), ColorKt.getPrimary800(), 0.0f, 0L, 0, 0.0f, gp0Var, 0, 60);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_682999158$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__144681157$lambda$0(tx5 tx5Var, AsyncImagePainter$State$Error asyncImagePainter$State$Error, yo0 yo0Var, int i) {
        tx5Var.getClass();
        asyncImagePainter$State$Error.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 129) != 128)) {
            av3 m636o = AbstractC0119b.m636o(xu3.f42743d, DpSize.INSTANCE.m22718getXxxLargeD9Ej5fM());
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            h76.m12055d("!", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 6, 0, 131070);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__861978792$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-144681157$ui, reason: not valid java name */
    public final v52 m22837getLambda$144681157$ui() {
        return f45012lambda$144681157;
    }

    /* renamed from: getLambda$-861978792$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22838getLambda$861978792$ui() {
        return f45013lambda$861978792;
    }

    public final v52 getLambda$1824246193$ui() {
        return lambda$1824246193;
    }

    public final Function2<yo0, Integer, Unit> getLambda$682999158$ui() {
        return lambda$682999158;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$1$1.java =====
package com.wispr.p010ui.feedbackreport;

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
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportScreenKt$FeedbackReportScreen$1$1", m19201f = "FeedbackReportScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportScreenKt$FeedbackReportScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ FeedbackReportViewModel f14165d;

    /* renamed from: e */
    public final /* synthetic */ int f14166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportScreenKt$FeedbackReportScreen$1$1(FeedbackReportViewModel feedbackReportViewModel, int i, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14165d = feedbackReportViewModel;
        this.f14166e = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FeedbackReportScreenKt$FeedbackReportScreen$1$1(this.f14165d, this.f14166e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackReportScreenKt$FeedbackReportScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14165d.initializeTab(FeedbackReportTab.INSTANCE.fromOrdinal(this.f14166e));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$2$1.java =====
package com.wispr.p010ui.feedbackreport;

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
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportScreenKt$FeedbackReportScreen$2$1", m19201f = "FeedbackReportScreen.kt", m19202l = {125}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportScreenKt$FeedbackReportScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14167d;

    /* renamed from: e */
    public final /* synthetic */ FeedbackReportViewModel f14168e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14169i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportScreenKt$FeedbackReportScreen$2$1(FeedbackReportViewModel feedbackReportViewModel, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14168e = feedbackReportViewModel;
        this.f14169i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FeedbackReportScreenKt$FeedbackReportScreen$2$1(this.f14168e, this.f14169i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((FeedbackReportScreenKt$FeedbackReportScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14167d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> dismissRequests = this.f14168e.getDismissRequests();
            C2455hu c2455hu = new C2455hu(1);
            c2455hu.f20886e = this.f14169i;
            VarHandle.storeStoreFence();
            this.f14167d = 1;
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

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$3$1.java =====
package com.wispr.p010ui.feedbackreport;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C0659bu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportScreenKt$FeedbackReportScreen$3$1", m19201f = "FeedbackReportScreen.kt", m19202l = {129}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportScreenKt$FeedbackReportScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14170d;

    /* renamed from: e */
    public final /* synthetic */ FeedbackReportViewModel f14171e;

    /* renamed from: i */
    public final /* synthetic */ Context f14172i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportScreenKt$FeedbackReportScreen$3$1(FeedbackReportViewModel feedbackReportViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14171e = feedbackReportViewModel;
        this.f14172i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FeedbackReportScreenKt$FeedbackReportScreen$3$1(this.f14171e, this.f14172i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((FeedbackReportScreenKt$FeedbackReportScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14170d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<AttachmentError> attachmentErrors = this.f14171e.getAttachmentErrors();
            C0659bu c0659bu = new C0659bu(1);
            c0659bu.f8176e = this.f14172i;
            VarHandle.storeStoreFence();
            this.f14170d = 1;
            if (attachmentErrors.collect(c0659bu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$4$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class FeedbackReportScreenKt$FeedbackReportScreen$4$1 extends FunctionReferenceImpl implements Function1<FeedbackReportTab, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FeedbackReportTab feedbackReportTab = (FeedbackReportTab) obj;
        feedbackReportTab.getClass();
        ((FeedbackReportViewModel) this.receiver).setSelectedTab(feedbackReportTab);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$5$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class FeedbackReportScreenKt$FeedbackReportScreen$5$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((FeedbackReportViewModel) this.receiver).setReportText(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$6$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class FeedbackReportScreenKt$FeedbackReportScreen$6$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((FeedbackReportViewModel) this.receiver).setFeedbackText(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$7$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class FeedbackReportScreenKt$FeedbackReportScreen$7$1 extends FunctionReferenceImpl implements Function1<RequestType, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RequestType requestType = (RequestType) obj;
        requestType.getClass();
        ((FeedbackReportViewModel) this.receiver).setSelectedRequestType(requestType);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$FeedbackReportScreen$8$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class FeedbackReportScreenKt$FeedbackReportScreen$8$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((FeedbackReportViewModel) this.receiver).onRemoveAttachment();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt$RequestTypeDropdown$1$1.java =====
package com.wispr.p010ui.feedbackreport;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportScreenKt$RequestTypeDropdown$1$1", m19201f = "FeedbackReportScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportScreenKt$RequestTypeDropdown$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f14173d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportScreenKt$RequestTypeDropdown$1$1(uy3 uy3Var, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14173d = z;
        this.f14174e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FeedbackReportScreenKt$RequestTypeDropdown$1$1(this.f14174e, this.f14173d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackReportScreenKt$RequestTypeDropdown$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (!this.f14173d) {
            FeedbackReportScreenKt.RequestTypeDropdown$lambda$2(this.f14174e, false);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportScreenKt.java =====
package com.wispr.p010ui.feedbackreport;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.p001ui.platform.AbstractC0424p;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.InlineStatusBannerKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.accessibility.OwnAppBubblePolicyKt;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.support.submission.SupportAttachment;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3715te;
import p000.AbstractC3839wo;
import p000.C0629b0;
import p000.C2303f4;
import p000.C2392g4;
import p000.C2394g6;
import p000.C2433h8;
import p000.C2470i8;
import p000.C3186j6;
import p000.C3224k6;
import p000.C3226k8;
import p000.C3423m6;
import p000.C3583q6;
import p000.C3829we;
import p000.ai4;
import p000.at1;
import p000.av3;
import p000.ay3;
import p000.b22;
import p000.b50;
import p000.bf1;
import p000.bt1;
import p000.c51;
import p000.c81;
import p000.c86;
import p000.cd4;
import p000.cl2;
import p000.ct1;
import p000.db0;
import p000.db7;
import p000.dd0;
import p000.dp6;
import p000.dt1;
import p000.e95;
import p000.ec4;
import p000.et1;
import p000.f20;
import p000.f35;
import p000.f95;
import p000.fn1;
import p000.ft1;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gt1;
import p000.gy3;
import p000.h40;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.ht1;
import p000.i13;
import p000.ib2;
import p000.in1;
import p000.kl2;
import p000.ku0;
import p000.lb4;
import p000.ll2;
import p000.ls2;
import p000.lv2;
import p000.m95;
import p000.mf4;
import p000.mp6;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o95;
import p000.ok4;
import p000.ol0;
import p000.ph4;
import p000.pq5;
import p000.q00;
import p000.qa7;
import p000.qc4;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.re0;
import p000.rl0;
import p000.t05;
import p000.t40;
import p000.t53;
import p000.tf6;
import p000.tg4;
import p000.th4;
import p000.tj1;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.um6;
import p000.uy3;
import p000.v10;
import p000.v63;
import p000.vk2;
import p000.vo0;
import p000.vr0;
import p000.vs1;
import p000.vw0;
import p000.vy4;
import p000.vz2;
import p000.wk0;
import p000.ws1;
import p000.x16;
import p000.x40;
import p000.xe4;
import p000.xk3;
import p000.xo0;
import p000.xp5;
import p000.xs1;
import p000.xu3;
import p000.y13;
import p000.y16;
import p000.yo0;
import p000.ys1;
import p000.zk2;
import p000.zs1;
import p000.zt5;
import p000.zx3;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\b\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u0004*\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u0004*\u00020\u000eH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a¿\u0001\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00132\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$\u001aG\u0010*\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001f2\b\b\u0001\u0010&\u001a\u00020\u00042\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00132\b\b\u0002\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b*\u0010+\u001a9\u0010/\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b/\u00100\u001aU\u00106\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b6\u00107\u001a?\u0010:\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u001f2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u00132\b\b\u0002\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b:\u0010;\u001a\u000f\u0010<\u001a\u00020\u0007H\u0003¢\u0006\u0004\b<\u0010=\u001a\u000f\u0010>\u001a\u00020\u0007H\u0003¢\u0006\u0004\b>\u0010=\u001a\u000f\u0010?\u001a\u00020\u0007H\u0003¢\u0006\u0004\b?\u0010=\u001a\u000f\u0010@\u001a\u00020\u0007H\u0003¢\u0006\u0004\b@\u0010=\u001a\u000f\u0010A\u001a\u00020\u0007H\u0003¢\u0006\u0004\bA\u0010=\u001a\u000f\u0010B\u001a\u00020\u0007H\u0003¢\u0006\u0004\bB\u0010=\u001a\u000f\u0010C\u001a\u00020\u0007H\u0003¢\u0006\u0004\bC\u0010=\u001a\u000f\u0010D\u001a\u00020\u0007H\u0003¢\u0006\u0004\bD\u0010=\u001a\u000f\u0010E\u001a\u00020\u0007H\u0003¢\u0006\u0004\bE\u0010=\u001a\u000f\u0010F\u001a\u00020\u0007H\u0003¢\u0006\u0004\bF\u0010=\u001a\u000f\u0010G\u001a\u00020\u0007H\u0003¢\u0006\u0004\bG\u0010=\"\u0014\u0010H\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I\"\u0014\u0010K\u001a\u00020J8\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010I¨\u0006R²\u0006\f\u0010L\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u0012\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010N\u001a\u00020J8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010O\u001a\u00020J8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Q\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/FeedbackReportViewModel;", "viewModel", "", DeviceDimensionProvider.KEY_APP_VERSION, "", "initialTab", "Lkotlin/Function0;", "", "onBackPressed", "FeedbackReportScreen", "(Lcom/wispr/ui/feedbackreport/FeedbackReportViewModel;Ljava/lang/String;ILkotlin/jvm/functions/Function0;Lyo0;II)V", "Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "previousSendingRes", "(Lcom/wispr/ui/feedbackreport/FeedbackReportTab;)I", "Lcom/wispr/ui/feedbackreport/AttachmentError;", "messageRes", "(Lcom/wispr/ui/feedbackreport/AttachmentError;)I", "Lcom/wispr/ui/feedbackreport/FeedbackReportUiState;", "state", "Lkotlin/Function1;", "onTabSelected", "onReportTextChanged", "onFeedbackTextChanged", "Lcom/wispr/ui/feedbackreport/RequestType;", "onRequestTypeSelected", "onSendFeedback", "onReportIssue", "onAttachImage", "onRemoveImage", "FeedbackReportComposable", "(Lcom/wispr/ui/feedbackreport/FeedbackReportUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "selected", "enabled", "Lwk0;", "tabLabelColor", "(ZZ)J", "value", "placeholderRes", "onValueChange", "Lav3;", "modifier", "FeedbackTextField", "(Ljava/lang/String;ZILkotlin/jvm/functions/Function1;Lav3;Lyo0;II)V", "Landroid/net/Uri;", "attachmentUri", "canRemove", "AttachmentPreview", "(Landroid/net/Uri;ZLkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "canSend", "isSending", "isAttachmentLoading", "hasAttachment", "onSend", "BottomActionRow", "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "selectedType", "onTypeSelected", "RequestTypeDropdown", "(Lcom/wispr/ui/feedbackreport/RequestType;ZLkotlin/jvm/functions/Function1;Lav3;Lyo0;II)V", "ReportIssuePreview", "(Lyo0;I)V", "ReportIssueReadyPreview", "ReportIssueSendingPreview", "FeedbackReportPreview", "FeedbackReportReadyPreview", "FeedbackReportSendingPreview", "FeedbackReportProbingAttachmentPreview", "FeedbackReportSendingPreviousFeedbackPreview", "FeedbackReportUsableWhileIssueReportSendsPreview", "FeedbackReportSendingPreviousReportPreview", "FeedbackReportWithAttachmentPreview", "ScreenBackground", "J", "", "ATTACH_CLICK_DEBOUNCE_MS", "uiState", "currentOnBackPressed", "lastClickTime", "lastAttachClickTime", "expanded", "dropdownWidth", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FeedbackReportScreenKt {
    private static final long ATTACH_CLICK_DEBOUNCE_MS = 1000;
    private static final long ScreenBackground;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FeedbackReportTab.values().length];
            try {
                iArr[FeedbackReportTab.ReportIssue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackReportTab.ShareFeedback.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AttachmentError.values().length];
            try {
                iArr2[AttachmentError.UnsupportedFormat.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AttachmentError.TooLarge.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AttachmentError.Unreadable.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        int i = wk0.f41521n;
        ScreenBackground = wk0.f41513f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0069  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void AttachmentPreview(Uri uri, boolean z, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        ?? r1;
        gp0 gp0Var;
        t05 m11860u;
        ws1 ws1Var;
        av3 av3Var3;
        boolean z2;
        gp0 gp0Var2;
        Function0<Unit> function02 = function0;
        int i4 = i2;
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-1669875848);
        if ((i & 6) == 0) {
            i3 = (gp0Var3.m11832f(uri) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11836h(function02) ? y13.f42929j : 128;
        }
        int i5 = i4 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var3.m11832f(av3Var2) ? 2048 : 1024;
            int i6 = 0;
            if (gp0Var3.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0 gp0Var4 = gp0Var3;
                r1 = 1;
                gp0Var4.m11820Y();
                gp0Var = gp0Var4;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var4 = i5 != 0 ? xu3Var : av3Var2;
                if (uri == null) {
                    m11860u = gp0Var3.m11860u();
                    if (m11860u != null) {
                        ws1Var = new ws1(i6);
                        ws1Var.f41723e = uri;
                        ws1Var.f41724i = z;
                        ws1Var.f41725v = function02;
                        ws1Var.f41726w = av3Var4;
                        ws1Var.f41720A = i;
                        ws1Var.f41721B = i4;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = ws1Var;
                        return;
                    }
                    return;
                }
                Context context = (Context) gp0Var3.m11840j(AbstractC0415g.f4837b);
                boolean z3 = (i3 & 14) == 4;
                Object m11815Q = gp0Var3.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (z3 || m11815Q == tf6Var) {
                    vk2 vk2Var = new vk2(context);
                    vk2Var.f40461c = uri;
                    cl2.m3119a(vk2Var);
                    m11815Q = vk2Var.m20082a();
                    gp0Var3.m11851o0(m11815Q);
                }
                zk2 zk2Var = (zk2) m11815Q;
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var3, 0);
                int hashCode = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l = gp0Var3.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var3, av3Var4);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function03);
                } else {
                    gp0Var3.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var3, m17638a, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var3, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var3, valueOf, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var3, function1);
                av3 av3Var5 = av3Var4;
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var3, m1010d, function24);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                x40.m20766a(nx3.m17272q(AbstractC0119b.m628g(qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 1.0f), ColorKt.getDividerGray(), np3.f32564O), gp0Var3, 0);
                av3 m18208R = qa7.m18208R(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM());
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var3, 48);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18208R);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function03);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m16404a, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l3 = gp0Var3.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, xu3Var);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function03);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m20769d, function2);
                ha4.m12129z(gp0Var3, m11844l3, function22);
                db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d3, function24);
                String m20884w = xe4.m20884w(gp0Var3, C1966R.string.feedback_attachment_content_description);
                av3 m17278w = nx3.m17278w(AbstractC0119b.m636o(xu3Var, dpSize.m22718getXxxLargeD9Ej5fM()), ThemeKt.getDefaultRoundedCornerShape());
                ku0.f29498a.getClass();
                ComposableSingletons$FeedbackReportScreenKt composableSingletons$FeedbackReportScreenKt = ComposableSingletons$FeedbackReportScreenKt.INSTANCE;
                lb4.m15969a(zk2Var, m20884w, m17278w, composableSingletons$FeedbackReportScreenKt.getLambda$1824246193$ui(), composableSingletons$FeedbackReportScreenKt.m22837getLambda$144681157$ui(), gp0Var3, 1597440, 63400);
                gp0 gp0Var5 = gp0Var3;
                if (z) {
                    gp0Var5.m11831e0(1949626464);
                    v10 v10Var = g26.f18673A;
                    av3 m636o = AbstractC0119b.m636o(b50.f7459a.mo85a(xu3Var, v10Var), dpSize.m22718getXxxLargeD9Ej5fM());
                    Object m11815Q2 = gp0Var5.m11815Q();
                    if (m11815Q2 == tf6Var) {
                        m11815Q2 = t40.m19335d();
                        gp0Var5.m11851o0(m11815Q2);
                    }
                    av3Var3 = av3Var5;
                    function02 = function0;
                    av3 m480b = AbstractC0074e.m480b(m636o, (ay3) m11815Q2, null, false, null, function02, 28);
                    qn3 m20769d2 = x40.m20769d(v10Var, false);
                    int hashCode4 = Long.hashCode(gp0Var5.f19555T);
                    gj4 m11844l4 = gp0Var5.m11844l();
                    av3 m1010d4 = AbstractC0308b.m1010d(gp0Var5, m480b);
                    gp0Var5.m11839i0();
                    if (gp0Var5.f19554S) {
                        gp0Var5.m11842k(function03);
                    } else {
                        gp0Var5.m11857r0();
                    }
                    ha4.m12129z(gp0Var5, m20769d2, function2);
                    ha4.m12129z(gp0Var5, m11844l4, function22);
                    db0.m9173w(hashCode4, gp0Var5, function23, gp0Var5, function1);
                    ha4.m12129z(gp0Var5, m1010d4, function24);
                    av3 m17272q = nx3.m17272q(AbstractC0119b.m636o(qa7.m18211U(xu3Var, 0.0f, dpSize.m22707getExtraSmallD9Ej5fM(), dpSize.m22707getExtraSmallD9Ej5fM(), 0.0f, 9), dpSize.m22712getMediumD9Ej5fM()), wk0.f41513f, f95.f17898a);
                    qn3 m20769d3 = x40.m20769d(g26.f18678L, false);
                    int hashCode5 = Long.hashCode(gp0Var5.f19555T);
                    gj4 m11844l5 = gp0Var5.m11844l();
                    av3 m1010d5 = AbstractC0308b.m1010d(gp0Var5, m17272q);
                    gp0Var5.m11839i0();
                    if (gp0Var5.f19554S) {
                        gp0Var5.m11842k(function03);
                    } else {
                        gp0Var5.m11857r0();
                    }
                    ha4.m12129z(gp0Var5, m20769d3, function2);
                    ha4.m12129z(gp0Var5, m11844l5, function22);
                    db0.m9173w(hashCode5, gp0Var5, function23, gp0Var5, function1);
                    ha4.m12129z(gp0Var5, m1010d5, function24);
                    qj2.m18300a(qa7.m18198F(), xe4.m20884w(gp0Var5, C1966R.string.feedback_attachment_remove), AbstractC0119b.m636o(xu3Var, dpSize.m22715getSmallD9Ej5fM()), ColorKt.getNeutral900(), gp0Var5, 0, 0);
                    gp0 gp0Var6 = gp0Var5;
                    z2 = true;
                    gp0Var6.m11854q(true);
                    gp0Var6.m11854q(true);
                    gp0Var6.m11854q(false);
                    gp0Var2 = gp0Var6;
                } else {
                    function02 = function0;
                    av3Var3 = av3Var5;
                    z2 = true;
                    gp0Var5.m11831e0(1950927658);
                    gp0Var5.m11854q(false);
                    gp0Var2 = gp0Var5;
                }
                gp0Var2.m11854q(z2);
                gp0Var2.m11854q(z2);
                gp0Var2.m11854q(z2);
                av3Var2 = av3Var3;
                r1 = z2;
                gp0Var = gp0Var2;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                ws1Var = new ws1(r1);
                ws1Var.f41723e = uri;
                ws1Var.f41724i = z;
                ws1Var.f41725v = function02;
                ws1Var.f41726w = av3Var2;
                ws1Var.f41720A = i;
                i4 = i2;
                ws1Var.f41721B = i4;
                VarHandle.storeStoreFence();
                m11860u.f38135d = ws1Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i62 = 0;
        if (gp0Var3.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttachmentPreview$lambda$0(Uri uri, boolean z, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AttachmentPreview(uri, z, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttachmentPreview$lambda$3(Uri uri, boolean z, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AttachmentPreview(uri, z, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BottomActionRow(boolean z, boolean z2, boolean z3, boolean z4, Function0<Unit> function0, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        t05 m11860u;
        boolean z5;
        int i4;
        boolean z6 = z2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1621335812);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11834g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11834g(z6) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11834g(z3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11834g(z4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 1048576 : 524288;
            if (gp0Var.m11817V(i3 & 1, (599187 & i3) == 599186)) {
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
                boolean z7 = (z6 || z3) ? false : true;
                av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                int i6 = i3;
                av3 m18209S = qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
                av3 av3Var4 = av3Var3;
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                if (z4) {
                    z5 = false;
                    i4 = 458752;
                    gp0Var.m11831e0(-265492414);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(-266882981);
                    Object m11815Q = gp0Var.m11815Q();
                    tf6 tf6Var = xo0.f42596a;
                    if (m11815Q == tf6Var) {
                        m11815Q = new ug4(0L);
                        gp0Var.m11851o0(m11815Q);
                    }
                    gy3 gy3Var = (gy3) m11815Q;
                    av3 m628g = AbstractC0119b.m628g(qa7.m18211U(xu3Var, 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7), DimenKt.getButtonComponentHeight());
                    e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                    i4 = 458752;
                    h40 m9299b = dd0.m9299b(dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getSendButtonColor());
                    boolean z8 = (i6 & 458752) == 131072;
                    Object m11815Q2 = gp0Var.m11815Q();
                    Object obj = m11815Q2;
                    if (z8 || m11815Q2 == tf6Var) {
                        C2392g4 c2392g4 = new C2392g4(28);
                        c2392g4.f18750i = function02;
                        c2392g4.f18749e = gy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(c2392g4);
                        obj = c2392g4;
                    }
                    gt1 gt1Var = new gt1(0);
                    gt1Var.f19706e = z7;
                    VarHandle.storeStoreFence();
                    AbstractC0242b.m849c((Function0) obj, m628g, z7, defaultRoundedCornerShape, null, m9299b, null, i13.m12497E(-423628109, gt1Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 432);
                    nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                    z5 = false;
                    gp0Var.m11854q(false);
                }
                String m20884w = xe4.m20884w(gp0Var, C1966R.string.support_send);
                String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.support_sending);
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(new v63(1.0f, true));
                if (z && !z3) {
                    z5 = true;
                }
                z6 = z2;
                ButtonComponentsKt.SendButton(m20884w, m20884w2, maxWidth360dp, z5, z6, function0, gp0Var, ((i6 << 9) & 57344) | ((i6 << 3) & i4), 0);
                gp0Var.m11854q(true);
                av3Var2 = av3Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                ht1 ht1Var = new ht1();
                ht1Var.f20839d = z;
                ht1Var.f20840e = z6;
                ht1Var.f20841i = z3;
                ht1Var.f20842v = z4;
                ht1Var.f20843w = function0;
                ht1Var.f20835A = function02;
                ht1Var.f20836B = av3Var2;
                ht1Var.f20837L = i;
                ht1Var.f20838M = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = ht1Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i3 & 1, (599187 & i3) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final long BottomActionRow$lambda$0$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void BottomActionRow$lambda$0$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomActionRow$lambda$0$3$0(Function0 function0, gy3 gy3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - BottomActionRow$lambda$0$1(gy3Var) > 1000) {
            BottomActionRow$lambda$0$2(gy3Var, currentTimeMillis);
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomActionRow$lambda$0$4(boolean z, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            mf4 m16963r = nf4.m16963r(C1803R.drawable.ic_attach, gp0Var, 0);
            DpSize dpSize = DpSize.INSTANCE;
            float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            qj2.m18301b(m16963r, null, AbstractC0119b.m636o(xu3Var, m22712getMediumD9Ej5fM), z ? ColorKt.getNeutral900() : ColorKt.getNeutral400(), gp0Var, 56, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.feedback_attach), null, z ? ColorKt.getNeutral900() : ColorKt.getNeutral400(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16777211), gp0Var, 0, 0, 131066);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomActionRow$lambda$1(boolean z, boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        BottomActionRow(z, z2, z3, z4, function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FeedbackReportComposable(FeedbackReportUiState feedbackReportUiState, Function1<? super FeedbackReportTab, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super RequestType, Unit> function14, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, yo0 yo0Var, int i, int i2) {
        int i3;
        Function1<? super FeedbackReportTab, Unit> function15;
        int i4;
        Function1<? super String, Unit> function16;
        int i5;
        Function1<? super String, Unit> function17;
        int i6;
        Function1<? super RequestType, Unit> function18;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        FeedbackReportUiState feedbackReportUiState2;
        Function0<Unit> function06;
        Function0<Unit> function07;
        Function0<Unit> function08;
        Function0<Unit> function09;
        t05 m11860u;
        Function1<? super FeedbackReportTab, Unit> function19;
        Function1<? super String, Unit> function110;
        Function1<? super String, Unit> function111;
        Function1<? super RequestType, Unit> function112;
        Function0<Unit> function010;
        Function0<Unit> function011;
        Function0<Unit> function012;
        Function0<Unit> function013;
        Function1<? super String, Unit> function113;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1903480360);
        int i16 = i2 & 1;
        if (i16 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(feedbackReportUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i17 = i2 & 2;
        if (i17 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function15 = function1;
            i3 |= gp0Var.m11836h(function15) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function16 = function12;
                i3 |= gp0Var.m11836h(function16) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function17 = function13;
                    i3 |= gp0Var.m11836h(function17) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        function18 = function14;
                        i3 |= gp0Var.m11836h(function18) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        if ((196608 & i) == 0) {
                            i3 |= gp0Var.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                        }
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                            i8 = i16;
                        } else {
                            i8 = i16;
                            if ((i & 1572864) == 0) {
                                i3 |= gp0Var.m11836h(function02) ? 1048576 : 524288;
                            }
                        }
                        i9 = i2 & 128;
                        if (i9 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i10 = i9;
                            i3 |= gp0Var.m11836h(function03) ? 8388608 : 4194304;
                            i11 = i2 & y13.f42929j;
                            if (i11 == 0) {
                                i3 |= 100663296;
                            } else if ((i & 100663296) == 0) {
                                i12 = i11;
                                i3 |= gp0Var.m11836h(function04) ? 67108864 : 33554432;
                                i13 = i2 & 512;
                                if (i13 != 0) {
                                    i3 |= WordLimitSheetLaunch.FLAGS;
                                } else if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                                    i14 = i13;
                                    i3 |= gp0Var.m11836h(function05) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                                    if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                                        i15 = 0;
                                        gp0Var.m11820Y();
                                        feedbackReportUiState2 = feedbackReportUiState;
                                        function06 = function02;
                                        function07 = function03;
                                        function08 = function04;
                                        function09 = function05;
                                    } else {
                                        FeedbackReportUiState feedbackReportUiState3 = i8 != 0 ? new FeedbackReportUiState(null, null, null, null, null, false, null, false, ColorExtractionConstants.COLOR_COMPONENT_MASK, null) : feedbackReportUiState;
                                        Object obj = xo0.f42596a;
                                        if (i17 != 0) {
                                            Object m11815Q = gp0Var.m11815Q();
                                            if (m11815Q == obj) {
                                                m11815Q = new in1(5);
                                                gp0Var.m11851o0(m11815Q);
                                            }
                                            function19 = (Function1) m11815Q;
                                        } else {
                                            function19 = function15;
                                        }
                                        if (i4 != 0) {
                                            Object m11815Q2 = gp0Var.m11815Q();
                                            if (m11815Q2 == obj) {
                                                m11815Q2 = new in1(6);
                                                gp0Var.m11851o0(m11815Q2);
                                            }
                                            function110 = (Function1) m11815Q2;
                                        } else {
                                            function110 = function16;
                                        }
                                        int i18 = 7;
                                        if (i5 != 0) {
                                            Object m11815Q3 = gp0Var.m11815Q();
                                            if (m11815Q3 == obj) {
                                                m11815Q3 = new in1(i18);
                                                gp0Var.m11851o0(m11815Q3);
                                            }
                                            function111 = (Function1) m11815Q3;
                                        } else {
                                            function111 = function17;
                                        }
                                        if (i6 != 0) {
                                            Object m11815Q4 = gp0Var.m11815Q();
                                            if (m11815Q4 == obj) {
                                                m11815Q4 = new in1(8);
                                                gp0Var.m11851o0(m11815Q4);
                                            }
                                            function112 = (Function1) m11815Q4;
                                        } else {
                                            function112 = function18;
                                        }
                                        if (i7 != 0) {
                                            Object m11815Q5 = gp0Var.m11815Q();
                                            if (m11815Q5 == obj) {
                                                m11815Q5 = new fn1(9);
                                                gp0Var.m11851o0(m11815Q5);
                                            }
                                            function010 = (Function0) m11815Q5;
                                        } else {
                                            function010 = function02;
                                        }
                                        if (i10 != 0) {
                                            Object m11815Q6 = gp0Var.m11815Q();
                                            if (m11815Q6 == obj) {
                                                m11815Q6 = new fn1(10);
                                                gp0Var.m11851o0(m11815Q6);
                                            }
                                            function011 = (Function0) m11815Q6;
                                        } else {
                                            function011 = function03;
                                        }
                                        if (i12 != 0) {
                                            Object m11815Q7 = gp0Var.m11815Q();
                                            if (m11815Q7 == obj) {
                                                m11815Q7 = new fn1(11);
                                                gp0Var.m11851o0(m11815Q7);
                                            }
                                            function012 = (Function0) m11815Q7;
                                        } else {
                                            function012 = function04;
                                        }
                                        if (i14 != 0) {
                                            Object m11815Q8 = gp0Var.m11815Q();
                                            if (m11815Q8 == obj) {
                                                m11815Q8 = new fn1(12);
                                                gp0Var.m11851o0(m11815Q8);
                                            }
                                            function013 = (Function0) m11815Q8;
                                        } else {
                                            function013 = function05;
                                        }
                                        Object m11815Q9 = gp0Var.m11815Q();
                                        if (m11815Q9 == obj) {
                                            function113 = function111;
                                            m11815Q9 = new ug4(0L);
                                            gp0Var.m11851o0(m11815Q9);
                                        } else {
                                            function113 = function111;
                                        }
                                        boolean isBusy = feedbackReportUiState3.isBusy();
                                        int ordinal = feedbackReportUiState3.getSelectedTab().ordinal();
                                        Function1<? super String, Unit> function114 = function113;
                                        C3423m6 c3423m6 = new C3423m6(7);
                                        c3423m6.f30974e = function0;
                                        c3423m6.f30975i = (gy3) m11815Q9;
                                        VarHandle.storeStoreFence();
                                        C0303a m12497E = i13.m12497E(-412361836, c3423m6, gp0Var);
                                        long j = ScreenBackground;
                                        at1 at1Var = new at1();
                                        at1Var.f7142d = ordinal;
                                        at1Var.f7143e = feedbackReportUiState3;
                                        at1Var.f7144i = isBusy;
                                        at1Var.f7145v = function112;
                                        at1Var.f7146w = function110;
                                        at1Var.f7136A = function013;
                                        at1Var.f7137B = function011;
                                        at1Var.f7138L = function012;
                                        at1Var.f7139M = function114;
                                        at1Var.f7140N = function010;
                                        at1Var.f7141O = function19;
                                        VarHandle.storeStoreFence();
                                        C0303a m12497E2 = i13.m12497E(1542813353, at1Var, gp0Var);
                                        Function1<? super String, Unit> function115 = function110;
                                        Function0<Unit> function014 = function010;
                                        Function0<Unit> function015 = function012;
                                        i15 = 0;
                                        ec4.m9965a(null, m12497E, null, null, null, 0, j, 0L, null, m12497E2, gp0Var, 806879280, 445);
                                        function17 = function114;
                                        function09 = function013;
                                        feedbackReportUiState2 = feedbackReportUiState3;
                                        function15 = function19;
                                        function16 = function115;
                                        function18 = function112;
                                        function06 = function014;
                                        function07 = function011;
                                        function08 = function015;
                                    }
                                    m11860u = gp0Var.m11860u();
                                    if (m11860u == null) {
                                        zs1 zs1Var = new zs1(i15);
                                        zs1Var.f44707B = feedbackReportUiState2;
                                        zs1Var.f44716i = function15;
                                        zs1Var.f44717v = function16;
                                        zs1Var.f44708L = function17;
                                        zs1Var.f44709M = function18;
                                        zs1Var.f44715e = function0;
                                        zs1Var.f44710N = function06;
                                        zs1Var.f44711O = function07;
                                        zs1Var.f44712P = function08;
                                        zs1Var.f44713Q = function09;
                                        zs1Var.f44718w = i;
                                        zs1Var.f44706A = i2;
                                        VarHandle.storeStoreFence();
                                        m11860u.f38135d = zs1Var;
                                        return;
                                    }
                                    return;
                                }
                                i14 = i13;
                                if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                                }
                                m11860u = gp0Var.m11860u();
                                if (m11860u == null) {
                                }
                            }
                            i12 = i11;
                            i13 = i2 & 512;
                            if (i13 != 0) {
                            }
                            i14 = i13;
                            if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u == null) {
                            }
                        }
                        i10 = i9;
                        i11 = i2 & y13.f42929j;
                        if (i11 == 0) {
                        }
                        i12 = i11;
                        i13 = i2 & 512;
                        if (i13 != 0) {
                        }
                        i14 = i13;
                        if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u == null) {
                        }
                    }
                    function18 = function14;
                    if ((196608 & i) == 0) {
                    }
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    i11 = i2 & y13.f42929j;
                    if (i11 == 0) {
                    }
                    i12 = i11;
                    i13 = i2 & 512;
                    if (i13 != 0) {
                    }
                    i14 = i13;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                    }
                }
                function17 = function13;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function18 = function14;
                if ((196608 & i) == 0) {
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                }
                i10 = i9;
                i11 = i2 & y13.f42929j;
                if (i11 == 0) {
                }
                i12 = i11;
                i13 = i2 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function16 = function12;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function17 = function13;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function18 = function14;
            if ((196608 & i) == 0) {
            }
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            i9 = i2 & 128;
            if (i9 != 0) {
            }
            i10 = i9;
            i11 = i2 & y13.f42929j;
            if (i11 == 0) {
            }
            i12 = i11;
            i13 = i2 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        function15 = function1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function16 = function12;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function17 = function13;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function18 = function14;
        if ((196608 & i) == 0) {
        }
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        i9 = i2 & 128;
        if (i9 != 0) {
        }
        i10 = i9;
        i11 = i2 & y13.f42929j;
        if (i11 == 0) {
        }
        i12 = i11;
        i13 = i2 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) == 306783378)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$0$0(FeedbackReportTab feedbackReportTab) {
        feedbackReportTab.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    private static final void FeedbackReportComposable$lambda$10(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$11(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22838getLambda$861978792$ui = ComposableSingletons$FeedbackReportScreenKt.INSTANCE.m22838getLambda$861978792$ui();
            C3423m6 c3423m6 = new C3423m6(6);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-295445158, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m837d(m22838getLambda$861978792$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ScreenBackground, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390);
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
    public static final Unit FeedbackReportComposable$lambda$11$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long FeedbackReportComposable$lambda$9 = FeedbackReportComposable$lambda$9(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(4);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(FeedbackReportComposable$lambda$9, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$11$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        FeedbackReportComposable$lambda$10(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$12(int i, FeedbackReportUiState feedbackReportUiState, boolean z, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function0 function03, Function1 function13, Function0 function04, Function1 function14, cd4 cd4Var, yo0 yo0Var, int i2) {
        int i3;
        gp0 gp0Var;
        cd4Var.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3 m9192H = db7.m9192H(qa7.m18206P(AbstractC0119b.f2069c, cd4Var));
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 48);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m9192H);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function05);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            long j = ScreenBackground;
            long neutral900 = ColorKt.getNeutral900();
            xs1 xs1Var = new xs1();
            xs1Var.f42681d = i;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1788157623, xs1Var, gp0Var2);
            Function2<yo0, Integer, Unit> lambda$682999158$ui = ComposableSingletons$FeedbackReportScreenKt.INSTANCE.getLambda$682999158$ui();
            C3224k6 c3224k6 = new C3224k6(16);
            c3224k6.f26696e = feedbackReportUiState;
            c3224k6.f26697i = function14;
            VarHandle.storeStoreFence();
            lb4.m15970b(i, null, j, neutral900, m12497E, lambda$682999158$ui, i13.m12497E(-1216917321, c3224k6, gp0Var2), gp0Var2, 1794432);
            gp0 gp0Var3 = gp0Var2;
            Integer valueOf = feedbackReportUiState.isAttachmentLoading() ? Integer.valueOf(C1966R.string.feedback_attachment_preparing) : feedbackReportUiState.isSendingPreviousSubmission() ? Integer.valueOf(previousSendingRes(feedbackReportUiState.getSendingTab())) : null;
            xu3 xu3Var = xu3.f42743d;
            if (valueOf != null) {
                gp0Var3.m11831e0(-1510718242);
                String m20884w = xe4.m20884w(gp0Var3, valueOf.intValue());
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                InlineStatusBannerKt.InlineStatusBanner(m20884w, qa7.m18208R(m626e, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM()), false, gp0Var3, 0, 4);
                gp0Var3 = gp0Var3;
                gp0Var3.m11854q(false);
            } else {
                gp0Var3.m11831e0(-1510436669);
                gp0Var3.m11854q(false);
            }
            int i4 = WhenMappings.$EnumSwitchMapping$0[feedbackReportUiState.getSelectedTab().ordinal()];
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            if (i4 == 1) {
                gp0Var3.m11831e0(-1510296673);
                RequestType selectedRequestType = feedbackReportUiState.getSelectedRequestType();
                boolean z2 = !z;
                av3 m626e2 = AbstractC0119b.m626e(xu3Var, 1.0f);
                DpSize dpSize2 = DpSize.INSTANCE;
                RequestTypeDropdown(selectedRequestType, z2, function1, qa7.m18211U(qa7.m18209S(m626e2, dpSize2.m22712getMediumD9Ej5fM(), 0.0f, 2), 0.0f, dpSize2.m22712getMediumD9Ej5fM(), 0.0f, 0.0f, 13), gp0Var3, 0, 0);
                gp0 gp0Var4 = gp0Var3;
                FeedbackTextField(feedbackReportUiState.getReportText(), z2, C1966R.string.feedback_report_issue_hint, function12, columnScopeInstance.m621c(xu3Var, 1.0f, true), gp0Var4, 0, 0);
                SupportAttachment attachment = feedbackReportUiState.getAttachment();
                AttachmentPreview(attachment != null ? attachment.getUri() : null, z2, function0, null, gp0Var4, 0, 8);
                BottomActionRow(feedbackReportUiState.getCanSend(), feedbackReportUiState.isSending(), feedbackReportUiState.isAttachmentLoading(), feedbackReportUiState.getAttachment() != null, function02, function03, null, gp0Var4, 0, 64);
                gp0Var = gp0Var4;
                gp0Var.m11854q(false);
            } else {
                if (i4 != 2) {
                    throw xp5.m20986r(-1572740995, gp0Var3, false);
                }
                gp0Var3.m11831e0(-1508634856);
                boolean z3 = !z;
                gp0 gp0Var5 = gp0Var3;
                FeedbackTextField(feedbackReportUiState.getFeedbackText(), z3, C1966R.string.feedback_share_feedback_hint, function13, columnScopeInstance.m621c(xu3Var, 1.0f, true), gp0Var5, 0, 0);
                SupportAttachment attachment2 = feedbackReportUiState.getAttachment();
                AttachmentPreview(attachment2 != null ? attachment2.getUri() : null, z3, function0, null, gp0Var5, 0, 8);
                BottomActionRow(feedbackReportUiState.getCanSend(), feedbackReportUiState.isSending(), feedbackReportUiState.isAttachmentLoading(), feedbackReportUiState.getAttachment() != null, function04, function03, null, gp0Var5, 0, 64);
                gp0Var = gp0Var5;
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$12$0$0(int i, List list, yo0 yo0Var, int i2) {
        list.getClass();
        int i3 = 4;
        if ((i2 & 6) == 0) {
            i2 |= (i2 & 8) == 0 ? ((gp0) yo0Var).m11832f(list) : ((gp0) yo0Var).m11836h(list) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            lv2 lv2Var = lv2.f30579k0;
            y16 y16Var = (y16) list.get(i);
            Function1 m1486a = AbstractC0424p.m1486a();
            c51 c51Var = new c51(i3);
            c51Var.f8455e = y16Var;
            VarHandle.storeStoreFence();
            lv2Var.m16304g(AbstractC0308b.m1007a(xu3.f42743d, m1486a, c51Var), 0.0f, ColorKt.getPrimary800(), gp0Var, 3072, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [gp0, yo0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [g4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final Unit FeedbackReportComposable$lambda$12$0$1(FeedbackReportUiState feedbackReportUiState, Function1 function1, yo0 yo0Var, int i) {
        int i2 = 0;
        ?? r14 = (gp0) yo0Var;
        if (r14.m11817V(i & 1, (i & 3) != 2)) {
            for (FeedbackReportTab feedbackReportTab : FeedbackReportTab.getEntries()) {
                boolean z = feedbackReportTab == feedbackReportUiState.getSelectedTab();
                boolean m11828d = r14.m11828d(feedbackReportTab.ordinal()) | r14.m11832f(function1);
                Function0 m11815Q = r14.m11815Q();
                if (m11828d || m11815Q == xo0.f42596a) {
                    m11815Q = new C2392g4(27);
                    m11815Q.f18749e = function1;
                    m11815Q.f18750i = feedbackReportTab;
                    VarHandle.storeStoreFence();
                    r14.m11851o0(m11815Q);
                }
                Function0 function0 = m11815Q;
                boolean canSwitchTab = feedbackReportUiState.getCanSwitchTab();
                ys1 ys1Var = new ys1(i2);
                ys1Var.f43695i = feedbackReportTab;
                ys1Var.f43694e = z;
                ys1Var.f43696v = feedbackReportUiState;
                VarHandle.storeStoreFence();
                x16.m20723b(z, function0, null, canSwitchTab, i13.m12497E(-1297703294, ys1Var, r14), 0L, 0L, r14, 24576);
            }
        } else {
            r14.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$12$0$1$0$0$0(Function1 function1, FeedbackReportTab feedbackReportTab) {
        function1.invoke(feedbackReportTab);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$12$0$1$0$1(FeedbackReportTab feedbackReportTab, boolean z, FeedbackReportUiState feedbackReportUiState, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, feedbackReportTab.getTitleRes()), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), tabLabelColor(z, feedbackReportUiState.getCanSwitchTab()), 0L, z ? b22.f7394N : b22.f7392L, null, 0L, 0L, null, 16777210), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$13(FeedbackReportUiState feedbackReportUiState, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, int i2, yo0 yo0Var, int i3) {
        FeedbackReportComposable(feedbackReportUiState, function1, function12, function13, function14, function0, function02, function03, function04, function05, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$2$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportComposable$lambda$3$0(RequestType requestType) {
        requestType.getClass();
        return Unit.f27308a;
    }

    private static final long FeedbackReportComposable$lambda$9(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void FeedbackReportPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1987348225);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ShareFeedback, null, null, null, null, false, null, false, 254, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(6);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(3);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportProbingAttachmentPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1806073823);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ShareFeedback, null, "Screenshot incoming.", null, null, true, null, false, 218, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(20);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(13);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportProbingAttachmentPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportProbingAttachmentPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportReadyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-541220332);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ShareFeedback, null, "Dictation accuracy is great, the bubble is a little small though.", null, null, false, null, false, 250, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(7);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(5);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportReadyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportReadyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void FeedbackReportScreen(FeedbackReportViewModel feedbackReportViewModel, String str, int i, Function0<Unit> function0, yo0 yo0Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        FeedbackReportViewModel feedbackReportViewModel2;
        gp0 gp0Var;
        gp0 gp0Var2;
        int i8;
        int i9;
        gp0 gp0Var3;
        int i10;
        Object obj;
        int i11;
        Object obj2;
        FeedbackReportViewModel feedbackReportViewModel3;
        boolean z;
        Object m11815Q;
        FeedbackReportViewModel feedbackReportViewModel4;
        boolean z2;
        Object m11815Q2;
        FeedbackReportViewModel feedbackReportViewModel5;
        int i12;
        int i13;
        FeedbackReportViewModel feedbackReportViewModel6 = feedbackReportViewModel;
        Function0<Unit> function02 = function0;
        str.getClass();
        function02.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(-2028566514);
        if ((i2 & 6) == 0) {
            if ((i3 & 1) == 0) {
                if ((i2 & 8) == 0 ? gp0Var4.m11832f(feedbackReportViewModel6) : gp0Var4.m11836h(feedbackReportViewModel6)) {
                    i13 = 4;
                    i4 = i13 | i2;
                }
            }
            i13 = 2;
            i4 = i13 | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var4.m11832f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                if (gp0Var4.m11828d(i5)) {
                    i12 = y13.f42929j;
                    i4 |= i12;
                }
            } else {
                i5 = i;
            }
            i12 = 128;
            i4 |= i12;
        } else {
            i5 = i;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var4.m11836h(function02) ? 2048 : 1024;
        }
        int i14 = 0;
        if (gp0Var4.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
            gp0Var4.m11823a0();
            if ((i2 & 1) == 0 || gp0Var4.m11801C()) {
                if ((i3 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var4);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(FeedbackReportViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                    gp0Var2 = gp0Var4;
                    i4 &= -15;
                    feedbackReportViewModel6 = (FeedbackReportViewModel) m18243A;
                } else {
                    gp0Var2 = gp0Var4;
                }
                if ((i3 & 4) != 0) {
                    i5 = FeedbackReportTab.ShareFeedback.ordinal();
                    i4 &= -897;
                }
                int i15 = i5;
                i8 = i4;
                i9 = i15;
                gp0Var3 = gp0Var2;
            } else {
                gp0Var4.m11820Y();
                if ((i3 & 1) != 0) {
                    i4 &= -15;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
                int i16 = i5;
                i8 = i4;
                i9 = i16;
                gp0Var3 = gp0Var4;
            }
            gp0Var3.m11856r();
            OwnAppBubblePolicyKt.AllowOwnAppBubble(gp0Var3, 0);
            uy3 m1665b = AbstractC0498a.m1665b(feedbackReportViewModel6.getUiState(), gp0Var3, 0);
            Context context = (Context) gp0Var3.m11840j(AbstractC0415g.f4837b);
            uy3 m989k = AbstractC0302h.m989k(function02, gp0Var3);
            C3226k8 c3226k8 = new C3226k8(i14);
            int i17 = (i8 & 14) ^ 6;
            boolean z3 = (i17 > 4 && gp0Var3.m11836h(feedbackReportViewModel6)) || (i8 & 6) == 4;
            Object m11815Q3 = gp0Var3.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj3 = m11815Q3;
            if (z3 || m11815Q3 == tf6Var) {
                C0629b0 c0629b0 = new C0629b0(25);
                c0629b0.f7349e = feedbackReportViewModel6;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c0629b0);
                obj3 = c0629b0;
            }
            xk3 m20327y = vy4.m20327y(c3226k8, (Function1) obj3, gp0Var3, 0);
            Integer valueOf = Integer.valueOf(i9);
            boolean z4 = ((((i8 & 896) ^ 384) > 256 && gp0Var3.m11828d(i9)) || (i8 & 384) == 256) | ((i17 > 4 && gp0Var3.m11836h(feedbackReportViewModel6)) || (i8 & 6) == 4);
            Object m11815Q4 = gp0Var3.m11815Q();
            if (z4 || m11815Q4 == tf6Var) {
                m11815Q4 = new FeedbackReportScreenKt$FeedbackReportScreen$1$1(feedbackReportViewModel6, i9, null);
                gp0Var3.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var3, valueOf, (Function2) m11815Q4);
            Unit unit = Unit.f27308a;
            boolean m11832f = ((i17 > 4 && gp0Var3.m11836h(feedbackReportViewModel6)) || (i8 & 6) == 4) | gp0Var3.m11832f(m989k);
            Object m11815Q5 = gp0Var3.m11815Q();
            if (m11832f || m11815Q5 == tf6Var) {
                m11815Q5 = new FeedbackReportScreenKt$FeedbackReportScreen$2$1(feedbackReportViewModel6, m989k, null);
                gp0Var3.m11851o0(m11815Q5);
            }
            tj1.m19490d(gp0Var3, unit, (Function2) m11815Q5);
            boolean m11836h = gp0Var3.m11836h(context) | ((i17 > 4 && gp0Var3.m11836h(feedbackReportViewModel6)) || (i8 & 6) == 4);
            Object m11815Q6 = gp0Var3.m11815Q();
            if (m11836h || m11815Q6 == tf6Var) {
                m11815Q6 = new FeedbackReportScreenKt$FeedbackReportScreen$3$1(feedbackReportViewModel6, context, null);
                gp0Var3.m11851o0(m11815Q6);
            }
            tj1.m19490d(gp0Var3, unit, (Function2) m11815Q6);
            boolean m11832f2 = gp0Var3.m11832f(m20327y);
            Object m11815Q7 = gp0Var3.m11815Q();
            Object obj4 = m11815Q7;
            if (m11832f2 || m11815Q7 == tf6Var) {
                dt1 dt1Var = new dt1(0);
                dt1Var.f16268e = m20327y;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(dt1Var);
                obj4 = dt1Var;
            }
            Function0 function03 = (Function0) obj4;
            int i18 = i8 & 112;
            boolean z5 = ((i17 > 4 && gp0Var3.m11832f(feedbackReportViewModel6)) || (i8 & 6) == 4) | (i18 == 32);
            Object m11815Q8 = gp0Var3.m11815Q();
            if (z5 || m11815Q8 == tf6Var) {
                i10 = 0;
                et1 et1Var = new et1(i10);
                et1Var.f17341e = feedbackReportViewModel6;
                et1Var.f17342i = str;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(et1Var);
                obj = et1Var;
            } else {
                i10 = 0;
                obj = m11815Q8;
            }
            Function0 function04 = (Function0) obj;
            int i19 = (i18 == 32 ? 1 : i10) | (((i17 <= 4 || !gp0Var3.m11832f(feedbackReportViewModel6)) && (i8 & 6) != 4) ? i10 : 1);
            Object m11815Q9 = gp0Var3.m11815Q();
            if (i19 != 0 || m11815Q9 == tf6Var) {
                i11 = 1;
                et1 et1Var2 = new et1(i11);
                et1Var2.f17341e = feedbackReportViewModel6;
                et1Var2.f17342i = str;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(et1Var2);
                obj2 = et1Var2;
            } else {
                i11 = 1;
                obj2 = m11815Q9;
            }
            Function0 function05 = (Function0) obj2;
            FeedbackReportUiState FeedbackReportScreen$lambda$0 = FeedbackReportScreen$lambda$0(m1665b);
            int i20 = ((i17 <= 4 || !gp0Var3.m11836h(feedbackReportViewModel6)) && (i8 & 6) != 4) ? i10 : i11;
            Object m11815Q10 = gp0Var3.m11815Q();
            if (i20 != 0 || m11815Q10 == tf6Var) {
                m11815Q10 = new FeedbackReportScreenKt$FeedbackReportScreen$4$1(1, feedbackReportViewModel6, FeedbackReportViewModel.class, "setSelectedTab", "setSelectedTab(Lcom/wispr/ui/feedbackreport/FeedbackReportTab;)V", 0);
                gp0Var3.m11851o0(m11815Q10);
            }
            Function1 function1 = (Function1) ((vz2) m11815Q10);
            int i21 = ((i17 <= 4 || !gp0Var3.m11836h(feedbackReportViewModel6)) && (i8 & 6) != 4) ? 0 : i11;
            Object m11815Q11 = gp0Var3.m11815Q();
            if (i21 != 0 || m11815Q11 == tf6Var) {
                m11815Q11 = new FeedbackReportScreenKt$FeedbackReportScreen$5$1(1, feedbackReportViewModel6, FeedbackReportViewModel.class, "setReportText", "setReportText(Ljava/lang/String;)V", 0);
                gp0Var3.m11851o0(m11815Q11);
            }
            Function1 function12 = (Function1) ((vz2) m11815Q11);
            boolean z6 = (i17 > 4 && gp0Var3.m11836h(feedbackReportViewModel6)) || (i8 & 6) == 4;
            Object m11815Q12 = gp0Var3.m11815Q();
            if (z6 || m11815Q12 == tf6Var) {
                m11815Q12 = new FeedbackReportScreenKt$FeedbackReportScreen$6$1(1, feedbackReportViewModel6, FeedbackReportViewModel.class, "setFeedbackText", "setFeedbackText(Ljava/lang/String;)V", 0);
                gp0Var3.m11851o0(m11815Q12);
            }
            Function1 function13 = (Function1) ((vz2) m11815Q12);
            if (i17 <= 4 || !gp0Var3.m11836h(feedbackReportViewModel6)) {
                feedbackReportViewModel3 = feedbackReportViewModel6;
                if ((i8 & 6) != 4) {
                    z = false;
                    m11815Q = gp0Var3.m11815Q();
                    if (!z || m11815Q == tf6Var) {
                        m11815Q = new FeedbackReportScreenKt$FeedbackReportScreen$7$1(1, feedbackReportViewModel3, FeedbackReportViewModel.class, "setSelectedRequestType", "setSelectedRequestType(Lcom/wispr/ui/feedbackreport/RequestType;)V", 0);
                        feedbackReportViewModel4 = feedbackReportViewModel3;
                        gp0Var3.m11851o0(m11815Q);
                    } else {
                        feedbackReportViewModel4 = feedbackReportViewModel3;
                    }
                    Function1 function14 = (Function1) ((vz2) m11815Q);
                    int i22 = i9;
                    z2 = (i17 <= 4 && gp0Var3.m11836h(feedbackReportViewModel4)) || (i8 & 6) == 4;
                    m11815Q2 = gp0Var3.m11815Q();
                    if (!z2 || m11815Q2 == tf6Var) {
                        feedbackReportViewModel5 = feedbackReportViewModel4;
                        m11815Q2 = new FeedbackReportScreenKt$FeedbackReportScreen$8$1(0, feedbackReportViewModel5, FeedbackReportViewModel.class, "onRemoveAttachment", "onRemoveAttachment()V", 0);
                        gp0Var3.m11851o0(m11815Q2);
                    } else {
                        feedbackReportViewModel5 = feedbackReportViewModel4;
                    }
                    i7 = 0;
                    function02 = function0;
                    FeedbackReportComposable(FeedbackReportScreen$lambda$0, function1, function12, function13, function14, function02, function04, function05, function03, (Function0) ((vz2) m11815Q2), gp0Var3, 458752 & (i8 << 6), 0);
                    i5 = i22;
                    i6 = i3;
                    feedbackReportViewModel2 = feedbackReportViewModel5;
                    gp0Var = gp0Var3;
                }
            } else {
                feedbackReportViewModel3 = feedbackReportViewModel6;
            }
            z = true;
            m11815Q = gp0Var3.m11815Q();
            if (z) {
            }
            m11815Q = new FeedbackReportScreenKt$FeedbackReportScreen$7$1(1, feedbackReportViewModel3, FeedbackReportViewModel.class, "setSelectedRequestType", "setSelectedRequestType(Lcom/wispr/ui/feedbackreport/RequestType;)V", 0);
            feedbackReportViewModel4 = feedbackReportViewModel3;
            gp0Var3.m11851o0(m11815Q);
            Function1 function142 = (Function1) ((vz2) m11815Q);
            int i222 = i9;
            if (i17 <= 4) {
            }
            m11815Q2 = gp0Var3.m11815Q();
            if (z2) {
            }
            feedbackReportViewModel5 = feedbackReportViewModel4;
            m11815Q2 = new FeedbackReportScreenKt$FeedbackReportScreen$8$1(0, feedbackReportViewModel5, FeedbackReportViewModel.class, "onRemoveAttachment", "onRemoveAttachment()V", 0);
            gp0Var3.m11851o0(m11815Q2);
            i7 = 0;
            function02 = function0;
            FeedbackReportComposable(FeedbackReportScreen$lambda$0, function1, function12, function13, function142, function02, function04, function05, function03, (Function0) ((vz2) m11815Q2), gp0Var3, 458752 & (i8 << 6), 0);
            i5 = i222;
            i6 = i3;
            feedbackReportViewModel2 = feedbackReportViewModel5;
            gp0Var = gp0Var3;
        } else {
            i6 = i3;
            i7 = 0;
            gp0Var4.m11820Y();
            feedbackReportViewModel2 = feedbackReportViewModel;
            gp0Var = gp0Var4;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ft1 ft1Var = new ft1(i7);
            ft1Var.f18424A = feedbackReportViewModel2;
            ft1Var.f18427e = str;
            ft1Var.f18428i = i5;
            ft1Var.f18425B = function02;
            ft1Var.f18429v = i2;
            ft1Var.f18430w = i6;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ft1Var;
        }
    }

    private static final FeedbackReportUiState FeedbackReportScreen$lambda$0(zt5 zt5Var) {
        return (FeedbackReportUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> FeedbackReportScreen$lambda$1(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportScreen$lambda$14(FeedbackReportViewModel feedbackReportViewModel, String str, int i, Function0 function0, int i2, int i3, yo0 yo0Var, int i4) {
        FeedbackReportScreen(feedbackReportViewModel, str, i, function0, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportScreen$lambda$2$0(FeedbackReportViewModel feedbackReportViewModel, Uri uri) {
        if (uri != null) {
            feedbackReportViewModel.onAttachmentPicked(uri);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportScreen$lambda$6$0(xk3 xk3Var) {
        MediaStore.getPickImagesMaxLimit();
        MediaStore.getPickImagesMaxLimit();
        ok4 ok4Var = new ok4();
        ok4Var.f33522a = C2433h8.f20254a;
        MediaStore.getPickImagesMaxLimit();
        ok4Var.f33522a = C2470i8.f21311a;
        xk3Var.mo11991a(ok4Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportScreen$lambda$7$0(FeedbackReportViewModel feedbackReportViewModel, String str) {
        feedbackReportViewModel.sendFeedback(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportScreen$lambda$8$0(FeedbackReportViewModel feedbackReportViewModel, String str) {
        feedbackReportViewModel.reportIssue(str);
        return Unit.f27308a;
    }

    private static final void FeedbackReportSendingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1404291275);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportTab feedbackReportTab = FeedbackReportTab.ShareFeedback;
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(feedbackReportTab, null, "Dictation accuracy is great, the bubble is a little small though.", null, null, false, feedbackReportTab, true, 58, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(13);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(6);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportSendingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportSendingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportSendingPreviousFeedbackPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(551210887);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportTab feedbackReportTab = FeedbackReportTab.ShareFeedback;
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(feedbackReportTab, null, null, null, null, false, feedbackReportTab, false, 190, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(19);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(12);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportSendingPreviousFeedbackPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportSendingPreviousFeedbackPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportSendingPreviousReportPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(458464502);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportTab feedbackReportTab = FeedbackReportTab.ReportIssue;
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(feedbackReportTab, null, null, null, null, false, feedbackReportTab, false, 190, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(18);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(11);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportSendingPreviousReportPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportSendingPreviousReportPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportUsableWhileIssueReportSendsPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2133242776);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ShareFeedback, null, null, null, null, false, FeedbackReportTab.ReportIssue, false, 190, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(17);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(10);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportUsableWhileIssueReportSendsPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportUsableWhileIssueReportSendsPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FeedbackReportWithAttachmentPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1061792808);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportTab feedbackReportTab = FeedbackReportTab.ShareFeedback;
            Uri parse = Uri.parse("content://media/external/images/media/1");
            parse.getClass();
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(feedbackReportTab, null, "Screenshot attached.", null, new SupportAttachment(parse, "image/png"), false, null, false, 234, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(16);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196608, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(9);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackReportWithAttachmentPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackReportWithAttachmentPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void FeedbackTextField(String str, boolean z, int i, Function1<? super String, Unit> function1, av3 av3Var, yo0 yo0Var, int i2, int i3) {
        int i4;
        av3 av3Var2;
        Function1<? super String, Unit> function12;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1095055664);
        if ((i2 & 6) == 0) {
            i4 = (gp0Var.m11832f(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11828d(i) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11836h(function1) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            av3Var2 = av3Var;
            i4 |= gp0Var.m11832f(av3Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
                function12 = function1;
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18208R = qa7.m18208R(m626e, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22712getMediumD9Ej5fM());
                c86 defaultTextStyle = TypeKt.getDefaultTextStyle();
                bt1 bt1Var = new bt1();
                bt1Var.f8168d = str;
                bt1Var.f8169e = i;
                VarHandle.storeStoreFence();
                function12 = function1;
                q00.m18093c(str, function12, m18208R, z, defaultTextStyle, null, null, false, 0, 0, null, null, null, null, i13.m12497E(-1588170707, bt1Var, gp0Var), gp0Var, (i4 & 14) | ((i4 >> 6) & 112) | ((i4 << 6) & 7168), 196608, 32720);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                ct1 ct1Var = new ct1(0);
                ct1Var.f15349v = str;
                ct1Var.f15348i = z;
                ct1Var.f15350w = i;
                ct1Var.f15345L = function12;
                ct1Var.f15347e = av3Var2;
                ct1Var.f15343A = i2;
                ct1Var.f15344B = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = ct1Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextField$lambda$0(String str, int i, Function2 function2, yo0 yo0Var, int i2) {
        int i3;
        gp0 gp0Var;
        function2.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11836h(function2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (str.length() == 0) {
                gp0Var2.m11831e0(166256363);
                h76.m12055d(xe4.m20884w(gp0Var2, i), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFadedDefaultTextStyle(), gp0Var2, 0, 0, 131070);
                gp0Var = gp0Var2;
                gp0Var.m11854q(false);
            } else {
                gp0Var = gp0Var2;
                gp0Var.m11831e0(166358229);
                gp0Var.m11854q(false);
            }
            function2.invoke(gp0Var, Integer.valueOf(i3 & 14));
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackTextField$lambda$1(String str, boolean z, int i, Function1 function1, av3 av3Var, int i2, int i3, yo0 yo0Var, int i4) {
        FeedbackTextField(str, z, i, function1, av3Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void ReportIssuePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1432811953);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ReportIssue, null, null, null, null, false, null, false, 254, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(8);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196614, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(4);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportIssuePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportIssuePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ReportIssueReadyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2103187772);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(FeedbackReportTab.ReportIssue, "The app stopped inserting text after I updated.", null, RequestType.Billing, null, false, null, false, 244, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(14);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196608, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(7);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportIssueReadyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportIssueReadyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ReportIssueSendingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-702832261);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FeedbackReportTab feedbackReportTab = FeedbackReportTab.ReportIssue;
            FeedbackReportUiState feedbackReportUiState = new FeedbackReportUiState(feedbackReportTab, "The app stopped inserting text after I updated.", null, RequestType.Issue, null, false, feedbackReportTab, true, 52, null);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new fn1(15);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackReportComposable(feedbackReportUiState, null, null, null, null, (Function0) m11815Q, null, null, null, null, gp0Var, 196608, 990);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(8);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReportIssueSendingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ReportIssueSendingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RequestTypeDropdown(RequestType requestType, boolean z, Function1<? super RequestType, Unit> function1, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        RequestType requestType2;
        gp0 gp0Var;
        t05 m11860u;
        boolean z2;
        String m20884w;
        boolean z3 = z;
        Function1<? super RequestType, Unit> function12 = function1;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(847565733);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11828d(requestType == null ? -1 : requestType.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11834g(z3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function12) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? 2048 : 1024;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                requestType2 = requestType;
                gp0Var2.m11820Y();
                gp0Var = gp0Var2;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (m11815Q == tf6Var) {
                    m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var2.m11851o0(m11815Q);
                }
                uy3 uy3Var = (uy3) m11815Q;
                Object m11815Q2 = gp0Var2.m11815Q();
                if (m11815Q2 == tf6Var) {
                    m11815Q2 = new tg4(0);
                    gp0Var2.m11851o0(m11815Q2);
                }
                zx3 zx3Var = (zx3) m11815Q2;
                Boolean valueOf = Boolean.valueOf(z3);
                boolean z4 = (i3 & 112) == 32;
                Object m11815Q3 = gp0Var2.m11815Q();
                if (z4 || m11815Q3 == tf6Var) {
                    m11815Q3 = new FeedbackReportScreenKt$RequestTypeDropdown$1$1(uy3Var, z3, null);
                    gp0Var2.m11851o0(m11815Q3);
                }
                tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q3);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, av3Var3);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function0);
                } else {
                    gp0Var2.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var2, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var2, m11844l, function22);
                Integer valueOf2 = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var2, valueOf2, function23);
                Function1 function13 = C0370d.f4416k;
                ha4.m12126w(gp0Var2, function13);
                av3 av3Var4 = av3Var3;
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var2, m1010d, function24);
                av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getButtonComponentHeight());
                DpSize dpSize = DpSize.INSTANCE;
                av3 m17278w = nx3.m17278w(t40.m19341j(m628g, dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getM3Gray(), ThemeKt.getDefaultRoundedCornerShape()), ThemeKt.getDefaultRoundedCornerShape());
                Object m11815Q4 = gp0Var2.m11815Q();
                Object obj = m11815Q4;
                if (m11815Q4 == tf6Var) {
                    C3186j6 c3186j6 = new C3186j6(17);
                    c3186j6.f25429e = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c3186j6);
                    obj = c3186j6;
                }
                Function0 function02 = (Function0) obj;
                z3 = z;
                av3 m482d = AbstractC0074e.m482d(m17278w, z3, null, null, function02, 14);
                Object m11815Q5 = gp0Var2.m11815Q();
                Object obj2 = m11815Q5;
                if (m11815Q5 == tf6Var) {
                    vs1 vs1Var = new vs1(0);
                    vs1Var.f40645e = zx3Var;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(vs1Var);
                    obj2 = vs1Var;
                }
                av3 m18209S = qa7.m18209S(zx6.m21707M(m482d, (Function1) obj2), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var2, 48);
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18209S);
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function0);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m16404a, function2);
                ha4.m12129z(gp0Var2, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function13);
                ha4.m12129z(gp0Var2, m1010d2, function24);
                if (requestType == null) {
                    gp0Var2.m11831e0(1161298243);
                    z2 = false;
                    gp0Var2.m11854q(false);
                    m20884w = null;
                } else {
                    z2 = false;
                    gp0Var2.m11831e0(1161298244);
                    m20884w = xe4.m20884w(gp0Var2, requestType.getTitleRes());
                    gp0Var2.m11854q(false);
                }
                if (m20884w == null) {
                    gp0Var2.m11831e0(453105141);
                    m20884w = xe4.m20884w(gp0Var2, C1966R.string.feedback_request_type_placeholder);
                } else {
                    gp0Var2.m11831e0(453102878);
                }
                gp0Var2.m11854q(z2);
                int i5 = 1;
                int i6 = 16;
                h76.m12055d(m20884w, new v63(1.0f, true), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), !z3 ? ColorKt.getNeutral400() : requestType != null ? ColorKt.getNeutral900() : ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var2, 0, 0, 131068);
                ll2 ll2Var = re0.f36432m;
                if (ll2Var == null) {
                    kl2 kl2Var = new kl2("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    EmptyList emptyList = um6.f39695a;
                    pq5 pq5Var = new pq5(wk0.f41509b);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new th4(7.0f, 10.0f));
                    arrayList.add(new ai4(5.0f, 5.0f));
                    arrayList.add(new ai4(5.0f, -5.0f));
                    arrayList.add(ph4.f34631c);
                    kl2Var.m14700a(arrayList, 0, "", pq5Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                    ll2Var = kl2Var.m14701d();
                    re0.f36432m = ll2Var;
                }
                qj2.m18300a(ll2Var, null, null, z3 ? ColorKt.getNeutral900() : ColorKt.getNeutral400(), gp0Var2, 48, 4);
                gp0Var2.m11854q(true);
                boolean RequestTypeDropdown$lambda$1 = RequestTypeDropdown$lambda$1(uy3Var);
                long j = wk0.f41513f;
                av3 m19341j = t40.m19341j(AbstractC0119b.m640s(xu3Var, bf1.m2458b(((c81) gp0Var2.m11840j(AbstractC0421m.f4870h)).mo563b0(RequestTypeDropdown$lambda$4(zx3Var))).f7694d), dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getM3Gray(), ThemeKt.getDefaultRoundedCornerShape());
                Object m11815Q6 = gp0Var2.m11815Q();
                Object obj3 = m11815Q6;
                if (m11815Q6 == tf6Var) {
                    C3186j6 c3186j62 = new C3186j6(i6);
                    c3186j62.f25429e = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c3186j62);
                    obj3 = c3186j62;
                }
                Function0 function03 = (Function0) obj3;
                f20 f20Var = new f20(i5);
                function12 = function1;
                f20Var.f17640e = function12;
                f20Var.f17641i = uy3Var;
                requestType2 = requestType;
                f20Var.f17642v = requestType2;
                VarHandle.storeStoreFence();
                AbstractC3715te.m19403a(RequestTypeDropdown$lambda$1, function03, m19341j, 0L, null, null, null, j, 0.0f, i13.m12497E(-1312715302, f20Var, gp0Var2), gp0Var2, 12582960);
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11854q(true);
                av3Var2 = av3Var4;
                gp0Var = gp0Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2394g6 c2394g6 = new C2394g6(3);
                c2394g6.f18808A = requestType2;
                c2394g6.f18812i = z3;
                c2394g6.f18809B = function12;
                c2394g6.f18811e = av3Var2;
                c2394g6.f18813v = i;
                c2394g6.f18814w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2394g6;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final boolean RequestTypeDropdown$lambda$1(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RequestTypeDropdown$lambda$2(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final int RequestTypeDropdown$lambda$4(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void RequestTypeDropdown$lambda$5(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$0$0(uy3 uy3Var) {
        RequestTypeDropdown$lambda$2(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$1$0(zx3 zx3Var, t53 t53Var) {
        t53Var.getClass();
        RequestTypeDropdown$lambda$5(zx3Var, (int) (t53Var.mo1234m() >> 32));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$4$0(uy3 uy3Var) {
        RequestTypeDropdown$lambda$2(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [gp0, yo0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [f4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static final Unit RequestTypeDropdown$lambda$7$5(Function1 function1, uy3 uy3Var, RequestType requestType, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        ?? r10 = (gp0) yo0Var;
        if (r10.m11817V(i & 1, (i & 17) != 16)) {
            for (RequestType requestType2 : RequestType.getEntries()) {
                C3829we c3829we = new C3829we(9);
                c3829we.f41383e = requestType2;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(478416828, c3829we, r10);
                boolean m11832f = r10.m11832f(function1) | r10.m11828d(requestType2.ordinal());
                Function0 m11815Q = r10.m11815Q();
                if (m11832f || m11815Q == xo0.f42596a) {
                    m11815Q = new C2303f4(15);
                    m11815Q.f17708i = function1;
                    m11815Q.f17709v = requestType2;
                    m11815Q.f17707e = uy3Var;
                    VarHandle.storeStoreFence();
                    r10.m11851o0(m11815Q);
                }
                Function0 function0 = m11815Q;
                C3224k6 c3224k6 = new C3224k6(17);
                c3224k6.f26696e = requestType2;
                c3224k6.f26697i = requestType;
                VarHandle.storeStoreFence();
                AbstractC3715te.m19404b(m12497E, function0, null, null, i13.m12497E(245781952, c3224k6, r10), false, null, null, r10, 24582, 492);
            }
        } else {
            r10.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$5$0$0(RequestType requestType, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, requestType.getTitleRes()), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$5$0$1$0(Function1 function1, RequestType requestType, uy3 uy3Var) {
        function1.invoke(requestType);
        RequestTypeDropdown$lambda$2(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$7$5$0$2(RequestType requestType, RequestType requestType2, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            vr0.m20215b(requestType == requestType2, null, null, false, re0.m18673l(ColorKt.getPrimary800(), ColorKt.getNeutral400(), wk0.f41513f, wk0.m20551c(0.38f, ColorKt.getPrimary800()), wk0.m20551c(0.38f, ColorKt.getNeutral400()), gp0Var), gp0Var, 48, 44);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestTypeDropdown$lambda$8(RequestType requestType, boolean z, Function1 function1, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        RequestTypeDropdown(requestType, z, function1, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int messageRes(AttachmentError attachmentError) {
        int i = WhenMappings.$EnumSwitchMapping$1[attachmentError.ordinal()];
        if (i == 1) {
            return C1966R.string.feedback_attachment_unsupported_format;
        }
        if (i == 2) {
            return C1966R.string.feedback_attachment_too_large;
        }
        if (i == 3) {
            return C1966R.string.feedback_attachment_unreadable;
        }
        ra0.m18540d();
        return 0;
    }

    private static final int previousSendingRes(FeedbackReportTab feedbackReportTab) {
        int i = feedbackReportTab == null ? -1 : WhenMappings.$EnumSwitchMapping$0[feedbackReportTab.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return C1966R.string.feedback_previous_sending_report;
            }
            if (i != 2) {
                ra0.m18540d();
                return 0;
            }
        }
        return C1966R.string.feedback_previous_sending_feedback;
    }

    private static final long tabLabelColor(boolean z, boolean z2) {
        return !z2 ? ColorKt.getNeutral400() : z ? ColorKt.getNeutral900() : ColorKt.getNeutral500();
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportTab.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0017\b\u0002\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "", "titleRes", "", "Landroidx/annotation/StringRes;", "<init>", "(Ljava/lang/String;II)V", "getTitleRes", "()I", "ReportIssue", "ShareFeedback", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FeedbackReportTab {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ FeedbackReportTab[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final FeedbackReportTab ReportIssue = new FeedbackReportTab("ReportIssue", 0, C1966R.string.feedback_tab_report_issue);
    public static final FeedbackReportTab ShareFeedback = new FeedbackReportTab("ShareFeedback", 1, C1966R.string.feedback_tab_share_feedback);
    private final int titleRes;

    private static final /* synthetic */ FeedbackReportTab[] $values() {
        return new FeedbackReportTab[]{ReportIssue, ShareFeedback};
    }

    static {
        FeedbackReportTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private FeedbackReportTab(String str, int i, int i2) {
        this.titleRes = i2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static FeedbackReportTab valueOf(String str) {
        return (FeedbackReportTab) Enum.valueOf(FeedbackReportTab.class, str);
    }

    public static FeedbackReportTab[] values() {
        return (FeedbackReportTab[]) $VALUES.clone();
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/FeedbackReportTab$Companion;", "", "<init>", "()V", "fromOrdinal", "Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "ordinal", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FeedbackReportTab fromOrdinal(int ordinal) {
            qm1 entries = FeedbackReportTab.getEntries();
            return (FeedbackReportTab) ((ordinal < 0 || ordinal >= entries.size()) ? FeedbackReportTab.ShareFeedback : entries.get(ordinal));
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportUiState.java =====
package com.wispr.p010ui.feedbackreport;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.support.submission.SupportAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.ra0;
import p000.xp5;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J_\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0014\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b \u0010\u001aR\u0011\u0010!\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001aR\u0011\u0010\"\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001aÊ\u0001\u0002\b3¨\u00062"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/FeedbackReportUiState;", "", "selectedTab", "Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "reportText", "", "feedbackText", "selectedRequestType", "Lcom/wispr/ui/feedbackreport/RequestType;", "attachment", "Lcom/wispr/support/submission/SupportAttachment;", "isAttachmentLoading", "", "sendingTab", "startedHere", "<init>", "(Lcom/wispr/ui/feedbackreport/FeedbackReportTab;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/feedbackreport/RequestType;Lcom/wispr/support/submission/SupportAttachment;ZLcom/wispr/ui/feedbackreport/FeedbackReportTab;Z)V", "getSelectedTab", "()Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "getReportText", "()Ljava/lang/String;", "getFeedbackText", "getSelectedRequestType", "()Lcom/wispr/ui/feedbackreport/RequestType;", "getAttachment", "()Lcom/wispr/support/submission/SupportAttachment;", "()Z", "getSendingTab", "getStartedHere", "isSending", "isBusy", "canSwitchTab", "getCanSwitchTab", "isSendingPreviousSubmission", "canSend", "getCanSend", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FeedbackReportUiState {
    public static final int $stable = 0;
    private final SupportAttachment attachment;
    private final String feedbackText;
    private final boolean isAttachmentLoading;
    private final String reportText;
    private final RequestType selectedRequestType;
    private final FeedbackReportTab selectedTab;
    private final FeedbackReportTab sendingTab;
    private final boolean startedHere;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeedbackReportTab.values().length];
            try {
                iArr[FeedbackReportTab.ReportIssue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackReportTab.ShareFeedback.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ FeedbackReportUiState(com.wispr.p010ui.feedbackreport.FeedbackReportTab r3, java.lang.String r4, java.lang.String r5, com.wispr.p010ui.feedbackreport.RequestType r6, com.wispr.support.submission.SupportAttachment r7, boolean r8, com.wispr.p010ui.feedbackreport.FeedbackReportTab r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r2 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            com.wispr.ui.feedbackreport.FeedbackReportTab r3 = com.wispr.p010ui.feedbackreport.FeedbackReportTab.ShareFeedback
        L6:
            r12 = r11 & 2
            java.lang.String r0 = ""
            if (r12 == 0) goto Ld
            r4 = r0
        Ld:
            r12 = r11 & 4
            if (r12 == 0) goto L12
            r5 = r0
        L12:
            r12 = r11 & 8
            r0 = 0
            if (r12 == 0) goto L18
            r6 = r0
        L18:
            r12 = r11 & 16
            if (r12 == 0) goto L1d
            r7 = r0
        L1d:
            r12 = r11 & 32
            r1 = 0
            if (r12 == 0) goto L23
            r8 = r1
        L23:
            r12 = r11 & 64
            if (r12 == 0) goto L28
            r9 = r0
        L28:
            r11 = r11 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L36
            r12 = r1
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            goto L3f
        L36:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
        L3f:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.p010ui.feedbackreport.FeedbackReportUiState.<init>(com.wispr.ui.feedbackreport.FeedbackReportTab, java.lang.String, java.lang.String, com.wispr.ui.feedbackreport.RequestType, com.wispr.support.submission.SupportAttachment, boolean, com.wispr.ui.feedbackreport.FeedbackReportTab, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ FeedbackReportUiState copy$default(FeedbackReportUiState feedbackReportUiState, FeedbackReportTab feedbackReportTab, String str, String str2, RequestType requestType, SupportAttachment supportAttachment, boolean z, FeedbackReportTab feedbackReportTab2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            feedbackReportTab = feedbackReportUiState.selectedTab;
        }
        if ((i & 2) != 0) {
            str = feedbackReportUiState.reportText;
        }
        if ((i & 4) != 0) {
            str2 = feedbackReportUiState.feedbackText;
        }
        if ((i & 8) != 0) {
            requestType = feedbackReportUiState.selectedRequestType;
        }
        if ((i & 16) != 0) {
            supportAttachment = feedbackReportUiState.attachment;
        }
        if ((i & 32) != 0) {
            z = feedbackReportUiState.isAttachmentLoading;
        }
        if ((i & 64) != 0) {
            feedbackReportTab2 = feedbackReportUiState.sendingTab;
        }
        if ((i & 128) != 0) {
            z2 = feedbackReportUiState.startedHere;
        }
        FeedbackReportTab feedbackReportTab3 = feedbackReportTab2;
        boolean z3 = z2;
        SupportAttachment supportAttachment2 = supportAttachment;
        boolean z4 = z;
        return feedbackReportUiState.copy(feedbackReportTab, str, str2, requestType, supportAttachment2, z4, feedbackReportTab3, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final FeedbackReportTab getSelectedTab() {
        return this.selectedTab;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReportText() {
        return this.reportText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    /* renamed from: component4, reason: from getter */
    public final RequestType getSelectedRequestType() {
        return this.selectedRequestType;
    }

    /* renamed from: component5, reason: from getter */
    public final SupportAttachment getAttachment() {
        return this.attachment;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsAttachmentLoading() {
        return this.isAttachmentLoading;
    }

    /* renamed from: component7, reason: from getter */
    public final FeedbackReportTab getSendingTab() {
        return this.sendingTab;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getStartedHere() {
        return this.startedHere;
    }

    public final FeedbackReportUiState copy(FeedbackReportTab selectedTab, String reportText, String feedbackText, RequestType selectedRequestType, SupportAttachment attachment, boolean isAttachmentLoading, FeedbackReportTab sendingTab, boolean startedHere) {
        selectedTab.getClass();
        reportText.getClass();
        feedbackText.getClass();
        return new FeedbackReportUiState(selectedTab, reportText, feedbackText, selectedRequestType, attachment, isAttachmentLoading, sendingTab, startedHere);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackReportUiState)) {
            return false;
        }
        FeedbackReportUiState feedbackReportUiState = (FeedbackReportUiState) other;
        return this.selectedTab == feedbackReportUiState.selectedTab && Intrinsics.m14858c(this.reportText, feedbackReportUiState.reportText) && Intrinsics.m14858c(this.feedbackText, feedbackReportUiState.feedbackText) && this.selectedRequestType == feedbackReportUiState.selectedRequestType && Intrinsics.m14858c(this.attachment, feedbackReportUiState.attachment) && this.isAttachmentLoading == feedbackReportUiState.isAttachmentLoading && this.sendingTab == feedbackReportUiState.sendingTab && this.startedHere == feedbackReportUiState.startedHere;
    }

    public final SupportAttachment getAttachment() {
        return this.attachment;
    }

    public final boolean getCanSend() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.selectedTab.ordinal()];
        if (i == 1) {
            return (this.selectedRequestType == null || StringsKt.m15169N(this.reportText)) ? false : true;
        }
        if (i == 2) {
            return !StringsKt.m15169N(this.feedbackText);
        }
        ra0.m18540d();
        return false;
    }

    public final boolean getCanSwitchTab() {
        if (this.isAttachmentLoading) {
            return false;
        }
        return (isSending() && this.startedHere) ? false : true;
    }

    public final String getFeedbackText() {
        return this.feedbackText;
    }

    public final String getReportText() {
        return this.reportText;
    }

    public final RequestType getSelectedRequestType() {
        return this.selectedRequestType;
    }

    public final FeedbackReportTab getSelectedTab() {
        return this.selectedTab;
    }

    public final FeedbackReportTab getSendingTab() {
        return this.sendingTab;
    }

    public final boolean getStartedHere() {
        return this.startedHere;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(xp5.m20974f(this.selectedTab.hashCode() * 31, this.reportText, 31), this.feedbackText, 31);
        RequestType requestType = this.selectedRequestType;
        int hashCode = (m20974f + (requestType == null ? 0 : requestType.hashCode())) * 31;
        SupportAttachment supportAttachment = this.attachment;
        int m20973e = xp5.m20973e((hashCode + (supportAttachment == null ? 0 : supportAttachment.hashCode())) * 31, 31, this.isAttachmentLoading);
        FeedbackReportTab feedbackReportTab = this.sendingTab;
        return Boolean.hashCode(this.startedHere) + ((m20973e + (feedbackReportTab != null ? feedbackReportTab.hashCode() : 0)) * 31);
    }

    public final boolean isAttachmentLoading() {
        return this.isAttachmentLoading;
    }

    public final boolean isBusy() {
        return isSending() || this.isAttachmentLoading;
    }

    public final boolean isSending() {
        FeedbackReportTab feedbackReportTab = this.sendingTab;
        if (feedbackReportTab != null) {
            return this.startedHere || feedbackReportTab == this.selectedTab;
        }
        return false;
    }

    public final boolean isSendingPreviousSubmission() {
        return isSending() && !this.startedHere;
    }

    public String toString() {
        return "FeedbackReportUiState(selectedTab=" + this.selectedTab + ", reportText=" + this.reportText + ", feedbackText=" + this.feedbackText + ", selectedRequestType=" + this.selectedRequestType + ", attachment=" + this.attachment + ", isAttachmentLoading=" + this.isAttachmentLoading + ", sendingTab=" + this.sendingTab + ", startedHere=" + this.startedHere + ")";
    }

    public FeedbackReportUiState(FeedbackReportTab feedbackReportTab, String str, String str2, RequestType requestType, SupportAttachment supportAttachment, boolean z, FeedbackReportTab feedbackReportTab2, boolean z2) {
        feedbackReportTab.getClass();
        str.getClass();
        str2.getClass();
        this.selectedTab = feedbackReportTab;
        this.reportText = str;
        this.feedbackText = str2;
        this.selectedRequestType = requestType;
        this.attachment = supportAttachment;
        this.isAttachmentLoading = z;
        this.sendingTab = feedbackReportTab2;
        this.startedHere = z2;
    }

    public FeedbackReportUiState() {
        this(null, null, null, null, null, false, null, false, ColorExtractionConstants.COLOR_COMPONENT_MASK, null);
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel$onAttachmentPicked$1.java =====
package com.wispr.p010ui.feedbackreport;

import android.net.Uri;
import com.wispr.support.submission.AttachmentProbe;
import com.wispr.support.submission.SupportAttachmentReader;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportViewModel$onAttachmentPicked$1", m19201f = "FeedbackReportViewModel.kt", m19202l = {145}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportViewModel$onAttachmentPicked$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14177d;

    /* renamed from: e */
    public /* synthetic */ Object f14178e;

    /* renamed from: i */
    public final /* synthetic */ FeedbackReportViewModel f14179i;

    /* renamed from: v */
    public final /* synthetic */ Uri f14180v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportViewModel$onAttachmentPicked$1(FeedbackReportViewModel feedbackReportViewModel, Uri uri, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14179i = feedbackReportViewModel;
        this.f14180v = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        FeedbackReportViewModel$onAttachmentPicked$1 feedbackReportViewModel$onAttachmentPicked$1 = new FeedbackReportViewModel$onAttachmentPicked$1(this.f14179i, this.f14180v, nv0Var);
        feedbackReportViewModel$onAttachmentPicked$1.f14178e = obj;
        return feedbackReportViewModel$onAttachmentPicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackReportViewModel$onAttachmentPicked$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow mutableSharedFlow;
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        SupportAttachmentReader supportAttachmentReader;
        Object probe;
        MutableSharedFlow mutableSharedFlow2;
        MutableSharedFlow mutableSharedFlow3;
        MutableSharedFlow mutableSharedFlow4;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        MutableStateFlow mutableStateFlow4;
        Object value4;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14178e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14177d;
        FeedbackReportViewModel feedbackReportViewModel = this.f14179i;
        try {
            try {
                try {
                    if (i == 0) {
                        AbstractC3244b.m14748b(obj);
                        supportAttachmentReader = feedbackReportViewModel.attachmentReader;
                        Uri uri = this.f14180v;
                        this.f14178e = coroutineScope;
                        this.f14177d = 1;
                        probe = supportAttachmentReader.probe(uri, this);
                        if (probe == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        probe = obj;
                    }
                    AttachmentProbe attachmentProbe = (AttachmentProbe) probe;
                    if (attachmentProbe instanceof AttachmentProbe.Accepted) {
                        mutableStateFlow4 = feedbackReportViewModel._uiState;
                        do {
                            value4 = mutableStateFlow4.getValue();
                        } while (!mutableStateFlow4.mo15491d(value4, FeedbackReportUiState.copy$default((FeedbackReportUiState) value4, null, null, null, null, ((AttachmentProbe.Accepted) attachmentProbe).getAttachment(), false, null, false, 239, null)));
                    } else if (Intrinsics.m14858c(attachmentProbe, AttachmentProbe.UnsupportedFormat.INSTANCE)) {
                        mutableSharedFlow4 = feedbackReportViewModel._attachmentErrors;
                        mutableSharedFlow4.mo15489b(AttachmentError.UnsupportedFormat);
                    } else if (Intrinsics.m14858c(attachmentProbe, AttachmentProbe.TooLarge.INSTANCE)) {
                        mutableSharedFlow3 = feedbackReportViewModel._attachmentErrors;
                        mutableSharedFlow3.mo15489b(AttachmentError.TooLarge);
                    } else {
                        if (!Intrinsics.m14858c(attachmentProbe, AttachmentProbe.Unreadable.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        mutableSharedFlow2 = feedbackReportViewModel._attachmentErrors;
                        mutableSharedFlow2.mo15489b(AttachmentError.Unreadable);
                    }
                    mutableStateFlow3 = feedbackReportViewModel._uiState;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.mo15491d(value3, FeedbackReportUiState.copy$default((FeedbackReportUiState) value3, null, null, null, null, null, false, null, false, 223, null)));
                } catch (Throwable th) {
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Attachment probe threw", th);
                    mutableSharedFlow = feedbackReportViewModel._attachmentErrors;
                    mutableSharedFlow.mo15489b(AttachmentError.Unreadable);
                    mutableStateFlow = feedbackReportViewModel._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, null, null, null, false, null, false, 223, null)));
                }
                return Unit.f27308a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th2) {
            mutableStateFlow2 = feedbackReportViewModel._uiState;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.mo15491d(value2, FeedbackReportUiState.copy$default((FeedbackReportUiState) value2, null, null, null, null, null, false, null, false, 223, null)));
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel$submit$2.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.support.submission.SupportSubmissionOutcome;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportViewModel$submit$2", m19201f = "FeedbackReportViewModel.kt", m19202l = {225}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class FeedbackReportViewModel$submit$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14181d;

    /* renamed from: e */
    public final /* synthetic */ Deferred f14182e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f14183i;

    /* renamed from: v */
    public final /* synthetic */ FeedbackReportViewModel f14184v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReportViewModel$submit$2(Deferred deferred, Function0 function0, FeedbackReportViewModel feedbackReportViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14182e = deferred;
        this.f14183i = function0;
        this.f14184v = feedbackReportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new FeedbackReportViewModel$submit$2(this.f14182e, this.f14183i, this.f14184v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackReportViewModel$submit$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow mutableSharedFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14181d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14181d = 1;
            obj = this.f14182e.mo15278q0(this);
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
        SupportSubmissionOutcome supportSubmissionOutcome = (SupportSubmissionOutcome) obj;
        Objects.checkIndex(0, 3);
        if (supportSubmissionOutcome != null) {
            boolean z = supportSubmissionOutcome instanceof SupportSubmissionOutcome.Succeeded;
            FeedbackReportViewModel feedbackReportViewModel = this.f14184v;
            if (z) {
                this.f14183i.invoke();
                mutableSharedFlow = feedbackReportViewModel._dismissRequests;
                mutableSharedFlow.mo15489b(Unit.f27308a);
            } else if (supportSubmissionOutcome instanceof SupportSubmissionOutcome.Failed) {
                feedbackReportViewModel.onFailure(((SupportSubmissionOutcome.Failed) supportSubmissionOutcome).getReason());
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel.java =====
package com.wispr.p010ui.feedbackreport;

import android.net.Uri;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.support.submission.SupportAttachmentReader;
import com.wispr.support.submission.SupportSubmissionFailure;
import com.wispr.support.submission.SupportSubmissionKey;
import com.wispr.support.submission.SupportSubmissionManager;
import com.wispr.support.submission.SupportSubmissionOutcome;
import com.wispr.support.submission.SupportSubmissionRequest;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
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
import p000.it1;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u001d¢\u0006\u0004\b-\u0010 J\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u001d¢\u0006\u0004\b.\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020;0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0>8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010B¨\u0006F"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/FeedbackReportViewModel;", "Ldp6;", "Lcom/wispr/support/submission/SupportSubmissionManager;", "submissionManager", "Lcom/wispr/support/submission/SupportAttachmentReader;", "attachmentReader", "<init>", "(Lcom/wispr/support/submission/SupportSubmissionManager;Lcom/wispr/support/submission/SupportAttachmentReader;)V", "Lcom/wispr/support/submission/SupportSubmissionRequest;", "request", "Lkotlin/Function0;", "", "onSuccess", "submit", "(Lcom/wispr/support/submission/SupportSubmissionRequest;Lkotlin/jvm/functions/Function0;)V", "Lcom/wispr/support/submission/SupportSubmissionFailure;", "reason", "onFailure", "(Lcom/wispr/support/submission/SupportSubmissionFailure;)V", "", "Lcom/wispr/support/submission/SupportSubmissionKey;", "inFlight", "Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "sendingTabIn", "(Ljava/util/Set;)Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "tab", "initializeTab", "(Lcom/wispr/ui/feedbackreport/FeedbackReportTab;)V", "setSelectedTab", "", AudioSharingTelemetry.Content.TEXT, "setReportText", "(Ljava/lang/String;)V", "setFeedbackText", "Lcom/wispr/ui/feedbackreport/RequestType;", "type", "setSelectedRequestType", "(Lcom/wispr/ui/feedbackreport/RequestType;)V", "Landroid/net/Uri;", "uri", "onAttachmentPicked", "(Landroid/net/Uri;)V", "onRemoveAttachment", "()V", DeviceDimensionProvider.KEY_APP_VERSION, "reportIssue", "sendFeedback", "Lcom/wispr/support/submission/SupportSubmissionManager;", "Lcom/wispr/support/submission/SupportAttachmentReader;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/feedbackreport/FeedbackReportUiState;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wispr/ui/feedbackreport/AttachmentError;", "_attachmentErrors", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "attachmentErrors", "Lkotlinx/coroutines/flow/SharedFlow;", "getAttachmentErrors", "()Lkotlinx/coroutines/flow/SharedFlow;", "_dismissRequests", "dismissRequests", "getDismissRequests", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FeedbackReportViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableSharedFlow<AttachmentError> _attachmentErrors;
    private final MutableSharedFlow<Unit> _dismissRequests;
    private final MutableStateFlow<FeedbackReportUiState> _uiState;
    private final SharedFlow<AttachmentError> attachmentErrors;
    private final SupportAttachmentReader attachmentReader;
    private final SharedFlow<Unit> dismissRequests;
    private final SupportSubmissionManager submissionManager;
    private final StateFlow<FeedbackReportUiState> uiState;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.feedbackreport.FeedbackReportViewModel$1", m19201f = "FeedbackReportViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_FAROESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.feedbackreport.FeedbackReportViewModel$1 */
    public static final class C20281 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14175d;

        public C20281(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return FeedbackReportViewModel.this.new C20281(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C20281) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14175d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                FeedbackReportViewModel feedbackReportViewModel = FeedbackReportViewModel.this;
                StateFlow<Set<SupportSubmissionKey>> inFlight = feedbackReportViewModel.submissionManager.getInFlight();
                C3821w6 c3821w6 = new C3821w6(7);
                c3821w6.f41010e = feedbackReportViewModel;
                VarHandle.storeStoreFence();
                this.f14175d = 1;
                if (inFlight.collect(c3821w6, this) == coroutineSingletons) {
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

    public FeedbackReportViewModel(SupportSubmissionManager supportSubmissionManager, SupportAttachmentReader supportAttachmentReader) {
        supportSubmissionManager.getClass();
        supportAttachmentReader.getClass();
        this.submissionManager = supportSubmissionManager;
        this.attachmentReader = supportAttachmentReader;
        MutableStateFlow<FeedbackReportUiState> m15518a = StateFlowKt.m15518a(new FeedbackReportUiState(null, null, null, null, null, false, sendingTabIn((Set) supportSubmissionManager.getInFlight().getValue()), false, 191, null));
        this._uiState = m15518a;
        this.uiState = FlowKt.m15459b(m15518a);
        BufferOverflow bufferOverflow = BufferOverflow.f28680e;
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, bufferOverflow, 1);
        this._attachmentErrors = m15509b;
        this.attachmentErrors = FlowKt.m15458a(m15509b);
        SharedFlowImpl m15509b2 = SharedFlowKt.m15509b(0, 1, bufferOverflow, 1);
        this._dismissRequests = m15509b2;
        this.dismissRequests = FlowKt.m15458a(m15509b2);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C20281(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFailure(SupportSubmissionFailure reason) {
        Object value;
        if (reason != SupportSubmissionFailure.ATTACHMENT) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, null, null, null, false, null, false, 239, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportIssue$lambda$0(FeedbackReportViewModel feedbackReportViewModel) {
        Object value;
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = feedbackReportViewModel._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, "", null, null, null, false, null, false, 229, null)));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendFeedback$lambda$0(FeedbackReportViewModel feedbackReportViewModel) {
        Object value;
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = feedbackReportViewModel._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, "", null, null, false, null, false, 235, null)));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedbackReportTab sendingTabIn(Set<SupportSubmissionKey> inFlight) {
        Map map;
        for (SupportSubmissionKey supportSubmissionKey : inFlight) {
            map = FeedbackReportViewModelKt.SCREEN_SLOTS;
            FeedbackReportTab feedbackReportTab = (FeedbackReportTab) map.get(supportSubmissionKey);
            if (feedbackReportTab != null) {
                return feedbackReportTab;
            }
        }
        return null;
    }

    private final void submit(SupportSubmissionRequest request, Function0<Unit> onSuccess) {
        Object value;
        Deferred<SupportSubmissionOutcome> submit = this.submissionManager.submit(request);
        if (submit == null) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, null, null, null, false, null, true, 127, null)));
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new FeedbackReportViewModel$submit$2(submit, onSuccess, this, null), 3);
    }

    public final SharedFlow<AttachmentError> getAttachmentErrors() {
        return this.attachmentErrors;
    }

    public final SharedFlow<Unit> getDismissRequests() {
        return this.dismissRequests;
    }

    public final StateFlow<FeedbackReportUiState> getUiState() {
        return this.uiState;
    }

    public final void initializeTab(FeedbackReportTab tab) {
        FeedbackReportTab feedbackReportTab;
        tab.getClass();
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            FeedbackReportUiState feedbackReportUiState = (FeedbackReportUiState) value;
            if (feedbackReportUiState.getSelectedTab() == tab) {
                feedbackReportTab = tab;
            } else {
                feedbackReportTab = tab;
                feedbackReportUiState = FeedbackReportUiState.copy$default(feedbackReportUiState, feedbackReportTab, null, null, null, null, false, null, false, 254, null);
            }
            if (mutableStateFlow.mo15491d(value, feedbackReportUiState)) {
                return;
            } else {
                tab = feedbackReportTab;
            }
        }
    }

    public final void onAttachmentPicked(Uri uri) {
        Object value;
        FeedbackReportUiState feedbackReportUiState;
        uri.getClass();
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            feedbackReportUiState = (FeedbackReportUiState) value;
        } while (!mutableStateFlow.mo15491d(value, feedbackReportUiState.isBusy() ? feedbackReportUiState : FeedbackReportUiState.copy$default(feedbackReportUiState, null, null, null, null, null, true, null, false, 223, null)));
        if (feedbackReportUiState.isBusy()) {
            return;
        }
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new FeedbackReportViewModel$onAttachmentPicked$1(this, uri, null), 3);
    }

    public final void onRemoveAttachment() {
        Object value;
        if (((FeedbackReportUiState) this._uiState.getValue()).isBusy()) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, null, null, null, false, null, false, 239, null)));
    }

    public final void reportIssue(String appVersion) {
        RequestType selectedRequestType;
        appVersion.getClass();
        FeedbackReportUiState feedbackReportUiState = (FeedbackReportUiState) this._uiState.getValue();
        if (feedbackReportUiState.isBusy() || (selectedRequestType = feedbackReportUiState.getSelectedRequestType()) == null || StringsKt.m15169N(feedbackReportUiState.getReportText())) {
            return;
        }
        SupportSubmissionRequest reportIssue = new SupportSubmissionRequest.ReportIssue(selectedRequestType.getWireLabel(), feedbackReportUiState.getReportText(), feedbackReportUiState.getAttachment(), appVersion);
        it1 it1Var = new it1(0);
        it1Var.f25077e = this;
        VarHandle.storeStoreFence();
        submit(reportIssue, it1Var);
    }

    public final void sendFeedback(String appVersion) {
        appVersion.getClass();
        FeedbackReportUiState feedbackReportUiState = (FeedbackReportUiState) this._uiState.getValue();
        if (feedbackReportUiState.isBusy() || StringsKt.m15169N(feedbackReportUiState.getFeedbackText())) {
            return;
        }
        SupportSubmissionRequest shareFeedback = new SupportSubmissionRequest.ShareFeedback(feedbackReportUiState.getFeedbackText(), feedbackReportUiState.getAttachment(), appVersion);
        it1 it1Var = new it1(1);
        it1Var.f25077e = this;
        VarHandle.storeStoreFence();
        submit(shareFeedback, it1Var);
    }

    public final void setFeedbackText(String text) {
        text.getClass();
        if (((FeedbackReportUiState) this._uiState.getValue()).isBusy()) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            String str = text;
            if (mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, str, null, null, false, null, false, 251, null))) {
                return;
            } else {
                text = str;
            }
        }
    }

    public final void setReportText(String text) {
        text.getClass();
        if (((FeedbackReportUiState) this._uiState.getValue()).isBusy()) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            String str = text;
            if (mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, str, null, null, null, false, null, false, 253, null))) {
                return;
            } else {
                text = str;
            }
        }
    }

    public final void setSelectedRequestType(RequestType type) {
        type.getClass();
        if (((FeedbackReportUiState) this._uiState.getValue()).isBusy()) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            RequestType requestType = type;
            if (mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, null, null, null, requestType, null, false, null, false, 247, null))) {
                return;
            } else {
                type = requestType;
            }
        }
    }

    public final void setSelectedTab(FeedbackReportTab tab) {
        tab.getClass();
        if (!((FeedbackReportUiState) this._uiState.getValue()).getCanSwitchTab()) {
            return;
        }
        MutableStateFlow<FeedbackReportUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            FeedbackReportTab feedbackReportTab = tab;
            if (mutableStateFlow.mo15491d(value, FeedbackReportUiState.copy$default((FeedbackReportUiState) value, feedbackReportTab, null, null, null, null, false, null, false, 254, null))) {
                return;
            } else {
                tab = feedbackReportTab;
            }
        }
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModelKt.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.support.submission.SupportSubmissionId;
import com.wispr.support.submission.SupportSubmissionKey;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"SCREEN_SLOTS", "", "Lcom/wispr/support/submission/SupportSubmissionKey;", "Lcom/wispr/ui/feedbackreport/FeedbackReportTab;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FeedbackReportViewModelKt {
    private static final Map<SupportSubmissionKey, FeedbackReportTab> SCREEN_SLOTS;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 2;
        SCREEN_SLOTS = C3248c.m14838f(new Pair(new SupportSubmissionKey(SupportSubmissionId.REPORT_ISSUE, null, i, 0 == true ? 1 : 0), FeedbackReportTab.ReportIssue), new Pair(new SupportSubmissionKey(SupportSubmissionId.SHARE_FEEDBACK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0), FeedbackReportTab.ShareFeedback));
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel_Factory.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.support.submission.SupportAttachmentReader;
import com.wispr.support.submission.SupportSubmissionManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class FeedbackReportViewModel_Factory implements xw4 {
    private final xw4 attachmentReaderProvider;
    private final xw4 submissionManagerProvider;

    private FeedbackReportViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.submissionManagerProvider = xw4Var;
        this.attachmentReaderProvider = xw4Var2;
    }

    public static FeedbackReportViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new FeedbackReportViewModel_Factory(xw4Var, xw4Var2);
    }

    public static FeedbackReportViewModel newInstance(SupportSubmissionManager supportSubmissionManager, SupportAttachmentReader supportAttachmentReader) {
        return new FeedbackReportViewModel(supportSubmissionManager, supportAttachmentReader);
    }

    @Override // p000.yw4
    public FeedbackReportViewModel get() {
        return newInstance((SupportSubmissionManager) this.submissionManagerProvider.get(), (SupportAttachmentReader) this.attachmentReaderProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel_HiltModules.java =====
package com.wispr.p010ui.feedbackreport;

import p000.dp6;

/* loaded from: classes3.dex */
public final class FeedbackReportViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(FeedbackReportViewModel feedbackReportViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private FeedbackReportViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.feedbackreport;

/* loaded from: classes3.dex */
public final class FeedbackReportViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static FeedbackReportViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.feedbackreport.FeedbackReportViewModel";
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.p010ui.feedbackreport.FeedbackReportViewModel_HiltModules;
import p000.jt1;
import p000.xw4;

/* loaded from: classes3.dex */
public final class FeedbackReportViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static FeedbackReportViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return jt1.f26278a;
    }

    public static boolean provide() {
        return FeedbackReportViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/feedbackreport/FeedbackReportViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.feedbackreport;

/* loaded from: classes3.dex */
public final class FeedbackReportViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static FeedbackReportViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.feedbackreport.FeedbackReportViewModel";
}

// ===== FILE: com/wispr/p010ui/feedbackreport/RequestType.java =====
package com.wispr.p010ui.feedbackreport;

import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/ui/feedbackreport/RequestType;", "", "wireLabel", "", "titleRes", "", "Landroidx/annotation/StringRes;", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getWireLabel", "()Ljava/lang/String;", "getTitleRes", "()I", "Issue", "Billing", "AccountManagement", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RequestType {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ RequestType[] $VALUES;
    private final int titleRes;
    private final String wireLabel;
    public static final RequestType Issue = new RequestType("Issue", 0, "Issue", C1966R.string.feedback_request_type_issue);
    public static final RequestType Billing = new RequestType("Billing", 1, "Billing", C1966R.string.feedback_request_type_billing);
    public static final RequestType AccountManagement = new RequestType("AccountManagement", 2, "Account management", C1966R.string.feedback_request_type_account_management);

    private static final /* synthetic */ RequestType[] $values() {
        return new RequestType[]{Issue, Billing, AccountManagement};
    }

    static {
        RequestType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private RequestType(String str, int i, String str2, int i2) {
        this.wireLabel = str2;
        this.titleRes = i2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final String getWireLabel() {
        return this.wireLabel;
    }
}
