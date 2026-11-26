
// ===== FILE: com/wispr/flowapp/navigation/AppNavInteractor.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\rÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppNavInteractor;", "", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Ljavax/inject/Inject;", "getFirstAppLaunchCaptured", "", "setFirstAppLaunchCaptured", "", "captured", "app", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppNavInteractor {
    public static final int $stable = 8;
    private final SharedPrefsManager sharedPrefsManager;

    public AppNavInteractor(SharedPrefsManager sharedPrefsManager) {
        sharedPrefsManager.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
    }

    public final boolean getFirstAppLaunchCaptured() {
        return SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED, false, 2, null);
    }

    public final void setFirstAppLaunchCaptured(boolean captured) {
        this.sharedPrefsManager.putBoolean(PreferenceKeys.KEY_FIRST_APP_LAUNCH_CAPTURED, captured, true);
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavInteractor_Factory.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AppNavInteractor_Factory implements xw4 {
    private final xw4 sharedPrefsManagerProvider;

    private AppNavInteractor_Factory(xw4 xw4Var) {
        this.sharedPrefsManagerProvider = xw4Var;
    }

    public static AppNavInteractor_Factory create(xw4 xw4Var) {
        return new AppNavInteractor_Factory(xw4Var);
    }

    public static AppNavInteractor newInstance(SharedPrefsManager sharedPrefsManager) {
        return new AppNavInteractor(sharedPrefsManager);
    }

    @Override // p000.yw4
    public AppNavInteractor get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$11$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.p010ui.extension.ContextExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.InterfaceC3808vu;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.vz3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$11$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ Context $context;
    final /* synthetic */ zt5 $ipBlockState;
    final /* synthetic */ zt5 $isResolvingAuthDeepLink;
    final /* synthetic */ zt5 $signInStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$11$1(vz3<c04> vz3Var, AppNavViewModel appNavViewModel, zt5 zt5Var, zt5 zt5Var2, zt5 zt5Var3, Context context, nv0<? super AppNavScreenKt$AppNavScreen$11$1> nv0Var) {
        super(2, nv0Var);
        this.$backStack = vz3Var;
        this.$appNavViewModel = appNavViewModel;
        this.$ipBlockState = zt5Var;
        this.$signInStatus = zt5Var2;
        this.$isResolvingAuthDeepLink = zt5Var3;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$11$1(this.$backStack, this.$appNavViewModel, this.$ipBlockState, this.$signInStatus, this.$isResolvingAuthDeepLink, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$11$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        c04 c04Var = null;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c04 c04Var2 = (c04) CollectionsKt.m14765V(this.$backStack);
        if (c04Var2 instanceof AppRoute.SplashRoute) {
            if (this.$appNavViewModel.shouldForceUpdate()) {
                c04Var = AppRoute.ForceUpdateRoute.INSTANCE;
            } else if (this.$ipBlockState.getValue() != null) {
                c04Var = AppRoute.AuthRoute.IpAllowlistBlockedRoute.INSTANCE;
            } else if (this.$signInStatus.getValue() instanceof InterfaceC3808vu.a) {
                c04Var = this.$appNavViewModel.getDefaultSignedInRoute();
            } else if (this.$signInStatus.getValue() instanceof InterfaceC3808vu.b) {
                c04Var = ((Boolean) this.$isResolvingAuthDeepLink.getValue()).booleanValue() ? (AppRoute) c04Var2 : this.$appNavViewModel.getDefaultSignedOutRoute();
            }
            if (c04Var != null) {
                Context context = this.$context;
                vz3<c04> vz3Var = this.$backStack;
                if (!c04Var2.equals(c04Var)) {
                    if (!(c04Var instanceof AppRoute.SignedInRoute.DashboardRoute) || ContextExtensionKt.isAccessibilityServiceEnabled(context)) {
                        BackStackExtensionsKt.navigateTo(vz3Var, c04Var, new c04[0]);
                    } else {
                        BackStackExtensionsKt.navigateTo(vz3Var, c04Var, AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
                    }
                }
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$12$1$started$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.flowbar.ServiceStateHolder;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1$started$1", m19201f = "AppNavScreen.kt", m19202l = {368}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$12$1$started$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    int label;

    public AppNavScreenKt$AppNavScreen$12$1$started$1(nv0<? super AppNavScreenKt$AppNavScreen$12$1$started$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$12$1$started$1(nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$12$1$started$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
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
        StateFlow<Boolean> isRunning = ServiceStateHolder.INSTANCE.isRunning();
        C18351 c18351 = new C18351(null);
        this.label = 1;
        Object m15477t = FlowKt.m15477t(isRunning, c18351, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }

    @Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14736d2 = {"<anonymous>", "", "it"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1$started$1$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1$started$1$1 */
    public static final class C18351 extends SuspendLambda implements Function2<Boolean, nv0<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        public C18351(nv0<? super C18351> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C18351 c18351 = new C18351(nv0Var);
            c18351.Z$0 = ((Boolean) obj).booleanValue();
            return c18351;
        }

        public final Object invoke(boolean z, nv0<? super Boolean> nv0Var) {
            return ((C18351) create(Boolean.valueOf(z), nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return Boolean.valueOf(z);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (nv0<? super Boolean>) obj2);
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$12$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$12$1", m19201f = "AppNavScreen.kt", m19202l = {367}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$12$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ zt5 $signInStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$12$1(zt5 zt5Var, Context context, nv0<? super AppNavScreenKt$AppNavScreen$12$1> nv0Var) {
        super(2, nv0Var);
        this.$signInStatus = zt5Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$12$1(this.$signInStatus, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$12$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.$signInStatus.getValue() instanceof InterfaceC3808vu.a) {
                if (ContextExtensionKt.startFlowServiceIfPermitted$default(this.$context, "auth_signed_in", null, 2, null)) {
                    AppNavScreenKt$AppNavScreen$12$1$started$1 appNavScreenKt$AppNavScreen$12$1$started$1 = new AppNavScreenKt$AppNavScreen$12$1$started$1(null);
                    this.label = 1;
                    obj = TimeoutKt.m15383c(1500L, appNavScreenKt$AppNavScreen$12$1$started$1, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    FlowLoggerKt.logw$default("AppNavScreen", "#auth post-login FlowService start was not issued — see startFlowServiceIfPermitted logs", (Throwable) null, 4, (Object) null);
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        if (obj == null) {
            ContextExtensionKt.startFlowServiceIfPermitted$default(this.$context, "auth_signed_in_retry", null, 2, null);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$13$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import com.wispr.p010ui.extension.ContextExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$13$1", m19201f = "AppNavScreen.kt", m19202l = {385}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$13$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<PlanPageRequest, Unit> $openPlanRoute;
    final /* synthetic */ zt5 $signInStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppNavScreenKt$AppNavScreen$13$1(zt5 zt5Var, AppNavViewModel appNavViewModel, Context context, Function1<? super PlanPageRequest, Unit> function1, nv0<? super AppNavScreenKt$AppNavScreen$13$1> nv0Var) {
        super(2, nv0Var);
        this.$signInStatus = zt5Var;
        this.$appNavViewModel = appNavViewModel;
        this.$context = context;
        this.$openPlanRoute = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$13$1(this.$signInStatus, this.$appNavViewModel, this.$context, this.$openPlanRoute, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$13$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!(this.$signInStatus.getValue() instanceof InterfaceC3808vu.a)) {
                return Unit.f27308a;
            }
            FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1 m15475r = FlowKt.m15475r(this.$appNavViewModel.getPlanPageRequest());
            final AppNavViewModel appNavViewModel = this.$appNavViewModel;
            final Context context = this.$context;
            final Function1<PlanPageRequest, Unit> function1 = this.$openPlanRoute;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$13$1.1
                public final Object emit(PlanPageRequest planPageRequest, nv0<? super Unit> nv0Var) {
                    AppNavViewModel.this.onPlanPageRequestConsumed();
                    if (!AppNavViewModel.this.shouldForceUpdate() && AppNavViewModel.this.isOnboardingCompleted() && ContextExtensionKt.isAccessibilityServiceEnabled(context)) {
                        function1.invoke(planPageRequest);
                        return Unit.f27308a;
                    }
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((PlanPageRequest) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15475r.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$14$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.p010ui.extension.ContextExtensionKt;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import p000.InterfaceC3808vu;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.vz3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$14$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$14$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ Context $context;
    final /* synthetic */ zt5 $pendingDeepLinkBackStack;
    final /* synthetic */ zt5 $signInStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$14$1(zt5 zt5Var, AppNavViewModel appNavViewModel, zt5 zt5Var2, vz3<c04> vz3Var, Context context, nv0<? super AppNavScreenKt$AppNavScreen$14$1> nv0Var) {
        super(2, nv0Var);
        this.$pendingDeepLinkBackStack = zt5Var;
        this.$appNavViewModel = appNavViewModel;
        this.$signInStatus = zt5Var2;
        this.$backStack = vz3Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$14$1(this.$pendingDeepLinkBackStack, this.$appNavViewModel, this.$signInStatus, this.$backStack, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$14$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        List list = (List) this.$pendingDeepLinkBackStack.getValue();
        if (list != null && !list.isEmpty() && !this.$appNavViewModel.shouldForceUpdate()) {
            if (this.$signInStatus.getValue() instanceof InterfaceC3808vu.a) {
                if (this.$appNavViewModel.isOnboardingCompleted()) {
                    if ((CollectionsKt.m14764U(list) instanceof AppRoute.SignedInRoute.AccessibilityPermissionRoute) || !ContextExtensionKt.isAccessibilityServiceEnabled(this.$context)) {
                        BackStackExtensionsKt.navigateTo(this.$backStack, new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
                    } else {
                        vz3<c04> vz3Var = this.$backStack;
                        c04 c04Var = (c04) CollectionsKt.m14757N(list);
                        AppRoute.SignedInRoute[] signedInRouteArr = (AppRoute.SignedInRoute[]) CollectionsKt.m14752I(1, list).toArray(new AppRoute.SignedInRoute[0]);
                        BackStackExtensionsKt.navigateTo(vz3Var, c04Var, (c04[]) Arrays.copyOf(signedInRouteArr, signedInRouteArr.length));
                    }
                    this.$appNavViewModel.consumePendingDeepLinkBackStack();
                } else {
                    BackStackExtensionsKt.navigateTo(this.$backStack, AppRoute.SignedInRoute.OnboardingRoute.INSTANCE, new c04[0]);
                }
            }
            return Unit.f27308a;
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$15$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import android.widget.Toast;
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
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$15$1", m19201f = "AppNavScreen.kt", m19202l = {448}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$15$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$15$1(AppNavViewModel appNavViewModel, Context context, nv0<? super AppNavScreenKt$AppNavScreen$15$1> nv0Var) {
        super(2, nv0Var);
        this.$appNavViewModel = appNavViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$15$1(this.$appNavViewModel, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$15$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<Unit> sessionExpiredEvent = this.$appNavViewModel.getSessionExpiredEvent();
            final Context context = this.$context;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$15$1.1
                public final Object emit(Unit unit, nv0<? super Unit> nv0Var) {
                    Toast.makeText(context, "Your session has expired. Please sign in again.", 1).show();
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Unit) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (sessionExpiredEvent.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$16$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import p000.InterfaceC3808vu;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.vz3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$16$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$16$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ zt5 $ipBlockState;
    final /* synthetic */ zt5 $signInStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$16$1(vz3<c04> vz3Var, zt5 zt5Var, AppNavViewModel appNavViewModel, zt5 zt5Var2, nv0<? super AppNavScreenKt$AppNavScreen$16$1> nv0Var) {
        super(2, nv0Var);
        this.$backStack = vz3Var;
        this.$signInStatus = zt5Var;
        this.$appNavViewModel = appNavViewModel;
        this.$ipBlockState = zt5Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$16$1(this.$backStack, this.$signInStatus, this.$appNavViewModel, this.$ipBlockState, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$16$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c04 c04Var = (c04) CollectionsKt.m14765V(this.$backStack);
        if (!(c04Var instanceof AppRoute.SplashRoute)) {
            InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) this.$signInStatus.getValue();
            if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                if (c04Var instanceof AppRoute.AuthRoute) {
                    BackStackExtensionsKt.navigateTo(this.$backStack, this.$appNavViewModel.getDefaultSignedInRoute(), new c04[0]);
                }
            } else if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                if (c04Var instanceof AppRoute.SignedInRoute) {
                    BackStackExtensionsKt.navigateTo(this.$backStack, this.$ipBlockState.getValue() != null ? AppRoute.AuthRoute.IpAllowlistBlockedRoute.INSTANCE : this.$appNavViewModel.getDefaultSignedOutRoute(), new c04[0]);
                }
            } else if (!Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.c.f40695a)) {
                ra0.m18540d();
                return null;
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$17$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.vz3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$17$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$17$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ zt5 $ipBlockState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$17$1(vz3<c04> vz3Var, zt5 zt5Var, AppNavViewModel appNavViewModel, nv0<? super AppNavScreenKt$AppNavScreen$17$1> nv0Var) {
        super(2, nv0Var);
        this.$backStack = vz3Var;
        this.$ipBlockState = zt5Var;
        this.$appNavViewModel = appNavViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$17$1(this.$backStack, this.$ipBlockState, this.$appNavViewModel, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$17$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c04 c04Var = (c04) CollectionsKt.m14765V(this.$backStack);
        if (c04Var != null && !(c04Var instanceof AppRoute.SplashRoute) && !(c04Var instanceof AppRoute.ForceUpdateRoute)) {
            if (this.$ipBlockState.getValue() != null && !(c04Var instanceof AppRoute.AuthRoute.IpAllowlistBlockedRoute)) {
                BackStackExtensionsKt.navigateTo(this.$backStack, AppRoute.AuthRoute.IpAllowlistBlockedRoute.INSTANCE, new c04[0]);
            } else if (this.$ipBlockState.getValue() == null && (c04Var instanceof AppRoute.AuthRoute.IpAllowlistBlockedRoute)) {
                BackStackExtensionsKt.navigateTo(this.$backStack, this.$appNavViewModel.getDefaultSignedOutRoute(), new c04[0]);
            }
            return Unit.f27308a;
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$20$14$5$1$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import android.widget.Toast;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.vz3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$14$5$1$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$20$14$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$20$14$5$1$1(AppNavViewModel appNavViewModel, vz3<c04> vz3Var, Context context, nv0<? super AppNavScreenKt$AppNavScreen$20$14$5$1$1> nv0Var) {
        super(2, nv0Var);
        this.$appNavViewModel = appNavViewModel;
        this.$backStack = vz3Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$20$14$5$1$1(this.$appNavViewModel, this.$backStack, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$20$14$5$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.$appNavViewModel.testResetOnboarding();
        BackStackExtensionsKt.navigateTo(this.$backStack, this.$appNavViewModel.getDefaultSignedInRoute(), new c04[0]);
        Toast.makeText(this.$context, "Onboarding reset. Please revoke permissions in Settings to fully reset.", 1).show();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$20$27$1$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.p010ui.styles.StylesViewModel;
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
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$27$1$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$20$27$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ StylesViewModel $stylesViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$20$27$1$1(StylesViewModel stylesViewModel, nv0<? super AppNavScreenKt$AppNavScreen$20$27$1$1> nv0Var) {
        super(2, nv0Var);
        this.$stylesViewModel = stylesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$20$27$1$1(this.$stylesViewModel, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$20$27$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.$stylesViewModel.enterPersonalizationFlow();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$20$28$1$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.styles.StyleCategory;
import com.wispr.p010ui.styles.StylesViewModel;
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
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$1$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$20$28$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ StyleCategory $category;
    final /* synthetic */ StylesViewModel $stylesViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$20$28$1$1(StylesViewModel stylesViewModel, StyleCategory styleCategory, nv0<? super AppNavScreenKt$AppNavScreen$20$28$1$1> nv0Var) {
        super(2, nv0Var);
        this.$stylesViewModel = stylesViewModel;
        this.$category = styleCategory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$20$28$1$1(this.$stylesViewModel, this.$category, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$20$28$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        this.$stylesViewModel.initializeStep(this.$category);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$20$28$2$1.java =====
package com.wispr.flowapp.navigation;

import android.content.Context;
import android.widget.Toast;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.styles.PersonalizationNavAction;
import com.wispr.p010ui.styles.StylesViewModel;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import p000.c04;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sk0;
import p000.sz0;
import p000.vz3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$2$1", m19201f = "AppNavScreen.kt", m19202l = {953}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$20$28$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ Context $context;
    final /* synthetic */ StylesViewModel $stylesViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$20$28$2$1(StylesViewModel stylesViewModel, vz3<c04> vz3Var, Context context, nv0<? super AppNavScreenKt$AppNavScreen$20$28$2$1> nv0Var) {
        super(2, nv0Var);
        this.$stylesViewModel = stylesViewModel;
        this.$backStack = vz3Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$20$28$2$1(this.$stylesViewModel, this.$backStack, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$20$28$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<PersonalizationNavAction> navEvents = this.$stylesViewModel.getNavEvents();
            C18381 c18381 = new C18381(this.$backStack, this.$context);
            this.label = 1;
            if (navEvents.collect(c18381, this) == coroutineSingletons) {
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
    /* renamed from: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$2$1$1 */
    public static final class C18381<T> implements FlowCollector {
        final /* synthetic */ vz3<c04> $backStack;
        final /* synthetic */ Context $context;

        public C18381(vz3<c04> vz3Var, Context context) {
            this.$backStack = vz3Var;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean emit$lambda$0(c04 c04Var) {
            c04Var.getClass();
            return (c04Var instanceof AppRoute.SignedInRoute.PersonalizationStepRoute) || (c04Var instanceof AppRoute.SignedInRoute.StylePersonalizationRoute);
        }

        public final Object emit(PersonalizationNavAction personalizationNavAction, nv0<? super Unit> nv0Var) {
            if (personalizationNavAction instanceof PersonalizationNavAction.GoToStep) {
                vz3<c04> vz3Var = this.$backStack;
                vz3Var.f40862d.add(new AppRoute.SignedInRoute.PersonalizationStepRoute(((PersonalizationNavAction.GoToStep) personalizationNavAction).getStepIndex()));
            } else {
                int i = 0;
                if (personalizationNavAction instanceof PersonalizationNavAction.Finish) {
                    sk0.m19093x(this.$backStack, new C1845a(i));
                } else {
                    if (!(personalizationNavAction instanceof PersonalizationNavAction.StepSaveFailed) && !Intrinsics.m14858c(personalizationNavAction, PersonalizationNavAction.SaveFailed.INSTANCE)) {
                        ra0.m18540d();
                        return null;
                    }
                    Toast.makeText(this.$context, C1966R.string.styles_step_save_failed, 0).show();
                }
            }
            return Unit.f27308a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
            return emit((PersonalizationNavAction) obj, (nv0<? super Unit>) nv0Var);
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$4$1.java =====
package com.wispr.flowapp.navigation;

import android.app.Activity;
import android.view.Window;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.cu2;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$4$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ boolean $darkSystemBarIcons;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$4$1(Activity activity, boolean z, nv0<? super AppNavScreenKt$AppNavScreen$4$1> nv0Var) {
        super(2, nv0Var);
        this.$activity = activity;
        this.$darkSystemBarIcons = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$4$1(this.$activity, this.$darkSystemBarIcons, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$4$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Window window;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        Activity activity = this.$activity;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.f27308a;
        }
        cu2 cu2Var = new cu2(window.getDecorView(), window);
        boolean z = this.$darkSystemBarIcons;
        cu2Var.m8943C(z);
        cu2Var.m8942B(z);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$5$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import p000.c04;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sk0;
import p000.sz0;
import p000.vz3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$5$1", m19201f = "AppNavScreen.kt", m19202l = {171}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ vz3<c04> $backStack;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$5$1(AppNavViewModel appNavViewModel, vz3<c04> vz3Var, nv0<? super AppNavScreenKt$AppNavScreen$5$1> nv0Var) {
        super(2, nv0Var);
        this.$appNavViewModel = appNavViewModel;
        this.$backStack = vz3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$5$1(this.$appNavViewModel, this.$backStack, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$5$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            StateFlow<Boolean> monetizationEnabledFlow = this.$appNavViewModel.getMonetizationEnabledFlow();
            C18391 c18391 = new C18391(this.$backStack);
            this.label = 1;
            if (monetizationEnabledFlow.collect(c18391, this) == coroutineSingletons) {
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
    /* renamed from: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$5$1$1 */
    public static final class C18391<T> implements FlowCollector {
        final /* synthetic */ vz3<c04> $backStack;

        public C18391(vz3<c04> vz3Var) {
            this.$backStack = vz3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean emit$lambda$0(c04 c04Var) {
            c04Var.getClass();
            return c04Var instanceof AppRoute.SignedInRoute.PlanRoute;
        }

        public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
            if (!z) {
                sk0.m19093x(this.$backStack, new C1845a(1));
            }
            return Unit.f27308a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
            return emit(((Boolean) obj).booleanValue(), (nv0<? super Unit>) nv0Var);
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$6$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.flowbar.GhostKind;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$6$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ zt5 $ghostKind$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$6$1(AppNavViewModel appNavViewModel, zt5 zt5Var, nv0<? super AppNavScreenKt$AppNavScreen$6$1> nv0Var) {
        super(2, nv0Var);
        this.$appNavViewModel = appNavViewModel;
        this.$ghostKind$delegate = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$6$1(this.$appNavViewModel, this.$ghostKind$delegate, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$6$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GhostKind AppNavScreen$lambda$22;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        AppNavScreen$lambda$22 = AppNavScreenKt.AppNavScreen$lambda$22(this.$ghostKind$delegate);
        if (AppNavScreen$lambda$22 != GhostKind.None) {
            this.$appNavViewModel.checkInAppUpdateForGhost();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$7$1.java =====
package com.wispr.flowapp.navigation;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.xk3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$7$1", m19201f = "AppNavScreen.kt", m19202l = {209}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ xk3 $inAppUpdateLauncher;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$7$1(AppNavViewModel appNavViewModel, xk3 xk3Var, nv0<? super AppNavScreenKt$AppNavScreen$7$1> nv0Var) {
        super(2, nv0Var);
        this.$appNavViewModel = appNavViewModel;
        this.$inAppUpdateLauncher = xk3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$7$1(this.$appNavViewModel, this.$inAppUpdateLauncher, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$7$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            Flow<Unit> ghostUpdateActionEvent = this.$appNavViewModel.getGhostUpdateActionEvent();
            final AppNavViewModel appNavViewModel = this.$appNavViewModel;
            final xk3 xk3Var = this.$inAppUpdateLauncher;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$7$1.1
                public final Object emit(Unit unit, nv0<? super Unit> nv0Var) {
                    AppNavViewModel.this.startInAppUpdate(xk3Var);
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Unit) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (ghostUpdateActionEvent.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$8$1.java =====
package com.wispr.flowapp.navigation;

import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.ec3;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$8$1", m19201f = "AppNavScreen.kt", m19202l = {215}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ AppNavViewModel $appNavViewModel;
    final /* synthetic */ ec3 $lifecycleOwner;
    final /* synthetic */ boolean $updateDownloaded;
    int label;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$8$1$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$8$1$1 */
    public static final class C18411 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        final /* synthetic */ AppNavViewModel $appNavViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18411(AppNavViewModel appNavViewModel, nv0<? super C18411> nv0Var) {
            super(2, nv0Var);
            this.$appNavViewModel = appNavViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C18411(this.$appNavViewModel, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C18411) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label != 0) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            this.$appNavViewModel.completeInAppUpdateIfReady();
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$8$1(boolean z, ec3 ec3Var, AppNavViewModel appNavViewModel, nv0<? super AppNavScreenKt$AppNavScreen$8$1> nv0Var) {
        super(2, nv0Var);
        this.$updateDownloaded = z;
        this.$lifecycleOwner = ec3Var;
        this.$appNavViewModel = appNavViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$8$1(this.$updateDownloaded, this.$lifecycleOwner, this.$appNavViewModel, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$8$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!this.$updateDownloaded) {
                return Unit.f27308a;
            }
            ec3 ec3Var = this.$lifecycleOwner;
            Lifecycle.State state = Lifecycle.State.f5618w;
            C18411 c18411 = new C18411(this.$appNavViewModel, null);
            this.label = 1;
            if (AbstractC0517u.m1680a(ec3Var, state, c18411, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt$AppNavScreen$9$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.c04;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.vz3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$9$1", m19201f = "AppNavScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavScreenKt$AppNavScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ vz3<c04> $backStack;
    final /* synthetic */ uy3 $isOnAuthRoute$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavScreenKt$AppNavScreen$9$1(vz3<c04> vz3Var, uy3 uy3Var, nv0<? super AppNavScreenKt$AppNavScreen$9$1> nv0Var) {
        super(2, nv0Var);
        this.$backStack = vz3Var;
        this.$isOnAuthRoute$delegate = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavScreenKt$AppNavScreen$9$1(this.$backStack, this.$isOnAuthRoute$delegate, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavScreenKt$AppNavScreen$9$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        c04 c04Var = (c04) CollectionsKt.m14765V(this.$backStack);
        AppNavScreenKt.AppNavScreen$lambda$15(this.$isOnAuthRoute$delegate, (!(c04Var instanceof AppRoute.AuthRoute) || (c04Var instanceof AppRoute.AuthRoute.VerificationRoute) || (c04Var instanceof AppRoute.AuthRoute.AuthRecoveryRoute)) ? false : true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavScreenKt.java =====
package com.wispr.flowapp.navigation;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.animation.AbstractC0067i;
import androidx.compose.animation.C0065g;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.AbstractC0498a;
import androidx.navigation3.p003ui.AbstractC0525a;
import com.wispr.data.flowbar.AccessibilityHealthState;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.flowapp.activity.AccessibilitySettingsPipActivity;
import com.wispr.flowapp.extensions.StringExtensionsKt;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.flowapp.service.FlowService;
import com.wispr.flowapp.update.InAppUpdateState;
import com.wispr.flowapp.update.UpdateGateDecision;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.account.AccountScreenKt;
import com.wispr.p010ui.auth.AuthEmailOtpScreenKt;
import com.wispr.p010ui.auth.AuthEmailScreenKt;
import com.wispr.p010ui.auth.AuthEmailSignInScreenKt;
import com.wispr.p010ui.auth.AuthEmailSignUpScreenKt;
import com.wispr.p010ui.auth.AuthEmailVerificationScreenKt;
import com.wispr.p010ui.auth.AuthExistingProviderScreenKt;
import com.wispr.p010ui.auth.AuthForgotPasswordScreenKt;
import com.wispr.p010ui.auth.AuthScreenKt;
import com.wispr.p010ui.auth.AuthSsoScreenKt;
import com.wispr.p010ui.dashboard.DashboardScreenKt;
import com.wispr.p010ui.educatewhatisflow.EducateWhatIsFlowScreenKt;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.feedbackreport.FeedbackReportScreenKt;
import com.wispr.p010ui.feedbackreport.FeedbackReportTab;
import com.wispr.p010ui.legal.AccessibilityLegalScreenKt;
import com.wispr.p010ui.legal.AccessibilityPermissionScreenKt;
import com.wispr.p010ui.linkedin.LinkedInConnectScreenKt;
import com.wispr.p010ui.linkedin.LinkedInOutcomeHostKt;
import com.wispr.p010ui.onboarding.OnboardingScreenKt;
import com.wispr.p010ui.payment.internaltools.BillingPlanOverrideInternalScreenKt;
import com.wispr.p010ui.payment.internaltools.WeeklyLimitOverrideInternalScreenKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.plan.PlanScreenKt;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import com.wispr.p010ui.reporttranscription.ReportTranscriptionScreenKt;
import com.wispr.p010ui.settings.BubbleOpacityScreenKt;
import com.wispr.p010ui.settings.BubbleSizeScreenKt;
import com.wispr.p010ui.settings.LanguagesScreenKt;
import com.wispr.p010ui.settings.SettingsScreenKt;
import com.wispr.p010ui.styles.PersonalizationStepScreenKt;
import com.wispr.p010ui.styles.StylePersonalizationScreenKt;
import com.wispr.p010ui.styles.StylesViewModel;
import com.wispr.p010ui.support.SupportSubmissionOutcomeHostKt;
import com.wispr.p010ui.valueprop.ValuePropScreenKt;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import p000.C0015ae;
import p000.C0629b0;
import p000.C0673c8;
import p000.C2285en;
import p000.C2303f4;
import p000.C2373fn;
import p000.C2392g4;
import p000.C2411gn;
import p000.C2448hn;
import p000.C2484in;
import p000.C3186j6;
import p000.C3203jn;
import p000.C3226k8;
import p000.C3241kn;
import p000.C3403ln;
import p000.C3421m4;
import p000.C3440mn;
import p000.C3479nn;
import p000.C3517on;
import p000.C3563pn;
import p000.C3600qn;
import p000.C3646rn;
import p000.C3665s4;
import p000.C3684sn;
import p000.C3724tn;
import p000.C3745u6;
import p000.C3762un;
import p000.C3801vn;
import p000.C3838wn;
import p000.C3875xn;
import p000.C3889y;
import p000.C3914yn;
import p000.InterfaceC2442hh;
import p000.InterfaceC3808vu;
import p000.ae1;
import p000.be1;
import p000.c04;
import p000.db0;
import p000.ec3;
import p000.ec4;
import p000.en0;
import p000.f35;
import p000.g35;
import p000.gp0;
import p000.i13;
import p000.ih3;
import p000.lm1;
import p000.ls2;
import p000.ma4;
import p000.oh3;
import p000.qc4;
import p000.sk0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.uy3;
import p000.vy4;
import p000.vz3;
import p000.xk3;
import p000.xo0;
import p000.xp5;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ai\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0003*\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u001d²\u0006\u000e\u0010\u0013\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppNavViewModel;", "appNavViewModel", "Lkotlin/Function0;", "", "onOnboardingStarted", "onOpenAccessibilitySettingsWithPip", "onStartBatteryMonitor", "onStopBatteryMonitor", "Lkotlin/Function1;", "", "onEnableFlowBubbleClicked", "AppNavScreen", "(Lcom/wispr/flowapp/navigation/AppNavViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "Landroid/content/Context;", "startGhostGuide", "(Landroid/content/Context;)V", "", "SERVICE_START_WAIT_MS", "J", "shouldOpenDashboardDrawer", "hasAgreedToAccessibilityLegal", "isOnAuthRoute", "wasBackgroundedOnAuth", "Lcom/wispr/flowapp/update/InAppUpdateState;", "inAppUpdateState", "Lcom/wispr/data/flowbar/GhostKind;", "ghostKind", "Lcom/wispr/data/styles/WritingStyle;", "pendingSelection", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppNavScreenKt {
    private static final long SERVICE_START_WAIT_MS = 1500;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0b07  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37, types: [com.wispr.ui.linkedin.LinkedInOutcomeViewModel, com.wispr.ui.support.SupportSubmissionOutcomeViewModel] */
    /* JADX WARN: Type inference failed for: r9v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AppNavScreen(AppNavViewModel appNavViewModel, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function1<? super Boolean, Unit> function1, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function05;
        int i4;
        Function0<Unit> function06;
        int i5;
        Function0<Unit> function07;
        int i6;
        int i7;
        Function0<Unit> function08;
        gp0 gp0Var;
        int i8;
        Function0<Unit> function09;
        t05 m11860u;
        Function0<Unit> function010;
        Function0<Unit> function011;
        Function1 function12;
        int i9;
        Object obj;
        Function1 function13;
        uy3 uy3Var;
        uy3 uy3Var2;
        Function0 function012;
        Object appNavScreenKt$AppNavScreen$11$1;
        boolean z;
        uy3 uy3Var3;
        Function1 function14;
        uy3 uy3Var4;
        CoroutineScope coroutineScope;
        Unit unit;
        int i10;
        int i11;
        uy3 uy3Var5;
        uy3 uy3Var6;
        Context context;
        vz3 vz3Var;
        uy3 uy3Var7;
        vz3 vz3Var2;
        Object obj2;
        uy3 uy3Var8;
        Context context2;
        vz3 vz3Var3;
        uy3 uy3Var9;
        ?? r9;
        AppNavViewModel appNavViewModel2 = appNavViewModel;
        appNavViewModel2.getClass();
        function0.getClass();
        function1.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1937493046);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var2.m11832f(appNavViewModel2) : gp0Var2.m11836h(appNavViewModel2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function05 = function02;
            i3 |= gp0Var2.m11836h(function05) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function06 = function03;
                i3 |= gp0Var2.m11836h(function06) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function07 = function04;
                    i3 |= gp0Var2.m11836h(function07) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                    i6 = i3;
                    i7 = i6 & 9363;
                    int i13 = 0;
                    if (gp0Var2.m11817V(i6 & 1, i7 == 9362)) {
                        function08 = function0;
                        gp0Var = gp0Var2;
                        i8 = 0;
                        gp0Var.m11820Y();
                        function09 = function05;
                    } else {
                        tf6 tf6Var = xo0.f42596a;
                        if (i12 != 0) {
                            Object m11815Q = gp0Var2.m11815Q();
                            if (m11815Q == tf6Var) {
                                m11815Q = new C3745u6(27);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            function010 = (Function0) m11815Q;
                        } else {
                            function010 = function05;
                        }
                        int i14 = 28;
                        if (i4 != 0) {
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11815Q2 == tf6Var) {
                                m11815Q2 = new C3745u6(i14);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            function011 = (Function0) m11815Q2;
                        } else {
                            function011 = function06;
                        }
                        if (i5 != 0) {
                            Object m11815Q3 = gp0Var2.m11815Q();
                            if (m11815Q3 == tf6Var) {
                                m11815Q3 = new C3745u6(29);
                                gp0Var2.m11851o0(m11815Q3);
                            }
                            function07 = (Function0) m11815Q3;
                        }
                        Activity activity = (Activity) gp0Var2.m11840j(ih3.f21578a);
                        if (activity == null) {
                            gp0Var2.m11831e0(210545617);
                        } else {
                            gp0Var2.m11831e0(2085001776);
                            ContextExtensionKt.LockPortraitOrientationUntilDisposed(activity, gp0Var2, 0);
                        }
                        gp0Var2.m11854q(false);
                        uy3 m1665b = AbstractC0498a.m1665b(appNavViewModel2.getAuthStatusStateFlow(), gp0Var2, 0);
                        uy3 m1665b2 = AbstractC0498a.m1665b(appNavViewModel2.isResolvingAuthDeepLink(), gp0Var2, 0);
                        uy3 m1665b3 = AbstractC0498a.m1665b(appNavViewModel2.getPendingDeepLinkBackStack(), gp0Var2, 0);
                        uy3 m1665b4 = AbstractC0498a.m1665b(appNavViewModel2.getIpBlockStateFlow(), gp0Var2, 0);
                        Context context3 = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                        ec3 ec3Var = (ec3) gp0Var2.m11840j(oh3.f33445a);
                        Function0<Unit> function013 = function010;
                        vz3 m16428s = ma4.m16428s(new c04[]{AppRoute.SplashRoute.INSTANCE}, gp0Var2);
                        boolean z2 = !(CollectionsKt.m14765V(m16428s) instanceof AppRoute.AuthRoute.ValuePropRoute);
                        Function0<Unit> function014 = function011;
                        Boolean valueOf = Boolean.valueOf(z2);
                        boolean m11836h = gp0Var2.m11836h(activity) | gp0Var2.m11834g(z2);
                        Function0<Unit> function015 = function07;
                        Object m11815Q4 = gp0Var2.m11815Q();
                        if (m11836h || m11815Q4 == tf6Var) {
                            m11815Q4 = new AppNavScreenKt$AppNavScreen$4$1(activity, z2, null);
                            gp0Var2.m11851o0(m11815Q4);
                        }
                        tj1.m19492f(activity, valueOf, (Function2) m11815Q4, gp0Var2);
                        Object m11815Q5 = gp0Var2.m11815Q();
                        if (m11815Q5 == tf6Var) {
                            m11815Q5 = AbstractC0302h.m985g(Boolean.FALSE);
                            gp0Var2.m11851o0(m11815Q5);
                        }
                        uy3 uy3Var10 = (uy3) m11815Q5;
                        int i15 = i6 & 14;
                        boolean m11836h2 = (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(m16428s);
                        Object m11815Q6 = gp0Var2.m11815Q();
                        Object obj3 = m11815Q6;
                        if (m11836h2 || m11815Q6 == tf6Var) {
                            C3801vn c3801vn = new C3801vn(i13);
                            c3801vn.f40511e = appNavViewModel2;
                            c3801vn.f40512i = m16428s;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3801vn);
                            obj3 = c3801vn;
                        }
                        Function1 function15 = (Function1) obj3;
                        boolean m11836h3 = (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(m16428s);
                        Object m11815Q7 = gp0Var2.m11815Q();
                        Object obj4 = m11815Q7;
                        if (m11836h3 || m11815Q7 == tf6Var) {
                            C3801vn c3801vn2 = new C3801vn(1);
                            c3801vn2.f40511e = appNavViewModel2;
                            c3801vn2.f40512i = m16428s;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3801vn2);
                            obj4 = c3801vn2;
                        }
                        Function1 function16 = (Function1) obj4;
                        Unit unit2 = Unit.f27308a;
                        boolean m11836h4 = (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(m16428s);
                        Object m11815Q8 = gp0Var2.m11815Q();
                        if (m11836h4 || m11815Q8 == tf6Var) {
                            function12 = function15;
                            m11815Q8 = new AppNavScreenKt$AppNavScreen$5$1(appNavViewModel2, m16428s, null);
                            gp0Var2.m11851o0(m11815Q8);
                        } else {
                            function12 = function15;
                        }
                        tj1.m19490d(gp0Var2, unit2, (Function2) m11815Q8);
                        Object m11815Q9 = gp0Var2.m11815Q();
                        if (m11815Q9 == tf6Var) {
                            m11815Q9 = AbstractC0302h.m985g(Boolean.FALSE);
                            gp0Var2.m11851o0(m11815Q9);
                        }
                        uy3 uy3Var11 = (uy3) m11815Q9;
                        Object m11815Q10 = gp0Var2.m11815Q();
                        if (m11815Q10 == tf6Var) {
                            m11815Q10 = AbstractC0302h.m985g(Boolean.FALSE);
                            gp0Var2.m11851o0(m11815Q10);
                        }
                        uy3 uy3Var12 = (uy3) m11815Q10;
                        Object m11815Q11 = gp0Var2.m11815Q();
                        if (m11815Q11 == tf6Var) {
                            m11815Q11 = tj1.m19495i(EmptyCoroutineContext.f27357d, gp0Var2);
                            gp0Var2.m11851o0(m11815Q11);
                        }
                        CoroutineScope coroutineScope2 = (CoroutineScope) m11815Q11;
                        Object m11815Q12 = gp0Var2.m11815Q();
                        if (m11815Q12 == tf6Var) {
                            m11815Q12 = AbstractC0302h.m985g(Boolean.FALSE);
                            gp0Var2.m11851o0(m11815Q12);
                        }
                        uy3 uy3Var13 = (uy3) m11815Q12;
                        C3226k8 c3226k8 = new C3226k8(false);
                        Object m11815Q13 = gp0Var2.m11815Q();
                        if (m11815Q13 == tf6Var) {
                            m11815Q13 = new C3421m4(25);
                            gp0Var2.m11851o0(m11815Q13);
                        }
                        vy4.m20327y(c3226k8, (Function1) m11815Q13, gp0Var2, 48);
                        C3226k8 c3226k82 = new C3226k8(4);
                        boolean z3 = i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2));
                        Object m11815Q14 = gp0Var2.m11815Q();
                        if (z3 || m11815Q14 == tf6Var) {
                            i9 = 0;
                            C3838wn c3838wn = new C3838wn(i9);
                            c3838wn.f41586e = appNavViewModel2;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3838wn);
                            obj = c3838wn;
                        } else {
                            i9 = 0;
                            obj = m11815Q14;
                        }
                        xk3 m20327y = vy4.m20327y(c3226k82, (Function1) obj, gp0Var2, i9);
                        uy3 m1665b5 = AbstractC0498a.m1665b(appNavViewModel2.getInAppUpdateState(), gp0Var2, i9);
                        uy3 m1665b6 = AbstractC0498a.m1665b(AccessibilityHealthState.INSTANCE.getSurfacedGhostKind(), gp0Var2, i9);
                        boolean m11832f = gp0Var2.m11832f(AppNavScreen$lambda$21(m1665b5)) | gp0Var2.m11828d(AppNavScreen$lambda$22(m1665b6).ordinal());
                        Object m11815Q15 = gp0Var2.m11815Q();
                        if (m11832f || m11815Q15 == tf6Var) {
                            function13 = function16;
                            uy3Var = m1665b2;
                            uy3Var2 = m1665b4;
                            m11815Q15 = Boolean.valueOf(UpdateGateDecision.INSTANCE.offersCard(appNavViewModel2.ghostUpdateArm(), AppNavScreen$lambda$22(m1665b6) != GhostKind.None, AppNavScreen$lambda$21(m1665b5)));
                            gp0Var2.m11851o0(m11815Q15);
                        } else {
                            uy3Var = m1665b2;
                            function13 = function16;
                            uy3Var2 = m1665b4;
                        }
                        boolean booleanValue = ((Boolean) m11815Q15).booleanValue();
                        boolean m11832f2 = gp0Var2.m11832f(m20327y);
                        Object m11815Q16 = gp0Var2.m11815Q();
                        int i16 = 9;
                        Object obj5 = m11815Q16;
                        if (m11832f2 || m11815Q16 == tf6Var) {
                            C2392g4 c2392g4 = new C2392g4(i16);
                            c2392g4.f18749e = appNavViewModel2;
                            c2392g4.f18750i = m20327y;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c2392g4);
                            obj5 = c2392g4;
                        }
                        Function0 function016 = (Function0) obj5;
                        GhostKind AppNavScreen$lambda$22 = AppNavScreen$lambda$22(m1665b6);
                        boolean m11832f3 = gp0Var2.m11832f(m1665b6) | (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2)));
                        Object m11815Q17 = gp0Var2.m11815Q();
                        if (m11832f3 || m11815Q17 == tf6Var) {
                            function012 = function016;
                            m11815Q17 = new AppNavScreenKt$AppNavScreen$6$1(appNavViewModel2, m1665b6, null);
                            gp0Var2.m11851o0(m11815Q17);
                        } else {
                            function012 = function016;
                        }
                        tj1.m19490d(gp0Var2, AppNavScreen$lambda$22, (Function2) m11815Q17);
                        boolean m11836h5 = (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(m20327y);
                        Object m11815Q18 = gp0Var2.m11815Q();
                        if (m11836h5 || m11815Q18 == tf6Var) {
                            m11815Q18 = new AppNavScreenKt$AppNavScreen$7$1(appNavViewModel2, m20327y, null);
                            gp0Var2.m11851o0(m11815Q18);
                        }
                        tj1.m19490d(gp0Var2, m20327y, (Function2) m11815Q18);
                        boolean z4 = AppNavScreen$lambda$21(m1665b5) instanceof InAppUpdateState.Downloaded;
                        Boolean valueOf2 = Boolean.valueOf(z4);
                        boolean m11834g = gp0Var2.m11834g(z4) | gp0Var2.m11836h(ec3Var) | (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2)));
                        Object m11815Q19 = gp0Var2.m11815Q();
                        if (m11834g || m11815Q19 == tf6Var) {
                            m11815Q19 = new AppNavScreenKt$AppNavScreen$8$1(z4, ec3Var, appNavViewModel2, null);
                            gp0Var2.m11851o0(m11815Q19);
                        }
                        tj1.m19490d(gp0Var2, valueOf2, (Function2) m11815Q19);
                        List m14783n0 = CollectionsKt.m14783n0(m16428s);
                        boolean m11836h6 = gp0Var2.m11836h(m16428s);
                        Object m11815Q20 = gp0Var2.m11815Q();
                        if (m11836h6 || m11815Q20 == tf6Var) {
                            m11815Q20 = new AppNavScreenKt$AppNavScreen$9$1(m16428s, uy3Var12, null);
                            gp0Var2.m11851o0(m11815Q20);
                        }
                        tj1.m19490d(gp0Var2, m14783n0, (Function2) m11815Q20);
                        boolean m11836h7 = gp0Var2.m11836h(m16428s) | gp0Var2.m11836h(context3) | (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11832f(m1665b) | gp0Var2.m11836h(ec3Var);
                        Object m11815Q21 = gp0Var2.m11815Q();
                        Object obj6 = m11815Q21;
                        if (m11836h7 || m11815Q21 == tf6Var) {
                            C3875xn c3875xn = new C3875xn(0);
                            c3875xn.f42568w = ec3Var;
                            c3875xn.f42561A = m16428s;
                            c3875xn.f42562B = context3;
                            c3875xn.f42563L = appNavViewModel2;
                            c3875xn.f42565e = m1665b;
                            c3875xn.f42566i = uy3Var12;
                            c3875xn.f42567v = uy3Var13;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c3875xn);
                            obj6 = c3875xn;
                        }
                        tj1.m19488b(ec3Var, (Function1) obj6, gp0Var2);
                        Object[] objArr = {m1665b.getValue(), uy3Var.getValue(), uy3Var2.getValue(), CollectionsKt.m14783n0(m16428s)};
                        uy3 uy3Var14 = uy3Var2;
                        uy3 uy3Var15 = uy3Var;
                        boolean m11836h8 = gp0Var2.m11836h(m16428s) | (i15 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11832f(uy3Var14) | gp0Var2.m11832f(m1665b) | gp0Var2.m11832f(uy3Var15) | gp0Var2.m11836h(context3);
                        Object m11815Q22 = gp0Var2.m11815Q();
                        if (m11836h8 || m11815Q22 == tf6Var) {
                            z = booleanValue;
                            function09 = function013;
                            uy3Var3 = uy3Var10;
                            function14 = function12;
                            uy3Var4 = uy3Var11;
                            coroutineScope = coroutineScope2;
                            unit = unit2;
                            i10 = 28;
                            i11 = i15;
                            uy3Var5 = m1665b3;
                            appNavScreenKt$AppNavScreen$11$1 = new AppNavScreenKt$AppNavScreen$11$1(m16428s, appNavViewModel2, uy3Var14, m1665b, uy3Var15, context3, null);
                            uy3Var6 = uy3Var14;
                            context = context3;
                            vz3Var = m16428s;
                            uy3Var7 = m1665b;
                            gp0Var2.m11851o0(appNavScreenKt$AppNavScreen$11$1);
                        } else {
                            vz3Var = m16428s;
                            uy3Var7 = m1665b;
                            appNavScreenKt$AppNavScreen$11$1 = m11815Q22;
                            z = booleanValue;
                            function09 = function013;
                            uy3Var3 = uy3Var10;
                            function14 = function12;
                            uy3Var4 = uy3Var11;
                            coroutineScope = coroutineScope2;
                            unit = unit2;
                            i10 = 28;
                            i11 = i15;
                            uy3Var6 = uy3Var14;
                            context = context3;
                            uy3Var5 = m1665b3;
                        }
                        tj1.m19493g(objArr, (Function2) appNavScreenKt$AppNavScreen$11$1, gp0Var2);
                        Boolean valueOf3 = Boolean.valueOf(uy3Var7.getValue() instanceof InterfaceC3808vu.a);
                        boolean m11832f4 = gp0Var2.m11832f(uy3Var7) | gp0Var2.m11836h(context);
                        Object m11815Q23 = gp0Var2.m11815Q();
                        if (m11832f4 || m11815Q23 == tf6Var) {
                            m11815Q23 = new AppNavScreenKt$AppNavScreen$12$1(uy3Var7, context, null);
                            gp0Var2.m11851o0(m11815Q23);
                        }
                        tj1.m19490d(gp0Var2, valueOf3, (Function2) m11815Q23);
                        Boolean valueOf4 = Boolean.valueOf(uy3Var7.getValue() instanceof InterfaceC3808vu.a);
                        Function1 function17 = function13;
                        boolean m11832f5 = gp0Var2.m11832f(uy3Var7) | (i11 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(context) | gp0Var2.m11832f(function17);
                        Object m11815Q24 = gp0Var2.m11815Q();
                        if (m11832f5 || m11815Q24 == tf6Var) {
                            AppNavScreenKt$AppNavScreen$13$1 appNavScreenKt$AppNavScreen$13$1 = new AppNavScreenKt$AppNavScreen$13$1(uy3Var7, appNavViewModel2, context, function17, null);
                            gp0Var2.m11851o0(appNavScreenKt$AppNavScreen$13$1);
                            m11815Q24 = appNavScreenKt$AppNavScreen$13$1;
                        }
                        tj1.m19490d(gp0Var2, valueOf4, (Function2) m11815Q24);
                        Object value = uy3Var5.getValue();
                        Object value2 = uy3Var7.getValue();
                        boolean m11832f6 = gp0Var2.m11832f(uy3Var5) | (i11 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11832f(uy3Var7) | gp0Var2.m11836h(vz3Var) | gp0Var2.m11836h(context);
                        Object m11815Q25 = gp0Var2.m11815Q();
                        if (m11832f6 || m11815Q25 == tf6Var) {
                            vz3Var2 = vz3Var;
                            Context context4 = context;
                            uy3 uy3Var16 = uy3Var7;
                            uy3 uy3Var17 = uy3Var5;
                            obj2 = value2;
                            AppNavScreenKt$AppNavScreen$14$1 appNavScreenKt$AppNavScreen$14$1 = new AppNavScreenKt$AppNavScreen$14$1(uy3Var17, appNavViewModel2, uy3Var16, vz3Var2, context4, null);
                            uy3Var8 = uy3Var17;
                            uy3Var7 = uy3Var16;
                            context = context4;
                            gp0Var2.m11851o0(appNavScreenKt$AppNavScreen$14$1);
                            m11815Q25 = appNavScreenKt$AppNavScreen$14$1;
                        } else {
                            vz3Var2 = vz3Var;
                            uy3Var8 = uy3Var5;
                            obj2 = value2;
                        }
                        tj1.m19492f(value, obj2, (Function2) m11815Q25, gp0Var2);
                        boolean m11836h9 = (i11 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11836h(context);
                        Object m11815Q26 = gp0Var2.m11815Q();
                        if (m11836h9 || m11815Q26 == tf6Var) {
                            m11815Q26 = new AppNavScreenKt$AppNavScreen$15$1(appNavViewModel2, context, null);
                            gp0Var2.m11851o0(m11815Q26);
                        }
                        tj1.m19490d(gp0Var2, unit, (Function2) m11815Q26);
                        Object value3 = uy3Var7.getValue();
                        boolean m11836h10 = gp0Var2.m11836h(vz3Var2) | gp0Var2.m11832f(uy3Var7) | (i11 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2))) | gp0Var2.m11832f(uy3Var6);
                        Object m11815Q27 = gp0Var2.m11815Q();
                        if (m11836h10 || m11815Q27 == tf6Var) {
                            context2 = context;
                            uy3 uy3Var18 = uy3Var7;
                            vz3Var3 = vz3Var2;
                            uy3Var9 = uy3Var6;
                            AppNavScreenKt$AppNavScreen$16$1 appNavScreenKt$AppNavScreen$16$1 = new AppNavScreenKt$AppNavScreen$16$1(vz3Var3, uy3Var18, appNavViewModel2, uy3Var9, null);
                            appNavViewModel2 = appNavViewModel2;
                            gp0Var2.m11851o0(appNavScreenKt$AppNavScreen$16$1);
                            m11815Q27 = appNavScreenKt$AppNavScreen$16$1;
                        } else {
                            context2 = context;
                            vz3Var3 = vz3Var2;
                            uy3Var9 = uy3Var6;
                        }
                        tj1.m19490d(gp0Var2, value3, (Function2) m11815Q27);
                        Object value4 = uy3Var9.getValue();
                        int i17 = 8;
                        boolean m11836h11 = gp0Var2.m11836h(vz3Var3) | gp0Var2.m11832f(uy3Var9) | (i11 == 4 || ((i6 & 8) != 0 && gp0Var2.m11836h(appNavViewModel2)));
                        Object m11815Q28 = gp0Var2.m11815Q();
                        if (m11836h11 || m11815Q28 == tf6Var) {
                            r9 = 0;
                            m11815Q28 = new AppNavScreenKt$AppNavScreen$17$1(vz3Var3, uy3Var9, appNavViewModel2, null);
                            gp0Var2.m11851o0(m11815Q28);
                        } else {
                            r9 = 0;
                        }
                        tj1.m19490d(gp0Var2, value4, (Function2) m11815Q28);
                        SupportSubmissionOutcomeHostKt.SupportSubmissionOutcomeHost(r9, gp0Var2, 0, 1);
                        LinkedInOutcomeHostKt.LinkedInOutcomeHost(r9, gp0Var2, 0, 1);
                        boolean m11836h12 = gp0Var2.m11836h(vz3Var3);
                        Object m11815Q29 = gp0Var2.m11815Q();
                        Object obj7 = m11815Q29;
                        if (m11836h12 || m11815Q29 == tf6Var) {
                            C2373fn c2373fn = new C2373fn(i10);
                            c2373fn.f18250e = vz3Var3;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(c2373fn);
                            obj7 = c2373fn;
                        }
                        Function0 function017 = (Function0) obj7;
                        Object m11815Q30 = gp0Var2.m11815Q();
                        int i18 = 24;
                        if (m11815Q30 == tf6Var) {
                            m11815Q30 = new C3421m4(i18);
                            gp0Var2.m11851o0(m11815Q30);
                        }
                        Function1 function18 = (Function1) m11815Q30;
                        gp0Var2.m11831e0(2085769857);
                        lm1 lm1Var = new lm1(new Function1() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$$inlined$entryProvider$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(c04 c04Var) {
                                throw new IllegalStateException(db0.m9158h(c04Var, "Unknown screen "));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj8) {
                                return invoke((c04) obj8);
                            }
                        });
                        C3440mn c3440mn = new C3440mn(0);
                        c3440mn.f31389i = appNavViewModel2;
                        c3440mn.f31388e = vz3Var3;
                        VarHandle.storeStoreFence();
                        C0303a m12497E = i13.m12497E(-1760433634, c3440mn, gp0Var2);
                        AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1 appNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1 = new Function1<AppRoute.AuthRoute.ValuePropRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.ValuePropRoute valuePropRoute) {
                                return valuePropRoute.toString();
                            }
                        };
                        Map m14835c = C3248c.m14835c();
                        g35 g35Var = f35.f17688a;
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.ValuePropRoute.class), appNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$1, m14835c, m12497E);
                        C3479nn c3479nn = new C3479nn(0);
                        c3479nn.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.EducateWhatIsFlowRoute.class), new Function1<AppRoute.AuthRoute.EducateWhatIsFlowRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.EducateWhatIsFlowRoute educateWhatIsFlowRoute) {
                                return educateWhatIsFlowRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(878807188, c3479nn, gp0Var2));
                        ComposableSingletons$AppNavScreenKt composableSingletons$AppNavScreenKt = ComposableSingletons$AppNavScreenKt.INSTANCE;
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SplashRoute.class), new Function1<AppRoute.SplashRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SplashRoute splashRoute) {
                                return splashRoute.toString();
                            }
                        }, C3248c.m14835c(), composableSingletons$AppNavScreenKt.getLambda$1580318319$app());
                        C3479nn c3479nn2 = new C3479nn(1);
                        c3479nn2.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.SignUpRoute.class), new Function1<AppRoute.AuthRoute.SignUpRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.SignUpRoute signUpRoute) {
                                return signUpRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1599366753, c3479nn2, gp0Var2));
                        C3479nn c3479nn3 = new C3479nn(2);
                        c3479nn3.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.SsoRoute.class), new Function1<AppRoute.AuthRoute.SsoRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.SsoRoute ssoRoute) {
                                return ssoRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(192846783, c3479nn3, gp0Var2));
                        C3479nn c3479nn4 = new C3479nn(3);
                        c3479nn4.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.EmailRoute.class), new Function1<AppRoute.AuthRoute.EmailRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.EmailRoute emailRoute) {
                                return emailRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1875288469, c3479nn4, gp0Var2));
                        C3479nn c3479nn5 = new C3479nn(4);
                        c3479nn5.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.EmailSignInRoute.class), new Function1<AppRoute.AuthRoute.EmailSignInRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.EmailSignInRoute emailSignInRoute) {
                                return emailSignInRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(901515628, c3479nn5, gp0Var2));
                        C3479nn c3479nn6 = new C3479nn(5);
                        c3479nn6.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.EmailSignUpRoute.class), new Function1<AppRoute.AuthRoute.EmailSignUpRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.EmailSignUpRoute emailSignUpRoute) {
                                return emailSignUpRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1697503039, c3479nn6, gp0Var2));
                        C3479nn c3479nn7 = new C3479nn(6);
                        c3479nn7.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute.class), new Function1<AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute emailVerificationRoute) {
                                return emailVerificationRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(1838371907, c3479nn7, gp0Var2));
                        C3479nn c3479nn8 = new C3479nn(7);
                        c3479nn8.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute.class), new Function1<AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute emailOtpRoute) {
                                return emailOtpRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1957203632, c3479nn8, gp0Var2));
                        C3479nn c3479nn9 = new C3479nn(i17);
                        c3479nn9.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute.class), new Function1<AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute forgotPasswordRoute) {
                                return forgotPasswordRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(1644510167, c3479nn9, gp0Var2));
                        C3440mn c3440mn2 = new C3440mn(1);
                        c3440mn2.f31388e = vz3Var3;
                        c3440mn2.f31389i = appNavViewModel2;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.ExistingProviderRoute.class), new Function1<AppRoute.AuthRoute.ExistingProviderRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$12
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.ExistingProviderRoute existingProviderRoute) {
                                return existingProviderRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(1193439352, c3440mn2, gp0Var2));
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.AuthRoute.IpAllowlistBlockedRoute.class), new Function1<AppRoute.AuthRoute.IpAllowlistBlockedRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.AuthRoute.IpAllowlistBlockedRoute ipAllowlistBlockedRoute) {
                                return ipAllowlistBlockedRoute.toString();
                            }
                        }, C3248c.m14835c(), composableSingletons$AppNavScreenKt.m22770getLambda$1739349273$app());
                        C3517on c3517on = new C3517on();
                        function08 = function0;
                        c3517on.f33663d = function08;
                        c3517on.f33664e = appNavViewModel2;
                        c3517on.f33665i = context2;
                        c3517on.f33666v = uy3Var8;
                        c3517on.f33667w = vz3Var3;
                        c3517on.f33660A = function09;
                        c3517on.f33661B = function014;
                        c3517on.f33662L = function015;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.OnboardingRoute.class), new Function1<AppRoute.SignedInRoute.OnboardingRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.OnboardingRoute onboardingRoute) {
                                return onboardingRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(2038163415, c3517on, gp0Var2));
                        C3563pn c3563pn = new C3563pn(0);
                        c3563pn.f34795w = appNavViewModel2;
                        c3563pn.f34788A = vz3Var3;
                        c3563pn.f34789B = context2;
                        c3563pn.f34793i = z;
                        c3563pn.f34792e = function012;
                        Function1 function19 = function14;
                        c3563pn.f34790L = function19;
                        uy3 uy3Var19 = uy3Var3;
                        c3563pn.f34794v = uy3Var19;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.DashboardRoute.class), new Function1<AppRoute.SignedInRoute.DashboardRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.DashboardRoute dashboardRoute) {
                                return dashboardRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(8860531, c3563pn, gp0Var2));
                        C3600qn c3600qn = new C3600qn(0);
                        c3600qn.f35672e = appNavViewModel2;
                        c3600qn.f35673i = vz3Var3;
                        c3600qn.f35674v = coroutineScope;
                        c3600qn.f35675w = context2;
                        c3600qn.f35669A = function19;
                        c3600qn.f35670B = uy3Var19;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.SettingsRoute.class), new Function1<AppRoute.SignedInRoute.SettingsRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.SettingsRoute settingsRoute) {
                                return settingsRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(935603661, c3600qn, gp0Var2));
                        C3646rn c3646rn = new C3646rn(0);
                        c3646rn.f36674e = vz3Var3;
                        uy3 uy3Var20 = uy3Var4;
                        c3646rn.f36675i = uy3Var20;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.AccessibilityPermissionRoute.class), new Function1<AppRoute.SignedInRoute.AccessibilityPermissionRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.AccessibilityPermissionRoute accessibilityPermissionRoute) {
                                return accessibilityPermissionRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(871109736, c3646rn, gp0Var2));
                        C3646rn c3646rn2 = new C3646rn(1);
                        c3646rn2.f36674e = vz3Var3;
                        c3646rn2.f36675i = uy3Var20;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.AccessibilityLegalRoute.class), new Function1<AppRoute.SignedInRoute.AccessibilityLegalRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.AccessibilityLegalRoute accessibilityLegalRoute) {
                                return accessibilityLegalRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(716648547, c3646rn2, gp0Var2));
                        C3479nn c3479nn10 = new C3479nn(9);
                        c3479nn10.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.LanguagesRoute.class), new Function1<AppRoute.SignedInRoute.LanguagesRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.LanguagesRoute languagesRoute) {
                                return languagesRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(819570120, c3479nn10, gp0Var2));
                        C3479nn c3479nn11 = new C3479nn(10);
                        c3479nn11.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.BubbleSizeRoute.class), new Function1<AppRoute.SignedInRoute.BubbleSizeRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.BubbleSizeRoute bubbleSizeRoute) {
                                return bubbleSizeRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1669416001, c3479nn11, gp0Var2));
                        C3479nn c3479nn12 = new C3479nn(11);
                        c3479nn12.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.BubbleOpacityRoute.class), new Function1<AppRoute.SignedInRoute.BubbleOpacityRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$21
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.BubbleOpacityRoute bubbleOpacityRoute) {
                                return bubbleOpacityRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(346958093, c3479nn12, gp0Var2));
                        C3479nn c3479nn13 = new C3479nn(12);
                        c3479nn13.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute.class), new Function1<AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$22
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute billingPlanOverrideInternalRoute) {
                                return billingPlanOverrideInternalRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(924708414, c3479nn13, gp0Var2));
                        C3479nn c3479nn14 = new C3479nn(13);
                        c3479nn14.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute.class), new Function1<AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$23
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute weeklyLimitOverrideInternalRoute) {
                                return weeklyLimitOverrideInternalRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-240122521, c3479nn14, gp0Var2));
                        C3684sn c3684sn = new C3684sn(0);
                        c3684sn.f37719i = vz3Var3;
                        c3684sn.f37720v = appNavViewModel2;
                        c3684sn.f37721w = context2;
                        c3684sn.f37716A = function19;
                        c3684sn.f37718e = uy3Var19;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.AccountRoute.class), new Function1<AppRoute.SignedInRoute.AccountRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.AccountRoute accountRoute) {
                                return accountRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(2027468892, c3684sn, gp0Var2));
                        C3646rn c3646rn3 = new C3646rn(2);
                        c3646rn3.f36674e = vz3Var3;
                        c3646rn3.f36675i = uy3Var19;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.PlanRoute.class), new Function1<AppRoute.SignedInRoute.PlanRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.PlanRoute planRoute) {
                                return planRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-158140631, c3646rn3, gp0Var2));
                        C3646rn c3646rn4 = new C3646rn(3);
                        c3646rn4.f36674e = vz3Var3;
                        c3646rn4.f36675i = uy3Var19;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.FeedbackReportRoute.class), new Function1<AppRoute.SignedInRoute.FeedbackReportRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.FeedbackReportRoute feedbackReportRoute) {
                                return feedbackReportRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(144179672, c3646rn4, gp0Var2));
                        C3479nn c3479nn15 = new C3479nn(14);
                        c3479nn15.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.ReportTranscriptionRoute.class), new Function1<AppRoute.SignedInRoute.ReportTranscriptionRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$27
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.ReportTranscriptionRoute reportTranscriptionRoute) {
                                return reportTranscriptionRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-675617912, c3479nn15, gp0Var2));
                        C3479nn c3479nn16 = new C3479nn(15);
                        c3479nn16.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.LinkedInConnectRoute.class), new Function1<AppRoute.SignedInRoute.LinkedInConnectRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$28
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.LinkedInConnectRoute linkedInConnectRoute) {
                                return linkedInConnectRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-1483328391, c3479nn16, gp0Var2));
                        C3479nn c3479nn17 = new C3479nn(16);
                        c3479nn17.f32502e = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.StylePersonalizationRoute.class), new Function1<AppRoute.SignedInRoute.StylePersonalizationRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.StylePersonalizationRoute stylePersonalizationRoute) {
                                return stylePersonalizationRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(-2027677221, c3479nn17, gp0Var2));
                        C3724tn c3724tn = new C3724tn(0);
                        c3724tn.f38727e = lm1Var;
                        c3724tn.f38728i = vz3Var3;
                        VarHandle.storeStoreFence();
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.SignedInRoute.PersonalizationStepRoute.class), new Function1<AppRoute.SignedInRoute.PersonalizationStepRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.SignedInRoute.PersonalizationStepRoute personalizationStepRoute) {
                                return personalizationStepRoute.toString();
                            }
                        }, C3248c.m14835c(), i13.m12497E(910822931, c3724tn, gp0Var2));
                        lm1Var.m16140a(g35Var.getOrCreateKotlinClass(AppRoute.ForceUpdateRoute.class), new Function1<AppRoute.ForceUpdateRoute, Object>() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$39$$inlined$entry$default$31
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(AppRoute.ForceUpdateRoute forceUpdateRoute) {
                                return forceUpdateRoute.toString();
                            }
                        }, C3248c.m14835c(), composableSingletons$AppNavScreenKt.m22769getLambda$1341605319$app());
                        C0629b0 c0629b0 = new C0629b0(24);
                        c0629b0.f7349e = lm1Var;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11854q(false);
                        function06 = function014;
                        i8 = 0;
                        gp0Var = gp0Var2;
                        AbstractC0525a.m1727c(vz3Var3, null, null, function017, null, null, function18, null, null, c0629b0, gp0Var, 12582912, 886);
                        function07 = function015;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C3762un c3762un = new C3762un(i8);
                        c3762un.f39696A = appNavViewModel2;
                        c3762un.f39702i = function08;
                        c3762un.f39697B = function09;
                        c3762un.f39698L = function06;
                        c3762un.f39699M = function07;
                        c3762un.f39701e = function1;
                        c3762un.f39703v = i;
                        c3762un.f39704w = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c3762un;
                        return;
                    }
                    return;
                }
                function07 = function04;
                i6 = i3;
                i7 = i6 & 9363;
                int i132 = 0;
                if (gp0Var2.m11817V(i6 & 1, i7 == 9362)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function06 = function03;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function07 = function04;
            i6 = i3;
            i7 = i6 & 9363;
            int i1322 = 0;
            if (gp0Var2.m11817V(i6 & 1, i7 == 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        function05 = function02;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function06 = function03;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function07 = function04;
        i6 = i3;
        i7 = i6 & 9363;
        int i13222 = 0;
        if (gp0Var2.m11817V(i6 & 1, i7 == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final boolean AppNavScreen$lambda$11(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AppNavScreen$lambda$12(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean AppNavScreen$lambda$14(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppNavScreen$lambda$15(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean AppNavScreen$lambda$17(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AppNavScreen$lambda$18(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$19$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$20$0(AppNavViewModel appNavViewModel, C0673c8 c0673c8) {
        c0673c8.getClass();
        appNavViewModel.onInAppUpdateFlowResult(c0673c8.f8510d);
        return Unit.f27308a;
    }

    private static final InAppUpdateState AppNavScreen$lambda$21(zt5 zt5Var) {
        return (InAppUpdateState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostKind AppNavScreen$lambda$22(zt5 zt5Var) {
        return (GhostKind) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$24$0(AppNavViewModel appNavViewModel, xk3 xk3Var) {
        appNavViewModel.startInAppUpdate(xk3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 AppNavScreen$lambda$29$0(final ec3 ec3Var, vz3 vz3Var, Context context, AppNavViewModel appNavViewModel, zt5 zt5Var, uy3 uy3Var, uy3 uy3Var2, be1 be1Var) {
        be1Var.getClass();
        final C2484in c2484in = new C2484in();
        c2484in.f21681d = vz3Var;
        c2484in.f21682e = context;
        c2484in.f21683i = appNavViewModel;
        c2484in.f21684v = zt5Var;
        c2484in.f21685w = uy3Var;
        c2484in.f21680A = uy3Var2;
        VarHandle.storeStoreFence();
        ec3Var.getLifecycle().addObserver(c2484in);
        return new ae1() { // from class: com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$lambda$29$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                ec3.this.getLifecycle().removeObserver(c2484in);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppNavScreen$lambda$29$0$0(vz3 vz3Var, Context context, AppNavViewModel appNavViewModel, zt5 zt5Var, uy3 uy3Var, uy3 uy3Var2, ec3 ec3Var, Lifecycle.Event event) {
        ec3Var.getClass();
        event.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            if (AppNavScreen$lambda$14(uy3Var)) {
                AppNavScreen$lambda$18(uy3Var2, true);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            appNavViewModel.onReturnedToForeground();
            return;
        }
        if (AppNavScreen$lambda$17(uy3Var2)) {
            AppNavScreen$lambda$18(uy3Var2, false);
            BackStackExtensionsKt.navigateTo(vz3Var, AppRoute.SplashRoute.INSTANCE, new c04[0]);
        }
        boolean isAccessibilityServiceEnabled = ContextExtensionKt.isAccessibilityServiceEnabled(context);
        appNavViewModel.onAccessibilityServiceForegroundCheck(isAccessibilityServiceEnabled);
        if ((zt5Var.getValue() instanceof InterfaceC3808vu.a) && !((Boolean) ServiceStateHolder.INSTANCE.isRunning().getValue()).booleanValue()) {
            ContextExtensionKt.startFlowServiceIfPermitted$default(context, ServiceStateHolder.SOURCE_FOREGROUND_RECOVERY, null, 2, null);
        }
        c04 c04Var = (c04) CollectionsKt.m14765V(vz3Var);
        if (!(zt5Var.getValue() instanceof InterfaceC3808vu.a) || isAccessibilityServiceEnabled || !appNavViewModel.isOnboardingCompleted() || !(c04Var instanceof AppRoute.SignedInRoute) || (c04Var instanceof AppRoute.SignedInRoute.AccessibilityPermissionRoute) || (c04Var instanceof AppRoute.SignedInRoute.AccessibilityLegalRoute)) {
            return;
        }
        vz3Var.m20329a(AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$37$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0065g AppNavScreen$lambda$38$0(InterfaceC2442hh interfaceC2442hh) {
        interfaceC2442hh.getClass();
        return new C0065g(AbstractC0067i.m437d(zx6.m21727d0(220, 90, null, 4), 2), AbstractC0067i.m438e(zx6.m21727d0(90, 0, null, 6), 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (r11 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$0(AppNavViewModel appNavViewModel, vz3 vz3Var, AppRoute.AuthRoute.ValuePropRoute valuePropRoute, yo0 yo0Var, int i) {
        Object obj;
        valuePropRoute.getClass();
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(appNavViewModel) | gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2448hn c2448hn = new C2448hn(i2);
            c2448hn.f20694e = appNavViewModel;
            c2448hn.f20695i = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2448hn);
            obj = c2448hn;
            ValuePropScreenKt.ValuePropScreen(null, null, (Function0) obj, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$0$0$0(AppNavViewModel appNavViewModel, vz3 vz3Var) {
        if (appNavViewModel.isOnboardingIntroPreLoginEnabled()) {
            BackStackExtensionsKt.navigateTo(vz3Var, AppRoute.AuthRoute.EducateWhatIsFlowRoute.INSTANCE, new c04[0]);
        } else {
            BackStackExtensionsKt.navigateTo(vz3Var, AppRoute.AuthRoute.SignUpRoute.INSTANCE, new c04[0]);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r8 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$1(vz3 vz3Var, AppRoute.AuthRoute.EducateWhatIsFlowRoute educateWhatIsFlowRoute, yo0 yo0Var, int i) {
        Object obj;
        educateWhatIsFlowRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C3914yn c3914yn = new C3914yn(2);
            c3914yn.f43542e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3914yn);
            obj = c3914yn;
            EducateWhatIsFlowScreenKt.EducateWhatIsFlowScreen(null, null, (Function0) obj, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$1$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.navigateTo(vz3Var, AppRoute.AuthRoute.SignUpRoute.INSTANCE, new c04[0]);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r13 == p000.xo0.f42596a) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$10(vz3 vz3Var, AppNavViewModel appNavViewModel, AppRoute.AuthRoute.ExistingProviderRoute existingProviderRoute, yo0 yo0Var, int i) {
        Object obj;
        existingProviderRoute.getClass();
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(existingProviderRoute) : ((gp0) yo0Var).m11836h(existingProviderRoute) ? 4 : 2;
        }
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            String email = existingProviderRoute.getEmail();
            String provider = existingProviderRoute.getProvider();
            boolean m11836h = gp0Var.m11836h(vz3Var) | gp0Var.m11836h(appNavViewModel);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2448hn c2448hn = new C2448hn(i2);
            c2448hn.f20695i = vz3Var;
            c2448hn.f20694e = appNavViewModel;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2448hn);
            obj = c2448hn;
            AuthExistingProviderScreenKt.AuthExistingProviderScreen(null, email, provider, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$10$0$0(vz3 vz3Var, AppNavViewModel appNavViewModel) {
        BackStackExtensionsKt.navigateTo(vz3Var, appNavViewModel.getDefaultSignedOutRoute(), new c04[0]);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        if (r5 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$11(Function0 function0, AppNavViewModel appNavViewModel, Context context, zt5 zt5Var, vz3 vz3Var, Function0 function02, Function0 function03, Function0 function04, AppRoute.SignedInRoute.OnboardingRoute onboardingRoute, yo0 yo0Var, int i) {
        Object obj;
        onboardingRoute.getClass();
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(appNavViewModel) | gp0Var.m11836h(context) | gp0Var.m11832f(zt5Var) | gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C3203jn c3203jn = new C3203jn(i2);
            c3203jn.f25942e = appNavViewModel;
            c3203jn.f25943i = context;
            c3203jn.f25945w = zt5Var;
            c3203jn.f25944v = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3203jn);
            obj = c3203jn;
            OnboardingScreenKt.OnboardingScreen(null, function0, (Function0) obj, function02, function03, function04, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AppNavScreen$lambda$39$11$0$0(AppNavViewModel appNavViewModel, Context context, zt5 zt5Var, vz3 vz3Var) {
        appNavViewModel.setOnboardingCompleted();
        String str = null;
        Object[] objArr = 0;
        ContextExtensionKt.startFlowServiceIfPermitted$default(context, "onboarding_complete", null, 2, null);
        List list = (List) zt5Var.getValue();
        int i = 1;
        if (list == null || list.isEmpty()) {
            BackStackExtensionsKt.navigateTo(vz3Var, new AppRoute.SignedInRoute.DashboardRoute(str, i, (DefaultConstructorMarker) (objArr == true ? 1 : 0)), new c04[0]);
        } else {
            c04 c04Var = (c04) CollectionsKt.m14757N(list);
            AppRoute.SignedInRoute[] signedInRouteArr = (AppRoute.SignedInRoute[]) CollectionsKt.m14752I(1, list).toArray(new AppRoute.SignedInRoute[0]);
            BackStackExtensionsKt.navigateTo(vz3Var, c04Var, (c04[]) Arrays.copyOf(signedInRouteArr, signedInRouteArr.length));
            appNavViewModel.consumePendingDeepLinkBackStack();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12(AppNavViewModel appNavViewModel, vz3 vz3Var, Context context, boolean z, Function0 function0, Function1 function1, uy3 uy3Var, AppRoute.SignedInRoute.DashboardRoute dashboardRoute, yo0 yo0Var, int i) {
        int i2;
        dashboardRoute.getClass();
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(dashboardRoute) : ((gp0) yo0Var).m11836h(dashboardRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i4 = 0;
        int i5 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            String initialTab = dashboardRoute.getInitialTab();
            boolean AppNavScreen$lambda$5 = AppNavScreen$lambda$5(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            int i6 = 5;
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11815Q == tf6Var) {
                C3186j6 c3186j6 = new C3186j6(i6);
                c3186j6.f25429e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3186j6);
                obj = c3186j6;
            }
            Function0 function02 = (Function0) obj;
            Flow<Unit> reviewNotificationEvent = appNavViewModel.getReviewNotificationEvent();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                C3914yn c3914yn = new C3914yn(i4);
                c3914yn.f43542e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3914yn);
                obj2 = c3914yn;
            }
            Function0 function03 = (Function0) obj2;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h2 || m11815Q3 == tf6Var) {
                C3914yn c3914yn2 = new C3914yn(i5);
                c3914yn2.f43542e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3914yn2);
                obj3 = c3914yn2;
            }
            Function0 function04 = (Function0) obj3;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (m11836h3 || m11815Q4 == tf6Var) {
                C3914yn c3914yn3 = new C3914yn(3);
                c3914yn3.f43542e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3914yn3);
                obj4 = c3914yn3;
            }
            Function0 function05 = (Function0) obj4;
            boolean m11836h4 = gp0Var.m11836h(vz3Var);
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj5 = m11815Q5;
            if (m11836h4 || m11815Q5 == tf6Var) {
                C3914yn c3914yn4 = new C3914yn(i3);
                c3914yn4.f43542e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3914yn4);
                obj5 = c3914yn4;
            }
            Function0 function06 = (Function0) obj5;
            boolean m11836h5 = gp0Var.m11836h(vz3Var);
            Object m11815Q6 = gp0Var.m11815Q();
            Object obj6 = m11815Q6;
            if (m11836h5 || m11815Q6 == tf6Var) {
                C3403ln c3403ln = new C3403ln(i5);
                c3403ln.f30362e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3403ln);
                obj6 = c3403ln;
            }
            Function1 function12 = (Function1) obj6;
            boolean m11836h6 = gp0Var.m11836h(vz3Var);
            Object m11815Q7 = gp0Var.m11815Q();
            Object obj7 = m11815Q7;
            if (m11836h6 || m11815Q7 == tf6Var) {
                C3914yn c3914yn5 = new C3914yn(i6);
                c3914yn5.f43542e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3914yn5);
                obj7 = c3914yn5;
            }
            Function0 function07 = (Function0) obj7;
            boolean m11836h7 = gp0Var.m11836h(context) | gp0Var.m11836h(vz3Var);
            Object m11815Q8 = gp0Var.m11815Q();
            Object obj8 = m11815Q8;
            if (m11836h7 || m11815Q8 == tf6Var) {
                C2392g4 c2392g4 = new C2392g4(10);
                c2392g4.f18749e = context;
                c2392g4.f18750i = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2392g4);
                obj8 = c2392g4;
            }
            Function0 function08 = (Function0) obj8;
            boolean m11836h8 = gp0Var.m11836h(context);
            Object m11815Q9 = gp0Var.m11815Q();
            Object obj9 = m11815Q9;
            if (m11836h8 || m11815Q9 == tf6Var) {
                C3665s4 c3665s4 = new C3665s4(i3);
                c3665s4.f37142e = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3665s4);
                obj9 = c3665s4;
            }
            Function0 function09 = (Function0) obj9;
            boolean m11836h9 = gp0Var.m11836h(context);
            Object m11815Q10 = gp0Var.m11815Q();
            Object obj10 = m11815Q10;
            if (m11836h9 || m11815Q10 == tf6Var) {
                C3665s4 c3665s42 = new C3665s4(i6);
                c3665s42.f37142e = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3665s42);
                obj10 = c3665s42;
            }
            Function0 function010 = (Function0) obj10;
            boolean m11836h10 = gp0Var.m11836h(vz3Var);
            Object m11815Q11 = gp0Var.m11815Q();
            Object obj11 = m11815Q11;
            if (m11836h10 || m11815Q11 == tf6Var) {
                C2373fn c2373fn = new C2373fn(29);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj11 = c2373fn;
            }
            DashboardScreenKt.DashboardScreen(null, initialTab, null, AppNavScreen$lambda$5, function02, reviewNotificationEvent, function03, function04, function05, function06, function12, function07, function08, function09, function010, z, function0, (Function0) obj11, function1, gp0Var, 24576, 0, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$0$0(uy3 uy3Var) {
        AppNavScreen$lambda$6(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$1$0(vz3 vz3Var) {
        vz3Var.m20329a(new AppRoute.SignedInRoute.FeedbackReportRoute(FeedbackReportTab.ReportIssue.ordinal()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$10$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.StylePersonalizationRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$2$0(vz3 vz3Var) {
        vz3Var.m20329a(new AppRoute.SignedInRoute.FeedbackReportRoute(FeedbackReportTab.ShareFeedback.ordinal()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$3$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.SettingsRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$4$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.AccountRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$5$0(vz3 vz3Var, String str) {
        str.getClass();
        vz3Var.m20329a(new AppRoute.SignedInRoute.ReportTranscriptionRoute(str));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$6$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$7$0(Context context, vz3 vz3Var) {
        if (!ContextExtensionKt.startFlowServiceIfPermitted(context, "accessibility_repair_card", FlowService.ACTION_REPAIR_ACCESSIBILITY)) {
            vz3Var.m20329a(AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$8$0(Context context) {
        startGhostGuide(context);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$12$9$0(Context context) {
        if (!DeviceProtectionManager.INSTANCE.launchAutostartSettings(context)) {
            startGhostGuide(context);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13(AppNavViewModel appNavViewModel, vz3 vz3Var, CoroutineScope coroutineScope, Context context, Function1 function1, uy3 uy3Var, AppRoute.SignedInRoute.SettingsRoute settingsRoute, yo0 yo0Var, int i) {
        settingsRoute.getClass();
        int i2 = 0;
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            String appVersionString = StringExtensionsKt.appVersionString();
            boolean isWisprFlowUser = appNavViewModel.isWisprFlowUser();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2411gn c2411gn = new C2411gn(i3);
                c2411gn.f19483e = vz3Var;
                c2411gn.f19484i = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2411gn);
                obj = c2411gn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2373fn c2373fn = new C2373fn(9);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj2 = c2373fn;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C2373fn c2373fn2 = new C2373fn(10);
                c2373fn2.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn2);
                obj3 = c2373fn2;
            }
            Function0 function03 = (Function0) obj3;
            boolean m11836h4 = gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (m11836h4 || m11815Q4 == tf6Var) {
                C2373fn c2373fn3 = new C2373fn(11);
                c2373fn3.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn3);
                obj4 = c2373fn3;
            }
            Function0 function04 = (Function0) obj4;
            boolean m11836h5 = gp0Var.m11836h(coroutineScope) | gp0Var.m11836h(appNavViewModel) | gp0Var.m11836h(vz3Var) | gp0Var.m11836h(context);
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj5 = m11815Q5;
            if (m11836h5 || m11815Q5 == tf6Var) {
                C3203jn c3203jn = new C3203jn(i2);
                c3203jn.f25945w = coroutineScope;
                c3203jn.f25942e = appNavViewModel;
                c3203jn.f25944v = vz3Var;
                c3203jn.f25943i = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3203jn);
                obj5 = c3203jn;
            }
            Function0 function05 = (Function0) obj5;
            boolean m11836h6 = gp0Var.m11836h(vz3Var);
            Object m11815Q6 = gp0Var.m11815Q();
            Object obj6 = m11815Q6;
            if (m11836h6 || m11815Q6 == tf6Var) {
                C2373fn c2373fn4 = new C2373fn(12);
                c2373fn4.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn4);
                obj6 = c2373fn4;
            }
            Function0 function06 = (Function0) obj6;
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q7 = gp0Var.m11815Q();
            Object obj7 = m11815Q7;
            if (m11832f || m11815Q7 == tf6Var) {
                C0015ae c0015ae = new C0015ae(1);
                c0015ae.f388e = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c0015ae);
                obj7 = c0015ae;
            }
            Function0 function07 = (Function0) obj7;
            boolean m11836h7 = gp0Var.m11836h(vz3Var);
            Object m11815Q8 = gp0Var.m11815Q();
            Object obj8 = m11815Q8;
            if (m11836h7 || m11815Q8 == tf6Var) {
                C2373fn c2373fn5 = new C2373fn(13);
                c2373fn5.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn5);
                obj8 = c2373fn5;
            }
            Function0 function08 = (Function0) obj8;
            boolean m11836h8 = gp0Var.m11836h(vz3Var);
            Object m11815Q9 = gp0Var.m11815Q();
            Object obj9 = m11815Q9;
            if (m11836h8 || m11815Q9 == tf6Var) {
                C2373fn c2373fn6 = new C2373fn(14);
                c2373fn6.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn6);
                obj9 = c2373fn6;
            }
            SettingsScreenKt.SettingsScreen(null, appVersionString, isWisprFlowUser, function0, function02, function03, function04, function05, function06, function07, function08, (Function0) obj9, gp0Var, 0, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$0$0(vz3 vz3Var, uy3 uy3Var) {
        AppNavScreen$lambda$6(uy3Var, true);
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$1$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.LanguagesRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$2$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.BubbleSizeRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$3$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.BubbleOpacityRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$4$0(CoroutineScope coroutineScope, AppNavViewModel appNavViewModel, vz3 vz3Var, Context context) {
        BuildersKt.m15240d(coroutineScope, null, null, new AppNavScreenKt$AppNavScreen$20$14$5$1$1(appNavViewModel, vz3Var, context, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$5$0(vz3 vz3Var) {
        vz3Var.m20329a(new AppRoute.SignedInRoute.LinkedInConnectRoute(LinkedInConnectSource.SETTINGS.getAnalyticsValue()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$6$0(Function1 function1) {
        function1.invoke(MonetizationViewModel.ENTRY_SETTINGS);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$7$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$13$8$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$14(vz3 vz3Var, uy3 uy3Var, AppRoute.SignedInRoute.AccessibilityPermissionRoute accessibilityPermissionRoute, yo0 yo0Var, int i) {
        accessibilityPermissionRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean AppNavScreen$lambda$11 = AppNavScreen$lambda$11(uy3Var);
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2373fn c2373fn = new C2373fn(19);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj = c2373fn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2373fn c2373fn2 = new C2373fn(20);
                c2373fn2.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn2);
                obj2 = c2373fn2;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C2373fn c2373fn3 = new C2373fn(21);
                c2373fn3.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn3);
                obj3 = c2373fn3;
            }
            AccessibilityPermissionScreenKt.AccessibilityPermissionScreen(AppNavScreen$lambda$11, function0, function02, (Function0) obj3, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$14$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.replaceTop(vz3Var, AppRoute.SignedInRoute.AccessibilityLegalRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$14$1$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AppNavScreen$lambda$39$14$2$0(vz3 vz3Var) {
        BackStackExtensionsKt.navigateTo(vz3Var, new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0)), new c04[0]);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$15(vz3 vz3Var, uy3 uy3Var, AppRoute.SignedInRoute.AccessibilityLegalRoute accessibilityLegalRoute, yo0 yo0Var, int i) {
        accessibilityLegalRoute.getClass();
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2373fn c2373fn = new C2373fn(4);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj = c2373fn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2373fn c2373fn2 = new C2373fn(5);
                c2373fn2.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn2);
                obj2 = c2373fn2;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C2411gn c2411gn = new C2411gn(i2);
                c2411gn.f19483e = vz3Var;
                c2411gn.f19484i = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2411gn);
                obj3 = c2411gn;
            }
            AccessibilityLegalScreenKt.AccessibilityLegalScreen(null, function0, function02, (Function0) obj3, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit AppNavScreen$lambda$39$15$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.navigateTo(vz3Var, new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0)), new c04[0]);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$15$1$0(vz3 vz3Var) {
        BackStackExtensionsKt.replaceTop(vz3Var, AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$15$2$0(vz3 vz3Var, uy3 uy3Var) {
        AppNavScreen$lambda$12(uy3Var, true);
        BackStackExtensionsKt.replaceTop(vz3Var, AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$16(vz3 vz3Var, AppRoute.SignedInRoute.LanguagesRoute languagesRoute, yo0 yo0Var, int i) {
        Object obj;
        languagesRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(23);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            LanguagesScreenKt.LanguagesScreen(null, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$16$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$17(vz3 vz3Var, AppRoute.SignedInRoute.BubbleSizeRoute bubbleSizeRoute, yo0 yo0Var, int i) {
        Object obj;
        bubbleSizeRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(6);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            BubbleSizeScreenKt.BubbleSizeScreen(null, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$17$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$18(vz3 vz3Var, AppRoute.SignedInRoute.BubbleOpacityRoute bubbleOpacityRoute, yo0 yo0Var, int i) {
        Object obj;
        bubbleOpacityRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(17);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            BubbleOpacityScreenKt.BubbleOpacityScreen(null, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$18$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$19(vz3 vz3Var, AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute billingPlanOverrideInternalRoute, yo0 yo0Var, int i) {
        Object obj;
        billingPlanOverrideInternalRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(18);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            BillingPlanOverrideInternalScreenKt.BillingPlanOverrideInternalScreen(null, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$19$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$2(vz3 vz3Var, AppRoute.AuthRoute.SignUpRoute signUpRoute, yo0 yo0Var, int i) {
        signUpRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            String appVersionString = StringExtensionsKt.appVersionString();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2373fn c2373fn = new C2373fn(7);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj = c2373fn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2373fn c2373fn2 = new C2373fn(8);
                c2373fn2.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn2);
                obj2 = c2373fn2;
            }
            AuthScreenKt.AuthScreen(null, appVersionString, null, function0, (Function0) obj2, gp0Var, 0, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$2$0$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.AuthRoute.SsoRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$2$1$0(vz3 vz3Var) {
        vz3Var.m20329a(AppRoute.AuthRoute.EmailRoute.INSTANCE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$20(vz3 vz3Var, AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute weeklyLimitOverrideInternalRoute, yo0 yo0Var, int i) {
        Object obj;
        weeklyLimitOverrideInternalRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(27);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            WeeklyLimitOverrideInternalScreenKt.WeeklyLimitOverrideInternalScreen(null, (Function0) obj, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$20$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$21(vz3 vz3Var, AppNavViewModel appNavViewModel, Context context, Function1 function1, uy3 uy3Var, AppRoute.SignedInRoute.AccountRoute accountRoute, yo0 yo0Var, int i) {
        accountRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            int i2 = 2;
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2411gn c2411gn = new C2411gn(i2);
                c2411gn.f19483e = vz3Var;
                c2411gn.f19484i = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2411gn);
                obj = c2411gn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(appNavViewModel) | gp0Var.m11836h(vz3Var) | gp0Var.m11836h(context);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2303f4 c2303f4 = new C2303f4(6);
                c2303f4.f17708i = appNavViewModel;
                c2303f4.f17707e = vz3Var;
                c2303f4.f17709v = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2303f4);
                obj2 = c2303f4;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11832f || m11815Q3 == tf6Var) {
                C0015ae c0015ae = new C0015ae(i2);
                c0015ae.f388e = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c0015ae);
                obj3 = c0015ae;
            }
            AccountScreenKt.AccountScreen(null, null, function0, function02, (Function0) obj3, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$21$0$0(vz3 vz3Var, uy3 uy3Var) {
        AppNavScreen$lambda$6(uy3Var, true);
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$21$1$0(AppNavViewModel appNavViewModel, vz3 vz3Var, Context context) {
        appNavViewModel.signOut();
        BackStackExtensionsKt.navigateTo(vz3Var, appNavViewModel.getDefaultSignedOutRoute(), new c04[0]);
        Toast.makeText(context, "You are signed out!", 1).show();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$21$2$0(Function1 function1) {
        function1.invoke(MonetizationViewModel.ENTRY_ACCOUNT);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$22(vz3 vz3Var, uy3 uy3Var, AppRoute.SignedInRoute.PlanRoute planRoute, yo0 yo0Var, int i) {
        int i2;
        Object obj;
        planRoute.getClass();
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(planRoute) : ((gp0) yo0Var).m11836h(planRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        boolean z = false;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            String source = planRoute.getSource();
            boolean autoOpenPaywall = planRoute.getAutoOpenPaywall();
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(planRoute))) {
                z = true;
            }
            boolean m11836h = gp0Var.m11836h(vz3Var) | z;
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2303f4 c2303f4 = new C2303f4(7);
            c2303f4.f17708i = planRoute;
            c2303f4.f17709v = vz3Var;
            c2303f4.f17707e = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2303f4);
            obj = c2303f4;
            PlanScreenKt.PlanScreen(source, (Function0) obj, null, autoOpenPaywall, null, null, gp0Var, 0, 52);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$22$0$0(AppRoute.SignedInRoute.PlanRoute planRoute, vz3 vz3Var, uy3 uy3Var) {
        if (Intrinsics.m14858c(planRoute.getSource(), MonetizationViewModel.ENTRY_DRAWER)) {
            AppNavScreen$lambda$6(uy3Var, true);
        }
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r11 == p000.xo0.f42596a) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$23(vz3 vz3Var, uy3 uy3Var, AppRoute.SignedInRoute.FeedbackReportRoute feedbackReportRoute, yo0 yo0Var, int i) {
        Object obj;
        feedbackReportRoute.getClass();
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(feedbackReportRoute) : ((gp0) yo0Var).m11836h(feedbackReportRoute) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            int initialTab = feedbackReportRoute.getInitialTab();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2411gn c2411gn = new C2411gn(3);
            c2411gn.f19483e = vz3Var;
            c2411gn.f19484i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2411gn);
            obj = c2411gn;
            FeedbackReportScreenKt.FeedbackReportScreen(null, "2.8.7", initialTab, (Function0) obj, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$23$0$0(vz3 vz3Var, uy3 uy3Var) {
        AppNavScreen$lambda$6(uy3Var, true);
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r10 == p000.xo0.f42596a) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$24(vz3 vz3Var, AppRoute.SignedInRoute.ReportTranscriptionRoute reportTranscriptionRoute, yo0 yo0Var, int i) {
        Object obj;
        reportTranscriptionRoute.getClass();
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(reportTranscriptionRoute) : ((gp0) yo0Var).m11836h(reportTranscriptionRoute) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            String transcriptId = reportTranscriptionRoute.getTranscriptId();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(3);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            ReportTranscriptionScreenKt.ReportTranscriptionScreen(transcriptId, "2.8.7", null, (Function0) obj, gp0Var, 48, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$24$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r10 == p000.xo0.f42596a) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$25(vz3 vz3Var, AppRoute.SignedInRoute.LinkedInConnectRoute linkedInConnectRoute, yo0 yo0Var, int i) {
        Object obj;
        linkedInConnectRoute.getClass();
        int i2 = 2;
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(linkedInConnectRoute) : ((gp0) yo0Var).m11836h(linkedInConnectRoute) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            LinkedInConnectSource fromAnalyticsValue = LinkedInConnectSource.INSTANCE.fromAnalyticsValue(linkedInConnectRoute.getSource());
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(i2);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            LinkedInConnectScreenKt.LinkedInConnectScreen(fromAnalyticsValue, (Function0) obj, null, gp0Var, 0, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$25$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$26(vz3 vz3Var, AppRoute.SignedInRoute.StylePersonalizationRoute stylePersonalizationRoute, yo0 yo0Var, int i) {
        stylePersonalizationRoute.getClass();
        int i2 = 1;
        int i3 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            Object m11840j = gp0Var.m11840j(ih3.f21578a);
            en0 en0Var = m11840j instanceof en0 ? (en0) m11840j : null;
            if (en0Var == null) {
                return Unit.f27308a;
            }
            StylesViewModel stylesViewModel = (StylesViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(StylesViewModel.class), en0Var, null, ls2.m16230n(en0Var, gp0Var), en0Var.getDefaultViewModelCreationExtras(), gp0Var);
            boolean m11836h = gp0Var.m11836h(stylesViewModel);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11836h || m11815Q == tf6Var) {
                m11815Q = new AppNavScreenKt$AppNavScreen$20$27$1$1(stylesViewModel, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, stylesViewModel, (Function2) m11815Q);
            boolean m11836h2 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2285en c2285en = new C2285en(i3);
                c2285en.f17147e = stylesViewModel;
                c2285en.f17148i = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2285en);
                obj = c2285en;
            }
            u26.m19698a(false, 0, (Function0) obj, gp0Var, 1);
            boolean m11836h3 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj2 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C2285en c2285en2 = new C2285en(i2);
                c2285en2.f17147e = stylesViewModel;
                c2285en2.f17148i = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2285en2);
                obj2 = c2285en2;
            }
            Function0 function0 = (Function0) obj2;
            boolean m11836h4 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj3 = m11815Q4;
            if (m11836h4 || m11815Q4 == tf6Var) {
                C2285en c2285en3 = new C2285en(2);
                c2285en3.f17147e = stylesViewModel;
                c2285en3.f17148i = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2285en3);
                obj3 = c2285en3;
            }
            StylePersonalizationScreenKt.StylePersonalizationScreen(function0, (Function0) obj3, null, gp0Var, 0, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$26$1$0(StylesViewModel stylesViewModel, vz3 vz3Var) {
        stylesViewModel.cancelPersonalizationIntro();
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$26$2$0(StylesViewModel stylesViewModel, vz3 vz3Var) {
        stylesViewModel.cancelPersonalizationIntro();
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$26$3$0(StylesViewModel stylesViewModel, vz3 vz3Var) {
        stylesViewModel.startPersonalization();
        vz3Var.m20329a(new AppRoute.SignedInRoute.PersonalizationStepRoute(0));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$27(lm1 lm1Var, vz3 vz3Var, AppRoute.SignedInRoute.PersonalizationStepRoute personalizationStepRoute, yo0 yo0Var, int i) {
        int i2;
        personalizationStepRoute.getClass();
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(personalizationStepRoute) : ((gp0) yo0Var).m11836h(personalizationStepRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        boolean z = true;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            Object m11840j = gp0Var.m11840j(ih3.f21578a);
            en0 en0Var = m11840j instanceof en0 ? (en0) m11840j : null;
            if (en0Var == null) {
                return Unit.f27308a;
            }
            StylesViewModel stylesViewModel = (StylesViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(StylesViewModel.class), en0Var, null, ls2.m16230n(en0Var, gp0Var), en0Var.getDefaultViewModelCreationExtras(), gp0Var);
            StyleCategory categoryForStep = stylesViewModel.getCategoryForStep(personalizationStepRoute.getStepIndex());
            if (categoryForStep == null) {
                FlowLoggerKt.loge$default("AppNavScreen", xp5.m20978j(personalizationStepRoute.getStepIndex(), "Invalid stepIndex: "), (Throwable) null, 4, (Object) null);
                BackStackExtensionsKt.safeRemoveLast(vz3Var);
                return Unit.f27308a;
            }
            Integer valueOf = Integer.valueOf(personalizationStepRoute.getStepIndex());
            boolean m11836h = gp0Var.m11836h(stylesViewModel) | gp0Var.m11828d(categoryForStep.ordinal());
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11836h || m11815Q == tf6Var) {
                m11815Q = new AppNavScreenKt$AppNavScreen$20$28$1$1(stylesViewModel, categoryForStep, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q);
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            boolean m11836h2 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11836h(vz3Var) | gp0Var.m11836h(context);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11836h2 || m11815Q2 == tf6Var) {
                m11815Q2 = new AppNavScreenKt$AppNavScreen$20$28$2$1(stylesViewModel, vz3Var, context, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19490d(gp0Var, stylesViewModel, (Function2) m11815Q2);
            uy3 m1665b = AbstractC0498a.m1665b(stylesViewModel.getPendingStepSelection(), gp0Var, 0);
            boolean m11832f = gp0Var.m11832f(stylesViewModel) | gp0Var.m11828d(categoryForStep.ordinal());
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj = m11815Q3;
            if (m11832f || m11815Q3 == tf6Var) {
                C3889y c3889y = new C3889y(i3);
                c3889y.f42851e = stylesViewModel;
                c3889y.f42852i = categoryForStep;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3889y);
                obj = c3889y;
            }
            Function1 function1 = (Function1) obj;
            boolean m11836h3 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj2 = m11815Q4;
            if (m11836h3 || m11815Q4 == tf6Var) {
                C2285en c2285en = new C2285en(3);
                c2285en.f17147e = stylesViewModel;
                c2285en.f17148i = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2285en);
                obj2 = c2285en;
            }
            u26.m19698a(false, 0, (Function0) obj2, gp0Var, 1);
            int stepIndex = personalizationStepRoute.getStepIndex();
            WritingStyle AppNavScreen$lambda$39$27$3 = AppNavScreen$lambda$39$27$3(m1665b);
            if (AppNavScreen$lambda$39$27$3 == null) {
                AppNavScreen$lambda$39$27$3 = stylesViewModel.getStyleForCategory(categoryForStep);
            }
            int i4 = i2 & 14;
            boolean m11836h4 = gp0Var.m11836h(stylesViewModel) | (i4 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(personalizationStepRoute))) | gp0Var.m11836h(vz3Var);
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj3 = m11815Q5;
            if (m11836h4 || m11815Q5 == tf6Var) {
                C2303f4 c2303f4 = new C2303f4(i3);
                c2303f4.f17708i = stylesViewModel;
                c2303f4.f17709v = personalizationStepRoute;
                c2303f4.f17707e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2303f4);
                obj3 = c2303f4;
            }
            Function0 function0 = (Function0) obj3;
            boolean m11836h5 = gp0Var.m11836h(stylesViewModel) | gp0Var.m11828d(categoryForStep.ordinal());
            if (i4 != 4 && ((i2 & 8) == 0 || !gp0Var.m11836h(personalizationStepRoute))) {
                z = false;
            }
            boolean z2 = m11836h5 | z;
            Object m11815Q6 = gp0Var.m11815Q();
            Object obj4 = m11815Q6;
            if (z2 || m11815Q6 == tf6Var) {
                C2303f4 c2303f42 = new C2303f4(5);
                c2303f42.f17708i = stylesViewModel;
                c2303f42.f17709v = categoryForStep;
                c2303f42.f17707e = personalizationStepRoute;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2303f42);
                obj4 = c2303f42;
            }
            PersonalizationStepScreenKt.PersonalizationStepScreen(categoryForStep, stepIndex, AppNavScreen$lambda$39$27$3, function1, function0, (Function0) obj4, null, gp0Var, 0, 64);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    private static final WritingStyle AppNavScreen$lambda$39$27$3(zt5 zt5Var) {
        return (WritingStyle) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$27$4$0(StylesViewModel stylesViewModel, StyleCategory styleCategory, WritingStyle writingStyle) {
        writingStyle.getClass();
        stylesViewModel.selectPendingStyle(styleCategory, writingStyle);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$27$5$0(StylesViewModel stylesViewModel, vz3 vz3Var) {
        stylesViewModel.goBackFromStep();
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$27$6$0(StylesViewModel stylesViewModel, AppRoute.SignedInRoute.PersonalizationStepRoute personalizationStepRoute, vz3 vz3Var) {
        stylesViewModel.cancelPersonalization(personalizationStepRoute.getStepIndex());
        sk0.m19093x(vz3Var, new C3421m4(26));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppNavScreen$lambda$39$27$6$0$0(c04 c04Var) {
        c04Var.getClass();
        return (c04Var instanceof AppRoute.SignedInRoute.PersonalizationStepRoute) || (c04Var instanceof AppRoute.SignedInRoute.StylePersonalizationRoute);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$27$7$0(StylesViewModel stylesViewModel, StyleCategory styleCategory, AppRoute.SignedInRoute.PersonalizationStepRoute personalizationStepRoute) {
        stylesViewModel.commitStepAndAdvance(styleCategory, personalizationStepRoute.getStepIndex());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r8 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AppNavScreen$lambda$39$3(vz3 vz3Var, AppRoute.AuthRoute.SsoRoute ssoRoute, yo0 yo0Var, int i) {
        Object obj;
        ssoRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2373fn c2373fn = new C2373fn(22);
            c2373fn.f18250e = vz3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2373fn);
            obj = c2373fn;
            AuthSsoScreenKt.AuthSsoScreen(null, null, (Function0) obj, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$3$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$4(vz3 vz3Var, AppRoute.AuthRoute.EmailRoute emailRoute, yo0 yo0Var, int i) {
        emailRoute.getClass();
        int i2 = 0;
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C3403ln c3403ln = new C3403ln(2);
                c3403ln.f30362e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3403ln);
                obj = c3403ln;
            }
            Function1 function1 = (Function1) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C3403ln c3403ln2 = new C3403ln(3);
                c3403ln2.f30362e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3403ln2);
                obj2 = c3403ln2;
            }
            Function1 function12 = (Function1) obj2;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C3241kn c3241kn = new C3241kn(i3);
                c3241kn.f27186e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3241kn);
                obj3 = c3241kn;
            }
            Function2 function2 = (Function2) obj3;
            boolean m11836h4 = gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (m11836h4 || m11815Q4 == tf6Var) {
                C2373fn c2373fn = new C2373fn(i2);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj4 = c2373fn;
            }
            AuthEmailScreenKt.AuthEmailScreen(null, null, function1, function12, function2, (Function0) obj4, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$4$0$0(vz3 vz3Var, String str) {
        str.getClass();
        vz3Var.m20329a(new AppRoute.AuthRoute.EmailSignInRoute(str));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$4$1$0(vz3 vz3Var, String str) {
        str.getClass();
        vz3Var.m20329a(new AppRoute.AuthRoute.EmailSignUpRoute(str));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$4$2$0(vz3 vz3Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        vz3Var.m20329a(new AppRoute.AuthRoute.ExistingProviderRoute(str, str2));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$4$3$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$5(vz3 vz3Var, AppRoute.AuthRoute.EmailSignInRoute emailSignInRoute, yo0 yo0Var, int i) {
        int i2;
        emailSignInRoute.getClass();
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(emailSignInRoute) : ((gp0) yo0Var).m11836h(emailSignInRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = 0;
        boolean z = true;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            String email = emailSignInRoute.getEmail();
            Object m11815Q = gp0Var.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = new C3745u6(26);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            boolean m11836h = gp0Var.m11836h(vz3Var);
            int i4 = 8;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !gp0Var.m11836h(emailSignInRoute))) {
                z = false;
            }
            boolean z2 = m11836h | z;
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (z2 || m11815Q2 == obj) {
                C2392g4 c2392g4 = new C2392g4(i4);
                c2392g4.f18749e = vz3Var;
                c2392g4.f18750i = emailSignInRoute;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2392g4);
                obj2 = c2392g4;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h2 || m11815Q3 == obj) {
                C3403ln c3403ln = new C3403ln(i3);
                c3403ln.f30362e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3403ln);
                obj3 = c3403ln;
            }
            Function1 function1 = (Function1) obj3;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (m11836h3 || m11815Q4 == obj) {
                C2373fn c2373fn = new C2373fn(24);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj4 = c2373fn;
            }
            AuthEmailSignInScreenKt.AuthEmailSignInScreen(null, email, null, function0, function02, function1, (Function0) obj4, gp0Var, 3072, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$5$1$0(vz3 vz3Var, AppRoute.AuthRoute.EmailSignInRoute emailSignInRoute) {
        vz3Var.m20329a(new AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute(emailSignInRoute.getEmail()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$5$2$0(vz3 vz3Var, String str) {
        str.getClass();
        vz3Var.m20329a(new AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute(str));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$5$3$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$6(vz3 vz3Var, AppRoute.AuthRoute.EmailSignUpRoute emailSignUpRoute, yo0 yo0Var, int i) {
        int i2;
        emailSignUpRoute.getClass();
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(emailSignUpRoute) : ((gp0) yo0Var).m11836h(emailSignUpRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            String email = emailSignUpRoute.getEmail();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C3241kn c3241kn = new C3241kn(i3);
                c3241kn.f27186e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3241kn);
                obj = c3241kn;
            }
            Function2 function2 = (Function2) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(emailSignUpRoute))) {
                i3 = 1;
            }
            int i4 = (m11836h2 ? 1 : 0) | i3;
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (i4 != 0 || m11815Q2 == tf6Var) {
                C2392g4 c2392g4 = new C2392g4(7);
                c2392g4.f18749e = vz3Var;
                c2392g4.f18750i = emailSignUpRoute;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2392g4);
                obj2 = c2392g4;
            }
            Function0 function0 = (Function0) obj2;
            boolean m11836h3 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                C2373fn c2373fn = new C2373fn(16);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj3 = c2373fn;
            }
            AuthEmailSignUpScreenKt.AuthEmailSignUpScreen(null, email, null, function2, function0, (Function0) obj3, gp0Var, 0, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$6$0$0(vz3 vz3Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        vz3Var.m20329a(new AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute(str, str2));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$6$1$0(vz3 vz3Var, AppRoute.AuthRoute.EmailSignUpRoute emailSignUpRoute) {
        vz3Var.m20329a(new AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute(emailSignUpRoute.getEmail()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$6$2$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$7(vz3 vz3Var, AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute emailVerificationRoute, yo0 yo0Var, int i) {
        int i2;
        emailVerificationRoute.getClass();
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ((gp0) yo0Var).m11832f(emailVerificationRoute) : ((gp0) yo0Var).m11836h(emailVerificationRoute) ? 4 : 2);
        } else {
            i2 = i;
        }
        boolean z = false;
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            String email = emailVerificationRoute.getEmail();
            String userId = emailVerificationRoute.getUserId();
            Object m11815Q = gp0Var.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = new C3745u6(24);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            boolean m11836h = gp0Var.m11836h(vz3Var);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(emailVerificationRoute))) {
                z = true;
            }
            boolean z2 = m11836h | z;
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (z2 || m11815Q2 == obj) {
                C2392g4 c2392g4 = new C2392g4(6);
                c2392g4.f18749e = vz3Var;
                c2392g4.f18750i = emailVerificationRoute;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2392g4);
                obj2 = c2392g4;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h2 || m11815Q3 == obj) {
                C2373fn c2373fn = new C2373fn(i3);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj3 = c2373fn;
            }
            AuthEmailVerificationScreenKt.AuthEmailVerificationScreen(null, email, userId, null, function0, function02, (Function0) obj3, gp0Var, 24576, 9);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$7$1$0(vz3 vz3Var, AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute emailVerificationRoute) {
        vz3Var.m20329a(new AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute(emailVerificationRoute.getEmail()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$7$2$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$8(vz3 vz3Var, AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute emailOtpRoute, yo0 yo0Var, int i) {
        emailOtpRoute.getClass();
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(emailOtpRoute) : ((gp0) yo0Var).m11836h(emailOtpRoute) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            String email = emailOtpRoute.getEmail();
            Object m11815Q = gp0Var.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = new C3745u6(25);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h || m11815Q2 == obj) {
                C2373fn c2373fn = new C2373fn(15);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj2 = c2373fn;
            }
            AuthEmailOtpScreenKt.AuthEmailOtpScreen(null, email, null, function0, (Function0) obj2, gp0Var, 3072, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$8$1$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$9(vz3 vz3Var, AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute forgotPasswordRoute, yo0 yo0Var, int i) {
        forgotPasswordRoute.getClass();
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((gp0) yo0Var).m11832f(forgotPasswordRoute) : ((gp0) yo0Var).m11836h(forgotPasswordRoute) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            String email = forgotPasswordRoute.getEmail();
            boolean m11836h = gp0Var.m11836h(vz3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2373fn c2373fn = new C2373fn(25);
                c2373fn.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn);
                obj = c2373fn;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(vz3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                C2373fn c2373fn2 = new C2373fn(26);
                c2373fn2.f18250e = vz3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2373fn2);
                obj2 = c2373fn2;
            }
            AuthForgotPasswordScreenKt.AuthForgotPasswordScreen(null, email, null, function0, (Function0) obj2, gp0Var, 0, 5);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$9$0$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$39$9$1$0(vz3 vz3Var) {
        BackStackExtensionsKt.safeRemoveLast(vz3Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$40(AppNavViewModel appNavViewModel, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        AppNavScreen(appNavViewModel, function0, function02, function03, function04, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean AppNavScreen$lambda$5(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AppNavScreen$lambda$6(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$7$0(AppNavViewModel appNavViewModel, vz3 vz3Var, String str) {
        str.getClass();
        if (appNavViewModel.isMonetizationEnabled() && !(CollectionsKt.m14765V(vz3Var) instanceof AppRoute.SignedInRoute.PlanRoute)) {
            vz3Var.m20329a(new AppRoute.SignedInRoute.PlanRoute(str, false, 0L, 6, (DefaultConstructorMarker) null));
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavScreen$lambda$8$0(AppNavViewModel appNavViewModel, vz3 vz3Var, PlanPageRequest planPageRequest) {
        planPageRequest.getClass();
        if (appNavViewModel.isMonetizationEnabled()) {
            AppRoute.SignedInRoute.PlanRoute planRoute = new AppRoute.SignedInRoute.PlanRoute(planPageRequest.getSource(), planPageRequest.getAutoOpenPaywall(), System.nanoTime());
            if (CollectionsKt.m14765V(vz3Var) instanceof AppRoute.SignedInRoute.PlanRoute) {
            } else {
                vz3Var.m20329a(planRoute);
            }
        }
        return Unit.f27308a;
    }

    private static final void startGhostGuide(Context context) {
        context.startActivity(AccessibilitySettingsPipActivity.INSTANCE.newIntent(context, AccessibilitySettingsPipActivity.PipContentMode.GHOST_GUIDE, (GhostKind) AccessibilityHealthState.INSTANCE.getSurfacedGhostKind().getValue()));
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel$handleAuthDeepLink$2.java =====
package com.wispr.flowapp.navigation;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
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
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavViewModel$handleAuthDeepLink$2", m19201f = "AppNavViewModel.kt", m19202l = {RCHTTPStatusCodes.BAD_REQUEST}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavViewModel$handleAuthDeepLink$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ String $accessToken;
    final /* synthetic */ AbstractC1719c $provider;
    final /* synthetic */ String $refreshToken;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppNavViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavViewModel$handleAuthDeepLink$2(AppNavViewModel appNavViewModel, String str, String str2, AbstractC1719c abstractC1719c, nv0<? super AppNavViewModel$handleAuthDeepLink$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = appNavViewModel;
        this.$accessToken = str;
        this.$refreshToken = str2;
        this.$provider = abstractC1719c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppNavViewModel$handleAuthDeepLink$2 appNavViewModel$handleAuthDeepLink$2 = new AppNavViewModel$handleAuthDeepLink$2(this.this$0, this.$accessToken, this.$refreshToken, this.$provider, nv0Var);
        appNavViewModel$handleAuthDeepLink$2.L$0 = obj;
        return appNavViewModel$handleAuthDeepLink$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavViewModel$handleAuthDeepLink$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
                String str = this.$accessToken;
                String str2 = this.$refreshToken;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (authenticatorRepository.m5148y0(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "#auth client setup starting for successful " + this.$provider + " authentication");
            mutableStateFlow2 = this.this$0._isResolvingAuthDeepLink;
            mutableStateFlow2.setValue(Boolean.FALSE);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutableStateFlow = this.this$0._isResolvingAuthDeepLink;
            mutableStateFlow.setValue(Boolean.FALSE);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel$handleAuthDeepLink$route$4.java =====
package com.wispr.flowapp.navigation;

import com.wispr.auth.AuthenticatorRepository;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.C2213cu;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppNavViewModel$handleAuthDeepLink$route$4 extends FunctionReferenceImpl implements Function1<C2213cu, Boolean> {
    public AppNavViewModel$handleAuthDeepLink$route$4(Object obj) {
        super(1, obj, AuthenticatorRepository.class, "onAuthErrorLinkReceived", "onAuthErrorLinkReceived(Lcom/wispr/auth/AuthErrorLink;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C2213cu c2213cu) {
        c2213cu.getClass();
        return Boolean.valueOf(((AuthenticatorRepository) this.receiver).m5103F0(c2213cu));
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel$handleAuthDeepLink$route$5.java =====
package com.wispr.flowapp.navigation;

import com.wispr.data.auth.AuthSessionStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppNavViewModel$handleAuthDeepLink$route$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public AppNavViewModel$handleAuthDeepLink$route$5(Object obj) {
        super(0, obj, AuthSessionStore.class, "clear", "clear()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m22768invoke() {
        ((AuthSessionStore) this.receiver).m5761c();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m22768invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel$signOut$1.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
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
@sz0(m19200c = "com.wispr.flowapp.navigation.AppNavViewModel$signOut$1", m19201f = "AppNavViewModel.kt", m19202l = {518}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppNavViewModel$signOut$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppNavViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavViewModel$signOut$1(AppNavViewModel appNavViewModel, nv0<? super AppNavViewModel$signOut$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = appNavViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppNavViewModel$signOut$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppNavViewModel$signOut$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnalyticsInteractor analyticsInteractor;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AuthenticatorRepository authenticatorRepository = this.this$0.authenticatorRepository;
            this.label = 1;
            if (AuthenticatorRepository.m5062e1(authenticatorRepository, false, this, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        analyticsInteractor = this.this$0.analyticsInteractor;
        analyticsInteractor.reset();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel.java =====
package com.wispr.flowapp.navigation;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AbstractC1719c;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.workos.WorkOsAuthClient;
import com.wispr.data.auth.AuthSessionStore;
import com.wispr.data.experiment.GhostUpdateArm;
import com.wispr.data.flowbar.AccessibilityHealthState;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry;
import com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetryKt;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.flowapp.service.MainServiceWatchdog;
import com.wispr.flowapp.update.InAppUpdateGate;
import com.wispr.flowapp.update.InAppUpdateState;
import com.wispr.flowapp.update.UpdateGateDecision;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.LinkedInModelsKt;
import com.wispr.p010ui.auth.browser.AuthTabLauncher;
import com.wispr.p010ui.onboarding.order.OnboardingIntroPreLoginStepOrder;
import com.wispr.p010ui.onboarding.order.OnboardingStepOrder;
import com.wispr.p010ui.onboarding.repository.OnboardingRepository;
import com.wispr.p010ui.valueprop.ValuePropInteractor;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.DictationStateManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.AbstractC2387g;
import p000.AbstractC3388l8;
import p000.AbstractC3907yg;
import p000.C2392g4;
import p000.C2467i5;
import p000.C2471i9;
import p000.C3421m4;
import p000.C3838wn;
import p000.InterfaceC3808vu;
import p000.bn3;
import p000.cn3;
import p000.db0;
import p000.f35;
import p000.fm1;
import p000.fp6;
import p000.l61;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.rb5;
import p000.sx2;
import p000.sz0;
import p000.ts2;
import p000.u55;

@Metadata(m14735d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ª\u00012\u00020\u0001:\u0002ª\u0001B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010*J\u0015\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020(2\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020,¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020(¢\u0006\u0004\b5\u0010*J\r\u00106\u001a\u00020(¢\u0006\u0004\b6\u0010*J\r\u00107\u001a\u00020(¢\u0006\u0004\b7\u0010*J\r\u00108\u001a\u00020,¢\u0006\u0004\b8\u00109J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\r\u0010>\u001a\u00020=¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020,¢\u0006\u0004\b@\u00109J\r\u0010A\u001a\u00020,¢\u0006\u0004\bA\u00109J\r\u0010B\u001a\u00020(¢\u0006\u0004\bB\u0010*J\r\u0010C\u001a\u00020,¢\u0006\u0004\bC\u00109J\r\u0010D\u001a\u00020,¢\u0006\u0004\bD\u00109J\u0015\u0010G\u001a\u00020(2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020(¢\u0006\u0004\bI\u0010*J\r\u0010J\u001a\u00020(¢\u0006\u0004\bJ\u0010*J\r\u0010L\u001a\u00020K¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020(H\u0007¢\u0006\u0004\bN\u0010*J\u001d\u0010R\u001a\u00020(2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0007¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020(2\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020(¢\u0006\u0004\b[\u0010*J\u000f\u0010\\\u001a\u00020(H\u0014¢\u0006\u0004\b\\\u0010*J\u0015\u0010_\u001a\u0004\u0018\u00010^*\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020(2\u0006\u0010a\u001a\u00020]H\u0002¢\u0006\u0004\bb\u0010cJ\u0013\u0010d\u001a\u00020,*\u00020]H\u0002¢\u0006\u0004\bd\u0010eJ\u0013\u0010f\u001a\u00020,*\u00020]H\u0002¢\u0006\u0004\bf\u0010eJ\u0013\u0010g\u001a\u00020,*\u00020]H\u0002¢\u0006\u0004\bg\u0010eJ\u0017\u0010h\u001a\u00020(2\u0006\u0010a\u001a\u00020]H\u0002¢\u0006\u0004\bh\u0010cJ\u0017\u0010i\u001a\u00020(2\u0006\u0010a\u001a\u00020]H\u0002¢\u0006\u0004\bi\u0010cJ\u0011\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020,H\u0002¢\u0006\u0004\bm\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010nR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010oR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010pR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010qR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010sR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010tR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010uR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010vR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010wR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010xR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010yR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010zR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010{R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010|R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010}R$\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u007f0~8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u0086\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020:\u0018\u00010\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R+\u0010\u0088\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020:\u0018\u00010\u0085\u00010~8\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0006\b\u0089\u0001\u0010\u0083\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020,0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0087\u0001R\"\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020,0~8\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0081\u0001\u001a\u0006\b\u0090\u0001\u0010\u0083\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R#\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R$\u0010\u0099\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0~8\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0081\u0001\u001a\u0006\b\u009a\u0001\u0010\u0083\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0093\u0001R#\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0096\u0001\u001a\u0006\b\u009d\u0001\u0010\u0098\u0001R\u001b\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010~8F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010\u0083\u0001R\u001b\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020(0¡\u00018F¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020,0~8F¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u0083\u0001R\u001b\u0010©\u0001\u001a\t\u0012\u0005\u0012\u00030§\u00010~8F¢\u0006\b\u001a\u0006\b¨\u0001\u0010\u0083\u0001¨\u0006«\u0001"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppNavViewModel;", "Lyg;", "Landroid/app/Application;", MainServiceWatchdog.SOURCE_APPLICATION, "Lcom/wispr/flowapp/navigation/AppNavInteractor;", "appNavInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lrb5;", "savedStateHandle", "Lcom/wispr/data/auth/AuthSessionStore;", "authSessionStore", "Lcom/wispr/ui/onboarding/repository/OnboardingRepository;", "onboardingRepository", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "onboardingStepOrder", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/ui/valueprop/ValuePropInteractor;", "valuePropInteractor", "Lcom/wispr/linkedin/LinkedInConnectManager;", "linkedInConnectManager", "Lcom/wispr/flowapp/update/InAppUpdateGate;", "inAppUpdateGate", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "Lcom/wispr/payment/MonetizationGate;", "monetizationGate", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "purchaseInteractor", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;", "weeklyWordLimitsEnrollment", "Lcom/wispr/data/styles/StylesInteractor;", "stylesInteractor", "Lts2;", "ipBlockStateRepository", "<init>", "(Landroid/app/Application;Lcom/wispr/flowapp/navigation/AppNavInteractor;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/auth/AuthenticatorRepository;Lrb5;Lcom/wispr/data/auth/AuthSessionStore;Lcom/wispr/ui/onboarding/repository/OnboardingRepository;Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/ui/valueprop/ValuePropInteractor;Lcom/wispr/linkedin/LinkedInConnectManager;Lcom/wispr/flowapp/update/InAppUpdateGate;Lcom/wispr/transcription/DictationStateManager;Lcom/wispr/payment/MonetizationGate;Lcom/wispr/payment/interactor/PurchaseInteractor;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;Lcom/wispr/data/styles/StylesInteractor;Lts2;)V", "", "consumePendingDeepLinkBackStack", "()V", "onActivityCreated", "", "isEnabled", "onAccessibilityServiceForegroundCheck", "(Z)Z", "Landroid/content/Intent;", "intent", "restoredLaunch", "handleDeepLink", "(Landroid/content/Intent;Z)V", "onReturnedToForeground", "signOut", "setOnboardingCompleted", PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, "()Z", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "getDefaultSignedInRoute", "()Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "getDefaultSignedOutRoute", "()Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "isWisprFlowUser", "isOnboardingIntroPreLoginEnabled", "testResetOnboarding", "shouldForceUpdate", "isMonetizationEnabled", "Lcom/wispr/flowapp/navigation/PlanPageRequest;", "request", "onPlanPageRequested", "(Lcom/wispr/flowapp/navigation/PlanPageRequest;)V", "onPlanPageRequestConsumed", "onReviewNotificationTapped", "Lcom/wispr/data/experiment/GhostUpdateArm;", "ghostUpdateArm", "()Lcom/wispr/data/experiment/GhostUpdateArm;", "checkInAppUpdateForGhost", "Ll8;", "Ljq2;", "launcher", "startInAppUpdate", "(Ll8;)V", "", "resultCode", "onInAppUpdateFlowResult", "(I)V", "Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "completeInAppUpdateIfReady", "()Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "onGhostUpdateActionTapped", "onCleared", "Landroid/net/Uri;", "Lcom/wispr/auth/c;", "toAuthProvider", "(Landroid/net/Uri;)Lcom/wispr/auth/c;", "data", "handleAuthDeepLink", "(Landroid/net/Uri;)V", "isAuthDeepLink", "(Landroid/net/Uri;)Z", "isMarketingRedirectDeepLink", "isLinkedInConnectDeepLink", "handleLinkedInConnectDeepLink", "handleMarketingRedirectDeepLink", "Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$RecentExitReason;", "recentAccessibilityExitReason", "()Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$RecentExitReason;", "surfacedGhost", "Lcom/wispr/flowapp/navigation/AppNavInteractor;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lrb5;", "Lcom/wispr/data/auth/AuthSessionStore;", "Lcom/wispr/ui/onboarding/repository/OnboardingRepository;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/ui/valueprop/ValuePropInteractor;", "Lcom/wispr/linkedin/LinkedInConnectManager;", "Lcom/wispr/flowapp/update/InAppUpdateGate;", "Lcom/wispr/transcription/DictationStateManager;", "Lcom/wispr/payment/MonetizationGate;", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;", "Lcom/wispr/data/styles/StylesInteractor;", "Lkotlinx/coroutines/flow/StateFlow;", "Lfm1;", "ipBlockStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getIpBlockStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_pendingDeepLinkBackStack", "Lkotlinx/coroutines/flow/MutableStateFlow;", "pendingDeepLinkBackStack", "getPendingDeepLinkBackStack", "handledAuthDeepLink", "Landroid/net/Uri;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "firstAppLaunchEnqueued", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isResolvingAuthDeepLink", "isResolvingAuthDeepLink", "Lkotlinx/coroutines/channels/Channel;", "_reviewNotificationEvent", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/flow/Flow;", "reviewNotificationEvent", "Lkotlinx/coroutines/flow/Flow;", "getReviewNotificationEvent", "()Lkotlinx/coroutines/flow/Flow;", "planPageRequest", "getPlanPageRequest", "_ghostUpdateActionEvent", "ghostUpdateActionEvent", "getGhostUpdateActionEvent", "Lvu;", "getAuthStatusStateFlow", "authStatusStateFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getSessionExpiredEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "sessionExpiredEvent", "getMonetizationEnabledFlow", "monetizationEnabledFlow", "Lcom/wispr/flowapp/update/InAppUpdateState;", "getInAppUpdateState", "inAppUpdateState", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppNavViewModel extends AbstractC3907yg {

    @Deprecated
    public static final String AUTH_ERROR_REASON_PARAMETER = "reason";

    @Deprecated
    public static final String KEY_PLAN_PAGE_REQUEST = "plan_page_request";

    @Deprecated
    public static final String LINKEDIN_CONNECT_PATH_SEGMENT = "connect";

    @Deprecated
    public static final String LINKEDIN_ERROR_PATH_SEGMENT = "error";

    @Deprecated
    public static final String LINKEDIN_SUCCESS_PATH_SEGMENT = "success";
    private final Channel<Unit> _ghostUpdateActionEvent;
    private final MutableStateFlow<Boolean> _isResolvingAuthDeepLink;
    private final MutableStateFlow<List<AppRoute.SignedInRoute>> _pendingDeepLinkBackStack;
    private final Channel<Unit> _reviewNotificationEvent;
    private final AnalyticsInteractor analyticsInteractor;
    private final AppNavInteractor appNavInteractor;
    private final AuthSessionStore authSessionStore;
    private final AuthenticatorRepository authenticatorRepository;
    private final DictationStateManager dictationStateManager;
    private final AtomicBoolean firstAppLaunchEnqueued;
    private final Flow<Unit> ghostUpdateActionEvent;
    private Uri handledAuthDeepLink;
    private final InAppUpdateGate inAppUpdateGate;
    private final StateFlow<fm1> ipBlockStateFlow;
    private final StateFlow<Boolean> isResolvingAuthDeepLink;
    private final LinkedInConnectManager linkedInConnectManager;
    private final MonetizationGate monetizationGate;
    private final OnboardingRepository onboardingRepository;
    private final OnboardingStepOrder onboardingStepOrder;
    private final StateFlow<List<AppRoute.SignedInRoute>> pendingDeepLinkBackStack;
    private final StateFlow<PlanPageRequest> planPageRequest;
    private final PurchaseInteractor purchaseInteractor;
    private final Flow<Unit> reviewNotificationEvent;
    private final rb5 savedStateHandle;
    private final SharedPrefsManager sharedPrefsManager;
    private final StylesInteractor stylesInteractor;
    private final ValuePropInteractor valuePropInteractor;
    private final WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollment;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.navigation.AppNavViewModel$1", m19201f = "AppNavViewModel.kt", m19202l = {638}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.navigation.AppNavViewModel$1 */
    public static final class C18421 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C18421(nv0<? super C18421> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return AppNavViewModel.this.new C18421(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C18421) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = AppNavViewModel.this.authenticatorRepository.m5132g0();
                final AppNavViewModel appNavViewModel = AppNavViewModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.navigation.AppNavViewModel.1.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                            AppNavViewModel.this.onPlanPageRequestConsumed();
                        }
                        if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.a.f40693a)) {
                            AppNavViewModel.this.authenticatorRepository.m5104G0();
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

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthLinkRoute.values().length];
            try {
                iArr[AuthLinkRoute.ERROR_LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthLinkRoute.REPLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthLinkRoute.TOKEN_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNavViewModel(Application application, AppNavInteractor appNavInteractor, AnalyticsInteractor analyticsInteractor, AuthenticatorRepository authenticatorRepository, rb5 rb5Var, AuthSessionStore authSessionStore, OnboardingRepository onboardingRepository, OnboardingStepOrder onboardingStepOrder, SharedPrefsManager sharedPrefsManager, ValuePropInteractor valuePropInteractor, LinkedInConnectManager linkedInConnectManager, InAppUpdateGate inAppUpdateGate, DictationStateManager dictationStateManager, MonetizationGate monetizationGate, PurchaseInteractor purchaseInteractor, WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, StylesInteractor stylesInteractor, ts2 ts2Var) {
        super(application);
        StateFlow<PlanPageRequest> m15459b;
        application.getClass();
        appNavInteractor.getClass();
        analyticsInteractor.getClass();
        authenticatorRepository.getClass();
        rb5Var.getClass();
        authSessionStore.getClass();
        onboardingRepository.getClass();
        onboardingStepOrder.getClass();
        sharedPrefsManager.getClass();
        valuePropInteractor.getClass();
        linkedInConnectManager.getClass();
        inAppUpdateGate.getClass();
        dictationStateManager.getClass();
        monetizationGate.getClass();
        purchaseInteractor.getClass();
        weeklyWordLimitsEnrollmentCoordinator.getClass();
        stylesInteractor.getClass();
        ts2Var.getClass();
        this.appNavInteractor = appNavInteractor;
        this.analyticsInteractor = analyticsInteractor;
        this.authenticatorRepository = authenticatorRepository;
        this.savedStateHandle = rb5Var;
        this.authSessionStore = authSessionStore;
        this.onboardingRepository = onboardingRepository;
        this.onboardingStepOrder = onboardingStepOrder;
        this.sharedPrefsManager = sharedPrefsManager;
        this.valuePropInteractor = valuePropInteractor;
        this.linkedInConnectManager = linkedInConnectManager;
        this.inAppUpdateGate = inAppUpdateGate;
        this.dictationStateManager = dictationStateManager;
        this.monetizationGate = monetizationGate;
        this.purchaseInteractor = purchaseInteractor;
        this.weeklyWordLimitsEnrollment = weeklyWordLimitsEnrollmentCoordinator;
        this.stylesInteractor = stylesInteractor;
        this.ipBlockStateFlow = ts2Var.m19563b();
        MutableStateFlow<List<AppRoute.SignedInRoute>> m15518a = StateFlowKt.m15518a(null);
        this._pendingDeepLinkBackStack = m15518a;
        this.pendingDeepLinkBackStack = FlowKt.m15459b(m15518a);
        this.firstAppLaunchEnqueued = new AtomicBoolean(false);
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(Boolean.FALSE);
        this._isResolvingAuthDeepLink = m15518a2;
        this.isResolvingAuthDeepLink = FlowKt.m15459b(m15518a2);
        BufferedChannel m15428a = ChannelKt.m15428a(-2, 6, null);
        this._reviewNotificationEvent = m15428a;
        this.reviewNotificationEvent = FlowKt.m15452D(m15428a);
        C2471i9 c2471i9 = rb5Var.f36319b;
        boolean containsKey = ((LinkedHashMap) c2471i9.f21334w).containsKey(KEY_PLAN_PAGE_REQUEST);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2471i9.f21331e;
        if (containsKey) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) c2471i9.f21334w;
            Object obj = linkedHashMap2.get(KEY_PLAN_PAGE_REQUEST);
            if (obj == null) {
                if (!linkedHashMap.containsKey(KEY_PLAN_PAGE_REQUEST)) {
                    linkedHashMap.put(KEY_PLAN_PAGE_REQUEST, null);
                }
                obj = StateFlowKt.m15518a(linkedHashMap.get(KEY_PLAN_PAGE_REQUEST));
                linkedHashMap2.put(KEY_PLAN_PAGE_REQUEST, obj);
            }
            m15459b = FlowKt.m15459b((MutableStateFlow) obj);
        } else {
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) c2471i9.f21333v;
            Object obj2 = linkedHashMap3.get(KEY_PLAN_PAGE_REQUEST);
            if (obj2 == null) {
                if (!linkedHashMap.containsKey(KEY_PLAN_PAGE_REQUEST)) {
                    linkedHashMap.put(KEY_PLAN_PAGE_REQUEST, null);
                }
                obj2 = StateFlowKt.m15518a(linkedHashMap.get(KEY_PLAN_PAGE_REQUEST));
                linkedHashMap3.put(KEY_PLAN_PAGE_REQUEST, obj2);
            }
            m15459b = FlowKt.m15459b((MutableStateFlow) obj2);
        }
        this.planPageRequest = m15459b;
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C18421(null), 3);
        BufferedChannel m15428a2 = ChannelKt.m15428a(-2, 6, null);
        this._ghostUpdateActionEvent = m15428a2;
        this.ghostUpdateActionEvent = FlowKt.m15452D(m15428a2);
    }

    private final void handleAuthDeepLink(Uri data) {
        Object m14747a;
        Object m14747a2;
        String path = data.getPath();
        try {
            u55 u55Var = Result.f27295e;
            m14747a = data.getQueryParameterNames();
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        Set set = (Set) m14747a;
        if (set == null) {
            set = EmptySet.f27313d;
        }
        Set set2 = set;
        try {
            m14747a2 = data.getQueryParameter("reason");
        } catch (Throwable th2) {
            u55 u55Var3 = Result.f27295e;
            m14747a2 = AbstractC3244b.m14747a(th2);
        }
        if (m14747a2 instanceof Result.Failure) {
            m14747a2 = null;
        }
        C2392g4 c2392g4 = new C2392g4(11);
        c2392g4.f18749e = data;
        c2392g4.f18750i = this;
        VarHandle.storeStoreFence();
        AppNavViewModel$handleAuthDeepLink$route$4 appNavViewModel$handleAuthDeepLink$route$4 = new AppNavViewModel$handleAuthDeepLink$route$4(this.authenticatorRepository);
        AppNavViewModel$handleAuthDeepLink$route$5 appNavViewModel$handleAuthDeepLink$route$5 = new AppNavViewModel$handleAuthDeepLink$route$5(this.authSessionStore);
        C3838wn c3838wn = new C3838wn(1);
        c3838wn.f41586e = this;
        VarHandle.storeStoreFence();
        int i = WhenMappings.$EnumSwitchMapping$0[AuthLinkRoutingKt.routeAuthLink(path, set2, (String) m14747a2, c2392g4, appNavViewModel$handleAuthDeepLink$route$4, appNavViewModel$handleAuthDeepLink$route$5, c3838wn).ordinal()];
        if (i != 1) {
            if (i == 2) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: ignoring replayed auth deep link");
                return;
            }
            if (i != 3) {
                ra0.m18540d();
                return;
            }
            this.handledAuthDeepLink = data;
            String queryParameter = data.getQueryParameter(WorkOsAuthClient.f12577i);
            String queryParameter2 = data.getQueryParameter("access_token");
            AbstractC1719c authProvider = toAuthProvider(data);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: auth deep link for " + authProvider + ", tokens [REDACTED]");
            if (queryParameter2 == null || queryParameter == null) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: missing tokens in auth deep link", (Throwable) null, 4, (Object) null);
                return;
            }
            this.authSessionStore.m5761c();
            this.authenticatorRepository.m5102E0(authProvider);
            AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
            MapBuilder mapBuilder = new MapBuilder();
            if (authProvider != null) {
                mapBuilder.put(AnalyticsEvent.Property.AUTH_PROVIDER.getKey(), authProvider.getName());
            }
            AnalyticsInteractor.captureWhenReady$default(analyticsInteractor, new AnalyticsEvent.AuthAnalyticsEvent.DeepLinkReceived(mapBuilder.m14824b()), null, null, 6, null);
            this._isResolvingAuthDeepLink.setValue(Boolean.TRUE);
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new AppNavViewModel$handleAuthDeepLink$2(this, queryParameter2, queryParameter, authProvider, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleAuthDeepLink$lambda$2(Uri uri, AppNavViewModel appNavViewModel) {
        return Intrinsics.m14858c(uri, appNavViewModel.handledAuthDeepLink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleAuthDeepLink$lambda$3(AppNavViewModel appNavViewModel, String str) {
        str.getClass();
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(appNavViewModel), db0.m9160j("#auth: auth error link refused (", str, ")"), (Throwable) null, 4, (Object) null);
        AuthSignalTelemetry.f11456a.m5011k(str);
        return Unit.f27308a;
    }

    public static /* synthetic */ void handleDeepLink$default(AppNavViewModel appNavViewModel, Intent intent, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        appNavViewModel.handleDeepLink(intent, z);
    }

    private final void handleLinkedInConnectDeepLink(Uri data) {
        Object m14747a;
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments == null) {
            pathSegments = EmptyList.f27311d;
        }
        String str = (String) CollectionsKt.m14765V(pathSegments);
        if (Intrinsics.m14858c(str, "success")) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: connect callback success");
            LinkedInConnectManager linkedInConnectManager = this.linkedInConnectManager;
            String uri = data.toString();
            uri.getClass();
            linkedInConnectManager.onConnectSuccessDeepLink(uri);
            return;
        }
        if (!Intrinsics.m14858c(str, LINKEDIN_ERROR_PATH_SEGMENT)) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#linkedin: connect callback with no outcome segment, ignoring", (Throwable) null, 4, (Object) null);
            return;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = data.getQueryParameter("reason");
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        String normalizeCallbackFailureReason = LinkedInModelsKt.normalizeCallbackFailureReason((String) (m14747a instanceof Result.Failure ? null : m14747a));
        AbstractC2387g.m11503y("#linkedin: connect callback error reason=", normalizeCallbackFailureReason, KotlinExtensionKt.tag(this));
        LinkedInConnectManager linkedInConnectManager2 = this.linkedInConnectManager;
        String uri2 = data.toString();
        uri2.getClass();
        linkedInConnectManager2.onConnectErrorDeepLink(uri2, normalizeCallbackFailureReason);
    }

    private final void handleMarketingRedirectDeepLink(Uri data) {
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments == null) {
            pathSegments = EmptyList.f27311d;
        }
        List<AppRoute.SignedInRoute> marketingRedirectBackStack = MarketingDeepLinkRoutingKt.marketingRedirectBackStack(pathSegments);
        String tag = KotlinExtensionKt.tag(this);
        ArrayList arrayList = new ArrayList(ok0.m17613p(marketingRedirectBackStack, 10));
        Iterator<T> it = marketingRedirectBackStack.iterator();
        while (it.hasNext()) {
            arrayList.add(f35.f17688a.getOrCreateKotlinClass(((AppRoute.SignedInRoute) it.next()).getClass()).getSimpleName());
        }
        FlowLoggerKt.logd(tag, "#deeplink: marketing redirect segments=" + pathSegments + " -> " + arrayList);
        this._pendingDeepLinkBackStack.setValue(marketingRedirectBackStack);
    }

    private final boolean isAuthDeepLink(Uri uri) {
        String scheme;
        return C3328d.m15207n(uri.getHost(), AuthTabLauncher.AUTH_REDIRECT_HOST, false) && (scheme = uri.getScheme()) != null && C3328d.m15213t(scheme, AuthTabLauncher.AUTH_REDIRECT_SCHEME, false);
    }

    private final boolean isLinkedInConnectDeepLink(Uri uri) {
        String scheme;
        if (C3328d.m15207n(uri.getHost(), MarketingDeepLinkRoutingKt.DEEP_LINK_PAGE_LINKEDIN, false) && (scheme = uri.getScheme()) != null && C3328d.m15213t(scheme, AuthTabLauncher.AUTH_REDIRECT_SCHEME, false)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                pathSegments = EmptyList.f27311d;
            }
            if (Intrinsics.m14858c(CollectionsKt.firstOrNull(pathSegments), "connect")) {
                return true;
            }
        }
        return false;
    }

    private final boolean isMarketingRedirectDeepLink(Uri uri) {
        String scheme;
        return C3328d.m15207n(uri.getHost(), "open", false) && (scheme = uri.getScheme()) != null && C3328d.m15213t(scheme, AuthTabLauncher.AUTH_REDIRECT_SCHEME, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAccessibilityServiceForegroundCheck$lambda$0$0(SharedPreferences.Editor editor) {
        editor.getClass();
        editor.remove(AccessibilityServiceTerminationTelemetry.Prefs.LAST_EXIT_REASON_CODE);
        editor.remove(AccessibilityServiceTerminationTelemetry.Prefs.LAST_EXIT_REASON_TIMESTAMP);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0$0(AppNavViewModel appNavViewModel) {
        appNavViewModel.appNavInteractor.setFirstAppLaunchCaptured(true);
        return Unit.f27308a;
    }

    private final AccessibilityServiceTerminationTelemetry.RecentExitReason recentAccessibilityExitReason() {
        if (!this.sharedPrefsManager.contains(AccessibilityServiceTerminationTelemetry.Prefs.LAST_EXIT_REASON_CODE)) {
            return null;
        }
        int int$default = SharedPrefsManager.getInt$default(this.sharedPrefsManager, AccessibilityServiceTerminationTelemetry.Prefs.LAST_EXIT_REASON_CODE, 0, 2, null);
        long j = this.sharedPrefsManager.getLong(AccessibilityServiceTerminationTelemetry.Prefs.LAST_EXIT_REASON_TIMESTAMP, 0L);
        if (j <= 0) {
            return null;
        }
        return new AccessibilityServiceTerminationTelemetry.RecentExitReason(int$default, j);
    }

    private final boolean surfacedGhost() {
        return AccessibilityHealthState.INSTANCE.getSurfacedGhostKind().getValue() != GhostKind.None;
    }

    private final AbstractC1719c toAuthProvider(Uri uri) {
        Regex regex = new Regex("auth/(.*?)/success");
        String uri2 = uri.toString();
        uri2.getClass();
        cn3 m15154a = Regex.m15154a(regex, uri2);
        String str = m15154a != null ? (String) ((bn3) m15154a.mo3144b()).get(1) : null;
        if (str != null) {
            return AbstractC1719c.INSTANCE.m5209a(str);
        }
        return null;
    }

    public final void checkInAppUpdateForGhost() {
        InAppUpdateGate.check$default(this.inAppUpdateGate, this.analyticsInteractor.resolveGhostUpdate(), surfacedGhost(), null, 4, null);
    }

    public final UpdateGateDecision.Completion completeInAppUpdateIfReady() {
        return this.inAppUpdateGate.completeUpdate(this.dictationStateManager.isActive());
    }

    public final void consumePendingDeepLinkBackStack() {
        this._pendingDeepLinkBackStack.setValue(null);
    }

    public final StateFlow<InterfaceC3808vu> getAuthStatusStateFlow() {
        return this.authenticatorRepository.m5132g0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AppRoute.SignedInRoute getDefaultSignedInRoute() {
        if (!isOnboardingCompleted()) {
            return AppRoute.SignedInRoute.OnboardingRoute.INSTANCE;
        }
        return new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public final AppRoute.AuthRoute getDefaultSignedOutRoute() {
        return !this.valuePropInteractor.didReadValueProp() ? AppRoute.AuthRoute.ValuePropRoute.INSTANCE : (!isOnboardingIntroPreLoginEnabled() || this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_EDUCATE_WHAT_IS_FLOW_COMPLETED, false)) ? AppRoute.AuthRoute.SignUpRoute.INSTANCE : AppRoute.AuthRoute.EducateWhatIsFlowRoute.INSTANCE;
    }

    public final Flow<Unit> getGhostUpdateActionEvent() {
        return this.ghostUpdateActionEvent;
    }

    public final StateFlow<InAppUpdateState> getInAppUpdateState() {
        return this.inAppUpdateGate.getState();
    }

    public final StateFlow<fm1> getIpBlockStateFlow() {
        return this.ipBlockStateFlow;
    }

    public final StateFlow<Boolean> getMonetizationEnabledFlow() {
        return this.monetizationGate.isEnabledFlow();
    }

    public final StateFlow<List<AppRoute.SignedInRoute>> getPendingDeepLinkBackStack() {
        return this.pendingDeepLinkBackStack;
    }

    public final StateFlow<PlanPageRequest> getPlanPageRequest() {
        return this.planPageRequest;
    }

    public final Flow<Unit> getReviewNotificationEvent() {
        return this.reviewNotificationEvent;
    }

    public final SharedFlow<Unit> getSessionExpiredEvent() {
        return this.authenticatorRepository.m5140o0();
    }

    public final GhostUpdateArm ghostUpdateArm() {
        return GhostUpdateArm.INSTANCE.fromVariant(this.analyticsInteractor.peekGhostUpdate().getVariant());
    }

    public final void handleDeepLink(Intent intent, boolean restoredLaunch) {
        intent.getClass();
        Uri data = intent.getData();
        if (data == null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "#auth: no data in the intent", (Throwable) null, 4, (Object) null);
            return;
        }
        if (Intrinsics.m14858c(intent.getAction(), "android.intent.action.VIEW")) {
            if (isAuthDeepLink(data)) {
                if (restoredLaunch) {
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#auth: ignoring the auth link a restored activity relaunched with");
                    return;
                } else {
                    handleAuthDeepLink(data);
                    return;
                }
            }
            if (isLinkedInConnectDeepLink(data)) {
                handleLinkedInConnectDeepLink(data);
            } else if (isMarketingRedirectDeepLink(data)) {
                handleMarketingRedirectDeepLink(data);
            } else {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("#auth: unhandled deeplink ", data.getScheme(), "://", data.getHost()), (Throwable) null, 4, (Object) null);
            }
        }
    }

    public final boolean isMonetizationEnabled() {
        return this.monetizationGate.isEnabled();
    }

    public final boolean isOnboardingCompleted() {
        String m5142q0 = this.authenticatorRepository.m5142q0();
        return m5142q0 != null ? this.sharedPrefsManager.getBooleanForUser(m5142q0, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false) : this.onboardingRepository.isOnboardingCompleted();
    }

    public final boolean isOnboardingIntroPreLoginEnabled() {
        return Intrinsics.m14858c(this.onboardingStepOrder.getIdentity(), OnboardingIntroPreLoginStepOrder.IDENTITY);
    }

    public final StateFlow<Boolean> isResolvingAuthDeepLink() {
        return this.isResolvingAuthDeepLink;
    }

    public final boolean isWisprFlowUser() {
        return this.analyticsInteractor.isWisprFlowUser();
    }

    public final boolean onAccessibilityServiceForegroundCheck(boolean isEnabled) {
        String string$default = SharedPrefsManager.getString$default(this.sharedPrefsManager, AccessibilityServiceTerminationTelemetry.Prefs.LAST_KNOWN_SERVICE_ENABLED, null, 2, null);
        Boolean m15187f0 = string$default != null ? StringsKt.m15187f0(string$default) : null;
        AccessibilityServiceTerminationTelemetry.LastAppContext loadFromPrefs = AccessibilityServiceTerminationTelemetry.LastAppContext.INSTANCE.loadFromPrefs(this.sharedPrefsManager);
        AccessibilityServiceTerminationTelemetry accessibilityServiceTerminationTelemetry = AccessibilityServiceTerminationTelemetry.INSTANCE;
        AccessibilityServiceTerminationTelemetry.PermissionChange permissionChangeForStateTransition$default = AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition$default(accessibilityServiceTerminationTelemetry, m15187f0, isEnabled, recentAccessibilityExitReason(), 0L, 8, null);
        if (permissionChangeForStateTransition$default != null) {
            LinkedHashMap m14850r = C3248c.m14850r(accessibilityServiceTerminationTelemetry.buildPermissionChangeEventProperties(loadFromPrefs, permissionChangeForStateTransition$default, "app_foreground_check"));
            AccessibilityServiceTerminationTelemetryKt.addDeviceProperties(m14850r);
            AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.DiagnosticsEvent.AccessibilityPermissionChanged(m14850r), null, null, null, null, 30, null);
            SharedPrefsManager.edit$default(this.sharedPrefsManager, false, new C3421m4(27), 1, null);
        }
        boolean shouldCaptureDisabledTransition = accessibilityServiceTerminationTelemetry.shouldCaptureDisabledTransition(m15187f0, isEnabled);
        if (shouldCaptureDisabledTransition) {
            if (permissionChangeForStateTransition$default == null) {
                ra0.m18545j("Disabled transition requires a resolved permission change");
                return false;
            }
            LinkedHashMap m14850r2 = C3248c.m14850r(accessibilityServiceTerminationTelemetry.buildDisabledEventProperties(loadFromPrefs, "app_foreground_check", permissionChangeForStateTransition$default));
            AccessibilityServiceTerminationTelemetryKt.addDeviceProperties(m14850r2);
            AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.DiagnosticsEvent.AccessibilityServiceTerminated(m14850r2), null, null, null, null, 30, null);
        }
        this.sharedPrefsManager.putString(AccessibilityServiceTerminationTelemetry.Prefs.LAST_KNOWN_SERVICE_ENABLED, String.valueOf(isEnabled), true);
        return shouldCaptureDisabledTransition;
    }

    public final void onActivityCreated() {
        this.authenticatorRepository.m5100C0();
        synchronized (this) {
            if (!this.appNavInteractor.getFirstAppLaunchCaptured() && this.firstAppLaunchEnqueued.compareAndSet(false, true)) {
                AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
                AnalyticsEvent.AppEvent.FirstAppLaunch firstAppLaunch = AnalyticsEvent.AppEvent.FirstAppLaunch.INSTANCE;
                C2467i5 c2467i5 = new C2467i5(5);
                c2467i5.f21241e = this;
                VarHandle.storeStoreFence();
                if (!AnalyticsInteractor.captureWhenReady$default(analyticsInteractor, firstAppLaunch, null, c2467i5, 2, null)) {
                    this.firstAppLaunchEnqueued.set(false);
                }
            }
        }
    }

    @Override // p000.dp6
    public void onCleared() {
        super.onCleared();
        this._ghostUpdateActionEvent.mo12713k(null);
        this._reviewNotificationEvent.mo12713k(null);
    }

    public final void onGhostUpdateActionTapped() {
        Object mo12711d = this._ghostUpdateActionEvent.mo12711d(Unit.f27308a);
        if (mo12711d instanceof ChannelResult.Failed) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19185q("ghost update tap dropped: channel trySend failed (closed=", ")", mo12711d instanceof ChannelResult.Closed), (Throwable) null, 4, (Object) null);
        }
    }

    public final void onInAppUpdateFlowResult(int resultCode) {
        this.inAppUpdateGate.onFlowResult(resultCode);
    }

    public final void onPlanPageRequestConsumed() {
        this.savedStateHandle.m18611a(null);
    }

    public final void onPlanPageRequested(PlanPageRequest request) {
        request.getClass();
        this.savedStateHandle.m18611a(request);
    }

    public final void onReturnedToForeground() {
        this.linkedInConnectManager.onReturnedToForeground();
        this.purchaseInteractor.onAppForegrounded();
        this.stylesInteractor.onAppForegrounded();
    }

    public final void onReviewNotificationTapped() {
        Object mo12711d = this._reviewNotificationEvent.mo12711d(Unit.f27308a);
        if (mo12711d instanceof ChannelResult.Failed) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19185q("review-nudge tap dropped: channel trySend failed (closed=", ")", mo12711d instanceof ChannelResult.Closed), (Throwable) null, 4, (Object) null);
        }
    }

    public final void setOnboardingCompleted() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingComplete.INSTANCE, null, null, null, null, 30, null);
        this.analyticsInteractor.disableFeatureFlagTracking();
        this.analyticsInteractor.stopSessionReplay();
        this.onboardingRepository.setOnboardingCompleted();
        this.weeklyWordLimitsEnrollment.onOnboardingCompleted();
    }

    public final boolean shouldForceUpdate() {
        return this.analyticsInteractor.shouldForceUpdate();
    }

    public final void signOut() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new AppNavViewModel$signOut$1(this, null), 3);
    }

    public final void startInAppUpdate(AbstractC3388l8 launcher) {
        launcher.getClass();
        if (UpdateGateDecision.INSTANCE.allowsStart(ghostUpdateArm(), surfacedGhost(), (InAppUpdateState) this.inAppUpdateGate.getState().getValue())) {
            this.inAppUpdateGate.startFlexibleFlow(launcher);
        } else {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "in-app update start refused: no ghost surface offers it", (Throwable) null, 4, (Object) null);
        }
    }

    public final void testResetOnboarding() {
        this.analyticsInteractor.testResetOnboarding();
        this.onboardingRepository.testResetOnboarding();
        this.analyticsInteractor.enableFeatureFlagTracking();
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppNavViewModel$Companion;", "", "<init>", "()V", "KEY_PLAN_PAGE_REQUEST", "", "LINKEDIN_SUCCESS_PATH_SEGMENT", "LINKEDIN_ERROR_PATH_SEGMENT", "LINKEDIN_CONNECT_PATH_SEGMENT", "AUTH_ERROR_REASON_PARAMETER", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel_Factory.java =====
package com.wispr.flowapp.navigation;

import android.app.Application;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.auth.AuthSessionStore;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.styles.StylesInteractor;
import com.wispr.flowapp.update.InAppUpdateGate;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.p010ui.onboarding.order.OnboardingStepOrder;
import com.wispr.p010ui.onboarding.repository.OnboardingRepository;
import com.wispr.p010ui.valueprop.ValuePropInteractor;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator;
import com.wispr.transcription.DictationStateManager;
import p000.rb5;
import p000.ts2;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AppNavViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 appNavInteractorProvider;
    private final xw4 applicationProvider;
    private final xw4 authSessionStoreProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 dictationStateManagerProvider;
    private final xw4 inAppUpdateGateProvider;
    private final xw4 ipBlockStateRepositoryProvider;
    private final xw4 linkedInConnectManagerProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 onboardingRepositoryProvider;
    private final xw4 onboardingStepOrderProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 savedStateHandleProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 stylesInteractorProvider;
    private final xw4 valuePropInteractorProvider;
    private final xw4 weeklyWordLimitsEnrollmentProvider;

    private AppNavViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12, xw4 xw4Var13, xw4 xw4Var14, xw4 xw4Var15, xw4 xw4Var16, xw4 xw4Var17, xw4 xw4Var18) {
        this.applicationProvider = xw4Var;
        this.appNavInteractorProvider = xw4Var2;
        this.analyticsInteractorProvider = xw4Var3;
        this.authenticatorRepositoryProvider = xw4Var4;
        this.savedStateHandleProvider = xw4Var5;
        this.authSessionStoreProvider = xw4Var6;
        this.onboardingRepositoryProvider = xw4Var7;
        this.onboardingStepOrderProvider = xw4Var8;
        this.sharedPrefsManagerProvider = xw4Var9;
        this.valuePropInteractorProvider = xw4Var10;
        this.linkedInConnectManagerProvider = xw4Var11;
        this.inAppUpdateGateProvider = xw4Var12;
        this.dictationStateManagerProvider = xw4Var13;
        this.monetizationGateProvider = xw4Var14;
        this.purchaseInteractorProvider = xw4Var15;
        this.weeklyWordLimitsEnrollmentProvider = xw4Var16;
        this.stylesInteractorProvider = xw4Var17;
        this.ipBlockStateRepositoryProvider = xw4Var18;
    }

    public static AppNavViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11, xw4 xw4Var12, xw4 xw4Var13, xw4 xw4Var14, xw4 xw4Var15, xw4 xw4Var16, xw4 xw4Var17, xw4 xw4Var18) {
        return new AppNavViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10, xw4Var11, xw4Var12, xw4Var13, xw4Var14, xw4Var15, xw4Var16, xw4Var17, xw4Var18);
    }

    public static AppNavViewModel newInstance(Application application, AppNavInteractor appNavInteractor, AnalyticsInteractor analyticsInteractor, AuthenticatorRepository authenticatorRepository, rb5 rb5Var, AuthSessionStore authSessionStore, OnboardingRepository onboardingRepository, OnboardingStepOrder onboardingStepOrder, SharedPrefsManager sharedPrefsManager, ValuePropInteractor valuePropInteractor, LinkedInConnectManager linkedInConnectManager, InAppUpdateGate inAppUpdateGate, DictationStateManager dictationStateManager, MonetizationGate monetizationGate, PurchaseInteractor purchaseInteractor, WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator, StylesInteractor stylesInteractor, ts2 ts2Var) {
        return new AppNavViewModel(application, appNavInteractor, analyticsInteractor, authenticatorRepository, rb5Var, authSessionStore, onboardingRepository, onboardingStepOrder, sharedPrefsManager, valuePropInteractor, linkedInConnectManager, inAppUpdateGate, dictationStateManager, monetizationGate, purchaseInteractor, weeklyWordLimitsEnrollmentCoordinator, stylesInteractor, ts2Var);
    }

    @Override // p000.yw4
    public AppNavViewModel get() {
        return newInstance((Application) this.applicationProvider.get(), (AppNavInteractor) this.appNavInteractorProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (rb5) this.savedStateHandleProvider.get(), (AuthSessionStore) this.authSessionStoreProvider.get(), (OnboardingRepository) this.onboardingRepositoryProvider.get(), (OnboardingStepOrder) this.onboardingStepOrderProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (ValuePropInteractor) this.valuePropInteractorProvider.get(), (LinkedInConnectManager) this.linkedInConnectManagerProvider.get(), (InAppUpdateGate) this.inAppUpdateGateProvider.get(), (DictationStateManager) this.dictationStateManagerProvider.get(), (MonetizationGate) this.monetizationGateProvider.get(), (PurchaseInteractor) this.purchaseInteractorProvider.get(), (WeeklyWordLimitsEnrollmentCoordinator) this.weeklyWordLimitsEnrollmentProvider.get(), (StylesInteractor) this.stylesInteractorProvider.get(), (ts2) this.ipBlockStateRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel_HiltModules.java =====
package com.wispr.flowapp.navigation;

import p000.dp6;

/* loaded from: classes2.dex */
public final class AppNavViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(AppNavViewModel appNavViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private AppNavViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.flowapp.navigation;

/* loaded from: classes2.dex */
public final class AppNavViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static AppNavViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.navigation.AppNavViewModel";
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppNavViewModel_HiltModules;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AppNavViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {

    public static final class InstanceHolder {
        static final AppNavViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new AppNavViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static AppNavViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AppNavViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.flowapp.navigation;

/* loaded from: classes2.dex */
public final class AppNavViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static AppNavViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.navigation.AppNavViewModel";
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.EmailSignInRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$AuthRoute$EmailSignInRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$AuthRoute$EmailSignInRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$AuthRoute$EmailSignInRoute$$serializer appRoute$AuthRoute$EmailSignInRoute$$serializer = new AppRoute$AuthRoute$EmailSignInRoute$$serializer();
        INSTANCE = appRoute$AuthRoute$EmailSignInRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailSignInRoute", appRoute$AuthRoute$EmailSignInRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$AuthRoute$EmailSignInRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.EmailSignInRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.EmailSignInRoute(i, str, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.EmailSignInRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15646U(serialDescriptor, 0, value.email);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.EmailSignUpRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$AuthRoute$EmailSignUpRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$AuthRoute$EmailSignUpRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$AuthRoute$EmailSignUpRoute$$serializer appRoute$AuthRoute$EmailSignUpRoute$$serializer = new AppRoute$AuthRoute$EmailSignUpRoute$$serializer();
        INSTANCE = appRoute$AuthRoute$EmailSignUpRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailSignUpRoute", appRoute$AuthRoute$EmailSignUpRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$AuthRoute$EmailSignUpRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.EmailSignUpRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.EmailSignUpRoute(i, str, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.EmailSignUpRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15646U(serialDescriptor, 0, value.email);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.ExistingProviderRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$AuthRoute$ExistingProviderRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$AuthRoute$ExistingProviderRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$AuthRoute$ExistingProviderRoute$$serializer appRoute$AuthRoute$ExistingProviderRoute$$serializer = new AppRoute$AuthRoute$ExistingProviderRoute$$serializer();
        INSTANCE = appRoute$AuthRoute$ExistingProviderRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ExistingProviderRoute", appRoute$AuthRoute$ExistingProviderRoute$$serializer, 2);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        pluginGeneratedSerialDescriptor.m15666j("provider", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$AuthRoute$ExistingProviderRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        bw5 bw5Var = bw5.f8215a;
        return new KSerializer[]{bw5Var, bw5Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.ExistingProviderRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else if (mo2763u == 0) {
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i |= 1;
            } else {
                if (mo2763u != 1) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str2 = mo2760a.mo15664r(serialDescriptor, 1);
                i |= 2;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.ExistingProviderRoute(i, str, str2, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.ExistingProviderRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.AuthRoute.ExistingProviderRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer appRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer = new AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer();
        INSTANCE = appRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute", appRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute(i, str, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.VerificationRoute.EmailOtpRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15646U(serialDescriptor, 0, value.email);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.ih5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.np3;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.DashboardRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$DashboardRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$DashboardRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$DashboardRoute$$serializer appRoute$SignedInRoute$DashboardRoute$$serializer = new AppRoute$SignedInRoute$DashboardRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$DashboardRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.DashboardRoute", appRoute$SignedInRoute$DashboardRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j("initialTab", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$DashboardRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{np3.m17095H(bw5.f8215a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.DashboardRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = (String) mo2760a.mo15650a0(serialDescriptor, 0, bw5.f8215a, str);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.DashboardRoute(i, str, (ih5) null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.DashboardRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.SignedInRoute.DashboardRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.cq2;
import p000.ih5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.FeedbackReportRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$FeedbackReportRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$FeedbackReportRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$FeedbackReportRoute$$serializer appRoute$SignedInRoute$FeedbackReportRoute$$serializer = new AppRoute$SignedInRoute$FeedbackReportRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$FeedbackReportRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.FeedbackReportRoute", appRoute$SignedInRoute$FeedbackReportRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j("initialTab", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$FeedbackReportRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{cq2.f15235a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.FeedbackReportRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                i2 = mo2760a.mo15662n(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.FeedbackReportRoute(i, i2, (ih5) null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.FeedbackReportRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.SignedInRoute.FeedbackReportRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.ih5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.LinkedInConnectRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer appRoute$SignedInRoute$LinkedInConnectRoute$$serializer = new AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$LinkedInConnectRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LinkedInConnectRoute", appRoute$SignedInRoute$LinkedInConnectRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j("source", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.LinkedInConnectRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.LinkedInConnectRoute(i, str, (ih5) null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.LinkedInConnectRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.SignedInRoute.LinkedInConnectRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.cq2;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.PersonalizationStepRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer appRoute$SignedInRoute$PersonalizationStepRoute$$serializer = new AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$PersonalizationStepRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.PersonalizationStepRoute", appRoute$SignedInRoute$PersonalizationStepRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j("stepIndex", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{cq2.f15235a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.PersonalizationStepRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                i2 = mo2760a.mo15662n(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.PersonalizationStepRoute(i, i2, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.PersonalizationStepRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15643N(0, value.stepIndex, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.ih5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.uj3;
import p000.vr0;
import p000.z30;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.PlanRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$PlanRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$PlanRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$PlanRoute$$serializer appRoute$SignedInRoute$PlanRoute$$serializer = new AppRoute$SignedInRoute$PlanRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$PlanRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.PlanRoute", appRoute$SignedInRoute$PlanRoute$$serializer, 3);
        pluginGeneratedSerialDescriptor.m15666j("source", false);
        pluginGeneratedSerialDescriptor.m15666j("autoOpenPaywall", true);
        pluginGeneratedSerialDescriptor.m15666j("requestId", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$PlanRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a, z30.f44008a, uj3.f39624a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.PlanRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        int i = 0;
        boolean z = false;
        String str = null;
        long j = 0;
        boolean z2 = true;
        while (z2) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z2 = false;
            } else if (mo2763u == 0) {
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i |= 1;
            } else if (mo2763u == 1) {
                z = mo2760a.mo15648W(serialDescriptor, 1);
                i |= 2;
            } else {
                if (mo2763u != 2) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                j = mo2760a.mo15657i(serialDescriptor, 2);
                i |= 4;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.PlanRoute(i, str, z, j, (ih5) null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.PlanRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.SignedInRoute.PlanRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.SignedInRoute.ReportTranscriptionRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer implements k72 {
    public static final int $stable = 0;
    public static final AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer appRoute$SignedInRoute$ReportTranscriptionRoute$$serializer = new AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer();
        INSTANCE = appRoute$SignedInRoute$ReportTranscriptionRoute$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.ReportTranscriptionRoute", appRoute$SignedInRoute$ReportTranscriptionRoute$$serializer, 1);
        pluginGeneratedSerialDescriptor.m15666j("transcriptId", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.SignedInRoute.ReportTranscriptionRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.SignedInRoute.ReportTranscriptionRoute(i, str, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.SignedInRoute.ReportTranscriptionRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15646U(serialDescriptor, 0, value.transcriptId);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AppRoute.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.p010ui.feedbackreport.FeedbackReportTab;
import java.lang.annotation.Annotation;
import kotlin.C3243a;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000.C3951zn;
import p000.bw5;
import p000.c04;
import p000.db0;
import p000.de4;
import p000.f35;
import p000.g35;
import p000.hh5;
import p000.ih5;
import p000.ke5;
import p000.lp0;
import p000.nz2;
import p000.sx2;
import p000.wm1;
import p000.xp5;
import p000.y63;

@hh5
@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute;", "Lc04;", "Companion", "SplashRoute", "ForceUpdateRoute", "AuthRoute", "SignedInRoute", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$ForceUpdateRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SplashRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface AppRoute extends c04 {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u0000 \r2\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\u000b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018Ê\u0001\u0002\b\u001a¨\u0006\u0019À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "Lcom/wispr/flowapp/navigation/AppRoute;", "ValuePropRoute", "EducateWhatIsFlowRoute", "SignUpRoute", "SsoRoute", "EmailRoute", "EmailSignInRoute", "EmailSignUpRoute", "VerificationRoute", "AuthRecoveryRoute", "ExistingProviderRoute", "IpAllowlistBlockedRoute", "Companion", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EducateWhatIsFlowRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$IpAllowlistBlockedRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$SignUpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$SsoRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ValuePropRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute;", "app", "Lkotlinx/serialization/Serializable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    @hh5
    public interface AuthRoute extends AppRoute {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "ForgotPasswordRoute", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public interface AuthRecoveryRoute extends AuthRoute {

            @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            @hh5
            public static final /* data */ class ForgotPasswordRoute implements AuthRecoveryRoute {
                public static final int $stable = 0;

                /* renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String email;

                public /* synthetic */ ForgotPasswordRoute(int i, String str, ih5 ih5Var) {
                    if (1 == (i & 1)) {
                        this.email = str;
                    } else {
                        de4.m9368H(i, 1, C1843xe8955346.INSTANCE.getDescriptor());
                        throw null;
                    }
                }

                public static /* synthetic */ ForgotPasswordRoute copy$default(ForgotPasswordRoute forgotPasswordRoute, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = forgotPasswordRoute.email;
                    }
                    return forgotPasswordRoute.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getEmail() {
                    return this.email;
                }

                public final ForgotPasswordRoute copy(String email) {
                    email.getClass();
                    return new ForgotPasswordRoute(email);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ForgotPasswordRoute) && Intrinsics.m14858c(this.email, ((ForgotPasswordRoute) other).email);
                }

                public final String getEmail() {
                    return this.email;
                }

                public int hashCode() {
                    return this.email.hashCode();
                }

                public String toString() {
                    return db0.m9160j("ForgotPasswordRoute(email=", this.email, ")");
                }

                @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer serializer() {
                        return C1843xe8955346.INSTANCE;
                    }

                    private Companion() {
                    }
                }

                public ForgotPasswordRoute(String str) {
                    str.getClass();
                    this.email = str;
                }
            }
        }

        @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final KSerializer serializer() {
                g35 g35Var = f35.f17688a;
                return new ke5("com.wispr.flowapp.navigation.AppRoute.AuthRoute", g35Var.getOrCreateKotlinClass(AuthRoute.class), new nz2[]{g35Var.getOrCreateKotlinClass(AuthRecoveryRoute.ForgotPasswordRoute.class), g35Var.getOrCreateKotlinClass(EducateWhatIsFlowRoute.class), g35Var.getOrCreateKotlinClass(EmailRoute.class), g35Var.getOrCreateKotlinClass(EmailSignInRoute.class), g35Var.getOrCreateKotlinClass(EmailSignUpRoute.class), g35Var.getOrCreateKotlinClass(ExistingProviderRoute.class), g35Var.getOrCreateKotlinClass(IpAllowlistBlockedRoute.class), g35Var.getOrCreateKotlinClass(SignUpRoute.class), g35Var.getOrCreateKotlinClass(SsoRoute.class), g35Var.getOrCreateKotlinClass(ValuePropRoute.class), g35Var.getOrCreateKotlinClass(VerificationRoute.EmailOtpRoute.class), g35Var.getOrCreateKotlinClass(VerificationRoute.EmailVerificationRoute.class)}, new KSerializer[]{C1843xe8955346.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", EducateWhatIsFlowRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", EmailRoute.INSTANCE, new Annotation[0]), AppRoute$AuthRoute$EmailSignInRoute$$serializer.INSTANCE, AppRoute$AuthRoute$EmailSignUpRoute$$serializer.INSTANCE, AppRoute$AuthRoute$ExistingProviderRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", IpAllowlistBlockedRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", SignUpRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", SsoRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", ValuePropRoute.INSTANCE, new Annotation[0]), AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.INSTANCE, C1844x2e2a1a39.INSTANCE}, new Annotation[0]);
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EducateWhatIsFlowRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EducateWhatIsFlowRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final EducateWhatIsFlowRoute INSTANCE = new EducateWhatIsFlowRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(0));

            private EducateWhatIsFlowRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EducateWhatIsFlowRoute);
            }

            public int hashCode() {
                return -226912076;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "EducateWhatIsFlowRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class EmailRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final EmailRoute INSTANCE = new EmailRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(1));

            private EmailRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EmailRoute);
            }

            public int hashCode() {
                return 1842778937;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "EmailRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$IpAllowlistBlockedRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class IpAllowlistBlockedRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final IpAllowlistBlockedRoute INSTANCE = new IpAllowlistBlockedRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(2));

            private IpAllowlistBlockedRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof IpAllowlistBlockedRoute);
            }

            public int hashCode() {
                return 937314865;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "IpAllowlistBlockedRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$SignUpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SignUpRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final SignUpRoute INSTANCE = new SignUpRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(3));

            private SignUpRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SignUpRoute);
            }

            public int hashCode() {
                return -1841364411;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "SignUpRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$SsoRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SsoRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final SsoRoute INSTANCE = new SsoRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(4));

            private SsoRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SsoRoute);
            }

            public int hashCode() {
                return -602371162;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "SsoRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ValuePropRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class ValuePropRoute implements AuthRoute {
            public static final int $stable = 0;
            public static final ValuePropRoute INSTANCE = new ValuePropRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(5));

            private ValuePropRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ValuePropRoute);
            }

            public int hashCode() {
                return -361683103;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "ValuePropRoute";
            }
        }

        @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "EmailVerificationRoute", "EmailOtpRoute", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public interface VerificationRoute extends AuthRoute {

            @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            @hh5
            public static final /* data */ class EmailOtpRoute implements VerificationRoute {
                public static final int $stable = 0;

                /* renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String email;

                public /* synthetic */ EmailOtpRoute(int i, String str, ih5 ih5Var) {
                    if (1 == (i & 1)) {
                        this.email = str;
                    } else {
                        de4.m9368H(i, 1, AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.INSTANCE.getDescriptor());
                        throw null;
                    }
                }

                public static /* synthetic */ EmailOtpRoute copy$default(EmailOtpRoute emailOtpRoute, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = emailOtpRoute.email;
                    }
                    return emailOtpRoute.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getEmail() {
                    return this.email;
                }

                public final EmailOtpRoute copy(String email) {
                    email.getClass();
                    return new EmailOtpRoute(email);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof EmailOtpRoute) && Intrinsics.m14858c(this.email, ((EmailOtpRoute) other).email);
                }

                public final String getEmail() {
                    return this.email;
                }

                public int hashCode() {
                    return this.email.hashCode();
                }

                public String toString() {
                    return db0.m9160j("EmailOtpRoute(email=", this.email, ")");
                }

                @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer serializer() {
                        return AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.INSTANCE;
                    }

                    private Companion() {
                    }
                }

                public EmailOtpRoute(String str) {
                    str.getClass();
                    this.email = str;
                }
            }

            @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "userId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "getUserId", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            @hh5
            public static final /* data */ class EmailVerificationRoute implements VerificationRoute {
                public static final int $stable = 0;

                /* renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String email;
                private final String userId;

                public /* synthetic */ EmailVerificationRoute(int i, String str, String str2, ih5 ih5Var) {
                    if (3 != (i & 3)) {
                        de4.m9368H(i, 3, C1844x2e2a1a39.INSTANCE.getDescriptor());
                        throw null;
                    }
                    this.email = str;
                    this.userId = str2;
                }

                public static /* synthetic */ EmailVerificationRoute copy$default(EmailVerificationRoute emailVerificationRoute, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = emailVerificationRoute.email;
                    }
                    if ((i & 2) != 0) {
                        str2 = emailVerificationRoute.userId;
                    }
                    return emailVerificationRoute.copy(str, str2);
                }

                public static final /* synthetic */ void write$Self$app(EmailVerificationRoute self, lp0 output, SerialDescriptor serialDesc) {
                    output.mo15646U(serialDesc, 0, self.email);
                    output.mo15646U(serialDesc, 1, self.userId);
                }

                /* renamed from: component1, reason: from getter */
                public final String getEmail() {
                    return this.email;
                }

                /* renamed from: component2, reason: from getter */
                public final String getUserId() {
                    return this.userId;
                }

                public final EmailVerificationRoute copy(String email, String userId) {
                    email.getClass();
                    userId.getClass();
                    return new EmailVerificationRoute(email, userId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof EmailVerificationRoute)) {
                        return false;
                    }
                    EmailVerificationRoute emailVerificationRoute = (EmailVerificationRoute) other;
                    return Intrinsics.m14858c(this.email, emailVerificationRoute.email) && Intrinsics.m14858c(this.userId, emailVerificationRoute.userId);
                }

                public final String getEmail() {
                    return this.email;
                }

                public final String getUserId() {
                    return this.userId;
                }

                public int hashCode() {
                    return this.userId.hashCode() + (this.email.hashCode() * 31);
                }

                public String toString() {
                    return db0.m9161k("EmailVerificationRoute(email=", this.email, ", userId=", this.userId, ")");
                }

                @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer serializer() {
                        return C1844x2e2a1a39.INSTANCE;
                    }

                    private Companion() {
                    }
                }

                public EmailVerificationRoute(String str, String str2) {
                    str.getClass();
                    str2.getClass();
                    this.email = str;
                    this.userId = str2;
                }
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class EmailSignInRoute implements AuthRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String email;

            public /* synthetic */ EmailSignInRoute(int i, String str, ih5 ih5Var) {
                if (1 == (i & 1)) {
                    this.email = str;
                } else {
                    de4.m9368H(i, 1, AppRoute$AuthRoute$EmailSignInRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
            }

            public static /* synthetic */ EmailSignInRoute copy$default(EmailSignInRoute emailSignInRoute, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = emailSignInRoute.email;
                }
                return emailSignInRoute.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            public final EmailSignInRoute copy(String email) {
                email.getClass();
                return new EmailSignInRoute(email);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EmailSignInRoute) && Intrinsics.m14858c(this.email, ((EmailSignInRoute) other).email);
            }

            public final String getEmail() {
                return this.email;
            }

            public int hashCode() {
                return this.email.hashCode();
            }

            public String toString() {
                return db0.m9160j("EmailSignInRoute(email=", this.email, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignInRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$AuthRoute$EmailSignInRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public EmailSignInRoute(String str) {
                str.getClass();
                this.email = str;
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class EmailSignUpRoute implements AuthRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String email;

            public /* synthetic */ EmailSignUpRoute(int i, String str, ih5 ih5Var) {
                if (1 == (i & 1)) {
                    this.email = str;
                } else {
                    de4.m9368H(i, 1, AppRoute$AuthRoute$EmailSignUpRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
            }

            public static /* synthetic */ EmailSignUpRoute copy$default(EmailSignUpRoute emailSignUpRoute, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = emailSignUpRoute.email;
                }
                return emailSignUpRoute.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            public final EmailSignUpRoute copy(String email) {
                email.getClass();
                return new EmailSignUpRoute(email);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EmailSignUpRoute) && Intrinsics.m14858c(this.email, ((EmailSignUpRoute) other).email);
            }

            public final String getEmail() {
                return this.email;
            }

            public int hashCode() {
                return this.email.hashCode();
            }

            public String toString() {
                return db0.m9160j("EmailSignUpRoute(email=", this.email, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$EmailSignUpRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$AuthRoute$EmailSignUpRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public EmailSignUpRoute(String str) {
                str.getClass();
                this.email = str;
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute;", "", CustomerIoInteractor.TRAIT_EMAIL, "provider", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmail", "getProvider", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class ExistingProviderRoute implements AuthRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String email;
            private final String provider;

            public /* synthetic */ ExistingProviderRoute(int i, String str, String str2, ih5 ih5Var) {
                if (3 != (i & 3)) {
                    de4.m9368H(i, 3, AppRoute$AuthRoute$ExistingProviderRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
                this.email = str;
                this.provider = str2;
            }

            public static /* synthetic */ ExistingProviderRoute copy$default(ExistingProviderRoute existingProviderRoute, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = existingProviderRoute.email;
                }
                if ((i & 2) != 0) {
                    str2 = existingProviderRoute.provider;
                }
                return existingProviderRoute.copy(str, str2);
            }

            public static final /* synthetic */ void write$Self$app(ExistingProviderRoute self, lp0 output, SerialDescriptor serialDesc) {
                output.mo15646U(serialDesc, 0, self.email);
                output.mo15646U(serialDesc, 1, self.provider);
            }

            /* renamed from: component1, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            /* renamed from: component2, reason: from getter */
            public final String getProvider() {
                return this.provider;
            }

            public final ExistingProviderRoute copy(String email, String provider) {
                email.getClass();
                provider.getClass();
                return new ExistingProviderRoute(email, provider);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExistingProviderRoute)) {
                    return false;
                }
                ExistingProviderRoute existingProviderRoute = (ExistingProviderRoute) other;
                return Intrinsics.m14858c(this.email, existingProviderRoute.email) && Intrinsics.m14858c(this.provider, existingProviderRoute.provider);
            }

            public final String getEmail() {
                return this.email;
            }

            public final String getProvider() {
                return this.provider;
            }

            public int hashCode() {
                return this.provider.hashCode() + (this.email.hashCode() * 31);
            }

            public String toString() {
                return db0.m9161k("ExistingProviderRoute(email=", this.email, ", provider=", this.provider, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$ExistingProviderRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$AuthRoute$ExistingProviderRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public ExistingProviderRoute(String str, String str2) {
                str.getClass();
                str2.getClass();
                this.email = str;
                this.provider = str2;
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer serializer() {
            g35 g35Var = f35.f17688a;
            return new ke5("com.wispr.flowapp.navigation.AppRoute", g35Var.getOrCreateKotlinClass(AppRoute.class), new nz2[]{g35Var.getOrCreateKotlinClass(AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.EducateWhatIsFlowRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.EmailRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.EmailSignInRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.EmailSignUpRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.ExistingProviderRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.IpAllowlistBlockedRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.SignUpRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.SsoRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.ValuePropRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.VerificationRoute.EmailOtpRoute.class), g35Var.getOrCreateKotlinClass(AuthRoute.VerificationRoute.EmailVerificationRoute.class), g35Var.getOrCreateKotlinClass(ForceUpdateRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.AccessibilityLegalRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.AccessibilityPermissionRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.AccountRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.BillingPlanOverrideInternalRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.BubbleOpacityRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.BubbleSizeRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.DashboardRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.FeedbackReportRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.LanguagesRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.LinkedInConnectRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.OnboardingRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.PersonalizationStepRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.PlanRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.ReportTranscriptionRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.SettingsRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.StylePersonalizationRoute.class), g35Var.getOrCreateKotlinClass(SignedInRoute.WeeklyLimitOverrideInternalRoute.class), g35Var.getOrCreateKotlinClass(SplashRoute.class)}, new KSerializer[]{C1843xe8955346.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EducateWhatIsFlowRoute", AuthRoute.EducateWhatIsFlowRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.EmailRoute", AuthRoute.EmailRoute.INSTANCE, new Annotation[0]), AppRoute$AuthRoute$EmailSignInRoute$$serializer.INSTANCE, AppRoute$AuthRoute$EmailSignUpRoute$$serializer.INSTANCE, AppRoute$AuthRoute$ExistingProviderRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.IpAllowlistBlockedRoute", AuthRoute.IpAllowlistBlockedRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SignUpRoute", AuthRoute.SignUpRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.SsoRoute", AuthRoute.SsoRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.AuthRoute.ValuePropRoute", AuthRoute.ValuePropRoute.INSTANCE, new Annotation[0]), AppRoute$AuthRoute$VerificationRoute$EmailOtpRoute$$serializer.INSTANCE, C1844x2e2a1a39.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.ForceUpdateRoute", ForceUpdateRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", SignedInRoute.AccessibilityLegalRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", SignedInRoute.AccessibilityPermissionRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", SignedInRoute.AccountRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", SignedInRoute.BillingPlanOverrideInternalRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", SignedInRoute.BubbleOpacityRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", SignedInRoute.BubbleSizeRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$DashboardRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", SignedInRoute.LanguagesRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", SignedInRoute.OnboardingRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$PlanRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", SignedInRoute.SettingsRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", SignedInRoute.StylePersonalizationRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", SignedInRoute.WeeklyLimitOverrideInternalRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SplashRoute", SplashRoute.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$ForceUpdateRoute;", "Lcom/wispr/flowapp/navigation/AppRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ForceUpdateRoute implements AppRoute {
        public static final int $stable = 0;
        public static final ForceUpdateRoute INSTANCE = new ForceUpdateRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(6));

        private ForceUpdateRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.flowapp.navigation.AppRoute.ForceUpdateRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ForceUpdateRoute);
        }

        public int hashCode() {
            return -1659921644;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "ForceUpdateRoute";
        }
    }

    @Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u0000 \u00132\u00020\u0001:\u0012\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0082\u0001\u0011\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$Ê\u0001\u0002\b&¨\u0006%À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "Lcom/wispr/flowapp/navigation/AppRoute;", "OnboardingRoute", "DashboardRoute", "AccessibilityLegalRoute", "AccessibilityPermissionRoute", "SettingsRoute", "LanguagesRoute", "BubbleSizeRoute", "BubbleOpacityRoute", "BillingPlanOverrideInternalRoute", "WeeklyLimitOverrideInternalRoute", "AccountRoute", "PlanRoute", "FeedbackReportRoute", "ReportTranscriptionRoute", "LinkedInConnectRoute", "StylePersonalizationRoute", "PersonalizationStepRoute", "Companion", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccessibilityLegalRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccessibilityPermissionRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccountRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BubbleOpacityRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BubbleSizeRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LanguagesRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$OnboardingRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$SettingsRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$StylePersonalizationRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute;", "app", "Lkotlinx/serialization/Serializable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    @hh5
    public interface SignedInRoute extends AppRoute {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccessibilityLegalRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityLegalRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final AccessibilityLegalRoute INSTANCE = new AccessibilityLegalRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(7));

            private AccessibilityLegalRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AccessibilityLegalRoute);
            }

            public int hashCode() {
                return -620620359;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "AccessibilityLegalRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccessibilityPermissionRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccessibilityPermissionRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final AccessibilityPermissionRoute INSTANCE = new AccessibilityPermissionRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(8));

            private AccessibilityPermissionRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AccessibilityPermissionRoute);
            }

            public int hashCode() {
                return 133668017;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "AccessibilityPermissionRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$AccountRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class AccountRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final AccountRoute INSTANCE = new AccountRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(9));

            private AccountRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AccountRoute);
            }

            public int hashCode() {
                return -836740031;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "AccountRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BillingPlanOverrideInternalRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BillingPlanOverrideInternalRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final BillingPlanOverrideInternalRoute INSTANCE = new BillingPlanOverrideInternalRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(10));

            private BillingPlanOverrideInternalRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BillingPlanOverrideInternalRoute);
            }

            public int hashCode() {
                return -2032956703;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "BillingPlanOverrideInternalRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BubbleOpacityRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleOpacityRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final BubbleOpacityRoute INSTANCE = new BubbleOpacityRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(11));

            private BubbleOpacityRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleOpacityRoute);
            }

            public int hashCode() {
                return -1869279217;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "BubbleOpacityRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$BubbleSizeRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class BubbleSizeRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final BubbleSizeRoute INSTANCE = new BubbleSizeRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(12));

            private BubbleSizeRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BubbleSizeRoute);
            }

            public int hashCode() {
                return -1623030441;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "BubbleSizeRoute";
            }
        }

        @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final KSerializer serializer() {
                g35 g35Var = f35.f17688a;
                return new ke5("com.wispr.flowapp.navigation.AppRoute.SignedInRoute", g35Var.getOrCreateKotlinClass(SignedInRoute.class), new nz2[]{g35Var.getOrCreateKotlinClass(AccessibilityLegalRoute.class), g35Var.getOrCreateKotlinClass(AccessibilityPermissionRoute.class), g35Var.getOrCreateKotlinClass(AccountRoute.class), g35Var.getOrCreateKotlinClass(BillingPlanOverrideInternalRoute.class), g35Var.getOrCreateKotlinClass(BubbleOpacityRoute.class), g35Var.getOrCreateKotlinClass(BubbleSizeRoute.class), g35Var.getOrCreateKotlinClass(DashboardRoute.class), g35Var.getOrCreateKotlinClass(FeedbackReportRoute.class), g35Var.getOrCreateKotlinClass(LanguagesRoute.class), g35Var.getOrCreateKotlinClass(LinkedInConnectRoute.class), g35Var.getOrCreateKotlinClass(OnboardingRoute.class), g35Var.getOrCreateKotlinClass(PersonalizationStepRoute.class), g35Var.getOrCreateKotlinClass(PlanRoute.class), g35Var.getOrCreateKotlinClass(ReportTranscriptionRoute.class), g35Var.getOrCreateKotlinClass(SettingsRoute.class), g35Var.getOrCreateKotlinClass(StylePersonalizationRoute.class), g35Var.getOrCreateKotlinClass(WeeklyLimitOverrideInternalRoute.class)}, new KSerializer[]{new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityLegalRoute", AccessibilityLegalRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccessibilityPermissionRoute", AccessibilityPermissionRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.AccountRoute", AccountRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BillingPlanOverrideInternalRoute", BillingPlanOverrideInternalRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleOpacityRoute", BubbleOpacityRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.BubbleSizeRoute", BubbleSizeRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$DashboardRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", LanguagesRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", OnboardingRoute.INSTANCE, new Annotation[0]), AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$PlanRoute$$serializer.INSTANCE, AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.INSTANCE, new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", SettingsRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", StylePersonalizationRoute.INSTANCE, new Annotation[0]), new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", WeeklyLimitOverrideInternalRoute.INSTANCE, new Annotation[0])}, new Annotation[0]);
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LanguagesRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LanguagesRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final LanguagesRoute INSTANCE = new LanguagesRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(13));

            private LanguagesRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.LanguagesRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof LanguagesRoute);
            }

            public int hashCode() {
                return 1888099795;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "LanguagesRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$OnboardingRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class OnboardingRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final OnboardingRoute INSTANCE = new OnboardingRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(14));

            private OnboardingRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.OnboardingRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnboardingRoute);
            }

            public int hashCode() {
                return -915593559;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "OnboardingRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$SettingsRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SettingsRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final SettingsRoute INSTANCE = new SettingsRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(15));

            private SettingsRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.SettingsRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SettingsRoute);
            }

            public int hashCode() {
                return 116545633;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "SettingsRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$StylePersonalizationRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class StylePersonalizationRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final StylePersonalizationRoute INSTANCE = new StylePersonalizationRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(16));

            private StylePersonalizationRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.StylePersonalizationRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof StylePersonalizationRoute);
            }

            public int hashCode() {
                return -1144732207;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "StylePersonalizationRoute";
            }
        }

        @hh5
        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$WeeklyLimitOverrideInternalRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class WeeklyLimitOverrideInternalRoute implements SignedInRoute {
            public static final int $stable = 0;
            public static final WeeklyLimitOverrideInternalRoute INSTANCE = new WeeklyLimitOverrideInternalRoute();
            private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(17));

            private WeeklyLimitOverrideInternalRoute() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new wm1("com.wispr.flowapp.navigation.AppRoute.SignedInRoute.WeeklyLimitOverrideInternalRoute", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) $cachedSerializer$delegate.getF27288d();
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof WeeklyLimitOverrideInternalRoute);
            }

            public int hashCode() {
                return -1517790933;
            }

            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            public String toString() {
                return "WeeklyLimitOverrideInternalRoute";
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "initialTab", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInitialTab", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class DashboardRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String initialTab;

            public /* synthetic */ DashboardRoute(int i, String str, ih5 ih5Var) {
                if ((i & 1) == 0) {
                    this.initialTab = null;
                } else {
                    this.initialTab = str;
                }
            }

            public static /* synthetic */ DashboardRoute copy$default(DashboardRoute dashboardRoute, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dashboardRoute.initialTab;
                }
                return dashboardRoute.copy(str);
            }

            public static final /* synthetic */ void write$Self$app(DashboardRoute self, lp0 output, SerialDescriptor serialDesc) {
                if (!output.mo15640E(serialDesc) && self.initialTab == null) {
                    return;
                }
                output.mo15638A(serialDesc, 0, bw5.f8215a, self.initialTab);
            }

            /* renamed from: component1, reason: from getter */
            public final String getInitialTab() {
                return this.initialTab;
            }

            public final DashboardRoute copy(String initialTab) {
                return new DashboardRoute(initialTab);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DashboardRoute) && Intrinsics.m14858c(this.initialTab, ((DashboardRoute) other).initialTab);
            }

            public final String getInitialTab() {
                return this.initialTab;
            }

            public int hashCode() {
                String str = this.initialTab;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return db0.m9160j("DashboardRoute(initialTab=", this.initialTab, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$DashboardRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$DashboardRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public DashboardRoute() {
                this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
            }

            public DashboardRoute(String str) {
                this.initialTab = str;
            }

            public /* synthetic */ DashboardRoute(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        @Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "initialTab", "<init>", "(I)V", "seen0", "Lih5;", "serializationConstructorMarker", "(IILih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "copy", "(I)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getInitialTab", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class FeedbackReportRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final int initialTab;

            public /* synthetic */ FeedbackReportRoute(int i, int i2, ih5 ih5Var) {
                if ((i & 1) == 0) {
                    this.initialTab = FeedbackReportTab.ShareFeedback.ordinal();
                } else {
                    this.initialTab = i2;
                }
            }

            public static /* synthetic */ FeedbackReportRoute copy$default(FeedbackReportRoute feedbackReportRoute, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = feedbackReportRoute.initialTab;
                }
                return feedbackReportRoute.copy(i);
            }

            public static final /* synthetic */ void write$Self$app(FeedbackReportRoute self, lp0 output, SerialDescriptor serialDesc) {
                if (!output.mo15640E(serialDesc) && self.initialTab == FeedbackReportTab.ShareFeedback.ordinal()) {
                    return;
                }
                output.mo15643N(0, self.initialTab, serialDesc);
            }

            /* renamed from: component1, reason: from getter */
            public final int getInitialTab() {
                return this.initialTab;
            }

            public final FeedbackReportRoute copy(int initialTab) {
                return new FeedbackReportRoute(initialTab);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FeedbackReportRoute) && this.initialTab == ((FeedbackReportRoute) other).initialTab;
            }

            public final int getInitialTab() {
                return this.initialTab;
            }

            public int hashCode() {
                return Integer.hashCode(this.initialTab);
            }

            public String toString() {
                return sx2.m19177i(this.initialTab, "FeedbackReportRoute(initialTab=", ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$FeedbackReportRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$FeedbackReportRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public FeedbackReportRoute(int i) {
                this.initialTab = i;
            }

            public FeedbackReportRoute() {
                this(0, 1, (DefaultConstructorMarker) null);
            }

            public /* synthetic */ FeedbackReportRoute(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? FeedbackReportTab.ShareFeedback.ordinal() : i);
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSource", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class LinkedInConnectRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String source;

            public /* synthetic */ LinkedInConnectRoute(int i, String str, ih5 ih5Var) {
                if ((i & 1) == 0) {
                    this.source = LinkedInConnectSource.SETTINGS.getAnalyticsValue();
                } else {
                    this.source = str;
                }
            }

            public static /* synthetic */ LinkedInConnectRoute copy$default(LinkedInConnectRoute linkedInConnectRoute, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = linkedInConnectRoute.source;
                }
                return linkedInConnectRoute.copy(str);
            }

            public static final /* synthetic */ void write$Self$app(LinkedInConnectRoute self, lp0 output, SerialDescriptor serialDesc) {
                if (!output.mo15640E(serialDesc) && Intrinsics.m14858c(self.source, LinkedInConnectSource.SETTINGS.getAnalyticsValue())) {
                    return;
                }
                output.mo15646U(serialDesc, 0, self.source);
            }

            /* renamed from: component1, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            public final LinkedInConnectRoute copy(String source) {
                source.getClass();
                return new LinkedInConnectRoute(source);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LinkedInConnectRoute) && Intrinsics.m14858c(this.source, ((LinkedInConnectRoute) other).source);
            }

            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return this.source.hashCode();
            }

            public String toString() {
                return db0.m9160j("LinkedInConnectRoute(source=", this.source, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$LinkedInConnectRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$LinkedInConnectRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public LinkedInConnectRoute() {
                this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
            }

            public LinkedInConnectRoute(String str) {
                str.getClass();
                this.source = str;
            }

            public /* synthetic */ LinkedInConnectRoute(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? LinkedInConnectSource.SETTINGS.getAnalyticsValue() : str);
            }
        }

        @Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "stepIndex", "<init>", "(I)V", "seen0", "Lih5;", "serializationConstructorMarker", "(IILih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "copy", "(I)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStepIndex", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class PersonalizationStepRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final int stepIndex;

            public /* synthetic */ PersonalizationStepRoute(int i, int i2, ih5 ih5Var) {
                if (1 == (i & 1)) {
                    this.stepIndex = i2;
                } else {
                    de4.m9368H(i, 1, AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
            }

            public static /* synthetic */ PersonalizationStepRoute copy$default(PersonalizationStepRoute personalizationStepRoute, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = personalizationStepRoute.stepIndex;
                }
                return personalizationStepRoute.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getStepIndex() {
                return this.stepIndex;
            }

            public final PersonalizationStepRoute copy(int stepIndex) {
                return new PersonalizationStepRoute(stepIndex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PersonalizationStepRoute) && this.stepIndex == ((PersonalizationStepRoute) other).stepIndex;
            }

            public final int getStepIndex() {
                return this.stepIndex;
            }

            public int hashCode() {
                return Integer.hashCode(this.stepIndex);
            }

            public String toString() {
                return sx2.m19177i(this.stepIndex, "PersonalizationStepRoute(stepIndex=", ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PersonalizationStepRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$PersonalizationStepRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public PersonalizationStepRoute(int i) {
                this.stepIndex = i;
            }
        }

        @Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001d¨\u0006/"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "source", "", "autoOpenPaywall", "", "requestId", "<init>", "(Ljava/lang/String;ZJ)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;ZJLih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()J", "copy", "(Ljava/lang/String;ZJ)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSource", "Z", "getAutoOpenPaywall", "J", "getRequestId", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class PlanRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final boolean autoOpenPaywall;
            private final long requestId;
            private final String source;

            public /* synthetic */ PlanRoute(int i, String str, boolean z, long j, ih5 ih5Var) {
                if (1 != (i & 1)) {
                    de4.m9368H(i, 1, AppRoute$SignedInRoute$PlanRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
                this.source = str;
                if ((i & 2) == 0) {
                    this.autoOpenPaywall = false;
                } else {
                    this.autoOpenPaywall = z;
                }
                if ((i & 4) == 0) {
                    this.requestId = 0L;
                } else {
                    this.requestId = j;
                }
            }

            public static /* synthetic */ PlanRoute copy$default(PlanRoute planRoute, String str, boolean z, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = planRoute.source;
                }
                if ((i & 2) != 0) {
                    z = planRoute.autoOpenPaywall;
                }
                if ((i & 4) != 0) {
                    j = planRoute.requestId;
                }
                return planRoute.copy(str, z, j);
            }

            public static final /* synthetic */ void write$Self$app(PlanRoute self, lp0 output, SerialDescriptor serialDesc) {
                output.mo15646U(serialDesc, 0, self.source);
                if (output.mo15640E(serialDesc) || self.autoOpenPaywall) {
                    output.mo15645T(serialDesc, 1, self.autoOpenPaywall);
                }
                if (!output.mo15640E(serialDesc) && self.requestId == 0) {
                    return;
                }
                output.mo15655f0(serialDesc, 2, self.requestId);
            }

            /* renamed from: component1, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getAutoOpenPaywall() {
                return this.autoOpenPaywall;
            }

            /* renamed from: component3, reason: from getter */
            public final long getRequestId() {
                return this.requestId;
            }

            public final PlanRoute copy(String source, boolean autoOpenPaywall, long requestId) {
                source.getClass();
                return new PlanRoute(source, autoOpenPaywall, requestId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlanRoute)) {
                    return false;
                }
                PlanRoute planRoute = (PlanRoute) other;
                return Intrinsics.m14858c(this.source, planRoute.source) && this.autoOpenPaywall == planRoute.autoOpenPaywall && this.requestId == planRoute.requestId;
            }

            public final boolean getAutoOpenPaywall() {
                return this.autoOpenPaywall;
            }

            public final long getRequestId() {
                return this.requestId;
            }

            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return Long.hashCode(this.requestId) + xp5.m20973e(this.source.hashCode() * 31, 31, this.autoOpenPaywall);
            }

            public String toString() {
                String str = this.source;
                boolean z = this.autoOpenPaywall;
                long j = this.requestId;
                StringBuilder sb = new StringBuilder("PlanRoute(source=");
                sb.append(str);
                sb.append(", autoOpenPaywall=");
                sb.append(z);
                sb.append(", requestId=");
                return sx2.m19180l(j, ")", sb);
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$PlanRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$PlanRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public PlanRoute(String str, boolean z, long j) {
                str.getClass();
                this.source = str;
                this.autoOpenPaywall = z;
                this.requestId = j;
            }

            public /* synthetic */ PlanRoute(String str, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0L : j);
            }
        }

        @Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "", "transcriptId", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lih5;", "serializationConstructorMarker", "(ILjava/lang/String;Lih5;)V", "self", "Llp0;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$app", "(Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;Llp0;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTranscriptId", "Companion", "$serializer", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        @hh5
        public static final /* data */ class ReportTranscriptionRoute implements SignedInRoute {
            public static final int $stable = 0;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String transcriptId;

            public /* synthetic */ ReportTranscriptionRoute(int i, String str, ih5 ih5Var) {
                if (1 == (i & 1)) {
                    this.transcriptId = str;
                } else {
                    de4.m9368H(i, 1, AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.INSTANCE.getDescriptor());
                    throw null;
                }
            }

            public static /* synthetic */ ReportTranscriptionRoute copy$default(ReportTranscriptionRoute reportTranscriptionRoute, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = reportTranscriptionRoute.transcriptId;
                }
                return reportTranscriptionRoute.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTranscriptId() {
                return this.transcriptId;
            }

            public final ReportTranscriptionRoute copy(String transcriptId) {
                transcriptId.getClass();
                return new ReportTranscriptionRoute(transcriptId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ReportTranscriptionRoute) && Intrinsics.m14858c(this.transcriptId, ((ReportTranscriptionRoute) other).transcriptId);
            }

            public final String getTranscriptId() {
                return this.transcriptId;
            }

            public int hashCode() {
                return this.transcriptId.hashCode();
            }

            public String toString() {
                return db0.m9160j("ReportTranscriptionRoute(transcriptId=", this.transcriptId, ")");
            }

            @Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute$ReportTranscriptionRoute;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer serializer() {
                    return AppRoute$SignedInRoute$ReportTranscriptionRoute$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public ReportTranscriptionRoute(String str) {
                str.getClass();
                this.transcriptId = str;
            }
        }
    }

    @hh5
    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004Ê\u0001\u0002\b\u000fÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AppRoute$SplashRoute;", "Lcom/wispr/flowapp/navigation/AppRoute;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class SplashRoute implements AppRoute {
        public static final int $stable = 0;
        public static final SplashRoute INSTANCE = new SplashRoute();
        private static final /* synthetic */ y63 $cachedSerializer$delegate = C3243a.m14745a(LazyThreadSafetyMode.f27290e, new C3951zn(18));

        private SplashRoute() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new wm1("com.wispr.flowapp.navigation.AppRoute.SplashRoute", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getF27288d();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SplashRoute);
        }

        public int hashCode() {
            return -1415287613;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SplashRoute";
        }
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AuthLinkRoute.java =====
package com.wispr.flowapp.navigation;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/AuthLinkRoute;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR_LINK", "REPLAY", "TOKEN_LINK", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthLinkRoute {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ AuthLinkRoute[] $VALUES;
    public static final AuthLinkRoute ERROR_LINK = new AuthLinkRoute("ERROR_LINK", 0);
    public static final AuthLinkRoute REPLAY = new AuthLinkRoute("REPLAY", 1);
    public static final AuthLinkRoute TOKEN_LINK = new AuthLinkRoute("TOKEN_LINK", 2);

    private static final /* synthetic */ AuthLinkRoute[] $values() {
        return new AuthLinkRoute[]{ERROR_LINK, REPLAY, TOKEN_LINK};
    }

    static {
        AuthLinkRoute[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private AuthLinkRoute(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static AuthLinkRoute valueOf(String str) {
        return (AuthLinkRoute) Enum.valueOf(AuthLinkRoute.class, str);
    }

    public static AuthLinkRoute[] values() {
        return (AuthLinkRoute[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/flowapp/navigation/AuthLinkRoutingKt.java =====
package com.wispr.flowapp.navigation;

import com.wispr.auth.C1717a;
import com.wispr.auth.InterfaceC1718b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import p000.C2213cu;
import p000.ra0;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14736d2 = {"", "decodedPath", "", "queryParameterNames", "reason", "Lkotlin/Function0;", "", "isReplay", "Lkotlin/Function1;", "Lcu;", "book", "", "onBooked", "onRefused", "Lcom/wispr/flowapp/navigation/AuthLinkRoute;", "routeAuthLink", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lcom/wispr/flowapp/navigation/AuthLinkRoute;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthLinkRoutingKt {
    public static final AuthLinkRoute routeAuthLink(String str, Set<String> set, String str2, Function0<Boolean> function0, Function1<? super C2213cu, Boolean> function1, Function0<Unit> function02, Function1<? super String, Unit> function12) {
        set.getClass();
        function0.getClass();
        function1.getClass();
        function02.getClass();
        function12.getClass();
        if (str == null) {
            str = "";
        }
        List m15176U = StringsKt.m15176U(str, new char[]{'/'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m15176U) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        InterfaceC1718b m5199a = C1717a.m5199a(arrayList, set, str2);
        Objects.checkIndex(0, 3);
        if (m5199a == null) {
            return ((Boolean) function0.invoke()).booleanValue() ? AuthLinkRoute.REPLAY : AuthLinkRoute.TOKEN_LINK;
        }
        if (m5199a instanceof InterfaceC1718b.b) {
            function12.invoke(((InterfaceC1718b.b) m5199a).m5203d());
        } else {
            if (!(m5199a instanceof InterfaceC1718b.c)) {
                ra0.m18540d();
                return null;
            }
            if (((Boolean) function1.invoke(((InterfaceC1718b.c) m5199a).m5207d())).booleanValue()) {
                function02.invoke();
            }
        }
        return AuthLinkRoute.ERROR_LINK;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/BackStackExtensionsKt.java =====
package com.wispr.flowapp.navigation;

import java.util.List;
import kotlin.Metadata;
import p000.c04;
import p000.hp5;
import p000.kp5;
import p000.ra0;
import p000.sk0;
import p000.sy3;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a=\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\n\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lc04;", "T", "", "first", "", "rest", "", "navigateTo", "(Ljava/util/List;Lc04;[Lc04;)V", "route", "replaceTop", "(Ljava/util/List;Lc04;)V", "safeRemoveLast", "(Ljava/util/List;)Lc04;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BackStackExtensionsKt {
    public static final <T extends c04> void navigateTo(List<T> list, T t, T... tArr) {
        sy3 mo14101C;
        list.getClass();
        t.getClass();
        tArr.getClass();
        hp5 m15687j = kp5.m15687j();
        sy3 sy3Var = m15687j instanceof sy3 ? (sy3) m15687j : null;
        if (sy3Var == null || (mo14101C = sy3Var.mo14101C(null, null)) == null) {
            ra0.m18551p("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            hp5 m12375j = mo14101C.m12375j();
            try {
                list.clear();
                list.add(t);
                if (tArr.length != 0) {
                    sk0.m19090u(list, tArr);
                }
                mo14101C.mo14102w().mo9406e();
            } finally {
                hp5.m12365q(m12375j);
            }
        } finally {
        }
    }

    public static final <T extends c04> void replaceTop(List<T> list, T t) {
        sy3 mo14101C;
        list.getClass();
        t.getClass();
        hp5 m15687j = kp5.m15687j();
        sy3 sy3Var = m15687j instanceof sy3 ? (sy3) m15687j : null;
        if (sy3Var == null || (mo14101C = sy3Var.mo14101C(null, null)) == null) {
            ra0.m18551p("Cannot create a mutable snapshot of an read-only snapshot");
            return;
        }
        try {
            hp5 m12375j = mo14101C.m12375j();
            try {
                if (list.size() > 0) {
                    list.remove(list.size() - 1);
                }
                list.add(t);
                hp5.m12365q(m12375j);
                mo14101C.mo14102w().mo9406e();
            } catch (Throwable th) {
                hp5.m12365q(m12375j);
                throw th;
            }
        } finally {
        }
    }

    public static final <T extends c04> T safeRemoveLast(List<T> list) {
        list.getClass();
        if (list.size() > 1) {
            return (T) sk0.m19095z(list);
        }
        return null;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/C1843xe8955346.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.flowapp.navigation.AppRoute$AuthRoute$AuthRecoveryRoute$ForgotPasswordRoute$$serializer */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1843xe8955346 implements k72 {
    public static final int $stable = 0;
    public static final C1843xe8955346 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1843xe8955346 c1843xe8955346 = new C1843xe8955346();
        INSTANCE = c1843xe8955346;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute", c1843xe8955346, 1);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C1843xe8955346() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bw5.f8215a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else {
                if (mo2763u != 0) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i = 1;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute(i, str, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.AuthRecoveryRoute.ForgotPasswordRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        mo15629a.mo15646U(serialDescriptor, 0, value.email);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/C1844x2e2a1a39.java =====
package com.wispr.flowapp.navigation;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.flowapp.navigation.AppRoute;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import p000.bw5;
import p000.k72;
import p000.kp0;
import p000.l61;
import p000.lp0;
import p000.n81;
import p000.vr0;

@n81
@Metadata(m14735d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"com/wispr/flowapp/navigation/AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute.$serializer", "Lk72;", "Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/wispr/flowapp/navigation/AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.flowapp.navigation.AppRoute$AuthRoute$VerificationRoute$EmailVerificationRoute$$serializer */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1844x2e2a1a39 implements k72 {
    public static final int $stable = 0;
    public static final C1844x2e2a1a39 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1844x2e2a1a39 c1844x2e2a1a39 = new C1844x2e2a1a39();
        INSTANCE = c1844x2e2a1a39;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wispr.flowapp.navigation.AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute", c1844x2e2a1a39, 2);
        pluginGeneratedSerialDescriptor.m15666j(CustomerIoInteractor.TRAIT_EMAIL, false);
        pluginGeneratedSerialDescriptor.m15666j("userId", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C1844x2e2a1a39() {
    }

    @Override // p000.k72
    public final KSerializer[] childSerializers() {
        bw5 bw5Var = bw5.f8215a;
        return new KSerializer[]{bw5Var, bw5Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kp0 mo2760a = decoder.mo2760a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int mo2763u = mo2760a.mo2763u(serialDescriptor);
            if (mo2763u == -1) {
                z = false;
            } else if (mo2763u == 0) {
                str = mo2760a.mo15664r(serialDescriptor, 0);
                i |= 1;
            } else {
                if (mo2763u != 1) {
                    l61.m15836f(mo2763u);
                    return null;
                }
                str2 = mo2760a.mo15664r(serialDescriptor, 1);
                i |= 2;
            }
        }
        mo2760a.mo2761b(serialDescriptor);
        return new AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute(i, str, str2, null);
    }

    @Override // p000.kh5
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000.kh5
    public final void serialize(Encoder encoder, AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        lp0 mo15629a = encoder.mo15629a(serialDescriptor);
        AppRoute.AuthRoute.VerificationRoute.EmailVerificationRoute.write$Self$app(value, mo15629a, serialDescriptor);
        mo15629a.mo16148b(serialDescriptor);
    }

    @Override // p000.k72
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return vr0.f40569d;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/C1845a.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$20$28$2$1;
import com.wispr.flowapp.navigation.AppNavScreenKt$AppNavScreen$5$1;
import kotlin.jvm.functions.Function1;
import p000.c04;

/* renamed from: com.wispr.flowapp.navigation.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1845a implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ int f13792d;

    public /* synthetic */ C1845a(int i) {
        this.f13792d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean emit$lambda$0;
        c04 c04Var = (c04) obj;
        switch (this.f13792d) {
            case 0:
                emit$lambda$0 = AppNavScreenKt$AppNavScreen$20$28$2$1.C18381.emit$lambda$0(c04Var);
                break;
            default:
                emit$lambda$0 = AppNavScreenKt$AppNavScreen$5$1.C18391.emit$lambda$0(c04Var);
                break;
        }
        return Boolean.valueOf(emit$lambda$0);
    }
}

// ===== FILE: com/wispr/flowapp/navigation/ComposableSingletons$AppNavScreenKt.java =====
package com.wispr.flowapp.navigation;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.flowapp.extensions.StringExtensionsKt;
import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.p010ui.auth.IpAllowlistBlockedScreenKt;
import com.wispr.p010ui.splash.SplashScreenKt;
import com.wispr.p010ui.upgrade.UpgradeScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C3582q5;
import p000.gp0;
import p000.u52;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ComposableSingletons$AppNavScreenKt {
    public static final ComposableSingletons$AppNavScreenKt INSTANCE = new ComposableSingletons$AppNavScreenKt();
    private static u52 lambda$1580318319 = new C0303a(false, 1580318319, new C3582q5(4));

    /* renamed from: lambda$-1739349273, reason: not valid java name */
    private static u52 f44993lambda$1739349273 = new C0303a(false, -1739349273, new C3582q5(5));

    /* renamed from: lambda$-1341605319, reason: not valid java name */
    private static u52 f44992lambda$1341605319 = new C0303a(false, -1341605319, new C3582q5(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1580318319$lambda$0(AppRoute.SplashRoute splashRoute, yo0 yo0Var, int i) {
        splashRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            SplashScreenKt.SplashScreen(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1341605319$lambda$0(AppRoute.ForceUpdateRoute forceUpdateRoute, yo0 yo0Var, int i) {
        forceUpdateRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            UpgradeScreenKt.UpgradeScreen(null, StringExtensionsKt.appVersionString(), gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1739349273$lambda$0(AppRoute.AuthRoute.IpAllowlistBlockedRoute ipAllowlistBlockedRoute, yo0 yo0Var, int i) {
        ipAllowlistBlockedRoute.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            IpAllowlistBlockedScreenKt.IpAllowlistBlockedScreen(null, null, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1341605319$app, reason: not valid java name */
    public final u52 m22769getLambda$1341605319$app() {
        return f44992lambda$1341605319;
    }

    /* renamed from: getLambda$-1739349273$app, reason: not valid java name */
    public final u52 m22770getLambda$1739349273$app() {
        return f44993lambda$1739349273;
    }

    public final u52 getLambda$1580318319$app() {
        return lambda$1580318319;
    }
}

// ===== FILE: com/wispr/flowapp/navigation/MarketingDeepLinkRoutingKt.java =====
package com.wispr.flowapp.navigation;

import com.wispr.flowapp.navigation.AppRoute;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14736d2 = {"PAGE_SETTINGS", "", "SUBPAGE_LANGUAGE", "SUBPAGE_ACCOUNT", "DEEP_LINK_PAGE_ACCESSIBILITY_REPAIR", "DEEP_LINK_PAGE_LINKEDIN", "SOURCE_LINKEDIN_AD", "marketingRedirectBackStack", "", "Lcom/wispr/flowapp/navigation/AppRoute$SignedInRoute;", "pathSegments", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MarketingDeepLinkRoutingKt {
    public static final String DEEP_LINK_PAGE_ACCESSIBILITY_REPAIR = "accessibility-repair";
    public static final String DEEP_LINK_PAGE_LINKEDIN = "linkedin";
    private static final String PAGE_SETTINGS = "settings";
    private static final String SOURCE_LINKEDIN_AD = LinkedInConnectSource.LINKEDIN_AD.getAnalyticsValue();
    private static final String SUBPAGE_ACCOUNT = "account";
    private static final String SUBPAGE_LANGUAGE = "language";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final List<AppRoute.SignedInRoute> marketingRedirectBackStack(List<String> list) {
        list.getClass();
        String str = (String) CollectionsKt.m14759P(0, list);
        String str2 = (String) CollectionsKt.m14759P(1, list);
        if (str == null) {
            return C3245a.m14794c(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null));
        }
        switch (str.hashCode()) {
            case 109780401:
                if (str.equals(DashboardContractKt.TAB_STYLE)) {
                    return C3245a.m14794c(new AppRoute.SignedInRoute.DashboardRoute(DashboardContractKt.TAB_STYLE));
                }
                break;
            case 447049878:
                if (str.equals(DashboardContractKt.TAB_DICTIONARY)) {
                    return C3245a.m14794c(new AppRoute.SignedInRoute.DashboardRoute(DashboardContractKt.TAB_DICTIONARY));
                }
                break;
            case 513815286:
                if (str.equals(DashboardContractKt.TAB_SNIPPETS)) {
                    return C3245a.m14794c(new AppRoute.SignedInRoute.DashboardRoute(DashboardContractKt.TAB_SNIPPETS));
                }
                break;
            case 1194692862:
                if (str.equals(DEEP_LINK_PAGE_LINKEDIN)) {
                    return C3246b.m14801j(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), new AppRoute.SignedInRoute.LinkedInConnectRoute(SOURCE_LINKEDIN_AD));
                }
                break;
            case 1351177452:
                if (str.equals(DEEP_LINK_PAGE_ACCESSIBILITY_REPAIR)) {
                    return C3246b.m14801j(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), AppRoute.SignedInRoute.AccessibilityPermissionRoute.INSTANCE);
                }
                break;
            case 1434631203:
                if (str.equals("settings")) {
                    return Intrinsics.m14858c(str2, SUBPAGE_LANGUAGE) ? C3246b.m14801j(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), AppRoute.SignedInRoute.SettingsRoute.INSTANCE, AppRoute.SignedInRoute.LanguagesRoute.INSTANCE) : Intrinsics.m14858c(str2, "account") ? C3246b.m14801j(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), AppRoute.SignedInRoute.AccountRoute.INSTANCE) : C3246b.m14801j(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null), AppRoute.SignedInRoute.SettingsRoute.INSTANCE);
                }
                break;
        }
        return C3245a.m14794c(new AppRoute.SignedInRoute.DashboardRoute((String) null, 1, (DefaultConstructorMarker) null));
    }
}

// ===== FILE: com/wispr/flowapp/navigation/PlanPageIntents.java =====
package com.wispr.flowapp.navigation;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ2\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0005J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/PlanPageIntents;", "", "<init>", "()V", "EXTRA_OPEN_PLAN_PAGE", "", "EXTRA_PLAN_PAGE_SOURCE", "EXTRA_AUTO_OPEN_PAYWALL", "PLAN_PAGE_ENTRY_CLASS", "openPlanPage", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "source", "autoOpenPaywall", "", "request", "Lcom/wispr/flowapp/navigation/PlanPageRequest;", "viaOwnEntry", "fallbackSource", "fromIntent", "intent", "clear", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PlanPageIntents {
    public static final int $stable = 0;
    public static final String EXTRA_AUTO_OPEN_PAYWALL = "extra_auto_open_paywall";
    public static final String EXTRA_OPEN_PLAN_PAGE = "extra_open_plan_page";
    public static final String EXTRA_PLAN_PAGE_SOURCE = "extra_plan_page_source";
    public static final PlanPageIntents INSTANCE = new PlanPageIntents();
    public static final String PLAN_PAGE_ENTRY_CLASS = "com.wispr.flowapp.activity.PlanPageEntryActivity";

    private PlanPageIntents() {
    }

    public final void clear(Intent intent) {
        intent.getClass();
        intent.removeExtra(EXTRA_OPEN_PLAN_PAGE);
        intent.removeExtra(EXTRA_PLAN_PAGE_SOURCE);
        intent.removeExtra(EXTRA_AUTO_OPEN_PAYWALL);
    }

    public final PlanPageRequest fromIntent(Intent intent, String fallbackSource) {
        intent.getClass();
        fallbackSource.getClass();
        boolean booleanExtra = intent.getBooleanExtra(EXTRA_OPEN_PLAN_PAGE, false);
        String stringExtra = intent.getStringExtra(EXTRA_PLAN_PAGE_SOURCE);
        boolean booleanExtra2 = intent.getBooleanExtra(EXTRA_AUTO_OPEN_PAYWALL, false);
        ComponentName component = intent.getComponent();
        return request(booleanExtra, stringExtra, booleanExtra2, Intrinsics.m14858c(component != null ? component.getClassName() : null, PLAN_PAGE_ENTRY_CLASS), fallbackSource);
    }

    public final Intent openPlanPage(Context context, String source, boolean autoOpenPaywall) {
        context.getClass();
        source.getClass();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, PLAN_PAGE_ENTRY_CLASS));
        intent.putExtra(EXTRA_OPEN_PLAN_PAGE, true);
        intent.putExtra(EXTRA_PLAN_PAGE_SOURCE, source);
        intent.putExtra(EXTRA_AUTO_OPEN_PAYWALL, autoOpenPaywall);
        intent.setFlags(335544320);
        return intent;
    }

    public final PlanPageRequest request(boolean openPlanPage, String source, boolean autoOpenPaywall, boolean viaOwnEntry, String fallbackSource) {
        fallbackSource.getClass();
        if (!openPlanPage || !viaOwnEntry) {
            return null;
        }
        if (source == null) {
            source = fallbackSource;
        }
        return new PlanPageRequest(source, autoOpenPaywall);
    }
}

// ===== FILE: com/wispr/flowapp/navigation/PlanPageRequest.java =====
package com.wispr.flowapp.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\u0002\b\u001cÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/navigation/PlanPageRequest;", "Landroid/os/Parcelable;", "source", "", "autoOpenPaywall", "", "<init>", "(Ljava/lang/String;Z)V", "getSource", "()Ljava/lang/String;", "getAutoOpenPaywall", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app", "Lkotlinx/parcelize/Parcelize;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PlanPageRequest implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PlanPageRequest> CREATOR = new Creator();
    private final boolean autoOpenPaywall;
    private final String source;

    public PlanPageRequest(String str, boolean z) {
        str.getClass();
        this.source = str;
        this.autoOpenPaywall = z;
    }

    public static /* synthetic */ PlanPageRequest copy$default(PlanPageRequest planPageRequest, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planPageRequest.source;
        }
        if ((i & 2) != 0) {
            z = planPageRequest.autoOpenPaywall;
        }
        return planPageRequest.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAutoOpenPaywall() {
        return this.autoOpenPaywall;
    }

    public final PlanPageRequest copy(String source, boolean autoOpenPaywall) {
        source.getClass();
        return new PlanPageRequest(source, autoOpenPaywall);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanPageRequest)) {
            return false;
        }
        PlanPageRequest planPageRequest = (PlanPageRequest) other;
        return Intrinsics.m14858c(this.source, planPageRequest.source) && this.autoOpenPaywall == planPageRequest.autoOpenPaywall;
    }

    public final boolean getAutoOpenPaywall() {
        return this.autoOpenPaywall;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        return Boolean.hashCode(this.autoOpenPaywall) + (this.source.hashCode() * 31);
    }

    public String toString() {
        return "PlanPageRequest(source=" + this.source + ", autoOpenPaywall=" + this.autoOpenPaywall + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.source);
        dest.writeInt(this.autoOpenPaywall ? 1 : 0);
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final class Creator implements Parcelable.Creator<PlanPageRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanPageRequest createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PlanPageRequest(parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanPageRequest[] newArray(int i) {
            return new PlanPageRequest[i];
        }
    }
}
