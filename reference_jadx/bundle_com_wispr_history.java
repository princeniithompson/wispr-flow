
// ===== FILE: com/wispr/history/HistoryRepository$fetchHistoryStats$1.java =====
package com.wispr.history;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.history.HistoryRepository", m19201f = "HistoryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TATAR_VALUE, LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE, 117}, m19203m = "fetchHistoryStats", m19204v = 2)
/* loaded from: classes2.dex */
public final class HistoryRepository$fetchHistoryStats$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$fetchHistoryStats$1(HistoryRepository historyRepository, nv0<? super HistoryRepository$fetchHistoryStats$1> nv0Var) {
        super(nv0Var);
        this.this$0 = historyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchHistoryStats(this);
    }
}

// ===== FILE: com/wispr/history/HistoryRepository$getHistoryStats$1.java =====
package com.wispr.history;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.history.HistoryRepository", m19201f = "HistoryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAITIAN_CREOLE_VALUE}, m19203m = "getHistoryStats", m19204v = 2)
/* loaded from: classes2.dex */
public final class HistoryRepository$getHistoryStats$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$getHistoryStats$1(HistoryRepository historyRepository, nv0<? super HistoryRepository$getHistoryStats$1> nv0Var) {
        super(nv0Var);
        this.this$0 = historyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getHistoryStats(this);
    }
}

// ===== FILE: com/wispr/history/HistoryRepository$uploadHistory$1.java =====
package com.wispr.history;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.history.HistoryRepository", m19201f = "HistoryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BRETON_VALUE}, m19203m = "uploadHistory", m19204v = 2)
/* loaded from: classes2.dex */
public final class HistoryRepository$uploadHistory$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$uploadHistory$1(HistoryRepository historyRepository, nv0<? super HistoryRepository$uploadHistory$1> nv0Var) {
        super(nv0Var);
        this.this$0 = historyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadHistory(null, null, this);
    }
}

// ===== FILE: com/wispr/history/HistoryRepository$writeMobileWordsThisWeek$1.java =====
package com.wispr.history;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.history.HistoryRepository", m19201f = "HistoryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SHONA_VALUE}, m19203m = "writeMobileWordsThisWeek", m19204v = 2)
/* loaded from: classes2.dex */
public final class HistoryRepository$writeMobileWordsThisWeek$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryRepository$writeMobileWordsThisWeek$1(HistoryRepository historyRepository, nv0<? super HistoryRepository$writeMobileWordsThisWeek$1> nv0Var) {
        super(nv0Var);
        this.this$0 = historyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.writeMobileWordsThisWeek(0, this);
    }
}

// ===== FILE: com/wispr/history/HistoryRepository.java =====
package com.wispr.history;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.HistoryApi;
import com.wispr.flow.openapi.models.AttributionPlatform;
import com.wispr.flow.openapi.models.Record;
import com.wispr.flow.openapi.models.UploadHistoryRequest;
import com.wispr.flow.openapi.models.UserStats;
import com.wispr.history.MobileWordsWriteResult;
import com.wispr.payment.wordlimit.ServedWeeklyWordLimits;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.DelayKt;
import p000.bd2;
import p000.jk5;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.qk5;
import p000.ra0;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0086@¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR?\u0010%\u001a&\u0012\f\u0012\n  *\u0004\u0018\u00010\u00010\u0001  *\u0012\u0012\f\u0012\n  *\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R?\u0010(\u001a&\u0012\f\u0012\n  *\u0004\u0018\u00010\u00130\u0013  *\u0012\u0012\f\u0012\n  *\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0014\u0010,\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, m14736d2 = {"Lcom/wispr/history/HistoryRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "userId", "", "Lcom/wispr/flow/openapi/models/Record;", "records", "", "uploadHistory", "(Ljava/lang/String;Ljava/util/List;Lnv0;)Ljava/lang/Object;", "", "wordsThisWeek", "Lcom/wispr/history/MobileWordsWriteResult;", "writeMobileWordsThisWeek", "(ILnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/UserStats;", "getHistoryStats", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/history/HistoryStatsResponse;", "fetchHistoryStats", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/HistoryApi;", "historyApi", "Lcom/wispr/flow/openapi/apis/HistoryApi;", "Lcom/squareup/moshi/JsonAdapter;", "kotlin.jvm.PlatformType", "anyAdapter$delegate", "Ly63;", "getAnyAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "anyAdapter", "userStatsAdapter$delegate", "getUserStatsAdapter", "userStatsAdapter", "Lcom/squareup/moshi/g;", "getMoshi", "()Lcom/squareup/moshi/g;", "moshi", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class HistoryRepository {
    private static final long INITIAL_RETRY_DELAY_MS = 1000;
    private static final int MAX_RETRIES = 2;

    /* renamed from: anyAdapter$delegate, reason: from kotlin metadata */
    private final y63 anyAdapter;
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private final HistoryApi historyApi;

    /* renamed from: userStatsAdapter$delegate, reason: from kotlin metadata */
    private final y63 userStatsAdapter;

    public HistoryRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        y54 y54Var = new y54();
        y54Var.m21169a(authenticatorRepository.getAuthInterceptor());
        jk5 jk5Var = new jk5(y54Var, null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.historyApi = (HistoryApi) jk5Var.m14250a(HistoryApi.class);
        bd2 bd2Var = new bd2(0);
        bd2Var.f7631e = this;
        VarHandle.storeStoreFence();
        this.anyAdapter = C3243a.m14746b(bd2Var);
        bd2 bd2Var2 = new bd2(1);
        bd2Var2.f7631e = this;
        VarHandle.storeStoreFence();
        this.userStatsAdapter = C3243a.m14746b(bd2Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter anyAdapter_delegate$lambda$0(HistoryRepository historyRepository) {
        return historyRepository.getMoshi().m4969a(Object.class);
    }

    private final JsonAdapter<Object> getAnyAdapter() {
        return (JsonAdapter) this.anyAdapter.getF27288d();
    }

    private final C1694g getMoshi() {
        return qk5.f35633a.m18317b();
    }

    private final JsonAdapter<UserStats> getUserStatsAdapter() {
        return (JsonAdapter) this.userStatsAdapter.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter userStatsAdapter_delegate$lambda$0(HistoryRepository historyRepository) {
        return historyRepository.getMoshi().m4969a(UserStats.class);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(2:3|(4:5|6|7|(1:(5:(1:(1:12)(2:60|61))(2:62|63)|13|14|15|(4:20|21|(5:23|24|25|(4:37|(1:51)(8:42|43|44|45|(1:47)|14|15|(2:17|18)(0))|48|49)(2:27|(1:29)(2:31|(1:33)(2:34|35)))|30)|56)(0))(6:64|65|24|25|(0)(0)|30))(2:66|(0)(0))))|7|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:42|43|44|45|(1:47)|14|15|(2:17|18)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0108, code lost:
    
        if (r4 < 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0057, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0058, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        if (r4 < 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013f, code lost:
    
        com.wispr.util.FlowLoggerKt.logw$default(com.wispr.util.KotlinExtensionKt.tag(r19), "Network error fetching history stats, retrying (attempt " + (r4 + 1) + "): " + r12.getMessage(), (java.lang.Throwable) null, 4, (java.lang.Object) null);
        r2.L$0 = r12;
        r2.L$1 = null;
        r2.I$0 = r4;
        r2.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0173, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b((1 << r4) * 1000, r2) == r3) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[Catch: Exception -> 0x0054, IOException -> 0x0057, CancellationException -> 0x017e, TRY_ENTER, TryCatch #1 {IOException -> 0x0057, blocks: (B:27:0x0094, B:31:0x009a, B:34:0x00b0, B:63:0x004d, B:65:0x0063), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[Catch: Exception -> 0x0054, IOException -> 0x010d, CancellationException -> 0x017e, TRY_ENTER, TryCatch #3 {IOException -> 0x010d, blocks: (B:25:0x008c, B:37:0x00bc, B:42:0x00c8), top: B:24:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0104 -> B:14:0x0108). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0173 -> B:14:0x0108). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchHistoryStats(nv0<? super HistoryStatsResponse> nv0Var) {
        HistoryRepository$fetchHistoryStats$1 historyRepository$fetchHistoryStats$1;
        int i;
        Exception exc;
        IOException e;
        o55 o55Var;
        HistoryRepository$fetchHistoryStats$1 historyRepository$fetchHistoryStats$12;
        int i2;
        Exception exc2;
        try {
            if (nv0Var instanceof HistoryRepository$fetchHistoryStats$1) {
                historyRepository$fetchHistoryStats$1 = (HistoryRepository$fetchHistoryStats$1) nv0Var;
                int i3 = historyRepository$fetchHistoryStats$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    historyRepository$fetchHistoryStats$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = historyRepository$fetchHistoryStats$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = historyRepository$fetchHistoryStats$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        historyRepository$fetchHistoryStats$12 = historyRepository$fetchHistoryStats$1;
                        i2 = 0;
                        exc2 = null;
                        if (i2 < 3) {
                        }
                    } else {
                        if (i == 1) {
                            i = historyRepository$fetchHistoryStats$1.I$0;
                            exc = (Exception) historyRepository$fetchHistoryStats$1.L$0;
                            AbstractC3244b.m14748b(obj);
                            n55 n55Var = (n55) obj;
                            o55Var = n55Var.f31929a;
                            if (o55Var.f33011U) {
                            }
                            return null;
                        }
                        if (i == 2) {
                            i = historyRepository$fetchHistoryStats$1.I$0;
                            exc = (Exception) historyRepository$fetchHistoryStats$1.L$0;
                            AbstractC3244b.m14748b(obj);
                        } else {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i = historyRepository$fetchHistoryStats$1.I$0;
                            exc = (Exception) historyRepository$fetchHistoryStats$1.L$0;
                            AbstractC3244b.m14748b(obj);
                        }
                        exc2 = exc;
                        int i4 = i + 1;
                        historyRepository$fetchHistoryStats$12 = historyRepository$fetchHistoryStats$1;
                        i2 = i4;
                        if (i2 < 3) {
                            try {
                            } catch (IOException e2) {
                                e = e2;
                                HistoryRepository$fetchHistoryStats$1 historyRepository$fetchHistoryStats$13 = historyRepository$fetchHistoryStats$12;
                                i = i2;
                                historyRepository$fetchHistoryStats$1 = historyRepository$fetchHistoryStats$13;
                            }
                            HistoryApi historyApi = this.historyApi;
                            historyRepository$fetchHistoryStats$12.L$0 = exc2;
                            historyRepository$fetchHistoryStats$12.L$1 = null;
                            historyRepository$fetchHistoryStats$12.I$0 = i2;
                            historyRepository$fetchHistoryStats$12.label = 1;
                            Object historyStats = historyApi.getHistoryStats(historyRepository$fetchHistoryStats$12);
                            if (historyStats != coroutineSingletons) {
                                exc = exc2;
                                obj = historyStats;
                                HistoryRepository$fetchHistoryStats$1 historyRepository$fetchHistoryStats$14 = historyRepository$fetchHistoryStats$12;
                                i = i2;
                                historyRepository$fetchHistoryStats$1 = historyRepository$fetchHistoryStats$14;
                                try {
                                } catch (IOException e3) {
                                    e = e3;
                                }
                                n55 n55Var2 = (n55) obj;
                                o55Var = n55Var2.f31929a;
                                if (o55Var.f33011U) {
                                    Object obj2 = n55Var2.f31930b;
                                    if (obj2 != null) {
                                        UserStats fromJson = getUserStatsAdapter().fromJson(getAnyAdapter().toJson(obj2));
                                        if (fromJson != null) {
                                            return new HistoryStatsResponse(fromJson, ServedWeeklyWordLimits.INSTANCE.fromResponse(obj2));
                                        }
                                    }
                                } else {
                                    int i5 = o55Var.f33015v;
                                    if (500 > i5 || i5 >= 600 || i >= 2) {
                                        FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to get history stats: " + i5, (Throwable) null, 4, (Object) null);
                                    } else {
                                        String tag = KotlinExtensionKt.tag(this);
                                        int i6 = i + 1;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("Transient server error ");
                                        sb.append(i5);
                                        sb.append(" fetching history stats, retrying (attempt ");
                                        sb.append(i6);
                                        sb.append(")");
                                        FlowLoggerKt.logw$default(tag, sb.toString(), (Throwable) null, 4, (Object) null);
                                        historyRepository$fetchHistoryStats$1.L$0 = exc;
                                        historyRepository$fetchHistoryStats$1.L$1 = null;
                                        historyRepository$fetchHistoryStats$1.I$0 = i;
                                        historyRepository$fetchHistoryStats$1.I$1 = i5;
                                        historyRepository$fetchHistoryStats$1.label = 2;
                                        if (DelayKt.m15300b((1 << i) * 1000, historyRepository$fetchHistoryStats$1) == coroutineSingletons) {
                                        }
                                        exc2 = exc;
                                        int i42 = i + 1;
                                        historyRepository$fetchHistoryStats$12 = historyRepository$fetchHistoryStats$1;
                                        i2 = i42;
                                        if (i2 < 3) {
                                            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Network error fetching history stats after 3 attempts", (Throwable) exc2);
                                            return null;
                                        }
                                    }
                                    e = e;
                                    exc = e;
                                }
                                return null;
                            }
                            return coroutineSingletons;
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Non-retryable error fetching history stats", (Throwable) e5);
            return null;
        }
        historyRepository$fetchHistoryStats$1 = new HistoryRepository$fetchHistoryStats$1(this, nv0Var);
        Object obj3 = historyRepository$fetchHistoryStats$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = historyRepository$fetchHistoryStats$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHistoryStats(nv0<? super UserStats> nv0Var) {
        HistoryRepository$getHistoryStats$1 historyRepository$getHistoryStats$1;
        int i;
        HistoryStatsResponse historyStatsResponse;
        if (nv0Var instanceof HistoryRepository$getHistoryStats$1) {
            historyRepository$getHistoryStats$1 = (HistoryRepository$getHistoryStats$1) nv0Var;
            int i2 = historyRepository$getHistoryStats$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                historyRepository$getHistoryStats$1.label = i2 - Integer.MIN_VALUE;
                Object obj = historyRepository$getHistoryStats$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = historyRepository$getHistoryStats$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    historyRepository$getHistoryStats$1.label = 1;
                    obj = fetchHistoryStats(historyRepository$getHistoryStats$1);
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
                historyStatsResponse = (HistoryStatsResponse) obj;
                if (historyStatsResponse == null) {
                    return historyStatsResponse.getStats();
                }
                return null;
            }
        }
        historyRepository$getHistoryStats$1 = new HistoryRepository$getHistoryStats$1(this, nv0Var);
        Object obj3 = historyRepository$getHistoryStats$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = historyRepository$getHistoryStats$1.label;
        if (i != 0) {
        }
        historyStatsResponse = (HistoryStatsResponse) obj3;
        if (historyStatsResponse == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:20|21))(3:22|23|(1:25))|12|(1:14)(1:18)|15|16))|28|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0037, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        com.wispr.util.FlowLoggerKt.loge(com.wispr.util.KotlinExtensionKt.tag(r6), "Exception while uploading history", (java.lang.Throwable) r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065 A[Catch: Exception -> 0x0037, TRY_LEAVE, TryCatch #0 {Exception -> 0x0037, blocks: (B:11:0x0033, B:12:0x005b, B:18:0x0065, B:23:0x0042), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadHistory(String str, List<Record> list, nv0<? super Boolean> nv0Var) {
        HistoryRepository$uploadHistory$1 historyRepository$uploadHistory$1;
        int i;
        n55 n55Var;
        if (nv0Var instanceof HistoryRepository$uploadHistory$1) {
            historyRepository$uploadHistory$1 = (HistoryRepository$uploadHistory$1) nv0Var;
            int i2 = historyRepository$uploadHistory$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                historyRepository$uploadHistory$1.label = i2 - Integer.MIN_VALUE;
                Object obj = historyRepository$uploadHistory$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = historyRepository$uploadHistory$1.label;
                boolean z = false;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    UploadHistoryRequest uploadHistoryRequest = new UploadHistoryRequest(list, null, 2, null);
                    HistoryApi historyApi = this.historyApi;
                    AttributionPlatform attributionPlatform = AttributionPlatform.Android;
                    historyRepository$uploadHistory$1.L$0 = null;
                    historyRepository$uploadHistory$1.L$1 = null;
                    historyRepository$uploadHistory$1.L$2 = null;
                    historyRepository$uploadHistory$1.label = 1;
                    obj = historyApi.uploadHistory(uploadHistoryRequest, attributionPlatform, historyRepository$uploadHistory$1);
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
                n55Var = (n55) obj;
                if (n55Var.f31929a.f33011U) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to upload history: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        historyRepository$uploadHistory$1 = new HistoryRepository$uploadHistory$1(this, nv0Var);
        Object obj2 = historyRepository$uploadHistory$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = historyRepository$uploadHistory$1.label;
        boolean z2 = false;
        if (i != 0) {
        }
        n55Var = (n55) obj2;
        if (n55Var.f31929a.f33011U) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[Catch: Exception -> 0x002a, CancellationException -> 0x007d, TryCatch #2 {CancellationException -> 0x007d, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0042, B:13:0x004a, B:16:0x0056, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: Exception -> 0x002a, CancellationException -> 0x007d, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x007d, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0042, B:13:0x004a, B:16:0x0056, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeMobileWordsThisWeek(int i, nv0<? super MobileWordsWriteResult> nv0Var) {
        HistoryRepository$writeMobileWordsThisWeek$1 historyRepository$writeMobileWordsThisWeek$1;
        int i2;
        n55 n55Var;
        try {
            if (nv0Var instanceof HistoryRepository$writeMobileWordsThisWeek$1) {
                historyRepository$writeMobileWordsThisWeek$1 = (HistoryRepository$writeMobileWordsThisWeek$1) nv0Var;
                int i3 = historyRepository$writeMobileWordsThisWeek$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    historyRepository$writeMobileWordsThisWeek$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = historyRepository$writeMobileWordsThisWeek$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i2 = historyRepository$writeMobileWordsThisWeek$1.label;
                    if (i2 != 0) {
                        AbstractC3244b.m14748b(obj);
                        HistoryApi historyApi = this.historyApi;
                        historyRepository$writeMobileWordsThisWeek$1.I$0 = i;
                        historyRepository$writeMobileWordsThisWeek$1.label = 1;
                        obj = historyApi.writeMobileWordsThisWeek(i, historyRepository$writeMobileWordsThisWeek$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj);
                    }
                    n55Var = (n55) obj;
                    if (!n55Var.f31929a.f33011U) {
                        return new MobileWordsWriteResult.Success(MobileWordsWriteResultKt.parseMobileWordsTotal(n55Var.f31930b));
                    }
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Failed to write mobile words this week: " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                    return MobileWordsWriteResult.Failure.INSTANCE;
                }
            }
            if (i2 != 0) {
            }
            n55Var = (n55) obj;
            if (!n55Var.f31929a.f33011U) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Exception while writing mobile words this week", (Throwable) e2);
            return MobileWordsWriteResult.Failure.INSTANCE;
        }
        historyRepository$writeMobileWordsThisWeek$1 = new HistoryRepository$writeMobileWordsThisWeek$1(this, nv0Var);
        Object obj2 = historyRepository$writeMobileWordsThisWeek$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = historyRepository$writeMobileWordsThisWeek$1.label;
    }
}

// ===== FILE: com/wispr/history/HistoryRepository_Factory.java =====
package com.wispr.history;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class HistoryRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private HistoryRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static HistoryRepository_Factory create(xw4 xw4Var) {
        return new HistoryRepository_Factory(xw4Var);
    }

    public static HistoryRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new HistoryRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public HistoryRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/history/HistoryStatsResponse.java =====
package com.wispr.history;

import com.wispr.flow.openapi.models.UserStats;
import com.wispr.payment.wordlimit.ServedWeeklyWordLimits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/history/HistoryStatsResponse;", "", "stats", "Lcom/wispr/flow/openapi/models/UserStats;", "weeklyWordLimits", "Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "<init>", "(Lcom/wispr/flow/openapi/models/UserStats;Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;)V", "getStats", "()Lcom/wispr/flow/openapi/models/UserStats;", "getWeeklyWordLimits", "()Lcom/wispr/payment/wordlimit/ServedWeeklyWordLimits;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HistoryStatsResponse {
    private final UserStats stats;
    private final ServedWeeklyWordLimits weeklyWordLimits;

    public HistoryStatsResponse(UserStats userStats, ServedWeeklyWordLimits servedWeeklyWordLimits) {
        userStats.getClass();
        servedWeeklyWordLimits.getClass();
        this.stats = userStats;
        this.weeklyWordLimits = servedWeeklyWordLimits;
    }

    public static /* synthetic */ HistoryStatsResponse copy$default(HistoryStatsResponse historyStatsResponse, UserStats userStats, ServedWeeklyWordLimits servedWeeklyWordLimits, int i, Object obj) {
        if ((i & 1) != 0) {
            userStats = historyStatsResponse.stats;
        }
        if ((i & 2) != 0) {
            servedWeeklyWordLimits = historyStatsResponse.weeklyWordLimits;
        }
        return historyStatsResponse.copy(userStats, servedWeeklyWordLimits);
    }

    /* renamed from: component1, reason: from getter */
    public final UserStats getStats() {
        return this.stats;
    }

    /* renamed from: component2, reason: from getter */
    public final ServedWeeklyWordLimits getWeeklyWordLimits() {
        return this.weeklyWordLimits;
    }

    public final HistoryStatsResponse copy(UserStats stats, ServedWeeklyWordLimits weeklyWordLimits) {
        stats.getClass();
        weeklyWordLimits.getClass();
        return new HistoryStatsResponse(stats, weeklyWordLimits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryStatsResponse)) {
            return false;
        }
        HistoryStatsResponse historyStatsResponse = (HistoryStatsResponse) other;
        return Intrinsics.m14858c(this.stats, historyStatsResponse.stats) && Intrinsics.m14858c(this.weeklyWordLimits, historyStatsResponse.weeklyWordLimits);
    }

    public final UserStats getStats() {
        return this.stats;
    }

    public final ServedWeeklyWordLimits getWeeklyWordLimits() {
        return this.weeklyWordLimits;
    }

    public int hashCode() {
        return this.weeklyWordLimits.hashCode() + (this.stats.hashCode() * 31);
    }

    public String toString() {
        return "HistoryStatsResponse(stats=" + this.stats + ", weeklyWordLimits=" + this.weeklyWordLimits + ")";
    }
}

// ===== FILE: com/wispr/history/MobileWordsWriteResult.java =====
package com.wispr.history;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/history/MobileWordsWriteResult;", "", "Success", "Failure", "Lcom/wispr/history/MobileWordsWriteResult$Failure;", "Lcom/wispr/history/MobileWordsWriteResult$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface MobileWordsWriteResult {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/history/MobileWordsWriteResult$Failure;", "Lcom/wispr/history/MobileWordsWriteResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failure implements MobileWordsWriteResult {
        public static final Failure INSTANCE = new Failure();

        private Failure() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failure);
        }

        public int hashCode() {
            return 590040675;
        }

        public String toString() {
            return "Failure";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/history/MobileWordsWriteResult$Success;", "Lcom/wispr/history/MobileWordsWriteResult;", "serverTotal", "", "<init>", "(Ljava/lang/Integer;)V", "getServerTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/wispr/history/MobileWordsWriteResult$Success;", "equals", "", "other", "", "hashCode", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Success implements MobileWordsWriteResult {
        private final Integer serverTotal;

        public Success(Integer num) {
            this.serverTotal = num;
        }

        public static /* synthetic */ Success copy$default(Success success, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = success.serverTotal;
            }
            return success.copy(num);
        }

        /* renamed from: component1, reason: from getter */
        public final Integer getServerTotal() {
            return this.serverTotal;
        }

        public final Success copy(Integer serverTotal) {
            return new Success(serverTotal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m14858c(this.serverTotal, ((Success) other).serverTotal);
        }

        public final Integer getServerTotal() {
            return this.serverTotal;
        }

        public int hashCode() {
            Integer num = this.serverTotal;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "Success(serverTotal=" + this.serverTotal + ")";
        }
    }
}

// ===== FILE: com/wispr/history/MobileWordsWriteResultKt.java =====
package com.wispr.history;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\u0010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"MOBILE_WORDS_THIS_WEEK_KEY", "", "parseMobileWordsTotal", "", CustomerIOPushNotificationHandler.BODY_KEY, "", "(Ljava/lang/Object;)Ljava/lang/Integer;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MobileWordsWriteResultKt {
    public static final String MOBILE_WORDS_THIS_WEEK_KEY = "mobile_words_this_week";

    public static final Integer parseMobileWordsTotal(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(MOBILE_WORDS_THIS_WEEK_KEY) : null;
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }
}
