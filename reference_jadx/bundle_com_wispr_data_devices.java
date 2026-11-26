
// ===== FILE: com/wispr/data/devices/RegisteredDevicesRepository$refresh$1.java =====
package com.wispr.data.devices;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.data.devices.RegisteredDevicesRepository", m19201f = "RegisteredDevicesRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ALBANIAN_VALUE}, m19203m = "refresh", m19204v = 2)
/* loaded from: classes2.dex */
public final class RegisteredDevicesRepository$refresh$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RegisteredDevicesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisteredDevicesRepository$refresh$1(RegisteredDevicesRepository registeredDevicesRepository, nv0<? super RegisteredDevicesRepository$refresh$1> nv0Var) {
        super(nv0Var);
        this.this$0 = registeredDevicesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refresh(this);
    }
}

// ===== FILE: com/wispr/data/devices/RegisteredDevicesRepository$refresh$2.java =====
package com.wispr.data.devices;

import com.wispr.flow.openapi.apis.UserManagementApi;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.data.devices.RegisteredDevicesRepository$refresh$2", m19201f = "RegisteredDevicesRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MARATHI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class RegisteredDevicesRepository$refresh$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Result<? extends Unit>>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RegisteredDevicesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisteredDevicesRepository$refresh$2(RegisteredDevicesRepository registeredDevicesRepository, nv0<? super RegisteredDevicesRepository$refresh$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = registeredDevicesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        RegisteredDevicesRepository$refresh$2 registeredDevicesRepository$refresh$2 = new RegisteredDevicesRepository$refresh$2(this.this$0, nv0Var);
        registeredDevicesRepository$refresh$2.L$0 = obj;
        return registeredDevicesRepository$refresh$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Result<Unit>> nv0Var) {
        return ((RegisteredDevicesRepository$refresh$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        UserManagementApi userManagementApi;
        int i;
        RegisteredDevicesRepository registeredDevicesRepository;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i2 = this.label;
        try {
            if (i2 == 0) {
                AbstractC3244b.m14748b(obj);
                int intValue = ((Number) this.this$0.authGeneration.getValue()).intValue();
                RegisteredDevicesRepository registeredDevicesRepository2 = this.this$0;
                u55 u55Var = Result.f27295e;
                userManagementApi = registeredDevicesRepository2.userManagementApi;
                this.L$0 = coroutineScope;
                this.L$1 = registeredDevicesRepository2;
                this.I$0 = intValue;
                this.label = 1;
                Object registeredDevices = userManagementApi.getRegisteredDevices(this);
                if (registeredDevices == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i = intValue;
                obj = registeredDevices;
                registeredDevicesRepository = registeredDevicesRepository2;
            } else {
                if (i2 != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                registeredDevicesRepository = (RegisteredDevicesRepository) this.L$1;
                AbstractC3244b.m14748b(obj);
            }
            n55 n55Var = (n55) obj;
            if (n55Var.f31929a.f33011U) {
                List<String> parseDeviceTypes = RegisteredDevicesRepositoryKt.parseDeviceTypes(n55Var.f31930b);
                if (parseDeviceTypes == null) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "getRegisteredDevices returned an unexpected body shape", (Throwable) null, 4, (Object) null);
                } else if (((Number) registeredDevicesRepository.authGeneration.getValue()).intValue() == i) {
                    registeredDevicesRepository._devices.setValue(parseDeviceTypes);
                }
            } else {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope), "getRegisteredDevices returned " + n55Var.f31929a.f33015v);
            }
            m14747a = Unit.f27308a;
            u55 u55Var2 = Result.f27295e;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            u55 u55Var3 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(coroutineScope), "Failed to fetch registered devices", m14743b);
        }
        return Result.m14742a(m14747a);
    }
}

// ===== FILE: com/wispr/data/devices/RegisteredDevicesRepository.java =====
package com.wispr.data.devices;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.UserManagementApi;
import java.util.List;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.InterfaceC3808vu;
import p000.jk5;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/data/devices/RegisteredDevicesRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "", "refresh", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/auth/AuthenticatorRepository;", "Ljk5;", "apiClient", "Ljk5;", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "userManagementApi", "Lcom/wispr/flow/openapi/apis/UserManagementApi;", "Lkotlinx/coroutines/CoroutineScope;", "observerScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "_devices", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "devices", "Lkotlinx/coroutines/flow/StateFlow;", "getDevices", "()Lkotlinx/coroutines/flow/StateFlow;", "", "authGeneration", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RegisteredDevicesRepository {
    private final MutableStateFlow<List<String>> _devices;
    private final jk5 apiClient;
    private final MutableStateFlow<Integer> authGeneration;
    private final AuthenticatorRepository authenticatorRepository;
    private final StateFlow<List<String>> devices;
    private final CoroutineScope observerScope;
    private final UserManagementApi userManagementApi;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.data.devices.RegisteredDevicesRepository$1", m19201f = "RegisteredDevicesRepository.kt", m19202l = {50}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.data.devices.RegisteredDevicesRepository$1 */
    public static final class C17791 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C17791(nv0<? super C17791> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return RegisteredDevicesRepository.this.new C17791(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C17791) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = RegisteredDevicesRepository.this.authenticatorRepository.m5132g0();
                final RegisteredDevicesRepository registeredDevicesRepository = RegisteredDevicesRepository.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.data.devices.RegisteredDevicesRepository.1.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                            MutableStateFlow mutableStateFlow = RegisteredDevicesRepository.this.authGeneration;
                            mutableStateFlow.setValue(new Integer(((Number) mutableStateFlow.getValue()).intValue() + 1));
                            RegisteredDevicesRepository.this._devices.setValue(null);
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

    public RegisteredDevicesRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        jk5 jk5Var = new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null);
        this.apiClient = jk5Var;
        this.userManagementApi = (UserManagementApi) jk5Var.m14250a(UserManagementApi.class);
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(DefaultIoScheduler.f29260e.plus(SupervisorKt.m15376b()));
        this.observerScope = m15287a;
        MutableStateFlow<List<String>> m15518a = StateFlowKt.m15518a(null);
        this._devices = m15518a;
        this.devices = FlowKt.m15459b(m15518a);
        this.authGeneration = StateFlowKt.m15518a(0);
        BuildersKt.m15240d(m15287a, null, null, new C17791(null), 3);
    }

    public final StateFlow<List<String>> getDevices() {
        return this.devices;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refresh(nv0<? super Unit> nv0Var) {
        RegisteredDevicesRepository$refresh$1 registeredDevicesRepository$refresh$1;
        int i;
        if (nv0Var instanceof RegisteredDevicesRepository$refresh$1) {
            registeredDevicesRepository$refresh$1 = (RegisteredDevicesRepository$refresh$1) nv0Var;
            int i2 = registeredDevicesRepository$refresh$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                registeredDevicesRepository$refresh$1.label = i2 - Integer.MIN_VALUE;
                Object obj = registeredDevicesRepository$refresh$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = registeredDevicesRepository$refresh$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
                    RegisteredDevicesRepository$refresh$2 registeredDevicesRepository$refresh$2 = new RegisteredDevicesRepository$refresh$2(this, null);
                    registeredDevicesRepository$refresh$1.label = 1;
                    if (BuildersKt.m15243g(defaultIoScheduler, registeredDevicesRepository$refresh$2, registeredDevicesRepository$refresh$1) == coroutineSingletons) {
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
        registeredDevicesRepository$refresh$1 = new RegisteredDevicesRepository$refresh$1(this, nv0Var);
        Object obj2 = registeredDevicesRepository$refresh$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = registeredDevicesRepository$refresh$1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/data/devices/RegisteredDevicesRepositoryKt.java =====
package com.wispr.data.devices;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u001a\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000¨\u0006\u0005"}, m14736d2 = {"parseDeviceTypes", "", "", CustomerIOPushNotificationHandler.BODY_KEY, "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RegisteredDevicesRepositoryKt {
    public static final List<String> parseDeviceTypes(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("device_types") : null;
        List<String> list = obj2 instanceof List ? (List) obj2 : null;
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return list;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                return null;
            }
        }
        return list;
    }
}

// ===== FILE: com/wispr/data/devices/RegisteredDevicesRepository_Factory.java =====
package com.wispr.data.devices;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class RegisteredDevicesRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private RegisteredDevicesRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static RegisteredDevicesRepository_Factory create(xw4 xw4Var) {
        return new RegisteredDevicesRepository_Factory(xw4Var);
    }

    public static RegisteredDevicesRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new RegisteredDevicesRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public RegisteredDevicesRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}
