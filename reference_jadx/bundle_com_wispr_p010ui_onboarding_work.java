
// ===== FILE: com/wispr/p010ui/onboarding/work/AboutYourselfUiState.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.data.onboarding.OnboardingAnswerKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J;\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u001aHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017Ê\u0001\u0002\b&¨\u0006%"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;", "", "roleOrder", "", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", OnboardingAnswerKeys.ROLE, "roleType", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "submission", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "<init>", "(Ljava/util/List;Lcom/wispr/ui/onboarding/work/OnboardingRole;Lcom/wispr/ui/onboarding/work/OnboardingRoleType;Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;)V", "getRoleOrder", "()Ljava/util/List;", "getRole", "()Lcom/wispr/ui/onboarding/work/OnboardingRole;", "getRoleType", "()Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "getSubmission", "()Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "showsRoleType", "", "getShowsRoleType", "()Z", "canSubmit", "otherRoleText", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AboutYourselfUiState {
    public static final int $stable = 0;
    private final OnboardingRole role;
    private final List<OnboardingRole> roleOrder;
    private final OnboardingRoleType roleType;
    private final WorkAnswersSubmission submission;

    public /* synthetic */ AboutYourselfUiState(List list, OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, WorkAnswersSubmission workAnswersSubmission, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : onboardingRole, (i & 4) != 0 ? null : onboardingRoleType, (i & 8) != 0 ? WorkAnswersSubmission.Idle : workAnswersSubmission);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AboutYourselfUiState copy$default(AboutYourselfUiState aboutYourselfUiState, List list, OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, WorkAnswersSubmission workAnswersSubmission, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aboutYourselfUiState.roleOrder;
        }
        if ((i & 2) != 0) {
            onboardingRole = aboutYourselfUiState.role;
        }
        if ((i & 4) != 0) {
            onboardingRoleType = aboutYourselfUiState.roleType;
        }
        if ((i & 8) != 0) {
            workAnswersSubmission = aboutYourselfUiState.submission;
        }
        return aboutYourselfUiState.copy(list, onboardingRole, onboardingRoleType, workAnswersSubmission);
    }

    public final boolean canSubmit(String otherRoleText) {
        otherRoleText.getClass();
        return this.submission != WorkAnswersSubmission.Submitting && WorkAnswersKt.isCompleteRoleAnswer(this.role, this.roleType, otherRoleText);
    }

    public final List<OnboardingRole> component1() {
        return this.roleOrder;
    }

    /* renamed from: component2, reason: from getter */
    public final OnboardingRole getRole() {
        return this.role;
    }

    /* renamed from: component3, reason: from getter */
    public final OnboardingRoleType getRoleType() {
        return this.roleType;
    }

    /* renamed from: component4, reason: from getter */
    public final WorkAnswersSubmission getSubmission() {
        return this.submission;
    }

    public final AboutYourselfUiState copy(List<? extends OnboardingRole> roleOrder, OnboardingRole role, OnboardingRoleType roleType, WorkAnswersSubmission submission) {
        roleOrder.getClass();
        submission.getClass();
        return new AboutYourselfUiState(roleOrder, role, roleType, submission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AboutYourselfUiState)) {
            return false;
        }
        AboutYourselfUiState aboutYourselfUiState = (AboutYourselfUiState) other;
        return Intrinsics.m14858c(this.roleOrder, aboutYourselfUiState.roleOrder) && this.role == aboutYourselfUiState.role && this.roleType == aboutYourselfUiState.roleType && this.submission == aboutYourselfUiState.submission;
    }

    public final OnboardingRole getRole() {
        return this.role;
    }

    public final List<OnboardingRole> getRoleOrder() {
        return this.roleOrder;
    }

    public final OnboardingRoleType getRoleType() {
        return this.roleType;
    }

    public final boolean getShowsRoleType() {
        OnboardingRole onboardingRole = this.role;
        return onboardingRole != null && onboardingRole.getRequiresRoleType();
    }

    public final WorkAnswersSubmission getSubmission() {
        return this.submission;
    }

    public int hashCode() {
        int hashCode = this.roleOrder.hashCode() * 31;
        OnboardingRole onboardingRole = this.role;
        int hashCode2 = (hashCode + (onboardingRole == null ? 0 : onboardingRole.hashCode())) * 31;
        OnboardingRoleType onboardingRoleType = this.roleType;
        return this.submission.hashCode() + ((hashCode2 + (onboardingRoleType != null ? onboardingRoleType.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "AboutYourselfUiState(roleOrder=" + this.roleOrder + ", role=" + this.role + ", roleType=" + this.roleType + ", submission=" + this.submission + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AboutYourselfUiState(List<? extends OnboardingRole> list, OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, WorkAnswersSubmission workAnswersSubmission) {
        list.getClass();
        workAnswersSubmission.getClass();
        this.roleOrder = list;
        this.role = onboardingRole;
        this.roleType = onboardingRoleType;
        this.submission = workAnswersSubmission;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/OnboardingRole.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.p010ui.C1966R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001#B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006$"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/OnboardingRole;", "", "wireValue", "", "labelRes", "", "Landroidx/annotation/StringRes;", "requiresRoleType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;IZ)V", "getWireValue", "()Ljava/lang/String;", "getLabelRes", "()I", "getRequiresRoleType", "()Z", "FOUNDER", "CONSULTANT", "OPERATIONS", "DEVELOPER", "PRODUCT", "DATA_ANALYST", "SALES", "MARKETING", "CUSTOMER_SUPPORT", "RECRUITING", "CREATOR", "WRITER", "EDUCATOR", "STUDENT", "LEGAL", "HEALTHCARE", "REAL_ESTATE", "OTHER", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingRole {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ OnboardingRole[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int labelRes;
    private final boolean requiresRoleType;
    private final String wireValue;
    public static final OnboardingRole FOUNDER = new OnboardingRole("FOUNDER", 0, "founder", C1966R.string.onboarding_role_founder, false);
    public static final OnboardingRole CONSULTANT = new OnboardingRole("CONSULTANT", 1, "consultant", C1966R.string.onboarding_role_consultant, false);
    public static final OnboardingRole OPERATIONS = new OnboardingRole("OPERATIONS", 2, "operations", C1966R.string.onboarding_role_operations, false);
    public static final OnboardingRole DEVELOPER = new OnboardingRole("DEVELOPER", 3, "developer", C1966R.string.onboarding_role_developer, true);
    public static final OnboardingRole PRODUCT = new OnboardingRole("PRODUCT", 4, "product", C1966R.string.onboarding_role_product, true);
    public static final OnboardingRole DATA_ANALYST = new OnboardingRole("DATA_ANALYST", 5, "data_analyst", C1966R.string.onboarding_role_data_analyst, true);
    public static final OnboardingRole SALES = new OnboardingRole("SALES", 6, "sales", C1966R.string.onboarding_role_sales, true);
    public static final OnboardingRole MARKETING = new OnboardingRole("MARKETING", 7, "marketing", C1966R.string.onboarding_role_marketing, true);
    public static final OnboardingRole CUSTOMER_SUPPORT = new OnboardingRole("CUSTOMER_SUPPORT", 8, "customer_support", C1966R.string.onboarding_role_customer_support, true);
    public static final OnboardingRole RECRUITING = new OnboardingRole("RECRUITING", 9, "recruiting", C1966R.string.onboarding_role_recruiting, false);
    public static final OnboardingRole CREATOR = new OnboardingRole("CREATOR", 10, "creator", C1966R.string.onboarding_role_creator, false);
    public static final OnboardingRole WRITER = new OnboardingRole("WRITER", 11, "writer", C1966R.string.onboarding_role_writer, true);
    public static final OnboardingRole EDUCATOR = new OnboardingRole("EDUCATOR", 12, "educator", C1966R.string.onboarding_role_educator, true);
    public static final OnboardingRole STUDENT = new OnboardingRole("STUDENT", 13, "student", C1966R.string.onboarding_role_student, false);
    public static final OnboardingRole LEGAL = new OnboardingRole("LEGAL", 14, "legal", C1966R.string.onboarding_role_legal, true);
    public static final OnboardingRole HEALTHCARE = new OnboardingRole("HEALTHCARE", 15, "healthcare", C1966R.string.onboarding_role_healthcare, true);
    public static final OnboardingRole REAL_ESTATE = new OnboardingRole("REAL_ESTATE", 16, "real_estate", C1966R.string.onboarding_role_real_estate, false);
    public static final OnboardingRole OTHER = new OnboardingRole("OTHER", 17, "other", C1966R.string.onboarding_role_other, false);

    private static final /* synthetic */ OnboardingRole[] $values() {
        return new OnboardingRole[]{FOUNDER, CONSULTANT, OPERATIONS, DEVELOPER, PRODUCT, DATA_ANALYST, SALES, MARKETING, CUSTOMER_SUPPORT, RECRUITING, CREATOR, WRITER, EDUCATOR, STUDENT, LEGAL, HEALTHCARE, REAL_ESTATE, OTHER};
    }

    static {
        OnboardingRole[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private OnboardingRole(String str, int i, String str2, int i2, boolean z) {
        this.wireValue = str2;
        this.labelRes = i2;
        this.requiresRoleType = z;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static OnboardingRole valueOf(String str) {
        return (OnboardingRole) Enum.valueOf(OnboardingRole.class, str);
    }

    public static OnboardingRole[] values() {
        return (OnboardingRole[]) $VALUES.clone();
    }

    public final int getLabelRes() {
        return this.labelRes;
    }

    public final boolean getRequiresRoleType() {
        return this.requiresRoleType;
    }

    public final String getWireValue() {
        return this.wireValue;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/OnboardingRole$Companion;", "", "<init>", "()V", "shuffledOrder", "", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", "random", "Lkotlin/random/Random;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<OnboardingRole> shuffledOrder(Random random) {
            random.getClass();
            qm1 entries = OnboardingRole.getEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                if (((OnboardingRole) obj) != OnboardingRole.OTHER) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.m14771b0(C3246b.m14805n(arrayList, random), OnboardingRole.OTHER);
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/OnboardingRoleType.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "", "wireValue", "", "labelRes", "", "Landroidx/annotation/StringRes;", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getWireValue", "()Ljava/lang/String;", "getLabelRes", "()I", "EXECUTIVE", "DIRECTOR", "MANAGER", "INDIVIDUAL_CONTRIBUTOR", "FREELANCER", "OTHER", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingRoleType {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ OnboardingRoleType[] $VALUES;
    private final int labelRes;
    private final String wireValue;
    public static final OnboardingRoleType EXECUTIVE = new OnboardingRoleType("EXECUTIVE", 0, "executive", C1966R.string.onboarding_role_type_executive);
    public static final OnboardingRoleType DIRECTOR = new OnboardingRoleType("DIRECTOR", 1, "director", C1966R.string.onboarding_role_type_director);
    public static final OnboardingRoleType MANAGER = new OnboardingRoleType("MANAGER", 2, "manager", C1966R.string.onboarding_role_type_manager);
    public static final OnboardingRoleType INDIVIDUAL_CONTRIBUTOR = new OnboardingRoleType("INDIVIDUAL_CONTRIBUTOR", 3, "individual_contributor", C1966R.string.onboarding_role_type_individual_contributor);
    public static final OnboardingRoleType FREELANCER = new OnboardingRoleType("FREELANCER", 4, "freelancer", C1966R.string.onboarding_role_type_freelancer);
    public static final OnboardingRoleType OTHER = new OnboardingRoleType("OTHER", 5, "other", C1966R.string.onboarding_role_type_other);

    private static final /* synthetic */ OnboardingRoleType[] $values() {
        return new OnboardingRoleType[]{EXECUTIVE, DIRECTOR, MANAGER, INDIVIDUAL_CONTRIBUTOR, FREELANCER, OTHER};
    }

    static {
        OnboardingRoleType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private OnboardingRoleType(String str, int i, String str2, int i2) {
        this.wireValue = str2;
        this.labelRes = i2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static OnboardingRoleType valueOf(String str) {
        return (OnboardingRoleType) Enum.valueOf(OnboardingRoleType.class, str);
    }

    public static OnboardingRoleType[] values() {
        return (OnboardingRoleType[]) $VALUES.clone();
    }

    public final int getLabelRes() {
        return this.labelRes;
    }

    public final String getWireValue() {
        return this.wireValue;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/PendingWorkQuestions.java =====
package com.wispr.p010ui.onboarding.work;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "", "askRole", "", "askWorkEnvironment", "<init>", "(ZZ)V", "getAskRole", "()Z", "getAskWorkEnvironment", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PendingWorkQuestions {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PendingWorkQuestions NONE = new PendingWorkQuestions(false, false);
    private final boolean askRole;
    private final boolean askWorkEnvironment;

    public PendingWorkQuestions(boolean z, boolean z2) {
        this.askRole = z;
        this.askWorkEnvironment = z2;
    }

    public static /* synthetic */ PendingWorkQuestions copy$default(PendingWorkQuestions pendingWorkQuestions, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pendingWorkQuestions.askRole;
        }
        if ((i & 2) != 0) {
            z2 = pendingWorkQuestions.askWorkEnvironment;
        }
        return pendingWorkQuestions.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAskRole() {
        return this.askRole;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAskWorkEnvironment() {
        return this.askWorkEnvironment;
    }

    public final PendingWorkQuestions copy(boolean askRole, boolean askWorkEnvironment) {
        return new PendingWorkQuestions(askRole, askWorkEnvironment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingWorkQuestions)) {
            return false;
        }
        PendingWorkQuestions pendingWorkQuestions = (PendingWorkQuestions) other;
        return this.askRole == pendingWorkQuestions.askRole && this.askWorkEnvironment == pendingWorkQuestions.askWorkEnvironment;
    }

    public final boolean getAskRole() {
        return this.askRole;
    }

    public final boolean getAskWorkEnvironment() {
        return this.askWorkEnvironment;
    }

    public int hashCode() {
        return Boolean.hashCode(this.askWorkEnvironment) + (Boolean.hashCode(this.askRole) * 31);
    }

    public String toString() {
        return "PendingWorkQuestions(askRole=" + this.askRole + ", askWorkEnvironment=" + this.askWorkEnvironment + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/PendingWorkQuestions$Companion;", "", "<init>", "()V", "NONE", "Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "getNONE", "()Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "from", "saved", "", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PendingWorkQuestions from(Map<String, String> saved) {
            return new PendingWorkQuestions(!r2.getHasRole(), SavedWorkAnswers.INSTANCE.parse(saved).getWorkEnvironment() == null);
        }

        public final PendingWorkQuestions getNONE() {
            return PendingWorkQuestions.NONE;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/SavedWorkAnswers.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.data.onboarding.OnboardingAnswerKeys;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/SavedWorkAnswers;", "", OnboardingAnswerKeys.ROLE, "Lcom/wispr/ui/onboarding/work/OnboardingRole;", "otherRoleText", "", "roleType", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "workEnvironment", "Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "<init>", "(Lcom/wispr/ui/onboarding/work/OnboardingRole;Ljava/lang/String;Lcom/wispr/ui/onboarding/work/OnboardingRoleType;Lcom/wispr/ui/onboarding/work/WorkEnvironment;)V", "getRole", "()Lcom/wispr/ui/onboarding/work/OnboardingRole;", "getOtherRoleText", "()Ljava/lang/String;", "getRoleType", "()Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "getWorkEnvironment", "()Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "hasRole", "", "getHasRole", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SavedWorkAnswers {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String otherRoleText;
    private final OnboardingRole role;
    private final OnboardingRoleType roleType;
    private final WorkEnvironment workEnvironment;

    public SavedWorkAnswers(OnboardingRole onboardingRole, String str, OnboardingRoleType onboardingRoleType, WorkEnvironment workEnvironment) {
        str.getClass();
        this.role = onboardingRole;
        this.otherRoleText = str;
        this.roleType = onboardingRoleType;
        this.workEnvironment = workEnvironment;
    }

    public static /* synthetic */ SavedWorkAnswers copy$default(SavedWorkAnswers savedWorkAnswers, OnboardingRole onboardingRole, String str, OnboardingRoleType onboardingRoleType, WorkEnvironment workEnvironment, int i, Object obj) {
        if ((i & 1) != 0) {
            onboardingRole = savedWorkAnswers.role;
        }
        if ((i & 2) != 0) {
            str = savedWorkAnswers.otherRoleText;
        }
        if ((i & 4) != 0) {
            onboardingRoleType = savedWorkAnswers.roleType;
        }
        if ((i & 8) != 0) {
            workEnvironment = savedWorkAnswers.workEnvironment;
        }
        return savedWorkAnswers.copy(onboardingRole, str, onboardingRoleType, workEnvironment);
    }

    /* renamed from: component1, reason: from getter */
    public final OnboardingRole getRole() {
        return this.role;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOtherRoleText() {
        return this.otherRoleText;
    }

    /* renamed from: component3, reason: from getter */
    public final OnboardingRoleType getRoleType() {
        return this.roleType;
    }

    /* renamed from: component4, reason: from getter */
    public final WorkEnvironment getWorkEnvironment() {
        return this.workEnvironment;
    }

    public final SavedWorkAnswers copy(OnboardingRole role, String otherRoleText, OnboardingRoleType roleType, WorkEnvironment workEnvironment) {
        otherRoleText.getClass();
        return new SavedWorkAnswers(role, otherRoleText, roleType, workEnvironment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedWorkAnswers)) {
            return false;
        }
        SavedWorkAnswers savedWorkAnswers = (SavedWorkAnswers) other;
        return this.role == savedWorkAnswers.role && Intrinsics.m14858c(this.otherRoleText, savedWorkAnswers.otherRoleText) && this.roleType == savedWorkAnswers.roleType && this.workEnvironment == savedWorkAnswers.workEnvironment;
    }

    public final boolean getHasRole() {
        return WorkAnswersKt.isCompleteRoleAnswer(this.role, this.roleType, this.otherRoleText);
    }

    public final String getOtherRoleText() {
        return this.otherRoleText;
    }

    public final OnboardingRole getRole() {
        return this.role;
    }

    public final OnboardingRoleType getRoleType() {
        return this.roleType;
    }

    public final WorkEnvironment getWorkEnvironment() {
        return this.workEnvironment;
    }

    public int hashCode() {
        OnboardingRole onboardingRole = this.role;
        int m20974f = xp5.m20974f((onboardingRole == null ? 0 : onboardingRole.hashCode()) * 31, this.otherRoleText, 31);
        OnboardingRoleType onboardingRoleType = this.roleType;
        int hashCode = (m20974f + (onboardingRoleType == null ? 0 : onboardingRoleType.hashCode())) * 31;
        WorkEnvironment workEnvironment = this.workEnvironment;
        return hashCode + (workEnvironment != null ? workEnvironment.hashCode() : 0);
    }

    public String toString() {
        return "SavedWorkAnswers(role=" + this.role + ", otherRoleText=" + this.otherRoleText + ", roleType=" + this.roleType + ", workEnvironment=" + this.workEnvironment + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\t"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/SavedWorkAnswers$Companion;", "", "<init>", "()V", "parse", "Lcom/wispr/ui/onboarding/work/SavedWorkAnswers;", "answers", "", "", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SavedWorkAnswers parse(Map<String, String> answers) {
            Object obj;
            OnboardingRole onboardingRole;
            Object obj2;
            Object obj3 = null;
            String str = answers != null ? answers.get(OnboardingAnswerKeys.ROLE) : null;
            if (str == null) {
                str = "";
            }
            boolean m15213t = C3328d.m15213t(str, WorkAnswersKt.OTHER_ROLE_PREFIX, false);
            if (m15213t) {
                onboardingRole = OnboardingRole.OTHER;
            } else {
                Iterator<E> it = OnboardingRole.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.m14858c(((OnboardingRole) obj).getWireValue(), str)) {
                        break;
                    }
                }
                onboardingRole = (OnboardingRole) obj;
            }
            String str2 = answers != null ? answers.get(OnboardingAnswerKeys.INDUSTRY) : null;
            String str3 = answers != null ? answers.get(OnboardingAnswerKeys.WORK_ENVIRONMENT) : null;
            String m15173R = m15213t ? StringsKt.m15173R(str, WorkAnswersKt.OTHER_ROLE_PREFIX) : "";
            Iterator<E> it2 = OnboardingRoleType.getEntries().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (Intrinsics.m14858c(((OnboardingRoleType) obj2).getWireValue(), str2)) {
                    break;
                }
            }
            OnboardingRoleType onboardingRoleType = (OnboardingRoleType) obj2;
            if (onboardingRoleType == null || onboardingRole == null || !onboardingRole.getRequiresRoleType()) {
                onboardingRoleType = null;
            }
            Iterator<E> it3 = WorkEnvironment.getEntries().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                if (Intrinsics.m14858c(((WorkEnvironment) next).getWireValue(), str3)) {
                    obj3 = next;
                    break;
                }
            }
            return new SavedWorkAnswers(onboardingRole, m15173R, onboardingRoleType, (WorkEnvironment) obj3);
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkAnswersKt.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.data.onboarding.OnboardingAnswerKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.text.StringsKt;
import p000.db0;

@Metadata(m14735d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001H\u0000\u001a&\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14736d2 = {"OTHER_ROLE_PREFIX", "", "OTHER_ROLE_MAX_LENGTH", "", "isCompleteRoleAnswer", "", OnboardingAnswerKeys.ROLE, "Lcom/wispr/ui/onboarding/work/OnboardingRole;", "roleType", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "otherRoleText", "roleWireValue", "aboutYourselfAnswers", "", "state", "Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WorkAnswersKt {
    public static final int OTHER_ROLE_MAX_LENGTH = 100;
    public static final String OTHER_ROLE_PREFIX = "other: ";

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r4 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<String, String> aboutYourselfAnswers(AboutYourselfUiState aboutYourselfUiState, String str) {
        String str2;
        aboutYourselfUiState.getClass();
        str.getClass();
        OnboardingRole role = aboutYourselfUiState.getRole();
        if (role == null) {
            return null;
        }
        Pair pair = new Pair(OnboardingAnswerKeys.ROLE, roleWireValue(role, str));
        OnboardingRoleType roleType = aboutYourselfUiState.getRoleType();
        if (roleType != null) {
            OnboardingRoleType onboardingRoleType = role.getRequiresRoleType() ? roleType : null;
            if (onboardingRoleType != null) {
                str2 = onboardingRoleType.getWireValue();
            }
        }
        str2 = "";
        return C3248c.m14838f(pair, new Pair(OnboardingAnswerKeys.INDUSTRY, str2));
    }

    public static final boolean isCompleteRoleAnswer(OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, String str) {
        str.getClass();
        if (onboardingRole == null) {
            return false;
        }
        return onboardingRole == OnboardingRole.OTHER ? !StringsKt.m15169N(str) : (onboardingRole.getRequiresRoleType() && onboardingRoleType == null) ? false : true;
    }

    public static final String roleWireValue(OnboardingRole onboardingRole, String str) {
        onboardingRole.getClass();
        str.getClass();
        return onboardingRole == OnboardingRole.OTHER ? db0.m9159i(OTHER_ROLE_PREFIX, StringsKt.m15189h0(str).toString()) : onboardingRole.getWireValue();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkAnswersStateHolder$submit$job$1.java =====
package com.wispr.p010ui.onboarding.work;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.work.WorkAnswersStateHolder$submit$job$1", m19201f = "WorkAnswersStateHolder.kt", m19202l = {126, 127, 128, 132}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WorkAnswersStateHolder$submit$job$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ Map f14742A;

    /* renamed from: B */
    public final /* synthetic */ Function1 f14743B;

    /* renamed from: L */
    public final /* synthetic */ Function2 f14744L;

    /* renamed from: d */
    public WorkAnswersStateHolder f14745d;

    /* renamed from: e */
    public Map f14746e;

    /* renamed from: i */
    public int f14747i;

    /* renamed from: v */
    public /* synthetic */ Object f14748v;

    /* renamed from: w */
    public final /* synthetic */ WorkAnswersStateHolder f14749w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkAnswersStateHolder$submit$job$1(WorkAnswersStateHolder workAnswersStateHolder, Map map, Function1 function1, Function2 function2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14749w = workAnswersStateHolder;
        this.f14742A = map;
        this.f14743B = function1;
        this.f14744L = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        WorkAnswersStateHolder$submit$job$1 workAnswersStateHolder$submit$job$1 = new WorkAnswersStateHolder$submit$job$1(this.f14749w, this.f14742A, this.f14743B, this.f14744L, nv0Var);
        workAnswersStateHolder$submit$job$1.f14748v = obj;
        return workAnswersStateHolder$submit$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkAnswersStateHolder$submit$job$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        if (r15.invoke(r8, r14) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {all -> 0x0023, blocks: (B:8:0x001e, B:18:0x0030, B:19:0x0082, B:24:0x0090, B:27:0x00a4, B:29:0x0038, B:30:0x006f, B:33:0x003c, B:34:0x0052, B:36:0x005a, B:41:0x0043), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {all -> 0x0023, blocks: (B:8:0x001e, B:18:0x0030, B:19:0x0082, B:24:0x0090, B:27:0x00a4, B:29:0x0038, B:30:0x006f, B:33:0x003c, B:34:0x0052, B:36:0x005a, B:41:0x0043), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Job job;
        AtomicBoolean atomicBoolean;
        Function2 function2;
        long j;
        Map map;
        WorkAnswersStateHolder workAnswersStateHolder;
        Function2 function22;
        CoroutineScope coroutineScope = (CoroutineScope) this.f14748v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14747i;
        Job.Key key = Job.Key.f28624d;
        Map map2 = this.f14742A;
        boolean z = true;
        WorkAnswersStateHolder workAnswersStateHolder2 = this.f14749w;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                function2 = workAnswersStateHolder2.submitAnswers;
                this.f14748v = coroutineScope;
                this.f14747i = 1;
                obj = function2.invoke(map2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        map = this.f14746e;
                        workAnswersStateHolder = this.f14745d;
                        AbstractC3244b.m14748b(obj);
                        function22 = workAnswersStateHolder.submitAnswers;
                        this.f14748v = coroutineScope;
                        this.f14745d = null;
                        this.f14746e = null;
                        this.f14747i = 3;
                        obj = function22.invoke(map, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        Function1 function1 = this.f14743B;
                        if (z) {
                        }
                        return Unit.f27308a;
                    }
                    if (i != 3) {
                        if (i == 4) {
                            AbstractC3244b.m14748b(obj);
                            return Unit.f27308a;
                        }
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        z = false;
                    }
                    Function1 function12 = this.f14743B;
                    if (z) {
                        function12.invoke(WorkAnswersSubmission.Idle);
                        Function2 function23 = this.f14744L;
                        this.f14748v = coroutineScope;
                        this.f14745d = null;
                        this.f14747i = 4;
                    } else {
                        function12.invoke(WorkAnswersSubmission.Failed);
                    }
                    return Unit.f27308a;
                }
                AbstractC3244b.m14748b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                j = workAnswersStateHolder2.retryDelayMs;
                this.f14748v = coroutineScope;
                this.f14745d = workAnswersStateHolder2;
                this.f14746e = map2;
                this.f14747i = 2;
                if (DelayKt.m15300b(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                map = map2;
                workAnswersStateHolder = workAnswersStateHolder2;
                function22 = workAnswersStateHolder.submitAnswers;
                this.f14748v = coroutineScope;
                this.f14745d = null;
                this.f14746e = null;
                this.f14747i = 3;
                obj = function22.invoke(map, this);
                if (obj == coroutineSingletons) {
                }
                if (!((Boolean) obj).booleanValue()) {
                }
            }
            Function1 function122 = this.f14743B;
            if (z) {
            }
            return Unit.f27308a;
        } finally {
            job = workAnswersStateHolder2.submitJob;
            if (job == coroutineScope.getF29181d().get(key)) {
                workAnswersStateHolder2.submitJob = null;
                atomicBoolean = workAnswersStateHolder2.inFlight;
                atomicBoolean.set(false);
            }
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkAnswersStateHolder.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.data.privacy.AudioSharingTelemetry;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.lv6;
import p000.nv0;
import p000.pw5;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JBS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012.\u0010\t\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJg\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112.\u0010\u0015\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0012*\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\u00132\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J=\u0010+\u001a\u00020\u00132.\u0010\u0015\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b+\u0010,J=\u0010-\u001a\u00020\u00132.\u0010\u0015\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R<\u0010\t\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001d\u00108\u001a\b\u0012\u0004\u0012\u000204078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0006078\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00106R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020?078\u0006¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010;R\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010E¨\u0006K"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/WorkAnswersStateHolder;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function2;", "", "", "Lnv0;", "", "submitAnswers", "Lkotlin/random/Random;", "random", "", "retryDelayMs", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/random/Random;J)V", "answers", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "", "setSubmission", "onSaved", "submit", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "clearedFailure", "(Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;)Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "seedFromSaved", "(Ljava/util/Map;)V", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", OnboardingAnswerKeys.ROLE, "onRoleSelected", "(Lcom/wispr/ui/onboarding/work/OnboardingRole;)V", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "roleType", "onRoleTypeSelected", "(Lcom/wispr/ui/onboarding/work/OnboardingRoleType;)V", AudioSharingTelemetry.Content.TEXT, "onOtherRoleTextChanged", "(Ljava/lang/String;)V", "Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "environment", "onWorkEnvironmentSelected", "(Lcom/wispr/ui/onboarding/work/WorkEnvironment;)V", "submitAboutYourself", "(Lkotlin/jvm/functions/Function2;)V", "submitWorkEnvironment", "reset", "(Lkotlin/random/Random;)V", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function2;", "J", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;", "_aboutYourself", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "aboutYourself", "Lkotlinx/coroutines/flow/StateFlow;", "getAboutYourself", "()Lkotlinx/coroutines/flow/StateFlow;", "_otherRoleText", "otherRoleText", "getOtherRoleText", "Lcom/wispr/ui/onboarding/work/WorkEnvironmentUiState;", "_workEnvironment", "workEnvironment", "getWorkEnvironment", "Ljava/util/concurrent/atomic/AtomicBoolean;", "inFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/Job;", "submitJob", "Lkotlinx/coroutines/Job;", "hasSeeded", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WorkAnswersStateHolder {
    public static final long RETRY_DELAY_MS = 1500;
    private final MutableStateFlow<AboutYourselfUiState> _aboutYourself;
    private final MutableStateFlow<String> _otherRoleText;
    private final MutableStateFlow<WorkEnvironmentUiState> _workEnvironment;
    private final StateFlow<AboutYourselfUiState> aboutYourself;
    private final AtomicBoolean hasSeeded;
    private final AtomicBoolean inFlight;
    private final StateFlow<String> otherRoleText;
    private final long retryDelayMs;
    private final CoroutineScope scope;
    private final Function2<Map<String, String>, nv0<? super Boolean>, Object> submitAnswers;
    private Job submitJob;
    private final StateFlow<WorkEnvironmentUiState> workEnvironment;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkAnswersStateHolder(CoroutineScope coroutineScope, Function2<? super Map<String, String>, ? super nv0<? super Boolean>, ? extends Object> function2, Random random, long j) {
        coroutineScope.getClass();
        function2.getClass();
        random.getClass();
        this.scope = coroutineScope;
        this.submitAnswers = function2;
        this.retryDelayMs = j;
        MutableStateFlow<AboutYourselfUiState> m15518a = StateFlowKt.m15518a(new AboutYourselfUiState(OnboardingRole.INSTANCE.shuffledOrder(random), null, null, null, 14, null));
        this._aboutYourself = m15518a;
        this.aboutYourself = FlowKt.m15459b(m15518a);
        MutableStateFlow<String> m15518a2 = StateFlowKt.m15518a("");
        this._otherRoleText = m15518a2;
        this.otherRoleText = FlowKt.m15459b(m15518a2);
        MutableStateFlow<WorkEnvironmentUiState> m15518a3 = StateFlowKt.m15518a(new WorkEnvironmentUiState(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
        this._workEnvironment = m15518a3;
        this.workEnvironment = FlowKt.m15459b(m15518a3);
        this.inFlight = new AtomicBoolean(false);
        this.hasSeeded = new AtomicBoolean(false);
    }

    private final WorkAnswersSubmission clearedFailure(WorkAnswersSubmission workAnswersSubmission) {
        return workAnswersSubmission == WorkAnswersSubmission.Failed ? WorkAnswersSubmission.Idle : workAnswersSubmission;
    }

    public static /* synthetic */ void reset$default(WorkAnswersStateHolder workAnswersStateHolder, Random random, int i, Object obj) {
        if ((i & 1) != 0) {
            random = Random.f27389d;
        }
        workAnswersStateHolder.reset(random);
    }

    private final void submit(Map<String, String> answers, Function1<? super WorkAnswersSubmission, Unit> setSubmission, Function2<? super Map<String, String>, ? super nv0<? super Unit>, ? extends Object> onSaved) {
        if (this.inFlight.compareAndSet(false, true)) {
            setSubmission.invoke(WorkAnswersSubmission.Submitting);
            Job m15240d = BuildersKt.m15240d(this.scope, null, CoroutineStart.f28581e, new WorkAnswersStateHolder$submit$job$1(this, answers, setSubmission, onSaved, null), 1);
            this.submitJob = m15240d;
            ((JobSupport) m15240d).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit submitAboutYourself$lambda$0(WorkAnswersStateHolder workAnswersStateHolder, WorkAnswersSubmission workAnswersSubmission) {
        workAnswersSubmission.getClass();
        MutableStateFlow<AboutYourselfUiState> mutableStateFlow = workAnswersStateHolder._aboutYourself;
        while (true) {
            Object value = mutableStateFlow.getValue();
            WorkAnswersSubmission workAnswersSubmission2 = workAnswersSubmission;
            if (mutableStateFlow.mo15491d(value, AboutYourselfUiState.copy$default((AboutYourselfUiState) value, null, null, null, workAnswersSubmission2, 7, null))) {
                return Unit.f27308a;
            }
            workAnswersSubmission = workAnswersSubmission2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit submitWorkEnvironment$lambda$0(WorkAnswersStateHolder workAnswersStateHolder, WorkAnswersSubmission workAnswersSubmission) {
        Object value;
        workAnswersSubmission.getClass();
        MutableStateFlow<WorkEnvironmentUiState> mutableStateFlow = workAnswersStateHolder._workEnvironment;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, WorkEnvironmentUiState.copy$default((WorkEnvironmentUiState) value, null, workAnswersSubmission, 1, null)));
        return Unit.f27308a;
    }

    public final StateFlow<AboutYourselfUiState> getAboutYourself() {
        return this.aboutYourself;
    }

    public final StateFlow<String> getOtherRoleText() {
        return this.otherRoleText;
    }

    public final StateFlow<WorkEnvironmentUiState> getWorkEnvironment() {
        return this.workEnvironment;
    }

    public final void onOtherRoleTextChanged(String text) {
        text.getClass();
        this._otherRoleText.setValue(pw5.m18068D(100, text));
    }

    public final void onRoleSelected(OnboardingRole role) {
        OnboardingRole onboardingRole;
        AboutYourselfUiState copy$default;
        role.getClass();
        MutableStateFlow<AboutYourselfUiState> mutableStateFlow = this._aboutYourself;
        while (true) {
            Object value = mutableStateFlow.getValue();
            AboutYourselfUiState aboutYourselfUiState = (AboutYourselfUiState) value;
            if (aboutYourselfUiState.getRole() == role) {
                copy$default = AboutYourselfUiState.copy$default(aboutYourselfUiState, null, null, null, clearedFailure(aboutYourselfUiState.getSubmission()), 7, null);
                onboardingRole = role;
            } else {
                onboardingRole = role;
                copy$default = AboutYourselfUiState.copy$default(aboutYourselfUiState, null, onboardingRole, null, clearedFailure(aboutYourselfUiState.getSubmission()), 1, null);
            }
            if (mutableStateFlow.mo15491d(value, copy$default)) {
                return;
            } else {
                role = onboardingRole;
            }
        }
    }

    public final void onRoleTypeSelected(OnboardingRoleType roleType) {
        roleType.getClass();
        MutableStateFlow<AboutYourselfUiState> mutableStateFlow = this._aboutYourself;
        while (true) {
            Object value = mutableStateFlow.getValue();
            AboutYourselfUiState aboutYourselfUiState = (AboutYourselfUiState) value;
            OnboardingRoleType onboardingRoleType = roleType;
            if (mutableStateFlow.mo15491d(value, AboutYourselfUiState.copy$default(aboutYourselfUiState, null, null, onboardingRoleType, clearedFailure(aboutYourselfUiState.getSubmission()), 3, null))) {
                return;
            } else {
                roleType = onboardingRoleType;
            }
        }
    }

    public final void onWorkEnvironmentSelected(WorkEnvironment environment) {
        Object value;
        WorkEnvironmentUiState workEnvironmentUiState;
        environment.getClass();
        MutableStateFlow<WorkEnvironmentUiState> mutableStateFlow = this._workEnvironment;
        do {
            value = mutableStateFlow.getValue();
            workEnvironmentUiState = (WorkEnvironmentUiState) value;
        } while (!mutableStateFlow.mo15491d(value, workEnvironmentUiState.copy(environment, clearedFailure(workEnvironmentUiState.getSubmission()))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reset(Random random) {
        random.getClass();
        Job job = this.submitJob;
        WorkEnvironment workEnvironment = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (job != null) {
            job.mo15328e(null);
        }
        this.submitJob = null;
        this.inFlight.set(false);
        this._aboutYourself.setValue(new AboutYourselfUiState(OnboardingRole.INSTANCE.shuffledOrder(random), null, null, null, 14, null));
        this._otherRoleText.setValue("");
        this._workEnvironment.setValue(new WorkEnvironmentUiState(workEnvironment, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0));
        this.hasSeeded.set(false);
    }

    public final void seedFromSaved(Map<String, String> answers) {
        Object value;
        AboutYourselfUiState aboutYourselfUiState;
        Object value2;
        WorkEnvironmentUiState workEnvironmentUiState;
        if (answers == null || !this.hasSeeded.compareAndSet(false, true)) {
            return;
        }
        SavedWorkAnswers parse = SavedWorkAnswers.INSTANCE.parse(answers);
        MutableStateFlow<AboutYourselfUiState> mutableStateFlow = this._aboutYourself;
        do {
            value = mutableStateFlow.getValue();
            aboutYourselfUiState = (AboutYourselfUiState) value;
            if (aboutYourselfUiState.getRole() == null) {
                aboutYourselfUiState = AboutYourselfUiState.copy$default(aboutYourselfUiState, null, parse.getRole(), parse.getRoleType(), null, 9, null);
            }
        } while (!mutableStateFlow.mo15491d(value, aboutYourselfUiState));
        if (((CharSequence) this._otherRoleText.getValue()).length() == 0) {
            this._otherRoleText.setValue(parse.getOtherRoleText());
        }
        MutableStateFlow<WorkEnvironmentUiState> mutableStateFlow2 = this._workEnvironment;
        do {
            value2 = mutableStateFlow2.getValue();
            workEnvironmentUiState = (WorkEnvironmentUiState) value2;
            if (workEnvironmentUiState.getSelection() == null) {
                workEnvironmentUiState = WorkEnvironmentUiState.copy$default(workEnvironmentUiState, parse.getWorkEnvironment(), null, 2, null);
            }
        } while (!mutableStateFlow2.mo15491d(value2, workEnvironmentUiState));
    }

    public final void submitAboutYourself(Function2<? super Map<String, String>, ? super nv0<? super Unit>, ? extends Object> onSaved) {
        Map<String, String> aboutYourselfAnswers;
        onSaved.getClass();
        AboutYourselfUiState aboutYourselfUiState = (AboutYourselfUiState) this._aboutYourself.getValue();
        String str = (String) this._otherRoleText.getValue();
        if (aboutYourselfUiState.canSubmit(str) && (aboutYourselfAnswers = WorkAnswersKt.aboutYourselfAnswers(aboutYourselfUiState, str)) != null) {
            lv6 lv6Var = new lv6(0);
            lv6Var.f30589e = this;
            VarHandle.storeStoreFence();
            submit(aboutYourselfAnswers, lv6Var, onSaved);
        }
    }

    public final void submitWorkEnvironment(Function2<? super Map<String, String>, ? super nv0<? super Unit>, ? extends Object> onSaved) {
        onSaved.getClass();
        WorkEnvironmentUiState workEnvironmentUiState = (WorkEnvironmentUiState) this._workEnvironment.getValue();
        WorkEnvironment selection = workEnvironmentUiState.getSelection();
        if (selection != null && workEnvironmentUiState.getCanSubmit()) {
            Map<String, String> m20985q = xp5.m20985q(OnboardingAnswerKeys.WORK_ENVIRONMENT, selection.getWireValue());
            lv6 lv6Var = new lv6(1);
            lv6Var.f30589e = this;
            VarHandle.storeStoreFence();
            submit(m20985q, lv6Var, onSaved);
        }
    }

    public /* synthetic */ WorkAnswersStateHolder(CoroutineScope coroutineScope, Function2 function2, Random random, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function2, (i & 4) != 0 ? Random.f27389d : random, (i & 8) != 0 ? 1500L : j);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkAnswersSubmission.java =====
package com.wispr.p010ui.onboarding.work;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "Submitting", "Failed", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WorkAnswersSubmission {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ WorkAnswersSubmission[] $VALUES;
    public static final WorkAnswersSubmission Idle = new WorkAnswersSubmission("Idle", 0);
    public static final WorkAnswersSubmission Submitting = new WorkAnswersSubmission("Submitting", 1);
    public static final WorkAnswersSubmission Failed = new WorkAnswersSubmission("Failed", 2);

    private static final /* synthetic */ WorkAnswersSubmission[] $values() {
        return new WorkAnswersSubmission[]{Idle, Submitting, Failed};
    }

    static {
        WorkAnswersSubmission[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private WorkAnswersSubmission(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static WorkAnswersSubmission valueOf(String str) {
        return (WorkAnswersSubmission) Enum.valueOf(WorkAnswersSubmission.class, str);
    }

    public static WorkAnswersSubmission[] values() {
        return (WorkAnswersSubmission[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkEnvironment.java =====
package com.wispr.p010ui.onboarding.work;

import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0005:\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "", "wireValue", "", "titleRes", "", "Landroidx/annotation/StringRes;", "descriptionRes", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "getWireValue", "()Ljava/lang/String;", "getTitleRes", "()I", "getDescriptionRes", "NO", "SOMETIMES", "YES", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WorkEnvironment {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ WorkEnvironment[] $VALUES;

    /* renamed from: NO */
    public static final WorkEnvironment f14750NO = new WorkEnvironment("NO", 0, "no", C1966R.string.onboarding_work_environment_no, C1966R.string.onboarding_work_environment_no_description);
    public static final WorkEnvironment SOMETIMES = new WorkEnvironment("SOMETIMES", 1, "sometimes", C1966R.string.onboarding_work_environment_sometimes, C1966R.string.onboarding_work_environment_sometimes_description);
    public static final WorkEnvironment YES = new WorkEnvironment("YES", 2, "yes", C1966R.string.onboarding_work_environment_yes, C1966R.string.onboarding_work_environment_yes_description);
    private final int descriptionRes;
    private final int titleRes;
    private final String wireValue;

    private static final /* synthetic */ WorkEnvironment[] $values() {
        return new WorkEnvironment[]{f14750NO, SOMETIMES, YES};
    }

    static {
        WorkEnvironment[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private WorkEnvironment(String str, int i, String str2, int i2, int i3) {
        this.wireValue = str2;
        this.titleRes = i2;
        this.descriptionRes = i3;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static WorkEnvironment valueOf(String str) {
        return (WorkEnvironment) Enum.valueOf(WorkEnvironment.class, str);
    }

    public static WorkEnvironment[] values() {
        return (WorkEnvironment[]) $VALUES.clone();
    }

    public final int getDescriptionRes() {
        return this.descriptionRes;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final String getWireValue() {
        return this.wireValue;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/work/WorkEnvironmentUiState.java =====
package com.wispr.p010ui.onboarding.work;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\u0002\b\u001a¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/ui/onboarding/work/WorkEnvironmentUiState;", "", "selection", "Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "submission", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "<init>", "(Lcom/wispr/ui/onboarding/work/WorkEnvironment;Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;)V", "getSelection", "()Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "getSubmission", "()Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "canSubmit", "", "getCanSubmit", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WorkEnvironmentUiState {
    public static final int $stable = 0;
    private final WorkEnvironment selection;
    private final WorkAnswersSubmission submission;

    public /* synthetic */ WorkEnvironmentUiState(WorkEnvironment workEnvironment, WorkAnswersSubmission workAnswersSubmission, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : workEnvironment, (i & 2) != 0 ? WorkAnswersSubmission.Idle : workAnswersSubmission);
    }

    public static /* synthetic */ WorkEnvironmentUiState copy$default(WorkEnvironmentUiState workEnvironmentUiState, WorkEnvironment workEnvironment, WorkAnswersSubmission workAnswersSubmission, int i, Object obj) {
        if ((i & 1) != 0) {
            workEnvironment = workEnvironmentUiState.selection;
        }
        if ((i & 2) != 0) {
            workAnswersSubmission = workEnvironmentUiState.submission;
        }
        return workEnvironmentUiState.copy(workEnvironment, workAnswersSubmission);
    }

    /* renamed from: component1, reason: from getter */
    public final WorkEnvironment getSelection() {
        return this.selection;
    }

    /* renamed from: component2, reason: from getter */
    public final WorkAnswersSubmission getSubmission() {
        return this.submission;
    }

    public final WorkEnvironmentUiState copy(WorkEnvironment selection, WorkAnswersSubmission submission) {
        submission.getClass();
        return new WorkEnvironmentUiState(selection, submission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkEnvironmentUiState)) {
            return false;
        }
        WorkEnvironmentUiState workEnvironmentUiState = (WorkEnvironmentUiState) other;
        return this.selection == workEnvironmentUiState.selection && this.submission == workEnvironmentUiState.submission;
    }

    public final boolean getCanSubmit() {
        return (this.selection == null || this.submission == WorkAnswersSubmission.Submitting) ? false : true;
    }

    public final WorkEnvironment getSelection() {
        return this.selection;
    }

    public final WorkAnswersSubmission getSubmission() {
        return this.submission;
    }

    public int hashCode() {
        WorkEnvironment workEnvironment = this.selection;
        return this.submission.hashCode() + ((workEnvironment == null ? 0 : workEnvironment.hashCode()) * 31);
    }

    public String toString() {
        return "WorkEnvironmentUiState(selection=" + this.selection + ", submission=" + this.submission + ")";
    }

    public WorkEnvironmentUiState(WorkEnvironment workEnvironment, WorkAnswersSubmission workAnswersSubmission) {
        workAnswersSubmission.getClass();
        this.selection = workEnvironment;
        this.submission = workAnswersSubmission;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkEnvironmentUiState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
