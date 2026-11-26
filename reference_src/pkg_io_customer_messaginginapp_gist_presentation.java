// Package bundle: io.customer.messaginginapp.gist.presentation (20 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistListener
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public abstract class GistListener {
    public abstract void embedMessage(Message p0, String p1) {
        // native or abstract
    }

    public abstract void onAction(Message p0, String p1, String p2, String p3) {
        // native or abstract
    }

    public abstract void onError(Message p0) {
        // native or abstract
    }

    public abstract void onMessageCancelled(Message p0) {
        // native or abstract
    }

    public abstract void onMessageDismissed(Message p0) {
        // native or abstract
    }

    public abstract void onMessageShown(Message p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistModalActivity extends mk {
    public static final GistModalActivity$Companion Companion;
    private Message activityMessage;
    private final List attributesListenerJob;
    private ActivityGistBinding binding;
    private final DispatchersProvider dispatchersProvider;
    private final ElapsedTimer elapsedTimer;
    private final Logger logger;
    private MessagePosition messagePosition;
    private final ModalMessageParser modalMessageParser;

    static <clinit>() {
        new GistModalActivity$Companion(0);
        Companion = new GistModalActivity$Companion(..);
        return;
    }

    public GistModalActivity() {
        new r32();
        new r32(..).getSavedStateRegistry();
        new kk(0);
        b = new r32(..);
        VarHandle.storeStoreFence();
        en0.getSavedStateRegistry(..).c("androidx:appcompat", new kk(..));
        new Object();
        a = new r32(..);
        VarHandle.storeStoreFence();
        new r32(..).addOnContextAvailableListener(new Object(..));
        messagePosition = MessagePosition.CENTER;
        new ArrayList();
        attributesListenerJob = new ArrayList(..);
        new ElapsedTimer();
        elapsedTimer = new ElapsedTimer(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        SDKComponent.INSTANCE.getDispatchersProvider();
        dispatchersProvider = SDKComponent.getDispatchersProvider(..);
        DIGraphMessagingInAppKt.getModalMessageParser(SDKComponent.INSTANCE);
        modalMessageParser = DIGraphMessagingInAppKt.getModalMessageParser(..);
        return;
    }

    public static final void access$finishImmediately(GistModalActivity p0) {
        p0.finishImmediately();
        return;
    }

    public static final ElapsedTimer access$getElapsedTimer$p(GistModalActivity p0) {
        return elapsedTimer;
    }

    public static final Logger access$getLogger$p(GistModalActivity p0) {
        return logger;
    }

    public static final void access$initializeActivity(GistModalActivity p0) {
        p0.initializeActivity();
        return;
    }

    public static final void access$setMessagePosition$p(GistModalActivity p0, MessagePosition p1) {
        messagePosition = p1;
        return;
    }

    public static final void access$setupBackPressedCallback(GistModalActivity p0, Message p1) {
        p0.setupBackPressedCallback(p1);
        return;
    }

    public static final void access$setupMessage(GistModalActivity p0, Message p1) {
        p0.setupMessage(p1);
        return;
    }

    public static final void access$subscribeToAttributes(GistModalActivity p0) {
        p0.subscribeToAttributes();
        return;
    }

    public static final Object access$validateAndParseIntentExtras(GistModalActivity p0, nv0 p1) {
        p0.validateAndParseIntentExtras(p1);
        return GistModalActivity.validateAndParseIntentExtras(..);
    }

    private final void cleanUp() {
        new w72(1);
        e = this;
        VarHandle.storeStoreFence();
        Activity.runOnUiThread(new w72(..));
        GistModalActivity.finish();
        return;
    }

    private static final void cleanUp$lambda$8(GistModalActivity p0) {
        if (if-eqz(binding)) goto L_a;
        gistView.stopLoading$messaginginapp_release();
        return;
      L_a:
        Intrinsics.i("binding");
        throw 0;
    }

    private static final void finish$lambda$5(GistModalActivity p0) {
        if (if-ne(messagePosition, MessagePosition.TOP)) goto L_1d;
        if (if-eqz(binding)) goto L_19;
        modalGistViewLayout.getClass();
        ModalAnimationUtil.INSTANCE.createAnimationSetOutToTop(modalGistViewLayout);
      L_19:
        Intrinsics.i("binding");
        throw 0;
      L_1d:
        if (if-eqz(binding)) goto L_38;
        modalGistViewLayout.getClass();
        ModalAnimationUtil.INSTANCE.createAnimationSetOutToBottom(modalGistViewLayout);
      L_2c:
        AnimatorSet.start();
        new GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1(p0);
        Animator.addListener(new GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1(..));
        return;
      L_38:
        Intrinsics.i("binding");
        throw 0;
    }

    private final void finishImmediately() {
        Activity.finish();
        return;
    }

    public static boolean g(ModalMessageState p0, ModalMessageState p1) {
        GistModalActivity.subscribeToAttributes$lambda$2(p0, p1);
        return GistModalActivity.subscribeToAttributes$lambda$2(..);
    }

    private final ModalMessageState$Displayed getCurrentMessageState() {
        GistModalActivity.getState();
        if (if-eqz(GistModalActivity.getState(..))) goto L_c;
        GistModalActivity.getState(..).getModalMessageState();
      L_c:
      L_d:
        if (if-eqz(v1)) goto L_14;
        return 0;
      L_14:
        return 0;
    }

    private final InAppMessagingManager getInAppMessagingManager() {
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        b.a(DIGraphMessagingInAppKt.getInAppMessagingManager(..));
      L_10:
        if (if-eqz(Result.e)) goto L_15;
      L_15:
        return 0;
    }

    private final InAppMessagingState getState() {
        GistModalActivity.getInAppMessagingManager();
        if (if-eqz(GistModalActivity.getInAppMessagingManager(..))) goto L_b;
        InAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
      L_b:
        return 0;
    }

    public static void h(GistModalActivity p0, Message p1) {
        GistModalActivity.onMessageShown$lambda$7(p0, p1);
        return;
    }

    public static ModalMessageState i(InAppMessagingState p0) {
        GistModalActivity.subscribeToAttributes$lambda$1(p0);
        return GistModalActivity.subscribeToAttributes$lambda$1(..);
    }

    private final void initializeActivity() {
        Activity.getWindow();
        Activity.getWindow(..).addFlags(16);
        Activity.getLayoutInflater();
        ActivityGistBinding.inflate(Activity.getLayoutInflater(..));
        binding = ActivityGistBinding.inflate(..);
        if (if-eqz(ActivityGistBinding.inflate(..))) goto L_1d;
        ActivityGistBinding.inflate(..).getRoot();
        mk.setContentView(ActivityGistBinding.getRoot(..));
        return;
      L_1d:
        Intrinsics.i("binding");
        throw 0;
    }

    private final boolean isPersistentMessage(Message p0) {
        if (if-eqz(p0)) goto L_d;
        p0.getGistProperties();
        if (if-eqz(Message.getGistProperties(..))) goto L_d;
        Message.getGistProperties(..).getPersistent();
        return GistProperties.getPersistent(..);
      L_d:
        return 0;
    }

    public static void j(GistModalActivity p0) {
        GistModalActivity.finish$lambda$5(p0);
        return;
    }

    public static void k(GistModalActivity p0) {
        GistModalActivity.cleanUp$lambda$8(p0);
        return;
    }

    public static void l(GistModalActivity p0, ViewGroup$LayoutParams p1) {
        GistModalActivity.onViewSizeChanged$lambda$9(p0, p1);
        return;
    }

    public static Unit m(GistModalActivity p0, ModalMessageState p1) {
        GistModalActivity.subscribeToAttributes$lambda$3(p0, p1);
        return GistModalActivity.subscribeToAttributes$lambda$3(..);
    }

    private final void onMessageShown(Message p0) {
        new StringBuilder("GistModelActivity Message Shown: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        new st4(28);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        Activity.runOnUiThread(new st4(..));
        return;
    }

    private static final void onMessageShown$lambda$7(GistModalActivity p0, Message p1) {
        p0.getWindow();
        Activity.getWindow(..).clearFlags(16);
        if (if-eqz(binding)) goto L_61;
        modalGistViewLayout.setVisibility(0);
        p1.getGistProperties();
        Message.getGistProperties(..).getOverlayColor();
        MessageOverlayColorParser.INSTANCE.parseColor(GistProperties.getOverlayColor(..));
        if (if-nez(MessageOverlayColorParser.parseColor(..))) goto L_28;
      L_28:
        if (if-ne(messagePosition, MessagePosition.TOP)) goto L_42;
        if (if-eqz(binding)) goto L_3e;
        modalGistViewLayout.getClass();
        ModalAnimationUtil.INSTANCE.createAnimationSetInFromTop(modalGistViewLayout, "#33000000");
      L_3e:
        Intrinsics.i("binding");
        throw modalGistViewLayout;
      L_42:
        if (if-eqz(binding)) goto L_5d;
        modalGistViewLayout.getClass();
        ModalAnimationUtil.INSTANCE.createAnimationSetInFromBottom(modalGistViewLayout, ModalAnimationUtil.createAnimationSetInFromTop(..));
      L_51:
        AnimatorSet.start();
        new GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1(p0, p1);
        Animator.addListener(new GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1(..));
        return;
      L_5d:
        Intrinsics.i("binding");
        throw new GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1(..);
      L_61:
        Intrinsics.i("binding");
        throw new GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1(..);
    }

    private static final void onViewSizeChanged$lambda$9(GistModalActivity p0, ViewGroup$LayoutParams p1) {
        if (if-eqz(binding)) goto L_15;
        if (if-eqz(binding)) goto L_11;
        modalGistViewLayout.updateViewLayout(gistView, p1);
        return;
      L_11:
        Intrinsics.i("binding");
        throw 0;
      L_15:
        Intrinsics.i("binding");
        throw 0;
    }

    private final Job prepareActivity() {
        n.a(this);
        dispatchersProvider.getMain();
        new GistModalActivity$prepareActivity$1(this, 0);
        BuildersKt.d(n.a(..), DispatchersProvider.getMain(..), 0, new GistModalActivity$prepareActivity$1(..), 2);
        return BuildersKt.d(..);
    }

    private final void setupBackPressedCallback(Message p0) {
        GistModalActivity.isPersistentMessage(p0);
        new GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1(GistModalActivity.isPersistentMessage(..));
        en0.getOnBackPressedDispatcher();
        en0.getOnBackPressedDispatcher(..).a(this, new GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1(..));
        return;
    }

    private final void setupMessage(Message p0) {
        activityMessage = p0;
        new StringBuilder("GistModelActivity onCreate: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        p0.getMessageId();
        new StringBuilder("Displaying modal for message: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        elapsedTimer.start(StringBuilder.toString(..));
        if (if-eqz(binding)) goto L_8c;
        gistView.setViewCallback$messaginginapp_release(this);
        if (if-eqz(binding)) goto L_88;
        gistView.setup$messaginginapp_release(p0);
        messagePosition.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_78;
        if (if-eq(Enum.ordinal(..), 2)) goto L_68;
        if (if-ne(Enum.ordinal(..), 3)) goto L_64;
        if (if-eqz(binding)) goto L_60;
        modalGistViewLayout.setVerticalGravity(48);
        return;
      L_60:
        Intrinsics.i("binding");
        throw 0;
      L_64:
        ra0.d();
        return;
      L_68:
        if (if-eqz(binding)) goto L_74;
        modalGistViewLayout.setVerticalGravity(80);
        return;
      L_74:
        Intrinsics.i("binding");
        throw 0;
      L_78:
        if (if-eqz(binding)) goto L_84;
        modalGistViewLayout.setVerticalGravity(16);
        return;
      L_84:
        Intrinsics.i("binding");
        throw 0;
      L_88:
        Intrinsics.i("binding");
        throw 0;
      L_8c:
        Intrinsics.i("binding");
        throw 0;
    }

    private final void subscribeToAttributes() {
        GistModalActivity.getInAppMessagingManager();
        if (if-nez(GistModalActivity.getInAppMessagingManager(..))) goto L_7;
        return;
      L_7:
        new in1(21);
        new io0(18);
        new y02(1);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute(new in1(..), new io0(..), new y02(..));
        attributesListenerJob.add(InAppMessagingManager.subscribeToAttribute(..));
        return;
    }

    private static final ModalMessageState subscribeToAttributes$lambda$1(InAppMessagingState p0) {
        p0.getClass();
        p0.getModalMessageState();
        return InAppMessagingState.getModalMessageState(..);
    }

    private static final boolean subscribeToAttributes$lambda$2(ModalMessageState p0, ModalMessageState p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_10;
        if (if-eqz(v0)) goto L_10;
        return 1;
      L_10:
        if (if-eqz(v0)) goto L_29;
        if (if-eqz(v0)) goto L_29;
        1.getMessage();
        p1.getMessage();
        Intrinsics.c(ModalMessageState$Displayed.getMessage(..), ModalMessageState$Displayed.getMessage(..));
        return Intrinsics.c(..);
      L_29:
        if (if-eqz(v0)) goto L_42;
        if (if-eqz(v0)) goto L_42;
        Intrinsics.c(..).getMessage();
        ModalMessageState$Dismissed.getMessage();
        Intrinsics.c(ModalMessageState$Dismissed.getMessage(..), ModalMessageState$Dismissed.getMessage(..));
        return Intrinsics.c(..);
      L_42:
        if (if-eqz(v0)) goto L_5b;
        if (if-eqz(v0)) goto L_5b;
        Intrinsics.c(..).getMessage();
        ModalMessageState$Loading.getMessage();
        Intrinsics.c(ModalMessageState$Loading.getMessage(..), ModalMessageState$Loading.getMessage(..));
        return Intrinsics.c(..);
      L_5b:
        return 0;
    }

    private static final Unit subscribeToAttributes$lambda$3(GistModalActivity p0, ModalMessageState p1) {
        p1.getClass();
        if (if-eqz(v0)) goto L_11;
        p1.getMessage();
        p0.onMessageShown(ModalMessageState$Displayed.getMessage(..));
      L_11:
        if (if-eqz(p1)) goto L_18;
        p0.cleanUp();
      L_18:
        return Unit.a;
    }

    private final Object validateAndParseIntentExtras(nv0 p0) {
        GistModalActivity.getInAppMessagingManager();
        if (if-nez(GistModalActivity.getInAppMessagingManager(..))) goto L_13;
        Logger$DefaultImpls.error$default(logger, "GistModalActivity onCreate: ModuleMessagingInApp not initialized", 0, 0, 6, 0);
        return 0;
      L_13:
        0.getIntent();
        Activity.getIntent(..).getClass();
        modalMessageParser.parseExtras(Activity.getIntent(..), p0);
        return ModalMessageParser.parseExtras(..);
    }

    public void finish() {
        Logger$DefaultImpls.debug$default(logger, "GistModelActivity finish", 0, 2, 0);
        if (if-nez(binding)) goto L_18;
        Logger$DefaultImpls.debug$default(logger, "GistModelActivity finish: binding not initialized, finishing immediately", 0, 2, 0);
        GistModalActivity.finishImmediately();
        return;
      L_18:
        new w72(0);
        e = this;
        VarHandle.storeStoreFence();
        Activity.runOnUiThread(new w72(..));
        return;
    }

    public String getScreenName() {
        return 0;
    }

    public void onCreate(Bundle p0) {
        r32.onCreate(p0);
        GistModalActivity.prepareActivity();
        return;
    }

    public void onDestroy() {
        Logger$DefaultImpls.debug$default(logger, "GistModelActivity onDestroy", 0, 2, 0);
        attributesListenerJob.iterator();
      L_f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        List.iterator(..).next();
        Iterator.next(..).e(0);
      L_1f:
        GistModalActivity.getCurrentMessageState();
        if (if-eqz(GistModalActivity.getCurrentMessageState(..))) goto L_2c;
        ModalMessageState$Displayed.getMessage();
      L_2c:
      L_2d:
        GistModalActivity.getInAppMessagingManager();
        if (if-eqz(activityMessage)) goto L_64;
        if (if-eqz(GistModalActivity.getInAppMessagingManager(..))) goto L_64;
        activityMessage.getQueueId();
        if (if-eqz(0)) goto L_3f;
        0.getQueueId();
      L_3f:
        Intrinsics.c(Message.getQueueId(..), Message.getQueueId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_64;
        GistModalActivity.isPersistentMessage(activityMessage);
        if (if-nez(GistModalActivity.isPersistentMessage(..))) goto L_58;
        new InAppMessagingAction$DismissMessage(activityMessage, 0, 0, 6, 0);
        InAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
      L_58:
        new InAppMessagingAction$DismissMessage(activityMessage, 0, 0, 4, 0);
        InAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
      L_64:
        mk.onDestroy();
        return;
    }

    public void onPause() {
        r32.onPause();
        Activity.overridePendingTransition(0, 0);
        return;
    }

    public void onViewSizeChanged(int p0, int p1) {
        xp5.k("GistModelActivity Size changed: ", p0, p1, " x ");
        Logger$DefaultImpls.debug$default(logger, xp5.k(..), 0, 2, 0);
        if (if-eqz(binding)) goto L_2d;
        gistView.getLayoutParams();
        height = p1;
        new st4(27);
        i = this;
        e = View.getLayoutParams(..);
        VarHandle.storeStoreFence();
        Activity.runOnUiThread(new st4(..));
        return;
      L_2d:
        Intrinsics.i("binding");
        throw 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistProvider
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public abstract class GistProvider {
    public abstract void dismissMessage() {
        // native or abstract
    }

    public abstract void fetchInAppMessages() {
        // native or abstract
    }

    public abstract void reset() {
        // native or abstract
    }

    public abstract void setAnonymousId(String p0) {
        // native or abstract
    }

    public abstract void setCurrentRoute(String p0) {
        // native or abstract
    }

    public abstract void setUserId(String p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk {
    private final GistQueue gistQueue;
    private final InAppMessagingManager inAppMessagingManager;
    private final Logger logger;
    private final SseLifecycleManager sseLifecycleManager;
    private Timer timer;

    public GistSdk(String p0, String p1, GistEnvironment p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        inAppMessagingManager = DIGraphMessagingInAppKt.getInAppMessagingManager(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        DIGraphMessagingInAppKt.getGistQueue(SDKComponent.INSTANCE);
        gistQueue = DIGraphMessagingInAppKt.getGistQueue(..);
        DIGraphMessagingInAppKt.getSseLifecycleManager(SDKComponent.INSTANCE);
        sseLifecycleManager = DIGraphMessagingInAppKt.getSseLifecycleManager(..);
        new InAppMessagingAction$Initialize(p0, p1, p2);
        InAppMessagingManager.dispatch(new InAppMessagingAction$Initialize(..));
        new Object(..).subscribeToEvents();
        return;
    }

    public GistSdk(String p0, String p1, GistEnvironment p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        new GistSdk(p0, p1, GistEnvironment.PROD);
        return;
    }

    public static long a(InAppMessagingState p0) {
        GistSdk.subscribeToEvents$lambda$1(p0);
        return GistSdk.subscribeToEvents$lambda$1(..);
    }

    public static final GistQueue access$getGistQueue$p(GistSdk p0) {
        return gistQueue;
    }

    public static final void access$onActivityPaused(GistSdk p0) {
        p0.onActivityPaused();
        return;
    }

    public static final void access$onActivityResumed(GistSdk p0) {
        p0.onActivityResumed();
        return;
    }

    public static boolean b(InAppMessagingState p0) {
        GistSdk.subscribeToEvents$lambda$5(p0);
        return GistSdk.subscribeToEvents$lambda$5(..);
    }

    public static Unit c(GistSdk p0, boolean p1) {
        GistSdk.subscribeToEvents$lambda$4(p0, p1);
        return GistSdk.subscribeToEvents$lambda$4(..);
    }

    public static boolean d(InAppMessagingState p0) {
        GistSdk.subscribeToEvents$lambda$3(p0);
        return GistSdk.subscribeToEvents$lambda$3(..);
    }

    public static Unit e(GistSdk p0, long p1) {
        GistSdk.subscribeToEvents$lambda$2(p0, p1, v2);
        return GistSdk.subscribeToEvents$lambda$2(..);
    }

    public static Unit f(GistSdk p0, boolean p1) {
        GistSdk.subscribeToEvents$lambda$6(p0, p1);
        return GistSdk.subscribeToEvents$lambda$6(..);
    }

    private final void fetchInAppMessages(long p0, long p1) {
        GistSdk.getState();
        GistSdk.getState(..).getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_35;
        GistSdk.getState(..).getSseEnabled();
        GistSdk.getState(..).isUserIdentified();
        new StringBuilder("GistSdk skipping polling - SSE is active (sseEnabled=");
        new StringBuilder(..).append(InAppMessagingState.getSseEnabled(..));
        new StringBuilder(..).append(", isUserIdentified=");
        new StringBuilder(..).append(InAppMessagingState.isUserIdentified(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        return;
      L_35:
        GistSdk.getState(..).getSseEnabled();
        GistSdk.getState(..).isUserIdentified();
        new StringBuilder("GistSdk starting polling (sseEnabled=");
        new StringBuilder(..).append(InAppMessagingState.getSseEnabled(..));
        new StringBuilder(..).append(", isUserIdentified=");
        new StringBuilder(..).append(InAppMessagingState.isUserIdentified(..));
        new StringBuilder(..).append(", interval=");
        sx2.l(InAppMessagingState.isUserIdentified(..), new StringBuilder(..), "ms)", new StringBuilder(..));
        Logger$DefaultImpls.debug$default(logger, sx2.l(..), 0, 2, 0);
        if (if-eqz(timer)) goto L_62;
        timer.cancel();
      L_62:
        new Timer("GistPolling", 1);
        new GistSdk$fetchInAppMessages$$inlined$timer$1(StringBuilder.toString(..));
        new Timer(..).schedule(new GistSdk$fetchInAppMessages$$inlined$timer$1(..), "GistSdk skipping polling - SSE is active (sseEnabled=", ", isUserIdentified=", InAppMessagingState.isUserIdentified(..), new StringBuilder(..));
        timer = new Timer(..);
        return;
    }

    public static void fetchInAppMessages$default(GistSdk p0, long p1, long p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.fetchInAppMessages(p1, v2, 0L, v4);
        return;
    }

    private final InAppPreferenceStore getInAppPreferenceStore() {
        DIGraphMessagingInAppKt.getInAppPreferenceStore(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getInAppPreferenceStore(..);
    }

    private final InAppMessagingState getState() {
        inAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
    }

    private final boolean isAppForegrounded() {
        c.b(Lifecycle$State.v);
        return Lifecycle$State.b(..);
    }

    private final void onActivityPaused() {
        Logger$DefaultImpls.debug$default(logger, "Activity paused, stopping polling", 0, 2, 0);
        GistSdk.resetTimer();
        return;
    }

    private final void onActivityResumed() {
        Logger$DefaultImpls.debug$default(logger, "GistSdk Activity resumed", 0, 2, 0);
        GistSdk.getState();
        GistSdk.getState(..).getPollInterval();
        GistSdk.fetchInAppMessages$default(this, InAppMessagingState.getPollInterval(..), "GistSdk Activity resumed", 0L, v5, 2, 0);
        return;
    }

    private final void resetTimer() {
        if (if-eqz(timer)) goto L_7;
        timer.cancel();
      L_7:
        timer = 0;
        return;
    }

    private final void subscribeToEvents() {
        SDKComponent.INSTANCE.getActivityLifecycleCallbacks();
        new GistSdk$subscribeToEvents$1(this, 0);
        CustomerIOActivityLifecycleCallbacks.subscribe(new GistSdk$subscribeToEvents$1(..));
        new in1(22);
        new x72(0);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute$default(inAppMessagingManager, new in1(..), 0, new x72(..), 2, 0);
        new in1(23);
        new x72(1);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute$default(inAppMessagingManager, new in1(..), 0, new x72(..), 2, 0);
        new in1(24);
        new x72(2);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute$default(inAppMessagingManager, new in1(..), 0, new x72(..), 2, 0);
        return;
    }

    private static final long subscribeToEvents$lambda$1(InAppMessagingState p0) {
        p0.getClass();
        p0.getPollInterval();
        return InAppMessagingState.getPollInterval(..);
    }

    private static final Unit subscribeToEvents$lambda$2(GistSdk p0, long p1) {
        p0.isAppForegrounded();
        if (if-nez(GistSdk.isAppForegrounded(..))) goto L_9;
        return Unit.a;
      L_9:
        Unit.a.getState();
        GistSdk.getState(..).getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_16;
        return Unit.a;
      L_16:
        Unit.a.fetchInAppMessages(p1, v3, p1, v3);
        return Unit.a;
    }

    private static final boolean subscribeToEvents$lambda$3(InAppMessagingState p0) {
        p0.getClass();
        p0.getSseEnabled();
        return InAppMessagingState.getSseEnabled(..);
    }

    private static final Unit subscribeToEvents$lambda$4(GistSdk p0, boolean p1) {
        p0.isAppForegrounded();
        if (if-nez(GistSdk.isAppForegrounded(..))) goto L_9;
        return Unit.a;
      L_9:
        Unit.a.getState();
        GistSdk.getState(..).getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_1f;
        Logger$DefaultImpls.debug$default(logger, "SSE enabled for identified user, stopping polling", 0, 2, 0);
        Unit.a.resetTimer();
      L_1f:
        return Unit.a;
    }

    private static final boolean subscribeToEvents$lambda$5(InAppMessagingState p0) {
        p0.getClass();
        p0.isUserIdentified();
        return InAppMessagingState.isUserIdentified(..);
    }

    private static final Unit subscribeToEvents$lambda$6(GistSdk p0, boolean p1) {
        p0.isAppForegrounded();
        if (if-nez(GistSdk.isAppForegrounded(..))) goto L_9;
        return Unit.a;
      L_9:
        Unit.a.getState();
        GistSdk.getState(..).getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_1f;
        Logger$DefaultImpls.debug$default(logger, "User identified with SSE enabled, stopping polling", 0, 2, 0);
        Unit.a.resetTimer();
      L_1f:
        return Unit.a;
    }

    public void dismissMessage() {
        GistSdk.getState();
        GistSdk.getState(..).getModalMessageState();
        if (if-eqz(v1)) goto L_f;
      L_f:
      L_10:
        if (if-nez(0)) goto L_13;
        return;
      L_13:
        0.getMessage();
        new InAppMessagingAction$DismissMessage(ModalMessageState$Displayed.getMessage(..), 0, 0, 6, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
        return;
    }

    public void fetchInAppMessages() {
        GistSdk.getState();
        GistSdk.getState(..).getPollInterval();
        GistSdk.fetchInAppMessages$default(this, InAppMessagingState.getPollInterval(..), v3, 0L, v5, 2, 0);
        return;
    }

    public void reset() {
        inAppMessagingManager.dispatch(InAppMessagingAction$Reset.INSTANCE);
        GistSdk.getInAppPreferenceStore();
        GistSdk.getInAppPreferenceStore(..).clearAll();
        GistSdk.resetTimer();
        sseLifecycleManager.reset();
        return;
    }

    public void setAnonymousId(String p0) {
        p0.getClass();
        GistSdk.getState();
        GistSdk.getState(..).getAnonymousId();
        Intrinsics.c(InAppMessagingState.getAnonymousId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_29;
        GistSdk.getState();
        GistSdk.getState(..).getAnonymousId();
        db0.j("Current anonymous id is already set to: ", InAppMessagingState.getAnonymousId(..), ", ignoring new anonymous id");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        return;
      L_29:
        db0.i("Setting anonymous id to: ", "Current anonymous id is already set to: ");
        Logger$DefaultImpls.debug$default(logger, db0.i(..), 0, 2, 0);
        new InAppMessagingAction$SetAnonymousIdentifier("Current anonymous id is already set to: ");
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetAnonymousIdentifier(..));
        return;
    }

    public void setCurrentRoute(String p0) {
        p0.getClass();
        GistSdk.getState();
        GistSdk.getState(..).getCurrentRoute();
        sx2.p("Current gist route is: ", InAppMessagingState.getCurrentRoute(..), ", new route is: ", p0);
        Logger$DefaultImpls.debug$default(logger, sx2.p(..), 0, 2, 0);
        GistSdk.getState();
        GistSdk.getState(..).getCurrentRoute();
        Intrinsics.c(InAppMessagingState.getCurrentRoute(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_29;
        return;
      L_29:
        new InAppMessagingAction$SetPageRoute(p0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetPageRoute(..));
        return;
    }

    public void setUserId(String p0) {
        p0.getClass();
        GistSdk.getState();
        GistSdk.getState(..).getUserId();
        Intrinsics.c(InAppMessagingState.getUserId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_29;
        GistSdk.getState();
        GistSdk.getState(..).getUserId();
        db0.j("Current user id is already set to: ", InAppMessagingState.getUserId(..), ", ignoring new user id");
        Logger$DefaultImpls.debug$default(logger, db0.j(..), 0, 2, 0);
        return;
      L_29:
        new InAppMessagingAction$SetUserIdentifier(logger);
        inAppMessagingManager.dispatch(new InAppMessagingAction$SetUserIdentifier(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.SseLifecycleManager
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class SseLifecycleManager {
    private final GistQueue gistQueue;
    private final InAppMessagingManager inAppMessagingManager;
    private final AtomicBoolean isForegrounded;
    private final SseLifecycleManager$lifecycleObserver$1 lifecycleObserver;
    private final MainThreadPoster mainThreadPoster;
    private final SseConnectionManager sseConnectionManager;
    private final InAppSseLogger sseLogger;

    public SseLifecycleManager(InAppMessagingManager p0, ec3 p1, SseConnectionManager p2, InAppSseLogger p3, GistQueue p4, MainThreadPoster p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        inAppMessagingManager = p0;
        sseConnectionManager = p2;
        sseLogger = p3;
        gistQueue = p4;
        mainThreadPoster = p5;
        new AtomicBoolean(0);
        isForegrounded = new AtomicBoolean(..);
        new SseLifecycleManager$lifecycleObserver$1(new Object(..));
        lifecycleObserver = new SseLifecycleManager$lifecycleObserver$1(..);
        new qi5(4);
        e = p1;
        i = new Object(..);
        VarHandle.storeStoreFence();
        p5.post(new qi5(..));
        new Object(..).subscribeToSseFlagChanges();
        new Object(..).subscribeToUserIdentificationChanges();
        return;
    }

    public SseLifecycleManager(InAppMessagingManager p0, ec3 p1, SseConnectionManager p2, InAppSseLogger p3, GistQueue p4, MainThreadPoster p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_9;
        new HandlerMainThreadPoster();
      L_9:
        new SseLifecycleManager(p0, p1, p2, p3, p4, new HandlerMainThreadPoster(..));
        return;
    }

    private static final Unit _init_$lambda$0(ec3 p0, SseLifecycleManager p1) {
        p0.getLifecycle();
        ec3.getLifecycle(..).addObserver(lifecycleObserver);
        p0.getLifecycle();
        ec3.getLifecycle(..).getCurrentState();
        Lifecycle.getCurrentState(..).compareTo(Lifecycle$State.v);
        if (if-ltz(Enum.compareTo(..))) goto L_1c;
        p1.handleForegrounded();
      L_1c:
        return Unit.a;
    }

    public static Unit a(SseLifecycleManager p0) {
        SseLifecycleManager.reset$lambda$1(p0);
        return SseLifecycleManager.reset$lambda$1(..);
    }

    public static final void access$handleBackgrounded(SseLifecycleManager p0) {
        p0.handleBackgrounded();
        return;
    }

    public static final void access$handleForegrounded(SseLifecycleManager p0) {
        p0.handleForegrounded();
        return;
    }

    public static Unit b(SseLifecycleManager p0, boolean p1) {
        SseLifecycleManager.subscribeToUserIdentificationChanges$lambda$5(p0, p1);
        return SseLifecycleManager.subscribeToUserIdentificationChanges$lambda$5(..);
    }

    public static boolean c(InAppMessagingState p0) {
        SseLifecycleManager.subscribeToUserIdentificationChanges$lambda$4(p0);
        return SseLifecycleManager.subscribeToUserIdentificationChanges$lambda$4(..);
    }

    public static Unit d(ec3 p0, SseLifecycleManager p1) {
        SseLifecycleManager._init_$lambda$0(p0, p1);
        return SseLifecycleManager._init_$lambda$0(..);
    }

    public static boolean e(InAppMessagingState p0) {
        SseLifecycleManager.subscribeToSseFlagChanges$lambda$2(p0);
        return SseLifecycleManager.subscribeToSseFlagChanges$lambda$2(..);
    }

    public static Unit f(SseLifecycleManager p0, boolean p1) {
        SseLifecycleManager.subscribeToSseFlagChanges$lambda$3(p0, p1);
        return SseLifecycleManager.subscribeToSseFlagChanges$lambda$3(..);
    }

    private final void handleBackgrounded() {
        isForegrounded.compareAndSet(1, 0);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_b;
        return;
      L_b:
        sseLogger.logAppBackgrounded();
        sseConnectionManager.stopConnection$messaginginapp_release();
        return;
    }

    private final void handleForegrounded() {
        isForegrounded.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_b;
        return;
      L_b:
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_27;
        sseLogger.logAppForegrounded();
        gistQueue.fetchUserMessages();
        sseConnectionManager.startConnection$messaginginapp_release();
        return;
      L_27:
        gistQueue.getSseEnabled();
        gistQueue.isUserIdentified();
        sseLogger.logAppForegroundedSseNotUsed(InAppMessagingState.getSseEnabled(..), InAppMessagingState.isUserIdentified(..));
        return;
    }

    private static final Unit reset$lambda$1(SseLifecycleManager p0) {
        isForegrounded.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_1e;
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_1e;
        sseLogger.logRestartingAfterReset();
        sseConnectionManager.startConnection$messaginginapp_release();
      L_1e:
        return Unit.a;
    }

    private final void subscribeToSseFlagChanges() {
        new wj5(25);
        new ws5(1);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute$default(inAppMessagingManager, new wj5(..), 0, new ws5(..), 2, 0);
        return;
    }

    private static final boolean subscribeToSseFlagChanges$lambda$2(InAppMessagingState p0) {
        p0.getClass();
        p0.getSseEnabled();
        return InAppMessagingState.getSseEnabled(..);
    }

    private static final Unit subscribeToSseFlagChanges$lambda$3(SseLifecycleManager p0, boolean p1) {
        sseLogger.logSseFlagChanged(p1);
        isForegrounded.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_15;
        sseLogger.logSseFlagChangedWhileBackgrounded(p1);
        return Unit.a;
      L_15:
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_2c;
        sseLogger.logSseEnabledWhileForegrounded();
        sseConnectionManager.startConnection$messaginginapp_release();
      L_2c:
        if (if-eqz(sseLogger)) goto L_3a;
        InAppMessagingState.isUserIdentified();
        if (if-nez(InAppMessagingState.isUserIdentified(..))) goto L_3a;
        sseLogger.logSseEnabledButUserAnonymous();
      L_3a:
        if (if-nez(sseLogger)) goto L_46;
        sseLogger.logSseDisabledWhileForegrounded();
        sseConnectionManager.stopConnection$messaginginapp_release();
      L_46:
        return Unit.a;
    }

    private final void subscribeToUserIdentificationChanges() {
        new wj5(24);
        new ws5(0);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToAttribute$default(inAppMessagingManager, new wj5(..), 0, new ws5(..), 2, 0);
        return;
    }

    private static final boolean subscribeToUserIdentificationChanges$lambda$4(InAppMessagingState p0) {
        p0.getClass();
        p0.isUserIdentified();
        return InAppMessagingState.isUserIdentified(..);
    }

    private static final Unit subscribeToUserIdentificationChanges$lambda$5(SseLifecycleManager p0, boolean p1) {
        sseLogger.logUserIdentificationChanged(p1);
        isForegrounded.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_10;
        return Unit.a;
      L_10:
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getShouldUseSse();
        if (if-eqz(InAppMessagingState.getShouldUseSse(..))) goto L_27;
        sseLogger.logEnablingSseForIdentifiedUser();
        sseConnectionManager.startConnection$messaginginapp_release();
      L_27:
        if (if-nez(sseLogger)) goto L_39;
        InAppMessagingState.getSseEnabled();
        if (if-eqz(InAppMessagingState.getSseEnabled(..))) goto L_39;
        sseLogger.logDisablingSseForAnonymousUser();
        sseConnectionManager.stopConnection$messaginginapp_release();
      L_39:
        return Unit.a;
    }

    public final void reset() {
        new ae5(11);
        e = this;
        VarHandle.storeStoreFence();
        mainThreadPoster.post(new ae5(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity$Companion
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistModalActivity$Companion {
    private GistModalActivity$Companion() {
        new Object();
        return;
    }

    public GistModalActivity$Companion(DefaultConstructorMarker p0) {
        new GistModalActivity$Companion();
        return;
    }

    public final Intent newIntent(Context p0) {
        p0.getClass();
        new Intent(p0, GistModalActivity.class);
        return new Intent(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1 {
    final GistModalActivity this$0;

    public GistModalActivity$finish$lambda$5$$inlined$doOnEnd$1(GistModalActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onAnimationCancel(Animator p0) {
        return;
    }

    public void onAnimationEnd(Animator p0) {
        GistModalActivity.access$getLogger$p(this$0);
        Logger$DefaultImpls.debug$default(GistModalActivity.access$getLogger$p(..), "GistModelActivity finish animation completed", 0, 2, 0);
        GistModalActivity.access$finishImmediately(this$0);
        return;
    }

    public void onAnimationRepeat(Animator p0) {
        return;
    }

    public void onAnimationStart(Animator p0) {
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1 {
    final Message $message$inlined;
    final GistModalActivity this$0;

    public GistModalActivity$onMessageShown$lambda$7$$inlined$doOnEnd$1(GistModalActivity p0, Message p1) {
        this$0 = p0;
        $message$inlined = p1;
        new Object();
        return;
    }

    public void onAnimationCancel(Animator p0) {
        return;
    }

    public void onAnimationEnd(Animator p0) {
        GistModalActivity.access$getLogger$p(this$0);
        new StringBuilder("GistModelActivity Message Animation Completed: ");
        new StringBuilder(..).append($message$inlined);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(GistModalActivity.access$getLogger$p(..), StringBuilder.toString(..), 0, 2, 0);
        GistModalActivity.access$getElapsedTimer$p(this$0);
        ElapsedTimer.end();
        return;
    }

    public void onAnimationRepeat(Animator p0) {
        return;
    }

    public void onAnimationStart(Animator p0) {
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity$prepareActivity$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

final class GistModalActivity$prepareActivity$1 extends SuspendLambda {
    int label;
    final GistModalActivity this$0;

    public GistModalActivity$prepareActivity$1(GistModalActivity p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new GistModalActivity$prepareActivity$1(this$0, p1);
        return new GistModalActivity$prepareActivity$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        GistModalActivity$prepareActivity$1.invoke(p0, p1);
        return GistModalActivity$prepareActivity$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        GistModalActivity$prepareActivity$1.create(p0, p1);
        GistModalActivity$prepareActivity$1.invokeSuspend(Unit.a);
        return GistModalActivity$prepareActivity$1.invokeSuspend(..);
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
        label = 1;
        GistModalActivity.access$validateAndParseIntentExtras(this$0, 0);
        if (if-ne(GistModalActivity.access$validateAndParseIntentExtras(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        if (if-nez(GistModalActivity.access$validateAndParseIntentExtras(..))) goto L_2e;
        GistModalActivity.access$finishImmediately(this$0);
        return Unit.a;
      L_2e:
        ModalMessageExtras.component1();
        ModalMessageExtras.component2();
        GistModalActivity.access$setMessagePosition$p(this$0, ModalMessageExtras.component2(..));
        GistModalActivity.access$initializeActivity(this$0);
        GistModalActivity.access$setupMessage(this$0, ModalMessageExtras.component1(..));
        GistModalActivity.access$subscribeToAttributes(this$0);
        GistModalActivity.access$setupBackPressedCallback(this$0, ModalMessageExtras.component1(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1 extends q64 {
    public GistModalActivity$setupBackPressedCallback$onBackPressedCallback$1(boolean p0) {
        new q64(p0);
        return;
    }

    public void handleOnBackPressed() {
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$fetchInAppMessages$$inlined$timer$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$fetchInAppMessages$$inlined$timer$1 extends TimerTask {
    final GistSdk this$0;

    public GistSdk$fetchInAppMessages$$inlined$timer$1(GistSdk p0) {
        this$0 = p0;
        new TimerTask();
        return;
    }

    public void run() {
        GistSdk.access$getGistQueue$p(this$0);
        GistSdk.access$getGistQueue$p(..).fetchUserMessages();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

final class GistSdk$subscribeToEvents$1 extends SuspendLambda {
    Object L$0;
    int label;
    final GistSdk this$0;

    public GistSdk$subscribeToEvents$1(GistSdk p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(3, p1);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        GistSdk$subscribeToEvents$1.invoke(p0, p1, p2);
        return GistSdk$subscribeToEvents$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, SharedFlow p1, nv0 p2) {
        new GistSdk$subscribeToEvents$1(this$0, p2);
        L$0 = p1;
        new GistSdk$subscribeToEvents$1(..).invokeSuspend(Unit.a);
        return GistSdk$subscribeToEvents$1.invokeSuspend(..);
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
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1(L$0);
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2(new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1(..));
        new GistSdk$subscribeToEvents$1$3(this$0);
        label = 1;
        Flow.collect(new GistSdk$subscribeToEvents$1$3(..), 0);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_35;
        return CoroutineSingletons.d;
      L_35:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$3
// ============================================================
package io.customer.messaginginapp.gist.presentation;

final class GistSdk$subscribeToEvents$1$3 {
    final GistSdk this$0;

    public GistSdk$subscribeToEvents$1$3(GistSdk p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public final Object emit(LifecycleStateChange p0, nv0 p1) {
        p0.getEvent();
        LifecycleStateChange.getEvent(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_19;
        if (if-eq(Enum.ordinal(..), 2)) goto L_13;
      L_13:
        GistSdk.access$onActivityPaused(this$0);
      L_19:
        GistSdk.access$onActivityResumed(this$0);
      L_1e:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        GistSdk$subscribeToEvents$1$3.emit(p0, p1);
        return GistSdk$subscribeToEvents$1$3.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1 {
    final Flow $this_unsafeTransform$inlined;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2(p0);
        $this_unsafeTransform$inlined.collect(new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2(..), p1);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_10;
        return Flow.collect(..);
      L_10:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2 {
    final FlowCollector $this_unsafeFlow;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        p0.getEvent();
        if (if-eq(LifecycleStateChange.getEvent(..), Lifecycle$Event.ON_RESUME)) goto L_46;
        p0.getEvent();
        if (if-ne(LifecycleStateChange.getEvent(..), Lifecycle$Event.ON_PAUSE)) goto L_4f;
      L_46:
        label = 1;
        $this_unsafeFlow.emit(p0, new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_4f;
        return CoroutineSingletons.d;
      L_4f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2 this$0;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2$1(GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$1$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2 {
    final Flow $this_unsafeTransform$inlined;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2(p0);
        $this_unsafeTransform$inlined.collect(new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2(..), p1);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_10;
        return Flow.collect(..);
      L_10:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2 {
    final FlowCollector $this_unsafeFlow;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        p0.getActivity();
        LifecycleStateChange.getActivity(..).get();
        if (if-eqz(Reference.get(..))) goto L_55;
        p0.getActivity();
        LifecycleStateChange.getActivity(..).get();
        if (if-nez(Reference.get(..))) goto L_55;
        label = 1;
        $this_unsafeFlow.emit(p0, new GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_55;
        return CoroutineSingletons.d;
      L_55:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2 this$0;

    public GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2$1(GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return GistSdk$subscribeToEvents$1$invokeSuspend$$inlined$filter$2$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.SseLifecycleManager$lifecycleObserver$1
// ============================================================
package io.customer.messaginginapp.gist.presentation;

public final class SseLifecycleManager$lifecycleObserver$1 {
    final SseLifecycleManager this$0;

    public SseLifecycleManager$lifecycleObserver$1(SseLifecycleManager p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onStart(ec3 p0) {
        p0.getClass();
        SseLifecycleManager.access$handleForegrounded(this$0);
        return;
    }

    public void onStop(ec3 p0) {
        p0.getClass();
        SseLifecycleManager.access$handleBackgrounded(this$0);
        return;
    }

}

