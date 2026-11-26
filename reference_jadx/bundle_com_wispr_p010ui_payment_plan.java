
// ===== FILE: com/wispr/p010ui/payment/plan/ComposableSingletons$PlanScreenKt.java =====
package com.wispr.p010ui.payment.plan;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.gp0;
import p000.h76;
import p000.xe4;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$PlanScreenKt {
    public static final ComposableSingletons$PlanScreenKt INSTANCE = new ComposableSingletons$PlanScreenKt();

    /* renamed from: lambda$-2127790189, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45038lambda$2127790189 = new C0303a(false, -2127790189, new do0(16));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2127790189$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.plan_screen_title), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-2127790189$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22872getLambda$2127790189$ui() {
        return f45038lambda$2127790189;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/CurrentPlanAction.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "", "None", "CancelOnPlay", "ResubscribeOnPlay", "ManageOnDesktop", "ManageInAppStore", "ManageElsewhere", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$CancelOnPlay;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageElsewhere;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageInAppStore;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageOnDesktop;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$None;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction$ResubscribeOnPlay;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface CurrentPlanAction {

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$CancelOnPlay;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "storeProductId", "", "<init>", "(Ljava/lang/String;)V", "getStoreProductId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CancelOnPlay implements CurrentPlanAction {
        public static final int $stable = 0;
        private final String storeProductId;

        public CancelOnPlay(String str) {
            this.storeProductId = str;
        }

        public static /* synthetic */ CancelOnPlay copy$default(CancelOnPlay cancelOnPlay, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelOnPlay.storeProductId;
            }
            return cancelOnPlay.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getStoreProductId() {
            return this.storeProductId;
        }

        public final CancelOnPlay copy(String storeProductId) {
            return new CancelOnPlay(storeProductId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelOnPlay) && Intrinsics.m14858c(this.storeProductId, ((CancelOnPlay) other).storeProductId);
        }

        public final String getStoreProductId() {
            return this.storeProductId;
        }

        public int hashCode() {
            String str = this.storeProductId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return db0.m9160j("CancelOnPlay(storeProductId=", this.storeProductId, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageElsewhere;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ManageElsewhere implements CurrentPlanAction {
        public static final int $stable = 0;
        public static final ManageElsewhere INSTANCE = new ManageElsewhere();

        private ManageElsewhere() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ManageElsewhere);
        }

        public int hashCode() {
            return 1587749720;
        }

        public String toString() {
            return "ManageElsewhere";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageInAppStore;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ManageInAppStore implements CurrentPlanAction {
        public static final int $stable = 0;
        public static final ManageInAppStore INSTANCE = new ManageInAppStore();

        private ManageInAppStore() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ManageInAppStore);
        }

        public int hashCode() {
            return 1581686971;
        }

        public String toString() {
            return "ManageInAppStore";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$ManageOnDesktop;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ManageOnDesktop implements CurrentPlanAction {
        public static final int $stable = 0;
        public static final ManageOnDesktop INSTANCE = new ManageOnDesktop();

        private ManageOnDesktop() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ManageOnDesktop);
        }

        public int hashCode() {
            return 1117137223;
        }

        public String toString() {
            return "ManageOnDesktop";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$None;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class None implements CurrentPlanAction {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return 2125593257;
        }

        public String toString() {
            return "None";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanAction$ResubscribeOnPlay;", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "storeProductId", "", "<init>", "(Ljava/lang/String;)V", "getStoreProductId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ResubscribeOnPlay implements CurrentPlanAction {
        public static final int $stable = 0;
        private final String storeProductId;

        public ResubscribeOnPlay(String str) {
            this.storeProductId = str;
        }

        public static /* synthetic */ ResubscribeOnPlay copy$default(ResubscribeOnPlay resubscribeOnPlay, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resubscribeOnPlay.storeProductId;
            }
            return resubscribeOnPlay.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getStoreProductId() {
            return this.storeProductId;
        }

        public final ResubscribeOnPlay copy(String storeProductId) {
            return new ResubscribeOnPlay(storeProductId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResubscribeOnPlay) && Intrinsics.m14858c(this.storeProductId, ((ResubscribeOnPlay) other).storeProductId);
        }

        public final String getStoreProductId() {
            return this.storeProductId;
        }

        public int hashCode() {
            String str = this.storeProductId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return db0.m9160j("ResubscribeOnPlay(storeProductId=", this.storeProductId, ")");
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/CurrentPlanCard.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003JS\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fÊ\u0001\u0002\b.¨\u0006-"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanCard;", "", "kind", "Lcom/wispr/ui/payment/plan/CurrentPlanKind;", "trailing", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "detail", "Lcom/wispr/ui/payment/plan/PlanDetail;", "action", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "showDivider", "", "planLabel", "", "playLink", "Lcom/wispr/ui/payment/plan/PlayManageLink;", "<init>", "(Lcom/wispr/ui/payment/plan/CurrentPlanKind;Lcom/wispr/ui/payment/plan/PlanTrailing;Lcom/wispr/ui/payment/plan/PlanDetail;Lcom/wispr/ui/payment/plan/CurrentPlanAction;ZLjava/lang/String;Lcom/wispr/ui/payment/plan/PlayManageLink;)V", "getKind", "()Lcom/wispr/ui/payment/plan/CurrentPlanKind;", "getTrailing", "()Lcom/wispr/ui/payment/plan/PlanTrailing;", "getDetail", "()Lcom/wispr/ui/payment/plan/PlanDetail;", "getAction", "()Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "getShowDivider", "()Z", "getPlanLabel", "()Ljava/lang/String;", "getPlayLink", "()Lcom/wispr/ui/payment/plan/PlayManageLink;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CurrentPlanCard {
    public static final int $stable = 0;
    private final CurrentPlanAction action;
    private final PlanDetail detail;
    private final CurrentPlanKind kind;
    private final String planLabel;
    private final PlayManageLink playLink;
    private final boolean showDivider;
    private final PlanTrailing trailing;

    public CurrentPlanCard(CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, String str, PlayManageLink playManageLink) {
        currentPlanKind.getClass();
        planTrailing.getClass();
        currentPlanAction.getClass();
        str.getClass();
        this.kind = currentPlanKind;
        this.trailing = planTrailing;
        this.detail = planDetail;
        this.action = currentPlanAction;
        this.showDivider = z;
        this.planLabel = str;
        this.playLink = playManageLink;
    }

    public static /* synthetic */ CurrentPlanCard copy$default(CurrentPlanCard currentPlanCard, CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, String str, PlayManageLink playManageLink, int i, Object obj) {
        if ((i & 1) != 0) {
            currentPlanKind = currentPlanCard.kind;
        }
        if ((i & 2) != 0) {
            planTrailing = currentPlanCard.trailing;
        }
        if ((i & 4) != 0) {
            planDetail = currentPlanCard.detail;
        }
        if ((i & 8) != 0) {
            currentPlanAction = currentPlanCard.action;
        }
        if ((i & 16) != 0) {
            z = currentPlanCard.showDivider;
        }
        if ((i & 32) != 0) {
            str = currentPlanCard.planLabel;
        }
        if ((i & 64) != 0) {
            playManageLink = currentPlanCard.playLink;
        }
        String str2 = str;
        PlayManageLink playManageLink2 = playManageLink;
        boolean z2 = z;
        PlanDetail planDetail2 = planDetail;
        return currentPlanCard.copy(currentPlanKind, planTrailing, planDetail2, currentPlanAction, z2, str2, playManageLink2);
    }

    /* renamed from: component1, reason: from getter */
    public final CurrentPlanKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final PlanTrailing getTrailing() {
        return this.trailing;
    }

    /* renamed from: component3, reason: from getter */
    public final PlanDetail getDetail() {
        return this.detail;
    }

    /* renamed from: component4, reason: from getter */
    public final CurrentPlanAction getAction() {
        return this.action;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPlanLabel() {
        return this.planLabel;
    }

    /* renamed from: component7, reason: from getter */
    public final PlayManageLink getPlayLink() {
        return this.playLink;
    }

    public final CurrentPlanCard copy(CurrentPlanKind kind, PlanTrailing trailing, PlanDetail detail, CurrentPlanAction action, boolean showDivider, String planLabel, PlayManageLink playLink) {
        kind.getClass();
        trailing.getClass();
        action.getClass();
        planLabel.getClass();
        return new CurrentPlanCard(kind, trailing, detail, action, showDivider, planLabel, playLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentPlanCard)) {
            return false;
        }
        CurrentPlanCard currentPlanCard = (CurrentPlanCard) other;
        return this.kind == currentPlanCard.kind && Intrinsics.m14858c(this.trailing, currentPlanCard.trailing) && Intrinsics.m14858c(this.detail, currentPlanCard.detail) && Intrinsics.m14858c(this.action, currentPlanCard.action) && this.showDivider == currentPlanCard.showDivider && Intrinsics.m14858c(this.planLabel, currentPlanCard.planLabel) && Intrinsics.m14858c(this.playLink, currentPlanCard.playLink);
    }

    public final CurrentPlanAction getAction() {
        return this.action;
    }

    public final PlanDetail getDetail() {
        return this.detail;
    }

    public final CurrentPlanKind getKind() {
        return this.kind;
    }

    public final String getPlanLabel() {
        return this.planLabel;
    }

    public final PlayManageLink getPlayLink() {
        return this.playLink;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final PlanTrailing getTrailing() {
        return this.trailing;
    }

    public int hashCode() {
        int hashCode = (this.trailing.hashCode() + (this.kind.hashCode() * 31)) * 31;
        PlanDetail planDetail = this.detail;
        int m20974f = xp5.m20974f(xp5.m20973e((this.action.hashCode() + ((hashCode + (planDetail == null ? 0 : planDetail.hashCode())) * 31)) * 31, 31, this.showDivider), this.planLabel, 31);
        PlayManageLink playManageLink = this.playLink;
        return m20974f + (playManageLink != null ? playManageLink.hashCode() : 0);
    }

    public String toString() {
        return "CurrentPlanCard(kind=" + this.kind + ", trailing=" + this.trailing + ", detail=" + this.detail + ", action=" + this.action + ", showDivider=" + this.showDivider + ", planLabel=" + this.planLabel + ", playLink=" + this.playLink + ")";
    }

    public /* synthetic */ CurrentPlanCard(CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, String str, PlayManageLink playManageLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(currentPlanKind, planTrailing, planDetail, currentPlanAction, z, str, (i & 64) != 0 ? null : playManageLink);
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/CurrentPlanKind.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.payment.repository.PaymentRepository;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/CurrentPlanKind;", "", "<init>", "(Ljava/lang/String;I)V", PaymentRepository.DISPLAY_NAME_FREE, "Pro", PaymentRepository.DISPLAY_NAME_GROWTH, PaymentRepository.DISPLAY_NAME_ENTERPRISE, PaymentRepository.DISPLAY_NAME_STUDENT, "Unknown", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class CurrentPlanKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ CurrentPlanKind[] $VALUES;
    public static final CurrentPlanKind Free = new CurrentPlanKind(PaymentRepository.DISPLAY_NAME_FREE, 0);
    public static final CurrentPlanKind Pro = new CurrentPlanKind("Pro", 1);
    public static final CurrentPlanKind Growth = new CurrentPlanKind(PaymentRepository.DISPLAY_NAME_GROWTH, 2);
    public static final CurrentPlanKind Enterprise = new CurrentPlanKind(PaymentRepository.DISPLAY_NAME_ENTERPRISE, 3);
    public static final CurrentPlanKind Student = new CurrentPlanKind(PaymentRepository.DISPLAY_NAME_STUDENT, 4);
    public static final CurrentPlanKind Unknown = new CurrentPlanKind("Unknown", 5);

    private static final /* synthetic */ CurrentPlanKind[] $values() {
        return new CurrentPlanKind[]{Free, Pro, Growth, Enterprise, Student, Unknown};
    }

    static {
        CurrentPlanKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private CurrentPlanKind(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static CurrentPlanKind valueOf(String str) {
        return (CurrentPlanKind) Enum.valueOf(CurrentPlanKind.class, str);
    }

    public static CurrentPlanKind[] values() {
        return (CurrentPlanKind[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanDetail.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\u0002\b\u0017¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanDetail;", "", "kind", "Lcom/wispr/ui/payment/plan/PlanDetailKind;", "epochMillis", "", "<init>", "(Lcom/wispr/ui/payment/plan/PlanDetailKind;J)V", "getKind", "()Lcom/wispr/ui/payment/plan/PlanDetailKind;", "getEpochMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlanDetail {
    public static final int $stable = 0;
    private final long epochMillis;
    private final PlanDetailKind kind;

    public PlanDetail(PlanDetailKind planDetailKind, long j) {
        planDetailKind.getClass();
        this.kind = planDetailKind;
        this.epochMillis = j;
    }

    public static /* synthetic */ PlanDetail copy$default(PlanDetail planDetail, PlanDetailKind planDetailKind, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            planDetailKind = planDetail.kind;
        }
        if ((i & 2) != 0) {
            j = planDetail.epochMillis;
        }
        return planDetail.copy(planDetailKind, j);
    }

    /* renamed from: component1, reason: from getter */
    public final PlanDetailKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEpochMillis() {
        return this.epochMillis;
    }

    public final PlanDetail copy(PlanDetailKind kind, long epochMillis) {
        kind.getClass();
        return new PlanDetail(kind, epochMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanDetail)) {
            return false;
        }
        PlanDetail planDetail = (PlanDetail) other;
        return this.kind == planDetail.kind && this.epochMillis == planDetail.epochMillis;
    }

    public final long getEpochMillis() {
        return this.epochMillis;
    }

    public final PlanDetailKind getKind() {
        return this.kind;
    }

    public int hashCode() {
        return Long.hashCode(this.epochMillis) + (this.kind.hashCode() * 31);
    }

    public String toString() {
        return "PlanDetail(kind=" + this.kind + ", epochMillis=" + this.epochMillis + ")";
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanDetailKind.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanDetailKind;", "", "<init>", "(Ljava/lang/String;I)V", "BilledMonthly", "BilledAnnually", "Renews", "Expires", "Ends", "TrialEnds", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanDetailKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ PlanDetailKind[] $VALUES;
    public static final PlanDetailKind BilledMonthly = new PlanDetailKind("BilledMonthly", 0);
    public static final PlanDetailKind BilledAnnually = new PlanDetailKind("BilledAnnually", 1);
    public static final PlanDetailKind Renews = new PlanDetailKind("Renews", 2);
    public static final PlanDetailKind Expires = new PlanDetailKind("Expires", 3);
    public static final PlanDetailKind Ends = new PlanDetailKind("Ends", 4);
    public static final PlanDetailKind TrialEnds = new PlanDetailKind("TrialEnds", 5);

    private static final /* synthetic */ PlanDetailKind[] $values() {
        return new PlanDetailKind[]{BilledMonthly, BilledAnnually, Renews, Expires, Ends, TrialEnds};
    }

    static {
        PlanDetailKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private PlanDetailKind(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static PlanDetailKind valueOf(String str) {
        return (PlanDetailKind) Enum.valueOf(PlanDetailKind.class, str);
    }

    public static PlanDetailKind[] values() {
        return (PlanDetailKind[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanFooter.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanFooter;", "", "<init>", "(Ljava/lang/String;I)V", "Website", "Support", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanFooter {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ PlanFooter[] $VALUES;
    public static final PlanFooter Website = new PlanFooter("Website", 0);
    public static final PlanFooter Support = new PlanFooter("Support", 1);

    private static final /* synthetic */ PlanFooter[] $values() {
        return new PlanFooter[]{Website, Support};
    }

    static {
        PlanFooter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private PlanFooter(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static PlanFooter valueOf(String str) {
        return (PlanFooter) Enum.valueOf(PlanFooter.class, str);
    }

    public static PlanFooter[] values() {
        return (PlanFooter[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanLinks.java =====
package com.wispr.p010ui.payment.plan;

import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanLinks;", "", "<init>", "()V", "WEBSITE", "", "CONTACT_SALES", "CONTACT_SUPPORT", "PLAY_SUBSCRIPTIONS", "playSubscriptionManagement", "packageName", "storeProductId", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanLinks {
    public static final int $stable = 0;
    public static final String CONTACT_SALES = "https://wisprflow.ai/talk-to-sales";
    public static final String CONTACT_SUPPORT = "mailto:support@wisprflow.ai";
    public static final PlanLinks INSTANCE = new PlanLinks();
    private static final String PLAY_SUBSCRIPTIONS = "https://play.google.com/store/account/subscriptions";
    public static final String WEBSITE = "https://wisprflow.ai/teams";

    private PlanLinks() {
    }

    public final String playSubscriptionManagement(String packageName, String storeProductId) {
        packageName.getClass();
        String str = null;
        if (storeProductId != null) {
            String m15184c0 = StringsKt.m15184c0(storeProductId, ':');
            if (!StringsKt.m15169N(m15184c0)) {
                str = m15184c0;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("sku=");
            sb.append(URLEncoder.encode(str, Charsets.UTF_8.name()));
            sb.append('&');
        }
        sb.append("package=");
        sb.append(URLEncoder.encode(packageName, Charsets.UTF_8.name()));
        return "https://play.google.com/store/account/subscriptions?".concat(sb.toString());
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageActions.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.a84;
import p000.wb4;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB¡\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R+\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageActions;", "", "Lkotlin/Function0;", "", "onExplore", "onRetryPricing", "Lkotlin/Function2;", "", "onCancelOnPlay", "onResubscribeOnPlay", "onManagePlayLink", "onContactSales", "onWebsite", "onContactSupport", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function0;", "getOnExplore", "()Lkotlin/jvm/functions/Function0;", "getOnRetryPricing", "Lkotlin/jvm/functions/Function2;", "getOnCancelOnPlay", "()Lkotlin/jvm/functions/Function2;", "getOnResubscribeOnPlay", "getOnManagePlayLink", "getOnContactSales", "getOnWebsite", "getOnContactSupport", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPageActions {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PlanPageActions None = new PlanPageActions(new a84(19), new a84(20), new wb4(3), new wb4(4), new wb4(5), new a84(21), new a84(22), new a84(23));
    private final Function2<String, String, Unit> onCancelOnPlay;
    private final Function0<Unit> onContactSales;
    private final Function0<Unit> onContactSupport;
    private final Function0<Unit> onExplore;
    private final Function2<String, String, Unit> onManagePlayLink;
    private final Function2<String, String, Unit> onResubscribeOnPlay;
    private final Function0<Unit> onRetryPricing;
    private final Function0<Unit> onWebsite;

    /* JADX WARN: Multi-variable type inference failed */
    public PlanPageActions(Function0<Unit> function0, Function0<Unit> function02, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function22, Function2<? super String, ? super String, Unit> function23, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05) {
        function0.getClass();
        function02.getClass();
        function2.getClass();
        function22.getClass();
        function23.getClass();
        function03.getClass();
        function04.getClass();
        function05.getClass();
        this.onExplore = function0;
        this.onRetryPricing = function02;
        this.onCancelOnPlay = function2;
        this.onResubscribeOnPlay = function22;
        this.onManagePlayLink = function23;
        this.onContactSales = function03;
        this.onWebsite = function04;
        this.onContactSupport = function05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit None$lambda$2(String str, String str2) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit None$lambda$3(String str, String str2) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit None$lambda$4(String str, String str2) {
        str.getClass();
        return Unit.f27308a;
    }

    public final Function2<String, String, Unit> getOnCancelOnPlay() {
        return this.onCancelOnPlay;
    }

    public final Function0<Unit> getOnContactSales() {
        return this.onContactSales;
    }

    public final Function0<Unit> getOnContactSupport() {
        return this.onContactSupport;
    }

    public final Function0<Unit> getOnExplore() {
        return this.onExplore;
    }

    public final Function2<String, String, Unit> getOnManagePlayLink() {
        return this.onManagePlayLink;
    }

    public final Function2<String, String, Unit> getOnResubscribeOnPlay() {
        return this.onResubscribeOnPlay;
    }

    public final Function0<Unit> getOnRetryPricing() {
        return this.onRetryPricing;
    }

    public final Function0<Unit> getOnWebsite() {
        return this.onWebsite;
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageActions$Companion;", "", "<init>", "()V", "None", "Lcom/wispr/ui/payment/plan/PlanPageActions;", "getNone", "()Lcom/wispr/ui/payment/plan/PlanPageActions;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PlanPageActions getNone() {
            return PlanPageActions.None;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageMapper.java =====
package com.wispr.p010ui.payment.plan;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.extension.PlanExtensionKt;
import com.wispr.p010ui.payment.monetization.UpsellPolicy;
import com.wispr.p010ui.payment.plan.CurrentPlanAction;
import com.wispr.p010ui.payment.plan.PlanPageUiState;
import com.wispr.p010ui.payment.plan.PlanPricingState;
import com.wispr.p010ui.payment.plan.PlanTrailing;
import com.wispr.p010ui.payment.plan.SubscriptionOrigin;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.Plan;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionPackage;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J&\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u000bH\u0002JF\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002Ê\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0002¨\u0006)"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageMapper;", "", "<init>", "()V", "map", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState;", "pricing", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", DeviceDimensionProvider.KEY_LOCALE, "Ljava/util/Locale;", "freeContent", "Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "playContent", "origin", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Play;", "backendContent", "loaded", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "action", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "playLink", "Lcom/wispr/ui/payment/plan/PlayManageLink;", "orgContent", "kindOf", "Lcom/wispr/ui/payment/plan/CurrentPlanKind;", "backendDetail", "Lcom/wispr/ui/payment/plan/PlanDetail;", "toLink", "currentOnly", "kind", "trailing", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "detail", "showDivider", "", "label", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPageMapper {
    public static final int $stable = 0;
    public static final PlanPageMapper INSTANCE = new PlanPageMapper();

    private PlanPageMapper() {
    }

    private final PlanPageUiState.Content backendContent(PlanState.PlanLoaded loaded, CurrentPlanAction action, PlayManageLink playLink) {
        String str;
        CurrentPlanKind kindOf = kindOf(loaded);
        PlanTrailing planTrailing = kindOf == CurrentPlanKind.Student ? PlanTrailing.Free.INSTANCE : PlanTrailing.None.INSTANCE;
        PlanDetail backendDetail = loaded != null ? backendDetail(loaded) : null;
        boolean z = kindOf != CurrentPlanKind.Unknown;
        if (loaded == null || (str = loaded.getPlan()) == null) {
            str = "Pro";
        }
        return currentOnly(kindOf, planTrailing, backendDetail, action, z, str, playLink);
    }

    public static /* synthetic */ PlanPageUiState.Content backendContent$default(PlanPageMapper planPageMapper, PlanState.PlanLoaded planLoaded, CurrentPlanAction currentPlanAction, PlayManageLink playManageLink, int i, Object obj) {
        if ((i & 4) != 0) {
            playManageLink = null;
        }
        return planPageMapper.backendContent(planLoaded, currentPlanAction, playManageLink);
    }

    private final PlanDetail backendDetail(PlanState.PlanLoaded loaded) {
        if (loaded.isTrialing()) {
            Long trialEndsAtEpochSeconds = loaded.getTrialEndsAtEpochSeconds();
            if (trialEndsAtEpochSeconds != null) {
                return new PlanDetail(PlanDetailKind.TrialEnds, trialEndsAtEpochSeconds.longValue() * 1000);
            }
            return null;
        }
        Long renewsAtEpochSeconds = loaded.getRenewsAtEpochSeconds();
        if (renewsAtEpochSeconds == null) {
            return null;
        }
        return new PlanDetail(!loaded.getHasActiveStatus() || Intrinsics.m14858c(loaded.getCancelAtPeriodEnd(), Boolean.TRUE) ? PlanDetailKind.Ends : PlanDetailKind.Renews, renewsAtEpochSeconds.longValue() * 1000);
    }

    private final PlanPageUiState.Content currentOnly(CurrentPlanKind kind, PlanTrailing trailing, PlanDetail detail, CurrentPlanAction action, boolean showDivider, String label, PlayManageLink playLink) {
        return new PlanPageUiState.Content(new CurrentPlanCard(kind, trailing, detail, action, showDivider, label, playLink), null, PlanFooter.Website);
    }

    public static /* synthetic */ PlanPageUiState.Content currentOnly$default(PlanPageMapper planPageMapper, CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, String str, PlayManageLink playManageLink, int i, Object obj) {
        return planPageMapper.currentOnly(currentPlanKind, planTrailing, planDetail, currentPlanAction, z, str, (i & 64) != 0 ? null : playManageLink);
    }

    private final PlanPageUiState.Content freeContent(PlanState plan, PlanPricingState pricing, StoreEntitlement entitlement, Locale locale) {
        String str;
        PlanPricingState.Loaded loaded = pricing instanceof PlanPricingState.Loaded ? (PlanPricingState.Loaded) pricing : null;
        List<SubscriptionPackage> packages = loaded != null ? loaded.getPackages() : null;
        CurrentPlanKind currentPlanKind = CurrentPlanKind.Free;
        PlanTrailing.None none = PlanTrailing.None.INSTANCE;
        CurrentPlanAction.None none2 = CurrentPlanAction.None.INSTANCE;
        PlanState.PlanLoaded planLoaded = plan instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) plan : null;
        if (planLoaded == null || (str = planLoaded.getPlan()) == null) {
            str = PaymentRepository.DISPLAY_NAME_FREE;
        }
        return new PlanPageUiState.Content(new CurrentPlanCard(currentPlanKind, none, null, none2, false, str, null, 64, null), new UpgradeCard(UpgradeKind.Pro, pricing, packages != null ? PlanPricing.INSTANCE.startsAtMonthly(packages, locale) : null, UpsellPolicy.INSTANCE.isEligible(plan, entitlement) && packages != null), PlanFooter.Website);
    }

    private final CurrentPlanKind kindOf(PlanState.PlanLoaded loaded) {
        return (loaded == null || loaded.isBasic()) ? CurrentPlanKind.Pro : PlanExtensionKt.isStudentPlan(loaded.getPlanType()) ? CurrentPlanKind.Student : loaded.getPlanType() == Plan.Unknown ? CurrentPlanKind.Unknown : CurrentPlanKind.Pro;
    }

    private final PlanPageUiState.Content orgContent(PlanState.PlanLoaded loaded, PlayManageLink playLink) {
        boolean m14858c = Intrinsics.m14858c(loaded.getTier(), PaymentRepository.TIER_BUSINESS);
        return new PlanPageUiState.Content(new CurrentPlanCard(m14858c ? CurrentPlanKind.Growth : CurrentPlanKind.Enterprise, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, false, loaded.getPlan(), playLink), m14858c ? new UpgradeCard(UpgradeKind.Enterprise, PlanPricingState.Unavailable.INSTANCE, null, false) : null, PlanFooter.Support);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final PlanPageUiState.Content playContent(SubscriptionOrigin.Play origin, PlanPricingState pricing, Locale locale) {
        Plan plan;
        String str;
        Long valueOf;
        Long renewsAtEpochSeconds;
        Long l;
        PlanDetail planDetail;
        PlanDetail planDetail2;
        List<SubscriptionPackage> packages;
        PlanState.PlanLoaded plan2 = origin.getPlan();
        if (plan2 == null || (plan = plan2.getPlanType()) == null) {
            plan = Plan.Unknown;
        }
        PlanPricingState.Loaded loaded = pricing instanceof PlanPricingState.Loaded ? (PlanPricingState.Loaded) pricing : null;
        SubscriptionPackage packageFor = (loaded == null || (packages = loaded.getPackages()) == null) ? null : PlanPricing.INSTANCE.packageFor(origin.getEntitlement(), plan, packages);
        if (packageFor != null) {
            PlanPricing planPricing = PlanPricing.INSTANCE;
            str = planPricing.isAnnual(packageFor) ? planPricing.monthlyEquivalent(packageFor, locale) : packageFor.getLocalizedPrice();
        } else {
            str = null;
        }
        StoreEntitlement entitlement = origin.getEntitlement();
        if (entitlement == null || (valueOf = entitlement.getExpiresAtEpochMillis()) == null) {
            valueOf = (plan2 == null || (renewsAtEpochSeconds = plan2.getRenewsAtEpochSeconds()) == null) ? null : Long.valueOf(renewsAtEpochSeconds.longValue() * 1000);
        }
        if (plan2 != null) {
            PlanState.PlanLoaded planLoaded = plan2.isTrialing() ? plan2 : null;
            if (planLoaded != null) {
                l = planLoaded.getTrialEndsAtEpochSeconds();
                if (l == null) {
                    planDetail = new PlanDetail(PlanDetailKind.TrialEnds, l.longValue() * 1000);
                } else {
                    if (valueOf == null) {
                        planDetail2 = null;
                        StoreEntitlement entitlement2 = origin.getEntitlement();
                        String productId = entitlement2 != null ? entitlement2.getProductId() : null;
                        CurrentPlanKind kindOf = kindOf(plan2);
                        PlanTrailing monthlyPrice = str != null ? new PlanTrailing.MonthlyPrice(str) : PlanTrailing.None.INSTANCE;
                        CurrentPlanAction cancelOnPlay = origin.getWillRenew() ? new CurrentPlanAction.CancelOnPlay(productId) : new CurrentPlanAction.ResubscribeOnPlay(productId);
                        if (plan2 != null || (r0 = plan2.getPlan()) == null) {
                            String str2 = "Pro";
                        }
                        return currentOnly$default(this, kindOf, monthlyPrice, planDetail2, cancelOnPlay, true, str2, null, 64, null);
                    }
                    planDetail = !origin.getWillRenew() ? new PlanDetail(PlanDetailKind.Expires, valueOf.longValue()) : (packageFor == null || !PlanPricing.INSTANCE.isAnnual(packageFor)) ? packageFor != null ? new PlanDetail(PlanDetailKind.BilledMonthly, valueOf.longValue()) : new PlanDetail(PlanDetailKind.Renews, valueOf.longValue()) : new PlanDetail(PlanDetailKind.BilledAnnually, valueOf.longValue());
                }
                planDetail2 = planDetail;
                StoreEntitlement entitlement22 = origin.getEntitlement();
                if (entitlement22 != null) {
                }
                CurrentPlanKind kindOf2 = kindOf(plan2);
                PlanTrailing monthlyPrice2 = str != null ? new PlanTrailing.MonthlyPrice(str) : PlanTrailing.None.INSTANCE;
                CurrentPlanAction cancelOnPlay2 = origin.getWillRenew() ? new CurrentPlanAction.CancelOnPlay(productId) : new CurrentPlanAction.ResubscribeOnPlay(productId);
                if (plan2 != null) {
                }
                String str22 = "Pro";
                return currentOnly$default(this, kindOf2, monthlyPrice2, planDetail2, cancelOnPlay2, true, str22, null, 64, null);
            }
        }
        l = null;
        if (l == null) {
        }
        planDetail2 = planDetail;
        StoreEntitlement entitlement222 = origin.getEntitlement();
        if (entitlement222 != null) {
        }
        CurrentPlanKind kindOf22 = kindOf(plan2);
        PlanTrailing monthlyPrice22 = str != null ? new PlanTrailing.MonthlyPrice(str) : PlanTrailing.None.INSTANCE;
        CurrentPlanAction cancelOnPlay22 = origin.getWillRenew() ? new CurrentPlanAction.CancelOnPlay(productId) : new CurrentPlanAction.ResubscribeOnPlay(productId);
        if (plan2 != null) {
        }
        String str222 = "Pro";
        return currentOnly$default(this, kindOf22, monthlyPrice22, planDetail2, cancelOnPlay22, true, str222, null, 64, null);
    }

    private final PlayManageLink toLink(StoreEntitlement storeEntitlement) {
        if (storeEntitlement != null) {
            return new PlayManageLink(storeEntitlement.getProductId());
        }
        return null;
    }

    public final PlanPageUiState map(PlanState plan, PlanPricingState pricing, StoreEntitlement entitlement, Locale locale) {
        plan.getClass();
        pricing.getClass();
        locale.getClass();
        SubscriptionOrigin resolve = SubscriptionOrigin.INSTANCE.resolve(plan, entitlement);
        if (Intrinsics.m14858c(resolve, SubscriptionOrigin.Unresolved.INSTANCE)) {
            return PlanPageUiState.Loading.INSTANCE;
        }
        if (resolve instanceof SubscriptionOrigin.Basic) {
            return freeContent(((SubscriptionOrigin.Basic) resolve).getPlan(), pricing, entitlement, locale);
        }
        if (resolve instanceof SubscriptionOrigin.Org) {
            SubscriptionOrigin.Org org2 = (SubscriptionOrigin.Org) resolve;
            return orgContent(org2.getPlan(), toLink(org2.getPlayEntitlement()));
        }
        if (resolve instanceof SubscriptionOrigin.Desktop) {
            SubscriptionOrigin.Desktop desktop = (SubscriptionOrigin.Desktop) resolve;
            return backendContent(desktop.getPlan(), CurrentPlanAction.ManageOnDesktop.INSTANCE, toLink(desktop.getPlayEntitlement()));
        }
        if (resolve instanceof SubscriptionOrigin.Play) {
            return playContent((SubscriptionOrigin.Play) resolve, pricing, locale);
        }
        if (resolve instanceof SubscriptionOrigin.AppStore) {
            return backendContent$default(this, ((SubscriptionOrigin.AppStore) resolve).getPlan(), CurrentPlanAction.ManageInAppStore.INSTANCE, null, 4, null);
        }
        if (resolve instanceof SubscriptionOrigin.OtherStore) {
            SubscriptionOrigin.OtherStore otherStore = (SubscriptionOrigin.OtherStore) resolve;
            return backendContent$default(this, otherStore.getPlan(), otherStore.getPromotional() ? CurrentPlanAction.None.INSTANCE : CurrentPlanAction.ManageElsewhere.INSTANCE, null, 4, null);
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageUiState.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageUiState;", "", "Loading", "Content", "Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "Lcom/wispr/ui/payment/plan/PlanPageUiState$Loading;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface PlanPageUiState {

    @Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\u0002\b\u001d¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", "current", "Lcom/wispr/ui/payment/plan/CurrentPlanCard;", WordLimitSheetKind.CTA_UPGRADE, "Lcom/wispr/ui/payment/plan/UpgradeCard;", "footer", "Lcom/wispr/ui/payment/plan/PlanFooter;", "<init>", "(Lcom/wispr/ui/payment/plan/CurrentPlanCard;Lcom/wispr/ui/payment/plan/UpgradeCard;Lcom/wispr/ui/payment/plan/PlanFooter;)V", "getCurrent", "()Lcom/wispr/ui/payment/plan/CurrentPlanCard;", "getUpgrade", "()Lcom/wispr/ui/payment/plan/UpgradeCard;", "getFooter", "()Lcom/wispr/ui/payment/plan/PlanFooter;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Content implements PlanPageUiState {
        public static final int $stable = 0;
        private final CurrentPlanCard current;
        private final PlanFooter footer;
        private final UpgradeCard upgrade;

        public Content(CurrentPlanCard currentPlanCard, UpgradeCard upgradeCard, PlanFooter planFooter) {
            currentPlanCard.getClass();
            planFooter.getClass();
            this.current = currentPlanCard;
            this.upgrade = upgradeCard;
            this.footer = planFooter;
        }

        public static /* synthetic */ Content copy$default(Content content, CurrentPlanCard currentPlanCard, UpgradeCard upgradeCard, PlanFooter planFooter, int i, Object obj) {
            if ((i & 1) != 0) {
                currentPlanCard = content.current;
            }
            if ((i & 2) != 0) {
                upgradeCard = content.upgrade;
            }
            if ((i & 4) != 0) {
                planFooter = content.footer;
            }
            return content.copy(currentPlanCard, upgradeCard, planFooter);
        }

        /* renamed from: component1, reason: from getter */
        public final CurrentPlanCard getCurrent() {
            return this.current;
        }

        /* renamed from: component2, reason: from getter */
        public final UpgradeCard getUpgrade() {
            return this.upgrade;
        }

        /* renamed from: component3, reason: from getter */
        public final PlanFooter getFooter() {
            return this.footer;
        }

        public final Content copy(CurrentPlanCard current, UpgradeCard upgrade, PlanFooter footer) {
            current.getClass();
            footer.getClass();
            return new Content(current, upgrade, footer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m14858c(this.current, content.current) && Intrinsics.m14858c(this.upgrade, content.upgrade) && this.footer == content.footer;
        }

        public final CurrentPlanCard getCurrent() {
            return this.current;
        }

        public final PlanFooter getFooter() {
            return this.footer;
        }

        public final UpgradeCard getUpgrade() {
            return this.upgrade;
        }

        public int hashCode() {
            int hashCode = this.current.hashCode() * 31;
            UpgradeCard upgradeCard = this.upgrade;
            return this.footer.hashCode() + ((hashCode + (upgradeCard == null ? 0 : upgradeCard.hashCode())) * 31);
        }

        public String toString() {
            return "Content(current=" + this.current + ", upgrade=" + this.upgrade + ", footer=" + this.footer + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageUiState$Loading;", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements PlanPageUiState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 1707320632;
        }

        public String toString() {
            return "Loading";
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageUiStateKt.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"MILLIS_PER_SECOND", "", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPageUiStateKt {
    private static final long MILLIS_PER_SECOND = 1000;
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel$loadPricing$1.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.p010ui.payment.plan.PlanPricingState;
import com.wispr.payment.subscription.OfferingsResult;
import com.wispr.payment.subscription.SubscriptionPackage;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.util.FlowLoggerKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanPageViewModel$loadPricing$1", m19201f = "PlanPageViewModel.kt", m19202l = {72}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanPageViewModel$loadPricing$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14806d;

    /* renamed from: e */
    public final /* synthetic */ PlanPageViewModel f14807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanPageViewModel$loadPricing$1(PlanPageViewModel planPageViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14807e = planPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanPageViewModel$loadPricing$1(this.f14807e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlanPageViewModel$loadPricing$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SubscriptionsClient subscriptionsClient;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14806d;
        PlanPageViewModel planPageViewModel = this.f14807e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            subscriptionsClient = planPageViewModel.subscriptionsClient;
            this.f14806d = 1;
            obj = subscriptionsClient.getOfferings("default", this);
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
        OfferingsResult offeringsResult = (OfferingsResult) obj;
        Objects.checkIndex(0, 3);
        if (offeringsResult != null) {
            if (offeringsResult instanceof OfferingsResult.Loaded) {
                List<SubscriptionPackage> packages = ((OfferingsResult.Loaded) offeringsResult).getPackages();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : packages) {
                    SubscriptionPackage subscriptionPackage = (SubscriptionPackage) obj2;
                    if (Intrinsics.m14858c(subscriptionPackage.getPackageId(), "$rc_monthly") || Intrinsics.m14858c(subscriptionPackage.getPackageId(), "$rc_annual")) {
                        arrayList.add(obj2);
                    }
                }
                mutableStateFlow2 = planPageViewModel._pricing;
                mutableStateFlow2.setValue(arrayList.isEmpty() ? PlanPricingState.Unavailable.INSTANCE : new PlanPricingState.Loaded(arrayList));
            } else if (offeringsResult instanceof OfferingsResult.Failed) {
                FlowLoggerKt.loge$default("PlanPageViewModel", db0.m9159i("Plan page pricing load failed: ", ((OfferingsResult.Failed) offeringsResult).getMessage()), (Throwable) null, 4, (Object) null);
                mutableStateFlow = planPageViewModel._pricing;
                mutableStateFlow.setValue(PlanPricingState.Unavailable.INSTANCE);
            }
            return Unit.f27308a;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel$onPageShown$1$plan$1.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.payment.repository.PlanState;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/repository/PlanState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanPageViewModel$onPageShown$1$plan$1", m19201f = "PlanPageViewModel.kt", m19202l = {114}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
final class PlanPageViewModel$onPageShown$1$plan$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PlanState>, Object> {

    /* renamed from: d */
    public int f14810d;

    /* renamed from: e */
    public final /* synthetic */ PlanPageViewModel f14811e;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "Lcom/wispr/payment/repository/PlanState;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.payment.plan.PlanPageViewModel$onPageShown$1$plan$1$1", m19201f = "PlanPageViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.payment.plan.PlanPageViewModel$onPageShown$1$plan$1$1 */
    final class C21671 extends SuspendLambda implements Function2<PlanState, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public /* synthetic */ Object f14812d;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            C21671 c21671 = new C21671(2, nv0Var);
            c21671.f14812d = obj;
            return c21671;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21671) create((PlanState) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PlanState planState = (PlanState) this.f14812d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(!(planState instanceof PlanState.PlanLoading));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanPageViewModel$onPageShown$1$plan$1(PlanPageViewModel planPageViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14811e = planPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanPageViewModel$onPageShown$1$plan$1(this.f14811e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlanPageViewModel$onPageShown$1$plan$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlow stateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14810d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        stateFlow = this.f14811e.planState;
        C21671 c21671 = new C21671(2, null);
        this.f14810d = 1;
        Object m15477t = FlowKt.m15477t(stateFlow, c21671, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel$onPageShown$1.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.payment.repository.PlanState;
import com.wispr.shared.analytics.AnalyticsEvent;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanPageViewModel$onPageShown$1", m19201f = "PlanPageViewModel.kt", m19202l = {113}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanPageViewModel$onPageShown$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14808d;

    /* renamed from: e */
    public final /* synthetic */ PlanPageViewModel f14809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanPageViewModel$onPageShown$1(PlanPageViewModel planPageViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14809e = planPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanPageViewModel$onPageShown$1(this.f14809e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlanPageViewModel$onPageShown$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnalyticsInteractor analyticsInteractor;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14808d;
        PlanPageViewModel planPageViewModel = this.f14809e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            PlanPageViewModel$onPageShown$1$plan$1 planPageViewModel$onPageShown$1$plan$1 = new PlanPageViewModel$onPageShown$1$plan$1(planPageViewModel, null);
            this.f14808d = 1;
            obj = TimeoutKt.m15383c(10000L, planPageViewModel$onPageShown$1$plan$1, this);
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
        PlanState planState = (PlanState) obj;
        analyticsInteractor = planPageViewModel.analyticsInteractor;
        Pair pair = new Pair("page", MonetizationViewModel.ENTRY_PLAN_PAGE);
        PlanState.PlanLoaded planLoaded = planState instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) planState : null;
        if (planLoaded == null || (str = planLoaded.getPlan()) == null) {
            str = "unknown";
        }
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.MonetizationEvent.PageView(C3248c.m14838f(pair, new Pair("plan_type", str))), null, null, null, null, 30, null);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel$uiState$1.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import java.util.Locale;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState;", "pricing", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanPageViewModel$uiState$1", m19201f = "PlanPageViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanPageViewModel$uiState$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public /* synthetic */ PlanState f14813d;

    /* renamed from: e */
    public /* synthetic */ PlanPricingState f14814e;

    /* renamed from: i */
    public /* synthetic */ StoreEntitlement f14815i;

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PlanPageViewModel$uiState$1 planPageViewModel$uiState$1 = new PlanPageViewModel$uiState$1(4, (nv0) obj4);
        planPageViewModel$uiState$1.f14813d = (PlanState) obj;
        planPageViewModel$uiState$1.f14814e = (PlanPricingState) obj2;
        planPageViewModel$uiState$1.f14815i = (StoreEntitlement) obj3;
        return planPageViewModel$uiState$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PlanState planState = this.f14813d;
        PlanPricingState planPricingState = this.f14814e;
        StoreEntitlement storeEntitlement = this.f14815i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        PlanPageMapper planPageMapper = PlanPageMapper.INSTANCE;
        Locale locale = Locale.getDefault();
        locale.getClass();
        return planPageMapper.map(planState, planPricingState, storeEntitlement, locale);
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.p010ui.payment.plan.PlanPageUiState;
import com.wispr.p010ui.payment.plan.PlanPricingState;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.SubscriptionsClient;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dp6;
import p000.fp6;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00158\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPageViewModel;", "Ldp6;", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "purchaseInteractor", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "subscriptionsClient", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/payment/interactor/PurchaseInteractor;Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "loadPricing", "()V", "onPageResumed", "onPageShown", "Lcom/wispr/payment/repository/PaymentRepository;", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/payment/repository/PlanState;", "planState", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "_pricing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "pricing", "getPricing", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", "uiState", "getUiState", "Lkotlinx/coroutines/Job;", "loadJob", "Lkotlinx/coroutines/Job;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPageViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<PlanPricingState> _pricing;
    private final AnalyticsInteractor analyticsInteractor;
    private Job loadJob;
    private final PaymentRepository paymentRepository;
    private final StateFlow<PlanState> planState;
    private final StateFlow<PlanPricingState> pricing;
    private final PurchaseInteractor purchaseInteractor;
    private final SubscriptionsClient subscriptionsClient;
    private final StateFlow<PlanPageUiState> uiState;

    public PlanPageViewModel(PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor, SubscriptionsClient subscriptionsClient, AnalyticsInteractor analyticsInteractor) {
        paymentRepository.getClass();
        purchaseInteractor.getClass();
        subscriptionsClient.getClass();
        analyticsInteractor.getClass();
        this.paymentRepository = paymentRepository;
        this.purchaseInteractor = purchaseInteractor;
        this.subscriptionsClient = subscriptionsClient;
        this.analyticsInteractor = analyticsInteractor;
        StateFlow<PlanState> userPlanStateFlow = paymentRepository.getUserPlanStateFlow();
        this.planState = userPlanStateFlow;
        MutableStateFlow<PlanPricingState> m15518a = StateFlowKt.m15518a(PlanPricingState.Loading.INSTANCE);
        this._pricing = m15518a;
        this.pricing = m15518a;
        this.uiState = FlowKt.m15455G(FlowKt.m15464g(userPlanStateFlow, m15518a, purchaseInteractor.getStoreEntitlement(), new PlanPageViewModel$uiState$1(4, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), PlanPageUiState.Loading.INSTANCE);
        loadPricing();
    }

    public final StateFlow<PlanPricingState> getPricing() {
        return this.pricing;
    }

    public final StateFlow<PlanPageUiState> getUiState() {
        return this.uiState;
    }

    public final void loadPricing() {
        Job job = this.loadJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this._pricing.setValue(PlanPricingState.Loading.INSTANCE);
        this.loadJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new PlanPageViewModel$loadPricing$1(this, null), 3);
    }

    public final void onPageResumed() {
        this.paymentRepository.refreshIfStale(30000L);
        this.purchaseInteractor.refreshEntitlementIfStale();
    }

    public final void onPageShown() {
        this.paymentRepository.refreshIfStale(30000L);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new PlanPageViewModel$onPageShown$1(this, null), 3);
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModelKt.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m14736d2 = {"TAG", "", "PLAN_RESOLVE_TIMEOUT_MS", "", "PLAN_PAGE_REFRESH_MAX_AGE_MS", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPageViewModelKt {
    private static final long PLAN_PAGE_REFRESH_MAX_AGE_MS = 30000;
    private static final long PLAN_RESOLVE_TIMEOUT_MS = 10000;
    private static final String TAG = "PlanPageViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel_Factory.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.SubscriptionsClient;
import p000.xw4;

/* loaded from: classes3.dex */
public final class PlanPageViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 subscriptionsClientProvider;

    private PlanPageViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        this.paymentRepositoryProvider = xw4Var;
        this.purchaseInteractorProvider = xw4Var2;
        this.subscriptionsClientProvider = xw4Var3;
        this.analyticsInteractorProvider = xw4Var4;
    }

    public static PlanPageViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        return new PlanPageViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4);
    }

    public static PlanPageViewModel newInstance(PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor, SubscriptionsClient subscriptionsClient, AnalyticsInteractor analyticsInteractor) {
        return new PlanPageViewModel(paymentRepository, purchaseInteractor, subscriptionsClient, analyticsInteractor);
    }

    @Override // p000.yw4
    public PlanPageViewModel get() {
        return newInstance((PaymentRepository) this.paymentRepositoryProvider.get(), (PurchaseInteractor) this.purchaseInteractorProvider.get(), (SubscriptionsClient) this.subscriptionsClientProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel_HiltModules.java =====
package com.wispr.p010ui.payment.plan;

import p000.dp6;

/* loaded from: classes3.dex */
public final class PlanPageViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(PlanPageViewModel planPageViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private PlanPageViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.payment.plan;

/* loaded from: classes3.dex */
public final class PlanPageViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static PlanPageViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.plan.PlanPageViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.p010ui.payment.plan.PlanPageViewModel_HiltModules;
import p000.gl4;
import p000.xw4;

/* loaded from: classes3.dex */
public final class PlanPageViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static PlanPageViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return gl4.f19469a;
    }

    public static boolean provide() {
        return PlanPageViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPageViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.payment.plan;

/* loaded from: classes3.dex */
public final class PlanPageViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static PlanPageViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.plan.PlanPageViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPricing.java =====
package com.wispr.p010ui.payment.plan;

import com.revenuecat.purchases.common.Constants;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.extension.PlanExtensionKt;
import com.wispr.payment.repository.Plan;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionPackage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.u55;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u0004\u0018\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\b\u001a\u00020\tJ(\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPricing;", "", "<init>", "()V", "monthlyEquivalent", "", "annual", "Lcom/wispr/payment/subscription/SubscriptionPackage;", DeviceDimensionProvider.KEY_LOCALE, "Ljava/util/Locale;", "startsAtMonthly", "packages", "", "packageFor", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "planType", "Lcom/wispr/payment/repository/Plan;", "isAnnual", "", "pkg", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPricing {
    public static final int $stable = 0;
    public static final PlanPricing INSTANCE = new PlanPricing();

    private PlanPricing() {
    }

    public final boolean isAnnual(SubscriptionPackage pkg) {
        pkg.getClass();
        String billingPeriodIso = pkg.getBillingPeriodIso();
        return (billingPeriodIso != null && C3328d.m15213t(billingPeriodIso, "P1Y", false)) || Intrinsics.m14858c(billingPeriodIso, "P12M") || Intrinsics.m14858c(pkg.getPackageId(), "$rc_annual");
    }

    public final String monthlyEquivalent(SubscriptionPackage annual, Locale locale) {
        Object m14747a;
        annual.getClass();
        locale.getClass();
        if (annual.getPriceAmountMicros() > 0) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a = Currency.getInstance(annual.getCurrencyCode());
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            Currency currency = (Currency) m14747a;
            if (currency != null) {
                int defaultFractionDigits = currency.getDefaultFractionDigits();
                if (defaultFractionDigits < 0) {
                    defaultFractionDigits = 0;
                }
                BigDecimal divide = BigDecimal.valueOf(annual.getPriceAmountMicros()).divide(BigDecimal.valueOf(1000000L)).divide(BigDecimal.valueOf(12L), defaultFractionDigits, RoundingMode.HALF_EVEN);
                boolean z = divide.stripTrailingZeros().scale() <= 0;
                NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
                currencyInstance.setCurrency(currency);
                currencyInstance.setMaximumFractionDigits(defaultFractionDigits);
                currencyInstance.setMinimumFractionDigits(z ? 0 : defaultFractionDigits);
                return currencyInstance.format(divide);
            }
        }
        return null;
    }

    public final SubscriptionPackage packageFor(StoreEntitlement entitlement, Plan planType, List<SubscriptionPackage> packages) {
        String str;
        Object obj;
        planType.getClass();
        packages.getClass();
        Object obj2 = null;
        String productId = entitlement != null ? entitlement.getProductId() : null;
        if (productId != null) {
            String m15184c0 = StringsKt.m15184c0(productId, ':');
            String productPlanIdentifier = entitlement.getProductPlanIdentifier();
            if (productPlanIdentifier != null && !StringsKt.m15162G(productId, ':')) {
                productId = AbstractC2387g.m11482d(m15184c0, Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR, productPlanIdentifier);
            }
            Iterator<T> it = packages.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((SubscriptionPackage) obj).getProductId(), productId)) {
                    break;
                }
            }
            SubscriptionPackage subscriptionPackage = (SubscriptionPackage) obj;
            if (subscriptionPackage != null) {
                return subscriptionPackage;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : packages) {
                if (StringsKt.m15184c0(((SubscriptionPackage) obj3).getProductId(), ':').equals(m15184c0)) {
                    arrayList.add(obj3);
                }
            }
            SubscriptionPackage subscriptionPackage2 = (SubscriptionPackage) CollectionsKt.m14776g0(arrayList);
            if (subscriptionPackage2 != null) {
                return subscriptionPackage2;
            }
        }
        if (PlanExtensionKt.isYearly(planType)) {
            str = "$rc_annual";
        } else {
            if (PlanExtensionKt.isWeekly(planType)) {
                return null;
            }
            str = "$rc_monthly";
        }
        Iterator<T> it2 = packages.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.m14858c(((SubscriptionPackage) next).getPackageId(), str)) {
                obj2 = next;
                break;
            }
        }
        return (SubscriptionPackage) obj2;
    }

    public final String startsAtMonthly(List<SubscriptionPackage> packages, Locale locale) {
        Object obj;
        Object obj2;
        String monthlyEquivalent;
        packages.getClass();
        locale.getClass();
        Iterator<T> it = packages.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.m14858c(((SubscriptionPackage) obj).getPackageId(), "$rc_annual")) {
                break;
            }
        }
        SubscriptionPackage subscriptionPackage = (SubscriptionPackage) obj;
        Iterator<T> it2 = packages.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (Intrinsics.m14858c(((SubscriptionPackage) obj2).getPackageId(), "$rc_monthly")) {
                break;
            }
        }
        SubscriptionPackage subscriptionPackage2 = (SubscriptionPackage) obj2;
        if (subscriptionPackage != null && (monthlyEquivalent = INSTANCE.monthlyEquivalent(subscriptionPackage, locale)) != null) {
            return monthlyEquivalent;
        }
        if (subscriptionPackage2 != null) {
            return subscriptionPackage2.getLocalizedPrice();
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPricingKt.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0003"}, m14736d2 = {"MICROS_PER_UNIT", "", "MONTHS_PER_YEAR", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanPricingKt {
    private static final long MICROS_PER_UNIT = 1000000;
    private static final long MONTHS_PER_YEAR = 12;
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanPricingState.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.payment.subscription.SubscriptionPackage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPricingState;", "", "Loading", "Loaded", "Unavailable", "Lcom/wispr/ui/payment/plan/PlanPricingState$Loaded;", "Lcom/wispr/ui/payment/plan/PlanPricingState$Loading;", "Lcom/wispr/ui/payment/plan/PlanPricingState$Unavailable;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface PlanPricingState {

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPricingState$Loaded;", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "packages", "", "Lcom/wispr/payment/subscription/SubscriptionPackage;", "<init>", "(Ljava/util/List;)V", "getPackages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loaded implements PlanPricingState {
        public static final int $stable = 8;
        private final List<SubscriptionPackage> packages;

        public Loaded(List<SubscriptionPackage> list) {
            list.getClass();
            this.packages = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Loaded copy$default(Loaded loaded, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = loaded.packages;
            }
            return loaded.copy(list);
        }

        public final List<SubscriptionPackage> component1() {
            return this.packages;
        }

        public final Loaded copy(List<SubscriptionPackage> packages) {
            packages.getClass();
            return new Loaded(packages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaded) && Intrinsics.m14858c(this.packages, ((Loaded) other).packages);
        }

        public final List<SubscriptionPackage> getPackages() {
            return this.packages;
        }

        public int hashCode() {
            return this.packages.hashCode();
        }

        public String toString() {
            return xp5.m20981m("Loaded(packages=", ")", this.packages);
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPricingState$Loading;", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements PlanPricingState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -1979632419;
        }

        public String toString() {
            return "Loading";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanPricingState$Unavailable;", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unavailable implements PlanPricingState {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unavailable);
        }

        public int hashCode() {
            return 1891726193;
        }

        public String toString() {
            return "Unavailable";
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanScreenKt$PlanScreen$1$1.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanScreenKt$PlanScreen$1$1", m19201f = "PlanScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanScreenKt$PlanScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ PlanPageViewModel f14816d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanScreenKt$PlanScreen$1$1(PlanPageViewModel planPageViewModel, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14816d = planPageViewModel;
        this.f14817e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanScreenKt$PlanScreen$1$1(this.f14816d, this.f14817e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlanScreenKt$PlanScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean PlanScreen$lambda$6;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        uy3 uy3Var = this.f14817e;
        PlanScreen$lambda$6 = PlanScreenKt.PlanScreen$lambda$6(uy3Var);
        if (!PlanScreen$lambda$6) {
            PlanScreenKt.PlanScreen$lambda$7(uy3Var, true);
            this.f14816d.onPageShown();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanScreenKt$PlanScreen$2$1.java =====
package com.wispr.p010ui.payment.plan;

import android.content.Context;
import com.wispr.p010ui.payment.monetization.ExploreOutcome;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C0659bu;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanScreenKt$PlanScreen$2$1", m19201f = "PlanScreen.kt", m19202l = {133}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanScreenKt$PlanScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14818d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14819e;

    /* renamed from: i */
    public final /* synthetic */ Context f14820i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanScreenKt$PlanScreen$2$1(MonetizationViewModel monetizationViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14819e = monetizationViewModel;
        this.f14820i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanScreenKt$PlanScreen$2$1(this.f14819e, this.f14820i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PlanScreenKt$PlanScreen$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14818d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<ExploreOutcome> exploreOutcome = this.f14819e.getExploreOutcome();
            C0659bu c0659bu = new C0659bu(3);
            c0659bu.f8176e = this.f14820i;
            VarHandle.storeStoreFence();
            this.f14818d = 1;
            if (exploreOutcome.collect(c0659bu, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/payment/plan/PlanScreenKt$PlanScreen$4$1.java =====
package com.wispr.p010ui.payment.plan;

import android.content.Context;
import android.widget.Toast;
import com.wispr.p010ui.payment.monetization.ExploreOutcome;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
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
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.plan.PlanScreenKt$PlanScreen$4$1", m19201f = "PlanScreen.kt", m19202l = {154}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PlanScreenKt$PlanScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ Context f14821A;

    /* renamed from: d */
    public int f14822d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14823e;

    /* renamed from: i */
    public final /* synthetic */ MonetizationViewModel f14824i;

    /* renamed from: v */
    public final /* synthetic */ String f14825v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f14826w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanScreenKt$PlanScreen$4$1(boolean z, MonetizationViewModel monetizationViewModel, String str, uy3 uy3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14823e = z;
        this.f14824i = monetizationViewModel;
        this.f14825v = str;
        this.f14826w = uy3Var;
        this.f14821A = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PlanScreenKt$PlanScreen$4$1(this.f14823e, this.f14824i, this.f14825v, this.f14826w, this.f14821A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlanScreenKt$PlanScreen$4$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean PlanScreen$lambda$12;
        Integer num;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14822d;
        uy3 uy3Var = this.f14826w;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.f14823e) {
                PlanScreen$lambda$12 = PlanScreenKt.PlanScreen$lambda$12(uy3Var);
                if (!PlanScreen$lambda$12) {
                    this.f14822d = 1;
                    obj = this.f14824i.autoOpenPaywall(this.f14825v, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        PlanScreenKt.PlanScreen$lambda$13(uy3Var, true);
        num = PlanScreenKt.toastMessage((ExploreOutcome) obj);
        if (num != null) {
            Toast.makeText(this.f14821A, num.intValue(), 0).show();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanScreenKt$PlanScreen$actions$1$2.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class PlanScreenKt$PlanScreen$actions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((PlanPageViewModel) this.receiver).loadPricing();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanScreenKt.java =====
package com.wispr.p010ui.payment.plan;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.AccentButtonKt;
import com.wispr.design.components.AccentButtonStyle;
import com.wispr.design.components.LinkFooterTextKt;
import com.wispr.design.components.LinkTextKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.design.components.PlanCardActionTextKt;
import com.wispr.design.components.PlanCardKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.extension.DateFormatExtensionKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.payment.monetization.ExploreOutcome;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.paywall.PaywallHostKt;
import com.wispr.p010ui.payment.plan.CurrentPlanAction;
import com.wispr.p010ui.payment.plan.PlanPageUiState;
import com.wispr.p010ui.payment.plan.PlanPricingState;
import com.wispr.p010ui.payment.plan.PlanTrailing;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.p010ui.view.PurpleTextButtonKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.SubscriptionPackage;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC3839wo;
import p000.C2394g6;
import p000.C2428h3;
import p000.C3198ji;
import p000.C3423m6;
import p000.C3555pf;
import p000.C3570pu;
import p000.C3583q6;
import p000.C3665s4;
import p000.C3724tn;
import p000.C3916yp;
import p000.a84;
import p000.ae1;
import p000.av3;
import p000.be1;
import p000.cd4;
import p000.ec3;
import p000.ec4;
import p000.f20;
import p000.f35;
import p000.fl0;
import p000.fl4;
import p000.g26;
import p000.gj4;
import p000.gl0;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.hl4;
import p000.i13;
import p000.ib2;
import p000.il4;
import p000.jl4;
import p000.kl4;
import p000.li4;
import p000.ll4;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.oh3;
import p000.ol0;
import p000.p02;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.r74;
import p000.ra0;
import p000.rl0;
import p000.t05;
import p000.ta6;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.ua6;
import p000.uc0;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.vd3;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z94;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0003¢\u0006\u0004\b\u0002\u0010\u0003\u001aM\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\u0007*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010\"\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010)\u001a\u00020\u0001*\u00020(H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,2\u0006\u0010+\u001a\u00020(H\u0003¢\u0006\u0004\b-\u0010.\u001a\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H\u0003¢\u0006\u0004\b1\u00102\u001a)\u00108\u001a\u0002072\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u00109\u001a[\u0010B\u001a\u0002072\u0006\u0010+\u001a\u00020(2\u0006\u0010;\u001a\u00020:2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bB\u0010C\u001a\u000f\u0010D\u001a\u00020\u0007H\u0003¢\u0006\u0004\bD\u0010E\u001a\u000f\u0010F\u001a\u00020\u0007H\u0003¢\u0006\u0004\bF\u0010E\u001a\u000f\u0010G\u001a\u00020\u0007H\u0003¢\u0006\u0004\bG\u0010E\u001a\u000f\u0010H\u001a\u00020\u0007H\u0003¢\u0006\u0004\bH\u0010E\u001a\u000f\u0010I\u001a\u00020\u0007H\u0003¢\u0006\u0004\bI\u0010E\u001a\u000f\u0010J\u001a\u00020\u0007H\u0003¢\u0006\u0004\bJ\u0010E\u001a\u000f\u0010K\u001a\u00020\u0007H\u0003¢\u0006\u0004\bK\u0010E\u001a\u000f\u0010L\u001a\u00020\u0007H\u0003¢\u0006\u0004\bL\u0010E\u001a\u000f\u0010M\u001a\u00020\u0007H\u0003¢\u0006\u0004\bM\u0010E\u001a\u000f\u0010N\u001a\u00020\u0007H\u0003¢\u0006\u0004\bN\u0010E\u001a\u000f\u0010O\u001a\u00020\u0007H\u0003¢\u0006\u0004\bO\u0010E\u001a\u000f\u0010P\u001a\u00020\u0007H\u0003¢\u0006\u0004\bP\u0010E\u001a\u000f\u0010Q\u001a\u00020\u0007H\u0003¢\u0006\u0004\bQ\u0010E\u001a\u000f\u0010R\u001a\u00020\u0007H\u0003¢\u0006\u0004\bR\u0010E\u001a\u000f\u0010S\u001a\u00020\u0007H\u0003¢\u0006\u0004\bS\u0010E\u001a\u000f\u0010T\u001a\u00020\u0007H\u0003¢\u0006\u0004\bT\u0010E\u001a\u000f\u0010U\u001a\u00020\u0007H\u0003¢\u0006\u0004\bU\u0010E\u001a\u000f\u0010V\u001a\u00020\u0007H\u0003¢\u0006\u0004\bV\u0010E\u001a\u000f\u0010W\u001a\u00020\u0007H\u0003¢\u0006\u0004\bW\u0010E\u001a\u000f\u0010X\u001a\u00020\u0007H\u0003¢\u0006\u0004\bX\u0010E\"\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[\"\u0014\u0010]\u001a\u00020\\8\u0002X\u0082T¢\u0006\u0006\n\u0004\b]\u0010^\"\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020_0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006g²\u0006\f\u0010b\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010c\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010d\u001a\u00020\\8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010e\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/ExploreOutcome;", "", "toastMessage", "(Lcom/wispr/ui/payment/monetization/ExploreOutcome;)Ljava/lang/Integer;", "", "source", "Lkotlin/Function0;", "", "onBackClick", "Lav3;", "modifier", "", "autoOpenPaywall", "Lcom/wispr/ui/payment/plan/PlanPageViewModel;", "planPageViewModel", "Lcom/wispr/ui/payment/monetization/MonetizationViewModel;", "monetizationViewModel", "PlanScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lav3;ZLcom/wispr/ui/payment/plan/PlanPageViewModel;Lcom/wispr/ui/payment/monetization/MonetizationViewModel;Lyo0;II)V", "Lcom/wispr/ui/payment/plan/PlanPageUiState;", "state", "Lcom/wispr/ui/payment/plan/PlanPageActions;", "actions", "exploreBusy", "PlanContent", "(Lcom/wispr/ui/payment/plan/PlanPageUiState;Lcom/wispr/ui/payment/plan/PlanPageActions;Lav3;ZLyo0;II)V", "Lcom/wispr/ui/payment/plan/CurrentPlanCard;", "card", "CurrentPlanCardView", "(Lcom/wispr/ui/payment/plan/CurrentPlanCard;Lcom/wispr/ui/payment/plan/PlanPageActions;Lyo0;I)V", "Lrl0;", "CurrentPlanActionSlot", "(Lrl0;Lcom/wispr/ui/payment/plan/CurrentPlanCard;Lcom/wispr/ui/payment/plan/PlanPageActions;Lyo0;I)V", "Lcom/wispr/ui/payment/plan/UpgradeCard;", "UpgradeCardView", "(Lcom/wispr/ui/payment/plan/UpgradeCard;Lcom/wispr/ui/payment/plan/PlanPageActions;ZLyo0;I)V", "Lcom/wispr/ui/payment/plan/PlanFooter;", "footer", "PlanFooterView", "(Lcom/wispr/ui/payment/plan/PlanFooter;Lcom/wispr/ui/payment/plan/PlanPageActions;Lyo0;I)V", "Lcom/wispr/ui/payment/plan/CurrentPlanKind;", "headingRes", "(Lcom/wispr/ui/payment/plan/CurrentPlanKind;)I", "kind", "", "currentPlanFeatures", "(Lcom/wispr/ui/payment/plan/CurrentPlanKind;Lyo0;I)Ljava/util/List;", "Lcom/wispr/ui/payment/plan/PlanDetail;", "detail", "planDetailText", "(Lcom/wispr/ui/payment/plan/PlanDetail;Lyo0;I)Ljava/lang/String;", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "pricing", "startsAt", "exploreEnabled", "Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "previewFree", "(Lcom/wispr/ui/payment/plan/PlanPricingState;Ljava/lang/String;Z)Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "trailing", "Lcom/wispr/ui/payment/plan/CurrentPlanAction;", "action", "showDivider", WordLimitSheetKind.CTA_UPGRADE, "Lcom/wispr/ui/payment/plan/PlayManageLink;", "playLink", "previewCurrentOnly", "(Lcom/wispr/ui/payment/plan/CurrentPlanKind;Lcom/wispr/ui/payment/plan/PlanTrailing;Lcom/wispr/ui/payment/plan/PlanDetail;Lcom/wispr/ui/payment/plan/CurrentPlanAction;ZLcom/wispr/ui/payment/plan/PlanFooter;Lcom/wispr/ui/payment/plan/UpgradeCard;Lcom/wispr/ui/payment/plan/PlayManageLink;)Lcom/wispr/ui/payment/plan/PlanPageUiState$Content;", "PlanContentFreePreview", "(Lyo0;I)V", "PlanContentFreeVerifyingPreview", "PlanContentFreeLoadingPreview", "PlanContentFreeUnavailablePreview", "PlanContentProPlayPreview", "PlanContentProPlayExpiringPreview", "PlanContentProPlayBackendOnlyPreview", "PlanContentProAppStorePreview", "PlanContentProElsewherePreview", "PlanContentProPromotionalPreview", "PlanContentProDesktopPreview", "PlanContentProDesktopWithPlayLinkPreview", "PlanContentGrowthPreview", "PlanContentEnterprisePreview", "PlanContentEnterpriseWithPlayLinkPreview", "PlanContentStudentPreview", "PlanContentUnknownPreview", "PlanContentLoadingPreview", "PlanContentLargeFontPreview", "PlanContentLargeFontAppStorePreview", "Lbf1;", "CardSpacing", "F", "", "PREVIEW_DATE_MILLIS", "J", "Lcom/wispr/payment/subscription/SubscriptionPackage;", "previewPackages", "Ljava/util/List;", "uiState", "exploreInFlight", "lastBackClickTime", "pageViewReported", "autoOpenHandled", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanScreenKt {
    private static final float CardSpacing = 20.0f;
    private static final long PREVIEW_DATE_MILLIS = 1800000000000L;
    private static final List<SubscriptionPackage> previewPackages = C3246b.m14801j(new SubscriptionPackage("$rc_monthly", "flow_pro:pro-monthly", "$15.00", 15000000, "USD", "P1M"), new SubscriptionPackage("$rc_annual", "flow_pro:pro-annual", "$144.00", 144000000, "USD", "P1Y"));

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[ExploreOutcome.values().length];
            try {
                iArr[ExploreOutcome.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExploreOutcome.NotEligible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExploreOutcome.VerificationFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UpgradeKind.values().length];
            try {
                iArr2[UpgradeKind.Pro.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[UpgradeKind.Enterprise.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PlanFooter.values().length];
            try {
                iArr3[PlanFooter.Website.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PlanFooter.Support.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[CurrentPlanKind.values().length];
            try {
                iArr4[CurrentPlanKind.Free.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[CurrentPlanKind.Pro.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[CurrentPlanKind.Growth.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[CurrentPlanKind.Enterprise.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[CurrentPlanKind.Student.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[CurrentPlanKind.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[PlanDetailKind.values().length];
            try {
                iArr5[PlanDetailKind.BilledMonthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[PlanDetailKind.BilledAnnually.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[PlanDetailKind.Renews.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[PlanDetailKind.Expires.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[PlanDetailKind.Ends.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[PlanDetailKind.TrialEnds.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x01cc, code lost:
    
        if (r7 == r20) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0109, code lost:
    
        if (r9 == r8) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void CurrentPlanActionSlot(rl0 rl0Var, CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, yo0 yo0Var, int i) {
        int i2;
        t05 m11860u;
        jl4 jl4Var;
        int i3;
        tf6 tf6Var;
        tf6 tf6Var2;
        Object obj;
        Object obj2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(890727179);
        int i4 = 2;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(rl0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(currentPlanCard) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11832f(planPageActions) ? 256 : 128;
        }
        int i5 = i2;
        int i6 = 1;
        if (gp0Var.m11817V(i5 & 1, (i5 & 147) != 146)) {
            CurrentPlanAction action = currentPlanCard.getAction();
            boolean m14858c = Intrinsics.m14858c(action, CurrentPlanAction.None.INSTANCE);
            tf6 tf6Var3 = xo0.f42596a;
            if (m14858c) {
                gp0Var.m11831e0(1290332271);
                gp0Var.m11854q(false);
                i3 = 0;
                tf6Var = tf6Var3;
            } else if (action instanceof CurrentPlanAction.CancelOnPlay) {
                gp0Var.m11831e0(1345651128);
                String m20884w = xe4.m20884w(gp0Var, C1966R.string.plan_action_cancel);
                AccentButtonStyle accentButtonStyle = AccentButtonStyle.Neutral;
                boolean m11836h = ((i5 & 896) == 256) | ((i5 & 112) == 32) | gp0Var.m11836h(action);
                Object m11815Q = gp0Var.m11815Q();
                Object obj3 = m11815Q;
                if (m11836h || m11815Q == tf6Var3) {
                    z94 z94Var = new z94(i6);
                    z94Var.f44217e = planPageActions;
                    z94Var.f44218i = currentPlanCard;
                    z94Var.f44219v = (CurrentPlanAction.CancelOnPlay) action;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(z94Var);
                    obj3 = z94Var;
                }
                i3 = 0;
                AccentButtonKt.AccentButton(m20884w, (Function0) obj3, null, accentButtonStyle, false, null, gp0Var, 3072, 52);
                gp0Var.m11854q(false);
                tf6Var = tf6Var3;
            } else {
                i3 = 0;
                if (action instanceof CurrentPlanAction.ResubscribeOnPlay) {
                    gp0Var.m11831e0(1345923246);
                    String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.plan_action_resubscribe);
                    AccentButtonStyle accentButtonStyle2 = AccentButtonStyle.Neutral;
                    boolean m11836h2 = ((i5 & 896) == 256) | ((i5 & 112) == 32) | gp0Var.m11836h(action);
                    Object m11815Q2 = gp0Var.m11815Q();
                    if (m11836h2) {
                        tf6Var2 = tf6Var3;
                    } else {
                        tf6Var2 = tf6Var3;
                        obj = m11815Q2;
                    }
                    z94 z94Var2 = new z94(i4);
                    z94Var2.f44217e = planPageActions;
                    z94Var2.f44218i = currentPlanCard;
                    z94Var2.f44219v = (CurrentPlanAction.ResubscribeOnPlay) action;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(z94Var2);
                    obj = z94Var2;
                    tf6Var = tf6Var2;
                    AccentButtonKt.AccentButton(m20884w2, (Function0) obj, null, accentButtonStyle2, false, null, gp0Var, 3072, 52);
                    gp0Var.m11854q(false);
                } else {
                    tf6Var = tf6Var3;
                    if (Intrinsics.m14858c(action, CurrentPlanAction.ManageOnDesktop.INSTANCE)) {
                        gp0Var.m11831e0(1290351634);
                        PlanCardActionTextKt.PlanCardActionText(xe4.m20884w(gp0Var, C1966R.string.plan_action_manage_desktop), null, gp0Var, 0, 2);
                        gp0Var.m11854q(false);
                    } else if (Intrinsics.m14858c(action, CurrentPlanAction.ManageInAppStore.INSTANCE)) {
                        gp0Var.m11831e0(1290355412);
                        PlanCardActionTextKt.PlanCardActionText(xe4.m20884w(gp0Var, C1966R.string.plan_action_manage_app_store), null, gp0Var, 0, 2);
                        gp0Var.m11854q(false);
                    } else {
                        if (!Intrinsics.m14858c(action, CurrentPlanAction.ManageElsewhere.INSTANCE)) {
                            throw xp5.m20986r(1290331078, gp0Var, false);
                        }
                        gp0Var.m11831e0(1290359220);
                        PlanCardActionTextKt.PlanCardActionText(xe4.m20884w(gp0Var, C1966R.string.plan_action_manage_elsewhere), null, gp0Var, 0, 2);
                        gp0Var.m11854q(false);
                    }
                }
            }
            PlayManageLink playLink = currentPlanCard.getPlayLink();
            if (playLink == null) {
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    jl4Var = new jl4(i3);
                    jl4Var.f25915e = rl0Var;
                    jl4Var.f25916i = currentPlanCard;
                    jl4Var.f25917v = planPageActions;
                    jl4Var.f25918w = i;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = jl4Var;
                }
                return;
            }
            String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.plan_action_manage_play_link);
            int i7 = (i5 & 896) == 256 ? 1 : i3;
            if ((i5 & 112) == 32) {
                i3 = 1;
            }
            int i8 = i7 | i3 | (gp0Var.m11832f(playLink) ? 1 : 0);
            Object m11815Q3 = gp0Var.m11815Q();
            if (i8 == 0) {
                obj2 = m11815Q3;
            }
            z94 z94Var3 = new z94(3);
            z94Var3.f44217e = planPageActions;
            z94Var3.f44218i = currentPlanCard;
            z94Var3.f44219v = playLink;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(z94Var3);
            obj2 = z94Var3;
            LinkTextKt.m22745LinkTextuDo3WH8(m20884w3, (Function0) obj2, qa7.m18211U(((ColumnScopeInstance) rl0Var).m620b(xu3.f42743d, g26.f18687U), 0.0f, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 0.0f, 0.0f, 13), 0L, null, gp0Var, 0, 24);
        } else {
            gp0Var.m11820Y();
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            jl4Var = new jl4(1);
            jl4Var.f25915e = rl0Var;
            jl4Var.f25916i = currentPlanCard;
            jl4Var.f25917v = planPageActions;
            jl4Var.f25918w = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = jl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanActionSlot$lambda$0$0(PlanPageActions planPageActions, CurrentPlanCard currentPlanCard, CurrentPlanAction currentPlanAction) {
        planPageActions.getOnCancelOnPlay().invoke(currentPlanCard.getPlanLabel(), ((CurrentPlanAction.CancelOnPlay) currentPlanAction).getStoreProductId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanActionSlot$lambda$1$0(PlanPageActions planPageActions, CurrentPlanCard currentPlanCard, CurrentPlanAction currentPlanAction) {
        planPageActions.getOnResubscribeOnPlay().invoke(currentPlanCard.getPlanLabel(), ((CurrentPlanAction.ResubscribeOnPlay) currentPlanAction).getStoreProductId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanActionSlot$lambda$2(rl0 rl0Var, CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, int i, yo0 yo0Var, int i2) {
        CurrentPlanActionSlot(rl0Var, currentPlanCard, planPageActions, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanActionSlot$lambda$3$0(PlanPageActions planPageActions, CurrentPlanCard currentPlanCard, PlayManageLink playManageLink) {
        planPageActions.getOnManagePlayLink().invoke(currentPlanCard.getPlanLabel(), playManageLink.getStoreProductId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanActionSlot$lambda$4(rl0 rl0Var, CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, int i, yo0 yo0Var, int i2) {
        CurrentPlanActionSlot(rl0Var, currentPlanCard, planPageActions, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void CurrentPlanCardView(CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, yo0 yo0Var, int i) {
        int i2;
        String m20883v;
        String planDetailText;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1812439612);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(currentPlanCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(planPageActions) ? 32 : 16;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            PlanTrailing trailing = currentPlanCard.getTrailing();
            C0303a c0303a = null;
            if (Intrinsics.m14858c(trailing, PlanTrailing.None.INSTANCE)) {
                gp0Var.m11831e0(-1940211327);
                gp0Var.m11854q(false);
                m20883v = null;
            } else if (Intrinsics.m14858c(trailing, PlanTrailing.Free.INSTANCE)) {
                gp0Var.m11831e0(-2002248988);
                m20883v = xe4.m20884w(gp0Var, C1966R.string.plan_price_free);
                gp0Var.m11854q(false);
            } else {
                if (!(trailing instanceof PlanTrailing.MonthlyPrice)) {
                    throw xp5.m20986r(-2002251797, gp0Var, false);
                }
                gp0Var.m11831e0(-2002246378);
                m20883v = xe4.m20883v(C1966R.string.plan_price_per_month, new Object[]{((PlanTrailing.MonthlyPrice) trailing).getFormatted()}, gp0Var);
                gp0Var.m11854q(false);
            }
            boolean z = (Intrinsics.m14858c(currentPlanCard.getAction(), CurrentPlanAction.None.INSTANCE) && currentPlanCard.getPlayLink() == null) ? false : true;
            String m20884w = xe4.m20884w(gp0Var, headingRes(currentPlanCard.getKind()));
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.plan_label_current);
            PlanDetail detail = currentPlanCard.getDetail();
            if (detail == null) {
                gp0Var.m11831e0(-1939755317);
                gp0Var.m11854q(false);
                planDetailText = null;
            } else {
                gp0Var.m11831e0(-1939755316);
                planDetailText = planDetailText(detail, gp0Var, 0);
                gp0Var.m11854q(false);
            }
            boolean showDivider = currentPlanCard.getShowDivider();
            List<String> currentPlanFeatures = currentPlanFeatures(currentPlanCard.getKind(), gp0Var, 0);
            boolean z2 = currentPlanCard.getKind() != CurrentPlanKind.Free;
            if (z) {
                gp0Var.m11831e0(-1939543307);
                C3724tn c3724tn = new C3724tn(9);
                c3724tn.f38727e = currentPlanCard;
                c3724tn.f38728i = planPageActions;
                VarHandle.storeStoreFence();
                c0303a = i13.m12497E(-23170876, c3724tn, gp0Var);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-1939458646);
                gp0Var.m11854q(false);
            }
            PlanCardKt.PlanCard(m20884w, currentPlanFeatures, null, m20883v, null, m20884w2, planDetailText, showDivider, z2, c0303a, gp0Var, 0, 20);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(19);
            c3198ji.f25784i = currentPlanCard;
            c3198ji.f25785v = planPageActions;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanCardView$lambda$1(CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        if ((i & 6) == 0) {
            i |= ((gp0) yo0Var).m11832f(rl0Var) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            CurrentPlanActionSlot(rl0Var, currentPlanCard, planPageActions, gp0Var, i & 14);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPlanCardView$lambda$2(CurrentPlanCard currentPlanCard, PlanPageActions planPageActions, int i, yo0 yo0Var, int i2) {
        CurrentPlanCardView(currentPlanCard, planPageActions, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void PlanContent(PlanPageUiState planPageUiState, PlanPageActions planPageActions, av3 av3Var, boolean z, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        boolean z2;
        av3 av3Var3;
        t05 m11860u;
        boolean z3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(630397911);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var.m11832f(planPageUiState) : gp0Var.m11836h(planPageUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(planPageActions) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= gp0Var.m11834g(z2) ? 2048 : 1024;
                if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
                    xu3 xu3Var = xu3.f42743d;
                    av3Var3 = i5 != 0 ? xu3Var : av3Var2;
                    boolean z4 = i4 != 0 ? false : z2;
                    if (Intrinsics.m14858c(planPageUiState, PlanPageUiState.Loading.INSTANCE)) {
                        gp0Var.m11831e0(222010308);
                        qn3 m20769d = x40.m20769d(g26.f18678L, false);
                        int hashCode = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l = gp0Var.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var3);
                        vo0.f40536a.getClass();
                        Function0 function0 = C0370d.f4407b;
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function0);
                        } else {
                            gp0Var.m11857r0();
                        }
                        ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                        ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var, C0370d.f4416k);
                        ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                        LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var, 0, 7);
                        gp0Var.m11854q(true);
                        gp0Var.m11854q(false);
                    } else {
                        if (!(planPageUiState instanceof PlanPageUiState.Content)) {
                            throw xp5.m20986r(222009420, gp0Var, false);
                        }
                        gp0Var.m11831e0(222015583);
                        av3 m19692R = u26.m19692R(av3Var3, u26.m19690P(gp0Var), true, true);
                        DpSize dpSize = DpSize.INSTANCE;
                        av3 m18209S = qa7.m18209S(m19692R, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(CardSpacing), g26.f18686T, gp0Var, 6);
                        int hashCode2 = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l2 = gp0Var.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18209S);
                        vo0.f40536a.getClass();
                        Function0 function02 = C0370d.f4407b;
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function02);
                        } else {
                            gp0Var.m11857r0();
                        }
                        ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                        ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
                        ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
                        ha4.m12126w(gp0Var, C0370d.f4416k);
                        ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
                        nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                        PlanPageUiState.Content content = (PlanPageUiState.Content) planPageUiState;
                        int i6 = i3 & 112;
                        CurrentPlanCardView(content.getCurrent(), planPageActions, gp0Var, i6);
                        UpgradeCard upgrade = content.getUpgrade();
                        if (upgrade == null) {
                            gp0Var.m11831e0(-719545775);
                            z3 = false;
                        } else {
                            z3 = false;
                            gp0Var.m11831e0(-719545774);
                            UpgradeCardView(upgrade, planPageActions, z4, gp0Var, ((i3 >> 3) & 896) | i6);
                        }
                        gp0Var.m11854q(z3);
                        PlanFooterView(content.getFooter(), planPageActions, gp0Var, i6);
                        nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                        gp0Var.m11854q(true);
                        gp0Var.m11854q(z3);
                    }
                    z2 = z4;
                } else {
                    gp0Var.m11820Y();
                    av3Var3 = av3Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2394g6 c2394g6 = new C2394g6(5);
                    c2394g6.f18808A = planPageUiState;
                    c2394g6.f18809B = planPageActions;
                    c2394g6.f18811e = av3Var3;
                    c2394g6.f18812i = z2;
                    c2394g6.f18813v = i;
                    c2394g6.f18814w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2394g6;
                    return;
                }
                return;
            }
            z2 = z;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContent$lambda$2(PlanPageUiState planPageUiState, PlanPageActions planPageActions, av3 av3Var, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        PlanContent(planPageUiState, planPageActions, av3Var, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PlanContentEnterprisePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(497809779);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Enterprise, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, false, PlanFooter.Support, null, null, 192, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(28);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentEnterprisePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentEnterprisePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentEnterpriseWithPlayLinkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(918264391);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Enterprise, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, false, PlanFooter.Support, null, new PlayManageLink("flow_pro"), 64, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(29);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentEnterpriseWithPlayLinkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentEnterpriseWithPlayLinkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentFreeLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1445771198);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewFree(PlanPricingState.Loading.INSTANCE, null, false), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(i2);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentFreeLoadingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentFreeLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentFreePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1668102978);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewFree(new PlanPricingState.Loaded(previewPackages), "$12", true), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(18);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentFreePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentFreePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentFreeUnavailablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1618459346);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewFree(PlanPricingState.Unavailable.INSTANCE, null, false), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(19);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentFreeUnavailablePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentFreeUnavailablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentFreeVerifyingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(684452363);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewFree(new PlanPricingState.Loaded(previewPackages), "$12", true), PlanPageActions.INSTANCE.getNone(), null, true, gp0Var, 3120, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(27);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentFreeVerifyingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentFreeVerifyingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentGrowthPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1035012697);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Growth, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, false, PlanFooter.Support, new UpgradeCard(UpgradeKind.Enterprise, PlanPricingState.Unavailable.INSTANCE, null, false), null, 128, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(14);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentGrowthPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentGrowthPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentLargeFontAppStorePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-392246760);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Renews, PREVIEW_DATE_MILLIS), CurrentPlanAction.ManageInAppStore.INSTANCE, true, null, null, new PlayManageLink(null), 96, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(23);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentLargeFontAppStorePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentLargeFontAppStorePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1984395960);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewFree(new PlanPricingState.Loaded(previewPackages), "$12", true), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(22);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(29501898);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(PlanPageUiState.Loading.INSTANCE, PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 54, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(25);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentLoadingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProAppStorePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(200730331);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Renews, PREVIEW_DATE_MILLIS), CurrentPlanAction.ManageInAppStore.INSTANCE, true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(24);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProAppStorePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProAppStorePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProDesktopPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1695688127);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.TrialEnds, PREVIEW_DATE_MILLIS), CurrentPlanAction.ManageOnDesktop.INSTANCE, true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(i2);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProDesktopPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProDesktopPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProDesktopWithPlayLinkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1838986773);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Renews, PREVIEW_DATE_MILLIS), CurrentPlanAction.ManageOnDesktop.INSTANCE, true, null, null, new PlayManageLink("flow_pro"), 96, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(16);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProDesktopWithPlayLinkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProDesktopWithPlayLinkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProElsewherePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(467957939);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Renews, PREVIEW_DATE_MILLIS), CurrentPlanAction.ManageElsewhere.INSTANCE, true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(12);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProElsewherePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProElsewherePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProPlayBackendOnlyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1554954831);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Renews, PREVIEW_DATE_MILLIS), new CurrentPlanAction.CancelOnPlay(null), true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(17);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProPlayBackendOnlyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProPlayBackendOnlyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProPlayExpiringPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1658160011);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, new PlanTrailing.MonthlyPrice("$15.00"), new PlanDetail(PlanDetailKind.Expires, PREVIEW_DATE_MILLIS), new CurrentPlanAction.ResubscribeOnPlay("flow_pro"), true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(26);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProPlayExpiringPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProPlayExpiringPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProPlayPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-208076465);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, new PlanTrailing.MonthlyPrice("$12"), new PlanDetail(PlanDetailKind.BilledAnnually, PREVIEW_DATE_MILLIS), new CurrentPlanAction.CancelOnPlay("flow_pro"), true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(20);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProPlayPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProPlayPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentProPromotionalPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-283776973);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Pro, PlanTrailing.None.INSTANCE, new PlanDetail(PlanDetailKind.Ends, PREVIEW_DATE_MILLIS), CurrentPlanAction.None.INSTANCE, true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(15);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentProPromotionalPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentProPromotionalPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentStudentPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-74676599);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Student, PlanTrailing.Free.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, true, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(21);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentStudentPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentStudentPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanContentUnknownPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1989218216);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PlanContent(previewCurrentOnly$default(CurrentPlanKind.Unknown, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.ManageOnDesktop.INSTANCE, false, null, null, null, 224, null), PlanPageActions.INSTANCE.getNone(), null, false, gp0Var, 48, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fl4 fl4Var = new fl4(13);
            fl4Var.f18209e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fl4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanContentUnknownPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        PlanContentUnknownPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlanFooterView(PlanFooter planFooter, PlanPageActions planPageActions, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1908629058);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(planFooter.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(planPageActions) ? 32 : 16;
        }
        int i3 = 18;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            int i4 = WhenMappings.$EnumSwitchMapping$2[planFooter.ordinal()];
            if (i4 == 1) {
                gp0Var.m11831e0(-241485383);
                LinkFooterTextKt.m22744LinkFooterTextV9fs2A(xe4.m20884w(gp0Var, C1966R.string.plan_footer_website_prefix), xe4.m20884w(gp0Var, C1966R.string.plan_footer_website_link), planPageActions.getOnWebsite(), null, null, 0L, gp0Var, 0, 56);
                gp0Var.m11854q(false);
            } else {
                if (i4 != 2) {
                    throw xp5.m20986r(-241486545, gp0Var, false);
                }
                gp0Var.m11831e0(-241477344);
                LinkFooterTextKt.m22744LinkFooterTextV9fs2A(xe4.m20884w(gp0Var, C1966R.string.plan_footer_support_prefix), xe4.m20884w(gp0Var, C1966R.string.plan_footer_support_link), planPageActions.getOnContactSupport(), null, null, 0L, gp0Var, 0, 56);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(i3);
            c3198ji.f25784i = planFooter;
            c3198ji.f25785v = planPageActions;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanFooterView$lambda$0(PlanFooter planFooter, PlanPageActions planPageActions, int i, yo0 yo0Var, int i2) {
        PlanFooterView(planFooter, planPageActions, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlanScreen(String str, Function0<Unit> function0, av3 av3Var, boolean z, PlanPageViewModel planPageViewModel, MonetizationViewModel monetizationViewModel, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        boolean z2;
        gp0 gp0Var;
        t05 m11860u;
        boolean z3;
        PlanPageViewModel planPageViewModel2;
        int i5;
        av3 av3Var3;
        MonetizationViewModel monetizationViewModel2;
        boolean z4;
        gy3 gy3Var;
        boolean z5;
        boolean m11836h;
        Object m11815Q;
        int i6;
        boolean m11832f;
        Object planScreenKt$PlanScreen$4$1;
        uy3 uy3Var;
        int i7;
        int i8;
        uy3 uy3Var2;
        gy3 gy3Var2;
        int i9;
        Unit unit;
        boolean z6;
        tf6 tf6Var;
        int i10;
        boolean m11832f2;
        Object m11815Q2;
        PlanPageViewModel planPageViewModel3;
        int i11;
        int i12;
        String str2 = str;
        Function0<Unit> function02 = function0;
        PlanPageViewModel planPageViewModel4 = planPageViewModel;
        MonetizationViewModel monetizationViewModel3 = monetizationViewModel;
        str2.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1437338340);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(str2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= gp0Var2.m11834g(z2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        if ((32768 & i) == 0 ? gp0Var2.m11832f(planPageViewModel4) : gp0Var2.m11836h(planPageViewModel4)) {
                            i12 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                            i3 |= i12;
                        }
                    }
                    i12 = 8192;
                    i3 |= i12;
                }
                if ((i & 196608) == 0) {
                    if ((i2 & 32) == 0) {
                        if ((262144 & i) == 0 ? gp0Var2.m11832f(monetizationViewModel3) : gp0Var2.m11836h(monetizationViewModel3)) {
                            i11 = 131072;
                            i3 |= i11;
                        }
                    }
                    i11 = ETagPayloadStore.CHUNK_CHARS;
                    i3 |= i11;
                }
                if (gp0Var2.m11817V(i3 & 1, (74899 & i3) != 74898)) {
                    gp0Var2.m11823a0();
                    if ((i & 1) == 0 || gp0Var2.m11801C()) {
                        av3 av3Var4 = i13 != 0 ? xu3.f42743d : av3Var2;
                        boolean z7 = i4 != 0 ? false : z2;
                        if ((i2 & 16) != 0) {
                            mp6 m19815a = uh3.m19815a(gp0Var2);
                            if (m19815a == null) {
                                ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                return;
                            } else {
                                i3 &= -57345;
                                z3 = 2048;
                                planPageViewModel4 = (PlanPageViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(PlanPageViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var2), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                            }
                        } else {
                            z3 = 2048;
                        }
                        if ((i2 & 32) != 0) {
                            mp6 m19815a2 = uh3.m19815a(gp0Var2);
                            if (m19815a2 == null) {
                                ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                return;
                            }
                            MonetizationViewModel monetizationViewModel4 = (MonetizationViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(MonetizationViewModel.class), m19815a2, null, ls2.m16230n(m19815a2, gp0Var2), m19815a2 instanceof ib2 ? ((ib2) m19815a2).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                            planPageViewModel2 = planPageViewModel4;
                            i5 = i3 & (-458753);
                            av3Var3 = av3Var4;
                            monetizationViewModel2 = monetizationViewModel4;
                        } else {
                            planPageViewModel2 = planPageViewModel4;
                            i5 = i3;
                            av3Var3 = av3Var4;
                            monetizationViewModel2 = monetizationViewModel3;
                        }
                        z4 = z7;
                    } else {
                        gp0Var2.m11820Y();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        int i14 = i3;
                        monetizationViewModel2 = monetizationViewModel3;
                        z4 = z2;
                        i5 = i14;
                        av3Var3 = av3Var2;
                        planPageViewModel2 = planPageViewModel4;
                    }
                    gp0Var2.m11856r();
                    WindowGuardsKt.ObscuredTouchFilter(gp0Var2, 0);
                    uy3 m1665b = AbstractC0498a.m1665b(planPageViewModel2.getUiState(), gp0Var2, 0);
                    uy3 m1665b2 = AbstractC0498a.m1665b(monetizationViewModel2.getExploreInFlight(), gp0Var2, 0);
                    Object m11815Q3 = gp0Var2.m11815Q();
                    tf6 tf6Var2 = xo0.f42596a;
                    if (m11815Q3 == tf6Var2) {
                        m11815Q3 = new ug4(0L);
                        gp0Var2.m11851o0(m11815Q3);
                    }
                    gy3 gy3Var3 = (gy3) m11815Q3;
                    Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                    Object[] objArr = new Object[0];
                    Object m11815Q4 = gp0Var2.m11815Q();
                    av3 av3Var5 = av3Var3;
                    int i15 = 25;
                    if (m11815Q4 == tf6Var2) {
                        m11815Q4 = new a84(i15);
                        gp0Var2.m11851o0(m11815Q4);
                    }
                    uy3 uy3Var3 = (uy3) qa4.m18191v(objArr, (Function0) m11815Q4, gp0Var2);
                    Unit unit2 = Unit.f27308a;
                    int i16 = (i5 & 57344) ^ 24576;
                    boolean z8 = z4;
                    boolean m11832f3 = gp0Var2.m11832f(uy3Var3) | ((i16 > 16384 && gp0Var2.m11836h(planPageViewModel2)) || (i5 & 24576) == 16384);
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (m11832f3 || m11815Q5 == tf6Var2) {
                        m11815Q5 = new PlanScreenKt$PlanScreen$1$1(planPageViewModel2, uy3Var3, null);
                        gp0Var2.m11851o0(m11815Q5);
                    }
                    tj1.m19490d(gp0Var2, unit2, (Function2) m11815Q5);
                    int i17 = (458752 & i5) ^ 196608;
                    boolean m11836h2 = ((i17 > 131072 && gp0Var2.m11836h(monetizationViewModel2)) || (i5 & 196608) == 131072) | gp0Var2.m11836h(context);
                    Object m11815Q6 = gp0Var2.m11815Q();
                    if (m11836h2 || m11815Q6 == tf6Var2) {
                        m11815Q6 = new PlanScreenKt$PlanScreen$2$1(monetizationViewModel2, context, null);
                        gp0Var2.m11851o0(m11815Q6);
                    }
                    int i18 = MonetizationViewModel.$stable | ((i5 >> 15) & 14);
                    tj1.m19490d(gp0Var2, monetizationViewModel2, (Function2) m11815Q6);
                    ec3 ec3Var = (ec3) gp0Var2.m11840j(oh3.f33445a);
                    if (i16 <= 16384 || !gp0Var2.m11836h(planPageViewModel2)) {
                        gy3Var = gy3Var3;
                        if ((i5 & 24576) != 16384) {
                            z5 = false;
                            m11836h = z5 | gp0Var2.m11836h(ec3Var);
                            Object m11815Q7 = gp0Var2.m11815Q();
                            int i19 = 12;
                            Object obj = m11815Q7;
                            if (!m11836h || m11815Q7 == tf6Var2) {
                                vd3 vd3Var = new vd3(i19);
                                vd3Var.f40299e = ec3Var;
                                vd3Var.f40300i = planPageViewModel2;
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(vd3Var);
                                obj = vd3Var;
                            }
                            tj1.m19487a(ec3Var, planPageViewModel2, (Function1) obj, gp0Var2);
                            Object[] objArr2 = new Object[0];
                            m11815Q = gp0Var2.m11815Q();
                            int i20 = 24;
                            if (m11815Q == tf6Var2) {
                                m11815Q = new a84(i20);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            uy3 uy3Var4 = (uy3) qa4.m18191v(objArr2, (Function0) m11815Q, gp0Var2);
                            i6 = i5 & 14;
                            m11832f = ((i5 & 7168) != 2048) | gp0Var2.m11832f(uy3Var4) | ((i17 <= 131072 && gp0Var2.m11836h(monetizationViewModel2)) || (i5 & 196608) == 131072) | (i6 != 4) | gp0Var2.m11836h(context);
                            Object m11815Q8 = gp0Var2.m11815Q();
                            if (!m11832f || m11815Q8 == tf6Var2) {
                                uy3Var = m1665b2;
                                i7 = i17;
                                i8 = i6;
                                uy3Var2 = m1665b;
                                gy3Var2 = gy3Var;
                                i9 = i18;
                                unit = unit2;
                                str2 = str;
                                z6 = z8;
                                tf6Var = tf6Var2;
                                i10 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                                planScreenKt$PlanScreen$4$1 = new PlanScreenKt$PlanScreen$4$1(z6, monetizationViewModel2, str2, uy3Var4, context, null);
                                gp0Var2.m11851o0(planScreenKt$PlanScreen$4$1);
                            } else {
                                uy3Var = m1665b2;
                                z6 = z8;
                                i7 = i17;
                                planScreenKt$PlanScreen$4$1 = m11815Q8;
                                i8 = i6;
                                tf6Var = tf6Var2;
                                uy3Var2 = m1665b;
                                gy3Var2 = gy3Var;
                                i9 = i18;
                                unit = unit2;
                                i10 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                                str2 = str;
                            }
                            tj1.m19490d(gp0Var2, unit, (Function2) planScreenKt$PlanScreen$4$1);
                            PaywallHostKt.PaywallHost(monetizationViewModel2, gp0Var2, i9);
                            m11832f2 = ((i16 <= i10 && gp0Var2.m11832f(planPageViewModel2)) || (i5 & 24576) == i10) | ((i7 <= 131072 && gp0Var2.m11832f(monetizationViewModel2)) || (i5 & 196608) == 131072) | (i8 != 4) | gp0Var2.m11832f(context);
                            m11815Q2 = gp0Var2.m11815Q();
                            if (!m11832f2 || m11815Q2 == tf6Var) {
                                li4 li4Var = new li4(1);
                                li4Var.f30288e = context;
                                li4Var.f30289i = monetizationViewModel2;
                                VarHandle.storeStoreFence();
                                p02 p02Var = new p02(24);
                                p02Var.f34144e = monetizationViewModel2;
                                p02Var.f34145i = str2;
                                VarHandle.storeStoreFence();
                                PlanPageViewModel planPageViewModel5 = planPageViewModel2;
                                PlanScreenKt$PlanScreen$actions$1$2 planScreenKt$PlanScreen$actions$1$2 = new PlanScreenKt$PlanScreen$actions$1$2(0, planPageViewModel5, PlanPageViewModel.class, "loadPricing", "loadPricing()V", 0);
                                planPageViewModel3 = planPageViewModel5;
                                hl4 hl4Var = new hl4(0);
                                hl4Var.f20660e = monetizationViewModel2;
                                hl4Var.f20661i = li4Var;
                                VarHandle.storeStoreFence();
                                hl4 hl4Var2 = new hl4(1);
                                hl4Var2.f20660e = monetizationViewModel2;
                                hl4Var2.f20661i = li4Var;
                                VarHandle.storeStoreFence();
                                hl4 hl4Var3 = new hl4(2);
                                hl4Var3.f20660e = monetizationViewModel2;
                                hl4Var3.f20661i = li4Var;
                                VarHandle.storeStoreFence();
                                p02 p02Var2 = new p02(25);
                                p02Var2.f34144e = monetizationViewModel2;
                                p02Var2.f34145i = context;
                                VarHandle.storeStoreFence();
                                C3665s4 c3665s4 = new C3665s4(12);
                                c3665s4.f37142e = context;
                                VarHandle.storeStoreFence();
                                C3665s4 c3665s42 = new C3665s4(13);
                                c3665s42.f37142e = context;
                                VarHandle.storeStoreFence();
                                m11815Q2 = new PlanPageActions(p02Var, planScreenKt$PlanScreen$actions$1$2, hl4Var, hl4Var2, hl4Var3, p02Var2, c3665s4, c3665s42);
                                gp0Var2.m11851o0(m11815Q2);
                            } else {
                                planPageViewModel3 = planPageViewModel2;
                            }
                            long planPageBackground = ColorKt.getPlanPageBackground();
                            C3423m6 c3423m6 = new C3423m6(9);
                            function02 = function0;
                            c3423m6.f30974e = function02;
                            c3423m6.f30975i = gy3Var2;
                            VarHandle.storeStoreFence();
                            C0303a m12497E = i13.m12497E(-748650792, c3423m6, gp0Var2);
                            f20 f20Var = new f20(6);
                            f20Var.f17641i = (PlanPageActions) m11815Q2;
                            f20Var.f17642v = uy3Var2;
                            f20Var.f17640e = uy3Var;
                            VarHandle.storeStoreFence();
                            av3Var2 = av3Var5;
                            ec4.m9965a(av3Var2, m12497E, null, null, null, 0, planPageBackground, 0L, null, i13.m12497E(1858945517, f20Var, gp0Var2), gp0Var2, ((i5 >> 6) & 14) | 805306416, 444);
                            gp0Var = gp0Var2;
                            z2 = z6;
                            monetizationViewModel3 = monetizationViewModel2;
                            planPageViewModel4 = planPageViewModel3;
                        }
                    } else {
                        gy3Var = gy3Var3;
                    }
                    z5 = true;
                    m11836h = z5 | gp0Var2.m11836h(ec3Var);
                    Object m11815Q72 = gp0Var2.m11815Q();
                    int i192 = 12;
                    Object obj2 = m11815Q72;
                    if (!m11836h) {
                    }
                    vd3 vd3Var2 = new vd3(i192);
                    vd3Var2.f40299e = ec3Var;
                    vd3Var2.f40300i = planPageViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(vd3Var2);
                    obj2 = vd3Var2;
                    tj1.m19487a(ec3Var, planPageViewModel2, (Function1) obj2, gp0Var2);
                    Object[] objArr22 = new Object[0];
                    m11815Q = gp0Var2.m11815Q();
                    int i202 = 24;
                    if (m11815Q == tf6Var2) {
                    }
                    uy3 uy3Var42 = (uy3) qa4.m18191v(objArr22, (Function0) m11815Q, gp0Var2);
                    i6 = i5 & 14;
                    m11832f = ((i5 & 7168) != 2048) | gp0Var2.m11832f(uy3Var42) | ((i17 <= 131072 && gp0Var2.m11836h(monetizationViewModel2)) || (i5 & 196608) == 131072) | (i6 != 4) | gp0Var2.m11836h(context);
                    Object m11815Q82 = gp0Var2.m11815Q();
                    if (m11832f) {
                    }
                    uy3Var = m1665b2;
                    i7 = i17;
                    i8 = i6;
                    uy3Var2 = m1665b;
                    gy3Var2 = gy3Var;
                    i9 = i18;
                    unit = unit2;
                    str2 = str;
                    z6 = z8;
                    tf6Var = tf6Var2;
                    i10 = AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    planScreenKt$PlanScreen$4$1 = new PlanScreenKt$PlanScreen$4$1(z6, monetizationViewModel2, str2, uy3Var42, context, null);
                    gp0Var2.m11851o0(planScreenKt$PlanScreen$4$1);
                    tj1.m19490d(gp0Var2, unit, (Function2) planScreenKt$PlanScreen$4$1);
                    PaywallHostKt.PaywallHost(monetizationViewModel2, gp0Var2, i9);
                    m11832f2 = ((i16 <= i10 && gp0Var2.m11832f(planPageViewModel2)) || (i5 & 24576) == i10) | ((i7 <= 131072 && gp0Var2.m11832f(monetizationViewModel2)) || (i5 & 196608) == 131072) | (i8 != 4) | gp0Var2.m11832f(context);
                    m11815Q2 = gp0Var2.m11815Q();
                    if (m11832f2) {
                    }
                    li4 li4Var2 = new li4(1);
                    li4Var2.f30288e = context;
                    li4Var2.f30289i = monetizationViewModel2;
                    VarHandle.storeStoreFence();
                    p02 p02Var3 = new p02(24);
                    p02Var3.f34144e = monetizationViewModel2;
                    p02Var3.f34145i = str2;
                    VarHandle.storeStoreFence();
                    PlanPageViewModel planPageViewModel52 = planPageViewModel2;
                    PlanScreenKt$PlanScreen$actions$1$2 planScreenKt$PlanScreen$actions$1$22 = new PlanScreenKt$PlanScreen$actions$1$2(0, planPageViewModel52, PlanPageViewModel.class, "loadPricing", "loadPricing()V", 0);
                    planPageViewModel3 = planPageViewModel52;
                    hl4 hl4Var4 = new hl4(0);
                    hl4Var4.f20660e = monetizationViewModel2;
                    hl4Var4.f20661i = li4Var2;
                    VarHandle.storeStoreFence();
                    hl4 hl4Var22 = new hl4(1);
                    hl4Var22.f20660e = monetizationViewModel2;
                    hl4Var22.f20661i = li4Var2;
                    VarHandle.storeStoreFence();
                    hl4 hl4Var32 = new hl4(2);
                    hl4Var32.f20660e = monetizationViewModel2;
                    hl4Var32.f20661i = li4Var2;
                    VarHandle.storeStoreFence();
                    p02 p02Var22 = new p02(25);
                    p02Var22.f34144e = monetizationViewModel2;
                    p02Var22.f34145i = context;
                    VarHandle.storeStoreFence();
                    C3665s4 c3665s43 = new C3665s4(12);
                    c3665s43.f37142e = context;
                    VarHandle.storeStoreFence();
                    C3665s4 c3665s422 = new C3665s4(13);
                    c3665s422.f37142e = context;
                    VarHandle.storeStoreFence();
                    m11815Q2 = new PlanPageActions(p02Var3, planScreenKt$PlanScreen$actions$1$22, hl4Var4, hl4Var22, hl4Var32, p02Var22, c3665s43, c3665s422);
                    gp0Var2.m11851o0(m11815Q2);
                    long planPageBackground2 = ColorKt.getPlanPageBackground();
                    C3423m6 c3423m62 = new C3423m6(9);
                    function02 = function0;
                    c3423m62.f30974e = function02;
                    c3423m62.f30975i = gy3Var2;
                    VarHandle.storeStoreFence();
                    C0303a m12497E2 = i13.m12497E(-748650792, c3423m62, gp0Var2);
                    f20 f20Var2 = new f20(6);
                    f20Var2.f17641i = (PlanPageActions) m11815Q2;
                    f20Var2.f17642v = uy3Var2;
                    f20Var2.f17640e = uy3Var;
                    VarHandle.storeStoreFence();
                    av3Var2 = av3Var5;
                    ec4.m9965a(av3Var2, m12497E2, null, null, null, 0, planPageBackground2, 0L, null, i13.m12497E(1858945517, f20Var2, gp0Var2), gp0Var2, ((i5 >> 6) & 14) | 805306416, 444);
                    gp0Var = gp0Var2;
                    z2 = z6;
                    monetizationViewModel3 = monetizationViewModel2;
                    planPageViewModel4 = planPageViewModel3;
                } else {
                    gp0Var2.m11820Y();
                    gp0Var = gp0Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2428h3 c2428h3 = new C2428h3(3);
                    c2428h3.f20094L = str2;
                    c2428h3.f20097e = function02;
                    c2428h3.f20098i = av3Var2;
                    c2428h3.f20099v = z2;
                    c2428h3.f20095M = planPageViewModel4;
                    c2428h3.f20100w = monetizationViewModel3;
                    c2428h3.f20092A = i;
                    c2428h3.f20093B = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2428h3;
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 24576) == 0) {
            }
            if ((i & 196608) == 0) {
            }
            if (gp0Var2.m11817V(i3 & 1, (74899 & i3) != 74898)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((i & 196608) == 0) {
        }
        if (gp0Var2.m11817V(i3 & 1, (74899 & i3) != 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final PlanPageUiState PlanScreen$lambda$0(zt5 zt5Var) {
        return (PlanPageUiState) zt5Var.getValue();
    }

    private static final boolean PlanScreen$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 PlanScreen$lambda$10$0(final ec3 ec3Var, PlanPageViewModel planPageViewModel, be1 be1Var) {
        be1Var.getClass();
        final C3570pu c3570pu = new C3570pu(4);
        c3570pu.f34932e = planPageViewModel;
        VarHandle.storeStoreFence();
        ec3Var.getLifecycle().addObserver(c3570pu);
        return new ae1() { // from class: com.wispr.ui.payment.plan.PlanScreenKt$PlanScreen$lambda$10$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                ec3.this.getLifecycle().removeObserver(c3570pu);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanScreen$lambda$10$0$0(PlanPageViewModel planPageViewModel, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_RESUME) {
            planPageViewModel.onPageResumed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 PlanScreen$lambda$11$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlanScreen$lambda$12(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanScreen$lambda$13(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$0(Context context, MonetizationViewModel monetizationViewModel, String str) {
        if (ContextExtensionKt.openPlaySubscriptionManagement(context, str)) {
            monetizationViewModel.onPlayManagementLaunched();
        } else {
            Toast.makeText(context, C1966R.string.plan_play_open_failed_toast, 0).show();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$1(MonetizationViewModel monetizationViewModel, String str) {
        monetizationViewModel.onExplorePlanTapped(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$2(MonetizationViewModel monetizationViewModel, Function1 function1, String str, String str2) {
        str.getClass();
        monetizationViewModel.onCancelPlanTapped(str);
        function1.invoke(str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$3(MonetizationViewModel monetizationViewModel, Function1 function1, String str, String str2) {
        str.getClass();
        monetizationViewModel.onResubscribePlanTapped(str);
        function1.invoke(str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$4(MonetizationViewModel monetizationViewModel, Function1 function1, String str, String str2) {
        str.getClass();
        monetizationViewModel.onManagePlayLinkTapped(str);
        function1.invoke(str2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$5(MonetizationViewModel monetizationViewModel, Context context) {
        monetizationViewModel.onContactSalesTapped();
        ContextExtensionKt.openInBrowser(context, PlanLinks.CONTACT_SALES, new r74(28));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$5$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$6(Context context) {
        ContextExtensionKt.openInBrowser(context, PlanLinks.WEBSITE, new kl4(0));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$6$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$7(Context context) {
        ContextExtensionKt.openInBrowser(context, PlanLinks.CONTACT_SUPPORT, new r74(29));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$15$7$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$16(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22872getLambda$2127790189$ui = ComposableSingletons$PlanScreenKt.INSTANCE.m22872getLambda$2127790189$ui();
            C3423m6 c3423m6 = new C3423m6(8);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1197286609, c3423m6, gp0Var);
            float f = ua6.f39355a;
            long planPageBackground = ColorKt.getPlanPageBackground();
            long j = wk0.f41520m;
            ta6 m19767a = ua6.m19767a((fl0) gp0Var.m11840j(gl0.f19464a));
            AbstractC0239a.m834a(m22872getLambda$2127790189$ui, null, m12497E, null, 0.0f, null, m19767a.m19393a(planPageBackground, j, j, j, j, m19767a.f38414f), gp0Var, 390, 186);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PlanScreen$lambda$16$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long PlanScreen$lambda$3 = PlanScreen$lambda$3(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(7);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(PlanScreen$lambda$3, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$16$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        PlanScreen$lambda$4(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$17(PlanPageActions planPageActions, zt5 zt5Var, zt5 zt5Var2, cd4 cd4Var, yo0 yo0Var, int i) {
        cd4Var.getClass();
        if ((i & 6) == 0) {
            i |= ((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            PlanContent(PlanScreen$lambda$0(zt5Var), planPageActions, qa7.m18206P(AbstractC0119b.f2069c, cd4Var), PlanScreen$lambda$1(zt5Var2), gp0Var, 0, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanScreen$lambda$18(String str, Function0 function0, av3 av3Var, boolean z, PlanPageViewModel planPageViewModel, MonetizationViewModel monetizationViewModel, int i, int i2, yo0 yo0Var, int i3) {
        PlanScreen(str, function0, av3Var, z, planPageViewModel, monetizationViewModel, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final long PlanScreen$lambda$3(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void PlanScreen$lambda$4(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 PlanScreen$lambda$5$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlanScreen$lambda$6(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanScreen$lambda$7(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final void UpgradeCardView(UpgradeCard upgradeCard, PlanPageActions planPageActions, boolean z, yo0 yo0Var, int i) {
        int i2;
        String m20883v;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-756752436);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(upgradeCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(planPageActions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11834g(z) ? y13.f42929j : 128;
        }
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            int i4 = WhenMappings.$EnumSwitchMapping$1[upgradeCard.getKind().ordinal()];
            if (i4 == 1) {
                gp0Var.m11831e0(-128298604);
                String m20884w = xe4.m20884w(gp0Var, C1966R.string.plan_heading_pro);
                String startsAtMonthly = upgradeCard.getStartsAtMonthly();
                if (startsAtMonthly == null) {
                    gp0Var.m11831e0(-128225228);
                    gp0Var.m11854q(false);
                    m20883v = null;
                } else {
                    gp0Var.m11831e0(-128225227);
                    m20883v = xe4.m20883v(C1966R.string.plan_price_starts_at_monthly, new Object[]{startsAtMonthly}, gp0Var);
                    gp0Var.m11854q(false);
                }
                String str = m20883v;
                List m21331O = C3916yp.m21331O(xe4.m20882u(C1966R.array.plan_features_pro_upgrade, gp0Var));
                il4 il4Var = new il4(i3);
                il4Var.f21660i = upgradeCard;
                il4Var.f21661v = planPageActions;
                il4Var.f21659e = z;
                VarHandle.storeStoreFence();
                PlanCardKt.PlanCard(m20884w, m21331O, null, str, null, null, null, false, true, i13.m12497E(2143689667, il4Var, gp0Var), gp0Var, 905969664, 244);
                gp0Var.m11854q(false);
            } else {
                if (i4 != 2) {
                    throw xp5.m20986r(-1389612866, gp0Var, false);
                }
                gp0Var.m11831e0(-126769250);
                String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.plan_heading_enterprise);
                String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.plan_label_upgrade);
                List m21331O2 = C3916yp.m21331O(xe4.m20882u(C1966R.array.plan_features_enterprise_upgrade, gp0Var));
                uc0 uc0Var = new uc0(13);
                uc0Var.f39393e = planPageActions;
                VarHandle.storeStoreFence();
                PlanCardKt.PlanCard(m20884w2, m21331O2, null, null, m20884w3, null, null, false, true, i13.m12497E(852927468, uc0Var, gp0Var), gp0Var, 905969664, 236);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3555pf c3555pf = new C3555pf(3);
            c3555pf.f34576w = upgradeCard;
            c3555pf.f34574i = planPageActions;
            c3555pf.f34573e = z;
            c3555pf.f34575v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3555pf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeCardView$lambda$1(UpgradeCard upgradeCard, PlanPageActions planPageActions, boolean z, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            PlanPricingState pricing = upgradeCard.getPricing();
            if (Intrinsics.m14858c(pricing, PlanPricingState.Loading.INSTANCE)) {
                gp0Var.m11831e0(-1498528998);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m636o = AbstractC0119b.m636o(qa7.m18211U(xu3.f42743d, 0.0f, 0.0f, 0.0f, dpSize.m22715getSmallD9Ej5fM(), 7), dpSize.m22710getLargeD9Ej5fM());
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function0);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, dpSize.m22717getXxSmallD9Ej5fM(), gp0Var, 0, 3);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                gp0Var.m11854q(false);
            } else if (Intrinsics.m14858c(pricing, PlanPricingState.Unavailable.INSTANCE)) {
                gp0Var.m11831e0(790573733);
                h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.plan_pricing_unavailable), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getPlanFeatureStyle(), gp0Var, 0, 0, 131070);
                gp0Var = gp0Var;
                PurpleTextButtonKt.PurpleTextButton(xe4.m20884w(gp0Var, C1966R.string.plan_pricing_retry), planPageActions.getOnRetryPricing(), null, gp0Var, 0, 4);
                gp0Var.m11854q(false);
            } else {
                if (!(pricing instanceof PlanPricingState.Loaded)) {
                    throw xp5.m20986r(-1498530694, gp0Var, false);
                }
                gp0Var.m11831e0(-1498505881);
                gp0Var.m11854q(false);
            }
            AccentButtonKt.AccentButton(xe4.m20884w(gp0Var, C1966R.string.plan_action_explore), planPageActions.getOnExplore(), null, null, upgradeCard.getExploreEnabled() && !z, null, gp0Var, 0, 44);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeCardView$lambda$2(PlanPageActions planPageActions, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            AccentButtonKt.AccentButton(xe4.m20884w(gp0Var, C1966R.string.plan_action_contact_sales), planPageActions.getOnContactSales(), null, null, false, null, gp0Var, 0, 60);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeCardView$lambda$3(UpgradeCard upgradeCard, PlanPageActions planPageActions, boolean z, int i, yo0 yo0Var, int i2) {
        UpgradeCardView(upgradeCard, planPageActions, z, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final List<String> currentPlanFeatures(CurrentPlanKind currentPlanKind, yo0 yo0Var, int i) {
        switch (WhenMappings.$EnumSwitchMapping$3[currentPlanKind.ordinal()]) {
            case 1:
                gp0 gp0Var = (gp0) yo0Var;
                gp0Var.m11831e0(220497501);
                List<String> m21331O = C3916yp.m21331O(xe4.m20882u(C1966R.array.plan_features_free, gp0Var));
                gp0Var.m11854q(false);
                return m21331O;
            case 2:
            case 3:
            case 5:
            case 6:
                gp0 gp0Var2 = (gp0) yo0Var;
                gp0Var2.m11831e0(220506525);
                List<String> m21331O2 = C3916yp.m21331O(xe4.m20882u(C1966R.array.plan_features_pro_current, gp0Var2));
                gp0Var2.m11854q(false);
                return m21331O2;
            case 4:
                gp0 gp0Var3 = (gp0) yo0Var;
                gp0Var3.m11831e0(220500861);
                List<String> m21331O3 = C3916yp.m21331O(xe4.m20882u(C1966R.array.plan_features_enterprise_current, gp0Var3));
                gp0Var3.m11854q(false);
                return m21331O3;
            default:
                throw xp5.m20986r(220494995, (gp0) yo0Var, false);
        }
    }

    private static final int headingRes(CurrentPlanKind currentPlanKind) {
        switch (WhenMappings.$EnumSwitchMapping$3[currentPlanKind.ordinal()]) {
            case 1:
                return C1966R.string.plan_heading_free;
            case 2:
                return C1966R.string.plan_heading_pro;
            case 3:
                return C1966R.string.plan_heading_growth;
            case 4:
                return C1966R.string.plan_heading_enterprise;
            case 5:
                return C1966R.string.plan_heading_student;
            case 6:
                return C1966R.string.plan_heading_unknown;
            default:
                ra0.m18540d();
                return 0;
        }
    }

    private static final String planDetailText(PlanDetail planDetail, yo0 yo0Var, int i) {
        int i2;
        String rememberMediumDate = DateFormatExtensionKt.rememberMediumDate(planDetail.getEpochMillis(), yo0Var, 0);
        switch (WhenMappings.$EnumSwitchMapping$4[planDetail.getKind().ordinal()]) {
            case 1:
                i2 = C1966R.string.plan_detail_billed_monthly;
                break;
            case 2:
                i2 = C1966R.string.plan_detail_billed_annually;
                break;
            case 3:
                i2 = C1966R.string.plan_detail_renews;
                break;
            case 4:
                i2 = C1966R.string.plan_detail_expires;
                break;
            case 5:
                i2 = C1966R.string.plan_detail_ends;
                break;
            case 6:
                i2 = C1966R.string.plan_detail_trial_ends;
                break;
            default:
                ra0.m18540d();
                return null;
        }
        return xe4.m20883v(i2, new Object[]{rememberMediumDate}, yo0Var);
    }

    private static final PlanPageUiState.Content previewCurrentOnly(CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, PlanFooter planFooter, UpgradeCard upgradeCard, PlayManageLink playManageLink) {
        return new PlanPageUiState.Content(new CurrentPlanCard(currentPlanKind, planTrailing, planDetail, currentPlanAction, z, currentPlanKind.name(), playManageLink), upgradeCard, planFooter);
    }

    public static /* synthetic */ PlanPageUiState.Content previewCurrentOnly$default(CurrentPlanKind currentPlanKind, PlanTrailing planTrailing, PlanDetail planDetail, CurrentPlanAction currentPlanAction, boolean z, PlanFooter planFooter, UpgradeCard upgradeCard, PlayManageLink playManageLink, int i, Object obj) {
        PlayManageLink playManageLink2;
        CurrentPlanKind currentPlanKind2;
        PlanTrailing planTrailing2;
        PlanDetail planDetail2;
        CurrentPlanAction currentPlanAction2;
        boolean z2;
        if ((i & 32) != 0) {
            planFooter = PlanFooter.Website;
        }
        PlanFooter planFooter2 = planFooter;
        UpgradeCard upgradeCard2 = (i & 64) != 0 ? null : upgradeCard;
        if ((i & 128) != 0) {
            playManageLink2 = null;
            currentPlanKind2 = currentPlanKind;
            planDetail2 = planDetail;
            currentPlanAction2 = currentPlanAction;
            z2 = z;
            planTrailing2 = planTrailing;
        } else {
            playManageLink2 = playManageLink;
            currentPlanKind2 = currentPlanKind;
            planTrailing2 = planTrailing;
            planDetail2 = planDetail;
            currentPlanAction2 = currentPlanAction;
            z2 = z;
        }
        return previewCurrentOnly(currentPlanKind2, planTrailing2, planDetail2, currentPlanAction2, z2, planFooter2, upgradeCard2, playManageLink2);
    }

    private static final PlanPageUiState.Content previewFree(PlanPricingState planPricingState, String str, boolean z) {
        return new PlanPageUiState.Content(new CurrentPlanCard(CurrentPlanKind.Free, PlanTrailing.None.INSTANCE, null, CurrentPlanAction.None.INSTANCE, false, PaymentRepository.DISPLAY_NAME_FREE, null, 64, null), new UpgradeCard(UpgradeKind.Pro, planPricingState, str, z), PlanFooter.Website);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer toastMessage(ExploreOutcome exploreOutcome) {
        int i = WhenMappings.$EnumSwitchMapping$0[exploreOutcome.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return Integer.valueOf(C1966R.string.paywall_suppressed_toast);
        }
        if (i == 3) {
            return Integer.valueOf(C1966R.string.plan_verify_failed_toast);
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlanTrailing.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.payment.repository.PaymentRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanTrailing;", "", "None", PaymentRepository.DISPLAY_NAME_FREE, "MonthlyPrice", "Lcom/wispr/ui/payment/plan/PlanTrailing$Free;", "Lcom/wispr/ui/payment/plan/PlanTrailing$MonthlyPrice;", "Lcom/wispr/ui/payment/plan/PlanTrailing$None;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface PlanTrailing {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanTrailing$Free;", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Free implements PlanTrailing {
        public static final int $stable = 0;
        public static final Free INSTANCE = new Free();

        private Free() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Free);
        }

        public int hashCode() {
            return -1910377638;
        }

        public String toString() {
            return PaymentRepository.DISPLAY_NAME_FREE;
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanTrailing$MonthlyPrice;", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "formatted", "", "<init>", "(Ljava/lang/String;)V", "getFormatted", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class MonthlyPrice implements PlanTrailing {
        public static final int $stable = 0;
        private final String formatted;

        public MonthlyPrice(String str) {
            str.getClass();
            this.formatted = str;
        }

        public static /* synthetic */ MonthlyPrice copy$default(MonthlyPrice monthlyPrice, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = monthlyPrice.formatted;
            }
            return monthlyPrice.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public final MonthlyPrice copy(String formatted) {
            formatted.getClass();
            return new MonthlyPrice(formatted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MonthlyPrice) && Intrinsics.m14858c(this.formatted, ((MonthlyPrice) other).formatted);
        }

        public final String getFormatted() {
            return this.formatted;
        }

        public int hashCode() {
            return this.formatted.hashCode();
        }

        public String toString() {
            return db0.m9160j("MonthlyPrice(formatted=", this.formatted, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlanTrailing$None;", "Lcom/wispr/ui/payment/plan/PlanTrailing;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class None implements PlanTrailing {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return -1910141914;
        }

        public String toString() {
            return "None";
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/PlayManageLink.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\u0002\b\u0011¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/PlayManageLink;", "", "storeProductId", "", "<init>", "(Ljava/lang/String;)V", "getStoreProductId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlayManageLink {
    public static final int $stable = 0;
    private final String storeProductId;

    public PlayManageLink(String str) {
        this.storeProductId = str;
    }

    public static /* synthetic */ PlayManageLink copy$default(PlayManageLink playManageLink, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playManageLink.storeProductId;
        }
        return playManageLink.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStoreProductId() {
        return this.storeProductId;
    }

    public final PlayManageLink copy(String storeProductId) {
        return new PlayManageLink(storeProductId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlayManageLink) && Intrinsics.m14858c(this.storeProductId, ((PlayManageLink) other).storeProductId);
    }

    public final String getStoreProductId() {
        return this.storeProductId;
    }

    public int hashCode() {
        String str = this.storeProductId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return db0.m9160j("PlayManageLink(storeProductId=", this.storeProductId, ")");
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/SubscriptionOrigin.java =====
package com.wispr.p010ui.payment.plan;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.extension.PlanExtensionKt;
import com.wispr.payment.model.SubscriptionStore;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \t2\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", "", "Org", "Desktop", "Play", "AppStore", "OtherStore", "Basic", "Unresolved", "Companion", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$AppStore;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Basic;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Desktop;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Org;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$OtherStore;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Play;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Unresolved;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface SubscriptionOrigin {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$AppStore;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "<init>", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class AppStore implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final PlanState.PlanLoaded plan;

        public AppStore(PlanState.PlanLoaded planLoaded) {
            this.plan = planLoaded;
        }

        public static /* synthetic */ AppStore copy$default(AppStore appStore, PlanState.PlanLoaded planLoaded, int i, Object obj) {
            if ((i & 1) != 0) {
                planLoaded = appStore.plan;
            }
            return appStore.copy(planLoaded);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public final AppStore copy(PlanState.PlanLoaded plan) {
            return new AppStore(plan);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppStore) && Intrinsics.m14858c(this.plan, ((AppStore) other).plan);
        }

        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public int hashCode() {
            PlanState.PlanLoaded planLoaded = this.plan;
            if (planLoaded == null) {
                return 0;
            }
            return planLoaded.hashCode();
        }

        public String toString() {
            return "AppStore(plan=" + this.plan + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Basic;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState;", "<init>", "(Lcom/wispr/payment/repository/PlanState;)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Basic implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final PlanState plan;

        public Basic(PlanState planState) {
            planState.getClass();
            this.plan = planState;
        }

        public static /* synthetic */ Basic copy$default(Basic basic, PlanState planState, int i, Object obj) {
            if ((i & 1) != 0) {
                planState = basic.plan;
            }
            return basic.copy(planState);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState getPlan() {
            return this.plan;
        }

        public final Basic copy(PlanState plan) {
            plan.getClass();
            return new Basic(plan);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Basic) && Intrinsics.m14858c(this.plan, ((Basic) other).plan);
        }

        public final PlanState getPlan() {
            return this.plan;
        }

        public int hashCode() {
            return this.plan.hashCode();
        }

        public String toString() {
            return "Basic(plan=" + this.plan + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0018\u0010\n\u001a\u00020\u000b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\r¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Companion;", "", "<init>", "()V", "resolve", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", "planState", "Lcom/wispr/payment/repository/PlanState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "isRevenueCatSourced", "", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;)Z", "storeOrigin", CustomerIoInteractor.TRAIT_PLAN, ProductResponseJsonKeys.STORE, "Lcom/wispr/payment/model/SubscriptionStore;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SubscriptionStore.values().length];
                try {
                    iArr[SubscriptionStore.Play.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SubscriptionStore.AppStore.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SubscriptionStore.Promotional.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SubscriptionStore.Other.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SubscriptionStore.Unknown.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        private final boolean isRevenueCatSourced(PlanState.PlanLoaded planLoaded) {
            return Intrinsics.m14858c(planLoaded.getSubscriptionSource(), PaymentRepository.SOURCE_REVENUECAT);
        }

        private final SubscriptionOrigin storeOrigin(PlanState.PlanLoaded plan, StoreEntitlement entitlement, SubscriptionStore store) {
            int i = WhenMappings.$EnumSwitchMapping$0[store.ordinal()];
            boolean z = false;
            if (i == 1) {
                if (entitlement != null) {
                    z = entitlement.getWillRenew();
                } else {
                    if (!(plan != null ? Intrinsics.m14858c(plan.getCancelAtPeriodEnd(), Boolean.TRUE) : false)) {
                        z = true;
                    }
                }
                return new Play(plan, entitlement, z);
            }
            if (i == 2) {
                return new AppStore(plan);
            }
            if (i == 3) {
                return new OtherStore(plan, true);
            }
            if (i == 4 || i == 5) {
                return new OtherStore(plan, false);
            }
            ra0.m18540d();
            return null;
        }

        public final SubscriptionOrigin resolve(PlanState planState, StoreEntitlement entitlement) {
            planState.getClass();
            if (entitlement == null || !entitlement.isProActive()) {
                entitlement = null;
            }
            SubscriptionStore parse = entitlement != null ? SubscriptionStore.INSTANCE.parse(entitlement.getStore()) : null;
            StoreEntitlement storeEntitlement = (entitlement == null || parse != SubscriptionStore.Play) ? null : entitlement;
            PlanState.PlanLoaded planLoaded = planState instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) planState : null;
            if (planState instanceof PlanState.PlanHidden) {
                return Unresolved.INSTANCE;
            }
            if (planLoaded != null && (planLoaded.isEnterprise() || PlanExtensionKt.isOrgPlan(planLoaded.getPlanType()))) {
                return new Org(planLoaded, storeEntitlement);
            }
            if (planLoaded != null && !planLoaded.isBasic() && !isRevenueCatSourced(planLoaded)) {
                return new Desktop(planLoaded, storeEntitlement);
            }
            if (planLoaded == null || planLoaded.isBasic()) {
                return parse != null ? storeOrigin(planLoaded, entitlement, parse) : (planLoaded != null || (planState instanceof PlanState.PlanError)) ? new Basic(planState) : Unresolved.INSTANCE;
            }
            if (parse == null) {
                parse = planLoaded.getStore();
            }
            return storeOrigin(planLoaded, entitlement, parse);
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Desktop;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "playEntitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "<init>", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;Lcom/wispr/payment/subscription/StoreEntitlement;)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "getPlayEntitlement", "()Lcom/wispr/payment/subscription/StoreEntitlement;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Desktop implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final PlanState.PlanLoaded plan;
        private final StoreEntitlement playEntitlement;

        public Desktop(PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement) {
            planLoaded.getClass();
            this.plan = planLoaded;
            this.playEntitlement = storeEntitlement;
        }

        public static /* synthetic */ Desktop copy$default(Desktop desktop, PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement, int i, Object obj) {
            if ((i & 1) != 0) {
                planLoaded = desktop.plan;
            }
            if ((i & 2) != 0) {
                storeEntitlement = desktop.playEntitlement;
            }
            return desktop.copy(planLoaded, storeEntitlement);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final StoreEntitlement getPlayEntitlement() {
            return this.playEntitlement;
        }

        public final Desktop copy(PlanState.PlanLoaded plan, StoreEntitlement playEntitlement) {
            plan.getClass();
            return new Desktop(plan, playEntitlement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Desktop)) {
                return false;
            }
            Desktop desktop = (Desktop) other;
            return Intrinsics.m14858c(this.plan, desktop.plan) && Intrinsics.m14858c(this.playEntitlement, desktop.playEntitlement);
        }

        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public final StoreEntitlement getPlayEntitlement() {
            return this.playEntitlement;
        }

        public int hashCode() {
            int hashCode = this.plan.hashCode() * 31;
            StoreEntitlement storeEntitlement = this.playEntitlement;
            return hashCode + (storeEntitlement == null ? 0 : storeEntitlement.hashCode());
        }

        public String toString() {
            return "Desktop(plan=" + this.plan + ", playEntitlement=" + this.playEntitlement + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Org;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "playEntitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "<init>", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;Lcom/wispr/payment/subscription/StoreEntitlement;)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "getPlayEntitlement", "()Lcom/wispr/payment/subscription/StoreEntitlement;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Org implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final PlanState.PlanLoaded plan;
        private final StoreEntitlement playEntitlement;

        public Org(PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement) {
            planLoaded.getClass();
            this.plan = planLoaded;
            this.playEntitlement = storeEntitlement;
        }

        public static /* synthetic */ Org copy$default(Org org2, PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement, int i, Object obj) {
            if ((i & 1) != 0) {
                planLoaded = org2.plan;
            }
            if ((i & 2) != 0) {
                storeEntitlement = org2.playEntitlement;
            }
            return org2.copy(planLoaded, storeEntitlement);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final StoreEntitlement getPlayEntitlement() {
            return this.playEntitlement;
        }

        public final Org copy(PlanState.PlanLoaded plan, StoreEntitlement playEntitlement) {
            plan.getClass();
            return new Org(plan, playEntitlement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Org)) {
                return false;
            }
            Org org2 = (Org) other;
            return Intrinsics.m14858c(this.plan, org2.plan) && Intrinsics.m14858c(this.playEntitlement, org2.playEntitlement);
        }

        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public final StoreEntitlement getPlayEntitlement() {
            return this.playEntitlement;
        }

        public int hashCode() {
            int hashCode = this.plan.hashCode() * 31;
            StoreEntitlement storeEntitlement = this.playEntitlement;
            return hashCode + (storeEntitlement == null ? 0 : storeEntitlement.hashCode());
        }

        public String toString() {
            return "Org(plan=" + this.plan + ", playEntitlement=" + this.playEntitlement + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$OtherStore;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "promotional", "", "<init>", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;Z)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "getPromotional", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class OtherStore implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final PlanState.PlanLoaded plan;
        private final boolean promotional;

        public OtherStore(PlanState.PlanLoaded planLoaded, boolean z) {
            this.plan = planLoaded;
            this.promotional = z;
        }

        public static /* synthetic */ OtherStore copy$default(OtherStore otherStore, PlanState.PlanLoaded planLoaded, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                planLoaded = otherStore.plan;
            }
            if ((i & 2) != 0) {
                z = otherStore.promotional;
            }
            return otherStore.copy(planLoaded, z);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getPromotional() {
            return this.promotional;
        }

        public final OtherStore copy(PlanState.PlanLoaded plan, boolean promotional) {
            return new OtherStore(plan, promotional);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtherStore)) {
                return false;
            }
            OtherStore otherStore = (OtherStore) other;
            return Intrinsics.m14858c(this.plan, otherStore.plan) && this.promotional == otherStore.promotional;
        }

        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public final boolean getPromotional() {
            return this.promotional;
        }

        public int hashCode() {
            PlanState.PlanLoaded planLoaded = this.plan;
            return Boolean.hashCode(this.promotional) + ((planLoaded == null ? 0 : planLoaded.hashCode()) * 31);
        }

        public String toString() {
            return "OtherStore(plan=" + this.plan + ", promotional=" + this.promotional + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Play;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "willRenew", "", "<init>", "(Lcom/wispr/payment/repository/PlanState$PlanLoaded;Lcom/wispr/payment/subscription/StoreEntitlement;Z)V", "getPlan", "()Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "getEntitlement", "()Lcom/wispr/payment/subscription/StoreEntitlement;", "getWillRenew", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Play implements SubscriptionOrigin {
        public static final int $stable = 8;
        private final StoreEntitlement entitlement;
        private final PlanState.PlanLoaded plan;
        private final boolean willRenew;

        public Play(PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement, boolean z) {
            this.plan = planLoaded;
            this.entitlement = storeEntitlement;
            this.willRenew = z;
        }

        public static /* synthetic */ Play copy$default(Play play, PlanState.PlanLoaded planLoaded, StoreEntitlement storeEntitlement, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                planLoaded = play.plan;
            }
            if ((i & 2) != 0) {
                storeEntitlement = play.entitlement;
            }
            if ((i & 4) != 0) {
                z = play.willRenew;
            }
            return play.copy(planLoaded, storeEntitlement, z);
        }

        /* renamed from: component1, reason: from getter */
        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getWillRenew() {
            return this.willRenew;
        }

        public final Play copy(PlanState.PlanLoaded plan, StoreEntitlement entitlement, boolean willRenew) {
            return new Play(plan, entitlement, willRenew);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Play)) {
                return false;
            }
            Play play = (Play) other;
            return Intrinsics.m14858c(this.plan, play.plan) && Intrinsics.m14858c(this.entitlement, play.entitlement) && this.willRenew == play.willRenew;
        }

        public final StoreEntitlement getEntitlement() {
            return this.entitlement;
        }

        public final PlanState.PlanLoaded getPlan() {
            return this.plan;
        }

        public final boolean getWillRenew() {
            return this.willRenew;
        }

        public int hashCode() {
            PlanState.PlanLoaded planLoaded = this.plan;
            int hashCode = (planLoaded == null ? 0 : planLoaded.hashCode()) * 31;
            StoreEntitlement storeEntitlement = this.entitlement;
            return Boolean.hashCode(this.willRenew) + ((hashCode + (storeEntitlement != null ? storeEntitlement.hashCode() : 0)) * 31);
        }

        public String toString() {
            PlanState.PlanLoaded planLoaded = this.plan;
            StoreEntitlement storeEntitlement = this.entitlement;
            boolean z = this.willRenew;
            StringBuilder sb = new StringBuilder("Play(plan=");
            sb.append(planLoaded);
            sb.append(", entitlement=");
            sb.append(storeEntitlement);
            sb.append(", willRenew=");
            return AbstractC2387g.m11489k(sb, z, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/SubscriptionOrigin$Unresolved;", "Lcom/wispr/ui/payment/plan/SubscriptionOrigin;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unresolved implements SubscriptionOrigin {
        public static final int $stable = 0;
        public static final Unresolved INSTANCE = new Unresolved();

        private Unresolved() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unresolved);
        }

        public int hashCode() {
            return 1897323841;
        }

        public String toString() {
            return "Unresolved";
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/UpgradeCard.java =====
package com.wispr.p010ui.payment.plan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\u0002\b\u001f¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/UpgradeCard;", "", "kind", "Lcom/wispr/ui/payment/plan/UpgradeKind;", "pricing", "Lcom/wispr/ui/payment/plan/PlanPricingState;", "startsAtMonthly", "", "exploreEnabled", "", "<init>", "(Lcom/wispr/ui/payment/plan/UpgradeKind;Lcom/wispr/ui/payment/plan/PlanPricingState;Ljava/lang/String;Z)V", "getKind", "()Lcom/wispr/ui/payment/plan/UpgradeKind;", "getPricing", "()Lcom/wispr/ui/payment/plan/PlanPricingState;", "getStartsAtMonthly", "()Ljava/lang/String;", "getExploreEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpgradeCard {
    public static final int $stable = 0;
    private final boolean exploreEnabled;
    private final UpgradeKind kind;
    private final PlanPricingState pricing;
    private final String startsAtMonthly;

    public UpgradeCard(UpgradeKind upgradeKind, PlanPricingState planPricingState, String str, boolean z) {
        upgradeKind.getClass();
        planPricingState.getClass();
        this.kind = upgradeKind;
        this.pricing = planPricingState;
        this.startsAtMonthly = str;
        this.exploreEnabled = z;
    }

    public static /* synthetic */ UpgradeCard copy$default(UpgradeCard upgradeCard, UpgradeKind upgradeKind, PlanPricingState planPricingState, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            upgradeKind = upgradeCard.kind;
        }
        if ((i & 2) != 0) {
            planPricingState = upgradeCard.pricing;
        }
        if ((i & 4) != 0) {
            str = upgradeCard.startsAtMonthly;
        }
        if ((i & 8) != 0) {
            z = upgradeCard.exploreEnabled;
        }
        return upgradeCard.copy(upgradeKind, planPricingState, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final UpgradeKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final PlanPricingState getPricing() {
        return this.pricing;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStartsAtMonthly() {
        return this.startsAtMonthly;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getExploreEnabled() {
        return this.exploreEnabled;
    }

    public final UpgradeCard copy(UpgradeKind kind, PlanPricingState pricing, String startsAtMonthly, boolean exploreEnabled) {
        kind.getClass();
        pricing.getClass();
        return new UpgradeCard(kind, pricing, startsAtMonthly, exploreEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeCard)) {
            return false;
        }
        UpgradeCard upgradeCard = (UpgradeCard) other;
        return this.kind == upgradeCard.kind && Intrinsics.m14858c(this.pricing, upgradeCard.pricing) && Intrinsics.m14858c(this.startsAtMonthly, upgradeCard.startsAtMonthly) && this.exploreEnabled == upgradeCard.exploreEnabled;
    }

    public final boolean getExploreEnabled() {
        return this.exploreEnabled;
    }

    public final UpgradeKind getKind() {
        return this.kind;
    }

    public final PlanPricingState getPricing() {
        return this.pricing;
    }

    public final String getStartsAtMonthly() {
        return this.startsAtMonthly;
    }

    public int hashCode() {
        int hashCode = (this.pricing.hashCode() + (this.kind.hashCode() * 31)) * 31;
        String str = this.startsAtMonthly;
        return Boolean.hashCode(this.exploreEnabled) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        return "UpgradeCard(kind=" + this.kind + ", pricing=" + this.pricing + ", startsAtMonthly=" + this.startsAtMonthly + ", exploreEnabled=" + this.exploreEnabled + ")";
    }
}

// ===== FILE: com/wispr/p010ui/payment/plan/UpgradeKind.java =====
package com.wispr.p010ui.payment.plan;

import com.wispr.payment.repository.PaymentRepository;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14736d2 = {"Lcom/wispr/ui/payment/plan/UpgradeKind;", "", "<init>", "(Ljava/lang/String;I)V", "Pro", PaymentRepository.DISPLAY_NAME_ENTERPRISE, "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UpgradeKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ UpgradeKind[] $VALUES;
    public static final UpgradeKind Pro = new UpgradeKind("Pro", 0);
    public static final UpgradeKind Enterprise = new UpgradeKind(PaymentRepository.DISPLAY_NAME_ENTERPRISE, 1);

    private static final /* synthetic */ UpgradeKind[] $values() {
        return new UpgradeKind[]{Pro, Enterprise};
    }

    static {
        UpgradeKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private UpgradeKind(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static UpgradeKind valueOf(String str) {
        return (UpgradeKind) Enum.valueOf(UpgradeKind.class, str);
    }

    public static UpgradeKind[] values() {
        return (UpgradeKind[]) $VALUES.clone();
    }
}
