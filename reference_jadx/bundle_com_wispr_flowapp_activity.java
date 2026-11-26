
// ===== FILE: com/wispr/flowapp/activity/AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1.java =====
package com.wispr.flowapp.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.pp1;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1 extends FunctionReferenceImpl implements Function1<pp1, Unit> {
    public AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1(Object obj) {
        super(1, obj, AccessibilitySettingsPipActivity.class, "onVideoPlayerBound", "onVideoPlayerBound(Landroidx/media3/exoplayer/ExoPlayer;)V", 0);
    }

    public final void invoke(pp1 pp1Var) {
        pp1Var.getClass();
        ((AccessibilitySettingsPipActivity) this.receiver).onVideoPlayerBound(pp1Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((pp1) obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/activity/AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1.java =====
package com.wispr.flowapp.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes2.dex */
public final /* synthetic */ class AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1(Object obj) {
        super(0, obj, AccessibilitySettingsPipActivity.class, "onVideoPlayerReleased", "onVideoPlayerReleased()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m22763invoke() {
        ((AccessibilitySettingsPipActivity) this.receiver).onVideoPlayerReleased();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m22763invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/activity/AccessibilitySettingsPipActivity.java =====
package com.wispr.flowapp.activity;

import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Rational;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.Lifecycle;
import androidx.media3.common.PlaybackException;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.design.ColorKt;
import com.wispr.design.ThemeKt;
import com.wispr.flowapp.activity.AccessibilitySettingsPipActivity;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.onboarding.composable.AccessibilityGhostGuideComposableKt;
import com.wispr.p010ui.onboarding.composable.AccessibilitySettingsPipGuideComposableKt;
import com.wispr.p010ui.onboarding.composable.AccessibilitySettingsPipVideoComposableKt;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.C2467i5;
import p000.C3185j5;
import p000.C3208js;
import p000.RunnableC2430h5;
import p000.av3;
import p000.ay3;
import p000.bc6;
import p000.bg3;
import p000.bp3;
import p000.cj1;
import p000.cq1;
import p000.et3;
import p000.fn0;
import p000.fp3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.j96;
import p000.jo6;
import p000.kx0;
import p000.np3;
import p000.nx3;
import p000.pm4;
import p000.pp1;
import p000.q64;
import p000.qm1;
import p000.qm4;
import p000.qn3;
import p000.ra0;
import p000.rb1;
import p000.rm4;
import p000.sm4;
import p000.t40;
import p000.tm4;
import p000.u55;
import p000.um4;
import p000.vo0;
import p000.wb6;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\n*\u0002bn\b\u0007\u0018\u0000 t2\u00020\u0001:\u0003utvB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\u0015J\u0019\u00101\u001a\u0002002\b\b\u0002\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u001fH\u0002¢\u0006\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010K\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010L\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010IR\u0016\u0010T\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0016\u0010W\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010X\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010IR\u0018\u0010\\\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010YR\u0016\u0010]\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010UR\u0018\u0010^\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010IR\u0016\u0010a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010IR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR \u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00060k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010gR\u0014\u0010r\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010gR\u0014\u0010s\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010g¨\u0006w"}, m14736d2 = {"Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity;", "Len0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onUserLeaveHint", "", "isInPictureInPictureMode", "Landroid/content/res/Configuration;", "newConfig", "onPictureInPictureModeChanged", "(ZLandroid/content/res/Configuration;)V", "onDestroy", "scheduleEnterAccessibilityPip", "enterAccessibilityPipNow", "shouldWaitForFirstFrameBeforePip", "()Z", "Lpp1;", "player", "onVideoPlayerBound", "(Lpp1;)V", "onVideoPlayerReleased", "onFirstFrameRendered", "installBackHandler", "isPipSupported", "isVideoMode", "", "contentModeName", "()Ljava/lang/String;", "markPipOutcomeReported", "ensurePipDelaysResolved", "trigger", "", "delayMs", "openFallbackSettings", "(Ljava/lang/String;J)V", "reportPendingFallback", "Landroid/app/PictureInPictureParams;", "buildAccessibilityPipParams", "()Landroid/app/PictureInPictureParams;", "reenterPipIfExpanded", "isCurrentlyInPip", "allowDefer", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$OpenResult;", "openAccessibilitySettings", "(Z)Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$OpenResult;", "registerAccessibilitySettingsObserver", "source", "dismissIfAccessibilityEnabled", "(Ljava/lang/String;)Z", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "getAnalyticsInteractor", "()Lcom/wispr/analytics/AnalyticsInteractor;", "setAnalyticsInteractor", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Lcom/wispr/flowapp/activity/PipAccessibilityDelayGate;", "delayGate", "Lcom/wispr/flowapp/activity/PipAccessibilityDelayGate;", "getDelayGate", "()Lcom/wispr/flowapp/activity/PipAccessibilityDelayGate;", "setDelayGate", "(Lcom/wispr/flowapp/activity/PipAccessibilityDelayGate;)V", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "hasRequestedPip", "Z", "hasEnteredPipOnce", "hasOpenedAccessibilitySettings", "pendingOpenSettings", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$PipContentMode;", "contentMode", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$PipContentMode;", "Lcom/wispr/data/flowbar/GhostKind;", "ghostKind", "Lcom/wispr/data/flowbar/GhostKind;", "pipDelaysResolved", "pipRequestUptimeMs", "J", "resolvedFallbackMs", "resolvedHardCapMs", "pipOemGroup", "Ljava/lang/String;", "pipDelaySource", "pipOutcomeReported", "pendingFallbackTrigger", "pendingFallbackDelayMs", "boundPlayer", "Lpp1;", "firstFrameRendered", "pipEntryDeferred", "com/wispr/flowapp/activity/AccessibilitySettingsPipActivity$firstFrameListener$1", "firstFrameListener", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$firstFrameListener$1;", "Ljava/lang/Runnable;", "firstFrameTimeoutFallback", "Ljava/lang/Runnable;", "Lkotlin/Function1;", "onVideoPlayerBoundCallback", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "onVideoPlayerReleasedCallback", "Lkotlin/jvm/functions/Function0;", "com/wispr/flowapp/activity/AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1", "accessibilitySettingsObserver", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1;", "ghostBoundRecheck", "launchSettingsFallback", "hardCapFallback", "Companion", "PipContentMode", "OpenResult", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilitySettingsPipActivity extends Hilt_AccessibilitySettingsPipActivity {
    private static final String ACTION_ACCESSIBILITY_DETAILS_SETTINGS = "android.settings.ACCESSIBILITY_DETAILS_SETTINGS";
    private static final String EXTRA_COMPONENT_NAME = "android.intent.extra.COMPONENT_NAME";
    private static final String EXTRA_CONTENT_MODE = "extra_content_mode";
    private static final String EXTRA_GHOST_KIND = "extra_ghost_kind";
    private static final String FALLBACK_TRIGGER_HARD_CAP = "hard_cap";
    private static final String FALLBACK_TRIGGER_TIMER = "timer";
    private static final long FIRST_FRAME_PIP_TIMEOUT_MS = 1500;
    private static final long GHOST_BOUND_RECHECK_DELAY_MS = 1500;
    private static final String LATENCY_SOURCE_AUTO_ENTER = "auto_enter";
    private static final String LATENCY_SOURCE_REQUEST = "request";
    private final AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1 accessibilitySettingsObserver;
    public AnalyticsInteractor analyticsInteractor;
    private pp1 boundPlayer;
    private PipContentMode contentMode;
    public PipAccessibilityDelayGate delayGate;
    private final AccessibilitySettingsPipActivity$firstFrameListener$1 firstFrameListener;
    private boolean firstFrameRendered;
    private final Runnable firstFrameTimeoutFallback;
    private final Runnable ghostBoundRecheck;
    private GhostKind ghostKind;
    private final Runnable hardCapFallback;
    private boolean hasEnteredPipOnce;
    private boolean hasOpenedAccessibilitySettings;
    private boolean hasRequestedPip;
    private final Runnable launchSettingsFallback;
    private final Handler mainHandler;
    private final Function1<pp1, Unit> onVideoPlayerBoundCallback;
    private final Function0<Unit> onVideoPlayerReleasedCallback;
    private long pendingFallbackDelayMs;
    private String pendingFallbackTrigger;
    private boolean pendingOpenSettings;
    private String pipDelaySource;
    private boolean pipDelaysResolved;
    private boolean pipEntryDeferred;
    private String pipOemGroup;
    private boolean pipOutcomeReported;
    private long pipRequestUptimeMs;
    private long resolvedFallbackMs;
    private long resolvedHardCapMs;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Rational COMPOSABLE_ASPECT_RATIO = new Rational(286, 190);
    private static final Rational VIDEO_ASPECT_RATIO = new Rational(85, 128);
    private static final long pipBackground = ColorKt.getNeutral800();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$OpenResult;", "", "<init>", "(Ljava/lang/String;I)V", "LAUNCHED", "DEFERRED", "DISMISSED", "FAILED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class OpenResult {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ OpenResult[] $VALUES;
        public static final OpenResult LAUNCHED = new OpenResult("LAUNCHED", 0);
        public static final OpenResult DEFERRED = new OpenResult("DEFERRED", 1);
        public static final OpenResult DISMISSED = new OpenResult("DISMISSED", 2);
        public static final OpenResult FAILED = new OpenResult("FAILED", 3);

        private static final /* synthetic */ OpenResult[] $values() {
            return new OpenResult[]{LAUNCHED, DEFERRED, DISMISSED, FAILED};
        }

        static {
            OpenResult[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private OpenResult(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static OpenResult valueOf(String str) {
            return (OpenResult) Enum.valueOf(OpenResult.class, str);
        }

        public static OpenResult[] values() {
            return (OpenResult[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$PipContentMode;", "", "<init>", "(Ljava/lang/String;I)V", "VIDEO", "COMPOSABLE", "GHOST_GUIDE", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class PipContentMode {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ PipContentMode[] $VALUES;
        public static final PipContentMode VIDEO = new PipContentMode("VIDEO", 0);
        public static final PipContentMode COMPOSABLE = new PipContentMode("COMPOSABLE", 1);
        public static final PipContentMode GHOST_GUIDE = new PipContentMode("GHOST_GUIDE", 2);

        private static final /* synthetic */ PipContentMode[] $values() {
            return new PipContentMode[]{VIDEO, COMPOSABLE, GHOST_GUIDE};
        }

        static {
            PipContentMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private PipContentMode(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static PipContentMode valueOf(String str) {
            return (PipContentMode) Enum.valueOf(PipContentMode.class, str);
        }

        public static PipContentMode[] values() {
            return (PipContentMode[]) $VALUES.clone();
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PipContentMode.values().length];
            try {
                iArr[PipContentMode.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipContentMode.COMPOSABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PipContentMode.GHOST_GUIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OpenResult.values().length];
            try {
                iArr2[OpenResult.LAUNCHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OpenResult.DEFERRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OpenResult.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OpenResult.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$firstFrameListener$1] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1] */
    public AccessibilitySettingsPipActivity() {
        final Handler handler = new Handler(Looper.getMainLooper());
        this.mainHandler = handler;
        this.contentMode = PipContentMode.VIDEO;
        this.ghostKind = GhostKind.None;
        this.pipOemGroup = "";
        this.pipDelaySource = "default";
        this.firstFrameListener = new sm4() { // from class: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$firstFrameListener$1
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C3208js c3208js) {
            }

            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(qm4 qm4Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onCues(kx0 kx0Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(rb1 rb1Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onEvents(um4 um4Var, rm4 rm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
            }

            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaItemTransition(bp3 bp3Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMetadata(et3 et3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(pm4 pm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            }

            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(tm4 tm4Var, tm4 tm4Var2, int i) {
            }

            @Override // p000.sm4
            public void onRenderedFirstFrame() {
                AccessibilitySettingsPipActivity.this.onFirstFrameRendered();
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
            }

            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
            }

            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTimelineChanged(j96 j96Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(wb6 wb6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTracksChanged(bc6 bc6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(jo6 jo6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
            }
        };
        RunnableC2430h5 runnableC2430h5 = new RunnableC2430h5(0);
        runnableC2430h5.f20142e = this;
        VarHandle.storeStoreFence();
        this.firstFrameTimeoutFallback = runnableC2430h5;
        this.onVideoPlayerBoundCallback = new AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1(this);
        this.onVideoPlayerReleasedCallback = new AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1(this);
        this.accessibilitySettingsObserver = new ContentObserver(handler) { // from class: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                boolean dismissIfAccessibilityEnabled;
                AccessibilitySettingsPipActivity.PipContentMode pipContentMode;
                Handler handler2;
                Runnable runnable;
                Handler handler3;
                Runnable runnable2;
                super.onChange(selfChange);
                dismissIfAccessibilityEnabled = AccessibilitySettingsPipActivity.this.dismissIfAccessibilityEnabled("settings-observer");
                if (dismissIfAccessibilityEnabled) {
                    return;
                }
                pipContentMode = AccessibilitySettingsPipActivity.this.contentMode;
                if (pipContentMode == AccessibilitySettingsPipActivity.PipContentMode.GHOST_GUIDE) {
                    handler2 = AccessibilitySettingsPipActivity.this.mainHandler;
                    runnable = AccessibilitySettingsPipActivity.this.ghostBoundRecheck;
                    handler2.removeCallbacks(runnable);
                    handler3 = AccessibilitySettingsPipActivity.this.mainHandler;
                    runnable2 = AccessibilitySettingsPipActivity.this.ghostBoundRecheck;
                    handler3.postDelayed(runnable2, 1500L);
                }
            }
        };
        RunnableC2430h5 runnableC2430h52 = new RunnableC2430h5(1);
        runnableC2430h52.f20142e = this;
        VarHandle.storeStoreFence();
        this.ghostBoundRecheck = runnableC2430h52;
        RunnableC2430h5 runnableC2430h53 = new RunnableC2430h5(2);
        runnableC2430h53.f20142e = this;
        VarHandle.storeStoreFence();
        this.launchSettingsFallback = runnableC2430h53;
        RunnableC2430h5 runnableC2430h54 = new RunnableC2430h5(3);
        runnableC2430h54.f20142e = this;
        VarHandle.storeStoreFence();
        this.hardCapFallback = runnableC2430h54;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PictureInPictureParams buildAccessibilityPipParams() {
        Rational rational;
        int i = WhenMappings.$EnumSwitchMapping$0[this.contentMode.ordinal()];
        if (i == 1) {
            rational = VIDEO_ASPECT_RATIO;
        } else {
            if (i != 2 && i != 3) {
                ra0.m18540d();
                return null;
            }
            rational = COMPOSABLE_ASPECT_RATIO;
        }
        PictureInPictureParams.Builder aspectRatio = new PictureInPictureParams.Builder().setAspectRatio(rational);
        aspectRatio.setAutoEnterEnabled(true);
        aspectRatio.setSeamlessResizeEnabled(false);
        PictureInPictureParams build = aspectRatio.build();
        build.getClass();
        return build;
    }

    private final String contentModeName() {
        String lowerCase = this.contentMode.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean dismissIfAccessibilityEnabled(String source) {
        if (!(this.contentMode == PipContentMode.GHOST_GUIDE ? Intrinsics.m14858c(ContextExtensionKt.readAccessibilityBindingState(this).getBoundPerManager(), Boolean.TRUE) : ContextExtensionKt.isAccessibilityServiceEnabled(this))) {
            return false;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Closing accessibility PiP because permission is enabled (" + source + ")");
        this.mainHandler.removeCallbacks(this.launchSettingsFallback);
        this.mainHandler.removeCallbacks(this.hardCapFallback);
        if (isFinishing()) {
            return true;
        }
        finish();
        return true;
    }

    private final void ensurePipDelaysResolved() {
        if (this.pipDelaysResolved) {
            return;
        }
        PipDelayResolution resolve = getDelayGate().resolve(isVideoMode());
        this.pipOemGroup = resolve.getOemGroup();
        this.pipDelaySource = resolve.getDelaySource();
        this.resolvedFallbackMs = resolve.getDelays().getFallbackMs();
        this.resolvedHardCapMs = resolve.getDelays().getHardCapMs();
        this.pipDelaysResolved = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterAccessibilityPipNow() {
        Object m14747a;
        if (this.hasEnteredPipOnce || isFinishing() || this.pipOutcomeReported) {
            return;
        }
        this.hasEnteredPipOnce = true;
        this.pipEntryDeferred = false;
        this.mainHandler.removeCallbacks(this.firstFrameTimeoutFallback);
        ensurePipDelaysResolved();
        PictureInPictureParams buildAccessibilityPipParams = buildAccessibilityPipParams();
        this.pipRequestUptimeMs = SystemClock.uptimeMillis();
        try {
            u55 u55Var = Result.f27295e;
            setPictureInPictureParams(buildAccessibilityPipParams);
            m14747a = Boolean.valueOf(enterPictureInPictureMode(buildAccessibilityPipParams));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        boolean booleanValue = ((Boolean) m14747a).booleanValue();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Requested onboarding accessibility PiP: entered=" + booleanValue + " fallback=" + this.resolvedFallbackMs);
        if (!booleanValue) {
            getAnalyticsInteractor().captureOnboardingPipNotShown();
            markPipOutcomeReported();
            openAccessibilitySettings(false);
            finish();
            return;
        }
        getAnalyticsInteractor().captureOnboardingPipLaunched(contentModeName(), this.pipOemGroup, this.resolvedFallbackMs, this.pipDelaySource);
        this.mainHandler.removeCallbacks(this.launchSettingsFallback);
        this.mainHandler.removeCallbacks(this.hardCapFallback);
        this.mainHandler.postDelayed(this.launchSettingsFallback, this.resolvedFallbackMs);
        this.mainHandler.postDelayed(this.hardCapFallback, this.resolvedHardCapMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void firstFrameTimeoutFallback$lambda$0(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity) {
        if (!accessibilitySettingsPipActivity.pipEntryDeferred || accessibilitySettingsPipActivity.hasEnteredPipOnce || accessibilitySettingsPipActivity.isFinishing()) {
            return;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(accessibilitySettingsPipActivity), "PiP first-frame timeout; entering PiP without a rendered frame");
        accessibilitySettingsPipActivity.getAnalyticsInteractor().captureOnboardingPipFirstFrameTimeout();
        accessibilitySettingsPipActivity.enterAccessibilityPipNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hardCapFallback$lambda$0(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity) {
        if (accessibilitySettingsPipActivity.pipOutcomeReported) {
            return;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(accessibilitySettingsPipActivity), "PiP hard-cap reached; opening accessibility settings so the user is not stranded");
        accessibilitySettingsPipActivity.openFallbackSettings(FALLBACK_TRIGGER_HARD_CAP, accessibilitySettingsPipActivity.resolvedHardCapMs);
    }

    private final void installBackHandler() {
        getOnBackPressedDispatcher().m19737a(this, new q64() { // from class: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$installBackHandler$1
            {
                super(true);
            }

            @Override // p000.q64
            public void handleOnBackPressed() {
                boolean isPipSupported;
                boolean isCurrentlyInPip;
                PictureInPictureParams buildAccessibilityPipParams;
                Object m14747a;
                isPipSupported = AccessibilitySettingsPipActivity.this.isPipSupported();
                if (isPipSupported) {
                    isCurrentlyInPip = AccessibilitySettingsPipActivity.this.isCurrentlyInPip();
                    if (!isCurrentlyInPip && !AccessibilitySettingsPipActivity.this.isFinishing()) {
                        buildAccessibilityPipParams = AccessibilitySettingsPipActivity.this.buildAccessibilityPipParams();
                        AccessibilitySettingsPipActivity accessibilitySettingsPipActivity = AccessibilitySettingsPipActivity.this;
                        try {
                            u55 u55Var = Result.f27295e;
                            m14747a = Boolean.valueOf(accessibilitySettingsPipActivity.enterPictureInPictureMode(buildAccessibilityPipParams));
                        } catch (Throwable th) {
                            u55 u55Var2 = Result.f27295e;
                            m14747a = AbstractC3244b.m14747a(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (m14747a instanceof Result.Failure) {
                            m14747a = obj;
                        }
                        if (((Boolean) m14747a).booleanValue()) {
                            return;
                        }
                    }
                }
                setEnabled(false);
                AccessibilitySettingsPipActivity.this.getOnBackPressedDispatcher().f39216c.m20710a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCurrentlyInPip() {
        return isInPictureInPictureMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPipSupported() {
        return getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    private final boolean isVideoMode() {
        return this.contentMode == PipContentMode.VIDEO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSettingsFallback$lambda$0(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity) {
        if (accessibilitySettingsPipActivity.pipOutcomeReported || !accessibilitySettingsPipActivity.isCurrentlyInPip()) {
            return;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(accessibilitySettingsPipActivity), "PiP callback delayed; opening accessibility settings via fallback");
        accessibilitySettingsPipActivity.openFallbackSettings(FALLBACK_TRIGGER_TIMER, accessibilitySettingsPipActivity.resolvedFallbackMs);
    }

    private final void markPipOutcomeReported() {
        this.pipOutcomeReported = true;
        this.pipEntryDeferred = false;
        this.mainHandler.removeCallbacks(this.launchSettingsFallback);
        this.mainHandler.removeCallbacks(this.hardCapFallback);
        this.mainHandler.removeCallbacks(this.firstFrameTimeoutFallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            C3185j5 c3185j5 = new C3185j5(i2);
            c3185j5.f25398e = accessibilitySettingsPipActivity;
            VarHandle.storeStoreFence();
            ThemeKt.FlowAppTheme(false, false, i13.m12497E(-702251419, c3185j5, gp0Var), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2$0(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m17272q = nx3.m17272q(AbstractC0119b.f2069c, pipBackground, np3.f32564O);
            Object m11815Q = gp0Var.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = t40.m19335d();
                gp0Var.m11851o0(m11815Q);
            }
            ay3 ay3Var = (ay3) m11815Q;
            boolean m11836h = gp0Var.m11836h(accessibilitySettingsPipActivity);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h || m11815Q2 == obj) {
                C2467i5 c2467i5 = new C2467i5(i2);
                c2467i5.f21241e = accessibilitySettingsPipActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2467i5);
                obj2 = c2467i5;
            }
            av3 m480b = AbstractC0074e.m480b(m17272q, ay3Var, null, false, null, (Function0) obj2, 28);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m480b);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            int i3 = WhenMappings.$EnumSwitchMapping$0[accessibilitySettingsPipActivity.contentMode.ordinal()];
            if (i3 == 1) {
                gp0Var.m11831e0(1974456763);
                AccessibilitySettingsPipVideoComposableKt.AccessibilitySettingsPipVideoComposable(accessibilitySettingsPipActivity.onVideoPlayerBoundCallback, accessibilitySettingsPipActivity.onVideoPlayerReleasedCallback, gp0Var, 0, 0);
                gp0Var.m11854q(false);
            } else if (i3 == 2) {
                gp0Var.m11831e0(1974786262);
                AccessibilitySettingsPipGuideComposableKt.AccessibilitySettingsPipGuideComposable(null, gp0Var, 0, 1);
                gp0Var.m11854q(false);
            } else {
                if (i3 != 3) {
                    throw xp5.m20986r(1587711176, gp0Var, false);
                }
                gp0Var.m11831e0(1974942719);
                AccessibilityGhostGuideComposableKt.AccessibilityGhostGuideComposable(accessibilitySettingsPipActivity.ghostKind, DeviceProtectionManager.requiresAutostartForGhostRecovery$default(DeviceProtectionManager.INSTANCE, null, 1, null), null, gp0Var, 0, 4);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2$0$1$0(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity) {
        accessibilitySettingsPipActivity.reenterPipIfExpanded();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFirstFrameRendered() {
        if (this.firstFrameRendered) {
            return;
        }
        this.firstFrameRendered = true;
        if (!this.pipEntryDeferred || this.hasEnteredPipOnce) {
            return;
        }
        enterAccessibilityPipNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoPlayerBound(pp1 player) {
        pp1 pp1Var = this.boundPlayer;
        if (pp1Var == player) {
            return;
        }
        if (pp1Var != null) {
            ((cq1) pp1Var).m8886x(this.firstFrameListener);
        }
        this.boundPlayer = player;
        this.firstFrameRendered = false;
        AccessibilitySettingsPipActivity$firstFrameListener$1 accessibilitySettingsPipActivity$firstFrameListener$1 = this.firstFrameListener;
        bg3 bg3Var = ((cq1) player).f15220l;
        accessibilitySettingsPipActivity$firstFrameListener$1.getClass();
        bg3Var.m2484a(accessibilitySettingsPipActivity$firstFrameListener$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoPlayerReleased() {
        pp1 pp1Var = this.boundPlayer;
        if (pp1Var != null) {
            ((cq1) pp1Var).m8886x(this.firstFrameListener);
        }
        this.boundPlayer = null;
    }

    private final OpenResult openAccessibilitySettings(boolean allowDefer) {
        List<Intent> m14794c;
        Object m14747a;
        if (this.hasOpenedAccessibilitySettings) {
            return OpenResult.LAUNCHED;
        }
        if (dismissIfAccessibilityEnabled("openAccessibilitySettings")) {
            return OpenResult.DISMISSED;
        }
        if (allowDefer && getLifecycle().getCurrentState().compareTo(Lifecycle.State.f5617v) < 0) {
            this.pendingOpenSettings = true;
            return OpenResult.DEFERRED;
        }
        if (this.contentMode == PipContentMode.GHOST_GUIDE) {
            Companion companion = INSTANCE;
            String packageName = getPackageName();
            packageName.getClass();
            m14794c = companion.ghostSettingsIntentCandidates$app(packageName);
        } else {
            Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
            m14794c = C3245a.m14794c(intent);
        }
        if (m14794c == null || !m14794c.isEmpty()) {
            for (Intent intent2 : m14794c) {
                try {
                    u55 u55Var = Result.f27295e;
                    startActivity(intent2);
                    m14747a = Unit.f27308a;
                } catch (Throwable th) {
                    u55 u55Var2 = Result.f27295e;
                    m14747a = AbstractC3244b.m14747a(th);
                }
                if (!(m14747a instanceof Result.Failure)) {
                    this.hasOpenedAccessibilitySettings = true;
                    this.pendingOpenSettings = false;
                    this.mainHandler.removeCallbacks(this.launchSettingsFallback);
                    this.mainHandler.removeCallbacks(this.hardCapFallback);
                    return OpenResult.LAUNCHED;
                }
            }
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Failed to open accessibility settings from PiP");
        finish();
        return OpenResult.FAILED;
    }

    public static /* synthetic */ OpenResult openAccessibilitySettings$default(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return accessibilitySettingsPipActivity.openAccessibilitySettings(z);
    }

    private final void openFallbackSettings(String trigger, long delayMs) {
        markPipOutcomeReported();
        this.pendingFallbackTrigger = trigger;
        this.pendingFallbackDelayMs = delayMs;
        int i = WhenMappings.$EnumSwitchMapping$1[openAccessibilitySettings$default(this, false, 1, null).ordinal()];
        if (i == 1) {
            reportPendingFallback();
            return;
        }
        if (i != 2) {
            if (i == 3 || i == 4) {
                this.pendingFallbackTrigger = null;
            } else {
                ra0.m18540d();
            }
        }
    }

    private final void reenterPipIfExpanded() {
        Object m14747a;
        if (isCurrentlyInPip() || !isPipSupported() || isFinishing()) {
            return;
        }
        PictureInPictureParams buildAccessibilityPipParams = buildAccessibilityPipParams();
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(enterPictureInPictureMode(buildAccessibilityPipParams));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            AbstractC2387g.m11503y("Failed to re-enter PiP: ", m14743b.getMessage(), KotlinExtensionKt.tag(this));
        }
    }

    private final void registerAccessibilitySettingsObserver() {
        getContentResolver().registerContentObserver(Settings.Secure.getUriFor("accessibility_enabled"), false, this.accessibilitySettingsObserver);
        getContentResolver().registerContentObserver(Settings.Secure.getUriFor("enabled_accessibility_services"), false, this.accessibilitySettingsObserver);
    }

    private final void reportPendingFallback() {
        String str = this.pendingFallbackTrigger;
        if (str == null) {
            return;
        }
        getAnalyticsInteractor().captureOnboardingPipFallbackLaunched(contentModeName(), this.pipOemGroup, this.pendingFallbackDelayMs, str);
        this.pendingFallbackTrigger = null;
    }

    private final void scheduleEnterAccessibilityPip() {
        if (shouldWaitForFirstFrameBeforePip() && !this.firstFrameRendered) {
            this.pipEntryDeferred = true;
            this.mainHandler.removeCallbacks(this.firstFrameTimeoutFallback);
            this.mainHandler.postDelayed(this.firstFrameTimeoutFallback, 1500L);
        } else {
            Handler handler = this.mainHandler;
            RunnableC2430h5 runnableC2430h5 = new RunnableC2430h5(4);
            runnableC2430h5.f20142e = this;
            VarHandle.storeStoreFence();
            handler.post(runnableC2430h5);
        }
    }

    private final boolean shouldWaitForFirstFrameBeforePip() {
        return this.contentMode == PipContentMode.VIDEO && DeviceProtectionManager.INSTANCE.getManufacturer() == DeviceProtectionManager.Manufacturer.ONEPLUS;
    }

    public final AnalyticsInteractor getAnalyticsInteractor() {
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        if (analyticsInteractor != null) {
            return analyticsInteractor;
        }
        Intrinsics.m14864i("analyticsInteractor");
        throw null;
    }

    public final PipAccessibilityDelayGate getDelayGate() {
        PipAccessibilityDelayGate pipAccessibilityDelayGate = this.delayGate;
        if (pipAccessibilityDelayGate != null) {
            return pipAccessibilityDelayGate;
        }
        Intrinsics.m14864i("delayGate");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r0 != null) goto L33;
     */
    @Override // com.wispr.flowapp.activity.Hilt_AccessibilitySettingsPipActivity, p000.en0, p000.dn0, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle savedInstanceState) {
        PipContentMode pipContentMode;
        GhostKind ghostKind;
        String stringExtra;
        Object m14747a;
        String stringExtra2;
        Object m14747a2;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null && (stringExtra2 = intent.getStringExtra(EXTRA_CONTENT_MODE)) != null) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a2 = PipContentMode.valueOf(stringExtra2);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th);
            }
            if (m14747a2 instanceof Result.Failure) {
                m14747a2 = null;
            }
            pipContentMode = (PipContentMode) m14747a2;
        }
        pipContentMode = PipContentMode.VIDEO;
        this.contentMode = pipContentMode;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra = intent2.getStringExtra(EXTRA_GHOST_KIND)) != null) {
            try {
                u55 u55Var3 = Result.f27295e;
                m14747a = GhostKind.valueOf(stringExtra);
            } catch (Throwable th2) {
                u55 u55Var4 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th2);
            }
            ghostKind = (GhostKind) (m14747a instanceof Result.Failure ? null : m14747a);
        }
        ghostKind = GhostKind.None;
        this.ghostKind = ghostKind;
        installBackHandler();
        registerAccessibilitySettingsObserver();
        if (isPipSupported()) {
            ensurePipDelaysResolved();
            setPictureInPictureParams(buildAccessibilityPipParams());
        }
        cj1.m3100b(this);
        C3185j5 c3185j5 = new C3185j5(1);
        c3185j5.f25398e = this;
        VarHandle.storeStoreFence();
        fn0.m11251a(this, new C0303a(true, -1774946720, c3185j5));
    }

    @Override // com.wispr.flowapp.activity.Hilt_AccessibilitySettingsPipActivity, android.app.Activity
    public void onDestroy() {
        this.mainHandler.removeCallbacks(this.launchSettingsFallback);
        this.mainHandler.removeCallbacks(this.hardCapFallback);
        this.mainHandler.removeCallbacks(this.firstFrameTimeoutFallback);
        this.mainHandler.removeCallbacks(this.ghostBoundRecheck);
        pp1 pp1Var = this.boundPlayer;
        if (pp1Var != null) {
            ((cq1) pp1Var).m8886x(this.firstFrameListener);
        }
        this.boundPlayer = null;
        getContentResolver().unregisterContentObserver(this.accessibilitySettingsObserver);
        super.onDestroy();
    }

    @Override // p000.en0, android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        String str;
        long j;
        newConfig.getClass();
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "AccessibilitySettingsPipActivity PiP changed: isInPiP=" + isInPictureInPictureMode);
        if (!isInPictureInPictureMode || this.pipOutcomeReported) {
            return;
        }
        ensurePipDelaysResolved();
        if (this.pipRequestUptimeMs > 0) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.pipRequestUptimeMs;
            if (uptimeMillis < 0) {
                uptimeMillis = 0;
            }
            this.pipRequestUptimeMs = 0L;
            j = uptimeMillis;
            str = LATENCY_SOURCE_REQUEST;
        } else {
            str = LATENCY_SOURCE_AUTO_ENTER;
            j = 0;
        }
        getAnalyticsInteractor().captureOnboardingPipShown(j, contentModeName(), this.pipOemGroup, this.resolvedFallbackMs, str);
        markPipOutcomeReported();
        openAccessibilitySettings$default(this, false, 1, null);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (dismissIfAccessibilityEnabled("onResume")) {
            return;
        }
        if (this.pendingOpenSettings && !this.hasOpenedAccessibilitySettings && openAccessibilitySettings$default(this, false, 1, null) == OpenResult.LAUNCHED) {
            reportPendingFallback();
        }
        if (isPipSupported()) {
            if (this.hasRequestedPip) {
                return;
            }
            this.hasRequestedPip = true;
            scheduleEnterAccessibilityPip();
            return;
        }
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "PiP unsupported; opening accessibility settings directly");
        getAnalyticsInteractor().captureOnboardingPipNotShown();
        markPipOutcomeReported();
        openAccessibilitySettings(false);
        finish();
    }

    @Override // p000.en0, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        reenterPipIfExpanded();
    }

    public final void setAnalyticsInteractor(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
    }

    public final void setDelayGate(PipAccessibilityDelayGate pipAccessibilityDelayGate) {
        pipAccessibilityDelayGate.getClass();
        this.delayGate = pipAccessibilityDelayGate;
    }

    @Metadata(m14735d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u0014\u0010$\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0014\u0010%\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001a¨\u0006&"}, m14736d2 = {"Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$PipContentMode;", "contentMode", "Lcom/wispr/data/flowbar/GhostKind;", "ghostKind", "Landroid/content/Intent;", "newIntent", "(Landroid/content/Context;Lcom/wispr/flowapp/activity/AccessibilitySettingsPipActivity$PipContentMode;Lcom/wispr/data/flowbar/GhostKind;)Landroid/content/Intent;", "", "packageName", "", "ghostSettingsIntentCandidates$app", "(Ljava/lang/String;)Ljava/util/List;", "ghostSettingsIntentCandidates", "EXTRA_CONTENT_MODE", "Ljava/lang/String;", "EXTRA_GHOST_KIND", "ACTION_ACCESSIBILITY_DETAILS_SETTINGS", "EXTRA_COMPONENT_NAME", "", "GHOST_BOUND_RECHECK_DELAY_MS", "J", "Landroid/util/Rational;", "COMPOSABLE_ASPECT_RATIO", "Landroid/util/Rational;", "VIDEO_ASPECT_RATIO", "Lwk0;", "pipBackground", "FALLBACK_TRIGGER_TIMER", "FALLBACK_TRIGGER_HARD_CAP", "LATENCY_SOURCE_REQUEST", "LATENCY_SOURCE_AUTO_ENTER", "FIRST_FRAME_PIP_TIMEOUT_MS", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent newIntent$default(Companion companion, Context context, PipContentMode pipContentMode, GhostKind ghostKind, int i, Object obj) {
            if ((i & 2) != 0) {
                pipContentMode = PipContentMode.VIDEO;
            }
            if ((i & 4) != 0) {
                ghostKind = GhostKind.None;
            }
            return companion.newIntent(context, pipContentMode, ghostKind);
        }

        public final List<Intent> ghostSettingsIntentCandidates$app(String packageName) {
            packageName.getClass();
            ComponentName componentName = new ComponentName(packageName, ServiceStateHolder.ACCESSIBILITY_SERVICE_CLASS_NAME);
            Intent intent = new Intent(AccessibilitySettingsPipActivity.ACTION_ACCESSIBILITY_DETAILS_SETTINGS);
            intent.putExtra(AccessibilitySettingsPipActivity.EXTRA_COMPONENT_NAME, componentName.flattenToString());
            intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            intent2.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
            return C3246b.m14801j(intent, intent2);
        }

        public final Intent newIntent(Context context, PipContentMode contentMode, GhostKind ghostKind) {
            context.getClass();
            contentMode.getClass();
            ghostKind.getClass();
            Intent intent = new Intent(context, (Class<?>) AccessibilitySettingsPipActivity.class);
            intent.putExtra(AccessibilitySettingsPipActivity.EXTRA_CONTENT_MODE, contentMode.name());
            intent.putExtra(AccessibilitySettingsPipActivity.EXTRA_GHOST_KIND, ghostKind.name());
            return intent;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/AccessibilitySettingsPipActivity_GeneratedInjector.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public interface AccessibilitySettingsPipActivity_GeneratedInjector {
    void injectAccessibilitySettingsPipActivity(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity);
}

// ===== FILE: com/wispr/flowapp/activity/AccessibilitySettingsPipActivity_MembersInjector.java =====
package com.wispr.flowapp.activity;

import com.wispr.analytics.AnalyticsInteractor;
import p000.sq3;
import p000.xw4;

/* loaded from: classes2.dex */
public final class AccessibilitySettingsPipActivity_MembersInjector implements sq3 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 delayGateProvider;

    private AccessibilitySettingsPipActivity_MembersInjector(xw4 xw4Var, xw4 xw4Var2) {
        this.analyticsInteractorProvider = xw4Var;
        this.delayGateProvider = xw4Var2;
    }

    public static sq3 create(xw4 xw4Var, xw4 xw4Var2) {
        return new AccessibilitySettingsPipActivity_MembersInjector(xw4Var, xw4Var2);
    }

    public static void injectAnalyticsInteractor(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity, AnalyticsInteractor analyticsInteractor) {
        accessibilitySettingsPipActivity.analyticsInteractor = analyticsInteractor;
    }

    public static void injectDelayGate(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity, PipAccessibilityDelayGate pipAccessibilityDelayGate) {
        accessibilitySettingsPipActivity.delayGate = pipAccessibilityDelayGate;
    }

    public void injectMembers(AccessibilitySettingsPipActivity accessibilitySettingsPipActivity) {
        injectAnalyticsInteractor(accessibilitySettingsPipActivity, (AnalyticsInteractor) this.analyticsInteractorProvider.get());
        injectDelayGate(accessibilitySettingsPipActivity, (PipAccessibilityDelayGate) this.delayGateProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/activity/AccessibilityShortcutInfoActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.flowapp.util.ConfigurationCompat;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2467i5;
import p000.C3499o5;
import p000.C3545p5;
import p000.a36;
import p000.av3;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.en0;
import p000.f95;
import p000.fn0;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/activity/AccessibilityShortcutInfoActivity;", "Len0;", "<init>", "()V", "", "InfoComposable", "(Lyo0;I)V", "InfoComposablePreview", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityShortcutInfoActivity extends en0 {
    public static final int $stable = 8;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0131, code lost:
    
        if (r2 == p000.xo0.f42596a) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void InfoComposable(yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        Object obj;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1283935935);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11836h(this) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 3) != 2)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m17272q = nx3.m17272q(qa7.m18207Q(fillElement, dpSize.m22706getExtraLargeD9Ej5fM()), wk0.f41519l, np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m17272q);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            long m3Gray = ColorKt.getM3Gray();
            e95 m10457b = f95.m10457b(dpSize.m22711getLargeRoundedD9Ej5fM());
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(nx3.m17272q(xu3Var, m3Gray, m10457b), dpSize.m22712getMediumD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 48);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18207Q);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            h76.m12055d("The Wispr Flow accessibility shortcut is not required for the app to function.\n\nWe recommend keeping it disabled and enabling the \"Use Wispr Flow\" option.", null, wk0.f41513f, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getLargeTextStyle(), gp0Var2, 390, 0, 130042);
            gp0 gp0Var3 = gp0Var2;
            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            boolean m11836h = gp0Var3.m11836h(this);
            Object m11815Q = gp0Var3.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C2467i5 c2467i5 = new C2467i5(1);
            c2467i5.f21241e = this;
            VarHandle.storeStoreFence();
            gp0Var3.m11851o0(c2467i5);
            obj = c2467i5;
            ButtonComponentsKt.OnboardingButton(null, false, "Open Settings", (Function0) obj, gp0Var3, 384, 3);
            gp0Var3.m11854q(true);
            gp0Var3.m11854q(true);
            gp0Var = gp0Var3;
        } else {
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3499o5 c3499o5 = new C3499o5(0);
            c3499o5.f32983e = this;
            c3499o5.f32984i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3499o5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoComposable$lambda$0$0$0$0(AccessibilityShortcutInfoActivity accessibilityShortcutInfoActivity) {
        accessibilityShortcutInfoActivity.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        accessibilityShortcutInfoActivity.finish();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoComposable$lambda$1(AccessibilityShortcutInfoActivity accessibilityShortcutInfoActivity, int i, yo0 yo0Var, int i2) {
        accessibilityShortcutInfoActivity.InfoComposable(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private final void InfoComposablePreview(yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-522297463);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            InfoComposable(gp0Var, i2 & 14);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3499o5 c3499o5 = new C3499o5(i3);
            c3499o5.f32983e = this;
            c3499o5.f32984i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3499o5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoComposablePreview$lambda$0(AccessibilityShortcutInfoActivity accessibilityShortcutInfoActivity, int i, yo0 yo0Var, int i2) {
        accessibilityShortcutInfoActivity.InfoComposablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(AccessibilityShortcutInfoActivity accessibilityShortcutInfoActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            C3545p5 c3545p5 = new C3545p5(i2);
            c3545p5.f34260e = accessibilityShortcutInfoActivity;
            VarHandle.storeStoreFence();
            ThemeKt.FlowAppTheme(false, false, i13.m12497E(-907077237, c3545p5, gp0Var), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(AccessibilityShortcutInfoActivity accessibilityShortcutInfoActivity, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            accessibilityShortcutInfoActivity.InfoComposable(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Resources resources;
        Configuration configuration = new Configuration((newBase == null || (resources = newBase.getResources()) == null) ? null : resources.getConfiguration());
        ConfigurationCompat.safelyResetFontWeightAdjustment(configuration);
        applyOverrideConfiguration(configuration);
        super.attachBaseContext(newBase);
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C3545p5 c3545p5 = new C3545p5(1);
        c3545p5.f34260e = this;
        VarHandle.storeStoreFence();
        fn0.m11251a(this, new C0303a(true, -975110458, c3545p5));
    }
}

// ===== FILE: com/wispr/flowapp/activity/C1823xa6923ae2.java =====
package com.wispr.flowapp.activity;

import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m14736d2 = {"R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "<anonymous>"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1", m19201f = "WordLimitSheetActivity.kt", m19202l = {189}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1 */
/* loaded from: classes2.dex */
public final class C1823xa6923ae2 extends SuspendLambda implements u52 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ WordLimitSheetActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1823xa6923ae2(nv0 nv0Var, WordLimitSheetActivity wordLimitSheetActivity) {
        super(3, nv0Var);
        this.this$0 = wordLimitSheetActivity;
    }

    public final Object invoke(FlowCollector<? super Unit> flowCollector, WordLimitSheetLaunch.Args args, nv0<? super Unit> nv0Var) {
        C1823xa6923ae2 c1823xa6923ae2 = new C1823xa6923ae2(nv0Var, this.this$0);
        c1823xa6923ae2.L$0 = flowCollector;
        c1823xa6923ae2.L$1 = args;
        return c1823xa6923ae2.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordLimitSheetViewModel viewModel;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            WordLimitSheetLaunch.Args args = (WordLimitSheetLaunch.Args) this.L$1;
            viewModel = this.this$0.getViewModel();
            Flow<Unit> dismissWhenStale = viewModel.dismissWhenStale(args.getKind());
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.m15473p(flowCollector, dismissWhenStale, this) == coroutineSingletons) {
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

    @Override // p000.u52
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector<? super Unit>) obj, (WordLimitSheetLaunch.Args) obj2, (nv0<? super Unit>) obj3);
    }
}

// ===== FILE: com/wispr/flowapp/activity/Hilt_AccessibilitySettingsPipActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.os.Bundle;
import p000.C0009a8;
import p000.bi7;
import p000.c72;
import p000.en0;
import p000.ip6;
import p000.ra7;
import p000.y64;

/* loaded from: classes2.dex */
public abstract class Hilt_AccessibilitySettingsPipActivity extends en0 implements c72 {
    private volatile C0009a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_AccessibilitySettingsPipActivity() {
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }

    private void _initHiltInternal() {
        addOnContextAvailableListener(new y64() { // from class: com.wispr.flowapp.activity.Hilt_AccessibilitySettingsPipActivity.1
            @Override // p000.y64
            public void onContextAvailable(Context context) {
                Hilt_AccessibilitySettingsPipActivity.this.inject();
            }
        });
    }

    private void initSavedStateHandleHolders() {
        m22764componentManager().m110b();
    }

    /* renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final C0009a8 m22764componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.componentManager;
    }

    public C0009a8 createComponentManager() {
        return new C0009a8(this);
    }

    @Override // p000.c72
    public final Object generatedComponent() {
        return m22764componentManager().generatedComponent();
    }

    @Override // p000.en0, p000.ib2
    public ip6 getDefaultViewModelProviderFactory() {
        return ra7.m18559A(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((AccessibilitySettingsPipActivity_GeneratedInjector) generatedComponent()).injectAccessibilitySettingsPipActivity((AccessibilitySettingsPipActivity) this);
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initSavedStateHandleHolders();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bi7 bi7Var = m22764componentManager().f206w;
        if (bi7Var != null) {
            bi7Var.f7779i = null;
        }
    }

    public Hilt_AccessibilitySettingsPipActivity(int i) {
        super(i);
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }
}

// ===== FILE: com/wispr/flowapp/activity/Hilt_MainActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.os.Bundle;
import p000.C0009a8;
import p000.bi7;
import p000.c72;
import p000.en0;
import p000.ip6;
import p000.ra7;
import p000.y64;

/* loaded from: classes2.dex */
public abstract class Hilt_MainActivity extends en0 implements c72 {
    private volatile C0009a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_MainActivity() {
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }

    private void _initHiltInternal() {
        addOnContextAvailableListener(new y64() { // from class: com.wispr.flowapp.activity.Hilt_MainActivity.1
            @Override // p000.y64
            public void onContextAvailable(Context context) {
                Hilt_MainActivity.this.inject();
            }
        });
    }

    private void initSavedStateHandleHolders() {
        m22765componentManager().m110b();
    }

    /* renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final C0009a8 m22765componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.componentManager;
    }

    public C0009a8 createComponentManager() {
        return new C0009a8(this);
    }

    @Override // p000.c72
    public final Object generatedComponent() {
        return m22765componentManager().generatedComponent();
    }

    @Override // p000.en0, p000.ib2
    public ip6 getDefaultViewModelProviderFactory() {
        return ra7.m18559A(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((MainActivity_GeneratedInjector) generatedComponent()).injectMainActivity((MainActivity) this);
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initSavedStateHandleHolders();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bi7 bi7Var = m22765componentManager().f206w;
        if (bi7Var != null) {
            bi7Var.f7779i = null;
        }
    }

    public Hilt_MainActivity(int i) {
        super(i);
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }
}

// ===== FILE: com/wispr/flowapp/activity/Hilt_PromptActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.os.Bundle;
import p000.C0009a8;
import p000.bi7;
import p000.c72;
import p000.ip6;
import p000.ra7;
import p000.y64;

/* loaded from: classes2.dex */
public abstract class Hilt_PromptActivity extends TranslucentSheetActivity implements c72 {
    private volatile C0009a8 componentManager;
    private final Object componentManagerLock = new Object();
    private boolean injected = false;

    public Hilt_PromptActivity() {
        _initHiltInternal();
    }

    private void _initHiltInternal() {
        addOnContextAvailableListener(new y64() { // from class: com.wispr.flowapp.activity.Hilt_PromptActivity.1
            @Override // p000.y64
            public void onContextAvailable(Context context) {
                Hilt_PromptActivity.this.inject();
            }
        });
    }

    private void initSavedStateHandleHolders() {
        m22766componentManager().m110b();
    }

    /* renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final C0009a8 m22766componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.componentManager;
    }

    public C0009a8 createComponentManager() {
        return new C0009a8(this);
    }

    @Override // p000.c72
    public final Object generatedComponent() {
        return m22766componentManager().generatedComponent();
    }

    @Override // p000.en0, p000.ib2
    public ip6 getDefaultViewModelProviderFactory() {
        return ra7.m18559A(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((PromptActivity_GeneratedInjector) generatedComponent()).injectPromptActivity((PromptActivity) this);
    }

    @Override // com.wispr.flowapp.activity.TranslucentSheetActivity, p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initSavedStateHandleHolders();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bi7 bi7Var = m22766componentManager().f206w;
        if (bi7Var != null) {
            bi7Var.f7779i = null;
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/Hilt_WordLimitSheetActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.os.Bundle;
import p000.C0009a8;
import p000.bi7;
import p000.c72;
import p000.ip6;
import p000.ra7;
import p000.y64;

/* loaded from: classes2.dex */
public abstract class Hilt_WordLimitSheetActivity extends TranslucentSheetActivity implements c72 {
    private volatile C0009a8 componentManager;
    private final Object componentManagerLock = new Object();
    private boolean injected = false;

    public Hilt_WordLimitSheetActivity() {
        _initHiltInternal();
    }

    private void _initHiltInternal() {
        addOnContextAvailableListener(new y64() { // from class: com.wispr.flowapp.activity.Hilt_WordLimitSheetActivity.1
            @Override // p000.y64
            public void onContextAvailable(Context context) {
                Hilt_WordLimitSheetActivity.this.inject();
            }
        });
    }

    private void initSavedStateHandleHolders() {
        m22767componentManager().m110b();
    }

    /* renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final C0009a8 m22767componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.componentManager;
    }

    public C0009a8 createComponentManager() {
        return new C0009a8(this);
    }

    @Override // p000.c72
    public final Object generatedComponent() {
        return m22767componentManager().generatedComponent();
    }

    @Override // p000.en0, p000.ib2
    public ip6 getDefaultViewModelProviderFactory() {
        return ra7.m18559A(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((WordLimitSheetActivity_GeneratedInjector) generatedComponent()).injectWordLimitSheetActivity((WordLimitSheetActivity) this);
    }

    @Override // com.wispr.flowapp.activity.TranslucentSheetActivity, p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initSavedStateHandleHolders();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bi7 bi7Var = m22767componentManager().f206w;
        if (bi7Var != null) {
            bi7Var.f7779i = null;
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/MainActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ThemeKt;
import com.wispr.flowapp.activity.AccessibilitySettingsPipActivity;
import com.wispr.flowapp.navigation.AppNavScreenKt;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.flowapp.navigation.PlanPageIntents;
import com.wispr.flowapp.navigation.PlanPageRequest;
import com.wispr.flowapp.notification.AccessibilityRecoveryNotifier;
import com.wispr.flowapp.service.BatteryOptimizationMonitorService;
import com.wispr.flowapp.service.FlowService;
import com.wispr.flowapp.service.OnboardingService;
import com.wispr.flowapp.util.ConfigurationCompat;
import com.wispr.flowapp.util.FontScaleTags;
import com.wispr.p010ui.auth.browser.AuthTabHost;
import com.wispr.p010ui.auth.browser.AuthTabResults;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.cj1;
import p000.e16;
import p000.en0;
import p000.f35;
import p000.fn0;
import p000.gp0;
import p000.gp6;
import p000.i13;
import p000.ip6;
import p000.lp6;
import p000.mk3;
import p000.nk3;
import p000.ok3;
import p000.tf6;
import p000.wy5;
import p000.xo0;
import p000.xw0;
import p000.y63;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\rJ'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001e\u0010\u0014J\u0019\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, m14736d2 = {"Lcom/wispr/flowapp/activity/MainActivity;", "Len0;", "Lcom/wispr/ui/auth/browser/AuthTabHost;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "restoredLaunch", "", "checkForDeepLink", "(Landroid/content/Intent;Z)V", "checkForReviewNotification", "(Landroid/content/Intent;)V", "checkForGhostUpdateAction", "checkForPlanPageRequest", "openAccessibilitySettingsWithPip", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "Landroid/net/Uri;", "url", "", "providerPackage", "redirectScheme", "launchAuthTab", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V", "outState", "onSaveInstanceState", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Lcom/wispr/flowapp/navigation/AppNavViewModel;", "appNavViewModel$delegate", "Ly63;", "getAppNavViewModel", "()Lcom/wispr/flowapp/navigation/AppNavViewModel;", "appNavViewModel", "Lcom/wispr/ui/auth/browser/AuthTabResults;", "authTabResults", "Lcom/wispr/ui/auth/browser/AuthTabResults;", "reviewNotificationHandled", "Z", "planPageNotificationHandled", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MainActivity extends Hilt_MainActivity implements AuthTabHost {

    @Deprecated
    public static final String KEY_PLAN_PAGE_HANDLED = "plan_page_notification_handled";

    @Deprecated
    public static final String KEY_REVIEW_HANDLED = "review_notification_handled";

    /* renamed from: appNavViewModel$delegate, reason: from kotlin metadata */
    private final y63 appNavViewModel;
    private final AuthTabResults authTabResults;
    private boolean planPageNotificationHandled;
    private boolean reviewNotificationHandled;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public MainActivity() {
        final Function0 function0 = null;
        this.appNavViewModel = new gp6(f35.f17688a.getOrCreateKotlinClass(AppNavViewModel.class), new Function0<lp6>() { // from class: com.wispr.flowapp.activity.MainActivity$special$$inlined$viewModels$default$2
            @Override // kotlin.jvm.functions.Function0
            public final lp6 invoke() {
                return en0.this.getViewModelStore();
            }
        }, new Function0<ip6>() { // from class: com.wispr.flowapp.activity.MainActivity$special$$inlined$viewModels$default$1
            @Override // kotlin.jvm.functions.Function0
            public final ip6 invoke() {
                return en0.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<xw0>() { // from class: com.wispr.flowapp.activity.MainActivity$special$$inlined$viewModels$default$3
            @Override // kotlin.jvm.functions.Function0
            public final xw0 invoke() {
                xw0 xw0Var;
                Function0 function02 = Function0.this;
                return (function02 == null || (xw0Var = (xw0) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : xw0Var;
            }
        });
        nk3 nk3Var = new nk3(0);
        nk3Var.f32458e = this;
        VarHandle.storeStoreFence();
        this.authTabResults = new AuthTabResults(this, nk3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authTabResults$lambda$0(MainActivity mainActivity, Uri uri) {
        uri.getClass();
        checkForDeepLink$default(mainActivity, new Intent("android.intent.action.VIEW", uri), false, 2, null);
        return Unit.f27308a;
    }

    private final void checkForDeepLink(Intent intent, boolean restoredLaunch) {
        getAppNavViewModel().handleDeepLink(intent, restoredLaunch);
    }

    public static /* synthetic */ void checkForDeepLink$default(MainActivity mainActivity, Intent intent, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mainActivity.checkForDeepLink(intent, z);
    }

    private final void checkForGhostUpdateAction(Intent intent) {
        if (intent.getBooleanExtra(AccessibilityRecoveryNotifier.EXTRA_START_IN_APP_UPDATE, false)) {
            getAppNavViewModel().onGhostUpdateActionTapped();
            intent.removeExtra(AccessibilityRecoveryNotifier.EXTRA_START_IN_APP_UPDATE);
        }
    }

    private final void checkForPlanPageRequest(Intent intent) {
        PlanPageIntents planPageIntents;
        PlanPageRequest fromIntent;
        if (this.planPageNotificationHandled || (fromIntent = (planPageIntents = PlanPageIntents.INSTANCE).fromIntent(intent, MonetizationViewModel.ENTRY_NOTIFICATION)) == null) {
            return;
        }
        getAppNavViewModel().onPlanPageRequested(fromIntent);
        this.planPageNotificationHandled = true;
        planPageIntents.clear(intent);
    }

    private final void checkForReviewNotification(Intent intent) {
        if (this.reviewNotificationHandled || !intent.getBooleanExtra(FlowService.EXTRA_SHOW_REVIEW_NUDGE, false)) {
            return;
        }
        getAppNavViewModel().onReviewNotificationTapped();
        this.reviewNotificationHandled = true;
        intent.removeExtra(FlowService.EXTRA_SHOW_REVIEW_NUDGE);
    }

    private final AppNavViewModel getAppNavViewModel() {
        return (AppNavViewModel) this.appNavViewModel.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(MainActivity mainActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            mk3 mk3Var = new mk3(i2);
            mk3Var.f31353e = mainActivity;
            VarHandle.storeStoreFence();
            ThemeKt.FlowAppTheme(false, false, i13.m12497E(1726748293, mk3Var, gp0Var), gp0Var, 390, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(MainActivity mainActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        int i3 = 1;
        int i4 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AppNavViewModel appNavViewModel = mainActivity.getAppNavViewModel();
            boolean m11836h = gp0Var.m11836h(mainActivity);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                ok3 ok3Var = new ok3(i2);
                ok3Var.f33521e = mainActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(ok3Var);
                obj = ok3Var;
            }
            Function0 function0 = (Function0) obj;
            boolean m11836h2 = gp0Var.m11836h(mainActivity);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h2 || m11815Q2 == tf6Var) {
                ok3 ok3Var2 = new ok3(i3);
                ok3Var2.f33521e = mainActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(ok3Var2);
                obj2 = ok3Var2;
            }
            Function0 function02 = (Function0) obj2;
            boolean m11836h3 = gp0Var.m11836h(mainActivity);
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11836h3 || m11815Q3 == tf6Var) {
                ok3 ok3Var3 = new ok3(i4);
                ok3Var3.f33521e = mainActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(ok3Var3);
                obj3 = ok3Var3;
            }
            Function0 function03 = (Function0) obj3;
            boolean m11836h4 = gp0Var.m11836h(mainActivity);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (m11836h4 || m11815Q4 == tf6Var) {
                ok3 ok3Var4 = new ok3(3);
                ok3Var4.f33521e = mainActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(ok3Var4);
                obj4 = ok3Var4;
            }
            Function0 function04 = (Function0) obj4;
            boolean m11836h5 = gp0Var.m11836h(mainActivity);
            Object m11815Q5 = gp0Var.m11815Q();
            Object obj5 = m11815Q5;
            if (m11836h5 || m11815Q5 == tf6Var) {
                nk3 nk3Var = new nk3(i3);
                nk3Var.f32458e = mainActivity;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(nk3Var);
                obj5 = nk3Var;
            }
            AppNavScreenKt.AppNavScreen(appNavViewModel, function0, function02, function03, function04, (Function1) obj5, gp0Var, AppNavViewModel.$stable, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$0$0(MainActivity mainActivity) {
        mainActivity.startService(new Intent(mainActivity, (Class<?>) OnboardingService.class));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0(MainActivity mainActivity) {
        mainActivity.openAccessibilitySettingsWithPip();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$2$0(MainActivity mainActivity) {
        mainActivity.startService(new Intent(mainActivity, (Class<?>) BatteryOptimizationMonitorService.class));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$3$0(MainActivity mainActivity) {
        mainActivity.stopService(new Intent(mainActivity, (Class<?>) BatteryOptimizationMonitorService.class));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$4$0(MainActivity mainActivity, boolean z) {
        Intent intent = new Intent(mainActivity, (Class<?>) FlowService.class);
        intent.setAction(z ? FlowService.ACTION_HIDE_FROM_ACTIVITY : FlowService.ACTION_SHOW);
        mainActivity.startService(intent);
        if (!z) {
            mainActivity.finish();
        }
        return Unit.f27308a;
    }

    private final void openAccessibilitySettingsWithPip() {
        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Opening dedicated accessibility PiP activity");
        startActivity(AccessibilitySettingsPipActivity.Companion.newIntent$default(AccessibilitySettingsPipActivity.INSTANCE, this, null, null, 6, null));
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Resources resources;
        Configuration configuration = new Configuration((newBase == null || (resources = newBase.getResources()) == null) ? null : resources.getConfiguration());
        float f = configuration.fontScale;
        ConfigurationCompat.clampFontScale(configuration);
        ConfigurationCompat.safelyResetFontWeightAdjustment(configuration);
        applyOverrideConfiguration(configuration);
        super.attachBaseContext(newBase);
        FontScaleTags.INSTANCE.tagActivity(f, configuration.fontScale);
    }

    @Override // com.wispr.p010ui.auth.browser.AuthTabHost
    public void launchAuthTab(Uri url, String providerPackage, String redirectScheme) {
        url.getClass();
        providerPackage.getClass();
        redirectScheme.getClass();
        this.authTabResults.launchAuthTab(url, providerPackage, redirectScheme);
    }

    @Override // com.wispr.flowapp.activity.Hilt_MainActivity, p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.reviewNotificationHandled = savedInstanceState != null ? savedInstanceState.getBoolean(KEY_REVIEW_HANDLED, false) : false;
        this.planPageNotificationHandled = savedInstanceState != null ? savedInstanceState.getBoolean(KEY_PLAN_PAGE_HANDLED, false) : false;
        int i = 6;
        cj1.m3099a(this, new e16(0, 0, 1, new wy5(i)), new e16(0, 0, 1, new wy5(i)));
        mk3 mk3Var = new mk3(1);
        mk3Var.f31353e = this;
        VarHandle.storeStoreFence();
        fn0.m11251a(this, new C0303a(true, 1784145280, mk3Var));
        getAppNavViewModel().onActivityCreated();
        Intent intent = getIntent();
        intent.getClass();
        checkForDeepLink(intent, savedInstanceState != null);
        Intent intent2 = getIntent();
        intent2.getClass();
        checkForReviewNotification(intent2);
        Intent intent3 = getIntent();
        intent3.getClass();
        checkForGhostUpdateAction(intent3);
        Intent intent4 = getIntent();
        intent4.getClass();
        checkForPlanPageRequest(intent4);
    }

    @Override // p000.en0, android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        AbstractC2387g.m11503y("#activity #auth? #onboard?: new intent received action=", intent.getAction(), KotlinExtensionKt.tag(this));
        this.reviewNotificationHandled = false;
        this.planPageNotificationHandled = false;
        checkForDeepLink$default(this, intent, false, 2, null);
        checkForReviewNotification(intent);
        checkForGhostUpdateAction(intent);
        checkForPlanPageRequest(intent);
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        outState.getClass();
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_REVIEW_HANDLED, this.reviewNotificationHandled);
        outState.putBoolean(KEY_PLAN_PAGE_HANDLED, this.planPageNotificationHandled);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/activity/MainActivity$Companion;", "", "<init>", "()V", "KEY_REVIEW_HANDLED", "", "KEY_PLAN_PAGE_HANDLED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/MainActivity_GeneratedInjector.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public interface MainActivity_GeneratedInjector {
    void injectMainActivity(MainActivity mainActivity);
}

// ===== FILE: com/wispr/flowapp/activity/PipAccessibilityDelayGate.java =====
package com.wispr.flowapp.activity;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.experiment.PerOemPipDelayConfig;
import com.wispr.data.experiment.PerOemPipDelayConfigKt;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import com.wispr.shared.analytics.RemoteConfigKeys;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\rÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/activity/PipAccessibilityDelayGate;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "Ljavax/inject/Inject;", "resolve", "Lcom/wispr/flowapp/activity/PipDelayResolution;", "isVideo", "", "Companion", "app", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PipAccessibilityDelayGate {
    public static final String DELAY_SOURCE_DEFAULT = "default";
    public static final String DELAY_SOURCE_PAYLOAD = "payload";
    private final AnalyticsInteractor analyticsInteractor;
    public static final int $stable = 8;

    public PipAccessibilityDelayGate(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
    }

    public final PipDelayResolution resolve(boolean isVideo) {
        String lowerCase = DeviceProtectionManager.INSTANCE.getManufacturer().name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        PerOemPipDelayConfig parsePerOemPipDelayConfig = PerOemPipDelayConfigKt.parsePerOemPipDelayConfig(this.analyticsInteractor.featureFlagPayload(RemoteConfigKeys.AndroidPipAccessibilityDelay.getKey()));
        return new PipDelayResolution(parsePerOemPipDelayConfig.resolve(lowerCase, isVideo), lowerCase, !Intrinsics.m14858c(parsePerOemPipDelayConfig, PerOemPipDelayConfig.INSTANCE.getDEFAULT()) ? DELAY_SOURCE_PAYLOAD : "default");
    }
}

// ===== FILE: com/wispr/flowapp/activity/PipAccessibilityDelayGate_Factory.java =====
package com.wispr.flowapp.activity;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PipAccessibilityDelayGate_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private PipAccessibilityDelayGate_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static PipAccessibilityDelayGate_Factory create(xw4 xw4Var) {
        return new PipAccessibilityDelayGate_Factory(xw4Var);
    }

    public static PipAccessibilityDelayGate newInstance(AnalyticsInteractor analyticsInteractor) {
        return new PipAccessibilityDelayGate(analyticsInteractor);
    }

    @Override // p000.yw4
    public PipAccessibilityDelayGate get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/activity/PipDelayResolution.java =====
package com.wispr.flowapp.activity;

import com.wispr.data.experiment.ResolvedPipDelays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/flowapp/activity/PipDelayResolution;", "", "delays", "Lcom/wispr/data/experiment/ResolvedPipDelays;", "oemGroup", "", "delaySource", "<init>", "(Lcom/wispr/data/experiment/ResolvedPipDelays;Ljava/lang/String;Ljava/lang/String;)V", "getDelays", "()Lcom/wispr/data/experiment/ResolvedPipDelays;", "getOemGroup", "()Ljava/lang/String;", "getDelaySource", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PipDelayResolution {
    public static final int $stable = 8;
    private final String delaySource;
    private final ResolvedPipDelays delays;
    private final String oemGroup;

    public PipDelayResolution(ResolvedPipDelays resolvedPipDelays, String str, String str2) {
        resolvedPipDelays.getClass();
        str.getClass();
        str2.getClass();
        this.delays = resolvedPipDelays;
        this.oemGroup = str;
        this.delaySource = str2;
    }

    public static /* synthetic */ PipDelayResolution copy$default(PipDelayResolution pipDelayResolution, ResolvedPipDelays resolvedPipDelays, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            resolvedPipDelays = pipDelayResolution.delays;
        }
        if ((i & 2) != 0) {
            str = pipDelayResolution.oemGroup;
        }
        if ((i & 4) != 0) {
            str2 = pipDelayResolution.delaySource;
        }
        return pipDelayResolution.copy(resolvedPipDelays, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final ResolvedPipDelays getDelays() {
        return this.delays;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOemGroup() {
        return this.oemGroup;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDelaySource() {
        return this.delaySource;
    }

    public final PipDelayResolution copy(ResolvedPipDelays delays, String oemGroup, String delaySource) {
        delays.getClass();
        oemGroup.getClass();
        delaySource.getClass();
        return new PipDelayResolution(delays, oemGroup, delaySource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipDelayResolution)) {
            return false;
        }
        PipDelayResolution pipDelayResolution = (PipDelayResolution) other;
        return Intrinsics.m14858c(this.delays, pipDelayResolution.delays) && Intrinsics.m14858c(this.oemGroup, pipDelayResolution.oemGroup) && Intrinsics.m14858c(this.delaySource, pipDelayResolution.delaySource);
    }

    public final String getDelaySource() {
        return this.delaySource;
    }

    public final ResolvedPipDelays getDelays() {
        return this.delays;
    }

    public final String getOemGroup() {
        return this.oemGroup;
    }

    public int hashCode() {
        return this.delaySource.hashCode() + xp5.m20974f(this.delays.hashCode() * 31, this.oemGroup, 31);
    }

    public String toString() {
        ResolvedPipDelays resolvedPipDelays = this.delays;
        String str = this.oemGroup;
        String str2 = this.delaySource;
        StringBuilder sb = new StringBuilder("PipDelayResolution(delays=");
        sb.append(resolvedPipDelays);
        sb.append(", oemGroup=");
        sb.append(str);
        sb.append(", delaySource=");
        return db0.m9165o(sb, str2, ")");
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.OverlayBottomSheetKt;
import com.wispr.flowapp.R;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.view.ErrorCard;
import com.wispr.p010ui.view.NonErrorCardComposableKt;
import com.wispr.shared.analytics.MicPermissionSurface;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2441hg;
import p000.C3793vf;
import p000.av4;
import p000.cd4;
import p000.ec4;
import p000.en0;
import p000.f35;
import p000.fn0;
import p000.gp0;
import p000.gp6;
import p000.h76;
import p000.i13;
import p000.ip6;
import p000.lp6;
import p000.nf4;
import p000.qa7;
import p000.rl0;
import p000.t05;
import p000.uc0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.xw0;
import p000.y13;
import p000.y63;
import p000.yo0;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/flowapp/activity/PromptActivity;", "Lcom/wispr/flowapp/activity/TranslucentSheetActivity;", "<init>", "()V", "Lkotlin/Function0;", "", "onDismiss", "onGoToSettings", "MicPermissionSheet", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/wispr/flowapp/activity/PromptViewModel;", "viewModel$delegate", "Ly63;", "getViewModel", "()Lcom/wispr/flowapp/activity/PromptViewModel;", "viewModel", "", "getSurface", "()Ljava/lang/String;", "surface", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PromptActivity extends Hilt_PromptActivity {
    public static final int $stable = TranslucentSheetActivity.$stable;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final y63 viewModel;

    public PromptActivity() {
        final Function0 function0 = null;
        this.viewModel = new gp6(f35.f17688a.getOrCreateKotlinClass(PromptViewModel.class), new Function0<lp6>() { // from class: com.wispr.flowapp.activity.PromptActivity$special$$inlined$viewModels$default$2
            @Override // kotlin.jvm.functions.Function0
            public final lp6 invoke() {
                return en0.this.get_viewModelStore();
            }
        }, new Function0<ip6>() { // from class: com.wispr.flowapp.activity.PromptActivity$special$$inlined$viewModels$default$1
            @Override // kotlin.jvm.functions.Function0
            public final ip6 invoke() {
                return en0.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<xw0>() { // from class: com.wispr.flowapp.activity.PromptActivity$special$$inlined$viewModels$default$3
            @Override // kotlin.jvm.functions.Function0
            public final xw0 invoke() {
                xw0 xw0Var;
                Function0 function02 = Function0.this;
                return (function02 == null || (xw0Var = (xw0) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : xw0Var;
            }
        });
    }

    private final void MicPermissionSheet(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        cd4 cd4Var;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(761014701);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? gp0Var.m11832f(this) : gp0Var.m11836h(this) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            Resources resources = getResources();
            boolean m11832f = gp0Var.m11832f(resources);
            Object m11815Q = gp0Var.m11815Q();
            if (m11832f || m11815Q == xo0.f42596a) {
                PromptViewModel viewModel = getViewModel();
                resources.getClass();
                m11815Q = viewModel.createMicPermissionErrorCard(resources, function02);
                gp0Var.m11851o0(m11815Q);
            }
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.dismiss_content_description);
            String m20884w2 = xe4.m20884w(gp0Var, R.string.mic_prompt_sheet_title);
            cd4Var = PromptActivityKt.SheetContentPadding;
            uc0 uc0Var = new uc0(14);
            uc0Var.f39393e = (ErrorCard.MicPermissionErrorMissingCard) m11815Q;
            VarHandle.storeStoreFence();
            OverlayBottomSheetKt.m22750OverlayBottomSheet1YH7lEI(function0, m20884w, null, m20884w2, null, 0L, cd4Var, i13.m12497E(339682821, uc0Var, gp0Var), gp0Var, (i2 & 14) | 14155776, 52);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(17);
            c3793vf.f40340v = this;
            c3793vf.f40341w = function0;
            c3793vf.f40338e = function02;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MicPermissionSheet$lambda$1(ErrorCard.MicPermissionErrorMissingCard micPermissionErrorMissingCard, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(xe4.m20884w(gp0Var, R.string.mic_prompt_sheet_title), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, 0, 0, 131070);
            DpSize dpSize = DpSize.INSTANCE;
            float m22706getExtraLargeD9Ej5fM = dpSize.m22706getExtraLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, m22706getExtraLargeD9Ej5fM));
            NonErrorCardComposableKt.m22894NonErrorCardComposableSP1uraA(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), micPermissionErrorMissingCard.getTitle(), micPermissionErrorMissingCard.getDescription(), micPermissionErrorMissingCard.getButtonLabel(), 0L, micPermissionErrorMissingCard.getTitleStyle(), micPermissionErrorMissingCard.getTitleFontWeight(), micPermissionErrorMissingCard.getDescriptionStyle(), micPermissionErrorMissingCard.getButtonTextStyle(), micPermissionErrorMissingCard.getContentPadding(), micPermissionErrorMissingCard.getOuterHorizontalPadding(), null, micPermissionErrorMissingCard.getOnButtonClick(), gp0Var, 0, 0, 2064);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MicPermissionSheet$lambda$2(PromptActivity promptActivity, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        promptActivity.MicPermissionSheet(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private final String getSurface() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra(MicPermissionSurface.EXTRA_SURFACE)) == null) ? MicPermissionSurface.BUBBLE_TAP : stringExtra;
    }

    private final PromptViewModel getViewModel() {
        return (PromptViewModel) this.viewModel.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(PromptActivity promptActivity) {
        promptActivity.getViewModel().onDismissed(promptActivity.getSurface());
        promptActivity.finishWithoutAnimation();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(PromptActivity promptActivity) {
        promptActivity.getViewModel().onGoToSettingsTapped(promptActivity.getSurface());
        promptActivity.getViewModel().openAppSettings();
        promptActivity.finishWithoutAnimation();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(PromptActivity promptActivity, Function0 function0, Function0 function02, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            C2441hg c2441hg = new C2441hg(12);
            c2441hg.f20535e = promptActivity;
            c2441hg.f20537v = function0;
            c2441hg.f20536i = function02;
            VarHandle.storeStoreFence();
            ThemeKt.FlowAppTheme(false, false, i13.m12497E(-1548962203, c2441hg, gp0Var), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2$0(PromptActivity promptActivity, Function0 function0, Function0 function02, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            promptActivity.MicPermissionSheet(function0, function02, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    @Override // com.wispr.flowapp.activity.Hilt_PromptActivity, com.wispr.flowapp.activity.TranslucentSheetActivity, p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            getViewModel().onSheetShown(getSurface());
        }
        av4 av4Var = new av4(0);
        av4Var.f7222e = this;
        VarHandle.storeStoreFence();
        av4 av4Var2 = new av4(1);
        av4Var2.f7222e = this;
        VarHandle.storeStoreFence();
        C2441hg c2441hg = new C2441hg(13);
        c2441hg.f20535e = this;
        c2441hg.f20537v = av4Var;
        c2441hg.f20536i = av4Var2;
        VarHandle.storeStoreFence();
        fn0.m11251a(this, new C0303a(true, 1582469088, c2441hg));
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptActivityKt.java =====
package com.wispr.flowapp.activity;

import kotlin.Metadata;
import p000.cd4;
import p000.gd4;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m14736d2 = {"Lcd4;", "SheetContentPadding", "Lcd4;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PromptActivityKt {
    private static final cd4 SheetContentPadding = new gd4(0.0f, 0.0f, 0.0f, 0.0f);
}

// ===== FILE: com/wispr/flowapp/activity/PromptActivity_GeneratedInjector.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public interface PromptActivity_GeneratedInjector {
    void injectPromptActivity(PromptActivity promptActivity);
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.flowapp.R;
import com.wispr.flowapp.sentry.MicPermissionSheetTelemetry;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.ErrorCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2443hi;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 ¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/activity/PromptViewModel;", "Ldp6;", "Landroid/content/Context;", "context", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Landroid/content/Context;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "stage", "surface", "", "emitStage", "(Ljava/lang/String;Ljava/lang/String;)V", "", "telemetryEnabled", "()Z", "Landroid/content/res/Resources;", "resources", "Lkotlin/Function0;", "onButtonClick", "Lcom/wispr/ui/view/ErrorCard$MicPermissionErrorMissingCard;", "createMicPermissionErrorCard", "(Landroid/content/res/Resources;Lkotlin/jvm/functions/Function0;)Lcom/wispr/ui/view/ErrorCard$MicPermissionErrorMissingCard;", "onSheetShown", "(Ljava/lang/String;)V", "onDismissed", "onGoToSettingsTapped", "openAppSettings", "()V", "Landroid/content/Context;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Ljava/lang/Boolean;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PromptViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final Context context;
    private Boolean telemetryEnabled;

    public PromptViewModel(Context context, AnalyticsInteractor analyticsInteractor) {
        context.getClass();
        analyticsInteractor.getClass();
        this.context = context;
        this.analyticsInteractor = analyticsInteractor;
    }

    private final void emitStage(String stage, String surface) {
        if (telemetryEnabled()) {
            MicPermissionSheetTelemetry.INSTANCE.emit(stage, surface);
        }
    }

    private final boolean telemetryEnabled() {
        Boolean bool = this.telemetryEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean isMicPermissionSheetTelemetryEnabled = this.analyticsInteractor.isMicPermissionSheetTelemetryEnabled();
        this.telemetryEnabled = Boolean.valueOf(isMicPermissionSheetTelemetryEnabled);
        return isMicPermissionSheetTelemetryEnabled;
    }

    public final ErrorCard.MicPermissionErrorMissingCard createMicPermissionErrorCard(Resources resources, Function0<Unit> onButtonClick) {
        resources.getClass();
        onButtonClick.getClass();
        String string = resources.getString(R.string.mic_prompt_card_title);
        string.getClass();
        C2443hi c2443hi = new C2443hi(string);
        String string2 = resources.getString(R.string.mic_prompt_card_description);
        string2.getClass();
        C2443hi c2443hi2 = new C2443hi(string2);
        String string3 = resources.getString(R.string.mic_prompt_go_to_settings);
        string3.getClass();
        return new ErrorCard.MicPermissionErrorMissingCard(c2443hi, c2443hi2, string3, onButtonClick);
    }

    public final void onDismissed(String surface) {
        surface.getClass();
        emitStage(MicPermissionSheetTelemetry.Stage.DISMISSED, surface);
    }

    public final void onGoToSettingsTapped(String surface) {
        surface.getClass();
        emitStage(MicPermissionSheetTelemetry.Stage.CTA_TAPPED, surface);
    }

    public final void onSheetShown(String surface) {
        surface.getClass();
        emitStage(MicPermissionSheetTelemetry.Stage.VIEWED, surface);
    }

    public final void openAppSettings() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.context.getPackageName(), null));
        intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
        this.context.startActivity(intent);
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel_Factory.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PromptViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 contextProvider;

    private PromptViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.contextProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static PromptViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new PromptViewModel_Factory(xw4Var, xw4Var2);
    }

    public static PromptViewModel newInstance(Context context, AnalyticsInteractor analyticsInteractor) {
        return new PromptViewModel(context, analyticsInteractor);
    }

    @Override // p000.yw4
    public PromptViewModel get() {
        return newInstance((Context) this.contextProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel_HiltModules.java =====
package com.wispr.flowapp.activity;

import p000.dp6;

/* loaded from: classes2.dex */
public final class PromptViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(PromptViewModel promptViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private PromptViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public final class PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static PromptViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.PromptViewModel";
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.flowapp.activity;

import com.wispr.flowapp.activity.PromptViewModel_HiltModules;
import p000.xw4;

/* loaded from: classes2.dex */
public final class PromptViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {

    public static final class InstanceHolder {
        static final PromptViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new PromptViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static PromptViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return PromptViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/flowapp/activity/PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public final class PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static PromptViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.PromptViewModel";
}

// ===== FILE: com/wispr/flowapp/activity/SpeechPermissionActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.shared.analytics.MicPermissionSurface;
import com.wispr.shared.permission.MicPermissionGate;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import p000.AbstractC2396g8;
import p000.AbstractC3388l8;
import p000.C3226k8;
import p000.C3709t8;
import p000.en0;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/activity/SpeechPermissionActivity;", "Len0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "requestedAtMs", "J", "Ll8;", "", "launcher", "Ll8;", "getSurface", "()Ljava/lang/String;", "surface", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SpeechPermissionActivity extends en0 {
    public static final int $stable = 8;
    private final AbstractC3388l8 launcher;
    private long requestedAtMs;

    public SpeechPermissionActivity() {
        AbstractC2396g8 c3226k8 = new C3226k8(false);
        C3709t8 c3709t8 = new C3709t8(29);
        c3709t8.f38328e = this;
        VarHandle.storeStoreFence();
        this.launcher = registerForActivityResult(c3226k8, c3709t8);
    }

    private final String getSurface() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra(MicPermissionSurface.EXTRA_SURFACE)) == null) ? MicPermissionSurface.BUBBLE_TAP : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launcher$lambda$0(SpeechPermissionActivity speechPermissionActivity, boolean z) {
        if (!z) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - speechPermissionActivity.requestedAtMs;
            if (MicPermissionGate.INSTANCE.isUnpromptableAfterDenial(speechPermissionActivity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO"), elapsedRealtime)) {
                speechPermissionActivity.startActivity(new Intent(speechPermissionActivity, (Class<?>) PromptActivity.class).putExtra(MicPermissionSurface.EXTRA_SURFACE, speechPermissionActivity.getSurface()).addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK));
            }
        }
        speechPermissionActivity.finish();
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (ContextExtensionKt.hasMicPermission(this)) {
            finish();
        } else {
            this.requestedAtMs = SystemClock.elapsedRealtime();
            this.launcher.mo11991a("android.permission.RECORD_AUDIO");
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/TranslucentSheetActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import com.wispr.flowapp.util.ConfigurationCompat;
import com.wispr.flowapp.util.FontScaleTags;
import kotlin.Metadata;
import p000.en0;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/activity/TranslucentSheetActivity;", "Len0;", "<init>", "()V", "", "overridePendingTransitionCompat", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finishWithoutAnimation", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public abstract class TranslucentSheetActivity extends en0 {
    public static final int $stable = 8;

    private final void overridePendingTransitionCompat() {
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Resources resources;
        Configuration configuration = new Configuration((newBase == null || (resources = newBase.getResources()) == null) ? null : resources.getConfiguration());
        float f = configuration.fontScale;
        ConfigurationCompat.clampFontScale(configuration);
        ConfigurationCompat.safelyResetFontWeightAdjustment(configuration);
        applyOverrideConfiguration(configuration);
        super.attachBaseContext(newBase);
        FontScaleTags.INSTANCE.tagActivity(f, configuration.fontScale);
    }

    public final void finishWithoutAnimation() {
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
            finish();
        } else {
            finish();
            overridePendingTransitionCompat();
        }
    }

    @Override // p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransitionCompat();
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetActivity$onCreate$1.java =====
package com.wispr.flowapp.activity;

import androidx.lifecycle.AbstractC0517u;
import androidx.lifecycle.Lifecycle;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1", m19201f = "WordLimitSheetActivity.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_ARMENIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitSheetActivity$onCreate$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitSheetActivity this$0;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1", m19201f = "WordLimitSheetActivity.kt", m19202l = {60}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1 */
    public static final class C18241 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
        int label;
        final /* synthetic */ WordLimitSheetActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18241(WordLimitSheetActivity wordLimitSheetActivity, nv0<? super C18241> nv0Var) {
            super(2, nv0Var);
            this.this$0 = wordLimitSheetActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
            return new C18241(this.this$0, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
            return ((C18241) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.label;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutableStateFlow = this.this$0.args;
                ChannelFlowTransformLatest m15457I = FlowKt.m15457I(FlowKt.m15475r(mutableStateFlow), new C1823xa6923ae2(null, this.this$0));
                final WordLimitSheetActivity wordLimitSheetActivity = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.activity.WordLimitSheetActivity.onCreate.1.1.2
                    public final Object emit(Unit unit, nv0<? super Unit> nv0Var) {
                        WordLimitSheetActivity.this.finishWithoutAnimation();
                        return Unit.f27308a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                        return emit((Unit) obj2, (nv0<? super Unit>) nv0Var);
                    }
                };
                this.label = 1;
                if (m15457I.collect(flowCollector, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitSheetActivity$onCreate$1(WordLimitSheetActivity wordLimitSheetActivity, nv0<? super WordLimitSheetActivity$onCreate$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitSheetActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitSheetActivity$onCreate$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitSheetActivity$onCreate$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            WordLimitSheetActivity wordLimitSheetActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.f5617v;
            C18241 c18241 = new C18241(wordLimitSheetActivity, null);
            this.label = 1;
            if (AbstractC0517u.m1680a(wordLimitSheetActivity, state, c18241, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetActivity.java =====
package com.wispr.flowapp.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.AbstractC0510n;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.ThemeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.flowapp.navigation.PlanPageIntents;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.wordlimit.WordLimitCopy;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.en0;
import p000.f35;
import p000.fn0;
import p000.gp0;
import p000.gp6;
import p000.hv6;
import p000.i13;
import p000.ip6;
import p000.iv6;
import p000.lp6;
import p000.tf6;
import p000.xo0;
import p000.xw0;
import p000.y63;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/flowapp/activity/WordLimitSheetActivity;", "Lcom/wispr/flowapp/activity/TranslucentSheetActivity;", "<init>", "()V", "Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;", "shown", "", "report", "", "show", "(Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/wispr/flowapp/activity/WordLimitSheetViewModel;", "viewModel$delegate", "Ly63;", "getViewModel", "()Lcom/wispr/flowapp/activity/WordLimitSheetViewModel;", "viewModel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "args", "Lkotlinx/coroutines/flow/MutableStateFlow;", "current", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitSheetActivity extends Hilt_WordLimitSheetActivity {
    public static final int $stable = TranslucentSheetActivity.$stable;
    private final MutableStateFlow<WordLimitSheetLaunch.Args> args = StateFlowKt.m15518a(null);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final y63 viewModel;

    public WordLimitSheetActivity() {
        final Function0 function0 = null;
        this.viewModel = new gp6(f35.f17688a.getOrCreateKotlinClass(WordLimitSheetViewModel.class), new Function0<lp6>() { // from class: com.wispr.flowapp.activity.WordLimitSheetActivity$special$$inlined$viewModels$default$2
            @Override // kotlin.jvm.functions.Function0
            public final lp6 invoke() {
                return en0.this.get_viewModelStore();
            }
        }, new Function0<ip6>() { // from class: com.wispr.flowapp.activity.WordLimitSheetActivity$special$$inlined$viewModels$default$1
            @Override // kotlin.jvm.functions.Function0
            public final ip6 invoke() {
                return en0.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<xw0>() { // from class: com.wispr.flowapp.activity.WordLimitSheetActivity$special$$inlined$viewModels$default$3
            @Override // kotlin.jvm.functions.Function0
            public final xw0 invoke() {
                xw0 xw0Var;
                Function0 function02 = Function0.this;
                return (function02 == null || (xw0Var = (xw0) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : xw0Var;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WordLimitSheetViewModel getViewModel() {
        return (WordLimitSheetViewModel) this.viewModel.getF27288d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(WordLimitSheetActivity wordLimitSheetActivity, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            iv6 iv6Var = new iv6(i2);
            iv6Var.f25144e = wordLimitSheetActivity;
            VarHandle.storeStoreFence();
            ThemeKt.FlowAppTheme(false, false, i13.m12497E(-2087379547, iv6Var, gp0Var), gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(WordLimitSheetActivity wordLimitSheetActivity, yo0 yo0Var, int i) {
        int i2 = 1;
        int i3 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WordLimitSheetLaunch.Args onCreate$lambda$0$0$0 = onCreate$lambda$0$0$0(AbstractC0498a.m1665b(wordLimitSheetActivity.args, gp0Var, 0));
            if (onCreate$lambda$0$0$0 == null) {
                gp0Var.m11831e0(1707512776);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1707512777);
                boolean m11836h = gp0Var.m11836h(wordLimitSheetActivity) | gp0Var.m11836h(onCreate$lambda$0$0$0);
                Object m11815Q = gp0Var.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (m11836h || m11815Q == tf6Var) {
                    hv6 hv6Var = new hv6(i3);
                    hv6Var.f20951e = wordLimitSheetActivity;
                    hv6Var.f20952i = onCreate$lambda$0$0$0;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(hv6Var);
                    obj = hv6Var;
                }
                Function0 function0 = (Function0) obj;
                boolean m11836h2 = gp0Var.m11836h(wordLimitSheetActivity) | gp0Var.m11836h(onCreate$lambda$0$0$0);
                Object m11815Q2 = gp0Var.m11815Q();
                Object obj2 = m11815Q2;
                if (m11836h2 || m11815Q2 == tf6Var) {
                    hv6 hv6Var2 = new hv6(i2);
                    hv6Var2.f20951e = wordLimitSheetActivity;
                    hv6Var2.f20952i = onCreate$lambda$0$0$0;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(hv6Var2);
                    obj2 = hv6Var2;
                }
                WordLimitSheetActivityKt.WordLimitSheet(onCreate$lambda$0$0$0, function0, (Function0) obj2, gp0Var, WordLimitSheetLaunch.Args.$stable);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    private static final WordLimitSheetLaunch.Args onCreate$lambda$0$0$0(zt5 zt5Var) {
        return (WordLimitSheetLaunch.Args) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0(WordLimitSheetActivity wordLimitSheetActivity, WordLimitSheetLaunch.Args args) {
        wordLimitSheetActivity.getViewModel().onCtaTapped(args.getKind());
        wordLimitSheetActivity.startActivity(PlanPageIntents.INSTANCE.openPlanPage(wordLimitSheetActivity, MonetizationViewModel.ENTRY_BUBBLE_MODAL, true));
        wordLimitSheetActivity.finishWithoutAnimation();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$1$0(WordLimitSheetActivity wordLimitSheetActivity, WordLimitSheetLaunch.Args args) {
        wordLimitSheetActivity.getViewModel().onDismissed(args.getKind());
        wordLimitSheetActivity.finishWithoutAnimation();
        return Unit.f27308a;
    }

    private final void show(WordLimitSheetLaunch.Args shown, boolean report) {
        WordLimitCopy resolveCopy;
        this.args.setValue(shown);
        Resources resources = getResources();
        resources.getClass();
        resolveCopy = WordLimitSheetActivityKt.resolveCopy(resources, shown);
        setTitle(resolveCopy.getTitle());
        if (report) {
            getViewModel().onShown(shown.getKind());
        }
    }

    @Override // com.wispr.flowapp.activity.Hilt_WordLimitSheetActivity, com.wispr.flowapp.activity.TranslucentSheetActivity, p000.en0, p000.dn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WordLimitSheetLaunch wordLimitSheetLaunch = WordLimitSheetLaunch.INSTANCE;
        Intent intent = getIntent();
        WordLimitSheetLaunch.Args fromExtras = wordLimitSheetLaunch.fromExtras(intent != null ? intent.getExtras() : null);
        if (fromExtras == null) {
            finishWithoutAnimation();
            return;
        }
        int i = 1;
        show(fromExtras, savedInstanceState == null);
        BuildersKt.m15240d(AbstractC0510n.m1669a(this), null, null, new WordLimitSheetActivity$onCreate$1(this, null), 3);
        iv6 iv6Var = new iv6(i);
        iv6Var.f25144e = this;
        VarHandle.storeStoreFence();
        fn0.m11251a(this, new C0303a(true, 319201568, iv6Var));
    }

    @Override // p000.en0, android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        WordLimitSheetLaunch.Args fromExtras = WordLimitSheetLaunch.INSTANCE.fromExtras(intent.getExtras());
        if (fromExtras == null || fromExtras.equals(this.args.getValue())) {
            return;
        }
        show(fromExtras, true);
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetActivityKt.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p001ui.platform.AbstractC0415g;
import com.wispr.design.components.OverlayBottomSheetKt;
import com.wispr.design.components.WordLimitSheetContentKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.payment.wordlimit.WordLimitCopy;
import com.wispr.p010ui.payment.wordlimit.WordLimitCopyKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3724tn;
import p000.C3793vf;
import p000.ec4;
import p000.gp0;
import p000.i13;
import p000.rl0;
import p000.t05;
import p000.xe4;
import p000.xo0;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m14736d2 = {"Landroid/content/res/Resources;", "resources", "Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;", "args", "Lcom/wispr/ui/payment/wordlimit/WordLimitCopy;", "resolveCopy", "(Landroid/content/res/Resources;Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;)Lcom/wispr/ui/payment/wordlimit/WordLimitCopy;", "Lkotlin/Function0;", "", "onCta", "onDismiss", "WordLimitSheet", "(Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitSheetActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void WordLimitSheet(WordLimitSheetLaunch.Args args, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1199151054);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(args) : gp0Var.m11836h(args) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        boolean z = false;
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            Resources resources = ((Context) gp0Var.m11840j(AbstractC0415g.f4837b)).getResources();
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var.m11832f(args))) {
                z = true;
            }
            boolean m11832f = gp0Var.m11832f(resources) | z;
            Object m11815Q = gp0Var.m11815Q();
            if (m11832f || m11815Q == xo0.f42596a) {
                resources.getClass();
                m11815Q = resolveCopy(resources, args);
                gp0Var.m11851o0(m11815Q);
            }
            WordLimitCopy wordLimitCopy = (WordLimitCopy) m11815Q;
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.dismiss_content_description);
            String title = wordLimitCopy.getTitle();
            String str = args.getKind().getShowsClose() ? m20884w : null;
            C3724tn c3724tn = new C3724tn(12);
            c3724tn.f38727e = wordLimitCopy;
            c3724tn.f38728i = function0;
            VarHandle.storeStoreFence();
            OverlayBottomSheetKt.m22750OverlayBottomSheet1YH7lEI(function02, m20884w, null, title, str, 0L, null, i13.m12497E(293546122, c3724tn, gp0Var), gp0Var, ((i2 >> 6) & 14) | 12582912, 100);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(24);
            c3793vf.f40340v = args;
            c3793vf.f40341w = function0;
            c3793vf.f40338e = function02;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WordLimitSheet$lambda$1(WordLimitCopy wordLimitCopy, Function0 function0, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            WordLimitSheetContentKt.m22759WordLimitSheetContentRFMEUTM(wordLimitCopy.getTitle(), wordLimitCopy.getBody(), wordLimitCopy.getCtaLabel(), function0, null, xe4.m20884w(gp0Var, C1966R.string.word_limit_sheet_glyph), 0L, gp0Var, 0, 80);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WordLimitSheet$lambda$2(WordLimitSheetLaunch.Args args, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        WordLimitSheet(args, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WordLimitCopy resolveCopy(Resources resources, WordLimitSheetLaunch.Args args) {
        return WordLimitCopyKt.resolveWordLimitCopy(resources, args.getKind());
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetActivity_GeneratedInjector.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public interface WordLimitSheetActivity_GeneratedInjector {
    void injectWordLimitSheetActivity(WordLimitSheetActivity wordLimitSheetActivity);
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetLaunch.java =====
package com.wispr.flowapp.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.util.FlowLoggerKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u0013J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/activity/WordLimitSheetLaunch;", "", "<init>", "()V", "EXTRA_KIND", "", "EXTRA_WORDS", "FLAGS", "", "extras", "", "kind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "fromValues", "Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;", "kindName", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;", "fromExtras", "Landroid/os/Bundle;", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "launch", "", "Args", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitSheetLaunch {
    public static final int $stable = 0;
    public static final String EXTRA_KIND = "extra_word_limit_sheet_kind";
    public static final String EXTRA_WORDS = "extra_word_limit_sheet_words";
    public static final int FLAGS = 805306368;
    public static final WordLimitSheetLaunch INSTANCE = new WordLimitSheetLaunch();

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/activity/WordLimitSheetLaunch$Args;", "", "kind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "", "<init>", "(Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;I)V", "getKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getWords", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Args {
        public static final int $stable = 0;
        private final WordLimitSheetKind kind;
        private final int words;

        public Args(WordLimitSheetKind wordLimitSheetKind, int i) {
            wordLimitSheetKind.getClass();
            this.kind = wordLimitSheetKind;
            this.words = i;
        }

        public static /* synthetic */ Args copy$default(Args args, WordLimitSheetKind wordLimitSheetKind, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wordLimitSheetKind = args.kind;
            }
            if ((i2 & 2) != 0) {
                i = args.words;
            }
            return args.copy(wordLimitSheetKind, i);
        }

        /* renamed from: component1, reason: from getter */
        public final WordLimitSheetKind getKind() {
            return this.kind;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWords() {
            return this.words;
        }

        public final Args copy(WordLimitSheetKind kind, int words) {
            kind.getClass();
            return new Args(kind, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Args)) {
                return false;
            }
            Args args = (Args) other;
            return this.kind == args.kind && this.words == args.words;
        }

        public final WordLimitSheetKind getKind() {
            return this.kind;
        }

        public final int getWords() {
            return this.words;
        }

        public int hashCode() {
            return Integer.hashCode(this.words) + (this.kind.hashCode() * 31);
        }

        public String toString() {
            return "Args(kind=" + this.kind + ", words=" + this.words + ")";
        }
    }

    private WordLimitSheetLaunch() {
    }

    public final Map<String, Object> extras(WordLimitSheetKind kind, int words) {
        kind.getClass();
        return C3248c.m14838f(new Pair(EXTRA_KIND, kind.getWireName()), new Pair(EXTRA_WORDS, Integer.valueOf(words)));
    }

    public final Args fromExtras(Bundle extras) {
        Integer num = null;
        String string = extras != null ? extras.getString(EXTRA_KIND) : null;
        if (extras != null) {
            Integer valueOf = Integer.valueOf(extras.getInt(EXTRA_WORDS, -1));
            if (valueOf.intValue() >= 0) {
                num = valueOf;
            }
        }
        return fromValues(string, num);
    }

    public final Args fromValues(String kindName, Integer words) {
        WordLimitSheetKind fromWireName = WordLimitSheetKind.INSTANCE.fromWireName(kindName);
        if (fromWireName == null || words == null || words.intValue() < 0) {
            return null;
        }
        return new Args(fromWireName, words.intValue());
    }

    public final Intent intent(Context context, WordLimitSheetKind kind, int words) {
        context.getClass();
        kind.getClass();
        Intent addFlags = new Intent(context, (Class<?>) WordLimitSheetActivity.class).putExtra(EXTRA_KIND, kind.getWireName()).putExtra(EXTRA_WORDS, words).addFlags(FLAGS);
        addFlags.getClass();
        return addFlags;
    }

    public final boolean launch(Context context, WordLimitSheetKind kind, int words) {
        context.getClass();
        kind.getClass();
        try {
            context.startActivity(intent(context, kind, words));
            return true;
        } catch (Exception e) {
            FlowLoggerKt.logw("WordLimitSheetLaunch", "Word-limit sheet launch failed for " + kind.name(), (Throwable) e);
            return false;
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetLaunchKt.java =====
package com.wispr.flowapp.activity;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0002"}, m14736d2 = {"TAG", "", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitSheetLaunchKt {
    private static final String TAG = "WordLimitSheetLaunch";
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1.java =====
package com.wispr.flowapp.activity;

import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.payment.wordlimit.WordLimitState;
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
public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1 implements Flow<WordLimitState> {
    final /* synthetic */ WordLimitSheetKind $kind$inlined;
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1", m19201f = "WordLimitSheetViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1 */
    public static final class C18251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18251(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2 */
    public static final class C18262<T> implements FlowCollector {
        final /* synthetic */ WordLimitSheetKind $kind$inlined;
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2", m19201f = "WordLimitSheetViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C18262.this.emit(null, this);
            }
        }

        public C18262(FlowCollector flowCollector, WordLimitSheetKind wordLimitSheetKind) {
            this.$this_unsafeFlow = flowCollector;
            this.$kind$inlined = wordLimitSheetKind;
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
                        if (!this.$kind$inlined.stillApplies((WordLimitState) obj)) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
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

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1(Flow flow, WordLimitSheetKind wordLimitSheetKind) {
        this.$this_unsafeTransform$inlined = flow;
        this.$kind$inlined = wordLimitSheetKind;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C18251 c18251;
        int i;
        if (nv0Var instanceof C18251) {
            c18251 = (C18251) nv0Var;
            int i2 = c18251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c18251.label = i2 - Integer.MIN_VALUE;
                Object obj = c18251.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c18251.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C18262 c18262 = new C18262(flowCollector, this.$kind$inlined);
                    c18251.L$0 = null;
                    c18251.L$1 = null;
                    c18251.L$2 = null;
                    c18251.label = 1;
                    if (flow.collect(c18262, c18251) == coroutineSingletons) {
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
        c18251 = new C18251(nv0Var);
        Object obj2 = c18251.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c18251.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2.java =====
package com.wispr.flowapp.activity;

import com.wispr.transcription.DictationStatus;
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
public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2 implements Flow<DictationStatus> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2", m19201f = "WordLimitSheetViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1 */
    public static final class C18271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18271(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2 */
    public static final class C18282<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2", m19201f = "WordLimitSheetViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1, reason: invalid class name */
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
                return C18282.this.emit(null, this);
            }
        }

        public C18282(FlowCollector flowCollector) {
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
                        if (((DictationStatus) obj).isActive()) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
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

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C18271 c18271;
        int i;
        if (nv0Var instanceof C18271) {
            c18271 = (C18271) nv0Var;
            int i2 = c18271.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c18271.label = i2 - Integer.MIN_VALUE;
                Object obj = c18271.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c18271.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C18282 c18282 = new C18282(flowCollector);
                    c18271.L$0 = null;
                    c18271.L$1 = null;
                    c18271.L$2 = null;
                    c18271.label = 1;
                    if (flow.collect(c18282, c18271) == coroutineSingletons) {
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
        c18271 = new C18271(nv0Var);
        Object obj2 = c18271.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c18271.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1.java =====
package com.wispr.flowapp.activity;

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
public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1 implements Flow<Unit> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1", m19201f = "WordLimitSheetViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1 */
    public static final class C18291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18291(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2 */
    public static final class C18302<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2", m19201f = "WordLimitSheetViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1, reason: invalid class name */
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
                return C18302.this.emit(null, this);
            }
        }

        public C18302(FlowCollector flowCollector) {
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
                        Unit unit = Unit.f27308a;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutineSingletons) {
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

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C18291 c18291;
        int i;
        if (nv0Var instanceof C18291) {
            c18291 = (C18291) nv0Var;
            int i2 = c18291.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c18291.label = i2 - Integer.MIN_VALUE;
                Object obj = c18291.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c18291.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C18302 c18302 = new C18302(flowCollector);
                    c18291.L$0 = null;
                    c18291.L$1 = null;
                    c18291.L$2 = null;
                    c18291.label = 1;
                    if (flow.collect(c18302, c18291) == coroutineSingletons) {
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
        c18291 = new C18291(nv0Var);
        Object obj2 = c18291.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c18291.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel.java =====
package com.wispr.flowapp.activity;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.DictationStatus;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.dp6;
import p000.ra0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/activity/WordLimitSheetViewModel;", "Ldp6;", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "wordLimitEngine", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "<init>", "(Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/transcription/DictationStateManager;)V", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", "event", "", "capture", "(Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;)V", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "kind", "onShown", "(Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;)V", "Lkotlinx/coroutines/flow/Flow;", "dismissWhenStale", "(Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;)Lkotlinx/coroutines/flow/Flow;", "onCtaTapped", "onDismissed", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/transcription/DictationStatus;", "dictationStatus", "Lkotlinx/coroutines/flow/StateFlow;", "", "shownKinds", "Ljava/util/Set;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final StateFlow<DictationStatus> dictationStatus;
    private final Set<WordLimitSheetKind> shownKinds;
    private final WordLimitEngine wordLimitEngine;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordLimitSheetKind.values().length];
            try {
                iArr[WordLimitSheetKind.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordLimitSheetKind.SOFT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordLimitSheetKind.HARD_CAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WordLimitSheetViewModel(WordLimitEngine wordLimitEngine, AnalyticsInteractor analyticsInteractor, DictationStateManager dictationStateManager) {
        wordLimitEngine.getClass();
        analyticsInteractor.getClass();
        dictationStateManager.getClass();
        this.wordLimitEngine = wordLimitEngine;
        this.analyticsInteractor = analyticsInteractor;
        this.dictationStatus = dictationStateManager.getStatus();
        this.shownKinds = new LinkedHashSet();
    }

    private final void capture(AnalyticsEvent.MonetizationEvent event) {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, event, null, null, null, null, 30, null);
    }

    public final Flow<Unit> dismissWhenStale(WordLimitSheetKind kind) {
        kind.getClass();
        return new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1(FlowKt.m15456H(FlowKt.m15483z(new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1(this.wordLimitEngine.getWordLimitStateFlow(), kind), new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2(this.dictationStatus))));
    }

    public final void onCtaTapped(WordLimitSheetKind kind) {
        kind.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.BubbleModalCtaTapped(C3248c.m14838f(new Pair("modal", kind.getAnalyticsModal()), new Pair(WordLimitSheetKind.PROPERTY_CTA, WordLimitSheetKind.CTA_UPGRADE))));
        capture(new AnalyticsEvent.MonetizationEvent.UpgradeCtaTapped(C3248c.m14838f(new Pair("cta_name", MonetizationViewModel.CTA_GET_UNLIMITED_WORDS), new Pair("entry_point", MonetizationViewModel.ENTRY_BUBBLE_MODAL))));
    }

    public final void onDismissed(WordLimitSheetKind kind) {
        kind.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.BubbleModalDismissed(xp5.m20985q("modal", kind.getAnalyticsModal())));
    }

    public final void onShown(WordLimitSheetKind kind) {
        kind.getClass();
        if (this.shownKinds.add(kind)) {
            int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
            if (i == 1) {
                this.wordLimitEngine.recordWarningGateShown();
            } else if (i == 2) {
                this.wordLimitEngine.recordSoftGateShown();
            } else if (i != 3) {
                ra0.m18540d();
                return;
            }
            capture(new AnalyticsEvent.MonetizationEvent.BubbleModalViewed(xp5.m20985q("modal", kind.getAnalyticsModal())));
        }
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel_Factory.java =====
package com.wispr.flowapp.activity;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.transcription.DictationStateManager;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 dictationStateManagerProvider;
    private final xw4 wordLimitEngineProvider;

    private WordLimitSheetViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.wordLimitEngineProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
        this.dictationStateManagerProvider = xw4Var3;
    }

    public static WordLimitSheetViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new WordLimitSheetViewModel_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static WordLimitSheetViewModel newInstance(WordLimitEngine wordLimitEngine, AnalyticsInteractor analyticsInteractor, DictationStateManager dictationStateManager) {
        return new WordLimitSheetViewModel(wordLimitEngine, analyticsInteractor, dictationStateManager);
    }

    @Override // p000.yw4
    public WordLimitSheetViewModel get() {
        return newInstance((WordLimitEngine) this.wordLimitEngineProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (DictationStateManager) this.dictationStateManagerProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel_HiltModules.java =====
package com.wispr.flowapp.activity;

import p000.dp6;

/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(WordLimitSheetViewModel wordLimitSheetViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private WordLimitSheetViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static WordLimitSheetViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.WordLimitSheetViewModel";
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.flowapp.activity;

import com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {

    public static final class InstanceHolder {
        static final WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return WordLimitSheetViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/flowapp/activity/WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.flowapp.activity;

/* loaded from: classes2.dex */
public final class WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static WordLimitSheetViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.WordLimitSheetViewModel";
}
