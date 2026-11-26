
// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager$delete$2.java =====
package com.wispr.supabase;

import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.supabase.EncryptedSupabaseSessionManager$delete$2", m19201f = "EncryptedSupabaseSessionManager.kt", m19202l = {342}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager$delete$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ EncryptedSupabaseSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSupabaseSessionManager$delete$2(EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, nv0<? super EncryptedSupabaseSessionManager$delete$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = encryptedSupabaseSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        EncryptedSupabaseSessionManager$delete$2 encryptedSupabaseSessionManager$delete$2 = new EncryptedSupabaseSessionManager$delete$2(this.this$0, nv0Var);
        encryptedSupabaseSessionManager$delete$2.L$0 = obj;
        return encryptedSupabaseSessionManager$delete$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((EncryptedSupabaseSessionManager$delete$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Mutex mutex2;
        EncryptedSupabaseSessionManager encryptedSupabaseSessionManager;
        boolean clear;
        ne5 ne5Var;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.this$0.mutex;
            EncryptedSupabaseSessionManager encryptedSupabaseSessionManager2 = this.this$0;
            this.L$0 = coroutineScope;
            this.L$1 = mutex;
            this.L$2 = encryptedSupabaseSessionManager2;
            this.label = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            encryptedSupabaseSessionManager = encryptedSupabaseSessionManager2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            encryptedSupabaseSessionManager = (EncryptedSupabaseSessionManager) this.L$2;
            mutex2 = (Mutex) this.L$1;
            AbstractC3244b.m14748b(obj);
        }
        try {
            encryptedSupabaseSessionManager.handleLegacyOnce();
            clear = encryptedSupabaseSessionManager.clear();
            if (clear) {
                str = AuthStorageTelemetry.Outcome.DELETED;
            } else {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#auth: session delete failed; invalidating the key instead", (Throwable) null, 4, (Object) null);
                ne5Var = encryptedSupabaseSessionManager.cipher;
                ne5Var.invalidate();
                str = AuthStorageTelemetry.Outcome.DELETE_FAILED_KEY_INVALIDATED;
            }
            AuthStorageTelemetry.emit$default(AuthStorageTelemetry.INSTANCE, AuthStorageTelemetry.Event.SESSION_DELETE, str, null, null, 12, null);
            Boolean valueOf = Boolean.valueOf(clear);
            mutex2.mo15605p(null);
            return valueOf;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager$deleteSession$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.EncryptedSupabaseSessionManager", m19201f = "EncryptedSupabaseSessionManager.kt", m19202l = {136}, m19203m = "deleteSession", m19204v = 2)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager$deleteSession$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncryptedSupabaseSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSupabaseSessionManager$deleteSession$1(EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, nv0<? super EncryptedSupabaseSessionManager$deleteSession$1> nv0Var) {
        super(nv0Var);
        this.this$0 = encryptedSupabaseSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteSession(this);
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager$load$2.java =====
package com.wispr.supabase;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.xk6;
import p000.xu2;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.supabase.EncryptedSupabaseSessionManager$load$2", m19201f = "EncryptedSupabaseSessionManager.kt", m19202l = {342}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager$load$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super EncryptedSupabaseSessionManager.StoredSession>, Object> {
    final /* synthetic */ boolean $reportRestore;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ EncryptedSupabaseSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSupabaseSessionManager$load$2(EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, boolean z, nv0<? super EncryptedSupabaseSessionManager$load$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = encryptedSupabaseSessionManager;
        this.$reportRestore = z;
    }

    private static final Unit invokeSuspend$lambda$0$0(boolean z, EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, boolean z2, String str) {
        if (z) {
            encryptedSupabaseSessionManager.emitRestore(str, z2);
        }
        return Unit.f27308a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        EncryptedSupabaseSessionManager$load$2 encryptedSupabaseSessionManager$load$2 = new EncryptedSupabaseSessionManager$load$2(this.this$0, this.$reportRestore, nv0Var);
        encryptedSupabaseSessionManager$load$2.L$0 = obj;
        return encryptedSupabaseSessionManager$load$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super EncryptedSupabaseSessionManager.StoredSession> nv0Var) {
        return ((EncryptedSupabaseSessionManager$load$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        EncryptedSupabaseSessionManager encryptedSupabaseSessionManager;
        Mutex mutex2;
        boolean z;
        boolean cameFromLegacy;
        EncryptedSupabaseSessionManager.Stored read;
        Object obj2;
        ne5 ne5Var;
        xk6 xk6Var;
        xu2 xu2Var;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.this$0.mutex;
            encryptedSupabaseSessionManager = this.this$0;
            boolean z2 = this.$reportRestore;
            this.L$0 = coroutineScope;
            this.L$1 = mutex;
            this.L$2 = encryptedSupabaseSessionManager;
            this.Z$0 = z2;
            this.label = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            z = z2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.Z$0;
            encryptedSupabaseSessionManager = (EncryptedSupabaseSessionManager) this.L$2;
            mutex2 = (Mutex) this.L$1;
            AbstractC3244b.m14748b(obj);
        }
        try {
            encryptedSupabaseSessionManager.handleLegacyOnce();
            cameFromLegacy = encryptedSupabaseSessionManager.cameFromLegacy();
            read = encryptedSupabaseSessionManager.read();
            if (read instanceof EncryptedSupabaseSessionManager.Stored.Present) {
                String payload = ((EncryptedSupabaseSessionManager.Stored.Present) read).getPayload();
                ne5Var = encryptedSupabaseSessionManager.cipher;
                String mo16922b = ne5Var.mo16922b(payload);
                if (mo16922b == null) {
                    invokeSuspend$lambda$0$0(z, encryptedSupabaseSessionManager, cameFromLegacy, AuthStorageTelemetry.Outcome.DECRYPT_FAILED);
                    obj2 = EncryptedSupabaseSessionManager.StoredSession.Unreadable.INSTANCE;
                } else {
                    try {
                        xu2Var = encryptedSupabaseSessionManager.json;
                        xk6Var = (xk6) xu2Var.m21025b(mo16922b, xk6.Companion.serializer());
                    } catch (Exception e) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#auth: session decode failed (" + e.getClass().getSimpleName() + "); clearing", (Throwable) null, 4, (Object) null);
                        encryptedSupabaseSessionManager.clear();
                        xk6Var = null;
                    }
                    invokeSuspend$lambda$0$0(z, encryptedSupabaseSessionManager, cameFromLegacy, xk6Var == null ? AuthStorageTelemetry.Outcome.DECODE_FAILED : "restored");
                    obj2 = xk6Var == null ? EncryptedSupabaseSessionManager.StoredSession.Absent.INSTANCE : new EncryptedSupabaseSessionManager.StoredSession.Present(xk6Var);
                }
            } else if (Intrinsics.m14858c(read, EncryptedSupabaseSessionManager.Stored.Absent.INSTANCE)) {
                invokeSuspend$lambda$0$0(z, encryptedSupabaseSessionManager, cameFromLegacy, AuthStorageTelemetry.Outcome.ABSENT);
                obj2 = EncryptedSupabaseSessionManager.StoredSession.Absent.INSTANCE;
            } else {
                if (!Intrinsics.m14858c(read, EncryptedSupabaseSessionManager.Stored.Unreadable.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                invokeSuspend$lambda$0$0(z, encryptedSupabaseSessionManager, cameFromLegacy, AuthStorageTelemetry.Outcome.READ_FAILED);
                obj2 = EncryptedSupabaseSessionManager.StoredSession.Unreadable.INSTANCE;
            }
            return obj2;
        } finally {
            mutex2.mo15605p(null);
        }
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager$loadSession$1.java =====
package com.wispr.supabase;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.EncryptedSupabaseSessionManager", m19201f = "EncryptedSupabaseSessionManager.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_FAROESE_VALUE}, m19203m = "loadSession", m19204v = 2)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager$loadSession$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncryptedSupabaseSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSupabaseSessionManager$loadSession$1(EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, nv0<? super EncryptedSupabaseSessionManager$loadSession$1> nv0Var) {
        super(nv0Var);
        this.this$0 = encryptedSupabaseSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadSession(this);
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager$saveSession$2.java =====
package com.wispr.supabase;

import com.wispr.util.AuthStorageTelemetry;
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
@sz0(m19200c = "com.wispr.supabase.EncryptedSupabaseSessionManager$saveSession$2", m19201f = "EncryptedSupabaseSessionManager.kt", m19202l = {342}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager$saveSession$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ String $serialized;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ EncryptedSupabaseSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSupabaseSessionManager$saveSession$2(EncryptedSupabaseSessionManager encryptedSupabaseSessionManager, String str, nv0<? super EncryptedSupabaseSessionManager$saveSession$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = encryptedSupabaseSessionManager;
        this.$serialized = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new EncryptedSupabaseSessionManager$saveSession$2(this.this$0, this.$serialized, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((EncryptedSupabaseSessionManager$saveSession$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        EncryptedSupabaseSessionManager encryptedSupabaseSessionManager;
        Mutex mutex2;
        String str;
        boolean store;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutex = this.this$0.mutex;
            encryptedSupabaseSessionManager = this.this$0;
            String str2 = this.$serialized;
            this.L$0 = mutex;
            this.L$1 = encryptedSupabaseSessionManager;
            this.L$2 = str2;
            this.label = 1;
            if (mutex.mo15604g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutex2 = mutex;
            str = str2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) this.L$2;
            encryptedSupabaseSessionManager = (EncryptedSupabaseSessionManager) this.L$1;
            mutex2 = (Mutex) this.L$0;
            AbstractC3244b.m14748b(obj);
        }
        try {
            encryptedSupabaseSessionManager.handleLegacyOnce();
            store = encryptedSupabaseSessionManager.store(str);
            AuthStorageTelemetry.emit$default(AuthStorageTelemetry.INSTANCE, AuthStorageTelemetry.Event.SESSION_WRITE, str == null ? AuthStorageTelemetry.Outcome.ENCODE_FAILED : store ? AuthStorageTelemetry.Outcome.STORED : AuthStorageTelemetry.Outcome.WRITE_FAILED, null, null, 12, null);
            mutex2.mo15605p(null);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager.java =====
package com.wispr.supabase;

import android.content.Context;
import android.content.SharedPreferences;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.AbstractC2387g;
import p000.db0;
import p000.db7;
import p000.gv2;
import p000.ne5;
import p000.nv0;
import p000.ra0;
import p000.si5;
import p000.u55;
import p000.um3;
import p000.w31;
import p000.xk6;
import p000.xp5;
import p000.xu2;
import p000.y13;

@Metadata(m14735d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 B2\u00020\u0001:\u0004CDEBB+\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0013\b\u0017\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u0019\u0010\u0014J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J'\u00100\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u001d2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d04H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u00182\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d04H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010:R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010;R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006F"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager;", "Lsi5;", "Landroid/content/SharedPreferences;", "prefs", "legacyPrefs", "Lne5;", "cipher", "Lxu2;", "json", "<init>", "(Landroid/content/SharedPreferences;Landroid/content/SharedPreferences;Lne5;Lxu2;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Lxk6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "", "saveSession", "(Lxk6;Lnv0;)Ljava/lang/Object;", "loadSession", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "peek", "deleteSession", "", "delete", "reportRestore", "load", "(ZLnv0;)Ljava/lang/Object;", "", AuthSignalTelemetry.C1705a.OUTCOME, "fromLegacy", "emitRestore", "(Ljava/lang/String;Z)V", "cameFromLegacy", "()Z", "serialized", ProductResponseJsonKeys.STORE, "(Ljava/lang/String;)Z", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", "read", "()Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", "clear", "handleLegacyOnce", "()V", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$LegacyScan;", "scan", "purgeFailed", "emitMigration", "(Ljava/lang/String;Lcom/wispr/supabase/EncryptedSupabaseSessionManager$LegacyScan;Z)V", "scanLegacy", "()Lcom/wispr/supabase/EncryptedSupabaseSessionManager$LegacyScan;", "", "keys", "importLegacy", "(Ljava/util/List;)Ljava/lang/String;", "purgeLegacy", "(Ljava/util/List;)Z", "Landroid/content/SharedPreferences;", "Lne5;", "Lxu2;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "legacyHandled", "Z", "Companion", "StoredSession", "Stored", "LegacyScan", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager implements si5 {
    private static final String CODE_VERIFIER_SUFFIX = "-supabase_code_verifier";
    private static final String KEY_ALIAS = "wispr_supabase_session_key";
    private static final String KEY_LEGACY_IMPORTED = "legacy_imported";
    private static final String KEY_SESSION = "session_v1";
    private static final String LEGACY_SB_PREFIX = "sb-";
    public static final String LEGACY_UNSCOPED_KEY = "session";
    private final ne5 cipher;
    private final xu2 json;
    private boolean legacyHandled;
    private final SharedPreferences legacyPrefs;
    private final Mutex mutex;
    private final SharedPreferences prefs;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final xu2 DEFAULT_JSON = db7.m9211a(new w31(28));
    private static final Regex LEGACY_SCOPED_KEY = new Regex("^sb-.+-session$");

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$LegacyScan;", "", "keys", "", "", "prefsNonEmpty", "", "unmatchedSbKey", "<init>", "(Ljava/util/List;ZZ)V", "getKeys", "()Ljava/util/List;", "getPrefsNonEmpty", "()Z", "getUnmatchedSbKey", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class LegacyScan {
        private final List<String> keys;
        private final boolean prefsNonEmpty;
        private final boolean unmatchedSbKey;

        public LegacyScan(List<String> list, boolean z, boolean z2) {
            list.getClass();
            this.keys = list;
            this.prefsNonEmpty = z;
            this.unmatchedSbKey = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LegacyScan copy$default(LegacyScan legacyScan, List list, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = legacyScan.keys;
            }
            if ((i & 2) != 0) {
                z = legacyScan.prefsNonEmpty;
            }
            if ((i & 4) != 0) {
                z2 = legacyScan.unmatchedSbKey;
            }
            return legacyScan.copy(list, z, z2);
        }

        public final List<String> component1() {
            return this.keys;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getPrefsNonEmpty() {
            return this.prefsNonEmpty;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getUnmatchedSbKey() {
            return this.unmatchedSbKey;
        }

        public final LegacyScan copy(List<String> keys, boolean prefsNonEmpty, boolean unmatchedSbKey) {
            keys.getClass();
            return new LegacyScan(keys, prefsNonEmpty, unmatchedSbKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegacyScan)) {
                return false;
            }
            LegacyScan legacyScan = (LegacyScan) other;
            return Intrinsics.m14858c(this.keys, legacyScan.keys) && this.prefsNonEmpty == legacyScan.prefsNonEmpty && this.unmatchedSbKey == legacyScan.unmatchedSbKey;
        }

        public final List<String> getKeys() {
            return this.keys;
        }

        public final boolean getPrefsNonEmpty() {
            return this.prefsNonEmpty;
        }

        public final boolean getUnmatchedSbKey() {
            return this.unmatchedSbKey;
        }

        public int hashCode() {
            return Boolean.hashCode(this.unmatchedSbKey) + xp5.m20973e(this.keys.hashCode() * 31, 31, this.prefsNonEmpty);
        }

        public String toString() {
            List<String> list = this.keys;
            boolean z = this.prefsNonEmpty;
            boolean z2 = this.unmatchedSbKey;
            StringBuilder sb = new StringBuilder("LegacyScan(keys=");
            sb.append(list);
            sb.append(", prefsNonEmpty=");
            sb.append(z);
            sb.append(", unmatchedSbKey=");
            return AbstractC2387g.m11489k(sb, z2, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", "", "Present", "Absent", "Unreadable", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Absent;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Present;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Unreadable;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Stored {

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Absent;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Absent implements Stored {
            public static final Absent INSTANCE = new Absent();

            private Absent() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Absent);
            }

            public int hashCode() {
                return 639709219;
            }

            public String toString() {
                return "Absent";
            }
        }

        @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Present;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "", "<init>", "(Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Present implements Stored {
            private final String payload;

            public Present(String str) {
                str.getClass();
                this.payload = str;
            }

            public static /* synthetic */ Present copy$default(Present present, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = present.payload;
                }
                return present.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPayload() {
                return this.payload;
            }

            public final Present copy(String payload) {
                payload.getClass();
                return new Present(payload);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Present) && Intrinsics.m14858c(this.payload, ((Present) other).payload);
            }

            public final String getPayload() {
                return this.payload;
            }

            public int hashCode() {
                return this.payload.hashCode();
            }

            public String toString() {
                return db0.m9160j("Present(payload=", this.payload, ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored$Unreadable;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Stored;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Unreadable implements Stored {
            public static final Unreadable INSTANCE = new Unreadable();

            private Unreadable() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unreadable);
            }

            public int hashCode() {
                return 1579442547;
            }

            public String toString() {
                return "Unreadable";
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "", "Present", "Absent", "Unreadable", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Absent;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Present;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Unreadable;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface StoredSession {

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Absent;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Absent implements StoredSession {
            public static final Absent INSTANCE = new Absent();

            private Absent() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Absent);
            }

            public int hashCode() {
                return -314534091;
            }

            public String toString() {
                return "Absent";
            }
        }

        @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Present;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "Lxk6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "<init>", "(Lxk6;)V", "component1", "()Lxk6;", "copy", "(Lxk6;)Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Present;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lxk6;", "getSession", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Present implements StoredSession {
            private final xk6 session;

            public Present(xk6 xk6Var) {
                xk6Var.getClass();
                this.session = xk6Var;
            }

            public static /* synthetic */ Present copy$default(Present present, xk6 xk6Var, int i, Object obj) {
                if ((i & 1) != 0) {
                    xk6Var = present.session;
                }
                return present.copy(xk6Var);
            }

            /* renamed from: component1, reason: from getter */
            public final xk6 getSession() {
                return this.session;
            }

            public final Present copy(xk6 session) {
                session.getClass();
                return new Present(session);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Present) && Intrinsics.m14858c(this.session, ((Present) other).session);
            }

            public final xk6 getSession() {
                return this.session;
            }

            public int hashCode() {
                return this.session.hashCode();
            }

            public String toString() {
                return "Present(session=" + this.session + ")";
            }
        }

        @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession$Unreadable;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager$StoredSession;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Unreadable implements StoredSession {
            public static final Unreadable INSTANCE = new Unreadable();

            private Unreadable() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Unreadable);
            }

            public int hashCode() {
                return 708177797;
            }

            public String toString() {
                return "Unreadable";
            }
        }
    }

    public EncryptedSupabaseSessionManager(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, ne5 ne5Var, xu2 xu2Var) {
        sharedPreferences.getClass();
        sharedPreferences2.getClass();
        ne5Var.getClass();
        xu2Var.getClass();
        this.prefs = sharedPreferences;
        this.legacyPrefs = sharedPreferences2;
        this.cipher = ne5Var;
        this.json = xu2Var;
        this.mutex = new MutexImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DEFAULT_JSON$lambda$0(gv2 gv2Var) {
        gv2Var.getClass();
        gv2Var.f19760c = true;
        gv2Var.f19758a = true;
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cameFromLegacy() {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(this.prefs.getBoolean(KEY_LEGACY_IMPORTED, false));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        return ((Boolean) m14747a).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean clear() {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(this.prefs.edit().remove(KEY_SESSION).commit());
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        return ((Boolean) m14747a).booleanValue();
    }

    private final void emitMigration(String outcome, LegacyScan scan, boolean purgeFailed) {
        AuthStorageTelemetry.emit$default(AuthStorageTelemetry.INSTANCE, AuthStorageTelemetry.Event.MIGRATION, outcome, null, C3248c.m14838f(new Pair(AuthStorageTelemetry.Flag.LEGACY_PREFS_NONEMPTY, Boolean.valueOf(scan.getPrefsNonEmpty())), new Pair(AuthStorageTelemetry.Flag.UNMATCHED_SB_KEY, Boolean.valueOf(scan.getUnmatchedSbKey())), new Pair(AuthStorageTelemetry.Flag.PURGE_FAILED, Boolean.valueOf(purgeFailed))), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitRestore(String outcome, boolean fromLegacy) {
        AuthStorageTelemetry.emit$default(AuthStorageTelemetry.INSTANCE, AuthStorageTelemetry.Event.SESSION_RESTORE, outcome, null, um3.m19856b(new Pair(AuthStorageTelemetry.Flag.FROM_LEGACY, Boolean.valueOf(fromLegacy))), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLegacyOnce() {
        Object m14747a;
        if (this.legacyHandled) {
            return;
        }
        this.legacyHandled = true;
        LegacyScan scanLegacy = scanLegacy();
        if (scanLegacy.getKeys().isEmpty()) {
            emitMigration(AuthStorageTelemetry.Outcome.NO_LEGACY, scanLegacy, false);
            return;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(this.prefs.getBoolean(KEY_LEGACY_IMPORTED, false));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.TRUE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        emitMigration(((Boolean) m14747a).booleanValue() ? AuthStorageTelemetry.Outcome.ALREADY_IMPORTED : importLegacy(scanLegacy.getKeys()), scanLegacy, purgeLegacy(scanLegacy.getKeys()));
    }

    private final String importLegacy(List<String> keys) {
        String str;
        Object m14747a;
        Object m14747a2;
        try {
            for (String str2 : keys) {
                try {
                    u55 u55Var = Result.f27295e;
                    m14747a2 = this.legacyPrefs.getString(str2, null);
                } catch (Throwable th) {
                    u55 u55Var2 = Result.f27295e;
                    m14747a2 = AbstractC3244b.m14747a(th);
                }
                if (m14747a2 instanceof Result.Failure) {
                    m14747a2 = null;
                }
                str = (String) m14747a2;
                if (str == null) {
                }
            }
            u55 u55Var3 = Result.f27295e;
            m14747a = Boolean.valueOf(this.prefs.edit().putBoolean(KEY_LEGACY_IMPORTED, true).commit());
        } catch (Throwable th2) {
            u55 u55Var4 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th2);
        }
        str = null;
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        if (((Boolean) m14747a).booleanValue()) {
            return str == null ? AuthStorageTelemetry.Outcome.NO_BLOB : read() instanceof Stored.Present ? AuthStorageTelemetry.Outcome.TARGET_OCCUPIED : store(str) ? AuthStorageTelemetry.Outcome.IMPORTED : AuthStorageTelemetry.Outcome.IMPORT_WRITE_FAILED;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: legacy session claim failed; skipping import", (Throwable) null, 4, (Object) null);
        return AuthStorageTelemetry.Outcome.CLAIM_FAILED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object load(boolean z, nv0<? super StoredSession> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new EncryptedSupabaseSessionManager$load$2(this, z, null), nv0Var);
    }

    private final boolean purgeLegacy(List<String> keys) {
        Object m14747a;
        boolean z = false;
        for (String str : keys) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a = Boolean.valueOf(this.legacyPrefs.edit().remove(str).commit());
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Object obj = Boolean.FALSE;
            if (m14747a instanceof Result.Failure) {
                m14747a = obj;
            }
            if (!((Boolean) m14747a).booleanValue()) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: legacy plaintext session may still be on disk", (Throwable) null, 4, (Object) null);
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Stored read() {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = this.prefs.getString(KEY_SESSION, null);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b == null) {
            String str = (String) m14747a;
            return str == null ? Stored.Absent.INSTANCE : new Stored.Present(str);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: session read failed (", m14743b.getClass().getSimpleName(), ")"), (Throwable) null, 4, (Object) null);
        return Stored.Unreadable.INSTANCE;
    }

    private final LegacyScan scanLegacy() {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            Set<String> keySet = this.legacyPrefs.getAll().keySet();
            Companion companion = INSTANCE;
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (companion.isLegacySessionKey$Flow_App_shared((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List m14778i0 = CollectionsKt.m14778i0(arrayList, new Comparator() { // from class: com.wispr.supabase.EncryptedSupabaseSessionManager$scanLegacy$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return Boolean.valueOf(Intrinsics.m14858c((String) t, EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY)).compareTo(Boolean.valueOf(Intrinsics.m14858c((String) t2, EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY)));
                }
            });
            boolean z = true;
            boolean z2 = !keySet.isEmpty();
            Set<String> set = keySet;
            Companion companion2 = INSTANCE;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (companion2.isUnmatchedSupabaseKey$Flow_App_shared((String) it.next())) {
                        break;
                    }
                }
            }
            z = false;
            m14747a = new LegacyScan(m14778i0, z2, z);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object legacyScan = new LegacyScan(EmptyList.f27311d, false, false);
        u55 u55Var3 = Result.f27295e;
        if (m14747a instanceof Result.Failure) {
            m14747a = legacyScan;
        }
        return (LegacyScan) m14747a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean store(String serialized) {
        Object m14747a;
        String mo16921a = serialized != null ? this.cipher.mo16921a(serialized) : null;
        if (mo16921a != null) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a = Boolean.valueOf(this.prefs.edit().putString(KEY_SESSION, mo16921a).commit());
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Object obj = Boolean.FALSE;
            if (m14747a instanceof Result.Failure) {
                m14747a = obj;
            }
            if (((Boolean) m14747a).booleanValue()) {
                return true;
            }
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: session write failed; dropping the stored session", (Throwable) null, 4, (Object) null);
        if (clear()) {
            return false;
        }
        this.cipher.invalidate();
        return false;
    }

    public final Object delete(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new EncryptedSupabaseSessionManager$delete$2(this, null), nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000.si5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteSession(nv0<? super Unit> nv0Var) {
        EncryptedSupabaseSessionManager$deleteSession$1 encryptedSupabaseSessionManager$deleteSession$1;
        int i;
        if (nv0Var instanceof EncryptedSupabaseSessionManager$deleteSession$1) {
            encryptedSupabaseSessionManager$deleteSession$1 = (EncryptedSupabaseSessionManager$deleteSession$1) nv0Var;
            int i2 = encryptedSupabaseSessionManager$deleteSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                encryptedSupabaseSessionManager$deleteSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = encryptedSupabaseSessionManager$deleteSession$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = encryptedSupabaseSessionManager$deleteSession$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    encryptedSupabaseSessionManager$deleteSession$1.label = 1;
                    if (delete(encryptedSupabaseSessionManager$deleteSession$1) == obj2) {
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
        encryptedSupabaseSessionManager$deleteSession$1 = new EncryptedSupabaseSessionManager$deleteSession$1(this, nv0Var);
        Object obj3 = encryptedSupabaseSessionManager$deleteSession$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = encryptedSupabaseSessionManager$deleteSession$1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // p000.si5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object loadSession(nv0<? super xk6> nv0Var) {
        EncryptedSupabaseSessionManager$loadSession$1 encryptedSupabaseSessionManager$loadSession$1;
        int i;
        StoredSession.Present present;
        if (nv0Var instanceof EncryptedSupabaseSessionManager$loadSession$1) {
            encryptedSupabaseSessionManager$loadSession$1 = (EncryptedSupabaseSessionManager$loadSession$1) nv0Var;
            int i2 = encryptedSupabaseSessionManager$loadSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                encryptedSupabaseSessionManager$loadSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = encryptedSupabaseSessionManager$loadSession$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = encryptedSupabaseSessionManager$loadSession$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    encryptedSupabaseSessionManager$loadSession$1.label = 1;
                    obj = load(true, encryptedSupabaseSessionManager$loadSession$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                present = !(obj instanceof StoredSession.Present) ? (StoredSession.Present) obj : null;
                if (present == null) {
                    return present.getSession();
                }
                return null;
            }
        }
        encryptedSupabaseSessionManager$loadSession$1 = new EncryptedSupabaseSessionManager$loadSession$1(this, nv0Var);
        Object obj3 = encryptedSupabaseSessionManager$loadSession$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = encryptedSupabaseSessionManager$loadSession$1.label;
        if (i != 0) {
        }
        if (!(obj3 instanceof StoredSession.Present)) {
        }
        if (present == null) {
        }
    }

    public final Object peek(nv0<? super StoredSession> nv0Var) {
        return load(false, nv0Var);
    }

    @Override // p000.si5
    public Object saveSession(xk6 xk6Var, nv0<? super Unit> nv0Var) {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = this.json.m21027d(xk6.Companion.serializer(), xk6Var);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: session encode failed (", m14743b.getClass().getSimpleName(), ")"), (Throwable) null, 4, (Object) null);
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        Object m15243g = BuildersKt.m15243g(DefaultIoScheduler.f29260e, new EncryptedSupabaseSessionManager$saveSession$2(this, (String) m14747a, null), nv0Var);
        return m15243g == CoroutineSingletons.f27361d ? m15243g : Unit.f27308a;
    }

    @Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m14736d2 = {"Lcom/wispr/supabase/EncryptedSupabaseSessionManager$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "sessionPrefs", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "legacyPrefs", "", "packageName", "legacyPrefsName$Flow_App_shared", "(Ljava/lang/String;)Ljava/lang/String;", "legacyPrefsName", SubscriberAttributeKt.JSON_NAME_KEY, "", "isLegacySessionKey$Flow_App_shared", "(Ljava/lang/String;)Z", "isLegacySessionKey", "isUnmatchedSupabaseKey$Flow_App_shared", "isUnmatchedSupabaseKey", "KEY_ALIAS", "Ljava/lang/String;", "KEY_SESSION", "KEY_LEGACY_IMPORTED", "LEGACY_UNSCOPED_KEY", "Lxu2;", "DEFAULT_JSON", "Lxu2;", "LEGACY_SB_PREFIX", "CODE_VERIFIER_SUFFIX", "Lkotlin/text/Regex;", "LEGACY_SCOPED_KEY", "Lkotlin/text/Regex;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SharedPreferences legacyPrefs(Context context) {
            Context applicationContext = context.getApplicationContext();
            Companion companion = EncryptedSupabaseSessionManager.INSTANCE;
            String packageName = applicationContext.getPackageName();
            packageName.getClass();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(companion.legacyPrefsName$Flow_App_shared(packageName), 0);
            sharedPreferences.getClass();
            return sharedPreferences;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SharedPreferences sessionPrefs(Context context) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PreferenceKeys.SUPABASE_SESSION_PREFS_NAME, 0);
            sharedPreferences.getClass();
            return sharedPreferences;
        }

        public final boolean isLegacySessionKey$Flow_App_shared(String key) {
            key.getClass();
            return Intrinsics.m14858c(key, EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY) || EncryptedSupabaseSessionManager.LEGACY_SCOPED_KEY.m15158e(key);
        }

        public final boolean isUnmatchedSupabaseKey$Flow_App_shared(String key) {
            key.getClass();
            return (!C3328d.m15213t(key, EncryptedSupabaseSessionManager.LEGACY_SB_PREFIX, false) || isLegacySessionKey$Flow_App_shared(key) || C3328d.m15206m(key, EncryptedSupabaseSessionManager.CODE_VERIFIER_SUFFIX, false)) ? false : true;
        }

        public final String legacyPrefsName$Flow_App_shared(String packageName) {
            packageName.getClass();
            return packageName + "_preferences";
        }

        private Companion() {
        }
    }

    public /* synthetic */ EncryptedSupabaseSessionManager(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, ne5 ne5Var, xu2 xu2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, sharedPreferences2, ne5Var, (i & 8) != 0 ? DEFAULT_JSON : xu2Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EncryptedSupabaseSessionManager(Context context) {
        this(r0.sessionPrefs(context), r0.legacyPrefs(context), new y13(KEY_ALIAS, null, 2, 0 == true ? 1 : 0), r5, 8, null);
        context.getClass();
        Companion companion = INSTANCE;
        xu2 xu2Var = null;
    }
}

// ===== FILE: com/wispr/supabase/EncryptedSupabaseSessionManager_Factory.java =====
package com.wispr.supabase;

import android.content.Context;
import p000.xw4;

/* loaded from: classes3.dex */
public final class EncryptedSupabaseSessionManager_Factory implements xw4 {
    private final xw4 contextProvider;

    private EncryptedSupabaseSessionManager_Factory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static EncryptedSupabaseSessionManager_Factory create(xw4 xw4Var) {
        return new EncryptedSupabaseSessionManager_Factory(xw4Var);
    }

    public static EncryptedSupabaseSessionManager newInstance(Context context) {
        return new EncryptedSupabaseSessionManager(context);
    }

    @Override // p000.yw4
    public EncryptedSupabaseSessionManager get() {
        return newInstance((Context) this.contextProvider.get());
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager$importAuthTokenLocked$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManager", m19201f = "SupabaseManager.kt", m19202l = {132}, m19203m = "importAuthTokenLocked", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManager$importAuthTokenLocked$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupabaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseManager$importAuthTokenLocked$1(SupabaseManager supabaseManager, nv0<? super SupabaseManager$importAuthTokenLocked$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supabaseManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object importAuthTokenLocked;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        importAuthTokenLocked = this.this$0.importAuthTokenLocked(null, null, this);
        return importAuthTokenLocked;
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager$onAuthSuccess$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManager", m19201f = "SupabaseManager.kt", m19202l = {262, 116}, m19203m = "onAuthSuccess", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManager$onAuthSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupabaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseManager$onAuthSuccess$1(SupabaseManager supabaseManager, nv0<? super SupabaseManager$onAuthSuccess$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supabaseManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onAuthSuccess(null, null, this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager$onSignOut$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManager", m19201f = "SupabaseManager.kt", m19202l = {262, 142}, m19203m = "onSignOut", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManager$onSignOut$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupabaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseManager$onSignOut$1(SupabaseManager supabaseManager, nv0<? super SupabaseManager$onSignOut$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supabaseManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onSignOut(this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager$updateUserMetadata$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManager", m19201f = "SupabaseManager.kt", m19202l = {174}, m19203m = "updateUserMetadata", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManager$updateUserMetadata$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SupabaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupabaseManager$updateUserMetadata$1(SupabaseManager supabaseManager, nv0<? super SupabaseManager$updateUserMetadata$1> nv0Var) {
        super(nv0Var);
        this.this$0 = supabaseManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateUserMetadata(null, null, this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager.java =====
package com.wispr.supabase;

import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.github.jan.supabase.auth.C2520b;
import io.github.jan.supabase.auth.C2522d;
import io.github.jan.supabase.auth.FlowType;
import io.github.jan.supabase.auth.InterfaceC2521c;
import io.github.jan.supabase.logging.LogLevel;
import io.github.jan.supabase.network.C2526a;
import io.ktor.client.C2553a;
import io.ktor.client.engine.android.C2557a;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C3421m4;
import p000.C3569pt;
import p000.C3674sd;
import p000.C3916yp;
import p000.InterfaceC2381fu;
import p000.a82;
import p000.ae5;
import p000.ag5;
import p000.al6;
import p000.bi7;
import p000.bz0;
import p000.ch2;
import p000.d21;
import p000.db7;
import p000.dd0;
import p000.dj5;
import p000.eh2;
import p000.f35;
import p000.ga5;
import p000.hh2;
import p000.hk6;
import p000.jr1;
import p000.jy1;
import p000.l81;
import p000.lh2;
import p000.np3;
import p000.nv0;
import p000.ok0;
import p000.pq0;
import p000.q44;
import p000.qi2;
import p000.ra0;
import p000.si5;
import p000.um3;
import p000.uy5;
import p000.v27;
import p000.vd3;
import p000.vk3;
import p000.vy5;
import p000.wh1;
import p000.wm3;
import p000.wy5;
import p000.xh1;
import p000.xk6;
import p000.xy5;
import p000.y02;
import p000.y63;
import p000.yw4;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b \u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020/0.8F¢\u0006\f\u0012\u0004\b2\u0010\u000e\u001a\u0004\b0\u00101R\u0017\u00108\u001a\b\u0012\u0004\u0012\u000205048F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m14736d2 = {"Lcom/wispr/supabase/SupabaseManager;", "", "Lyw4;", "Lcom/wispr/supabase/EncryptedSupabaseSessionManager;", "sessionManagerProvider", "<init>", "(Lyw4;)V", "", "accessToken", "refreshToken", "", "importAuthTokenLocked", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "warmup", "()V", "onAuthSuccess", "onSignOut", "(Lnv0;)Ljava/lang/Object;", "revokeSession", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "stopAutoRefresh", "Lxk6;", "getCurrentSession", "()Lxk6;", "", "isSessionSuspendedByLifecycle", "()Z", "allowResume", "refreshSession", "(ZLnv0;)Ljava/lang/Object;", "firstName", "lastName", "updateUserMetadata", "Lyw4;", "Lvy5;", "supabaseClient$delegate", "Ly63;", "getSupabaseClient", "()Lvy5;", "supabaseClient", "Lkotlinx/coroutines/sync/Mutex;", "sessionMutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/atomic/AtomicInteger;", "authEpoch", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lkotlinx/coroutines/flow/SharedFlow;", "Lfu;", "getAuthEventsFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "getAuthEventsFlow$annotations", "authEventsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Ldj5;", "getSessionStatusFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "sessionStatusFlow", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupabaseManager {
    private final AtomicInteger authEpoch;
    private final yw4 sessionManagerProvider;
    private final Mutex sessionMutex;

    /* renamed from: supabaseClient$delegate, reason: from kotlin metadata */
    private final y63 supabaseClient;

    public SupabaseManager(yw4 yw4Var) {
        yw4Var.getClass();
        this.sessionManagerProvider = yw4Var;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f27289d;
        ae5 ae5Var = new ae5(14);
        ae5Var.f438e = this;
        VarHandle.storeStoreFence();
        this.supabaseClient = C3243a.m14745a(lazyThreadSafetyMode, ae5Var);
        this.sessionMutex = new MutexImpl();
        this.authEpoch = new AtomicInteger();
    }

    public static /* synthetic */ void getAuthEventsFlow$annotations() {
    }

    private final vy5 getSupabaseClient() {
        return (vy5) this.supabaseClient.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        p000.AbstractC2387g.m11503y("#auth: exception during import type=", p000.f35.f17688a.getOrCreateKotlinClass(r7.getClass()).getSimpleName(), com.wispr.util.KotlinExtensionKt.tag(r6));
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object importAuthTokenLocked(String str, String str2, nv0<? super Unit> nv0Var) {
        SupabaseManager$importAuthTokenLocked$1 supabaseManager$importAuthTokenLocked$1;
        int i;
        if (nv0Var instanceof SupabaseManager$importAuthTokenLocked$1) {
            supabaseManager$importAuthTokenLocked$1 = (SupabaseManager$importAuthTokenLocked$1) nv0Var;
            int i2 = supabaseManager$importAuthTokenLocked$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseManager$importAuthTokenLocked$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supabaseManager$importAuthTokenLocked$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseManager$importAuthTokenLocked$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    InterfaceC2521c m17089E = np3.m17089E(getSupabaseClient());
                    supabaseManager$importAuthTokenLocked$1.L$0 = null;
                    supabaseManager$importAuthTokenLocked$1.L$1 = null;
                    supabaseManager$importAuthTokenLocked$1.label = 1;
                    if (InterfaceC2521c.m12812c(m17089E, str, str2, !StringsKt.m15169N(str2), supabaseManager$importAuthTokenLocked$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: session imported, status=" + f35.f17688a.getOrCreateKotlinClass(((C2522d) np3.m17089E(getSupabaseClient())).f21802e.getValue().getClass()).getSimpleName());
                return Unit.f27308a;
            }
        }
        supabaseManager$importAuthTokenLocked$1 = new SupabaseManager$importAuthTokenLocked$1(this, nv0Var);
        Object obj2 = supabaseManager$importAuthTokenLocked$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseManager$importAuthTokenLocked$1.label;
        if (i != 0) {
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: session imported, status=" + f35.f17688a.getOrCreateKotlinClass(((C2522d) np3.m17089E(getSupabaseClient())).f21802e.getValue().getClass()).getSimpleName());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vy5 supabaseClient_delegate$lambda$0(SupabaseManager supabaseManager) {
        List split$default;
        C2553a c2553a;
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        String supabaseKey = sharedBuildConfig.getSupabaseKey();
        String supabaseUrl = sharedBuildConfig.getSupabaseUrl();
        supabaseUrl.getClass();
        supabaseKey.getClass();
        bi7 bi7Var = new bi7(8);
        bi7Var.f7778e = true;
        wh1 wh1Var = xh1.f42353e;
        DurationUnit durationUnit = DurationUnit.f28529v;
        long m9318k0 = dd0.m9318k0(10, durationUnit);
        db7.m9211a(new wy5(0));
        a82 a82Var = new a82(13);
        DefaultIoScheduler defaultIoScheduler = d21.f15562a;
        q44 q44Var = (q44) q44.f35186c.getF27288d();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "realtime/v1";
        if (!StringsKt.m15161F(supabaseUrl, "realtime/v1", false)) {
            str = "auth/v1";
            if (!StringsKt.m15161F(supabaseUrl, "auth/v1", false)) {
                str = "storage/v1";
                if (!StringsKt.m15161F(supabaseUrl, "storage/v1", false)) {
                    str = "rest/v1";
                    if (!StringsKt.m15161F(supabaseUrl, "rest/v1", false)) {
                        str = null;
                    }
                }
            }
        }
        if (str != null) {
            ag5.m250n("The Supabase URL should not contain (", str, "), supabase-kt handles the url endpoints. If you want to use a custom url for a module, specify it within their builder but that's not necessary for normal Supabase projects");
            return null;
        }
        if (C3328d.m15213t(supabaseUrl, "http://", false)) {
            bi7Var.f7778e = false;
        }
        VarHandle.storeStoreFence();
        C3674sd c3674sd = new C3674sd();
        c3674sd.f37459a = new C3421m4(18);
        c3674sd.f37460b = new C3421m4(19);
        supabaseClient_delegate$lambda$0$0$0(c3674sd);
        C2557a c2557a = new C2557a();
        c2557a.f22350v = c3674sd;
        qi2 qi2Var = qi2.f35600a;
        ga5 ga5Var = ga5.f18993a;
        c2557a.f22351w = C3916yp.m21332P(new hh2[]{qi2Var, ga5Var});
        VarHandle.storeStoreFence();
        bi7Var.f7779i = c2557a;
        C2520b c2520b = InterfaceC2521c.f21797a;
        c2520b.getClass();
        C3569pt c3569pt = new C3569pt();
        c3569pt.f34916a = dd0.m9318k0(10, durationUnit);
        c3569pt.f34918c = FlowType.f21781d;
        c3569pt.f34919d = true;
        hk6.f20651a.getClass();
        jr1.f26192a.getClass();
        supabaseClient_delegate$lambda$0$0$1(supabaseManager, c3569pt);
        String str2 = C2520b.f21795b;
        vd3 vd3Var = new vd3(26);
        vd3Var.f40299e = c2520b;
        vd3Var.f40300i = c3569pt;
        VarHandle.storeStoreFence();
        linkedHashMap.put(str2, vd3Var);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(bi7Var), "#auth: supabase initialized!");
        split$default = StringsKt__StringsKt.split$default(supabaseUrl, new String[]{"//"}, false, 0, 6, null);
        String str3 = (String) CollectionsKt.m14764U(split$default);
        vy5.f40854a.getClass();
        LogLevel logLevel = uy5.f39961b;
        boolean z = bi7Var.f7778e;
        C2557a c2557a2 = (C2557a) bi7Var.f7779i;
        str3.getClass();
        logLevel.getClass();
        defaultIoScheduler.getClass();
        xy5 xy5Var = new xy5();
        xy5Var.f42827b = a82Var;
        xy5Var.f42828c = str3;
        xy5Var.f42829d = supabaseKey;
        xy5Var.f42830e = defaultIoScheduler;
        l81 l81Var = uy5.f39962c;
        LogLevel logLevel2 = LogLevel.f21823e;
        if (logLevel2.compareTo((LogLevel) l81Var.f29936e) >= 0) {
            l81Var.m15861F(logLevel2, null, "SupabaseClient created! Please report any bugs you find.");
        }
        xy5Var.f42831f = z ? "https://".concat(str3) : "http://".concat(str3);
        long m20910e = xh1.m20910e(m9318k0);
        C2526a c2526a = new C2526a();
        c2526a.f21835b = supabaseKey;
        c2526a.f21836c = m20910e;
        c2526a.f21837d = q44Var;
        LogLevel logLevel3 = LogLevel.f21822d;
        if (logLevel3.compareTo((LogLevel) l81Var.f29936e) >= 0) {
            l81Var.m15861F(logLevel3, null, "Creating KtorSupabaseHttpClient with request timeout " + m20910e + " ms, HttpClientEngine: " + c2557a2);
        }
        if (c2557a2 != null) {
            eh2 eh2Var = new eh2();
            c2526a.m12827E(eh2Var, arrayList);
            c2553a = new C2553a(c2557a2, eh2Var, false);
        } else {
            lh2.f30255a.getClass();
            eh2 eh2Var2 = new eh2();
            c2526a.m12827E(eh2Var2, arrayList);
            ch2 ch2Var = (ch2) eh2Var2.f16993A;
            ch2Var.getClass();
            C3674sd c3674sd2 = new C3674sd();
            c3674sd2.f37459a = new C3421m4(18);
            c3674sd2.f37460b = new C3421m4(19);
            ch2Var.invoke(c3674sd2);
            C2557a c2557a3 = new C2557a();
            c2557a3.f22350v = c3674sd2;
            c2557a3.f22351w = C3916yp.m21332P(new hh2[]{qi2Var, ga5Var});
            VarHandle.storeStoreFence();
            C2553a c2553a2 = new C2553a(c2557a3, eh2Var2, true);
            CoroutineContext.Element element = c2553a2.f22304v.get(Job.Key.f28624d);
            element.getClass();
            y02 y02Var = new y02(4);
            y02Var.f42858e = c2557a3;
            VarHandle.storeStoreFence();
            ((Job) element).mo15326K(y02Var);
            c2553a = c2553a2;
        }
        c2526a.f21838e = c2553a;
        VarHandle.storeStoreFence();
        xy5Var.f42832g = c2526a;
        List<Pair> m20572s = wm3.m20572s(linkedHashMap);
        int m19855a = um3.m19855a(ok0.m17613p(m20572s, 10));
        if (m19855a < 16) {
            m19855a = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m19855a);
        for (Pair pair : m20572s) {
            linkedHashMap2.put((String) pair.f27293d, ((Function1) pair.f27294e).invoke(xy5Var));
        }
        bz0 bz0Var = new bz0();
        bz0Var.f8312a = linkedHashMap2;
        l81 l81Var2 = uy5.f39962c;
        LogLevel logLevel4 = LogLevel.f21822d;
        if (logLevel4.compareTo((LogLevel) l81Var2.f29936e) >= 0) {
            l81Var2.m15861F(logLevel4, null, "PluginManager initialized with plugins: " + linkedHashMap2.keySet());
        }
        VarHandle.storeStoreFence();
        xy5Var.f42833h = bz0Var;
        Iterator it = linkedHashMap2.values().iterator();
        while (it.hasNext()) {
            ((C2522d) ((vk3) it.next())).m12818h();
        }
        VarHandle.storeStoreFence();
        return xy5Var;
    }

    private static final Unit supabaseClient_delegate$lambda$0$0$0(C3674sd c3674sd) {
        c3674sd.getClass();
        wy5 wy5Var = new wy5(1);
        c3674sd.getClass();
        c3674sd.f37459a = wy5Var;
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit supabaseClient_delegate$lambda$0$0$0$0(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.getClass();
        SSLSocketFactory m18032d = pq0.f34873a.m18032d();
        if (m18032d != null) {
            httpsURLConnection.setSSLSocketFactory(m18032d);
        }
        return Unit.f27308a;
    }

    private static final Unit supabaseClient_delegate$lambda$0$0$1(SupabaseManager supabaseManager, C3569pt c3569pt) {
        c3569pt.getClass();
        c3569pt.f34917b = (si5) supabaseManager.sessionManagerProvider.get();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateUserMetadata$lambda$1(String str, String str2, String str3, al6 al6Var) {
        al6Var.getClass();
        bz0 bz0Var = new bz0(1);
        v27.m19933M(bz0Var, "full_name", str);
        v27.m19933M(bz0Var, "first_name", str2);
        v27.m19933M(bz0Var, "last_name", str3);
        al6Var.f620e = bz0Var.m2786a();
        return Unit.f27308a;
    }

    public final SharedFlow<InterfaceC2381fu> getAuthEventsFlow() {
        return ((C2522d) np3.m17089E(getSupabaseClient())).f21804g;
    }

    public final xk6 getCurrentSession() {
        return np3.m17089E(getSupabaseClient()).m12813b();
    }

    public final StateFlow<dj5> getSessionStatusFlow() {
        return ((C2522d) np3.m17089E(getSupabaseClient())).f21802e;
    }

    public final boolean isSessionSuspendedByLifecycle() {
        boolean isSuspendedByLifecycle;
        isSuspendedByLifecycle = SupabaseManagerKt.isSuspendedByLifecycle(np3.m17089E(getSupabaseClient()));
        return isSuspendedByLifecycle;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onAuthSuccess(String str, String str2, nv0<? super Unit> nv0Var) {
        SupabaseManager$onAuthSuccess$1 supabaseManager$onAuthSuccess$1;
        Object obj;
        int i;
        String str3;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        try {
            if (nv0Var instanceof SupabaseManager$onAuthSuccess$1) {
                supabaseManager$onAuthSuccess$1 = (SupabaseManager$onAuthSuccess$1) nv0Var;
                int i2 = supabaseManager$onAuthSuccess$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    supabaseManager$onAuthSuccess$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = supabaseManager$onAuthSuccess$1.result;
                    obj = CoroutineSingletons.f27361d;
                    i = supabaseManager$onAuthSuccess$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#gRPC received access token [REDACTED]");
                        Mutex mutex3 = this.sessionMutex;
                        supabaseManager$onAuthSuccess$1.L$0 = str;
                        supabaseManager$onAuthSuccess$1.L$1 = str2;
                        supabaseManager$onAuthSuccess$1.L$2 = mutex3;
                        supabaseManager$onAuthSuccess$1.label = 1;
                        if (mutex3.mo15604g(supabaseManager$onAuthSuccess$1) != obj) {
                            str3 = str;
                            mutex = mutex3;
                        }
                        return obj;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = (Mutex) supabaseManager$onAuthSuccess$1.L$2;
                        try {
                            AbstractC3244b.m14748b(obj2);
                            mutex2.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    mutex = (Mutex) supabaseManager$onAuthSuccess$1.L$2;
                    str2 = (String) supabaseManager$onAuthSuccess$1.L$1;
                    str3 = (String) supabaseManager$onAuthSuccess$1.L$0;
                    AbstractC3244b.m14748b(obj2);
                    this.authEpoch.incrementAndGet();
                    supabaseManager$onAuthSuccess$1.L$0 = null;
                    supabaseManager$onAuthSuccess$1.L$1 = null;
                    supabaseManager$onAuthSuccess$1.L$2 = mutex;
                    supabaseManager$onAuthSuccess$1.label = 2;
                    if (importAuthTokenLocked(str3, str2, supabaseManager$onAuthSuccess$1) != obj) {
                        mutex2 = mutex;
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    }
                    return obj;
                }
            }
            this.authEpoch.incrementAndGet();
            supabaseManager$onAuthSuccess$1.L$0 = null;
            supabaseManager$onAuthSuccess$1.L$1 = null;
            supabaseManager$onAuthSuccess$1.L$2 = mutex;
            supabaseManager$onAuthSuccess$1.label = 2;
            if (importAuthTokenLocked(str3, str2, supabaseManager$onAuthSuccess$1) != obj) {
            }
            return obj;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
        supabaseManager$onAuthSuccess$1 = new SupabaseManager$onAuthSuccess$1(this, nv0Var);
        Object obj22 = supabaseManager$onAuthSuccess$1.result;
        obj = CoroutineSingletons.f27361d;
        i = supabaseManager$onAuthSuccess$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onSignOut(nv0<? super String> nv0Var) {
        SupabaseManager$onSignOut$1 supabaseManager$onSignOut$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object signOutLocalFirst;
        try {
            if (nv0Var instanceof SupabaseManager$onSignOut$1) {
                supabaseManager$onSignOut$1 = (SupabaseManager$onSignOut$1) nv0Var;
                int i2 = supabaseManager$onSignOut$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    supabaseManager$onSignOut$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = supabaseManager$onSignOut$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = supabaseManager$onSignOut$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.sessionMutex;
                        supabaseManager$onSignOut$1.L$0 = mutex;
                        supabaseManager$onSignOut$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) supabaseManager$onSignOut$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                String str = (String) obj;
                                mutex2.mo15605p(null);
                                return str;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) supabaseManager$onSignOut$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    this.authEpoch.incrementAndGet();
                    InterfaceC2521c m17089E = np3.m17089E(getSupabaseClient());
                    supabaseManager$onSignOut$1.L$0 = mutex;
                    supabaseManager$onSignOut$1.label = 2;
                    signOutLocalFirst = SupabaseManagerKt.signOutLocalFirst(m17089E, supabaseManager$onSignOut$1);
                    if (signOutLocalFirst != coroutineSingletons) {
                        Mutex mutex4 = mutex;
                        obj = signOutLocalFirst;
                        mutex2 = mutex4;
                        String str2 = (String) obj;
                        mutex2.mo15605p(null);
                        return str2;
                    }
                    return coroutineSingletons;
                }
            }
            this.authEpoch.incrementAndGet();
            InterfaceC2521c m17089E2 = np3.m17089E(getSupabaseClient());
            supabaseManager$onSignOut$1.L$0 = mutex;
            supabaseManager$onSignOut$1.label = 2;
            signOutLocalFirst = SupabaseManagerKt.signOutLocalFirst(m17089E2, supabaseManager$onSignOut$1);
            if (signOutLocalFirst != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        supabaseManager$onSignOut$1 = new SupabaseManager$onSignOut$1(this, nv0Var);
        Object obj2 = supabaseManager$onSignOut$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = supabaseManager$onSignOut$1.label;
        if (i != 0) {
        }
    }

    public final Object refreshSession(boolean z, nv0<? super Unit> nv0Var) {
        Object refreshSessionGuarded = SupabaseManagerKt.refreshSessionGuarded(np3.m17089E(getSupabaseClient()), z, this.authEpoch, this.sessionMutex, nv0Var);
        return refreshSessionGuarded == CoroutineSingletons.f27361d ? refreshSessionGuarded : Unit.f27308a;
    }

    public final Object revokeSession(String str, nv0<? super Unit> nv0Var) {
        Object revokeSessionBestEffort = SupabaseManagerKt.revokeSessionBestEffort(np3.m17089E(getSupabaseClient()), str, nv0Var);
        return revokeSessionBestEffort == CoroutineSingletons.f27361d ? revokeSessionBestEffort : Unit.f27308a;
    }

    public final void stopAutoRefresh() {
        ((C2522d) np3.m17089E(getSupabaseClient())).m12824n();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateUserMetadata(String str, String str2, nv0<? super Unit> nv0Var) {
        SupabaseManager$updateUserMetadata$1 supabaseManager$updateUserMetadata$1;
        int i;
        if (nv0Var instanceof SupabaseManager$updateUserMetadata$1) {
            supabaseManager$updateUserMetadata$1 = (SupabaseManager$updateUserMetadata$1) nv0Var;
            int i2 = supabaseManager$updateUserMetadata$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseManager$updateUserMetadata$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supabaseManager$updateUserMetadata$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseManager$updateUserMetadata$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    List m14801j = C3246b.m14801j(str, str2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : m14801j) {
                        if (!StringsKt.m15169N((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    String m14762S = CollectionsKt.m14762S(arrayList, " ", null, null, null, 62);
                    InterfaceC2521c m17089E = np3.m17089E(getSupabaseClient());
                    jy1 jy1Var = new jy1(2);
                    jy1Var.f26446e = m14762S;
                    jy1Var.f26447i = str;
                    jy1Var.f26448v = str2;
                    VarHandle.storeStoreFence();
                    supabaseManager$updateUserMetadata$1.L$0 = null;
                    supabaseManager$updateUserMetadata$1.L$1 = null;
                    supabaseManager$updateUserMetadata$1.L$2 = null;
                    supabaseManager$updateUserMetadata$1.label = 1;
                    if (((C2522d) m17089E).m12825o(true, jy1Var, supabaseManager$updateUserMetadata$1) == coroutineSingletons) {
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
        supabaseManager$updateUserMetadata$1 = new SupabaseManager$updateUserMetadata$1(this, nv0Var);
        Object obj3 = supabaseManager$updateUserMetadata$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseManager$updateUserMetadata$1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    public final void warmup() {
        getSupabaseClient();
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManagerKt$refreshSessionGuarded$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManagerKt", m19201f = "SupabaseManager.kt", m19202l = {195, 197, 262, 207}, m19203m = "refreshSessionGuarded", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManagerKt$refreshSessionGuarded$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    public SupabaseManagerKt$refreshSessionGuarded$1(nv0<? super SupabaseManagerKt$refreshSessionGuarded$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SupabaseManagerKt.refreshSessionGuarded(null, false, null, null, this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManagerKt$refreshSessionRetryingLostResponse$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManagerKt", m19201f = "SupabaseManager.kt", m19202l = {247, 254}, m19203m = "refreshSessionRetryingLostResponse", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManagerKt$refreshSessionRetryingLostResponse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public SupabaseManagerKt$refreshSessionRetryingLostResponse$1(nv0<? super SupabaseManagerKt$refreshSessionRetryingLostResponse$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object refreshSessionRetryingLostResponse;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        refreshSessionRetryingLostResponse = SupabaseManagerKt.refreshSessionRetryingLostResponse(null, null, this);
        return refreshSessionRetryingLostResponse;
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManagerKt$revokeSessionBestEffort$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManagerKt", m19201f = "SupabaseManager.kt", m19202l = {227}, m19203m = "revokeSessionBestEffort", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManagerKt$revokeSessionBestEffort$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public SupabaseManagerKt$revokeSessionBestEffort$1(nv0<? super SupabaseManagerKt$revokeSessionBestEffort$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SupabaseManagerKt.revokeSessionBestEffort(null, null, this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManagerKt$signOutLocalFirst$1.java =====
package com.wispr.supabase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.supabase.SupabaseManagerKt", m19201f = "SupabaseManager.kt", m19202l = {215}, m19203m = "signOutLocalFirst", m19204v = 2)
/* loaded from: classes3.dex */
public final class SupabaseManagerKt$signOutLocalFirst$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public SupabaseManagerKt$signOutLocalFirst$1(nv0<? super SupabaseManagerKt$signOutLocalFirst$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SupabaseManagerKt.signOutLocalFirst(null, this);
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManagerKt.java =====
package com.wispr.supabase;

import com.wispr.util.FlowLoggerKt;
import io.github.jan.supabase.auth.C2522d;
import io.github.jan.supabase.auth.InterfaceC2521c;
import io.github.jan.supabase.auth.SignOutScope;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import p000.aj5;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.ra0;
import p000.si5;
import p000.ui5;
import p000.xk6;
import p000.yl3;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\b\u0010\t\u001a\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u000f\"\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14736d2 = {"Lio/github/jan/supabase/auth/c;", "", "allowResume", "Ljava/util/concurrent/atomic/AtomicInteger;", "authEpoch", "Lkotlinx/coroutines/sync/Mutex;", "sessionMutex", "", "refreshSessionGuarded", "(Lio/github/jan/supabase/auth/c;ZLjava/util/concurrent/atomic/AtomicInteger;Lkotlinx/coroutines/sync/Mutex;Lnv0;)Ljava/lang/Object;", "", "signOutLocalFirst", "(Lio/github/jan/supabase/auth/c;Lnv0;)Ljava/lang/Object;", "accessToken", "revokeSessionBestEffort", "(Lio/github/jan/supabase/auth/c;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "isSuspendedByLifecycle", "(Lio/github/jan/supabase/auth/c;)Z", "refreshToken", "Lxk6;", "refreshSessionRetryingLostResponse", "REFRESH_TAG", "Ljava/lang/String;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SupabaseManagerKt {
    private static final String REFRESH_TAG = "SupabaseManager";

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSuspendedByLifecycle(InterfaceC2521c interfaceC2521c) {
        return (((C2522d) interfaceC2521c).f21802e.getValue() instanceof aj5) && !((C2522d) interfaceC2521c).m12819i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d3, code lost:
    
        if (r2 == r1) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0187 A[Catch: all -> 0x013a, TRY_ENTER, TryCatch #1 {all -> 0x013a, blocks: (B:26:0x011e, B:32:0x0129, B:34:0x0131, B:36:0x0137, B:37:0x013e, B:43:0x014a, B:47:0x015d, B:28:0x0187, B:29:0x018e), top: B:25:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object refreshSessionGuarded(InterfaceC2521c interfaceC2521c, boolean z, AtomicInteger atomicInteger, Mutex mutex, nv0<? super Unit> nv0Var) {
        SupabaseManagerKt$refreshSessionGuarded$1 supabaseManagerKt$refreshSessionGuarded$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        int i2;
        xk6 m12813b;
        Object loadSession;
        Object refreshSessionRetryingLostResponse;
        InterfaceC2521c interfaceC2521c2;
        int i3;
        AtomicInteger atomicInteger2;
        Mutex mutex2;
        xk6 xk6Var;
        Mutex mutex3;
        if (nv0Var instanceof SupabaseManagerKt$refreshSessionGuarded$1) {
            supabaseManagerKt$refreshSessionGuarded$1 = (SupabaseManagerKt$refreshSessionGuarded$1) nv0Var;
            int i4 = supabaseManagerKt$refreshSessionGuarded$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                supabaseManagerKt$refreshSessionGuarded$1.label = i4 - Integer.MIN_VALUE;
                Object obj = supabaseManagerKt$refreshSessionGuarded$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseManagerKt$refreshSessionGuarded$1.label;
                int i5 = 1;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    i2 = atomicInteger.get();
                    m12813b = interfaceC2521c.m12813b();
                    if (m12813b == null) {
                        if (z && isSuspendedByLifecycle(interfaceC2521c)) {
                            si5 si5Var = ((C2522d) interfaceC2521c).f21806i;
                            supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c;
                            supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
                            supabaseManagerKt$refreshSessionGuarded$1.L$2 = mutex;
                            supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                            supabaseManagerKt$refreshSessionGuarded$1.I$0 = i2;
                            supabaseManagerKt$refreshSessionGuarded$1.label = 1;
                            loadSession = si5Var.loadSession(supabaseManagerKt$refreshSessionGuarded$1);
                        } else {
                            m12813b = null;
                            if (m12813b == null) {
                                ra0.m18551p("No session to refresh");
                                return null;
                            }
                        }
                    }
                    String str = m12813b.f42503b;
                    supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c;
                    supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
                    supabaseManagerKt$refreshSessionGuarded$1.L$2 = mutex;
                    supabaseManagerKt$refreshSessionGuarded$1.L$3 = m12813b;
                    supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                    supabaseManagerKt$refreshSessionGuarded$1.I$0 = i2;
                    supabaseManagerKt$refreshSessionGuarded$1.label = 2;
                    refreshSessionRetryingLostResponse = refreshSessionRetryingLostResponse(interfaceC2521c, str, supabaseManagerKt$refreshSessionGuarded$1);
                    if (refreshSessionRetryingLostResponse != coroutineSingletons) {
                        interfaceC2521c2 = interfaceC2521c;
                        i3 = i2;
                        obj = refreshSessionRetryingLostResponse;
                        xk6 xk6Var2 = (xk6) obj;
                        supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c2;
                        supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
                        supabaseManagerKt$refreshSessionGuarded$1.L$2 = null;
                        supabaseManagerKt$refreshSessionGuarded$1.L$3 = m12813b;
                        supabaseManagerKt$refreshSessionGuarded$1.L$4 = xk6Var2;
                        supabaseManagerKt$refreshSessionGuarded$1.L$5 = mutex;
                        supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                        supabaseManagerKt$refreshSessionGuarded$1.I$0 = i3;
                        supabaseManagerKt$refreshSessionGuarded$1.label = 3;
                        if (mutex.mo15604g(supabaseManagerKt$refreshSessionGuarded$1) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i == 1) {
                    int i6 = supabaseManagerKt$refreshSessionGuarded$1.I$0;
                    z = supabaseManagerKt$refreshSessionGuarded$1.Z$0;
                    mutex = (Mutex) supabaseManagerKt$refreshSessionGuarded$1.L$2;
                    atomicInteger = (AtomicInteger) supabaseManagerKt$refreshSessionGuarded$1.L$1;
                    InterfaceC2521c interfaceC2521c3 = (InterfaceC2521c) supabaseManagerKt$refreshSessionGuarded$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    i2 = i6;
                    interfaceC2521c = interfaceC2521c3;
                    loadSession = obj;
                } else {
                    if (i == 2) {
                        i3 = supabaseManagerKt$refreshSessionGuarded$1.I$0;
                        z = supabaseManagerKt$refreshSessionGuarded$1.Z$0;
                        xk6 xk6Var3 = (xk6) supabaseManagerKt$refreshSessionGuarded$1.L$3;
                        mutex = (Mutex) supabaseManagerKt$refreshSessionGuarded$1.L$2;
                        AtomicInteger atomicInteger3 = (AtomicInteger) supabaseManagerKt$refreshSessionGuarded$1.L$1;
                        interfaceC2521c2 = (InterfaceC2521c) supabaseManagerKt$refreshSessionGuarded$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        m12813b = xk6Var3;
                        atomicInteger = atomicInteger3;
                        xk6 xk6Var22 = (xk6) obj;
                        supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c2;
                        supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
                        supabaseManagerKt$refreshSessionGuarded$1.L$2 = null;
                        supabaseManagerKt$refreshSessionGuarded$1.L$3 = m12813b;
                        supabaseManagerKt$refreshSessionGuarded$1.L$4 = xk6Var22;
                        supabaseManagerKt$refreshSessionGuarded$1.L$5 = mutex;
                        supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                        supabaseManagerKt$refreshSessionGuarded$1.I$0 = i3;
                        supabaseManagerKt$refreshSessionGuarded$1.label = 3;
                        if (mutex.mo15604g(supabaseManagerKt$refreshSessionGuarded$1) != coroutineSingletons) {
                            atomicInteger2 = atomicInteger;
                            mutex2 = mutex;
                            xk6Var = xk6Var22;
                            if (atomicInteger2.get() == i3) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex3 = (Mutex) supabaseManagerKt$refreshSessionGuarded$1.L$5;
                        try {
                            AbstractC3244b.m14748b(obj);
                            mutex3.mo15605p(null);
                            return Unit.f27308a;
                        } catch (Throwable th) {
                            th = th;
                            mutex3.mo15605p(null);
                            throw th;
                        }
                    }
                    i3 = supabaseManagerKt$refreshSessionGuarded$1.I$0;
                    z = supabaseManagerKt$refreshSessionGuarded$1.Z$0;
                    mutex2 = (Mutex) supabaseManagerKt$refreshSessionGuarded$1.L$5;
                    xk6Var = (xk6) supabaseManagerKt$refreshSessionGuarded$1.L$4;
                    m12813b = (xk6) supabaseManagerKt$refreshSessionGuarded$1.L$3;
                    atomicInteger2 = (AtomicInteger) supabaseManagerKt$refreshSessionGuarded$1.L$1;
                    interfaceC2521c2 = (InterfaceC2521c) supabaseManagerKt$refreshSessionGuarded$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    try {
                        if (atomicInteger2.get() == i3) {
                            throw new IllegalStateException("Signed in or out during the refresh");
                        }
                        try {
                            if (!(((C2522d) interfaceC2521c2).f21802e.getValue() instanceof aj5)) {
                                xk6 m12813b2 = interfaceC2521c2.m12813b();
                                if (!Intrinsics.m14858c(m12813b2 != null ? m12813b2.f42503b : null, m12813b.f42503b)) {
                                    i5 = 0;
                                }
                            }
                            if (i5 == 0) {
                                FlowLoggerKt.logd(REFRESH_TAG, "#auth refresh superseded; keeping the SDK's session");
                                Unit unit = Unit.f27308a;
                                mutex2.mo15605p(null);
                                return unit;
                            }
                            C2522d c2522d = (C2522d) interfaceC2521c2;
                            boolean m12819i = c2522d.m12819i();
                            ui5 ui5Var = new ui5(m12813b);
                            supabaseManagerKt$refreshSessionGuarded$1.L$0 = null;
                            supabaseManagerKt$refreshSessionGuarded$1.L$1 = null;
                            supabaseManagerKt$refreshSessionGuarded$1.L$2 = null;
                            supabaseManagerKt$refreshSessionGuarded$1.L$3 = null;
                            supabaseManagerKt$refreshSessionGuarded$1.L$4 = null;
                            supabaseManagerKt$refreshSessionGuarded$1.L$5 = mutex2;
                            supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                            supabaseManagerKt$refreshSessionGuarded$1.I$0 = i3;
                            supabaseManagerKt$refreshSessionGuarded$1.I$1 = i5;
                            supabaseManagerKt$refreshSessionGuarded$1.label = 4;
                            if (c2522d.m12817g(xk6Var, m12819i, ui5Var, supabaseManagerKt$refreshSessionGuarded$1) != coroutineSingletons) {
                                mutex3 = mutex2;
                                mutex3.mo15605p(null);
                                return Unit.f27308a;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex3 = mutex2;
                            mutex3.mo15605p(null);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                m12813b = (xk6) loadSession;
                if (m12813b == null) {
                }
                String str2 = m12813b.f42503b;
                supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c;
                supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
                supabaseManagerKt$refreshSessionGuarded$1.L$2 = mutex;
                supabaseManagerKt$refreshSessionGuarded$1.L$3 = m12813b;
                supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
                supabaseManagerKt$refreshSessionGuarded$1.I$0 = i2;
                supabaseManagerKt$refreshSessionGuarded$1.label = 2;
                refreshSessionRetryingLostResponse = refreshSessionRetryingLostResponse(interfaceC2521c, str2, supabaseManagerKt$refreshSessionGuarded$1);
                if (refreshSessionRetryingLostResponse != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
        }
        supabaseManagerKt$refreshSessionGuarded$1 = new SupabaseManagerKt$refreshSessionGuarded$1(nv0Var);
        Object obj2 = supabaseManagerKt$refreshSessionGuarded$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = supabaseManagerKt$refreshSessionGuarded$1.label;
        int i52 = 1;
        if (i != 0) {
        }
        m12813b = (xk6) loadSession;
        if (m12813b == null) {
        }
        String str22 = m12813b.f42503b;
        supabaseManagerKt$refreshSessionGuarded$1.L$0 = interfaceC2521c;
        supabaseManagerKt$refreshSessionGuarded$1.L$1 = atomicInteger;
        supabaseManagerKt$refreshSessionGuarded$1.L$2 = mutex;
        supabaseManagerKt$refreshSessionGuarded$1.L$3 = m12813b;
        supabaseManagerKt$refreshSessionGuarded$1.Z$0 = z;
        supabaseManagerKt$refreshSessionGuarded$1.I$0 = i2;
        supabaseManagerKt$refreshSessionGuarded$1.label = 2;
        refreshSessionRetryingLostResponse = refreshSessionRetryingLostResponse(interfaceC2521c, str22, supabaseManagerKt$refreshSessionGuarded$1);
        if (refreshSessionRetryingLostResponse != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:15|16))(2:17|18))(3:22|23|(2:25|26)(1:27))|19|20))|35|6|7|(0)(0)|19|20|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.supabase.SupabaseManagerKt.REFRESH_TAG, p000.db0.m9160j("#auth refresh transport failure type=", p000.f35.f17688a.getOrCreateKotlinClass(r9.getClass()).getSimpleName(), "; retrying once"), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 2;
        r9 = ((io.github.jan.supabase.auth.C2522d) r7).m12822l(r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r9 != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object refreshSessionRetryingLostResponse(InterfaceC2521c interfaceC2521c, String str, nv0<? super xk6> nv0Var) {
        SupabaseManagerKt$refreshSessionRetryingLostResponse$1 supabaseManagerKt$refreshSessionRetryingLostResponse$1;
        int i;
        if (nv0Var instanceof SupabaseManagerKt$refreshSessionRetryingLostResponse$1) {
            supabaseManagerKt$refreshSessionRetryingLostResponse$1 = (SupabaseManagerKt$refreshSessionRetryingLostResponse$1) nv0Var;
            int i2 = supabaseManagerKt$refreshSessionRetryingLostResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseManagerKt$refreshSessionRetryingLostResponse$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supabaseManagerKt$refreshSessionRetryingLostResponse$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseManagerKt$refreshSessionRetryingLostResponse$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    supabaseManagerKt$refreshSessionRetryingLostResponse$1.L$0 = interfaceC2521c;
                    supabaseManagerKt$refreshSessionRetryingLostResponse$1.L$1 = str;
                    supabaseManagerKt$refreshSessionRetryingLostResponse$1.label = 1;
                    C2522d c2522d = (C2522d) interfaceC2521c;
                    Object m12822l = c2522d.m12822l(str, supabaseManagerKt$refreshSessionRetryingLostResponse$1);
                    if (m12822l == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = m12822l;
                    interfaceC2521c = c2522d;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return (xk6) obj;
                    }
                    str = (String) supabaseManagerKt$refreshSessionRetryingLostResponse$1.L$1;
                    interfaceC2521c = (InterfaceC2521c) supabaseManagerKt$refreshSessionRetryingLostResponse$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                return (xk6) obj;
            }
        }
        supabaseManagerKt$refreshSessionRetryingLostResponse$1 = new SupabaseManagerKt$refreshSessionRetryingLostResponse$1(nv0Var);
        Object obj2 = supabaseManagerKt$refreshSessionRetryingLostResponse$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseManagerKt$refreshSessionRetryingLostResponse$1.label;
        if (i != 0) {
        }
        return (xk6) obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|27|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0030, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.supabase.SupabaseManagerKt.REFRESH_TAG, p000.db0.m9159i("#auth: server sign out failed after the local one: type=", p000.f35.f17688a.getOrCreateKotlinClass(r5.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object revokeSessionBestEffort(InterfaceC2521c interfaceC2521c, String str, nv0<? super Unit> nv0Var) {
        SupabaseManagerKt$revokeSessionBestEffort$1 supabaseManagerKt$revokeSessionBestEffort$1;
        int i;
        if (nv0Var instanceof SupabaseManagerKt$revokeSessionBestEffort$1) {
            supabaseManagerKt$revokeSessionBestEffort$1 = (SupabaseManagerKt$revokeSessionBestEffort$1) nv0Var;
            int i2 = supabaseManagerKt$revokeSessionBestEffort$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                supabaseManagerKt$revokeSessionBestEffort$1.label = i2 - Integer.MIN_VALUE;
                Object obj = supabaseManagerKt$revokeSessionBestEffort$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = supabaseManagerKt$revokeSessionBestEffort$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    yl3 yl3Var = ((C2522d) interfaceC2521c).f21809l;
                    SignOutScope[] signOutScopeArr = SignOutScope.f21793d;
                    supabaseManagerKt$revokeSessionBestEffort$1.L$0 = null;
                    supabaseManagerKt$revokeSessionBestEffort$1.L$1 = null;
                    supabaseManagerKt$revokeSessionBestEffort$1.label = 1;
                    if (yl3Var.m21298v(str, supabaseManagerKt$revokeSessionBestEffort$1) == coroutineSingletons) {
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
        supabaseManagerKt$revokeSessionBestEffort$1 = new SupabaseManagerKt$revokeSessionBestEffort$1(nv0Var);
        Object obj2 = supabaseManagerKt$revokeSessionBestEffort$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseManagerKt$revokeSessionBestEffort$1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object signOutLocalFirst(InterfaceC2521c interfaceC2521c, nv0<? super String> nv0Var) {
        SupabaseManagerKt$signOutLocalFirst$1 supabaseManagerKt$signOutLocalFirst$1;
        int i;
        Exception e;
        String str;
        try {
            if (nv0Var instanceof SupabaseManagerKt$signOutLocalFirst$1) {
                supabaseManagerKt$signOutLocalFirst$1 = (SupabaseManagerKt$signOutLocalFirst$1) nv0Var;
                int i2 = supabaseManagerKt$signOutLocalFirst$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    supabaseManagerKt$signOutLocalFirst$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = supabaseManagerKt$signOutLocalFirst$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = supabaseManagerKt$signOutLocalFirst$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        xk6 m12813b = interfaceC2521c.m12813b();
                        String str2 = m12813b != null ? m12813b.f42502a : null;
                        try {
                            supabaseManagerKt$signOutLocalFirst$1.L$0 = null;
                            supabaseManagerKt$signOutLocalFirst$1.L$1 = str2;
                            supabaseManagerKt$signOutLocalFirst$1.label = 1;
                            return ((C2522d) interfaceC2521c).m12816f(supabaseManagerKt$signOutLocalFirst$1) == coroutineSingletons ? coroutineSingletons : str2;
                        } catch (Exception e2) {
                            String str3 = str2;
                            e = e2;
                            str = str3;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = (String) supabaseManagerKt$signOutLocalFirst$1.L$1;
                        try {
                            AbstractC3244b.m14748b(obj);
                            return str;
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                    FlowLoggerKt.logw$default(REFRESH_TAG, db0.m9159i("#auth: clearSession failed on sign-out: type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                    return str;
                }
            }
            if (i != 0) {
            }
            FlowLoggerKt.logw$default(REFRESH_TAG, db0.m9159i("#auth: clearSession failed on sign-out: type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            return str;
        } catch (CancellationException e4) {
            throw e4;
        }
        supabaseManagerKt$signOutLocalFirst$1 = new SupabaseManagerKt$signOutLocalFirst$1(nv0Var);
        Object obj2 = supabaseManagerKt$signOutLocalFirst$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = supabaseManagerKt$signOutLocalFirst$1.label;
    }
}

// ===== FILE: com/wispr/supabase/SupabaseManager_Factory.java =====
package com.wispr.supabase;

import p000.xw4;
import p000.yw4;

/* loaded from: classes3.dex */
public final class SupabaseManager_Factory implements xw4 {
    private final xw4 sessionManagerProvider;

    private SupabaseManager_Factory(xw4 xw4Var) {
        this.sessionManagerProvider = xw4Var;
    }

    public static SupabaseManager_Factory create(xw4 xw4Var) {
        return new SupabaseManager_Factory(xw4Var);
    }

    public static SupabaseManager newInstance(yw4 yw4Var) {
        return new SupabaseManager(yw4Var);
    }

    @Override // p000.yw4
    public SupabaseManager get() {
        return newInstance(this.sessionManagerProvider);
    }
}
