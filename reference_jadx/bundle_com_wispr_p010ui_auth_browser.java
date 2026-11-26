
// ===== FILE: com/wispr/p010ui/auth/browser/AuthBrowserSelectionKt.java =====
package com.wispr.p010ui.auth.browser;

import com.wispr.analytics.MultivariateArm;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a]\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/BrowserCandidates;", "", "preferChrome", "Lcom/wispr/ui/auth/browser/ProviderChoice;", "choose", "(Lcom/wispr/ui/auth/browser/BrowserCandidates;Z)Lcom/wispr/ui/auth/browser/ProviderChoice;", "candidates", "authTabAllowed", "Lkotlin/Function1;", "", "supportsAuthTab", "Lcom/wispr/analytics/MultivariateArm;", "preferChromeArm", "authTabArm", "Lcom/wispr/ui/auth/browser/LaunchPlan;", "planLaunch", "(Lcom/wispr/ui/auth/browser/BrowserCandidates;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/wispr/ui/auth/browser/LaunchPlan;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthBrowserSelectionKt {
    public static final ProviderChoice choose(BrowserCandidates browserCandidates, boolean z) {
        browserCandidates.getClass();
        if (z && browserCandidates.getChromeChangesProvider()) {
            return new ProviderChoice(browserCandidates.getChromeProvider(), BrowserSelection.PREFERRED_CHROME);
        }
        return new ProviderChoice(browserCandidates.getDefaultProvider(), browserCandidates.getDefaultProvider() == null ? BrowserSelection.NONE : browserCandidates.getDefaultIsDefaultBrowser() ? BrowserSelection.DEFAULT_BROWSER : BrowserSelection.FIRST_CAPABLE);
    }

    public static final LaunchPlan planLaunch(BrowserCandidates browserCandidates, boolean z, Function1<? super String, Boolean> function1, Function1<? super Boolean, ? extends MultivariateArm> function12, Function1<? super Boolean, ? extends MultivariateArm> function13) {
        ProviderChoice providerChoice;
        String providerPackage;
        function1.getClass();
        function12.getClass();
        function13.getClass();
        boolean z2 = false;
        boolean z3 = browserCandidates != null && browserCandidates.getChromeChangesProvider();
        MultivariateArm multivariateArm = (MultivariateArm) function12.invoke(Boolean.valueOf(z3));
        if (browserCandidates == null || (providerChoice = choose(browserCandidates, multivariateArm.isTest())) == null) {
            providerChoice = new ProviderChoice(null, BrowserSelection.NONE);
        }
        boolean z4 = z && (providerPackage = providerChoice.getProviderPackage()) != null && ((Boolean) function1.invoke(providerPackage)).booleanValue();
        MultivariateArm multivariateArm2 = (MultivariateArm) function13.invoke(Boolean.valueOf(z4));
        if (z4 && multivariateArm2.isTest()) {
            z2 = true;
        }
        return new LaunchPlan(providerChoice, z2, new BrowserLaunchReport(providerChoice.getSelection(), browserCandidates != null ? browserCandidates.getDefaultBrowserPackage() : null, multivariateArm, multivariateArm2, z3, z4));
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabHost.java =====
package com.wispr.p010ui.auth.browser;

import android.net.Uri;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabHost;", "", "launchAuthTab", "", "url", "Landroid/net/Uri;", "providerPackage", "", "redirectScheme", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface AuthTabHost {
    void launchAuthTab(Uri url, String providerPackage, String redirectScheme);
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabHostKt.java =====
package com.wispr.p010ui.auth.browser;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¨\u0006\u0007"}, m14736d2 = {"authTabOutcomeOf", "Lcom/wispr/auth/AuthSignalTelemetry$AuthTabOutcome;", "resultCode", "", "scheme", "", DiagnosticsTracker.HOST_KEY, "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthTabHostKt {
    public static final AuthSignalTelemetry.AuthTabOutcome authTabOutcomeOf(int i, String str, String str2) {
        return i != -1 ? i != 0 ? i != 2 ? i != 3 ? AuthSignalTelemetry.AuthTabOutcome.f11479L : AuthSignalTelemetry.AuthTabOutcome.f11478B : AuthSignalTelemetry.AuthTabOutcome.f11477A : AuthSignalTelemetry.AuthTabOutcome.f11484w : !Intrinsics.m14858c(str, AuthTabLauncher.AUTH_REDIRECT_SCHEME) ? AuthSignalTelemetry.AuthTabOutcome.f11479L : Intrinsics.m14858c(str2, AuthTabLauncher.AUTH_REDIRECT_HOST) ? AuthSignalTelemetry.AuthTabOutcome.f11482i : AuthSignalTelemetry.AuthTabOutcome.f11483v;
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLaunch.java =====
package com.wispr.p010ui.auth.browser;

import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "", "Launched", "Failed", "Lcom/wispr/ui/auth/browser/AuthTabLaunch$Failed;", "Lcom/wispr/ui/auth/browser/AuthTabLaunch$Launched;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface AuthTabLaunch {

    @Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLaunch$Failed;", "Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "reason", "Lcom/wispr/ui/auth/browser/AuthTabLauncher$FailureReason;", "<init>", "(Lcom/wispr/ui/auth/browser/AuthTabLauncher$FailureReason;)V", "getReason", "()Lcom/wispr/ui/auth/browser/AuthTabLauncher$FailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements AuthTabLaunch {
        public static final int $stable = 0;
        private final AuthTabLauncher.FailureReason reason;

        public Failed(AuthTabLauncher.FailureReason failureReason) {
            failureReason.getClass();
            this.reason = failureReason;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, AuthTabLauncher.FailureReason failureReason, int i, Object obj) {
            if ((i & 1) != 0) {
                failureReason = failed.reason;
            }
            return failed.copy(failureReason);
        }

        /* renamed from: component1, reason: from getter */
        public final AuthTabLauncher.FailureReason getReason() {
            return this.reason;
        }

        public final Failed copy(AuthTabLauncher.FailureReason reason) {
            reason.getClass();
            return new Failed(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.reason == ((Failed) other).reason;
        }

        public final AuthTabLauncher.FailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLaunch$Launched;", "Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "mode", "Lcom/wispr/ui/auth/browser/AuthTabLauncher$Mode;", "handlerPackage", "", "report", "Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "<init>", "(Lcom/wispr/ui/auth/browser/AuthTabLauncher$Mode;Ljava/lang/String;Lcom/wispr/ui/auth/browser/BrowserLaunchReport;)V", "getMode", "()Lcom/wispr/ui/auth/browser/AuthTabLauncher$Mode;", "getHandlerPackage", "()Ljava/lang/String;", "getReport", "()Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Launched implements AuthTabLaunch {
        public static final int $stable = BrowserLaunchReport.$stable;
        private final String handlerPackage;
        private final AuthTabLauncher.Mode mode;
        private final BrowserLaunchReport report;

        public Launched(AuthTabLauncher.Mode mode, String str, BrowserLaunchReport browserLaunchReport) {
            mode.getClass();
            browserLaunchReport.getClass();
            this.mode = mode;
            this.handlerPackage = str;
            this.report = browserLaunchReport;
        }

        public static /* synthetic */ Launched copy$default(Launched launched, AuthTabLauncher.Mode mode, String str, BrowserLaunchReport browserLaunchReport, int i, Object obj) {
            if ((i & 1) != 0) {
                mode = launched.mode;
            }
            if ((i & 2) != 0) {
                str = launched.handlerPackage;
            }
            if ((i & 4) != 0) {
                browserLaunchReport = launched.report;
            }
            return launched.copy(mode, str, browserLaunchReport);
        }

        /* renamed from: component1, reason: from getter */
        public final AuthTabLauncher.Mode getMode() {
            return this.mode;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHandlerPackage() {
            return this.handlerPackage;
        }

        /* renamed from: component3, reason: from getter */
        public final BrowserLaunchReport getReport() {
            return this.report;
        }

        public final Launched copy(AuthTabLauncher.Mode mode, String handlerPackage, BrowserLaunchReport report) {
            mode.getClass();
            report.getClass();
            return new Launched(mode, handlerPackage, report);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Launched)) {
                return false;
            }
            Launched launched = (Launched) other;
            return this.mode == launched.mode && Intrinsics.m14858c(this.handlerPackage, launched.handlerPackage) && Intrinsics.m14858c(this.report, launched.report);
        }

        public final String getHandlerPackage() {
            return this.handlerPackage;
        }

        public final AuthTabLauncher.Mode getMode() {
            return this.mode;
        }

        public final BrowserLaunchReport getReport() {
            return this.report;
        }

        public int hashCode() {
            int hashCode = this.mode.hashCode() * 31;
            String str = this.handlerPackage;
            return this.report.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            return "Launched(mode=" + this.mode + ", handlerPackage=" + this.handlerPackage + ", report=" + this.report + ")";
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLauncher$launch$1.java =====
package com.wispr.p010ui.auth.browser;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.auth.browser.AuthTabLauncher", m19201f = "AuthTabLauncher.kt", m19202l = {137, 147}, m19203m = "launch", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthTabLauncher$launch$1 extends ContinuationImpl {

    /* renamed from: A */
    public int f13925A;

    /* renamed from: d */
    public Activity f13926d;

    /* renamed from: e */
    public String f13927e;

    /* renamed from: i */
    public boolean f13928i;

    /* renamed from: v */
    public /* synthetic */ Object f13929v;

    /* renamed from: w */
    public final /* synthetic */ AuthTabLauncher f13930w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthTabLauncher$launch$1(AuthTabLauncher authTabLauncher, nv0 nv0Var) {
        super(nv0Var);
        this.f13930w = authTabLauncher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13929v = obj;
        this.f13925A |= Integer.MIN_VALUE;
        return this.f13930w.launch(null, null, false, this);
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLauncher$launch$2.java =====
package com.wispr.p010ui.auth.browser;

import android.app.Activity;
import com.wispr.p010ui.auth.browser.AuthTabLaunch;
import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.browser.AuthTabLauncher$launch$2", m19201f = "AuthTabLauncher.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthTabLauncher$launch$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super AuthTabLaunch>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f13931d;

    /* renamed from: e */
    public final /* synthetic */ Activity f13932e;

    /* renamed from: i */
    public final /* synthetic */ LaunchPlan f13933i;

    /* renamed from: v */
    public final /* synthetic */ AuthTabLauncher f13934v;

    /* renamed from: w */
    public final /* synthetic */ String f13935w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthTabLauncher$launch$2(Activity activity, LaunchPlan launchPlan, AuthTabLauncher authTabLauncher, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13932e = activity;
        this.f13933i = launchPlan;
        this.f13934v = authTabLauncher;
        this.f13935w = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        AuthTabLauncher$launch$2 authTabLauncher$launch$2 = new AuthTabLauncher$launch$2(this.f13932e, this.f13933i, this.f13934v, this.f13935w, nv0Var);
        authTabLauncher$launch$2.f13931d = obj;
        return authTabLauncher$launch$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthTabLauncher$launch$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthTabLaunch launchCustomTab;
        AuthTabLaunch openAuthTab;
        AuthTabLaunch launchExternalFallback;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13931d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        Activity activity = this.f13932e;
        if (activity.isFinishing() || activity.isDestroyed()) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#auth: skipping browser launch, host activity is gone", (Throwable) null, 4, (Object) null);
            return new AuthTabLaunch.Failed(AuthTabLauncher.FailureReason.HOST_UNAVAILABLE);
        }
        LaunchPlan launchPlan = this.f13933i;
        String providerPackage = launchPlan.getChoice().getProviderPackage();
        String str = this.f13935w;
        AuthTabLauncher authTabLauncher = this.f13934v;
        if (providerPackage == null) {
            launchExternalFallback = authTabLauncher.launchExternalFallback(activity, str, launchPlan.getReport());
            return launchExternalFallback;
        }
        if (launchPlan.getUseAuthTab() && (activity instanceof AuthTabHost)) {
            openAuthTab = authTabLauncher.openAuthTab(activity, str, providerPackage, launchPlan.getReport());
            return openAuthTab;
        }
        launchCustomTab = authTabLauncher.launchCustomTab(activity, str, providerPackage, launchPlan.getReport());
        return launchCustomTab;
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLauncher$launch$plan$1.java =====
package com.wispr.p010ui.auth.browser;

import android.app.Activity;
import com.wispr.analytics.MultivariateArm;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import p000.C3372kt;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/auth/browser/LaunchPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.auth.browser.AuthTabLauncher$launch$plan$1", m19201f = "AuthTabLauncher.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AuthTabLauncher$launch$plan$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super LaunchPlan>, Object> {

    /* renamed from: d */
    public final /* synthetic */ AuthTabLauncher f13936d;

    /* renamed from: e */
    public final /* synthetic */ boolean f13937e;

    /* renamed from: i */
    public final /* synthetic */ Activity f13938i;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.ui.auth.browser.AuthTabLauncher$launch$plan$1$1 */
    final /* synthetic */ class C19781 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean supportsAuthTab;
            String str = (String) obj;
            str.getClass();
            supportsAuthTab = ((AuthTabLauncher) this.receiver).supportsAuthTab(str);
            return Boolean.valueOf(supportsAuthTab);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.ui.auth.browser.AuthTabLauncher$launch$plan$1$2 */
    final /* synthetic */ class C19792 extends FunctionReferenceImpl implements Function1<Boolean, MultivariateArm> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C3372kt) this.receiver).m15717c(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.ui.auth.browser.AuthTabLauncher$launch$plan$1$3 */
    final /* synthetic */ class C19803 extends FunctionReferenceImpl implements Function1<Boolean, MultivariateArm> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C3372kt) this.receiver).m15716b(((Boolean) obj).booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthTabLauncher$launch$plan$1(AuthTabLauncher authTabLauncher, boolean z, Activity activity, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13936d = authTabLauncher;
        this.f13937e = z;
        this.f13938i = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AuthTabLauncher$launch$plan$1(this.f13936d, this.f13937e, this.f13938i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthTabLauncher$launch$plan$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BrowserCandidates resolveCandidates;
        C3372kt c3372kt;
        C3372kt c3372kt2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        AuthTabLauncher authTabLauncher = this.f13936d;
        resolveCandidates = authTabLauncher.resolveCandidates();
        boolean z = this.f13937e && (this.f13938i instanceof AuthTabHost);
        C19781 c19781 = new C19781(1, authTabLauncher, AuthTabLauncher.class, "supportsAuthTab", "supportsAuthTab(Ljava/lang/String;)Z", 0);
        c3372kt = authTabLauncher.browserGate;
        C19792 c19792 = new C19792(1, c3372kt, C3372kt.class, "preferChromeArm", "preferChromeArm(Z)Lcom/wispr/analytics/MultivariateArm;", 0);
        c3372kt2 = authTabLauncher.browserGate;
        return AuthBrowserSelectionKt.planLaunch(resolveCandidates, z, c19781, c19792, new C19803(1, c3372kt2, C3372kt.class, "authTabArm", "authTabArm(Z)Lcom/wispr/analytics/MultivariateArm;", 0));
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLauncher.java =====
package com.wispr.p010ui.auth.browser;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.p010ui.auth.browser.AuthTabLaunch;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.C3370kr;
import p000.C3372kt;
import p000.db0;
import p000.f35;
import p000.nv0;
import p000.qm1;
import p000.ra0;
import p000.re0;
import p000.u55;
import p000.xv6;

@Metadata(m14735d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u0003342B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ8\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\rH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\"\u001a\u00020!\"\f\b\u0000\u0010\u001c*\u00020\u001a*\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010#J'\u0010&\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J(\u0010)\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLauncher;", "", "Landroid/content/Context;", "appContext", "Lkt;", "browserGate", "<init>", "(Landroid/content/Context;Lkt;)V", "Lcom/wispr/ui/auth/browser/BrowserCandidates;", "resolveCandidates", "()Lcom/wispr/ui/auth/browser/BrowserCandidates;", "", "name", "Lkotlin/Function0;", "", "onFailure", "read", "probe", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "firstCustomTabsCapablePackage", "()Ljava/lang/String;", "defaultHttpHandlerPackage", "providerPackage", "", "supportsAuthTab", "(Ljava/lang/String;)Z", "Landroid/app/Activity;", "Lcom/wispr/ui/auth/browser/AuthTabHost;", "T", DiagnosticsTracker.HOST_KEY, "url", "Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "report", "Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "openAuthTab", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/ui/auth/browser/BrowserLaunchReport;)Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "activity", "launchCustomTab", "launchExternalFallback", "(Landroid/app/Activity;Ljava/lang/String;Lcom/wispr/ui/auth/browser/BrowserLaunchReport;)Lcom/wispr/ui/auth/browser/AuthTabLaunch;", "returnsRedirect", "launch", "(Landroid/app/Activity;Ljava/lang/String;ZLnv0;)Ljava/lang/Object;", "Landroid/content/Context;", "Lkt;", "cachedCandidates", "Lcom/wispr/ui/auth/browser/BrowserCandidates;", "Ljava/util/concurrent/ConcurrentHashMap;", "authTabSupport", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "Mode", "FailureReason", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthTabLauncher {
    public static final String AUTH_REDIRECT_HOST = "auth";
    public static final String AUTH_REDIRECT_SCHEME = "wispr-flow";
    private static final String CHROME_PACKAGE = "com.android.chrome";
    private static final String HTTP_PROBE_URL = "http://";
    private final Context appContext;
    private final ConcurrentHashMap<String, Boolean> authTabSupport;
    private final C3372kt browserGate;
    private volatile BrowserCandidates cachedCandidates;
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLauncher$FailureReason;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "NO_BROWSER", "HOST_UNAVAILABLE", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class FailureReason {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ FailureReason[] $VALUES;
        private final String analyticsValue;
        public static final FailureReason NO_BROWSER = new FailureReason("NO_BROWSER", 0, "no_browser");
        public static final FailureReason HOST_UNAVAILABLE = new FailureReason("HOST_UNAVAILABLE", 1, "host_unavailable");

        private static final /* synthetic */ FailureReason[] $values() {
            return new FailureReason[]{NO_BROWSER, HOST_UNAVAILABLE};
        }

        static {
            FailureReason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private FailureReason(String str, int i, String str2) {
            this.analyticsValue = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static FailureReason valueOf(String str) {
            return (FailureReason) Enum.valueOf(FailureReason.class, str);
        }

        public static FailureReason[] values() {
            return (FailureReason[]) $VALUES.clone();
        }

        public final String getAnalyticsValue() {
            return this.analyticsValue;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabLauncher$Mode;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "AUTH_TAB", "CUSTOM_TAB", "EXTERNAL_FALLBACK", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Mode {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode AUTH_TAB = new Mode("AUTH_TAB", 0, "auth_tab");
        public static final Mode CUSTOM_TAB = new Mode("CUSTOM_TAB", 1, "custom_tab");
        public static final Mode EXTERNAL_FALLBACK = new Mode("EXTERNAL_FALLBACK", 2, "external_fallback");
        private final String analyticsValue;

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{AUTH_TAB, CUSTOM_TAB, EXTERNAL_FALLBACK};
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Mode(String str, int i, String str2) {
            this.analyticsValue = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        public final String getAnalyticsValue() {
            return this.analyticsValue;
        }
    }

    public AuthTabLauncher(Context context, C3372kt c3372kt) {
        context.getClass();
        c3372kt.getClass();
        this.appContext = context;
        this.browserGate = c3372kt;
        this.authTabSupport = new ConcurrentHashMap<>();
    }

    private final String defaultHttpHandlerPackage() {
        ActivityInfo activityInfo;
        ResolveInfo resolveActivity = this.appContext.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(HTTP_PROBE_URL)), PackageManager.ResolveInfoFlags.of(0L));
        if (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    private final String firstCustomTabsCapablePackage() {
        String str;
        List<ResolveInfo> queryIntentServices = this.appContext.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), PackageManager.ResolveInfoFlags.of(0L));
        queryIntentServices.getClass();
        Iterator<T> it = queryIntentServices.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            if (serviceInfo != null) {
                str = serviceInfo.packageName;
            }
        } while (str == null);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthTabLaunch launchCustomTab(Activity activity, String url, String providerPackage, BrowserLaunchReport report) {
        try {
            C3370kr c3370kr = new C3370kr();
            ((Intent) c3370kr.f29445i).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            Intent intent = (Intent) c3370kr.f29445i;
            c3370kr.f29443d = 2;
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            ((Intent) c3370kr.f29445i).putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", false);
            xv6 m15705e = c3370kr.m15705e();
            ((Intent) m15705e.f42774e).setPackage(providerPackage);
            ((Intent) m15705e.f42774e).addFlags(536870912);
            Uri parse = Uri.parse(url);
            Intent intent2 = (Intent) m15705e.f42774e;
            intent2.setData(parse);
            activity.startActivity(intent2, (Bundle) m15705e.f42775i);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: launched Custom Tab via " + providerPackage);
            return new AuthTabLaunch.Launched(Mode.CUSTOM_TAB, providerPackage, report);
        } catch (ActivityNotFoundException unused) {
            this.cachedCandidates = null;
            this.authTabSupport.clear();
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: Custom Tab provider ", providerPackage, " unavailable, falling back"), (Throwable) null, 4, (Object) null);
            return launchExternalFallback(activity, url, report);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthTabLaunch launchExternalFallback(Activity activity, String url, BrowserLaunchReport report) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
        try {
            activity.startActivity(intent);
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: no Custom Tabs provider, launched external browser", (Throwable) null, 4, (Object) null);
            return new AuthTabLaunch.Launched(Mode.EXTERNAL_FALLBACK, null, report);
        } catch (ActivityNotFoundException e) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "#auth: no activity can handle the OAuth URL", (Throwable) e);
            return new AuthTabLaunch.Failed(FailureReason.NO_BROWSER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends Activity & AuthTabHost> AuthTabLaunch openAuthTab(T host, String url, String providerPackage, BrowserLaunchReport report) {
        try {
            host.launchAuthTab(Uri.parse(url), providerPackage, AUTH_REDIRECT_SCHEME);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: launched Auth Tab via " + providerPackage);
            return new AuthTabLaunch.Launched(Mode.AUTH_TAB, providerPackage, report);
        } catch (ActivityNotFoundException e) {
            this.authTabSupport.remove(providerPackage);
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9161k("#auth: Auth Tab on ", providerPackage, " unavailable (", f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName(), "), using a Custom Tab"), (Throwable) null, 4, (Object) null);
            return launchCustomTab(host, url, providerPackage, report);
        } catch (IllegalStateException e2) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9160j("#auth: Auth Tab launcher not registered (", f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName(), "), using a Custom Tab"), (Throwable) null, 4, (Object) null);
            return launchCustomTab(host, url, providerPackage, report);
        }
    }

    private final String probe(String name, Function0<Unit> onFailure, Function0<String> read) {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = read.invoke();
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9161k("#auth: ", name, " probe failed (", f35.f17688a.getOrCreateKotlinClass(m14743b.getClass()).getSimpleName(), ")"), (Throwable) null, 4, (Object) null);
            onFailure.invoke();
            m14747a = null;
        }
        return (String) m14747a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BrowserCandidates resolveCandidates() {
        boolean z;
        Object m14747a;
        boolean z2;
        Throwable m14743b;
        BrowserCandidates browserCandidates;
        String firstCustomTabsCapablePackage;
        boolean z3;
        Object m14747a2;
        String str;
        Object m14747a3;
        BrowserCandidates browserCandidates2 = this.cachedCandidates;
        if (browserCandidates2 != null) {
            return browserCandidates2;
        }
        Object obj = null;
        try {
            u55 u55Var = Result.f27295e;
            z2 = false;
            String m18687z = re0.m18687z(this.appContext, null, false);
            firstCustomTabsCapablePackage = m18687z == null ? firstCustomTabsCapablePackage() : m18687z;
            z3 = m18687z != null;
            try {
                m14747a2 = re0.m18687z(this.appContext, C3245a.m14794c(CHROME_PACKAGE), true);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th);
            }
            Throwable m14743b2 = Result.m14743b(m14747a2);
            if (m14743b2 == null) {
                z = true;
            } else {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: Chrome probe failed (" + f35.f17688a.getOrCreateKotlinClass(m14743b2.getClass()).getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                m14747a2 = null;
                z = false;
            }
            try {
                str = (String) m14747a2;
                try {
                    m14747a3 = defaultHttpHandlerPackage();
                } catch (Throwable th2) {
                    u55 u55Var3 = Result.f27295e;
                    m14747a3 = AbstractC3244b.m14747a(th2);
                }
                Throwable m14743b3 = Result.m14743b(m14747a3);
                if (m14743b3 == null) {
                    z2 = z;
                } else {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: default browser probe failed (" + f35.f17688a.getOrCreateKotlinClass(m14743b3.getClass()).getSimpleName() + ")", (Throwable) null, 4, (Object) null);
                    m14747a3 = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            z = true;
            u55 u55Var4 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
            z2 = z;
            m14743b = Result.m14743b(m14747a);
            if (m14743b == null) {
            }
            browserCandidates = (BrowserCandidates) obj;
            if (browserCandidates != null) {
                this.cachedCandidates = browserCandidates;
            }
            if (browserCandidates == null) {
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: resolved Custom Tabs providers = " + (browserCandidates == null ? "none" : browserCandidates));
            return browserCandidates;
        }
        try {
            m14747a = new BrowserCandidates(firstCustomTabsCapablePackage, z3, str, (String) m14747a3);
        } catch (Throwable th5) {
            th = th5;
            z = z2;
            u55 u55Var42 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
            z2 = z;
            m14743b = Result.m14743b(m14747a);
            if (m14743b == null) {
            }
            browserCandidates = (BrowserCandidates) obj;
            if (browserCandidates != null) {
            }
            if (browserCandidates == null) {
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: resolved Custom Tabs providers = " + (browserCandidates == null ? "none" : browserCandidates));
            return browserCandidates;
        }
        m14743b = Result.m14743b(m14747a);
        if (m14743b == null) {
            obj = m14747a;
        } else {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "#auth: Custom Tabs resolution failed", m14743b);
        }
        browserCandidates = (BrowserCandidates) obj;
        if (browserCandidates != null && browserCandidates.getHasProvider() && z2) {
            this.cachedCandidates = browserCandidates;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: resolved Custom Tabs providers = " + (browserCandidates == null ? "none" : browserCandidates));
        return browserCandidates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean supportsAuthTab(String providerPackage) {
        Object m14747a;
        Boolean bool = this.authTabSupport.get(providerPackage);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(re0.m18635G(this.appContext, providerPackage));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (!(m14747a instanceof Result.Failure)) {
            this.authTabSupport.put(providerPackage, (Boolean) m14747a);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "#auth: Auth Tab support check failed", m14743b);
            m14747a = Boolean.FALSE;
        }
        return ((Boolean) m14747a).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launch(Activity activity, String str, boolean z, nv0<? super AuthTabLaunch> nv0Var) {
        AuthTabLauncher$launch$1 authTabLauncher$launch$1;
        int i;
        Activity activity2;
        String str2;
        boolean z2;
        if (nv0Var instanceof AuthTabLauncher$launch$1) {
            authTabLauncher$launch$1 = (AuthTabLauncher$launch$1) nv0Var;
            int i2 = authTabLauncher$launch$1.f13925A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                authTabLauncher$launch$1.f13925A = i2 - Integer.MIN_VALUE;
                AuthTabLauncher$launch$1 authTabLauncher$launch$12 = authTabLauncher$launch$1;
                Object obj = authTabLauncher$launch$12.f13929v;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = authTabLauncher$launch$12.f13925A;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    AuthTabLauncher$launch$plan$1 authTabLauncher$launch$plan$1 = new AuthTabLauncher$launch$plan$1(this, z, activity, null);
                    authTabLauncher$launch$12.f13926d = activity;
                    authTabLauncher$launch$12.f13927e = str;
                    authTabLauncher$launch$12.f13928i = z;
                    authTabLauncher$launch$12.f13925A = 1;
                    obj = BuildersKt.m15243g(defaultScheduler, authTabLauncher$launch$plan$1, authTabLauncher$launch$12);
                    if (obj != coroutineSingletons) {
                        activity2 = activity;
                        str2 = str;
                        z2 = z;
                    }
                }
                if (i != 1) {
                    if (i == 2) {
                        AbstractC3244b.m14748b(obj);
                        return obj;
                    }
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z3 = authTabLauncher$launch$12.f13928i;
                String str3 = authTabLauncher$launch$12.f13927e;
                Activity activity3 = authTabLauncher$launch$12.f13926d;
                AbstractC3244b.m14748b(obj);
                str2 = str3;
                activity2 = activity3;
                z2 = z3;
                DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
                HandlerContext handlerContext = MainDispatcherLoader.f29212a;
                AuthTabLauncher$launch$2 authTabLauncher$launch$2 = new AuthTabLauncher$launch$2(activity2, (LaunchPlan) obj, this, str2, null);
                authTabLauncher$launch$12.f13926d = null;
                authTabLauncher$launch$12.f13927e = null;
                authTabLauncher$launch$12.f13928i = z2;
                authTabLauncher$launch$12.f13925A = 2;
                Object m15243g = BuildersKt.m15243g(handlerContext, authTabLauncher$launch$2, authTabLauncher$launch$12);
                return m15243g != coroutineSingletons ? coroutineSingletons : m15243g;
            }
        }
        authTabLauncher$launch$1 = new AuthTabLauncher$launch$1(this, nv0Var);
        AuthTabLauncher$launch$1 authTabLauncher$launch$122 = authTabLauncher$launch$1;
        Object obj2 = authTabLauncher$launch$122.f13929v;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = authTabLauncher$launch$122.f13925A;
        if (i != 0) {
        }
        DefaultScheduler defaultScheduler22 = Dispatchers.f28594a;
        HandlerContext handlerContext2 = MainDispatcherLoader.f29212a;
        AuthTabLauncher$launch$2 authTabLauncher$launch$22 = new AuthTabLauncher$launch$2(activity2, (LaunchPlan) obj2, this, str2, null);
        authTabLauncher$launch$122.f13926d = null;
        authTabLauncher$launch$122.f13927e = null;
        authTabLauncher$launch$122.f13928i = z2;
        authTabLauncher$launch$122.f13925A = 2;
        Object m15243g2 = BuildersKt.m15243g(handlerContext2, authTabLauncher$launch$22, authTabLauncher$launch$122);
        if (m15243g2 != coroutineSingletons2) {
        }
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabLauncher_Factory.java =====
package com.wispr.p010ui.auth.browser;

import android.content.Context;
import p000.C3372kt;
import p000.xw4;

/* loaded from: classes3.dex */
public final class AuthTabLauncher_Factory implements xw4 {
    private final xw4 appContextProvider;
    private final xw4 browserGateProvider;

    private AuthTabLauncher_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.appContextProvider = xw4Var;
        this.browserGateProvider = xw4Var2;
    }

    public static AuthTabLauncher_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new AuthTabLauncher_Factory(xw4Var, xw4Var2);
    }

    public static AuthTabLauncher newInstance(Context context, C3372kt c3372kt) {
        return new AuthTabLauncher(context, c3372kt);
    }

    @Override // p000.yw4
    public AuthTabLauncher get() {
        return newInstance((Context) this.appContextProvider.get(), (C3372kt) this.browserGateProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/AuthTabResults.java =====
package com.wispr.p010ui.auth.browser;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.AbstractC2387g;
import p000.AbstractC3388l8;
import p000.C3226k8;
import p000.C3709t8;
import p000.C3921yu;
import p000.db0;
import p000.en0;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/AuthTabResults;", "Lcom/wispr/ui/auth/browser/AuthTabHost;", "Len0;", "activity", "Lkotlin/Function1;", "Landroid/net/Uri;", "", "onReturned", "<init>", "(Len0;Lkotlin/jvm/functions/Function1;)V", "url", "", "providerPackage", "redirectScheme", "launchAuthTab", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V", "", "resultCode", "uri", "onResult$ui", "(ILandroid/net/Uri;)V", "onResult", "Lkotlin/jvm/functions/Function1;", "Ll8;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "launcher", "Ll8;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AuthTabResults implements AuthTabHost {
    public static final int $stable = 8;
    private final AbstractC3388l8 launcher;
    private final Function1<Uri, Unit> onReturned;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthTabResults(en0 en0Var, Function1<? super Uri, Unit> function1) {
        en0Var.getClass();
        function1.getClass();
        this.onReturned = function1;
        C3709t8 c3709t8 = new C3709t8(3);
        c3709t8.f38328e = this;
        VarHandle.storeStoreFence();
        AbstractC3388l8 registerForActivityResult = en0Var.registerForActivityResult(new C3226k8(5), c3709t8);
        registerForActivityResult.getClass();
        this.launcher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launcher$lambda$0(AuthTabResults authTabResults, C3921yu c3921yu) {
        authTabResults.onResult$ui(c3921yu.f43748a, c3921yu.f43749b);
    }

    @Override // com.wispr.p010ui.auth.browser.AuthTabHost
    public void launchAuthTab(Uri url, String providerPackage, String redirectScheme) {
        url.getClass();
        providerPackage.getClass();
        redirectScheme.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra("androidx.browser.auth.extra.LAUNCH_AUTH_TAB", true);
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtras(new Bundle());
        intent.setPackage(providerPackage);
        AbstractC3388l8 abstractC3388l8 = this.launcher;
        intent.setData(url);
        intent.putExtra("androidx.browser.auth.extra.REDIRECT_SCHEME", redirectScheme);
        abstractC3388l8.mo11991a(intent);
    }

    public final void onResult$ui(int resultCode, Uri uri) {
        AuthSignalTelemetry.AuthTabOutcome authTabOutcomeOf = AuthTabHostKt.authTabOutcomeOf(resultCode, uri != null ? uri.getScheme() : null, uri != null ? uri.getHost() : null);
        AuthSignalTelemetry.f11456a.m5007d(authTabOutcomeOf);
        if ((authTabOutcomeOf == AuthSignalTelemetry.AuthTabOutcome.f11482i || authTabOutcomeOf == AuthSignalTelemetry.AuthTabOutcome.f11483v) && uri != null) {
            this.onReturned.invoke(uri);
            return;
        }
        if (authTabOutcomeOf == AuthSignalTelemetry.AuthTabOutcome.f11484w) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: Auth Tab closed without a redirect");
            return;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9165o(AbstractC2387g.m11491m("#auth: Auth Tab returned ", authTabOutcomeOf.getWireValue(), " (", uri != null ? uri.getScheme() : null, "://"), uri != null ? uri.getHost() : null, ")"), (Throwable) null, 4, (Object) null);
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/BrowserCandidates.java =====
package com.wispr.p010ui.auth.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/BrowserCandidates;", "", "defaultProvider", "", "defaultIsDefaultBrowser", "", "chromeProvider", "defaultBrowserPackage", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDefaultProvider", "()Ljava/lang/String;", "getDefaultIsDefaultBrowser", "()Z", "getChromeProvider", "getDefaultBrowserPackage", "chromeChangesProvider", "getChromeChangesProvider", "hasProvider", "getHasProvider", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BrowserCandidates {
    public static final int $stable = 0;
    private final String chromeProvider;
    private final String defaultBrowserPackage;
    private final boolean defaultIsDefaultBrowser;
    private final String defaultProvider;

    public BrowserCandidates(String str, boolean z, String str2, String str3) {
        this.defaultProvider = str;
        this.defaultIsDefaultBrowser = z;
        this.chromeProvider = str2;
        this.defaultBrowserPackage = str3;
    }

    public static /* synthetic */ BrowserCandidates copy$default(BrowserCandidates browserCandidates, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = browserCandidates.defaultProvider;
        }
        if ((i & 2) != 0) {
            z = browserCandidates.defaultIsDefaultBrowser;
        }
        if ((i & 4) != 0) {
            str2 = browserCandidates.chromeProvider;
        }
        if ((i & 8) != 0) {
            str3 = browserCandidates.defaultBrowserPackage;
        }
        return browserCandidates.copy(str, z, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDefaultProvider() {
        return this.defaultProvider;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDefaultIsDefaultBrowser() {
        return this.defaultIsDefaultBrowser;
    }

    /* renamed from: component3, reason: from getter */
    public final String getChromeProvider() {
        return this.chromeProvider;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDefaultBrowserPackage() {
        return this.defaultBrowserPackage;
    }

    public final BrowserCandidates copy(String defaultProvider, boolean defaultIsDefaultBrowser, String chromeProvider, String defaultBrowserPackage) {
        return new BrowserCandidates(defaultProvider, defaultIsDefaultBrowser, chromeProvider, defaultBrowserPackage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserCandidates)) {
            return false;
        }
        BrowserCandidates browserCandidates = (BrowserCandidates) other;
        return Intrinsics.m14858c(this.defaultProvider, browserCandidates.defaultProvider) && this.defaultIsDefaultBrowser == browserCandidates.defaultIsDefaultBrowser && Intrinsics.m14858c(this.chromeProvider, browserCandidates.chromeProvider) && Intrinsics.m14858c(this.defaultBrowserPackage, browserCandidates.defaultBrowserPackage);
    }

    public final boolean getChromeChangesProvider() {
        String str = this.chromeProvider;
        return (str == null || Intrinsics.m14858c(str, this.defaultProvider)) ? false : true;
    }

    public final String getChromeProvider() {
        return this.chromeProvider;
    }

    public final String getDefaultBrowserPackage() {
        return this.defaultBrowserPackage;
    }

    public final boolean getDefaultIsDefaultBrowser() {
        return this.defaultIsDefaultBrowser;
    }

    public final String getDefaultProvider() {
        return this.defaultProvider;
    }

    public final boolean getHasProvider() {
        return (this.defaultProvider == null && this.chromeProvider == null) ? false : true;
    }

    public int hashCode() {
        String str = this.defaultProvider;
        int m20973e = xp5.m20973e((str == null ? 0 : str.hashCode()) * 31, 31, this.defaultIsDefaultBrowser);
        String str2 = this.chromeProvider;
        int hashCode = (m20973e + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultBrowserPackage;
        return hashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.defaultProvider;
        boolean z = this.defaultIsDefaultBrowser;
        String str2 = this.chromeProvider;
        String str3 = this.defaultBrowserPackage;
        StringBuilder sb = new StringBuilder("BrowserCandidates(defaultProvider=");
        sb.append(str);
        sb.append(", defaultIsDefaultBrowser=");
        sb.append(z);
        sb.append(", chromeProvider=");
        return db0.m9166p(sb, str2, ", defaultBrowserPackage=", str3, ")");
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/BrowserLaunchReport.java =====
package com.wispr.p010ui.auth.browser;

import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolverKt;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0014\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "", "selection", "Lcom/wispr/ui/auth/browser/BrowserSelection;", "defaultBrowserPackage", "", "chromeArm", "Lcom/wispr/analytics/MultivariateArm;", "authTabArm", "chromeEligible", "", "authTabEligible", "<init>", "(Lcom/wispr/ui/auth/browser/BrowserSelection;Ljava/lang/String;Lcom/wispr/analytics/MultivariateArm;Lcom/wispr/analytics/MultivariateArm;ZZ)V", "getSelection", "()Lcom/wispr/ui/auth/browser/BrowserSelection;", "getDefaultBrowserPackage", "()Ljava/lang/String;", "getChromeArm", "()Lcom/wispr/analytics/MultivariateArm;", "getAuthTabArm", "getChromeEligible", "()Z", "getAuthTabEligible", "analyticsProperties", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BrowserLaunchReport {
    public static final int $stable = 0;
    private final MultivariateArm authTabArm;
    private final boolean authTabEligible;
    private final MultivariateArm chromeArm;
    private final boolean chromeEligible;
    private final String defaultBrowserPackage;
    private final BrowserSelection selection;

    public BrowserLaunchReport(BrowserSelection browserSelection, String str, MultivariateArm multivariateArm, MultivariateArm multivariateArm2, boolean z, boolean z2) {
        browserSelection.getClass();
        multivariateArm.getClass();
        multivariateArm2.getClass();
        this.selection = browserSelection;
        this.defaultBrowserPackage = str;
        this.chromeArm = multivariateArm;
        this.authTabArm = multivariateArm2;
        this.chromeEligible = z;
        this.authTabEligible = z2;
    }

    public static /* synthetic */ BrowserLaunchReport copy$default(BrowserLaunchReport browserLaunchReport, BrowserSelection browserSelection, String str, MultivariateArm multivariateArm, MultivariateArm multivariateArm2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            browserSelection = browserLaunchReport.selection;
        }
        if ((i & 2) != 0) {
            str = browserLaunchReport.defaultBrowserPackage;
        }
        if ((i & 4) != 0) {
            multivariateArm = browserLaunchReport.chromeArm;
        }
        if ((i & 8) != 0) {
            multivariateArm2 = browserLaunchReport.authTabArm;
        }
        if ((i & 16) != 0) {
            z = browserLaunchReport.chromeEligible;
        }
        if ((i & 32) != 0) {
            z2 = browserLaunchReport.authTabEligible;
        }
        boolean z3 = z;
        boolean z4 = z2;
        return browserLaunchReport.copy(browserSelection, str, multivariateArm, multivariateArm2, z3, z4);
    }

    public final Map<String, Object> analyticsProperties() {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.AUTH_BROWSER_SELECTION.getKey(), this.selection.getAnalyticsValue());
        String str = this.defaultBrowserPackage;
        if (str != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_DEFAULT_BROWSER.getKey(), str);
        }
        mapBuilder.put(AnalyticsEvent.Property.AUTH_CHROME_ARM.getKey(), MultivariateArmResolverKt.getArmTag(this.chromeArm));
        mapBuilder.put(AnalyticsEvent.Property.AUTH_TAB_ARM.getKey(), MultivariateArmResolverKt.getArmTag(this.authTabArm));
        mapBuilder.put(AnalyticsEvent.Property.AUTH_CHROME_ELIGIBLE.getKey(), Boolean.valueOf(this.chromeEligible));
        mapBuilder.put(AnalyticsEvent.Property.AUTH_TAB_ELIGIBLE.getKey(), Boolean.valueOf(this.authTabEligible));
        return mapBuilder.m14824b();
    }

    /* renamed from: component1, reason: from getter */
    public final BrowserSelection getSelection() {
        return this.selection;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDefaultBrowserPackage() {
        return this.defaultBrowserPackage;
    }

    /* renamed from: component3, reason: from getter */
    public final MultivariateArm getChromeArm() {
        return this.chromeArm;
    }

    /* renamed from: component4, reason: from getter */
    public final MultivariateArm getAuthTabArm() {
        return this.authTabArm;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getChromeEligible() {
        return this.chromeEligible;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAuthTabEligible() {
        return this.authTabEligible;
    }

    public final BrowserLaunchReport copy(BrowserSelection selection, String defaultBrowserPackage, MultivariateArm chromeArm, MultivariateArm authTabArm, boolean chromeEligible, boolean authTabEligible) {
        selection.getClass();
        chromeArm.getClass();
        authTabArm.getClass();
        return new BrowserLaunchReport(selection, defaultBrowserPackage, chromeArm, authTabArm, chromeEligible, authTabEligible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserLaunchReport)) {
            return false;
        }
        BrowserLaunchReport browserLaunchReport = (BrowserLaunchReport) other;
        return this.selection == browserLaunchReport.selection && Intrinsics.m14858c(this.defaultBrowserPackage, browserLaunchReport.defaultBrowserPackage) && this.chromeArm == browserLaunchReport.chromeArm && this.authTabArm == browserLaunchReport.authTabArm && this.chromeEligible == browserLaunchReport.chromeEligible && this.authTabEligible == browserLaunchReport.authTabEligible;
    }

    public final MultivariateArm getAuthTabArm() {
        return this.authTabArm;
    }

    public final boolean getAuthTabEligible() {
        return this.authTabEligible;
    }

    public final MultivariateArm getChromeArm() {
        return this.chromeArm;
    }

    public final boolean getChromeEligible() {
        return this.chromeEligible;
    }

    public final String getDefaultBrowserPackage() {
        return this.defaultBrowserPackage;
    }

    public final BrowserSelection getSelection() {
        return this.selection;
    }

    public int hashCode() {
        int hashCode = this.selection.hashCode() * 31;
        String str = this.defaultBrowserPackage;
        return Boolean.hashCode(this.authTabEligible) + xp5.m20973e((this.authTabArm.hashCode() + ((this.chromeArm.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31, this.chromeEligible);
    }

    public String toString() {
        return "BrowserLaunchReport(selection=" + this.selection + ", defaultBrowserPackage=" + this.defaultBrowserPackage + ", chromeArm=" + this.chromeArm + ", authTabArm=" + this.authTabArm + ", chromeEligible=" + this.chromeEligible + ", authTabEligible=" + this.authTabEligible + ")";
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/BrowserSelection.java =====
package com.wispr.p010ui.auth.browser;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/BrowserSelection;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "DEFAULT_BROWSER", "PREFERRED_CHROME", "FIRST_CAPABLE", "NONE", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BrowserSelection {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BrowserSelection[] $VALUES;
    private final String analyticsValue;
    public static final BrowserSelection DEFAULT_BROWSER = new BrowserSelection("DEFAULT_BROWSER", 0, "default_browser");
    public static final BrowserSelection PREFERRED_CHROME = new BrowserSelection("PREFERRED_CHROME", 1, "preferred_chrome");
    public static final BrowserSelection FIRST_CAPABLE = new BrowserSelection("FIRST_CAPABLE", 2, "first_capable");
    public static final BrowserSelection NONE = new BrowserSelection("NONE", 3, "none");

    private static final /* synthetic */ BrowserSelection[] $values() {
        return new BrowserSelection[]{DEFAULT_BROWSER, PREFERRED_CHROME, FIRST_CAPABLE, NONE};
    }

    static {
        BrowserSelection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BrowserSelection(String str, int i, String str2) {
        this.analyticsValue = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BrowserSelection valueOf(String str) {
        return (BrowserSelection) Enum.valueOf(BrowserSelection.class, str);
    }

    public static BrowserSelection[] values() {
        return (BrowserSelection[]) $VALUES.clone();
    }

    public final String getAnalyticsValue() {
        return this.analyticsValue;
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/LaunchPlan.java =====
package com.wispr.p010ui.auth.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/LaunchPlan;", "", "choice", "Lcom/wispr/ui/auth/browser/ProviderChoice;", "useAuthTab", "", "report", "Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "<init>", "(Lcom/wispr/ui/auth/browser/ProviderChoice;ZLcom/wispr/ui/auth/browser/BrowserLaunchReport;)V", "getChoice", "()Lcom/wispr/ui/auth/browser/ProviderChoice;", "getUseAuthTab", "()Z", "getReport", "()Lcom/wispr/ui/auth/browser/BrowserLaunchReport;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LaunchPlan {
    public static final int $stable = 0;
    private final ProviderChoice choice;
    private final BrowserLaunchReport report;
    private final boolean useAuthTab;

    public LaunchPlan(ProviderChoice providerChoice, boolean z, BrowserLaunchReport browserLaunchReport) {
        providerChoice.getClass();
        browserLaunchReport.getClass();
        this.choice = providerChoice;
        this.useAuthTab = z;
        this.report = browserLaunchReport;
    }

    public static /* synthetic */ LaunchPlan copy$default(LaunchPlan launchPlan, ProviderChoice providerChoice, boolean z, BrowserLaunchReport browserLaunchReport, int i, Object obj) {
        if ((i & 1) != 0) {
            providerChoice = launchPlan.choice;
        }
        if ((i & 2) != 0) {
            z = launchPlan.useAuthTab;
        }
        if ((i & 4) != 0) {
            browserLaunchReport = launchPlan.report;
        }
        return launchPlan.copy(providerChoice, z, browserLaunchReport);
    }

    /* renamed from: component1, reason: from getter */
    public final ProviderChoice getChoice() {
        return this.choice;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getUseAuthTab() {
        return this.useAuthTab;
    }

    /* renamed from: component3, reason: from getter */
    public final BrowserLaunchReport getReport() {
        return this.report;
    }

    public final LaunchPlan copy(ProviderChoice choice, boolean useAuthTab, BrowserLaunchReport report) {
        choice.getClass();
        report.getClass();
        return new LaunchPlan(choice, useAuthTab, report);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchPlan)) {
            return false;
        }
        LaunchPlan launchPlan = (LaunchPlan) other;
        return Intrinsics.m14858c(this.choice, launchPlan.choice) && this.useAuthTab == launchPlan.useAuthTab && Intrinsics.m14858c(this.report, launchPlan.report);
    }

    public final ProviderChoice getChoice() {
        return this.choice;
    }

    public final BrowserLaunchReport getReport() {
        return this.report;
    }

    public final boolean getUseAuthTab() {
        return this.useAuthTab;
    }

    public int hashCode() {
        return this.report.hashCode() + xp5.m20973e(this.choice.hashCode() * 31, 31, this.useAuthTab);
    }

    public String toString() {
        return "LaunchPlan(choice=" + this.choice + ", useAuthTab=" + this.useAuthTab + ", report=" + this.report + ")";
    }
}

// ===== FILE: com/wispr/p010ui/auth/browser/ProviderChoice.java =====
package com.wispr.p010ui.auth.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/auth/browser/ProviderChoice;", "", "providerPackage", "", "selection", "Lcom/wispr/ui/auth/browser/BrowserSelection;", "<init>", "(Ljava/lang/String;Lcom/wispr/ui/auth/browser/BrowserSelection;)V", "getProviderPackage", "()Ljava/lang/String;", "getSelection", "()Lcom/wispr/ui/auth/browser/BrowserSelection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ProviderChoice {
    public static final int $stable = 0;
    private final String providerPackage;
    private final BrowserSelection selection;

    public ProviderChoice(String str, BrowserSelection browserSelection) {
        browserSelection.getClass();
        this.providerPackage = str;
        this.selection = browserSelection;
    }

    public static /* synthetic */ ProviderChoice copy$default(ProviderChoice providerChoice, String str, BrowserSelection browserSelection, int i, Object obj) {
        if ((i & 1) != 0) {
            str = providerChoice.providerPackage;
        }
        if ((i & 2) != 0) {
            browserSelection = providerChoice.selection;
        }
        return providerChoice.copy(str, browserSelection);
    }

    /* renamed from: component1, reason: from getter */
    public final String getProviderPackage() {
        return this.providerPackage;
    }

    /* renamed from: component2, reason: from getter */
    public final BrowserSelection getSelection() {
        return this.selection;
    }

    public final ProviderChoice copy(String providerPackage, BrowserSelection selection) {
        selection.getClass();
        return new ProviderChoice(providerPackage, selection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderChoice)) {
            return false;
        }
        ProviderChoice providerChoice = (ProviderChoice) other;
        return Intrinsics.m14858c(this.providerPackage, providerChoice.providerPackage) && this.selection == providerChoice.selection;
    }

    public final String getProviderPackage() {
        return this.providerPackage;
    }

    public final BrowserSelection getSelection() {
        return this.selection;
    }

    public int hashCode() {
        String str = this.providerPackage;
        return this.selection.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "ProviderChoice(providerPackage=" + this.providerPackage + ", selection=" + this.selection + ")";
    }
}
