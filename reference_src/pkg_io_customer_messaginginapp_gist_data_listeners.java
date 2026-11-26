// Package bundle: io.customer.messaginginapp.gist.data.listeners (10 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.GistQueue
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public abstract class GistQueue {
    public abstract void fetchUserMessages() {
        // native or abstract
    }

    public abstract void logDeleted(InboxMessage p0) {
        // native or abstract
    }

    public abstract void logOpenedStatus(InboxMessage p0, boolean p1) {
        // native or abstract
    }

    public abstract void logView(Message p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.GistQueueService
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public abstract class GistQueueService {
    public abstract Object fetchMessagesForUser(Object p0, String p1, nv0 p2) {
        // native or abstract
    }

    public abstract Object logInboxMessageOpened(String p0, String p1, Map p2, nv0 p3) {
        // native or abstract
    }

    public abstract Object logMessageView(String p0, String p1, nv0 p2) {
        // native or abstract
    }

    public abstract Object logUserMessageView(String p0, String p1, nv0 p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public final class Queue {
    public static final Queue$Companion Companion = null;
    private static final String HEADER_FROM_CACHE = "X-CIO-MOBILE-SDK-Cache";
    private final y63 cache$delegate;
    private final y63 cacheDirectory$delegate;
    private final int cacheSize;
    private final y63 gistQueueService$delegate;
    private final InAppMessagingManager inAppMessagingManager;
    private final Logger logger;
    private final CoroutineScope scope;

    static <clinit>() {
        new Queue$Companion(0);
        Companion = new Queue$Companion(..);
        return;
    }

    public Queue() {
        new Object();
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        inAppMessagingManager = DIGraphMessagingInAppKt.getInAppMessagingManager(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        SDKComponent.INSTANCE.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        scope = ScopeProvider.getInAppLifecycleScope(..);
        cacheSize = 0xa00000;
        new zx4(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a.b(new zx4(..));
        cacheDirectory$delegate = a.b(..);
        new zx4(1);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a.b(new zx4(..));
        cache$delegate = a.b(..);
        new zx4(2);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a.b(new zx4(..));
        gistQueueService$delegate = a.b(..);
        return;
    }

    public static ja0 a(Queue p0) {
        Queue.cache_delegate$lambda$1(p0);
        return Queue.cache_delegate$lambda$1(..);
    }

    public static final GistQueueService access$getGistQueueService(Queue p0) {
        p0.getGistQueueService();
        return Queue.getGistQueueService(..);
    }

    public static final InAppPreferenceStore access$getInAppPreferenceStore(Queue p0) {
        p0.getInAppPreferenceStore();
        return Queue.getInAppPreferenceStore(..);
    }

    public static final Logger access$getLogger$p(Queue p0) {
        return logger;
    }

    public static final InAppMessagingState access$getState(Queue p0) {
        p0.getState();
        return Queue.getState(..);
    }

    public static final void access$handleFailedFetch(Queue p0, int p1) {
        p0.handleFailedFetch(p1);
        return;
    }

    public static final void access$handleNoContent(Queue p0, int p1) {
        p0.handleNoContent(p1);
        return;
    }

    public static final void access$handleSuccessfulFetch(Queue p0, QueueMessagesResponse p1, boolean p2) {
        p0.handleSuccessfulFetch(p1, p2);
        return;
    }

    public static final o55 access$interceptResponse(Queue p0, o55 p1, i45 p2) {
        p0.interceptResponse(p1, p2);
        return Queue.interceptResponse(..);
    }

    public static final void access$updatePollingInterval(Queue p0, wb2 p1) {
        p0.updatePollingInterval(p1);
        return;
    }

    public static final void access$updateSseFlag(Queue p0, wb2 p1) {
        p0.updateSseFlag(p1);
        return;
    }

    public static File b(Queue p0) {
        Queue.cacheDirectory_delegate$lambda$0(p0);
        return Queue.cacheDirectory_delegate$lambda$0(..);
    }

    public static GistQueueService c(Queue p0) {
        Queue.gistQueueService_delegate$lambda$2(p0);
        return Queue.gistQueueService_delegate$lambda$2(..);
    }

    private static final File cacheDirectory_delegate$lambda$0(Queue p0) {
        p0.getApplication();
        Queue.getApplication(..).getCacheDir();
        new File(Context.getCacheDir(..), "http_cache");
        return new File(..);
    }

    private static final ja0 cache_delegate$lambda$1(Queue p0) {
        p0.getCacheDirectory();
        Queue.getCacheDirectory(..).getClass();
        a82.z(Queue.getCacheDirectory(..));
        ju1.d.getClass();
        p26.k.getClass();
        new Object();
        new Object();
        d = a82.z(..);
        new Object();
        i = ju1.d;
        VarHandle.storeStoreFence();
        e = new Object(..);
        i = v2;
        new LinkedHashMap(0, 0.75f, 1);
        M = new LinkedHashMap(..);
        p26.k.d();
        V = p26.d(..);
        new StringBuilder();
        db0.o(new StringBuilder(..), fy6.b, " Cache");
        new nd1(0, new Object(..), db0.o(..));
        W = new nd1(..);
        if (if-lez(db0.o(..))) goto L_80;
        a82.z(..).f("journal");
        v = jh4.f(..);
        a82.z(..).f("journal.tmp");
        w = jh4.f(..);
        a82.z(..).f("journal.bkp");
        A = jh4.f(..);
        VarHandle.storeStoreFence();
        d = new Object(..);
        VarHandle.storeStoreFence();
        return new Object(..);
      L_80:
        ra0.j("maxSize <= 0");
        return 0;
    }

    private final GistQueueService createGistQueueService() {
        new y54();
        Queue.getCache();
        l = Queue.getCache(..);
        new Queue$createGistQueueService$$inlined$-addInterceptor$1(this);
        c.add(new Queue$createGistQueueService$$inlined$-addInterceptor$1(..));
        new OkHttpClient(new y54(..));
        new u65();
        Queue.getState();
        Queue.getState(..).getEnvironment();
        GistEnvironmentEndpoints.getGistQueueApiUrl();
        new u65(..).a(GistEnvironmentEndpoints.getGistQueueApiUrl(..));
        new a();
        new aa2(0);
        b = new a(..);
        VarHandle.storeStoreFence();
        c.add(new aa2(..));
        a = new OkHttpClient(..);
        new u65(..).b();
        u65.b(..).b(GistQueueService.class);
        Object.getClass();
        return v65.b(..);
    }

    private final AnonymousMessageManager getAnonymousMessageManager() {
        DIGraphMessagingInAppKt.getAnonymousMessageManager(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getAnonymousMessageManager(..);
    }

    private final Context getApplication() {
        SDKComponent.INSTANCE.android();
        SDKComponent.android(..).getApplicationContext();
        return AndroidSDKComponent.getApplicationContext(..);
    }

    private final ja0 getCache() {
        cache$delegate.getValue();
        return y63.getValue(..);
    }

    private final File getCacheDirectory() {
        cacheDirectory$delegate.getValue();
        return y63.getValue(..);
    }

    private final GistQueueService getGistQueueService() {
        gistQueueService$delegate.getValue();
        return y63.getValue(..);
    }

    private final InAppPreferenceStore getInAppPreferenceStore() {
        DIGraphMessagingInAppKt.getInAppPreferenceStore(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getInAppPreferenceStore(..);
    }

    private final InAppMessagingState getState() {
        inAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
    }

    private static final GistQueueService gistQueueService_delegate$lambda$2(Queue p0) {
        p0.createGistQueueService();
        return Queue.createGistQueueService(..);
    }

    private final void handleFailedFetch(int p0) {
        xp5.j(p0, "Failed to fetch messages: ");
        Logger$DefaultImpls.error$default(logger, xp5.j(..), 0, 0, 6, 0);
        new InAppMessagingAction$ClearMessageQueue(0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$ClearMessageQueue(..));
        return;
    }

    private final void handleNoContent(int p0) {
        xp5.j(p0, "No messages found for user with response code: ");
        Logger$DefaultImpls.debug$default(logger, xp5.j(..), 0, 2, 0);
        new InAppMessagingAction$ClearMessageQueue(1);
        inAppMessagingManager.dispatch(new InAppMessagingAction$ClearMessageQueue(..));
        return;
    }

    private final void handleSuccessfulFetch(QueueMessagesResponse p0, boolean p1) {
        if (if-nez(p0)) goto L_10;
        Logger$DefaultImpls.error$default(logger, "Received null response body for successful fetch", 0, 0, 6, 0);
        return;
      L_10:
        p0.getInAppMessages();
        Collection.size();
        sx2.i(Collection.size(..), "Found ", " in-app messages for user");
        Logger$DefaultImpls.debug$default(logger, sx2.i(..), 0, 2, 0);
        logger.getAnonymousMessageManager();
        Queue.getAnonymousMessageManager(..).updateAnonymousMessagesLocalStore(QueueMessagesResponse.getInAppMessages(..));
        logger.getAnonymousMessageManager();
        Queue.getAnonymousMessageManager(..).getEligibleAnonymousMessages();
        new ArrayList();
        Iterable.iterator();
      L_3f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Iterable.iterator(..).next();
        MessageKt.isMessageAnonymous(Iterator.next(..));
        if (if-nez(MessageKt.isMessageAnonymous(..))) goto L_3f;
        new ArrayList(..).add(Iterator.next(..));
      L_56:
        CollectionsKt.Z(AnonymousMessageManager.getEligibleAnonymousMessages(..), new ArrayList(..));
        new ArrayList(..).size();
        List.size();
        sx2.o("Processing ", ArrayList.size(..), List.size(..), " regular messages and ", " eligible anonymous messages");
        Logger$DefaultImpls.debug$default(logger, sx2.o(..), 0, 2, 0);
        new InAppMessagingAction$ProcessMessageQueue(CollectionsKt.Z(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$ProcessMessageQueue(..));
        p0.getInboxMessages();
        Collection.size();
        sx2.i(Collection.size(..), "Found ", " inbox messages for user");
        Logger$DefaultImpls.debug$default(logger, sx2.i(..), 0, 2, 0);
        new ArrayList();
        Iterable.iterator();
      L_97:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e9;
        Iterable.iterator(..).next();
        InboxMessageFactory.INSTANCE.fromResponse$messaginginapp_release(Iterator.next(..));
        if (if-eqz(InboxMessageFactory.fromResponse$messaginginapp_release(..))) goto L_e2;
        if (if-eqz(p1)) goto L_d6;
        logger.getInAppPreferenceStore();
        InboxMessage.getQueueId();
        Queue.getInAppPreferenceStore(..).getInboxMessageOpenedStatus(InboxMessage.getQueueId(..));
        if (if-eqz(InAppPreferenceStore.getInboxMessageOpenedStatus(..))) goto L_e3;
        Boolean.booleanValue();
        InboxMessage.copy$default(InboxMessageFactory.fromResponse$messaginginapp_release(..), 0, 0, 0, 0, 0, 0, Boolean.booleanValue(..), 0, 0, 447, 0);
        if (if-nez(InboxMessage.copy$default(..))) goto L_d4;
      L_d4:
      L_d6:
        logger.getInAppPreferenceStore();
        InboxMessage.copy$default(..).getQueueId();
        Queue.getInAppPreferenceStore(..).clearInboxMessageOpenedStatus(InboxMessage.getQueueId(..));
      L_e2:
      L_e3:
        if (if-eqz(0)) goto L_97;
        new ArrayList(..).add(0);
      L_e9:
        new ArrayList(..).size();
        List.size();
        if (if-ge(ArrayList.size(..), List.size(..))) goto L_109;
        List.size();
        new ArrayList(..).size();
        sx2.i(List.size(..), "Filtered out ", " invalid inbox message(s)");
        Logger$DefaultImpls.debug$default(logger, sx2.i(..), 0, 2, 0);
      L_109:
        new InAppMessagingAction$ProcessInboxMessages(new ArrayList(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$ProcessInboxMessages(..));
        return;
    }

    private final o55 interceptNotModifiedResponse(o55 p0, i45 p1) {
        Queue.getInAppPreferenceStore();
        Queue.getInAppPreferenceStore(..).getNetworkResponse(i);
        if (if-eqz(InAppPreferenceStore.getNetworkResponse(..))) goto L_39;
        p0.p();
        qc4.g(InAppPreferenceStore.getNetworkResponse(..), 0);
        g = qc4.g(..);
        c = 200;
        f.getClass();
        ge4.q("X-CIO-MOBILE-SDK-Cache");
        ge4.r("true", "X-CIO-MOBILE-SDK-Cache");
        f.l("X-CIO-MOBILE-SDK-Cache");
        ge4.f(f, "X-CIO-MOBILE-SDK-Cache", "true");
        o55.p(..).a();
        return m55.a(..);
      L_39:
        return o55.p(..);
    }

    private final o55 interceptResponse(o55 p0, i45 p1) {
        if (if-eq(v, 200)) goto L_10;
        if (if-eq(v, 304)) goto L_b;
        return p0;
      L_b:
        Queue.interceptNotModifiedResponse(p0, p1);
        return Queue.interceptNotModifiedResponse(..);
      L_10:
        Queue.interceptSuccessfulResponse(p0, p1);
        return Queue.interceptSuccessfulResponse(..);
    }

    private final o55 interceptSuccessfulResponse(o55 p0, i45 p1) {
        if (if-eqz(B)) goto L_28;
        B.A();
        Queue.getInAppPreferenceStore();
        Queue.getInAppPreferenceStore(..).saveNetworkResponse(i, s55.A(..));
        p0.p();
        B.w();
        qc4.g(s55.A(..), s55.w(..));
        g = qc4.g(..);
        o55.p(..).a();
        return m55.a(..);
      L_28:
        return qc4.g(..);
    }

    private final void updatePollingInterval(wb2 p0) {
        p0.a("X-Gist-Queue-Polling-Interval");
        if (if-eqz(wb2.a(..))) goto L_3c;
        StringsKt.toIntOrNull(wb2.a(..));
        if (if-eqz(StringsKt.toIntOrNull(..))) goto L_3c;
        StringsKt.toIntOrNull(..).intValue();
        if (if-lez(Number.intValue(..))) goto L_3c;
        Queue.getState();
        Queue.getState(..).getPollInterval();
        if (if-eqz(InAppMessagingState.getPollInterval(..))) goto L_3c;
        sx2.i(Number.intValue(..), "Polling interval changed to: ", " seconds");
        Logger$DefaultImpls.debug$default(logger, sx2.i(..), 0, 2, 0);
        new InAppMessagingAction$SetPollingInterval("X-Gist-Queue-Polling-Interval", v1);
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetPollingInterval(..));
      L_3c:
        return;
    }

    private final void updateSseFlag(wb2 p0) {
        p0.a("X-CIO-Use-SSE");
        if (if-eqz(wb2.a(..))) goto L_1e;
        wb2.a(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        if (if-eqz(String.toLowerCase(..))) goto L_1e;
        StringsKt.f0(String.toLowerCase(..));
        if (if-eqz(StringsKt.f0(..))) goto L_1e;
        StringsKt.f0(..).booleanValue();
      L_1e:
      L_1f:
        Queue.getState();
        Queue.getState(..).getSseEnabled();
        if (if-eq(0, InAppMessagingState.getSseEnabled(..))) goto L_44;
        DIGraphMessagingInAppKt.getInAppSseLogger(SDKComponent.INSTANCE);
        Queue.getState();
        Queue.getState(..).getSseEnabled();
        InAppSseLogger.logSseFlagChangedFromTo(InAppMessagingState.getSseEnabled(..), 0);
        new InAppMessagingAction$SetSseEnabled(0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetSseEnabled(..));
      L_44:
        return;
    }

    public void fetchUserMessages() {
        new Queue$fetchUserMessages$1(this, 0);
        BuildersKt.d(scope, 0, 0, new Queue$fetchUserMessages$1(..), 3);
        return;
    }

    public void logDeleted(InboxMessage p0) {
        p0.getClass();
        new Queue$logDeleted$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new Queue$logDeleted$1(..), 3);
        return;
    }

    public void logOpenedStatus(InboxMessage p0, boolean p1) {
        p0.getClass();
        new Queue$logOpenedStatus$1(this, p0, p1, 0);
        BuildersKt.d(scope, 0, 0, new Queue$logOpenedStatus$1(..), 3);
        return;
    }

    public void logView(Message p0) {
        p0.getClass();
        new Queue$logView$1(this, p0, 0);
        BuildersKt.d(scope, 0, 0, new Queue$logView$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.GistQueueService$DefaultImpls
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public final class GistQueueService$DefaultImpls {
    public static Object fetchMessagesForUser$default(GistQueueService p0, Object p1, String p2, nv0 p3, int p4, Object p5) {
        if (if-nez(p5)) goto L_10;
        if (if-eqz(p4)) goto L_b;
        new Object();
      L_b:
        p0.fetchMessagesForUser(new Object(..), p2, p3);
        return GistQueueService.fetchMessagesForUser(..);
      L_10:
        ts3.m("Super calls with default arguments not supported in this target, function: fetchMessagesForUser");
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public final class Queue$Companion {
    private Queue$Companion() {
        new Object();
        return;
    }

    public Queue$Companion(DefaultConstructorMarker p0) {
        new Queue$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$createGistQueueService$$inlined$-addInterceptor$1
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

public final class Queue$createGistQueueService$$inlined$-addInterceptor$1 {
    final Queue this$0;

    public Queue$createGistQueueService$$inlined$-addInterceptor$1(Queue p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final o55 intercept(mq2 p0) {
        p0.getClass();
        e.b();
        Queue.access$getState(this$0);
        NetworkUtilities$Companion.addCommonHeaders$messaginginapp_release$default(NetworkUtilities.Companion, i45.b(..), Queue.access$getState(..), 0, 4, 0);
        i45.b(..).c("Cache-Control", "no-cache");
        new i45(i45.b(..));
        p0.b(new i45(..));
        Queue.access$interceptResponse(this$0, a05.b(..), e);
        return Queue.access$interceptResponse(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$fetchUserMessages$1
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

final class Queue$fetchUserMessages$1 extends SuspendLambda {
    int label;
    final Queue this$0;

    public Queue$fetchUserMessages$1(Queue p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new Queue$fetchUserMessages$1(this$0, p1);
        return new Queue$fetchUserMessages$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        Queue$fetchUserMessages$1.invoke(p0, p1);
        return Queue$fetchUserMessages$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        Queue$fetchUserMessages$1.create(p0, p1);
        Queue$fetchUserMessages$1.create(..).invokeSuspend(Unit.a);
        return Queue$fetchUserMessages$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1b;
        if (if-ne(label, 1)) goto L_15;
        b.b(p0);
      L_15:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1b:
        b.b(CoroutineSingletons.d);
        Queue.access$getLogger$p(this$0);
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), "Fetching user messages", 0, 2, 0);
        Queue.access$getGistQueueService(this$0);
        Queue.access$getState(this$0);
        Queue.access$getState(..).getSessionId();
        label = 1;
        GistQueueService$DefaultImpls.fetchMessagesForUser$default(Queue.access$getGistQueueService(..), 0, InAppMessagingState.getSessionId(..), "call to 'resume' before 'invoke' with coroutine", 1, 0);
        if (if-ne(GistQueueService$DefaultImpls.fetchMessagesForUser$default(..), CoroutineSingletons.d)) goto L_46;
        return CoroutineSingletons.d;
      L_46:
        A.a("X-CIO-MOBILE-SDK-Cache");
        Intrinsics.c(wb2.a(..), "true");
        if (if-eq(v, 204)) goto L_7a;
        if (if-ne(v, 304)) goto L_65;
      L_65:
        if (if-eqz(U)) goto L_76;
        Queue.access$handleSuccessfulFetch(this$0, b, Intrinsics.c(..));
      L_74:
      L_76:
        Queue.access$handleFailedFetch(this$0, v);
      L_7a:
        Queue.access$handleNoContent(this$0, v);
      L_7f:
        Queue.access$updatePollingInterval(this$0, A);
        Queue.access$updateSseFlag(this$0, A);
      L_8a:
      L_92:
        Queue.access$getLogger$p(this$0);
        this$0.getMessage();
        db0.i("Error fetching messages: ", Throwable.getMessage(..));
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), db0.i(..), 0, 2, 0);
      L_a5:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$logDeleted$1
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

final class Queue$logDeleted$1 extends SuspendLambda {
    final InboxMessage $message;
    int label;
    final Queue this$0;

    public Queue$logDeleted$1(Queue p0, InboxMessage p1, nv0 p2) {
        this$0 = p0;
        $message = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new Queue$logDeleted$1(this$0, $message, p1);
        return new Queue$logDeleted$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        Queue$logDeleted$1.invoke(p0, p1);
        return Queue$logDeleted$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        Queue$logDeleted$1.create(p0, p1);
        Queue$logDeleted$1.create(..).invokeSuspend(Unit.a);
        return Queue$logDeleted$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_19;
        if (if-ne(label, 1)) goto L_13;
        b.b(p0);
      L_13:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_19:
        b.b("Deleting inbox message: ");
        Queue.access$getLogger$p(this$0);
        InboxMessageExtensionsKt.toLogString($message);
        new StringBuilder("Deleting inbox message: ");
        new StringBuilder(..).append(InboxMessageExtensionsKt.toLogString(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), StringBuilder.toString(..), 0, 2, 0);
        Queue.access$getGistQueueService(this$0);
        $message.getQueueId();
        Queue.access$getState(this$0);
        Queue.access$getState(..).getSessionId();
        label = 1;
        Queue.access$getGistQueueService(..).logUserMessageView(InboxMessage.getQueueId(..), InAppMessagingState.getSessionId(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(GistQueueService.logUserMessageView(..), CoroutineSingletons.d)) goto L_57;
        return CoroutineSingletons.d;
      L_57:
        Queue.access$getInAppPreferenceStore(this$0);
        $message.getQueueId();
        InAppPreferenceStore.clearInboxMessageOpenedStatus(InboxMessage.getQueueId(..));
      L_67:
        Queue.access$getLogger$p(this$0);
        InboxMessageExtensionsKt.toLogString($message);
        Throwable.getMessage();
        sx2.p("Failed to delete inbox message ", InboxMessageExtensionsKt.toLogString(..), ": ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(Queue.access$getLogger$p(..), sx2.p(..), 0, 0, 6, 0);
      L_86:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$logOpenedStatus$1
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

final class Queue$logOpenedStatus$1 extends SuspendLambda {
    final InboxMessage $message;
    final boolean $opened;
    int label;
    final Queue this$0;

    public Queue$logOpenedStatus$1(Queue p0, InboxMessage p1, boolean p2, nv0 p3) {
        this$0 = p0;
        $message = p1;
        $opened = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new Queue$logOpenedStatus$1(this$0, $message, $opened, p1);
        return new Queue$logOpenedStatus$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        Queue$logOpenedStatus$1.invoke(p0, p1);
        return Queue$logOpenedStatus$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        Queue$logOpenedStatus$1.create(p0, p1);
        Queue$logOpenedStatus$1.create(..).invokeSuspend(Unit.a);
        return Queue$logOpenedStatus$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_19;
        if (if-ne(label, 1)) goto L_13;
        b.b(p0);
      L_13:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_19:
        b.b("Updating inbox message ");
        Queue.access$getLogger$p(this$0);
        InboxMessageExtensionsKt.toLogString($message);
        new StringBuilder("Updating inbox message ");
        new StringBuilder(..).append(InboxMessageExtensionsKt.toLogString(..));
        new StringBuilder(..).append(" opened status to: ");
        new StringBuilder(..).append($opened);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), StringBuilder.toString(..), 0, 2, 0);
        Queue.access$getGistQueueService(this$0);
        $message.getQueueId();
        Queue.access$getState(this$0);
        Queue.access$getState(..).getSessionId();
        Boolean.valueOf($opened);
        new Pair("opened", Boolean.valueOf(..));
        um3.b(new Pair(..));
        label = 1;
        Queue.access$getGistQueueService(..).logInboxMessageOpened(InboxMessage.getQueueId(..), InAppMessagingState.getSessionId(..), um3.b(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(GistQueueService.logInboxMessageOpened(..), CoroutineSingletons.d)) goto L_72;
        return CoroutineSingletons.d;
      L_72:
        Queue.access$getInAppPreferenceStore(this$0);
        $message.getQueueId();
        InAppPreferenceStore.saveInboxMessageOpenedStatus(InboxMessage.getQueueId(..), $opened);
      L_84:
        Queue.access$getLogger$p(this$0);
        InboxMessageExtensionsKt.toLogString($message);
        Throwable.getMessage();
        sx2.p("Failed to update inbox message ", InboxMessageExtensionsKt.toLogString(..), " opened status: ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(Queue.access$getLogger$p(..), sx2.p(..), 0, 0, 6, 0);
      L_a3:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.listeners.Queue$logView$1
// ============================================================
package io.customer.messaginginapp.gist.data.listeners;

final class Queue$logView$1 extends SuspendLambda {
    final Message $message;
    int label;
    final Queue this$0;

    public Queue$logView$1(Queue p0, Message p1, nv0 p2) {
        this$0 = p0;
        $message = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new Queue$logView$1(this$0, $message, p1);
        return new Queue$logView$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        Queue$logView$1.invoke(p0, p1);
        return Queue$logView$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        Queue$logView$1.create(p0, p1);
        Queue$logView$1.create(..).invokeSuspend(Unit.a);
        return Queue$logView$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1c;
        if (if-eq(label, 1)) goto L_f;
        if (if-ne(label, 2)) goto L_16;
      L_f:
        b.b(p0);
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1c:
        b.b(p0);
        Queue.access$getLogger$p(this$0);
        new StringBuilder("Logging view for message: ");
        new StringBuilder(..).append($message);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), StringBuilder.toString(..), 0, 2, 0);
        $message.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_5d;
        Queue.access$getGistQueueService(this$0);
        $message.getQueueId();
        Queue.access$getState(this$0);
        Queue.access$getState(..).getSessionId();
        label = 1;
        Queue.access$getGistQueueService(..).logUserMessageView(Message.getQueueId(..), InAppMessagingState.getSessionId(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(GistQueueService.logUserMessageView(..), CoroutineSingletons.d)) goto L_8d;
      L_5d:
        Queue.access$getGistQueueService(Message.getQueueId(..));
        $message.getMessageId();
        Queue.access$getState(this$0);
        Queue.access$getState(..).getSessionId();
        label = 2;
        Queue.access$getGistQueueService(..).logMessageView(Message.getMessageId(..), InAppMessagingState.getSessionId(..), GistQueueService.logUserMessageView(..));
        if (if-ne(GistQueueService.logMessageView(..), CoroutineSingletons.d)) goto L_8d;
      L_79:
        return CoroutineSingletons.d;
      L_7a:
        Queue.access$getLogger$p(this$0);
        Queue.access$getGistQueueService(..).getMessage();
        db0.i("Failed to log message view: ", Throwable.getMessage(..));
        Logger$DefaultImpls.debug$default(Queue.access$getLogger$p(..), db0.i(..), 0, 2, 0);
      L_8d:
        return Unit.a;
    }

}

