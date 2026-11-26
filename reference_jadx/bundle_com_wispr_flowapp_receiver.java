
// ===== FILE: com/wispr/flowapp/receiver/BootCompletedReceiver.java =====
package com.wispr.flowapp.receiver;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.wispr.data.boot.BootStartDecision;
import com.wispr.data.boot.BootStartOutcome;
import com.wispr.data.boot.BootStartPlan;
import com.wispr.data.boot.BootStartRecord;
import com.wispr.data.boot.BootStartStore;
import com.wispr.data.boot.BootStartTrigger;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.update.PostUpdateDetector;
import com.wispr.flowapp.R;
import com.wispr.flowapp.notification.AccessibilityRecoveryNotifier;
import com.wispr.flowapp.notification.AccessibilityStatusNotification;
import com.wispr.flowapp.service.FlowService;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.util.FlowLoggerKt;
import io.sentry.AbstractC3159y3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.f35;
import p000.qa7;
import p000.z34;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/flowapp/receiver/BootCompletedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "reconcileFlowServiceAfterBoot", "bootStartStore", "Lcom/wispr/data/boot/BootStartStore;", "trigger", "Lcom/wispr/data/boot/BootStartTrigger;", "showAccessibilityDisabledNotification", "BootCompletedReceiverEntryPoint", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BootCompletedReceiver extends BroadcastReceiver {
    private static final String TAG = "BootCompletedReceiver";
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&Ê\u0001\u0002\b\u0007Ê\u0001\u0010\b\b\u0012\f\b\t\u0012\b\b\fJ\u0004\b\t0\n¨\u0006\u0006À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/receiver/BootCompletedReceiver$BootCompletedReceiverEntryPoint;", "", "postUpdateDetector", "Lcom/wispr/data/update/PostUpdateDetector;", "bootStartStore", "Lcom/wispr/data/boot/BootStartStore;", "app", "Ldagger/hilt/EntryPoint;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface BootCompletedReceiverEntryPoint {
        BootStartStore bootStartStore();

        PostUpdateDetector postUpdateDetector();
    }

    private final void reconcileFlowServiceAfterBoot(Context context, BootStartStore bootStartStore, BootStartTrigger trigger) {
        String str;
        BootStartOutcome bootStartOutcome;
        BootStartOutcome bootStartOutcome2;
        boolean isAccessibilityServiceEnabled = ContextExtensionKt.isAccessibilityServiceEnabled(context);
        boolean z = bootStartStore.isFlagSnapshotEnabled() && BubbleEligibilityGate.INSTANCE.getAllowed();
        FlowLoggerKt.logd(TAG, "Boot reconcile: a11yEnabled=" + isAccessibilityServiceEnabled + " startAnyway=" + z + " trigger=" + trigger.getWire());
        BootStartPlan classify = BootStartDecision.INSTANCE.classify(isAccessibilityServiceEnabled, z);
        if (classify.getShowDisabledNotification()) {
            showAccessibilityDisabledNotification(context);
        }
        BootStartOutcome plannedOutcome = classify.getPlannedOutcome();
        if (classify.getStartService()) {
            Intent intent = new Intent(context, (Class<?>) FlowService.class);
            intent.setAction(FlowService.ACTION_SHOW);
            try {
                context.startService(intent);
                FlowLoggerKt.logd(TAG, "Requested FlowService start after boot/update");
            } catch (IllegalStateException e) {
                bootStartOutcome2 = BootStartOutcome.THREW;
                str = f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                FlowLoggerKt.loge(TAG, "Failed to start FlowService (background-start restricted): " + e.getMessage(), (Throwable) e);
                bootStartOutcome = bootStartOutcome2;
                bootStartStore.recordBootOutcome(new BootStartRecord(trigger, isAccessibilityServiceEnabled, bootStartOutcome, str, z));
            } catch (SecurityException e2) {
                bootStartOutcome2 = BootStartOutcome.THREW;
                str = f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
                FlowLoggerKt.loge(TAG, "Failed to start FlowService (security): " + e2.getMessage(), (Throwable) e2);
                AbstractC3159y3.m13842c(e2).getClass();
                bootStartOutcome = bootStartOutcome2;
                bootStartStore.recordBootOutcome(new BootStartRecord(trigger, isAccessibilityServiceEnabled, bootStartOutcome, str, z));
            }
        }
        str = null;
        bootStartOutcome = plannedOutcome;
        bootStartStore.recordBootOutcome(new BootStartRecord(trigger, isAccessibilityServiceEnabled, bootStartOutcome, str, z));
    }

    private final void showAccessibilityDisabledNotification(Context context) {
        Object systemService = context.getSystemService(MonetizationViewModel.ENTRY_NOTIFICATION);
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        NotificationChannel notificationChannel = new NotificationChannel(AccessibilityStatusNotification.CHANNEL_ID, AccessibilityStatusNotification.CHANNEL_NAME, 4);
        notificationChannel.setDescription(AccessibilityStatusNotification.CHANNEL_DESCRIPTION);
        notificationManager.createNotificationChannel(notificationChannel);
        z34 z34Var = new z34(context, AccessibilityStatusNotification.CHANNEL_ID);
        z34Var.f44017e = z34.m21476c("Wispr Flow needs attention");
        z34Var.f44018f = z34.m21476c("Accessibility service was turned off. Tap to re-enable.");
        z34Var.f44033u.icon = R.drawable.ic_wispr_medium;
        z34Var.f44019g = AccessibilityRecoveryNotifier.INSTANCE.buildRepairDeepLinkPendingIntent(context);
        z34Var.m21479d(16, true);
        z34Var.f44022j = 1;
        Notification m21478b = z34Var.m21478b();
        m21478b.getClass();
        notificationManager.notify(AccessibilityStatusNotification.NOTIFICATION_ID, m21478b);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        FlowLoggerKt.logd(TAG, "Received broadcast: " + action);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        BootCompletedReceiverEntryPoint bootCompletedReceiverEntryPoint = (BootCompletedReceiverEntryPoint) qa7.m18240z(applicationContext, BootCompletedReceiverEntryPoint.class);
        if (Intrinsics.m14858c(action, "android.intent.action.MY_PACKAGE_REPLACED")) {
            bootCompletedReceiverEntryPoint.postUpdateDetector().recordPackageReplaced(186);
            reconcileFlowServiceAfterBoot(context, bootCompletedReceiverEntryPoint.bootStartStore(), BootStartTrigger.PACKAGE_REPLACED);
        } else if (Intrinsics.m14858c(action, "android.intent.action.BOOT_COMPLETED")) {
            reconcileFlowServiceAfterBoot(context, bootCompletedReceiverEntryPoint.bootStartStore(), BootStartTrigger.BOOT_COMPLETED);
        }
    }
}

// ===== FILE: com/wispr/flowapp/receiver/ScreenUnlockReceiver.java =====
package com.wispr.flowapp.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.boot.BootStartDecision;
import com.wispr.data.boot.BootStartOutcome;
import com.wispr.data.boot.BootStartPlan;
import com.wispr.data.boot.BootStartRecord;
import com.wispr.data.boot.BootStartStore;
import com.wispr.data.boot.BootStartTrigger;
import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.flowbar.ServiceStateHolder;
import com.wispr.flowapp.service.FlowService;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.util.FlowLoggerKt;
import io.sentry.AbstractC3159y3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.f35;
import p000.qa7;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J2\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/receiver/ScreenUnlockReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "recordOutcome", ProductResponseJsonKeys.STORE, "Lcom/wispr/data/boot/BootStartStore;", "accessibilityEnabled", "", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/data/boot/BootStartOutcome;", "startAnywayEnabled", "exceptionClass", "", "ScreenUnlockReceiverEntryPoint", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ScreenUnlockReceiver extends BroadcastReceiver {
    private static final String TAG = "ScreenUnlockReceiver";
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&Ê\u0001\u0002\b\u0005Ê\u0001\u0010\b\u0006\u0012\f\b\u0007\u0012\b\b\fJ\u0004\b\t0\b¨\u0006\u0004À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/receiver/ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint;", "", "bootStartStore", "Lcom/wispr/data/boot/BootStartStore;", "app", "Ldagger/hilt/EntryPoint;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface ScreenUnlockReceiverEntryPoint {
        BootStartStore bootStartStore();
    }

    private final void recordOutcome(BootStartStore store, boolean accessibilityEnabled, BootStartOutcome outcome, boolean startAnywayEnabled, String exceptionClass) {
        store.recordScreenUnlockOutcome(new BootStartRecord(BootStartTrigger.SCREEN_UNLOCK, accessibilityEnabled, outcome, exceptionClass, startAnywayEnabled));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        BootStartOutcome bootStartOutcome;
        String simpleName;
        BootStartOutcome bootStartOutcome2;
        String str;
        context.getClass();
        intent.getClass();
        if (Intrinsics.m14858c(intent.getAction(), "android.intent.action.USER_PRESENT") && !((Boolean) ServiceStateHolder.INSTANCE.isRunning().getValue()).booleanValue()) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            BootStartStore bootStartStore = ((ScreenUnlockReceiverEntryPoint) qa7.m18240z(applicationContext, ScreenUnlockReceiverEntryPoint.class)).bootStartStore();
            if (bootStartStore.isScreenUnlockRecoverySnapshotEnabled()) {
                FlowLoggerKt.logd(TAG, "Screen unlocked, FlowService not running — evaluating recovery");
                boolean isAccessibilityServiceEnabled = ContextExtensionKt.isAccessibilityServiceEnabled(context);
                boolean z = bootStartStore.isFlagSnapshotEnabled() && BubbleEligibilityGate.INSTANCE.getAllowed();
                BootStartPlan classify = BootStartDecision.INSTANCE.classify(isAccessibilityServiceEnabled, z);
                if (!classify.getStartService()) {
                    FlowLoggerKt.logd(TAG, "Recovery skipped: a11y=" + isAccessibilityServiceEnabled + " startAnyway=" + z);
                    recordOutcome(bootStartStore, isAccessibilityServiceEnabled, classify.getPlannedOutcome(), z, null);
                    return;
                }
                BootStartOutcome plannedOutcome = classify.getPlannedOutcome();
                Intent intent2 = new Intent(context, (Class<?>) FlowService.class);
                intent2.setAction(FlowService.ACTION_SHOW);
                try {
                    context.startService(intent2);
                    FlowLoggerKt.logd(TAG, "FlowService recovery start issued on screen unlock");
                    str = null;
                    bootStartOutcome2 = plannedOutcome;
                } catch (IllegalStateException e) {
                    bootStartOutcome = BootStartOutcome.THREW;
                    simpleName = f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                    FlowLoggerKt.loge(TAG, "Recovery start failed (background restriction): " + e.getMessage(), (Throwable) e);
                    bootStartOutcome2 = bootStartOutcome;
                    str = simpleName;
                    recordOutcome(bootStartStore, isAccessibilityServiceEnabled, bootStartOutcome2, z, str);
                } catch (SecurityException e2) {
                    bootStartOutcome = BootStartOutcome.THREW;
                    simpleName = f35.f17688a.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
                    FlowLoggerKt.loge(TAG, "Recovery start failed (security): " + e2.getMessage(), (Throwable) e2);
                    AbstractC3159y3.m13842c(e2).getClass();
                    bootStartOutcome2 = bootStartOutcome;
                    str = simpleName;
                    recordOutcome(bootStartStore, isAccessibilityServiceEnabled, bootStartOutcome2, z, str);
                }
                recordOutcome(bootStartStore, isAccessibilityServiceEnabled, bootStartOutcome2, z, str);
            }
        }
    }
}
