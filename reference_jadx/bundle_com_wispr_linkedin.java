
// ===== FILE: com/wispr/linkedin/ConnectAttempt.java =====
package com.wispr.linkedin;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/linkedin/ConnectAttempt;", "", DiagnosticsEntry.ID_KEY, "", "source", "Lcom/wispr/linkedin/LinkedInConnectSource;", "startedAtElapsedMs", "<init>", "(JLcom/wispr/linkedin/LinkedInConnectSource;J)V", "getId", "()J", "getSource", "()Lcom/wispr/linkedin/LinkedInConnectSource;", "getStartedAtElapsedMs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class ConnectAttempt {
    private final long id;
    private final LinkedInConnectSource source;
    private final long startedAtElapsedMs;

    public ConnectAttempt(long j, LinkedInConnectSource linkedInConnectSource, long j2) {
        linkedInConnectSource.getClass();
        this.id = j;
        this.source = linkedInConnectSource;
        this.startedAtElapsedMs = j2;
    }

    public static /* synthetic */ ConnectAttempt copy$default(ConnectAttempt connectAttempt, long j, LinkedInConnectSource linkedInConnectSource, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = connectAttempt.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            linkedInConnectSource = connectAttempt.source;
        }
        LinkedInConnectSource linkedInConnectSource2 = linkedInConnectSource;
        if ((i & 4) != 0) {
            j2 = connectAttempt.startedAtElapsedMs;
        }
        return connectAttempt.copy(j3, linkedInConnectSource2, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final LinkedInConnectSource getSource() {
        return this.source;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStartedAtElapsedMs() {
        return this.startedAtElapsedMs;
    }

    public final ConnectAttempt copy(long id, LinkedInConnectSource source, long startedAtElapsedMs) {
        source.getClass();
        return new ConnectAttempt(id, source, startedAtElapsedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectAttempt)) {
            return false;
        }
        ConnectAttempt connectAttempt = (ConnectAttempt) other;
        return this.id == connectAttempt.id && this.source == connectAttempt.source && this.startedAtElapsedMs == connectAttempt.startedAtElapsedMs;
    }

    public final long getId() {
        return this.id;
    }

    public final LinkedInConnectSource getSource() {
        return this.source;
    }

    public final long getStartedAtElapsedMs() {
        return this.startedAtElapsedMs;
    }

    public int hashCode() {
        return Long.hashCode(this.startedAtElapsedMs) + ((this.source.hashCode() + (Long.hashCode(this.id) * 31)) * 31);
    }

    public String toString() {
        return "ConnectAttempt(id=" + this.id + ", source=" + this.source + ", startedAtElapsedMs=" + this.startedAtElapsedMs + ")";
    }
}

// ===== FILE: com/wispr/linkedin/LastCallback.java =====
package com.wispr.linkedin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/linkedin/LastCallback;", "", "uri", "", "atElapsedMs", "", "<init>", "(Ljava/lang/String;J)V", "getUri", "()Ljava/lang/String;", "getAtElapsedMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class LastCallback {
    private final long atElapsedMs;
    private final String uri;

    public LastCallback(String str, long j) {
        str.getClass();
        this.uri = str;
        this.atElapsedMs = j;
    }

    public static /* synthetic */ LastCallback copy$default(LastCallback lastCallback, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lastCallback.uri;
        }
        if ((i & 2) != 0) {
            j = lastCallback.atElapsedMs;
        }
        return lastCallback.copy(str, j);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAtElapsedMs() {
        return this.atElapsedMs;
    }

    public final LastCallback copy(String uri, long atElapsedMs) {
        uri.getClass();
        return new LastCallback(uri, atElapsedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastCallback)) {
            return false;
        }
        LastCallback lastCallback = (LastCallback) other;
        return Intrinsics.m14858c(this.uri, lastCallback.uri) && this.atElapsedMs == lastCallback.atElapsedMs;
    }

    public final long getAtElapsedMs() {
        return this.atElapsedMs;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return Long.hashCode(this.atElapsedMs) + (this.uri.hashCode() * 31);
    }

    public String toString() {
        return "LastCallback(uri=" + this.uri + ", atElapsedMs=" + this.atElapsedMs + ")";
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInAnalytics.java =====
package com.wispr.linkedin;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.ClientContextKt;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0018¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInAnalytics;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "connectScreenViewed", "", "connectClicked", "source", "Lcom/wispr/linkedin/LinkedInConnectSource;", "connectCompleted", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/linkedin/LinkedInConnectOutcome;", "failureReason", "", "successViewed", "successCtaClicked", "disconnectClicked", "capture", "event", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInAnalytics {
    private final AnalyticsInteractor analyticsInteractor;

    public LinkedInAnalytics(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
    }

    private final void capture(AnalyticsEvent event) {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, event, null, null, null, null, 30, null);
    }

    public final void connectClicked(LinkedInConnectSource source) {
        source.getClass();
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.ConnectClicked(ClientContextKt.analyticsPropertiesWithClientContext(new Pair(AnalyticsEvent.Property.SOURCE.getKey(), source.getAnalyticsValue()))));
    }

    public final void connectCompleted(LinkedInConnectOutcome outcome, LinkedInConnectSource source, String failureReason) {
        outcome.getClass();
        source.getClass();
        Map<String, Object> analyticsPropertiesWithClientContext = ClientContextKt.analyticsPropertiesWithClientContext(new Pair(AnalyticsEvent.Property.OUTCOME.getKey(), outcome.getAnalyticsValue()), new Pair(AnalyticsEvent.Property.SOURCE.getKey(), source.getAnalyticsValue()));
        MapBuilder mapBuilder = new MapBuilder();
        if (failureReason != null) {
            mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), failureReason);
        }
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.ConnectCompleted(C3248c.m14842j(analyticsPropertiesWithClientContext, mapBuilder.m14824b())));
    }

    public final void connectScreenViewed() {
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.ConnectModalViewed(ClientContextKt.analyticsPropertiesWithClientContext(new Pair[0])));
    }

    public final void disconnectClicked(LinkedInConnectSource source) {
        source.getClass();
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.DisconnectClicked(ClientContextKt.analyticsPropertiesWithClientContext(new Pair(AnalyticsEvent.Property.SOURCE.getKey(), source.getAnalyticsValue()))));
    }

    public final void successCtaClicked() {
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.SuccessModalCtaClicked(ClientContextKt.analyticsPropertiesWithClientContext(new Pair[0])));
    }

    public final void successViewed() {
        capture(new AnalyticsEvent.LinkedInAnalyticsEvent.SuccessModalViewed(ClientContextKt.analyticsPropertiesWithClientContext(new Pair[0])));
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInAnalytics_Factory.java =====
package com.wispr.linkedin;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LinkedInAnalytics_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private LinkedInAnalytics_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static LinkedInAnalytics_Factory create(xw4 xw4Var) {
        return new LinkedInAnalytics_Factory(xw4Var);
    }

    public static LinkedInAnalytics newInstance(AnalyticsInteractor analyticsInteractor) {
        return new LinkedInAnalytics(analyticsInteractor);
    }

    @Override // p000.yw4
    public LinkedInAnalytics get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager$armTimeout$job$1.java =====
package com.wispr.linkedin;

import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sx2;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInConnectManager$armTimeout$job$1", m19201f = "LinkedInConnectManager.kt", m19202l = {433}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInConnectManager$armTimeout$job$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ ConnectAttempt $candidate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LinkedInConnectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectManager$armTimeout$job$1(LinkedInConnectManager linkedInConnectManager, ConnectAttempt connectAttempt, nv0<? super LinkedInConnectManager$armTimeout$job$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInConnectManager;
        this.$candidate = connectAttempt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        LinkedInConnectManager$armTimeout$job$1 linkedInConnectManager$armTimeout$job$1 = new LinkedInConnectManager$armTimeout$job$1(this.this$0, this.$candidate, nv0Var);
        linkedInConnectManager$armTimeout$job$1.L$0 = obj;
        return linkedInConnectManager$armTimeout$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((LinkedInConnectManager$armTimeout$job$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConnectAttempt resolveAttempt;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.m15300b(120000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        resolveAttempt = this.this$0.resolveAttempt(this.$candidate.getId());
        if (resolveAttempt != null) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), sx2.m19179k(this.$candidate.getId(), "#linkedin: connect attempt ", " timed out with no callback"), (Throwable) null, 4, (Object) null);
            mutableStateFlow = this.this$0._connectionState;
            mutableStateFlow.setValue(LinkedInConnectionState.NotConnected.INSTANCE);
            mutableStateFlow2 = this.this$0._pendingLaunch;
            mutableStateFlow2.setValue(null);
            this.this$0.refreshStatus();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager$disconnect$1.java =====
package com.wispr.linkedin;

import com.wispr.flow.openapi.models.LinkedInDisconnectResponse;
import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.linkedin.LinkedInOutcome;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInConnectManager$disconnect$1", m19201f = "LinkedInConnectManager.kt", m19202l = {356}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInConnectManager$disconnect$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    int label;
    final /* synthetic */ LinkedInConnectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectManager$disconnect$1(LinkedInConnectManager linkedInConnectManager, long j, nv0<? super LinkedInConnectManager$disconnect$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInConnectManager;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LinkedInConnectManager$disconnect$1(this.this$0, this.$generation, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((LinkedInConnectManager$disconnect$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        x63 x63Var;
        AtomicBoolean atomicBoolean2;
        AtomicLong atomicLong;
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                x63Var = this.this$0.repository;
                LinkedInRepository linkedInRepository = (LinkedInRepository) ((te1) x63Var).get();
                this.label = 1;
                obj = linkedInRepository.disconnect(this);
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
            LinkedInDisconnectResponse linkedInDisconnectResponse = (LinkedInDisconnectResponse) obj;
            atomicBoolean2 = this.this$0.disconnectInFlight;
            atomicBoolean2.set(false);
            long j = this.$generation;
            atomicLong = this.this$0.authGeneration;
            if (j != atomicLong.get()) {
                return Unit.f27308a;
            }
            if (linkedInDisconnectResponse == null || !linkedInDisconnectResponse.getDisconnected()) {
                this.this$0.publishOutcome(LinkedInOutcome.DisconnectFailed.INSTANCE);
            } else {
                mutableStateFlow = this.this$0._connectionState;
                mutableStateFlow.setValue(LinkedInConnectionState.NotConnected.INSTANCE);
                this.this$0.publishOutcome(LinkedInOutcome.Disconnected.INSTANCE);
            }
            return Unit.f27308a;
        } catch (Throwable th) {
            atomicBoolean = this.this$0.disconnectInFlight;
            atomicBoolean.set(false);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager$refreshStatus$1.java =====
package com.wispr.linkedin;

import com.wispr.flow.openapi.models.LinkedInStatusResponse;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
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
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInConnectManager$refreshStatus$1", m19201f = "LinkedInConnectManager.kt", m19202l = {162}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInConnectManager$refreshStatus$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ LinkedInConnectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectManager$refreshStatus$1(LinkedInConnectManager linkedInConnectManager, nv0<? super LinkedInConnectManager$refreshStatus$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInConnectManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LinkedInConnectManager$refreshStatus$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((LinkedInConnectManager$refreshStatus$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[Catch: all -> 0x0014, TRY_ENTER, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0010, B:7:0x0051, B:8:0x0020, B:11:0x002e), top: B:5:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:7:0x0051). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        boolean compareAndSet;
        AtomicBoolean atomicBoolean3;
        AtomicBoolean atomicBoolean4;
        AtomicLong atomicLong;
        x63 x63Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            atomicBoolean2 = this.this$0.statusRefreshPending;
            compareAndSet = atomicBoolean2.compareAndSet(true, false);
            LinkedInConnectManager linkedInConnectManager = this.this$0;
            if (compareAndSet) {
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j = this.J$0;
            LinkedInConnectManager linkedInConnectManager2 = (LinkedInConnectManager) this.L$0;
            try {
                AbstractC3244b.m14748b(obj);
                linkedInConnectManager2.applyStatus((LinkedInStatusResponse) obj, j);
                atomicBoolean2 = this.this$0.statusRefreshPending;
                compareAndSet = atomicBoolean2.compareAndSet(true, false);
                LinkedInConnectManager linkedInConnectManager3 = this.this$0;
                if (compareAndSet) {
                    atomicLong = linkedInConnectManager3.authGeneration;
                    j = atomicLong.get();
                    linkedInConnectManager2 = this.this$0;
                    x63Var = linkedInConnectManager2.repository;
                    LinkedInRepository linkedInRepository = (LinkedInRepository) ((te1) x63Var).get();
                    this.L$0 = linkedInConnectManager2;
                    this.J$0 = j;
                    this.label = 1;
                    obj = linkedInRepository.fetchStatus(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    linkedInConnectManager2.applyStatus((LinkedInStatusResponse) obj, j);
                    atomicBoolean2 = this.this$0.statusRefreshPending;
                    compareAndSet = atomicBoolean2.compareAndSet(true, false);
                    LinkedInConnectManager linkedInConnectManager32 = this.this$0;
                    if (compareAndSet) {
                        atomicBoolean3 = linkedInConnectManager32.statusRefreshInFlight;
                        atomicBoolean3.set(false);
                        atomicBoolean4 = this.this$0.statusRefreshPending;
                        if (atomicBoolean4.get()) {
                            this.this$0.refreshStatus();
                        }
                        return Unit.f27308a;
                    }
                }
            } catch (Throwable th) {
                atomicBoolean = this.this$0.statusRefreshInFlight;
                atomicBoolean.set(false);
                throw th;
            }
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager$startConnect$1.java =====
package com.wispr.linkedin;

import com.wispr.linkedin.LinkedInOutcome;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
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
import p000.te1;
import p000.x63;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInConnectManager$startConnect$1", m19201f = "LinkedInConnectManager.kt", m19202l = {193}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInConnectManager$startConnect$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ ConnectAttempt $candidate;
    final /* synthetic */ LinkedInConnectSource $source;
    int label;
    final /* synthetic */ LinkedInConnectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInConnectManager$startConnect$1(LinkedInConnectManager linkedInConnectManager, LinkedInConnectSource linkedInConnectSource, ConnectAttempt connectAttempt, nv0<? super LinkedInConnectManager$startConnect$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInConnectManager;
        this.$source = linkedInConnectSource;
        this.$candidate = connectAttempt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LinkedInConnectManager$startConnect$1(this.this$0, this.$source, this.$candidate, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((LinkedInConnectManager$startConnect$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x63 x63Var;
        AtomicReference atomicReference;
        MutableStateFlow mutableStateFlow;
        AtomicLong atomicLong;
        ConnectAttempt resolveAttempt;
        x63 x63Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            x63Var = this.this$0.repository;
            LinkedInRepository linkedInRepository = (LinkedInRepository) ((te1) x63Var).get();
            LinkedInConnectSource linkedInConnectSource = this.$source;
            this.label = 1;
            obj = linkedInRepository.fetchAuthorizeUrl(linkedInConnectSource, this);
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
        String str = (String) obj;
        LinkedInConnectManager linkedInConnectManager = this.this$0;
        if (str == null) {
            resolveAttempt = linkedInConnectManager.resolveAttempt(this.$candidate.getId());
            if (resolveAttempt != null) {
                x63Var2 = this.this$0.analytics;
                ((LinkedInAnalytics) ((te1) x63Var2).get()).connectCompleted(LinkedInConnectOutcome.ERROR, this.$source, "authorize_url_unavailable");
                this.this$0.publishOutcome(LinkedInOutcome.ConnectFailed.INSTANCE);
                this.this$0.markNotConnectedAndReconcile();
            }
            return Unit.f27308a;
        }
        atomicReference = linkedInConnectManager.attempt;
        ConnectAttempt connectAttempt = (ConnectAttempt) atomicReference.get();
        if (connectAttempt == null || connectAttempt.getId() != this.$candidate.getId()) {
            return Unit.f27308a;
        }
        mutableStateFlow = this.this$0._pendingLaunch;
        atomicLong = this.this$0.launchIds;
        mutableStateFlow.setValue(new PendingLinkedInLaunch(atomicLong.incrementAndGet(), this.$candidate.getId(), this.$source, str));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager.java =====
package com.wispr.linkedin;

import android.os.SystemClock;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.models.LinkedInStatusResponse;
import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.linkedin.LinkedInOutcome;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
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
import p000.cd2;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.te1;
import p000.wd3;
import p000.x63;

@Metadata(m14735d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001mBU\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011B5\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010 \u001a\u00020\u0015¢\u0006\u0004\b \u0010\u0017J\r\u0010!\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u0017J\u0015\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b)\u0010\u001bJ\u0015\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00152\u0006\u00108\u001a\u000203H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00152\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010,J\u000f\u0010<\u001a\u00020\u0015H\u0002¢\u0006\u0004\b<\u0010\u0017J\u0017\u0010?\u001a\u00020\u00152\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0015H\u0002¢\u0006\u0004\bA\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010BR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010CR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010DR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010ER\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020G0J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010IR\u001f\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0J8\u0006¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010NR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010IR#\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0J8\u0006¢\u0006\f\n\u0004\bV\u0010L\u001a\u0004\bW\u0010NR\u001c\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u0014\u0010a\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010b\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010_R\u0014\u0010c\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010_R\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010fR\u0014\u0010h\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR\u0014\u0010i\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010_R(\u0010l\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020k\u0018\u00010j0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010Z¨\u0006n"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectManager;", "", "Lx63;", "Lcom/wispr/linkedin/LinkedInRepository;", "repository", "Lcom/wispr/linkedin/LinkedInAnalytics;", "analytics", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "elapsedRealtime", "", "isFeatureEnabled", "<init>", "(Lx63;Lx63;Lcom/wispr/auth/AuthenticatorRepository;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/wispr/linkedin/LinkedInFeatureGate;", "featureGate", "(Lx63;Lx63;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/linkedin/LinkedInFeatureGate;)V", "", "refreshStatus", "()V", "Lcom/wispr/linkedin/LinkedInConnectSource;", "source", "startConnect", "(Lcom/wispr/linkedin/LinkedInConnectSource;)V", "launchId", "claimLaunch", "(J)Z", "onLaunchHandled", "onReturnedToForeground", "onLaunchFailed", "", "uri", "onConnectSuccessDeepLink", "(Ljava/lang/String;)V", "reason", "onConnectErrorDeepLink", "(Ljava/lang/String;Ljava/lang/String;)V", "disconnect", "sequence", "consumeOutcome", "(J)V", "Lcom/wispr/flow/openapi/models/LinkedInStatusResponse;", "status", "generation", "applyStatus", "(Lcom/wispr/flow/openapi/models/LinkedInStatusResponse;J)V", DiagnosticsEntry.ID_KEY, "Lcom/wispr/linkedin/ConnectAttempt;", "resolveAttempt", "(J)Lcom/wispr/linkedin/ConnectAttempt;", "isDuplicateCallback", "(Ljava/lang/String;)Z", "candidate", "armTimeout", "(Lcom/wispr/linkedin/ConnectAttempt;)V", "cancelTimeout", "markNotConnectedAndReconcile", "Lcom/wispr/linkedin/LinkedInOutcome;", AuthSignalTelemetry.C1705a.OUTCOME, "publishOutcome", "(Lcom/wispr/linkedin/LinkedInOutcome;)V", "reset", "Lx63;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "_connectionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "connectionState", "Lkotlinx/coroutines/flow/StateFlow;", "getConnectionState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/linkedin/PendingLinkedInLaunch;", "_pendingLaunch", "pendingLaunch", "getPendingLaunch", "", "Lcom/wispr/linkedin/PendingLinkedInOutcome;", "_pendingOutcomes", "pendingOutcomes", "getPendingOutcomes", "Ljava/util/concurrent/atomic/AtomicReference;", "attempt", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/linkedin/LastCallback;", "lastCallback", "Ljava/util/concurrent/atomic/AtomicLong;", "attemptIds", "Ljava/util/concurrent/atomic/AtomicLong;", "launchIds", "claimedLaunchId", "handedOffAttemptId", "outcomeSequence", "Ljava/util/concurrent/atomic/AtomicBoolean;", "statusRefreshInFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "statusRefreshPending", "disconnectInFlight", "authGeneration", "Lkotlin/Pair;", "Lkotlinx/coroutines/Job;", "timeoutHandle", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInConnectManager {
    public static final String PROVIDER_ERROR_REASON = "provider_error";
    private final MutableStateFlow<LinkedInConnectionState> _connectionState;
    private final MutableStateFlow<PendingLinkedInLaunch> _pendingLaunch;
    private final MutableStateFlow<List<PendingLinkedInOutcome>> _pendingOutcomes;
    private final x63 analytics;
    private final AtomicReference<ConnectAttempt> attempt;
    private final AtomicLong attemptIds;
    private final AtomicLong authGeneration;
    private final AuthenticatorRepository authenticatorRepository;
    private final AtomicLong claimedLaunchId;
    private final StateFlow<LinkedInConnectionState> connectionState;
    private final AtomicBoolean disconnectInFlight;
    private final Function0<Long> elapsedRealtime;
    private final AtomicLong handedOffAttemptId;
    private final Function0<Boolean> isFeatureEnabled;
    private final AtomicReference<LastCallback> lastCallback;
    private final AtomicLong launchIds;
    private final AtomicLong outcomeSequence;
    private final StateFlow<PendingLinkedInLaunch> pendingLaunch;
    private final StateFlow<List<PendingLinkedInOutcome>> pendingOutcomes;
    private final x63 repository;
    private final CoroutineScope scope;
    private final AtomicBoolean statusRefreshInFlight;
    private final AtomicBoolean statusRefreshPending;
    private final AtomicReference<Pair<Long, Job>> timeoutHandle;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.linkedin.LinkedInConnectManager$1 */
    public static final /* synthetic */ class C19181 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C19181 INSTANCE = new C19181();

        public C19181() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.linkedin.LinkedInConnectManager$4", m19201f = "LinkedInConnectManager.kt", m19202l = {142}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.linkedin.LinkedInConnectManager$4 */
    public static final class C19194 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19194(nv0<? super C19194> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return LinkedInConnectManager.this.new C19194(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19194) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = LinkedInConnectManager.this.authenticatorRepository.m5132g0();
                final LinkedInConnectManager linkedInConnectManager = LinkedInConnectManager.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.linkedin.LinkedInConnectManager.4.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        if (interfaceC3808vu instanceof InterfaceC3808vu.b) {
                            LinkedInConnectManager.this.reset();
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

    public LinkedInConnectManager(x63 x63Var, x63 x63Var2, AuthenticatorRepository authenticatorRepository, CoroutineScope coroutineScope, Function0<Long> function0, Function0<Boolean> function02) {
        x63Var.getClass();
        x63Var2.getClass();
        authenticatorRepository.getClass();
        coroutineScope.getClass();
        function0.getClass();
        function02.getClass();
        this.repository = x63Var;
        this.analytics = x63Var2;
        this.authenticatorRepository = authenticatorRepository;
        this.scope = coroutineScope;
        this.elapsedRealtime = function0;
        this.isFeatureEnabled = function02;
        MutableStateFlow<LinkedInConnectionState> m15518a = StateFlowKt.m15518a(LinkedInConnectionState.Unknown.INSTANCE);
        this._connectionState = m15518a;
        this.connectionState = FlowKt.m15459b(m15518a);
        MutableStateFlow<PendingLinkedInLaunch> m15518a2 = StateFlowKt.m15518a(null);
        this._pendingLaunch = m15518a2;
        this.pendingLaunch = FlowKt.m15459b(m15518a2);
        MutableStateFlow<List<PendingLinkedInOutcome>> m15518a3 = StateFlowKt.m15518a(EmptyList.f27311d);
        this._pendingOutcomes = m15518a3;
        this.pendingOutcomes = FlowKt.m15459b(m15518a3);
        this.attempt = new AtomicReference<>(null);
        this.lastCallback = new AtomicReference<>(null);
        this.attemptIds = new AtomicLong(0L);
        this.launchIds = new AtomicLong(0L);
        this.claimedLaunchId = new AtomicLong(0L);
        this.handedOffAttemptId = new AtomicLong(0L);
        this.outcomeSequence = new AtomicLong(0L);
        this.statusRefreshInFlight = new AtomicBoolean(false);
        this.statusRefreshPending = new AtomicBoolean(false);
        this.disconnectInFlight = new AtomicBoolean(false);
        this.authGeneration = new AtomicLong(0L);
        this.timeoutHandle = new AtomicReference<>(null);
        BuildersKt.m15240d(coroutineScope, null, null, new C19194(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(LinkedInFeatureGate linkedInFeatureGate) {
        return ((Boolean) linkedInFeatureGate.isEnabledFlow().getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyStatus(LinkedInStatusResponse status, long generation) {
        if (status != null && generation == this.authGeneration.get() && this.attempt.get() == null) {
            this._connectionState.setValue(!status.getConnected() ? LinkedInConnectionState.NotConnected.INSTANCE : status.getStatus() == LinkedInStatusResponse.Status.Failed ? LinkedInConnectionState.Failed.INSTANCE : new LinkedInConnectionState.Connected(status.isTopUser()));
        }
    }

    private final void armTimeout(ConnectAttempt candidate) {
        Job job;
        Pair<Long, Job> andSet = this.timeoutHandle.getAndSet(new Pair<>(Long.valueOf(candidate.getId()), BuildersKt.m15240d(this.scope, null, null, new LinkedInConnectManager$armTimeout$job$1(this, candidate, null), 3)));
        if (andSet == null || (job = (Job) andSet.f27294e) == null) {
            return;
        }
        job.mo15328e(null);
    }

    private final void cancelTimeout(long id) {
        Pair<Long, Job> pair = this.timeoutHandle.get();
        if (pair != null && ((Number) pair.f27293d).longValue() == id && this.timeoutHandle.compareAndSet(pair, null)) {
            ((Job) pair.f27294e).mo15328e(null);
        }
    }

    private final boolean isDuplicateCallback(String uri) {
        LastCallback lastCallback;
        long longValue = ((Number) this.elapsedRealtime.invoke()).longValue();
        do {
            lastCallback = this.lastCallback.get();
            if (lastCallback != null && Intrinsics.m14858c(lastCallback.getUri(), uri) && longValue - lastCallback.getAtElapsedMs() < 5000) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: dropping duplicate callback");
                return true;
            }
        } while (!this.lastCallback.compareAndSet(lastCallback, new LastCallback(uri, longValue)));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markNotConnectedAndReconcile() {
        this._connectionState.setValue(LinkedInConnectionState.NotConnected.INSTANCE);
        refreshStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishOutcome(LinkedInOutcome outcome) {
        Object value;
        MutableStateFlow<List<PendingLinkedInOutcome>> mutableStateFlow = this._pendingOutcomes;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, LinkedInModelsKt.trimmedToCap(CollectionsKt.m14771b0((List) value, new PendingLinkedInOutcome(this.outcomeSequence.incrementAndGet(), outcome)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        this.authGeneration.incrementAndGet();
        ConnectAttempt connectAttempt = this.attempt.get();
        if (connectAttempt != null) {
            resolveAttempt(connectAttempt.getId());
        }
        this.lastCallback.set(null);
        this._pendingLaunch.setValue(null);
        this._pendingOutcomes.setValue(EmptyList.f27311d);
        this._connectionState.setValue(LinkedInConnectionState.Unknown.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConnectAttempt resolveAttempt(long id) {
        ConnectAttempt connectAttempt;
        do {
            connectAttempt = this.attempt.get();
            if (connectAttempt == null || connectAttempt.getId() != id) {
                return null;
            }
        } while (!this.attempt.compareAndSet(connectAttempt, null));
        cancelTimeout(id);
        return connectAttempt;
    }

    public final boolean claimLaunch(long launchId) {
        long j;
        do {
            j = this.claimedLaunchId.get();
            if (launchId <= j) {
                return false;
            }
        } while (!this.claimedLaunchId.compareAndSet(j, launchId));
        return true;
    }

    public final void consumeOutcome(long sequence) {
        Object value;
        ArrayList arrayList;
        MutableStateFlow<List<PendingLinkedInOutcome>> mutableStateFlow = this._pendingOutcomes;
        do {
            value = mutableStateFlow.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                if (((PendingLinkedInOutcome) obj).getSequence() != sequence) {
                    arrayList.add(obj);
                }
            }
        } while (!mutableStateFlow.mo15491d(value, arrayList));
    }

    public final void disconnect(LinkedInConnectSource source) {
        source.getClass();
        if (!this.disconnectInFlight.compareAndSet(false, true)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: disconnect already in flight, ignoring");
            return;
        }
        ((LinkedInAnalytics) ((te1) this.analytics).get()).disconnectClicked(source);
        BuildersKt.m15240d(this.scope, null, null, new LinkedInConnectManager$disconnect$1(this, this.authGeneration.get(), null), 3);
    }

    public final StateFlow<LinkedInConnectionState> getConnectionState() {
        return this.connectionState;
    }

    public final StateFlow<PendingLinkedInLaunch> getPendingLaunch() {
        return this.pendingLaunch;
    }

    public final StateFlow<List<PendingLinkedInOutcome>> getPendingOutcomes() {
        return this.pendingOutcomes;
    }

    public final void onConnectErrorDeepLink(String uri, String reason) {
        ConnectAttempt resolveAttempt;
        uri.getClass();
        if (isDuplicateCallback(uri)) {
            return;
        }
        if (this._connectionState.getValue() instanceof LinkedInConnectionState.Connected) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: dropping late error for an already-connected user");
            return;
        }
        ConnectAttempt connectAttempt = this.attempt.get();
        if (connectAttempt == null || (resolveAttempt = resolveAttempt(connectAttempt.getId())) == null) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: error callback with no live attempt, dropping");
            return;
        }
        ((LinkedInAnalytics) ((te1) this.analytics).get()).connectCompleted(LinkedInConnectOutcome.ERROR, resolveAttempt.getSource(), reason);
        publishOutcome(Intrinsics.m14858c(reason, PROVIDER_ERROR_REASON) ? LinkedInOutcome.ConnectCancelled.INSTANCE : LinkedInOutcome.ConnectFailed.INSTANCE);
        markNotConnectedAndReconcile();
    }

    public final void onConnectSuccessDeepLink(String uri) {
        uri.getClass();
        if (isDuplicateCallback(uri)) {
            return;
        }
        ConnectAttempt connectAttempt = this.attempt.get();
        ConnectAttempt resolveAttempt = connectAttempt != null ? resolveAttempt(connectAttempt.getId()) : null;
        if (resolveAttempt != null) {
            this._connectionState.setValue(new LinkedInConnectionState.Connected(false));
            ((LinkedInAnalytics) ((te1) this.analytics).get()).connectCompleted(LinkedInConnectOutcome.SUCCESS, resolveAttempt.getSource(), null);
            refreshStatus();
        } else if (!((Boolean) this.isFeatureEnabled.invoke()).booleanValue()) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: success callback with no live attempt off-arm, ignoring");
        } else {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: success callback with no live attempt, refreshing only");
            refreshStatus();
        }
    }

    public final void onLaunchFailed() {
        ConnectAttempt connectAttempt = this.attempt.get();
        if (connectAttempt == null || resolveAttempt(connectAttempt.getId()) == null) {
            return;
        }
        this._pendingLaunch.setValue(null);
        ((LinkedInAnalytics) ((te1) this.analytics).get()).connectCompleted(LinkedInConnectOutcome.ERROR, connectAttempt.getSource(), "browser_unavailable");
        publishOutcome(LinkedInOutcome.ConnectFailed.INSTANCE);
        markNotConnectedAndReconcile();
    }

    public final void onLaunchHandled() {
        Object value;
        PendingLinkedInLaunch pendingLinkedInLaunch;
        MutableStateFlow<PendingLinkedInLaunch> mutableStateFlow = this._pendingLaunch;
        do {
            value = mutableStateFlow.getValue();
            pendingLinkedInLaunch = (PendingLinkedInLaunch) value;
        } while (!mutableStateFlow.mo15491d(value, null));
        if (pendingLinkedInLaunch != null) {
            this.handedOffAttemptId.set(pendingLinkedInLaunch.getAttemptId());
        }
    }

    public final void onReturnedToForeground() {
        ConnectAttempt connectAttempt = this.attempt.get();
        if (connectAttempt != null && this.handedOffAttemptId.get() == connectAttempt.getId()) {
            LastCallback lastCallback = this.lastCallback.get();
            if ((lastCallback == null || lastCallback.getAtElapsedMs() < connectAttempt.getStartedAtElapsedMs()) && resolveAttempt(connectAttempt.getId()) != null) {
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: back in foreground with no callback for attempt " + connectAttempt.getId() + ", reconciling");
                markNotConnectedAndReconcile();
            }
        }
    }

    public final void refreshStatus() {
        this.statusRefreshPending.set(true);
        if (this.statusRefreshInFlight.compareAndSet(false, true)) {
            BuildersKt.m15240d(this.scope, null, null, new LinkedInConnectManager$refreshStatus$1(this, null), 3);
        }
    }

    public final void startConnect(LinkedInConnectSource source) {
        source.getClass();
        ConnectAttempt connectAttempt = new ConnectAttempt(this.attemptIds.incrementAndGet(), source, ((Number) this.elapsedRealtime.invoke()).longValue());
        if (!this.attempt.compareAndSet(null, connectAttempt)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: connect already in flight, ignoring");
            return;
        }
        this._connectionState.setValue(new LinkedInConnectionState.Connecting(source));
        ((LinkedInAnalytics) ((te1) this.analytics).get()).connectClicked(source);
        armTimeout(connectAttempt);
        BuildersKt.m15240d(this.scope, null, null, new LinkedInConnectManager$startConnect$1(this, source, connectAttempt, null), 3);
    }

    public /* synthetic */ LinkedInConnectManager(x63 x63Var, x63 x63Var2, AuthenticatorRepository authenticatorRepository, CoroutineScope coroutineScope, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(x63Var, x63Var2, authenticatorRepository, coroutineScope, (i & 16) != 0 ? C19181.INSTANCE : function0, (i & 32) != 0 ? new wd3(0) : function02);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LinkedInConnectManager(x63 x63Var, x63 x63Var2, AuthenticatorRepository authenticatorRepository, LinkedInFeatureGate linkedInFeatureGate) {
        this(x63Var, x63Var2, authenticatorRepository, r5, null, r7, 16, null);
        x63Var.getClass();
        x63Var2.getClass();
        authenticatorRepository.getClass();
        linkedInFeatureGate.getClass();
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e));
        cd2 cd2Var = new cd2(13);
        cd2Var.f8606e = linkedInFeatureGate;
        VarHandle.storeStoreFence();
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectManager_Factory.java =====
package com.wispr.linkedin;

import com.wispr.auth.AuthenticatorRepository;
import p000.te1;
import p000.x63;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LinkedInConnectManager_Factory implements xw4 {
    private final xw4 analyticsProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 featureGateProvider;
    private final xw4 repositoryProvider;

    private LinkedInConnectManager_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        this.repositoryProvider = xw4Var;
        this.analyticsProvider = xw4Var2;
        this.authenticatorRepositoryProvider = xw4Var3;
        this.featureGateProvider = xw4Var4;
    }

    public static LinkedInConnectManager_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4) {
        return new LinkedInConnectManager_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4);
    }

    public static LinkedInConnectManager newInstance(x63 x63Var, x63 x63Var2, AuthenticatorRepository authenticatorRepository, LinkedInFeatureGate linkedInFeatureGate) {
        return new LinkedInConnectManager(x63Var, x63Var2, authenticatorRepository, linkedInFeatureGate);
    }

    @Override // p000.yw4
    public LinkedInConnectManager get() {
        return newInstance(te1.m19405a(this.repositoryProvider), te1.m19405a(this.analyticsProvider), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (LinkedInFeatureGate) this.featureGateProvider.get());
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectOutcome.java =====
package com.wispr.linkedin;

import com.wispr.flowapp.navigation.AppNavViewModel;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectOutcome;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "SUCCESS", "ERROR", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInConnectOutcome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ LinkedInConnectOutcome[] $VALUES;
    private final String analyticsValue;
    public static final LinkedInConnectOutcome SUCCESS = new LinkedInConnectOutcome("SUCCESS", 0, "success");
    public static final LinkedInConnectOutcome ERROR = new LinkedInConnectOutcome("ERROR", 1, AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);

    private static final /* synthetic */ LinkedInConnectOutcome[] $values() {
        return new LinkedInConnectOutcome[]{SUCCESS, ERROR};
    }

    static {
        LinkedInConnectOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private LinkedInConnectOutcome(String str, int i, String str2) {
        this.analyticsValue = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static LinkedInConnectOutcome valueOf(String str) {
        return (LinkedInConnectOutcome) Enum.valueOf(LinkedInConnectOutcome.class, str);
    }

    public static LinkedInConnectOutcome[] values() {
        return (LinkedInConnectOutcome[]) $VALUES.clone();
    }

    public final String getAnalyticsValue() {
        return this.analyticsValue;
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectSource.java =====
package com.wispr.linkedin;

import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectSource;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "SETTINGS", "LINKEDIN_AD", "NOTIFICATION", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInConnectSource {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ LinkedInConnectSource[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String analyticsValue;
    public static final LinkedInConnectSource SETTINGS = new LinkedInConnectSource("SETTINGS", 0, MonetizationViewModel.ENTRY_SETTINGS);
    public static final LinkedInConnectSource LINKEDIN_AD = new LinkedInConnectSource("LINKEDIN_AD", 1, "linkedin_ad");
    public static final LinkedInConnectSource NOTIFICATION = new LinkedInConnectSource("NOTIFICATION", 2, MonetizationViewModel.ENTRY_NOTIFICATION);

    private static final /* synthetic */ LinkedInConnectSource[] $values() {
        return new LinkedInConnectSource[]{SETTINGS, LINKEDIN_AD, NOTIFICATION};
    }

    static {
        LinkedInConnectSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private LinkedInConnectSource(String str, int i, String str2) {
        this.analyticsValue = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static LinkedInConnectSource valueOf(String str) {
        return (LinkedInConnectSource) Enum.valueOf(LinkedInConnectSource.class, str);
    }

    public static LinkedInConnectSource[] values() {
        return (LinkedInConnectSource[]) $VALUES.clone();
    }

    public final String getAnalyticsValue() {
        return this.analyticsValue;
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectSource$Companion;", "", "<init>", "()V", "fromAnalyticsValue", "Lcom/wispr/linkedin/LinkedInConnectSource;", "value", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LinkedInConnectSource fromAnalyticsValue(String value) {
            Object obj;
            Iterator<E> it = LinkedInConnectSource.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.m14858c(((LinkedInConnectSource) obj).getAnalyticsValue(), value)) {
                    break;
                }
            }
            LinkedInConnectSource linkedInConnectSource = (LinkedInConnectSource) obj;
            return linkedInConnectSource == null ? LinkedInConnectSource.SETTINGS : linkedInConnectSource;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInConnectionState.java =====
package com.wispr.linkedin;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState;", "", "Unknown", "NotConnected", "Connecting", "Connected", "Failed", "Lcom/wispr/linkedin/LinkedInConnectionState$Connected;", "Lcom/wispr/linkedin/LinkedInConnectionState$Connecting;", "Lcom/wispr/linkedin/LinkedInConnectionState$Failed;", "Lcom/wispr/linkedin/LinkedInConnectionState$NotConnected;", "Lcom/wispr/linkedin/LinkedInConnectionState$Unknown;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LinkedInConnectionState {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState$Connected;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "isTopUser", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Connected implements LinkedInConnectionState {
        private final boolean isTopUser;

        public Connected(boolean z) {
            this.isTopUser = z;
        }

        public static /* synthetic */ Connected copy$default(Connected connected, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = connected.isTopUser;
            }
            return connected.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsTopUser() {
            return this.isTopUser;
        }

        public final Connected copy(boolean isTopUser) {
            return new Connected(isTopUser);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && this.isTopUser == ((Connected) other).isTopUser;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isTopUser);
        }

        public final boolean isTopUser() {
            return this.isTopUser;
        }

        public String toString() {
            return sx2.m19185q("Connected(isTopUser=", ")", this.isTopUser);
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState$Connecting;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "source", "Lcom/wispr/linkedin/LinkedInConnectSource;", "<init>", "(Lcom/wispr/linkedin/LinkedInConnectSource;)V", "getSource", "()Lcom/wispr/linkedin/LinkedInConnectSource;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Connecting implements LinkedInConnectionState {
        private final LinkedInConnectSource source;

        public Connecting(LinkedInConnectSource linkedInConnectSource) {
            linkedInConnectSource.getClass();
            this.source = linkedInConnectSource;
        }

        public static /* synthetic */ Connecting copy$default(Connecting connecting, LinkedInConnectSource linkedInConnectSource, int i, Object obj) {
            if ((i & 1) != 0) {
                linkedInConnectSource = connecting.source;
            }
            return connecting.copy(linkedInConnectSource);
        }

        /* renamed from: component1, reason: from getter */
        public final LinkedInConnectSource getSource() {
            return this.source;
        }

        public final Connecting copy(LinkedInConnectSource source) {
            source.getClass();
            return new Connecting(source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connecting) && this.source == ((Connecting) other).source;
        }

        public final LinkedInConnectSource getSource() {
            return this.source;
        }

        public int hashCode() {
            return this.source.hashCode();
        }

        public String toString() {
            return "Connecting(source=" + this.source + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState$Failed;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements LinkedInConnectionState {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failed);
        }

        public int hashCode() {
            return -794357458;
        }

        public String toString() {
            return "Failed";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState$NotConnected;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class NotConnected implements LinkedInConnectionState {
        public static final NotConnected INSTANCE = new NotConnected();

        private NotConnected() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotConnected);
        }

        public int hashCode() {
            return 1177758119;
        }

        public String toString() {
            return "NotConnected";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInConnectionState$Unknown;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unknown implements LinkedInConnectionState {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unknown);
        }

        public int hashCode() {
            return 1946471801;
        }

        public String toString() {
            return "Unknown";
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInFeatureGate$special$$inlined$map$1.java =====
package com.wispr.linkedin;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInFeatureGate$special$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$1", m19201f = "LinkedInFeatureGate.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$1$1 */
    public static final class C19201 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19201(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LinkedInFeatureGate$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$1$2 */
    public static final class C19212<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$1$2", m19201f = "LinkedInFeatureGate.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C19212.this.emit(null, this);
            }
        }

        public C19212(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Boolean valueOf = Boolean.valueOf(Intrinsics.m14858c((String) obj, "test"));
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public LinkedInFeatureGate$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C19201 c19201;
        int i;
        if (nv0Var instanceof C19201) {
            c19201 = (C19201) nv0Var;
            int i2 = c19201.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19201.label = i2 - Integer.MIN_VALUE;
                Object obj = c19201.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c19201.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C19212 c19212 = new C19212(flowCollector);
                    c19201.L$0 = null;
                    c19201.L$1 = null;
                    c19201.L$2 = null;
                    c19201.label = 1;
                    if (flow.collect(c19212, c19201) == coroutineSingletons) {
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
        c19201 = new C19201(nv0Var);
        Object obj2 = c19201.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c19201.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInFeatureGate$special$$inlined$map$2.java =====
package com.wispr.linkedin;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInFeatureGate$special$$inlined$map$2 implements Flow<String> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ LinkedInFeatureGate this$0;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$2", m19201f = "LinkedInFeatureGate.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$2$1 */
    public static final class C19221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19221(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LinkedInFeatureGate$special$$inlined$map$2.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$2$2 */
    public static final class C19232<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ LinkedInFeatureGate this$0;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$2$2", m19201f = "LinkedInFeatureGate.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$special$$inlined$map$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C19232.this.emit(null, this);
            }
        }

        public C19232(FlowCollector flowCollector, LinkedInFeatureGate linkedInFeatureGate) {
            this.$this_unsafeFlow = flowCollector;
            this.this$0 = linkedInFeatureGate;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            String asKnownArm;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        asKnownArm = this.this$0.asKnownArm((String) obj);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(asKnownArm, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public LinkedInFeatureGate$special$$inlined$map$2(Flow flow, LinkedInFeatureGate linkedInFeatureGate) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = linkedInFeatureGate;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C19221 c19221;
        int i;
        if (nv0Var instanceof C19221) {
            c19221 = (C19221) nv0Var;
            int i2 = c19221.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c19221.label = i2 - Integer.MIN_VALUE;
                Object obj = c19221.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c19221.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C19232 c19232 = new C19232(flowCollector, this.this$0);
                    c19221.L$0 = null;
                    c19221.L$1 = null;
                    c19221.L$2 = null;
                    c19221.label = 1;
                    if (flow.collect(c19232, c19221) == coroutineSingletons) {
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
        c19221 = new C19221(nv0Var);
        Object obj2 = c19221.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c19221.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInFeatureGate.java =====
package com.wispr.linkedin;

import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractC3253e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import p000.db0;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0017¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInFeatureGate;", "", "featureFlagStateHolder", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "<init>", "(Lcom/wispr/analytics/FeatureFlagStateHolder;)V", "Ljavax/inject/Inject;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "variant", "Lkotlinx/coroutines/flow/StateFlow;", "", "isEnabledFlow", "", "()Lkotlinx/coroutines/flow/StateFlow;", "exposureVariantFlow", "getExposureVariantFlow", "rendersFeature", "exposedVariant", "Ljava/util/concurrent/atomic/AtomicReference;", "claimExposure", "asKnownArm", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInFeatureGate {
    private final AtomicReference<String> exposedVariant;
    private final StateFlow<String> exposureVariantFlow;
    private final StateFlow<Boolean> isEnabledFlow;
    private final CoroutineScope scope;
    private final StateFlow<String> variant;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.linkedin.LinkedInFeatureGate$1", m19201f = "LinkedInFeatureGate.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_BELARUSIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.linkedin.LinkedInFeatureGate$1 */
    public static final class C19241 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C19241(nv0<? super C19241> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return LinkedInFeatureGate.this.new C19241(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C19241) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow stateFlow = LinkedInFeatureGate.this.variant;
                final LinkedInFeatureGate linkedInFeatureGate = LinkedInFeatureGate.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.linkedin.LinkedInFeatureGate.1.1
                    public final Object emit(String str, nv0<? super Unit> nv0Var) {
                        if (str == null) {
                            LinkedInFeatureGate.this.exposedVariant.set(null);
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((String) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (stateFlow.collect(flowCollector, this) == coroutineSingletons) {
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

    public LinkedInFeatureGate(FeatureFlagStateHolder featureFlagStateHolder) {
        featureFlagStateHolder.getClass();
        ContextScope m15287a = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) SupervisorKt.m15376b(), Dispatchers.f28594a));
        this.scope = m15287a;
        StateFlow<String> variantFlow = featureFlagStateHolder.variantFlow(RemoteConfigKeys.AndroidLinkedInApps.getKey());
        this.variant = variantFlow;
        LinkedInFeatureGate$special$$inlined$map$1 linkedInFeatureGate$special$$inlined$map$1 = new LinkedInFeatureGate$special$$inlined$map$1(variantFlow);
        Boolean valueOf = Boolean.valueOf(Intrinsics.m14858c(variantFlow.getValue(), "test"));
        SharingStarted sharingStarted = SharingStarted.Companion.f29043a;
        this.isEnabledFlow = FlowKt.m15455G(linkedInFeatureGate$special$$inlined$map$1, m15287a, sharingStarted, valueOf);
        this.exposureVariantFlow = FlowKt.m15455G(new LinkedInFeatureGate$special$$inlined$map$2(variantFlow, this), m15287a, sharingStarted, asKnownArm((String) variantFlow.getValue()));
        this.exposedVariant = new AtomicReference<>(null);
        BuildersKt.m15240d(m15287a, null, null, new C19241(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String asKnownArm(String str) {
        if (Intrinsics.m14858c(str, "test") || Intrinsics.m14858c(str, "control")) {
            return str;
        }
        if (str == null) {
            return null;
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(str), db0.m9160j("Unknown android-linkedin-apps variant '", str, "' — treating as unexposed"), (Throwable) null, 4, (Object) null);
        return null;
    }

    public final String claimExposure() {
        String str = (String) this.exposureVariantFlow.getValue();
        if (str == null || Intrinsics.m14858c(this.exposedVariant.getAndSet(str), str)) {
            return null;
        }
        return str;
    }

    public final StateFlow<String> getExposureVariantFlow() {
        return this.exposureVariantFlow;
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }

    public final boolean rendersFeature(String variant) {
        return Intrinsics.m14858c(variant, "test");
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInFeatureGateKt.java =====
package com.wispr.linkedin;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0003"}, m14736d2 = {"VARIANT_TEST", "", "VARIANT_CONTROL", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInFeatureGateKt {
    private static final String VARIANT_CONTROL = "control";
    private static final String VARIANT_TEST = "test";
}

// ===== FILE: com/wispr/linkedin/LinkedInFeatureGate_Factory.java =====
package com.wispr.linkedin;

import com.wispr.analytics.FeatureFlagStateHolder;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LinkedInFeatureGate_Factory implements xw4 {
    private final xw4 featureFlagStateHolderProvider;

    private LinkedInFeatureGate_Factory(xw4 xw4Var) {
        this.featureFlagStateHolderProvider = xw4Var;
    }

    public static LinkedInFeatureGate_Factory create(xw4 xw4Var) {
        return new LinkedInFeatureGate_Factory(xw4Var);
    }

    public static LinkedInFeatureGate newInstance(FeatureFlagStateHolder featureFlagStateHolder) {
        return new LinkedInFeatureGate(featureFlagStateHolder);
    }

    @Override // p000.yw4
    public LinkedInFeatureGate get() {
        return newInstance((FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get());
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInModelsKt.java =====
package com.wispr.linkedin;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u0000&\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u001a\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m14736d2 = {"CONNECT_TIMEOUT_MS", "", "CALLBACK_DEDUPE_MS", "MAX_PENDING_OUTCOMES", "", "CALLBACK_FAILURE_REASONS", "", "", "normalizeCallbackFailureReason", "reason", "trimmedToCap", "", "Lcom/wispr/linkedin/PendingLinkedInOutcome;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInModelsKt {
    public static final long CALLBACK_DEDUPE_MS = 5000;
    private static final Set<String> CALLBACK_FAILURE_REASONS = C3916yp.m21332P(new String[]{LinkedInConnectManager.PROVIDER_ERROR_REASON, "missing_params", "state_invalid", "code_exchange_failed", "userinfo_failed", "db_error"});
    public static final long CONNECT_TIMEOUT_MS = 120000;
    private static final int MAX_PENDING_OUTCOMES = 8;

    public static final String normalizeCallbackFailureReason(String str) {
        if (str != null) {
            return CALLBACK_FAILURE_REASONS.contains(str) ? str : "unknown";
        }
        return null;
    }

    public static final List<PendingLinkedInOutcome> trimmedToCap(List<PendingLinkedInOutcome> list) {
        list.getClass();
        return list.size() <= 8 ? list : CollectionsKt.m14752I(list.size() - 8, list);
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInOutcome.java =====
package com.wispr.linkedin;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInOutcome;", "", "ConnectCancelled", "ConnectFailed", "Disconnected", "DisconnectFailed", "Lcom/wispr/linkedin/LinkedInOutcome$ConnectCancelled;", "Lcom/wispr/linkedin/LinkedInOutcome$ConnectFailed;", "Lcom/wispr/linkedin/LinkedInOutcome$DisconnectFailed;", "Lcom/wispr/linkedin/LinkedInOutcome$Disconnected;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface LinkedInOutcome {

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInOutcome$ConnectCancelled;", "Lcom/wispr/linkedin/LinkedInOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ConnectCancelled implements LinkedInOutcome {
        public static final ConnectCancelled INSTANCE = new ConnectCancelled();

        private ConnectCancelled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConnectCancelled);
        }

        public int hashCode() {
            return -2052286439;
        }

        public String toString() {
            return "ConnectCancelled";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInOutcome$ConnectFailed;", "Lcom/wispr/linkedin/LinkedInOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ConnectFailed implements LinkedInOutcome {
        public static final ConnectFailed INSTANCE = new ConnectFailed();

        private ConnectFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConnectFailed);
        }

        public int hashCode() {
            return -1864508811;
        }

        public String toString() {
            return "ConnectFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInOutcome$DisconnectFailed;", "Lcom/wispr/linkedin/LinkedInOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DisconnectFailed implements LinkedInOutcome {
        public static final DisconnectFailed INSTANCE = new DisconnectFailed();

        private DisconnectFailed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DisconnectFailed);
        }

        public int hashCode() {
            return -77507445;
        }

        public String toString() {
            return "DisconnectFailed";
        }
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInOutcome$Disconnected;", "Lcom/wispr/linkedin/LinkedInOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Disconnected implements LinkedInOutcome {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnected);
        }

        public int hashCode() {
            return 685975501;
        }

        public String toString() {
            return "Disconnected";
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInRepository$disconnect$2.java =====
package com.wispr.linkedin;

import com.wispr.flow.openapi.apis.LinkedInApi;
import com.wispr.flow.openapi.models.LinkedInDisconnectResponse;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/flow/openapi/models/LinkedInDisconnectResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInRepository$disconnect$2", m19201f = "LinkedInRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_OCCITAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInRepository$disconnect$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super LinkedInDisconnectResponse>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LinkedInRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInRepository$disconnect$2(LinkedInRepository linkedInRepository, nv0<? super LinkedInRepository$disconnect$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LinkedInRepository$disconnect$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super LinkedInDisconnectResponse> nv0Var) {
        return ((LinkedInRepository$disconnect$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Exception e;
        LinkedInRepository linkedInRepository;
        String str;
        LinkedInApi linkedInApi;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        LinkedInDisconnectResponse linkedInDisconnectResponse = null;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                LinkedInRepository linkedInRepository2 = this.this$0;
                try {
                    linkedInApi = linkedInRepository2.api;
                    this.L$0 = linkedInRepository2;
                    this.L$1 = "disconnect";
                    this.label = 1;
                    Object linkedinDisconnect = linkedInApi.linkedinDisconnect(this);
                    if (linkedinDisconnect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = linkedinDisconnect;
                    linkedInRepository = linkedInRepository2;
                    str = "disconnect";
                } catch (Exception e2) {
                    e = e2;
                    linkedInRepository = linkedInRepository2;
                    str = "disconnect";
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (linkedInDisconnectResponse == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInDisconnectResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return linkedInDisconnectResponse;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.L$1;
                linkedInRepository = (LinkedInRepository) this.L$0;
                try {
                    AbstractC3244b.m14748b(obj);
                } catch (Exception e3) {
                    e = e3;
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (linkedInDisconnectResponse == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInDisconnectResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return linkedInDisconnectResponse;
                }
            }
            if (!((n55) obj).f31929a.f33011U) {
                obj = null;
            }
            n55 n55Var = (n55) obj;
            if (n55Var != null) {
                linkedInDisconnectResponse = (LinkedInDisconnectResponse) n55Var.f31930b;
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInDisconnectResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
            return linkedInDisconnectResponse;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInRepository$fetchAuthorizeUrl$2.java =====
package com.wispr.linkedin;

import com.wispr.flow.openapi.apis.LinkedInApi;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.o55;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInRepository$fetchAuthorizeUrl$2", m19201f = "LinkedInRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MACEDONIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInRepository$fetchAuthorizeUrl$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super String>, Object> {
    final /* synthetic */ LinkedInConnectSource $source;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LinkedInRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInRepository$fetchAuthorizeUrl$2(LinkedInRepository linkedInRepository, LinkedInConnectSource linkedInConnectSource, nv0<? super LinkedInRepository$fetchAuthorizeUrl$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInRepository;
        this.$source = linkedInConnectSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        LinkedInRepository$fetchAuthorizeUrl$2 linkedInRepository$fetchAuthorizeUrl$2 = new LinkedInRepository$fetchAuthorizeUrl$2(this.this$0, this.$source, nv0Var);
        linkedInRepository$fetchAuthorizeUrl$2.L$0 = obj;
        return linkedInRepository$fetchAuthorizeUrl$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super String> nv0Var) {
        return ((LinkedInRepository$fetchAuthorizeUrl$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Exception e;
        LinkedInRepository linkedInRepository;
        String str;
        LinkedInApi linkedInApi;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        String str2 = null;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                LinkedInRepository linkedInRepository2 = this.this$0;
                LinkedInConnectSource linkedInConnectSource = this.$source;
                try {
                    linkedInApi = linkedInRepository2.api;
                    String analyticsValue = linkedInConnectSource.getAnalyticsValue();
                    this.L$0 = coroutineScope;
                    this.L$1 = linkedInRepository2;
                    this.L$2 = "fetchAuthorizeUrl";
                    this.label = 1;
                    Object linkedinConnect = linkedInApi.linkedinConnect(analyticsValue, "android", this);
                    if (linkedinConnect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = linkedinConnect;
                    linkedInRepository = linkedInRepository2;
                    str = "fetchAuthorizeUrl";
                } catch (Exception e2) {
                    e = e2;
                    linkedInRepository = linkedInRepository2;
                    str = "fetchAuthorizeUrl";
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (str2 == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (str2 == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return str2;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.L$2;
                linkedInRepository = (LinkedInRepository) this.L$1;
                try {
                    AbstractC3244b.m14748b(obj);
                } catch (Exception e3) {
                    e = e3;
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (str2 == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (str2 == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return str2;
                }
            }
            o55 o55Var = ((n55) obj).f31929a;
            int i2 = o55Var.f33015v;
            if (300 > i2 || i2 >= 400) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#linkedin: connect returned " + i2 + ", expected a redirect", (Throwable) null, 4, (Object) null);
            } else {
                String m17428g = o55.m17428g(o55Var, "Location");
                if (m17428g == null || StringsKt.m15169N(m17428g)) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(coroutineScope), "#linkedin: connect redirect carried no Location", (Throwable) null, 4, (Object) null);
                }
                str2 = m17428g;
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (str2 == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
            return str2;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInRepository$fetchStatus$2.java =====
package com.wispr.linkedin;

import com.wispr.flow.openapi.apis.LinkedInApi;
import com.wispr.flow.openapi.models.LinkedInStatusResponse;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.n55;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/flow/openapi/models/LinkedInStatusResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.linkedin.LinkedInRepository$fetchStatus$2", m19201f = "LinkedInRepository.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SHONA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class LinkedInRepository$fetchStatus$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super LinkedInStatusResponse>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LinkedInRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedInRepository$fetchStatus$2(LinkedInRepository linkedInRepository, nv0<? super LinkedInRepository$fetchStatus$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = linkedInRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new LinkedInRepository$fetchStatus$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super LinkedInStatusResponse> nv0Var) {
        return ((LinkedInRepository$fetchStatus$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Exception e;
        LinkedInRepository linkedInRepository;
        String str;
        LinkedInApi linkedInApi;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        LinkedInStatusResponse linkedInStatusResponse = null;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                LinkedInRepository linkedInRepository2 = this.this$0;
                try {
                    linkedInApi = linkedInRepository2.api;
                    this.L$0 = linkedInRepository2;
                    this.L$1 = "fetchStatus";
                    this.label = 1;
                    Object linkedinStatus = linkedInApi.linkedinStatus(this);
                    if (linkedinStatus == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = linkedinStatus;
                    linkedInRepository = linkedInRepository2;
                    str = "fetchStatus";
                } catch (Exception e2) {
                    e = e2;
                    linkedInRepository = linkedInRepository2;
                    str = "fetchStatus";
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (linkedInStatusResponse == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInStatusResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return linkedInStatusResponse;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.L$1;
                linkedInRepository = (LinkedInRepository) this.L$0;
                try {
                    AbstractC3244b.m14748b(obj);
                } catch (Exception e3) {
                    e = e3;
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " failed", (Throwable) e);
                    if (linkedInStatusResponse == null) {
                    }
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInStatusResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
                    return linkedInStatusResponse;
                }
            }
            if (!((n55) obj).f31929a.f33011U) {
                obj = null;
            }
            n55 n55Var = (n55) obj;
            if (n55Var != null) {
                linkedInStatusResponse = (LinkedInStatusResponse) n55Var.f31930b;
            }
            FlowLoggerKt.logd(KotlinExtensionKt.tag(linkedInRepository), "#linkedin: " + str + " -> " + (linkedInStatusResponse == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
            return linkedInStatusResponse;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInRepository.java =====
package com.wispr.linkedin;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.flow.openapi.apis.LinkedInApi;
import com.wispr.flow.openapi.models.LinkedInDisconnectResponse;
import com.wispr.flow.openapi.models.LinkedInStatusResponse;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.jk5;
import p000.nv0;
import p000.r96;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/linkedin/LinkedInRepository;", "", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "T", "", "operation", "Lkotlin/Function0;", "block", "runCatchingApi", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/wispr/linkedin/LinkedInConnectSource;", "source", "fetchAuthorizeUrl", "(Lcom/wispr/linkedin/LinkedInConnectSource;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LinkedInStatusResponse;", "fetchStatus", "(Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flow/openapi/models/LinkedInDisconnectResponse;", "disconnect", "Lcom/wispr/flow/openapi/apis/LinkedInApi;", r96.C3625b.API, "Lcom/wispr/flow/openapi/apis/LinkedInApi;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInRepository {
    private final LinkedInApi api;

    public LinkedInRepository(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.api = (LinkedInApi) new jk5(authenticatorRepository.m5111N(), null, false, null, 14, null).m14250a(LinkedInApi.class);
    }

    private final <T> T runCatchingApi(String operation, Function0<? extends T> block) {
        T t;
        try {
            t = (T) block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "#linkedin: " + operation + " failed", (Throwable) e2);
            t = null;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "#linkedin: " + operation + " -> " + (t == null ? KeepAliveFirstTextInserter.PROBE_NULL : "ok"));
        return t;
    }

    public final Object disconnect(nv0<? super LinkedInDisconnectResponse> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new LinkedInRepository$disconnect$2(this, null), nv0Var);
    }

    public final Object fetchAuthorizeUrl(LinkedInConnectSource linkedInConnectSource, nv0<? super String> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new LinkedInRepository$fetchAuthorizeUrl$2(this, linkedInConnectSource, null), nv0Var);
    }

    public final Object fetchStatus(nv0<? super LinkedInStatusResponse> nv0Var) {
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        return BuildersKt.m15243g(DefaultIoScheduler.f29260e, new LinkedInRepository$fetchStatus$2(this, null), nv0Var);
    }
}

// ===== FILE: com/wispr/linkedin/LinkedInRepositoryKt.java =====
package com.wispr.linkedin;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m14736d2 = {"PLATFORM_ANDROID", "", "HTTP_REDIRECT_MIN", "", "HTTP_REDIRECT_MAX", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LinkedInRepositoryKt {
    private static final int HTTP_REDIRECT_MAX = 399;
    private static final int HTTP_REDIRECT_MIN = 300;
    private static final String PLATFORM_ANDROID = "android";
}

// ===== FILE: com/wispr/linkedin/LinkedInRepository_Factory.java =====
package com.wispr.linkedin;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class LinkedInRepository_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private LinkedInRepository_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static LinkedInRepository_Factory create(xw4 xw4Var) {
        return new LinkedInRepository_Factory(xw4Var);
    }

    public static LinkedInRepository newInstance(AuthenticatorRepository authenticatorRepository) {
        return new LinkedInRepository(authenticatorRepository);
    }

    @Override // p000.yw4
    public LinkedInRepository get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/linkedin/PendingLinkedInLaunch.java =====
package com.wispr.linkedin;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/linkedin/PendingLinkedInLaunch;", "", DiagnosticsEntry.ID_KEY, "", "attemptId", "source", "Lcom/wispr/linkedin/LinkedInConnectSource;", "url", "", "<init>", "(JJLcom/wispr/linkedin/LinkedInConnectSource;Ljava/lang/String;)V", "getId", "()J", "getAttemptId", "getSource", "()Lcom/wispr/linkedin/LinkedInConnectSource;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PendingLinkedInLaunch {
    private final long attemptId;
    private final long id;
    private final LinkedInConnectSource source;
    private final String url;

    public PendingLinkedInLaunch(long j, long j2, LinkedInConnectSource linkedInConnectSource, String str) {
        linkedInConnectSource.getClass();
        str.getClass();
        this.id = j;
        this.attemptId = j2;
        this.source = linkedInConnectSource;
        this.url = str;
    }

    public static /* synthetic */ PendingLinkedInLaunch copy$default(PendingLinkedInLaunch pendingLinkedInLaunch, long j, long j2, LinkedInConnectSource linkedInConnectSource, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pendingLinkedInLaunch.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = pendingLinkedInLaunch.attemptId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            linkedInConnectSource = pendingLinkedInLaunch.source;
        }
        LinkedInConnectSource linkedInConnectSource2 = linkedInConnectSource;
        if ((i & 8) != 0) {
            str = pendingLinkedInLaunch.url;
        }
        return pendingLinkedInLaunch.copy(j3, j4, linkedInConnectSource2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAttemptId() {
        return this.attemptId;
    }

    /* renamed from: component3, reason: from getter */
    public final LinkedInConnectSource getSource() {
        return this.source;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final PendingLinkedInLaunch copy(long id, long attemptId, LinkedInConnectSource source, String url) {
        source.getClass();
        url.getClass();
        return new PendingLinkedInLaunch(id, attemptId, source, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingLinkedInLaunch)) {
            return false;
        }
        PendingLinkedInLaunch pendingLinkedInLaunch = (PendingLinkedInLaunch) other;
        return this.id == pendingLinkedInLaunch.id && this.attemptId == pendingLinkedInLaunch.attemptId && this.source == pendingLinkedInLaunch.source && Intrinsics.m14858c(this.url, pendingLinkedInLaunch.url);
    }

    public final long getAttemptId() {
        return this.attemptId;
    }

    public final long getId() {
        return this.id;
    }

    public final LinkedInConnectSource getSource() {
        return this.source;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode() + ((this.source.hashCode() + sx2.m19170b(Long.hashCode(this.id) * 31, 31, this.attemptId)) * 31);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.attemptId;
        LinkedInConnectSource linkedInConnectSource = this.source;
        String str = this.url;
        StringBuilder m20984p = xp5.m20984p(j, "PendingLinkedInLaunch(id=", ", attemptId=");
        m20984p.append(j2);
        m20984p.append(", source=");
        m20984p.append(linkedInConnectSource);
        return AbstractC2387g.m11486h(m20984p, ", url=", str, ")");
    }
}

// ===== FILE: com/wispr/linkedin/PendingLinkedInOutcome.java =====
package com.wispr.linkedin;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/linkedin/PendingLinkedInOutcome;", "", "sequence", "", AuthSignalTelemetry.C1705a.f11505c, "Lcom/wispr/linkedin/LinkedInOutcome;", "<init>", "(JLcom/wispr/linkedin/LinkedInOutcome;)V", "getSequence", "()J", "getOutcome", "()Lcom/wispr/linkedin/LinkedInOutcome;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PendingLinkedInOutcome {
    private final LinkedInOutcome outcome;
    private final long sequence;

    public PendingLinkedInOutcome(long j, LinkedInOutcome linkedInOutcome) {
        linkedInOutcome.getClass();
        this.sequence = j;
        this.outcome = linkedInOutcome;
    }

    public static /* synthetic */ PendingLinkedInOutcome copy$default(PendingLinkedInOutcome pendingLinkedInOutcome, long j, LinkedInOutcome linkedInOutcome, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pendingLinkedInOutcome.sequence;
        }
        if ((i & 2) != 0) {
            linkedInOutcome = pendingLinkedInOutcome.outcome;
        }
        return pendingLinkedInOutcome.copy(j, linkedInOutcome);
    }

    /* renamed from: component1, reason: from getter */
    public final long getSequence() {
        return this.sequence;
    }

    /* renamed from: component2, reason: from getter */
    public final LinkedInOutcome getOutcome() {
        return this.outcome;
    }

    public final PendingLinkedInOutcome copy(long sequence, LinkedInOutcome outcome) {
        outcome.getClass();
        return new PendingLinkedInOutcome(sequence, outcome);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingLinkedInOutcome)) {
            return false;
        }
        PendingLinkedInOutcome pendingLinkedInOutcome = (PendingLinkedInOutcome) other;
        return this.sequence == pendingLinkedInOutcome.sequence && Intrinsics.m14858c(this.outcome, pendingLinkedInOutcome.outcome);
    }

    public final LinkedInOutcome getOutcome() {
        return this.outcome;
    }

    public final long getSequence() {
        return this.sequence;
    }

    public int hashCode() {
        return this.outcome.hashCode() + (Long.hashCode(this.sequence) * 31);
    }

    public String toString() {
        return "PendingLinkedInOutcome(sequence=" + this.sequence + ", outcome=" + this.outcome + ")";
    }
}
