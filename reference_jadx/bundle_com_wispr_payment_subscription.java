
// ===== FILE: com/wispr/payment/subscription/BillingInitPolicy.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, m14736d2 = {"Lcom/wispr/payment/subscription/BillingInitPolicy;", "", "<init>", "()V", "shouldInitialize", "", "monetizationEnabled", "deferEnabled", "appStarted", "flowServiceRunning", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BillingInitPolicy {
    public static final BillingInitPolicy INSTANCE = new BillingInitPolicy();

    private BillingInitPolicy() {
    }

    public final boolean shouldInitialize(boolean monetizationEnabled, boolean deferEnabled, boolean appStarted, boolean flowServiceRunning) {
        if (monetizationEnabled) {
            return !deferEnabled || appStarted || flowServiceRunning;
        }
        return false;
    }
}

// ===== FILE: com/wispr/payment/subscription/C1937x8fe7188b.java =====
package com.wispr.payment.subscription;

import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/payment/subscription/RevenueCatSubscriptionsClient$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1937x8fe7188b extends AbstractC3249a implements CoroutineExceptionHandler {
    public C1937x8fe7188b(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge("RevenueCatSubscriptionsClient", "Uncaught exception in RevenueCatSubscriptionsClient scope", exception);
    }
}

// ===== FILE: com/wispr/payment/subscription/OfferingsResult.java =====
package com.wispr.payment.subscription;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/subscription/OfferingsResult;", "", "Loaded", "Failed", "Lcom/wispr/payment/subscription/OfferingsResult$Failed;", "Lcom/wispr/payment/subscription/OfferingsResult$Loaded;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface OfferingsResult {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/payment/subscription/OfferingsResult$Failed;", "Lcom/wispr/payment/subscription/OfferingsResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements OfferingsResult {
        private final String message;

        public Failed(String str) {
            str.getClass();
            this.message = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.message;
            }
            return failed.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failed copy(String message) {
            message.getClass();
            return new Failed(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.m14858c(this.message, ((Failed) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Failed(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/payment/subscription/OfferingsResult$Loaded;", "Lcom/wispr/payment/subscription/OfferingsResult;", "offeringId", "", "packages", "", "Lcom/wispr/payment/subscription/SubscriptionPackage;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getOfferingId", "()Ljava/lang/String;", "getPackages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loaded implements OfferingsResult {
        private final String offeringId;
        private final List<SubscriptionPackage> packages;

        public Loaded(String str, List<SubscriptionPackage> list) {
            str.getClass();
            list.getClass();
            this.offeringId = str;
            this.packages = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Loaded copy$default(Loaded loaded, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loaded.offeringId;
            }
            if ((i & 2) != 0) {
                list = loaded.packages;
            }
            return loaded.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOfferingId() {
            return this.offeringId;
        }

        public final List<SubscriptionPackage> component2() {
            return this.packages;
        }

        public final Loaded copy(String offeringId, List<SubscriptionPackage> packages) {
            offeringId.getClass();
            packages.getClass();
            return new Loaded(offeringId, packages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loaded)) {
                return false;
            }
            Loaded loaded = (Loaded) other;
            return Intrinsics.m14858c(this.offeringId, loaded.offeringId) && Intrinsics.m14858c(this.packages, loaded.packages);
        }

        public final String getOfferingId() {
            return this.offeringId;
        }

        public final List<SubscriptionPackage> getPackages() {
            return this.packages;
        }

        public int hashCode() {
            return this.packages.hashCode() + (this.offeringId.hashCode() * 31);
        }

        public String toString() {
            return "Loaded(offeringId=" + this.offeringId + ", packages=" + this.packages + ")";
        }
    }
}

// ===== FILE: com/wispr/payment/subscription/PurchaseOutcome.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome;", "", "Success", "Cancelled", "Failed", "NotSignedIn", "NotConfigured", "Lcom/wispr/payment/subscription/PurchaseOutcome$Cancelled;", "Lcom/wispr/payment/subscription/PurchaseOutcome$Failed;", "Lcom/wispr/payment/subscription/PurchaseOutcome$NotConfigured;", "Lcom/wispr/payment/subscription/PurchaseOutcome$NotSignedIn;", "Lcom/wispr/payment/subscription/PurchaseOutcome$Success;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface PurchaseOutcome {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome$Cancelled;", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Cancelled implements PurchaseOutcome {
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Cancelled);
        }

        public int hashCode() {
            return -1920299069;
        }

        public String toString() {
            return "Cancelled";
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome$Failed;", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements PurchaseOutcome {
        private final String message;

        public Failed(String str) {
            str.getClass();
            this.message = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.message;
            }
            return failed.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failed copy(String message) {
            message.getClass();
            return new Failed(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.m14858c(this.message, ((Failed) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Failed(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome$NotConfigured;", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotConfigured implements PurchaseOutcome {
        public static final NotConfigured INSTANCE = new NotConfigured();

        private NotConfigured() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotConfigured);
        }

        public int hashCode() {
            return -1507118365;
        }

        public String toString() {
            return "NotConfigured";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome$NotSignedIn;", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotSignedIn implements PurchaseOutcome {
        public static final NotSignedIn INSTANCE = new NotSignedIn();

        private NotSignedIn() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotSignedIn);
        }

        public int hashCode() {
            return -575520954;
        }

        public String toString() {
            return "NotSignedIn";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/subscription/PurchaseOutcome$Success;", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "<init>", "(Lcom/wispr/payment/subscription/StoreEntitlement;)V", "getEntitlement", "()Lcom/wispr/payment/subscription/StoreEntitlement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Success implements PurchaseOutcome {
        private final StoreEntitlement entitlement;

        public Success(StoreEntitlement storeEntitlement) {
            storeEntitlement.getClass();
            this.entitlement = storeEntitlement;
        }

        public static /* synthetic */ Success copy$default(Success success, StoreEntitlement storeEntitlement, int i, Object obj) {
            if ((i & 1) != 0) {
                storeEntitlement = success.entitlement;
            }
            return success.copy(storeEntitlement);
        }

        /* renamed from: component1, reason: from getter */
        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        public final Success copy(StoreEntitlement entitlement) {
            entitlement.getClass();
            return new Success(entitlement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m14858c(this.entitlement, ((Success) other).entitlement);
        }

        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        public int hashCode() {
            return this.entitlement.hashCode();
        }

        public String toString() {
            return "Success(entitlement=" + this.entitlement + ")";
        }
    }
}

// ===== FILE: com/wispr/payment/subscription/RestoreOutcome.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome;", "", "Restored", "NothingToRestore", "Failed", "NotSignedIn", "NotConfigured", "Lcom/wispr/payment/subscription/RestoreOutcome$Failed;", "Lcom/wispr/payment/subscription/RestoreOutcome$NotConfigured;", "Lcom/wispr/payment/subscription/RestoreOutcome$NotSignedIn;", "Lcom/wispr/payment/subscription/RestoreOutcome$NothingToRestore;", "Lcom/wispr/payment/subscription/RestoreOutcome$Restored;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface RestoreOutcome {

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome$Failed;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements RestoreOutcome {
        private final String message;

        public Failed(String str) {
            str.getClass();
            this.message = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.message;
            }
            return failed.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failed copy(String message) {
            message.getClass();
            return new Failed(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.m14858c(this.message, ((Failed) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return db0.m9160j("Failed(message=", this.message, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome$NotConfigured;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotConfigured implements RestoreOutcome {
        public static final NotConfigured INSTANCE = new NotConfigured();

        private NotConfigured() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotConfigured);
        }

        public int hashCode() {
            return 2069520952;
        }

        public String toString() {
            return "NotConfigured";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome$NotSignedIn;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotSignedIn implements RestoreOutcome {
        public static final NotSignedIn INSTANCE = new NotSignedIn();

        private NotSignedIn() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotSignedIn);
        }

        public int hashCode() {
            return 438255579;
        }

        public String toString() {
            return "NotSignedIn";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome$NothingToRestore;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NothingToRestore implements RestoreOutcome {
        public static final NothingToRestore INSTANCE = new NothingToRestore();

        private NothingToRestore() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NothingToRestore);
        }

        public int hashCode() {
            return -1095973857;
        }

        public String toString() {
            return "NothingToRestore";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/payment/subscription/RestoreOutcome$Restored;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "<init>", "(Lcom/wispr/payment/subscription/StoreEntitlement;)V", "getEntitlement", "()Lcom/wispr/payment/subscription/StoreEntitlement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Restored implements RestoreOutcome {
        private final StoreEntitlement entitlement;

        public Restored(StoreEntitlement storeEntitlement) {
            storeEntitlement.getClass();
            this.entitlement = storeEntitlement;
        }

        public static /* synthetic */ Restored copy$default(Restored restored, StoreEntitlement storeEntitlement, int i, Object obj) {
            if ((i & 1) != 0) {
                storeEntitlement = restored.entitlement;
            }
            return restored.copy(storeEntitlement);
        }

        /* renamed from: component1, reason: from getter */
        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        public final Restored copy(StoreEntitlement entitlement) {
            entitlement.getClass();
            return new Restored(entitlement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Restored) && Intrinsics.m14858c(this.entitlement, ((Restored) other).entitlement);
        }

        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        public int hashCode() {
            return this.entitlement.hashCode();
        }

        public String toString() {
            return "Restored(entitlement=" + this.entitlement + ")";
        }
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$findPackage$1.java =====
package com.wispr.payment.subscription;

import com.revenuecat.purchases.p006ui.revenuecatui.components.WorkflowTransitionState;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {WorkflowTransitionState.SLIDE_DURATION_MS}, m19203m = "findPackage", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$findPackage$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$findPackage$1(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$findPackage$1> nv0Var) {
        super(nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object findPackage;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        findPackage = this.this$0.findPackage(null, null, this);
        return findPackage;
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$getOfferings$1.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {194}, m19203m = "getOfferings", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$getOfferings$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$getOfferings$1(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$getOfferings$1> nv0Var) {
        super(nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getOfferings(null, this);
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$getStoreOffering$1.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {209, 212}, m19203m = "getStoreOffering", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$getStoreOffering$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$getStoreOffering$1(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$getStoreOffering$1> nv0Var) {
        super(nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getStoreOffering(null, this);
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.java =====
package com.wispr.payment.subscription;

import com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$1$1", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {128}, m19203m = "emit", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RevenueCatSubscriptionsClient$observeAuthState$1.C19381<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1(RevenueCatSubscriptionsClient$observeAuthState$1.C19381<? super T> c19381, nv0<? super RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1> nv0Var) {
        super(nv0Var);
        this.this$0 = c19381;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InterfaceC3808vu) null, (nv0<? super Unit>) this);
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$observeAuthState$1.java =====
package com.wispr.payment.subscription;

import com.wispr.auth.AuthenticatorRepository;
import java.util.Locale;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import p000.InterfaceC3808vu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$1", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {120}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$observeAuthState$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$observeAuthState$1(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$observeAuthState$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new RevenueCatSubscriptionsClient$observeAuthState$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((RevenueCatSubscriptionsClient$observeAuthState$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            StateFlow<InterfaceC3808vu> m5132g0 = authenticatorRepository.m5132g0();
            C19381 c19381 = new C19381(this.this$0);
            this.label = 1;
            if (m5132g0.collect(c19381, this) == coroutineSingletons) {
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
    /* renamed from: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$1$1 */
    public static final class C19381<T> implements FlowCollector {
        final /* synthetic */ RevenueCatSubscriptionsClient this$0;

        public C19381(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient) {
            this.this$0 = revenueCatSubscriptionsClient;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
            RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1 revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1;
            int i;
            AuthenticatorRepository authenticatorRepository;
            String str;
            String str2;
            String str3;
            if (nv0Var instanceof RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1) {
                revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1 = (RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1) nv0Var;
                int i2 = revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                            authenticatorRepository = this.this$0.authenticatorRepository;
                            String m5142q0 = authenticatorRepository.m5142q0();
                            if (m5142q0 != null) {
                                str = m5142q0.toLowerCase(Locale.ROOT);
                                str.getClass();
                            } else {
                                str = null;
                            }
                            if (str != null && !StringsKt.m15169N(str)) {
                                str2 = this.this$0.signedInUserId;
                                if (!Intrinsics.m14858c(str, str2)) {
                                    str3 = this.this$0.signedInUserId;
                                    if (str3 != null) {
                                        this.this$0.clearLocalIdentity();
                                    }
                                    RevenueCatSubscriptionsClient revenueCatSubscriptionsClient = this.this$0;
                                    revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.L$0 = null;
                                    revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.L$1 = null;
                                    revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.label = 1;
                                    if (revenueCatSubscriptionsClient.signIn(str, revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                }
                            }
                        } else if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                            this.this$0.clearLocalIdentity();
                        } else if (!Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.c.f40695a)) {
                            ra0.m18540d();
                            return null;
                        }
                        return Unit.f27308a;
                    }
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
            }
            revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1 = new RevenueCatSubscriptionsClient$observeAuthState$1$1$emit$1(this, nv0Var);
            Object obj2 = revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = revenueCatSubscriptionsClient$observeAuthState$1$1$emit$1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
            return emit((InterfaceC3808vu) obj, (nv0<? super Unit>) nv0Var);
        }
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$observeAuthState$2.java =====
package com.wispr.payment.subscription;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.wispr.auth.AuthenticatorRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$2", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {ModuleDescriptor.MODULE_VERSION}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$observeAuthState$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$observeAuthState$2(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$observeAuthState$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new RevenueCatSubscriptionsClient$observeAuthState$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((RevenueCatSubscriptionsClient$observeAuthState$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            SharedFlow<Unit> m5136k0 = authenticatorRepository.m5136k0();
            final RevenueCatSubscriptionsClient revenueCatSubscriptionsClient = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$observeAuthState$2.1
                public final Object emit(Unit unit, nv0<? super Unit> nv0Var) {
                    RevenueCatSubscriptionsClient.this.signOut();
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Unit) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m5136k0.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$purchase$2.java =====
package com.wispr.payment.subscription;

import android.app.Activity;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PurchaseParams;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.interfaces.PurchaseCallback;
import com.revenuecat.purchases.models.StoreTransaction;
import com.wispr.payment.subscription.PurchaseOutcome;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import p000.ms2;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient$purchase$2", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {267, 380}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$purchase$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PurchaseOutcome>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $offeringId;
    final /* synthetic */ String $packageId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$purchase$2(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, String str, String str2, Activity activity, nv0<? super RevenueCatSubscriptionsClient$purchase$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
        this.$offeringId = str;
        this.$packageId = str2;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new RevenueCatSubscriptionsClient$purchase$2(this.this$0, this.$offeringId, this.$packageId, this.$activity, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super PurchaseOutcome> nv0Var) {
        return ((RevenueCatSubscriptionsClient$purchase$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r6 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean identityReady;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!this.this$0.isConfigured()) {
                return PurchaseOutcome.NotConfigured.INSTANCE;
            }
            identityReady = this.this$0.identityReady();
            if (!identityReady) {
                return PurchaseOutcome.NotSignedIn.INSTANCE;
            }
            RevenueCatSubscriptionsClient revenueCatSubscriptionsClient = this.this$0;
            String str = this.$offeringId;
            String str2 = this.$packageId;
            this.label = 1;
            obj = revenueCatSubscriptionsClient.findPackage(str, str2, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            AbstractC3244b.m14748b(obj);
        }
        Package r6 = (Package) obj;
        if (r6 == null) {
            return new PurchaseOutcome.Failed(sx2.m19184p("Package ", this.$packageId, " not found in offering ", this.$offeringId));
        }
        Activity activity = this.$activity;
        final RevenueCatSubscriptionsClient revenueCatSubscriptionsClient2 = this.this$0;
        this.L$0 = r6;
        this.L$1 = activity;
        this.L$2 = revenueCatSubscriptionsClient2;
        this.label = 2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(this));
        cancellableContinuationImpl.m15266s();
        Purchases.INSTANCE.getSharedInstance().purchase(new PurchaseParams.Builder(activity, r6).build(), new PurchaseCallback() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$purchase$2$1$1
            @Override // com.revenuecat.purchases.interfaces.PurchaseCallback
            public void onCompleted(StoreTransaction storeTransaction, CustomerInfo customerInfo) {
                StoreEntitlement publishIfCurrent;
                storeTransaction.getClass();
                customerInfo.getClass();
                publishIfCurrent = RevenueCatSubscriptionsClient.this.publishIfCurrent(customerInfo);
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, publishIfCurrent != null ? new PurchaseOutcome.Success(publishIfCurrent) : PurchaseOutcome.NotSignedIn.INSTANCE);
            }

            @Override // com.revenuecat.purchases.interfaces.PurchaseErrorCallback
            public void onError(PurchasesError error, boolean userCancelled) {
                error.getClass();
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, userCancelled ? PurchaseOutcome.Cancelled.INSTANCE : new PurchaseOutcome.Failed(error.getMessage()));
            }
        });
        Object m15265r = cancellableContinuationImpl.m15265r();
        return m15265r == coroutineSingletons ? coroutineSingletons : m15265r;
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient$refreshEntitlement$2.java =====
package com.wispr.payment.subscription;

import com.revenuecat.purchases.CacheFetchPolicy;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.ms2;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/subscription/StoreEntitlement;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.payment.subscription.RevenueCatSubscriptionsClient$refreshEntitlement$2", m19201f = "RevenueCatSubscriptionsClient.kt", m19202l = {380}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient$refreshEntitlement$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super StoreEntitlement>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RevenueCatSubscriptionsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevenueCatSubscriptionsClient$refreshEntitlement$2(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, nv0<? super RevenueCatSubscriptionsClient$refreshEntitlement$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = revenueCatSubscriptionsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new RevenueCatSubscriptionsClient$refreshEntitlement$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super StoreEntitlement> nv0Var) {
        return ((RevenueCatSubscriptionsClient$refreshEntitlement$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            return obj;
        }
        AbstractC3244b.m14748b(obj);
        final RevenueCatSubscriptionsClient revenueCatSubscriptionsClient = this.this$0;
        this.L$0 = revenueCatSubscriptionsClient;
        this.label = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(this));
        cancellableContinuationImpl.m15266s();
        Purchases.INSTANCE.getSharedInstance().getCustomerInfo(CacheFetchPolicy.FETCH_CURRENT, new ReceiveCustomerInfoCallback() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$refreshEntitlement$2$1$1
            @Override // com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback
            public void onError(PurchasesError error) {
                error.getClass();
                FlowLoggerKt.loge$default("RevenueCatSubscriptionsClient", db0.m9159i("RevenueCat CustomerInfo refresh failed: ", error.getMessage()), (Throwable) null, 4, (Object) null);
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, null);
            }

            @Override // com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback
            public void onReceived(CustomerInfo customerInfo) {
                StoreEntitlement publishIfCurrent;
                customerInfo.getClass();
                RevenueCatSubscriptionsClient revenueCatSubscriptionsClient2 = RevenueCatSubscriptionsClient.this;
                CancellableContinuation<StoreEntitlement> cancellableContinuation = cancellableContinuationImpl;
                publishIfCurrent = revenueCatSubscriptionsClient2.publishIfCurrent(customerInfo);
                revenueCatSubscriptionsClient2.resumeIfActive(cancellableContinuation, publishIfCurrent);
            }
        });
        Object m15265r = cancellableContinuationImpl.m15265r();
        return m15265r == coroutineSingletons ? coroutineSingletons : m15265r;
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient.java =====
package com.wispr.payment.subscription;

import android.app.Activity;
import android.app.Application;
import com.appsflyer.AppsFlyerLib;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.EntitlementInfo;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.Offerings;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesConfiguration;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.Store;
import com.revenuecat.purchases.interfaces.LogInCallback;
import com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback;
import com.revenuecat.purchases.interfaces.ReceiveOfferingsCallback;
import com.revenuecat.purchases.models.Period;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flowapp.service.MainServiceWatchdog;
import com.wispr.payment.subscription.OfferingsResult;
import com.wispr.payment.subscription.RestoreOutcome;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.db0;
import p000.i75;
import p000.ms2;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0015\u0010\u000fJ(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010\u001f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\rH\u0082@¢\u0006\u0004\b*\u0010\u001eJ\u001a\u0010+\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b+\u0010\u000fJ\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b-\u0010.J'\u00102\u001a\u00020\b\"\u0004\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u0000002\u0006\u00101\u001a\u00028\u0000H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u001f*\u00020&H\u0002¢\u0006\u0004\b4\u0010)J\u0013\u00106\u001a\u000205*\u00020,H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010%¨\u0006N"}, m14736d2 = {"Lcom/wispr/payment/subscription/RevenueCatSubscriptionsClient;", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "Landroid/app/Application;", MainServiceWatchdog.SOURCE_APPLICATION, "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Landroid/app/Application;Lcom/wispr/auth/AuthenticatorRepository;)V", "", "initialize", "()V", "", "userId", "", "signIn", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "signOut", "offeringId", "Lcom/wispr/payment/subscription/OfferingsResult;", "getOfferings", "Lcom/revenuecat/purchases/Offering;", "getStoreOffering", "Landroid/app/Activity;", "activity", "packageId", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "purchase", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "restore", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/subscription/StoreEntitlement;", "refreshEntitlement", "collectAttribution", "observeAuthState", "clearLocalIdentity", "identityReady", "()Z", "Lcom/revenuecat/purchases/CustomerInfo;", "customerInfo", "publishIfCurrent", "(Lcom/revenuecat/purchases/CustomerInfo;)Lcom/wispr/payment/subscription/StoreEntitlement;", "retrySignInFromAuth", "resolveOffering", "Lcom/revenuecat/purchases/Package;", "findPackage", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "T", "Lkotlinx/coroutines/CancellableContinuation;", "value", "resumeIfActive", "(Lkotlinx/coroutines/CancellableContinuation;Ljava/lang/Object;)V", "toStoreEntitlement", "Lcom/wispr/payment/subscription/SubscriptionPackage;", "toSubscriptionPackage", "(Lcom/revenuecat/purchases/Package;)Lcom/wispr/payment/subscription/SubscriptionPackage;", "Landroid/app/Application;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_entitlementStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "entitlementStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getEntitlementStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "signedInUserId", "Ljava/lang/String;", "isConfigured", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient implements SubscriptionsClient {
    private final MutableStateFlow<StoreEntitlement> _entitlementStateFlow;
    private final Application application;
    private final AuthenticatorRepository authenticatorRepository;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final CoroutineScope coroutineScope;
    private final StateFlow<StoreEntitlement> entitlementStateFlow;
    private volatile String signedInUserId;
    private final AtomicBoolean started;

    public RevenueCatSubscriptionsClient(Application application, AuthenticatorRepository authenticatorRepository) {
        application.getClass();
        authenticatorRepository.getClass();
        this.application = application;
        this.authenticatorRepository = authenticatorRepository;
        C1937x8fe7188b c1937x8fe7188b = new C1937x8fe7188b(CoroutineExceptionHandler.Key.f28577d);
        this.coroutineExceptionHandler = c1937x8fe7188b;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.coroutineScope = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()).plus(c1937x8fe7188b));
        this.started = new AtomicBoolean(false);
        MutableStateFlow<StoreEntitlement> m15518a = StateFlowKt.m15518a(null);
        this._entitlementStateFlow = m15518a;
        this.entitlementStateFlow = FlowKt.m15459b(m15518a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearLocalIdentity() {
        this.signedInUserId = null;
        this._entitlementStateFlow.setValue(null);
    }

    private final void collectAttribution() {
        try {
            Purchases.Companion companion = Purchases.INSTANCE;
            companion.getSharedInstance().collectDeviceIdentifiers();
            String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(this.application);
            if (appsFlyerUID != null && !StringsKt.m15169N(appsFlyerUID)) {
                companion.getSharedInstance().setAppsflyerID(appsFlyerUID);
            }
        } catch (Throwable th) {
            FlowLoggerKt.loge("RevenueCatSubscriptionsClient", "RevenueCat attribution collection failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findPackage(String str, String str2, nv0<? super Package> nv0Var) {
        RevenueCatSubscriptionsClient$findPackage$1 revenueCatSubscriptionsClient$findPackage$1;
        int i;
        Offering offering;
        List<Package> availablePackages;
        if (nv0Var instanceof RevenueCatSubscriptionsClient$findPackage$1) {
            revenueCatSubscriptionsClient$findPackage$1 = (RevenueCatSubscriptionsClient$findPackage$1) nv0Var;
            int i2 = revenueCatSubscriptionsClient$findPackage$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                revenueCatSubscriptionsClient$findPackage$1.label = i2 - Integer.MIN_VALUE;
                Object obj = revenueCatSubscriptionsClient$findPackage$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = revenueCatSubscriptionsClient$findPackage$1.label;
                Object obj3 = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!isConfigured()) {
                        return null;
                    }
                    revenueCatSubscriptionsClient$findPackage$1.L$0 = null;
                    revenueCatSubscriptionsClient$findPackage$1.L$1 = str2;
                    revenueCatSubscriptionsClient$findPackage$1.label = 1;
                    obj = resolveOffering(str, revenueCatSubscriptionsClient$findPackage$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = (String) revenueCatSubscriptionsClient$findPackage$1.L$1;
                    AbstractC3244b.m14748b(obj);
                }
                offering = (Offering) obj;
                if (offering == null && (availablePackages = offering.getAvailablePackages()) != null) {
                    Iterator<T> it = availablePackages.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.m14858c(((Package) next).getIdentifier(), str2)) {
                            obj3 = next;
                            break;
                        }
                    }
                    return (Package) obj3;
                }
            }
        }
        revenueCatSubscriptionsClient$findPackage$1 = new RevenueCatSubscriptionsClient$findPackage$1(this, nv0Var);
        Object obj4 = revenueCatSubscriptionsClient$findPackage$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = revenueCatSubscriptionsClient$findPackage$1.label;
        Object obj32 = null;
        if (i != 0) {
        }
        offering = (Offering) obj4;
        return offering == null ? null : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean identityReady() {
        String str = this.signedInUserId;
        if (str == null) {
            return false;
        }
        return C3328d.m15207n(Purchases.INSTANCE.getSharedInstance().getAppUserID(), str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(RevenueCatSubscriptionsClient revenueCatSubscriptionsClient, CustomerInfo customerInfo) {
        customerInfo.getClass();
        revenueCatSubscriptionsClient.publishIfCurrent(customerInfo);
    }

    private final void observeAuthState() {
        BuildersKt.m15240d(this.coroutineScope, null, null, new RevenueCatSubscriptionsClient$observeAuthState$1(this, null), 3);
        BuildersKt.m15240d(this.coroutineScope, null, null, new RevenueCatSubscriptionsClient$observeAuthState$2(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoreEntitlement publishIfCurrent(CustomerInfo customerInfo) {
        if (!identityReady()) {
            return null;
        }
        StoreEntitlement storeEntitlement = toStoreEntitlement(customerInfo);
        this._entitlementStateFlow.setValue(storeEntitlement);
        return storeEntitlement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveOffering(final String str, nv0<? super Offering> nv0Var) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(nv0Var));
        cancellableContinuationImpl.m15266s();
        Purchases.INSTANCE.getSharedInstance().getOfferings(new ReceiveOfferingsCallback() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$resolveOffering$2$1
            @Override // com.revenuecat.purchases.interfaces.ReceiveOfferingsCallback
            public void onError(PurchasesError error) {
                error.getClass();
                FlowLoggerKt.loge$default("RevenueCatSubscriptionsClient", db0.m9159i("RevenueCat getOfferings failed: ", error.getMessage()), (Throwable) null, 4, (Object) null);
                this.resumeIfActive(cancellableContinuationImpl, null);
            }

            @Override // com.revenuecat.purchases.interfaces.ReceiveOfferingsCallback
            public void onReceived(Offerings offerings) {
                offerings.getClass();
                Offering offering = offerings.get(str);
                if (offering == null) {
                    FlowLoggerKt.loge$default("RevenueCatSubscriptionsClient", db0.m9160j("RevenueCat offering '", str, "' not found"), (Throwable) null, 4, (Object) null);
                }
                this.resumeIfActive(cancellableContinuationImpl, offering);
            }
        });
        Object m15265r = cancellableContinuationImpl.m15265r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        return m15265r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void resumeIfActive(CancellableContinuation<? super T> cancellableContinuation, T t) {
        if (cancellableContinuation.isActive()) {
            u55 u55Var = Result.f27295e;
            cancellableContinuation.resumeWith(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object retrySignInFromAuth(nv0<? super Boolean> nv0Var) {
        String str;
        String m5142q0 = this.authenticatorRepository.m5142q0();
        if (m5142q0 != null) {
            str = m5142q0.toLowerCase(Locale.ROOT);
            str.getClass();
        } else {
            str = null;
        }
        return (str == null || StringsKt.m15169N(str)) ? Boolean.FALSE : signIn(str, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoreEntitlement toStoreEntitlement(CustomerInfo customerInfo) {
        boolean z;
        Date expirationDate;
        Store store;
        EntitlementInfo entitlementInfo = customerInfo.getEntitlements().get("Pro");
        boolean z2 = false;
        boolean z3 = true;
        if (entitlementInfo == null || !entitlementInfo.getIsActive()) {
            z = true;
            z3 = false;
        } else {
            z = true;
        }
        Long l = null;
        String productIdentifier = entitlementInfo != null ? entitlementInfo.getProductIdentifier() : null;
        String name = (entitlementInfo == null || (store = entitlementInfo.getStore()) == null) ? null : store.name();
        String productPlanIdentifier = entitlementInfo != null ? entitlementInfo.getProductPlanIdentifier() : null;
        if (entitlementInfo != null && entitlementInfo.getWillRenew() == z) {
            z2 = z;
        }
        if (entitlementInfo != null && (expirationDate = entitlementInfo.getExpirationDate()) != null) {
            l = Long.valueOf(expirationDate.getTime());
        }
        return new StoreEntitlement(z3, productIdentifier, name, productPlanIdentifier, z2, l);
    }

    private final SubscriptionPackage toSubscriptionPackage(Package r9) {
        String identifier = r9.getIdentifier();
        String id = r9.getProduct().getId();
        String formatted = r9.getProduct().getPrice().getFormatted();
        long amountMicros = r9.getProduct().getPrice().getAmountMicros();
        String currencyCode = r9.getProduct().getPrice().getCurrencyCode();
        Period period = r9.getProduct().getPeriod();
        return new SubscriptionPackage(identifier, id, formatted, amountMicros, currencyCode, period != null ? period.getIso8601() : null);
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public StateFlow<StoreEntitlement> getEntitlementStateFlow() {
        return this.entitlementStateFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.wispr.payment.subscription.SubscriptionsClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getOfferings(String str, nv0<? super OfferingsResult> nv0Var) {
        RevenueCatSubscriptionsClient$getOfferings$1 revenueCatSubscriptionsClient$getOfferings$1;
        int i;
        Offering offering;
        if (nv0Var instanceof RevenueCatSubscriptionsClient$getOfferings$1) {
            revenueCatSubscriptionsClient$getOfferings$1 = (RevenueCatSubscriptionsClient$getOfferings$1) nv0Var;
            int i2 = revenueCatSubscriptionsClient$getOfferings$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                revenueCatSubscriptionsClient$getOfferings$1.label = i2 - Integer.MIN_VALUE;
                Object obj = revenueCatSubscriptionsClient$getOfferings$1.result;
                Object obj2 = CoroutineSingletons.f27361d;
                i = revenueCatSubscriptionsClient$getOfferings$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!isConfigured()) {
                        return new OfferingsResult.Failed("RevenueCat not configured");
                    }
                    revenueCatSubscriptionsClient$getOfferings$1.L$0 = str;
                    revenueCatSubscriptionsClient$getOfferings$1.label = 1;
                    obj = resolveOffering(str, revenueCatSubscriptionsClient$getOfferings$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) revenueCatSubscriptionsClient$getOfferings$1.L$0;
                    AbstractC3244b.m14748b(obj);
                }
                offering = (Offering) obj;
                if (offering != null) {
                    return new OfferingsResult.Failed(db0.m9160j("Offering '", str, "' unavailable"));
                }
                String identifier = offering.getIdentifier();
                List<Package> availablePackages = offering.getAvailablePackages();
                ArrayList arrayList = new ArrayList(ok0.m17613p(availablePackages, 10));
                Iterator<T> it = availablePackages.iterator();
                while (it.hasNext()) {
                    arrayList.add(toSubscriptionPackage((Package) it.next()));
                }
                return new OfferingsResult.Loaded(identifier, arrayList);
            }
        }
        revenueCatSubscriptionsClient$getOfferings$1 = new RevenueCatSubscriptionsClient$getOfferings$1(this, nv0Var);
        Object obj3 = revenueCatSubscriptionsClient$getOfferings$1.result;
        Object obj22 = CoroutineSingletons.f27361d;
        i = revenueCatSubscriptionsClient$getOfferings$1.label;
        if (i != 0) {
        }
        offering = (Offering) obj3;
        if (offering != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.wispr.payment.subscription.SubscriptionsClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getStoreOffering(String str, nv0<? super Offering> nv0Var) {
        RevenueCatSubscriptionsClient$getStoreOffering$1 revenueCatSubscriptionsClient$getStoreOffering$1;
        Object obj;
        Object obj2;
        int i;
        if (nv0Var instanceof RevenueCatSubscriptionsClient$getStoreOffering$1) {
            revenueCatSubscriptionsClient$getStoreOffering$1 = (RevenueCatSubscriptionsClient$getStoreOffering$1) nv0Var;
            int i2 = revenueCatSubscriptionsClient$getStoreOffering$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                revenueCatSubscriptionsClient$getStoreOffering$1.label = i2 - Integer.MIN_VALUE;
                obj = revenueCatSubscriptionsClient$getStoreOffering$1.result;
                obj2 = CoroutineSingletons.f27361d;
                i = revenueCatSubscriptionsClient$getStoreOffering$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (!isConfigured()) {
                        return null;
                    }
                    if (!identityReady()) {
                        revenueCatSubscriptionsClient$getStoreOffering$1.L$0 = str;
                        revenueCatSubscriptionsClient$getStoreOffering$1.label = 1;
                        obj = retrySignInFromAuth(revenueCatSubscriptionsClient$getStoreOffering$1);
                    }
                    revenueCatSubscriptionsClient$getStoreOffering$1.L$0 = null;
                    revenueCatSubscriptionsClient$getStoreOffering$1.label = 2;
                    Object resolveOffering = resolveOffering(str, revenueCatSubscriptionsClient$getStoreOffering$1);
                    return resolveOffering == obj2 ? obj2 : resolveOffering;
                }
                if (i != 1) {
                    if (i != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    return obj;
                }
                str = (String) revenueCatSubscriptionsClient$getStoreOffering$1.L$0;
                AbstractC3244b.m14748b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                revenueCatSubscriptionsClient$getStoreOffering$1.L$0 = null;
                revenueCatSubscriptionsClient$getStoreOffering$1.label = 2;
                Object resolveOffering2 = resolveOffering(str, revenueCatSubscriptionsClient$getStoreOffering$1);
                if (resolveOffering2 == obj2) {
                }
            }
        }
        revenueCatSubscriptionsClient$getStoreOffering$1 = new RevenueCatSubscriptionsClient$getStoreOffering$1(this, nv0Var);
        obj = revenueCatSubscriptionsClient$getStoreOffering$1.result;
        obj2 = CoroutineSingletons.f27361d;
        i = revenueCatSubscriptionsClient$getStoreOffering$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
        revenueCatSubscriptionsClient$getStoreOffering$1.L$0 = null;
        revenueCatSubscriptionsClient$getStoreOffering$1.label = 2;
        Object resolveOffering22 = resolveOffering(str, revenueCatSubscriptionsClient$getStoreOffering$1);
        if (resolveOffering22 == obj2) {
        }
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public void initialize() {
        String revenueCatApiKey = SharedBuildConfig.INSTANCE.getRevenueCatApiKey();
        if (StringsKt.m15169N(revenueCatApiKey)) {
            FlowLoggerKt.logd("RevenueCatSubscriptionsClient", "RevenueCat API key is blank, skipping initialization");
            return;
        }
        if (this.started.compareAndSet(false, true)) {
            try {
                Purchases.Companion companion = Purchases.INSTANCE;
                companion.configure(new PurchasesConfiguration.Builder(this.application, revenueCatApiKey).build());
                Purchases sharedInstance = companion.getSharedInstance();
                i75 i75Var = new i75();
                i75Var.f21293a = this;
                VarHandle.storeStoreFence();
                sharedInstance.setUpdatedCustomerInfoListener(i75Var);
                collectAttribution();
                observeAuthState();
            } catch (Throwable th) {
                FlowLoggerKt.loge("RevenueCatSubscriptionsClient", "RevenueCat initialization failed", th);
                this.started.set(false);
            }
        }
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public boolean isConfigured() {
        return this.started.get();
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public Object purchase(Activity activity, String str, String str2, nv0<? super PurchaseOutcome> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(MainDispatcherLoader.f29212a, new RevenueCatSubscriptionsClient$purchase$2(this, str, str2, activity, null), nv0Var);
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public Object refreshEntitlement(nv0<? super StoreEntitlement> nv0Var) {
        if (!isConfigured() || !identityReady()) {
            return null;
        }
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(MainDispatcherLoader.f29212a, new RevenueCatSubscriptionsClient$refreshEntitlement$2(this, null), nv0Var);
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public Object restore(nv0<? super RestoreOutcome> nv0Var) {
        if (!isConfigured()) {
            return RestoreOutcome.NotConfigured.INSTANCE;
        }
        if (!identityReady()) {
            return RestoreOutcome.NotSignedIn.INSTANCE;
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(nv0Var));
        cancellableContinuationImpl.m15266s();
        Purchases.INSTANCE.getSharedInstance().restorePurchases(new ReceiveCustomerInfoCallback() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$restore$2$1
            @Override // com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback
            public void onError(PurchasesError error) {
                error.getClass();
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, new RestoreOutcome.Failed(error.getMessage()));
            }

            @Override // com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback
            public void onReceived(CustomerInfo customerInfo) {
                StoreEntitlement publishIfCurrent;
                customerInfo.getClass();
                publishIfCurrent = RevenueCatSubscriptionsClient.this.publishIfCurrent(customerInfo);
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, publishIfCurrent == null ? RestoreOutcome.NotSignedIn.INSTANCE : publishIfCurrent.isProActive() ? new RestoreOutcome.Restored(publishIfCurrent) : RestoreOutcome.NothingToRestore.INSTANCE);
            }
        });
        Object m15265r = cancellableContinuationImpl.m15265r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        return m15265r;
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public Object signIn(String str, nv0<? super Boolean> nv0Var) {
        if (!isConfigured()) {
            return Boolean.FALSE;
        }
        final String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ms2.m16676b(nv0Var));
        cancellableContinuationImpl.m15266s();
        Purchases.INSTANCE.getSharedInstance().logIn(lowerCase, new LogInCallback() { // from class: com.wispr.payment.subscription.RevenueCatSubscriptionsClient$signIn$2$1
            @Override // com.revenuecat.purchases.interfaces.LogInCallback
            public void onError(PurchasesError error) {
                error.getClass();
                FlowLoggerKt.loge$default("RevenueCatSubscriptionsClient", db0.m9159i("RevenueCat logIn failed: ", error.getMessage()), (Throwable) null, 4, (Object) null);
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, Boolean.FALSE);
            }

            @Override // com.revenuecat.purchases.interfaces.LogInCallback
            public void onReceived(CustomerInfo customerInfo, boolean created) {
                AuthenticatorRepository authenticatorRepository;
                String str2;
                MutableStateFlow mutableStateFlow;
                StoreEntitlement storeEntitlement;
                customerInfo.getClass();
                authenticatorRepository = RevenueCatSubscriptionsClient.this.authenticatorRepository;
                String m5142q0 = authenticatorRepository.m5142q0();
                if (m5142q0 != null) {
                    str2 = m5142q0.toLowerCase(Locale.ROOT);
                    str2.getClass();
                } else {
                    str2 = null;
                }
                boolean m14858c = Intrinsics.m14858c(str2, lowerCase);
                if (m14858c) {
                    RevenueCatSubscriptionsClient.this.signedInUserId = lowerCase;
                    mutableStateFlow = RevenueCatSubscriptionsClient.this._entitlementStateFlow;
                    storeEntitlement = RevenueCatSubscriptionsClient.this.toStoreEntitlement(customerInfo);
                    mutableStateFlow.setValue(storeEntitlement);
                }
                RevenueCatSubscriptionsClient.this.resumeIfActive(cancellableContinuationImpl, Boolean.valueOf(m14858c));
            }
        });
        Object m15265r = cancellableContinuationImpl.m15265r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        return m15265r;
    }

    @Override // com.wispr.payment.subscription.SubscriptionsClient
    public void signOut() {
        clearLocalIdentity();
        if (isConfigured()) {
            try {
                Purchases.INSTANCE.getSharedInstance().logOut(null);
            } catch (Throwable th) {
                FlowLoggerKt.loge("RevenueCatSubscriptionsClient", "RevenueCat logOut failed", th);
            }
        }
    }
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClientKt.java =====
package com.wispr.payment.subscription;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"TAG", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClientKt {
    private static final String TAG = "RevenueCatSubscriptionsClient";
}

// ===== FILE: com/wispr/payment/subscription/RevenueCatSubscriptionsClient_Factory.java =====
package com.wispr.payment.subscription;

import android.app.Application;
import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class RevenueCatSubscriptionsClient_Factory implements xw4 {
    private final xw4 applicationProvider;
    private final xw4 authenticatorRepositoryProvider;

    private RevenueCatSubscriptionsClient_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.applicationProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
    }

    public static RevenueCatSubscriptionsClient_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new RevenueCatSubscriptionsClient_Factory(xw4Var, xw4Var2);
    }

    public static RevenueCatSubscriptionsClient newInstance(Application application, AuthenticatorRepository authenticatorRepository) {
        return new RevenueCatSubscriptionsClient(application, authenticatorRepository);
    }

    @Override // p000.yw4
    public RevenueCatSubscriptionsClient get() {
        return newInstance((Application) this.applicationProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/payment/subscription/StoreEntitlement.java =====
package com.wispr.payment.subscription;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JR\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, m14736d2 = {"Lcom/wispr/payment/subscription/StoreEntitlement;", "", "isProActive", "", "productId", "", ProductResponseJsonKeys.STORE, "productPlanIdentifier", "willRenew", "expiresAtEpochMillis", "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)V", "()Z", "getProductId", "()Ljava/lang/String;", "getStore", "getProductPlanIdentifier", "getWillRenew", "getExpiresAtEpochMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)Lcom/wispr/payment/subscription/StoreEntitlement;", "equals", "other", "hashCode", "", "toString", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StoreEntitlement {
    public static final String STORE_PLAY = "PLAY_STORE";
    private final Long expiresAtEpochMillis;
    private final boolean isProActive;
    private final String productId;
    private final String productPlanIdentifier;
    private final String store;
    private final boolean willRenew;

    public /* synthetic */ StoreEntitlement(boolean z, String str, String str2, String str3, boolean z2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : l);
    }

    public static /* synthetic */ StoreEntitlement copy$default(StoreEntitlement storeEntitlement, boolean z, String str, String str2, String str3, boolean z2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            z = storeEntitlement.isProActive;
        }
        if ((i & 2) != 0) {
            str = storeEntitlement.productId;
        }
        if ((i & 4) != 0) {
            str2 = storeEntitlement.store;
        }
        if ((i & 8) != 0) {
            str3 = storeEntitlement.productPlanIdentifier;
        }
        if ((i & 16) != 0) {
            z2 = storeEntitlement.willRenew;
        }
        if ((i & 32) != 0) {
            l = storeEntitlement.expiresAtEpochMillis;
        }
        boolean z3 = z2;
        Long l2 = l;
        return storeEntitlement.copy(z, str, str2, str3, z3, l2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsProActive() {
        return this.isProActive;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStore() {
        return this.store;
    }

    /* renamed from: component4, reason: from getter */
    public final String getProductPlanIdentifier() {
        return this.productPlanIdentifier;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getWillRenew() {
        return this.willRenew;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getExpiresAtEpochMillis() {
        return this.expiresAtEpochMillis;
    }

    public final StoreEntitlement copy(boolean isProActive, String productId, String store, String productPlanIdentifier, boolean willRenew, Long expiresAtEpochMillis) {
        return new StoreEntitlement(isProActive, productId, store, productPlanIdentifier, willRenew, expiresAtEpochMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreEntitlement)) {
            return false;
        }
        StoreEntitlement storeEntitlement = (StoreEntitlement) other;
        return this.isProActive == storeEntitlement.isProActive && Intrinsics.m14858c(this.productId, storeEntitlement.productId) && Intrinsics.m14858c(this.store, storeEntitlement.store) && Intrinsics.m14858c(this.productPlanIdentifier, storeEntitlement.productPlanIdentifier) && this.willRenew == storeEntitlement.willRenew && Intrinsics.m14858c(this.expiresAtEpochMillis, storeEntitlement.expiresAtEpochMillis);
    }

    public final Long getExpiresAtEpochMillis() {
        return this.expiresAtEpochMillis;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductPlanIdentifier() {
        return this.productPlanIdentifier;
    }

    public final String getStore() {
        return this.store;
    }

    public final boolean getWillRenew() {
        return this.willRenew;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isProActive) * 31;
        String str = this.productId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.store;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productPlanIdentifier;
        int m20973e = xp5.m20973e((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.willRenew);
        Long l = this.expiresAtEpochMillis;
        return m20973e + (l != null ? l.hashCode() : 0);
    }

    public final boolean isProActive() {
        return this.isProActive;
    }

    public String toString() {
        boolean z = this.isProActive;
        String str = this.productId;
        String str2 = this.store;
        String str3 = this.productPlanIdentifier;
        boolean z2 = this.willRenew;
        Long l = this.expiresAtEpochMillis;
        StringBuilder sb = new StringBuilder("StoreEntitlement(isProActive=");
        sb.append(z);
        sb.append(", productId=");
        sb.append(str);
        sb.append(", store=");
        xp5.m20992x(sb, str2, ", productPlanIdentifier=", str3, ", willRenew=");
        sb.append(z2);
        sb.append(", expiresAtEpochMillis=");
        sb.append(l);
        sb.append(")");
        return sb.toString();
    }

    public StoreEntitlement(boolean z, String str, String str2, String str3, boolean z2, Long l) {
        this.isProActive = z;
        this.productId = str;
        this.store = str2;
        this.productPlanIdentifier = str3;
        this.willRenew = z2;
        this.expiresAtEpochMillis = l;
    }
}

// ===== FILE: com/wispr/payment/subscription/SubscriptionPackage.java =====
package com.wispr.payment.subscription;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, m14736d2 = {"Lcom/wispr/payment/subscription/SubscriptionPackage;", "", "packageId", "", "productId", "localizedPrice", "priceAmountMicros", "", AppsFlyerProperties.CURRENCY_CODE, "billingPeriodIso", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getPackageId", "()Ljava/lang/String;", "getProductId", "getLocalizedPrice", "getPriceAmountMicros", "()J", "getCurrencyCode", "getBillingPeriodIso", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SubscriptionPackage {
    private final String billingPeriodIso;
    private final String currencyCode;
    private final String localizedPrice;
    private final String packageId;
    private final long priceAmountMicros;
    private final String productId;

    public /* synthetic */ SubscriptionPackage(String str, String str2, String str3, long j, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : str5);
    }

    public static /* synthetic */ SubscriptionPackage copy$default(SubscriptionPackage subscriptionPackage, String str, String str2, String str3, long j, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionPackage.packageId;
        }
        if ((i & 2) != 0) {
            str2 = subscriptionPackage.productId;
        }
        if ((i & 4) != 0) {
            str3 = subscriptionPackage.localizedPrice;
        }
        if ((i & 8) != 0) {
            j = subscriptionPackage.priceAmountMicros;
        }
        if ((i & 16) != 0) {
            str4 = subscriptionPackage.currencyCode;
        }
        if ((i & 32) != 0) {
            str5 = subscriptionPackage.billingPeriodIso;
        }
        long j2 = j;
        String str6 = str3;
        return subscriptionPackage.copy(str, str2, str6, j2, str4, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalizedPrice() {
        return this.localizedPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final long getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: component6, reason: from getter */
    public final String getBillingPeriodIso() {
        return this.billingPeriodIso;
    }

    public final SubscriptionPackage copy(String packageId, String productId, String localizedPrice, long priceAmountMicros, String currencyCode, String billingPeriodIso) {
        packageId.getClass();
        productId.getClass();
        localizedPrice.getClass();
        currencyCode.getClass();
        return new SubscriptionPackage(packageId, productId, localizedPrice, priceAmountMicros, currencyCode, billingPeriodIso);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPackage)) {
            return false;
        }
        SubscriptionPackage subscriptionPackage = (SubscriptionPackage) other;
        return Intrinsics.m14858c(this.packageId, subscriptionPackage.packageId) && Intrinsics.m14858c(this.productId, subscriptionPackage.productId) && Intrinsics.m14858c(this.localizedPrice, subscriptionPackage.localizedPrice) && this.priceAmountMicros == subscriptionPackage.priceAmountMicros && Intrinsics.m14858c(this.currencyCode, subscriptionPackage.currencyCode) && Intrinsics.m14858c(this.billingPeriodIso, subscriptionPackage.billingPeriodIso);
    }

    public final String getBillingPeriodIso() {
        return this.billingPeriodIso;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getLocalizedPrice() {
        return this.localizedPrice;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final long getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(sx2.m19170b(xp5.m20974f(xp5.m20974f(this.packageId.hashCode() * 31, this.productId, 31), this.localizedPrice, 31), 31, this.priceAmountMicros), this.currencyCode, 31);
        String str = this.billingPeriodIso;
        return m20974f + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.packageId;
        String str2 = this.productId;
        String str3 = this.localizedPrice;
        long j = this.priceAmountMicros;
        String str4 = this.currencyCode;
        String str5 = this.billingPeriodIso;
        StringBuilder m11491m = AbstractC2387g.m11491m("SubscriptionPackage(packageId=", str, ", productId=", str2, ", localizedPrice=");
        m11491m.append(str3);
        m11491m.append(", priceAmountMicros=");
        m11491m.append(j);
        xp5.m20992x(m11491m, ", currencyCode=", str4, ", billingPeriodIso=", str5);
        m11491m.append(")");
        return m11491m.toString();
    }

    public SubscriptionPackage(String str, String str2, String str3, long j, String str4, String str5) {
        AbstractC2387g.m11504z(str, str2, str3, str4);
        this.packageId = str;
        this.productId = str2;
        this.localizedPrice = str3;
        this.priceAmountMicros = j;
        this.currencyCode = str4;
        this.billingPeriodIso = str5;
    }
}

// ===== FILE: com/wispr/payment/subscription/SubscriptionsClient.java =====
package com.wispr.payment.subscription;

import android.app.Activity;
import com.revenuecat.purchases.Offering;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 !2\u00020\u0001:\u0001!J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000f\u0010\tJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\"À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/payment/subscription/SubscriptionsClient;", "", "", "initialize", "()V", "", "userId", "", "signIn", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "signOut", "offeringId", "Lcom/wispr/payment/subscription/OfferingsResult;", "getOfferings", "Lcom/revenuecat/purchases/Offering;", "getStoreOffering", "Landroid/app/Activity;", "activity", "packageId", "Lcom/wispr/payment/subscription/PurchaseOutcome;", "purchase", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/subscription/RestoreOutcome;", "restore", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/payment/subscription/StoreEntitlement;", "refreshEntitlement", "isConfigured", "()Z", "Lkotlinx/coroutines/flow/StateFlow;", "getEntitlementStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "entitlementStateFlow", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface SubscriptionsClient {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String ENTITLEMENT_PRO = "Pro";
    public static final String OFFERING_DEFAULT = "default";
    public static final String PACKAGE_ANNUAL = "$rc_annual";
    public static final String PACKAGE_MONTHLY = "$rc_monthly";

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14736d2 = {"Lcom/wispr/payment/subscription/SubscriptionsClient$Companion;", "", "<init>", "()V", "OFFERING_DEFAULT", "", "PACKAGE_MONTHLY", "PACKAGE_ANNUAL", "ENTITLEMENT_PRO", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ENTITLEMENT_PRO = "Pro";
        public static final String OFFERING_DEFAULT = "default";
        public static final String PACKAGE_ANNUAL = "$rc_annual";
        public static final String PACKAGE_MONTHLY = "$rc_monthly";

        private Companion() {
        }
    }

    StateFlow<StoreEntitlement> getEntitlementStateFlow();

    Object getOfferings(String str, nv0<? super OfferingsResult> nv0Var);

    Object getStoreOffering(String str, nv0<? super Offering> nv0Var);

    void initialize();

    boolean isConfigured();

    Object purchase(Activity activity, String str, String str2, nv0<? super PurchaseOutcome> nv0Var);

    Object refreshEntitlement(nv0<? super StoreEntitlement> nv0Var);

    Object restore(nv0<? super RestoreOutcome> nv0Var);

    Object signIn(String str, nv0<? super Boolean> nv0Var);

    void signOut();
}
