
// ===== FILE: com/wispr/flow/openapi/infrastructure/ApiClient.java =====
package com.wispr.flow.openapi.infrastructure;

import com.squareup.moshi.C1694g;
import com.wispr.flow.openapi.auth.ApiKeyAuth;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor$Level;
import p000.C3680sj;
import p000.C3709t8;
import p000.C3745u6;
import p000.a70;
import p000.aa2;
import p000.db0;
import p000.eb0;
import p000.hb0;
import p000.l61;
import p000.oq2;
import p000.qv3;
import p000.rv0;
import p000.sh2;
import p000.u65;
import p000.xp5;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 E2\u00020\u0001:\u0001EBS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010B7\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001d\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0017\"\u0006\b\u0001\u0010\u0018\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00192\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0002\b\u001bH\u0082\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(¢\u0006\u0004\b*\u0010+R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00100R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00100R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020 018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u00104\u001a\u0004\b5\u00106\"\u0004\b%\u00107R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010:\u001a\u0004\bC\u0010@¨\u0006F"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/ApiClient;", "", "", "baseUrl", "Ly54;", "okHttpClientBuilder", "Lqv3;", "serializerBuilder", "Leb0;", "callFactory", "", "Lhb0;", "callAdapterFactories", "Lrv0;", "converterFactories", "<init>", "(Ljava/lang/String;Ly54;Lqv3;Leb0;Ljava/util/List;Ljava/util/List;)V", "", "authNames", "(Ljava/lang/String;Ly54;Lqv3;[Ljava/lang/String;)V", "", "normalizeBaseUrl", "()V", "T", "U", "", "Lkotlin/Function1;", "Lrq1;", "callback", "runOnFirst", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)V", "authName", "Loq2;", "authorization", "addAuthorization", "(Ljava/lang/String;Loq2;)Lcom/wispr/flow/openapi/infrastructure/ApiClient;", "logger", "setLogger", "(Lkotlin/jvm/functions/Function1;)Lcom/wispr/flow/openapi/infrastructure/ApiClient;", "S", "Ljava/lang/Class;", "serviceClass", "createService", "(Ljava/lang/Class;)Ljava/lang/Object;", "Ljava/lang/String;", "Ly54;", "Lqv3;", "Leb0;", "Ljava/util/List;", "", "apiAuthorizations", "Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;", "getLogger", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Lu65;", "retrofitBuilder$delegate", "Ly63;", "getRetrofitBuilder", "()Lu65;", "retrofitBuilder", "clientBuilder$delegate", "getClientBuilder", "()Ly54;", "clientBuilder", "defaultClientBuilder$delegate", "getDefaultClientBuilder", "defaultClientBuilder", "Companion", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ApiClient {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String baseUrlKey = "com.wispr.flow.openapi.baseUrl";
    private static final y63 defaultBasePath$delegate = C3243a.m14746b(new C3745u6(18));
    private final Map<String, oq2> apiAuthorizations;
    private String baseUrl;
    private final List<hb0> callAdapterFactories;
    private final eb0 callFactory;

    /* renamed from: clientBuilder$delegate, reason: from kotlin metadata */
    private final y63 clientBuilder;
    private final List<rv0> converterFactories;

    /* renamed from: defaultClientBuilder$delegate, reason: from kotlin metadata */
    private final y63 defaultClientBuilder;
    private Function1<? super String, Unit> logger;
    private final y54 okHttpClientBuilder;

    /* renamed from: retrofitBuilder$delegate, reason: from kotlin metadata */
    private final y63 retrofitBuilder;
    private final qv3 serializerBuilder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ApiClient(String str, y54 y54Var, qv3 qv3Var, String[] strArr) {
        this(str, y54Var, qv3Var, null, null, null, 56, null);
        ApiKeyAuth apiKeyAuth;
        str.getClass();
        qv3Var.getClass();
        strArr.getClass();
        for (String str2 : strArr) {
            int hashCode = str2.hashCode();
            if (hashCode != -2089116267) {
                if (hashCode != 299050226) {
                    if (hashCode == 1331701386 && str2.equals("PylonWebhookKey")) {
                        apiKeyAuth = new ApiKeyAuth("header", "X-Pylon-Webhook-Key", null, 4, null);
                        addAuthorization(str2, apiKeyAuth);
                    }
                    l61.m15839i(db0.m9160j("auth name ", str2, " not found in available auth names"));
                    throw null;
                }
                if (!str2.equals("APIKeyHeader")) {
                    l61.m15839i(db0.m9160j("auth name ", str2, " not found in available auth names"));
                    throw null;
                }
                apiKeyAuth = new ApiKeyAuth("header", "X-API-Key", null, 4, null);
                addAuthorization(str2, apiKeyAuth);
            } else {
                if (!str2.equals("ApiKeyHeaderPatched")) {
                    l61.m15839i(db0.m9160j("auth name ", str2, " not found in available auth names"));
                    throw null;
                }
                apiKeyAuth = new ApiKeyAuth("header", "Authorization", null, 4, null);
                addAuthorization(str2, apiKeyAuth);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y54 clientBuilder_delegate$lambda$0(ApiClient apiClient) {
        y54 y54Var = apiClient.okHttpClientBuilder;
        return y54Var == null ? apiClient.getDefaultClientBuilder() : y54Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String defaultBasePath_delegate$lambda$0() {
        return System.getProperties().getProperty(baseUrlKey, "http://localhost");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y54 defaultClientBuilder_delegate$lambda$0(ApiClient apiClient) {
        y54 m17616a = new OkHttpClient().m17616a();
        C3709t8 c3709t8 = new C3709t8(1);
        c3709t8.f38328e = apiClient;
        VarHandle.storeStoreFence();
        sh2 sh2Var = new sh2(c3709t8);
        sh2Var.f37578d = HttpLoggingInterceptor$Level.f33588i;
        m17616a.f43046c.add(sh2Var);
        return m17616a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void defaultClientBuilder_delegate$lambda$0$0(ApiClient apiClient, String str) {
        str.getClass();
        Function1<? super String, Unit> function1 = apiClient.logger;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public static final String getBaseUrlKey() {
        return INSTANCE.getBaseUrlKey();
    }

    private final y54 getClientBuilder() {
        return (y54) this.clientBuilder.getF27288d();
    }

    public static final String getDefaultBasePath() {
        return INSTANCE.getDefaultBasePath();
    }

    private final y54 getDefaultClientBuilder() {
        return (y54) this.defaultClientBuilder.getF27288d();
    }

    private final u65 getRetrofitBuilder() {
        Object f27288d = this.retrofitBuilder.getF27288d();
        f27288d.getClass();
        return (u65) f27288d;
    }

    private final void normalizeBaseUrl() {
        if (C3328d.m15206m(this.baseUrl, "/", false)) {
            return;
        }
        this.baseUrl = xp5.m20980l(this.baseUrl, "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u65 retrofitBuilder_delegate$lambda$0(ApiClient apiClient) {
        u65 u65Var = new u65();
        u65Var.m19739a(apiClient.baseUrl);
        for (hb0 hb0Var : apiClient.callAdapterFactories) {
            Objects.requireNonNull(hb0Var, "factory == null");
            u65Var.f39220d.add(hb0Var);
        }
        for (rv0 rv0Var : apiClient.converterFactories) {
            Objects.requireNonNull(rv0Var, "factory == null");
            u65Var.f39219c.add(rv0Var);
        }
        return u65Var;
    }

    private final <T, U> void runOnFirst(Iterable<? extends T> iterable, Function1<? super U, Unit> function1) {
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            it.next();
            Intrinsics.m14863h();
            throw null;
        }
    }

    public final ApiClient addAuthorization(String authName, oq2 authorization) {
        authName.getClass();
        authorization.getClass();
        if (this.apiAuthorizations.containsKey(authName)) {
            l61.m15839i(db0.m9160j("auth name ", authName, " already in api authorizations"));
            return null;
        }
        this.apiAuthorizations.put(authName, authorization);
        y54 clientBuilder = getClientBuilder();
        clientBuilder.getClass();
        clientBuilder.f43046c.add(authorization);
        return this;
    }

    public final <S> S createService(Class<S> serviceClass) {
        serviceClass.getClass();
        eb0 eb0Var = this.callFactory;
        if (eb0Var == null) {
            y54 clientBuilder = getClientBuilder();
            clientBuilder.getClass();
            eb0Var = new OkHttpClient(clientBuilder);
        }
        u65 retrofitBuilder = getRetrofitBuilder();
        retrofitBuilder.getClass();
        retrofitBuilder.f39217a = eb0Var;
        return (S) retrofitBuilder.m19740b().m19988b(serviceClass);
    }

    public final Function1<String, Unit> getLogger() {
        return this.logger;
    }

    public final ApiClient setLogger(Function1<? super String, Unit> logger) {
        logger.getClass();
        this.logger = logger;
        return this;
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR!\u0010\u000e\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\b¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/ApiClient$Companion;", "", "<init>", "()V", "", "baseUrlKey", "Ljava/lang/String;", "getBaseUrlKey", "()Ljava/lang/String;", "getBaseUrlKey$annotations", "defaultBasePath$delegate", "Ly63;", "getDefaultBasePath", "getDefaultBasePath$annotations", "defaultBasePath", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getBaseUrlKey$annotations() {
        }

        public static /* synthetic */ void getDefaultBasePath$annotations() {
        }

        public final String getBaseUrlKey() {
            return ApiClient.baseUrlKey;
        }

        public final String getDefaultBasePath() {
            Object f27288d = ApiClient.defaultBasePath$delegate.getF27288d();
            f27288d.getClass();
            return (String) f27288d;
        }

        private Companion() {
        }
    }

    /* renamed from: setLogger, reason: collision with other method in class */
    public final void m22762setLogger(Function1<? super String, Unit> function1) {
        this.logger = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApiClient(String str, y54 y54Var, qv3 qv3Var, eb0 eb0Var, List<? extends hb0> list, List<? extends rv0> list2) {
        str.getClass();
        qv3Var.getClass();
        list.getClass();
        list2.getClass();
        this.baseUrl = str;
        this.okHttpClientBuilder = y54Var;
        this.serializerBuilder = qv3Var;
        this.callFactory = eb0Var;
        this.callAdapterFactories = list;
        this.converterFactories = list2;
        this.apiAuthorizations = new LinkedHashMap();
        C3680sj c3680sj = new C3680sj(0);
        c3680sj.f37611e = this;
        VarHandle.storeStoreFence();
        this.retrofitBuilder = C3243a.m14746b(c3680sj);
        C3680sj c3680sj2 = new C3680sj(1);
        c3680sj2.f37611e = this;
        VarHandle.storeStoreFence();
        this.clientBuilder = C3243a.m14746b(c3680sj2);
        C3680sj c3680sj3 = new C3680sj(2);
        c3680sj3.f37611e = this;
        VarHandle.storeStoreFence();
        this.defaultClientBuilder = C3243a.m14746b(c3680sj3);
        normalizeBaseUrl();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ApiClient(String str, y54 y54Var, qv3 qv3Var, eb0 eb0Var, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, y54Var, qv3Var, eb0Var, (List<? extends hb0>) list, (List<? extends rv0>) list2);
        str = (i & 1) != 0 ? INSTANCE.getDefaultBasePath() : str;
        y54Var = (i & 2) != 0 ? null : y54Var;
        qv3Var = (i & 4) != 0 ? Serializer.getMoshiBuilder() : qv3Var;
        eb0Var = (i & 8) != 0 ? null : eb0Var;
        list = (i & 16) != 0 ? EmptyList.f27311d : list;
        if ((i & 32) != 0) {
            a70 a70Var = new a70(2);
            C1694g m18403c = qv3Var.m18403c();
            aa2 aa2Var = new aa2(1);
            aa2Var.f262b = m18403c;
            VarHandle.storeStoreFence();
            list2 = C3246b.m14801j(a70Var, aa2Var);
        }
    }

    public /* synthetic */ ApiClient(String str, y54 y54Var, qv3 qv3Var, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? INSTANCE.getDefaultBasePath() : str, (i & 2) != 0 ? null : y54Var, (i & 4) != 0 ? Serializer.getMoshiBuilder() : qv3Var, strArr);
    }

    public ApiClient() {
        this(null, null, null, null, null, null, 63, null);
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/BigDecimalAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.math.BigDecimal;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/BigDecimalAdapter;", "", "<init>", "()V", "toJson", "", "value", "Ljava/math/BigDecimal;", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BigDecimalAdapter {
    @e52
    public final BigDecimal fromJson(String value) {
        value.getClass();
        return new BigDecimal(value);
    }

    @v96
    public final String toJson(BigDecimal value) {
        value.getClass();
        String plainString = value.toPlainString();
        plainString.getClass();
        return plainString;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/BigIntegerAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.math.BigInteger;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/BigIntegerAdapter;", "", "<init>", "()V", "toJson", "", "value", "Ljava/math/BigInteger;", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BigIntegerAdapter {
    @e52
    public final BigInteger fromJson(String value) {
        value.getClass();
        return new BigInteger(value);
    }

    @v96
    public final String toJson(BigInteger value) {
        value.getClass();
        String bigInteger = value.toString();
        bigInteger.getClass();
        return bigInteger;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/ByteArrayAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import kotlin.Metadata;
import kotlin.text.Charsets;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/ByteArrayAdapter;", "", "<init>", "()V", "toJson", "", "data", "", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ByteArrayAdapter {
    @e52
    public final byte[] fromJson(String data) {
        data.getClass();
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    @v96
    public final String toJson(byte[] data) {
        data.getClass();
        return new String(data, Charsets.UTF_8);
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/CollectionFormats.java =====
package com.wispr.flow.openapi.infrastructure;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats;", "", "<init>", "()V", "CSVParams", "SSVParams", "TSVParams", "PIPESParams", "SPACEParams", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CollectionFormats {

    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$SPACEParams;", "Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$SSVParams;", "<init>", "()V", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class SPACEParams extends SSVParams {
        public SPACEParams() {
            super(new String[0]);
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\n\u0010\t\u001a\u00020\u0004H\u0096\u0080\u0004¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$PIPESParams;", "Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$CSVParams;", "params", "", "", "<init>", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "toString", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PIPESParams extends CSVParams {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PIPESParams(String... strArr) {
            super((String[]) Arrays.copyOf(strArr, strArr.length));
            strArr.getClass();
        }

        @Override // com.wispr.flow.openapi.infrastructure.CollectionFormats.CSVParams
        public String toString() {
            return CollectionsKt.m14762S(getParams(), "|", null, null, null, 62);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PIPESParams(List<String> list) {
            super(list);
            list.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\n\u0010\t\u001a\u00020\u0004H\u0096\u0080\u0004¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$SSVParams;", "Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$CSVParams;", "params", "", "", "<init>", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "toString", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static class SSVParams extends CSVParams {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SSVParams(String... strArr) {
            super((String[]) Arrays.copyOf(strArr, strArr.length));
            strArr.getClass();
        }

        @Override // com.wispr.flow.openapi.infrastructure.CollectionFormats.CSVParams
        public String toString() {
            return CollectionsKt.m14762S(getParams(), " ", null, null, null, 62);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SSVParams(List<String> list) {
            super(list);
            list.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\n\u0010\t\u001a\u00020\u0004H\u0096\u0080\u0004¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$TSVParams;", "Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$CSVParams;", "params", "", "", "<init>", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "toString", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class TSVParams extends CSVParams {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TSVParams(String... strArr) {
            super((String[]) Arrays.copyOf(strArr, strArr.length));
            strArr.getClass();
        }

        @Override // com.wispr.flow.openapi.infrastructure.CollectionFormats.CSVParams
        public String toString() {
            return CollectionsKt.m14762S(getParams(), "\t", null, null, null, 62);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TSVParams(List<String> list) {
            super(list);
            list.getClass();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\n\u0010\f\u001a\u00020\u0004H\u0096\u0080\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006¨\u0006\r"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/CollectionFormats$CSVParams;", "", "params", "", "", "<init>", "(Ljava/util/List;)V", "", "([Ljava/lang/String;)V", "getParams", "()Ljava/util/List;", "setParams", "toString", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static class CSVParams {
        private List<String> params;

        public CSVParams(String... strArr) {
            strArr.getClass();
            this.params = C3246b.m14801j(Arrays.copyOf(strArr, strArr.length));
        }

        public final List<String> getParams() {
            return this.params;
        }

        public final void setParams(List<String> list) {
            list.getClass();
            this.params = list;
        }

        public String toString() {
            return CollectionsKt.m14762S(this.params, ",", null, null, null, 62);
        }

        public CSVParams(List<String> list) {
            list.getClass();
            this.params = list;
        }
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/FileAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.io.File;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007b\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/FileAdapter;", "", "<init>", "()V", "toJson", "", "file", "Ljava/io/File;", "Lcom/squareup/moshi/ToJson;", "fromJson", "s", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FileAdapter {
    @e52
    public final File fromJson(String s) {
        s.getClass();
        return new File(s);
    }

    @v96
    public final String toJson(File file) {
        file.getClass();
        String path = file.getPath();
        path.getClass();
        return path;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/LocalDateAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/LocalDateAdapter;", "", "<init>", "()V", "toJson", "", "value", "Ljava/time/LocalDate;", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDateAdapter {
    @e52
    public final LocalDate fromJson(String value) {
        value.getClass();
        LocalDate parse = LocalDate.parse(value, DateTimeFormatter.ISO_LOCAL_DATE);
        parse.getClass();
        return parse;
    }

    @v96
    public final String toJson(LocalDate value) {
        value.getClass();
        String format = DateTimeFormatter.ISO_LOCAL_DATE.format(value);
        format.getClass();
        return format;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/LocalDateTimeAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/LocalDateTimeAdapter;", "", "<init>", "()V", "toJson", "", "value", "Ljava/time/LocalDateTime;", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LocalDateTimeAdapter {
    @e52
    public final LocalDateTime fromJson(String value) {
        value.getClass();
        LocalDateTime parse = LocalDateTime.parse(value, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        parse.getClass();
        return parse;
    }

    @v96
    public final String toJson(LocalDateTime value) {
        value.getClass();
        String format = DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(value);
        format.getClass();
        return format;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/OffsetDateTimeAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007b\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/OffsetDateTimeAdapter;", "", "<init>", "()V", "toJson", "", "value", "Ljava/time/OffsetDateTime;", "Lcom/squareup/moshi/ToJson;", "fromJson", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class OffsetDateTimeAdapter {
    @e52
    public final OffsetDateTime fromJson(String value) {
        value.getClass();
        OffsetDateTime parse = OffsetDateTime.parse(value, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        parse.getClass();
        return parse;
    }

    @v96
    public final String toJson(OffsetDateTime value) {
        value.getClass();
        String format = DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(value);
        format.getClass();
        return format;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/ResponseExtKt.java =====
package com.wispr.flow.openapi.infrastructure;

import com.squareup.moshi.JsonDataException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.n55;
import p000.qv3;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u0006\u0012\u0002\b\u00030\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14736d2 = {"T", "Ln55;", "Lqv3;", "serializerBuilder", "getErrorResponse", "(Ln55;Lqv3;)Ljava/lang/Object;", "org.openapitools:openapi"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ResponseExtKt {
    public static final <T> T getErrorResponse(n55<?> n55Var, qv3 qv3Var) throws JsonDataException {
        n55Var.getClass();
        qv3Var.getClass();
        qv3Var.m18403c();
        Intrinsics.m14863h();
        throw null;
    }

    public static Object getErrorResponse$default(n55 n55Var, qv3 qv3Var, int i, Object obj) throws JsonDataException {
        if ((i & 1) != 0) {
            qv3Var = Serializer.getMoshiBuilder();
        }
        n55Var.getClass();
        qv3Var.getClass();
        qv3Var.m18403c();
        Intrinsics.m14863h();
        throw null;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/Serializer.java =====
package com.wispr.flow.openapi.infrastructure;

import com.squareup.moshi.C1694g;
import kotlin.C3243a;
import kotlin.Metadata;
import p000.c85;
import p000.d43;
import p000.qv3;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR!\u0010\u0010\u001a\u00020\n8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/Serializer;", "", "<init>", "()V", "Lqv3;", "moshiBuilder", "Lqv3;", "getMoshiBuilder", "()Lqv3;", "getMoshiBuilder$annotations", "Lcom/squareup/moshi/g;", "moshi$delegate", "Ly63;", "getMoshi", "()Lcom/squareup/moshi/g;", "getMoshi$annotations", "moshi", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class Serializer {
    public static final Serializer INSTANCE = new Serializer();

    /* renamed from: moshi$delegate, reason: from kotlin metadata */
    private static final y63 moshi;
    private static final qv3 moshiBuilder;

    static {
        qv3 qv3Var = new qv3();
        qv3Var.m18402b(new OffsetDateTimeAdapter());
        qv3Var.m18402b(new LocalDateTimeAdapter());
        qv3Var.m18402b(new LocalDateAdapter());
        qv3Var.m18402b(new UUIDAdapter());
        qv3Var.m18402b(new ByteArrayAdapter());
        qv3Var.m18402b(new URIAdapter());
        qv3Var.m18401a(new d43(0));
        qv3Var.m18402b(new BigDecimalAdapter());
        qv3Var.m18402b(new BigIntegerAdapter());
        moshiBuilder = qv3Var;
        moshi = C3243a.m14746b(new c85(20));
    }

    private Serializer() {
    }

    public static final C1694g getMoshi() {
        Object f27288d = moshi.getF27288d();
        f27288d.getClass();
        return (C1694g) f27288d;
    }

    public static /* synthetic */ void getMoshi$annotations() {
    }

    public static final qv3 getMoshiBuilder() {
        return moshiBuilder;
    }

    public static /* synthetic */ void getMoshiBuilder$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1694g moshi_delegate$lambda$0() {
        return moshiBuilder.m18403c();
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/URIAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.net.URI;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007b\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/URIAdapter;", "", "<init>", "()V", "toJson", "", "uri", "Ljava/net/URI;", "Lcom/squareup/moshi/ToJson;", "fromJson", "s", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class URIAdapter {
    @e52
    public final URI fromJson(String s) {
        s.getClass();
        URI create = URI.create(s);
        create.getClass();
        return create;
    }

    @v96
    public final String toJson(URI uri) {
        uri.getClass();
        String uri2 = uri.toString();
        uri2.getClass();
        return uri2;
    }
}

// ===== FILE: com/wispr/flow/openapi/infrastructure/UUIDAdapter.java =====
package com.wispr.flow.openapi.infrastructure;

import java.util.UUID;
import kotlin.Metadata;
import p000.e52;
import p000.v96;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007b\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flow/openapi/infrastructure/UUIDAdapter;", "", "<init>", "()V", "toJson", "", "uuid", "Ljava/util/UUID;", "Lcom/squareup/moshi/ToJson;", "fromJson", "s", "Lcom/squareup/moshi/FromJson;", "org.openapitools:openapi"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UUIDAdapter {
    @e52
    public final UUID fromJson(String s) {
        s.getClass();
        UUID fromString = UUID.fromString(s);
        fromString.getClass();
        return fromString;
    }

    @v96
    public final String toJson(UUID uuid) {
        uuid.getClass();
        String uuid2 = uuid.toString();
        uuid2.getClass();
        return uuid2;
    }
}
