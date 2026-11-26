// Package bundle: io.customer.messaginginapp.gist.data (5 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.AnonymousMessageManager
// ============================================================
package io.customer.messaginginapp.gist.data;

public abstract class AnonymousMessageManager {
    public abstract List getEligibleAnonymousMessages() {
        // native or abstract
    }

    public abstract void markAnonymousAsDismissed(String p0) {
        // native or abstract
    }

    public abstract void markAnonymousAsSeen(String p0) {
        // native or abstract
    }

    public abstract void updateAnonymousMessagesLocalStore(List p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.AnonymousMessageManagerImpl
// ============================================================
package io.customer.messaginginapp.gist.data;

public final class AnonymousMessageManagerImpl {
    private static final long ANONYMOUS_MESSAGES_EXPIRY_MINUTES = 60L;
    public static final AnonymousMessageManagerImpl$Companion Companion;
    private final a gson;
    private final InAppMessagingManager inAppMessagingManager;
    private final Logger logger;

    static <clinit>() {
        new AnonymousMessageManagerImpl$Companion(0);
        Companion = new AnonymousMessageManagerImpl$Companion(..);
        return;
    }

    public AnonymousMessageManagerImpl() {
        new Object();
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        inAppMessagingManager = DIGraphMessagingInAppKt.getInAppMessagingManager(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        new a();
        gson = new a(..);
        return;
    }

    private final void cleanupExpiredAnonymousTracking(List p0, List p1) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_9;
        new ArrayList(..).add(Message.getQueueId(..));
      L_1f:
        CollectionsKt.q0(new ArrayList(..));
        new ArrayList();
        p1.iterator();
      L_2c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_42;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_2c;
        new ArrayList(..).add(Message.getQueueId(..));
      L_42:
        CollectionsKt.q0(new ArrayList(..));
        oj5.f(CollectionsKt.q0(..), CollectionsKt.q0(..));
        oj5.f(..).iterator();
      L_52:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_73;
        Iterable.iterator(..).next();
        AnonymousMessageManagerImpl.getInAppPreferenceStore();
        InAppPreferenceStore.clearAnonymousTracking(Iterator.next(..));
        db0.i("Cleaned up tracking data for expired anonymous message: ", Iterator.next(..));
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
      L_73:
        return;
    }

    private final void clearAllAnonymousData(List p0) {
        AnonymousMessageManagerImpl.getInAppPreferenceStore();
        InAppPreferenceStore.clearAllAnonymousData();
        new ArrayList();
        p0.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_10;
        new ArrayList(..).add(Message.getQueueId(..));
      L_26:
        CollectionsKt.q0(new ArrayList(..));
        CollectionsKt.q0(..).iterator();
      L_30:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        AnonymousMessageManagerImpl.getInAppPreferenceStore();
        InAppPreferenceStore.clearAnonymousTracking(Iterator.next(..));
        db0.i("Cleaned up tracking data for expired anonymous message: ", Iterator.next(..));
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
      L_51:
        Logger$DefaultImpls.debug$default(logger, "Cleared all anonymous message storage and tracking data", 0, 2, 0);
        return;
    }

    private final BroadcastFrequency getAnonymousFrequency(String p0) {
        AnonymousMessageManagerImpl.getParsedAnonymousMessages();
        Iterable.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        Intrinsics.c(Message.getQueueId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_8;
      L_21:
      L_22:
        if (if-eqz(0)) goto L_37;
        0.getGistProperties();
        if (if-eqz(Message.getGistProperties(..))) goto L_37;
        Message.getGistProperties(..).getBroadcast();
        if (if-eqz(GistProperties.getBroadcast(..))) goto L_37;
        GistProperties.getBroadcast(..).getFrequency();
        return BroadcastProperties.getFrequency(..);
      L_37:
        return 0;
    }

    private final BroadcastFrequency getFrequencyFor(Message p0) {
        p0.getGistProperties();
        Message.getGistProperties(..).getBroadcast();
        if (if-eqz(GistProperties.getBroadcast(..))) goto L_f;
        GistProperties.getBroadcast(..).getFrequency();
        return BroadcastProperties.getFrequency(..);
      L_f:
        return 0;
    }

    private final InAppPreferenceStore getInAppPreferenceStore() {
        DIGraphMessagingInAppKt.getInAppPreferenceStore(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getInAppPreferenceStore(..);
    }

    private final List getParsedAnonymousMessages() {
        AnonymousMessageManagerImpl.getInAppPreferenceStore();
        InAppPreferenceStore.getAnonymousMessages();
        if (if-nez(InAppPreferenceStore.getAnonymousMessages(..))) goto L_d;
        return EmptyList.d;
      L_d:
        gson.d(Message[].class, InAppPreferenceStore.getAnonymousMessages(..));
        if (if-eqz(a.d(..))) goto L_23;
        yp.O(a.d(..));
        if (if-nez(yp.O(..))) goto L_20;
      L_20:
        return yp.O(..);
      L_23:
        return EmptyList.d;
      L_26:
        yp.O(..).getMessage();
        db0.i("Error parsing stored anonymous messages: ", Throwable.getMessage(..));
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
        return EmptyList.d;
    }

    private final InAppMessagingState getState() {
        inAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
    }

    private final boolean hasValidUserToken() {
        AnonymousMessageManagerImpl.getState();
        InAppMessagingState.getUserId();
        if (if-nez(InAppMessagingState.getUserId(..))) goto L_12;
        AnonymousMessageManagerImpl.getState();
        InAppMessagingState.getAnonymousId();
      L_12:
        if (if-nez(InAppMessagingState.getAnonymousId(..))) goto L_1f;
        Logger$DefaultImpls.debug$default(logger, "No user token available for anonymous message management", 0, 2, 0);
        return 0;
      L_1f:
        return 1;
    }

    public List getEligibleAnonymousMessages() {
        AnonymousMessageManagerImpl.hasValidUserToken();
        if (if-nez(AnonymousMessageManagerImpl.hasValidUserToken(..))) goto L_9;
        return EmptyList.d;
      L_9:
        EmptyList.d.getParsedAnonymousMessages();
        new ArrayList();
        Iterable.iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_73;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        if (if-nez(Message.getQueueId(..))) goto L_2a;
      L_2a:
        EmptyList.d.getFrequencyFor(Iterator.next(..));
        if (if-nez(AnonymousMessageManagerImpl.getFrequencyFor(..))) goto L_31;
      L_31:
        BroadcastFrequency.getCount();
        if (if-ltz(BroadcastFrequency.getCount(..))) goto L_16;
        BroadcastFrequency.getDelay();
        if (if-gez(BroadcastFrequency.getDelay(..))) goto L_3e;
      L_3e:
        EmptyList.d.getInAppPreferenceStore();
        InAppPreferenceStore.isAnonymousDismissed(Message.getQueueId(..));
        if (if-eqz(InAppPreferenceStore.isAnonymousDismissed(..))) goto L_4f;
        BroadcastFrequency.getIgnoreDismiss();
        if (if-nez(BroadcastFrequency.getIgnoreDismiss(..))) goto L_4f;
      L_4f:
        EmptyList.d.getInAppPreferenceStore();
        InAppPreferenceStore.isAnonymousInDelayPeriod(Message.getQueueId(..));
        if (if-eqz(InAppPreferenceStore.isAnonymousInDelayPeriod(..))) goto L_5a;
      L_5a:
        EmptyList.d.getInAppPreferenceStore();
        InAppPreferenceStore.getAnonymousTimesShown(Message.getQueueId(..));
        BroadcastFrequency.getCount();
        if (if-nez(BroadcastFrequency.getCount(..))) goto L_69;
      L_69:
        BroadcastFrequency.getCount();
        if (if-ge(InAppPreferenceStore.getAnonymousTimesShown(..), BroadcastFrequency.getCount(..))) goto L_16;
      L_6f:
        new ArrayList(..).add(Iterator.next(..));
      L_73:
        return new ArrayList(..);
    }

    public void markAnonymousAsDismissed(String p0) {
        p0.getClass();
        db0.j("Marking anonymous message ", p0, " as dismissed");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        AnonymousMessageManagerImpl.hasValidUserToken();
        if (if-nez(AnonymousMessageManagerImpl.hasValidUserToken(..))) goto L_19;
        return;
      L_19:
        AnonymousMessageManagerImpl.getAnonymousFrequency(p0);
        if (if-nez(AnonymousMessageManagerImpl.getAnonymousFrequency(..))) goto L_2b;
        db0.i("Could not find anonymous message details for ", p0);
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
        return;
      L_2b:
        BroadcastFrequency.getIgnoreDismiss();
        if (if-eqz(BroadcastFrequency.getIgnoreDismiss(..))) goto L_3f;
        db0.j("Anonymous message ", db0.i(..), " is set to ignore dismiss");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        return;
      L_3f:
        logger.getInAppPreferenceStore();
        InAppPreferenceStore.setAnonymousDismissed(db0.j(..), 1);
        db0.j("Marked anonymous message ", db0.j(..), " as dismissed and will not show again");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        return;
    }

    public void markAnonymousAsSeen(String p0) {
        p0.getClass();
        db0.j("Marking anonymous message ", p0, " as seen");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        AnonymousMessageManagerImpl.hasValidUserToken();
        if (if-nez(AnonymousMessageManagerImpl.hasValidUserToken(..))) goto L_19;
        return;
      L_19:
        AnonymousMessageManagerImpl.getAnonymousFrequency(p0);
        if (if-nez(AnonymousMessageManagerImpl.getAnonymousFrequency(..))) goto L_2b;
        db0.i("Could not find anonymous message details for ", p0);
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
        return;
      L_2b:
        logger.getInAppPreferenceStore();
        InAppPreferenceStore.incrementAnonymousTimesShown(db0.i(..));
        logger.getInAppPreferenceStore();
        InAppPreferenceStore.getAnonymousTimesShown(db0.i(..));
        BroadcastFrequency.getCount();
        if (if-ne(BroadcastFrequency.getCount(..), 1)) goto L_56;
        logger.getInAppPreferenceStore();
        InAppPreferenceStore.setAnonymousDismissed(db0.i(..), 1);
        db0.j("Marked anonymous message ", db0.i(..), " as permanently dismissed (count=1)");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        return;
      L_56:
        BroadcastFrequency.getDelay();
        if (if-lez(BroadcastFrequency.getDelay(..))) goto L_8a;
        System.currentTimeMillis();
        BroadcastFrequency.getDelay();
        logger.getInAppPreferenceStore();
        InAppPreferenceStore.setAnonymousNextShowTime(db0.j(..), v9, v10);
        new Date(v9, v10);
        sx2.v(InAppPreferenceStore.getAnonymousTimesShown(..), "Marked anonymous message ", db0.j(..), " as seen, shown ", " times, next show time: ");
        sx2.v(..).append(new Date(..));
        sx2.v(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        return;
      L_8a:
        new StringBuilder("Marked anonymous message ");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(" as seen, shown ");
        new StringBuilder(..).append(InAppPreferenceStore.getAnonymousTimesShown(..));
        new StringBuilder(..).append(" times, no delay restriction");
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        return;
    }

    public void updateAnonymousMessagesLocalStore(List p0) {
        p0.getClass();
        AnonymousMessageManagerImpl.hasValidUserToken();
        if (if-nez(AnonymousMessageManagerImpl.hasValidUserToken(..))) goto L_a;
        return;
      L_a:
        new ArrayList();
        p0.iterator();
      L_13:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        Iterable.iterator(..).next();
        MessageKt.isMessageAnonymous(Iterator.next(..));
        if (if-eqz(MessageKt.isMessageAnonymous(..))) goto L_13;
        new ArrayList(..).add(Iterator.next(..));
      L_2a:
        new ArrayList(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_63;
        AnonymousMessageManagerImpl.getParsedAnonymousMessages();
        System.currentTimeMillis();
        gson.h(new ArrayList(..));
        AnonymousMessageManagerImpl.getInAppPreferenceStore();
        a.h(..).getClass();
        InAppPreferenceStore.saveAnonymousMessages(a.h(..), System.currentTimeMillis(..), v4);
        AnonymousMessageManagerImpl.cleanupExpiredAnonymousTracking(new ArrayList(..), AnonymousMessageManagerImpl.getParsedAnonymousMessages(..));
        new ArrayList(..).size();
        sx2.i(List.size(..), "Saved ", " anonymous messages to local store");
        Logger$DefaultImpls.debug$default(logger, sx2.i(..), 0, 2, 0);
        return;
      L_63:
        logger.getParsedAnonymousMessages();
        Logger$DefaultImpls.debug$default(logger, "No anonymous messages in server response - clearing local storage as anonymous messages have expired", 0, 2, 0);
        logger.clearAllAnonymousData(AnonymousMessageManagerImpl.getParsedAnonymousMessages(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.NetworkUtilities
// ============================================================
package io.customer.messaginginapp.gist.data;

public final class NetworkUtilities {
    public static final String CIO_CLIENT_PLATFORM = "X-CIO-Client-Platform";
    public static final String CIO_CLIENT_VERSION = "X-CIO-Client-Version";
    public static final String CIO_DATACENTER_HEADER = "X-CIO-Datacenter";
    public static final String CIO_SITE_ID_HEADER = "X-CIO-Site-Id";
    public static final NetworkUtilities$Companion Companion = null;
    public static final long DEFAULT_HEARTBEAT_TIMEOUT_MS = 30000L;
    public static final String GIST_USER_ANONYMOUS_HEADER = "X-Gist-User-Anonymous";
    public static final long HEARTBEAT_BUFFER_MS = 5000L;
    public static final String SSE_ACCEPT_HEADER = "Accept";
    public static final String SSE_ACCEPT_VALUE = "text/event-stream";
    public static final String SSE_CACHE_CONTROL_HEADER = "Cache-Control";
    public static final String SSE_CACHE_CONTROL_VALUE = "no-cache";
    public static final long SSE_READ_TIMEOUT_SECONDS = 300L;
    public static final String SSE_SESSION_ID_PARAM = "sessionId";
    public static final String SSE_SITE_ID_PARAM = "siteId";
    public static final String SSE_USER_TOKEN_PARAM = "userToken";
    public static final String USER_TOKEN_HEADER = "X-Gist-Encoded-User-Token";

    static <clinit>() {
        new NetworkUtilities$Companion(0);
        Companion = new NetworkUtilities$Companion(..);
        return;
    }

    public NetworkUtilities() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.AnonymousMessageManagerImpl$Companion
// ============================================================
package io.customer.messaginginapp.gist.data;

public final class AnonymousMessageManagerImpl$Companion {
    private AnonymousMessageManagerImpl$Companion() {
        new Object();
        return;
    }

    public AnonymousMessageManagerImpl$Companion(DefaultConstructorMarker p0) {
        new AnonymousMessageManagerImpl$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.NetworkUtilities$Companion
// ============================================================
package io.customer.messaginginapp.gist.data;

public final class NetworkUtilities$Companion {
    private NetworkUtilities$Companion() {
        new Object();
        return;
    }

    public NetworkUtilities$Companion(DefaultConstructorMarker p0) {
        new NetworkUtilities$Companion();
        return;
    }

    public static h45 addCommonHeaders$messaginginapp_release$default(NetworkUtilities$Companion p0, h45 p1, InAppMessagingState p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.addCommonHeaders$messaginginapp_release(p1, p2, 1);
        return NetworkUtilities$Companion.addCommonHeaders$messaginginapp_release(..);
    }

    public final h45 addCommonHeaders$messaginginapp_release(h45 p0, InAppMessagingState p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        p1.getSiteId();
        p0.a("X-CIO-Site-Id", InAppMessagingState.getSiteId(..));
        p1.getDataCenter();
        p0.a("X-CIO-Datacenter", InAppMessagingState.getDataCenter(..));
        SDKComponent.INSTANCE.android();
        SDKComponent.android(..).getClient();
        AndroidSDKComponent.getClient(..).getSource();
        Client.getSource(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        String.toLowerCase(..).concat("-android");
        p0.a("X-CIO-Client-Platform", String.concat(..));
        SDKComponent.INSTANCE.android();
        SDKComponent.android(..).getClient();
        AndroidSDKComponent.getClient(..).getSdkVersion();
        p0.a("X-CIO-Client-Version", Client.getSdkVersion(..));
        p1.getUserId();
        if (if-nez(InAppMessagingState.getUserId(..))) goto L_53;
      L_53:
      L_54:
        String.valueOf(0);
        p0.a("X-Gist-User-Anonymous", String.valueOf(..));
        if (if-eqz(p2)) goto L_81;
        p1.getUserId();
        if (if-nez(InAppMessagingState.getUserId(..))) goto L_69;
        p1.getAnonymousId();
      L_69:
        if (if-eqz(InAppMessagingState.getAnonymousId(..))) goto L_81;
        String.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        Base64.encodeToString(String.getBytes(..), 2);
        Base64.encodeToString(..).getClass();
        p0.a("X-Gist-Encoded-User-Token", Base64.encodeToString(..));
      L_81:
        return p0;
    }

}

