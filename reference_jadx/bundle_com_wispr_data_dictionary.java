
// ===== FILE: com/wispr/data/dictionary/DictionaryAdapters.java =====
package com.wispr.data.dictionary;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import java.util.List;
import kotlin.C3243a;
import kotlin.Metadata;
import p000.dl6;
import p000.fl6;
import p000.qk5;
import p000.qy0;
import p000.xe4;
import p000.y63;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RW\u0010\f\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0005 \u0007*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bRW\u0010\u0010\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r \u0007*\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00050\u0005 \u0007*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r \u0007*\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryAdapters;", "", "<init>", "()V", "Lcom/squareup/moshi/JsonAdapter;", "", "Lcom/wispr/data/dictionary/PersonalDictionaryResponse;", "kotlin.jvm.PlatformType", "personalListAdapter$delegate", "Ly63;", "getPersonalListAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "personalListAdapter", "Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "teamListAdapter$delegate", "getTeamListAdapter", "teamListAdapter", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryAdapters {
    public static final DictionaryAdapters INSTANCE = new DictionaryAdapters();

    /* renamed from: personalListAdapter$delegate, reason: from kotlin metadata */
    private static final y63 personalListAdapter = C3243a.m14746b(new qy0(16));

    /* renamed from: teamListAdapter$delegate, reason: from kotlin metadata */
    private static final y63 teamListAdapter = C3243a.m14746b(new qy0(17));

    private DictionaryAdapters() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter personalListAdapter_delegate$lambda$0() {
        C1694g m18317b = qk5.f35633a.m18317b();
        dl6 m20877p = xe4.m20877p(List.class, PersonalDictionaryResponse.class);
        m18317b.getClass();
        return m18317b.m4971c(m20877p, fl6.f18210a, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonAdapter teamListAdapter_delegate$lambda$0() {
        C1694g m18317b = qk5.f35633a.m18317b();
        dl6 m20877p = xe4.m20877p(List.class, TeamDictionaryResponse.class);
        m18317b.getClass();
        return m18317b.m4971c(m20877p, fl6.f18210a, null);
    }

    public final JsonAdapter<List<PersonalDictionaryResponse>> getPersonalListAdapter() {
        return (JsonAdapter) personalListAdapter.getF27288d();
    }

    public final JsonAdapter<List<TeamDictionaryResponse>> getTeamListAdapter() {
        return (JsonAdapter) teamListAdapter.getF27288d();
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryApiProvider.java =====
package com.wispr.data.dictionary;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.DictionaryApi;
import kotlin.Metadata;
import p000.jk5;
import p000.r96;
import p000.y54;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\u0002\b\f¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryApiProvider;", "", "authenticatorRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "Ljavax/inject/Inject;", r96.C3625b.API, "Lcom/wispr/flow/openapi/apis/DictionaryApi;", "getApi", "()Lcom/wispr/flow/openapi/apis/DictionaryApi;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryApiProvider {
    private final DictionaryApi api;

    public DictionaryApiProvider(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        y54 y54Var = new y54();
        y54Var.m21169a(authenticatorRepository.getAuthInterceptor());
        this.api = (DictionaryApi) new jk5(y54Var, null, false, null, 14, null).m14250a(DictionaryApi.class);
    }

    public final DictionaryApi getApi() {
        return this.api;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryApiProvider_Factory.java =====
package com.wispr.data.dictionary;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class DictionaryApiProvider_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private DictionaryApiProvider_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static DictionaryApiProvider_Factory create(xw4 xw4Var) {
        return new DictionaryApiProvider_Factory(xw4Var);
    }

    public static DictionaryApiProvider newInstance(AuthenticatorRepository authenticatorRepository) {
        return new DictionaryApiProvider(authenticatorRepository);
    }

    @Override // p000.yw4
    public DictionaryApiProvider get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryFilter.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryFilter;", "", "<init>", "(Ljava/lang/String;I)V", "All", "Personal", "SharedWithTeam", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryFilter {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictionaryFilter[] $VALUES;
    public static final DictionaryFilter All = new DictionaryFilter("All", 0);
    public static final DictionaryFilter Personal = new DictionaryFilter("Personal", 1);
    public static final DictionaryFilter SharedWithTeam = new DictionaryFilter("SharedWithTeam", 2);

    private static final /* synthetic */ DictionaryFilter[] $values() {
        return new DictionaryFilter[]{All, Personal, SharedWithTeam};
    }

    static {
        DictionaryFilter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictionaryFilter(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictionaryFilter valueOf(String str) {
        return (DictionaryFilter) Enum.valueOf(DictionaryFilter.class, str);
    }

    public static DictionaryFilter[] values() {
        return (DictionaryFilter[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor$addWord$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryInteractor", m19201f = "DictionaryInteractor.kt", m19202l = {41}, m19203m = "addWord-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryInteractor$addWord$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryInteractor$addWord$1(DictionaryInteractor dictionaryInteractor, nv0<? super DictionaryInteractor$addWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22672addWord0E7RQCE = this.this$0.m22672addWord0E7RQCE(null, null, this);
        return m22672addWord0E7RQCE == CoroutineSingletons.f27361d ? m22672addWord0E7RQCE : Result.m14742a(m22672addWord0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor$deleteWord$1.java =====
package com.wispr.data.dictionary;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryInteractor", m19201f = "DictionaryInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LATVIAN_VALUE}, m19203m = "deleteWord-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryInteractor$deleteWord$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryInteractor$deleteWord$1(DictionaryInteractor dictionaryInteractor, nv0<? super DictionaryInteractor$deleteWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22673deleteWordgIAlus = this.this$0.m22673deleteWordgIAlus(null, this);
        return m22673deleteWordgIAlus == CoroutineSingletons.f27361d ? m22673deleteWordgIAlus : Result.m14742a(m22673deleteWordgIAlus);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor$syncFromBackend$1.java =====
package com.wispr.data.dictionary;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryInteractor", m19201f = "DictionaryInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_LITHUANIAN_VALUE}, m19203m = "syncFromBackend-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryInteractor$syncFromBackend$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryInteractor$syncFromBackend$1(DictionaryInteractor dictionaryInteractor, nv0<? super DictionaryInteractor$syncFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22674syncFromBackendIoAF18A = this.this$0.m22674syncFromBackendIoAF18A(this);
        return m22674syncFromBackendIoAF18A == CoroutineSingletons.f27361d ? m22674syncFromBackendIoAF18A : Result.m14742a(m22674syncFromBackendIoAF18A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor$updateWord$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryInteractor", m19201f = "DictionaryInteractor.kt", m19202l = {44}, m19203m = "updateWord-BWLJW6A", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryInteractor$updateWord$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryInteractor$updateWord$1(DictionaryInteractor dictionaryInteractor, nv0<? super DictionaryInteractor$updateWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22675updateWordBWLJW6A = this.this$0.m22675updateWordBWLJW6A(null, null, null, this);
        return m22675updateWordBWLJW6A == CoroutineSingletons.f27361d ? m22675updateWordBWLJW6A : Result.m14742a(m22675updateWordBWLJW6A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor$validateWord$1.java =====
package com.wispr.data.dictionary;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryInteractor", m19201f = "DictionaryInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MACEDONIAN_VALUE, LanguageOuterClass.Language.LANGUAGE_ICELANDIC_VALUE}, m19203m = "validateWord", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryInteractor$validateWord$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryInteractor$validateWord$1(DictionaryInteractor dictionaryInteractor, nv0<? super DictionaryInteractor$validateWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.validateWord(null, null, this);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.snippets.SnippetsRepository;
import com.wispr.payment.interactor.PaymentInteractor;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0015J*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ2\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b \u0010!J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001f\u001a\u00020\fH\u0086@¢\u0006\u0004\b#\u0010$J&\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b(\u0010\u001dJ\u0018\u0010)\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\fH\u0086@¢\u0006\u0004\b)\u0010$J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b*\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-¨\u0006."}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryInteractor;", "", "Lcom/wispr/data/dictionary/DictionaryRepository;", "repository", "Lcom/wispr/data/snippets/SnippetsRepository;", "snippetsRepository", "Lcom/wispr/payment/interactor/PaymentInteractor;", "paymentInteractor", "<init>", "(Lcom/wispr/data/dictionary/DictionaryRepository;Lcom/wispr/data/snippets/SnippetsRepository;Lcom/wispr/payment/interactor/PaymentInteractor;)V", "Lcom/wispr/data/dictionary/DictionaryFilter;", "filter", "", "query", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeWords", "(Lcom/wispr/data/dictionary/DictionaryFilter;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", "isEnterpriseUser", "(Lnv0;)Ljava/lang/Object;", "Lkotlin/Result;", "", "syncFromBackend-IoAF18A", "syncFromBackend", "word", "replacement", "addWord-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "addWord", DiagnosticsEntry.ID_KEY, "updateWord-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "updateWord", "deleteWord-gIAlu-s", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "deleteWord", "currentWord", "Lcom/wispr/data/dictionary/WordValidationError;", "validateWord", "existsByWord", "getWordsForVocabulary", "Lcom/wispr/data/dictionary/DictionaryRepository;", "Lcom/wispr/data/snippets/SnippetsRepository;", "Lcom/wispr/payment/interactor/PaymentInteractor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryInteractor {
    private final PaymentInteractor paymentInteractor;
    private final DictionaryRepository repository;
    private final SnippetsRepository snippetsRepository;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DictionaryFilter.values().length];
            try {
                iArr[DictionaryFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DictionaryFilter.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DictionaryFilter.SharedWithTeam.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DictionaryInteractor(DictionaryRepository dictionaryRepository, SnippetsRepository snippetsRepository, PaymentInteractor paymentInteractor) {
        dictionaryRepository.getClass();
        snippetsRepository.getClass();
        paymentInteractor.getClass();
        this.repository = dictionaryRepository;
        this.snippetsRepository = snippetsRepository;
        this.paymentInteractor = paymentInteractor;
    }

    /* renamed from: addWord-0E7RQCE$default, reason: not valid java name */
    public static /* synthetic */ Object m22670addWord0E7RQCE$default(DictionaryInteractor dictionaryInteractor, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return dictionaryInteractor.m22672addWord0E7RQCE(str, str2, nv0Var);
    }

    public static /* synthetic */ Flow observeWords$default(DictionaryInteractor dictionaryInteractor, DictionaryFilter dictionaryFilter, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return dictionaryInteractor.observeWords(dictionaryFilter, str);
    }

    /* renamed from: updateWord-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m22671updateWordBWLJW6A$default(DictionaryInteractor dictionaryInteractor, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return dictionaryInteractor.m22675updateWordBWLJW6A(str, str2, str3, nv0Var);
    }

    public static /* synthetic */ Object validateWord$default(DictionaryInteractor dictionaryInteractor, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return dictionaryInteractor.validateWord(str, str2, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: addWord-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22672addWord0E7RQCE(String str, String str2, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        DictionaryInteractor$addWord$1 dictionaryInteractor$addWord$1;
        int i;
        if (nv0Var instanceof DictionaryInteractor$addWord$1) {
            dictionaryInteractor$addWord$1 = (DictionaryInteractor$addWord$1) nv0Var;
            int i2 = dictionaryInteractor$addWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryInteractor$addWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryInteractor$addWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryInteractor$addWord$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                DictionaryRepository dictionaryRepository = this.repository;
                dictionaryInteractor$addWord$1.L$0 = null;
                dictionaryInteractor$addWord$1.L$1 = null;
                dictionaryInteractor$addWord$1.label = 1;
                Object m22680addWord0E7RQCE = dictionaryRepository.m22680addWord0E7RQCE(str, str2, dictionaryInteractor$addWord$1);
                return m22680addWord0E7RQCE == coroutineSingletons ? coroutineSingletons : m22680addWord0E7RQCE;
            }
        }
        dictionaryInteractor$addWord$1 = new DictionaryInteractor$addWord$1(this, nv0Var);
        Object obj2 = dictionaryInteractor$addWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryInteractor$addWord$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: deleteWord-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22673deleteWordgIAlus(String str, nv0<? super Result<Unit>> nv0Var) {
        DictionaryInteractor$deleteWord$1 dictionaryInteractor$deleteWord$1;
        int i;
        if (nv0Var instanceof DictionaryInteractor$deleteWord$1) {
            dictionaryInteractor$deleteWord$1 = (DictionaryInteractor$deleteWord$1) nv0Var;
            int i2 = dictionaryInteractor$deleteWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryInteractor$deleteWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryInteractor$deleteWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryInteractor$deleteWord$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                DictionaryRepository dictionaryRepository = this.repository;
                dictionaryInteractor$deleteWord$1.L$0 = null;
                dictionaryInteractor$deleteWord$1.label = 1;
                Object m22681deleteWordgIAlus = dictionaryRepository.m22681deleteWordgIAlus(str, dictionaryInteractor$deleteWord$1);
                return m22681deleteWordgIAlus == coroutineSingletons ? coroutineSingletons : m22681deleteWordgIAlus;
            }
        }
        dictionaryInteractor$deleteWord$1 = new DictionaryInteractor$deleteWord$1(this, nv0Var);
        Object obj2 = dictionaryInteractor$deleteWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryInteractor$deleteWord$1.label;
        if (i == 0) {
        }
    }

    public final Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        return this.repository.existsByWord(str, nv0Var);
    }

    public final Object getWordsForVocabulary(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return this.repository.getWordsForVocabulary(nv0Var);
    }

    public final Object isEnterpriseUser(nv0<? super Boolean> nv0Var) {
        return this.paymentInteractor.isEnterpriseUser(nv0Var);
    }

    public final Flow<List<DictionaryWordEntity>> observeWords(DictionaryFilter filter, String query) {
        filter.getClass();
        query.getClass();
        String obj = StringsKt.m15189h0(query).toString();
        if (StringsKt.m15169N(obj)) {
            int i = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
            if (i == 1) {
                return this.repository.observeAll();
            }
            if (i == 2) {
                return this.repository.observePersonal();
            }
            if (i == 3) {
                return this.repository.observeTeam();
            }
            ra0.m18540d();
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
        if (i2 == 1) {
            return this.repository.searchAll(obj);
        }
        if (i2 == 2) {
            return this.repository.searchPersonal(obj);
        }
        if (i2 == 3) {
            return this.repository.searchTeam(obj);
        }
        ra0.m18540d();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: syncFromBackend-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22674syncFromBackendIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        DictionaryInteractor$syncFromBackend$1 dictionaryInteractor$syncFromBackend$1;
        int i;
        if (nv0Var instanceof DictionaryInteractor$syncFromBackend$1) {
            dictionaryInteractor$syncFromBackend$1 = (DictionaryInteractor$syncFromBackend$1) nv0Var;
            int i2 = dictionaryInteractor$syncFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryInteractor$syncFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryInteractor$syncFromBackend$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryInteractor$syncFromBackend$1.label;
                if (i == 0) {
                    if (i == 1) {
                        AbstractC3244b.m14748b(obj);
                        return ((Result) obj).f27296d;
                    }
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                DictionaryRepository dictionaryRepository = this.repository;
                dictionaryInteractor$syncFromBackend$1.label = 1;
                Object m22682syncFromBackendIoAF18A = dictionaryRepository.m22682syncFromBackendIoAF18A(dictionaryInteractor$syncFromBackend$1);
                return m22682syncFromBackendIoAF18A == coroutineSingletons ? coroutineSingletons : m22682syncFromBackendIoAF18A;
            }
        }
        dictionaryInteractor$syncFromBackend$1 = new DictionaryInteractor$syncFromBackend$1(this, nv0Var);
        Object obj2 = dictionaryInteractor$syncFromBackend$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryInteractor$syncFromBackend$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateWord-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22675updateWordBWLJW6A(String str, String str2, String str3, nv0<? super Result<Unit>> nv0Var) {
        DictionaryInteractor$updateWord$1 dictionaryInteractor$updateWord$1;
        int i;
        if (nv0Var instanceof DictionaryInteractor$updateWord$1) {
            dictionaryInteractor$updateWord$1 = (DictionaryInteractor$updateWord$1) nv0Var;
            int i2 = dictionaryInteractor$updateWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryInteractor$updateWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryInteractor$updateWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryInteractor$updateWord$1.label;
                if (i == 0) {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return ((Result) obj).f27296d;
                }
                AbstractC3244b.m14748b(obj);
                DictionaryRepository dictionaryRepository = this.repository;
                dictionaryInteractor$updateWord$1.L$0 = null;
                dictionaryInteractor$updateWord$1.L$1 = null;
                dictionaryInteractor$updateWord$1.L$2 = null;
                dictionaryInteractor$updateWord$1.label = 1;
                Object m22683updateWordBWLJW6A = dictionaryRepository.m22683updateWordBWLJW6A(str, str2, str3, dictionaryInteractor$updateWord$1);
                return m22683updateWordBWLJW6A == coroutineSingletons ? coroutineSingletons : m22683updateWordBWLJW6A;
            }
        }
        dictionaryInteractor$updateWord$1 = new DictionaryInteractor$updateWord$1(this, nv0Var);
        Object obj2 = dictionaryInteractor$updateWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryInteractor$updateWord$1.label;
        if (i == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if (r10 == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validateWord(String str, String str2, nv0<? super WordValidationError> nv0Var) {
        DictionaryInteractor$validateWord$1 dictionaryInteractor$validateWord$1;
        Object obj;
        int i;
        String obj2;
        int i2;
        String str3;
        int i3;
        if (nv0Var instanceof DictionaryInteractor$validateWord$1) {
            dictionaryInteractor$validateWord$1 = (DictionaryInteractor$validateWord$1) nv0Var;
            int i4 = dictionaryInteractor$validateWord$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dictionaryInteractor$validateWord$1.label = i4 - Integer.MIN_VALUE;
                obj = dictionaryInteractor$validateWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryInteractor$validateWord$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    obj2 = StringsKt.m15189h0(str).toString();
                    if (StringsKt.m15169N(obj2)) {
                        return WordValidationError.Empty;
                    }
                    if (obj2.length() > 60) {
                        return WordValidationError.TooLong;
                    }
                    i2 = 0;
                    if (str2 != null && str2.equalsIgnoreCase(obj2)) {
                        i2 = 1;
                    }
                    if (i2 == 0) {
                        DictionaryRepository dictionaryRepository = this.repository;
                        dictionaryInteractor$validateWord$1.L$0 = null;
                        dictionaryInteractor$validateWord$1.L$1 = null;
                        dictionaryInteractor$validateWord$1.L$2 = obj2;
                        dictionaryInteractor$validateWord$1.I$0 = i2;
                        dictionaryInteractor$validateWord$1.label = 1;
                        Object existsByWord = dictionaryRepository.existsByWord(obj2, dictionaryInteractor$validateWord$1);
                        if (existsByWord != coroutineSingletons) {
                            str3 = obj2;
                            i3 = i2;
                            obj = existsByWord;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 == 0) {
                        SnippetsRepository snippetsRepository = this.snippetsRepository;
                        dictionaryInteractor$validateWord$1.L$0 = null;
                        dictionaryInteractor$validateWord$1.L$1 = null;
                        dictionaryInteractor$validateWord$1.L$2 = null;
                        dictionaryInteractor$validateWord$1.I$0 = i2;
                        dictionaryInteractor$validateWord$1.label = 2;
                        obj = snippetsRepository.existsByWord(obj2, dictionaryInteractor$validateWord$1);
                    }
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return WordValidationError.ExistsAsSnippet;
                    }
                    return null;
                }
                i3 = dictionaryInteractor$validateWord$1.I$0;
                str3 = (String) dictionaryInteractor$validateWord$1.L$2;
                AbstractC3244b.m14748b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return WordValidationError.AlreadyExists;
                }
                i2 = i3;
                obj2 = str3;
                if (i2 == 0) {
                }
                return null;
            }
        }
        dictionaryInteractor$validateWord$1 = new DictionaryInteractor$validateWord$1(this, nv0Var);
        obj = dictionaryInteractor$validateWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryInteractor$validateWord$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryInteractor_Factory.java =====
package com.wispr.data.dictionary;

import com.wispr.data.snippets.SnippetsRepository;
import com.wispr.payment.interactor.PaymentInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class DictionaryInteractor_Factory implements xw4 {
    private final xw4 paymentInteractorProvider;
    private final xw4 repositoryProvider;
    private final xw4 snippetsRepositoryProvider;

    private DictionaryInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.repositoryProvider = xw4Var;
        this.snippetsRepositoryProvider = xw4Var2;
        this.paymentInteractorProvider = xw4Var3;
    }

    public static DictionaryInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new DictionaryInteractor_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static DictionaryInteractor newInstance(DictionaryRepository dictionaryRepository, SnippetsRepository snippetsRepository, PaymentInteractor paymentInteractor) {
        return new DictionaryInteractor(dictionaryRepository, snippetsRepository, paymentInteractor);
    }

    @Override // p000.yw4
    public DictionaryInteractor get() {
        return newInstance((DictionaryRepository) this.repositoryProvider.get(), (SnippetsRepository) this.snippetsRepositoryProvider.get(), (PaymentInteractor) this.paymentInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryItemMapperKt.java =====
package com.wispr.data.dictionary;

import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.text.C3328d;

@Metadata(m14735d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u000b"}, m14736d2 = {"toTombstoneApiItem", "Lcom/wispr/flow/openapi/models/DictionaryItem;", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "modifiedAt", "", "buildPersonalUpdatePayload", "", "existing", "newWord", "", "newReplacement", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryItemMapperKt {
    public static final List<DictionaryItem> buildPersonalUpdatePayload(DictionaryWordEntity dictionaryWordEntity, String str, String str2, long j) {
        dictionaryWordEntity.getClass();
        str.getClass();
        UUID fromString = UUID.fromString(dictionaryWordEntity.getId());
        fromString.getClass();
        UUID fromString2 = UUID.fromString(dictionaryWordEntity.getTeamDictionaryId());
        fromString2.getClass();
        DictionaryItem dictionaryItem = new DictionaryItem(fromString, str, dictionaryWordEntity.isManual(), KotlinExtensionKt.toIsoTimestamp(dictionaryWordEntity.getCreatedAt()), KotlinExtensionKt.toIsoTimestamp(j), false, dictionaryWordEntity.getFrequencyUsed(), dictionaryWordEntity.isSnippet(), fromString2, str2, null, null, dictionaryWordEntity.getSource(), null, 11264, null);
        return !C3328d.m15207n(dictionaryWordEntity.getWord(), str, false) ? C3246b.m14801j(toTombstoneApiItem(dictionaryWordEntity, j), dictionaryItem) : C3245a.m14794c(dictionaryItem);
    }

    public static final DictionaryItem toTombstoneApiItem(DictionaryWordEntity dictionaryWordEntity, long j) {
        dictionaryWordEntity.getClass();
        UUID fromString = UUID.fromString(dictionaryWordEntity.getId());
        fromString.getClass();
        UUID fromString2 = UUID.fromString(dictionaryWordEntity.getTeamDictionaryId());
        fromString2.getClass();
        return new DictionaryItem(fromString, dictionaryWordEntity.getWord(), dictionaryWordEntity.isManual(), KotlinExtensionKt.toIsoTimestamp(dictionaryWordEntity.getCreatedAt()), KotlinExtensionKt.toIsoTimestamp(j), true, dictionaryWordEntity.getFrequencyUsed(), dictionaryWordEntity.isSnippet(), fromString2, dictionaryWordEntity.getReplacement(), null, null, dictionaryWordEntity.getSource(), null, 11264, null);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$1$1$emit$1.java =====
package com.wispr.data.dictionary;

import com.wispr.data.dictionary.DictionaryRepository;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$1$1", m19201f = "DictionaryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_OCCITAN_VALUE, LanguageOuterClass.Language.LANGUAGE_AMHARIC_VALUE, LanguageOuterClass.Language.LANGUAGE_TURKMEN_VALUE}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository.C17801.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DictionaryRepository$1$1$emit$1(DictionaryRepository.C17801.AnonymousClass1<? super T> anonymousClass1, nv0<? super DictionaryRepository$1$1$emit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InterfaceC3808vu) null, (nv0<? super Unit>) this);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$addWord$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {217}, m19203m = "addWord-0E7RQCE", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$addWord$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$addWord$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$addWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22680addWord0E7RQCE = this.this$0.m22680addWord0E7RQCE(null, null, this);
        return m22680addWord0E7RQCE == CoroutineSingletons.f27361d ? m22680addWord0E7RQCE : Result.m14742a(m22680addWord0E7RQCE);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$addWord$2.java =====
package com.wispr.data.dictionary;

import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$addWord$2", m19201f = "DictionaryRepository.kt", m19202l = {245, 250, 465}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$addWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends DictionaryWordEntity>>, Object> {
    final /* synthetic */ String $replacement;
    final /* synthetic */ String $word;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$addWord$2(String str, String str2, DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$addWord$2> nv0Var) {
        super(2, nv0Var);
        this.$word = str;
        this.$replacement = str2;
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictionaryRepository$addWord$2 dictionaryRepository$addWord$2 = new DictionaryRepository$addWord$2(this.$word, this.$replacement, this.this$0, nv0Var);
        dictionaryRepository$addWord$2.L$0 = obj;
        return dictionaryRepository$addWord$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        return ((DictionaryRepository$addWord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x016a A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:10:0x0164, B:12:0x016a, B:15:0x0192, B:16:0x0198, B:22:0x0171, B:23:0x0175, B:25:0x017b), top: B:9:0x0164, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0162  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Result.Failure failure;
        DictionaryRepository dictionaryRepository;
        String str;
        DictionaryWordEntity dictionaryWordEntity;
        long j;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        String obj2;
        DictionaryWordEntity dictionaryWordEntity2;
        long j2;
        DictionaryRepository dictionaryRepository2;
        Mutex mutex;
        DictionaryRepository dictionaryRepository3;
        Mutex mutex2;
        DictionaryWordEntity dictionaryWordEntity3;
        List list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            failure = AbstractC3244b.m14747a(th);
        }
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            String str2 = this.$word;
            String str3 = this.$replacement;
            dictionaryRepository = this.this$0;
            u55 u55Var2 = Result.f27295e;
            UUID randomUUID = UUID.randomUUID();
            long currentTimeMillis = System.currentTimeMillis();
            String uuid = randomUUID.toString();
            uuid.getClass();
            String obj3 = StringsKt.m15189h0(str2).toString();
            if (str3 == null || (obj2 = StringsKt.m15189h0(str3).toString()) == null) {
                str = null;
            } else {
                if (obj2.length() == 0) {
                    obj2 = null;
                }
                str = obj2;
            }
            dictionaryWordEntity = new DictionaryWordEntity(uuid, obj3, str, null, true, DictionaryWordEntity.SOURCE_MANUAL, false, false, currentTimeMillis, currentTimeMillis, null, 0, 3272, null);
            UUID fromString = UUID.fromString(DictionaryWordEntity.EMPTY_UUID);
            fromString.getClass();
            j = currentTimeMillis;
            DictionaryItem dictionaryItem = new DictionaryItem(randomUUID, dictionaryWordEntity.getWord(), true, KotlinExtensionKt.toIsoTimestamp(currentTimeMillis), KotlinExtensionKt.toIsoTimestamp(currentTimeMillis), false, 0, false, fromString, dictionaryWordEntity.getReplacement(), null, null, DictionaryWordEntity.SOURCE_MANUAL, null, 11264, null);
            dictionaryApi = dictionaryRepository.dictionaryApi;
            List<DictionaryItem> m14794c = C3245a.m14794c(dictionaryItem);
            this.L$0 = coroutineScope;
            this.L$1 = dictionaryRepository;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = dictionaryWordEntity;
            this.J$0 = j;
            this.label = 1;
            updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(m14794c, this);
            if (updatePersonalDictionary == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    DictionaryWordEntity dictionaryWordEntity4 = (DictionaryWordEntity) this.L$6;
                    mutex2 = (Mutex) this.L$5;
                    dictionaryRepository3 = (DictionaryRepository) this.L$1;
                    AbstractC3244b.m14748b(obj);
                    dictionaryWordEntity3 = dictionaryWordEntity4;
                    try {
                        list = dictionaryRepository3.vocabularyCache;
                        if (list == null) {
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.m14858c(((DictionaryWordEntity) it.next()).getId(), dictionaryWordEntity3.getId())) {
                                        break;
                                    }
                                }
                            }
                            list = CollectionsKt.m14771b0(list, dictionaryWordEntity3);
                        } else {
                            list = null;
                        }
                        dictionaryRepository3.vocabularyCache = list;
                        mutex2.mo15605p(null);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Added dictionary word: " + dictionaryWordEntity3.getWord());
                        u55 u55Var3 = Result.f27295e;
                        failure = dictionaryWordEntity3;
                        return Result.m14742a(failure);
                    } catch (Throwable th2) {
                        mutex2.mo15605p(null);
                        throw th2;
                    }
                }
                j2 = this.J$0;
                DictionaryWordEntity dictionaryWordEntity5 = (DictionaryWordEntity) this.L$5;
                dictionaryRepository2 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryWordEntity2 = dictionaryWordEntity5;
                mutex = dictionaryRepository2.vocabularyCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository2;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = mutex;
                this.L$6 = dictionaryWordEntity2;
                this.L$7 = null;
                this.J$0 = j2;
                this.label = 3;
                if (mutex.mo15604g(this) != coroutineSingletons) {
                    dictionaryRepository3 = dictionaryRepository2;
                    mutex2 = mutex;
                    dictionaryWordEntity3 = dictionaryWordEntity2;
                    list = dictionaryRepository3.vocabularyCache;
                    if (list == null) {
                    }
                    dictionaryRepository3.vocabularyCache = list;
                    mutex2.mo15605p(null);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Added dictionary word: " + dictionaryWordEntity3.getWord());
                    u55 u55Var32 = Result.f27295e;
                    failure = dictionaryWordEntity3;
                    return Result.m14742a(failure);
                }
                return coroutineSingletons;
            }
            long j3 = this.J$0;
            dictionaryWordEntity = (DictionaryWordEntity) this.L$4;
            DictionaryRepository dictionaryRepository4 = (DictionaryRepository) this.L$1;
            AbstractC3244b.m14748b(obj);
            j = j3;
            dictionaryRepository = dictionaryRepository4;
            updatePersonalDictionary = obj;
        }
        n55 n55Var = (n55) updatePersonalDictionary;
        if (!n55Var.f31929a.f33011U) {
            throw new DictionarySyncException("Failed to add word: " + n55Var.f31929a.f33015v);
        }
        DictionaryWordDao dictionaryWordDao = dictionaryRepository.dictionaryWordDao;
        this.L$0 = coroutineScope;
        this.L$1 = dictionaryRepository;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.L$5 = dictionaryWordEntity;
        this.J$0 = j;
        this.label = 2;
        if (dictionaryWordDao.insert(dictionaryWordEntity, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        dictionaryWordEntity2 = dictionaryWordEntity;
        j2 = j;
        dictionaryRepository2 = dictionaryRepository;
        mutex = dictionaryRepository2.vocabularyCacheMutex;
        this.L$0 = coroutineScope;
        this.L$1 = dictionaryRepository2;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.L$5 = mutex;
        this.L$6 = dictionaryWordEntity2;
        this.L$7 = null;
        this.J$0 = j2;
        this.label = 3;
        if (mutex.mo15604g(this) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$deleteWord$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {326}, m19203m = "deleteWord-gIAlu-s", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$deleteWord$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$deleteWord$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$deleteWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22681deleteWordgIAlus = this.this$0.m22681deleteWordgIAlus(null, this);
        return m22681deleteWordgIAlus == CoroutineSingletons.f27361d ? m22681deleteWordgIAlus : Result.m14742a(m22681deleteWordgIAlus);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$deleteWord$2.java =====
package com.wispr.data.dictionary;

import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$deleteWord$2", m19201f = "DictionaryRepository.kt", m19202l = {328, 332, 336, 339, 345, 464}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$deleteWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $id;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$deleteWord$2(DictionaryRepository dictionaryRepository, String str, nv0<? super DictionaryRepository$deleteWord$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictionaryRepository$deleteWord$2 dictionaryRepository$deleteWord$2 = new DictionaryRepository$deleteWord$2(this.this$0, this.$id, nv0Var);
        dictionaryRepository$deleteWord$2.L$0 = obj;
        return dictionaryRepository$deleteWord$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((DictionaryRepository$deleteWord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0183, code lost:
    
        if (r1.mo15604g(r15) != r8) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0150 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01de A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f4 A[Catch: all -> 0x0206, CancellationException -> 0x0212, TryCatch #3 {CancellationException -> 0x0212, all -> 0x0206, blocks: (B:8:0x002d, B:24:0x01b6, B:31:0x01da, B:32:0x01dd, B:34:0x006c, B:36:0x016c, B:40:0x0051, B:43:0x0148, B:45:0x0150, B:49:0x01de, B:50:0x01f3, B:53:0x007d, B:55:0x00dc, B:57:0x00e4, B:61:0x0108, B:62:0x011d, B:64:0x008d, B:66:0x00b1, B:68:0x00b5, B:70:0x00bb, B:74:0x011e, B:78:0x01f4, B:79:0x0205, B:81:0x009a), top: B:2:0x0010 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        DictionaryRepository dictionaryRepository;
        String str;
        Object byId;
        DictionaryWordEntity dictionaryWordEntity;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        long j;
        String str2;
        DictionaryRepository dictionaryRepository2;
        DictionaryWordEntity dictionaryWordEntity2;
        DictionaryApi dictionaryApi2;
        Object deleteTeamDictionaryItem;
        String str3;
        DictionaryRepository dictionaryRepository3;
        DictionaryWordEntity dictionaryWordEntity3;
        n55 n55Var;
        DictionaryWordEntity dictionaryWordEntity4;
        n55 n55Var2;
        DictionaryRepository dictionaryRepository4;
        String str4;
        Mutex mutex;
        List list;
        ArrayList arrayList;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        switch (this.label) {
            case 0:
                AbstractC3244b.m14748b(obj);
                dictionaryRepository = this.this$0;
                str = this.$id;
                u55 u55Var2 = Result.f27295e;
                DictionaryWordDao dictionaryWordDao = dictionaryRepository.dictionaryWordDao;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository;
                this.L$2 = str;
                this.label = 1;
                byId = dictionaryWordDao.getById(str, this);
                if (byId == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                    throw new DictionarySyncException("Word not found: " + str);
                }
                if (dictionaryWordEntity.isTeamWord()) {
                    dictionaryApi2 = dictionaryRepository.dictionaryApi;
                    UUID fromString = UUID.fromString(str);
                    fromString.getClass();
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository;
                    this.L$2 = str;
                    this.L$3 = dictionaryWordEntity;
                    this.label = 2;
                    deleteTeamDictionaryItem = dictionaryApi2.deleteTeamDictionaryItem(fromString, this);
                    if (deleteTeamDictionaryItem != coroutineSingletons) {
                        str3 = str;
                        dictionaryRepository3 = dictionaryRepository;
                        dictionaryWordEntity3 = dictionaryWordEntity;
                        n55Var = (n55) deleteTeamDictionaryItem;
                        if (n55Var.f31929a.f33011U) {
                            throw new DictionarySyncException("Failed to delete team word: " + n55Var.f31929a.f33015v);
                        }
                        DictionaryWordDao dictionaryWordDao2 = dictionaryRepository3.dictionaryWordDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = dictionaryRepository3;
                        this.L$2 = str3;
                        this.L$3 = null;
                        this.L$4 = dictionaryWordEntity3;
                        this.label = 3;
                        str2 = str3;
                        if (DictionaryWordDao.markDeleted$default(dictionaryWordDao2, str2, 0L, this, 2, null) != coroutineSingletons) {
                            dictionaryWordEntity4 = dictionaryWordEntity3;
                            dictionaryRepository2 = dictionaryRepository3;
                            dictionaryRepository4 = dictionaryRepository2;
                            str4 = str2;
                            mutex = dictionaryRepository4.vocabularyCacheMutex;
                            this.L$0 = coroutineScope;
                            this.L$1 = dictionaryRepository4;
                            this.L$2 = str4;
                            this.L$3 = mutex;
                            this.L$4 = dictionaryWordEntity4;
                            this.L$5 = null;
                            this.label = 6;
                            break;
                        }
                    }
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    dictionaryApi = dictionaryRepository.dictionaryApi;
                    List<DictionaryItem> m14794c = C3245a.m14794c(DictionaryItemMapperKt.toTombstoneApiItem(dictionaryWordEntity, currentTimeMillis));
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository;
                    this.L$2 = str;
                    this.L$3 = dictionaryWordEntity;
                    this.J$0 = currentTimeMillis;
                    this.label = 4;
                    updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(m14794c, this);
                    if (updatePersonalDictionary != coroutineSingletons) {
                        j = currentTimeMillis;
                        str2 = str;
                        dictionaryRepository2 = dictionaryRepository;
                        dictionaryWordEntity2 = dictionaryWordEntity;
                        long j2 = j;
                        n55Var2 = (n55) updatePersonalDictionary;
                        if (n55Var2.f31929a.f33011U) {
                            throw new DictionarySyncException("Failed to delete word: " + n55Var2.f31929a.f33015v);
                        }
                        DictionaryWordDao dictionaryWordDao3 = dictionaryRepository2.dictionaryWordDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = dictionaryRepository2;
                        this.L$2 = str2;
                        this.L$3 = dictionaryWordEntity2;
                        this.L$4 = null;
                        this.J$0 = j2;
                        this.label = 5;
                        if (dictionaryWordDao3.deleteById(str2, this) != coroutineSingletons) {
                            dictionaryWordEntity4 = dictionaryWordEntity2;
                            dictionaryRepository4 = dictionaryRepository2;
                            str4 = str2;
                            mutex = dictionaryRepository4.vocabularyCacheMutex;
                            this.L$0 = coroutineScope;
                            this.L$1 = dictionaryRepository4;
                            this.L$2 = str4;
                            this.L$3 = mutex;
                            this.L$4 = dictionaryWordEntity4;
                            this.L$5 = null;
                            this.label = 6;
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                str = (String) this.L$2;
                dictionaryRepository = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                byId = obj;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                }
                break;
            case 2:
                DictionaryWordEntity dictionaryWordEntity5 = (DictionaryWordEntity) this.L$3;
                str3 = (String) this.L$2;
                DictionaryRepository dictionaryRepository5 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryWordEntity3 = dictionaryWordEntity5;
                dictionaryRepository3 = dictionaryRepository5;
                deleteTeamDictionaryItem = obj;
                n55Var = (n55) deleteTeamDictionaryItem;
                if (n55Var.f31929a.f33011U) {
                }
                break;
            case 3:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$4;
                str2 = (String) this.L$2;
                dictionaryRepository2 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryRepository4 = dictionaryRepository2;
                str4 = str2;
                mutex = dictionaryRepository4.vocabularyCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository4;
                this.L$2 = str4;
                this.L$3 = mutex;
                this.L$4 = dictionaryWordEntity4;
                this.L$5 = null;
                this.label = 6;
                break;
            case 4:
                long j3 = this.J$0;
                dictionaryWordEntity2 = (DictionaryWordEntity) this.L$3;
                String str5 = (String) this.L$2;
                DictionaryRepository dictionaryRepository6 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                updatePersonalDictionary = obj;
                j = j3;
                str2 = str5;
                dictionaryRepository2 = dictionaryRepository6;
                long j22 = j;
                n55Var2 = (n55) updatePersonalDictionary;
                if (n55Var2.f31929a.f33011U) {
                }
                break;
            case 5:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$3;
                str2 = (String) this.L$2;
                dictionaryRepository2 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryRepository4 = dictionaryRepository2;
                str4 = str2;
                mutex = dictionaryRepository4.vocabularyCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository4;
                this.L$2 = str4;
                this.L$3 = mutex;
                this.L$4 = dictionaryWordEntity4;
                this.L$5 = null;
                this.label = 6;
                break;
            case 6:
                dictionaryWordEntity4 = (DictionaryWordEntity) this.L$4;
                mutex = (Mutex) this.L$3;
                str4 = (String) this.L$2;
                dictionaryRepository4 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                try {
                    list = dictionaryRepository4.vocabularyCache;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (!Intrinsics.m14858c(((DictionaryWordEntity) obj2).getId(), str4)) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    dictionaryRepository4.vocabularyCache = arrayList;
                    mutex.mo15605p(null);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Deleted dictionary word: " + dictionaryWordEntity4.getWord());
                    m14747a = Unit.f27308a;
                    u55 u55Var3 = Result.f27295e;
                    return Result.m14742a(m14747a);
                } catch (Throwable th2) {
                    mutex.mo15605p(null);
                    throw th2;
                }
            default:
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$existsByWord$2.java =====
package com.wispr.data.dictionary;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$existsByWord$2", m19201f = "DictionaryRepository.kt", m19202l = {112}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$existsByWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    final /* synthetic */ String $word;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$existsByWord$2(DictionaryRepository dictionaryRepository, String str, nv0<? super DictionaryRepository$existsByWord$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
        this.$word = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new DictionaryRepository$existsByWord$2(this.this$0, this.$word, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((DictionaryRepository$existsByWord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        DictionaryWordDao dictionaryWordDao = this.this$0.dictionaryWordDao;
        String obj2 = StringsKt.m15189h0(this.$word).toString();
        this.label = 1;
        Object existsByWord = dictionaryWordDao.existsByWord(obj2, this);
        return existsByWord == coroutineSingletons ? coroutineSingletons : existsByWord;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$fetchPersonalDictionary$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {190}, m19203m = "fetchPersonalDictionary", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$fetchPersonalDictionary$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$fetchPersonalDictionary$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$fetchPersonalDictionary$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchPersonalDictionary;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchPersonalDictionary = this.this$0.fetchPersonalDictionary(this);
        return fetchPersonalDictionary;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$fetchTeamDictionary$1.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {RCHTTPStatusCodes.CREATED}, m19203m = "fetchTeamDictionary-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$fetchTeamDictionary$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$fetchTeamDictionary$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$fetchTeamDictionary$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22678fetchTeamDictionaryIoAF18A;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m22678fetchTeamDictionaryIoAF18A = this.this$0.m22678fetchTeamDictionaryIoAF18A(this);
        return m22678fetchTeamDictionaryIoAF18A == CoroutineSingletons.f27361d ? m22678fetchTeamDictionaryIoAF18A : Result.m14742a(m22678fetchTeamDictionaryIoAF18A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$getWordsForVocabulary$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {463, 123}, m19203m = "getWordsForVocabulary", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$getWordsForVocabulary$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$getWordsForVocabulary$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$getWordsForVocabulary$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getWordsForVocabulary(this);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$getWordsForVocabulary$3$1.java =====
package com.wispr.data.dictionary;

import java.util.List;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$getWordsForVocabulary$3$1", m19201f = "DictionaryRepository.kt", m19202l = {124}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$getWordsForVocabulary$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super List<? extends DictionaryWordEntity>>, Object> {
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$getWordsForVocabulary$3$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$getWordsForVocabulary$3$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new DictionaryRepository$getWordsForVocabulary$3$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return ((DictionaryRepository$getWordsForVocabulary$3$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryWordDao dictionaryWordDao = this.this$0.dictionaryWordDao;
            this.label = 1;
            obj = DictionaryWordDao.getWordsOnly$default(dictionaryWordDao, 0, this, 1, null);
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
        this.this$0.vocabularyCache = (List) obj;
        return obj;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$refreshVocabularyCache$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {462, 137}, m19203m = "refreshVocabularyCache", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$refreshVocabularyCache$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$refreshVocabularyCache$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$refreshVocabularyCache$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object refreshVocabularyCache;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        refreshVocabularyCache = this.this$0.refreshVocabularyCache(this);
        return refreshVocabularyCache;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$refreshVocabularyCache$2$1.java =====
package com.wispr.data.dictionary;

import java.util.List;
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
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$refreshVocabularyCache$2$1", m19201f = "DictionaryRepository.kt", m19202l = {138}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$refreshVocabularyCache$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$refreshVocabularyCache$2$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$refreshVocabularyCache$2$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new DictionaryRepository$refreshVocabularyCache$2$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((DictionaryRepository$refreshVocabularyCache$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DictionaryRepository dictionaryRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryRepository dictionaryRepository2 = this.this$0;
            DictionaryWordDao dictionaryWordDao = dictionaryRepository2.dictionaryWordDao;
            this.L$0 = dictionaryRepository2;
            this.label = 1;
            Object wordsOnly$default = DictionaryWordDao.getWordsOnly$default(dictionaryWordDao, 0, this, 1, null);
            if (wordsOnly$default == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = wordsOnly$default;
            dictionaryRepository = dictionaryRepository2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dictionaryRepository = (DictionaryRepository) this.L$0;
            AbstractC3244b.m14748b(obj);
        }
        dictionaryRepository.vocabularyCache = (List) obj;
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$syncFromBackend$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {148}, m19203m = "syncFromBackend-IoAF18A", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$syncFromBackend$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$syncFromBackend$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$syncFromBackend$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22682syncFromBackendIoAF18A = this.this$0.m22682syncFromBackendIoAF18A(this);
        return m22682syncFromBackendIoAF18A == CoroutineSingletons.f27361d ? m22682syncFromBackendIoAF18A : Result.m14742a(m22682syncFromBackendIoAF18A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1.java =====
package com.wispr.data.dictionary;

import java.util.List;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1", m19201f = "DictionaryRepository.kt", m19202l = {161}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super List<? extends DictionaryWordEntity>>, Object> {
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        return ((DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchPersonalDictionary;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        DictionaryRepository dictionaryRepository = this.this$0;
        this.label = 1;
        fetchPersonalDictionary = dictionaryRepository.fetchPersonalDictionary(this);
        return fetchPersonalDictionary == coroutineSingletons ? coroutineSingletons : fetchPersonalDictionary;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1.java =====
package com.wispr.data.dictionary;

import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1", m19201f = "DictionaryRepository.kt", m19202l = {162}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends List<? extends DictionaryWordEntity>>>, Object> {
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<? extends List<DictionaryWordEntity>>> nv0Var) {
        return ((DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m22678fetchTeamDictionaryIoAF18A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            DictionaryRepository dictionaryRepository = this.this$0;
            this.label = 1;
            m22678fetchTeamDictionaryIoAF18A = dictionaryRepository.m22678fetchTeamDictionaryIoAF18A(this);
            if (m22678fetchTeamDictionaryIoAF18A == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            m22678fetchTeamDictionaryIoAF18A = ((Result) obj).f27296d;
        }
        return Result.m14742a(m22678fetchTeamDictionaryIoAF18A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$syncFromBackend$2$1$1.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.p006ui.revenuecatui.components.SensibleDefaults;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$syncFromBackend$2$1$1", m19201f = "DictionaryRepository.kt", m19202l = {164, 165, 169, 176, SensibleDefaults.X_OFFSET}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$syncFromBackend$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$syncFromBackend$2$1$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$syncFromBackend$2$1$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictionaryRepository$syncFromBackend$2$1$1 dictionaryRepository$syncFromBackend$2$1$1 = new DictionaryRepository$syncFromBackend$2$1$1(this.this$0, nv0Var);
        dictionaryRepository$syncFromBackend$2$1$1.L$0 = obj;
        return dictionaryRepository$syncFromBackend$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((DictionaryRepository$syncFromBackend$2$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0107, code lost:
    
        if (r15 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r15 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred m15238b;
        List list;
        Object obj2;
        Throwable m14743b;
        Iterator it;
        Object replaceAll;
        List list2;
        List list3;
        ArrayList arrayList;
        int intValue;
        Object refreshVocabularyCache;
        List list4;
        List list5;
        List list6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Deferred m15238b2 = BuildersKt.m15238b(coroutineScope, null, new DictionaryRepository$syncFromBackend$2$1$1$personalDeferred$1(this.this$0, null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new DictionaryRepository$syncFromBackend$2$1$1$teamDeferred$1(this.this$0, null), 3);
            this.L$0 = coroutineScope;
            this.L$1 = null;
            this.L$2 = m15238b;
            this.label = 1;
            obj = m15238b2.mo15278q0(this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    list = (List) this.L$3;
                    AbstractC3244b.m14748b(obj);
                    obj2 = ((Result) obj).f27296d;
                    DictionaryRepository dictionaryRepository = this.this$0;
                    m14743b = Result.m14743b(obj2);
                    if (m14743b != null) {
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope), "Team dictionary fetch failed, preserving cached team words: " + m14743b.getMessage(), m14743b);
                        DictionaryWordDao dictionaryWordDao = dictionaryRepository.dictionaryWordDao;
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = list;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        obj = DictionaryWordDao.getTeamWords$default(dictionaryWordDao, null, this, 1, null);
                    }
                    List list7 = (List) obj2;
                    ArrayList arrayList2 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ArrayList m14769Z = CollectionsKt.m14769Z(arrayList2, list7);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    it = m14769Z.iterator();
                    while (it.hasNext()) {
                    }
                    DictionaryWordDao dictionaryWordDao2 = this.this$0.dictionaryWordDao;
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = list7;
                    this.L$6 = arrayList2;
                    this.L$7 = arrayList3;
                    this.label = 4;
                    replaceAll = dictionaryWordDao2.replaceAll(arrayList3, this);
                    if (replaceAll != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i == 3) {
                    list = (List) this.L$3;
                    AbstractC3244b.m14748b(obj);
                    obj2 = (List) obj;
                    List list72 = (List) obj2;
                    ArrayList arrayList22 = new ArrayList();
                    for (Object obj3 : list) {
                        if (!((DictionaryWordEntity) obj3).isTeamWord()) {
                            arrayList22.add(obj3);
                        }
                    }
                    ArrayList m14769Z2 = CollectionsKt.m14769Z(arrayList22, list72);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList32 = new ArrayList();
                    it = m14769Z2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (hashSet2.add(((DictionaryWordEntity) next).getId())) {
                            arrayList32.add(next);
                        }
                    }
                    DictionaryWordDao dictionaryWordDao22 = this.this$0.dictionaryWordDao;
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = list72;
                    this.L$6 = arrayList22;
                    this.L$7 = arrayList32;
                    this.label = 4;
                    replaceAll = dictionaryWordDao22.replaceAll(arrayList32, this);
                    if (replaceAll != coroutineSingletons) {
                        list2 = list72;
                        obj = replaceAll;
                        list3 = arrayList32;
                        arrayList = arrayList22;
                        intValue = ((Number) obj).intValue();
                        if (intValue > 0) {
                        }
                        DictionaryRepository dictionaryRepository2 = this.this$0;
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = list2;
                        this.L$6 = arrayList;
                        this.L$7 = list3;
                        this.I$0 = intValue;
                        this.label = 5;
                        refreshVocabularyCache = dictionaryRepository2.refreshVocabularyCache(this);
                        if (refreshVocabularyCache != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i != 4) {
                    if (i != 5) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list4 = (List) this.L$7;
                    list5 = (List) this.L$6;
                    list6 = (List) this.L$5;
                    AbstractC3244b.m14748b(obj);
                    String tag = KotlinExtensionKt.tag(coroutineScope);
                    int size = list4.size();
                    int size2 = list5.size();
                    int size3 = list6.size();
                    StringBuilder m19192x = sx2.m19192x("Synced ", size, size2, " dictionary words (from ", " personal + ");
                    m19192x.append(size3);
                    m19192x.append(" team)");
                    FlowLoggerKt.logd(tag, m19192x.toString());
                    return Unit.f27308a;
                }
                list3 = (List) this.L$7;
                ?? r4 = (List) this.L$6;
                list2 = (List) this.L$5;
                AbstractC3244b.m14748b(obj);
                arrayList = r4;
                intValue = ((Number) obj).intValue();
                if (intValue > 0) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(coroutineScope), sx2.m19177i(intValue, "Dictionary sync dropped ", " entries that conflicted with existing snippet IDs — backend may be returning snippets without is_snippet flag"), (Throwable) null, 4, (Object) null);
                }
                DictionaryRepository dictionaryRepository22 = this.this$0;
                this.L$0 = coroutineScope;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = list2;
                this.L$6 = arrayList;
                this.L$7 = list3;
                this.I$0 = intValue;
                this.label = 5;
                refreshVocabularyCache = dictionaryRepository22.refreshVocabularyCache(this);
                if (refreshVocabularyCache != coroutineSingletons) {
                    list4 = list3;
                    list5 = arrayList;
                    list6 = list2;
                    String tag2 = KotlinExtensionKt.tag(coroutineScope);
                    int size4 = list4.size();
                    int size22 = list5.size();
                    int size32 = list6.size();
                    StringBuilder m19192x2 = sx2.m19192x("Synced ", size4, size22, " dictionary words (from ", " personal + ");
                    m19192x2.append(size32);
                    m19192x2.append(" team)");
                    FlowLoggerKt.logd(tag2, m19192x2.toString());
                    return Unit.f27308a;
                }
                return coroutineSingletons;
            }
            m15238b = (Deferred) this.L$2;
            AbstractC3244b.m14748b(obj);
        }
        List list8 = (List) obj;
        this.L$0 = coroutineScope;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = list8;
        this.label = 2;
        Object mo15278q0 = m15238b.mo15278q0(this);
        if (mo15278q0 != coroutineSingletons) {
            list = list8;
            obj = mo15278q0;
            obj2 = ((Result) obj).f27296d;
            DictionaryRepository dictionaryRepository3 = this.this$0;
            m14743b = Result.m14743b(obj2);
            if (m14743b != null) {
            }
            List list722 = (List) obj2;
            ArrayList arrayList222 = new ArrayList();
            while (r2.hasNext()) {
            }
            ArrayList m14769Z22 = CollectionsKt.m14769Z(arrayList222, list722);
            HashSet hashSet22 = new HashSet();
            ArrayList arrayList322 = new ArrayList();
            it = m14769Z22.iterator();
            while (it.hasNext()) {
            }
            DictionaryWordDao dictionaryWordDao222 = this.this$0.dictionaryWordDao;
            this.L$0 = coroutineScope;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = list722;
            this.L$6 = arrayList222;
            this.L$7 = arrayList322;
            this.label = 4;
            replaceAll = dictionaryWordDao222.replaceAll(arrayList322, this);
            if (replaceAll != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$syncFromBackend$2.java =====
package com.wispr.data.dictionary;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$syncFromBackend$2", m19201f = "DictionaryRepository.kt", m19202l = {155}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$syncFromBackend$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$syncFromBackend$2(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$syncFromBackend$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictionaryRepository$syncFromBackend$2 dictionaryRepository$syncFromBackend$2 = new DictionaryRepository$syncFromBackend$2(this.this$0, nv0Var);
        dictionaryRepository$syncFromBackend$2.L$0 = obj;
        return dictionaryRepository$syncFromBackend$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((DictionaryRepository$syncFromBackend$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Mutex mutex;
        Mutex mutex2;
        Mutex mutex3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    AbstractC3244b.m14748b(obj);
                    mutex3 = this.this$0.syncMutex;
                    if (!mutex3.tryLock()) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Sync already in progress, skipping");
                        u55 u55Var = Result.f27295e;
                        return Result.m14742a(Unit.f27308a);
                    }
                    DictionaryRepository dictionaryRepository = this.this$0;
                    u55 u55Var2 = Result.f27295e;
                    DictionaryRepository$syncFromBackend$2$1$1 dictionaryRepository$syncFromBackend$2$1$1 = new DictionaryRepository$syncFromBackend$2$1$1(dictionaryRepository, null);
                    this.L$0 = null;
                    this.label = 1;
                    if (CoroutineScopeKt.m15289c(dictionaryRepository$syncFromBackend$2$1$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                m14747a = Unit.f27308a;
                u55 u55Var3 = Result.f27295e;
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                u55 u55Var4 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            mutex2 = this.this$0.syncMutex;
            mutex2.mo15605p(null);
            return Result.m14742a(m14747a);
        } catch (Throwable th2) {
            mutex = this.this$0.syncMutex;
            mutex.mo15605p(null);
            throw th2;
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$updateWord$1.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository", m19201f = "DictionaryRepository.kt", m19202l = {265}, m19203m = "updateWord-BWLJW6A", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$updateWord$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$updateWord$1(DictionaryRepository dictionaryRepository, nv0<? super DictionaryRepository$updateWord$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m22683updateWordBWLJW6A = this.this$0.m22683updateWordBWLJW6A(null, null, null, this);
        return m22683updateWordBWLJW6A == CoroutineSingletons.f27361d ? m22683updateWordBWLJW6A : Result.m14742a(m22683updateWordBWLJW6A);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository$updateWord$2.java =====
package com.wispr.data.dictionary;

import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.flow.openapi.models.DictionaryItem;
import com.wispr.flow.openapi.models.UpdateTeamDictionaryItem;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import p000.n55;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.y13;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$updateWord$2", m19201f = "DictionaryRepository.kt", m19202l = {267, 280, 285, 305, 310, 465}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryRepository$updateWord$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $replacement;
    final /* synthetic */ String $word;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ DictionaryRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryRepository$updateWord$2(DictionaryRepository dictionaryRepository, String str, String str2, String str3, nv0<? super DictionaryRepository$updateWord$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = dictionaryRepository;
        this.$id = str;
        this.$word = str2;
        this.$replacement = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        DictionaryRepository$updateWord$2 dictionaryRepository$updateWord$2 = new DictionaryRepository$updateWord$2(this.this$0, this.$id, this.$word, this.$replacement, nv0Var);
        dictionaryRepository$updateWord$2.L$0 = obj;
        return dictionaryRepository$updateWord$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((DictionaryRepository$updateWord$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x021c, code lost:
    
        if (r1.mo15604g(r29) != r8) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01db A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0293 A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0169 A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0195 A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106 A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a9 A[Catch: all -> 0x02bb, CancellationException -> 0x02c7, TryCatch #3 {CancellationException -> 0x02c7, all -> 0x02bb, blocks: (B:8:0x0037, B:24:0x026f, B:31:0x028f, B:32:0x0292, B:34:0x0099, B:36:0x0201, B:40:0x0075, B:42:0x01d3, B:44:0x01db, B:48:0x0293, B:49:0x02a8, B:52:0x00b6, B:54:0x0161, B:56:0x0169, B:59:0x0195, B:60:0x01aa, B:62:0x00d1, B:64:0x0102, B:66:0x0106, B:68:0x0110, B:70:0x011a, B:74:0x0126, B:76:0x012c, B:80:0x01ab, B:84:0x02a9, B:85:0x02ba, B:87:0x00e2), top: B:2:0x0012 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        DictionaryRepository dictionaryRepository;
        String str;
        Object byId;
        String str2;
        String str3;
        DictionaryWordEntity dictionaryWordEntity;
        String obj2;
        String str4;
        String str5;
        long currentTimeMillis;
        DictionaryApi dictionaryApi;
        Object updatePersonalDictionary;
        DictionaryApi dictionaryApi2;
        Object updateTeamDictionaryItem;
        String str6;
        String str7;
        String str8;
        String obj3;
        n55 n55Var;
        String str9;
        String str10;
        String str11;
        DictionaryRepository dictionaryRepository2;
        n55 n55Var2;
        DictionaryRepository dictionaryRepository3;
        String str12;
        String str13;
        Mutex mutex;
        List<DictionaryWordEntity> list;
        ArrayList arrayList;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        switch (this.label) {
            case 0:
                AbstractC3244b.m14748b(obj);
                dictionaryRepository = this.this$0;
                String str14 = this.$id;
                str = this.$word;
                String str15 = this.$replacement;
                u55 u55Var2 = Result.f27295e;
                DictionaryWordDao dictionaryWordDao = dictionaryRepository.dictionaryWordDao;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository;
                this.L$2 = str14;
                this.L$3 = str;
                this.L$4 = str15;
                this.label = 1;
                byId = dictionaryWordDao.getById(str14, this);
                if (byId == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str2 = str14;
                str3 = str15;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                    throw new DictionarySyncException("Word not found: " + str2);
                }
                obj2 = StringsKt.m15189h0(str).toString();
                if (str3 == null || (obj3 = StringsKt.m15189h0(str3).toString()) == null) {
                    str4 = null;
                } else {
                    if (obj3.length() == 0) {
                        obj3 = null;
                    }
                    str4 = obj3;
                }
                if (dictionaryWordEntity.isTeamWord()) {
                    UUID fromString = UUID.fromString(str2);
                    fromString.getClass();
                    UpdateTeamDictionaryItem updateTeamDictionaryItem2 = new UpdateTeamDictionaryItem(fromString, obj2, false, str4, null, 16, null);
                    str5 = str4;
                    dictionaryApi2 = dictionaryRepository.dictionaryApi;
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository;
                    this.L$2 = str2;
                    this.L$3 = obj2;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = str5;
                    this.label = 2;
                    updateTeamDictionaryItem = dictionaryApi2.updateTeamDictionaryItem(updateTeamDictionaryItem2, this);
                    if (updateTeamDictionaryItem != coroutineSingletons) {
                        str6 = "Failed to update team word: ";
                        str7 = str2;
                        str8 = obj2;
                        n55Var = (n55) updateTeamDictionaryItem;
                        if (n55Var.f31929a.f33011U) {
                            throw new DictionarySyncException(str6 + n55Var.f31929a.f33015v);
                        }
                        DictionaryWordDao dictionaryWordDao2 = dictionaryRepository.dictionaryWordDao;
                        long currentTimeMillis2 = System.currentTimeMillis();
                        this.L$0 = coroutineScope;
                        this.L$1 = dictionaryRepository;
                        this.L$2 = str7;
                        this.L$3 = str8;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = str5;
                        this.label = 3;
                        if (dictionaryWordDao2.updateWord(str7, str8, str5, currentTimeMillis2, this) == coroutineSingletons) {
                        }
                        String str16 = str8;
                        str11 = str7;
                        str10 = str16;
                        str9 = str5;
                        dictionaryRepository2 = dictionaryRepository;
                        dictionaryRepository3 = dictionaryRepository2;
                        str12 = str11;
                        str13 = str10;
                        mutex = dictionaryRepository3.vocabularyCacheMutex;
                        this.L$0 = coroutineScope;
                        this.L$1 = dictionaryRepository3;
                        this.L$2 = str12;
                        this.L$3 = str13;
                        this.L$4 = null;
                        this.L$5 = mutex;
                        this.L$6 = null;
                        this.L$7 = str9;
                        this.label = 6;
                        break;
                    }
                } else {
                    str5 = str4;
                    currentTimeMillis = System.currentTimeMillis();
                    List<DictionaryItem> buildPersonalUpdatePayload = DictionaryItemMapperKt.buildPersonalUpdatePayload(dictionaryWordEntity, obj2, str5, currentTimeMillis);
                    dictionaryApi = dictionaryRepository.dictionaryApi;
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository;
                    this.L$2 = str2;
                    this.L$3 = obj2;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = str5;
                    this.J$0 = currentTimeMillis;
                    this.label = 4;
                    updatePersonalDictionary = dictionaryApi.updatePersonalDictionary(buildPersonalUpdatePayload, this);
                    if (updatePersonalDictionary == coroutineSingletons) {
                    }
                    n55Var2 = (n55) updatePersonalDictionary;
                    if (n55Var2.f31929a.f33011U) {
                        throw new DictionarySyncException("Failed to update word: " + n55Var2.f31929a.f33015v);
                    }
                    DictionaryWordDao dictionaryWordDao3 = dictionaryRepository.dictionaryWordDao;
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository;
                    this.L$2 = str2;
                    this.L$3 = obj2;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = str5;
                    this.L$7 = null;
                    this.J$0 = currentTimeMillis;
                    this.label = 5;
                    long j = currentTimeMillis;
                    str7 = str2;
                    str8 = obj2;
                    if (dictionaryWordDao3.updateWord(str7, str8, str5, j, this) == coroutineSingletons) {
                    }
                    String str162 = str8;
                    str11 = str7;
                    str10 = str162;
                    str9 = str5;
                    dictionaryRepository2 = dictionaryRepository;
                    dictionaryRepository3 = dictionaryRepository2;
                    str12 = str11;
                    str13 = str10;
                    mutex = dictionaryRepository3.vocabularyCacheMutex;
                    this.L$0 = coroutineScope;
                    this.L$1 = dictionaryRepository3;
                    this.L$2 = str12;
                    this.L$3 = str13;
                    this.L$4 = null;
                    this.L$5 = mutex;
                    this.L$6 = null;
                    this.L$7 = str9;
                    this.label = 6;
                }
                return coroutineSingletons;
            case 1:
                str3 = (String) this.L$4;
                str = (String) this.L$3;
                str2 = (String) this.L$2;
                dictionaryRepository = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                byId = obj;
                dictionaryWordEntity = (DictionaryWordEntity) byId;
                if (dictionaryWordEntity != null) {
                }
                break;
            case 2:
                String str17 = (String) this.L$6;
                str8 = (String) this.L$3;
                String str18 = (String) this.L$2;
                DictionaryRepository dictionaryRepository4 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryRepository = dictionaryRepository4;
                str6 = "Failed to update team word: ";
                str7 = str18;
                str5 = str17;
                updateTeamDictionaryItem = obj;
                n55Var = (n55) updateTeamDictionaryItem;
                if (n55Var.f31929a.f33011U) {
                }
                break;
            case 3:
                str9 = (String) this.L$7;
                str10 = (String) this.L$3;
                str11 = (String) this.L$2;
                dictionaryRepository2 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryRepository3 = dictionaryRepository2;
                str12 = str11;
                str13 = str10;
                mutex = dictionaryRepository3.vocabularyCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository3;
                this.L$2 = str12;
                this.L$3 = str13;
                this.L$4 = null;
                this.L$5 = mutex;
                this.L$6 = null;
                this.L$7 = str9;
                this.label = 6;
                break;
            case 4:
                currentTimeMillis = this.J$0;
                str5 = (String) this.L$6;
                String str19 = (String) this.L$3;
                str2 = (String) this.L$2;
                dictionaryRepository = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                obj2 = str19;
                updatePersonalDictionary = obj;
                n55Var2 = (n55) updatePersonalDictionary;
                if (n55Var2.f31929a.f33011U) {
                }
                break;
            case 5:
                str9 = (String) this.L$6;
                str10 = (String) this.L$3;
                str11 = (String) this.L$2;
                dictionaryRepository2 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                dictionaryRepository3 = dictionaryRepository2;
                str12 = str11;
                str13 = str10;
                mutex = dictionaryRepository3.vocabularyCacheMutex;
                this.L$0 = coroutineScope;
                this.L$1 = dictionaryRepository3;
                this.L$2 = str12;
                this.L$3 = str13;
                this.L$4 = null;
                this.L$5 = mutex;
                this.L$6 = null;
                this.L$7 = str9;
                this.label = 6;
                break;
            case 6:
                str9 = (String) this.L$7;
                mutex = (Mutex) this.L$5;
                str13 = (String) this.L$3;
                str12 = (String) this.L$2;
                dictionaryRepository3 = (DictionaryRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
                String str20 = str9;
                String str21 = str13;
                try {
                    list = dictionaryRepository3.vocabularyCache;
                    if (list != null) {
                        arrayList = new ArrayList(ok0.m17613p(list, 10));
                        for (DictionaryWordEntity dictionaryWordEntity2 : list) {
                            if (Intrinsics.m14858c(dictionaryWordEntity2.getId(), str12)) {
                                dictionaryWordEntity2 = dictionaryWordEntity2.copy((r29 & 1) != 0 ? dictionaryWordEntity2.id : null, (r29 & 2) != 0 ? dictionaryWordEntity2.word : str21, (r29 & 4) != 0 ? dictionaryWordEntity2.replacement : str20, (r29 & 8) != 0 ? dictionaryWordEntity2.teamDictionaryId : null, (r29 & 16) != 0 ? dictionaryWordEntity2.isManual : false, (r29 & 32) != 0 ? dictionaryWordEntity2.source : null, (r29 & 64) != 0 ? dictionaryWordEntity2.isDeleted : false, (r29 & 128) != 0 ? dictionaryWordEntity2.isSnippet : false, (r29 & y13.f42929j) != 0 ? dictionaryWordEntity2.createdAt : 0L, (r29 & 512) != 0 ? dictionaryWordEntity2.modifiedAt : 0L, (r29 & 1024) != 0 ? dictionaryWordEntity2.lastUsed : null, (r29 & 2048) != 0 ? dictionaryWordEntity2.frequencyUsed : 0);
                            }
                            arrayList.add(dictionaryWordEntity2);
                        }
                    } else {
                        arrayList = null;
                    }
                    dictionaryRepository3.vocabularyCache = arrayList;
                    mutex.mo15605p(null);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Updated dictionary word: " + str21);
                    m14747a = Unit.f27308a;
                    u55 u55Var3 = Result.f27295e;
                    return Result.m14742a(m14747a);
                } catch (Throwable th2) {
                    mutex.mo15605p(null);
                    throw th2;
                }
            default:
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.squareup.moshi.JsonAdapter;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.DictionaryApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.l61;
import p000.n55;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;
import p000.u55;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0086@¢\u0006\u0004\b!\u0010\u001fJ*\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0 2\u0006\u0010\u001a\u001a\u00020\u00142\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0004\b$\u0010%J2\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0004\b(\u0010)J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010'\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b+\u0010\u001dJ\u0010\u0010-\u001a\u00020\nH\u0082@¢\u0006\u0004\b-\u0010\u001fJ\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0004\b.\u0010\u001fJ\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0 H\u0082@¢\u0006\u0004\b/\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00108RP\u0010I\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020E F*\n\u0012\u0004\u0012\u00020E\u0018\u00010\u000e0\u000e F*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020E F*\n\u0012\u0004\u0012\u00020E\u0018\u00010\u000e0\u000e\u0018\u00010D0D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HRP\u0010L\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020J F*\n\u0012\u0004\u0012\u00020J\u0018\u00010\u000e0\u000e F*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020J F*\n\u0012\u0004\u0012\u00020J\u0018\u00010\u000e0\u000e\u0018\u00010D0D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010H¨\u0006M"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryRepository;", "", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "dictionaryWordDao", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/data/dictionary/DictionaryApiProvider;", "dictionaryApiProvider", "<init>", "(Lcom/wispr/data/dictionary/DictionaryWordDao;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/data/dictionary/DictionaryApiProvider;)V", "", "cleanup", "()V", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "observePersonal", "observeTeam", "", "query", "searchAll", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchPersonal", "searchTeam", "word", "", "existsByWord", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "getWordsForVocabulary", "(Lnv0;)Ljava/lang/Object;", "Lkotlin/Result;", "syncFromBackend-IoAF18A", "syncFromBackend", "replacement", "addWord-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "addWord", DiagnosticsEntry.ID_KEY, "updateWord-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "updateWord", "deleteWord-gIAlu-s", "deleteWord", "refreshVocabularyCache", "fetchPersonalDictionary", "fetchTeamDictionary-IoAF18A", "fetchTeamDictionary", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/Job;", "authListenerJob", "Lkotlinx/coroutines/Job;", "Lcom/wispr/flow/openapi/apis/DictionaryApi;", "dictionaryApi", "Lcom/wispr/flow/openapi/apis/DictionaryApi;", "lastAuthenticatedUserId", "Ljava/lang/String;", "vocabularyCache", "Ljava/util/List;", "vocabularyCacheMutex", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/data/dictionary/PersonalDictionaryResponse;", "kotlin.jvm.PlatformType", "getListAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "listAdapter", "Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "getTeamListAdapter", "teamListAdapter", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryRepository {
    private Job authListenerJob;
    private final AuthenticatorRepository authenticatorRepository;
    private final CoroutineScope coroutineScope;
    private final DictionaryApi dictionaryApi;
    private final DictionaryWordDao dictionaryWordDao;
    private String lastAuthenticatedUserId;
    private final Mutex syncMutex;
    private volatile List<DictionaryWordEntity> vocabularyCache;
    private final Mutex vocabularyCacheMutex;

    public DictionaryRepository(DictionaryWordDao dictionaryWordDao, AuthenticatorRepository authenticatorRepository, DictionaryApiProvider dictionaryApiProvider) {
        dictionaryWordDao.getClass();
        authenticatorRepository.getClass();
        dictionaryApiProvider.getClass();
        this.dictionaryWordDao = dictionaryWordDao;
        this.authenticatorRepository = authenticatorRepository;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.coroutineScope = m15287a;
        this.syncMutex = new MutexImpl();
        this.dictionaryApi = dictionaryApiProvider.getApi();
        this.vocabularyCacheMutex = new MutexImpl();
        this.authListenerJob = BuildersKt.m15240d(m15287a, null, null, new C17801(null), 3);
    }

    /* renamed from: addWord-0E7RQCE$default, reason: not valid java name */
    public static /* synthetic */ Object m22677addWord0E7RQCE$default(DictionaryRepository dictionaryRepository, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return dictionaryRepository.m22680addWord0E7RQCE(str, str2, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPersonalDictionary(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        DictionaryRepository$fetchPersonalDictionary$1 dictionaryRepository$fetchPersonalDictionary$1;
        int i;
        n55 n55Var;
        if (nv0Var instanceof DictionaryRepository$fetchPersonalDictionary$1) {
            dictionaryRepository$fetchPersonalDictionary$1 = (DictionaryRepository$fetchPersonalDictionary$1) nv0Var;
            int i2 = dictionaryRepository$fetchPersonalDictionary$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryRepository$fetchPersonalDictionary$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryRepository$fetchPersonalDictionary$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryRepository$fetchPersonalDictionary$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DictionaryApi dictionaryApi = this.dictionaryApi;
                    dictionaryRepository$fetchPersonalDictionary$1.label = 1;
                    obj = dictionaryApi.getPersonalDictionary(dictionaryRepository$fetchPersonalDictionary$1);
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
                    throw new DictionarySyncException(xp5.m20978j(n55Var.f31929a.f33015v, "Failed to fetch personal dictionary: "));
                }
                Object obj2 = n55Var.f31930b;
                if (obj2 == null) {
                    throw new DictionarySyncException("Empty response body");
                }
                List<PersonalDictionaryResponse> fromJsonValue = getListAdapter().fromJsonValue(obj2);
                if (fromJsonValue == null) {
                    fromJsonValue = EmptyList.f27311d;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : fromJsonValue) {
                    if (!((PersonalDictionaryResponse) obj3).isSnippet()) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ok0.m17613p(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((PersonalDictionaryResponse) it.next()).toEntity());
                }
                return arrayList2;
            }
        }
        dictionaryRepository$fetchPersonalDictionary$1 = new DictionaryRepository$fetchPersonalDictionary$1(this, nv0Var);
        Object obj4 = dictionaryRepository$fetchPersonalDictionary$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$fetchPersonalDictionary$1.label;
        if (i != 0) {
        }
        n55Var = (n55) obj4;
        if (n55Var.f31929a.f33011U) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[Catch: Exception -> 0x00c8, CancellationException -> 0x00d0, TryCatch #2 {CancellationException -> 0x00d0, Exception -> 0x00c8, blocks: (B:10:0x0025, B:11:0x003e, B:13:0x0046, B:16:0x0062, B:18:0x0066, B:20:0x0074, B:22:0x0080, B:23:0x0082, B:24:0x008d, B:26:0x0093, B:29:0x00a0, B:34:0x00a4, B:35:0x00b3, B:37:0x00b9, B:43:0x0033), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[Catch: Exception -> 0x00c8, CancellationException -> 0x00d0, TryCatch #2 {CancellationException -> 0x00d0, Exception -> 0x00c8, blocks: (B:10:0x0025, B:11:0x003e, B:13:0x0046, B:16:0x0062, B:18:0x0066, B:20:0x0074, B:22:0x0080, B:23:0x0082, B:24:0x008d, B:26:0x0093, B:29:0x00a0, B:34:0x00a4, B:35:0x00b3, B:37:0x00b9, B:43:0x0033), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: fetchTeamDictionary-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22678fetchTeamDictionaryIoAF18A(nv0<? super Result<? extends List<DictionaryWordEntity>>> nv0Var) {
        DictionaryRepository$fetchTeamDictionary$1 dictionaryRepository$fetchTeamDictionary$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof DictionaryRepository$fetchTeamDictionary$1) {
                dictionaryRepository$fetchTeamDictionary$1 = (DictionaryRepository$fetchTeamDictionary$1) nv0Var;
                int i2 = dictionaryRepository$fetchTeamDictionary$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictionaryRepository$fetchTeamDictionary$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictionaryRepository$fetchTeamDictionary$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictionaryRepository$fetchTeamDictionary$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        DictionaryApi dictionaryApi = this.dictionaryApi;
                        dictionaryRepository$fetchTeamDictionary$1.label = 1;
                        obj = dictionaryApi.getTeamDictionary(dictionaryRepository$fetchTeamDictionary$1);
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
                        u55 u55Var = Result.f27295e;
                        return AbstractC3244b.m14747a(new DictionarySyncException("Failed to fetch team dictionary: " + n55Var.f31929a.f33015v));
                    }
                    Object obj2 = n55Var.f31930b;
                    if (obj2 == null) {
                        u55 u55Var2 = Result.f27295e;
                        return AbstractC3244b.m14747a(new DictionarySyncException("Empty team dictionary response body"));
                    }
                    List<TeamDictionaryResponse> fromJsonValue = getTeamListAdapter().fromJsonValue(obj2);
                    if (fromJsonValue == null) {
                        fromJsonValue = EmptyList.f27311d;
                    }
                    u55 u55Var3 = Result.f27295e;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : fromJsonValue) {
                        if (!((TeamDictionaryResponse) obj3).isSnippet()) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(ok0.m17613p(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((TeamDictionaryResponse) it.next()).toEntity());
                    }
                    return arrayList2;
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (n55Var.f31929a.f33011U) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            u55 u55Var4 = Result.f27295e;
            return AbstractC3244b.m14747a(e2);
        }
        dictionaryRepository$fetchTeamDictionary$1 = new DictionaryRepository$fetchTeamDictionary$1(this, nv0Var);
        Object obj4 = dictionaryRepository$fetchTeamDictionary$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$fetchTeamDictionary$1.label;
    }

    private final JsonAdapter<List<PersonalDictionaryResponse>> getListAdapter() {
        return DictionaryAdapters.INSTANCE.getPersonalListAdapter();
    }

    private final JsonAdapter<List<TeamDictionaryResponse>> getTeamListAdapter() {
        return DictionaryAdapters.INSTANCE.getTeamListAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshVocabularyCache(nv0<? super Unit> nv0Var) {
        DictionaryRepository$refreshVocabularyCache$1 dictionaryRepository$refreshVocabularyCache$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        DefaultIoScheduler defaultIoScheduler;
        DictionaryRepository$refreshVocabularyCache$2$1 dictionaryRepository$refreshVocabularyCache$2$1;
        try {
            if (nv0Var instanceof DictionaryRepository$refreshVocabularyCache$1) {
                dictionaryRepository$refreshVocabularyCache$1 = (DictionaryRepository$refreshVocabularyCache$1) nv0Var;
                int i2 = dictionaryRepository$refreshVocabularyCache$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictionaryRepository$refreshVocabularyCache$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictionaryRepository$refreshVocabularyCache$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictionaryRepository$refreshVocabularyCache$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.vocabularyCacheMutex;
                        dictionaryRepository$refreshVocabularyCache$1.L$0 = mutex;
                        dictionaryRepository$refreshVocabularyCache$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) dictionaryRepository$refreshVocabularyCache$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                mutex2.mo15605p(null);
                                return Unit.f27308a;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) dictionaryRepository$refreshVocabularyCache$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    defaultIoScheduler = DefaultIoScheduler.f29260e;
                    dictionaryRepository$refreshVocabularyCache$2$1 = new DictionaryRepository$refreshVocabularyCache$2$1(this, null);
                    dictionaryRepository$refreshVocabularyCache$1.L$0 = mutex;
                    dictionaryRepository$refreshVocabularyCache$1.label = 2;
                    if (BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$refreshVocabularyCache$2$1, dictionaryRepository$refreshVocabularyCache$1) != coroutineSingletons) {
                        mutex2 = mutex;
                        mutex2.mo15605p(null);
                        return Unit.f27308a;
                    }
                    return coroutineSingletons;
                }
            }
            DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
            defaultIoScheduler = DefaultIoScheduler.f29260e;
            dictionaryRepository$refreshVocabularyCache$2$1 = new DictionaryRepository$refreshVocabularyCache$2$1(this, null);
            dictionaryRepository$refreshVocabularyCache$1.L$0 = mutex;
            dictionaryRepository$refreshVocabularyCache$1.label = 2;
            if (BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$refreshVocabularyCache$2$1, dictionaryRepository$refreshVocabularyCache$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo15605p(null);
            throw th;
        }
        dictionaryRepository$refreshVocabularyCache$1 = new DictionaryRepository$refreshVocabularyCache$1(this, nv0Var);
        Object obj2 = dictionaryRepository$refreshVocabularyCache$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = dictionaryRepository$refreshVocabularyCache$1.label;
        if (i != 0) {
        }
    }

    /* renamed from: updateWord-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m22679updateWordBWLJW6A$default(DictionaryRepository dictionaryRepository, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return dictionaryRepository.m22683updateWordBWLJW6A(str, str2, str3, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: addWord-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22680addWord0E7RQCE(String str, String str2, nv0<? super Result<DictionaryWordEntity>> nv0Var) {
        DictionaryRepository$addWord$1 dictionaryRepository$addWord$1;
        int i;
        if (nv0Var instanceof DictionaryRepository$addWord$1) {
            dictionaryRepository$addWord$1 = (DictionaryRepository$addWord$1) nv0Var;
            int i2 = dictionaryRepository$addWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryRepository$addWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryRepository$addWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryRepository$addWord$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    DictionaryRepository$addWord$2 dictionaryRepository$addWord$2 = new DictionaryRepository$addWord$2(str, str2, this, null);
                    dictionaryRepository$addWord$1.L$0 = null;
                    dictionaryRepository$addWord$1.L$1 = null;
                    dictionaryRepository$addWord$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$addWord$2, dictionaryRepository$addWord$1);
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
                return ((Result) obj).f27296d;
            }
        }
        dictionaryRepository$addWord$1 = new DictionaryRepository$addWord$1(this, nv0Var);
        Object obj2 = dictionaryRepository$addWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$addWord$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    public final void cleanup() {
        CoroutineScopeKt.m15288b(this.coroutineScope, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: deleteWord-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22681deleteWordgIAlus(String str, nv0<? super Result<Unit>> nv0Var) {
        DictionaryRepository$deleteWord$1 dictionaryRepository$deleteWord$1;
        int i;
        if (nv0Var instanceof DictionaryRepository$deleteWord$1) {
            dictionaryRepository$deleteWord$1 = (DictionaryRepository$deleteWord$1) nv0Var;
            int i2 = dictionaryRepository$deleteWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryRepository$deleteWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryRepository$deleteWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryRepository$deleteWord$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    DictionaryRepository$deleteWord$2 dictionaryRepository$deleteWord$2 = new DictionaryRepository$deleteWord$2(this, str, null);
                    dictionaryRepository$deleteWord$1.L$0 = null;
                    dictionaryRepository$deleteWord$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$deleteWord$2, dictionaryRepository$deleteWord$1);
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
                return ((Result) obj).f27296d;
            }
        }
        dictionaryRepository$deleteWord$1 = new DictionaryRepository$deleteWord$1(this, nv0Var);
        Object obj2 = dictionaryRepository$deleteWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$deleteWord$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    public final Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new DictionaryRepository$existsByWord$2(this, str, null), nv0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0052, code lost:
    
        if (r8.mo15604g(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:26:0x0055, B:28:0x0059), top: B:25:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWordsForVocabulary(nv0<? super List<DictionaryWordEntity>> nv0Var) {
        DictionaryRepository$getWordsForVocabulary$1 dictionaryRepository$getWordsForVocabulary$1;
        int i;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        List<DictionaryWordEntity> list;
        try {
            if (nv0Var instanceof DictionaryRepository$getWordsForVocabulary$1) {
                dictionaryRepository$getWordsForVocabulary$1 = (DictionaryRepository$getWordsForVocabulary$1) nv0Var;
                int i2 = dictionaryRepository$getWordsForVocabulary$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictionaryRepository$getWordsForVocabulary$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictionaryRepository$getWordsForVocabulary$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictionaryRepository$getWordsForVocabulary$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        List<DictionaryWordEntity> list2 = this.vocabularyCache;
                        if (list2 != null) {
                            return list2;
                        }
                        mutex = this.vocabularyCacheMutex;
                        dictionaryRepository$getWordsForVocabulary$1.L$0 = mutex;
                        dictionaryRepository$getWordsForVocabulary$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) dictionaryRepository$getWordsForVocabulary$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                list = (List) obj;
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return list;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) dictionaryRepository$getWordsForVocabulary$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex3;
                    }
                    list = this.vocabularyCache;
                    if (list == null) {
                        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                        DictionaryRepository$getWordsForVocabulary$3$1 dictionaryRepository$getWordsForVocabulary$3$1 = new DictionaryRepository$getWordsForVocabulary$3$1(this, null);
                        dictionaryRepository$getWordsForVocabulary$1.L$0 = mutex;
                        dictionaryRepository$getWordsForVocabulary$1.label = 2;
                        Object m15243g = BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$getWordsForVocabulary$3$1, dictionaryRepository$getWordsForVocabulary$1);
                        if (m15243g != coroutineSingletons) {
                            Mutex mutex4 = mutex;
                            obj = m15243g;
                            mutex2 = mutex4;
                            list = (List) obj;
                            mutex = mutex2;
                        }
                        return coroutineSingletons;
                    }
                    mutex.mo15605p(null);
                    return list;
                }
            }
            list = this.vocabularyCache;
            if (list == null) {
            }
            mutex.mo15605p(null);
            return list;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
        dictionaryRepository$getWordsForVocabulary$1 = new DictionaryRepository$getWordsForVocabulary$1(this, nv0Var);
        Object obj2 = dictionaryRepository$getWordsForVocabulary$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$getWordsForVocabulary$1.label;
        if (i != 0) {
        }
    }

    public final Flow<List<DictionaryWordEntity>> observeAll() {
        return this.dictionaryWordDao.observeAll();
    }

    public final Flow<List<DictionaryWordEntity>> observePersonal() {
        return DictionaryWordDao.observePersonal$default(this.dictionaryWordDao, null, 1, null);
    }

    public final Flow<List<DictionaryWordEntity>> observeTeam() {
        return DictionaryWordDao.observeTeam$default(this.dictionaryWordDao, null, 1, null);
    }

    public final Flow<List<DictionaryWordEntity>> searchAll(String query) {
        query.getClass();
        return this.dictionaryWordDao.searchAll(query);
    }

    public final Flow<List<DictionaryWordEntity>> searchPersonal(String query) {
        query.getClass();
        return DictionaryWordDao.searchPersonal$default(this.dictionaryWordDao, query, null, 2, null);
    }

    public final Flow<List<DictionaryWordEntity>> searchTeam(String query) {
        query.getClass();
        return DictionaryWordDao.searchTeam$default(this.dictionaryWordDao, query, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: syncFromBackend-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22682syncFromBackendIoAF18A(nv0<? super Result<Unit>> nv0Var) {
        DictionaryRepository$syncFromBackend$1 dictionaryRepository$syncFromBackend$1;
        int i;
        if (nv0Var instanceof DictionaryRepository$syncFromBackend$1) {
            dictionaryRepository$syncFromBackend$1 = (DictionaryRepository$syncFromBackend$1) nv0Var;
            int i2 = dictionaryRepository$syncFromBackend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryRepository$syncFromBackend$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryRepository$syncFromBackend$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryRepository$syncFromBackend$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    DictionaryRepository$syncFromBackend$2 dictionaryRepository$syncFromBackend$2 = new DictionaryRepository$syncFromBackend$2(this, null);
                    dictionaryRepository$syncFromBackend$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$syncFromBackend$2, dictionaryRepository$syncFromBackend$1);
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
                return ((Result) obj).f27296d;
            }
        }
        dictionaryRepository$syncFromBackend$1 = new DictionaryRepository$syncFromBackend$1(this, nv0Var);
        Object obj2 = dictionaryRepository$syncFromBackend$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$syncFromBackend$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: updateWord-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m22683updateWordBWLJW6A(String str, String str2, String str3, nv0<? super Result<Unit>> nv0Var) {
        DictionaryRepository$updateWord$1 dictionaryRepository$updateWord$1;
        int i;
        if (nv0Var instanceof DictionaryRepository$updateWord$1) {
            dictionaryRepository$updateWord$1 = (DictionaryRepository$updateWord$1) nv0Var;
            int i2 = dictionaryRepository$updateWord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryRepository$updateWord$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryRepository$updateWord$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryRepository$updateWord$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    DictionaryRepository$updateWord$2 dictionaryRepository$updateWord$2 = new DictionaryRepository$updateWord$2(this, str, str2, str3, null);
                    dictionaryRepository$updateWord$1.L$0 = null;
                    dictionaryRepository$updateWord$1.L$1 = null;
                    dictionaryRepository$updateWord$1.L$2 = null;
                    dictionaryRepository$updateWord$1.label = 1;
                    obj = BuildersKt.m15243g(defaultIoScheduler, dictionaryRepository$updateWord$2, dictionaryRepository$updateWord$1);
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
                return ((Result) obj).f27296d;
            }
        }
        dictionaryRepository$updateWord$1 = new DictionaryRepository$updateWord$1(this, nv0Var);
        Object obj2 = dictionaryRepository$updateWord$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictionaryRepository$updateWord$1.label;
        if (i != 0) {
        }
        return ((Result) obj2).f27296d;
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.dictionary.DictionaryRepository$1", m19201f = "DictionaryRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PUNJABI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.dictionary.DictionaryRepository$1 */
    public static final class C17801 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C17801(nv0<? super C17801> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C17801 c17801 = DictionaryRepository.this.new C17801(nv0Var);
            c17801.L$0 = obj;
            return c17801;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17801) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = DictionaryRepository.this.authenticatorRepository.m5132g0();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DictionaryRepository.this, coroutineScope);
                this.L$0 = null;
                this.label = 1;
                if (m5132g0.collect(anonymousClass1, this) == coroutineSingletons) {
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

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        /* renamed from: com.wispr.data.dictionary.DictionaryRepository$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ DictionaryRepository this$0;

            public AnonymousClass1(DictionaryRepository dictionaryRepository, CoroutineScope coroutineScope) {
                this.this$0 = dictionaryRepository;
                this.$$this$launch = coroutineScope;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|(1:(1:(1:(8:12|13|14|15|(1:17)|18|19|20)(2:23|24))(6:25|26|(1:28)|29|19|20))(9:30|31|32|33|34|(1:36)|37|(1:39)|40))(4:47|(3:49|(4:51|(1:55)|56|(4:58|59|60|(7:62|33|34|(0)|37|(0)|40))(1:66))(2:67|(2:69|70)(1:72))|43)|74|75)|41))|78|6|7|(0)(0)|41|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
            
                if (r9 == r1) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x0136, code lost:
            
                if (r9.deleteAll(r0) == r1) goto L67;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
            
                if ((r9 instanceof p000.InterfaceC3808vu.c) != false) goto L77;
             */
            /* JADX WARN: Code restructure failed: missing block: B:76:0x0037, code lost:
            
                r9 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:77:0x013e, code lost:
            
                r10 = kotlin.Result.f27295e;
                r9 = kotlin.AbstractC3244b.m14747a(r9);
             */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                DictionaryRepository$1$1$emit$1 dictionaryRepository$1$1$emit$1;
                int i;
                int i2;
                String str;
                int i3;
                DictionaryWordDao dictionaryWordDao;
                Object m14747a;
                Object m22682syncFromBackendIoAF18A;
                Throwable m14743b;
                if (nv0Var instanceof DictionaryRepository$1$1$emit$1) {
                    dictionaryRepository$1$1$emit$1 = (DictionaryRepository$1$1$emit$1) nv0Var;
                    int i4 = dictionaryRepository$1$1$emit$1.label;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        dictionaryRepository$1$1$emit$1.label = i4 - Integer.MIN_VALUE;
                        Object obj = dictionaryRepository$1$1$emit$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictionaryRepository$1$1$emit$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            i2 = 0;
                            Objects.checkIndex(0, 4);
                            if (interfaceC3808vu != null) {
                                if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                                    String m5142q0 = this.this$0.authenticatorRepository.m5142q0();
                                    if (this.this$0.lastAuthenticatedUserId != null && !Intrinsics.m14858c(m5142q0, this.this$0.lastAuthenticatedUserId)) {
                                        i2 = 1;
                                    }
                                    DictionaryRepository dictionaryRepository = this.this$0;
                                    if (i2 != 0) {
                                        dictionaryRepository.vocabularyCache = null;
                                        DictionaryRepository dictionaryRepository2 = this.this$0;
                                        try {
                                            u55 u55Var = Result.f27295e;
                                            dictionaryWordDao = dictionaryRepository2.dictionaryWordDao;
                                            dictionaryRepository$1$1$emit$1.L$0 = null;
                                            dictionaryRepository$1$1$emit$1.L$1 = m5142q0;
                                            dictionaryRepository$1$1$emit$1.L$2 = null;
                                            dictionaryRepository$1$1$emit$1.I$0 = i2;
                                            dictionaryRepository$1$1$emit$1.label = 1;
                                        } catch (Throwable th) {
                                            th = th;
                                            int i5 = i2;
                                            str = m5142q0;
                                            i3 = i5;
                                            u55 u55Var2 = Result.f27295e;
                                            m14747a = AbstractC3244b.m14747a(th);
                                            DictionaryRepository dictionaryRepository3 = this.this$0;
                                            if (!(m14747a instanceof Result.Failure)) {
                                            }
                                            CoroutineScope coroutineScope = this.$$this$launch;
                                            m14743b = Result.m14743b(m14747a);
                                            if (m14743b != null) {
                                            }
                                            Result.m14742a(m14747a);
                                            i2 = i3;
                                            DictionaryRepository dictionaryRepository4 = this.this$0;
                                            dictionaryRepository$1$1$emit$1.L$0 = null;
                                            dictionaryRepository$1$1$emit$1.L$1 = null;
                                            dictionaryRepository$1$1$emit$1.L$2 = null;
                                            dictionaryRepository$1$1$emit$1.I$0 = i2;
                                            dictionaryRepository$1$1$emit$1.label = 2;
                                            m22682syncFromBackendIoAF18A = dictionaryRepository4.m22682syncFromBackendIoAF18A(dictionaryRepository$1$1$emit$1);
                                        }
                                        if (dictionaryWordDao.deleteAll(dictionaryRepository$1$1$emit$1) != coroutineSingletons) {
                                            int i6 = i2;
                                            str = m5142q0;
                                            i3 = i6;
                                            m14747a = Unit.f27308a;
                                            u55 u55Var3 = Result.f27295e;
                                            DictionaryRepository dictionaryRepository32 = this.this$0;
                                            if (!(m14747a instanceof Result.Failure)) {
                                            }
                                            CoroutineScope coroutineScope2 = this.$$this$launch;
                                            m14743b = Result.m14743b(m14747a);
                                            if (m14743b != null) {
                                            }
                                            Result.m14742a(m14747a);
                                            i2 = i3;
                                        }
                                    } else {
                                        dictionaryRepository.lastAuthenticatedUserId = m5142q0;
                                    }
                                } else if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                                    this.this$0.lastAuthenticatedUserId = null;
                                    this.this$0.vocabularyCache = null;
                                    DictionaryRepository dictionaryRepository5 = this.this$0;
                                    u55 u55Var4 = Result.f27295e;
                                    DictionaryWordDao dictionaryWordDao2 = dictionaryRepository5.dictionaryWordDao;
                                    dictionaryRepository$1$1$emit$1.L$0 = null;
                                    dictionaryRepository$1$1$emit$1.L$1 = null;
                                    dictionaryRepository$1$1$emit$1.label = 3;
                                }
                                return coroutineSingletons;
                            }
                            ra0.m18540d();
                            return null;
                        }
                        if (i != 1) {
                            if (i == 2) {
                                AbstractC3244b.m14748b(obj);
                                m22682syncFromBackendIoAF18A = ((Result) obj).f27296d;
                                CoroutineScope coroutineScope3 = this.$$this$launch;
                                Throwable m14743b2 = Result.m14743b(m22682syncFromBackendIoAF18A);
                                if (m14743b2 != null) {
                                    db0.m9175y("Failed to sync dictionary after auth update: ", m14743b2.getMessage(), KotlinExtensionKt.tag(coroutineScope3), m14743b2);
                                }
                                Result.m14742a(m22682syncFromBackendIoAF18A);
                                return Unit.f27308a;
                            }
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            Object m14747a2 = Unit.f27308a;
                            u55 u55Var5 = Result.f27295e;
                            CoroutineScope coroutineScope4 = this.$$this$launch;
                            Throwable m14743b3 = Result.m14743b(m14747a2);
                            if (m14743b3 != null) {
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope4), "Failed to clear dictionary on sign out", m14743b3);
                            }
                            Result.m14742a(m14747a2);
                            return Unit.f27308a;
                        }
                        i3 = dictionaryRepository$1$1$emit$1.I$0;
                        str = (String) dictionaryRepository$1$1$emit$1.L$1;
                        try {
                            AbstractC3244b.m14748b(obj);
                            m14747a = Unit.f27308a;
                            u55 u55Var32 = Result.f27295e;
                        } catch (Throwable th2) {
                            th = th2;
                            u55 u55Var22 = Result.f27295e;
                            m14747a = AbstractC3244b.m14747a(th);
                            DictionaryRepository dictionaryRepository322 = this.this$0;
                            if (!(m14747a instanceof Result.Failure)) {
                            }
                            CoroutineScope coroutineScope22 = this.$$this$launch;
                            m14743b = Result.m14743b(m14747a);
                            if (m14743b != null) {
                            }
                            Result.m14742a(m14747a);
                            i2 = i3;
                            DictionaryRepository dictionaryRepository42 = this.this$0;
                            dictionaryRepository$1$1$emit$1.L$0 = null;
                            dictionaryRepository$1$1$emit$1.L$1 = null;
                            dictionaryRepository$1$1$emit$1.L$2 = null;
                            dictionaryRepository$1$1$emit$1.I$0 = i2;
                            dictionaryRepository$1$1$emit$1.label = 2;
                            m22682syncFromBackendIoAF18A = dictionaryRepository42.m22682syncFromBackendIoAF18A(dictionaryRepository$1$1$emit$1);
                        }
                        DictionaryRepository dictionaryRepository3222 = this.this$0;
                        if (!(m14747a instanceof Result.Failure)) {
                            dictionaryRepository3222.lastAuthenticatedUserId = str;
                        }
                        CoroutineScope coroutineScope222 = this.$$this$launch;
                        m14743b = Result.m14743b(m14747a);
                        if (m14743b != null) {
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(coroutineScope222), "Failed to clear dictionary on user change", m14743b);
                        }
                        Result.m14742a(m14747a);
                        i2 = i3;
                        DictionaryRepository dictionaryRepository422 = this.this$0;
                        dictionaryRepository$1$1$emit$1.L$0 = null;
                        dictionaryRepository$1$1$emit$1.L$1 = null;
                        dictionaryRepository$1$1$emit$1.L$2 = null;
                        dictionaryRepository$1$1$emit$1.I$0 = i2;
                        dictionaryRepository$1$1$emit$1.label = 2;
                        m22682syncFromBackendIoAF18A = dictionaryRepository422.m22682syncFromBackendIoAF18A(dictionaryRepository$1$1$emit$1);
                    }
                }
                dictionaryRepository$1$1$emit$1 = new DictionaryRepository$1$1$emit$1(this, nv0Var);
                Object obj2 = dictionaryRepository$1$1$emit$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = dictionaryRepository$1$1$emit$1.label;
                if (i != 0) {
                }
                DictionaryRepository dictionaryRepository4222 = this.this$0;
                dictionaryRepository$1$1$emit$1.L$0 = null;
                dictionaryRepository$1$1$emit$1.L$1 = null;
                dictionaryRepository$1$1$emit$1.L$2 = null;
                dictionaryRepository$1$1$emit$1.I$0 = i2;
                dictionaryRepository$1$1$emit$1.label = 2;
                m22682syncFromBackendIoAF18A = dictionaryRepository4222.m22682syncFromBackendIoAF18A(dictionaryRepository$1$1$emit$1);
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
                return emit((InterfaceC3808vu) obj, (nv0<? super Unit>) nv0Var);
            }
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepositoryKt.java =====
package com.wispr.data.dictionary;

import java.time.Instant;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, m14736d2 = {"parseTimestamp", "", "value", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryRepositoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long parseTimestamp(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            return Instant.parse(str).toEpochMilli();
        } catch (Exception unused) {
            return 0L;
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryRepository_Factory.java =====
package com.wispr.data.dictionary;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class DictionaryRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 dictionaryApiProvider;
    private final xw4 dictionaryWordDaoProvider;

    private DictionaryRepository_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.dictionaryWordDaoProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.dictionaryApiProvider = xw4Var3;
    }

    public static DictionaryRepository_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new DictionaryRepository_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static DictionaryRepository newInstance(DictionaryWordDao dictionaryWordDao, AuthenticatorRepository authenticatorRepository, DictionaryApiProvider dictionaryApiProvider) {
        return new DictionaryRepository(dictionaryWordDao, authenticatorRepository, dictionaryApiProvider);
    }

    @Override // p000.yw4
    public DictionaryRepository get() {
        return newInstance((DictionaryWordDao) this.dictionaryWordDaoProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (DictionaryApiProvider) this.dictionaryApiProvider.get());
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionarySyncException.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionarySyncException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionarySyncException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionarySyncException(String str) {
        super(str);
        str.getClass();
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryWordDao$replaceAll$1.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.p006ui.revenuecatui.components.SensibleDefaults;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryWordDao", m19201f = "DictionaryWordDao.kt", m19202l = {179, SensibleDefaults.X_OFFSET, 181}, m19203m = "replaceAll$suspendImpl", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryWordDao$replaceAll$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictionaryWordDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryWordDao$replaceAll$1(DictionaryWordDao dictionaryWordDao, nv0<? super DictionaryWordDao$replaceAll$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictionaryWordDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DictionaryWordDao.replaceAll$suspendImpl(this.this$0, null, this);
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryWordDao.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;
import p000.nv0;
import p000.ra0;
import p000.ts3;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\nJ-\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u000fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0007H§@¢\u0006\u0004\b\u0018\u0010\u0012J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0007H§@¢\u0006\u0004\b\u001b\u0010\u0012J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010!\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0004\b!\u0010\"J\"\u0010%\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020#H§@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0007H§@¢\u0006\u0004\b'\u0010\u0012J2\u0010*\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020#H§@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u001dH§@¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0013H§@¢\u0006\u0004\b.\u0010-J\u001e\u0010/\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0097@¢\u0006\u0004\b/\u0010\"¨\u00060À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryWordDao;", "", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "", "emptyUuid", "observePersonal", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeTeam", "query", "searchAll", "searchPersonal", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchTeam", "getTeamWords", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "", "limit", "getWordsOnly", "(ILnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "getById", "word", "", "existsByWord", "entity", "", "insert", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lnv0;)Ljava/lang/Object;", "entities", "insertAllSafe", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "", "now", "markDeleted", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteById", "replacement", "modifiedAt", "updateWord", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteAll", "(Lnv0;)Ljava/lang/Object;", "countAllIncludingDeleted", "replaceAll", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface DictionaryWordDao {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static Object replaceAll(DictionaryWordDao dictionaryWordDao, List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
            return DictionaryWordDao.super.replaceAll(list, nv0Var);
        }
    }

    static /* synthetic */ Object getTeamWords$default(DictionaryWordDao dictionaryWordDao, String str, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getTeamWords");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return dictionaryWordDao.getTeamWords(str, nv0Var);
    }

    static /* synthetic */ Object getWordsOnly$default(DictionaryWordDao dictionaryWordDao, int i, nv0 nv0Var, int i2, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: getWordsOnly");
            return null;
        }
        if ((i2 & 1) != 0) {
            i = 200;
        }
        return dictionaryWordDao.getWordsOnly(i, nv0Var);
    }

    static /* synthetic */ Object markDeleted$default(DictionaryWordDao dictionaryWordDao, String str, long j, nv0 nv0Var, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: markDeleted");
            return null;
        }
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return dictionaryWordDao.markDeleted(str, j, nv0Var);
    }

    static /* synthetic */ Flow observePersonal$default(DictionaryWordDao dictionaryWordDao, String str, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: observePersonal");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return dictionaryWordDao.observePersonal(str);
    }

    static /* synthetic */ Flow observeTeam$default(DictionaryWordDao dictionaryWordDao, String str, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: observeTeam");
            return null;
        }
        if ((i & 1) != 0) {
            str = DictionaryWordEntity.EMPTY_UUID;
        }
        return dictionaryWordDao.observeTeam(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
    
        if (r10 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r8.deleteAll(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object replaceAll$suspendImpl(DictionaryWordDao dictionaryWordDao, List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        DictionaryWordDao$replaceAll$1 dictionaryWordDao$replaceAll$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        DictionaryWordDao dictionaryWordDao2;
        List<DictionaryWordEntity> list2;
        if (nv0Var instanceof DictionaryWordDao$replaceAll$1) {
            dictionaryWordDao$replaceAll$1 = (DictionaryWordDao$replaceAll$1) nv0Var;
            int i2 = dictionaryWordDao$replaceAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictionaryWordDao$replaceAll$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictionaryWordDao$replaceAll$1.result;
                coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictionaryWordDao$replaceAll$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    dictionaryWordDao$replaceAll$1.L$0 = dictionaryWordDao;
                    dictionaryWordDao$replaceAll$1.L$1 = list;
                    dictionaryWordDao$replaceAll$1.label = 1;
                } else if (i == 1) {
                    list = (List) dictionaryWordDao$replaceAll$1.L$1;
                    dictionaryWordDao = (DictionaryWordDao) dictionaryWordDao$replaceAll$1.L$0;
                    AbstractC3244b.m14748b(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list2 = (List) dictionaryWordDao$replaceAll$1.L$1;
                        AbstractC3244b.m14748b(obj);
                        return new Integer(list2.size() - ((Number) obj).intValue());
                    }
                    list2 = (List) dictionaryWordDao$replaceAll$1.L$1;
                    dictionaryWordDao2 = (DictionaryWordDao) dictionaryWordDao$replaceAll$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    dictionaryWordDao$replaceAll$1.L$0 = null;
                    dictionaryWordDao$replaceAll$1.L$1 = list2;
                    dictionaryWordDao$replaceAll$1.label = 3;
                    obj = dictionaryWordDao2.countAllIncludingDeleted(dictionaryWordDao$replaceAll$1);
                }
                dictionaryWordDao$replaceAll$1.L$0 = dictionaryWordDao;
                dictionaryWordDao$replaceAll$1.L$1 = list;
                dictionaryWordDao$replaceAll$1.label = 2;
                if (dictionaryWordDao.insertAllSafe(list, dictionaryWordDao$replaceAll$1) != coroutineSingletons) {
                    List<DictionaryWordEntity> list3 = list;
                    dictionaryWordDao2 = dictionaryWordDao;
                    list2 = list3;
                    dictionaryWordDao$replaceAll$1.L$0 = null;
                    dictionaryWordDao$replaceAll$1.L$1 = list2;
                    dictionaryWordDao$replaceAll$1.label = 3;
                    obj = dictionaryWordDao2.countAllIncludingDeleted(dictionaryWordDao$replaceAll$1);
                }
                return coroutineSingletons;
            }
        }
        dictionaryWordDao$replaceAll$1 = new DictionaryWordDao$replaceAll$1(dictionaryWordDao, nv0Var);
        Object obj2 = dictionaryWordDao$replaceAll$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = dictionaryWordDao$replaceAll$1.label;
        if (i != 0) {
        }
        dictionaryWordDao$replaceAll$1.L$0 = dictionaryWordDao;
        dictionaryWordDao$replaceAll$1.L$1 = list;
        dictionaryWordDao$replaceAll$1.label = 2;
        if (dictionaryWordDao.insertAllSafe(list, dictionaryWordDao$replaceAll$1) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    static /* synthetic */ Flow searchPersonal$default(DictionaryWordDao dictionaryWordDao, String str, String str2, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchPersonal");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = DictionaryWordEntity.EMPTY_UUID;
        }
        return dictionaryWordDao.searchPersonal(str, str2);
    }

    static /* synthetic */ Flow searchTeam$default(DictionaryWordDao dictionaryWordDao, String str, String str2, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: searchTeam");
            return null;
        }
        if ((i & 2) != 0) {
            str2 = DictionaryWordEntity.EMPTY_UUID;
        }
        return dictionaryWordDao.searchTeam(str, str2);
    }

    Object countAllIncludingDeleted(nv0<? super Integer> nv0Var);

    Object deleteAll(nv0<? super Unit> nv0Var);

    Object deleteById(String str, nv0<? super Unit> nv0Var);

    Object existsByWord(String str, nv0<? super Boolean> nv0Var);

    Object getById(String str, nv0<? super DictionaryWordEntity> nv0Var);

    Object getTeamWords(String str, nv0<? super List<DictionaryWordEntity>> nv0Var);

    Object getWordsOnly(int i, nv0<? super List<DictionaryWordEntity>> nv0Var);

    Object insert(DictionaryWordEntity dictionaryWordEntity, nv0<? super Unit> nv0Var);

    Object insertAllSafe(List<DictionaryWordEntity> list, nv0<? super Unit> nv0Var);

    Object markDeleted(String str, long j, nv0<? super Unit> nv0Var);

    Flow<List<DictionaryWordEntity>> observeAll();

    Flow<List<DictionaryWordEntity>> observePersonal(String emptyUuid);

    Flow<List<DictionaryWordEntity>> observeTeam(String emptyUuid);

    default Object replaceAll(List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        return replaceAll$suspendImpl(this, list, nv0Var);
    }

    Flow<List<DictionaryWordEntity>> searchAll(String query);

    Flow<List<DictionaryWordEntity>> searchPersonal(String query, String emptyUuid);

    Flow<List<DictionaryWordEntity>> searchTeam(String query, String emptyUuid);

    Object updateWord(String str, String str2, String str3, long j, nv0<? super Unit> nv0Var);
}

// ===== FILE: com/wispr/data/dictionary/DictionaryWordDao_Impl$replaceAll$2.java =====
package com.wispr.data.dictionary;

import flow_api.p014v1.LanguageOuterClass;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.dictionary.DictionaryWordDao_Impl$replaceAll$2", m19201f = "DictionaryWordDao_Impl.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PASHTO_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictionaryWordDao_Impl$replaceAll$2 extends SuspendLambda implements Function1<nv0<? super Integer>, Object> {
    final /* synthetic */ List<DictionaryWordEntity> $entities;
    int label;
    final /* synthetic */ DictionaryWordDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictionaryWordDao_Impl$replaceAll$2(DictionaryWordDao_Impl dictionaryWordDao_Impl, List<DictionaryWordEntity> list, nv0<? super DictionaryWordDao_Impl$replaceAll$2> nv0Var) {
        super(1, nv0Var);
        this.this$0 = dictionaryWordDao_Impl;
        this.$entities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new DictionaryWordDao_Impl$replaceAll$2(this.this$0, this.$entities, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super Integer> nv0Var) {
        return ((DictionaryWordDao_Impl$replaceAll$2) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object replaceAll;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        DictionaryWordDao_Impl dictionaryWordDao_Impl = this.this$0;
        List<DictionaryWordEntity> list = this.$entities;
        this.label = 1;
        replaceAll = super/*com.wispr.data.dictionary.DictionaryWordDao*/.replaceAll(list, this);
        return replaceAll == coroutineSingletons ? coroutineSingletons : replaceAll;
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryWordDao_Impl.java =====
package com.wispr.data.dictionary;

import androidx.room.RoomDatabase;
import androidx.room.util.AbstractC0598a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import p000.C3889y;
import p000.b10;
import p000.db7;
import p000.ea5;
import p000.im1;
import p000.nf4;
import p000.nv0;
import p000.nz2;
import p000.qc1;
import p000.rc1;
import p000.sc1;
import p000.v95;
import p000.vk0;
import p000.w31;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 82\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J+\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010 \u001a\u00020\u000fH\u0096@¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b$\u0010\u001fJ\u0018\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b'\u0010\u001fJ\u0010\u0010(\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b(\u0010)J \u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b.\u0010\u001fJ2\u00101\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020*H\u0096@¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\bH\u0096@¢\u0006\u0004\b3\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0006058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryWordDao_Impl;", "Lcom/wispr/data/dictionary/DictionaryWordDao;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "entity", "", "insert", "(Lcom/wispr/data/dictionary/DictionaryWordEntity;Lnv0;)Ljava/lang/Object;", "", "entities", "insertAllSafe", "(Ljava/util/List;Lnv0;)Ljava/lang/Object;", "", "replaceAll", "Lkotlinx/coroutines/flow/Flow;", "observeAll", "()Lkotlinx/coroutines/flow/Flow;", "", "emptyUuid", "observePersonal", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "observeTeam", "query", "searchAll", "searchPersonal", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "searchTeam", "getTeamWords", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "limit", "getWordsOnly", "(ILnv0;)Ljava/lang/Object;", DiagnosticsEntry.ID_KEY, "getById", "word", "", "existsByWord", "countAllIncludingDeleted", "(Lnv0;)Ljava/lang/Object;", "", "now", "markDeleted", "(Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteById", "replacement", "modifiedAt", "updateWord", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnv0;)Ljava/lang/Object;", "deleteAll", "Landroidx/room/RoomDatabase;", "Lim1;", "__insertAdapterOfDictionaryWordEntity", "Lim1;", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictionaryWordDao_Impl implements DictionaryWordDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RoomDatabase __db;
    private final im1 __insertAdapterOfDictionaryWordEntity;

    public DictionaryWordDao_Impl(RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.__db = roomDatabase;
        this.__insertAdapterOfDictionaryWordEntity = new im1() { // from class: com.wispr.data.dictionary.DictionaryWordDao_Impl.1
            @Override // p000.im1
            public void bind(ea5 statement, DictionaryWordEntity entity) {
                statement.getClass();
                entity.getClass();
                statement.mo9929y(1, entity.getId());
                statement.mo9929y(2, entity.getWord());
                String replacement = entity.getReplacement();
                if (replacement == null) {
                    statement.mo9927m(3);
                } else {
                    statement.mo9929y(3, replacement);
                }
                statement.mo9929y(4, entity.getTeamDictionaryId());
                statement.mo9925k(5, entity.isManual() ? 1L : 0L);
                String source = entity.getSource();
                if (source == null) {
                    statement.mo9927m(6);
                } else {
                    statement.mo9929y(6, source);
                }
                statement.mo9925k(7, entity.isDeleted() ? 1L : 0L);
                statement.mo9925k(8, entity.isSnippet() ? 1L : 0L);
                statement.mo9925k(9, entity.getCreatedAt());
                statement.mo9925k(10, entity.getModifiedAt());
                Long lastUsed = entity.getLastUsed();
                if (lastUsed == null) {
                    statement.mo9927m(11);
                } else {
                    statement.mo9925k(11, lastUsed.longValue());
                }
                statement.mo9925k(12, entity.getFrequencyUsed());
            }

            @Override // p000.im1
            public String createQuery() {
                return "INSERT OR IGNORE INTO `dictionary_words` (`id`,`word`,`replacement`,`teamDictionaryId`,`isManual`,`source`,`isDeleted`,`isSnippet`,`createdAt`,`modifiedAt`,`lastUsed`,`frequencyUsed`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int countAllIncludingDeleted$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            return mo12482D0.mo9923A0() ? (int) mo12482D0.getLong(0) : 0;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteById$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean existsByWord$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            boolean z = false;
            if (mo12482D0.mo9923A0()) {
                z = ((int) mo12482D0.getLong(0)) != 0;
            }
            return z;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictionaryWordEntity getById$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            DictionaryWordEntity dictionaryWordEntity = null;
            if (mo12482D0.mo9923A0()) {
                dictionaryWordEntity = new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12));
            }
            return dictionaryWordEntity;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getTeamWords$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getWordsOnly$lambda$0(String str, int i, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, i);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i2 = m16958m;
                int i3 = m16958m2;
                int i4 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i2;
                m16958m2 = i3;
                m16958m3 = i4;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(DictionaryWordDao_Impl dictionaryWordDao_Impl, DictionaryWordEntity dictionaryWordEntity, v95 v95Var) {
        v95Var.getClass();
        dictionaryWordDao_Impl.__insertAdapterOfDictionaryWordEntity.insert(v95Var, dictionaryWordEntity);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertAllSafe$lambda$0(DictionaryWordDao_Impl dictionaryWordDao_Impl, List list, v95 v95Var) {
        v95Var.getClass();
        dictionaryWordDao_Impl.__insertAdapterOfDictionaryWordEntity.insert(v95Var, (Iterable<Object>) list);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit markDeleted$lambda$0(String str, long j, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9925k(1, j);
            mo12482D0.mo9929y(2, str2);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeAll$lambda$0(String str, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                String mo9928n0 = mo12482D0.mo9928n0(m16958m);
                String mo9928n02 = mo12482D0.mo9928n0(m16958m2);
                int i = m16958m2;
                int i2 = m16958m3;
                int i3 = m16958m4;
                arrayList.add(new DictionaryWordEntity(mo9928n0, mo9928n02, mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m3 = i2;
                m16958m4 = i3;
                m16958m2 = i;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observePersonal$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observeTeam$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m;
                int i2 = m16958m2;
                int i3 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m = i;
                m16958m2 = i2;
                m16958m3 = i3;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchAll$lambda$0(String str, String str2, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str2);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchPersonal$lambda$0(String str, String str2, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str3);
            mo12482D0.mo9929y(3, str3);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List searchTeam$lambda$0(String str, String str2, String str3, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            mo12482D0.mo9929y(2, str3);
            mo12482D0.mo9929y(3, str3);
            int m16958m = nf4.m16958m(mo12482D0, DiagnosticsEntry.ID_KEY);
            int m16958m2 = nf4.m16958m(mo12482D0, "word");
            int m16958m3 = nf4.m16958m(mo12482D0, "replacement");
            int m16958m4 = nf4.m16958m(mo12482D0, "teamDictionaryId");
            int m16958m5 = nf4.m16958m(mo12482D0, "isManual");
            int m16958m6 = nf4.m16958m(mo12482D0, "source");
            int m16958m7 = nf4.m16958m(mo12482D0, "isDeleted");
            int m16958m8 = nf4.m16958m(mo12482D0, "isSnippet");
            int m16958m9 = nf4.m16958m(mo12482D0, "createdAt");
            int m16958m10 = nf4.m16958m(mo12482D0, "modifiedAt");
            int m16958m11 = nf4.m16958m(mo12482D0, "lastUsed");
            int m16958m12 = nf4.m16958m(mo12482D0, "frequencyUsed");
            ArrayList arrayList = new ArrayList();
            while (mo12482D0.mo9923A0()) {
                int i = m16958m2;
                int i2 = m16958m3;
                arrayList.add(new DictionaryWordEntity(mo12482D0.mo9928n0(m16958m), mo12482D0.mo9928n0(m16958m2), mo12482D0.isNull(m16958m3) ? null : mo12482D0.mo9928n0(m16958m3), mo12482D0.mo9928n0(m16958m4), ((int) mo12482D0.getLong(m16958m5)) != 0, mo12482D0.isNull(m16958m6) ? null : mo12482D0.mo9928n0(m16958m6), ((int) mo12482D0.getLong(m16958m7)) != 0, ((int) mo12482D0.getLong(m16958m8)) != 0, mo12482D0.getLong(m16958m9), mo12482D0.getLong(m16958m10), mo12482D0.isNull(m16958m11) ? null : Long.valueOf(mo12482D0.getLong(m16958m11)), (int) mo12482D0.getLong(m16958m12)));
                m16958m2 = i;
                m16958m3 = i2;
            }
            return arrayList;
        } finally {
            mo12482D0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateWord$lambda$0(String str, String str2, String str3, long j, String str4, v95 v95Var) {
        v95Var.getClass();
        ea5 mo12482D0 = v95Var.mo12482D0(str);
        try {
            mo12482D0.mo9929y(1, str2);
            if (str3 == null) {
                mo12482D0.mo9927m(2);
            } else {
                mo12482D0.mo9929y(2, str3);
            }
            mo12482D0.mo9925k(3, j);
            mo12482D0.mo9929y(4, str4);
            mo12482D0.mo9923A0();
            mo12482D0.close();
            return Unit.f27308a;
        } catch (Throwable th) {
            mo12482D0.close();
            throw th;
        }
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object countAllIncludingDeleted(nv0<? super Integer> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        w31 w31Var = new w31(22);
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, w31Var, true, false);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object deleteAll(nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        w31 w31Var = new w31(21);
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, w31Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object deleteById(String str, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        b10 b10Var = new b10(14);
        b10Var.f7369e = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, b10Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object existsByWord(String str, nv0<? super Boolean> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        b10 b10Var = new b10(13);
        b10Var.f7369e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, b10Var, true, false);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object getById(String str, nv0<? super DictionaryWordEntity> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        b10 b10Var = new b10(19);
        b10Var.f7369e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, b10Var, true, false);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object getTeamWords(String str, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        b10 b10Var = new b10(16);
        b10Var.f7369e = str;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, b10Var, true, false);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object getWordsOnly(int i, nv0<? super List<DictionaryWordEntity>> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        vk0 vk0Var = new vk0(1);
        vk0Var.f40457e = i;
        VarHandle.storeStoreFence();
        return AbstractC0598a.m2000e(nv0Var, roomDatabase, vk0Var, true, false);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object insert(DictionaryWordEntity dictionaryWordEntity, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        C3889y c3889y = new C3889y(16);
        c3889y.f42851e = this;
        c3889y.f42852i = dictionaryWordEntity;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, c3889y, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object insertAllSafe(List<DictionaryWordEntity> list, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        C3889y c3889y = new C3889y(17);
        c3889y.f42851e = this;
        c3889y.f42852i = list;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, c3889y, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object markDeleted(String str, long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        rc1 rc1Var = new rc1(0);
        rc1Var.f36330e = j;
        rc1Var.f36331i = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, rc1Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> observeAll() {
        w31 w31Var = new w31(20);
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, w31Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> observePersonal(String emptyUuid) {
        emptyUuid.getClass();
        b10 b10Var = new b10(17);
        b10Var.f7369e = emptyUuid;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, b10Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> observeTeam(String emptyUuid) {
        emptyUuid.getClass();
        b10 b10Var = new b10(15);
        b10Var.f7369e = emptyUuid;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, b10Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object replaceAll(List<DictionaryWordEntity> list, nv0<? super Integer> nv0Var) {
        return AbstractC0598a.m1999d(nv0Var, this.__db, new DictionaryWordDao_Impl$replaceAll$2(this, list, null));
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> searchAll(String query) {
        query.getClass();
        b10 b10Var = new b10(18);
        b10Var.f7369e = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, b10Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> searchPersonal(String query, String emptyUuid) {
        query.getClass();
        emptyUuid.getClass();
        qc1 qc1Var = new qc1(1);
        qc1Var.f35412e = emptyUuid;
        qc1Var.f35413i = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, qc1Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Flow<List<DictionaryWordEntity>> searchTeam(String query, String emptyUuid) {
        query.getClass();
        emptyUuid.getClass();
        qc1 qc1Var = new qc1(0);
        qc1Var.f35412e = emptyUuid;
        qc1Var.f35413i = query;
        VarHandle.storeStoreFence();
        return db7.m9231t(this.__db, new String[]{"dictionary_words"}, qc1Var);
    }

    @Override // com.wispr.data.dictionary.DictionaryWordDao
    public Object updateWord(String str, String str2, String str3, long j, nv0<? super Unit> nv0Var) {
        RoomDatabase roomDatabase = this.__db;
        sc1 sc1Var = new sc1(0);
        sc1Var.f37445e = str2;
        sc1Var.f37446i = str3;
        sc1Var.f37447v = j;
        sc1Var.f37448w = str;
        VarHandle.storeStoreFence();
        Object m2000e = AbstractC0598a.m2000e(nv0Var, roomDatabase, sc1Var, false, true);
        return m2000e == CoroutineSingletons.f27361d ? m2000e : Unit.f27308a;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryWordDao_Impl$Companion;", "", "<init>", "()V", "", "Lnz2;", "getRequiredConverters", "()Ljava/util/List;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<nz2> getRequiredConverters() {
            return EmptyList.f27311d;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/dictionary/DictionaryWordEntity.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00017B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\t\u00100\u001a\u00020\u0011HÆ\u0003J\u008c\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aÊ\u0001*\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u001c\b<\u0012\u0018\b\fJ\u0014\b\u000bB\u0010\b=\u0012\f\b>\u0012\b\b\fJ\u0004\b\b(\u0006¨\u00068"}, m14736d2 = {"Lcom/wispr/data/dictionary/DictionaryWordEntity;", "", DiagnosticsEntry.ID_KEY, "", "word", "replacement", "teamDictionaryId", "isManual", "", "source", "isDeleted", "isSnippet", "createdAt", "", "modifiedAt", "lastUsed", "frequencyUsed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZJJLjava/lang/Long;I)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getWord", "getReplacement", "getTeamDictionaryId", "()Z", "getSource", "getCreatedAt", "()J", "getModifiedAt", "getLastUsed", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFrequencyUsed", "()I", "isTeamWord", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZJJLjava/lang/Long;I)Lcom/wispr/data/dictionary/DictionaryWordEntity;", "equals", "other", "hashCode", "toString", "Companion", "Flow App:shared", "Landroidx/room/Entity;", "tableName", "dictionary_words", "indices", "Landroidx/room/Index;", "value"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DictionaryWordEntity {
    public static final String EMPTY_UUID = "00000000-0000-0000-0000-000000000000";
    public static final int MAX_VOCABULARY_WORDS = 200;
    public static final int MAX_WORD_LENGTH = 60;
    public static final String SOURCE_MANUAL = "manual";
    private final long createdAt;
    private final int frequencyUsed;
    private final String id;
    private final boolean isDeleted;
    private final boolean isManual;
    private final boolean isSnippet;
    private final Long lastUsed;
    private final long modifiedAt;
    private final String replacement;
    private final String source;
    private final String teamDictionaryId;
    private final String word;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DictionaryWordEntity(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, java.lang.String r24, boolean r25, boolean r26, long r27, long r29, java.lang.Long r31, int r32, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
        /*
            r18 = this;
            r0 = r33
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L9
            r6 = r2
            goto Lb
        L9:
            r6 = r21
        Lb:
            r1 = r0 & 8
            if (r1 == 0) goto L13
            java.lang.String r1 = "00000000-0000-0000-0000-000000000000"
            r7 = r1
            goto L15
        L13:
            r7 = r22
        L15:
            r1 = r0 & 16
            if (r1 == 0) goto L1c
            r1 = 1
            r8 = r1
            goto L1e
        L1c:
            r8 = r23
        L1e:
            r1 = r0 & 32
            if (r1 == 0) goto L24
            r9 = r2
            goto L26
        L24:
            r9 = r24
        L26:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L2d
            r10 = r3
            goto L2f
        L2d:
            r10 = r25
        L2f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L35
            r11 = r3
            goto L37
        L35:
            r11 = r26
        L37:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L41
            long r4 = java.lang.System.currentTimeMillis()
            r12 = r4
            goto L43
        L41:
            r12 = r27
        L43:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L4d
            long r4 = java.lang.System.currentTimeMillis()
            r14 = r4
            goto L4f
        L4d:
            r14 = r29
        L4f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L56
            r16 = r2
            goto L58
        L56:
            r16 = r31
        L58:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L65
            r17 = r3
            r4 = r19
            r5 = r20
            r3 = r18
            goto L6d
        L65:
            r17 = r32
            r3 = r18
            r4 = r19
            r5 = r20
        L6d:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.data.dictionary.DictionaryWordEntity.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, long, long, java.lang.Long, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    /* renamed from: component11, reason: from getter */
    public final Long getLastUsed() {
        return this.lastUsed;
    }

    /* renamed from: component12, reason: from getter */
    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReplacement() {
        return this.replacement;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTeamDictionaryId() {
        return this.teamDictionaryId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsManual() {
        return this.isManual;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsDeleted() {
        return this.isDeleted;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsSnippet() {
        return this.isSnippet;
    }

    /* renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final DictionaryWordEntity copy(String id, String word, String replacement, String teamDictionaryId, boolean isManual, String source, boolean isDeleted, boolean isSnippet, long createdAt, long modifiedAt, Long lastUsed, int frequencyUsed) {
        id.getClass();
        word.getClass();
        teamDictionaryId.getClass();
        return new DictionaryWordEntity(id, word, replacement, teamDictionaryId, isManual, source, isDeleted, isSnippet, createdAt, modifiedAt, lastUsed, frequencyUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DictionaryWordEntity)) {
            return false;
        }
        DictionaryWordEntity dictionaryWordEntity = (DictionaryWordEntity) other;
        return Intrinsics.m14858c(this.id, dictionaryWordEntity.id) && Intrinsics.m14858c(this.word, dictionaryWordEntity.word) && Intrinsics.m14858c(this.replacement, dictionaryWordEntity.replacement) && Intrinsics.m14858c(this.teamDictionaryId, dictionaryWordEntity.teamDictionaryId) && this.isManual == dictionaryWordEntity.isManual && Intrinsics.m14858c(this.source, dictionaryWordEntity.source) && this.isDeleted == dictionaryWordEntity.isDeleted && this.isSnippet == dictionaryWordEntity.isSnippet && this.createdAt == dictionaryWordEntity.createdAt && this.modifiedAt == dictionaryWordEntity.modifiedAt && Intrinsics.m14858c(this.lastUsed, dictionaryWordEntity.lastUsed) && this.frequencyUsed == dictionaryWordEntity.frequencyUsed;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    public final String getId() {
        return this.id;
    }

    public final Long getLastUsed() {
        return this.lastUsed;
    }

    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    public final String getReplacement() {
        return this.replacement;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTeamDictionaryId() {
        return this.teamDictionaryId;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(this.id.hashCode() * 31, this.word, 31);
        String str = this.replacement;
        int m20973e = xp5.m20973e(xp5.m20974f((m20974f + (str == null ? 0 : str.hashCode())) * 31, this.teamDictionaryId, 31), 31, this.isManual);
        String str2 = this.source;
        int m19170b = sx2.m19170b(sx2.m19170b(xp5.m20973e(xp5.m20973e((m20973e + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isDeleted), 31, this.isSnippet), 31, this.createdAt), 31, this.modifiedAt);
        Long l = this.lastUsed;
        return Integer.hashCode(this.frequencyUsed) + ((m19170b + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public final boolean isManual() {
        return this.isManual;
    }

    public final boolean isSnippet() {
        return this.isSnippet;
    }

    public final boolean isTeamWord() {
        return !Intrinsics.m14858c(this.teamDictionaryId, EMPTY_UUID);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.word;
        String str3 = this.replacement;
        String str4 = this.teamDictionaryId;
        boolean z = this.isManual;
        String str5 = this.source;
        boolean z2 = this.isDeleted;
        boolean z3 = this.isSnippet;
        long j = this.createdAt;
        long j2 = this.modifiedAt;
        Long l = this.lastUsed;
        int i = this.frequencyUsed;
        StringBuilder m11491m = AbstractC2387g.m11491m("DictionaryWordEntity(id=", str, ", word=", str2, ", replacement=");
        xp5.m20992x(m11491m, str3, ", teamDictionaryId=", str4, ", isManual=");
        m11491m.append(z);
        m11491m.append(", source=");
        m11491m.append(str5);
        m11491m.append(", isDeleted=");
        db0.m9148B(m11491m, z2, ", isSnippet=", z3, ", createdAt=");
        m11491m.append(j);
        AbstractC2387g.m11477C(m11491m, ", modifiedAt=", j2, ", lastUsed=");
        m11491m.append(l);
        m11491m.append(", frequencyUsed=");
        m11491m.append(i);
        m11491m.append(")");
        return m11491m.toString();
    }

    public DictionaryWordEntity(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, boolean z3, long j, long j2, Long l, int i) {
        xp5.m20991w(str, str2, str4);
        this.id = str;
        this.word = str2;
        this.replacement = str3;
        this.teamDictionaryId = str4;
        this.isManual = z;
        this.source = str5;
        this.isDeleted = z2;
        this.isSnippet = z3;
        this.createdAt = j;
        this.modifiedAt = j2;
        this.lastUsed = l;
        this.frequencyUsed = i;
    }
}

// ===== FILE: com/wispr/data/dictionary/GeneratedJsonAdapter.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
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

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m14736d2 = {"Lcom/wispr/data/dictionary/TeamDictionaryResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/data/dictionary/TeamDictionaryResponse;)V", "Luw2;", "options", "Luw2;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "nullableStringAdapter", "", "booleanAdapter", "", "intAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.data.dictionary.TeamDictionaryResponseJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<TeamDictionaryResponse> {
    private final JsonAdapter<Boolean> booleanAdapter;
    private volatile Constructor<TeamDictionaryResponse> constructorRef;
    private final JsonAdapter<Integer> intAdapter;
    private final JsonAdapter<String> nullableStringAdapter;
    private final uw2 options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a(DiagnosticsEntry.ID_KEY, "team_id", "creator_id", "word", "replacement", "is_manual", "source", "is_deleted", "is_snippet", "created_at", "modified_at", "last_used", "frequency_used");
        EmptySet emptySet = EmptySet.f27313d;
        this.stringAdapter = c1694g.m4971c(String.class, emptySet, DiagnosticsEntry.ID_KEY);
        this.nullableStringAdapter = c1694g.m4971c(String.class, emptySet, "creatorId");
        this.booleanAdapter = c1694g.m4971c(Boolean.TYPE, emptySet, "isManual");
        this.intAdapter = c1694g.m4971c(Integer.TYPE, emptySet, "frequencyUsed");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public TeamDictionaryResponse fromJson(vw2 reader) {
        reader.getClass();
        Boolean bool = Boolean.FALSE;
        reader.mo14452g();
        int i = -1;
        Boolean bool2 = bool;
        Boolean bool3 = bool2;
        Boolean bool4 = bool3;
        Integer num = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (reader.mo14427D()) {
            switch (reader.mo14429H0(this.options)) {
                case -1:
                    reader.mo14431J0();
                    reader.mo14433K0();
                    break;
                case 0:
                    str2 = this.stringAdapter.fromJson(reader);
                    if (str2 == null) {
                        throw fl6.m10583m(DiagnosticsEntry.ID_KEY, DiagnosticsEntry.ID_KEY, reader);
                    }
                    break;
                case 1:
                    str3 = this.stringAdapter.fromJson(reader);
                    if (str3 == null) {
                        throw fl6.m10583m("teamId", "team_id", reader);
                    }
                    break;
                case 2:
                    str4 = this.nullableStringAdapter.fromJson(reader);
                    i &= -5;
                    break;
                case 3:
                    str5 = this.stringAdapter.fromJson(reader);
                    if (str5 == null) {
                        throw fl6.m10583m("word", "word", reader);
                    }
                    break;
                case 4:
                    str6 = this.nullableStringAdapter.fromJson(reader);
                    i &= -17;
                    break;
                case 5:
                    bool2 = this.booleanAdapter.fromJson(reader);
                    if (bool2 == null) {
                        throw fl6.m10583m("isManual", "is_manual", reader);
                    }
                    i &= -33;
                    break;
                case 6:
                    str7 = this.nullableStringAdapter.fromJson(reader);
                    i &= -65;
                    break;
                case 7:
                    bool3 = this.booleanAdapter.fromJson(reader);
                    if (bool3 == null) {
                        throw fl6.m10583m("isDeleted", "is_deleted", reader);
                    }
                    i &= -129;
                    break;
                case 8:
                    bool4 = this.booleanAdapter.fromJson(reader);
                    if (bool4 == null) {
                        throw fl6.m10583m("isSnippet", "is_snippet", reader);
                    }
                    i &= -257;
                    break;
                case 9:
                    str = this.nullableStringAdapter.fromJson(reader);
                    i &= -513;
                    break;
                case 10:
                    str8 = this.nullableStringAdapter.fromJson(reader);
                    i &= -1025;
                    break;
                case 11:
                    str9 = this.nullableStringAdapter.fromJson(reader);
                    i &= -2049;
                    break;
                case 12:
                    num = this.intAdapter.fromJson(reader);
                    if (num == null) {
                        throw fl6.m10583m("frequencyUsed", "frequency_used", reader);
                    }
                    i &= -4097;
                    break;
            }
        }
        reader.mo14455w();
        if (i == -8181) {
            if (str2 == null) {
                throw fl6.m10577g(DiagnosticsEntry.ID_KEY, DiagnosticsEntry.ID_KEY, reader);
            }
            if (str3 == null) {
                throw fl6.m10577g("teamId", "team_id", reader);
            }
            if (str5 == null) {
                throw fl6.m10577g("word", "word", reader);
            }
            return new TeamDictionaryResponse(str2, str3, str4, str5, str6, bool2.booleanValue(), str7, bool3.booleanValue(), bool4.booleanValue(), str, str8, str9, num.intValue());
        }
        Constructor<TeamDictionaryResponse> constructor = this.constructorRef;
        if (constructor == null) {
            Class cls = Integer.TYPE;
            Class cls2 = fl6.f18212c;
            Class cls3 = Boolean.TYPE;
            constructor = TeamDictionaryResponse.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, cls3, String.class, cls3, cls3, String.class, String.class, String.class, cls, cls, cls2);
            this.constructorRef = constructor;
            constructor.getClass();
        }
        if (str2 == null) {
            throw fl6.m10577g(DiagnosticsEntry.ID_KEY, DiagnosticsEntry.ID_KEY, reader);
        }
        if (str3 == null) {
            throw fl6.m10577g("teamId", "team_id", reader);
        }
        if (str5 == null) {
            throw fl6.m10577g("word", "word", reader);
        }
        TeamDictionaryResponse newInstance = constructor.newInstance(str2, str3, str4, str5, str6, bool2, str7, bool3, bool4, str, str8, str9, num, Integer.valueOf(i), null);
        newInstance.getClass();
        return newInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, TeamDictionaryResponse value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K(DiagnosticsEntry.ID_KEY);
        this.stringAdapter.toJson(writer, (ox2) value_.getId());
        writer.mo4960K("team_id");
        this.stringAdapter.toJson(writer, (ox2) value_.getTeamId());
        writer.mo4960K("creator_id");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getCreatorId());
        writer.mo4960K("word");
        this.stringAdapter.toJson(writer, (ox2) value_.getWord());
        writer.mo4960K("replacement");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getReplacement());
        writer.mo4960K("is_manual");
        this.booleanAdapter.toJson(writer, (ox2) Boolean.valueOf(value_.isManual()));
        writer.mo4960K("source");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getSource());
        writer.mo4960K("is_deleted");
        this.booleanAdapter.toJson(writer, (ox2) Boolean.valueOf(value_.isDeleted()));
        writer.mo4960K("is_snippet");
        this.booleanAdapter.toJson(writer, (ox2) Boolean.valueOf(value_.isSnippet()));
        writer.mo4960K("created_at");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getCreatedAt());
        writer.mo4960K("modified_at");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getModifiedAt());
        writer.mo4960K("last_used");
        this.nullableStringAdapter.toJson(writer, (ox2) value_.getLastUsed());
        writer.mo4960K("frequency_used");
        this.intAdapter.toJson(writer, (ox2) Integer.valueOf(value_.getFrequencyUsed()));
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(44);
        sb.append("GeneratedJsonAdapter(TeamDictionaryResponse)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/data/dictionary/PersonalDictionaryResponse.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.xp5;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B±\u0002\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0018\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0016\b\u0003\u0010\b\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0016\b\u0003\u0010\n\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0018\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0016\b\u0003\u0010\u000e\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0016\b\u0003\u0010\u0010\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011\u0012\u0018\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0013\u0012\u0018\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0015\u0012\u0018\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0017\u0012\u0016\b\u0003\u0010\u0018\u001a\u00020\u0019:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u00106\u001a\u000207J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0019HÆ\u0003J³\u0002\u0010D\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00022\u0016\b\u0003\u0010\u0006\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0018\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00072\u0016\b\u0003\u0010\b\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t2\u0016\b\u0003\u0010\n\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f2\u0018\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r2\u0016\b\u0003\u0010\u000e\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f2\u0016\b\u0003\u0010\u0010\u001a\u00020\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00112\u0018\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00132\u0018\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00152\u0018\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00172\u0016\b\u0003\u0010\u0018\u001a\u00020\u0019:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001aHÆ\u0001J\u0014\u0010E\u001a\u00020\u000b2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010G\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010H\u001a\u00020\u0003HÖ\u0081\u0004R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R,\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R*\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R*\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u001e\u001a\u0004\b\n\u0010(R,\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 R*\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001e\u001a\u0004\b\u000e\u0010(R*\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001e\u001a\u0004\b\u0010\u0010(R,\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010 R,\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 R,\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010 R*\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u001e\u001a\u0004\b4\u00105Ê\u0001\f\bJ\u0012\b\bK\u0012\u0004\b\u0007\u0010\u0002¨\u0006I"}, m14736d2 = {"Lcom/wispr/data/dictionary/PersonalDictionaryResponse;", "", DiagnosticsEntry.ID_KEY, "", "Lcom/squareup/moshi/Json;", "name", "word", "replacement", "teamDictionaryId", "team_dictionary_id", "isManual", "", "is_manual", "source", "isDeleted", "is_deleted", "isSnippet", "is_snippet", "createdAt", "created_at", "modifiedAt", "modified_at", "lastUsed", "last_used", "frequencyUsed", "", "frequency_used", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getWord$annotations", "getWord", "getReplacement$annotations", "getReplacement", "getTeamDictionaryId$annotations", "getTeamDictionaryId", "isManual$annotations", "()Z", "getSource$annotations", "getSource", "isDeleted$annotations", "isSnippet$annotations", "getCreatedAt$annotations", "getCreatedAt", "getModifiedAt$annotations", "getModifiedAt", "getLastUsed$annotations", "getLastUsed", "getFrequencyUsed$annotations", "getFrequencyUsed", "()I", "toEntity", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class PersonalDictionaryResponse {
    private final String createdAt;
    private final int frequencyUsed;
    private final String id;
    private final boolean isDeleted;
    private final boolean isManual;
    private final boolean isSnippet;
    private final String lastUsed;
    private final String modifiedAt;
    private final String replacement;
    private final String source;
    private final String teamDictionaryId;
    private final String word;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PersonalDictionaryResponse(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, java.lang.String r22, boolean r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, int r28, int r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
        /*
            r16 = this;
            r0 = r29
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L9
            r6 = r2
            goto Lb
        L9:
            r6 = r19
        Lb:
            r1 = r0 & 8
            if (r1 == 0) goto L13
            java.lang.String r1 = "00000000-0000-0000-0000-000000000000"
            r7 = r1
            goto L15
        L13:
            r7 = r20
        L15:
            r1 = r0 & 16
            if (r1 == 0) goto L1c
            r1 = 1
            r8 = r1
            goto L1e
        L1c:
            r8 = r21
        L1e:
            r1 = r0 & 32
            if (r1 == 0) goto L24
            r9 = r2
            goto L26
        L24:
            r9 = r22
        L26:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L2d
            r10 = r3
            goto L2f
        L2d:
            r10 = r23
        L2f:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L35
            r11 = r3
            goto L37
        L35:
            r11 = r24
        L37:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d
            r12 = r2
            goto L3f
        L3d:
            r12 = r25
        L3f:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L45
            r13 = r2
            goto L47
        L45:
            r13 = r26
        L47:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4d
            r14 = r2
            goto L4f
        L4d:
            r14 = r27
        L4f:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L5b
            r15 = r3
            r4 = r17
            r5 = r18
            r3 = r16
            goto L63
        L5b:
            r15 = r28
            r3 = r16
            r4 = r17
            r5 = r18
        L63:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.data.dictionary.PersonalDictionaryResponse.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ PersonalDictionaryResponse copy$default(PersonalDictionaryResponse personalDictionaryResponse, String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, boolean z3, String str6, String str7, String str8, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = personalDictionaryResponse.id;
        }
        if ((i2 & 2) != 0) {
            str2 = personalDictionaryResponse.word;
        }
        if ((i2 & 4) != 0) {
            str3 = personalDictionaryResponse.replacement;
        }
        if ((i2 & 8) != 0) {
            str4 = personalDictionaryResponse.teamDictionaryId;
        }
        if ((i2 & 16) != 0) {
            z = personalDictionaryResponse.isManual;
        }
        if ((i2 & 32) != 0) {
            str5 = personalDictionaryResponse.source;
        }
        if ((i2 & 64) != 0) {
            z2 = personalDictionaryResponse.isDeleted;
        }
        if ((i2 & 128) != 0) {
            z3 = personalDictionaryResponse.isSnippet;
        }
        if ((i2 & y13.f42929j) != 0) {
            str6 = personalDictionaryResponse.createdAt;
        }
        if ((i2 & 512) != 0) {
            str7 = personalDictionaryResponse.modifiedAt;
        }
        if ((i2 & 1024) != 0) {
            str8 = personalDictionaryResponse.lastUsed;
        }
        if ((i2 & 2048) != 0) {
            i = personalDictionaryResponse.frequencyUsed;
        }
        String str9 = str8;
        int i3 = i;
        String str10 = str6;
        String str11 = str7;
        boolean z4 = z2;
        boolean z5 = z3;
        boolean z6 = z;
        String str12 = str5;
        return personalDictionaryResponse.copy(str, str2, str3, str4, z6, str12, z4, z5, str10, str11, str9, i3);
    }

    @yu2(name = "created_at")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @yu2(name = "frequency_used")
    public static /* synthetic */ void getFrequencyUsed$annotations() {
    }

    @yu2(name = DiagnosticsEntry.ID_KEY)
    public static /* synthetic */ void getId$annotations() {
    }

    @yu2(name = "last_used")
    public static /* synthetic */ void getLastUsed$annotations() {
    }

    @yu2(name = "modified_at")
    public static /* synthetic */ void getModifiedAt$annotations() {
    }

    @yu2(name = "replacement")
    public static /* synthetic */ void getReplacement$annotations() {
    }

    @yu2(name = "source")
    public static /* synthetic */ void getSource$annotations() {
    }

    @yu2(name = "team_dictionary_id")
    public static /* synthetic */ void getTeamDictionaryId$annotations() {
    }

    @yu2(name = "word")
    public static /* synthetic */ void getWord$annotations() {
    }

    @yu2(name = "is_deleted")
    public static /* synthetic */ void isDeleted$annotations() {
    }

    @yu2(name = "is_manual")
    public static /* synthetic */ void isManual$annotations() {
    }

    @yu2(name = "is_snippet")
    public static /* synthetic */ void isSnippet$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLastUsed() {
        return this.lastUsed;
    }

    /* renamed from: component12, reason: from getter */
    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReplacement() {
        return this.replacement;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTeamDictionaryId() {
        return this.teamDictionaryId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsManual() {
        return this.isManual;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsDeleted() {
        return this.isDeleted;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsSnippet() {
        return this.isSnippet;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final PersonalDictionaryResponse copy(@yu2(name = "id") String id, @yu2(name = "word") String word, @yu2(name = "replacement") String replacement, @yu2(name = "team_dictionary_id") String teamDictionaryId, @yu2(name = "is_manual") boolean isManual, @yu2(name = "source") String source, @yu2(name = "is_deleted") boolean isDeleted, @yu2(name = "is_snippet") boolean isSnippet, @yu2(name = "created_at") String createdAt, @yu2(name = "modified_at") String modifiedAt, @yu2(name = "last_used") String lastUsed, @yu2(name = "frequency_used") int frequencyUsed) {
        id.getClass();
        word.getClass();
        teamDictionaryId.getClass();
        return new PersonalDictionaryResponse(id, word, replacement, teamDictionaryId, isManual, source, isDeleted, isSnippet, createdAt, modifiedAt, lastUsed, frequencyUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalDictionaryResponse)) {
            return false;
        }
        PersonalDictionaryResponse personalDictionaryResponse = (PersonalDictionaryResponse) other;
        return Intrinsics.m14858c(this.id, personalDictionaryResponse.id) && Intrinsics.m14858c(this.word, personalDictionaryResponse.word) && Intrinsics.m14858c(this.replacement, personalDictionaryResponse.replacement) && Intrinsics.m14858c(this.teamDictionaryId, personalDictionaryResponse.teamDictionaryId) && this.isManual == personalDictionaryResponse.isManual && Intrinsics.m14858c(this.source, personalDictionaryResponse.source) && this.isDeleted == personalDictionaryResponse.isDeleted && this.isSnippet == personalDictionaryResponse.isSnippet && Intrinsics.m14858c(this.createdAt, personalDictionaryResponse.createdAt) && Intrinsics.m14858c(this.modifiedAt, personalDictionaryResponse.modifiedAt) && Intrinsics.m14858c(this.lastUsed, personalDictionaryResponse.lastUsed) && this.frequencyUsed == personalDictionaryResponse.frequencyUsed;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLastUsed() {
        return this.lastUsed;
    }

    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    public final String getReplacement() {
        return this.replacement;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTeamDictionaryId() {
        return this.teamDictionaryId;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(this.id.hashCode() * 31, this.word, 31);
        String str = this.replacement;
        int m20973e = xp5.m20973e(xp5.m20974f((m20974f + (str == null ? 0 : str.hashCode())) * 31, this.teamDictionaryId, 31), 31, this.isManual);
        String str2 = this.source;
        int m20973e2 = xp5.m20973e(xp5.m20973e((m20973e + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isDeleted), 31, this.isSnippet);
        String str3 = this.createdAt;
        int hashCode = (m20973e2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.modifiedAt;
        int hashCode2 = (hashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lastUsed;
        return Integer.hashCode(this.frequencyUsed) + ((hashCode2 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public final boolean isManual() {
        return this.isManual;
    }

    public final boolean isSnippet() {
        return this.isSnippet;
    }

    public final DictionaryWordEntity toEntity() {
        Long l;
        long parseTimestamp;
        String str = this.id;
        String str2 = this.word;
        String str3 = this.replacement;
        String str4 = this.teamDictionaryId;
        boolean z = this.isManual;
        String str5 = this.source;
        boolean z2 = this.isDeleted;
        boolean z3 = this.isSnippet;
        String str6 = this.createdAt;
        long parseTimestamp2 = str6 != null ? DictionaryRepositoryKt.parseTimestamp(str6) : 0L;
        String str7 = this.modifiedAt;
        long parseTimestamp3 = str7 != null ? DictionaryRepositoryKt.parseTimestamp(str7) : 0L;
        String str8 = this.lastUsed;
        if (str8 != null) {
            parseTimestamp = DictionaryRepositoryKt.parseTimestamp(str8);
            l = Long.valueOf(parseTimestamp);
        } else {
            l = null;
        }
        return new DictionaryWordEntity(str, str2, str3, str4, z, str5, z2, z3, parseTimestamp2, parseTimestamp3, l, this.frequencyUsed);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.word;
        String str3 = this.replacement;
        String str4 = this.teamDictionaryId;
        boolean z = this.isManual;
        String str5 = this.source;
        boolean z2 = this.isDeleted;
        boolean z3 = this.isSnippet;
        String str6 = this.createdAt;
        String str7 = this.modifiedAt;
        String str8 = this.lastUsed;
        int i = this.frequencyUsed;
        StringBuilder m11491m = AbstractC2387g.m11491m("PersonalDictionaryResponse(id=", str, ", word=", str2, ", replacement=");
        xp5.m20992x(m11491m, str3, ", teamDictionaryId=", str4, ", isManual=");
        m11491m.append(z);
        m11491m.append(", source=");
        m11491m.append(str5);
        m11491m.append(", isDeleted=");
        db0.m9148B(m11491m, z2, ", isSnippet=", z3, ", createdAt=");
        xp5.m20992x(m11491m, str6, ", modifiedAt=", str7, ", lastUsed=");
        m11491m.append(str8);
        m11491m.append(", frequencyUsed=");
        m11491m.append(i);
        m11491m.append(")");
        return m11491m.toString();
    }

    public PersonalDictionaryResponse(@yu2(name = "id") String str, @yu2(name = "word") String str2, @yu2(name = "replacement") String str3, @yu2(name = "team_dictionary_id") String str4, @yu2(name = "is_manual") boolean z, @yu2(name = "source") String str5, @yu2(name = "is_deleted") boolean z2, @yu2(name = "is_snippet") boolean z3, @yu2(name = "created_at") String str6, @yu2(name = "modified_at") String str7, @yu2(name = "last_used") String str8, @yu2(name = "frequency_used") int i) {
        xp5.m20991w(str, str2, str4);
        this.id = str;
        this.word = str2;
        this.replacement = str3;
        this.teamDictionaryId = str4;
        this.isManual = z;
        this.source = str5;
        this.isDeleted = z2;
        this.isSnippet = z3;
        this.createdAt = str6;
        this.modifiedAt = str7;
        this.lastUsed = str8;
        this.frequencyUsed = i;
    }
}

// ===== FILE: com/wispr/data/dictionary/TeamDictionaryResponse.java =====
package com.wispr.data.dictionary;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.hv2;
import p000.xp5;
import p000.y13;
import p000.yu2;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BË\u0002\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0016\b\u0001\u0010\n\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0018\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0016\b\u0003\u0010\f\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0018\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0016\b\u0003\u0010\u0010\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011\u0012\u0016\b\u0003\u0010\u0012\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0013\u0012\u0018\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0015\u0012\u0018\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0017\u0012\u0018\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0019\u0012\u0016\b\u0003\u0010\u001a\u001a\u00020\u001b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010:\u001a\u00020;J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u001bHÆ\u0003JÍ\u0002\u0010I\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00022\u0016\b\u0003\u0010\u0006\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00072\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t2\u0016\b\u0003\u0010\n\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n2\u0018\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b2\u0016\b\u0003\u0010\f\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e2\u0018\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f2\u0016\b\u0003\u0010\u0010\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00112\u0016\b\u0003\u0010\u0012\u001a\u00020\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00132\u0018\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00152\u0018\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00172\u0018\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00192\u0016\b\u0003\u0010\u001a\u001a\u00020\u001b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001cHÆ\u0001J\u0014\u0010J\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010M\u001a\u00020\u0003HÖ\u0081\u0004R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R,\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R*\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R,\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R*\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010 \u001a\u0004\b\f\u0010,R,\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R*\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010 \u001a\u0004\b\u0010\u0010,R*\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010 \u001a\u0004\b\u0012\u0010,R,\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010 \u001a\u0004\b2\u0010\"R,\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010 \u001a\u0004\b4\u0010\"R,\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010 \u001a\u0004\b6\u0010\"R*\u0010\u001a\u001a\u00020\u001b8\u0006X\u0087\u0004r\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001c¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010 \u001a\u0004\b8\u00109Ê\u0001\f\bO\u0012\b\bP\u0012\u0004\b\u0007\u0010\u0002¨\u0006N"}, m14736d2 = {"Lcom/wispr/data/dictionary/TeamDictionaryResponse;", "", DiagnosticsEntry.ID_KEY, "", "Lcom/squareup/moshi/Json;", "name", "teamId", "team_id", "creatorId", "creator_id", "word", "replacement", "isManual", "", "is_manual", "source", "isDeleted", "is_deleted", "isSnippet", "is_snippet", "createdAt", "created_at", "modifiedAt", "modified_at", "lastUsed", "last_used", "frequencyUsed", "", "frequency_used", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getTeamId$annotations", "getTeamId", "getCreatorId$annotations", "getCreatorId", "getWord$annotations", "getWord", "getReplacement$annotations", "getReplacement", "isManual$annotations", "()Z", "getSource$annotations", "getSource", "isDeleted$annotations", "isSnippet$annotations", "getCreatedAt$annotations", "getCreatedAt", "getModifiedAt$annotations", "getModifiedAt", "getLastUsed$annotations", "getLastUsed", "getFrequencyUsed$annotations", "getFrequencyUsed", "()I", "toEntity", "Lcom/wispr/data/dictionary/DictionaryWordEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class TeamDictionaryResponse {
    private final String createdAt;
    private final String creatorId;
    private final int frequencyUsed;
    private final String id;
    private final boolean isDeleted;
    private final boolean isManual;
    private final boolean isSnippet;
    private final String lastUsed;
    private final String modifiedAt;
    private final String replacement;
    private final String source;
    private final String teamId;
    private final String word;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TeamDictionaryResponse(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, java.lang.String r24, boolean r25, boolean r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
        /*
            r17 = this;
            r0 = r31
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L9
            r6 = r2
            goto Lb
        L9:
            r6 = r20
        Lb:
            r1 = r0 & 16
            if (r1 == 0) goto L11
            r8 = r2
            goto L13
        L11:
            r8 = r22
        L13:
            r1 = r0 & 32
            if (r1 == 0) goto L1a
            r1 = 1
            r9 = r1
            goto L1c
        L1a:
            r9 = r23
        L1c:
            r1 = r0 & 64
            if (r1 == 0) goto L22
            r10 = r2
            goto L24
        L22:
            r10 = r24
        L24:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r3 = 0
            if (r1 == 0) goto L2b
            r11 = r3
            goto L2d
        L2b:
            r11 = r25
        L2d:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L33
            r12 = r3
            goto L35
        L33:
            r12 = r26
        L35:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3b
            r13 = r2
            goto L3d
        L3b:
            r13 = r27
        L3d:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L43
            r14 = r2
            goto L45
        L43:
            r14 = r28
        L45:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L4b
            r15 = r2
            goto L4d
        L4b:
            r15 = r29
        L4d:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L5c
            r16 = r3
            r4 = r18
            r5 = r19
            r7 = r21
            r3 = r17
            goto L66
        L5c:
            r16 = r30
            r3 = r17
            r4 = r18
            r5 = r19
            r7 = r21
        L66:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.data.dictionary.TeamDictionaryResponse.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ TeamDictionaryResponse copy$default(TeamDictionaryResponse teamDictionaryResponse, String str, String str2, String str3, String str4, String str5, boolean z, String str6, boolean z2, boolean z3, String str7, String str8, String str9, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = teamDictionaryResponse.id;
        }
        return teamDictionaryResponse.copy(str, (i2 & 2) != 0 ? teamDictionaryResponse.teamId : str2, (i2 & 4) != 0 ? teamDictionaryResponse.creatorId : str3, (i2 & 8) != 0 ? teamDictionaryResponse.word : str4, (i2 & 16) != 0 ? teamDictionaryResponse.replacement : str5, (i2 & 32) != 0 ? teamDictionaryResponse.isManual : z, (i2 & 64) != 0 ? teamDictionaryResponse.source : str6, (i2 & 128) != 0 ? teamDictionaryResponse.isDeleted : z2, (i2 & y13.f42929j) != 0 ? teamDictionaryResponse.isSnippet : z3, (i2 & 512) != 0 ? teamDictionaryResponse.createdAt : str7, (i2 & 1024) != 0 ? teamDictionaryResponse.modifiedAt : str8, (i2 & 2048) != 0 ? teamDictionaryResponse.lastUsed : str9, (i2 & 4096) != 0 ? teamDictionaryResponse.frequencyUsed : i);
    }

    @yu2(name = "created_at")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @yu2(name = "creator_id")
    public static /* synthetic */ void getCreatorId$annotations() {
    }

    @yu2(name = "frequency_used")
    public static /* synthetic */ void getFrequencyUsed$annotations() {
    }

    @yu2(name = DiagnosticsEntry.ID_KEY)
    public static /* synthetic */ void getId$annotations() {
    }

    @yu2(name = "last_used")
    public static /* synthetic */ void getLastUsed$annotations() {
    }

    @yu2(name = "modified_at")
    public static /* synthetic */ void getModifiedAt$annotations() {
    }

    @yu2(name = "replacement")
    public static /* synthetic */ void getReplacement$annotations() {
    }

    @yu2(name = "source")
    public static /* synthetic */ void getSource$annotations() {
    }

    @yu2(name = "team_id")
    public static /* synthetic */ void getTeamId$annotations() {
    }

    @yu2(name = "word")
    public static /* synthetic */ void getWord$annotations() {
    }

    @yu2(name = "is_deleted")
    public static /* synthetic */ void isDeleted$annotations() {
    }

    @yu2(name = "is_manual")
    public static /* synthetic */ void isManual$annotations() {
    }

    @yu2(name = "is_snippet")
    public static /* synthetic */ void isSnippet$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component11, reason: from getter */
    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    /* renamed from: component12, reason: from getter */
    public final String getLastUsed() {
        return this.lastUsed;
    }

    /* renamed from: component13, reason: from getter */
    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTeamId() {
        return this.teamId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCreatorId() {
        return this.creatorId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReplacement() {
        return this.replacement;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsManual() {
        return this.isManual;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDeleted() {
        return this.isDeleted;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsSnippet() {
        return this.isSnippet;
    }

    public final TeamDictionaryResponse copy(@yu2(name = "id") String id, @yu2(name = "team_id") String teamId, @yu2(name = "creator_id") String creatorId, @yu2(name = "word") String word, @yu2(name = "replacement") String replacement, @yu2(name = "is_manual") boolean isManual, @yu2(name = "source") String source, @yu2(name = "is_deleted") boolean isDeleted, @yu2(name = "is_snippet") boolean isSnippet, @yu2(name = "created_at") String createdAt, @yu2(name = "modified_at") String modifiedAt, @yu2(name = "last_used") String lastUsed, @yu2(name = "frequency_used") int frequencyUsed) {
        id.getClass();
        teamId.getClass();
        word.getClass();
        return new TeamDictionaryResponse(id, teamId, creatorId, word, replacement, isManual, source, isDeleted, isSnippet, createdAt, modifiedAt, lastUsed, frequencyUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeamDictionaryResponse)) {
            return false;
        }
        TeamDictionaryResponse teamDictionaryResponse = (TeamDictionaryResponse) other;
        return Intrinsics.m14858c(this.id, teamDictionaryResponse.id) && Intrinsics.m14858c(this.teamId, teamDictionaryResponse.teamId) && Intrinsics.m14858c(this.creatorId, teamDictionaryResponse.creatorId) && Intrinsics.m14858c(this.word, teamDictionaryResponse.word) && Intrinsics.m14858c(this.replacement, teamDictionaryResponse.replacement) && this.isManual == teamDictionaryResponse.isManual && Intrinsics.m14858c(this.source, teamDictionaryResponse.source) && this.isDeleted == teamDictionaryResponse.isDeleted && this.isSnippet == teamDictionaryResponse.isSnippet && Intrinsics.m14858c(this.createdAt, teamDictionaryResponse.createdAt) && Intrinsics.m14858c(this.modifiedAt, teamDictionaryResponse.modifiedAt) && Intrinsics.m14858c(this.lastUsed, teamDictionaryResponse.lastUsed) && this.frequencyUsed == teamDictionaryResponse.frequencyUsed;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getCreatorId() {
        return this.creatorId;
    }

    public final int getFrequencyUsed() {
        return this.frequencyUsed;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLastUsed() {
        return this.lastUsed;
    }

    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    public final String getReplacement() {
        return this.replacement;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTeamId() {
        return this.teamId;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(this.id.hashCode() * 31, this.teamId, 31);
        String str = this.creatorId;
        int m20974f2 = xp5.m20974f((m20974f + (str == null ? 0 : str.hashCode())) * 31, this.word, 31);
        String str2 = this.replacement;
        int m20973e = xp5.m20973e((m20974f2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isManual);
        String str3 = this.source;
        int m20973e2 = xp5.m20973e(xp5.m20973e((m20973e + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isDeleted), 31, this.isSnippet);
        String str4 = this.createdAt;
        int hashCode = (m20973e2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.modifiedAt;
        int hashCode2 = (hashCode + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lastUsed;
        return Integer.hashCode(this.frequencyUsed) + ((hashCode2 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public final boolean isManual() {
        return this.isManual;
    }

    public final boolean isSnippet() {
        return this.isSnippet;
    }

    public final DictionaryWordEntity toEntity() {
        Long l;
        long parseTimestamp;
        String str = this.id;
        String str2 = this.word;
        String str3 = this.replacement;
        String str4 = this.teamId;
        boolean z = this.isManual;
        String str5 = this.source;
        boolean z2 = this.isDeleted;
        boolean z3 = this.isSnippet;
        String str6 = this.createdAt;
        long parseTimestamp2 = str6 != null ? DictionaryRepositoryKt.parseTimestamp(str6) : 0L;
        String str7 = this.modifiedAt;
        long parseTimestamp3 = str7 != null ? DictionaryRepositoryKt.parseTimestamp(str7) : 0L;
        String str8 = this.lastUsed;
        if (str8 != null) {
            parseTimestamp = DictionaryRepositoryKt.parseTimestamp(str8);
            l = Long.valueOf(parseTimestamp);
        } else {
            l = null;
        }
        return new DictionaryWordEntity(str, str2, str3, str4, z, str5, z2, z3, parseTimestamp2, parseTimestamp3, l, this.frequencyUsed);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.teamId;
        String str3 = this.creatorId;
        String str4 = this.word;
        String str5 = this.replacement;
        boolean z = this.isManual;
        String str6 = this.source;
        boolean z2 = this.isDeleted;
        boolean z3 = this.isSnippet;
        String str7 = this.createdAt;
        String str8 = this.modifiedAt;
        String str9 = this.lastUsed;
        int i = this.frequencyUsed;
        StringBuilder m11491m = AbstractC2387g.m11491m("TeamDictionaryResponse(id=", str, ", teamId=", str2, ", creatorId=");
        xp5.m20992x(m11491m, str3, ", word=", str4, ", replacement=");
        xp5.m20993y(m11491m, str5, ", isManual=", z, ", source=");
        xp5.m20993y(m11491m, str6, ", isDeleted=", z2, ", isSnippet=");
        m11491m.append(z3);
        m11491m.append(", createdAt=");
        m11491m.append(str7);
        m11491m.append(", modifiedAt=");
        xp5.m20992x(m11491m, str8, ", lastUsed=", str9, ", frequencyUsed=");
        return db0.m9163m(m11491m, i, ")");
    }

    public TeamDictionaryResponse(@yu2(name = "id") String str, @yu2(name = "team_id") String str2, @yu2(name = "creator_id") String str3, @yu2(name = "word") String str4, @yu2(name = "replacement") String str5, @yu2(name = "is_manual") boolean z, @yu2(name = "source") String str6, @yu2(name = "is_deleted") boolean z2, @yu2(name = "is_snippet") boolean z3, @yu2(name = "created_at") String str7, @yu2(name = "modified_at") String str8, @yu2(name = "last_used") String str9, @yu2(name = "frequency_used") int i) {
        xp5.m20991w(str, str2, str4);
        this.id = str;
        this.teamId = str2;
        this.creatorId = str3;
        this.word = str4;
        this.replacement = str5;
        this.isManual = z;
        this.source = str6;
        this.isDeleted = z2;
        this.isSnippet = z3;
        this.createdAt = str7;
        this.modifiedAt = str8;
        this.lastUsed = str9;
        this.frequencyUsed = i;
    }
}

// ===== FILE: com/wispr/data/dictionary/WordValidationError.java =====
package com.wispr.data.dictionary;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/dictionary/WordValidationError;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "TooLong", "AlreadyExists", "ExistsAsSnippet", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordValidationError {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ WordValidationError[] $VALUES;
    public static final WordValidationError Empty = new WordValidationError("Empty", 0);
    public static final WordValidationError TooLong = new WordValidationError("TooLong", 1);
    public static final WordValidationError AlreadyExists = new WordValidationError("AlreadyExists", 2);
    public static final WordValidationError ExistsAsSnippet = new WordValidationError("ExistsAsSnippet", 3);

    private static final /* synthetic */ WordValidationError[] $values() {
        return new WordValidationError[]{Empty, TooLong, AlreadyExists, ExistsAsSnippet};
    }

    static {
        WordValidationError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private WordValidationError(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static WordValidationError valueOf(String str) {
        return (WordValidationError) Enum.valueOf(WordValidationError.class, str);
    }

    public static WordValidationError[] values() {
        return (WordValidationError[]) $VALUES.clone();
    }
}
