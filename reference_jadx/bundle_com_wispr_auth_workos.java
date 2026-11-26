
// ===== FILE: com/wispr/auth/workos/C1773c.java =====
package com.wispr.auth.workos;

import com.wispr.auth.RefreshCause;
import com.wispr.auth.workos.InterfaceC1772b;
import com.wispr.flow.openapi.models.WorkOSSessionMigrateResponse;
import com.wispr.flowapp.navigation.AppNavViewModel;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Objects;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.C3324a;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.AbstractC3362b;
import kotlinx.serialization.json.C3363c;
import p000.bh5;
import p000.db7;
import p000.gv2;
import p000.u55;
import p000.u73;
import p000.vt3;
import p000.vv2;
import p000.wt3;
import p000.xp5;
import p000.xu2;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m14736d2 = {"", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "f", "(Ljava/lang/Throwable;)Z", "", "h", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "code", "Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;", CustomerIOPushNotificationHandler.BODY_KEY, "errorBody", "Lcom/wispr/auth/workos/b;", "d", "(ILcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;Ljava/lang/String;)Lcom/wispr/auth/workos/b;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "MIGRATE_BEARER_SPENT", "b", "I", "MAX_CAUSE_DEPTH", "Lxu2;", "c", "Lxu2;", "ERROR_JSON", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.c */
/* loaded from: classes2.dex */
public final class C1773c {

    /* renamed from: a */
    public static final String f12819a = "bearer_spent";

    /* renamed from: b */
    private static final int f12820b = 8;

    /* renamed from: c */
    private static final xu2 f12821c = db7.m9211a(new u73(19));

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final Unit m5712c(gv2 gv2Var) {
        gv2Var.getClass();
        gv2Var.f19760c = true;
        gv2Var.f19761d = true;
        return Unit.f27308a;
    }

    /* renamed from: d */
    public static final InterfaceC1772b m5713d(int i, WorkOSSessionMigrateResponse workOSSessionMigrateResponse, String str) {
        if (200 <= i && i < 300) {
            return (workOSSessionMigrateResponse == null || StringsKt.m15169N(workOSSessionMigrateResponse.getAccessToken())) ? new InterfaceC1772b.b("empty_success_body") : new InterfaceC1772b.c(workOSSessionMigrateResponse);
        }
        String m5714e = m5714e(str);
        return Intrinsics.m14858c(m5714e, vt3.TOKEN_NOT_MIGRATABLE) ? InterfaceC1772b.a.f12815a : Intrinsics.m14858c(m5714e, vt3.CONFLICT) ? new InterfaceC1772b.b(vt3.CONFLICT) : Intrinsics.m14858c(m5714e, vt3.RATE_LIMITED) ? new InterfaceC1772b.b(vt3.RATE_LIMITED) : Intrinsics.m14858c(m5714e, vt3.USER_NOT_FOUND) ? new InterfaceC1772b.b(vt3.USER_NOT_FOUND) : (i == 401 || i == 403) ? new InterfaceC1772b.d(xp5.m20978j(i, "unauthorized_")) : (i == 408 || i == 429 || i >= 500) ? new InterfaceC1772b.b(xp5.m20978j(i, "upstream_")) : i == 409 ? new InterfaceC1772b.b(xp5.m20978j(i, "conflict_")) : i == 404 ? new InterfaceC1772b.b(xp5.m20978j(i, "not_found_")) : new InterfaceC1772b.d(xp5.m20978j(i, "client_error_"));
    }

    /* renamed from: e */
    private static final String m5714e(String str) {
        Object m14747a;
        AbstractC3362b abstractC3362b;
        if (str == null || StringsKt.m15169N(str)) {
            return null;
        }
        try {
            u55 u55Var = Result.f27295e;
            AbstractC3362b abstractC3362b2 = (AbstractC3362b) vv2.m20276h(f12821c.m21028e(str)).get("detail");
            C3363c c3363c = abstractC3362b2 instanceof C3363c ? (C3363c) abstractC3362b2 : null;
            m14747a = (c3363c == null || (abstractC3362b = (AbstractC3362b) c3363c.get("code")) == null) ? null : vv2.m20277i(abstractC3362b).mo10297a();
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        return (String) (m14747a instanceof Result.Failure ? null : m14747a);
    }

    /* renamed from: f */
    public static final boolean m5715f(Throwable th) {
        th.getClass();
        Iterator it = C3324a.m15151s(bh5.m2531g(th, new u73(18)), 8).iterator();
        while (it.hasNext()) {
            if (((Throwable) it.next()) instanceof SpentBearerException) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Throwable m5716g(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    /* renamed from: h */
    public static final String m5717h(Throwable th) {
        th.getClass();
        for (int i = 0; th != null && i < 8; i++) {
            Objects.checkIndex(0, 7);
            if (th instanceof UnknownHostException) {
                return wt3.DNS;
            }
            if ((th instanceof ConnectException) || (th instanceof NoRouteToHostException)) {
                return "connect";
            }
            if (th instanceof SocketTimeoutException) {
                return "timeout";
            }
            if ((th instanceof SSLHandshakeException) || (th instanceof SSLPeerUnverifiedException)) {
                return wt3.TLS;
            }
            th = th.getCause();
        }
        return RefreshCause.f11831e.getLabel();
    }
}

// ===== FILE: com/wispr/auth/workos/DeviceCodeAuthClient$awaitTokens$1.java =====
package com.wispr.auth.workos;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.DeviceCodeAuthClient", m19201f = "DeviceCodeAuthClient.kt", m19202l = {44, 49, LanguageOuterClass.Language.LANGUAGE_SINHALA_VALUE, LanguageOuterClass.Language.LANGUAGE_OCCITAN_VALUE, LanguageOuterClass.Language.LANGUAGE_TURKMEN_VALUE}, m19203m = "awaitTokens", m19204v = 2)
/* loaded from: classes2.dex */
public final class DeviceCodeAuthClient$awaitTokens$1 extends ContinuationImpl {

    /* renamed from: A */
    long f12513A;

    /* renamed from: B */
    long f12514B;

    /* renamed from: L */
    long f12515L;

    /* renamed from: M */
    long f12516M;

    /* renamed from: N */
    int f12517N;

    /* renamed from: O */
    int f12518O;

    /* renamed from: P */
    /* synthetic */ Object f12519P;

    /* renamed from: Q */
    final /* synthetic */ DeviceCodeAuthClient f12520Q;

    /* renamed from: R */
    int f12521R;

    /* renamed from: d */
    Object f12522d;

    /* renamed from: e */
    Object f12523e;

    /* renamed from: i */
    Object f12524i;

    /* renamed from: v */
    long f12525v;

    /* renamed from: w */
    long f12526w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceCodeAuthClient$awaitTokens$1(DeviceCodeAuthClient deviceCodeAuthClient, nv0<? super DeviceCodeAuthClient$awaitTokens$1> nv0Var) {
        super(nv0Var);
        this.f12520Q = deviceCodeAuthClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12519P = obj;
        this.f12521R |= Integer.MIN_VALUE;
        return this.f12520Q.m5584b(null, 0L, 0L, 0L, this);
    }
}

// ===== FILE: com/wispr/auth/workos/DeviceCodeAuthClient$waitFor$1.java =====
package com.wispr.auth.workos;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.DeviceCodeAuthClient", m19201f = "DeviceCodeAuthClient.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ASSAMESE_VALUE}, m19203m = "waitFor", m19204v = 2)
/* loaded from: classes2.dex */
public final class DeviceCodeAuthClient$waitFor$1 extends ContinuationImpl {

    /* renamed from: d */
    long f12528d;

    /* renamed from: e */
    /* synthetic */ Object f12529e;

    /* renamed from: i */
    final /* synthetic */ DeviceCodeAuthClient f12530i;

    /* renamed from: v */
    int f12531v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceCodeAuthClient$waitFor$1(DeviceCodeAuthClient deviceCodeAuthClient, nv0<? super DeviceCodeAuthClient$waitFor$1> nv0Var) {
        super(nv0Var);
        this.f12530i = deviceCodeAuthClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5583f;
        this.f12529e = obj;
        this.f12531v |= Integer.MIN_VALUE;
        m5583f = this.f12530i.m5583f(0L, this);
        return m5583f;
    }
}

// ===== FILE: com/wispr/auth/workos/DeviceCodeAuthClient.java =====
package com.wispr.auth.workos;

import com.wispr.flow.openapi.apis.AuthenticationApi;
import com.wispr.flow.openapi.models.DeviceAuthResponse;
import java.util.UUID;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.DelayKt;
import p000.n55;
import p000.nv0;
import p000.ny4;
import p000.r96;
import p000.ra0;
import p000.w65;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/auth/workos/DeviceCodeAuthClient;", "", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", r96.C3625b.API, "<init>", "(Lcom/wispr/flow/openapi/apis/AuthenticationApi;)V", "", "ms", "f", "(JLnv0;)Ljava/lang/Object;", "", "attempt", "base", "cap", "d", "(IJJ)J", "Ln55;", "response", "e", "(Ln55;)Ljava/lang/Long;", "Ljava/util/UUID;", "deviceCode", "maxWaitMs", "pollIntervalMs", "maxBackoffMs", "Lcom/wispr/auth/workos/a;", "b", "(Ljava/util/UUID;JJJLnv0;)Ljava/lang/Object;", "a", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DeviceCodeAuthClient {

    /* renamed from: b */
    private static final C1760a f12510b = new C1760a(null);

    /* renamed from: c */
    @Deprecated
    public static final long f12511c = 30000;

    /* renamed from: a, reason: from kotlin metadata */
    private final AuthenticationApi api;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.workos.DeviceCodeAuthClient$b */
    public static final /* synthetic */ class C1761b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12527a;

        static {
            int[] iArr = new int[DeviceAuthResponse.Status.values().length];
            try {
                iArr[DeviceAuthResponse.Status.Complete.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceAuthResponse.Status.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceAuthResponse.Status.Timeout.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12527a = iArr;
        }
    }

    public DeviceCodeAuthClient(AuthenticationApi authenticationApi) {
        authenticationApi.getClass();
        this.api = authenticationApi;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m5580c(DeviceCodeAuthClient deviceCodeAuthClient, UUID uuid, long j, long j2, long j3, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 180000;
        }
        return deviceCodeAuthClient.m5584b(uuid, j, (i & 4) != 0 ? 2000L : j2, (i & 8) != 0 ? 15000L : j3, nv0Var);
    }

    /* renamed from: d */
    private final long m5581d(int attempt, long base, long cap) {
        long m17294f = base << ny4.m17294f(attempt - 1, 0, 5);
        return m17294f > cap ? cap : m17294f;
    }

    /* renamed from: e */
    private final Long m5582e(n55<?> response) {
        Long m20380a = w65.m20380a(response.f31929a.f33000A.m20489a("Retry-After"));
        if (m20380a != null) {
            return Long.valueOf(ny4.m17296h(m20380a.longValue() * 1000, 0L, 30000L));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5583f(long j, nv0<? super Long> nv0Var) {
        DeviceCodeAuthClient$waitFor$1 deviceCodeAuthClient$waitFor$1;
        int i;
        if (nv0Var instanceof DeviceCodeAuthClient$waitFor$1) {
            deviceCodeAuthClient$waitFor$1 = (DeviceCodeAuthClient$waitFor$1) nv0Var;
            int i2 = deviceCodeAuthClient$waitFor$1.f12531v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceCodeAuthClient$waitFor$1.f12531v = i2 - Integer.MIN_VALUE;
                Object obj = deviceCodeAuthClient$waitFor$1.f12529e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = deviceCodeAuthClient$waitFor$1.f12531v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    deviceCodeAuthClient$waitFor$1.f12528d = j;
                    deviceCodeAuthClient$waitFor$1.f12531v = 1;
                    if (DelayKt.m15300b(j, deviceCodeAuthClient$waitFor$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = deviceCodeAuthClient$waitFor$1.f12528d;
                    AbstractC3244b.m14748b(obj);
                }
                return new Long(j);
            }
        }
        deviceCodeAuthClient$waitFor$1 = new DeviceCodeAuthClient$waitFor$1(this, nv0Var);
        Object obj2 = deviceCodeAuthClient$waitFor$1.f12529e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = deviceCodeAuthClient$waitFor$1.f12531v;
        if (i != 0) {
        }
        return new Long(j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x02a8 -> B:14:0x02b4). Please report as a decompilation issue!!! */
    /* renamed from: b */
    public final java.lang.Object m5584b(java.util.UUID r30, long r31, long r33, long r35, p000.nv0<? super com.wispr.auth.workos.InterfaceC1771a> r37) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.auth.workos.DeviceCodeAuthClient.m5584b(java.util.UUID, long, long, long, nv0):java.lang.Object");
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/workos/DeviceCodeAuthClient$a;", "", "<init>", "()V", "", "MAX_RETRY_AFTER_MS", "J", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.DeviceCodeAuthClient$a */
    public static final class C1760a {
        public /* synthetic */ C1760a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1760a() {
        }
    }
}

// ===== FILE: com/wispr/auth/workos/GeneratedJsonAdapter.java =====
package com.wispr.auth.workos;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthenticateRequestJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;)V", "Luw2;", "options", "Luw2;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.WorkOsAuthenticateRequestJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<WorkOsAuthenticateRequest> {
    private final uw2 options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a("grant_type", "client_id", WorkOsAuthClient.f12577i);
        this.stringAdapter = c1694g.m4971c(String.class, EmptySet.f27313d, "grantType");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public WorkOsAuthenticateRequest fromJson(vw2 reader) {
        reader.getClass();
        reader.mo14452g();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (reader.mo14427D()) {
            int mo14429H0 = reader.mo14429H0(this.options);
            if (mo14429H0 == -1) {
                reader.mo14431J0();
                reader.mo14433K0();
            } else if (mo14429H0 == 0) {
                str = this.stringAdapter.fromJson(reader);
                if (str == null) {
                    throw fl6.m10583m("grantType", "grant_type", reader);
                }
            } else if (mo14429H0 == 1) {
                str2 = this.stringAdapter.fromJson(reader);
                if (str2 == null) {
                    throw fl6.m10583m("clientId", "client_id", reader);
                }
            } else if (mo14429H0 == 2 && (str3 = this.stringAdapter.fromJson(reader)) == null) {
                throw fl6.m10583m("refreshToken", WorkOsAuthClient.f12577i, reader);
            }
        }
        reader.mo14455w();
        if (str == null) {
            throw fl6.m10577g("grantType", "grant_type", reader);
        }
        if (str2 == null) {
            throw fl6.m10577g("clientId", "client_id", reader);
        }
        if (str3 != null) {
            return new WorkOsAuthenticateRequest(str, str2, str3);
        }
        throw fl6.m10577g("refreshToken", WorkOsAuthClient.f12577i, reader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, WorkOsAuthenticateRequest value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K("grant_type");
        this.stringAdapter.toJson(writer, (ox2) value_.getGrantType());
        writer.mo4960K("client_id");
        this.stringAdapter.toJson(writer, (ox2) value_.getClientId());
        writer.mo4960K(WorkOsAuthClient.f12577i);
        this.stringAdapter.toJson(writer, (ox2) value_.getRefreshToken());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(47);
        sb.append("GeneratedJsonAdapter(WorkOsAuthenticateRequest)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/auth/workos/InterfaceC1771a.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.pb1;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/workos/a;", "", "b", "c", "a", "Lcom/wispr/auth/workos/a$a;", "Lcom/wispr/auth/workos/a$b;", "Lcom/wispr/auth/workos/a$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.a */
/* loaded from: classes2.dex */
public interface InterfaceC1771a {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/workos/a$a;", "Lcom/wispr/auth/workos/a;", "", "reason", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/workos/a$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.a$a */
    public static final /* data */ class a implements InterfaceC1771a {

        /* renamed from: a, reason: from kotlin metadata */
        private final String reason;

        public a(String str) {
            str.getClass();
            this.reason = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5690c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.reason;
            }
            return aVar.m5692b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: b */
        public final a m5692b(String reason) {
            reason.getClass();
            return new a(reason);
        }

        /* renamed from: d */
        public final String m5693d() {
            return this.reason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.reason, ((a) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return db0.m9160j("Failed(reason=", this.reason, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/a$b;", "Lcom/wispr/auth/workos/a;", "Lpb1;", "tokens", "<init>", "(Lpb1;)V", "a", "()Lpb1;", "b", "(Lpb1;)Lcom/wispr/auth/workos/a$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpb1;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.a$b */
    public static final /* data */ class b implements InterfaceC1771a {

        /* renamed from: a, reason: from kotlin metadata */
        private final pb1 tokens;

        public b(pb1 pb1Var) {
            pb1Var.getClass();
            this.tokens = pb1Var;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5694c(b bVar, pb1 pb1Var, int i, Object obj) {
            if ((i & 1) != 0) {
                pb1Var = bVar.tokens;
            }
            return bVar.m5696b(pb1Var);
        }

        /* renamed from: a, reason: from getter */
        public final pb1 getTokens() {
            return this.tokens;
        }

        /* renamed from: b */
        public final b m5696b(pb1 tokens) {
            tokens.getClass();
            return new b(tokens);
        }

        /* renamed from: d */
        public final pb1 m5697d() {
            return this.tokens;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.tokens, ((b) other).tokens);
        }

        public int hashCode() {
            return this.tokens.hashCode();
        }

        public String toString() {
            return "Success(tokens=" + this.tokens + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/a$c;", "Lcom/wispr/auth/workos/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.a$c */
    public static final /* data */ class c implements InterfaceC1771a {

        /* renamed from: a */
        public static final c f12814a = new c();

        private c() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -1640376838;
        }

        public String toString() {
            return "TimedOut";
        }
    }
}

// ===== FILE: com/wispr/auth/workos/InterfaceC1772b.java =====
package com.wispr.auth.workos;

import com.wispr.flow.openapi.models.WorkOSSessionMigrateResponse;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/workos/b;", "", "c", "a", "b", "d", "Lcom/wispr/auth/workos/b$a;", "Lcom/wispr/auth/workos/b$b;", "Lcom/wispr/auth/workos/b$c;", "Lcom/wispr/auth/workos/b$d;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.b */
/* loaded from: classes2.dex */
public interface InterfaceC1772b {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/b$a;", "Lcom/wispr/auth/workos/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.b$a */
    public static final /* data */ class a implements InterfaceC1772b {

        /* renamed from: a */
        public static final a f12815a = new a();

        private a() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1360560725;
        }

        public String toString() {
            return "AlreadyMigrated";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/workos/b$b;", "Lcom/wispr/auth/workos/b;", "", "reason", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/workos/b$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.b$b */
    public static final /* data */ class b implements InterfaceC1772b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String reason;

        public b(String str) {
            str.getClass();
            this.reason = str;
        }

        /* renamed from: c */
        public static /* synthetic */ b m5698c(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.reason;
            }
            return bVar.m5700b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: b */
        public final b m5700b(String reason) {
            reason.getClass();
            return new b(reason);
        }

        /* renamed from: d */
        public final String m5701d() {
            return this.reason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.m14858c(this.reason, ((b) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return db0.m9160j("Retryable(reason=", this.reason, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/b$c;", "Lcom/wispr/auth/workos/b;", "Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "<init>", "(Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;)V", "a", "()Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;", "b", "(Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;)Lcom/wispr/auth/workos/b$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/flow/openapi/models/WorkOSSessionMigrateResponse;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.b$c */
    public static final /* data */ class c implements InterfaceC1772b {

        /* renamed from: a, reason: from kotlin metadata */
        private final WorkOSSessionMigrateResponse session;

        public c(WorkOSSessionMigrateResponse workOSSessionMigrateResponse) {
            workOSSessionMigrateResponse.getClass();
            this.session = workOSSessionMigrateResponse;
        }

        /* renamed from: c */
        public static /* synthetic */ c m5702c(c cVar, WorkOSSessionMigrateResponse workOSSessionMigrateResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                workOSSessionMigrateResponse = cVar.session;
            }
            return cVar.m5704b(workOSSessionMigrateResponse);
        }

        /* renamed from: a, reason: from getter */
        public final WorkOSSessionMigrateResponse getSession() {
            return this.session;
        }

        /* renamed from: b */
        public final c m5704b(WorkOSSessionMigrateResponse session) {
            session.getClass();
            return new c(session);
        }

        /* renamed from: d */
        public final WorkOSSessionMigrateResponse m5705d() {
            return this.session;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m14858c(this.session, ((c) other).session);
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Success(session=" + this.session + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/workos/b$d;", "Lcom/wispr/auth/workos/b;", "", "reason", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/workos/b$d;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.b$d */
    public static final /* data */ class d implements InterfaceC1772b {

        /* renamed from: a, reason: from kotlin metadata */
        private final String reason;

        public d(String str) {
            str.getClass();
            this.reason = str;
        }

        /* renamed from: c */
        public static /* synthetic */ d m5706c(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.reason;
            }
            return dVar.m5708b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: b */
        public final d m5708b(String reason) {
            reason.getClass();
            return new d(reason);
        }

        /* renamed from: d */
        public final String m5709d() {
            return this.reason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof d) && Intrinsics.m14858c(this.reason, ((d) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return db0.m9160j("Terminal(reason=", this.reason, ")");
        }
    }
}

// ===== FILE: com/wispr/auth/workos/InterfaceC1774d.java =====
package com.wispr.auth.workos;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.kw6;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/workos/d;", "", "c", "a", "b", "d", "Lcom/wispr/auth/workos/d$a;", "Lcom/wispr/auth/workos/d$b;", "Lcom/wispr/auth/workos/d$c;", "Lcom/wispr/auth/workos/d$d;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.d */
/* loaded from: classes2.dex */
public interface InterfaceC1774d {

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/d$a;", "Lcom/wispr/auth/workos/d;", "Lkw6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "<init>", "(Lkw6;)V", "a", "()Lkw6;", "b", "(Lkw6;)Lcom/wispr/auth/workos/d$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkw6;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.d$a */
    public static final /* data */ class a implements InterfaceC1774d {

        /* renamed from: a, reason: from kotlin metadata */
        private final kw6 session;

        public a(kw6 kw6Var) {
            kw6Var.getClass();
            this.session = kw6Var;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5718c(a aVar, kw6 kw6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                kw6Var = aVar.session;
            }
            return aVar.m5720b(kw6Var);
        }

        /* renamed from: a, reason: from getter */
        public final kw6 getSession() {
            return this.session;
        }

        /* renamed from: b */
        public final a m5720b(kw6 session) {
            session.getClass();
            return new a(session);
        }

        /* renamed from: d */
        public final kw6 m5721d() {
            return this.session;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.session, ((a) other).session);
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Adopt(session=" + this.session + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/auth/workos/d$b;", "Lcom/wispr/auth/workos/d;", "", "accessToken", "refreshToken", "userId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/auth/workos/d$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "g", "h", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.d$b */
    public static final /* data */ class b implements InterfaceC1774d {

        /* renamed from: a, reason: from kotlin metadata */
        private final String accessToken;

        /* renamed from: b, reason: from kotlin metadata */
        private final String refreshToken;

        /* renamed from: c, reason: from kotlin metadata */
        private final String userId;

        public b(String str, String str2, String str3) {
            xp5.m20991w(str, str2, str3);
            this.accessToken = str;
            this.refreshToken = str2;
            this.userId = str3;
        }

        /* renamed from: e */
        public static /* synthetic */ b m5722e(b bVar, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.accessToken;
            }
            if ((i & 2) != 0) {
                str2 = bVar.refreshToken;
            }
            if ((i & 4) != 0) {
                str3 = bVar.userId;
            }
            return bVar.m5726d(str, str2, str3);
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        /* renamed from: c, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* renamed from: d */
        public final b m5726d(String accessToken, String refreshToken, String userId) {
            accessToken.getClass();
            refreshToken.getClass();
            userId.getClass();
            return new b(accessToken, refreshToken, userId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m14858c(this.accessToken, bVar.accessToken) && Intrinsics.m14858c(this.refreshToken, bVar.refreshToken) && Intrinsics.m14858c(this.userId, bVar.userId);
        }

        /* renamed from: f */
        public final String m5727f() {
            return this.accessToken;
        }

        /* renamed from: g */
        public final String m5728g() {
            return this.refreshToken;
        }

        /* renamed from: h */
        public final String m5729h() {
            return this.userId;
        }

        public int hashCode() {
            return this.userId.hashCode() + xp5.m20974f(this.accessToken.hashCode() * 31, this.refreshToken, 31);
        }

        public String toString() {
            String str = this.accessToken;
            String str2 = this.refreshToken;
            return db0.m9165o(AbstractC2387g.m11491m("AdoptPrimary(accessToken=", str, ", refreshToken=", str2, ", userId="), this.userId, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/d$c;", "Lcom/wispr/auth/workos/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.d$c */
    public static final /* data */ class c implements InterfaceC1774d {

        /* renamed from: a */
        public static final c f12826a = new c();

        private c() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 286719199;
        }

        public String toString() {
            return "NoChange";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/d$d;", "Lcom/wispr/auth/workos/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.d$d */
    public static final /* data */ class d implements InterfaceC1774d {

        /* renamed from: a */
        public static final d f12827a = new d();

        private d() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1012736790;
        }

        public String toString() {
            return "StayOnSupabase";
        }
    }
}

// ===== FILE: com/wispr/auth/workos/InterfaceC1775e.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.auth.RefreshCause;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.kw6;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/workos/e;", "", "b", "a", "c", "d", "e", "Lcom/wispr/auth/workos/e$a;", "Lcom/wispr/auth/workos/e$b;", "Lcom/wispr/auth/workos/e$c;", "Lcom/wispr/auth/workos/e$d;", "Lcom/wispr/auth/workos/e$e;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.e */
/* loaded from: classes2.dex */
public interface InterfaceC1775e {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/e$a;", "Lcom/wispr/auth/workos/e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.e$a */
    public static final /* data */ class a implements InterfaceC1775e {

        /* renamed from: a */
        public static final a f12828a = new a();

        private a() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -2001187987;
        }

        public String toString() {
            return "NoSession";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/e$c;", "Lcom/wispr/auth/workos/e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.e$c */
    public static final /* data */ class c implements InterfaceC1775e {

        /* renamed from: a */
        public static final c f12831a = new c();

        private c() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -1876544770;
        }

        public String toString() {
            return "Superseded";
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/auth/workos/e$b;", "Lcom/wispr/auth/workos/e;", "Lkw6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "<init>", "(Lkw6;Lcom/wispr/auth/workos/WorkOsHost;)V", "a", "()Lkw6;", "b", "()Lcom/wispr/auth/workos/WorkOsHost;", "c", "(Lkw6;Lcom/wispr/auth/workos/WorkOsHost;)Lcom/wispr/auth/workos/e$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkw6;", "f", "Lcom/wispr/auth/workos/WorkOsHost;", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.e$b */
    public static final /* data */ class b implements InterfaceC1775e {

        /* renamed from: a, reason: from kotlin metadata */
        private final kw6 session;

        /* renamed from: b, reason: from kotlin metadata */
        private final WorkOsHost host;

        public b(kw6 kw6Var, WorkOsHost workOsHost) {
            kw6Var.getClass();
            this.session = kw6Var;
            this.host = workOsHost;
        }

        /* renamed from: d */
        public static /* synthetic */ b m5730d(b bVar, kw6 kw6Var, WorkOsHost workOsHost, int i, Object obj) {
            if ((i & 1) != 0) {
                kw6Var = bVar.session;
            }
            if ((i & 2) != 0) {
                workOsHost = bVar.host;
            }
            return bVar.m5733c(kw6Var, workOsHost);
        }

        /* renamed from: a, reason: from getter */
        public final kw6 getSession() {
            return this.session;
        }

        /* renamed from: b, reason: from getter */
        public final WorkOsHost getHost() {
            return this.host;
        }

        /* renamed from: c */
        public final b m5733c(kw6 session, WorkOsHost host) {
            session.getClass();
            return new b(session, host);
        }

        /* renamed from: e */
        public final WorkOsHost m5734e() {
            return this.host;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m14858c(this.session, bVar.session) && this.host == bVar.host;
        }

        /* renamed from: f */
        public final kw6 m5735f() {
            return this.session;
        }

        public int hashCode() {
            int hashCode = this.session.hashCode() * 31;
            WorkOsHost workOsHost = this.host;
            return hashCode + (workOsHost == null ? 0 : workOsHost.hashCode());
        }

        public String toString() {
            return "Rotated(session=" + this.session + ", host=" + this.host + ")";
        }

        public /* synthetic */ b(kw6 kw6Var, WorkOsHost workOsHost, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(kw6Var, (i & 2) != 0 ? null : workOsHost);
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/auth/workos/e$d;", "Lcom/wispr/auth/workos/e;", "Lcom/wispr/auth/RefreshCause;", "cause", "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "<init>", "(Lcom/wispr/auth/RefreshCause;Lcom/wispr/auth/workos/WorkOsHost;)V", "a", "()Lcom/wispr/auth/RefreshCause;", "b", "()Lcom/wispr/auth/workos/WorkOsHost;", "c", "(Lcom/wispr/auth/RefreshCause;Lcom/wispr/auth/workos/WorkOsHost;)Lcom/wispr/auth/workos/e$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/RefreshCause;", "e", "Lcom/wispr/auth/workos/WorkOsHost;", "f", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.e$d */
    public static final /* data */ class d implements InterfaceC1775e {

        /* renamed from: a, reason: from kotlin metadata */
        private final RefreshCause cause;

        /* renamed from: b, reason: from kotlin metadata */
        private final WorkOsHost host;

        public d(RefreshCause refreshCause, WorkOsHost workOsHost) {
            refreshCause.getClass();
            this.cause = refreshCause;
            this.host = workOsHost;
        }

        /* renamed from: d */
        public static /* synthetic */ d m5736d(d dVar, RefreshCause refreshCause, WorkOsHost workOsHost, int i, Object obj) {
            if ((i & 1) != 0) {
                refreshCause = dVar.cause;
            }
            if ((i & 2) != 0) {
                workOsHost = dVar.host;
            }
            return dVar.m5739c(refreshCause, workOsHost);
        }

        /* renamed from: a, reason: from getter */
        public final RefreshCause getCause() {
            return this.cause;
        }

        /* renamed from: b, reason: from getter */
        public final WorkOsHost getHost() {
            return this.host;
        }

        /* renamed from: c */
        public final d m5739c(RefreshCause cause, WorkOsHost host) {
            cause.getClass();
            return new d(cause, host);
        }

        /* renamed from: e */
        public final RefreshCause m5740e() {
            return this.cause;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return this.cause == dVar.cause && this.host == dVar.host;
        }

        /* renamed from: f */
        public final WorkOsHost m5741f() {
            return this.host;
        }

        public int hashCode() {
            int hashCode = this.cause.hashCode() * 31;
            WorkOsHost workOsHost = this.host;
            return hashCode + (workOsHost == null ? 0 : workOsHost.hashCode());
        }

        public String toString() {
            return "Terminal(cause=" + this.cause + ", host=" + this.host + ")";
        }

        public /* synthetic */ d(RefreshCause refreshCause, WorkOsHost workOsHost, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(refreshCause, (i & 2) != 0 ? null : workOsHost);
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/auth/workos/e$e;", "Lcom/wispr/auth/workos/e;", "Lcom/wispr/auth/RefreshCause;", "cause", "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "<init>", "(Lcom/wispr/auth/RefreshCause;Lcom/wispr/auth/workos/WorkOsHost;)V", "a", "()Lcom/wispr/auth/RefreshCause;", "b", "()Lcom/wispr/auth/workos/WorkOsHost;", "c", "(Lcom/wispr/auth/RefreshCause;Lcom/wispr/auth/workos/WorkOsHost;)Lcom/wispr/auth/workos/e$e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/RefreshCause;", "e", "Lcom/wispr/auth/workos/WorkOsHost;", "f", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.e$e */
    public static final /* data */ class e implements InterfaceC1775e {

        /* renamed from: a, reason: from kotlin metadata */
        private final RefreshCause cause;

        /* renamed from: b, reason: from kotlin metadata */
        private final WorkOsHost host;

        public e(RefreshCause refreshCause, WorkOsHost workOsHost) {
            refreshCause.getClass();
            this.cause = refreshCause;
            this.host = workOsHost;
        }

        /* renamed from: d */
        public static /* synthetic */ e m5742d(e eVar, RefreshCause refreshCause, WorkOsHost workOsHost, int i, Object obj) {
            if ((i & 1) != 0) {
                refreshCause = eVar.cause;
            }
            if ((i & 2) != 0) {
                workOsHost = eVar.host;
            }
            return eVar.m5745c(refreshCause, workOsHost);
        }

        /* renamed from: a, reason: from getter */
        public final RefreshCause getCause() {
            return this.cause;
        }

        /* renamed from: b, reason: from getter */
        public final WorkOsHost getHost() {
            return this.host;
        }

        /* renamed from: c */
        public final e m5745c(RefreshCause cause, WorkOsHost host) {
            cause.getClass();
            return new e(cause, host);
        }

        /* renamed from: e */
        public final RefreshCause m5746e() {
            return this.cause;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof e)) {
                return false;
            }
            e eVar = (e) other;
            return this.cause == eVar.cause && this.host == eVar.host;
        }

        /* renamed from: f */
        public final WorkOsHost m5747f() {
            return this.host;
        }

        public int hashCode() {
            int hashCode = this.cause.hashCode() * 31;
            WorkOsHost workOsHost = this.host;
            return hashCode + (workOsHost == null ? 0 : workOsHost.hashCode());
        }

        public String toString() {
            return "Transient(cause=" + this.cause + ", host=" + this.host + ")";
        }

        public /* synthetic */ e(RefreshCause refreshCause, WorkOsHost workOsHost, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(refreshCause, (i & 2) != 0 ? null : workOsHost);
        }
    }
}

// ===== FILE: com/wispr/auth/workos/InterfaceC1776f.java =====
package com.wispr.auth.workos;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.kw6;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/auth/workos/f;", "", "b", "a", "c", "Lcom/wispr/auth/workos/f$a;", "Lcom/wispr/auth/workos/f$b;", "Lcom/wispr/auth/workos/f$c;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.auth.workos.f */
/* loaded from: classes2.dex */
public interface InterfaceC1776f {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/auth/workos/f$a;", "Lcom/wispr/auth/workos/f;", "", "accessToken", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Lcom/wispr/auth/workos/f$a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.f$a */
    public static final /* data */ class a implements InterfaceC1776f {

        /* renamed from: a, reason: from kotlin metadata */
        private final String accessToken;

        public a(String str) {
            str.getClass();
            this.accessToken = str;
        }

        /* renamed from: c */
        public static /* synthetic */ a m5748c(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.accessToken;
            }
            return aVar.m5750b(str);
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* renamed from: b */
        public final a m5750b(String accessToken) {
            accessToken.getClass();
            return new a(accessToken);
        }

        /* renamed from: d */
        public final String m5751d() {
            return this.accessToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m14858c(this.accessToken, ((a) other).accessToken);
        }

        public int hashCode() {
            return this.accessToken.hashCode();
        }

        public String toString() {
            return db0.m9160j("Bridge(accessToken=", this.accessToken, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/f$b;", "Lcom/wispr/auth/workos/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.f$b */
    public static final /* data */ class b implements InterfaceC1776f {

        /* renamed from: a */
        public static final b f12837a = new b();

        private b() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 783595736;
        }

        public String toString() {
            return "None";
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/f$c;", "Lcom/wispr/auth/workos/f;", "Lkw6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "<init>", "(Lkw6;)V", "a", "()Lkw6;", "b", "(Lkw6;)Lcom/wispr/auth/workos/f$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkw6;", "d", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.f$c */
    public static final /* data */ class c implements InterfaceC1776f {

        /* renamed from: a, reason: from kotlin metadata */
        private final kw6 session;

        public c(kw6 kw6Var) {
            kw6Var.getClass();
            this.session = kw6Var;
        }

        /* renamed from: c */
        public static /* synthetic */ c m5752c(c cVar, kw6 kw6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                kw6Var = cVar.session;
            }
            return cVar.m5754b(kw6Var);
        }

        /* renamed from: a, reason: from getter */
        public final kw6 getSession() {
            return this.session;
        }

        /* renamed from: b */
        public final c m5754b(kw6 session) {
            session.getClass();
            return new c(session);
        }

        /* renamed from: d */
        public final kw6 m5755d() {
            return this.session;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.m14858c(this.session, ((c) other).session);
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Primary(session=" + this.session + ")";
        }
    }
}

// ===== FILE: com/wispr/auth/workos/SessionEndReason.java =====
package com.wispr.auth.workos;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.bw6;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/auth/workos/SessionEndReason;", "", "", AuthSignalTelemetry.C1705a.f11505c, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "v", "w", "A", "B", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SessionEndReason {

    /* renamed from: L */
    private static final /* synthetic */ SessionEndReason[] f12534L;

    /* renamed from: M */
    private static final /* synthetic */ qm1 f12535M;

    /* renamed from: d, reason: from kotlin metadata */
    private final String outcome;

    /* renamed from: e */
    public static final SessionEndReason f12536e = new SessionEndReason("SIGN_OUT", 0, bw6.SIGN_OUT);

    /* renamed from: i */
    public static final SessionEndReason f12537i = new SessionEndReason("SESSION_LOST", 1, bw6.SESSION_LOST);

    /* renamed from: v */
    public static final SessionEndReason f12538v = new SessionEndReason("TOKEN_REJECTED", 2, bw6.TOKEN_REJECTED);

    /* renamed from: w */
    public static final SessionEndReason f12539w = new SessionEndReason("EXPIRED_LOCAL", 3, bw6.EXPIRED_LOCAL);

    /* renamed from: A */
    public static final SessionEndReason f12532A = new SessionEndReason("RENEW_TERMINAL", 4, bw6.RENEW_TERMINAL);

    /* renamed from: B */
    public static final SessionEndReason f12533B = new SessionEndReason("KILL_SWITCH", 5, bw6.KILL_SWITCH);

    static {
        SessionEndReason[] m5585b = m5585b();
        f12534L = m5585b;
        f12535M = AbstractC3261a.m14855a(m5585b);
    }

    private SessionEndReason(String str, int i, String str2) {
        this.outcome = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ SessionEndReason[] m5585b() {
        return new SessionEndReason[]{f12536e, f12537i, f12538v, f12539w, f12532A, f12533B};
    }

    /* renamed from: c */
    public static qm1 m5586c() {
        return f12535M;
    }

    public static SessionEndReason valueOf(String str) {
        return (SessionEndReason) Enum.valueOf(SessionEndReason.class, str);
    }

    public static SessionEndReason[] values() {
        return (SessionEndReason[]) f12534L.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }
}

// ===== FILE: com/wispr/auth/workos/SignInFlagWait$await$1.java =====
package com.wispr.auth.workos;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.SignInFlagWait", m19201f = "SignInFlagWait.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LITHUANIAN_VALUE}, m19203m = "await", m19204v = 2)
/* loaded from: classes2.dex */
public final class SignInFlagWait$await$1 extends ContinuationImpl {

    /* renamed from: d */
    long f12548d;

    /* renamed from: e */
    long f12549e;

    /* renamed from: i */
    /* synthetic */ Object f12550i;

    /* renamed from: v */
    final /* synthetic */ SignInFlagWait f12551v;

    /* renamed from: w */
    int f12552w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignInFlagWait$await$1(SignInFlagWait signInFlagWait, nv0<? super SignInFlagWait$await$1> nv0Var) {
        super(nv0Var);
        this.f12551v = signInFlagWait;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12550i = obj;
        this.f12552w |= Integer.MIN_VALUE;
        return this.f12551v.m5590b(0L, this);
    }
}

// ===== FILE: com/wispr/auth/workos/SignInFlagWait$await$ready$1.java =====
package com.wispr.auth.workos;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.auth.workos.SignInFlagWait$await$ready$1", m19201f = "SignInFlagWait.kt", m19202l = {39}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SignInFlagWait$await$ready$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Integer>, Object> {

    /* renamed from: d */
    int f12553d;

    /* renamed from: e */
    final /* synthetic */ SignInFlagWait f12554e;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.auth.workos.SignInFlagWait$await$ready$1$1", m19201f = "SignInFlagWait.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.auth.workos.SignInFlagWait$await$ready$1$1 */
    public static final class C17631 extends SuspendLambda implements Function2<Integer, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        int f12555d;

        /* renamed from: e */
        final /* synthetic */ SignInFlagWait f12556e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17631(SignInFlagWait signInFlagWait, nv0<? super C17631> nv0Var) {
            super(2, nv0Var);
            this.f12556e = signInFlagWait;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17631(this.f12556e, nv0Var);
        }

        /* renamed from: f */
        public final Object m5591f(int i, nv0<? super Boolean> nv0Var) {
            return ((C17631) create(Integer.valueOf(i), nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m5591f(((Number) obj).intValue(), (nv0) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function0 function0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.f12555d != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            FeatureFlagsState featureFlagsState = FeatureFlagsState.INSTANCE;
            function0 = this.f12556e.distinctId;
            return Boolean.valueOf(featureFlagsState.isFresh((String) function0.invoke()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignInFlagWait$await$ready$1(SignInFlagWait signInFlagWait, nv0<? super SignInFlagWait$await$ready$1> nv0Var) {
        super(2, nv0Var);
        this.f12554e = signInFlagWait;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SignInFlagWait$await$ready$1(this.f12554e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Integer> nv0Var) {
        return ((SignInFlagWait$await$ready$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12553d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        StateFlow<Integer> loadSignal = FeatureFlagsState.INSTANCE.getLoadSignal();
        C17631 c17631 = new C17631(this.f12554e, null);
        this.f12553d = 1;
        Object m15477t = FlowKt.m15477t(loadSignal, c17631, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/auth/workos/SignInFlagWait.java =====
package com.wispr.auth.workos;

import com.wispr.analytics.FeatureFlagsState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.nw1;
import p000.ra0;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u000fB1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/SignInFlagWait;", "", "Lkotlin/Function0;", "", "distinctId", "", "reload", "", "nowMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "timeoutMs", "Lnw1;", "b", "(JLnv0;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function0;", "c", "", "d", "I", "timedOutAtLoad", "e", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SignInFlagWait {

    /* renamed from: f */
    public static final long f12542f = 2000;

    /* renamed from: g */
    private static final int f12543g = -1;

    /* renamed from: a, reason: from kotlin metadata */
    private final Function0<String> distinctId;

    /* renamed from: b, reason: from kotlin metadata */
    private final Function0<Unit> reload;

    /* renamed from: c, reason: from kotlin metadata */
    private final Function0<Long> nowMs;

    /* renamed from: d, reason: from kotlin metadata */
    private volatile int timedOutAtLoad;

    public SignInFlagWait(Function0<String> function0, Function0<Unit> function02, Function0<Long> function03) {
        function0.getClass();
        function02.getClass();
        function03.getClass();
        this.distinctId = function0;
        this.reload = function02;
        this.nowMs = function03;
        this.timedOutAtLoad = -1;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m5589c(SignInFlagWait signInFlagWait, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 2000;
        }
        return signInFlagWait.m5590b(j, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5590b(long j, nv0<? super nw1> nv0Var) {
        SignInFlagWait$await$1 signInFlagWait$await$1;
        int i;
        long j2;
        if (nv0Var instanceof SignInFlagWait$await$1) {
            signInFlagWait$await$1 = (SignInFlagWait$await$1) nv0Var;
            int i2 = signInFlagWait$await$1.f12552w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                signInFlagWait$await$1.f12552w = i2 - Integer.MIN_VALUE;
                Object obj = signInFlagWait$await$1.f12550i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = signInFlagWait$await$1.f12552w;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    FeatureFlagsState featureFlagsState = FeatureFlagsState.INSTANCE;
                    if (featureFlagsState.isFresh((String) this.distinctId.invoke())) {
                        return new nw1(true, 0L);
                    }
                    if (j <= 0) {
                        this.reload.invoke();
                        return new nw1(false, 0L);
                    }
                    if (this.timedOutAtLoad != -1 && featureFlagsState.getLoadCount() == this.timedOutAtLoad) {
                        this.reload.invoke();
                        return new nw1(false, 0L);
                    }
                    this.reload.invoke();
                    long longValue = ((Number) this.nowMs.invoke()).longValue();
                    SignInFlagWait$await$ready$1 signInFlagWait$await$ready$1 = new SignInFlagWait$await$ready$1(this, null);
                    signInFlagWait$await$1.f12548d = j;
                    signInFlagWait$await$1.f12549e = longValue;
                    signInFlagWait$await$1.f12552w = 1;
                    obj = TimeoutKt.m15383c(j, signInFlagWait$await$ready$1, signInFlagWait$await$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    j2 = longValue;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = signInFlagWait$await$1.f12549e;
                    AbstractC3244b.m14748b(obj);
                }
                boolean z = obj != null;
                this.timedOutAtLoad = z ? -1 : FeatureFlagsState.INSTANCE.getLoadCount();
                return new nw1(z, ((Number) this.nowMs.invoke()).longValue() - j2);
            }
        }
        signInFlagWait$await$1 = new SignInFlagWait$await$1(this, nv0Var);
        Object obj2 = signInFlagWait$await$1.f12550i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = signInFlagWait$await$1.f12552w;
        if (i != 0) {
        }
        if (obj2 != null) {
        }
        this.timedOutAtLoad = z ? -1 : FeatureFlagsState.INSTANCE.getLoadCount();
        return new nw1(z, ((Number) this.nowMs.invoke()).longValue() - j2);
    }
}

// ===== FILE: com/wispr/auth/workos/SpentBearerException.java =====
package com.wispr.auth.workos;

import java.io.IOException;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/auth/workos/SpentBearerException;", "Ljava/io/IOException;", "<init>", "()V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SpentBearerException extends IOException {
    public SpentBearerException() {
        super("Supabase bearer spent");
    }
}

// ===== FILE: com/wispr/auth/workos/StoredPrimaryState.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/auth/workos/StoredPrimaryState;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StoredPrimaryState {

    /* renamed from: d */
    public static final StoredPrimaryState f12557d = new StoredPrimaryState("NONE", 0);

    /* renamed from: e */
    public static final StoredPrimaryState f12558e = new StoredPrimaryState("PRESENT", 1);

    /* renamed from: i */
    public static final StoredPrimaryState f12559i = new StoredPrimaryState("UNREADABLE", 2);

    /* renamed from: v */
    private static final /* synthetic */ StoredPrimaryState[] f12560v;

    /* renamed from: w */
    private static final /* synthetic */ qm1 f12561w;

    static {
        StoredPrimaryState[] m5592b = m5592b();
        f12560v = m5592b;
        f12561w = AbstractC3261a.m14855a(m5592b);
    }

    private StoredPrimaryState(String str, int i) {
    }

    /* renamed from: b */
    private static final /* synthetic */ StoredPrimaryState[] m5592b() {
        return new StoredPrimaryState[]{f12557d, f12558e, f12559i};
    }

    /* renamed from: c */
    public static qm1 m5593c() {
        return f12561w;
    }

    public static StoredPrimaryState valueOf(String str) {
        return (StoredPrimaryState) Enum.valueOf(StoredPrimaryState.class, str);
    }

    public static StoredPrimaryState[] values() {
        return (StoredPrimaryState[]) f12560v.clone();
    }
}

// ===== FILE: com/wispr/auth/workos/TokenProvider.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.C3958zu;
import p000.qm1;
import p000.r96;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/auth/workos/TokenProvider;", "", "", SubscriberAttributeKt.JSON_NAME_KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "a", "i", "v", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TokenProvider {

    /* renamed from: A */
    private static final /* synthetic */ qm1 f12562A;

    /* renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* renamed from: i */
    public static final TokenProvider f12564i = new TokenProvider("SUPABASE", 0, C3958zu.f44760q);

    /* renamed from: v */
    public static final TokenProvider f12565v = new TokenProvider("WORKOS", 1, r96.C3625b.WORKOS);

    /* renamed from: w */
    private static final /* synthetic */ TokenProvider[] f12566w;

    /* renamed from: d, reason: from kotlin metadata */
    private final String key;

    static {
        TokenProvider[] m5594b = m5594b();
        f12566w = m5594b;
        f12562A = AbstractC3261a.m14855a(m5594b);
        INSTANCE = new Companion(null);
    }

    private TokenProvider(String str, int i, String str2) {
        this.key = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ TokenProvider[] m5594b() {
        return new TokenProvider[]{f12564i, f12565v};
    }

    /* renamed from: c */
    public static qm1 m5595c() {
        return f12562A;
    }

    public static TokenProvider valueOf(String str) {
        return (TokenProvider) Enum.valueOf(TokenProvider.class, str);
    }

    public static TokenProvider[] values() {
        return (TokenProvider[]) f12566w.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/auth/workos/TokenProvider$a;", "", "<init>", "()V", "", "raw", "Lcom/wispr/auth/workos/TokenProvider;", "a", "(Ljava/lang/String;)Lcom/wispr/auth/workos/TokenProvider;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.TokenProvider$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final TokenProvider m5597a(String raw) {
            Object obj;
            Iterator<E> it = TokenProvider.m5595c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((TokenProvider) obj).getKey(), raw)) {
                    break;
                }
            }
            TokenProvider tokenProvider = (TokenProvider) obj;
            return tokenProvider == null ? TokenProvider.f12564i : tokenProvider;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsArm.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsArm;", "", "", "variant", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "v", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsArm {

    /* renamed from: A */
    private static final /* synthetic */ qm1 f12568A;

    /* renamed from: e */
    public static final WorkOsArm f12569e = new WorkOsArm("CONTROL", 0, "control");

    /* renamed from: i */
    public static final WorkOsArm f12570i = new WorkOsArm("SHADOW", 1, "shadow");

    /* renamed from: v */
    public static final WorkOsArm f12571v = new WorkOsArm("ON", 2, "on");

    /* renamed from: w */
    private static final /* synthetic */ WorkOsArm[] f12572w;

    /* renamed from: d, reason: from kotlin metadata */
    private final String variant;

    static {
        WorkOsArm[] m5598b = m5598b();
        f12572w = m5598b;
        f12568A = AbstractC3261a.m14855a(m5598b);
    }

    private WorkOsArm(String str, int i, String str2) {
        this.variant = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ WorkOsArm[] m5598b() {
        return new WorkOsArm[]{f12569e, f12570i, f12571v};
    }

    /* renamed from: c */
    public static qm1 m5599c() {
        return f12568A;
    }

    public static WorkOsArm valueOf(String str) {
        return (WorkOsArm) Enum.valueOf(WorkOsArm.class, str);
    }

    public static WorkOsArm[] values() {
        return (WorkOsArm[]) f12572w.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthClient$authenticate$1.java =====
package com.wispr.auth.workos;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsAuthClient", m19201f = "WorkOsAuthClient.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_JAVANESE_VALUE}, m19203m = "authenticate", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsAuthClient$authenticate$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12584A;

    /* renamed from: d */
    Object f12585d;

    /* renamed from: e */
    Object f12586e;

    /* renamed from: i */
    Object f12587i;

    /* renamed from: v */
    /* synthetic */ Object f12588v;

    /* renamed from: w */
    final /* synthetic */ WorkOsAuthClient f12589w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsAuthClient$authenticate$1(WorkOsAuthClient workOsAuthClient, nv0<? super WorkOsAuthClient$authenticate$1> nv0Var) {
        super(nv0Var);
        this.f12589w = workOsAuthClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5610j;
        this.f12588v = obj;
        this.f12584A |= Integer.MIN_VALUE;
        m5610j = this.f12589w.m5610j(null, null, this);
        return m5610j;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthClient$refresh$1.java =====
package com.wispr.auth.workos;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsAuthClient", m19201f = "WorkOsAuthClient.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_NYNORSK_VALUE, LanguageOuterClass.Language.LANGUAGE_SANSKRIT_VALUE, LanguageOuterClass.Language.LANGUAGE_MALAGASY_VALUE}, m19203m = "refresh", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsAuthClient$refresh$1 extends ContinuationImpl {

    /* renamed from: A */
    final /* synthetic */ WorkOsAuthClient f12590A;

    /* renamed from: B */
    int f12591B;

    /* renamed from: d */
    Object f12592d;

    /* renamed from: e */
    Object f12593e;

    /* renamed from: i */
    Object f12594i;

    /* renamed from: v */
    Object f12595v;

    /* renamed from: w */
    /* synthetic */ Object f12596w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsAuthClient$refresh$1(WorkOsAuthClient workOsAuthClient, nv0<? super WorkOsAuthClient$refresh$1> nv0Var) {
        super(nv0Var);
        this.f12590A = workOsAuthClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12596w = obj;
        this.f12591B |= Integer.MIN_VALUE;
        return this.f12590A.m5613m(null, null, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthClient.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.squareup.moshi.JsonAdapter;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.flowapp.navigation.AppNavViewModel;
import java.lang.invoke.VarHandle;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.ae5;
import p000.jk5;
import p000.jz2;
import p000.kt6;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.qk5;
import p000.r96;
import p000.ra0;
import p000.s55;
import p000.te1;
import p000.u55;
import p000.x63;
import p000.x85;
import p000.y63;
import p000.zv6;

@Metadata(m14735d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001#BM\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eB\u0017\b\u0017\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\r\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0086@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u001b\u0010\n\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthClient;", "", "Lzv6;", r96.C3625b.API, "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/auth/workos/WorkOsErrorBody;", "errorAdapter", "Lkotlin/Function0;", "", "now", "customDomainApi", "", "useCustomDomain", "<init>", "(Lzv6;Lcom/squareup/moshi/JsonAdapter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lx63;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "(Lx63;)V", "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;", "request", "Lx85;", "j", "(Lcom/wispr/auth/workos/WorkOsHost;Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;Lnv0;)Ljava/lang/Object;", "Ln55;", "response", "l", "(Ln55;)Lcom/wispr/auth/workos/WorkOsErrorBody;", "", "clientId", "refreshToken", "m", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "a", "Lzv6;", "b", "Lcom/squareup/moshi/JsonAdapter;", "c", "Lkotlin/jvm/functions/Function0;", "d", "e", "Ly63;", "k", "()Lzv6;", "f", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsAuthClient {

    /* renamed from: f */
    private static final C1766a f12574f = new C1766a(null);

    /* renamed from: g */
    @Deprecated
    public static final String f12575g = "https://api.workos.com/";

    /* renamed from: h */
    @Deprecated
    public static final String f12576h = "https://auth-api.wisprflow.com/";

    /* renamed from: i */
    @Deprecated
    public static final String f12577i = "refresh_token";

    /* renamed from: a, reason: from kotlin metadata */
    private final zv6 api;

    /* renamed from: b, reason: from kotlin metadata */
    private final JsonAdapter<WorkOsErrorBody> errorAdapter;

    /* renamed from: c, reason: from kotlin metadata */
    private final Function0<Long> now;

    /* renamed from: d, reason: from kotlin metadata */
    private final Function0<Boolean> useCustomDomain;

    /* renamed from: e, reason: from kotlin metadata */
    private final y63 customDomainApi;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.workos.WorkOsAuthClient$3 */
    public static final /* synthetic */ class C17653 extends FunctionReferenceImpl implements Function0<Long> {

        /* renamed from: d */
        public static final C17653 f12583d = new C17653();

        public C17653() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WorkOsAuthClient(x63 x63Var) {
        this(r3, r4, r5, r6, r7);
        x63Var.getClass();
        zv6 m5615b = f12574f.m5615b(f12575g);
        JsonAdapter m4969a = qk5.f35633a.m18318c().m18403c().m4969a(WorkOsErrorBody.class);
        C17653 c17653 = C17653.f12583d;
        kt6 kt6Var = new kt6(18);
        ae5 ae5Var = new ae5(27);
        ae5Var.f438e = x63Var;
        VarHandle.storeStoreFence();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final zv6 m5605e(zv6 zv6Var) {
        return zv6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final boolean m5606f() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final zv6 m5607g() {
        return f12574f.m5615b(f12576h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final boolean m5608h(x63 x63Var) {
        return ((AnalyticsInteractor) ((te1) x63Var).get()).isWorkosCustomAuthDomainEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5610j(WorkOsHost workOsHost, WorkOsAuthenticateRequest workOsAuthenticateRequest, nv0<? super x85> nv0Var) {
        WorkOsAuthClient$authenticate$1 workOsAuthClient$authenticate$1;
        int i;
        Exception exc;
        WorkOsHost workOsHost2;
        o55 o55Var;
        try {
            try {
                try {
                    if (nv0Var instanceof WorkOsAuthClient$authenticate$1) {
                        workOsAuthClient$authenticate$1 = (WorkOsAuthClient$authenticate$1) nv0Var;
                        int i2 = workOsAuthClient$authenticate$1.f12584A;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            workOsAuthClient$authenticate$1.f12584A = i2 - Integer.MIN_VALUE;
                            Object obj = workOsAuthClient$authenticate$1.f12588v;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                            i = workOsAuthClient$authenticate$1.f12584A;
                            if (i != 0) {
                                AbstractC3244b.m14748b(obj);
                                zv6 m5611k = workOsHost == WorkOsHost.f12601i ? m5611k() : this.api;
                                workOsAuthClient$authenticate$1.f12585d = workOsHost;
                                workOsAuthClient$authenticate$1.f12586e = null;
                                workOsAuthClient$authenticate$1.f12587i = null;
                                workOsAuthClient$authenticate$1.f12584A = 1;
                                obj = m5611k.m21691a(workOsAuthenticateRequest, workOsAuthClient$authenticate$1);
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                workOsHost = (WorkOsHost) workOsAuthClient$authenticate$1.f12585d;
                                AbstractC3244b.m14748b(obj);
                            }
                            workOsHost2 = workOsHost;
                            n55<?> n55Var = (n55) obj;
                            o55Var = n55Var.f31929a;
                            int i3 = o55Var.f33015v;
                            if (o55Var.f33011U) {
                                WorkOsErrorBody m5612l = m5612l(n55Var);
                                throw new WorkOsAuthException(new Integer(i3), m5612l != null ? m5612l.resolvedCode() : null, workOsHost2);
                            }
                            WorkOsAuthenticateResponse workOsAuthenticateResponse = (WorkOsAuthenticateResponse) n55Var.f31930b;
                            if (workOsAuthenticateResponse == null) {
                                throw new WorkOsAuthException(new Integer(i3), null, workOsHost2);
                            }
                            String accessToken = workOsAuthenticateResponse.getAccessToken();
                            String refreshToken = workOsAuthenticateResponse.getRefreshToken();
                            Long m14471d = jz2.m14471d(workOsAuthenticateResponse.getAccessToken());
                            return new x85(accessToken, refreshToken, m14471d != null ? m14471d.longValue() : ((Number) this.now.invoke()).longValue(), workOsHost2);
                        }
                    }
                    n55<?> n55Var2 = (n55) obj;
                    o55Var = n55Var2.f31929a;
                    int i32 = o55Var.f33015v;
                    if (o55Var.f33011U) {
                    }
                } catch (Exception e) {
                    exc = e;
                    workOsHost = workOsHost2;
                    throw new WorkOsRefreshFailure(workOsHost, exc);
                }
                if (i != 0) {
                }
                workOsHost2 = workOsHost;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception e3) {
            exc = e3;
        }
        workOsAuthClient$authenticate$1 = new WorkOsAuthClient$authenticate$1(this, nv0Var);
        Object obj2 = workOsAuthClient$authenticate$1.f12588v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsAuthClient$authenticate$1.f12584A;
    }

    /* renamed from: k */
    private final zv6 m5611k() {
        return (zv6) this.customDomainApi.getF27288d();
    }

    /* renamed from: l */
    private final WorkOsErrorBody m5612l(n55<?> response) {
        Object m14747a;
        String m18906A;
        try {
            u55 u55Var = Result.f27295e;
            s55 s55Var = response.f31931c;
            m14747a = (s55Var == null || (m18906A = s55Var.m18906A()) == null) ? null : (WorkOsErrorBody) this.errorAdapter.fromJson(m18906A);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        return (WorkOsErrorBody) (m14747a instanceof Result.Failure ? null : m14747a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c6, code lost:
    
        if (r11 == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5613m(String str, String str2, nv0<? super x85> nv0Var) {
        WorkOsAuthClient$refresh$1 workOsAuthClient$refresh$1;
        int i;
        WorkOsAuthenticateRequest workOsAuthenticateRequest;
        if (nv0Var instanceof WorkOsAuthClient$refresh$1) {
            workOsAuthClient$refresh$1 = (WorkOsAuthClient$refresh$1) nv0Var;
            int i2 = workOsAuthClient$refresh$1.f12591B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsAuthClient$refresh$1.f12591B = i2 - Integer.MIN_VALUE;
                Object obj = workOsAuthClient$refresh$1.f12596w;
                Object obj2 = CoroutineSingletons.f27361d;
                i = workOsAuthClient$refresh$1.f12591B;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsAuthenticateRequest workOsAuthenticateRequest2 = new WorkOsAuthenticateRequest(f12577i, str, str2);
                    if (((Boolean) this.useCustomDomain.invoke()).booleanValue()) {
                        try {
                            WorkOsHost workOsHost = WorkOsHost.f12601i;
                            workOsAuthClient$refresh$1.f12592d = null;
                            workOsAuthClient$refresh$1.f12593e = null;
                            workOsAuthClient$refresh$1.f12594i = workOsAuthenticateRequest2;
                            workOsAuthClient$refresh$1.f12591B = 2;
                            Object m5610j = m5610j(workOsHost, workOsAuthenticateRequest2, workOsAuthClient$refresh$1);
                            if (m5610j != obj2) {
                                obj = m5610j;
                                workOsAuthenticateRequest = workOsAuthenticateRequest2;
                            }
                        } catch (WorkOsRefreshFailure e) {
                            e = e;
                            workOsAuthenticateRequest = workOsAuthenticateRequest2;
                            if (f12574f.m5614a(e.getCause())) {
                            }
                        }
                    } else {
                        WorkOsHost workOsHost2 = WorkOsHost.f12600e;
                        workOsAuthClient$refresh$1.f12592d = null;
                        workOsAuthClient$refresh$1.f12593e = null;
                        workOsAuthClient$refresh$1.f12594i = null;
                        workOsAuthClient$refresh$1.f12591B = 1;
                        Object m5610j2 = m5610j(workOsHost2, workOsAuthenticateRequest2, workOsAuthClient$refresh$1);
                        if (m5610j2 != obj2) {
                            return m5610j2;
                        }
                    }
                    return obj2;
                }
                if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                if (i != 2) {
                    if (i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return (x85) obj;
                }
                workOsAuthenticateRequest = (WorkOsAuthenticateRequest) workOsAuthClient$refresh$1.f12594i;
                try {
                    AbstractC3244b.m14748b(obj);
                } catch (WorkOsRefreshFailure e2) {
                    e = e2;
                    if (f12574f.m5614a(e.getCause())) {
                        throw e;
                    }
                    WorkOsHost workOsHost3 = WorkOsHost.f12600e;
                    workOsAuthClient$refresh$1.f12592d = null;
                    workOsAuthClient$refresh$1.f12593e = null;
                    workOsAuthClient$refresh$1.f12594i = null;
                    workOsAuthClient$refresh$1.f12595v = null;
                    workOsAuthClient$refresh$1.f12591B = 3;
                    obj = m5610j(workOsHost3, workOsAuthenticateRequest, workOsAuthClient$refresh$1);
                }
                return (x85) obj;
            }
        }
        workOsAuthClient$refresh$1 = new WorkOsAuthClient$refresh$1(this, nv0Var);
        Object obj3 = workOsAuthClient$refresh$1.f12596w;
        Object obj22 = CoroutineSingletons.f27361d;
        i = workOsAuthClient$refresh$1.f12591B;
        if (i != 0) {
        }
        return (x85) obj3;
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthClient$a;", "", "<init>", "()V", "", "baseUrl", "Lzv6;", "b", "(Ljava/lang/String;)Lzv6;", "", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "a", "(Ljava/lang/Throwable;)Z", "WORKOS_BASE_URL", "Ljava/lang/String;", "CUSTOM_AUTH_DOMAIN_BASE_URL", "GRANT_REFRESH_TOKEN", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.WorkOsAuthClient$a */
    public static final class C1766a {
        public /* synthetic */ C1766a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m5614a(Throwable error) {
            error.getClass();
            return (error instanceof UnknownHostException) || (error instanceof ConnectException) || (error instanceof NoRouteToHostException) || (error instanceof SSLHandshakeException) || (error instanceof SSLPeerUnverifiedException);
        }

        /* renamed from: b */
        public final zv6 m5615b(String baseUrl) {
            baseUrl.getClass();
            return (zv6) new jk5(null, null, false, baseUrl, 3, null).m14250a(zv6.class);
        }

        private C1766a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ WorkOsAuthClient(zv6 zv6Var, JsonAdapter jsonAdapter, Function0 function0, Function0 function02, Function0 function03, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(zv6Var, jsonAdapter, function0, r10, (i & 16) != 0 ? new kt6(19) : function03);
        Function0 function04 = function02;
        if ((i & 8) != 0) {
            ae5 ae5Var = new ae5(28);
            ae5Var.f438e = zv6Var;
            VarHandle.storeStoreFence();
            function04 = ae5Var;
        }
    }

    public WorkOsAuthClient(zv6 zv6Var, JsonAdapter<WorkOsErrorBody> jsonAdapter, Function0<Long> function0, Function0<? extends zv6> function02, Function0<Boolean> function03) {
        zv6Var.getClass();
        jsonAdapter.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        this.api = zv6Var;
        this.errorAdapter = jsonAdapter;
        this.now = function0;
        this.useCustomDomain = function03;
        this.customDomainApi = C3243a.m14746b(function02);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthException.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.flowapp.navigation.AppNavViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "status", "", "code", "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/wispr/auth/workos/WorkOsHost;)V", "d", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "i", "Lcom/wispr/auth/workos/WorkOsHost;", "b", "()Lcom/wispr/auth/workos/WorkOsHost;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsAuthException extends Exception {

    /* renamed from: d, reason: from kotlin metadata */
    private final Integer status;

    /* renamed from: e, reason: from kotlin metadata */
    private final String code;

    /* renamed from: i, reason: from kotlin metadata */
    private final WorkOsHost host;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WorkOsAuthException(Integer num, String str, WorkOsHost workOsHost) {
        super(r0);
        String str2;
        if (str == null) {
            str2 = num != null ? xp5.m20978j(num.intValue(), "http_") : null;
            if (str2 == null) {
                str2 = AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT;
            }
        } else {
            str2 = str;
        }
        this.status = num;
        this.code = str;
        this.host = workOsHost;
    }

    /* renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: b, reason: from getter */
    public final WorkOsHost getHost() {
        return this.host;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public /* synthetic */ WorkOsAuthException(Integer num, String str, WorkOsHost workOsHost, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, (i & 4) != 0 ? null : workOsHost);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthenticateRequest.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.xp5;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0016\b\u0001\u0010\u0007\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0016\b\u0001\u0010\t\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0016\b\u0003\u0010\u0007\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b2\u0016\b\u0003\u0010\t\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\nHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R*\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthenticateRequest;", "", "grantType", "", "Lcom/squareup/moshi/Json;", "name", "grant_type", "clientId", "client_id", "refreshToken", WorkOsAuthClient.f12577i, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrantType$annotations", "()V", "getGrantType", "()Ljava/lang/String;", "getClientId$annotations", "getClientId", "getRefreshToken$annotations", "getRefreshToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class WorkOsAuthenticateRequest {
    private final String clientId;
    private final String grantType;
    private final String refreshToken;

    public WorkOsAuthenticateRequest(@yu2(name = "grant_type") String str, @yu2(name = "client_id") String str2, @yu2(name = "refresh_token") String str3) {
        xp5.m20991w(str, str2, str3);
        this.grantType = str;
        this.clientId = str2;
        this.refreshToken = str3;
    }

    public static /* synthetic */ WorkOsAuthenticateRequest copy$default(WorkOsAuthenticateRequest workOsAuthenticateRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workOsAuthenticateRequest.grantType;
        }
        if ((i & 2) != 0) {
            str2 = workOsAuthenticateRequest.clientId;
        }
        if ((i & 4) != 0) {
            str3 = workOsAuthenticateRequest.refreshToken;
        }
        return workOsAuthenticateRequest.copy(str, str2, str3);
    }

    @yu2(name = "client_id")
    public static /* synthetic */ void getClientId$annotations() {
    }

    @yu2(name = "grant_type")
    public static /* synthetic */ void getGrantType$annotations() {
    }

    @yu2(name = WorkOsAuthClient.f12577i)
    public static /* synthetic */ void getRefreshToken$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final WorkOsAuthenticateRequest copy(@yu2(name = "grant_type") String grantType, @yu2(name = "client_id") String clientId, @yu2(name = "refresh_token") String refreshToken) {
        grantType.getClass();
        clientId.getClass();
        refreshToken.getClass();
        return new WorkOsAuthenticateRequest(grantType, clientId, refreshToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOsAuthenticateRequest)) {
            return false;
        }
        WorkOsAuthenticateRequest workOsAuthenticateRequest = (WorkOsAuthenticateRequest) other;
        return Intrinsics.m14858c(this.grantType, workOsAuthenticateRequest.grantType) && Intrinsics.m14858c(this.clientId, workOsAuthenticateRequest.clientId) && Intrinsics.m14858c(this.refreshToken, workOsAuthenticateRequest.refreshToken);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public int hashCode() {
        return this.refreshToken.hashCode() + xp5.m20974f(this.grantType.hashCode() * 31, this.clientId, 31);
    }

    public String toString() {
        String str = this.grantType;
        String str2 = this.clientId;
        return db0.m9165o(AbstractC2387g.m11491m("WorkOsAuthenticateRequest(grantType=", str, ", clientId=", str2, ", refreshToken="), this.refreshToken, ")");
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsAuthenticateResponse.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.hv2;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0016\b\u0001\u0010\u0007\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0016\b\u0003\u0010\u0007\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsAuthenticateResponse;", "", "accessToken", "", "Lcom/squareup/moshi/Json;", "name", "access_token", "refreshToken", WorkOsAuthClient.f12577i, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken$annotations", "()V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken$annotations", "getRefreshToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class WorkOsAuthenticateResponse {
    private final String accessToken;
    private final String refreshToken;

    public WorkOsAuthenticateResponse(@yu2(name = "access_token") String str, @yu2(name = "refresh_token") String str2) {
        str.getClass();
        str2.getClass();
        this.accessToken = str;
        this.refreshToken = str2;
    }

    public static /* synthetic */ WorkOsAuthenticateResponse copy$default(WorkOsAuthenticateResponse workOsAuthenticateResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workOsAuthenticateResponse.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = workOsAuthenticateResponse.refreshToken;
        }
        return workOsAuthenticateResponse.copy(str, str2);
    }

    @yu2(name = "access_token")
    public static /* synthetic */ void getAccessToken$annotations() {
    }

    @yu2(name = WorkOsAuthClient.f12577i)
    public static /* synthetic */ void getRefreshToken$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final WorkOsAuthenticateResponse copy(@yu2(name = "access_token") String accessToken, @yu2(name = "refresh_token") String refreshToken) {
        accessToken.getClass();
        refreshToken.getClass();
        return new WorkOsAuthenticateResponse(accessToken, refreshToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOsAuthenticateResponse)) {
            return false;
        }
        WorkOsAuthenticateResponse workOsAuthenticateResponse = (WorkOsAuthenticateResponse) other;
        return Intrinsics.m14858c(this.accessToken, workOsAuthenticateResponse.accessToken) && Intrinsics.m14858c(this.refreshToken, workOsAuthenticateResponse.refreshToken);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public int hashCode() {
        return this.refreshToken.hashCode() + (this.accessToken.hashCode() * 31);
    }

    public String toString() {
        return db0.m9161k("WorkOsAuthenticateResponse(accessToken=", this.accessToken, ", refreshToken=", this.refreshToken, ")");
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsErrorBody.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import com.wispr.flowapp.navigation.AppNavViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bo\u0012\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010\u001b\u001a\u00020\u00002\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00022\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00072\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b2\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\tHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R,\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR,\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR,\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR,\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fÊ\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0007\u0010\u0002¨\u0006\""}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsErrorBody;", "", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "Lcom/squareup/moshi/Json;", "name", "errorDescription", "error_description", "code", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError$annotations", "()V", "getError", "()Ljava/lang/String;", "getErrorDescription$annotations", "getErrorDescription", "getCode$annotations", "getCode", "getMessage$annotations", "getMessage", "resolvedCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class WorkOsErrorBody {
    private final String code;
    private final String error;
    private final String errorDescription;
    private final String message;

    public /* synthetic */ WorkOsErrorBody(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ WorkOsErrorBody copy$default(WorkOsErrorBody workOsErrorBody, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workOsErrorBody.error;
        }
        if ((i & 2) != 0) {
            str2 = workOsErrorBody.errorDescription;
        }
        if ((i & 4) != 0) {
            str3 = workOsErrorBody.code;
        }
        if ((i & 8) != 0) {
            str4 = workOsErrorBody.message;
        }
        return workOsErrorBody.copy(str, str2, str3, str4);
    }

    @yu2(name = "code")
    public static /* synthetic */ void getCode$annotations() {
    }

    @yu2(name = AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT)
    public static /* synthetic */ void getError$annotations() {
    }

    @yu2(name = "error_description")
    public static /* synthetic */ void getErrorDescription$annotations() {
    }

    @yu2(name = "message")
    public static /* synthetic */ void getMessage$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final WorkOsErrorBody copy(@yu2(name = "error") String error, @yu2(name = "error_description") String errorDescription, @yu2(name = "code") String code, @yu2(name = "message") String message) {
        return new WorkOsErrorBody(error, errorDescription, code, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOsErrorBody)) {
            return false;
        }
        WorkOsErrorBody workOsErrorBody = (WorkOsErrorBody) other;
        return Intrinsics.m14858c(this.error, workOsErrorBody.error) && Intrinsics.m14858c(this.errorDescription, workOsErrorBody.errorDescription) && Intrinsics.m14858c(this.code, workOsErrorBody.code) && Intrinsics.m14858c(this.message, workOsErrorBody.message);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.error;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorDescription;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.message;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String resolvedCode() {
        String str = this.error;
        return str == null ? this.code : str;
    }

    public String toString() {
        String str = this.error;
        String str2 = this.errorDescription;
        return db0.m9166p(AbstractC2387g.m11491m("WorkOsErrorBody(error=", str, ", errorDescription=", str2, ", code="), this.code, ", message=", this.message, ")");
    }

    public WorkOsErrorBody(@yu2(name = "error") String str, @yu2(name = "error_description") String str2, @yu2(name = "code") String str3, @yu2(name = "message") String str4) {
        this.error = str;
        this.errorDescription = str2;
        this.code = str3;
        this.message = str4;
    }

    public WorkOsErrorBody() {
        this(null, null, null, null, 15, null);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsHost.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;
import p000.r96;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsHost;", "", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsHost {

    /* renamed from: e */
    public static final WorkOsHost f12600e = new WorkOsHost("WORKOS", 0, r96.C3625b.WORKOS);

    /* renamed from: i */
    public static final WorkOsHost f12601i = new WorkOsHost("CUSTOM_DOMAIN", 1, r96.C3625b.WORKOS_CUSTOM_DOMAIN);

    /* renamed from: v */
    private static final /* synthetic */ WorkOsHost[] f12602v;

    /* renamed from: w */
    private static final /* synthetic */ qm1 f12603w;

    /* renamed from: d, reason: from kotlin metadata */
    private final String label;

    static {
        WorkOsHost[] m5619b = m5619b();
        f12602v = m5619b;
        f12603w = AbstractC3261a.m14855a(m5619b);
    }

    private WorkOsHost(String str, int i, String str2) {
        this.label = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ WorkOsHost[] m5619b() {
        return new WorkOsHost[]{f12600e, f12601i};
    }

    /* renamed from: c */
    public static qm1 m5620c() {
        return f12603w;
    }

    public static WorkOsHost valueOf(String str) {
        return (WorkOsHost) Enum.valueOf(WorkOsHost.class, str);
    }

    public static WorkOsHost[] values() {
        return (WorkOsHost[]) f12602v.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsPrimaryArm.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsPrimaryArm;", "", "", "variant", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "i", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsPrimaryArm {

    /* renamed from: e */
    public static final WorkOsPrimaryArm f12605e = new WorkOsPrimaryArm("CONTROL", 0, "control");

    /* renamed from: i */
    public static final WorkOsPrimaryArm f12606i = new WorkOsPrimaryArm("TEST", 1, "test");

    /* renamed from: v */
    private static final /* synthetic */ WorkOsPrimaryArm[] f12607v;

    /* renamed from: w */
    private static final /* synthetic */ qm1 f12608w;

    /* renamed from: d, reason: from kotlin metadata */
    private final String variant;

    static {
        WorkOsPrimaryArm[] m5622b = m5622b();
        f12607v = m5622b;
        f12608w = AbstractC3261a.m14855a(m5622b);
    }

    private WorkOsPrimaryArm(String str, int i, String str2) {
        this.variant = str2;
    }

    /* renamed from: b */
    private static final /* synthetic */ WorkOsPrimaryArm[] m5622b() {
        return new WorkOsPrimaryArm[]{f12605e, f12606i};
    }

    /* renamed from: c */
    public static qm1 m5623c() {
        return f12608w;
    }

    public static WorkOsPrimaryArm valueOf(String str) {
        return (WorkOsPrimaryArm) Enum.valueOf(WorkOsPrimaryArm.class, str);
    }

    public static WorkOsPrimaryArm[] values() {
        return (WorkOsPrimaryArm[]) f12607v.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsRefreshFailure.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0005\u001a\u00060\u0001j\u0002`\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsRefreshFailure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/wispr/auth/workos/WorkOsHost;", DiagnosticsTracker.HOST_KEY, "cause", "<init>", "(Lcom/wispr/auth/workos/WorkOsHost;Ljava/lang/Exception;)V", "d", "Lcom/wispr/auth/workos/WorkOsHost;", "b", "()Lcom/wispr/auth/workos/WorkOsHost;", "e", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsRefreshFailure extends Exception {

    /* renamed from: d, reason: from kotlin metadata */
    private final WorkOsHost host;

    /* renamed from: e, reason: from kotlin metadata */
    private final Exception cause;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsRefreshFailure(WorkOsHost workOsHost, Exception exc) {
        super(null, exc);
        workOsHost.getClass();
        exc.getClass();
        this.host = workOsHost;
        this.cause = exc;
    }

    @Override // java.lang.Throwable
    /* renamed from: a, reason: from getter */
    public Exception getCause() {
        return this.cause;
    }

    /* renamed from: b, reason: from getter */
    public final WorkOsHost getHost() {
        return this.host;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$abandonAdoption$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 747}, m19203m = "abandonAdoption$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$abandonAdoption$1 extends ContinuationImpl {

    /* renamed from: A */
    boolean f12645A;

    /* renamed from: B */
    /* synthetic */ Object f12646B;

    /* renamed from: L */
    final /* synthetic */ WorkOsSessionDelegate f12647L;

    /* renamed from: M */
    int f12648M;

    /* renamed from: d */
    Object f12649d;

    /* renamed from: e */
    Object f12650e;

    /* renamed from: i */
    Object f12651i;

    /* renamed from: v */
    Object f12652v;

    /* renamed from: w */
    long f12653w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$abandonAdoption$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$abandonAdoption$1> nv0Var) {
        super(nv0Var);
        this.f12647L = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12646B = obj;
        this.f12648M |= Integer.MIN_VALUE;
        return this.f12647L.m5659a(null, 0L, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$attempt$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {397, 452}, m19203m = "attempt", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$attempt$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12654A;

    /* renamed from: B */
    /* synthetic */ Object f12655B;

    /* renamed from: L */
    final /* synthetic */ WorkOsSessionDelegate f12656L;

    /* renamed from: M */
    int f12657M;

    /* renamed from: d */
    Object f12658d;

    /* renamed from: e */
    Object f12659e;

    /* renamed from: i */
    Object f12660i;

    /* renamed from: v */
    Object f12661v;

    /* renamed from: w */
    long f12662w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$attempt$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$attempt$1> nv0Var) {
        super(nv0Var);
        this.f12656L = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5641i;
        this.f12655B = obj;
        this.f12657M |= Integer.MIN_VALUE;
        m5641i = this.f12656L.m5641i(null, null, null, 0L, 0, this);
        return m5641i;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$attempt$outcome$1.java =====
package com.wispr.auth.workos;

import com.wispr.flow.openapi.apis.AuthenticationApi;
import com.wispr.flow.openapi.models.WorkOSSessionMigrateResponse;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.s55;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/auth/workos/b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/wispr/auth/workos/b;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate$attempt$outcome$1", m19201f = "WorkOsSessionDelegate.kt", m19202l = {398}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$attempt$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super InterfaceC1772b>, Object> {

    /* renamed from: d */
    int f12663d;

    /* renamed from: e */
    private /* synthetic */ Object f12664e;

    /* renamed from: i */
    final /* synthetic */ AuthenticationApi f12665i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$attempt$outcome$1(AuthenticationApi authenticationApi, nv0<? super WorkOsSessionDelegate$attempt$outcome$1> nv0Var) {
        super(2, nv0Var);
        this.f12665i = authenticationApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsSessionDelegate$attempt$outcome$1 workOsSessionDelegate$attempt$outcome$1 = new WorkOsSessionDelegate$attempt$outcome$1(this.f12665i, nv0Var);
        workOsSessionDelegate$attempt$outcome$1.f12664e = obj;
        return workOsSessionDelegate$attempt$outcome$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super InterfaceC1772b> nv0Var) {
        return ((WorkOsSessionDelegate$attempt$outcome$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        CoroutineScope coroutineScope = (CoroutineScope) this.f12664e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12663d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthenticationApi authenticationApi = this.f12665i;
            this.f12664e = coroutineScope;
            this.f12663d = 1;
            obj = authenticationApi.migrateWorkosSession(this);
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
        n55 n55Var = (n55) obj;
        int i2 = n55Var.f31929a.f33015v;
        WorkOSSessionMigrateResponse workOSSessionMigrateResponse = (WorkOSSessionMigrateResponse) n55Var.f31930b;
        try {
            u55 u55Var = Result.f27295e;
            s55 s55Var = n55Var.f31931c;
            m14747a = s55Var != null ? s55Var.m18906A() : null;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        return C1773c.m5713d(i2, workOSSessionMigrateResponse, (String) (m14747a instanceof Result.Failure ? null : m14747a));
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$clearSignedOutDeliberately$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {662}, m19203m = "clearSignedOutDeliberately$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$clearSignedOutDeliberately$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12666d;

    /* renamed from: e */
    final /* synthetic */ WorkOsSessionDelegate f12667e;

    /* renamed from: i */
    int f12668i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$clearSignedOutDeliberately$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$clearSignedOutDeliberately$1> nv0Var) {
        super(nv0Var);
        this.f12667e = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12666d = obj;
        this.f12668i |= Integer.MIN_VALUE;
        return this.f12667e.m5662k(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$discardBrokeredSession$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 765}, m19203m = "discardBrokeredSession$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$discardBrokeredSession$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12669d;

    /* renamed from: e */
    /* synthetic */ Object f12670e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12671i;

    /* renamed from: v */
    int f12672v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$discardBrokeredSession$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$discardBrokeredSession$1> nv0Var) {
        super(nv0Var);
        this.f12671i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12670e = obj;
        this.f12672v |= Integer.MIN_VALUE;
        return this.f12671i.m5663l(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 722, 725}, m19203m = "discardUnreadablePrimaryRecord$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12673d;

    /* renamed from: e */
    /* synthetic */ Object f12674e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12675i;

    /* renamed from: v */
    int f12676v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1> nv0Var) {
        super(nv0Var);
        this.f12675i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12674e = obj;
        this.f12676v |= Integer.MIN_VALUE;
        return this.f12675i.m5664m(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$linkedSessionForSupabaseUser$1.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.p006ui.revenuecatui.components.SensibleDefaults;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, SensibleDefaults.X_OFFSET, 181, 191, 200, 228}, m19203m = "linkedSessionForSupabaseUser$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$linkedSessionForSupabaseUser$1 extends ContinuationImpl {

    /* renamed from: A */
    long f12677A;

    /* renamed from: B */
    /* synthetic */ Object f12678B;

    /* renamed from: L */
    final /* synthetic */ WorkOsSessionDelegate f12679L;

    /* renamed from: M */
    int f12680M;

    /* renamed from: d */
    Object f12681d;

    /* renamed from: e */
    Object f12682e;

    /* renamed from: i */
    Object f12683i;

    /* renamed from: v */
    Object f12684v;

    /* renamed from: w */
    Object f12685w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$linkedSessionForSupabaseUser$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$linkedSessionForSupabaseUser$1> nv0Var) {
        super(nv0Var);
        this.f12679L = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12678B = obj;
        this.f12680M |= Integer.MIN_VALUE;
        return this.f12679L.m5665r(null, 0L, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$markSignedOutDeliberately$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {651}, m19203m = "markSignedOutDeliberately$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$markSignedOutDeliberately$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12686d;

    /* renamed from: e */
    final /* synthetic */ WorkOsSessionDelegate f12687e;

    /* renamed from: i */
    int f12688i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$markSignedOutDeliberately$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$markSignedOutDeliberately$1> nv0Var) {
        super(nv0Var);
        this.f12687e = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12686d = obj;
        this.f12688i |= Integer.MIN_VALUE;
        return this.f12687e.m5666t(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$migrateIfNeeded$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {336, 379}, m19203m = "migrateIfNeeded$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$migrateIfNeeded$1 extends ContinuationImpl {

    /* renamed from: A */
    boolean f12689A;

    /* renamed from: B */
    int f12690B;

    /* renamed from: L */
    /* synthetic */ Object f12691L;

    /* renamed from: M */
    final /* synthetic */ WorkOsSessionDelegate f12692M;

    /* renamed from: N */
    int f12693N;

    /* renamed from: d */
    Object f12694d;

    /* renamed from: e */
    Object f12695e;

    /* renamed from: i */
    Object f12696i;

    /* renamed from: v */
    Object f12697v;

    /* renamed from: w */
    long f12698w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$migrateIfNeeded$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$migrateIfNeeded$1> nv0Var) {
        super(nv0Var);
        this.f12692M = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12691L = obj;
        this.f12693N |= Integer.MIN_VALUE;
        return this.f12692M.m5667u(null, null, 0L, false, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$onSuccess$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 495}, m19203m = "onSuccess", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$onSuccess$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12699A;

    /* renamed from: B */
    Object f12700B;

    /* renamed from: L */
    Object f12701L;

    /* renamed from: M */
    long f12702M;

    /* renamed from: N */
    long f12703N;

    /* renamed from: O */
    int f12704O;

    /* renamed from: P */
    /* synthetic */ Object f12705P;

    /* renamed from: Q */
    final /* synthetic */ WorkOsSessionDelegate f12706Q;

    /* renamed from: R */
    int f12707R;

    /* renamed from: d */
    Object f12708d;

    /* renamed from: e */
    Object f12709e;

    /* renamed from: i */
    Object f12710i;

    /* renamed from: v */
    Object f12711v;

    /* renamed from: w */
    Object f12712w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$onSuccess$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$onSuccess$1> nv0Var) {
        super(nv0Var);
        this.f12706Q = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5648w;
        this.f12705P = obj;
        this.f12707R |= Integer.MIN_VALUE;
        m5648w = this.f12706Q.m5648w(null, null, null, 0L, 0, this);
        return m5648w;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$persistBrokeredSession$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 575, 576, 577, 581}, m19203m = "persistBrokeredSession$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$persistBrokeredSession$1 extends ContinuationImpl {

    /* renamed from: A */
    int f12713A;

    /* renamed from: d */
    Object f12714d;

    /* renamed from: e */
    Object f12715e;

    /* renamed from: i */
    int f12716i;

    /* renamed from: v */
    /* synthetic */ Object f12717v;

    /* renamed from: w */
    final /* synthetic */ WorkOsSessionDelegate f12718w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$persistBrokeredSession$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$persistBrokeredSession$1> nv0Var) {
        super(nv0Var);
        this.f12718w = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12717v = obj;
        this.f12713A |= Integer.MIN_VALUE;
        return this.f12718w.m5668x(null, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$recordSignInAdmission$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {692}, m19203m = "recordSignInAdmission$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$recordSignInAdmission$1 extends ContinuationImpl {

    /* renamed from: d */
    boolean f12719d;

    /* renamed from: e */
    /* synthetic */ Object f12720e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12721i;

    /* renamed from: v */
    int f12722v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$recordSignInAdmission$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$recordSignInAdmission$1> nv0Var) {
        super(nv0Var);
        this.f12721i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12720e = obj;
        this.f12722v |= Integer.MIN_VALUE;
        return this.f12721i.m5669y(false, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 605, 606, 616}, m19203m = "restoreBrokeredSessionOrNull$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12723d;

    /* renamed from: e */
    Object f12724e;

    /* renamed from: i */
    /* synthetic */ Object f12725i;

    /* renamed from: v */
    final /* synthetic */ WorkOsSessionDelegate f12726v;

    /* renamed from: w */
    int f12727w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1> nv0Var) {
        super(nv0Var);
        this.f12726v = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12725i = obj;
        this.f12727w |= Integer.MIN_VALUE;
        return this.f12726v.m5650F(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$rollback$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {980, 803, 806, 815}, m19203m = "rollback", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$rollback$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12728A;

    /* renamed from: B */
    Object f12729B;

    /* renamed from: L */
    Object f12730L;

    /* renamed from: M */
    long f12731M;

    /* renamed from: N */
    boolean f12732N;

    /* renamed from: O */
    boolean f12733O;

    /* renamed from: P */
    boolean f12734P;

    /* renamed from: Q */
    int f12735Q;

    /* renamed from: R */
    /* synthetic */ Object f12736R;

    /* renamed from: S */
    final /* synthetic */ WorkOsSessionDelegate f12737S;

    /* renamed from: T */
    int f12738T;

    /* renamed from: d */
    Object f12739d;

    /* renamed from: e */
    Object f12740e;

    /* renamed from: i */
    Object f12741i;

    /* renamed from: v */
    Object f12742v;

    /* renamed from: w */
    Object f12743w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$rollback$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$rollback$1> nv0Var) {
        super(nv0Var);
        this.f12737S = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12736R = obj;
        this.f12738T |= Integer.MIN_VALUE;
        return this.f12737S.m5651G(null, 0L, null, false, null, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$signInAdmitted$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {682}, m19203m = "signInAdmitted$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$signInAdmitted$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12744d;

    /* renamed from: e */
    final /* synthetic */ WorkOsSessionDelegate f12745e;

    /* renamed from: i */
    int f12746i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$signInAdmitted$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$signInAdmitted$1> nv0Var) {
        super(nv0Var);
        this.f12745e = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12744d = obj;
        this.f12746i |= Integer.MIN_VALUE;
        return this.f12745e.m5652I(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$signedOutDeliberately$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {672}, m19203m = "signedOutDeliberately$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$signedOutDeliberately$1 extends ContinuationImpl {

    /* renamed from: d */
    /* synthetic */ Object f12747d;

    /* renamed from: e */
    final /* synthetic */ WorkOsSessionDelegate f12748e;

    /* renamed from: i */
    int f12749i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$signedOutDeliberately$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$signedOutDeliberately$1> nv0Var) {
        super(nv0Var);
        this.f12748e = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12747d = obj;
        this.f12749i |= Integer.MIN_VALUE;
        return this.f12748e.m5653J(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$storePrimaryProfile$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {640}, m19203m = "storePrimaryProfile$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$storePrimaryProfile$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12750d;

    /* renamed from: e */
    /* synthetic */ Object f12751e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12752i;

    /* renamed from: v */
    int f12753v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$storePrimaryProfile$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$storePrimaryProfile$1> nv0Var) {
        super(nv0Var);
        this.f12752i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12751e = obj;
        this.f12753v |= Integer.MIN_VALUE;
        return this.f12752i.m5654K(null, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$storedPrimaryProfile$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {629}, m19203m = "storedPrimaryProfile$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$storedPrimaryProfile$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12754d;

    /* renamed from: e */
    /* synthetic */ Object f12755e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12756i;

    /* renamed from: v */
    int f12757v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$storedPrimaryProfile$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$storedPrimaryProfile$1> nv0Var) {
        super(nv0Var);
        this.f12756i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12755e = obj;
        this.f12757v |= Integer.MIN_VALUE;
        return this.f12756i.m5655L(null, this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$storedPrimaryState$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {706, 707, 712}, m19203m = "storedPrimaryState$Flow_App_shared", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$storedPrimaryState$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12758d;

    /* renamed from: e */
    /* synthetic */ Object f12759e;

    /* renamed from: i */
    final /* synthetic */ WorkOsSessionDelegate f12760i;

    /* renamed from: v */
    int f12761v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$storedPrimaryState$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$storedPrimaryState$1> nv0Var) {
        super(nv0Var);
        this.f12760i = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12759e = obj;
        this.f12761v |= Integer.MIN_VALUE;
        return this.f12760i.m5656M(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate$writeBridgeLocked$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsSessionDelegate", m19201f = "WorkOsSessionDelegate.kt", m19202l = {511, 515, 518, 527, 542}, m19203m = "writeBridgeLocked", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate$writeBridgeLocked$1 extends ContinuationImpl {

    /* renamed from: A */
    long f12762A;

    /* renamed from: B */
    int f12763B;

    /* renamed from: L */
    /* synthetic */ Object f12764L;

    /* renamed from: M */
    final /* synthetic */ WorkOsSessionDelegate f12765M;

    /* renamed from: N */
    int f12766N;

    /* renamed from: d */
    Object f12767d;

    /* renamed from: e */
    Object f12768e;

    /* renamed from: i */
    Object f12769i;

    /* renamed from: v */
    Object f12770v;

    /* renamed from: w */
    long f12771w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsSessionDelegate$writeBridgeLocked$1(WorkOsSessionDelegate workOsSessionDelegate, nv0<? super WorkOsSessionDelegate$writeBridgeLocked$1> nv0Var) {
        super(nv0Var);
        this.f12765M = workOsSessionDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5634Q;
        this.f12764L = obj;
        this.f12766N |= Integer.MIN_VALUE;
        m5634Q = this.f12765M.m5634Q(null, null, 0L, null, 0L, 0, this);
        return m5634Q;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsSessionDelegate.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.RefreshCause;
import com.wispr.auth.workos.InterfaceC1772b;
import com.wispr.auth.workos.InterfaceC1774d;
import com.wispr.auth.workos.InterfaceC1776f;
import com.wispr.data.auth.WorkOsSessionStore;
import com.wispr.flow.openapi.apis.AuthenticationApi;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.AbstractC2387g;
import p000.bw6;
import p000.db0;
import p000.f35;
import p000.gw6;
import p000.jv5;
import p000.jz2;
import p000.kw6;
import p000.l53;
import p000.nv0;
import p000.o35;
import p000.ra0;
import p000.s35;
import p000.sx2;
import p000.te1;
import p000.x63;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 b2\u00020\u0001:\u0002>rB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ6\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%H\u0080@¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010%H\u0080@¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010+\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020\u00162\u0006\u0010/\u001a\u00020,H\u0080@¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b2\u0010*J\u0010\u00103\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b3\u0010*J\u0010\u00104\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b4\u0010*J\u0010\u00105\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b5\u0010*J\u0018\u00107\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b7\u00108J\u0010\u0010:\u001a\u000209H\u0080@¢\u0006\u0004\b:\u0010*J\u0010\u0010;\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b;\u0010*J&\u0010>\u001a\u00020\u001a2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010\u0012\u001a\u00020\rH\u0080@¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b@\u0010*JD\u0010D\u001a\u00020\u00162\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010A\u001a\u00020<2\b\b\u0002\u0010B\u001a\u00020\u00162\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010H\u001a\u00020\u0016H\u0002¢\u0006\u0004\bI\u0010JJ:\u0010O\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010N\u001a\u00020MH\u0082@¢\u0006\u0004\bO\u0010PJ:\u0010S\u001a\u00020\"2\u0006\u0010R\u001a\u00020Q2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010N\u001a\u00020MH\u0082@¢\u0006\u0004\bS\u0010TJ@\u0010X\u001a\u00020\"2\u0006\u0010U\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u00102\u0006\u0010W\u001a\u00020\r2\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010N\u001a\u00020MH\u0082@¢\u0006\u0004\bX\u0010YJ+\u0010Z\u001a\u0004\u0018\u00010\u00102\u0006\u0010R\u001a\u00020Q2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\bZ\u0010[J5\u0010^\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020\u00102\b\u0010\\\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020K2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\b`\u0010aJ\u001f\u0010b\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\bb\u0010cJO\u0010i\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020<2\u0006\u0010d\u001a\u00020\u00162\b\u0010e\u001a\u0004\u0018\u00010\u00102\u0006\u0010f\u001a\u00020\u00102\b\u0010g\u001a\u0004\u0018\u00010\r2\u0006\u0010h\u001a\u00020\u00162\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00162\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u001aH\u0002¢\u0006\u0004\bo\u0010pR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010}R\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010}R\u0018\u0010\u0081\u0001\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u00105R\u0018\u0010\u0083\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0018\u0010\u0085\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0082\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b@\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010\u0082\u0001R\u0017\u0010\u0088\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00104R\u0018\u0010\u0089\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u0082\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00104¨\u0006\u008b\u0001"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsSessionDelegate;", "", "Ll53;", AuthSignalTelemetry.C1705a.ARM, "Lcom/wispr/data/auth/WorkOsSessionStore;", ProductResponseJsonKeys.STORE, "Lx63;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analytics", "Lgw6;", "renewalGate", "<init>", "(Ll53;Lcom/wispr/data/auth/WorkOsSessionStore;Lx63;Lgw6;)V", "", "j", "()J", "", "localUserId", "nowEpochMs", "Lcom/wispr/auth/workos/f;", "r", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "", "g", "(J)Z", "expiresAtEpochMs", "", "O", "(J)V", "N", "()Z", "Lcom/wispr/flow/openapi/apis/AuthenticationApi;", "migrationApi", "migratePrimaryEligible", "Lcom/wispr/auth/workos/d;", "u", "(Lcom/wispr/flow/openapi/apis/AuthenticationApi;Ljava/lang/String;JZLnv0;)Ljava/lang/Object;", "Lkw6;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "x", "(Lkw6;Lnv0;)Ljava/lang/Object;", "F", "(Lnv0;)Ljava/lang/Object;", "userId", "Ljv5;", "L", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "profile", "K", "(Ljv5;Lnv0;)Ljava/lang/Object;", "t", "k", "J", "I", "admitted", "y", "(ZLnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/workos/StoredPrimaryState;", "M", "m", "Lcom/wispr/auth/workos/SessionEndReason;", "endReason", "a", "(Lcom/wispr/auth/workos/SessionEndReason;JLnv0;)Ljava/lang/Object;", "l", "primaryEndReason", "spareLivePrimary", "primaryArm", "G", "(Lcom/wispr/auth/workos/SessionEndReason;JLcom/wispr/auth/workos/SessionEndReason;ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "o", "(Ljava/lang/String;)Z", "wideSkew", "n", "(JZ)Z", "Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;", "info", "", "startedAt", "i", "(Lcom/wispr/flow/openapi/apis/AuthenticationApi;Ljava/lang/String;Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;JILnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/workos/b$c;", AuthSignalTelemetry.C1705a.OUTCOME, "w", "(Lcom/wispr/auth/workos/b$c;Ljava/lang/String;Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;JILnv0;)Ljava/lang/Object;", "token", "owner", "expiresAt", "Q", "(Ljava/lang/String;Ljava/lang/String;JLcom/wispr/auth/workos/WorkOsSessionDelegate$a;JILnv0;)Ljava/lang/Object;", "P", "(Lcom/wispr/auth/workos/b$c;Ljava/lang/String;J)Ljava/lang/String;", "reason", "lifetimeSeconds", "A", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;Ljava/lang/Long;)V", "p", "(Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;)V", "q", "(Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;J)V", "wasAdopted", "armAtEnd", "renewalArmAtEnd", "remainingSeconds", "wasPrimary", "C", "(Lcom/wispr/auth/workos/SessionEndReason;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZLjava/lang/String;)V", "z", "(J)Ljava/lang/Long;", "f", "(I)Z", "E", "()V", "Ll53;", "b", "Lcom/wispr/data/auth/WorkOsSessionStore;", "c", "Lx63;", "d", "Lgw6;", "Lkotlinx/coroutines/sync/Mutex;", "e", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "inFlight", "generation", "h", "attempts", "Z", "terminalForSession", "primaryHoldUntilEpochMs", "migrationAlreadyReported", bw6.ADOPTED, "primaryAdopted", "adoptedExpiresAtEpochMs", "lastEndWasPrimary", "lastAttemptEpochMs", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsSessionDelegate {

    /* renamed from: A */
    public static final String f12612A = "initial";

    /* renamed from: B */
    public static final String f12613B = "renewal";

    /* renamed from: r */
    public static final int f12615r = 1;

    /* renamed from: s */
    public static final long f12616s = 30000;

    /* renamed from: t */
    public static final long f12617t = 1800000;

    /* renamed from: u */
    public static final long f12618u = 21600000;

    /* renamed from: v */
    public static final long f12619v = 120000;

    /* renamed from: w */
    public static final long f12620w = 3600000;

    /* renamed from: x */
    public static final long f12621x = 300000;

    /* renamed from: y */
    public static final long f12622y = 900000;

    /* renamed from: z */
    public static final int f12623z = 1000;

    /* renamed from: a, reason: from kotlin metadata */
    private final l53 arm;

    /* renamed from: b, reason: from kotlin metadata */
    private final WorkOsSessionStore store;

    /* renamed from: c, reason: from kotlin metadata */
    private final x63 analytics;

    /* renamed from: d, reason: from kotlin metadata */
    private final gw6 renewalGate;

    /* renamed from: e, reason: from kotlin metadata */
    private final Mutex mutex;

    /* renamed from: f, reason: from kotlin metadata */
    private final AtomicInteger inFlight;

    /* renamed from: g, reason: from kotlin metadata */
    private final AtomicInteger generation;

    /* renamed from: h, reason: from kotlin metadata */
    private volatile int attempts;

    /* renamed from: i, reason: from kotlin metadata */
    private volatile boolean terminalForSession;

    /* renamed from: j, reason: from kotlin metadata */
    private volatile long primaryHoldUntilEpochMs;

    /* renamed from: k, reason: from kotlin metadata */
    private boolean migrationAlreadyReported;

    /* renamed from: l, reason: from kotlin metadata */
    private volatile boolean adopted;

    /* renamed from: m, reason: from kotlin metadata */
    private volatile boolean primaryAdopted;

    /* renamed from: n, reason: from kotlin metadata */
    private volatile long adoptedExpiresAtEpochMs;

    /* renamed from: o, reason: from kotlin metadata */
    private volatile boolean lastEndWasPrimary;

    /* renamed from: p, reason: from kotlin metadata */
    private volatile long lastAttemptEpochMs;

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JD\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b$\u0010\u0012R\u0011\u0010&\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b%\u0010\u000f¨\u0006'"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;", "", "Lcom/wispr/auth/workos/WorkOsArm;", AuthSignalTelemetry.C1705a.ARM, "", "renewalArm", "trigger", "", "sampledIn", "migratePrimaryEligible", "<init>", "(Lcom/wispr/auth/workos/WorkOsArm;Ljava/lang/String;Ljava/lang/String;ZZ)V", "a", "()Lcom/wispr/auth/workos/WorkOsArm;", "b", "()Ljava/lang/String;", "c", "d", "()Z", "e", "f", "(Lcom/wispr/auth/workos/WorkOsArm;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/wispr/auth/workos/WorkOsSessionDelegate$a;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/wispr/auth/workos/WorkOsArm;", "h", "Ljava/lang/String;", "k", "m", "Z", "l", "j", "i", "armLabel", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.auth.workos.WorkOsSessionDelegate$a */
    public static final /* data */ class C1767a {

        /* renamed from: a, reason: from kotlin metadata */
        private final WorkOsArm arm;

        /* renamed from: b, reason: from kotlin metadata */
        private final String renewalArm;

        /* renamed from: c, reason: from kotlin metadata */
        private final String trigger;

        /* renamed from: d, reason: from kotlin metadata */
        private final boolean sampledIn;

        /* renamed from: e, reason: from kotlin metadata */
        private final boolean migratePrimaryEligible;

        public C1767a(WorkOsArm workOsArm, String str, String str2, boolean z, boolean z2) {
            str.getClass();
            str2.getClass();
            this.arm = workOsArm;
            this.renewalArm = str;
            this.trigger = str2;
            this.sampledIn = z;
            this.migratePrimaryEligible = z2;
        }

        /* renamed from: g */
        public static /* synthetic */ C1767a m5670g(C1767a c1767a, WorkOsArm workOsArm, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                workOsArm = c1767a.arm;
            }
            if ((i & 2) != 0) {
                str = c1767a.renewalArm;
            }
            if ((i & 4) != 0) {
                str2 = c1767a.trigger;
            }
            if ((i & 8) != 0) {
                z = c1767a.sampledIn;
            }
            if ((i & 16) != 0) {
                z2 = c1767a.migratePrimaryEligible;
            }
            boolean z3 = z2;
            String str3 = str2;
            return c1767a.m5676f(workOsArm, str, str3, z, z3);
        }

        /* renamed from: a, reason: from getter */
        public final WorkOsArm getArm() {
            return this.arm;
        }

        /* renamed from: b, reason: from getter */
        public final String getRenewalArm() {
            return this.renewalArm;
        }

        /* renamed from: c, reason: from getter */
        public final String getTrigger() {
            return this.trigger;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getSampledIn() {
            return this.sampledIn;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getMigratePrimaryEligible() {
            return this.migratePrimaryEligible;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C1767a)) {
                return false;
            }
            C1767a c1767a = (C1767a) other;
            return this.arm == c1767a.arm && Intrinsics.m14858c(this.renewalArm, c1767a.renewalArm) && Intrinsics.m14858c(this.trigger, c1767a.trigger) && this.sampledIn == c1767a.sampledIn && this.migratePrimaryEligible == c1767a.migratePrimaryEligible;
        }

        /* renamed from: f */
        public final C1767a m5676f(WorkOsArm arm, String renewalArm, String trigger, boolean sampledIn, boolean migratePrimaryEligible) {
            renewalArm.getClass();
            trigger.getClass();
            return new C1767a(arm, renewalArm, trigger, sampledIn, migratePrimaryEligible);
        }

        /* renamed from: h */
        public final WorkOsArm m5677h() {
            return this.arm;
        }

        public int hashCode() {
            WorkOsArm workOsArm = this.arm;
            return Boolean.hashCode(this.migratePrimaryEligible) + xp5.m20973e(xp5.m20974f(xp5.m20974f((workOsArm == null ? 0 : workOsArm.hashCode()) * 31, this.renewalArm, 31), this.trigger, 31), 31, this.sampledIn);
        }

        /* renamed from: i */
        public final String m5678i() {
            String variant;
            WorkOsArm workOsArm = this.arm;
            return (workOsArm == null || (variant = workOsArm.getVariant()) == null) ? "unknown" : variant;
        }

        /* renamed from: j */
        public final boolean m5679j() {
            return this.migratePrimaryEligible;
        }

        /* renamed from: k */
        public final String m5680k() {
            return this.renewalArm;
        }

        /* renamed from: l */
        public final boolean m5681l() {
            return this.sampledIn;
        }

        /* renamed from: m */
        public final String m5682m() {
            return this.trigger;
        }

        public String toString() {
            WorkOsArm workOsArm = this.arm;
            String str = this.renewalArm;
            String str2 = this.trigger;
            boolean z = this.sampledIn;
            boolean z2 = this.migratePrimaryEligible;
            StringBuilder sb = new StringBuilder("AttemptInfo(arm=");
            sb.append(workOsArm);
            sb.append(", renewalArm=");
            sb.append(str);
            sb.append(", trigger=");
            xp5.m20993y(sb, str2, ", sampledIn=", z, ", migratePrimaryEligible=");
            return AbstractC2387g.m11489k(sb, z2, ")");
        }
    }

    public WorkOsSessionDelegate(l53 l53Var, WorkOsSessionStore workOsSessionStore, x63 x63Var, gw6 gw6Var) {
        l53Var.getClass();
        workOsSessionStore.getClass();
        x63Var.getClass();
        gw6Var.getClass();
        this.arm = l53Var;
        this.store = workOsSessionStore;
        this.analytics = x63Var;
        this.renewalGate = gw6Var;
        this.mutex = new MutexImpl();
        this.inFlight = new AtomicInteger(0);
        this.generation = new AtomicInteger(0);
    }

    /* renamed from: A */
    private final void m5627A(String outcome, String reason, C1767a info, Long lifetimeSeconds) {
        boolean z = Intrinsics.m14858c(info.m5682m(), f12613B) && info.m5681l();
        if (!this.migrationAlreadyReported || z) {
            ((AnalyticsInteractor) ((te1) this.analytics).get()).captureWorkOsMigrationResult(outcome, reason, info.m5678i(), info.m5680k(), info.m5682m(), lifetimeSeconds, z ? Integer.valueOf(f12623z) : null, info.m5679j());
        }
    }

    /* renamed from: B */
    public static /* synthetic */ void m5628B(WorkOsSessionDelegate workOsSessionDelegate, String str, String str2, C1767a c1767a, Long l, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        workOsSessionDelegate.m5627A(str, str2, c1767a, l);
    }

    /* renamed from: C */
    private final void m5629C(SessionEndReason endReason, boolean wasAdopted, String armAtEnd, String renewalArmAtEnd, Long remainingSeconds, boolean wasPrimary, String primaryArm) {
        ((AnalyticsInteractor) ((te1) this.analytics).get()).captureWorkOsSessionEnded(endReason.getCom.wispr.auth.AuthSignalTelemetry.a.c java.lang.String(), wasAdopted, armAtEnd, renewalArmAtEnd, remainingSeconds, wasPrimary, primaryArm);
    }

    /* renamed from: D */
    public static /* synthetic */ void m5630D(WorkOsSessionDelegate workOsSessionDelegate, SessionEndReason sessionEndReason, boolean z, String str, String str2, Long l, boolean z2, String str3, int i, Object obj) {
        workOsSessionDelegate.m5629C(sessionEndReason, z, str, str2, l, z2, (i & 64) != 0 ? null : str3);
    }

    /* renamed from: E */
    private final void m5631E() {
        this.generation.incrementAndGet();
        this.terminalForSession = false;
        this.primaryHoldUntilEpochMs = 0L;
        this.migrationAlreadyReported = false;
        this.adopted = false;
        this.primaryAdopted = false;
        this.adoptedExpiresAtEpochMs = 0L;
        this.attempts = 0;
        this.lastAttemptEpochMs = 0L;
        this.arm.m15833e();
        this.renewalGate.m11915c();
    }

    /* renamed from: H */
    public static /* synthetic */ Object m5632H(WorkOsSessionDelegate workOsSessionDelegate, SessionEndReason sessionEndReason, long j, SessionEndReason sessionEndReason2, boolean z, String str, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionEndReason = SessionEndReason.f12536e;
        }
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        if ((i & 4) != 0) {
            sessionEndReason2 = sessionEndReason;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return workOsSessionDelegate.m5651G(sessionEndReason, j, sessionEndReason2, z, str, nv0Var);
    }

    /* renamed from: P */
    private final String m5633P(InterfaceC1772b.c outcome, String localUserId, long nowEpochMs) {
        String accessToken = outcome.m5705d().getAccessToken();
        if (jz2.m14480m(jz2.m14476i(accessToken), null, 2, null) != TokenProvider.f12565v) {
            return bw6.ADOPT_REFUSED_ISSUER;
        }
        Long m14471d = jz2.m14471d(accessToken);
        if (m14471d == null) {
            return "missing_exp";
        }
        if (m14471d.longValue() <= nowEpochMs) {
            return "already_expired";
        }
        String externalId = outcome.m5705d().getUser().getExternalId();
        if (localUserId == null) {
            return "missing_local_user_id";
        }
        if (Intrinsics.m14858c(externalId, localUserId)) {
            return null;
        }
        return "external_id_mismatch";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5634Q(String str, String str2, long j, C1767a c1767a, long j2, int i, nv0<? super InterfaceC1774d> nv0Var) {
        WorkOsSessionDelegate$writeBridgeLocked$1 workOsSessionDelegate$writeBridgeLocked$1;
        Object obj;
        int i2;
        kw6 kw6Var;
        long j3;
        long j4;
        int i3;
        C1767a c1767a2;
        long j5;
        long j6;
        kw6 kw6Var2;
        int i4;
        kw6 kw6Var3;
        C1767a c1767a3;
        C1767a c1767a4;
        if (nv0Var instanceof WorkOsSessionDelegate$writeBridgeLocked$1) {
            workOsSessionDelegate$writeBridgeLocked$1 = (WorkOsSessionDelegate$writeBridgeLocked$1) nv0Var;
            int i5 = workOsSessionDelegate$writeBridgeLocked$1.f12766N;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$writeBridgeLocked$1.f12766N = i5 - Integer.MIN_VALUE;
                obj = workOsSessionDelegate$writeBridgeLocked$1.f12764L;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i2 = workOsSessionDelegate$writeBridgeLocked$1.f12766N;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (this.primaryAdopted) {
                        m5628B(this, bw6.DISCARDED, "primary_live", c1767a, null, 8, null);
                        return InterfaceC1774d.c.f12826a;
                    }
                    kw6Var = new kw6(str, str2, j, null, 8, null);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$writeBridgeLocked$1.f12767d = null;
                    workOsSessionDelegate$writeBridgeLocked$1.f12768e = null;
                    workOsSessionDelegate$writeBridgeLocked$1.f12769i = c1767a;
                    workOsSessionDelegate$writeBridgeLocked$1.f12770v = kw6Var;
                    j3 = j;
                    workOsSessionDelegate$writeBridgeLocked$1.f12771w = j3;
                    j4 = j2;
                    workOsSessionDelegate$writeBridgeLocked$1.f12762A = j4;
                    i3 = i;
                    workOsSessionDelegate$writeBridgeLocked$1.f12763B = i3;
                    workOsSessionDelegate$writeBridgeLocked$1.f12766N = 1;
                    obj = workOsSessionStore.m5790I(kw6Var, workOsSessionDelegate$writeBridgeLocked$1);
                    if (obj != coroutineSingletons) {
                        c1767a2 = c1767a;
                    }
                    return coroutineSingletons;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            c1767a4 = (C1767a) workOsSessionDelegate$writeBridgeLocked$1.f12769i;
                            AbstractC3244b.m14748b(obj);
                            m5628B(this, bw6.STORE_WRITE_FAILED, "marker", c1767a4, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (i2 == 4) {
                            c1767a3 = (C1767a) workOsSessionDelegate$writeBridgeLocked$1.f12769i;
                            AbstractC3244b.m14748b(obj);
                            m5628B(this, bw6.DISCARDED, "account_left", c1767a3, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (i2 != 5) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kw6Var3 = (kw6) workOsSessionDelegate$writeBridgeLocked$1.f12770v;
                        AbstractC3244b.m14748b(obj);
                        this.migrationAlreadyReported = true;
                        return new InterfaceC1774d.a(kw6Var3);
                    }
                    i4 = workOsSessionDelegate$writeBridgeLocked$1.f12763B;
                    j6 = workOsSessionDelegate$writeBridgeLocked$1.f12762A;
                    j5 = workOsSessionDelegate$writeBridgeLocked$1.f12771w;
                    kw6Var2 = (kw6) workOsSessionDelegate$writeBridgeLocked$1.f12770v;
                    c1767a2 = (C1767a) workOsSessionDelegate$writeBridgeLocked$1.f12769i;
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        WorkOsSessionStore workOsSessionStore2 = this.store;
                        workOsSessionDelegate$writeBridgeLocked$1.f12767d = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12768e = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12769i = c1767a2;
                        workOsSessionDelegate$writeBridgeLocked$1.f12770v = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12771w = j5;
                        workOsSessionDelegate$writeBridgeLocked$1.f12762A = j6;
                        workOsSessionDelegate$writeBridgeLocked$1.f12763B = i4;
                        workOsSessionDelegate$writeBridgeLocked$1.f12766N = 3;
                        if (workOsSessionStore2.m5793m(workOsSessionDelegate$writeBridgeLocked$1) != coroutineSingletons) {
                            c1767a4 = c1767a2;
                            m5628B(this, bw6.STORE_WRITE_FAILED, "marker", c1767a4, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                    } else if (m5639f(i4)) {
                        WorkOsSessionStore workOsSessionStore3 = this.store;
                        workOsSessionDelegate$writeBridgeLocked$1.f12767d = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12768e = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12769i = c1767a2;
                        workOsSessionDelegate$writeBridgeLocked$1.f12770v = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12771w = j5;
                        workOsSessionDelegate$writeBridgeLocked$1.f12762A = j6;
                        workOsSessionDelegate$writeBridgeLocked$1.f12763B = i4;
                        workOsSessionDelegate$writeBridgeLocked$1.f12766N = 4;
                        if (workOsSessionStore3.m5793m(workOsSessionDelegate$writeBridgeLocked$1) != coroutineSingletons) {
                            c1767a3 = c1767a2;
                            m5628B(this, bw6.DISCARDED, "account_left", c1767a3, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                    } else {
                        this.adopted = true;
                        this.lastEndWasPrimary = false;
                        this.adoptedExpiresAtEpochMs = j5;
                        this.attempts = 0;
                        m5627A(bw6.ADOPTED, null, c1767a2, new Long((j5 - j6) / 1000));
                        WorkOsSessionStore workOsSessionStore4 = this.store;
                        workOsSessionDelegate$writeBridgeLocked$1.f12767d = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12768e = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12769i = null;
                        workOsSessionDelegate$writeBridgeLocked$1.f12770v = kw6Var2;
                        workOsSessionDelegate$writeBridgeLocked$1.f12771w = j5;
                        workOsSessionDelegate$writeBridgeLocked$1.f12762A = j6;
                        workOsSessionDelegate$writeBridgeLocked$1.f12763B = i4;
                        workOsSessionDelegate$writeBridgeLocked$1.f12766N = 5;
                        if (workOsSessionStore4.m5797x(workOsSessionDelegate$writeBridgeLocked$1) != coroutineSingletons) {
                            kw6Var3 = kw6Var2;
                            this.migrationAlreadyReported = true;
                            return new InterfaceC1774d.a(kw6Var3);
                        }
                    }
                    return coroutineSingletons;
                }
                int i6 = workOsSessionDelegate$writeBridgeLocked$1.f12763B;
                long j7 = workOsSessionDelegate$writeBridgeLocked$1.f12762A;
                long j8 = workOsSessionDelegate$writeBridgeLocked$1.f12771w;
                kw6Var = (kw6) workOsSessionDelegate$writeBridgeLocked$1.f12770v;
                c1767a2 = (C1767a) workOsSessionDelegate$writeBridgeLocked$1.f12769i;
                AbstractC3244b.m14748b(obj);
                j4 = j7;
                j3 = j8;
                i3 = i6;
                if (((Boolean) obj).booleanValue()) {
                    m5628B(this, bw6.STORE_WRITE_FAILED, "record", c1767a2, null, 8, null);
                    return InterfaceC1774d.c.f12826a;
                }
                WorkOsSessionStore workOsSessionStore5 = this.store;
                TokenProvider tokenProvider = TokenProvider.f12565v;
                workOsSessionDelegate$writeBridgeLocked$1.f12767d = null;
                workOsSessionDelegate$writeBridgeLocked$1.f12768e = null;
                workOsSessionDelegate$writeBridgeLocked$1.f12769i = c1767a2;
                workOsSessionDelegate$writeBridgeLocked$1.f12770v = kw6Var;
                workOsSessionDelegate$writeBridgeLocked$1.f12771w = j3;
                workOsSessionDelegate$writeBridgeLocked$1.f12762A = j4;
                workOsSessionDelegate$writeBridgeLocked$1.f12763B = i3;
                workOsSessionDelegate$writeBridgeLocked$1.f12766N = 2;
                obj = workOsSessionStore5.m5785D(tokenProvider, workOsSessionDelegate$writeBridgeLocked$1);
                if (obj != coroutineSingletons) {
                    long j9 = j4;
                    j5 = j3;
                    j6 = j9;
                    kw6Var2 = kw6Var;
                    i4 = i3;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return coroutineSingletons;
            }
        }
        workOsSessionDelegate$writeBridgeLocked$1 = new WorkOsSessionDelegate$writeBridgeLocked$1(this, nv0Var);
        obj = workOsSessionDelegate$writeBridgeLocked$1.f12764L;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = workOsSessionDelegate$writeBridgeLocked$1.f12766N;
        if (i2 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m5635b(WorkOsSessionDelegate workOsSessionDelegate, SessionEndReason sessionEndReason, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionEndReason = null;
        }
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return workOsSessionDelegate.m5659a(sessionEndReason, j, nv0Var);
    }

    /* renamed from: f */
    private final boolean m5639f(int startedAt) {
        return this.generation.get() != startedAt;
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m5640h(WorkOsSessionDelegate workOsSessionDelegate, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return workOsSessionDelegate.m5660g(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0068  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5641i(AuthenticationApi authenticationApi, String str, C1767a c1767a, long j, int i, nv0<? super InterfaceC1774d> nv0Var) {
        WorkOsSessionDelegate$attempt$1 workOsSessionDelegate$attempt$1;
        int i2;
        C1767a c1767a2;
        int i3;
        NonCancellable nonCancellable;
        WorkOsSessionDelegate$attempt$outcome$1 workOsSessionDelegate$attempt$outcome$1;
        String str2;
        C1767a c1767a3;
        int i4;
        long j2;
        try {
            try {
                if (nv0Var instanceof WorkOsSessionDelegate$attempt$1) {
                    workOsSessionDelegate$attempt$1 = (WorkOsSessionDelegate$attempt$1) nv0Var;
                    int i5 = workOsSessionDelegate$attempt$1.f12657M;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        workOsSessionDelegate$attempt$1.f12657M = i5 - Integer.MIN_VALUE;
                        WorkOsSessionDelegate$attempt$1 workOsSessionDelegate$attempt$12 = workOsSessionDelegate$attempt$1;
                        Object obj = workOsSessionDelegate$attempt$12.f12655B;
                        Object obj2 = CoroutineSingletons.f27361d;
                        i2 = workOsSessionDelegate$attempt$12.f12657M;
                        if (i2 != 0) {
                            AbstractC3244b.m14748b(obj);
                            this.attempts++;
                            this.lastAttemptEpochMs = j;
                            try {
                                nonCancellable = NonCancellable.f28653d;
                                workOsSessionDelegate$attempt$outcome$1 = new WorkOsSessionDelegate$attempt$outcome$1(authenticationApi, null);
                                workOsSessionDelegate$attempt$12.f12658d = null;
                                str2 = str;
                                workOsSessionDelegate$attempt$12.f12659e = str2;
                                c1767a2 = c1767a;
                            } catch (Exception e) {
                                e = e;
                                c1767a2 = c1767a;
                            }
                            try {
                                workOsSessionDelegate$attempt$12.f12660i = c1767a2;
                                workOsSessionDelegate$attempt$12.f12662w = j;
                                i3 = i;
                            } catch (Exception e2) {
                                e = e2;
                                i3 = i;
                                RefreshCause m17369a = o35.m17369a(null, e);
                                boolean m5715f = C1773c.m5715f(e);
                                String m5717h = !m5715f ? C1773c.f12819a : m17369a == RefreshCause.f11831e ? C1773c.m5717h(e) : m17369a.getLabel();
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#workos migrate failed cause=", m5717h, " type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                                if (!m5639f(i3)) {
                                    m5628B(this, bw6.DISCARDED, "account_left", c1767a2, null, 8, null);
                                    return InterfaceC1774d.c.f12826a;
                                }
                                if (o35.m17372d(m17369a)) {
                                    m5644p(c1767a2);
                                }
                                m5628B(this, m5715f ? bw6.RETRYABLE : bw6.TRANSPORT_FAILED, m5717h, c1767a2, null, 8, null);
                                return InterfaceC1774d.c.f12826a;
                            }
                            try {
                                workOsSessionDelegate$attempt$12.f12654A = i3;
                                workOsSessionDelegate$attempt$12.f12657M = 1;
                                obj = BuildersKt.m15243g(nonCancellable, workOsSessionDelegate$attempt$outcome$1, workOsSessionDelegate$attempt$12);
                                if (obj != obj2) {
                                    c1767a3 = c1767a2;
                                    i4 = i3;
                                    j2 = j;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                RefreshCause m17369a2 = o35.m17369a(null, e);
                                boolean m5715f2 = C1773c.m5715f(e);
                                if (!m5715f2) {
                                }
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#workos migrate failed cause=", m5717h, " type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                                if (!m5639f(i3)) {
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                AbstractC3244b.m14748b(obj);
                                return obj;
                            }
                            int i6 = workOsSessionDelegate$attempt$12.f12654A;
                            long j3 = workOsSessionDelegate$attempt$12.f12662w;
                            C1767a c1767a4 = (C1767a) workOsSessionDelegate$attempt$12.f12660i;
                            str2 = (String) workOsSessionDelegate$attempt$12.f12659e;
                            try {
                                AbstractC3244b.m14748b(obj);
                                j2 = j3;
                                c1767a3 = c1767a4;
                                i4 = i6;
                            } catch (Exception e4) {
                                e = e4;
                                i3 = i6;
                                c1767a2 = c1767a4;
                                RefreshCause m17369a22 = o35.m17369a(null, e);
                                boolean m5715f22 = C1773c.m5715f(e);
                                if (!m5715f22) {
                                }
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#workos migrate failed cause=", m5717h, " type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                                if (!m5639f(i3)) {
                                }
                            }
                        }
                        String str3 = str2;
                        long j4 = j2;
                        InterfaceC1772b interfaceC1772b = (InterfaceC1772b) obj;
                        if (!m5639f(i4)) {
                            m5628B(this, bw6.DISCARDED, "account_left", c1767a3, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (interfaceC1772b instanceof InterfaceC1772b.b) {
                            InterfaceC1772b.b bVar = (InterfaceC1772b.b) interfaceC1772b;
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos migrate retryable reason=" + bVar.m5701d() + " attempt=" + this.attempts);
                            m5628B(this, bw6.RETRYABLE, bVar.m5701d(), c1767a3, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (interfaceC1772b instanceof InterfaceC1772b.d) {
                            InterfaceC1772b.d dVar = (InterfaceC1772b.d) interfaceC1772b;
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos migrate terminal reason=", dVar.m5709d()), (Throwable) null, 4, (Object) null);
                            m5644p(c1767a3);
                            m5628B(this, bw6.TERMINAL, dVar.m5709d(), c1767a3, null, 8, null);
                            return InterfaceC1774d.d.f12827a;
                        }
                        if (Intrinsics.m14858c(interfaceC1772b, InterfaceC1772b.a.f12815a)) {
                            m5645q(c1767a3, j4);
                            m5628B(this, bw6.ALREADY_MIGRATED, null, c1767a3, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (!(interfaceC1772b instanceof InterfaceC1772b.c)) {
                            ra0.m18540d();
                            return null;
                        }
                        workOsSessionDelegate$attempt$12.f12658d = null;
                        workOsSessionDelegate$attempt$12.f12659e = null;
                        workOsSessionDelegate$attempt$12.f12660i = null;
                        workOsSessionDelegate$attempt$12.f12661v = null;
                        workOsSessionDelegate$attempt$12.f12662w = j4;
                        workOsSessionDelegate$attempt$12.f12654A = i4;
                        workOsSessionDelegate$attempt$12.f12657M = 2;
                        Object m5648w = m5648w((InterfaceC1772b.c) interfaceC1772b, str3, c1767a3, j4, i4, workOsSessionDelegate$attempt$12);
                        return m5648w == obj2 ? obj2 : m5648w;
                    }
                }
                InterfaceC1772b interfaceC1772b2 = (InterfaceC1772b) obj;
                if (!m5639f(i4)) {
                }
            } catch (Exception e5) {
                e = e5;
                c1767a2 = c1767a3;
                i3 = i4;
                RefreshCause m17369a222 = o35.m17369a(null, e);
                boolean m5715f222 = C1773c.m5715f(e);
                if (!m5715f222) {
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#workos migrate failed cause=", m5717h, " type=", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
                if (!m5639f(i3)) {
                }
            }
            if (i2 != 0) {
            }
            String str32 = str2;
            long j42 = j2;
        } catch (CancellationException e6) {
            throw e6;
        }
        workOsSessionDelegate$attempt$1 = new WorkOsSessionDelegate$attempt$1(this, nv0Var);
        WorkOsSessionDelegate$attempt$1 workOsSessionDelegate$attempt$122 = workOsSessionDelegate$attempt$1;
        Object obj3 = workOsSessionDelegate$attempt$122.f12655B;
        Object obj22 = CoroutineSingletons.f27361d;
        i2 = workOsSessionDelegate$attempt$122.f12657M;
    }

    /* renamed from: n */
    private final boolean m5642n(long nowEpochMs, boolean wideSkew) {
        return s35.m18890a(this.adoptedExpiresAtEpochMs, nowEpochMs, wideSkew ? 3600000L : 300000L, 0L) == 0;
    }

    /* renamed from: o */
    private final boolean m5643o(String localUserId) {
        return Math.floorMod(localUserId.hashCode(), ColorExtractionConstants.MAX_PIXEL_SAMPLES) < 1000;
    }

    /* renamed from: p */
    private final void m5644p(C1767a info) {
        if (info.m5679j()) {
            return;
        }
        this.terminalForSession = true;
    }

    /* renamed from: q */
    private final void m5645q(C1767a info, long nowEpochMs) {
        if (info.m5679j()) {
            this.primaryHoldUntilEpochMs = nowEpochMs + f12618u;
        } else {
            this.terminalForSession = true;
        }
    }

    /* renamed from: s */
    public static /* synthetic */ Object m5646s(WorkOsSessionDelegate workOsSessionDelegate, String str, long j, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return workOsSessionDelegate.m5665r(str, j, nv0Var);
    }

    /* renamed from: v */
    public static /* synthetic */ Object m5647v(WorkOsSessionDelegate workOsSessionDelegate, AuthenticationApi authenticationApi, String str, long j, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = false;
        }
        return workOsSessionDelegate.m5667u(authenticationApi, str, j2, z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5648w(InterfaceC1772b.c cVar, String str, C1767a c1767a, long j, int i, nv0<? super InterfaceC1774d> nv0Var) {
        WorkOsSessionDelegate$onSuccess$1 workOsSessionDelegate$onSuccess$1;
        Object obj;
        Object obj2;
        int i2;
        String accessToken;
        long longValue;
        long j2;
        C1767a c1767a2;
        Mutex mutex;
        int i3;
        String str2;
        Mutex mutex2;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$onSuccess$1) {
                workOsSessionDelegate$onSuccess$1 = (WorkOsSessionDelegate$onSuccess$1) nv0Var;
                int i4 = workOsSessionDelegate$onSuccess$1.f12707R;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$onSuccess$1.f12707R = i4 - Integer.MIN_VALUE;
                    WorkOsSessionDelegate$onSuccess$1 workOsSessionDelegate$onSuccess$12 = workOsSessionDelegate$onSuccess$1;
                    obj = workOsSessionDelegate$onSuccess$12.f12705P;
                    obj2 = CoroutineSingletons.f27361d;
                    i2 = workOsSessionDelegate$onSuccess$12.f12707R;
                    if (i2 != 0) {
                        AbstractC3244b.m14748b(obj);
                        accessToken = cVar.m5705d().getAccessToken();
                        String m5633P = m5633P(cVar, str, j);
                        if (m5633P != null) {
                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#workos migrate rejected reason=", m5633P, " arm=", c1767a.m5678i()), (Throwable) null, 4, (Object) null);
                            m5645q(c1767a, j);
                            m5628B(this, "rejected", m5633P, c1767a, null, 8, null);
                            return InterfaceC1774d.d.f12827a;
                        }
                        if (str == null) {
                            return InterfaceC1774d.c.f12826a;
                        }
                        String refreshToken = cVar.m5705d().getRefreshToken();
                        if (c1767a.m5679j() && !StringsKt.m15169N(refreshToken)) {
                            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#workos migrate returned a refresh token; handing off for primary adoption");
                            return new InterfaceC1774d.b(accessToken, refreshToken, str);
                        }
                        if (jz2.m14478k(c1767a.m5677h(), accessToken) != TokenProvider.f12565v) {
                            AbstractC2387g.m11503y("#workos validated ok without adopting arm=", c1767a.m5678i(), KotlinExtensionKt.tag(this));
                            m5645q(c1767a, j);
                            m5628B(this, bw6.VALIDATED_ONLY, null, c1767a, null, 8, null);
                            return InterfaceC1774d.c.f12826a;
                        }
                        Long m14471d = jz2.m14471d(accessToken);
                        if (m14471d == null) {
                            return InterfaceC1774d.c.f12826a;
                        }
                        longValue = m14471d.longValue();
                        Mutex mutex3 = this.mutex;
                        workOsSessionDelegate$onSuccess$12.f12708d = null;
                        workOsSessionDelegate$onSuccess$12.f12709e = null;
                        workOsSessionDelegate$onSuccess$12.f12710i = c1767a;
                        workOsSessionDelegate$onSuccess$12.f12711v = accessToken;
                        workOsSessionDelegate$onSuccess$12.f12712w = null;
                        workOsSessionDelegate$onSuccess$12.f12699A = str;
                        workOsSessionDelegate$onSuccess$12.f12700B = null;
                        workOsSessionDelegate$onSuccess$12.f12701L = mutex3;
                        workOsSessionDelegate$onSuccess$12.f12702M = j;
                        workOsSessionDelegate$onSuccess$12.f12704O = i;
                        workOsSessionDelegate$onSuccess$12.f12703N = longValue;
                        workOsSessionDelegate$onSuccess$12.f12707R = 1;
                        if (mutex3.mo15604g(workOsSessionDelegate$onSuccess$12) != obj2) {
                            j2 = j;
                            c1767a2 = c1767a;
                            mutex = mutex3;
                            i3 = i;
                            str2 = str;
                        }
                        return obj2;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = (Mutex) workOsSessionDelegate$onSuccess$12.f12701L;
                        try {
                            AbstractC3244b.m14748b(obj);
                            InterfaceC1774d interfaceC1774d = (InterfaceC1774d) obj;
                            mutex2.mo15605p(null);
                            return interfaceC1774d;
                        } catch (Throwable th) {
                            th = th;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    long j3 = workOsSessionDelegate$onSuccess$12.f12703N;
                    int i5 = workOsSessionDelegate$onSuccess$12.f12704O;
                    long j4 = workOsSessionDelegate$onSuccess$12.f12702M;
                    Mutex mutex4 = (Mutex) workOsSessionDelegate$onSuccess$12.f12701L;
                    String str3 = (String) workOsSessionDelegate$onSuccess$12.f12699A;
                    accessToken = (String) workOsSessionDelegate$onSuccess$12.f12711v;
                    C1767a c1767a3 = (C1767a) workOsSessionDelegate$onSuccess$12.f12710i;
                    AbstractC3244b.m14748b(obj);
                    j2 = j4;
                    c1767a2 = c1767a3;
                    longValue = j3;
                    str2 = str3;
                    mutex = mutex4;
                    i3 = i5;
                    long j5 = j2;
                    String str4 = accessToken;
                    workOsSessionDelegate$onSuccess$12.f12708d = null;
                    workOsSessionDelegate$onSuccess$12.f12709e = null;
                    workOsSessionDelegate$onSuccess$12.f12710i = null;
                    workOsSessionDelegate$onSuccess$12.f12711v = null;
                    workOsSessionDelegate$onSuccess$12.f12712w = null;
                    workOsSessionDelegate$onSuccess$12.f12699A = null;
                    workOsSessionDelegate$onSuccess$12.f12700B = null;
                    workOsSessionDelegate$onSuccess$12.f12701L = mutex;
                    workOsSessionDelegate$onSuccess$12.f12702M = j5;
                    workOsSessionDelegate$onSuccess$12.f12704O = i3;
                    workOsSessionDelegate$onSuccess$12.f12703N = longValue;
                    workOsSessionDelegate$onSuccess$12.f12707R = 2;
                    obj = m5634Q(str4, str2, longValue, c1767a2, j5, i3, workOsSessionDelegate$onSuccess$12);
                    if (obj != obj2) {
                        mutex2 = mutex;
                        InterfaceC1774d interfaceC1774d2 = (InterfaceC1774d) obj;
                        mutex2.mo15605p(null);
                        return interfaceC1774d2;
                    }
                    return obj2;
                }
            }
            workOsSessionDelegate$onSuccess$12.f12708d = null;
            workOsSessionDelegate$onSuccess$12.f12709e = null;
            workOsSessionDelegate$onSuccess$12.f12710i = null;
            workOsSessionDelegate$onSuccess$12.f12711v = null;
            workOsSessionDelegate$onSuccess$12.f12712w = null;
            workOsSessionDelegate$onSuccess$12.f12699A = null;
            workOsSessionDelegate$onSuccess$12.f12700B = null;
            workOsSessionDelegate$onSuccess$12.f12701L = mutex;
            workOsSessionDelegate$onSuccess$12.f12702M = j5;
            workOsSessionDelegate$onSuccess$12.f12704O = i3;
            workOsSessionDelegate$onSuccess$12.f12703N = longValue;
            workOsSessionDelegate$onSuccess$12.f12707R = 2;
            obj = m5634Q(str4, str2, longValue, c1767a2, j5, i3, workOsSessionDelegate$onSuccess$12);
            if (obj != obj2) {
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$onSuccess$1 = new WorkOsSessionDelegate$onSuccess$1(this, nv0Var);
        WorkOsSessionDelegate$onSuccess$1 workOsSessionDelegate$onSuccess$122 = workOsSessionDelegate$onSuccess$1;
        obj = workOsSessionDelegate$onSuccess$122.f12705P;
        obj2 = CoroutineSingletons.f27361d;
        i2 = workOsSessionDelegate$onSuccess$122.f12707R;
        if (i2 != 0) {
        }
        long j52 = j2;
        String str42 = accessToken;
    }

    /* renamed from: z */
    private final Long m5649z(long nowEpochMs) {
        if (this.adoptedExpiresAtEpochMs == 0) {
            return null;
        }
        return Long.valueOf((this.adoptedExpiresAtEpochMs - nowEpochMs) / 1000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0074, code lost:
    
        if (r11.mo15604g(r0) == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:24:0x0097, B:27:0x009c, B:30:0x00a3, B:32:0x00b1, B:36:0x00d1, B:16:0x0084, B:21:0x008a, B:11:0x0077), top: B:10:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1 A[Catch: all -> 0x00cc, TryCatch #1 {all -> 0x00cc, blocks: (B:24:0x0097, B:27:0x009c, B:30:0x00a3, B:32:0x00b1, B:36:0x00d1, B:16:0x0084, B:21:0x008a, B:11:0x0077), top: B:10:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #1 {all -> 0x00cc, blocks: (B:24:0x0097, B:27:0x009c, B:30:0x00a3, B:32:0x00b1, B:36:0x00d1, B:16:0x0084, B:21:0x008a, B:11:0x0077), top: B:10:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5650F(nv0<? super kw6> nv0Var) {
        WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1 workOsSessionDelegate$restoreBrokeredSessionOrNull$1;
        CoroutineSingletons coroutineSingletons;
        ?? r2;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Object obj;
        kw6 kw6Var;
        Object obj2;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1) {
                workOsSessionDelegate$restoreBrokeredSessionOrNull$1 = (WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1) nv0Var;
                int i = workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w;
                if ((i & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = i - Integer.MIN_VALUE;
                    Object obj3 = workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12725i;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    r2 = workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w;
                    if (r2 != 0) {
                        AbstractC3244b.m14748b(obj3);
                        mutex = this.mutex;
                        workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d = mutex;
                        workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = 1;
                    } else if (r2 != 1) {
                        try {
                            if (r2 == 2) {
                                Mutex mutex3 = (Mutex) workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d;
                                AbstractC3244b.m14748b(obj3);
                                obj2 = obj3;
                                mutex = mutex3;
                                if (obj2 == TokenProvider.f12565v) {
                                    WorkOsSessionStore workOsSessionStore = this.store;
                                    workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d = mutex;
                                    workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = 3;
                                    obj = WorkOsSessionStore.m5764B(workOsSessionStore, false, workOsSessionDelegate$restoreBrokeredSessionOrNull$1, 1, null);
                                    if (obj == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    kw6Var = (kw6) obj;
                                    if (kw6Var != null) {
                                        if (jz2.m14472e(kw6Var.m15745g(), kw6Var.m15748j())) {
                                        }
                                    }
                                }
                                kw6Var = null;
                                mutex.mo15605p(null);
                                return kw6Var;
                            }
                            if (r2 != 3) {
                                if (r2 != 4) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex2 = (Mutex) workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d;
                                try {
                                    AbstractC3244b.m14748b(obj3);
                                    mutex = mutex2;
                                    kw6Var = null;
                                    mutex.mo15605p(null);
                                    return kw6Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mutex2.mo15605p(null);
                                    throw th;
                                }
                            }
                            Mutex mutex4 = (Mutex) workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d;
                            AbstractC3244b.m14748b(obj3);
                            obj = obj3;
                            mutex = mutex4;
                            kw6Var = (kw6) obj;
                            if (kw6Var != null && kw6Var.m15747i() != null) {
                                if (jz2.m14472e(kw6Var.m15745g(), kw6Var.m15748j())) {
                                    this.adopted = true;
                                    this.primaryAdopted = true;
                                    this.lastEndWasPrimary = false;
                                    this.adoptedExpiresAtEpochMs = kw6Var.m15746h();
                                    mutex.mo15605p(null);
                                    return kw6Var;
                                }
                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos primary restore identity contradicted the record; clearing", (Throwable) null, 4, (Object) null);
                                WorkOsSessionStore workOsSessionStore2 = this.store;
                                workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d = mutex;
                                workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12724e = null;
                                workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = 4;
                                if (workOsSessionStore2.m5793m(workOsSessionDelegate$restoreBrokeredSessionOrNull$1) != coroutineSingletons) {
                                    mutex2 = mutex;
                                    mutex = mutex2;
                                }
                                return coroutineSingletons;
                            }
                            kw6Var = null;
                            mutex.mo15605p(null);
                            return kw6Var;
                        } catch (Throwable th3) {
                            th = th3;
                            mutex2 = r2;
                        }
                    } else {
                        Mutex mutex5 = (Mutex) workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d;
                        AbstractC3244b.m14748b(obj3);
                        mutex = mutex5;
                    }
                    WorkOsSessionStore workOsSessionStore3 = this.store;
                    workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d = mutex;
                    workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = 2;
                    obj2 = workOsSessionStore3.m5792k(workOsSessionDelegate$restoreBrokeredSessionOrNull$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (obj2 == TokenProvider.f12565v) {
                    }
                    kw6Var = null;
                    mutex.mo15605p(null);
                    return kw6Var;
                }
            }
            WorkOsSessionStore workOsSessionStore32 = this.store;
            workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12723d = mutex;
            workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w = 2;
            obj2 = workOsSessionStore32.m5792k(workOsSessionDelegate$restoreBrokeredSessionOrNull$1);
            if (obj2 == coroutineSingletons) {
            }
            if (obj2 == TokenProvider.f12565v) {
            }
            kw6Var = null;
            mutex.mo15605p(null);
            return kw6Var;
        } catch (Throwable th4) {
            Mutex mutex6 = mutex;
            th = th4;
            mutex2 = mutex6;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$restoreBrokeredSessionOrNull$1 = new WorkOsSessionDelegate$restoreBrokeredSessionOrNull$1(this, nv0Var);
        Object obj32 = workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12725i;
        coroutineSingletons = CoroutineSingletons.f27361d;
        r2 = workOsSessionDelegate$restoreBrokeredSessionOrNull$1.f12727w;
        if (r2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b2 A[Catch: all -> 0x01b7, TRY_LEAVE, TryCatch #2 {all -> 0x01b7, blocks: (B:18:0x0227, B:39:0x01ae, B:41:0x01b2), top: B:38:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5651G(SessionEndReason sessionEndReason, long j, SessionEndReason sessionEndReason2, boolean z, String str, nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$rollback$1 workOsSessionDelegate$rollback$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        SessionEndReason sessionEndReason3;
        Mutex mutex;
        boolean z2;
        SessionEndReason sessionEndReason4;
        String str2;
        long j2;
        Mutex mutex2;
        String m11918f;
        SessionEndReason sessionEndReason5;
        boolean z3;
        Mutex mutex3;
        boolean z4;
        SessionEndReason sessionEndReason6;
        String str3;
        String str4;
        Long l;
        boolean z5;
        boolean z6;
        boolean z7;
        String str5;
        String str6;
        String str7;
        long j3;
        boolean z8;
        boolean z9;
        boolean z10;
        String str8;
        Long l2;
        String str9;
        String str10;
        boolean z11;
        SessionEndReason sessionEndReason7;
        ?? r6;
        String str11;
        WorkOsSessionStore workOsSessionStore;
        int i2;
        Long l3;
        long j4;
        boolean z12;
        boolean z13;
        kw6 kw6Var;
        Object obj2;
        boolean z14;
        if (nv0Var instanceof WorkOsSessionDelegate$rollback$1) {
            workOsSessionDelegate$rollback$1 = (WorkOsSessionDelegate$rollback$1) nv0Var;
            int i3 = workOsSessionDelegate$rollback$1.f12738T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$rollback$1.f12738T = i3 - Integer.MIN_VALUE;
                WorkOsSessionDelegate$rollback$1 workOsSessionDelegate$rollback$12 = workOsSessionDelegate$rollback$1;
                obj = workOsSessionDelegate$rollback$12.f12736R;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$rollback$12.f12738T;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Mutex mutex4 = this.mutex;
                    sessionEndReason3 = sessionEndReason;
                    workOsSessionDelegate$rollback$12.f12739d = sessionEndReason3;
                    workOsSessionDelegate$rollback$12.f12740e = sessionEndReason2;
                    workOsSessionDelegate$rollback$12.f12741i = str;
                    workOsSessionDelegate$rollback$12.f12742v = mutex4;
                    workOsSessionDelegate$rollback$12.f12731M = j;
                    workOsSessionDelegate$rollback$12.f12732N = z;
                    workOsSessionDelegate$rollback$12.f12738T = 1;
                    if (mutex4.mo15604g(workOsSessionDelegate$rollback$12) != coroutineSingletons) {
                        mutex = mutex4;
                        z2 = z;
                        sessionEndReason4 = sessionEndReason2;
                        str2 = str;
                        j2 = j;
                    }
                    return coroutineSingletons;
                }
                if (i != 1) {
                    if (i == 2) {
                        z3 = workOsSessionDelegate$rollback$12.f12734P;
                        boolean z15 = workOsSessionDelegate$rollback$12.f12733O;
                        boolean z16 = workOsSessionDelegate$rollback$12.f12732N;
                        long j5 = workOsSessionDelegate$rollback$12.f12731M;
                        Long l4 = (Long) workOsSessionDelegate$rollback$12.f12729B;
                        String str12 = (String) workOsSessionDelegate$rollback$12.f12728A;
                        String str13 = (String) workOsSessionDelegate$rollback$12.f12743w;
                        mutex3 = (Mutex) workOsSessionDelegate$rollback$12.f12742v;
                        str4 = (String) workOsSessionDelegate$rollback$12.f12741i;
                        SessionEndReason sessionEndReason8 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12740e;
                        SessionEndReason sessionEndReason9 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12739d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            sessionEndReason5 = sessionEndReason9;
                            z4 = z15;
                            z5 = z16;
                            j2 = j5;
                            l = l4;
                            str3 = str13;
                            sessionEndReason6 = sessionEndReason8;
                            m11918f = str12;
                            if (obj == TokenProvider.f12565v) {
                                mutex2 = mutex3;
                                z14 = false;
                                Boolean valueOf = Boolean.valueOf(z14);
                                mutex2.mo15605p(null);
                                return valueOf;
                            }
                            if (!z3) {
                                WorkOsSessionStore workOsSessionStore2 = this.store;
                                workOsSessionDelegate$rollback$12.f12739d = sessionEndReason5;
                                workOsSessionDelegate$rollback$12.f12740e = sessionEndReason6;
                                workOsSessionDelegate$rollback$12.f12741i = str4;
                                workOsSessionDelegate$rollback$12.f12742v = mutex3;
                                workOsSessionDelegate$rollback$12.f12743w = str3;
                                workOsSessionDelegate$rollback$12.f12728A = m11918f;
                                workOsSessionDelegate$rollback$12.f12729B = l;
                                workOsSessionDelegate$rollback$12.f12731M = j2;
                                workOsSessionDelegate$rollback$12.f12732N = z5;
                                workOsSessionDelegate$rollback$12.f12733O = z4;
                                workOsSessionDelegate$rollback$12.f12734P = z3;
                                workOsSessionDelegate$rollback$12.f12738T = 3;
                                obj = workOsSessionStore2.m5783A(false, workOsSessionDelegate$rollback$12);
                                coroutineSingletons = coroutineSingletons;
                                if (obj != coroutineSingletons) {
                                    z6 = z4;
                                    z7 = z3;
                                    mutex2 = mutex3;
                                    str5 = str4;
                                    str6 = m11918f;
                                    str7 = str3;
                                    l3 = l;
                                    j4 = j2;
                                    z12 = z5;
                                    z13 = z6;
                                    kw6Var = (kw6) obj;
                                    if ((kw6Var == null ? kw6Var.m15747i() : null) != null) {
                                    }
                                }
                                return coroutineSingletons;
                            }
                            coroutineSingletons = coroutineSingletons;
                            String str14 = str3;
                            z9 = z3;
                            z11 = z4;
                            str10 = str14;
                            sessionEndReason7 = sessionEndReason5;
                            z8 = z5;
                            str9 = m11918f;
                            long j6 = j2;
                            l2 = l;
                            str8 = str4;
                            z10 = true;
                            j3 = j6;
                            this.lastEndWasPrimary = z10;
                            if (z10) {
                            }
                            if (z10) {
                            }
                            m5629C(sessionEndReason7, z11, str10, str9, l2, r6, str11);
                            workOsSessionStore = this.store;
                            workOsSessionDelegate$rollback$12.f12739d = null;
                            workOsSessionDelegate$rollback$12.f12740e = null;
                            workOsSessionDelegate$rollback$12.f12741i = null;
                            workOsSessionDelegate$rollback$12.f12742v = mutex3;
                            workOsSessionDelegate$rollback$12.f12743w = null;
                            workOsSessionDelegate$rollback$12.f12728A = null;
                            workOsSessionDelegate$rollback$12.f12729B = null;
                            workOsSessionDelegate$rollback$12.f12730L = null;
                            workOsSessionDelegate$rollback$12.f12731M = j3;
                            workOsSessionDelegate$rollback$12.f12732N = z8;
                            workOsSessionDelegate$rollback$12.f12733O = z11;
                            workOsSessionDelegate$rollback$12.f12734P = z9;
                            workOsSessionDelegate$rollback$12.f12735Q = r6;
                            workOsSessionDelegate$rollback$12.f12738T = 4;
                            if (workOsSessionStore.m5793m(workOsSessionDelegate$rollback$12) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        } catch (Throwable th) {
                            th = th;
                            mutex2 = mutex3;
                            obj2 = null;
                            mutex2.mo15605p(obj2);
                            throw th;
                        }
                    }
                    if (i != 3) {
                        if (i != 4) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i2 = workOsSessionDelegate$rollback$12.f12735Q;
                        mutex2 = (Mutex) workOsSessionDelegate$rollback$12.f12742v;
                        try {
                            AbstractC3244b.m14748b(obj);
                            if (i2 != 0) {
                                z14 = true;
                                Boolean valueOf2 = Boolean.valueOf(z14);
                                mutex2.mo15605p(null);
                                return valueOf2;
                            }
                            z14 = false;
                            Boolean valueOf22 = Boolean.valueOf(z14);
                            mutex2.mo15605p(null);
                            return valueOf22;
                        } catch (Throwable th2) {
                            th = th2;
                            obj2 = null;
                            mutex2.mo15605p(obj2);
                            throw th;
                        }
                    }
                    boolean z17 = workOsSessionDelegate$rollback$12.f12734P;
                    boolean z18 = workOsSessionDelegate$rollback$12.f12733O;
                    z5 = workOsSessionDelegate$rollback$12.f12732N;
                    j2 = workOsSessionDelegate$rollback$12.f12731M;
                    l = (Long) workOsSessionDelegate$rollback$12.f12729B;
                    str6 = (String) workOsSessionDelegate$rollback$12.f12728A;
                    str7 = (String) workOsSessionDelegate$rollback$12.f12743w;
                    Mutex mutex5 = (Mutex) workOsSessionDelegate$rollback$12.f12742v;
                    str5 = (String) workOsSessionDelegate$rollback$12.f12741i;
                    sessionEndReason6 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12740e;
                    sessionEndReason5 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12739d;
                    try {
                        AbstractC3244b.m14748b(obj);
                        z6 = z18;
                        z7 = z17;
                        mutex2 = mutex5;
                        l3 = l;
                        j4 = j2;
                        z12 = z5;
                        z13 = z6;
                    } catch (Throwable th3) {
                        th = th3;
                        mutex2 = mutex5;
                        obj2 = null;
                        mutex2.mo15605p(obj2);
                        throw th;
                    }
                    try {
                        kw6Var = (kw6) obj;
                        if ((kw6Var == null ? kw6Var.m15747i() : null) != null) {
                            sessionEndReason7 = sessionEndReason5;
                            z8 = z12;
                            l2 = l3;
                            z9 = z7;
                            str10 = str7;
                            String str15 = str5;
                            mutex3 = mutex2;
                            z11 = z13;
                            str9 = str6;
                            j3 = j4;
                            str8 = str15;
                            z10 = false;
                            this.lastEndWasPrimary = z10;
                            if (z10) {
                            }
                            if (z10) {
                            }
                            m5629C(sessionEndReason7, z11, str10, str9, l2, r6, str11);
                            workOsSessionStore = this.store;
                            workOsSessionDelegate$rollback$12.f12739d = null;
                            workOsSessionDelegate$rollback$12.f12740e = null;
                            workOsSessionDelegate$rollback$12.f12741i = null;
                            workOsSessionDelegate$rollback$12.f12742v = mutex3;
                            workOsSessionDelegate$rollback$12.f12743w = null;
                            workOsSessionDelegate$rollback$12.f12728A = null;
                            workOsSessionDelegate$rollback$12.f12729B = null;
                            workOsSessionDelegate$rollback$12.f12730L = null;
                            workOsSessionDelegate$rollback$12.f12731M = j3;
                            workOsSessionDelegate$rollback$12.f12732N = z8;
                            workOsSessionDelegate$rollback$12.f12733O = z11;
                            workOsSessionDelegate$rollback$12.f12734P = z9;
                            workOsSessionDelegate$rollback$12.f12735Q = r6;
                            workOsSessionDelegate$rollback$12.f12738T = 4;
                            if (workOsSessionStore.m5793m(workOsSessionDelegate$rollback$12) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        String str16 = str5;
                        mutex3 = mutex2;
                        z3 = z7;
                        z4 = z13;
                        z5 = z12;
                        j2 = j4;
                        l = l3;
                        str3 = str7;
                        m11918f = str6;
                        str4 = str16;
                        String str142 = str3;
                        z9 = z3;
                        z11 = z4;
                        str10 = str142;
                        sessionEndReason7 = sessionEndReason5;
                        z8 = z5;
                        str9 = m11918f;
                        long j62 = j2;
                        l2 = l;
                        str8 = str4;
                        z10 = true;
                        j3 = j62;
                        this.lastEndWasPrimary = z10;
                        if (z10) {
                            sessionEndReason7 = sessionEndReason6;
                        }
                        if (z10) {
                            boolean z19 = z10;
                            str11 = str8;
                            r6 = z19;
                        } else {
                            r6 = z10;
                            str11 = null;
                        }
                        m5629C(sessionEndReason7, z11, str10, str9, l2, r6, str11);
                        workOsSessionStore = this.store;
                        workOsSessionDelegate$rollback$12.f12739d = null;
                        workOsSessionDelegate$rollback$12.f12740e = null;
                        workOsSessionDelegate$rollback$12.f12741i = null;
                        workOsSessionDelegate$rollback$12.f12742v = mutex3;
                        workOsSessionDelegate$rollback$12.f12743w = null;
                        workOsSessionDelegate$rollback$12.f12728A = null;
                        workOsSessionDelegate$rollback$12.f12729B = null;
                        workOsSessionDelegate$rollback$12.f12730L = null;
                        workOsSessionDelegate$rollback$12.f12731M = j3;
                        workOsSessionDelegate$rollback$12.f12732N = z8;
                        workOsSessionDelegate$rollback$12.f12733O = z11;
                        workOsSessionDelegate$rollback$12.f12734P = z9;
                        workOsSessionDelegate$rollback$12.f12735Q = r6;
                        workOsSessionDelegate$rollback$12.f12738T = 4;
                        if (workOsSessionStore.m5793m(workOsSessionDelegate$rollback$12) != coroutineSingletons) {
                            i2 = r6;
                            mutex2 = mutex3;
                            if (i2 != 0) {
                            }
                            z14 = false;
                            Boolean valueOf222 = Boolean.valueOf(z14);
                            mutex2.mo15605p(null);
                            return valueOf222;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = null;
                        mutex2.mo15605p(obj2);
                        throw th;
                    }
                }
                boolean z20 = workOsSessionDelegate$rollback$12.f12732N;
                j2 = workOsSessionDelegate$rollback$12.f12731M;
                mutex = (Mutex) workOsSessionDelegate$rollback$12.f12742v;
                str2 = (String) workOsSessionDelegate$rollback$12.f12741i;
                sessionEndReason4 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12740e;
                SessionEndReason sessionEndReason10 = (SessionEndReason) workOsSessionDelegate$rollback$12.f12739d;
                AbstractC3244b.m14748b(obj);
                z2 = z20;
                sessionEndReason3 = sessionEndReason10;
                if (z2) {
                    try {
                        if (this.primaryAdopted) {
                            mutex2 = mutex;
                            z14 = false;
                            Boolean valueOf2222 = Boolean.valueOf(z14);
                            mutex2.mo15605p(null);
                            return valueOf2222;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        mutex2 = mutex;
                        obj2 = null;
                        mutex2.mo15605p(obj2);
                        throw th;
                    }
                }
                boolean z21 = this.adopted;
                boolean z22 = this.primaryAdopted;
                String m15832d = this.arm.m15832d();
                m11918f = this.renewalGate.m11918f();
                Long m5649z = m5649z(j2);
                m5631E();
                WorkOsSessionStore workOsSessionStore3 = this.store;
                workOsSessionDelegate$rollback$12.f12739d = sessionEndReason3;
                workOsSessionDelegate$rollback$12.f12740e = sessionEndReason4;
                workOsSessionDelegate$rollback$12.f12741i = str2;
                workOsSessionDelegate$rollback$12.f12742v = mutex;
                workOsSessionDelegate$rollback$12.f12743w = m15832d;
                workOsSessionDelegate$rollback$12.f12728A = m11918f;
                workOsSessionDelegate$rollback$12.f12729B = m5649z;
                workOsSessionDelegate$rollback$12.f12731M = j2;
                workOsSessionDelegate$rollback$12.f12732N = z2;
                workOsSessionDelegate$rollback$12.f12733O = z21;
                workOsSessionDelegate$rollback$12.f12734P = z22;
                boolean z23 = z2;
                workOsSessionDelegate$rollback$12.f12738T = 2;
                obj = workOsSessionStore3.m5792k(workOsSessionDelegate$rollback$12);
                if (obj != coroutineSingletons) {
                    sessionEndReason5 = sessionEndReason3;
                    z3 = z22;
                    mutex3 = mutex;
                    z4 = z21;
                    sessionEndReason6 = sessionEndReason4;
                    str3 = m15832d;
                    str4 = str2;
                    l = m5649z;
                    z5 = z23;
                    if (obj == TokenProvider.f12565v) {
                    }
                }
                return coroutineSingletons;
            }
        }
        workOsSessionDelegate$rollback$1 = new WorkOsSessionDelegate$rollback$1(this, nv0Var);
        WorkOsSessionDelegate$rollback$1 workOsSessionDelegate$rollback$122 = workOsSessionDelegate$rollback$1;
        obj = workOsSessionDelegate$rollback$122.f12736R;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$rollback$122.f12738T;
        if (i != 0) {
        }
        if (z2) {
        }
        boolean z212 = this.adopted;
        boolean z222 = this.primaryAdopted;
        String m15832d2 = this.arm.m15832d();
        m11918f = this.renewalGate.m11918f();
        Long m5649z2 = m5649z(j2);
        m5631E();
        WorkOsSessionStore workOsSessionStore32 = this.store;
        workOsSessionDelegate$rollback$122.f12739d = sessionEndReason3;
        workOsSessionDelegate$rollback$122.f12740e = sessionEndReason4;
        workOsSessionDelegate$rollback$122.f12741i = str2;
        workOsSessionDelegate$rollback$122.f12742v = mutex;
        workOsSessionDelegate$rollback$122.f12743w = m15832d2;
        workOsSessionDelegate$rollback$122.f12728A = m11918f;
        workOsSessionDelegate$rollback$122.f12729B = m5649z2;
        workOsSessionDelegate$rollback$122.f12731M = j2;
        workOsSessionDelegate$rollback$122.f12732N = z2;
        workOsSessionDelegate$rollback$122.f12733O = z212;
        workOsSessionDelegate$rollback$122.f12734P = z222;
        boolean z232 = z2;
        workOsSessionDelegate$rollback$122.f12738T = 2;
        obj = workOsSessionStore32.m5792k(workOsSessionDelegate$rollback$122);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos sign-in admission read failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5652I(nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$signInAdmitted$1 workOsSessionDelegate$signInAdmitted$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$signInAdmitted$1) {
            workOsSessionDelegate$signInAdmitted$1 = (WorkOsSessionDelegate$signInAdmitted$1) nv0Var;
            int i2 = workOsSessionDelegate$signInAdmitted$1.f12746i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$signInAdmitted$1.f12746i = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$signInAdmitted$1.f12744d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$signInAdmitted$1.f12746i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$signInAdmitted$1.f12746i = 1;
                    obj = workOsSessionStore.m5788G(workOsSessionDelegate$signInAdmitted$1);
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
                boolean z = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z);
            }
        }
        workOsSessionDelegate$signInAdmitted$1 = new WorkOsSessionDelegate$signInAdmitted$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$signInAdmitted$1.f12744d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$signInAdmitted$1.f12746i;
        if (i != 0) {
        }
        boolean z2 = ((Boolean) obj2).booleanValue();
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|25|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5653J(nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$signedOutDeliberately$1 workOsSessionDelegate$signedOutDeliberately$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$signedOutDeliberately$1) {
            workOsSessionDelegate$signedOutDeliberately$1 = (WorkOsSessionDelegate$signedOutDeliberately$1) nv0Var;
            int i2 = workOsSessionDelegate$signedOutDeliberately$1.f12749i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$signedOutDeliberately$1.f12749i = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$signedOutDeliberately$1.f12747d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$signedOutDeliberately$1.f12749i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$signedOutDeliberately$1.f12749i = 1;
                    obj = workOsSessionStore.m5789H(workOsSessionDelegate$signedOutDeliberately$1);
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
                boolean z = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z);
            }
        }
        workOsSessionDelegate$signedOutDeliberately$1 = new WorkOsSessionDelegate$signedOutDeliberately$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$signedOutDeliberately$1.f12747d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$signedOutDeliberately$1.f12749i;
        if (i != 0) {
        }
        boolean z2 = ((Boolean) obj2).booleanValue();
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|27|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002c, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos stored profile write failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5654K(jv5 jv5Var, nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$storePrimaryProfile$1 workOsSessionDelegate$storePrimaryProfile$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$storePrimaryProfile$1) {
            workOsSessionDelegate$storePrimaryProfile$1 = (WorkOsSessionDelegate$storePrimaryProfile$1) nv0Var;
            int i2 = workOsSessionDelegate$storePrimaryProfile$1.f12753v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$storePrimaryProfile$1.f12753v = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$storePrimaryProfile$1.f12751e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$storePrimaryProfile$1.f12753v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$storePrimaryProfile$1.f12750d = null;
                    workOsSessionDelegate$storePrimaryProfile$1.f12753v = 1;
                    obj = workOsSessionStore.m5791J(jv5Var, workOsSessionDelegate$storePrimaryProfile$1);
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
                boolean z = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z);
            }
        }
        workOsSessionDelegate$storePrimaryProfile$1 = new WorkOsSessionDelegate$storePrimaryProfile$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$storePrimaryProfile$1.f12751e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$storePrimaryProfile$1.f12753v;
        if (i != 0) {
        }
        boolean z2 = ((Boolean) obj2).booleanValue();
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5655L(String str, nv0<? super jv5> nv0Var) {
        WorkOsSessionDelegate$storedPrimaryProfile$1 workOsSessionDelegate$storedPrimaryProfile$1;
        int i;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$storedPrimaryProfile$1) {
                workOsSessionDelegate$storedPrimaryProfile$1 = (WorkOsSessionDelegate$storedPrimaryProfile$1) nv0Var;
                int i2 = workOsSessionDelegate$storedPrimaryProfile$1.f12757v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$storedPrimaryProfile$1.f12757v = i2 - Integer.MIN_VALUE;
                    Object obj = workOsSessionDelegate$storedPrimaryProfile$1.f12755e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = workOsSessionDelegate$storedPrimaryProfile$1.f12757v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        WorkOsSessionStore workOsSessionStore = this.store;
                        workOsSessionDelegate$storedPrimaryProfile$1.f12754d = null;
                        workOsSessionDelegate$storedPrimaryProfile$1.f12757v = 1;
                        obj = workOsSessionStore.m5784C(str, workOsSessionDelegate$storedPrimaryProfile$1);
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
                    return (jv5) obj;
                }
            }
            if (i != 0) {
            }
            return (jv5) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("#workos stored profile read failed type=", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName()), (Throwable) null, 4, (Object) null);
            return null;
        }
        workOsSessionDelegate$storedPrimaryProfile$1 = new WorkOsSessionDelegate$storedPrimaryProfile$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$storedPrimaryProfile$1.f12755e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$storedPrimaryProfile$1.f12757v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005e, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004b, code lost:
    
        if (r8 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5656M(nv0<? super StoredPrimaryState> nv0Var) {
        WorkOsSessionDelegate$storedPrimaryState$1 workOsSessionDelegate$storedPrimaryState$1;
        Object obj;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$storedPrimaryState$1) {
            workOsSessionDelegate$storedPrimaryState$1 = (WorkOsSessionDelegate$storedPrimaryState$1) nv0Var;
            int i2 = workOsSessionDelegate$storedPrimaryState$1.f12761v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$storedPrimaryState$1.f12761v = i2 - Integer.MIN_VALUE;
                obj = workOsSessionDelegate$storedPrimaryState$1.f12759e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$storedPrimaryState$1.f12761v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$storedPrimaryState$1.f12761v = 1;
                    obj = workOsSessionStore.m5792k(workOsSessionDelegate$storedPrimaryState$1);
                } else if (i == 1) {
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return ((Boolean) obj).booleanValue() ? StoredPrimaryState.f12559i : StoredPrimaryState.f12557d;
                    }
                    AbstractC3244b.m14748b(obj);
                    kw6 kw6Var = (kw6) obj;
                    if ((kw6Var != null ? kw6Var.m15747i() : null) != null) {
                        return StoredPrimaryState.f12558e;
                    }
                    if (kw6Var != null) {
                        return StoredPrimaryState.f12557d;
                    }
                    WorkOsSessionStore workOsSessionStore2 = this.store;
                    workOsSessionDelegate$storedPrimaryState$1.f12758d = null;
                    workOsSessionDelegate$storedPrimaryState$1.f12761v = 3;
                    obj = workOsSessionStore2.m5796w(workOsSessionDelegate$storedPrimaryState$1);
                }
                if (obj == TokenProvider.f12565v) {
                    return StoredPrimaryState.f12557d;
                }
                WorkOsSessionStore workOsSessionStore3 = this.store;
                workOsSessionDelegate$storedPrimaryState$1.f12761v = 2;
                obj = workOsSessionStore3.m5783A(false, workOsSessionDelegate$storedPrimaryState$1);
            }
        }
        workOsSessionDelegate$storedPrimaryState$1 = new WorkOsSessionDelegate$storedPrimaryState$1(this, nv0Var);
        obj = workOsSessionDelegate$storedPrimaryState$1.f12759e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$storedPrimaryState$1.f12761v;
        if (i != 0) {
        }
        if (obj == TokenProvider.f12565v) {
        }
    }

    /* renamed from: N */
    public final boolean m5657N() {
        return this.adopted && !this.primaryAdopted && this.renewalGate.m11919g().isTest();
    }

    /* renamed from: O */
    public final void m5658O(long expiresAtEpochMs) {
        this.adoptedExpiresAtEpochMs = expiresAtEpochMs;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078 A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #2 {all -> 0x00c7, blocks: (B:37:0x0074, B:39:0x0078), top: B:36:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5659a(SessionEndReason sessionEndReason, long j, nv0<? super Unit> nv0Var) {
        WorkOsSessionDelegate$abandonAdoption$1 workOsSessionDelegate$abandonAdoption$1;
        int i;
        Mutex mutex;
        SessionEndReason sessionEndReason2;
        long j2;
        Mutex mutex2;
        Mutex mutex3;
        SessionEndReason sessionEndReason3;
        String str;
        boolean z;
        Long l;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$abandonAdoption$1) {
                workOsSessionDelegate$abandonAdoption$1 = (WorkOsSessionDelegate$abandonAdoption$1) nv0Var;
                int i2 = workOsSessionDelegate$abandonAdoption$1.f12648M;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$abandonAdoption$1.f12648M = i2 - Integer.MIN_VALUE;
                    Object obj = workOsSessionDelegate$abandonAdoption$1.f12646B;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = workOsSessionDelegate$abandonAdoption$1.f12648M;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        workOsSessionDelegate$abandonAdoption$1.f12649d = sessionEndReason;
                        workOsSessionDelegate$abandonAdoption$1.f12650e = mutex;
                        workOsSessionDelegate$abandonAdoption$1.f12653w = j;
                        workOsSessionDelegate$abandonAdoption$1.f12648M = 1;
                        if (mutex.mo15604g(workOsSessionDelegate$abandonAdoption$1) != coroutineSingletons) {
                            sessionEndReason2 = sessionEndReason;
                            j2 = j;
                        }
                        return coroutineSingletons;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = workOsSessionDelegate$abandonAdoption$1.f12645A;
                        str = (String) workOsSessionDelegate$abandonAdoption$1.f12652v;
                        l = (Long) workOsSessionDelegate$abandonAdoption$1.f12651i;
                        mutex2 = (Mutex) workOsSessionDelegate$abandonAdoption$1.f12650e;
                        SessionEndReason sessionEndReason4 = (SessionEndReason) workOsSessionDelegate$abandonAdoption$1.f12649d;
                        try {
                            AbstractC3244b.m14748b(obj);
                            sessionEndReason3 = sessionEndReason4;
                            z = z2;
                            mutex3 = mutex2;
                            if (sessionEndReason3 != null) {
                                if (!z) {
                                    try {
                                        if (!this.lastEndWasPrimary) {
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        mutex2 = mutex3;
                                        mutex2.mo15605p(null);
                                        throw th;
                                    }
                                }
                                m5630D(this, sessionEndReason3, z, this.arm.m15832d(), str, l, false, null, 64, null);
                            }
                            mutex2 = mutex3;
                            Unit unit = Unit.f27308a;
                            mutex2.mo15605p(null);
                            return unit;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    j2 = workOsSessionDelegate$abandonAdoption$1.f12653w;
                    Mutex mutex4 = (Mutex) workOsSessionDelegate$abandonAdoption$1.f12650e;
                    SessionEndReason sessionEndReason5 = (SessionEndReason) workOsSessionDelegate$abandonAdoption$1.f12649d;
                    AbstractC3244b.m14748b(obj);
                    mutex = mutex4;
                    sessionEndReason2 = sessionEndReason5;
                    if (!this.primaryAdopted) {
                        mutex2 = mutex;
                        Unit unit2 = Unit.f27308a;
                        mutex2.mo15605p(null);
                        return unit2;
                    }
                    boolean z3 = this.adopted;
                    Long m5649z = m5649z(j2);
                    String m11918f = this.renewalGate.m11918f();
                    this.adopted = false;
                    this.primaryAdopted = false;
                    this.adoptedExpiresAtEpochMs = 0L;
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$abandonAdoption$1.f12649d = sessionEndReason2;
                    workOsSessionDelegate$abandonAdoption$1.f12650e = mutex;
                    workOsSessionDelegate$abandonAdoption$1.f12651i = m5649z;
                    workOsSessionDelegate$abandonAdoption$1.f12652v = m11918f;
                    workOsSessionDelegate$abandonAdoption$1.f12653w = j2;
                    workOsSessionDelegate$abandonAdoption$1.f12645A = z3;
                    workOsSessionDelegate$abandonAdoption$1.f12648M = 2;
                    if (workOsSessionStore.m5793m(workOsSessionDelegate$abandonAdoption$1) != coroutineSingletons) {
                        mutex3 = mutex;
                        sessionEndReason3 = sessionEndReason2;
                        str = m11918f;
                        z = z3;
                        l = m5649z;
                        if (sessionEndReason3 != null) {
                        }
                        mutex2 = mutex3;
                        Unit unit22 = Unit.f27308a;
                        mutex2.mo15605p(null);
                        return unit22;
                    }
                    return coroutineSingletons;
                }
            }
            if (!this.primaryAdopted) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$abandonAdoption$1 = new WorkOsSessionDelegate$abandonAdoption$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$abandonAdoption$1.f12646B;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$abandonAdoption$1.f12648M;
        if (i != 0) {
        }
    }

    /* renamed from: g */
    public final boolean m5660g(long nowEpochMs) {
        return this.adopted && this.adoptedExpiresAtEpochMs - nowEpochMs <= 120000 && this.renewalGate.m11916d();
    }

    /* renamed from: j */
    public final long m5661j() {
        return s35.m18892c(this.attempts, 30000L, 1800000L, 0L, 8, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos signed-out marker clear failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5662k(nv0<? super Unit> nv0Var) {
        WorkOsSessionDelegate$clearSignedOutDeliberately$1 workOsSessionDelegate$clearSignedOutDeliberately$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$clearSignedOutDeliberately$1) {
            workOsSessionDelegate$clearSignedOutDeliberately$1 = (WorkOsSessionDelegate$clearSignedOutDeliberately$1) nv0Var;
            int i2 = workOsSessionDelegate$clearSignedOutDeliberately$1.f12668i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$clearSignedOutDeliberately$1.f12668i = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$clearSignedOutDeliberately$1.f12666d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$clearSignedOutDeliberately$1.f12668i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$clearSignedOutDeliberately$1.f12668i = 1;
                    Object m5794o = workOsSessionStore.m5794o(workOsSessionDelegate$clearSignedOutDeliberately$1);
                    this = m5794o;
                    if (m5794o == coroutineSingletons) {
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
        workOsSessionDelegate$clearSignedOutDeliberately$1 = new WorkOsSessionDelegate$clearSignedOutDeliberately$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$clearSignedOutDeliberately$1.f12666d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$clearSignedOutDeliberately$1.f12668i;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r7.m5793m(r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054 A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:25:0x0050, B:27:0x0054), top: B:24:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5663l(nv0<? super Unit> nv0Var) {
        WorkOsSessionDelegate$discardBrokeredSession$1 workOsSessionDelegate$discardBrokeredSession$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$discardBrokeredSession$1) {
                workOsSessionDelegate$discardBrokeredSession$1 = (WorkOsSessionDelegate$discardBrokeredSession$1) nv0Var;
                int i2 = workOsSessionDelegate$discardBrokeredSession$1.f12672v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$discardBrokeredSession$1.f12672v = i2 - Integer.MIN_VALUE;
                    Object obj = workOsSessionDelegate$discardBrokeredSession$1.f12670e;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = workOsSessionDelegate$discardBrokeredSession$1.f12672v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        workOsSessionDelegate$discardBrokeredSession$1.f12669d = mutex;
                        workOsSessionDelegate$discardBrokeredSession$1.f12672v = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) workOsSessionDelegate$discardBrokeredSession$1.f12669d;
                            try {
                                AbstractC3244b.m14748b(obj);
                                Unit unit = Unit.f27308a;
                                mutex2.mo15605p(null);
                                return unit;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) workOsSessionDelegate$discardBrokeredSession$1.f12669d;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    if (this.primaryAdopted) {
                        m5631E();
                        WorkOsSessionStore workOsSessionStore = this.store;
                        workOsSessionDelegate$discardBrokeredSession$1.f12669d = mutex;
                        workOsSessionDelegate$discardBrokeredSession$1.f12672v = 2;
                    }
                    mutex2 = mutex;
                    Unit unit2 = Unit.f27308a;
                    mutex2.mo15605p(null);
                    return unit2;
                }
            }
            if (this.primaryAdopted) {
            }
            mutex2 = mutex;
            Unit unit22 = Unit.f27308a;
            mutex2.mo15605p(null);
            return unit22;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$discardBrokeredSession$1 = new WorkOsSessionDelegate$discardBrokeredSession$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$discardBrokeredSession$1.f12670e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$discardBrokeredSession$1.f12672v;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r9.m5793m(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x005f, code lost:
    
        if (r10.mo15604g(r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #1 {all -> 0x0096, blocks: (B:28:0x006d, B:32:0x0074, B:43:0x0062), top: B:42:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5664m(nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1 workOsSessionDelegate$discardUnreadablePrimaryRecord$1;
        Object obj;
        int i;
        Mutex mutex;
        Object m5656M;
        Throwable th;
        Mutex mutex2;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1) {
                workOsSessionDelegate$discardUnreadablePrimaryRecord$1 = (WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1) nv0Var;
                int i2 = workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v = i2 - Integer.MIN_VALUE;
                    Object obj2 = workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12674e;
                    obj = CoroutineSingletons.f27361d;
                    i = workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v;
                    boolean z = true;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        mutex = this.mutex;
                        workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d = mutex;
                        workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex2 = (Mutex) workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d;
                                try {
                                    AbstractC3244b.m14748b(obj2);
                                    Boolean valueOf = Boolean.valueOf(z);
                                    mutex2.mo15605p(null);
                                    return valueOf;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mutex2.mo15605p(null);
                                    throw th;
                                }
                            }
                            Mutex mutex3 = (Mutex) workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d;
                            try {
                                AbstractC3244b.m14748b(obj2);
                                m5656M = obj2;
                                mutex = mutex3;
                                if (m5656M != StoredPrimaryState.f12559i) {
                                    z = false;
                                } else {
                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos unreadable primary record discarded for a deliberate sign-in", (Throwable) null, 4, (Object) null);
                                    m5631E();
                                    WorkOsSessionStore workOsSessionStore = this.store;
                                    workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d = mutex;
                                    workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v = 3;
                                }
                                mutex2 = mutex;
                                Boolean valueOf2 = Boolean.valueOf(z);
                                mutex2.mo15605p(null);
                                return valueOf2;
                            } catch (Throwable th3) {
                                th = th3;
                                mutex2 = mutex3;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex4 = (Mutex) workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d;
                        AbstractC3244b.m14748b(obj2);
                        mutex = mutex4;
                    }
                    workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d = mutex;
                    workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v = 2;
                    m5656M = m5656M(workOsSessionDelegate$discardUnreadablePrimaryRecord$1);
                    if (m5656M == obj) {
                        return obj;
                    }
                    if (m5656M != StoredPrimaryState.f12559i) {
                    }
                    mutex2 = mutex;
                    Boolean valueOf22 = Boolean.valueOf(z);
                    mutex2.mo15605p(null);
                    return valueOf22;
                }
            }
            workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12673d = mutex;
            workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v = 2;
            m5656M = m5656M(workOsSessionDelegate$discardUnreadablePrimaryRecord$1);
            if (m5656M == obj) {
            }
            if (m5656M != StoredPrimaryState.f12559i) {
            }
            mutex2 = mutex;
            Boolean valueOf222 = Boolean.valueOf(z);
            mutex2.mo15605p(null);
            return valueOf222;
        } catch (Throwable th4) {
            Mutex mutex5 = mutex;
            th = th4;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$discardUnreadablePrimaryRecord$1 = new WorkOsSessionDelegate$discardUnreadablePrimaryRecord$1(this, nv0Var);
        Object obj22 = workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12674e;
        obj = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$discardUnreadablePrimaryRecord$1.f12676v;
        boolean z2 = true;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ac, code lost:
    
        if (r15.mo15604g(r0) == r1) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x007a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:79:0x007a */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f2 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:25:0x0074, B:26:0x00ee, B:28:0x00f2, B:30:0x00f5, B:32:0x0100, B:36:0x0126, B:38:0x012c, B:40:0x013a, B:43:0x015b, B:44:0x016e, B:46:0x0178, B:47:0x017c, B:49:0x0188, B:51:0x0190, B:52:0x0196, B:53:0x019a, B:57:0x0087, B:58:0x00d2, B:60:0x00d6, B:61:0x00db), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:25:0x0074, B:26:0x00ee, B:28:0x00f2, B:30:0x00f5, B:32:0x0100, B:36:0x0126, B:38:0x012c, B:40:0x013a, B:43:0x015b, B:44:0x016e, B:46:0x0178, B:47:0x017c, B:49:0x0188, B:51:0x0190, B:52:0x0196, B:53:0x019a, B:57:0x0087, B:58:0x00d2, B:60:0x00d6, B:61:0x00db), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:25:0x0074, B:26:0x00ee, B:28:0x00f2, B:30:0x00f5, B:32:0x0100, B:36:0x0126, B:38:0x012c, B:40:0x013a, B:43:0x015b, B:44:0x016e, B:46:0x0178, B:47:0x017c, B:49:0x0188, B:51:0x0190, B:52:0x0196, B:53:0x019a, B:57:0x0087, B:58:0x00d2, B:60:0x00d6, B:61:0x00db), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:25:0x0074, B:26:0x00ee, B:28:0x00f2, B:30:0x00f5, B:32:0x0100, B:36:0x0126, B:38:0x012c, B:40:0x013a, B:43:0x015b, B:44:0x016e, B:46:0x0178, B:47:0x017c, B:49:0x0188, B:51:0x0190, B:52:0x0196, B:53:0x019a, B:57:0x0087, B:58:0x00d2, B:60:0x00d6, B:61:0x00db), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5665r(String str, long j, nv0<? super InterfaceC1776f> nv0Var) {
        WorkOsSessionDelegate$linkedSessionForSupabaseUser$1 workOsSessionDelegate$linkedSessionForSupabaseUser$1;
        ?? r1;
        Object obj;
        Mutex mutex;
        String str2;
        long j2;
        Mutex mutex2;
        Object obj2;
        kw6 kw6Var;
        Mutex mutex3;
        kw6 kw6Var2;
        WorkOsArm workOsArm;
        WorkOsSessionDelegate workOsSessionDelegate;
        try {
            try {
                if (nv0Var instanceof WorkOsSessionDelegate$linkedSessionForSupabaseUser$1) {
                    workOsSessionDelegate$linkedSessionForSupabaseUser$1 = (WorkOsSessionDelegate$linkedSessionForSupabaseUser$1) nv0Var;
                    int i = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = i - Integer.MIN_VALUE;
                        Object obj3 = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12678B;
                        r1 = CoroutineSingletons.f27361d;
                        switch (workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M) {
                            case 0:
                                AbstractC3244b.m14748b(obj3);
                                mutex = this.mutex;
                                workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = str;
                                workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex;
                                workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j;
                                workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 1;
                                break;
                            case 1:
                                j = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A;
                                Mutex mutex4 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                String str3 = (String) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d;
                                AbstractC3244b.m14748b(obj3);
                                mutex = mutex4;
                                str = str3;
                                try {
                                    if (str == null) {
                                        obj2 = InterfaceC1776f.b.f12837a;
                                        mutex.mo15605p(null);
                                        return obj2;
                                    }
                                    WorkOsSessionStore workOsSessionStore = this.store;
                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = str;
                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex;
                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j;
                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 2;
                                    Object m5792k = workOsSessionStore.m5792k(workOsSessionDelegate$linkedSessionForSupabaseUser$1);
                                    if (m5792k != r1) {
                                        str2 = str;
                                        j2 = j;
                                        mutex2 = mutex;
                                        obj3 = m5792k;
                                        if (obj3 == TokenProvider.f12565v) {
                                            obj2 = InterfaceC1776f.b.f12837a;
                                            mutex = mutex2;
                                            mutex.mo15605p(null);
                                            return obj2;
                                        }
                                        WorkOsSessionStore workOsSessionStore2 = this.store;
                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = str2;
                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex2;
                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j2;
                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 3;
                                        obj3 = WorkOsSessionStore.m5764B(workOsSessionStore2, false, workOsSessionDelegate$linkedSessionForSupabaseUser$1, 1, null);
                                        if (obj3 == r1) {
                                        }
                                        kw6Var = (kw6) obj3;
                                        if (kw6Var != null) {
                                            obj2 = InterfaceC1776f.b.f12837a;
                                        } else {
                                            if (Intrinsics.m14858c(kw6Var.m15748j(), str2)) {
                                                if (kw6Var.m15747i() == null) {
                                                    WorkOsArm m15830a = this.arm.m15830a();
                                                    if (m15830a != WorkOsArm.f12571v) {
                                                        obj2 = InterfaceC1776f.b.f12837a;
                                                    } else if (kw6Var.m15746h() - j2 <= 120000) {
                                                        if (this.renewalGate.m11916d()) {
                                                            this.adopted = false;
                                                            this.adoptedExpiresAtEpochMs = 0L;
                                                        }
                                                        obj2 = InterfaceC1776f.b.f12837a;
                                                    } else {
                                                        WorkOsSessionStore workOsSessionStore3 = this.store;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = null;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex2;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12683i = m15830a;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12684v = kw6Var;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12685w = this;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j2;
                                                        workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 6;
                                                        Object m5799z = workOsSessionStore3.m5799z(workOsSessionDelegate$linkedSessionForSupabaseUser$1);
                                                        if (m5799z != r1) {
                                                            mutex3 = mutex2;
                                                            kw6Var2 = kw6Var;
                                                            workOsArm = m15830a;
                                                            obj3 = m5799z;
                                                            workOsSessionDelegate = this;
                                                            workOsSessionDelegate.migrationAlreadyReported = ((Boolean) obj3).booleanValue();
                                                            this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
                                                            this.adopted = true;
                                                            this.lastEndWasPrimary = false;
                                                            this.adoptedExpiresAtEpochMs = kw6Var2.m15746h();
                                                            obj2 = new InterfaceC1776f.a(kw6Var2.m15745g());
                                                            mutex = mutex3;
                                                        }
                                                    }
                                                } else if (jz2.m14472e(kw6Var.m15745g(), kw6Var.m15748j())) {
                                                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos migrated primary identity contradicted the record; clearing", (Throwable) null, 4, (Object) null);
                                                    WorkOsSessionStore workOsSessionStore4 = this.store;
                                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = null;
                                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex2;
                                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12683i = null;
                                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j2;
                                                    workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 5;
                                                    if (workOsSessionStore4.m5793m(workOsSessionDelegate$linkedSessionForSupabaseUser$1) != r1) {
                                                        mutex3 = mutex2;
                                                        obj2 = InterfaceC1776f.b.f12837a;
                                                        mutex = mutex3;
                                                    }
                                                } else {
                                                    this.adopted = true;
                                                    this.primaryAdopted = true;
                                                    this.lastEndWasPrimary = false;
                                                    this.adoptedExpiresAtEpochMs = kw6Var.m15746h();
                                                    obj2 = new InterfaceC1776f.c(kw6Var);
                                                }
                                                mutex.mo15605p(null);
                                                return obj2;
                                            }
                                            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos stored session belongs to another user; clearing", (Throwable) null, 4, (Object) null);
                                            m5631E();
                                            WorkOsSessionStore workOsSessionStore5 = this.store;
                                            workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d = null;
                                            workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e = mutex2;
                                            workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12683i = null;
                                            workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A = j2;
                                            workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M = 4;
                                            if (workOsSessionStore5.m5793m(workOsSessionDelegate$linkedSessionForSupabaseUser$1) != r1) {
                                                mutex3 = mutex2;
                                                obj2 = InterfaceC1776f.b.f12837a;
                                                mutex = mutex3;
                                                mutex.mo15605p(null);
                                                return obj2;
                                            }
                                        }
                                        mutex = mutex2;
                                        mutex.mo15605p(null);
                                        return obj2;
                                    }
                                    return r1;
                                } catch (Throwable th) {
                                    th = th;
                                    r1 = mutex;
                                    r1.mo15605p(null);
                                    throw th;
                                }
                            case 2:
                                j2 = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A;
                                mutex2 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                str2 = (String) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d;
                                AbstractC3244b.m14748b(obj3);
                                if (obj3 == TokenProvider.f12565v) {
                                }
                                break;
                            case 3:
                                j2 = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12677A;
                                mutex2 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                str2 = (String) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12681d;
                                AbstractC3244b.m14748b(obj3);
                                kw6Var = (kw6) obj3;
                                if (kw6Var != null) {
                                }
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return obj2;
                            case 4:
                                mutex3 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                AbstractC3244b.m14748b(obj3);
                                obj2 = InterfaceC1776f.b.f12837a;
                                mutex = mutex3;
                                mutex.mo15605p(null);
                                return obj2;
                            case 5:
                                mutex3 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                AbstractC3244b.m14748b(obj3);
                                obj2 = InterfaceC1776f.b.f12837a;
                                mutex = mutex3;
                                mutex.mo15605p(null);
                                return obj2;
                            case 6:
                                workOsSessionDelegate = (WorkOsSessionDelegate) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12685w;
                                kw6Var2 = (kw6) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12684v;
                                workOsArm = (WorkOsArm) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12683i;
                                mutex3 = (Mutex) workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12682e;
                                AbstractC3244b.m14748b(obj3);
                                workOsSessionDelegate.migrationAlreadyReported = ((Boolean) obj3).booleanValue();
                                this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
                                this.adopted = true;
                                this.lastEndWasPrimary = false;
                                this.adoptedExpiresAtEpochMs = kw6Var2.m15746h();
                                obj2 = new InterfaceC1776f.a(kw6Var2.m15745g());
                                mutex = mutex3;
                                mutex.mo15605p(null);
                                return obj2;
                            default:
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    }
                }
                switch (workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12680M) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = obj;
        }
        workOsSessionDelegate$linkedSessionForSupabaseUser$1 = new WorkOsSessionDelegate$linkedSessionForSupabaseUser$1(this, nv0Var);
        Object obj32 = workOsSessionDelegate$linkedSessionForSupabaseUser$1.f12678B;
        r1 = CoroutineSingletons.f27361d;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos signed-out marker failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5666t(nv0<? super Unit> nv0Var) {
        WorkOsSessionDelegate$markSignedOutDeliberately$1 workOsSessionDelegate$markSignedOutDeliberately$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$markSignedOutDeliberately$1) {
            workOsSessionDelegate$markSignedOutDeliberately$1 = (WorkOsSessionDelegate$markSignedOutDeliberately$1) nv0Var;
            int i2 = workOsSessionDelegate$markSignedOutDeliberately$1.f12688i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$markSignedOutDeliberately$1.f12688i = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$markSignedOutDeliberately$1.f12686d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$markSignedOutDeliberately$1.f12688i;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$markSignedOutDeliberately$1.f12688i = 1;
                    Object m5798y = workOsSessionStore.m5798y(workOsSessionDelegate$markSignedOutDeliberately$1);
                    this = m5798y;
                    if (m5798y == coroutineSingletons) {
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
        workOsSessionDelegate$markSignedOutDeliberately$1 = new WorkOsSessionDelegate$markSignedOutDeliberately$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$markSignedOutDeliberately$1.f12686d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$markSignedOutDeliberately$1.f12688i;
        if (i != 0) {
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0185, code lost:
    
        if (r2 == r9) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006e  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5667u(AuthenticationApi authenticationApi, String str, long j, boolean z, nv0<? super InterfaceC1774d> nv0Var) {
        WorkOsSessionDelegate$migrateIfNeeded$1 workOsSessionDelegate$migrateIfNeeded$1;
        int i;
        WorkOsArm m15830a;
        String str2;
        long j2;
        AuthenticationApi authenticationApi2;
        AuthenticationApi authenticationApi3;
        long j3;
        WorkOsArm workOsArm;
        WorkOsSessionDelegate workOsSessionDelegate;
        Object obj;
        boolean z2;
        String str3;
        WorkOsArm workOsArm2;
        boolean z3 = z;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$migrateIfNeeded$1) {
                workOsSessionDelegate$migrateIfNeeded$1 = (WorkOsSessionDelegate$migrateIfNeeded$1) nv0Var;
                int i2 = workOsSessionDelegate$migrateIfNeeded$1.f12693N;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$migrateIfNeeded$1.f12693N = i2 - Integer.MIN_VALUE;
                    WorkOsSessionDelegate$migrateIfNeeded$1 workOsSessionDelegate$migrateIfNeeded$12 = workOsSessionDelegate$migrateIfNeeded$1;
                    Object obj2 = workOsSessionDelegate$migrateIfNeeded$12.f12691L;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = workOsSessionDelegate$migrateIfNeeded$12.f12693N;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        m15830a = this.arm.m15830a();
                        if (m15830a == null && !z3) {
                            return InterfaceC1774d.c.f12826a;
                        }
                        if (m15830a != null) {
                            if (m15830a != WorkOsArm.f12569e) {
                                WorkOsSessionStore workOsSessionStore = this.store;
                                workOsSessionDelegate$migrateIfNeeded$12.f12694d = authenticationApi;
                                str2 = str;
                                workOsSessionDelegate$migrateIfNeeded$12.f12695e = str2;
                                workOsSessionDelegate$migrateIfNeeded$12.f12696i = m15830a;
                                workOsSessionDelegate$migrateIfNeeded$12.f12697v = this;
                                workOsSessionDelegate$migrateIfNeeded$12.f12698w = j;
                                workOsSessionDelegate$migrateIfNeeded$12.f12689A = z3;
                                workOsSessionDelegate$migrateIfNeeded$12.f12693N = 1;
                                Object m5799z = workOsSessionStore.m5799z(workOsSessionDelegate$migrateIfNeeded$12);
                                if (m5799z != coroutineSingletons) {
                                    obj = m5799z;
                                    workOsSessionDelegate = this;
                                    authenticationApi3 = authenticationApi;
                                    workOsArm = m15830a;
                                    j3 = j;
                                }
                                return coroutineSingletons;
                            }
                            str2 = str;
                            authenticationApi3 = authenticationApi;
                            j3 = j;
                            workOsArm = m15830a;
                            workOsSessionDelegate = this;
                            z2 = false;
                            workOsSessionDelegate.migrationAlreadyReported = z2;
                            this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
                            m15830a = workOsArm;
                            long j4 = j3;
                            authenticationApi2 = authenticationApi3;
                            j2 = j4;
                            str3 = str2;
                            boolean z4 = z3;
                            workOsArm2 = m15830a;
                            C1767a c1767a = new C1767a(workOsArm2, this.renewalGate.m11918f(), this.adopted ? f12613B : f12612A, str3 == null && m5643o(str3), z4);
                            if (workOsArm2 != WorkOsArm.f12569e && !z4) {
                                return InterfaceC1774d.c.f12826a;
                            }
                            int i3 = this.generation.get();
                            if (str3 == null) {
                                return InterfaceC1774d.c.f12826a;
                            }
                            if (this.terminalForSession && !z4) {
                                return InterfaceC1774d.c.f12826a;
                            }
                            if (z4 && j2 < this.primaryHoldUntilEpochMs) {
                                return InterfaceC1774d.c.f12826a;
                            }
                            if ((!this.adopted || m5642n(j2, this.renewalGate.m11916d())) && j2 - this.lastAttemptEpochMs >= m5661j()) {
                                if (!s35.m18893d(this.inFlight.getAndIncrement(), 1)) {
                                    this.inFlight.decrementAndGet();
                                    return InterfaceC1774d.c.f12826a;
                                }
                                workOsSessionDelegate$migrateIfNeeded$12.f12694d = null;
                                workOsSessionDelegate$migrateIfNeeded$12.f12695e = null;
                                workOsSessionDelegate$migrateIfNeeded$12.f12696i = null;
                                workOsSessionDelegate$migrateIfNeeded$12.f12697v = null;
                                workOsSessionDelegate$migrateIfNeeded$12.f12698w = j2;
                                workOsSessionDelegate$migrateIfNeeded$12.f12689A = z4;
                                workOsSessionDelegate$migrateIfNeeded$12.f12690B = i3;
                                workOsSessionDelegate$migrateIfNeeded$12.f12693N = 2;
                                obj2 = m5641i(authenticationApi2, str3, c1767a, j2, i3, workOsSessionDelegate$migrateIfNeeded$12);
                            }
                            return InterfaceC1774d.c.f12826a;
                        }
                        str2 = str;
                        j2 = j;
                        authenticationApi2 = authenticationApi;
                        str3 = str2;
                        boolean z42 = z3;
                        workOsArm2 = m15830a;
                        C1767a c1767a2 = new C1767a(workOsArm2, this.renewalGate.m11918f(), this.adopted ? f12613B : f12612A, str3 == null && m5643o(str3), z42);
                        if (workOsArm2 != WorkOsArm.f12569e) {
                        }
                        int i32 = this.generation.get();
                        if (str3 == null) {
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj2);
                            return (InterfaceC1774d) obj2;
                        }
                        z3 = workOsSessionDelegate$migrateIfNeeded$12.f12689A;
                        long j5 = workOsSessionDelegate$migrateIfNeeded$12.f12698w;
                        WorkOsSessionDelegate workOsSessionDelegate2 = (WorkOsSessionDelegate) workOsSessionDelegate$migrateIfNeeded$12.f12697v;
                        WorkOsArm workOsArm3 = (WorkOsArm) workOsSessionDelegate$migrateIfNeeded$12.f12696i;
                        String str4 = (String) workOsSessionDelegate$migrateIfNeeded$12.f12695e;
                        authenticationApi3 = (AuthenticationApi) workOsSessionDelegate$migrateIfNeeded$12.f12694d;
                        AbstractC3244b.m14748b(obj2);
                        obj = obj2;
                        str2 = str4;
                        workOsArm = workOsArm3;
                        workOsSessionDelegate = workOsSessionDelegate2;
                        j3 = j5;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        z2 = true;
                        workOsSessionDelegate.migrationAlreadyReported = z2;
                        this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
                        m15830a = workOsArm;
                        long j42 = j3;
                        authenticationApi2 = authenticationApi3;
                        j2 = j42;
                        str3 = str2;
                        boolean z422 = z3;
                        workOsArm2 = m15830a;
                        C1767a c1767a22 = new C1767a(workOsArm2, this.renewalGate.m11918f(), this.adopted ? f12613B : f12612A, str3 == null && m5643o(str3), z422);
                        if (workOsArm2 != WorkOsArm.f12569e) {
                        }
                        int i322 = this.generation.get();
                        if (str3 == null) {
                        }
                    }
                    z2 = false;
                    workOsSessionDelegate.migrationAlreadyReported = z2;
                    this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
                    m15830a = workOsArm;
                    long j422 = j3;
                    authenticationApi2 = authenticationApi3;
                    j2 = j422;
                    str3 = str2;
                    boolean z4222 = z3;
                    workOsArm2 = m15830a;
                    C1767a c1767a222 = new C1767a(workOsArm2, this.renewalGate.m11918f(), this.adopted ? f12613B : f12612A, str3 == null && m5643o(str3), z4222);
                    if (workOsArm2 != WorkOsArm.f12569e) {
                    }
                    int i3222 = this.generation.get();
                    if (str3 == null) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
            z2 = false;
            workOsSessionDelegate.migrationAlreadyReported = z2;
            this.arm.m15831b(workOsArm, !this.migrationAlreadyReported);
            m15830a = workOsArm;
            long j4222 = j3;
            authenticationApi2 = authenticationApi3;
            j2 = j4222;
            str3 = str2;
            boolean z42222 = z3;
            workOsArm2 = m15830a;
            C1767a c1767a2222 = new C1767a(workOsArm2, this.renewalGate.m11918f(), this.adopted ? f12613B : f12612A, str3 == null && m5643o(str3), z42222);
            if (workOsArm2 != WorkOsArm.f12569e) {
            }
            int i32222 = this.generation.get();
            if (str3 == null) {
            }
        } finally {
            this.inFlight.decrementAndGet();
        }
        workOsSessionDelegate$migrateIfNeeded$1 = new WorkOsSessionDelegate$migrateIfNeeded$1(this, nv0Var);
        WorkOsSessionDelegate$migrateIfNeeded$1 workOsSessionDelegate$migrateIfNeeded$122 = workOsSessionDelegate$migrateIfNeeded$1;
        Object obj22 = workOsSessionDelegate$migrateIfNeeded$122.f12691L;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$migrateIfNeeded$122.f12693N;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f9, code lost:
    
        if (r12.m5793m(r0) == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:29:0x00c7, B:31:0x00cf, B:34:0x00e5, B:36:0x00eb, B:38:0x00fc, B:16:0x00aa, B:26:0x00b4, B:11:0x0093), top: B:10:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:29:0x00c7, B:31:0x00cf, B:34:0x00e5, B:36:0x00eb, B:38:0x00fc, B:16:0x00aa, B:26:0x00b4, B:11:0x0093), top: B:10:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e5 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:29:0x00c7, B:31:0x00cf, B:34:0x00e5, B:36:0x00eb, B:38:0x00fc, B:16:0x00aa, B:26:0x00b4, B:11:0x0093), top: B:10:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5668x(kw6 kw6Var, nv0<? super Boolean> nv0Var) {
        WorkOsSessionDelegate$persistBrokeredSession$1 workOsSessionDelegate$persistBrokeredSession$1;
        CoroutineSingletons coroutineSingletons;
        ?? r2;
        kw6 kw6Var2;
        Mutex mutex;
        int i;
        Object obj;
        Mutex mutex2;
        Throwable th;
        Object obj2;
        try {
            if (nv0Var instanceof WorkOsSessionDelegate$persistBrokeredSession$1) {
                workOsSessionDelegate$persistBrokeredSession$1 = (WorkOsSessionDelegate$persistBrokeredSession$1) nv0Var;
                int i2 = workOsSessionDelegate$persistBrokeredSession$1.f12713A;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsSessionDelegate$persistBrokeredSession$1.f12713A = i2 - Integer.MIN_VALUE;
                    Object obj3 = workOsSessionDelegate$persistBrokeredSession$1.f12717v;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    r2 = workOsSessionDelegate$persistBrokeredSession$1.f12713A;
                    boolean z = false;
                    if (r2 != 0) {
                        AbstractC3244b.m14748b(obj3);
                        Mutex mutex3 = this.mutex;
                        workOsSessionDelegate$persistBrokeredSession$1.f12714d = kw6Var;
                        workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex3;
                        workOsSessionDelegate$persistBrokeredSession$1.f12713A = 1;
                        if (mutex3.mo15604g(workOsSessionDelegate$persistBrokeredSession$1) != coroutineSingletons) {
                            kw6Var2 = kw6Var;
                            mutex = mutex3;
                        }
                        return coroutineSingletons;
                    }
                    if (r2 != 1) {
                        try {
                            if (r2 == 2) {
                                int i3 = workOsSessionDelegate$persistBrokeredSession$1.f12716i;
                                Mutex mutex4 = (Mutex) workOsSessionDelegate$persistBrokeredSession$1.f12715e;
                                kw6 kw6Var3 = (kw6) workOsSessionDelegate$persistBrokeredSession$1.f12714d;
                                AbstractC3244b.m14748b(obj3);
                                i = i3;
                                mutex = mutex4;
                                kw6Var2 = kw6Var3;
                                obj2 = obj3;
                                if (((Boolean) obj2).booleanValue()) {
                                    WorkOsSessionStore workOsSessionStore = this.store;
                                    TokenProvider tokenProvider = TokenProvider.f12565v;
                                    workOsSessionDelegate$persistBrokeredSession$1.f12714d = kw6Var2;
                                    workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex;
                                    workOsSessionDelegate$persistBrokeredSession$1.f12716i = i;
                                    workOsSessionDelegate$persistBrokeredSession$1.f12713A = 3;
                                    obj = workOsSessionStore.m5785D(tokenProvider, workOsSessionDelegate$persistBrokeredSession$1);
                                    if (obj == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    if (((Boolean) obj).booleanValue()) {
                                    }
                                    Boolean valueOf = Boolean.valueOf(z);
                                    mutex2.mo15605p(null);
                                    return valueOf;
                                }
                                mutex2 = mutex;
                                Boolean valueOf2 = Boolean.valueOf(z);
                                mutex2.mo15605p(null);
                                return valueOf2;
                            }
                            if (r2 != 3) {
                                if (r2 != 4 && r2 != 5) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex2 = (Mutex) workOsSessionDelegate$persistBrokeredSession$1.f12715e;
                                try {
                                    AbstractC3244b.m14748b(obj3);
                                    Boolean valueOf22 = Boolean.valueOf(z);
                                    mutex2.mo15605p(null);
                                    return valueOf22;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mutex2.mo15605p(null);
                                    throw th;
                                }
                            }
                            int i4 = workOsSessionDelegate$persistBrokeredSession$1.f12716i;
                            Mutex mutex5 = (Mutex) workOsSessionDelegate$persistBrokeredSession$1.f12715e;
                            kw6 kw6Var4 = (kw6) workOsSessionDelegate$persistBrokeredSession$1.f12714d;
                            AbstractC3244b.m14748b(obj3);
                            i = i4;
                            mutex = mutex5;
                            kw6Var2 = kw6Var4;
                            obj = obj3;
                            if (((Boolean) obj).booleanValue()) {
                                WorkOsSessionStore workOsSessionStore2 = this.store;
                                workOsSessionDelegate$persistBrokeredSession$1.f12714d = null;
                                workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex;
                                workOsSessionDelegate$persistBrokeredSession$1.f12716i = i;
                                workOsSessionDelegate$persistBrokeredSession$1.f12713A = 4;
                                if (workOsSessionStore2.m5793m(workOsSessionDelegate$persistBrokeredSession$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                mutex2 = mutex;
                            } else if (m5639f(i)) {
                                WorkOsSessionStore workOsSessionStore3 = this.store;
                                workOsSessionDelegate$persistBrokeredSession$1.f12714d = null;
                                workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex;
                                workOsSessionDelegate$persistBrokeredSession$1.f12716i = i;
                                workOsSessionDelegate$persistBrokeredSession$1.f12713A = 5;
                            } else {
                                this.adopted = true;
                                this.primaryAdopted = true;
                                this.lastEndWasPrimary = false;
                                this.adoptedExpiresAtEpochMs = kw6Var2.m15746h();
                                this.attempts = 0;
                                mutex2 = mutex;
                                z = true;
                            }
                            Boolean valueOf222 = Boolean.valueOf(z);
                            mutex2.mo15605p(null);
                            return valueOf222;
                        } catch (Throwable th3) {
                            th = th3;
                            mutex2 = r2;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    mutex = (Mutex) workOsSessionDelegate$persistBrokeredSession$1.f12715e;
                    kw6Var2 = (kw6) workOsSessionDelegate$persistBrokeredSession$1.f12714d;
                    AbstractC3244b.m14748b(obj3);
                    i = this.generation.get();
                    WorkOsSessionStore workOsSessionStore4 = this.store;
                    workOsSessionDelegate$persistBrokeredSession$1.f12714d = kw6Var2;
                    workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex;
                    workOsSessionDelegate$persistBrokeredSession$1.f12716i = i;
                    workOsSessionDelegate$persistBrokeredSession$1.f12713A = 2;
                    obj2 = workOsSessionStore4.m5790I(kw6Var2, workOsSessionDelegate$persistBrokeredSession$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (((Boolean) obj2).booleanValue()) {
                    }
                    mutex2 = mutex;
                    Boolean valueOf2222 = Boolean.valueOf(z);
                    mutex2.mo15605p(null);
                    return valueOf2222;
                }
            }
            i = this.generation.get();
            WorkOsSessionStore workOsSessionStore42 = this.store;
            workOsSessionDelegate$persistBrokeredSession$1.f12714d = kw6Var2;
            workOsSessionDelegate$persistBrokeredSession$1.f12715e = mutex;
            workOsSessionDelegate$persistBrokeredSession$1.f12716i = i;
            workOsSessionDelegate$persistBrokeredSession$1.f12713A = 2;
            obj2 = workOsSessionStore42.m5790I(kw6Var2, workOsSessionDelegate$persistBrokeredSession$1);
            if (obj2 == coroutineSingletons) {
            }
            if (((Boolean) obj2).booleanValue()) {
            }
            mutex2 = mutex;
            Boolean valueOf22222 = Boolean.valueOf(z);
            mutex2.mo15605p(null);
            return valueOf22222;
        } catch (Throwable th4) {
            Mutex mutex6 = mutex;
            th = th4;
            mutex2 = mutex6;
            mutex2.mo15605p(null);
            throw th;
        }
        workOsSessionDelegate$persistBrokeredSession$1 = new WorkOsSessionDelegate$persistBrokeredSession$1(this, nv0Var);
        Object obj32 = workOsSessionDelegate$persistBrokeredSession$1.f12717v;
        coroutineSingletons = CoroutineSingletons.f27361d;
        r2 = workOsSessionDelegate$persistBrokeredSession$1.f12713A;
        boolean z2 = false;
        if (r2 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r5), p000.db0.m9159i("#workos sign-in admission write failed type=", p000.f35.f17688a.getOrCreateKotlinClass(r6.getClass()).getSimpleName()), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5669y(boolean z, nv0<? super Unit> nv0Var) {
        WorkOsSessionDelegate$recordSignInAdmission$1 workOsSessionDelegate$recordSignInAdmission$1;
        int i;
        if (nv0Var instanceof WorkOsSessionDelegate$recordSignInAdmission$1) {
            workOsSessionDelegate$recordSignInAdmission$1 = (WorkOsSessionDelegate$recordSignInAdmission$1) nv0Var;
            int i2 = workOsSessionDelegate$recordSignInAdmission$1.f12722v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsSessionDelegate$recordSignInAdmission$1.f12722v = i2 - Integer.MIN_VALUE;
                Object obj = workOsSessionDelegate$recordSignInAdmission$1.f12720e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsSessionDelegate$recordSignInAdmission$1.f12722v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsSessionDelegate$recordSignInAdmission$1.f12719d = z;
                    workOsSessionDelegate$recordSignInAdmission$1.f12722v = 1;
                    Object m5787F = workOsSessionStore.m5787F(z, workOsSessionDelegate$recordSignInAdmission$1);
                    this = m5787F;
                    if (m5787F == coroutineSingletons) {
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
        workOsSessionDelegate$recordSignInAdmission$1 = new WorkOsSessionDelegate$recordSignInAdmission$1(this, nv0Var);
        Object obj2 = workOsSessionDelegate$recordSignInAdmission$1.f12720e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsSessionDelegate$recordSignInAdmission$1.f12722v;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsTokenRotator$clientRejectionRunIsTerminal$1.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsTokenRotator", m19201f = "WorkOsTokenRotator.kt", m19202l = {195, RCHTTPStatusCodes.CREATED}, m19203m = "clientRejectionRunIsTerminal", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsTokenRotator$clientRejectionRunIsTerminal$1 extends ContinuationImpl {

    /* renamed from: A */
    /* synthetic */ Object f12782A;

    /* renamed from: B */
    final /* synthetic */ WorkOsTokenRotator f12783B;

    /* renamed from: L */
    int f12784L;

    /* renamed from: d */
    Object f12785d;

    /* renamed from: e */
    Object f12786e;

    /* renamed from: i */
    Object f12787i;

    /* renamed from: v */
    long f12788v;

    /* renamed from: w */
    int f12789w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsTokenRotator$clientRejectionRunIsTerminal$1(WorkOsTokenRotator workOsTokenRotator, nv0<? super WorkOsTokenRotator$clientRejectionRunIsTerminal$1> nv0Var) {
        super(nv0Var);
        this.f12783B = workOsTokenRotator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5687e;
        this.f12782A = obj;
        this.f12784L |= Integer.MIN_VALUE;
        m5687e = this.f12783B.m5687e(null, this);
        return m5687e;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsTokenRotator$rotate$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsTokenRotator", m19201f = "WorkOsTokenRotator.kt", m19202l = {217, 115, 117}, m19203m = "rotate", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsTokenRotator$rotate$1 extends ContinuationImpl {

    /* renamed from: d */
    Object f12790d;

    /* renamed from: e */
    Object f12791e;

    /* renamed from: i */
    /* synthetic */ Object f12792i;

    /* renamed from: v */
    final /* synthetic */ WorkOsTokenRotator f12793v;

    /* renamed from: w */
    int f12794w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsTokenRotator$rotate$1(WorkOsTokenRotator workOsTokenRotator, nv0<? super WorkOsTokenRotator$rotate$1> nv0Var) {
        super(nv0Var);
        this.f12793v = workOsTokenRotator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12792i = obj;
        this.f12794w |= Integer.MIN_VALUE;
        return this.f12793v.m5689f(this);
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsTokenRotator$rotate$2.java =====
package com.wispr.auth.workos;

import com.wispr.auth.RefreshCause;
import com.wispr.auth.workos.InterfaceC1775e;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.y85;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14736d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Ly85;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ly85;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.auth.workos.WorkOsTokenRotator$rotate$2", m19201f = "WorkOsTokenRotator.kt", m19202l = {118, 218}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsTokenRotator$rotate$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super y85>, Object> {

    /* renamed from: A */
    final /* synthetic */ CompletableDeferred<InterfaceC1775e> f12795A;

    /* renamed from: B */
    final /* synthetic */ WorkOsTokenRotator f12796B;

    /* renamed from: d */
    Object f12797d;

    /* renamed from: e */
    Object f12798e;

    /* renamed from: i */
    Object f12799i;

    /* renamed from: v */
    int f12800v;

    /* renamed from: w */
    private /* synthetic */ Object f12801w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsTokenRotator$rotate$2(CompletableDeferred<InterfaceC1775e> completableDeferred, WorkOsTokenRotator workOsTokenRotator, nv0<? super WorkOsTokenRotator$rotate$2> nv0Var) {
        super(2, nv0Var);
        this.f12795A = completableDeferred;
        this.f12796B = workOsTokenRotator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        WorkOsTokenRotator$rotate$2 workOsTokenRotator$rotate$2 = new WorkOsTokenRotator$rotate$2(this.f12795A, this.f12796B, nv0Var);
        workOsTokenRotator$rotate$2.f12801w = obj;
        return workOsTokenRotator$rotate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super y85> nv0Var) {
        return ((WorkOsTokenRotator$rotate$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Mutex mutex;
        InterfaceC1775e interfaceC1775e;
        WorkOsTokenRotator workOsTokenRotator;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f12800v;
        try {
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            WorkOsTokenRotator workOsTokenRotator2 = this.f12796B;
            u55 u55Var2 = Result.f27295e;
            this.f12801w = null;
            this.f12797d = null;
            this.f12800v = 1;
            obj = workOsTokenRotator2.m5688g(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                workOsTokenRotator = (WorkOsTokenRotator) this.f12799i;
                mutex = (Mutex) this.f12798e;
                interfaceC1775e = (InterfaceC1775e) this.f12797d;
                AbstractC3244b.m14748b(obj);
                try {
                    workOsTokenRotator.inFlight = null;
                    mutex.mo15605p(null);
                    return new y85(interfaceC1775e, true);
                } catch (Throwable th2) {
                    mutex.mo15605p(null);
                    throw th2;
                }
            }
            AbstractC3244b.m14748b(obj);
        }
        m14747a = (InterfaceC1775e) obj;
        u55 u55Var3 = Result.f27295e;
        if (Result.m14743b(m14747a) != null) {
            m14747a = new InterfaceC1775e.e(RefreshCause.f11828O, null, 2, null);
        }
        InterfaceC1775e interfaceC1775e2 = (InterfaceC1775e) m14747a;
        this.f12795A.m15277O(interfaceC1775e2);
        mutex = this.f12796B.mutex;
        WorkOsTokenRotator workOsTokenRotator3 = this.f12796B;
        this.f12801w = null;
        this.f12797d = interfaceC1775e2;
        this.f12798e = mutex;
        this.f12799i = workOsTokenRotator3;
        this.f12800v = 2;
        if (mutex.mo15604g(this) != coroutineSingletons) {
            interfaceC1775e = interfaceC1775e2;
            workOsTokenRotator = workOsTokenRotator3;
            workOsTokenRotator.inFlight = null;
            mutex.mo15605p(null);
            return new y85(interfaceC1775e, true);
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsTokenRotator$runRotation$1.java =====
package com.wispr.auth.workos;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.auth.workos.WorkOsTokenRotator", m19201f = "WorkOsTokenRotator.kt", m19202l = {132, 133, 138, 153, 155, 164, 182}, m19203m = "runRotation", m19204v = 2)
/* loaded from: classes2.dex */
public final class WorkOsTokenRotator$runRotation$1 extends ContinuationImpl {

    /* renamed from: A */
    Object f12802A;

    /* renamed from: B */
    Object f12803B;

    /* renamed from: L */
    /* synthetic */ Object f12804L;

    /* renamed from: M */
    final /* synthetic */ WorkOsTokenRotator f12805M;

    /* renamed from: N */
    int f12806N;

    /* renamed from: d */
    Object f12807d;

    /* renamed from: e */
    Object f12808e;

    /* renamed from: i */
    Object f12809i;

    /* renamed from: v */
    Object f12810v;

    /* renamed from: w */
    Object f12811w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOsTokenRotator$runRotation$1(WorkOsTokenRotator workOsTokenRotator, nv0<? super WorkOsTokenRotator$runRotation$1> nv0Var) {
        super(nv0Var);
        this.f12805M = workOsTokenRotator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m5688g;
        this.f12804L = obj;
        this.f12806N |= Integer.MIN_VALUE;
        m5688g = this.f12805M.m5688g(this);
        return m5688g;
    }
}

// ===== FILE: com/wispr/auth/workos/WorkOsTokenRotator.java =====
package com.wispr.auth.workos;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.auth.RefreshCause;
import com.wispr.auth.workos.InterfaceC1775e;
import com.wispr.data.auth.WorkOsSessionStore;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.AbstractC2387g;
import p000.db0;
import p000.f35;
import p000.hj0;
import p000.iw6;
import p000.jz2;
import p000.kw6;
import p000.nv0;
import p000.nw6;
import p000.o35;
import p000.ra0;
import p000.x85;
import p000.y85;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, m14736d2 = {"Lcom/wispr/auth/workos/WorkOsTokenRotator;", "", "Lcom/wispr/data/auth/WorkOsSessionStore;", ProductResponseJsonKeys.STORE, "Lnw6;", "refresher", "Lkotlin/Function0;", "", "nowMs", "<init>", "(Lcom/wispr/data/auth/WorkOsSessionStore;Lnw6;Lkotlin/jvm/functions/Function0;)V", "Liw6;", "(Lcom/wispr/data/auth/WorkOsSessionStore;Liw6;)V", "Lcom/wispr/auth/workos/e;", "g", "(Lnv0;)Ljava/lang/Object;", "", "refreshToken", "", "e", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Ly85;", "f", "a", "Lcom/wispr/data/auth/WorkOsSessionStore;", "b", "Lnw6;", "c", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/sync/Mutex;", "d", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableDeferred;", "inFlight", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WorkOsTokenRotator {

    /* renamed from: g */
    public static final int f12773g = 3;

    /* renamed from: h */
    public static final long f12774h = 30000;

    /* renamed from: i */
    public static final long f12775i = 900000;

    /* renamed from: a, reason: from kotlin metadata */
    private final WorkOsSessionStore store;

    /* renamed from: b, reason: from kotlin metadata */
    private final nw6 refresher;

    /* renamed from: c, reason: from kotlin metadata */
    private final Function0<Long> nowMs;

    /* renamed from: d, reason: from kotlin metadata */
    private final Mutex mutex;

    /* renamed from: e, reason: from kotlin metadata */
    private CompletableDeferred<InterfaceC1775e> inFlight;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.auth.workos.WorkOsTokenRotator$1 */
    public static final /* synthetic */ class C17691 extends FunctionReferenceImpl implements Function0<Long> {

        /* renamed from: d */
        public static final C17691 f12781d = new C17691();

        public C17691() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public WorkOsTokenRotator(WorkOsSessionStore workOsSessionStore, nw6 nw6Var, Function0<Long> function0) {
        workOsSessionStore.getClass();
        nw6Var.getClass();
        function0.getClass();
        this.store = workOsSessionStore;
        this.refresher = nw6Var;
        this.nowMs = function0;
        this.mutex = new MutexImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0073, code lost:
    
        if (r1 == r3) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5687e(String str, nv0<? super Boolean> nv0Var) {
        WorkOsTokenRotator$clientRejectionRunIsTerminal$1 workOsTokenRotator$clientRejectionRunIsTerminal$1;
        int i;
        long longValue;
        int hashCode;
        hj0 hj0Var;
        hj0 hj0Var2;
        long j;
        long j2;
        hj0 hj0Var3;
        long j3;
        if (nv0Var instanceof WorkOsTokenRotator$clientRejectionRunIsTerminal$1) {
            workOsTokenRotator$clientRejectionRunIsTerminal$1 = (WorkOsTokenRotator$clientRejectionRunIsTerminal$1) nv0Var;
            int i2 = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L = i2 - Integer.MIN_VALUE;
                Object obj = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12782A;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    longValue = ((Number) this.nowMs.invoke()).longValue();
                    hashCode = str.hashCode();
                    WorkOsSessionStore workOsSessionStore = this.store;
                    workOsTokenRotator$clientRejectionRunIsTerminal$1.f12785d = null;
                    workOsTokenRotator$clientRejectionRunIsTerminal$1.f12788v = longValue;
                    workOsTokenRotator$clientRejectionRunIsTerminal$1.f12789w = hashCode;
                    workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L = 1;
                    obj = workOsSessionStore.m5795p(workOsTokenRotator$clientRejectionRunIsTerminal$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12788v;
                        hj0Var3 = (hj0) workOsTokenRotator$clientRejectionRunIsTerminal$1.f12787i;
                        AbstractC3244b.m14748b(obj);
                        hj0Var = hj0Var3;
                        j2 = j3;
                        return Boolean.valueOf(hj0Var.m12279g() < 3 && j2 - hj0Var.m12280h() >= 900000);
                    }
                    hashCode = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12789w;
                    longValue = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12788v;
                    AbstractC3244b.m14748b(obj);
                }
                long j4 = longValue;
                int i3 = hashCode;
                hj0Var = (hj0) obj;
                if (hj0Var != null || hj0Var.m12282j() != i3) {
                    hj0Var = null;
                }
                if (hj0Var != null) {
                    j = j4;
                    hj0Var2 = hj0Var;
                    hj0Var = new hj0(i3, 1, j, j4);
                } else {
                    if (j4 - hj0Var.m12281i() < 30000) {
                        hj0Var2 = hj0Var;
                    } else {
                        hj0Var2 = hj0Var;
                        hj0Var = hj0.m12273f(hj0Var2, 0, hj0Var.m12279g() + 1, 0L, j4, 5, null);
                    }
                    j = j4;
                }
                if (!Intrinsics.m14858c(hj0Var, hj0Var2)) {
                    j2 = j;
                    return Boolean.valueOf(hj0Var.m12279g() < 3 && j2 - hj0Var.m12280h() >= 900000);
                }
                WorkOsSessionStore workOsSessionStore2 = this.store;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12785d = null;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12786e = null;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12787i = hj0Var;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12788v = j;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12789w = i3;
                workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L = 2;
                if (workOsSessionStore2.m5786E(hj0Var, workOsTokenRotator$clientRejectionRunIsTerminal$1) != coroutineSingletons) {
                    hj0Var3 = hj0Var;
                    j3 = j;
                    hj0Var = hj0Var3;
                    j2 = j3;
                    return Boolean.valueOf(hj0Var.m12279g() < 3 && j2 - hj0Var.m12280h() >= 900000);
                }
                return coroutineSingletons;
            }
        }
        workOsTokenRotator$clientRejectionRunIsTerminal$1 = new WorkOsTokenRotator$clientRejectionRunIsTerminal$1(this, nv0Var);
        Object obj2 = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12782A;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsTokenRotator$clientRejectionRunIsTerminal$1.f12784L;
        if (i != 0) {
        }
        long j42 = longValue;
        int i32 = hashCode;
        hj0Var = (hj0) obj2;
        if (hj0Var != null) {
        }
        hj0Var = null;
        if (hj0Var != null) {
        }
        if (!Intrinsics.m14858c(hj0Var, hj0Var2)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(3:(2:3|(4:5|6|7|8))|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00dc, code lost:
    
        if (r0 == r3) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x00cc, code lost:
    
        if (r0 == r3) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00b5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.wispr.auth.workos.WorkOsTokenRotator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5688g(nv0<? super InterfaceC1775e> nv0Var) {
        WorkOsTokenRotator$runRotation$1 workOsTokenRotator$runRotation$1;
        ?? r4;
        WorkOsHost workOsHost;
        String str;
        RefreshCause refreshCause;
        WorkOsHost workOsHost2;
        Exception cause;
        kw6 kw6Var;
        RefreshCause refreshCause2;
        WorkOsHost workOsHost3;
        String str2;
        Object m5783A;
        x85 x85Var;
        kw6 kw6Var2;
        kw6 kw6Var3;
        x85 x85Var2;
        kw6 kw6Var4;
        try {
            if (nv0Var instanceof WorkOsTokenRotator$runRotation$1) {
                workOsTokenRotator$runRotation$1 = (WorkOsTokenRotator$runRotation$1) nv0Var;
                int i = workOsTokenRotator$runRotation$1.f12806N;
                if ((i & Integer.MIN_VALUE) != 0) {
                    workOsTokenRotator$runRotation$1.f12806N = i - Integer.MIN_VALUE;
                    Object obj = workOsTokenRotator$runRotation$1.f12804L;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    r4 = workOsTokenRotator$runRotation$1.f12806N;
                    switch (r4) {
                        case 0:
                            AbstractC3244b.m14748b(obj);
                            WorkOsSessionStore workOsSessionStore = this.store;
                            workOsTokenRotator$runRotation$1.f12806N = 1;
                            obj = WorkOsSessionStore.m5764B(workOsSessionStore, false, workOsTokenRotator$runRotation$1, 1, null);
                            break;
                        case 1:
                            AbstractC3244b.m14748b(obj);
                            kw6 kw6Var5 = (kw6) obj;
                            if (kw6Var5 == null) {
                                WorkOsSessionStore workOsSessionStore2 = this.store;
                                workOsTokenRotator$runRotation$1.f12806N = 2;
                                obj = workOsSessionStore2.m5796w(workOsTokenRotator$runRotation$1);
                                break;
                            } else {
                                String m15747i = kw6Var5.m15747i();
                                if (m15747i == null) {
                                    return InterfaceC1775e.a.f12828a;
                                }
                                String m14470c = jz2.m14470c(kw6Var5.m15745g());
                                if (m14470c == null) {
                                    m14470c = SharedBuildConfig.INSTANCE.getWorkosClientId();
                                }
                                nw6 nw6Var = this.refresher;
                                workOsTokenRotator$runRotation$1.f12807d = kw6Var5;
                                workOsTokenRotator$runRotation$1.f12808e = m15747i;
                                workOsTokenRotator$runRotation$1.f12809i = null;
                                workOsTokenRotator$runRotation$1.f12806N = 3;
                                Object mo13993a = nw6Var.mo13993a(m14470c, m15747i, workOsTokenRotator$runRotation$1);
                                if (mo13993a != coroutineSingletons) {
                                    r4 = kw6Var5;
                                    obj = mo13993a;
                                    str2 = m15747i;
                                    try {
                                        x85 x85Var3 = (x85) obj;
                                        WorkOsSessionStore workOsSessionStore3 = this.store;
                                        workOsTokenRotator$runRotation$1.f12807d = r4;
                                        workOsTokenRotator$runRotation$1.f12808e = str2;
                                        workOsTokenRotator$runRotation$1.f12809i = null;
                                        workOsTokenRotator$runRotation$1.f12810v = x85Var3;
                                        workOsTokenRotator$runRotation$1.f12806N = 6;
                                        m5783A = workOsSessionStore3.m5783A(false, workOsTokenRotator$runRotation$1);
                                        if (m5783A != coroutineSingletons) {
                                            kw6 kw6Var6 = r4;
                                            x85Var = x85Var3;
                                            obj = m5783A;
                                            kw6Var2 = kw6Var6;
                                            kw6Var3 = (kw6) obj;
                                            if (Intrinsics.m14858c(kw6Var3 == null ? kw6Var3.m15747i() : null, str2)) {
                                                return InterfaceC1775e.c.f12831a;
                                            }
                                            if (jz2.m14472e(x85Var.m20785g(), kw6Var2.m15748j())) {
                                                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#workos rotate external_id changed under rotation; forcing re-auth", (Throwable) null, 4, (Object) null);
                                                return new InterfaceC1775e.d(RefreshCause.f11824B, x85Var.m20787i());
                                            }
                                            kw6 kw6Var7 = new kw6(x85Var.m20785g(), kw6Var2.m15748j(), x85Var.m20786h(), x85Var.m20788j());
                                            WorkOsSessionStore workOsSessionStore4 = this.store;
                                            workOsTokenRotator$runRotation$1.f12807d = null;
                                            workOsTokenRotator$runRotation$1.f12808e = null;
                                            workOsTokenRotator$runRotation$1.f12809i = null;
                                            workOsTokenRotator$runRotation$1.f12810v = x85Var;
                                            workOsTokenRotator$runRotation$1.f12811w = kw6Var7;
                                            workOsTokenRotator$runRotation$1.f12806N = 7;
                                            obj = workOsSessionStore4.m5790I(kw6Var7, workOsTokenRotator$runRotation$1);
                                            if (obj != coroutineSingletons) {
                                                x85Var2 = x85Var;
                                                kw6Var4 = kw6Var7;
                                                return ((Boolean) obj).booleanValue() ? new InterfaceC1775e.d(RefreshCause.f11834w, x85Var2.m20787i()) : new InterfaceC1775e.b(kw6Var4, x85Var2.m20787i());
                                            }
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        r4 = str2;
                                        boolean z = e instanceof WorkOsRefreshFailure;
                                        WorkOsRefreshFailure workOsRefreshFailure = z ? (WorkOsRefreshFailure) e : null;
                                        if (workOsRefreshFailure == null || (workOsHost = workOsRefreshFailure.getCom.revenuecat.purchases.common.diagnostics.DiagnosticsTracker.HOST_KEY java.lang.String()) == null) {
                                            WorkOsAuthException workOsAuthException = e instanceof WorkOsAuthException ? (WorkOsAuthException) e : null;
                                            workOsHost = workOsAuthException != null ? workOsAuthException.getCom.revenuecat.purchases.common.diagnostics.DiagnosticsTracker.HOST_KEY java.lang.String() : null;
                                        }
                                        WorkOsRefreshFailure workOsRefreshFailure2 = z ? (WorkOsRefreshFailure) e : null;
                                        if (workOsRefreshFailure2 != null && (cause = workOsRefreshFailure2.getCause()) != null) {
                                            e = cause;
                                        }
                                        WorkOsAuthException workOsAuthException2 = e instanceof WorkOsAuthException ? (WorkOsAuthException) e : null;
                                        RefreshCause m17369a = o35.m17369a(workOsAuthException2 != null ? workOsAuthException2.getStatus() : null, e);
                                        String tag = KotlinExtensionKt.tag(this);
                                        String label = m17369a.getLabel();
                                        String label2 = workOsHost != null ? workOsHost.getLabel() : null;
                                        String simpleName = f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                                        StringBuilder m11491m = AbstractC2387g.m11491m("#workos rotate failed cause=", label, " host=", label2, " type=");
                                        m11491m.append(simpleName);
                                        FlowLoggerKt.logw$default(tag, m11491m.toString(), (Throwable) null, 4, (Object) null);
                                        WorkOsSessionStore workOsSessionStore5 = this.store;
                                        workOsTokenRotator$runRotation$1.f12807d = null;
                                        workOsTokenRotator$runRotation$1.f12808e = r4;
                                        workOsTokenRotator$runRotation$1.f12809i = null;
                                        workOsTokenRotator$runRotation$1.f12810v = null;
                                        workOsTokenRotator$runRotation$1.f12811w = workOsHost;
                                        workOsTokenRotator$runRotation$1.f12802A = null;
                                        workOsTokenRotator$runRotation$1.f12803B = m17369a;
                                        workOsTokenRotator$runRotation$1.f12806N = 4;
                                        obj = workOsSessionStore5.m5783A(false, workOsTokenRotator$runRotation$1);
                                        if (obj != coroutineSingletons) {
                                            str = r4;
                                            refreshCause = m17369a;
                                            workOsHost2 = workOsHost;
                                            kw6Var = (kw6) obj;
                                            if (Intrinsics.m14858c(kw6Var == null ? kw6Var.m15747i() : null, str)) {
                                            }
                                        }
                                        return coroutineSingletons;
                                    }
                                }
                            }
                            return coroutineSingletons;
                        case 2:
                            AbstractC3244b.m14748b(obj);
                            return ((Boolean) obj).booleanValue() ? new InterfaceC1775e.e(RefreshCause.f11828O, null, 2, null) : InterfaceC1775e.a.f12828a;
                        case 3:
                            String str3 = (String) workOsTokenRotator$runRotation$1.f12808e;
                            kw6 kw6Var8 = (kw6) workOsTokenRotator$runRotation$1.f12807d;
                            AbstractC3244b.m14748b(obj);
                            str2 = str3;
                            r4 = kw6Var8;
                            x85 x85Var32 = (x85) obj;
                            WorkOsSessionStore workOsSessionStore32 = this.store;
                            workOsTokenRotator$runRotation$1.f12807d = r4;
                            workOsTokenRotator$runRotation$1.f12808e = str2;
                            workOsTokenRotator$runRotation$1.f12809i = null;
                            workOsTokenRotator$runRotation$1.f12810v = x85Var32;
                            workOsTokenRotator$runRotation$1.f12806N = 6;
                            m5783A = workOsSessionStore32.m5783A(false, workOsTokenRotator$runRotation$1);
                            if (m5783A != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        case 4:
                            refreshCause = (RefreshCause) workOsTokenRotator$runRotation$1.f12803B;
                            workOsHost2 = (WorkOsHost) workOsTokenRotator$runRotation$1.f12811w;
                            str = (String) workOsTokenRotator$runRotation$1.f12808e;
                            AbstractC3244b.m14748b(obj);
                            kw6Var = (kw6) obj;
                            if (Intrinsics.m14858c(kw6Var == null ? kw6Var.m15747i() : null, str)) {
                                return InterfaceC1775e.c.f12831a;
                            }
                            if (o35.m17372d(refreshCause)) {
                                return new InterfaceC1775e.d(refreshCause, workOsHost2);
                            }
                            if (o35.m17371c(refreshCause)) {
                                workOsTokenRotator$runRotation$1.f12807d = null;
                                workOsTokenRotator$runRotation$1.f12808e = null;
                                workOsTokenRotator$runRotation$1.f12809i = null;
                                workOsTokenRotator$runRotation$1.f12810v = null;
                                workOsTokenRotator$runRotation$1.f12811w = workOsHost2;
                                workOsTokenRotator$runRotation$1.f12802A = null;
                                workOsTokenRotator$runRotation$1.f12803B = refreshCause;
                                workOsTokenRotator$runRotation$1.f12806N = 5;
                                obj = m5687e(str, workOsTokenRotator$runRotation$1);
                                if (obj != coroutineSingletons) {
                                    refreshCause2 = refreshCause;
                                    workOsHost3 = workOsHost2;
                                    if (!((Boolean) obj).booleanValue()) {
                                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#workos rotate rejected repeatedly cause=", refreshCause2.getLabel(), "; ending the session"), (Throwable) null, 4, (Object) null);
                                        return new InterfaceC1775e.d(refreshCause2, workOsHost3);
                                    }
                                    workOsHost2 = workOsHost3;
                                    refreshCause = refreshCause2;
                                }
                                return coroutineSingletons;
                            }
                            return new InterfaceC1775e.e(refreshCause, workOsHost2);
                        case 5:
                            refreshCause2 = (RefreshCause) workOsTokenRotator$runRotation$1.f12803B;
                            workOsHost3 = (WorkOsHost) workOsTokenRotator$runRotation$1.f12811w;
                            AbstractC3244b.m14748b(obj);
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            break;
                        case 6:
                            x85Var = (x85) workOsTokenRotator$runRotation$1.f12810v;
                            str2 = (String) workOsTokenRotator$runRotation$1.f12808e;
                            kw6Var2 = (kw6) workOsTokenRotator$runRotation$1.f12807d;
                            AbstractC3244b.m14748b(obj);
                            kw6Var3 = (kw6) obj;
                            if (Intrinsics.m14858c(kw6Var3 == null ? kw6Var3.m15747i() : null, str2)) {
                            }
                            break;
                        case 7:
                            kw6Var4 = (kw6) workOsTokenRotator$runRotation$1.f12811w;
                            x85Var2 = (x85) workOsTokenRotator$runRotation$1.f12810v;
                            AbstractC3244b.m14748b(obj);
                            if (((Boolean) obj).booleanValue()) {
                            }
                            break;
                        default:
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                }
            }
            switch (r4) {
            }
        } catch (CancellationException e2) {
            throw e2;
        }
        workOsTokenRotator$runRotation$1 = new WorkOsTokenRotator$runRotation$1(this, nv0Var);
        Object obj2 = workOsTokenRotator$runRotation$1.f12804L;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        r4 = workOsTokenRotator$runRotation$1.f12806N;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        if (r8 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:21:0x006b, B:23:0x006f), top: B:20:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5689f(nv0<? super y85> nv0Var) {
        WorkOsTokenRotator$rotate$1 workOsTokenRotator$rotate$1;
        int i;
        Mutex mutex;
        CompletableDeferred<InterfaceC1775e> completableDeferred;
        CompletableDeferred<InterfaceC1775e> completableDeferred2;
        try {
            if (nv0Var instanceof WorkOsTokenRotator$rotate$1) {
                workOsTokenRotator$rotate$1 = (WorkOsTokenRotator$rotate$1) nv0Var;
                int i2 = workOsTokenRotator$rotate$1.f12794w;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    workOsTokenRotator$rotate$1.f12794w = i2 - Integer.MIN_VALUE;
                    Object obj = workOsTokenRotator$rotate$1.f12792i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = workOsTokenRotator$rotate$1.f12794w;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        CompletableDeferred<InterfaceC1775e> m15279a = CompletableDeferredKt.m15279a();
                        mutex = this.mutex;
                        workOsTokenRotator$rotate$1.f12790d = m15279a;
                        workOsTokenRotator$rotate$1.f12791e = mutex;
                        workOsTokenRotator$rotate$1.f12794w = 1;
                        if (mutex.mo15604g(workOsTokenRotator$rotate$1) != coroutineSingletons) {
                            completableDeferred = m15279a;
                        }
                        return coroutineSingletons;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC3244b.m14748b(obj);
                            return new y85((InterfaceC1775e) obj, false);
                        }
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                        return obj;
                    }
                    mutex = (Mutex) workOsTokenRotator$rotate$1.f12791e;
                    completableDeferred = (CompletableDeferred) workOsTokenRotator$rotate$1.f12790d;
                    AbstractC3244b.m14748b(obj);
                    completableDeferred2 = this.inFlight;
                    if (completableDeferred2 == null) {
                        this.inFlight = completableDeferred;
                    }
                    if (completableDeferred2 == null) {
                        workOsTokenRotator$rotate$1.f12790d = null;
                        workOsTokenRotator$rotate$1.f12791e = null;
                        workOsTokenRotator$rotate$1.f12794w = 2;
                        obj = completableDeferred2.mo15278q0(workOsTokenRotator$rotate$1);
                    } else {
                        NonCancellable nonCancellable = NonCancellable.f28653d;
                        WorkOsTokenRotator$rotate$2 workOsTokenRotator$rotate$2 = new WorkOsTokenRotator$rotate$2(completableDeferred, this, null);
                        workOsTokenRotator$rotate$1.f12790d = null;
                        workOsTokenRotator$rotate$1.f12791e = null;
                        workOsTokenRotator$rotate$1.f12794w = 3;
                        Object m15243g = BuildersKt.m15243g(nonCancellable, workOsTokenRotator$rotate$2, workOsTokenRotator$rotate$1);
                        if (m15243g != coroutineSingletons) {
                            return m15243g;
                        }
                    }
                    return coroutineSingletons;
                }
            }
            completableDeferred2 = this.inFlight;
            if (completableDeferred2 == null) {
            }
            if (completableDeferred2 == null) {
            }
            return coroutineSingletons;
        } finally {
            mutex.mo15605p(null);
        }
        workOsTokenRotator$rotate$1 = new WorkOsTokenRotator$rotate$1(this, nv0Var);
        Object obj2 = workOsTokenRotator$rotate$1.f12792i;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = workOsTokenRotator$rotate$1.f12794w;
        if (i != 0) {
        }
    }

    public /* synthetic */ WorkOsTokenRotator(WorkOsSessionStore workOsSessionStore, nw6 nw6Var, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workOsSessionStore, nw6Var, (i & 4) != 0 ? C17691.f12781d : function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkOsTokenRotator(WorkOsSessionStore workOsSessionStore, iw6 iw6Var) {
        this(workOsSessionStore, iw6Var, null, 4, null);
        workOsSessionStore.getClass();
        iw6Var.getClass();
    }
}
