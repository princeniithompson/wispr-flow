
// ===== FILE: com/wispr/connectivity/ConnectivityManager.java =====
package com.wispr.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.connectivity.ConnectivityState;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002*\u0001\u0018\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0002\b\t¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002R\u0015\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004\u0092\u0002\u0002\b\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019Ê\u0001\u0002\b\u001e¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/connectivity/ConnectivityManager;", "", "context", "Landroid/content/Context;", "Ldagger/hilt/android/qualifiers/ApplicationContext;", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Landroid/content/Context;Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "getAnalyticsInteractor", "()Lcom/wispr/analytics/AnalyticsInteractor;", "disabled", "", "_connectivityState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/connectivity/ConnectivityState;", "connectivityState", "Lkotlinx/coroutines/flow/StateFlow;", "getConnectivityState", "()Lkotlinx/coroutines/flow/StateFlow;", "androidConnectivityManager", "Landroid/net/ConnectivityManager;", "networkCallback", "com/wispr/connectivity/ConnectivityManager$networkCallback$1", "Lcom/wispr/connectivity/ConnectivityManager$networkCallback$1;", "cleanup", "", "updateConnectivityState", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ConnectivityManager {
    private final MutableStateFlow<ConnectivityState> _connectivityState;
    private final AnalyticsInteractor analyticsInteractor;
    private final android.net.ConnectivityManager androidConnectivityManager;
    private final StateFlow<ConnectivityState> connectivityState;
    private final Context context;
    private final boolean disabled;
    private final ConnectivityManager$networkCallback$1 networkCallback;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.wispr.connectivity.ConnectivityManager$networkCallback$1] */
    public ConnectivityManager(Context context, AnalyticsInteractor analyticsInteractor) {
        context.getClass();
        analyticsInteractor.getClass();
        this.context = context;
        this.analyticsInteractor = analyticsInteractor;
        this.disabled = true;
        MutableStateFlow<ConnectivityState> m15518a = StateFlowKt.m15518a(new ConnectivityState.Connected(NetworkType.WIFI));
        this._connectivityState = m15518a;
        this.connectivityState = FlowKt.m15459b(m15518a);
        Object systemService = context.getSystemService((Class<Object>) android.net.ConnectivityManager.class);
        systemService.getClass();
        this.androidConnectivityManager = (android.net.ConnectivityManager) systemService;
        this.networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.wispr.connectivity.ConnectivityManager$networkCallback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                network.getClass();
                ConnectivityManager.this.updateConnectivityState();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                network.getClass();
                networkCapabilities.getClass();
                ConnectivityManager.this.updateConnectivityState();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                network.getClass();
                ConnectivityManager.this.updateConnectivityState();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConnectivityState() {
        Object obj;
        if (this.disabled) {
            return;
        }
        synchronized (this) {
            try {
                Network activeNetwork = this.androidConnectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = activeNetwork != null ? this.androidConnectivityManager.getNetworkCapabilities(activeNetwork) : null;
                MutableStateFlow<ConnectivityState> mutableStateFlow = this._connectivityState;
                if (networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                    obj = new ConnectivityState.Connected(networkCapabilities.hasTransport(1) ? NetworkType.WIFI : networkCapabilities.hasTransport(0) ? NetworkType.CELLULAR : networkCapabilities.hasTransport(3) ? NetworkType.ETHERNET : NetworkType.OTHER);
                } else {
                    obj = ConnectivityState.Disconnected.INSTANCE;
                }
                mutableStateFlow.setValue(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cleanup() {
        if (this.disabled) {
            return;
        }
        this.androidConnectivityManager.unregisterNetworkCallback(this.networkCallback);
    }

    public final AnalyticsInteractor getAnalyticsInteractor() {
        return this.analyticsInteractor;
    }

    public final StateFlow<ConnectivityState> getConnectivityState() {
        return this.connectivityState;
    }
}

// ===== FILE: com/wispr/connectivity/ConnectivityManager_Factory.java =====
package com.wispr.connectivity;

import android.content.Context;
import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class ConnectivityManager_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 contextProvider;

    private ConnectivityManager_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.contextProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static ConnectivityManager_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new ConnectivityManager_Factory(xw4Var, xw4Var2);
    }

    public static ConnectivityManager newInstance(Context context, AnalyticsInteractor analyticsInteractor) {
        return new ConnectivityManager(context, analyticsInteractor);
    }

    @Override // p000.yw4
    public ConnectivityManager get() {
        return newInstance((Context) this.contextProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/connectivity/ConnectivityState.java =====
package com.wispr.connectivity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/connectivity/ConnectivityState;", "", "<init>", "()V", "Disconnected", "Connected", "Lcom/wispr/connectivity/ConnectivityState$Connected;", "Lcom/wispr/connectivity/ConnectivityState$Disconnected;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class ConnectivityState {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/connectivity/ConnectivityState$Connected;", "Lcom/wispr/connectivity/ConnectivityState;", "networkType", "Lcom/wispr/connectivity/NetworkType;", "<init>", "(Lcom/wispr/connectivity/NetworkType;)V", "getNetworkType", "()Lcom/wispr/connectivity/NetworkType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Connected extends ConnectivityState {
        private final NetworkType networkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(NetworkType networkType) {
            super(null);
            networkType.getClass();
            this.networkType = networkType;
        }

        public static /* synthetic */ Connected copy$default(Connected connected, NetworkType networkType, int i, Object obj) {
            if ((i & 1) != 0) {
                networkType = connected.networkType;
            }
            return connected.copy(networkType);
        }

        /* renamed from: component1, reason: from getter */
        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        public final Connected copy(NetworkType networkType) {
            networkType.getClass();
            return new Connected(networkType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && this.networkType == ((Connected) other).networkType;
        }

        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        public int hashCode() {
            return this.networkType.hashCode();
        }

        public String toString() {
            return "Connected(networkType=" + this.networkType + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/connectivity/ConnectivityState$Disconnected;", "Lcom/wispr/connectivity/ConnectivityState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Disconnected extends ConnectivityState {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnected);
        }

        public int hashCode() {
            return -19902738;
        }

        public String toString() {
            return "Disconnected";
        }
    }

    public /* synthetic */ ConnectivityState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConnectivityState() {
    }
}

// ===== FILE: com/wispr/connectivity/NetworkType.java =====
package com.wispr.connectivity;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/connectivity/NetworkType;", "", "<init>", "(Ljava/lang/String;I)V", "WIFI", "CELLULAR", "ETHERNET", "OTHER", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class NetworkType {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ NetworkType[] $VALUES;
    public static final NetworkType WIFI = new NetworkType("WIFI", 0);
    public static final NetworkType CELLULAR = new NetworkType("CELLULAR", 1);
    public static final NetworkType ETHERNET = new NetworkType("ETHERNET", 2);
    public static final NetworkType OTHER = new NetworkType("OTHER", 3);

    private static final /* synthetic */ NetworkType[] $values() {
        return new NetworkType[]{WIFI, CELLULAR, ETHERNET, OTHER};
    }

    static {
        NetworkType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private NetworkType(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) $VALUES.clone();
    }
}
