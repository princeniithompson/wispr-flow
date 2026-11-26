// Package bundle: io.customer.messagingpush.activity (2 classes)

// ============================================================
// CLASS: io.customer.messagingpush.activity.NotificationClickReceiverActivity
// ============================================================
package io.customer.messagingpush.activity;

public final class NotificationClickReceiverActivity extends Activity {
    public static final NotificationClickReceiverActivity$Companion Companion = null;
    public static final String NOTIFICATION_PAYLOAD_EXTRA = "CIO_NotificationPayloadExtras";
    private final SDKComponent diGraph;
    private final PushNotificationLogger logger;

    static <clinit>() {
        new NotificationClickReceiverActivity$Companion(0);
        Companion = new NotificationClickReceiverActivity$Companion(..);
        return;
    }

    public NotificationClickReceiverActivity() {
        new Activity();
        diGraph = SDKComponent.INSTANCE;
        DiGraphMessagingPushKt.getPushLogger(SDKComponent.INSTANCE);
        logger = DiGraphMessagingPushKt.getPushLogger(..);
        return;
    }

    private final void handleIntent(Intent p0) {
        if (if-eqz(p0)) goto L_13;
        p0.getExtras();
        if (if-nez(Intent.getExtras(..))) goto L_9;
      L_9:
        DiGraphMessagingPushKt.getPushMessageProcessor(diGraph);
        PushMessageProcessor.processNotificationClick(this, p0);
      L_13:
        logger.logNotificationActivityStartedWithInvalidIntent();
      L_18:
        Activity.finish();
        return;
    }

    public String getScreenName() {
        return 0;
    }

    public void onCreate(Bundle p0) {
        Activity.onCreate(p0);
        SDKComponentExtKt.setupAndroidComponent(SDKComponent.INSTANCE, this);
        Activity.getIntent();
        NotificationClickReceiverActivity.handleIntent(Activity.getIntent(..));
        return;
    }

    public void onNewIntent(Intent p0) {
        Activity.onNewIntent(p0);
        NotificationClickReceiverActivity.handleIntent(p0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.activity.NotificationClickReceiverActivity$Companion
// ============================================================
package io.customer.messagingpush.activity;

public final class NotificationClickReceiverActivity$Companion {
    private NotificationClickReceiverActivity$Companion() {
        new Object();
        return;
    }

    public NotificationClickReceiverActivity$Companion(DefaultConstructorMarker p0) {
        new NotificationClickReceiverActivity$Companion();
        return;
    }

}

