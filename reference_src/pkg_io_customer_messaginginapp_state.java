// Package bundle: io.customer.messaginginapp.state (47 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessageReducerKt
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessageReducerKt {
    private static final Function2 inAppMessagingReducer;

    static <clinit>() {
        new io0(19);
        inAppMessagingReducer = new io0(..);
        return;
    }

    public static InAppMessagingState a(InAppMessagingState p0, Object p1) {
        InAppMessageReducerKt.inAppMessagingReducer$lambda$6(p0, p1);
        return InAppMessageReducerKt.inAppMessagingReducer$lambda$6(..);
    }

    public static final Function2 getInAppMessagingReducer() {
        return InAppMessageReducerKt.inAppMessagingReducer;
    }

    private static final InAppMessagingState inAppMessagingReducer$lambda$6(InAppMessagingState p0, Object p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v1)) goto L_42;
        p1.getSiteId();
        p1.getDataCenter();
        p1.getEnvironment();
        db0.f();
        InAppMessagingState.copy$default(p0, InAppMessagingAction$Initialize.getSiteId(..), InAppMessagingAction$Initialize.getDataCenter(..), InAppMessagingAction$Initialize.getEnvironment(..), 0L, v6, 0, 0, 0, db0.f(..), 0, 0, 0, 0, 0, 0);
      L_3a:
      L_3f:
      L_42:
        if (if-eqz(2)) goto L_68;
        InAppMessagingState.copy$default(..).getRoute();
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, InAppMessagingAction$SetPageRoute.getRoute(..), 0, 0, 0, 0, 0, 0, 0);
      L_68:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_8d;
        2.getUser();
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, InAppMessagingAction$SetUserIdentifier.getUser(..), 0, 0, 0, 0, 0, 0, 0, 0, 0);
      L_8d:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_b2;
        p0.getAnonymousId();
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, InAppMessagingAction$SetAnonymousIdentifier.getAnonymousId(..), 0, 0, 0, 0, 0, 0, 0, 0);
      L_b2:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_fa;
        p0.isContentEmpty();
        if (if-eqz(InAppMessagingAction$ClearMessageQueue.isContentEmpty(..))) goto L_dc;
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, 0, EmptySet.d, EmptySet.d, 0, 0);
      L_dc:
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, 0, EmptySet.d, 0, 0, 0);
      L_fa:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_124;
        p0.getMessages();
        CollectionsKt.q0(InAppMessagingAction$ProcessMessageQueue.getMessages(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, 0, CollectionsKt.q0(..), 0, 0, 0);
      L_124:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_14e;
        p0.getMessages();
        CollectionsKt.q0(InAppMessagingAction$ProcessInboxMessages.getMessages(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, 0, 0, CollectionsKt.q0(..), 0, 0);
      L_14e:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_1c0;
        p0.getMessage();
        InboxMessage.getQueueId();
        p0.getInboxMessages();
        ok0.p(InAppMessagingState.getInboxMessages(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_171:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a0;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        Intrinsics.c(InboxMessage.getQueueId(..), InboxMessage.getQueueId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_19c;
        p0.getOpened();
        InboxMessage.copy$default(Iterator.next(..), 0, 0, 0, 0, 0, 0, InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..), 0, 0, 447, 0);
      L_19c:
        new ArrayList(..).add(InboxMessage.copy$default(..));
      L_1a0:
        CollectionsKt.q0(new ArrayList(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, 0, 0, 0, 0, CollectionsKt.q0(..), 0, 0);
      L_1c0:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_218;
        p0.getMessage();
        InboxMessage.getQueueId();
        p0.getInboxMessages();
        new ArrayList();
        Iterable.iterator();
      L_1dd:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f8;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        Intrinsics.c(InboxMessage.getQueueId(..), InboxMessage.getQueueId(..));
        if (if-nez(Intrinsics.c(..))) goto L_1dd;
        new ArrayList(..).add(Iterator.next(..));
      L_1f8:
        CollectionsKt.q0(new ArrayList(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, 0, 0, 0, 0, CollectionsKt.q0(..), 0, 0);
      L_218:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_222;
      L_222:
        if (if-eqz(p0)) goto L_247;
        p0.getInterval();
        InAppMessagingState.copy$default(p0, 0, 0, 0, InAppMessagingAction$SetPollingInterval.getInterval(..), InboxMessage.copy$default(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
      L_247:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_26f;
        p0.getEnabled();
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, InAppMessagingAction$SetSseEnabled.getEnabled(..));
      L_26a:
      L_26f:
        if (if-eqz(0)) goto L_283;
        InAppMessagingState.copy$default(..).getMessage();
        InAppMessagingStateExtensionsKt.withMessageDismissed(p0, InAppMessagingAction$EngineAction$MessageLoadingFailed.getMessage(..), 0);
      L_283:
        if (if-eqz(0)) goto L_2ac;
        InAppMessagingAction$LoadMessage.getMessage();
        new ModalMessageState$Loading(InAppMessagingAction$LoadMessage.getMessage(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, 0, new ModalMessageState$Loading(..), 0, 0, 0, 0, 0);
      L_2ac:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_2db;
        db0.f();
        new QueuedInlineMessagesState(0, 1, 0);
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, db0.f(..), ModalMessageState$Initial.INSTANCE, new QueuedInlineMessagesState(..), EmptySet.d, EmptySet.d, EmptySet.d, 0);
      L_2db:
        if (if-eqz(InAppMessagingState.copy$default(..))) goto L_323;
        InAppMessagingState.copy$default(..).getMessages();
        p0.getQueuedInlineMessagesState();
        Iterable.iterator();
      L_2ed:
      L_2ee:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_307;
        Iterable.iterator(..).next();
        Iterator.next(..).getEmbeddedElementId();
        if (if-eqz(Message.getEmbeddedElementId(..))) goto L_2ee;
        QueuedInlineMessagesState.addMessage(Iterator.next(..), Message.getEmbeddedElementId(..));
        if (if-nez(QueuedInlineMessagesState.addMessage(..))) goto L_2ed;
      L_307:
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, InboxMessage.copy$default(..), 0, 0, 0, 0, 0, InAppMessagingState.getQueuedInlineMessagesState(..), 0, 0, 0, 0);
      L_323:
        if (if-eqz(0)) goto L_3cb;
        p0.getMessage();
        Message.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_3c7;
        InAppMessagingActionKt.shouldMarkMessageAsShown(p0);
        if (if-eqz(InAppMessagingActionKt.shouldMarkMessageAsShown(..))) goto L_349;
        p0.getShownMessageQueueIds();
        oj5.g(Message.getQueueId(..), InAppMessagingState.getShownMessageQueueIds(..));
      L_347:
      L_349:
        p0.getShownMessageQueueIds();
      L_34e:
        p0.getMessagesInQueue();
        new ArrayList();
        Iterable.iterator();
      L_35d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_378;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        Intrinsics.c(Message.getQueueId(..), Message.getQueueId(..));
        if (if-nez(Intrinsics.c(..))) goto L_35d;
        new ArrayList(..).add(Iterator.next(..));
      L_378:
        CollectionsKt.q0(new ArrayList(..));
        p0.getMessage();
        Message.isEmbedded();
        if (if-eqz(Message.isEmbedded(..))) goto L_3a5;
        p0.getMessage();
        Message.getEmbeddedElementId();
        if (if-nez(Message.getEmbeddedElementId(..))) goto L_392;
      L_392:
        p0.getMessage();
        new InlineMessageState$Embedded(InAppMessagingAction$DisplayMessage.getMessage(..), "");
        InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage(p0, Message.getQueueId(..), new InlineMessageState$Embedded(..), oj5.g(..), CollectionsKt.q0(..));
      L_3a5:
        InAppMessagingAction$DisplayMessage.getMessage();
        new ModalMessageState$Displayed(InAppMessagingAction$DisplayMessage.getMessage(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, Iterator.next(..), 0, 0, 0, 0, new ModalMessageState$Displayed(..), 0, CollectionsKt.q0(..), 0, oj5.g(..), 0);
      L_3c4:
        if (if-nez(InAppMessagingState.copy$default(..))) goto L_26a;
      L_3c7:
      L_3c8:
      L_3c9:
      L_3cb:
        if (if-eqz(0)) goto L_3e2;
        InAppMessagingState.copy$default(..).getMessage();
        InAppMessagingActionKt.shouldMarkMessageAsShown(InAppMessagingState.copy$default(..));
        InAppMessagingStateExtensionsKt.withMessageDismissed(p0, InAppMessagingAction$DismissMessage.getMessage(..), InAppMessagingActionKt.shouldMarkMessageAsShown(..));
      L_3e2:
        if (if-eqz(InAppMessagingAction$DismissMessage.getMessage(..))) goto L_3e7;
      L_3e6:
      L_3e7:
        if (if-eqz(InAppMessagingAction$DismissMessage.getMessage(..))) goto L_3ec;
      L_3ec:
        SDKComponent.INSTANCE.getLogger();
        db0.h(InAppMessagingStateExtensionsKt.withMessageDismissed(..), "Unhandled action received: ");
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.h(..), 0, InAppMessagingState.copy$default(..), 0);
      L_3fc:
      L_3fd:
        p0.diff(p0);
        InAppMessagingState.diff(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_45f;
        SDKComponent.INSTANCE.getLogger();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), "Store: state changes after action:", 0, InAppMessagingState.copy$default(..), 0);
        InAppMessagingState.diff(..).entrySet();
        Map.entrySet(..).iterator();
      L_41a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45e;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        SDKComponent.INSTANCE.getLogger();
        new StringBuilder("  ");
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).append(": ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(" -> ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), StringBuilder.toString(..), 0, InAppMessagingState.copy$default(..), 0);
      L_45e:
        return p0;
      L_45f:
        SDKComponent.INSTANCE.getLogger();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), "Store: no state changes after action", 0, InAppMessagingState.copy$default(..), 0);
        return p0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction
// ============================================================
package io.customer.messaginginapp.state;

public abstract class InAppMessagingAction {
    private InAppMessagingAction() {
        new Object();
        return;
    }

    public InAppMessagingAction(DefaultConstructorMarker p0) {
        new InAppMessagingAction();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingActionKt
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingActionKt {
    public static final boolean shouldMarkMessageAsShown(InAppMessagingAction p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_1b;
        p0.getMessage();
        Message.getGistProperties();
        Message.getGistProperties(..).getPersistent();
        if (if-nez(GistProperties.getPersistent(..))) goto L_1a;
        return 1;
      L_1a:
        return 0;
      L_1b:
        if (if-eqz(v0)) goto L_3c;
        GistProperties.getPersistent(..).getMessage();
        Message.getGistProperties();
        Message.getGistProperties(..).getPersistent();
        if (if-eqz(GistProperties.getPersistent(..))) goto L_3c;
        GistProperties.getPersistent(..).getShouldLog();
        if (if-eqz(InAppMessagingAction$DismissMessage.getShouldLog(..))) goto L_3c;
        GistProperties.getPersistent(..).getViaCloseAction();
        if (if-eqz(InAppMessagingAction$DismissMessage.getViaCloseAction(..))) goto L_3c;
        return 1;
      L_3c:
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingManager {
    private final GistListener listener;
    private final CoroutineScope scope;
    private final rg6 store;
    private final MutableStateFlow storeStateFlow;

    public InAppMessagingManager() {
        new InAppMessagingManager(0, 1, 0);
        return;
    }

    public InAppMessagingManager(GistListener p0) {
        new Object();
        listener = p0;
        new Object(..).createStore();
        store = InAppMessagingManager.createStore(..);
        rg6.getState();
        StateFlowKt.a(rg6.getState(..));
        storeStateFlow = StateFlowKt.a(..);
        SDKComponent.INSTANCE.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        scope = ScopeProvider.getInAppLifecycleScope(..);
        rg6.a();
        new cd2(3);
        e = new Object(..);
        VarHandle.storeStoreFence();
        rg6.a(..).invoke(new cd2(..));
        return;
    }

    public InAppMessagingManager(GistListener p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new InAppMessagingManager(0);
        return;
    }

    private static final Unit _init_$lambda$0(InAppMessagingManager p0) {
        store.getState();
        storeStateFlow.setValue(rg6.getState(..));
        return Unit.a;
    }

    public static Unit a(Function1 p0, InAppMessagingManager p1) {
        InAppMessagingManager.subscribe$lambda$1(p0, p1);
        return InAppMessagingManager.subscribe$lambda$1(..);
    }

    public static final MutableStateFlow access$getStoreStateFlow$p(InAppMessagingManager p0) {
        return storeStateFlow;
    }

    public static boolean b(Object p0, Object p1) {
        InAppMessagingManager.subscribeToAttribute$lambda$2(p0, p1);
        return InAppMessagingManager.subscribeToAttribute$lambda$2(..);
    }

    public static boolean c(InAppMessagingState p0, InAppMessagingState p1) {
        InAppMessagingManager.subscribeToState$lambda$3(p0, p1);
        return InAppMessagingManager.subscribeToState$lambda$3(..);
    }

    public static InAppMessagingManager copy$default(InAppMessagingManager p0, GistListener p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(listener);
        return InAppMessagingManager.copy(..);
    }

    private final rg6 createStore() {
        InAppMessageReducerKt.getInAppMessagingReducer();
        new InAppMessagingState(0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        InAppMessagingMiddlewaresKt.loggerMiddleware();
        InAppMessagingMiddlewaresKt.routeChangeMiddleware();
        InAppMessagingMiddlewaresKt.displayModalMessageMiddleware();
        InAppMessagingMiddlewaresKt.gistLoggingMessageMiddleware();
        InAppMessagingMiddlewaresKt.processMessages();
        InAppMessagingMiddlewaresKt.processInboxMessages();
        InAppMessagingMiddlewaresKt.errorLoggerMiddleware();
        InAppMessagingMiddlewaresKt.gistListenerMiddleware(listener);
        a.a(8);
        a.a(InAppMessageReducerKt.getInAppMessagingReducer(..), new InAppMessagingState(..), a.a(..));
        return a.a(..);
    }

    public static Unit d(InAppMessagingManager p0) {
        InAppMessagingManager._init_$lambda$0(p0);
        return InAppMessagingManager._init_$lambda$0(..);
    }

    private static final Unit subscribe$lambda$1(Function1 p0, InAppMessagingManager p1) {
        store.getState();
        p0.invoke(rg6.getState(..));
        return Unit.a;
    }

    public static Job subscribeToAttribute$default(InAppMessagingManager p0, Function1 p1, Function2 p2, Function1 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_b;
        new io0(20);
      L_b:
        p0.subscribeToAttribute(p1, new io0(..), p3);
        return InAppMessagingManager.subscribeToAttribute(..);
    }

    private static final boolean subscribeToAttribute$lambda$2(Object p0, Object p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static Job subscribeToState$default(InAppMessagingManager p0, Function2 p1, Function1 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_b;
        new io0(21);
      L_b:
        p0.subscribeToState(new io0(..), p2);
        return InAppMessagingManager.subscribeToState(..);
    }

    private static final boolean subscribeToState$lambda$3(InAppMessagingState p0, InAppMessagingState p1) {
        p0.getClass();
        p1.getClass();
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public final GistListener component1() {
        return listener;
    }

    public final InAppMessagingManager copy(GistListener p0) {
        new InAppMessagingManager(p0);
        return new InAppMessagingManager(..);
    }

    public final Object dispatch(InAppMessagingAction p0) {
        p0.getClass();
        store.d();
        rg6.d(..).invoke(p0);
        return Function1.invoke(..);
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
        return 1;
    }

    public final InAppMessagingState getCurrentState() {
        store.getState();
        return rg6.getState(..);
    }

    public final GistListener getListener() {
        return listener;
    }

    public int hashCode() {
        if (if-nez(listener)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public final Function0 subscribe(Function1 p0) {
        p0.getClass();
        store.a();
        new p02(5);
        e = p0;
        i = this;
        VarHandle.storeStoreFence();
        rg6.a(..).invoke(new p02(..));
        return Function1.invoke(..);
    }

    public final Job subscribeToAttribute(Function1 p0, Function2 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new InAppMessagingManager$subscribeToAttribute$2(this, p0, p1, p2, 0);
        BuildersKt.d(scope, 0, 0, new InAppMessagingManager$subscribeToAttribute$2(..), 3);
        return BuildersKt.d(..);
    }

    public final Job subscribeToState(Function2 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new InAppMessagingManager$subscribeToState$2(this, p0, p1, 0);
        BuildersKt.d(scope, 0, 0, new InAppMessagingManager$subscribeToState$2(..), 3);
        return BuildersKt.d(..);
    }

    public String toString() {
        new StringBuilder("InAppMessagingManager(listener=");
        new StringBuilder(..).append(listener);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingMiddlewaresKt
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingMiddlewaresKt {
    public static Object a(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.processInboxMessages$lambda$20(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.processInboxMessages$lambda$20(..);
    }

    public static Object b(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.routeChangeMiddleware$lambda$6(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.routeChangeMiddleware$lambda$6(..);
    }

    public static Object c(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.displayModalMessageMiddleware$lambda$3(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.displayModalMessageMiddleware$lambda$3(..);
    }

    public static Object d(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.loggerMiddleware$lambda$0(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.loggerMiddleware$lambda$0(..);
    }

    public static final Function1 displayModalMessageMiddleware() {
        new eo0(23);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object displayModalMessageMiddleware$lambda$3(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        SDKComponent.INSTANCE.getLogger();
        if (if-eqz(v1)) goto L_1b;
        InAppMessagingMiddlewaresKt.handleModalMessageDisplay(SDKComponent.getLogger(..), p0, p2, p1);
        return Unit.a;
      L_1b:
        p1.invoke(p2);
        return Function1.invoke(..);
    }

    public static Object e(GistListener p0, rg6 p1, Function1 p2, Object p3) {
        InAppMessagingMiddlewaresKt.gistListenerMiddleware$lambda$22(p0, p1, p2, p3);
        return InAppMessagingMiddlewaresKt.gistListenerMiddleware$lambda$22(..);
    }

    public static final Function1 errorLoggerMiddleware() {
        new eo0(24);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object errorLoggerMiddleware$lambda$1(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        SDKComponent.INSTANCE.getLogger();
        if (if-eqz(SDKComponent.INSTANCE)) goto L_27;
        p2.getMessage();
        db0.i("Error: ", InAppMessagingAction$ReportError.getMessage(..));
        Logger$DefaultImpls.error$default(SDKComponent.getLogger(..), db0.i(..), 0, 0, 6, 0);
      L_27:
        p1.invoke(p2);
        return Function1.invoke(..);
    }

    public static Object f(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.errorLoggerMiddleware$lambda$1(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.errorLoggerMiddleware$lambda$1(..);
    }

    public static Object g(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.gistLoggingMessageMiddleware$lambda$2(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.gistLoggingMessageMiddleware$lambda$2(..);
    }

    public static final Function1 gistListenerMiddleware(GistListener p0) {
        new uc0(6);
        e = p0;
        VarHandle.storeStoreFence();
        a.d(new uc0(..));
        return a.d(..);
    }

    private static final Object gistListenerMiddleware$lambda$22(GistListener p0, rg6 p1, Function1 p2, Object p3) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        if (if-eqz(p1)) goto L_30;
        p3.getMessages();
        List.iterator();
      L_18:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7f;
        List.iterator(..).next();
        Iterator.next(..).getEmbeddedElementId();
        if (if-eqz(Message.getEmbeddedElementId(..))) goto L_18;
        if (if-eqz(p0)) goto L_18;
        p0.embedMessage(Iterator.next(..), Message.getEmbeddedElementId(..));
      L_30:
        if (if-eqz(List.iterator(..))) goto L_41;
        if (if-eqz(p0)) goto L_7f;
        p3.getMessage();
        p0.onMessageShown(InAppMessagingAction$DisplayMessage.getMessage(..));
      L_41:
        if (if-eqz(InAppMessagingAction$DisplayMessage.getMessage(..))) goto L_52;
        if (if-eqz(p0)) goto L_7f;
        p3.getMessage();
        p0.onMessageDismissed(InAppMessagingAction$DismissMessage.getMessage(..));
      L_52:
        if (if-eqz(InAppMessagingAction$DismissMessage.getMessage(..))) goto L_63;
        if (if-eqz(p0)) goto L_7f;
        p3.getMessage();
        p0.onError(InAppMessagingAction$EngineAction$MessageLoadingFailed.getMessage(..));
      L_63:
        if (if-eqz(InAppMessagingAction$EngineAction$MessageLoadingFailed.getMessage(..))) goto L_7f;
        if (if-eqz(p0)) goto L_7f;
        p3.getMessage();
        p3.getRoute();
        p3.getAction();
        p3.getName();
        p0.onAction(InAppMessagingAction$EngineAction$Tap.getMessage(..), InAppMessagingAction$EngineAction$Tap.getRoute(..), InAppMessagingAction$EngineAction$Tap.getAction(..), InAppMessagingAction$EngineAction$Tap.getName(..));
      L_7f:
        p2.invoke(p3);
        return Function1.invoke(..);
    }

    public static final Function1 gistLoggingMessageMiddleware() {
        new eo0(26);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object gistLoggingMessageMiddleware$lambda$2(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        SDKComponent.INSTANCE.getLogger();
        if (if-eqz(v1)) goto L_1b;
        InAppMessagingMiddlewaresKt.handleMessageDismissal(SDKComponent.getLogger(..), p0, p2, p1);
        return Unit.a;
      L_1b:
        if (if-eqz(Unit.a)) goto L_27;
        InAppMessagingMiddlewaresKt.handleMessageDisplay(SDKComponent.getLogger(..), p2, p1);
        return Unit.a;
      L_27:
        p1.invoke(p2);
        return Function1.invoke(..);
    }

    public static Object h(rg6 p0, Function1 p1, Object p2) {
        InAppMessagingMiddlewaresKt.processMessages$lambda$14(p0, p1, p2);
        return InAppMessagingMiddlewaresKt.processMessages$lambda$14(..);
    }

    private static final void handleMessageDismissal(Logger p0, rg6 p1, InAppMessagingAction$DismissMessage p2, Function1 p3) {
        p2.getMessage();
        MessageKt.isMessageAnonymous(InAppMessagingAction$DismissMessage.getMessage(..));
        if (if-eqz(MessageKt.isMessageAnonymous(..))) goto L_47;
        p2.getMessage();
        Message.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_47;
        p2.getMessage();
        Message.getQueueId();
        db0.i("Anonymous message dismissed: ", Message.getQueueId(..));
        Logger$DefaultImpls.debug$default(p0, db0.i(..), 0, 2, 0);
        DIGraphMessagingInAppKt.getAnonymousMessageManager(SDKComponent.INSTANCE);
        p2.getMessage();
        Message.getQueueId();
        AnonymousMessageManager.markAnonymousAsDismissed(Message.getQueueId(..));
        Throwable.getMessage();
        db0.i("Failed to mark anonymous message as dismissed: ", Throwable.getMessage(..));
        Logger$DefaultImpls.debug$default(p0, db0.i(..), 0, 2, 0);
      L_47:
        InAppMessagingActionKt.shouldMarkMessageAsShown(p2);
        if (if-eqz(InAppMessagingActionKt.shouldMarkMessageAsShown(..))) goto L_94;
        p2.getMessage();
        p2.getShouldLog();
        p2.getViaCloseAction();
        new StringBuilder("Persistent message dismissed, logging view for message: ");
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getMessage(..));
        new StringBuilder(..).append(", shouldLog: ");
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getShouldLog(..));
        new StringBuilder(..).append(", viaCloseAction: ");
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getViaCloseAction(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(p0, StringBuilder.toString(..), 0, 2, 0);
        DIGraphMessagingInAppKt.getGistQueue(SDKComponent.INSTANCE);
        p2.getMessage();
        GistQueue.logView(InAppMessagingAction$DismissMessage.getMessage(..));
        Logger$DefaultImpls.debug$default(p0, "Fetching in-app messages after message dismissal", 0, 2, 0);
        DIGraphMessagingInAppKt.getGistSdk(SDKComponent.INSTANCE);
        GistSdk.fetchInAppMessages();
      L_94:
        p2.getMessage();
        p2.getShouldLog();
        p2.getViaCloseAction();
        new StringBuilder("Message dismissed, not logging view for message: ");
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getMessage(..));
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getMessage(..));
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getShouldLog(..));
        new StringBuilder(..).append("Fetching in-app messages after message dismissal");
        new StringBuilder(..).append(InAppMessagingAction$DismissMessage.getViaCloseAction(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(DIGraphMessagingInAppKt.getGistSdk(..), StringBuilder.toString(..), 0, 2, 0);
      L_bd:
        p3.invoke(p2);
        p1.getState();
        rg6.getState(..).getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_f1;
        DIGraphMessagingInAppKt.getInAppSseLogger(SDKComponent.INSTANCE);
        InAppSseLogger.logTryDisplayNextMessageAfterDismissal();
        p1.d();
        p1.getState();
        rg6.getState(..).getMessagesInQueue();
        CollectionsKt.n0(InAppMessagingState.getMessagesInQueue(..));
        new InAppMessagingAction$ProcessMessageQueue(CollectionsKt.n0(..));
        rg6.d(..).invoke(new InAppMessagingAction$ProcessMessageQueue(..));
      L_f1:
        return;
    }

    private static final void handleMessageDisplay(Logger p0, InAppMessagingAction$DisplayMessage p1, Function1 p2) {
        p1.getMessage();
        MessageKt.isMessageAnonymous(InAppMessagingAction$DisplayMessage.getMessage(..));
        if (if-eqz(MessageKt.isMessageAnonymous(..))) goto L_38;
        p1.getMessage();
        Message.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_38;
        p1.getMessage();
        Message.getQueueId();
        db0.i("Anonymous message displayed: ", Message.getQueueId(..));
        Logger$DefaultImpls.debug$default(p0, db0.i(..), 0, 2, 0);
        DIGraphMessagingInAppKt.getAnonymousMessageManager(SDKComponent.INSTANCE);
        p1.getMessage();
        Message.getQueueId();
        AnonymousMessageManager.markAnonymousAsSeen(Message.getQueueId(..));
      L_38:
        InAppMessagingActionKt.shouldMarkMessageAsShown(p1);
        if (if-eqz(InAppMessagingActionKt.shouldMarkMessageAsShown(..))) goto L_61;
        p1.getMessage();
        new StringBuilder("Message shown, logging view for message: ");
        new StringBuilder(..).append(InAppMessagingAction$DisplayMessage.getMessage(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(p0, StringBuilder.toString(..), 0, 2, 0);
        DIGraphMessagingInAppKt.getGistQueue(SDKComponent.INSTANCE);
        p1.getMessage();
        GistQueue.logView(InAppMessagingAction$DisplayMessage.getMessage(..));
      L_61:
        p1.getMessage();
        new StringBuilder("Persistent message shown, not logging view for message: ");
        new StringBuilder(..).append(InAppMessagingAction$DisplayMessage.getMessage(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(DIGraphMessagingInAppKt.getGistQueue(..), StringBuilder.toString(..), 0, 2, 0);
      L_76:
        p2.invoke(p1);
        return;
    }

    private static final void handleModalMessageDisplay(Logger p0, rg6 p1, InAppMessagingAction$LoadMessage p2, Function1 p3) {
        p1.getState();
        rg6.getState(..).getModalMessageState();
        if (if-nez(InAppMessagingState.getModalMessageState(..))) goto L_76;
        SDKComponent.INSTANCE.android();
        SDKComponent.android(..).getApplicationContext();
        p2.getMessage();
        p2.getPosition();
        new StringBuilder("Showing message: ");
        new StringBuilder(..).append(InAppMessagingAction$LoadMessage.getMessage(..));
        new StringBuilder(..).append(" with position: ");
        new StringBuilder(..).append(InAppMessagingAction$LoadMessage.getPosition(..));
        new StringBuilder(..).append(" and context: ");
        new StringBuilder(..).append(AndroidSDKComponent.getApplicationContext(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(p0, StringBuilder.toString(..), 0, 2, 0);
        GistModalActivity.Companion.newIntent(AndroidSDKComponent.getApplicationContext(..));
        Intent.setFlags(0x10000000);
        new a();
        p2.getMessage();
        new a(..).h(InAppMessagingAction$LoadMessage.getMessage(..));
        Intent.putExtra("GIST_MESSAGE", a.h(..));
        p2.getPosition();
        if (if-eqz(InAppMessagingAction$LoadMessage.getPosition(..))) goto L_6a;
        Object.toString();
      L_6a:
        Intent.putExtra("GIST_MODAL_POSITION", Object.toString(..));
        Context.startActivity(GistModalActivity$Companion.newIntent(..));
        p3.invoke(p2);
        return;
      L_76:
        new InAppMessagingAction$ReportError("A message is already being shown or cancelled");
        p3.invoke(new InAppMessagingAction$ReportError(..));
        return;
    }

    public static final Function1 loggerMiddleware() {
        new eo0(22);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object loggerMiddleware$lambda$0(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        SDKComponent.INSTANCE.getLogger();
        db0.h(p2, "Store: action: ");
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.h(..), 0, 2, 0);
        p0.getState();
        db0.h(rg6.getState(..), "Store: state before reducer: ");
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.h(..), 0, 2, 0);
        p1.invoke(p2);
        return Function1.invoke(..);
    }

    public static final Function1 processInboxMessages() {
        new eo0(28);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object processInboxMessages$lambda$20(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_56;
        p2.getMessages();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_51;
        p2.getMessages();
        new HashSet();
        new ArrayList();
        Iterable.iterator();
      L_2c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        new HashSet(..).add(InboxMessage.getQueueId(..));
        if (if-eqz(HashSet.add(..))) goto L_2c;
        new ArrayList(..).add(Iterator.next(..));
      L_47:
        new InAppMessagingAction$ProcessInboxMessages(new ArrayList(..));
        p1.invoke(new InAppMessagingAction$ProcessInboxMessages(..));
        return Function1.invoke(..);
      L_51:
        p1.invoke(new HashSet(..));
        return Function1.invoke(..);
      L_56:
        if (if-eqz(new ArrayList(..))) goto L_17e;
        SDKComponent.INSTANCE.getLogger();
        new HashSet(..).getMessage();
        InboxMessage.getQueueId();
        Function1.invoke(..).getState();
        rg6.getState(..).getInboxMessages();
        Iterable.iterator();
      L_7b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_94;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        Intrinsics.c(InboxMessage.getQueueId(..), InboxMessage.getQueueId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_7b;
      L_94:
      L_95:
        if (if-nez(0)) goto L_af;
        new HashSet(..).getMessage();
        InboxMessageExtensionsKt.toLogString(InAppMessagingAction$InboxAction.getMessage(..));
        db0.j("Skipping inbox message update for ", InboxMessageExtensionsKt.toLogString(..), " - message not found in state");
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.j(..), 0, 2, 0);
      L_af:
        if (if-eqz(Intrinsics.c(..))) goto L_11e;
        " - message not found in state".getOpened();
        new HashSet(..).getOpened();
        if (if-ne(InboxMessage.getOpened(..), InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..))) goto L_e6;
        InboxMessageExtensionsKt.toLogString(" - message not found in state");
        new HashSet(..).getOpened();
        new StringBuilder(db0.j(..));
        new StringBuilder(..).append(InboxMessageExtensionsKt.toLogString(..));
        new StringBuilder(..).append(" - already in desired state (opened=");
        new StringBuilder(..).append(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), StringBuilder.toString(..), 0, 2, 0);
      L_e6:
        DIGraphMessagingInAppKt.getGistQueue(SDKComponent.INSTANCE);
        new StringBuilder(..).getOpened();
        GistQueue.logOpenedStatus(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..), InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
        new StringBuilder(..).getOpened();
        if (if-eqz(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..))) goto L_175;
        InboxMessageExtensionsKt.toLogString(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
        db0.i("Inbox message opened: ", InboxMessageExtensionsKt.toLogString(..));
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.i(..), 0, 2, 0);
        InboxMessage.getDeliveryId();
        if (if-eqz(InboxMessage.getDeliveryId(..))) goto L_175;
        SDKComponent.INSTANCE.getEventBus();
        new Event$TrackInAppMetricEvent(InboxMessage.getDeliveryId(..), Metric.Opened, 0, 4, 0);
        SDKComponent.getEventBus(..).publish(new Event$TrackInAppMetricEvent(..));
      L_11e:
        if (if-eqz(SDKComponent.getEventBus(..))) goto L_139;
        InboxMessageExtensionsKt.toLogString(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
        db0.i("Deleting inbox message: ", InboxMessageExtensionsKt.toLogString(..));
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.i(..), 0, 2, 0);
        DIGraphMessagingInAppKt.getGistQueue(SDKComponent.INSTANCE);
        GistQueue.logDeleted(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
      L_139:
        if (if-eqz(DIGraphMessagingInAppKt.getGistQueue(..))) goto L_17a;
        new HashSet(..).getActionName();
        if (if-eqz(InAppMessagingAction$InboxAction$TrackClicked.getActionName(..))) goto L_14e;
        xp5.q("actionName", InAppMessagingAction$InboxAction$TrackClicked.getActionName(..));
        if (if-nez(xp5.q(..))) goto L_152;
      L_14e:
        c.c();
      L_152:
        InboxMessageExtensionsKt.toLogString(InAppMessagingAction$InboxAction$UpdateOpened.getOpened(..));
        db0.i("Inbox message clicked: ", InboxMessageExtensionsKt.toLogString(..));
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), db0.i(..), 0, 2, 0);
        InboxMessage.getDeliveryId();
        if (if-eqz(InboxMessage.getDeliveryId(..))) goto L_175;
        SDKComponent.INSTANCE.getEventBus();
        new Event$TrackInAppMetricEvent(InboxMessage.getDeliveryId(..), Metric.Clicked, c.c(..));
        SDKComponent.getEventBus(..).publish(new Event$TrackInAppMetricEvent(..));
      L_175:
        p1.invoke(new HashSet(..));
        return Function1.invoke(..);
      L_17a:
        ra0.d();
        return 0;
      L_17e:
        p1.invoke(new HashSet(..));
        return Function1.invoke(..);
    }

    public static final Function1 processMessages() {
        new eo0(27);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object processMessages$lambda$14(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_1b8;
        p2.getMessages();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_1b8;
        p2.getMessages();
        new ArrayList();
        Iterable.iterator();
      L_27:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_27;
        p0.getState();
        rg6.getState(..).getShownMessageQueueIds();
        Iterator.next(..).getQueueId();
        Set.contains(Message.getQueueId(..));
        if (if-nez(Set.contains(..))) goto L_27;
        new ArrayList(..).add(Iterator.next(..));
      L_52:
        new HashSet();
        new ArrayList();
        new ArrayList(..).iterator();
      L_60:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7b;
        ArrayList.iterator(..).next();
        Iterator.next(..).getQueueId();
        new HashSet(..).add(Message.getQueueId(..));
        if (if-eqz(HashSet.add(..))) goto L_60;
        new ArrayList(..).add(Iterator.next(..));
      L_7b:
        tz3.d.getClass();
        new im0(0);
        e = tz3.d;
        VarHandle.storeStoreFence();
        new InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1(new im0(..));
        CollectionsKt.i0(new ArrayList(..), new InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1(..));
        new ArrayList();
        CollectionsKt.i0(..).iterator();
      L_9d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b8;
        Iterable.iterator(..).next();
        Iterator.next(..).getGistProperties();
        Message.getGistProperties(..).getElementId();
        if (if-nez(GistProperties.getElementId(..))) goto L_9d;
        new ArrayList(..).add(Iterator.next(..));
      L_b8:
        new ArrayList();
        CollectionsKt.i0(..).iterator();
      L_c1:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_dc;
        Iterable.iterator(..).next();
        Iterator.next(..).getGistProperties();
        Message.getGistProperties(..).getElementId();
        if (if-eqz(GistProperties.getElementId(..))) goto L_c1;
        new ArrayList(..).add(Iterator.next(..));
      L_dc:
        p0.getState();
        rg6.getState(..).getModalMessageState();
        p0.getState();
        rg6.getState(..).getModalMessageState();
        new InAppMessagingAction$ProcessMessageQueue(CollectionsKt.i0(..));
        p1.invoke(new InAppMessagingAction$ProcessMessageQueue(..));
        new ArrayList();
        new ArrayList(..).iterator();
      L_105:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_126;
        ArrayList.iterator(..).next();
        p0.getState();
        rg6.getState(..).getCurrentRoute();
        MessageKt.matchesRoute(Iterator.next(..), InAppMessagingState.getCurrentRoute(..));
        if (if-eqz(MessageKt.matchesRoute(..))) goto L_105;
        new ArrayList(..).add(Iterator.next(..));
      L_126:
        new ArrayList();
        new ArrayList(..).iterator();
      L_12f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_15d;
        ArrayList.iterator(..).next();
        Iterator.next(..).getGistProperties();
        Message.getGistProperties(..).getElementId();
        if (if-nez(GistProperties.getElementId(..))) goto L_147;
      L_147:
        p0.getState();
        rg6.getState(..).getQueuedInlineMessagesState();
        QueuedInlineMessagesState.getMessage(GistProperties.getElementId(..));
        if (if-nez(QueuedInlineMessagesState.getMessage(..))) goto L_12f;
      L_159:
        new ArrayList(..).add(Iterator.next(..));
      L_15d:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_16f;
        p0.d();
        new InAppMessagingAction$EmbedMessages(new ArrayList(..));
        rg6.d(..).invoke(new InAppMessagingAction$EmbedMessages(..));
      L_16f:
        new ArrayList(..).iterator();
      L_173:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_192;
        ArrayList.iterator(..).next();
        p0.getState();
        rg6.getState(..).getCurrentRoute();
        MessageKt.matchesRoute(Iterator.next(..), InAppMessagingState.getCurrentRoute(..));
        if (if-eqz(MessageKt.matchesRoute(..))) goto L_173;
      L_192:
      L_193:
        if (if-eqz(0)) goto L_1aa;
        if (if-nez(InAppMessagingState.getModalMessageState(..))) goto L_1aa;
        if (if-nez(InAppMessagingState.getModalMessageState(..))) goto L_1aa;
        p0.d();
        new InAppMessagingAction$LoadMessage(0, 0, 2, 0);
        rg6.d(..).invoke(new InAppMessagingAction$LoadMessage(..));
        return Function1.invoke(..);
      L_1aa:
        SDKComponent.INSTANCE.getLogger();
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), "No message matched the criteria.", 0, 2, 0);
        return Unit.a;
      L_1b8:
        2.invoke("No message matched the criteria.");
        return Function1.invoke(..);
    }

    public static final Function1 routeChangeMiddleware() {
        new eo0(25);
        a.d(new eo0(..));
        return a.d(..);
    }

    private static final Object routeChangeMiddleware$lambda$6(rg6 p0, Function1 p1, Object p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        SDKComponent.INSTANCE.getLogger();
        if (if-eqz(SDKComponent.INSTANCE)) goto L_be;
        p1.invoke(p2);
        p0.getState();
        rg6.getState(..).getModalMessageState();
        if (if-eqz(SDKComponent.INSTANCE)) goto L_2d;
        ModalMessageState$Displayed.getMessage();
      L_2b:
      L_2d:
        if (if-eqz(SDKComponent.INSTANCE)) goto L_38;
        ModalMessageState$Loading.getMessage();
      L_38:
      L_39:
        if (if-eqz(0)) goto L_a0;
        0.getGistProperties();
        Message.getGistProperties(..).getRouteRule();
        if (if-eqz(GistProperties.getRouteRule(..))) goto L_78;
        new Regex(GistProperties.getRouteRule(..));
        p2.getRoute();
        new Regex(..).e(InAppMessagingAction$SetPageRoute.getRoute(..));
        Boolean.valueOf(Regex.e(..));
        b.a(new Regex(..));
      L_65:
        if (if-eqz(Result.e)) goto L_6a;
      L_6a:
        if (if-eqz(0)) goto L_73;
        0.booleanValue();
      L_73:
      L_74:
        if (if-eqz(1)) goto L_77;
      L_77:
      L_78:
        if (if-nez(0)) goto L_a0;
        0.getQueueId();
        p2.getRoute();
        sx2.p("Dismissing message: ", Message.getQueueId(..), " because route does not match current route: ", InAppMessagingAction$SetPageRoute.getRoute(..));
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), sx2.p(..), 0, 2, 0);
        p0.d();
        new InAppMessagingAction$DismissMessage(0, 0, 0, 4, 0);
        rg6.d(..).invoke(new InAppMessagingAction$DismissMessage(..));
      L_a0:
        p0.d();
        p0.getState();
        rg6.getState(..).getMessagesInQueue();
        CollectionsKt.n0(InAppMessagingState.getMessagesInQueue(..));
        new InAppMessagingAction$ProcessMessageQueue(CollectionsKt.n0(..));
        rg6.d(..).invoke(new InAppMessagingAction$ProcessMessageQueue(..));
        return Function1.invoke(..);
      L_be:
        rg6.d(..).invoke(new InAppMessagingAction$ProcessMessageQueue(..));
        return Function1.invoke(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingState
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingState {
    private final String anonymousId;
    private final String currentRoute;
    private final String dataCenter;
    private final GistEnvironment environment;
    private final Set inboxMessages;
    private final Set messagesInQueue;
    private final ModalMessageState modalMessageState;
    private final long pollInterval;
    private final QueuedInlineMessagesState queuedInlineMessagesState;
    private final String sessionId;
    private final Set shownMessageQueueIds;
    private final String siteId;
    private final boolean sseEnabled;
    private final String userId;

    public InAppMessagingState() {
        new InAppMessagingState(0, 0, 0, 0L, v5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public InAppMessagingState(String p0, String p1, GistEnvironment p2, long p3, String p4, String p5, String p6, String p7, ModalMessageState p8, QueuedInlineMessagesState p9, Set p10, Set p11, Set p12, boolean p13) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p12.getClass();
        new Object();
        siteId = p0;
        dataCenter = p1;
        environment = p2;
        pollInterval = p3;
        userId = p4;
        anonymousId = p5;
        currentRoute = p6;
        sessionId = p7;
        modalMessageState = p8;
        queuedInlineMessagesState = p9;
        messagesInQueue = p10;
        inboxMessages = p11;
        shownMessageQueueIds = p12;
        sseEnabled = p13;
        return;
    }

    public InAppMessagingState(String p0, String p1, GistEnvironment p2, long p3, String p4, String p5, String p6, String p7, ModalMessageState p8, QueuedInlineMessagesState p9, Set p10, Set p11, Set p12, boolean p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(v3)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(v4)) goto L_1b;
      L_1b:
      L_1d:
        if (if-eqz(v5)) goto L_25;
      L_25:
      L_27:
        if (if-eqz(v7)) goto L_2e;
      L_2e:
      L_30:
        if (if-eqz(v9)) goto L_36;
      L_36:
      L_38:
        if (if-eqz(v10)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(v11)) goto L_45;
      L_45:
      L_47:
        if (if-eqz(v11)) goto L_4e;
      L_4e:
      L_50:
        if (if-eqz(v12)) goto L_5b;
        new QueuedInlineMessagesState(0, 1, 0);
      L_5b:
      L_5d:
        if (if-eqz(0)) goto L_64;
      L_64:
      L_66:
        if (if-eqz(1)) goto L_6d;
      L_6d:
      L_6f:
        if (if-eqz(v14)) goto L_76;
      L_76:
      L_78:
        if (if-eqz(p14)) goto L_9c;
      L_7f:
      L_9c:
      L_9f:
        new InAppMessagingState(p0, p1, p2, p3, p4, p4, p5, p6, p7, p8, p9, p10, p11, p12, p12);
        return;
    }

    public static InAppMessagingState copy$default(InAppMessagingState p0, String p1, String p2, GistEnvironment p3, long p4, String p5, String p6, String p7, String p8, ModalMessageState p9, QueuedInlineMessagesState p10, Set p11, Set p12, Set p13, boolean p14, int p15, Object p16) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v7)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v10)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v11)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v12)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v13)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v14)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v15)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(p15)) goto L_9e;
      L_81:
      L_9e:
      L_a1:
        p0.copy(p1, p2, p3, p4, p5, p5, p6, p7, p8, p9, p10, p11, p12, p13, p13);
        return InAppMessagingState.copy(..);
    }

    public final String component1() {
        return siteId;
    }

    public final QueuedInlineMessagesState component10() {
        return queuedInlineMessagesState;
    }

    public final Set component11() {
        return messagesInQueue;
    }

    public final Set component12() {
        return inboxMessages;
    }

    public final Set component13() {
        return shownMessageQueueIds;
    }

    public final boolean component14() {
        return sseEnabled;
    }

    public final String component2() {
        return dataCenter;
    }

    public final GistEnvironment component3() {
        return environment;
    }

    public final long component4() {
        return pollInterval;
    }

    public final String component5() {
        return userId;
    }

    public final String component6() {
        return anonymousId;
    }

    public final String component7() {
        return currentRoute;
    }

    public final String component8() {
        return sessionId;
    }

    public final ModalMessageState component9() {
        return modalMessageState;
    }

    public final InAppMessagingState copy(String p0, String p1, GistEnvironment p2, long p3, String p4, String p5, String p6, String p7, ModalMessageState p8, QueuedInlineMessagesState p9, Set p10, Set p11, Set p12, boolean p13) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p12.getClass();
        new InAppMessagingState(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return new InAppMessagingState(..);
    }

    public final Map diff(InAppMessagingState p0) {
        p0.getClass();
        new MapBuilder();
        Intrinsics.c(siteId, siteId);
        if (if-nez(Intrinsics.c(..))) goto L_20;
        new Pair(siteId, siteId);
        new MapBuilder(..).put("siteId", new Pair(..));
      L_20:
        Intrinsics.c(dataCenter, dataCenter);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        new Pair(dataCenter, dataCenter);
        new MapBuilder(..).put("dataCenter", new Pair(..));
      L_38:
        if (if-eq(environment, environment)) goto L_48;
        new Pair(environment, environment);
        new MapBuilder(..).put("environment", new Pair(..));
      L_48:
        if (if-eqz(pollInterval)) goto L_64;
        Long.valueOf(pollInterval, environment);
        Long.valueOf(pollInterval, pollInterval);
        new Pair(Long.valueOf(..), Long.valueOf(..));
        new MapBuilder(..).put("pollInterval", new Pair(..));
      L_64:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
        new Pair(userId, userId);
        new MapBuilder(..).put("userId", new Pair(..));
      L_7c:
        Intrinsics.c(anonymousId, anonymousId);
        if (if-nez(Intrinsics.c(..))) goto L_94;
        new Pair(anonymousId, anonymousId);
        new MapBuilder(..).put("anonymousId", new Pair(..));
      L_94:
        Intrinsics.c(currentRoute, currentRoute);
        if (if-nez(Intrinsics.c(..))) goto L_ac;
        new Pair(currentRoute, currentRoute);
        new MapBuilder(..).put("currentRoute", new Pair(..));
      L_ac:
        Intrinsics.c(sessionId, sessionId);
        if (if-nez(Intrinsics.c(..))) goto L_c4;
        new Pair(sessionId, sessionId);
        new MapBuilder(..).put("sessionId", new Pair(..));
      L_c4:
        Intrinsics.c(modalMessageState, modalMessageState);
        if (if-nez(Intrinsics.c(..))) goto L_dc;
        new Pair(modalMessageState, modalMessageState);
        new MapBuilder(..).put("modalMessageState", new Pair(..));
      L_dc:
        Intrinsics.c(queuedInlineMessagesState, queuedInlineMessagesState);
        if (if-nez(Intrinsics.c(..))) goto L_f4;
        new Pair(queuedInlineMessagesState, queuedInlineMessagesState);
        new MapBuilder(..).put("embeddedMessagesState", new Pair(..));
      L_f4:
        Intrinsics.c(messagesInQueue, messagesInQueue);
        if (if-nez(Intrinsics.c(..))) goto L_10c;
        new Pair(messagesInQueue, messagesInQueue);
        new MapBuilder(..).put("messagesInQueue", new Pair(..));
      L_10c:
        Intrinsics.c(inboxMessages, inboxMessages);
        if (if-nez(Intrinsics.c(..))) goto L_124;
        new Pair(inboxMessages, inboxMessages);
        new MapBuilder(..).put("inboxMessages", new Pair(..));
      L_124:
        Intrinsics.c(shownMessageQueueIds, shownMessageQueueIds);
        if (if-nez(Intrinsics.c(..))) goto L_13c;
        new Pair(shownMessageQueueIds, shownMessageQueueIds);
        new MapBuilder(..).put("shownMessageQueueIds", new Pair(..));
      L_13c:
        if (if-eq(sseEnabled, sseEnabled)) goto L_156;
        Boolean.valueOf(sseEnabled);
        Boolean.valueOf(sseEnabled);
        new Pair(Boolean.valueOf(..), Boolean.valueOf(..));
        new MapBuilder(..).put("sseEnabled", new Pair(..));
      L_156:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(siteId, siteId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dataCenter, dataCenter);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(environment, environment)) goto L_29;
        return 0;
      L_29:
        if (if-eqz(environment)) goto L_32;
        return 0;
      L_32:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_3d;
        return 0;
      L_3d:
        Intrinsics.c(anonymousId, anonymousId);
        if (if-nez(Intrinsics.c(..))) goto L_48;
        return 0;
      L_48:
        Intrinsics.c(currentRoute, currentRoute);
        if (if-nez(Intrinsics.c(..))) goto L_53;
        return 0;
      L_53:
        Intrinsics.c(sessionId, sessionId);
        if (if-nez(Intrinsics.c(..))) goto L_5e;
        return 0;
      L_5e:
        Intrinsics.c(modalMessageState, modalMessageState);
        if (if-nez(Intrinsics.c(..))) goto L_69;
        return 0;
      L_69:
        Intrinsics.c(queuedInlineMessagesState, queuedInlineMessagesState);
        if (if-nez(Intrinsics.c(..))) goto L_74;
        return 0;
      L_74:
        Intrinsics.c(messagesInQueue, messagesInQueue);
        if (if-nez(Intrinsics.c(..))) goto L_7f;
        return 0;
      L_7f:
        Intrinsics.c(inboxMessages, inboxMessages);
        if (if-nez(Intrinsics.c(..))) goto L_8a;
        return 0;
      L_8a:
        Intrinsics.c(shownMessageQueueIds, shownMessageQueueIds);
        if (if-nez(Intrinsics.c(..))) goto L_95;
        return 0;
      L_95:
        if (if-eq(sseEnabled, sseEnabled)) goto L_9c;
        return 0;
      L_9c:
        return 1;
    }

    public final String getAnonymousId() {
        return anonymousId;
    }

    public final String getCurrentRoute() {
        return currentRoute;
    }

    public final String getDataCenter() {
        return dataCenter;
    }

    public final GistEnvironment getEnvironment() {
        return environment;
    }

    public final Set getInboxMessages() {
        return inboxMessages;
    }

    public final Set getMessagesInQueue() {
        return messagesInQueue;
    }

    public final ModalMessageState getModalMessageState() {
        return modalMessageState;
    }

    public final long getPollInterval() {
        return pollInterval;
    }

    public final QueuedInlineMessagesState getQueuedInlineMessagesState() {
        return queuedInlineMessagesState;
    }

    public final String getSessionId() {
        return sessionId;
    }

    public final boolean getShouldUseSse() {
        if (if-eqz(sseEnabled)) goto L_c;
        InAppMessagingState.isUserIdentified();
        if (if-eqz(InAppMessagingState.isUserIdentified(..))) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    public final Set getShownMessageQueueIds() {
        return shownMessageQueueIds;
    }

    public final String getSiteId() {
        return siteId;
    }

    public final boolean getSseEnabled() {
        return sseEnabled;
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        siteId.hashCode();
        xp5.f(String.hashCode(..), dataCenter, 31);
        environment.hashCode();
        sx2.b(Object.hashCode(..), 31, pollInterval, v4);
        if (if-nez(userId)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        if (if-nez(anonymousId)) goto L_30;
      L_30:
        0.hashCode();
      L_34:
        if (if-nez(currentRoute)) goto L_3b;
      L_3b:
        currentRoute.hashCode();
      L_3f:
        xp5.f(sx2.b(..), sessionId, 31);
        modalMessageState.hashCode();
        queuedInlineMessagesState.hashCode();
        messagesInQueue.hashCode();
        inboxMessages.hashCode();
        shownMessageQueueIds.hashCode();
        Boolean.hashCode(sseEnabled);
        return Boolean.hashCode(..);
    }

    public final boolean isUserIdentified() {
        if (if-eqz(userId)) goto L_e;
        userId.length();
        if (if-nez(CharSequence.length(..))) goto L_c;
      L_c:
      L_e:
      L_f:
        return 1;
    }

    public String toString() {
        new StringBuilder("InAppMessagingState(");
        new StringBuilder("siteId='");
        new StringBuilder(..).append(siteId);
        new StringBuilder(..).append("',\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("dataCenter='");
        new StringBuilder(..).append(dataCenter);
        new StringBuilder(..).append("',\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("environment=");
        new StringBuilder(..).append(environment);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("pollInterval=");
        new StringBuilder(..).append(pollInterval, "environment=");
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("userId=");
        new StringBuilder(..).append(userId);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("anonymousId=");
        new StringBuilder(..).append(anonymousId);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("currentRoute=");
        new StringBuilder(..).append(currentRoute);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("sessionId='");
        new StringBuilder(..).append(sessionId);
        new StringBuilder(..).append("',\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("modalMessageState=");
        new StringBuilder(..).append(modalMessageState);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("embeddedMessagesState=");
        new StringBuilder(..).append(queuedInlineMessagesState);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        ok0.p(messagesInQueue, 10);
        new ArrayList(ok0.p(..));
        messagesInQueue.iterator();
      L_fa:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_10e;
        Iterable.iterator(..).next();
        Iterator.next(..).getQueueId();
        new ArrayList(..).add(Message.getQueueId(..));
      L_10e:
        new StringBuilder("messagesInQueue=");
        new StringBuilder(..).append(new ArrayList(..));
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        ok0.p(inboxMessages, 10);
        new ArrayList(ok0.p(..));
        inboxMessages.iterator();
      L_133:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_147;
        Iterable.iterator(..).next();
        Iterator.next(..).getDeliveryId();
        new ArrayList(..).add(InboxMessage.getDeliveryId(..));
      L_147:
        new StringBuilder("inboxMessages=");
        new StringBuilder(..).append(new ArrayList(..));
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("shownMessageQueueIds=");
        new StringBuilder(..).append(shownMessageQueueIds);
        new StringBuilder(..).append(",\n");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("sseEnabled=");
        new StringBuilder(..).append(sseEnabled);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingStateExtensionsKt
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingStateExtensionsKt {
    public static final InAppMessagingState withMessageDismissed(InAppMessagingState p0, Message p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        p0.getShownMessageQueueIds();
        if (if-eqz(p2)) goto L_1c;
        p1.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_1c;
        p1.getQueueId();
        oj5.g(Message.getQueueId(..), InAppMessagingState.getShownMessageQueueIds(..));
      L_1c:
        p1.isEmbedded();
        if (if-eqz(Message.isEmbedded(..))) goto L_41;
        p1.getQueueId();
        if (if-eqz(Message.getQueueId(..))) goto L_40;
        p1.getQueueId();
        new InlineMessageState$Dismissed(p1);
        InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage$default(p0, Message.getQueueId(..), new InlineMessageState$Dismissed(..), oj5.g(..), 0, 8, 0);
        return InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage$default(..);
      L_40:
        return p0;
      L_41:
        new ModalMessageState$Dismissed(InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage$default(..));
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, 8, 0, 0, 0, 0, new ModalMessageState$Dismissed(..), 0, 0, 0, oj5.g(..), 0);
        return InAppMessagingState.copy$default(..);
    }

    public static final InAppMessagingState withUpdatedEmbeddedMessage(InAppMessagingState p0, String p1, InlineMessageState p2, Set p3, Set p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p0.getQueuedInlineMessagesState();
        QueuedInlineMessagesState.updateMessageState(p1, p2);
        InAppMessagingState.copy$default(p0, 0, 0, 0, 0L, v6, 0, 0, 0, 0, 0, QueuedInlineMessagesState.updateMessageState(..), p4, 0, p3, 0);
        return InAppMessagingState.copy$default(..);
    }

    public static InAppMessagingState withUpdatedEmbeddedMessage$default(InAppMessagingState p0, String p1, InlineMessageState p2, Set p3, Set p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_8;
        p0.getShownMessageQueueIds();
      L_8:
        if (if-eqz(p5)) goto L_10;
        p0.getMessagesInQueue();
      L_10:
        InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage(p0, p1, p2, InAppMessagingState.getShownMessageQueueIds(..), InAppMessagingState.getMessagesInQueue(..));
        return InAppMessagingStateExtensionsKt.withUpdatedEmbeddedMessage(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InlineMessageState
// ============================================================
package io.customer.messaginginapp.state;

public abstract class InlineMessageState {
    private InlineMessageState() {
        new Object();
        return;
    }

    public InlineMessageState(DefaultConstructorMarker p0) {
        new InlineMessageState();
        return;
    }

    public abstract Message getMessage() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.ModalMessageState
// ============================================================
package io.customer.messaginginapp.state;

public abstract class ModalMessageState {
    private ModalMessageState() {
        new Object();
        return;
    }

    public ModalMessageState(DefaultConstructorMarker p0) {
        new ModalMessageState();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.QueuedInlineMessagesState
// ============================================================
package io.customer.messaginginapp.state;

public final class QueuedInlineMessagesState {
    private final Map messagesByElementId;

    public QueuedInlineMessagesState() {
        new QueuedInlineMessagesState(0, 1, 0);
        return;
    }

    public QueuedInlineMessagesState(Map p0) {
        p0.getClass();
        new Object();
        messagesByElementId = p0;
        return;
    }

    public QueuedInlineMessagesState(Map p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_8;
        c.c();
      L_8:
        new QueuedInlineMessagesState(c.c(..));
        return;
    }

    public static QueuedInlineMessagesState copy$default(QueuedInlineMessagesState p0, Map p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(messagesByElementId);
        return QueuedInlineMessagesState.copy(..);
    }

    public final QueuedInlineMessagesState addMessage(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InlineMessageState$ReadyToEmbed(p0, p1);
        messagesByElementId.size();
        new MapBuilder(Map.size(..));
        new MapBuilder(..).putAll(messagesByElementId);
        new MapBuilder(..).put(p1, new InlineMessageState$ReadyToEmbed(..));
        new MapBuilder(..).b();
        QueuedInlineMessagesState.copy(MapBuilder.b(..));
        return QueuedInlineMessagesState.copy(..);
    }

    public final List allMessages() {
        messagesByElementId.values();
        CollectionsKt.n0(Map.values(..));
        return CollectionsKt.n0(..);
    }

    public final Map component1$messaginginapp_release() {
        return messagesByElementId;
    }

    public final QueuedInlineMessagesState copy(Map p0) {
        p0.getClass();
        new QueuedInlineMessagesState(p0);
        return new QueuedInlineMessagesState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(messagesByElementId, messagesByElementId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final InlineMessageState getMessage(String p0) {
        p0.getClass();
        messagesByElementId.get(p0);
        return Map.get(..);
    }

    public final Map getMessagesByElementId$messaginginapp_release() {
        return messagesByElementId;
    }

    public int hashCode() {
        messagesByElementId.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("EmbeddedMessagesState(");
        messagesByElementId.size();
        new StringBuilder("messages=");
        new StringBuilder(..).append(Map.size(..));
        new StringBuilder(..).append(", ");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        messagesByElementId.keySet();
        new StringBuilder("ids=");
        new StringBuilder(..).append(Map.keySet(..));
        new StringBuilder(..).append(", ");
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        messagesByElementId.values();
        new StringBuilder("states=");
        new StringBuilder(..).append(Map.values(..));
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final QueuedInlineMessagesState updateMessageState(String p0, InlineMessageState p1) {
        p0.getClass();
        p1.getClass();
        messagesByElementId.entrySet();
        Map.entrySet(..).iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getMessage();
        InlineMessageState.getMessage(..).getQueueId();
        Intrinsics.c(Message.getQueueId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_12;
      L_34:
      L_35:
        if (if-nez(0)) goto L_3a;
        return this;
      L_3a:
        messagesByElementId.size();
        new MapBuilder(Map.size(..));
        new MapBuilder(..).putAll(messagesByElementId);
        0.getKey();
        new MapBuilder(..).put(Map$Entry.getKey(..), p1);
        new MapBuilder(..).b();
        QueuedInlineMessagesState.copy(MapBuilder.b(..));
        return QueuedInlineMessagesState.copy(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$ClearMessageQueue
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$ClearMessageQueue extends InAppMessagingAction {
    private final boolean isContentEmpty;

    public InAppMessagingAction$ClearMessageQueue(boolean p0) {
        new InAppMessagingAction(0);
        isContentEmpty = p0;
        return;
    }

    public static InAppMessagingAction$ClearMessageQueue copy$default(InAppMessagingAction$ClearMessageQueue p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(isContentEmpty);
        return InAppMessagingAction$ClearMessageQueue.copy(..);
    }

    public final boolean component1() {
        return isContentEmpty;
    }

    public final InAppMessagingAction$ClearMessageQueue copy(boolean p0) {
        new InAppMessagingAction$ClearMessageQueue(p0);
        return new InAppMessagingAction$ClearMessageQueue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(isContentEmpty, isContentEmpty)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public int hashCode() {
        Boolean.hashCode(isContentEmpty);
        return Boolean.hashCode(..);
    }

    public final boolean isContentEmpty() {
        return isContentEmpty;
    }

    public String toString() {
        sx2.q("ClearMessageQueue(isContentEmpty=", ")", isContentEmpty);
        return sx2.q(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$DismissMessage
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$DismissMessage extends InAppMessagingAction {
    private final Message message;
    private final boolean shouldLog;
    private final boolean viaCloseAction;

    public InAppMessagingAction$DismissMessage(Message p0, boolean p1, boolean p2) {
        p0.getClass();
        new InAppMessagingAction(0);
        message = p0;
        shouldLog = p1;
        viaCloseAction = p2;
        return;
    }

    public InAppMessagingAction$DismissMessage(Message p0, boolean p1, boolean p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new InAppMessagingAction$DismissMessage(p0, 1, 1);
        return;
    }

    public static InAppMessagingAction$DismissMessage copy$default(InAppMessagingAction$DismissMessage p0, Message p1, boolean p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(message, shouldLog, viaCloseAction);
        return InAppMessagingAction$DismissMessage.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final boolean component2() {
        return shouldLog;
    }

    public final boolean component3() {
        return viaCloseAction;
    }

    public final InAppMessagingAction$DismissMessage copy(Message p0, boolean p1, boolean p2) {
        p0.getClass();
        new InAppMessagingAction$DismissMessage(p0, p1, p2);
        return new InAppMessagingAction$DismissMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(shouldLog, shouldLog)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(viaCloseAction, viaCloseAction)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public final boolean getShouldLog() {
        return shouldLog;
    }

    public final boolean getViaCloseAction() {
        return viaCloseAction;
    }

    public int hashCode() {
        message.hashCode();
        xp5.e(Message.hashCode(..), 31, shouldLog);
        Boolean.hashCode(viaCloseAction);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DismissMessage(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", shouldLog=");
        new StringBuilder(..).append(shouldLog);
        new StringBuilder(..).append(", viaCloseAction=");
        g.k(new StringBuilder(..), viaCloseAction, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$DisplayMessage
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$DisplayMessage extends InAppMessagingAction {
    private final Message message;

    public InAppMessagingAction$DisplayMessage(Message p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        message = p0;
        return;
    }

    public static InAppMessagingAction$DisplayMessage copy$default(InAppMessagingAction$DisplayMessage p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return InAppMessagingAction$DisplayMessage.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final InAppMessagingAction$DisplayMessage copy(Message p0) {
        p0.getClass();
        new InAppMessagingAction$DisplayMessage(p0);
        return new InAppMessagingAction$DisplayMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DisplayMessage(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$EmbedMessages
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$EmbedMessages extends InAppMessagingAction {
    private final List messages;

    public InAppMessagingAction$EmbedMessages(List p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        messages = p0;
        return;
    }

    public static InAppMessagingAction$EmbedMessages copy$default(InAppMessagingAction$EmbedMessages p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(messages);
        return InAppMessagingAction$EmbedMessages.copy(..);
    }

    public final List component1() {
        return messages;
    }

    public final InAppMessagingAction$EmbedMessages copy(List p0) {
        p0.getClass();
        new InAppMessagingAction$EmbedMessages(p0);
        return new InAppMessagingAction$EmbedMessages(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(messages, messages);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getMessages() {
        return messages;
    }

    public int hashCode() {
        messages.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        xp5.m("EmbedMessages(messages=", ")", messages);
        return xp5.m(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$EngineAction
// ============================================================
package io.customer.messaginginapp.state;

public abstract class InAppMessagingAction$EngineAction {
    private InAppMessagingAction$EngineAction() {
        new Object();
        return;
    }

    public InAppMessagingAction$EngineAction(DefaultConstructorMarker p0) {
        new InAppMessagingAction$EngineAction();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$EngineAction$MessageLoadingFailed
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$EngineAction$MessageLoadingFailed extends InAppMessagingAction {
    private final Message message;

    public InAppMessagingAction$EngineAction$MessageLoadingFailed(Message p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        message = p0;
        return;
    }

    public static InAppMessagingAction$EngineAction$MessageLoadingFailed copy$default(InAppMessagingAction$EngineAction$MessageLoadingFailed p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return InAppMessagingAction$EngineAction$MessageLoadingFailed.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final InAppMessagingAction$EngineAction$MessageLoadingFailed copy(Message p0) {
        p0.getClass();
        new InAppMessagingAction$EngineAction$MessageLoadingFailed(p0);
        return new InAppMessagingAction$EngineAction$MessageLoadingFailed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        new StringBuilder("MessageLoadingFailed(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$EngineAction$Tap
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$EngineAction$Tap extends InAppMessagingAction {
    private final String action;
    private final Message message;
    private final String name;
    private final String route;

    public InAppMessagingAction$EngineAction$Tap(Message p0, String p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new InAppMessagingAction(0);
        message = p0;
        route = p1;
        name = p2;
        action = p3;
        return;
    }

    public static InAppMessagingAction$EngineAction$Tap copy$default(InAppMessagingAction$EngineAction$Tap p0, Message p1, String p2, String p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(message, route, name, action);
        return InAppMessagingAction$EngineAction$Tap.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final String component2() {
        return route;
    }

    public final String component3() {
        return name;
    }

    public final String component4() {
        return action;
    }

    public final InAppMessagingAction$EngineAction$Tap copy(Message p0, String p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new InAppMessagingAction$EngineAction$Tap(p0, p1, p2, p3);
        return new InAppMessagingAction$EngineAction$Tap(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(route, route);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(action, action);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final String getAction() {
        return action;
    }

    public final Message getMessage() {
        return message;
    }

    public final String getName() {
        return name;
    }

    public final String getRoute() {
        return route;
    }

    public int hashCode() {
        message.hashCode();
        xp5.f(Message.hashCode(..), route, 31);
        xp5.f(xp5.f(..), name, 31);
        action.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Tap(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", route=");
        new StringBuilder(..).append(route);
        new StringBuilder(..).append(", name=");
        db0.p(new StringBuilder(..), name, ", action=", action, ")");
        return db0.p(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$InboxAction
// ============================================================
package io.customer.messaginginapp.state;

public abstract class InAppMessagingAction$InboxAction extends InAppMessagingAction {
    private final InboxMessage message;

    private InAppMessagingAction$InboxAction(InboxMessage p0) {
        new InAppMessagingAction(0);
        message = p0;
        return;
    }

    public InAppMessagingAction$InboxAction(InboxMessage p0, DefaultConstructorMarker p1) {
        new InAppMessagingAction$InboxAction(p0);
        return;
    }

    public InboxMessage getMessage() {
        return message;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$InboxAction$DeleteMessage
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$InboxAction$DeleteMessage extends InAppMessagingAction$InboxAction {
    private final InboxMessage message;

    public InAppMessagingAction$InboxAction$DeleteMessage(InboxMessage p0) {
        p0.getClass();
        new InAppMessagingAction$InboxAction(p0, 0);
        message = p0;
        return;
    }

    public static InAppMessagingAction$InboxAction$DeleteMessage copy$default(InAppMessagingAction$InboxAction$DeleteMessage p0, InboxMessage p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return InAppMessagingAction$InboxAction$DeleteMessage.copy(..);
    }

    public final InboxMessage component1() {
        return message;
    }

    public final InAppMessagingAction$InboxAction$DeleteMessage copy(InboxMessage p0) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$DeleteMessage(p0);
        return new InAppMessagingAction$InboxAction$DeleteMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public InboxMessage getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return InboxMessage.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DeleteMessage(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$InboxAction$TrackClicked
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$InboxAction$TrackClicked extends InAppMessagingAction$InboxAction {
    private final String actionName;
    private final InboxMessage message;

    public InAppMessagingAction$InboxAction$TrackClicked(InboxMessage p0, String p1) {
        p0.getClass();
        new InAppMessagingAction$InboxAction(p0, 0);
        message = p0;
        actionName = p1;
        return;
    }

    public static InAppMessagingAction$InboxAction$TrackClicked copy$default(InAppMessagingAction$InboxAction$TrackClicked p0, InboxMessage p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, actionName);
        return InAppMessagingAction$InboxAction$TrackClicked.copy(..);
    }

    public final InboxMessage component1() {
        return message;
    }

    public final String component2() {
        return actionName;
    }

    public final InAppMessagingAction$InboxAction$TrackClicked copy(InboxMessage p0, String p1) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$TrackClicked(p0, p1);
        return new InAppMessagingAction$InboxAction$TrackClicked(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(actionName, actionName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getActionName() {
        return actionName;
    }

    public InboxMessage getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        if (if-nez(actionName)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return InboxMessage.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TrackClicked(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", actionName=");
        new StringBuilder(..).append(actionName);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$InboxAction$UpdateOpened
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$InboxAction$UpdateOpened extends InAppMessagingAction$InboxAction {
    private final InboxMessage message;
    private final boolean opened;

    public InAppMessagingAction$InboxAction$UpdateOpened(InboxMessage p0, boolean p1) {
        p0.getClass();
        new InAppMessagingAction$InboxAction(p0, 0);
        message = p0;
        opened = p1;
        return;
    }

    public static InAppMessagingAction$InboxAction$UpdateOpened copy$default(InAppMessagingAction$InboxAction$UpdateOpened p0, InboxMessage p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, opened);
        return InAppMessagingAction$InboxAction$UpdateOpened.copy(..);
    }

    public final InboxMessage component1() {
        return message;
    }

    public final boolean component2() {
        return opened;
    }

    public final InAppMessagingAction$InboxAction$UpdateOpened copy(InboxMessage p0, boolean p1) {
        p0.getClass();
        new InAppMessagingAction$InboxAction$UpdateOpened(p0, p1);
        return new InAppMessagingAction$InboxAction$UpdateOpened(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(opened, opened)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public InboxMessage getMessage() {
        return message;
    }

    public final boolean getOpened() {
        return opened;
    }

    public int hashCode() {
        message.hashCode();
        Boolean.hashCode(opened);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("UpdateOpened(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", opened=");
        new StringBuilder(..).append(opened);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$Initialize
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$Initialize extends InAppMessagingAction {
    private final String dataCenter;
    private final GistEnvironment environment;
    private final String siteId;

    public InAppMessagingAction$Initialize(String p0, String p1, GistEnvironment p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new InAppMessagingAction(0);
        siteId = p0;
        dataCenter = p1;
        environment = p2;
        return;
    }

    public static InAppMessagingAction$Initialize copy$default(InAppMessagingAction$Initialize p0, String p1, String p2, GistEnvironment p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(siteId, dataCenter, environment);
        return InAppMessagingAction$Initialize.copy(..);
    }

    public final String component1() {
        return siteId;
    }

    public final String component2() {
        return dataCenter;
    }

    public final GistEnvironment component3() {
        return environment;
    }

    public final InAppMessagingAction$Initialize copy(String p0, String p1, GistEnvironment p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new InAppMessagingAction$Initialize(p0, p1, p2);
        return new InAppMessagingAction$Initialize(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(siteId, siteId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dataCenter, dataCenter);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(environment, environment)) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getDataCenter() {
        return dataCenter;
    }

    public final GistEnvironment getEnvironment() {
        return environment;
    }

    public final String getSiteId() {
        return siteId;
    }

    public int hashCode() {
        siteId.hashCode();
        xp5.f(String.hashCode(..), dataCenter, 31);
        environment.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        g.m("Initialize(siteId=", siteId, ", dataCenter=", dataCenter, ", environment=");
        g.m(..).append(environment);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$LoadMessage
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$LoadMessage extends InAppMessagingAction {
    private final Message message;
    private final MessagePosition position;

    public InAppMessagingAction$LoadMessage(Message p0, MessagePosition p1) {
        p0.getClass();
        new InAppMessagingAction(0);
        message = p0;
        position = p1;
        return;
    }

    public InAppMessagingAction$LoadMessage(Message p0, MessagePosition p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new InAppMessagingAction$LoadMessage(p0, 0);
        return;
    }

    public static InAppMessagingAction$LoadMessage copy$default(InAppMessagingAction$LoadMessage p0, Message p1, MessagePosition p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, position);
        return InAppMessagingAction$LoadMessage.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final MessagePosition component2() {
        return position;
    }

    public final InAppMessagingAction$LoadMessage copy(Message p0, MessagePosition p1) {
        p0.getClass();
        new InAppMessagingAction$LoadMessage(p0, p1);
        return new InAppMessagingAction$LoadMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(position, position)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public final MessagePosition getPosition() {
        return position;
    }

    public int hashCode() {
        message.hashCode();
        if (if-nez(position)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Message.hashCode(..);
    }

    public String toString() {
        new StringBuilder("LoadMessage(message=");
        new StringBuilder(..).append(message);
        new StringBuilder(..).append(", position=");
        new StringBuilder(..).append(position);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$ProcessInboxMessages
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$ProcessInboxMessages extends InAppMessagingAction {
    private final List messages;

    public InAppMessagingAction$ProcessInboxMessages(List p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        messages = p0;
        return;
    }

    public static InAppMessagingAction$ProcessInboxMessages copy$default(InAppMessagingAction$ProcessInboxMessages p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(messages);
        return InAppMessagingAction$ProcessInboxMessages.copy(..);
    }

    public final List component1() {
        return messages;
    }

    public final InAppMessagingAction$ProcessInboxMessages copy(List p0) {
        p0.getClass();
        new InAppMessagingAction$ProcessInboxMessages(p0);
        return new InAppMessagingAction$ProcessInboxMessages(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(messages, messages);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getMessages() {
        return messages;
    }

    public int hashCode() {
        messages.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        xp5.m("ProcessInboxMessages(messages=", ")", messages);
        return xp5.m(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$ProcessMessageQueue
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$ProcessMessageQueue extends InAppMessagingAction {
    private final List messages;

    public InAppMessagingAction$ProcessMessageQueue(List p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        messages = p0;
        return;
    }

    public static InAppMessagingAction$ProcessMessageQueue copy$default(InAppMessagingAction$ProcessMessageQueue p0, List p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(messages);
        return InAppMessagingAction$ProcessMessageQueue.copy(..);
    }

    public final List component1() {
        return messages;
    }

    public final InAppMessagingAction$ProcessMessageQueue copy(List p0) {
        p0.getClass();
        new InAppMessagingAction$ProcessMessageQueue(p0);
        return new InAppMessagingAction$ProcessMessageQueue(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(messages, messages);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getMessages() {
        return messages;
    }

    public int hashCode() {
        messages.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        xp5.m("ProcessMessageQueue(messages=", ")", messages);
        return xp5.m(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$ReportError
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$ReportError extends InAppMessagingAction {
    private final String message;

    public InAppMessagingAction$ReportError(String p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        message = p0;
        return;
    }

    public static InAppMessagingAction$ReportError copy$default(InAppMessagingAction$ReportError p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return InAppMessagingAction$ReportError.copy(..);
    }

    public final String component1() {
        return message;
    }

    public final InAppMessagingAction$ReportError copy(String p0) {
        p0.getClass();
        new InAppMessagingAction$ReportError(p0);
        return new InAppMessagingAction$ReportError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("ReportError(message=", message, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$Reset
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$Reset extends InAppMessagingAction {
    public static final InAppMessagingAction$Reset INSTANCE;

    static <clinit>() {
        new InAppMessagingAction$Reset();
        INSTANCE = new InAppMessagingAction$Reset(..);
        return;
    }

    private InAppMessagingAction$Reset() {
        new InAppMessagingAction(0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$SetAnonymousIdentifier
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$SetAnonymousIdentifier extends InAppMessagingAction {
    private final String anonymousId;

    public InAppMessagingAction$SetAnonymousIdentifier(String p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        anonymousId = p0;
        return;
    }

    public static InAppMessagingAction$SetAnonymousIdentifier copy$default(InAppMessagingAction$SetAnonymousIdentifier p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(anonymousId);
        return InAppMessagingAction$SetAnonymousIdentifier.copy(..);
    }

    public final String component1() {
        return anonymousId;
    }

    public final InAppMessagingAction$SetAnonymousIdentifier copy(String p0) {
        p0.getClass();
        new InAppMessagingAction$SetAnonymousIdentifier(p0);
        return new InAppMessagingAction$SetAnonymousIdentifier(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(anonymousId, anonymousId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getAnonymousId() {
        return anonymousId;
    }

    public int hashCode() {
        anonymousId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("SetAnonymousIdentifier(anonymousId=", anonymousId, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$SetPageRoute
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$SetPageRoute extends InAppMessagingAction {
    private final String route;

    public InAppMessagingAction$SetPageRoute(String p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        route = p0;
        return;
    }

    public static InAppMessagingAction$SetPageRoute copy$default(InAppMessagingAction$SetPageRoute p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(route);
        return InAppMessagingAction$SetPageRoute.copy(..);
    }

    public final String component1() {
        return route;
    }

    public final InAppMessagingAction$SetPageRoute copy(String p0) {
        p0.getClass();
        new InAppMessagingAction$SetPageRoute(p0);
        return new InAppMessagingAction$SetPageRoute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(route, route);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getRoute() {
        return route;
    }

    public int hashCode() {
        route.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("SetPageRoute(route=", route, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$SetPollingInterval
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$SetPollingInterval extends InAppMessagingAction {
    private final long interval;

    public InAppMessagingAction$SetPollingInterval(long p0) {
        new InAppMessagingAction(0);
        interval = p0;
        return;
    }

    public static InAppMessagingAction$SetPollingInterval copy$default(InAppMessagingAction$SetPollingInterval p0, long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(interval, v2);
        return InAppMessagingAction$SetPollingInterval.copy(..);
    }

    public final long component1() {
        return interval;
    }

    public final InAppMessagingAction$SetPollingInterval copy(long p0) {
        new InAppMessagingAction$SetPollingInterval(p0, v2);
        return new InAppMessagingAction$SetPollingInterval(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(interval)) goto L_15;
        return 0;
      L_15:
        return 1;
    }

    public final long getInterval() {
        return interval;
    }

    public int hashCode() {
        Long.hashCode(interval, v1);
        return Long.hashCode(..);
    }

    public String toString() {
        sx2.k(interval, v1, "SetPollingInterval(interval=", ")");
        return sx2.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$SetSseEnabled
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$SetSseEnabled extends InAppMessagingAction {
    private final boolean enabled;

    public InAppMessagingAction$SetSseEnabled(boolean p0) {
        new InAppMessagingAction(0);
        enabled = p0;
        return;
    }

    public static InAppMessagingAction$SetSseEnabled copy$default(InAppMessagingAction$SetSseEnabled p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(enabled);
        return InAppMessagingAction$SetSseEnabled.copy(..);
    }

    public final boolean component1() {
        return enabled;
    }

    public final InAppMessagingAction$SetSseEnabled copy(boolean p0) {
        new InAppMessagingAction$SetSseEnabled(p0);
        return new InAppMessagingAction$SetSseEnabled(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(enabled, enabled)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public int hashCode() {
        Boolean.hashCode(enabled);
        return Boolean.hashCode(..);
    }

    public String toString() {
        sx2.q("SetSseEnabled(enabled=", ")", enabled);
        return sx2.q(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingAction$SetUserIdentifier
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingAction$SetUserIdentifier extends InAppMessagingAction {
    private final String user;

    public InAppMessagingAction$SetUserIdentifier(String p0) {
        p0.getClass();
        new InAppMessagingAction(0);
        user = p0;
        return;
    }

    public static InAppMessagingAction$SetUserIdentifier copy$default(InAppMessagingAction$SetUserIdentifier p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(user);
        return InAppMessagingAction$SetUserIdentifier.copy(..);
    }

    public final String component1() {
        return user;
    }

    public final InAppMessagingAction$SetUserIdentifier copy(String p0) {
        p0.getClass();
        new InAppMessagingAction$SetUserIdentifier(p0);
        return new InAppMessagingAction$SetUserIdentifier(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(user, user);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getUser() {
        return user;
    }

    public int hashCode() {
        user.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.j("SetUserIdentifier(user=", user, ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToAttribute$2
// ============================================================
package io.customer.messaginginapp.state;

final class InAppMessagingManager$subscribeToAttribute$2 extends SuspendLambda {
    final Function2 $areEquivalent;
    final Function1 $listener;
    final Function1 $selector;
    int label;
    final InAppMessagingManager this$0;

    public InAppMessagingManager$subscribeToAttribute$2(InAppMessagingManager p0, Function1 p1, Function2 p2, Function1 p3, nv0 p4) {
        this$0 = p0;
        $selector = p1;
        $areEquivalent = p2;
        $listener = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InAppMessagingManager$subscribeToAttribute$2(this$0, $selector, $areEquivalent, $listener, p1);
        return new InAppMessagingManager$subscribeToAttribute$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        InAppMessagingManager$subscribeToAttribute$2.invoke(p0, p1);
        return InAppMessagingManager$subscribeToAttribute$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InAppMessagingManager$subscribeToAttribute$2.create(p0, p1);
        InAppMessagingManager$subscribeToAttribute$2.invokeSuspend(Unit.a);
        return InAppMessagingManager$subscribeToAttribute$2.invokeSuspend(..);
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
        InAppMessagingManager.access$getStoreStateFlow$p(this$0);
        new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1(InAppMessagingManager.access$getStoreStateFlow$p(..), $selector);
        FlowKt.l(new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1(..), $areEquivalent);
        new InAppMessagingManager$subscribeToAttribute$2$2($listener);
        label = 1;
        FlowKt.l(..).collect(new InAppMessagingManager$subscribeToAttribute$2$2(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToAttribute$2$2
// ============================================================
package io.customer.messaginginapp.state;

final class InAppMessagingManager$subscribeToAttribute$2$2 {
    final Function1 $listener;

    public InAppMessagingManager$subscribeToAttribute$2$2(Function1 p0) {
        $listener = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        $listener.invoke(p0);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1 {
    final Function1 $callee$inlined;
    final Flow $this_unsafeTransform$inlined;

    public InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1(Flow p0, Function1 p1) {
        $this_unsafeTransform$inlined = p0;
        $callee$inlined = p1;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2(p0, $callee$inlined);
        $this_unsafeTransform$inlined.collect(new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2(..), p1);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_12;
        return Flow.collect(..);
      L_12:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2 {
    final Function1 $callee$inlined;
    final FlowCollector $this_unsafeFlow;

    public InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2(FlowCollector p0, Function1 p1) {
        $this_unsafeFlow = p0;
        $callee$inlined = p1;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        $callee$inlined.invoke(p0);
        label = 1;
        $this_unsafeFlow.emit(Function1.invoke(..), new InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_44;
        return CoroutineSingletons.d;
      L_44:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2 this$0;

    public InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2$1(InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return InAppMessagingManager$subscribeToAttribute$2$invokeSuspend$$inlined$map$1$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToState$2
// ============================================================
package io.customer.messaginginapp.state;

final class InAppMessagingManager$subscribeToState$2 extends SuspendLambda {
    final Function2 $areEquivalent;
    final Function1 $listener;
    int label;
    final InAppMessagingManager this$0;

    public InAppMessagingManager$subscribeToState$2(InAppMessagingManager p0, Function2 p1, Function1 p2, nv0 p3) {
        this$0 = p0;
        $areEquivalent = p1;
        $listener = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new InAppMessagingManager$subscribeToState$2(this$0, $areEquivalent, $listener, p1);
        return new InAppMessagingManager$subscribeToState$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        InAppMessagingManager$subscribeToState$2.invoke(p0, p1);
        return InAppMessagingManager$subscribeToState$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        InAppMessagingManager$subscribeToState$2.create(p0, p1);
        InAppMessagingManager$subscribeToState$2.invokeSuspend(Unit.a);
        return InAppMessagingManager$subscribeToState$2.invokeSuspend(..);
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
        InAppMessagingManager.access$getStoreStateFlow$p(this$0);
        FlowKt.l(InAppMessagingManager.access$getStoreStateFlow$p(..), $areEquivalent);
        new InAppMessagingManager$subscribeToState$2$1($listener);
        label = 1;
        FlowKt.l(..).collect(new InAppMessagingManager$subscribeToState$2$1(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_33;
        return CoroutineSingletons.d;
      L_33:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingManager$subscribeToState$2$1
// ============================================================
package io.customer.messaginginapp.state;

final class InAppMessagingManager$subscribeToState$2$1 {
    final Function1 $listener;

    public InAppMessagingManager$subscribeToState$2$1(Function1 p0) {
        $listener = p0;
        new Object();
        return;
    }

    public final Object emit(InAppMessagingState p0, nv0 p1) {
        $listener.invoke(p0);
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        InAppMessagingManager$subscribeToState$2$1.emit(p0, p1);
        return InAppMessagingManager$subscribeToState$2$1.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1
// ============================================================
package io.customer.messaginginapp.state;

public final class InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1 {
    final Comparator $comparator;

    public InAppMessagingMiddlewaresKt$processMessages$lambda$14$$inlined$compareBy$1(Comparator p0) {
        $comparator = p0;
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p0.getPriority();
        p1.getPriority();
        $comparator.compare(Message.getPriority(..), Message.getPriority(..));
        return Comparator.compare(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InlineMessageState$Dismissed
// ============================================================
package io.customer.messaginginapp.state;

public final class InlineMessageState$Dismissed extends InlineMessageState {
    private final Message message;

    public InlineMessageState$Dismissed(Message p0) {
        p0.getClass();
        new InlineMessageState(0);
        message = p0;
        return;
    }

    public static InlineMessageState$Dismissed copy$default(InlineMessageState$Dismissed p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return InlineMessageState$Dismissed.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final InlineMessageState$Dismissed copy(Message p0) {
        p0.getClass();
        new InlineMessageState$Dismissed(p0);
        return new InlineMessageState$Dismissed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        InlineMessageState$Dismissed.getMessage();
        Message.getQueueId();
        db0.j("Dismissed(message=", Message.getQueueId(..), ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InlineMessageState$Embedded
// ============================================================
package io.customer.messaginginapp.state;

public final class InlineMessageState$Embedded extends InlineMessageState {
    private final String elementId;
    private final Message message;

    public InlineMessageState$Embedded(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InlineMessageState(0);
        message = p0;
        elementId = p1;
        return;
    }

    public static InlineMessageState$Embedded copy$default(InlineMessageState$Embedded p0, Message p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, elementId);
        return InlineMessageState$Embedded.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final String component2() {
        return elementId;
    }

    public final InlineMessageState$Embedded copy(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InlineMessageState$Embedded(p0, p1);
        return new InlineMessageState$Embedded(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(elementId, elementId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getElementId() {
        return elementId;
    }

    public Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        elementId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        InlineMessageState$Embedded.getMessage();
        Message.getQueueId();
        db0.k("Embedded(message=", Message.getQueueId(..), ", elementId=", elementId, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.InlineMessageState$ReadyToEmbed
// ============================================================
package io.customer.messaginginapp.state;

public final class InlineMessageState$ReadyToEmbed extends InlineMessageState {
    private final String elementId;
    private final Message message;

    public InlineMessageState$ReadyToEmbed(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InlineMessageState(0);
        message = p0;
        elementId = p1;
        return;
    }

    public static InlineMessageState$ReadyToEmbed copy$default(InlineMessageState$ReadyToEmbed p0, Message p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(message, elementId);
        return InlineMessageState$ReadyToEmbed.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final String component2() {
        return elementId;
    }

    public final InlineMessageState$ReadyToEmbed copy(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InlineMessageState$ReadyToEmbed(p0, p1);
        return new InlineMessageState$ReadyToEmbed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(elementId, elementId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getElementId() {
        return elementId;
    }

    public Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        elementId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        InlineMessageState$ReadyToEmbed.getMessage();
        Message.getQueueId();
        db0.k("ReadyToEmbed(message=", Message.getQueueId(..), ", elementId=", elementId, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.ModalMessageState$Dismissed
// ============================================================
package io.customer.messaginginapp.state;

public final class ModalMessageState$Dismissed extends ModalMessageState {
    private final Message message;

    public ModalMessageState$Dismissed(Message p0) {
        p0.getClass();
        new ModalMessageState(0);
        message = p0;
        return;
    }

    public static ModalMessageState$Dismissed copy$default(ModalMessageState$Dismissed p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return ModalMessageState$Dismissed.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final ModalMessageState$Dismissed copy(Message p0) {
        p0.getClass();
        new ModalMessageState$Dismissed(p0);
        return new ModalMessageState$Dismissed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        message.getQueueId();
        db0.j("Dismissed(message=", Message.getQueueId(..), ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.ModalMessageState$Displayed
// ============================================================
package io.customer.messaginginapp.state;

public final class ModalMessageState$Displayed extends ModalMessageState {
    private final Message message;

    public ModalMessageState$Displayed(Message p0) {
        p0.getClass();
        new ModalMessageState(0);
        message = p0;
        return;
    }

    public static ModalMessageState$Displayed copy$default(ModalMessageState$Displayed p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return ModalMessageState$Displayed.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final ModalMessageState$Displayed copy(Message p0) {
        p0.getClass();
        new ModalMessageState$Displayed(p0);
        return new ModalMessageState$Displayed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        message.getQueueId();
        db0.j("Displayed(message=", Message.getQueueId(..), ")");
        return db0.j(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.ModalMessageState$Initial
// ============================================================
package io.customer.messaginginapp.state;

public final class ModalMessageState$Initial extends ModalMessageState {
    public static final ModalMessageState$Initial INSTANCE;

    static <clinit>() {
        new ModalMessageState$Initial();
        INSTANCE = new ModalMessageState$Initial(..);
        return;
    }

    private ModalMessageState$Initial() {
        new ModalMessageState(0);
        return;
    }

    public String toString() {
        return "Initial";
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.state.ModalMessageState$Loading
// ============================================================
package io.customer.messaginginapp.state;

public final class ModalMessageState$Loading extends ModalMessageState {
    private final Message message;

    public ModalMessageState$Loading(Message p0) {
        p0.getClass();
        new ModalMessageState(0);
        message = p0;
        return;
    }

    public static ModalMessageState$Loading copy$default(ModalMessageState$Loading p0, Message p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(message);
        return ModalMessageState$Loading.copy(..);
    }

    public final Message component1() {
        return message;
    }

    public final ModalMessageState$Loading copy(Message p0) {
        p0.getClass();
        new ModalMessageState$Loading(p0);
        return new ModalMessageState$Loading(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final Message getMessage() {
        return message;
    }

    public int hashCode() {
        message.hashCode();
        return Message.hashCode(..);
    }

    public String toString() {
        message.getQueueId();
        db0.j("Loading(message=", Message.getQueueId(..), ")");
        return db0.j(..);
    }

}

