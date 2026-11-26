
// ===== FILE: com/wispr/grpc/GrpcChannelProvider.java =====
package com.wispr.grpc;

import android.content.Context;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.data.experiment.DictationReliabilityConfig;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.grpc.ConnectivityState;
import io.grpc.okhttp.C2546c;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p000.C3392lc;
import p000.ec4;
import p000.qq0;
import p000.r96;
import p000.sx2;
import p000.yk3;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/grpc/GrpcChannelProvider;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", DiagnosticsTracker.HOST_KEY, "Lcom/wispr/data/experiment/DictationReliabilityConfig;", "config", "Lyk3;", "channelFor", "(Ljava/lang/String;Lcom/wispr/data/experiment/DictationReliabilityConfig;)Lyk3;", "", "warm", "(Ljava/lang/String;Lcom/wispr/data/experiment/DictationReliabilityConfig;)V", "shutdown", "()V", "Landroid/content/Context;", "lock", "Ljava/lang/Object;", "", "channels", "Ljava/util/Map;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GrpcChannelProvider {
    private final Context appContext;
    private final Map<String, yk3> channels;
    private final Object lock;

    public GrpcChannelProvider(Context context) {
        context.getClass();
        this.appContext = context;
        this.lock = new Object();
        this.channels = new LinkedHashMap();
    }

    public final yk3 channelFor(String host, DictationReliabilityConfig config) {
        host.getClass();
        config.getClass();
        synchronized (this.lock) {
            yk3 yk3Var = this.channels.get(host);
            if (yk3Var != null && !yk3Var.mo12879j() && !yk3Var.mo12880k()) {
                return yk3Var;
            }
            if (yk3Var != null) {
                this.channels.remove(host);
            }
            C2546c m12907e = C2546c.m12907e(host);
            m12907e.m12911h();
            C2546c m18353a = qq0.m18353a(m12907e);
            m18353a.m12909f();
            long keepAliveTimeoutMs = config.getKeepAliveTimeoutMs();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ec4.m9981n("keepalive timeout must be positive", keepAliveTimeoutMs > 0);
            long nanos = timeUnit.toNanos(keepAliveTimeoutMs);
            m18353a.f22211j = nanos;
            m18353a.f22211j = Math.max(nanos, 10000000L);
            m18353a.f22213l = true;
            m18353a.mo12888b(config.getChannelIdleTimeoutSeconds());
            m18353a.mo12889c(r96.f36213a.m18531j());
            C3392lc c3392lc = new C3392lc();
            c3392lc.f30091a = m18353a;
            VarHandle.storeStoreFence();
            c3392lc.f30092b = this.appContext;
            yk3 mo12887a = c3392lc.mo12887a();
            this.channels.put(host, mo12887a);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcChannelProvider: created channel to ".concat(host));
            return mo12887a;
        }
    }

    public final void shutdown() {
        synchronized (this.lock) {
            Iterator<T> it = this.channels.values().iterator();
            while (it.hasNext()) {
                try {
                    ((yk3) it.next()).mo12881l();
                } catch (Exception e) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "GrpcChannelProvider: error shutting down channel: " + e.getMessage(), (Throwable) null, 4, (Object) null);
                }
            }
            this.channels.clear();
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcChannelProvider: all channels shut down");
        }
    }

    public final void warm(String host, DictationReliabilityConfig config) {
        host.getClass();
        config.getClass();
        try {
            ConnectivityState mo12878i = channelFor(host, config).mo12878i();
            if (mo12878i != ConnectivityState.f21849e) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "GrpcChannelProvider: warming " + host + " from " + mo12878i);
            }
        } catch (Exception e) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), sx2.m19184p("GrpcChannelProvider: failed to warm ", host, ": ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }
}

// ===== FILE: com/wispr/grpc/GrpcChannelProviderKt.java =====
package com.wispr.grpc;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"GRPC_PORT", "", "KEEP_ALIVE_TIME_SECONDS", "", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GrpcChannelProviderKt {
    private static final int GRPC_PORT = 443;
    private static final long KEEP_ALIVE_TIME_SECONDS = 4;
}

// ===== FILE: com/wispr/grpc/GrpcChannelProvider_Factory.java =====
package com.wispr.grpc;

import android.content.Context;
import p000.xw4;

/* loaded from: classes2.dex */
public final class GrpcChannelProvider_Factory implements xw4 {
    private final xw4 appContextProvider;

    private GrpcChannelProvider_Factory(xw4 xw4Var) {
        this.appContextProvider = xw4Var;
    }

    public static GrpcChannelProvider_Factory create(xw4 xw4Var) {
        return new GrpcChannelProvider_Factory(xw4Var);
    }

    public static GrpcChannelProvider newInstance(Context context) {
        return new GrpcChannelProvider(context);
    }

    @Override // p000.yw4
    public GrpcChannelProvider get() {
        return newInstance((Context) this.appContextProvider.get());
    }
}

// ===== FILE: com/wispr/grpc/GrpcGeoProber$maybeProbeAfterRequest$1.java =====
package com.wispr.grpc;

import flow_api.p014v1.LanguageOuterClass;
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
@sz0(m19200c = "com.wispr.grpc.GrpcGeoProber$maybeProbeAfterRequest$1", m19201f = "GrpcGeoProber.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_GEORGIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class GrpcGeoProber$maybeProbeAfterRequest$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ GrpcGeoProber this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrpcGeoProber$maybeProbeAfterRequest$1(GrpcGeoProber grpcGeoProber, nv0<? super GrpcGeoProber$maybeProbeAfterRequest$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = grpcGeoProber;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new GrpcGeoProber$maybeProbeAfterRequest$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((GrpcGeoProber$maybeProbeAfterRequest$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object runProbe;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            GrpcGeoProber grpcGeoProber = this.this$0;
            this.label = 1;
            runProbe = grpcGeoProber.runProbe(this);
            if (runProbe == coroutineSingletons) {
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

// ===== FILE: com/wispr/grpc/GrpcGeoProber$runProbe$1.java =====
package com.wispr.grpc;

import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.grpc.GrpcGeoProber", m19201f = "GrpcGeoProber.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SANSKRIT_VALUE, 107}, m19203m = "runProbe", m19204v = 2)
/* loaded from: classes2.dex */
public final class GrpcGeoProber$runProbe$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrpcGeoProber this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrpcGeoProber$runProbe$1(GrpcGeoProber grpcGeoProber, nv0<? super GrpcGeoProber$runProbe$1> nv0Var) {
        super(nv0Var);
        this.this$0 = grpcGeoProber;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object runProbe;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runProbe = this.this$0.runProbe(this);
        return runProbe;
    }
}

// ===== FILE: com/wispr/grpc/GrpcGeoProber$runProbe$pingResults$1$1.java =====
package com.wispr.grpc;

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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/grpc/PingResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.grpc.GrpcGeoProber$runProbe$pingResults$1$1", m19201f = "GrpcGeoProber.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class GrpcGeoProber$runProbe$pingResults$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PingResult>, Object> {
    final /* synthetic */ String $modelId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrpcGeoProber$runProbe$pingResults$1$1(String str, nv0<? super GrpcGeoProber$runProbe$pingResults$1$1> nv0Var) {
        super(2, nv0Var);
        this.$modelId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new GrpcGeoProber$runProbe$pingResults$1$1(this.$modelId, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super PingResult> nv0Var) {
        return ((GrpcGeoProber$runProbe$pingResults$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        return new PingResult(this.$modelId, GrpcGeoProber.INSTANCE.tcpPing(GrpcGeoProberKt.grpcHostForModelId(this.$modelId), 443));
    }
}

// ===== FILE: com/wispr/grpc/GrpcGeoProber.java =====
package com.wispr.grpc;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.GeoApi;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.C2467i5;
import p000.db0;
import p000.jk5;
import p000.n55;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.te1;
import p000.x63;
import p000.y02;
import p000.y54;
import p000.y63;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, m14736d2 = {"Lcom/wispr/grpc/GrpcGeoProber;", "", "Lx63;", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lx63;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "isEnabled", "()Z", "", "runProbe", "(Lnv0;)Ljava/lang/Object;", "", "getBestModelId", "()Ljava/lang/String;", "maybeProbeAfterRequest", "()V", "Lx63;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "bestModelId", "Ljava/lang/String;", "", "lastProbeTime", "Ljava/lang/Long;", "probeInFlight", "Z", "Lcom/wispr/flow/openapi/apis/GeoApi;", "geoApi$delegate", "Ly63;", "getGeoApi", "()Lcom/wispr/flow/openapi/apis/GeoApi;", "geoApi", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GrpcGeoProber {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AnalyticsInteractor analyticsInteractor;
    private final x63 authenticatorRepository;
    private volatile String bestModelId;

    /* renamed from: geoApi$delegate, reason: from kotlin metadata */
    private final y63 geoApi;
    private volatile Long lastProbeTime;
    private volatile boolean probeInFlight;
    private final CoroutineScope scope;

    public GrpcGeoProber(x63 x63Var, AnalyticsInteractor analyticsInteractor) {
        x63Var.getClass();
        analyticsInteractor.getClass();
        this.authenticatorRepository = x63Var;
        this.analyticsInteractor = analyticsInteractor;
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.scope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e));
        this.bestModelId = SharedBuildConfig.INSTANCE.getBasetenModelId();
        C2467i5 c2467i5 = new C2467i5(29);
        c2467i5.f21241e = this;
        VarHandle.storeStoreFence();
        this.geoApi = C3243a.m14746b(c2467i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeoApi geoApi_delegate$lambda$0(GrpcGeoProber grpcGeoProber) {
        y54 y54Var = new y54();
        y54Var.m21169a(((AuthenticatorRepository) ((te1) grpcGeoProber.authenticatorRepository).get()).getAuthInterceptor());
        return (GeoApi) new jk5(y54Var, null, false, null, 14, null).m14250a(GeoApi.class);
    }

    private final GeoApi getGeoApi() {
        return (GeoApi) this.geoApi.getF27288d();
    }

    private final boolean isEnabled() {
        return AnalyticsInteractor.isFeatureEnabled$default(this.analyticsInteractor, RemoteConfigKeys.GrpcGeoProbing.getKey(), false, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maybeProbeAfterRequest$lambda$0(GrpcGeoProber grpcGeoProber, Throwable th) {
        if (th != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(grpcGeoProber), db0.m9159i("gRPC geo probe failed: ", th.getMessage()), (Throwable) null, 4, (Object) null);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|(3:16|(4:20|13|14|(5:21|(4:24|(3:26|27|28)(1:30)|29|22)|31|32|(3:34|35|36)(2:37|(9:39|(1:41)(2:51|(3:52|(1:54)|55))|42|(2:45|43)|46|47|48|49|50)(2:59|60)))(0))|18)(0))(2:61|62))(1:63))(3:83|84|(2:86|18))|64|(3:66|67|68)(4:69|(1:71)|72|(3:74|75|76)(6:77|(2:80|78)|81|82|14|(0)(0)))))|7|(0)(0)|64|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0055, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x021d, code lost:
    
        com.wispr.util.FlowLoggerKt.loge(com.wispr.util.KotlinExtensionKt.tag(r12), "gRPC geo probe: unexpected error: " + r13.getMessage(), (java.lang.Throwable) r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00fe A[Catch: all -> 0x0052, Exception -> 0x0055, TryCatch #1 {Exception -> 0x0055, blocks: (B:12:0x004d, B:13:0x0120, B:14:0x00f8, B:16:0x00fe, B:21:0x0127, B:22:0x0132, B:24:0x0138, B:27:0x0145, B:32:0x0149, B:34:0x014f, B:37:0x015d, B:39:0x0167, B:42:0x019e, B:43:0x01b9, B:45:0x01bf, B:47:0x01ea, B:51:0x0172, B:52:0x0180, B:55:0x0198, B:59:0x0217, B:60:0x021c, B:63:0x005e, B:64:0x0080, B:66:0x0088, B:69:0x00a4, B:71:0x00aa, B:72:0x00ac, B:74:0x00b2, B:77:0x00c0, B:78:0x00cd, B:80:0x00d3, B:82:0x00e9, B:84:0x0072), top: B:7:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0127 A[Catch: all -> 0x0052, Exception -> 0x0055, TryCatch #1 {Exception -> 0x0055, blocks: (B:12:0x004d, B:13:0x0120, B:14:0x00f8, B:16:0x00fe, B:21:0x0127, B:22:0x0132, B:24:0x0138, B:27:0x0145, B:32:0x0149, B:34:0x014f, B:37:0x015d, B:39:0x0167, B:42:0x019e, B:43:0x01b9, B:45:0x01bf, B:47:0x01ea, B:51:0x0172, B:52:0x0180, B:55:0x0198, B:59:0x0217, B:60:0x021c, B:63:0x005e, B:64:0x0080, B:66:0x0088, B:69:0x00a4, B:71:0x00aa, B:72:0x00ac, B:74:0x00b2, B:77:0x00c0, B:78:0x00cd, B:80:0x00d3, B:82:0x00e9, B:84:0x0072), top: B:7:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0088 A[Catch: all -> 0x0052, Exception -> 0x0055, TRY_LEAVE, TryCatch #1 {Exception -> 0x0055, blocks: (B:12:0x004d, B:13:0x0120, B:14:0x00f8, B:16:0x00fe, B:21:0x0127, B:22:0x0132, B:24:0x0138, B:27:0x0145, B:32:0x0149, B:34:0x014f, B:37:0x015d, B:39:0x0167, B:42:0x019e, B:43:0x01b9, B:45:0x01bf, B:47:0x01ea, B:51:0x0172, B:52:0x0180, B:55:0x0198, B:59:0x0217, B:60:0x021c, B:63:0x005e, B:64:0x0080, B:66:0x0088, B:69:0x00a4, B:71:0x00aa, B:72:0x00ac, B:74:0x00b2, B:77:0x00c0, B:78:0x00cd, B:80:0x00d3, B:82:0x00e9, B:84:0x0072), top: B:7:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a4 A[Catch: all -> 0x0052, Exception -> 0x0055, TRY_ENTER, TryCatch #1 {Exception -> 0x0055, blocks: (B:12:0x004d, B:13:0x0120, B:14:0x00f8, B:16:0x00fe, B:21:0x0127, B:22:0x0132, B:24:0x0138, B:27:0x0145, B:32:0x0149, B:34:0x014f, B:37:0x015d, B:39:0x0167, B:42:0x019e, B:43:0x01b9, B:45:0x01bf, B:47:0x01ea, B:51:0x0172, B:52:0x0180, B:55:0x0198, B:59:0x0217, B:60:0x021c, B:63:0x005e, B:64:0x0080, B:66:0x0088, B:69:0x00a4, B:71:0x00aa, B:72:0x00ac, B:74:0x00b2, B:77:0x00c0, B:78:0x00cd, B:80:0x00d3, B:82:0x00e9, B:84:0x0072), top: B:7:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x011f -> B:13:0x0120). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runProbe(nv0<? super Unit> nv0Var) {
        GrpcGeoProber$runProbe$1 grpcGeoProber$runProbe$1;
        int i;
        n55 n55Var;
        Iterator it;
        Collection collection;
        try {
            if (nv0Var instanceof GrpcGeoProber$runProbe$1) {
                grpcGeoProber$runProbe$1 = (GrpcGeoProber$runProbe$1) nv0Var;
                int i2 = grpcGeoProber$runProbe$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    grpcGeoProber$runProbe$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = grpcGeoProber$runProbe$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = grpcGeoProber$runProbe$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        this.probeInFlight = true;
                        this.lastProbeTime = new Long(System.currentTimeMillis());
                        GeoApi geoApi = getGeoApi();
                        grpcGeoProber$runProbe$1.label = 1;
                        obj = geoApi.getGrpcServerList(grpcGeoProber$runProbe$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (i == 1) {
                        AbstractC3244b.m14748b(obj);
                    } else {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        collection = (Collection) grpcGeoProber$runProbe$1.L$8;
                        it = (Iterator) grpcGeoProber$runProbe$1.L$5;
                        Collection collection2 = (Collection) grpcGeoProber$runProbe$1.L$4;
                        AbstractC3244b.m14748b(obj);
                        collection.add((PingResult) obj);
                        collection = collection2;
                        if (it.hasNext()) {
                            Deferred deferred = (Deferred) it.next();
                            grpcGeoProber$runProbe$1.L$0 = null;
                            grpcGeoProber$runProbe$1.L$1 = null;
                            grpcGeoProber$runProbe$1.L$2 = null;
                            grpcGeoProber$runProbe$1.L$3 = null;
                            grpcGeoProber$runProbe$1.L$4 = collection;
                            grpcGeoProber$runProbe$1.L$5 = it;
                            grpcGeoProber$runProbe$1.L$6 = null;
                            grpcGeoProber$runProbe$1.L$7 = null;
                            grpcGeoProber$runProbe$1.L$8 = collection;
                            grpcGeoProber$runProbe$1.label = 2;
                            obj = deferred.mo15278q0(grpcGeoProber$runProbe$1);
                            if (obj != coroutineSingletons) {
                                collection2 = collection;
                                collection.add((PingResult) obj);
                                collection = collection2;
                                if (it.hasNext()) {
                                    List<PingResult> list = (List) collection;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list) {
                                        if (((PingResult) obj2).getLatencyMs() != null) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "gRPC geo probe: all servers unreachable, keeping current model ID", (Throwable) null, 4, (Object) null);
                                        return Unit.f27308a;
                                    }
                                    Iterator it2 = arrayList.iterator();
                                    if (!it2.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    Object next = it2.next();
                                    if (it2.hasNext()) {
                                        Long latencyMs = ((PingResult) next).getLatencyMs();
                                        latencyMs.getClass();
                                        long longValue = latencyMs.longValue();
                                        do {
                                            Object next2 = it2.next();
                                            Long latencyMs2 = ((PingResult) next2).getLatencyMs();
                                            latencyMs2.getClass();
                                            long longValue2 = latencyMs2.longValue();
                                            if (longValue > longValue2) {
                                                next = next2;
                                                longValue = longValue2;
                                            }
                                        } while (it2.hasNext());
                                    }
                                    PingResult pingResult = (PingResult) next;
                                    String tag = KotlinExtensionKt.tag(this);
                                    String modelId = pingResult.getModelId();
                                    Long latencyMs3 = pingResult.getLatencyMs();
                                    ArrayList arrayList2 = new ArrayList(ok0.m17613p(list, 10));
                                    for (PingResult pingResult2 : list) {
                                        arrayList2.add(pingResult2.getModelId() + "=" + pingResult2.getLatencyMs() + "ms");
                                    }
                                    FlowLoggerKt.logd(tag, "gRPC geo probe complete: winner=" + modelId + " latency=" + latencyMs3 + "ms results=" + arrayList2);
                                    this.bestModelId = pingResult.getModelId();
                                    return Unit.f27308a;
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                    n55Var = (n55) obj;
                    if (n55Var.f31929a.f33011U) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "gRPC geo probe: server list request failed HTTP " + n55Var.f31929a.f33015v, (Throwable) null, 4, (Object) null);
                        return Unit.f27308a;
                    }
                    List list2 = (List) n55Var.f31930b;
                    if (list2 == null) {
                        list2 = EmptyList.f27311d;
                    }
                    if (list2.isEmpty()) {
                        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "gRPC geo probe: server list was empty, keeping current model ID", (Throwable) null, 4, (Object) null);
                        return Unit.f27308a;
                    }
                    ArrayList arrayList3 = new ArrayList(ok0.m17613p(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(BuildersKt.m15238b(this.scope, null, new GrpcGeoProber$runProbe$pingResults$1$1((String) it3.next(), null), 3));
                    }
                    ArrayList arrayList4 = new ArrayList(ok0.m17613p(arrayList3, 10));
                    it = arrayList3.iterator();
                    collection = arrayList4;
                    if (it.hasNext()) {
                    }
                }
            }
            if (i != 0) {
            }
            n55Var = (n55) obj;
            if (n55Var.f31929a.f33011U) {
            }
        } finally {
            this.probeInFlight = false;
        }
        grpcGeoProber$runProbe$1 = new GrpcGeoProber$runProbe$1(this, nv0Var);
        Object obj3 = grpcGeoProber$runProbe$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = grpcGeoProber$runProbe$1.label;
    }

    public final String getBestModelId() {
        return !isEnabled() ? SharedBuildConfig.INSTANCE.getBasetenModelId() : this.bestModelId;
    }

    public final void maybeProbeAfterRequest() {
        if (isEnabled()) {
            long currentTimeMillis = System.currentTimeMillis();
            Long l = this.lastProbeTime;
            if ((l == null || currentTimeMillis - l.longValue() >= 600000) && !this.probeInFlight) {
                Job m15240d = BuildersKt.m15240d(this.scope, null, null, new GrpcGeoProber$maybeProbeAfterRequest$1(this, null), 3);
                y02 y02Var = new y02(2);
                y02Var.f42858e = this;
                VarHandle.storeStoreFence();
                ((JobSupport) m15240d).mo15326K(y02Var);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/grpc/GrpcGeoProber$Companion;", "", "<init>", "()V", "tcpPing", "", DiagnosticsTracker.HOST_KEY, "", "port", "", "(Ljava/lang/String;I)Ljava/lang/Long;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Long tcpPing(String host, int port) {
            host.getClass();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                Socket socket = new Socket();
                try {
                    socket.connect(new InetSocketAddress(host, port), 3000);
                    socket.close();
                    return Long.valueOf(System.currentTimeMillis() - currentTimeMillis);
                } finally {
                }
            } catch (Exception unused) {
                return null;
            }
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/grpc/GrpcGeoProberKt.java =====
package com.wispr.grpc;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14736d2 = {"PROBE_INTERVAL_MS", "", "GRPC_PORT", "", "TCP_TIMEOUT_MS", "grpcHostForModelId", "", "modelId", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GrpcGeoProberKt {
    private static final int GRPC_PORT = 443;
    private static final long PROBE_INTERVAL_MS = 600000;
    private static final int TCP_TIMEOUT_MS = 3000;

    public static final String grpcHostForModelId(String str) {
        str.getClass();
        return "model-" + str + ".grpc.api.baseten.co";
    }
}

// ===== FILE: com/wispr/grpc/GrpcGeoProber_Factory.java =====
package com.wispr.grpc;

import com.wispr.analytics.AnalyticsInteractor;
import p000.te1;
import p000.x63;
import p000.xw4;

/* loaded from: classes2.dex */
public final class GrpcGeoProber_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 authenticatorRepositoryProvider;

    private GrpcGeoProber_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.authenticatorRepositoryProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static GrpcGeoProber_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new GrpcGeoProber_Factory(xw4Var, xw4Var2);
    }

    public static GrpcGeoProber newInstance(x63 x63Var, AnalyticsInteractor analyticsInteractor) {
        return new GrpcGeoProber(x63Var, analyticsInteractor);
    }

    @Override // p000.yw4
    public GrpcGeoProber get() {
        return newInstance(te1.m19405a(this.authenticatorRepositoryProvider), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/grpc/PingResult.java =====
package com.wispr.grpc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/grpc/PingResult;", "", "modelId", "", "latencyMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getModelId", "()Ljava/lang/String;", "getLatencyMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/wispr/grpc/PingResult;", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class PingResult {
    private final Long latencyMs;
    private final String modelId;

    public PingResult(String str, Long l) {
        str.getClass();
        this.modelId = str;
        this.latencyMs = l;
    }

    public static /* synthetic */ PingResult copy$default(PingResult pingResult, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pingResult.modelId;
        }
        if ((i & 2) != 0) {
            l = pingResult.latencyMs;
        }
        return pingResult.copy(str, l);
    }

    /* renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getLatencyMs() {
        return this.latencyMs;
    }

    public final PingResult copy(String modelId, Long latencyMs) {
        modelId.getClass();
        return new PingResult(modelId, latencyMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PingResult)) {
            return false;
        }
        PingResult pingResult = (PingResult) other;
        return Intrinsics.m14858c(this.modelId, pingResult.modelId) && Intrinsics.m14858c(this.latencyMs, pingResult.latencyMs);
    }

    public final Long getLatencyMs() {
        return this.latencyMs;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public int hashCode() {
        int hashCode = this.modelId.hashCode() * 31;
        Long l = this.latencyMs;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "PingResult(modelId=" + this.modelId + ", latencyMs=" + this.latencyMs + ")";
    }
}
