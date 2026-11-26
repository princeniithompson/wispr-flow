
// ===== FILE: com/wispr/data/onboarding/C1783a.java =====
package com.wispr.data.onboarding;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.UserManagementApi;
import kotlin.jvm.functions.Function0;
import p000.jk5;

/* renamed from: com.wispr.data.onboarding.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1783a implements Function0 {

    /* renamed from: d */
    public final /* synthetic */ int f12972d;

    /* renamed from: e */
    public /* synthetic */ Object f12973e;

    public /* synthetic */ C1783a(int i) {
        this.f12972d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserManagementApi readApi_delegate$lambda$0;
        OnboardingAnswersWriteApi writeApi_delegate$lambda$0;
        jk5 apiClient_delegate$lambda$0;
        int i = this.f12972d;
        Object obj = this.f12973e;
        switch (i) {
            case 0:
                readApi_delegate$lambda$0 = RetrofitOnboardingAnswersApi.readApi_delegate$lambda$0((RetrofitOnboardingAnswersApi) obj);
                return readApi_delegate$lambda$0;
            case 1:
                writeApi_delegate$lambda$0 = RetrofitOnboardingAnswersApi.writeApi_delegate$lambda$0((RetrofitOnboardingAnswersApi) obj);
                return writeApi_delegate$lambda$0;
            default:
                apiClient_delegate$lambda$0 = RetrofitOnboardingAnswersApi.apiClient_delegate$lambda$0((AuthenticatorRepository) obj);
                return apiClient_delegate$lambda$0;
        }
    }
}

// ===== FILE: com/wispr/data/onboarding/GeneratedJsonAdapter.java =====
package com.wispr.data.onboarding;

import com.squareup.moshi.C1694g;
import com.squareup.moshi.JsonAdapter;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import p000.dl6;
import p000.fl6;
import p000.jl0;
import p000.ox2;
import p000.uw2;
import p000.vw2;
import p000.xe4;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswersRequestJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/wispr/data/onboarding/OnboardingAnswersRequest;", "Lcom/squareup/moshi/g;", "moshi", "<init>", "(Lcom/squareup/moshi/g;)V", "", "toString", "()Ljava/lang/String;", "Lvw2;", "reader", "fromJson", "(Lvw2;)Lcom/wispr/data/onboarding/OnboardingAnswersRequest;", "Lox2;", "writer", "value_", "", "toJson", "(Lox2;Lcom/wispr/data/onboarding/OnboardingAnswersRequest;)V", "Luw2;", "options", "Luw2;", "", "mapOfStringStringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "listOfStringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.data.onboarding.OnboardingAnswersRequestJsonAdapter, reason: from toString */
/* loaded from: classes2.dex */
public final class GeneratedJsonAdapter extends JsonAdapter<OnboardingAnswersRequest> {
    private volatile Constructor<OnboardingAnswersRequest> constructorRef;
    private final JsonAdapter<List<String>> listOfStringAdapter;
    private final JsonAdapter<Map<String, String>> mapOfStringStringAdapter;
    private final uw2 options;

    public GeneratedJsonAdapter(C1694g c1694g) {
        c1694g.getClass();
        this.options = uw2.m19895a("answers", "fulfilled_intents");
        dl6 m20877p = xe4.m20877p(Map.class, String.class, String.class);
        EmptySet emptySet = EmptySet.f27313d;
        this.mapOfStringStringAdapter = c1694g.m4971c(m20877p, emptySet, "answers");
        this.listOfStringAdapter = c1694g.m4971c(xe4.m20877p(List.class, String.class), emptySet, "fulfilledIntents");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    public OnboardingAnswersRequest fromJson(vw2 reader) {
        reader.getClass();
        reader.mo14452g();
        Map<String, String> map = null;
        List<String> list = null;
        int i = -1;
        while (reader.mo14427D()) {
            int mo14429H0 = reader.mo14429H0(this.options);
            if (mo14429H0 == -1) {
                reader.mo14431J0();
                reader.mo14433K0();
            } else if (mo14429H0 == 0) {
                map = this.mapOfStringStringAdapter.fromJson(reader);
                if (map == null) {
                    throw fl6.m10583m("answers", "answers", reader);
                }
            } else if (mo14429H0 == 1) {
                list = this.listOfStringAdapter.fromJson(reader);
                if (list == null) {
                    throw fl6.m10583m("fulfilledIntents", "fulfilled_intents", reader);
                }
                i = -3;
            } else {
                continue;
            }
        }
        reader.mo14455w();
        if (i == -3) {
            if (map == null) {
                throw fl6.m10577g("answers", "answers", reader);
            }
            list.getClass();
            return new OnboardingAnswersRequest(map, list);
        }
        Constructor<OnboardingAnswersRequest> constructor = this.constructorRef;
        if (constructor == null) {
            constructor = OnboardingAnswersRequest.class.getDeclaredConstructor(Map.class, List.class, Integer.TYPE, fl6.f18212c);
            this.constructorRef = constructor;
            constructor.getClass();
        }
        if (map == null) {
            throw fl6.m10577g("answers", "answers", reader);
        }
        OnboardingAnswersRequest newInstance = constructor.newInstance(map, list, Integer.valueOf(i), null);
        newInstance.getClass();
        return newInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(ox2 writer, OnboardingAnswersRequest value_) {
        writer.getClass();
        if (value_ == null) {
            jl0.m14282d("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        writer.mo4965g();
        writer.mo4960K("answers");
        this.mapOfStringStringAdapter.toJson(writer, (ox2) value_.getAnswers());
        writer.mo4960K("fulfilled_intents");
        this.listOfStringAdapter.toJson(writer, (ox2) value_.getFulfilledIntents());
        writer.mo4956A();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(46);
        sb.append("GeneratedJsonAdapter(OnboardingAnswersRequest)");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswerKeys.java =====
package com.wispr.data.onboarding;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswerKeys;", "", "<init>", "()V", "ROLE", "", "INDUSTRY", "WORK_ENVIRONMENT", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class OnboardingAnswerKeys {
    public static final String INDUSTRY = "industry";
    public static final OnboardingAnswerKeys INSTANCE = new OnboardingAnswerKeys();
    public static final String ROLE = "role";
    public static final String WORK_ENVIRONMENT = "work_environment";

    private OnboardingAnswerKeys() {
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersApi.java =====
package com.wispr.data.onboarding;

import java.util.Map;
import kotlin.Metadata;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswersApi;", "", "", "", "read", "(Lnv0;)Ljava/lang/Object;", "answers", "", "write", "(Ljava/util/Map;Lnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface OnboardingAnswersApi {
    Object read(nv0<? super Map<String, String>> nv0Var);

    Object write(Map<String, String> map, nv0<? super Boolean> nv0Var);
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersRepository$fetchSavedAnswers$2.java =====
package com.wispr.data.onboarding;

import flow_api.p014v1.LanguageOuterClass;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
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

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.onboarding.OnboardingAnswersRepository$fetchSavedAnswers$2", m19201f = "OnboardingAnswersRepository.kt", m19202l = {179, LanguageOuterClass.Language.LANGUAGE_LUXEMBOURGISH_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class OnboardingAnswersRepository$fetchSavedAnswers$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Map<String, ? extends String>>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OnboardingAnswersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAnswersRepository$fetchSavedAnswers$2(OnboardingAnswersRepository onboardingAnswersRepository, nv0<? super OnboardingAnswersRepository$fetchSavedAnswers$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = onboardingAnswersRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new OnboardingAnswersRepository$fetchSavedAnswers$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Map<String, String>> nv0Var) {
        return ((OnboardingAnswersRepository$fetchSavedAnswers$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0046, code lost:
    
        if (r9.mo15604g(r8) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[Catch: all -> 0x001b, TryCatch #1 {all -> 0x001b, blocks: (B:7:0x0017, B:8:0x0076, B:14:0x007d, B:17:0x008a), top: B:6:0x0017 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        OnboardingAnswersRepository onboardingAnswersRepository;
        Throwable th;
        Mutex mutex2;
        AtomicReference atomicReference;
        Map map;
        AtomicLong atomicLong;
        OnboardingAnswersApi onboardingAnswersApi;
        OnboardingAnswersRepository onboardingAnswersRepository2;
        long j;
        Map map2;
        AtomicLong atomicLong2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutex = this.this$0.fetchMutex;
                onboardingAnswersRepository = this.this$0;
                this.L$0 = mutex;
                this.L$1 = onboardingAnswersRepository;
                this.label = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.J$0;
                    onboardingAnswersRepository2 = (OnboardingAnswersRepository) this.L$1;
                    mutex2 = (Mutex) this.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                        map2 = (Map) obj;
                        if (map2 != null) {
                            atomicLong2 = onboardingAnswersRepository2.generation;
                            if (atomicLong2.get() == j) {
                                map = onboardingAnswersRepository2.mergeIntoCache(map2);
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return map;
                            }
                        }
                        mutex = mutex2;
                        map = null;
                        mutex.mo15605p(null);
                        return map;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo15605p(null);
                        throw th;
                    }
                }
                onboardingAnswersRepository = (OnboardingAnswersRepository) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                AbstractC3244b.m14748b(obj);
                mutex = mutex3;
            }
            atomicReference = onboardingAnswersRepository.cached;
            map = (Map) atomicReference.get();
            if (map != null) {
                mutex.mo15605p(null);
                return map;
            }
            atomicLong = onboardingAnswersRepository.generation;
            long j2 = atomicLong.get();
            onboardingAnswersApi = onboardingAnswersRepository.api;
            this.L$0 = mutex;
            this.L$1 = onboardingAnswersRepository;
            this.J$0 = j2;
            this.label = 2;
            Object read = onboardingAnswersApi.read(this);
            if (read != coroutineSingletons) {
                Mutex mutex4 = mutex;
                obj = read;
                mutex2 = mutex4;
                onboardingAnswersRepository2 = onboardingAnswersRepository;
                j = j2;
                map2 = (Map) obj;
                if (map2 != null) {
                }
                mutex = mutex2;
                map = null;
                mutex.mo15605p(null);
                return map;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.mo15605p(null);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersRepository$submit$2.java =====
package com.wispr.data.onboarding;

import flow_api.p014v1.LanguageOuterClass;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.onboarding.OnboardingAnswersRepository$submit$2", m19201f = "OnboardingAnswersRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SUNDANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class OnboardingAnswersRepository$submit$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    final /* synthetic */ Map<String, String> $answers;
    long J$0;
    int label;
    final /* synthetic */ OnboardingAnswersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAnswersRepository$submit$2(OnboardingAnswersRepository onboardingAnswersRepository, Map<String, String> map, nv0<? super OnboardingAnswersRepository$submit$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = onboardingAnswersRepository;
        this.$answers = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new OnboardingAnswersRepository$submit$2(this.this$0, this.$answers, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((OnboardingAnswersRepository$submit$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicLong atomicLong;
        OnboardingAnswersApi onboardingAnswersApi;
        long j;
        AtomicLong atomicLong2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            atomicLong = this.this$0.generation;
            long j2 = atomicLong.get();
            onboardingAnswersApi = this.this$0.api;
            Map<String, String> map = this.$answers;
            this.J$0 = j2;
            this.label = 1;
            obj = onboardingAnswersApi.write(map, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = j2;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.J$0;
            AbstractC3244b.m14748b(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (booleanValue) {
            atomicLong2 = this.this$0.generation;
            if (atomicLong2.get() == j) {
                this.this$0.mergeIntoCache(this.$answers);
            }
        }
        return Boolean.valueOf(booleanValue);
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersRepository.java =====
package com.wispr.data.onboarding;

import com.wispr.auth.AuthenticatorRepository;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C2382fv;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.r96;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ/\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R(\u0010\"\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswersRepository;", "", "Lkotlinx/coroutines/flow/Flow;", "Lvu;", "authStatus", "Lcom/wispr/data/onboarding/OnboardingAnswersApi;", r96.C3625b.API, "Lkotlinx/coroutines/CoroutineScope;", "observerScope", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lcom/wispr/data/onboarding/OnboardingAnswersApi;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "", "answers", "mergeIntoCache", "(Ljava/util/Map;)Ljava/util/Map;", "cachedAnswers", "()Ljava/util/Map;", "", "invalidate", "()V", "fetchSavedAnswers", "(Lnv0;)Ljava/lang/Object;", "", "submit", "(Ljava/util/Map;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/data/onboarding/OnboardingAnswersApi;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/util/concurrent/atomic/AtomicReference;", "cached", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicLong;", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "Lkotlinx/coroutines/sync/Mutex;", "fetchMutex", "Lkotlinx/coroutines/sync/Mutex;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class OnboardingAnswersRepository {
    private final OnboardingAnswersApi api;
    private final AtomicReference<Map<String, String>> cached;
    private final Mutex fetchMutex;
    private final AtomicLong generation;
    private final CoroutineDispatcher ioDispatcher;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.onboarding.OnboardingAnswersRepository$1", m19201f = "OnboardingAnswersRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_PUNJABI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.onboarding.OnboardingAnswersRepository$1 */
    public static final class C17821 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        final /* synthetic */ Flow<InterfaceC3808vu> $authStatus;
        int label;
        final /* synthetic */ OnboardingAnswersRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C17821(Flow<? extends InterfaceC3808vu> flow, OnboardingAnswersRepository onboardingAnswersRepository, nv0<? super C17821> nv0Var) {
            super(2, nv0Var);
            this.$authStatus = flow;
            this.this$0 = onboardingAnswersRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C17821(this.$authStatus, this.this$0, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17821) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Flow<InterfaceC3808vu> flow = this.$authStatus;
                final OnboardingAnswersRepository onboardingAnswersRepository = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.onboarding.OnboardingAnswersRepository.1.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                            OnboardingAnswersRepository.this.invalidate();
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutineSingletons) {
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

    public OnboardingAnswersRepository(Flow<? extends InterfaceC3808vu> flow, OnboardingAnswersApi onboardingAnswersApi, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        flow.getClass();
        onboardingAnswersApi.getClass();
        coroutineScope.getClass();
        coroutineDispatcher.getClass();
        this.api = onboardingAnswersApi;
        this.ioDispatcher = coroutineDispatcher;
        this.cached = new AtomicReference<>(null);
        this.generation = new AtomicLong(0L);
        this.fetchMutex = new MutexImpl();
        BuildersKt.m15240d(coroutineScope, null, null, new C17821(flow, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> mergeIntoCache(Map<String, String> answers) {
        AtomicReference<Map<String, String>> atomicReference = this.cached;
        C2382fv c2382fv = new C2382fv(3);
        c2382fv.f18504b = answers;
        VarHandle.storeStoreFence();
        Map<String, String> updateAndGet = atomicReference.updateAndGet(c2382fv);
        updateAndGet.getClass();
        return updateAndGet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map mergeIntoCache$lambda$0(Map map, Map map2) {
        if (map2 == null) {
            map2 = C3248c.m14835c();
        }
        return C3248c.m14842j(map2, map);
    }

    public final Map<String, String> cachedAnswers() {
        return this.cached.get();
    }

    public final Object fetchSavedAnswers(nv0<? super Map<String, String>> nv0Var) {
        return BuildersKt.m15243g(this.ioDispatcher, new OnboardingAnswersRepository$fetchSavedAnswers$2(this, null), nv0Var);
    }

    public final void invalidate() {
        this.generation.incrementAndGet();
        this.cached.set(null);
    }

    public final Object submit(Map<String, String> map, nv0<? super Boolean> nv0Var) {
        return BuildersKt.m15243g(this.ioDispatcher, new OnboardingAnswersRepository$submit$2(this, map, null), nv0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OnboardingAnswersRepository(AuthenticatorRepository authenticatorRepository) {
        this(r0, r1, CoroutineScopeKt.m15287a(r4.plus(SupervisorKt.m15376b())), r4);
        authenticatorRepository.getClass();
        StateFlow<InterfaceC3808vu> m5132g0 = authenticatorRepository.m5132g0();
        RetrofitOnboardingAnswersApi retrofitOnboardingAnswersApi = new RetrofitOnboardingAnswersApi(authenticatorRepository);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersRepository_Factory.java =====
package com.wispr.data.onboarding;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class OnboardingAnswersRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private OnboardingAnswersRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static OnboardingAnswersRepository_Factory create(xw4 xw4Var) {
        return new OnboardingAnswersRepository_Factory(xw4Var);
    }

    public static OnboardingAnswersRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new OnboardingAnswersRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public OnboardingAnswersRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersRequest.java =====
package com.wispr.data.onboarding;

import com.revenuecat.purchases.p006ui.revenuecatui.activity.PaywallActivityArgsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.hv2;
import p000.yu2;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\"\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002\u0012\u001c\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003JK\u0010\u0015\u001a\u00020\u00002\"\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u00022\u001c\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0004HÖ\u0081\u0004R6\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004r\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006X\u0087\u0004r\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswersRequest;", "", "answers", "", "", "Lcom/squareup/moshi/Json;", "name", "fulfilledIntents", "", "fulfilled_intents", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getAnswers$annotations", "()V", "getAnswers", "()Ljava/util/Map;", "getFulfilledIntents$annotations", "getFulfilledIntents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared", "Lcom/squareup/moshi/JsonClass;", "generateAdapter"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
@hv2(generateAdapter = PaywallActivityArgsKt.DEFAULT_DISPLAY_DISMISS_BUTTON)
/* loaded from: classes2.dex */
public final /* data */ class OnboardingAnswersRequest {
    private final Map<String, String> answers;
    private final List<String> fulfilledIntents;

    public OnboardingAnswersRequest(@yu2(name = "answers") Map<String, String> map, @yu2(name = "fulfilled_intents") List<String> list) {
        map.getClass();
        list.getClass();
        this.answers = map;
        this.fulfilledIntents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnboardingAnswersRequest copy$default(OnboardingAnswersRequest onboardingAnswersRequest, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            map = onboardingAnswersRequest.answers;
        }
        if ((i & 2) != 0) {
            list = onboardingAnswersRequest.fulfilledIntents;
        }
        return onboardingAnswersRequest.copy(map, list);
    }

    @yu2(name = "answers")
    public static /* synthetic */ void getAnswers$annotations() {
    }

    @yu2(name = "fulfilled_intents")
    public static /* synthetic */ void getFulfilledIntents$annotations() {
    }

    public final Map<String, String> component1() {
        return this.answers;
    }

    public final List<String> component2() {
        return this.fulfilledIntents;
    }

    public final OnboardingAnswersRequest copy(@yu2(name = "answers") Map<String, String> answers, @yu2(name = "fulfilled_intents") List<String> fulfilledIntents) {
        answers.getClass();
        fulfilledIntents.getClass();
        return new OnboardingAnswersRequest(answers, fulfilledIntents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingAnswersRequest)) {
            return false;
        }
        OnboardingAnswersRequest onboardingAnswersRequest = (OnboardingAnswersRequest) other;
        return Intrinsics.m14858c(this.answers, onboardingAnswersRequest.answers) && Intrinsics.m14858c(this.fulfilledIntents, onboardingAnswersRequest.fulfilledIntents);
    }

    public final Map<String, String> getAnswers() {
        return this.answers;
    }

    public final List<String> getFulfilledIntents() {
        return this.fulfilledIntents;
    }

    public int hashCode() {
        return this.fulfilledIntents.hashCode() + (this.answers.hashCode() * 31);
    }

    public String toString() {
        return "OnboardingAnswersRequest(answers=" + this.answers + ", fulfilledIntents=" + this.fulfilledIntents + ")";
    }

    public OnboardingAnswersRequest(Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? EmptyList.f27311d : list);
    }
}

// ===== FILE: com/wispr/data/onboarding/OnboardingAnswersWriteApi.java =====
package com.wispr.data.onboarding;

import kotlin.Metadata;
import kotlin.Unit;
import p000.lc4;
import p000.n55;
import p000.nv0;
import p000.s30;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/onboarding/OnboardingAnswersWriteApi;", "", "Lcom/wispr/data/onboarding/OnboardingAnswersRequest;", "request", "Ln55;", "", "saveOnboardingAnswers", "(Lcom/wispr/data/onboarding/OnboardingAnswersRequest;Lnv0;)Ljava/lang/Object;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface OnboardingAnswersWriteApi {
    @lc4("api/v1/user/onboarding-answers")
    Object saveOnboardingAnswers(@s30 OnboardingAnswersRequest onboardingAnswersRequest, nv0<? super n55<Unit>> nv0Var);
}

// ===== FILE: com/wispr/data/onboarding/RetrofitOnboardingAnswersApi$read$1.java =====
package com.wispr.data.onboarding;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.onboarding.RetrofitOnboardingAnswersApi", m19201f = "OnboardingAnswersRepository.kt", m19202l = {126}, m19203m = "read", m19204v = 2)
/* loaded from: classes2.dex */
public final class RetrofitOnboardingAnswersApi$read$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RetrofitOnboardingAnswersApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetrofitOnboardingAnswersApi$read$1(RetrofitOnboardingAnswersApi retrofitOnboardingAnswersApi, nv0<? super RetrofitOnboardingAnswersApi$read$1> nv0Var) {
        super(nv0Var);
        this.this$0 = retrofitOnboardingAnswersApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.read(this);
    }
}

// ===== FILE: com/wispr/data/onboarding/RetrofitOnboardingAnswersApi$write$1.java =====
package com.wispr.data.onboarding;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.onboarding.RetrofitOnboardingAnswersApi", m19201f = "OnboardingAnswersRepository.kt", m19202l = {ModuleDescriptor.MODULE_VERSION}, m19203m = "write", m19204v = 2)
/* loaded from: classes2.dex */
public final class RetrofitOnboardingAnswersApi$write$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RetrofitOnboardingAnswersApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetrofitOnboardingAnswersApi$write$1(RetrofitOnboardingAnswersApi retrofitOnboardingAnswersApi, nv0<? super RetrofitOnboardingAnswersApi$write$1> nv0Var) {
        super(nv0Var);
        this.this$0 = retrofitOnboardingAnswersApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.write(null, this);
    }
}

// ===== FILE: com/wispr/data/onboarding/RetrofitOnboardingAnswersApi.java =====
package com.wispr.data.onboarding;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.flow.openapi.models.SavedOnboardingAnswersResponse;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import p000.jk5;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.y63;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ$\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/data/onboarding/RetrofitOnboardingAnswersApi;", "Lcom/wispr/data/onboarding/OnboardingAnswersApi;", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "", "read", "(Lnv0;)Ljava/lang/Object;", "answers", "", "write", "(Ljava/util/Map;Lnv0;)Ljava/lang/Object;", "Ljk5;", "apiClient$delegate", "Ly63;", "getApiClient", "()Ljk5;", "apiClient", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "readApi$delegate", "getReadApi", "()Lcom/wispr/flow/openapi/apis/UserManagementApi;", "readApi", "Lcom/wispr/data/onboarding/OnboardingAnswersWriteApi;", "writeApi$delegate", "getWriteApi", "()Lcom/wispr/data/onboarding/OnboardingAnswersWriteApi;", "writeApi", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final class RetrofitOnboardingAnswersApi implements OnboardingAnswersApi {

    /* renamed from: apiClient$delegate, reason: from kotlin metadata */
    private final y63 apiClient;

    /* renamed from: readApi$delegate, reason: from kotlin metadata */
    private final y63 readApi;

    /* renamed from: writeApi$delegate, reason: from kotlin metadata */
    private final y63 writeApi;

    public RetrofitOnboardingAnswersApi(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        C1783a c1783a = new C1783a(2);
        c1783a.f12973e = authenticatorRepository;
        VarHandle.storeStoreFence();
        this.apiClient = C3243a.m14746b(c1783a);
        C1783a c1783a2 = new C1783a(0);
        c1783a2.f12973e = this;
        VarHandle.storeStoreFence();
        this.readApi = C3243a.m14746b(c1783a2);
        C1783a c1783a3 = new C1783a(1);
        c1783a3.f12973e = this;
        VarHandle.storeStoreFence();
        this.writeApi = C3243a.m14746b(c1783a3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jk5 apiClient_delegate$lambda$0(AuthenticatorRepository authenticatorRepository) {
        return new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null);
    }

    private final jk5 getApiClient() {
        return (jk5) this.apiClient.getF27288d();
    }

    private final UserManagementApi getReadApi() {
        return (UserManagementApi) this.readApi.getF27288d();
    }

    private final OnboardingAnswersWriteApi getWriteApi() {
        return (OnboardingAnswersWriteApi) this.writeApi.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserManagementApi readApi_delegate$lambda$0(RetrofitOnboardingAnswersApi retrofitOnboardingAnswersApi) {
        return (UserManagementApi) retrofitOnboardingAnswersApi.getApiClient().m14250a(UserManagementApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingAnswersWriteApi writeApi_delegate$lambda$0(RetrofitOnboardingAnswersApi retrofitOnboardingAnswersApi) {
        return (OnboardingAnswersWriteApi) retrofitOnboardingAnswersApi.getApiClient().m14250a(OnboardingAnswersWriteApi.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[Catch: Exception -> 0x002a, CancellationException -> 0x0084, TryCatch #2 {CancellationException -> 0x0084, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0042, B:13:0x004a, B:15:0x0050, B:19:0x0056, B:24:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[Catch: Exception -> 0x002a, CancellationException -> 0x0084, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0084, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0042, B:13:0x004a, B:15:0x0050, B:19:0x0056, B:24:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.wispr.data.onboarding.OnboardingAnswersApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object read(nv0<? super Map<String, String>> nv0Var) {
        RetrofitOnboardingAnswersApi$read$1 retrofitOnboardingAnswersApi$read$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof RetrofitOnboardingAnswersApi$read$1) {
                retrofitOnboardingAnswersApi$read$1 = (RetrofitOnboardingAnswersApi$read$1) nv0Var;
                int i2 = retrofitOnboardingAnswersApi$read$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    retrofitOnboardingAnswersApi$read$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = retrofitOnboardingAnswersApi$read$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = retrofitOnboardingAnswersApi$read$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        UserManagementApi readApi = getReadApi();
                        retrofitOnboardingAnswersApi$read$1.label = 1;
                        obj = readApi.getOnboardingAnswers(retrofitOnboardingAnswersApi$read$1);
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
                    if (!n55Var.f31929a.f33011U) {
                        SavedOnboardingAnswersResponse savedOnboardingAnswersResponse = (SavedOnboardingAnswersResponse) n55Var.f31930b;
                        if (savedOnboardingAnswersResponse != null) {
                            return savedOnboardingAnswersResponse.getAnswers();
                        }
                        return null;
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "getOnboardingAnswers returned " + n55Var.f31929a.f33015v);
                    return null;
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (!n55Var.f31929a.f33011U) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Failed to read onboarding answers: ".concat(e2.getClass().getSimpleName()), (Throwable) e2);
            return null;
        }
        retrofitOnboardingAnswersApi$read$1 = new RetrofitOnboardingAnswersApi$read$1(this, nv0Var);
        Object obj2 = retrofitOnboardingAnswersApi$read$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = retrofitOnboardingAnswersApi$read$1.label;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:20|21))(3:22|23|(1:25))|12|(1:14)|15|16|17))|30|6|7|(0)(0)|12|(0)|15|16|17|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        com.wispr.util.FlowLoggerKt.loge(com.wispr.util.KotlinExtensionKt.tag(r7), "Failed to save onboarding answers: ".concat(r8.getClass().getSimpleName()), (java.lang.Throwable) r8);
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056 A[Catch: Exception -> 0x002e, CancellationException -> 0x0089, TryCatch #2 {CancellationException -> 0x0089, Exception -> 0x002e, blocks: (B:11:0x002a, B:12:0x004e, B:14:0x0056, B:15:0x006b, B:23:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.wispr.data.onboarding.OnboardingAnswersApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object write(Map<String, String> map, nv0<? super Boolean> nv0Var) {
        RetrofitOnboardingAnswersApi$write$1 retrofitOnboardingAnswersApi$write$1;
        int i;
        o55 o55Var;
        if (nv0Var instanceof RetrofitOnboardingAnswersApi$write$1) {
            retrofitOnboardingAnswersApi$write$1 = (RetrofitOnboardingAnswersApi$write$1) nv0Var;
            int i2 = retrofitOnboardingAnswersApi$write$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                retrofitOnboardingAnswersApi$write$1.label = i2 - Integer.MIN_VALUE;
                Object obj = retrofitOnboardingAnswersApi$write$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = retrofitOnboardingAnswersApi$write$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    OnboardingAnswersWriteApi writeApi = getWriteApi();
                    OnboardingAnswersRequest onboardingAnswersRequest = new OnboardingAnswersRequest(map, null, 2, null);
                    retrofitOnboardingAnswersApi$write$1.L$0 = null;
                    retrofitOnboardingAnswersApi$write$1.label = 1;
                    obj = writeApi.saveOnboardingAnswers(onboardingAnswersRequest, retrofitOnboardingAnswersApi$write$1);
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
                o55Var = ((n55) obj).f31929a;
                if (!o55Var.f33011U) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "saveOnboardingAnswers returned " + o55Var.f33015v);
                }
                boolean z = o55Var.f33011U;
                return Boolean.valueOf(z);
            }
        }
        retrofitOnboardingAnswersApi$write$1 = new RetrofitOnboardingAnswersApi$write$1(this, nv0Var);
        Object obj2 = retrofitOnboardingAnswersApi$write$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = retrofitOnboardingAnswersApi$write$1.label;
        if (i != 0) {
        }
        o55Var = ((n55) obj2).f31929a;
        if (!o55Var.f33011U) {
        }
        boolean z2 = o55Var.f33011U;
        return Boolean.valueOf(z2);
    }
}
