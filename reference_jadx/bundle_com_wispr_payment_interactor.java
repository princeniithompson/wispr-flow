
// ===== FILE: com/wispr/payment/interactor/C1930x4366b75.java =====
package com.wispr.payment.interactor;

import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/payment/interactor/PurchaseInteractor$Companion$defaultReconciliationScope$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.payment.interactor.PurchaseInteractor$Companion$defaultReconciliationScope$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1930x4366b75 extends AbstractC3249a implements CoroutineExceptionHandler {
    public C1930x4366b75(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge("PurchaseInteractor", "Uncaught exception in reconciliation scope", exception);
    }
}

// ===== FILE: com/wispr/payment/interactor/C1933a.java =====
package com.wispr.payment.interactor;

import kotlin.jvm.functions.Function0;

/* renamed from: com.wispr.payment.interactor.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1933a implements Function0 {

    /* renamed from: d */
    public /* synthetic */ PurchaseInteractor f13834d;

    /* renamed from: e */
    public /* synthetic */ int f13835e;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean invokeSuspend$lambda$0;
        invokeSuspend$lambda$0 = PurchaseInteractor$scheduleLateReconciliation$1.invokeSuspend$lambda$0(this.f13834d, this.f13835e);
        return Boolean.valueOf(invokeSuspend$lambda$0);
    }
}

// ===== FILE: com/wispr/payment/interactor/PaymentInteractor.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.repository.PaymentRepository;
import kotlin.Metadata;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/payment/interactor/PaymentInteractor;", "", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "<init>", "(Lcom/wispr/payment/repository/PaymentRepository;)V", "", "isEnterpriseUser", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/repository/PaymentRepository;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PaymentInteractor {
    private final PaymentRepository paymentRepository;

    public PaymentInteractor(PaymentRepository paymentRepository) {
        paymentRepository.getClass();
        this.paymentRepository = paymentRepository;
    }

    public final Object isEnterpriseUser(nv0<? super Boolean> nv0Var) {
        return this.paymentRepository.isEnterpriseUser(nv0Var);
    }
}

// ===== FILE: com/wispr/payment/interactor/PaymentInteractor_Factory.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.repository.PaymentRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PaymentInteractor_Factory implements xw4 {
    private final xw4 paymentRepositoryProvider;

    private PaymentInteractor_Factory(xw4 xw4Var) {
        this.paymentRepositoryProvider = xw4Var;
    }

    public static PaymentInteractor_Factory create(xw4 xw4Var) {
        return new PaymentInteractor_Factory(xw4Var);
    }

    public static PaymentInteractor newInstance(PaymentRepository paymentRepository) {
        return new PaymentInteractor(paymentRepository);
    }

    @Override // p000.yw4
    public PaymentInteractor get() {
        return newInstance((PaymentRepository) this.paymentRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseFailureReason.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "BILLING_UNAVAILABLE", "STORE_IDENTITY", "STORE_ERROR", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PurchaseFailureReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ PurchaseFailureReason[] $VALUES;
    public static final PurchaseFailureReason BILLING_UNAVAILABLE = new PurchaseFailureReason("BILLING_UNAVAILABLE", 0);
    public static final PurchaseFailureReason STORE_IDENTITY = new PurchaseFailureReason("STORE_IDENTITY", 1);
    public static final PurchaseFailureReason STORE_ERROR = new PurchaseFailureReason("STORE_ERROR", 2);

    private static final /* synthetic */ PurchaseFailureReason[] $values() {
        return new PurchaseFailureReason[]{BILLING_UNAVAILABLE, STORE_IDENTITY, STORE_ERROR};
    }

    static {
        PurchaseFailureReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private PurchaseFailureReason(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static PurchaseFailureReason valueOf(String str) {
        return (PurchaseFailureReason) Enum.valueOf(PurchaseFailureReason.class, str);
    }

    public static PurchaseFailureReason[] values() {
        return (PurchaseFailureReason[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseFlowState.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState;", "", "Idle", "Purchasing", "Activated", "Reconciled", "Cancelled", "NothingToRestore", "Failed", "Lcom/wispr/payment/interactor/PurchaseFlowState$Activated;", "Lcom/wispr/payment/interactor/PurchaseFlowState$Cancelled;", "Lcom/wispr/payment/interactor/PurchaseFlowState$Failed;", "Lcom/wispr/payment/interactor/PurchaseFlowState$Idle;", "Lcom/wispr/payment/interactor/PurchaseFlowState$NothingToRestore;", "Lcom/wispr/payment/interactor/PurchaseFlowState$Purchasing;", "Lcom/wispr/payment/interactor/PurchaseFlowState$Reconciled;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PurchaseFlowState {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Activated;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Activated implements PurchaseFlowState {
        public static final Activated INSTANCE = new Activated();

        private Activated() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Activated);
        }

        public int hashCode() {
            return -650229840;
        }

        public String toString() {
            return "Activated";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Cancelled;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Cancelled implements PurchaseFlowState {
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Cancelled);
        }

        public int hashCode() {
            return -378034384;
        }

        public String toString() {
            return "Cancelled";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Idle;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Idle implements PurchaseFlowState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -1718332779;
        }

        public String toString() {
            return "Idle";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$NothingToRestore;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NothingToRestore implements PurchaseFlowState {
        public static final NothingToRestore INSTANCE = new NothingToRestore();

        private NothingToRestore() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NothingToRestore);
        }

        public int hashCode() {
            return -2045586553;
        }

        public String toString() {
            return "NothingToRestore";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Purchasing;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Purchasing implements PurchaseFlowState {
        public static final Purchasing INSTANCE = new Purchasing();

        private Purchasing() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Purchasing);
        }

        public int hashCode() {
            return -425974913;
        }

        public String toString() {
            return "Purchasing";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Reconciled;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Reconciled implements PurchaseFlowState {
        public static final Reconciled INSTANCE = new Reconciled();

        private Reconciled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Reconciled);
        }

        public int hashCode() {
            return -103416617;
        }

        public String toString() {
            return "Reconciled";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseFlowState$Failed;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "reason", "Lcom/wispr/payment/interactor/PurchaseFailureReason;", "debugMessage", "", "<init>", "(Lcom/wispr/payment/interactor/PurchaseFailureReason;Ljava/lang/String;)V", "getReason", "()Lcom/wispr/payment/interactor/PurchaseFailureReason;", "getDebugMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements PurchaseFlowState {
        private final String debugMessage;
        private final PurchaseFailureReason reason;

        public Failed(PurchaseFailureReason purchaseFailureReason, String str) {
            purchaseFailureReason.getClass();
            this.reason = purchaseFailureReason;
            this.debugMessage = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, PurchaseFailureReason purchaseFailureReason, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                purchaseFailureReason = failed.reason;
            }
            if ((i & 2) != 0) {
                str = failed.debugMessage;
            }
            return failed.copy(purchaseFailureReason, str);
        }

        /* renamed from: component1, reason: from getter */
        public final PurchaseFailureReason getReason() {
            return this.reason;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final Failed copy(PurchaseFailureReason reason, String debugMessage) {
            reason.getClass();
            return new Failed(reason, debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.reason == failed.reason && Intrinsics.m14858c(this.debugMessage, failed.debugMessage);
        }

        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final PurchaseFailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            int hashCode = this.reason.hashCode() * 31;
            String str = this.debugMessage;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", debugMessage=" + this.debugMessage + ")";
        }

        public /* synthetic */ Failed(PurchaseFailureReason purchaseFailureReason, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(purchaseFailureReason, (i & 2) != 0 ? null : str);
        }
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$launchPaywallReconciliation$1.java =====
package com.wispr.payment.interactor;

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
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$launchPaywallReconciliation$1", m19201f = "PurchaseInteractor.kt", m19202l = {168}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$launchPaywallReconciliation$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$launchPaywallReconciliation$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$launchPaywallReconciliation$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new PurchaseInteractor$launchPaywallReconciliation$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((PurchaseInteractor$launchPaywallReconciliation$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            PurchaseInteractor purchaseInteractor = this.this$0;
            this.label = 1;
            if (purchaseInteractor.reconcileAfterPaywallTransaction(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$launchPlayManagementReconciliation$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$launchPlayManagementReconciliation$1", m19201f = "PurchaseInteractor.kt", m19202l = {235, 239}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$launchPlayManagementReconciliation$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$launchPlayManagementReconciliation$1(PurchaseInteractor purchaseInteractor, int i, nv0<? super PurchaseInteractor$launchPlayManagementReconciliation$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
        this.$generation = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        PurchaseInteractor$launchPlayManagementReconciliation$1 purchaseInteractor$launchPlayManagementReconciliation$1 = new PurchaseInteractor$launchPlayManagementReconciliation$1(this.this$0, this.$generation, nv0Var);
        purchaseInteractor$launchPlayManagementReconciliation$1.L$0 = obj;
        return purchaseInteractor$launchPlayManagementReconciliation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((PurchaseInteractor$launchPlayManagementReconciliation$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(r5, r12) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00af, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ad, code lost:
    
        if (r13 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ad -> B:6:0x001b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator<Long> it;
        StoreEntitlement storeEntitlement;
        long j;
        StoreEntitlement storeEntitlement2;
        AtomicInteger atomicInteger;
        AtomicLong atomicLong;
        PaymentRepository paymentRepository;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StoreEntitlement storeEntitlement3 = (StoreEntitlement) this.this$0.subscriptionsClient.getEntitlementStateFlow().getValue();
            it = ReconciliationPolicy.INSTANCE.getPLAY_MANAGEMENT_POLL_DELAYS_MS().iterator();
            storeEntitlement = storeEntitlement3;
            if (it.hasNext()) {
            }
        } else if (i == 1) {
            j = this.J$0;
            it = (Iterator) this.L$2;
            storeEntitlement = (StoreEntitlement) this.L$1;
            AbstractC3244b.m14748b(obj);
            long j2 = j;
            storeEntitlement2 = storeEntitlement;
            atomicInteger = this.this$0.playManagementGeneration;
            if (atomicInteger.get() == this.$generation) {
            }
        } else {
            if (i != 2) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) this.L$2;
            storeEntitlement2 = (StoreEntitlement) this.L$1;
            AbstractC3244b.m14748b(obj);
            storeEntitlement = storeEntitlement2;
            StoreEntitlement storeEntitlement4 = (StoreEntitlement) obj;
            paymentRepository = this.this$0.paymentRepository;
            paymentRepository.refresh();
            if (storeEntitlement4 != null && ReconciliationPolicy.INSTANCE.hasEntitlementShifted(storeEntitlement, storeEntitlement4)) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Play management round trip reconciled: entitlement shifted");
                return Unit.f27308a;
            }
            if (it.hasNext()) {
                return Unit.f27308a;
            }
            j = it.next().longValue();
            if (j > 0) {
                this.L$0 = coroutineScope;
                this.L$1 = storeEntitlement;
                this.L$2 = it;
                this.J$0 = j;
                this.label = 1;
            }
            long j22 = j;
            storeEntitlement2 = storeEntitlement;
            atomicInteger = this.this$0.playManagementGeneration;
            if (atomicInteger.get() == this.$generation) {
                return Unit.f27308a;
            }
            atomicLong = this.this$0.lastEntitlementRefreshAtMillis;
            atomicLong.set(System.currentTimeMillis());
            SubscriptionsClient subscriptionsClient = this.this$0.subscriptionsClient;
            this.L$0 = coroutineScope;
            this.L$1 = storeEntitlement2;
            this.L$2 = it;
            this.J$0 = j22;
            this.label = 2;
            obj = subscriptionsClient.refreshEntitlement(this);
        }
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$purchase$1.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor", m19201f = "PurchaseInteractor.kt", m19202l = {107, 111, 113}, m19203m = "purchase", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$purchase$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$purchase$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$purchase$1> nv0Var) {
        super(nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.purchase(null, null, null, this);
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$reconcile$1.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor", m19201f = "PurchaseInteractor.kt", m19202l = {264}, m19203m = "reconcile", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$reconcile$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$reconcile$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$reconcile$1> nv0Var) {
        super(nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object reconcile;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        reconcile = this.this$0.reconcile(this);
        return reconcile;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$reconcile$2.java =====
package com.wispr.payment.interactor;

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
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$reconcile$2", m19201f = "PurchaseInteractor.kt", m19202l = {268}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$reconcile$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$reconcile$2(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$reconcile$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new PurchaseInteractor$reconcile$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((PurchaseInteractor$reconcile$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object warnIfEntitlementMissing;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            PurchaseInteractor purchaseInteractor = this.this$0;
            this.label = 1;
            warnIfEntitlementMissing = purchaseInteractor.warnIfEntitlementMissing(this);
            if (warnIfEntitlementMissing == coroutineSingletons) {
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

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$reconcile$reconciled$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.PaymentRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/model/SubscriptionDetails;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$reconcile$reconciled$1", m19201f = "PurchaseInteractor.kt", m19202l = {265}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$reconcile$reconciled$1 extends SuspendLambda implements Function1<nv0<? super SubscriptionDetails>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$reconcile$reconciled$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$reconcile$reconciled$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new PurchaseInteractor$reconcile$reconciled$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super SubscriptionDetails> nv0Var) {
        return ((PurchaseInteractor$reconcile$reconciled$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentRepository paymentRepository;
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
        paymentRepository = this.this$0.paymentRepository;
        this.label = 1;
        Object fetchSubscriptionDetails$Flow_App_shared = paymentRepository.fetchSubscriptionDetails$Flow_App_shared(this);
        return fetchSubscriptionDetails$Flow_App_shared == coroutineSingletons ? coroutineSingletons : fetchSubscriptionDetails$Flow_App_shared;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$reconcileAfterPaywallTransaction$1.java =====
package com.wispr.payment.interactor;

import com.revenuecat.purchases.p006ui.revenuecatui.components.SensibleDefaults;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor", m19201f = "PurchaseInteractor.kt", m19202l = {SensibleDefaults.X_OFFSET}, m19203m = "reconcileAfterPaywallTransaction", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$reconcileAfterPaywallTransaction$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$reconcileAfterPaywallTransaction$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$reconcileAfterPaywallTransaction$1> nv0Var) {
        super(nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.reconcileAfterPaywallTransaction(this);
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$refreshEntitlementIfStale$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.subscription.SubscriptionsClient;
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
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$refreshEntitlementIfStale$1", m19201f = "PurchaseInteractor.kt", m19202l = {220}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$refreshEntitlementIfStale$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$refreshEntitlementIfStale$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$refreshEntitlementIfStale$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new PurchaseInteractor$refreshEntitlementIfStale$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((PurchaseInteractor$refreshEntitlementIfStale$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SubscriptionsClient subscriptionsClient = this.this$0.subscriptionsClient;
            this.label = 1;
            if (subscriptionsClient.refreshEntitlement(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$restore$1.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor", m19201f = "PurchaseInteractor.kt", m19202l = {136, 139, 140}, m19203m = "restore", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$restore$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$restore$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$restore$1> nv0Var) {
        super(nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.restore(this);
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$scheduleLateReconciliation$1$paid$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.PaymentRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/model/SubscriptionDetails;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$scheduleLateReconciliation$1$paid$1", m19201f = "PurchaseInteractor.kt", m19202l = {302}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$scheduleLateReconciliation$1$paid$1 extends SuspendLambda implements Function1<nv0<? super SubscriptionDetails>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$scheduleLateReconciliation$1$paid$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$scheduleLateReconciliation$1$paid$1> nv0Var) {
        super(1, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(nv0<?> nv0Var) {
        return new PurchaseInteractor$scheduleLateReconciliation$1$paid$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(nv0<? super SubscriptionDetails> nv0Var) {
        return ((PurchaseInteractor$scheduleLateReconciliation$1$paid$1) create(nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentRepository paymentRepository;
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
        paymentRepository = this.this$0.paymentRepository;
        this.label = 1;
        Object fetchSubscriptionDetails$Flow_App_shared = paymentRepository.fetchSubscriptionDetails$Flow_App_shared(this);
        return fetchSubscriptionDetails$Flow_App_shared == coroutineSingletons ? coroutineSingletons : fetchSubscriptionDetails$Flow_App_shared;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$scheduleLateReconciliation$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.interactor.PurchaseFlowState;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$scheduleLateReconciliation$1", m19201f = "PurchaseInteractor.kt", m19202l = {301}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$scheduleLateReconciliation$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$scheduleLateReconciliation$1(PurchaseInteractor purchaseInteractor, int i, nv0<? super PurchaseInteractor$scheduleLateReconciliation$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
        this.$generation = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(PurchaseInteractor purchaseInteractor, int i) {
        AtomicInteger atomicInteger;
        atomicInteger = purchaseInteractor.lateReconcileGeneration;
        return atomicInteger.get() == i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        PurchaseInteractor$scheduleLateReconciliation$1 purchaseInteractor$scheduleLateReconciliation$1 = new PurchaseInteractor$scheduleLateReconciliation$1(this.this$0, this.$generation, nv0Var);
        purchaseInteractor$scheduleLateReconciliation$1.L$0 = obj;
        return purchaseInteractor$scheduleLateReconciliation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((PurchaseInteractor$scheduleLateReconciliation$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PurchaseInteractor$scheduleLateReconciliation$1 purchaseInteractor$scheduleLateReconciliation$1;
        MutableStateFlow mutableStateFlow;
        PaymentRepository paymentRepository;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            ReconciliationPolicy reconciliationPolicy = ReconciliationPolicy.INSTANCE;
            PurchaseInteractor$scheduleLateReconciliation$1$paid$1 purchaseInteractor$scheduleLateReconciliation$1$paid$1 = new PurchaseInteractor$scheduleLateReconciliation$1$paid$1(this.this$0, null);
            PurchaseInteractor purchaseInteractor = this.this$0;
            int i2 = this.$generation;
            C1933a c1933a = new C1933a();
            c1933a.f13834d = purchaseInteractor;
            c1933a.f13835e = i2;
            VarHandle.storeStoreFence();
            this.L$0 = coroutineScope;
            this.label = 1;
            purchaseInteractor$scheduleLateReconciliation$1 = this;
            obj = ReconciliationPolicy.awaitBackendPaidLate$default(reconciliationPolicy, purchaseInteractor$scheduleLateReconciliation$1$paid$1, null, null, c1933a, purchaseInteractor$scheduleLateReconciliation$1, 6, null);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            purchaseInteractor$scheduleLateReconciliation$1 = this;
        }
        if (!((Boolean) obj).booleanValue()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "Backend still not paid after the late reconciliation window", (Throwable) null, 4, (Object) null);
            return Unit.f27308a;
        }
        mutableStateFlow = purchaseInteractor$scheduleLateReconciliation$1.this$0._purchaseFlowState;
        mutableStateFlow.mo15491d(PurchaseFlowState.Activated.INSTANCE, PurchaseFlowState.Reconciled.INSTANCE);
        paymentRepository = purchaseInteractor$scheduleLateReconciliation$1.this$0.paymentRepository;
        paymentRepository.refresh();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "Purchase reconciled with backend (late)");
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$warnIfEntitlementMissing$1.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor", m19201f = "PurchaseInteractor.kt", m19202l = {286}, m19203m = "warnIfEntitlementMissing", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$warnIfEntitlementMissing$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$warnIfEntitlementMissing$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$warnIfEntitlementMissing$1> nv0Var) {
        super(nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object warnIfEntitlementMissing;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        warnIfEntitlementMissing = this.this$0.warnIfEntitlementMissing(this);
        return warnIfEntitlementMissing;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor$warnIfEntitlementMissing$entitled$1.java =====
package com.wispr.payment.interactor;

import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/subscription/StoreEntitlement;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$warnIfEntitlementMissing$entitled$1", m19201f = "PurchaseInteractor.kt", m19202l = {287}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class PurchaseInteractor$warnIfEntitlementMissing$entitled$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super StoreEntitlement>, Object> {
    int label;
    final /* synthetic */ PurchaseInteractor this$0;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "Lcom/wispr/payment/subscription/StoreEntitlement;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$warnIfEntitlementMissing$entitled$1$1", m19201f = "PurchaseInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.interactor.PurchaseInteractor$warnIfEntitlementMissing$entitled$1$1 */
    public static final class C19321 extends SuspendLambda implements Function2<StoreEntitlement, nv0<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C19321(nv0<? super C19321> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C19321 c19321 = new C19321(nv0Var);
            c19321.L$0 = obj;
            return c19321;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(StoreEntitlement storeEntitlement, nv0<? super Boolean> nv0Var) {
            return ((C19321) create(storeEntitlement, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StoreEntitlement storeEntitlement = (StoreEntitlement) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            boolean z = false;
            if (storeEntitlement != null && storeEntitlement.isProActive()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor$warnIfEntitlementMissing$entitled$1(PurchaseInteractor purchaseInteractor, nv0<? super PurchaseInteractor$warnIfEntitlementMissing$entitled$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = purchaseInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new PurchaseInteractor$warnIfEntitlementMissing$entitled$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super StoreEntitlement> nv0Var) {
        return ((PurchaseInteractor$warnIfEntitlementMissing$entitled$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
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
        StateFlow<StoreEntitlement> entitlementStateFlow = this.this$0.subscriptionsClient.getEntitlementStateFlow();
        C19321 c19321 = new C19321(null);
        this.label = 1;
        Object m15477t = FlowKt.m15477t(entitlementStateFlow, c19321, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor.java =====
package com.wispr.payment.interactor;

import android.app.Activity;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.payment.interactor.PurchaseFlowState;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.PurchaseOutcome;
import com.wispr.payment.subscription.RestoreOutcome;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010$\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0086@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b&\u0010\u0013J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010\u000fJ\u0010\u0010(\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b(\u0010\u0013J\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000fJ\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\u000fJ\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u0014008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u0014038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010=R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0019\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E038F¢\u0006\u0006\u001a\u0004\bF\u00107¨\u0006I"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseInteractor;", "", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "subscriptionsClient", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lkotlinx/coroutines/CoroutineScope;", "reconciliationScope", "<init>", "(Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/auth/AuthenticatorRepository;Lkotlinx/coroutines/CoroutineScope;)V", "(Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/auth/AuthenticatorRepository;)V", "", "resetIfStrandedPurchasing", "()V", "launchPlayManagementReconciliation", "", "ensureSignedIn", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/interactor/PurchaseFlowState;", "reconcile", "warnIfEntitlementMissing", "", "generation", "scheduleLateReconciliation", "(I)V", "Lcom/wispr/payment/interactor/PurchaseFailureReason;", "reason", "fail", "(Lcom/wispr/payment/interactor/PurchaseFailureReason;)Lcom/wispr/payment/interactor/PurchaseFlowState;", "Landroid/app/Activity;", "activity", "", "offeringId", "packageId", "purchase", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "restore", "launchPaywallReconciliation", "reconcileAfterPaywallTransaction", "onPlayManagementOpened", "onAppForegrounded", "refreshEntitlementIfStale", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "Lcom/wispr/payment/repository/PaymentRepository;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_purchaseFlowState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "purchaseFlowState", "Lkotlinx/coroutines/flow/StateFlow;", "getPurchaseFlowState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/sync/Mutex;", "flowMutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/atomic/AtomicInteger;", "lateReconcileGeneration", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "playManagementReturnPending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "playManagementGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "lastEntitlementRefreshAtMillis", "Ljava/util/concurrent/atomic/AtomicLong;", "Lcom/wispr/payment/subscription/StoreEntitlement;", "getStoreEntitlement", "storeEntitlement", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PurchaseInteractor {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long ENTITLEMENT_GRACE_MS = 5000;
    public static final long ENTITLEMENT_REFRESH_MIN_INTERVAL_MS = 60000;
    public static final long FOREGROUND_PLAN_MAX_AGE_MS = 300000;
    private final MutableStateFlow<PurchaseFlowState> _purchaseFlowState;
    private final AuthenticatorRepository authenticatorRepository;
    private final Mutex flowMutex;
    private final AtomicLong lastEntitlementRefreshAtMillis;
    private final AtomicInteger lateReconcileGeneration;
    private final PaymentRepository paymentRepository;
    private final AtomicInteger playManagementGeneration;
    private final AtomicBoolean playManagementReturnPending;
    private final StateFlow<PurchaseFlowState> purchaseFlowState;
    private final CoroutineScope reconciliationScope;
    private final SubscriptionsClient subscriptionsClient;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.payment.interactor.PurchaseInteractor$1", m19201f = "PurchaseInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TIBETAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.payment.interactor.PurchaseInteractor$1 */
    public static final class C19311 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        Object L$0;
        int label;

        public C19311(nv0<? super C19311> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return PurchaseInteractor.this.new C19311(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19311) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                StateFlow<StoreEntitlement> entitlementStateFlow = PurchaseInteractor.this.subscriptionsClient.getEntitlementStateFlow();
                final PurchaseInteractor purchaseInteractor = PurchaseInteractor.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.interactor.PurchaseInteractor.1.1
                    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
                    
                        if (r2.isProActive() == true) goto L11;
                     */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(StoreEntitlement storeEntitlement, nv0<? super Unit> nv0Var) {
                        StoreEntitlement storeEntitlement2 = (StoreEntitlement) ref$ObjectRef.f27388d;
                        boolean z = (storeEntitlement2 == null || storeEntitlement2.isProActive() || storeEntitlement == null) ? false : true;
                        ref$ObjectRef.f27388d = storeEntitlement;
                        if (z) {
                            purchaseInteractor.launchPaywallReconciliation();
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((StoreEntitlement) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.L$0 = null;
                this.label = 1;
                if (entitlementStateFlow.collect(flowCollector, this) == coroutineSingletons) {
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

    public PurchaseInteractor(SubscriptionsClient subscriptionsClient, PaymentRepository paymentRepository, AuthenticatorRepository authenticatorRepository, CoroutineScope coroutineScope) {
        subscriptionsClient.getClass();
        paymentRepository.getClass();
        authenticatorRepository.getClass();
        coroutineScope.getClass();
        this.subscriptionsClient = subscriptionsClient;
        this.paymentRepository = paymentRepository;
        this.authenticatorRepository = authenticatorRepository;
        this.reconciliationScope = coroutineScope;
        MutableStateFlow<PurchaseFlowState> m15518a = StateFlowKt.m15518a(PurchaseFlowState.Idle.INSTANCE);
        this._purchaseFlowState = m15518a;
        this.purchaseFlowState = FlowKt.m15459b(m15518a);
        this.flowMutex = new MutexImpl();
        this.lateReconcileGeneration = new AtomicInteger(0);
        this.playManagementReturnPending = new AtomicBoolean(false);
        this.playManagementGeneration = new AtomicInteger(0);
        this.lastEntitlementRefreshAtMillis = new AtomicLong(System.currentTimeMillis());
        BuildersKt.m15240d(coroutineScope, null, null, new C19311(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ensureSignedIn(nv0<? super Boolean> nv0Var) {
        String m5142q0 = this.authenticatorRepository.m5142q0();
        return (m5142q0 == null || StringsKt.m15169N(m5142q0)) ? Boolean.FALSE : this.subscriptionsClient.signIn(m5142q0, nv0Var);
    }

    private final PurchaseFlowState fail(PurchaseFailureReason reason) {
        PurchaseFlowState.Failed failed = new PurchaseFlowState.Failed(reason, null, 2, null);
        this._purchaseFlowState.setValue(failed);
        return failed;
    }

    private final void launchPlayManagementReconciliation() {
        BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$launchPlayManagementReconciliation$1(this, this.playManagementGeneration.incrementAndGet(), null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reconcile(nv0<? super PurchaseFlowState> nv0Var) {
        PurchaseInteractor$reconcile$1 purchaseInteractor$reconcile$1;
        int i;
        int i2;
        boolean booleanValue;
        if (nv0Var instanceof PurchaseInteractor$reconcile$1) {
            purchaseInteractor$reconcile$1 = (PurchaseInteractor$reconcile$1) nv0Var;
            int i3 = purchaseInteractor$reconcile$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                purchaseInteractor$reconcile$1.label = i3 - Integer.MIN_VALUE;
                PurchaseInteractor$reconcile$1 purchaseInteractor$reconcile$12 = purchaseInteractor$reconcile$1;
                Object obj = purchaseInteractor$reconcile$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = purchaseInteractor$reconcile$12.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    this._purchaseFlowState.setValue(PurchaseFlowState.Activated.INSTANCE);
                    int incrementAndGet = this.lateReconcileGeneration.incrementAndGet();
                    ReconciliationPolicy reconciliationPolicy = ReconciliationPolicy.INSTANCE;
                    PurchaseInteractor$reconcile$reconciled$1 purchaseInteractor$reconcile$reconciled$1 = new PurchaseInteractor$reconcile$reconciled$1(this, null);
                    purchaseInteractor$reconcile$12.I$0 = incrementAndGet;
                    purchaseInteractor$reconcile$12.label = 1;
                    Object awaitBackendPaid$default = ReconciliationPolicy.awaitBackendPaid$default(reconciliationPolicy, purchaseInteractor$reconcile$reconciled$1, 0, 0L, null, purchaseInteractor$reconcile$12, 14, null);
                    if (awaitBackendPaid$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = incrementAndGet;
                    obj = awaitBackendPaid$default;
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = purchaseInteractor$reconcile$12.I$0;
                    AbstractC3244b.m14748b(obj);
                }
                booleanValue = ((Boolean) obj).booleanValue();
                this.paymentRepository.refresh();
                BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$reconcile$2(this, null), 3);
                if (!booleanValue) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Purchase reconciled with backend");
                    return PurchaseFlowState.Reconciled.INSTANCE;
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Purchase confirmed by store but backend not yet updated (webhook lag)", (Throwable) null, 4, (Object) null);
                scheduleLateReconciliation(i2);
                return PurchaseFlowState.Activated.INSTANCE;
            }
        }
        purchaseInteractor$reconcile$1 = new PurchaseInteractor$reconcile$1(this, nv0Var);
        PurchaseInteractor$reconcile$1 purchaseInteractor$reconcile$122 = purchaseInteractor$reconcile$1;
        Object obj2 = purchaseInteractor$reconcile$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = purchaseInteractor$reconcile$122.label;
        if (i != 0) {
        }
        booleanValue = ((Boolean) obj2).booleanValue();
        this.paymentRepository.refresh();
        BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$reconcile$2(this, null), 3);
        if (!booleanValue) {
        }
    }

    private final void resetIfStrandedPurchasing() {
        if (Intrinsics.m14858c(this._purchaseFlowState.getValue(), PurchaseFlowState.Purchasing.INSTANCE)) {
            this._purchaseFlowState.setValue(PurchaseFlowState.Idle.INSTANCE);
        }
    }

    private final void scheduleLateReconciliation(int generation) {
        BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$scheduleLateReconciliation$1(this, generation, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object warnIfEntitlementMissing(nv0<? super Unit> nv0Var) {
        PurchaseInteractor$warnIfEntitlementMissing$1 purchaseInteractor$warnIfEntitlementMissing$1;
        Object obj;
        int i;
        if (nv0Var instanceof PurchaseInteractor$warnIfEntitlementMissing$1) {
            purchaseInteractor$warnIfEntitlementMissing$1 = (PurchaseInteractor$warnIfEntitlementMissing$1) nv0Var;
            int i2 = purchaseInteractor$warnIfEntitlementMissing$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                purchaseInteractor$warnIfEntitlementMissing$1.label = i2 - Integer.MIN_VALUE;
                obj = purchaseInteractor$warnIfEntitlementMissing$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = purchaseInteractor$warnIfEntitlementMissing$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    PurchaseInteractor$warnIfEntitlementMissing$entitled$1 purchaseInteractor$warnIfEntitlementMissing$entitled$1 = new PurchaseInteractor$warnIfEntitlementMissing$entitled$1(this, null);
                    purchaseInteractor$warnIfEntitlementMissing$1.label = 1;
                    obj = TimeoutKt.m15383c(5000L, purchaseInteractor$warnIfEntitlementMissing$entitled$1, purchaseInteractor$warnIfEntitlementMissing$1);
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
                if (obj == null) {
                    FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Store transaction confirmed but CustomerInfo carries no active 'Pro' entitlement", (Throwable) null, 4, (Object) null);
                }
                return Unit.f27308a;
            }
        }
        purchaseInteractor$warnIfEntitlementMissing$1 = new PurchaseInteractor$warnIfEntitlementMissing$1(this, nv0Var);
        obj = purchaseInteractor$warnIfEntitlementMissing$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = purchaseInteractor$warnIfEntitlementMissing$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
        return Unit.f27308a;
    }

    public final StateFlow<PurchaseFlowState> getPurchaseFlowState() {
        return this.purchaseFlowState;
    }

    public final StateFlow<StoreEntitlement> getStoreEntitlement() {
        return this.subscriptionsClient.getEntitlementStateFlow();
    }

    public final void launchPaywallReconciliation() {
        BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$launchPaywallReconciliation$1(this, null), 3);
    }

    public final void onAppForegrounded() {
        if (this.playManagementReturnPending.getAndSet(false)) {
            launchPlayManagementReconciliation();
        } else {
            refreshEntitlementIfStale();
            this.paymentRepository.refreshIfStale(300000L);
        }
    }

    public final void onPlayManagementOpened() {
        this.playManagementReturnPending.set(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00db, code lost:
    
        if (r11 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:13:0x003a, B:14:0x00de, B:15:0x011e, B:22:0x0054, B:23:0x00c7, B:25:0x00cd, B:28:0x00e1, B:30:0x00e9, B:31:0x00ec, B:33:0x00f0, B:34:0x00ff, B:36:0x0107, B:37:0x010f, B:39:0x0117, B:40:0x012c, B:41:0x0131, B:43:0x0066, B:44:0x00a7, B:46:0x00af, B:49:0x00b6, B:56:0x007c, B:58:0x0089, B:59:0x0098), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e1 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:13:0x003a, B:14:0x00de, B:15:0x011e, B:22:0x0054, B:23:0x00c7, B:25:0x00cd, B:28:0x00e1, B:30:0x00e9, B:31:0x00ec, B:33:0x00f0, B:34:0x00ff, B:36:0x0107, B:37:0x010f, B:39:0x0117, B:40:0x012c, B:41:0x0131, B:43:0x0066, B:44:0x00a7, B:46:0x00af, B:49:0x00b6, B:56:0x007c, B:58:0x0089, B:59:0x0098), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:13:0x003a, B:14:0x00de, B:15:0x011e, B:22:0x0054, B:23:0x00c7, B:25:0x00cd, B:28:0x00e1, B:30:0x00e9, B:31:0x00ec, B:33:0x00f0, B:34:0x00ff, B:36:0x0107, B:37:0x010f, B:39:0x0117, B:40:0x012c, B:41:0x0131, B:43:0x0066, B:44:0x00a7, B:46:0x00af, B:49:0x00b6, B:56:0x007c, B:58:0x0089, B:59:0x0098), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:13:0x003a, B:14:0x00de, B:15:0x011e, B:22:0x0054, B:23:0x00c7, B:25:0x00cd, B:28:0x00e1, B:30:0x00e9, B:31:0x00ec, B:33:0x00f0, B:34:0x00ff, B:36:0x0107, B:37:0x010f, B:39:0x0117, B:40:0x012c, B:41:0x0131, B:43:0x0066, B:44:0x00a7, B:46:0x00af, B:49:0x00b6, B:56:0x007c, B:58:0x0089, B:59:0x0098), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object purchase(Activity activity, String str, String str2, nv0<? super PurchaseFlowState> nv0Var) {
        PurchaseInteractor$purchase$1 purchaseInteractor$purchase$1;
        Object obj;
        int i;
        PurchaseFlowState fail;
        PurchaseOutcome purchaseOutcome;
        Object failed;
        try {
            if (nv0Var instanceof PurchaseInteractor$purchase$1) {
                purchaseInteractor$purchase$1 = (PurchaseInteractor$purchase$1) nv0Var;
                int i2 = purchaseInteractor$purchase$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    purchaseInteractor$purchase$1.label = i2 - Integer.MIN_VALUE;
                    obj = purchaseInteractor$purchase$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = purchaseInteractor$purchase$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        boolean tryLock = this.flowMutex.tryLock();
                        MutableStateFlow<PurchaseFlowState> mutableStateFlow = this._purchaseFlowState;
                        if (!tryLock) {
                            return mutableStateFlow.getValue();
                        }
                        mutableStateFlow.setValue(PurchaseFlowState.Purchasing.INSTANCE);
                        if (!this.subscriptionsClient.isConfigured()) {
                            fail = fail(PurchaseFailureReason.BILLING_UNAVAILABLE);
                            return fail;
                        }
                        purchaseInteractor$purchase$1.L$0 = activity;
                        purchaseInteractor$purchase$1.L$1 = str;
                        purchaseInteractor$purchase$1.L$2 = str2;
                        purchaseInteractor$purchase$1.label = 1;
                        obj = ensureSignedIn(purchaseInteractor$purchase$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else if (i == 1) {
                        str2 = (String) purchaseInteractor$purchase$1.L$2;
                        str = (String) purchaseInteractor$purchase$1.L$1;
                        activity = (Activity) purchaseInteractor$purchase$1.L$0;
                        AbstractC3244b.m14748b(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            failed = (PurchaseFlowState) obj;
                            this._purchaseFlowState.setValue(failed);
                            return failed;
                        }
                        AbstractC3244b.m14748b(obj);
                        purchaseOutcome = (PurchaseOutcome) obj;
                        if (purchaseOutcome instanceof PurchaseOutcome.Success) {
                            if (Intrinsics.m14858c(purchaseOutcome, PurchaseOutcome.Cancelled.INSTANCE)) {
                                failed = PurchaseFlowState.Cancelled.INSTANCE;
                            } else if (purchaseOutcome instanceof PurchaseOutcome.Failed) {
                                failed = new PurchaseFlowState.Failed(PurchaseFailureReason.STORE_ERROR, ((PurchaseOutcome.Failed) purchaseOutcome).getMessage());
                            } else if (Intrinsics.m14858c(purchaseOutcome, PurchaseOutcome.NotSignedIn.INSTANCE)) {
                                failed = new PurchaseFlowState.Failed(PurchaseFailureReason.STORE_IDENTITY, null, 2, null);
                            } else {
                                if (!Intrinsics.m14858c(purchaseOutcome, PurchaseOutcome.NotConfigured.INSTANCE)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                failed = new PurchaseFlowState.Failed(PurchaseFailureReason.BILLING_UNAVAILABLE, null, 2, null);
                            }
                            this._purchaseFlowState.setValue(failed);
                            return failed;
                        }
                        purchaseInteractor$purchase$1.L$0 = null;
                        purchaseInteractor$purchase$1.L$1 = null;
                        purchaseInteractor$purchase$1.L$2 = null;
                        purchaseInteractor$purchase$1.L$3 = null;
                        purchaseInteractor$purchase$1.label = 3;
                        obj = reconcile(purchaseInteractor$purchase$1);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        fail = fail(PurchaseFailureReason.STORE_IDENTITY);
                        return fail;
                    }
                    SubscriptionsClient subscriptionsClient = this.subscriptionsClient;
                    purchaseInteractor$purchase$1.L$0 = null;
                    purchaseInteractor$purchase$1.L$1 = null;
                    purchaseInteractor$purchase$1.L$2 = null;
                    purchaseInteractor$purchase$1.label = 2;
                    obj = subscriptionsClient.purchase(activity, str, str2, purchaseInteractor$purchase$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                    purchaseOutcome = (PurchaseOutcome) obj;
                    if (purchaseOutcome instanceof PurchaseOutcome.Success) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } finally {
            resetIfStrandedPurchasing();
            this.flowMutex.mo15605p(null);
        }
        purchaseInteractor$purchase$1 = new PurchaseInteractor$purchase$1(this, nv0Var);
        obj = purchaseInteractor$purchase$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = purchaseInteractor$purchase$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reconcileAfterPaywallTransaction(nv0<? super PurchaseFlowState> nv0Var) {
        PurchaseInteractor$reconcileAfterPaywallTransaction$1 purchaseInteractor$reconcileAfterPaywallTransaction$1;
        int i;
        try {
            if (nv0Var instanceof PurchaseInteractor$reconcileAfterPaywallTransaction$1) {
                purchaseInteractor$reconcileAfterPaywallTransaction$1 = (PurchaseInteractor$reconcileAfterPaywallTransaction$1) nv0Var;
                int i2 = purchaseInteractor$reconcileAfterPaywallTransaction$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    purchaseInteractor$reconcileAfterPaywallTransaction$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = purchaseInteractor$reconcileAfterPaywallTransaction$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = purchaseInteractor$reconcileAfterPaywallTransaction$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        boolean tryLock = this.flowMutex.tryLock();
                        MutableStateFlow<PurchaseFlowState> mutableStateFlow = this._purchaseFlowState;
                        if (!tryLock) {
                            return mutableStateFlow.getValue();
                        }
                        mutableStateFlow.setValue(PurchaseFlowState.Purchasing.INSTANCE);
                        purchaseInteractor$reconcileAfterPaywallTransaction$1.label = 1;
                        obj = reconcile(purchaseInteractor$reconcileAfterPaywallTransaction$1);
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
                    PurchaseFlowState purchaseFlowState = (PurchaseFlowState) obj;
                    this._purchaseFlowState.setValue(purchaseFlowState);
                    return purchaseFlowState;
                }
            }
            if (i != 0) {
            }
            PurchaseFlowState purchaseFlowState2 = (PurchaseFlowState) obj;
            this._purchaseFlowState.setValue(purchaseFlowState2);
            return purchaseFlowState2;
        } finally {
            resetIfStrandedPurchasing();
            this.flowMutex.mo15605p(null);
        }
        purchaseInteractor$reconcileAfterPaywallTransaction$1 = new PurchaseInteractor$reconcileAfterPaywallTransaction$1(this, nv0Var);
        Object obj3 = purchaseInteractor$reconcileAfterPaywallTransaction$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = purchaseInteractor$reconcileAfterPaywallTransaction$1.label;
    }

    public final void refreshEntitlementIfStale() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.lastEntitlementRefreshAtMillis.get();
        long j2 = currentTimeMillis - j;
        if ((0 > j2 || j2 >= 60000) && this.subscriptionsClient.isConfigured() && this.lastEntitlementRefreshAtMillis.compareAndSet(j, currentTimeMillis)) {
            BuildersKt.m15240d(this.reconciliationScope, null, null, new PurchaseInteractor$refreshEntitlementIfStale$1(this, null), 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:14:0x00a6, B:15:0x00e6, B:21:0x003c, B:22:0x0095, B:24:0x009b, B:27:0x00a9, B:29:0x00b1, B:30:0x00b4, B:32:0x00b8, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:38:0x00df, B:39:0x00ed, B:40:0x00f2, B:41:0x0040, B:42:0x007b, B:44:0x0083, B:45:0x008a, B:52:0x0056, B:54:0x0063, B:55:0x0072), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:14:0x00a6, B:15:0x00e6, B:21:0x003c, B:22:0x0095, B:24:0x009b, B:27:0x00a9, B:29:0x00b1, B:30:0x00b4, B:32:0x00b8, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:38:0x00df, B:39:0x00ed, B:40:0x00f2, B:41:0x0040, B:42:0x007b, B:44:0x0083, B:45:0x008a, B:52:0x0056, B:54:0x0063, B:55:0x0072), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:14:0x00a6, B:15:0x00e6, B:21:0x003c, B:22:0x0095, B:24:0x009b, B:27:0x00a9, B:29:0x00b1, B:30:0x00b4, B:32:0x00b8, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:38:0x00df, B:39:0x00ed, B:40:0x00f2, B:41:0x0040, B:42:0x007b, B:44:0x0083, B:45:0x008a, B:52:0x0056, B:54:0x0063, B:55:0x0072), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002e, B:14:0x00a6, B:15:0x00e6, B:21:0x003c, B:22:0x0095, B:24:0x009b, B:27:0x00a9, B:29:0x00b1, B:30:0x00b4, B:32:0x00b8, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:38:0x00df, B:39:0x00ed, B:40:0x00f2, B:41:0x0040, B:42:0x007b, B:44:0x0083, B:45:0x008a, B:52:0x0056, B:54:0x0063, B:55:0x0072), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object restore(nv0<? super PurchaseFlowState> nv0Var) {
        PurchaseInteractor$restore$1 purchaseInteractor$restore$1;
        Object obj;
        int i;
        PurchaseFlowState fail;
        RestoreOutcome restoreOutcome;
        try {
            if (nv0Var instanceof PurchaseInteractor$restore$1) {
                purchaseInteractor$restore$1 = (PurchaseInteractor$restore$1) nv0Var;
                int i2 = purchaseInteractor$restore$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    purchaseInteractor$restore$1.label = i2 - Integer.MIN_VALUE;
                    obj = purchaseInteractor$restore$1.result;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = purchaseInteractor$restore$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        boolean tryLock = this.flowMutex.tryLock();
                        MutableStateFlow<PurchaseFlowState> mutableStateFlow = this._purchaseFlowState;
                        if (!tryLock) {
                            return mutableStateFlow.getValue();
                        }
                        mutableStateFlow.setValue(PurchaseFlowState.Purchasing.INSTANCE);
                        if (!this.subscriptionsClient.isConfigured()) {
                            fail = fail(PurchaseFailureReason.BILLING_UNAVAILABLE);
                            return fail;
                        }
                        purchaseInteractor$restore$1.label = 1;
                        obj = ensureSignedIn(purchaseInteractor$restore$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else if (i == 1) {
                        AbstractC3244b.m14748b(obj);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            AbstractC3244b.m14748b(obj);
                            fail = (PurchaseFlowState) obj;
                            this._purchaseFlowState.setValue(fail);
                            return fail;
                        }
                        AbstractC3244b.m14748b(obj);
                        restoreOutcome = (RestoreOutcome) obj;
                        if (restoreOutcome instanceof RestoreOutcome.Restored) {
                            if (Intrinsics.m14858c(restoreOutcome, RestoreOutcome.NothingToRestore.INSTANCE)) {
                                fail = PurchaseFlowState.NothingToRestore.INSTANCE;
                            } else if (restoreOutcome instanceof RestoreOutcome.Failed) {
                                fail = new PurchaseFlowState.Failed(PurchaseFailureReason.STORE_ERROR, ((RestoreOutcome.Failed) restoreOutcome).getMessage());
                            } else if (Intrinsics.m14858c(restoreOutcome, RestoreOutcome.NotSignedIn.INSTANCE)) {
                                fail = new PurchaseFlowState.Failed(PurchaseFailureReason.STORE_IDENTITY, null, 2, null);
                            } else {
                                if (!Intrinsics.m14858c(restoreOutcome, RestoreOutcome.NotConfigured.INSTANCE)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                fail = new PurchaseFlowState.Failed(PurchaseFailureReason.BILLING_UNAVAILABLE, null, 2, null);
                            }
                            this._purchaseFlowState.setValue(fail);
                            return fail;
                        }
                        purchaseInteractor$restore$1.L$0 = null;
                        purchaseInteractor$restore$1.label = 3;
                        obj = reconcile(purchaseInteractor$restore$1);
                    }
                    if (((Boolean) obj).booleanValue()) {
                        fail = fail(PurchaseFailureReason.STORE_IDENTITY);
                        return fail;
                    }
                    SubscriptionsClient subscriptionsClient = this.subscriptionsClient;
                    purchaseInteractor$restore$1.label = 2;
                    obj = subscriptionsClient.restore(purchaseInteractor$restore$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                    restoreOutcome = (RestoreOutcome) obj;
                    if (restoreOutcome instanceof RestoreOutcome.Restored) {
                    }
                }
            }
            if (i != 0) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } finally {
            resetIfStrandedPurchasing();
            this.flowMutex.mo15605p(null);
        }
        purchaseInteractor$restore$1 = new PurchaseInteractor$restore$1(this, nv0Var);
        obj = purchaseInteractor$restore$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = purchaseInteractor$restore$1.label;
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/payment/interactor/PurchaseInteractor$Companion;", "", "<init>", "()V", "ENTITLEMENT_GRACE_MS", "", "ENTITLEMENT_REFRESH_MIN_INTERVAL_MS", "FOREGROUND_PLAN_MAX_AGE_MS", "defaultReconciliationScope", "Lkotlinx/coroutines/CoroutineScope;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CoroutineScope defaultReconciliationScope() {
            return CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a).plus(new C1930x4366b75(CoroutineExceptionHandler.Key.f28577d)));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PurchaseInteractor(SubscriptionsClient subscriptionsClient, PaymentRepository paymentRepository, AuthenticatorRepository authenticatorRepository) {
        this(subscriptionsClient, paymentRepository, authenticatorRepository, INSTANCE.defaultReconciliationScope());
        subscriptionsClient.getClass();
        paymentRepository.getClass();
        authenticatorRepository.getClass();
    }
}

// ===== FILE: com/wispr/payment/interactor/PurchaseInteractor_Factory.java =====
package com.wispr.payment.interactor;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.SubscriptionsClient;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PurchaseInteractor_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 subscriptionsClientProvider;

    private PurchaseInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.subscriptionsClientProvider = xw4Var;
        this.paymentRepositoryProvider = xw4Var2;
        this.authenticatorRepositoryProvider = xw4Var3;
    }

    public static PurchaseInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new PurchaseInteractor_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static PurchaseInteractor newInstance(SubscriptionsClient subscriptionsClient, PaymentRepository paymentRepository, AuthenticatorRepository authenticatorRepository) {
        return new PurchaseInteractor(subscriptionsClient, paymentRepository, authenticatorRepository);
    }

    @Override // p000.yw4
    public PurchaseInteractor get() {
        return newInstance((SubscriptionsClient) this.subscriptionsClientProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/payment/interactor/ReconciliationPolicy$awaitBackendPaid$1.java =====
package com.wispr.payment.interactor;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.ReconciliationPolicy", m19201f = "PurchaseInteractor.kt", m19202l = {RCHTTPStatusCodes.BAD_REQUEST, 401}, m19203m = "awaitBackendPaid", m19204v = 2)
/* loaded from: classes2.dex */
public final class ReconciliationPolicy$awaitBackendPaid$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReconciliationPolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReconciliationPolicy$awaitBackendPaid$1(ReconciliationPolicy reconciliationPolicy, nv0<? super ReconciliationPolicy$awaitBackendPaid$1> nv0Var) {
        super(nv0Var);
        this.this$0 = reconciliationPolicy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitBackendPaid(null, 0, 0L, null, this);
    }
}

// ===== FILE: com/wispr/payment/interactor/ReconciliationPolicy$awaitBackendPaid$2.java =====
package com.wispr.payment.interactor;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.ReconciliationPolicy$awaitBackendPaid$2", m19201f = "PurchaseInteractor.kt", m19202l = {397}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class ReconciliationPolicy$awaitBackendPaid$2 extends SuspendLambda implements Function2<Long, nv0<? super Unit>, Object> {
    /* synthetic */ long J$0;
    int label;

    public ReconciliationPolicy$awaitBackendPaid$2(nv0<? super ReconciliationPolicy$awaitBackendPaid$2> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        ReconciliationPolicy$awaitBackendPaid$2 reconciliationPolicy$awaitBackendPaid$2 = new ReconciliationPolicy$awaitBackendPaid$2(nv0Var);
        reconciliationPolicy$awaitBackendPaid$2.J$0 = ((Number) obj).longValue();
        return reconciliationPolicy$awaitBackendPaid$2;
    }

    public final Object invoke(long j, nv0<? super Unit> nv0Var) {
        return ((ReconciliationPolicy$awaitBackendPaid$2) create(Long.valueOf(j), nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.J$0 = j;
            this.label = 1;
            if (DelayKt.m15300b(j, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), (nv0<? super Unit>) obj2);
    }
}

// ===== FILE: com/wispr/payment/interactor/ReconciliationPolicy$awaitBackendPaidLate$1.java =====
package com.wispr.payment.interactor;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.interactor.ReconciliationPolicy", m19201f = "PurchaseInteractor.kt", m19202l = {437, 439}, m19203m = "awaitBackendPaidLate", m19204v = 2)
/* loaded from: classes2.dex */
public final class ReconciliationPolicy$awaitBackendPaidLate$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReconciliationPolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReconciliationPolicy$awaitBackendPaidLate$1(ReconciliationPolicy reconciliationPolicy, nv0<? super ReconciliationPolicy$awaitBackendPaidLate$1> nv0Var) {
        super(nv0Var);
        this.this$0 = reconciliationPolicy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitBackendPaidLate(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/payment/interactor/ReconciliationPolicy$awaitBackendPaidLate$2.java =====
package com.wispr.payment.interactor;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.interactor.ReconciliationPolicy$awaitBackendPaidLate$2", m19201f = "PurchaseInteractor.kt", m19202l = {433}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class ReconciliationPolicy$awaitBackendPaidLate$2 extends SuspendLambda implements Function2<Long, nv0<? super Unit>, Object> {
    /* synthetic */ long J$0;
    int label;

    public ReconciliationPolicy$awaitBackendPaidLate$2(nv0<? super ReconciliationPolicy$awaitBackendPaidLate$2> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        ReconciliationPolicy$awaitBackendPaidLate$2 reconciliationPolicy$awaitBackendPaidLate$2 = new ReconciliationPolicy$awaitBackendPaidLate$2(nv0Var);
        reconciliationPolicy$awaitBackendPaidLate$2.J$0 = ((Number) obj).longValue();
        return reconciliationPolicy$awaitBackendPaidLate$2;
    }

    public final Object invoke(long j, nv0<? super Unit> nv0Var) {
        return ((ReconciliationPolicy$awaitBackendPaidLate$2) create(Long.valueOf(j), nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.J$0 = j;
            this.label = 1;
            if (DelayKt.m15300b(j, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), (nv0<? super Unit>) obj2);
    }
}

// ===== FILE: com/wispr/payment/interactor/ReconciliationPolicy.java =====
package com.wispr.payment.interactor;

import com.wispr.extension.SubscriptionDetailExtensionKt;
import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.Plan;
import com.wispr.payment.subscription.StoreEntitlement;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.np4;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJj\u0010\u0013\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2$\b\u0002\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019Jv\u0010\u001e\u001a\u00020\u00062\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2$\b\u0002\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'¨\u0006*"}, m14736d2 = {"Lcom/wispr/payment/interactor/ReconciliationPolicy;", "", "<init>", "()V", "Lcom/wispr/payment/model/SubscriptionDetails;", "details", "", "isBackendPaid", "(Lcom/wispr/payment/model/SubscriptionDetails;)Z", "Lkotlin/Function1;", "Lnv0;", "fetchDetails", "", "attempts", "", "delayMs", "Lkotlin/Function2;", "", "sleep", "awaitBackendPaid", "(Lkotlin/jvm/functions/Function1;IJLkotlin/jvm/functions/Function2;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/subscription/StoreEntitlement;", "before", "after", "hasEntitlementShifted", "(Lcom/wispr/payment/subscription/StoreEntitlement;Lcom/wispr/payment/subscription/StoreEntitlement;)Z", "", "delays", "Lkotlin/Function0;", "isActive", "awaitBackendPaidLate", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lnv0;)Ljava/lang/Object;", "MAX_ATTEMPTS", "I", "POLL_DELAY_MS", "J", "LATE_POLL_DELAYS_MS", "Ljava/util/List;", "getLATE_POLL_DELAYS_MS", "()Ljava/util/List;", "PLAY_MANAGEMENT_POLL_DELAYS_MS", "getPLAY_MANAGEMENT_POLL_DELAYS_MS", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ReconciliationPolicy {
    public static final int MAX_ATTEMPTS = 5;
    public static final long POLL_DELAY_MS = 2000;
    public static final ReconciliationPolicy INSTANCE = new ReconciliationPolicy();
    private static final List<Long> LATE_POLL_DELAYS_MS = C3246b.m14801j(30000L, 60000L, 120000L, 240000L);
    private static final List<Long> PLAY_MANAGEMENT_POLL_DELAYS_MS = C3246b.m14801j(0L, 5000L, 15000L, 30000L, 60000L);

    private ReconciliationPolicy() {
    }

    public static /* synthetic */ Object awaitBackendPaid$default(ReconciliationPolicy reconciliationPolicy, Function1 function1, int i, long j, Function2 function2, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = 2000;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            function2 = new ReconciliationPolicy$awaitBackendPaid$2(null);
        }
        return reconciliationPolicy.awaitBackendPaid(function1, i3, j2, function2, nv0Var);
    }

    public static /* synthetic */ Object awaitBackendPaidLate$default(ReconciliationPolicy reconciliationPolicy, Function1 function1, List list, Function2 function2, Function0 function0, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            list = LATE_POLL_DELAYS_MS;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            function2 = new ReconciliationPolicy$awaitBackendPaidLate$2(null);
        }
        Function2 function22 = function2;
        if ((i & 8) != 0) {
            function0 = new np4(12);
        }
        return reconciliationPolicy.awaitBackendPaidLate(function1, list2, function22, function0, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean awaitBackendPaidLate$lambda$0() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00aa -> B:11:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b5 -> B:12:0x00ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitBackendPaid(Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function1, int i, long j, Function2<? super Long, ? super nv0<? super Unit>, ? extends Object> function2, nv0<? super Boolean> nv0Var) {
        ReconciliationPolicy$awaitBackendPaid$1 reconciliationPolicy$awaitBackendPaid$1;
        int i2;
        int i3;
        Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function12;
        int i4;
        int i5;
        Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function13;
        Function2<? super Long, ? super nv0<? super Unit>, ? extends Object> function22;
        ReconciliationPolicy reconciliationPolicy;
        if (nv0Var instanceof ReconciliationPolicy$awaitBackendPaid$1) {
            reconciliationPolicy$awaitBackendPaid$1 = (ReconciliationPolicy$awaitBackendPaid$1) nv0Var;
            int i6 = reconciliationPolicy$awaitBackendPaid$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                reconciliationPolicy$awaitBackendPaid$1.label = i6 - Integer.MIN_VALUE;
                Object obj = reconciliationPolicy$awaitBackendPaid$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i2 = reconciliationPolicy$awaitBackendPaid$1.label;
                if (i2 != 0) {
                    AbstractC3244b.m14748b(obj);
                    i3 = 0;
                    function12 = function1;
                    if (i3 >= i) {
                    }
                } else if (i2 == 1) {
                    i3 = reconciliationPolicy$awaitBackendPaid$1.I$2;
                    i5 = reconciliationPolicy$awaitBackendPaid$1.I$1;
                    j = reconciliationPolicy$awaitBackendPaid$1.J$0;
                    i4 = reconciliationPolicy$awaitBackendPaid$1.I$0;
                    reconciliationPolicy = (ReconciliationPolicy) reconciliationPolicy$awaitBackendPaid$1.L$2;
                    function22 = (Function2) reconciliationPolicy$awaitBackendPaid$1.L$1;
                    function13 = (Function1) reconciliationPolicy$awaitBackendPaid$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    if (reconciliationPolicy.isBackendPaid((SubscriptionDetails) obj)) {
                    }
                } else {
                    if (i2 != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i7 = reconciliationPolicy$awaitBackendPaid$1.I$1;
                    long j2 = reconciliationPolicy$awaitBackendPaid$1.J$0;
                    int i8 = reconciliationPolicy$awaitBackendPaid$1.I$0;
                    function2 = (Function2) reconciliationPolicy$awaitBackendPaid$1.L$1;
                    Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function14 = (Function1) reconciliationPolicy$awaitBackendPaid$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    function12 = function14;
                    long j3 = j2;
                    i5 = i7;
                    ReconciliationPolicy$awaitBackendPaid$1 reconciliationPolicy$awaitBackendPaid$12 = reconciliationPolicy$awaitBackendPaid$1;
                    long j4 = j3;
                    long j5 = j4;
                    reconciliationPolicy$awaitBackendPaid$1 = reconciliationPolicy$awaitBackendPaid$12;
                    i3 = i5 + 1;
                    i = i8;
                    j = j5;
                    if (i3 >= i) {
                        reconciliationPolicy = INSTANCE;
                        reconciliationPolicy$awaitBackendPaid$1.L$0 = function12;
                        reconciliationPolicy$awaitBackendPaid$1.L$1 = function2;
                        reconciliationPolicy$awaitBackendPaid$1.L$2 = reconciliationPolicy;
                        reconciliationPolicy$awaitBackendPaid$1.I$0 = i;
                        reconciliationPolicy$awaitBackendPaid$1.J$0 = j;
                        reconciliationPolicy$awaitBackendPaid$1.I$1 = i3;
                        reconciliationPolicy$awaitBackendPaid$1.I$2 = i3;
                        reconciliationPolicy$awaitBackendPaid$1.label = 1;
                        Object invoke = function12.invoke(reconciliationPolicy$awaitBackendPaid$1);
                        if (invoke != coroutineSingletons) {
                            function13 = function12;
                            obj = invoke;
                            function22 = function2;
                            i4 = i;
                            i5 = i3;
                            if (reconciliationPolicy.isBackendPaid((SubscriptionDetails) obj)) {
                                return Boolean.TRUE;
                            }
                            if (i3 < i4 - 1) {
                                Long l = new Long(j);
                                reconciliationPolicy$awaitBackendPaid$1.L$0 = function13;
                                reconciliationPolicy$awaitBackendPaid$1.L$1 = function22;
                                reconciliationPolicy$awaitBackendPaid$1.L$2 = null;
                                reconciliationPolicy$awaitBackendPaid$1.I$0 = i4;
                                reconciliationPolicy$awaitBackendPaid$1.J$0 = j;
                                reconciliationPolicy$awaitBackendPaid$1.I$1 = i5;
                                reconciliationPolicy$awaitBackendPaid$1.I$2 = i3;
                                reconciliationPolicy$awaitBackendPaid$1.label = 2;
                                if (function22.invoke(l, reconciliationPolicy$awaitBackendPaid$1) != coroutineSingletons) {
                                    i7 = i5;
                                    j2 = j;
                                    i8 = i4;
                                    function2 = function22;
                                    function14 = function13;
                                    function12 = function14;
                                    long j32 = j2;
                                    i5 = i7;
                                    ReconciliationPolicy$awaitBackendPaid$1 reconciliationPolicy$awaitBackendPaid$122 = reconciliationPolicy$awaitBackendPaid$1;
                                    long j42 = j32;
                                    long j52 = j42;
                                    reconciliationPolicy$awaitBackendPaid$1 = reconciliationPolicy$awaitBackendPaid$122;
                                    i3 = i5 + 1;
                                    i = i8;
                                    j = j52;
                                    if (i3 >= i) {
                                        return Boolean.FALSE;
                                    }
                                }
                            } else {
                                reconciliationPolicy$awaitBackendPaid$122 = reconciliationPolicy$awaitBackendPaid$1;
                                function12 = function13;
                                j42 = j;
                                i8 = i4;
                                function2 = function22;
                                long j522 = j42;
                                reconciliationPolicy$awaitBackendPaid$1 = reconciliationPolicy$awaitBackendPaid$122;
                                i3 = i5 + 1;
                                i = i8;
                                j = j522;
                                if (i3 >= i) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                }
            }
        }
        reconciliationPolicy$awaitBackendPaid$1 = new ReconciliationPolicy$awaitBackendPaid$1(this, nv0Var);
        Object obj2 = reconciliationPolicy$awaitBackendPaid$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = reconciliationPolicy$awaitBackendPaid$1.label;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c5 -> B:11:0x00c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitBackendPaidLate(Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function1, List<Long> list, Function2<? super Long, ? super nv0<? super Unit>, ? extends Object> function2, Function0<Boolean> function0, nv0<? super Boolean> nv0Var) {
        ReconciliationPolicy$awaitBackendPaidLate$1 reconciliationPolicy$awaitBackendPaidLate$1;
        int i;
        Iterator<Long> it;
        Iterator<Long> it2;
        long j;
        Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function12;
        Function2<? super Long, ? super nv0<? super Unit>, ? extends Object> function22;
        if (nv0Var instanceof ReconciliationPolicy$awaitBackendPaidLate$1) {
            reconciliationPolicy$awaitBackendPaidLate$1 = (ReconciliationPolicy$awaitBackendPaidLate$1) nv0Var;
            int i2 = reconciliationPolicy$awaitBackendPaidLate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reconciliationPolicy$awaitBackendPaidLate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = reconciliationPolicy$awaitBackendPaidLate$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = reconciliationPolicy$awaitBackendPaidLate$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    it = list.iterator();
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ReconciliationPolicy reconciliationPolicy = (ReconciliationPolicy) reconciliationPolicy$awaitBackendPaidLate$1.L$5;
                        it = (Iterator) reconciliationPolicy$awaitBackendPaidLate$1.L$4;
                        Function0<Boolean> function02 = (Function0) reconciliationPolicy$awaitBackendPaidLate$1.L$3;
                        Function2<? super Long, ? super nv0<? super Unit>, ? extends Object> function23 = (Function2) reconciliationPolicy$awaitBackendPaidLate$1.L$2;
                        Function1<? super nv0<? super SubscriptionDetails>, ? extends Object> function13 = (Function1) reconciliationPolicy$awaitBackendPaidLate$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        function0 = function02;
                        function2 = function23;
                        if (!reconciliationPolicy.isBackendPaid((SubscriptionDetails) obj)) {
                            return Boolean.TRUE;
                        }
                        function1 = function13;
                        if (it.hasNext()) {
                            return Boolean.FALSE;
                        }
                        long longValue = it.next().longValue();
                        Long l = new Long(longValue);
                        reconciliationPolicy$awaitBackendPaidLate$1.L$0 = function1;
                        reconciliationPolicy$awaitBackendPaidLate$1.L$1 = null;
                        reconciliationPolicy$awaitBackendPaidLate$1.L$2 = function2;
                        reconciliationPolicy$awaitBackendPaidLate$1.L$3 = function0;
                        reconciliationPolicy$awaitBackendPaidLate$1.L$4 = it;
                        reconciliationPolicy$awaitBackendPaidLate$1.L$5 = null;
                        reconciliationPolicy$awaitBackendPaidLate$1.J$0 = longValue;
                        reconciliationPolicy$awaitBackendPaidLate$1.label = 1;
                        if (function2.invoke(l, reconciliationPolicy$awaitBackendPaidLate$1) != coroutineSingletons) {
                            function22 = function2;
                            it2 = it;
                            function12 = function1;
                            j = longValue;
                            if (((Boolean) function0.invoke()).booleanValue()) {
                                return Boolean.FALSE;
                            }
                            reconciliationPolicy$awaitBackendPaidLate$1.L$0 = function12;
                            reconciliationPolicy$awaitBackendPaidLate$1.L$1 = null;
                            reconciliationPolicy$awaitBackendPaidLate$1.L$2 = function22;
                            reconciliationPolicy$awaitBackendPaidLate$1.L$3 = function0;
                            reconciliationPolicy$awaitBackendPaidLate$1.L$4 = it2;
                            reconciliationPolicy$awaitBackendPaidLate$1.L$5 = this;
                            reconciliationPolicy$awaitBackendPaidLate$1.J$0 = j;
                            reconciliationPolicy$awaitBackendPaidLate$1.label = 2;
                            obj = function12.invoke(reconciliationPolicy$awaitBackendPaidLate$1);
                            if (obj != coroutineSingletons) {
                                reconciliationPolicy = this;
                                it = it2;
                                function2 = function22;
                                function13 = function12;
                                if (!reconciliationPolicy.isBackendPaid((SubscriptionDetails) obj)) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    j = reconciliationPolicy$awaitBackendPaidLate$1.J$0;
                    it2 = (Iterator) reconciliationPolicy$awaitBackendPaidLate$1.L$4;
                    function0 = (Function0) reconciliationPolicy$awaitBackendPaidLate$1.L$3;
                    function22 = (Function2) reconciliationPolicy$awaitBackendPaidLate$1.L$2;
                    function12 = (Function1) reconciliationPolicy$awaitBackendPaidLate$1.L$0;
                    AbstractC3244b.m14748b(obj);
                    if (((Boolean) function0.invoke()).booleanValue()) {
                    }
                }
            }
        }
        reconciliationPolicy$awaitBackendPaidLate$1 = new ReconciliationPolicy$awaitBackendPaidLate$1(this, nv0Var);
        Object obj2 = reconciliationPolicy$awaitBackendPaidLate$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = reconciliationPolicy$awaitBackendPaidLate$1.label;
        if (i != 0) {
        }
    }

    public final List<Long> getLATE_POLL_DELAYS_MS() {
        return LATE_POLL_DELAYS_MS;
    }

    public final List<Long> getPLAY_MANAGEMENT_POLL_DELAYS_MS() {
        return PLAY_MANAGEMENT_POLL_DELAYS_MS;
    }

    public final boolean hasEntitlementShifted(StoreEntitlement before, StoreEntitlement after) {
        after.getClass();
        return (before != null && before.isProActive() == after.isProActive() && before.getWillRenew() == after.getWillRenew() && Intrinsics.m14858c(before.getProductId(), after.getProductId()) && Intrinsics.m14858c(before.getProductPlanIdentifier(), after.getProductPlanIdentifier())) ? false : true;
    }

    public final boolean isBackendPaid(SubscriptionDetails details) {
        Plan plan;
        if (details == null || (plan = SubscriptionDetailExtensionKt.toPlan(details)) == Plan.Basic || plan == Plan.Unknown) {
            return false;
        }
        return SubscriptionDetailExtensionKt.hasActiveStatus(details);
    }
}
