
// ===== FILE: com/wispr/data/enterprise/EnterprisePolicy.java =====
package com.wispr.data.enterprise;

import com.wispr.data.retention.LocalDataPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterprisePolicy;", "", "Unknown", "NotEnterprise", "Known", "Lcom/wispr/data/enterprise/EnterprisePolicy$Known;", "Lcom/wispr/data/enterprise/EnterprisePolicy$NotEnterprise;", "Lcom/wispr/data/enterprise/EnterprisePolicy$Unknown;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface EnterprisePolicy {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterprisePolicy$NotEnterprise;", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotEnterprise implements EnterprisePolicy {
        public static final NotEnterprise INSTANCE = new NotEnterprise();

        private NotEnterprise() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotEnterprise);
        }

        public int hashCode() {
            return -1999652678;
        }

        public String toString() {
            return "NotEnterprise";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterprisePolicy$Unknown;", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unknown implements EnterprisePolicy {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unknown);
        }

        public int hashCode() {
            return 1573120752;
        }

        public String toString() {
            return "Unknown";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006$"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterprisePolicy$Known;", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "zdr", "", "zdrLocked", "allowShareData", "hipaaBaaSigned", "localDataDelete", "Lcom/wispr/data/retention/LocalDataPolicy;", "<init>", "(ZZLjava/lang/Boolean;ZLcom/wispr/data/retention/LocalDataPolicy;)V", "getZdr", "()Z", "getZdrLocked", "getAllowShareData", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHipaaBaaSigned", "getLocalDataDelete", "()Lcom/wispr/data/retention/LocalDataPolicy;", "isZeroDataRetentionActive", "isShareDataDisabledByOrg", "component1", "component2", "component3", "component4", "component5", "copy", "(ZZLjava/lang/Boolean;ZLcom/wispr/data/retention/LocalDataPolicy;)Lcom/wispr/data/enterprise/EnterprisePolicy$Known;", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Known implements EnterprisePolicy {
        private final Boolean allowShareData;
        private final boolean hipaaBaaSigned;
        private final LocalDataPolicy localDataDelete;
        private final boolean zdr;
        private final boolean zdrLocked;

        public Known(boolean z, boolean z2, Boolean bool, boolean z3, LocalDataPolicy localDataPolicy) {
            localDataPolicy.getClass();
            this.zdr = z;
            this.zdrLocked = z2;
            this.allowShareData = bool;
            this.hipaaBaaSigned = z3;
            this.localDataDelete = localDataPolicy;
        }

        public static /* synthetic */ Known copy$default(Known known, boolean z, boolean z2, Boolean bool, boolean z3, LocalDataPolicy localDataPolicy, int i, Object obj) {
            if ((i & 1) != 0) {
                z = known.zdr;
            }
            if ((i & 2) != 0) {
                z2 = known.zdrLocked;
            }
            if ((i & 4) != 0) {
                bool = known.allowShareData;
            }
            if ((i & 8) != 0) {
                z3 = known.hipaaBaaSigned;
            }
            if ((i & 16) != 0) {
                localDataPolicy = known.localDataDelete;
            }
            LocalDataPolicy localDataPolicy2 = localDataPolicy;
            Boolean bool2 = bool;
            return known.copy(z, z2, bool2, z3, localDataPolicy2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getZdr() {
            return this.zdr;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getZdrLocked() {
            return this.zdrLocked;
        }

        /* renamed from: component3, reason: from getter */
        public final Boolean getAllowShareData() {
            return this.allowShareData;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getHipaaBaaSigned() {
            return this.hipaaBaaSigned;
        }

        /* renamed from: component5, reason: from getter */
        public final LocalDataPolicy getLocalDataDelete() {
            return this.localDataDelete;
        }

        public final Known copy(boolean zdr, boolean zdrLocked, Boolean allowShareData, boolean hipaaBaaSigned, LocalDataPolicy localDataDelete) {
            localDataDelete.getClass();
            return new Known(zdr, zdrLocked, allowShareData, hipaaBaaSigned, localDataDelete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Known)) {
                return false;
            }
            Known known = (Known) other;
            return this.zdr == known.zdr && this.zdrLocked == known.zdrLocked && Intrinsics.m14858c(this.allowShareData, known.allowShareData) && this.hipaaBaaSigned == known.hipaaBaaSigned && this.localDataDelete == known.localDataDelete;
        }

        public final Boolean getAllowShareData() {
            return this.allowShareData;
        }

        public final boolean getHipaaBaaSigned() {
            return this.hipaaBaaSigned;
        }

        public final LocalDataPolicy getLocalDataDelete() {
            return this.localDataDelete;
        }

        public final boolean getZdr() {
            return this.zdr;
        }

        public final boolean getZdrLocked() {
            return this.zdrLocked;
        }

        public int hashCode() {
            int m20973e = xp5.m20973e(Boolean.hashCode(this.zdr) * 31, 31, this.zdrLocked);
            Boolean bool = this.allowShareData;
            return this.localDataDelete.hashCode() + xp5.m20973e((m20973e + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.hipaaBaaSigned);
        }

        public final boolean isShareDataDisabledByOrg() {
            return isZeroDataRetentionActive() || Intrinsics.m14858c(this.allowShareData, Boolean.FALSE);
        }

        public final boolean isZeroDataRetentionActive() {
            return this.zdr || this.zdrLocked;
        }

        public String toString() {
            return "Known(zdr=" + this.zdr + ", zdrLocked=" + this.zdrLocked + ", allowShareData=" + this.allowShareData + ", hipaaBaaSigned=" + this.hipaaBaaSigned + ", localDataDelete=" + this.localDataDelete + ")";
        }

        public /* synthetic */ Known(boolean z, boolean z2, Boolean bool, boolean z3, LocalDataPolicy localDataPolicy, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, bool, z3, (i & 16) != 0 ? LocalDataPolicy.StoreNormally : localDataPolicy);
        }
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$awaitLocalDataFloor$1.java =====
package com.wispr.data.enterprise;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository", m19201f = "EnterpriseRepository.kt", m19202l = {179}, m19203m = "awaitLocalDataFloor", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$awaitLocalDataFloor$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$awaitLocalDataFloor$1(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$awaitLocalDataFloor$1> nv0Var) {
        super(nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitLocalDataFloor(this);
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$awaitPolicy$2.java =====
package com.wispr.data.enterprise;

import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.flow.openapi.apis.EnterpriseApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository$awaitPolicy$2", m19201f = "EnterpriseRepository.kt", m19202l = {249}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$awaitPolicy$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super EnterprisePolicy>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$awaitPolicy$2(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$awaitPolicy$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        EnterpriseRepository$awaitPolicy$2 enterpriseRepository$awaitPolicy$2 = new EnterpriseRepository$awaitPolicy$2(this.this$0, nv0Var);
        enterpriseRepository$awaitPolicy$2.L$0 = obj;
        return enterpriseRepository$awaitPolicy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super EnterprisePolicy> nv0Var) {
        return ((EnterpriseRepository$awaitPolicy$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EnterpriseApi enterpriseApi;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                enterpriseApi = this.this$0.enterpriseApi;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = enterpriseApi.getEnterprise(this);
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
            o55 o55Var = n55Var.f31929a;
            if (o55Var.f33011U) {
                if (o55Var.f33015v == 204) {
                    return EnterprisePolicy.NotEnterprise.INSTANCE;
                }
                Object obj2 = n55Var.f31930b;
                return obj2 == null ? EnterprisePolicy.Unknown.INSTANCE : EnterpriseRepositoryKt.parseEnterprisePolicy(obj2);
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Enterprise policy fetch returned " + n55Var.f31929a.f33015v + "; policy unknown");
            return EnterprisePolicy.Unknown.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Enterprise policy fetch failed; policy unknown: ", e2.getMessage(), KotlinExtensionKt.tag(coroutineScope), e2);
            return EnterprisePolicy.Unknown.INSTANCE;
        }
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$awaitPrivacyModeLocked$2.java =====
package com.wispr.data.enterprise;

import com.wispr.flow.openapi.apis.EnterpriseApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository$awaitPrivacyModeLocked$2", m19201f = "EnterpriseRepository.kt", m19202l = {220}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$awaitPrivacyModeLocked$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$awaitPrivacyModeLocked$2(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$awaitPrivacyModeLocked$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        EnterpriseRepository$awaitPrivacyModeLocked$2 enterpriseRepository$awaitPrivacyModeLocked$2 = new EnterpriseRepository$awaitPrivacyModeLocked$2(this.this$0, nv0Var);
        enterpriseRepository$awaitPrivacyModeLocked$2.L$0 = obj;
        return enterpriseRepository$awaitPrivacyModeLocked$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((EnterpriseRepository$awaitPrivacyModeLocked$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        EnterpriseApi enterpriseApi;
        n55 n55Var;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                enterpriseApi = this.this$0.enterpriseApi;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = enterpriseApi.getEnterprise(this);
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
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Enterprise lock fetch failed; failing open (unlocked): ", e2.getMessage(), KotlinExtensionKt.tag(coroutineScope), e2);
            z = false;
        }
        if (n55Var.f31929a.f33011U) {
            Object obj2 = n55Var.f31930b;
            if (obj2 == null) {
                return Boolean.FALSE;
            }
            z = EnterpriseRepositoryKt.parseIsPrivacyLocked(obj2);
            return Boolean.valueOf(z);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Enterprise lock fetch returned " + n55Var.f31929a.f33015v + "; treating as unlocked");
        return Boolean.FALSE;
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$invalidateLocalDataFloor$1.java =====
package com.wispr.data.enterprise;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository", m19201f = "EnterpriseRepository.kt", m19202l = {356}, m19203m = "invalidateLocalDataFloor", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$invalidateLocalDataFloor$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$invalidateLocalDataFloor$1(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$invalidateLocalDataFloor$1> nv0Var) {
        super(nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invalidateLocalDataFloor(this);
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$isPrivacyModeLockedFlow$1.java =====
package com.wispr.data.enterprise;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.FlowCollector;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14736d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "", "Lvu;", "status", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Lvu;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository$isPrivacyModeLockedFlow$1", m19201f = "EnterpriseRepository.kt", m19202l = {113, 113}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$isPrivacyModeLockedFlow$1 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$isPrivacyModeLockedFlow$1(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$isPrivacyModeLockedFlow$1> nv0Var) {
        super(3, nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // p000.u52
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
        EnterpriseRepository$isPrivacyModeLockedFlow$1 enterpriseRepository$isPrivacyModeLockedFlow$1 = new EnterpriseRepository$isPrivacyModeLockedFlow$1(this.this$0, nv0Var);
        enterpriseRepository$isPrivacyModeLockedFlow$1.L$0 = flowCollector;
        enterpriseRepository$isPrivacyModeLockedFlow$1.L$1 = interfaceC3808vu;
        return enterpriseRepository$isPrivacyModeLockedFlow$1.invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
    
        if (r0.emit(r8, r7) != r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r8 == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                EnterpriseRepository enterpriseRepository = this.this$0;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = flowCollector;
                this.label = 1;
                obj = enterpriseRepository.awaitPrivacyModeLocked(this);
            } else {
                z = false;
                Boolean valueOf = Boolean.valueOf(z);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flowCollector = (FlowCollector) this.L$2;
            AbstractC3244b.m14748b(obj);
        }
        z = ((Boolean) obj).booleanValue();
        Boolean valueOf2 = Boolean.valueOf(z);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$localDataFloorCached$1.java =====
package com.wispr.data.enterprise;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository", m19201f = "EnterpriseRepository.kt", m19202l = {356, 191}, m19203m = "localDataFloorCached", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$localDataFloorCached$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$localDataFloorCached$1(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$localDataFloorCached$1> nv0Var) {
        super(nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.localDataFloorCached(this);
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository$localDataFloorFlow$1.java =====
package com.wispr.data.enterprise;

import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.retention.LocalDataPolicy;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14736d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wispr/data/retention/LocalDataPolicy;", "Lvu;", "status", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Lvu;)V"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.data.enterprise.EnterpriseRepository$localDataFloorFlow$1", m19201f = "EnterpriseRepository.kt", m19202l = {142, 145, 149, 151, 155}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class EnterpriseRepository$localDataFloorFlow$1 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ EnterpriseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseRepository$localDataFloorFlow$1(EnterpriseRepository enterpriseRepository, nv0<? super EnterpriseRepository$localDataFloorFlow$1> nv0Var) {
        super(3, nv0Var);
        this.this$0 = enterpriseRepository;
    }

    @Override // p000.u52
    public final Object invoke(FlowCollector<? super LocalDataPolicy> flowCollector, InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
        EnterpriseRepository$localDataFloorFlow$1 enterpriseRepository$localDataFloorFlow$1 = new EnterpriseRepository$localDataFloorFlow$1(this.this$0, nv0Var);
        enterpriseRepository$localDataFloorFlow$1.L$0 = flowCollector;
        enterpriseRepository$localDataFloorFlow$1.L$1 = interfaceC3808vu;
        return enterpriseRepository$localDataFloorFlow$1.invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0045, code lost:
    
        if (r11 == r2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c5, code lost:
    
        if (r0.emit(r11, r10) == r2) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            boolean z = interfaceC3808vu instanceof InterfaceC3808vu.a;
            EnterpriseRepository enterpriseRepository = this.this$0;
            if (z) {
                this.L$0 = flowCollector;
                this.L$1 = null;
                this.label = 1;
                obj = enterpriseRepository.awaitPolicy(this);
            } else {
                mutableStateFlow = enterpriseRepository._localDataFloorResolved;
                mutableStateFlow.setValue(Boolean.FALSE);
                LocalDataPolicy localDataPolicy = LocalDataPolicy.StoreNormally;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 5;
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
            } else if (i != 5) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            return Unit.f27308a;
        }
        AbstractC3244b.m14748b(obj);
        EnterprisePolicy enterprisePolicy = (EnterprisePolicy) obj;
        if (enterprisePolicy instanceof EnterprisePolicy.Known) {
            mutableStateFlow3 = this.this$0._localDataFloorResolved;
            mutableStateFlow3.setValue(Boolean.TRUE);
            LocalDataPolicy localDataDelete = ((EnterprisePolicy.Known) enterprisePolicy).getLocalDataDelete();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
        } else if (Intrinsics.m14858c(enterprisePolicy, EnterprisePolicy.NotEnterprise.INSTANCE)) {
            mutableStateFlow2 = this.this$0._localDataFloorResolved;
            mutableStateFlow2.setValue(Boolean.TRUE);
            LocalDataPolicy localDataPolicy2 = LocalDataPolicy.StoreNormally;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
        } else {
            if (!Intrinsics.m14858c(enterprisePolicy, EnterprisePolicy.Unknown.INSTANCE)) {
                ra0.m18540d();
                return null;
            }
            LocalDataPolicy localDataPolicy3 = LocalDataPolicy.StoreNormally;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 4;
        }
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository.java =====
package com.wispr.data.enterprise;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.flow.openapi.apis.EnterpriseApi;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.jk5;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001dR#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0006¢\u0006\u0012\n\u0004\b%\u0010\u001c\u0012\u0004\b'\u0010\u001f\u001a\u0004\b&\u0010\u001dR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0011\u00102\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterpriseRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "Lcom/wispr/data/retention/LocalDataPolicy;", "awaitLocalDataFloor", "(Lnv0;)Ljava/lang/Object;", "localDataFloorCached", "", "invalidateLocalDataFloor", "", "awaitPrivacyModeLocked", "Lcom/wispr/data/enterprise/EnterprisePolicy;", "awaitPolicy", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/EnterpriseApi;", "enterpriseApi", "Lcom/wispr/flow/openapi/apis/EnterpriseApi;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/StateFlow;", "isPrivacyModeLockedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isPrivacyModeLockedFlow$annotations", "()V", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_localDataFloorResolved", "Lkotlinx/coroutines/flow/MutableStateFlow;", "localDataFloorResolvedFlow", "getLocalDataFloorResolvedFlow", "localDataFloorFlow", "getLocalDataFloorFlow", "getLocalDataFloorFlow$annotations", "Lkotlinx/coroutines/sync/Mutex;", "floorCacheMutex", "Lkotlinx/coroutines/sync/Mutex;", "cachedFloor", "Lcom/wispr/data/retention/LocalDataPolicy;", "", "cachedFloorAtMs", "J", "getLastKnownLocalDataFloor", "()Lcom/wispr/data/retention/LocalDataPolicy;", "lastKnownLocalDataFloor", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class EnterpriseRepository {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long FLOOR_CACHE_TTL_MS = 60000;

    @Deprecated
    public static final int HTTP_NO_CONTENT = 204;

    @Deprecated
    public static final long STOP_TIMEOUT_MS = 5000;
    private final MutableStateFlow<Boolean> _localDataFloorResolved;
    private final jk5 apiClient;
    private final AuthenticatorRepository authenticatorRepository;
    private volatile LocalDataPolicy cachedFloor;
    private long cachedFloorAtMs;
    private final CoroutineScope coroutineScope;
    private final EnterpriseApi enterpriseApi;
    private final Mutex floorCacheMutex;
    private final StateFlow<Boolean> isPrivacyModeLockedFlow;
    private final StateFlow<LocalDataPolicy> localDataFloorFlow;
    private final StateFlow<Boolean> localDataFloorResolvedFlow;

    public EnterpriseRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        jk5 jk5Var = new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.enterpriseApi = (EnterpriseApi) jk5Var.m14250a(EnterpriseApi.class);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()));
        this.coroutineScope = m15287a;
        ChannelFlowTransformLatest m15457I = FlowKt.m15457I(authenticatorRepository.m5132g0(), new EnterpriseRepository$isPrivacyModeLockedFlow$1(this, null));
        SharingStarted m15515a = SharingStarted.Companion.m15515a(2);
        Boolean bool = Boolean.FALSE;
        this.isPrivacyModeLockedFlow = FlowKt.m15455G(m15457I, m15287a, m15515a, bool);
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(bool);
        this._localDataFloorResolved = m15518a;
        this.localDataFloorResolvedFlow = FlowKt.m15459b(m15518a);
        this.localDataFloorFlow = FlowKt.m15455G(FlowKt.m15457I(authenticatorRepository.m5132g0(), new EnterpriseRepository$localDataFloorFlow$1(this, null)), m15287a, SharingStarted.Companion.m15515a(2), LocalDataPolicy.StoreNormally);
        this.floorCacheMutex = new MutexImpl();
    }

    public static /* synthetic */ void getLocalDataFloorFlow$annotations() {
    }

    public static /* synthetic */ void isPrivacyModeLockedFlow$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitLocalDataFloor(nv0<? super LocalDataPolicy> nv0Var) {
        EnterpriseRepository$awaitLocalDataFloor$1 enterpriseRepository$awaitLocalDataFloor$1;
        int i;
        LocalDataPolicy localDataDelete;
        if (nv0Var instanceof EnterpriseRepository$awaitLocalDataFloor$1) {
            enterpriseRepository$awaitLocalDataFloor$1 = (EnterpriseRepository$awaitLocalDataFloor$1) nv0Var;
            int i2 = enterpriseRepository$awaitLocalDataFloor$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                enterpriseRepository$awaitLocalDataFloor$1.label = i2 - Integer.MIN_VALUE;
                Object obj = enterpriseRepository$awaitLocalDataFloor$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = enterpriseRepository$awaitLocalDataFloor$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    enterpriseRepository$awaitLocalDataFloor$1.label = 1;
                    obj = awaitPolicy(enterpriseRepository$awaitLocalDataFloor$1);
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
                EnterprisePolicy.Known known = obj instanceof EnterprisePolicy.Known ? (EnterprisePolicy.Known) obj : null;
                return (known != null || (localDataDelete = known.getLocalDataDelete()) == null) ? LocalDataPolicy.StoreNormally : localDataDelete;
            }
        }
        enterpriseRepository$awaitLocalDataFloor$1 = new EnterpriseRepository$awaitLocalDataFloor$1(this, nv0Var);
        Object obj3 = enterpriseRepository$awaitLocalDataFloor$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = enterpriseRepository$awaitLocalDataFloor$1.label;
        if (i != 0) {
        }
        if (obj3 instanceof EnterprisePolicy.Known) {
        }
        if (known != null) {
        }
    }

    public final Object awaitPolicy(nv0<? super EnterprisePolicy> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new EnterpriseRepository$awaitPolicy$2(this, null), nv0Var);
    }

    public final Object awaitPrivacyModeLocked(nv0<? super Boolean> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new EnterpriseRepository$awaitPrivacyModeLocked$2(this, null), nv0Var);
    }

    public final LocalDataPolicy getLastKnownLocalDataFloor() {
        LocalDataPolicy localDataPolicy = this.cachedFloor;
        return localDataPolicy == null ? LocalDataPolicy.StoreNormally : localDataPolicy;
    }

    public final StateFlow<LocalDataPolicy> getLocalDataFloorFlow() {
        return this.localDataFloorFlow;
    }

    public final StateFlow<Boolean> getLocalDataFloorResolvedFlow() {
        return this.localDataFloorResolvedFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invalidateLocalDataFloor(nv0<? super Unit> nv0Var) {
        EnterpriseRepository$invalidateLocalDataFloor$1 enterpriseRepository$invalidateLocalDataFloor$1;
        int i;
        Mutex mutex;
        try {
            if (nv0Var instanceof EnterpriseRepository$invalidateLocalDataFloor$1) {
                enterpriseRepository$invalidateLocalDataFloor$1 = (EnterpriseRepository$invalidateLocalDataFloor$1) nv0Var;
                int i2 = enterpriseRepository$invalidateLocalDataFloor$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    enterpriseRepository$invalidateLocalDataFloor$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = enterpriseRepository$invalidateLocalDataFloor$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = enterpriseRepository$invalidateLocalDataFloor$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        Mutex mutex2 = this.floorCacheMutex;
                        enterpriseRepository$invalidateLocalDataFloor$1.L$0 = mutex2;
                        enterpriseRepository$invalidateLocalDataFloor$1.label = 1;
                        if (mutex2.mo15604g(enterpriseRepository$invalidateLocalDataFloor$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        mutex = mutex2;
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex = (Mutex) enterpriseRepository$invalidateLocalDataFloor$1.L$0;
                        AbstractC3244b.m14748b(obj);
                    }
                    this.cachedFloor = null;
                    this.cachedFloorAtMs = 0L;
                    this._localDataFloorResolved.setValue(Boolean.FALSE);
                    return Unit.f27308a;
                }
            }
            this.cachedFloor = null;
            this.cachedFloorAtMs = 0L;
            this._localDataFloorResolved.setValue(Boolean.FALSE);
            return Unit.f27308a;
        } finally {
            mutex.mo15605p(null);
        }
        enterpriseRepository$invalidateLocalDataFloor$1 = new EnterpriseRepository$invalidateLocalDataFloor$1(this, nv0Var);
        Object obj2 = enterpriseRepository$invalidateLocalDataFloor$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = enterpriseRepository$invalidateLocalDataFloor$1.label;
        if (i != 0) {
        }
    }

    public final StateFlow<Boolean> isPrivacyModeLockedFlow() {
        return this.isPrivacyModeLockedFlow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
    
        if (r13.mo15604g(r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object localDataFloorCached(nv0<? super LocalDataPolicy> nv0Var) {
        EnterpriseRepository$localDataFloorCached$1 enterpriseRepository$localDataFloorCached$1;
        Object obj;
        int i;
        Mutex mutex;
        Mutex mutex2;
        long currentTimeMillis;
        LocalDataPolicy localDataPolicy;
        Object awaitLocalDataFloor;
        long j;
        try {
            if (nv0Var instanceof EnterpriseRepository$localDataFloorCached$1) {
                enterpriseRepository$localDataFloorCached$1 = (EnterpriseRepository$localDataFloorCached$1) nv0Var;
                int i2 = enterpriseRepository$localDataFloorCached$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    enterpriseRepository$localDataFloorCached$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = enterpriseRepository$localDataFloorCached$1.result;
                    obj = CoroutineSingletons.f27361d;
                    i = enterpriseRepository$localDataFloorCached$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        mutex = this.floorCacheMutex;
                        enterpriseRepository$localDataFloorCached$1.L$0 = mutex;
                        enterpriseRepository$localDataFloorCached$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j = enterpriseRepository$localDataFloorCached$1.J$0;
                            mutex2 = (Mutex) enterpriseRepository$localDataFloorCached$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj2);
                                LocalDataPolicy localDataPolicy2 = (LocalDataPolicy) obj2;
                                this.cachedFloor = localDataPolicy2;
                                this.cachedFloorAtMs = j;
                                localDataPolicy = localDataPolicy2;
                                mutex = mutex2;
                                mutex.mo15605p(null);
                                return localDataPolicy;
                            } catch (Throwable th) {
                                th = th;
                                mutex2.mo15605p(null);
                                throw th;
                            }
                        }
                        Mutex mutex3 = (Mutex) enterpriseRepository$localDataFloorCached$1.L$0;
                        AbstractC3244b.m14748b(obj2);
                        mutex = mutex3;
                    }
                    currentTimeMillis = System.currentTimeMillis();
                    localDataPolicy = this.cachedFloor;
                    if (localDataPolicy == null && currentTimeMillis - this.cachedFloorAtMs < 60000) {
                        mutex.mo15605p(null);
                        return localDataPolicy;
                    }
                    enterpriseRepository$localDataFloorCached$1.L$0 = mutex;
                    enterpriseRepository$localDataFloorCached$1.L$1 = null;
                    enterpriseRepository$localDataFloorCached$1.J$0 = currentTimeMillis;
                    enterpriseRepository$localDataFloorCached$1.label = 2;
                    awaitLocalDataFloor = awaitLocalDataFloor(enterpriseRepository$localDataFloorCached$1);
                    if (awaitLocalDataFloor != obj) {
                        mutex2 = mutex;
                        obj2 = awaitLocalDataFloor;
                        j = currentTimeMillis;
                        LocalDataPolicy localDataPolicy22 = (LocalDataPolicy) obj2;
                        this.cachedFloor = localDataPolicy22;
                        this.cachedFloorAtMs = j;
                        localDataPolicy = localDataPolicy22;
                        mutex = mutex2;
                        mutex.mo15605p(null);
                        return localDataPolicy;
                    }
                    return obj;
                }
            }
            currentTimeMillis = System.currentTimeMillis();
            localDataPolicy = this.cachedFloor;
            if (localDataPolicy == null) {
            }
            enterpriseRepository$localDataFloorCached$1.L$0 = mutex;
            enterpriseRepository$localDataFloorCached$1.L$1 = null;
            enterpriseRepository$localDataFloorCached$1.J$0 = currentTimeMillis;
            enterpriseRepository$localDataFloorCached$1.label = 2;
            awaitLocalDataFloor = awaitLocalDataFloor(enterpriseRepository$localDataFloorCached$1);
            if (awaitLocalDataFloor != obj) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.mo15605p(null);
            throw th;
        }
        enterpriseRepository$localDataFloorCached$1 = new EnterpriseRepository$localDataFloorCached$1(this, nv0Var);
        Object obj22 = enterpriseRepository$localDataFloorCached$1.result;
        obj = CoroutineSingletons.f27361d;
        i = enterpriseRepository$localDataFloorCached$1.label;
        if (i != 0) {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/enterprise/EnterpriseRepository$Companion;", "", "<init>", "()V", "STOP_TIMEOUT_MS", "", "HTTP_NO_CONTENT", "", "FLOOR_CACHE_TTL_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepositoryKt.java =====
package com.wispr.data.enterprise;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.data.enterprise.EnterprisePolicy;
import com.wispr.data.retention.LocalDataPolicyResolution;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a \u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¨\u0006\r"}, m14736d2 = {"parseEnterprisePolicy", "Lcom/wispr/data/enterprise/EnterprisePolicy;", CustomerIOPushNotificationHandler.BODY_KEY, "", "isMalformedBoolean", "", "map", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "parseIsPrivacyLocked", "isLockFlagTruthy", "value", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class EnterpriseRepositoryKt {
    private static final boolean isLockFlagTruthy(Object obj) {
        Objects.checkIndex(0, 2);
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return true;
    }

    private static final boolean isMalformedBoolean(Map<?, ?> map, String str) {
        return (map.get(str) == null || (map.get(str) instanceof Boolean)) ? false : true;
    }

    public static final EnterprisePolicy parseEnterprisePolicy(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return EnterprisePolicy.Unknown.INSTANCE;
        }
        Object obj2 = map.get(MonetizationViewModel.ENTRY_SETTINGS);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return EnterprisePolicy.Unknown.INSTANCE;
        }
        if (isMalformedBoolean(map2, "zdr") || isMalformedBoolean(map2, "zdrLocked") || isMalformedBoolean(map2, "allowShareData") || isMalformedBoolean(map, "hipaaBaaSigned")) {
            return EnterprisePolicy.Unknown.INSTANCE;
        }
        Object obj3 = map.get("hipaaBaaSigned");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        if (bool == null) {
            return EnterprisePolicy.Unknown.INSTANCE;
        }
        boolean booleanValue = bool.booleanValue();
        Object obj4 = map2.get("zdr");
        Boolean bool2 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object obj5 = map2.get("zdrLocked");
        Boolean bool3 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        boolean booleanValue3 = bool3 != null ? bool3.booleanValue() : false;
        Object obj6 = map2.get("allowShareData");
        return new EnterprisePolicy.Known(booleanValue2, booleanValue3, obj6 instanceof Boolean ? (Boolean) obj6 : null, booleanValue, LocalDataPolicyResolution.INSTANCE.parseEnterpriseFloor(map2.get("localDataDelete")));
    }

    public static final boolean parseIsPrivacyLocked(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(MonetizationViewModel.ENTRY_SETTINGS) : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            return false;
        }
        return isLockFlagTruthy(map2.get("zdr")) || isLockFlagTruthy(map2.get("zdrLocked"));
    }
}

// ===== FILE: com/wispr/data/enterprise/EnterpriseRepository_Factory.java =====
package com.wispr.data.enterprise;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class EnterpriseRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private EnterpriseRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static EnterpriseRepository_Factory create(xw4 xw4Var) {
        return new EnterpriseRepository_Factory(xw4Var);
    }

    public static EnterpriseRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new EnterpriseRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public EnterpriseRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}
