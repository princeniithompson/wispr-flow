
// ===== FILE: com/wispr/extension/ContextExtensionKt.java =====
package com.wispr.extension;

import android.content.Context;
import com.posthog.PersonProfiles;
import com.posthog.surveys.PostHogSurveysConfig;
import com.wispr.analytics.AnalyticsReadyGate;
import com.wispr.analytics.FlagTargetingProperties;
import com.wispr.analytics.FlagsLoadedCallback;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.shared.SharedBuildConfig;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.ba4;
import p000.br0;
import p000.ep4;
import p000.eq4;
import p000.fo0;
import p000.fp2;
import p000.gp4;
import p000.ip4;
import p000.jp4;
import p000.kl4;
import p000.oq4;
import p000.sr4;
import p000.xp4;
import p000.zn0;
import p000.zu0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a6\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b¨\u0006\t"}, m14736d2 = {"initAnalytics", "", "Landroid/content/Context;", "isDebuggable", "", "userOptOutDataCapture", "enableSessionReplay", "onFlagsLoaded", "Lkotlin/Function0;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ContextExtensionKt {
    public static final void initAnalytics(Context context, boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
        ep4 ep4Var;
        context.getClass();
        function0.getClass();
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        String postHogApiKey = sharedBuildConfig.getPostHogApiKey();
        String postHogHost = sharedBuildConfig.getPostHogHost();
        sr4 sr4Var = new sr4();
        postHogApiKey.getClass();
        postHogHost.getClass();
        kl4 kl4Var = new kl4(2);
        PersonProfiles personProfiles = PersonProfiles.f10858i;
        new PostHogSurveysConfig();
        xp4 xp4Var = new xp4();
        zn0 zn0Var = new zn0(4);
        ArrayList arrayList = new ArrayList();
        br0 br0Var = new br0();
        br0Var.f8032a = arrayList;
        VarHandle.storeStoreFence();
        jp4 jp4Var = new jp4();
        jp4Var.f7036a = postHogApiKey;
        jp4Var.f7037b = postHogHost;
        jp4Var.f7038c = false;
        jp4Var.f7039d = false;
        jp4Var.f7040e = true;
        jp4Var.f7041f = true;
        jp4Var.f7042g = true;
        jp4Var.f7043h = true;
        jp4Var.f7044i = 20;
        jp4Var.f7045j = WorkOsSessionDelegate.f12623z;
        jp4Var.f7046k = 50;
        jp4Var.f7047l = 3;
        jp4Var.f7048m = 30;
        jp4Var.f7049n = null;
        jp4Var.f7050o = false;
        jp4Var.f7051p = kl4Var;
        jp4Var.f7052q = personProfiles;
        jp4Var.f7053r = xp4Var;
        jp4Var.f7054s = zn0Var;
        jp4Var.f7055t = br0Var;
        jp4Var.f7056u = null;
        jp4Var.f7057v = new oq4();
        ip4 ip4Var = new ip4(1);
        ip4Var.f24911e = jp4Var;
        VarHandle.storeStoreFence();
        jp4Var.f7058w = C3243a.m14746b(ip4Var);
        jp4Var.f7060y = "posthog-java";
        jp4Var.f7061z = "6.9.0";
        jp4Var.f7028F = "/s/";
        jp4Var.f7031I = new eq4();
        jp4Var.f7032J = new ArrayList();
        jp4Var.f7033K = new Object();
        jp4Var.f7034L = new ArrayList();
        jp4Var.f7035M = new Object();
        jp4Var.f26173P = sr4Var;
        jp4Var.f26171N = true;
        jp4Var.f26172O = true;
        jp4Var.f7044i = 50;
        jp4Var.f7045j = WorkOsSessionDelegate.f12623z;
        jp4Var.f7046k = 50;
        jp4Var.f7048m = 60;
        jp4Var.f7038c = z;
        jp4Var.f7039d = z2;
        jp4Var.f7040e = false;
        jp4Var.f7041f = true;
        jp4Var.f7052q = PersonProfiles.f10857e;
        jp4Var.f7056u = sharedBuildConfig.getVersionName();
        jp4Var.f7050o = z3;
        if (z3) {
            sr4 sr4Var2 = new sr4();
            sr4Var2.f37887b = true;
            sr4Var2.f37888c = 1500L;
            sr4Var2.f37886a = false;
            jp4Var.f26173P = sr4Var2;
        }
        zu0 zu0Var = new zu0();
        zu0Var.f44767d = function0;
        VarHandle.storeStoreFence();
        FlagsLoadedCallback.INSTANCE.setCurrent(zu0Var);
        jp4Var.f7049n = zu0Var;
        synchronized (fp2.f18328f) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ba4.m2358q(context, jp4Var);
            ep4Var = gp4.f19614d0;
            ep4Var.m10203J(jp4Var);
        }
        ep4Var.m10200G("android", "platform");
        ep4Var.m10202I(FlagTargetingProperties.deviceScoped$default(FlagTargetingProperties.INSTANCE, null, null, 3, null));
        AnalyticsReadyGate.INSTANCE.markReady();
    }

    public static /* synthetic */ void initAnalytics$default(Context context, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            function0 = new fo0(23);
        }
        initAnalytics(context, z, z2, z3, function0);
    }
}

// ===== FILE: com/wispr/extension/PlanExtensionKt.java =====
package com.wispr.extension;

import com.wispr.payment.repository.Plan;
import com.wispr.payment.repository.PlanDisplayNameKt;
import com.wispr.payment.repository.PlanFamily;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\b"}, m14736d2 = {"isProPlan", "", "Lcom/wispr/payment/repository/Plan;", "(Lcom/wispr/payment/repository/Plan;)Z", "isStudentPlan", "isOrgPlan", "isWeekly", "isYearly", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PlanExtensionKt {
    public static final boolean isOrgPlan(Plan plan) {
        plan.getClass();
        return PlanDisplayNameKt.getFamily(plan) == PlanFamily.Team || PlanDisplayNameKt.getFamily(plan) == PlanFamily.Business;
    }

    public static final boolean isProPlan(Plan plan) {
        plan.getClass();
        return PlanDisplayNameKt.getFamily(plan) == PlanFamily.Pro;
    }

    public static final boolean isStudentPlan(Plan plan) {
        plan.getClass();
        return PlanDisplayNameKt.getFamily(plan) == PlanFamily.Student;
    }

    public static final boolean isWeekly(Plan plan) {
        plan.getClass();
        return plan == Plan.ProWeekly || plan == Plan.StudentWeekly;
    }

    public static final boolean isYearly(Plan plan) {
        plan.getClass();
        return plan == Plan.ProYearly || plan == Plan.StudentYearly || plan == Plan.StudentYearlyOld || plan == Plan.TeamYearly || plan == Plan.BusinessYearly;
    }
}

// ===== FILE: com/wispr/extension/StringExtensionsKt.java =====
package com.wispr.extension;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0002¨\u0006\u0006"}, m14736d2 = {"majorVersion", "", "", "minorVersion", "patchVersion", "removeQuotes", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class StringExtensionsKt {
    public static final int majorVersion(String str) {
        Integer intOrNull;
        str.getClass();
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.m15176U(str, new char[]{'.'}, 6));
        if (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static final int minorVersion(String str) {
        Integer intOrNull;
        str.getClass();
        List m15176U = StringsKt.m15176U(str, new char[]{'.'}, 6);
        if (m15176U.size() <= 1 || (intOrNull = StringsKt.toIntOrNull((String) m15176U.get(1))) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static final int patchVersion(String str) {
        String str2;
        Integer intOrNull;
        str.getClass();
        List m15176U = StringsKt.m15176U(str, new char[]{'.'}, 6);
        if (m15176U.size() <= 2 || (str2 = (String) CollectionsKt.firstOrNull(StringsKt.m15176U((CharSequence) m15176U.get(2), new char[]{'-'}, 6))) == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static final String removeQuotes(String str) {
        str.getClass();
        return (C3328d.m15213t(str, "\"", false) && C3328d.m15206m(str, "\"", false)) ? str.substring(1, str.length() - 1) : str;
    }
}

// ===== FILE: com/wispr/extension/SubscriptionDetailExtensionKt.java =====
package com.wispr.extension;

import com.wispr.payment.model.SubscriptionDetails;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.Plan;
import com.wispr.payment.repository.PlanDisplayNameKt;
import com.wispr.payment.repository.PlanFamily;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007"}, m14736d2 = {"isEnterprisePlan", "", "Lcom/wispr/payment/model/SubscriptionDetails;", "hasActiveStatus", "toPlan", "Lcom/wispr/payment/repository/Plan;", "isProOrProTrial", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SubscriptionDetailExtensionKt {
    public static final boolean hasActiveStatus(SubscriptionDetails subscriptionDetails) {
        subscriptionDetails.getClass();
        return Intrinsics.m14858c(subscriptionDetails.getStatus(), "active") || Intrinsics.m14858c(subscriptionDetails.getStatus(), PaymentRepository.STATUS_TRIALING);
    }

    public static final boolean isEnterprisePlan(SubscriptionDetails subscriptionDetails) {
        subscriptionDetails.getClass();
        return PlanDisplayNameKt.getFamily(toPlan(subscriptionDetails)) == PlanFamily.Business && hasActiveStatus(subscriptionDetails);
    }

    public static final boolean isProOrProTrial(SubscriptionDetails subscriptionDetails) {
        subscriptionDetails.getClass();
        PlanFamily family = PlanDisplayNameKt.getFamily(toPlan(subscriptionDetails));
        return family == PlanFamily.Pro || family == PlanFamily.Student || family == PlanFamily.Team || Intrinsics.m14858c(subscriptionDetails.getStatus(), PaymentRepository.STATUS_TRIALING);
    }

    public static final Plan toPlan(SubscriptionDetails subscriptionDetails) {
        Object obj;
        subscriptionDetails.getClass();
        Iterator<E> it = Plan.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.m14858c(((Plan) obj).getType(), subscriptionDetails.getPlan())) {
                break;
            }
        }
        Plan plan = (Plan) obj;
        return plan == null ? Plan.Unknown : plan;
    }
}
