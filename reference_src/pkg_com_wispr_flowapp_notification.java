// Package bundle: com.wispr.flowapp.notification (36 classes)

// ============================================================
// CLASS: com.wispr.flowapp.notification.AccessibilityRecoveryNotifier
// ============================================================
package com.wispr.flowapp.notification;

public class AccessibilityRecoveryNotifier {
    public static final int $stable = 0;
    public static final String ACCESSIBILITY_REPAIR_DEEP_LINK = "wispr-flow://open/accessibility-repair";
    public static final AccessibilityRecoveryNotifier$Companion Companion = null;
    public static final String EXTRA_START_IN_APP_UPDATE = "com.wispr.flowapp.extra.START_IN_APP_UPDATE";
    private static final int REQUEST_CODE = 9011;
    private static final int REQUEST_CODE_GHOST_FIX = 9013;
    private static final int REQUEST_CODE_GHOST_OPEN = 9014;
    private static final int REQUEST_CODE_GHOST_UPDATE = 9015;
    private static final int REQUEST_CODE_UNRESPONSIVE = 9012;
    private final Function1 analyticsEmitter;
    private final Context context;
    private boolean ghostPosted;

    static <clinit>() {
        new AccessibilityRecoveryNotifier$Companion(0);
        Companion = new AccessibilityRecoveryNotifier$Companion(..);
        $stable = 8;
        return;
    }

    public AccessibilityRecoveryNotifier(Context p0, Function1 p1) {
        p0.getClass();
        new Object();
        context = p0;
        analyticsEmitter = p1;
        return;
    }

    public AccessibilityRecoveryNotifier(Context p0, Function1 p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new AccessibilityRecoveryNotifier(p0, 0);
        return;
    }

    public static void a(AccessibilityRecoveryNotifier p0, String p1) {
        AccessibilityRecoveryNotifier.showToastOnMain$lambda$0(p0, p1);
        return;
    }

    private final String channelOutcome(boolean p0) {
        if (if-nez(p0)) goto L_5;
        return "toast";
      L_5:
        context.getSystemService("notification");
        if (if-eqz(v0)) goto L_15;
      L_15:
      L_16:
        if (if-eqz(0)) goto L_1e;
        0.getNotificationChannel("accessibility_status_channel");
      L_1e:
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_29;
        NotificationChannel.getImportance();
        if (if-nez(NotificationChannel.getImportance(..))) goto L_29;
        return "notification_blocked";
      L_29:
        return "notification";
    }

    private final void emitImpression(String p0, String p1, Map p2) {
        if (if-eqz(analyticsEmitter)) goto L_29;
        new Pair("kind", p0);
        new Pair("channel", p1);
        c.f(Pair.<init>(..));
        c.j(c.f(..), p2);
        new AnalyticsEvent$DiagnosticsEvent$RecoveryNotificationPosted(c.j(..));
        analyticsEmitter.invoke(new AnalyticsEvent$DiagnosticsEvent$RecoveryNotificationPosted(..));
        return;
      L_29:
        return;
      L_2a:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "AccessibilityRecoveryNotifier: analytics emit failed", c.j(..));
        return;
    }

    public static void emitImpression$default(AccessibilityRecoveryNotifier p0, String p1, String p2, Map p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_e;
        if (if-eqz(p4)) goto L_a;
        c.c();
      L_a:
        p0.emitImpression(p1, p2, c.c(..));
        return;
      L_e:
        ts3.m("Super calls with default arguments not supported in this target, function: emitImpression");
        return;
    }

    public static void postGhostConfirmedRecovery$default(AccessibilityRecoveryNotifier p0, GhostKind p1, boolean p2, long p3, long p4, long p5, Function1 p6, boolean p7, int p8, Object p9) {
        if (if-nez(p9)) goto L_1a;
        if (if-eqz(v0)) goto L_13;
      L_8:
      L_13:
      L_16:
        p0.postGhostConfirmedRecovery(p1, p2, p3, v5, p4, v7, p5, v9, p6, p7);
        return;
      L_1a:
        ts3.m("Super calls with default arguments not supported in this target, function: postGhostConfirmedRecovery");
        return;
    }

    private final void postNotification(Notification p0) {
        context.getSystemService("notification");
        Context.getSystemService(..).getClass();
        new NotificationChannel("accessibility_status_channel", "Accessibility Status", 4);
        new NotificationChannel(..).setDescription("Alerts when Wispr Flow's accessibility service needs to be (re-)enabled");
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        Context.getSystemService(..).notify(901, p0);
        return;
    }

    private final void showToastOnMain(String p0) {
        new st4(4);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        Looper.myLooper();
        Looper.getMainLooper();
        Intrinsics.c(Looper.myLooper(..), Looper.getMainLooper(..));
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
        new st4(..).run();
        return;
      L_1f:
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new Handler(..).post(new st4(..));
        return;
    }

    private static final void showToastOnMain$lambda$0(AccessibilityRecoveryNotifier p0, String p1) {
        Toast.makeText(context, p1, 1);
        Toast.makeText(..).show();
        return;
    }

    public void cancelGhostRecovery() {
        if (if-nez(ghostPosted)) goto L_5;
        return;
      L_5:
        ghostPosted = 0;
        c44.a(context);
        a.cancel(0, 901);
        return;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "AccessibilityRecoveryNotifier: failed to cancel ghost prompt", a);
        return;
    }

    public void postGhostConfirmedRecovery(GhostKind p0, boolean p1, long p2, long p3, long p4, Function1 p5, boolean p6) {
        p0.getClass();
        p5.getClass();
        c44.a(context);
        a.areNotificationsEnabled();
        context.getSystemService("notification");
        if (if-eqz("notification")) goto L_26;
      L_26:
      L_27:
        if (if-eqz(0)) goto L_2f;
        0.getNotificationChannel("accessibility_status_channel");
      L_2f:
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_3b;
        NotificationChannel.getImportance();
        if (if-nez(NotificationChannel.getImportance(..))) goto L_3b;
      L_3b:
      L_3c:
        if (if-nez(p6)) goto L_4d;
        GhostNotificationPolicy.INSTANCE.shouldAlert(p3, v8, p4, v10, p2, v12);
        if (if-eqz(GhostNotificationPolicy.shouldAlert(..))) goto L_4d;
      L_4d:
        if (if-eqz(NotificationManager.areNotificationsEnabled(..))) goto L_6a;
        AccessibilityRecoveryNotifier$Companion.buildGhostNotification(context, NotificationManager.areNotificationsEnabled(..), p1, 1);
        AccessibilityRecoveryNotifier.postNotification(AccessibilityRecoveryNotifier$Companion.buildGhostNotification(..));
        ghostPosted = 1;
        if (if-eqz(1)) goto L_7b;
        if (if-nez(0)) goto L_7b;
        Long.valueOf(p4, v21);
        p5.invoke(Long.valueOf(..));
      L_6a:
        if (if-nez(p6)) goto L_7b;
        context.getString(0x7F11002D);
        Context.getString(..).getClass();
        AccessibilityRecoveryNotifier.showToastOnMain(Context.getString(..));
      L_7b:
        if (if-eqz(p6)) goto L_7e;
        return;
      L_7e:
        GhostNotificationPolicy.INSTANCE.surfaceFor(NotificationManager.areNotificationsEnabled(..), 0, 1);
        AccessibilityRecoveryNotifier.channelOutcome(NotificationManager.areNotificationsEnabled(..));
        AnalyticsEvent$Property.getKey();
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_98;
        NotificationChannel.getImportance();
      L_98:
      L_99:
        Integer.valueOf(-1);
        new Pair(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
        AnalyticsEvent$Property.getKey();
        if (if-eqz(0)) goto L_ae;
        0.getCurrentInterruptionFilter();
      L_ae:
        Integer.valueOf(NotificationManager.getCurrentInterruptionFilter(..));
        new Pair(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
        AnalyticsEvent$Property.getKey();
        RecoverySurface.getKey();
        new Pair(AnalyticsEvent$Property.getKey(..), RecoverySurface.getKey(..));
        AnalyticsEvent$Property.GHOST_KIND.getKey();
        Enum.name();
        new Pair(AnalyticsEvent$Property.getKey(..), Enum.name(..));
        c.f(Pair.<init>(..));
        AccessibilityRecoveryNotifier.emitImpression("ghost", AccessibilityRecoveryNotifier.channelOutcome(..), c.f(..));
        return;
      L_e1:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "AccessibilityRecoveryNotifier: failed to post ghost recovery prompt", c.f(..));
        return;
    }

    public void postPermissionLostRecovery() {
        c44.a(context);
        a.areNotificationsEnabled();
        if (if-eqz(NotificationManager.areNotificationsEnabled(..))) goto L_20;
        AccessibilityRecoveryNotifier$Companion.buildPermissionLostNotification(context);
        AccessibilityRecoveryNotifier.postNotification(AccessibilityRecoveryNotifier$Companion.buildPermissionLostNotification(..));
        ghostPosted = 0;
      L_20:
        context.getString(0x7F110030);
        Context.getString(..).getClass();
        AccessibilityRecoveryNotifier.showToastOnMain(Context.getString(..));
      L_2f:
        AccessibilityRecoveryNotifier.channelOutcome(NotificationManager.areNotificationsEnabled(..));
        AccessibilityRecoveryNotifier.emitImpression$default(this, "permission_revoked", AccessibilityRecoveryNotifier.channelOutcome(..), 0, 4, 0);
        return;
      L_42:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "AccessibilityRecoveryNotifier: failed to post recovery prompt", NotificationManager.areNotificationsEnabled(..));
        return;
    }

    public void postServiceUnresponsiveRecovery() {
        c44.a(context);
        a.areNotificationsEnabled();
        if (if-eqz(NotificationManager.areNotificationsEnabled(..))) goto L_20;
        AccessibilityRecoveryNotifier$Companion.buildServiceUnresponsiveNotification(context);
        AccessibilityRecoveryNotifier.postNotification(AccessibilityRecoveryNotifier$Companion.buildServiceUnresponsiveNotification(..));
        ghostPosted = 0;
      L_20:
        context.getString(0x7F110033);
        Context.getString(..).getClass();
        AccessibilityRecoveryNotifier.showToastOnMain(Context.getString(..));
      L_2f:
        AccessibilityRecoveryNotifier.channelOutcome(NotificationManager.areNotificationsEnabled(..));
        AccessibilityRecoveryNotifier.emitImpression$default(this, "service_unresponsive", AccessibilityRecoveryNotifier.channelOutcome(..), 0, 4, 0);
        return;
      L_42:
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "AccessibilityRecoveryNotifier: failed to post unresponsive recovery prompt", NotificationManager.areNotificationsEnabled(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.AccessibilityStatusNotification
// ============================================================
package com.wispr.flowapp.notification;

public final class AccessibilityStatusNotification {
    public static final int $stable = 0;
    public static final String CHANNEL_DESCRIPTION = "Alerts when Wispr Flow's accessibility service needs to be (re-)enabled";
    public static final String CHANNEL_ID = "accessibility_status_channel";
    public static final String CHANNEL_NAME = "Accessibility Status";
    public static final AccessibilityStatusNotification INSTANCE = null;
    public static final int NOTIFICATION_ID = 901;

    static <clinit>() {
        new AccessibilityStatusNotification();
        INSTANCE = new AccessibilityStatusNotification(..);
        return;
    }

    private AccessibilityStatusNotification() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.GhostNotificationPolicy
// ============================================================
package com.wispr.flowapp.notification;

public final class GhostNotificationPolicy {
    public static final int $stable = 0;
    private static final long HOUR_MS = 3600000L;
    public static final GhostNotificationPolicy INSTANCE;

    static <clinit>() {
        new GhostNotificationPolicy();
        INSTANCE = new GhostNotificationPolicy(..);
        return;
    }

    private GhostNotificationPolicy() {
        new Object();
        return;
    }

    public final boolean shouldAlert(long p0, long p1, long p2) {
        if (if-gtz(this)) goto L_8;
        return 1;
      L_8:
        if (if-lez(this)) goto L_d;
        return 1;
      L_d:
        if (if-ltz(3600000L)) goto L_17;
        return 1;
      L_17:
        return 0;
    }

    public final RecoverySurface surfaceFor(boolean p0, boolean p1, boolean p2) {
        if (if-eqz(p0)) goto L_7;
        if (if-nez(p1)) goto L_7;
        return RecoverySurface.HEADS_UP_CHANNEL;
      L_7:
        if (if-eqz(p0)) goto L_10;
        if (if-eqz(p1)) goto L_10;
        if (if-eqz(p2)) goto L_10;
        return RecoverySurface.CARD;
      L_10:
        if (if-nez(p0)) goto L_15;
        return RecoverySurface.TOAST;
      L_15:
        return RecoverySurface.NONE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.NotificationBand
// ============================================================
package com.wispr.flowapp.notification;

public final class NotificationBand extends Enum {
    private static final qm1 $ENTRIES;
    private static final NotificationBand[] $VALUES;
    public static final NotificationBand$Companion Companion;
    public static final NotificationBand HARD_CAP;
    public static final NotificationBand NONE;
    public static final NotificationBand SOFT_LIMIT;
    public static final NotificationBand UNKNOWN;
    public static final NotificationBand WARNING;

    private static final NotificationBand[] $values() {
        return v0;
    }

    static <clinit>() {
        new NotificationBand("UNKNOWN", 0);
        UNKNOWN = new NotificationBand(..);
        new NotificationBand("NONE", 1);
        NONE = new NotificationBand(..);
        new NotificationBand("WARNING", 2);
        WARNING = new NotificationBand(..);
        new NotificationBand("SOFT_LIMIT", 3);
        SOFT_LIMIT = new NotificationBand(..);
        new NotificationBand("HARD_CAP", 4);
        HARD_CAP = new NotificationBand(..);
        NotificationBand.$values();
        $VALUES = NotificationBand.$values(..);
        a.a(NotificationBand.$values(..));
        $ENTRIES = a.a(..);
        new NotificationBand$Companion(0);
        Companion = new NotificationBand$Companion(..);
        return;
    }

    private NotificationBand(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return NotificationBand.$ENTRIES;
    }

    public static NotificationBand valueOf(String p0) {
        Enum.valueOf(NotificationBand.class, p0);
        return Enum.valueOf(..);
    }

    public static NotificationBand[] values() {
        NotificationBand.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.ReviewNudgeNotifier
// ============================================================
package com.wispr.flowapp.notification;

public final class ReviewNudgeNotifier {
    public static final int $stable = 0;
    public static final String CHANNEL_DESCRIPTION = "Occasional prompts to rate or give feedback on Wispr Flow";
    public static final String CHANNEL_ID = "review_nudge_channel";
    public static final String CHANNEL_NAME = "App Feedback";
    public static final ReviewNudgeNotifier$Companion Companion = null;
    public static final int NOTIFICATION_ID = 902;
    private static final int REQUEST_CODE = 9021;
    private final Context context;

    static <clinit>() {
        new ReviewNudgeNotifier$Companion(0);
        Companion = new ReviewNudgeNotifier$Companion(..);
        $stable = 8;
        return;
    }

    public ReviewNudgeNotifier(Context p0) {
        p0.getClass();
        new Object();
        context = p0;
        return;
    }

    public final boolean isChannelBlocked() {
        context.getSystemService("notification");
        if (if-eqz("notification")) goto L_12;
      L_12:
      L_13:
        if (if-nez(0)) goto L_16;
        return 0;
      L_16:
        0.getNotificationChannel("review_nudge_channel");
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_26;
        NotificationChannel.getImportance();
        if (if-nez(NotificationChannel.getImportance(..))) goto L_26;
        return 1;
      L_26:
        return 0;
      L_27:
        KotlinExtensionKt.tag(1);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "ReviewNudgeNotifier: isChannelBlocked check failed", NotificationManager.getNotificationChannel(..));
        return 0;
    }

    public final boolean postReviewNudge() {
        c44.a(context);
        a.areNotificationsEnabled();
        if (if-nez(NotificationManager.areNotificationsEnabled(..))) goto L_12;
        return 0;
      L_12:
        context.getSystemService("notification");
        Context.getSystemService(..).getClass();
        new NotificationChannel("review_nudge_channel", "App Feedback", 3);
        new NotificationChannel(..).setDescription("Occasional prompts to rate or give feedback on Wispr Flow");
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        Context.getSystemService(..).getNotificationChannel("review_nudge_channel");
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_3e;
        NotificationChannel.getImportance();
        if (if-nez(NotificationChannel.getImportance(..))) goto L_3e;
        return 0;
      L_3e:
        ReviewNudgeNotifier.Companion.buildReviewNudgeNotification(context);
        Context.getSystemService(..).notify(902, ReviewNudgeNotifier$Companion.buildReviewNudgeNotification(..));
        return 1;
      L_4d:
        KotlinExtensionKt.tag(1);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "ReviewNudgeNotifier: failed to post review nudge", ReviewNudgeNotifier$Companion.buildReviewNudgeNotification(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator {
    public static final int $stable = 0;
    private static final long AT_LIMIT_PLAN_REFRESH_INTERVAL_MS = 30000L;
    public static final WordLimitNotificationCoordinator$Companion Companion = null;
    private static final long FOREGROUND_PLAN_REFRESH_INTERVAL_MS = 300000L;
    private static final long FOREGROUND_SYNC_MIN_INTERVAL_MS = 60000L;
    private final AnalyticsInteractor analyticsInteractor;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final CoroutineScope coroutineScope;
    private final AtomicLong lastPlanRefreshAtMillis;
    private final AtomicLong lastSyncAtMillis;
    private final MonetizationGate monetizationGate;
    private final WordLimitNotifier notifier;
    private final PlanStateOverrideSource overrideSource;
    private final PaymentRepository paymentRepository;
    private final AtomicBoolean started;
    private final WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollment;
    private final WordLimitEngine wordLimitEngine;

    static <clinit>() {
        new WordLimitNotificationCoordinator$Companion(0);
        Companion = new WordLimitNotificationCoordinator$Companion(..);
        $stable = 8;
        return;
    }

    public WordLimitNotificationCoordinator(WordLimitEngine p0, PaymentRepository p1, PlanStateOverrideSource p2, WordLimitNotifier p3, MonetizationGate p4, AnalyticsInteractor p5, WeeklyWordLimitsEnrollmentCoordinator p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        wordLimitEngine = p0;
        paymentRepository = p1;
        overrideSource = p2;
        notifier = p3;
        monetizationGate = p4;
        analyticsInteractor = p5;
        weeklyWordLimitsEnrollment = p6;
        new WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler$Key.d, new Object(..));
        coroutineExceptionHandler = new WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1(..);
        SupervisorKt.b();
        Dispatchers.a.plus(SupervisorKt.b(..));
        a.plus(..).plus(new WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1(..));
        CoroutineScopeKt.a(CoroutineContext.plus(..));
        coroutineScope = CoroutineScopeKt.a(..);
        new AtomicBoolean(0);
        started = new AtomicBoolean(..);
        new AtomicLong(0L, SupervisorKt.b(..));
        lastSyncAtMillis = new AtomicLong(..);
        new AtomicLong(0L, SupervisorKt.b(..));
        lastPlanRefreshAtMillis = new AtomicLong(..);
        return;
    }

    public static final AnalyticsInteractor access$getAnalyticsInteractor$p(WordLimitNotificationCoordinator p0) {
        return analyticsInteractor;
    }

    public static final WordLimitNotifier access$getNotifier$p(WordLimitNotificationCoordinator p0) {
        return notifier;
    }

    public static final PlanStateOverrideSource access$getOverrideSource$p(WordLimitNotificationCoordinator p0) {
        return overrideSource;
    }

    public static final WordLimitEngine access$getWordLimitEngine$p(WordLimitNotificationCoordinator p0) {
        return wordLimitEngine;
    }

    public static final void access$onForeground(WordLimitNotificationCoordinator p0) {
        p0.onForeground();
        return;
    }

    private final void onForeground() {
        weeklyWordLimitsEnrollment.onAppForegrounded();
        System.currentTimeMillis();
        monetizationGate.isEnabled();
        lastPlanRefreshAtMillis.get();
        lastSyncAtMillis.get();
        wordLimitEngine.getWordLimitStateFlow();
        StateFlow.getValue();
        WordLimitNotificationCoordinator$Companion.isAtLimit(StateFlow.getValue(..));
        WordLimitNotificationCoordinator$Companion.foregroundPlan(MonetizationGate.isEnabled(..), System.currentTimeMillis(..), v4, AtomicLong.get(..), v6, AtomicLong.get(..), v8, WordLimitNotificationCoordinator$Companion.isAtLimit(..));
        WordLimitNotificationCoordinator$ForegroundPlan.getRefreshPlan();
        if (if-eqz(WordLimitNotificationCoordinator$ForegroundPlan.getRefreshPlan(..))) goto L_41;
        lastPlanRefreshAtMillis.set(System.currentTimeMillis(..), v4);
        paymentRepository.refresh();
      L_41:
        WordLimitNotificationCoordinator$ForegroundPlan.getSync();
        if (if-eqz(WordLimitNotificationCoordinator$ForegroundPlan.getSync(..))) goto L_52;
        lastSyncAtMillis.set(System.currentTimeMillis(..), v4);
        wordLimitEngine.requestSync(1);
      L_52:
        return;
    }

    public final void start() {
        started.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_b;
        return;
      L_b:
        weeklyWordLimitsEnrollment.start();
        new WordLimitNotificationCoordinator$start$1(this, 0);
        BuildersKt.d(coroutineScope, 0, 0, new WordLimitNotificationCoordinator$start$1(..), 3);
        new WordLimitNotificationCoordinator$start$2(this, 0);
        BuildersKt.d(coroutineScope, MainDispatcherLoader.a, 0, new WordLimitNotificationCoordinator$start$2(..), 2);
        new WordLimitNotificationCoordinator$start$3(this, 0);
        BuildersKt.d(coroutineScope, 0, 0, new WordLimitNotificationCoordinator$start$3(..), 3);
        new WordLimitNotificationCoordinator$start$4(this, 0);
        BuildersKt.d(coroutineScope, 0, 0, new WordLimitNotificationCoordinator$start$4(..), 3);
        new WordLimitNotificationCoordinator$start$5(this, 0);
        BuildersKt.d(coroutineScope, 0, 0, new WordLimitNotificationCoordinator$start$5(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator_Factory
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator_Factory {
    private final xw4 analyticsInteractorProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 notifierProvider;
    private final xw4 overrideSourceProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 weeklyWordLimitsEnrollmentProvider;
    private final xw4 wordLimitEngineProvider;

    private WordLimitNotificationCoordinator_Factory(xw4 p0, xw4 p1, xw4 p2, xw4 p3, xw4 p4, xw4 p5, xw4 p6) {
        new Object();
        wordLimitEngineProvider = p0;
        paymentRepositoryProvider = p1;
        overrideSourceProvider = p2;
        notifierProvider = p3;
        monetizationGateProvider = p4;
        analyticsInteractorProvider = p5;
        weeklyWordLimitsEnrollmentProvider = p6;
        return;
    }

    public static WordLimitNotificationCoordinator_Factory create(xw4 p0, xw4 p1, xw4 p2, xw4 p3, xw4 p4, xw4 p5, xw4 p6) {
        new WordLimitNotificationCoordinator_Factory(p0, p1, p2, p3, p4, p5, p6);
        return new WordLimitNotificationCoordinator_Factory(..);
    }

    public static WordLimitNotificationCoordinator newInstance(WordLimitEngine p0, PaymentRepository p1, PlanStateOverrideSource p2, WordLimitNotifier p3, MonetizationGate p4, AnalyticsInteractor p5, WeeklyWordLimitsEnrollmentCoordinator p6) {
        new WordLimitNotificationCoordinator(p0, p1, p2, p3, p4, p5, p6);
        return new WordLimitNotificationCoordinator(..);
    }

    public WordLimitNotificationCoordinator get() {
        wordLimitEngineProvider.get();
        paymentRepositoryProvider.get();
        overrideSourceProvider.get();
        notifierProvider.get();
        monetizationGateProvider.get();
        analyticsInteractorProvider.get();
        weeklyWordLimitsEnrollmentProvider.get();
        WordLimitNotificationCoordinator_Factory.newInstance(yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..), yw4.get(..));
        return WordLimitNotificationCoordinator_Factory.newInstance(..);
    }

    public Object get() {
        WordLimitNotificationCoordinator_Factory.get();
        return WordLimitNotificationCoordinator_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier {
    public static final int $stable = 0;
    private static final List ALL_IDS = null;
    public static final String CHANNEL_DESCRIPTION = "Weekly word limit and subscription updates";
    public static final String CHANNEL_ID = "word_limit_alerts_v2_channel";
    public static final String CHANNEL_NAME = "Word limit alerts";
    public static final WordLimitNotifier$Companion Companion = null;
    private static final List LEGACY_CHANNEL_IDS = null;
    public static final int LIMIT_NOTIFICATION_ID = 904;
    private static final int LIMIT_REQUEST_CODE = 9032;
    public static final int SOFT_NOTIFICATION_ID = 905;
    private static final int SOFT_REQUEST_CODE = 9033;
    public static final int WARNING_NOTIFICATION_ID = 903;
    private static final int WARNING_REQUEST_CODE = 9031;
    private final AtomicBoolean channelCreated;
    private final Context context;

    static <clinit>() {
        new WordLimitNotifier$Companion(0);
        Companion = new WordLimitNotifier$Companion(..);
        $stable = 8;
        b.j(WordLimitNotifier$Companion.<init>(..));
        LEGACY_CHANNEL_IDS = b.j(..);
        Integer.valueOf(903);
        Integer.valueOf(905);
        Integer.valueOf(904);
        b.j(v0);
        ALL_IDS = b.j(..);
        return;
    }

    public WordLimitNotifier(Context p0) {
        p0.getClass();
        new Object();
        context = p0;
        new AtomicBoolean(0);
        channelCreated = new AtomicBoolean(..);
        return;
    }

    public static final List access$getALL_IDS$cp() {
        return WordLimitNotifier.ALL_IDS;
    }

    public static final List access$getLEGACY_CHANNEL_IDS$cp() {
        return WordLimitNotifier.LEGACY_CHANNEL_IDS;
    }

    public final boolean post(WordLimitNotifier$Kind p0) {
        p0.getClass();
        c44.a(context);
        a.areNotificationsEnabled();
        if (if-nez(NotificationManager.areNotificationsEnabled(..))) goto L_13;
      L_13:
        context.getSystemService("notification");
        Context.getSystemService(..).getClass();
        channelCreated.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_5b;
        new NotificationChannel("word_limit_alerts_v2_channel", "Word limit alerts", 4);
        new NotificationChannel(..).setDescription("Weekly word limit and subscription updates");
        new NotificationChannel(..).enableVibration(1);
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        WordLimitNotifier.LEGACY_CHANNEL_IDS.iterator();
      L_44:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Iterable.iterator(..).next();
        Context.getSystemService(..).deleteNotificationChannel(Iterator.next(..));
      L_56:
        channelCreated.set(1);
      L_5b:
        Context.getSystemService(..).getNotificationChannel("word_limit_alerts_v2_channel");
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_68;
        NotificationChannel.getImportance();
        if (if-nez(NotificationChannel.getImportance(..))) goto L_68;
      L_67:
        return 0;
      L_68:
        WordLimitNotifier.Companion.postPlan(p0);
        WordLimitNotifier$PostPlan.getCancelIds();
        Iterable.iterator();
      L_76:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8a;
        Iterable.iterator(..).next();
        Iterator.next(..).intValue();
        Context.getSystemService(..).cancel(Number.intValue(..));
      L_8a:
        WordLimitNotifier$PostPlan.getNotifyId();
        System.currentTimeMillis();
        WordLimitNotifier.Companion.buildNotification(context, p0, System.currentTimeMillis(..), v7);
        Context.getSystemService(..).notify(WordLimitNotifier$PostPlan.getNotifyId(..), WordLimitNotifier$Companion.buildNotification(..));
        return 1;
      L_9e:
        KotlinExtensionKt.tag(this);
        p0.getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new StringBuilder("WordLimitNotifier: failed to post ");
        new StringBuilder(..).append(nz2.getSimpleName(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), StringBuilder.toString(..), Context.getSystemService(..));
        return 0;
    }

    public final void reconcile(NotificationBand p0) {
        p0.getClass();
        WordLimitNotifier.Companion.staleIdsFor(p0);
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_10;
      L_10:
        c44.a(context);
        Iterable.iterator();
      L_1a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        Iterator.next(..).intValue();
        a.cancel(0, Number.intValue(..));
      L_33:
        return;
      L_34:
        KotlinExtensionKt.tag(this);
        new StringBuilder("WordLimitNotifier: failed to reconcile ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), StringBuilder.toString(..), Iterable.iterator(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier_Factory
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier_Factory {
    private final xw4 contextProvider;

    private WordLimitNotifier_Factory(xw4 p0) {
        new Object();
        contextProvider = p0;
        return;
    }

    public static WordLimitNotifier_Factory create(xw4 p0) {
        new WordLimitNotifier_Factory(p0);
        return new WordLimitNotifier_Factory(..);
    }

    public static WordLimitNotifier newInstance(Context p0) {
        new WordLimitNotifier(p0);
        return new WordLimitNotifier(..);
    }

    public WordLimitNotifier get() {
        contextProvider.get();
        WordLimitNotifier_Factory.newInstance(yw4.get(..));
        return WordLimitNotifier_Factory.newInstance(..);
    }

    public Object get() {
        WordLimitNotifier_Factory.get();
        return WordLimitNotifier_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.AccessibilityRecoveryNotifier$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class AccessibilityRecoveryNotifier$Companion {
    private AccessibilityRecoveryNotifier$Companion() {
        new Object();
        return;
    }

    public AccessibilityRecoveryNotifier$Companion(DefaultConstructorMarker p0) {
        new AccessibilityRecoveryNotifier$Companion();
        return;
    }

    public static PendingIntent buildHomeLaunchPendingIntent$default(AccessibilityRecoveryNotifier$Companion p0, Context p1, int p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.buildHomeLaunchPendingIntent(p1, 9012);
        return AccessibilityRecoveryNotifier$Companion.buildHomeLaunchPendingIntent(..);
    }

    public final PendingIntent buildGhostGuidePendingIntent(Context p0, GhostKind p1) {
        p0.getClass();
        p1.getClass();
        AccessibilitySettingsPipActivity$Companion.newIntent(p0, AccessibilitySettingsPipActivity$PipContentMode.GHOST_GUIDE, p1);
        Intent.setFlags(0x14000000);
        PendingIntent.getActivity(p0, 9013, AccessibilitySettingsPipActivity$Companion.newIntent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final PendingIntent buildGhostHomePendingIntent(Context p0) {
        p0.getClass();
        AccessibilityRecoveryNotifier$Companion.buildHomeLaunchPendingIntent(p0, 9014);
        return AccessibilityRecoveryNotifier$Companion.buildHomeLaunchPendingIntent(..);
    }

    public final Notification buildGhostNotification(Context p0, GhostKind p1, boolean p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        AccessibilityRecoveryNotifier$Companion.buildGhostGuidePendingIntent(p0, p1);
        new z34(p0, "accessibility_status_channel");
        p0.getString(0x7F11002C);
        z34.c(Context.getString(..));
        e = z34.c(..);
        p0.getString(0x7F11002B);
        z34.c(Context.getString(..));
        f = z34.c(..);
        new a44();
        p0.getString(0x7F11002B);
        z34.c(Context.getString(..));
        d = z34.c(..);
        new z34(..).e(new a44(..));
        icon = 0x7F08014D;
        g = AccessibilityRecoveryNotifier$Companion.buildGhostGuidePendingIntent(..);
        n = "err";
        q = 1;
        new z34(..).d(16, 1);
        new z34(..).d(8, p3);
        j = 1;
        p0.getString(0x7F110028);
        new z34(..).a(0, AccessibilityRecoveryNotifier$Companion.buildGhostGuidePendingIntent(..), Context.getString(..));
        p0.getString(0x7F110029);
        AccessibilityRecoveryNotifier$Companion.buildGhostHomePendingIntent(p0);
        new z34(..).a(0, AccessibilityRecoveryNotifier$Companion.buildGhostHomePendingIntent(..), Context.getString(..));
        if (if-eqz(p2)) goto L_83;
        p0.getString(0x7F11002A);
        AccessibilityRecoveryNotifier$Companion.buildGhostUpdatePendingIntent(p0);
        new z34(..).a(0, AccessibilityRecoveryNotifier$Companion.buildGhostUpdatePendingIntent(..), Context.getString(..));
      L_83:
        new z34(..).b();
        z34.b(..).getClass();
        return z34.b(..);
    }

    public final PendingIntent buildGhostUpdatePendingIntent(Context p0) {
        p0.getClass();
        new Intent(p0, MainActivity.class);
        new Intent(..).putExtra("com.wispr.flowapp.extra.START_IN_APP_UPDATE", 1);
        new Intent(..).setFlags(0x14000000);
        PendingIntent.getActivity(p0, 9015, new Intent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final PendingIntent buildHomeLaunchPendingIntent(Context p0, int p1) {
        p0.getClass();
        p0.getPackageManager();
        p0.getPackageName();
        Context.getPackageManager(..).getLaunchIntentForPackage(Context.getPackageName(..));
        if (if-eqz(PackageManager.getLaunchIntentForPackage(..))) goto L_17;
        Intent.setFlags(0x14000000);
      L_17:
        new Intent("android.intent.action.MAIN");
        new Intent(..).addCategory("android.intent.category.LAUNCHER");
        p0.getPackageName();
        new Intent(..).setPackage(Context.getPackageName(..));
        new Intent(..).setFlags(0x14000000);
      L_2d:
        PendingIntent.getActivity(p0, p1, new Intent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final Notification buildPermissionLostNotification(Context p0) {
        p0.getClass();
        new z34(p0, "accessibility_status_channel");
        p0.getString(0x7F11002F);
        z34.c(Context.getString(..));
        e = z34.c(..);
        p0.getString(0x7F11002E);
        z34.c(Context.getString(..));
        f = z34.c(..);
        icon = 0x7F08014D;
        AccessibilityRecoveryNotifier$Companion.buildRepairDeepLinkPendingIntent(p0);
        g = AccessibilityRecoveryNotifier$Companion.buildRepairDeepLinkPendingIntent(..);
        new z34(..).d(16, 1);
        new z34(..).d(8, 0);
        j = 1;
        new z34(..).b();
        z34.b(..).getClass();
        return z34.b(..);
    }

    public final PendingIntent buildRepairDeepLinkPendingIntent(Context p0) {
        p0.getClass();
        Uri.parse("wispr-flow://open/accessibility-repair");
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        p0.getPackageName();
        new Intent(..).setPackage(Context.getPackageName(..));
        new Intent(..).setFlags(0x14000000);
        PendingIntent.getActivity(p0, 9011, new Intent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final Notification buildServiceUnresponsiveNotification(Context p0) {
        p0.getClass();
        new z34(p0, "accessibility_status_channel");
        p0.getString(0x7F110032);
        z34.c(Context.getString(..));
        e = z34.c(..);
        p0.getString(0x7F110031);
        z34.c(Context.getString(..));
        f = z34.c(..);
        icon = 0x7F08014D;
        AccessibilityRecoveryNotifier$Companion.buildHomeLaunchPendingIntent$default(this, p0, 0, 2, 0);
        g = AccessibilityRecoveryNotifier$Companion.buildHomeLaunchPendingIntent$default(..);
        new z34(..).d(16, 1);
        new z34(..).d(8, 0);
        j = 1;
        new z34(..).b();
        z34.b(..).getClass();
        return z34.b(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.NotificationBand$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class NotificationBand$Companion {
    private NotificationBand$Companion() {
        new Object();
        return;
    }

    public NotificationBand$Companion(DefaultConstructorMarker p0) {
        new NotificationBand$Companion();
        return;
    }

    public final NotificationBand of(WordLimitState p0) {
        p0.getClass();
        Intrinsics.c(p0, WordLimitState$Unknown.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_e;
        return NotificationBand.UNKNOWN;
      L_e:
        Intrinsics.c(p0, WordLimitState$None.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_19;
        return NotificationBand.NONE;
      L_19:
        if (if-eqz(NotificationBand.NONE)) goto L_20;
        return NotificationBand.WARNING;
      L_20:
        if (if-eqz(NotificationBand.WARNING)) goto L_27;
        return NotificationBand.SOFT_LIMIT;
      L_27:
        if (if-eqz(NotificationBand.SOFT_LIMIT)) goto L_2e;
        return NotificationBand.HARD_CAP;
      L_2e:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.ReviewNudgeNotifier$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class ReviewNudgeNotifier$Companion {
    private ReviewNudgeNotifier$Companion() {
        new Object();
        return;
    }

    public ReviewNudgeNotifier$Companion(DefaultConstructorMarker p0) {
        new ReviewNudgeNotifier$Companion();
        return;
    }

    public final Notification buildReviewNudgeNotification(Context p0) {
        p0.getClass();
        new z34(p0, "review_nudge_channel");
        p0.getString(0x7F1101FE);
        z34.c(Context.getString(..));
        e = z34.c(..);
        p0.getString(0x7F1101FD);
        z34.c(Context.getString(..));
        f = z34.c(..);
        icon = 0x7F08014D;
        ReviewNudgeNotifier$Companion.buildReviewNudgePendingIntent(p0);
        g = ReviewNudgeNotifier$Companion.buildReviewNudgePendingIntent(..);
        new z34(..).d(16, 1);
        j = 0;
        new z34(..).b();
        z34.b(..).getClass();
        return z34.b(..);
    }

    public final PendingIntent buildReviewNudgePendingIntent(Context p0) {
        p0.getClass();
        new Intent(p0, MainActivity.class);
        new Intent(..).putExtra("extra_show_review_nudge", 1);
        new Intent(..).setFlags(0x14000000);
        PendingIntent.getActivity(p0, 9021, new Intent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final void cancel(Context p0) {
        p0.getClass();
        c44.a(p0);
        a.cancel(0, 902);
        return;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw(KotlinExtensionKt.tag(..), "ReviewNudgeNotifier: cancel failed", a);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$Companion {
    private WordLimitNotificationCoordinator$Companion() {
        new Object();
        return;
    }

    public WordLimitNotificationCoordinator$Companion(DefaultConstructorMarker p0) {
        new WordLimitNotificationCoordinator$Companion();
        return;
    }

    public static WordLimitNotificationCoordinator$ForegroundPlan foregroundPlan$default(WordLimitNotificationCoordinator$Companion p0, boolean p1, long p2, long p3, long p4, boolean p5, int p6, Object p7) {
        if (if-eqz(v0)) goto L_d;
      L_6:
      L_d:
      L_10:
        p0.foregroundPlan(p1, p2, v4, p3, v6, p4, v8, p5);
        return WordLimitNotificationCoordinator$Companion.foregroundPlan(..);
    }

    public final WordLimitNotificationCoordinator$ForegroundPlan foregroundPlan(boolean p0, long p1, long p2, long p3, boolean p4) {
        if (if-nez(p0)) goto L_9;
        new WordLimitNotificationCoordinator$ForegroundPlan(0, 0);
        return new WordLimitNotificationCoordinator$ForegroundPlan(..);
      L_9:
        if (if-eqz(p4)) goto L_e;
      L_e:
      L_11:
        if (if-ltz(p2)) goto L_1c;
      L_1c:
      L_1d:
        if (if-ltz(p1)) goto L_26;
      L_26:
        new WordLimitNotificationCoordinator$ForegroundPlan(0, 1);
        return new WordLimitNotificationCoordinator$ForegroundPlan(..);
    }

    public final boolean isAtLimit(WordLimitState p0) {
        p0.getClass();
        return this;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$ForegroundPlan
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$ForegroundPlan {
    public static final int $stable;
    private final boolean refreshPlan;
    private final boolean sync;

    public WordLimitNotificationCoordinator$ForegroundPlan(boolean p0, boolean p1) {
        new Object();
        refreshPlan = p0;
        sync = p1;
        return;
    }

    public static WordLimitNotificationCoordinator$ForegroundPlan copy$default(WordLimitNotificationCoordinator$ForegroundPlan p0, boolean p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(refreshPlan, sync);
        return WordLimitNotificationCoordinator$ForegroundPlan.copy(..);
    }

    public final boolean component1() {
        return refreshPlan;
    }

    public final boolean component2() {
        return sync;
    }

    public final WordLimitNotificationCoordinator$ForegroundPlan copy(boolean p0, boolean p1) {
        new WordLimitNotificationCoordinator$ForegroundPlan(p0, p1);
        return new WordLimitNotificationCoordinator$ForegroundPlan(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(refreshPlan, refreshPlan)) goto L_13;
        return 0;
      L_13:
        if (if-eq(sync, sync)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final boolean getRefreshPlan() {
        return refreshPlan;
    }

    public final boolean getSync() {
        return sync;
    }

    public int hashCode() {
        Boolean.hashCode(refreshPlan);
        Boolean.hashCode(sync);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ForegroundPlan(refreshPlan=");
        new StringBuilder(..).append(refreshPlan);
        new StringBuilder(..).append(", sync=");
        new StringBuilder(..).append(sync);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1 extends a {
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler$Key p0, WordLimitNotificationCoordinator p1) {
        this$0 = p1;
        new a(p0);
        return;
    }

    public void handleException(CoroutineContext p0, Throwable p1) {
        KotlinExtensionKt.tag(this$0);
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), "Uncaught exception in WordLimitNotificationCoordinator scope", p1);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$1 extends SuspendLambda {
    int label;
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$1(WordLimitNotificationCoordinator p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitNotificationCoordinator$start$1(this$0, p1);
        return new WordLimitNotificationCoordinator$start$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitNotificationCoordinator$start$1.invoke(p0, p1);
        return WordLimitNotificationCoordinator$start$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$1.create(p0, p1);
        WordLimitNotificationCoordinator$start$1.invokeSuspend(Unit.a);
        return WordLimitNotificationCoordinator$start$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        WordLimitNotificationCoordinator.access$getWordLimitEngine$p(this$0);
        WordLimitEngine.getWordLimitStateFlow();
        new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1(WordLimitEngine.getWordLimitStateFlow(..), NotificationBand.Companion);
        FlowKt.k(new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1(..));
        WordLimitNotificationCoordinator.access$getNotifier$p(this$0);
        new WordLimitNotificationCoordinator$start$1$2(WordLimitNotificationCoordinator.access$getNotifier$p(..));
        label = 1;
        FlowKt.k(..).collect(new WordLimitNotificationCoordinator$start$1$2(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_40;
        return CoroutineSingletons.d;
      L_40:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$2
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$1$2 {
    final WordLimitNotifier $tmp0;

    public WordLimitNotificationCoordinator$start$1$2(WordLimitNotifier p0) {
        $tmp0 = p0;
        new Object();
        return;
    }

    public final Object emit(NotificationBand p0, nv0 p1) {
        $tmp0.reconcile(p0);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$1$2.emit(p0, p1);
        return WordLimitNotificationCoordinator$start$1$2.emit(..);
    }

    public final boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_17;
        if (if-eqz(v0)) goto L_17;
        c62.getFunctionDelegate();
        p0.getFunctionDelegate();
        Intrinsics.c(c62.getFunctionDelegate(..), c62.getFunctionDelegate(..));
        return Intrinsics.c(..);
      L_17:
        return 0;
    }

    public final r52 getFunctionDelegate() {
        new AdaptedFunctionReference(2, $tmp0, WordLimitNotifier.class, "reconcile", "reconcile(Lcom/wispr/flowapp/notification/NotificationBand;)V", 4);
        return new AdaptedFunctionReference(..);
    }

    public final int hashCode() {
        c62.getFunctionDelegate();
        c62.getFunctionDelegate(..).hashCode();
        return Object.hashCode(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1 {
    final Flow $this_unsafeTransform$inlined;
    final NotificationBand$Companion receiver$inlined;

    public WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1(Flow p0, NotificationBand$Companion p1) {
        $this_unsafeTransform$inlined = p0;
        receiver$inlined = p1;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-ne(label, 1)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
        new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2(p0, receiver$inlined);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 1;
        $this_unsafeTransform$inlined.collect(new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2(..), new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1(..));
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_55;
        return CoroutineSingletons.d;
      L_55:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1 this$0;

    public WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1(WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.collect(0, this);
        return WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1.collect(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2 {
    final FlowCollector $this_unsafeFlow;
    final NotificationBand$Companion receiver$inlined;

    public WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2(FlowCollector p0, NotificationBand$Companion p1) {
        $this_unsafeFlow = p0;
        receiver$inlined = p1;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        receiver$inlined.of(p0);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        label = 1;
        $this_unsafeFlow.emit(NotificationBand$Companion.of(..), new WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_54;
        return CoroutineSingletons.d;
      L_54:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2 this$0;

    public WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1(WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$2
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$2 extends SuspendLambda {
    int label;
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$2(WordLimitNotificationCoordinator p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitNotificationCoordinator$start$2(this$0, p1);
        return new WordLimitNotificationCoordinator$start$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitNotificationCoordinator$start$2.invoke(p0, p1);
        return WordLimitNotificationCoordinator$start$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$2.create(p0, p1);
        WordLimitNotificationCoordinator$start$2.invokeSuspend(Unit.a);
        return WordLimitNotificationCoordinator$start$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_1c;
        b.b(p0);
        new WordLimitNotificationCoordinator$start$2$1(this$0);
        A.addObserver(new WordLimitNotificationCoordinator$start$2$1(..));
        return Unit.a;
      L_1c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$2$1
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotificationCoordinator$start$2$1 {
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$2$1(WordLimitNotificationCoordinator p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onCreate(ec3 p0) {
        DefaultLifecycleObserver.onCreate(p0);
        return;
    }

    public void onDestroy(ec3 p0) {
        DefaultLifecycleObserver.onDestroy(p0);
        return;
    }

    public void onPause(ec3 p0) {
        DefaultLifecycleObserver.onPause(p0);
        return;
    }

    public void onResume(ec3 p0) {
        DefaultLifecycleObserver.onResume(p0);
        return;
    }

    public void onStart(ec3 p0) {
        p0.getClass();
        WordLimitNotificationCoordinator.access$onForeground(this$0);
        return;
    }

    public void onStop(ec3 p0) {
        DefaultLifecycleObserver.onStop(p0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$3
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$3 extends SuspendLambda {
    int label;
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$3(WordLimitNotificationCoordinator p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitNotificationCoordinator$start$3(this$0, p1);
        return new WordLimitNotificationCoordinator$start$3(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitNotificationCoordinator$start$3.invoke(p0, p1);
        return WordLimitNotificationCoordinator$start$3.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$3.create(p0, p1);
        WordLimitNotificationCoordinator$start$3.invokeSuspend(Unit.a);
        return WordLimitNotificationCoordinator$start$3.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        WordLimitNotificationCoordinator.access$getWordLimitEngine$p(this$0);
        WordLimitEngine.getHardCapLocks();
        new WordLimitNotificationCoordinator$start$3$1(this$0);
        label = 1;
        WordLimitEngine.getHardCapLocks(..).collect(new WordLimitNotificationCoordinator$start$3$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_31;
        return CoroutineSingletons.d;
      L_31:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$3$1
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$3$1 {
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$3$1(WordLimitNotificationCoordinator p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(HardCapLock p0, nv0 p1) {
        WordLimitNotificationCoordinator.access$getAnalyticsInteractor$p(this$0);
        p0.getWordsUsed();
        new Integer(HardCapLock.getWordsUsed(..));
        new Pair("words_used", new Integer(..));
        um3.b(new Pair(..));
        WordLimitNotificationCoordinator.access$getWordLimitEngine$p(this$0);
        WordLimitEngine.getWeeklyWordLimitsStateFlow();
        StateFlow.getValue();
        StateFlow.getValue(..).analyticsProperties();
        c.j(um3.b(..), WeeklyWordLimitsSnapshot.analyticsProperties(..));
        new AnalyticsEvent$MonetizationEvent$WordLimitHardCapLocked(c.j(..));
        AnalyticsInteractor.capture$default(WordLimitNotificationCoordinator.access$getAnalyticsInteractor$p(..), new AnalyticsEvent$MonetizationEvent$WordLimitHardCapLocked(..), 0, 0, 0, 0, 30, 0);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$3$1.emit(p0, p1);
        return WordLimitNotificationCoordinator$start$3$1.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$4
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$4 extends SuspendLambda {
    int label;
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$4(WordLimitNotificationCoordinator p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitNotificationCoordinator$start$4(this$0, p1);
        return new WordLimitNotificationCoordinator$start$4(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitNotificationCoordinator$start$4.invoke(p0, p1);
        return WordLimitNotificationCoordinator$start$4.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$4.create(p0, p1);
        WordLimitNotificationCoordinator$start$4.invokeSuspend(Unit.a);
        return WordLimitNotificationCoordinator$start$4.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-eq(label, 1)) goto L_10;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_10:
        b.b(p0);
      L_14:
        b.b(p0);
        WordLimitNotificationCoordinator.access$getWordLimitEngine$p(this$0);
        WordLimitEngine.getHardCapUnlocks();
        new WordLimitNotificationCoordinator$start$4$1(this$0);
        label = 1;
        Flow.collect(new WordLimitNotificationCoordinator$start$4$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_31;
        return CoroutineSingletons.d;
      L_31:
        l61.b();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$4$1
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$4$1 {
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$4$1(WordLimitNotificationCoordinator p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(HardCapUnlock p0, nv0 p1) {
        WordLimitNotificationCoordinator.access$getAnalyticsInteractor$p(this$0);
        p0.getHeldPresses();
        new Integer(HardCapUnlock.getHeldPresses(..));
        new Pair("held_presses", new Integer(..));
        p0.getMsSinceFirstHold();
        new Long(HardCapUnlock.getMsSinceFirstHold(..), v3);
        new Pair("ms_since_first_hold", new Long(..));
        p0.getMsSinceLastHold();
        new Long(HardCapUnlock.getMsSinceLastHold(..), new Long(..));
        new Pair("ms_since_last_hold", new Long(..));
        c.f(Pair.<init>(..));
        new AnalyticsEvent$MonetizationEvent$WordLimitHardCapUnlocked(c.f(..));
        AnalyticsInteractor.capture$default(WordLimitNotificationCoordinator.access$getAnalyticsInteractor$p(..), new AnalyticsEvent$MonetizationEvent$WordLimitHardCapUnlocked(..), 0, 0, 0, 0, 30, 0);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$4$1.emit(p0, p1);
        return WordLimitNotificationCoordinator$start$4$1.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$5
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$5 extends SuspendLambda {
    int label;
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$5(WordLimitNotificationCoordinator p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitNotificationCoordinator$start$5(this$0, p1);
        return new WordLimitNotificationCoordinator$start$5(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitNotificationCoordinator$start$5.invoke(p0, p1);
        return WordLimitNotificationCoordinator$start$5.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$5.create(p0, p1);
        WordLimitNotificationCoordinator$start$5.invokeSuspend(Unit.a);
        return WordLimitNotificationCoordinator$start$5.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        WordLimitNotificationCoordinator.access$getOverrideSource$p(this$0);
        PlanStateOverrideSource.getOverride();
        FlowKt.n(PlanStateOverrideSource.getOverride(..), 1);
        new WordLimitNotificationCoordinator$start$5$1(this$0);
        label = 1;
        FlowKt.n(..).collect(new WordLimitNotificationCoordinator$start$5$1(..), 0);
        if (if-ne(FlowKt__LimitKt$drop$$inlined$unsafeFlow$1.collect(..), CoroutineSingletons.d)) goto L_35;
        return CoroutineSingletons.d;
      L_35:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$5$1
// ============================================================
package com.wispr.flowapp.notification;

final class WordLimitNotificationCoordinator$start$5$1 {
    final WordLimitNotificationCoordinator this$0;

    public WordLimitNotificationCoordinator$start$5$1(WordLimitNotificationCoordinator p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(PlanState$PlanLoaded p0, nv0 p1) {
        WordLimitNotificationCoordinator.access$getWordLimitEngine$p(this$0);
        WordLimitEngine.requestSync(1);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        WordLimitNotificationCoordinator$start$5$1.emit(p0, p1);
        return WordLimitNotificationCoordinator$start$5$1.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$Companion {
    private WordLimitNotifier$Companion() {
        new Object();
        return;
    }

    public WordLimitNotifier$Companion(DefaultConstructorMarker p0) {
        new WordLimitNotifier$Companion();
        return;
    }

    public final Notification buildNotification(Context p0, WordLimitNotifier$Kind p1, long p2) {
        p0.getClass();
        p1.getClass();
        p0.getResources();
        Context.getResources(..).getClass();
        p1.getCopyKind();
        WordLimitCopyKt.resolveWordLimitCopy(Context.getResources(..), WordLimitNotifier$Kind.getCopyKind(..));
        WordLimitNotifier$Companion.buildPendingIntent(p0, p1);
        new z34(p0, "word_limit_alerts_v2_channel");
        WordLimitCopy.getTitle();
        z34.c(WordLimitCopy.getTitle(..));
        e = z34.c(..);
        WordLimitCopy.getBody();
        z34.c(WordLimitCopy.getBody(..));
        f = z34.c(..);
        new a44();
        WordLimitCopy.getBody();
        z34.c(WordLimitCopy.getBody(..));
        d = z34.c(..);
        new z34(..).e(new a44(..));
        icon = 0x7F08014D;
        g = WordLimitNotifier$Companion.buildPendingIntent(..);
        WordLimitCopy.getCtaLabel();
        new z34(..).a(0, WordLimitNotifier$Companion.buildPendingIntent(..), WordLimitCopy.getCtaLabel(..));
        new z34(..).d(16, 1);
        j = 1;
        WordLimitNotifier$Companion.timeoutMillis(p1, p2, v8);
        if (if-eqz(WordLimitNotifier$Companion.timeoutMillis(..))) goto L_6b;
        Number.longValue();
        s = Number.longValue(..);
      L_6b:
        new z34(..).b();
        z34.b(..).getClass();
        return z34.b(..);
    }

    public final PendingIntent buildPendingIntent(Context p0, WordLimitNotifier$Kind p1) {
        p0.getClass();
        p1.getClass();
        PlanPageIntents.INSTANCE.openPlanPage(p0, "notification", 1);
        Objects.checkIndex(0, 4);
        if (if-eqz(p1)) goto L_34;
        if (if-eqz(0)) goto L_1d;
      L_1d:
        if (if-eqz(0)) goto L_24;
      L_24:
        if (if-eqz(9033)) goto L_34;
      L_2a:
        PendingIntent.getActivity(p0, 9032, PlanPageIntents.openPlanPage(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
      L_34:
        ra0.d();
        return 0;
    }

    public final List getALL_IDS() {
        WordLimitNotifier.access$getALL_IDS$cp();
        return WordLimitNotifier.access$getALL_IDS$cp(..);
    }

    public final List getLEGACY_CHANNEL_IDS() {
        WordLimitNotifier.access$getLEGACY_CHANNEL_IDS$cp();
        return WordLimitNotifier.access$getLEGACY_CHANNEL_IDS$cp(..);
    }

    public final WordLimitNotifier$PostPlan postPlan(WordLimitNotifier$Kind p0) {
        p0.getClass();
        WordLimitNotifier$Companion.getALL_IDS();
        p0.getNotificationId();
        new WordLimitNotifier$PostPlan(WordLimitNotifier$Companion.getALL_IDS(..), WordLimitNotifier$Kind.getNotificationId(..));
        return new WordLimitNotifier$PostPlan(..);
    }

    public final List staleIdsFor(NotificationBand p0) {
        Integer.valueOf(904);
        Integer.valueOf(905);
        Integer.valueOf(903);
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_51;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4c;
        if (if-eq(Enum.ordinal(..), 3)) goto L_43;
        if (if-eq(Enum.ordinal(..), 4)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 5)) goto L_35;
        b.j(v4);
        return b.j(..);
      L_35:
        ra0.d();
        return 0;
      L_3a:
        b.j(ra0.d(..));
        return b.j(..);
      L_43:
        b.j(v4);
        return b.j(..);
      L_4c:
        b.j(..).getALL_IDS();
        return WordLimitNotifier$Companion.getALL_IDS(..);
      L_51:
        return EmptyList.d;
    }

    public final Long timeoutMillis(WordLimitNotifier$Kind p0, long p1) {
        p0.getClass();
        Objects.checkIndex(0, 4);
        if (if-eqz(p0)) goto L_3c;
        if (if-eqz(4)) goto L_16;
        WordLimitPolicy.INSTANCE.nextWeeklyResetEpochMillis(p1, v5);
      L_16:
        if (if-eqz(WordLimitPolicy.nextWeeklyResetEpochMillis(..))) goto L_21;
        WordLimitPolicy.INSTANCE.getResetEpochMillis();
      L_21:
        if (if-eqz(WordLimitNotifier$Kind$SoftLimit.getResetEpochMillis(..))) goto L_3c;
        WordLimitPolicy.INSTANCE.getResetEpochMillis();
      L_2b:
        Long.valueOf(WordLimitNotifier$Kind$LimitReached.getResetEpochMillis(..), v1);
        Long.valueOf(..).longValue();
        if (if-lez(Number.longValue(..))) goto L_3b;
        return Long.valueOf(..);
      L_3b:
        return 0;
      L_3c:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Kind
// ============================================================
package com.wispr.flowapp.notification;

public abstract class WordLimitNotifier$Kind {
    public static final WordLimitNotifier$Kind$Companion Companion;

    static <clinit>() {
        Companion = WordLimitNotifier$Kind$Companion.$$INSTANCE;
        return;
    }

    public abstract WordLimitSheetKind getCopyKind() {
        // native or abstract
    }

    public abstract int getNotificationId() {
        // native or abstract
    }

    public abstract int getWords() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Kind$Companion
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$Kind$Companion {
    static final WordLimitNotifier$Kind$Companion $$INSTANCE;

    static <clinit>() {
        new WordLimitNotifier$Kind$Companion();
        $$INSTANCE = new WordLimitNotifier$Kind$Companion(..);
        return;
    }

    private WordLimitNotifier$Kind$Companion() {
        new Object();
        return;
    }

    public final WordLimitNotifier$Kind of(WordLimitNotification p0) {
        p0.getClass();
        Objects.checkIndex(0, 4);
        if (if-eqz(p0)) goto L_3a;
        if (if-eqz(0)) goto L_1a;
        p0.getWordsRemaining();
        new WordLimitNotifier$Kind$Warning(WordLimitNotification$Warning.getWordsRemaining(..));
        return new WordLimitNotifier$Kind$Warning(..);
      L_1a:
        if (if-eqz(new WordLimitNotifier$Kind$Warning(..))) goto L_2a;
        WordLimitNotification$SoftLimit.getResetEpochMillis();
        new WordLimitNotifier$Kind$SoftLimit(WordLimitNotification$SoftLimit.getResetEpochMillis(..), v1);
        return new WordLimitNotifier$Kind$SoftLimit(..);
      L_2a:
        if (if-eqz(new WordLimitNotifier$Kind$SoftLimit(..))) goto L_3a;
        WordLimitNotification$LimitReached.getResetEpochMillis();
        new WordLimitNotifier$Kind$LimitReached(WordLimitNotification$LimitReached.getResetEpochMillis(..), v1);
        return new WordLimitNotifier$Kind$LimitReached(..);
      L_3a:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Kind$LimitReached
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$Kind$LimitReached {
    public static final int $stable;
    private final long resetEpochMillis;

    public WordLimitNotifier$Kind$LimitReached(long p0) {
        new Object();
        resetEpochMillis = p0;
        return;
    }

    public static WordLimitNotifier$Kind$LimitReached copy$default(WordLimitNotifier$Kind$LimitReached p0, long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(resetEpochMillis, v2);
        return WordLimitNotifier$Kind$LimitReached.copy(..);
    }

    public final long component1() {
        return resetEpochMillis;
    }

    public final WordLimitNotifier$Kind$LimitReached copy(long p0) {
        new WordLimitNotifier$Kind$LimitReached(p0, v2);
        return new WordLimitNotifier$Kind$LimitReached(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(resetEpochMillis)) goto L_15;
        return 0;
      L_15:
        return 1;
    }

    public WordLimitSheetKind getCopyKind() {
        return WordLimitSheetKind.HARD_CAP;
    }

    public int getNotificationId() {
        return 904;
    }

    public final long getResetEpochMillis() {
        return resetEpochMillis;
    }

    public int getWords() {
        return 0;
    }

    public int hashCode() {
        Long.hashCode(resetEpochMillis, v1);
        return Long.hashCode(..);
    }

    public String toString() {
        sx2.k(resetEpochMillis, v1, "LimitReached(resetEpochMillis=", ")");
        return sx2.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Kind$SoftLimit
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$Kind$SoftLimit {
    public static final int $stable;
    private final long resetEpochMillis;

    public WordLimitNotifier$Kind$SoftLimit(long p0) {
        new Object();
        resetEpochMillis = p0;
        return;
    }

    public static WordLimitNotifier$Kind$SoftLimit copy$default(WordLimitNotifier$Kind$SoftLimit p0, long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(resetEpochMillis, v2);
        return WordLimitNotifier$Kind$SoftLimit.copy(..);
    }

    public final long component1() {
        return resetEpochMillis;
    }

    public final WordLimitNotifier$Kind$SoftLimit copy(long p0) {
        new WordLimitNotifier$Kind$SoftLimit(p0, v2);
        return new WordLimitNotifier$Kind$SoftLimit(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(resetEpochMillis)) goto L_15;
        return 0;
      L_15:
        return 1;
    }

    public WordLimitSheetKind getCopyKind() {
        return WordLimitSheetKind.SOFT_LIMIT;
    }

    public int getNotificationId() {
        return 905;
    }

    public final long getResetEpochMillis() {
        return resetEpochMillis;
    }

    public int getWords() {
        return 0;
    }

    public int hashCode() {
        Long.hashCode(resetEpochMillis, v1);
        return Long.hashCode(..);
    }

    public String toString() {
        sx2.k(resetEpochMillis, v1, "SoftLimit(resetEpochMillis=", ")");
        return sx2.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$Kind$Warning
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$Kind$Warning {
    public static final int $stable;
    private final int wordsRemaining;

    public WordLimitNotifier$Kind$Warning(int p0) {
        new Object();
        wordsRemaining = p0;
        return;
    }

    public static WordLimitNotifier$Kind$Warning copy$default(WordLimitNotifier$Kind$Warning p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(wordsRemaining);
        return WordLimitNotifier$Kind$Warning.copy(..);
    }

    public final int component1() {
        return wordsRemaining;
    }

    public final WordLimitNotifier$Kind$Warning copy(int p0) {
        new WordLimitNotifier$Kind$Warning(p0);
        return new WordLimitNotifier$Kind$Warning(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(wordsRemaining, wordsRemaining)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public WordLimitSheetKind getCopyKind() {
        return WordLimitSheetKind.WARNING;
    }

    public int getNotificationId() {
        return 903;
    }

    public int getWords() {
        return wordsRemaining;
    }

    public final int getWordsRemaining() {
        return wordsRemaining;
    }

    public int hashCode() {
        Integer.hashCode(wordsRemaining);
        return Integer.hashCode(..);
    }

    public String toString() {
        sx2.i(wordsRemaining, "Warning(wordsRemaining=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.notification.WordLimitNotifier$PostPlan
// ============================================================
package com.wispr.flowapp.notification;

public final class WordLimitNotifier$PostPlan {
    public static final int $stable = 8;
    private final List cancelIds;
    private final int notifyId;

    public WordLimitNotifier$PostPlan(List p0, int p1) {
        p0.getClass();
        new Object();
        cancelIds = p0;
        notifyId = p1;
        return;
    }

    public static WordLimitNotifier$PostPlan copy$default(WordLimitNotifier$PostPlan p0, List p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(cancelIds, notifyId);
        return WordLimitNotifier$PostPlan.copy(..);
    }

    public final List component1() {
        return cancelIds;
    }

    public final int component2() {
        return notifyId;
    }

    public final WordLimitNotifier$PostPlan copy(List p0, int p1) {
        p0.getClass();
        new WordLimitNotifier$PostPlan(p0, p1);
        return new WordLimitNotifier$PostPlan(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(cancelIds, cancelIds);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(notifyId, notifyId)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final List getCancelIds() {
        return cancelIds;
    }

    public final int getNotifyId() {
        return notifyId;
    }

    public int hashCode() {
        cancelIds.hashCode();
        Integer.hashCode(notifyId);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PostPlan(cancelIds=");
        new StringBuilder(..).append(cancelIds);
        new StringBuilder(..).append(", notifyId=");
        new StringBuilder(..).append(notifyId);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}

