
// ===== FILE: com/wispr/auth/session/AppsFlyerIdentitySync$deliver$1.java =====
package com.wispr.auth.session;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.AppsFlyerIdentitySync", m19201f = "AppsFlyerIdentitySync.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE, LanguageOuterClass.Language.LANGUAGE_PUNJABI_VALUE, LanguageOuterClass.Language.LANGUAGE_SHONA_VALUE, LanguageOuterClass.Language.LANGUAGE_SOMALI_VALUE, LanguageOuterClass.Language.LANGUAGE_SINDHI_VALUE, LanguageOuterClass.Language.LANGUAGE_LAO_VALUE, LanguageOuterClass.Language.LANGUAGE_TIBETAN_VALUE, LanguageOuterClass.Language.LANGUAGE_LINGALA_VALUE, LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE, 112, 118, 124}, m19203m = "deliver", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppsFlyerIdentitySync$deliver$1 extends ContinuationImpl {

    /* renamed from: A */
    long f11987A;

    /* renamed from: B */
    long f11988B;

    /* renamed from: L */
    long f11989L;

    /* renamed from: M */
    /* synthetic */ Object f11990M;

    /* renamed from: N */
    final /* synthetic */ AppsFlyerIdentitySync f11991N;

    /* renamed from: O */
    int f11992O;

    /* renamed from: d */
    Object f11993d;

    /* renamed from: e */
    Object f11994e;

    /* renamed from: i */
    Object f11995i;

    /* renamed from: v */
    Object f11996v;

    /* renamed from: w */
    Object f11997w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerIdentitySync$deliver$1(AppsFlyerIdentitySync appsFlyerIdentitySync, nv0<? super AppsFlyerIdentitySync$deliver$1> nv0Var) {
        super(nv0Var);
        this.f11991N = appsFlyerIdentitySync;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5330k;
        this.f11990M = obj;
        this.f11992O |= Integer.MIN_VALUE;
        m5330k = this.f11991N.m5330k(null, 0L, this);
        return m5330k;
    }
}

// ===== FILE: com/wispr/auth/session/AppsFlyerIdentitySync$deliver$appsFlyerId$1.java =====
package com.wispr.auth.session;

import flow_api.p014v1.LanguageOuterClass;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.AppsFlyerIdentitySync$deliver$appsFlyerId$1", m19201f = "AppsFlyerIdentitySync.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SHONA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppsFlyerIdentitySync$deliver$appsFlyerId$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

    /* renamed from: d */
    int f11998d;

    /* renamed from: e */
    final /* synthetic */ AppsFlyerIdentitySync f11999e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerIdentitySync$deliver$appsFlyerId$1(AppsFlyerIdentitySync appsFlyerIdentitySync, nv0<? super AppsFlyerIdentitySync$deliver$appsFlyerId$1> nv0Var) {
        super(2, nv0Var);
        this.f11999e = appsFlyerIdentitySync;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppsFlyerIdentitySync$deliver$appsFlyerId$1(this.f11999e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((AppsFlyerIdentitySync$deliver$appsFlyerId$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f11998d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        function1 = this.f11999e.readAppsFlyerId;
        this.f11998d = 1;
        Object invoke = function1.invoke(this);
        return invoke == coroutineSingletons ? coroutineSingletons : invoke;
    }
}

// ===== FILE: com/wispr/auth/session/AppsFlyerIdentitySync$deliver$response$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.AppsFlyerIdentitySync;
import flow_api.p014v1.LanguageOuterClass;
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
import p000.u52;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.AppsFlyerIdentitySync$deliver$response$1", m19201f = "AppsFlyerIdentitySync.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppsFlyerIdentitySync$deliver$response$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AppsFlyerIdentitySync.C1734b>, Object> {

    /* renamed from: d */
    int f12000d;

    /* renamed from: e */
    final /* synthetic */ AppsFlyerIdentitySync f12001e;

    /* renamed from: i */
    final /* synthetic */ String f12002i;

    /* renamed from: v */
    final /* synthetic */ String f12003v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerIdentitySync$deliver$response$1(AppsFlyerIdentitySync appsFlyerIdentitySync, String str, String str2, nv0<? super AppsFlyerIdentitySync$deliver$response$1> nv0Var) {
        super(2, nv0Var);
        this.f12001e = appsFlyerIdentitySync;
        this.f12002i = str;
        this.f12003v = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppsFlyerIdentitySync$deliver$response$1(this.f12001e, this.f12002i, this.f12003v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super AppsFlyerIdentitySync.C1734b> nv0Var) {
        return ((AppsFlyerIdentitySync$deliver$response$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u52 u52Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12000d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        u52Var = this.f12001e.save;
        String str = this.f12002i;
        String str2 = this.f12003v;
        this.f12000d = 1;
        Object invoke = u52Var.invoke(str, str2, this);
        return invoke == coroutineSingletons ? coroutineSingletons : invoke;
    }
}

// ===== FILE: com/wispr/auth/session/AppsFlyerIdentitySync$sync$job$1$1.java =====
package com.wispr.auth.session;

import flow_api.p014v1.LanguageOuterClass;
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
@sz0(m19200c = "com.wispr.auth.session.AppsFlyerIdentitySync$sync$job$1$1", m19201f = "AppsFlyerIdentitySync.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_KANNADA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppsFlyerIdentitySync$sync$job$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12004d;

    /* renamed from: e */
    final /* synthetic */ AppsFlyerIdentitySync f12005e;

    /* renamed from: i */
    final /* synthetic */ String f12006i;

    /* renamed from: v */
    final /* synthetic */ long f12007v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsFlyerIdentitySync$sync$job$1$1(AppsFlyerIdentitySync appsFlyerIdentitySync, String str, long j, nv0<? super AppsFlyerIdentitySync$sync$job$1$1> nv0Var) {
        super(2, nv0Var);
        this.f12005e = appsFlyerIdentitySync;
        this.f12006i = str;
        this.f12007v = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppsFlyerIdentitySync$sync$job$1$1(this.f12005e, this.f12006i, this.f12007v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppsFlyerIdentitySync$sync$job$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        long j;
        Object m5330k;
        Object obj3;
        long j2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12004d;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AppsFlyerIdentitySync appsFlyerIdentitySync = this.f12005e;
                String str = this.f12006i;
                long j3 = this.f12007v;
                this.f12004d = 1;
                m5330k = appsFlyerIdentitySync.m5330k(str, j3, this);
                if (m5330k == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            obj3 = this.f12005e.lock;
            AppsFlyerIdentitySync appsFlyerIdentitySync2 = this.f12005e;
            long j4 = this.f12007v;
            synchronized (obj3) {
                j2 = appsFlyerIdentitySync2.generation;
                if (j2 == j4) {
                    appsFlyerIdentitySync2.activeJob = null;
                }
            }
            return Unit.f27308a;
        } catch (Throwable th) {
            obj2 = this.f12005e.lock;
            AppsFlyerIdentitySync appsFlyerIdentitySync3 = this.f12005e;
            long j5 = this.f12007v;
            synchronized (obj2) {
                j = appsFlyerIdentitySync3.generation;
                if (j == j5) {
                    appsFlyerIdentitySync3.activeJob = null;
                }
                throw th;
            }
        }
    }
}

// ===== FILE: com/wispr/auth/session/AppsFlyerIdentitySync.java =====
package com.wispr.auth.session;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ny4;
import p000.ra0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 =2\u00020\u0001:\u0002&$BÛ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u001e\u0010\t\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012$\u0010\u000b\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0012(\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R,\u0010\t\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R2\u0010\u000b\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R6\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R6\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010'R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010)R\u0014\u00102\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00103R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00108R\u0018\u0010:\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00103R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105¨\u0006>"}, m14736d2 = {"Lcom/wispr/auth/session/AppsFlyerIdentitySync;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "currentUserId", "Lkotlin/Function1;", "Lnv0;", "readAppsFlyerId", "Lkotlin/Function2;", "readConfirmedId", "Lkotlin/Function3;", "", "writeConfirmedId", "Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "save", "", "nowMs", "Lcom/wispr/auth/AuthSignalTelemetry$AppsFlyerIdentityOutcome;", "emit", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lu52;Lu52;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "userId", "runGeneration", "k", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "", "l", "appsFlyerId", "i", "(Ljava/lang/String;JLjava/lang/String;)Z", "j", "(J)V", "m", "()V", "a", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Lkotlin/jvm/functions/Function2;", "e", "Lu52;", "f", "g", "h", "Ljava/lang/Object;", "lock", "Ljava/lang/String;", "owner", "J", "generation", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "activeJob", "confirmedId", "n", "nextBatchAtMs", "o", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppsFlyerIdentitySync {

    /* renamed from: p */
    public static final long f11963p = 15000;

    /* renamed from: q */
    public static final long f11964q = 300000;

    /* renamed from: r */
    private static final int f11965r = 64;

    /* renamed from: s */
    private static final int f11966s = 204;

    /* renamed from: t */
    private static final int f11967t = 408;

    /* renamed from: u */
    private static final int f11968u = 409;

    /* renamed from: v */
    private static final int f11969v = 429;

    /* renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    private final Function0<String> currentUserId;

    /* renamed from: c, reason: from kotlin metadata */
    private final Function1<nv0<? super String>, Object> readAppsFlyerId;

    /* renamed from: d, reason: from kotlin metadata */
    private final Function2<String, nv0<? super String>, Object> readConfirmedId;

    /* renamed from: e, reason: from kotlin metadata */
    private final u52 writeConfirmedId;

    /* renamed from: f, reason: from kotlin metadata */
    private final u52 save;

    /* renamed from: g, reason: from kotlin metadata */
    private final Function0<Long> nowMs;

    /* renamed from: h, reason: from kotlin metadata */
    private final Function1<AuthSignalTelemetry.AppsFlyerIdentityOutcome, Unit> emit;

    /* renamed from: i, reason: from kotlin metadata */
    private final Object lock;

    /* renamed from: j, reason: from kotlin metadata */
    private String owner;

    /* renamed from: k, reason: from kotlin metadata */
    private long generation;

    /* renamed from: l, reason: from kotlin metadata */
    private Job activeJob;

    /* renamed from: m, reason: from kotlin metadata */
    private String confirmedId;

    /* renamed from: n, reason: from kotlin metadata */
    private long nextBatchAtMs;

    /* renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: w */
    private static final List<Long> f11970w = C3246b.m14801j(0L, 2000L, 5000L, 15000L, 60000L, 60000L);

    /* JADX WARN: Multi-variable type inference failed */
    public AppsFlyerIdentitySync(CoroutineScope coroutineScope, Function0<String> function0, Function1<? super nv0<? super String>, ? extends Object> function1, Function2<? super String, ? super nv0<? super String>, ? extends Object> function2, u52 u52Var, u52 u52Var2, Function0<Long> function02, Function1<? super AuthSignalTelemetry.AppsFlyerIdentityOutcome, Unit> function12) {
        coroutineScope.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        u52Var.getClass();
        u52Var2.getClass();
        function02.getClass();
        function12.getClass();
        this.scope = coroutineScope;
        this.currentUserId = function0;
        this.readAppsFlyerId = function1;
        this.readConfirmedId = function2;
        this.writeConfirmedId = u52Var;
        this.save = u52Var2;
        this.nowMs = function02;
        this.emit = function12;
        this.lock = new Object();
    }

    /* renamed from: i */
    private final boolean m5328i(String userId, long runGeneration, String appsFlyerId) {
        boolean z;
        synchronized (this.lock) {
            try {
                z = this.generation == runGeneration && Intrinsics.m14858c(this.currentUserId.invoke(), userId);
                if (z) {
                    this.confirmedId = appsFlyerId;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* renamed from: j */
    private final void m5329j(long runGeneration) {
        synchronized (this.lock) {
            if (this.generation == runGeneration) {
                this.nextBatchAtMs = ((Number) this.nowMs.invoke()).longValue() + 300000;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(7:89|90|91|92|93|94|(7:96|97|98|99|100|101|(3:103|27|(6:(2:148|(2:160|(2:163|(2:166|(2:169|(2:172|(2:177|178)(1:176))(1:171))(1:168))(1:165))(1:162))(2:150|(2:152|153)(2:154|155)))(1:32)|(1:147)(1:36)|37|38|39|(0)(0))(2:29|30)))) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0304, code lost:
    
        r6 = r13;
        r9 = r14;
        r13 = r11;
        r11 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x037c, code lost:
    
        if (r1.invoke(r15, r5, r2) == r3) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x039c, code lost:
    
        if (r1 != r3) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01d1, code lost:
    
        if (r1 != r3) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0333 -> B:27:0x033b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x023f -> B:39:0x018c). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5330k(String str, long j, nv0<? super Unit> nv0Var) {
        AppsFlyerIdentitySync$deliver$1 appsFlyerIdentitySync$deliver$1;
        Object obj;
        long j2;
        Iterator<Long> it;
        long j3;
        String str2;
        long j4;
        long j5;
        String str3;
        String str4;
        String str5;
        String str6;
        Iterator<Long> it2;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        Iterator<Long> it3;
        String str7;
        String str8;
        String str9;
        Iterator<Long> it4;
        String str10;
        String str11;
        Iterator<Long> it5;
        long j11;
        long j12;
        String str12;
        C1734b c1734b;
        C1734b c1734b2;
        Object m5331l;
        long j13;
        long j14;
        String str13;
        long j15;
        Object m5331l2;
        String str14;
        String str15;
        Object m5331l3;
        long j16;
        long j17;
        long j18;
        String str16;
        Long m5338e;
        try {
            if (nv0Var instanceof AppsFlyerIdentitySync$deliver$1) {
                appsFlyerIdentitySync$deliver$1 = (AppsFlyerIdentitySync$deliver$1) nv0Var;
                int i = appsFlyerIdentitySync$deliver$1.f11992O;
                if ((i & Integer.MIN_VALUE) != 0) {
                    appsFlyerIdentitySync$deliver$1.f11992O = i - Integer.MIN_VALUE;
                    obj = appsFlyerIdentitySync$deliver$1.f11990M;
                    Object obj2 = CoroutineSingletons.f27361d;
                    int i2 = 2;
                    Long l = null;
                    Object[] objArr = 0;
                    switch (appsFlyerIdentitySync$deliver$1.f11992O) {
                        case 0:
                            AbstractC3244b.m14748b(obj);
                            j2 = j;
                            it = f11970w.iterator();
                            j3 = 0;
                            str2 = str;
                            if (!it.hasNext()) {
                                this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11469Q);
                                m5329j(j2);
                                return Unit.f27308a;
                            }
                            long longValue = it.next().longValue();
                            long max = Math.max(longValue, j3);
                            appsFlyerIdentitySync$deliver$1.f11993d = str2;
                            appsFlyerIdentitySync$deliver$1.f11994e = it;
                            appsFlyerIdentitySync$deliver$1.f11995i = null;
                            appsFlyerIdentitySync$deliver$1.f11996v = null;
                            appsFlyerIdentitySync$deliver$1.f11997w = null;
                            appsFlyerIdentitySync$deliver$1.f11987A = j2;
                            appsFlyerIdentitySync$deliver$1.f11988B = j3;
                            appsFlyerIdentitySync$deliver$1.f11989L = longValue;
                            appsFlyerIdentitySync$deliver$1.f11992O = 1;
                            if (DelayKt.m15300b(max, appsFlyerIdentitySync$deliver$1) != obj2) {
                                j5 = j2;
                                j4 = longValue;
                                str3 = str2;
                                appsFlyerIdentitySync$deliver$1.f11993d = str3;
                                appsFlyerIdentitySync$deliver$1.f11994e = it;
                                appsFlyerIdentitySync$deliver$1.f11987A = j5;
                                appsFlyerIdentitySync$deliver$1.f11988B = j3;
                                appsFlyerIdentitySync$deliver$1.f11989L = j4;
                                appsFlyerIdentitySync$deliver$1.f11992O = i2;
                                obj = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                                break;
                            }
                            return obj2;
                        case 1:
                            j4 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j3 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j5 = appsFlyerIdentitySync$deliver$1.f11987A;
                            it = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str3 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            appsFlyerIdentitySync$deliver$1.f11993d = str3;
                            appsFlyerIdentitySync$deliver$1.f11994e = it;
                            appsFlyerIdentitySync$deliver$1.f11987A = j5;
                            appsFlyerIdentitySync$deliver$1.f11988B = j3;
                            appsFlyerIdentitySync$deliver$1.f11989L = j4;
                            appsFlyerIdentitySync$deliver$1.f11992O = i2;
                            obj = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                            break;
                        case 2:
                            j4 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j3 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j5 = appsFlyerIdentitySync$deliver$1.f11987A;
                            it = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str3 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                return Unit.f27308a;
                            }
                            AppsFlyerIdentitySync$deliver$appsFlyerId$1 appsFlyerIdentitySync$deliver$appsFlyerId$1 = new AppsFlyerIdentitySync$deliver$appsFlyerId$1(this, null);
                            appsFlyerIdentitySync$deliver$1.f11993d = str3;
                            appsFlyerIdentitySync$deliver$1.f11994e = it;
                            appsFlyerIdentitySync$deliver$1.f11987A = j5;
                            appsFlyerIdentitySync$deliver$1.f11988B = j3;
                            appsFlyerIdentitySync$deliver$1.f11989L = j4;
                            appsFlyerIdentitySync$deliver$1.f11992O = 3;
                            obj = TimeoutKt.m15382b(15000L, appsFlyerIdentitySync$deliver$appsFlyerId$1, appsFlyerIdentitySync$deliver$1);
                            if (obj == obj2) {
                                return obj2;
                            }
                            str14 = (String) obj;
                            if (str14 != null || (str15 = StringsKt.m15189h0(str14).toString()) == null || str15.length() <= 0) {
                                str15 = null;
                            }
                            appsFlyerIdentitySync$deliver$1.f11993d = str3;
                            appsFlyerIdentitySync$deliver$1.f11994e = it;
                            appsFlyerIdentitySync$deliver$1.f11995i = str15;
                            appsFlyerIdentitySync$deliver$1.f11987A = j5;
                            appsFlyerIdentitySync$deliver$1.f11988B = j3;
                            appsFlyerIdentitySync$deliver$1.f11989L = j4;
                            appsFlyerIdentitySync$deliver$1.f11992O = 6;
                            m5331l3 = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                            if (m5331l3 != obj2) {
                                Iterator<Long> it6 = it;
                                str6 = str15;
                                obj = m5331l3;
                                j6 = j3;
                                j7 = j4;
                                j2 = j5;
                                it2 = it6;
                                if (!((Boolean) obj).booleanValue()) {
                                    return Unit.f27308a;
                                }
                                if (str6 == null) {
                                    this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11472i);
                                    it = it2;
                                    str2 = str3;
                                    j3 = j6;
                                    if (!it.hasNext()) {
                                    }
                                } else {
                                    if (str6.length() > 64) {
                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11474w);
                                        m5329j(j2);
                                        return Unit.f27308a;
                                    }
                                    try {
                                    } catch (Exception unused) {
                                        String str17 = str3;
                                        it3 = it2;
                                        j10 = j2;
                                        j8 = j7;
                                        j9 = j6;
                                        str7 = str17;
                                        str12 = str6;
                                        str8 = null;
                                        appsFlyerIdentitySync$deliver$1.f11993d = str7;
                                        appsFlyerIdentitySync$deliver$1.f11994e = it3;
                                        appsFlyerIdentitySync$deliver$1.f11995i = str12;
                                        appsFlyerIdentitySync$deliver$1.f11996v = str8;
                                        appsFlyerIdentitySync$deliver$1.f11987A = j10;
                                        appsFlyerIdentitySync$deliver$1.f11988B = j9;
                                        appsFlyerIdentitySync$deliver$1.f11989L = j8;
                                        appsFlyerIdentitySync$deliver$1.f11992O = 8;
                                        m5331l2 = m5331l(str7, j10, appsFlyerIdentitySync$deliver$1);
                                        if (m5331l2 != obj2) {
                                        }
                                        return obj2;
                                    }
                                    Function2<String, nv0<? super String>, Object> function2 = this.readConfirmedId;
                                    appsFlyerIdentitySync$deliver$1.f11993d = str3;
                                    appsFlyerIdentitySync$deliver$1.f11994e = it2;
                                    appsFlyerIdentitySync$deliver$1.f11995i = str6;
                                    appsFlyerIdentitySync$deliver$1.f11987A = j2;
                                    appsFlyerIdentitySync$deliver$1.f11988B = j6;
                                    appsFlyerIdentitySync$deliver$1.f11989L = j7;
                                    appsFlyerIdentitySync$deliver$1.f11992O = 7;
                                    obj = function2.invoke(str3, appsFlyerIdentitySync$deliver$1);
                                    if (obj != obj2) {
                                        String str18 = str3;
                                        it3 = it2;
                                        j10 = j2;
                                        j8 = j7;
                                        j9 = j6;
                                        str7 = str18;
                                        String str19 = str6;
                                        str8 = (String) obj;
                                        str12 = str19;
                                        appsFlyerIdentitySync$deliver$1.f11993d = str7;
                                        appsFlyerIdentitySync$deliver$1.f11994e = it3;
                                        appsFlyerIdentitySync$deliver$1.f11995i = str12;
                                        appsFlyerIdentitySync$deliver$1.f11996v = str8;
                                        appsFlyerIdentitySync$deliver$1.f11987A = j10;
                                        appsFlyerIdentitySync$deliver$1.f11988B = j9;
                                        appsFlyerIdentitySync$deliver$1.f11989L = j8;
                                        appsFlyerIdentitySync$deliver$1.f11992O = 8;
                                        m5331l2 = m5331l(str7, j10, appsFlyerIdentitySync$deliver$1);
                                        if (m5331l2 != obj2) {
                                            Iterator<Long> it7 = it3;
                                            str9 = str12;
                                            obj = m5331l2;
                                            str10 = str7;
                                            it4 = it7;
                                            if (!((Boolean) obj).booleanValue()) {
                                                return Unit.f27308a;
                                            }
                                            if (Intrinsics.m14858c(str8, str9)) {
                                                m5328i(str10, j10, str9);
                                                return Unit.f27308a;
                                            }
                                            this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11462A);
                                            try {
                                            } catch (Exception unused2) {
                                                j15 = j9;
                                                break;
                                            }
                                            AppsFlyerIdentitySync$deliver$response$1 appsFlyerIdentitySync$deliver$response$1 = new AppsFlyerIdentitySync$deliver$response$1(this, str10, str9, null);
                                            appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                            appsFlyerIdentitySync$deliver$1.f11994e = it4;
                                            appsFlyerIdentitySync$deliver$1.f11995i = str9;
                                            appsFlyerIdentitySync$deliver$1.f11996v = null;
                                            appsFlyerIdentitySync$deliver$1.f11987A = j10;
                                            appsFlyerIdentitySync$deliver$1.f11988B = j9;
                                            appsFlyerIdentitySync$deliver$1.f11989L = j8;
                                            appsFlyerIdentitySync$deliver$1.f11992O = 9;
                                            j15 = j9;
                                            obj = TimeoutKt.m15383c(15000L, appsFlyerIdentitySync$deliver$response$1, appsFlyerIdentitySync$deliver$1);
                                            if (obj != obj2) {
                                                str11 = str9;
                                                it5 = it4;
                                                j11 = j10;
                                                j12 = j15;
                                                try {
                                                } catch (Exception unused3) {
                                                    c1734b = new C1734b(0, l, 2, objArr == true ? 1 : 0);
                                                    long j19 = j8;
                                                    c1734b2 = c1734b;
                                                    String str20 = str11;
                                                    appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                                    appsFlyerIdentitySync$deliver$1.f11994e = it5;
                                                    appsFlyerIdentitySync$deliver$1.f11995i = str20;
                                                    appsFlyerIdentitySync$deliver$1.f11996v = null;
                                                    appsFlyerIdentitySync$deliver$1.f11997w = c1734b2;
                                                    appsFlyerIdentitySync$deliver$1.f11987A = j11;
                                                    appsFlyerIdentitySync$deliver$1.f11988B = j12;
                                                    appsFlyerIdentitySync$deliver$1.f11989L = j19;
                                                    appsFlyerIdentitySync$deliver$1.f11992O = 10;
                                                    m5331l = m5331l(str10, j11, appsFlyerIdentitySync$deliver$1);
                                                    if (m5331l != obj2) {
                                                    }
                                                    return obj2;
                                                }
                                                c1734b = (C1734b) obj;
                                                long j192 = j8;
                                                c1734b2 = c1734b;
                                                String str202 = str11;
                                                appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                                appsFlyerIdentitySync$deliver$1.f11994e = it5;
                                                appsFlyerIdentitySync$deliver$1.f11995i = str202;
                                                appsFlyerIdentitySync$deliver$1.f11996v = null;
                                                appsFlyerIdentitySync$deliver$1.f11997w = c1734b2;
                                                appsFlyerIdentitySync$deliver$1.f11987A = j11;
                                                appsFlyerIdentitySync$deliver$1.f11988B = j12;
                                                appsFlyerIdentitySync$deliver$1.f11989L = j192;
                                                appsFlyerIdentitySync$deliver$1.f11992O = 10;
                                                m5331l = m5331l(str10, j11, appsFlyerIdentitySync$deliver$1);
                                                if (m5331l != obj2) {
                                                    it = it5;
                                                    j13 = j12;
                                                    j14 = j192;
                                                    str13 = str202;
                                                    obj = m5331l;
                                                    if (!((Boolean) obj).booleanValue()) {
                                                        return Unit.f27308a;
                                                    }
                                                    if (c1734b2 == null) {
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11464L);
                                                    } else if (c1734b2.m5339f() == 204) {
                                                        if (!m5328i(str10, j11, str13)) {
                                                            return Unit.f27308a;
                                                        }
                                                        try {
                                                            u52 u52Var = this.writeConfirmedId;
                                                            appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                                            appsFlyerIdentitySync$deliver$1.f11994e = null;
                                                            appsFlyerIdentitySync$deliver$1.f11995i = null;
                                                            appsFlyerIdentitySync$deliver$1.f11996v = null;
                                                            appsFlyerIdentitySync$deliver$1.f11997w = null;
                                                            appsFlyerIdentitySync$deliver$1.f11987A = j11;
                                                            appsFlyerIdentitySync$deliver$1.f11988B = j13;
                                                            appsFlyerIdentitySync$deliver$1.f11989L = j14;
                                                            appsFlyerIdentitySync$deliver$1.f11992O = 11;
                                                            break;
                                                        } catch (Exception unused4) {
                                                            break;
                                                        }
                                                    } else if (c1734b2.m5339f() == 0) {
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11465M);
                                                    } else if (c1734b2.m5339f() == f11967t) {
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11464L);
                                                    } else if (c1734b2.m5339f() == f11968u) {
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11468P);
                                                    } else if (c1734b2.m5339f() != f11969v) {
                                                        int m5339f = c1734b2.m5339f();
                                                        if (500 > m5339f || m5339f >= 600) {
                                                            this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11468P);
                                                            m5329j(j11);
                                                            return Unit.f27308a;
                                                        }
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11467O);
                                                    } else {
                                                        this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11466N);
                                                    }
                                                    j3 = (c1734b2 == null || (m5338e = c1734b2.m5338e()) == null) ? 0L : ny4.m17296h(m5338e.longValue(), 0L, 300000L);
                                                    j2 = j11;
                                                    str2 = str10;
                                                    i2 = 2;
                                                    if (!it.hasNext()) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return obj2;
                        case 3:
                            j4 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j3 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j5 = appsFlyerIdentitySync$deliver$1.f11987A;
                            it = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str3 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            try {
                                AbstractC3244b.m14748b(obj);
                            } catch (TimeoutCancellationException unused5) {
                                Iterator<Long> it8 = it;
                                long j20 = j4;
                                long j21 = j3;
                                appsFlyerIdentitySync$deliver$1.f11993d = str3;
                                appsFlyerIdentitySync$deliver$1.f11994e = it8;
                                appsFlyerIdentitySync$deliver$1.f11995i = null;
                                appsFlyerIdentitySync$deliver$1.f11987A = j5;
                                appsFlyerIdentitySync$deliver$1.f11988B = j21;
                                appsFlyerIdentitySync$deliver$1.f11989L = j20;
                                appsFlyerIdentitySync$deliver$1.f11992O = 4;
                                Object m5331l4 = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                                if (m5331l4 != obj2) {
                                    it = it8;
                                    obj = m5331l4;
                                    j3 = j21;
                                    j2 = j5;
                                    str4 = str3;
                                    break;
                                }
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception unused6) {
                                Iterator<Long> it9 = it;
                                long j22 = j4;
                                long j23 = j3;
                                appsFlyerIdentitySync$deliver$1.f11993d = str3;
                                appsFlyerIdentitySync$deliver$1.f11994e = it9;
                                appsFlyerIdentitySync$deliver$1.f11995i = null;
                                appsFlyerIdentitySync$deliver$1.f11987A = j5;
                                appsFlyerIdentitySync$deliver$1.f11988B = j23;
                                appsFlyerIdentitySync$deliver$1.f11989L = j22;
                                appsFlyerIdentitySync$deliver$1.f11992O = 5;
                                Object m5331l5 = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                                if (m5331l5 != obj2) {
                                    it = it9;
                                    obj = m5331l5;
                                    j3 = j23;
                                    j2 = j5;
                                    str5 = str3;
                                    break;
                                }
                            }
                            str14 = (String) obj;
                            if (str14 != null) {
                                break;
                            }
                            str15 = null;
                            appsFlyerIdentitySync$deliver$1.f11993d = str3;
                            appsFlyerIdentitySync$deliver$1.f11994e = it;
                            appsFlyerIdentitySync$deliver$1.f11995i = str15;
                            appsFlyerIdentitySync$deliver$1.f11987A = j5;
                            appsFlyerIdentitySync$deliver$1.f11988B = j3;
                            appsFlyerIdentitySync$deliver$1.f11989L = j4;
                            appsFlyerIdentitySync$deliver$1.f11992O = 6;
                            m5331l3 = m5331l(str3, j5, appsFlyerIdentitySync$deliver$1);
                            if (m5331l3 != obj2) {
                            }
                            return obj2;
                        case 4:
                            long j24 = appsFlyerIdentitySync$deliver$1.f11988B;
                            long j25 = appsFlyerIdentitySync$deliver$1.f11987A;
                            it = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str4 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            j3 = j24;
                            j2 = j25;
                            if (!((Boolean) obj).booleanValue()) {
                                return Unit.f27308a;
                            }
                            this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11473v);
                            str2 = str4;
                            i2 = 2;
                            if (!it.hasNext()) {
                            }
                            break;
                        case 5:
                            long j26 = appsFlyerIdentitySync$deliver$1.f11988B;
                            long j27 = appsFlyerIdentitySync$deliver$1.f11987A;
                            it = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str5 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            j3 = j26;
                            j2 = j27;
                            if (!((Boolean) obj).booleanValue()) {
                                return Unit.f27308a;
                            }
                            this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11473v);
                            str2 = str5;
                            i2 = 2;
                            if (!it.hasNext()) {
                            }
                            break;
                        case 6:
                            long j28 = appsFlyerIdentitySync$deliver$1.f11989L;
                            long j29 = appsFlyerIdentitySync$deliver$1.f11988B;
                            long j30 = appsFlyerIdentitySync$deliver$1.f11987A;
                            str6 = (String) appsFlyerIdentitySync$deliver$1.f11995i;
                            Iterator<Long> it10 = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            String str21 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            it2 = it10;
                            str3 = str21;
                            j6 = j29;
                            j7 = j28;
                            j2 = j30;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            break;
                        case 7:
                            j8 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j9 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j10 = appsFlyerIdentitySync$deliver$1.f11987A;
                            str6 = (String) appsFlyerIdentitySync$deliver$1.f11995i;
                            it3 = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str7 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            try {
                                try {
                                    AbstractC3244b.m14748b(obj);
                                } catch (Exception unused7) {
                                    str12 = str6;
                                    str8 = null;
                                    appsFlyerIdentitySync$deliver$1.f11993d = str7;
                                    appsFlyerIdentitySync$deliver$1.f11994e = it3;
                                    appsFlyerIdentitySync$deliver$1.f11995i = str12;
                                    appsFlyerIdentitySync$deliver$1.f11996v = str8;
                                    appsFlyerIdentitySync$deliver$1.f11987A = j10;
                                    appsFlyerIdentitySync$deliver$1.f11988B = j9;
                                    appsFlyerIdentitySync$deliver$1.f11989L = j8;
                                    appsFlyerIdentitySync$deliver$1.f11992O = 8;
                                    m5331l2 = m5331l(str7, j10, appsFlyerIdentitySync$deliver$1);
                                    if (m5331l2 != obj2) {
                                    }
                                    return obj2;
                                }
                                String str192 = str6;
                                str8 = (String) obj;
                                str12 = str192;
                                appsFlyerIdentitySync$deliver$1.f11993d = str7;
                                appsFlyerIdentitySync$deliver$1.f11994e = it3;
                                appsFlyerIdentitySync$deliver$1.f11995i = str12;
                                appsFlyerIdentitySync$deliver$1.f11996v = str8;
                                appsFlyerIdentitySync$deliver$1.f11987A = j10;
                                appsFlyerIdentitySync$deliver$1.f11988B = j9;
                                appsFlyerIdentitySync$deliver$1.f11989L = j8;
                                appsFlyerIdentitySync$deliver$1.f11992O = 8;
                                m5331l2 = m5331l(str7, j10, appsFlyerIdentitySync$deliver$1);
                                if (m5331l2 != obj2) {
                                }
                                return obj2;
                            } catch (CancellationException e2) {
                                throw e2;
                            }
                        case 8:
                            j8 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j9 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j10 = appsFlyerIdentitySync$deliver$1.f11987A;
                            str8 = (String) appsFlyerIdentitySync$deliver$1.f11996v;
                            str9 = (String) appsFlyerIdentitySync$deliver$1.f11995i;
                            it4 = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            str10 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            break;
                        case 9:
                            j8 = appsFlyerIdentitySync$deliver$1.f11989L;
                            long j31 = appsFlyerIdentitySync$deliver$1.f11988B;
                            long j32 = appsFlyerIdentitySync$deliver$1.f11987A;
                            str11 = (String) appsFlyerIdentitySync$deliver$1.f11995i;
                            Iterator<Long> it11 = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            String str22 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            try {
                                try {
                                    AbstractC3244b.m14748b(obj);
                                    str10 = str22;
                                    it5 = it11;
                                    j11 = j32;
                                    j12 = j31;
                                } catch (Exception unused8) {
                                    str10 = str22;
                                    it5 = it11;
                                    j11 = j32;
                                    j12 = j31;
                                    c1734b = new C1734b(0, l, 2, objArr == true ? 1 : 0);
                                    long j1922 = j8;
                                    c1734b2 = c1734b;
                                    String str2022 = str11;
                                    appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                    appsFlyerIdentitySync$deliver$1.f11994e = it5;
                                    appsFlyerIdentitySync$deliver$1.f11995i = str2022;
                                    appsFlyerIdentitySync$deliver$1.f11996v = null;
                                    appsFlyerIdentitySync$deliver$1.f11997w = c1734b2;
                                    appsFlyerIdentitySync$deliver$1.f11987A = j11;
                                    appsFlyerIdentitySync$deliver$1.f11988B = j12;
                                    appsFlyerIdentitySync$deliver$1.f11989L = j1922;
                                    appsFlyerIdentitySync$deliver$1.f11992O = 10;
                                    m5331l = m5331l(str10, j11, appsFlyerIdentitySync$deliver$1);
                                    if (m5331l != obj2) {
                                    }
                                    return obj2;
                                }
                                c1734b = (C1734b) obj;
                                long j19222 = j8;
                                c1734b2 = c1734b;
                                String str20222 = str11;
                                appsFlyerIdentitySync$deliver$1.f11993d = str10;
                                appsFlyerIdentitySync$deliver$1.f11994e = it5;
                                appsFlyerIdentitySync$deliver$1.f11995i = str20222;
                                appsFlyerIdentitySync$deliver$1.f11996v = null;
                                appsFlyerIdentitySync$deliver$1.f11997w = c1734b2;
                                appsFlyerIdentitySync$deliver$1.f11987A = j11;
                                appsFlyerIdentitySync$deliver$1.f11988B = j12;
                                appsFlyerIdentitySync$deliver$1.f11989L = j19222;
                                appsFlyerIdentitySync$deliver$1.f11992O = 10;
                                m5331l = m5331l(str10, j11, appsFlyerIdentitySync$deliver$1);
                                if (m5331l != obj2) {
                                }
                                return obj2;
                            } catch (CancellationException e3) {
                                throw e3;
                            }
                        case 10:
                            j14 = appsFlyerIdentitySync$deliver$1.f11989L;
                            long j33 = appsFlyerIdentitySync$deliver$1.f11988B;
                            long j34 = appsFlyerIdentitySync$deliver$1.f11987A;
                            c1734b2 = (C1734b) appsFlyerIdentitySync$deliver$1.f11997w;
                            String str23 = (String) appsFlyerIdentitySync$deliver$1.f11995i;
                            Iterator<Long> it12 = (Iterator) appsFlyerIdentitySync$deliver$1.f11994e;
                            String str24 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            AbstractC3244b.m14748b(obj);
                            it = it12;
                            str13 = str23;
                            str10 = str24;
                            j11 = j34;
                            j13 = j33;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            break;
                        case 11:
                            j17 = appsFlyerIdentitySync$deliver$1.f11989L;
                            j16 = appsFlyerIdentitySync$deliver$1.f11988B;
                            j18 = appsFlyerIdentitySync$deliver$1.f11987A;
                            str16 = (String) appsFlyerIdentitySync$deliver$1.f11993d;
                            try {
                                AbstractC3244b.m14748b(obj);
                            } catch (Exception unused9) {
                            }
                            appsFlyerIdentitySync$deliver$1.f11993d = null;
                            appsFlyerIdentitySync$deliver$1.f11994e = null;
                            appsFlyerIdentitySync$deliver$1.f11995i = null;
                            appsFlyerIdentitySync$deliver$1.f11996v = null;
                            appsFlyerIdentitySync$deliver$1.f11997w = null;
                            appsFlyerIdentitySync$deliver$1.f11987A = j18;
                            appsFlyerIdentitySync$deliver$1.f11988B = j16;
                            appsFlyerIdentitySync$deliver$1.f11989L = j17;
                            appsFlyerIdentitySync$deliver$1.f11992O = 12;
                            obj = m5331l(str16, j18, appsFlyerIdentitySync$deliver$1);
                            break;
                        case 12:
                            AbstractC3244b.m14748b(obj);
                            if (((Boolean) obj).booleanValue()) {
                                this.emit.invoke(AuthSignalTelemetry.AppsFlyerIdentityOutcome.f11463B);
                            }
                            return Unit.f27308a;
                        default:
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                }
            }
            switch (appsFlyerIdentitySync$deliver$1.f11992O) {
            }
            j16 = j13;
            j17 = j14;
            j18 = j11;
            str16 = str10;
            appsFlyerIdentitySync$deliver$1.f11993d = null;
            appsFlyerIdentitySync$deliver$1.f11994e = null;
            appsFlyerIdentitySync$deliver$1.f11995i = null;
            appsFlyerIdentitySync$deliver$1.f11996v = null;
            appsFlyerIdentitySync$deliver$1.f11997w = null;
            appsFlyerIdentitySync$deliver$1.f11987A = j18;
            appsFlyerIdentitySync$deliver$1.f11988B = j16;
            appsFlyerIdentitySync$deliver$1.f11989L = j17;
            appsFlyerIdentitySync$deliver$1.f11992O = 12;
            obj = m5331l(str16, j18, appsFlyerIdentitySync$deliver$1);
        } catch (CancellationException e4) {
            throw e4;
        }
        appsFlyerIdentitySync$deliver$1 = new AppsFlyerIdentitySync$deliver$1(this, nv0Var);
        obj = appsFlyerIdentitySync$deliver$1.f11990M;
        Object obj22 = CoroutineSingletons.f27361d;
        int i22 = 2;
        Long l2 = null;
        Object[] objArr2 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final Object m5331l(String str, long j, nv0<? super Boolean> nv0Var) {
        Boolean valueOf;
        JobKt.m15338d(nv0Var.getF28547i());
        synchronized (this.lock) {
            try {
                valueOf = Boolean.valueOf(this.generation == j && Intrinsics.m14858c(this.currentUserId.invoke(), str));
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }

    /* renamed from: m */
    public final void m5332m() {
        synchronized (this.lock) {
            try {
                String str = (String) this.currentUserId.invoke();
                if (!Intrinsics.m14858c(str, this.owner)) {
                    this.generation++;
                    Job job = this.activeJob;
                    if (job != null) {
                        job.mo15328e(null);
                    }
                    this.activeJob = null;
                    this.owner = str;
                    this.confirmedId = null;
                    this.nextBatchAtMs = 0L;
                }
                if (str != null && this.confirmedId == null && this.activeJob == null && ((Number) this.nowMs.invoke()).longValue() >= this.nextBatchAtMs) {
                    Job m15240d = BuildersKt.m15240d(this.scope, null, CoroutineStart.f28581e, new AppsFlyerIdentitySync$sync$job$1$1(this, str, this.generation, null), 1);
                    this.activeJob = m15240d;
                    ((JobSupport) m15240d).start();
                }
            } finally {
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/auth/session/AppsFlyerIdentitySync$a;", "", "<init>", "()V", "", "", "BACKOFF_MS", "Ljava/util/List;", "a", "()Ljava/util/List;", "REQUEST_TIMEOUT_MS", "J", "RETRY_COOLDOWN_MS", "", "MAX_ID_LENGTH", "I", "HTTP_NO_CONTENT", "HTTP_REQUEST_TIMEOUT", "HTTP_CONFLICT", "HTTP_TOO_MANY_REQUESTS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.AppsFlyerIdentitySync$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List<Long> m5333a() {
            return AppsFlyerIdentitySync.f11970w;
        }

        private Companion() {
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "", "", "statusCode", "", "retryAfterMs", "<init>", "(ILjava/lang/Long;)V", "a", "()I", "b", "()Ljava/lang/Long;", "c", "(ILjava/lang/Long;)Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "Ljava/lang/Long;", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.AppsFlyerIdentitySync$b */
    public static final /* data */ class C1734b {

        /* renamed from: a, reason: from kotlin metadata */
        private final int statusCode;

        /* renamed from: b, reason: from kotlin metadata */
        private final Long retryAfterMs;

        public /* synthetic */ C1734b(int i, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : l);
        }

        /* renamed from: d */
        public static /* synthetic */ C1734b m5334d(C1734b c1734b, int i, Long l, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = c1734b.statusCode;
            }
            if ((i2 & 2) != 0) {
                l = c1734b.retryAfterMs;
            }
            return c1734b.m5337c(i, l);
        }

        /* renamed from: a, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        /* renamed from: b, reason: from getter */
        public final Long getRetryAfterMs() {
            return this.retryAfterMs;
        }

        /* renamed from: c */
        public final C1734b m5337c(int statusCode, Long retryAfterMs) {
            return new C1734b(statusCode, retryAfterMs);
        }

        /* renamed from: e */
        public final Long m5338e() {
            return this.retryAfterMs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C1734b)) {
                return false;
            }
            C1734b c1734b = (C1734b) other;
            return this.statusCode == c1734b.statusCode && Intrinsics.m14858c(this.retryAfterMs, c1734b.retryAfterMs);
        }

        /* renamed from: f */
        public final int m5339f() {
            return this.statusCode;
        }

        public int hashCode() {
            int hashCode = Integer.hashCode(this.statusCode) * 31;
            Long l = this.retryAfterMs;
            return hashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "SaveResponse(statusCode=" + this.statusCode + ", retryAfterMs=" + this.retryAfterMs + ")";
        }

        public C1734b(int i, Long l) {
            this.statusCode = i;
            this.retryAfterMs = l;
        }
    }
}

// ===== FILE: com/wispr/auth/session/C1754xe81b8e4c.java =====
package com.wispr.auth.session;

import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.workos.SessionEndReason;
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
import p000.xk6;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/n;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$supabaseBearerForMigrationBlocking$refreshed$1", m19201f = "SessionCoordinator.kt", m19202l = {296}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.auth.session.SessionCoordinator$supabaseBearerForMigrationBlocking$refreshed$1 */
/* loaded from: classes2.dex */
public final class C1754xe81b8e4c extends SuspendLambda implements Function2<CoroutineScope, nv0<? super InterfaceC1730n>, Object> {

    /* renamed from: d */
    int f12434d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12435e;

    /* renamed from: i */
    final /* synthetic */ xk6 f12436i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1754xe81b8e4c(SessionCoordinator sessionCoordinator, xk6 xk6Var, nv0<? super C1754xe81b8e4c> nv0Var) {
        super(2, nv0Var);
        this.f12435e = sessionCoordinator;
        this.f12436i = xk6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new C1754xe81b8e4c(this.f12435e, this.f12436i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super InterfaceC1730n> nv0Var) {
        return ((C1754xe81b8e4c) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5363F1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12434d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SessionCoordinator sessionCoordinator = this.f12435e;
        String str = this.f12436i.f42502a;
        SessionEndReason sessionEndReason = SessionEndReason.f12539w;
        this.f12434d = 1;
        m5363F1 = sessionCoordinator.m5363F1(str, sessionEndReason, this);
        return m5363F1 == coroutineSingletons ? coroutineSingletons : m5363F1;
    }
}

// ===== FILE: com/wispr/auth/session/C1758a.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.AppsFlyerIdentitySync;
import kotlin.Metadata;
import kotlin.Unit;
import p000.n55;
import p000.ny4;
import p000.o55;
import p000.w65;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14736d2 = {"Ln55;", "", "Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "a", "(Ln55;)Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.session.a */
/* loaded from: classes2.dex */
public final class C1758a {
    /* renamed from: a */
    public static final AppsFlyerIdentitySync.C1734b m5574a(n55<Unit> n55Var) {
        n55Var.getClass();
        o55 o55Var = n55Var.f31929a;
        int i = o55Var.f33015v;
        Long m20380a = w65.m20380a(o55Var.f33000A.m20489a("Retry-After"));
        return new AppsFlyerIdentitySync.C1734b(i, m20380a != null ? Long.valueOf(ny4.m17296h(m20380a.longValue(), 0L, 300L) * 1000) : null);
    }
}

// ===== FILE: com/wispr/auth/session/InterfaceC1759b.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/session/b;", "", "a", "c", "b", "Lcom/wispr/auth/session/b$a;", "Lcom/wispr/auth/session/b$b;", "Lcom/wispr/auth/session/b$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.session.b */
/* loaded from: classes2.dex */
public interface InterfaceC1759b {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/b$a;", "Lcom/wispr/auth/session/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.b$a */
    public static final /* data */ class a implements InterfaceC1759b {

        /* renamed from: a */
        public static final a f12507a = new a();

        private a() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1215459004;
        }

        public String toString() {
            return "None";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/session/b$b;", "Lcom/wispr/auth/session/b;", "", "userId", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/session/b$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.b$b */
    public static final /* data */ class b implements InterfaceC1759b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String userId;

        public b(String str) {
            this.userId = str;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5575c(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.userId;
            }
            return bVar.m5577b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* renamed from: b */
        public final b m5577b(String userId) {
            return new b(userId);
        }

        /* renamed from: d */
        public final String m5578d() {
            return this.userId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.userId, ((b) other).userId);
        }

        public int hashCode() {
            String str = this.userId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return db0.m9160j("Of(userId=", this.userId, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/b$c;", "Lcom/wispr/auth/session/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.b$c */
    public static final /* data */ class c implements InterfaceC1759b {

        /* renamed from: a */
        public static final c f12509a = new c();

        private c() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -705518067;
        }

        public String toString() {
            return "Unreadable";
        }
    }
}

// ===== FILE: com/wispr/auth/session/PrimarySessionLedger$runExit$1.java =====
package com.wispr.auth.session;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.PrimarySessionLedger", m19201f = "PrimarySessionLedger.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BASQUE_VALUE}, m19203m = "runExit", m19204v = 2)
/* loaded from: classes2.dex */
public final class PrimarySessionLedger$runExit$1<T> extends ContinuationImpl {

    /* renamed from: d */
    Object f12012d;

    /* renamed from: e */
    Object f12013e;

    /* renamed from: i */
    /* synthetic */ Object f12014i;

    /* renamed from: v */
    final /* synthetic */ PrimarySessionLedger f12015v;

    /* renamed from: w */
    int f12016w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimarySessionLedger$runExit$1(PrimarySessionLedger primarySessionLedger, nv0<? super PrimarySessionLedger$runExit$1> nv0Var) {
        super(nv0Var);
        this.f12015v = primarySessionLedger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12014i = obj;
        this.f12016w |= Integer.MIN_VALUE;
        return this.f12015v.m5347h(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/PrimarySessionLedger.java =====
package com.wispr.auth.session;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u001c\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0013\u0010%\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0013\u0010)\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m14736d2 = {"Lcom/wispr/auth/session/PrimarySessionLedger;", "", "<init>", "()V", "Lcom/wispr/auth/session/PrimarySessionLedger$a;", "expected", "next", "", "b", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;Lcom/wispr/auth/session/PrimarySessionLedger$a;)Z", "e", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;)Lcom/wispr/auth/session/PrimarySessionLedger$a;", "", "a", "", "d", "()I", "T", "Lkotlin/Function0;", "claim", "Lkotlin/Function1;", "Lnv0;", "exit", "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "sinceGeneration", "c", "(I)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "anchor", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "exitGeneration", "exitsInFlight", "f", "()Lcom/wispr/auth/session/PrimarySessionLedger$a;", "current", "", "g", "()Ljava/lang/String;", "userId", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PrimarySessionLedger {

    /* renamed from: a, reason: from kotlin metadata */
    private final AtomicReference<C1735a> anchor = new AtomicReference<>(null);

    /* renamed from: b, reason: from kotlin metadata */
    private final AtomicInteger exitGeneration = new AtomicInteger(0);

    /* renamed from: c, reason: from kotlin metadata */
    private final AtomicInteger exitsInFlight = new AtomicInteger(0);

    @Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/auth/session/PrimarySessionLedger$a;", "", "", "userId", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.PrimarySessionLedger$a */
    public static final class C1735a {

        /* renamed from: a, reason: from kotlin metadata */
        private final String userId;

        public C1735a(String str) {
            str.getClass();
            this.userId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }
    }

    /* renamed from: a */
    public final void m5340a() {
        this.anchor.set(null);
    }

    /* renamed from: b */
    public final boolean m5341b(C1735a expected, C1735a next) {
        return this.anchor.compareAndSet(expected, next);
    }

    /* renamed from: c */
    public final boolean m5342c(int sinceGeneration) {
        return this.exitsInFlight.get() > 0 || this.exitGeneration.get() != sinceGeneration;
    }

    /* renamed from: d */
    public final int m5343d() {
        return this.exitGeneration.get();
    }

    /* renamed from: e */
    public final C1735a m5344e(C1735a next) {
        return this.anchor.getAndSet(next);
    }

    /* renamed from: f */
    public final C1735a m5345f() {
        return this.anchor.get();
    }

    /* renamed from: g */
    public final String m5346g() {
        C1735a c1735a = this.anchor.get();
        if (c1735a != null) {
            return c1735a.getUserId();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object m5347h(Function0<Boolean> function0, Function1<? super nv0<? super T>, ? extends Object> function1, nv0<? super T> nv0Var) {
        PrimarySessionLedger$runExit$1 primarySessionLedger$runExit$1;
        int i;
        try {
            try {
                if (nv0Var instanceof PrimarySessionLedger$runExit$1) {
                    primarySessionLedger$runExit$1 = (PrimarySessionLedger$runExit$1) nv0Var;
                    int i2 = primarySessionLedger$runExit$1.f12016w;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        primarySessionLedger$runExit$1.f12016w = i2 - Integer.MIN_VALUE;
                        Object obj = primarySessionLedger$runExit$1.f12014i;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = primarySessionLedger$runExit$1.f12016w;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            this.exitsInFlight.incrementAndGet();
                            if (!((Boolean) function0.invoke()).booleanValue()) {
                                return null;
                            }
                            this.exitGeneration.incrementAndGet();
                            primarySessionLedger$runExit$1.f12012d = null;
                            primarySessionLedger$runExit$1.f12013e = null;
                            primarySessionLedger$runExit$1.f12016w = 1;
                            obj = function1.invoke(primarySessionLedger$runExit$1);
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
                        return obj;
                    }
                }
                if (i != 0) {
                }
                return obj;
            } finally {
            }
        } finally {
            this.exitsInFlight.decrementAndGet();
        }
        primarySessionLedger$runExit$1 = new PrimarySessionLedger$runExit$1(this, nv0Var);
        Object obj2 = primarySessionLedger$runExit$1.f12014i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = primarySessionLedger$runExit$1.f12016w;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$3$1$emit$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.SessionCoordinator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$3$1", m19201f = "SessionCoordinator.kt", m19202l = {464, 471, 476, 492, 498}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$3$1$emit$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12078A;

    /* renamed from: d */
    Object f12079d;

    /* renamed from: e */
    Object f12080e;

    /* renamed from: i */
    Object f12081i;

    /* renamed from: v */
    /* synthetic */ Object f12082v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator.C17383.AnonymousClass1<T> f12083w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionCoordinator$3$1$emit$1(SessionCoordinator.C17383.AnonymousClass1<? super T> anonymousClass1, nv0<? super SessionCoordinator$3$1$emit$1> nv0Var) {
        super(nv0Var);
        this.f12083w = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12082v = obj;
        this.f12078A |= Integer.MIN_VALUE;
        return this.f12083w.emit(null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$4$1$emit$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.SessionCoordinator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$4$1", m19201f = "SessionCoordinator.kt", m19202l = {525, 528, 529}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$4$1$emit$1 extends ContinuationImpl {

    /* renamed from: d */
    int f12087d;

    /* renamed from: e */
    Object f12088e;

    /* renamed from: i */
    /* synthetic */ Object f12089i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator.C17394.AnonymousClass1<T> f12090v;

    /* renamed from: w */
    int f12091w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionCoordinator$4$1$emit$1(SessionCoordinator.C17394.AnonymousClass1<? super T> anonymousClass1, nv0<? super SessionCoordinator$4$1$emit$1> nv0Var) {
        super(nv0Var);
        this.f12090v = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12089i = obj;
        this.f12091w |= Integer.MIN_VALUE;
        return this.f12090v.m5519a(0, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$accessTokenForRequestBlocking$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.RequestRefreshReason;
import com.wispr.auth.SharedRequestRefresh;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$accessTokenForRequestBlocking$1", m19201f = "SessionCoordinator.kt", m19202l = {252}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$accessTokenForRequestBlocking$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

    /* renamed from: d */
    int f12096d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12097e;

    /* renamed from: i */
    final /* synthetic */ String f12098i;

    /* renamed from: v */
    final /* synthetic */ RequestRefreshReason f12099v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$accessTokenForRequestBlocking$1(SessionCoordinator sessionCoordinator, String str, RequestRefreshReason requestRefreshReason, nv0<? super SessionCoordinator$accessTokenForRequestBlocking$1> nv0Var) {
        super(2, nv0Var);
        this.f12097e = sessionCoordinator;
        this.f12098i = str;
        this.f12099v = requestRefreshReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$accessTokenForRequestBlocking$1(this.f12097e, this.f12098i, this.f12099v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((SessionCoordinator$accessTokenForRequestBlocking$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SharedRequestRefresh sharedRequestRefresh;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12096d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        sharedRequestRefresh = this.f12097e.requestRefresh;
        String str = this.f12098i;
        RequestRefreshReason requestRefreshReason = this.f12099v;
        this.f12096d = 1;
        Object m5193c = sharedRequestRefresh.m5193c(str, requestRefreshReason, this);
        return m5193c == coroutineSingletons ? coroutineSingletons : m5193c;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$actOnPrimaryKillSwitch$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1088, 1091}, m19203m = "actOnPrimaryKillSwitch", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$actOnPrimaryKillSwitch$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12100A;

    /* renamed from: d */
    Object f12101d;

    /* renamed from: e */
    Object f12102e;

    /* renamed from: i */
    boolean f12103i;

    /* renamed from: v */
    /* synthetic */ Object f12104v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12105w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$actOnPrimaryKillSwitch$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$actOnPrimaryKillSwitch$1> nv0Var) {
        super(nv0Var);
        this.f12105w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5475u0;
        this.f12104v = obj;
        this.f12100A |= Integer.MIN_VALUE;
        m5475u0 = this.f12105w.m5475u0(null, this);
        return m5475u0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$adoptBrokeredWorkOsSession$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1786, 1799, 1807, 1809}, m19203m = "adoptBrokeredWorkOsSession", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$adoptBrokeredWorkOsSession$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12106A;

    /* renamed from: B */
    Object f12107B;

    /* renamed from: L */
    Object f12108L;

    /* renamed from: M */
    Object f12109M;

    /* renamed from: N */
    Object f12110N;

    /* renamed from: O */
    Object f12111O;

    /* renamed from: P */
    long f12112P;

    /* renamed from: Q */
    int f12113Q;

    /* renamed from: R */
    /* synthetic */ Object f12114R;

    /* renamed from: S */
    final /* synthetic */ SessionCoordinator f12115S;

    /* renamed from: T */
    int f12116T;

    /* renamed from: d */
    Object f12117d;

    /* renamed from: e */
    Object f12118e;

    /* renamed from: i */
    Object f12119i;

    /* renamed from: v */
    Object f12120v;

    /* renamed from: w */
    Object f12121w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$adoptBrokeredWorkOsSession$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$adoptBrokeredWorkOsSession$1> nv0Var) {
        super(nv0Var);
        this.f12115S = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5481w0;
        this.f12114R = obj;
        this.f12116T |= Integer.MIN_VALUE;
        m5481w0 = this.f12115S.m5481w0(null, null, null, null, null, null, null, this);
        return m5481w0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$adoptBrokeredWorkOsSession$4.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$adoptBrokeredWorkOsSession$4", m19201f = "SessionCoordinator.kt", m19202l = {1811}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$adoptBrokeredWorkOsSession$4 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12122d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$adoptBrokeredWorkOsSession$4(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$adoptBrokeredWorkOsSession$4> nv0Var) {
        super(2, nv0Var);
        this.f12123e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$adoptBrokeredWorkOsSession$4(this.f12123e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$adoptBrokeredWorkOsSession$4) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12122d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12123e;
            this.f12122d = 1;
            if (sessionCoordinator.m5374J1(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$adoptBrokeredWorkOsSession$5.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.PrimarySessionLedger;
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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$adoptBrokeredWorkOsSession$5", m19201f = "SessionCoordinator.kt", m19202l = {1822}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$adoptBrokeredWorkOsSession$5 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12124d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12125e;

    /* renamed from: i */
    final /* synthetic */ PrimarySessionLedger.C1735a f12126i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$adoptBrokeredWorkOsSession$5(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a, nv0<? super SessionCoordinator$adoptBrokeredWorkOsSession$5> nv0Var) {
        super(2, nv0Var);
        this.f12125e = sessionCoordinator;
        this.f12126i = c1735a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$adoptBrokeredWorkOsSession$5(this.f12125e, this.f12126i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$adoptBrokeredWorkOsSession$5) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12124d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            PrimarySessionLedger.C1735a m5345f = this.f12125e.primaryLedger.m5345f();
            PrimarySessionLedger.C1735a c1735a = this.f12126i;
            if (m5345f == c1735a) {
                SessionCoordinator sessionCoordinator = this.f12125e;
                this.f12124d = 1;
                if (sessionCoordinator.m5462p1(c1735a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$anchorRestoredPrimary$3.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$anchorRestoredPrimary$3", m19201f = "SessionCoordinator.kt", m19202l = {1456}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$anchorRestoredPrimary$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12127d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$anchorRestoredPrimary$3(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$anchorRestoredPrimary$3> nv0Var) {
        super(2, nv0Var);
        this.f12128e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$anchorRestoredPrimary$3(this.f12128e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$anchorRestoredPrimary$3) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12127d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12128e;
            this.f12127d = 1;
            if (sessionCoordinator.m5374J1(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$2.java =====
package com.wispr.auth.session;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$2", m19201f = "SessionCoordinator.kt", m19202l = {317}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$appsFlyerIdentitySync$2 extends SuspendLambda implements Function1<nv0<? super String>, Object> {

    /* renamed from: d */
    int f12129d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12130e;

    @Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$2$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$2$1 */
    public static final class C17421 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

        /* renamed from: d */
        int f12131d;

        /* renamed from: e */
        final /* synthetic */ SessionCoordinator f12132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17421(SessionCoordinator sessionCoordinator, nv0<? super C17421> nv0Var) {
            super(2, nv0Var);
            this.f12132e = sessionCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17421(this.f12132e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
            return ((C17421) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context context;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12131d != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
            context = this.f12132e.context;
            return appsFlyerLib.getAppsFlyerUID(context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$appsFlyerIdentitySync$2(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$appsFlyerIdentitySync$2> nv0Var) {
        super(1, nv0Var);
        this.f12130e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$appsFlyerIdentitySync$2(this.f12130e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super String> nv0Var) {
        return ((SessionCoordinator$appsFlyerIdentitySync$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineDispatcher coroutineDispatcher;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12129d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        coroutineDispatcher = this.f12130e.io;
        C17421 c17421 = new C17421(this.f12130e, null);
        this.f12129d = 1;
        Object m15243g = BuildersKt.m15243g(coroutineDispatcher, c17421, this);
        return m15243g == coroutineSingletons ? coroutineSingletons : m15243g;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$3.java =====
package com.wispr.auth.session;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import p000.C3242ko;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "userId"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$3", m19201f = "SessionCoordinator.kt", m19202l = {318}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$appsFlyerIdentitySync$3 extends SuspendLambda implements Function2<String, nv0<? super String>, Object> {

    /* renamed from: d */
    int f12133d;

    /* renamed from: e */
    /* synthetic */ Object f12134e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12135i;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$3$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$3$1 */
    public static final class C17431 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

        /* renamed from: d */
        int f12136d;

        /* renamed from: e */
        final /* synthetic */ SessionCoordinator f12137e;

        /* renamed from: i */
        final /* synthetic */ String f12138i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17431(SessionCoordinator sessionCoordinator, String str, nv0<? super C17431> nv0Var) {
            super(2, nv0Var);
            this.f12137e = sessionCoordinator;
            this.f12138i = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17431(this.f12137e, this.f12138i, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
            return ((C17431) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C3242ko c3242ko;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12136d != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            c3242ko = this.f12137e.appsFlyerIdentityReceipts;
            return c3242ko.m14724e(this.f12138i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$appsFlyerIdentitySync$3(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$appsFlyerIdentitySync$3> nv0Var) {
        super(2, nv0Var);
        this.f12135i = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$appsFlyerIdentitySync$3 sessionCoordinator$appsFlyerIdentitySync$3 = new SessionCoordinator$appsFlyerIdentitySync$3(this.f12135i, nv0Var);
        sessionCoordinator$appsFlyerIdentitySync$3.f12134e = obj;
        return sessionCoordinator$appsFlyerIdentitySync$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, nv0<? super String> nv0Var) {
        return ((SessionCoordinator$appsFlyerIdentitySync$3) create(str, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineDispatcher coroutineDispatcher;
        String str = (String) this.f12134e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12133d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        coroutineDispatcher = this.f12135i.io;
        C17431 c17431 = new C17431(this.f12135i, str, null);
        this.f12134e = null;
        this.f12133d = 1;
        Object m15243g = BuildersKt.m15243g(coroutineDispatcher, c17431, this);
        return m15243g == coroutineSingletons ? coroutineSingletons : m15243g;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$4.java =====
package com.wispr.auth.session;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import p000.C3242ko;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "userId", "", "appsFlyerId"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$4", m19201f = "SessionCoordinator.kt", m19202l = {320}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$appsFlyerIdentitySync$4 extends SuspendLambda implements u52 {

    /* renamed from: d */
    int f12139d;

    /* renamed from: e */
    /* synthetic */ Object f12140e;

    /* renamed from: i */
    /* synthetic */ Object f12141i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12142v;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$4$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$4$1 */
    public static final class C17441 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12143d;

        /* renamed from: e */
        final /* synthetic */ SessionCoordinator f12144e;

        /* renamed from: i */
        final /* synthetic */ String f12145i;

        /* renamed from: v */
        final /* synthetic */ String f12146v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17441(SessionCoordinator sessionCoordinator, String str, String str2, nv0<? super C17441> nv0Var) {
            super(2, nv0Var);
            this.f12144e = sessionCoordinator;
            this.f12145i = str;
            this.f12146v = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17441(this.f12144e, this.f12145i, this.f12146v, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17441) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C3242ko c3242ko;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12143d != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            c3242ko = this.f12144e.appsFlyerIdentityReceipts;
            c3242ko.m14725f(this.f12145i, this.f12146v);
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$appsFlyerIdentitySync$4(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$appsFlyerIdentitySync$4> nv0Var) {
        super(3, nv0Var);
        this.f12142v = sessionCoordinator;
    }

    @Override // p000.u52
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(String str, String str2, nv0<? super Unit> nv0Var) {
        SessionCoordinator$appsFlyerIdentitySync$4 sessionCoordinator$appsFlyerIdentitySync$4 = new SessionCoordinator$appsFlyerIdentitySync$4(this.f12142v, nv0Var);
        sessionCoordinator$appsFlyerIdentitySync$4.f12140e = str;
        sessionCoordinator$appsFlyerIdentitySync$4.f12141i = str2;
        return sessionCoordinator$appsFlyerIdentitySync$4.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineDispatcher coroutineDispatcher;
        String str = (String) this.f12140e;
        String str2 = (String) this.f12141i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12139d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            coroutineDispatcher = this.f12142v.io;
            C17441 c17441 = new C17441(this.f12142v, str, str2, null);
            this.f12140e = null;
            this.f12141i = null;
            this.f12139d = 1;
            if (BuildersKt.m15243g(coroutineDispatcher, c17441, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$5.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.AppsFlyerIdentitySync;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.SaveAppsFlyerIdentityRequest;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14736d2 = {"", "userId", "appsFlyerId", "Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "<anonymous>", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$5", m19201f = "SessionCoordinator.kt", m19202l = {323}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$appsFlyerIdentitySync$5 extends SuspendLambda implements u52 {

    /* renamed from: d */
    int f12147d;

    /* renamed from: e */
    /* synthetic */ Object f12148e;

    /* renamed from: i */
    /* synthetic */ Object f12149i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12150v;

    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/session/AppsFlyerIdentitySync$b;"}, m14737k = 3, m14738mv = {2, 4, 0})
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$5$1", m19201f = "SessionCoordinator.kt", m19202l = {324}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$appsFlyerIdentitySync$5$1 */
    public static final class C17451 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AppsFlyerIdentitySync.C1734b>, Object> {

        /* renamed from: d */
        int f12151d;

        /* renamed from: e */
        final /* synthetic */ SessionCoordinator f12152e;

        /* renamed from: i */
        final /* synthetic */ String f12153i;

        /* renamed from: v */
        final /* synthetic */ String f12154v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17451(SessionCoordinator sessionCoordinator, String str, String str2, nv0<? super C17451> nv0Var) {
            super(2, nv0Var);
            this.f12152e = sessionCoordinator;
            this.f12153i = str;
            this.f12154v = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17451(this.f12152e, this.f12153i, this.f12154v, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super AppsFlyerIdentitySync.C1734b> nv0Var) {
            return ((C17451) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserManagementApi userManagementApi;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12151d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                userManagementApi = this.f12152e.userManagementService;
                SaveAppsFlyerIdentityRequest saveAppsFlyerIdentityRequest = new SaveAppsFlyerIdentityRequest(this.f12153i, this.f12154v);
                this.f12151d = 1;
                obj = userManagementApi.saveAppsflyerIdentity(saveAppsFlyerIdentityRequest, this);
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
            return C1758a.m5574a((n55) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$appsFlyerIdentitySync$5(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$appsFlyerIdentitySync$5> nv0Var) {
        super(3, nv0Var);
        this.f12150v = sessionCoordinator;
    }

    @Override // p000.u52
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(String str, String str2, nv0<? super AppsFlyerIdentitySync.C1734b> nv0Var) {
        SessionCoordinator$appsFlyerIdentitySync$5 sessionCoordinator$appsFlyerIdentitySync$5 = new SessionCoordinator$appsFlyerIdentitySync$5(this.f12150v, nv0Var);
        sessionCoordinator$appsFlyerIdentitySync$5.f12148e = str;
        sessionCoordinator$appsFlyerIdentitySync$5.f12149i = str2;
        return sessionCoordinator$appsFlyerIdentitySync$5.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineDispatcher coroutineDispatcher;
        String str = (String) this.f12148e;
        String str2 = (String) this.f12149i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12147d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        coroutineDispatcher = this.f12150v.io;
        C17451 c17451 = new C17451(this.f12150v, str2, str, null);
        this.f12148e = null;
        this.f12149i = null;
        this.f12147d = 1;
        Object m15243g = BuildersKt.m15243g(coroutineDispatcher, c17451, this);
        return m15243g == coroutineSingletons ? coroutineSingletons : m15243g;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$6.java =====
package com.wispr.auth.session;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$appsFlyerIdentitySync$6 extends FunctionReferenceImpl implements Function0<Long> {

    /* renamed from: d */
    public static final SessionCoordinator$appsFlyerIdentitySync$6 f12155d = new SessionCoordinator$appsFlyerIdentitySync$6();

    public SessionCoordinator$appsFlyerIdentitySync$6() {
        super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$appsFlyerIdentitySync$7.java =====
package com.wispr.auth.session;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$appsFlyerIdentitySync$7 extends FunctionReferenceImpl implements Function1<AuthSignalTelemetry.AppsFlyerIdentityOutcome, Unit> {
    public SessionCoordinator$appsFlyerIdentitySync$7(Object obj) {
        super(1, obj, AuthSignalTelemetry.class, "appsFlyerIdentity", "appsFlyerIdentity(Lcom/wispr/auth/AuthSignalTelemetry$AppsFlyerIdentityOutcome;)V", 0);
    }

    /* renamed from: b */
    public final void m5523b(AuthSignalTelemetry.AppsFlyerIdentityOutcome appsFlyerIdentityOutcome) {
        appsFlyerIdentityOutcome.getClass();
        ((AuthSignalTelemetry) this.receiver).m5006c(appsFlyerIdentityOutcome);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m5523b((AuthSignalTelemetry.AppsFlyerIdentityOutcome) obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$clearWorkOsSessionQuietly$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1643, 1646}, m19203m = "clearWorkOsSessionQuietly", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$clearWorkOsSessionQuietly$1 extends ContinuationImpl {

    /* renamed from: A */
    final /* synthetic */ SessionCoordinator f12167A;

    /* renamed from: B */
    int f12168B;

    /* renamed from: d */
    Object f12169d;

    /* renamed from: e */
    Object f12170e;

    /* renamed from: i */
    Object f12171i;

    /* renamed from: v */
    boolean f12172v;

    /* renamed from: w */
    /* synthetic */ Object f12173w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$clearWorkOsSessionQuietly$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$clearWorkOsSessionQuietly$1> nv0Var) {
        super(nv0Var);
        this.f12167A = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5362F0;
        this.f12173w = obj;
        this.f12168B |= Integer.MIN_VALUE;
        m5362F0 = this.f12167A.m5362F0(null, false, this);
        return m5362F0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$clearWorkOsSessionQuietly$3.java =====
package com.wispr.auth.session;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$clearWorkOsSessionQuietly$3", m19201f = "SessionCoordinator.kt", m19202l = {1646}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$clearWorkOsSessionQuietly$3 extends SuspendLambda implements Function1<nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f12174d;

    /* renamed from: e */
    final /* synthetic */ Function1<nv0<? super Boolean>, Object> f12175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionCoordinator$clearWorkOsSessionQuietly$3(Function1<? super nv0<? super Boolean>, ? extends Object> function1, nv0<? super SessionCoordinator$clearWorkOsSessionQuietly$3> nv0Var) {
        super(1, nv0Var);
        this.f12175e = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$clearWorkOsSessionQuietly$3(this.f12175e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Boolean> nv0Var) {
        return ((SessionCoordinator$clearWorkOsSessionQuietly$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12174d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        Function1<nv0<? super Boolean>, Object> function1 = this.f12175e;
        this.f12174d = 1;
        Object invoke = function1.invoke(this);
        return invoke == coroutineSingletons ? coroutineSingletons : invoke;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$clearWorkOsSessionQuietly$clear$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$clearWorkOsSessionQuietly$clear$1", m19201f = "SessionCoordinator.kt", m19202l = {1630}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$clearWorkOsSessionQuietly$clear$1 extends SuspendLambda implements Function1<nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f12176d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12177e;

    /* renamed from: i */
    final /* synthetic */ SessionEndReason f12178i;

    /* renamed from: v */
    final /* synthetic */ boolean f12179v;

    /* renamed from: w */
    final /* synthetic */ String f12180w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$clearWorkOsSessionQuietly$clear$1(SessionCoordinator sessionCoordinator, SessionEndReason sessionEndReason, boolean z, String str, nv0<? super SessionCoordinator$clearWorkOsSessionQuietly$clear$1> nv0Var) {
        super(1, nv0Var);
        this.f12177e = sessionCoordinator;
        this.f12178i = sessionEndReason;
        this.f12179v = z;
        this.f12180w = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$clearWorkOsSessionQuietly$clear$1(this.f12177e, this.f12178i, this.f12179v, this.f12180w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Boolean> nv0Var) {
        return ((SessionCoordinator$clearWorkOsSessionQuietly$clear$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SessionCoordinator$clearWorkOsSessionQuietly$clear$1 sessionCoordinator$clearWorkOsSessionQuietly$clear$1;
        x63 x63Var;
        Exception exc;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12176d;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                try {
                    x63Var = this.f12177e.workOsSessionDelegate;
                } catch (Exception e) {
                    e = e;
                    sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = this;
                    exc = e;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator$clearWorkOsSessionQuietly$clear$1.f12177e), db0.m9159i("#workos clear-on-signed-out failed type=", f35.f17688a.getOrCreateKotlinClass(exc.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                    z = false;
                    return Boolean.valueOf(z);
                }
                try {
                    Object obj2 = ((te1) x63Var).get();
                    obj2.getClass();
                    WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) obj2;
                    SessionEndReason sessionEndReason = SessionEndReason.f12537i;
                    SessionEndReason sessionEndReason2 = this.f12178i;
                    boolean z2 = !this.f12179v;
                    String str = this.f12180w;
                    this.f12176d = 1;
                    sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = this;
                    try {
                        obj = WorkOsSessionDelegate.m5632H(workOsSessionDelegate, sessionEndReason, 0L, sessionEndReason2, z2, str, sessionCoordinator$clearWorkOsSessionQuietly$clear$1, 2, null);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        exc = e;
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator$clearWorkOsSessionQuietly$clear$1.f12177e), db0.m9159i("#workos clear-on-signed-out failed type=", f35.f17688a.getOrCreateKotlinClass(exc.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                        z = false;
                        return Boolean.valueOf(z);
                    }
                } catch (Exception e3) {
                    sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = this;
                    exc = e3;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator$clearWorkOsSessionQuietly$clear$1.f12177e), db0.m9159i("#workos clear-on-signed-out failed type=", f35.f17688a.getOrCreateKotlinClass(exc.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                    z = false;
                    return Boolean.valueOf(z);
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    AbstractC3244b.m14748b(obj);
                    sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = this;
                } catch (Exception e4) {
                    exc = e4;
                    sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = this;
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator$clearWorkOsSessionQuietly$clear$1.f12177e), db0.m9159i("#workos clear-on-signed-out failed type=", f35.f17688a.getOrCreateKotlinClass(exc.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                    z = false;
                    return Boolean.valueOf(z);
                }
            }
            z = ((Boolean) obj).booleanValue();
            return Boolean.valueOf(z);
        } catch (CancellationException e5) {
            throw e5;
        }
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$decideStartup$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {617, 629}, m19203m = "decideStartup", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$decideStartup$1 extends ContinuationImpl {

    /* renamed from: d */
    int f12184d;

    /* renamed from: e */
    /* synthetic */ Object f12185e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12186i;

    /* renamed from: v */
    int f12187v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$decideStartup$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$decideStartup$1> nv0Var) {
        super(nv0Var);
        this.f12186i = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12185e = obj;
        this.f12187v |= Integer.MIN_VALUE;
        return this.f12186i.m5373J0(this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$deleteForeignStoredSupabase$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {667, 675}, m19203m = "deleteForeignStoredSupabase", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$deleteForeignStoredSupabase$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12188d;

    /* renamed from: e */
    Object f12189e;

    /* renamed from: i */
    /* synthetic */ Object f12190i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12191v;

    /* renamed from: w */
    int f12192w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$deleteForeignStoredSupabase$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$deleteForeignStoredSupabase$1> nv0Var) {
        super(nv0Var);
        this.f12191v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5376K0;
        this.f12190i = obj;
        this.f12192w |= Integer.MIN_VALUE;
        m5376K0 = this.f12191v.m5376K0(null, this);
        return m5376K0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$discardUnreadablePrimaryRecord$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {430}, m19203m = "discardUnreadablePrimaryRecord$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$discardUnreadablePrimaryRecord$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12193d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12194e;

    /* renamed from: i */
    int f12195i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$discardUnreadablePrimaryRecord$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$discardUnreadablePrimaryRecord$1> nv0Var) {
        super(nv0Var);
        this.f12194e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12193d = obj;
        this.f12195i |= Integer.MIN_VALUE;
        return this.f12194e.m5495L0(this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.WorkOsSessionDelegate;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1", m19201f = "SessionCoordinator.kt", m19202l = {430}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f12196d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1> nv0Var) {
        super(2, nv0Var);
        this.f12197e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1(this.f12197e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12196d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        x63Var = this.f12197e.workOsSessionDelegate;
        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
        this.f12196d = 1;
        Object m5664m = workOsSessionDelegate.m5664m(this);
        return m5664m == coroutineSingletons ? coroutineSingletons : m5664m;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$endClaimedPrimarySession$2.java =====
package com.wispr.auth.session;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.session.PrimarySessionLedger;
import com.wispr.auth.session.SessionCoordinator;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.InterfaceC3808vu;
import p000.jz2;
import p000.nv0;
import p000.pk6;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;
import p000.xk6;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$endClaimedPrimarySession$2", m19201f = "SessionCoordinator.kt", m19202l = {985, 986, 997, 1001}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$endClaimedPrimarySession$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    int f12200A;

    /* renamed from: B */
    int f12201B;

    /* renamed from: L */
    private /* synthetic */ Object f12202L;

    /* renamed from: M */
    final /* synthetic */ SessionCoordinator f12203M;

    /* renamed from: N */
    final /* synthetic */ PrimarySessionLedger.C1735a f12204N;

    /* renamed from: O */
    final /* synthetic */ Function1<Boolean, SessionCoordinator.C1746b> f12205O;

    /* renamed from: P */
    final /* synthetic */ boolean f12206P;

    /* renamed from: Q */
    final /* synthetic */ SessionEndReason f12207Q;

    /* renamed from: d */
    Object f12208d;

    /* renamed from: e */
    Object f12209e;

    /* renamed from: i */
    Object f12210i;

    /* renamed from: v */
    Object f12211v;

    /* renamed from: w */
    boolean f12212w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionCoordinator$endClaimedPrimarySession$2(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a, Function1<? super Boolean, SessionCoordinator.C1746b> function1, boolean z, SessionEndReason sessionEndReason, nv0<? super SessionCoordinator$endClaimedPrimarySession$2> nv0Var) {
        super(2, nv0Var);
        this.f12203M = sessionCoordinator;
        this.f12204N = c1735a;
        this.f12205O = function1;
        this.f12206P = z;
        this.f12207Q = sessionEndReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$endClaimedPrimarySession$2 sessionCoordinator$endClaimedPrimarySession$2 = new SessionCoordinator$endClaimedPrimarySession$2(this.f12203M, this.f12204N, this.f12205O, this.f12206P, this.f12207Q, nv0Var);
        sessionCoordinator$endClaimedPrimarySession$2.f12202L = obj;
        return sessionCoordinator$endClaimedPrimarySession$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$endClaimedPrimarySession$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0204, code lost:
    
        if (r2.emit(null, r25) != r10) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01e7, code lost:
    
        if (r2.m5568s(r25) == r10) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m14858c(r5 != null ? r5.f34732i : null, r4.getUserId()) != false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean m5561l;
        String str;
        ?? r4;
        String m5377K1;
        x63 x63Var;
        String str2;
        int i;
        String str3;
        int i2;
        AtomicReference atomicReference;
        x63 x63Var2;
        Object obj2;
        SessionEndReason sessionEndReason;
        int i3;
        boolean z;
        String str4;
        Object value;
        String str5;
        MutableSharedFlow mutableSharedFlow;
        AtomicBoolean atomicBoolean;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12202L;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i4 = this.f12201B;
        if (i4 == 0) {
            AbstractC3244b.m14748b(obj);
            m5561l = this.f12203M.supabaseProvider.m5561l();
            xk6 m5506c1 = this.f12203M.m5506c1();
            if (m5506c1 != null) {
                PrimarySessionLedger.C1735a c1735a = this.f12204N;
                pk6 pk6Var = m5506c1.f42508g;
            }
            m5506c1 = null;
            if (m5506c1 != null) {
                if (this.f12207Q != SessionEndReason.f12533B) {
                    m5506c1 = null;
                }
                if (m5506c1 != null) {
                    str = m5506c1.f42502a;
                    r4 = str == null ? 1 : 0;
                    if (r4 != 0) {
                        atomicReference = this.f12203M.migratePrimaryCoolOffUserId;
                        atomicReference.set(this.f12204N.getUserId());
                    }
                    SessionCoordinator.C1746b c1746b = (SessionCoordinator.C1746b) this.f12205O.invoke(Boolean.valueOf((boolean) r4));
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos primary session ended outcome=" + c1746b.m5531h() + " reverted=" + ((boolean) r4), (Throwable) null, 4, (Object) null);
                    m5377K1 = this.f12203M.m5377K1();
                    x63Var = this.f12203M.analyticsInteractor;
                    Object obj3 = ((te1) x63Var).get();
                    obj3.getClass();
                    AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj3, c1746b.m5531h(), m5377K1, c1746b.m5532i(), null, c1746b.m5530g(), c1746b.m5533j(), 8, null);
                    if (r4 != 0 && m5561l && !this.f12206P) {
                        SupabaseProvider supabaseProvider = this.f12203M.supabaseProvider;
                        this.f12202L = null;
                        this.f12208d = null;
                        this.f12209e = str;
                        this.f12210i = null;
                        this.f12211v = m5377K1;
                        this.f12212w = m5561l;
                        this.f12200A = r4;
                        this.f12201B = 1;
                        if (supabaseProvider.m5558h(this) != coroutineSingletons) {
                            str3 = m5377K1;
                            i2 = r4;
                        }
                        return coroutineSingletons;
                    }
                    str2 = m5377K1;
                    i = r4;
                    boolean z2 = m5561l;
                    String str6 = str;
                    x63Var2 = this.f12203M.workOsSessionDelegate;
                    obj2 = ((te1) x63Var2).get();
                    obj2.getClass();
                    sessionEndReason = this.f12207Q;
                    this.f12202L = null;
                    this.f12208d = null;
                    this.f12209e = str6;
                    this.f12210i = null;
                    this.f12211v = null;
                    this.f12212w = z2;
                    this.f12200A = i;
                    this.f12201B = 2;
                    int i5 = i;
                    if (WorkOsSessionDelegate.m5632H((WorkOsSessionDelegate) obj2, sessionEndReason, 0L, null, false, str2, this, 14, null) != coroutineSingletons) {
                        i3 = i5;
                        z = z2;
                        str4 = str6;
                        if (str4 == null) {
                        }
                    }
                    return coroutineSingletons;
                }
            }
            str = null;
            if (str == null) {
            }
            if (r4 != 0) {
            }
            SessionCoordinator.C1746b c1746b2 = (SessionCoordinator.C1746b) this.f12205O.invoke(Boolean.valueOf((boolean) r4));
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos primary session ended outcome=" + c1746b2.m5531h() + " reverted=" + ((boolean) r4), (Throwable) null, 4, (Object) null);
            m5377K1 = this.f12203M.m5377K1();
            x63Var = this.f12203M.analyticsInteractor;
            Object obj32 = ((te1) x63Var).get();
            obj32.getClass();
            AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj32, c1746b2.m5531h(), m5377K1, c1746b2.m5532i(), null, c1746b2.m5530g(), c1746b2.m5533j(), 8, null);
            if (r4 != 0) {
            }
            str2 = m5377K1;
            i = r4;
            boolean z22 = m5561l;
            String str62 = str;
            x63Var2 = this.f12203M.workOsSessionDelegate;
            obj2 = ((te1) x63Var2).get();
            obj2.getClass();
            sessionEndReason = this.f12207Q;
            this.f12202L = null;
            this.f12208d = null;
            this.f12209e = str62;
            this.f12210i = null;
            this.f12211v = null;
            this.f12212w = z22;
            this.f12200A = i;
            this.f12201B = 2;
            int i52 = i;
            if (WorkOsSessionDelegate.m5632H((WorkOsSessionDelegate) obj2, sessionEndReason, 0L, null, false, str2, this, 14, null) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            i2 = this.f12200A;
            m5561l = this.f12212w;
            str3 = (String) this.f12211v;
            str = (String) this.f12209e;
            AbstractC3244b.m14748b(obj);
        } else if (i4 == 2) {
            i3 = this.f12200A;
            z = this.f12212w;
            str4 = (String) this.f12209e;
            AbstractC3244b.m14748b(obj);
            if (str4 == null) {
                MutableStateFlow mutableStateFlow = this.f12203M._accessTokenStateFlow;
                do {
                    value = mutableStateFlow.getValue();
                    str5 = (String) value;
                    if (str5 == null || jz2.m14480m(jz2.m14476i(str5), null, 2, null) == TokenProvider.f12565v) {
                        str5 = str4;
                    }
                } while (!mutableStateFlow.mo15491d(value, str5));
                return Unit.f27308a;
            }
            if (!z) {
                SupabaseProvider supabaseProvider2 = this.f12203M.supabaseProvider;
                this.f12202L = null;
                this.f12208d = null;
                this.f12209e = null;
                this.f12210i = null;
                this.f12211v = null;
                this.f12212w = z;
                this.f12200A = i3;
                this.f12201B = 3;
            }
            MutableStateFlow mutableStateFlow2 = this.f12203M._userMetadataStateFlow;
            this.f12202L = null;
            this.f12208d = null;
            this.f12209e = null;
            this.f12210i = null;
            this.f12211v = null;
            this.f12212w = z;
            this.f12200A = i3;
            this.f12201B = 4;
        } else {
            if (i4 != 3) {
                if (i4 != 4) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                mutableSharedFlow = this.f12203M._sessionExpiredEvent;
                Unit unit = Unit.f27308a;
                mutableSharedFlow.mo15489b(unit);
                this.f12203M.deviceRegistered = false;
                atomicBoolean = this.f12203M.pendingFreshSignIn;
                atomicBoolean.set(false);
                this.f12203M._accessTokenStateFlow.setValue(null);
                this.f12203M._authStatusStateFlow.setValue(InterfaceC3808vu.b.f40694a);
                this.f12203M.m5390P1();
                return unit;
            }
            i3 = this.f12200A;
            z = this.f12212w;
            AbstractC3244b.m14748b(obj);
            MutableStateFlow mutableStateFlow22 = this.f12203M._userMetadataStateFlow;
            this.f12202L = null;
            this.f12208d = null;
            this.f12209e = null;
            this.f12210i = null;
            this.f12211v = null;
            this.f12212w = z;
            this.f12200A = i3;
            this.f12201B = 4;
        }
        str2 = str3;
        i = i2;
        boolean z222 = m5561l;
        String str622 = str;
        x63Var2 = this.f12203M.workOsSessionDelegate;
        obj2 = ((te1) x63Var2).get();
        obj2.getClass();
        sessionEndReason = this.f12207Q;
        this.f12202L = null;
        this.f12208d = null;
        this.f12209e = str622;
        this.f12210i = null;
        this.f12211v = null;
        this.f12212w = z222;
        this.f12200A = i;
        this.f12201B = 2;
        int i522 = i;
        if (WorkOsSessionDelegate.m5632H((WorkOsSessionDelegate) obj2, sessionEndReason, 0L, null, false, str2, this, 14, null) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$endPrimaryOnAccountSwitch$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1370}, m19203m = "endPrimaryOnAccountSwitch", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$endPrimaryOnAccountSwitch$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12213d;

    /* renamed from: e */
    Object f12214e;

    /* renamed from: i */
    /* synthetic */ Object f12215i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12216v;

    /* renamed from: w */
    int f12217w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$endPrimaryOnAccountSwitch$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$endPrimaryOnAccountSwitch$1> nv0Var) {
        super(nv0Var);
        this.f12216v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5383N0;
        this.f12215i = obj;
        this.f12217w |= Integer.MIN_VALUE;
        m5383N0 = this.f12216v.m5383N0(null, null, this);
        return m5383N0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$endPrimaryOnAccountSwitch$3.java =====
package com.wispr.auth.session;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$endPrimaryOnAccountSwitch$3", m19201f = "SessionCoordinator.kt", m19202l = {1377}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$endPrimaryOnAccountSwitch$3 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12218d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12219e;

    /* renamed from: i */
    final /* synthetic */ String f12220i;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$endPrimaryOnAccountSwitch$3$1", m19201f = "SessionCoordinator.kt", m19202l = {1380}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$endPrimaryOnAccountSwitch$3$1 */
    public static final class C17501 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        Object f12221d;

        /* renamed from: e */
        int f12222e;

        /* renamed from: i */
        final /* synthetic */ SessionCoordinator f12223i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17501(SessionCoordinator sessionCoordinator, nv0<? super C17501> nv0Var) {
            super(2, nv0Var);
            this.f12223i = sessionCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17501(this.f12223i, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17501) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String m5377K1;
            x63 x63Var;
            C17501 c17501;
            x63 x63Var2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12222e;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                m5377K1 = this.f12223i.m5377K1();
                x63Var = this.f12223i.workOsSessionDelegate;
                Object obj2 = ((te1) x63Var).get();
                obj2.getClass();
                SessionEndReason sessionEndReason = SessionEndReason.f12536e;
                this.f12221d = null;
                this.f12222e = 1;
                c17501 = this;
                if (WorkOsSessionDelegate.m5632H((WorkOsSessionDelegate) obj2, sessionEndReason, 0L, null, false, m5377K1, c17501, 14, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                c17501 = this;
            }
            x63Var2 = c17501.f12223i.analyticsInteractor;
            ((AnalyticsInteractor) ((te1) x63Var2).get()).reset();
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$endPrimaryOnAccountSwitch$3(SessionCoordinator sessionCoordinator, String str, nv0<? super SessionCoordinator$endPrimaryOnAccountSwitch$3> nv0Var) {
        super(1, nv0Var);
        this.f12219e = sessionCoordinator;
        this.f12220i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$endPrimaryOnAccountSwitch$3(this.f12219e, this.f12220i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$endPrimaryOnAccountSwitch$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12218d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f12219e._accessTokenStateFlow.setValue(this.f12220i);
            this.f12219e.deviceRegistered = false;
            this.f12219e._authStatusStateFlow.setValue(InterfaceC3808vu.c.f40695a);
            NonCancellable nonCancellable = NonCancellable.f28653d;
            C17501 c17501 = new C17501(this.f12219e, null);
            this.f12218d = 1;
            if (BuildersKt.m15243g(nonCancellable, c17501, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$endWorkOsPrimarySession$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {954}, m19203m = "endWorkOsPrimarySession", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$endWorkOsPrimarySession$1 extends ContinuationImpl {

    /* renamed from: A */
    final /* synthetic */ SessionCoordinator f12224A;

    /* renamed from: B */
    int f12225B;

    /* renamed from: d */
    Object f12226d;

    /* renamed from: e */
    Object f12227e;

    /* renamed from: i */
    Object f12228i;

    /* renamed from: v */
    boolean f12229v;

    /* renamed from: w */
    /* synthetic */ Object f12230w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$endWorkOsPrimarySession$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$endWorkOsPrimarySession$1> nv0Var) {
        super(nv0Var);
        this.f12224A = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5389P0;
        this.f12230w = obj;
        this.f12225B |= Integer.MIN_VALUE;
        m5389P0 = this.f12224A.m5389P0(null, null, false, null, this);
        return m5389P0;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$endWorkOsPrimarySession$3.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.PrimarySessionLedger;
import com.wispr.auth.session.SessionCoordinator;
import com.wispr.auth.workos.SessionEndReason;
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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$endWorkOsPrimarySession$3", m19201f = "SessionCoordinator.kt", m19202l = {955}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$endWorkOsPrimarySession$3 extends SuspendLambda implements Function1<nv0<? super Unit>, Object> {

    /* renamed from: A */
    final /* synthetic */ Function1<Boolean, SessionCoordinator.C1746b> f12231A;

    /* renamed from: d */
    int f12232d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12233e;

    /* renamed from: i */
    final /* synthetic */ PrimarySessionLedger.C1735a f12234i;

    /* renamed from: v */
    final /* synthetic */ SessionEndReason f12235v;

    /* renamed from: w */
    final /* synthetic */ boolean f12236w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionCoordinator$endWorkOsPrimarySession$3(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a, SessionEndReason sessionEndReason, boolean z, Function1<? super Boolean, SessionCoordinator.C1746b> function1, nv0<? super SessionCoordinator$endWorkOsPrimarySession$3> nv0Var) {
        super(1, nv0Var);
        this.f12233e = sessionCoordinator;
        this.f12234i = c1735a;
        this.f12235v = sessionEndReason;
        this.f12236w = z;
        this.f12231A = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$endWorkOsPrimarySession$3(this.f12233e, this.f12234i, this.f12235v, this.f12236w, this.f12231A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$endWorkOsPrimarySession$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5380M0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12232d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12233e;
            PrimarySessionLedger.C1735a c1735a = this.f12234i;
            SessionEndReason sessionEndReason = this.f12235v;
            boolean z = this.f12236w;
            Function1<Boolean, SessionCoordinator.C1746b> function1 = this.f12231A;
            this.f12232d = 1;
            m5380M0 = sessionCoordinator.m5380M0(c1735a, sessionEndReason, z, function1, this);
            if (m5380M0 == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$flagsFreshForLiveSupabaseUser$1.java =====
package com.wispr.auth.session;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$flagsFreshForLiveSupabaseUser$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public SessionCoordinator$flagsFreshForLiveSupabaseUser$1(Object obj) {
        super(1, obj, FeatureFlagsState.class, "isFresh", "isFresh(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        str.getClass();
        return Boolean.valueOf(((FeatureFlagsState) this.receiver).isFresh(str));
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$getUserIdIncludingSuspended$2.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$getUserIdIncludingSuspended$2 extends FunctionReferenceImpl implements Function0<String> {
    public SessionCoordinator$getUserIdIncludingSuspended$2(Object obj) {
        super(0, obj, SessionCoordinator.class, "getUserId", "getUserId()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return ((SessionCoordinator) this.receiver).m5502Y0();
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$getUserIdIncludingSuspended$3.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$getUserIdIncludingSuspended$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    public SessionCoordinator$getUserIdIncludingSuspended$3(Object obj) {
        super(0, obj, SessionCoordinator.class, "isSessionSuspendedByLifecycle", "isSessionSuspendedByLifecycle()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((SessionCoordinator) this.receiver).m5509g1());
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$getUserIdIncludingSuspended$4.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.a06;
import p000.nv0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$getUserIdIncludingSuspended$4 extends FunctionReferenceImpl implements Function1<nv0<? super InterfaceC1759b>, Object>, a06 {
    public SessionCoordinator$getUserIdIncludingSuspended$4(Object obj) {
        super(1, obj, SupabaseProvider.class, "peekStoredOwner", "peekStoredOwner(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object invoke(nv0<? super InterfaceC1759b> nv0Var) {
        return ((SupabaseProvider) this.receiver).m5566q(nv0Var);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$handleSupabaseSignedOut$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1537, 1538, 1553, 1571, 1572}, m19203m = "handleSupabaseSignedOut", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$handleSupabaseSignedOut$1 extends ContinuationImpl {

    /* renamed from: A */
    /* synthetic */ Object f12237A;

    /* renamed from: B */
    final /* synthetic */ SessionCoordinator f12238B;

    /* renamed from: L */
    int f12239L;

    /* renamed from: d */
    boolean f12240d;

    /* renamed from: e */
    boolean f12241e;

    /* renamed from: i */
    Object f12242i;

    /* renamed from: v */
    Object f12243v;

    /* renamed from: w */
    int f12244w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$handleSupabaseSignedOut$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$handleSupabaseSignedOut$1> nv0Var) {
        super(nv0Var);
        this.f12238B = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12237A = obj;
        this.f12239L |= Integer.MIN_VALUE;
        return this.f12238B.m5429e1(false, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$importSupabaseSignIn$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {417, 418, 420}, m19203m = "importSupabaseSignIn$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$importSupabaseSignIn$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12245d;

    /* renamed from: e */
    Object f12246e;

    /* renamed from: i */
    /* synthetic */ Object f12247i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12248v;

    /* renamed from: w */
    int f12249w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$importSupabaseSignIn$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$importSupabaseSignIn$1> nv0Var) {
        super(nv0Var);
        this.f12248v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12247i = obj;
        this.f12249w |= Integer.MIN_VALUE;
        return this.f12248v.m5507f1(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$importSupabaseSignIn$2.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.WorkOsSessionDelegate;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$importSupabaseSignIn$2", m19201f = "SessionCoordinator.kt", m19202l = {420}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$importSupabaseSignIn$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12250d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$importSupabaseSignIn$2(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$importSupabaseSignIn$2> nv0Var) {
        super(2, nv0Var);
        this.f12251e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$importSupabaseSignIn$2(this.f12251e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$importSupabaseSignIn$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12250d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            x63Var = this.f12251e.workOsSessionDelegate;
            WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
            this.f12250d = 1;
            if (workOsSessionDelegate.m5662k(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$launchPrimaryMetadataRefresh$1.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$launchPrimaryMetadataRefresh$1", m19201f = "SessionCoordinator.kt", m19202l = {1864}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$launchPrimaryMetadataRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12252d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12253e;

    /* renamed from: i */
    final /* synthetic */ String f12254i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$launchPrimaryMetadataRefresh$1(SessionCoordinator sessionCoordinator, String str, nv0<? super SessionCoordinator$launchPrimaryMetadataRefresh$1> nv0Var) {
        super(2, nv0Var);
        this.f12253e = sessionCoordinator;
        this.f12254i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$launchPrimaryMetadataRefresh$1(this.f12253e, this.f12254i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$launchPrimaryMetadataRefresh$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5371I1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12252d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12253e;
            String str = this.f12254i;
            this.f12252d = 1;
            m5371I1 = sessionCoordinator.m5371I1(str, this);
            if (m5371I1 == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$migrateLiveSupabaseSession$1.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$migrateLiveSupabaseSession$1", m19201f = "SessionCoordinator.kt", m19202l = {576}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$migrateLiveSupabaseSession$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12255d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12256e;

    /* renamed from: i */
    final /* synthetic */ String f12257i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$migrateLiveSupabaseSession$1(SessionCoordinator sessionCoordinator, String str, nv0<? super SessionCoordinator$migrateLiveSupabaseSession$1> nv0Var) {
        super(2, nv0Var);
        this.f12256e = sessionCoordinator;
        this.f12257i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$migrateLiveSupabaseSession$1(this.f12256e, this.f12257i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$migrateLiveSupabaseSession$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12255d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12256e;
            String str = this.f12257i;
            this.f12255d = 1;
            if (sessionCoordinator.m5511l1(str, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$migrateWorkOsSessionIfNeeded$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1191}, m19203m = "migrateWorkOsSessionIfNeeded", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$migrateWorkOsSessionIfNeeded$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12258d;

    /* renamed from: e */
    /* synthetic */ Object f12259e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12260i;

    /* renamed from: v */
    int f12261v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$migrateWorkOsSessionIfNeeded$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$migrateWorkOsSessionIfNeeded$1> nv0Var) {
        super(nv0Var);
        this.f12260i = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12259e = obj;
        this.f12261v |= Integer.MIN_VALUE;
        return this.f12260i.m5511l1(null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$onActivityCreated$1.java =====
package com.wispr.auth.session;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$onActivityCreated$1", m19201f = "SessionCoordinator.kt", m19202l = {548}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$onActivityCreated$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12262d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$onActivityCreated$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$onActivityCreated$1> nv0Var) {
        super(2, nv0Var);
        this.f12263e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$onActivityCreated$1(this.f12263e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$onActivityCreated$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12262d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            CompletableDeferred completableDeferred = this.f12263e.authReady;
            this.f12262d = 1;
            if (completableDeferred.mo15278q0(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$onAppForegrounded$1.java =====
package com.wispr.auth.session;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$onAppForegrounded$1", m19201f = "SessionCoordinator.kt", m19202l = {559, 566}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$onAppForegrounded$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12264d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$onAppForegrounded$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$onAppForegrounded$1> nv0Var) {
        super(2, nv0Var);
        this.f12265e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$onAppForegrounded$1(this.f12265e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$onAppForegrounded$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r5 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002a, code lost:
    
        if (r5.mo15278q0(r4) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m5404U1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12264d;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                CompletableDeferred completableDeferred = this.f12265e.authReady;
                this.f12264d = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    this.f12265e.m5449k1();
                    this.f12265e.appsFlyerIdentitySync.m5332m();
                    return Unit.f27308a;
                }
                AbstractC3244b.m14748b(obj);
            }
            SessionCoordinator sessionCoordinator = this.f12265e;
            this.f12264d = 2;
            m5404U1 = sessionCoordinator.m5404U1(this);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
            return Unit.f27308a;
        }
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$onFlagsLoadedForPrimarySession$4$stillDue$1.java =====
package com.wispr.auth.session;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$onFlagsLoadedForPrimarySession$4$stillDue$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public SessionCoordinator$onFlagsLoadedForPrimarySession$4$stillDue$1(Object obj) {
        super(1, obj, FeatureFlagsState.class, "isFresh", "isFresh(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        str.getClass();
        return Boolean.valueOf(((FeatureFlagsState) this.receiver).isFresh(str));
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$onFlagsLoadedForPrimarySession$4.java =====
package com.wispr.auth.session;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.auth.C1724h;
import com.wispr.auth.session.PrimarySessionLedger;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.DictationStatus;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$onFlagsLoadedForPrimarySession$4", m19201f = "SessionCoordinator.kt", m19202l = {1057, 1068}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$onFlagsLoadedForPrimarySession$4 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    final /* synthetic */ DictationStateManager f12266A;

    /* renamed from: d */
    Object f12267d;

    /* renamed from: e */
    boolean f12268e;

    /* renamed from: i */
    int f12269i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12270v;

    /* renamed from: w */
    final /* synthetic */ PrimarySessionLedger.C1735a f12271w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/transcription/DictationStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$onFlagsLoadedForPrimarySession$4$1", m19201f = "SessionCoordinator.kt", m19202l = {1057}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$onFlagsLoadedForPrimarySession$4$1 */
    public static final class C17511 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super DictationStatus>, Object> {

        /* renamed from: d */
        int f12272d;

        /* renamed from: e */
        final /* synthetic */ DictationStateManager f12273e;

        @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "Lcom/wispr/transcription/DictationStatus;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$onFlagsLoadedForPrimarySession$4$1$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$onFlagsLoadedForPrimarySession$4$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<DictationStatus, nv0<? super Boolean>, Object> {

            /* renamed from: d */
            int f12274d;

            /* renamed from: e */
            /* synthetic */ Object f12275e;

            public AnonymousClass1(nv0<? super AnonymousClass1> nv0Var) {
                super(2, nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(nv0Var);
                anonymousClass1.f12275e = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DictationStatus dictationStatus, nv0<? super Boolean> nv0Var) {
                return ((AnonymousClass1) create(dictationStatus, nv0Var)).invokeSuspend(Unit.f27308a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                DictationStatus dictationStatus = (DictationStatus) this.f12275e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                if (this.f12274d == 0) {
                    AbstractC3244b.m14748b(obj);
                    return Boolean.valueOf(!dictationStatus.isActive());
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17511(DictationStateManager dictationStateManager, nv0<? super C17511> nv0Var) {
            super(2, nv0Var);
            this.f12273e = dictationStateManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17511(this.f12273e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super DictationStatus> nv0Var) {
            return ((C17511) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12272d;
            if (i != 0) {
                if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            StateFlow<DictationStatus> status = this.f12273e.getStatus();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.f12272d = 1;
            Object m15477t = FlowKt.m15477t(status, anonymousClass1, this);
            return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$onFlagsLoadedForPrimarySession$4(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a, DictationStateManager dictationStateManager, nv0<? super SessionCoordinator$onFlagsLoadedForPrimarySession$4> nv0Var) {
        super(2, nv0Var);
        this.f12270v = sessionCoordinator;
        this.f12271w = c1735a;
        this.f12266A = dictationStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$onFlagsLoadedForPrimarySession$4(this.f12270v, this.f12271w, this.f12266A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$onFlagsLoadedForPrimarySession$4) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        if (r7 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0032, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m15383c(120000, r8, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        Object m5475u0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12269i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            C17511 c17511 = new C17511(this.f12266A, null);
            this.f12269i = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        if (this.f12270v.primaryLedger.m5345f() != this.f12271w) {
            return Unit.f27308a;
        }
        x63Var = this.f12270v.analyticsInteractor;
        Object obj2 = ((te1) x63Var).get();
        obj2.getClass();
        AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj2;
        boolean m5269m = C1724h.m5269m(analyticsInteractor.workOsPrimaryVariantRaw(), C1724h.m5257a(this.f12271w.getUserId(), analyticsInteractor.distinctId(), new SessionCoordinator$onFlagsLoadedForPrimarySession$4$stillDue$1(FeatureFlagsState.INSTANCE)));
        if (m5269m) {
            SessionCoordinator sessionCoordinator = this.f12270v;
            PrimarySessionLedger.C1735a c1735a = this.f12271w;
            this.f12267d = null;
            this.f12268e = m5269m;
            this.f12269i = 2;
            m5475u0 = sessionCoordinator.m5475u0(c1735a, this);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$onFlagsLoadedForPrimarySession$fresh$1.java =====
package com.wispr.auth.session;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$onFlagsLoadedForPrimarySession$fresh$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public SessionCoordinator$onFlagsLoadedForPrimarySession$fresh$1(Object obj) {
        super(1, obj, FeatureFlagsState.class, "isFresh", "isFresh(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        str.getClass();
        return Boolean.valueOf(((FeatureFlagsState) this.receiver).isFresh(str));
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$primaryKillSwitchDueFor$1.java =====
package com.wispr.auth.session;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$primaryKillSwitchDueFor$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public SessionCoordinator$primaryKillSwitchDueFor$1(Object obj) {
        super(1, obj, FeatureFlagsState.class, "isFresh", "isFresh(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        str.getClass();
        return Boolean.valueOf(((FeatureFlagsState) this.receiver).isFresh(str));
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$publishDormantPrimary$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {658}, m19203m = "publishDormantPrimary", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$publishDormantPrimary$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12276A;

    /* renamed from: d */
    Object f12277d;

    /* renamed from: e */
    Object f12278e;

    /* renamed from: i */
    int f12279i;

    /* renamed from: v */
    /* synthetic */ Object f12280v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12281w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$publishDormantPrimary$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$publishDormantPrimary$1> nv0Var) {
        super(nv0Var);
        this.f12281w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5479v1;
        this.f12280v = obj;
        this.f12276A |= Integer.MIN_VALUE;
        m5479v1 = this.f12281w.m5479v1(null, 0, this);
        return m5479v1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$publishPrimaryBearer$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1470, 1473, 1475}, m19203m = "publishPrimaryBearer", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$publishPrimaryBearer$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12282A;

    /* renamed from: d */
    Object f12283d;

    /* renamed from: e */
    Object f12284e;

    /* renamed from: i */
    Object f12285i;

    /* renamed from: v */
    /* synthetic */ Object f12286v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12287w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$publishPrimaryBearer$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$publishPrimaryBearer$1> nv0Var) {
        super(nv0Var);
        this.f12287w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12286v = obj;
        this.f12282A |= Integer.MIN_VALUE;
        return this.f12287w.m5482w1(null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2.java =====
package com.wispr.auth.session;

import com.wispr.auth.UserMetadata;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.dw6;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2", m19201f = "SessionCoordinator.kt", m19202l = {1708}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: A */
    final /* synthetic */ String f12288A;

    /* renamed from: B */
    final /* synthetic */ dw6 f12289B;

    /* renamed from: L */
    final /* synthetic */ UserMetadata f12290L;

    /* renamed from: M */
    final /* synthetic */ boolean f12291M;

    /* renamed from: N */
    final /* synthetic */ Integer f12292N;

    /* renamed from: d */
    int f12293d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12294e;

    /* renamed from: i */
    final /* synthetic */ String f12295i;

    /* renamed from: v */
    final /* synthetic */ String f12296v;

    /* renamed from: w */
    final /* synthetic */ String f12297w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2(SessionCoordinator sessionCoordinator, String str, String str2, String str3, String str4, dw6 dw6Var, UserMetadata userMetadata, boolean z, Integer num, nv0<? super SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2> nv0Var) {
        super(2, nv0Var);
        this.f12294e = sessionCoordinator;
        this.f12295i = str;
        this.f12296v = str2;
        this.f12297w = str3;
        this.f12288A = str4;
        this.f12289B = dw6Var;
        this.f12290L = userMetadata;
        this.f12291M = z;
        this.f12292N = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2(this.f12294e, this.f12295i, this.f12296v, this.f12297w, this.f12288A, this.f12289B, this.f12290L, this.f12291M, this.f12292N, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5488y1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12293d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SessionCoordinator sessionCoordinator = this.f12294e;
        String str = this.f12295i;
        String str2 = this.f12296v;
        String str3 = this.f12297w;
        String str4 = this.f12288A;
        dw6 dw6Var = this.f12289B;
        UserMetadata userMetadata = this.f12290L;
        boolean z = this.f12291M;
        Integer num = this.f12292N;
        this.f12293d = 1;
        m5488y1 = sessionCoordinator.m5488y1(str, str2, str3, str4, dw6Var, userMetadata, z, num, this);
        return m5488y1 == coroutineSingletons ? coroutineSingletons : m5488y1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$refreshAccessToken$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {691, 692}, m19203m = "refreshAccessToken$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$refreshAccessToken$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12298A;

    /* renamed from: d */
    Object f12299d;

    /* renamed from: e */
    Object f12300e;

    /* renamed from: i */
    int f12301i;

    /* renamed from: v */
    /* synthetic */ Object f12302v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12303w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$refreshAccessToken$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$refreshAccessToken$1> nv0Var) {
        super(nv0Var);
        this.f12303w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12302v = obj;
        this.f12298A |= Integer.MIN_VALUE;
        return this.f12303w.m5493D1(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1", m19201f = "SessionCoordinator.kt", m19202l = {726}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

    /* renamed from: d */
    int f12316d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12317e;

    /* renamed from: i */
    final /* synthetic */ boolean f12318i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1(SessionCoordinator sessionCoordinator, boolean z, nv0<? super SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1> nv0Var) {
        super(2, nv0Var);
        this.f12317e = sessionCoordinator;
        this.f12318i = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1(this.f12317e, this.f12318i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12316d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        SupabaseProvider supabaseProvider = this.f12317e.supabaseProvider;
        boolean z = this.f12318i;
        this.f12316d = 1;
        Object m5567r = supabaseProvider.m5567r(z, this);
        return m5567r == coroutineSingletons ? coroutineSingletons : m5567r;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$refreshSupabaseToken$2.java =====
package com.wispr.auth.session;

import com.wispr.auth.C1724h;
import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.RefreshCause;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import p000.f35;
import p000.k45;
import p000.nv0;
import p000.o35;
import p000.ra0;
import p000.sz0;
import p000.xk6;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/n;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$refreshSupabaseToken$2", m19201f = "SessionCoordinator.kt", m19202l = {2039, 722, 726, 731}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$refreshSupabaseToken$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super InterfaceC1730n>, Object> {

    /* renamed from: A */
    Object f12304A;

    /* renamed from: B */
    boolean f12305B;

    /* renamed from: L */
    int f12306L;

    /* renamed from: M */
    private /* synthetic */ Object f12307M;

    /* renamed from: N */
    final /* synthetic */ SessionCoordinator f12308N;

    /* renamed from: O */
    final /* synthetic */ String f12309O;

    /* renamed from: P */
    final /* synthetic */ SessionEndReason f12310P;

    /* renamed from: d */
    Object f12311d;

    /* renamed from: e */
    Object f12312e;

    /* renamed from: i */
    Object f12313i;

    /* renamed from: v */
    Object f12314v;

    /* renamed from: w */
    Object f12315w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$refreshSupabaseToken$2(SessionCoordinator sessionCoordinator, String str, SessionEndReason sessionEndReason, nv0<? super SessionCoordinator$refreshSupabaseToken$2> nv0Var) {
        super(2, nv0Var);
        this.f12308N = sessionCoordinator;
        this.f12309O = str;
        this.f12310P = sessionEndReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$refreshSupabaseToken$2 sessionCoordinator$refreshSupabaseToken$2 = new SessionCoordinator$refreshSupabaseToken$2(this.f12308N, this.f12309O, this.f12310P, nv0Var);
        sessionCoordinator$refreshSupabaseToken$2.f12307M = obj;
        return sessionCoordinator$refreshSupabaseToken$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super InterfaceC1730n> nv0Var) {
        return ((SessionCoordinator$refreshSupabaseToken$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0133 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TryCatch #3 {all -> 0x0035, blocks: (B:9:0x0030, B:36:0x0168, B:33:0x019f, B:20:0x0129, B:22:0x0133, B:24:0x0139, B:28:0x015c, B:42:0x0083, B:43:0x00fd, B:45:0x00c2, B:47:0x00cc, B:51:0x00de, B:52:0x00e2, B:54:0x00e8, B:58:0x0104), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TryCatch #3 {all -> 0x0035, blocks: (B:9:0x0030, B:36:0x0168, B:33:0x019f, B:20:0x0129, B:22:0x0133, B:24:0x0139, B:28:0x015c, B:42:0x0083, B:43:0x00fd, B:45:0x00c2, B:47:0x00cc, B:51:0x00de, B:52:0x00e2, B:54:0x00e8, B:58:0x0104), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0104 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TryCatch #3 {all -> 0x0035, blocks: (B:9:0x0030, B:36:0x0168, B:33:0x019f, B:20:0x0129, B:22:0x0133, B:24:0x0139, B:28:0x015c, B:42:0x0083, B:43:0x00fd, B:45:0x00c2, B:47:0x00cc, B:51:0x00de, B:52:0x00e2, B:54:0x00e8, B:58:0x0104), top: B:2:0x0011 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC1730n interfaceC1730n;
        Mutex mutex;
        Mutex mutex2;
        SessionCoordinator sessionCoordinator;
        SessionEndReason sessionEndReason;
        String str;
        Mutex mutex3;
        String str2;
        String m5265i;
        boolean m5446j1;
        Object m15243g;
        Object m5476u1;
        String str3;
        Mutex mutex4;
        Mutex mutex5;
        InterfaceC1730n m5262f;
        Object m5476u12;
        InterfaceC1730n interfaceC1730n2;
        Mutex mutex6;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12307M;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        ?? r4 = this.f12306L;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e = e2;
        }
        if (r4 == 0) {
            AbstractC3244b.m14748b(obj);
            mutex2 = this.f12308N.tokenRefreshMutex;
            sessionCoordinator = this.f12308N;
            String str4 = this.f12309O;
            sessionEndReason = this.f12310P;
            this.f12307M = coroutineScope;
            this.f12311d = mutex2;
            this.f12312e = sessionCoordinator;
            this.f12313i = str4;
            this.f12314v = sessionEndReason;
            this.f12306L = 1;
            if (mutex2.mo15604g(this) != coroutineSingletons) {
                str = str4;
                mutex3 = mutex2;
            }
            return coroutineSingletons;
        }
        if (r4 != 1) {
            if (r4 == 2) {
                str3 = (String) this.f12312e;
                Mutex mutex7 = (Mutex) this.f12311d;
                AbstractC3244b.m14748b(obj);
                mutex4 = mutex7;
                interfaceC1730n = new InterfaceC1730n.a(str3);
                mutex = mutex4;
                mutex.mo15605p(null);
                return interfaceC1730n;
            }
            if (r4 != 3) {
                if (r4 != 4) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interfaceC1730n2 = (InterfaceC1730n) this.f12314v;
                Mutex mutex8 = (Mutex) this.f12311d;
                AbstractC3244b.m14748b(obj);
                mutex6 = mutex8;
                interfaceC1730n = interfaceC1730n2;
                mutex = mutex6;
                mutex.mo15605p(null);
                return interfaceC1730n;
            }
            boolean z = this.f12305B;
            SessionEndReason sessionEndReason2 = (SessionEndReason) this.f12314v;
            String str5 = (String) this.f12313i;
            SessionCoordinator sessionCoordinator2 = (SessionCoordinator) this.f12312e;
            Mutex mutex9 = (Mutex) this.f12311d;
            try {
                AbstractC3244b.m14748b(obj);
                sessionEndReason = sessionEndReason2;
                m5446j1 = z;
                mutex5 = mutex9;
                sessionCoordinator = sessionCoordinator2;
                str = str5;
                m15243g = obj;
                m5262f = C1724h.m5262f((String) m15243g, str);
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                e = e4;
                r4 = mutex9;
                RefreshCause m17369a = o35.m17369a(null, e);
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#gRPC token refresh failed cause=" + m17369a.getLabel() + " type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) null, 4, (Object) null);
                interfaceC1730n = InterfaceC1730n.b.f11952a;
                mutex = r4;
                mutex.mo15605p(null);
                return interfaceC1730n;
            } catch (Throwable th2) {
                th = th2;
                r4 = mutex9;
                r4.mo15605p(null);
                throw th;
            }
            if (m5262f instanceof InterfaceC1730n.c) {
                if (sessionCoordinator.m5425d1() == null) {
                    String token = ((InterfaceC1730n.c) m5262f).getToken();
                    this.f12307M = coroutineScope;
                    this.f12311d = mutex5;
                    this.f12312e = null;
                    this.f12313i = null;
                    this.f12314v = m5262f;
                    this.f12315w = null;
                    this.f12304A = null;
                    this.f12305B = m5446j1;
                    this.f12306L = 4;
                    m5476u12 = sessionCoordinator.m5476u1(str, token, sessionEndReason, this);
                    if (m5476u12 != coroutineSingletons) {
                        interfaceC1730n2 = m5262f;
                        mutex6 = mutex5;
                        interfaceC1730n = interfaceC1730n2;
                        mutex = mutex6;
                        mutex.mo15605p(null);
                        return interfaceC1730n;
                    }
                    return coroutineSingletons;
                }
                sessionCoordinator.m5485x1(str, ((InterfaceC1730n.c) m5262f).getToken());
            }
            interfaceC1730n = m5262f;
            mutex = mutex5;
            mutex.mo15605p(null);
            return interfaceC1730n;
        }
        SessionEndReason sessionEndReason3 = (SessionEndReason) this.f12314v;
        str = (String) this.f12313i;
        sessionCoordinator = (SessionCoordinator) this.f12312e;
        Mutex mutex10 = (Mutex) this.f12311d;
        AbstractC3244b.m14748b(obj);
        sessionEndReason = sessionEndReason3;
        mutex3 = mutex10;
        xk6 m5557g = sessionCoordinator.supabaseProvider.m5557g();
        if (m5557g != null) {
            if (k45.m14535b(k45.m14534a(m5557g), System.currentTimeMillis())) {
                m5557g = null;
            }
            if (m5557g != null) {
                str2 = m5557g.f42502a;
                m5265i = C1724h.m5265i(str, str2);
                if (m5265i != null) {
                    m5446j1 = sessionCoordinator.m5446j1(str);
                    NonCancellable nonCancellable = NonCancellable.f28653d;
                    SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1 sessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1 = new SessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1(sessionCoordinator, m5446j1, null);
                    this.f12307M = coroutineScope;
                    this.f12311d = mutex3;
                    this.f12312e = sessionCoordinator;
                    this.f12313i = str;
                    this.f12314v = sessionEndReason;
                    this.f12315w = null;
                    this.f12304A = null;
                    this.f12305B = m5446j1;
                    this.f12306L = 3;
                    m15243g = BuildersKt.m15243g(nonCancellable, sessionCoordinator$refreshSupabaseToken$2$1$rotatedToken$1, this);
                    mutex5 = mutex3;
                    if (m15243g == coroutineSingletons) {
                    }
                    m5262f = C1724h.m5262f((String) m15243g, str);
                    if (m5262f instanceof InterfaceC1730n.c) {
                    }
                    interfaceC1730n = m5262f;
                    mutex = mutex5;
                    mutex.mo15605p(null);
                    return interfaceC1730n;
                }
                this.f12307M = coroutineScope;
                this.f12311d = mutex3;
                this.f12312e = m5265i;
                this.f12313i = null;
                this.f12314v = null;
                this.f12306L = 2;
                m5476u1 = sessionCoordinator.m5476u1(str, m5265i, sessionEndReason, this);
                if (m5476u1 != coroutineSingletons) {
                    str3 = m5265i;
                    mutex4 = mutex3;
                    interfaceC1730n = new InterfaceC1730n.a(str3);
                    mutex = mutex4;
                    mutex.mo15605p(null);
                    return interfaceC1730n;
                }
                return coroutineSingletons;
            }
        }
        str2 = null;
        m5265i = C1724h.m5265i(str, str2);
        if (m5265i != null) {
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$refreshTokenBlocking$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.workos.SessionEndReason;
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
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$refreshTokenBlocking$1", m19201f = "SessionCoordinator.kt", m19202l = {236}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$refreshTokenBlocking$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {

    /* renamed from: d */
    int f12319d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12320e;

    /* renamed from: i */
    final /* synthetic */ String f12321i;

    /* renamed from: v */
    final /* synthetic */ SessionEndReason f12322v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$refreshTokenBlocking$1(SessionCoordinator sessionCoordinator, String str, SessionEndReason sessionEndReason, nv0<? super SessionCoordinator$refreshTokenBlocking$1> nv0Var) {
        super(2, nv0Var);
        this.f12320e = sessionCoordinator;
        this.f12321i = str;
        this.f12322v = sessionEndReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$refreshTokenBlocking$1(this.f12320e, this.f12321i, this.f12322v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((SessionCoordinator$refreshTokenBlocking$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12319d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12320e;
            String str = this.f12321i;
            SessionEndReason sessionEndReason = this.f12322v;
            this.f12319d = 1;
            obj = sessionCoordinator.m5493D1(str, sessionEndReason, this);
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
        return ((InterfaceC1730n) obj).getToken();
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$refreshWorkOsPrimaryMetadata$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1836, 1859}, m19203m = "refreshWorkOsPrimaryMetadata", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$refreshWorkOsPrimaryMetadata$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12323A;

    /* renamed from: B */
    /* synthetic */ Object f12324B;

    /* renamed from: L */
    final /* synthetic */ SessionCoordinator f12325L;

    /* renamed from: M */
    int f12326M;

    /* renamed from: d */
    Object f12327d;

    /* renamed from: e */
    Object f12328e;

    /* renamed from: i */
    Object f12329i;

    /* renamed from: v */
    Object f12330v;

    /* renamed from: w */
    Object f12331w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$refreshWorkOsPrimaryMetadata$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$refreshWorkOsPrimaryMetadata$1> nv0Var) {
        super(nv0Var);
        this.f12325L = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5371I1;
        this.f12324B = obj;
        this.f12326M |= Integer.MIN_VALUE;
        m5371I1 = this.f12325L.m5371I1(null, this);
        return m5371I1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$registerDevice$2.java =====
package com.wispr.auth.session;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.RegisterDeviceRequest;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$registerDevice$2", m19201f = "SessionCoordinator.kt", m19202l = {1964}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$registerDevice$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12332d;

    /* renamed from: e */
    Object f12333e;

    /* renamed from: i */
    int f12334i;

    /* renamed from: v */
    private /* synthetic */ Object f12335v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12336w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$registerDevice$2(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$registerDevice$2> nv0Var) {
        super(2, nv0Var);
        this.f12336w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$registerDevice$2 sessionCoordinator$registerDevice$2 = new SessionCoordinator$registerDevice$2(this.f12336w, nv0Var);
        sessionCoordinator$registerDevice$2.f12335v = obj;
        return sessionCoordinator$registerDevice$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$registerDevice$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        UserManagementApi userManagementApi;
        Object registerDevice;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12335v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12334i;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                context = this.f12336w.context;
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (string != null && !StringsKt.m15169N(string)) {
                    String str = Build.MANUFACTURER;
                    str.getClass();
                    String str2 = Build.MODEL;
                    str2.getClass();
                    String str3 = Build.VERSION.RELEASE;
                    str3.getClass();
                    RegisterDeviceRequest registerDeviceRequest = new RegisterDeviceRequest(string, "android", str, str2, "Android", str3, null, null, null, null, null, 1984, null);
                    userManagementApi = this.f12336w.userManagementService;
                    this.f12335v = coroutineScope;
                    this.f12332d = null;
                    this.f12333e = null;
                    this.f12334i = 1;
                    registerDevice = userManagementApi.registerDevice(registerDeviceRequest, this);
                    if (registerDevice == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "Device registration skipped: ANDROID_ID unavailable", (Throwable) null, 4, (Object) null);
                return Unit.f27308a;
            }
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            registerDevice = obj;
            n55 n55Var = (n55) registerDevice;
            if (n55Var.f31929a.f33011U) {
                this.f12336w.deviceRegistered = true;
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Device registered successfully");
            } else {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "Device registration failed: HTTP " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
            }
        } catch (Exception e) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("Device registration error: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$renewWorkOsPrimaryIfNeeded$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {813}, m19203m = "renewWorkOsPrimaryIfNeeded", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$renewWorkOsPrimaryIfNeeded$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12337A;

    /* renamed from: d */
    long f12338d;

    /* renamed from: e */
    Object f12339e;

    /* renamed from: i */
    boolean f12340i;

    /* renamed from: v */
    /* synthetic */ Object f12341v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12342w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$renewWorkOsPrimaryIfNeeded$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$renewWorkOsPrimaryIfNeeded$1> nv0Var) {
        super(nv0Var);
        this.f12342w = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12341v = obj;
        this.f12337A |= Integer.MIN_VALUE;
        return this.f12342w.m5496L1(0L, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$requestRefresh$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.BearerRefresher;
import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.RequestRefreshReason;
import com.wispr.auth.workos.SessionEndReason;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14736d2 = {"", "stale", "Lcom/wispr/auth/RequestRefreshReason;", "reason", "Lcom/wispr/auth/n;", "<anonymous>", "(Ljava/lang/String;Lcom/wispr/auth/RequestRefreshReason;)Lcom/wispr/auth/n;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$requestRefresh$1", m19201f = "SessionCoordinator.kt", m19202l = {177, 178}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$requestRefresh$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    int f12343d;

    /* renamed from: e */
    /* synthetic */ Object f12344e;

    /* renamed from: i */
    /* synthetic */ Object f12345i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12346v;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$requestRefresh$1$a */
    public static final /* synthetic */ class C1752a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12347a;

        static {
            int[] iArr = new int[BearerRefresher.values().length];
            try {
                iArr[BearerRefresher.f11807d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BearerRefresher.f11808e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12347a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$requestRefresh$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$requestRefresh$1> nv0Var) {
        super(3, nv0Var);
        this.f12346v = sessionCoordinator;
    }

    @Override // p000.u52
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object invoke(String str, RequestRefreshReason requestRefreshReason, nv0<? super InterfaceC1730n> nv0Var) {
        SessionCoordinator$requestRefresh$1 sessionCoordinator$requestRefresh$1 = new SessionCoordinator$requestRefresh$1(this.f12346v, nv0Var);
        sessionCoordinator$requestRefresh$1.f12344e = str;
        sessionCoordinator$requestRefresh$1.f12345i = requestRefreshReason;
        return sessionCoordinator$requestRefresh$1.invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r9 == r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r9 == r7) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.f12344e;
        RequestRefreshReason requestRefreshReason = (RequestRefreshReason) this.f12345i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12343d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                InterfaceC1730n interfaceC1730n = (InterfaceC1730n) obj;
                return interfaceC1730n == null ? InterfaceC1730n.b.f11952a : interfaceC1730n;
            }
            if (i == 2) {
                AbstractC3244b.m14748b(obj);
                return (InterfaceC1730n) obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        int i2 = C1752a.f12347a[requestRefreshReason.getRefresher().ordinal()];
        if (i2 == 1) {
            SessionCoordinator sessionCoordinator = this.f12346v;
            this.f12344e = null;
            this.f12345i = null;
            this.f12343d = 1;
            obj = SessionCoordinator.m5416a2(sessionCoordinator, str, false, this, 2, null);
        } else {
            if (i2 != 2) {
                ra0.m18540d();
                return null;
            }
            SessionCoordinator sessionCoordinator2 = this.f12346v;
            SessionEndReason sessionEndReason = SessionEndReason.f12539w;
            this.f12344e = null;
            this.f12345i = null;
            this.f12343d = 2;
            obj = sessionCoordinator2.m5363F1(str, sessionEndReason, this);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$requestRefreshReasonFor$2.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class SessionCoordinator$requestRefreshReasonFor$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public SessionCoordinator$requestRefreshReasonFor$2(Object obj) {
        super(0, obj, SessionCoordinator.class, "sessionResumeEnabled", "sessionResumeEnabled()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean m5430e2;
        m5430e2 = ((SessionCoordinator) this.receiver).m5430e2();
        return Boolean.valueOf(m5430e2);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$resetAnalyticsIdentity$1.java =====
package com.wispr.auth.session;

import com.wispr.analytics.AnalyticsInteractor;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$resetAnalyticsIdentity$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$resetAnalyticsIdentity$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12348d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12349e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$resetAnalyticsIdentity$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$resetAnalyticsIdentity$1> nv0Var) {
        super(2, nv0Var);
        this.f12349e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$resetAnalyticsIdentity$1(this.f12349e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$resetAnalyticsIdentity$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f12348d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        x63Var = this.f12349e.analyticsInteractor;
        ((AnalyticsInteractor) ((te1) x63Var).get()).reset();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$restoreDormantPrimary$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {640, 643, 648, 650}, m19203m = "restoreDormantPrimary", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$restoreDormantPrimary$1 extends ContinuationImpl {

    /* renamed from: d */
    int f12350d;

    /* renamed from: e */
    Object f12351e;

    /* renamed from: i */
    /* synthetic */ Object f12352i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12353v;

    /* renamed from: w */
    int f12354w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$restoreDormantPrimary$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$restoreDormantPrimary$1> nv0Var) {
        super(nv0Var);
        this.f12353v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5393Q1;
        this.f12352i = obj;
        this.f12354w |= Integer.MIN_VALUE;
        m5393Q1 = this.f12353v.m5393Q1(this);
        return m5393Q1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$restoreDormantPrimary$2.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.StoredPrimaryState;
import com.wispr.auth.workos.WorkOsSessionDelegate;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/auth/workos/StoredPrimaryState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$restoreDormantPrimary$2", m19201f = "SessionCoordinator.kt", m19202l = {643}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$restoreDormantPrimary$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super StoredPrimaryState>, Object> {

    /* renamed from: d */
    int f12355d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$restoreDormantPrimary$2(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$restoreDormantPrimary$2> nv0Var) {
        super(2, nv0Var);
        this.f12356e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$restoreDormantPrimary$2(this.f12356e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super StoredPrimaryState> nv0Var) {
        return ((SessionCoordinator$restoreDormantPrimary$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12355d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        x63Var = this.f12356e.workOsSessionDelegate;
        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
        this.f12355d = 1;
        Object m5656M = workOsSessionDelegate.m5656M(this);
        return m5656M == coroutineSingletons ? coroutineSingletons : m5656M;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$restoreDormantPrimary$session$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.WorkOsSessionDelegate;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.kw6;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkw6;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkw6;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$restoreDormantPrimary$session$1", m19201f = "SessionCoordinator.kt", m19202l = {640}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$restoreDormantPrimary$session$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super kw6>, Object> {

    /* renamed from: d */
    int f12357d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12358e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$restoreDormantPrimary$session$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$restoreDormantPrimary$session$1> nv0Var) {
        super(2, nv0Var);
        this.f12358e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$restoreDormantPrimary$session$1(this.f12358e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super kw6> nv0Var) {
        return ((SessionCoordinator$restoreDormantPrimary$session$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12357d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        x63Var = this.f12358e.workOsSessionDelegate;
        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
        this.f12357d = 1;
        Object m5650F = workOsSessionDelegate.m5650F(this);
        return m5650F == coroutineSingletons ? coroutineSingletons : m5650F;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$restoreMigratedPrimary$3.java =====
package com.wispr.auth.session;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.WorkOsPrimaryArm;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.bw6;
import p000.kw6;
import p000.n53;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$restoreMigratedPrimary$3", m19201f = "SessionCoordinator.kt", m19202l = {1340}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$restoreMigratedPrimary$3 extends SuspendLambda implements Function1<nv0<? super String>, Object> {

    /* renamed from: d */
    int f12359d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12360e;

    /* renamed from: i */
    final /* synthetic */ kw6 f12361i;

    /* renamed from: v */
    final /* synthetic */ String f12362v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$restoreMigratedPrimary$3(SessionCoordinator sessionCoordinator, kw6 kw6Var, String str, nv0<? super SessionCoordinator$restoreMigratedPrimary$3> nv0Var) {
        super(1, nv0Var);
        this.f12360e = sessionCoordinator;
        this.f12361i = kw6Var;
        this.f12362v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$restoreMigratedPrimary$3(this.f12360e, this.f12361i, this.f12362v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super String> nv0Var) {
        return ((SessionCoordinator$restoreMigratedPrimary$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        n53 n53Var;
        x63 x63Var;
        SessionCoordinator$restoreMigratedPrimary$3 sessionCoordinator$restoreMigratedPrimary$3;
        x63 x63Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12359d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            atomicReference = this.f12360e.migratePrimaryCoolOffUserId;
            atomicReference.set(this.f12361i.m15748j());
            n53Var = this.f12360e.workOsPrimaryArm;
            n53Var.m16852e();
            x63Var = this.f12360e.workOsSessionDelegate;
            Object obj2 = ((te1) x63Var).get();
            obj2.getClass();
            WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) obj2;
            SessionEndReason sessionEndReason = SessionEndReason.f12533B;
            String variant = WorkOsPrimaryArm.f12606i.getVariant();
            this.f12359d = 1;
            sessionCoordinator$restoreMigratedPrimary$3 = this;
            if (WorkOsSessionDelegate.m5632H(workOsSessionDelegate, sessionEndReason, 0L, null, false, variant, sessionCoordinator$restoreMigratedPrimary$3, 14, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            sessionCoordinator$restoreMigratedPrimary$3 = this;
        }
        x63Var2 = sessionCoordinator$restoreMigratedPrimary$3.f12360e.analyticsInteractor;
        Object obj3 = ((te1) x63Var2).get();
        obj3.getClass();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj3, bw6.REVERTED, WorkOsPrimaryArm.f12606i.getVariant(), bw6.KILL_SWITCH, null, null, null, 56, null);
        return sessionCoordinator$restoreMigratedPrimary$3.f12362v;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1414, 1426}, m19203m = "restoreOrKeepWorkOsPrimaryToken", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1 extends ContinuationImpl {

    /* renamed from: d */
    int f12363d;

    /* renamed from: e */
    /* synthetic */ Object f12364e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12365i;

    /* renamed from: v */
    int f12366v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1> nv0Var) {
        super(nv0Var);
        this.f12365i = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12364e = obj;
        this.f12366v |= Integer.MIN_VALUE;
        return this.f12365i.m5402T1(this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$retryUnreadablePrimaryRestore$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {600, 601}, m19203m = "retryUnreadablePrimaryRestore", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$retryUnreadablePrimaryRestore$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12367d;

    /* renamed from: e */
    /* synthetic */ Object f12368e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12369i;

    /* renamed from: v */
    int f12370v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$retryUnreadablePrimaryRestore$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$retryUnreadablePrimaryRestore$1> nv0Var) {
        super(nv0Var);
        this.f12369i = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5404U1;
        this.f12368e = obj;
        this.f12370v |= Integer.MIN_VALUE;
        m5404U1 = this.f12369i.m5404U1(this);
        return m5404U1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$reviveDormantSupabase$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1109, 1122, 1129}, m19203m = "reviveDormantSupabase", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$reviveDormantSupabase$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12371d;

    /* renamed from: e */
    Object f12372e;

    /* renamed from: i */
    /* synthetic */ Object f12373i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12374v;

    /* renamed from: w */
    int f12375w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$reviveDormantSupabase$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$reviveDormantSupabase$1> nv0Var) {
        super(nv0Var);
        this.f12374v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5406V1;
        this.f12373i = obj;
        this.f12375w |= Integer.MIN_VALUE;
        m5406V1 = this.f12374v.m5406V1(null, this);
        return m5406V1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$reviveDormantSupabase$settled$1.java =====
package com.wispr.auth.session;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import p000.bj5;
import p000.dj5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zi5;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Ldj5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ldj5;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$reviveDormantSupabase$settled$1", m19201f = "SessionCoordinator.kt", m19202l = {1130}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$reviveDormantSupabase$settled$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super dj5>, Object> {

    /* renamed from: d */
    int f12376d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12377e;

    @Metadata(m14735d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Ldj5;", "it", "", "<anonymous>", "(Ldj5;)Z"}, m14737k = 3, m14738mv = {2, 4, 0})
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$reviveDormantSupabase$settled$1$1", m19201f = "SessionCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$reviveDormantSupabase$settled$1$1 */
    public static final class C17531 extends SuspendLambda implements Function2<dj5, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        int f12378d;

        /* renamed from: e */
        /* synthetic */ Object f12379e;

        public C17531(nv0<? super C17531> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17531 c17531 = new C17531(nv0Var);
            c17531.f12379e = obj;
            return c17531;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dj5 dj5Var, nv0<? super Boolean> nv0Var) {
            return ((C17531) create(dj5Var, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            dj5 dj5Var = (dj5) this.f12379e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12378d == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf((dj5Var instanceof zi5) || (dj5Var instanceof bj5));
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$reviveDormantSupabase$settled$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$reviveDormantSupabase$settled$1> nv0Var) {
        super(2, nv0Var);
        this.f12377e = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$reviveDormantSupabase$settled$1(this.f12377e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super dj5> nv0Var) {
        return ((SessionCoordinator$reviveDormantSupabase$settled$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12376d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        Flow<dj5> m5562m = this.f12377e.supabaseProvider.m5562m();
        C17531 c17531 = new C17531(null);
        this.f12376d = 1;
        Object m15477t = FlowKt.m15477t(m5562m, c17531, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$rollbackWorkOsSession$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1660}, m19203m = "rollbackWorkOsSession", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$rollbackWorkOsSession$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12380d;

    /* renamed from: e */
    Object f12381e;

    /* renamed from: i */
    /* synthetic */ Object f12382i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12383v;

    /* renamed from: w */
    int f12384w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$rollbackWorkOsSession$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$rollbackWorkOsSession$1> nv0Var) {
        super(nv0Var);
        this.f12383v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12382i = obj;
        this.f12384w |= Integer.MIN_VALUE;
        return this.f12383v.m5500W1(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$rollbackWorkOsSession$3.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$rollbackWorkOsSession$3", m19201f = "SessionCoordinator.kt", m19202l = {1664}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$rollbackWorkOsSession$3 extends SuspendLambda implements Function1<nv0<? super Boolean>, Object> {

    /* renamed from: d */
    Object f12385d;

    /* renamed from: e */
    int f12386e;

    /* renamed from: i */
    final /* synthetic */ SessionCoordinator f12387i;

    /* renamed from: v */
    final /* synthetic */ SessionEndReason f12388v;

    /* renamed from: w */
    final /* synthetic */ SessionEndReason f12389w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$rollbackWorkOsSession$3(SessionCoordinator sessionCoordinator, SessionEndReason sessionEndReason, SessionEndReason sessionEndReason2, nv0<? super SessionCoordinator$rollbackWorkOsSession$3> nv0Var) {
        super(1, nv0Var);
        this.f12387i = sessionCoordinator;
        this.f12388v = sessionEndReason;
        this.f12389w = sessionEndReason2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new SessionCoordinator$rollbackWorkOsSession$3(this.f12387i, this.f12388v, this.f12389w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Boolean> nv0Var) {
        return ((SessionCoordinator$rollbackWorkOsSession$3) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String m5377K1;
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12386e;
        if (i != 0) {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            return obj;
        }
        AbstractC3244b.m14748b(obj);
        m5377K1 = this.f12387i.m5377K1();
        x63Var = this.f12387i.workOsSessionDelegate;
        Object obj2 = ((te1) x63Var).get();
        obj2.getClass();
        SessionEndReason sessionEndReason = this.f12388v;
        SessionEndReason sessionEndReason2 = this.f12389w;
        this.f12385d = null;
        this.f12386e = 1;
        Object m5632H = WorkOsSessionDelegate.m5632H((WorkOsSessionDelegate) obj2, sessionEndReason, 0L, sessionEndReason2, false, m5377K1, this, 10, null);
        return m5632H == coroutineSingletons ? coroutineSingletons : m5632H;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {841, 878, 888}, m19203m = "rotateWorkOsPrimaryBearerOrNull", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 extends ContinuationImpl {

    /* renamed from: A */
    boolean f12390A;

    /* renamed from: B */
    /* synthetic */ Object f12391B;

    /* renamed from: L */
    final /* synthetic */ SessionCoordinator f12392L;

    /* renamed from: M */
    int f12393M;

    /* renamed from: d */
    Object f12394d;

    /* renamed from: e */
    Object f12395e;

    /* renamed from: i */
    Object f12396i;

    /* renamed from: v */
    Object f12397v;

    /* renamed from: w */
    Object f12398w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1> nv0Var) {
        super(nv0Var);
        this.f12392L = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5413Z1;
        this.f12391B = obj;
        this.f12393M |= Integer.MIN_VALUE;
        m5413Z1 = this.f12392L.m5413Z1(null, false, this);
        return m5413Z1;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$runMigration$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1212, 1225, 1228, 1244}, m19203m = "runMigration", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$runMigration$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12399A;

    /* renamed from: B */
    int f12400B;

    /* renamed from: L */
    boolean f12401L;

    /* renamed from: M */
    /* synthetic */ Object f12402M;

    /* renamed from: N */
    final /* synthetic */ SessionCoordinator f12403N;

    /* renamed from: O */
    int f12404O;

    /* renamed from: d */
    Object f12405d;

    /* renamed from: e */
    Object f12406e;

    /* renamed from: i */
    Object f12407i;

    /* renamed from: v */
    Object f12408v;

    /* renamed from: w */
    Object f12409w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$runMigration$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$runMigration$1> nv0Var) {
        super(nv0Var);
        this.f12403N = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5426d2;
        this.f12402M = obj;
        this.f12404O |= Integer.MIN_VALUE;
        m5426d2 = this.f12403N.m5426d2(null, this);
        return m5426d2;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$signOut$2.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C3958zu;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$signOut$2", m19201f = "SessionCoordinator.kt", m19202l = {2005, 2009, 2016, 2017, 2024}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$signOut$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    final /* synthetic */ boolean f12410A;

    /* renamed from: B */
    final /* synthetic */ Function0<Unit> f12411B;

    /* renamed from: d */
    int f12412d;

    /* renamed from: e */
    boolean f12413e;

    /* renamed from: i */
    int f12414i;

    /* renamed from: v */
    private /* synthetic */ Object f12415v;

    /* renamed from: w */
    final /* synthetic */ SessionCoordinator f12416w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$signOut$2(SessionCoordinator sessionCoordinator, boolean z, Function0<Unit> function0, nv0<? super SessionCoordinator$signOut$2> nv0Var) {
        super(2, nv0Var);
        this.f12416w = sessionCoordinator;
        this.f12410A = z;
        this.f12411B = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$signOut$2 sessionCoordinator$signOut$2 = new SessionCoordinator$signOut$2(this.f12416w, this.f12410A, this.f12411B, nv0Var);
        sessionCoordinator$signOut$2.f12415v = obj;
        return sessionCoordinator$signOut$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$signOut$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(1:(1:(1:(1:(1:(3:8|9|10)(2:12|13))(2:14|15))(3:18|(1:20)|15))(7:22|23|24|25|(1:27)|(0)|15))(1:32))(13:45|(2:47|(1:49))|50|(11:52|(1:54)|56|57|(3:59|(1:61)|17)|34|35|(1:37)(1:42)|38|(5:40|25|(0)|(0)|15)|17)|62|57|(0)|34|35|(0)(0)|38|(0)|17)|33|34|35|(0)(0)|38|(0)|17|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0136, code lost:
    
        if (r14.emit(null, r13) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0121, code lost:
    
        if (r14.m5568s(r13) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x010a, code lost:
    
        if (r14.m5666t(r13) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cf, code lost:
    
        r5 = r14;
        r14 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0085, code lost:
    
        if (((com.wispr.analytics.AnalyticsInteractor) ((p000.te1) r14).get()).isWorkosCapableAuthEnabled() != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:35:0x00ae, B:38:0x00ba, B:42:0x00b8), top: B:34:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        boolean m5561l;
        int i2;
        x63 x63Var;
        int i3;
        SessionCoordinator sessionCoordinator;
        SessionEndReason sessionEndReason;
        SessionEndReason sessionEndReason2;
        boolean z2;
        int i4;
        x63 x63Var2;
        AtomicBoolean atomicBoolean;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12415v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i5 = this.f12414i;
        if (i5 == 0) {
            AbstractC3244b.m14748b(obj);
            z = this.f12416w.supabaseSpanOpen;
            if (z) {
                this.f12416w.supabaseSpanOpen = false;
                if (!this.f12410A) {
                    this.f12416w.m5359E0(C3958zu.f44763t);
                }
            }
            if (this.f12410A) {
                if (this.f12416w.m5425d1() == null) {
                    x63Var = this.f12416w.analyticsInteractor;
                }
                i = 1;
                m5561l = this.f12416w.supabaseProvider.m5561l();
                if (m5561l) {
                    SupabaseProvider supabaseProvider = this.f12416w.supabaseProvider;
                    this.f12415v = coroutineScope;
                    this.f12412d = i;
                    this.f12413e = m5561l;
                    this.f12414i = 1;
                    if (supabaseProvider.m5558h(this) != coroutineSingletons) {
                        i2 = i;
                    }
                    return coroutineSingletons;
                }
                sessionCoordinator = this.f12416w;
                sessionEndReason = SessionEndReason.f12536e;
                sessionEndReason2 = this.f12410A ? sessionEndReason : SessionEndReason.f12537i;
                this.f12415v = coroutineScope;
                this.f12412d = i;
                this.f12413e = m5561l;
                this.f12414i = 2;
                if (sessionCoordinator.m5500W1(sessionEndReason, sessionEndReason2, this) != coroutineSingletons) {
                    i3 = i;
                    z2 = m5561l;
                    i4 = i3;
                    if (i4 != 0) {
                    }
                    if (!z2) {
                    }
                    MutableStateFlow mutableStateFlow = this.f12416w._userMetadataStateFlow;
                    this.f12415v = null;
                    this.f12412d = i4;
                    this.f12413e = z2;
                    this.f12414i = 5;
                }
                return coroutineSingletons;
            }
            i = 0;
            m5561l = this.f12416w.supabaseProvider.m5561l();
            if (m5561l) {
            }
            sessionCoordinator = this.f12416w;
            sessionEndReason = SessionEndReason.f12536e;
            if (this.f12410A) {
            }
            this.f12415v = coroutineScope;
            this.f12412d = i;
            this.f12413e = m5561l;
            this.f12414i = 2;
            if (sessionCoordinator.m5500W1(sessionEndReason, sessionEndReason2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i5 == 1) {
            m5561l = this.f12413e;
            i2 = this.f12412d;
            AbstractC3244b.m14748b(obj);
        } else if (i5 == 2) {
            m5561l = this.f12413e;
            i3 = this.f12412d;
            try {
                AbstractC3244b.m14748b(obj);
            } catch (Exception e) {
                Exception e2 = e;
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("#workos rollback failed on sign-out type=", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                z2 = m5561l;
                i4 = i3;
                if (i4 != 0) {
                }
                if (!z2) {
                }
                MutableStateFlow mutableStateFlow2 = this.f12416w._userMetadataStateFlow;
                this.f12415v = null;
                this.f12412d = i4;
                this.f12413e = z2;
                this.f12414i = 5;
            }
            z2 = m5561l;
            i4 = i3;
            if (i4 != 0) {
                x63Var2 = this.f12416w.workOsSessionDelegate;
                WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var2).get();
                this.f12415v = null;
                this.f12412d = i4;
                this.f12413e = z2;
                this.f12414i = 3;
            }
            if (!z2) {
            }
            MutableStateFlow mutableStateFlow22 = this.f12416w._userMetadataStateFlow;
            this.f12415v = null;
            this.f12412d = i4;
            this.f12413e = z2;
            this.f12414i = 5;
        } else if (i5 == 3) {
            z2 = this.f12413e;
            i4 = this.f12412d;
            AbstractC3244b.m14748b(obj);
            if (!z2) {
                SupabaseProvider supabaseProvider2 = this.f12416w.supabaseProvider;
                this.f12415v = null;
                this.f12412d = i4;
                this.f12413e = z2;
                this.f12414i = 4;
            }
            MutableStateFlow mutableStateFlow222 = this.f12416w._userMetadataStateFlow;
            this.f12415v = null;
            this.f12412d = i4;
            this.f12413e = z2;
            this.f12414i = 5;
        } else {
            if (i5 != 4) {
                if (i5 != 5) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                this.f12416w.deviceRegistered = false;
                atomicBoolean = this.f12416w.pendingFreshSignIn;
                atomicBoolean.set(false);
                this.f12411B.invoke();
                this.f12416w._accessTokenStateFlow.setValue(null);
                this.f12416w._authStatusStateFlow.setValue(InterfaceC3808vu.b.f40694a);
                return Unit.f27308a;
            }
            z2 = this.f12413e;
            i4 = this.f12412d;
            AbstractC3244b.m14748b(obj);
            MutableStateFlow mutableStateFlow2222 = this.f12416w._userMetadataStateFlow;
            this.f12415v = null;
            this.f12412d = i4;
            this.f12413e = z2;
            this.f12414i = 5;
        }
        i = i2;
        sessionCoordinator = this.f12416w;
        sessionEndReason = SessionEndReason.f12536e;
        if (this.f12410A) {
        }
        this.f12415v = coroutineScope;
        this.f12412d = i;
        this.f12413e = m5561l;
        this.f12414i = 2;
        if (sessionCoordinator.m5500W1(sessionEndReason, sessionEndReason2, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$startWorkOsRenewalSweep$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.u55;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$startWorkOsRenewalSweep$1", m19201f = "SessionCoordinator.kt", m19202l = {1158, 1160, 1163, 1172}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$startWorkOsRenewalSweep$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12417d;

    /* renamed from: e */
    int f12418e;

    /* renamed from: i */
    private /* synthetic */ Object f12419i;

    /* renamed from: v */
    final /* synthetic */ SessionCoordinator f12420v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$startWorkOsRenewalSweep$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$startWorkOsRenewalSweep$1> nv0Var) {
        super(2, nv0Var);
        this.f12420v = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SessionCoordinator$startWorkOsRenewalSweep$1 sessionCoordinator$startWorkOsRenewalSweep$1 = new SessionCoordinator$startWorkOsRenewalSweep$1(this.f12420v, nv0Var);
        sessionCoordinator$startWorkOsRenewalSweep$1.f12419i = obj;
        return sessionCoordinator$startWorkOsRenewalSweep$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$startWorkOsRenewalSweep$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:65|21|(1:22)|23|24|25|26|(2:28|45)|29|30|(0)|33|(0)|16) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:7|(3:8|9|10)|11|12|13|(1:15)|16) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(900000, r14) == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00da, code lost:
    
        if (r14.m5511l1(r15, r11) == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e3, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0053, code lost:
    
        if (r15.mo15278q0(r14) == r2) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c8 -> B:16:0x010b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00da -> B:11:0x00dd). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SessionCoordinator$startWorkOsRenewalSweep$1 sessionCoordinator$startWorkOsRenewalSweep$1;
        Object m14747a;
        Object m14747a2;
        Throwable m14743b;
        x63 x63Var;
        Throwable m14743b2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12419i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12418e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            CompletableDeferred completableDeferred = this.f12420v.authReady;
            this.f12419i = coroutineScope;
            this.f12418e = 1;
        } else if (i == 1) {
            AbstractC3244b.m14748b(obj);
        } else if (i == 2) {
            AbstractC3244b.m14748b(obj);
            SessionCoordinator sessionCoordinator = this.f12420v;
            try {
            } catch (Throwable th) {
                th = th;
                sessionCoordinator$startWorkOsRenewalSweep$1 = this;
            }
            u55 u55Var = Result.f27295e;
            this.f12419i = coroutineScope;
            this.f12417d = null;
            this.f12418e = 3;
            sessionCoordinator$startWorkOsRenewalSweep$1 = this;
            if (SessionCoordinator.m5381M1(sessionCoordinator, 0L, sessionCoordinator$startWorkOsRenewalSweep$1, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            m14747a2 = Unit.f27308a;
            u55 u55Var2 = Result.f27295e;
            m14743b = Result.m14743b(m14747a2);
            if (m14743b != null) {
            }
            x63Var = sessionCoordinator$startWorkOsRenewalSweep$1.f12420v.workOsSessionDelegate;
            if (((WorkOsSessionDelegate) ((te1) x63Var).get()).m5657N()) {
            }
            this = sessionCoordinator$startWorkOsRenewalSweep$1;
        } else if (i == 3) {
            try {
                AbstractC3244b.m14748b(obj);
                sessionCoordinator$startWorkOsRenewalSweep$1 = this;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                sessionCoordinator$startWorkOsRenewalSweep$1 = this;
                u55 u55Var3 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th3);
                m14743b = Result.m14743b(m14747a2);
                if (m14743b != null) {
                }
                x63Var = sessionCoordinator$startWorkOsRenewalSweep$1.f12420v.workOsSessionDelegate;
                if (((WorkOsSessionDelegate) ((te1) x63Var).get()).m5657N()) {
                }
                this = sessionCoordinator$startWorkOsRenewalSweep$1;
                if (!CoroutineScopeKt.m15290d(coroutineScope)) {
                }
            }
            m14747a2 = Unit.f27308a;
            u55 u55Var22 = Result.f27295e;
            m14743b = Result.m14743b(m14747a2);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("#workos primary renewal tick failed: ", f35.f17688a.getOrCreateKotlinClass(m14743b.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            }
            x63Var = sessionCoordinator$startWorkOsRenewalSweep$1.f12420v.workOsSessionDelegate;
            if (((WorkOsSessionDelegate) ((te1) x63Var).get()).m5657N()) {
                SessionCoordinator sessionCoordinator2 = sessionCoordinator$startWorkOsRenewalSweep$1.f12420v;
                String m5502Y0 = sessionCoordinator2.m5502Y0();
                sessionCoordinator$startWorkOsRenewalSweep$1.f12419i = coroutineScope;
                sessionCoordinator$startWorkOsRenewalSweep$1.f12417d = null;
                sessionCoordinator$startWorkOsRenewalSweep$1.f12418e = 4;
            }
            this = sessionCoordinator$startWorkOsRenewalSweep$1;
        } else {
            if (i != 4) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                AbstractC3244b.m14748b(obj);
                sessionCoordinator$startWorkOsRenewalSweep$1 = this;
            } catch (Throwable th4) {
                Throwable th5 = th4;
                sessionCoordinator$startWorkOsRenewalSweep$1 = this;
                u55 u55Var4 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th5);
                m14743b2 = Result.m14743b(m14747a);
                if (m14743b2 != null) {
                }
                this = sessionCoordinator$startWorkOsRenewalSweep$1;
                if (!CoroutineScopeKt.m15290d(coroutineScope)) {
                }
            }
            m14747a = Unit.f27308a;
            u55 u55Var5 = Result.f27295e;
            m14743b2 = Result.m14743b(m14747a);
            if (m14743b2 != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), db0.m9159i("#workos renewal sweep tick failed: ", f35.f17688a.getOrCreateKotlinClass(m14743b2.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            }
            this = sessionCoordinator$startWorkOsRenewalSweep$1;
        }
        if (!CoroutineScopeKt.m15290d(coroutineScope)) {
            return Unit.f27308a;
        }
        this.f12419i = coroutineScope;
        this.f12417d = null;
        this.f12418e = 2;
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$storePrimaryProfile$1.java =====
package com.wispr.auth.session;

import com.wispr.auth.UserMetadata;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.fw6;
import p000.jv5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$storePrimaryProfile$1", m19201f = "SessionCoordinator.kt", m19202l = {1493}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$storePrimaryProfile$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12421d;

    /* renamed from: e */
    final /* synthetic */ SessionCoordinator f12422e;

    /* renamed from: i */
    final /* synthetic */ UserMetadata f12423i;

    /* renamed from: v */
    final /* synthetic */ String f12424v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$storePrimaryProfile$1(SessionCoordinator sessionCoordinator, UserMetadata userMetadata, String str, nv0<? super SessionCoordinator$storePrimaryProfile$1> nv0Var) {
        super(2, nv0Var);
        this.f12422e = sessionCoordinator;
        this.f12423i = userMetadata;
        this.f12424v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SessionCoordinator$storePrimaryProfile$1(this.f12422e, this.f12423i, this.f12424v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SessionCoordinator$storePrimaryProfile$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12421d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            x63Var = this.f12422e.workOsSessionDelegate;
            WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) x63Var).get();
            jv5 m11445a = fw6.m11445a(this.f12423i, this.f12424v);
            this.f12421d = 1;
            if (workOsSessionDelegate.m5654K(m11445a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SessionCoordinator$supabaseAuthenticatedAction$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1299, 1306, 1316}, m19203m = "supabaseAuthenticatedAction", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$supabaseAuthenticatedAction$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12425A;

    /* renamed from: B */
    /* synthetic */ Object f12426B;

    /* renamed from: L */
    final /* synthetic */ SessionCoordinator f12427L;

    /* renamed from: M */
    int f12428M;

    /* renamed from: d */
    Object f12429d;

    /* renamed from: e */
    Object f12430e;

    /* renamed from: i */
    Object f12431i;

    /* renamed from: v */
    Object f12432v;

    /* renamed from: w */
    boolean f12433w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$supabaseAuthenticatedAction$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$supabaseAuthenticatedAction$1> nv0Var) {
        super(nv0Var);
        this.f12427L = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12426B = obj;
        this.f12428M |= Integer.MIN_VALUE;
        return this.f12427L.m5443i2(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator$updateUserProfile$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SessionCoordinator", m19201f = "SessionCoordinator.kt", m19202l = {1897, 1905, 1919}, m19203m = "updateUserProfile", m19204v = 2)
/* loaded from: classes2.dex */
public final class SessionCoordinator$updateUserProfile$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12437A;

    /* renamed from: B */
    /* synthetic */ Object f12438B;

    /* renamed from: L */
    final /* synthetic */ SessionCoordinator f12439L;

    /* renamed from: M */
    int f12440M;

    /* renamed from: d */
    Object f12441d;

    /* renamed from: e */
    Object f12442e;

    /* renamed from: i */
    Object f12443i;

    /* renamed from: v */
    Object f12444v;

    /* renamed from: w */
    Object f12445w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCoordinator$updateUserProfile$1(SessionCoordinator sessionCoordinator, nv0<? super SessionCoordinator$updateUserProfile$1> nv0Var) {
        super(nv0Var);
        this.f12439L = sessionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12438B = obj;
        this.f12440M |= Integer.MIN_VALUE;
        return this.f12439L.m5512l2(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SessionCoordinator.java =====
package com.wispr.auth.session;

import android.content.Context;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.C1724h;
import com.wispr.auth.InterfaceC1730n;
import com.wispr.auth.PrimaryOnSupabaseAuth;
import com.wispr.auth.RequestRefreshReason;
import com.wispr.auth.SharedRequestRefresh;
import com.wispr.auth.UserMetadata;
import com.wispr.auth.session.InterfaceC1759b;
import com.wispr.auth.session.PrimarySessionLedger;
import com.wispr.auth.workos.InterfaceC1774d;
import com.wispr.auth.workos.InterfaceC1775e;
import com.wispr.auth.workos.InterfaceC1776f;
import com.wispr.auth.workos.SessionEndReason;
import com.wispr.auth.workos.SpentBearerException;
import com.wispr.auth.workos.StoredPrimaryState;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.auth.workos.WorkOsHost;
import com.wispr.auth.workos.WorkOsPrimaryArm;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.auth.workos.WorkOsTokenRotator;
import com.wispr.flow.openapi.apis.AuthenticationApi;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.UserProfile;
import com.wispr.flow.openapi.models.UserProfileResponse;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.transcription.DictationStateManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.C3363c;
import p000.AbstractC2387g;
import p000.C3242ko;
import p000.C3958zu;
import p000.InterfaceC2381fu;
import p000.InterfaceC3808vu;
import p000.a05;
import p000.aj5;
import p000.bj5;
import p000.bv6;
import p000.bw6;
import p000.cj5;
import p000.db0;
import p000.dj5;
import p000.dw6;
import p000.ew6;
import p000.f35;
import p000.fj0;
import p000.fw6;
import p000.h45;
import p000.i45;
import p000.jv5;
import p000.jz2;
import p000.k45;
import p000.kw6;
import p000.l61;
import p000.lf5;
import p000.mq2;
import p000.n53;
import p000.n55;
import p000.nv0;
import p000.o10;
import p000.o55;
import p000.oi5;
import p000.oq2;
import p000.pi5;
import p000.pk6;
import p000.qi5;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.u35;
import p000.u55;
import p000.v45;
import p000.vd3;
import p000.w26;
import p000.x26;
import p000.x63;
import p000.xk6;
import p000.y85;
import p000.zi5;

@Metadata(m14735d1 = {"\u0000þ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 Â\u00022\u00020\u0001:\bÅ\u0001Ë\u0001Ç\u0001É\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\"H\u0080@¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\"¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\"¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\"H\u0086@¢\u0006\u0004\b,\u0010\u001dJ$\u00101\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010/\u001a\u00020.H\u0080@¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\"2\b\b\u0002\u00104\u001a\u000203H\u0086@¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u00020\"2\b\u00107\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b8\u00109J)\u0010>\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0000¢\u0006\u0004\b>\u0010?J\"\u0010A\u001a\u00020\"2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010@\u001a\u00020.H\u0086@¢\u0006\u0004\bA\u0010BJ`\u0010I\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010C\u001a\u0004\u0018\u00010\u001b2\u0006\u0010;\u001a\u00020\u001b2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010E\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010F\u001a\u00020&2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0080@¢\u0006\u0004\bI\u0010JJ\u0011\u0010L\u001a\u0004\u0018\u00010KH\u0000¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bN\u0010\u001fJ\r\u0010O\u001a\u00020&¢\u0006\u0004\bO\u0010(J\u0012\u0010P\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\bP\u0010\u001dJ\u000f\u0010Q\u001a\u0004\u0018\u00010D¢\u0006\u0004\bQ\u0010RJ \u0010U\u001a\u00020&2\u0006\u0010S\u001a\u00020\u001b2\u0006\u0010T\u001a\u00020\u001bH\u0086@¢\u0006\u0004\bU\u0010$J&\u0010Y\u001a\u00020\"2\u0006\u0010V\u001a\u00020&2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\"0WH\u0086@¢\u0006\u0004\bY\u0010ZJ#\u0010\\\u001a\u0004\u0018\u00010\u001b2\u0006\u0010[\u001a\u00020\u001b2\b\b\u0002\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b\\\u0010]J\u0011\u0010^\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b^\u0010\u001fJ\u0019\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010_\u001a\u00020\u001bH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020&H\u0002¢\u0006\u0004\bc\u0010(J\u0019\u0010d\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\"H\u0002¢\u0006\u0004\bf\u0010*J\u000f\u0010g\u001a\u00020\"H\u0002¢\u0006\u0004\bg\u0010*J\u000f\u0010h\u001a\u00020&H\u0002¢\u0006\u0004\bh\u0010(J\u000f\u0010i\u001a\u00020\"H\u0002¢\u0006\u0004\bi\u0010*J\u0010\u0010j\u001a\u00020\"H\u0082@¢\u0006\u0004\bj\u0010\u001dJ\u0010\u0010k\u001a\u00020\"H\u0082@¢\u0006\u0004\bk\u0010\u001dJ\u0010\u0010l\u001a\u00020&H\u0082@¢\u0006\u0004\bl\u0010\u001dJ \u0010p\u001a\u00020&2\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u00020GH\u0082@¢\u0006\u0004\bp\u0010qJ\u0018\u0010s\u001a\u00020\"2\u0006\u0010r\u001a\u00020\u001bH\u0082@¢\u0006\u0004\bs\u00109J\"\u0010t\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\bt\u00102J*\u0010v\u001a\u00020\"2\b\u0010[\u001a\u0004\u0018\u00010\u001b2\u0006\u0010u\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\bv\u0010wJ*\u0010y\u001a\u00020\"2\b\u0010[\u001a\u0004\u0018\u00010\u001b2\u0006\u0010x\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\by\u0010wJ&\u0010{\u001a\u0004\u0018\u0001002\b\u0010[\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010z\u001a\u00020&H\u0082@¢\u0006\u0004\b{\u0010|J$\u0010\u007f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010~\u001a\u00020}2\b\u0010[\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J$\u0010\u0083\u0001\u001a\u00020\"2\u0006\u0010[\u001a\u00020\u001b2\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\"2\u0007\u0010\u0085\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JE\u0010\u008c\u0001\u001a\u00020\"2\u0006\u0010~\u001a\u00020}2\u0006\u0010/\u001a\u00020.2\t\b\u0002\u0010\u0088\u0001\u001a\u00020&2\u0015\u0010\u008b\u0001\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001H\u0082@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JC\u0010\u008e\u0001\u001a\u00020\"2\u0006\u0010~\u001a\u00020}2\u0006\u0010/\u001a\u00020.2\u0007\u0010\u0088\u0001\u001a\u00020&2\u0015\u0010\u008b\u0001\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001H\u0082@¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0087\u0001J\u0011\u0010\u0090\u0001\u001a\u00020\"H\u0002¢\u0006\u0005\b\u0090\u0001\u0010*J\u001b\u0010\u0091\u0001\u001a\u00020\"2\u0006\u0010~\u001a\u00020}H\u0082@¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001bH\u0002¢\u0006\u0005\b\u0093\u0001\u0010eJ\u001b\u0010\u0094\u0001\u001a\u00020\"2\u0006\u0010~\u001a\u00020}H\u0082@¢\u0006\u0006\b\u0094\u0001\u0010\u0092\u0001J\u001d\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010~\u001a\u00020}H\u0082@¢\u0006\u0006\b\u0095\u0001\u0010\u0092\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\"H\u0002¢\u0006\u0005\b\u0096\u0001\u0010*J\u001d\u0010\u0098\u0001\u001a\u00020\"2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0005\b\u0098\u0001\u00109J'\u0010\u009a\u0001\u001a\u00020&2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0082\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J'\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u001b2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0005\b\u009f\u0001\u0010$J.\u0010 \u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u00020G2\u0007\u0010\u009c\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b \u0001\u0010¡\u0001J$\u0010¢\u0001\u001a\u00020\"2\u0006\u0010~\u001a\u00020}2\u0007\u0010\u009c\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0013\u0010¥\u0001\u001a\u00030¤\u0001H\u0082@¢\u0006\u0005\b¥\u0001\u0010\u001dJ#\u0010¦\u0001\u001a\u00030¤\u00012\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u00020GH\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010ª\u0001\u001a\u00020&2\b\u0010©\u0001\u001a\u00030¨\u0001H\u0082@¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001a\u0010¬\u0001\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u001bH\u0002¢\u0006\u0006\b¬\u0001\u0010\u0087\u0001J\u001a\u0010\u00ad\u0001\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u00ad\u0001\u0010\u0087\u0001J#\u0010¯\u0001\u001a\u00020\"2\u0007\u0010®\u0001\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0014\u0010±\u0001\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001c\u0010´\u0001\u001a\u00020\"2\u0007\u0010³\u0001\u001a\u00020&H\u0082@¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0005\b¶\u0001\u0010\u001fJ\u0011\u0010·\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0005\b·\u0001\u0010\u001fJ(\u0010¹\u0001\u001a\u00020&2\b\b\u0002\u0010@\u001a\u00020.2\t\b\u0002\u0010¸\u0001\u001a\u00020&H\u0082@¢\u0006\u0006\b¹\u0001\u0010º\u0001J%\u0010¼\u0001\u001a\u00020&2\t\u0010»\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010u\u001a\u00020\u001bH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J^\u0010¾\u0001\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010C\u001a\u0004\u0018\u00010\u001b2\u0006\u0010;\u001a\u00020\u001b2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010F\u001a\u00020&2\b\u0010H\u001a\u0004\u0018\u00010GH\u0082@¢\u0006\u0005\b¾\u0001\u0010JJQ\u0010¿\u0001\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010H\u001a\u0004\u0018\u00010GH\u0082@¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001b\u0010Â\u0001\u001a\u00020\"2\u0007\u0010Á\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0005\bÂ\u0001\u00109J\u001b\u0010Ã\u0001\u001a\u00020\"2\u0007\u0010®\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\bÃ\u0001\u0010\u0087\u0001J\u0012\u0010Ä\u0001\u001a\u00020\"H\u0082@¢\u0006\u0005\bÄ\u0001\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Ê\u0001R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ê\u0001R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ê\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ú\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\"0Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010å\u0001R\u0018\u0010ì\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R \u0010ð\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R \u0010ò\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ï\u0001R \u0010ô\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ï\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0018\u0010ü\u0001\u001a\u00030ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R \u0010\u0082\u0002\u001a\u00030ý\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0084\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010Ù\u0001R\u0018\u0010\u0088\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0018\u0010\u008c\u0002\u001a\u00030\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0018\u0010\u0090\u0002\u001a\u00030\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R \u0010\u0092\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010ï\u0001R \u0010\u0094\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010}0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0002\u0010ï\u0001R\u0019\u0010\u0096\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010Ù\u0001R\u0018\u0010\u009a\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001c\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u001f\u0010£\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00020\u009f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R$\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00020¤\u00028\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010¦\u0002\u001a\u0006\b§\u0002\u0010¨\u0002R \u0010«\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u009f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010¢\u0002R%\u0010®\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0¤\u00028\u0006¢\u0006\u0010\n\u0006\b¬\u0002\u0010¦\u0002\u001a\u0006\b\u00ad\u0002\u0010¨\u0002R \u0010°\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0\u009f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010¢\u0002R%\u0010³\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0¤\u00028\u0006¢\u0006\u0010\n\u0006\b±\u0002\u0010¦\u0002\u001a\u0006\b²\u0002\u0010¨\u0002R\u001e\u0010·\u0002\u001a\t\u0012\u0004\u0012\u00020\"0´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R#\u0010½\u0002\u001a\t\u0012\u0004\u0012\u00020\"0¸\u00028\u0006¢\u0006\u0010\n\u0006\b¹\u0002\u0010º\u0002\u001a\u0006\b»\u0002\u0010¼\u0002R\u0018\u0010¿\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010\u0099\u0002R\u0018\u0010Á\u0002\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0002\u0010\u001f¨\u0006Ã\u0002"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator;", "", "Landroid/content/Context;", "context", "Lcom/wispr/auth/session/SupabaseProvider;", "supabaseProvider", "Lx63;", "Lcom/wispr/auth/workos/WorkOsSessionDelegate;", "workOsSessionDelegate", "Ln53;", "workOsPrimaryArm", "Lcom/wispr/auth/workos/WorkOsTokenRotator;", "workOsTokenRotator", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "workOsAuthService", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementService", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineDispatcher;", "io", "<init>", "(Landroid/content/Context;Lcom/wispr/auth/session/SupabaseProvider;Lx63;Ln53;Lx63;Lx63;Lx63;Lcom/wispr/flow/openapi/apis/AuthenticationApi;Lcom/wispr/flow/openapi/apis/UserManagementApi;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "s0", "(Lnv0;)Ljava/lang/Object;", "j2", "()Ljava/lang/String;", "accessToken", "refreshToken", "", "f1", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "L0", "", "I0", "()Z", "n1", "()V", "o1", "A0", "staleAccessToken", "Lcom/wispr/auth/workos/SessionEndReason;", "endReason", "Lcom/wispr/auth/n;", "D1", "(Ljava/lang/String;Lcom/wispr/auth/workos/SessionEndReason;Lnv0;)Ljava/lang/Object;", "", "nowEpochMs", "L1", "(JLnv0;)Ljava/lang/Object;", "localUserId", "l1", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "reason", "surface", "Ldw6;", "attempt", "B0", "(Ljava/lang/String;Ljava/lang/String;Ldw6;)V", "primaryEndReason", "W1", "(Lcom/wispr/auth/workos/SessionEndReason;Lcom/wispr/auth/workos/SessionEndReason;Lnv0;)Ljava/lang/Object;", "canonicalUserId", "Lcom/wispr/auth/UserMetadata;", "profile", "markFreshSignIn", "", "sinceExitGeneration", "z1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldw6;Lcom/wispr/auth/UserMetadata;ZLjava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lxk6;", "c1", "()Lxk6;", "Y0", "g1", "Z0", "a1", "()Lcom/wispr/auth/UserMetadata;", "firstName", "lastName", "l2", "clearIpBlock", "Lkotlin/Function0;", "clearSignInState", "f2", "(ZLkotlin/jvm/functions/Function0;Lnv0;)Ljava/lang/Object;", "staleToken", "G1", "(Ljava/lang/String;Lcom/wispr/auth/workos/SessionEndReason;)Ljava/lang/String;", "t0", "published", "Lcom/wispr/auth/RequestRefreshReason;", "N1", "(Ljava/lang/String;)Lcom/wispr/auth/RequestRefreshReason;", "e2", "j1", "(Ljava/lang/String;)Z", "i1", "k1", "T0", "q1", "U1", "J0", "Q1", "Lkw6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "exitGeneration", "v1", "(Lkw6;ILnv0;)Ljava/lang/Object;", "ownerUserId", "K0", "F1", "token", "u1", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/auth/workos/SessionEndReason;Lnv0;)Ljava/lang/Object;", "adoptedToken", "k2", "refusedByServer", "Z1", "(Ljava/lang/String;ZLnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/session/PrimarySessionLedger$a;", "anchor", "m1", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;Ljava/lang/String;)Ljava/lang/String;", "Lcom/wispr/auth/workos/e$e;", "result", "D0", "(Ljava/lang/String;Lcom/wispr/auth/workos/e$e;)V", "refusedToken", "C0", "(Ljava/lang/String;)V", "keepDormantSupabase", "Lkotlin/Function1;", "Lcom/wispr/auth/session/SessionCoordinator$b;", "row", "P0", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;Lcom/wispr/auth/workos/SessionEndReason;ZLkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "M0", "E0", "P1", "p1", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;Lnv0;)Ljava/lang/Object;", "s1", "u0", "V1", "g2", "migratingUserId", "d2", "Lcom/wispr/auth/workos/d$a;", "t1", "(Ljava/lang/String;Lcom/wispr/auth/workos/d$a;)Z", "supabaseToken", "supabaseUserId", "Lcom/wispr/auth/session/SessionCoordinator$d;", "i2", "R1", "(Lkw6;ILjava/lang/String;Lnv0;)Ljava/lang/Object;", "N0", "(Lcom/wispr/auth/session/PrimarySessionLedger$a;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "T1", "x0", "(Lkw6;I)Lcom/wispr/auth/session/SessionCoordinator$c;", "Lcom/wispr/auth/session/SessionCoordinator$c$d;", "restore", "w1", "(Lcom/wispr/auth/session/SessionCoordinator$c$d;Lnv0;)Ljava/lang/Object;", "B1", "C1", "userId", "h2", "(Ljava/lang/String;Lcom/wispr/auth/UserMetadata;)V", "S0", "()Ljava/lang/Long;", "emitSessionExpired", "e1", "(ZLnv0;)Ljava/lang/Object;", "r1", "K1", "endsPrimary", "F0", "(Lcom/wispr/auth/workos/SessionEndReason;ZLnv0;)Ljava/lang/Object;", "expected", "x1", "(Ljava/lang/String;Ljava/lang/String;)Z", "y1", "w0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldw6;Lcom/wispr/auth/UserMetadata;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "expectedUserId", "I1", "h1", "J1", "a", "Landroid/content/Context;", "b", "Lcom/wispr/auth/session/SupabaseProvider;", "c", "Lx63;", "d", "Ln53;", "e", "f", "g", "h", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "i", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "j", "Lkotlinx/coroutines/CoroutineScope;", "k", "Lkotlinx/coroutines/CoroutineDispatcher;", "l", "Z", "supabaseSpanOpen", "Lkotlinx/coroutines/CompletableDeferred;", "m", "Lkotlinx/coroutines/CompletableDeferred;", "authReady", "Lkotlinx/coroutines/sync/Mutex;", "n", "Lkotlinx/coroutines/sync/Mutex;", "tokenRefreshMutex", "Lo10;", "o", "Lo10;", "lastSupabaseSession", "p", "primaryBearer", "Lv45;", "q", "Lv45;", "requestRefreshCooldown", "Ljava/util/concurrent/atomic/AtomicReference;", "r", "Ljava/util/concurrent/atomic/AtomicReference;", "renewTransientBookedFor", "s", "renewStalledBookedFor", "t", "rejectedFreshBookedFor", "Lu35;", "u", "Lu35;", "rejectedBearerBackoff", "Lcom/wispr/auth/SharedRequestRefresh;", "v", "Lcom/wispr/auth/SharedRequestRefresh;", "requestRefresh", "Loq2;", "w", "Loq2;", "V0", "()Loq2;", "authInterceptor", "x", "deviceRegistered", "Lko;", "y", "Lko;", "appsFlyerIdentityReceipts", "Lcom/wispr/auth/session/AppsFlyerIdentitySync;", "z", "Lcom/wispr/auth/session/AppsFlyerIdentitySync;", "appsFlyerIdentitySync", "Lcom/wispr/auth/session/PrimarySessionLedger;", "A", "Lcom/wispr/auth/session/PrimarySessionLedger;", "primaryLedger", "B", "migratePrimaryCoolOffUserId", "C", "killSwitchActing", "D", "primaryRecordUnreadable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "E", "Ljava/util/concurrent/atomic/AtomicBoolean;", "restoreUnreadableBooked", "Lkotlinx/coroutines/Job;", "F", "Lkotlinx/coroutines/Job;", "killSwitchWaiter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lvu;", "G", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_authStatusStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "H", "Lkotlinx/coroutines/flow/StateFlow;", "W0", "()Lkotlinx/coroutines/flow/StateFlow;", "authStatusStateFlow", "I", "_accessTokenStateFlow", "J", "U0", "accessTokenStateFlow", "K", "_userMetadataStateFlow", "L", "b1", "userMetadataStateFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "M", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_sessionExpiredEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "N", "Lkotlinx/coroutines/flow/SharedFlow;", "X0", "()Lkotlinx/coroutines/flow/SharedFlow;", "sessionExpiredEvent", "O", "pendingFreshSignIn", "d1", "workOsPrimaryUserId", "P", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SessionCoordinator {

    /* renamed from: P */
    private static final C1741a f12017P = new C1741a(null);

    /* renamed from: Q */
    @Deprecated
    public static final int f12018Q = 401;

    /* renamed from: R */
    @Deprecated
    public static final long f12019R = 120000;

    /* renamed from: S */
    @Deprecated
    public static final String f12020S = "no_session";

    /* renamed from: T */
    @Deprecated
    public static final long f12021T = 15000;

    /* renamed from: A, reason: from kotlin metadata */
    private final PrimarySessionLedger primaryLedger;

    /* renamed from: B, reason: from kotlin metadata */
    private final AtomicReference<String> migratePrimaryCoolOffUserId;

    /* renamed from: C, reason: from kotlin metadata */
    private final AtomicReference<PrimarySessionLedger.C1735a> killSwitchActing;

    /* renamed from: D, reason: from kotlin metadata */
    private volatile boolean primaryRecordUnreadable;

    /* renamed from: E, reason: from kotlin metadata */
    private final AtomicBoolean restoreUnreadableBooked;

    /* renamed from: F, reason: from kotlin metadata */
    private Job killSwitchWaiter;

    /* renamed from: G, reason: from kotlin metadata */
    private final MutableStateFlow<InterfaceC3808vu> _authStatusStateFlow;

    /* renamed from: H, reason: from kotlin metadata */
    private final StateFlow<InterfaceC3808vu> authStatusStateFlow;

    /* renamed from: I, reason: from kotlin metadata */
    private final MutableStateFlow<String> _accessTokenStateFlow;

    /* renamed from: J, reason: from kotlin metadata */
    private final StateFlow<String> accessTokenStateFlow;

    /* renamed from: K, reason: from kotlin metadata */
    private final MutableStateFlow<UserMetadata> _userMetadataStateFlow;

    /* renamed from: L, reason: from kotlin metadata */
    private final StateFlow<UserMetadata> userMetadataStateFlow;

    /* renamed from: M, reason: from kotlin metadata */
    private final MutableSharedFlow<Unit> _sessionExpiredEvent;

    /* renamed from: N, reason: from kotlin metadata */
    private final SharedFlow<Unit> sessionExpiredEvent;

    /* renamed from: O, reason: from kotlin metadata */
    private final AtomicBoolean pendingFreshSignIn;

    /* renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    private final SupabaseProvider supabaseProvider;

    /* renamed from: c, reason: from kotlin metadata */
    private final x63 workOsSessionDelegate;

    /* renamed from: d, reason: from kotlin metadata */
    private final n53 workOsPrimaryArm;

    /* renamed from: e, reason: from kotlin metadata */
    private final x63 workOsTokenRotator;

    /* renamed from: f, reason: from kotlin metadata */
    private final x63 analyticsInteractor;

    /* renamed from: g, reason: from kotlin metadata */
    private final x63 dictationStateManager;

    /* renamed from: h, reason: from kotlin metadata */
    private final AuthenticationApi workOsAuthService;

    /* renamed from: i, reason: from kotlin metadata */
    private final UserManagementApi userManagementService;

    /* renamed from: j, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* renamed from: k, reason: from kotlin metadata */
    private final CoroutineDispatcher io;

    /* renamed from: l, reason: from kotlin metadata */
    private volatile boolean supabaseSpanOpen;

    /* renamed from: m, reason: from kotlin metadata */
    private final CompletableDeferred<Unit> authReady;

    /* renamed from: n, reason: from kotlin metadata */
    private final Mutex tokenRefreshMutex;

    /* renamed from: o, reason: from kotlin metadata */
    private volatile o10 lastSupabaseSession;

    /* renamed from: p, reason: from kotlin metadata */
    private volatile o10 primaryBearer;

    /* renamed from: q, reason: from kotlin metadata */
    private final v45 requestRefreshCooldown;

    /* renamed from: r, reason: from kotlin metadata */
    private final AtomicReference<Integer> renewTransientBookedFor;

    /* renamed from: s, reason: from kotlin metadata */
    private final AtomicReference<Integer> renewStalledBookedFor;

    /* renamed from: t, reason: from kotlin metadata */
    private final AtomicReference<Integer> rejectedFreshBookedFor;

    /* renamed from: u, reason: from kotlin metadata */
    private final u35 rejectedBearerBackoff;

    /* renamed from: v, reason: from kotlin metadata */
    private final SharedRequestRefresh requestRefresh;

    /* renamed from: w, reason: from kotlin metadata */
    private final oq2 authInterceptor;

    /* renamed from: x, reason: from kotlin metadata */
    private volatile boolean deviceRegistered;

    /* renamed from: y, reason: from kotlin metadata */
    private final C3242ko appsFlyerIdentityReceipts;

    /* renamed from: z, reason: from kotlin metadata */
    private final AppsFlyerIdentitySync appsFlyerIdentitySync;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$1", m19201f = "SessionCoordinator.kt", m19202l = {445}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$1 */
    public static final class C17361 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12063d;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$1$a */
        public static final class a<T> implements FlowCollector {

            /* renamed from: d */
            final /* synthetic */ SessionCoordinator f12065d;

            public a(SessionCoordinator sessionCoordinator) {
                this.f12065d = sessionCoordinator;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, nv0<? super Unit> nv0Var) {
                this.f12065d.appsFlyerIdentitySync.m5332m();
                return Unit.f27308a;
            }
        }

        public C17361(nv0<? super C17361> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return SessionCoordinator.this.new C17361(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17361) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12063d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<String> m5497U0 = SessionCoordinator.this.m5497U0();
                a aVar = new a(SessionCoordinator.this);
                this.f12063d = 1;
                if (m5497U0.collect(aVar, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$2", m19201f = "SessionCoordinator.kt", m19202l = {447}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$2 */
    public static final class C17372 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12066d;

        public C17372(nv0<? super C17372> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return SessionCoordinator.this.new C17372(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17372) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12066d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SessionCoordinator sessionCoordinator = SessionCoordinator.this;
                this.f12066d = 1;
                if (sessionCoordinator.m5373J0(this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$3", m19201f = "SessionCoordinator.kt", m19202l = {451}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$3 */
    public static final class C17383 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12068d;

        /* renamed from: e */
        private /* synthetic */ Object f12069e;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$3$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {

            /* renamed from: d */
            final /* synthetic */ CoroutineScope f12071d;

            /* renamed from: e */
            final /* synthetic */ SessionCoordinator f12072e;

            @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
            @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$3$1$1", m19201f = "SessionCoordinator.kt", m19202l = {477}, m19203m = "invokeSuspend", m19204v = 2)
            /* renamed from: com.wispr.auth.session.SessionCoordinator$3$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C39641 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

                /* renamed from: d */
                int f12073d;

                /* renamed from: e */
                final /* synthetic */ SessionCoordinator f12074e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C39641(SessionCoordinator sessionCoordinator, nv0<? super C39641> nv0Var) {
                    super(2, nv0Var);
                    this.f12074e = sessionCoordinator;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
                    return new C39641(this.f12074e, nv0Var);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
                    return ((C39641) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    int i = this.f12073d;
                    if (i == 0) {
                        AbstractC3244b.m14748b(obj);
                        SessionCoordinator sessionCoordinator = this.f12074e;
                        this.f12073d = 1;
                        if (sessionCoordinator.m5374J1(this) == coroutineSingletons) {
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

            @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
            @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$3$1$2", m19201f = "SessionCoordinator.kt", m19202l = {482}, m19203m = "invokeSuspend", m19204v = 2)
            /* renamed from: com.wispr.auth.session.SessionCoordinator$3$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

                /* renamed from: d */
                int f12075d;

                /* renamed from: e */
                final /* synthetic */ SessionCoordinator f12076e;

                /* renamed from: i */
                final /* synthetic */ String f12077i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(SessionCoordinator sessionCoordinator, String str, nv0<? super AnonymousClass2> nv0Var) {
                    super(2, nv0Var);
                    this.f12076e = sessionCoordinator;
                    this.f12077i = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
                    return new AnonymousClass2(this.f12076e, this.f12077i, nv0Var);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
                    return ((AnonymousClass2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    int i = this.f12075d;
                    if (i == 0) {
                        AbstractC3244b.m14748b(obj);
                        SessionCoordinator sessionCoordinator = this.f12076e;
                        String str = this.f12077i;
                        this.f12075d = 1;
                        if (sessionCoordinator.m5511l1(str, this) == coroutineSingletons) {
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

            public AnonymousClass1(CoroutineScope coroutineScope, SessionCoordinator sessionCoordinator) {
                this.f12071d = coroutineScope;
                this.f12072e = sessionCoordinator;
            }

            /* JADX WARN: Code restructure failed: missing block: B:45:0x0152, code lost:
            
                if (r7.emit(r5, r3) != r4) goto L52;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x00da, code lost:
            
                if (r5 == r4) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:75:0x01c8, code lost:
            
                if (r2.m5429e1(false, r3) == r4) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x01fb, code lost:
            
                if (r2.m5429e1(true, r3) == r4) goto L67;
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0208  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x020b  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0172  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(dj5 dj5Var, nv0<? super Unit> nv0Var) {
                SessionCoordinator$3$1$emit$1 sessionCoordinator$3$1$emit$1;
                int i;
                String str;
                Object m5443i2;
                dj5 dj5Var2;
                String str2;
                Object obj;
                dj5 dj5Var3 = dj5Var;
                if (nv0Var instanceof SessionCoordinator$3$1$emit$1) {
                    sessionCoordinator$3$1$emit$1 = (SessionCoordinator$3$1$emit$1) nv0Var;
                    int i2 = sessionCoordinator$3$1$emit$1.f12078A;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        sessionCoordinator$3$1$emit$1.f12078A = i2 - Integer.MIN_VALUE;
                        Object obj2 = sessionCoordinator$3$1$emit$1.f12082v;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = sessionCoordinator$3$1$emit$1.f12078A;
                        aj5 aj5Var = aj5.f538a;
                        int i3 = 3;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj2);
                            if (!(dj5Var3 instanceof zi5)) {
                                if (Intrinsics.m14858c(dj5Var3, aj5Var)) {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this.f12071d), "#auth session init: " + dj5Var3);
                                } else if (dj5Var3 instanceof bj5) {
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this.f12071d), "#auth session not authenticated: " + dj5Var3);
                                    SessionCoordinator sessionCoordinator = this.f12072e;
                                    sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                                    sessionCoordinator$3$1$emit$1.f12078A = 4;
                                } else {
                                    if (!(dj5Var3 instanceof cj5)) {
                                        ra0.m18540d();
                                        return null;
                                    }
                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this.f12071d), db0.m9159i("#auth session failed to refresh cause=", f35.f17688a.getOrCreateKotlinClass(((cj5) dj5Var3).f8819a.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                                    SessionCoordinator sessionCoordinator2 = this.f12072e;
                                    sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                                    sessionCoordinator$3$1$emit$1.f12078A = 5;
                                }
                                MutableStateFlow mutableStateFlow = this.f12072e._authStatusStateFlow;
                                if (!(dj5Var3 instanceof zi5)) {
                                }
                                mutableStateFlow.setValue(obj);
                                return Unit.f27308a;
                            }
                            String tag = KotlinExtensionKt.tag(this.f12071d);
                            zi5 zi5Var = (zi5) dj5Var3;
                            xk6 xk6Var = zi5Var.f44484a;
                            FlowLoggerKt.logd(tag, "#auth session authenticated (source=" + f35.f17688a.getOrCreateKotlinClass(zi5Var.f44485b.getClass()).getSimpleName() + ")");
                            pk6 pk6Var = xk6Var.f42508g;
                            String str3 = xk6Var.f42502a;
                            str = pk6Var != null ? pk6Var.f34732i : null;
                            this.f12072e.lastSupabaseSession = new o10(str3, k45.m14534a(xk6Var));
                            SessionCoordinator sessionCoordinator3 = this.f12072e;
                            sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                            sessionCoordinator$3$1$emit$1.f12080e = str;
                            sessionCoordinator$3$1$emit$1.f12078A = 1;
                            m5443i2 = sessionCoordinator3.m5443i2(str3, str, sessionCoordinator$3$1$emit$1);
                            return coroutineSingletons;
                        }
                        if (i == 1) {
                            String str4 = (String) sessionCoordinator$3$1$emit$1.f12080e;
                            dj5 dj5Var4 = (dj5) sessionCoordinator$3$1$emit$1.f12079d;
                            AbstractC3244b.m14748b(obj2);
                            str = str4;
                            dj5Var3 = dj5Var4;
                            m5443i2 = obj2;
                            InterfaceC1748d interfaceC1748d = (InterfaceC1748d) m5443i2;
                            if (Intrinsics.m14858c(interfaceC1748d, InterfaceC1748d.a.f12181a)) {
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this.f12071d), "#workos foreign Supabase session under a live primary session; ignored", (Throwable) null, 4, (Object) null);
                                return Unit.f27308a;
                            }
                            if (!Intrinsics.m14858c(interfaceC1748d, InterfaceC1748d.b.f12182a)) {
                                if (!(interfaceC1748d instanceof InterfaceC1748d.c)) {
                                    ra0.m18540d();
                                    return null;
                                }
                                MutableStateFlow mutableStateFlow2 = this.f12072e._accessTokenStateFlow;
                                String m5543d = ((InterfaceC1748d.c) interfaceC1748d).m5543d();
                                sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                                sessionCoordinator$3$1$emit$1.f12080e = str;
                                sessionCoordinator$3$1$emit$1.f12081i = null;
                                sessionCoordinator$3$1$emit$1.f12078A = 2;
                                if (mutableStateFlow2.emit(m5543d, sessionCoordinator$3$1$emit$1) != coroutineSingletons) {
                                    dj5Var2 = dj5Var3;
                                    str2 = str;
                                    if (this.f12072e.primaryLedger.m5345f() == null) {
                                    }
                                    str = str2;
                                    dj5Var3 = dj5Var2;
                                }
                                return coroutineSingletons;
                            }
                            UserMetadata m5504a1 = this.f12072e.m5504a1();
                            MutableStateFlow mutableStateFlow3 = this.f12072e._userMetadataStateFlow;
                            sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                            sessionCoordinator$3$1$emit$1.f12080e = str;
                            sessionCoordinator$3$1$emit$1.f12081i = null;
                            i3 = 3;
                            sessionCoordinator$3$1$emit$1.f12078A = 3;
                        } else if (i == 2) {
                            str2 = (String) sessionCoordinator$3$1$emit$1.f12080e;
                            dj5Var2 = (dj5) sessionCoordinator$3$1$emit$1.f12079d;
                            AbstractC3244b.m14748b(obj2);
                            if (this.f12072e.primaryLedger.m5345f() == null) {
                                this.f12072e.supabaseSpanOpen = true;
                            }
                            str = str2;
                            dj5Var3 = dj5Var2;
                            UserMetadata m5504a12 = this.f12072e.m5504a1();
                            MutableStateFlow mutableStateFlow32 = this.f12072e._userMetadataStateFlow;
                            sessionCoordinator$3$1$emit$1.f12079d = dj5Var3;
                            sessionCoordinator$3$1$emit$1.f12080e = str;
                            sessionCoordinator$3$1$emit$1.f12081i = null;
                            i3 = 3;
                            sessionCoordinator$3$1$emit$1.f12078A = 3;
                        } else {
                            if (i != 3) {
                                if (i != 4 && i != 5) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                dj5Var3 = (dj5) sessionCoordinator$3$1$emit$1.f12079d;
                                AbstractC3244b.m14748b(obj2);
                                MutableStateFlow mutableStateFlow4 = this.f12072e._authStatusStateFlow;
                                if (!(dj5Var3 instanceof zi5)) {
                                    obj = InterfaceC3808vu.a.f40693a;
                                } else if (Intrinsics.m14858c(dj5Var3, aj5Var)) {
                                    obj = (InterfaceC3808vu) this.f12072e._authStatusStateFlow.getValue();
                                } else {
                                    if (!(dj5Var3 instanceof bj5) && !(dj5Var3 instanceof cj5)) {
                                        ra0.m18540d();
                                        return null;
                                    }
                                    obj = this.f12072e.m5425d1() != null ? InterfaceC3808vu.a.f40693a : InterfaceC3808vu.b.f40694a;
                                }
                                mutableStateFlow4.setValue(obj);
                                return Unit.f27308a;
                            }
                            String str5 = (String) sessionCoordinator$3$1$emit$1.f12080e;
                            dj5 dj5Var5 = (dj5) sessionCoordinator$3$1$emit$1.f12079d;
                            AbstractC3244b.m14748b(obj2);
                            str = str5;
                            dj5Var3 = dj5Var5;
                        }
                        BuildersKt.m15240d(this.f12072e.coroutineScope, null, null, new C39641(this.f12072e, null), i3);
                        if (this.f12072e.primaryLedger.m5345f() == null) {
                            BuildersKt.m15240d(this.f12072e.coroutineScope, null, null, new AnonymousClass2(this.f12072e, str, null), i3);
                        }
                        MutableStateFlow mutableStateFlow42 = this.f12072e._authStatusStateFlow;
                        if (!(dj5Var3 instanceof zi5)) {
                        }
                        mutableStateFlow42.setValue(obj);
                        return Unit.f27308a;
                    }
                }
                sessionCoordinator$3$1$emit$1 = new SessionCoordinator$3$1$emit$1(this, nv0Var);
                Object obj22 = sessionCoordinator$3$1$emit$1.f12082v;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$3$1$emit$1.f12078A;
                aj5 aj5Var2 = aj5.f538a;
                int i32 = 3;
                if (i != 0) {
                }
                BuildersKt.m15240d(this.f12072e.coroutineScope, null, null, new C39641(this.f12072e, null), i32);
                if (this.f12072e.primaryLedger.m5345f() == null) {
                }
                MutableStateFlow mutableStateFlow422 = this.f12072e._authStatusStateFlow;
                if (!(dj5Var3 instanceof zi5)) {
                }
                mutableStateFlow422.setValue(obj);
                return Unit.f27308a;
            }
        }

        public C17383(nv0<? super C17383> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17383 c17383 = SessionCoordinator.this.new C17383(nv0Var);
            c17383.f12069e = obj;
            return c17383;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17383) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.f12069e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12068d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Flow<dj5> m5562m = SessionCoordinator.this.supabaseProvider.m5562m();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, SessionCoordinator.this);
                this.f12069e = null;
                this.f12068d = 1;
                if (m5562m.collect(anonymousClass1, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$4", m19201f = "SessionCoordinator.kt", m19202l = {522, 523}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$4 */
    public static final class C17394 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12084d;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$4$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {

            /* renamed from: d */
            final /* synthetic */ SessionCoordinator f12086d;

            public AnonymousClass1(SessionCoordinator sessionCoordinator) {
                this.f12086d = sessionCoordinator;
            }

            /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
            
                if (r9 == r1) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0061, code lost:
            
                if (r2.m5462p1(r9, r0) == r1) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
            
                if (r9 == r1) goto L32;
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object m5519a(int i, nv0<? super Unit> nv0Var) {
                SessionCoordinator$4$1$emit$1 sessionCoordinator$4$1$emit$1;
                int i2;
                if (nv0Var instanceof SessionCoordinator$4$1$emit$1) {
                    sessionCoordinator$4$1$emit$1 = (SessionCoordinator$4$1$emit$1) nv0Var;
                    int i3 = sessionCoordinator$4$1$emit$1.f12091w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        sessionCoordinator$4$1$emit$1.f12091w = i3 - Integer.MIN_VALUE;
                        Object obj = sessionCoordinator$4$1$emit$1.f12089i;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i2 = sessionCoordinator$4$1$emit$1.f12091w;
                        if (i2 != 0) {
                            AbstractC3244b.m14748b(obj);
                            PrimarySessionLedger.C1735a m5345f = this.f12086d.primaryLedger.m5345f();
                            SessionCoordinator sessionCoordinator = this.f12086d;
                            if (m5345f != null) {
                                sessionCoordinator$4$1$emit$1.f12088e = null;
                                sessionCoordinator$4$1$emit$1.f12087d = i;
                                sessionCoordinator$4$1$emit$1.f12091w = 1;
                            } else {
                                sessionCoordinator$4$1$emit$1.f12087d = i;
                                sessionCoordinator$4$1$emit$1.f12091w = 2;
                                obj = sessionCoordinator.m5402T1(sessionCoordinator$4$1$emit$1);
                            }
                            return coroutineSingletons;
                        }
                        if (i2 == 1) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        if (i2 == 2) {
                            i = sessionCoordinator$4$1$emit$1.f12087d;
                            AbstractC3244b.m14748b(obj);
                            InterfaceC1747c interfaceC1747c = (InterfaceC1747c) obj;
                            if (interfaceC1747c instanceof InterfaceC1747c.d) {
                                sessionCoordinator$4$1$emit$1.f12088e = null;
                                sessionCoordinator$4$1$emit$1.f12087d = i;
                                sessionCoordinator$4$1$emit$1.f12091w = 3;
                                obj = this.f12086d.m5482w1((InterfaceC1747c.d) interfaceC1747c, sessionCoordinator$4$1$emit$1);
                            }
                            if (this.f12086d.m5401T0()) {
                            }
                            return Unit.f27308a;
                        }
                        if (i2 != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        if (((Boolean) obj).booleanValue()) {
                            this.f12086d._authStatusStateFlow.setValue(InterfaceC3808vu.a.f40693a);
                            return Unit.f27308a;
                        }
                        if (this.f12086d.m5401T0()) {
                            this.f12086d.m5449k1();
                        }
                        return Unit.f27308a;
                    }
                }
                sessionCoordinator$4$1$emit$1 = new SessionCoordinator$4$1$emit$1(this, nv0Var);
                Object obj2 = sessionCoordinator$4$1$emit$1.f12089i;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i2 = sessionCoordinator$4$1$emit$1.f12091w;
                if (i2 != 0) {
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
                return m5519a(((Number) obj).intValue(), nv0Var);
            }
        }

        public C17394(nv0<? super C17394> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return SessionCoordinator.this.new C17394(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17394) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
        
            if (r6.mo15278q0(r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12084d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                CompletableDeferred completableDeferred = SessionCoordinator.this.authReady;
                this.f12084d = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    l61.m15835b();
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            StateFlow<Integer> loadSignal = FeatureFlagsState.INSTANCE.getLoadSignal();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(SessionCoordinator.this);
            this.f12084d = 2;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SessionCoordinator$5", m19201f = "SessionCoordinator.kt", m19202l = {540}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$5 */
    public static final class C17405 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        int f12092d;

        /* renamed from: e */
        private /* synthetic */ Object f12093e;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$5$a */
        public static final class a<T> implements FlowCollector {

            /* renamed from: d */
            final /* synthetic */ CoroutineScope f12095d;

            public a(CoroutineScope coroutineScope) {
                this.f12095d = coroutineScope;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC2381fu interfaceC2381fu, nv0<? super Unit> nv0Var) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this.f12095d), "#auth authEvent = " + interfaceC2381fu);
                return Unit.f27308a;
            }
        }

        public C17405(nv0<? super C17405> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17405 c17405 = SessionCoordinator.this.new C17405(nv0Var);
            c17405.f12093e = obj;
            return c17405;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17405) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.f12093e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f12092d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Flow<InterfaceC2381fu> m5560j = SessionCoordinator.this.supabaseProvider.m5560j();
                a aVar = new a(coroutineScope);
                this.f12093e = null;
                this.f12092d = 1;
                if (m5560j.collect(aVar, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$d;", "", "c", "b", "a", "Lcom/wispr/auth/session/SessionCoordinator$d$a;", "Lcom/wispr/auth/session/SessionCoordinator$d$b;", "Lcom/wispr/auth/session/SessionCoordinator$d$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$d */
    public interface InterfaceC1748d {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$d$a;", "Lcom/wispr/auth/session/SessionCoordinator$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$d$a */
        public static final /* data */ class a implements InterfaceC1748d {

            /* renamed from: a */
            public static final a f12181a = new a();

            private a() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 2033983373;
            }

            public String toString() {
                return "Ignore";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$d$b;", "Lcom/wispr/auth/session/SessionCoordinator$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$d$b */
        public static final /* data */ class b implements InterfaceC1748d {

            /* renamed from: a */
            public static final b f12182a = new b();

            private b() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1264592354;
            }

            public String toString() {
                return "KeepPrimary";
            }
        }

        @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$d$c;", "Lcom/wispr/auth/session/SessionCoordinator$d;", "", "token", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/session/SessionCoordinator$d$c;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$d$c */
        public static final /* data */ class c implements InterfaceC1748d {

            /* renamed from: a, reason: from kotlin metadata */
            private final String token;

            public c(String str) {
                str.getClass();
                this.token = str;
            }

            /* renamed from: c */
            public static /* synthetic */ c m5540c(c cVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cVar.token;
                }
                return cVar.m5542b(str);
            }

            /* renamed from: a, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            /* renamed from: b */
            public final c m5542b(String token) {
                token.getClass();
                return new c(token);
            }

            /* renamed from: d */
            public final String m5543d() {
                return this.token;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof c) && Intrinsics.m14858c(this.token, ((c) other).token);
            }

            public int hashCode() {
                return this.token.hashCode();
            }

            public String toString() {
                return db0.m9160j("Publish(token=", this.token, ")");
            }
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$e */
    public static final /* synthetic */ class C1749e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12198a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f12199b;

        static {
            int[] iArr = new int[PrimaryOnSupabaseAuth.values().length];
            try {
                iArr[PrimaryOnSupabaseAuth.f11819e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimaryOnSupabaseAuth.f11821v.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimaryOnSupabaseAuth.f11820i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimaryOnSupabaseAuth.f11818d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12198a = iArr;
            int[] iArr2 = new int[StoredPrimaryState.values().length];
            try {
                iArr2[StoredPrimaryState.f12557d.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[StoredPrimaryState.f12559i.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[StoredPrimaryState.f12558e.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f12199b = iArr2;
        }
    }

    public SessionCoordinator(Context context, SupabaseProvider supabaseProvider, x63 x63Var, n53 n53Var, x63 x63Var2, x63 x63Var3, x63 x63Var4, AuthenticationApi authenticationApi, UserManagementApi userManagementApi, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        context.getClass();
        supabaseProvider.getClass();
        x63Var.getClass();
        n53Var.getClass();
        x63Var2.getClass();
        x63Var3.getClass();
        x63Var4.getClass();
        authenticationApi.getClass();
        userManagementApi.getClass();
        coroutineScope.getClass();
        coroutineDispatcher.getClass();
        this.context = context;
        this.supabaseProvider = supabaseProvider;
        this.workOsSessionDelegate = x63Var;
        this.workOsPrimaryArm = n53Var;
        this.workOsTokenRotator = x63Var2;
        this.analyticsInteractor = x63Var3;
        this.dictationStateManager = x63Var4;
        this.workOsAuthService = authenticationApi;
        this.userManagementService = userManagementApi;
        this.coroutineScope = coroutineScope;
        this.io = coroutineDispatcher;
        this.authReady = CompletableDeferredKt.m15279a();
        this.tokenRefreshMutex = new MutexImpl();
        v45 v45Var = new v45();
        this.requestRefreshCooldown = v45Var;
        this.renewTransientBookedFor = new AtomicReference<>(null);
        this.renewStalledBookedFor = new AtomicReference<>(null);
        this.rejectedFreshBookedFor = new AtomicReference<>(null);
        this.rejectedBearerBackoff = new u35();
        this.requestRefresh = new SharedRequestRefresh(coroutineScope, v45Var, coroutineDispatcher, null, null, new SessionCoordinator$requestRefresh$1(this, null), 24, null);
        fj0 fj0Var = new fj0(1);
        fj0Var.f18105b = this;
        VarHandle.storeStoreFence();
        this.authInterceptor = fj0Var;
        this.appsFlyerIdentityReceipts = new C3242ko(context);
        pi5 pi5Var = new pi5(0);
        pi5Var.f34681e = this;
        VarHandle.storeStoreFence();
        this.appsFlyerIdentitySync = new AppsFlyerIdentitySync(coroutineScope, pi5Var, new SessionCoordinator$appsFlyerIdentitySync$2(this, null), new SessionCoordinator$appsFlyerIdentitySync$3(this, null), new SessionCoordinator$appsFlyerIdentitySync$4(this, null), new SessionCoordinator$appsFlyerIdentitySync$5(this, null), SessionCoordinator$appsFlyerIdentitySync$6.f12155d, new SessionCoordinator$appsFlyerIdentitySync$7(AuthSignalTelemetry.f11456a));
        this.primaryLedger = new PrimarySessionLedger();
        this.migratePrimaryCoolOffUserId = new AtomicReference<>(null);
        this.killSwitchActing = new AtomicReference<>(null);
        this.restoreUnreadableBooked = new AtomicBoolean(false);
        MutableStateFlow<InterfaceC3808vu> m15518a = StateFlowKt.m15518a(InterfaceC3808vu.c.f40695a);
        this._authStatusStateFlow = m15518a;
        this.authStatusStateFlow = FlowKt.m15459b(m15518a);
        MutableStateFlow<String> m15518a2 = StateFlowKt.m15518a(null);
        this._accessTokenStateFlow = m15518a2;
        this.accessTokenStateFlow = FlowKt.m15459b(m15518a2);
        MutableStateFlow<UserMetadata> m15518a3 = StateFlowKt.m15518a(null);
        this._userMetadataStateFlow = m15518a3;
        this.userMetadataStateFlow = FlowKt.m15459b(m15518a3);
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._sessionExpiredEvent = m15509b;
        this.sessionExpiredEvent = FlowKt.m15458a(m15509b);
        this.pendingFreshSignIn = new AtomicBoolean(false);
        BuildersKt.m15240d(coroutineScope, null, null, new C17361(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C17372(null), 3);
        m5435g2();
        BuildersKt.m15240d(coroutineScope, null, null, new C17383(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C17394(null), 3);
        BuildersKt.m15240d(coroutineScope, null, null, new C17405(null), 3);
    }

    /* renamed from: B1 */
    private final void m5352B1(String token) {
        Long m14536c = k45.m14536c(token, System.currentTimeMillis());
        this.primaryBearer = m14536c != null ? new o10(token, m14536c.longValue()) : null;
    }

    /* renamed from: C0 */
    private final void m5354C0(String refusedToken) {
        int hashCode = refusedToken.hashCode();
        Integer andSet = this.rejectedFreshBookedFor.getAndSet(Integer.valueOf(hashCode));
        if (andSet != null && andSet.intValue() == hashCode) {
            return;
        }
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj, bw6.REJECTED_FRESH, m5468r1(), null, null, null, null, 60, null);
    }

    /* renamed from: C1 */
    private final void m5355C1(String token) {
        o10 o10Var = this.primaryBearer;
        if (Intrinsics.m14858c(o10Var != null ? o10Var.getAccessToken() : null, token)) {
            return;
        }
        Long m14471d = jz2.m14471d(token);
        this.primaryBearer = m14471d != null ? new o10(token, m14471d.longValue()) : null;
    }

    /* renamed from: D0 */
    private final void m5357D0(String staleToken, InterfaceC1775e.e result) {
        Long m14537d = k45.m14537d(staleToken, this.primaryBearer);
        if (m14537d == null) {
            m14537d = jz2.m14471d(staleToken);
        }
        boolean z = m14537d != null && m14537d.longValue() <= System.currentTimeMillis();
        AtomicReference<Integer> atomicReference = z ? this.renewStalledBookedFor : this.renewTransientBookedFor;
        int hashCode = staleToken.hashCode();
        Integer andSet = atomicReference.getAndSet(Integer.valueOf(hashCode));
        if (andSet != null && andSet.intValue() == hashCode) {
            return;
        }
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj;
        String str = z ? bw6.RENEW_STALLED : bw6.RENEW_TRANSIENT;
        String m5468r1 = m5468r1();
        String label = result.m5746e().getLabel();
        WorkOsHost m5747f = result.m5747f();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default(analyticsInteractor, str, m5468r1, label, null, m5747f != null ? m5747f.getLabel() : null, null, 40, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public final void m5359E0(String reason) {
        Map m14838f = C3248c.m14838f(new Pair(AnalyticsEvent.Property.SESSION_PROVIDER.getKey(), C3958zu.f44760q), new Pair(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason), new Pair(AnalyticsEvent.Property.WORKOS_CAPABLE.getKey(), Boolean.valueOf(((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).isWorkosCapableAuthEnabled())));
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.capture$default((AnalyticsInteractor) obj, new AnalyticsEvent.AuthAnalyticsEvent.SessionLost(m14838f), null, null, null, null, 30, null);
    }

    /* renamed from: E1 */
    public static /* synthetic */ Object m5360E1(SessionCoordinator sessionCoordinator, String str, SessionEndReason sessionEndReason, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionEndReason = SessionEndReason.f12538v;
        }
        return sessionCoordinator.m5493D1(str, sessionEndReason, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
    
        if (r15 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5362F0(SessionEndReason sessionEndReason, boolean z, nv0<? super Boolean> nv0Var) {
        SessionCoordinator$clearWorkOsSessionQuietly$1 sessionCoordinator$clearWorkOsSessionQuietly$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$clearWorkOsSessionQuietly$1) {
            sessionCoordinator$clearWorkOsSessionQuietly$1 = (SessionCoordinator$clearWorkOsSessionQuietly$1) nv0Var;
            int i2 = sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$clearWorkOsSessionQuietly$1.f12173w;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B;
                int i3 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    SessionCoordinator$clearWorkOsSessionQuietly$clear$1 sessionCoordinator$clearWorkOsSessionQuietly$clear$1 = new SessionCoordinator$clearWorkOsSessionQuietly$clear$1(this, sessionEndReason, z, m5377K1(), null);
                    if (z) {
                        PrimarySessionLedger primarySessionLedger = this.primaryLedger;
                        pi5 pi5Var = new pi5(i3);
                        pi5Var.f34681e = this;
                        VarHandle.storeStoreFence();
                        SessionCoordinator$clearWorkOsSessionQuietly$3 sessionCoordinator$clearWorkOsSessionQuietly$3 = new SessionCoordinator$clearWorkOsSessionQuietly$3(sessionCoordinator$clearWorkOsSessionQuietly$clear$1, null);
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12169d = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12170e = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12171i = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12172v = z;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B = 2;
                        obj = primarySessionLedger.m5347h(pi5Var, sessionCoordinator$clearWorkOsSessionQuietly$3, sessionCoordinator$clearWorkOsSessionQuietly$1);
                    } else {
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12169d = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12170e = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12171i = null;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12172v = z;
                        sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B = 1;
                        Object invoke = sessionCoordinator$clearWorkOsSessionQuietly$clear$1.invoke((Object) sessionCoordinator$clearWorkOsSessionQuietly$1);
                        if (invoke != coroutineSingletons) {
                            return invoke;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                Boolean bool = (Boolean) obj;
                return Boolean.valueOf(bool == null ? bool.booleanValue() : false);
            }
        }
        sessionCoordinator$clearWorkOsSessionQuietly$1 = new SessionCoordinator$clearWorkOsSessionQuietly$1(this, nv0Var);
        Object obj2 = sessionCoordinator$clearWorkOsSessionQuietly$1.f12173w;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$clearWorkOsSessionQuietly$1.f12168B;
        int i32 = 1;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        return Boolean.valueOf(bool2 == null ? bool2.booleanValue() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F1 */
    public final Object m5363F1(String str, SessionEndReason sessionEndReason, nv0<? super InterfaceC1730n> nv0Var) {
        return BuildersKt.m15243g(this.io, new SessionCoordinator$refreshSupabaseToken$2(this, str, sessionEndReason, null), nv0Var);
    }

    /* renamed from: G0 */
    public static /* synthetic */ Object m5365G0(SessionCoordinator sessionCoordinator, SessionEndReason sessionEndReason, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionEndReason = SessionEndReason.f12537i;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return sessionCoordinator.m5362F0(sessionEndReason, z, nv0Var);
    }

    /* renamed from: G1 */
    private final String m5366G1(String staleToken, SessionEndReason endReason) {
        return (String) BuildersKt.m15241e(EmptyCoroutineContext.f27357d, new SessionCoordinator$refreshTokenBlocking$1(this, staleToken, endReason, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final boolean m5368H0(SessionCoordinator sessionCoordinator) {
        sessionCoordinator.primaryLedger.m5340a();
        return true;
    }

    /* renamed from: H1 */
    public static /* synthetic */ String m5369H1(SessionCoordinator sessionCoordinator, String str, SessionEndReason sessionEndReason, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionEndReason = SessionEndReason.f12538v;
        }
        return sessionCoordinator.m5366G1(str, sessionEndReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: I1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5371I1(String str, nv0<? super Unit> nv0Var) {
        SessionCoordinator$refreshWorkOsPrimaryMetadata$1 sessionCoordinator$refreshWorkOsPrimaryMetadata$1;
        int i;
        String str2;
        o55 o55Var;
        UserMetadata m11447c;
        String str3;
        UserMetadata copy$default;
        String str4;
        UserMetadata userMetadata;
        try {
            if (nv0Var instanceof SessionCoordinator$refreshWorkOsPrimaryMetadata$1) {
                sessionCoordinator$refreshWorkOsPrimaryMetadata$1 = (SessionCoordinator$refreshWorkOsPrimaryMetadata$1) nv0Var;
                int i2 = sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M = i2 - Integer.MIN_VALUE;
                    Object obj = sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12324B;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        UserManagementApi userManagementApi = this.userManagementService;
                        str2 = str;
                        sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12327d = str2;
                        sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M = 1;
                        obj = userManagementApi.getUserProfile(sessionCoordinator$refreshWorkOsPrimaryMetadata$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            userMetadata = (UserMetadata) sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12323A;
                            str4 = (String) sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12327d;
                            AbstractC3244b.m14748b(obj);
                            m5439h2(str4, userMetadata);
                            return Unit.f27308a;
                        }
                        str2 = (String) sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12327d;
                        AbstractC3244b.m14748b(obj);
                    }
                    n55 n55Var = (n55) obj;
                    Object obj2 = n55Var.f31930b;
                    o55Var = n55Var.f31929a;
                    UserProfileResponse userProfileResponse = (UserProfileResponse) obj2;
                    if (o55Var.f33011U || userProfileResponse == null) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos primary profile fetch status=" + o55Var.f33015v);
                        return Unit.f27308a;
                    }
                    if ((userProfileResponse.getUserId() == null || C3328d.m15207n(userProfileResponse.getUserId(), str2, true)) && (m11447c = fw6.m11447c(userProfileResponse.getEmail(), userProfileResponse.getFirstName(), userProfileResponse.getLastName(), userProfileResponse.getAvatarUrl())) != null && Intrinsics.m14858c(m5425d1(), str2)) {
                        UserMetadata userMetadata2 = (UserMetadata) this._userMetadataStateFlow.getValue();
                        String avatarUrl = m11447c.getAvatarUrl();
                        if (avatarUrl == null) {
                            if (userMetadata2 == null) {
                                str3 = null;
                                copy$default = UserMetadata.copy$default(m11447c, null, null, null, str3, null, null, 55, null);
                                if (!Intrinsics.m14858c(copy$default, userMetadata2)) {
                                    return Unit.f27308a;
                                }
                                MutableStateFlow<UserMetadata> mutableStateFlow = this._userMetadataStateFlow;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12327d = str2;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12328e = null;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12329i = null;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12330v = null;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12331w = null;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12323A = copy$default;
                                sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M = 2;
                                if (mutableStateFlow.emit(copy$default, sessionCoordinator$refreshWorkOsPrimaryMetadata$1) != coroutineSingletons) {
                                    str4 = str2;
                                    userMetadata = copy$default;
                                    m5439h2(str4, userMetadata);
                                    return Unit.f27308a;
                                }
                                return coroutineSingletons;
                            }
                            avatarUrl = userMetadata2.getAvatarUrl();
                        }
                        str3 = avatarUrl;
                        copy$default = UserMetadata.copy$default(m11447c, null, null, null, str3, null, null, 55, null);
                        if (!Intrinsics.m14858c(copy$default, userMetadata2)) {
                        }
                    }
                    return Unit.f27308a;
                }
            }
            if (i != 0) {
            }
            n55 n55Var2 = (n55) obj;
            Object obj22 = n55Var2.f31930b;
            o55Var = n55Var2.f31929a;
            UserProfileResponse userProfileResponse2 = (UserProfileResponse) obj22;
            if (o55Var.f33011U) {
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos primary profile fetch status=" + o55Var.f33015v);
            return Unit.f27308a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AbstractC2387g.m11503y("#workos primary profile fetch failed type=", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName(), KotlinExtensionKt.tag(this));
            return Unit.f27308a;
        }
        sessionCoordinator$refreshWorkOsPrimaryMetadata$1 = new SessionCoordinator$refreshWorkOsPrimaryMetadata$1(this, nv0Var);
        Object obj3 = sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12324B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$refreshWorkOsPrimaryMetadata$1.f12326M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(4:11|12|13|14)(2:17|18))(1:19))(3:28|29|(2:31|26))|20|(2:22|23)(1:24)))|38|6|7|(0)(0)|20|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r2.mo15278q0(r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x002b, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        r7.authReady.mo15276N(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0099, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0037, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004c, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r7), p000.db0.m9160j("#workos startup restore failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r8.getClass()).getSimpleName(), "; starting Supabase"), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r8 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[Catch: all -> 0x002b, TRY_ENTER, TryCatch #2 {all -> 0x002b, blocks: (B:11:0x0027, B:12:0x0088, B:24:0x0075), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5373J0(nv0<? super Unit> nv0Var) {
        SessionCoordinator$decideStartup$1 sessionCoordinator$decideStartup$1;
        int i;
        int i2;
        if (nv0Var instanceof SessionCoordinator$decideStartup$1) {
            sessionCoordinator$decideStartup$1 = (SessionCoordinator$decideStartup$1) nv0Var;
            int i3 = sessionCoordinator$decideStartup$1.f12187v;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$decideStartup$1.f12187v = i3 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$decideStartup$1.f12185e;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$decideStartup$1.f12187v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    sessionCoordinator$decideStartup$1.f12187v = 1;
                    obj = m5393Q1(sessionCoordinator$decideStartup$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        this.authReady.m15277O(Unit.f27308a);
                        return Unit.f27308a;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                i2 = ((Boolean) obj).booleanValue();
                if (i2 == 0) {
                    CompletableDeferred<Unit> completableDeferred = this.authReady;
                    Unit unit = Unit.f27308a;
                    completableDeferred.m15277O(unit);
                    return unit;
                }
                Deferred<Unit> m5559i = this.supabaseProvider.m5559i(SupabaseStartReason.f12497d);
                sessionCoordinator$decideStartup$1.f12184d = i2;
                sessionCoordinator$decideStartup$1.f12187v = 2;
            }
        }
        sessionCoordinator$decideStartup$1 = new SessionCoordinator$decideStartup$1(this, nv0Var);
        Object obj3 = sessionCoordinator$decideStartup$1.f12185e;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$decideStartup$1.f12187v;
        if (i != 0) {
        }
        i2 = ((Boolean) obj3).booleanValue();
        if (i2 == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J1 */
    public final Object m5374J1(nv0<? super Unit> nv0Var) {
        Object m15243g;
        return (!this.deviceRegistered && (m15243g = BuildersKt.m15243g(this.io, new SessionCoordinator$registerDevice$2(this, null), nv0Var)) == CoroutineSingletons.f27361d) ? m15243g : Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(7:5|6|7|(1:(1:(3:11|12|13)(2:15|16))(2:17|18))(3:30|31|(2:33|26))|19|20|(2:27|28)(1:24)))|37|6|7|(0)(0)|19|20|(1:22)|27|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.m5558h(r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        r8 = com.wispr.auth.session.InterfaceC1759b.c.f12509a;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5376K0(String str, nv0<? super Unit> nv0Var) {
        SessionCoordinator$deleteForeignStoredSupabase$1 sessionCoordinator$deleteForeignStoredSupabase$1;
        int i;
        Object obj;
        if (nv0Var instanceof SessionCoordinator$deleteForeignStoredSupabase$1) {
            sessionCoordinator$deleteForeignStoredSupabase$1 = (SessionCoordinator$deleteForeignStoredSupabase$1) nv0Var;
            int i2 = sessionCoordinator$deleteForeignStoredSupabase$1.f12192w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$deleteForeignStoredSupabase$1.f12192w = i2 - Integer.MIN_VALUE;
                Object obj2 = sessionCoordinator$deleteForeignStoredSupabase$1.f12190i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$deleteForeignStoredSupabase$1.f12192w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj2);
                    SupabaseProvider supabaseProvider = this.supabaseProvider;
                    sessionCoordinator$deleteForeignStoredSupabase$1.f12188d = str;
                    sessionCoordinator$deleteForeignStoredSupabase$1.f12192w = 1;
                    obj2 = supabaseProvider.m5566q(sessionCoordinator$deleteForeignStoredSupabase$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                        return Unit.f27308a;
                    }
                    str = (String) sessionCoordinator$deleteForeignStoredSupabase$1.f12188d;
                    AbstractC3244b.m14748b(obj2);
                }
                obj = (InterfaceC1759b) obj2;
                if ((obj instanceof InterfaceC1759b.b) || Intrinsics.m14858c(((InterfaceC1759b.b) obj).m5578d(), str)) {
                    return Unit.f27308a;
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos stored Supabase session is another account's; deleting it before the start", (Throwable) null, 4, (Object) null);
                SupabaseProvider supabaseProvider2 = this.supabaseProvider;
                sessionCoordinator$deleteForeignStoredSupabase$1.f12188d = null;
                sessionCoordinator$deleteForeignStoredSupabase$1.f12189e = null;
                sessionCoordinator$deleteForeignStoredSupabase$1.f12192w = 2;
            }
        }
        sessionCoordinator$deleteForeignStoredSupabase$1 = new SessionCoordinator$deleteForeignStoredSupabase$1(this, nv0Var);
        Object obj22 = sessionCoordinator$deleteForeignStoredSupabase$1.f12190i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$deleteForeignStoredSupabase$1.f12192w;
        if (i != 0) {
        }
        obj = (InterfaceC1759b) obj22;
        if (obj instanceof InterfaceC1759b.b) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K1 */
    public final String m5377K1() {
        String m5468r1 = m5468r1();
        this.workOsPrimaryArm.m16852e();
        return m5468r1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public final Object m5380M0(PrimarySessionLedger.C1735a c1735a, SessionEndReason sessionEndReason, boolean z, Function1<? super Boolean, C1746b> function1, nv0<? super Unit> nv0Var) {
        Object m15243g = BuildersKt.m15243g(NonCancellable.f28653d, new SessionCoordinator$endClaimedPrimarySession$2(this, c1735a, function1, z, sessionEndReason, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: M1 */
    public static /* synthetic */ Object m5381M1(SessionCoordinator sessionCoordinator, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return sessionCoordinator.m5496L1(j, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5383N0(PrimarySessionLedger.C1735a c1735a, String str, nv0<? super Unit> nv0Var) {
        SessionCoordinator$endPrimaryOnAccountSwitch$1 sessionCoordinator$endPrimaryOnAccountSwitch$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$endPrimaryOnAccountSwitch$1) {
            sessionCoordinator$endPrimaryOnAccountSwitch$1 = (SessionCoordinator$endPrimaryOnAccountSwitch$1) nv0Var;
            int i2 = sessionCoordinator$endPrimaryOnAccountSwitch$1.f12217w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$endPrimaryOnAccountSwitch$1.f12217w = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$endPrimaryOnAccountSwitch$1.f12215i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$endPrimaryOnAccountSwitch$1.f12217w;
                int i3 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    PrimarySessionLedger primarySessionLedger = this.primaryLedger;
                    oi5 oi5Var = new oi5(i3);
                    oi5Var.f33485e = this;
                    oi5Var.f33486i = c1735a;
                    VarHandle.storeStoreFence();
                    SessionCoordinator$endPrimaryOnAccountSwitch$3 sessionCoordinator$endPrimaryOnAccountSwitch$3 = new SessionCoordinator$endPrimaryOnAccountSwitch$3(this, str, null);
                    sessionCoordinator$endPrimaryOnAccountSwitch$1.f12213d = null;
                    sessionCoordinator$endPrimaryOnAccountSwitch$1.f12214e = null;
                    sessionCoordinator$endPrimaryOnAccountSwitch$1.f12217w = 1;
                    if (primarySessionLedger.m5347h(oi5Var, sessionCoordinator$endPrimaryOnAccountSwitch$3, sessionCoordinator$endPrimaryOnAccountSwitch$1) == coroutineSingletons) {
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
        sessionCoordinator$endPrimaryOnAccountSwitch$1 = new SessionCoordinator$endPrimaryOnAccountSwitch$1(this, nv0Var);
        Object obj2 = sessionCoordinator$endPrimaryOnAccountSwitch$1.f12215i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$endPrimaryOnAccountSwitch$1.f12217w;
        int i32 = 1;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* renamed from: N1 */
    private final RequestRefreshReason m5384N1(String published) {
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        boolean z = m5425d1() != null;
        Long m14537d = k45.m14537d(published, this.primaryBearer);
        qi5 qi5Var = new qi5(i);
        qi5Var.f35608e = published;
        qi5Var.f35609i = this;
        VarHandle.storeStoreFence();
        return k45.m14538e(z, m14537d, qi5Var, k45.m14537d(published, this.lastSupabaseSession), currentTimeMillis, this.requestRefreshCooldown.m19977a(currentTimeMillis), new SessionCoordinator$requestRefreshReasonFor$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public static final boolean m5386O0(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a) {
        return sessionCoordinator.primaryLedger.m5341b(c1735a, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O1 */
    public static final boolean m5387O1(String str, SessionCoordinator sessionCoordinator) {
        Object obj = ((te1) sessionCoordinator.workOsSessionDelegate).get();
        obj.getClass();
        return C1724h.m5263g(str, WorkOsSessionDelegate.m5640h((WorkOsSessionDelegate) obj, 0L, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5389P0(PrimarySessionLedger.C1735a c1735a, SessionEndReason sessionEndReason, boolean z, Function1<? super Boolean, C1746b> function1, nv0<? super Unit> nv0Var) {
        SessionCoordinator$endWorkOsPrimarySession$1 sessionCoordinator$endWorkOsPrimarySession$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$endWorkOsPrimarySession$1) {
            sessionCoordinator$endWorkOsPrimarySession$1 = (SessionCoordinator$endWorkOsPrimarySession$1) nv0Var;
            int i2 = sessionCoordinator$endWorkOsPrimarySession$1.f12225B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$endWorkOsPrimarySession$1.f12225B = i2 - Integer.MIN_VALUE;
                SessionCoordinator$endWorkOsPrimarySession$1 sessionCoordinator$endWorkOsPrimarySession$12 = sessionCoordinator$endWorkOsPrimarySession$1;
                Object obj = sessionCoordinator$endWorkOsPrimarySession$12.f12230w;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$endWorkOsPrimarySession$12.f12225B;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    PrimarySessionLedger primarySessionLedger = this.primaryLedger;
                    oi5 oi5Var = new oi5(0);
                    oi5Var.f33485e = this;
                    oi5Var.f33486i = c1735a;
                    VarHandle.storeStoreFence();
                    SessionCoordinator$endWorkOsPrimarySession$3 sessionCoordinator$endWorkOsPrimarySession$3 = new SessionCoordinator$endWorkOsPrimarySession$3(this, c1735a, sessionEndReason, z, function1, null);
                    sessionCoordinator$endWorkOsPrimarySession$12.f12226d = null;
                    sessionCoordinator$endWorkOsPrimarySession$12.f12227e = null;
                    sessionCoordinator$endWorkOsPrimarySession$12.f12228i = null;
                    sessionCoordinator$endWorkOsPrimarySession$12.f12229v = z;
                    sessionCoordinator$endWorkOsPrimarySession$12.f12225B = 1;
                    if (primarySessionLedger.m5347h(oi5Var, sessionCoordinator$endWorkOsPrimarySession$3, sessionCoordinator$endWorkOsPrimarySession$12) == coroutineSingletons) {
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
        sessionCoordinator$endWorkOsPrimarySession$1 = new SessionCoordinator$endWorkOsPrimarySession$1(this, nv0Var);
        SessionCoordinator$endWorkOsPrimarySession$1 sessionCoordinator$endWorkOsPrimarySession$122 = sessionCoordinator$endWorkOsPrimarySession$1;
        Object obj2 = sessionCoordinator$endWorkOsPrimarySession$122.f12230w;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$endWorkOsPrimarySession$122.f12225B;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P1 */
    public final void m5390P1() {
        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$resetAnalyticsIdentity$1(this, null), 3);
    }

    /* renamed from: Q0 */
    public static /* synthetic */ Object m5392Q0(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a, SessionEndReason sessionEndReason, boolean z, Function1 function1, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return sessionCoordinator.m5389P0(c1735a, sessionEndReason, z, function1, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bd, code lost:
    
        if (m5376K0(r11, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        if (r11 == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: Q1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5393Q1(nv0<? super Boolean> nv0Var) {
        SessionCoordinator$restoreDormantPrimary$1 sessionCoordinator$restoreDormantPrimary$1;
        int i;
        int i2;
        kw6 kw6Var;
        kw6 kw6Var2;
        if (nv0Var instanceof SessionCoordinator$restoreDormantPrimary$1) {
            sessionCoordinator$restoreDormantPrimary$1 = (SessionCoordinator$restoreDormantPrimary$1) nv0Var;
            int i3 = sessionCoordinator$restoreDormantPrimary$1.f12354w;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$restoreDormantPrimary$1.f12354w = i3 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$restoreDormantPrimary$1.f12352i;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$restoreDormantPrimary$1.f12354w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    int m5343d = this.primaryLedger.m5343d();
                    CoroutineDispatcher coroutineDispatcher = this.io;
                    SessionCoordinator$restoreDormantPrimary$session$1 sessionCoordinator$restoreDormantPrimary$session$1 = new SessionCoordinator$restoreDormantPrimary$session$1(this, null);
                    sessionCoordinator$restoreDormantPrimary$1.f12350d = m5343d;
                    sessionCoordinator$restoreDormantPrimary$1.f12354w = 1;
                    Object m15243g = BuildersKt.m15243g(coroutineDispatcher, sessionCoordinator$restoreDormantPrimary$session$1, sessionCoordinator$restoreDormantPrimary$1);
                    if (m15243g != obj2) {
                        i2 = m5343d;
                        obj = m15243g;
                    }
                    return obj2;
                }
                if (i == 1) {
                    i2 = sessionCoordinator$restoreDormantPrimary$1.f12350d;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i == 2) {
                        AbstractC3244b.m14748b(obj);
                        if (obj == StoredPrimaryState.f12559i) {
                            m5465q1();
                        }
                        return Boolean.FALSE;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return Boolean.FALSE;
                    }
                    i2 = sessionCoordinator$restoreDormantPrimary$1.f12350d;
                    kw6Var2 = (kw6) sessionCoordinator$restoreDormantPrimary$1.f12351e;
                    AbstractC3244b.m14748b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return Boolean.TRUE;
                    }
                    String m15748j = kw6Var2.m15748j();
                    sessionCoordinator$restoreDormantPrimary$1.f12351e = null;
                    sessionCoordinator$restoreDormantPrimary$1.f12350d = i2;
                    sessionCoordinator$restoreDormantPrimary$1.f12354w = 4;
                }
                kw6Var = (kw6) obj;
                if (kw6Var != null) {
                    CoroutineDispatcher coroutineDispatcher2 = this.io;
                    SessionCoordinator$restoreDormantPrimary$2 sessionCoordinator$restoreDormantPrimary$2 = new SessionCoordinator$restoreDormantPrimary$2(this, null);
                    sessionCoordinator$restoreDormantPrimary$1.f12351e = null;
                    sessionCoordinator$restoreDormantPrimary$1.f12350d = i2;
                    sessionCoordinator$restoreDormantPrimary$1.f12354w = 2;
                    obj = BuildersKt.m15243g(coroutineDispatcher2, sessionCoordinator$restoreDormantPrimary$2, sessionCoordinator$restoreDormantPrimary$1);
                } else {
                    sessionCoordinator$restoreDormantPrimary$1.f12351e = kw6Var;
                    sessionCoordinator$restoreDormantPrimary$1.f12350d = i2;
                    sessionCoordinator$restoreDormantPrimary$1.f12354w = 3;
                    Object m5479v1 = m5479v1(kw6Var, i2, sessionCoordinator$restoreDormantPrimary$1);
                    if (m5479v1 != obj2) {
                        kw6Var2 = kw6Var;
                        obj = m5479v1;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                }
                return obj2;
            }
        }
        sessionCoordinator$restoreDormantPrimary$1 = new SessionCoordinator$restoreDormantPrimary$1(this, nv0Var);
        Object obj3 = sessionCoordinator$restoreDormantPrimary$1.f12352i;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$restoreDormantPrimary$1.f12354w;
        if (i != 0) {
        }
        kw6Var = (kw6) obj3;
        if (kw6Var != null) {
        }
        return obj22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final boolean m5395R0(SessionCoordinator sessionCoordinator, PrimarySessionLedger.C1735a c1735a) {
        return sessionCoordinator.primaryLedger.m5341b(c1735a, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R1 */
    public final Object m5396R1(kw6 kw6Var, int i, String str, nv0<? super String> nv0Var) {
        boolean m5470s1 = m5470s1(kw6Var.m15748j());
        PrimarySessionLedger primarySessionLedger = this.primaryLedger;
        if (m5470s1) {
            pi5 pi5Var = new pi5(2);
            pi5Var.f34681e = this;
            VarHandle.storeStoreFence();
            return primarySessionLedger.m5347h(pi5Var, new SessionCoordinator$restoreMigratedPrimary$3(this, kw6Var, str, null), nv0Var);
        }
        if (primarySessionLedger.m5342c(i)) {
            return str;
        }
        if (!this.primaryLedger.m5341b(null, new PrimarySessionLedger.C1735a(kw6Var.m15748j()))) {
            return null;
        }
        WorkOsPrimaryArm m16849a = this.workOsPrimaryArm.m16849a();
        if (m16849a != null) {
            WorkOsPrimaryArm workOsPrimaryArm = m16849a == WorkOsPrimaryArm.f12606i ? m16849a : null;
            if (workOsPrimaryArm != null) {
                this.workOsPrimaryArm.m16850b(workOsPrimaryArm, false);
            }
        }
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj, "restored", m5468r1(), null, null, null, null, 60, null);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos restored migrated primary session");
        m5355C1(kw6Var.m15745g());
        return kw6Var.m15745g();
    }

    /* renamed from: S0 */
    private final Long m5398S0() {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Long.valueOf(this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        return (Long) m14747a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S1 */
    public static final boolean m5399S1(SessionCoordinator sessionCoordinator) {
        return sessionCoordinator.primaryLedger.m5345f() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public final boolean m5401T0() {
        pk6 pk6Var;
        String str;
        xk6 m5506c1 = m5506c1();
        if (m5506c1 == null || (pk6Var = m5506c1.f42508g) == null || (str = pk6Var.f34732i) == null) {
            return false;
        }
        return C1724h.m5257a(str, ((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).distinctId(), new SessionCoordinator$flagsFreshForLiveSupabaseUser$1(FeatureFlagsState.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: T1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5402T1(nv0<? super InterfaceC1747c> nv0Var) {
        SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1 sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1;
        int i;
        int i2;
        int i3;
        int i4;
        try {
            if (nv0Var instanceof SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1) {
                sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1 = (SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1) nv0Var;
                int i5 = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v = i5 - Integer.MIN_VALUE;
                    Object obj = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12364e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v;
                    String str = null;
                    Object[] objArr = 0;
                    int i6 = 2;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        int m5343d = this.primaryLedger.m5343d();
                        if (m5425d1() != null) {
                            String str2 = (String) this._accessTokenStateFlow.getValue();
                            return str2 != null ? new InterfaceC1747c.d(str2, str, i6, objArr == true ? 1 : 0) : InterfaceC1747c.a.f12160a;
                        }
                        if (m5506c1() != null) {
                            return InterfaceC1747c.e.f12165a;
                        }
                        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                        sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12363d = m5343d;
                        sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v = 1;
                        Object m5656M = workOsSessionDelegate.m5656M(sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1);
                        if (m5656M != coroutineSingletons) {
                            i2 = m5343d;
                            obj = m5656M;
                        }
                        return coroutineSingletons;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i4 = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12363d;
                        AbstractC3244b.m14748b(obj);
                        kw6 kw6Var = (kw6) obj;
                        return kw6Var != null ? InterfaceC1747c.e.f12165a : m5470s1(kw6Var.m15748j()) ? InterfaceC1747c.b.f12161a : m5484x0(kw6Var, i4);
                    }
                    i2 = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12363d;
                    AbstractC3244b.m14748b(obj);
                    i3 = C1749e.f12199b[((StoredPrimaryState) obj).ordinal()];
                    if (i3 != 1) {
                        this.primaryRecordUnreadable = false;
                        return InterfaceC1747c.c.f12162a;
                    }
                    if (i3 == 2) {
                        m5465q1();
                        return InterfaceC1747c.f.f12166a;
                    }
                    if (i3 != 3) {
                        ra0.m18540d();
                        return null;
                    }
                    this.primaryRecordUnreadable = false;
                    WorkOsSessionDelegate workOsSessionDelegate2 = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                    sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12363d = i2;
                    sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v = 2;
                    obj = workOsSessionDelegate2.m5650F(sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1);
                    if (obj != coroutineSingletons) {
                        i4 = i2;
                        kw6 kw6Var2 = (kw6) obj;
                        if (kw6Var2 != null) {
                        }
                    }
                    return coroutineSingletons;
                }
            }
            if (i != 0) {
            }
            i3 = C1749e.f12199b[((StoredPrimaryState) obj).ordinal()];
            if (i3 != 1) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos primary restore failed type=", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            return InterfaceC1747c.e.f12165a;
        }
        sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1 = new SessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1(this, nv0Var);
        Object obj2 = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12364e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$restoreOrKeepWorkOsPrimaryToken$1.f12366v;
        String str3 = null;
        Object[] objArr2 = 0;
        int i62 = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: U1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5404U1(nv0<? super Unit> nv0Var) {
        SessionCoordinator$retryUnreadablePrimaryRestore$1 sessionCoordinator$retryUnreadablePrimaryRestore$1;
        int i;
        InterfaceC1747c interfaceC1747c;
        if (nv0Var instanceof SessionCoordinator$retryUnreadablePrimaryRestore$1) {
            sessionCoordinator$retryUnreadablePrimaryRestore$1 = (SessionCoordinator$retryUnreadablePrimaryRestore$1) nv0Var;
            int i2 = sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$retryUnreadablePrimaryRestore$1.f12368e;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!this.primaryRecordUnreadable || this.primaryLedger.m5345f() != null || m5506c1() != null) {
                        return Unit.f27308a;
                    }
                    sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v = 1;
                    obj = m5402T1(sessionCoordinator$retryUnreadablePrimaryRestore$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        if (((Boolean) obj).booleanValue()) {
                            this._authStatusStateFlow.setValue(InterfaceC3808vu.a.f40693a);
                        }
                        return Unit.f27308a;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                interfaceC1747c = (InterfaceC1747c) obj;
                if (interfaceC1747c instanceof InterfaceC1747c.d) {
                    sessionCoordinator$retryUnreadablePrimaryRestore$1.f12367d = null;
                    sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v = 2;
                    obj = m5482w1((InterfaceC1747c.d) interfaceC1747c, sessionCoordinator$retryUnreadablePrimaryRestore$1);
                }
                return Unit.f27308a;
            }
        }
        sessionCoordinator$retryUnreadablePrimaryRestore$1 = new SessionCoordinator$retryUnreadablePrimaryRestore$1(this, nv0Var);
        Object obj3 = sessionCoordinator$retryUnreadablePrimaryRestore$1.f12368e;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$retryUnreadablePrimaryRestore$1.f12370v;
        if (i != 0) {
        }
        interfaceC1747c = (InterfaceC1747c) obj3;
        if (interfaceC1747c instanceof InterfaceC1747c.d) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(1:(3:12|13|(1:15)(2:17|(1:19)(4:20|(1:22)(1:28)|23|(2:25|26)(1:27))))(2:29|30))(5:31|32|33|(3:36|13|(0)(0))|35))(2:38|39))(3:57|58|(2:60|35))|40|41|(1:43)(2:44|(1:46)(2:47|(2:49|(1:51)(1:52))(2:54|55)))))|67|6|7|(0)(0)|40|41|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a3, code lost:
    
        if (r10.mo15278q0(r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ea, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00eb, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0066, code lost:
    
        r10 = com.wispr.auth.session.InterfaceC1759b.c.f12509a;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* renamed from: V1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5406V1(PrimarySessionLedger.C1735a c1735a, nv0<? super String> nv0Var) {
        SessionCoordinator$reviveDormantSupabase$1 sessionCoordinator$reviveDormantSupabase$1;
        int i;
        Object obj;
        PrimarySessionLedger.C1735a c1735a2;
        dj5 dj5Var;
        try {
            if (nv0Var instanceof SessionCoordinator$reviveDormantSupabase$1) {
                sessionCoordinator$reviveDormantSupabase$1 = (SessionCoordinator$reviveDormantSupabase$1) nv0Var;
                int i2 = sessionCoordinator$reviveDormantSupabase$1.f12375w;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sessionCoordinator$reviveDormantSupabase$1.f12375w = i2 - Integer.MIN_VALUE;
                    Object obj2 = sessionCoordinator$reviveDormantSupabase$1.f12373i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sessionCoordinator$reviveDormantSupabase$1.f12375w;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        SupabaseProvider supabaseProvider = this.supabaseProvider;
                        sessionCoordinator$reviveDormantSupabase$1.f12371d = c1735a;
                        sessionCoordinator$reviveDormantSupabase$1.f12375w = 1;
                        obj2 = supabaseProvider.m5566q(sessionCoordinator$reviveDormantSupabase$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                c1735a = (PrimarySessionLedger.C1735a) sessionCoordinator$reviveDormantSupabase$1.f12371d;
                                AbstractC3244b.m14748b(obj2);
                                SessionCoordinator$reviveDormantSupabase$settled$1 sessionCoordinator$reviveDormantSupabase$settled$1 = new SessionCoordinator$reviveDormantSupabase$settled$1(this, null);
                                sessionCoordinator$reviveDormantSupabase$1.f12371d = c1735a;
                                sessionCoordinator$reviveDormantSupabase$1.f12372e = null;
                                sessionCoordinator$reviveDormantSupabase$1.f12375w = 3;
                                obj2 = TimeoutKt.m15383c(15000L, sessionCoordinator$reviveDormantSupabase$settled$1, sessionCoordinator$reviveDormantSupabase$1);
                                if (obj2 != coroutineSingletons) {
                                    c1735a2 = c1735a;
                                    dj5Var = (dj5) obj2;
                                    if (dj5Var != null) {
                                    }
                                }
                                return coroutineSingletons;
                            }
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c1735a2 = (PrimarySessionLedger.C1735a) sessionCoordinator$reviveDormantSupabase$1.f12371d;
                            AbstractC3244b.m14748b(obj2);
                            dj5Var = (dj5) obj2;
                            if (dj5Var != null) {
                                return "timeout";
                            }
                            if (!(dj5Var instanceof zi5)) {
                                return bw6.REVIVE_DEAD_RT;
                            }
                            pk6 pk6Var = ((zi5) dj5Var).f44484a.f42508g;
                            if (Intrinsics.m14858c(pk6Var != null ? pk6Var.f34732i : null, c1735a2.getUserId())) {
                                return null;
                            }
                            return bw6.REVIVE_OTHER_USER;
                        }
                        c1735a = (PrimarySessionLedger.C1735a) sessionCoordinator$reviveDormantSupabase$1.f12371d;
                        AbstractC3244b.m14748b(obj2);
                    }
                    obj = (InterfaceC1759b) obj2;
                    if (!Intrinsics.m14858c(obj, InterfaceC1759b.a.f12507a)) {
                        return null;
                    }
                    if (Intrinsics.m14858c(obj, InterfaceC1759b.c.f12509a)) {
                        return bw6.REVIVE_UNREADABLE;
                    }
                    if (!(obj instanceof InterfaceC1759b.b)) {
                        ra0.m18540d();
                        return null;
                    }
                    if (!Intrinsics.m14858c(((InterfaceC1759b.b) obj).m5578d(), c1735a.getUserId())) {
                        return bw6.REVIVE_OTHER_USER;
                    }
                    Deferred<Unit> m5559i = this.supabaseProvider.m5559i(SupabaseStartReason.f12499i);
                    sessionCoordinator$reviveDormantSupabase$1.f12371d = c1735a;
                    sessionCoordinator$reviveDormantSupabase$1.f12372e = null;
                    sessionCoordinator$reviveDormantSupabase$1.f12375w = 2;
                }
            }
            if (i != 0) {
            }
            obj = (InterfaceC1759b) obj2;
            if (!Intrinsics.m14858c(obj, InterfaceC1759b.a.f12507a)) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
            return bw6.REVIVE_START_FAILED;
        }
        sessionCoordinator$reviveDormantSupabase$1 = new SessionCoordinator$reviveDormantSupabase$1(this, nv0Var);
        Object obj22 = sessionCoordinator$reviveDormantSupabase$1.f12373i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$reviveDormantSupabase$1.f12375w;
    }

    /* renamed from: X1 */
    public static /* synthetic */ Object m5409X1(SessionCoordinator sessionCoordinator, SessionEndReason sessionEndReason, SessionEndReason sessionEndReason2, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            sessionEndReason2 = sessionEndReason;
        }
        return sessionCoordinator.m5500W1(sessionEndReason, sessionEndReason2, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y1 */
    public static final boolean m5411Y1(SessionCoordinator sessionCoordinator) {
        sessionCoordinator.primaryLedger.m5340a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01b5, code lost:
    
        if (m5392Q0(r21, r3, r4, false, r4, r5, 4, null) == r8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ea, code lost:
    
        if (m5392Q0(r21, r1, r0, false, r4, r5, 4, null) == r8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00ce, code lost:
    
        if (r4 == r8) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* renamed from: Z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5413Z1(String str, boolean z, nv0<? super InterfaceC1730n> nv0Var) {
        SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1;
        int i;
        PrimarySessionLedger.C1735a m5345f;
        Object m5689f;
        InterfaceC1775e m21181e;
        String str2 = str;
        boolean z2 = z;
        if (nv0Var instanceof SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1) {
            sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 = (SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1) nv0Var;
            int i2 = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1.f12393M;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1.f12393M = i2 - Integer.MIN_VALUE;
                SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12 = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1;
                Object obj = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12391B;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12393M;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    m5345f = this.primaryLedger.m5345f();
                    if (m5345f != null && str2 != null && C1724h.m5259c(m5345f.getUserId(), str2)) {
                        String m5455m1 = m5455m1(m5345f, str2);
                        if (m5455m1 != null) {
                            return new InterfaceC1730n.a(m5455m1);
                        }
                        if (z2 && !this.rejectedBearerBackoff.m19723a(str2, System.currentTimeMillis())) {
                            m5354C0(str);
                            return InterfaceC1730n.b.f11952a;
                        }
                        WorkOsTokenRotator workOsTokenRotator = (WorkOsTokenRotator) ((te1) this.workOsTokenRotator).get();
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12394d = str2;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12395e = m5345f;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12390A = z2;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12393M = 1;
                        m5689f = workOsTokenRotator.m5689f(sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12);
                    }
                    return null;
                }
                if (i != 1) {
                    if (i == 2) {
                        AbstractC3244b.m14748b(obj);
                        return InterfaceC1730n.b.f11952a;
                    }
                    if (i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return InterfaceC1730n.b.f11952a;
                }
                boolean z3 = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12390A;
                PrimarySessionLedger.C1735a c1735a = (PrimarySessionLedger.C1735a) sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12395e;
                String str3 = (String) sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12394d;
                AbstractC3244b.m14748b(obj);
                z2 = z3;
                str2 = str3;
                m5689f = obj;
                m5345f = c1735a;
                y85 y85Var = (y85) m5689f;
                m21181e = y85Var.m21181e();
                if (!(m21181e instanceof InterfaceC1775e.b)) {
                    if (this.primaryLedger.m5345f() == m5345f) {
                        InterfaceC1775e.b bVar = (InterfaceC1775e.b) m21181e;
                        if (m5485x1(str2, bVar.m5735f().m15745g())) {
                            m5352B1(bVar.m5735f().m15745g());
                        }
                        ((WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get()).m5658O(bVar.m5735f().m15746h());
                        String m15745g = bVar.m5735f().m15745g();
                        if (z2 && Intrinsics.m14858c(this._accessTokenStateFlow.getValue(), m15745g)) {
                            this.rejectedBearerBackoff.m19724b(str2, m15745g, System.currentTimeMillis());
                        }
                        if (y85Var.m21182f()) {
                            Object obj2 = ((te1) this.analyticsInteractor).get();
                            obj2.getClass();
                            AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj2;
                            String m5468r1 = m5468r1();
                            WorkOsHost m5734e = bVar.m5734e();
                            AnalyticsInteractor.captureWorkOsPrimaryResult$default(analyticsInteractor, bw6.RENEWED, m5468r1, null, null, m5734e != null ? m5734e.getLabel() : null, null, 44, null);
                        }
                    }
                    return new InterfaceC1730n.c(((InterfaceC1775e.b) m21181e).m5735f().m15745g());
                }
                if (m21181e instanceof InterfaceC1775e.d) {
                    if (y85Var.m21182f()) {
                        w26 m20757a = x26.m20757a(str2, System.currentTimeMillis(), m5398S0());
                        SessionEndReason sessionEndReason = SessionEndReason.f12532A;
                        vd3 vd3Var = new vd3(22);
                        vd3Var.f40299e = (InterfaceC1775e.d) m21181e;
                        vd3Var.f40300i = m20757a;
                        VarHandle.storeStoreFence();
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12394d = null;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12395e = null;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12396i = null;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12397v = null;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12398w = null;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12390A = z2;
                        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12393M = 2;
                    }
                    return InterfaceC1730n.b.f11952a;
                }
                String str4 = str2;
                PrimarySessionLedger.C1735a c1735a2 = m5345f;
                if (!Intrinsics.m14858c(m21181e, InterfaceC1775e.a.f12828a)) {
                    if (m21181e instanceof InterfaceC1775e.e) {
                        if (y85Var.m21182f() && this.primaryLedger.m5345f() == c1735a2) {
                            m5357D0(str4, (InterfaceC1775e.e) m21181e);
                        }
                        return InterfaceC1730n.b.f11952a;
                    }
                    if (Intrinsics.m14858c(m21181e, InterfaceC1775e.c.f12831a)) {
                        return InterfaceC1730n.b.f11952a;
                    }
                    ra0.m18540d();
                    return null;
                }
                if (y85Var.m21182f()) {
                    SessionEndReason sessionEndReason2 = SessionEndReason.f12532A;
                    lf5 lf5Var = new lf5(9);
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12394d = null;
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12395e = null;
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12396i = null;
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12397v = null;
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12390A = z2;
                    sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$12.f12393M = 3;
                }
                return InterfaceC1730n.b.f11952a;
                return coroutineSingletons;
            }
        }
        sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 = new SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1(this, nv0Var);
        SessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1 sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$122 = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$1;
        Object obj3 = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$122.f12391B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$rotateWorkOsPrimaryBearerOrNull$122.f12393M;
        if (i != 0) {
        }
        y85 y85Var2 = (y85) m5689f;
        m21181e = y85Var2.m21181e();
        if (!(m21181e instanceof InterfaceC1775e.b)) {
        }
    }

    /* renamed from: a2 */
    public static /* synthetic */ Object m5416a2(SessionCoordinator sessionCoordinator, String str, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return sessionCoordinator.m5413Z1(str, z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b2 */
    public static final C1746b m5419b2(InterfaceC1775e interfaceC1775e, w26 w26Var, boolean z) {
        InterfaceC1775e.d dVar = (InterfaceC1775e.d) interfaceC1775e;
        String label = dVar.m5740e().getLabel();
        WorkOsHost m5741f = dVar.m5741f();
        return new C1746b(bw6.RENEW_TERMINAL, label, m5741f != null ? m5741f.getLabel() : null, w26Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c2 */
    public static final C1746b m5422c2(boolean z) {
        return new C1746b(bw6.RENEW_TERMINAL, f12020S, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public final String m5425d1() {
        return this.primaryLedger.m5346g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01b4, code lost:
    
        if (r1 == r10) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0130, code lost:
    
        if (com.wispr.auth.workos.WorkOsSessionDelegate.m5635b(r4, null, 0, r7, 3, null) == r10) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* renamed from: d2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5426d2(String str, nv0<? super Unit> nv0Var) {
        SessionCoordinator$runMigration$1 sessionCoordinator$runMigration$1;
        int i;
        WorkOsSessionDelegate workOsSessionDelegate;
        int i2;
        dw6 dw6Var;
        int i3;
        String str2;
        InterfaceC1774d interfaceC1774d;
        if (nv0Var instanceof SessionCoordinator$runMigration$1) {
            sessionCoordinator$runMigration$1 = (SessionCoordinator$runMigration$1) nv0Var;
            int i4 = sessionCoordinator$runMigration$1.f12404O;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$runMigration$1.f12404O = i4 - Integer.MIN_VALUE;
                SessionCoordinator$runMigration$1 sessionCoordinator$runMigration$12 = sessionCoordinator$runMigration$1;
                Object obj = sessionCoordinator$runMigration$12.f12402M;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$runMigration$12.f12404O;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Object obj3 = ((te1) this.workOsSessionDelegate).get();
                    obj3.getClass();
                    WorkOsSessionDelegate workOsSessionDelegate2 = (WorkOsSessionDelegate) obj3;
                    dw6 dw6Var2 = new dw6(this.workOsPrimaryArm.m16849a());
                    ?? r6 = (!Intrinsics.m14858c(this.migratePrimaryCoolOffUserId.get(), str) && ((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).isWorkosMigratePrimaryEnabled() && dw6Var2.m9665d() == WorkOsPrimaryArm.f12606i) ? 1 : 0;
                    int m5343d = this.primaryLedger.m5343d();
                    AuthenticationApi authenticationApi = this.workOsAuthService;
                    sessionCoordinator$runMigration$12.f12405d = str;
                    sessionCoordinator$runMigration$12.f12406e = workOsSessionDelegate2;
                    sessionCoordinator$runMigration$12.f12407i = dw6Var2;
                    sessionCoordinator$runMigration$12.f12399A = r6;
                    sessionCoordinator$runMigration$12.f12400B = m5343d;
                    sessionCoordinator$runMigration$12.f12404O = 1;
                    Object m5647v = WorkOsSessionDelegate.m5647v(workOsSessionDelegate2, authenticationApi, str, 0L, r6, sessionCoordinator$runMigration$12, 4, null);
                    if (m5647v != obj2) {
                        workOsSessionDelegate = workOsSessionDelegate2;
                        obj = m5647v;
                        i2 = r6;
                        dw6Var = dw6Var2;
                        i3 = m5343d;
                        str2 = str;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i == 2) {
                        Exception exc = (Exception) sessionCoordinator$runMigration$12.f12409w;
                        AbstractC3244b.m14748b(obj);
                        throw exc;
                    }
                    if (i == 3) {
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    if (i != 4) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.supabaseProvider.m5569u();
                    }
                    return Unit.f27308a;
                }
                i3 = sessionCoordinator$runMigration$12.f12400B;
                i2 = sessionCoordinator$runMigration$12.f12399A;
                dw6 dw6Var3 = (dw6) sessionCoordinator$runMigration$12.f12407i;
                WorkOsSessionDelegate workOsSessionDelegate3 = (WorkOsSessionDelegate) sessionCoordinator$runMigration$12.f12406e;
                str2 = (String) sessionCoordinator$runMigration$12.f12405d;
                AbstractC3244b.m14748b(obj);
                dw6Var = dw6Var3;
                workOsSessionDelegate = workOsSessionDelegate3;
                interfaceC1774d = (InterfaceC1774d) obj;
                if (!(interfaceC1774d instanceof InterfaceC1774d.a)) {
                    try {
                        boolean m5473t1 = m5473t1(str2, (InterfaceC1774d.a) interfaceC1774d);
                        if (!m5473t1) {
                            sessionCoordinator$runMigration$12.f12405d = null;
                            sessionCoordinator$runMigration$12.f12406e = null;
                            sessionCoordinator$runMigration$12.f12407i = null;
                            sessionCoordinator$runMigration$12.f12408v = null;
                            sessionCoordinator$runMigration$12.f12399A = i2;
                            sessionCoordinator$runMigration$12.f12400B = i3;
                            sessionCoordinator$runMigration$12.f12401L = m5473t1;
                            sessionCoordinator$runMigration$12.f12404O = 3;
                        }
                    } catch (Exception e) {
                        sessionCoordinator$runMigration$12.f12405d = null;
                        sessionCoordinator$runMigration$12.f12406e = null;
                        sessionCoordinator$runMigration$12.f12407i = null;
                        sessionCoordinator$runMigration$12.f12408v = null;
                        sessionCoordinator$runMigration$12.f12409w = e;
                        sessionCoordinator$runMigration$12.f12399A = i2;
                        sessionCoordinator$runMigration$12.f12400B = i3;
                        sessionCoordinator$runMigration$12.f12404O = 2;
                        if (WorkOsSessionDelegate.m5635b(workOsSessionDelegate, null, 0L, sessionCoordinator$runMigration$12, 3, null) != obj2) {
                            throw e;
                        }
                    }
                } else if (interfaceC1774d instanceof InterfaceC1774d.b) {
                    if (!Intrinsics.m14858c(m5502Y0(), str2)) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos account changed mid-migrate; discarding the primary session", (Throwable) null, 4, (Object) null);
                    } else if (this.primaryLedger.m5345f() != null) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos primary session already live; discarding the migrate hand-off");
                    } else {
                        InterfaceC1774d.b bVar = (InterfaceC1774d.b) interfaceC1774d;
                        String m5727f = bVar.m5727f();
                        String m5728g = bVar.m5728g();
                        String m5729h = bVar.m5729h();
                        UserMetadata m5504a1 = m5504a1();
                        Integer num = new Integer(i3);
                        sessionCoordinator$runMigration$12.f12405d = null;
                        sessionCoordinator$runMigration$12.f12406e = null;
                        sessionCoordinator$runMigration$12.f12407i = null;
                        sessionCoordinator$runMigration$12.f12408v = null;
                        sessionCoordinator$runMigration$12.f12399A = i2;
                        sessionCoordinator$runMigration$12.f12400B = i3;
                        sessionCoordinator$runMigration$12.f12404O = 4;
                        obj = m5516z1(m5727f, m5728g, m5729h, "migrate", dw6Var, m5504a1, false, num, sessionCoordinator$runMigration$12);
                    }
                } else if (!Intrinsics.m14858c(interfaceC1774d, InterfaceC1774d.d.f12827a) && !Intrinsics.m14858c(interfaceC1774d, InterfaceC1774d.c.f12826a)) {
                    ra0.m18540d();
                    return null;
                }
                return Unit.f27308a;
            }
        }
        sessionCoordinator$runMigration$1 = new SessionCoordinator$runMigration$1(this, nv0Var);
        SessionCoordinator$runMigration$1 sessionCoordinator$runMigration$122 = sessionCoordinator$runMigration$1;
        Object obj4 = sessionCoordinator$runMigration$122.f12402M;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$runMigration$122.f12404O;
        if (i != 0) {
        }
        interfaceC1774d = (InterfaceC1774d) obj4;
        if (!(interfaceC1774d instanceof InterfaceC1774d.a)) {
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a4, code lost:
    
        if (m5482w1((com.wispr.auth.session.SessionCoordinator.InterfaceC1747c.d) r4, r2) == r3) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x008e, code lost:
    
        if (r4 == r3) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: e1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5429e1(boolean z, nv0<? super Unit> nv0Var) {
        SessionCoordinator$handleSupabaseSignedOut$1 sessionCoordinator$handleSupabaseSignedOut$1;
        int i;
        boolean z2;
        Object m5402T1;
        InterfaceC1747c interfaceC1747c;
        boolean m14858c;
        String m5468r1;
        boolean z3;
        boolean z4;
        String str;
        String str2;
        boolean z5;
        int i2;
        MutableStateFlow<UserMetadata> mutableStateFlow;
        boolean z6;
        if (nv0Var instanceof SessionCoordinator$handleSupabaseSignedOut$1) {
            sessionCoordinator$handleSupabaseSignedOut$1 = (SessionCoordinator$handleSupabaseSignedOut$1) nv0Var;
            int i3 = sessionCoordinator$handleSupabaseSignedOut$1.f12239L;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$handleSupabaseSignedOut$1.f12239L = i3 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$handleSupabaseSignedOut$1.f12237A;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$handleSupabaseSignedOut$1.f12239L;
                int i4 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    z2 = z;
                    sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z2;
                    sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 1;
                    m5402T1 = m5402T1(sessionCoordinator$handleSupabaseSignedOut$1);
                } else if (i == 1) {
                    boolean z7 = sessionCoordinator$handleSupabaseSignedOut$1.f12240d;
                    AbstractC3244b.m14748b(obj);
                    m5402T1 = obj;
                    z2 = z7;
                } else {
                    if (i == 2) {
                        AbstractC3244b.m14748b(obj);
                        return Unit.f27308a;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z6 = sessionCoordinator$handleSupabaseSignedOut$1.f12240d;
                            AbstractC3244b.m14748b(obj);
                            if (z6) {
                                this._sessionExpiredEvent.mo15489b(Unit.f27308a);
                            }
                            this.deviceRegistered = false;
                            if (!Intrinsics.m14858c(this._authStatusStateFlow.getValue(), InterfaceC3808vu.b.f40694a)) {
                                this.pendingFreshSignIn.set(false);
                            }
                            return Unit.f27308a;
                        }
                        i2 = sessionCoordinator$handleSupabaseSignedOut$1.f12244w;
                        z5 = sessionCoordinator$handleSupabaseSignedOut$1.f12241e;
                        z3 = sessionCoordinator$handleSupabaseSignedOut$1.f12240d;
                        AbstractC3244b.m14748b(obj);
                        mutableStateFlow = this._userMetadataStateFlow;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12242i = null;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12243v = null;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z3;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12241e = z5;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12244w = i2;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 5;
                        if (mutableStateFlow.emit(null, sessionCoordinator$handleSupabaseSignedOut$1) != obj2) {
                            z6 = z3;
                            if (z6) {
                            }
                            this.deviceRegistered = false;
                            if (!Intrinsics.m14858c(this._authStatusStateFlow.getValue(), InterfaceC3808vu.b.f40694a)) {
                            }
                            return Unit.f27308a;
                        }
                        return obj2;
                    }
                    z4 = sessionCoordinator$handleSupabaseSignedOut$1.f12241e;
                    z3 = sessionCoordinator$handleSupabaseSignedOut$1.f12240d;
                    str = (String) sessionCoordinator$handleSupabaseSignedOut$1.f12243v;
                    AbstractC3244b.m14748b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        str2 = str;
                        if (this.primaryLedger.m5345f() != null) {
                            return Unit.f27308a;
                        }
                        if (z4 && i4 != 0) {
                            Object obj3 = ((te1) this.analyticsInteractor).get();
                            obj3.getClass();
                            AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj3, bw6.KILLSWITCH_ACTED, str2, null, null, null, null, 60, null);
                        }
                        if (i4 != 0) {
                            m5390P1();
                        }
                        if (this.supabaseSpanOpen) {
                            this.supabaseSpanOpen = false;
                            m5359E0(z3 ? C3958zu.f44762s : "session_ended");
                        }
                        MutableStateFlow<String> mutableStateFlow2 = this._accessTokenStateFlow;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12242i = null;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12243v = null;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z3;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12241e = z4;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12244w = i4;
                        sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 4;
                        if (mutableStateFlow2.emit(null, sessionCoordinator$handleSupabaseSignedOut$1) != obj2) {
                            z5 = z4;
                            i2 = i4;
                            mutableStateFlow = this._userMetadataStateFlow;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12242i = null;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12243v = null;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z3;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12241e = z5;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12244w = i2;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 5;
                            if (mutableStateFlow.emit(null, sessionCoordinator$handleSupabaseSignedOut$1) != obj2) {
                            }
                        }
                        return obj2;
                    }
                    z2 = z3;
                    m5468r1 = str;
                    m14858c = z4;
                    z3 = z2;
                    z4 = m14858c;
                    i4 = 0;
                    str2 = m5468r1;
                    if (this.primaryLedger.m5345f() != null) {
                    }
                }
                interfaceC1747c = (InterfaceC1747c) m5402T1;
                if (interfaceC1747c instanceof InterfaceC1747c.d) {
                    if (!Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.a.f12160a)) {
                        if (!Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.e.f12165a) && !Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.c.f12162a) && !Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.b.f12161a) && !Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.f.f12166a)) {
                            ra0.m18540d();
                            return null;
                        }
                        if (this.primaryLedger.m5345f() != null) {
                            return Unit.f27308a;
                        }
                        m14858c = Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.b.f12161a);
                        m5468r1 = m5468r1();
                        if (!Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.f.f12166a)) {
                            SessionEndReason sessionEndReason = m14858c ? SessionEndReason.f12533B : SessionEndReason.f12537i;
                            boolean z8 = !Intrinsics.m14858c(interfaceC1747c, InterfaceC1747c.c.f12162a);
                            sessionCoordinator$handleSupabaseSignedOut$1.f12242i = null;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12243v = m5468r1;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z2;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12241e = m14858c;
                            sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 3;
                            Object m5362F0 = m5362F0(sessionEndReason, z8, sessionCoordinator$handleSupabaseSignedOut$1);
                            if (m5362F0 != obj2) {
                                z3 = z2;
                                obj = m5362F0;
                                z4 = m14858c;
                                str = m5468r1;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                            }
                        }
                        z3 = z2;
                        z4 = m14858c;
                        i4 = 0;
                        str2 = m5468r1;
                        if (this.primaryLedger.m5345f() != null) {
                        }
                    }
                    return Unit.f27308a;
                }
                sessionCoordinator$handleSupabaseSignedOut$1.f12242i = null;
                sessionCoordinator$handleSupabaseSignedOut$1.f12240d = z2;
                sessionCoordinator$handleSupabaseSignedOut$1.f12239L = 2;
                return obj2;
            }
        }
        sessionCoordinator$handleSupabaseSignedOut$1 = new SessionCoordinator$handleSupabaseSignedOut$1(this, nv0Var);
        Object obj4 = sessionCoordinator$handleSupabaseSignedOut$1.f12237A;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$handleSupabaseSignedOut$1.f12239L;
        int i42 = 1;
        if (i != 0) {
        }
        interfaceC1747c = (InterfaceC1747c) m5402T1;
        if (interfaceC1747c instanceof InterfaceC1747c.d) {
        }
        return obj22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e2 */
    public final boolean m5430e2() {
        return ((AnalyticsInteractor) ((te1) this.analyticsInteractor).get()).isFeatureEnabled(RemoteConfigKeys.AndroidBackgroundSessionResume.getKey(), true, Boolean.FALSE);
    }

    /* renamed from: g2 */
    private final void m5435g2() {
        BuildersKt.m15240d(this.coroutineScope, this.io, null, new SessionCoordinator$startWorkOsRenewalSweep$1(this, null), 2);
    }

    /* renamed from: h1 */
    private final void m5438h1(String userId) {
        BuildersKt.m15240d(this.coroutineScope, this.io, null, new SessionCoordinator$launchPrimaryMetadataRefresh$1(this, userId, null), 2);
    }

    /* renamed from: h2 */
    private final void m5439h2(String userId, UserMetadata profile) {
        BuildersKt.m15240d(this.coroutineScope, this.io, null, new SessionCoordinator$storePrimaryProfile$1(this, profile, userId, null), 2);
    }

    /* renamed from: i1 */
    private final void m5442i1() {
        this.pendingFreshSignIn.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0130, code lost:
    
        if (r0 == r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        if (m5383N0(r0, r2, r8) == r3) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007f  */
    /* renamed from: i2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5443i2(String str, String str2, nv0<? super InterfaceC1748d> nv0Var) {
        SessionCoordinator$supabaseAuthenticatedAction$1 sessionCoordinator$supabaseAuthenticatedAction$1;
        int i;
        String str3;
        int m5343d;
        boolean z;
        Object m5646s;
        Object obj;
        Object obj2;
        Object obj3;
        String str4 = str;
        try {
            if (nv0Var instanceof SessionCoordinator$supabaseAuthenticatedAction$1) {
                sessionCoordinator$supabaseAuthenticatedAction$1 = (SessionCoordinator$supabaseAuthenticatedAction$1) nv0Var;
                int i2 = sessionCoordinator$supabaseAuthenticatedAction$1.f12428M;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sessionCoordinator$supabaseAuthenticatedAction$1.f12428M = i2 - Integer.MIN_VALUE;
                    SessionCoordinator$supabaseAuthenticatedAction$1 sessionCoordinator$supabaseAuthenticatedAction$12 = sessionCoordinator$supabaseAuthenticatedAction$1;
                    Object obj4 = sessionCoordinator$supabaseAuthenticatedAction$12.f12426B;
                    Object obj5 = CoroutineSingletons.f27361d;
                    i = sessionCoordinator$supabaseAuthenticatedAction$12.f12428M;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj4);
                        PrimarySessionLedger.C1735a m5345f = this.primaryLedger.m5345f();
                        boolean z2 = this.pendingFreshSignIn.get();
                        int i3 = C1749e.f12198a[C1724h.m5260d(m5345f != null ? m5345f.getUserId() : null, str2, z2).ordinal()];
                        if (i3 == 1) {
                            return InterfaceC1748d.b.f12182a;
                        }
                        if (i3 == 2) {
                            return InterfaceC1748d.a.f12181a;
                        }
                        if (i3 == 3) {
                            if (m5345f != null) {
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12429d = str4;
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12430e = null;
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12431i = null;
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12432v = null;
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12433w = z2;
                                sessionCoordinator$supabaseAuthenticatedAction$12.f12428M = 1;
                            }
                            str3 = str4;
                            return new InterfaceC1748d.c(str3);
                        }
                        if (i3 != 4) {
                            ra0.m18540d();
                            return null;
                        }
                        m5343d = this.primaryLedger.m5343d();
                        try {
                            Object obj6 = ((te1) this.workOsSessionDelegate).get();
                            obj6.getClass();
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12429d = str4;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12430e = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12431i = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12433w = z2;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12425A = m5343d;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12428M = 2;
                            m5646s = WorkOsSessionDelegate.m5646s((WorkOsSessionDelegate) obj6, str2, 0L, sessionCoordinator$supabaseAuthenticatedAction$12, 2, null);
                        } catch (Exception e) {
                            e = e;
                            z = z2;
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos restore failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                            obj = InterfaceC1776f.b.f12837a;
                            if (!Intrinsics.m14858c(obj, InterfaceC1776f.b.f12837a)) {
                            }
                            if (str4 == null) {
                            }
                        }
                        if (m5646s != obj5) {
                            z = z2;
                            obj2 = m5646s;
                            obj = (InterfaceC1776f) obj2;
                            if (!Intrinsics.m14858c(obj, InterfaceC1776f.b.f12837a)) {
                            }
                            if (str4 == null) {
                            }
                        }
                        return obj5;
                    }
                    if (i == 1) {
                        str3 = (String) sessionCoordinator$supabaseAuthenticatedAction$12.f12429d;
                        AbstractC3244b.m14748b(obj4);
                        return new InterfaceC1748d.c(str3);
                    }
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj4);
                        obj3 = obj4;
                        str4 = (String) obj3;
                        return str4 == null ? new InterfaceC1748d.c(str4) : InterfaceC1748d.b.f12182a;
                    }
                    int i4 = sessionCoordinator$supabaseAuthenticatedAction$12.f12425A;
                    z = sessionCoordinator$supabaseAuthenticatedAction$12.f12433w;
                    String str5 = (String) sessionCoordinator$supabaseAuthenticatedAction$12.f12429d;
                    try {
                        AbstractC3244b.m14748b(obj4);
                        m5343d = i4;
                        str4 = str5;
                        obj2 = obj4;
                        try {
                            obj = (InterfaceC1776f) obj2;
                        } catch (Exception e2) {
                            e = e2;
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos restore failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                            obj = InterfaceC1776f.b.f12837a;
                            if (!Intrinsics.m14858c(obj, InterfaceC1776f.b.f12837a)) {
                            }
                            if (str4 == null) {
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        m5343d = i4;
                        str4 = str5;
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos restore failed type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                        obj = InterfaceC1776f.b.f12837a;
                        if (!Intrinsics.m14858c(obj, InterfaceC1776f.b.f12837a)) {
                        }
                        if (str4 == null) {
                        }
                    }
                    if (!Intrinsics.m14858c(obj, InterfaceC1776f.b.f12837a)) {
                        if (obj instanceof InterfaceC1776f.a) {
                            str4 = ((InterfaceC1776f.a) obj).m5751d();
                        } else {
                            if (!(obj instanceof InterfaceC1776f.c)) {
                                ra0.m18540d();
                                return null;
                            }
                            kw6 m5755d = ((InterfaceC1776f.c) obj).m5755d();
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12429d = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12430e = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12431i = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12432v = null;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12433w = z;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12425A = m5343d;
                            sessionCoordinator$supabaseAuthenticatedAction$12.f12428M = 3;
                            Object m5396R1 = m5396R1(m5755d, m5343d, str4, sessionCoordinator$supabaseAuthenticatedAction$12);
                            obj3 = m5396R1;
                        }
                    }
                    if (str4 == null) {
                    }
                }
            }
            if (i != 0) {
            }
        } catch (CancellationException e4) {
            throw e4;
        }
        sessionCoordinator$supabaseAuthenticatedAction$1 = new SessionCoordinator$supabaseAuthenticatedAction$1(this, nv0Var);
        SessionCoordinator$supabaseAuthenticatedAction$1 sessionCoordinator$supabaseAuthenticatedAction$122 = sessionCoordinator$supabaseAuthenticatedAction$1;
        Object obj42 = sessionCoordinator$supabaseAuthenticatedAction$122.f12426B;
        Object obj52 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$supabaseAuthenticatedAction$122.f12428M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public final boolean m5446j1(String staleAccessToken) {
        return staleAccessToken != null && m5425d1() == null && m5430e2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public final void m5449k1() {
        xk6 m5506c1;
        pk6 pk6Var;
        String str;
        if (this.primaryLedger.m5345f() != null || (m5506c1 = m5506c1()) == null || (pk6Var = m5506c1.f42508g) == null || (str = pk6Var.f34732i) == null) {
            return;
        }
        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$migrateLiveSupabaseSession$1(this, str, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k2 */
    public final Object m5450k2(String str, String str2, SessionEndReason sessionEndReason, nv0<? super Unit> nv0Var) {
        TokenProvider m14480m = jz2.m14480m(jz2.m14476i(str), null, 2, null);
        TokenProvider tokenProvider = TokenProvider.f12565v;
        if (m14480m == tokenProvider && jz2.m14480m(jz2.m14476i(str2), null, 2, null) != tokenProvider) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos reverted to supabase after refresh; will re-migrate");
            Object obj = ((te1) this.workOsSessionDelegate).get();
            obj.getClass();
            Object m5635b = WorkOsSessionDelegate.m5635b((WorkOsSessionDelegate) obj, sessionEndReason, 0L, nv0Var, 2, null);
            return m5635b == CoroutineSingletons.f27361d ? m5635b : Unit.f27308a;
        }
        return Unit.f27308a;
    }

    /* renamed from: m1 */
    private final String m5455m1(PrimarySessionLedger.C1735a anchor, String staleToken) {
        Long m14537d;
        String str = (String) this._accessTokenStateFlow.getValue();
        if (str != null && !str.equals(staleToken) && C1724h.m5259c(anchor.getUserId(), str) && ((m14537d = k45.m14537d(str, this.primaryBearer)) != null || (m14537d = jz2.m14471d(str)) != null)) {
            if (!k45.m14535b(m14537d.longValue(), System.currentTimeMillis())) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public final Object m5462p1(PrimarySessionLedger.C1735a c1735a, nv0<? super Unit> nv0Var) {
        pk6 pk6Var;
        WorkOsPrimaryArm m16849a;
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj;
        boolean m5257a = C1724h.m5257a(c1735a.getUserId(), analyticsInteractor.distinctId(), new SessionCoordinator$onFlagsLoadedForPrimarySession$fresh$1(FeatureFlagsState.INSTANCE));
        if (m5257a && this.workOsPrimaryArm.m16851d() == null && (m16849a = this.workOsPrimaryArm.m16849a()) != null) {
            if (m16849a != WorkOsPrimaryArm.f12606i) {
                m16849a = null;
            }
            if (m16849a != null) {
                this.workOsPrimaryArm.m16850b(m16849a, false);
            }
        }
        if (!C1724h.m5269m(analyticsInteractor.workOsPrimaryVariantRaw(), m5257a)) {
            Job job = this.killSwitchWaiter;
            if (job != null) {
                job.mo15328e(null);
            }
            this.killSwitchWaiter = null;
            return Unit.f27308a;
        }
        xk6 m5506c1 = m5506c1();
        boolean m14858c = Intrinsics.m14858c((m5506c1 == null || (pk6Var = m5506c1.f42508g) == null) ? null : pk6Var.f34732i, c1735a.getUserId());
        Object obj2 = ((te1) this.dictationStateManager).get();
        obj2.getClass();
        DictationStateManager dictationStateManager = (DictationStateManager) obj2;
        if (m14858c || !dictationStateManager.isActive()) {
            Object m5475u0 = m5475u0(c1735a, nv0Var);
            return m5475u0 == CoroutineSingletons.f27361d ? m5475u0 : Unit.f27308a;
        }
        Job job2 = this.killSwitchWaiter;
        if (job2 != null && job2.isActive()) {
            return Unit.f27308a;
        }
        this.killSwitchWaiter = BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$onFlagsLoadedForPrimarySession$4(this, c1735a, dictationStateManager, null), 3);
        return Unit.f27308a;
    }

    /* renamed from: q1 */
    private final void m5465q1() {
        this.primaryRecordUnreadable = true;
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos primary record unreadable; keeping it for a retry", (Throwable) null, 4, (Object) null);
        if (this.restoreUnreadableBooked.compareAndSet(false, true)) {
            Object obj = ((te1) this.analyticsInteractor).get();
            obj.getClass();
            AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj, bw6.RESTORE_UNREADABLE, m5468r1(), null, null, null, null, 60, null);
        }
    }

    /* renamed from: r1 */
    private final String m5468r1() {
        String m16851d = this.workOsPrimaryArm.m16851d();
        return m16851d == null ? WorkOsPrimaryArm.f12606i.getVariant() : m16851d;
    }

    /* renamed from: s1 */
    private final boolean m5470s1(String ownerUserId) {
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj;
        return C1724h.m5269m(analyticsInteractor.workOsPrimaryVariantRaw(), C1724h.m5257a(ownerUserId, analyticsInteractor.distinctId(), new SessionCoordinator$primaryKillSwitchDueFor$1(FeatureFlagsState.INSTANCE)));
    }

    /* renamed from: t0 */
    private final String m5472t0() {
        String str = (String) this._accessTokenStateFlow.getValue();
        if (str == null) {
            return null;
        }
        RequestRefreshReason m5384N1 = m5384N1(str);
        if (m5384N1 == null) {
            return str;
        }
        return (String) BuildersKt.m15241e(EmptyCoroutineContext.f27357d, new SessionCoordinator$accessTokenForRequestBlocking$1(this, str, m5384N1, null));
    }

    /* renamed from: t1 */
    private final boolean m5473t1(String migratingUserId, InterfaceC1774d.a result) {
        if (Intrinsics.m14858c(m5502Y0(), migratingUserId)) {
            String str = (String) this._accessTokenStateFlow.getValue();
            return str != null && m5485x1(str, result.m5721d().m15745g());
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos account changed mid-migrate; discarding the minted session", (Throwable) null, 4, (Object) null);
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public final java.lang.Object m5475u0(com.wispr.auth.session.PrimarySessionLedger.C1735a r9, p000.nv0<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.auth.session.SessionCoordinator.m5475u0(com.wispr.auth.session.PrimarySessionLedger$a, nv0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u1 */
    public final Object m5476u1(String str, String str2, SessionEndReason sessionEndReason, nv0<? super Unit> nv0Var) {
        Object m5450k2;
        if (m5485x1(str, str2)) {
            Object m5450k22 = m5450k2(str, str2, sessionEndReason, nv0Var);
            return m5450k22 == CoroutineSingletons.f27361d ? m5450k22 : Unit.f27308a;
        }
        String str3 = (String) this._accessTokenStateFlow.getValue();
        return (str3 == null || (m5450k2 = m5450k2(str, str3, sessionEndReason, nv0Var)) != CoroutineSingletons.f27361d) ? Unit.f27308a : m5450k2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v0 */
    public static final C1746b m5478v0(String str, boolean z) {
        if (!z) {
            return new C1746b(bw6.KILLSWITCH_ACTED, str, null, null, 12, null);
        }
        return new C1746b(bw6.REVERTED, bw6.KILL_SWITCH, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5479v1(kw6 kw6Var, int i, nv0<? super Boolean> nv0Var) {
        SessionCoordinator$publishDormantPrimary$1 sessionCoordinator$publishDormantPrimary$1;
        Object obj;
        int i2;
        if (nv0Var instanceof SessionCoordinator$publishDormantPrimary$1) {
            sessionCoordinator$publishDormantPrimary$1 = (SessionCoordinator$publishDormantPrimary$1) nv0Var;
            int i3 = sessionCoordinator$publishDormantPrimary$1.f12276A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$publishDormantPrimary$1.f12276A = i3 - Integer.MIN_VALUE;
                obj = sessionCoordinator$publishDormantPrimary$1.f12280v;
                Object obj2 = CoroutineSingletons.f27361d;
                i2 = sessionCoordinator$publishDormantPrimary$1.f12276A;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (m5470s1(kw6Var.m15748j())) {
                        return Boolean.FALSE;
                    }
                    InterfaceC1747c m5484x0 = m5484x0(kw6Var, i);
                    InterfaceC1747c.d dVar = m5484x0 instanceof InterfaceC1747c.d ? (InterfaceC1747c.d) m5484x0 : null;
                    if (dVar == null) {
                        return Boolean.FALSE;
                    }
                    sessionCoordinator$publishDormantPrimary$1.f12277d = null;
                    sessionCoordinator$publishDormantPrimary$1.f12278e = null;
                    sessionCoordinator$publishDormantPrimary$1.f12279i = i;
                    sessionCoordinator$publishDormantPrimary$1.f12276A = 1;
                    obj = m5482w1(dVar, sessionCoordinator$publishDormantPrimary$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return Boolean.FALSE;
                }
                this._authStatusStateFlow.setValue(InterfaceC3808vu.a.f40693a);
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos primary session restored with Supabase dormant");
                return Boolean.TRUE;
            }
        }
        sessionCoordinator$publishDormantPrimary$1 = new SessionCoordinator$publishDormantPrimary$1(this, nv0Var);
        obj = sessionCoordinator$publishDormantPrimary$1.f12280v;
        Object obj22 = CoroutineSingletons.f27361d;
        i2 = sessionCoordinator$publishDormantPrimary$1.f12276A;
        if (i2 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5481w0(String str, String str2, String str3, String str4, dw6 dw6Var, UserMetadata userMetadata, Integer num, nv0<? super Boolean> nv0Var) {
        SessionCoordinator$adoptBrokeredWorkOsSession$1 sessionCoordinator$adoptBrokeredWorkOsSession$1;
        Object obj;
        int i;
        UserMetadata userMetadata2;
        dw6 dw6Var2;
        WorkOsPrimaryArm workOsPrimaryArm;
        String str5;
        String str6;
        int i2;
        long j;
        String str7;
        WorkOsPrimaryArm m9665d;
        WorkOsPrimaryArm workOsPrimaryArm2;
        long j2;
        String str8;
        int i3;
        PrimarySessionLedger.C1735a c1735a;
        dw6 dw6Var3;
        String str9;
        MutableStateFlow<UserMetadata> mutableStateFlow;
        WorkOsPrimaryArm workOsPrimaryArm3;
        UserMetadata userMetadata3;
        String str10;
        if (nv0Var instanceof SessionCoordinator$adoptBrokeredWorkOsSession$1) {
            sessionCoordinator$adoptBrokeredWorkOsSession$1 = (SessionCoordinator$adoptBrokeredWorkOsSession$1) nv0Var;
            int i4 = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = i4 - Integer.MIN_VALUE;
                obj = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12114R;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (dw6Var != null && (m9665d = dw6Var.m9665d()) != null) {
                        n53.m16848c(this.workOsPrimaryArm, m9665d, false, 2, null);
                    }
                    String m10305d = ew6.m10305d(dw6Var);
                    if (m10305d != null) {
                        m5492B0(m10305d, str4, dw6Var);
                        return Boolean.FALSE;
                    }
                    WorkOsPrimaryArm workOsPrimaryArm4 = WorkOsPrimaryArm.f12606i;
                    Long m14471d = jz2.m14471d(str);
                    if (m14471d == null) {
                        m5492B0("no_expiry", str4, dw6Var);
                        return Boolean.FALSE;
                    }
                    long longValue = m14471d.longValue();
                    kw6 kw6Var = new kw6(str, str3, longValue, str2);
                    int intValue = num != null ? num.intValue() : this.primaryLedger.m5343d();
                    WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d = str;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12118e = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i = str3;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v = str4;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w = dw6Var;
                    userMetadata2 = userMetadata;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A = userMetadata2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12107B = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L = workOsPrimaryArm4;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12109M = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P = longValue;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q = intValue;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = 1;
                    Object m5668x = workOsSessionDelegate.m5668x(kw6Var, sessionCoordinator$adoptBrokeredWorkOsSession$1);
                    if (m5668x != coroutineSingletons) {
                        dw6Var2 = dw6Var;
                        workOsPrimaryArm = workOsPrimaryArm4;
                        obj = m5668x;
                        str5 = str;
                        str6 = str4;
                        i2 = intValue;
                        j = longValue;
                        str7 = str3;
                    }
                    return coroutineSingletons;
                }
                if (i != 1) {
                    if (i == 2) {
                        dw6Var3 = (dw6) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w;
                        str9 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v;
                        AbstractC3244b.m14748b(obj);
                        m5492B0(bw6.ADOPT_FAILED_SUPERSEDED, str9, dw6Var3);
                        return Boolean.FALSE;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c1735a = (PrimarySessionLedger.C1735a) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N;
                        workOsPrimaryArm3 = (WorkOsPrimaryArm) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L;
                        userMetadata3 = (UserMetadata) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A;
                        String str11 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v;
                        str7 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i;
                        AbstractC3244b.m14748b(obj);
                        str10 = str11;
                        this._authStatusStateFlow.setValue(InterfaceC3808vu.a.f40693a);
                        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$adoptBrokeredWorkOsSession$4(this, null), 3);
                        if (userMetadata3 != null) {
                            m5438h1(str7);
                        } else {
                            m5439h2(str7, userMetadata3);
                        }
                        Object obj2 = ((te1) this.analyticsInteractor).get();
                        obj2.getClass();
                        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj2, bw6.ADOPTED, workOsPrimaryArm3.getVariant(), null, str10, null, null, 52, null);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos adopted backend-brokered " + str10 + " session");
                        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$adoptBrokeredWorkOsSession$5(this, c1735a, null), 3);
                        return Boolean.TRUE;
                    }
                    int i5 = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q;
                    j2 = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P;
                    PrimarySessionLedger.C1735a c1735a2 = (PrimarySessionLedger.C1735a) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N;
                    workOsPrimaryArm2 = (WorkOsPrimaryArm) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L;
                    userMetadata2 = (UserMetadata) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A;
                    str8 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v;
                    String str12 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i;
                    AbstractC3244b.m14748b(obj);
                    i3 = i5;
                    c1735a = c1735a2;
                    str7 = str12;
                    mutableStateFlow = this._userMetadataStateFlow;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12118e = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i = str7;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v = str8;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A = userMetadata2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12107B = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L = workOsPrimaryArm2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12109M = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N = c1735a;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12111O = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P = j2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q = i3;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = 4;
                    if (mutableStateFlow.emit(userMetadata2, sessionCoordinator$adoptBrokeredWorkOsSession$1) != coroutineSingletons) {
                        workOsPrimaryArm3 = workOsPrimaryArm2;
                        userMetadata3 = userMetadata2;
                        str10 = str8;
                        this._authStatusStateFlow.setValue(InterfaceC3808vu.a.f40693a);
                        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$adoptBrokeredWorkOsSession$4(this, null), 3);
                        if (userMetadata3 != null) {
                        }
                        Object obj22 = ((te1) this.analyticsInteractor).get();
                        obj22.getClass();
                        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj22, bw6.ADOPTED, workOsPrimaryArm3.getVariant(), null, str10, null, null, 52, null);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos adopted backend-brokered " + str10 + " session");
                        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$adoptBrokeredWorkOsSession$5(this, c1735a, null), 3);
                        return Boolean.TRUE;
                    }
                    return coroutineSingletons;
                }
                i2 = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q;
                j = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P;
                workOsPrimaryArm = (WorkOsPrimaryArm) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L;
                UserMetadata userMetadata4 = (UserMetadata) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A;
                dw6Var2 = (dw6) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w;
                str6 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v;
                str7 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i;
                str5 = (String) sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d;
                AbstractC3244b.m14748b(obj);
                userMetadata2 = userMetadata4;
                if (((Boolean) obj).booleanValue()) {
                    m5492B0("persist_failed", str6, dw6Var2);
                    return Boolean.FALSE;
                }
                PrimarySessionLedger.C1735a c1735a3 = new PrimarySessionLedger.C1735a(str7);
                PrimarySessionLedger.C1735a m5344e = this.primaryLedger.m5344e(c1735a3);
                if (this.primaryLedger.m5342c(i2)) {
                    this.primaryLedger.m5341b(c1735a3, m5344e);
                    this.workOsPrimaryArm.m16852e();
                    WorkOsSessionDelegate workOsSessionDelegate2 = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12118e = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v = str6;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w = dw6Var2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12107B = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12109M = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12111O = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P = j;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q = i2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = 2;
                    if (workOsSessionDelegate2.m5663l(sessionCoordinator$adoptBrokeredWorkOsSession$1) != coroutineSingletons) {
                        dw6Var3 = dw6Var2;
                        str9 = str6;
                        m5492B0(bw6.ADOPT_FAILED_SUPERSEDED, str9, dw6Var3);
                        return Boolean.FALSE;
                    }
                } else {
                    this.deviceRegistered = false;
                    this.supabaseSpanOpen = false;
                    m5352B1(str5);
                    MutableStateFlow<String> mutableStateFlow2 = this._accessTokenStateFlow;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12118e = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i = str7;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v = str6;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A = userMetadata2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12107B = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L = workOsPrimaryArm;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12109M = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N = c1735a3;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12111O = null;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P = j;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q = i2;
                    sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = 3;
                    if (mutableStateFlow2.emit(str5, sessionCoordinator$adoptBrokeredWorkOsSession$1) != coroutineSingletons) {
                        workOsPrimaryArm2 = workOsPrimaryArm;
                        j2 = j;
                        str8 = str6;
                        i3 = i2;
                        c1735a = c1735a3;
                        mutableStateFlow = this._userMetadataStateFlow;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12117d = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12118e = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12119i = str7;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12120v = str8;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12121w = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12106A = userMetadata2;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12107B = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12108L = workOsPrimaryArm2;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12109M = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12110N = c1735a;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12111O = null;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12112P = j2;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12113Q = i3;
                        sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T = 4;
                        if (mutableStateFlow.emit(userMetadata2, sessionCoordinator$adoptBrokeredWorkOsSession$1) != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
        }
        sessionCoordinator$adoptBrokeredWorkOsSession$1 = new SessionCoordinator$adoptBrokeredWorkOsSession$1(this, nv0Var);
        obj = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12114R;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$adoptBrokeredWorkOsSession$1.f12116T;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00cf, code lost:
    
        if (r10.emit(r2, r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        if (r5.emit(r10, r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: w1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5482w1(InterfaceC1747c.d dVar, nv0<? super Boolean> nv0Var) {
        SessionCoordinator$publishPrimaryBearer$1 sessionCoordinator$publishPrimaryBearer$1;
        int i;
        InterfaceC1747c.d dVar2;
        String str;
        UserMetadata userMetadata;
        jv5 jv5Var;
        if (nv0Var instanceof SessionCoordinator$publishPrimaryBearer$1) {
            sessionCoordinator$publishPrimaryBearer$1 = (SessionCoordinator$publishPrimaryBearer$1) nv0Var;
            int i2 = sessionCoordinator$publishPrimaryBearer$1.f12282A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$publishPrimaryBearer$1.f12282A = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$publishPrimaryBearer$1.f12286v;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$publishPrimaryBearer$1.f12282A;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    String m5539f = dVar.m5539f();
                    if (m5539f != null) {
                        WorkOsSessionDelegate workOsSessionDelegate = (WorkOsSessionDelegate) ((te1) this.workOsSessionDelegate).get();
                        sessionCoordinator$publishPrimaryBearer$1.f12283d = dVar;
                        sessionCoordinator$publishPrimaryBearer$1.f12284e = m5539f;
                        sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                        sessionCoordinator$publishPrimaryBearer$1.f12282A = 1;
                        Object m5655L = workOsSessionDelegate.m5655L(m5539f, sessionCoordinator$publishPrimaryBearer$1);
                        if (m5655L != coroutineSingletons) {
                            dVar2 = dVar;
                            str = m5539f;
                            obj = m5655L;
                        }
                        return coroutineSingletons;
                    }
                    dVar2 = dVar;
                    str = m5539f;
                    userMetadata = null;
                    if (str == null && !Intrinsics.m14858c(m5425d1(), str)) {
                        return Boolean.FALSE;
                    }
                    if (userMetadata != null) {
                        MutableStateFlow<UserMetadata> mutableStateFlow = this._userMetadataStateFlow;
                        sessionCoordinator$publishPrimaryBearer$1.f12283d = dVar2;
                        sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
                        sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                        sessionCoordinator$publishPrimaryBearer$1.f12282A = 2;
                    }
                    m5355C1(dVar2.m5538e());
                    MutableStateFlow<String> mutableStateFlow2 = this._accessTokenStateFlow;
                    String m5538e = dVar2.m5538e();
                    sessionCoordinator$publishPrimaryBearer$1.f12283d = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
                    sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12282A = 3;
                } else if (i == 1) {
                    str = (String) sessionCoordinator$publishPrimaryBearer$1.f12284e;
                    dVar2 = (InterfaceC1747c.d) sessionCoordinator$publishPrimaryBearer$1.f12283d;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = (String) sessionCoordinator$publishPrimaryBearer$1.f12284e;
                        AbstractC3244b.m14748b(obj);
                        if (str != null) {
                            m5438h1(str);
                        }
                        return Boolean.TRUE;
                    }
                    str = (String) sessionCoordinator$publishPrimaryBearer$1.f12284e;
                    dVar2 = (InterfaceC1747c.d) sessionCoordinator$publishPrimaryBearer$1.f12283d;
                    AbstractC3244b.m14748b(obj);
                    m5355C1(dVar2.m5538e());
                    MutableStateFlow<String> mutableStateFlow22 = this._accessTokenStateFlow;
                    String m5538e2 = dVar2.m5538e();
                    sessionCoordinator$publishPrimaryBearer$1.f12283d = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
                    sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12282A = 3;
                }
                jv5Var = (jv5) obj;
                if (jv5Var != null) {
                    userMetadata = fw6.m11446b(jv5Var);
                    if (str == null) {
                    }
                    if (userMetadata != null) {
                    }
                    m5355C1(dVar2.m5538e());
                    MutableStateFlow<String> mutableStateFlow222 = this._accessTokenStateFlow;
                    String m5538e22 = dVar2.m5538e();
                    sessionCoordinator$publishPrimaryBearer$1.f12283d = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
                    sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                    sessionCoordinator$publishPrimaryBearer$1.f12282A = 3;
                }
                userMetadata = null;
                if (str == null) {
                }
                if (userMetadata != null) {
                }
                m5355C1(dVar2.m5538e());
                MutableStateFlow<String> mutableStateFlow2222 = this._accessTokenStateFlow;
                String m5538e222 = dVar2.m5538e();
                sessionCoordinator$publishPrimaryBearer$1.f12283d = null;
                sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
                sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
                sessionCoordinator$publishPrimaryBearer$1.f12282A = 3;
            }
        }
        sessionCoordinator$publishPrimaryBearer$1 = new SessionCoordinator$publishPrimaryBearer$1(this, nv0Var);
        Object obj2 = sessionCoordinator$publishPrimaryBearer$1.f12286v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$publishPrimaryBearer$1.f12282A;
        if (i != 0) {
        }
        jv5Var = (jv5) obj2;
        if (jv5Var != null) {
        }
        userMetadata = null;
        if (str == null) {
        }
        if (userMetadata != null) {
        }
        m5355C1(dVar2.m5538e());
        MutableStateFlow<String> mutableStateFlow22222 = this._accessTokenStateFlow;
        String m5538e2222 = dVar2.m5538e();
        sessionCoordinator$publishPrimaryBearer$1.f12283d = null;
        sessionCoordinator$publishPrimaryBearer$1.f12284e = str;
        sessionCoordinator$publishPrimaryBearer$1.f12285i = null;
        sessionCoordinator$publishPrimaryBearer$1.f12282A = 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x0 */
    private final InterfaceC1747c m5484x0(kw6 session, int exitGeneration) {
        if (this.primaryLedger.m5342c(exitGeneration)) {
            return InterfaceC1747c.e.f12165a;
        }
        String str = null;
        Object[] objArr = 0;
        if (!this.primaryLedger.m5341b(null, new PrimarySessionLedger.C1735a(session.m15748j()))) {
            String str2 = (String) this._accessTokenStateFlow.getValue();
            if (str2 == null) {
                str2 = session.m15745g();
            }
            return new InterfaceC1747c.d(str2, str, 2, objArr == true ? 1 : 0);
        }
        WorkOsPrimaryArm m16849a = this.workOsPrimaryArm.m16849a();
        if (m16849a != null) {
            if (m16849a != WorkOsPrimaryArm.f12606i) {
                m16849a = null;
            }
            if (m16849a != null) {
                this.workOsPrimaryArm.m16850b(m16849a, false);
            }
        }
        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$anchorRestoredPrimary$3(this, null), 3);
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj, "restored", m5468r1(), null, null, null, null, 60, null);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos restored backend-brokered OTP session");
        return new InterfaceC1747c.d(session.m15745g(), session.m15748j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x1 */
    public final boolean m5485x1(String expected, String token) {
        return this._accessTokenStateFlow.mo15491d(expected, token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y0 */
    public static final String m5487y0(SessionCoordinator sessionCoordinator) {
        if (sessionCoordinator._accessTokenStateFlow.getValue() == null) {
            return null;
        }
        return sessionCoordinator.m5502Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y1 */
    public final Object m5488y1(String str, String str2, String str3, String str4, dw6 dw6Var, UserMetadata userMetadata, boolean z, Integer num, nv0<? super Boolean> nv0Var) {
        if (str == null || str2 == null || str3 == null || StringsKt.m15169N(str3)) {
            m5492B0("incomplete_response", str4, dw6Var);
            return Boolean.FALSE;
        }
        if (jz2.m14480m(jz2.m14476i(str), null, 2, null) != TokenProvider.f12565v) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#workos ", str4, " token issuer is not an allowlisted WorkOS issuer; refusing to adopt"), (Throwable) null, 4, (Object) null);
            m5492B0(bw6.ADOPT_REFUSED_ISSUER, str4, dw6Var);
            return Boolean.FALSE;
        }
        if (jz2.m14473f(str, str3)) {
            if (z) {
                m5442i1();
            }
            return m5481w0(str, str2, str3, str4, dw6Var, userMetadata, num, nv0Var);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#workos ", str4, " external_id did not reconcile; refusing to adopt"), (Throwable) null, 4, (Object) null);
        m5492B0("external_id_mismatch", str4, dw6Var);
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z0 */
    public static final o55 m5490z0(SessionCoordinator sessionCoordinator, mq2 mq2Var) {
        mq2Var.getClass();
        String m5472t0 = sessionCoordinator.m5472t0();
        a05 a05Var = (a05) mq2Var;
        i45 i45Var = a05Var.f18e;
        h45 m12546b = i45Var.m12546b();
        m12546b.m12011c(bv6.NAME, bv6.f8203a.m2742d());
        if (m5472t0 != null) {
            m12546b.m12011c("Authorization", m5472t0);
        }
        o55 m17b = a05Var.m17b(new i45(m12546b));
        if (m17b.f33015v == 401 && m5472t0 != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator), "Received 401 Unauthorized. Attempting token refresh and retry.", (Throwable) null, 4, (Object) null);
            String m5369H1 = m5369H1(sessionCoordinator, m5472t0, null, 2, null);
            if (m5369H1 != null && !m5369H1.equals(m5472t0)) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(sessionCoordinator), "Token refreshed successfully. Retrying request.");
                m17b.close();
                h45 m12546b2 = i45Var.m12546b();
                m12546b2.m12011c("Authorization", m5369H1);
                return a05Var.m17b(new i45(m12546b2));
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(sessionCoordinator), "Token refresh failed or token unchanged. Returning 401.", (Throwable) null, 4, (Object) null);
        }
        return m17b;
    }

    /* renamed from: A0 */
    public final Object m5491A0(nv0<? super Unit> nv0Var) {
        Object mo15278q0 = this.authReady.mo15278q0(nv0Var);
        return mo15278q0 == CoroutineSingletons.f27361d ? mo15278q0 : Unit.f27308a;
    }

    /* renamed from: B0 */
    public final void m5492B0(String reason, String surface, dw6 attempt) {
        WorkOsPrimaryArm m9665d;
        reason.getClass();
        surface.getClass();
        Object obj = ((te1) this.analyticsInteractor).get();
        obj.getClass();
        AnalyticsInteractor.captureWorkOsPrimaryResult$default((AnalyticsInteractor) obj, bw6.ADOPT_FAILED, (attempt == null || (m9665d = attempt.m9665d()) == null) ? null : m9665d.getVariant(), reason, surface, null, null, 48, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r2 == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.wispr.auth.session.SessionCoordinator] */
    /* renamed from: D1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5493D1(String str, SessionEndReason sessionEndReason, nv0<? super InterfaceC1730n> nv0Var) {
        SessionCoordinator$refreshAccessToken$1 sessionCoordinator$refreshAccessToken$1;
        int i;
        Object m5413Z1;
        ?? r10;
        InterfaceC1730n interfaceC1730n;
        if (nv0Var instanceof SessionCoordinator$refreshAccessToken$1) {
            sessionCoordinator$refreshAccessToken$1 = (SessionCoordinator$refreshAccessToken$1) nv0Var;
            int i2 = sessionCoordinator$refreshAccessToken$1.f12298A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$refreshAccessToken$1.f12298A = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$refreshAccessToken$1.f12302v;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$refreshAccessToken$1.f12298A;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    boolean z = sessionEndReason == SessionEndReason.f12538v;
                    sessionCoordinator$refreshAccessToken$1.f12299d = str;
                    sessionCoordinator$refreshAccessToken$1.f12300e = sessionEndReason;
                    sessionCoordinator$refreshAccessToken$1.f12301i = z ? 1 : 0;
                    sessionCoordinator$refreshAccessToken$1.f12298A = 1;
                    m5413Z1 = m5413Z1(str, z, sessionCoordinator$refreshAccessToken$1);
                    r10 = z;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return obj;
                    }
                    int i3 = sessionCoordinator$refreshAccessToken$1.f12301i;
                    sessionEndReason = (SessionEndReason) sessionCoordinator$refreshAccessToken$1.f12300e;
                    String str2 = (String) sessionCoordinator$refreshAccessToken$1.f12299d;
                    AbstractC3244b.m14748b(obj);
                    r10 = i3;
                    str = str2;
                    m5413Z1 = obj;
                }
                interfaceC1730n = (InterfaceC1730n) m5413Z1;
                if (interfaceC1730n == null) {
                    return interfaceC1730n;
                }
                sessionCoordinator$refreshAccessToken$1.f12299d = null;
                sessionCoordinator$refreshAccessToken$1.f12300e = null;
                sessionCoordinator$refreshAccessToken$1.f12301i = r10;
                sessionCoordinator$refreshAccessToken$1.f12298A = 2;
                Object m5363F1 = m5363F1(str, sessionEndReason, sessionCoordinator$refreshAccessToken$1);
                return m5363F1 == coroutineSingletons ? coroutineSingletons : m5363F1;
            }
        }
        sessionCoordinator$refreshAccessToken$1 = new SessionCoordinator$refreshAccessToken$1(this, nv0Var);
        Object obj2 = sessionCoordinator$refreshAccessToken$1.f12302v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$refreshAccessToken$1.f12298A;
        if (i != 0) {
        }
        interfaceC1730n = (InterfaceC1730n) m5413Z1;
        if (interfaceC1730n == null) {
        }
    }

    /* renamed from: I0 */
    public final boolean m5494I0() {
        return this.pendingFreshSignIn.getAndSet(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:18|19))(3:20|21|(1:23))|11|(1:13)|14|15))|28|6|7|(0)(0)|11|(0)|14|15|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0029, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r6), p000.db0.m9159i("#workos unreadable-record discard failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r7.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5495L0(nv0<? super Unit> nv0Var) {
        SessionCoordinator$discardUnreadablePrimaryRecord$1 sessionCoordinator$discardUnreadablePrimaryRecord$1;
        int i;
        boolean z;
        if (nv0Var instanceof SessionCoordinator$discardUnreadablePrimaryRecord$1) {
            sessionCoordinator$discardUnreadablePrimaryRecord$1 = (SessionCoordinator$discardUnreadablePrimaryRecord$1) nv0Var;
            int i2 = sessionCoordinator$discardUnreadablePrimaryRecord$1.f12195i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$discardUnreadablePrimaryRecord$1.f12195i = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$discardUnreadablePrimaryRecord$1.f12193d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$discardUnreadablePrimaryRecord$1.f12195i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    CoroutineDispatcher coroutineDispatcher = this.io;
                    SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1 sessionCoordinator$discardUnreadablePrimaryRecord$discarded$1 = new SessionCoordinator$discardUnreadablePrimaryRecord$discarded$1(this, null);
                    sessionCoordinator$discardUnreadablePrimaryRecord$1.f12195i = 1;
                    obj = BuildersKt.m15243g(coroutineDispatcher, sessionCoordinator$discardUnreadablePrimaryRecord$discarded$1, sessionCoordinator$discardUnreadablePrimaryRecord$1);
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
                z = ((Boolean) obj).booleanValue();
                if (z) {
                    this.primaryRecordUnreadable = false;
                }
                return Unit.f27308a;
            }
        }
        sessionCoordinator$discardUnreadablePrimaryRecord$1 = new SessionCoordinator$discardUnreadablePrimaryRecord$1(this, nv0Var);
        Object obj2 = sessionCoordinator$discardUnreadablePrimaryRecord$1.f12193d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$discardUnreadablePrimaryRecord$1.f12195i;
        if (i != 0) {
        }
        z = ((Boolean) obj2).booleanValue();
        if (z) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: L1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5496L1(long j, nv0<? super Unit> nv0Var) {
        SessionCoordinator$renewWorkOsPrimaryIfNeeded$1 sessionCoordinator$renewWorkOsPrimaryIfNeeded$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$renewWorkOsPrimaryIfNeeded$1) {
            sessionCoordinator$renewWorkOsPrimaryIfNeeded$1 = (SessionCoordinator$renewWorkOsPrimaryIfNeeded$1) nv0Var;
            int i2 = sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12337A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12337A = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12341v;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12337A;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    String str = (String) this._accessTokenStateFlow.getValue();
                    if (str == null) {
                        return Unit.f27308a;
                    }
                    String m5425d1 = m5425d1();
                    Long m14537d = k45.m14537d(str, this.primaryBearer);
                    if (m14537d == null) {
                        m14537d = jz2.m14471d(str);
                    }
                    boolean m5270n = C1724h.m5270n(m5425d1, str, j, 3600000L, m14537d);
                    if (!m5270n) {
                        return Unit.f27308a;
                    }
                    SessionEndReason sessionEndReason = SessionEndReason.f12539w;
                    sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12339e = null;
                    sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12338d = j;
                    sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12340i = m5270n;
                    sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12337A = 1;
                    if (m5493D1(str, sessionEndReason, sessionCoordinator$renewWorkOsPrimaryIfNeeded$1) == obj2) {
                        return obj2;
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
        sessionCoordinator$renewWorkOsPrimaryIfNeeded$1 = new SessionCoordinator$renewWorkOsPrimaryIfNeeded$1(this, nv0Var);
        Object obj3 = sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12341v;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$renewWorkOsPrimaryIfNeeded$1.f12337A;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* renamed from: U0 */
    public final StateFlow<String> m5497U0() {
        return this.accessTokenStateFlow;
    }

    /* renamed from: V0, reason: from getter */
    public final oq2 getAuthInterceptor() {
        return this.authInterceptor;
    }

    /* renamed from: W0 */
    public final StateFlow<InterfaceC3808vu> m5499W0() {
        return this.authStatusStateFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: W1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5500W1(SessionEndReason sessionEndReason, SessionEndReason sessionEndReason2, nv0<? super Unit> nv0Var) {
        SessionCoordinator$rollbackWorkOsSession$1 sessionCoordinator$rollbackWorkOsSession$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$rollbackWorkOsSession$1) {
            sessionCoordinator$rollbackWorkOsSession$1 = (SessionCoordinator$rollbackWorkOsSession$1) nv0Var;
            int i2 = sessionCoordinator$rollbackWorkOsSession$1.f12384w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$rollbackWorkOsSession$1.f12384w = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$rollbackWorkOsSession$1.f12382i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$rollbackWorkOsSession$1.f12384w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    PrimarySessionLedger primarySessionLedger = this.primaryLedger;
                    pi5 pi5Var = new pi5(3);
                    pi5Var.f34681e = this;
                    VarHandle.storeStoreFence();
                    SessionCoordinator$rollbackWorkOsSession$3 sessionCoordinator$rollbackWorkOsSession$3 = new SessionCoordinator$rollbackWorkOsSession$3(this, sessionEndReason, sessionEndReason2, null);
                    sessionCoordinator$rollbackWorkOsSession$1.f12380d = null;
                    sessionCoordinator$rollbackWorkOsSession$1.f12381e = null;
                    sessionCoordinator$rollbackWorkOsSession$1.f12384w = 1;
                    if (primarySessionLedger.m5347h(pi5Var, sessionCoordinator$rollbackWorkOsSession$3, sessionCoordinator$rollbackWorkOsSession$1) == coroutineSingletons) {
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
        sessionCoordinator$rollbackWorkOsSession$1 = new SessionCoordinator$rollbackWorkOsSession$1(this, nv0Var);
        Object obj2 = sessionCoordinator$rollbackWorkOsSession$1.f12382i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$rollbackWorkOsSession$1.f12384w;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* renamed from: X0 */
    public final SharedFlow<Unit> m5501X0() {
        return this.sessionExpiredEvent;
    }

    /* renamed from: Y0 */
    public final String m5502Y0() {
        pk6 pk6Var;
        String m5425d1 = m5425d1();
        if (m5425d1 != null) {
            return m5425d1;
        }
        xk6 m5506c1 = m5506c1();
        if (m5506c1 == null || (pk6Var = m5506c1.f42508g) == null) {
            return null;
        }
        return pk6Var.f34732i;
    }

    /* renamed from: Z0 */
    public final Object m5503Z0(nv0<? super String> nv0Var) {
        return SuspendedSessionUserIdKt.m5573a(new SessionCoordinator$getUserIdIncludingSuspended$2(this), new SessionCoordinator$getUserIdIncludingSuspended$3(this), new SessionCoordinator$getUserIdIncludingSuspended$4(this.supabaseProvider), nv0Var);
    }

    /* renamed from: a1 */
    public final UserMetadata m5504a1() {
        pk6 pk6Var;
        C3363c c3363c;
        UserMetadata userMetadata;
        String m5425d1 = m5425d1();
        if (m5425d1 != null && (userMetadata = (UserMetadata) this._userMetadataStateFlow.getValue()) != null) {
            return userMetadata;
        }
        xk6 m5506c1 = m5506c1();
        if (m5506c1 == null || (pk6Var = m5506c1.f42508g) == null || (!(m5425d1 == null || Intrinsics.m14858c(pk6Var.f34732i, m5425d1)) || (c3363c = pk6Var.f34738o) == null)) {
            return null;
        }
        return C1724h.m5264h(c3363c);
    }

    /* renamed from: b1 */
    public final StateFlow<UserMetadata> m5505b1() {
        return this.userMetadataStateFlow;
    }

    /* renamed from: c1 */
    public final xk6 m5506c1() {
        return this.supabaseProvider.m5557g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r8, r9, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r10.m5564o(r8, r9, r0) != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (m5495L0(r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: f1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5507f1(String str, String str2, nv0<? super Unit> nv0Var) {
        SessionCoordinator$importSupabaseSignIn$1 sessionCoordinator$importSupabaseSignIn$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$importSupabaseSignIn$1) {
            sessionCoordinator$importSupabaseSignIn$1 = (SessionCoordinator$importSupabaseSignIn$1) nv0Var;
            int i2 = sessionCoordinator$importSupabaseSignIn$1.f12249w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$importSupabaseSignIn$1.f12249w = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$importSupabaseSignIn$1.f12247i;
                Object obj2 = CoroutineSingletons.f27361d;
                i = sessionCoordinator$importSupabaseSignIn$1.f12249w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    m5442i1();
                    sessionCoordinator$importSupabaseSignIn$1.f12245d = str;
                    sessionCoordinator$importSupabaseSignIn$1.f12246e = str2;
                    sessionCoordinator$importSupabaseSignIn$1.f12249w = 1;
                } else if (i == 1) {
                    str2 = (String) sessionCoordinator$importSupabaseSignIn$1.f12246e;
                    str = (String) sessionCoordinator$importSupabaseSignIn$1.f12245d;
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
                    AbstractC3244b.m14748b(obj);
                    CoroutineDispatcher coroutineDispatcher = this.io;
                    SessionCoordinator$importSupabaseSignIn$2 sessionCoordinator$importSupabaseSignIn$2 = new SessionCoordinator$importSupabaseSignIn$2(this, null);
                    sessionCoordinator$importSupabaseSignIn$1.f12245d = null;
                    sessionCoordinator$importSupabaseSignIn$1.f12246e = null;
                    sessionCoordinator$importSupabaseSignIn$1.f12249w = 3;
                }
                SupabaseProvider supabaseProvider = this.supabaseProvider;
                sessionCoordinator$importSupabaseSignIn$1.f12245d = null;
                sessionCoordinator$importSupabaseSignIn$1.f12246e = null;
                sessionCoordinator$importSupabaseSignIn$1.f12249w = 2;
            }
        }
        sessionCoordinator$importSupabaseSignIn$1 = new SessionCoordinator$importSupabaseSignIn$1(this, nv0Var);
        Object obj3 = sessionCoordinator$importSupabaseSignIn$1.f12247i;
        Object obj22 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$importSupabaseSignIn$1.f12249w;
        if (i != 0) {
        }
        SupabaseProvider supabaseProvider2 = this.supabaseProvider;
        sessionCoordinator$importSupabaseSignIn$1.f12245d = null;
        sessionCoordinator$importSupabaseSignIn$1.f12246e = null;
        sessionCoordinator$importSupabaseSignIn$1.f12249w = 2;
    }

    /* renamed from: f2 */
    public final Object m5508f2(boolean z, Function0<Unit> function0, nv0<? super Unit> nv0Var) {
        Object m15243g = BuildersKt.m15243g(NonCancellable.f28653d, new SessionCoordinator$signOut$2(this, z, function0, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: g1 */
    public final boolean m5509g1() {
        return !Intrinsics.m14858c(this._authStatusStateFlow.getValue(), InterfaceC3808vu.b.f40694a) && this.supabaseProvider.m5565p();
    }

    /* renamed from: j2 */
    public final String m5510j2() {
        xk6 m5557g = this.supabaseProvider.m5557g();
        if (m5557g == null) {
            return null;
        }
        String str = m5557g.f42502a;
        long m14534a = k45.m14534a(m5557g);
        if (k45.m14535b(m14534a, System.currentTimeMillis()) && m5425d1() == null && m5430e2()) {
            String token = ((InterfaceC1730n) BuildersKt.m15241e(EmptyCoroutineContext.f27357d, new C1754xe81b8e4c(this, m5557g, null))).getToken();
            if (token != null) {
                return token;
            }
            if (m14534a <= System.currentTimeMillis()) {
                throw new SpentBearerException();
            }
        }
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|27|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002c, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos migrate entry failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5511l1(String str, nv0<? super Unit> nv0Var) {
        SessionCoordinator$migrateWorkOsSessionIfNeeded$1 sessionCoordinator$migrateWorkOsSessionIfNeeded$1;
        int i;
        if (nv0Var instanceof SessionCoordinator$migrateWorkOsSessionIfNeeded$1) {
            sessionCoordinator$migrateWorkOsSessionIfNeeded$1 = (SessionCoordinator$migrateWorkOsSessionIfNeeded$1) nv0Var;
            int i2 = sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12261v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12261v = i2 - Integer.MIN_VALUE;
                Object obj = sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12259e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12261v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12258d = null;
                    sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12261v = 1;
                    Object m5426d2 = m5426d2(str, sessionCoordinator$migrateWorkOsSessionIfNeeded$1);
                    this = m5426d2;
                    if (m5426d2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    this = this;
                }
                return Unit.f27308a;
            }
        }
        sessionCoordinator$migrateWorkOsSessionIfNeeded$1 = new SessionCoordinator$migrateWorkOsSessionIfNeeded$1(this, nv0Var);
        Object obj2 = sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12259e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$migrateWorkOsSessionIfNeeded$1.f12261v;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(1:(1:(8:12|13|14|(1:17)|18|19|20|21)(2:23|24))(12:25|26|27|29|30|31|(4:34|(3:36|37|38)(1:40)|39|32)|41|42|(5:44|(1:46)(1:56)|47|(1:49)(1:55)|50)|57|52))(3:61|62|63))(3:82|83|(2:85|54)(1:86))|64|(10:66|(1:81)(1:70)|(4:74|75|(3:77|29|30)|54)|31|(1:32)|41|42|(0)|57|52)|20|21))|92|6|7|(0)(0)|64|(0)|20|21|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x016b, code lost:
    
        if (r0 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0185, code lost:
    
        if (r2.emit(r0, r5) == r6) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011d A[Catch: Exception -> 0x019d, CancellationException -> 0x01a2, TryCatch #5 {CancellationException -> 0x01a2, Exception -> 0x019d, blocks: (B:13:0x004d, B:14:0x0188, B:17:0x0190, B:18:0x0193, B:31:0x0106, B:32:0x0117, B:34:0x011d, B:37:0x012a, B:42:0x012e, B:44:0x0147, B:47:0x0152, B:50:0x015d, B:52:0x0171, B:57:0x016d, B:60:0x00e2, B:88:0x0105, B:62:0x007d, B:64:0x00a4, B:66:0x00ac, B:68:0x00b2, B:70:0x00b6, B:72:0x00bc, B:83:0x0089), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0147 A[Catch: Exception -> 0x019d, CancellationException -> 0x01a2, TryCatch #5 {CancellationException -> 0x01a2, Exception -> 0x019d, blocks: (B:13:0x004d, B:14:0x0188, B:17:0x0190, B:18:0x0193, B:31:0x0106, B:32:0x0117, B:34:0x011d, B:37:0x012a, B:42:0x012e, B:44:0x0147, B:47:0x0152, B:50:0x015d, B:52:0x0171, B:57:0x016d, B:60:0x00e2, B:88:0x0105, B:62:0x007d, B:64:0x00a4, B:66:0x00ac, B:68:0x00b2, B:70:0x00b6, B:72:0x00bc, B:83:0x0089), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac A[Catch: Exception -> 0x019d, CancellationException -> 0x01a2, TryCatch #5 {CancellationException -> 0x01a2, Exception -> 0x019d, blocks: (B:13:0x004d, B:14:0x0188, B:17:0x0190, B:18:0x0193, B:31:0x0106, B:32:0x0117, B:34:0x011d, B:37:0x012a, B:42:0x012e, B:44:0x0147, B:47:0x0152, B:50:0x015d, B:52:0x0171, B:57:0x016d, B:60:0x00e2, B:88:0x0105, B:62:0x007d, B:64:0x00a4, B:66:0x00ac, B:68:0x00b2, B:70:0x00b6, B:72:0x00bc, B:83:0x0089), top: B:7:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* renamed from: l2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5512l2(String str, String str2, nv0<? super Boolean> nv0Var) {
        SessionCoordinator$updateUserProfile$1 sessionCoordinator$updateUserProfile$1;
        int i;
        String str3;
        Object obj;
        String str4;
        String str5;
        String str6;
        SupabaseProvider supabaseProvider;
        pk6 pk6Var;
        UserMetadata userMetadata;
        UserMetadata m5504a1;
        try {
            if (nv0Var instanceof SessionCoordinator$updateUserProfile$1) {
                sessionCoordinator$updateUserProfile$1 = (SessionCoordinator$updateUserProfile$1) nv0Var;
                int i2 = sessionCoordinator$updateUserProfile$1.f12440M;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sessionCoordinator$updateUserProfile$1.f12440M = i2 - Integer.MIN_VALUE;
                    Object obj2 = sessionCoordinator$updateUserProfile$1.f12438B;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sessionCoordinator$updateUserProfile$1.f12440M;
                    boolean z = false;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        UserManagementApi userManagementApi = this.userManagementService;
                        UserProfile userProfile = new UserProfile(str, str2);
                        sessionCoordinator$updateUserProfile$1.f12441d = str;
                        sessionCoordinator$updateUserProfile$1.f12442e = str2;
                        sessionCoordinator$updateUserProfile$1.f12440M = 1;
                        Object updateUserProfile = userManagementApi.updateUserProfile(userProfile, sessionCoordinator$updateUserProfile$1);
                        if (updateUserProfile == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str3 = str;
                        obj = updateUserProfile;
                        str4 = str2;
                    } else if (i == 1) {
                        String str7 = (String) sessionCoordinator$updateUserProfile$1.f12442e;
                        str3 = (String) sessionCoordinator$updateUserProfile$1.f12441d;
                        AbstractC3244b.m14748b(obj2);
                        str4 = str7;
                        obj = obj2;
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            m5504a1 = (UserMetadata) sessionCoordinator$updateUserProfile$1.f12437A;
                            AbstractC3244b.m14748b(obj2);
                            String m5425d1 = m5425d1();
                            if (m5425d1 != null && m5504a1 != null) {
                                m5439h2(m5425d1, m5504a1);
                            }
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "User profile updated successfully");
                            z = true;
                            return Boolean.valueOf(z);
                        }
                        str6 = (String) sessionCoordinator$updateUserProfile$1.f12442e;
                        str5 = (String) sessionCoordinator$updateUserProfile$1.f12441d;
                        try {
                            AbstractC3244b.m14748b(obj2);
                        } catch (Exception e) {
                            e = e;
                            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Profile saved, but the Supabase session sync failed type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) null, 4, (Object) null);
                            str4 = str6;
                            str3 = str5;
                            List m14801j = C3246b.m14801j(str3, str4);
                            ArrayList arrayList = new ArrayList();
                            while (r0.hasNext()) {
                            }
                            String m14762S = CollectionsKt.m14762S(arrayList, " ", null, null, null, 62);
                            userMetadata = (UserMetadata) this._userMetadataStateFlow.getValue();
                            if (userMetadata != null) {
                            }
                            m5504a1 = m5504a1();
                            MutableStateFlow<UserMetadata> mutableStateFlow = this._userMetadataStateFlow;
                            sessionCoordinator$updateUserProfile$1.f12441d = null;
                            sessionCoordinator$updateUserProfile$1.f12442e = null;
                            sessionCoordinator$updateUserProfile$1.f12443i = null;
                            sessionCoordinator$updateUserProfile$1.f12444v = null;
                            sessionCoordinator$updateUserProfile$1.f12445w = null;
                            sessionCoordinator$updateUserProfile$1.f12437A = m5504a1;
                            sessionCoordinator$updateUserProfile$1.f12440M = 3;
                        }
                        str4 = str6;
                        str3 = str5;
                        List m14801j2 = C3246b.m14801j(str3, str4);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : m14801j2) {
                            if (!StringsKt.m15169N((String) obj3)) {
                                arrayList2.add(obj3);
                            }
                        }
                        String m14762S2 = CollectionsKt.m14762S(arrayList2, " ", null, null, null, 62);
                        userMetadata = (UserMetadata) this._userMetadataStateFlow.getValue();
                        if (userMetadata != null) {
                            m5504a1 = UserMetadata.copy$default(userMetadata, null, m14762S2, m14762S2, null, !StringsKt.m15169N(str3) ? str3 : null, !StringsKt.m15169N(str4) ? str4 : null, 9, null);
                        }
                        m5504a1 = m5504a1();
                        MutableStateFlow<UserMetadata> mutableStateFlow2 = this._userMetadataStateFlow;
                        sessionCoordinator$updateUserProfile$1.f12441d = null;
                        sessionCoordinator$updateUserProfile$1.f12442e = null;
                        sessionCoordinator$updateUserProfile$1.f12443i = null;
                        sessionCoordinator$updateUserProfile$1.f12444v = null;
                        sessionCoordinator$updateUserProfile$1.f12445w = null;
                        sessionCoordinator$updateUserProfile$1.f12437A = m5504a1;
                        sessionCoordinator$updateUserProfile$1.f12440M = 3;
                    }
                    if (((n55) obj).f31929a.f33011U) {
                        xk6 m5506c1 = m5506c1();
                        String str8 = (m5506c1 == null || (pk6Var = m5506c1.f42508g) == null) ? null : pk6Var.f34732i;
                        if (str8 != null && str8.equals(m5502Y0())) {
                            try {
                                supabaseProvider = this.supabaseProvider;
                                sessionCoordinator$updateUserProfile$1.f12441d = str3;
                                sessionCoordinator$updateUserProfile$1.f12442e = str4;
                                sessionCoordinator$updateUserProfile$1.f12443i = null;
                                sessionCoordinator$updateUserProfile$1.f12444v = null;
                                sessionCoordinator$updateUserProfile$1.f12440M = 2;
                            } catch (Exception e2) {
                                e = e2;
                                str5 = str3;
                                str6 = str4;
                                FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Profile saved, but the Supabase session sync failed type=" + f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), (Throwable) null, 4, (Object) null);
                                str4 = str6;
                                str3 = str5;
                                List m14801j22 = C3246b.m14801j(str3, str4);
                                ArrayList arrayList22 = new ArrayList();
                                while (r0.hasNext()) {
                                }
                                String m14762S22 = CollectionsKt.m14762S(arrayList22, " ", null, null, null, 62);
                                userMetadata = (UserMetadata) this._userMetadataStateFlow.getValue();
                                if (userMetadata != null) {
                                }
                                m5504a1 = m5504a1();
                                MutableStateFlow<UserMetadata> mutableStateFlow22 = this._userMetadataStateFlow;
                                sessionCoordinator$updateUserProfile$1.f12441d = null;
                                sessionCoordinator$updateUserProfile$1.f12442e = null;
                                sessionCoordinator$updateUserProfile$1.f12443i = null;
                                sessionCoordinator$updateUserProfile$1.f12444v = null;
                                sessionCoordinator$updateUserProfile$1.f12445w = null;
                                sessionCoordinator$updateUserProfile$1.f12437A = m5504a1;
                                sessionCoordinator$updateUserProfile$1.f12440M = 3;
                            }
                            if (supabaseProvider.m5570v(str3, str4, sessionCoordinator$updateUserProfile$1) != coroutineSingletons) {
                                str5 = str3;
                                str6 = str4;
                                str4 = str6;
                                str3 = str5;
                            }
                            return coroutineSingletons;
                        }
                        List m14801j222 = C3246b.m14801j(str3, str4);
                        ArrayList arrayList222 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        String m14762S222 = CollectionsKt.m14762S(arrayList222, " ", null, null, null, 62);
                        userMetadata = (UserMetadata) this._userMetadataStateFlow.getValue();
                        if (userMetadata != null) {
                        }
                        m5504a1 = m5504a1();
                        MutableStateFlow<UserMetadata> mutableStateFlow222 = this._userMetadataStateFlow;
                        sessionCoordinator$updateUserProfile$1.f12441d = null;
                        sessionCoordinator$updateUserProfile$1.f12442e = null;
                        sessionCoordinator$updateUserProfile$1.f12443i = null;
                        sessionCoordinator$updateUserProfile$1.f12444v = null;
                        sessionCoordinator$updateUserProfile$1.f12445w = null;
                        sessionCoordinator$updateUserProfile$1.f12437A = m5504a1;
                        sessionCoordinator$updateUserProfile$1.f12440M = 3;
                    }
                    return Boolean.valueOf(z);
                }
            }
            if (i != 0) {
            }
            if (((n55) obj).f31929a.f33011U) {
            }
            return Boolean.valueOf(z);
        } catch (CancellationException e3) {
            throw e3;
        }
        sessionCoordinator$updateUserProfile$1 = new SessionCoordinator$updateUserProfile$1(this, nv0Var);
        Object obj22 = sessionCoordinator$updateUserProfile$1.f12438B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sessionCoordinator$updateUserProfile$1.f12440M;
        boolean z2 = false;
    }

    /* renamed from: n1 */
    public final void m5513n1() {
        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$onActivityCreated$1(this, null), 3);
    }

    /* renamed from: o1 */
    public final void m5514o1() {
        BuildersKt.m15240d(this.coroutineScope, null, null, new SessionCoordinator$onAppForegrounded$1(this, null), 3);
    }

    /* renamed from: s0 */
    public final Object m5515s0(nv0<? super String> nv0Var) {
        String str = (String) this._accessTokenStateFlow.getValue();
        if (str == null) {
            return null;
        }
        RequestRefreshReason m5384N1 = m5384N1(str);
        return m5384N1 == null ? str : this.requestRefresh.m5193c(str, m5384N1, nv0Var);
    }

    /* renamed from: z1 */
    public final Object m5516z1(String str, String str2, String str3, String str4, dw6 dw6Var, UserMetadata userMetadata, boolean z, Integer num, nv0<? super Boolean> nv0Var) {
        return BuildersKt.m15243g(NonCancellable.f28653d, new SessionCoordinator$reconcileAndAdoptWorkOsPrimary$2(this, str, str2, str3, str4, dw6Var, userMetadata, z, num, null), nv0Var);
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\t¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$a;", "", "<init>", "()V", "", "HTTP_UNAUTHORIZED", "I", "", "KILL_SWITCH_MAX_DEFER_MS", "J", "", "PRIMARY_REASON_NO_SESSION", "Ljava/lang/String;", "REVIVE_TIMEOUT_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$a */
    public static final class C1741a {
        public /* synthetic */ C1741a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1741a() {
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c;", "", "d", "e", "c", "b", "f", "a", "Lcom/wispr/auth/session/SessionCoordinator$c$a;", "Lcom/wispr/auth/session/SessionCoordinator$c$b;", "Lcom/wispr/auth/session/SessionCoordinator$c$c;", "Lcom/wispr/auth/session/SessionCoordinator$c$d;", "Lcom/wispr/auth/session/SessionCoordinator$c$e;", "Lcom/wispr/auth/session/SessionCoordinator$c$f;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$c */
    public interface InterfaceC1747c {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$a;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$a */
        public static final /* data */ class a implements InterfaceC1747c {

            /* renamed from: a */
            public static final a f12160a = new a();

            private a() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 910320670;
            }

            public String toString() {
                return "Defer";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$b;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$b */
        public static final /* data */ class b implements InterfaceC1747c {

            /* renamed from: a */
            public static final b f12161a = new b();

            private b() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1640546991;
            }

            public String toString() {
                return "Killed";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$c;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$c */
        public static final /* data */ class c implements InterfaceC1747c {

            /* renamed from: a */
            public static final c f12162a = new c();

            private c() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1696910928;
            }

            public String toString() {
                return "NoPrimaryStored";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$e;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$e */
        public static final /* data */ class e implements InterfaceC1747c {

            /* renamed from: a */
            public static final e f12165a = new e();

            private e() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return -1372632584;
            }

            public String toString() {
                return "TearDown";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$f;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$f */
        public static final /* data */ class f implements InterfaceC1747c {

            /* renamed from: a */
            public static final f f12166a = new f();

            private f() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof f);
            }

            public int hashCode() {
                return 1901093981;
            }

            public String toString() {
                return "Unreadable";
            }
        }

        @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$c$d;", "Lcom/wispr/auth/session/SessionCoordinator$c;", "", "accessToken", "restoredUserId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/session/SessionCoordinator$c$d;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "f", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        /* renamed from: com.wispr.auth.session.SessionCoordinator$c$d */
        public static final /* data */ class d implements InterfaceC1747c {

            /* renamed from: a, reason: from kotlin metadata */
            private final String accessToken;

            /* renamed from: b, reason: from kotlin metadata */
            private final String restoredUserId;

            public d(String str, String str2) {
                str.getClass();
                this.accessToken = str;
                this.restoredUserId = str2;
            }

            /* renamed from: d */
            public static /* synthetic */ d m5534d(d dVar, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dVar.accessToken;
                }
                if ((i & 2) != 0) {
                    str2 = dVar.restoredUserId;
                }
                return dVar.m5537c(str, str2);
            }

            /* renamed from: a, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            /* renamed from: b, reason: from getter */
            public final String getRestoredUserId() {
                return this.restoredUserId;
            }

            /* renamed from: c */
            public final d m5537c(String accessToken, String restoredUserId) {
                accessToken.getClass();
                return new d(accessToken, restoredUserId);
            }

            /* renamed from: e */
            public final String m5538e() {
                return this.accessToken;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof d)) {
                    return false;
                }
                d dVar = (d) other;
                return Intrinsics.m14858c(this.accessToken, dVar.accessToken) && Intrinsics.m14858c(this.restoredUserId, dVar.restoredUserId);
            }

            /* renamed from: f */
            public final String m5539f() {
                return this.restoredUserId;
            }

            public int hashCode() {
                int hashCode = this.accessToken.hashCode() * 31;
                String str = this.restoredUserId;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return db0.m9161k("Serve(accessToken=", this.accessToken, ", restoredUserId=", this.restoredUserId, ")");
            }

            public /* synthetic */ d(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m14736d2 = {"Lcom/wispr/auth/session/SessionCoordinator$b;", "", "", AuthSignalTelemetry.C1705a.OUTCOME, "reason", DiagnosticsTracker.HOST_KEY, "Lw26;", bw6.TERMINAL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw26;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "()Lw26;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw26;)Lcom/wispr/auth/session/SessionCoordinator$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "i", "g", "Lw26;", "j", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.SessionCoordinator$b */
    public static final /* data */ class C1746b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String outcome;

        /* renamed from: b, reason: from kotlin metadata */
        private final String reason;

        /* renamed from: c, reason: from kotlin metadata */
        private final String host;

        /* renamed from: d, reason: from kotlin metadata */
        private final w26 terminal;

        public C1746b(String str, String str2, String str3, w26 w26Var) {
            str.getClass();
            this.outcome = str;
            this.reason = str2;
            this.host = str3;
            this.terminal = w26Var;
        }

        /* renamed from: f */
        public static /* synthetic */ C1746b m5524f(C1746b c1746b, String str, String str2, String str3, w26 w26Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = c1746b.outcome;
            }
            if ((i & 2) != 0) {
                str2 = c1746b.reason;
            }
            if ((i & 4) != 0) {
                str3 = c1746b.host;
            }
            if ((i & 8) != 0) {
                w26Var = c1746b.terminal;
            }
            return c1746b.m5529e(str, str2, str3, w26Var);
        }

        /* renamed from: a, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* renamed from: b, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: c, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* renamed from: d, reason: from getter */
        public final w26 getTerminal() {
            return this.terminal;
        }

        /* renamed from: e */
        public final C1746b m5529e(String outcome, String reason, String host, w26 terminal) {
            outcome.getClass();
            return new C1746b(outcome, reason, host, terminal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C1746b)) {
                return false;
            }
            C1746b c1746b = (C1746b) other;
            return Intrinsics.m14858c(this.outcome, c1746b.outcome) && Intrinsics.m14858c(this.reason, c1746b.reason) && Intrinsics.m14858c(this.host, c1746b.host) && Intrinsics.m14858c(this.terminal, c1746b.terminal);
        }

        /* renamed from: g */
        public final String m5530g() {
            return this.host;
        }

        /* renamed from: h */
        public final String m5531h() {
            return this.outcome;
        }

        public int hashCode() {
            int hashCode = this.outcome.hashCode() * 31;
            String str = this.reason;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.host;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            w26 w26Var = this.terminal;
            return hashCode3 + (w26Var != null ? w26Var.hashCode() : 0);
        }

        /* renamed from: i */
        public final String m5532i() {
            return this.reason;
        }

        /* renamed from: j */
        public final w26 m5533j() {
            return this.terminal;
        }

        public String toString() {
            String str = this.outcome;
            String str2 = this.reason;
            String str3 = this.host;
            w26 w26Var = this.terminal;
            StringBuilder m11491m = AbstractC2387g.m11491m("PrimaryExitRow(outcome=", str, ", reason=", str2, ", host=");
            m11491m.append(str3);
            m11491m.append(", terminal=");
            m11491m.append(w26Var);
            m11491m.append(")");
            return m11491m.toString();
        }

        public /* synthetic */ C1746b(String str, String str2, String str3, w26 w26Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : w26Var);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SessionCoordinator(Context context, SupabaseProvider supabaseProvider, x63 x63Var, n53 n53Var, x63 x63Var2, x63 x63Var3, x63 x63Var4, AuthenticationApi authenticationApi, UserManagementApi userManagementApi, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, supabaseProvider, x63Var, n53Var, x63Var2, x63Var3, x63Var4, authenticationApi, userManagementApi, coroutineScope, r12);
        CoroutineDispatcher coroutineDispatcher2;
        if ((i & 1024) != 0) {
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            coroutineDispatcher2 = DefaultIoScheduler.f29260e;
        } else {
            coroutineDispatcher2 = coroutineDispatcher;
        }
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$authEvents$1.java =====
package com.wispr.auth.session;

import com.wispr.supabase.SupabaseManager;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import p000.InterfaceC2381fu;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lfu;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$authEvents$1", m19201f = "SupabaseProvider.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MALAGASY_VALUE, LanguageOuterClass.Language.LANGUAGE_ASSAMESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$authEvents$1 extends SuspendLambda implements Function2<FlowCollector<? super InterfaceC2381fu>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12458d;

    /* renamed from: e */
    private /* synthetic */ Object f12459e;

    /* renamed from: i */
    final /* synthetic */ SupabaseProvider f12460i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$authEvents$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$authEvents$1> nv0Var) {
        super(2, nv0Var);
        this.f12460i = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SupabaseProvider$authEvents$1 supabaseProvider$authEvents$1 = new SupabaseProvider$authEvents$1(this.f12460i, nv0Var);
        supabaseProvider$authEvents$1.f12459e = obj;
        return supabaseProvider$authEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super InterfaceC2381fu> flowCollector, nv0<? super Unit> nv0Var) {
        return ((SupabaseProvider$authEvents$1) create(flowCollector, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.m15473p(r0, r7, r6) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.m15477t(r7, r2, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        SupabaseManager supabaseManager;
        FlowCollector flowCollector = (FlowCollector) this.f12459e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12458d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = this.f12460i._started;
            C17561 c17561 = new C17561(null);
            this.f12459e = flowCollector;
            this.f12458d = 1;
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
        supabaseManager = this.f12460i.manager;
        SharedFlow<InterfaceC2381fu> authEventsFlow = supabaseManager.getAuthEventsFlow();
        this.f12459e = null;
        this.f12458d = 2;
    }

    @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$authEvents$1$1", m19201f = "SupabaseProvider.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SupabaseProvider$authEvents$1$1 */
    public static final class C17561 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        int f12461d;

        /* renamed from: e */
        /* synthetic */ boolean f12462e;

        public C17561(nv0<? super C17561> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17561 c17561 = new C17561(nv0Var);
            c17561.f12462e = ((Boolean) obj).booleanValue();
            return c17561;
        }

        public final Object invoke(boolean z, nv0<? super Boolean> nv0Var) {
            return ((C17561) create(Boolean.valueOf(z), nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f12462e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12461d == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (nv0<? super Boolean>) obj2);
        }
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$awaitStartSettled$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider", m19201f = "SupabaseProvider.kt", m19202l = {203}, m19203m = "awaitStartSettled", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$awaitStartSettled$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12463d;

    /* renamed from: e */
    /* synthetic */ Object f12464e;

    /* renamed from: i */
    final /* synthetic */ SupabaseProvider f12465i;

    /* renamed from: v */
    int f12466v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$awaitStartSettled$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$awaitStartSettled$1> nv0Var) {
        super(nv0Var);
        this.f12465i = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5554f;
        this.f12464e = obj;
        this.f12466v |= Integer.MIN_VALUE;
        m5554f = this.f12465i.m5554f(this);
        return m5554f;
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$deleteStoredSession$2.java =====
package com.wispr.auth.session;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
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
import p000.yw4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$deleteStoredSession$2", m19201f = "SupabaseProvider.kt", m19202l = {186}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$deleteStoredSession$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    int f12467d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$deleteStoredSession$2(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$deleteStoredSession$2> nv0Var) {
        super(2, nv0Var);
        this.f12468e = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SupabaseProvider$deleteStoredSession$2(this.f12468e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((SupabaseProvider$deleteStoredSession$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        yw4 yw4Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12467d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        yw4Var = this.f12468e.sessionStore;
        EncryptedSupabaseSessionManager encryptedSupabaseSessionManager = (EncryptedSupabaseSessionManager) yw4Var.get();
        this.f12467d = 1;
        Object delete = encryptedSupabaseSessionManager.delete(this);
        return delete == coroutineSingletons ? coroutineSingletons : delete;
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$ensureStarted$next$1.java =====
package com.wispr.auth.session;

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
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$ensureStarted$next$1", m19201f = "SupabaseProvider.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$ensureStarted$next$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12469d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12470e;

    /* renamed from: i */
    final /* synthetic */ SupabaseStartReason f12471i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$ensureStarted$next$1(SupabaseProvider supabaseProvider, SupabaseStartReason supabaseStartReason, nv0<? super SupabaseProvider$ensureStarted$next$1> nv0Var) {
        super(2, nv0Var);
        this.f12470e = supabaseProvider;
        this.f12471i = supabaseStartReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SupabaseProvider$ensureStarted$next$1(this.f12470e, this.f12471i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SupabaseProvider$ensureStarted$next$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f12469d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.f12470e.m5556t(this.f12471i);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$import$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider", m19201f = "SupabaseProvider.kt", m19202l = {125, 127, 134}, m19203m = "import", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$import$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12472d;

    /* renamed from: e */
    Object f12473e;

    /* renamed from: i */
    /* synthetic */ Object f12474i;

    /* renamed from: v */
    final /* synthetic */ SupabaseProvider f12475v;

    /* renamed from: w */
    int f12476w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$import$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$import$1> nv0Var) {
        super(nv0Var);
        this.f12475v = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12474i = obj;
        this.f12476w |= Integer.MIN_VALUE;
        return this.f12475v.m5564o(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$peekStoredOwner$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider", m19201f = "SupabaseProvider.kt", m19202l = {176}, m19203m = "peekStoredOwner", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$peekStoredOwner$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12477d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12478e;

    /* renamed from: i */
    int f12479i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$peekStoredOwner$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$peekStoredOwner$1> nv0Var) {
        super(nv0Var);
        this.f12478e = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12477d = obj;
        this.f12479i |= Integer.MIN_VALUE;
        return this.f12478e.m5566q(this);
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$peekStoredOwner$stored$1.java =====
package com.wispr.auth.session;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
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
import p000.yw4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$peekStoredOwner$stored$1", m19201f = "SupabaseProvider.kt", m19202l = {176}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$peekStoredOwner$stored$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super EncryptedSupabaseSessionManager.StoredSession>, Object> {

    /* renamed from: d */
    int f12480d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$peekStoredOwner$stored$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$peekStoredOwner$stored$1> nv0Var) {
        super(2, nv0Var);
        this.f12481e = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SupabaseProvider$peekStoredOwner$stored$1(this.f12481e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super EncryptedSupabaseSessionManager.StoredSession> nv0Var) {
        return ((SupabaseProvider$peekStoredOwner$stored$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        yw4 yw4Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12480d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        yw4Var = this.f12481e.sessionStore;
        EncryptedSupabaseSessionManager encryptedSupabaseSessionManager = (EncryptedSupabaseSessionManager) yw4Var.get();
        this.f12480d = 1;
        Object peek = encryptedSupabaseSessionManager.peek(this);
        return peek == coroutineSingletons ? coroutineSingletons : peek;
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$refresh$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider", m19201f = "SupabaseProvider.kt", m19202l = {155, 156}, m19203m = "refresh", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$refresh$1 extends ContinuationImpl {

    /* renamed from: d */
    boolean f12482d;

    /* renamed from: e */
    /* synthetic */ Object f12483e;

    /* renamed from: i */
    final /* synthetic */ SupabaseProvider f12484i;

    /* renamed from: v */
    int f12485v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$refresh$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$refresh$1> nv0Var) {
        super(nv0Var);
        this.f12484i = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12483e = obj;
        this.f12485v |= Integer.MIN_VALUE;
        return this.f12484i.m5567r(false, this);
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$sessionStatus$1.java =====
package com.wispr.auth.session;

import com.wispr.supabase.SupabaseManager;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import p000.dj5;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14736d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Ldj5;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$sessionStatus$1", m19201f = "SupabaseProvider.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_NYNORSK_VALUE, LanguageOuterClass.Language.LANGUAGE_MALTESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$sessionStatus$1 extends SuspendLambda implements Function2<FlowCollector<? super dj5>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12486d;

    /* renamed from: e */
    private /* synthetic */ Object f12487e;

    /* renamed from: i */
    final /* synthetic */ SupabaseProvider f12488i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$sessionStatus$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$sessionStatus$1> nv0Var) {
        super(2, nv0Var);
        this.f12488i = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        SupabaseProvider$sessionStatus$1 supabaseProvider$sessionStatus$1 = new SupabaseProvider$sessionStatus$1(this.f12488i, nv0Var);
        supabaseProvider$sessionStatus$1.f12487e = obj;
        return supabaseProvider$sessionStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super dj5> flowCollector, nv0<? super Unit> nv0Var) {
        return ((SupabaseProvider$sessionStatus$1) create(flowCollector, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.m15473p(r0, r7, r6) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.m15477t(r7, r2, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        SupabaseManager supabaseManager;
        FlowCollector flowCollector = (FlowCollector) this.f12487e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12486d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = this.f12488i._started;
            C17571 c17571 = new C17571(null);
            this.f12487e = flowCollector;
            this.f12486d = 1;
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
        supabaseManager = this.f12488i.manager;
        StateFlow<dj5> sessionStatusFlow = supabaseManager.getSessionStatusFlow();
        this.f12487e = null;
        this.f12486d = 2;
    }

    @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$sessionStatus$1$1", m19201f = "SupabaseProvider.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.session.SupabaseProvider$sessionStatus$1$1 */
    public static final class C17571 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        int f12489d;

        /* renamed from: e */
        /* synthetic */ boolean f12490e;

        public C17571(nv0<? super C17571> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17571 c17571 = new C17571(nv0Var);
            c17571.f12490e = ((Boolean) obj).booleanValue();
            return c17571;
        }

        public final Object invoke(boolean z, nv0<? super Boolean> nv0Var) {
            return ((C17571) create(Boolean.valueOf(z), nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f12490e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12489d == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (nv0<? super Boolean>) obj2);
        }
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$signOut$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider", m19201f = "SupabaseProvider.kt", m19202l = {142, 143, 146}, m19203m = "signOut", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$signOut$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12491d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12492e;

    /* renamed from: i */
    int f12493i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$signOut$1(SupabaseProvider supabaseProvider, nv0<? super SupabaseProvider$signOut$1> nv0Var) {
        super(nv0Var);
        this.f12492e = supabaseProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12491d = obj;
        this.f12493i |= Integer.MIN_VALUE;
        return this.f12492e.m5568s(this);
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseProvider$signOut$2.java =====
package com.wispr.auth.session;

import com.wispr.supabase.SupabaseManager;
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
@sz0(m19200c = "com.wispr.auth.session.SupabaseProvider$signOut$2", m19201f = "SupabaseProvider.kt", m19202l = {147}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SupabaseProvider$signOut$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12494d;

    /* renamed from: e */
    final /* synthetic */ SupabaseProvider f12495e;

    /* renamed from: i */
    final /* synthetic */ String f12496i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseProvider$signOut$2(SupabaseProvider supabaseProvider, String str, nv0<? super SupabaseProvider$signOut$2> nv0Var) {
        super(2, nv0Var);
        this.f12495e = supabaseProvider;
        this.f12496i = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SupabaseProvider$signOut$2(this.f12495e, this.f12496i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SupabaseProvider$signOut$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SupabaseManager supabaseManager;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12494d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            supabaseManager = this.f12495e.manager;
            String str = this.f12496i;
            this.f12494d = 1;
            if (supabaseManager.revokeSession(str, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/auth/session/SupabaseProvider.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.InterfaceC1759b;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.supabase.SupabaseManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.InterfaceC2381fu;
import p000.db0;
import p000.dj5;
import p000.f35;
import p000.jz2;
import p000.nv0;
import p000.pk6;
import p000.ra0;
import p000.u55;
import p000.xk6;
import p000.yw4;

@Metadata(m14735d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001/B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u001f\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0086@¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b#\u0010\u0015J\u001a\u0010%\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(J \u0010+\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b+\u0010\"J\u0010\u0010-\u001a\u00020,H\u0086@¢\u0006\u0004\b-\u0010\u0015J\u0010\u0010.\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b.\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0016078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010<R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0013078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00130?8\u0006¢\u0006\f\n\u0004\b.\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006¢\u0006\f\n\u0004\b\u0017\u0010F\u001a\u0004\bG\u0010HR#\u0010M\u001a\b\u0012\u0004\u0012\u00020J0D8\u0006¢\u0006\u0012\n\u0004\bK\u0010F\u0012\u0004\bL\u0010(\u001a\u0004\bK\u0010HR\u0011\u0010O\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bN\u0010\u001d¨\u0006P"}, m14736d2 = {"Lcom/wispr/auth/session/SupabaseProvider;", "", "Lcom/wispr/supabase/SupabaseManager;", "manager", "Lyw4;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager;", "sessionStore", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineDispatcher;", "io", "<init>", "(Lcom/wispr/supabase/SupabaseManager;Lyw4;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V", "(Lcom/wispr/supabase/SupabaseManager;Lyw4;)V", "Lcom/wispr/auth/session/SupabaseStartReason;", "reason", "", "t", "(Lcom/wispr/auth/session/SupabaseStartReason;)V", "", "f", "(Lnv0;)Ljava/lang/Object;", "Lkotlinx/coroutines/Deferred;", "i", "(Lcom/wispr/auth/session/SupabaseStartReason;)Lkotlinx/coroutines/Deferred;", "Lxk6;", "g", "()Lxk6;", "p", "()Z", "", "accessToken", "refreshToken", "o", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "s", "allowResume", "r", "(ZLnv0;)Ljava/lang/Object;", "u", "()V", "firstName", "lastName", "v", "Lcom/wispr/auth/session/b;", "q", "h", "a", "Lcom/wispr/supabase/SupabaseManager;", "b", "Lyw4;", "c", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "e", "Lkotlinx/coroutines/flow/MutableStateFlow;", "attempt", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "attemptsMade", "_started", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "n", "()Lkotlinx/coroutines/flow/StateFlow;", "started", "Lkotlinx/coroutines/flow/Flow;", "Ldj5;", "Lkotlinx/coroutines/flow/Flow;", "m", "()Lkotlinx/coroutines/flow/Flow;", "sessionStatus", "Lfu;", "j", "k", "authEvents", "l", "dormant", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SupabaseProvider {

    /* renamed from: k */
    private static final C1755a f12446k = new C1755a(null);

    /* renamed from: l */
    @Deprecated
    public static final int f12447l = 3;

    /* renamed from: a, reason: from kotlin metadata */
    private final SupabaseManager manager;

    /* renamed from: b, reason: from kotlin metadata */
    private final yw4 sessionStore;

    /* renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* renamed from: d, reason: from kotlin metadata */
    private final CoroutineDispatcher io;

    /* renamed from: e, reason: from kotlin metadata */
    private final MutableStateFlow<Deferred<Unit>> attempt;

    /* renamed from: f, reason: from kotlin metadata */
    private final AtomicInteger attemptsMade;

    /* renamed from: g, reason: from kotlin metadata */
    private final MutableStateFlow<Boolean> _started;

    /* renamed from: h, reason: from kotlin metadata */
    private final StateFlow<Boolean> started;

    /* renamed from: i, reason: from kotlin metadata */
    private final Flow<dj5> sessionStatus;

    /* renamed from: j, reason: from kotlin metadata */
    private final Flow<InterfaceC2381fu> authEvents;

    public SupabaseProvider(SupabaseManager supabaseManager, yw4 yw4Var, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        supabaseManager.getClass();
        yw4Var.getClass();
        coroutineScope.getClass();
        coroutineDispatcher.getClass();
        this.manager = supabaseManager;
        this.sessionStore = yw4Var;
        this.scope = coroutineScope;
        this.io = coroutineDispatcher;
        this.attempt = StateFlowKt.m15518a(null);
        this.attemptsMade = new AtomicInteger(0);
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(Boolean.FALSE);
        this._started = m15518a;
        this.started = FlowKt.m15459b(m15518a);
        this.sessionStatus = FlowKt.m15479v(new SupabaseProvider$sessionStatus$1(this, null));
        this.authEvents = FlowKt.m15479v(new SupabaseProvider$authEvents$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        kotlinx.coroutines.JobKt.m15338d(r0.getF28564w());
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5554f(nv0<? super Boolean> nv0Var) {
        SupabaseProvider$awaitStartSettled$1 supabaseProvider$awaitStartSettled$1;
        int i;
        if (nv0Var instanceof SupabaseProvider$awaitStartSettled$1) {
            supabaseProvider$awaitStartSettled$1 = (SupabaseProvider$awaitStartSettled$1) nv0Var;
            int i2 = supabaseProvider$awaitStartSettled$1.f12466v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseProvider$awaitStartSettled$1.f12466v = i2 - Integer.MIN_VALUE;
                Object obj = supabaseProvider$awaitStartSettled$1.f12464e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseProvider$awaitStartSettled$1.f12466v;
                boolean z = true;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Deferred deferred = (Deferred) this.attempt.getValue();
                    if (deferred == null) {
                        return Boolean.FALSE;
                    }
                    supabaseProvider$awaitStartSettled$1.f12463d = null;
                    supabaseProvider$awaitStartSettled$1.f12466v = 1;
                    if (deferred.mo15278q0(supabaseProvider$awaitStartSettled$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Boolean.valueOf(z);
            }
        }
        supabaseProvider$awaitStartSettled$1 = new SupabaseProvider$awaitStartSettled$1(this, nv0Var);
        Object obj2 = supabaseProvider$awaitStartSettled$1.f12464e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseProvider$awaitStartSettled$1.f12466v;
        boolean z2 = true;
        if (i != 0) {
        }
        return Boolean.valueOf(z2);
    }

    /* renamed from: k */
    public static /* synthetic */ void m5555k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final void m5556t(SupabaseStartReason reason) {
        try {
            this.manager.warmup();
            this._started.setValue(Boolean.TRUE);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: supabase started reason=" + reason);
        } catch (Throwable th) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "#auth: supabase start failed reason=" + reason, th);
            throw th;
        }
    }

    /* renamed from: g */
    public final xk6 m5557g() {
        if (((Boolean) this._started.getValue()).booleanValue()) {
            return this.manager.getCurrentSession();
        }
        return null;
    }

    /* renamed from: h */
    public final Object m5558h(nv0<? super Boolean> nv0Var) {
        return BuildersKt.m15243g(this.io, new SupabaseProvider$deleteStoredSession$2(this, null), nv0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final Deferred<Unit> m5559i(SupabaseStartReason reason) {
        Deferred<Unit> deferred;
        reason.getClass();
        while (true) {
            deferred = (Deferred) this.attempt.getValue();
            if (deferred == 0 || (((JobSupport) deferred).isCancelled() && this.attemptsMade.get() < 3)) {
                Deferred<Unit> m15237a = BuildersKt.m15237a(this.scope, this.io, CoroutineStart.f28581e, new SupabaseProvider$ensureStarted$next$1(this, reason, null));
                if (this.attempt.mo15491d(deferred, m15237a)) {
                    this.attemptsMade.incrementAndGet();
                    ((JobSupport) m15237a).start();
                    return m15237a;
                }
                ((JobSupport) m15237a).mo15328e(null);
            }
        }
        return deferred;
    }

    /* renamed from: j */
    public final Flow<InterfaceC2381fu> m5560j() {
        return this.authEvents;
    }

    /* renamed from: l */
    public final boolean m5561l() {
        return this.attempt.getValue() == null;
    }

    /* renamed from: m */
    public final Flow<dj5> m5562m() {
        return this.sessionStatus;
    }

    /* renamed from: n */
    public final StateFlow<Boolean> m5563n() {
        return this.started;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        if (r8 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (m5558h(r0) == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5564o(String str, String str2, nv0<? super Unit> nv0Var) {
        SupabaseProvider$import$1 supabaseProvider$import$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Deferred<Unit> m5559i;
        String str3;
        String str4;
        try {
            if (nv0Var instanceof SupabaseProvider$import$1) {
                supabaseProvider$import$1 = (SupabaseProvider$import$1) nv0Var;
                int i2 = supabaseProvider$import$1.f12476w;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    supabaseProvider$import$1.f12476w = i2 - Integer.MIN_VALUE;
                    Object obj = supabaseProvider$import$1.f12474i;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = supabaseProvider$import$1.f12476w;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        if (m5561l()) {
                            supabaseProvider$import$1.f12472d = str;
                            supabaseProvider$import$1.f12473e = str2;
                            supabaseProvider$import$1.f12476w = 1;
                        }
                    } else if (i == 1) {
                        str2 = (String) supabaseProvider$import$1.f12473e;
                        str = (String) supabaseProvider$import$1.f12472d;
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
                        str4 = (String) supabaseProvider$import$1.f12473e;
                        str3 = (String) supabaseProvider$import$1.f12472d;
                        AbstractC3244b.m14748b(obj);
                        SupabaseManager supabaseManager = this.manager;
                        supabaseProvider$import$1.f12472d = null;
                        supabaseProvider$import$1.f12473e = null;
                        supabaseProvider$import$1.f12476w = 3;
                        this = supabaseManager.onAuthSuccess(str3, str4, supabaseProvider$import$1);
                    }
                    m5559i = m5559i(SupabaseStartReason.f12498e);
                    supabaseProvider$import$1.f12472d = str;
                    supabaseProvider$import$1.f12473e = str2;
                    supabaseProvider$import$1.f12476w = 2;
                    if (m5559i.mo15278q0(supabaseProvider$import$1) != coroutineSingletons) {
                        String str5 = str2;
                        str3 = str;
                        str4 = str5;
                        SupabaseManager supabaseManager2 = this.manager;
                        supabaseProvider$import$1.f12472d = null;
                        supabaseProvider$import$1.f12473e = null;
                        supabaseProvider$import$1.f12476w = 3;
                        this = supabaseManager2.onAuthSuccess(str3, str4, supabaseProvider$import$1);
                    }
                    return coroutineSingletons;
                }
            }
            if (i != 0) {
            }
            m5559i = m5559i(SupabaseStartReason.f12498e);
            supabaseProvider$import$1.f12472d = str;
            supabaseProvider$import$1.f12473e = str2;
            supabaseProvider$import$1.f12476w = 2;
            if (m5559i.mo15278q0(supabaseProvider$import$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: supabase start failed before import type=", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            return Unit.f27308a;
        }
        supabaseProvider$import$1 = new SupabaseProvider$import$1(this, nv0Var);
        Object obj2 = supabaseProvider$import$1.f12474i;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = supabaseProvider$import$1.f12476w;
    }

    /* renamed from: p */
    public final boolean m5565p() {
        return ((Boolean) this._started.getValue()).booleanValue() && this.manager.isSessionSuspendedByLifecycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5566q(nv0<? super InterfaceC1759b> nv0Var) {
        SupabaseProvider$peekStoredOwner$1 supabaseProvider$peekStoredOwner$1;
        int i;
        EncryptedSupabaseSessionManager.StoredSession storedSession;
        String m14483p;
        if (nv0Var instanceof SupabaseProvider$peekStoredOwner$1) {
            supabaseProvider$peekStoredOwner$1 = (SupabaseProvider$peekStoredOwner$1) nv0Var;
            int i2 = supabaseProvider$peekStoredOwner$1.f12479i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseProvider$peekStoredOwner$1.f12479i = i2 - Integer.MIN_VALUE;
                Object obj = supabaseProvider$peekStoredOwner$1.f12477d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseProvider$peekStoredOwner$1.f12479i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    CoroutineDispatcher coroutineDispatcher = this.io;
                    SupabaseProvider$peekStoredOwner$stored$1 supabaseProvider$peekStoredOwner$stored$1 = new SupabaseProvider$peekStoredOwner$stored$1(this, null);
                    supabaseProvider$peekStoredOwner$1.f12479i = 1;
                    obj = BuildersKt.m15243g(coroutineDispatcher, supabaseProvider$peekStoredOwner$stored$1, supabaseProvider$peekStoredOwner$1);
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
                storedSession = (EncryptedSupabaseSessionManager.StoredSession) obj;
                if (!Intrinsics.m14858c(storedSession, EncryptedSupabaseSessionManager.StoredSession.Absent.INSTANCE)) {
                    return InterfaceC1759b.a.f12507a;
                }
                if (Intrinsics.m14858c(storedSession, EncryptedSupabaseSessionManager.StoredSession.Unreadable.INSTANCE)) {
                    return InterfaceC1759b.c.f12509a;
                }
                if (!(storedSession instanceof EncryptedSupabaseSessionManager.StoredSession.Present)) {
                    ra0.m18540d();
                    return null;
                }
                EncryptedSupabaseSessionManager.StoredSession.Present present = (EncryptedSupabaseSessionManager.StoredSession.Present) storedSession;
                pk6 pk6Var = present.getSession().f42508g;
                if (pk6Var == null || (m14483p = pk6Var.f34732i) == null) {
                    m14483p = jz2.m14483p(present.getSession().f42502a);
                }
                return new InterfaceC1759b.b(m14483p);
            }
        }
        supabaseProvider$peekStoredOwner$1 = new SupabaseProvider$peekStoredOwner$1(this, nv0Var);
        Object obj2 = supabaseProvider$peekStoredOwner$1.f12477d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseProvider$peekStoredOwner$1.f12479i;
        if (i != 0) {
        }
        storedSession = (EncryptedSupabaseSessionManager.StoredSession) obj2;
        if (!Intrinsics.m14858c(storedSession, EncryptedSupabaseSessionManager.StoredSession.Absent.INSTANCE)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (r8.refreshSession(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0042, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5567r(boolean z, nv0<? super String> nv0Var) {
        SupabaseProvider$refresh$1 supabaseProvider$refresh$1;
        Object obj;
        int i;
        if (nv0Var instanceof SupabaseProvider$refresh$1) {
            supabaseProvider$refresh$1 = (SupabaseProvider$refresh$1) nv0Var;
            int i2 = supabaseProvider$refresh$1.f12485v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseProvider$refresh$1.f12485v = i2 - Integer.MIN_VALUE;
                obj = supabaseProvider$refresh$1.f12483e;
                Object obj2 = CoroutineSingletons.f27361d;
                i = supabaseProvider$refresh$1.f12485v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    supabaseProvider$refresh$1.f12482d = z;
                    supabaseProvider$refresh$1.f12485v = 1;
                    obj = m5554f(supabaseProvider$refresh$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        xk6 currentSession = this.manager.getCurrentSession();
                        if (currentSession != null) {
                            return currentSession.f42502a;
                        }
                        return null;
                    }
                    z = supabaseProvider$refresh$1.f12482d;
                    AbstractC3244b.m14748b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    ra0.m18551p("supabase client not started");
                    return null;
                }
                SupabaseManager supabaseManager = this.manager;
                supabaseProvider$refresh$1.f12482d = z;
                supabaseProvider$refresh$1.f12485v = 2;
            }
        }
        supabaseProvider$refresh$1 = new SupabaseProvider$refresh$1(this, nv0Var);
        obj = supabaseProvider$refresh$1.f12483e;
        Object obj22 = CoroutineSingletons.f27361d;
        i = supabaseProvider$refresh$1.f12485v;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (m5558h(r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0045, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5568s(nv0<? super Unit> nv0Var) {
        SupabaseProvider$signOut$1 supabaseProvider$signOut$1;
        Object obj;
        int i;
        if (nv0Var instanceof SupabaseProvider$signOut$1) {
            supabaseProvider$signOut$1 = (SupabaseProvider$signOut$1) nv0Var;
            int i2 = supabaseProvider$signOut$1.f12493i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseProvider$signOut$1.f12493i = i2 - Integer.MIN_VALUE;
                obj = supabaseProvider$signOut$1.f12491d;
                Object obj2 = CoroutineSingletons.f27361d;
                i = supabaseProvider$signOut$1.f12493i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    supabaseProvider$signOut$1.f12493i = 1;
                    obj = m5554f(supabaseProvider$signOut$1);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        String str = (String) obj;
                        if (str == null) {
                            return Unit.f27308a;
                        }
                        BuildersKt.m15240d(this.scope, this.io, null, new SupabaseProvider$signOut$2(this, str, null), 2);
                        return Unit.f27308a;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    supabaseProvider$signOut$1.f12493i = 2;
                } else {
                    SupabaseManager supabaseManager = this.manager;
                    supabaseProvider$signOut$1.f12493i = 3;
                    obj = supabaseManager.onSignOut(supabaseProvider$signOut$1);
                }
                return obj2;
            }
        }
        supabaseProvider$signOut$1 = new SupabaseProvider$signOut$1(this, nv0Var);
        obj = supabaseProvider$signOut$1.f12491d;
        Object obj22 = CoroutineSingletons.f27361d;
        i = supabaseProvider$signOut$1.f12493i;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return obj22;
    }

    /* renamed from: u */
    public final void m5569u() {
        Object m14747a;
        if (((Boolean) this._started.getValue()).booleanValue()) {
            try {
                u55 u55Var = Result.f27295e;
                this.manager.stopAutoRefresh();
                m14747a = Unit.f27308a;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#auth: supabase stop auto-refresh failed type=", f35.f17688a.getOrCreateKotlinClass(m14743b.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            }
        }
    }

    /* renamed from: v */
    public final Object m5570v(String str, String str2, nv0<? super Unit> nv0Var) {
        if (((Boolean) this._started.getValue()).booleanValue()) {
            Object updateUserMetadata = this.manager.updateUserMetadata(str, str2, nv0Var);
            return updateUserMetadata == CoroutineSingletons.f27361d ? updateUserMetadata : Unit.f27308a;
        }
        ra0.m18551p("supabase client not started");
        return null;
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/session/SupabaseProvider$a;", "", "<init>", "()V", "", "MAX_ATTEMPTS", "I", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.session.SupabaseProvider$a */
    public static final class C1755a {
        public /* synthetic */ C1755a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1755a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SupabaseProvider(SupabaseManager supabaseManager, yw4 yw4Var) {
        this(supabaseManager, yw4Var, r0, DefaultIoScheduler.f29260e);
        supabaseManager.getClass();
        yw4Var.getClass();
        ContextScope m15287a = CoroutineScopeKt.m15287a(SupervisorKt.m15376b());
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
    }
}

// ===== FILE: com/wispr/auth/session/SupabaseStartReason.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/session/SupabaseStartReason;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SupabaseStartReason {

    /* renamed from: d */
    public static final SupabaseStartReason f12497d = new SupabaseStartReason("STARTUP", 0);

    /* renamed from: e */
    public static final SupabaseStartReason f12498e = new SupabaseStartReason("SIGN_IN", 1);

    /* renamed from: i */
    public static final SupabaseStartReason f12499i = new SupabaseStartReason("KILL_SWITCH", 2);

    /* renamed from: v */
    private static final /* synthetic */ SupabaseStartReason[] f12500v;

    /* renamed from: w */
    private static final /* synthetic */ qm1 f12501w;

    static {
        SupabaseStartReason[] m5571b = m5571b();
        f12500v = m5571b;
        f12501w = AbstractC3261a.m14855a(m5571b);
    }

    private SupabaseStartReason(String str, int i) {
    }

    /* renamed from: b */
    private static final /* synthetic */ SupabaseStartReason[] m5571b() {
        return new SupabaseStartReason[]{f12497d, f12498e, f12499i};
    }

    /* renamed from: c */
    public static qm1 m5572c() {
        return f12501w;
    }

    public static SupabaseStartReason valueOf(String str) {
        return (SupabaseStartReason) Enum.valueOf(SupabaseStartReason.class, str);
    }

    public static SupabaseStartReason[] values() {
        return (SupabaseStartReason[]) f12500v.clone();
    }
}

// ===== FILE: com/wispr/auth/session/SuspendedSessionUserIdKt$userIdIncludingSuspended$1.java =====
package com.wispr.auth.session;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.session.SuspendedSessionUserIdKt", m19201f = "SuspendedSessionUserId.kt", m19202l = {19}, m19203m = "userIdIncludingSuspended", m19204v = 2)
/* loaded from: classes2.dex */
public final class SuspendedSessionUserIdKt$userIdIncludingSuspended$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12502d;

    /* renamed from: e */
    Object f12503e;

    /* renamed from: i */
    Object f12504i;

    /* renamed from: v */
    /* synthetic */ Object f12505v;

    /* renamed from: w */
    int f12506w;

    public SuspendedSessionUserIdKt$userIdIncludingSuspended$1(nv0<? super SuspendedSessionUserIdKt$userIdIncludingSuspended$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12505v = obj;
        this.f12506w |= Integer.MIN_VALUE;
        return SuspendedSessionUserIdKt.m5573a(null, null, null, this);
    }
}

// ===== FILE: com/wispr/auth/session/SuspendedSessionUserIdKt.java =====
package com.wispr.auth.session;

import com.wispr.auth.session.InterfaceC1759b;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aN\u0010\n\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0080@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lkotlin/Function0;", "", "liveUserId", "", "isSuspendedByLifecycle", "Lkotlin/Function1;", "Lnv0;", "Lcom/wispr/auth/session/b;", "", "peekStoredOwner", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SuspendedSessionUserIdKt {
    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:31|32))(2:33|(1:35)(2:36|(2:38|39)(2:40|(1:42))))|12|13|(3:15|(1:17)(1:27)|(1:23))|28|29))|46|6|7|(0)(0)|12|13|(0)|28|29|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0093, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006a, code lost:
    
        r8 = com.wispr.auth.session.InterfaceC1759b.c.f12509a;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5573a(Function0<String> function0, Function0<Boolean> function02, Function1<? super nv0<? super InterfaceC1759b>, ? extends Object> function1, nv0<? super String> nv0Var) {
        SuspendedSessionUserIdKt$userIdIncludingSuspended$1 suspendedSessionUserIdKt$userIdIncludingSuspended$1;
        int i;
        String str;
        if (nv0Var instanceof SuspendedSessionUserIdKt$userIdIncludingSuspended$1) {
            suspendedSessionUserIdKt$userIdIncludingSuspended$1 = (SuspendedSessionUserIdKt$userIdIncludingSuspended$1) nv0Var;
            int i2 = suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12506w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12506w = i2 - Integer.MIN_VALUE;
                Object obj = suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12505v;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12506w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    String str2 = (String) function0.invoke();
                    if (str2 != null) {
                        return str2;
                    }
                    if (!((Boolean) function02.invoke()).booleanValue()) {
                        return function0.invoke();
                    }
                    suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12502d = function0;
                    suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12503e = function02;
                    suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12504i = null;
                    suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12506w = 1;
                    obj = function1.invoke(suspendedSessionUserIdKt$userIdIncludingSuspended$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    function02 = (Function0) suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12503e;
                    function0 = (Function0) suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12502d;
                    AbstractC3244b.m14748b(obj);
                }
                Object obj2 = (InterfaceC1759b) obj;
                str = (String) function0.invoke();
                if (str == null) {
                    InterfaceC1759b.b bVar = obj2 instanceof InterfaceC1759b.b ? (InterfaceC1759b.b) obj2 : null;
                    if (bVar == null || (str = bVar.m5578d()) == null || !((Boolean) function02.invoke()).booleanValue()) {
                        return null;
                    }
                }
                return str;
            }
        }
        suspendedSessionUserIdKt$userIdIncludingSuspended$1 = new SuspendedSessionUserIdKt$userIdIncludingSuspended$1(nv0Var);
        Object obj3 = suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12505v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = suspendedSessionUserIdKt$userIdIncludingSuspended$1.f12506w;
        if (i != 0) {
        }
        Object obj22 = (InterfaceC1759b) obj3;
        str = (String) function0.invoke();
        if (str == null) {
        }
        return str;
    }
}
