
// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel.java =====
package com.wispr.p010ui.connectivity;

import com.wispr.connectivity.ConnectivityManager;
import com.wispr.connectivity.ConnectivityState;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/ui/connectivity/ConnectivityViewModel;", "Ldp6;", "Lcom/wispr/connectivity/ConnectivityManager;", "connectivityManager", "<init>", "(Lcom/wispr/connectivity/ConnectivityManager;)V", "Lcom/wispr/connectivity/ConnectivityManager;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/connectivity/ConnectivityState;", "connectivityState", "Lkotlinx/coroutines/flow/StateFlow;", "getConnectivityState", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ConnectivityViewModel extends dp6 {
    public static final int $stable = 8;
    private final ConnectivityManager connectivityManager;
    private final StateFlow<ConnectivityState> connectivityState;

    public ConnectivityViewModel(ConnectivityManager connectivityManager) {
        connectivityManager.getClass();
        this.connectivityManager = connectivityManager;
        this.connectivityState = connectivityManager.getConnectivityState();
    }

    public final StateFlow<ConnectivityState> getConnectivityState() {
        return this.connectivityState;
    }
}

// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel_Factory.java =====
package com.wispr.p010ui.connectivity;

import com.wispr.connectivity.ConnectivityManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ConnectivityViewModel_Factory implements xw4 {
    private final xw4 connectivityManagerProvider;

    private ConnectivityViewModel_Factory(xw4 xw4Var) {
        this.connectivityManagerProvider = xw4Var;
    }

    public static ConnectivityViewModel_Factory create(xw4 xw4Var) {
        return new ConnectivityViewModel_Factory(xw4Var);
    }

    public static ConnectivityViewModel newInstance(ConnectivityManager connectivityManager) {
        return new ConnectivityViewModel(connectivityManager);
    }

    @Override // p000.yw4
    public ConnectivityViewModel get() {
        return newInstance((ConnectivityManager) this.connectivityManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel_HiltModules.java =====
package com.wispr.p010ui.connectivity;

import p000.dp6;

/* loaded from: classes3.dex */
public final class ConnectivityViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(ConnectivityViewModel connectivityViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ConnectivityViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.connectivity;

/* loaded from: classes3.dex */
public final class ConnectivityViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static ConnectivityViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.connectivity.ConnectivityViewModel";
}

// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.connectivity;

import com.wispr.p010ui.connectivity.ConnectivityViewModel_HiltModules;
import p000.xr0;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ConnectivityViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static ConnectivityViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return xr0.f42655a;
    }

    public static boolean provide() {
        return ConnectivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/connectivity/ConnectivityViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.connectivity;

/* loaded from: classes3.dex */
public final class ConnectivityViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static ConnectivityViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.connectivity.ConnectivityViewModel";
}
