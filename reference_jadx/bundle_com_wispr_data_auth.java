
// ===== FILE: com/wispr/data/auth/AuthSessionStore$removeDurably$1.java =====
package com.wispr.data.auth;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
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
@sz0(m19200c = "com.wispr.data.auth.AuthSessionStore$removeDurably$1", m19201f = "AuthSessionStore.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AuthSessionStore$removeDurably$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    int f12847d;

    /* renamed from: e */
    final /* synthetic */ AuthSessionStore f12848e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSessionStore$removeDurably$1(AuthSessionStore authSessionStore, nv0<? super AuthSessionStore$removeDurably$1> nv0Var) {
        super(2, nv0Var);
        this.f12848e = authSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AuthSessionStore$removeDurably$1(this.f12848e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AuthSessionStore$removeDurably$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        SharedPrefsManager sharedPrefsManager;
        SharedPrefsManager sharedPrefsManager2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.f12847d != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        obj2 = this.f12848e.lock;
        AuthSessionStore authSessionStore = this.f12848e;
        synchronized (obj2) {
            sharedPrefsManager = authSessionStore.sharedPrefsManager;
            if (sharedPrefsManager.getString(PreferenceKeys.KEY_PENDING_AUTH_SESSION, null) != null) {
                return Unit.f27308a;
            }
            sharedPrefsManager2 = authSessionStore.sharedPrefsManager;
            sharedPrefsManager2.remove(PreferenceKeys.KEY_PENDING_AUTH_SESSION, true);
            return Unit.f27308a;
        }
    }
}

// ===== FILE: com/wispr/data/auth/AuthSessionStore.java =====
package com.wispr.data.auth;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.ui4;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0017B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/data/auth/AuthSessionStore;", "", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lkotlinx/coroutines/CoroutineScope;", "durableRemoveScope", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lkotlinx/coroutines/CoroutineScope;)V", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "", "f", "()V", "", "providerName", "", "startedAtWallMs", "e", "(Ljava/lang/String;J)V", "nowWallMs", "Lui4;", "d", "(J)Lui4;", "c", "a", "Lcom/wispr/data/preferences/SharedPrefsManager;", "b", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/lang/Object;", "lock", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthSessionStore {

    /* renamed from: e */
    public static final long f12842e = 1800000;

    /* renamed from: f */
    private static final String f12843f = "|";

    /* renamed from: a, reason: from kotlin metadata */
    private final SharedPrefsManager sharedPrefsManager;

    /* renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope durableRemoveScope;

    /* renamed from: c, reason: from kotlin metadata */
    private final Object lock;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AuthSessionStore(SharedPrefsManager sharedPrefsManager) {
        this(sharedPrefsManager, CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) r0, DefaultIoScheduler.f29260e).plus(new CoroutineName("AuthSessionStore-durable-remove"))));
        sharedPrefsManager.getClass();
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
    }

    /* renamed from: f */
    private final void m5760f() {
        SharedPrefsManager.remove$default(this.sharedPrefsManager, PreferenceKeys.KEY_PENDING_AUTH_SESSION, false, 2, null);
        BuildersKt.m15240d(this.durableRemoveScope, null, null, new AuthSessionStore$removeDurably$1(this, null), 3);
    }

    /* renamed from: c */
    public final void m5761c() {
        synchronized (this.lock) {
            m5760f();
        }
    }

    /* renamed from: d */
    public final ui4 m5762d(long nowWallMs) {
        synchronized (this.lock) {
            String string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_PENDING_AUTH_SESSION, null);
            if (string == null) {
                return null;
            }
            m5760f();
            int m15171P = StringsKt.m15171P(string, 0, 6, f12843f);
            if (m15171P > 0 && m15171P != string.length() - 1) {
                String substring = string.substring(0, m15171P);
                Long m15188g0 = StringsKt.m15188g0(string.substring(m15171P + 1));
                if (m15188g0 == null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: pending auth session had a non-numeric timestamp, discarding", (Throwable) null, 4, (Object) null);
                    return null;
                }
                long longValue = nowWallMs - m15188g0.longValue();
                if (0 <= longValue && longValue < 1800001) {
                    return new ui4(substring, m15188g0.longValue());
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: pending session outside the resumable window (age=" + longValue + "ms), discarding", (Throwable) null, 4, (Object) null);
                return null;
            }
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: malformed pending auth session record, discarding", (Throwable) null, 4, (Object) null);
            return null;
        }
    }

    /* renamed from: e */
    public final void m5763e(String providerName, long startedAtWallMs) {
        providerName.getClass();
        synchronized (this.lock) {
            this.sharedPrefsManager.putString(PreferenceKeys.KEY_PENDING_AUTH_SESSION, providerName + f12843f + startedAtWallMs, true);
        }
    }

    public AuthSessionStore(SharedPrefsManager sharedPrefsManager, CoroutineScope coroutineScope) {
        sharedPrefsManager.getClass();
        coroutineScope.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.durableRemoveScope = coroutineScope;
        this.lock = new Object();
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$activeProvider$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.auth.workos.TokenProvider;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/auth/workos/TokenProvider;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$activeProvider$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$activeProvider$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super TokenProvider>, Object> {

    /* renamed from: d */
    Object f12871d;

    /* renamed from: e */
    Object f12872e;

    /* renamed from: i */
    int f12873i;

    /* renamed from: v */
    private /* synthetic */ Object f12874v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12875w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$activeProvider$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$activeProvider$2> nv0Var) {
        super(2, nv0Var);
        this.f12875w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$activeProvider$2 workOsSessionStore$activeProvider$2 = new WorkOsSessionStore$activeProvider$2(this.f12875w, nv0Var);
        workOsSessionStore$activeProvider$2.f12874v = obj;
        return workOsSessionStore$activeProvider$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super TokenProvider> nv0Var) {
        return ((WorkOsSessionStore$activeProvider$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12874v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12873i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12875w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12875w;
            this.f12874v = coroutineScope;
            this.f12871d = mutex;
            this.f12872e = workOsSessionStore2;
            this.f12873i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12872e;
            mutex2 = (Mutex) this.f12871d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            TokenProvider.Companion companion = TokenProvider.INSTANCE;
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = sharedPreferences.getString("active_provider", null);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            return companion.m5597a((String) m14747a);
        } finally {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$clear$2.java =====
package com.wispr.data.auth;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$clear$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$clear$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12876d;

    /* renamed from: e */
    Object f12877e;

    /* renamed from: i */
    int f12878i;

    /* renamed from: v */
    final /* synthetic */ WorkOsSessionStore f12879v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$clear$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$clear$2> nv0Var) {
        super(2, nv0Var);
        this.f12879v = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WorkOsSessionStore$clear$2(this.f12879v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$clear$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12878i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12879v.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12879v;
            this.f12876d = mutex;
            this.f12877e = workOsSessionStore2;
            this.f12878i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12877e;
            mutex2 = (Mutex) this.f12876d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            workOsSessionStore.m5776n();
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$clearSignedOutDeliberately$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$clearSignedOutDeliberately$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$clearSignedOutDeliberately$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12880d;

    /* renamed from: e */
    Object f12881e;

    /* renamed from: i */
    int f12882i;

    /* renamed from: v */
    private /* synthetic */ Object f12883v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12884w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$clearSignedOutDeliberately$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$clearSignedOutDeliberately$2> nv0Var) {
        super(2, nv0Var);
        this.f12884w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$clearSignedOutDeliberately$2 workOsSessionStore$clearSignedOutDeliberately$2 = new WorkOsSessionStore$clearSignedOutDeliberately$2(this.f12884w, nv0Var);
        workOsSessionStore$clearSignedOutDeliberately$2.f12883v = obj;
        return workOsSessionStore$clearSignedOutDeliberately$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$clearSignedOutDeliberately$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        Object obj2;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12883v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12882i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12884w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12884w;
            this.f12883v = coroutineScope;
            this.f12880d = mutex;
            this.f12881e = workOsSessionStore2;
            this.f12882i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12881e;
            mutex2 = (Mutex) this.f12880d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences2 = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences2.contains("signed_out_deliberately_v1"));
            } finally {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
                Object obj3 = Boolean.TRUE;
                if (m14747a instanceof Result.Failure) {
                }
                if (((Boolean) m14747a).booleanValue()) {
                }
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            Object obj32 = Boolean.TRUE;
            if (m14747a instanceof Result.Failure) {
                m14747a = obj32;
            }
            if (((Boolean) m14747a).booleanValue()) {
                try {
                    sharedPreferences = workOsSessionStore.prefs;
                    obj2 = Boolean.valueOf(sharedPreferences.edit().remove("signed_out_deliberately_v1").commit());
                } catch (Throwable th) {
                }
                Throwable m14743b = Result.m14743b(obj2);
                if (m14743b != null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos signed-out marker clear failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                }
            }
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$clientRejectionRun$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.hj0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lhj0;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lhj0;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$clientRejectionRun$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$clientRejectionRun$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super hj0>, Object> {

    /* renamed from: d */
    Object f12885d;

    /* renamed from: e */
    Object f12886e;

    /* renamed from: i */
    int f12887i;

    /* renamed from: v */
    private /* synthetic */ Object f12888v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12889w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$clientRejectionRun$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$clientRejectionRun$2> nv0Var) {
        super(2, nv0Var);
        this.f12889w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$clientRejectionRun$2 workOsSessionStore$clientRejectionRun$2 = new WorkOsSessionStore$clientRejectionRun$2(this.f12889w, nv0Var);
        workOsSessionStore$clientRejectionRun$2.f12888v = obj;
        return workOsSessionStore$clientRejectionRun$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super hj0> nv0Var) {
        return ((WorkOsSessionStore$clientRejectionRun$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12888v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12887i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12889w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12889w;
            this.f12888v = coroutineScope;
            this.f12885d = mutex;
            this.f12886e = workOsSessionStore2;
            this.f12887i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12886e;
            mutex2 = (Mutex) this.f12885d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            u55 u55Var = Result.f27295e;
            sharedPreferences = workOsSessionStore.prefs;
            String string = sharedPreferences.getString("client_rejections_v1", null);
            m14747a = string != null ? workOsSessionStore.m5780t(string) : null;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        } finally {
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        return (hj0) m14747a;
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$hasRecord$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$hasRecord$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$hasRecord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    Object f12890d;

    /* renamed from: e */
    Object f12891e;

    /* renamed from: i */
    int f12892i;

    /* renamed from: v */
    private /* synthetic */ Object f12893v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12894w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$hasRecord$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$hasRecord$2> nv0Var) {
        super(2, nv0Var);
        this.f12894w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$hasRecord$2 workOsSessionStore$hasRecord$2 = new WorkOsSessionStore$hasRecord$2(this.f12894w, nv0Var);
        workOsSessionStore$hasRecord$2.f12893v = obj;
        return workOsSessionStore$hasRecord$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$hasRecord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        throw r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12893v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12892i;
        boolean z = true;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12894w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12894w;
            this.f12893v = coroutineScope;
            this.f12890d = mutex;
            this.f12891e = workOsSessionStore2;
            this.f12892i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12891e;
            mutex2 = (Mutex) this.f12890d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            u55 u55Var = Result.f27295e;
            sharedPreferences = workOsSessionStore.prefs;
            if (sharedPreferences.getString("session_v1", null) == null) {
                z = false;
            }
            m14747a = Boolean.valueOf(z);
        } finally {
            Object obj2 = Boolean.TRUE;
            if (m14747a instanceof Result.Failure) {
            }
            return (Boolean) m14747a;
        }
        Object obj22 = Boolean.TRUE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj22;
        }
        return (Boolean) m14747a;
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$markMigrationReported$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$markMigrationReported$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$markMigrationReported$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12895d;

    /* renamed from: e */
    Object f12896e;

    /* renamed from: i */
    int f12897i;

    /* renamed from: v */
    private /* synthetic */ Object f12898v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12899w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$markMigrationReported$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$markMigrationReported$2> nv0Var) {
        super(2, nv0Var);
        this.f12899w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$markMigrationReported$2 workOsSessionStore$markMigrationReported$2 = new WorkOsSessionStore$markMigrationReported$2(this.f12899w, nv0Var);
        workOsSessionStore$markMigrationReported$2.f12898v = obj;
        return workOsSessionStore$markMigrationReported$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$markMigrationReported$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:7:0x005e, B:9:0x0064, B:19:0x0058, B:6:0x003e), top: B:5:0x003e, inners: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        Throwable m14743b;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12898v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12897i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12899w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12899w;
            this.f12898v = coroutineScope;
            this.f12895d = mutex;
            this.f12896e = workOsSessionStore2;
            this.f12897i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12896e;
            mutex2 = (Mutex) this.f12895d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences.edit().putBoolean("migration_reported_v1", true).commit());
            } finally {
                m14743b = Result.m14743b(m14747a);
                if (m14743b != null) {
                }
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos reported-marker write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
            }
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$markSignedOutDeliberately$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$markSignedOutDeliberately$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$markSignedOutDeliberately$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    Object f12900d;

    /* renamed from: e */
    Object f12901e;

    /* renamed from: i */
    int f12902i;

    /* renamed from: v */
    private /* synthetic */ Object f12903v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12904w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$markSignedOutDeliberately$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$markSignedOutDeliberately$2> nv0Var) {
        super(2, nv0Var);
        this.f12904w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$markSignedOutDeliberately$2 workOsSessionStore$markSignedOutDeliberately$2 = new WorkOsSessionStore$markSignedOutDeliberately$2(this.f12904w, nv0Var);
        workOsSessionStore$markSignedOutDeliberately$2.f12903v = obj;
        return workOsSessionStore$markSignedOutDeliberately$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$markSignedOutDeliberately$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:7:0x005e, B:9:0x0064, B:19:0x0058, B:6:0x003e), top: B:5:0x003e, inners: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        Throwable m14743b;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12903v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12902i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12904w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12904w;
            this.f12903v = coroutineScope;
            this.f12900d = mutex;
            this.f12901e = workOsSessionStore2;
            this.f12902i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12901e;
            mutex2 = (Mutex) this.f12900d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences.edit().putBoolean("signed_out_deliberately_v1", true).commit());
            } finally {
                m14743b = Result.m14743b(m14747a);
                if (m14743b != null) {
                }
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos signed-out marker write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
            }
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$migrationReported$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$migrationReported$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$migrationReported$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    Object f12905d;

    /* renamed from: e */
    Object f12906e;

    /* renamed from: i */
    int f12907i;

    /* renamed from: v */
    private /* synthetic */ Object f12908v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12909w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$migrationReported$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$migrationReported$2> nv0Var) {
        super(2, nv0Var);
        this.f12909w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$migrationReported$2 workOsSessionStore$migrationReported$2 = new WorkOsSessionStore$migrationReported$2(this.f12909w, nv0Var);
        workOsSessionStore$migrationReported$2.f12908v = obj;
        return workOsSessionStore$migrationReported$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$migrationReported$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12908v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12907i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12909w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12909w;
            this.f12908v = coroutineScope;
            this.f12905d = mutex;
            this.f12906e = workOsSessionStore2;
            this.f12907i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12906e;
            mutex2 = (Mutex) this.f12905d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            u55 u55Var = Result.f27295e;
            sharedPreferences = workOsSessionStore.prefs;
            m14747a = Boolean.valueOf(sharedPreferences.getBoolean("migration_reported_v1", false));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        } finally {
        }
        Object obj2 = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj2;
        }
        return (Boolean) m14747a;
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$read$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.kw6;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkw6;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkw6;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$read$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$read$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super kw6>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12910A;

    /* renamed from: B */
    final /* synthetic */ boolean f12911B;

    /* renamed from: d */
    Object f12912d;

    /* renamed from: e */
    Object f12913e;

    /* renamed from: i */
    boolean f12914i;

    /* renamed from: v */
    int f12915v;

    /* renamed from: w */
    private /* synthetic */ Object f12916w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$read$2(WorkOsSessionStore workOsSessionStore, boolean z, nv0<? super WorkOsSessionStore$read$2> nv0Var) {
        super(2, nv0Var);
        this.f12910A = workOsSessionStore;
        this.f12911B = z;
    }

    /* renamed from: f */
    private static final void m5802f(boolean z, String str) {
        Map map;
        if (z) {
            AuthStorageTelemetry authStorageTelemetry = AuthStorageTelemetry.INSTANCE;
            AuthStorageTelemetry.Event event = AuthStorageTelemetry.Event.SESSION_RESTORE;
            map = WorkOsSessionStore.f12867v;
            AuthStorageTelemetry.emit$default(authStorageTelemetry, event, str, null, map, 4, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$read$2 workOsSessionStore$read$2 = new WorkOsSessionStore$read$2(this.f12910A, this.f12911B, nv0Var);
        workOsSessionStore$read$2.f12916w = obj;
        return workOsSessionStore$read$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super kw6> nv0Var) {
        return ((WorkOsSessionStore$read$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WorkOsSessionStore workOsSessionStore;
        Mutex mutex2;
        boolean z;
        Object m14747a;
        ne5 ne5Var;
        kw6 m5777q;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12916w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12915v;
        boolean z2 = true;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12910A.mutex;
            workOsSessionStore = this.f12910A;
            boolean z3 = this.f12911B;
            this.f12916w = coroutineScope;
            this.f12912d = mutex;
            this.f12913e = workOsSessionStore;
            this.f12914i = z3;
            this.f12915v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            z = z3;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.f12914i;
            workOsSessionStore = (WorkOsSessionStore) this.f12913e;
            mutex2 = (Mutex) this.f12912d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = sharedPreferences.getString("session_v1", null);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos session read failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
            } else {
                z2 = false;
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            String str = (String) m14747a;
            if (str == null) {
                m5802f(z, z2 ? AuthStorageTelemetry.Outcome.READ_FAILED : AuthStorageTelemetry.Outcome.ABSENT);
            } else {
                ne5Var = workOsSessionStore.cipher;
                String mo16922b = ne5Var.mo16922b(str);
                if (mo16922b != null) {
                    m5777q = workOsSessionStore.m5777q(mo16922b);
                    m5802f(z, m5777q == null ? AuthStorageTelemetry.Outcome.DECODE_FAILED : "restored");
                    if (m5777q == null) {
                        workOsSessionStore.m5776n();
                    }
                    mutex2.mo15605p(null);
                    return m5777q;
                }
                m5802f(z, AuthStorageTelemetry.Outcome.DECRYPT_FAILED);
            }
            m5777q = null;
            mutex2.mo15605p(null);
            return m5777q;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$readProfile$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.jv5;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Ljv5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljv5;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$readProfile$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$readProfile$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super jv5>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12917A;

    /* renamed from: B */
    final /* synthetic */ String f12918B;

    /* renamed from: d */
    Object f12919d;

    /* renamed from: e */
    Object f12920e;

    /* renamed from: i */
    Object f12921i;

    /* renamed from: v */
    int f12922v;

    /* renamed from: w */
    private /* synthetic */ Object f12923w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$readProfile$2(WorkOsSessionStore workOsSessionStore, String str, nv0<? super WorkOsSessionStore$readProfile$2> nv0Var) {
        super(2, nv0Var);
        this.f12917A = workOsSessionStore;
        this.f12918B = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$readProfile$2 workOsSessionStore$readProfile$2 = new WorkOsSessionStore$readProfile$2(this.f12917A, this.f12918B, nv0Var);
        workOsSessionStore$readProfile$2.f12923w = obj;
        return workOsSessionStore$readProfile$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super jv5> nv0Var) {
        return ((WorkOsSessionStore$readProfile$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.m14858c(r8.m14413n(), r2) != false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063 A[Catch: all -> 0x0072, TryCatch #2 {all -> 0x0072, blocks: (B:7:0x0058, B:10:0x005d, B:16:0x0063, B:18:0x006d, B:20:0x0077, B:25:0x0092, B:26:0x0098, B:31:0x0052, B:22:0x0081, B:6:0x0046), top: B:5:0x0046, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WorkOsSessionStore workOsSessionStore;
        Mutex mutex2;
        String str;
        Object m14747a;
        String str2;
        ne5 ne5Var;
        jv5 m5778r;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12923w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12922v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12917A.mutex;
            workOsSessionStore = this.f12917A;
            String str3 = this.f12918B;
            this.f12923w = coroutineScope;
            this.f12919d = mutex;
            this.f12920e = workOsSessionStore;
            this.f12921i = str3;
            this.f12922v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            str = str3;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) this.f12921i;
            workOsSessionStore = (WorkOsSessionStore) this.f12920e;
            mutex2 = (Mutex) this.f12919d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences2 = workOsSessionStore.prefs;
                m14747a = sharedPreferences2.getString("profile_v1", null);
            } finally {
                if (m14747a instanceof Result.Failure) {
                }
                str2 = (String) m14747a;
                if (str2 != null) {
                }
                m5778r = null;
                mutex2.mo15605p(null);
                return m5778r;
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            str2 = (String) m14747a;
            if (str2 != null) {
                ne5Var = workOsSessionStore.cipher;
                String mo16922b = ne5Var.mo16922b(str2);
                m5778r = mo16922b != null ? workOsSessionStore.m5778r(mo16922b) : null;
                if (m5778r == null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos stored profile unreadable; dropping it", (Throwable) null, 4, (Object) null);
                    try {
                        sharedPreferences = workOsSessionStore.prefs;
                        sharedPreferences.edit().remove("profile_v1").commit();
                    } catch (Throwable th) {
                        u55 u55Var2 = Result.f27295e;
                        AbstractC3244b.m14747a(th);
                    }
                }
            }
            m5778r = null;
            mutex2.mo15605p(null);
            return m5778r;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$setActiveProvider$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$setActiveProvider$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$setActiveProvider$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12924A;

    /* renamed from: B */
    final /* synthetic */ TokenProvider f12925B;

    /* renamed from: d */
    Object f12926d;

    /* renamed from: e */
    Object f12927e;

    /* renamed from: i */
    Object f12928i;

    /* renamed from: v */
    int f12929v;

    /* renamed from: w */
    private /* synthetic */ Object f12930w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$setActiveProvider$2(WorkOsSessionStore workOsSessionStore, TokenProvider tokenProvider, nv0<? super WorkOsSessionStore$setActiveProvider$2> nv0Var) {
        super(2, nv0Var);
        this.f12924A = workOsSessionStore;
        this.f12925B = tokenProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$setActiveProvider$2 workOsSessionStore$setActiveProvider$2 = new WorkOsSessionStore$setActiveProvider$2(this.f12924A, this.f12925B, nv0Var);
        workOsSessionStore$setActiveProvider$2.f12930w = obj;
        return workOsSessionStore$setActiveProvider$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$setActiveProvider$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0070 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:7:0x006a, B:9:0x0070, B:10:0x0094, B:13:0x009b, B:24:0x0064, B:6:0x0046), top: B:5:0x0046, inners: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WorkOsSessionStore workOsSessionStore;
        Mutex mutex2;
        TokenProvider tokenProvider;
        Object m14747a;
        Throwable m14743b;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12930w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12929v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12924A.mutex;
            workOsSessionStore = this.f12924A;
            TokenProvider tokenProvider2 = this.f12925B;
            this.f12930w = coroutineScope;
            this.f12926d = mutex;
            this.f12927e = workOsSessionStore;
            this.f12928i = tokenProvider2;
            this.f12929v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            tokenProvider = tokenProvider2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tokenProvider = (TokenProvider) this.f12928i;
            workOsSessionStore = (WorkOsSessionStore) this.f12927e;
            mutex2 = (Mutex) this.f12926d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences.edit().putString("active_provider", tokenProvider.getCom.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt.JSON_NAME_KEY java.lang.String()).commit());
            } finally {
                m14743b = Result.m14743b(m14747a);
                if (m14743b != null) {
                }
                Boolean bool = Boolean.FALSE;
                if (m14747a instanceof Result.Failure) {
                }
                Boolean bool2 = (Boolean) m14747a;
                mutex2.mo15605p(null);
                return bool2;
            }
            m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos provider write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
            }
            Boolean bool3 = Boolean.FALSE;
            if (m14747a instanceof Result.Failure) {
                m14747a = bool3;
            }
            Boolean bool22 = (Boolean) m14747a;
            mutex2.mo15605p(null);
            return bool22;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$setClientRejectionRun$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.hj0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$setClientRejectionRun$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$setClientRejectionRun$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12931A;

    /* renamed from: B */
    final /* synthetic */ hj0 f12932B;

    /* renamed from: d */
    Object f12933d;

    /* renamed from: e */
    Object f12934e;

    /* renamed from: i */
    Object f12935i;

    /* renamed from: v */
    int f12936v;

    /* renamed from: w */
    private /* synthetic */ Object f12937w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$setClientRejectionRun$2(WorkOsSessionStore workOsSessionStore, hj0 hj0Var, nv0<? super WorkOsSessionStore$setClientRejectionRun$2> nv0Var) {
        super(2, nv0Var);
        this.f12931A = workOsSessionStore;
        this.f12932B = hj0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$setClientRejectionRun$2 workOsSessionStore$setClientRejectionRun$2 = new WorkOsSessionStore$setClientRejectionRun$2(this.f12931A, this.f12932B, nv0Var);
        workOsSessionStore$setClientRejectionRun$2.f12937w = obj;
        return workOsSessionStore$setClientRejectionRun$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$setClientRejectionRun$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        hj0 hj0Var;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12937w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12936v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12931A.mutex;
            hj0Var = this.f12932B;
            WorkOsSessionStore workOsSessionStore2 = this.f12931A;
            this.f12937w = coroutineScope;
            this.f12933d = mutex;
            this.f12934e = hj0Var;
            this.f12935i = workOsSessionStore2;
            this.f12936v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12935i;
            hj0Var = (hj0) this.f12934e;
            mutex2 = (Mutex) this.f12933d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            String m14762S = CollectionsKt.m14762S(C3246b.m14801j(new Integer(hj0Var.m12282j()), new Integer(hj0Var.m12279g()), new Long(hj0Var.m12280h()), new Long(hj0Var.m12281i())), "|", null, null, null, 62);
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences.edit().putString("client_rejections_v1", m14762S).commit());
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos rejection-run write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
            }
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$setSignInAdmitted$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$setSignInAdmitted$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$setSignInAdmitted$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12938A;

    /* renamed from: B */
    final /* synthetic */ boolean f12939B;

    /* renamed from: d */
    Object f12940d;

    /* renamed from: e */
    Object f12941e;

    /* renamed from: i */
    boolean f12942i;

    /* renamed from: v */
    int f12943v;

    /* renamed from: w */
    private /* synthetic */ Object f12944w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$setSignInAdmitted$2(WorkOsSessionStore workOsSessionStore, boolean z, nv0<? super WorkOsSessionStore$setSignInAdmitted$2> nv0Var) {
        super(2, nv0Var);
        this.f12938A = workOsSessionStore;
        this.f12939B = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$setSignInAdmitted$2 workOsSessionStore$setSignInAdmitted$2 = new WorkOsSessionStore$setSignInAdmitted$2(this.f12938A, this.f12939B, nv0Var);
        workOsSessionStore$setSignInAdmitted$2.f12944w = obj;
        return workOsSessionStore$setSignInAdmitted$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WorkOsSessionStore$setSignInAdmitted$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        boolean z;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        Object obj2;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12944w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12943v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12938A.mutex;
            boolean z2 = this.f12939B;
            WorkOsSessionStore workOsSessionStore2 = this.f12938A;
            this.f12944w = coroutineScope;
            this.f12940d = mutex;
            this.f12941e = workOsSessionStore2;
            this.f12942i = z2;
            this.f12943v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            z = z2;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.f12942i;
            workOsSessionStore = (WorkOsSessionStore) this.f12941e;
            mutex2 = (Mutex) this.f12940d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences2 = workOsSessionStore.prefs;
                m14747a = Boolean.valueOf(sharedPreferences2.getBoolean("sign_in_admitted_v1", false));
            } finally {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
                Object obj3 = Boolean.FALSE;
                if (m14747a instanceof Result.Failure) {
                }
                if (((Boolean) m14747a).booleanValue() != z) {
                }
                mutex2.mo15605p(null);
                return Unit.f27308a;
            }
            Object obj32 = Boolean.FALSE;
            if (m14747a instanceof Result.Failure) {
                m14747a = obj32;
            }
            if (((Boolean) m14747a).booleanValue() != z) {
                try {
                    sharedPreferences = workOsSessionStore.prefs;
                    obj2 = Boolean.valueOf(sharedPreferences.edit().putBoolean("sign_in_admitted_v1", z).commit());
                } catch (Throwable th) {
                }
                Throwable m14743b = Result.m14743b(obj2);
                if (m14743b != null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos sign-in admission write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                }
            }
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$signInAdmitted$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$signInAdmitted$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$signInAdmitted$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    Object f12945d;

    /* renamed from: e */
    Object f12946e;

    /* renamed from: i */
    int f12947i;

    /* renamed from: v */
    private /* synthetic */ Object f12948v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12949w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$signInAdmitted$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$signInAdmitted$2> nv0Var) {
        super(2, nv0Var);
        this.f12949w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$signInAdmitted$2 workOsSessionStore$signInAdmitted$2 = new WorkOsSessionStore$signInAdmitted$2(this.f12949w, nv0Var);
        workOsSessionStore$signInAdmitted$2.f12948v = obj;
        return workOsSessionStore$signInAdmitted$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$signInAdmitted$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12948v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12947i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12949w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12949w;
            this.f12948v = coroutineScope;
            this.f12945d = mutex;
            this.f12946e = workOsSessionStore2;
            this.f12947i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12946e;
            mutex2 = (Mutex) this.f12945d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            u55 u55Var = Result.f27295e;
            sharedPreferences = workOsSessionStore.prefs;
            m14747a = Boolean.valueOf(sharedPreferences.getBoolean("sign_in_admitted_v1", false));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        } finally {
        }
        Object obj2 = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj2;
        }
        return (Boolean) m14747a;
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$signedOutDeliberately$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$signedOutDeliberately$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$signedOutDeliberately$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    Object f12950d;

    /* renamed from: e */
    Object f12951e;

    /* renamed from: i */
    int f12952i;

    /* renamed from: v */
    private /* synthetic */ Object f12953v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionStore f12954w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$signedOutDeliberately$2(WorkOsSessionStore workOsSessionStore, nv0<? super WorkOsSessionStore$signedOutDeliberately$2> nv0Var) {
        super(2, nv0Var);
        this.f12954w = workOsSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$signedOutDeliberately$2 workOsSessionStore$signedOutDeliberately$2 = new WorkOsSessionStore$signedOutDeliberately$2(this.f12954w, nv0Var);
        workOsSessionStore$signedOutDeliberately$2.f12953v = obj;
        return workOsSessionStore$signedOutDeliberately$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$signedOutDeliberately$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        WorkOsSessionStore workOsSessionStore;
        Object m14747a;
        SharedPreferences sharedPreferences;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12953v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12952i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12954w.mutex;
            WorkOsSessionStore workOsSessionStore2 = this.f12954w;
            this.f12953v = coroutineScope;
            this.f12950d = mutex;
            this.f12951e = workOsSessionStore2;
            this.f12952i = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            workOsSessionStore = workOsSessionStore2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            workOsSessionStore = (WorkOsSessionStore) this.f12951e;
            mutex2 = (Mutex) this.f12950d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            u55 u55Var = Result.f27295e;
            sharedPreferences = workOsSessionStore.prefs;
            m14747a = Boolean.valueOf(sharedPreferences.getBoolean("signed_out_deliberately_v1", false));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        } finally {
        }
        Object obj2 = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj2;
        }
        return (Boolean) m14747a;
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$write$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.kw6;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$write$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$write$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12955A;

    /* renamed from: B */
    final /* synthetic */ kw6 f12956B;

    /* renamed from: d */
    Object f12957d;

    /* renamed from: e */
    Object f12958e;

    /* renamed from: i */
    Object f12959i;

    /* renamed from: v */
    int f12960v;

    /* renamed from: w */
    private /* synthetic */ Object f12961w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$write$2(WorkOsSessionStore workOsSessionStore, kw6 kw6Var, nv0<? super WorkOsSessionStore$write$2> nv0Var) {
        super(2, nv0Var);
        this.f12955A = workOsSessionStore;
        this.f12956B = kw6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$write$2 workOsSessionStore$write$2 = new WorkOsSessionStore$write$2(this.f12955A, this.f12956B, nv0Var);
        workOsSessionStore$write$2.f12961w = obj;
        return workOsSessionStore$write$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$write$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        if (r15 != false) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WorkOsSessionStore workOsSessionStore;
        Mutex mutex2;
        kw6 kw6Var;
        ne5 ne5Var;
        String m5781u;
        Object m14747a;
        Map map;
        SharedPreferences sharedPreferences;
        Map map2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12961w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12960v;
        boolean z = true;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12955A.mutex;
            workOsSessionStore = this.f12955A;
            kw6 kw6Var2 = this.f12956B;
            this.f12961w = coroutineScope;
            this.f12957d = mutex;
            this.f12958e = workOsSessionStore;
            this.f12959i = kw6Var2;
            this.f12960v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            kw6Var = kw6Var2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kw6Var = (kw6) this.f12959i;
            workOsSessionStore = (WorkOsSessionStore) this.f12958e;
            mutex2 = (Mutex) this.f12957d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            ne5Var = workOsSessionStore.cipher;
            m5781u = workOsSessionStore.m5781u(kw6Var);
            String mo16921a = ne5Var.mo16921a(m5781u);
            if (mo16921a == null) {
                AuthStorageTelemetry authStorageTelemetry = AuthStorageTelemetry.INSTANCE;
                AuthStorageTelemetry.Event event = AuthStorageTelemetry.Event.SESSION_WRITE;
                map2 = WorkOsSessionStore.f12867v;
                AuthStorageTelemetry.emit$default(authStorageTelemetry, event, AuthStorageTelemetry.Outcome.ENCRYPT_FAILED, null, map2, 4, null);
            } else {
                try {
                    u55 u55Var = Result.f27295e;
                    sharedPreferences = workOsSessionStore.prefs;
                    SharedPreferences.Editor putString = sharedPreferences.edit().putString("session_v1", mo16921a);
                    if (kw6Var.m15747i() != null) {
                        putString.remove("signed_out_deliberately_v1").remove("client_rejections_v1");
                    }
                    m14747a = Boolean.valueOf(putString.commit());
                } catch (Throwable th) {
                    u55 u55Var2 = Result.f27295e;
                    m14747a = AbstractC3244b.m14747a(th);
                }
                Throwable m14743b = Result.m14743b(m14747a);
                if (m14743b != null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos session write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                }
                Boolean bool = Boolean.FALSE;
                if (m14747a instanceof Result.Failure) {
                    m14747a = bool;
                }
                boolean booleanValue = ((Boolean) m14747a).booleanValue();
                AuthStorageTelemetry authStorageTelemetry2 = AuthStorageTelemetry.INSTANCE;
                AuthStorageTelemetry.Event event2 = AuthStorageTelemetry.Event.SESSION_WRITE;
                String str = booleanValue ? AuthStorageTelemetry.Outcome.STORED : AuthStorageTelemetry.Outcome.WRITE_FAILED;
                map = WorkOsSessionStore.f12867v;
                AuthStorageTelemetry.emit$default(authStorageTelemetry2, event2, str, null, map, 4, null);
            }
            z = false;
            Boolean valueOf = Boolean.valueOf(z);
            mutex2.mo15605p(null);
            return valueOf;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore$writeProfileIfOwner$2.java =====
package com.wispr.data.auth;

import android.content.SharedPreferences;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.jv5;
import p000.kw6;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.auth.WorkOsSessionStore$writeProfileIfOwner$2", m19201f = "WorkOsSessionStore.kt", m19202l = {459}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore$writeProfileIfOwner$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {

    /* renamed from: A */
    final /* synthetic */ WorkOsSessionStore f12962A;

    /* renamed from: B */
    final /* synthetic */ jv5 f12963B;

    /* renamed from: d */
    Object f12964d;

    /* renamed from: e */
    Object f12965e;

    /* renamed from: i */
    Object f12966i;

    /* renamed from: v */
    int f12967v;

    /* renamed from: w */
    private /* synthetic */ Object f12968w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore$writeProfileIfOwner$2(WorkOsSessionStore workOsSessionStore, jv5 jv5Var, nv0<? super WorkOsSessionStore$writeProfileIfOwner$2> nv0Var) {
        super(2, nv0Var);
        this.f12962A = workOsSessionStore;
        this.f12963B = jv5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionStore$writeProfileIfOwner$2 workOsSessionStore$writeProfileIfOwner$2 = new WorkOsSessionStore$writeProfileIfOwner$2(this.f12962A, this.f12963B, nv0Var);
        workOsSessionStore$writeProfileIfOwner$2.f12968w = obj;
        return workOsSessionStore$writeProfileIfOwner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((WorkOsSessionStore$writeProfileIfOwner$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        r8 = r3.m5777q(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[Catch: all -> 0x007b, TryCatch #2 {all -> 0x007b, blocks: (B:7:0x005a, B:10:0x005f, B:13:0x00eb, B:18:0x0066, B:20:0x0070, B:22:0x0076, B:23:0x007f, B:26:0x008a, B:30:0x00b7, B:32:0x00bd, B:33:0x00de, B:36:0x00e5, B:39:0x00b1, B:43:0x0054, B:29:0x0099, B:6:0x0046), top: B:5:0x0046, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        WorkOsSessionStore workOsSessionStore;
        Mutex mutex2;
        jv5 jv5Var;
        Object m14747a;
        String str;
        ne5 ne5Var;
        ne5 ne5Var2;
        String m5782v;
        Object obj2;
        SharedPreferences sharedPreferences;
        kw6 m5777q;
        SharedPreferences sharedPreferences2;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12968w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12967v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.f12962A.mutex;
            workOsSessionStore = this.f12962A;
            jv5 jv5Var2 = this.f12963B;
            this.f12968w = coroutineScope;
            this.f12964d = mutex;
            this.f12965e = workOsSessionStore;
            this.f12966i = jv5Var2;
            this.f12967v = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            jv5Var = jv5Var2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jv5Var = (jv5) this.f12966i;
            workOsSessionStore = (WorkOsSessionStore) this.f12965e;
            mutex2 = (Mutex) this.f12964d;
            AbstractC3244b.m14748b(obj);
        }
        try {
            try {
                u55 u55Var = Result.f27295e;
                sharedPreferences2 = workOsSessionStore.prefs;
                m14747a = sharedPreferences2.getString("session_v1", null);
            } finally {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
                if (m14747a instanceof Result.Failure) {
                }
                str = (String) m14747a;
                boolean z = false;
                if (str == null) {
                }
                Boolean valueOf = Boolean.valueOf(z);
                mutex2.mo15605p(null);
                return valueOf;
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            str = (String) m14747a;
            boolean z2 = false;
            if (str == null) {
                ne5Var = workOsSessionStore.cipher;
                String mo16922b = ne5Var.mo16922b(str);
                String m15748j = (mo16922b == null || m5777q == null) ? null : m5777q.m15748j();
                if (Intrinsics.m14858c(m15748j, jv5Var.m14413n())) {
                    ne5Var2 = workOsSessionStore.cipher;
                    m5782v = workOsSessionStore.m5782v(jv5Var);
                    String mo16921a = ne5Var2.mo16921a(m5782v);
                    if (mo16921a != null) {
                        try {
                            sharedPreferences = workOsSessionStore.prefs;
                            obj2 = Boolean.valueOf(sharedPreferences.edit().putString("profile_v1", mo16921a).commit());
                        } catch (Throwable th) {
                        }
                        Throwable m14743b = Result.m14743b(obj2);
                        if (m14743b != null) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#workos profile write failed (" + m14743b.getClass().getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                        }
                        Boolean bool = Boolean.FALSE;
                        if (obj2 instanceof Result.Failure) {
                            obj2 = bool;
                        }
                        z2 = ((Boolean) obj2).booleanValue();
                    }
                }
            }
            Boolean valueOf2 = Boolean.valueOf(z2);
            mutex2.mo15605p(null);
            return valueOf2;
        } catch (Throwable th2) {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/data/auth/WorkOsSessionStore.java =====
package com.wispr.data.auth;

import android.content.Context;
import android.content.SharedPreferences;
import com.wispr.auth.workos.TokenProvider;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.AuthStorageTelemetry;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.AbstractC3362b;
import kotlinx.serialization.json.AbstractC3364d;
import kotlinx.serialization.json.C3363c;
import kotlinx.serialization.json.JsonNull;
import p000.bz0;
import p000.hj0;
import p000.jv5;
import p000.kw6;
import p000.ne5;
import p000.nv0;
import p000.u55;
import p000.um3;
import p000.v27;
import p000.vv2;
import p000.xu2;
import p000.y13;

@Metadata(m14735d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001CB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0017\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0011J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fH\u0086@¢\u0006\u0004\b \u0010\u0011J\u0010\u0010!\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b!\u0010\u0011J\u0010\u0010\"\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010$\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b$\u0010\u0011J\u0010\u0010%\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b%\u0010\u0011J\u0010\u0010&\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b&\u0010\u0011J\u0018\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b(\u0010\u000fJ\u0012\u0010*\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0004\b*\u0010\u0011J\u0018\u0010,\u001a\u00020\u00152\u0006\u0010+\u001a\u00020)H\u0086@¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001fH\u0086@¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0004\u0018\u00010)2\u0006\u00103\u001a\u00020\u0017H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u0004\u0018\u00010\r2\u0006\u00103\u001a\u00020\u0017H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u0004\u0018\u00010\u00192\u0006\u00103\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010=J)\u0010A\u001a\u0004\u0018\u00010\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00170>2\b\u0010@\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006L"}, m14736d2 = {"Lcom/wispr/data/auth/WorkOsSessionStore;", "", "Landroid/content/SharedPreferences;", "prefs", "Lne5;", "cipher", "<init>", "(Landroid/content/SharedPreferences;Lne5;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "", "reportRestore", "Lkw6;", "A", "(ZLnv0;)Ljava/lang/Object;", "w", "(Lnv0;)Ljava/lang/Object;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "I", "(Lkw6;Lnv0;)Ljava/lang/Object;", "", "m", "", "ownerUserId", "Ljv5;", "C", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "profile", "J", "(Ljv5;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/workos/TokenProvider;", "k", "z", "x", "H", "y", "o", "G", "admitted", "F", "Lhj0;", "p", "run", "E", "(Lhj0;Lnv0;)Ljava/lang/Object;", "provider", "D", "(Lcom/wispr/auth/workos/TokenProvider;Lnv0;)Ljava/lang/Object;", "n", "()V", "raw", "t", "(Ljava/lang/String;)Lhj0;", "u", "(Lkw6;)Ljava/lang/String;", "q", "(Ljava/lang/String;)Lkw6;", "v", "(Ljv5;)Ljava/lang/String;", "r", "(Ljava/lang/String;)Ljv5;", "", "parts", "refreshToken", "l", "(Ljava/util/List;Ljava/lang/String;)Lkw6;", "a", "Landroid/content/SharedPreferences;", "b", "Lne5;", "Lkotlinx/coroutines/sync/Mutex;", "c", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsSessionStore {

    /* renamed from: e */
    private static final String f12850e = "wispr_workos_session_key";

    /* renamed from: f */
    private static final String f12851f = "session_v1";

    /* renamed from: g */
    private static final String f12852g = "active_provider";

    /* renamed from: h */
    private static final String f12853h = "migration_reported_v1";

    /* renamed from: i */
    private static final String f12854i = "signed_out_deliberately_v1";

    /* renamed from: j */
    private static final String f12855j = "profile_v1";

    /* renamed from: k */
    private static final String f12856k = "sign_in_admitted_v1";

    /* renamed from: l */
    private static final String f12857l = "client_rejections_v1";

    /* renamed from: m */
    private static final String f12858m = "owner";

    /* renamed from: n */
    private static final String f12859n = "email";

    /* renamed from: o */
    private static final String f12860o = "first_name";

    /* renamed from: p */
    private static final String f12861p = "last_name";

    /* renamed from: q */
    private static final String f12862q = "full_name";

    /* renamed from: r */
    private static final String f12863r = "avatar_url";

    /* renamed from: s */
    private static final String f12864s = "v2";

    /* renamed from: t */
    private static final String f12865t = "v3";

    /* renamed from: u */
    private static final String f12866u = "|";

    /* renamed from: a, reason: from kotlin metadata */
    private final SharedPreferences prefs;

    /* renamed from: b, reason: from kotlin metadata */
    private final ne5 cipher;

    /* renamed from: c, reason: from kotlin metadata */
    private final Mutex mutex;

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: v */
    private static final Map<String, Boolean> f12867v = um3.m19856b(new Pair(AuthStorageTelemetry.Flag.WORKOS_STORE, Boolean.TRUE));

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionStore(Context context) {
        this(INSTANCE.m5801b(context), new y13(f12850e, f12867v));
        context.getClass();
    }

    /* renamed from: B */
    public static /* synthetic */ Object m5764B(WorkOsSessionStore workOsSessionStore, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return workOsSessionStore.m5783A(z, nv0Var);
    }

    /* renamed from: l */
    private final kw6 m5775l(List<String> parts, String refreshToken) {
        Long m15188g0 = StringsKt.m15188g0(parts.get(3));
        if (m15188g0 != null) {
            long longValue = m15188g0.longValue();
            if (!StringsKt.m15169N(parts.get(1)) && !StringsKt.m15169N(parts.get(2))) {
                if (refreshToken == null || !StringsKt.m15169N(refreshToken)) {
                    return new kw6(parts.get(1), parts.get(2), longValue, refreshToken);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public final void m5776n() {
        Object m14747a;
        Object m14747a2;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(this.prefs.edit().remove(f12851f).remove(f12855j).remove(f12853h).remove(f12857l).putString(f12852g, TokenProvider.f12564i.getCom.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt.JSON_NAME_KEY java.lang.String()).commit());
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        boolean booleanValue = ((Boolean) m14747a).booleanValue();
        try {
            this.cipher.invalidate();
            m14747a2 = Unit.f27308a;
        } catch (Throwable th2) {
            u55 u55Var3 = Result.f27295e;
            m14747a2 = AbstractC3244b.m14747a(th2);
        }
        AuthStorageTelemetry.emit$default(AuthStorageTelemetry.INSTANCE, AuthStorageTelemetry.Event.SESSION_DELETE, booleanValue ? AuthStorageTelemetry.Outcome.DELETED : !(m14747a2 instanceof Result.Failure) ? AuthStorageTelemetry.Outcome.DELETE_FAILED_KEY_INVALIDATED : AuthStorageTelemetry.Outcome.INVALIDATE_FAILED, null, f12867v, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public final kw6 m5777q(String raw) {
        List<String> split$default;
        split$default = StringsKt__StringsKt.split$default(raw, new String[]{f12866u}, false, 5, 2, null);
        String str = split$default.get(0);
        if (Intrinsics.m14858c(str, f12864s)) {
            if (split$default.size() == 4) {
                return m5775l(split$default, null);
            }
        } else if (Intrinsics.m14858c(str, "v3") && split$default.size() == 5) {
            return m5775l(split$default, split$default.get(4));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jv5 m5778r(String raw) {
        Object m14747a;
        C3363c m20276h;
        String m5779s;
        String m5779s2;
        try {
            u55 u55Var = Result.f27295e;
            m20276h = vv2.m20276h(xu2.f42739d.m21028e(raw));
            m5779s = m5779s(m20276h, f12858m);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (m5779s != null) {
            String str = !StringsKt.m15169N(m5779s) ? m5779s : null;
            if (str != null && (m5779s2 = m5779s(m20276h, "email")) != null) {
                String str2 = !StringsKt.m15169N(m5779s2) ? m5779s2 : null;
                if (str2 != null) {
                    m14747a = new jv5(str, str2, m5779s(m20276h, f12860o), m5779s(m20276h, f12861p), m5779s(m20276h, f12862q), m5779s(m20276h, f12863r));
                    return (jv5) (m14747a instanceof Result.Failure ? null : m14747a);
                }
            }
        }
        m14747a = null;
        return (jv5) (m14747a instanceof Result.Failure ? null : m14747a);
    }

    /* renamed from: s */
    private static final String m5779s(C3363c c3363c, String str) {
        AbstractC3362b abstractC3362b = (AbstractC3362b) c3363c.get(str);
        if (abstractC3362b == null) {
            return null;
        }
        AbstractC3364d m20277i = vv2.m20277i(abstractC3362b);
        if (m20277i instanceof JsonNull) {
            return null;
        }
        return m20277i.mo10297a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final hj0 m5780t(String raw) {
        List split$default;
        Integer intOrNull;
        split$default = StringsKt__StringsKt.split$default(raw, new String[]{f12866u}, false, 0, 6, null);
        if (split$default.size() != 4 || (intOrNull = StringsKt.toIntOrNull((String) split$default.get(0))) == null) {
            return null;
        }
        int intValue = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) split$default.get(1));
        if (intOrNull2 == null) {
            return null;
        }
        int intValue2 = intOrNull2.intValue();
        Long m15188g0 = StringsKt.m15188g0((String) split$default.get(2));
        if (m15188g0 == null) {
            return null;
        }
        long longValue = m15188g0.longValue();
        Long m15188g02 = StringsKt.m15188g0((String) split$default.get(3));
        if (m15188g02 != null) {
            return new hj0(intValue, intValue2, longValue, m15188g02.longValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final String m5781u(kw6 session) {
        String m15747i = session.m15747i();
        return CollectionsKt.m14762S(m15747i == null ? C3246b.m14801j(f12864s, session.m15745g(), session.m15748j(), Long.valueOf(session.m15746h())) : C3246b.m14801j("v3", session.m15745g(), session.m15748j(), Long.valueOf(session.m15746h()), m15747i), f12866u, null, null, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final String m5782v(jv5 profile) {
        bz0 bz0Var = new bz0(1);
        v27.m19933M(bz0Var, f12858m, profile.m14413n());
        v27.m19933M(bz0Var, "email", profile.m14409j());
        String m14410k = profile.m14410k();
        if (m14410k != null) {
            v27.m19933M(bz0Var, f12860o, m14410k);
        }
        String m14412m = profile.m14412m();
        if (m14412m != null) {
            v27.m19933M(bz0Var, f12861p, m14412m);
        }
        String m14411l = profile.m14411l();
        if (m14411l != null) {
            v27.m19933M(bz0Var, f12862q, m14411l);
        }
        String m14408i = profile.m14408i();
        if (m14408i != null) {
            v27.m19933M(bz0Var, f12863r, m14408i);
        }
        return bz0Var.m2786a().toString();
    }

    /* renamed from: A */
    public final Object m5783A(boolean z, nv0<? super kw6> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$read$2(this, z, null), nv0Var);
    }

    /* renamed from: C */
    public final Object m5784C(String str, nv0<? super jv5> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$readProfile$2(this, str, null), nv0Var);
    }

    /* renamed from: D */
    public final Object m5785D(TokenProvider tokenProvider, nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$setActiveProvider$2(this, tokenProvider, null), nv0Var);
    }

    /* renamed from: E */
    public final Object m5786E(hj0 hj0Var, nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$setClientRejectionRun$2(this, hj0Var, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: F */
    public final Object m5787F(boolean z, nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$setSignInAdmitted$2(this, z, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: G */
    public final Object m5788G(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$signInAdmitted$2(this, null), nv0Var);
    }

    /* renamed from: H */
    public final Object m5789H(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$signedOutDeliberately$2(this, null), nv0Var);
    }

    /* renamed from: I */
    public final Object m5790I(kw6 kw6Var, nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$write$2(this, kw6Var, null), nv0Var);
    }

    /* renamed from: J */
    public final Object m5791J(jv5 jv5Var, nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$writeProfileIfOwner$2(this, jv5Var, null), nv0Var);
    }

    /* renamed from: k */
    public final Object m5792k(nv0<? super TokenProvider> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$activeProvider$2(this, null), nv0Var);
    }

    /* renamed from: m */
    public final Object m5793m(nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$clear$2(this, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: o */
    public final Object m5794o(nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$clearSignedOutDeliberately$2(this, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: p */
    public final Object m5795p(nv0<? super hj0> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$clientRejectionRun$2(this, null), nv0Var);
    }

    /* renamed from: w */
    public final Object m5796w(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$hasRecord$2(this, null), nv0Var);
    }

    /* renamed from: x */
    public final Object m5797x(nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$markMigrationReported$2(this, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: y */
    public final Object m5798y(nv0<? super Unit> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$markSignedOutDeliberately$2(this, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    /* renamed from: z */
    public final Object m5799z(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new WorkOsSessionStore$migrationReported$2(this, null), nv0Var);
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m14736d2 = {"Lcom/wispr/data/auth/WorkOsSessionStore$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "b", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "KEY_ALIAS", "Ljava/lang/String;", "KEY_SESSION", "KEY_PROVIDER", "KEY_REPORTED", "KEY_SIGNED_OUT_DELIBERATELY", "KEY_PROFILE", "KEY_SIGN_IN_ADMITTED", "KEY_CLIENT_REJECTIONS", "PROFILE_OWNER", "PROFILE_EMAIL", "PROFILE_FIRST", "PROFILE_LAST", "PROFILE_FULL", "PROFILE_AVATAR", "RECORD_VERSION_V2", "RECORD_VERSION_V3", "SEPARATOR", "", "", "STORE", "Ljava/util/Map;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.data.auth.WorkOsSessionStore$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final SharedPreferences m5801b(Context context) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PreferenceKeys.WORKOS_SESSION_PREFS_NAME, 0);
            sharedPreferences.getClass();
            return sharedPreferences;
        }

        private Companion() {
        }
    }

    public WorkOsSessionStore(SharedPreferences sharedPreferences, ne5 ne5Var) {
        sharedPreferences.getClass();
        ne5Var.getClass();
        this.prefs = sharedPreferences;
        this.cipher = ne5Var;
        this.mutex = new MutexImpl();
    }
}
