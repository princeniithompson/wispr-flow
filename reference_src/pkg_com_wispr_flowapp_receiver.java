// Package bundle: com.wispr.flowapp.receiver (6 classes)

// ============================================================
// CLASS: com.wispr.flowapp.receiver.BootCompletedReceiver
// ============================================================
package com.wispr.flowapp.receiver;

public final class BootCompletedReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    public static final BootCompletedReceiver$Companion Companion = null;
    private static final String TAG = "BootCompletedReceiver";

    static <clinit>() {
        new BootCompletedReceiver$Companion(0);
        Companion = new BootCompletedReceiver$Companion(..);
        $stable = 8;
        return;
    }

    public BootCompletedReceiver() {
        new BroadcastReceiver();
        return;
    }

    private final void reconcileFlowServiceAfterBoot(Context p0, BootStartStore p1, BootStartTrigger p2) {
        ContextExtensionKt.isAccessibilityServiceEnabled(p0);
        p1.isFlagSnapshotEnabled();
        if (if-eqz(BootStartStore.isFlagSnapshotEnabled(..))) goto L_15;
        BubbleEligibilityGate.INSTANCE.getAllowed();
        if (if-eqz(BubbleEligibilityGate.getAllowed(..))) goto L_15;
      L_13:
      L_15:
      L_17:
        p2.getWire();
        new StringBuilder("Boot reconcile: a11yEnabled=");
        new StringBuilder(..).append(ContextExtensionKt.isAccessibilityServiceEnabled(..));
        new StringBuilder(..).append(" startAnyway=");
        new StringBuilder(..).append(1);
        new StringBuilder(..).append(" trigger=");
        new StringBuilder(..).append(BootStartTrigger.getWire(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("BootCompletedReceiver", StringBuilder.toString(..));
        BootStartDecision.INSTANCE.classify(ContextExtensionKt.isAccessibilityServiceEnabled(..), 1);
        BootStartDecision.classify(..).getShowDisabledNotification();
        if (if-eqz(BootStartPlan.getShowDisabledNotification(..))) goto L_4d;
        BootCompletedReceiver.showAccessibilityDisabledNotification(p0);
      L_4d:
        BootStartDecision.classify(..).getPlannedOutcome();
        BootStartDecision.classify(..).getStartService();
        if (if-eqz(BootStartPlan.getStartService(..))) goto L_c7;
        new Intent(p0, FlowService.class);
        new Intent(..).setAction("com.wispr.flowapp.ACTION_SHOW");
        p0.startService(new Intent(..));
        FlowLoggerKt.logd("BootCompletedReceiver", "Requested FlowService start after boot/update");
      L_72:
        new Intent(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new Intent(..).getMessage();
        new StringBuilder("Failed to start FlowService (security): ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.loge("BootCompletedReceiver", StringBuilder.toString(..), new Intent(..));
        y3.c(new Intent(..));
        y3.c(..).getClass();
      L_9e:
      L_9f:
      L_a1:
        y3.c(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        y3.c(..).getMessage();
        new StringBuilder("Failed to start FlowService (background-start restricted): ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.loge("BootCompletedReceiver", StringBuilder.toString(..), y3.c(..));
      L_c7:
      L_ca:
        new BootStartRecord(p2, ContextExtensionKt.isAccessibilityServiceEnabled(..), y3.c(..), new StringBuilder(..), 1);
        p1.recordBootOutcome(new BootStartRecord(..));
        return;
    }

    private final void showAccessibilityDisabledNotification(Context p0) {
        p0.getSystemService("notification");
        Context.getSystemService(..).getClass();
        new NotificationChannel("accessibility_status_channel", "Accessibility Status", 4);
        new NotificationChannel(..).setDescription("Alerts when Wispr Flow's accessibility service needs to be (re-)enabled");
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        new z34(p0, "accessibility_status_channel");
        z34.c("Wispr Flow needs attention");
        e = z34.c(..);
        z34.c("Accessibility service was turned off. Tap to re-enable.");
        f = z34.c(..);
        icon = 0x7F08014D;
        AccessibilityRecoveryNotifier$Companion.buildRepairDeepLinkPendingIntent(p0);
        g = AccessibilityRecoveryNotifier$Companion.buildRepairDeepLinkPendingIntent(..);
        new z34(..).d(16, 1);
        j = 1;
        new z34(..).b();
        z34.b(..).getClass();
        Context.getSystemService(..).notify(901, z34.b(..));
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        p0.getClass();
        p1.getClass();
        p1.getAction();
        new StringBuilder("Received broadcast: ");
        new StringBuilder(..).append(Intent.getAction(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("BootCompletedReceiver", StringBuilder.toString(..));
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        qa7.z(Context.getApplicationContext(..), BootCompletedReceiver$BootCompletedReceiverEntryPoint.class);
        Intrinsics.c(Intent.getAction(..), "android.intent.action.MY_PACKAGE_REPLACED");
        if (if-eqz(Intrinsics.c(..))) goto L_47;
        qa7.z(..).postUpdateDetector();
        PostUpdateDetector.recordPackageReplaced(186);
        qa7.z(..).bootStartStore();
        BootCompletedReceiver.reconcileFlowServiceAfterBoot(p0, BootCompletedReceiver$BootCompletedReceiverEntryPoint.bootStartStore(..), BootStartTrigger.PACKAGE_REPLACED);
        return;
      L_47:
        Intrinsics.c(BootCompletedReceiver$BootCompletedReceiverEntryPoint.bootStartStore(..), "android.intent.action.BOOT_COMPLETED");
        if (if-eqz(Intrinsics.c(..))) goto L_58;
        BootStartTrigger.PACKAGE_REPLACED.bootStartStore();
        BootCompletedReceiver.reconcileFlowServiceAfterBoot(p0, BootCompletedReceiver$BootCompletedReceiverEntryPoint.bootStartStore(..), BootStartTrigger.BOOT_COMPLETED);
      L_58:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.receiver.ScreenUnlockReceiver
// ============================================================
package com.wispr.flowapp.receiver;

public final class ScreenUnlockReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    public static final ScreenUnlockReceiver$Companion Companion = null;
    private static final String TAG = "ScreenUnlockReceiver";

    static <clinit>() {
        new ScreenUnlockReceiver$Companion(0);
        Companion = new ScreenUnlockReceiver$Companion(..);
        $stable = 8;
        return;
    }

    public ScreenUnlockReceiver() {
        new BroadcastReceiver();
        return;
    }

    private final void recordOutcome(BootStartStore p0, boolean p1, BootStartOutcome p2, boolean p3, String p4) {
        new BootStartRecord(BootStartTrigger.SCREEN_UNLOCK, p1, p2, p4, p3);
        p0.recordScreenUnlockOutcome(new BootStartRecord(..));
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        p0.getClass();
        p1.getClass();
        p1.getAction();
        Intrinsics.c(Intent.getAction(..), "android.intent.action.USER_PRESENT");
        if (if-nez(Intrinsics.c(..))) goto L_13;
      L_13:
        ServiceStateHolder.INSTANCE.isRunning();
        ServiceStateHolder.isRunning(..).getValue();
        StateFlow.getValue(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_26;
      L_26:
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        qa7.z(Context.getApplicationContext(..), ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint.class);
        qa7.z(..).bootStartStore();
        BootStartStore.isScreenUnlockRecoverySnapshotEnabled();
        if (if-nez(BootStartStore.isScreenUnlockRecoverySnapshotEnabled(..))) goto L_40;
      L_3f:
        return;
      L_40:
        FlowLoggerKt.logd("ScreenUnlockReceiver", "Screen unlocked, FlowService not running — evaluating recovery");
        ContextExtensionKt.isAccessibilityServiceEnabled(p0);
        BootStartStore.isFlagSnapshotEnabled();
        if (if-eqz(BootStartStore.isFlagSnapshotEnabled(..))) goto L_5c;
        BubbleEligibilityGate.INSTANCE.getAllowed();
        if (if-eqz(BubbleEligibilityGate.getAllowed(..))) goto L_5c;
      L_5a:
      L_5c:
      L_5e:
        BootStartDecision.INSTANCE.classify(ContextExtensionKt.isAccessibilityServiceEnabled(..), 1);
        BootStartDecision.classify(..).getStartService();
        if (if-nez(BootStartPlan.getStartService(..))) goto L_8d;
        new StringBuilder("Recovery skipped: a11y=");
        new StringBuilder(..).append(ContextExtensionKt.isAccessibilityServiceEnabled(..));
        new StringBuilder(..).append(" startAnyway=");
        new StringBuilder(..).append(1);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("ScreenUnlockReceiver", StringBuilder.toString(..));
        BootStartDecision.classify(..).getPlannedOutcome();
        ScreenUnlockReceiver.recordOutcome(ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint.bootStartStore(..), ContextExtensionKt.isAccessibilityServiceEnabled(..), BootStartPlan.getPlannedOutcome(..), 1, 0);
        return;
      L_8d:
        BootStartDecision.classify(..).getPlannedOutcome();
        new Intent(StringBuilder.toString(..), FlowService.class);
        new Intent(..).setAction("com.wispr.flowapp.ACTION_SHOW");
        StringBuilder.toString(..).startService(new Intent(..));
        FlowLoggerKt.logd(this, "FlowService recovery start issued on screen unlock");
      L_b2:
        new Intent(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new Intent(..).getMessage();
        new StringBuilder("Recovery start failed (security): ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.loge(0, StringBuilder.toString(..), new Intent(..));
        y3.c(new Intent(..));
        y3.c(..).getClass();
      L_de:
      L_e1:
        new Intent(..).getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        new Intent(..).getMessage();
        new StringBuilder("Recovery start failed (background restriction): ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.loge(y3.c(..), StringBuilder.toString(..), new Intent(..));
      L_107:
        ScreenUnlockReceiver.recordOutcome(ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint.bootStartStore(..), ContextExtensionKt.isAccessibilityServiceEnabled(..), StringBuilder.toString(..), 1, new StringBuilder(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.receiver.BootCompletedReceiver$BootCompletedReceiverEntryPoint
// ============================================================
package com.wispr.flowapp.receiver;

public abstract class BootCompletedReceiver$BootCompletedReceiverEntryPoint {
    public abstract BootStartStore bootStartStore() {
        // native or abstract
    }

    public abstract PostUpdateDetector postUpdateDetector() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.receiver.BootCompletedReceiver$Companion
// ============================================================
package com.wispr.flowapp.receiver;

public final class BootCompletedReceiver$Companion {
    private BootCompletedReceiver$Companion() {
        new Object();
        return;
    }

    public BootCompletedReceiver$Companion(DefaultConstructorMarker p0) {
        new BootCompletedReceiver$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.receiver.ScreenUnlockReceiver$Companion
// ============================================================
package com.wispr.flowapp.receiver;

public final class ScreenUnlockReceiver$Companion {
    private ScreenUnlockReceiver$Companion() {
        new Object();
        return;
    }

    public ScreenUnlockReceiver$Companion(DefaultConstructorMarker p0) {
        new ScreenUnlockReceiver$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.receiver.ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint
// ============================================================
package com.wispr.flowapp.receiver;

public abstract class ScreenUnlockReceiver$ScreenUnlockReceiverEntryPoint {
    public abstract BootStartStore bootStartStore() {
        // native or abstract
    }

}

