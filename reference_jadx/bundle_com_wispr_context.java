
// ===== FILE: com/wispr/context/ExtractAsrWordsInteractor$extractAsrWords$1.java =====
package com.wispr.context;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.context.ExtractAsrWordsInteractor", m19201f = "ExtractAsrWordsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE}, m19203m = "extractAsrWords", m19204v = 2)
/* loaded from: classes2.dex */
public final class ExtractAsrWordsInteractor$extractAsrWords$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExtractAsrWordsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractAsrWordsInteractor$extractAsrWords$1(ExtractAsrWordsInteractor extractAsrWordsInteractor, nv0<? super ExtractAsrWordsInteractor$extractAsrWords$1> nv0Var) {
        super(nv0Var);
        this.this$0 = extractAsrWordsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.extractAsrWords(null, this);
    }
}

// ===== FILE: com/wispr/context/ExtractAsrWordsInteractor.java =====
package com.wispr.context;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.LLMApi;
import com.wispr.flow.openapi.models.ExtractASRWordsRequest;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import p000.C2467i5;
import p000.db0;
import p000.fn1;
import p000.jk5;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.ok0;
import p000.ra0;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R?\u0010\u0018\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013 \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/context/ExtractAsrWordsInteractor;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "textboxText", "", "extractAsrWords", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/flow/openapi/apis/LLMApi;", "llmApi$delegate", "Ly63;", "getLlmApi", "()Lcom/wispr/flow/openapi/apis/LLMApi;", "llmApi", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/context/ExtractAsrWordsResponse;", "kotlin.jvm.PlatformType", "responseAdapter$delegate", "getResponseAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "responseAdapter", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ExtractAsrWordsInteractor {
    private final AuthenticatorRepository authenticatorRepository;

    /* renamed from: llmApi$delegate, reason: from kotlin metadata */
    private final y63 llmApi;

    /* renamed from: responseAdapter$delegate, reason: from kotlin metadata */
    private final y63 responseAdapter;

    public ExtractAsrWordsInteractor(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        C2467i5 c2467i5 = new C2467i5(26);
        c2467i5.f21241e = this;
        VarHandle.storeStoreFence();
        this.llmApi = C3243a.m14746b(c2467i5);
        this.responseAdapter = C3243a.m14746b(new fn1(4));
    }

    private final LLMApi getLlmApi() {
        return (LLMApi) this.llmApi.getF27288d();
    }

    private final JsonAdapter<ExtractAsrWordsResponse> getResponseAdapter() {
        return (JsonAdapter) this.responseAdapter.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LLMApi llmApi_delegate$lambda$0(ExtractAsrWordsInteractor extractAsrWordsInteractor) {
        y54 y54Var = new y54();
        y54Var.m21169a(extractAsrWordsInteractor.authenticatorRepository.getAuthInterceptor());
        return (LLMApi) new jk5(y54Var, null, false, null, 14, null).m14250a(LLMApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter responseAdapter_delegate$lambda$0() {
        ArrayList arrayList = new ArrayList();
        C1694g c1694g = new C1694g();
        c1694g.f11442b = new ThreadLocal();
        c1694g.f11443c = new LinkedHashMap();
        int size = arrayList.size();
        ArrayList arrayList2 = C1694g.f11440d;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        c1694g.f11441a = Collections.unmodifiableList(arrayList3);
        VarHandle.storeStoreFence();
        return c1694g.m4969a(ExtractAsrWordsResponse.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractAsrWords(String str, nv0<? super List<String>> nv0Var) {
        ExtractAsrWordsInteractor$extractAsrWords$1 extractAsrWordsInteractor$extractAsrWords$1;
        int i;
        n55 n55Var;
        String str2;
        List split$default;
        if (nv0Var instanceof ExtractAsrWordsInteractor$extractAsrWords$1) {
            extractAsrWordsInteractor$extractAsrWords$1 = (ExtractAsrWordsInteractor$extractAsrWords$1) nv0Var;
            int i2 = extractAsrWordsInteractor$extractAsrWords$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                extractAsrWordsInteractor$extractAsrWords$1.label = i2 - Integer.MIN_VALUE;
                Object obj = extractAsrWordsInteractor$extractAsrWords$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = extractAsrWordsInteractor$extractAsrWords$1.label;
                ExtractAsrWordsResponse extractAsrWordsResponse = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    LLMApi llmApi = getLlmApi();
                    ExtractASRWordsRequest extractASRWordsRequest = new ExtractASRWordsRequest(str);
                    extractAsrWordsInteractor$extractAsrWords$1.L$0 = null;
                    extractAsrWordsInteractor$extractAsrWords$1.label = 1;
                    obj = llmApi.extractAsrWords(extractASRWordsRequest, extractAsrWordsInteractor$extractAsrWords$1);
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
                    String tag = KotlinExtensionKt.tag(this);
                    o55 o55Var = n55Var.f31929a;
                    FlowLoggerKt.loge$default(tag, "extractAsrWords API failed: HTTP " + o55Var.f33015v + " " + o55Var.f33014i, (Throwable) null, 4, (Object) null);
                    return EmptyList.f27311d;
                }
                try {
                    extractAsrWordsResponse = getResponseAdapter().fromJsonValue(n55Var.f31930b);
                } catch (Exception e) {
                    db0.m9174x("Failed to parse extractAsrWords response: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
                }
                if (extractAsrWordsResponse == null || (str2 = extractAsrWordsResponse.getContent()) == null) {
                    str2 = "";
                }
                if (StringsKt.m15169N(str2) || str2.equals("<empty>")) {
                    FlowLoggerKt.logi(KotlinExtensionKt.tag(this), "Extracted 0 proper nouns");
                    return EmptyList.f27311d;
                }
                split$default = StringsKt__StringsKt.split$default(str2, new String[]{","}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(ok0.m17613p(split$default, 10));
                Iterator it = split$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.m15189h0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!StringsKt.m15169N((String) next)) {
                        arrayList2.add(next);
                    }
                }
                int size = arrayList2.size();
                ArrayList arrayList3 = arrayList2;
                if (size > 1) {
                    arrayList3 = CollectionsKt.m14753J(1, arrayList2);
                }
                FlowLoggerKt.logi(KotlinExtensionKt.tag(this), "Extracted " + arrayList3.size() + " proper nouns");
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Extracted proper nouns: " + arrayList3.size());
                return arrayList3;
            }
        }
        extractAsrWordsInteractor$extractAsrWords$1 = new ExtractAsrWordsInteractor$extractAsrWords$1(this, nv0Var);
        Object obj2 = extractAsrWordsInteractor$extractAsrWords$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = extractAsrWordsInteractor$extractAsrWords$1.label;
        ExtractAsrWordsResponse extractAsrWordsResponse2 = null;
        if (i != 0) {
        }
        n55Var = (n55) obj2;
        if (n55Var.f31929a.f33011U) {
        }
    }
}

// ===== FILE: com/wispr/context/ExtractAsrWordsInteractor_Factory.java =====
package com.wispr.context;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class ExtractAsrWordsInteractor_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private ExtractAsrWordsInteractor_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static ExtractAsrWordsInteractor_Factory create(xw4 xw4Var) {
        return new ExtractAsrWordsInteractor_Factory(xw4Var);
    }

    public static ExtractAsrWordsInteractor newInstance(AuthenticatorRepository authenticatorRepository) {
        return new ExtractAsrWordsInteractor(authenticatorRepository);
    }

    @Override // p000.yw4
    public ExtractAsrWordsInteractor get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/context/ExtractAsrWordsResponse.java =====
package com.wispr.context;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.hv2;
import p000.yu2;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J!\u0010\r\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/context/ExtractAsrWordsResponse;", "", "content", "", "Lcom/squareup/moshi/Json;", "name", "<init>", "(Ljava/lang/String;)V", "getContent$annotations", "()V", "getContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class ExtractAsrWordsResponse {
    private final String content;

    public /* synthetic */ ExtractAsrWordsResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ ExtractAsrWordsResponse copy$default(ExtractAsrWordsResponse extractAsrWordsResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extractAsrWordsResponse.content;
        }
        return extractAsrWordsResponse.copy(str);
    }

    @yu2(name = "content")
    public static /* synthetic */ void getContent$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final ExtractAsrWordsResponse copy(@yu2(name = "content") String content) {
        content.getClass();
        return new ExtractAsrWordsResponse(content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExtractAsrWordsResponse) && Intrinsics.m14858c(this.content, ((ExtractAsrWordsResponse) other).content);
    }

    public final String getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return db0.m9160j("ExtractAsrWordsResponse(content=", this.content, ")");
    }

    public ExtractAsrWordsResponse(@yu2(name = "content") String str) {
        str.getClass();
        this.content = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExtractAsrWordsResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}

// ===== FILE: com/wispr/context/GeneratedJsonAdapter.java =====
package com.wispr.context;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/context/ExtractAsrWordsResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/context/ExtractAsrWordsResponse;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/context/ExtractAsrWordsResponse;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/context/ExtractAsrWordsResponse;)V", "Luw2;", "options", "Luw2;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.context.ExtractAsrWordsResponseJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<ExtractAsrWordsResponse> {
    private volatile Constructor<ExtractAsrWordsResponse> constructorRef;
    private final uw2 options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a("content");
        this.stringAdapter = c1694g.m4971c(String.class, EmptySet.f27313d, "content");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public ExtractAsrWordsResponse fromJson(vw2 reader) {
        reader.getClass();
        reader.mo14452g();
        String str = null;
        int i = -1;
        while (reader.mo14427D()) {
            int mo14429H0 = reader.mo14429H0(this.options);
            if (mo14429H0 == -1) {
                reader.mo14431J0();
                reader.mo14433K0();
            } else if (mo14429H0 == 0) {
                str = this.stringAdapter.fromJson(reader);
                if (str == null) {
                    throw fl6.m10583m("content", "content", reader);
                }
                i = -2;
            } else {
                continue;
            }
        }
        reader.mo14455w();
        if (i == -2) {
            str.getClass();
            return new ExtractAsrWordsResponse(str);
        }
        Constructor<ExtractAsrWordsResponse> constructor = this.constructorRef;
        if (constructor == null) {
            constructor = ExtractAsrWordsResponse.class.getDeclaredConstructor(String.class, Integer.TYPE, fl6.f18212c);
            this.constructorRef = constructor;
            constructor.getClass();
        }
        ExtractAsrWordsResponse newInstance = constructor.newInstance(str, Integer.valueOf(i), null);
        newInstance.getClass();
        return newInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, ExtractAsrWordsResponse value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K("content");
        this.stringAdapter.toJson(writer, (ox2) value_.getContent());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(45);
        sb.append("GeneratedJsonAdapter(ExtractAsrWordsResponse)");
        return sb.toString();
    }
}
