// Package bundle: io.customer.messagingpush.logger (2 classes)

// ============================================================
// CLASS: io.customer.messagingpush.logger.PushNotificationLogger
// ============================================================
package io.customer.messagingpush.logger;

public final class PushNotificationLogger {
    public static final PushNotificationLogger$Companion Companion = null;
    public static final String TAG = "Push";
    private final Logger logger;

    static <clinit>() {
        new PushNotificationLogger$Companion(0);
        Companion = new PushNotificationLogger$Companion(..);
        return;
    }

    public PushNotificationLogger(Logger p0) {
        p0.getClass();
        new Object();
        logger = p0;
        return;
    }

    private final String toString(d45 p0) {
        p0.c();
        if (if-nez(d45.c(..))) goto L_f;
        p0.a();
        d45.a(..).toString();
        return Object.toString(..);
      L_f:
        new StringBuilder("Notification:\n");
        new StringBuilder("  title = ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        new StringBuilder("  body = ");
        new StringBuilder(..).append(i);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        new StringBuilder("  icon = ");
        new StringBuilder(..).append(v);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        new StringBuilder("  color = ");
        new StringBuilder(..).append(A);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        if (if-eqz(w)) goto L_83;
        Uri.parse(w);
      L_83:
      L_84:
        new StringBuilder("  imageUrl = ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        p0.a();
        new StringBuilder("Data: ");
        new StringBuilder(..).append(d45.a(..));
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void logCreatingNotificationChannel(String p0, String p1, int p2) {
        p0.getClass();
        p1.getClass();
        g.m("Creating new notification channel id: ", p0, ", name: ", p1, ", importance: ");
        g.m(..).append(p2);
        g.m(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logDeepLinkHandledByCallback() {
        logger.debug("Deep link handled by host app callback implementation", "Push");
        return;
    }

    public final void logDeepLinkHandledByHostApp() {
        logger.debug("Deep link handled by internal host app navigation", "Push");
        return;
    }

    public final void logDeepLinkHandledDefaultHostAppLauncher() {
        logger.debug("Deep link handled by opening default host app", "Push");
        return;
    }

    public final void logDeepLinkHandledExternally() {
        logger.debug("Deep link handled by external app", "Push");
        return;
    }

    public final void logDeepLinkWasNotHandled() {
        logger.debug("Deep link was not handled", "Push");
        return;
    }

    public final void logFailedToHandlePushClick(Throwable p0) {
        p0.getClass();
        p0.getMessage();
        new StringBuilder("Failed to handle push click: ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        logger.error(StringBuilder.toString(..), "Push", p0);
        return;
    }

    public final void logGooglePlayServicesAvailabilityCheckFailed(Throwable p0) {
        p0.getClass();
        p0.getMessage();
        new StringBuilder("Checking Google Play Service availability check failed with error: : ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        logger.error(StringBuilder.toString(..), "Push", p0);
        return;
    }

    public final void logGooglePlayServicesAvailable() {
        logger.debug("Google Play Services is available for this device", "Push");
        return;
    }

    public final void logGooglePlayServicesUnavailable(int p0) {
        new StringBuilder("Google Play Services is NOT available for this device with result: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logHandlingNotificationDeepLink(CustomerIOParsedPushPayload p0, PushClickBehavior p1) {
        p0.getClass();
        p1.getClass();
        new StringBuilder("Handling push notification deep link with payload: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(" - pushClickBehavior: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logInvalidNotificationChannelImportance(int p0) {
        xp5.j(p0, "Notification channel importance level invalid: ");
        Logger$DefaultImpls.error$default(logger, xp5.j(..), "Push", 0, 4, 0);
        return;
    }

    public final void logNotificationActivityStartedWithInvalidIntent() {
        Logger$DefaultImpls.error$default(logger, "Intent is null, cannot process notification click", "Push", 0, 4, 0);
        return;
    }

    public final void logNotificationChannelAlreadyExists(String p0) {
        p0.getClass();
        new StringBuilder("Notification channel already exists id: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logPushMetricsAutoTrackingDisabled() {
        logger.debug("Received message but auto tracking is disabled", "Push");
        return;
    }

    public final void logReceivedCioPushMessage() {
        logger.debug("Received CIO push message", "Push");
        return;
    }

    public final void logReceivedDuplicatePushMessageDeliveryId(String p0) {
        p0.getClass();
        new StringBuilder("Received duplicate message with deliveryId: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logReceivedEmptyPushMessage() {
        logger.debug("Push message received is empty", "Push");
        return;
    }

    public final void logReceivedNewMessageWithDeliveryId(String p0) {
        p0.getClass();
        new StringBuilder("Received new message with deliveryId: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logReceivedNonCioPushMessage() {
        logger.debug("Received non CIO push message, ignoring message", "Push");
        return;
    }

    public final void logReceivedPushMessage(d45 p0, boolean p1) {
        p0.getClass();
        PushNotificationLogger.toString(p0);
        new StringBuilder("handleNotificationTrigger: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" - Received notification for message: ");
        new StringBuilder(..).append(PushNotificationLogger.toString(..));
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logReceivedPushMessageWithEmptyDeliveryId() {
        logger.debug("Received message with empty deliveryId", "Push");
        return;
    }

    public final void logShowingPushNotification(d45 p0) {
        p0.getClass();
        PushNotificationLogger.toString(p0);
        new StringBuilder("Showing notification for message: ");
        new StringBuilder(..).append(PushNotificationLogger.toString(..));
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logTrackingPushMessageDelivered(String p0) {
        p0.getClass();
        new StringBuilder("Tracking push message delivered with deliveryId: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void logTrackingPushMessageOpened(CustomerIOParsedPushPayload p0) {
        p0.getClass();
        new StringBuilder("Tracking push message opened with payload: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

    public final void obtainingTokenFailed(Throwable p0) {
        if (if-eqz(p0)) goto L_9;
        p0.getMessage();
      L_9:
      L_a:
        new StringBuilder("Failed to get device token with error: ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        logger.error(StringBuilder.toString(..), "Push", p0);
        return;
    }

    public final void obtainingTokenStarted() {
        logger.debug("Getting current device token from Firebase messaging on app launch", "Push");
        return;
    }

    public final void obtainingTokenSuccess(String p0) {
        p0.getClass();
        new StringBuilder("Got current device token: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        logger.debug(StringBuilder.toString(..), "Push");
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.logger.PushNotificationLogger$Companion
// ============================================================
package io.customer.messagingpush.logger;

public final class PushNotificationLogger$Companion {
    private PushNotificationLogger$Companion() {
        new Object();
        return;
    }

    public PushNotificationLogger$Companion(DefaultConstructorMarker p0) {
        new PushNotificationLogger$Companion();
        return;
    }

}

