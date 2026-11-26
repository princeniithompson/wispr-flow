
// ===== FILE: com/wispr/flowapp/MainApplication$onCreate$1.java =====
package com.wispr.flowapp;

import com.wispr.analytics.AuthStorageTelemetryFlagKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class MainApplication$onCreate$1 extends FunctionReferenceImpl implements Function0<Boolean> {

    /* renamed from: d */
    public static final MainApplication$onCreate$1 f13770d = new MainApplication$onCreate$1(0, AuthStorageTelemetryFlagKt.class, "authStorageTelemetryEnabled", "authStorageTelemetryEnabled()Ljava/lang/Boolean;", 1);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AuthStorageTelemetryFlagKt.authStorageTelemetryEnabled();
    }
}

// ===== FILE: com/wispr/flowapp/MainApplication$onCreate$2.java =====
package com.wispr.flowapp;

import com.wispr.analytics.AudioSharingTelemetryFlagKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class MainApplication$onCreate$2 extends FunctionReferenceImpl implements Function0<Boolean> {

    /* renamed from: d */
    public static final MainApplication$onCreate$2 f13771d = new MainApplication$onCreate$2(0, AudioSharingTelemetryFlagKt.class, "audioSharingTelemetryEnabled", "audioSharingTelemetryEnabled()Ljava/lang/Boolean;", 1);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AudioSharingTelemetryFlagKt.audioSharingTelemetryEnabled();
    }
}

// ===== FILE: com/wispr/flowapp/MainApplication$onCreate$3.java =====
package com.wispr.flowapp;

import com.wispr.analytics.AuthSignalTelemetryFlagKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class MainApplication$onCreate$3 extends FunctionReferenceImpl implements Function0<Boolean> {

    /* renamed from: d */
    public static final MainApplication$onCreate$3 f13772d = new MainApplication$onCreate$3(0, AuthSignalTelemetryFlagKt.class, "authSignalTelemetryEnabled", "authSignalTelemetryEnabled()Ljava/lang/Boolean;", 1);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AuthSignalTelemetryFlagKt.authSignalTelemetryEnabled();
    }
}

// ===== FILE: com/wispr/flowapp/MainApplication$onCreate$4$4.java =====
package com.wispr.flowapp;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.subscription.BillingInitPolicy;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.w52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.MainApplication$onCreate$4$4", m19201f = "MainApplication.kt", m19202l = {284}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class MainApplication$onCreate$4$4 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13773d;

    /* renamed from: e */
    public final /* synthetic */ MainApplication f13774e;

    /* renamed from: i */
    public final /* synthetic */ FeatureFlagStateHolder f13775i;

    @Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "gate", "defer", "appState", "Landroidx/lifecycle/Lifecycle$State;", "serviceRunning"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.MainApplication$onCreate$4$4$1", m19201f = "MainApplication.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.MainApplication$onCreate$4$4$1 */
    final class C18171 extends SuspendLambda implements w52 {

        /* renamed from: d */
        public /* synthetic */ boolean f13776d;

        /* renamed from: e */
        public /* synthetic */ boolean f13777e;

        /* renamed from: i */
        public /* synthetic */ Lifecycle.State f13778i;

        /* renamed from: v */
        public /* synthetic */ boolean f13779v;

        @Override // p000.w52
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            boolean booleanValue2 = ((Boolean) obj2).booleanValue();
            boolean booleanValue3 = ((Boolean) obj4).booleanValue();
            C18171 c18171 = new C18171(5, (nv0) obj5);
            c18171.f13776d = booleanValue;
            c18171.f13777e = booleanValue2;
            c18171.f13778i = (Lifecycle.State) obj3;
            c18171.f13779v = booleanValue3;
            return c18171.invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f13776d;
            boolean z2 = this.f13777e;
            Lifecycle.State state = this.f13778i;
            boolean z3 = this.f13779v;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(BillingInitPolicy.INSTANCE.shouldInitialize(z, z2, state.compareTo(Lifecycle.State.f5617v) >= 0, z3));
        }
    }

    @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.MainApplication$onCreate$4$4$2", m19201f = "MainApplication.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.MainApplication$onCreate$4$4$2 */
    final class C18182 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public /* synthetic */ boolean f13780d;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            C18182 c18182 = new C18182(2, nv0Var);
            c18182.f13780d = ((Boolean) obj).booleanValue();
            return c18182;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C18182) create(bool, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f13780d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainApplication$onCreate$4$4(MainApplication mainApplication, FeatureFlagStateHolder featureFlagStateHolder, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13774e = mainApplication;
        this.f13775i = featureFlagStateHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new MainApplication$onCreate$4$4(this.f13774e, this.f13775i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainApplication$onCreate$4$4) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13773d;
        MainApplication mainApplication = this.f13774e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2 m15465h = FlowKt.m15465h(((MonetizationGate) ((te1) mainApplication.getMonetizationGateLazy()).get()).isEnabledFlow(), this.f13775i.flagFlow(RemoteConfigKeys.AndroidDeferBillingInit.getKey(), true), FlowKt.m15459b(ProcessLifecycleOwner.f5621L.f5622A.f5699i), ServiceStateHolder.INSTANCE.isRunning(), new C18171(5, null));
            C18182 c18182 = new C18182(2, null);
            this.f13773d = 1;
            if (FlowKt.m15477t(m15465h, c18182, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        ((SubscriptionsClient) ((te1) mainApplication.getSubscriptionsClientLazy()).get()).initialize();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/MainApplication$onCreate$4$6$1.java =====
package com.wispr.flowapp;

import com.wispr.data.retention.LocalDataRetentionRepository;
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
import p000.te1;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.MainApplication$onCreate$4$6$1", m19201f = "MainApplication.kt", m19202l = {305}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class MainApplication$onCreate$4$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f13781d;

    /* renamed from: e */
    public final /* synthetic */ MainApplication f13782e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainApplication$onCreate$4$6$1(MainApplication mainApplication, nv0 nv0Var) {
        super(2, nv0Var);
        this.f13782e = mainApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new MainApplication$onCreate$4$6$1(this.f13782e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainApplication$onCreate$4$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f13781d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            LocalDataRetentionRepository localDataRetentionRepository = (LocalDataRetentionRepository) ((te1) this.f13782e.getLocalDataRetentionRepositoryLazy()).get();
            this.f13781d = 1;
            if (localDataRetentionRepository.enforceForCurrentAccount(this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/MainApplication.java =====
package com.wispr.flowapp;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.C0512p;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.connectivity.ConnectivityManager;
import com.wispr.data.flowbar.AccessibilityServiceStateHolder;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.preferences.UserScopedPreferencesCoordinator;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.data.styles.StylePersonalizationPrefsKt;
import com.wispr.data.styles.StylePersonalizationState;
import com.wispr.extension.ContextExtensionKt;
import com.wispr.flowapp.coordinator.C1831a;
import com.wispr.flowapp.extensions.ApplicationExtensionsKt;
import com.wispr.flowapp.extensions.SentryExtensionKt;
import com.wispr.flowapp.notification.WordLimitNotificationCoordinator;
import com.wispr.flowapp.sentry.AppLivenessCoordinator;
import com.wispr.flowapp.sentry.AudioSharingMetrics;
import com.wispr.flowapp.sentry.AuthSignalMetrics;
import com.wispr.flowapp.sentry.AuthStorageMetrics;
import com.wispr.flowapp.sentry.FileTranscribeMetrics;
import com.wispr.flowapp.sentry.SentryUserManager;
import com.wispr.flowapp.sentry.TlsMetrics;
import com.wispr.flowapp.service.AndroidGhostDeviceState;
import com.wispr.flowapp.service.MainServiceWatchdog;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.FileTranscribeTelemetry;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import com.wispr.util.AuthStorageTelemetry;
import io.sentry.android.core.performance.C2707d;
import io.sentry.android.core.performance.C2708e;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.C2473ib;
import p000.C3570pu;
import p000.ec3;
import p000.f35;
import p000.lh3;
import p000.p02;
import p000.pk3;
import p000.r96;
import p000.te1;
import p000.x63;
import p000.xc2;
import p000.y02;

@Metadata(m14735d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010\u000e\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010\u000e\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010\u000e\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u0012R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u0010\u000e\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u0010\u0012R(\u00104\u001a\b\u0012\u0004\u0012\u0002030\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u0010\u000e\u001a\u0004\b5\u0010\u0010\"\u0004\b6\u0010\u0012R(\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u0010\u000e\u001a\u0004\b9\u0010\u0010\"\u0004\b:\u0010\u0012R(\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010\u000e\u001a\u0004\b=\u0010\u0010\"\u0004\b>\u0010\u0012R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010\u000e\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R(\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010\u000e\u001a\u0004\bE\u0010\u0010\"\u0004\bF\u0010\u0012R\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, m14736d2 = {"Lcom/wispr/flowapp/MainApplication;", "Landroid/app/Application;", "<init>", "()V", "", "onCreate", "onTerminate", "", "isAccessibilityProcess", "()Z", "assertAccessibilityProcessSplitInManifest", "Lx63;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManagerLazy", "Lx63;", "getSharedPrefsManagerLazy", "()Lx63;", "setSharedPrefsManagerLazy", "(Lx63;)V", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractorLazy", "getAnalyticsInteractorLazy", "setAnalyticsInteractorLazy", "Lcom/wispr/analytics/CustomerIoInteractor;", "customerIoInteractorLazy", "getCustomerIoInteractorLazy", "setCustomerIoInteractorLazy", "Lcom/wispr/flowapp/sentry/SentryUserManager;", "sentryUserManagerLazy", "getSentryUserManagerLazy", "setSentryUserManagerLazy", "Lcom/wispr/connectivity/ConnectivityManager;", "connectivityManagerLazy", "getConnectivityManagerLazy", "setConnectivityManagerLazy", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "historyLimitProviderLazy", "getHistoryLimitProviderLazy", "setHistoryLimitProviderLazy", "Lcom/wispr/data/preferences/UserScopedPreferencesCoordinator;", "userScopedPreferencesCoordinatorLazy", "getUserScopedPreferencesCoordinatorLazy", "setUserScopedPreferencesCoordinatorLazy", "Lcom/wispr/flowapp/coordinator/a;", "onboardingSignOutResetCoordinatorLazy", "getOnboardingSignOutResetCoordinatorLazy", "setOnboardingSignOutResetCoordinatorLazy", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "featureFlagStateHolderLazy", "getFeatureFlagStateHolderLazy", "setFeatureFlagStateHolderLazy", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "subscriptionsClientLazy", "getSubscriptionsClientLazy", "setSubscriptionsClientLazy", "Lcom/wispr/flowapp/notification/WordLimitNotificationCoordinator;", "wordLimitNotificationCoordinatorLazy", "getWordLimitNotificationCoordinatorLazy", "setWordLimitNotificationCoordinatorLazy", "Lcom/wispr/payment/MonetizationGate;", "monetizationGateLazy", "getMonetizationGateLazy", "setMonetizationGateLazy", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "localDataRetentionRepositoryLazy", "getLocalDataRetentionRepositoryLazy", "setLocalDataRetentionRepositoryLazy", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepositoryLazy", "getAuthenticatorRepositoryLazy", "setAuthenticatorRepositoryLazy", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lkotlinx/coroutines/CoroutineScope;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public class MainApplication extends xc2 {
    public static final int $stable = 8;
    public x63 analyticsInteractorLazy;
    private final CoroutineScope applicationScope;
    public x63 authenticatorRepositoryLazy;
    public x63 connectivityManagerLazy;
    public x63 customerIoInteractorLazy;
    public x63 featureFlagStateHolderLazy;
    public x63 historyLimitProviderLazy;
    public x63 localDataRetentionRepositoryLazy;
    public x63 monetizationGateLazy;
    public x63 onboardingSignOutResetCoordinatorLazy;
    public x63 sentryUserManagerLazy;
    public x63 sharedPrefsManagerLazy;
    public x63 subscriptionsClientLazy;
    public x63 userScopedPreferencesCoordinatorLazy;
    public x63 wordLimitNotificationCoordinatorLazy;

    public MainApplication() {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.applicationScope = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()));
    }

    private final void assertAccessibilityProcessSplitInManifest() {
    }

    private final boolean isAccessibilityProcess() {
        String processName = Application.getProcessName();
        return processName != null && C3328d.m15206m(processName, AndroidGhostDeviceState.ACCESSIBILITY_PROCESS_SUFFIX, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainApplication mainApplication, SharedPrefsManager sharedPrefsManager, boolean z) {
        Object obj = ((te1) mainApplication.getAnalyticsInteractorLazy()).get();
        obj.getClass();
        AnalyticsInteractor analyticsInteractor = (AnalyticsInteractor) obj;
        Object obj2 = ((te1) mainApplication.getHistoryLimitProviderLazy()).get();
        obj2.getClass();
        TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider = (TranscriptionHistoryLimitProvider) obj2;
        Object obj3 = ((te1) mainApplication.getFeatureFlagStateHolderLazy()).get();
        obj3.getClass();
        FeatureFlagStateHolder featureFlagStateHolder = (FeatureFlagStateHolder) obj3;
        sharedPrefsManager.migrateInstallScopedKeysIfNeeded();
        ((UserScopedPreferencesCoordinator) ((te1) mainApplication.getUserScopedPreferencesCoordinatorLazy()).get()).start();
        ((C1831a) ((te1) mainApplication.getOnboardingSignOutResetCoordinatorLazy()).get()).m6422a();
        AppLivenessCoordinator appLivenessCoordinator = AppLivenessCoordinator.INSTANCE;
        C2473ib c2473ib = new C2473ib(4);
        c2473ib.f21417e = analyticsInteractor;
        VarHandle.storeStoreFence();
        appLivenessCoordinator.start(mainApplication, sharedPrefsManager, c2473ib, new lh3(18));
        p02 p02Var = new p02(15);
        p02Var.f34144e = featureFlagStateHolder;
        p02Var.f34145i = analyticsInteractor;
        VarHandle.storeStoreFence();
        ContextExtensionKt.initAnalytics$default(mainApplication, false, false, !z, p02Var, 2, null);
        if (!z) {
            analyticsInteractor.enableFeatureFlagTracking();
        }
        ((CustomerIoInteractor) ((te1) mainApplication.getCustomerIoInteractorLazy()).get()).initialize();
        BuildersKt.m15240d(mainApplication.applicationScope, null, null, new MainApplication$onCreate$4$4(mainApplication, featureFlagStateHolder, null), 3);
        ((WordLimitNotificationCoordinator) ((te1) mainApplication.getWordLimitNotificationCoordinatorLazy()).get()).start();
        y02 y02Var = new y02(19);
        y02Var.f42858e = mainApplication;
        VarHandle.storeStoreFence();
        transcriptionHistoryLimitProvider.setOnStorageWarning(y02Var);
        transcriptionHistoryLimitProvider.evaluate();
        C0512p c0512p = ProcessLifecycleOwner.f5621L.f5622A;
        C3570pu c3570pu = new C3570pu(3);
        c3570pu.f34932e = mainApplication;
        VarHandle.storeStoreFence();
        c0512p.addObserver(c3570pu);
        MainServiceWatchdog.INSTANCE.ensureStarted(mainApplication, MainServiceWatchdog.SOURCE_APPLICATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0$1() {
        return AccessibilityServiceStateHolder.INSTANCE.isBound();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$2(FeatureFlagStateHolder featureFlagStateHolder, AnalyticsInteractor analyticsInteractor) {
        featureFlagStateHolder.onFlagsChanged();
        FeatureFlagsState featureFlagsState = FeatureFlagsState.INSTANCE;
        featureFlagsState.markLoaded(analyticsInteractor.distinctId());
        AppLivenessCoordinator.INSTANCE.onFlagsLoaded();
        r96 r96Var = r96.f36213a;
        boolean isLoaded = featureFlagsState.isLoaded();
        int loadCount = featureFlagsState.getLoadCount();
        C2473ib c2473ib = new C2473ib(3);
        c2473ib.f21417e = analyticsInteractor;
        VarHandle.storeStoreFence();
        r96Var.m18536p(isLoaded, loadCount, c2473ib);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$3(MainApplication mainApplication, TranscriptionHistoryLimitProvider.StorageLevel storageLevel) {
        storageLevel.getClass();
        ApplicationExtensionsKt.handleStorageLevel(mainApplication, storageLevel);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$4(MainApplication mainApplication, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_START) {
            CoroutineScope coroutineScope = mainApplication.applicationScope;
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            BuildersKt.m15240d(coroutineScope, DefaultIoScheduler.f29260e, null, new MainApplication$onCreate$4$6$1(mainApplication, null), 2);
            ((AuthenticatorRepository) ((te1) mainApplication.getAuthenticatorRepositoryLazy()).get()).m5101D0();
        }
    }

    public final x63 getAnalyticsInteractorLazy() {
        x63 x63Var = this.analyticsInteractorLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("analyticsInteractorLazy");
        throw null;
    }

    public final x63 getAuthenticatorRepositoryLazy() {
        x63 x63Var = this.authenticatorRepositoryLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("authenticatorRepositoryLazy");
        throw null;
    }

    public final x63 getConnectivityManagerLazy() {
        x63 x63Var = this.connectivityManagerLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("connectivityManagerLazy");
        throw null;
    }

    public final x63 getCustomerIoInteractorLazy() {
        x63 x63Var = this.customerIoInteractorLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("customerIoInteractorLazy");
        throw null;
    }

    public final x63 getFeatureFlagStateHolderLazy() {
        x63 x63Var = this.featureFlagStateHolderLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("featureFlagStateHolderLazy");
        throw null;
    }

    public final x63 getHistoryLimitProviderLazy() {
        x63 x63Var = this.historyLimitProviderLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("historyLimitProviderLazy");
        throw null;
    }

    public final x63 getLocalDataRetentionRepositoryLazy() {
        x63 x63Var = this.localDataRetentionRepositoryLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("localDataRetentionRepositoryLazy");
        throw null;
    }

    public final x63 getMonetizationGateLazy() {
        x63 x63Var = this.monetizationGateLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("monetizationGateLazy");
        throw null;
    }

    public final x63 getOnboardingSignOutResetCoordinatorLazy() {
        x63 x63Var = this.onboardingSignOutResetCoordinatorLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("onboardingSignOutResetCoordinatorLazy");
        throw null;
    }

    public final x63 getSentryUserManagerLazy() {
        x63 x63Var = this.sentryUserManagerLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("sentryUserManagerLazy");
        throw null;
    }

    public final x63 getSharedPrefsManagerLazy() {
        x63 x63Var = this.sharedPrefsManagerLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("sharedPrefsManagerLazy");
        throw null;
    }

    public final x63 getSubscriptionsClientLazy() {
        x63 x63Var = this.subscriptionsClientLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("subscriptionsClientLazy");
        throw null;
    }

    public final x63 getUserScopedPreferencesCoordinatorLazy() {
        x63 x63Var = this.userScopedPreferencesCoordinatorLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("userScopedPreferencesCoordinatorLazy");
        throw null;
    }

    public final x63 getWordLimitNotificationCoordinatorLazy() {
        x63 x63Var = this.wordLimitNotificationCoordinatorLazy;
        if (x63Var != null) {
            return x63Var;
        }
        Intrinsics.m14864i("wordLimitNotificationCoordinatorLazy");
        throw null;
    }

    @Override // p000.xc2, android.app.Application
    public void onCreate() {
        C2707d c2707d = C2707d.f23237T;
        long uptimeMillis = SystemClock.uptimeMillis();
        C2707d m13170b = C2707d.m13170b();
        C2708e c2708e = m13170b.f23252w;
        if (c2708e.f23255i == 0) {
            c2708e.m13179d(uptimeMillis);
            m13170b.m13176g(this);
        }
        super.onCreate();
        ApplicationExtensionsKt.initSentry(this);
        if (isAccessibilityProcess()) {
            ((SharedPrefsManager) ((te1) getSharedPrefsManagerLazy()).get()).init(this);
            C2707d.m13171c(this);
            return;
        }
        assertAccessibilityProcessSplitInManifest();
        AuthStorageTelemetry.INSTANCE.configure(AuthStorageMetrics.INSTANCE, MainApplication$onCreate$1.f13770d);
        AudioSharingTelemetry.INSTANCE.configure(AudioSharingMetrics.INSTANCE, MainApplication$onCreate$2.f13771d);
        FileTranscribeTelemetry.INSTANCE.configure(FileTranscribeMetrics.INSTANCE);
        r96.f36213a.m18529g(TlsMetrics.INSTANCE);
        AuthSignalTelemetry.f11456a.m5008e(AuthSignalMetrics.INSTANCE, MainApplication$onCreate$3.f13772d);
        Object obj = ((te1) getSharedPrefsManagerLazy()).get();
        obj.getClass();
        SharedPrefsManager sharedPrefsManager = (SharedPrefsManager) obj;
        Object obj2 = ((te1) getSentryUserManagerLazy()).get();
        obj2.getClass();
        ((SentryUserManager) obj2).start();
        ApplicationExtensionsKt.initAppsFlyer(this);
        SentryExtensionKt.checkConfigurationCompatibility(f35.f17688a.getOrCreateKotlinClass(MainApplication.class));
        sharedPrefsManager.init(this);
        sharedPrefsManager.backfillStylePersonalizationIfNeeded();
        boolean z = sharedPrefsManager.getBoolean(PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false);
        BubbleEligibilityGate.INSTANCE.seedOnboardingComplete(z);
        StylePersonalizationState.INSTANCE.seed(StylePersonalizationPrefsKt.readStylePersonalizationSnapshot(sharedPrefsManager, null));
        Handler handler = new Handler(Looper.getMainLooper());
        pk3 pk3Var = new pk3(0);
        pk3Var.f34709i = this;
        pk3Var.f34710v = sharedPrefsManager;
        pk3Var.f34708e = z;
        VarHandle.storeStoreFence();
        handler.post(pk3Var);
        C2707d.m13171c(this);
    }

    @Override // android.app.Application
    public void onTerminate() {
        if (!isAccessibilityProcess()) {
            ((ConnectivityManager) ((te1) getConnectivityManagerLazy()).get()).cleanup();
        }
        super.onTerminate();
    }

    public final void setAnalyticsInteractorLazy(x63 x63Var) {
        x63Var.getClass();
        this.analyticsInteractorLazy = x63Var;
    }

    public final void setAuthenticatorRepositoryLazy(x63 x63Var) {
        x63Var.getClass();
        this.authenticatorRepositoryLazy = x63Var;
    }

    public final void setConnectivityManagerLazy(x63 x63Var) {
        x63Var.getClass();
        this.connectivityManagerLazy = x63Var;
    }

    public final void setCustomerIoInteractorLazy(x63 x63Var) {
        x63Var.getClass();
        this.customerIoInteractorLazy = x63Var;
    }

    public final void setFeatureFlagStateHolderLazy(x63 x63Var) {
        x63Var.getClass();
        this.featureFlagStateHolderLazy = x63Var;
    }

    public final void setHistoryLimitProviderLazy(x63 x63Var) {
        x63Var.getClass();
        this.historyLimitProviderLazy = x63Var;
    }

    public final void setLocalDataRetentionRepositoryLazy(x63 x63Var) {
        x63Var.getClass();
        this.localDataRetentionRepositoryLazy = x63Var;
    }

    public final void setMonetizationGateLazy(x63 x63Var) {
        x63Var.getClass();
        this.monetizationGateLazy = x63Var;
    }

    public final void setOnboardingSignOutResetCoordinatorLazy(x63 x63Var) {
        x63Var.getClass();
        this.onboardingSignOutResetCoordinatorLazy = x63Var;
    }

    public final void setSentryUserManagerLazy(x63 x63Var) {
        x63Var.getClass();
        this.sentryUserManagerLazy = x63Var;
    }

    public final void setSharedPrefsManagerLazy(x63 x63Var) {
        x63Var.getClass();
        this.sharedPrefsManagerLazy = x63Var;
    }

    public final void setSubscriptionsClientLazy(x63 x63Var) {
        x63Var.getClass();
        this.subscriptionsClientLazy = x63Var;
    }

    public final void setUserScopedPreferencesCoordinatorLazy(x63 x63Var) {
        x63Var.getClass();
        this.userScopedPreferencesCoordinatorLazy = x63Var;
    }

    public final void setWordLimitNotificationCoordinatorLazy(x63 x63Var) {
        x63Var.getClass();
        this.wordLimitNotificationCoordinatorLazy = x63Var;
    }
}
