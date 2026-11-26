
// ===== FILE: com/wispr/p010ui/auth/AuthClock.java =====
package com.wispr.p010ui.auth;

import android.os.SystemClock;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006Ê\u0001\u0002\b\tÊ\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthClock;", "", "<init>", "()V", "Ljavax/inject/Inject;", "wallTimeMs", "", "elapsedRealtimeMs", "ui", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthClock {
    public static final int $stable = 0;

    public final long elapsedRealtimeMs() {
        return SystemClock.elapsedRealtime();
    }

    public final long wallTimeMs() {
        return System.currentTimeMillis();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthClock_Factory.java =====
package com.wispr.p010ui.auth;

import p000.AbstractC3446mt;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AuthClock_Factory implements xw4 {
    public static AuthClock_Factory create() {
        return AbstractC3446mt.f31539a;
    }

    public static AuthClock newInstance() {
        return new AuthClock();
    }

    @Override // p000.yw4
    public AuthClock get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1", m19201f = "AuthEmailOtpScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1(EmailAuthViewModel emailAuthViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13870d = emailAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1(this.f13870d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f13870d.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1", m19201f = "AuthEmailOtpScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13871d;

    /* renamed from: e */
    public final /* synthetic */ zt5 f13872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1(EmailAuthViewModel emailAuthViewModel, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13871d = emailAuthViewModel;
        this.f13872e = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1(this.f13871d, this.f13872e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AuthEmailOtpScreen$lambda$4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        AuthEmailOtpScreen$lambda$4 = AuthEmailOtpScreenKt.AuthEmailOtpScreen$lambda$4(this.f13872e);
        if (AuthEmailOtpScreen$lambda$4 != null) {
            this.f13871d.clearError();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1", m19201f = "AuthEmailOtpScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PASHTO_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13873d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13874e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13875i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13874e = emailAuthViewModel;
        this.f13875i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1(this.f13874e, this.f13875i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13873d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> otpVerified = this.f13874e.getOtpVerified();
            C3784v6 c3784v6 = new C3784v6(1);
            c3784v6.f40137e = this.f13875i;
            VarHandle.storeStoreFence();
            this.f13873d = 1;
            if (otpVerified.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.auth.viewmodel.OtpResendUi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1 extends FunctionReferenceImpl implements Function0<OtpResendUi> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((EmailAuthViewModel) this.receiver).currentOtpResendUi();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailOtpScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.design.components.VerificationCodeFieldKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.auth.viewmodel.OtpResendUi;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2303f4;
import p000.C3606qt;
import p000.C3652rt;
import p000.C3889y;
import p000.C3951zn;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.dp6;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.q66;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aK\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function0;", "", "onVerified", "onBackPressed", "AuthEmailOtpScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthEmailOtpScreenKt {
    /* JADX WARN: Code restructure failed: missing block: B:117:0x056c, code lost:
    
        if (r12 == r10) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x05ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x062e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthEmailOtpScreen(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        String str2;
        int i4;
        Function0<Unit> function04;
        EmailAuthViewModel emailAuthViewModel2;
        gp0 gp0Var;
        xu3 xu3Var;
        int i5;
        gp0 gp0Var2;
        Function0<Unit> function05;
        EmailAuthViewModel emailAuthViewModel3;
        Function0<Unit> function06;
        int i6;
        av3 av3Var3;
        EmailAuthViewModel emailAuthViewModel4;
        gp0 gp0Var3;
        int i7;
        boolean z;
        Object obj;
        String str3;
        Object obj2;
        xu3 xu3Var2;
        int i8;
        EmailAuthViewModel emailAuthViewModel5;
        int i9;
        boolean z2;
        gp0 gp0Var4;
        int i10;
        int i11;
        boolean z3;
        boolean m11832f;
        Object obj3;
        Object obj4;
        int i12;
        int i13;
        boolean z4;
        Object m11815Q;
        boolean z5;
        boolean z6;
        Object obj5;
        int i14;
        EmailAuthViewModel emailAuthViewModel6 = emailAuthViewModel;
        str.getClass();
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(-1194523008);
        int i15 = i2 & 1;
        if (i15 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var5.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var5.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var5.m11832f(emailAuthViewModel6) : gp0Var5.m11836h(emailAuthViewModel6)) {
                    i14 = 256;
                    i3 |= i14;
                }
            }
            i14 = 128;
            i3 |= i14;
        }
        int i16 = i2 & 8;
        if (i16 != 0) {
            i3 |= 3072;
            function03 = function0;
        } else {
            function03 = function0;
            if ((i & 3072) == 0) {
                i3 |= gp0Var5.m11836h(function03) ? 2048 : 1024;
            }
        }
        int i17 = i3;
        if (gp0Var5.m11817V(i17 & 1, (i17 & 1171) != 1170)) {
            gp0Var5.m11823a0();
            int i18 = i & 1;
            xu3 xu3Var3 = xu3.f42743d;
            Object obj6 = xo0.f42596a;
            if (i18 == 0 || gp0Var5.m11801C()) {
                av3 av3Var4 = i15 != 0 ? xu3Var3 : av3Var2;
                if ((i2 & 4) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var5);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var5), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var5);
                    gp0Var2 = gp0Var5;
                    EmailAuthViewModel emailAuthViewModel7 = (EmailAuthViewModel) m18243A;
                    i17 &= -897;
                    xu3Var = xu3Var3;
                    emailAuthViewModel6 = emailAuthViewModel7;
                    i5 = 0;
                } else {
                    xu3Var = xu3Var3;
                    i5 = 0;
                    gp0Var2 = gp0Var5;
                }
                if (i16 != 0) {
                    Object m11815Q2 = gp0Var2.m11815Q();
                    Object obj7 = m11815Q2;
                    if (m11815Q2 == obj6) {
                        Object c3951zn = new C3951zn(25);
                        gp0Var2.m11851o0(c3951zn);
                        obj7 = c3951zn;
                    }
                    function03 = (Function0) obj7;
                }
                if ((i2 & 16) != 0) {
                    Object m11815Q3 = gp0Var2.m11815Q();
                    Object obj8 = m11815Q3;
                    if (m11815Q3 == obj6) {
                        Object c3951zn2 = new C3951zn(26);
                        gp0Var2.m11851o0(c3951zn2);
                        obj8 = c3951zn2;
                    }
                    function05 = (Function0) obj8;
                    function06 = function03;
                    i6 = i17;
                    emailAuthViewModel3 = emailAuthViewModel6;
                } else {
                    function05 = function02;
                    emailAuthViewModel3 = emailAuthViewModel6;
                    function06 = function03;
                    i6 = i17;
                }
                av3Var3 = av3Var4;
                gp0Var3 = gp0Var2;
                emailAuthViewModel4 = emailAuthViewModel3;
            } else {
                gp0Var5.m11820Y();
                if ((i2 & 4) != 0) {
                    i17 &= -897;
                }
                function05 = function02;
                emailAuthViewModel4 = emailAuthViewModel6;
                av3Var3 = av3Var2;
                xu3Var = xu3Var3;
                function06 = function03;
                i6 = i17;
                i5 = 0;
                gp0Var3 = gp0Var5;
            }
            gp0Var3.m11856r();
            WindowGuardsKt.ObscuredTouchFilter(gp0Var3, i5);
            WindowGuardsKt.SecureWindow(gp0Var3, i5);
            Object m11815Q4 = gp0Var3.m11815Q();
            Object obj9 = m11815Q4;
            if (m11815Q4 == obj6) {
                String peekPendingOtpToken = emailAuthViewModel4.peekPendingOtpToken();
                String str4 = peekPendingOtpToken;
                if (peekPendingOtpToken == null) {
                    str4 = "";
                }
                emailAuthViewModel4.onOtpScreenShown(str4);
                gp0Var3.m11851o0(str4);
                obj9 = str4;
            }
            String str5 = (String) obj9;
            uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel4.isLoading(), gp0Var3);
            uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel4.getErrorMessage(), gp0Var3);
            q66 m20011E = vb4.m20011E(null, gp0Var3, i5, 3);
            String obj10 = m20011E.m18146c().f29821i.toString();
            boolean z7 = obj10.length() == 6;
            Unit unit = Unit.f27308a;
            int i19 = (i6 & 896) ^ 384;
            boolean z8 = (i19 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256;
            Object m11815Q5 = gp0Var3.m11815Q();
            Object obj11 = m11815Q5;
            if (z8 || m11815Q5 == obj6) {
                Object authEmailOtpScreenKt$AuthEmailOtpScreen$3$1 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$3$1(emailAuthViewModel4, null);
                gp0Var3.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$3$1);
                obj11 = authEmailOtpScreenKt$AuthEmailOtpScreen$3$1;
            }
            tj1.m19490d(gp0Var3, unit, (Function2) obj11);
            boolean m11832f2 = ((i19 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256) | gp0Var3.m11832f(m980b2);
            Object m11815Q6 = gp0Var3.m11815Q();
            Object obj12 = m11815Q6;
            if (m11832f2 || m11815Q6 == obj6) {
                Object authEmailOtpScreenKt$AuthEmailOtpScreen$4$1 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$4$1(emailAuthViewModel4, m980b2, null);
                gp0Var3.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$4$1);
                obj12 = authEmailOtpScreenKt$AuthEmailOtpScreen$4$1;
            }
            tj1.m19490d(gp0Var3, obj10, (Function2) obj12);
            boolean z9 = ((i19 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256) | ((i6 & 7168) == 2048);
            Object m11815Q7 = gp0Var3.m11815Q();
            Object obj13 = m11815Q7;
            if (z9 || m11815Q7 == obj6) {
                Object authEmailOtpScreenKt$AuthEmailOtpScreen$5$1 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$5$1(emailAuthViewModel4, function06, null);
                gp0Var3.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$5$1);
                obj13 = authEmailOtpScreenKt$AuthEmailOtpScreen$5$1;
            }
            tj1.m19490d(gp0Var3, unit, (Function2) obj13);
            FillElement fillElement = AbstractC0119b.f2069c;
            av3 then = av3Var3.then(fillElement);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l = gp0Var3.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
            vo0.f40536a.getClass();
            Function0<Unit> function07 = function06;
            Function0 function08 = C0370d.f4407b;
            gp0Var3.m11839i0();
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function08);
            } else {
                gp0Var3.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var3, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var3, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var3, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var3, function1);
            int i20 = i6;
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var3, m1010d, function24);
            long j = wk0.f41513f;
            gf2 gf2Var = np3.f32564O;
            av3 av3Var5 = av3Var3;
            av3 then2 = nx3.m17272q(xu3Var, j, gf2Var).then(fillElement);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize.m22710getLargeD9Ej5fM(), 1);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 54);
            int hashCode2 = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l2 = gp0Var3.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
            gp0Var3.m11839i0();
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function08);
            } else {
                gp0Var3.m11857r0();
            }
            ha4.m12129z(gp0Var3, m17638a, function2);
            ha4.m12129z(gp0Var3, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
            ha4.m12129z(gp0Var3, m1010d2, function24);
            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
            av3 m639r = AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11);
            String m20884w = xe4.m20884w(gp0Var3, C1966R.string.auth_otp_title);
            c86 extraLargeTextStyle = TypeKt.getExtraLargeTextStyle();
            b22 b22Var = b22.f7394N;
            EmailAuthViewModel emailAuthViewModel8 = emailAuthViewModel4;
            gp0 gp0Var6 = gp0Var3;
            xu3 xu3Var4 = xu3Var;
            h76.m12055d(m20884w, m639r, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(extraLargeTextStyle, 0L, 0L, b22Var, null, 0L, 0L, null, 16744443), gp0Var6, 0, 0, 131064);
            nf4.m16947b(gp0Var6, AbstractC0119b.m628g(xu3Var4, dpSize.m22706getExtraLargeD9Ej5fM()));
            h76.m12055d(xe4.m20884w(gp0Var6, C1966R.string.auth_otp_subtitle), AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var6, 48, 0, 130040);
            AbstractC2387g.m11501w(dpSize, xu3Var4, gp0Var6);
            h76.m12055d(str, AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16777211), gp0Var6, ((i20 >> 3) & 14) | 48, 0, 130040);
            nf4.m16947b(gp0Var6, AbstractC0119b.m628g(xu3Var4, dpSize.m22710getLargeD9Ej5fM()));
            String m20884w2 = xe4.m20884w(gp0Var6, C1966R.string.auth_otp_code_field_description);
            av3 m626e = AbstractC0119b.m626e(xu3Var4, 1.0f);
            boolean z10 = !AuthEmailOtpScreen$lambda$3(m980b);
            boolean z11 = AuthEmailOtpScreen$lambda$4(m980b2) != null;
            if (i19 <= 256 || !gp0Var6.m11836h(emailAuthViewModel8)) {
                i7 = i20;
                if ((i7 & 384) != 256) {
                    z = false;
                    Object m11815Q8 = gp0Var6.m11815Q();
                    if (z) {
                        obj = obj6;
                        if (m11815Q8 != obj) {
                            str3 = str5;
                            obj2 = m11815Q8;
                            String str6 = str3;
                            Object obj14 = obj;
                            VerificationCodeFieldKt.VerificationCodeField(m20011E, m20884w2, m626e, 0, z10, z11, (Function1) obj2, gp0Var6, 384, 8);
                            gp0 gp0Var7 = gp0Var6;
                            nf4.m16947b(gp0Var7, AbstractC0119b.m628g(xu3Var4, dpSize.m22710getLargeD9Ej5fM()));
                            if (AuthEmailOtpScreen$lambda$4(m980b2) != null) {
                                gp0Var7.m11831e0(-1779792034);
                                String AuthEmailOtpScreen$lambda$4 = AuthEmailOtpScreen$lambda$4(m980b2);
                                AuthEmailOtpScreen$lambda$4.getClass();
                                i8 = i19;
                                emailAuthViewModel5 = emailAuthViewModel8;
                                i9 = i7;
                                h76.m12055d(AuthEmailOtpScreen$lambda$4, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var7, 0, 0, 130042);
                                gp0 gp0Var8 = gp0Var7;
                                xu3Var2 = xu3Var4;
                                nf4.m16947b(gp0Var8, AbstractC0119b.m628g(xu3Var2, dpSize.m22712getMediumD9Ej5fM()));
                                z2 = false;
                                gp0Var8.m11854q(false);
                                gp0Var4 = gp0Var8;
                            } else {
                                xu3Var2 = xu3Var4;
                                i8 = i19;
                                emailAuthViewModel5 = emailAuthViewModel8;
                                i9 = i7;
                                z2 = false;
                                gp0Var7.m11831e0(-1779507578);
                                gp0Var7.m11854q(false);
                                gp0Var4 = gp0Var7;
                            }
                            boolean z12 = z2;
                            av3 m626e2 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                            String m20884w3 = xe4.m20884w(gp0Var4, C1966R.string.auth_otp_verify);
                            boolean z13 = (z7 || AuthEmailOtpScreen$lambda$3(m980b)) ? z12 : true;
                            i10 = i8;
                            EmailAuthViewModel emailAuthViewModel9 = emailAuthViewModel5;
                            if (i10 > 256 || !gp0Var4.m11836h(emailAuthViewModel9)) {
                                i11 = i9;
                                if ((i11 & 384) != 256) {
                                    z3 = z12;
                                    m11832f = z3 | gp0Var4.m11832f(obj10);
                                    Object m11815Q9 = gp0Var4.m11815Q();
                                    if (m11832f) {
                                        obj3 = obj14;
                                        obj4 = m11815Q9;
                                    } else {
                                        obj3 = obj14;
                                    }
                                    C2303f4 c2303f4 = new C2303f4(8);
                                    c2303f4.f17708i = emailAuthViewModel9;
                                    c2303f4.f17709v = str6;
                                    c2303f4.f17707e = obj10;
                                    VarHandle.storeStoreFence();
                                    gp0Var4.m11851o0(c2303f4);
                                    obj4 = c2303f4;
                                    gp0 gp0Var9 = gp0Var4;
                                    xu3 xu3Var5 = xu3Var2;
                                    i12 = i11;
                                    Object obj15 = obj3;
                                    ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z13, m20884w3, 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var9, 6, 248);
                                    gp0 gp0Var10 = gp0Var9;
                                    nf4.m16947b(gp0Var10, AbstractC0119b.m628g(xu3Var5, dpSize.m22712getMediumD9Ej5fM()));
                                    Flow<OtpResendUi> otpResendUi = emailAuthViewModel9.getOtpResendUi();
                                    if (i10 > 256 || !gp0Var10.m11836h(emailAuthViewModel9)) {
                                        i13 = i12;
                                        if ((i13 & 384) != 256) {
                                            z4 = false;
                                            m11815Q = gp0Var10.m11815Q();
                                            if (!z4 || m11815Q == obj15) {
                                                Object authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1(0, emailAuthViewModel9, EmailAuthViewModel.class, "currentOtpResendUi", "currentOtpResendUi()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", 0);
                                                emailAuthViewModel2 = emailAuthViewModel9;
                                                gp0Var10.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1);
                                                m11815Q = authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1;
                                            } else {
                                                emailAuthViewModel2 = emailAuthViewModel9;
                                            }
                                            Function0 function09 = (Function0) ((vz2) m11815Q);
                                            boolean AuthEmailOtpScreen$lambda$3 = AuthEmailOtpScreen$lambda$3(m980b);
                                            z5 = ((i10 <= 256 && gp0Var10.m11836h(emailAuthViewModel2)) || (i13 & 384) == 256) | ((i13 & 112) == 32);
                                            Object m11815Q10 = gp0Var10.m11815Q();
                                            if (!z5 || m11815Q10 == obj15) {
                                                z6 = 0;
                                                C3606qt c3606qt = new C3606qt(false ? 1 : 0);
                                                c3606qt.f35788e = emailAuthViewModel2;
                                                str2 = str;
                                                c3606qt.f35789i = str2;
                                                VarHandle.storeStoreFence();
                                                gp0Var10.m11851o0(c3606qt);
                                                obj5 = c3606qt;
                                            } else {
                                                str2 = str;
                                                z6 = 0;
                                                obj5 = m11815Q10;
                                            }
                                            OtpResendControlKt.OtpResendControl(otpResendUi, function09, AuthEmailOtpScreen$lambda$3, (Function0) obj5, AbstractC0119b.m626e(xu3Var5, 1.0f), gp0Var10, 24576, 0);
                                            nf4.m16947b(gp0Var10, ColumnScopeInstance.f2043a.m621c(xu3Var5, 1.0f, true));
                                            gp0Var10.m11854q(true);
                                            if (AuthEmailOtpScreen$lambda$3(m980b)) {
                                                gp0Var10.m11831e0(-1567786818);
                                                av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                                                qn3 m20769d2 = x40.m20769d(g26.f18678L, z6);
                                                int hashCode3 = Long.hashCode(gp0Var10.f19555T);
                                                gj4 m11844l3 = gp0Var10.m11844l();
                                                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var10, m17272q);
                                                gp0Var10.m11839i0();
                                                if (gp0Var10.f19554S) {
                                                    gp0Var10.m11842k(function08);
                                                } else {
                                                    gp0Var10.m11857r0();
                                                }
                                                ha4.m12129z(gp0Var10, m20769d2, function2);
                                                ha4.m12129z(gp0Var10, m11844l3, function22);
                                                db0.m9173w(hashCode3, gp0Var10, function23, gp0Var10, function1);
                                                ha4.m12129z(gp0Var10, m1010d3, function24);
                                                LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var10, 0, 7);
                                                gp0Var10.m11854q(true);
                                                gp0Var10.m11854q(z6);
                                            } else {
                                                gp0Var10.m11831e0(-1567511972);
                                                gp0Var10.m11854q(z6);
                                            }
                                            gp0Var10.m11854q(true);
                                            av3Var2 = av3Var5;
                                            function04 = function05;
                                            function03 = function07;
                                            gp0Var = gp0Var10;
                                            i4 = z6;
                                        }
                                    } else {
                                        i13 = i12;
                                    }
                                    z4 = true;
                                    m11815Q = gp0Var10.m11815Q();
                                    if (z4) {
                                    }
                                    Object authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1(0, emailAuthViewModel9, EmailAuthViewModel.class, "currentOtpResendUi", "currentOtpResendUi()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", 0);
                                    emailAuthViewModel2 = emailAuthViewModel9;
                                    gp0Var10.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12);
                                    m11815Q = authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12;
                                    Function0 function092 = (Function0) ((vz2) m11815Q);
                                    boolean AuthEmailOtpScreen$lambda$32 = AuthEmailOtpScreen$lambda$3(m980b);
                                    z5 = ((i10 <= 256 && gp0Var10.m11836h(emailAuthViewModel2)) || (i13 & 384) == 256) | ((i13 & 112) == 32);
                                    Object m11815Q102 = gp0Var10.m11815Q();
                                    if (z5) {
                                    }
                                    z6 = 0;
                                    C3606qt c3606qt2 = new C3606qt(false ? 1 : 0);
                                    c3606qt2.f35788e = emailAuthViewModel2;
                                    str2 = str;
                                    c3606qt2.f35789i = str2;
                                    VarHandle.storeStoreFence();
                                    gp0Var10.m11851o0(c3606qt2);
                                    obj5 = c3606qt2;
                                    OtpResendControlKt.OtpResendControl(otpResendUi, function092, AuthEmailOtpScreen$lambda$32, (Function0) obj5, AbstractC0119b.m626e(xu3Var5, 1.0f), gp0Var10, 24576, 0);
                                    nf4.m16947b(gp0Var10, ColumnScopeInstance.f2043a.m621c(xu3Var5, 1.0f, true));
                                    gp0Var10.m11854q(true);
                                    if (AuthEmailOtpScreen$lambda$3(m980b)) {
                                    }
                                    gp0Var10.m11854q(true);
                                    av3Var2 = av3Var5;
                                    function04 = function05;
                                    function03 = function07;
                                    gp0Var = gp0Var10;
                                    i4 = z6;
                                }
                            } else {
                                i11 = i9;
                            }
                            z3 = true;
                            m11832f = z3 | gp0Var4.m11832f(obj10);
                            Object m11815Q92 = gp0Var4.m11815Q();
                            if (m11832f) {
                            }
                            C2303f4 c2303f42 = new C2303f4(8);
                            c2303f42.f17708i = emailAuthViewModel9;
                            c2303f42.f17709v = str6;
                            c2303f42.f17707e = obj10;
                            VarHandle.storeStoreFence();
                            gp0Var4.m11851o0(c2303f42);
                            obj4 = c2303f42;
                            gp0 gp0Var92 = gp0Var4;
                            xu3 xu3Var52 = xu3Var2;
                            i12 = i11;
                            Object obj152 = obj3;
                            ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z13, m20884w3, 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var92, 6, 248);
                            gp0 gp0Var102 = gp0Var92;
                            nf4.m16947b(gp0Var102, AbstractC0119b.m628g(xu3Var52, dpSize.m22712getMediumD9Ej5fM()));
                            Flow<OtpResendUi> otpResendUi2 = emailAuthViewModel9.getOtpResendUi();
                            if (i10 > 256) {
                            }
                            i13 = i12;
                            if ((i13 & 384) != 256) {
                            }
                            z4 = true;
                            m11815Q = gp0Var102.m11815Q();
                            if (z4) {
                            }
                            Object authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$122 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1(0, emailAuthViewModel9, EmailAuthViewModel.class, "currentOtpResendUi", "currentOtpResendUi()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", 0);
                            emailAuthViewModel2 = emailAuthViewModel9;
                            gp0Var102.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$122);
                            m11815Q = authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$122;
                            Function0 function0922 = (Function0) ((vz2) m11815Q);
                            boolean AuthEmailOtpScreen$lambda$322 = AuthEmailOtpScreen$lambda$3(m980b);
                            z5 = ((i10 <= 256 && gp0Var102.m11836h(emailAuthViewModel2)) || (i13 & 384) == 256) | ((i13 & 112) == 32);
                            Object m11815Q1022 = gp0Var102.m11815Q();
                            if (z5) {
                            }
                            z6 = 0;
                            C3606qt c3606qt22 = new C3606qt(false ? 1 : 0);
                            c3606qt22.f35788e = emailAuthViewModel2;
                            str2 = str;
                            c3606qt22.f35789i = str2;
                            VarHandle.storeStoreFence();
                            gp0Var102.m11851o0(c3606qt22);
                            obj5 = c3606qt22;
                            OtpResendControlKt.OtpResendControl(otpResendUi2, function0922, AuthEmailOtpScreen$lambda$322, (Function0) obj5, AbstractC0119b.m626e(xu3Var52, 1.0f), gp0Var102, 24576, 0);
                            nf4.m16947b(gp0Var102, ColumnScopeInstance.f2043a.m621c(xu3Var52, 1.0f, true));
                            gp0Var102.m11854q(true);
                            if (AuthEmailOtpScreen$lambda$3(m980b)) {
                            }
                            gp0Var102.m11854q(true);
                            av3Var2 = av3Var5;
                            function04 = function05;
                            function03 = function07;
                            gp0Var = gp0Var102;
                            i4 = z6;
                        }
                    } else {
                        obj = obj6;
                    }
                    C3889y c3889y = new C3889y(5);
                    c3889y.f42851e = emailAuthViewModel8;
                    str3 = str5;
                    c3889y.f42852i = str3;
                    VarHandle.storeStoreFence();
                    gp0Var6.m11851o0(c3889y);
                    obj2 = c3889y;
                    String str62 = str3;
                    Object obj142 = obj;
                    VerificationCodeFieldKt.VerificationCodeField(m20011E, m20884w2, m626e, 0, z10, z11, (Function1) obj2, gp0Var6, 384, 8);
                    gp0 gp0Var72 = gp0Var6;
                    nf4.m16947b(gp0Var72, AbstractC0119b.m628g(xu3Var4, dpSize.m22710getLargeD9Ej5fM()));
                    if (AuthEmailOtpScreen$lambda$4(m980b2) != null) {
                    }
                    boolean z122 = z2;
                    av3 m626e22 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                    String m20884w32 = xe4.m20884w(gp0Var4, C1966R.string.auth_otp_verify);
                    if (z7) {
                    }
                    i10 = i8;
                    EmailAuthViewModel emailAuthViewModel92 = emailAuthViewModel5;
                    if (i10 > 256) {
                    }
                    i11 = i9;
                    if ((i11 & 384) != 256) {
                    }
                    z3 = true;
                    m11832f = z3 | gp0Var4.m11832f(obj10);
                    Object m11815Q922 = gp0Var4.m11815Q();
                    if (m11832f) {
                    }
                    C2303f4 c2303f422 = new C2303f4(8);
                    c2303f422.f17708i = emailAuthViewModel92;
                    c2303f422.f17709v = str62;
                    c2303f422.f17707e = obj10;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(c2303f422);
                    obj4 = c2303f422;
                    gp0 gp0Var922 = gp0Var4;
                    xu3 xu3Var522 = xu3Var2;
                    i12 = i11;
                    Object obj1522 = obj3;
                    ButtonComponentsKt.m22732AuthButtonNikODws(m626e22, z13, m20884w32, 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var922, 6, 248);
                    gp0 gp0Var1022 = gp0Var922;
                    nf4.m16947b(gp0Var1022, AbstractC0119b.m628g(xu3Var522, dpSize.m22712getMediumD9Ej5fM()));
                    Flow<OtpResendUi> otpResendUi22 = emailAuthViewModel92.getOtpResendUi();
                    if (i10 > 256) {
                    }
                    i13 = i12;
                    if ((i13 & 384) != 256) {
                    }
                    z4 = true;
                    m11815Q = gp0Var1022.m11815Q();
                    if (z4) {
                    }
                    Object authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1222 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1(0, emailAuthViewModel92, EmailAuthViewModel.class, "currentOtpResendUi", "currentOtpResendUi()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", 0);
                    emailAuthViewModel2 = emailAuthViewModel92;
                    gp0Var1022.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1222);
                    m11815Q = authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1222;
                    Function0 function09222 = (Function0) ((vz2) m11815Q);
                    boolean AuthEmailOtpScreen$lambda$3222 = AuthEmailOtpScreen$lambda$3(m980b);
                    z5 = ((i10 <= 256 && gp0Var1022.m11836h(emailAuthViewModel2)) || (i13 & 384) == 256) | ((i13 & 112) == 32);
                    Object m11815Q10222 = gp0Var1022.m11815Q();
                    if (z5) {
                    }
                    z6 = 0;
                    C3606qt c3606qt222 = new C3606qt(false ? 1 : 0);
                    c3606qt222.f35788e = emailAuthViewModel2;
                    str2 = str;
                    c3606qt222.f35789i = str2;
                    VarHandle.storeStoreFence();
                    gp0Var1022.m11851o0(c3606qt222);
                    obj5 = c3606qt222;
                    OtpResendControlKt.OtpResendControl(otpResendUi22, function09222, AuthEmailOtpScreen$lambda$3222, (Function0) obj5, AbstractC0119b.m626e(xu3Var522, 1.0f), gp0Var1022, 24576, 0);
                    nf4.m16947b(gp0Var1022, ColumnScopeInstance.f2043a.m621c(xu3Var522, 1.0f, true));
                    gp0Var1022.m11854q(true);
                    if (AuthEmailOtpScreen$lambda$3(m980b)) {
                    }
                    gp0Var1022.m11854q(true);
                    av3Var2 = av3Var5;
                    function04 = function05;
                    function03 = function07;
                    gp0Var = gp0Var1022;
                    i4 = z6;
                }
            } else {
                i7 = i20;
            }
            z = true;
            Object m11815Q82 = gp0Var6.m11815Q();
            if (z) {
            }
            C3889y c3889y2 = new C3889y(5);
            c3889y2.f42851e = emailAuthViewModel8;
            str3 = str5;
            c3889y2.f42852i = str3;
            VarHandle.storeStoreFence();
            gp0Var6.m11851o0(c3889y2);
            obj2 = c3889y2;
            String str622 = str3;
            Object obj1422 = obj;
            VerificationCodeFieldKt.VerificationCodeField(m20011E, m20884w2, m626e, 0, z10, z11, (Function1) obj2, gp0Var6, 384, 8);
            gp0 gp0Var722 = gp0Var6;
            nf4.m16947b(gp0Var722, AbstractC0119b.m628g(xu3Var4, dpSize.m22710getLargeD9Ej5fM()));
            if (AuthEmailOtpScreen$lambda$4(m980b2) != null) {
            }
            boolean z1222 = z2;
            av3 m626e222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
            String m20884w322 = xe4.m20884w(gp0Var4, C1966R.string.auth_otp_verify);
            if (z7) {
            }
            i10 = i8;
            EmailAuthViewModel emailAuthViewModel922 = emailAuthViewModel5;
            if (i10 > 256) {
            }
            i11 = i9;
            if ((i11 & 384) != 256) {
            }
            z3 = true;
            m11832f = z3 | gp0Var4.m11832f(obj10);
            Object m11815Q9222 = gp0Var4.m11815Q();
            if (m11832f) {
            }
            C2303f4 c2303f4222 = new C2303f4(8);
            c2303f4222.f17708i = emailAuthViewModel922;
            c2303f4222.f17709v = str622;
            c2303f4222.f17707e = obj10;
            VarHandle.storeStoreFence();
            gp0Var4.m11851o0(c2303f4222);
            obj4 = c2303f4222;
            gp0 gp0Var9222 = gp0Var4;
            xu3 xu3Var5222 = xu3Var2;
            i12 = i11;
            Object obj15222 = obj3;
            ButtonComponentsKt.m22732AuthButtonNikODws(m626e222, z13, m20884w322, 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var9222, 6, 248);
            gp0 gp0Var10222 = gp0Var9222;
            nf4.m16947b(gp0Var10222, AbstractC0119b.m628g(xu3Var5222, dpSize.m22712getMediumD9Ej5fM()));
            Flow<OtpResendUi> otpResendUi222 = emailAuthViewModel922.getOtpResendUi();
            if (i10 > 256) {
            }
            i13 = i12;
            if ((i13 & 384) != 256) {
            }
            z4 = true;
            m11815Q = gp0Var10222.m11815Q();
            if (z4) {
            }
            Object authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12222 = new AuthEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$1(0, emailAuthViewModel922, EmailAuthViewModel.class, "currentOtpResendUi", "currentOtpResendUi()Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", 0);
            emailAuthViewModel2 = emailAuthViewModel922;
            gp0Var10222.m11851o0(authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12222);
            m11815Q = authEmailOtpScreenKt$AuthEmailOtpScreen$6$1$3$12222;
            Function0 function092222 = (Function0) ((vz2) m11815Q);
            boolean AuthEmailOtpScreen$lambda$32222 = AuthEmailOtpScreen$lambda$3(m980b);
            z5 = ((i10 <= 256 && gp0Var10222.m11836h(emailAuthViewModel2)) || (i13 & 384) == 256) | ((i13 & 112) == 32);
            Object m11815Q102222 = gp0Var10222.m11815Q();
            if (z5) {
            }
            z6 = 0;
            C3606qt c3606qt2222 = new C3606qt(false ? 1 : 0);
            c3606qt2222.f35788e = emailAuthViewModel2;
            str2 = str;
            c3606qt2222.f35789i = str2;
            VarHandle.storeStoreFence();
            gp0Var10222.m11851o0(c3606qt2222);
            obj5 = c3606qt2222;
            OtpResendControlKt.OtpResendControl(otpResendUi222, function092222, AuthEmailOtpScreen$lambda$32222, (Function0) obj5, AbstractC0119b.m626e(xu3Var5222, 1.0f), gp0Var10222, 24576, 0);
            nf4.m16947b(gp0Var10222, ColumnScopeInstance.f2043a.m621c(xu3Var5222, 1.0f, true));
            gp0Var10222.m11854q(true);
            if (AuthEmailOtpScreen$lambda$3(m980b)) {
            }
            gp0Var10222.m11854q(true);
            av3Var2 = av3Var5;
            function04 = function05;
            function03 = function07;
            gp0Var = gp0Var10222;
            i4 = z6;
        } else {
            str2 = str;
            i4 = 0;
            gp0Var5.m11820Y();
            function04 = function02;
            emailAuthViewModel2 = emailAuthViewModel6;
            gp0Var = gp0Var5;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3652rt c3652rt = new C3652rt(i4);
            c3652rt.f36799e = av3Var2;
            c3652rt.f36800i = str2;
            c3652rt.f36801v = emailAuthViewModel2;
            c3652rt.f36802w = function03;
            c3652rt.f36795A = function04;
            c3652rt.f36796B = i;
            c3652rt.f36797L = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3652rt;
        }
    }

    private static final boolean AuthEmailOtpScreen$lambda$3(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AuthEmailOtpScreen$lambda$4(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailOtpScreen$lambda$8$0$0$0(EmailAuthViewModel emailAuthViewModel, String str, String str2) {
        str2.getClass();
        emailAuthViewModel.verifyOtp(str, str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailOtpScreen$lambda$8$0$1$0(EmailAuthViewModel emailAuthViewModel, String str, String str2) {
        emailAuthViewModel.verifyOtp(str, str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailOtpScreen$lambda$8$0$3$0(EmailAuthViewModel emailAuthViewModel, String str) {
        emailAuthViewModel.resendOtp(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailOtpScreen$lambda$9(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthEmailOtpScreen(av3Var, str, emailAuthViewModel, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailScreenKt$AuthEmailScreen$5$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.auth.AbstractC1731o;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3807vt;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailScreenKt$AuthEmailScreen$5$1", m19201f = "AuthEmailScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_GEORGIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailScreenKt$AuthEmailScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ uy3 f13876A;

    /* renamed from: d */
    public int f13877d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13878e;

    /* renamed from: i */
    public final /* synthetic */ Function1 f13879i;

    /* renamed from: v */
    public final /* synthetic */ Function1 f13880v;

    /* renamed from: w */
    public final /* synthetic */ Function2 f13881w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailScreenKt$AuthEmailScreen$5$1(EmailAuthViewModel emailAuthViewModel, Function1 function1, Function1 function12, Function2 function2, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13878e = emailAuthViewModel;
        this.f13879i = function1;
        this.f13880v = function12;
        this.f13881w = function2;
        this.f13876A = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailScreenKt$AuthEmailScreen$5$1(this.f13878e, this.f13879i, this.f13880v, this.f13881w, this.f13876A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailScreenKt$AuthEmailScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13877d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<AbstractC1731o> userStatusResult = this.f13878e.getUserStatusResult();
            C3807vt c3807vt = new C3807vt();
            c3807vt.f40662d = this.f13879i;
            c3807vt.f40663e = this.f13880v;
            c3807vt.f40664i = this.f13881w;
            c3807vt.f40665v = this.f13876A;
            VarHandle.storeStoreFence();
            this.f13877d = 1;
            if (userStatusResult.collect(c3807vt, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailScreenKt$AuthEmailScreen$6$1.java =====
package com.wispr.p010ui.auth;

import android.util.Patterns;
import flow_api.p014v1.LanguageOuterClass;
import java.util.regex.Pattern;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailScreenKt$AuthEmailScreen$6$1", m19201f = "AuthEmailScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAUSA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailScreenKt$AuthEmailScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13882d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f13883e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f13884i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailScreenKt$AuthEmailScreen$6$1(uy3 uy3Var, uy3 uy3Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13883e = uy3Var;
        this.f13884i = uy3Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailScreenKt$AuthEmailScreen$6$1(this.f13883e, this.f13884i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailScreenKt$AuthEmailScreen$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String AuthEmailScreen$lambda$12;
        String AuthEmailScreen$lambda$122;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13882d;
        uy3 uy3Var = this.f13884i;
        uy3 uy3Var2 = this.f13883e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthEmailScreen$lambda$12 = AuthEmailScreenKt.AuthEmailScreen$lambda$12(uy3Var2);
            if (StringsKt.m15169N(AuthEmailScreen$lambda$12)) {
                AuthEmailScreenKt.AuthEmailScreen$lambda$16(uy3Var, false);
                return Unit.f27308a;
            }
            this.f13882d = 1;
            if (DelayKt.m15300b(300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        Pattern pattern = Patterns.EMAIL_ADDRESS;
        AuthEmailScreen$lambda$122 = AuthEmailScreenKt.AuthEmailScreen$lambda$12(uy3Var2);
        AuthEmailScreenKt.AuthEmailScreen$lambda$16(uy3Var, pattern.matcher(StringsKt.m15189h0(AuthEmailScreen$lambda$122).toString()).matches());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailScreenKt$AuthEmailScreen$7$1.java =====
package com.wispr.p010ui.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailScreenKt$AuthEmailScreen$7$1", m19201f = "AuthEmailScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailScreenKt$AuthEmailScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f13885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailScreenKt$AuthEmailScreen$7$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13885d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailScreenKt$AuthEmailScreen$7$1(this.f13885d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailScreenKt$AuthEmailScreen$7$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f13885d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.C0287v;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C3203jn;
import p000.C3385l5;
import p000.C3601qo;
import p000.C3693st;
import p000.C3730tt;
import p000.C3762un;
import p000.C3769ut;
import p000.C3951zn;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.m46;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nq5;
import p000.nx3;
import p000.ol0;
import p000.q13;
import p000.q71;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.r13;
import p000.ra0;
import p000.t05;
import p000.t13;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a{\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0015²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function1;", "", "", "onNavigateToSignIn", "onNavigateToSignUp", "Lkotlin/Function2;", "onNavigateToExistingProvider", "Lkotlin/Function0;", "onBackPressed", "AuthEmailScreen", "(Lav3;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", "submittedEmail", "emailInput", "isValidEmail", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthEmailScreenKt {
    /* JADX WARN: Code restructure failed: missing block: B:112:0x062a, code lost:
    
        if (r8.m11836h(r0) == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x063f, code lost:
    
        if (r7 == r69) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0478, code lost:
    
        if (r15 == r6) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x053d, code lost:
    
        if (r6 == r3) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthEmailScreen(av3 av3Var, EmailAuthViewModel emailAuthViewModel, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function1<? super String, Unit> function13;
        int i4;
        Function2<? super String, ? super String, Unit> function22;
        int i5;
        Function1<? super String, Unit> function14;
        Function1<? super String, Unit> function15;
        Function2<? super String, ? super String, Unit> function23;
        Function0<Unit> function02;
        gp0 gp0Var;
        t05 m11860u;
        Function1<? super String, Unit> function16;
        Function1<? super String, Unit> function17;
        Function2<? super String, ? super String, Unit> function24;
        Function0<Unit> function03;
        Function1<? super String, Unit> function18;
        Function1<? super String, Unit> function19;
        Function2<? super String, ? super String, Unit> function25;
        EmailAuthViewModel emailAuthViewModel2;
        av3 av3Var3;
        EmailAuthViewModel emailAuthViewModel3;
        uy3 uy3Var;
        Function1<? super String, Unit> function110;
        Function1<? super String, Unit> function111;
        Function2<? super String, ? super String, Unit> function26;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        DpSize dpSize;
        xu3 xu3Var;
        gp0 gp0Var2;
        boolean z;
        boolean z2;
        Object obj6;
        boolean z3;
        int i6;
        EmailAuthViewModel emailAuthViewModel4 = emailAuthViewModel;
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(868450285);
        int i7 = i2 & 1;
        int i8 = 2;
        if (i7 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var3.m11832f(emailAuthViewModel4) : gp0Var3.m11836h(emailAuthViewModel4)) {
                    i6 = 32;
                    i3 |= i6;
                }
            }
            i6 = 16;
            i3 |= i6;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= gp0Var3.m11836h(function1) ? y13.f42929j : 128;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function13 = function12;
            i3 |= gp0Var3.m11836h(function13) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function22 = function2;
                i3 |= gp0Var3.m11836h(function22) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                int i11 = 0;
                int i12 = 1;
                if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                    gp0Var3.m11823a0();
                    int i13 = i & 1;
                    xu3 xu3Var2 = xu3.f42743d;
                    Object obj7 = xo0.f42596a;
                    if (i13 == 0 || gp0Var3.m11801C()) {
                        av3 av3Var4 = i7 != 0 ? xu3Var2 : av3Var2;
                        if ((i2 & 2) != 0) {
                            mp6 m19815a = uh3.m19815a(gp0Var3);
                            if (m19815a == null) {
                                ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                return;
                            }
                            emailAuthViewModel4 = (EmailAuthViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var3), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var3);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            Object m11815Q = gp0Var3.m11815Q();
                            if (m11815Q == obj7) {
                                m11815Q = new C3693st(i11);
                                gp0Var3.m11851o0(m11815Q);
                            }
                            function16 = (Function1) m11815Q;
                        } else {
                            function16 = function1;
                        }
                        if (i10 != 0) {
                            Object m11815Q2 = gp0Var3.m11815Q();
                            if (m11815Q2 == obj7) {
                                m11815Q2 = new C3693st(i12);
                                gp0Var3.m11851o0(m11815Q2);
                            }
                            function17 = (Function1) m11815Q2;
                        } else {
                            function17 = function12;
                        }
                        if (i4 != 0) {
                            Object m11815Q3 = gp0Var3.m11815Q();
                            if (m11815Q3 == obj7) {
                                m11815Q3 = new C3601qo(i8);
                                gp0Var3.m11851o0(m11815Q3);
                            }
                            function24 = (Function2) m11815Q3;
                        } else {
                            function24 = function2;
                        }
                        if ((i2 & 32) != 0) {
                            Object m11815Q4 = gp0Var3.m11815Q();
                            if (m11815Q4 == obj7) {
                                m11815Q4 = new C3951zn(27);
                                gp0Var3.m11851o0(m11815Q4);
                            }
                            function18 = function16;
                            function19 = function17;
                            function25 = function24;
                            function03 = (Function0) m11815Q4;
                        } else {
                            function03 = function0;
                            function18 = function16;
                            function19 = function17;
                            function25 = function24;
                        }
                        emailAuthViewModel2 = emailAuthViewModel4;
                        av3Var3 = av3Var4;
                    } else {
                        gp0Var3.m11820Y();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        av3 av3Var5 = av3Var2;
                        emailAuthViewModel2 = emailAuthViewModel4;
                        av3Var3 = av3Var5;
                        function18 = function1;
                        function03 = function0;
                        function25 = function22;
                        function19 = function13;
                    }
                    gp0Var3.m11856r();
                    WindowGuardsKt.ObscuredTouchFilter(gp0Var3, 0);
                    uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel2.isLoading(), gp0Var3);
                    uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel2.getErrorMessage(), gp0Var3);
                    Object[] objArr = new Object[0];
                    Object m11815Q5 = gp0Var3.m11815Q();
                    if (m11815Q5 == obj7) {
                        m11815Q5 = new C3951zn(28);
                        gp0Var3.m11851o0(m11815Q5);
                    }
                    uy3 uy3Var2 = (uy3) qa4.m18191v(objArr, (Function0) m11815Q5, gp0Var3);
                    Unit unit = Unit.f27308a;
                    int i14 = (i3 & 112) ^ 48;
                    boolean m11832f = ((i3 & 896) == 256) | ((i14 > 32 && gp0Var3.m11836h(emailAuthViewModel2)) || (i3 & 48) == 32) | gp0Var3.m11832f(uy3Var2) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384);
                    Object m11815Q6 = gp0Var3.m11815Q();
                    if (m11832f || m11815Q6 == obj7) {
                        emailAuthViewModel3 = emailAuthViewModel2;
                        uy3Var = uy3Var2;
                        m11815Q6 = new AuthEmailScreenKt$AuthEmailScreen$5$1(emailAuthViewModel3, function18, function19, function25, uy3Var, null);
                        function110 = function18;
                        function111 = function19;
                        function26 = function25;
                        gp0Var3.m11851o0(m11815Q6);
                    } else {
                        emailAuthViewModel3 = emailAuthViewModel2;
                        uy3Var = uy3Var2;
                        function110 = function18;
                        function111 = function19;
                        function26 = function25;
                    }
                    tj1.m19490d(gp0Var3, unit, (Function2) m11815Q6);
                    Object obj8 = (nq5) gp0Var3.m11840j(AbstractC0421m.f4878p);
                    Object m11815Q7 = gp0Var3.m11815Q();
                    if (m11815Q7 == obj7) {
                        m11815Q7 = new g02();
                        gp0Var3.m11851o0(m11815Q7);
                    }
                    g02 g02Var = (g02) m11815Q7;
                    Object[] objArr2 = new Object[0];
                    Object m11815Q8 = gp0Var3.m11815Q();
                    if (m11815Q8 == obj7) {
                        m11815Q8 = new C3951zn(29);
                        gp0Var3.m11851o0(m11815Q8);
                    }
                    uy3 uy3Var3 = (uy3) qa4.m18191v(objArr2, (Function0) m11815Q8, gp0Var3);
                    Object[] objArr3 = new Object[0];
                    Object m11815Q9 = gp0Var3.m11815Q();
                    if (m11815Q9 == obj7) {
                        obj = obj8;
                        m11815Q9 = new C3730tt(0);
                        gp0Var3.m11851o0(m11815Q9);
                    } else {
                        obj = obj8;
                    }
                    uy3 uy3Var4 = (uy3) qa4.m18191v(objArr3, (Function0) m11815Q9, gp0Var3);
                    String AuthEmailScreen$lambda$12 = AuthEmailScreen$lambda$12(uy3Var3);
                    boolean m11832f2 = gp0Var3.m11832f(uy3Var3) | gp0Var3.m11832f(uy3Var4);
                    int i15 = i3;
                    Object m11815Q10 = gp0Var3.m11815Q();
                    if (m11832f2 || m11815Q10 == obj7) {
                        m11815Q10 = new AuthEmailScreenKt$AuthEmailScreen$6$1(uy3Var3, uy3Var4, null);
                        gp0Var3.m11851o0(m11815Q10);
                    }
                    tj1.m19490d(gp0Var3, AuthEmailScreen$lambda$12, (Function2) m11815Q10);
                    Object m11815Q11 = gp0Var3.m11815Q();
                    if (m11815Q11 == obj7) {
                        m11815Q11 = new AuthEmailScreenKt$AuthEmailScreen$7$1(g02Var, null);
                        gp0Var3.m11851o0(m11815Q11);
                    }
                    tj1.m19490d(gp0Var3, unit, (Function2) m11815Q11);
                    FillElement fillElement = AbstractC0119b.f2069c;
                    av3 then = av3Var3.then(fillElement);
                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                    int hashCode = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l = gp0Var3.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                    vo0.f40536a.getClass();
                    Function0 function04 = C0370d.f4407b;
                    gp0Var3.m11839i0();
                    av3 av3Var6 = av3Var3;
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function04);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    Function2 function27 = C0370d.f4412g;
                    ha4.m12129z(gp0Var3, m20769d, function27);
                    Function2 function28 = C0370d.f4411f;
                    ha4.m12129z(gp0Var3, m11844l, function28);
                    Integer valueOf = Integer.valueOf(hashCode);
                    Function2 function29 = C0370d.f4415j;
                    ha4.m12122s(gp0Var3, valueOf, function29);
                    Function1 function112 = C0370d.f4416k;
                    ha4.m12126w(gp0Var3, function112);
                    Function2 function210 = C0370d.f4409d;
                    ha4.m12129z(gp0Var3, m1010d, function210);
                    long j = wk0.f41513f;
                    gf2 gf2Var = np3.f32564O;
                    av3 then2 = nx3.m17272q(xu3Var2, j, gf2Var).then(fillElement);
                    DpSize dpSize2 = DpSize.INSTANCE;
                    av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize2.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize2.m22710getLargeD9Ej5fM(), 1);
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 54);
                    int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l2 = gp0Var3.m11844l();
                    av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                    gp0Var3.m11839i0();
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function04);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    ha4.m12129z(gp0Var3, m17638a, function27);
                    ha4.m12129z(gp0Var3, m11844l2, function28);
                    db0.m9173w(hashCode2, gp0Var3, function29, gp0Var3, function112);
                    ha4.m12129z(gp0Var3, m1010d2, function210);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                    EmailAuthViewModel emailAuthViewModel5 = emailAuthViewModel3;
                    Object obj9 = obj;
                    Object obj10 = uy3Var;
                    h76.m12055d("Continue with email", AbstractC0119b.m639r(xu3Var2, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getExtraLargeTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443), gp0Var3, 6, 0, 131064);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22706getExtraLargeD9Ej5fM()));
                    av3 m11344y = fp2.m11344y(AbstractC0119b.m626e(xu3Var2, 1.0f), g02Var);
                    String AuthEmailScreen$lambda$122 = AuthEmailScreen$lambda$12(uy3Var3);
                    boolean z4 = !AuthEmailScreen$lambda$4(m980b);
                    t13 t13Var = new t13(6, 7, 115);
                    boolean m11832f3 = gp0Var3.m11832f(obj9) | gp0Var3.m11832f(uy3Var4) | gp0Var3.m11832f(m980b) | gp0Var3.m11832f(obj10) | gp0Var3.m11832f(uy3Var3) | ((i14 > 32 && gp0Var3.m11836h(emailAuthViewModel5)) || (i15 & 48) == 32);
                    Object m11815Q12 = gp0Var3.m11815Q();
                    if (m11832f3) {
                        obj2 = obj7;
                    } else {
                        obj2 = obj7;
                        obj3 = m11815Q12;
                    }
                    C3769ut c3769ut = new C3769ut(0);
                    c3769ut.f39800e = obj9;
                    c3769ut.f39801i = emailAuthViewModel5;
                    c3769ut.f39802v = uy3Var4;
                    c3769ut.f39803w = m980b;
                    c3769ut.f39797A = uy3Var3;
                    c3769ut.f39798B = obj10;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(c3769ut);
                    obj3 = c3769ut;
                    r13 r13Var = new r13((Function1) obj3, null, 62);
                    Object obj11 = obj2;
                    m46 m909e = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var3, 2147477244);
                    e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                    boolean m11832f4 = gp0Var3.m11832f(uy3Var3) | gp0Var3.m11832f(m980b2) | ((i14 > 32 && gp0Var3.m11836h(emailAuthViewModel5)) || (i15 & 48) == 32);
                    Object m11815Q13 = gp0Var3.m11815Q();
                    if (m11832f4) {
                        obj4 = obj11;
                    } else {
                        obj4 = obj11;
                        obj5 = m11815Q13;
                    }
                    C3385l5 c3385l5 = new C3385l5(4);
                    c3385l5.f29830e = emailAuthViewModel5;
                    c3385l5.f29831i = uy3Var3;
                    c3385l5.f29832v = m980b2;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(c3385l5);
                    obj5 = c3385l5;
                    Object obj12 = obj4;
                    vb4.m20016a(AuthEmailScreen$lambda$122, (Function1) obj5, m11344y, z4, null, null, ComposableSingletons$AuthEmailScreenKt.INSTANCE.getLambda$2099831448$ui(), null, false, null, t13Var, r13Var, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var3, 12582912, 12779520, 1867632);
                    gp0 gp0Var4 = gp0Var3;
                    xp5.m20989u(dpSize2, xu3Var2, gp0Var4);
                    if (AuthEmailScreen$lambda$5(m980b2) != null) {
                        gp0Var4.m11831e0(-127326805);
                        String AuthEmailScreen$lambda$5 = AuthEmailScreen$lambda$5(m980b2);
                        AuthEmailScreen$lambda$5.getClass();
                        dpSize = dpSize2;
                        xu3Var = xu3Var2;
                        h76.m12055d(AuthEmailScreen$lambda$5, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var4, 0, 0, 130042);
                        gp0 gp0Var5 = gp0Var4;
                        gp0Var5.m11854q(false);
                        gp0Var2 = gp0Var5;
                    } else {
                        dpSize = dpSize2;
                        xu3Var = xu3Var2;
                        gp0Var4.m11831e0(-127122639);
                        gp0Var4.m11854q(false);
                        gp0Var2 = gp0Var4;
                    }
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
                    av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                    boolean z5 = AuthEmailScreen$lambda$15(uy3Var4) && !AuthEmailScreen$lambda$4(m980b);
                    boolean m11832f5 = gp0Var2.m11832f(obj9) | gp0Var2.m11832f(obj10) | gp0Var2.m11832f(uy3Var3);
                    if (i14 > 32) {
                        emailAuthViewModel4 = emailAuthViewModel5;
                    } else {
                        emailAuthViewModel4 = emailAuthViewModel5;
                    }
                    if ((i15 & 48) != 32) {
                        z = false;
                        z2 = m11832f5 | z;
                        Object m11815Q14 = gp0Var2.m11815Q();
                        if (!z2) {
                            obj6 = m11815Q14;
                        }
                        C3203jn c3203jn = new C3203jn(2);
                        c3203jn.f25945w = obj9;
                        c3203jn.f25942e = emailAuthViewModel4;
                        c3203jn.f25944v = uy3Var3;
                        c3203jn.f25943i = obj10;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3203jn);
                        obj6 = c3203jn;
                        gp0 gp0Var6 = gp0Var2;
                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e, z5, "Continue", 0L, 0L, 0L, 0L, null, (Function0) obj6, gp0Var6, 390, 248);
                        gp0 gp0Var7 = gp0Var6;
                        nf4.m16947b(gp0Var7, ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true));
                        gp0Var7.m11854q(true);
                        if (AuthEmailScreen$lambda$4(m980b)) {
                            z3 = 1;
                            gp0Var7.m11831e0(-1020952389);
                            gp0Var7.m11854q(false);
                        } else {
                            gp0Var7.m11831e0(-1021227235);
                            av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                            qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                            int hashCode3 = Long.hashCode(gp0Var7.f19555T);
                            gj4 m11844l3 = gp0Var7.m11844l();
                            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var7, m17272q);
                            gp0Var7.m11839i0();
                            if (gp0Var7.f19554S) {
                                gp0Var7.m11842k(function04);
                            } else {
                                gp0Var7.m11857r0();
                            }
                            ha4.m12129z(gp0Var7, m20769d2, function27);
                            ha4.m12129z(gp0Var7, m11844l3, function28);
                            db0.m9173w(hashCode3, gp0Var7, function29, gp0Var7, function112);
                            ha4.m12129z(gp0Var7, m1010d3, function210);
                            LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var7, 0, 7);
                            z3 = 1;
                            gp0Var7.m11854q(true);
                            gp0Var7.m11854q(false);
                        }
                        gp0Var7.m11854q(z3);
                        av3Var2 = av3Var6;
                        function02 = function03;
                        function14 = function110;
                        function15 = function111;
                        function23 = function26;
                        i5 = z3;
                        gp0Var = gp0Var7;
                    }
                    z = true;
                    z2 = m11832f5 | z;
                    Object m11815Q142 = gp0Var2.m11815Q();
                    if (!z2) {
                    }
                    C3203jn c3203jn2 = new C3203jn(2);
                    c3203jn2.f25945w = obj9;
                    c3203jn2.f25942e = emailAuthViewModel4;
                    c3203jn2.f25944v = uy3Var3;
                    c3203jn2.f25943i = obj10;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c3203jn2);
                    obj6 = c3203jn2;
                    gp0 gp0Var62 = gp0Var2;
                    ButtonComponentsKt.m22732AuthButtonNikODws(m626e, z5, "Continue", 0L, 0L, 0L, 0L, null, (Function0) obj6, gp0Var62, 390, 248);
                    gp0 gp0Var72 = gp0Var62;
                    nf4.m16947b(gp0Var72, ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true));
                    gp0Var72.m11854q(true);
                    if (AuthEmailScreen$lambda$4(m980b)) {
                    }
                    gp0Var72.m11854q(z3);
                    av3Var2 = av3Var6;
                    function02 = function03;
                    function14 = function110;
                    function15 = function111;
                    function23 = function26;
                    i5 = z3;
                    gp0Var = gp0Var72;
                } else {
                    i5 = 1;
                    gp0Var3.m11820Y();
                    function14 = function1;
                    function15 = function12;
                    function23 = function2;
                    function02 = function0;
                    gp0Var = gp0Var3;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C3762un c3762un = new C3762un(i5);
                    c3762un.f39696A = av3Var2;
                    c3762un.f39697B = emailAuthViewModel4;
                    c3762un.f39701e = function14;
                    c3762un.f39698L = function15;
                    c3762un.f39699M = function23;
                    c3762un.f39702i = function02;
                    c3762un.f39703v = i;
                    c3762un.f39704w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3762un;
                    return;
                }
                return;
            }
            function22 = function2;
            int i112 = 0;
            int i122 = 1;
            if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function13 = function12;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function22 = function2;
        int i1122 = 0;
        int i1222 = 1;
        if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthEmailScreen$lambda$11$0() {
        return AbstractC0302h.m985g("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AuthEmailScreen$lambda$12(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthEmailScreen$lambda$14$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    private static final boolean AuthEmailScreen$lambda$15(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthEmailScreen$lambda$16(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$19$0$0$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, uy3 uy3Var2, uy3 uy3Var3, q13 q13Var) {
        q13Var.getClass();
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        if (AuthEmailScreen$lambda$15(uy3Var) && !AuthEmailScreen$lambda$4(zt5Var)) {
            uy3Var3.setValue(StringsKt.m15189h0(AuthEmailScreen$lambda$12(uy3Var2)).toString());
            emailAuthViewModel.checkUserStatus(StringsKt.m15189h0(AuthEmailScreen$lambda$12(uy3Var2)).toString());
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$19$0$1$0(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AuthEmailScreen$lambda$5(zt5Var) != null) {
            emailAuthViewModel.clearError();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$19$0$2$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, uy3 uy3Var2) {
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        uy3Var2.setValue(StringsKt.m15189h0(AuthEmailScreen$lambda$12(uy3Var)).toString());
        emailAuthViewModel.checkUserStatus(StringsKt.m15189h0(AuthEmailScreen$lambda$12(uy3Var)).toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$2$0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailScreen$lambda$20(av3 av3Var, EmailAuthViewModel emailAuthViewModel, Function1 function1, Function1 function12, Function2 function2, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AuthEmailScreen(av3Var, emailAuthViewModel, function1, function12, function2, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AuthEmailScreen$lambda$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String AuthEmailScreen$lambda$5(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthEmailScreen$lambda$6$0() {
        return AbstractC0302h.m985g("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AuthEmailScreen$lambda$7(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1", m19201f = "AuthEmailSignInScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1(EmailAuthViewModel emailAuthViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13886d = emailAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1(this.f13886d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f13886d.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1", m19201f = "AuthEmailSignInScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_AMHARIC_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13887d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13888e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13889i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13888e = emailAuthViewModel;
        this.f13889i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1(this.f13888e, this.f13889i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13887d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> signInSuccess = this.f13888e.getSignInSuccess();
            C3784v6 c3784v6 = new C3784v6(2);
            c3784v6.f40137e = this.f13889i;
            VarHandle.storeStoreFence();
            this.f13887d = 1;
            if (signInSuccess.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1", m19201f = "AuthEmailSignInScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TURKMEN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13890d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13891e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13892i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13891e = emailAuthViewModel;
        this.f13892i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1(this.f13891e, this.f13892i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13890d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> otpRequired = this.f13891e.getOtpRequired();
            C3784v6 c3784v6 = new C3784v6(3);
            c3784v6.f40137e = this.f13892i;
            VarHandle.storeStoreFence();
            this.f13890d = 1;
            if (otpRequired.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1.java =====
package com.wispr.p010ui.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1", m19201f = "AuthEmailSignInScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f13893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13893d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1(this.f13893d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f13893d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignInScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.C0287v;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2392g4;
import p000.C3203jn;
import p000.C3669s8;
import p000.C3693st;
import p000.C3730tt;
import p000.C3844wt;
import p000.C3882xt;
import p000.C3958zu;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ih4;
import p000.ls2;
import p000.m46;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nq5;
import p000.nx3;
import p000.ol0;
import p000.q13;
import p000.q71;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.r13;
import p000.ra0;
import p000.t05;
import p000.t10;
import p000.t13;
import p000.tf6;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aq\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function0;", "", "onSignInSuccess", "onOtpRequired", "Lkotlin/Function1;", "onNavigateToForgotPassword", "onBackPressed", "AuthEmailSignInScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", C3958zu.f44749f, "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthEmailSignInScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthEmailSignInScreen(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0<Unit> function0, Function0<Unit> function02, Function1<? super String, Unit> function1, Function0<Unit> function03, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function04;
        int i4;
        int i5;
        EmailAuthViewModel emailAuthViewModel2;
        Function0<Unit> function05;
        Function0<Unit> function06;
        Function1<? super String, Unit> function12;
        Function0<Unit> function07;
        gp0 gp0Var;
        t05 m11860u;
        EmailAuthViewModel emailAuthViewModel3;
        Function0<Unit> function08;
        Function0<Unit> function09;
        Function1<? super String, Unit> function13;
        Function0<Unit> function010;
        int i6;
        Function0<Unit> function011;
        EmailAuthViewModel emailAuthViewModel4;
        av3 av3Var3;
        int i7;
        int i8;
        boolean z;
        boolean z2;
        tf6 tf6Var;
        uy3 uy3Var;
        Object obj;
        int i9;
        int i10;
        boolean z3;
        boolean z4;
        tf6 tf6Var2;
        int i11;
        uy3 uy3Var2;
        Object obj2;
        uy3 uy3Var3;
        boolean z5;
        tf6 tf6Var3;
        Function1<? super String, Unit> function14;
        Object obj3;
        DpSize dpSize;
        xu3 xu3Var;
        boolean z6;
        gp0 gp0Var2;
        boolean m11832f;
        Object obj4;
        int i12;
        str.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-1857934029);
        int i13 = i2 & 1;
        int i14 = 2;
        if (i13 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var3.m11832f(emailAuthViewModel) : gp0Var3.m11836h(emailAuthViewModel)) {
                    i12 = y13.f42929j;
                    i3 |= i12;
                }
            }
            i12 = 128;
            i3 |= i12;
        }
        int i15 = i2 & 8;
        if (i15 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 2048 : 1024;
        }
        int i16 = i2 & 16;
        if (i16 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function04 = function02;
            i3 |= gp0Var3.m11836h(function04) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= gp0Var3.m11836h(function1) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            }
            int i17 = 1;
            if (gp0Var3.m11817V(i3 & 1, (i3 & 74899) == 74898)) {
                i5 = 0;
                gp0Var3.m11820Y();
                emailAuthViewModel2 = emailAuthViewModel;
                function05 = function0;
                function06 = function02;
                function12 = function1;
                function07 = function03;
                gp0Var = gp0Var3;
            } else {
                gp0Var3.m11823a0();
                int i18 = i & 1;
                xu3 xu3Var2 = xu3.f42743d;
                int i19 = 3;
                tf6 tf6Var4 = xo0.f42596a;
                if (i18 == 0 || gp0Var3.m11801C()) {
                    av3 av3Var4 = i13 != 0 ? xu3Var2 : av3Var2;
                    if ((i2 & 4) != 0) {
                        mp6 m19815a = uh3.m19815a(gp0Var3);
                        if (m19815a == null) {
                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        } else {
                            emailAuthViewModel3 = (EmailAuthViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var3), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var3);
                            i3 &= -897;
                        }
                    } else {
                        emailAuthViewModel3 = emailAuthViewModel;
                    }
                    if (i15 != 0) {
                        Object m11815Q = gp0Var3.m11815Q();
                        if (m11815Q == tf6Var4) {
                            m11815Q = new C3730tt(i17);
                            gp0Var3.m11851o0(m11815Q);
                        }
                        function08 = (Function0) m11815Q;
                    } else {
                        function08 = function0;
                    }
                    if (i16 != 0) {
                        Object m11815Q2 = gp0Var3.m11815Q();
                        if (m11815Q2 == tf6Var4) {
                            m11815Q2 = new C3730tt(i14);
                            gp0Var3.m11851o0(m11815Q2);
                        }
                        function09 = (Function0) m11815Q2;
                    } else {
                        function09 = function02;
                    }
                    if (i4 != 0) {
                        Object m11815Q3 = gp0Var3.m11815Q();
                        if (m11815Q3 == tf6Var4) {
                            m11815Q3 = new C3693st(i14);
                            gp0Var3.m11851o0(m11815Q3);
                        }
                        function13 = (Function1) m11815Q3;
                    } else {
                        function13 = function1;
                    }
                    if ((i2 & 64) != 0) {
                        Object m11815Q4 = gp0Var3.m11815Q();
                        if (m11815Q4 == tf6Var4) {
                            m11815Q4 = new C3730tt(i19);
                            gp0Var3.m11851o0(m11815Q4);
                        }
                        function010 = (Function0) m11815Q4;
                    } else {
                        function010 = function03;
                    }
                    i6 = i3;
                    function011 = function08;
                    emailAuthViewModel4 = emailAuthViewModel3;
                    av3Var3 = av3Var4;
                } else {
                    gp0Var3.m11820Y();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    function010 = function03;
                    av3Var3 = av3Var2;
                    i6 = i3;
                    function09 = function04;
                    emailAuthViewModel4 = emailAuthViewModel;
                    function011 = function0;
                    function13 = function1;
                }
                gp0Var3.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var3, 0);
                WindowGuardsKt.SecureWindow(gp0Var3, 0);
                uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel4.isLoading(), gp0Var3);
                uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel4.getErrorMessage(), gp0Var3);
                Unit unit = Unit.f27308a;
                int i20 = (i6 & 896) ^ 384;
                boolean z7 = (i20 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256;
                Object m11815Q5 = gp0Var3.m11815Q();
                Function1<? super String, Unit> function15 = function13;
                if (z7 || m11815Q5 == tf6Var4) {
                    m11815Q5 = new AuthEmailSignInScreenKt$AuthEmailSignInScreen$5$1(emailAuthViewModel4, null);
                    gp0Var3.m11851o0(m11815Q5);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q5);
                boolean z8 = ((i20 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256) | ((i6 & 7168) == 2048);
                Object m11815Q6 = gp0Var3.m11815Q();
                if (z8 || m11815Q6 == tf6Var4) {
                    m11815Q6 = new AuthEmailSignInScreenKt$AuthEmailSignInScreen$6$1(emailAuthViewModel4, function011, null);
                    gp0Var3.m11851o0(m11815Q6);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q6);
                boolean z9 = ((i20 > 256 && gp0Var3.m11836h(emailAuthViewModel4)) || (i6 & 384) == 256) | ((57344 & i6) == 16384);
                Object m11815Q7 = gp0Var3.m11815Q();
                if (z9 || m11815Q7 == tf6Var4) {
                    m11815Q7 = new AuthEmailSignInScreenKt$AuthEmailSignInScreen$7$1(emailAuthViewModel4, function09, null);
                    gp0Var3.m11851o0(m11815Q7);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q7);
                nq5 nq5Var = (nq5) gp0Var3.m11840j(AbstractC0421m.f4878p);
                Object m11815Q8 = gp0Var3.m11815Q();
                if (m11815Q8 == tf6Var4) {
                    m11815Q8 = new g02();
                    gp0Var3.m11851o0(m11815Q8);
                }
                g02 g02Var = (g02) m11815Q8;
                Object m11815Q9 = gp0Var3.m11815Q();
                if (m11815Q9 == tf6Var4) {
                    m11815Q9 = AbstractC0302h.m985g("");
                    gp0Var3.m11851o0(m11815Q9);
                }
                uy3 uy3Var4 = (uy3) m11815Q9;
                Object m11815Q10 = gp0Var3.m11815Q();
                if (m11815Q10 == tf6Var4) {
                    i7 = i20;
                    m11815Q10 = new AuthEmailSignInScreenKt$AuthEmailSignInScreen$8$1(g02Var, null);
                    gp0Var3.m11851o0(m11815Q10);
                } else {
                    i7 = i20;
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q10);
                FillElement fillElement = AbstractC0119b.f2069c;
                av3 then = av3Var3.then(fillElement);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                av3 av3Var5 = av3Var3;
                int hashCode = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l = gp0Var3.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                vo0.f40536a.getClass();
                Function0 function012 = C0370d.f4407b;
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function012);
                } else {
                    gp0Var3.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var3, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var3, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var3, valueOf, function23);
                Function1 function16 = C0370d.f4416k;
                ha4.m12126w(gp0Var3, function16);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var3, m1010d, function24);
                int i21 = wk0.f41521n;
                int i22 = i6;
                long j = wk0.f41513f;
                gf2 gf2Var = np3.f32564O;
                EmailAuthViewModel emailAuthViewModel5 = emailAuthViewModel4;
                av3 then2 = nx3.m17272q(xu3Var2, j, gf2Var).then(fillElement);
                DpSize dpSize2 = DpSize.INSTANCE;
                Function0<Unit> function013 = function011;
                Function0<Unit> function014 = function09;
                av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize2.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize2.m22710getLargeD9Ej5fM(), 1);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 54);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function012);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function16);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                av3 m639r = AbstractC0119b.m639r(xu3Var2, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11);
                c86 extraLargeTextStyle = TypeKt.getExtraLargeTextStyle();
                b22 b22Var = b22.f7394N;
                int i23 = 3;
                h76.m12055d("Sign in", m639r, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(extraLargeTextStyle, 0L, 0L, b22Var, null, 0L, 0L, null, 16744443), gp0Var3, 6, 0, 131064);
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22715getSmallD9Ej5fM()));
                int i24 = i7;
                h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var3, (i22 >> 3) & 14, 0, 130042);
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22706getExtraLargeD9Ej5fM()));
                av3 m11344y = fp2.m11344y(AbstractC0119b.m626e(xu3Var2, 1.0f), g02Var);
                String AuthEmailSignInScreen$lambda$11 = AuthEmailSignInScreen$lambda$11(uy3Var4);
                boolean z10 = !AuthEmailSignInScreen$lambda$4(m980b);
                ih4 ih4Var = new ih4();
                int i25 = 7;
                t13 t13Var = new t13(i25, i25, 115);
                boolean m11832f2 = gp0Var3.m11832f(nq5Var) | gp0Var3.m11832f(m980b);
                if (i24 <= 256 || !gp0Var3.m11836h(emailAuthViewModel5)) {
                    i8 = i22;
                    if ((i8 & 384) != 256) {
                        z = false;
                        boolean z11 = m11832f2 | z;
                        int i26 = i8 & 112;
                        z2 = z11 | (i26 != 32);
                        Object m11815Q11 = gp0Var3.m11815Q();
                        if (z2) {
                            tf6Var = tf6Var4;
                            if (m11815Q11 != tf6Var) {
                                uy3Var = uy3Var4;
                                obj = m11815Q11;
                                tf6 tf6Var5 = tf6Var;
                                r13 r13Var = new r13((Function1) obj, null, 62);
                                uy3 uy3Var5 = uy3Var;
                                i9 = i8;
                                m46 m909e = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var3, 2147477244);
                                e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                                boolean m11832f3 = gp0Var3.m11832f(m980b2);
                                if (i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) {
                                    i10 = i9;
                                    if ((i10 & 384) != 256) {
                                        z3 = false;
                                        z4 = m11832f3 | z3;
                                        Object m11815Q12 = gp0Var3.m11815Q();
                                        if (z4) {
                                            tf6Var2 = tf6Var5;
                                            if (m11815Q12 != tf6Var2) {
                                                uy3Var2 = uy3Var5;
                                                i11 = 0;
                                                obj2 = m11815Q12;
                                                uy3Var3 = uy3Var2;
                                                tf6 tf6Var6 = tf6Var2;
                                                int i27 = i10;
                                                vb4.m20016a(AuthEmailSignInScreen$lambda$11, (Function1) obj2, m11344y, z10, null, null, ComposableSingletons$AuthEmailSignInScreenKt.INSTANCE.m22811getLambda$387466072$ui(), null, false, ih4Var, t13Var, r13Var, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var3, 12582912, 12779520, 1851248);
                                                AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                                                t10 t10Var = g26.f18688V;
                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
                                                av3 m620b = columnScopeInstance.m620b(xu3Var2, t10Var);
                                                boolean z12 = !AuthEmailSignInScreen$lambda$4(m980b);
                                                z5 = ((i27 & 458752) == 131072) | (i26 == 32);
                                                Object m11815Q13 = gp0Var3.m11815Q();
                                                if (z5) {
                                                    tf6Var3 = tf6Var6;
                                                } else {
                                                    tf6Var3 = tf6Var6;
                                                    if (m11815Q13 != tf6Var3) {
                                                        function14 = function15;
                                                        obj3 = m11815Q13;
                                                        tf6 tf6Var7 = tf6Var3;
                                                        Function1<? super String, Unit> function17 = function14;
                                                        h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b, z12, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                                                        gp0 gp0Var4 = gp0Var3;
                                                        xp5.m20989u(dpSize2, xu3Var2, gp0Var4);
                                                        if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                                                            gp0Var4.m11831e0(1652989805);
                                                            String AuthEmailSignInScreen$lambda$5 = AuthEmailSignInScreen$lambda$5(m980b2);
                                                            AuthEmailSignInScreen$lambda$5.getClass();
                                                            dpSize = dpSize2;
                                                            xu3Var = xu3Var2;
                                                            h76.m12055d(AuthEmailSignInScreen$lambda$5, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var4, 0, 0, 130042);
                                                            gp0 gp0Var5 = gp0Var4;
                                                            z6 = false;
                                                            gp0Var5.m11854q(false);
                                                            gp0Var2 = gp0Var5;
                                                        } else {
                                                            dpSize = dpSize2;
                                                            xu3Var = xu3Var2;
                                                            z6 = false;
                                                            gp0Var4.m11831e0(1653193971);
                                                            gp0Var4.m11854q(false);
                                                            gp0Var2 = gp0Var4;
                                                        }
                                                        xu3 xu3Var3 = xu3Var;
                                                        nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var3, dpSize.m22706getExtraLargeD9Ej5fM()));
                                                        boolean z13 = z6;
                                                        av3 m626e = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                                        boolean z14 = (!StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3)) || AuthEmailSignInScreen$lambda$4(m980b)) ? z13 : true;
                                                        m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i27 & 384) != 256) ? z13 : true) | (i26 != 32 ? true : z13);
                                                        Object m11815Q14 = gp0Var2.m11815Q();
                                                        if (!m11832f || m11815Q14 == tf6Var7) {
                                                            C3203jn c3203jn = new C3203jn(i23);
                                                            c3203jn.f25945w = nq5Var;
                                                            c3203jn.f25942e = emailAuthViewModel5;
                                                            c3203jn.f25944v = str;
                                                            c3203jn.f25943i = uy3Var3;
                                                            VarHandle.storeStoreFence();
                                                            gp0Var2.m11851o0(c3203jn);
                                                            obj4 = c3203jn;
                                                        } else {
                                                            obj4 = m11815Q14;
                                                        }
                                                        gp0 gp0Var6 = gp0Var2;
                                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var6, 390, 248);
                                                        gp0 gp0Var7 = gp0Var6;
                                                        nf4.m16947b(gp0Var7, columnScopeInstance.m621c(xu3Var3, 1.0f, true));
                                                        gp0Var7.m11854q(true);
                                                        if (AuthEmailSignInScreen$lambda$4(m980b)) {
                                                            i5 = 0;
                                                            gp0Var7.m11831e0(-1002433463);
                                                            gp0Var7.m11854q(false);
                                                        } else {
                                                            gp0Var7.m11831e0(-1002708309);
                                                            av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                                                            i5 = 0;
                                                            qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                                                            int hashCode3 = Long.hashCode(gp0Var7.f19555T);
                                                            gj4 m11844l3 = gp0Var7.m11844l();
                                                            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var7, m17272q);
                                                            gp0Var7.m11839i0();
                                                            if (gp0Var7.f19554S) {
                                                                gp0Var7.m11842k(function012);
                                                            } else {
                                                                gp0Var7.m11857r0();
                                                            }
                                                            ha4.m12129z(gp0Var7, m20769d2, function2);
                                                            ha4.m12129z(gp0Var7, m11844l3, function22);
                                                            db0.m9173w(hashCode3, gp0Var7, function23, gp0Var7, function16);
                                                            ha4.m12129z(gp0Var7, m1010d3, function24);
                                                            LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var7, 0, 7);
                                                            gp0Var7.m11854q(true);
                                                            gp0Var7.m11854q(false);
                                                        }
                                                        gp0Var7.m11854q(true);
                                                        function07 = function010;
                                                        function05 = function013;
                                                        function06 = function014;
                                                        av3Var2 = av3Var5;
                                                        emailAuthViewModel2 = emailAuthViewModel5;
                                                        function12 = function17;
                                                        gp0Var = gp0Var7;
                                                    }
                                                }
                                                C2392g4 c2392g4 = new C2392g4(12);
                                                function14 = function15;
                                                c2392g4.f18749e = function14;
                                                c2392g4.f18750i = str;
                                                VarHandle.storeStoreFence();
                                                gp0Var3.m11851o0(c2392g4);
                                                obj3 = c2392g4;
                                                tf6 tf6Var72 = tf6Var3;
                                                Function1<? super String, Unit> function172 = function14;
                                                h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b, z12, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                                                gp0 gp0Var42 = gp0Var3;
                                                xp5.m20989u(dpSize2, xu3Var2, gp0Var42);
                                                if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                                                }
                                                xu3 xu3Var32 = xu3Var;
                                                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var32, dpSize.m22706getExtraLargeD9Ej5fM()));
                                                boolean z132 = z6;
                                                av3 m626e2 = AbstractC0119b.m626e(xu3Var32, 1.0f);
                                                if (StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3))) {
                                                }
                                                m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i27 & 384) != 256) ? z132 : true) | (i26 != 32 ? true : z132);
                                                Object m11815Q142 = gp0Var2.m11815Q();
                                                if (m11832f) {
                                                }
                                                C3203jn c3203jn2 = new C3203jn(i23);
                                                c3203jn2.f25945w = nq5Var;
                                                c3203jn2.f25942e = emailAuthViewModel5;
                                                c3203jn2.f25944v = str;
                                                c3203jn2.f25943i = uy3Var3;
                                                VarHandle.storeStoreFence();
                                                gp0Var2.m11851o0(c3203jn2);
                                                obj4 = c3203jn2;
                                                gp0 gp0Var62 = gp0Var2;
                                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var62, 390, 248);
                                                gp0 gp0Var72 = gp0Var62;
                                                nf4.m16947b(gp0Var72, columnScopeInstance.m621c(xu3Var32, 1.0f, true));
                                                gp0Var72.m11854q(true);
                                                if (AuthEmailSignInScreen$lambda$4(m980b)) {
                                                }
                                                gp0Var72.m11854q(true);
                                                function07 = function010;
                                                function05 = function013;
                                                function06 = function014;
                                                av3Var2 = av3Var5;
                                                emailAuthViewModel2 = emailAuthViewModel5;
                                                function12 = function172;
                                                gp0Var = gp0Var72;
                                            }
                                        } else {
                                            tf6Var2 = tf6Var5;
                                        }
                                        i11 = 0;
                                        C3844wt c3844wt = new C3844wt(i11);
                                        c3844wt.f41737e = emailAuthViewModel5;
                                        uy3Var2 = uy3Var5;
                                        c3844wt.f41738i = uy3Var2;
                                        c3844wt.f41739v = m980b2;
                                        VarHandle.storeStoreFence();
                                        gp0Var3.m11851o0(c3844wt);
                                        obj2 = c3844wt;
                                        uy3Var3 = uy3Var2;
                                        tf6 tf6Var62 = tf6Var2;
                                        int i272 = i10;
                                        vb4.m20016a(AuthEmailSignInScreen$lambda$11, (Function1) obj2, m11344y, z10, null, null, ComposableSingletons$AuthEmailSignInScreenKt.INSTANCE.m22811getLambda$387466072$ui(), null, false, ih4Var, t13Var, r13Var, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var3, 12582912, 12779520, 1851248);
                                        AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                                        t10 t10Var2 = g26.f18688V;
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f2043a;
                                        av3 m620b2 = columnScopeInstance2.m620b(xu3Var2, t10Var2);
                                        boolean z122 = !AuthEmailSignInScreen$lambda$4(m980b);
                                        z5 = ((i272 & 458752) == 131072) | (i26 == 32);
                                        Object m11815Q132 = gp0Var3.m11815Q();
                                        if (z5) {
                                        }
                                        C2392g4 c2392g42 = new C2392g4(12);
                                        function14 = function15;
                                        c2392g42.f18749e = function14;
                                        c2392g42.f18750i = str;
                                        VarHandle.storeStoreFence();
                                        gp0Var3.m11851o0(c2392g42);
                                        obj3 = c2392g42;
                                        tf6 tf6Var722 = tf6Var3;
                                        Function1<? super String, Unit> function1722 = function14;
                                        h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b2, z122, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                                        gp0 gp0Var422 = gp0Var3;
                                        xp5.m20989u(dpSize2, xu3Var2, gp0Var422);
                                        if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                                        }
                                        xu3 xu3Var322 = xu3Var;
                                        nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var322, dpSize.m22706getExtraLargeD9Ej5fM()));
                                        boolean z1322 = z6;
                                        av3 m626e22 = AbstractC0119b.m626e(xu3Var322, 1.0f);
                                        if (StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3))) {
                                        }
                                        m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i272 & 384) != 256) ? z1322 : true) | (i26 != 32 ? true : z1322);
                                        Object m11815Q1422 = gp0Var2.m11815Q();
                                        if (m11832f) {
                                        }
                                        C3203jn c3203jn22 = new C3203jn(i23);
                                        c3203jn22.f25945w = nq5Var;
                                        c3203jn22.f25942e = emailAuthViewModel5;
                                        c3203jn22.f25944v = str;
                                        c3203jn22.f25943i = uy3Var3;
                                        VarHandle.storeStoreFence();
                                        gp0Var2.m11851o0(c3203jn22);
                                        obj4 = c3203jn22;
                                        gp0 gp0Var622 = gp0Var2;
                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e22, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var622, 390, 248);
                                        gp0 gp0Var722 = gp0Var622;
                                        nf4.m16947b(gp0Var722, columnScopeInstance2.m621c(xu3Var322, 1.0f, true));
                                        gp0Var722.m11854q(true);
                                        if (AuthEmailSignInScreen$lambda$4(m980b)) {
                                        }
                                        gp0Var722.m11854q(true);
                                        function07 = function010;
                                        function05 = function013;
                                        function06 = function014;
                                        av3Var2 = av3Var5;
                                        emailAuthViewModel2 = emailAuthViewModel5;
                                        function12 = function1722;
                                        gp0Var = gp0Var722;
                                    }
                                } else {
                                    i10 = i9;
                                }
                                z3 = true;
                                z4 = m11832f3 | z3;
                                Object m11815Q122 = gp0Var3.m11815Q();
                                if (z4) {
                                }
                                i11 = 0;
                                C3844wt c3844wt2 = new C3844wt(i11);
                                c3844wt2.f41737e = emailAuthViewModel5;
                                uy3Var2 = uy3Var5;
                                c3844wt2.f41738i = uy3Var2;
                                c3844wt2.f41739v = m980b2;
                                VarHandle.storeStoreFence();
                                gp0Var3.m11851o0(c3844wt2);
                                obj2 = c3844wt2;
                                uy3Var3 = uy3Var2;
                                tf6 tf6Var622 = tf6Var2;
                                int i2722 = i10;
                                vb4.m20016a(AuthEmailSignInScreen$lambda$11, (Function1) obj2, m11344y, z10, null, null, ComposableSingletons$AuthEmailSignInScreenKt.INSTANCE.m22811getLambda$387466072$ui(), null, false, ih4Var, t13Var, r13Var, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var3, 12582912, 12779520, 1851248);
                                AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                                t10 t10Var22 = g26.f18688V;
                                ColumnScopeInstance columnScopeInstance22 = ColumnScopeInstance.f2043a;
                                av3 m620b22 = columnScopeInstance22.m620b(xu3Var2, t10Var22);
                                boolean z1222 = !AuthEmailSignInScreen$lambda$4(m980b);
                                z5 = ((i2722 & 458752) == 131072) | (i26 == 32);
                                Object m11815Q1322 = gp0Var3.m11815Q();
                                if (z5) {
                                }
                                C2392g4 c2392g422 = new C2392g4(12);
                                function14 = function15;
                                c2392g422.f18749e = function14;
                                c2392g422.f18750i = str;
                                VarHandle.storeStoreFence();
                                gp0Var3.m11851o0(c2392g422);
                                obj3 = c2392g422;
                                tf6 tf6Var7222 = tf6Var3;
                                Function1<? super String, Unit> function17222 = function14;
                                h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b22, z1222, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                                gp0 gp0Var4222 = gp0Var3;
                                xp5.m20989u(dpSize2, xu3Var2, gp0Var4222);
                                if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                                }
                                xu3 xu3Var3222 = xu3Var;
                                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var3222, dpSize.m22706getExtraLargeD9Ej5fM()));
                                boolean z13222 = z6;
                                av3 m626e222 = AbstractC0119b.m626e(xu3Var3222, 1.0f);
                                if (StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3))) {
                                }
                                m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i2722 & 384) != 256) ? z13222 : true) | (i26 != 32 ? true : z13222);
                                Object m11815Q14222 = gp0Var2.m11815Q();
                                if (m11832f) {
                                }
                                C3203jn c3203jn222 = new C3203jn(i23);
                                c3203jn222.f25945w = nq5Var;
                                c3203jn222.f25942e = emailAuthViewModel5;
                                c3203jn222.f25944v = str;
                                c3203jn222.f25943i = uy3Var3;
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(c3203jn222);
                                obj4 = c3203jn222;
                                gp0 gp0Var6222 = gp0Var2;
                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e222, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var6222, 390, 248);
                                gp0 gp0Var7222 = gp0Var6222;
                                nf4.m16947b(gp0Var7222, columnScopeInstance22.m621c(xu3Var3222, 1.0f, true));
                                gp0Var7222.m11854q(true);
                                if (AuthEmailSignInScreen$lambda$4(m980b)) {
                                }
                                gp0Var7222.m11854q(true);
                                function07 = function010;
                                function05 = function013;
                                function06 = function014;
                                av3Var2 = av3Var5;
                                emailAuthViewModel2 = emailAuthViewModel5;
                                function12 = function17222;
                                gp0Var = gp0Var7222;
                            }
                        } else {
                            tf6Var = tf6Var4;
                        }
                        C3669s8 c3669s8 = new C3669s8(2);
                        c3669s8.f37294e = nq5Var;
                        c3669s8.f37295i = emailAuthViewModel5;
                        c3669s8.f37296v = str;
                        uy3Var = uy3Var4;
                        c3669s8.f37292A = uy3Var;
                        c3669s8.f37297w = m980b;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c3669s8);
                        obj = c3669s8;
                        tf6 tf6Var52 = tf6Var;
                        r13 r13Var2 = new r13((Function1) obj, null, 62);
                        uy3 uy3Var52 = uy3Var;
                        i9 = i8;
                        m46 m909e2 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var3, 2147477244);
                        e95 defaultRoundedCornerShape2 = ThemeKt.getDefaultRoundedCornerShape();
                        boolean m11832f32 = gp0Var3.m11832f(m980b2);
                        if (i24 > 256) {
                        }
                        i10 = i9;
                        if ((i10 & 384) != 256) {
                        }
                        z3 = true;
                        z4 = m11832f32 | z3;
                        Object m11815Q1222 = gp0Var3.m11815Q();
                        if (z4) {
                        }
                        i11 = 0;
                        C3844wt c3844wt22 = new C3844wt(i11);
                        c3844wt22.f41737e = emailAuthViewModel5;
                        uy3Var2 = uy3Var52;
                        c3844wt22.f41738i = uy3Var2;
                        c3844wt22.f41739v = m980b2;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c3844wt22);
                        obj2 = c3844wt22;
                        uy3Var3 = uy3Var2;
                        tf6 tf6Var6222 = tf6Var2;
                        int i27222 = i10;
                        vb4.m20016a(AuthEmailSignInScreen$lambda$11, (Function1) obj2, m11344y, z10, null, null, ComposableSingletons$AuthEmailSignInScreenKt.INSTANCE.m22811getLambda$387466072$ui(), null, false, ih4Var, t13Var, r13Var2, true, 0, 0, defaultRoundedCornerShape2, m909e2, gp0Var3, 12582912, 12779520, 1851248);
                        AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                        t10 t10Var222 = g26.f18688V;
                        ColumnScopeInstance columnScopeInstance222 = ColumnScopeInstance.f2043a;
                        av3 m620b222 = columnScopeInstance222.m620b(xu3Var2, t10Var222);
                        boolean z12222 = !AuthEmailSignInScreen$lambda$4(m980b);
                        z5 = ((i27222 & 458752) == 131072) | (i26 == 32);
                        Object m11815Q13222 = gp0Var3.m11815Q();
                        if (z5) {
                        }
                        C2392g4 c2392g4222 = new C2392g4(12);
                        function14 = function15;
                        c2392g4222.f18749e = function14;
                        c2392g4222.f18750i = str;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c2392g4222);
                        obj3 = c2392g4222;
                        tf6 tf6Var72222 = tf6Var3;
                        Function1<? super String, Unit> function172222 = function14;
                        h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b222, z12222, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                        gp0 gp0Var42222 = gp0Var3;
                        xp5.m20989u(dpSize2, xu3Var2, gp0Var42222);
                        if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                        }
                        xu3 xu3Var32222 = xu3Var;
                        nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var32222, dpSize.m22706getExtraLargeD9Ej5fM()));
                        boolean z132222 = z6;
                        av3 m626e2222 = AbstractC0119b.m626e(xu3Var32222, 1.0f);
                        if (StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3))) {
                        }
                        m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i27222 & 384) != 256) ? z132222 : true) | (i26 != 32 ? true : z132222);
                        Object m11815Q142222 = gp0Var2.m11815Q();
                        if (m11832f) {
                        }
                        C3203jn c3203jn2222 = new C3203jn(i23);
                        c3203jn2222.f25945w = nq5Var;
                        c3203jn2222.f25942e = emailAuthViewModel5;
                        c3203jn2222.f25944v = str;
                        c3203jn2222.f25943i = uy3Var3;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3203jn2222);
                        obj4 = c3203jn2222;
                        gp0 gp0Var62222 = gp0Var2;
                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e2222, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var62222, 390, 248);
                        gp0 gp0Var72222 = gp0Var62222;
                        nf4.m16947b(gp0Var72222, columnScopeInstance222.m621c(xu3Var32222, 1.0f, true));
                        gp0Var72222.m11854q(true);
                        if (AuthEmailSignInScreen$lambda$4(m980b)) {
                        }
                        gp0Var72222.m11854q(true);
                        function07 = function010;
                        function05 = function013;
                        function06 = function014;
                        av3Var2 = av3Var5;
                        emailAuthViewModel2 = emailAuthViewModel5;
                        function12 = function172222;
                        gp0Var = gp0Var72222;
                    }
                } else {
                    i8 = i22;
                }
                z = true;
                boolean z112 = m11832f2 | z;
                int i262 = i8 & 112;
                z2 = z112 | (i262 != 32);
                Object m11815Q112 = gp0Var3.m11815Q();
                if (z2) {
                }
                C3669s8 c3669s82 = new C3669s8(2);
                c3669s82.f37294e = nq5Var;
                c3669s82.f37295i = emailAuthViewModel5;
                c3669s82.f37296v = str;
                uy3Var = uy3Var4;
                c3669s82.f37292A = uy3Var;
                c3669s82.f37297w = m980b;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c3669s82);
                obj = c3669s82;
                tf6 tf6Var522 = tf6Var;
                r13 r13Var22 = new r13((Function1) obj, null, 62);
                uy3 uy3Var522 = uy3Var;
                i9 = i8;
                m46 m909e22 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var3, 2147477244);
                e95 defaultRoundedCornerShape22 = ThemeKt.getDefaultRoundedCornerShape();
                boolean m11832f322 = gp0Var3.m11832f(m980b2);
                if (i24 > 256) {
                }
                i10 = i9;
                if ((i10 & 384) != 256) {
                }
                z3 = true;
                z4 = m11832f322 | z3;
                Object m11815Q12222 = gp0Var3.m11815Q();
                if (z4) {
                }
                i11 = 0;
                C3844wt c3844wt222 = new C3844wt(i11);
                c3844wt222.f41737e = emailAuthViewModel5;
                uy3Var2 = uy3Var522;
                c3844wt222.f41738i = uy3Var2;
                c3844wt222.f41739v = m980b2;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c3844wt222);
                obj2 = c3844wt222;
                uy3Var3 = uy3Var2;
                tf6 tf6Var62222 = tf6Var2;
                int i272222 = i10;
                vb4.m20016a(AuthEmailSignInScreen$lambda$11, (Function1) obj2, m11344y, z10, null, null, ComposableSingletons$AuthEmailSignInScreenKt.INSTANCE.m22811getLambda$387466072$ui(), null, false, ih4Var, t13Var, r13Var22, true, 0, 0, defaultRoundedCornerShape22, m909e22, gp0Var3, 12582912, 12779520, 1851248);
                AbstractC2387g.m11501w(dpSize2, xu3Var2, gp0Var3);
                t10 t10Var2222 = g26.f18688V;
                ColumnScopeInstance columnScopeInstance2222 = ColumnScopeInstance.f2043a;
                av3 m620b2222 = columnScopeInstance2222.m620b(xu3Var2, t10Var2222);
                boolean z122222 = !AuthEmailSignInScreen$lambda$4(m980b);
                z5 = ((i272222 & 458752) == 131072) | (i262 == 32);
                Object m11815Q132222 = gp0Var3.m11815Q();
                if (z5) {
                }
                C2392g4 c2392g42222 = new C2392g4(12);
                function14 = function15;
                c2392g42222.f18749e = function14;
                c2392g42222.f18750i = str;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c2392g42222);
                obj3 = c2392g42222;
                tf6 tf6Var722222 = tf6Var3;
                Function1<? super String, Unit> function1722222 = function14;
                h76.m12055d("Forgot password?", AbstractC0074e.m482d(m620b2222, z122222, null, null, (Function0) obj3, 14), ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16773115), gp0Var3, 6, 0, 131064);
                gp0 gp0Var422222 = gp0Var3;
                xp5.m20989u(dpSize2, xu3Var2, gp0Var422222);
                if (AuthEmailSignInScreen$lambda$5(m980b2) == null) {
                }
                xu3 xu3Var322222 = xu3Var;
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var322222, dpSize.m22706getExtraLargeD9Ej5fM()));
                boolean z1322222 = z6;
                av3 m626e22222 = AbstractC0119b.m626e(xu3Var322222, 1.0f);
                if (StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var3))) {
                }
                m11832f = gp0Var2.m11832f(nq5Var) | (((i24 > 256 || !gp0Var2.m11836h(emailAuthViewModel5)) && (i272222 & 384) != 256) ? z1322222 : true) | (i262 != 32 ? true : z1322222);
                Object m11815Q1422222 = gp0Var2.m11815Q();
                if (m11832f) {
                }
                C3203jn c3203jn22222 = new C3203jn(i23);
                c3203jn22222.f25945w = nq5Var;
                c3203jn22222.f25942e = emailAuthViewModel5;
                c3203jn22222.f25944v = str;
                c3203jn22222.f25943i = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3203jn22222);
                obj4 = c3203jn22222;
                gp0 gp0Var622222 = gp0Var2;
                ButtonComponentsKt.m22732AuthButtonNikODws(m626e22222, z14, "Sign in", 0L, 0L, 0L, 0L, null, (Function0) obj4, gp0Var622222, 390, 248);
                gp0 gp0Var722222 = gp0Var622222;
                nf4.m16947b(gp0Var722222, columnScopeInstance2222.m621c(xu3Var322222, 1.0f, true));
                gp0Var722222.m11854q(true);
                if (AuthEmailSignInScreen$lambda$4(m980b)) {
                }
                gp0Var722222.m11854q(true);
                function07 = function010;
                function05 = function013;
                function06 = function014;
                av3Var2 = av3Var5;
                emailAuthViewModel2 = emailAuthViewModel5;
                function12 = function1722222;
                gp0Var = gp0Var722222;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3882xt c3882xt = new C3882xt(i5);
                c3882xt.f42697e = av3Var2;
                c3882xt.f42698i = str;
                c3882xt.f42699v = emailAuthViewModel2;
                c3882xt.f42700w = function05;
                c3882xt.f42691A = function06;
                c3882xt.f42695N = function12;
                c3882xt.f42692B = function07;
                c3882xt.f42693L = i;
                c3882xt.f42694M = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3882xt;
                return;
            }
            return;
        }
        function04 = function02;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        int i172 = 1;
        if (gp0Var3.m11817V(i3 & 1, (i3 & 74899) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final String AuthEmailSignInScreen$lambda$11(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$14$0$0$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, String str, uy3 uy3Var, zt5 zt5Var, q13 q13Var) {
        q13Var.getClass();
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        if (!StringsKt.m15169N(AuthEmailSignInScreen$lambda$11(uy3Var)) && !AuthEmailSignInScreen$lambda$4(zt5Var)) {
            emailAuthViewModel.signInWithEmail(str, AuthEmailSignInScreen$lambda$11(uy3Var));
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$14$0$1$0(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AuthEmailSignInScreen$lambda$5(zt5Var) != null) {
            emailAuthViewModel.clearError();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$14$0$2$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$14$0$3$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, String str, uy3 uy3Var) {
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        emailAuthViewModel.signInWithEmail(str, AuthEmailSignInScreen$lambda$11(uy3Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$15(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0 function0, Function0 function02, Function1 function1, Function0 function03, int i, int i2, yo0 yo0Var, int i3) {
        AuthEmailSignInScreen(av3Var, str, emailAuthViewModel, function0, function02, function1, function03, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignInScreen$lambda$2$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    private static final boolean AuthEmailSignInScreen$lambda$4(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String AuthEmailSignInScreen$lambda$5(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1", m19201f = "AuthEmailSignUpScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1(EmailAuthViewModel emailAuthViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13894d = emailAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1(this.f13894d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f13894d.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1.java =====
package com.wispr.p010ui.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1", m19201f = "AuthEmailSignUpScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f13895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13895d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1(this.f13895d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f13895d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C0622au;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1", m19201f = "AuthEmailSignUpScreen.kt", m19202l = {127}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13896d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13897e;

    /* renamed from: i */
    public final /* synthetic */ Function2 f13898i;

    /* renamed from: v */
    public final /* synthetic */ String f13899v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1(EmailAuthViewModel emailAuthViewModel, Function2 function2, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13897e = emailAuthViewModel;
        this.f13898i = function2;
        this.f13899v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1(this.f13897e, this.f13898i, this.f13899v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13896d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<String> signUpSuccess = this.f13897e.getSignUpSuccess();
            C0622au c0622au = new C0622au(0);
            c0622au.f7167e = this.f13898i;
            c0622au.f7168i = this.f13899v;
            VarHandle.storeStoreFence();
            this.f13896d = 1;
            if (signUpSuccess.collect(c0622au, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1", m19201f = "AuthEmailSignUpScreen.kt", m19202l = {133}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13900d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13901e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13902i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13901e = emailAuthViewModel;
        this.f13902i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1(this.f13901e, this.f13902i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13900d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> otpRequired = this.f13901e.getOtpRequired();
            C3784v6 c3784v6 = new C3784v6(4);
            c3784v6.f40137e = this.f13902i;
            VarHandle.storeStoreFence();
            this.f13900d = 1;
            if (otpRequired.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailSignUpScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.C0287v;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3601qo;
import p000.C3730tt;
import p000.C3762un;
import p000.C3844wt;
import p000.C3875xn;
import p000.C3920yt;
import p000.C3957zt;
import p000.C3958zu;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ih4;
import p000.ls2;
import p000.m46;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nq5;
import p000.nx3;
import p000.ol0;
import p000.q13;
import p000.q71;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.r13;
import p000.ra0;
import p000.t05;
import p000.t13;
import p000.tj1;
import p000.u26;
import p000.uh3;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yd5;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u001ag\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0016²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function2;", "", "onSignUpSuccess", "Lkotlin/Function0;", "onOtpRequired", "onBackPressed", "AuthEmailSignUpScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", "fullName", C3958zu.f44749f, "confirmPassword", "passwordValidationMessage", "isFormValid", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthEmailSignUpScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthEmailSignUpScreen(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        EmailAuthViewModel emailAuthViewModel2;
        Function2<? super String, ? super String, Unit> function22;
        Function0<Unit> function04;
        Function0<Unit> function05;
        gp0 gp0Var;
        t05 m11860u;
        EmailAuthViewModel emailAuthViewModel3;
        Function2<? super String, ? super String, Unit> function23;
        Function0<Unit> function06;
        Function0<Unit> function07;
        int i4;
        Function2<? super String, ? super String, Unit> function24;
        EmailAuthViewModel emailAuthViewModel4;
        av3 av3Var3;
        uy3 uy3Var;
        uy3 uy3Var2;
        boolean z;
        Object m11815Q;
        Object m11815Q2;
        boolean z2;
        Object m11815Q3;
        boolean z3;
        Object m11815Q4;
        int i5;
        uy3 uy3Var3;
        int i6;
        boolean z4;
        boolean z5;
        Object obj;
        Object obj2;
        int i7;
        int i8;
        boolean z6;
        boolean z7;
        Object obj3;
        int i9;
        uy3 uy3Var4;
        Object obj4;
        int i10;
        int i11;
        boolean z8;
        boolean m11832f;
        Object obj5;
        Object obj6;
        zt5 zt5Var;
        uy3 uy3Var5;
        Object obj7;
        int i12;
        zt5 zt5Var2;
        int i13;
        boolean z9;
        boolean z10;
        Object obj8;
        int i14;
        Object obj9;
        DpSize dpSize;
        xu3 xu3Var;
        boolean z11;
        gp0 gp0Var2;
        DpSize dpSize2;
        xu3 xu3Var2;
        gp0 gp0Var3;
        boolean m11832f2;
        Object obj10;
        int i15;
        str.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(1614304862);
        int i16 = i2 & 1;
        int i17 = 4;
        if (i16 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var4.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var4.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var4.m11832f(emailAuthViewModel) : gp0Var4.m11836h(emailAuthViewModel)) {
                    i15 = y13.f42929j;
                    i3 |= i15;
                }
            }
            i15 = 128;
            i3 |= i15;
        }
        int i18 = i2 & 8;
        if (i18 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= gp0Var4.m11836h(function2) ? 2048 : 1024;
        }
        int i19 = i2 & 16;
        if (i19 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function03 = function0;
            i3 |= gp0Var4.m11836h(function03) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var4.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                gp0Var4.m11820Y();
                emailAuthViewModel2 = emailAuthViewModel;
                function22 = function2;
                function04 = function0;
                function05 = function02;
                gp0Var = gp0Var4;
            } else {
                gp0Var4.m11823a0();
                int i20 = i & 1;
                int i21 = 5;
                xu3 xu3Var3 = xu3.f42743d;
                int i22 = 3;
                Object obj11 = xo0.f42596a;
                if (i20 == 0 || gp0Var4.m11801C()) {
                    av3 av3Var4 = i16 != 0 ? xu3Var3 : av3Var2;
                    if ((i2 & 4) != 0) {
                        mp6 m19815a = uh3.m19815a(gp0Var4);
                        if (m19815a == null) {
                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        emailAuthViewModel3 = (EmailAuthViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                        i3 &= -897;
                    } else {
                        emailAuthViewModel3 = emailAuthViewModel;
                    }
                    if (i18 != 0) {
                        Object m11815Q5 = gp0Var4.m11815Q();
                        if (m11815Q5 == obj11) {
                            m11815Q5 = new C3601qo(i22);
                            gp0Var4.m11851o0(m11815Q5);
                        }
                        function23 = (Function2) m11815Q5;
                    } else {
                        function23 = function2;
                    }
                    if (i19 != 0) {
                        Object m11815Q6 = gp0Var4.m11815Q();
                        if (m11815Q6 == obj11) {
                            m11815Q6 = new C3730tt(i17);
                            gp0Var4.m11851o0(m11815Q6);
                        }
                        function06 = (Function0) m11815Q6;
                    } else {
                        function06 = function0;
                    }
                    if ((i2 & 32) != 0) {
                        Object m11815Q7 = gp0Var4.m11815Q();
                        if (m11815Q7 == obj11) {
                            m11815Q7 = new C3730tt(i21);
                            gp0Var4.m11851o0(m11815Q7);
                        }
                        function07 = (Function0) m11815Q7;
                    } else {
                        function07 = function02;
                    }
                    i4 = i3;
                    function24 = function23;
                    emailAuthViewModel4 = emailAuthViewModel3;
                    av3Var3 = av3Var4;
                } else {
                    gp0Var4.m11820Y();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    function07 = function02;
                    av3Var3 = av3Var2;
                    function06 = function03;
                    emailAuthViewModel4 = emailAuthViewModel;
                    i4 = i3;
                    function24 = function2;
                }
                gp0Var4.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var4, 0);
                WindowGuardsKt.SecureWindow(gp0Var4, 0);
                uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel4.isLoading(), gp0Var4);
                uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel4.getErrorMessage(), gp0Var4);
                nq5 nq5Var = (nq5) gp0Var4.m11840j(AbstractC0421m.f4878p);
                Object m11815Q8 = gp0Var4.m11815Q();
                if (m11815Q8 == obj11) {
                    m11815Q8 = new g02();
                    gp0Var4.m11851o0(m11815Q8);
                }
                g02 g02Var = (g02) m11815Q8;
                yd5 m19690P = u26.m19690P(gp0Var4);
                Object[] objArr = new Object[0];
                Object m11815Q9 = gp0Var4.m11815Q();
                int i23 = 6;
                if (m11815Q9 == obj11) {
                    m11815Q9 = new C3730tt(i23);
                    gp0Var4.m11851o0(m11815Q9);
                }
                uy3 uy3Var6 = (uy3) qa4.m18191v(objArr, (Function0) m11815Q9, gp0Var4);
                Object m11815Q10 = gp0Var4.m11815Q();
                if (m11815Q10 == obj11) {
                    m11815Q10 = AbstractC0302h.m985g("");
                    gp0Var4.m11851o0(m11815Q10);
                }
                uy3 uy3Var7 = (uy3) m11815Q10;
                Object m11815Q11 = gp0Var4.m11815Q();
                if (m11815Q11 == obj11) {
                    m11815Q11 = AbstractC0302h.m985g("");
                    gp0Var4.m11851o0(m11815Q11);
                }
                uy3 uy3Var8 = (uy3) m11815Q11;
                Object m11815Q12 = gp0Var4.m11815Q();
                if (m11815Q12 == obj11) {
                    uy3Var = m980b2;
                    C3957zt c3957zt = new C3957zt(0);
                    c3957zt.f44732e = uy3Var7;
                    c3957zt.f44733i = uy3Var6;
                    c3957zt.f44734v = uy3Var8;
                    VarHandle.storeStoreFence();
                    m11815Q12 = AbstractC0302h.m983e(c3957zt);
                    gp0Var4.m11851o0(m11815Q12);
                } else {
                    uy3Var = m980b2;
                }
                zt5 zt5Var3 = (zt5) m11815Q12;
                Object m11815Q13 = gp0Var4.m11815Q();
                if (m11815Q13 == obj11) {
                    C3957zt c3957zt2 = new C3957zt(1);
                    c3957zt2.f44732e = uy3Var6;
                    c3957zt2.f44733i = uy3Var7;
                    c3957zt2.f44734v = uy3Var8;
                    VarHandle.storeStoreFence();
                    m11815Q13 = AbstractC0302h.m983e(c3957zt2);
                    gp0Var4.m11851o0(m11815Q13);
                }
                zt5 zt5Var4 = (zt5) m11815Q13;
                Unit unit = Unit.f27308a;
                int i24 = (i4 & 896) ^ 384;
                if (i24 <= 256 || !gp0Var4.m11836h(emailAuthViewModel4)) {
                    uy3Var2 = uy3Var8;
                    if ((i4 & 384) != 256) {
                        z = false;
                        m11815Q = gp0Var4.m11815Q();
                        if (!z || m11815Q == obj11) {
                            m11815Q = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1(emailAuthViewModel4, null);
                            gp0Var4.m11851o0(m11815Q);
                        }
                        tj1.m19490d(gp0Var4, unit, (Function2) m11815Q);
                        m11815Q2 = gp0Var4.m11815Q();
                        if (m11815Q2 == obj11) {
                            m11815Q2 = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$5$1(g02Var, null);
                            gp0Var4.m11851o0(m11815Q2);
                        }
                        tj1.m19490d(gp0Var4, unit, (Function2) m11815Q2);
                        int i25 = i4 & 112;
                        z2 = ((i24 <= 256 && gp0Var4.m11836h(emailAuthViewModel4)) || (i4 & 384) == 256) | ((i4 & 7168) != 2048) | (i25 != 32);
                        m11815Q3 = gp0Var4.m11815Q();
                        if (!z2 || m11815Q3 == obj11) {
                            m11815Q3 = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1(emailAuthViewModel4, function24, str, null);
                            gp0Var4.m11851o0(m11815Q3);
                        }
                        tj1.m19490d(gp0Var4, unit, (Function2) m11815Q3);
                        z3 = ((i4 & 57344) != 16384) | ((i24 <= 256 && gp0Var4.m11836h(emailAuthViewModel4)) || (i4 & 384) == 256);
                        m11815Q4 = gp0Var4.m11815Q();
                        if (!z3 || m11815Q4 == obj11) {
                            m11815Q4 = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1(emailAuthViewModel4, function06, null);
                            gp0Var4.m11851o0(m11815Q4);
                        }
                        tj1.m19490d(gp0Var4, unit, (Function2) m11815Q4);
                        FillElement fillElement = AbstractC0119b.f2069c;
                        av3 then = av3Var3.then(fillElement);
                        qn3 m20769d = x40.m20769d(g26.f18716v, false);
                        int hashCode = Long.hashCode(gp0Var4.f19555T);
                        gj4 m11844l = gp0Var4.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var4, then);
                        vo0.f40536a.getClass();
                        i5 = i4;
                        Function0 function08 = C0370d.f4407b;
                        gp0Var4.m11839i0();
                        if (gp0Var4.f19554S) {
                            gp0Var4.m11857r0();
                        } else {
                            gp0Var4.m11842k(function08);
                        }
                        Function2 function25 = C0370d.f4412g;
                        ha4.m12129z(gp0Var4, m20769d, function25);
                        Function2 function26 = C0370d.f4411f;
                        ha4.m12129z(gp0Var4, m11844l, function26);
                        Integer valueOf = Integer.valueOf(hashCode);
                        Function2 function27 = C0370d.f4415j;
                        ha4.m12122s(gp0Var4, valueOf, function27);
                        Function1 function1 = C0370d.f4416k;
                        ha4.m12126w(gp0Var4, function1);
                        Function2 function28 = C0370d.f4409d;
                        ha4.m12129z(gp0Var4, m1010d, function28);
                        int i26 = wk0.f41521n;
                        long j = wk0.f41513f;
                        gf2 gf2Var = np3.f32564O;
                        av3 av3Var5 = av3Var3;
                        av3 then2 = nx3.m17272q(xu3Var3, j, gf2Var).then(fillElement);
                        DpSize dpSize3 = DpSize.INSTANCE;
                        EmailAuthViewModel emailAuthViewModel5 = emailAuthViewModel4;
                        av3 m19692R = u26.m19692R(qa7.m18209S(qa7.m18209S(then2, dpSize3.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize3.m22710getLargeD9Ej5fM(), 1), m19690P, true, true);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var4, 54);
                        int hashCode2 = Long.hashCode(gp0Var4.f19555T);
                        gj4 m11844l2 = gp0Var4.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var4, m19692R);
                        gp0Var4.m11839i0();
                        if (gp0Var4.f19554S) {
                            gp0Var4.m11857r0();
                        } else {
                            gp0Var4.m11842k(function08);
                        }
                        ha4.m12129z(gp0Var4, m17638a, function25);
                        ha4.m12129z(gp0Var4, m11844l2, function26);
                        db0.m9173w(hashCode2, gp0Var4, function27, gp0Var4, function1);
                        ha4.m12129z(gp0Var4, m1010d2, function28);
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22709getHugeD9Ej5fM()));
                        Function2<? super String, ? super String, Unit> function29 = function24;
                        Function0<Unit> function09 = function06;
                        uy3 uy3Var9 = uy3Var2;
                        uy3Var3 = uy3Var;
                        h76.m12055d("Create account", AbstractC0119b.m639r(xu3Var3, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getExtraLargeTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443), gp0Var4, 6, 0, 131064);
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22715getSmallD9Ej5fM()));
                        h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var4, (i5 >> 3) & 14, 0, 130042);
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22706getExtraLargeD9Ej5fM()));
                        av3 m11344y = fp2.m11344y(AbstractC0119b.m626e(xu3Var3, 1.0f), g02Var);
                        String AuthEmailSignUpScreen$lambda$7 = AuthEmailSignUpScreen$lambda$7(uy3Var6);
                        boolean z12 = !AuthEmailSignUpScreen$lambda$3(m980b);
                        t13 t13Var = new t13(0, 6, 118);
                        m46 m909e = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                        e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                        boolean m11832f3 = gp0Var4.m11832f(uy3Var6) | gp0Var4.m11832f(uy3Var3);
                        if (i24 > 256 || !gp0Var4.m11836h(emailAuthViewModel5)) {
                            i6 = i5;
                            if ((i6 & 384) != 256) {
                                z4 = false;
                                z5 = m11832f3 | z4;
                                Object m11815Q14 = gp0Var4.m11815Q();
                                if (z5) {
                                    obj = obj11;
                                } else {
                                    obj = obj11;
                                    if (m11815Q14 != obj) {
                                        obj2 = m11815Q14;
                                        ComposableSingletons$AuthEmailSignUpScreenKt composableSingletons$AuthEmailSignUpScreenKt = ComposableSingletons$AuthEmailSignUpScreenKt.INSTANCE;
                                        i7 = i6;
                                        Object obj12 = obj;
                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$7, (Function1) obj2, m11344y, z12, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$584041491$ui(), null, false, null, t13Var, null, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var4, 12582912, 12779520, 1933168);
                                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                        av3 m626e = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                        String AuthEmailSignUpScreen$lambda$10 = AuthEmailSignUpScreen$lambda$10(uy3Var7);
                                        boolean z13 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                        ih4 ih4Var = new ih4();
                                        t13 t13Var2 = new t13(7, 6, 115);
                                        m46 m909e2 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                        e95 defaultRoundedCornerShape2 = ThemeKt.getDefaultRoundedCornerShape();
                                        boolean m11832f4 = gp0Var4.m11832f(uy3Var3);
                                        if (i24 > 256 || !gp0Var4.m11836h(emailAuthViewModel5)) {
                                            i8 = i7;
                                            if ((i8 & 384) != 256) {
                                                z6 = false;
                                                z7 = m11832f4 | z6;
                                                Object m11815Q15 = gp0Var4.m11815Q();
                                                if (z7) {
                                                    obj3 = obj12;
                                                } else {
                                                    obj3 = obj12;
                                                    if (m11815Q15 != obj3) {
                                                        uy3Var4 = uy3Var7;
                                                        i9 = 3;
                                                        obj4 = m11815Q15;
                                                        i10 = i8;
                                                        Object obj13 = obj3;
                                                        int i27 = i9;
                                                        uy3 uy3Var10 = uy3Var4;
                                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$10, (Function1) obj4, m626e, z13, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$372437514$ui(), null, false, ih4Var, t13Var2, null, true, 0, 0, defaultRoundedCornerShape2, m909e2, gp0Var4, 12583296, 12779520, 1916784);
                                                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                                        av3 m626e2 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                                        String AuthEmailSignUpScreen$lambda$13 = AuthEmailSignUpScreen$lambda$13(uy3Var9);
                                                        int i28 = 1;
                                                        boolean z14 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                                        ih4 ih4Var2 = new ih4();
                                                        int i29 = 7;
                                                        t13 t13Var3 = new t13(i29, i29, 115);
                                                        boolean m11832f5 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                                                        if (i24 > 256 || !gp0Var4.m11836h(emailAuthViewModel5)) {
                                                            i11 = i10;
                                                            if ((i11 & 384) != 256) {
                                                                z8 = false;
                                                                m11832f = m11832f5 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                                                                Object m11815Q16 = gp0Var4.m11815Q();
                                                                if (m11832f) {
                                                                    obj5 = obj13;
                                                                } else {
                                                                    obj5 = obj13;
                                                                    if (m11815Q16 != obj5) {
                                                                        obj6 = obj5;
                                                                        zt5Var = zt5Var4;
                                                                        uy3Var5 = uy3Var10;
                                                                        obj7 = m11815Q16;
                                                                        uy3 uy3Var11 = uy3Var5;
                                                                        r13 r13Var = new r13((Function1) obj7, null, 62);
                                                                        Object obj14 = obj6;
                                                                        i12 = i11;
                                                                        zt5Var2 = zt5Var;
                                                                        m46 m909e3 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                                                        e95 defaultRoundedCornerShape3 = ThemeKt.getDefaultRoundedCornerShape();
                                                                        boolean m11832f6 = gp0Var4.m11832f(uy3Var3);
                                                                        if (i24 > 256 || !gp0Var4.m11836h(emailAuthViewModel5)) {
                                                                            i13 = i12;
                                                                            if ((i13 & 384) != 256) {
                                                                                z9 = false;
                                                                                z10 = m11832f6 | z9;
                                                                                Object m11815Q17 = gp0Var4.m11815Q();
                                                                                if (z10) {
                                                                                    obj8 = obj14;
                                                                                } else {
                                                                                    obj8 = obj14;
                                                                                    if (m11815Q17 != obj8) {
                                                                                        i14 = 1;
                                                                                        obj9 = m11815Q17;
                                                                                        int i30 = i13;
                                                                                        Object obj15 = obj8;
                                                                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$13, (Function1) obj9, m626e2, z14, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var2, t13Var3, r13Var, true, 0, 0, defaultRoundedCornerShape3, m909e3, gp0Var4, 12583296, 12779520, 1851248);
                                                                                        gp0 gp0Var5 = gp0Var4;
                                                                                        AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var5);
                                                                                        if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                                                            gp0Var5.m11831e0(-1429235587);
                                                                                            av3 m626e3 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                                                                            String AuthEmailSignUpScreen$lambda$16 = AuthEmailSignUpScreen$lambda$16(zt5Var3);
                                                                                            AuthEmailSignUpScreen$lambda$16.getClass();
                                                                                            dpSize = dpSize3;
                                                                                            xu3Var = xu3Var3;
                                                                                            h76.m12055d(AuthEmailSignUpScreen$lambda$16, m626e3, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(5), 0L, 0, false, 0, 0, null, TypeKt.getSmallTextStyle(), gp0Var5, 48, 0, 130040);
                                                                                            gp0 gp0Var6 = gp0Var5;
                                                                                            z11 = false;
                                                                                            gp0Var6.m11854q(false);
                                                                                            gp0Var2 = gp0Var6;
                                                                                        } else {
                                                                                            dpSize = dpSize3;
                                                                                            xu3Var = xu3Var3;
                                                                                            z11 = false;
                                                                                            gp0Var5.m11831e0(-1428965112);
                                                                                            gp0Var5.m11854q(false);
                                                                                            gp0Var2 = gp0Var5;
                                                                                        }
                                                                                        DpSize dpSize4 = dpSize;
                                                                                        xu3 xu3Var4 = xu3Var;
                                                                                        xp5.m20989u(dpSize4, xu3Var4, gp0Var2);
                                                                                        if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                                                            gp0Var2.m11831e0(-1428853760);
                                                                                            String AuthEmailSignUpScreen$lambda$4 = AuthEmailSignUpScreen$lambda$4(uy3Var3);
                                                                                            AuthEmailSignUpScreen$lambda$4.getClass();
                                                                                            dpSize2 = dpSize4;
                                                                                            gp0 gp0Var7 = gp0Var2;
                                                                                            h76.m12055d(AuthEmailSignUpScreen$lambda$4, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(i27), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var7, 0, 0, 130042);
                                                                                            gp0 gp0Var8 = gp0Var7;
                                                                                            xu3Var2 = xu3Var4;
                                                                                            nf4.m16947b(gp0Var8, AbstractC0119b.m628g(xu3Var2, dpSize2.m22712getMediumD9Ej5fM()));
                                                                                            z11 = false;
                                                                                            gp0Var8.m11854q(false);
                                                                                            gp0Var3 = gp0Var8;
                                                                                        } else {
                                                                                            dpSize2 = dpSize4;
                                                                                            xu3Var2 = xu3Var4;
                                                                                            gp0Var2.m11831e0(-1428569304);
                                                                                            gp0Var2.m11854q(z11);
                                                                                            gp0Var3 = gp0Var2;
                                                                                        }
                                                                                        av3 m626e4 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                                                        boolean z15 = (AuthEmailSignUpScreen$lambda$18(zt5Var2) || AuthEmailSignUpScreen$lambda$3(m980b)) ? z11 : true;
                                                                                        m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i30 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                                                        Object m11815Q18 = gp0Var3.m11815Q();
                                                                                        if (!m11832f2 || m11815Q18 == obj15) {
                                                                                            C3920yt c3920yt = new C3920yt();
                                                                                            c3920yt.f43702d = nq5Var;
                                                                                            c3920yt.f43703e = emailAuthViewModel5;
                                                                                            c3920yt.f43704i = str;
                                                                                            c3920yt.f43705v = uy3Var11;
                                                                                            c3920yt.f43706w = uy3Var6;
                                                                                            VarHandle.storeStoreFence();
                                                                                            gp0Var3.m11851o0(c3920yt);
                                                                                            obj10 = c3920yt;
                                                                                        } else {
                                                                                            obj10 = m11815Q18;
                                                                                        }
                                                                                        gp0 gp0Var9 = gp0Var3;
                                                                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e4, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var9, 390, 248);
                                                                                        gp0 gp0Var10 = gp0Var9;
                                                                                        nf4.m16947b(gp0Var10, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                                                        gp0Var10.m11854q(true);
                                                                                        if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                                                            gp0Var10.m11831e0(-1664669218);
                                                                                            gp0Var10.m11854q(false);
                                                                                        } else {
                                                                                            gp0Var10.m11831e0(-1664944064);
                                                                                            av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                                                                                            qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                                                                                            int hashCode3 = Long.hashCode(gp0Var10.f19555T);
                                                                                            gj4 m11844l3 = gp0Var10.m11844l();
                                                                                            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var10, m17272q);
                                                                                            gp0Var10.m11839i0();
                                                                                            if (gp0Var10.f19554S) {
                                                                                                gp0Var10.m11842k(function08);
                                                                                            } else {
                                                                                                gp0Var10.m11857r0();
                                                                                            }
                                                                                            ha4.m12129z(gp0Var10, m20769d2, function25);
                                                                                            ha4.m12129z(gp0Var10, m11844l3, function26);
                                                                                            db0.m9173w(hashCode3, gp0Var10, function27, gp0Var10, function1);
                                                                                            ha4.m12129z(gp0Var10, m1010d3, function28);
                                                                                            LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var10, 0, 7);
                                                                                            gp0Var10.m11854q(true);
                                                                                            gp0Var10.m11854q(false);
                                                                                        }
                                                                                        gp0Var10.m11854q(true);
                                                                                        function05 = function07;
                                                                                        av3Var2 = av3Var5;
                                                                                        function22 = function29;
                                                                                        function04 = function09;
                                                                                        emailAuthViewModel2 = emailAuthViewModel5;
                                                                                        gp0Var = gp0Var10;
                                                                                    }
                                                                                }
                                                                                i14 = 1;
                                                                                C3844wt c3844wt = new C3844wt(i14);
                                                                                c3844wt.f41737e = emailAuthViewModel5;
                                                                                c3844wt.f41738i = uy3Var9;
                                                                                c3844wt.f41739v = uy3Var3;
                                                                                VarHandle.storeStoreFence();
                                                                                gp0Var4.m11851o0(c3844wt);
                                                                                obj9 = c3844wt;
                                                                                int i302 = i13;
                                                                                Object obj152 = obj8;
                                                                                vb4.m20016a(AuthEmailSignUpScreen$lambda$13, (Function1) obj9, m626e2, z14, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var2, t13Var3, r13Var, true, 0, 0, defaultRoundedCornerShape3, m909e3, gp0Var4, 12583296, 12779520, 1851248);
                                                                                gp0 gp0Var52 = gp0Var4;
                                                                                AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var52);
                                                                                if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                                                }
                                                                                DpSize dpSize42 = dpSize;
                                                                                xu3 xu3Var42 = xu3Var;
                                                                                xp5.m20989u(dpSize42, xu3Var42, gp0Var2);
                                                                                if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                                                }
                                                                                av3 m626e42 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                                                if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                                                                }
                                                                                m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i302 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                                                Object m11815Q182 = gp0Var3.m11815Q();
                                                                                if (m11832f2) {
                                                                                }
                                                                                C3920yt c3920yt2 = new C3920yt();
                                                                                c3920yt2.f43702d = nq5Var;
                                                                                c3920yt2.f43703e = emailAuthViewModel5;
                                                                                c3920yt2.f43704i = str;
                                                                                c3920yt2.f43705v = uy3Var11;
                                                                                c3920yt2.f43706w = uy3Var6;
                                                                                VarHandle.storeStoreFence();
                                                                                gp0Var3.m11851o0(c3920yt2);
                                                                                obj10 = c3920yt2;
                                                                                gp0 gp0Var92 = gp0Var3;
                                                                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e42, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var92, 390, 248);
                                                                                gp0 gp0Var102 = gp0Var92;
                                                                                nf4.m16947b(gp0Var102, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                                                gp0Var102.m11854q(true);
                                                                                if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                                                }
                                                                                gp0Var102.m11854q(true);
                                                                                function05 = function07;
                                                                                av3Var2 = av3Var5;
                                                                                function22 = function29;
                                                                                function04 = function09;
                                                                                emailAuthViewModel2 = emailAuthViewModel5;
                                                                                gp0Var = gp0Var102;
                                                                            }
                                                                        } else {
                                                                            i13 = i12;
                                                                        }
                                                                        z9 = true;
                                                                        z10 = m11832f6 | z9;
                                                                        Object m11815Q172 = gp0Var4.m11815Q();
                                                                        if (z10) {
                                                                        }
                                                                        i14 = 1;
                                                                        C3844wt c3844wt2 = new C3844wt(i14);
                                                                        c3844wt2.f41737e = emailAuthViewModel5;
                                                                        c3844wt2.f41738i = uy3Var9;
                                                                        c3844wt2.f41739v = uy3Var3;
                                                                        VarHandle.storeStoreFence();
                                                                        gp0Var4.m11851o0(c3844wt2);
                                                                        obj9 = c3844wt2;
                                                                        int i3022 = i13;
                                                                        Object obj1522 = obj8;
                                                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$13, (Function1) obj9, m626e2, z14, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var2, t13Var3, r13Var, true, 0, 0, defaultRoundedCornerShape3, m909e3, gp0Var4, 12583296, 12779520, 1851248);
                                                                        gp0 gp0Var522 = gp0Var4;
                                                                        AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var522);
                                                                        if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                                        }
                                                                        DpSize dpSize422 = dpSize;
                                                                        xu3 xu3Var422 = xu3Var;
                                                                        xp5.m20989u(dpSize422, xu3Var422, gp0Var2);
                                                                        if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                                        }
                                                                        av3 m626e422 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                                        if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                                                        }
                                                                        m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i3022 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                                        Object m11815Q1822 = gp0Var3.m11815Q();
                                                                        if (m11832f2) {
                                                                        }
                                                                        C3920yt c3920yt22 = new C3920yt();
                                                                        c3920yt22.f43702d = nq5Var;
                                                                        c3920yt22.f43703e = emailAuthViewModel5;
                                                                        c3920yt22.f43704i = str;
                                                                        c3920yt22.f43705v = uy3Var11;
                                                                        c3920yt22.f43706w = uy3Var6;
                                                                        VarHandle.storeStoreFence();
                                                                        gp0Var3.m11851o0(c3920yt22);
                                                                        obj10 = c3920yt22;
                                                                        gp0 gp0Var922 = gp0Var3;
                                                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e422, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var922, 390, 248);
                                                                        gp0 gp0Var1022 = gp0Var922;
                                                                        nf4.m16947b(gp0Var1022, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                                        gp0Var1022.m11854q(true);
                                                                        if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                                        }
                                                                        gp0Var1022.m11854q(true);
                                                                        function05 = function07;
                                                                        av3Var2 = av3Var5;
                                                                        function22 = function29;
                                                                        function04 = function09;
                                                                        emailAuthViewModel2 = emailAuthViewModel5;
                                                                        gp0Var = gp0Var1022;
                                                                    }
                                                                }
                                                                C3875xn c3875xn = new C3875xn(i28);
                                                                c3875xn.f42568w = nq5Var;
                                                                c3875xn.f42561A = emailAuthViewModel5;
                                                                obj6 = obj5;
                                                                c3875xn.f42562B = str;
                                                                c3875xn.f42565e = zt5Var4;
                                                                c3875xn.f42563L = m980b;
                                                                zt5Var = zt5Var4;
                                                                uy3Var5 = uy3Var10;
                                                                c3875xn.f42566i = uy3Var5;
                                                                c3875xn.f42567v = uy3Var6;
                                                                VarHandle.storeStoreFence();
                                                                gp0Var4.m11851o0(c3875xn);
                                                                obj7 = c3875xn;
                                                                uy3 uy3Var112 = uy3Var5;
                                                                r13 r13Var2 = new r13((Function1) obj7, null, 62);
                                                                Object obj142 = obj6;
                                                                i12 = i11;
                                                                zt5Var2 = zt5Var;
                                                                m46 m909e32 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                                                e95 defaultRoundedCornerShape32 = ThemeKt.getDefaultRoundedCornerShape();
                                                                boolean m11832f62 = gp0Var4.m11832f(uy3Var3);
                                                                if (i24 > 256) {
                                                                }
                                                                i13 = i12;
                                                                if ((i13 & 384) != 256) {
                                                                }
                                                                z9 = true;
                                                                z10 = m11832f62 | z9;
                                                                Object m11815Q1722 = gp0Var4.m11815Q();
                                                                if (z10) {
                                                                }
                                                                i14 = 1;
                                                                C3844wt c3844wt22 = new C3844wt(i14);
                                                                c3844wt22.f41737e = emailAuthViewModel5;
                                                                c3844wt22.f41738i = uy3Var9;
                                                                c3844wt22.f41739v = uy3Var3;
                                                                VarHandle.storeStoreFence();
                                                                gp0Var4.m11851o0(c3844wt22);
                                                                obj9 = c3844wt22;
                                                                int i30222 = i13;
                                                                Object obj15222 = obj8;
                                                                vb4.m20016a(AuthEmailSignUpScreen$lambda$13, (Function1) obj9, m626e2, z14, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var2, t13Var3, r13Var2, true, 0, 0, defaultRoundedCornerShape32, m909e32, gp0Var4, 12583296, 12779520, 1851248);
                                                                gp0 gp0Var5222 = gp0Var4;
                                                                AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var5222);
                                                                if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                                }
                                                                DpSize dpSize4222 = dpSize;
                                                                xu3 xu3Var4222 = xu3Var;
                                                                xp5.m20989u(dpSize4222, xu3Var4222, gp0Var2);
                                                                if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                                }
                                                                av3 m626e4222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                                if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                                                }
                                                                m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i30222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                                Object m11815Q18222 = gp0Var3.m11815Q();
                                                                if (m11832f2) {
                                                                }
                                                                C3920yt c3920yt222 = new C3920yt();
                                                                c3920yt222.f43702d = nq5Var;
                                                                c3920yt222.f43703e = emailAuthViewModel5;
                                                                c3920yt222.f43704i = str;
                                                                c3920yt222.f43705v = uy3Var112;
                                                                c3920yt222.f43706w = uy3Var6;
                                                                VarHandle.storeStoreFence();
                                                                gp0Var3.m11851o0(c3920yt222);
                                                                obj10 = c3920yt222;
                                                                gp0 gp0Var9222 = gp0Var3;
                                                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e4222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var9222, 390, 248);
                                                                gp0 gp0Var10222 = gp0Var9222;
                                                                nf4.m16947b(gp0Var10222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                                gp0Var10222.m11854q(true);
                                                                if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                                }
                                                                gp0Var10222.m11854q(true);
                                                                function05 = function07;
                                                                av3Var2 = av3Var5;
                                                                function22 = function29;
                                                                function04 = function09;
                                                                emailAuthViewModel2 = emailAuthViewModel5;
                                                                gp0Var = gp0Var10222;
                                                            }
                                                        } else {
                                                            i11 = i10;
                                                        }
                                                        z8 = true;
                                                        m11832f = m11832f5 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                                                        Object m11815Q162 = gp0Var4.m11815Q();
                                                        if (m11832f) {
                                                        }
                                                        C3875xn c3875xn2 = new C3875xn(i28);
                                                        c3875xn2.f42568w = nq5Var;
                                                        c3875xn2.f42561A = emailAuthViewModel5;
                                                        obj6 = obj5;
                                                        c3875xn2.f42562B = str;
                                                        c3875xn2.f42565e = zt5Var4;
                                                        c3875xn2.f42563L = m980b;
                                                        zt5Var = zt5Var4;
                                                        uy3Var5 = uy3Var10;
                                                        c3875xn2.f42566i = uy3Var5;
                                                        c3875xn2.f42567v = uy3Var6;
                                                        VarHandle.storeStoreFence();
                                                        gp0Var4.m11851o0(c3875xn2);
                                                        obj7 = c3875xn2;
                                                        uy3 uy3Var1122 = uy3Var5;
                                                        r13 r13Var22 = new r13((Function1) obj7, null, 62);
                                                        Object obj1422 = obj6;
                                                        i12 = i11;
                                                        zt5Var2 = zt5Var;
                                                        m46 m909e322 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                                        e95 defaultRoundedCornerShape322 = ThemeKt.getDefaultRoundedCornerShape();
                                                        boolean m11832f622 = gp0Var4.m11832f(uy3Var3);
                                                        if (i24 > 256) {
                                                        }
                                                        i13 = i12;
                                                        if ((i13 & 384) != 256) {
                                                        }
                                                        z9 = true;
                                                        z10 = m11832f622 | z9;
                                                        Object m11815Q17222 = gp0Var4.m11815Q();
                                                        if (z10) {
                                                        }
                                                        i14 = 1;
                                                        C3844wt c3844wt222 = new C3844wt(i14);
                                                        c3844wt222.f41737e = emailAuthViewModel5;
                                                        c3844wt222.f41738i = uy3Var9;
                                                        c3844wt222.f41739v = uy3Var3;
                                                        VarHandle.storeStoreFence();
                                                        gp0Var4.m11851o0(c3844wt222);
                                                        obj9 = c3844wt222;
                                                        int i302222 = i13;
                                                        Object obj152222 = obj8;
                                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$13, (Function1) obj9, m626e2, z14, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var2, t13Var3, r13Var22, true, 0, 0, defaultRoundedCornerShape322, m909e322, gp0Var4, 12583296, 12779520, 1851248);
                                                        gp0 gp0Var52222 = gp0Var4;
                                                        AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var52222);
                                                        if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                        }
                                                        DpSize dpSize42222 = dpSize;
                                                        xu3 xu3Var42222 = xu3Var;
                                                        xp5.m20989u(dpSize42222, xu3Var42222, gp0Var2);
                                                        if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                        }
                                                        av3 m626e42222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                        if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                                        }
                                                        m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i302222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                        Object m11815Q182222 = gp0Var3.m11815Q();
                                                        if (m11832f2) {
                                                        }
                                                        C3920yt c3920yt2222 = new C3920yt();
                                                        c3920yt2222.f43702d = nq5Var;
                                                        c3920yt2222.f43703e = emailAuthViewModel5;
                                                        c3920yt2222.f43704i = str;
                                                        c3920yt2222.f43705v = uy3Var1122;
                                                        c3920yt2222.f43706w = uy3Var6;
                                                        VarHandle.storeStoreFence();
                                                        gp0Var3.m11851o0(c3920yt2222);
                                                        obj10 = c3920yt2222;
                                                        gp0 gp0Var92222 = gp0Var3;
                                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e42222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var92222, 390, 248);
                                                        gp0 gp0Var102222 = gp0Var92222;
                                                        nf4.m16947b(gp0Var102222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                        gp0Var102222.m11854q(true);
                                                        if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                        }
                                                        gp0Var102222.m11854q(true);
                                                        function05 = function07;
                                                        av3Var2 = av3Var5;
                                                        function22 = function29;
                                                        function04 = function09;
                                                        emailAuthViewModel2 = emailAuthViewModel5;
                                                        gp0Var = gp0Var102222;
                                                    }
                                                }
                                                i9 = 3;
                                                C3844wt c3844wt3 = new C3844wt(i9);
                                                c3844wt3.f41737e = emailAuthViewModel5;
                                                uy3Var4 = uy3Var7;
                                                c3844wt3.f41738i = uy3Var4;
                                                c3844wt3.f41739v = uy3Var3;
                                                VarHandle.storeStoreFence();
                                                gp0Var4.m11851o0(c3844wt3);
                                                obj4 = c3844wt3;
                                                i10 = i8;
                                                Object obj132 = obj3;
                                                int i272 = i9;
                                                uy3 uy3Var102 = uy3Var4;
                                                vb4.m20016a(AuthEmailSignUpScreen$lambda$10, (Function1) obj4, m626e, z13, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$372437514$ui(), null, false, ih4Var, t13Var2, null, true, 0, 0, defaultRoundedCornerShape2, m909e2, gp0Var4, 12583296, 12779520, 1916784);
                                                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                                av3 m626e22 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                                String AuthEmailSignUpScreen$lambda$132 = AuthEmailSignUpScreen$lambda$13(uy3Var9);
                                                int i282 = 1;
                                                boolean z142 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                                ih4 ih4Var22 = new ih4();
                                                int i292 = 7;
                                                t13 t13Var32 = new t13(i292, i292, 115);
                                                boolean m11832f52 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                                                if (i24 > 256) {
                                                }
                                                i11 = i10;
                                                if ((i11 & 384) != 256) {
                                                }
                                                z8 = true;
                                                m11832f = m11832f52 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                                                Object m11815Q1622 = gp0Var4.m11815Q();
                                                if (m11832f) {
                                                }
                                                C3875xn c3875xn22 = new C3875xn(i282);
                                                c3875xn22.f42568w = nq5Var;
                                                c3875xn22.f42561A = emailAuthViewModel5;
                                                obj6 = obj5;
                                                c3875xn22.f42562B = str;
                                                c3875xn22.f42565e = zt5Var4;
                                                c3875xn22.f42563L = m980b;
                                                zt5Var = zt5Var4;
                                                uy3Var5 = uy3Var102;
                                                c3875xn22.f42566i = uy3Var5;
                                                c3875xn22.f42567v = uy3Var6;
                                                VarHandle.storeStoreFence();
                                                gp0Var4.m11851o0(c3875xn22);
                                                obj7 = c3875xn22;
                                                uy3 uy3Var11222 = uy3Var5;
                                                r13 r13Var222 = new r13((Function1) obj7, null, 62);
                                                Object obj14222 = obj6;
                                                i12 = i11;
                                                zt5Var2 = zt5Var;
                                                m46 m909e3222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                                e95 defaultRoundedCornerShape3222 = ThemeKt.getDefaultRoundedCornerShape();
                                                boolean m11832f6222 = gp0Var4.m11832f(uy3Var3);
                                                if (i24 > 256) {
                                                }
                                                i13 = i12;
                                                if ((i13 & 384) != 256) {
                                                }
                                                z9 = true;
                                                z10 = m11832f6222 | z9;
                                                Object m11815Q172222 = gp0Var4.m11815Q();
                                                if (z10) {
                                                }
                                                i14 = 1;
                                                C3844wt c3844wt2222 = new C3844wt(i14);
                                                c3844wt2222.f41737e = emailAuthViewModel5;
                                                c3844wt2222.f41738i = uy3Var9;
                                                c3844wt2222.f41739v = uy3Var3;
                                                VarHandle.storeStoreFence();
                                                gp0Var4.m11851o0(c3844wt2222);
                                                obj9 = c3844wt2222;
                                                int i3022222 = i13;
                                                Object obj1522222 = obj8;
                                                vb4.m20016a(AuthEmailSignUpScreen$lambda$132, (Function1) obj9, m626e22, z142, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var22, t13Var32, r13Var222, true, 0, 0, defaultRoundedCornerShape3222, m909e3222, gp0Var4, 12583296, 12779520, 1851248);
                                                gp0 gp0Var522222 = gp0Var4;
                                                AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var522222);
                                                if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                                }
                                                DpSize dpSize422222 = dpSize;
                                                xu3 xu3Var422222 = xu3Var;
                                                xp5.m20989u(dpSize422222, xu3Var422222, gp0Var2);
                                                if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                                }
                                                av3 m626e422222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                                if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                                }
                                                m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i3022222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                                Object m11815Q1822222 = gp0Var3.m11815Q();
                                                if (m11832f2) {
                                                }
                                                C3920yt c3920yt22222 = new C3920yt();
                                                c3920yt22222.f43702d = nq5Var;
                                                c3920yt22222.f43703e = emailAuthViewModel5;
                                                c3920yt22222.f43704i = str;
                                                c3920yt22222.f43705v = uy3Var11222;
                                                c3920yt22222.f43706w = uy3Var6;
                                                VarHandle.storeStoreFence();
                                                gp0Var3.m11851o0(c3920yt22222);
                                                obj10 = c3920yt22222;
                                                gp0 gp0Var922222 = gp0Var3;
                                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e422222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var922222, 390, 248);
                                                gp0 gp0Var1022222 = gp0Var922222;
                                                nf4.m16947b(gp0Var1022222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                                gp0Var1022222.m11854q(true);
                                                if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                                }
                                                gp0Var1022222.m11854q(true);
                                                function05 = function07;
                                                av3Var2 = av3Var5;
                                                function22 = function29;
                                                function04 = function09;
                                                emailAuthViewModel2 = emailAuthViewModel5;
                                                gp0Var = gp0Var1022222;
                                            }
                                        } else {
                                            i8 = i7;
                                        }
                                        z6 = true;
                                        z7 = m11832f4 | z6;
                                        Object m11815Q152 = gp0Var4.m11815Q();
                                        if (z7) {
                                        }
                                        i9 = 3;
                                        C3844wt c3844wt32 = new C3844wt(i9);
                                        c3844wt32.f41737e = emailAuthViewModel5;
                                        uy3Var4 = uy3Var7;
                                        c3844wt32.f41738i = uy3Var4;
                                        c3844wt32.f41739v = uy3Var3;
                                        VarHandle.storeStoreFence();
                                        gp0Var4.m11851o0(c3844wt32);
                                        obj4 = c3844wt32;
                                        i10 = i8;
                                        Object obj1322 = obj3;
                                        int i2722 = i9;
                                        uy3 uy3Var1022 = uy3Var4;
                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$10, (Function1) obj4, m626e, z13, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$372437514$ui(), null, false, ih4Var, t13Var2, null, true, 0, 0, defaultRoundedCornerShape2, m909e2, gp0Var4, 12583296, 12779520, 1916784);
                                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                        av3 m626e222 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                        String AuthEmailSignUpScreen$lambda$1322 = AuthEmailSignUpScreen$lambda$13(uy3Var9);
                                        int i2822 = 1;
                                        boolean z1422 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                        ih4 ih4Var222 = new ih4();
                                        int i2922 = 7;
                                        t13 t13Var322 = new t13(i2922, i2922, 115);
                                        boolean m11832f522 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                                        if (i24 > 256) {
                                        }
                                        i11 = i10;
                                        if ((i11 & 384) != 256) {
                                        }
                                        z8 = true;
                                        m11832f = m11832f522 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                                        Object m11815Q16222 = gp0Var4.m11815Q();
                                        if (m11832f) {
                                        }
                                        C3875xn c3875xn222 = new C3875xn(i2822);
                                        c3875xn222.f42568w = nq5Var;
                                        c3875xn222.f42561A = emailAuthViewModel5;
                                        obj6 = obj5;
                                        c3875xn222.f42562B = str;
                                        c3875xn222.f42565e = zt5Var4;
                                        c3875xn222.f42563L = m980b;
                                        zt5Var = zt5Var4;
                                        uy3Var5 = uy3Var1022;
                                        c3875xn222.f42566i = uy3Var5;
                                        c3875xn222.f42567v = uy3Var6;
                                        VarHandle.storeStoreFence();
                                        gp0Var4.m11851o0(c3875xn222);
                                        obj7 = c3875xn222;
                                        uy3 uy3Var112222 = uy3Var5;
                                        r13 r13Var2222 = new r13((Function1) obj7, null, 62);
                                        Object obj142222 = obj6;
                                        i12 = i11;
                                        zt5Var2 = zt5Var;
                                        m46 m909e32222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                        e95 defaultRoundedCornerShape32222 = ThemeKt.getDefaultRoundedCornerShape();
                                        boolean m11832f62222 = gp0Var4.m11832f(uy3Var3);
                                        if (i24 > 256) {
                                        }
                                        i13 = i12;
                                        if ((i13 & 384) != 256) {
                                        }
                                        z9 = true;
                                        z10 = m11832f62222 | z9;
                                        Object m11815Q1722222 = gp0Var4.m11815Q();
                                        if (z10) {
                                        }
                                        i14 = 1;
                                        C3844wt c3844wt22222 = new C3844wt(i14);
                                        c3844wt22222.f41737e = emailAuthViewModel5;
                                        c3844wt22222.f41738i = uy3Var9;
                                        c3844wt22222.f41739v = uy3Var3;
                                        VarHandle.storeStoreFence();
                                        gp0Var4.m11851o0(c3844wt22222);
                                        obj9 = c3844wt22222;
                                        int i30222222 = i13;
                                        Object obj15222222 = obj8;
                                        vb4.m20016a(AuthEmailSignUpScreen$lambda$1322, (Function1) obj9, m626e222, z1422, null, null, composableSingletons$AuthEmailSignUpScreenKt.getLambda$430419787$ui(), null, false, ih4Var222, t13Var322, r13Var2222, true, 0, 0, defaultRoundedCornerShape32222, m909e32222, gp0Var4, 12583296, 12779520, 1851248);
                                        gp0 gp0Var5222222 = gp0Var4;
                                        AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var5222222);
                                        if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                        }
                                        DpSize dpSize4222222 = dpSize;
                                        xu3 xu3Var4222222 = xu3Var;
                                        xp5.m20989u(dpSize4222222, xu3Var4222222, gp0Var2);
                                        if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                        }
                                        av3 m626e4222222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                        if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                        }
                                        m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i30222222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                        Object m11815Q18222222 = gp0Var3.m11815Q();
                                        if (m11832f2) {
                                        }
                                        C3920yt c3920yt222222 = new C3920yt();
                                        c3920yt222222.f43702d = nq5Var;
                                        c3920yt222222.f43703e = emailAuthViewModel5;
                                        c3920yt222222.f43704i = str;
                                        c3920yt222222.f43705v = uy3Var112222;
                                        c3920yt222222.f43706w = uy3Var6;
                                        VarHandle.storeStoreFence();
                                        gp0Var3.m11851o0(c3920yt222222);
                                        obj10 = c3920yt222222;
                                        gp0 gp0Var9222222 = gp0Var3;
                                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e4222222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var9222222, 390, 248);
                                        gp0 gp0Var10222222 = gp0Var9222222;
                                        nf4.m16947b(gp0Var10222222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                        gp0Var10222222.m11854q(true);
                                        if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                        }
                                        gp0Var10222222.m11854q(true);
                                        function05 = function07;
                                        av3Var2 = av3Var5;
                                        function22 = function29;
                                        function04 = function09;
                                        emailAuthViewModel2 = emailAuthViewModel5;
                                        gp0Var = gp0Var10222222;
                                    }
                                }
                                C3844wt c3844wt4 = new C3844wt(2);
                                c3844wt4.f41737e = emailAuthViewModel5;
                                c3844wt4.f41738i = uy3Var6;
                                c3844wt4.f41739v = uy3Var3;
                                VarHandle.storeStoreFence();
                                gp0Var4.m11851o0(c3844wt4);
                                obj2 = c3844wt4;
                                ComposableSingletons$AuthEmailSignUpScreenKt composableSingletons$AuthEmailSignUpScreenKt2 = ComposableSingletons$AuthEmailSignUpScreenKt.INSTANCE;
                                i7 = i6;
                                Object obj122 = obj;
                                vb4.m20016a(AuthEmailSignUpScreen$lambda$7, (Function1) obj2, m11344y, z12, null, null, composableSingletons$AuthEmailSignUpScreenKt2.getLambda$584041491$ui(), null, false, null, t13Var, null, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var4, 12582912, 12779520, 1933168);
                                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                av3 m626e5 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                String AuthEmailSignUpScreen$lambda$102 = AuthEmailSignUpScreen$lambda$10(uy3Var7);
                                boolean z132 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                ih4 ih4Var3 = new ih4();
                                t13 t13Var22 = new t13(7, 6, 115);
                                m46 m909e22 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                e95 defaultRoundedCornerShape22 = ThemeKt.getDefaultRoundedCornerShape();
                                boolean m11832f42 = gp0Var4.m11832f(uy3Var3);
                                if (i24 > 256) {
                                }
                                i8 = i7;
                                if ((i8 & 384) != 256) {
                                }
                                z6 = true;
                                z7 = m11832f42 | z6;
                                Object m11815Q1522 = gp0Var4.m11815Q();
                                if (z7) {
                                }
                                i9 = 3;
                                C3844wt c3844wt322 = new C3844wt(i9);
                                c3844wt322.f41737e = emailAuthViewModel5;
                                uy3Var4 = uy3Var7;
                                c3844wt322.f41738i = uy3Var4;
                                c3844wt322.f41739v = uy3Var3;
                                VarHandle.storeStoreFence();
                                gp0Var4.m11851o0(c3844wt322);
                                obj4 = c3844wt322;
                                i10 = i8;
                                Object obj13222 = obj3;
                                int i27222 = i9;
                                uy3 uy3Var10222 = uy3Var4;
                                vb4.m20016a(AuthEmailSignUpScreen$lambda$102, (Function1) obj4, m626e5, z132, null, null, composableSingletons$AuthEmailSignUpScreenKt2.getLambda$372437514$ui(), null, false, ih4Var3, t13Var22, null, true, 0, 0, defaultRoundedCornerShape22, m909e22, gp0Var4, 12583296, 12779520, 1916784);
                                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                                av3 m626e2222 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                String AuthEmailSignUpScreen$lambda$13222 = AuthEmailSignUpScreen$lambda$13(uy3Var9);
                                int i28222 = 1;
                                boolean z14222 = !AuthEmailSignUpScreen$lambda$3(m980b);
                                ih4 ih4Var2222 = new ih4();
                                int i29222 = 7;
                                t13 t13Var3222 = new t13(i29222, i29222, 115);
                                boolean m11832f5222 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                                if (i24 > 256) {
                                }
                                i11 = i10;
                                if ((i11 & 384) != 256) {
                                }
                                z8 = true;
                                m11832f = m11832f5222 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                                Object m11815Q162222 = gp0Var4.m11815Q();
                                if (m11832f) {
                                }
                                C3875xn c3875xn2222 = new C3875xn(i28222);
                                c3875xn2222.f42568w = nq5Var;
                                c3875xn2222.f42561A = emailAuthViewModel5;
                                obj6 = obj5;
                                c3875xn2222.f42562B = str;
                                c3875xn2222.f42565e = zt5Var4;
                                c3875xn2222.f42563L = m980b;
                                zt5Var = zt5Var4;
                                uy3Var5 = uy3Var10222;
                                c3875xn2222.f42566i = uy3Var5;
                                c3875xn2222.f42567v = uy3Var6;
                                VarHandle.storeStoreFence();
                                gp0Var4.m11851o0(c3875xn2222);
                                obj7 = c3875xn2222;
                                uy3 uy3Var1122222 = uy3Var5;
                                r13 r13Var22222 = new r13((Function1) obj7, null, 62);
                                Object obj1422222 = obj6;
                                i12 = i11;
                                zt5Var2 = zt5Var;
                                m46 m909e322222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                                e95 defaultRoundedCornerShape322222 = ThemeKt.getDefaultRoundedCornerShape();
                                boolean m11832f622222 = gp0Var4.m11832f(uy3Var3);
                                if (i24 > 256) {
                                }
                                i13 = i12;
                                if ((i13 & 384) != 256) {
                                }
                                z9 = true;
                                z10 = m11832f622222 | z9;
                                Object m11815Q17222222 = gp0Var4.m11815Q();
                                if (z10) {
                                }
                                i14 = 1;
                                C3844wt c3844wt222222 = new C3844wt(i14);
                                c3844wt222222.f41737e = emailAuthViewModel5;
                                c3844wt222222.f41738i = uy3Var9;
                                c3844wt222222.f41739v = uy3Var3;
                                VarHandle.storeStoreFence();
                                gp0Var4.m11851o0(c3844wt222222);
                                obj9 = c3844wt222222;
                                int i302222222 = i13;
                                Object obj152222222 = obj8;
                                vb4.m20016a(AuthEmailSignUpScreen$lambda$13222, (Function1) obj9, m626e2222, z14222, null, null, composableSingletons$AuthEmailSignUpScreenKt2.getLambda$430419787$ui(), null, false, ih4Var2222, t13Var3222, r13Var22222, true, 0, 0, defaultRoundedCornerShape322222, m909e322222, gp0Var4, 12583296, 12779520, 1851248);
                                gp0 gp0Var52222222 = gp0Var4;
                                AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var52222222);
                                if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                                }
                                DpSize dpSize42222222 = dpSize;
                                xu3 xu3Var42222222 = xu3Var;
                                xp5.m20989u(dpSize42222222, xu3Var42222222, gp0Var2);
                                if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                                }
                                av3 m626e42222222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                                if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                                }
                                m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i302222222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                                Object m11815Q182222222 = gp0Var3.m11815Q();
                                if (m11832f2) {
                                }
                                C3920yt c3920yt2222222 = new C3920yt();
                                c3920yt2222222.f43702d = nq5Var;
                                c3920yt2222222.f43703e = emailAuthViewModel5;
                                c3920yt2222222.f43704i = str;
                                c3920yt2222222.f43705v = uy3Var1122222;
                                c3920yt2222222.f43706w = uy3Var6;
                                VarHandle.storeStoreFence();
                                gp0Var3.m11851o0(c3920yt2222222);
                                obj10 = c3920yt2222222;
                                gp0 gp0Var92222222 = gp0Var3;
                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e42222222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var92222222, 390, 248);
                                gp0 gp0Var102222222 = gp0Var92222222;
                                nf4.m16947b(gp0Var102222222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                                gp0Var102222222.m11854q(true);
                                if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                                }
                                gp0Var102222222.m11854q(true);
                                function05 = function07;
                                av3Var2 = av3Var5;
                                function22 = function29;
                                function04 = function09;
                                emailAuthViewModel2 = emailAuthViewModel5;
                                gp0Var = gp0Var102222222;
                            }
                        } else {
                            i6 = i5;
                        }
                        z4 = true;
                        z5 = m11832f3 | z4;
                        Object m11815Q142 = gp0Var4.m11815Q();
                        if (z5) {
                        }
                        C3844wt c3844wt42 = new C3844wt(2);
                        c3844wt42.f41737e = emailAuthViewModel5;
                        c3844wt42.f41738i = uy3Var6;
                        c3844wt42.f41739v = uy3Var3;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3844wt42);
                        obj2 = c3844wt42;
                        ComposableSingletons$AuthEmailSignUpScreenKt composableSingletons$AuthEmailSignUpScreenKt22 = ComposableSingletons$AuthEmailSignUpScreenKt.INSTANCE;
                        i7 = i6;
                        Object obj1222 = obj;
                        vb4.m20016a(AuthEmailSignUpScreen$lambda$7, (Function1) obj2, m11344y, z12, null, null, composableSingletons$AuthEmailSignUpScreenKt22.getLambda$584041491$ui(), null, false, null, t13Var, null, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var4, 12582912, 12779520, 1933168);
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                        av3 m626e52 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                        String AuthEmailSignUpScreen$lambda$1022 = AuthEmailSignUpScreen$lambda$10(uy3Var7);
                        boolean z1322 = !AuthEmailSignUpScreen$lambda$3(m980b);
                        ih4 ih4Var32 = new ih4();
                        t13 t13Var222 = new t13(7, 6, 115);
                        m46 m909e222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                        e95 defaultRoundedCornerShape222 = ThemeKt.getDefaultRoundedCornerShape();
                        boolean m11832f422 = gp0Var4.m11832f(uy3Var3);
                        if (i24 > 256) {
                        }
                        i8 = i7;
                        if ((i8 & 384) != 256) {
                        }
                        z6 = true;
                        z7 = m11832f422 | z6;
                        Object m11815Q15222 = gp0Var4.m11815Q();
                        if (z7) {
                        }
                        i9 = 3;
                        C3844wt c3844wt3222 = new C3844wt(i9);
                        c3844wt3222.f41737e = emailAuthViewModel5;
                        uy3Var4 = uy3Var7;
                        c3844wt3222.f41738i = uy3Var4;
                        c3844wt3222.f41739v = uy3Var3;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3844wt3222);
                        obj4 = c3844wt3222;
                        i10 = i8;
                        Object obj132222 = obj3;
                        int i272222 = i9;
                        uy3 uy3Var102222 = uy3Var4;
                        vb4.m20016a(AuthEmailSignUpScreen$lambda$1022, (Function1) obj4, m626e52, z1322, null, null, composableSingletons$AuthEmailSignUpScreenKt22.getLambda$372437514$ui(), null, false, ih4Var32, t13Var222, null, true, 0, 0, defaultRoundedCornerShape222, m909e222, gp0Var4, 12583296, 12779520, 1916784);
                        nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize3.m22712getMediumD9Ej5fM()));
                        av3 m626e22222 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                        String AuthEmailSignUpScreen$lambda$132222 = AuthEmailSignUpScreen$lambda$13(uy3Var9);
                        int i282222 = 1;
                        boolean z142222 = !AuthEmailSignUpScreen$lambda$3(m980b);
                        ih4 ih4Var22222 = new ih4();
                        int i292222 = 7;
                        t13 t13Var32222 = new t13(i292222, i292222, 115);
                        boolean m11832f52222 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                        if (i24 > 256) {
                        }
                        i11 = i10;
                        if ((i11 & 384) != 256) {
                        }
                        z8 = true;
                        m11832f = m11832f52222 | z8 | (i25 == 32) | gp0Var4.m11832f(uy3Var6);
                        Object m11815Q1622222 = gp0Var4.m11815Q();
                        if (m11832f) {
                        }
                        C3875xn c3875xn22222 = new C3875xn(i282222);
                        c3875xn22222.f42568w = nq5Var;
                        c3875xn22222.f42561A = emailAuthViewModel5;
                        obj6 = obj5;
                        c3875xn22222.f42562B = str;
                        c3875xn22222.f42565e = zt5Var4;
                        c3875xn22222.f42563L = m980b;
                        zt5Var = zt5Var4;
                        uy3Var5 = uy3Var102222;
                        c3875xn22222.f42566i = uy3Var5;
                        c3875xn22222.f42567v = uy3Var6;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3875xn22222);
                        obj7 = c3875xn22222;
                        uy3 uy3Var11222222 = uy3Var5;
                        r13 r13Var222222 = new r13((Function1) obj7, null, 62);
                        Object obj14222222 = obj6;
                        i12 = i11;
                        zt5Var2 = zt5Var;
                        m46 m909e3222222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                        e95 defaultRoundedCornerShape3222222 = ThemeKt.getDefaultRoundedCornerShape();
                        boolean m11832f6222222 = gp0Var4.m11832f(uy3Var3);
                        if (i24 > 256) {
                        }
                        i13 = i12;
                        if ((i13 & 384) != 256) {
                        }
                        z9 = true;
                        z10 = m11832f6222222 | z9;
                        Object m11815Q172222222 = gp0Var4.m11815Q();
                        if (z10) {
                        }
                        i14 = 1;
                        C3844wt c3844wt2222222 = new C3844wt(i14);
                        c3844wt2222222.f41737e = emailAuthViewModel5;
                        c3844wt2222222.f41738i = uy3Var9;
                        c3844wt2222222.f41739v = uy3Var3;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3844wt2222222);
                        obj9 = c3844wt2222222;
                        int i3022222222 = i13;
                        Object obj1522222222 = obj8;
                        vb4.m20016a(AuthEmailSignUpScreen$lambda$132222, (Function1) obj9, m626e22222, z142222, null, null, composableSingletons$AuthEmailSignUpScreenKt22.getLambda$430419787$ui(), null, false, ih4Var22222, t13Var32222, r13Var222222, true, 0, 0, defaultRoundedCornerShape3222222, m909e3222222, gp0Var4, 12583296, 12779520, 1851248);
                        gp0 gp0Var522222222 = gp0Var4;
                        AbstractC2387g.m11501w(dpSize3, xu3Var3, gp0Var522222222);
                        if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                        }
                        DpSize dpSize422222222 = dpSize;
                        xu3 xu3Var422222222 = xu3Var;
                        xp5.m20989u(dpSize422222222, xu3Var422222222, gp0Var2);
                        if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                        }
                        av3 m626e422222222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                        if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                        }
                        m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel5)) && (i3022222222 & 384) != 256) ? z11 : true) | (i25 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                        Object m11815Q1822222222 = gp0Var3.m11815Q();
                        if (m11832f2) {
                        }
                        C3920yt c3920yt22222222 = new C3920yt();
                        c3920yt22222222.f43702d = nq5Var;
                        c3920yt22222222.f43703e = emailAuthViewModel5;
                        c3920yt22222222.f43704i = str;
                        c3920yt22222222.f43705v = uy3Var11222222;
                        c3920yt22222222.f43706w = uy3Var6;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c3920yt22222222);
                        obj10 = c3920yt22222222;
                        gp0 gp0Var922222222 = gp0Var3;
                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e422222222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var922222222, 390, 248);
                        gp0 gp0Var1022222222 = gp0Var922222222;
                        nf4.m16947b(gp0Var1022222222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                        gp0Var1022222222.m11854q(true);
                        if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                        }
                        gp0Var1022222222.m11854q(true);
                        function05 = function07;
                        av3Var2 = av3Var5;
                        function22 = function29;
                        function04 = function09;
                        emailAuthViewModel2 = emailAuthViewModel5;
                        gp0Var = gp0Var1022222222;
                    }
                } else {
                    uy3Var2 = uy3Var8;
                }
                z = true;
                m11815Q = gp0Var4.m11815Q();
                if (!z) {
                }
                m11815Q = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$4$1(emailAuthViewModel4, null);
                gp0Var4.m11851o0(m11815Q);
                tj1.m19490d(gp0Var4, unit, (Function2) m11815Q);
                m11815Q2 = gp0Var4.m11815Q();
                if (m11815Q2 == obj11) {
                }
                tj1.m19490d(gp0Var4, unit, (Function2) m11815Q2);
                int i252 = i4 & 112;
                z2 = ((i24 <= 256 && gp0Var4.m11836h(emailAuthViewModel4)) || (i4 & 384) == 256) | ((i4 & 7168) != 2048) | (i252 != 32);
                m11815Q3 = gp0Var4.m11815Q();
                if (!z2) {
                }
                m11815Q3 = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$6$1(emailAuthViewModel4, function24, str, null);
                gp0Var4.m11851o0(m11815Q3);
                tj1.m19490d(gp0Var4, unit, (Function2) m11815Q3);
                if (i24 <= 256) {
                }
                z3 = ((i4 & 57344) != 16384) | ((i24 <= 256 && gp0Var4.m11836h(emailAuthViewModel4)) || (i4 & 384) == 256);
                m11815Q4 = gp0Var4.m11815Q();
                if (!z3) {
                }
                m11815Q4 = new AuthEmailSignUpScreenKt$AuthEmailSignUpScreen$7$1(emailAuthViewModel4, function06, null);
                gp0Var4.m11851o0(m11815Q4);
                tj1.m19490d(gp0Var4, unit, (Function2) m11815Q4);
                FillElement fillElement2 = AbstractC0119b.f2069c;
                av3 then3 = av3Var3.then(fillElement2);
                qn3 m20769d3 = x40.m20769d(g26.f18716v, false);
                int hashCode4 = Long.hashCode(gp0Var4.f19555T);
                gj4 m11844l4 = gp0Var4.m11844l();
                av3 m1010d4 = AbstractC0308b.m1010d(gp0Var4, then3);
                vo0.f40536a.getClass();
                i5 = i4;
                Function0 function082 = C0370d.f4407b;
                gp0Var4.m11839i0();
                if (gp0Var4.f19554S) {
                }
                Function2 function252 = C0370d.f4412g;
                ha4.m12129z(gp0Var4, m20769d3, function252);
                Function2 function262 = C0370d.f4411f;
                ha4.m12129z(gp0Var4, m11844l4, function262);
                Integer valueOf2 = Integer.valueOf(hashCode4);
                Function2 function272 = C0370d.f4415j;
                ha4.m12122s(gp0Var4, valueOf2, function272);
                Function1 function12 = C0370d.f4416k;
                ha4.m12126w(gp0Var4, function12);
                Function2 function282 = C0370d.f4409d;
                ha4.m12129z(gp0Var4, m1010d4, function282);
                int i262 = wk0.f41521n;
                long j2 = wk0.f41513f;
                gf2 gf2Var2 = np3.f32564O;
                av3 av3Var52 = av3Var3;
                av3 then22 = nx3.m17272q(xu3Var3, j2, gf2Var2).then(fillElement2);
                DpSize dpSize32 = DpSize.INSTANCE;
                EmailAuthViewModel emailAuthViewModel52 = emailAuthViewModel4;
                av3 m19692R2 = u26.m19692R(qa7.m18209S(qa7.m18209S(then22, dpSize32.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize32.m22710getLargeD9Ej5fM(), 1), m19690P, true, true);
                ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var4, 54);
                int hashCode22 = Long.hashCode(gp0Var4.f19555T);
                gj4 m11844l22 = gp0Var4.m11844l();
                av3 m1010d22 = AbstractC0308b.m1010d(gp0Var4, m19692R2);
                gp0Var4.m11839i0();
                if (gp0Var4.f19554S) {
                }
                ha4.m12129z(gp0Var4, m17638a2, function252);
                ha4.m12129z(gp0Var4, m11844l22, function262);
                db0.m9173w(hashCode22, gp0Var4, function272, gp0Var4, function12);
                ha4.m12129z(gp0Var4, m1010d22, function282);
                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize32.m22709getHugeD9Ej5fM()));
                Function2<? super String, ? super String, Unit> function292 = function24;
                Function0<Unit> function092 = function06;
                uy3 uy3Var92 = uy3Var2;
                uy3Var3 = uy3Var;
                h76.m12055d("Create account", AbstractC0119b.m639r(xu3Var3, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getExtraLargeTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443), gp0Var4, 6, 0, 131064);
                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize32.m22715getSmallD9Ej5fM()));
                h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var4, (i5 >> 3) & 14, 0, 130042);
                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize32.m22706getExtraLargeD9Ej5fM()));
                av3 m11344y2 = fp2.m11344y(AbstractC0119b.m626e(xu3Var3, 1.0f), g02Var);
                String AuthEmailSignUpScreen$lambda$72 = AuthEmailSignUpScreen$lambda$7(uy3Var6);
                boolean z122 = !AuthEmailSignUpScreen$lambda$3(m980b);
                t13 t13Var4 = new t13(0, 6, 118);
                m46 m909e4 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                e95 defaultRoundedCornerShape4 = ThemeKt.getDefaultRoundedCornerShape();
                boolean m11832f32 = gp0Var4.m11832f(uy3Var6) | gp0Var4.m11832f(uy3Var3);
                if (i24 > 256) {
                }
                i6 = i5;
                if ((i6 & 384) != 256) {
                }
                z4 = true;
                z5 = m11832f32 | z4;
                Object m11815Q1422 = gp0Var4.m11815Q();
                if (z5) {
                }
                C3844wt c3844wt422 = new C3844wt(2);
                c3844wt422.f41737e = emailAuthViewModel52;
                c3844wt422.f41738i = uy3Var6;
                c3844wt422.f41739v = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var4.m11851o0(c3844wt422);
                obj2 = c3844wt422;
                ComposableSingletons$AuthEmailSignUpScreenKt composableSingletons$AuthEmailSignUpScreenKt222 = ComposableSingletons$AuthEmailSignUpScreenKt.INSTANCE;
                i7 = i6;
                Object obj12222 = obj;
                vb4.m20016a(AuthEmailSignUpScreen$lambda$72, (Function1) obj2, m11344y2, z122, null, null, composableSingletons$AuthEmailSignUpScreenKt222.getLambda$584041491$ui(), null, false, null, t13Var4, null, true, 0, 0, defaultRoundedCornerShape4, m909e4, gp0Var4, 12582912, 12779520, 1933168);
                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize32.m22712getMediumD9Ej5fM()));
                av3 m626e522 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                String AuthEmailSignUpScreen$lambda$10222 = AuthEmailSignUpScreen$lambda$10(uy3Var7);
                boolean z13222 = !AuthEmailSignUpScreen$lambda$3(m980b);
                ih4 ih4Var322 = new ih4();
                t13 t13Var2222 = new t13(7, 6, 115);
                m46 m909e2222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                e95 defaultRoundedCornerShape2222 = ThemeKt.getDefaultRoundedCornerShape();
                boolean m11832f4222 = gp0Var4.m11832f(uy3Var3);
                if (i24 > 256) {
                }
                i8 = i7;
                if ((i8 & 384) != 256) {
                }
                z6 = true;
                z7 = m11832f4222 | z6;
                Object m11815Q152222 = gp0Var4.m11815Q();
                if (z7) {
                }
                i9 = 3;
                C3844wt c3844wt32222 = new C3844wt(i9);
                c3844wt32222.f41737e = emailAuthViewModel52;
                uy3Var4 = uy3Var7;
                c3844wt32222.f41738i = uy3Var4;
                c3844wt32222.f41739v = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var4.m11851o0(c3844wt32222);
                obj4 = c3844wt32222;
                i10 = i8;
                Object obj1322222 = obj3;
                int i2722222 = i9;
                uy3 uy3Var1022222 = uy3Var4;
                vb4.m20016a(AuthEmailSignUpScreen$lambda$10222, (Function1) obj4, m626e522, z13222, null, null, composableSingletons$AuthEmailSignUpScreenKt222.getLambda$372437514$ui(), null, false, ih4Var322, t13Var2222, null, true, 0, 0, defaultRoundedCornerShape2222, m909e2222, gp0Var4, 12583296, 12779520, 1916784);
                nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var3, dpSize32.m22712getMediumD9Ej5fM()));
                av3 m626e222222 = AbstractC0119b.m626e(xu3Var3, 1.0f);
                String AuthEmailSignUpScreen$lambda$1322222 = AuthEmailSignUpScreen$lambda$13(uy3Var92);
                int i2822222 = 1;
                boolean z1422222 = !AuthEmailSignUpScreen$lambda$3(m980b);
                ih4 ih4Var222222 = new ih4();
                int i2922222 = 7;
                t13 t13Var322222 = new t13(i2922222, i2922222, 115);
                boolean m11832f522222 = gp0Var4.m11832f(nq5Var) | gp0Var4.m11832f(m980b);
                if (i24 > 256) {
                }
                i11 = i10;
                if ((i11 & 384) != 256) {
                }
                z8 = true;
                m11832f = m11832f522222 | z8 | (i252 == 32) | gp0Var4.m11832f(uy3Var6);
                Object m11815Q16222222 = gp0Var4.m11815Q();
                if (m11832f) {
                }
                C3875xn c3875xn222222 = new C3875xn(i2822222);
                c3875xn222222.f42568w = nq5Var;
                c3875xn222222.f42561A = emailAuthViewModel52;
                obj6 = obj5;
                c3875xn222222.f42562B = str;
                c3875xn222222.f42565e = zt5Var4;
                c3875xn222222.f42563L = m980b;
                zt5Var = zt5Var4;
                uy3Var5 = uy3Var1022222;
                c3875xn222222.f42566i = uy3Var5;
                c3875xn222222.f42567v = uy3Var6;
                VarHandle.storeStoreFence();
                gp0Var4.m11851o0(c3875xn222222);
                obj7 = c3875xn222222;
                uy3 uy3Var112222222 = uy3Var5;
                r13 r13Var2222222 = new r13((Function1) obj7, null, 62);
                Object obj142222222 = obj6;
                i12 = i11;
                zt5Var2 = zt5Var;
                m46 m909e32222222 = C0287v.m909e(ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, ColorKt.getNeutral900(), ColorKt.getNeutral900(), ColorKt.getNeutral900(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, gp0Var4, 2147477244);
                e95 defaultRoundedCornerShape32222222 = ThemeKt.getDefaultRoundedCornerShape();
                boolean m11832f62222222 = gp0Var4.m11832f(uy3Var3);
                if (i24 > 256) {
                }
                i13 = i12;
                if ((i13 & 384) != 256) {
                }
                z9 = true;
                z10 = m11832f62222222 | z9;
                Object m11815Q1722222222 = gp0Var4.m11815Q();
                if (z10) {
                }
                i14 = 1;
                C3844wt c3844wt22222222 = new C3844wt(i14);
                c3844wt22222222.f41737e = emailAuthViewModel52;
                c3844wt22222222.f41738i = uy3Var92;
                c3844wt22222222.f41739v = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var4.m11851o0(c3844wt22222222);
                obj9 = c3844wt22222222;
                int i30222222222 = i13;
                Object obj15222222222 = obj8;
                vb4.m20016a(AuthEmailSignUpScreen$lambda$1322222, (Function1) obj9, m626e222222, z1422222, null, null, composableSingletons$AuthEmailSignUpScreenKt222.getLambda$430419787$ui(), null, false, ih4Var222222, t13Var322222, r13Var2222222, true, 0, 0, defaultRoundedCornerShape32222222, m909e32222222, gp0Var4, 12583296, 12779520, 1851248);
                gp0 gp0Var5222222222 = gp0Var4;
                AbstractC2387g.m11501w(dpSize32, xu3Var3, gp0Var5222222222);
                if (AuthEmailSignUpScreen$lambda$16(zt5Var3) == null) {
                }
                DpSize dpSize4222222222 = dpSize;
                xu3 xu3Var4222222222 = xu3Var;
                xp5.m20989u(dpSize4222222222, xu3Var4222222222, gp0Var2);
                if (AuthEmailSignUpScreen$lambda$4(uy3Var3) == null) {
                }
                av3 m626e4222222222 = AbstractC0119b.m626e(xu3Var2, 1.0f);
                if (AuthEmailSignUpScreen$lambda$18(zt5Var2)) {
                }
                m11832f2 = gp0Var3.m11832f(nq5Var) | (((i24 > 256 || !gp0Var3.m11836h(emailAuthViewModel52)) && (i30222222222 & 384) != 256) ? z11 : true) | (i252 != 32 ? true : z11) | gp0Var3.m11832f(uy3Var6);
                Object m11815Q18222222222 = gp0Var3.m11815Q();
                if (m11832f2) {
                }
                C3920yt c3920yt222222222 = new C3920yt();
                c3920yt222222222.f43702d = nq5Var;
                c3920yt222222222.f43703e = emailAuthViewModel52;
                c3920yt222222222.f43704i = str;
                c3920yt222222222.f43705v = uy3Var112222222;
                c3920yt222222222.f43706w = uy3Var6;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c3920yt222222222);
                obj10 = c3920yt222222222;
                gp0 gp0Var9222222222 = gp0Var3;
                ButtonComponentsKt.m22732AuthButtonNikODws(m626e4222222222, z15, "Create account", 0L, 0L, 0L, 0L, null, (Function0) obj10, gp0Var9222222222, 390, 248);
                gp0 gp0Var10222222222 = gp0Var9222222222;
                nf4.m16947b(gp0Var10222222222, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                gp0Var10222222222.m11854q(true);
                if (AuthEmailSignUpScreen$lambda$3(m980b)) {
                }
                gp0Var10222222222.m11854q(true);
                function05 = function07;
                av3Var2 = av3Var52;
                function22 = function292;
                function04 = function092;
                emailAuthViewModel2 = emailAuthViewModel52;
                gp0Var = gp0Var10222222222;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3762un c3762un = new C3762un(2);
                c3762un.f39696A = av3Var2;
                c3762un.f39698L = str;
                c3762un.f39699M = emailAuthViewModel2;
                c3762un.f39701e = function22;
                c3762un.f39702i = function04;
                c3762un.f39697B = function05;
                c3762un.f39703v = i;
                c3762un.f39704w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3762un;
                return;
            }
            return;
        }
        function03 = function0;
        if (gp0Var4.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$0$0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Unit.f27308a;
    }

    private static final String AuthEmailSignUpScreen$lambda$10(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    private static final String AuthEmailSignUpScreen$lambda$13(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AuthEmailSignUpScreen$lambda$15$0(uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3) {
        if (AuthEmailSignUpScreen$lambda$10(uy3Var).length() > 0 && AuthEmailSignUpScreen$lambda$10(uy3Var).length() < 6) {
            return "Password must be at least 6 characters.";
        }
        if (AuthEmailSignUpScreen$lambda$10(uy3Var).length() > 0 && AuthEmailSignUpScreen$lambda$10(uy3Var).length() > 72) {
            return "Password must be at most 72 characters.";
        }
        if (AuthEmailSignUpScreen$lambda$10(uy3Var).length() > 0 && !StringsKt.m15169N(AuthEmailSignUpScreen$lambda$7(uy3Var2)) && C3328d.m15207n(AuthEmailSignUpScreen$lambda$10(uy3Var), StringsKt.m15189h0(AuthEmailSignUpScreen$lambda$7(uy3Var2)).toString(), true)) {
            return "Password cannot be the same as your name.";
        }
        if (AuthEmailSignUpScreen$lambda$13(uy3Var3).length() <= 0 || Intrinsics.m14858c(AuthEmailSignUpScreen$lambda$10(uy3Var), AuthEmailSignUpScreen$lambda$13(uy3Var3))) {
            return null;
        }
        return "Passwords do not match.";
    }

    private static final String AuthEmailSignUpScreen$lambda$16(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AuthEmailSignUpScreen$lambda$17$0(uy3 uy3Var, uy3 uy3Var2, uy3 uy3Var3) {
        return !StringsKt.m15169N(AuthEmailSignUpScreen$lambda$7(uy3Var)) && AuthEmailSignUpScreen$lambda$10(uy3Var2).length() >= 6 && AuthEmailSignUpScreen$lambda$10(uy3Var2).length() <= 72 && Intrinsics.m14858c(AuthEmailSignUpScreen$lambda$10(uy3Var2), AuthEmailSignUpScreen$lambda$13(uy3Var3)) && !C3328d.m15207n(AuthEmailSignUpScreen$lambda$10(uy3Var2), StringsKt.m15189h0(AuthEmailSignUpScreen$lambda$7(uy3Var)).toString(), true);
    }

    private static final boolean AuthEmailSignUpScreen$lambda$18(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$23$0$0$0(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AuthEmailSignUpScreen$lambda$4(zt5Var) != null) {
            emailAuthViewModel.clearError();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$23$0$1$0(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AuthEmailSignUpScreen$lambda$4(zt5Var) != null) {
            emailAuthViewModel.clearError();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$23$0$2$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, String str, zt5 zt5Var, zt5 zt5Var2, uy3 uy3Var, uy3 uy3Var2, q13 q13Var) {
        q13Var.getClass();
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        if (AuthEmailSignUpScreen$lambda$18(zt5Var) && !AuthEmailSignUpScreen$lambda$3(zt5Var2)) {
            emailAuthViewModel.signUpWithEmail(str, AuthEmailSignUpScreen$lambda$10(uy3Var), StringsKt.m15189h0(AuthEmailSignUpScreen$lambda$7(uy3Var2)).toString());
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$23$0$3$0(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, zt5 zt5Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        if (AuthEmailSignUpScreen$lambda$4(zt5Var) != null) {
            emailAuthViewModel.clearError();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$23$0$4$0(nq5 nq5Var, EmailAuthViewModel emailAuthViewModel, String str, uy3 uy3Var, uy3 uy3Var2) {
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        emailAuthViewModel.signUpWithEmail(str, AuthEmailSignUpScreen$lambda$10(uy3Var), StringsKt.m15189h0(AuthEmailSignUpScreen$lambda$7(uy3Var2)).toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailSignUpScreen$lambda$24(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function2 function2, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthEmailSignUpScreen(av3Var, str, emailAuthViewModel, function2, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AuthEmailSignUpScreen$lambda$3(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String AuthEmailSignUpScreen$lambda$4(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthEmailSignUpScreen$lambda$6$0() {
        return AbstractC0302h.m985g("");
    }

    private static final String AuthEmailSignUpScreen$lambda$7(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1", m19201f = "AuthEmailVerificationScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13903d;

    /* renamed from: e */
    public final /* synthetic */ String f13904e;

    /* renamed from: i */
    public final /* synthetic */ String f13905i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1(EmailAuthViewModel emailAuthViewModel, String str, String str2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13903d = emailAuthViewModel;
        this.f13904e = str;
        this.f13905i = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1(this.f13903d, this.f13904e, this.f13905i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        EmailAuthViewModel emailAuthViewModel = this.f13903d;
        emailAuthViewModel.clearError();
        emailAuthViewModel.startVerificationPolling(this.f13904e, this.f13905i);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1", m19201f = "AuthEmailVerificationScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PUNJABI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13906d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13907e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13908i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13907e = emailAuthViewModel;
        this.f13908i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1(this.f13907e, this.f13908i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13906d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> emailVerified = this.f13907e.getEmailVerified();
            C3784v6 c3784v6 = new C3784v6(5);
            c3784v6.f40137e = this.f13908i;
            VarHandle.storeStoreFence();
            this.f13906d = 1;
            if (emailVerified.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C3784v6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1", m19201f = "AuthEmailVerificationScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TAJIK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13909d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13910e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f13911i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1(EmailAuthViewModel emailAuthViewModel, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13910e = emailAuthViewModel;
        this.f13911i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1(this.f13910e, this.f13911i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13909d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> otpRequired = this.f13910e.getOtpRequired();
            C3784v6 c3784v6 = new C3784v6(6);
            c3784v6.f40137e = this.f13911i;
            VarHandle.storeStoreFence();
            this.f13909d = 1;
            if (otpRequired.collect(c3784v6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1.java =====
package com.wispr.p010ui.auth;

import android.content.Context;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
import p000.C0659bu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1", m19201f = "AuthEmailVerificationScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_UZBEK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13912d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13913e;

    /* renamed from: i */
    public final /* synthetic */ Context f13914i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1(EmailAuthViewModel emailAuthViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13913e = emailAuthViewModel;
        this.f13914i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1(this.f13913e, this.f13914i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13912d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> resendVerificationSuccess = this.f13913e.getResendVerificationSuccess();
            C0659bu c0659bu = new C0659bu(0);
            c0659bu.f8176e = this.f13914i;
            VarHandle.storeStoreFence();
            this.f13912d = 1;
            if (resendVerificationSuccess.collect(c0659bu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthEmailVerificationScreenKt.java =====
package com.wispr.p010ui.auth;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C0629b0;
import p000.C3606qt;
import p000.C3730tt;
import p000.C3882xt;
import p000.a36;
import p000.ae1;
import p000.av3;
import p000.b22;
import p000.be1;
import p000.c86;
import p000.db0;
import p000.dp6;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001ac\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0011²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "userId", "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function0;", "", "onVerified", "onOtpRequired", "onBackPressed", "AuthEmailVerificationScreen", "(Lav3;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthEmailVerificationScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:127:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthEmailVerificationScreen(av3 av3Var, String str, String str2, EmailAuthViewModel emailAuthViewModel, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function04;
        int i4;
        String str3;
        int i5;
        Function0<Unit> function05;
        Function0<Unit> function06;
        EmailAuthViewModel emailAuthViewModel2;
        Function0<Unit> function07;
        gp0 gp0Var;
        t05 m11860u;
        gp0 gp0Var2;
        Function0<Unit> function08;
        Function0<Unit> function09;
        Function0<Unit> function010;
        int i6;
        Function0<Unit> function011;
        EmailAuthViewModel emailAuthViewModel3;
        av3 av3Var3;
        gp0 gp0Var3;
        boolean z;
        gp0 gp0Var4;
        Object obj;
        int i7;
        EmailAuthViewModel emailAuthViewModel4 = emailAuthViewModel;
        str.getClass();
        str2.getClass();
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(-1226120089);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var5.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var5.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var5.m11832f(str2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                if ((i & 4096) == 0 ? gp0Var5.m11832f(emailAuthViewModel4) : gp0Var5.m11836h(emailAuthViewModel4)) {
                    i7 = 2048;
                    i3 |= i7;
                }
            }
            i7 = 1024;
            i3 |= i7;
        }
        int i9 = i2 & 16;
        if (i9 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function04 = function0;
            i3 |= gp0Var5.m11836h(function04) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= gp0Var5.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            }
            if (gp0Var5.m11817V(i3 & 1, (i3 & 74899) == 74898)) {
                str3 = str;
                i5 = 1;
                gp0Var5.m11820Y();
                function05 = function0;
                function06 = function02;
                emailAuthViewModel2 = emailAuthViewModel4;
                function07 = function03;
                gp0Var = gp0Var5;
            } else {
                gp0Var5.m11823a0();
                int i10 = i & 1;
                int i11 = 7;
                xu3 xu3Var = xu3.f42743d;
                tf6 tf6Var = xo0.f42596a;
                if (i10 == 0 || gp0Var5.m11801C()) {
                    av3 av3Var4 = i8 != 0 ? xu3Var : av3Var2;
                    if ((i2 & 8) != 0) {
                        mp6 m19815a = uh3.m19815a(gp0Var5);
                        if (m19815a == null) {
                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        int i12 = i3;
                        dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var5), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var5);
                        gp0Var2 = gp0Var5;
                        emailAuthViewModel4 = (EmailAuthViewModel) m18243A;
                        i3 = i12 & (-7169);
                    } else {
                        gp0Var2 = gp0Var5;
                    }
                    if (i9 != 0) {
                        Object m11815Q = gp0Var2.m11815Q();
                        if (m11815Q == tf6Var) {
                            m11815Q = new C3730tt(i11);
                            gp0Var2.m11851o0(m11815Q);
                        }
                        function08 = (Function0) m11815Q;
                    } else {
                        function08 = function0;
                    }
                    if (i4 != 0) {
                        Object m11815Q2 = gp0Var2.m11815Q();
                        if (m11815Q2 == tf6Var) {
                            m11815Q2 = new C3730tt(8);
                            gp0Var2.m11851o0(m11815Q2);
                        }
                        function09 = (Function0) m11815Q2;
                    } else {
                        function09 = function02;
                    }
                    if ((i2 & 64) != 0) {
                        Object m11815Q3 = gp0Var2.m11815Q();
                        if (m11815Q3 == tf6Var) {
                            m11815Q3 = new C3730tt(9);
                            gp0Var2.m11851o0(m11815Q3);
                        }
                        function010 = (Function0) m11815Q3;
                    } else {
                        function010 = function03;
                    }
                    i6 = i3;
                    function011 = function08;
                    emailAuthViewModel3 = emailAuthViewModel4;
                    av3Var3 = av3Var4;
                    gp0Var3 = gp0Var2;
                } else {
                    gp0Var5.m11820Y();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    av3 av3Var5 = av3Var2;
                    emailAuthViewModel3 = emailAuthViewModel4;
                    av3Var3 = av3Var5;
                    function010 = function03;
                    i6 = i3;
                    function011 = function04;
                    function09 = function02;
                    gp0Var3 = gp0Var5;
                }
                gp0Var3.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var3, 0);
                Context context = (Context) gp0Var3.m11840j(AbstractC0415g.f4837b);
                uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel3.isLoading(), gp0Var3);
                uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel3.getErrorMessage(), gp0Var3);
                Unit unit = Unit.f27308a;
                int i13 = (i6 & 7168) ^ 3072;
                int i14 = i6 & 112;
                boolean z2 = ((i6 & 896) == 256) | ((i13 > 2048 && gp0Var3.m11836h(emailAuthViewModel3)) || (i6 & 3072) == 2048) | (i14 == 32);
                Object m11815Q4 = gp0Var3.m11815Q();
                if (z2 || m11815Q4 == tf6Var) {
                    m11815Q4 = new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$4$1(emailAuthViewModel3, str2, str, null);
                    gp0Var3.m11851o0(m11815Q4);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q4);
                boolean z3 = ((57344 & i6) == 16384) | ((i13 > 2048 && gp0Var3.m11836h(emailAuthViewModel3)) || (i6 & 3072) == 2048);
                Object m11815Q5 = gp0Var3.m11815Q();
                if (z3 || m11815Q5 == tf6Var) {
                    m11815Q5 = new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$5$1(emailAuthViewModel3, function011, null);
                    gp0Var3.m11851o0(m11815Q5);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q5);
                boolean z4 = ((i13 > 2048 && gp0Var3.m11836h(emailAuthViewModel3)) || (i6 & 3072) == 2048) | ((458752 & i6) == 131072);
                Object m11815Q6 = gp0Var3.m11815Q();
                if (z4 || m11815Q6 == tf6Var) {
                    m11815Q6 = new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$6$1(emailAuthViewModel3, function09, null);
                    gp0Var3.m11851o0(m11815Q6);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q6);
                boolean m11836h = ((i13 > 2048 && gp0Var3.m11836h(emailAuthViewModel3)) || (i6 & 3072) == 2048) | gp0Var3.m11836h(context);
                Object m11815Q7 = gp0Var3.m11815Q();
                if (m11836h || m11815Q7 == tf6Var) {
                    m11815Q7 = new AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$7$1(emailAuthViewModel3, context, null);
                    gp0Var3.m11851o0(m11815Q7);
                }
                tj1.m19490d(gp0Var3, unit, (Function2) m11815Q7);
                boolean z5 = (i13 > 2048 && gp0Var3.m11836h(emailAuthViewModel3)) || (i6 & 3072) == 2048;
                Object m11815Q8 = gp0Var3.m11815Q();
                Object obj2 = m11815Q8;
                if (z5 || m11815Q8 == tf6Var) {
                    C0629b0 c0629b0 = new C0629b0(7);
                    c0629b0.f7349e = emailAuthViewModel3;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(c0629b0);
                    obj2 = c0629b0;
                }
                tj1.m19488b(unit, (Function1) obj2, gp0Var3);
                FillElement fillElement = AbstractC0119b.f2069c;
                av3 then = av3Var3.then(fillElement);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l = gp0Var3.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                vo0.f40536a.getClass();
                Function0 function012 = C0370d.f4407b;
                gp0Var3.m11839i0();
                av3 av3Var6 = av3Var3;
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function012);
                } else {
                    gp0Var3.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var3, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var3, m11844l, function22);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var3, valueOf, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var3, function1);
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var3, m1010d, function24);
                EmailAuthViewModel emailAuthViewModel5 = emailAuthViewModel3;
                Function0<Unit> function013 = function011;
                av3 then2 = nx3.m17272q(xu3Var, wk0.f41513f, np3.f32564O).then(fillElement);
                DpSize dpSize = DpSize.INSTANCE;
                Function0<Unit> function014 = function09;
                av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize.m22710getLargeD9Ej5fM(), 1);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 54);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                gp0Var3.m11839i0();
                int i15 = i6;
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function012);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
                av3 m639r = AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11);
                c86 extraLargeTextStyle = TypeKt.getExtraLargeTextStyle();
                b22 b22Var = b22.f7394N;
                gp0 gp0Var6 = gp0Var3;
                h76.m12055d("Verify your email", m639r, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(extraLargeTextStyle, 0L, 0L, b22Var, null, 0L, 0L, null, 16744443), gp0Var6, 6, 0, 131064);
                nf4.m16947b(gp0Var6, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
                h76.m12055d("We sent a verification link to:", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var6, 54, 0, 130040);
                AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var6);
                h76.m12055d(str, AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16777211), gp0Var6, ((i15 >> 3) & 14) | 48, 0, 130040);
                xp5.m20989u(dpSize, xu3Var, gp0Var6);
                h76.m12055d("Please check your email and click the verification link to continue. Check your spam or trash folder if you don't see it.", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var6, 54, 0, 130040);
                gp0 gp0Var7 = gp0Var6;
                xu3 xu3Var2 = xu3Var;
                nf4.m16947b(gp0Var7, AbstractC0119b.m628g(xu3Var2, dpSize.m22710getLargeD9Ej5fM()));
                LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var7, 0, 7);
                nf4.m16947b(gp0Var7, AbstractC0119b.m628g(xu3Var2, dpSize.m22710getLargeD9Ej5fM()));
                if (AuthEmailVerificationScreen$lambda$4(m980b2) != null) {
                    gp0Var7.m11831e0(-2111805169);
                    String AuthEmailVerificationScreen$lambda$4 = AuthEmailVerificationScreen$lambda$4(m980b2);
                    AuthEmailVerificationScreen$lambda$4.getClass();
                    h76.m12055d(AuthEmailVerificationScreen$lambda$4, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var7, 0, 0, 130042);
                    gp0 gp0Var8 = gp0Var7;
                    xu3Var2 = xu3Var2;
                    nf4.m16947b(gp0Var8, AbstractC0119b.m628g(xu3Var2, dpSize.m22712getMediumD9Ej5fM()));
                    z = false;
                    gp0Var8.m11854q(false);
                    gp0Var4 = gp0Var8;
                } else {
                    z = false;
                    gp0Var7.m11831e0(-2111520713);
                    gp0Var7.m11854q(false);
                    gp0Var4 = gp0Var7;
                }
                av3 m626e = AbstractC0119b.m626e(xu3Var2, 1.0f);
                i5 = 1;
                boolean z6 = !AuthEmailVerificationScreen$lambda$3(m980b);
                emailAuthViewModel2 = emailAuthViewModel5;
                boolean z7 = ((i13 <= 2048 || !gp0Var4.m11836h(emailAuthViewModel2)) && (i15 & 3072) != 2048) ? z : true;
                if (i14 == 32) {
                    z = true;
                }
                boolean z8 = z7 | z;
                Object m11815Q9 = gp0Var4.m11815Q();
                if (z8 || m11815Q9 == tf6Var) {
                    C3606qt c3606qt = new C3606qt(i5);
                    c3606qt.f35788e = emailAuthViewModel2;
                    str3 = str;
                    c3606qt.f35789i = str3;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(c3606qt);
                    obj = c3606qt;
                } else {
                    str3 = str;
                    obj = m11815Q9;
                }
                ButtonComponentsKt.SecondaryAuthButton(m626e, z6, "Resend verification email", null, (Function0) obj, gp0Var4, 390, 8);
                nf4.m16947b(gp0Var4, ColumnScopeInstance.f2043a.m621c(xu3Var2, 1.0f, true));
                gp0Var4.m11854q(true);
                gp0Var4.m11854q(true);
                av3Var2 = av3Var6;
                function07 = function010;
                function05 = function013;
                function06 = function014;
                gp0Var = gp0Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3882xt c3882xt = new C3882xt(i5);
                c3882xt.f42697e = av3Var2;
                c3882xt.f42698i = str3;
                c3882xt.f42695N = str2;
                c3882xt.f42699v = emailAuthViewModel2;
                c3882xt.f42700w = function05;
                c3882xt.f42691A = function06;
                c3882xt.f42692B = function07;
                c3882xt.f42693L = i;
                c3882xt.f42694M = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3882xt;
                return;
            }
            return;
        }
        function04 = function0;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        if (gp0Var5.m11817V(i3 & 1, (i3 & 74899) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailVerificationScreen$lambda$10$0$0$0(EmailAuthViewModel emailAuthViewModel, String str) {
        emailAuthViewModel.resendVerificationEmail(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthEmailVerificationScreen$lambda$11(av3 av3Var, String str, String str2, EmailAuthViewModel emailAuthViewModel, Function0 function0, Function0 function02, Function0 function03, int i, int i2, yo0 yo0Var, int i3) {
        AuthEmailVerificationScreen(av3Var, str, str2, emailAuthViewModel, function0, function02, function03, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AuthEmailVerificationScreen$lambda$3(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String AuthEmailVerificationScreen$lambda$4(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 AuthEmailVerificationScreen$lambda$9$0(final EmailAuthViewModel emailAuthViewModel, be1 be1Var) {
        be1Var.getClass();
        return new ae1() { // from class: com.wispr.ui.auth.AuthEmailVerificationScreenKt$AuthEmailVerificationScreen$lambda$9$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                EmailAuthViewModel.this.stopVerificationPolling();
            }
        };
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthExistingProviderScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2418gu;
import p000.C3730tt;
import p000.C3958zu;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "provider", "Lkotlin/Function0;", "", "onBackToLogin", "AuthExistingProviderScreen", "(Lav3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthExistingProviderScreenKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthExistingProviderScreen(av3 av3Var, String str, String str2, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02;
        t05 m11860u;
        Function0<Unit> function03;
        String str3;
        str.getClass();
        str2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1230085035);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str2) ? y13.f42929j : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function02 = function0;
            i3 |= gp0Var.m11836h(function02) ? 2048 : 1024;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
                if (i5 != 0) {
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == xo0.f42596a) {
                        m11815Q = new C3730tt(10);
                        gp0Var.m11851o0(m11815Q);
                    }
                    function03 = (Function0) m11815Q;
                } else {
                    function03 = function02;
                }
                switch (str2.hashCode()) {
                    case -1240244679:
                        if (str2.equals(C3958zu.f44745b)) {
                            str3 = "Google";
                            break;
                        }
                        if (str2.length() <= 0) {
                            str3 = str2;
                            break;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            String valueOf = String.valueOf(str2.charAt(0));
                            valueOf.getClass();
                            String upperCase = valueOf.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(str2.substring(1));
                            str3 = sb.toString();
                            break;
                        }
                    case -94228242:
                        if (str2.equals(C3958zu.f44746c)) {
                            str3 = "Microsoft";
                            break;
                        }
                        if (str2.length() <= 0) {
                        }
                        break;
                    case 114191:
                        if (str2.equals(C3958zu.f44748e)) {
                            str3 = "SSO";
                            break;
                        }
                        if (str2.length() <= 0) {
                        }
                        break;
                    case 93029210:
                        if (str2.equals(C3958zu.f44747d)) {
                            str3 = "Apple";
                            break;
                        }
                        if (str2.length() <= 0) {
                        }
                        break;
                    default:
                        if (str2.length() <= 0) {
                        }
                        break;
                }
                FillElement fillElement = AbstractC0119b.f2069c;
                av3 then = av3Var3.then(fillElement);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
                vo0.f40536a.getClass();
                Function0 function04 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function04);
                } else {
                    gp0Var.m11857r0();
                }
                Function2 function2 = C0370d.f4412g;
                ha4.m12129z(gp0Var, m20769d, function2);
                Function2 function22 = C0370d.f4411f;
                ha4.m12129z(gp0Var, m11844l, function22);
                Integer valueOf2 = Integer.valueOf(hashCode);
                Function2 function23 = C0370d.f4415j;
                ha4.m12122s(gp0Var, valueOf2, function23);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var, function1);
                av3 av3Var4 = av3Var3;
                Function2 function24 = C0370d.f4409d;
                ha4.m12129z(gp0Var, m1010d, function24);
                String str4 = str3;
                int i6 = i3;
                av3 then2 = nx3.m17272q(xu3Var, wk0.f41513f, np3.f32564O).then(fillElement);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize.m22710getLargeD9Ej5fM(), 1);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 54);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18209S);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function04);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a, function2);
                ha4.m12129z(gp0Var, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
                ha4.m12129z(gp0Var, m1010d2, function24);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
                h76.m12055d("Existing account", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getExtraLargeTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443), gp0Var, 6, 0, 131064);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
                h76.m12055d(db0.m9161k("The email ", str, " is already associated with a ", str4, " account."), AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var, 48, 0, 130040);
                xp5.m20989u(dpSize, xu3Var, gp0Var);
                h76.m12055d(db0.m9160j("Please go back and sign in with ", str4, " instead."), AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var, 48, 0, 130040);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
                Function0<Unit> function05 = function03;
                ButtonComponentsKt.m22732AuthButtonNikODws(AbstractC0119b.m626e(xu3Var, 1.0f), true, "Back to login", 0L, 0L, 0L, 0L, null, function05, gp0Var, ((i6 << 15) & 234881024) | 438, 248);
                gp0Var = gp0Var;
                nf4.m16947b(gp0Var, ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true));
                gp0Var.m11854q(true);
                gp0Var.m11854q(true);
                function02 = function05;
                av3Var2 = av3Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2418gu c2418gu = new C2418gu(0);
                c2418gu.f19722e = av3Var2;
                c2418gu.f19723i = str;
                c2418gu.f19724v = str2;
                c2418gu.f19725w = function02;
                c2418gu.f19719A = i;
                c2418gu.f19720B = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2418gu;
                return;
            }
            return;
        }
        function02 = function0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthExistingProviderScreen$lambda$3(av3 av3Var, String str, String str2, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AuthExistingProviderScreen(av3Var, str, str2, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1", m19201f = "AuthForgotPasswordScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ EmailAuthViewModel f13915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1(EmailAuthViewModel emailAuthViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13915d = emailAuthViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1(this.f13915d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f13915d.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1", m19201f = "AuthForgotPasswordScreen.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13916d;

    /* renamed from: e */
    public final /* synthetic */ EmailAuthViewModel f13917e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f13918i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1(EmailAuthViewModel emailAuthViewModel, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13917e = emailAuthViewModel;
        this.f13918i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1(this.f13917e, this.f13918i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13916d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> resetPasswordSuccess = this.f13917e.getResetPasswordSuccess();
            C2455hu c2455hu = new C2455hu(0);
            c2455hu.f20886e = this.f13918i;
            VarHandle.storeStoreFence();
            this.f13916d = 1;
            if (resetPasswordSuccess.collect(c2455hu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthForgotPasswordScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.auth.viewmodel.EmailAuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3498o4;
import p000.C3606qt;
import p000.C3652rt;
import p000.C3730tt;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0010²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "", CustomerIoInteractor.TRAIT_EMAIL, "Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;", "emailAuthViewModel", "Lkotlin/Function0;", "", "onResetEmailSent", "onBackPressed", "AuthForgotPasswordScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/EmailAuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "isLoading", "errorMessage", "resetSent", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthForgotPasswordScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthForgotPasswordScreen(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        gp0 gp0Var;
        int i4;
        Function0<Unit> function04;
        xu3 xu3Var;
        gp0 gp0Var2;
        int i5;
        Function0<Unit> function05;
        int i6;
        EmailAuthViewModel emailAuthViewModel2;
        av3 av3Var3;
        Function2 function2;
        av3 av3Var4;
        Function0<Unit> function06;
        DpSize dpSize;
        boolean z;
        gp0 gp0Var3;
        EmailAuthViewModel emailAuthViewModel3;
        int i7;
        boolean z2;
        boolean z3;
        Object obj;
        EmailAuthViewModel emailAuthViewModel4;
        xu3 xu3Var2;
        boolean z4;
        Function0<Unit> function07;
        Object obj2;
        int i8;
        EmailAuthViewModel emailAuthViewModel5 = emailAuthViewModel;
        str.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(222817762);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var4.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var4.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var4.m11832f(emailAuthViewModel5) : gp0Var4.m11836h(emailAuthViewModel5)) {
                    i8 = 256;
                    i3 |= i8;
                }
            }
            i8 = 128;
            i3 |= i8;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
            function03 = function0;
        } else {
            function03 = function0;
            if ((i & 3072) == 0) {
                i3 |= gp0Var4.m11836h(function03) ? 2048 : 1024;
            }
        }
        if (gp0Var4.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            gp0Var4.m11823a0();
            int i11 = i & 1;
            xu3 xu3Var3 = xu3.f42743d;
            int i12 = 11;
            tf6 tf6Var = xo0.f42596a;
            if (i11 == 0 || gp0Var4.m11801C()) {
                av3 av3Var5 = i9 != 0 ? xu3Var3 : av3Var2;
                if ((i2 & 4) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var4);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    gp0Var2 = gp0Var4;
                    i3 &= -897;
                    xu3Var = xu3Var3;
                    emailAuthViewModel5 = (EmailAuthViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EmailAuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                    i5 = 0;
                } else {
                    xu3Var = xu3Var3;
                    gp0Var2 = gp0Var4;
                    i5 = 0;
                }
                if (i10 != 0) {
                    Object m11815Q = gp0Var2.m11815Q();
                    if (m11815Q == tf6Var) {
                        m11815Q = new C3730tt(i12);
                        gp0Var2.m11851o0(m11815Q);
                    }
                    function03 = (Function0) m11815Q;
                }
                if ((i2 & 16) != 0) {
                    Object m11815Q2 = gp0Var2.m11815Q();
                    if (m11815Q2 == tf6Var) {
                        m11815Q2 = new C3730tt(12);
                        gp0Var2.m11851o0(m11815Q2);
                    }
                    function05 = (Function0) m11815Q2;
                } else {
                    function05 = function02;
                }
                i6 = i3;
                emailAuthViewModel2 = emailAuthViewModel5;
                av3Var3 = av3Var5;
            } else {
                gp0Var4.m11820Y();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                function05 = function02;
                i6 = i3;
                xu3Var = xu3Var3;
                gp0Var2 = gp0Var4;
                emailAuthViewModel2 = emailAuthViewModel5;
                av3Var3 = av3Var2;
                i5 = 0;
            }
            gp0Var2.m11856r();
            WindowGuardsKt.ObscuredTouchFilter(gp0Var2, i5);
            uy3 m980b = AbstractC0302h.m980b(emailAuthViewModel2.isLoading(), gp0Var2);
            uy3 m980b2 = AbstractC0302h.m980b(emailAuthViewModel2.getErrorMessage(), gp0Var2);
            Object[] objArr = new Object[i5];
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C3730tt(13);
                gp0Var2.m11851o0(m11815Q3);
            }
            uy3 uy3Var = (uy3) qa4.m18191v(objArr, (Function0) m11815Q3, gp0Var2);
            Unit unit = Unit.f27308a;
            int i13 = (i6 & 896) ^ 384;
            int i14 = ((i13 <= 256 || !gp0Var2.m11836h(emailAuthViewModel2)) && (i6 & 384) != 256) ? i5 : 1;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (i14 != 0 || m11815Q4 == tf6Var) {
                m11815Q4 = new AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$3$1(emailAuthViewModel2, null);
                gp0Var2.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var2, unit, (Function2) m11815Q4);
            boolean m11832f = ((i13 > 256 && gp0Var2.m11836h(emailAuthViewModel2)) || (i6 & 384) == 256) | gp0Var2.m11832f(uy3Var);
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11832f || m11815Q5 == tf6Var) {
                m11815Q5 = new AuthForgotPasswordScreenKt$AuthForgotPasswordScreen$4$1(emailAuthViewModel2, uy3Var, null);
                gp0Var2.m11851o0(m11815Q5);
            }
            tj1.m19490d(gp0Var2, unit, (Function2) m11815Q5);
            FillElement fillElement = AbstractC0119b.f2069c;
            av3 then = av3Var3.then(fillElement);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, then);
            vo0.f40536a.getClass();
            Function0 function08 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function08);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function22 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m20769d, function22);
            Function2 function23 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function23);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function24 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf, function24);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function1);
            Function2 function25 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function25);
            Function0<Unit> function09 = function03;
            long j = wk0.f41513f;
            gf2 gf2Var = np3.f32564O;
            av3 av3Var6 = av3Var3;
            av3 then2 = nx3.m17272q(xu3Var, j, gf2Var).then(fillElement);
            DpSize dpSize2 = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize2.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize2.m22710getLargeD9Ej5fM(), 1);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 54);
            EmailAuthViewModel emailAuthViewModel6 = emailAuthViewModel2;
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18209S);
            gp0Var2.m11839i0();
            int i15 = i6;
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function08);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, function22);
            ha4.m12129z(gp0Var2, m11844l2, function23);
            db0.m9173w(hashCode2, gp0Var2, function24, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d2, function25);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize2.m22709getHugeD9Ej5fM()));
            av3 m639r = AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11);
            c86 extraLargeTextStyle = TypeKt.getExtraLargeTextStyle();
            b22 b22Var = b22.f7394N;
            xu3 xu3Var4 = xu3Var;
            gp0 gp0Var5 = gp0Var2;
            h76.m12055d("Reset password", m639r, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(extraLargeTextStyle, 0L, 0L, b22Var, null, 0L, 0L, null, 16744443), gp0Var5, 6, 0, 131064);
            nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var4, dpSize2.m22706getExtraLargeD9Ej5fM()));
            int i16 = 3;
            if (AuthForgotPasswordScreen$lambda$5(uy3Var)) {
                gp0Var5.m11831e0(-661468736);
                h76.m12055d("We sent a password reset link to:", AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var5, 54, 0, 130040);
                AbstractC2387g.m11501w(dpSize2, xu3Var4, gp0Var5);
                function2 = function22;
                av3Var4 = av3Var6;
                h76.m12055d(str, AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16777211), gp0Var5, ((i15 >> 3) & 14) | 48, 0, 130040);
                xp5.m20989u(dpSize2, xu3Var4, gp0Var5);
                h76.m12055d("Please check your email and follow the link to reset your password. Then come back and sign in.", AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var5, 54, 0, 130040);
                nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var4, dpSize2.m22706getExtraLargeD9Ej5fM()));
                av3 m626e = AbstractC0119b.m626e(xu3Var4, 1.0f);
                boolean z5 = (i15 & 7168) == 2048;
                Object m11815Q6 = gp0Var5.m11815Q();
                if (z5 || m11815Q6 == tf6Var) {
                    C3498o4 c3498o4 = new C3498o4(i16);
                    function07 = function09;
                    c3498o4.f32947e = function07;
                    VarHandle.storeStoreFence();
                    gp0Var5.m11851o0(c3498o4);
                    obj2 = c3498o4;
                } else {
                    function07 = function09;
                    obj2 = m11815Q6;
                }
                function06 = function07;
                ButtonComponentsKt.m22732AuthButtonNikODws(m626e, true, "Back to sign in", 0L, 0L, 0L, 0L, null, (Function0) obj2, gp0Var5, 438, 248);
                gp0Var = gp0Var5;
                gp0Var.m11854q(false);
                z4 = false;
                emailAuthViewModel4 = emailAuthViewModel6;
                xu3Var2 = xu3Var4;
            } else {
                function2 = function22;
                av3Var4 = av3Var6;
                function06 = function09;
                gp0Var5.m11831e0(-660027732);
                h76.m12055d("We'll send a password reset link to:", AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var5, 54, 0, 130040);
                AbstractC2387g.m11501w(dpSize2, xu3Var4, gp0Var5);
                h76.m12055d(str, AbstractC0119b.m639r(xu3Var4, 0.0f, 0.0f, 320.0f, 11), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, b22Var, null, 0L, 0L, null, 16777211), gp0Var5, ((i15 >> 3) & 14) | 48, 0, 130040);
                gp0 gp0Var6 = gp0Var5;
                xu3 xu3Var5 = xu3Var4;
                xp5.m20989u(dpSize2, xu3Var5, gp0Var6);
                if (AuthForgotPasswordScreen$lambda$3(m980b2) != null) {
                    gp0Var6.m11831e0(-659272324);
                    String AuthForgotPasswordScreen$lambda$3 = AuthForgotPasswordScreen$lambda$3(m980b2);
                    AuthForgotPasswordScreen$lambda$3.getClass();
                    dpSize = dpSize2;
                    h76.m12055d(AuthForgotPasswordScreen$lambda$3, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var6, 0, 0, 130042);
                    gp0 gp0Var7 = gp0Var6;
                    xu3Var5 = xu3Var5;
                    nf4.m16947b(gp0Var7, AbstractC0119b.m628g(xu3Var5, dpSize.m22712getMediumD9Ej5fM()));
                    z = false;
                    gp0Var7.m11854q(false);
                    gp0Var3 = gp0Var7;
                } else {
                    dpSize = dpSize2;
                    z = false;
                    gp0Var6.m11831e0(-658957116);
                    gp0Var6.m11854q(false);
                    gp0Var3 = gp0Var6;
                }
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var5, dpSize.m22706getExtraLargeD9Ej5fM()));
                boolean z6 = z;
                av3 m626e2 = AbstractC0119b.m626e(xu3Var5, 1.0f);
                boolean z7 = !AuthForgotPasswordScreen$lambda$2(m980b);
                if (i13 > 256) {
                    emailAuthViewModel3 = emailAuthViewModel6;
                    if (gp0Var3.m11836h(emailAuthViewModel3)) {
                        i7 = i15;
                        z2 = true;
                        z3 = z2 | ((i7 & 112) == 32 ? true : z6);
                        Object m11815Q7 = gp0Var3.m11815Q();
                        if (!z3 || m11815Q7 == tf6Var) {
                            C3606qt c3606qt = new C3606qt(2);
                            c3606qt.f35788e = emailAuthViewModel3;
                            c3606qt.f35789i = str;
                            VarHandle.storeStoreFence();
                            gp0Var3.m11851o0(c3606qt);
                            obj = c3606qt;
                        } else {
                            obj = m11815Q7;
                        }
                        gp0 gp0Var8 = gp0Var3;
                        emailAuthViewModel4 = emailAuthViewModel3;
                        xu3Var2 = xu3Var5;
                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z7, "Send reset link", 0L, 0L, 0L, 0L, null, (Function0) obj, gp0Var8, 390, 248);
                        gp0Var = gp0Var8;
                        z4 = false;
                        gp0Var.m11854q(false);
                    }
                } else {
                    emailAuthViewModel3 = emailAuthViewModel6;
                }
                i7 = i15;
                if ((i7 & 384) != 256) {
                    z2 = z6;
                    z3 = z2 | ((i7 & 112) == 32 ? true : z6);
                    Object m11815Q72 = gp0Var3.m11815Q();
                    if (z3) {
                    }
                    C3606qt c3606qt2 = new C3606qt(2);
                    c3606qt2.f35788e = emailAuthViewModel3;
                    c3606qt2.f35789i = str;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(c3606qt2);
                    obj = c3606qt2;
                    gp0 gp0Var82 = gp0Var3;
                    emailAuthViewModel4 = emailAuthViewModel3;
                    xu3Var2 = xu3Var5;
                    ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z7, "Send reset link", 0L, 0L, 0L, 0L, null, (Function0) obj, gp0Var82, 390, 248);
                    gp0Var = gp0Var82;
                    z4 = false;
                    gp0Var.m11854q(false);
                }
                z2 = true;
                z3 = z2 | ((i7 & 112) == 32 ? true : z6);
                Object m11815Q722 = gp0Var3.m11815Q();
                if (z3) {
                }
                C3606qt c3606qt22 = new C3606qt(2);
                c3606qt22.f35788e = emailAuthViewModel3;
                c3606qt22.f35789i = str;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c3606qt22);
                obj = c3606qt22;
                gp0 gp0Var822 = gp0Var3;
                emailAuthViewModel4 = emailAuthViewModel3;
                xu3Var2 = xu3Var5;
                ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z7, "Send reset link", 0L, 0L, 0L, 0L, null, (Function0) obj, gp0Var822, 390, 248);
                gp0Var = gp0Var822;
                z4 = false;
                gp0Var.m11854q(false);
            }
            i4 = 1;
            nf4.m16947b(gp0Var, ColumnScopeInstance.f2043a.m621c(xu3Var2, 1.0f, true));
            gp0Var.m11854q(true);
            if (AuthForgotPasswordScreen$lambda$2(m980b)) {
                gp0Var.m11831e0(-2098065572);
                av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                qn3 m20769d2 = x40.m20769d(g26.f18678L, z4);
                int hashCode3 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l3 = gp0Var.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m17272q);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function08);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m20769d2, function2);
                ha4.m12129z(gp0Var, m11844l3, function23);
                db0.m9173w(hashCode3, gp0Var, function24, gp0Var, function1);
                ha4.m12129z(gp0Var, m1010d3, function25);
                LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var, 0, 7);
                gp0Var.m11854q(true);
                gp0Var.m11854q(z4);
            } else {
                gp0Var.m11831e0(-2097790726);
                gp0Var.m11854q(z4);
            }
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
            function04 = function05;
            emailAuthViewModel5 = emailAuthViewModel4;
            function03 = function06;
        } else {
            gp0Var = gp0Var4;
            i4 = 1;
            gp0Var.m11820Y();
            function04 = function02;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3652rt c3652rt = new C3652rt(i4);
            c3652rt.f36799e = av3Var2;
            c3652rt.f36800i = str;
            c3652rt.f36801v = emailAuthViewModel5;
            c3652rt.f36802w = function03;
            c3652rt.f36795A = function04;
            c3652rt.f36796B = i;
            c3652rt.f36797L = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3652rt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthForgotPasswordScreen$lambda$10(av3 av3Var, String str, EmailAuthViewModel emailAuthViewModel, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthForgotPasswordScreen(av3Var, str, emailAuthViewModel, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AuthForgotPasswordScreen$lambda$2(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String AuthForgotPasswordScreen$lambda$3(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthForgotPasswordScreen$lambda$4$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    private static final boolean AuthForgotPasswordScreen$lambda$5(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthForgotPasswordScreen$lambda$6(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthForgotPasswordScreen$lambda$9$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthForgotPasswordScreen$lambda$9$0$1$0(EmailAuthViewModel emailAuthViewModel, String str) {
        emailAuthViewModel.requestPasswordReset(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthScreenKt$AuthScreen$onApple$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthScreenKt$AuthScreen$onApple$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((AuthViewModel) this.receiver).signInWithApple();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthScreenKt$AuthScreen$onGoogle$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthScreenKt$AuthScreen$onGoogle$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((AuthViewModel) this.receiver).signInWithGoogle();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthScreenKt$AuthScreen$onMicrosoft$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthScreenKt$AuthScreen$onMicrosoft$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((AuthViewModel) this.receiver).signInWithMicrosoft();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AbstractC1721e;
import com.wispr.design.components.AuthStatusAction;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.AuthSessionState;
import com.wispr.p010ui.auth.composable.AuthComposableKt;
import com.wispr.p010ui.auth.composable.AuthSignInErrorComposableKt;
import com.wispr.p010ui.auth.composable.AuthWaitingComposableKt;
import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3448mu;
import p000.C3486nu;
import p000.C3533ou;
import p000.C3730tt;
import p000.av3;
import p000.dp6;
import p000.ec4;
import p000.f35;
import p000.gp0;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qc4;
import p000.ra0;
import p000.t05;
import p000.u26;
import p000.uh3;
import p000.uy3;
import p000.vw0;
import p000.vz2;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", DeviceDimensionProvider.KEY_APP_VERSION, "Lcom/wispr/ui/auth/viewmodel/AuthViewModel;", "authViewModel", "Lkotlin/Function0;", "", "onSignInWithSsoClicked", "onSignInWithEmailClicked", "AuthScreen", "(Lav3;Ljava/lang/String;Lcom/wispr/ui/auth/viewmodel/AuthViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lcom/wispr/ui/auth/AuthSessionState;", "sessionState", "openSso", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthScreen(av3 av3Var, String str, AuthViewModel authViewModel, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        Function0<Unit> function04;
        Function0<Unit> function05;
        AuthViewModel authViewModel2;
        av3 av3Var3;
        t05 m11860u;
        Function0<Unit> function06;
        AuthViewModel authViewModel3;
        AuthViewModel authViewModel4;
        AuthViewModel authViewModel5;
        AbstractC1721e.c error;
        av3 av3Var4;
        boolean z;
        boolean m11832f;
        Object m11815Q;
        AuthSessionState.FailedInBrowser failedInBrowser;
        boolean m11832f2;
        Object m11815Q2;
        t05 m11860u2;
        av3 av3Var5;
        int i4;
        AuthViewModel authViewModel6 = authViewModel;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1416048578);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        int i6 = 16;
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var.m11832f(authViewModel6) : gp0Var.m11836h(authViewModel6)) {
                    i4 = y13.f42929j;
                    i3 |= i4;
                }
            }
            i4 = 128;
            i3 |= i4;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
            function03 = function0;
        } else {
            function03 = function0;
            if ((i & 3072) == 0) {
                i3 |= gp0Var.m11836h(function03) ? 2048 : 1024;
            }
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function04 = function02;
            i3 |= gp0Var.m11836h(function04) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                gp0Var.m11820Y();
                function05 = function02;
                authViewModel2 = authViewModel6;
                av3Var3 = av3Var2;
            } else {
                gp0Var.m11823a0();
                int i9 = i & 1;
                Object obj = xo0.f42596a;
                if (i9 == 0 || gp0Var.m11801C()) {
                    av3 av3Var6 = i5 != 0 ? xu3.f42743d : av3Var2;
                    if ((i2 & 4) != 0) {
                        mp6 m19815a = uh3.m19815a(gp0Var);
                        if (m19815a == null) {
                            ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        }
                        dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(AuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        gp0Var = gp0Var;
                        i3 &= -897;
                        authViewModel6 = (AuthViewModel) m18243A;
                    }
                    if (i7 != 0) {
                        Object m11815Q3 = gp0Var.m11815Q();
                        if (m11815Q3 == obj) {
                            m11815Q3 = new C3730tt(15);
                            gp0Var.m11851o0(m11815Q3);
                        }
                        function03 = (Function0) m11815Q3;
                    }
                    if (i8 != 0) {
                        Object m11815Q4 = gp0Var.m11815Q();
                        if (m11815Q4 == obj) {
                            m11815Q4 = new C3730tt(i6);
                            gp0Var.m11851o0(m11815Q4);
                        }
                        authViewModel3 = authViewModel6;
                        function06 = (Function0) m11815Q4;
                    } else {
                        function06 = function02;
                        authViewModel3 = authViewModel6;
                    }
                    av3Var3 = av3Var6;
                } else {
                    gp0Var.m11820Y();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    authViewModel3 = authViewModel6;
                    av3Var3 = av3Var2;
                    function06 = function04;
                }
                gp0Var.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var, 0);
                uy3 m1665b = AbstractC0498a.m1665b(authViewModel3.getSessionState(), gp0Var, 0);
                AuthSessionEffectsKt.AuthSessionEffects(authViewModel3, gp0Var, AuthViewModel.$stable | ((i3 >> 6) & 14));
                AuthSessionState AuthScreen$lambda$2 = AuthScreen$lambda$2(m1665b);
                AuthSessionState.InBrowser inBrowser = AuthScreen$lambda$2 instanceof AuthSessionState.InBrowser ? (AuthSessionState.InBrowser) AuthScreen$lambda$2 : null;
                if (inBrowser != null) {
                    gp0Var.m11831e0(334896184);
                    String m20884w = xe4.m20884w(gp0Var, C1966R.string.auth_action_cancel);
                    String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.auth_action_try_again);
                    int i10 = (i3 & 896) ^ 384;
                    boolean m11832f3 = ((i10 > 256 && gp0Var.m11832f(authViewModel3)) || (i3 & 384) == 256) | gp0Var.m11832f(m20884w);
                    Object m11815Q5 = gp0Var.m11815Q();
                    if (m11832f3 || m11815Q5 == obj) {
                        av3Var5 = av3Var3;
                        C3448mu c3448mu = new C3448mu(0);
                        c3448mu.f31615e = authViewModel3;
                        VarHandle.storeStoreFence();
                        m11815Q5 = new AuthStatusAction(m20884w, c3448mu);
                        gp0Var.m11851o0(m11815Q5);
                    } else {
                        av3Var5 = av3Var3;
                    }
                    AuthStatusAction authStatusAction = (AuthStatusAction) m11815Q5;
                    boolean m11832f4 = ((i10 > 256 && gp0Var.m11832f(authViewModel3)) || (i3 & 384) == 256) | gp0Var.m11832f(m20884w2);
                    Object m11815Q6 = gp0Var.m11815Q();
                    if (m11832f4 || m11815Q6 == obj) {
                        C3448mu c3448mu2 = new C3448mu(1);
                        c3448mu2.f31615e = authViewModel3;
                        VarHandle.storeStoreFence();
                        m11815Q6 = new AuthStatusAction(m20884w2, c3448mu2);
                        gp0Var.m11851o0(m11815Q6);
                    }
                    AuthStatusAction authStatusAction2 = inBrowser.getResumedFromProcessDeath() && AuthSessionStateKt.isRetryableWithoutInput(inBrowser.getProvider()) ? (AuthStatusAction) m11815Q6 : null;
                    av3 av3Var7 = av3Var5;
                    AuthWaitingComposableKt.AuthWaitingComposable(inBrowser, av3Var7, authStatusAction2, authStatusAction, gp0Var, (i3 << 3) & 112, 0);
                    int i11 = 0;
                    gp0Var.m11854q(false);
                    t05 m11860u3 = gp0Var.m11860u();
                    if (m11860u3 != null) {
                        C3486nu c3486nu = new C3486nu(i11);
                        c3486nu.f32700e = av3Var7;
                        c3486nu.f32701i = str;
                        c3486nu.f32702v = authViewModel3;
                        c3486nu.f32703w = function03;
                        c3486nu.f32696A = function06;
                        c3486nu.f32697B = i;
                        c3486nu.f32698L = i2;
                        VarHandle.storeStoreFence();
                        m11860u3.f38135d = c3486nu;
                        return;
                    }
                    return;
                }
                gp0Var.m11831e0(335949440);
                gp0Var.m11854q(false);
                AuthSessionState AuthScreen$lambda$22 = AuthScreen$lambda$2(m1665b);
                AuthSessionState.FailedInBrowser failedInBrowser2 = AuthScreen$lambda$22 instanceof AuthSessionState.FailedInBrowser ? (AuthSessionState.FailedInBrowser) AuthScreen$lambda$22 : null;
                if (failedInBrowser2 != null) {
                    gp0Var.m11831e0(336087979);
                    String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.auth_action_try_again);
                    String m20884w4 = xe4.m20884w(gp0Var, C1966R.string.auth_action_use_another_method);
                    uy3 m989k = AbstractC0302h.m989k(function03, gp0Var);
                    int i12 = (i3 & 896) ^ 384;
                    if (i12 <= 256 || !gp0Var.m11832f(authViewModel3)) {
                        av3Var4 = av3Var3;
                        if ((i3 & 384) != 256) {
                            z = false;
                            m11832f = z | gp0Var.m11832f(m20884w3);
                            m11815Q = gp0Var.m11815Q();
                            if (!m11832f || m11815Q == obj) {
                                failedInBrowser = failedInBrowser2;
                                C3533ou c3533ou = new C3533ou(0);
                                c3533ou.f33948e = authViewModel3;
                                c3533ou.f33949i = m989k;
                                VarHandle.storeStoreFence();
                                m11815Q = new AuthStatusAction(m20884w3, c3533ou);
                                gp0Var.m11851o0(m11815Q);
                            } else {
                                failedInBrowser = failedInBrowser2;
                            }
                            AuthStatusAction authStatusAction3 = (AuthStatusAction) m11815Q;
                            m11832f2 = ((i12 <= 256 && gp0Var.m11832f(authViewModel3)) || (i3 & 384) == 256) | gp0Var.m11832f(m20884w4);
                            m11815Q2 = gp0Var.m11815Q();
                            if (!m11832f2 || m11815Q2 == obj) {
                                C3448mu c3448mu3 = new C3448mu(2);
                                c3448mu3.f31615e = authViewModel3;
                                VarHandle.storeStoreFence();
                                m11815Q2 = new AuthStatusAction(m20884w4, c3448mu3);
                                gp0Var.m11851o0(m11815Q2);
                            }
                            AuthStatusAction authStatusAction4 = (AuthStatusAction) m11815Q2;
                            int i13 = 1;
                            u26.m19698a(false, 0, authStatusAction4.getOnClick(), gp0Var, 1);
                            av3 av3Var8 = av3Var4;
                            AuthSignInErrorComposableKt.AuthSignInErrorComposable(failedInBrowser, authStatusAction3, authStatusAction4, av3Var8, gp0Var, (i3 << 9) & 7168, 0);
                            gp0Var.m11854q(false);
                            m11860u2 = gp0Var.m11860u();
                            if (m11860u2 == null) {
                                C3486nu c3486nu2 = new C3486nu(i13);
                                c3486nu2.f32700e = av3Var8;
                                c3486nu2.f32701i = str;
                                c3486nu2.f32702v = authViewModel3;
                                c3486nu2.f32703w = function03;
                                c3486nu2.f32696A = function06;
                                c3486nu2.f32697B = i;
                                c3486nu2.f32698L = i2;
                                VarHandle.storeStoreFence();
                                m11860u2.f38135d = c3486nu2;
                                return;
                            }
                            return;
                        }
                    } else {
                        av3Var4 = av3Var3;
                    }
                    z = true;
                    m11832f = z | gp0Var.m11832f(m20884w3);
                    m11815Q = gp0Var.m11815Q();
                    if (m11832f) {
                    }
                    failedInBrowser = failedInBrowser2;
                    C3533ou c3533ou2 = new C3533ou(0);
                    c3533ou2.f33948e = authViewModel3;
                    c3533ou2.f33949i = m989k;
                    VarHandle.storeStoreFence();
                    m11815Q = new AuthStatusAction(m20884w3, c3533ou2);
                    gp0Var.m11851o0(m11815Q);
                    AuthStatusAction authStatusAction32 = (AuthStatusAction) m11815Q;
                    m11832f2 = ((i12 <= 256 && gp0Var.m11832f(authViewModel3)) || (i3 & 384) == 256) | gp0Var.m11832f(m20884w4);
                    m11815Q2 = gp0Var.m11815Q();
                    if (!m11832f2) {
                    }
                    C3448mu c3448mu32 = new C3448mu(2);
                    c3448mu32.f31615e = authViewModel3;
                    VarHandle.storeStoreFence();
                    m11815Q2 = new AuthStatusAction(m20884w4, c3448mu32);
                    gp0Var.m11851o0(m11815Q2);
                    AuthStatusAction authStatusAction42 = (AuthStatusAction) m11815Q2;
                    int i132 = 1;
                    u26.m19698a(false, 0, authStatusAction42.getOnClick(), gp0Var, 1);
                    av3 av3Var82 = av3Var4;
                    AuthSignInErrorComposableKt.AuthSignInErrorComposable(failedInBrowser, authStatusAction32, authStatusAction42, av3Var82, gp0Var, (i3 << 9) & 7168, 0);
                    gp0Var.m11854q(false);
                    m11860u2 = gp0Var.m11860u();
                    if (m11860u2 == null) {
                    }
                } else {
                    gp0Var.m11831e0(336969216);
                    gp0Var.m11854q(false);
                    int i14 = (i3 & 896) ^ 384;
                    boolean z2 = (i14 > 256 && gp0Var.m11832f(authViewModel3)) || (i3 & 384) == 256;
                    Object m11815Q7 = gp0Var.m11815Q();
                    if (z2 || m11815Q7 == obj) {
                        AuthViewModel authViewModel7 = authViewModel3;
                        m11815Q7 = new AuthScreenKt$AuthScreen$onGoogle$1$1(0, authViewModel7, AuthViewModel.class, "signInWithGoogle", "signInWithGoogle()V", 0);
                        authViewModel4 = authViewModel7;
                        gp0Var.m11851o0(m11815Q7);
                    } else {
                        authViewModel4 = authViewModel3;
                    }
                    vz2 vz2Var = (vz2) m11815Q7;
                    boolean z3 = (i14 > 256 && gp0Var.m11832f(authViewModel4)) || (i3 & 384) == 256;
                    Object m11815Q8 = gp0Var.m11815Q();
                    if (z3 || m11815Q8 == obj) {
                        m11815Q8 = new AuthScreenKt$AuthScreen$onMicrosoft$1$1(0, authViewModel4, AuthViewModel.class, "signInWithMicrosoft", "signInWithMicrosoft()V", 0);
                        gp0Var.m11851o0(m11815Q8);
                    }
                    vz2 vz2Var2 = (vz2) m11815Q8;
                    boolean z4 = (i14 > 256 && gp0Var.m11832f(authViewModel4)) || (i3 & 384) == 256;
                    Object m11815Q9 = gp0Var.m11815Q();
                    if (z4 || m11815Q9 == obj) {
                        authViewModel5 = authViewModel4;
                        m11815Q9 = new AuthScreenKt$AuthScreen$onApple$1$1(0, authViewModel5, AuthViewModel.class, "signInWithApple", "signInWithApple()V", 0);
                        gp0Var.m11851o0(m11815Q9);
                    } else {
                        authViewModel5 = authViewModel4;
                    }
                    vz2 vz2Var3 = (vz2) m11815Q9;
                    boolean isBlockingUi = AuthSessionStateKt.isBlockingUi(AuthScreen$lambda$2(m1665b));
                    AuthSessionState AuthScreen$lambda$23 = AuthScreen$lambda$2(m1665b);
                    AuthSessionState.Failed failed = AuthScreen$lambda$23 instanceof AuthSessionState.Failed ? (AuthSessionState.Failed) AuthScreen$lambda$23 : null;
                    int i15 = i3 & 126;
                    int i16 = i3 << 12;
                    int i17 = (i16 & 234881024) | i15 | (29360128 & i16);
                    Function0<Unit> function07 = function03;
                    gp0 gp0Var2 = gp0Var;
                    function05 = function06;
                    AuthComposableKt.AuthComposable(av3Var3, str, isBlockingUi, (failed == null || (error = failed.getError()) == null) ? null : error.m5236h(), (Function0) vz2Var, (Function0) vz2Var2, (Function0) vz2Var3, function07, function05, gp0Var2, i17, 0);
                    gp0Var = gp0Var2;
                    function03 = function07;
                    authViewModel2 = authViewModel5;
                }
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3486nu c3486nu3 = new C3486nu(2);
                c3486nu3.f32700e = av3Var3;
                c3486nu3.f32701i = str;
                c3486nu3.f32702v = authViewModel2;
                c3486nu3.f32703w = function03;
                c3486nu3.f32696A = function05;
                c3486nu3.f32697B = i;
                c3486nu3.f32698L = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3486nu3;
                return;
            }
            return;
        }
        function04 = function02;
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$10(av3 av3Var, String str, AuthViewModel authViewModel, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthScreen(av3Var, str, authViewModel, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$14(av3 av3Var, String str, AuthViewModel authViewModel, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthScreen(av3Var, str, authViewModel, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final AuthSessionState AuthScreen$lambda$2(zt5 zt5Var) {
        return (AuthSessionState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$3$0(AuthViewModel authViewModel) {
        authViewModel.cancelSession();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$4$0(AuthViewModel authViewModel) {
        authViewModel.retryLastProvider();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$6(av3 av3Var, String str, AuthViewModel authViewModel, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AuthScreen(av3Var, str, authViewModel, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final Function0<Unit> AuthScreen$lambda$7(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$8$0(AuthViewModel authViewModel, zt5 zt5Var) {
        if (authViewModel.retryAfterBrowserFailure(null)) {
            AuthScreen$lambda$7(zt5Var).invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$9$0(AuthViewModel authViewModel) {
        authViewModel.clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSessionEffectsKt$AuthSessionEffects$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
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
@sz0(m19200c = "com.wispr.ui.auth.AuthSessionEffectsKt$AuthSessionEffects$1$1", m19201f = "AuthSessionEffects.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthSessionEffectsKt$AuthSessionEffects$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ AuthViewModel f13919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSessionEffectsKt$AuthSessionEffects$1$1(AuthViewModel authViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13919d = authViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthSessionEffectsKt$AuthSessionEffects$1$1(this.f13919d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthSessionEffectsKt$AuthSessionEffects$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f13919d.restorePendingSession();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSessionEffectsKt$AuthSessionEffects$2$1.java =====
package com.wispr.p010ui.auth;

import android.app.Activity;
import android.content.Context;
import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.util.FlowLoggerKt;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthSessionEffectsKt$AuthSessionEffects$2$1", m19201f = "AuthSessionEffects.kt", m19202l = {49}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthSessionEffectsKt$AuthSessionEffects$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13920d;

    /* renamed from: e */
    public final /* synthetic */ AuthViewModel f13921e;

    /* renamed from: i */
    public final /* synthetic */ Context f13922i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f13923v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSessionEffectsKt$AuthSessionEffects$2$1(AuthViewModel authViewModel, Context context, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13921e = authViewModel;
        this.f13922i = context;
        this.f13923v = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthSessionEffectsKt$AuthSessionEffects$2$1(this.f13921e, this.f13922i, this.f13923v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthSessionEffectsKt$AuthSessionEffects$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthViewModel.PendingLaunch AuthSessionEffects$lambda$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13920d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthSessionEffects$lambda$0 = AuthSessionEffectsKt.AuthSessionEffects$lambda$0(this.f13923v);
            if (AuthSessionEffects$lambda$0 == null) {
                return Unit.f27308a;
            }
            long id = AuthSessionEffects$lambda$0.getId();
            AuthViewModel authViewModel = this.f13921e;
            if (!authViewModel.claimLaunch(id)) {
                return Unit.f27308a;
            }
            Activity findActivity = ContextExtensionKt.findActivity(this.f13922i);
            if (findActivity == null) {
                FlowLoggerKt.logw$default("AuthSessionEffects", "#auth: no host activity for the browser launch", (Throwable) null, 4, (Object) null);
                return Unit.f27308a;
            }
            this.f13920d = 1;
            if (authViewModel.launchInBrowser(findActivity, AuthSessionEffects$lambda$0, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/auth/AuthSessionEffectsKt.java =====
package com.wispr.p010ui.auth;

import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.p010ui.auth.AuthSessionState;
import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C3570pu;
import p000.C3707t6;
import p000.C3889y;
import p000.ae1;
import p000.be1;
import p000.ec3;
import p000.ec4;
import p000.gp0;
import p000.oh3;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uy3;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/ui/auth/viewmodel/AuthViewModel;", "authViewModel", "", AuthSessionEffectsKt.TAG, "(Lcom/wispr/ui/auth/viewmodel/AuthViewModel;Lyo0;I)V", "", "TAG", "Ljava/lang/String;", "Lcom/wispr/ui/auth/viewmodel/AuthViewModel$PendingLaunch;", "pendingLaunch", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthSessionEffectsKt {
    private static final String TAG = "AuthSessionEffects";

    public static final void AuthSessionEffects(AuthViewModel authViewModel, yo0 yo0Var, int i) {
        int i2;
        authViewModel.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(679414992);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(authViewModel) : gp0Var.m11836h(authViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            ec3 ec3Var = (ec3) gp0Var.m11840j(oh3.f33445a);
            uy3 m1665b = AbstractC0498a.m1665b(authViewModel.getPendingLaunch(), gp0Var, 0);
            Unit unit = Unit.f27308a;
            int i4 = i2 & 14;
            boolean z2 = i4 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(authViewModel));
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z2 || m11815Q == tf6Var) {
                m11815Q = new AuthSessionEffectsKt$AuthSessionEffects$1$1(authViewModel, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
            AuthViewModel.PendingLaunch AuthSessionEffects$lambda$0 = AuthSessionEffects$lambda$0(m1665b);
            Long valueOf = AuthSessionEffects$lambda$0 != null ? Long.valueOf(AuthSessionEffects$lambda$0.getId()) : null;
            boolean m11832f = gp0Var.m11832f(m1665b) | (i4 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(authViewModel))) | gp0Var.m11836h(context);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11832f || m11815Q2 == tf6Var) {
                m11815Q2 = new AuthSessionEffectsKt$AuthSessionEffects$2$1(authViewModel, context, m1665b, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q2);
            if (i4 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(authViewModel))) {
                z = true;
            }
            boolean m11836h = gp0Var.m11836h(ec3Var) | z;
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj = m11815Q3;
            if (m11836h || m11815Q3 == tf6Var) {
                C3889y c3889y = new C3889y(6);
                c3889y.f42851e = ec3Var;
                c3889y.f42852i = authViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3889y);
                obj = c3889y;
            }
            tj1.m19487a(ec3Var, authViewModel, (Function1) obj, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(i3);
            c3707t6.f38298i = authViewModel;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthViewModel.PendingLaunch AuthSessionEffects$lambda$0(zt5 zt5Var) {
        return (AuthViewModel.PendingLaunch) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 AuthSessionEffects$lambda$3$0(final ec3 ec3Var, AuthViewModel authViewModel, be1 be1Var) {
        be1Var.getClass();
        final C3570pu c3570pu = new C3570pu(0);
        c3570pu.f34932e = authViewModel;
        VarHandle.storeStoreFence();
        ec3Var.getLifecycle().addObserver(c3570pu);
        return new ae1() { // from class: com.wispr.ui.auth.AuthSessionEffectsKt$AuthSessionEffects$lambda$3$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                ec3.this.getLifecycle().removeObserver(c3570pu);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuthSessionEffects$lambda$3$0$0(AuthViewModel authViewModel, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_RESUME) {
            AuthSessionState authSessionState = (AuthSessionState) authViewModel.getSessionState().getValue();
            if (!(authSessionState instanceof AuthSessionState.InBrowser) || ((AuthSessionState.InBrowser) authSessionState).getResumedFromProcessDeath()) {
                return;
            }
            authViewModel.onReturnedFromBrowser();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSessionEffects$lambda$4(AuthViewModel authViewModel, int i, yo0 yo0Var, int i2) {
        AuthSessionEffects(authViewModel, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSessionState.java =====
package com.wispr.p010ui.auth;

import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AbstractC1721e;
import com.wispr.auth.AuthLinkFailureReason;
import com.wispr.flowapp.navigation.AppNavViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\rÊ\u0001\u0002\b\u000f¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState;", "", "Idle", "Requesting", "InBrowser", "Completing", "Failed", "FailedInBrowser", "Lcom/wispr/ui/auth/AuthSessionState$Completing;", "Lcom/wispr/ui/auth/AuthSessionState$Failed;", "Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;", "Lcom/wispr/ui/auth/AuthSessionState$Idle;", "Lcom/wispr/ui/auth/AuthSessionState$InBrowser;", "Lcom/wispr/ui/auth/AuthSessionState$Requesting;", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface AuthSessionState {

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$Failed;", "Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/e$c;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "<init>", "(Lcom/wispr/auth/e$c;)V", "component1", "()Lcom/wispr/auth/e$c;", "copy", "(Lcom/wispr/auth/e$c;)Lcom/wispr/ui/auth/AuthSessionState$Failed;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/e$c;", "getError", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements AuthSessionState {
        public static final int $stable = 0;
        private final AbstractC1721e.c error;

        public Failed(AbstractC1721e.c cVar) {
            cVar.getClass();
            this.error = cVar;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, AbstractC1721e.c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = failed.error;
            }
            return failed.copy(cVar);
        }

        /* renamed from: component1, reason: from getter */
        public final AbstractC1721e.c getError() {
            return this.error;
        }

        public final Failed copy(AbstractC1721e.c error) {
            error.getClass();
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.m14858c(this.error, ((Failed) other).error);
        }

        public final AbstractC1721e.c getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;", "Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/c;", "provider", "Lcom/wispr/auth/AuthLinkFailureReason;", "reason", "<init>", "(Lcom/wispr/auth/c;Lcom/wispr/auth/AuthLinkFailureReason;)V", "component1", "()Lcom/wispr/auth/c;", "component2", "()Lcom/wispr/auth/AuthLinkFailureReason;", "copy", "(Lcom/wispr/auth/c;Lcom/wispr/auth/AuthLinkFailureReason;)Lcom/wispr/ui/auth/AuthSessionState$FailedInBrowser;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/c;", "getProvider", "Lcom/wispr/auth/AuthLinkFailureReason;", "getReason", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FailedInBrowser implements AuthSessionState {
        public static final int $stable = 0;
        private final AbstractC1719c provider;
        private final AuthLinkFailureReason reason;

        public FailedInBrowser(AbstractC1719c abstractC1719c, AuthLinkFailureReason authLinkFailureReason) {
            abstractC1719c.getClass();
            authLinkFailureReason.getClass();
            this.provider = abstractC1719c;
            this.reason = authLinkFailureReason;
        }

        public static /* synthetic */ FailedInBrowser copy$default(FailedInBrowser failedInBrowser, AbstractC1719c abstractC1719c, AuthLinkFailureReason authLinkFailureReason, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC1719c = failedInBrowser.provider;
            }
            if ((i & 2) != 0) {
                authLinkFailureReason = failedInBrowser.reason;
            }
            return failedInBrowser.copy(abstractC1719c, authLinkFailureReason);
        }

        /* renamed from: component1, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: component2, reason: from getter */
        public final AuthLinkFailureReason getReason() {
            return this.reason;
        }

        public final FailedInBrowser copy(AbstractC1719c provider, AuthLinkFailureReason reason) {
            provider.getClass();
            reason.getClass();
            return new FailedInBrowser(provider, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedInBrowser)) {
                return false;
            }
            FailedInBrowser failedInBrowser = (FailedInBrowser) other;
            return Intrinsics.m14858c(this.provider, failedInBrowser.provider) && this.reason == failedInBrowser.reason;
        }

        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public final AuthLinkFailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode() + (this.provider.hashCode() * 31);
        }

        public String toString() {
            return "FailedInBrowser(provider=" + this.provider + ", reason=" + this.reason + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$Idle;", "Lcom/wispr/ui/auth/AuthSessionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Idle implements AuthSessionState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -818212773;
        }

        public String toString() {
            return "Idle";
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$Requesting;", "Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/c;", "provider", "<init>", "(Lcom/wispr/auth/c;)V", "component1", "()Lcom/wispr/auth/c;", "copy", "(Lcom/wispr/auth/c;)Lcom/wispr/ui/auth/AuthSessionState$Requesting;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/c;", "getProvider", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Requesting implements AuthSessionState {
        public static final int $stable = 0;
        private final AbstractC1719c provider;

        public Requesting(AbstractC1719c abstractC1719c) {
            abstractC1719c.getClass();
            this.provider = abstractC1719c;
        }

        public static /* synthetic */ Requesting copy$default(Requesting requesting, AbstractC1719c abstractC1719c, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC1719c = requesting.provider;
            }
            return requesting.copy(abstractC1719c);
        }

        /* renamed from: component1, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public final Requesting copy(AbstractC1719c provider) {
            provider.getClass();
            return new Requesting(provider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Requesting) && Intrinsics.m14858c(this.provider, ((Requesting) other).provider);
        }

        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return this.provider.hashCode();
        }

        public String toString() {
            return "Requesting(provider=" + this.provider + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$Completing;", "Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/c;", "provider", "", "signedIn", "<init>", "(Lcom/wispr/auth/c;Z)V", "component1", "()Lcom/wispr/auth/c;", "component2", "()Z", "copy", "(Lcom/wispr/auth/c;Z)Lcom/wispr/ui/auth/AuthSessionState$Completing;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/c;", "getProvider", "Z", "getSignedIn", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Completing implements AuthSessionState {
        public static final int $stable = 0;
        private final AbstractC1719c provider;
        private final boolean signedIn;

        public Completing(AbstractC1719c abstractC1719c, boolean z) {
            abstractC1719c.getClass();
            this.provider = abstractC1719c;
            this.signedIn = z;
        }

        public static /* synthetic */ Completing copy$default(Completing completing, AbstractC1719c abstractC1719c, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC1719c = completing.provider;
            }
            if ((i & 2) != 0) {
                z = completing.signedIn;
            }
            return completing.copy(abstractC1719c, z);
        }

        /* renamed from: component1, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getSignedIn() {
            return this.signedIn;
        }

        public final Completing copy(AbstractC1719c provider, boolean signedIn) {
            provider.getClass();
            return new Completing(provider, signedIn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Completing)) {
                return false;
            }
            Completing completing = (Completing) other;
            return Intrinsics.m14858c(this.provider, completing.provider) && this.signedIn == completing.signedIn;
        }

        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public final boolean getSignedIn() {
            return this.signedIn;
        }

        public int hashCode() {
            return Boolean.hashCode(this.signedIn) + (this.provider.hashCode() * 31);
        }

        public String toString() {
            return "Completing(provider=" + this.provider + ", signedIn=" + this.signedIn + ")";
        }

        public /* synthetic */ Completing(AbstractC1719c abstractC1719c, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC1719c, (i & 2) != 0 ? false : z);
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0010¨\u0006$"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState$InBrowser;", "Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/c;", "provider", "", "startedAtElapsedMs", "", "resumedFromProcessDeath", "isDeviceCode", "<init>", "(Lcom/wispr/auth/c;JZZ)V", "component1", "()Lcom/wispr/auth/c;", "component2", "()J", "component3", "()Z", "component4", "copy", "(Lcom/wispr/auth/c;JZZ)Lcom/wispr/ui/auth/AuthSessionState$InBrowser;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/c;", "getProvider", "J", "getStartedAtElapsedMs", "Z", "getResumedFromProcessDeath", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class InBrowser implements AuthSessionState {
        public static final int $stable = 0;
        private final boolean isDeviceCode;
        private final AbstractC1719c provider;
        private final boolean resumedFromProcessDeath;
        private final long startedAtElapsedMs;

        public InBrowser(AbstractC1719c abstractC1719c, long j, boolean z, boolean z2) {
            abstractC1719c.getClass();
            this.provider = abstractC1719c;
            this.startedAtElapsedMs = j;
            this.resumedFromProcessDeath = z;
            this.isDeviceCode = z2;
        }

        public static /* synthetic */ InBrowser copy$default(InBrowser inBrowser, AbstractC1719c abstractC1719c, long j, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC1719c = inBrowser.provider;
            }
            if ((i & 2) != 0) {
                j = inBrowser.startedAtElapsedMs;
            }
            if ((i & 4) != 0) {
                z = inBrowser.resumedFromProcessDeath;
            }
            if ((i & 8) != 0) {
                z2 = inBrowser.isDeviceCode;
            }
            return inBrowser.copy(abstractC1719c, j, z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        /* renamed from: component2, reason: from getter */
        public final long getStartedAtElapsedMs() {
            return this.startedAtElapsedMs;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getResumedFromProcessDeath() {
            return this.resumedFromProcessDeath;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsDeviceCode() {
            return this.isDeviceCode;
        }

        public final InBrowser copy(AbstractC1719c provider, long startedAtElapsedMs, boolean resumedFromProcessDeath, boolean isDeviceCode) {
            provider.getClass();
            return new InBrowser(provider, startedAtElapsedMs, resumedFromProcessDeath, isDeviceCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InBrowser)) {
                return false;
            }
            InBrowser inBrowser = (InBrowser) other;
            return Intrinsics.m14858c(this.provider, inBrowser.provider) && this.startedAtElapsedMs == inBrowser.startedAtElapsedMs && this.resumedFromProcessDeath == inBrowser.resumedFromProcessDeath && this.isDeviceCode == inBrowser.isDeviceCode;
        }

        public final AbstractC1719c getProvider() {
            return this.provider;
        }

        public final boolean getResumedFromProcessDeath() {
            return this.resumedFromProcessDeath;
        }

        public final long getStartedAtElapsedMs() {
            return this.startedAtElapsedMs;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isDeviceCode) + xp5.m20973e(sx2.m19170b(this.provider.hashCode() * 31, 31, this.startedAtElapsedMs), 31, this.resumedFromProcessDeath);
        }

        public final boolean isDeviceCode() {
            return this.isDeviceCode;
        }

        public String toString() {
            return "InBrowser(provider=" + this.provider + ", startedAtElapsedMs=" + this.startedAtElapsedMs + ", resumedFromProcessDeath=" + this.resumedFromProcessDeath + ", isDeviceCode=" + this.isDeviceCode + ")";
        }

        public /* synthetic */ InBrowser(AbstractC1719c abstractC1719c, long j, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC1719c, j, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSessionStateKt.java =====
package com.wispr.p010ui.auth;

import com.wispr.auth.AbstractC1719c;
import com.wispr.p010ui.auth.AuthSessionState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\r\u001a\u00020\u0005*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/auth/AuthSessionState;", "Lcom/wispr/auth/c;", "getProvider", "(Lcom/wispr/ui/auth/AuthSessionState;)Lcom/wispr/auth/c;", "provider", "", "isBlockingUi", "(Lcom/wispr/ui/auth/AuthSessionState;)Z", "isAttemptInFlight", "", "getStageName", "(Lcom/wispr/ui/auth/AuthSessionState;)Ljava/lang/String;", "stageName", "isRetryableWithoutInput", "(Lcom/wispr/auth/c;)Z", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthSessionStateKt {
    public static final AbstractC1719c getProvider(AuthSessionState authSessionState) {
        authSessionState.getClass();
        if (authSessionState instanceof AuthSessionState.Requesting) {
            return ((AuthSessionState.Requesting) authSessionState).getProvider();
        }
        if (authSessionState instanceof AuthSessionState.InBrowser) {
            return ((AuthSessionState.InBrowser) authSessionState).getProvider();
        }
        if (authSessionState instanceof AuthSessionState.Completing) {
            return ((AuthSessionState.Completing) authSessionState).getProvider();
        }
        if (authSessionState instanceof AuthSessionState.Failed) {
            return ((AuthSessionState.Failed) authSessionState).getError().m5237i();
        }
        if (authSessionState instanceof AuthSessionState.FailedInBrowser) {
            return ((AuthSessionState.FailedInBrowser) authSessionState).getProvider();
        }
        if (Intrinsics.m14858c(authSessionState, AuthSessionState.Idle.INSTANCE)) {
            return null;
        }
        ra0.m18540d();
        return null;
    }

    public static final String getStageName(AuthSessionState authSessionState) {
        authSessionState.getClass();
        if (Intrinsics.m14858c(authSessionState, AuthSessionState.Idle.INSTANCE)) {
            return "idle";
        }
        if (authSessionState instanceof AuthSessionState.Requesting) {
            return "requesting";
        }
        if (authSessionState instanceof AuthSessionState.InBrowser) {
            return "in_browser";
        }
        if (authSessionState instanceof AuthSessionState.Completing) {
            return "completing";
        }
        if ((authSessionState instanceof AuthSessionState.Failed) || (authSessionState instanceof AuthSessionState.FailedInBrowser)) {
            return "failed";
        }
        ra0.m18540d();
        return null;
    }

    public static final boolean isAttemptInFlight(AuthSessionState authSessionState) {
        authSessionState.getClass();
        return (authSessionState instanceof AuthSessionState.Requesting) || (authSessionState instanceof AuthSessionState.InBrowser) || (authSessionState instanceof AuthSessionState.Completing);
    }

    public static final boolean isBlockingUi(AuthSessionState authSessionState) {
        authSessionState.getClass();
        return (authSessionState instanceof AuthSessionState.Requesting) || (authSessionState instanceof AuthSessionState.Completing);
    }

    public static final boolean isRetryableWithoutInput(AbstractC1719c abstractC1719c) {
        abstractC1719c.getClass();
        return Intrinsics.m14858c(abstractC1719c, AbstractC1719c.d.f11904c) || Intrinsics.m14858c(abstractC1719c, AbstractC1719c.a.f11902c) || Intrinsics.m14858c(abstractC1719c, AbstractC1719c.e.f11905c);
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSsoScreenKt$AuthSsoComposable$2$1.java =====
package com.wispr.p010ui.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.AuthSsoScreenKt$AuthSsoComposable$2$1", m19201f = "AuthSsoScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthSsoScreenKt$AuthSsoComposable$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f13924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSsoScreenKt$AuthSsoComposable$2$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13924d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthSsoScreenKt$AuthSsoComposable$2$1(this.f13924d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthSsoScreenKt$AuthSsoComposable$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f13924d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSsoScreenKt$AuthSsoScreen$onAuthButtonClicked$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthSsoScreenKt$AuthSsoScreen$onAuthButtonClicked$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((AuthViewModel) this.receiver).signInWithSso(str);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSsoScreenKt$AuthSsoScreen$onErrorCleared$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthSsoScreenKt$AuthSsoScreen$onErrorCleared$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((AuthViewModel) this.receiver).clearError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/AuthSsoScreenKt.java =====
package com.wispr.p010ui.auth;

import android.util.Patterns;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.material3.C0287v;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AbstractC1721e;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.AuthStatusAction;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.AuthSessionState;
import com.wispr.p010ui.auth.composable.AuthSignInErrorComposableKt;
import com.wispr.p010ui.auth.composable.AuthWaitingComposableKt;
import com.wispr.p010ui.auth.viewmodel.AuthViewModel;
import com.wispr.p010ui.extension.WindowGuardsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C2303f4;
import p000.C2305f6;
import p000.C2477ig;
import p000.C3385l5;
import p000.C3448mu;
import p000.C3533ou;
import p000.C3693st;
import p000.C3694su;
import p000.C3730tt;
import p000.C3731tu;
import p000.C3770uu;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.dp6;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.m46;
import p000.mp6;
import p000.nf4;
import p000.np3;
import p000.nq5;
import p000.nx3;
import p000.ol0;
import p000.q13;
import p000.q71;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.r13;
import p000.ra0;
import p000.t05;
import p000.t13;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.uh3;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001ao\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u000f\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001f²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/auth/viewmodel/AuthViewModel;", "authViewModel", "Lkotlin/Function0;", "", "onBackPressed", "AuthSsoScreen", "(Lav3;Lcom/wispr/ui/auth/viewmodel/AuthViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", CustomerIoInteractor.TRAIT_EMAIL, "Lkotlin/Function1;", "onEmailChange", "", "isLoading", "errorMessage", "onErrorCleared", "onAuthButtonClicked", "AuthSsoComposable", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lav3;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "AuthSsoScreenPreview", "(Lyo0;I)V", "AuthSsoScreenErrorPreview", "AuthSsoScreenLoadingPreview", "input", "emailOrNull", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/wispr/ui/auth/AuthSessionState;", "sessionState", "typedEmail", "goBack", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthSsoScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void AuthSsoComposable(String str, Function1<? super String, Unit> function1, av3 av3Var, boolean z, String str2, Function0<Unit> function0, Function1<? super String, Unit> function12, yo0 yo0Var, int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        av3 av3Var2;
        String str3;
        Function0<Unit> function02;
        gp0 gp0Var;
        t05 m11860u;
        Function0<Unit> function03;
        Object obj;
        boolean z3;
        Object obj2;
        Object obj3;
        boolean z4;
        boolean z5;
        String str4;
        Function0<Unit> function04;
        Object obj4;
        String str5;
        DpSize dpSize;
        xu3 xu3Var;
        boolean z6;
        gp0 gp0Var2;
        boolean m11832f;
        Object obj5;
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(7656406);
        if ((i & 6) == 0) {
            i3 = (gp0Var3.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function1) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= gp0Var3.m11832f(av3Var) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= gp0Var3.m11834g(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= gp0Var3.m11832f(str2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        i3 |= gp0Var3.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                    }
                    if ((i & 1572864) == 0) {
                        i3 |= gp0Var3.m11836h(function12) ? 1048576 : 524288;
                    }
                    if (gp0Var3.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
                        i7 = 0;
                        gp0Var3.m11820Y();
                        av3Var2 = av3Var;
                        str3 = str2;
                        function02 = function0;
                        gp0Var = gp0Var3;
                    } else {
                        xu3 xu3Var2 = xu3.f42743d;
                        av3 av3Var3 = i8 != 0 ? xu3Var2 : av3Var;
                        if (i4 != 0) {
                            z2 = false;
                        }
                        String str6 = i5 != 0 ? null : str2;
                        boolean z7 = z2;
                        Object obj6 = xo0.f42596a;
                        if (i6 != 0) {
                            Object m11815Q = gp0Var3.m11815Q();
                            if (m11815Q == obj6) {
                                m11815Q = new C3730tt(19);
                                gp0Var3.m11851o0(m11815Q);
                            }
                            function03 = (Function0) m11815Q;
                        } else {
                            function03 = function0;
                        }
                        nq5 nq5Var = (nq5) gp0Var3.m11840j(AbstractC0421m.f4878p);
                        Object m11815Q2 = gp0Var3.m11815Q();
                        if (m11815Q2 == obj6) {
                            m11815Q2 = new g02();
                            gp0Var3.m11851o0(m11815Q2);
                        }
                        g02 g02Var = (g02) m11815Q2;
                        Function0<Unit> function05 = function03;
                        int i9 = i3 & 14;
                        boolean z8 = i9 == 4;
                        Object m11815Q3 = gp0Var3.m11815Q();
                        if (z8 || m11815Q3 == obj6) {
                            m11815Q3 = Boolean.valueOf(emailOrNull(str) != null);
                            gp0Var3.m11851o0(m11815Q3);
                        }
                        boolean booleanValue = ((Boolean) m11815Q3).booleanValue();
                        Unit unit = Unit.f27308a;
                        Object m11815Q4 = gp0Var3.m11815Q();
                        if (m11815Q4 == obj6) {
                            m11815Q4 = new AuthSsoScreenKt$AuthSsoComposable$2$1(g02Var, null);
                            gp0Var3.m11851o0(m11815Q4);
                        }
                        tj1.m19490d(gp0Var3, unit, (Function2) m11815Q4);
                        FillElement fillElement = AbstractC0119b.f2069c;
                        av3 then = av3Var3.then(fillElement);
                        int i10 = i3;
                        qn3 m20769d = x40.m20769d(g26.f18716v, false);
                        int hashCode = Long.hashCode(gp0Var3.f19555T);
                        gj4 m11844l = gp0Var3.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                        vo0.f40536a.getClass();
                        Function0 function06 = C0370d.f4407b;
                        gp0Var3.m11839i0();
                        if (gp0Var3.f19554S) {
                            gp0Var3.m11842k(function06);
                        } else {
                            gp0Var3.m11857r0();
                        }
                        Function2 function2 = C0370d.f4412g;
                        ha4.m12129z(gp0Var3, m20769d, function2);
                        Function2 function22 = C0370d.f4411f;
                        ha4.m12129z(gp0Var3, m11844l, function22);
                        Integer valueOf = Integer.valueOf(hashCode);
                        Function2 function23 = C0370d.f4415j;
                        ha4.m12122s(gp0Var3, valueOf, function23);
                        Function1 function13 = C0370d.f4416k;
                        ha4.m12126w(gp0Var3, function13);
                        String str7 = str6;
                        Function2 function24 = C0370d.f4409d;
                        ha4.m12129z(gp0Var3, m1010d, function24);
                        long j = wk0.f41513f;
                        gf2 gf2Var = np3.f32564O;
                        av3 then2 = nx3.m17272q(xu3Var2, j, gf2Var).then(fillElement);
                        DpSize dpSize2 = DpSize.INSTANCE;
                        av3 av3Var4 = av3Var3;
                        av3 m18209S = qa7.m18209S(qa7.m18209S(then2, dpSize2.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, dpSize2.m22710getLargeD9Ej5fM(), 1);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 54);
                        int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                        gj4 m11844l2 = gp0Var3.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                        gp0Var3.m11839i0();
                        if (gp0Var3.f19554S) {
                            gp0Var3.m11842k(function06);
                        } else {
                            gp0Var3.m11857r0();
                        }
                        ha4.m12129z(gp0Var3, m17638a, function2);
                        ha4.m12129z(gp0Var3, m11844l2, function22);
                        db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function13);
                        ha4.m12129z(gp0Var3, m1010d2, function24);
                        nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22709getHugeD9Ej5fM()));
                        h76.m12055d("Continue with your SSO provider", AbstractC0119b.m639r(xu3Var2, 0.0f, 0.0f, DimenKt.getWideFontTextWidth(), 11), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getExtraLargeTextStyle(), 0L, 0L, b22.f7394N, null, 0L, 0L, null, 16744443), gp0Var3, 6, 0, 131064);
                        nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22706getExtraLargeD9Ej5fM()));
                        av3 m11344y = fp2.m11344y(AbstractC0119b.m626e(xu3Var2, 1.0f), g02Var);
                        boolean z9 = !z7;
                        t13 t13Var = new t13(6, 7, 115);
                        int i11 = 3670016 & i10;
                        boolean m11832f2 = gp0Var3.m11832f(nq5Var) | gp0Var3.m11834g(booleanValue) | ((i10 & 7168) == 2048) | (i11 == 1048576) | (i9 == 4);
                        Object m11815Q5 = gp0Var3.m11815Q();
                        if (m11832f2) {
                            obj = obj6;
                        } else {
                            obj = obj6;
                            if (m11815Q5 != obj) {
                                z3 = z7;
                                obj2 = nq5Var;
                                obj3 = m11815Q5;
                                r13 r13Var = new r13((Function1) obj3, null, 62);
                                long neutral900 = ColorKt.getNeutral900();
                                long neutral400 = ColorKt.getNeutral400();
                                long m20551c = wk0.m20551c(0.38f, ColorKt.getNeutral400());
                                long neutral9002 = ColorKt.getNeutral900();
                                Object obj7 = obj;
                                long neutral9003 = ColorKt.getNeutral900();
                                long neutral500 = ColorKt.getNeutral500();
                                long neutral5002 = ColorKt.getNeutral500();
                                long neutral5003 = ColorKt.getNeutral500();
                                long m20551c2 = wk0.m20551c(0.38f, ColorKt.getNeutral500());
                                long neutral5004 = ColorKt.getNeutral500();
                                long neutral5005 = ColorKt.getNeutral500();
                                long m20551c3 = wk0.m20551c(0.38f, ColorKt.getNeutral500());
                                long j2 = wk0.f41519l;
                                z4 = z3;
                                m46 m909e = C0287v.m909e(neutral9002, neutral9003, neutral500, j2, j2, j2, ColorKt.getPrimary800(), neutral900, neutral400, m20551c, neutral5002, neutral5003, m20551c2, neutral5004, neutral5005, m20551c3, gp0Var3, 1149224584);
                                e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                                z5 = ((i10 & 57344) != 16384) | ((i10 & 112) != 32) | ((i10 & 458752) != 131072);
                                Object m11815Q6 = gp0Var3.m11815Q();
                                if (!z5 || m11815Q6 == obj7) {
                                    C3385l5 c3385l5 = new C3385l5(5);
                                    c3385l5.f29830e = function1;
                                    str4 = str7;
                                    c3385l5.f29831i = str4;
                                    function04 = function05;
                                    c3385l5.f29832v = function04;
                                    VarHandle.storeStoreFence();
                                    gp0Var3.m11851o0(c3385l5);
                                    obj4 = c3385l5;
                                } else {
                                    str4 = str7;
                                    function04 = function05;
                                    obj4 = m11815Q6;
                                }
                                Function0<Unit> function07 = function04;
                                str5 = str4;
                                Object obj8 = obj2;
                                vb4.m20016a(str, (Function1) obj4, m11344y, z9, null, null, ComposableSingletons$AuthSsoScreenKt.INSTANCE.m22812getLambda$1161802869$ui(), null, false, null, t13Var, r13Var, true, 0, 0, defaultRoundedCornerShape, m909e, gp0Var3, i9 | 12582912, 12779520, 1867632);
                                gp0 gp0Var4 = gp0Var3;
                                xp5.m20989u(dpSize2, xu3Var2, gp0Var4);
                                if (str5 == null) {
                                    gp0Var4.m11831e0(910942188);
                                    dpSize = dpSize2;
                                    xu3Var = xu3Var2;
                                    h76.m12055d(str5, null, FlowColors.INSTANCE.m22723getErrorColor0d7_KjU(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var4, (i10 >> 12) & 14, 0, 130042);
                                    gp0 gp0Var5 = gp0Var4;
                                    z6 = false;
                                    gp0Var5.m11854q(false);
                                    gp0Var2 = gp0Var5;
                                } else {
                                    dpSize = dpSize2;
                                    xu3Var = xu3Var2;
                                    z6 = false;
                                    gp0Var4.m11831e0(911144432);
                                    gp0Var4.m11854q(false);
                                    gp0Var2 = gp0Var4;
                                }
                                xu3 xu3Var3 = xu3Var;
                                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var3, dpSize.m22706getExtraLargeD9Ej5fM()));
                                boolean z10 = z6;
                                av3 m626e = AbstractC0119b.m626e(xu3Var3, 1.0f);
                                boolean z11 = (booleanValue || z4) ? z10 : true;
                                m11832f = gp0Var2.m11832f(obj8) | (i11 != 1048576 ? true : z10) | (i9 != 4 ? true : z10);
                                Object m11815Q7 = gp0Var2.m11815Q();
                                if (!m11832f || m11815Q7 == obj7) {
                                    C2303f4 c2303f4 = new C2303f4(9);
                                    c2303f4.f17708i = obj8;
                                    c2303f4.f17709v = function12;
                                    c2303f4.f17707e = str;
                                    VarHandle.storeStoreFence();
                                    gp0Var2.m11851o0(c2303f4);
                                    obj5 = c2303f4;
                                } else {
                                    obj5 = m11815Q7;
                                }
                                ButtonComponentsKt.m22732AuthButtonNikODws(m626e, z11, "Continue", 0L, 0L, 0L, 0L, null, (Function0) obj5, gp0Var2, 390, 248);
                                nf4.m16947b(gp0Var2, ColumnScopeInstance.f2043a.m621c(xu3Var3, 1.0f, true));
                                gp0Var2.m11854q(true);
                                if (z4) {
                                    i7 = 0;
                                    gp0Var2.m11831e0(1122843430);
                                    gp0Var2.m11854q(false);
                                } else {
                                    gp0Var2.m11831e0(1122568584);
                                    av3 m17272q = nx3.m17272q(fillElement, wk0.m20551c(0.7f, j), gf2Var);
                                    i7 = 0;
                                    qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
                                    int hashCode3 = Long.hashCode(gp0Var2.f19555T);
                                    gj4 m11844l3 = gp0Var2.m11844l();
                                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var2, m17272q);
                                    gp0Var2.m11839i0();
                                    if (gp0Var2.f19554S) {
                                        gp0Var2.m11842k(function06);
                                    } else {
                                        gp0Var2.m11857r0();
                                    }
                                    ha4.m12129z(gp0Var2, m20769d2, function2);
                                    ha4.m12129z(gp0Var2, m11844l3, function22);
                                    db0.m9173w(hashCode3, gp0Var2, function23, gp0Var2, function13);
                                    ha4.m12129z(gp0Var2, m1010d3, function24);
                                    LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var2, 0, 7);
                                    gp0Var2.m11854q(true);
                                    gp0Var2.m11854q(false);
                                }
                                gp0Var2.m11854q(true);
                                str3 = str5;
                                av3Var2 = av3Var4;
                                z2 = z4;
                                function02 = function07;
                                gp0Var = gp0Var2;
                            }
                        }
                        C3731tu c3731tu = new C3731tu();
                        c3731tu.f38871d = nq5Var;
                        c3731tu.f38872e = booleanValue;
                        z3 = z7;
                        c3731tu.f38873i = z3;
                        c3731tu.f38874v = function12;
                        obj2 = nq5Var;
                        c3731tu.f38875w = str;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c3731tu);
                        obj3 = c3731tu;
                        r13 r13Var2 = new r13((Function1) obj3, null, 62);
                        long neutral9004 = ColorKt.getNeutral900();
                        long neutral4002 = ColorKt.getNeutral400();
                        long m20551c4 = wk0.m20551c(0.38f, ColorKt.getNeutral400());
                        long neutral90022 = ColorKt.getNeutral900();
                        Object obj72 = obj;
                        long neutral90032 = ColorKt.getNeutral900();
                        long neutral5006 = ColorKt.getNeutral500();
                        long neutral50022 = ColorKt.getNeutral500();
                        long neutral50032 = ColorKt.getNeutral500();
                        long m20551c22 = wk0.m20551c(0.38f, ColorKt.getNeutral500());
                        long neutral50042 = ColorKt.getNeutral500();
                        long neutral50052 = ColorKt.getNeutral500();
                        long m20551c32 = wk0.m20551c(0.38f, ColorKt.getNeutral500());
                        long j22 = wk0.f41519l;
                        z4 = z3;
                        m46 m909e2 = C0287v.m909e(neutral90022, neutral90032, neutral5006, j22, j22, j22, ColorKt.getPrimary800(), neutral9004, neutral4002, m20551c4, neutral50022, neutral50032, m20551c22, neutral50042, neutral50052, m20551c32, gp0Var3, 1149224584);
                        e95 defaultRoundedCornerShape2 = ThemeKt.getDefaultRoundedCornerShape();
                        if ((i10 & 112) != 32) {
                        }
                        z5 = ((i10 & 57344) != 16384) | ((i10 & 112) != 32) | ((i10 & 458752) != 131072);
                        Object m11815Q62 = gp0Var3.m11815Q();
                        if (z5) {
                        }
                        C3385l5 c3385l52 = new C3385l5(5);
                        c3385l52.f29830e = function1;
                        str4 = str7;
                        c3385l52.f29831i = str4;
                        function04 = function05;
                        c3385l52.f29832v = function04;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c3385l52);
                        obj4 = c3385l52;
                        Function0<Unit> function072 = function04;
                        str5 = str4;
                        Object obj82 = obj2;
                        vb4.m20016a(str, (Function1) obj4, m11344y, z9, null, null, ComposableSingletons$AuthSsoScreenKt.INSTANCE.m22812getLambda$1161802869$ui(), null, false, null, t13Var, r13Var2, true, 0, 0, defaultRoundedCornerShape2, m909e2, gp0Var3, i9 | 12582912, 12779520, 1867632);
                        gp0 gp0Var42 = gp0Var3;
                        xp5.m20989u(dpSize2, xu3Var2, gp0Var42);
                        if (str5 == null) {
                        }
                        xu3 xu3Var32 = xu3Var;
                        nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var32, dpSize.m22706getExtraLargeD9Ej5fM()));
                        boolean z102 = z6;
                        av3 m626e2 = AbstractC0119b.m626e(xu3Var32, 1.0f);
                        if (booleanValue) {
                        }
                        m11832f = gp0Var2.m11832f(obj82) | (i11 != 1048576 ? true : z102) | (i9 != 4 ? true : z102);
                        Object m11815Q72 = gp0Var2.m11815Q();
                        if (m11832f) {
                        }
                        C2303f4 c2303f42 = new C2303f4(9);
                        c2303f42.f17708i = obj82;
                        c2303f42.f17709v = function12;
                        c2303f42.f17707e = str;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c2303f42);
                        obj5 = c2303f42;
                        ButtonComponentsKt.m22732AuthButtonNikODws(m626e2, z11, "Continue", 0L, 0L, 0L, 0L, null, (Function0) obj5, gp0Var2, 390, 248);
                        nf4.m16947b(gp0Var2, ColumnScopeInstance.f2043a.m621c(xu3Var32, 1.0f, true));
                        gp0Var2.m11854q(true);
                        if (z4) {
                        }
                        gp0Var2.m11854q(true);
                        str3 = str5;
                        av3Var2 = av3Var4;
                        z2 = z4;
                        function02 = function072;
                        gp0Var = gp0Var2;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C3770uu c3770uu = new C3770uu(i7);
                        c3770uu.f39814B = str;
                        c3770uu.f39816M = function1;
                        c3770uu.f39820i = av3Var2;
                        c3770uu.f39821v = z2;
                        c3770uu.f39815L = str3;
                        c3770uu.f39819e = function02;
                        c3770uu.f39817N = function12;
                        c3770uu.f39822w = i;
                        c3770uu.f39813A = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c3770uu;
                        return;
                    }
                    return;
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((i & 1572864) == 0) {
                }
                if (gp0Var3.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if (gp0Var3.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoComposable$lambda$4$0$0$0(nq5 nq5Var, boolean z, boolean z2, Function1 function1, String str, q13 q13Var) {
        q13Var.getClass();
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        if (z && !z2) {
            function1.invoke(StringsKt.m15189h0(str).toString());
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoComposable$lambda$4$0$1$0(Function1 function1, String str, Function0 function0, String str2) {
        str2.getClass();
        function1.invoke(str2);
        if (str != null) {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoComposable$lambda$4$0$2$0(nq5 nq5Var, Function1 function1, String str) {
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        function1.invoke(StringsKt.m15189h0(str).toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoComposable$lambda$5(String str, Function1 function1, av3 av3Var, boolean z, String str2, Function0 function0, Function1 function12, int i, int i2, yo0 yo0Var, int i3) {
        AuthSsoComposable(str, function1, av3Var, z, str2, function0, function12, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuthSsoScreen(av3 av3Var, AuthViewModel authViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02;
        gp0 gp0Var;
        tf6 tf6Var;
        gp0 gp0Var2;
        int i4;
        Function0<Unit> function03;
        gp0 gp0Var3;
        Object m11815Q;
        AuthSessionState.InBrowser inBrowser;
        AuthViewModel authViewModel2;
        AbstractC1721e.c error;
        av3 av3Var3;
        gp0 gp0Var4;
        int i5;
        AuthViewModel authViewModel3 = authViewModel;
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(-1869476905);
        int i6 = i2 & 1;
        int i7 = 2;
        if (i6 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var5.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var5.m11832f(authViewModel3) : gp0Var5.m11836h(authViewModel3)) {
                    i5 = 32;
                    i3 |= i5;
                }
            }
            i5 = 16;
            i3 |= i5;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i & 384) == 0) {
                i3 |= gp0Var5.m11836h(function02) ? y13.f42929j : 128;
            }
        }
        int i9 = i3;
        if (gp0Var5.m11817V(i9 & 1, (i9 & 147) != 146)) {
            gp0Var5.m11823a0();
            int i10 = i & 1;
            tf6 tf6Var2 = xo0.f42596a;
            if (i10 == 0 || gp0Var5.m11801C()) {
                av3 av3Var4 = i6 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 2) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var5);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(AuthViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var5), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var5);
                    gp0Var2 = gp0Var5;
                    AuthViewModel authViewModel4 = (AuthViewModel) m18243A;
                    i9 &= -113;
                    tf6Var = tf6Var2;
                    authViewModel3 = authViewModel4;
                } else {
                    tf6Var = tf6Var2;
                    gp0Var2 = gp0Var5;
                }
                if (i8 != 0) {
                    Object m11815Q2 = gp0Var2.m11815Q();
                    if (m11815Q2 == tf6Var) {
                        m11815Q2 = new C3730tt(20);
                        gp0Var2.m11851o0(m11815Q2);
                    }
                    i4 = i9;
                    function03 = (Function0) m11815Q2;
                    av3Var2 = av3Var4;
                    gp0Var3 = gp0Var2;
                    gp0Var3.m11856r();
                    WindowGuardsKt.ObscuredTouchFilter(gp0Var3, 0);
                    uy3 m1665b = AbstractC0498a.m1665b(authViewModel3.getSessionState(), gp0Var3, 0);
                    Object[] objArr = new Object[0];
                    m11815Q = gp0Var3.m11815Q();
                    if (m11815Q == tf6Var) {
                        m11815Q = new C3730tt(21);
                        gp0Var3.m11851o0(m11815Q);
                    }
                    uy3 uy3Var = (uy3) qa4.m18191v(objArr, (Function0) m11815Q, gp0Var3);
                    AuthSessionEffectsKt.AuthSessionEffects(authViewModel3, gp0Var3, AuthViewModel.$stable | ((i4 >> 3) & 14));
                    AuthSessionState AuthSsoScreen$lambda$1 = AuthSsoScreen$lambda$1(m1665b);
                    String str = null;
                    inBrowser = !(AuthSsoScreen$lambda$1 instanceof AuthSessionState.InBrowser) ? (AuthSessionState.InBrowser) AuthSsoScreen$lambda$1 : null;
                    if (inBrowser == null) {
                        gp0Var3.m11831e0(-744840806);
                        String m20884w = xe4.m20884w(gp0Var3, C1966R.string.auth_action_cancel);
                        boolean m11832f = gp0Var3.m11832f(m20884w) | ((((i4 & 112) ^ 48) > 32 && gp0Var3.m11832f(authViewModel3)) || (i4 & 48) == 32);
                        Object m11815Q3 = gp0Var3.m11815Q();
                        int i11 = 3;
                        if (m11832f || m11815Q3 == tf6Var) {
                            C3448mu c3448mu = new C3448mu(i11);
                            c3448mu.f31615e = authViewModel3;
                            VarHandle.storeStoreFence();
                            m11815Q3 = new AuthStatusAction(m20884w, c3448mu);
                            gp0Var3.m11851o0(m11815Q3);
                        }
                        AuthWaitingComposableKt.AuthWaitingComposable(inBrowser, av3Var2, null, (AuthStatusAction) m11815Q3, gp0Var3, (i4 << 3) & 112, 4);
                        gp0Var3.m11854q(false);
                        t05 m11860u = gp0Var3.m11860u();
                        if (m11860u != null) {
                            C3694su c3694su = new C3694su(i7);
                            c3694su.f37927e = av3Var2;
                            c3694su.f37928i = authViewModel3;
                            c3694su.f37929v = function03;
                            c3694su.f37930w = i;
                            c3694su.f37925A = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = c3694su;
                            return;
                        }
                        return;
                    }
                    gp0Var3.m11831e0(-744455445);
                    gp0Var3.m11854q(false);
                    AuthSessionState AuthSsoScreen$lambda$12 = AuthSsoScreen$lambda$1(m1665b);
                    AuthSessionState.FailedInBrowser failedInBrowser = AuthSsoScreen$lambda$12 instanceof AuthSessionState.FailedInBrowser ? (AuthSessionState.FailedInBrowser) AuthSsoScreen$lambda$12 : null;
                    if (failedInBrowser != null) {
                        gp0Var3.m11831e0(-744309404);
                        String m20884w2 = xe4.m20884w(gp0Var3, C1966R.string.auth_action_try_again);
                        String m20884w3 = xe4.m20884w(gp0Var3, C1966R.string.auth_action_use_another_method);
                        uy3 m989k = AbstractC0302h.m989k(AuthSsoScreen$lambda$3(uy3Var), gp0Var3);
                        uy3 m989k2 = AbstractC0302h.m989k(function03, gp0Var3);
                        int i12 = (i4 & 112) ^ 48;
                        boolean m11832f2 = ((i12 > 32 && gp0Var3.m11832f(authViewModel3)) || (i4 & 48) == 32) | gp0Var3.m11832f(m20884w2);
                        Object m11815Q4 = gp0Var3.m11815Q();
                        if (m11832f2 || m11815Q4 == tf6Var) {
                            av3Var3 = av3Var2;
                            C3533ou c3533ou = new C3533ou(1);
                            c3533ou.f33948e = authViewModel3;
                            c3533ou.f33949i = m989k;
                            VarHandle.storeStoreFence();
                            m11815Q4 = new AuthStatusAction(m20884w2, c3533ou);
                            gp0Var3.m11851o0(m11815Q4);
                        } else {
                            av3Var3 = av3Var2;
                        }
                        AuthStatusAction authStatusAction = (AuthStatusAction) m11815Q4;
                        boolean m11832f3 = ((i12 > 32 && gp0Var3.m11832f(authViewModel3)) || (i4 & 48) == 32) | gp0Var3.m11832f(m20884w3);
                        Object m11815Q5 = gp0Var3.m11815Q();
                        if (m11832f3 || m11815Q5 == tf6Var) {
                            C3533ou c3533ou2 = new C3533ou(2);
                            c3533ou2.f33948e = authViewModel3;
                            c3533ou2.f33949i = m989k2;
                            VarHandle.storeStoreFence();
                            m11815Q5 = new AuthStatusAction(m20884w3, c3533ou2);
                            gp0Var3.m11851o0(m11815Q5);
                        }
                        AuthStatusAction authStatusAction2 = (AuthStatusAction) m11815Q5;
                        int i13 = 0;
                        u26.m19698a(false, 0, authStatusAction2.getOnClick(), gp0Var3, 1);
                        av3 av3Var5 = av3Var3;
                        AuthSignInErrorComposableKt.AuthSignInErrorComposable(failedInBrowser, authStatusAction, authStatusAction2, av3Var5, gp0Var3, (i4 << 9) & 7168, 0);
                        gp0Var3.m11854q(false);
                        t05 m11860u2 = gp0Var3.m11860u();
                        if (m11860u2 != null) {
                            C3694su c3694su2 = new C3694su(i13);
                            c3694su2.f37927e = av3Var5;
                            c3694su2.f37928i = authViewModel3;
                            c3694su2.f37929v = function03;
                            c3694su2.f37930w = i;
                            c3694su2.f37925A = i2;
                            VarHandle.storeStoreFence();
                            m11860u2.f38135d = c3694su2;
                            return;
                        }
                        return;
                    }
                    gp0Var3.m11831e0(-743195605);
                    gp0Var3.m11854q(false);
                    int i14 = (i4 & 112) ^ 48;
                    boolean z = (i14 > 32 && gp0Var3.m11832f(authViewModel3)) || (i4 & 48) == 32;
                    Object m11815Q6 = gp0Var3.m11815Q();
                    if (z || m11815Q6 == tf6Var) {
                        m11815Q6 = new AuthSsoScreenKt$AuthSsoScreen$onErrorCleared$1$1(0, authViewModel3, AuthViewModel.class, "clearError", "clearError()V", 0);
                        gp0Var3.m11851o0(m11815Q6);
                    }
                    vz2 vz2Var = (vz2) m11815Q6;
                    boolean z2 = (i14 > 32 && gp0Var3.m11832f(authViewModel3)) || (i4 & 48) == 32;
                    Object m11815Q7 = gp0Var3.m11815Q();
                    if (z2 || m11815Q7 == tf6Var) {
                        authViewModel2 = authViewModel3;
                        m11815Q7 = new AuthSsoScreenKt$AuthSsoScreen$onAuthButtonClicked$1$1(1, authViewModel2, AuthViewModel.class, "signInWithSso", "signInWithSso(Ljava/lang/String;)V", 0);
                        gp0Var3.m11851o0(m11815Q7);
                    } else {
                        authViewModel2 = authViewModel3;
                    }
                    vz2 vz2Var2 = (vz2) m11815Q7;
                    String AuthSsoScreen$lambda$3 = AuthSsoScreen$lambda$3(uy3Var);
                    boolean isBlockingUi = AuthSessionStateKt.isBlockingUi(AuthSsoScreen$lambda$1(m1665b));
                    AuthSessionState AuthSsoScreen$lambda$13 = AuthSsoScreen$lambda$1(m1665b);
                    AuthSessionState.Failed failed = AuthSsoScreen$lambda$13 instanceof AuthSessionState.Failed ? (AuthSessionState.Failed) AuthSsoScreen$lambda$13 : null;
                    if (failed != null && (error = failed.getError()) != null) {
                        str = error.m5236h();
                    }
                    boolean m11832f4 = gp0Var3.m11832f(uy3Var);
                    Object m11815Q8 = gp0Var3.m11815Q();
                    Object obj = m11815Q8;
                    if (m11832f4 || m11815Q8 == tf6Var) {
                        C2477ig c2477ig = new C2477ig(2);
                        c2477ig.f21557e = uy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(c2477ig);
                        obj = c2477ig;
                    }
                    int i15 = (i4 << 6) & 896;
                    av3 av3Var6 = av3Var2;
                    gp0 gp0Var6 = gp0Var3;
                    AuthSsoComposable(AuthSsoScreen$lambda$3, (Function1) obj, av3Var6, isBlockingUi, str, (Function0) vz2Var, (Function1) vz2Var2, gp0Var6, i15, 0);
                    av3Var2 = av3Var6;
                    gp0Var = gp0Var6;
                    function02 = function03;
                    authViewModel3 = authViewModel2;
                } else {
                    i4 = i9;
                    av3Var2 = av3Var4;
                    gp0Var4 = gp0Var2;
                }
            } else {
                gp0Var5.m11820Y();
                if ((i2 & 2) != 0) {
                    i9 &= -113;
                }
                tf6Var = tf6Var2;
                i4 = i9;
                gp0Var4 = gp0Var5;
            }
            function03 = function02;
            gp0Var3 = gp0Var4;
            gp0Var3.m11856r();
            WindowGuardsKt.ObscuredTouchFilter(gp0Var3, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(authViewModel3.getSessionState(), gp0Var3, 0);
            Object[] objArr2 = new Object[0];
            m11815Q = gp0Var3.m11815Q();
            if (m11815Q == tf6Var) {
            }
            uy3 uy3Var2 = (uy3) qa4.m18191v(objArr2, (Function0) m11815Q, gp0Var3);
            AuthSessionEffectsKt.AuthSessionEffects(authViewModel3, gp0Var3, AuthViewModel.$stable | ((i4 >> 3) & 14));
            AuthSessionState AuthSsoScreen$lambda$14 = AuthSsoScreen$lambda$1(m1665b2);
            String str2 = null;
            if (!(AuthSsoScreen$lambda$14 instanceof AuthSessionState.InBrowser)) {
            }
            if (inBrowser == null) {
            }
        } else {
            gp0Var5.m11820Y();
            gp0Var = gp0Var5;
        }
        t05 m11860u3 = gp0Var.m11860u();
        if (m11860u3 != null) {
            C3694su c3694su3 = new C3694su(1);
            c3694su3.f37927e = av3Var2;
            c3694su3.f37928i = authViewModel3;
            c3694su3.f37929v = function02;
            c3694su3.f37930w = i;
            c3694su3.f37925A = i2;
            VarHandle.storeStoreFence();
            m11860u3.f38135d = c3694su3;
        }
    }

    private static final AuthSessionState AuthSsoScreen$lambda$1(zt5 zt5Var) {
        return (AuthSessionState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$10$0(AuthViewModel authViewModel, zt5 zt5Var) {
        authViewModel.clearError();
        AuthSsoScreen$lambda$8(zt5Var).invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$11(av3 av3Var, AuthViewModel authViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AuthSsoScreen(av3Var, authViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$14$0(uy3 uy3Var, String str) {
        str.getClass();
        uy3Var.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$15(av3 av3Var, AuthViewModel authViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AuthSsoScreen(av3Var, authViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 AuthSsoScreen$lambda$2$0() {
        return AbstractC0302h.m985g("");
    }

    private static final String AuthSsoScreen$lambda$3(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$5$0(AuthViewModel authViewModel) {
        authViewModel.cancelSession();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$6(av3 av3Var, AuthViewModel authViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AuthSsoScreen(av3Var, authViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final String AuthSsoScreen$lambda$7(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final Function0<Unit> AuthSsoScreen$lambda$8(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreen$lambda$9$0(AuthViewModel authViewModel, zt5 zt5Var) {
        authViewModel.retryAfterBrowserFailure(emailOrNull(AuthSsoScreen$lambda$7(zt5Var)));
        return Unit.f27308a;
    }

    private static final void AuthSsoScreenErrorPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1975707946);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(8);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3693st(9);
                gp0Var.m11851o0(m11815Q2);
            }
            AuthSsoComposable("user@example.com", function1, null, false, "SSO isn't available for this email. Try another sign-in method, or contact your administrator if your company uses SSO.", null, (Function1) m11815Q2, gp0Var, 1572918, 44);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(27);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenErrorPreview$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenErrorPreview$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenErrorPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AuthSsoScreenErrorPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthSsoScreenLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1767997642);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(4);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3693st(5);
                gp0Var.m11851o0(m11815Q2);
            }
            AuthSsoComposable("user@example.com", function1, null, true, null, null, (Function1) m11815Q2, gp0Var, 1575990, 52);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(26);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenLoadingPreview$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenLoadingPreview$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenLoadingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AuthSsoScreenLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AuthSsoScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2092674264);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(6);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C3693st(7);
                gp0Var.m11851o0(m11815Q2);
            }
            AuthSsoComposable("", function1, null, false, null, null, (Function1) m11815Q2, gp0Var, 1572918, 60);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2305f6 c2305f6 = new C2305f6(25);
            c2305f6.f17770e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2305f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenPreview$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenPreview$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthSsoScreenPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AuthSsoScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final String emailOrNull(String str) {
        String obj = StringsKt.m15189h0(str).toString();
        if (Patterns.EMAIL_ADDRESS.matcher(obj).matches()) {
            return obj;
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/auth/ComposableSingletons$AuthEmailScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AuthEmailScreenKt {
    public static final ComposableSingletons$AuthEmailScreenKt INSTANCE = new ComposableSingletons$AuthEmailScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$2099831448 = new C0303a(false, 2099831448, new C3601qo(15));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2099831448$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Email address", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$2099831448$ui() {
        return lambda$2099831448;
    }
}

// ===== FILE: com/wispr/p010ui/auth/ComposableSingletons$AuthEmailSignInScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AuthEmailSignInScreenKt {
    public static final ComposableSingletons$AuthEmailSignInScreenKt INSTANCE = new ComposableSingletons$AuthEmailSignInScreenKt();

    /* renamed from: lambda$-387466072, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f44999lambda$387466072 = new C0303a(false, -387466072, new C3601qo(16));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__387466072$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Password", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-387466072$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22811getLambda$387466072$ui() {
        return f44999lambda$387466072;
    }
}

// ===== FILE: com/wispr/p010ui/auth/ComposableSingletons$AuthEmailSignUpScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AuthEmailSignUpScreenKt {
    public static final ComposableSingletons$AuthEmailSignUpScreenKt INSTANCE = new ComposableSingletons$AuthEmailSignUpScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$584041491 = new C0303a(false, 584041491, new C3601qo(17));
    private static Function2<yo0, Integer, Unit> lambda$372437514 = new C0303a(false, 372437514, new C3601qo(18));
    private static Function2<yo0, Integer, Unit> lambda$430419787 = new C0303a(false, 430419787, new C3601qo(19));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_372437514$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Password", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_430419787$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Confirm password", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_584041491$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Full name", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$372437514$ui() {
        return lambda$372437514;
    }

    public final Function2<yo0, Integer, Unit> getLambda$430419787$ui() {
        return lambda$430419787;
    }

    public final Function2<yo0, Integer, Unit> getLambda$584041491$ui() {
        return lambda$584041491;
    }
}

// ===== FILE: com/wispr/p010ui/auth/ComposableSingletons$AuthSsoScreenKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AuthSsoScreenKt {
    public static final ComposableSingletons$AuthSsoScreenKt INSTANCE = new ComposableSingletons$AuthSsoScreenKt();

    /* renamed from: lambda$-1161802869, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45000lambda$1161802869 = new C0303a(false, -1161802869, new C3601qo(20));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1161802869$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Email address", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1161802869$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22812getLambda$1161802869$ui() {
        return f45000lambda$1161802869;
    }
}

// ===== FILE: com/wispr/p010ui/auth/IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.IpAllowlistBlockedViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((IpAllowlistBlockedViewModel) this.receiver).onRetry();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.IpAllowlistBlockedViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((IpAllowlistBlockedViewModel) this.receiver).onSignOut();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.viewmodel.IpAllowlistBlockedViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((IpAllowlistBlockedViewModel) this.receiver).onBack();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/IpAllowlistBlockedScreenKt.java =====
package com.wispr.p010ui.auth;

import com.wispr.p010ui.auth.composable.IpAllowlistBlockedComposableKt;
import com.wispr.p010ui.auth.viewmodel.IpAllowlistBlockedViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3460n5;
import p000.av3;
import p000.dp6;
import p000.ec4;
import p000.f35;
import p000.gp0;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qc4;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.uh3;
import p000.vw0;
import p000.vz2;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/auth/viewmodel/IpAllowlistBlockedViewModel;", "viewModel", "", "IpAllowlistBlockedScreen", "(Lav3;Lcom/wispr/ui/auth/viewmodel/IpAllowlistBlockedViewModel;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class IpAllowlistBlockedScreenKt {
    public static final void IpAllowlistBlockedScreen(av3 av3Var, IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel2;
        av3 av3Var3;
        int i4;
        IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel3 = ipAllowlistBlockedViewModel;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(187741499);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var.m11832f(ipAllowlistBlockedViewModel3) : gp0Var.m11836h(ipAllowlistBlockedViewModel3)) {
                    i4 = 32;
                    i3 |= i4;
                }
            }
            i4 = 16;
            i3 |= i4;
        }
        int i6 = i3;
        if (gp0Var.m11817V(i6 & 1, (i6 & 19) != 18)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                av3 av3Var4 = i5 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 2) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    dp6 m18243A = qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(IpAllowlistBlockedViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                    gp0Var = gp0Var;
                    ipAllowlistBlockedViewModel3 = (IpAllowlistBlockedViewModel) m18243A;
                    i6 &= -113;
                }
                ipAllowlistBlockedViewModel2 = ipAllowlistBlockedViewModel3;
                av3Var3 = av3Var4;
            } else {
                gp0Var.m11820Y();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
                ipAllowlistBlockedViewModel2 = ipAllowlistBlockedViewModel3;
                av3Var3 = av3Var2;
            }
            gp0Var.m11856r();
            int i7 = (i6 & 112) ^ 48;
            boolean z = (i7 > 32 && gp0Var.m11836h(ipAllowlistBlockedViewModel2)) || (i6 & 48) == 32;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z || m11815Q == tf6Var) {
                IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1 ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1 = new IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1(0, ipAllowlistBlockedViewModel2, IpAllowlistBlockedViewModel.class, "onRetry", "onRetry()V", 0);
                gp0Var.m11851o0(ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1);
                m11815Q = ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$1$1;
            }
            Function0 function0 = (Function0) ((vz2) m11815Q);
            boolean z2 = (i7 > 32 && gp0Var.m11836h(ipAllowlistBlockedViewModel2)) || (i6 & 48) == 32;
            Object m11815Q2 = gp0Var.m11815Q();
            if (z2 || m11815Q2 == tf6Var) {
                IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1 ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1 = new IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1(0, ipAllowlistBlockedViewModel2, IpAllowlistBlockedViewModel.class, "onSignOut", "onSignOut()V", 0);
                gp0Var.m11851o0(ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1);
                m11815Q2 = ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$2$1;
            }
            Function0 function02 = (Function0) ((vz2) m11815Q2);
            boolean z3 = (i7 > 32 && gp0Var.m11836h(ipAllowlistBlockedViewModel2)) || (i6 & 48) == 32;
            Object m11815Q3 = gp0Var.m11815Q();
            if (z3 || m11815Q3 == tf6Var) {
                IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1 ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1 = new IpAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1(0, ipAllowlistBlockedViewModel2, IpAllowlistBlockedViewModel.class, "onBack", "onBack()V", 0);
                gp0Var.m11851o0(ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1);
                m11815Q3 = ipAllowlistBlockedScreenKt$IpAllowlistBlockedScreen$3$1;
            }
            IpAllowlistBlockedComposableKt.IpAllowlistBlockedComposable(av3Var3, function0, function02, (Function0) ((vz2) m11815Q3), gp0Var, i6 & 14, 0);
        } else {
            gp0Var.m11820Y();
            ipAllowlistBlockedViewModel2 = ipAllowlistBlockedViewModel3;
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(6);
            c3460n5.f31914w = av3Var3;
            c3460n5.f31911e = ipAllowlistBlockedViewModel2;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IpAllowlistBlockedScreen$lambda$3(av3 av3Var, IpAllowlistBlockedViewModel ipAllowlistBlockedViewModel, int i, int i2, yo0 yo0Var, int i3) {
        IpAllowlistBlockedScreen(av3Var, ipAllowlistBlockedViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/auth/OtpResendControlKt.java =====
package com.wispr.p010ui.auth;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.LoadingTextButtonKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.auth.viewmodel.OtpResendStatus;
import com.wispr.p010ui.auth.viewmodel.OtpResendUi;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import p000.AbstractC3839wo;
import p000.C2394g6;
import p000.a36;
import p000.a84;
import p000.av3;
import p000.c86;
import p000.ec3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.k84;
import p000.lg5;
import p000.oh3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.r74;
import p000.ra0;
import p000.rg5;
import p000.t05;
import p000.vo0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z50;
import p000.zt5;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\u001aK\u0010\u000b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u000f\u0010\u0019\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u0016\u001a\u000f\u0010\u001a\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u0016\u001a\u000f\u0010\u001b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u0016\u001a\u000f\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u0016\u001a\u000f\u0010\u001d\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001d\u0010\u0016\u001a\u000f\u0010\u001e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001e\u0010\u0016\u001a\u000f\u0010\u001f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001f\u0010\u0016\u001a\u000f\u0010 \u001a\u00020\u0007H\u0003¢\u0006\u0004\b \u0010\u0016\u001a\u000f\u0010!\u001a\u00020\u0007H\u0003¢\u0006\u0004\b!\u0010\u0016\u001a\u000f\u0010\"\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010\u0016\"\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010'\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&\"\u0014\u0010(\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&\"\u0014\u0010)\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&\"\u0014\u0010*\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&\"\u0014\u0010+\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&\"\u0014\u0010,\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&\"\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&\"\u0018\u00100\u001a\u00020\u0005*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u001a\u00103\u001a\u0004\u0018\u00010\u0010*\u00020\u00018CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006\r²\u0006\f\u0010\r\u001a\u00020\u00018\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlinx/coroutines/flow/Flow;", "Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "resendUi", "Lkotlin/Function0;", "initialUi", "", "verifyInFlight", "", "onResend", "Lav3;", "modifier", "OtpResendControl", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "ui", "OtpResendContent", "(Lcom/wispr/ui/auth/viewmodel/OtpResendUi;ZLkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "", "secondsRemaining", "", "resendLabel", "(ILyo0;I)Ljava/lang/String;", "OtpResendEntryPreview", "(Lyo0;I)V", "OtpResendAvailablePreview", "OtpResendVerifyingPreview", "OtpResendSendingPreview", "OtpResendSentPreview", "OtpResendRateLimitedPreview", "OtpResendFailedPreview", "OtpResendLimitReachedPreview", "OtpResendSignInAgainPreview", "OtpResendSentDarkPreview", "OtpResendSendingDarkPreview", "OtpResendSentLargeFontPreview", "OtpResendLimitReachedMaxFontPreview", "SECONDS_PER_MINUTE", "I", "EntryPreview", "Lcom/wispr/ui/auth/viewmodel/OtpResendUi;", "AvailablePreview", "SendingPreview", "SentPreview", "RateLimitedPreview", "FailedPreview", "LimitReachedPreview", "SignInAgainPreview", "getShowsButton", "(Lcom/wispr/ui/auth/viewmodel/OtpResendUi;)Z", "showsButton", "getStatusTextRes", "(Lcom/wispr/ui/auth/viewmodel/OtpResendUi;)Ljava/lang/Integer;", "statusTextRes"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OtpResendControlKt {
    private static final OtpResendUi FailedPreview;
    private static final OtpResendUi LimitReachedPreview;
    private static final OtpResendUi RateLimitedPreview;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final OtpResendUi SentPreview;
    private static final OtpResendUi SignInAgainPreview;
    private static final OtpResendUi EntryPreview = new OtpResendUi(null, 30, 3, false, 9, null);
    private static final OtpResendUi AvailablePreview = new OtpResendUi(null, 0, 3, true, 3, null);
    private static final OtpResendUi SendingPreview = new OtpResendUi(OtpResendStatus.Sending, 0, 3, false, 10, null);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OtpResendStatus.values().length];
            try {
                iArr[OtpResendStatus.SignInAgain.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OtpResendStatus.Sent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OtpResendStatus.RateLimited.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OtpResendStatus.Failed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OtpResendStatus.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OtpResendStatus.Sending.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        OtpResendStatus otpResendStatus = OtpResendStatus.Sent;
        SentPreview = new OtpResendUi(otpResendStatus, 60, 2, false, 8, null);
        RateLimitedPreview = new OtpResendUi(OtpResendStatus.RateLimited, 1500, 2, false, 8, null);
        FailedPreview = new OtpResendUi(OtpResendStatus.Failed, 0, 2, true, 2, null);
        int i = 0;
        LimitReachedPreview = new OtpResendUi(otpResendStatus, 0, i, 0 == true ? 1 : 0, 10, null);
        SignInAgainPreview = new OtpResendUi(OtpResendStatus.SignInAgain, i, 0 == true ? 1 : 0, false, 14, null);
    }

    private static final void OtpResendAvailablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(393720104);
        int i2 = 5;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = AvailablePreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendAvailablePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendAvailablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OtpResendContent(OtpResendUi otpResendUi, boolean z, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        Function0<Unit> function02;
        t05 m11860u;
        av3 av3Var3;
        xu3 xu3Var;
        boolean z2;
        String str;
        boolean z3;
        av3 av3Var4;
        boolean z4;
        otpResendUi.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-701719681);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var.m11832f(otpResendUi) : gp0Var.m11836h(otpResendUi) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 2048 : 1024;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                function02 = function0;
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var2 = xu3.f42743d;
                av3 av3Var5 = i4 != 0 ? xu3Var2 : av3Var2;
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var5);
                vo0.f40536a.getClass();
                Function0 function03 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function03);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                if (getShowsButton(otpResendUi)) {
                    gp0Var.m11831e0(1180616331);
                    String resendLabel = resendLabel(otpResendUi.getSecondsRemaining(), gp0Var, 0);
                    String m20884w = xe4.m20884w(gp0Var, C1966R.string.auth_otp_resend_sending);
                    if (!otpResendUi.getCanResend() || z) {
                        str = m20884w;
                        z3 = false;
                    } else {
                        str = m20884w;
                        z3 = true;
                    }
                    if (otpResendUi.getStatus() == OtpResendStatus.Sending) {
                        av3Var4 = av3Var5;
                        z4 = true;
                    } else {
                        av3Var4 = av3Var5;
                        z4 = false;
                    }
                    av3Var3 = av3Var4;
                    xu3Var = xu3Var2;
                    z2 = false;
                    LoadingTextButtonKt.m22747LoadingTextButton0nDMI0(resendLabel, str, function0, null, z3, z4, null, 0L, 0L, gp0Var, i3 & 896, 456);
                    gp0Var.m11854q(false);
                } else {
                    av3Var3 = av3Var5;
                    xu3Var = xu3Var2;
                    z2 = false;
                    gp0Var.m11831e0(1180956525);
                    gp0Var.m11854q(false);
                }
                Integer statusTextRes = getStatusTextRes(otpResendUi);
                if (statusTextRes == null) {
                    gp0Var.m11831e0(1180999800);
                    gp0Var.m11854q(z2);
                    function02 = function0;
                } else {
                    gp0Var.m11831e0(1180999801);
                    String m20884w2 = xe4.m20884w(gp0Var, statusTextRes.intValue());
                    c86 defaultTextStyle = TypeKt.getDefaultTextStyle();
                    long neutral500 = ColorKt.getNeutral500();
                    av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), DpSize.INSTANCE.m22715getSmallD9Ej5fM(), 0.0f, 2);
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == xo0.f42596a) {
                        m11815Q = new r74(20);
                        gp0Var.m11851o0(m11815Q);
                    }
                    function02 = function0;
                    h76.m12055d(m20884w2, lg5.m16097c(m18209S, z2, (Function1) m11815Q), neutral500, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, defaultTextStyle, gp0Var, 0, 0, 130040);
                    gp0Var = gp0Var;
                    gp0Var.m11854q(z2);
                }
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2394g6 c2394g6 = new C2394g6(4);
                c2394g6.f18808A = otpResendUi;
                c2394g6.f18812i = z;
                c2394g6.f18809B = function02;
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
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendContent$lambda$0$0$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1529i(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendContent$lambda$1(OtpResendUi otpResendUi, boolean z, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        OtpResendContent(otpResendUi, z, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OtpResendControl(Flow<OtpResendUi> flow, Function0<OtpResendUi> function0, boolean z, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        Flow<OtpResendUi> flow2;
        gp0 gp0Var;
        t05 m11860u;
        flow.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1817273611);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var2.m11832f(flow) : gp0Var2.m11836h(flow) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i3;
            boolean z2 = false;
            if (gp0Var2.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
                flow2 = flow;
                gp0Var = gp0Var2;
                gp0Var.m11820Y();
            } else {
                av3 av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                int i6 = i4 & 14;
                if (i6 == 4 || ((i4 & 8) != 0 && gp0Var2.m11832f(flow))) {
                    z2 = true;
                }
                Object m11815Q = gp0Var2.m11815Q();
                if (z2 || m11815Q == xo0.f42596a) {
                    m11815Q = (OtpResendUi) function0.invoke();
                    gp0Var2.m11851o0(m11815Q);
                }
                int i7 = OtpResendUi.$stable;
                int i8 = i6 | (i7 << 3);
                flow2 = flow;
                OtpResendUi OtpResendControl$lambda$1 = OtpResendControl$lambda$1(AbstractC0498a.m1664a(flow, (OtpResendUi) m11815Q, ((ec3) gp0Var2.m11840j(oh3.f33445a)).getLifecycle(), Lifecycle.State.f5617v, EmptyCoroutineContext.f27357d, gp0Var2, (i8 & 57344) | (i8 & 14) | (((i8 >> 3) & 8) << 3) | (i8 & 112) | (i8 & 7168)));
                int i9 = i4 >> 3;
                av3Var2 = av3Var3;
                OtpResendContent(OtpResendControl$lambda$1, z, function02, av3Var2, gp0Var2, (i9 & 7168) | (i9 & 112) | i7 | (i9 & 896), 0);
                gp0Var = gp0Var2;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                z50 z50Var = new z50(4);
                z50Var.f44060L = flow2;
                z50Var.f44064v = function0;
                z50Var.f44063i = z;
                z50Var.f44065w = function02;
                z50Var.f44062e = av3Var2;
                z50Var.f44058A = i;
                z50Var.f44059B = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = z50Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        i4 = i3;
        boolean z22 = false;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final OtpResendUi OtpResendControl$lambda$1(zt5 zt5Var) {
        return (OtpResendUi) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendControl$lambda$2(Flow flow, Function0 function0, boolean z, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        OtpResendControl(flow, function0, z, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void OtpResendEntryPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1798625455);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = EntryPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(12);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(13);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendEntryPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendEntryPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendFailedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1068426380);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = FailedPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(13);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(14);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendFailedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendFailedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendLimitReachedMaxFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1350582117);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = LimitReachedPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(9);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(10);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendLimitReachedMaxFontPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendLimitReachedMaxFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendLimitReachedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(371608678);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = LimitReachedPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(14);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(15);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendLimitReachedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendLimitReachedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendRateLimitedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(187011449);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = RateLimitedPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(2);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(7);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendRateLimitedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendRateLimitedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSendingDarkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-74581553);
        int i2 = 4;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SendingPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSendingDarkPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSendingDarkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSendingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1569410105);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SendingPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(8);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(9);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSendingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSendingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSentDarkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2123083267);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SentPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(10);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(11);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSentDarkPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSentDarkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSentLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-884402095);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SentPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(7);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(8);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSentLargeFontPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSentLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSentPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1255205735);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SentPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(11);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(12);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSentPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSentPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendSignInAgainPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1611161699);
        int i2 = 3;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = SignInAgainPreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, false, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendSignInAgainPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendSignInAgainPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OtpResendVerifyingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1688483624);
        int i2 = 6;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OtpResendUi otpResendUi = AvailablePreview;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OtpResendContent(otpResendUi, true, (Function0) m11815Q, null, gp0Var, OtpResendUi.$stable | 432, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpResendVerifyingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OtpResendVerifyingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final boolean getShowsButton(OtpResendUi otpResendUi) {
        if (otpResendUi.getStatus() != OtpResendStatus.SignInAgain) {
            return otpResendUi.getSendsRemaining() > 0 || otpResendUi.getStatus() == OtpResendStatus.Sending;
        }
        return false;
    }

    private static final Integer getStatusTextRes(OtpResendUi otpResendUi) {
        switch (WhenMappings.$EnumSwitchMapping$0[otpResendUi.getStatus().ordinal()]) {
            case 1:
                return Integer.valueOf(C1966R.string.auth_otp_resend_sign_in_again);
            case 2:
                return Integer.valueOf(otpResendUi.getSendsRemaining() == 0 ? C1966R.string.auth_otp_resend_limit_reached : C1966R.string.auth_otp_resend_sent);
            case 3:
                return Integer.valueOf(C1966R.string.auth_otp_resend_rate_limited);
            case 4:
                return Integer.valueOf(C1966R.string.auth_otp_resend_failed);
            default:
                ra0.m18540d();
            case 5:
            case 6:
                return null;
        }
    }

    private static final String resendLabel(int i, yo0 yo0Var, int i2) {
        if (i <= 0) {
            gp0 gp0Var = (gp0) yo0Var;
            gp0Var.m11831e0(1447990660);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.auth_otp_resend);
            gp0Var.m11854q(false);
            return m20884w;
        }
        if (i < 60) {
            gp0 gp0Var2 = (gp0) yo0Var;
            gp0Var2.m11831e0(1447993722);
            String m20880s = xe4.m20880s(C1966R.plurals.auth_otp_resend_in_seconds, i, new Object[]{Integer.valueOf(i)}, gp0Var2);
            gp0Var2.m11854q(false);
            return m20880s;
        }
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11831e0(1938241203);
        int i3 = (i + 59) / 60;
        String m20880s2 = xe4.m20880s(C1966R.plurals.auth_otp_resend_in_minutes, i3, new Object[]{Integer.valueOf(i3)}, gp0Var3);
        gp0Var3.m11854q(false);
        return m20880s2;
    }
}
