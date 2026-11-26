
// ===== FILE: com/wispr/analytics/AnalyticsInteractor$ghostFlagTrigger$1.java =====
package com.wispr.analytics;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "variant", "load"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.analytics.AnalyticsInteractor$ghostFlagTrigger$1", m19201f = "AnalyticsInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AnalyticsInteractor$ghostFlagTrigger$1 extends SuspendLambda implements u52 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    public AnalyticsInteractor$ghostFlagTrigger$1(nv0<? super AnalyticsInteractor$ghostFlagTrigger$1> nv0Var) {
        super(3, nv0Var);
    }

    public final Object invoke(String str, int i, nv0<? super Pair<String, Integer>> nv0Var) {
        AnalyticsInteractor$ghostFlagTrigger$1 analyticsInteractor$ghostFlagTrigger$1 = new AnalyticsInteractor$ghostFlagTrigger$1(nv0Var);
        analyticsInteractor$ghostFlagTrigger$1.L$0 = str;
        analyticsInteractor$ghostFlagTrigger$1.I$0 = i;
        return analyticsInteractor$ghostFlagTrigger$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label == 0) {
            AbstractC3244b.m14748b(obj);
            return new Pair(str, new Integer(i));
        }
        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((String) obj, ((Number) obj2).intValue(), (nv0<? super Pair<String, Integer>>) obj3);
    }
}

// ===== FILE: com/wispr/analytics/AnalyticsInteractor.java =====
package com.wispr.analytics;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.appsflyer.AppsFlyerLib;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.C0939a;
import com.posthog.PostHogEventName;
import com.posthog.internal.replay.PostHogSessionReplayHandler;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.analytics.MultiArmFlagReader;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.data.app.AppInfo;
import com.wispr.data.app.AppRepo;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.boot.BootStartDecision;
import com.wispr.data.boot.BootStartStore;
import com.wispr.data.boot.FlagSnapshot;
import com.wispr.data.experiment.FlagPayloadCodec;
import com.wispr.data.experiment.GhostRecoveryArm;
import com.wispr.data.experiment.GhostUpdateArm;
import com.wispr.data.experiment.LaunchConfigParserKt;
import com.wispr.data.experiment.LaunchRemoteConfig;
import com.wispr.data.experiment.RecoveryJobArm;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.MarketingFunnelEvent;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLogger;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.C2303f4;
import p000.C2473ib;
import p000.C3745u6;
import p000.InterfaceC3808vu;
import p000.br4;
import p000.bw6;
import p000.c77;
import p000.db0;
import p000.ep4;
import p000.f35;
import p000.gp4;
import p000.jp4;
import p000.l61;
import p000.lb4;
import p000.mq4;
import p000.nv0;
import p000.p67;
import p000.qa4;
import p000.qr4;
import p000.ra0;
import p000.sx2;
import p000.sz0;
import p000.um3;
import p000.w26;
import p000.xo4;
import p000.xp5;
import p000.y63;

@Metadata(m14735d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Ü\u00012\u00020\u0001:\u0002Ü\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b \u0010!Ji\u0010'\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"2\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001b¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010#¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u0004\u0018\u00010#2\u0006\u0010.\u001a\u00020#¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u0004\u0018\u00010\u00012\u0006\u0010.\u001a\u00020#¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020#¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010#¢\u0006\u0004\b6\u0010-J\u0015\u00107\u001a\u00020\u00122\u0006\u00103\u001a\u00020#¢\u0006\u0004\b7\u00105J\u000f\u00108\u001a\u0004\u0018\u00010#¢\u0006\u0004\b8\u0010-J\r\u00109\u001a\u00020\u001b¢\u0006\u0004\b9\u0010*J\r\u0010:\u001a\u00020\u001b¢\u0006\u0004\b:\u0010*J\r\u0010;\u001a\u00020\u001b¢\u0006\u0004\b;\u0010*J\r\u0010<\u001a\u00020\u001b¢\u0006\u0004\b<\u0010*J\u0015\u0010=\u001a\u00020\u00122\u0006\u00103\u001a\u00020#¢\u0006\u0004\b=\u00105JY\u0010H\u001a\u00020\u00122\u0006\u0010>\u001a\u00020#2\b\u0010?\u001a\u0004\u0018\u00010#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E2\b\b\u0002\u0010G\u001a\u00020\u001b¢\u0006\u0004\bH\u0010IJQ\u0010N\u001a\u00020\u00122\u0006\u0010>\u001a\u00020#2\u0006\u0010J\u001a\u00020\u001b2\b\u0010@\u001a\u0004\u0018\u00010#2\u0006\u0010A\u001a\u00020#2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010L\u001a\u00020\u001b2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010#¢\u0006\u0004\bN\u0010OJO\u0010T\u001a\u00020\u00122\u0006\u0010>\u001a\u00020#2\b\u0010@\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010R¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\u001e¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\u001e¢\u0006\u0004\bY\u0010XJ+\u0010\\\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020#2\b\b\u0002\u0010Z\u001a\u00020\u001b2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\u0012¢\u0006\u0004\b^\u0010\u0014J\r\u0010_\u001a\u00020\u0012¢\u0006\u0004\b_\u0010\u0014J\r\u0010`\u001a\u00020\u0012¢\u0006\u0004\b`\u0010\u0014J\r\u0010a\u001a\u00020\u0012¢\u0006\u0004\ba\u0010\u0014J\r\u0010b\u001a\u00020\u0012¢\u0006\u0004\bb\u0010\u0014J\r\u0010c\u001a\u00020\u001b¢\u0006\u0004\bc\u0010*J\r\u0010d\u001a\u00020\u0012¢\u0006\u0004\bd\u0010\u0014J\r\u0010e\u001a\u00020\u001b¢\u0006\u0004\be\u0010*J\r\u0010f\u001a\u00020\u0012¢\u0006\u0004\bf\u0010\u0014J\r\u0010g\u001a\u00020\u001b¢\u0006\u0004\bg\u0010*J\u001d\u0010h\u001a\u00020\u00122\u0006\u0010.\u001a\u00020#2\u0006\u00103\u001a\u00020#¢\u0006\u0004\bh\u0010iJ-\u0010n\u001a\u00020\u00122\u0006\u0010j\u001a\u00020#2\u0006\u0010k\u001a\u00020#2\u0006\u0010l\u001a\u00020C2\u0006\u0010m\u001a\u00020#¢\u0006\u0004\bn\u0010oJ5\u0010r\u001a\u00020\u00122\u0006\u0010p\u001a\u00020C2\u0006\u0010j\u001a\u00020#2\u0006\u0010k\u001a\u00020#2\u0006\u0010l\u001a\u00020C2\u0006\u0010q\u001a\u00020#¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\u0012¢\u0006\u0004\bt\u0010\u0014J-\u0010v\u001a\u00020\u00122\u0006\u0010j\u001a\u00020#2\u0006\u0010k\u001a\u00020#2\u0006\u0010l\u001a\u00020C2\u0006\u0010u\u001a\u00020#¢\u0006\u0004\bv\u0010oJ\r\u0010w\u001a\u00020\u0012¢\u0006\u0004\bw\u0010\u0014J\u000f\u0010x\u001a\u0004\u0018\u00010#¢\u0006\u0004\bx\u0010-J\u0015\u0010y\u001a\u00020\u00122\u0006\u00103\u001a\u00020#¢\u0006\u0004\by\u00105J\r\u0010z\u001a\u00020\u001b¢\u0006\u0004\bz\u0010*J\u000f\u0010{\u001a\u0004\u0018\u00010#¢\u0006\u0004\b{\u0010-J\r\u0010|\u001a\u00020#¢\u0006\u0004\b|\u0010-J\u0015\u0010}\u001a\u00020\u00122\u0006\u00103\u001a\u00020#¢\u0006\u0004\b}\u00105J\r\u0010~\u001a\u00020\u0012¢\u0006\u0004\b~\u0010\u0014J\u0015\u0010\u007f\u001a\u00020\u00122\u0006\u0010?\u001a\u00020#¢\u0006\u0004\b\u007f\u00105J\u000f\u0010\u0080\u0001\u001a\u00020#¢\u0006\u0005\b\u0080\u0001\u0010-J\u000f\u0010\u0081\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0081\u0001\u0010*J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010#¢\u0006\u0005\b\u0082\u0001\u0010-J\u0011\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010#¢\u0006\u0005\b\u0086\u0001\u0010-J\u000f\u0010\u0087\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0087\u0001\u0010*J\u000f\u0010\u0088\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0088\u0001\u0010*J\u000f\u0010\u0089\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0089\u0001\u0010*J\u000f\u0010\u008a\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008a\u0001\u0010*J\u000f\u0010\u008b\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008b\u0001\u0010*J\u000f\u0010\u008c\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008c\u0001\u0010*J\u0011\u0010\u008e\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u0011\u0010\u0091\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u008f\u0001J\u0011\u0010\u0092\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u008f\u0001J\u0011\u0010\u0093\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u008f\u0001J\u000f\u0010\u0094\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0094\u0001\u0010*J\u000f\u0010\u0095\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0095\u0001\u0010*J\u000f\u0010\u0096\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0096\u0001\u0010*J\u000f\u0010\u0097\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0097\u0001\u0010*J\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010#¢\u0006\u0005\b\u0098\u0001\u0010-J\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010#¢\u0006\u0005\b\u0099\u0001\u0010-J\u000f\u0010\u009a\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u009a\u0001\u0010*J0\u0010\u009d\u0001\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020E0\u009c\u00010\u009b\u00012\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J-\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\u0006\u0010.\u001a\u00020#2\u000e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020#0\u009f\u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001e\u0010¤\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\"H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J'\u0010§\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\"2\u0007\u0010¦\u0001\u001a\u00020#H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0015\u0010ª\u0001\u001a\u0005\u0018\u00010©\u0001H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001Ja\u0010®\u0001\u001a\u00020\u00122\u0007\u0010\u0080\u0001\u001a\u00020#2\t\u0010¬\u0001\u001a\u0004\u0018\u00010#2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010#2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"H\u0002¢\u0006\u0006\b®\u0001\u0010¯\u0001J%\u0010°\u0001\u001a\u00020\u00122\u0007\u0010¦\u0001\u001a\u00020#2\t\u0010¬\u0001\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0005\b°\u0001\u0010iJ\u0011\u0010±\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b±\u0001\u0010\u0014J\u001e\u0010²\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\"H\u0002¢\u0006\u0006\b²\u0001\u0010¥\u0001J\u001b\u0010³\u0001\u001a\u0004\u0018\u00010#2\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0005\b³\u0001\u00100J!\u0010´\u0001\u001a\u00020\u00122\u0006\u0010.\u001a\u00020#2\u0006\u00103\u001a\u00020#H\u0002¢\u0006\u0005\b´\u0001\u0010iJ\u001a\u0010µ\u0001\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001e\u0010·\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\"H\u0002¢\u0006\u0006\b·\u0001\u0010¥\u0001J\u0011\u0010¸\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¸\u0001\u0010\u0014J\u001b\u0010º\u0001\u001a\u00020\u001b2\u0007\u0010¹\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¼\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010½\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¾\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010¿\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010À\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Á\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Â\u0001R\u0018\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010Ç\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Ê\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0018\u0010Í\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Î\u0001R!\u0010Õ\u0001\u001a\u00030Ð\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R!\u0010Ø\u0001\u001a\u00030Ð\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010Ò\u0001\u001a\u0006\b×\u0001\u0010Ô\u0001R!\u0010Û\u0001\u001a\u00030Ð\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ò\u0001\u001a\u0006\bÚ\u0001\u0010Ô\u0001¨\u0006Ý\u0001"}, m14736d2 = {"Lcom/wispr/analytics/AnalyticsInteractor;", "", "Landroid/content/Context;", "context", "Lcom/wispr/data/app/AppRepo;", "appRepo", "Lcom/wispr/auth/AuthenticatorRepository;", "authenticatorRepository", "Lcom/wispr/analytics/AnalyticsRepository;", "analyticsRepository", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "featureFlagStateHolder", "Lcom/wispr/data/boot/BootStartStore;", "bootStartStore", "<init>", "(Landroid/content/Context;Lcom/wispr/data/app/AppRepo;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/analytics/AnalyticsRepository;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/data/boot/BootStartStore;)V", "", "flush", "()V", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "event", "Ljava/util/Date;", DiagnosticsEntry.TIMESTAMP_KEY, "Lkotlin/Function0;", "onDelivered", "", "captureWhenReady", "(Lcom/wispr/shared/analytics/AnalyticsEvent;Ljava/util/Date;Lkotlin/jvm/functions/Function0;)Z", "", "events", "captureAllWhenReady", "(Ljava/util/List;Ljava/util/Date;)Z", "", "", "userProperties", "userPropertiesSetOnce", "groups", "capture", "(Lcom/wispr/shared/analytics/AnalyticsEvent;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Date;)V", "shouldForceUpdate", "()Z", "isWisprFlowUser", "audioBackendStorageVariantForRead", "()Ljava/lang/String;", SubscriberAttributeKt.JSON_NAME_KEY, "rawVariantForRead", "(Ljava/lang/String;)Ljava/lang/String;", "featureFlagPayload", "(Ljava/lang/String;)Ljava/lang/Object;", "variant", "captureAudioBackendStorageExposure", "(Ljava/lang/String;)V", "workOsMigrationVariantRaw", "captureWorkOsMigrationExposure", "workOsPrimaryVariantRaw", "isWorkosCapableAuthEnabled", "isMicrosoftWorkosPrimaryEnabled", "isWorkosMigratePrimaryEnabled", "isWorkosCustomAuthDomainEnabled", "captureWorkOsPrimaryExposure", AuthSignalTelemetry.C1705a.OUTCOME, "reason", AuthSignalTelemetry.C1705a.ARM, "renewalArm", "trigger", "", "lifetimeSeconds", "", "sampleRateBps", "migratePrimary", "captureWorkOsMigrationResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Z)V", bw6.ADOPTED, "remainingSeconds", AuthSignalTelemetry.C1705a.PRIMARY, "primaryArm", "captureWorkOsSessionEnded", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZLjava/lang/String;)V", "surface", DiagnosticsTracker.HOST_KEY, "Lw26;", bw6.TERMINAL, "captureWorkOsPrimaryResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw26;)V", "Lcom/wispr/data/attribution/AttributionItem;", "getAttributionItems", "()Ljava/util/List;", "getInlineAttributionItems", "defaultValue", "sendFeatureFlagEvent", "isFeatureEnabled", "(Ljava/lang/String;ZLjava/lang/Boolean;)Z", "reset", "stopSessionReplay", "enableFeatureFlagTracking", "disableFeatureFlagTracking", "testResetOnboarding", "areFeatureFlagsLoaded", "reloadFeatureFlags", "reloadFeatureFlagsThrottled", "reloadFeatureFlagsForSignIn", "disableConnectivityManager", "captureFeatureFlagExposure", "(Ljava/lang/String;Ljava/lang/String;)V", "contentMode", "oemGroup", "resolvedDelayMs", "delaySource", "captureOnboardingPipLaunched", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "latencyMs", "latencySource", "captureOnboardingPipShown", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "captureOnboardingPipNotShown", "fallbackTrigger", "captureOnboardingPipFallbackLaunched", "captureOnboardingPipFirstFrameTimeout", "batteryScreenVariantForRender", "exposeBatteryScreenVariant", "isOnboardingIntroPreLoginEnabled", "onboardingTiyPttRevampVariantRaw", "onboardingTiyPttRevampVariantName", "captureOnboardingTiyPttRevampExposure", "captureOnboardingTiyLatchTimeout", "captureOnboardingTiyExposureExcluded", "distinctId", "isProactiveTokenRefreshEnabled", "textInsertionV3Variant", "Lcom/wispr/analytics/ImeReacquireArms;", "textInsertionImeReacquireArms", "()Lcom/wispr/analytics/ImeReacquireArms;", "dictationStartLatencyVariant", "isSentryLogsEnabled", "isBubbleVisibilityWatchdogEnabled", "isAccessibilityHealthMonitorEnabled", "isPostUpdateRecoveryEnabled", "isA11yBridgeParkingEnabled", "isA11yPaymentAppContextEnabled", "Lcom/wispr/analytics/MultiArmFlagReader$Resolved;", "resolveGhostRecovery", "()Lcom/wispr/analytics/MultiArmFlagReader$Resolved;", "peekGhostRecovery", "resolveRecoveryJob", "resolveGhostUpdate", "peekGhostUpdate", "isAccessibilityRecoverySurfacingEnabled", "isDictationJourneySentryTelemetryEnabled", "isPasteTextSentryTelemetryEnabled", "isMicPermissionSheetTelemetryEnabled", "bubbleVisibilityDailyVariant", "tlsHandshakeTelemetryVariant", "isIpAllowlistEnabled", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "ghostFlagTrigger", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "", AudioSharingTelemetry.Outcome.ALLOWED, "Lcom/wispr/data/boot/FlagSnapshot;", "ghostFlagSnapshot", "(Ljava/lang/String;Ljava/util/Set;)Lcom/wispr/data/boot/FlagSnapshot;", "devicePersonProperties", "()Ljava/util/Map;", "userId", "loginCompleteProperties", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/wispr/data/experiment/LaunchRemoteConfig;", "getLaunchRemoteConfig", "()Lcom/wispr/data/experiment/LaunchRemoteConfig;", CustomerIoInteractor.TRAIT_EMAIL, "fullName", "identify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "registerUserProperties", "unregisterUserProperties", "getActiveFeatureFlags", "multivariateVariant", "captureFeatureFlagCalled", "isMultivariateTestVariant", "(Ljava/lang/String;)Z", "getDeviceProperties", "invalidateGhostFlagExposures", "enabled", "setScreenUnlockReceiverEnabled", "(Z)Z", "Landroid/content/Context;", "Lcom/wispr/data/app/AppRepo;", "Lcom/wispr/auth/AuthenticatorRepository;", "Lcom/wispr/analytics/AnalyticsRepository;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "Lcom/wispr/data/boot/BootStartStore;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "includeFeatureFlagsInEvents", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/wispr/analytics/FeatureFlagReloadThrottle;", "dashboardReloadThrottle", "Lcom/wispr/analytics/FeatureFlagReloadThrottle;", "signInReloadThrottle", "Lcom/wispr/analytics/MultiArmFlagReader;", "ghostRecoveryReader$delegate", "Ly63;", "getGhostRecoveryReader", "()Lcom/wispr/analytics/MultiArmFlagReader;", "ghostRecoveryReader", "recoveryJobReader$delegate", "getRecoveryJobReader", "recoveryJobReader", "ghostUpdateReader$delegate", "getGhostUpdateReader", "ghostUpdateReader", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AnalyticsInteractor {
    private static final long DASHBOARD_RELOAD_MIN_INTERVAL_MS = 60000;
    private static final long SIGN_IN_RELOAD_MIN_INTERVAL_MS = 10000;
    private final AnalyticsRepository analyticsRepository;
    private final AppRepo appRepo;
    private final AuthenticatorRepository authenticatorRepository;
    private final BootStartStore bootStartStore;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final FeatureFlagReloadThrottle dashboardReloadThrottle;
    private final FeatureFlagStateHolder featureFlagStateHolder;
    private final FirebaseAnalytics firebaseAnalytics;

    /* renamed from: ghostRecoveryReader$delegate, reason: from kotlin metadata */
    private final y63 ghostRecoveryReader;

    /* renamed from: ghostUpdateReader$delegate, reason: from kotlin metadata */
    private final y63 ghostUpdateReader;
    private final AtomicBoolean includeFeatureFlagsInEvents;

    /* renamed from: recoveryJobReader$delegate, reason: from kotlin metadata */
    private final y63 recoveryJobReader;
    private final SharedPrefsManager sharedPrefsManager;
    private final FeatureFlagReloadThrottle signInReloadThrottle;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.analytics.AnalyticsInteractor$1", m19201f = "AnalyticsInteractor.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_TAJIK_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.AnalyticsInteractor$1 */
    public static final class C16951 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C16951(nv0<? super C16951> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            C16951 c16951 = AnalyticsInteractor.this.new C16951(nv0Var);
            c16951.L$0 = obj;
            return c16951;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C16951) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<InterfaceC3808vu> m5132g0 = AnalyticsInteractor.this.authenticatorRepository.m5132g0();
                final AnalyticsInteractor analyticsInteractor = AnalyticsInteractor.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.analytics.AnalyticsInteractor.1.1
                    public final Object emit(InterfaceC3808vu interfaceC3808vu, nv0<? super Unit> nv0Var) {
                        CoroutineScope coroutineScope2;
                        if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                            if (AnalyticsInteractor.this.setScreenUnlockReceiverEnabled(true)) {
                                AnalyticsInteractor.this.bootStartStore.persistScreenUnlockRecoverySnapshot(true);
                            }
                            UserMetadata m5144s0 = AnalyticsInteractor.this.authenticatorRepository.m5144s0();
                            if (m5144s0 == null) {
                                m5144s0 = (UserMetadata) AnalyticsInteractor.this.authenticatorRepository.m5145t0().getValue();
                            }
                            String email = m5144s0 != null ? m5144s0.getEmail() : null;
                            String fullName = m5144s0 != null ? m5144s0.getFullName() : null;
                            String m5142q0 = AnalyticsInteractor.this.authenticatorRepository.m5142q0();
                            if (m5142q0 != null) {
                                AnalyticsInteractor analyticsInteractor2 = AnalyticsInteractor.this;
                                CoroutineScope coroutineScope3 = coroutineScope;
                                analyticsInteractor2.registerUserProperties(m5142q0, email);
                                AnalyticsInteractor.identify$default(analyticsInteractor2, m5142q0, email, fullName, analyticsInteractor2.devicePersonProperties(), null, 16, null);
                                boolean isFeatureEnabled$default = AnalyticsInteractor.isFeatureEnabled$default(analyticsInteractor2, RemoteConfigKeys.AndroidLoginCompleteSignInGate.getKey(), false, null, 6, null);
                                boolean m5123Y = analyticsInteractor2.authenticatorRepository.m5123Y();
                                if (!isFeatureEnabled$default || m5123Y) {
                                    coroutineScope2 = coroutineScope3;
                                    AnalyticsInteractor.capture$default(analyticsInteractor2, new AnalyticsEvent.OnboardingAnalyticsEvent.LoginCompleteEvent(analyticsInteractor2.loginCompleteProperties(m5142q0)), null, null, null, null, 30, null);
                                } else {
                                    coroutineScope2 = coroutineScope3;
                                }
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(coroutineScope2), "#auth completed id = ".concat(m5142q0));
                            } else {
                                CoroutineScope coroutineScope4 = coroutineScope;
                                FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(coroutineScope4), "Cannot identify user " + interfaceC3808vu, null, 4, null);
                            }
                        } else if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                            AnalyticsInteractor.this.unregisterUserProperties();
                            AnalyticsInteractor.this.featureFlagStateHolder.resetToDefaults();
                            AnalyticsInteractor.this.bootStartStore.persistFlagSnapshot(false);
                            AnalyticsInteractor.this.bootStartStore.persistScreenUnlockRecoverySnapshot(false);
                            AnalyticsInteractor.this.setScreenUnlockReceiverEnabled(false);
                            AnalyticsInteractor.this.bootStartStore.clearGhostFlagSnapshots();
                            AnalyticsInteractor.this.invalidateGhostFlagExposures();
                        } else if (!Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.c.f40695a)) {
                            ra0.m18540d();
                            return null;
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((InterfaceC3808vu) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.L$0 = null;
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.analytics.AnalyticsInteractor$2", m19201f = "AnalyticsInteractor.kt", m19202l = {169}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.AnalyticsInteractor$2 */
    public static final class C16962 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C16962(nv0<? super C16962> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return AnalyticsInteractor.this.new C16962(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C16962) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow<UserMetadata> m5145t0 = AnalyticsInteractor.this.authenticatorRepository.m5145t0();
                final AnalyticsInteractor analyticsInteractor = AnalyticsInteractor.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.analytics.AnalyticsInteractor.2.1
                    public final Object emit(UserMetadata userMetadata, nv0<? super Unit> nv0Var) {
                        String m5142q0;
                        if (userMetadata != null && AnalyticsInteractor.this.authenticatorRepository.m5146u0() == null && (m5142q0 = AnalyticsInteractor.this.authenticatorRepository.m5142q0()) != null) {
                            AnalyticsInteractor.this.registerUserProperties(m5142q0, userMetadata.getEmail());
                            AnalyticsInteractor.identify$default(AnalyticsInteractor.this, m5142q0, userMetadata.getEmail(), userMetadata.getFullName(), AnalyticsInteractor.this.devicePersonProperties(), null, 16, null);
                            return Unit.f27308a;
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((UserMetadata) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (m5145t0.collect(flowCollector, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.analytics.AnalyticsInteractor$3", m19201f = "AnalyticsInteractor.kt", m19202l = {191}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.AnalyticsInteractor$3 */
    public static final class C16973 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C16973(nv0<? super C16973> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return AnalyticsInteractor.this.new C16973(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C16973) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                StateFlow flagFlow$default = FeatureFlagStateHolder.flagFlow$default(AnalyticsInteractor.this.featureFlagStateHolder, RemoteConfigKeys.AndroidBootStartWhenA11yDisabled.getKey(), false, 2, null);
                final AnalyticsInteractor analyticsInteractor = AnalyticsInteractor.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.analytics.AnalyticsInteractor.3.1
                    public final Object emit(boolean z, nv0<? super Unit> nv0Var) {
                        ep4 ep4Var = gp4.f19614d0;
                        Boolean bootStartSnapshotEnabled = BootStartDecision.INSTANCE.bootStartSnapshotEnabled(qa4.m18180k(RemoteConfigKeys.AndroidBootStartWhenA11yDisabled.getKey()), AnalyticsInteractor.this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a);
                        if (bootStartSnapshotEnabled != null) {
                            AnalyticsInteractor analyticsInteractor2 = AnalyticsInteractor.this;
                            analyticsInteractor2.bootStartStore.persistFlagSnapshot(bootStartSnapshotEnabled.booleanValue());
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit(((Boolean) obj2).booleanValue(), (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (flagFlow$default.collect(flowCollector, this) == coroutineSingletons) {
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

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.analytics.AnalyticsInteractor$4", m19201f = "AnalyticsInteractor.kt", m19202l = {204}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.AnalyticsInteractor$4 */
    public static final class C16984 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;

        public C16984(nv0<? super C16984> nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return AnalyticsInteractor.this.new C16984(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C16984) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                Flow ghostFlagTrigger = AnalyticsInteractor.this.ghostFlagTrigger(RemoteConfigKeys.AndroidFlowRecoveryJob.getKey());
                final AnalyticsInteractor analyticsInteractor = AnalyticsInteractor.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.analytics.AnalyticsInteractor.4.1
                    public final Object emit(Pair<String, Integer> pair, nv0<? super Unit> nv0Var) {
                        FlagSnapshot ghostFlagSnapshot = AnalyticsInteractor.this.ghostFlagSnapshot(RemoteConfigKeys.AndroidFlowRecoveryJob.getKey(), RecoveryJobArm.INSTANCE.getVARIANTS());
                        if (ghostFlagSnapshot != null) {
                            AnalyticsInteractor.this.bootStartStore.persistRecoveryJobSnapshot(ghostFlagSnapshot);
                        }
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((Pair<String, Integer>) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (ghostFlagTrigger.collect(flowCollector, this) == coroutineSingletons) {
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

    public AnalyticsInteractor(Context context, AppRepo appRepo, AuthenticatorRepository authenticatorRepository, AnalyticsRepository analyticsRepository, SharedPrefsManager sharedPrefsManager, FeatureFlagStateHolder featureFlagStateHolder, BootStartStore bootStartStore) {
        context.getClass();
        appRepo.getClass();
        authenticatorRepository.getClass();
        analyticsRepository.getClass();
        sharedPrefsManager.getClass();
        featureFlagStateHolder.getClass();
        bootStartStore.getClass();
        this.context = context;
        this.appRepo = appRepo;
        this.authenticatorRepository = authenticatorRepository;
        this.analyticsRepository = analyticsRepository;
        this.sharedPrefsManager = sharedPrefsManager;
        this.featureFlagStateHolder = featureFlagStateHolder;
        this.bootStartStore = bootStartStore;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        firebaseAnalytics.getClass();
        this.firebaseAnalytics = firebaseAnalytics;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        ContextScope m15287a = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()));
        this.coroutineScope = m15287a;
        this.includeFeatureFlagsInEvents = new AtomicBoolean(false);
        this.dashboardReloadThrottle = new FeatureFlagReloadThrottle(60000L, null, 2, null);
        this.signInReloadThrottle = new FeatureFlagReloadThrottle(10000L, null, 2, null);
        BuildersKt.m15240d(m15287a, null, null, new C16951(null), 3);
        BuildersKt.m15240d(m15287a, null, null, new C16962(null), 3);
        BuildersKt.m15240d(m15287a, null, null, new C16973(null), 3);
        BuildersKt.m15240d(m15287a, null, null, new C16984(null), 3);
        C2473ib c2473ib = new C2473ib(0);
        c2473ib.f21417e = this;
        VarHandle.storeStoreFence();
        this.ghostRecoveryReader = C3243a.m14746b(c2473ib);
        C2473ib c2473ib2 = new C2473ib(1);
        c2473ib2.f21417e = this;
        VarHandle.storeStoreFence();
        this.recoveryJobReader = C3243a.m14746b(c2473ib2);
        C2473ib c2473ib3 = new C2473ib(2);
        c2473ib3.f21417e = this;
        VarHandle.storeStoreFence();
        this.ghostUpdateReader = C3243a.m14746b(c2473ib3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void capture$default(AnalyticsInteractor analyticsInteractor, AnalyticsEvent analyticsEvent, Map map, Map map2, Map map3, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            map2 = null;
        }
        if ((i & 8) != 0) {
            map3 = null;
        }
        if ((i & 16) != 0) {
            date = null;
        }
        analyticsInteractor.capture(analyticsEvent, map, map2, map3, date);
    }

    public static /* synthetic */ boolean captureAllWhenReady$default(AnalyticsInteractor analyticsInteractor, List list, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return analyticsInteractor.captureAllWhenReady(list, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureAllWhenReady$lambda$0(List list, AnalyticsInteractor analyticsInteractor, Date date) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            capture$default(analyticsInteractor, (AnalyticsEvent) it.next(), null, null, null, date, 14, null);
        }
        return Unit.f27308a;
    }

    private final void captureFeatureFlagCalled(String key, String variant) {
        qa4.m18175e(gp4.f19614d0, "$feature_flag_called", null, C3248c.m14838f(new Pair("$feature_flag", key), new Pair("$feature_flag_response", variant), new Pair(db0.m9159i("$feature/", key), variant)), null, null, null, null, 122);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean captureWhenReady$default(AnalyticsInteractor analyticsInteractor, AnalyticsEvent analyticsEvent, Date date, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        if ((i & 4) != 0) {
            function0 = new C3745u6(16);
        }
        return analyticsInteractor.captureWhenReady(analyticsEvent, date, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureWhenReady$lambda$1(AnalyticsInteractor analyticsInteractor, AnalyticsEvent analyticsEvent, Date date) {
        capture$default(analyticsInteractor, analyticsEvent, null, null, null, date, 14, null);
        return Unit.f27308a;
    }

    public static /* synthetic */ void captureWorkOsMigrationResult$default(AnalyticsInteractor analyticsInteractor, String str, String str2, String str3, String str4, String str5, Long l, Integer num, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            l = null;
        }
        if ((i & 64) != 0) {
            num = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        analyticsInteractor.captureWorkOsMigrationResult(str, str2, str3, str4, str5, l, num, z);
    }

    public static /* synthetic */ void captureWorkOsPrimaryResult$default(AnalyticsInteractor analyticsInteractor, String str, String str2, String str3, String str4, String str5, w26 w26Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            w26Var = null;
        }
        analyticsInteractor.captureWorkOsPrimaryResult(str, str2, str3, str4, str5, w26Var);
    }

    public static /* synthetic */ void captureWorkOsSessionEnded$default(AnalyticsInteractor analyticsInteractor, String str, boolean z, String str2, String str3, Long l, boolean z2, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            l = null;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        analyticsInteractor.captureWorkOsSessionEnded(str, z, str2, str3, l, z2, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> devicePersonProperties() {
        MapBuilder mapBuilder = new MapBuilder();
        String key = AnalyticsEvent.Property.DEVICE_MANUFACTURER.getKey();
        String str = Build.MANUFACTURER;
        str.getClass();
        mapBuilder.put(key, str);
        mapBuilder.put("android_version", Integer.valueOf(Build.VERSION.SDK_INT));
        mapBuilder.putAll(FlagTargetingProperties.deviceScoped$default(FlagTargetingProperties.INSTANCE, null, null, 3, null));
        return mapBuilder.m14824b();
    }

    private final Map<String, Object> getActiveFeatureFlags() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RemoteConfigKeys remoteConfigKeys : RemoteConfigKeys.getEntries()) {
            ep4 ep4Var = gp4.f19614d0;
            Object m18180k = qa4.m18180k(remoteConfigKeys.getKey());
            if (m18180k != null) {
                linkedHashMap.put(remoteConfigKeys.getKey(), m18180k);
            }
        }
        return linkedHashMap;
    }

    private final Map<String, Object> getDeviceProperties() {
        AppInfo currentVersion = this.appRepo.getCurrentVersion();
        return C3248c.m14838f(new Pair("device_model", Build.MODEL), new Pair("manufacturer", Build.MANUFACTURER), new Pair("app_version", currentVersion.getMajorVersion() + "." + currentVersion.getMinorVersion() + "." + currentVersion.getPatchVersion()));
    }

    private final MultiArmFlagReader getGhostRecoveryReader() {
        return (MultiArmFlagReader) this.ghostRecoveryReader.getF27288d();
    }

    private final MultiArmFlagReader getGhostUpdateReader() {
        return (MultiArmFlagReader) this.ghostUpdateReader.getF27288d();
    }

    private final LaunchRemoteConfig getLaunchRemoteConfig() {
        ep4 ep4Var = gp4.f19614d0;
        Object m18181l = qa4.m18181l(RemoteConfigKeys.LaunchConfigKey.getKey());
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Payload = " + m18181l);
        Map map = m18181l instanceof Map ? (Map) m18181l : null;
        LaunchRemoteConfig launchRemoteConfig = map != null ? LaunchConfigParserKt.toLaunchRemoteConfig(map) : null;
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "launch config received " + launchRemoteConfig);
        return launchRemoteConfig;
    }

    private final MultiArmFlagReader getRecoveryJobReader() {
        return (MultiArmFlagReader) this.recoveryJobReader.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlagSnapshot ghostFlagSnapshot(String key, Set<String> allowed) {
        String rawVariantForRead;
        if (!FeatureFlagsState.INSTANCE.isFresh(distinctId()) || (rawVariantForRead = rawVariantForRead(key)) == null) {
            return null;
        }
        if (!allowed.contains(rawVariantForRead)) {
            rawVariantForRead = "off";
        }
        return new FlagSnapshot(rawVariantForRead, this.authenticatorRepository.m5132g0().getValue() instanceof InterfaceC3808vu.a, rawVariantForRead.equals("off") ? null : FlagPayloadCodec.INSTANCE.encode(featureFlagPayload(key)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Pair<String, Integer>> ghostFlagTrigger(String key) {
        return FlowKt.m15480w(this.featureFlagStateHolder.variantFlow(key), FeatureFlagsState.INSTANCE.getLoadSignal(), new AnalyticsInteractor$ghostFlagTrigger$1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiArmFlagReader ghostRecoveryReader_delegate$lambda$0(AnalyticsInteractor analyticsInteractor) {
        return new MultiArmFlagReader(RemoteConfigKeys.AndroidA11yGhostRecovery.getKey(), GhostRecoveryArm.INSTANCE.getVARIANTS(), analyticsInteractor, null, null, null, null, 120, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiArmFlagReader ghostUpdateReader_delegate$lambda$0(AnalyticsInteractor analyticsInteractor) {
        return new MultiArmFlagReader(RemoteConfigKeys.AndroidA11yGhostInAppUpdate.getKey(), GhostUpdateArm.INSTANCE.getVARIANTS(), analyticsInteractor, null, null, null, null, 120, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0165, code lost:
    
        if (r10 == null) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void identify(String distinctId, String email, String fullName, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
        String str;
        mq4 mq4Var;
        mq4 mq4Var2;
        String obj;
        mq4 mq4Var3;
        qr4 m2116b;
        mq4 mq4Var4;
        mq4 mq4Var5;
        LinkedHashMap linkedHashMap = userProperties != null ? new LinkedHashMap(userProperties) : new LinkedHashMap();
        if (email != null) {
            linkedHashMap.put(CustomerIoInteractor.TRAIT_EMAIL, email);
        }
        if (fullName != null) {
            linkedHashMap.put("name", fullName);
        }
        linkedHashMap.putIfAbsent("user_id", distinctId);
        ep4 ep4Var = gp4.f19614d0;
        distinctId.getClass();
        gp4 gp4Var = gp4.f19615e0;
        gp4Var.getClass();
        if (gp4Var.m19868e() && gp4Var.m11882w("identify", false)) {
            if (!StringsKt.m15169N(distinctId)) {
                String m11875n = gp4Var.m11875n();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String m11874l = gp4Var.m11874l();
                if (StringsKt.m15169N(m11874l)) {
                    jp4 jp4Var = gp4Var.f39767i;
                    if (jp4Var != null && (mq4Var = jp4Var.f7057v) != null) {
                        mq4Var.log("identify called with invalid anonymousId: " + m11874l + '.');
                    }
                } else {
                    linkedHashMap2.put("$anon_distinct_id", m11874l);
                }
                boolean equals = m11875n.equals(distinctId);
                if (equals || gp4Var.m11878r()) {
                    str = distinctId;
                    if (!equals || (!(!linkedHashMap.isEmpty()) && (userPropertiesSetOnce == null || !(!userPropertiesSetOnce.isEmpty())))) {
                        jp4 jp4Var2 = gp4Var.f39767i;
                        if (jp4Var2 != null && (mq4Var2 = jp4Var2.f7057v) != null) {
                            mq4Var2.log("already identified with id: " + str + '.');
                        }
                    } else {
                        Pair[] pairArr = {new Pair("distinct_id", str), new Pair("userPropertiesToSet", lb4.m15962F(linkedHashMap)), new Pair("userPropertiesToSetOnce", userPropertiesSetOnce != null ? lb4.m15962F(userPropertiesSetOnce) : null)};
                        TreeMap treeMap = new TreeMap();
                        C3248c.m14844l(treeMap, pairArr);
                        jp4 jp4Var3 = gp4Var.f39767i;
                        if (jp4Var3 != null && (m2116b = jp4Var3.m2116b()) != null) {
                            C0939a c0939a = m2116b.f35771a;
                            c0939a.getClass();
                            StringWriter stringWriter = new StringWriter();
                            c0939a.m4386k(treeMap, Object.class, stringWriter);
                            obj = stringWriter.toString();
                        }
                        obj = treeMap.toString();
                        synchronized (gp4Var.f19626T) {
                            if (Intrinsics.m14858c(gp4Var.f19629W, obj)) {
                                jp4 jp4Var4 = gp4Var.f39767i;
                                if (jp4Var4 != null && (mq4Var3 = jp4Var4.f7057v) != null) {
                                    mq4Var3.log("A duplicate identify call was made with the same properties. The $set event has been ignored.");
                                }
                            } else {
                                gp4Var.f19629W = obj;
                                xo4 xo4Var = PostHogEventName.f10860e;
                                qa4.m18175e(gp4Var, "$set", str, null, linkedHashMap, userPropertiesSetOnce, null, null, 100);
                            }
                        }
                    }
                } else {
                    synchronized (gp4Var.f19623Q) {
                        gp4Var.m11884y(true);
                    }
                    xo4 xo4Var2 = PostHogEventName.f10860e;
                    str = distinctId;
                    qa4.m18175e(gp4Var, "$identify", str, linkedHashMap2, linkedHashMap, userPropertiesSetOnce, null, null, 96);
                    if (StringsKt.m15169N(m11875n)) {
                        jp4 jp4Var5 = gp4Var.f39767i;
                        if (jp4Var5 != null && (mq4Var4 = jp4Var5.f7057v) != null) {
                            mq4Var4.log("identify called with invalid former distinctId: " + m11875n + '.');
                        }
                    } else {
                        gp4Var.m19867d().mo11774a(m11875n, "anonymousId");
                    }
                    gp4Var.m19867d().mo11774a(str, "distinctId");
                    gp4Var.m11871A(linkedHashMap, userPropertiesSetOnce);
                    if (gp4Var.f19621O) {
                        jp4 jp4Var6 = gp4Var.f39767i;
                        gp4Var.m11881v(jp4Var6 != null ? jp4Var6.f7049n : null);
                    }
                }
                AppsFlyerLib.getInstance().setCustomerUserId(str);
            }
            jp4 jp4Var7 = gp4Var.f39767i;
            if (jp4Var7 != null && (mq4Var5 = jp4Var7.f7057v) != null) {
                mq4Var5.log("identify call not allowed, distinctId is invalid: " + distinctId + '.');
            }
        }
        str = distinctId;
        AppsFlyerLib.getInstance().setCustomerUserId(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(AnalyticsInteractor analyticsInteractor, String str, String str2, String str3, Map map, Map map2, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        analyticsInteractor.identify(str, str2, str3, map, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateGhostFlagExposures() {
        getGhostRecoveryReader().invalidate();
        getRecoveryJobReader().invalidate();
        getGhostUpdateReader().invalidate();
    }

    public static /* synthetic */ boolean isFeatureEnabled$default(AnalyticsInteractor analyticsInteractor, String str, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        return analyticsInteractor.isFeatureEnabled(str, z, bool);
    }

    private final boolean isMultivariateTestVariant(String key) {
        return Intrinsics.m14858c(multivariateVariant(key), "test");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> loginCompleteProperties(String userId) {
        Boolean resolveIsFirstLogin = LoginCompleteDecision.INSTANCE.resolveIsFirstLogin(isFeatureEnabled$default(this, RemoteConfigKeys.AndroidLoginCompleteFirstLoginProperty.getKey(), false, null, 6, null), this.sharedPrefsManager.getBooleanForUserOrNull(userId, PreferenceKeys.KEY_LOGIN_COMPLETE_STAMPED), SharedPrefsManager.getBooleanForUser$default(this.sharedPrefsManager, userId, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false, 4, null));
        if (resolveIsFirstLogin == null) {
            return C3248c.m14835c();
        }
        SharedPrefsManager.putBooleanForUser$default(this.sharedPrefsManager, userId, PreferenceKeys.KEY_LOGIN_COMPLETE_STAMPED, true, false, 8, null);
        return um3.m19856b(new Pair(AnalyticsEvent.Property.IS_FIRST_LOGIN.getKey(), resolveIsFirstLogin));
    }

    private final String multivariateVariant(String key) {
        String str;
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(key);
        String str2 = m18180k instanceof String ? (String) m18180k : null;
        if (str2 != null) {
            captureFeatureFlagCalled(key, str2);
            return str2;
        }
        FlowLogger flowLogger = FlowLogger.INSTANCE;
        String tag = KotlinExtensionKt.tag(this);
        if (m18180k != null) {
            str = f35.f17688a.getOrCreateKotlinClass(m18180k.getClass()).getSimpleName() + "(" + m18180k + ")";
        } else {
            str = KeepAliveFirstTextInserter.PROBE_NULL;
        }
        FlowLogger.logw$default(flowLogger, tag, db0.m9161k("Feature flag '", key, "' returned ", str, " — skipping $feature_flag_called (flags may not have loaded yet)"), null, 4, null);
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiArmFlagReader recoveryJobReader_delegate$lambda$0(AnalyticsInteractor analyticsInteractor) {
        return new MultiArmFlagReader(RemoteConfigKeys.AndroidFlowRecoveryJob.getKey(), RecoveryJobArm.INSTANCE.getVARIANTS(), analyticsInteractor, null, null, null, null, 120, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerUserProperties(String userId, String email) {
        ep4 ep4Var = gp4.f19614d0;
        ep4Var.m10200G(userId, "user_id");
        if (email != null) {
            ep4Var.m10200G(email, CustomerIoInteractor.TRAIT_EMAIL);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Registered user properties: user_id=" + userId + ", has_email=" + (email != null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setScreenUnlockReceiverEnabled(boolean enabled) {
        try {
            this.context.getPackageManager().setComponentEnabledSetting(new ComponentName(this.context, "com.wispr.flowapp.receiver.ScreenUnlockReceiver"), enabled ? 1 : 2, 1);
            return true;
        } catch (Exception e) {
            FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(this), db0.m9159i("setComponentEnabledSetting failed for ScreenUnlockReceiver: ", e.getMessage()), null, 4, null);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterUserProperties() {
        ep4 ep4Var = gp4.f19614d0;
        gp4 gp4Var = gp4.f19615e0;
        gp4Var.getClass();
        if (gp4Var.m19868e()) {
            gp4Var.m19867d().remove("user_id");
        }
        gp4Var.getClass();
        if (gp4Var.m19868e()) {
            gp4Var.m19867d().remove(CustomerIoInteractor.TRAIT_EMAIL);
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Unregistered user properties");
    }

    public final boolean areFeatureFlagsLoaded() {
        return FeatureFlagsState.INSTANCE.isLoaded();
    }

    public final String audioBackendStorageVariantForRead() {
        return rawVariantForRead(RemoteConfigKeys.AndroidAudioBackendStorage.getKey());
    }

    public final String batteryScreenVariantForRender() {
        String key = RemoteConfigKeys.AndroidOnboardingBatteryScreen.getKey();
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(key);
        if (Intrinsics.m14858c(m18180k, "test") || Intrinsics.m14858c(m18180k, "control")) {
            m18180k.getClass();
            return (String) m18180k;
        }
        if (m18180k == null) {
            return null;
        }
        FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(this), "Battery-screen flag '" + key + "' returned unsupported value '" + m18180k + "' — rendering control", null, 4, null);
        return null;
    }

    public final String bubbleVisibilityDailyVariant() {
        return multivariateVariant(RemoteConfigKeys.AndroidBubbleVisibilityDaily.getKey());
    }

    public final void capture(AnalyticsEvent event, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp) {
        event.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> properties = event.getProperties();
        if (properties != null) {
            linkedHashMap.putAll(properties);
        }
        linkedHashMap.put("platform", "android");
        linkedHashMap.put("android_version", Integer.valueOf(Build.VERSION.SDK_INT));
        if (this.includeFeatureFlagsInEvents.get()) {
            Map<String, Object> activeFeatureFlags = getActiveFeatureFlags();
            if (!activeFeatureFlags.isEmpty()) {
                linkedHashMap.put(AnalyticsEvent.Property.FEATURE_FLAGS.getKey(), activeFeatureFlags);
            }
        }
        qa4.m18175e(gp4.f19614d0, event.getName(), null, linkedHashMap, userProperties, userPropertiesSetOnce, groups, timestamp, 2);
        if (event instanceof MarketingFunnelEvent) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (!Intrinsics.m14858c((String) entry.getKey(), AnalyticsEvent.Property.FEATURE_FLAGS.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            try {
                FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
                String name = event.getName();
                Bundle bundle = new Bundle();
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    String str = (String) entry2.getKey();
                    Object value = entry2.getValue();
                    char c = 0;
                    Objects.checkIndex(0, 6);
                    if (value == null) {
                        c = 65535;
                    } else if (!(value instanceof String)) {
                        c = value instanceof Long ? (char) 1 : value instanceof Double ? (char) 2 : value instanceof Integer ? (char) 3 : value instanceof Boolean ? (char) 4 : (char) 65534;
                    }
                    if (c == 0) {
                        String str2 = (String) value;
                        str.getClass();
                        str2.getClass();
                        bundle.putString(str, str2);
                    } else if (c == 1) {
                        long longValue = ((Number) value).longValue();
                        str.getClass();
                        bundle.putLong(str, longValue);
                    } else if (c == 2) {
                        double doubleValue = ((Number) value).doubleValue();
                        str.getClass();
                        bundle.putDouble(str, doubleValue);
                    } else if (c == 3) {
                        long intValue = ((Number) value).intValue();
                        str.getClass();
                        bundle.putLong(str, intValue);
                    } else if (c != 4) {
                        String obj = value.toString();
                        str.getClass();
                        obj.getClass();
                        bundle.putString(str, obj);
                    } else {
                        long j = ((Boolean) value).booleanValue() ? 1L : 0L;
                        str.getClass();
                        bundle.putLong(str, j);
                    }
                }
                c77 c77Var = firebaseAnalytics.f10272a;
                c77Var.getClass();
                c77Var.m2889b(new p67(c77Var, (String) null, name, bundle, false));
                AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
                Context context = this.context;
                String name2 = event.getName();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(um3.m19855a(linkedHashMap2.size()));
                for (Object obj2 : linkedHashMap2.entrySet()) {
                    linkedHashMap3.put(((Map.Entry) obj2).getKey(), ((Map.Entry) obj2).getValue().toString());
                }
                if (linkedHashMap3.isEmpty()) {
                    linkedHashMap3 = null;
                }
                appsFlyerLib.logEvent(context, name2, linkedHashMap3);
                FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Marketing funnel event sent to Firebase + AppsFlyer: " + event.getName());
            } catch (Exception e) {
                FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(this), sx2.m19184p("Failed to fan out marketing event ", event.getName(), ": ", e.getMessage()), null, 4, null);
            }
        }
    }

    public final boolean captureAllWhenReady(List<? extends AnalyticsEvent> events, Date timestamp) {
        events.getClass();
        timestamp.getClass();
        if (events.isEmpty()) {
            return true;
        }
        AnalyticsReadyGate analyticsReadyGate = AnalyticsReadyGate.INSTANCE;
        C2303f4 c2303f4 = new C2303f4(2);
        c2303f4.f17708i = events;
        c2303f4.f17709v = this;
        c2303f4.f17707e = timestamp;
        VarHandle.storeStoreFence();
        return analyticsReadyGate.runWhenReady(c2303f4);
    }

    public final void captureAudioBackendStorageExposure(String variant) {
        variant.getClass();
        captureFeatureFlagCalled(RemoteConfigKeys.AndroidAudioBackendStorage.getKey(), variant);
    }

    public final void captureFeatureFlagExposure(String key, String variant) {
        key.getClass();
        variant.getClass();
        captureFeatureFlagCalled(key, variant);
    }

    public final void captureOnboardingPipFallbackLaunched(String contentMode, String oemGroup, long resolvedDelayMs, String fallbackTrigger) {
        contentMode.getClass();
        oemGroup.getClass();
        fallbackTrigger.getClass();
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPipFallbackLaunched(C3248c.m14842j(getDeviceProperties(), C3248c.m14838f(new Pair("content_mode", contentMode), new Pair("oem_group", oemGroup), new Pair("resolved_delay_ms", Long.valueOf(resolvedDelayMs)), new Pair("fallback_trigger", fallbackTrigger)))), null, null, null, null, 30, null);
    }

    public final void captureOnboardingPipFirstFrameTimeout() {
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPipFirstFrameTimeout(getDeviceProperties()), null, null, null, null, 30, null);
    }

    public final void captureOnboardingPipLaunched(String contentMode, String oemGroup, long resolvedDelayMs, String delaySource) {
        contentMode.getClass();
        oemGroup.getClass();
        delaySource.getClass();
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPipLaunched(C3248c.m14842j(getDeviceProperties(), C3248c.m14838f(new Pair("content_mode", contentMode), new Pair("oem_group", oemGroup), new Pair("resolved_delay_ms", Long.valueOf(resolvedDelayMs)), new Pair("delay_source", delaySource)))), null, null, null, null, 30, null);
    }

    public final void captureOnboardingPipNotShown() {
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPipNotShown(getDeviceProperties()), null, null, null, null, 30, null);
    }

    public final void captureOnboardingPipShown(long latencyMs, String contentMode, String oemGroup, long resolvedDelayMs, String latencySource) {
        contentMode.getClass();
        oemGroup.getClass();
        latencySource.getClass();
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingPipShown(C3248c.m14842j(getDeviceProperties(), C3248c.m14838f(new Pair("latency_ms", Long.valueOf(latencyMs)), new Pair("latency_source", latencySource), new Pair("content_mode", contentMode), new Pair("oem_group", oemGroup), new Pair("resolved_delay_ms", Long.valueOf(resolvedDelayMs))))), null, null, null, null, 30, null);
    }

    public final void captureOnboardingTiyExposureExcluded(String reason) {
        reason.getClass();
        capture$default(this, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYExposureExcluded(xp5.m20985q(AnalyticsEvent.Property.TIY_EXPOSURE_EXCLUSION_REASON.getKey(), reason)), null, null, null, null, 30, null);
    }

    public final void captureOnboardingTiyLatchTimeout() {
        capture$default(this, AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYLatchTimeout.INSTANCE, null, null, null, null, 30, null);
    }

    public final void captureOnboardingTiyPttRevampExposure(String variant) {
        variant.getClass();
        captureFeatureFlagCalled(RemoteConfigKeys.AndroidOnboardingTiyPttRevamp.getKey(), variant);
    }

    public final boolean captureWhenReady(AnalyticsEvent event, Date timestamp, Function0<Unit> onDelivered) {
        event.getClass();
        timestamp.getClass();
        onDelivered.getClass();
        AnalyticsReadyGate analyticsReadyGate = AnalyticsReadyGate.INSTANCE;
        C2303f4 c2303f4 = new C2303f4(3);
        c2303f4.f17708i = this;
        c2303f4.f17709v = event;
        c2303f4.f17707e = timestamp;
        VarHandle.storeStoreFence();
        return analyticsReadyGate.runWhenReady(c2303f4, onDelivered);
    }

    public final void captureWorkOsMigrationExposure(String variant) {
        variant.getClass();
        captureFeatureFlagCalled(RemoteConfigKeys.AndroidWorkOsEnabled.getKey(), variant);
    }

    public final void captureWorkOsMigrationResult(String outcome, String reason, String arm, String renewalArm, String trigger, Long lifetimeSeconds, Integer sampleRateBps, boolean migratePrimary) {
        outcome.getClass();
        arm.getClass();
        renewalArm.getClass();
        trigger.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.OUTCOME.getKey(), outcome);
        if (reason != null) {
            mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason);
        }
        mapBuilder.put(AnalyticsEvent.Property.VARIANT.getKey(), arm);
        mapBuilder.put(AnalyticsEvent.Property.RENEWAL_VARIANT.getKey(), renewalArm);
        mapBuilder.put(AnalyticsEvent.Property.MIGRATION_TRIGGER.getKey(), trigger);
        mapBuilder.put(AnalyticsEvent.Property.MIGRATE_PRIMARY.getKey(), Boolean.valueOf(migratePrimary));
        if (lifetimeSeconds != null) {
            mapBuilder.put(AnalyticsEvent.Property.LIFETIME_SECONDS.getKey(), Long.valueOf(lifetimeSeconds.longValue()));
        }
        if (sampleRateBps != null) {
            mapBuilder.put(AnalyticsEvent.Property.SAMPLE_RATE_BPS.getKey(), Integer.valueOf(sampleRateBps.intValue()));
        }
        capture$default(this, new AnalyticsEvent.AuthAnalyticsEvent.WorkOsMigrationResult(mapBuilder.m14824b()), null, null, null, null, 30, null);
    }

    public final void captureWorkOsPrimaryExposure(String variant) {
        variant.getClass();
        captureFeatureFlagCalled(RemoteConfigKeys.AndroidWorkOsPrimary.getKey(), variant);
    }

    public final void captureWorkOsPrimaryResult(String outcome, String arm, String reason, String surface, String host, w26 terminal) {
        Long m20366i;
        Long m20365h;
        Long m20364g;
        String m20367j;
        outcome.getClass();
        AuthSignalTelemetry.f11456a.m5015o(outcome, reason, surface, arm == null ? "unknown" : arm, host);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.OUTCOME.getKey(), outcome);
        String key = AnalyticsEvent.Property.VARIANT.getKey();
        if (arm == null) {
            arm = "unknown";
        }
        mapBuilder.put(key, arm);
        if (reason != null) {
            mapBuilder.put(AnalyticsEvent.Property.FAILURE_REASON.getKey(), reason);
        }
        if (surface != null) {
            mapBuilder.put(AnalyticsEvent.Property.AUTH_SURFACE.getKey(), surface);
        }
        if (host != null) {
            mapBuilder.put(AnalyticsEvent.Property.WORKOS_HOST.getKey(), host);
        }
        if (terminal != null && (m20367j = terminal.m20367j()) != null) {
            mapBuilder.put(AnalyticsEvent.Property.WORKOS_SESSION_ID.getKey(), m20367j);
        }
        if (terminal != null && (m20364g = terminal.m20364g()) != null) {
            mapBuilder.put(AnalyticsEvent.Property.BEARER_AGE_HOURS.getKey(), Long.valueOf(m20364g.longValue()));
        }
        if (terminal != null && (m20365h = terminal.m20365h()) != null) {
            mapBuilder.put(AnalyticsEvent.Property.HOURS_PAST_EXPIRY.getKey(), Long.valueOf(m20365h.longValue()));
        }
        if (terminal != null && (m20366i = terminal.m20366i()) != null) {
            mapBuilder.put(AnalyticsEvent.Property.INSTALL_AGE_DAYS.getKey(), Long.valueOf(m20366i.longValue()));
        }
        capture$default(this, new AnalyticsEvent.AuthAnalyticsEvent.WorkOsPrimaryResult(mapBuilder.m14824b()), null, null, null, null, 30, null);
    }

    public final void captureWorkOsSessionEnded(String outcome, boolean adopted, String arm, String renewalArm, Long remainingSeconds, boolean primary, String primaryArm) {
        outcome.getClass();
        renewalArm.getClass();
        if (primaryArm == null) {
            primaryArm = "unknown";
        }
        AuthSignalTelemetry.f11456a.m5016q(outcome, primary, arm == null ? "unknown" : arm, primaryArm);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.OUTCOME.getKey(), outcome);
        mapBuilder.put(AnalyticsEvent.Property.ADOPTED.getKey(), Boolean.valueOf(adopted));
        String key = AnalyticsEvent.Property.VARIANT.getKey();
        if (arm == null) {
            arm = "unknown";
        }
        mapBuilder.put(key, arm);
        mapBuilder.put(AnalyticsEvent.Property.RENEWAL_VARIANT.getKey(), renewalArm);
        mapBuilder.put(AnalyticsEvent.Property.PRIMARY_SESSION.getKey(), Boolean.valueOf(primary));
        mapBuilder.put(AnalyticsEvent.Property.PRIMARY_VARIANT.getKey(), primaryArm);
        if (remainingSeconds != null) {
            mapBuilder.put(AnalyticsEvent.Property.REMAINING_SECONDS.getKey(), Long.valueOf(remainingSeconds.longValue()));
        }
        capture$default(this, new AnalyticsEvent.AuthAnalyticsEvent.WorkOsSessionEnded(mapBuilder.m14824b()), null, null, null, null, 30, null);
    }

    public final String dictationStartLatencyVariant() {
        String multivariateVariant = multivariateVariant(RemoteConfigKeys.AndroidDictationStartLatency.getKey());
        if (Intrinsics.m14858c(multivariateVariant, "test") || Intrinsics.m14858c(multivariateVariant, "control")) {
            return multivariateVariant;
        }
        if (multivariateVariant == null) {
            return null;
        }
        FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(this), db0.m9160j("Dictation-start-latency flag returned unsupported variant '", multivariateVariant, "' — unenrolled"), null, 4, null);
        return null;
    }

    public final boolean disableConnectivityManager() {
        return this.analyticsRepository.disableConnectivityManager();
    }

    public final void disableFeatureFlagTracking() {
        this.includeFeatureFlagsInEvents.set(false);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Feature flag tracking disabled for events");
    }

    public final String distinctId() {
        ep4 ep4Var = gp4.f19614d0;
        gp4 gp4Var = gp4.f19615e0;
        return !gp4Var.m19868e() ? "" : gp4Var.m11875n();
    }

    public final void enableFeatureFlagTracking() {
        this.includeFeatureFlagsInEvents.set(true);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Feature flag tracking enabled for events");
    }

    public final void exposeBatteryScreenVariant(String variant) {
        variant.getClass();
        captureFeatureFlagCalled(RemoteConfigKeys.AndroidOnboardingBatteryScreen.getKey(), variant);
    }

    public final Object featureFlagPayload(String key) {
        key.getClass();
        ep4 ep4Var = gp4.f19614d0;
        return qa4.m18181l(key);
    }

    public final void flush() {
        try {
            gp4.f19614d0.flush();
        } catch (Exception e) {
            FlowLogger.logw$default(FlowLogger.INSTANCE, KotlinExtensionKt.tag(this), db0.m9159i("PostHog flush failed: ", e.getMessage()), null, 4, null);
        }
    }

    public final List<AttributionItem> getAttributionItems() {
        return this.analyticsRepository.getAttributionItems();
    }

    public final List<AttributionItem> getInlineAttributionItems() {
        return this.analyticsRepository.getInlineAttributionItems();
    }

    public final boolean isA11yBridgeParkingEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidA11yBridgeParkUnbound.getKey(), false, 4);
    }

    public final boolean isA11yPaymentAppContextEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidA11yPaymentAppContext.getKey(), true, 4);
    }

    public final boolean isAccessibilityHealthMonitorEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidAccessibilityHealthMonitor.getKey(), false, 4);
    }

    public final boolean isAccessibilityRecoverySurfacingEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidAccessibilityRecoverySurfacing.getKey(), true, 4);
    }

    public final boolean isBubbleVisibilityWatchdogEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidBubbleVisibilityWatchdog.getKey(), false, 4);
    }

    public final boolean isDictationJourneySentryTelemetryEnabled() {
        return isMultivariateTestVariant(RemoteConfigKeys.AndroidDictationJourneySentryTelemetry.getKey());
    }

    public final boolean isFeatureEnabled(String key, boolean defaultValue, Boolean sendFeatureFlagEvent) {
        key.getClass();
        return gp4.f19614d0.mo10209j(key, defaultValue, sendFeatureFlagEvent);
    }

    public final boolean isIpAllowlistEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.IpAllowlistAndroidEnabled.getKey(), false, 4);
    }

    public final boolean isMicPermissionSheetTelemetryEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidMicPermissionSheetTelemetry.getKey(), true, 4);
    }

    public final boolean isMicrosoftWorkosPrimaryEnabled() {
        return isFeatureEnabled(RemoteConfigKeys.AndroidMicrosoftWorkosPrimary.getKey(), false, Boolean.FALSE);
    }

    public final boolean isOnboardingIntroPreLoginEnabled() {
        return isMultivariateTestVariant(RemoteConfigKeys.AndroidOnboardingIntroPreLogin.getKey());
    }

    public final boolean isPasteTextSentryTelemetryEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidPasteTextSentryTelemetry.getKey(), true, 4);
    }

    public final boolean isPostUpdateRecoveryEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidPostUpdateRecovery.getKey(), false, 4);
    }

    public final boolean isProactiveTokenRefreshEnabled() {
        return isMultivariateTestVariant(RemoteConfigKeys.AndroidProactiveTokenRefresh.getKey());
    }

    public final boolean isSentryLogsEnabled() {
        return qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidSentryLogs.getKey(), false, 4);
    }

    public final boolean isWisprFlowUser() {
        boolean isFeatureEnabled$default = isFeatureEnabled$default(this, RemoteConfigKeys.IsWisprFlowUser.getKey(), false, null, 4, null);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "isWisprFlowUser? " + isFeatureEnabled$default);
        return isFeatureEnabled$default;
    }

    public final boolean isWorkosCapableAuthEnabled() {
        return isFeatureEnabled(RemoteConfigKeys.AndroidWorkosCapableAuth.getKey(), false, Boolean.FALSE);
    }

    public final boolean isWorkosCustomAuthDomainEnabled() {
        return isFeatureEnabled(RemoteConfigKeys.AndroidWorkosCustomAuthDomain.getKey(), true, Boolean.FALSE);
    }

    public final boolean isWorkosMigratePrimaryEnabled() {
        return isFeatureEnabled(RemoteConfigKeys.AndroidWorkosMigratePrimary.getKey(), false, Boolean.FALSE);
    }

    public final String onboardingTiyPttRevampVariantName() {
        String onboardingTiyPttRevampVariantRaw = onboardingTiyPttRevampVariantRaw();
        return onboardingTiyPttRevampVariantRaw == null ? "none" : onboardingTiyPttRevampVariantRaw;
    }

    public final String onboardingTiyPttRevampVariantRaw() {
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(RemoteConfigKeys.AndroidOnboardingTiyPttRevamp.getKey());
        if (m18180k instanceof String) {
            return (String) m18180k;
        }
        return null;
    }

    public final MultiArmFlagReader.Resolved peekGhostRecovery() {
        return getGhostRecoveryReader().peek();
    }

    public final MultiArmFlagReader.Resolved peekGhostUpdate() {
        return getGhostUpdateReader().peek();
    }

    public final String rawVariantForRead(String key) {
        key.getClass();
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(key);
        if (m18180k instanceof String) {
            return (String) m18180k;
        }
        return null;
    }

    public final void reloadFeatureFlags() {
        gp4.f19614d0.m10201H(null);
    }

    public final void reloadFeatureFlagsForSignIn() {
        if (this.signInReloadThrottle.tryAcquire()) {
            gp4.f19614d0.m10201H(FlagsLoadedCallback.INSTANCE.getCurrent());
        }
    }

    public final boolean reloadFeatureFlagsThrottled() {
        if (!this.dashboardReloadThrottle.tryAcquire()) {
            return false;
        }
        reloadFeatureFlags();
        return true;
    }

    public final void reset() {
        disableFeatureFlagTracking();
        unregisterUserProperties();
        ep4 ep4Var = gp4.f19614d0;
        gp4 gp4Var = gp4.f19615e0;
        if (gp4Var.m19868e()) {
            gp4Var.m19867d().mo11778j(CollectionsKt.m14783n0(C3246b.m14803l(DiagnosticsEntry.VERSION_KEY, "build")));
            br4 m11877q = gp4Var.m11877q();
            if (m11877q != null) {
                m11877q.m2667a();
            }
            gp4Var.f19628V.clear();
            synchronized (gp4Var.f19626T) {
                gp4Var.f19629W = null;
            }
            synchronized (gp4Var.f19623Q) {
                gp4Var.f19631Y = false;
            }
            synchronized (gp4Var.f19624R) {
                gp4Var.f19632Z = false;
            }
            gp4Var.mo10207g();
            gp4Var.mo10208i();
            if (gp4Var.f19621O) {
                jp4 jp4Var = gp4Var.f39767i;
                gp4Var.m11881v(jp4Var != null ? jp4Var.f7049n : null);
            }
        }
        FeatureFlagsState.INSTANCE.reset();
        ep4Var.m10202I(FlagTargetingProperties.deviceScoped$default(FlagTargetingProperties.INSTANCE, null, null, 3, null));
        this.featureFlagStateHolder.resetToDefaults();
        this.bootStartStore.persistFlagSnapshot(false);
        this.bootStartStore.persistScreenUnlockRecoverySnapshot(false);
        setScreenUnlockReceiverEnabled(false);
        this.bootStartStore.clearGhostFlagSnapshots();
        invalidateGhostFlagExposures();
    }

    public final MultiArmFlagReader.Resolved resolveGhostRecovery() {
        return getGhostRecoveryReader().resolve();
    }

    public final MultiArmFlagReader.Resolved resolveGhostUpdate() {
        return getGhostUpdateReader().resolve();
    }

    public final MultiArmFlagReader.Resolved resolveRecoveryJob() {
        return getRecoveryJobReader().resolve();
    }

    public final boolean shouldForceUpdate() {
        boolean isFeatureEnabled$default = isFeatureEnabled$default(this, "android_launch_remote_config", false, null, 6, null);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "remoteConfig enabled for android_launch_remote_config? " + isFeatureEnabled$default);
        LaunchRemoteConfig launchRemoteConfig = getLaunchRemoteConfig();
        AppInfo currentVersion = this.appRepo.getCurrentVersion();
        AppInfo appInfo = launchRemoteConfig != null ? new AppInfo(launchRemoteConfig.getForceUpdateVersion()) : null;
        boolean z = false;
        if (appInfo != null && appInfo.isGreaterThan(currentVersion)) {
            z = true;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "remoteConfig says we should upgrade? " + z);
        return z;
    }

    public final void stopSessionReplay() {
        mq4 mq4Var;
        ep4 ep4Var = gp4.f19614d0;
        gp4 gp4Var = gp4.f19615e0;
        if (gp4Var.m19868e()) {
            PostHogSessionReplayHandler postHogSessionReplayHandler = gp4Var.f19630X;
            if (postHogSessionReplayHandler != null) {
                if (postHogSessionReplayHandler.isActive()) {
                    postHogSessionReplayHandler.stop();
                }
            } else {
                jp4 jp4Var = gp4Var.f39767i;
                if (jp4Var == null || (mq4Var = jp4Var.f7057v) == null) {
                    return;
                }
                mq4Var.log("Session replay isn't installed.");
            }
        }
    }

    public final void testResetOnboarding() {
        ep4 ep4Var = gp4.f19614d0;
        gp4.f19615e0.m11872B();
    }

    public final ImeReacquireArms textInsertionImeReacquireArms() {
        return ImeReacquireArms.INSTANCE.fromVariant(multivariateVariant(RemoteConfigKeys.AndroidTextInsertionImeReacquire.getKey()));
    }

    public final String textInsertionV3Variant() {
        return multivariateVariant(RemoteConfigKeys.AndroidTextInsertionV3.getKey());
    }

    public final String tlsHandshakeTelemetryVariant() {
        return multivariateVariant(RemoteConfigKeys.AndroidTlsHandshakeTelemetry.getKey());
    }

    public final String workOsMigrationVariantRaw() {
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(RemoteConfigKeys.AndroidWorkOsEnabled.getKey());
        if (m18180k instanceof String) {
            return (String) m18180k;
        }
        return null;
    }

    public final String workOsPrimaryVariantRaw() {
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(RemoteConfigKeys.AndroidWorkOsPrimary.getKey());
        if (m18180k instanceof String) {
            return (String) m18180k;
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/AnalyticsInteractorKt.java =====
package com.wispr.analytics;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"KEY_PLATFORM", "", "PLATFORM", "KEY_USER_ID", "KEY_EMAIL", "KEY_ANDROID_VERSION", "FEATURE_FLAG_VARIANT_TEST", "FEATURE_FLAG_VARIANT_CONTROL", "IME_REACQUIRE_VARIANT_TEST_EXCLUDE_IN_CALL", "IME_REACQUIRE_VARIANT_TEST_ALL", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AnalyticsInteractorKt {
    public static final String FEATURE_FLAG_VARIANT_CONTROL = "control";
    public static final String FEATURE_FLAG_VARIANT_TEST = "test";
    public static final String IME_REACQUIRE_VARIANT_TEST_ALL = "test_all";
    public static final String IME_REACQUIRE_VARIANT_TEST_EXCLUDE_IN_CALL = "test_exclude_in_call";
    private static final String KEY_ANDROID_VERSION = "android_version";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PLATFORM = "platform";
    private static final String KEY_USER_ID = "user_id";
    private static final String PLATFORM = "android";
}

// ===== FILE: com/wispr/analytics/AnalyticsInteractor_Factory.java =====
package com.wispr.analytics;

import android.content.Context;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.app.AppRepo;
import com.wispr.data.boot.BootStartStore;
import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AnalyticsInteractor_Factory implements xw4 {
    private final xw4 analyticsRepositoryProvider;
    private final xw4 appRepoProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 bootStartStoreProvider;
    private final xw4 contextProvider;
    private final xw4 featureFlagStateHolderProvider;
    private final xw4 sharedPrefsManagerProvider;

    private AnalyticsInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        this.contextProvider = xw4Var;
        this.appRepoProvider = xw4Var2;
        this.authenticatorRepositoryProvider = xw4Var3;
        this.analyticsRepositoryProvider = xw4Var4;
        this.sharedPrefsManagerProvider = xw4Var5;
        this.featureFlagStateHolderProvider = xw4Var6;
        this.bootStartStoreProvider = xw4Var7;
    }

    public static AnalyticsInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        return new AnalyticsInteractor_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7);
    }

    public static AnalyticsInteractor newInstance(Context context, AppRepo appRepo, AuthenticatorRepository authenticatorRepository, AnalyticsRepository analyticsRepository, SharedPrefsManager sharedPrefsManager, FeatureFlagStateHolder featureFlagStateHolder, BootStartStore bootStartStore) {
        return new AnalyticsInteractor(context, appRepo, authenticatorRepository, analyticsRepository, sharedPrefsManager, featureFlagStateHolder, bootStartStore);
    }

    @Override // p000.yw4
    public AnalyticsInteractor get() {
        return newInstance((Context) this.contextProvider.get(), (AppRepo) this.appRepoProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (AnalyticsRepository) this.analyticsRepositoryProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get(), (BootStartStore) this.bootStartStoreProvider.get());
    }
}

// ===== FILE: com/wispr/analytics/AnalyticsReadyGate.java =====
package com.wispr.analytics;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import p000.C2208cp;
import p000.C2392g4;
import p000.C3745u6;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u0003R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/analytics/AnalyticsReadyGate;", "", "<init>", "()V", "", "markReady", "Lkotlin/Function0;", "action", "", "runWhenReady", "(Lkotlin/jvm/functions/Function0;)Z", "onDelivered", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Z", "resetForTest$Flow_App_shared", "resetForTest", "", "MAX_PENDING", "I", "lock", "Ljava/lang/Object;", "ready", "Z", "Lcp;", AudioAfterCommit.SPLIT_PENDING, "Lcp;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AnalyticsReadyGate {
    private static final int MAX_PENDING = 16;
    private static boolean ready;
    public static final AnalyticsReadyGate INSTANCE = new AnalyticsReadyGate();
    private static final Object lock = new Object();
    private static final C2208cp pending = new C2208cp();

    private AnalyticsReadyGate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runWhenReady$lambda$1(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f27308a;
    }

    public final void markReady() {
        synchronized (lock) {
            if (ready) {
                return;
            }
            ready = true;
            C2208cp c2208cp = pending;
            List m14783n0 = CollectionsKt.m14783n0(c2208cp);
            c2208cp.clear();
            Iterator it = m14783n0.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    public final void resetForTest$Flow_App_shared() {
        synchronized (lock) {
            ready = false;
            pending.clear();
        }
    }

    public final boolean runWhenReady(Function0<Unit> action, Function0<Unit> onDelivered) {
        action.getClass();
        onDelivered.getClass();
        C2392g4 c2392g4 = new C2392g4(2);
        c2392g4.f18750i = action;
        c2392g4.f18749e = onDelivered;
        VarHandle.storeStoreFence();
        synchronized (lock) {
            if (ready) {
                c2392g4.invoke();
                return true;
            }
            C2208cp c2208cp = pending;
            if (c2208cp.getF27319e() >= 16) {
                return false;
            }
            c2208cp.addLast(c2392g4);
            return true;
        }
    }

    public final boolean runWhenReady(Function0<Unit> action) {
        action.getClass();
        return runWhenReady(action, new C3745u6(17));
    }
}

// ===== FILE: com/wispr/analytics/AnalyticsRepository.java =====
package com.wispr.analytics;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.attribution.AttributionItemKt;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.List;
import kotlin.Metadata;
import p000.ep4;
import p000.gp4;
import p000.qa4;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u0006\u0010\t\u001a\u00020\nÊ\u0001\u0002\b\f¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/analytics/AnalyticsRepository;", "", "<init>", "()V", "Ljavax/inject/Inject;", "getAttributionItems", "", "Lcom/wispr/data/attribution/AttributionItem;", "getInlineAttributionItems", "disableConnectivityManager", "", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AnalyticsRepository {
    public final boolean disableConnectivityManager() {
        boolean m18184o = qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.DisableConnectivityManager.getKey(), false, 4);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "disable connectivity manager? = " + m18184o);
        return m18184o;
    }

    public final List<AttributionItem> getAttributionItems() {
        ep4 ep4Var = gp4.f19614d0;
        RemoteConfigKeys remoteConfigKeys = RemoteConfigKeys.AttributionItems;
        if (!qa4.m18184o(ep4Var, remoteConfigKeys.getKey(), false, 4)) {
            return null;
        }
        Object m18181l = qa4.m18181l(remoteConfigKeys.getKey());
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Attribution payload = " + m18181l);
        return AttributionItemKt.parseAttributionPayload(m18181l);
    }

    public final List<AttributionItem> getInlineAttributionItems() {
        ep4 ep4Var = gp4.f19614d0;
        RemoteConfigKeys remoteConfigKeys = RemoteConfigKeys.AttributionItems;
        if (qa4.m18184o(ep4Var, remoteConfigKeys.getKey(), false, 4)) {
            return AttributionItemKt.parseInlineAttributionPayload(qa4.m18181l(remoteConfigKeys.getKey()));
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/AnalyticsRepository_Factory.java =====
package com.wispr.analytics;

import p000.xw4;

/* loaded from: classes2.dex */
public final class AnalyticsRepository_Factory implements xw4 {

    public static final class InstanceHolder {
        static final AnalyticsRepository_Factory INSTANCE = new AnalyticsRepository_Factory();

        private InstanceHolder() {
        }
    }

    public static AnalyticsRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsRepository newInstance() {
        return new AnalyticsRepository();
    }

    @Override // p000.yw4
    public AnalyticsRepository get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/analytics/AudioSharingTelemetryFlagKt.java =====
package com.wispr.analytics;

import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import p000.gp4;
import p000.qa4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"audioSharingTelemetryEnabled", "", "()Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingTelemetryFlagKt {
    public static final Boolean audioSharingTelemetryEnabled() {
        if (FeatureFlagsState.INSTANCE.isLoaded()) {
            return Boolean.valueOf(qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidAudioSharingTelemetry.getKey(), true, 4));
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/AuthSignalTelemetryFlagKt.java =====
package com.wispr.analytics;

import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import p000.gp4;
import p000.qa4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"authSignalTelemetryEnabled", "", "()Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthSignalTelemetryFlagKt {
    public static final Boolean authSignalTelemetryEnabled() {
        if (FeatureFlagsState.INSTANCE.isLoaded()) {
            return Boolean.valueOf(qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidAuthSignalSentryTelemetry.getKey(), true, 4));
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/AuthStorageTelemetryFlagKt.java =====
package com.wispr.analytics;

import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import p000.gp4;
import p000.qa4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"authStorageTelemetryEnabled", "", "()Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthStorageTelemetryFlagKt {
    public static final Boolean authStorageTelemetryEnabled() {
        if (FeatureFlagsState.INSTANCE.isLoaded()) {
            return Boolean.valueOf(qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidAuthStorageSentryTelemetry.getKey(), true, 4));
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/BatterySnapshot.java =====
package com.wispr.analytics;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/analytics/BatterySnapshot;", "", "<init>", "()V", "capture", "", "", "context", "Landroid/content/Context;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BatterySnapshot {
    public static final BatterySnapshot INSTANCE = new BatterySnapshot();

    private BatterySnapshot() {
    }

    public final Map<String, Object> capture(Context context) {
        context.getClass();
        try {
            Object systemService = context.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", 100) : 100;
            boolean z = false;
            int intExtra3 = registerReceiver != null ? registerReceiver.getIntExtra("plugged", 0) : 0;
            Pair pair = new Pair("battery_pct", Integer.valueOf(intExtra2 > 0 ? (intExtra * 100) / intExtra2 : -1));
            Pair pair2 = new Pair("is_charging", Boolean.valueOf(intExtra3 != 0));
            Pair pair3 = new Pair("is_doze", Boolean.valueOf(powerManager != null && powerManager.isDeviceIdleMode()));
            if (powerManager != null && powerManager.isPowerSaveMode()) {
                z = true;
            }
            return C3248c.m14838f(pair, pair2, pair3, new Pair("is_power_save", Boolean.valueOf(z)));
        } catch (Exception unused) {
            return C3248c.m14835c();
        }
    }
}

// ===== FILE: com/wispr/analytics/C1699xbf3e7695.java =====
package com.wispr.analytics;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/analytics/CustomerIoInteractor$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.analytics.CustomerIoInteractor$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1699xbf3e7695 extends AbstractC3249a implements CoroutineExceptionHandler {
    final /* synthetic */ CustomerIoInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699xbf3e7695(CoroutineExceptionHandler.Key key, CustomerIoInteractor customerIoInteractor) {
        super(key);
        this.this$0 = customerIoInteractor;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge(KotlinExtensionKt.tag(this.this$0), "Uncaught exception in CustomerIoInteractor coroutine scope", exception);
    }
}

// ===== FILE: com/wispr/analytics/ClientContextKt.java =====
package com.wispr.analytics;

import android.os.Build;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000\u001aE\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00062*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t0\b\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\tH\u0000¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m14736d2 = {"addClientContext", "", "", "", "", "analyticsPropertiesWithClientContext", "", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/Map;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ClientContextKt {
    public static final void addClientContext(Map<String, Object> map) {
        map.getClass();
        map.put(AnalyticsEvent.Property.DEVICE_MANUFACTURER.getKey(), Build.MANUFACTURER);
        map.put(AnalyticsEvent.Property.APP_VERSION.getKey(), SharedBuildConfig.INSTANCE.getVersionName());
    }

    public static final Map<String, Object> analyticsPropertiesWithClientContext(Pair<String, ? extends Object>... pairArr) {
        pairArr.getClass();
        LinkedHashMap m14840h = C3248c.m14840h((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        addClientContext(m14840h);
        return m14840h;
    }
}

// ===== FILE: com/wispr/analytics/CustomerIoInteractor$observeUserState$1.java =====
package com.wispr.analytics;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.analytics.CustomerIoInteractor$observeUserState$1", m19201f = "CustomerIoInteractor.kt", m19202l = {138}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class CustomerIoInteractor$observeUserState$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ CustomerIoInteractor this$0;

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m14736d2 = {"Lvu;", "authStatus", "Lcom/wispr/auth/UserMetadata;", "metadata", "Lcom/wispr/payment/repository/PlanState;", "planState", "Lkotlin/Triple;", "<anonymous>", "(Lvu;Lcom/wispr/auth/UserMetadata;Lcom/wispr/payment/repository/PlanState;)Lkotlin/Triple;"}, m14737k = 3, m14738mv = {2, 4, 0})
    @sz0(m19200c = "com.wispr.analytics.CustomerIoInteractor$observeUserState$1$1", m19201f = "CustomerIoInteractor.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.analytics.CustomerIoInteractor$observeUserState$1$1 */
    public static final class C17001 extends SuspendLambda implements v52 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        public C17001(nv0<? super C17001> nv0Var) {
            super(4, nv0Var);
        }

        @Override // p000.v52
        public final Object invoke(InterfaceC3808vu interfaceC3808vu, UserMetadata userMetadata, PlanState planState, nv0<? super Triple<? extends InterfaceC3808vu, UserMetadata, ? extends PlanState>> nv0Var) {
            C17001 c17001 = new C17001(nv0Var);
            c17001.L$0 = interfaceC3808vu;
            c17001.L$1 = userMetadata;
            c17001.L$2 = planState;
            return c17001.invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) this.L$0;
            UserMetadata userMetadata = (UserMetadata) this.L$1;
            PlanState planState = (PlanState) this.L$2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return new Triple(interfaceC3808vu, userMetadata, planState);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerIoInteractor$observeUserState$1(CustomerIoInteractor customerIoInteractor, nv0<? super CustomerIoInteractor$observeUserState$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = customerIoInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new CustomerIoInteractor$observeUserState$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((CustomerIoInteractor$observeUserState$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        AuthenticatorRepository authenticatorRepository2;
        PaymentRepository paymentRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            StateFlow<InterfaceC3808vu> m5132g0 = authenticatorRepository.m5132g0();
            authenticatorRepository2 = this.this$0.authenticatorRepository;
            StateFlow<UserMetadata> m5145t0 = authenticatorRepository2.m5145t0();
            paymentRepository = this.this$0.paymentRepository;
            Flow m15468k = FlowKt.m15468k(FlowKt.m15464g(m5132g0, m5145t0, paymentRepository.getRealPlanStateFlow(), new C17001(null)));
            final CustomerIoInteractor customerIoInteractor = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.analytics.CustomerIoInteractor$observeUserState$1.2
                public final Object emit(Triple<? extends InterfaceC3808vu, UserMetadata, ? extends PlanState> triple, nv0<? super Unit> nv0Var) {
                    InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) triple.f27305d;
                    UserMetadata userMetadata = (UserMetadata) triple.f27306e;
                    PlanState planState = (PlanState) triple.f27307i;
                    if (interfaceC3808vu instanceof InterfaceC3808vu.a) {
                        if (!(planState instanceof PlanState.PlanLoading)) {
                            CustomerIoInteractor.this.identifyUser(userMetadata, planState);
                        }
                    } else if (Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.b.f40694a)) {
                        CustomerIoInteractor.this.clearIdentify();
                    } else if (!Intrinsics.m14858c(interfaceC3808vu, InterfaceC3808vu.c.f40695a)) {
                        ra0.m18540d();
                        return null;
                    }
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Triple<? extends InterfaceC3808vu, UserMetadata, ? extends PlanState>) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15468k.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/analytics/CustomerIoInteractor.java =====
package com.wispr.analytics;

import android.app.Application;
import com.wispr.analytics.customerio.CustomerIoFlushPolicy;
import com.wispr.analytics.customerio.CustomerIoInAppEventListener;
import com.wispr.analytics.customerio.ProcessForegroundState;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.flowapp.service.MainServiceWatchdog;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.shared.SharedBuildConfig;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.customer.messaginginapp.MessagingInAppModuleConfig;
import io.customer.messaginginapp.ModuleMessagingInApp;
import io.customer.messagingpush.ModuleMessagingPushFCM;
import io.customer.sdk.CustomerIO;
import io.customer.sdk.CustomerIOConfigBuilder;
import io.customer.sdk.data.model.Region;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.C3245a;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u001a\u0002\b\u000e¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u001a\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\"¨\u0006!"}, m14736d2 = {"Lcom/wispr/analytics/CustomerIoInteractor;", "", MainServiceWatchdog.SOURCE_APPLICATION, "Landroid/app/Application;", "authenticatorRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "paymentRepository", "Lcom/wispr/payment/repository/PaymentRepository;", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "inAppEventListener", "Lcom/wispr/analytics/customerio/CustomerIoInAppEventListener;", "<init>", "(Landroid/app/Application;Lcom/wispr/auth/AuthenticatorRepository;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/analytics/customerio/CustomerIoInAppEventListener;)V", "Ljavax/inject/Inject;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialize", "", "observeUserState", "identifyUser", "metadata", "Lcom/wispr/auth/UserMetadata;", "planState", "Lcom/wispr/payment/repository/PlanState;", "clearIdentify", "cleanTrait", "", "Companion", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CustomerIoInteractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String PLATFORM = "android";

    @Deprecated
    public static final String TRAIT_EMAIL = "email";

    @Deprecated
    public static final String TRAIT_IS_PRO = "is_pro";

    @Deprecated
    public static final String TRAIT_NAME = "name";

    @Deprecated
    public static final String TRAIT_ONBOARDING_COMPLETE = "onboarding_complete";

    @Deprecated
    public static final String TRAIT_PLAN = "plan";

    @Deprecated
    public static final String TRAIT_PLATFORM = "platform";
    private final Application application;
    private final AuthenticatorRepository authenticatorRepository;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final CoroutineScope coroutineScope;
    private final CustomerIoInAppEventListener inAppEventListener;
    private final PaymentRepository paymentRepository;
    private final SharedPrefsManager sharedPrefsManager;
    private final AtomicBoolean started;

    public CustomerIoInteractor(Application application, AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository, SharedPrefsManager sharedPrefsManager, CustomerIoInAppEventListener customerIoInAppEventListener) {
        application.getClass();
        authenticatorRepository.getClass();
        paymentRepository.getClass();
        sharedPrefsManager.getClass();
        customerIoInAppEventListener.getClass();
        this.application = application;
        this.authenticatorRepository = authenticatorRepository;
        this.paymentRepository = paymentRepository;
        this.sharedPrefsManager = sharedPrefsManager;
        this.inAppEventListener = customerIoInAppEventListener;
        C1699xbf3e7695 c1699xbf3e7695 = new C1699xbf3e7695(CoroutineExceptionHandler.Key.f28577d, this);
        this.coroutineExceptionHandler = c1699xbf3e7695;
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.coroutineScope = CoroutineScopeKt.m15287a(MainDispatcherLoader.f29212a.plus(SupervisorKt.m15376b()).plus(c1699xbf3e7695));
        this.started = new AtomicBoolean(false);
    }

    private final String cleanTrait(String str) {
        if (str == null || StringsKt.m15169N(str) || str.equals(KeepAliveFirstTextInserter.PROBE_NULL)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearIdentify() {
        try {
            CustomerIO.INSTANCE.instance().clearIdentify();
        } catch (Throwable th) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Customer.io clearIdentify failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void identifyUser(UserMetadata metadata, PlanState planState) {
        String str;
        String cleanTrait = cleanTrait(metadata != null ? metadata.getEmail() : null);
        String m5142q0 = cleanTrait == null ? this.authenticatorRepository.m5142q0() : cleanTrait;
        if (m5142q0 != null) {
            str = m5142q0.toLowerCase(Locale.ROOT);
            str.getClass();
        } else {
            str = null;
        }
        if (str == null || StringsKt.m15169N(str)) {
            FlowLoggerKt.loge$default(KotlinExtensionKt.tag(this), "Customer.io identify skipped: no email or user id available", (Throwable) null, 4, (Object) null);
            return;
        }
        MapBuilder mapBuilder = new MapBuilder();
        if (cleanTrait != null) {
            mapBuilder.put(TRAIT_EMAIL, cleanTrait);
        }
        String cleanTrait2 = cleanTrait(metadata != null ? metadata.getFullName() : null);
        if (cleanTrait2 != null) {
            mapBuilder.put("name", cleanTrait2);
        }
        mapBuilder.put("platform", "android");
        mapBuilder.put("onboarding_complete", Boolean.valueOf(this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false)));
        PlanState.PlanLoaded planLoaded = planState instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) planState : null;
        if (planLoaded != null) {
            mapBuilder.put(TRAIT_PLAN, planLoaded.getPlan());
            mapBuilder.put(TRAIT_IS_PRO, Boolean.valueOf(planLoaded.isProOrProTrial()));
        }
        MapBuilder m14824b = mapBuilder.m14824b();
        try {
            CustomerIO.INSTANCE.instance().identify(str, (Map<String, ? extends Object>) m14824b);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Customer.io identify: id=" + str + " traits=" + m14824b.keySet());
        } catch (Throwable th) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Customer.io identify failed", th);
        }
    }

    private final void observeUserState() {
        BuildersKt.m15240d(this.coroutineScope, null, null, new CustomerIoInteractor$observeUserState$1(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initialize() {
        SharedBuildConfig sharedBuildConfig = SharedBuildConfig.INSTANCE;
        String customerIoCdpApiKey = sharedBuildConfig.getCustomerIoCdpApiKey();
        if (StringsKt.m15169N(customerIoCdpApiKey)) {
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Customer.io CDP API key is blank, skipping initialization");
            return;
        }
        int i = 1;
        if (this.started.compareAndSet(false, true)) {
            try {
                CustomerIOConfigBuilder customerIOConfigBuilder = new CustomerIOConfigBuilder(this.application, customerIoCdpApiKey);
                Region.C2513US c2513us = Region.C2513US.INSTANCE;
                CustomerIOConfigBuilder addCustomerIOModule = customerIOConfigBuilder.region(c2513us).flushPolicies(C3245a.m14794c(new CustomerIoFlushPolicy(ProcessForegroundState.INSTANCE.observe(), 0L, 0, null, null, 30, null))).addCustomerIOModule(new ModuleMessagingPushFCM(null, i, 0 == true ? 1 : 0));
                String customerIoSiteId = sharedBuildConfig.getCustomerIoSiteId();
                if (StringsKt.m15169N(customerIoSiteId)) {
                    FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "Customer.io Site ID is blank, skipping in-app messages", (Throwable) null, 4, (Object) null);
                } else {
                    addCustomerIOModule.addCustomerIOModule(new ModuleMessagingInApp(new MessagingInAppModuleConfig.Builder(customerIoSiteId, c2513us).setEventListener(this.inAppEventListener).build()));
                }
                CustomerIO.INSTANCE.initialize(addCustomerIOModule.build());
                observeUserState();
            } catch (Throwable th) {
                FlowLoggerKt.loge(KotlinExtensionKt.tag(this), "Customer.io initialization failed", th);
                this.started.set(false);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/analytics/CustomerIoInteractor$Companion;", "", "<init>", "()V", "PLATFORM", "", "TRAIT_EMAIL", "TRAIT_NAME", "TRAIT_PLATFORM", "TRAIT_ONBOARDING_COMPLETE", "TRAIT_PLAN", "TRAIT_IS_PRO", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/analytics/CustomerIoInteractor_Factory.java =====
package com.wispr.analytics;

import android.app.Application;
import com.wispr.analytics.customerio.CustomerIoInAppEventListener;
import com.wispr.auth.AuthenticatorRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.repository.PaymentRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class CustomerIoInteractor_Factory implements xw4 {
    private final xw4 applicationProvider;
    private final xw4 authenticatorRepositoryProvider;
    private final xw4 inAppEventListenerProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;

    private CustomerIoInteractor_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.applicationProvider = xw4Var;
        this.authenticatorRepositoryProvider = xw4Var2;
        this.paymentRepositoryProvider = xw4Var3;
        this.sharedPrefsManagerProvider = xw4Var4;
        this.inAppEventListenerProvider = xw4Var5;
    }

    public static CustomerIoInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new CustomerIoInteractor_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static CustomerIoInteractor newInstance(Application application, AuthenticatorRepository authenticatorRepository, PaymentRepository paymentRepository, SharedPrefsManager sharedPrefsManager, CustomerIoInAppEventListener customerIoInAppEventListener) {
        return new CustomerIoInteractor(application, authenticatorRepository, paymentRepository, sharedPrefsManager, customerIoInAppEventListener);
    }

    @Override // p000.yw4
    public CustomerIoInteractor get() {
        return newInstance((Application) this.applicationProvider.get(), (AuthenticatorRepository) this.authenticatorRepositoryProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (CustomerIoInAppEventListener) this.inAppEventListenerProvider.get());
    }
}

// ===== FILE: com/wispr/analytics/FeatureFlagReloadThrottle.java =====
package com.wispr.analytics;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.fn1;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/analytics/FeatureFlagReloadThrottle;", "", "minIntervalMs", "", "nowMs", "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "lastAcquiredAt", "Ljava/util/concurrent/atomic/AtomicLong;", "tryAcquire", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FeatureFlagReloadThrottle {
    private final AtomicLong lastAcquiredAt;
    private final long minIntervalMs;
    private final Function0<Long> nowMs;

    public FeatureFlagReloadThrottle(long j, Function0<Long> function0) {
        function0.getClass();
        this.minIntervalMs = j;
        this.nowMs = function0;
        this.lastAcquiredAt = new AtomicLong(0L);
    }

    public final boolean tryAcquire() {
        long j = this.lastAcquiredAt.get();
        long longValue = ((Number) this.nowMs.invoke()).longValue();
        if (j == 0 || longValue - j >= this.minIntervalMs) {
            return this.lastAcquiredAt.compareAndSet(j, longValue);
        }
        return false;
    }

    public /* synthetic */ FeatureFlagReloadThrottle(long j, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? new fn1(5) : function0);
    }
}

// ===== FILE: com/wispr/analytics/FeatureFlagStateHolder.java =====
package com.wispr.analytics;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C3889y;
import p000.ep4;
import p000.gp4;
import p000.in1;
import p000.io0;
import p000.o60;
import p000.qa4;
import p000.ts1;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\tJ\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001c2\u0006\u0010\u001d\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r8\u0000@\u0000X\u0081\u000er\u0002\b\u0013¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R6\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00158\u0000@\u0000X\u0081\u000er\u0002\b\u0013¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aÊ\u0001\u0002\b$¨\u0006#"}, m14736d2 = {"Lcom/wispr/analytics/FeatureFlagStateHolder;", "", "<init>", "()V", "Ljavax/inject/Inject;", "flows", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "defaults", "variantFlows", "flagReader", "Lkotlin/Function2;", "getFlagReader$Flow_App_shared$annotations", "getFlagReader$Flow_App_shared", "()Lkotlin/jvm/functions/Function2;", "setFlagReader$Flow_App_shared", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/annotation/VisibleForTesting;", "variantReader", "Lkotlin/Function1;", "getVariantReader$Flow_App_shared$annotations", "getVariantReader$Flow_App_shared", "()Lkotlin/jvm/functions/Function1;", "setVariantReader$Flow_App_shared", "(Lkotlin/jvm/functions/Function1;)V", "flagFlow", "Lkotlinx/coroutines/flow/StateFlow;", SubscriberAttributeKt.JSON_NAME_KEY, "default", "variantFlow", "onFlagsChanged", "", "resetToDefaults", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FeatureFlagStateHolder {
    private final ConcurrentHashMap<String, MutableStateFlow<Boolean>> flows = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Boolean> defaults = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, MutableStateFlow<String>> variantFlows = new ConcurrentHashMap<>();
    private Function2<? super String, ? super Boolean, Boolean> flagReader = new io0(15);
    private Function1<? super String, String> variantReader = new in1(2);

    public static /* synthetic */ StateFlow flagFlow$default(FeatureFlagStateHolder featureFlagStateHolder, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return featureFlagStateHolder.flagFlow(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow flagFlow$lambda$0(FeatureFlagStateHolder featureFlagStateHolder, String str, boolean z, String str2) {
        str2.getClass();
        return StateFlowKt.m15518a(featureFlagStateHolder.flagReader.invoke(str, Boolean.valueOf(z)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow flagFlow$lambda$1(Function1 function1, Object obj) {
        return (MutableStateFlow) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flagReader$lambda$0(String str, boolean z) {
        str.getClass();
        return gp4.f19614d0.mo10209j(str, z, null);
    }

    public static /* synthetic */ void getFlagReader$Flow_App_shared$annotations() {
    }

    public static /* synthetic */ void getVariantReader$Flow_App_shared$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow variantFlow$lambda$0(FeatureFlagStateHolder featureFlagStateHolder, String str, String str2) {
        str2.getClass();
        return StateFlowKt.m15518a(featureFlagStateHolder.variantReader.invoke(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableStateFlow variantFlow$lambda$1(Function1 function1, Object obj) {
        return (MutableStateFlow) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String variantReader$lambda$0(String str) {
        str.getClass();
        ep4 ep4Var = gp4.f19614d0;
        Object m18180k = qa4.m18180k(str);
        if (m18180k instanceof String) {
            return (String) m18180k;
        }
        return null;
    }

    public final StateFlow<Boolean> flagFlow(String key, boolean r5) {
        key.getClass();
        Boolean putIfAbsent = this.defaults.putIfAbsent(key, Boolean.valueOf(r5));
        if (putIfAbsent != null) {
            r5 = putIfAbsent.booleanValue();
        }
        ConcurrentHashMap<String, MutableStateFlow<Boolean>> concurrentHashMap = this.flows;
        ts1 ts1Var = new ts1(0);
        ts1Var.f38838i = this;
        ts1Var.f38839v = key;
        ts1Var.f38837e = r5;
        VarHandle.storeStoreFence();
        o60 o60Var = new o60(2);
        o60Var.f33044b = ts1Var;
        VarHandle.storeStoreFence();
        MutableStateFlow<Boolean> computeIfAbsent = concurrentHashMap.computeIfAbsent(key, o60Var);
        computeIfAbsent.getClass();
        return FlowKt.m15459b(computeIfAbsent);
    }

    public final Function2<String, Boolean, Boolean> getFlagReader$Flow_App_shared() {
        return this.flagReader;
    }

    public final Function1<String, String> getVariantReader$Flow_App_shared() {
        return this.variantReader;
    }

    public final void onFlagsChanged() {
        for (Map.Entry<String, MutableStateFlow<Boolean>> entry : this.flows.entrySet()) {
            String key = entry.getKey();
            MutableStateFlow<Boolean> value = entry.getValue();
            Function2<? super String, ? super Boolean, Boolean> function2 = this.flagReader;
            Boolean bool = this.defaults.get(key);
            value.setValue(function2.invoke(key, Boolean.valueOf(bool != null ? bool.booleanValue() : false)));
        }
        for (Map.Entry<String, MutableStateFlow<String>> entry2 : this.variantFlows.entrySet()) {
            entry2.getValue().setValue(this.variantReader.invoke(entry2.getKey()));
        }
    }

    public final void resetToDefaults() {
        for (Map.Entry<String, MutableStateFlow<Boolean>> entry : this.flows.entrySet()) {
            String key = entry.getKey();
            MutableStateFlow<Boolean> value = entry.getValue();
            Boolean bool = this.defaults.get(key);
            value.setValue(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
        }
        Iterator<Map.Entry<String, MutableStateFlow<String>>> it = this.variantFlows.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setValue(null);
        }
    }

    public final void setFlagReader$Flow_App_shared(Function2<? super String, ? super Boolean, Boolean> function2) {
        function2.getClass();
        this.flagReader = function2;
    }

    public final void setVariantReader$Flow_App_shared(Function1<? super String, String> function1) {
        function1.getClass();
        this.variantReader = function1;
    }

    public final StateFlow<String> variantFlow(String key) {
        key.getClass();
        ConcurrentHashMap<String, MutableStateFlow<String>> concurrentHashMap = this.variantFlows;
        C3889y c3889y = new C3889y(20);
        c3889y.f42851e = this;
        c3889y.f42852i = key;
        VarHandle.storeStoreFence();
        o60 o60Var = new o60(1);
        o60Var.f33044b = c3889y;
        VarHandle.storeStoreFence();
        MutableStateFlow<String> computeIfAbsent = concurrentHashMap.computeIfAbsent(key, o60Var);
        computeIfAbsent.getClass();
        return FlowKt.m15459b(computeIfAbsent);
    }
}

// ===== FILE: com/wispr/analytics/FeatureFlagStateHolder_Factory.java =====
package com.wispr.analytics;

import p000.xw4;

/* loaded from: classes2.dex */
public final class FeatureFlagStateHolder_Factory implements xw4 {

    public static final class InstanceHolder {
        static final FeatureFlagStateHolder_Factory INSTANCE = new FeatureFlagStateHolder_Factory();

        private InstanceHolder() {
        }
    }

    public static FeatureFlagStateHolder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FeatureFlagStateHolder newInstance() {
        return new FeatureFlagStateHolder();
    }

    @Override // p000.yw4
    public FeatureFlagStateHolder get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/analytics/FeatureFlagsState.java =====
package com.wispr.analytics;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000eJ\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u001b\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/analytics/FeatureFlagsState;", "", "<init>", "()V", "loads", "Ljava/util/concurrent/atomic/AtomicInteger;", "_loadSignal", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "loadSignal", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadSignal", "()Lkotlinx/coroutines/flow/StateFlow;", "loadedDistinctId", "", "resetMark", "loadCount", "getLoadCount", "()I", "isLoaded", "", "()Z", "isFresh", "currentDistinctId", "markLoaded", "", "distinctId", "reset", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FeatureFlagsState {
    private static final MutableStateFlow<Integer> _loadSignal;
    private static final StateFlow<Integer> loadSignal;
    private static volatile String loadedDistinctId;
    private static volatile int resetMark;
    public static final FeatureFlagsState INSTANCE = new FeatureFlagsState();
    private static final AtomicInteger loads = new AtomicInteger(0);

    static {
        MutableStateFlow<Integer> m15518a = StateFlowKt.m15518a(0);
        _loadSignal = m15518a;
        loadSignal = FlowKt.m15459b(m15518a);
    }

    private FeatureFlagsState() {
    }

    public final int getLoadCount() {
        return loads.get();
    }

    public final StateFlow<Integer> getLoadSignal() {
        return loadSignal;
    }

    public final boolean isFresh(String currentDistinctId) {
        currentDistinctId.getClass();
        return isLoaded() && Intrinsics.m14858c(loadedDistinctId, currentDistinctId);
    }

    public final boolean isLoaded() {
        return loads.get() > resetMark;
    }

    public final void markLoaded(String distinctId) {
        loadedDistinctId = distinctId;
        _loadSignal.setValue(Integer.valueOf(loads.incrementAndGet()));
    }

    public final void reset() {
        resetMark = loads.get();
    }
}

// ===== FILE: com/wispr/analytics/FirstExternalDictationActivationGate.java =====
package com.wispr.analytics;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/analytics/FirstExternalDictationActivationGate;", "", "prefs", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;)V", "shouldFire", "", "insertedText", "", "seedFromLegacyDeviceFlag", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FirstExternalDictationActivationGate {
    private final SharedPrefsManager prefs;

    public FirstExternalDictationActivationGate(SharedPrefsManager sharedPrefsManager) {
        sharedPrefsManager.getClass();
        this.prefs = sharedPrefsManager;
    }

    private final void seedFromLegacyDeviceFlag() {
        if (SharedPrefsManager.getBoolean$default(this.prefs, PreferenceKeys.KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_MIGRATED, false, 2, null)) {
            return;
        }
        if (SharedPrefsManager.getBoolean$default(this.prefs, PreferenceKeys.KEY_DID_FINISH_FIRST_DICTATION, false, 2, null)) {
            SharedPrefsManager.putBoolean$default(this.prefs, PreferenceKeys.KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT, true, false, 4, null);
        }
        SharedPrefsManager.putBoolean$default(this.prefs, PreferenceKeys.KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_MIGRATED, true, false, 4, null);
    }

    public final boolean shouldFire(String insertedText) {
        insertedText.getClass();
        if (StringsKt.m15169N(insertedText) || !SharedPrefsManager.getBoolean$default(this.prefs, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false, 2, null)) {
            return false;
        }
        seedFromLegacyDeviceFlag();
        if (SharedPrefsManager.getBoolean$default(this.prefs, PreferenceKeys.KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT, false, 2, null)) {
            return false;
        }
        SharedPrefsManager.putBoolean$default(this.prefs, PreferenceKeys.KEY_FIRST_EXTERNAL_DICTATION_ACTIVATION_SENT, true, false, 4, null);
        return true;
    }
}

// ===== FILE: com/wispr/analytics/FlagTargetingProperties.java =====
package com.wispr.analytics;

import android.os.Build;
import com.wispr.shared.SharedBuildConfig;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/analytics/FlagTargetingProperties;", "", "<init>", "()V", "VERSION_KEY", "", "MANUFACTURER_NORMALIZED_KEY", "deviceScoped", "", "versionName", "manufacturer", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FlagTargetingProperties {
    public static final FlagTargetingProperties INSTANCE = new FlagTargetingProperties();
    public static final String MANUFACTURER_NORMALIZED_KEY = "device_manufacturer_normalized";
    public static final String VERSION_KEY = "latest_android_app_version";

    private FlagTargetingProperties() {
    }

    public static /* synthetic */ Map deviceScoped$default(FlagTargetingProperties flagTargetingProperties, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = SharedBuildConfig.INSTANCE.getVersionName();
        }
        if ((i & 2) != 0) {
            str2 = Build.MANUFACTURER;
            str2.getClass();
        }
        return flagTargetingProperties.deviceScoped(str, str2);
    }

    public final Map<String, Object> deviceScoped(String versionName, String manufacturer) {
        versionName.getClass();
        manufacturer.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        if (!StringsKt.m15169N(versionName)) {
            mapBuilder.put(VERSION_KEY, versionName);
        }
        if (!StringsKt.m15169N(manufacturer)) {
            String lowerCase = manufacturer.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            mapBuilder.put(MANUFACTURER_NORMALIZED_KEY, lowerCase);
        }
        return mapBuilder.m14824b();
    }
}

// ===== FILE: com/wispr/analytics/FlagsLoadedCallback.java =====
package com.wispr.analytics;

import kotlin.Metadata;
import p000.pq4;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/analytics/FlagsLoadedCallback;", "", "<init>", "()V", "Lpq4;", "current", "Lpq4;", "getCurrent", "()Lpq4;", "setCurrent", "(Lpq4;)V", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FlagsLoadedCallback {
    public static final FlagsLoadedCallback INSTANCE = new FlagsLoadedCallback();
    private static volatile pq4 current;

    private FlagsLoadedCallback() {
    }

    public final pq4 getCurrent() {
        return current;
    }

    public final void setCurrent(pq4 pq4Var) {
        current = pq4Var;
    }
}

// ===== FILE: com/wispr/analytics/GhostTelemetryFlagKt.java =====
package com.wispr.analytics;

import com.wispr.shared.analytics.RemoteConfigKeys;
import kotlin.Metadata;
import p000.gp4;
import p000.qa4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"ghostSentryTelemetryEnabled", "", "()Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostTelemetryFlagKt {
    public static final Boolean ghostSentryTelemetryEnabled() {
        if (FeatureFlagsState.INSTANCE.isLoaded()) {
            return Boolean.valueOf(qa4.m18184o(gp4.f19614d0, RemoteConfigKeys.AndroidGhostSentryTelemetry.getKey(), true, 4));
        }
        return null;
    }
}

// ===== FILE: com/wispr/analytics/ImeReacquireArms.java =====
package com.wispr.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/analytics/ImeReacquireArms;", "", "systemSurfaces", "", "inCallUi", "<init>", "(ZZ)V", "getSystemSurfaces", "()Z", "getInCallUi", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImeReacquireArms {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ImeReacquireArms OFF = new ImeReacquireArms(false, false);
    private final boolean inCallUi;
    private final boolean systemSurfaces;

    public ImeReacquireArms(boolean z, boolean z2) {
        this.systemSurfaces = z;
        this.inCallUi = z2;
    }

    public static /* synthetic */ ImeReacquireArms copy$default(ImeReacquireArms imeReacquireArms, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = imeReacquireArms.systemSurfaces;
        }
        if ((i & 2) != 0) {
            z2 = imeReacquireArms.inCallUi;
        }
        return imeReacquireArms.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSystemSurfaces() {
        return this.systemSurfaces;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getInCallUi() {
        return this.inCallUi;
    }

    public final ImeReacquireArms copy(boolean systemSurfaces, boolean inCallUi) {
        return new ImeReacquireArms(systemSurfaces, inCallUi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImeReacquireArms)) {
            return false;
        }
        ImeReacquireArms imeReacquireArms = (ImeReacquireArms) other;
        return this.systemSurfaces == imeReacquireArms.systemSurfaces && this.inCallUi == imeReacquireArms.inCallUi;
    }

    public final boolean getInCallUi() {
        return this.inCallUi;
    }

    public final boolean getSystemSurfaces() {
        return this.systemSurfaces;
    }

    public int hashCode() {
        return Boolean.hashCode(this.inCallUi) + (Boolean.hashCode(this.systemSurfaces) * 31);
    }

    public String toString() {
        return "ImeReacquireArms(systemSurfaces=" + this.systemSurfaces + ", inCallUi=" + this.inCallUi + ")";
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/analytics/ImeReacquireArms$Companion;", "", "<init>", "()V", "OFF", "Lcom/wispr/analytics/ImeReacquireArms;", "getOFF", "()Lcom/wispr/analytics/ImeReacquireArms;", "fromVariant", "variant", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImeReacquireArms fromVariant(String variant) {
            return Intrinsics.m14858c(variant, AnalyticsInteractorKt.IME_REACQUIRE_VARIANT_TEST_ALL) ? new ImeReacquireArms(true, true) : Intrinsics.m14858c(variant, AnalyticsInteractorKt.IME_REACQUIRE_VARIANT_TEST_EXCLUDE_IN_CALL) ? new ImeReacquireArms(true, false) : getOFF();
        }

        public final ImeReacquireArms getOFF() {
            return ImeReacquireArms.OFF;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/analytics/LoginCompleteDecision.java =====
package com.wispr.analytics;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/analytics/LoginCompleteDecision;", "", "<init>", "()V", "resolveIsFirstLogin", "", "propertyEnabled", "stampAlreadyPresent", "onboardingAlreadyCompleted", "(ZLjava/lang/Boolean;Z)Ljava/lang/Boolean;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class LoginCompleteDecision {
    public static final LoginCompleteDecision INSTANCE = new LoginCompleteDecision();

    private LoginCompleteDecision() {
    }

    public final Boolean resolveIsFirstLogin(boolean propertyEnabled, Boolean stampAlreadyPresent, boolean onboardingAlreadyCompleted) {
        if (!propertyEnabled || stampAlreadyPresent == null) {
            return null;
        }
        return stampAlreadyPresent.booleanValue() ? Boolean.FALSE : Boolean.valueOf(!onboardingAlreadyCompleted);
    }
}

// ===== FILE: com/wispr/analytics/MultiArmFlagReader.java =====
package com.wispr.analytics;

import com.wispr.flowapp.activity.PipAccessibilityDelayGate;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.qw3;
import p000.rw3;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/analytics/MultiArmFlagReader;", "", "flagKey", "", "allowedVariants", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "offVariant", "readVariant", "Lkotlin/Function0;", "readPayload", "captureExposure", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Lcom/wispr/analytics/AnalyticsInteractor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "exposureEmitted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalidate", "peek", "Lcom/wispr/analytics/MultiArmFlagReader$Resolved;", "resolve", "classify", "off", "Resolved", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MultiArmFlagReader {
    public static final String OFF = "off";
    private final Set<String> allowedVariants;
    private final AnalyticsInteractor analyticsInteractor;
    private final Function1<String, Unit> captureExposure;
    private final AtomicBoolean exposureEmitted;
    private final String flagKey;
    private final String offVariant;
    private final Function0<Object> readPayload;
    private final Function0<String> readVariant;

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/analytics/MultiArmFlagReader$Resolved;", "", "variant", "", PipAccessibilityDelayGate.DELAY_SOURCE_PAYLOAD, "fromServer", "", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Z)V", "getVariant", "()Ljava/lang/String;", "getPayload", "()Ljava/lang/Object;", "getFromServer", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Resolved {
        private final boolean fromServer;
        private final Object payload;
        private final String variant;

        public Resolved(String str, Object obj, boolean z) {
            str.getClass();
            this.variant = str;
            this.payload = obj;
            this.fromServer = z;
        }

        public static /* synthetic */ Resolved copy$default(Resolved resolved, String str, Object obj, boolean z, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = resolved.variant;
            }
            if ((i & 2) != 0) {
                obj = resolved.payload;
            }
            if ((i & 4) != 0) {
                z = resolved.fromServer;
            }
            return resolved.copy(str, obj, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getVariant() {
            return this.variant;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getPayload() {
            return this.payload;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getFromServer() {
            return this.fromServer;
        }

        public final Resolved copy(String variant, Object payload, boolean fromServer) {
            variant.getClass();
            return new Resolved(variant, payload, fromServer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) other;
            return Intrinsics.m14858c(this.variant, resolved.variant) && Intrinsics.m14858c(this.payload, resolved.payload) && this.fromServer == resolved.fromServer;
        }

        public final boolean getFromServer() {
            return this.fromServer;
        }

        public final Object getPayload() {
            return this.payload;
        }

        public final String getVariant() {
            return this.variant;
        }

        public int hashCode() {
            int hashCode = this.variant.hashCode() * 31;
            Object obj = this.payload;
            return Boolean.hashCode(this.fromServer) + ((hashCode + (obj == null ? 0 : obj.hashCode())) * 31);
        }

        public String toString() {
            String str = this.variant;
            Object obj = this.payload;
            boolean z = this.fromServer;
            StringBuilder sb = new StringBuilder("Resolved(variant=");
            sb.append(str);
            sb.append(", payload=");
            sb.append(obj);
            sb.append(", fromServer=");
            return AbstractC2387g.m11489k(sb, z, ")");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MultiArmFlagReader(String str, Set set, AnalyticsInteractor analyticsInteractor, String str2, Function0 function0, Function0 function02, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, analyticsInteractor, r4, r5, r6, r15);
        String str3 = (i & 8) != 0 ? "off" : str2;
        int i2 = 0;
        Function0 function03 = function0;
        if ((i & 16) != 0) {
            qw3 qw3Var = new qw3(i2);
            qw3Var.f35871e = analyticsInteractor;
            qw3Var.f35872i = str;
            VarHandle.storeStoreFence();
            function03 = qw3Var;
        }
        Function0 function04 = function03;
        Function0 function05 = function02;
        if ((i & 32) != 0) {
            qw3 qw3Var2 = new qw3(1);
            qw3Var2.f35871e = analyticsInteractor;
            qw3Var2.f35872i = str;
            VarHandle.storeStoreFence();
            function05 = qw3Var2;
        }
        Function0 function06 = function05;
        Function1 function12 = function1;
        if ((i & 64) != 0) {
            rw3 rw3Var = new rw3(i2);
            rw3Var.f36945e = analyticsInteractor;
            rw3Var.f36946i = str;
            VarHandle.storeStoreFence();
            function12 = rw3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(AnalyticsInteractor analyticsInteractor, String str, String str2) {
        str2.getClass();
        analyticsInteractor.captureFeatureFlagExposure(str, str2);
        return Unit.f27308a;
    }

    private final Resolved classify() {
        String str;
        if (FeatureFlagsState.INSTANCE.isFresh(this.analyticsInteractor.distinctId()) && (str = (String) this.readVariant.invoke()) != null) {
            if (this.allowedVariants.contains(str)) {
                return new Resolved(str, this.readPayload.invoke(), true);
            }
            String tag = KotlinExtensionKt.tag(this);
            String str2 = this.flagKey;
            String str3 = this.offVariant;
            StringBuilder m11491m = AbstractC2387g.m11491m("Unrecognised arm '", str, "' for '", str2, "' — treating as ");
            m11491m.append(str3);
            FlowLoggerKt.logw$default(tag, m11491m.toString(), (Throwable) null, 4, (Object) null);
            return off();
        }
        return off();
    }

    private final Resolved off() {
        return new Resolved(this.offVariant, null, false);
    }

    public final void invalidate() {
        this.exposureEmitted.set(false);
    }

    public final Resolved peek() {
        return classify();
    }

    public final Resolved resolve() {
        Resolved classify = classify();
        if (classify.getFromServer() && this.exposureEmitted.compareAndSet(false, true)) {
            this.captureExposure.invoke(classify.getVariant());
        }
        return classify;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiArmFlagReader(String str, Set<String> set, AnalyticsInteractor analyticsInteractor, String str2, Function0<String> function0, Function0<? extends Object> function02, Function1<? super String, Unit> function1) {
        str.getClass();
        set.getClass();
        analyticsInteractor.getClass();
        str2.getClass();
        function0.getClass();
        function02.getClass();
        function1.getClass();
        this.flagKey = str;
        this.allowedVariants = set;
        this.analyticsInteractor = analyticsInteractor;
        this.offVariant = str2;
        this.readVariant = function0;
        this.readPayload = function02;
        this.captureExposure = function1;
        this.exposureEmitted = new AtomicBoolean(false);
    }
}

// ===== FILE: com/wispr/analytics/MultivariateArm.java =====
package com.wispr.analytics;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, m14736d2 = {"Lcom/wispr/analytics/MultivariateArm;", "", "<init>", "(Ljava/lang/String;I)V", "Test", "Control", "Unresolved", "isTest", "", "()Z", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MultivariateArm {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ MultivariateArm[] $VALUES;
    public static final MultivariateArm Test = new MultivariateArm("Test", 0);
    public static final MultivariateArm Control = new MultivariateArm("Control", 1);
    public static final MultivariateArm Unresolved = new MultivariateArm("Unresolved", 2);

    private static final /* synthetic */ MultivariateArm[] $values() {
        return new MultivariateArm[]{Test, Control, Unresolved};
    }

    static {
        MultivariateArm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private MultivariateArm(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static MultivariateArm valueOf(String str) {
        return (MultivariateArm) Enum.valueOf(MultivariateArm.class, str);
    }

    public static MultivariateArm[] values() {
        return (MultivariateArm[]) $VALUES.clone();
    }

    public final boolean isTest() {
        return this == Test;
    }
}

// ===== FILE: com/wispr/analytics/MultivariateArmResolver.java =====
package com.wispr.analytics;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.qw3;
import p000.ra0;
import p000.rw3;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u000f\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011J\b\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/analytics/MultivariateArmResolver;", "", "flagKey", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "readVariant", "Lkotlin/Function0;", "captureExposure", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Lcom/wispr/analytics/AnalyticsInteractor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "exposureEmitted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalidate", "peek", "Lcom/wispr/analytics/MultivariateArm;", "resolve", "expose", AuthSignalTelemetry.C1705a.ARM, "isFresh", "", "classify", "Lkotlin/Pair;", "raw", "Companion", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MultivariateArmResolver {
    public static final String VARIANT_CONTROL = "control";
    public static final String VARIANT_TEST = "test";
    private final AnalyticsInteractor analyticsInteractor;
    private final Function1<String, Unit> captureExposure;
    private final AtomicBoolean exposureEmitted;
    private final String flagKey;
    private final Function0<String> readVariant;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MultivariateArm.values().length];
            try {
                iArr[MultivariateArm.Test.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MultivariateArm.Control.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MultivariateArm.Unresolved.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MultivariateArmResolver(String str, AnalyticsInteractor analyticsInteractor, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, analyticsInteractor, r3, r4);
        Function0 function02 = function0;
        if ((i & 4) != 0) {
            qw3 qw3Var = new qw3(2);
            qw3Var.f35871e = analyticsInteractor;
            qw3Var.f35872i = str;
            VarHandle.storeStoreFence();
            function02 = qw3Var;
        }
        Function1 function12 = function1;
        if ((i & 8) != 0) {
            rw3 rw3Var = new rw3(1);
            rw3Var.f36945e = analyticsInteractor;
            rw3Var.f36946i = str;
            VarHandle.storeStoreFence();
            function12 = rw3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(AnalyticsInteractor analyticsInteractor, String str, String str2) {
        str2.getClass();
        analyticsInteractor.captureFeatureFlagExposure(str, str2);
        return Unit.f27308a;
    }

    private final Pair<MultivariateArm, String> classify(String raw) {
        if (Intrinsics.m14858c(raw, "test")) {
            return new Pair<>(MultivariateArm.Test, raw);
        }
        if (Intrinsics.m14858c(raw, "control")) {
            return new Pair<>(MultivariateArm.Control, raw);
        }
        if (raw == null) {
            return new Pair<>(MultivariateArm.Unresolved, null);
        }
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9161k("Unrecognised arm '", raw, "' for '", this.flagKey, "' — treating as unresolved"), (Throwable) null, 4, (Object) null);
        return new Pair<>(MultivariateArm.Unresolved, raw);
    }

    private final boolean isFresh() {
        return FeatureFlagsState.INSTANCE.isFresh(this.analyticsInteractor.distinctId());
    }

    public final void expose(MultivariateArm arm) {
        String str;
        arm.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[arm.ordinal()];
        if (i == 1) {
            str = "test";
        } else {
            if (i != 2) {
                if (i == 3) {
                    return;
                }
                ra0.m18540d();
                return;
            }
            str = "control";
        }
        if (this.exposureEmitted.compareAndSet(false, true)) {
            this.captureExposure.invoke(str);
        }
    }

    public final void invalidate() {
        this.exposureEmitted.set(false);
    }

    public final MultivariateArm peek() {
        return !isFresh() ? MultivariateArm.Unresolved : (MultivariateArm) classify((String) this.readVariant.invoke()).f27293d;
    }

    public final MultivariateArm resolve() {
        if (!isFresh()) {
            return MultivariateArm.Unresolved;
        }
        Pair<MultivariateArm, String> classify = classify((String) this.readVariant.invoke());
        MultivariateArm multivariateArm = (MultivariateArm) classify.f27293d;
        String str = (String) classify.f27294e;
        if (str != null && multivariateArm != MultivariateArm.Unresolved && this.exposureEmitted.compareAndSet(false, true)) {
            this.captureExposure.invoke(str);
        }
        return multivariateArm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultivariateArmResolver(String str, AnalyticsInteractor analyticsInteractor, Function0<String> function0, Function1<? super String, Unit> function1) {
        str.getClass();
        analyticsInteractor.getClass();
        function0.getClass();
        function1.getClass();
        this.flagKey = str;
        this.analyticsInteractor = analyticsInteractor;
        this.readVariant = function0;
        this.captureExposure = function1;
        this.exposureEmitted = new AtomicBoolean(false);
    }
}

// ===== FILE: com/wispr/analytics/MultivariateArmResolverKt.java =====
package com.wispr.analytics;

import com.wispr.data.privacy.AudioSharingTelemetry;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14736d2 = {"armTag", "", "Lcom/wispr/analytics/MultivariateArm;", "getArmTag", "(Lcom/wispr/analytics/MultivariateArm;)Ljava/lang/String;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MultivariateArmResolverKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MultivariateArm.values().length];
            try {
                iArr[MultivariateArm.Test.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MultivariateArm.Control.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MultivariateArm.Unresolved.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getArmTag(MultivariateArm multivariateArm) {
        multivariateArm.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[multivariateArm.ordinal()];
        if (i == 1) {
            return "test";
        }
        if (i == 2) {
            return "control";
        }
        if (i == 3) {
            return AudioSharingTelemetry.Arm.UNRESOLVED;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/analytics/PersonalizationStylesEvents.java =====
package com.wispr.analytics;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.ra0;
import p000.um3;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\u0015\u001a\u00020\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\n\u001a\u00020\u000bJ$\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/analytics/PersonalizationStylesEvents;", "", "<init>", "()V", "STAGE_INTRO", "", "stageOrdinalForStep", "stepIndex", "start", "Lcom/wispr/shared/analytics/AnalyticsEvent;", "isOnboarding", "", "styleSet", "category", "Lcom/wispr/data/styles/StyleCategory;", DashboardContractKt.TAB_STYLE, "Lcom/wispr/data/styles/WritingStyle;", "stageComplete", "onboardingStyles", "skipped", "stage", "completed", "styles", "", "resolve", "", "styleProperties", "onboardingProperties", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PersonalizationStylesEvents {
    public static final PersonalizationStylesEvents INSTANCE = new PersonalizationStylesEvents();
    public static final int STAGE_INTRO = 0;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StyleCategory.values().length];
            try {
                iArr[StyleCategory.PERSONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleCategory.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleCategory.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StyleCategory.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PersonalizationStylesEvents() {
    }

    private final Map<String, Object> onboardingProperties(boolean isOnboarding) {
        return um3.m19856b(new Pair(AnalyticsEvent.Property.IS_ONBOARDING.getKey(), Boolean.valueOf(isOnboarding)));
    }

    private final String resolve(Map<StyleCategory, ? extends WritingStyle> styles, StyleCategory category) {
        WritingStyle writingStyle = styles.get(category);
        if (writingStyle == null) {
            writingStyle = category.getDefaultStyle();
        }
        return writingStyle.getValue();
    }

    private final Map<String, Object> styleProperties(WritingStyle style, boolean isOnboarding) {
        return C3248c.m14843k(new Pair(AnalyticsEvent.Property.STYLE.getKey(), style.getValue()), onboardingProperties(isOnboarding));
    }

    public final AnalyticsEvent completed(Map<StyleCategory, ? extends WritingStyle> styles, boolean isOnboarding) {
        styles.getClass();
        return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingCompleted(C3248c.m14842j(onboardingProperties(isOnboarding), C3248c.m14838f(new Pair(AnalyticsEvent.Property.PERSONAL_STYLE.getKey(), resolve(styles, StyleCategory.PERSONAL)), new Pair(AnalyticsEvent.Property.WORK_STYLE.getKey(), resolve(styles, StyleCategory.WORK)), new Pair(AnalyticsEvent.Property.EMAIL_STYLE.getKey(), resolve(styles, StyleCategory.EMAIL)), new Pair(AnalyticsEvent.Property.OTHER_STYLE.getKey(), resolve(styles, StyleCategory.OTHER)))));
    }

    public final AnalyticsEvent onboardingStyles(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        Map<String, Object> styleProperties = styleProperties(style, true);
        int i = WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
        if (i == 1) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingStylesPersonalMessages(styleProperties);
        }
        if (i == 2) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingStylesWorkMessages(styleProperties);
        }
        if (i == 3) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingStylesEmail(styleProperties);
        }
        if (i == 4) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingStylesOther(styleProperties);
        }
        ra0.m18540d();
        return null;
    }

    public final AnalyticsEvent skipped(int stage, boolean isOnboarding) {
        return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingSkipped(C3248c.m14843k(new Pair(AnalyticsEvent.Property.STAGE.getKey(), Integer.valueOf(stage)), onboardingProperties(isOnboarding)));
    }

    public final AnalyticsEvent stageComplete(StyleCategory category, WritingStyle style, boolean isOnboarding) {
        category.getClass();
        style.getClass();
        Map<String, Object> styleProperties = styleProperties(style, isOnboarding);
        int i = WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
        if (i == 1) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingPersonalComplete(styleProperties);
        }
        if (i == 2) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingWorkComplete(styleProperties);
        }
        if (i == 3) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingEmailComplete(styleProperties);
        }
        if (i == 4) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingOtherComplete(styleProperties);
        }
        ra0.m18540d();
        return null;
    }

    public final int stageOrdinalForStep(int stepIndex) {
        return stepIndex + 1;
    }

    public final AnalyticsEvent start(boolean isOnboarding) {
        return new AnalyticsEvent.PersonalizationStylesEvent.OnboardingStartComplete(onboardingProperties(isOnboarding));
    }

    public final AnalyticsEvent styleSet(StyleCategory category, WritingStyle style, boolean isOnboarding) {
        category.getClass();
        style.getClass();
        Map<String, Object> styleProperties = styleProperties(style, isOnboarding);
        int i = WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
        if (i == 1) {
            return new AnalyticsEvent.PersonalizationStylesEvent.PersonalStyleSet(styleProperties);
        }
        if (i == 2) {
            return new AnalyticsEvent.PersonalizationStylesEvent.WorkStyleSet(styleProperties);
        }
        if (i == 3) {
            return new AnalyticsEvent.PersonalizationStylesEvent.EmailStyleSet(styleProperties);
        }
        if (i == 4) {
            return new AnalyticsEvent.PersonalizationStylesEvent.OtherStyleSet(styleProperties);
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/analytics/PersonalizationStylesTelemetry.java =====
package com.wispr.analytics;

import com.wispr.data.styles.StyleCategory;
import com.wispr.data.styles.WritingStyle;
import com.wispr.p010ui.dashboard.DashboardContractKt;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0018H\u0002J\u001a\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130\u001dJ\u0016\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u001f\u001a\u00020\tH\u0002J\n\u0010 \u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b#¨\u0006\""}, m14736d2 = {"Lcom/wispr/analytics/PersonalizationStylesTelemetry;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "run", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/analytics/PersonalizationStylesTelemetry$FlowRun;", "onFlowEntered", "", "isOnboarding", "", "trackFlowStarted", "trackStyleSelected", "category", "Lcom/wispr/data/styles/StyleCategory;", DashboardContractKt.TAB_STYLE, "Lcom/wispr/data/styles/WritingStyle;", "trackStageCompleted", "trackFlowSkippedAtIntro", "trackFlowSkippedAtStep", "stepIndex", "", "trackFlowSkipped", "stage", "trackFlowCompleted", "styles", "", "trackStyleSavedFromStylesTab", "currentRun", "terminalRun", "FlowRun", "Flow App:shared", "Ljavax/inject/Singleton;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PersonalizationStylesTelemetry {
    private final AnalyticsInteractor analyticsInteractor;
    private final AtomicReference<FlowRun> run;

    public PersonalizationStylesTelemetry(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.run = new AtomicReference<>(null);
    }

    private final FlowRun currentRun() {
        FlowRun flowRun;
        do {
            FlowRun flowRun2 = this.run.get();
            if (flowRun2 != null) {
                return flowRun2;
            }
            boolean z = false;
            flowRun = new FlowRun(z, z, 3, null);
        } while (!this.run.compareAndSet(null, flowRun));
        return flowRun;
    }

    private final FlowRun terminalRun() {
        FlowRun currentRun;
        do {
            currentRun = currentRun();
            if (currentRun.getTerminated()) {
                return null;
            }
        } while (!this.run.compareAndSet(currentRun, FlowRun.copy$default(currentRun, false, true, 1, null)));
        return currentRun;
    }

    private final void trackFlowSkipped(int stage) {
        FlowRun terminalRun = terminalRun();
        if (terminalRun == null) {
            return;
        }
        AnalyticsInteractor.capture$default(this.analyticsInteractor, PersonalizationStylesEvents.INSTANCE.skipped(stage, terminalRun.isOnboarding()), null, null, null, null, 30, null);
    }

    public final void onFlowEntered(boolean isOnboarding) {
        FlowRun flowRun;
        do {
            flowRun = this.run.get();
            if (flowRun != null && !flowRun.getTerminated()) {
                return;
            }
        } while (!this.run.compareAndSet(flowRun, new FlowRun(isOnboarding, false, 2, null)));
    }

    public final void trackFlowCompleted(Map<StyleCategory, ? extends WritingStyle> styles) {
        styles.getClass();
        FlowRun terminalRun = terminalRun();
        if (terminalRun == null) {
            return;
        }
        AnalyticsInteractor.capture$default(this.analyticsInteractor, PersonalizationStylesEvents.INSTANCE.completed(styles, terminalRun.isOnboarding()), null, null, null, null, 30, null);
    }

    public final void trackFlowSkippedAtIntro() {
        trackFlowSkipped(0);
    }

    public final void trackFlowSkippedAtStep(int stepIndex) {
        trackFlowSkipped(PersonalizationStylesEvents.INSTANCE.stageOrdinalForStep(stepIndex));
    }

    public final void trackFlowStarted() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, PersonalizationStylesEvents.INSTANCE.start(currentRun().isOnboarding()), null, null, null, null, 30, null);
    }

    public final void trackStageCompleted(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        FlowRun currentRun = currentRun();
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        PersonalizationStylesEvents personalizationStylesEvents = PersonalizationStylesEvents.INSTANCE;
        AnalyticsInteractor.capture$default(analyticsInteractor, personalizationStylesEvents.stageComplete(category, style, currentRun.isOnboarding()), null, null, null, null, 30, null);
        if (currentRun.isOnboarding()) {
            AnalyticsInteractor.capture$default(this.analyticsInteractor, personalizationStylesEvents.onboardingStyles(category, style), null, null, null, null, 30, null);
        }
    }

    public final void trackStyleSavedFromStylesTab(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        AnalyticsInteractor.capture$default(this.analyticsInteractor, PersonalizationStylesEvents.INSTANCE.styleSet(category, style, false), null, null, null, null, 30, null);
    }

    public final void trackStyleSelected(StyleCategory category, WritingStyle style) {
        category.getClass();
        style.getClass();
        AnalyticsInteractor.capture$default(this.analyticsInteractor, PersonalizationStylesEvents.INSTANCE.styleSet(category, style, currentRun().isOnboarding()), null, null, null, null, 30, null);
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/analytics/PersonalizationStylesTelemetry$FlowRun;", "", "isOnboarding", "", "terminated", "<init>", "(ZZ)V", "()Z", "getTerminated", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FlowRun {
        private final boolean isOnboarding;
        private final boolean terminated;

        public /* synthetic */ FlowRun(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ FlowRun copy$default(FlowRun flowRun, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = flowRun.isOnboarding;
            }
            if ((i & 2) != 0) {
                z2 = flowRun.terminated;
            }
            return flowRun.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsOnboarding() {
            return this.isOnboarding;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getTerminated() {
            return this.terminated;
        }

        public final FlowRun copy(boolean isOnboarding, boolean terminated) {
            return new FlowRun(isOnboarding, terminated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlowRun)) {
                return false;
            }
            FlowRun flowRun = (FlowRun) other;
            return this.isOnboarding == flowRun.isOnboarding && this.terminated == flowRun.terminated;
        }

        public final boolean getTerminated() {
            return this.terminated;
        }

        public int hashCode() {
            return Boolean.hashCode(this.terminated) + (Boolean.hashCode(this.isOnboarding) * 31);
        }

        public final boolean isOnboarding() {
            return this.isOnboarding;
        }

        public String toString() {
            return "FlowRun(isOnboarding=" + this.isOnboarding + ", terminated=" + this.terminated + ")";
        }

        public FlowRun(boolean z, boolean z2) {
            this.isOnboarding = z;
            this.terminated = z2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public FlowRun() {
            this(r2, r2, 3, null);
            boolean z = false;
        }
    }
}

// ===== FILE: com/wispr/analytics/PersonalizationStylesTelemetry_Factory.java =====
package com.wispr.analytics;

import p000.xw4;

/* loaded from: classes2.dex */
public final class PersonalizationStylesTelemetry_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private PersonalizationStylesTelemetry_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static PersonalizationStylesTelemetry_Factory create(xw4 xw4Var) {
        return new PersonalizationStylesTelemetry_Factory(xw4Var);
    }

    public static PersonalizationStylesTelemetry newInstance(AnalyticsInteractor analyticsInteractor) {
        return new PersonalizationStylesTelemetry(analyticsInteractor);
    }

    @Override // p000.yw4
    public PersonalizationStylesTelemetry get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/analytics/SafeAnalyticsSinkKt.java =====
package com.wispr.analytics;

import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.db0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, m14736d2 = {"safeEmitAnalytics", "", "tag", "", "event", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", "emit", "Lkotlin/Function1;", "Flow App:shared"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SafeAnalyticsSinkKt {
    public static final void safeEmitAnalytics(String str, AnalyticsEvent.DiagnosticsEvent diagnosticsEvent, Function1<? super AnalyticsEvent.DiagnosticsEvent, Unit> function1) {
        str.getClass();
        diagnosticsEvent.getClass();
        function1.getClass();
        try {
            function1.invoke(diagnosticsEvent);
        } catch (Exception e) {
            FlowLoggerKt.logw$default(str, db0.m9159i("analytics emit failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }
}
