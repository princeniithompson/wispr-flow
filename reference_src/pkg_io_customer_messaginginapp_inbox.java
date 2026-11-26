// Package bundle: io.customer.messaginginapp.inbox (6 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInbox
// ============================================================
package io.customer.messaginginapp.inbox;

public final class NotificationInbox {
    private final CoroutineScope coroutineScope;
    private final DispatchersProvider dispatchersProvider;
    private final InAppMessagingManager inAppMessagingManager;
    private final CopyOnWriteArraySet listeners;
    private final Logger logger;

    public NotificationInbox(Logger p0, CoroutineScope p1, DispatchersProvider p2, InAppMessagingManager p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        logger = p0;
        coroutineScope = p1;
        dispatchersProvider = p2;
        inAppMessagingManager = p3;
        new CopyOnWriteArraySet();
        listeners = new CopyOnWriteArraySet(..);
        new d04(4);
        new io0(27);
        new b44(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        p3.subscribeToAttribute(new d04(..), new io0(..), new b44(..));
        return;
    }

    private static final Set _init_$lambda$0(InAppMessagingState p0) {
        p0.getClass();
        p0.getInboxMessages();
        return InAppMessagingState.getInboxMessages(..);
    }

    private static final boolean _init_$lambda$1(Set p0, Set p1) {
        p0.getClass();
        p1.getClass();
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    private static final Unit _init_$lambda$2(NotificationInbox p0, Set p1) {
        p1.getClass();
        CollectionsKt.n0(p1);
        p0.notifyAllListeners(CollectionsKt.n0(..));
        return Unit.a;
    }

    public static boolean a(Set p0, Set p1) {
        NotificationInbox._init_$lambda$1(p0, p1);
        return NotificationInbox._init_$lambda$1(..);
    }

    public static final void access$notifyListener(NotificationInbox p0, NotificationInboxChangeListener p1, List p2) {
        p0.notifyListener(p1, p2);
        return;
    }

    public static void addChangeListener$default(NotificationInbox p0, NotificationInboxChangeListener p1, String p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.addChangeListener(p1, 0);
        return;
    }

    public static Set b(InAppMessagingState p0) {
        NotificationInbox._init_$lambda$0(p0);
        return NotificationInbox._init_$lambda$0(..);
    }

    public static Unit c(NotificationInbox p0, Set p1) {
        NotificationInbox._init_$lambda$2(p0, p1);
        return NotificationInbox._init_$lambda$2(..);
    }

    private final void fetchMessagesWithCallback(String p0, Function1 p1) {
        new NotificationInbox$fetchMessagesWithCallback$1(this, p0, p1, 0);
        BuildersKt.d(coroutineScope, 0, 0, new NotificationInbox$fetchMessagesWithCallback$1(..), 3);
        return;
    }

    private final List filterMessagesByTopic(List p0, String p1) {
        if (if-nez(p1)) goto L_3;
      L_3:
        new ArrayList();
        p0.iterator();
      L_c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41;
        Iterable.iterator(..).next();
        Iterator.next(..).getTopics();
        if (if-eqz(InboxMessage.getTopics(..))) goto L_26;
        InboxMessage.getTopics(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_26;
      L_26:
        InboxMessage.getTopics(..).iterator();
      L_2a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c;
        Iterable.iterator(..).next();
        d.n(Iterator.next(..), p1, 1);
        if (if-eqz(d.n(..))) goto L_2a;
        new ArrayList(..).add(Iterator.next(..));
      L_41:
      L_42:
        new NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1();
        CollectionsKt.i0(new ArrayList(..), new NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1(..));
        return CollectionsKt.i0(..);
    }

    private final InAppMessagingState getCurrentState() {
        inAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
    }

    public static Object getMessages$default(NotificationInbox p0, String p1, nv0 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.getMessages(0, p2);
        return NotificationInbox.getMessages(..);
    }

    private final void notifyAllListeners(List p0) {
        ok0.p(listeners, 10);
        new ArrayList(ok0.p(..));
        listeners.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).component1();
        Iterator.next(..).component2();
        NotificationInbox.filterMessagesByTopic(p0, NotificationInbox$ListenerRegistration.component2(..));
        new Pair(NotificationInbox$ListenerRegistration.component1(..), NotificationInbox.filterMessagesByTopic(..));
        new ArrayList(..).add(new Pair(..));
      L_32:
        dispatchersProvider.getMain();
        new NotificationInbox$notifyAllListeners$1(new ArrayList(..), this, 0);
        BuildersKt.d(coroutineScope, DispatchersProvider.getMain(..), 0, new NotificationInbox$notifyAllListeners$1(..), 2);
        return;
    }

    private final void notifyListener(NotificationInboxChangeListener p0, List p1) {
        p0.onMessagesChanged(p1);
        return;
        Throwable.getMessage();
        db0.i("Error notifying inbox listener: ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(logger, db0.i(..), 0, 0, 6, 0);
        return;
    }

    public static void trackMessageClicked$default(NotificationInbox p0, InboxMessage p1, String p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.trackMessageClicked(p1, 0);
        return;
    }

    public final void addChangeListener(NotificationInboxChangeListener p0) {
        p0.getClass();
        NotificationInbox.addChangeListener$default(this, p0, 0, 2, 0);
        return;
    }

    public final void addChangeListener(NotificationInboxChangeListener p0, String p1) {
        p0.getClass();
        new NotificationInbox$ListenerRegistration(p0, p1);
        listeners.add(new NotificationInbox$ListenerRegistration(..));
        NotificationInbox.getCurrentState();
        InAppMessagingState.getInboxMessages();
        CollectionsKt.n0(InAppMessagingState.getInboxMessages(..));
        NotificationInbox.filterMessagesByTopic(CollectionsKt.n0(..), p1);
        NotificationInbox.notifyListener(p0, NotificationInbox.filterMessagesByTopic(..));
        return;
    }

    public final void fetchMessages(String p0, Function1 p1) {
        p1.getClass();
        NotificationInbox.fetchMessagesWithCallback(p0, p1);
        return;
    }

    public final void fetchMessages(Function1 p0) {
        p0.getClass();
        NotificationInbox.fetchMessagesWithCallback(0, p0);
        return;
    }

    public final Object getMessages(String p0, nv0 p1) {
        NotificationInbox.getCurrentState();
        InAppMessagingState.getInboxMessages();
        CollectionsKt.n0(InAppMessagingState.getInboxMessages(..));
        NotificationInbox.filterMessagesByTopic(CollectionsKt.n0(..), p0);
        return NotificationInbox.filterMessagesByTopic(..);
    }

    public final Object getMessages(nv0 p0) {
        NotificationInbox.getMessages$default(this, 0, p0, 1, 0);
        return NotificationInbox.getMessages$default(..);
    }

    public final void markMessageDeleted(InboxMessage p0) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$DeleteMessage(p0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$InboxAction$DeleteMessage(..));
        return;
    }

    public final void markMessageOpened(InboxMessage p0) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$UpdateOpened(p0, 1);
        inAppMessagingManager.dispatch(new InAppMessagingAction$InboxAction$UpdateOpened(..));
        return;
    }

    public final void markMessageUnopened(InboxMessage p0) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$UpdateOpened(p0, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$InboxAction$UpdateOpened(..));
        return;
    }

    public final void removeChangeListener(NotificationInboxChangeListener p0) {
        p0.getClass();
        listeners.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25;
        Iterable.iterator(..).next();
        Iterator.next(..).getListener();
        Intrinsics.c(NotificationInbox$ListenerRegistration.getListener(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_9;
        listeners.remove(Iterator.next(..));
      L_25:
        return;
    }

    public final void trackMessageClicked(InboxMessage p0) {
        p0.getClass();
        NotificationInbox.trackMessageClicked$default(this, p0, 0, 2, 0);
        return;
    }

    public final void trackMessageClicked(InboxMessage p0, String p1) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$TrackClicked(p0, p1);
        inAppMessagingManager.dispatch(new InAppMessagingAction$InboxAction$TrackClicked(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInboxChangeListener
// ============================================================
package io.customer.messaginginapp.inbox;

public abstract class NotificationInboxChangeListener {
    public abstract void onMessagesChanged(List p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInbox$ListenerRegistration
// ============================================================
package io.customer.messaginginapp.inbox;

final class NotificationInbox$ListenerRegistration {
    private final NotificationInboxChangeListener listener;
    private final String topic;

    public NotificationInbox$ListenerRegistration(NotificationInboxChangeListener p0, String p1) {
        p0.getClass();
        new Object();
        listener = p0;
        topic = p1;
        return;
    }

    public NotificationInbox$ListenerRegistration(NotificationInboxChangeListener p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new NotificationInbox$ListenerRegistration(p0, 0);
        return;
    }

    public static NotificationInbox$ListenerRegistration copy$default(NotificationInbox$ListenerRegistration p0, NotificationInboxChangeListener p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(listener, topic);
        return NotificationInbox$ListenerRegistration.copy(..);
    }

    public final NotificationInboxChangeListener component1() {
        return listener;
    }

    public final String component2() {
        return topic;
    }

    public final NotificationInbox$ListenerRegistration copy(NotificationInboxChangeListener p0, String p1) {
        p0.getClass();
        new NotificationInbox$ListenerRegistration(p0, p1);
        return new NotificationInbox$ListenerRegistration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(listener, listener);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(topic, topic);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final NotificationInboxChangeListener getListener() {
        return listener;
    }

    public final String getTopic() {
        return topic;
    }

    public int hashCode() {
        listener.hashCode();
        if (if-nez(topic)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ListenerRegistration(listener=");
        new StringBuilder(..).append(listener);
        new StringBuilder(..).append(", topic=");
        new StringBuilder(..).append(topic);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInbox$fetchMessagesWithCallback$1
// ============================================================
package io.customer.messaginginapp.inbox;

final class NotificationInbox$fetchMessagesWithCallback$1 extends SuspendLambda {
    final Function1 $callback;
    final String $topic;
    int label;
    final NotificationInbox this$0;

    public NotificationInbox$fetchMessagesWithCallback$1(NotificationInbox p0, String p1, Function1 p2, nv0 p3) {
        this$0 = p0;
        $topic = p1;
        $callback = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new NotificationInbox$fetchMessagesWithCallback$1(this$0, $topic, $callback, p1);
        return new NotificationInbox$fetchMessagesWithCallback$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        NotificationInbox$fetchMessagesWithCallback$1.invoke(p0, p1);
        return NotificationInbox$fetchMessagesWithCallback$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        NotificationInbox$fetchMessagesWithCallback$1.create(p0, p1);
        NotificationInbox$fetchMessagesWithCallback$1.invokeSuspend(Unit.a);
        return NotificationInbox$fetchMessagesWithCallback$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_16;
        if (if-ne(label, 1)) goto L_f;
        b.b(p0);
      L_f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_16:
        b.b(p0);
        label = 1;
        this$0.getMessages($topic, 0);
        if (if-ne(NotificationInbox.getMessages(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        Result.a(NotificationInbox.getMessages(..));
        $callback.invoke(Result.a(..));
      L_32:
        b.a(Result.a(..));
        Result.a(b.a(..));
        $callback.invoke(Result.a(..));
      L_41:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1
// ============================================================
package io.customer.messaginginapp.inbox;

public final class NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1 {
    public NotificationInbox$filterMessagesByTopic$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getSentAt();
        p0.getSentAt();
        jm0.a(InboxMessage.getSentAt(..), InboxMessage.getSentAt(..));
        return jm0.a(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.inbox.NotificationInbox$notifyAllListeners$1
// ============================================================
package io.customer.messaginginapp.inbox;

final class NotificationInbox$notifyAllListeners$1 extends SuspendLambda {
    final List $notificationsToSend;
    int label;
    final NotificationInbox this$0;

    public NotificationInbox$notifyAllListeners$1(List p0, NotificationInbox p1, nv0 p2) {
        $notificationsToSend = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new NotificationInbox$notifyAllListeners$1($notificationsToSend, this$0, p1);
        return new NotificationInbox$notifyAllListeners$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        NotificationInbox$notifyAllListeners$1.invoke(p0, p1);
        return NotificationInbox$notifyAllListeners$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        NotificationInbox$notifyAllListeners$1.create(p0, p1);
        NotificationInbox$notifyAllListeners$1.invokeSuspend(Unit.a);
        return NotificationInbox$notifyAllListeners$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_2c;
        b.b(p0);
        $notificationsToSend.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Iterable.iterator(..).next();
        NotificationInbox.access$notifyListener(this$0, d, e);
      L_29:
        return Unit.a;
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}

