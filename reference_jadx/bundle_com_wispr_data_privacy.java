
// ===== FILE: com/wispr/data/privacy/AudioSharingDecision.java =====
package com.wispr.data.privacy;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingDecision;", "", "Allowed", "Denied", "Lcom/wispr/data/privacy/AudioSharingDecision$Allowed;", "Lcom/wispr/data/privacy/AudioSharingDecision$Denied;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AudioSharingDecision {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingDecision$Allowed;", "Lcom/wispr/data/privacy/AudioSharingDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Allowed implements AudioSharingDecision {
        public static final Allowed INSTANCE = new Allowed();

        private Allowed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Allowed);
        }

        public int hashCode() {
            return -2101252786;
        }

        public String toString() {
            return "Allowed";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingDecision$Denied;", "Lcom/wispr/data/privacy/AudioSharingDecision;", "reason", "Lcom/wispr/data/privacy/DenialReason;", "<init>", "(Lcom/wispr/data/privacy/DenialReason;)V", "getReason", "()Lcom/wispr/data/privacy/DenialReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Denied implements AudioSharingDecision {
        private final DenialReason reason;

        public Denied(DenialReason denialReason) {
            denialReason.getClass();
            this.reason = denialReason;
        }

        public static /* synthetic */ Denied copy$default(Denied denied, DenialReason denialReason, int i, Object obj) {
            if ((i & 1) != 0) {
                denialReason = denied.reason;
            }
            return denied.copy(denialReason);
        }

        /* renamed from: component1, reason: from getter */
        public final DenialReason getReason() {
            return this.reason;
        }

        public final Denied copy(DenialReason reason) {
            reason.getClass();
            return new Denied(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Denied) && this.reason == ((Denied) other).reason;
        }

        public final DenialReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Denied(reason=" + this.reason + ")";
        }
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolve$2$decision$1.java =====
package com.wispr.data.privacy;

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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/privacy/AudioSharingDecision;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolve$2$decision$1", m19201f = "AudioSharingGate.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SUNDANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolve$2$decision$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AudioSharingDecision>, Object> {
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolve$2$decision$1(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolve$2$decision$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AudioSharingGate$resolve$2$decision$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super AudioSharingDecision> nv0Var) {
        return ((AudioSharingGate$resolve$2$decision$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object resolveUncached;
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
        AudioSharingGate audioSharingGate = this.this$0;
        this.label = 1;
        resolveUncached = audioSharingGate.resolveUncached(this);
        return resolveUncached == coroutineSingletons ? coroutineSingletons : resolveUncached;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolve$2.java =====
package com.wispr.data.privacy;

import com.wispr.data.privacy.AudioSharingDecision;
import com.wispr.data.privacy.AudioSharingGate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/privacy/AudioSharingDecision;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolve$2", m19201f = "AudioSharingGate.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SUNDANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolve$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AudioSharingDecision>, Object> {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolve$2(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolve$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AudioSharingGate$resolve$2 audioSharingGate$resolve$2 = new AudioSharingGate$resolve$2(this.this$0, nv0Var);
        audioSharingGate$resolve$2.L$0 = obj;
        return audioSharingGate$resolve$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super AudioSharingDecision> nv0Var) {
        return ((AudioSharingGate$resolve$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        AtomicLong atomicLong;
        long j;
        AtomicLong atomicLong2;
        AtomicReference atomicReference2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            atomicReference = this.this$0.cached;
            AudioSharingGate.CachedDecision cachedDecision = (AudioSharingGate.CachedDecision) atomicReference.get();
            if (cachedDecision != null && System.currentTimeMillis() - cachedDecision.getResolvedAtMs() < 60000) {
                return cachedDecision.getDecision();
            }
            atomicLong = this.this$0.generation;
            long j2 = atomicLong.get();
            AudioSharingGate$resolve$2$decision$1 audioSharingGate$resolve$2$decision$1 = new AudioSharingGate$resolve$2$decision$1(this.this$0, null);
            this.L$0 = coroutineScope;
            this.J$0 = j2;
            this.label = 1;
            obj = TimeoutKt.m15383c(15000L, audioSharingGate$resolve$2$decision$1, this);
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
        AudioSharingDecision audioSharingDecision = (AudioSharingDecision) obj;
        if (audioSharingDecision == null) {
            audioSharingDecision = new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved);
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "Audio sharing resolution timed out after 15000ms; denying", (Throwable) null, 4, (Object) null);
        }
        atomicLong2 = this.this$0.generation;
        if (atomicLong2.get() != j) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "Account boundary crossed mid-resolution; discarding " + audioSharingDecision, (Throwable) null, 4, (Object) null);
            return new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved);
        }
        atomicReference2 = this.this$0.cached;
        atomicReference2.set(new AudioSharingGate.CachedDecision(audioSharingDecision, System.currentTimeMillis()));
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Audio sharing decision: " + audioSharingDecision);
        return audioSharingDecision;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolveUncached$2$personalHipaaAsync$1.java =====
package com.wispr.data.privacy;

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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolveUncached$2$personalHipaaAsync$1", m19201f = "AudioSharingGate.kt", m19202l = {139}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolveUncached$2$personalHipaaAsync$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolveUncached$2$personalHipaaAsync$1(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolveUncached$2$personalHipaaAsync$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AudioSharingGate$resolveUncached$2$personalHipaaAsync$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((AudioSharingGate$resolveUncached$2$personalHipaaAsync$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HipaaBaaRepository hipaaBaaRepository;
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
        hipaaBaaRepository = this.this$0.hipaaBaaRepository;
        this.label = 1;
        Object resolvePersonalHipaaBaaSigned = hipaaBaaRepository.resolvePersonalHipaaBaaSigned(this);
        return resolvePersonalHipaaBaaSigned == coroutineSingletons ? coroutineSingletons : resolvePersonalHipaaBaaSigned;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolveUncached$2$policyAsync$1.java =====
package com.wispr.data.privacy;

import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.enterprise.EnterpriseRepository;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolveUncached$2$policyAsync$1", m19201f = "AudioSharingGate.kt", m19202l = {138}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolveUncached$2$policyAsync$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super EnterprisePolicy>, Object> {
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolveUncached$2$policyAsync$1(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolveUncached$2$policyAsync$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AudioSharingGate$resolveUncached$2$policyAsync$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super EnterprisePolicy> nv0Var) {
        return ((AudioSharingGate$resolveUncached$2$policyAsync$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EnterpriseRepository enterpriseRepository;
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
        enterpriseRepository = this.this$0.enterpriseRepository;
        this.label = 1;
        Object awaitPolicy = enterpriseRepository.awaitPolicy(this);
        return awaitPolicy == coroutineSingletons ? coroutineSingletons : awaitPolicy;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolveUncached$2$serverShareDataAsync$1.java =====
package com.wispr.data.privacy;

import com.wispr.data.preferences.ServerShareData;
import com.wispr.data.preferences.UserPreferencesRepository;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/preferences/ServerShareData;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolveUncached$2$serverShareDataAsync$1", m19201f = "AudioSharingGate.kt", m19202l = {140}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolveUncached$2$serverShareDataAsync$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super ServerShareData>, Object> {
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolveUncached$2$serverShareDataAsync$1(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolveUncached$2$serverShareDataAsync$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AudioSharingGate$resolveUncached$2$serverShareDataAsync$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super ServerShareData> nv0Var) {
        return ((AudioSharingGate$resolveUncached$2$serverShareDataAsync$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserPreferencesRepository userPreferencesRepository;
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
        userPreferencesRepository = this.this$0.userPreferencesRepository;
        this.label = 1;
        Object resolveServerShareData = userPreferencesRepository.resolveServerShareData(this);
        return resolveServerShareData == coroutineSingletons ? coroutineSingletons : resolveServerShareData;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate$resolveUncached$2.java =====
package com.wispr.data.privacy;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.preferences.ServerShareData;
import com.wispr.data.preferences.UserPreferencesRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/privacy/AudioSharingDecision;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.AudioSharingGate$resolveUncached$2", m19201f = "AudioSharingGate.kt", m19202l = {ModuleDescriptor.MODULE_VERSION, 145, 146}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AudioSharingGate$resolveUncached$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AudioSharingDecision>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ AudioSharingGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingGate$resolveUncached$2(AudioSharingGate audioSharingGate, nv0<? super AudioSharingGate$resolveUncached$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = audioSharingGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AudioSharingGate$resolveUncached$2 audioSharingGate$resolveUncached$2 = new AudioSharingGate$resolveUncached$2(this.this$0, nv0Var);
        audioSharingGate$resolveUncached$2.L$0 = obj;
        return audioSharingGate$resolveUncached$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super AudioSharingDecision> nv0Var) {
        return ((AudioSharingGate$resolveUncached$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (r11 == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00de  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred m15238b;
        Deferred m15238b2;
        EnterprisePolicy enterprisePolicy;
        Deferred deferred;
        int i;
        Object mo15278q0;
        Boolean bool;
        UserPreferencesRepository userPreferencesRepository;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i2 = this.label;
        if (i2 == 0) {
            AbstractC3244b.m14748b(obj);
            Deferred m15238b3 = BuildersKt.m15238b(coroutineScope, null, new AudioSharingGate$resolveUncached$2$policyAsync$1(this.this$0, null), 3);
            m15238b = BuildersKt.m15238b(coroutineScope, null, new AudioSharingGate$resolveUncached$2$personalHipaaAsync$1(this.this$0, null), 3);
            m15238b2 = BuildersKt.m15238b(coroutineScope, null, new AudioSharingGate$resolveUncached$2$serverShareDataAsync$1(this.this$0, null), 3);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = m15238b;
            this.L$3 = m15238b2;
            this.label = 1;
            obj = m15238b3.mo15278q0(this);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.I$0;
                    bool = (Boolean) this.L$5;
                    enterprisePolicy = (EnterprisePolicy) this.L$4;
                    AbstractC3244b.m14748b(obj);
                    ServerShareData serverShareData = (ServerShareData) obj;
                    boolean z = i != 0;
                    userPreferencesRepository = this.this$0.userPreferencesRepository;
                    return AudioSharingGateKt.decideAudioSharing(enterprisePolicy, bool, z, serverShareData, userPreferencesRepository.localPrivacyModeEnabled());
                }
                i = this.I$0;
                enterprisePolicy = (EnterprisePolicy) this.L$4;
                deferred = (Deferred) this.L$3;
                AbstractC3244b.m14748b(obj);
                Boolean bool2 = (Boolean) obj;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = enterprisePolicy;
                this.L$5 = bool2;
                this.I$0 = i;
                this.label = 3;
                mo15278q0 = deferred.mo15278q0(this);
                if (mo15278q0 != coroutineSingletons) {
                    bool = bool2;
                    obj = mo15278q0;
                    ServerShareData serverShareData2 = (ServerShareData) obj;
                    if (i != 0) {
                    }
                    userPreferencesRepository = this.this$0.userPreferencesRepository;
                    return AudioSharingGateKt.decideAudioSharing(enterprisePolicy, bool, z, serverShareData2, userPreferencesRepository.localPrivacyModeEnabled());
                }
                return coroutineSingletons;
            }
            m15238b2 = (Deferred) this.L$3;
            m15238b = (Deferred) this.L$2;
            AbstractC3244b.m14748b(obj);
        }
        EnterprisePolicy enterprisePolicy2 = (EnterprisePolicy) obj;
        EnterprisePolicy.Known known = enterprisePolicy2 instanceof EnterprisePolicy.Known ? (EnterprisePolicy.Known) enterprisePolicy2 : null;
        ?? hipaaBaaSigned = known != null ? known.getHipaaBaaSigned() : 0;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = m15238b2;
        this.L$4 = enterprisePolicy2;
        this.I$0 = hipaaBaaSigned;
        this.label = 2;
        Object mo15278q02 = m15238b.mo15278q0(this);
        if (mo15278q02 != coroutineSingletons) {
            enterprisePolicy = enterprisePolicy2;
            obj = mo15278q02;
            deferred = m15238b2;
            i = hipaaBaaSigned;
            Boolean bool22 = (Boolean) obj;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = enterprisePolicy;
            this.L$5 = bool22;
            this.I$0 = i;
            this.label = 3;
            mo15278q0 = deferred.mo15278q0(this);
            if (mo15278q0 != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate.java =====
package com.wispr.data.privacy;

import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingGate;", "", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "enterpriseRepository", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "hipaaBaaRepository", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "<init>", "(Lcom/wispr/data/enterprise/EnterpriseRepository;Lcom/wispr/data/privacy/HipaaBaaRepository;Lcom/wispr/data/preferences/UserPreferencesRepository;)V", "Lcom/wispr/data/privacy/AudioSharingDecision;", "resolveUncached", "(Lnv0;)Ljava/lang/Object;", "resolve", "", "invalidate", "()V", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/data/privacy/AudioSharingGate$CachedDecision;", "cached", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicLong;", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "Companion", "CachedDecision", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingGate {

    @Deprecated
    public static final long CACHE_TTL_MS = 60000;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long RESOLVE_TIMEOUT_MS = 15000;
    private final AtomicReference<CachedDecision> cached;
    private final EnterpriseRepository enterpriseRepository;
    private final AtomicLong generation;
    private final HipaaBaaRepository hipaaBaaRepository;
    private final UserPreferencesRepository userPreferencesRepository;

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingGate$CachedDecision;", "", "decision", "Lcom/wispr/data/privacy/AudioSharingDecision;", "resolvedAtMs", "", "<init>", "(Lcom/wispr/data/privacy/AudioSharingDecision;J)V", "getDecision", "()Lcom/wispr/data/privacy/AudioSharingDecision;", "getResolvedAtMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CachedDecision {
        private final AudioSharingDecision decision;
        private final long resolvedAtMs;

        public CachedDecision(AudioSharingDecision audioSharingDecision, long j) {
            audioSharingDecision.getClass();
            this.decision = audioSharingDecision;
            this.resolvedAtMs = j;
        }

        public static /* synthetic */ CachedDecision copy$default(CachedDecision cachedDecision, AudioSharingDecision audioSharingDecision, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                audioSharingDecision = cachedDecision.decision;
            }
            if ((i & 2) != 0) {
                j = cachedDecision.resolvedAtMs;
            }
            return cachedDecision.copy(audioSharingDecision, j);
        }

        /* renamed from: component1, reason: from getter */
        public final AudioSharingDecision getDecision() {
            return this.decision;
        }

        /* renamed from: component2, reason: from getter */
        public final long getResolvedAtMs() {
            return this.resolvedAtMs;
        }

        public final CachedDecision copy(AudioSharingDecision decision, long resolvedAtMs) {
            decision.getClass();
            return new CachedDecision(decision, resolvedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedDecision)) {
                return false;
            }
            CachedDecision cachedDecision = (CachedDecision) other;
            return Intrinsics.m14858c(this.decision, cachedDecision.decision) && this.resolvedAtMs == cachedDecision.resolvedAtMs;
        }

        public final AudioSharingDecision getDecision() {
            return this.decision;
        }

        public final long getResolvedAtMs() {
            return this.resolvedAtMs;
        }

        public int hashCode() {
            return Long.hashCode(this.resolvedAtMs) + (this.decision.hashCode() * 31);
        }

        public String toString() {
            return "CachedDecision(decision=" + this.decision + ", resolvedAtMs=" + this.resolvedAtMs + ")";
        }
    }

    public AudioSharingGate(EnterpriseRepository enterpriseRepository, HipaaBaaRepository hipaaBaaRepository, UserPreferencesRepository userPreferencesRepository) {
        enterpriseRepository.getClass();
        hipaaBaaRepository.getClass();
        userPreferencesRepository.getClass();
        this.enterpriseRepository = enterpriseRepository;
        this.hipaaBaaRepository = hipaaBaaRepository;
        this.userPreferencesRepository = userPreferencesRepository;
        this.cached = new AtomicReference<>(null);
        this.generation = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveUncached(nv0<? super AudioSharingDecision> nv0Var) {
        return CoroutineScopeKt.m15289c(new AudioSharingGate$resolveUncached$2(this, null), nv0Var);
    }

    public final void invalidate() {
        this.generation.incrementAndGet();
        this.cached.set(null);
    }

    public final Object resolve(nv0<? super AudioSharingDecision> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new AudioSharingGate$resolve$2(this, null), nv0Var);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingGate$Companion;", "", "<init>", "()V", "CACHE_TTL_MS", "", "RESOLVE_TIMEOUT_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGateKt.java =====
package com.wispr.data.privacy;

import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.preferences.ServerShareData;
import com.wispr.data.privacy.AudioSharingDecision;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m14736d2 = {"decideAudioSharing", "Lcom/wispr/data/privacy/AudioSharingDecision;", "policy", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "personalHipaaSigned", "", "orgHipaaSigned", "serverShareData", "Lcom/wispr/data/preferences/ServerShareData;", "localPrivacyModeEnabled", "(Lcom/wispr/data/enterprise/EnterprisePolicy;Ljava/lang/Boolean;ZLcom/wispr/data/preferences/ServerShareData;Ljava/lang/Boolean;)Lcom/wispr/data/privacy/AudioSharingDecision;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingGateKt {
    public static final AudioSharingDecision decideAudioSharing(EnterprisePolicy enterprisePolicy, Boolean bool, boolean z, ServerShareData serverShareData, Boolean bool2) {
        boolean shareData;
        enterprisePolicy.getClass();
        serverShareData.getClass();
        if (z || Intrinsics.m14858c(bool, Boolean.TRUE)) {
            return new AudioSharingDecision.Denied(DenialReason.HipaaBaa);
        }
        if (bool == null) {
            return new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved);
        }
        Objects.checkIndex(0, 4);
        if (enterprisePolicy != null) {
            if (enterprisePolicy instanceof EnterprisePolicy.Unknown) {
                return new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved);
            }
            if (!(enterprisePolicy instanceof EnterprisePolicy.NotEnterprise)) {
                if (enterprisePolicy instanceof EnterprisePolicy.Known) {
                    if (((EnterprisePolicy.Known) enterprisePolicy).isShareDataDisabledByOrg()) {
                        return new AudioSharingDecision.Denied(DenialReason.EnterprisePolicy);
                    }
                }
            }
            Objects.checkIndex(0, 4);
            if (serverShareData != null) {
                if (serverShareData instanceof ServerShareData.Unavailable) {
                    return new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved);
                }
                if (!(serverShareData instanceof ServerShareData.NoOpinion)) {
                    shareData = serverShareData instanceof ServerShareData.Stored ? ((ServerShareData.Stored) serverShareData).getShareData() : true;
                }
                return bool2 == null ? new AudioSharingDecision.Denied(DenialReason.PolicyUnresolved) : (!shareData || bool2.booleanValue()) ? new AudioSharingDecision.Denied(DenialReason.UserOptedOut) : AudioSharingDecision.Allowed.INSTANCE;
            }
            ra0.m18540d();
            return null;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingGate_Factory.java =====
package com.wispr.data.privacy;

import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.UserPreferencesRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AudioSharingGate_Factory implements xw4 {
    private final xw4 enterpriseRepositoryProvider;
    private final xw4 hipaaBaaRepositoryProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private AudioSharingGate_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.enterpriseRepositoryProvider = xw4Var;
        this.hipaaBaaRepositoryProvider = xw4Var2;
        this.userPreferencesRepositoryProvider = xw4Var3;
    }

    public static AudioSharingGate_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new AudioSharingGate_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static AudioSharingGate newInstance(EnterpriseRepository enterpriseRepository, HipaaBaaRepository hipaaBaaRepository, UserPreferencesRepository userPreferencesRepository) {
        return new AudioSharingGate(enterpriseRepository, hipaaBaaRepository, userPreferencesRepository);
    }

    @Override // p000.yw4
    public AudioSharingGate get() {
        return newInstance((EnterpriseRepository) this.enterpriseRepositoryProvider.get(), (HipaaBaaRepository) this.hipaaBaaRepositoryProvider.get(), (UserPreferencesRepository) this.userPreferencesRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingTelemetry.java =====
package com.wispr.data.privacy;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.qm1;
import p000.ra0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006\u001e\u001f !\"#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bJ&\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J\b\u0010\u0016\u001a\u00020\tH\u0002J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bJ\r\u0010\u001c\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u001dR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry;", "", "<init>", "()V", "sink", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/data/privacy/AudioSharingTelemetry$Sink;", "killSwitch", "Lkotlin/Function0;", "", "gate", "Lcom/wispr/data/privacy/AudioSharingTelemetry$Gate;", "kotlin.jvm.PlatformType", "configure", "", "isEnabled", "emit", AuthSignalTelemetry.C1705a.OUTCOME, "", "reason", AuthSignalTelemetry.C1705a.ARM, "content", "enabled", "reasonOf", "Lcom/wispr/data/privacy/DenialReason;", "armOf", "variant", "Lcom/wispr/data/privacy/AudioSharingVariant;", "resetForTesting", "resetForTesting$Flow_App_shared", "Outcome", "Reason", "Arm", "Content", "Sink", "Gate", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingTelemetry {
    public static final AudioSharingTelemetry INSTANCE = new AudioSharingTelemetry();
    private static final AtomicReference<Sink> sink = new AtomicReference<>(null);
    private static final AtomicReference<Function0<Boolean>> killSwitch = new AtomicReference<>(null);
    private static final AtomicReference<Gate> gate = new AtomicReference<>(Gate.UNRESOLVED);

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Arm;", "", "<init>", "()V", "TEST", "", "CONTROL", "UNRESOLVED", "NOT_READ", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Arm {
        public static final String CONTROL = "control";
        public static final Arm INSTANCE = new Arm();
        public static final String NOT_READ = "not_read";
        public static final String TEST = "test";
        public static final String UNRESOLVED = "unresolved";

        private Arm() {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Content;", "", "<init>", "()V", "NONE", "", "TEXT", "TEXT_AUDIO", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Content {
        public static final Content INSTANCE = new Content();
        public static final String NONE = "none";
        public static final String TEXT = "text";
        public static final String TEXT_AUDIO = "text_audio";

        private Content() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Gate;", "", "<init>", "(Ljava/lang/String;I)V", "UNRESOLVED", "ON", "OFF", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Gate {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Gate[] $VALUES;
        public static final Gate UNRESOLVED = new Gate("UNRESOLVED", 0);

        /* renamed from: ON */
        public static final Gate f12977ON = new Gate("ON", 1);
        public static final Gate OFF = new Gate("OFF", 2);

        private static final /* synthetic */ Gate[] $values() {
            return new Gate[]{UNRESOLVED, f12977ON, OFF};
        }

        static {
            Gate[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Gate(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Gate valueOf(String str) {
            return (Gate) Enum.valueOf(Gate.class, str);
        }

        public static Gate[] values() {
            return (Gate[]) $VALUES.clone();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Outcome;", "", "<init>", "()V", "ALLOWED", "", "DENIED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Outcome {
        public static final String ALLOWED = "allowed";
        public static final String DENIED = "denied";
        public static final Outcome INSTANCE = new Outcome();

        private Outcome() {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Reason;", "", "<init>", "()V", "NONE", "", "USER_OPTED_OUT", "ENTERPRISE_POLICY", "HIPAA_BAA", "POLICY_UNRESOLVED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Reason {
        public static final String ENTERPRISE_POLICY = "enterprise_policy";
        public static final String HIPAA_BAA = "hipaa_baa";
        public static final Reason INSTANCE = new Reason();
        public static final String NONE = "none";
        public static final String POLICY_UNRESOLVED = "policy_unresolved";
        public static final String USER_OPTED_OUT = "user_opted_out";

        private Reason() {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingTelemetry$Sink;", "", "onDecision", "", AuthSignalTelemetry.C1705a.OUTCOME, "", "reason", AuthSignalTelemetry.C1705a.ARM, "content", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Sink {
        void onDecision(String outcome, String reason, String arm, String content);
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DenialReason.values().length];
            try {
                iArr[DenialReason.UserOptedOut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DenialReason.EnterprisePolicy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DenialReason.HipaaBaa.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DenialReason.PolicyUnresolved.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AudioSharingVariant.values().length];
            try {
                iArr2[AudioSharingVariant.Test.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AudioSharingVariant.Control.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AudioSharingVariant.Unresolved.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AudioSharingTelemetry() {
    }

    private final boolean enabled() {
        Object m14747a;
        Gate gate2 = gate.get();
        if (gate2 == Gate.UNRESOLVED) {
            try {
                u55 u55Var = Result.f27295e;
                Function0<Boolean> function0 = killSwitch.get();
                m14747a = function0 != null ? (Boolean) function0.invoke() : null;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            Boolean bool = (Boolean) (m14747a instanceof Result.Failure ? null : m14747a);
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                AtomicReference<Gate> atomicReference = gate;
                atomicReference.compareAndSet(Gate.UNRESOLVED, booleanValue ? Gate.f12977ON : Gate.OFF);
                return atomicReference.get() == Gate.f12977ON;
            }
        } else if (gate2 != Gate.f12977ON) {
            return false;
        }
        return true;
    }

    public final String armOf(AudioSharingVariant variant) {
        variant.getClass();
        int i = WhenMappings.$EnumSwitchMapping$1[variant.ordinal()];
        if (i == 1) {
            return "test";
        }
        if (i == 2) {
            return "control";
        }
        if (i == 3) {
            return Arm.UNRESOLVED;
        }
        ra0.m18540d();
        return null;
    }

    public final void configure(Sink sink2, Function0<Boolean> isEnabled) {
        sink2.getClass();
        isEnabled.getClass();
        killSwitch.set(isEnabled);
        sink.set(sink2);
    }

    public final void emit(String outcome, String reason, String arm, String content) {
        AbstractC2387g.m11504z(outcome, reason, arm, content);
        Sink sink2 = sink.get();
        if (sink2 != null && enabled()) {
            try {
                u55 u55Var = Result.f27295e;
                sink2.onDecision(outcome, reason, arm, content);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                AbstractC3244b.m14747a(th);
            }
        }
    }

    public final String reasonOf(DenialReason reason) {
        reason.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return Reason.USER_OPTED_OUT;
        }
        if (i == 2) {
            return Reason.ENTERPRISE_POLICY;
        }
        if (i == 3) {
            return Reason.HIPAA_BAA;
        }
        if (i == 4) {
            return Reason.POLICY_UNRESOLVED;
        }
        ra0.m18540d();
        return null;
    }

    public final void resetForTesting$Flow_App_shared() {
        sink.set(null);
        killSwitch.set(null);
        gate.set(Gate.UNRESOLVED);
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingVariant.java =====
package com.wispr.data.privacy;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingVariant;", "", "<init>", "(Ljava/lang/String;I)V", "Test", "Control", "Unresolved", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingVariant {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ AudioSharingVariant[] $VALUES;
    public static final AudioSharingVariant Test = new AudioSharingVariant("Test", 0);
    public static final AudioSharingVariant Control = new AudioSharingVariant("Control", 1);
    public static final AudioSharingVariant Unresolved = new AudioSharingVariant("Unresolved", 2);

    private static final /* synthetic */ AudioSharingVariant[] $values() {
        return new AudioSharingVariant[]{Test, Control, Unresolved};
    }

    static {
        AudioSharingVariant[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private AudioSharingVariant(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static AudioSharingVariant valueOf(String str) {
        return (AudioSharingVariant) Enum.valueOf(AudioSharingVariant.class, str);
    }

    public static AudioSharingVariant[] values() {
        return (AudioSharingVariant[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingVariantResolver.java =====
package com.wispr.data.privacy;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolver;
import com.wispr.shared.analytics.RemoteConfigKeys;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C0629b0;
import p000.C2467i5;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u000e¨\u0006\r"}, m14736d2 = {"Lcom/wispr/data/privacy/AudioSharingVariantResolver;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "resolver", "Lcom/wispr/analytics/MultivariateArmResolver;", "invalidate", "", "resolve", "Lcom/wispr/data/privacy/AudioSharingVariant;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingVariantResolver {
    private final AnalyticsInteractor analyticsInteractor;
    private final MultivariateArmResolver resolver;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MultivariateArm.values().length];
            try {
                iArr[MultivariateArm.Test.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MultivariateArm.Control.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MultivariateArm.Unresolved.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AudioSharingVariantResolver(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
        String key = RemoteConfigKeys.AndroidAudioBackendStorage.getKey();
        C2467i5 c2467i5 = new C2467i5(7);
        c2467i5.f21241e = this;
        VarHandle.storeStoreFence();
        C0629b0 c0629b0 = new C0629b0(6);
        c0629b0.f7349e = this;
        VarHandle.storeStoreFence();
        this.resolver = new MultivariateArmResolver(key, analyticsInteractor, c2467i5, c0629b0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolver$lambda$0(AudioSharingVariantResolver audioSharingVariantResolver) {
        return audioSharingVariantResolver.analyticsInteractor.audioBackendStorageVariantForRead();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolver$lambda$1(AudioSharingVariantResolver audioSharingVariantResolver, String str) {
        str.getClass();
        audioSharingVariantResolver.analyticsInteractor.captureAudioBackendStorageExposure(str);
        return Unit.f27308a;
    }

    public final void invalidate() {
        this.resolver.invalidate();
    }

    public final AudioSharingVariant resolve() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.resolver.resolve().ordinal()];
        if (i == 1) {
            return AudioSharingVariant.Test;
        }
        if (i == 2) {
            return AudioSharingVariant.Control;
        }
        if (i == 3) {
            return AudioSharingVariant.Unresolved;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/data/privacy/AudioSharingVariantResolver_Factory.java =====
package com.wispr.data.privacy;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AudioSharingVariantResolver_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private AudioSharingVariantResolver_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static AudioSharingVariantResolver_Factory create(xw4 xw4Var) {
        return new AudioSharingVariantResolver_Factory(xw4Var);
    }

    public static AudioSharingVariantResolver newInstance(AnalyticsInteractor analyticsInteractor) {
        return new AudioSharingVariantResolver(analyticsInteractor);
    }

    @Override // p000.yw4
    public AudioSharingVariantResolver get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/data/privacy/DenialReason.java =====
package com.wispr.data.privacy;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/privacy/DenialReason;", "", "<init>", "(Ljava/lang/String;I)V", "UserOptedOut", "EnterprisePolicy", "HipaaBaa", "PolicyUnresolved", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DenialReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DenialReason[] $VALUES;
    public static final DenialReason UserOptedOut = new DenialReason("UserOptedOut", 0);
    public static final DenialReason EnterprisePolicy = new DenialReason("EnterprisePolicy", 1);
    public static final DenialReason HipaaBaa = new DenialReason("HipaaBaa", 2);
    public static final DenialReason PolicyUnresolved = new DenialReason("PolicyUnresolved", 3);

    private static final /* synthetic */ DenialReason[] $values() {
        return new DenialReason[]{UserOptedOut, EnterprisePolicy, HipaaBaa, PolicyUnresolved};
    }

    static {
        DenialReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DenialReason(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DenialReason valueOf(String str) {
        return (DenialReason) Enum.valueOf(DenialReason.class, str);
    }

    public static DenialReason[] values() {
        return (DenialReason[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/privacy/HipaaBaaRepository$fetchPersonalHipaaSigned$1.java =====
package com.wispr.data.privacy;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.privacy.HipaaBaaRepository", m19201f = "HipaaBaaRepository.kt", m19202l = {124}, m19203m = "fetchPersonalHipaaSigned", m19204v = 2)
/* loaded from: classes2.dex */
public final class HipaaBaaRepository$fetchPersonalHipaaSigned$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HipaaBaaRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HipaaBaaRepository$fetchPersonalHipaaSigned$1(HipaaBaaRepository hipaaBaaRepository, nv0<? super HipaaBaaRepository$fetchPersonalHipaaSigned$1> nv0Var) {
        super(nv0Var);
        this.this$0 = hipaaBaaRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchPersonalHipaaSigned;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchPersonalHipaaSigned = this.this$0.fetchPersonalHipaaSigned(this);
        return fetchPersonalHipaaSigned;
    }
}

// ===== FILE: com/wispr/data/privacy/HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2.java =====
package com.wispr.data.privacy;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.privacy.HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2", m19201f = "HipaaBaaRepository.kt", m19202l = {112}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    long J$0;
    int label;
    final /* synthetic */ HipaaBaaRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2(HipaaBaaRepository hipaaBaaRepository, nv0<? super HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = hipaaBaaRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        AtomicLong atomicLong;
        long j;
        AtomicLong atomicLong2;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            atomicReference = this.this$0.cached;
            Boolean bool = (Boolean) atomicReference.get();
            if (bool != null) {
                return Boolean.valueOf(bool.booleanValue());
            }
            atomicLong = this.this$0.generation;
            long j2 = atomicLong.get();
            HipaaBaaRepository hipaaBaaRepository = this.this$0;
            this.J$0 = j2;
            this.label = 1;
            obj = hipaaBaaRepository.fetchPersonalHipaaSigned(this);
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
        Boolean bool2 = (Boolean) obj;
        if (bool2 == null) {
            return null;
        }
        boolean booleanValue = bool2.booleanValue();
        atomicLong2 = this.this$0.generation;
        if (atomicLong2.get() != j) {
            return null;
        }
        atomicReference2 = this.this$0.cached;
        atomicReference2.set(Boolean.valueOf(booleanValue));
        return Boolean.valueOf(booleanValue);
    }
}

// ===== FILE: com/wispr/data/privacy/HipaaBaaRepository.java =====
package com.wispr.data.privacy;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.InterfaceC3808vu;
import p000.db0;
import p000.jk5;
import p000.l61;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/data/privacy/HipaaBaaRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "fetchPersonalHipaaSigned", "(Lnv0;)Ljava/lang/Object;", "", "invalidate", "()V", "resolvePersonalHipaaBaaSigned", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementApi", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "Lkotlinx/coroutines/CoroutineScope;", "observerScope", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/concurrent/atomic/AtomicReference;", "cached", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicLong;", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class HipaaBaaRepository {
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private final AtomicReference<Boolean> cached;
    private final AtomicLong generation;
    private final CoroutineScope observerScope;
    private final UserManagementApi userManagementApi;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.privacy.HipaaBaaRepository$1", m19201f = "HipaaBaaRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TAJIK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.privacy.HipaaBaaRepository$1 */
    public static final class C17901 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C17901(nv0<? super C17901> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return HipaaBaaRepository.this.new C17901(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17901) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = HipaaBaaRepository.this.authenticatorRepository.m5132g0();
                final HipaaBaaRepository hipaaBaaRepository = HipaaBaaRepository.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.privacy.HipaaBaaRepository.1.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                            HipaaBaaRepository.this.invalidate();
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (m5132g0.collect(flowCollector, this) == coroutineSingletons) {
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

    public HipaaBaaRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        jk5 jk5Var = new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.userManagementApi = (UserManagementApi) jk5Var.m14250a(UserManagementApi.class);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.observerScope = m15287a;
        this.cached = new AtomicReference<>(null);
        this.generation = new AtomicLong(0L);
        BuildersKt.m15240d(m15287a, null, null, new C17901(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: Exception -> 0x002a, CancellationException -> 0x0075, TryCatch #2 {CancellationException -> 0x0075, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0040, B:13:0x0048, B:16:0x0060, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[Catch: Exception -> 0x002a, CancellationException -> 0x0075, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0075, Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0040, B:13:0x0048, B:16:0x0060, B:21:0x0035), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPersonalHipaaSigned(nv0<? super Boolean> nv0Var) {
        HipaaBaaRepository$fetchPersonalHipaaSigned$1 hipaaBaaRepository$fetchPersonalHipaaSigned$1;
        int i;
        n55 n55Var;
        try {
            if (nv0Var instanceof HipaaBaaRepository$fetchPersonalHipaaSigned$1) {
                hipaaBaaRepository$fetchPersonalHipaaSigned$1 = (HipaaBaaRepository$fetchPersonalHipaaSigned$1) nv0Var;
                int i2 = hipaaBaaRepository$fetchPersonalHipaaSigned$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    hipaaBaaRepository$fetchPersonalHipaaSigned$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = hipaaBaaRepository$fetchPersonalHipaaSigned$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = hipaaBaaRepository$fetchPersonalHipaaSigned$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        UserManagementApi userManagementApi = this.userManagementApi;
                        hipaaBaaRepository$fetchPersonalHipaaSigned$1.label = 1;
                        obj = userManagementApi.getHipaaBaaStatus(hipaaBaaRepository$fetchPersonalHipaaSigned$1);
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
                        return HipaaBaaRepositoryKt.parseHipaaSigned(n55Var.f31930b);
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "getHipaaBaaStatus returned " + n55Var.f31929a.f33015v);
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
            db0.m9174x("Failed to fetch HIPAA BAA status: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
            return null;
        }
        hipaaBaaRepository$fetchPersonalHipaaSigned$1 = new HipaaBaaRepository$fetchPersonalHipaaSigned$1(this, nv0Var);
        Object obj2 = hipaaBaaRepository$fetchPersonalHipaaSigned$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = hipaaBaaRepository$fetchPersonalHipaaSigned$1.label;
    }

    public final void invalidate() {
        this.generation.incrementAndGet();
        this.cached.set(null);
    }

    public final Object resolvePersonalHipaaBaaSigned(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new HipaaBaaRepository$resolvePersonalHipaaBaaSigned$2(this, null), nv0Var);
    }
}

// ===== FILE: com/wispr/data/privacy/HipaaBaaRepositoryKt.java =====
package com.wispr.data.privacy;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m14736d2 = {"parseHipaaSigned", "", CustomerIOPushNotificationHandler.BODY_KEY, "", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class HipaaBaaRepositoryKt {
    public static final Boolean parseHipaaSigned(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("signed") : null;
        if (obj2 instanceof Boolean) {
            return (Boolean) obj2;
        }
        return null;
    }
}

// ===== FILE: com/wispr/data/privacy/HipaaBaaRepository_Factory.java =====
package com.wispr.data.privacy;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class HipaaBaaRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private HipaaBaaRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static HipaaBaaRepository_Factory create(xw4 xw4Var) {
        return new HipaaBaaRepository_Factory(xw4Var);
    }

    public static HipaaBaaRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new HipaaBaaRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public HipaaBaaRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/data/privacy/HistoryTextUploadGate.java =====
package com.wispr.data.privacy;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\n¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/privacy/HistoryTextUploadGate;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "isEnabled", "", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class HistoryTextUploadGate {
    private final AnalyticsInteractor analyticsInteractor;

    public HistoryTextUploadGate(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
    }

    public final boolean isEnabled() {
        return AnalyticsInteractor.isFeatureEnabled$default(this.analyticsInteractor, RemoteConfigKeys.AndroidHistoryTextUpload.getKey(), false, null, 6, null);
    }
}

// ===== FILE: com/wispr/data/privacy/HistoryTextUploadGate_Factory.java =====
package com.wispr.data.privacy;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class HistoryTextUploadGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private HistoryTextUploadGate_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static HistoryTextUploadGate_Factory create(xw4 xw4Var) {
        return new HistoryTextUploadGate_Factory(xw4Var);
    }

    public static HistoryTextUploadGate newInstance(AnalyticsInteractor analyticsInteractor) {
        return new HistoryTextUploadGate(analyticsInteractor);
    }

    @Override // p000.yw4
    public HistoryTextUploadGate get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/data/privacy/HistoryUploadBudget.java =====
package com.wispr.data.privacy;

import android.app.ActivityManager;
import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.cd2;
import p000.y63;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001b\u0010\u0012\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/data/privacy/HistoryUploadBudget;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "sizeBytes", "", "durationSeconds", "", "isAudioWithinServerLimits", "(JLjava/lang/Double;)Z", "Landroid/content/Context;", "lowRam$delegate", "Ly63;", "getLowRam", "()Z", "lowRam", "getMaxRequestBytes", "()J", "maxRequestBytes", "getPerRecordCeilingBytes", "perRecordCeilingBytes", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class HistoryUploadBudget {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long MAX_REQUEST_BYTES = 6291456;

    @Deprecated
    public static final long PER_RECORD_CEILING_BYTES = 12582912;

    @Deprecated
    public static final long SERVER_MAX_AUDIO_BYTES = 26214400;

    @Deprecated
    public static final double SERVER_MAX_AUDIO_DURATION_SECONDS = 600.0d;
    private final Context context;

    /* renamed from: lowRam$delegate, reason: from kotlin metadata */
    private final y63 lowRam;

    public HistoryUploadBudget(Context context) {
        context.getClass();
        this.context = context;
        cd2 cd2Var = new cd2(0);
        cd2Var.f8606e = this;
        VarHandle.storeStoreFence();
        this.lowRam = C3243a.m14746b(cd2Var);
    }

    private final boolean getLowRam() {
        return ((Boolean) this.lowRam.getF27288d()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lowRam_delegate$lambda$0(HistoryUploadBudget historyUploadBudget) {
        Object systemService = historyUploadBudget.context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null) {
            return activityManager.isLowRamDevice();
        }
        return false;
    }

    public final long getMaxRequestBytes() {
        if (getLowRam()) {
            return 3145728L;
        }
        return MAX_REQUEST_BYTES;
    }

    public final long getPerRecordCeilingBytes() {
        return getLowRam() ? MAX_REQUEST_BYTES : PER_RECORD_CEILING_BYTES;
    }

    public final boolean isAudioWithinServerLimits(long sizeBytes, Double durationSeconds) {
        if (sizeBytes <= SERVER_MAX_AUDIO_BYTES) {
            return durationSeconds == null || durationSeconds.doubleValue() <= 600.0d;
        }
        return false;
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/data/privacy/HistoryUploadBudget$Companion;", "", "<init>", "()V", "MAX_REQUEST_BYTES", "", "PER_RECORD_CEILING_BYTES", "SERVER_MAX_AUDIO_BYTES", "SERVER_MAX_AUDIO_DURATION_SECONDS", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/privacy/HistoryUploadBudget_Factory.java =====
package com.wispr.data.privacy;

import android.content.Context;
import p000.xw4;

/* loaded from: classes2.dex */
public final class HistoryUploadBudget_Factory implements xw4 {
    private final xw4 contextProvider;

    private HistoryUploadBudget_Factory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static HistoryUploadBudget_Factory create(xw4 xw4Var) {
        return new HistoryUploadBudget_Factory(xw4Var);
    }

    public static HistoryUploadBudget newInstance(Context context) {
        return new HistoryUploadBudget(context);
    }

    @Override // p000.yw4
    public HistoryUploadBudget get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
