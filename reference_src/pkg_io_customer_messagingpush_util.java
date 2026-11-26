// Package bundle: io.customer.messagingpush.util (8 classes)

// ============================================================
// CLASS: io.customer.messagingpush.util.AndroidVersionChecker
// ============================================================
package io.customer.messagingpush.util;

public final class AndroidVersionChecker {
    public AndroidVersionChecker() {
        new Object();
        return;
    }

    public final boolean isOreoOrHigher() {
        return 1;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.DeepLinkUtil
// ============================================================
package io.customer.messagingpush.util;

public abstract class DeepLinkUtil {
    public abstract Intent createDeepLinkExternalIntent(Context p0, String p1) {
        // native or abstract
    }

    public abstract Intent createDeepLinkHostAppIntent(Context p0, String p1) {
        // native or abstract
    }

    public abstract Intent createDefaultHostAppIntent(Context p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.DeepLinkUtilImpl
// ============================================================
package io.customer.messagingpush.util;

public final class DeepLinkUtilImpl {
    private final Logger logger;
    private final MessagingPushModuleConfig moduleConfig;

    public DeepLinkUtilImpl(Logger p0, MessagingPushModuleConfig p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        logger = p0;
        moduleConfig = p1;
        return;
    }

    private final Intent queryDeepLinksForHostApp(Context p0, Uri p1) {
        new Intent("android.intent.action.VIEW", p1);
        p0.getPackageName();
        new Intent(..).setPackage(Context.getPackageName(..));
        p0.getPackageManager();
        Context.getPackageManager(..).getClass();
        DeepLinkUtilImpl.takeIfResolvable(new Intent(..), Context.getPackageManager(..));
        return DeepLinkUtilImpl.takeIfResolvable(..);
    }

    private final Intent queryDeepLinksForThirdPartyApps(Context p0, Uri p1) {
        new Intent("android.intent.action.VIEW", p1);
        p0.getPackageManager();
        PackageManager$ResolveInfoFlags.of(65536L, v2);
        Context.getPackageManager(..).queryIntentActivities(new Intent(..), PackageManager$ResolveInfoFlags.of(..));
        Object.getClass();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_2c;
        CollectionsKt.N(PackageManager.queryIntentActivities(..));
        new Intent(..).setPackage(packageName);
      L_2c:
        DeepLinkUtilImpl.takeIfResolvable(new Intent(..), Context.getPackageManager(..));
        return DeepLinkUtilImpl.takeIfResolvable(..);
    }

    private final Intent takeIfResolvable(Intent p0, PackageManager p1) {
        p0.resolveActivity(p1);
        if (if-eqz(Intent.resolveActivity(..))) goto L_7;
        return p0;
      L_7:
        return 0;
    }

    public Intent createDeepLinkExternalIntent(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        Uri.parse(p1);
        Uri.parse(..).getClass();
        DeepLinkUtilImpl.queryDeepLinksForThirdPartyApps(p0, Uri.parse(..));
        if (if-nez(DeepLinkUtilImpl.queryDeepLinksForThirdPartyApps(..))) goto L_20;
        db0.i("No supporting application found for link received in push notification: ", p1);
        Logger$DefaultImpls.info$default(logger, db0.i(..), 0, 2, 0);
      L_20:
        return DeepLinkUtilImpl.queryDeepLinksForThirdPartyApps(..);
    }

    public Intent createDeepLinkHostAppIntent(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        Uri.parse(p1);
        Uri.parse(..).getClass();
        DeepLinkUtilImpl.queryDeepLinksForHostApp(p0, Uri.parse(..));
        if (if-nez(DeepLinkUtilImpl.queryDeepLinksForHostApp(..))) goto L_20;
        db0.i("No supporting activity found in host app for link received in push notification ", p1);
        Logger$DefaultImpls.info$default(logger, db0.i(..), 0, 2, 0);
      L_20:
        return DeepLinkUtilImpl.queryDeepLinksForHostApp(..);
    }

    public Intent createDefaultHostAppIntent(Context p0) {
        p0.getClass();
        p0.getPackageManager();
        p0.getPackageName();
        Context.getPackageManager(..).getLaunchIntentForPackage(Context.getPackageName(..));
        return PackageManager.getLaunchIntentForPackage(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.NotificationChannelCreator
// ============================================================
package io.customer.messagingpush.util;

public final class NotificationChannelCreator {
    public static final NotificationChannelCreator$Companion Companion = null;
    public static final String METADATA_NOTIFICATION_CHANNEL_ID = "io.customer.notification_channel_id";
    public static final String METADATA_NOTIFICATION_CHANNEL_IMPORTANCE = "io.customer.notification_channel_importance";
    public static final String METADATA_NOTIFICATION_CHANNEL_NAME = "io.customer.notification_channel_name";
    private final AndroidVersionChecker androidVersionChecker;
    private final PushNotificationLogger logger;

    static <clinit>() {
        new NotificationChannelCreator$Companion(0);
        Companion = new NotificationChannelCreator$Companion(..);
        return;
    }

    public NotificationChannelCreator() {
        new NotificationChannelCreator(0, 0, 3, 0);
        return;
    }

    public NotificationChannelCreator(AndroidVersionChecker p0, PushNotificationLogger p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        androidVersionChecker = p0;
        logger = p1;
        return;
    }

    public NotificationChannelCreator(AndroidVersionChecker p0, PushNotificationLogger p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_9;
        new AndroidVersionChecker();
      L_9:
        if (if-eqz(p2)) goto L_13;
        DiGraphMessagingPushKt.getPushLogger(SDKComponent.INSTANCE);
      L_13:
        new NotificationChannelCreator(new AndroidVersionChecker(..), DiGraphMessagingPushKt.getPushLogger(..));
        return;
    }

    private final int validateImportanceLevel(int p0) {
        if (if-eqz(p0)) goto L_17;
        if (if-eq(p0, 1)) goto L_17;
        if (if-eq(p0, 2)) goto L_17;
        if (if-eq(p0, 3)) goto L_17;
        if (if-eq(p0, 4)) goto L_17;
        if (if-eq(p0, 5)) goto L_17;
        logger.logInvalidNotificationChannelImportance(p0);
        return 3;
      L_17:
        return p0;
    }

    public final String createNotificationChannelIfNeededAndReturnChannelId(Context p0, String p1, Bundle p2, NotificationManager p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p0.getPackageName();
        if (if-eqz(p2)) goto L_19;
        ApplicationInfoExtensionsKt.getMetaDataString(p2, "io.customer.notification_channel_id");
        if (if-nez(ApplicationInfoExtensionsKt.getMetaDataString(..))) goto L_18;
      L_18:
      L_19:
        androidVersionChecker.isOreoOrHigher();
        if (if-eqz(AndroidVersionChecker.isOreoOrHigher(..))) goto L_68;
        p3.getNotificationChannel(ApplicationInfoExtensionsKt.getMetaDataString(..));
        if (if-eqz(p2)) goto L_2f;
        ApplicationInfoExtensionsKt.getMetaDataString(p2, "io.customer.notification_channel_name");
        if (if-nez(ApplicationInfoExtensionsKt.getMetaDataString(..))) goto L_35;
      L_2f:
        xp5.l(p1, " Notifications");
      L_35:
        if (if-eqz(p2)) goto L_3e;
        p2.getInt("io.customer.notification_channel_importance", 3);
      L_3e:
        NotificationChannelCreator.validateImportanceLevel(BaseBundle.getInt(..));
        if (if-eqz(NotificationManager.getNotificationChannel(..))) goto L_58;
        NotificationChannel.getName();
        Intrinsics.c(NotificationChannel.getName(..), xp5.l(..));
        if (if-nez(Intrinsics.c(..))) goto L_4f;
      L_4f:
        Object.getClass();
        logger.logNotificationChannelAlreadyExists(ApplicationInfoExtensionsKt.getMetaDataString(..));
      L_58:
        Object.getClass();
        logger.logCreatingNotificationChannel(ApplicationInfoExtensionsKt.getMetaDataString(..), xp5.l(..), NotificationChannelCreator.validateImportanceLevel(..));
        new NotificationChannel(ApplicationInfoExtensionsKt.getMetaDataString(..), xp5.l(..), NotificationChannelCreator.validateImportanceLevel(..));
        p3.createNotificationChannel(new NotificationChannel(..));
      L_68:
        Object.getClass();
        return ApplicationInfoExtensionsKt.getMetaDataString(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.PushTrackingUtil
// ============================================================
package io.customer.messagingpush.util;

public abstract class PushTrackingUtil {
    public static final PushTrackingUtil$Companion Companion = null;
    public static final String DELIVERY_ID_KEY = "CIO-Delivery-ID";
    public static final String DELIVERY_TOKEN_KEY = "CIO-Delivery-Token";

    static <clinit>() {
        Companion = PushTrackingUtil$Companion.$$INSTANCE;
        return;
    }

    public abstract boolean parseLaunchedActivityForTracking(Bundle p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.PushTrackingUtilImpl
// ============================================================
package io.customer.messagingpush.util;

public final class PushTrackingUtilImpl {
    private final EventBus eventBus;

    public PushTrackingUtilImpl() {
        new Object();
        SDKComponent.INSTANCE.getEventBus();
        eventBus = SDKComponent.getEventBus(..);
        return;
    }

    public boolean parseLaunchedActivityForTracking(Bundle p0) {
        p0.getClass();
        p0.getString("CIO-Delivery-ID");
        p0.getString("CIO-Delivery-Token");
        if (if-eqz(BaseBundle.getString(..))) goto L_22;
        if (if-nez(BaseBundle.getString(..))) goto L_14;
      L_14:
        new Event$TrackPushMetricEvent(BaseBundle.getString(..), Metric.Opened, BaseBundle.getString(..));
        eventBus.publish(new Event$TrackPushMetricEvent(..));
        return 1;
      L_22:
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.NotificationChannelCreator$Companion
// ============================================================
package io.customer.messagingpush.util;

public final class NotificationChannelCreator$Companion {
    private NotificationChannelCreator$Companion() {
        new Object();
        return;
    }

    public NotificationChannelCreator$Companion(DefaultConstructorMarker p0) {
        new NotificationChannelCreator$Companion();
        return;
    }

    public static void getMETADATA_NOTIFICATION_CHANNEL_ID$messagingpush_release$annotations() {
        return;
    }

    public static void getMETADATA_NOTIFICATION_CHANNEL_IMPORTANCE$messagingpush_release$annotations() {
        return;
    }

    public static void getMETADATA_NOTIFICATION_CHANNEL_NAME$messagingpush_release$annotations() {
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.util.PushTrackingUtil$Companion
// ============================================================
package io.customer.messagingpush.util;

public final class PushTrackingUtil$Companion {
    static final PushTrackingUtil$Companion $$INSTANCE = null;
    public static final String DELIVERY_ID_KEY = "CIO-Delivery-ID";
    public static final String DELIVERY_TOKEN_KEY = "CIO-Delivery-Token";

    static <clinit>() {
        new PushTrackingUtil$Companion();
        $$INSTANCE = new PushTrackingUtil$Companion(..);
        return;
    }

    private PushTrackingUtil$Companion() {
        new Object();
        return;
    }

}

