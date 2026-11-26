
// ===== FILE: com/wispr/flowapp/notification/AccessibilityRecoveryNotifier.java =====
package com.wispr.flowapp.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.appsflyer.AppsFlyerProperties;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.flowapp.R;
import com.wispr.flowapp.activity.AccessibilitySettingsPipActivity;
import com.wispr.flowapp.activity.MainActivity;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.c44;
import p000.st4;
import p000.ts3;
import p000.x34;
import p000.z34;

@Metadata(m14735d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016JN\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rH\u0002J.\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, m14736d2 = {"Lcom/wispr/flowapp/notification/AccessibilityRecoveryNotifier;", "", "context", "Landroid/content/Context;", "analyticsEmitter", "Lkotlin/Function1;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "postPermissionLostRecovery", "postServiceUnresponsiveRecovery", "ghostPosted", "", "postGhostConfirmedRecovery", "kind", "Lcom/wispr/data/flowbar/GhostKind;", "updateAvailable", "realertHours", "", "lastAlertAtMs", "nowMs", "onAlerted", "refresh", "cancelGhostRecovery", "channelOutcome", "", "notificationsOn", "emitImpression", AppsFlyerProperties.CHANNEL, "extra", "", "postNotification", MonetizationViewModel.ENTRY_NOTIFICATION, "Landroid/app/Notification;", "showToastOnMain", AudioSharingTelemetry.Content.TEXT, "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public class AccessibilityRecoveryNotifier {
    public static final String ACCESSIBILITY_REPAIR_DEEP_LINK = "wispr-flow://open/accessibility-repair";
    public static final String EXTRA_START_IN_APP_UPDATE = "com.wispr.flowapp.extra.START_IN_APP_UPDATE";
    private static final int REQUEST_CODE = 9011;
    private static final int REQUEST_CODE_GHOST_FIX = 9013;
    private static final int REQUEST_CODE_GHOST_OPEN = 9014;
    private static final int REQUEST_CODE_GHOST_UPDATE = 9015;
    private static final int REQUEST_CODE_UNRESPONSIVE = 9012;
    private final Function1<AnalyticsEvent.DiagnosticsEvent, Unit> analyticsEmitter;
    private final Context context;
    private volatile boolean ghostPosted;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AccessibilityRecoveryNotifier(Context context, Function1<? super AnalyticsEvent.DiagnosticsEvent, Unit> function1) {
        context.getClass();
        this.context = context;
        this.analyticsEmitter = function1;
    }

    private final String channelOutcome(boolean notificationsOn) {
        if (!notificationsOn) {
            return "toast";
        }
        Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(AccessibilityStatusNotification.CHANNEL_ID) : null;
        return (notificationChannel == null || notificationChannel.getImportance() != 0) ? MonetizationViewModel.ENTRY_NOTIFICATION : "notification_blocked";
    }

    private final void emitImpression(String kind, String channel, Map<String, ? extends Object> extra) {
        try {
            Function1<AnalyticsEvent.DiagnosticsEvent, Unit> function1 = this.analyticsEmitter;
            if (function1 != null) {
                function1.invoke(new AnalyticsEvent.DiagnosticsEvent.RecoveryNotificationPosted(C3248c.m14842j(C3248c.m14838f(new Pair("kind", kind), new Pair(AppsFlyerProperties.CHANNEL, channel)), extra)));
            }
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "AccessibilityRecoveryNotifier: analytics emit failed", (Throwable) e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void emitImpression$default(AccessibilityRecoveryNotifier accessibilityRecoveryNotifier, String str, String str2, Map map, int i, Object obj) {
        if (obj != null) {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: emitImpression");
            return;
        }
        if ((i & 4) != 0) {
            map = C3248c.m14835c();
        }
        accessibilityRecoveryNotifier.emitImpression(str, str2, map);
    }

    public static /* synthetic */ void postGhostConfirmedRecovery$default(AccessibilityRecoveryNotifier accessibilityRecoveryNotifier, GhostKind ghostKind, boolean z, long j, long j2, long j3, Function1 function1, boolean z2, int i, Object obj) {
        if (obj == null) {
            accessibilityRecoveryNotifier.postGhostConfirmedRecovery(ghostKind, z, j, j2, j3, function1, (i & 64) != 0 ? false : z2);
        } else {
            ts3.m19572m("Super calls with default arguments not supported in this target, function: postGhostConfirmedRecovery");
        }
    }

    private final void postNotification(Notification notification) {
        Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        NotificationChannel notificationChannel = new NotificationChannel(AccessibilityStatusNotification.CHANNEL_ID, AccessibilityStatusNotification.CHANNEL_NAME, 4);
        notificationChannel.setDescription(AccessibilityStatusNotification.CHANNEL_DESCRIPTION);
        notificationManager.createNotificationChannel(notificationChannel);
        notificationManager.notify(AccessibilityStatusNotification.NOTIFICATION_ID, notification);
    }

    private final void showToastOnMain(String text) {
        st4 st4Var = new st4(4);
        st4Var.f37922i = this;
        st4Var.f37921e = text;
        VarHandle.storeStoreFence();
        if (Intrinsics.m14858c(Looper.myLooper(), Looper.getMainLooper())) {
            st4Var.run();
        } else {
            new Handler(Looper.getMainLooper()).post(st4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showToastOnMain$lambda$0(AccessibilityRecoveryNotifier accessibilityRecoveryNotifier, String str) {
        Toast.makeText(accessibilityRecoveryNotifier.context, str, 1).show();
    }

    public void cancelGhostRecovery() {
        if (this.ghostPosted) {
            this.ghostPosted = false;
            try {
                c44.m2841a(this.context).f8439a.cancel(null, AccessibilityStatusNotification.NOTIFICATION_ID);
            } catch (Exception e) {
                FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "AccessibilityRecoveryNotifier: failed to cancel ghost prompt", (Throwable) e);
            }
        }
    }

    public void postGhostConfirmedRecovery(GhostKind kind, boolean updateAvailable, long realertHours, long lastAlertAtMs, long nowMs, Function1<? super Long, Unit> onAlerted, boolean refresh) {
        kind.getClass();
        onAlerted.getClass();
        try {
            boolean areNotificationsEnabled = c44.m2841a(this.context).f8439a.areNotificationsEnabled();
            Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(AccessibilityStatusNotification.CHANNEL_ID) : null;
            boolean z = false;
            boolean z2 = notificationChannel != null && notificationChannel.getImportance() == 0;
            if (!refresh && GhostNotificationPolicy.INSTANCE.shouldAlert(lastAlertAtMs, nowMs, realertHours)) {
                z = true;
            }
            if (areNotificationsEnabled) {
                postNotification(INSTANCE.buildGhostNotification(this.context, kind, updateAvailable, z));
                this.ghostPosted = true;
                if (z && !z2) {
                    onAlerted.invoke(Long.valueOf(nowMs));
                }
            } else if (!refresh) {
                String string = this.context.getString(R.string.accessibility_ghost_toast);
                string.getClass();
                showToastOnMain(string);
            }
            if (refresh) {
                return;
            }
            emitImpression("ghost", channelOutcome(areNotificationsEnabled), C3248c.m14838f(new Pair(AnalyticsEvent.Property.NOTIFICATION_CHANNEL_IMPORTANCE.getKey(), Integer.valueOf(notificationChannel != null ? notificationChannel.getImportance() : -1)), new Pair(AnalyticsEvent.Property.NOTIFICATION_DND_FILTER.getKey(), Integer.valueOf(notificationManager != null ? notificationManager.getCurrentInterruptionFilter() : -1)), new Pair(AnalyticsEvent.Property.RECOVERY_SURFACE.getKey(), GhostNotificationPolicy.INSTANCE.surfaceFor(areNotificationsEnabled, z2, true).getKey()), new Pair(AnalyticsEvent.Property.GHOST_KIND.getKey(), kind.name())));
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "AccessibilityRecoveryNotifier: failed to post ghost recovery prompt", (Throwable) e);
        }
    }

    public void postPermissionLostRecovery() {
        AccessibilityRecoveryNotifier accessibilityRecoveryNotifier;
        boolean areNotificationsEnabled;
        try {
            try {
                areNotificationsEnabled = c44.m2841a(this.context).f8439a.areNotificationsEnabled();
                if (areNotificationsEnabled) {
                    postNotification(INSTANCE.buildPermissionLostNotification(this.context));
                    this.ghostPosted = false;
                } else {
                    String string = this.context.getString(R.string.accessibility_recovery_regrant_toast);
                    string.getClass();
                    showToastOnMain(string);
                }
                accessibilityRecoveryNotifier = this;
            } catch (Exception e) {
                e = e;
                accessibilityRecoveryNotifier = this;
            }
            try {
                emitImpression$default(accessibilityRecoveryNotifier, "permission_revoked", channelOutcome(areNotificationsEnabled), null, 4, null);
            } catch (Exception e2) {
                e = e2;
                FlowLoggerKt.logw(KotlinExtensionKt.tag(accessibilityRecoveryNotifier), "AccessibilityRecoveryNotifier: failed to post recovery prompt", (Throwable) e);
            }
        } catch (Exception e3) {
            e = e3;
            accessibilityRecoveryNotifier = this;
        }
    }

    public void postServiceUnresponsiveRecovery() {
        AccessibilityRecoveryNotifier accessibilityRecoveryNotifier;
        boolean areNotificationsEnabled;
        try {
            try {
                areNotificationsEnabled = c44.m2841a(this.context).f8439a.areNotificationsEnabled();
                if (areNotificationsEnabled) {
                    postNotification(INSTANCE.buildServiceUnresponsiveNotification(this.context));
                    this.ghostPosted = false;
                } else {
                    String string = this.context.getString(R.string.accessibility_recovery_unresponsive_toast);
                    string.getClass();
                    showToastOnMain(string);
                }
                accessibilityRecoveryNotifier = this;
            } catch (Exception e) {
                e = e;
                accessibilityRecoveryNotifier = this;
            }
            try {
                emitImpression$default(accessibilityRecoveryNotifier, "service_unresponsive", channelOutcome(areNotificationsEnabled), null, 4, null);
            } catch (Exception e2) {
                e = e2;
                FlowLoggerKt.logw(KotlinExtensionKt.tag(accessibilityRecoveryNotifier), "AccessibilityRecoveryNotifier: failed to post unresponsive recovery prompt", (Throwable) e);
            }
        } catch (Exception e3) {
            e = e3;
            accessibilityRecoveryNotifier = this;
        }
    }

    @Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ&\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m14736d2 = {"Lcom/wispr/flowapp/notification/AccessibilityRecoveryNotifier$Companion;", "", "<init>", "()V", "ACCESSIBILITY_REPAIR_DEEP_LINK", "", "buildRepairDeepLinkPendingIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "buildServiceUnresponsiveNotification", "Landroid/app/Notification;", "buildHomeLaunchPendingIntent", CustomerIOPushNotificationHandler.NOTIFICATION_REQUEST_CODE, "", "buildPermissionLostNotification", "buildGhostNotification", "kind", "Lcom/wispr/data/flowbar/GhostKind;", "updateAvailable", "", "alert", "buildGhostGuidePendingIntent", "buildGhostHomePendingIntent", "buildGhostUpdatePendingIntent", "EXTRA_START_IN_APP_UPDATE", "REQUEST_CODE", "REQUEST_CODE_UNRESPONSIVE", "REQUEST_CODE_GHOST_FIX", "REQUEST_CODE_GHOST_OPEN", "REQUEST_CODE_GHOST_UPDATE", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PendingIntent buildHomeLaunchPendingIntent$default(Companion companion, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = AccessibilityRecoveryNotifier.REQUEST_CODE_UNRESPONSIVE;
            }
            return companion.buildHomeLaunchPendingIntent(context, i);
        }

        public final PendingIntent buildGhostGuidePendingIntent(Context context, GhostKind kind) {
            context.getClass();
            kind.getClass();
            Intent newIntent = AccessibilitySettingsPipActivity.INSTANCE.newIntent(context, AccessibilitySettingsPipActivity.PipContentMode.GHOST_GUIDE, kind);
            newIntent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, AccessibilityRecoveryNotifier.REQUEST_CODE_GHOST_FIX, newIntent, 201326592);
            activity.getClass();
            return activity;
        }

        public final PendingIntent buildGhostHomePendingIntent(Context context) {
            context.getClass();
            return buildHomeLaunchPendingIntent(context, AccessibilityRecoveryNotifier.REQUEST_CODE_GHOST_OPEN);
        }

        public final Notification buildGhostNotification(Context context, GhostKind kind, boolean updateAvailable, boolean alert) {
            context.getClass();
            kind.getClass();
            PendingIntent buildGhostGuidePendingIntent = buildGhostGuidePendingIntent(context, kind);
            z34 z34Var = new z34(context, AccessibilityStatusNotification.CHANNEL_ID);
            z34Var.f44017e = z34.m21476c(context.getString(R.string.accessibility_ghost_notification_title));
            z34Var.f44018f = z34.m21476c(context.getString(R.string.accessibility_ghost_notification_body));
            x34 x34Var = new x34();
            x34Var.f42034d = z34.m21476c(context.getString(R.string.accessibility_ghost_notification_body));
            z34Var.m21480e(x34Var);
            z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
            z34Var.f44019g = buildGhostGuidePendingIntent;
            z34Var.f44026n = "err";
            z34Var.f44029q = 1;
            z34Var.m21479d(16, true);
            z34Var.m21479d(8, !alert);
            z34Var.f44022j = 1;
            z34Var.m21477a(0, buildGhostGuidePendingIntent, context.getString(R.string.accessibility_ghost_notification_action_fix));
            z34Var.m21477a(0, buildGhostHomePendingIntent(context), context.getString(R.string.accessibility_ghost_notification_action_open));
            if (updateAvailable) {
                z34Var.m21477a(0, buildGhostUpdatePendingIntent(context), context.getString(R.string.accessibility_ghost_notification_action_update));
            }
            Notification m21478b = z34Var.m21478b();
            m21478b.getClass();
            return m21478b;
        }

        public final PendingIntent buildGhostUpdatePendingIntent(Context context) {
            context.getClass();
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.putExtra(AccessibilityRecoveryNotifier.EXTRA_START_IN_APP_UPDATE, true);
            intent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, AccessibilityRecoveryNotifier.REQUEST_CODE_GHOST_UPDATE, intent, 201326592);
            activity.getClass();
            return activity;
        }

        public final PendingIntent buildHomeLaunchPendingIntent(Context context, int requestCode) {
            context.getClass();
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(335544320);
            } else {
                launchIntentForPackage = new Intent("android.intent.action.MAIN");
                launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
                launchIntentForPackage.setPackage(context.getPackageName());
                launchIntentForPackage.setFlags(335544320);
            }
            PendingIntent activity = PendingIntent.getActivity(context, requestCode, launchIntentForPackage, 201326592);
            activity.getClass();
            return activity;
        }

        public final Notification buildPermissionLostNotification(Context context) {
            context.getClass();
            z34 z34Var = new z34(context, AccessibilityStatusNotification.CHANNEL_ID);
            z34Var.f44017e = z34.m21476c(context.getString(R.string.accessibility_recovery_notification_title));
            z34Var.f44018f = z34.m21476c(context.getString(R.string.accessibility_recovery_notification_body));
            z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
            z34Var.f44019g = buildRepairDeepLinkPendingIntent(context);
            z34Var.m21479d(16, true);
            z34Var.m21479d(8, false);
            z34Var.f44022j = 1;
            Notification m21478b = z34Var.m21478b();
            m21478b.getClass();
            return m21478b;
        }

        public final PendingIntent buildRepairDeepLinkPendingIntent(Context context) {
            context.getClass();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(AccessibilityRecoveryNotifier.ACCESSIBILITY_REPAIR_DEEP_LINK));
            intent.setPackage(context.getPackageName());
            intent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, AccessibilityRecoveryNotifier.REQUEST_CODE, intent, 201326592);
            activity.getClass();
            return activity;
        }

        public final Notification buildServiceUnresponsiveNotification(Context context) {
            context.getClass();
            z34 z34Var = new z34(context, AccessibilityStatusNotification.CHANNEL_ID);
            z34Var.f44017e = z34.m21476c(context.getString(R.string.accessibility_recovery_unresponsive_notification_title));
            z34Var.f44018f = z34.m21476c(context.getString(R.string.accessibility_recovery_unresponsive_notification_body));
            z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
            z34Var.f44019g = buildHomeLaunchPendingIntent$default(this, context, 0, 2, null);
            z34Var.m21479d(16, true);
            z34Var.m21479d(8, false);
            z34Var.f44022j = 1;
            Notification m21478b = z34Var.m21478b();
            m21478b.getClass();
            return m21478b;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AccessibilityRecoveryNotifier(Context context, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : function1);
    }
}

// ===== FILE: com/wispr/flowapp/notification/AccessibilityStatusNotification.java =====
package com.wispr.flowapp.notification;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/notification/AccessibilityStatusNotification;", "", "<init>", "()V", "CHANNEL_ID", "", "CHANNEL_NAME", "CHANNEL_DESCRIPTION", "NOTIFICATION_ID", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityStatusNotification {
    public static final int $stable = 0;
    public static final String CHANNEL_DESCRIPTION = "Alerts when Wispr Flow's accessibility service needs to be (re-)enabled";
    public static final String CHANNEL_ID = "accessibility_status_channel";
    public static final String CHANNEL_NAME = "Accessibility Status";
    public static final AccessibilityStatusNotification INSTANCE = new AccessibilityStatusNotification();
    public static final int NOTIFICATION_ID = 901;

    private AccessibilityStatusNotification() {
    }
}

// ===== FILE: com/wispr/flowapp/notification/C1846x729d941e.java =====
package com.wispr.flowapp.notification;

import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3249a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

@Metadata(m14735d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14736d2 = {"com/wispr/flowapp/notification/WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1846x729d941e extends AbstractC3249a implements CoroutineExceptionHandler {
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1846x729d941e(CoroutineExceptionHandler.Key key, WordLimitNotificationCoordinator wordLimitNotificationCoordinator) {
        super(key);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        FlowLoggerKt.loge(KotlinExtensionKt.tag(this.this$0), "Uncaught exception in WordLimitNotificationCoordinator scope", exception);
    }
}

// ===== FILE: com/wispr/flowapp/notification/C1847xec1e97b1.java =====
package com.wispr.flowapp.notification;

import com.wispr.flowapp.notification.NotificationBand;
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
/* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1 */
/* loaded from: classes2.dex */
public final class C1847xec1e97b1 implements Flow<NotificationBand> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ NotificationBand.Companion receiver$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C1847xec1e97b1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;
        final /* synthetic */ NotificationBand.Companion receiver$inlined;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector, NotificationBand.Companion companion) {
            this.$this_unsafeFlow = flowCollector;
            this.receiver$inlined = companion;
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
                        NotificationBand m6594of = this.receiver$inlined.m6594of((WordLimitState) obj);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(m6594of, anonymousClass1) == coroutineSingletons) {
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

    public C1847xec1e97b1(Flow flow, NotificationBand.Companion companion) {
        this.$this_unsafeTransform$inlined = flow;
        this.receiver$inlined = companion;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        AnonymousClass1 anonymousClass1;
        int i;
        if (nv0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) nv0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                Object obj = anonymousClass1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = anonymousClass1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(flowCollector, this.receiver$inlined);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 1;
                    if (flow.collect(anonymousClass2, anonymousClass1) == coroutineSingletons) {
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
        anonymousClass1 = new AnonymousClass1(nv0Var);
        Object obj2 = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = anonymousClass1.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/notification/GhostNotificationPolicy.java =====
package com.wispr.flowapp.notification;

import com.wispr.shared.analytics.RecoverySurface;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/notification/GhostNotificationPolicy;", "", "<init>", "()V", "shouldAlert", "", "lastAlertAtMs", "", "nowMs", "realertHours", "surfaceFor", "Lcom/wispr/shared/analytics/RecoverySurface;", "notificationsOn", "channelBlocked", "cardAvailable", "HOUR_MS", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostNotificationPolicy {
    public static final int $stable = 0;
    private static final long HOUR_MS = 3600000;
    public static final GhostNotificationPolicy INSTANCE = new GhostNotificationPolicy();

    private GhostNotificationPolicy() {
    }

    public final boolean shouldAlert(long lastAlertAtMs, long nowMs, long realertHours) {
        return lastAlertAtMs <= 0 || lastAlertAtMs > nowMs || nowMs - lastAlertAtMs >= realertHours * 3600000;
    }

    public final RecoverySurface surfaceFor(boolean notificationsOn, boolean channelBlocked, boolean cardAvailable) {
        return (!notificationsOn || channelBlocked) ? (notificationsOn && channelBlocked && cardAvailable) ? RecoverySurface.CARD : !notificationsOn ? RecoverySurface.TOAST : RecoverySurface.NONE : RecoverySurface.HEADS_UP_CHANNEL;
    }
}

// ===== FILE: com/wispr/flowapp/notification/NotificationBand.java =====
package com.wispr.flowapp.notification;

import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;
import p000.ra0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/notification/NotificationBand;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "NONE", "WARNING", "SOFT_LIMIT", "HARD_CAP", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class NotificationBand {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ NotificationBand[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final NotificationBand UNKNOWN = new NotificationBand("UNKNOWN", 0);
    public static final NotificationBand NONE = new NotificationBand("NONE", 1);
    public static final NotificationBand WARNING = new NotificationBand("WARNING", 2);
    public static final NotificationBand SOFT_LIMIT = new NotificationBand("SOFT_LIMIT", 3);
    public static final NotificationBand HARD_CAP = new NotificationBand("HARD_CAP", 4);

    private static final /* synthetic */ NotificationBand[] $values() {
        return new NotificationBand[]{UNKNOWN, NONE, WARNING, SOFT_LIMIT, HARD_CAP};
    }

    static {
        NotificationBand[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private NotificationBand(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static NotificationBand valueOf(String str) {
        return (NotificationBand) Enum.valueOf(NotificationBand.class, str);
    }

    public static NotificationBand[] values() {
        return (NotificationBand[]) $VALUES.clone();
    }

    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/notification/NotificationBand$Companion;", "", "<init>", "()V", "of", "Lcom/wispr/flowapp/notification/NotificationBand;", "state", "Lcom/wispr/payment/wordlimit/WordLimitState;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: of */
        public final NotificationBand m6594of(WordLimitState state) {
            state.getClass();
            if (Intrinsics.m14858c(state, WordLimitState.Unknown.INSTANCE)) {
                return NotificationBand.UNKNOWN;
            }
            if (Intrinsics.m14858c(state, WordLimitState.None.INSTANCE)) {
                return NotificationBand.NONE;
            }
            if (state instanceof WordLimitState.Warning) {
                return NotificationBand.WARNING;
            }
            if (state instanceof WordLimitState.Exhausted) {
                return NotificationBand.SOFT_LIMIT;
            }
            if (state instanceof WordLimitState.HardCapped) {
                return NotificationBand.HARD_CAP;
            }
            ra0.m18540d();
            return null;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/notification/ReviewNudgeNotifier.java =====
package com.wispr.flowapp.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.wispr.flowapp.R;
import com.wispr.flowapp.activity.MainActivity;
import com.wispr.flowapp.service.FlowService;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.c44;
import p000.z34;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/notification/ReviewNudgeNotifier;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "postReviewNudge", "", "isChannelBlocked", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ReviewNudgeNotifier {
    public static final String CHANNEL_DESCRIPTION = "Occasional prompts to rate or give feedback on Wispr Flow";
    public static final String CHANNEL_ID = "review_nudge_channel";
    public static final String CHANNEL_NAME = "App Feedback";
    public static final int NOTIFICATION_ID = 902;
    private static final int REQUEST_CODE = 9021;
    private final Context context;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ReviewNudgeNotifier(Context context) {
        context.getClass();
        this.context = context;
    }

    public final boolean isChannelBlocked() {
        NotificationChannel notificationChannel;
        try {
            Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null && (notificationChannel = notificationManager.getNotificationChannel(CHANNEL_ID)) != null) {
                if (notificationChannel.getImportance() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "ReviewNudgeNotifier: isChannelBlocked check failed", (Throwable) e);
            return false;
        }
    }

    public final boolean postReviewNudge() {
        try {
            if (!c44.m2841a(this.context).f8439a.areNotificationsEnabled()) {
                return false;
            }
            Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
            systemService.getClass();
            NotificationManager notificationManager = (NotificationManager) systemService;
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3);
            notificationChannel.setDescription(CHANNEL_DESCRIPTION);
            notificationManager.createNotificationChannel(notificationChannel);
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(CHANNEL_ID);
            if (notificationChannel2 != null && notificationChannel2.getImportance() == 0) {
                return false;
            }
            notificationManager.notify(NOTIFICATION_ID, INSTANCE.buildReviewNudgeNotification(this.context));
            return true;
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "ReviewNudgeNotifier: failed to post review nudge", (Throwable) e);
            return false;
        }
    }

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/notification/ReviewNudgeNotifier$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "CHANNEL_NAME", "CHANNEL_DESCRIPTION", "NOTIFICATION_ID", "", "cancel", "", "context", "Landroid/content/Context;", "REQUEST_CODE", "buildReviewNudgeNotification", "Landroid/app/Notification;", "buildReviewNudgePendingIntent", "Landroid/app/PendingIntent;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Notification buildReviewNudgeNotification(Context context) {
            context.getClass();
            z34 z34Var = new z34(context, ReviewNudgeNotifier.CHANNEL_ID);
            z34Var.f44017e = z34.m21476c(context.getString(R.string.review_notification_title));
            z34Var.f44018f = z34.m21476c(context.getString(R.string.review_notification_text));
            z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
            z34Var.f44019g = buildReviewNudgePendingIntent(context);
            z34Var.m21479d(16, true);
            z34Var.f44022j = 0;
            Notification m21478b = z34Var.m21478b();
            m21478b.getClass();
            return m21478b;
        }

        public final PendingIntent buildReviewNudgePendingIntent(Context context) {
            context.getClass();
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.putExtra(FlowService.EXTRA_SHOW_REVIEW_NUDGE, true);
            intent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, ReviewNudgeNotifier.REQUEST_CODE, intent, 201326592);
            activity.getClass();
            return activity;
        }

        public final void cancel(Context context) {
            context.getClass();
            try {
                c44.m2841a(context).f8439a.cancel(null, ReviewNudgeNotifier.NOTIFICATION_ID);
            } catch (Exception e) {
                FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "ReviewNudgeNotifier: cancel failed", (Throwable) e);
            }
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator$start$1.java =====
package com.wispr.flowapp.notification;

import com.wispr.payment.wordlimit.WordLimitEngine;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import p000.c62;
import p000.nv0;
import p000.r52;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_AMHARIC_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitNotificationCoordinator$start$1(WordLimitNotificationCoordinator wordLimitNotificationCoordinator, nv0<? super WordLimitNotificationCoordinator$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitNotificationCoordinator$start$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitNotificationCoordinator$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordLimitEngine wordLimitEngine;
        WordLimitNotifier wordLimitNotifier;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            wordLimitEngine = this.this$0.wordLimitEngine;
            Flow m15468k = FlowKt.m15468k(new C1847xec1e97b1(wordLimitEngine.getWordLimitStateFlow(), NotificationBand.INSTANCE));
            wordLimitNotifier = this.this$0.notifier;
            C18482 c18482 = new C18482(wordLimitNotifier);
            this.label = 1;
            if (m15468k.collect(c18482, this) == coroutineSingletons) {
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

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$1$2 */
    public static final /* synthetic */ class C18482 implements FlowCollector, c62 {
        final /* synthetic */ WordLimitNotifier $tmp0;

        public C18482(WordLimitNotifier wordLimitNotifier) {
            this.$tmp0 = wordLimitNotifier;
        }

        public final Object emit(NotificationBand notificationBand, nv0<? super Unit> nv0Var) {
            this.$tmp0.reconcile(notificationBand);
            return Unit.f27308a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof FlowCollector) && (obj instanceof c62)) {
                return Intrinsics.m14858c(getFunctionDelegate(), ((c62) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p000.c62
        public final r52 getFunctionDelegate() {
            return new AdaptedFunctionReference(2, this.$tmp0, WordLimitNotifier.class, "reconcile", "reconcile(Lcom/wispr/flowapp/notification/NotificationBand;)V", 4);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
            return emit((NotificationBand) obj, (nv0<? super Unit>) nv0Var);
        }
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator$start$2.java =====
package com.wispr.flowapp.notification;

import androidx.lifecycle.C0512p;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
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
@sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$2", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator$start$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitNotificationCoordinator$start$2(WordLimitNotificationCoordinator wordLimitNotificationCoordinator, nv0<? super WordLimitNotificationCoordinator$start$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitNotificationCoordinator$start$2(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitNotificationCoordinator$start$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f5621L;
        C0512p c0512p = ProcessLifecycleOwner.f5621L.f5622A;
        final WordLimitNotificationCoordinator wordLimitNotificationCoordinator = this.this$0;
        c0512p.addObserver(new DefaultLifecycleObserver() { // from class: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$2.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onCreate(ec3 ec3Var) {
                super.onCreate(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onDestroy(ec3 ec3Var) {
                super.onDestroy(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onPause(ec3 ec3Var) {
                super.onPause(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onResume(ec3 ec3Var) {
                super.onResume(ec3Var);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStart(ec3 owner) {
                owner.getClass();
                WordLimitNotificationCoordinator.this.onForeground();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ void onStop(ec3 ec3Var) {
                super.onStop(ec3Var);
            }
        });
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator$start$3.java =====
package com.wispr.flowapp.notification;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.wordlimit.HardCapLock;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.shared.analytics.AnalyticsEvent;
import flow_api.p014v1.LanguageOuterClass;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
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
import p000.um3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$3", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_MYANMAR_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator$start$3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitNotificationCoordinator$start$3(WordLimitNotificationCoordinator wordLimitNotificationCoordinator, nv0<? super WordLimitNotificationCoordinator$start$3> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitNotificationCoordinator$start$3(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitNotificationCoordinator$start$3) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordLimitEngine wordLimitEngine;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            wordLimitEngine = this.this$0.wordLimitEngine;
            SharedFlow<HardCapLock> hardCapLocks = wordLimitEngine.getHardCapLocks();
            final WordLimitNotificationCoordinator wordLimitNotificationCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$3.1
                public final Object emit(HardCapLock hardCapLock, nv0<? super Unit> nv0Var) {
                    AnalyticsInteractor analyticsInteractor;
                    WordLimitEngine wordLimitEngine2;
                    analyticsInteractor = WordLimitNotificationCoordinator.this.analyticsInteractor;
                    Map m19856b = um3.m19856b(new Pair("words_used", new Integer(hardCapLock.getWordsUsed())));
                    wordLimitEngine2 = WordLimitNotificationCoordinator.this.wordLimitEngine;
                    AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.MonetizationEvent.WordLimitHardCapLocked(C3248c.m14842j(m19856b, ((WeeklyWordLimitsSnapshot) wordLimitEngine2.getWeeklyWordLimitsStateFlow().getValue()).analyticsProperties())), null, null, null, null, 30, null);
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((HardCapLock) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (hardCapLocks.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator$start$4.java =====
package com.wispr.flowapp.notification;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.wordlimit.HardCapUnlock;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.shared.analytics.AnalyticsEvent;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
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
@sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$4", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SUNDANESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator$start$4 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitNotificationCoordinator$start$4(WordLimitNotificationCoordinator wordLimitNotificationCoordinator, nv0<? super WordLimitNotificationCoordinator$start$4> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitNotificationCoordinator$start$4(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitNotificationCoordinator$start$4) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordLimitEngine wordLimitEngine;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            wordLimitEngine = this.this$0.wordLimitEngine;
            SharedFlow<HardCapUnlock> hardCapUnlocks = wordLimitEngine.getHardCapUnlocks();
            final WordLimitNotificationCoordinator wordLimitNotificationCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$4.1
                public final Object emit(HardCapUnlock hardCapUnlock, nv0<? super Unit> nv0Var) {
                    AnalyticsInteractor analyticsInteractor;
                    analyticsInteractor = WordLimitNotificationCoordinator.this.analyticsInteractor;
                    AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.MonetizationEvent.WordLimitHardCapUnlocked(C3248c.m14838f(new Pair("held_presses", new Integer(hardCapUnlock.getHeldPresses())), new Pair("ms_since_first_hold", new Long(hardCapUnlock.getMsSinceFirstHold())), new Pair("ms_since_last_hold", new Long(hardCapUnlock.getMsSinceLastHold())))), null, null, null, null, 30, null);
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((HardCapUnlock) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (hardCapUnlocks.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator$start$5.java =====
package com.wispr.flowapp.notification;

import com.wispr.payment.repository.PlanState;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.wordlimit.WordLimitEngine;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$5", m19201f = "WordLimitNotificationCoordinator.kt", m19202l = {118}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator$start$5 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ WordLimitNotificationCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordLimitNotificationCoordinator$start$5(WordLimitNotificationCoordinator wordLimitNotificationCoordinator, nv0<? super WordLimitNotificationCoordinator$start$5> nv0Var) {
        super(2, nv0Var);
        this.this$0 = wordLimitNotificationCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WordLimitNotificationCoordinator$start$5(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WordLimitNotificationCoordinator$start$5) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PlanStateOverrideSource planStateOverrideSource;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            planStateOverrideSource = this.this$0.overrideSource;
            FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 m15471n = FlowKt.m15471n(planStateOverrideSource.getOverride(), 1);
            final WordLimitNotificationCoordinator wordLimitNotificationCoordinator = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.notification.WordLimitNotificationCoordinator$start$5.1
                public final Object emit(PlanState.PlanLoaded planLoaded, nv0<? super Unit> nv0Var) {
                    WordLimitEngine wordLimitEngine;
                    wordLimitEngine = WordLimitNotificationCoordinator.this.wordLimitEngine;
                    wordLimitEngine.requestSync(true);
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((PlanState.PlanLoaded) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15471n.collect(flowCollector, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator.java =====
package com.wispr.flowapp.notification;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.payment.wordlimit.WordLimitState;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;

@Metadata(m14735d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f BE\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0002\b\u0012¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\"Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0000¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotificationCoordinator;", "", "wordLimitEngine", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "paymentRepository", "Lcom/wispr/payment/repository/PaymentRepository;", "overrideSource", "Lcom/wispr/payment/repository/PlanStateOverrideSource;", "notifier", "Lcom/wispr/flowapp/notification/WordLimitNotifier;", "monetizationGate", "Lcom/wispr/payment/MonetizationGate;", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "weeklyWordLimitsEnrollment", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;", "<init>", "(Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/payment/repository/PlanStateOverrideSource;Lcom/wispr/flowapp/notification/WordLimitNotifier;Lcom/wispr/payment/MonetizationGate;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsEnrollmentCoordinator;)V", "Ljavax/inject/Inject;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastSyncAtMillis", "Ljava/util/concurrent/atomic/AtomicLong;", "lastPlanRefreshAtMillis", "start", "", "onForeground", "ForegroundPlan", "Companion", "app", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator {
    private static final long AT_LIMIT_PLAN_REFRESH_INTERVAL_MS = 30000;
    private static final long FOREGROUND_PLAN_REFRESH_INTERVAL_MS = 300000;
    private static final long FOREGROUND_SYNC_MIN_INTERVAL_MS = 60000;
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

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotificationCoordinator$ForegroundPlan;", "", "refreshPlan", "", "sync", "<init>", "(ZZ)V", "getRefreshPlan", "()Z", "getSync", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ForegroundPlan {
        public static final int $stable = 0;
        private final boolean refreshPlan;
        private final boolean sync;

        public ForegroundPlan(boolean z, boolean z2) {
            this.refreshPlan = z;
            this.sync = z2;
        }

        public static /* synthetic */ ForegroundPlan copy$default(ForegroundPlan foregroundPlan, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = foregroundPlan.refreshPlan;
            }
            if ((i & 2) != 0) {
                z2 = foregroundPlan.sync;
            }
            return foregroundPlan.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getRefreshPlan() {
            return this.refreshPlan;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getSync() {
            return this.sync;
        }

        public final ForegroundPlan copy(boolean refreshPlan, boolean sync) {
            return new ForegroundPlan(refreshPlan, sync);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ForegroundPlan)) {
                return false;
            }
            ForegroundPlan foregroundPlan = (ForegroundPlan) other;
            return this.refreshPlan == foregroundPlan.refreshPlan && this.sync == foregroundPlan.sync;
        }

        public final boolean getRefreshPlan() {
            return this.refreshPlan;
        }

        public final boolean getSync() {
            return this.sync;
        }

        public int hashCode() {
            return Boolean.hashCode(this.sync) + (Boolean.hashCode(this.refreshPlan) * 31);
        }

        public String toString() {
            return "ForegroundPlan(refreshPlan=" + this.refreshPlan + ", sync=" + this.sync + ")";
        }
    }

    public WordLimitNotificationCoordinator(WordLimitEngine wordLimitEngine, PaymentRepository paymentRepository, PlanStateOverrideSource planStateOverrideSource, WordLimitNotifier wordLimitNotifier, MonetizationGate monetizationGate, AnalyticsInteractor analyticsInteractor, WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator) {
        wordLimitEngine.getClass();
        paymentRepository.getClass();
        planStateOverrideSource.getClass();
        wordLimitNotifier.getClass();
        monetizationGate.getClass();
        analyticsInteractor.getClass();
        weeklyWordLimitsEnrollmentCoordinator.getClass();
        this.wordLimitEngine = wordLimitEngine;
        this.paymentRepository = paymentRepository;
        this.overrideSource = planStateOverrideSource;
        this.notifier = wordLimitNotifier;
        this.monetizationGate = monetizationGate;
        this.analyticsInteractor = analyticsInteractor;
        this.weeklyWordLimitsEnrollment = weeklyWordLimitsEnrollmentCoordinator;
        C1846x729d941e c1846x729d941e = new C1846x729d941e(CoroutineExceptionHandler.Key.f28577d, this);
        this.coroutineExceptionHandler = c1846x729d941e;
        this.coroutineScope = CoroutineScopeKt.m15287a(Dispatchers.f28594a.plus(SupervisorKt.m15376b()).plus(c1846x729d941e));
        this.started = new AtomicBoolean(false);
        this.lastSyncAtMillis = new AtomicLong(0L);
        this.lastPlanRefreshAtMillis = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onForeground() {
        this.weeklyWordLimitsEnrollment.onAppForegrounded();
        long currentTimeMillis = System.currentTimeMillis();
        Companion companion = INSTANCE;
        ForegroundPlan foregroundPlan = companion.foregroundPlan(this.monetizationGate.isEnabled(), currentTimeMillis, this.lastPlanRefreshAtMillis.get(), this.lastSyncAtMillis.get(), companion.isAtLimit((WordLimitState) this.wordLimitEngine.getWordLimitStateFlow().getValue()));
        if (foregroundPlan.getRefreshPlan()) {
            this.lastPlanRefreshAtMillis.set(currentTimeMillis);
            this.paymentRepository.refresh();
        }
        if (foregroundPlan.getSync()) {
            this.lastSyncAtMillis.set(currentTimeMillis);
            this.wordLimitEngine.requestSync(true);
        }
    }

    public final void start() {
        if (this.started.compareAndSet(false, true)) {
            this.weeklyWordLimitsEnrollment.start();
            BuildersKt.m15240d(this.coroutineScope, null, null, new WordLimitNotificationCoordinator$start$1(this, null), 3);
            BuildersKt.m15240d(this.coroutineScope, MainDispatcherLoader.f29212a, null, new WordLimitNotificationCoordinator$start$2(this, null), 2);
            BuildersKt.m15240d(this.coroutineScope, null, null, new WordLimitNotificationCoordinator$start$3(this, null), 3);
            BuildersKt.m15240d(this.coroutineScope, null, null, new WordLimitNotificationCoordinator$start$4(this, null), 3);
            BuildersKt.m15240d(this.coroutineScope, null, null, new WordLimitNotificationCoordinator$start$5(this, null), 3);
        }
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ0\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotificationCoordinator$Companion;", "", "<init>", "()V", "FOREGROUND_SYNC_MIN_INTERVAL_MS", "", "FOREGROUND_PLAN_REFRESH_INTERVAL_MS", "AT_LIMIT_PLAN_REFRESH_INTERVAL_MS", "isAtLimit", "", "state", "Lcom/wispr/payment/wordlimit/WordLimitState;", "foregroundPlan", "Lcom/wispr/flowapp/notification/WordLimitNotificationCoordinator$ForegroundPlan;", "gateEnabled", "nowMillis", "lastPlanRefreshAtMillis", "lastSyncAtMillis", "atLimit", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ForegroundPlan foregroundPlan(boolean gateEnabled, long nowMillis, long lastPlanRefreshAtMillis, long lastSyncAtMillis, boolean atLimit) {
            if (gateEnabled) {
                return new ForegroundPlan(nowMillis - lastPlanRefreshAtMillis >= (atLimit ? 30000L : 300000L), nowMillis - lastSyncAtMillis >= 60000);
            }
            return new ForegroundPlan(false, false);
        }

        public final boolean isAtLimit(WordLimitState state) {
            state.getClass();
            return state instanceof WordLimitState.HardCapped;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotificationCoordinator_Factory.java =====
package com.wispr.flowapp.notification;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanStateOverrideSource;
import com.wispr.payment.wordlimit.WeeklyWordLimitsEnrollmentCoordinator;
import com.wispr.payment.wordlimit.WordLimitEngine;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WordLimitNotificationCoordinator_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 notifierProvider;
    private final xw4 overrideSourceProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 weeklyWordLimitsEnrollmentProvider;
    private final xw4 wordLimitEngineProvider;

    private WordLimitNotificationCoordinator_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        this.wordLimitEngineProvider = xw4Var;
        this.paymentRepositoryProvider = xw4Var2;
        this.overrideSourceProvider = xw4Var3;
        this.notifierProvider = xw4Var4;
        this.monetizationGateProvider = xw4Var5;
        this.analyticsInteractorProvider = xw4Var6;
        this.weeklyWordLimitsEnrollmentProvider = xw4Var7;
    }

    public static WordLimitNotificationCoordinator_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        return new WordLimitNotificationCoordinator_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7);
    }

    public static WordLimitNotificationCoordinator newInstance(WordLimitEngine wordLimitEngine, PaymentRepository paymentRepository, PlanStateOverrideSource planStateOverrideSource, WordLimitNotifier wordLimitNotifier, MonetizationGate monetizationGate, AnalyticsInteractor analyticsInteractor, WeeklyWordLimitsEnrollmentCoordinator weeklyWordLimitsEnrollmentCoordinator) {
        return new WordLimitNotificationCoordinator(wordLimitEngine, paymentRepository, planStateOverrideSource, wordLimitNotifier, monetizationGate, analyticsInteractor, weeklyWordLimitsEnrollmentCoordinator);
    }

    @Override // p000.yw4
    public WordLimitNotificationCoordinator get() {
        return newInstance((WordLimitEngine) this.wordLimitEngineProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (PlanStateOverrideSource) this.overrideSourceProvider.get(), (WordLimitNotifier) this.notifierProvider.get(), (MonetizationGate) this.monetizationGateProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (WeeklyWordLimitsEnrollmentCoordinator) this.weeklyWordLimitsEnrollmentProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotifier.java =====
package com.wispr.flowapp.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.wispr.flowapp.R;
import com.wispr.flowapp.navigation.PlanPageIntents;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.wordlimit.WordLimitCopy;
import com.wispr.p010ui.payment.wordlimit.WordLimitCopyKt;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.payment.wordlimit.WordLimitNotification;
import com.wispr.payment.wordlimit.WordLimitPolicy;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.c44;
import p000.f35;
import p000.ra0;
import p000.sx2;
import p000.x34;
import p000.z34;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0003\u0012\u0013\u0014B\u001b\b\u0007\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u001a\u0002\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0015\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004\u0092\u0002\u0002\b\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0016Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier;", "", "context", "Landroid/content/Context;", "Ldagger/hilt/android/qualifiers/ApplicationContext;", "<init>", "(Landroid/content/Context;)V", "Ljavax/inject/Inject;", "channelCreated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "post", "", "kind", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "reconcile", "", "band", "Lcom/wispr/flowapp/notification/NotificationBand;", "Kind", "PostPlan", "Companion", "app", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class WordLimitNotifier {
    public static final String CHANNEL_DESCRIPTION = "Weekly word limit and subscription updates";
    public static final String CHANNEL_ID = "word_limit_alerts_v2_channel";
    public static final String CHANNEL_NAME = "Word limit alerts";
    private static final int LIMIT_REQUEST_CODE = 9032;
    private static final int SOFT_REQUEST_CODE = 9033;
    private static final int WARNING_REQUEST_CODE = 9031;
    private final AtomicBoolean channelCreated;
    private final Context context;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> LEGACY_CHANNEL_IDS = C3246b.m14801j("word_limit_alerts_channel", "subscription_alerts_channel");
    public static final int WARNING_NOTIFICATION_ID = 903;
    public static final int SOFT_NOTIFICATION_ID = 905;
    public static final int LIMIT_NOTIFICATION_ID = 904;
    private static final List<Integer> ALL_IDS = C3246b.m14801j(Integer.valueOf(WARNING_NOTIFICATION_ID), Integer.valueOf(SOFT_NOTIFICATION_ID), Integer.valueOf(LIMIT_NOTIFICATION_ID));

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000f2\u00020\u0001:\u0004\f\r\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "", "notificationId", "", "getNotificationId", "()I", "copyKind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getCopyKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "getWords", "Warning", "SoftLimit", "LimitReached", "Companion", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$LimitReached;", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$SoftLimit;", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$Warning;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Kind {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$Companion;", "", "<init>", "()V", "of", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", MonetizationViewModel.ENTRY_NOTIFICATION, "Lcom/wispr/payment/wordlimit/WordLimitNotification;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            /* renamed from: of */
            public final Kind m6595of(WordLimitNotification notification) {
                notification.getClass();
                Objects.checkIndex(0, 4);
                if (notification != null) {
                    if (notification instanceof WordLimitNotification.Warning) {
                        return new Warning(((WordLimitNotification.Warning) notification).getWordsRemaining());
                    }
                    if (notification instanceof WordLimitNotification.SoftLimit) {
                        return new SoftLimit(((WordLimitNotification.SoftLimit) notification).getResetEpochMillis());
                    }
                    if (notification instanceof WordLimitNotification.LimitReached) {
                        return new LimitReached(((WordLimitNotification.LimitReached) notification).getResetEpochMillis());
                    }
                }
                ra0.m18540d();
                return null;
            }
        }

        @Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$LimitReached;", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "resetEpochMillis", "", "<init>", "(J)V", "getResetEpochMillis", "()J", "notificationId", "", "getNotificationId", "()I", "copyKind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getCopyKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "getWords", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class LimitReached implements Kind {
            public static final int $stable = 0;
            private final long resetEpochMillis;

            public LimitReached(long j) {
                this.resetEpochMillis = j;
            }

            public static /* synthetic */ LimitReached copy$default(LimitReached limitReached, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = limitReached.resetEpochMillis;
                }
                return limitReached.copy(j);
            }

            /* renamed from: component1, reason: from getter */
            public final long getResetEpochMillis() {
                return this.resetEpochMillis;
            }

            public final LimitReached copy(long resetEpochMillis) {
                return new LimitReached(resetEpochMillis);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LimitReached) && this.resetEpochMillis == ((LimitReached) other).resetEpochMillis;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public WordLimitSheetKind getCopyKind() {
                return WordLimitSheetKind.HARD_CAP;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getNotificationId() {
                return WordLimitNotifier.LIMIT_NOTIFICATION_ID;
            }

            public final long getResetEpochMillis() {
                return this.resetEpochMillis;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getWords() {
                return 0;
            }

            public int hashCode() {
                return Long.hashCode(this.resetEpochMillis);
            }

            public String toString() {
                return sx2.m19179k(this.resetEpochMillis, "LimitReached(resetEpochMillis=", ")");
            }
        }

        @Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$SoftLimit;", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "resetEpochMillis", "", "<init>", "(J)V", "getResetEpochMillis", "()J", "notificationId", "", "getNotificationId", "()I", "copyKind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getCopyKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "getWords", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class SoftLimit implements Kind {
            public static final int $stable = 0;
            private final long resetEpochMillis;

            public SoftLimit(long j) {
                this.resetEpochMillis = j;
            }

            public static /* synthetic */ SoftLimit copy$default(SoftLimit softLimit, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = softLimit.resetEpochMillis;
                }
                return softLimit.copy(j);
            }

            /* renamed from: component1, reason: from getter */
            public final long getResetEpochMillis() {
                return this.resetEpochMillis;
            }

            public final SoftLimit copy(long resetEpochMillis) {
                return new SoftLimit(resetEpochMillis);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SoftLimit) && this.resetEpochMillis == ((SoftLimit) other).resetEpochMillis;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public WordLimitSheetKind getCopyKind() {
                return WordLimitSheetKind.SOFT_LIMIT;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getNotificationId() {
                return WordLimitNotifier.SOFT_NOTIFICATION_ID;
            }

            public final long getResetEpochMillis() {
                return this.resetEpochMillis;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getWords() {
                return 0;
            }

            public int hashCode() {
                return Long.hashCode(this.resetEpochMillis);
            }

            public String toString() {
                return sx2.m19179k(this.resetEpochMillis, "SoftLimit(resetEpochMillis=", ")");
            }
        }

        @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind$Warning;", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "wordsRemaining", "", "<init>", "(I)V", "getWordsRemaining", "()I", "notificationId", "getNotificationId", "copyKind", "Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "getCopyKind", "()Lcom/wispr/ui/payment/wordlimit/WordLimitSheetKind;", "words", "getWords", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Warning implements Kind {
            public static final int $stable = 0;
            private final int wordsRemaining;

            public Warning(int i) {
                this.wordsRemaining = i;
            }

            public static /* synthetic */ Warning copy$default(Warning warning, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = warning.wordsRemaining;
                }
                return warning.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getWordsRemaining() {
                return this.wordsRemaining;
            }

            public final Warning copy(int wordsRemaining) {
                return new Warning(wordsRemaining);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Warning) && this.wordsRemaining == ((Warning) other).wordsRemaining;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public WordLimitSheetKind getCopyKind() {
                return WordLimitSheetKind.WARNING;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getNotificationId() {
                return WordLimitNotifier.WARNING_NOTIFICATION_ID;
            }

            @Override // com.wispr.flowapp.notification.WordLimitNotifier.Kind
            public int getWords() {
                return this.wordsRemaining;
            }

            public final int getWordsRemaining() {
                return this.wordsRemaining;
            }

            public int hashCode() {
                return Integer.hashCode(this.wordsRemaining);
            }

            public String toString() {
                return sx2.m19177i(this.wordsRemaining, "Warning(wordsRemaining=", ")");
            }
        }

        WordLimitSheetKind getCopyKind();

        int getNotificationId();

        int getWords();
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$PostPlan;", "", "cancelIds", "", "", "notifyId", "<init>", "(Ljava/util/List;I)V", "getCancelIds", "()Ljava/util/List;", "getNotifyId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PostPlan {
        public static final int $stable = 8;
        private final List<Integer> cancelIds;
        private final int notifyId;

        public PostPlan(List<Integer> list, int i) {
            list.getClass();
            this.cancelIds = list;
            this.notifyId = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PostPlan copy$default(PostPlan postPlan, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = postPlan.cancelIds;
            }
            if ((i2 & 2) != 0) {
                i = postPlan.notifyId;
            }
            return postPlan.copy(list, i);
        }

        public final List<Integer> component1() {
            return this.cancelIds;
        }

        /* renamed from: component2, reason: from getter */
        public final int getNotifyId() {
            return this.notifyId;
        }

        public final PostPlan copy(List<Integer> cancelIds, int notifyId) {
            cancelIds.getClass();
            return new PostPlan(cancelIds, notifyId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostPlan)) {
                return false;
            }
            PostPlan postPlan = (PostPlan) other;
            return Intrinsics.m14858c(this.cancelIds, postPlan.cancelIds) && this.notifyId == postPlan.notifyId;
        }

        public final List<Integer> getCancelIds() {
            return this.cancelIds;
        }

        public final int getNotifyId() {
            return this.notifyId;
        }

        public int hashCode() {
            return Integer.hashCode(this.notifyId) + (this.cancelIds.hashCode() * 31);
        }

        public String toString() {
            return "PostPlan(cancelIds=" + this.cancelIds + ", notifyId=" + this.notifyId + ")";
        }
    }

    public WordLimitNotifier(Context context) {
        context.getClass();
        this.context = context;
        this.channelCreated = new AtomicBoolean(false);
    }

    public final boolean post(Kind kind) {
        kind.getClass();
        try {
            if (c44.m2841a(this.context).f8439a.areNotificationsEnabled()) {
                Object systemService = this.context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
                systemService.getClass();
                NotificationManager notificationManager = (NotificationManager) systemService;
                if (!this.channelCreated.get()) {
                    NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 4);
                    notificationChannel.setDescription(CHANNEL_DESCRIPTION);
                    notificationChannel.enableVibration(true);
                    notificationManager.createNotificationChannel(notificationChannel);
                    Iterator<T> it = LEGACY_CHANNEL_IDS.iterator();
                    while (it.hasNext()) {
                        notificationManager.deleteNotificationChannel((String) it.next());
                    }
                    this.channelCreated.set(true);
                }
                NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(CHANNEL_ID);
                if (notificationChannel2 == null || notificationChannel2.getImportance() != 0) {
                    PostPlan postPlan = INSTANCE.postPlan(kind);
                    Iterator<T> it2 = postPlan.getCancelIds().iterator();
                    while (it2.hasNext()) {
                        notificationManager.cancel(((Number) it2.next()).intValue());
                    }
                    notificationManager.notify(postPlan.getNotifyId(), INSTANCE.buildNotification(this.context, kind, System.currentTimeMillis()));
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "WordLimitNotifier: failed to post " + f35.f17688a.getOrCreateKotlinClass(kind.getClass()).getSimpleName(), (Throwable) e);
            return false;
        }
    }

    public final void reconcile(NotificationBand band) {
        band.getClass();
        List<Integer> staleIdsFor = INSTANCE.staleIdsFor(band);
        if (staleIdsFor.isEmpty()) {
            return;
        }
        try {
            c44 m2841a = c44.m2841a(this.context);
            Iterator<T> it = staleIdsFor.iterator();
            while (it.hasNext()) {
                m2841a.f8439a.cancel(null, ((Number) it.next()).intValue());
            }
        } catch (Exception e) {
            FlowLoggerKt.logw(KotlinExtensionKt.tag(this), "WordLimitNotifier: failed to reconcile " + band, (Throwable) e);
        }
    }

    @Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, m14736d2 = {"Lcom/wispr/flowapp/notification/WordLimitNotifier$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "LEGACY_CHANNEL_IDS", "", "getLEGACY_CHANNEL_IDS", "()Ljava/util/List;", "CHANNEL_NAME", "CHANNEL_DESCRIPTION", "WARNING_NOTIFICATION_ID", "", "LIMIT_NOTIFICATION_ID", "SOFT_NOTIFICATION_ID", "ALL_IDS", "getALL_IDS", "WARNING_REQUEST_CODE", "LIMIT_REQUEST_CODE", "SOFT_REQUEST_CODE", "postPlan", "Lcom/wispr/flowapp/notification/WordLimitNotifier$PostPlan;", "kind", "Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;", "staleIdsFor", "band", "Lcom/wispr/flowapp/notification/NotificationBand;", "timeoutMillis", "", "nowMillis", "(Lcom/wispr/flowapp/notification/WordLimitNotifier$Kind;J)Ljava/lang/Long;", "buildNotification", "Landroid/app/Notification;", "context", "Landroid/content/Context;", "buildPendingIntent", "Landroid/app/PendingIntent;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[NotificationBand.values().length];
                try {
                    iArr[NotificationBand.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NotificationBand.NONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NotificationBand.WARNING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[NotificationBand.SOFT_LIMIT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[NotificationBand.HARD_CAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Notification buildNotification(Context context, Kind kind, long nowMillis) {
            context.getClass();
            kind.getClass();
            Resources resources = context.getResources();
            resources.getClass();
            WordLimitCopy resolveWordLimitCopy = WordLimitCopyKt.resolveWordLimitCopy(resources, kind.getCopyKind());
            PendingIntent buildPendingIntent = buildPendingIntent(context, kind);
            z34 z34Var = new z34(context, WordLimitNotifier.CHANNEL_ID);
            z34Var.f44017e = z34.m21476c(resolveWordLimitCopy.getTitle());
            z34Var.f44018f = z34.m21476c(resolveWordLimitCopy.getBody());
            x34 x34Var = new x34();
            x34Var.f42034d = z34.m21476c(resolveWordLimitCopy.getBody());
            z34Var.m21480e(x34Var);
            z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
            z34Var.f44019g = buildPendingIntent;
            z34Var.m21477a(0, buildPendingIntent, resolveWordLimitCopy.getCtaLabel());
            z34Var.m21479d(16, true);
            z34Var.f44022j = 1;
            Long timeoutMillis = timeoutMillis(kind, nowMillis);
            if (timeoutMillis != null) {
                z34Var.f44031s = timeoutMillis.longValue();
            }
            Notification m21478b = z34Var.m21478b();
            m21478b.getClass();
            return m21478b;
        }

        public final PendingIntent buildPendingIntent(Context context, Kind kind) {
            int i;
            context.getClass();
            kind.getClass();
            Intent openPlanPage = PlanPageIntents.INSTANCE.openPlanPage(context, MonetizationViewModel.ENTRY_NOTIFICATION, true);
            Objects.checkIndex(0, 4);
            if (kind != null) {
                if (kind instanceof Kind.Warning) {
                    i = WordLimitNotifier.WARNING_REQUEST_CODE;
                } else if (kind instanceof Kind.SoftLimit) {
                    i = WordLimitNotifier.SOFT_REQUEST_CODE;
                } else if (kind instanceof Kind.LimitReached) {
                    i = WordLimitNotifier.LIMIT_REQUEST_CODE;
                }
                PendingIntent activity = PendingIntent.getActivity(context, i, openPlanPage, 201326592);
                activity.getClass();
                return activity;
            }
            ra0.m18540d();
            return null;
        }

        public final List<Integer> getALL_IDS() {
            return WordLimitNotifier.ALL_IDS;
        }

        public final List<String> getLEGACY_CHANNEL_IDS() {
            return WordLimitNotifier.LEGACY_CHANNEL_IDS;
        }

        public final PostPlan postPlan(Kind kind) {
            kind.getClass();
            return new PostPlan(getALL_IDS(), kind.getNotificationId());
        }

        public final List<Integer> staleIdsFor(NotificationBand band) {
            Integer valueOf = Integer.valueOf(WordLimitNotifier.LIMIT_NOTIFICATION_ID);
            Integer valueOf2 = Integer.valueOf(WordLimitNotifier.SOFT_NOTIFICATION_ID);
            Integer valueOf3 = Integer.valueOf(WordLimitNotifier.WARNING_NOTIFICATION_ID);
            band.getClass();
            int i = WhenMappings.$EnumSwitchMapping$0[band.ordinal()];
            if (i == 1) {
                return EmptyList.f27311d;
            }
            if (i == 2) {
                return getALL_IDS();
            }
            if (i == 3) {
                return C3246b.m14801j(valueOf2, valueOf);
            }
            if (i == 4) {
                return C3246b.m14801j(valueOf3, valueOf);
            }
            if (i == 5) {
                return C3246b.m14801j(valueOf3, valueOf2);
            }
            ra0.m18540d();
            return null;
        }

        public final Long timeoutMillis(Kind kind, long nowMillis) {
            long resetEpochMillis;
            kind.getClass();
            Objects.checkIndex(0, 4);
            if (kind != null) {
                if (kind instanceof Kind.Warning) {
                    resetEpochMillis = WordLimitPolicy.INSTANCE.nextWeeklyResetEpochMillis(nowMillis);
                } else if (kind instanceof Kind.SoftLimit) {
                    resetEpochMillis = ((Kind.SoftLimit) kind).getResetEpochMillis();
                } else if (kind instanceof Kind.LimitReached) {
                    resetEpochMillis = ((Kind.LimitReached) kind).getResetEpochMillis();
                }
                Long valueOf = Long.valueOf(resetEpochMillis - nowMillis);
                if (valueOf.longValue() > 0) {
                    return valueOf;
                }
                return null;
            }
            ra0.m18540d();
            return null;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/notification/WordLimitNotifier_Factory.java =====
package com.wispr.flowapp.notification;

import android.content.Context;
import p000.xw4;

/* loaded from: classes2.dex */
public final class WordLimitNotifier_Factory implements xw4 {
    private final xw4 contextProvider;

    private WordLimitNotifier_Factory(xw4 xw4Var) {
        this.contextProvider = xw4Var;
    }

    public static WordLimitNotifier_Factory create(xw4 xw4Var) {
        return new WordLimitNotifier_Factory(xw4Var);
    }

    public static WordLimitNotifier newInstance(Context context) {
        return new WordLimitNotifier(context);
    }

    @Override // p000.yw4
    public WordLimitNotifier get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
