// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.video (80 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class MediaPlayerThreadOwner {
    public static final int $stable = 0;
    private static final MediaPlayerThreadOwner$Companion Companion = null;
    public static final long DETACH_SURFACE_AWAIT_TIMEOUT_MS = 1000L;
    public static final long POSITION_POLL_INTERVAL_MS = 250L;
    private final Context appContext;
    private Surface currentSurface;
    private boolean looping;
    private final Handler mainHandler;
    private final boolean muteAudio;
    private MediaPlayerThreadOwner$PendingPlaybackState pendingPlaybackState;
    private final AtomicLong playbackCommandId;
    private MediaPlayerThreadOwner$PlaybackSnapshot playbackSnapshot;
    private MediaPlayer player;
    private final Function0 playerFactory;
    private final MediaPlayerThreadOwner$positionTicker$1 positionTicker;
    private boolean positionTickerScheduled;
    private boolean released;
    private final Handler workerHandler;
    private final HandlerThread workerThread;

    static <clinit>() {
        new MediaPlayerThreadOwner$Companion(0);
        Companion = new MediaPlayerThreadOwner$Companion(..);
        $stable = 8;
        return;
    }

    public MediaPlayerThreadOwner(Context p0, boolean p1, Function0 p2) {
        p0.getClass();
        p2.getClass();
        new Object();
        muteAudio = p1;
        playerFactory = p2;
        p0.getApplicationContext();
        appContext = Context.getApplicationContext(..);
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        mainHandler = new Handler(..);
        new HandlerThread("RC-TextureVideoViewPlayer");
        new HandlerThread(..).start();
        workerThread = new HandlerThread(..);
        new HandlerThread(..).getLooper();
        new Handler(HandlerThread.getLooper(..));
        workerHandler = new Handler(..);
        new MediaPlayerThreadOwner$PlaybackSnapshot(0, 0, 0, 0, 0, 31, 0);
        playbackSnapshot = new MediaPlayerThreadOwner$PlaybackSnapshot(..);
        new AtomicLong(0L, p2);
        playbackCommandId = new AtomicLong(..);
        new MediaPlayerThreadOwner$positionTicker$1(new Object(..));
        positionTicker = new MediaPlayerThreadOwner$positionTicker$1(..);
        return;
    }

    public MediaPlayerThreadOwner(Context p0, boolean p1, Function0 p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        new MediaPlayerThreadOwner(p0, p1, MediaPlayerThreadOwner$1.INSTANCE);
        return;
    }

    public static void a(MediaPlayerThreadOwner p0, Surface p1) {
        MediaPlayerThreadOwner.release$lambda$6(p0, p1);
        return;
    }

    public static final void access$clearPendingPlaybackState(MediaPlayerThreadOwner p0, Long p1) {
        p0.clearPendingPlaybackState(p1);
        return;
    }

    public static final MediaPlayer access$ensurePlayer(MediaPlayerThreadOwner p0) {
        p0.ensurePlayer();
        return MediaPlayerThreadOwner.ensurePlayer(..);
    }

    public static final Context access$getAppContext$p(MediaPlayerThreadOwner p0) {
        return appContext;
    }

    public static final Surface access$getCurrentSurface$p(MediaPlayerThreadOwner p0) {
        return currentSurface;
    }

    public static final boolean access$getLooping$p(MediaPlayerThreadOwner p0) {
        return looping;
    }

    public static final Handler access$getMainHandler$p(MediaPlayerThreadOwner p0) {
        return mainHandler;
    }

    public static final boolean access$getMuteAudio$p(MediaPlayerThreadOwner p0) {
        return muteAudio;
    }

    public static final MediaPlayerThreadOwner$PlaybackSnapshot access$getPlaybackSnapshot$p(MediaPlayerThreadOwner p0) {
        return playbackSnapshot;
    }

    public static final MediaPlayer access$getPlayer$p(MediaPlayerThreadOwner p0) {
        return player;
    }

    public static final boolean access$getReleased$p(MediaPlayerThreadOwner p0) {
        return released;
    }

    public static final Handler access$getWorkerHandler$p(MediaPlayerThreadOwner p0) {
        return workerHandler;
    }

    public static final void access$setLooping$p(MediaPlayerThreadOwner p0, boolean p1) {
        looping = p1;
        return;
    }

    public static final void access$setPlaybackSnapshot$p(MediaPlayerThreadOwner p0, MediaPlayerThreadOwner$PlaybackSnapshot p1) {
        playbackSnapshot = p1;
        return;
    }

    public static final void access$setPositionTickerScheduled$p(MediaPlayerThreadOwner p0, boolean p1) {
        positionTickerScheduled = p1;
        return;
    }

    public static final void access$setSurfaceInternal(MediaPlayerThreadOwner p0, Surface p1) {
        p0.setSurfaceInternal(p1);
        return;
    }

    public static final void access$startPositionTicker(MediaPlayerThreadOwner p0) {
        p0.startPositionTicker();
        return;
    }

    public static final void access$stopPositionTicker(MediaPlayerThreadOwner p0) {
        p0.stopPositionTicker();
        return;
    }

    public static void b(MediaPlayerThreadOwner p0, Function0 p1) {
        MediaPlayerThreadOwner.post$lambda$17(p0, p1);
        return;
    }

    public static void c(MediaPlayerThreadOwner p0, Surface p1, CountDownLatch p2) {
        MediaPlayerThreadOwner.clearSurfaceBlocking$lambda$1(p0, p1, p2);
        return;
    }

    private final void clearPendingPlaybackState(Long p0) {
        if (if-nez(pendingPlaybackState)) goto L_5;
      L_5:
        if (if-eqz(p0)) goto L_15;
        pendingPlaybackState.getCommandId();
        p0.longValue();
        if (if-nez(p0)) goto L_14;
      L_14:
        return;
      L_15:
        pendingPlaybackState = 0;
        return;
    }

    public static void clearPendingPlaybackState$default(MediaPlayerThreadOwner p0, Long p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.clearPendingPlaybackState(0);
        return;
    }

    public static void clearSurfaceBlocking$default(MediaPlayerThreadOwner p0, Surface p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.clearSurfaceBlocking(0);
        return;
    }

    private static final void clearSurfaceBlocking$lambda$1(MediaPlayerThreadOwner p0, Surface p1, CountDownLatch p2) {
        p0.detachAndReleaseSurface(p1);
        p2.countDown();
        return;
        p2.countDown();
        throw p0;
    }

    private final void detachAndReleaseSurface(Surface p0) {
        MediaPlayerThreadOwner.setSurfaceInternal(0);
        MediaPlayerThreadOwner.releaseSurface(p0);
        return;
    }

    private final MediaPlayer ensurePlayer() {
        if (if-nez(player)) goto L_51;
        playerFactory.invoke();
        player = Function0.invoke(..);
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this);
        Function0.invoke(..).getAudioSessionId();
      L_17:
      L_1b:
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, 0, 0, MediaPlayer.getAudioSessionId(..), 15, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        if (if-eqz(currentSurface)) goto L_50;
        Function0.invoke(..).setSurface(currentSurface);
        new StringBuilder("Could not attach media surface: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
      L_50:
        return Function0.invoke(..);
      L_51:
        return String.concat(..);
    }

    private final Object getPlayerValue(MediaPlayer p0, Object p1, Function1 p2) {
        p2.invoke(p0);
        return Function1.invoke(..);
        return p1;
    }

    private final long markPendingPlaybackState(boolean p0) {
        playbackCommandId.incrementAndGet();
        new MediaPlayerThreadOwner$PendingPlaybackState(p0, AtomicLong.incrementAndGet(..), v1);
        pendingPlaybackState = new MediaPlayerThreadOwner$PendingPlaybackState(..);
        return AtomicLong.incrementAndGet(..);
    }

    private final void post(Function0 p0) {
        if (if-eqz(released)) goto L_5;
        return;
      L_5:
        new lk2(2);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        workerHandler.post(new lk2(..));
        return;
    }

    private static final void post$lambda$17(MediaPlayerThreadOwner p0, Function0 p1) {
        if (if-nez(released)) goto L_7;
        p1.invoke();
      L_7:
        return;
    }

    public static void release$default(MediaPlayerThreadOwner p0, Surface p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.release(0);
        return;
    }

    private static final void release$lambda$6(MediaPlayerThreadOwner p0, Surface p1) {
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(p0);
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, 0, 0, 0, 22, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(p0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        player = 0;
        currentSurface = 0;
        p0.stopPositionTicker();
        if (if-eqz(player)) goto L_2a;
        player.setSurface(0);
      L_2a:
        p0.releaseSurface(player);
        if (if-eqz(player)) goto L_4e;
        player.release();
        new StringBuilder("Could not release media player: ");
        player.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), player);
      L_4e:
        workerThread.quitSafely();
        return;
      L_54:
        workerThread.quitSafely();
        throw player;
    }

    private final void releaseSurface(Surface p0) {
        if (if-eqz(p0)) goto L_24;
        p0.release();
        return;
        new StringBuilder("Could not release media surface: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), this);
      L_24:
        return;
    }

    private final void safely(Function0 p0, Function1 p1) {
        p0.invoke();
        return;
        p1.invoke(this);
        if (if-eqz(Function1.invoke(..))) goto L_18;
        "TextureVideoView: ".concat(Function1.invoke(..));
        Logger.INSTANCE.e(String.concat(..), this);
      L_18:
        return;
    }

    public static void safely$default(MediaPlayerThreadOwner p0, Function0 p1, Function1 p2, int p3, Object p4) {
        if (if-eqz(p0)) goto L_6;
      L_6:
        p1.invoke();
        return;
        Function1.invoke(p0);
        if (if-eqz(Function1.invoke(..))) goto L_1e;
        "TextureVideoView: ".concat(Function1.invoke(..));
        Logger.INSTANCE.e(String.concat(..), p0);
      L_1e:
        return;
    }

    private final void setSurfaceInternal(Surface p0) {
        currentSurface = p0;
        if (if-nez(player)) goto L_7;
        return;
      L_7:
        player.setSurface(p0);
        return;
        new StringBuilder("Could not set media surface: ");
        player.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), player);
        return;
    }

    private final void startPositionTicker() {
        if (if-eqz(positionTickerScheduled)) goto L_5;
        return;
      L_5:
        positionTickerScheduled = 1;
        workerHandler.post(positionTicker);
        return;
    }

    private final void stopPositionTicker() {
        positionTickerScheduled = 0;
        workerHandler.removeCallbacks(positionTicker);
        return;
    }

    private final void updatePlaybackSnapshot(Function1 p0) {
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this);
        p0.invoke(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..));
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this, Function1.invoke(..));
        return;
    }

    public final void clearSurfaceBlocking(Surface p0) {
        Looper.myLooper();
        workerThread.getLooper();
        Intrinsics.c(Looper.myLooper(..), HandlerThread.getLooper(..));
        if (if-eqz(Intrinsics.c(..))) goto L_14;
        MediaPlayerThreadOwner.detachAndReleaseSurface(p0);
        return;
      L_14:
        new CountDownLatch(1);
        new p3(11);
        e = this;
        i = p0;
        v = new CountDownLatch(..);
        VarHandle.storeStoreFence();
        workerHandler.post(new p3(..));
        if (if-nez(Handler.post(..))) goto L_3d;
        MediaPlayerThreadOwner.releaseSurface(p0);
        Logger.INSTANCE.w("TextureVideoView: Could not post surface detach to worker thread. Released provided surface locally.");
        return;
      L_3d:
        new CountDownLatch(..).await(1000L, new p3(..), TimeUnit.MILLISECONDS);
        if (if-nez(CountDownLatch.await(..))) goto L_4e;
        Logger.INSTANCE.w("TextureVideoView: Timed out waiting for surface detach on worker thread. Surface release will complete asynchronously on the worker thread.");
      L_4e:
        return;
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        Logger.INSTANCE.w("TextureVideoView: Interrupted while waiting for surface detach. Surface release will complete asynchronously on the worker thread.");
        return;
    }

    public final int getAudioSessionId() {
        playbackSnapshot.getAudioSessionId();
        return MediaPlayerThreadOwner$PlaybackSnapshot.getAudioSessionId(..);
    }

    public final int getCurrentPosition() {
        playbackSnapshot.getCurrentPositionMs();
        return MediaPlayerThreadOwner$PlaybackSnapshot.getCurrentPositionMs(..);
    }

    public final int getDuration() {
        playbackSnapshot.getDurationMs();
        return MediaPlayerThreadOwner$PlaybackSnapshot.getDurationMs(..);
    }

    public final boolean isPlaying() {
        if (if-eqz(pendingPlaybackState)) goto L_9;
        pendingPlaybackState.isPlaying();
        return MediaPlayerThreadOwner$PendingPlaybackState.isPlaying(..);
      L_9:
        playbackSnapshot.isPlaying();
        return MediaPlayerThreadOwner$PlaybackSnapshot.isPlaying(..);
    }

    public final void pause() {
        if (if-nez(released)) goto L_1a;
        playbackSnapshot.getPrepared();
        if (if-nez(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_d;
      L_d:
        MediaPlayerThreadOwner.markPendingPlaybackState(0);
        new MediaPlayerThreadOwner$pause$1(this, MediaPlayerThreadOwner.markPendingPlaybackState(..), v1);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$pause$1(..));
      L_1a:
        return;
    }

    public final void prepare(Uri p0, Function2 p1, Function2 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MediaPlayerThreadOwner$prepare$1(this, p0, p1, p2);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$prepare$1(..));
        return;
    }

    public final void release(Surface p0) {
        if (if-eqz(released)) goto L_8;
        MediaPlayerThreadOwner.releaseSurface(p0);
        return;
      L_8:
        released = 1;
        MediaPlayerThreadOwner.clearPendingPlaybackState$default(this, 0, 1, 0);
        new lk2(3);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        workerHandler.post(new lk2(..));
        return;
    }

    public final void seekTo(int p0) {
        new MediaPlayerThreadOwner$seekTo$1(this, p0);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$seekTo$1(..));
        return;
    }

    public final void setLooping(boolean p0) {
        new MediaPlayerThreadOwner$setLooping$1(this, p0);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$setLooping$1(..));
        return;
    }

    public final void setSurface(Surface p0) {
        new MediaPlayerThreadOwner$setSurface$1(this, p0);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$setSurface$1(..));
        return;
    }

    public final void start() {
        if (if-nez(released)) goto L_1a;
        playbackSnapshot.getPrepared();
        if (if-nez(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_d;
      L_d:
        MediaPlayerThreadOwner.markPendingPlaybackState(1);
        new MediaPlayerThreadOwner$start$1(this, MediaPlayerThreadOwner.markPendingPlaybackState(..), v1);
        MediaPlayerThreadOwner.post(new MediaPlayerThreadOwner$start$1(..));
      L_1a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class TextureVideoView extends FrameLayout {
    private Surface attachedSurface;
    private boolean autoStart;
    private MediaController controller;
    private boolean firstFrameRendered;
    private final ViewTreeObserver$OnGlobalLayoutListener layoutListener;
    private final boolean muteAudio;
    private Function0 onReadyCallback;
    private final MediaPlayerThreadOwner playerOwner;
    private int prepareRequestId;
    private boolean prepared;
    private boolean released;
    private boolean resumePlayWhenReady;
    private int resumePosMs;
    private TextureVideoView$ScaleType scaleType;
    private final boolean showControls;
    private final TextureView texture;
    private Uri uri;
    private int videoHeight;
    private int videoWidth;
    private boolean viewTreeObserverListening;

    public TextureVideoView(Context p0, AttributeSet p1, boolean p2, boolean p3) {
        p0.getClass();
        new FrameLayout(p0, p1);
        showControls = p2;
        muteAudio = p3;
        new TextureView(p0);
        texture = new TextureView(..);
        new MediaPlayerThreadOwner(p0, p3, 0, 4, 0);
        playerOwner = new MediaPlayerThreadOwner(..);
        autoStart = 1;
        scaleType = TextureVideoView$ScaleType.FIT;
        new Object();
        d = new FrameLayout(..);
        VarHandle.storeStoreFence();
        layoutListener = new Object(..);
        new FrameLayout(..).setClipToPadding(1);
        new FrameLayout(..).setClipChildren(1);
        new FrameLayout$LayoutParams(-1, -1, 17);
        new FrameLayout(..).addView(new TextureView(..), new FrameLayout$LayoutParams(..));
        new TextureVideoView$1(new FrameLayout(..));
        new TextureView(..).setSurfaceTextureListener(new TextureVideoView$1(..));
        new MediaController(p0);
        new MediaController(..).setMediaPlayer(new FrameLayout(..));
        if (if-eqz(p2)) goto L_59;
        new MediaController(..).setAnchorView(new FrameLayout(..));
        new MediaController(..).setEnabled(1);
      L_59:
        controller = new MediaController(..);
        new Object();
        d = new FrameLayout(..);
        VarHandle.storeStoreFence();
        new FrameLayout(..).setOnClickListener(new Object(..));
        return;
    }

    public TextureVideoView(Context p0, AttributeSet p1, boolean p2, boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new TextureVideoView(p0, 0, p2, p3);
        return;
    }

    public TextureVideoView(Context p0, boolean p1, boolean p2) {
        p0.getClass();
        new TextureVideoView(p0, 0, p1, p2, 2, 0);
        return;
    }

    private static final void _init_$lambda$2(TextureVideoView p0, View p1) {
        if (if-eqz(showControls)) goto L_b;
        if (if-eqz(controller)) goto L_b;
        controller.show();
      L_b:
        return;
    }

    public static void a(TextureVideoView p0, View p1) {
        TextureVideoView._init_$lambda$2(p0, p1);
        return;
    }

    public static final void access$applySizing(TextureVideoView p0) {
        p0.applySizing();
        return;
    }

    public static final Surface access$getAttachedSurface$p(TextureVideoView p0) {
        return attachedSurface;
    }

    public static final boolean access$getAutoStart$p(TextureVideoView p0) {
        return autoStart;
    }

    public static final MediaController access$getController$p(TextureVideoView p0) {
        return controller;
    }

    public static final boolean access$getFirstFrameRendered$p(TextureVideoView p0) {
        return firstFrameRendered;
    }

    public static final ViewTreeObserver$OnGlobalLayoutListener access$getLayoutListener$p(TextureVideoView p0) {
        return layoutListener;
    }

    public static final Function0 access$getOnReadyCallback$p(TextureVideoView p0) {
        return onReadyCallback;
    }

    public static final MediaPlayerThreadOwner access$getPlayerOwner$p(TextureVideoView p0) {
        return playerOwner;
    }

    public static final int access$getPrepareRequestId$p(TextureVideoView p0) {
        return prepareRequestId;
    }

    public static final boolean access$getPrepared$p(TextureVideoView p0) {
        return prepared;
    }

    public static final boolean access$getReleased$p(TextureVideoView p0) {
        return released;
    }

    public static final boolean access$getResumePlayWhenReady$p(TextureVideoView p0) {
        return resumePlayWhenReady;
    }

    public static final int access$getResumePosMs$p(TextureVideoView p0) {
        return resumePosMs;
    }

    public static final boolean access$getShowControls$p(TextureVideoView p0) {
        return showControls;
    }

    public static final boolean access$getViewTreeObserverListening$p(TextureVideoView p0) {
        return viewTreeObserverListening;
    }

    public static final void access$prepareIfNeeded(TextureVideoView p0) {
        p0.prepareIfNeeded();
        return;
    }

    public static final void access$safeSeekTo(TextureVideoView p0, int p1) {
        p0.safeSeekTo(p1);
        return;
    }

    public static final void access$setAttachedSurface$p(TextureVideoView p0, Surface p1) {
        attachedSurface = p1;
        return;
    }

    public static final void access$setFirstFrameRendered$p(TextureVideoView p0, boolean p1) {
        firstFrameRendered = p1;
        return;
    }

    public static final void access$setPrepared$p(TextureVideoView p0, boolean p1) {
        prepared = p1;
        return;
    }

    public static final void access$setResumePlayWhenReady$p(TextureVideoView p0, boolean p1) {
        resumePlayWhenReady = p1;
        return;
    }

    public static final void access$setResumePosMs$p(TextureVideoView p0, int p1) {
        resumePosMs = p1;
        return;
    }

    public static final void access$setVideoHeight$p(TextureVideoView p0, int p1) {
        videoHeight = p1;
        return;
    }

    public static final void access$setVideoWidth$p(TextureVideoView p0, int p1) {
        videoWidth = p1;
        return;
    }

    public static final void access$setViewTreeObserverListening$p(TextureVideoView p0, boolean p1) {
        viewTreeObserverListening = p1;
        return;
    }

    public static final Surface access$takeAttachedSurface(TextureVideoView p0) {
        p0.takeAttachedSurface();
        return TextureVideoView.takeAttachedSurface(..);
    }

    private final void applySizing() {
        if (if-nez(released)) goto L_79;
        View.getWidth();
        if (if-eqz(View.getWidth(..))) goto L_79;
        View.getHeight();
        if (if-eqz(View.getHeight(..))) goto L_79;
        if (if-eqz(videoWidth)) goto L_79;
        if (if-nez(videoHeight)) goto L_19;
      L_19:
        View.getWidth();
        View.getHeight();
        texture.getLayoutParams();
        View.getLayoutParams(..).getClass();
        if (if-ne(scaleType, TextureVideoView$ScaleType.FIT)) goto L_4f;
        if (if-lez(v4)) goto L_48;
        width = View.getWidth(..);
        height = View.getWidth(..);
      L_48:
        height = View.getHeight(..);
        width = View.getWidth(..);
      L_4f:
        if (if-lez(v4)) goto L_5a;
        height = View.getHeight(..);
        width = View.getWidth(..);
      L_5a:
        width = View.getWidth(..);
        height = View.getWidth(..);
      L_60:
        gravity = 17;
        texture.setLayoutParams(View.getLayoutParams(..));
        texture.setVisibility(0);
        texture.setAlpha(1.0f);
        View.invalidate();
      L_79:
        return;
    }

    public static void b(TextureVideoView p0) {
        TextureVideoView.layoutListener$lambda$0(p0);
        return;
    }

    private static final void layoutListener$lambda$0(TextureVideoView p0) {
        p0.applySizing();
        return;
    }

    private final void prepareIfNeeded() {
        if (if-eqz(released)) goto L_5;
      L_5:
        if (if-nez(uri)) goto L_a;
      L_9:
        return;
      L_a:
        prepareRequestId = prepareRequestId;
        prepared = 0;
        new TextureVideoView$prepareIfNeeded$1(this, prepareRequestId);
        new TextureVideoView$prepareIfNeeded$2(this, prepareRequestId);
        playerOwner.prepare(uri, new TextureVideoView$prepareIfNeeded$1(..), new TextureVideoView$prepareIfNeeded$2(..));
        return;
    }

    private final void safeSeekTo(int p0) {
        if (if-eqz(prepared)) goto L_b;
        if (if-lez(p0)) goto L_b;
        playerOwner.seekTo(p0);
      L_b:
        return;
    }

    private final Surface takeAttachedSurface() {
        attachedSurface = 0;
        return attachedSurface;
    }

    public boolean canPause() {
        return 1;
    }

    public boolean canSeekBackward() {
        return 1;
    }

    public boolean canSeekForward() {
        return 1;
    }

    public int getAudioSessionId() {
        playerOwner.getAudioSessionId();
        return MediaPlayerThreadOwner.getAudioSessionId(..);
    }

    public int getBufferPercentage() {
        return 0;
    }

    public int getCurrentPosition() {
        if (if-eqz(prepared)) goto L_f;
        if (if-nez(released)) goto L_f;
        playerOwner.getCurrentPosition();
        return MediaPlayerThreadOwner.getCurrentPosition(..);
      L_f:
        return resumePosMs;
    }

    public int getDuration() {
        if (if-eqz(prepared)) goto L_f;
        if (if-nez(released)) goto L_f;
        playerOwner.getDuration();
        return MediaPlayerThreadOwner.getDuration(..);
      L_f:
        return 0;
    }

    public final TextureVideoView$PlaybackState getPlaybackState() {
        if (if-eqz(prepared)) goto L_b;
        playerOwner.getCurrentPosition();
      L_b:
      L_d:
        if (if-eqz(prepared)) goto L_18;
        playerOwner.isPlaying();
      L_18:
      L_1a:
        new TextureVideoView$PlaybackState(resumePosMs, resumePlayWhenReady);
        return new TextureVideoView$PlaybackState(..);
    }

    public boolean isPlaying() {
        if (if-eqz(prepared)) goto L_12;
        if (if-nez(released)) goto L_12;
        playerOwner.isPlaying();
        if (if-eqz(MediaPlayerThreadOwner.isPlaying(..))) goto L_12;
        return 1;
      L_12:
        return 0;
    }

    public void onDetachedFromWindow() {
        View.onDetachedFromWindow();
        TextureVideoView.release();
        return;
    }

    public void pause() {
        if (if-eqz(prepared)) goto L_d;
        if (if-nez(released)) goto L_d;
        playerOwner.pause();
      L_d:
        return;
    }

    public final void release() {
        if (if-eqz(released)) goto L_5;
      L_5:
        released = 1;
        prepared = 0;
        prepareRequestId = prepareRequestId;
        if (if-eqz(controller)) goto L_17;
        controller.hide();
      L_17:
        controller = 0;
        TextureVideoView.takeAttachedSurface();
        playerOwner.release(TextureVideoView.takeAttachedSurface(..));
        if (if-eqz(viewTreeObserverListening)) goto L_32;
        View.getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnGlobalLayoutListener(layoutListener);
        viewTreeObserverListening = 0;
      L_32:
        return;
    }

    public void seekTo(int p0) {
        resumePosMs = p0;
        TextureVideoView.safeSeekTo(p0);
        return;
    }

    public final void setAutoStart(boolean p0) {
        autoStart = p0;
        return;
    }

    public final void setLooping(boolean p0) {
        if (if-nez(released)) goto L_9;
        playerOwner.setLooping(p0);
      L_9:
        return;
    }

    public final void setOnReadyCallback(Function0 p0) {
        onReadyCallback = p0;
        if (if-eqz(firstFrameRendered)) goto L_b;
        if (if-eqz(p0)) goto L_b;
        p0.invoke();
      L_b:
        return;
    }

    public final void setPlaybackState(TextureVideoView$PlaybackState p0) {
        p0.getClass();
        p0.getPositionMs();
        resumePosMs = TextureVideoView$PlaybackState.getPositionMs(..);
        p0.getPlayWhenReady();
        resumePlayWhenReady = TextureVideoView$PlaybackState.getPlayWhenReady(..);
        if (if-eqz(prepared)) goto L_23;
        TextureVideoView.safeSeekTo(resumePosMs);
        if (if-eqz(resumePlayWhenReady)) goto L_20;
        TextureVideoView.start();
        return;
      L_20:
        TextureVideoView.pause();
      L_23:
        return;
    }

    public final void setScaleType(TextureVideoView$ScaleType p0) {
        p0.getClass();
        scaleType = p0;
        TextureVideoView.applySizing();
        return;
    }

    public final void setVideoURI(Uri p0) {
        p0.getClass();
        uri = p0;
        prepared = 0;
        firstFrameRendered = 0;
        if (if-nez(resumePosMs)) goto L_12;
        resumePlayWhenReady = autoStart;
      L_12:
        texture.isAvailable();
        if (if-eqz(TextureView.isAvailable(..))) goto L_21;
        if (if-nez(released)) goto L_21;
        TextureVideoView.prepareIfNeeded();
      L_21:
        return;
    }

    public void start() {
        if (if-eqz(prepared)) goto L_d;
        if (if-nez(released)) goto L_d;
        playerOwner.start();
      L_d:
        return;
    }

    public final void startIfNeeded() {
        if (if-eqz(prepared)) goto L_17;
        if (if-nez(released)) goto L_17;
        playerOwner.isPlaying();
        if (if-nez(MediaPlayerThreadOwner.isPlaying(..))) goto L_17;
        if (if-eqz(autoStart)) goto L_17;
        TextureVideoView.start();
      L_17:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoComponentState {
    public static final int $stable = 8;
    private final zt5 aspectRatio$delegate;
    private final zt5 border$delegate;
    private final zt5 contentScale$delegate;
    private final Function0 customVariablesProvider;
    private final uy3 darkMode$delegate;
    private final uy3 density$delegate;
    private final zt5 fallbackAspectRatio$delegate;
    private final zt5 fallbackImageUrls$delegate;
    private final zt5 fallbackUrls$delegate;
    private final zt5 imageAspectRatio$delegate;
    private final uy3 layoutDirection$delegate;
    private final Function0 localeProvider;
    private final zt5 margin$delegate;
    private final zt5 marginAdjustedAspectRatio$delegate;
    private final zt5 overlay$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 shadow$delegate;
    private final zt5 shape$delegate;
    private final zt5 size$delegate;
    private final zt5 sizePlusMargin$delegate;
    private final VideoComponentStyle style;
    private final zt5 themeVideoUrls$delegate;
    private final zt5 videoAspectRatio$delegate;
    private final zt5 videoUrls$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public VideoComponentState(xu6 p0, c81 p1, boolean p2, LayoutDirection p3, VideoComponentStyle p4, Function0 p5, Function0 p6, Function0 p7, Function0 p8, Function0 p9) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        new Object();
        style = p4;
        localeProvider = p5;
        selectedPackageInfoProvider = p6;
        selectedTabIndexProvider = p7;
        selectedOfferEligibilityProvider = p8;
        customVariablesProvider = p9;
        h.g(p0);
        windowSize$delegate = h.g(..);
        h.g(p1);
        density$delegate = h.g(..);
        Boolean.valueOf(p2);
        h.g(Boolean.valueOf(..));
        darkMode$delegate = h.g(..);
        h.g(p3);
        layoutDirection$delegate = h.g(..);
        new PackageAwareDelegate(p4, p6, p7, p8);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new VideoComponentState$presentedPartial$2(new Object(..));
        h.e(new VideoComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new VideoComponentState$themeVideoUrls$2(new Object(..));
        h.e(new VideoComponentState$themeVideoUrls$2(..));
        themeVideoUrls$delegate = h.e(..);
        new VideoComponentState$fallbackImageUrls$2(new Object(..));
        h.e(new VideoComponentState$fallbackImageUrls$2(..));
        fallbackImageUrls$delegate = h.e(..);
        new VideoComponentState$visible$2(new Object(..));
        h.e(new VideoComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new VideoComponentState$videoUrls$2(new Object(..));
        h.e(new VideoComponentState$videoUrls$2(..));
        videoUrls$delegate = h.e(..);
        new VideoComponentState$fallbackUrls$2(new Object(..));
        h.e(new VideoComponentState$fallbackUrls$2(..));
        fallbackUrls$delegate = h.e(..);
        new VideoComponentState$imageAspectRatio$2(new Object(..));
        h.e(new VideoComponentState$imageAspectRatio$2(..));
        imageAspectRatio$delegate = h.e(..);
        new VideoComponentState$videoAspectRatio$2(new Object(..));
        h.e(new VideoComponentState$videoAspectRatio$2(..));
        videoAspectRatio$delegate = h.e(..);
        new VideoComponentState$size$2(new Object(..));
        h.e(new VideoComponentState$size$2(..));
        size$delegate = h.e(..);
        new VideoComponentState$aspectRatio$2(new Object(..));
        h.e(new VideoComponentState$aspectRatio$2(..));
        aspectRatio$delegate = h.e(..);
        new VideoComponentState$fallbackAspectRatio$2(new Object(..));
        h.e(new VideoComponentState$fallbackAspectRatio$2(..));
        fallbackAspectRatio$delegate = h.e(..);
        new VideoComponentState$padding$2(new Object(..));
        h.e(new VideoComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new VideoComponentState$margin$2(new Object(..));
        h.e(new VideoComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new VideoComponentState$sizePlusMargin$2(new Object(..));
        h.e(new VideoComponentState$sizePlusMargin$2(..));
        sizePlusMargin$delegate = h.e(..);
        new VideoComponentState$marginAdjustedAspectRatio$2(new Object(..));
        h.e(new VideoComponentState$marginAdjustedAspectRatio$2(..));
        marginAdjustedAspectRatio$delegate = h.e(..);
        new VideoComponentState$shape$2(new Object(..));
        h.e(new VideoComponentState$shape$2(..));
        shape$delegate = h.e(..);
        new VideoComponentState$border$2(new Object(..));
        h.e(new VideoComponentState$border$2(..));
        border$delegate = h.e(..);
        new VideoComponentState$shadow$2(new Object(..));
        h.e(new VideoComponentState$shadow$2(..));
        shadow$delegate = h.e(..);
        new VideoComponentState$overlay$2(new Object(..));
        h.e(new VideoComponentState$overlay$2(..));
        overlay$delegate = h.e(..);
        new VideoComponentState$contentScale$2(new Object(..));
        h.e(new VideoComponentState$contentScale$2(..));
        contentScale$delegate = h.e(..);
        return;
    }

    public VideoComponentState(xu6 p0, c81 p1, boolean p2, LayoutDirection p3, VideoComponentStyle p4, Function0 p5, Function0 p6, Function0 p7, Function0 p8, Function0 p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p10)) goto L_1a;
      L_9:
      L_1a:
      L_1d:
        new VideoComponentState(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static final Size access$adjustForVideo(VideoComponentState p0, Size p1, VideoUrls p2, c81 p3) {
        p0.adjustForVideo(p1, p2, p3);
        return VideoComponentState.adjustForVideo(..);
    }

    public static final Function0 access$getCustomVariablesProvider$p(VideoComponentState p0) {
        return customVariablesProvider;
    }

    public static final boolean access$getDarkMode(VideoComponentState p0) {
        p0.getDarkMode();
        return VideoComponentState.getDarkMode(..);
    }

    public static final c81 access$getDensity(VideoComponentState p0) {
        p0.getDensity();
        return VideoComponentState.getDensity(..);
    }

    public static final ThemeImageUrls access$getFallbackImageUrls(VideoComponentState p0) {
        p0.getFallbackImageUrls();
        return VideoComponentState.getFallbackImageUrls(..);
    }

    public static final Float access$getImageAspectRatio(VideoComponentState p0) {
        p0.getImageAspectRatio();
        return VideoComponentState.getImageAspectRatio(..);
    }

    public static final LayoutDirection access$getLayoutDirection(VideoComponentState p0) {
        p0.getLayoutDirection();
        return VideoComponentState.getLayoutDirection(..);
    }

    public static final Function0 access$getLocaleProvider$p(VideoComponentState p0) {
        return localeProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(VideoComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedVideoPartial access$getPresentedPartial(VideoComponentState p0) {
        p0.getPresentedPartial();
        return VideoComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(VideoComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final VideoComponentStyle access$getStyle$p(VideoComponentState p0) {
        return style;
    }

    public static final ThemeVideoUrls access$getThemeVideoUrls(VideoComponentState p0) {
        p0.getThemeVideoUrls();
        return VideoComponentState.getThemeVideoUrls(..);
    }

    public static final float access$getVideoAspectRatio(VideoComponentState p0) {
        p0.getVideoAspectRatio();
        return VideoComponentState.getVideoAspectRatio(..);
    }

    public static final xu6 access$getWindowSize(VideoComponentState p0) {
        p0.getWindowSize();
        return VideoComponentState.getWindowSize(..);
    }

    private final SizeConstraint adjustDimension-yOCu0fQ(SizeConstraint p0, SizeConstraint p1, int p2, int p3, c81 p4) {
        if (if-eqz(this)) goto L_46;
        if (if-eqz(this)) goto L_18;
        p4.b0(p2);
        ba4.g(c81.b0(..), p0);
        new SizeConstraint$Fixed(ba4.g(..), 0);
        return new SizeConstraint$Fixed(..);
      L_18:
        if (if-eqz(ba4.g(..))) goto L_1d;
        return new SizeConstraint$Fixed(..);
      L_1d:
        if (if-eqz(ba4.g(..))) goto L_42;
        p4.b0(p3);
        p1.getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        p4.c0(ba4.s(..));
        ba4.g(c81.c0(..), ba4.s(..));
        new SizeConstraint$Fixed(ba4.g(..), 0);
        return new SizeConstraint$Fixed(..);
      L_42:
        ra0.d();
        return 0;
      L_46:
        if (if-eqz(ba4.g(..))) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(1)) goto L_51;
        return new SizeConstraint$Fixed(..);
      L_51:
        ra0.d();
        return 0;
    }

    private final Size adjustForVideo(Size p0, VideoUrls p1, c81 p2) {
        p0.getWidth();
        p0.getHeight();
        p1.getWidth-pVg5ArA();
        p1.getHeight-pVg5ArA();
        VideoComponentState.adjustDimension-yOCu0fQ(Size.getWidth(..), Size.getHeight(..), VideoUrls.getWidth-pVg5ArA(..), VideoUrls.getHeight-pVg5ArA(..), p2);
        p0.getHeight();
        p0.getWidth();
        p1.getHeight-pVg5ArA();
        p1.getWidth-pVg5ArA();
        VideoComponentState.adjustDimension-yOCu0fQ(Size.getHeight(..), Size.getWidth(..), VideoUrls.getHeight-pVg5ArA(..), VideoUrls.getWidth-pVg5ArA(..), p2);
        new Size(VideoComponentState.adjustDimension-yOCu0fQ(..), VideoComponentState.adjustDimension-yOCu0fQ(..));
        return new Size(..);
    }

    private final boolean getDarkMode() {
        darkMode$delegate.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private final c81 getDensity() {
        density$delegate.getValue();
        return zt5.getValue(..);
    }

    private final ThemeImageUrls getFallbackImageUrls() {
        fallbackImageUrls$delegate.getValue();
        return zt5.getValue(..);
    }

    private final Float getImageAspectRatio() {
        imageAspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    private final LayoutDirection getLayoutDirection() {
        layoutDirection$delegate.getValue();
        return zt5.getValue(..);
    }

    private final PresentedVideoPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final ThemeVideoUrls getThemeVideoUrls() {
        themeVideoUrls$delegate.getValue();
        return zt5.getValue(..);
    }

    private final float getVideoAspectRatio() {
        zt5.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setDarkMode(boolean p0) {
        Boolean.valueOf(p0);
        darkMode$delegate.setValue(Boolean.valueOf(..));
        return;
    }

    private final void setDensity(c81 p0) {
        density$delegate.setValue(p0);
        return;
    }

    private final void setLayoutDirection(LayoutDirection p0) {
        layoutDirection$delegate.setValue(p0);
        return;
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(VideoComponentState p0, xu6 p1, c81 p2, Boolean p3, LayoutDirection p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p5)) goto L_15;
      L_15:
        p0.update(0, 0, 0, 0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(style, style);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(localeProvider, localeProvider);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(selectedPackageInfoProvider, selectedPackageInfoProvider);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(selectedTabIndexProvider, selectedTabIndexProvider);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(selectedOfferEligibilityProvider, selectedOfferEligibilityProvider);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(customVariablesProvider, customVariablesProvider);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final AspectRatio getAspectRatio() {
        aspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BorderStyles getBorder() {
        border$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ku0 getContentScale() {
        contentScale$delegate.getValue();
        return zt5.getValue(..);
    }

    public final AspectRatio getFallbackAspectRatio() {
        fallbackAspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ImageUrls getFallbackUrls() {
        fallbackUrls$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final AspectRatio getMarginAdjustedAspectRatio() {
        marginAdjustedAspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ColorStyles getOverlay() {
        overlay$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getPadding() {
        padding$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ShadowStyles getShadow() {
        shadow$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ek5 getShape() {
        shape$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Size getSize() {
        size$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Size getSizePlusMargin() {
        sizePlusMargin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final VideoUrls getVideoUrls() {
        zt5.getValue();
        return zt5.getValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public int hashCode() {
        style.hashCode();
        localeProvider.hashCode();
        selectedPackageInfoProvider.hashCode();
        selectedTabIndexProvider.hashCode();
        selectedOfferEligibilityProvider.hashCode();
        customVariablesProvider.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VideoComponentState(style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(", localeProvider=");
        new StringBuilder(..).append(localeProvider);
        new StringBuilder(..).append(", selectedPackageInfoProvider=");
        new StringBuilder(..).append(selectedPackageInfoProvider);
        new StringBuilder(..).append(", selectedTabIndexProvider=");
        new StringBuilder(..).append(selectedTabIndexProvider);
        new StringBuilder(..).append(", selectedOfferEligibilityProvider=");
        new StringBuilder(..).append(selectedOfferEligibilityProvider);
        new StringBuilder(..).append(", customVariablesProvider=");
        new StringBuilder(..).append(customVariablesProvider);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void update(xu6 p0, c81 p1, Boolean p2, LayoutDirection p3) {
        if (if-eqz(p0)) goto L_5;
        VideoComponentState.setWindowSize(p0);
      L_5:
        if (if-eqz(p1)) goto L_a;
        VideoComponentState.setDensity(p1);
      L_a:
        if (if-eqz(p2)) goto L_13;
        p2.booleanValue();
        VideoComponentState.setDarkMode(Boolean.booleanValue(..));
      L_13:
        if (if-eqz(p3)) goto L_18;
        VideoComponentState.setLayoutDirection(p3);
      L_18:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoComponentStateKt {
    public static final VideoComponentState rememberUpdatedVideoComponentState(VideoComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-374173384);
        p2.e0(-904430054);
        if (if-le(-904430054, 32)) goto L_25;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_29;
      L_25:
        if (if-ne(gp0.f(..), 32)) goto L_2b;
      L_29:
      L_2b:
      L_2c:
        p2.Q();
        if (if-nez(0)) goto L_36;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3e;
      L_36:
        new VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1(p1);
        p2.o0(new VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(-904428153);
        if (if-le(-904430054, 32)) goto L_51;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_55;
      L_51:
        if (if-ne(gp0.f(..), 32)) goto L_57;
      L_55:
      L_57:
      L_58:
        p2.Q();
        if (if-nez(0)) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_60:
        new VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1(p1);
        p2.o0(new VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(-904425948);
        if (if-le(-904430054, 32)) goto L_7c;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_80;
      L_7c:
        if (if-ne(gp0.f(..), 32)) goto L_82;
      L_80:
      L_82:
      L_83:
        p2.Q();
        if (if-nez(0)) goto L_8b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_93;
      L_8b:
        new VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1(p1);
        p2.o0(new VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(-904423572);
        if (if-le(-904430054, 32)) goto L_a6;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_aa;
      L_a6:
        if (if-ne(gp0.f(..), 32)) goto L_ac;
      L_aa:
      L_ac:
      L_ad:
        p2.Q();
        if (if-nez(0)) goto L_b5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bd;
      L_b5:
        new VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1(p1);
        p2.o0(new VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(-904421239);
        if (if-le(-904430054, 32)) goto L_d0;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_d6;
      L_d0:
        if (if-ne(gp0.f(..), 32)) goto L_d5;
      L_d5:
      L_d6:
        p2.Q();
        if (if-nez(0)) goto L_de;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e6;
      L_de:
        new VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1(p1);
        p2.o0(new VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1(..));
      L_e6:
        p2.q(0);
        VideoComponentStateKt.rememberUpdatedVideoComponentState(p0, new VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1(..), new VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1(..), new VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1(..), new VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1(..), new VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1(..), p2, p1);
        p2.q(0);
        return VideoComponentStateKt.rememberUpdatedVideoComponentState(..);
    }

    private static final VideoComponentState rememberUpdatedVideoComponentState(VideoComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, yo0 p6, int p7) {
        p6.e0(-673938114);
        nf4.j(0, p6);
        a.a();
        p6.j(m.h);
        ls2.z(p6);
        p6.j(m.n);
        p6.e0(-904396879);
        if (if-le(-904396879, 4)) goto L_3e;
        p6.f(p0);
        if (if-nez(gp0.f(..))) goto L_42;
      L_3e:
        if (if-ne(gp0.f(..), 4)) goto L_44;
      L_42:
      L_44:
      L_45:
        p6.Q();
        if (if-nez(0)) goto L_4f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_61;
      L_4f:
        new VideoComponentState(wu6.a(..), gp0.j(..), ls2.z(..), gp0.j(..), p0, p1, p2, p3, p4, p5);
        p6.o0(new VideoComponentState(..));
      L_61:
        p6.q(0);
        Boolean.valueOf(ls2.z(..));
        new VideoComponentState(..).update(wu6.a(..), gp0.j(..), Boolean.valueOf(..), gp0.j(..));
        p6.q(0);
        return new VideoComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoComponentViewKt {
    public static final void VideoComponentView(VideoComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, FileRepository p3, yo0 p4, int p5, int p6) {
        p0.getClass();
        p1.getClass();
        p4.g0(674356826);
        if (if-eqz(674356826)) goto L_1d;
      L_1d:
        if (if-nez(674356826)) goto L_2c;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_29;
      L_29:
      L_2a:
      L_2c:
      L_2d:
        if (if-eqz(v4)) goto L_34;
      L_34:
        if (if-nez(v4)) goto L_44;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_41;
      L_41:
      L_43:
      L_44:
        if (if-eqz(16)) goto L_4d;
      L_4a:
      L_4d:
        if (if-nez(p2)) goto L_4a;
        p4.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5c;
      L_5c:
      L_5e:
      L_5f:
        if (if-nez(128)) goto L_78;
        if (if-nez(128)) goto L_72;
        p4.h(p3);
        if (if-eqz(gp0.h(..))) goto L_74;
      L_72:
      L_74:
      L_76:
      L_78:
      L_7a:
        if (if-ne(1024, 1170)) goto L_8e;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_87;
      L_87:
        p4.Y();
      L_8e:
        p4.a0();
        if (if-eqz(gp0.F(..))) goto L_ab;
        p4.C();
        if (if-eqz(gp0.C(..))) goto L_9e;
      L_9e:
        p4.Y();
        if (if-eqz(p3)) goto L_a7;
      L_a7:
      L_ab:
        if (if-eqz(p2)) goto L_ae;
      L_ae:
        if (if-eqz(p2)) goto L_a7;
        Purchases.Companion.getSharedInstance();
        Purchases.getFileRepository();
      L_c2:
        p4.r();
        VideoComponentStateKt.rememberUpdatedVideoComponentState(p0, p1, p4, xu3.d);
        VideoComponentState.getVisible();
        if (if-eqz(VideoComponentState.getVisible(..))) goto L_397;
        VideoComponentState.getOverlay();
        p4.e0(-2077056168);
        if (if-nez(VideoComponentState.getOverlay(..))) goto L_e2;
      L_e2:
        ColorStyleKt.getForCurrentTheme(0, p4, 0);
      L_e6:
        p4.q(0);
        VideoComponentState.getBorder();
        p4.e0(-2077054191);
        if (if-nez(VideoComponentState.getBorder(..))) goto L_f7;
      L_f7:
        BorderStyleKt.rememberBorderStyle(0, p4, 0);
      L_fb:
        p4.q(0);
        VideoComponentState.getShadow();
        p4.e0(-2077051439);
        if (if-nez(VideoComponentState.getShadow(..))) goto L_10c;
      L_10c:
        ShadowStyleKt.rememberShadowStyle(0, p4, 0);
      L_110:
        p4.q(0);
        VideoComponentState.getShape();
        p4.e0(-2077049187);
        p4.f(VideoComponentState.getShape(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_12b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_137;
      L_12b:
        new VideoComponentViewKt$VideoComponentView$composeShape$2$1(VideoComponentStateKt.rememberUpdatedVideoComponentState(..));
        h.e(new VideoComponentViewKt$VideoComponentView$composeShape$2$1(..));
        p4.o0(h.e(..));
      L_137:
        sx2.g(-2077045685, p4, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_14b;
        h.g(Boolean.FALSE);
        p4.o0(h.g(..));
      L_14b:
        p4.q(0);
        VideoComponentViewKt.VideoComponentView$lambda$5(h.g(..));
        p4.e0(-2077043722);
        p4.g(VideoComponentViewKt.VideoComponentView$lambda$5(..));
        p4.Q();
        if (if-nez(gp0.g(..))) goto L_166;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_16f;
      L_166:
        h.g(Boolean.FALSE);
        p4.o0(h.g(..));
      L_16f:
        p4.q(0);
        p4.j(g.f);
        p0.getFallbackSources();
        p4.e0(-2077037041);
        p4.f(VideoComponentStyle.getFallbackSources(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_194;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1e1;
      L_194:
        p0.getFallbackSources();
        if (if-eqz(VideoComponentStyle.getFallbackSources(..))) goto L_1dd;
        p0.getVisible();
        p0.getSize();
        new gd4(0, 0, 0, 0);
        new gd4(0, 0, 0, 0);
        p0.getOverlay();
        p0.getContentScale();
        p0.getRcPackage();
        p0.getTabIndex();
        p0.getIgnoreTopWindowInsets();
        new ImageComponentStyle(VideoComponentStyle.getFallbackSources(..), VideoComponentStyle.getVisible(..), VideoComponentStyle.getSize(..), new gd4(..), new gd4(..), 0, 0, 0, VideoComponentStyle.getOverlay(..), VideoComponentStyle.getContentScale(..), VideoComponentStyle.getRcPackage(..), 0, VideoComponentStyle.getTabIndex(..), 0, EmptyList.d);
      L_1dd:
      L_1de:
        p4.o0(0);
      L_1e1:
        p4.q(0);
        p4.e0(-2077008371);
        VideoComponentViewKt.VideoComponentView$lambda$5(h.g(..));
        if (if-eqz(VideoComponentViewKt.VideoComponentView$lambda$5(..))) goto L_201;
        VideoComponentState.getVideoUrls();
        VideoComponentViewKt.rememberVideoContentState(VideoComponentState.getVideoUrls(..), Purchases.getFileRepository(..), p4, p3);
      L_1ff:
      L_201:
      L_203:
        p4.q(0);
        VideoComponentState.getSizePlusMargin();
        SizeKt.size$default(xu3.d, VideoComponentState.getSizePlusMargin(..), 0, 0, 6, 0);
        VideoComponentState.getMarginAdjustedAspectRatio();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), VideoComponentState.getMarginAdjustedAspectRatio(..), VideoComponentViewKt$VideoComponentView$1.INSTANCE);
        VideoComponentState.getMargin();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), VideoComponentState.getMargin(..));
        p4.e0(-2076995451);
        p4.f(h.e(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_245;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_24d;
      L_245:
        new VideoComponentViewKt$VideoComponentView$2$1(h.e(..));
        p4.o0(new VideoComponentViewKt$VideoComponentView$2$1(..));
      L_24d:
        p4.q(0);
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), ShadowStyleKt.rememberShadowStyle(..), new VideoComponentViewKt$VideoComponentView$2$1(..));
        VideoComponentViewKt.VideoComponentView$lambda$3(h.e(..));
        nx3.w(ModifierExtensionsKt.applyIfNotNull(..), VideoComponentViewKt.VideoComponentView$lambda$3(..));
        p4.e0(-2076991913);
        p4.f(h.e(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_271;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_279;
      L_271:
        new VideoComponentViewKt$VideoComponentView$3$1(h.e(..));
        p4.o0(new VideoComponentViewKt$VideoComponentView$3$1(..));
      L_279:
        p4.q(0);
        ModifierExtensionsKt.applyIfNotNull(nx3.w(..), BorderStyleKt.rememberBorderStyle(..), new VideoComponentViewKt$VideoComponentView$3$1(..));
        p4.e0(-2076989099);
        p4.h(gp0.j(..));
        p4.Q();
        if (if-nez(gp0.h(..))) goto L_295;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_29d;
      L_295:
        new VideoComponentViewKt$VideoComponentView$4$1(gp0.j(..), h.g(..));
        p4.o0(new VideoComponentViewKt$VideoComponentView$4$1(..));
      L_29d:
        p4.q(0);
        zx6.M(ModifierExtensionsKt.applyIfNotNull(..), new VideoComponentViewKt$VideoComponentView$4$1(..));
        x40.d(g26.v, 0);
        np3.F(p4);
        p4.l();
        b.d(p4, zx6.M(..));
        Object.getClass();
        p4.i0();
        if (if-eqz(S)) goto L_2cb;
        p4.k(d.b);
      L_2cb:
        p4.r0();
      L_2ce:
        ha4.z(p4, x40.d(..), d.g);
        ha4.z(p4, gp0.l(..), d.f);
        if (if-nez(S)) goto L_2ec;
        p4.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_2ef;
      L_2ec:
        g.s(np3.F(..), p4, np3.F(..), d.j);
      L_2ef:
        ha4.z(p4, b.d(..), d.d);
        p4.e0(-1204771987);
        VideoComponentViewKt.VideoComponentView$lambda$5(h.g(..));
        if (if-eqz(VideoComponentViewKt.VideoComponentView$lambda$5(..))) goto L_372;
        if (if-eqz(0)) goto L_372;
        0.toString();
        URI.toString(..).getClass();
        VideoComponentState.getSize();
        SizeKt.size$default(xu3.d, VideoComponentState.getSize(..), 0, 0, 6, 0);
        VideoComponentState.getAspectRatio();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), VideoComponentState.getAspectRatio(..), VideoComponentViewKt$VideoComponentView$5$1.INSTANCE);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), ColorStyleKt.getForCurrentTheme(..), VideoComponentViewKt$VideoComponentView$5$2.INSTANCE);
        VideoComponentState.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), VideoComponentState.getPadding(..));
        p0.getShowControls();
        p0.getAutoplay();
        p0.getLoop();
        p0.getMuteAudio();
        p0.getContentScale();
        p4.e0(-1204750723);
        p4.f(h.g(..));
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_357;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_35f;
      L_357:
        new VideoComponentViewKt$VideoComponentView$5$3$1(h.g(..));
        p4.o0(new VideoComponentViewKt$VideoComponentView$5$3$1(..));
      L_35f:
        p4.q(0);
        VideoViewKt.VideoView(URI.toString(..), qa7.P(..), VideoComponentStyle.getShowControls(..), VideoComponentStyle.getAutoplay(..), VideoComponentStyle.getLoop(..), VideoComponentStyle.getMuteAudio(..), VideoComponentStyle.getContentScale(..), new VideoComponentViewKt$VideoComponentView$5$3$1(..), p4, 0, 0);
      L_372:
      L_374:
        p4.q(0);
        p4.e0(-1204746054);
        if (if-eqz(0)) goto L_38f;
        VideoComponentViewKt.VideoComponentView$lambda$8(h.g(..));
        if (if-nez(VideoComponentViewKt.VideoComponentView$lambda$8(..))) goto L_38f;
        ImageComponentViewKt.ImageComponentView(0, p1, 0, p4, v19, 4);
      L_38f:
        p4.q(0);
        p4.q(1);
      L_397:
      L_39a:
      L_39d:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_3b2;
        new VideoComponentViewKt$VideoComponentView$6(p0, p1, 0, p1, p5, p6);
        d = new VideoComponentViewKt$VideoComponentView$6(..);
      L_3b2:
        return;
    }

    private static final ek5 VideoComponentView$lambda$3(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final boolean VideoComponentView$lambda$5(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void VideoComponentView$lambda$6(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final boolean VideoComponentView$lambda$8(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private static final void VideoComponentView$lambda$9(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    public static final ek5 access$VideoComponentView$lambda$3(zt5 p0) {
        VideoComponentViewKt.VideoComponentView$lambda$3(p0);
        return VideoComponentViewKt.VideoComponentView$lambda$3(..);
    }

    public static final void access$VideoComponentView$lambda$6(uy3 p0, boolean p1) {
        VideoComponentViewKt.VideoComponentView$lambda$6(p0, p1);
        return;
    }

    public static final void access$VideoComponentView$lambda$9(uy3 p0, boolean p1) {
        VideoComponentViewKt.VideoComponentView$lambda$9(p0, p1);
        return;
    }

    public static final Object cacheVideo(URL p0, Checksum p1, FileRepository p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new VideoComponentViewKt$cacheVideo$1(p3);
      L_18:
        if (if-eqz(label)) goto L_34;
        if (if-ne(label, 1)) goto L_2d;
        b.b(result);
      L_2d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(result);
        L$0 = 0;
        label = 1;
        p2.generateOrGetCachedFileURL(0, p1, new VideoComponentViewKt$cacheVideo$1(..));
        if (if-ne(FileRepository.generateOrGetCachedFileURL(..), CoroutineSingletons.d)) goto L_55;
        return CoroutineSingletons.d;
      L_42:
        new StringBuilder("Failed to cache video: ");
        new StringBuilder(..).append(FileRepository.generateOrGetCachedFileURL(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..), p1);
      L_55:
        return Unit.a;
    }

    public static final boolean isVisibleInViewport(z05 p0, int p1, int p2) {
        p0.getClass();
        if (if-lez(c)) goto L_20;
        if (if-lez(d)) goto L_20;
        if (if-gez(p1)) goto L_20;
        if (if-gez(b)) goto L_20;
        return 1;
      L_20:
        return 0;
    }

    private static final URI rememberVideoContentState(VideoUrls p0, FileRepository p1, yo0 p2, int p3) {
        p2.e0(541496876);
        p0.getUrl();
        p2.e0(-494481958);
        if (if-le(-494481958, 4)) goto L_26;
        p2.f(p0);
        if (if-nez(gp0.f(..))) goto L_2a;
      L_26:
        if (if-ne(gp0.f(..), 4)) goto L_2c;
      L_2a:
      L_2c:
      L_2d:
        p2.h(p1);
        p2.Q();
        if (if-nez(0)) goto L_3c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_44;
      L_3c:
        new VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1(p0, p1);
        p2.o0(new VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1(..));
      L_44:
        p2.q(0);
        qa4.t(v0, 0, 0, new VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1(..), p2, 0, 6);
        p0.getUrl();
        p2.e0(-494476975);
        if (if-le(-494481958, 4)) goto L_66;
        p2.f(p0);
        if (if-nez(gp0.f(..))) goto L_6c;
      L_66:
        if (if-ne(gp0.f(..), 4)) goto L_6b;
      L_6b:
      L_6c:
        p2.h(p1);
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_79;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_82;
      L_79:
        new VideoComponentViewKt$rememberVideoContentState$1$1(p0, p1, 0);
        p2.o0(new VideoComponentViewKt$rememberVideoContentState$1$1(..));
      L_82:
        p2.q(0);
        tj1.d(p2, VideoUrls.getUrl(..), new VideoComponentViewKt$rememberVideoContentState$1$1(..));
        p2.q(0);
        return qa4.t(..);
    }

    public static final URI resolveVideoUrl(VideoUrls p0, FileRepository p1) {
        p0.getClass();
        p1.getClass();
        p0.getUrl();
        p0.getChecksum();
        p1.getFile(VideoUrls.getUrl(..), VideoUrls.getChecksum(..));
        if (if-eqz(FileRepository.getFile(..))) goto L_15;
        return FileRepository.getFile(..);
      L_15:
        p0.getUrlLowRes();
        if (if-eqz(VideoUrls.getUrlLowRes(..))) goto L_34;
        p0.getUrl();
        VideoUrls.getUrlLowRes(..).equals(VideoUrls.getUrl(..));
        if (if-nez(Object.equals(..))) goto L_26;
      L_26:
      L_27:
        if (if-eqz(0)) goto L_34;
        p0.getChecksumLowRes();
        p1.getFile(0, VideoUrls.getChecksumLowRes(..));
        if (if-eqz(FileRepository.getFile(..))) goto L_34;
        return FileRepository.getFile(..);
      L_34:
        p0.getUrl();
        VideoUrls.getUrl(..).toURI();
        URL.toURI(..).getClass();
        return URL.toURI(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoPlaybackState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoPlaybackState {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    private final boolean playWhenReady;
    private final int positionMs;

    static <clinit>() {
        new VideoPlaybackState$Creator();
        CREATOR = new VideoPlaybackState$Creator(..);
        return;
    }

    public VideoPlaybackState(int p0, boolean p1) {
        new Object();
        positionMs = p0;
        playWhenReady = p1;
        return;
    }

    public static VideoPlaybackState copy$default(VideoPlaybackState p0, int p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(positionMs, playWhenReady);
        return VideoPlaybackState.copy(..);
    }

    public final int component1() {
        return positionMs;
    }

    public final boolean component2() {
        return playWhenReady;
    }

    public final VideoPlaybackState copy(int p0, boolean p1) {
        new VideoPlaybackState(p0, p1);
        return new VideoPlaybackState(..);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(positionMs, positionMs)) goto L_13;
        return 0;
      L_13:
        if (if-eq(playWhenReady, playWhenReady)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final boolean getPlayWhenReady() {
        return playWhenReady;
    }

    public final int getPositionMs() {
        return positionMs;
    }

    public int hashCode() {
        Integer.hashCode(positionMs);
        Boolean.hashCode(playWhenReady);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VideoPlaybackState(positionMs=");
        new StringBuilder(..).append(positionMs);
        new StringBuilder(..).append(", playWhenReady=");
        sx2.s(new StringBuilder(..), playWhenReady, 41);
        return sx2.s(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(positionMs);
        p0.writeInt(playWhenReady);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoViewKt {
    private static final void Video(TextureVideoView$ScaleType p0, String p1, boolean p2, boolean p3, boolean p4, boolean p5, av3 p6, Function0 p7, yo0 p8, int p9, int p10) {
        p8.g0(-298505257);
        if (if-eqz(-298505257)) goto L_1b;
      L_1b:
        if (if-nez(-298505257)) goto L_2a;
        p8.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v5)) goto L_32;
      L_32:
        if (if-nez(v5)) goto L_42;
        p8.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-eqz(16)) goto L_4b;
      L_48:
      L_4b:
        if (if-nez(p2)) goto L_48;
        p8.g(p2);
        if (if-eqz(gp0.g(..))) goto L_5a;
      L_5a:
      L_5c:
      L_5d:
        if (if-eqz(128)) goto L_64;
      L_64:
        if (if-nez(128)) goto L_74;
        p8.g(p3);
        if (if-eqz(gp0.g(..))) goto L_71;
      L_71:
      L_73:
      L_74:
        if (if-eqz(1024)) goto L_7d;
      L_7a:
      L_7d:
        if (if-nez(p4)) goto L_7a;
        p8.g(p4);
        if (if-eqz(gp0.g(..))) goto L_8c;
      L_8c:
      L_8e:
      L_8f:
        if (if-eqz(8192)) goto L_9a;
      L_97:
      L_9a:
        if (if-nez(p5)) goto L_97;
        p8.g(p5);
        if (if-eqz(gp0.g(..))) goto L_a9;
      L_a9:
      L_ab:
      L_ad:
        if (if-eqz(0x10000)) goto L_b8;
      L_b8:
        if (if-nez(0x180000)) goto L_cb;
        p8.f(p6);
        if (if-eqz(gp0.f(..))) goto L_c7;
      L_c7:
      L_c9:
      L_cb:
        if (if-eqz(v15)) goto L_d6;
      L_d6:
        if (if-nez(0xc00000)) goto L_e9;
        p8.h(p7);
        if (if-eqz(gp0.h(..))) goto L_e5;
      L_e5:
      L_e7:
      L_e9:
        if (if-ne(v7, 4793490)) goto L_102;
        p8.F();
        if (if-nez(gp0.F(..))) goto L_fa;
      L_fa:
        p8.Y();
      L_102:
        if (if-eqz(0x10000)) goto L_109;
      L_109:
      L_10b:
        if (if-eqz(v15)) goto L_10e;
      L_10e:
        new StringBuilder("video_");
        new StringBuilder(..).append(p7);
        new StringBuilder(..).append(95);
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        qa4.t(95, 0, StringBuilder.toString(..), VideoViewKt$Video$savedState$1.INSTANCE, p8, 3072, 2);
        p8.e0(-2041714535);
        p8.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_151;
        h.g(0);
        p8.o0(h.g(..));
      L_151:
        p8.q(0);
        h.g(..).getValue();
        p8.e0(-2041706360);
        if (if-ne(-2041706360, 2048)) goto L_16a;
      L_167:
      L_16a:
      L_16c:
        p8.Q();
        if (if-nez(0)) goto L_174;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_17e;
      L_174:
        new VideoViewKt$Video$1$1(h.g(..), p3, 0);
        p8.o0(new VideoViewKt$Video$1$1(..));
      L_17e:
        p8.q(0);
        tj1.d(p8, zt5.getValue(..), new VideoViewKt$Video$1$1(..));
        h.g(..).getValue();
        p8.e0(-2041699446);
        p8.h(qa4.t(..));
        p8.f(StringBuilder.toString(..));
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_1a2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1aa;
      L_1a2:
        new VideoViewKt$Video$2$1(h.g(..), qa4.t(..), StringBuilder.toString(..));
        p8.o0(new VideoViewKt$Video$2$1(..));
      L_1aa:
        p8.q(0);
        tj1.b(zt5.getValue(..), new VideoViewKt$Video$2$1(..), p8);
        nx3.x(p6);
        x40.d(g26.L, 0);
        np3.F(p8);
        p8.l();
        b.d(p8, nx3.x(..));
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_1dd;
        p8.k(d.b);
      L_1dd:
        p8.r0();
      L_1e0:
        ha4.z(p8, x40.d(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1fe;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_201;
      L_1fe:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_201:
        ha4.z(p8, b.d(..), d.d);
        p8.e0(-794674821);
        p8.h(qa4.t(..));
        p8.f(StringBuilder.toString(..));
        if (if-ne(-2041706360, 2048)) goto L_21d;
      L_21d:
      L_21e:
        if (if-ne(0, 32)) goto L_227;
      L_227:
      L_228:
        if (if-ne(0, 256)) goto L_231;
      L_231:
      L_232:
        if (if-ne(0x70000, 0x20000)) goto L_23c;
      L_23c:
      L_23d:
        if (if-ne(0, 4)) goto L_245;
      L_245:
      L_246:
        if (if-ne(57344, 16384)) goto L_251;
      L_251:
      L_252:
        if (if-ne(p9, 0x800000)) goto L_25c;
      L_25c:
      L_25d:
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_266;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_268;
      L_266:
      L_268:
      L_273:
        new VideoViewKt$Video$3$1$1(0, p9, p3, p1, p2, p5, h.g(..), p7, p4, 0);
        p8.o0(new VideoViewKt$Video$3$1$1(..));
      L_28c:
        p8.q(0);
        p8.e0(-794621039);
        p8.h(0);
        p8.f(p9);
        p8.Q();
        if (if-nez(gp0.h(..))) goto L_2ac;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2b6;
      L_2ac:
      L_2ae:
        new VideoViewKt$Video$3$2$1(h.g(..), 0, p9);
        p8.o0(new VideoViewKt$Video$3$2$1(..));
      L_2b6:
        p8.q(0);
        p8.e0(-794625753);
        if (if-ne(qa4.t(..), 0x800000)) goto L_2c8;
      L_2c8:
      L_2c9:
        p8.Q();
        if (if-nez(0)) goto L_2d1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2d9;
      L_2d1:
        new VideoViewKt$Video$3$3$1(h.g(..), 0);
        p8.o0(new VideoViewKt$Video$3$3$1(..));
      L_2d9:
        p8.q(0);
        c.b(new VideoViewKt$Video$3$1$1(..), b.c, new VideoViewKt$Video$3$2$1(..), new VideoViewKt$Video$3$3$1(..), p8, 48, 4);
        p8.q(1);
      L_2ee:
        p8.u();
        if (if-eqz(gp0.u(..))) goto L_30a;
        new VideoViewKt$Video$4(p0, p1, p2, p3, p4, p5, p6, 0, p9, p10);
        d = new VideoViewKt$Video$4(..);
      L_30a:
        return;
    }

    public static final void VideoView(String p0, av3 p1, boolean p2, boolean p3, boolean p4, boolean p5, ku0 p6, Function0 p7, yo0 p8, int p9, int p10) {
        p0.getClass();
        p8.g0(-688849339);
        if (if-eqz(-688849339)) goto L_1c;
      L_1c:
        if (if-nez(-688849339)) goto L_2d;
        p8.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2a;
      L_2a:
      L_2b:
      L_2d:
      L_2e:
        if (if-eqz(v3)) goto L_37;
      L_34:
      L_37:
        if (if-nez(p1)) goto L_34;
        p8.f(p1);
        if (if-eqz(gp0.f(..))) goto L_46;
      L_46:
      L_48:
      L_49:
        if (if-eqz(16)) goto L_52;
      L_4f:
      L_52:
        if (if-nez(p2)) goto L_4f;
        p8.g(p2);
        if (if-eqz(gp0.g(..))) goto L_61;
      L_61:
      L_63:
      L_64:
        if (if-eqz(128)) goto L_6d;
      L_6a:
      L_6d:
        if (if-nez(p3)) goto L_6a;
        p8.g(p3);
        if (if-eqz(gp0.g(..))) goto L_7c;
      L_7c:
      L_7e:
      L_7f:
        if (if-eqz(1024)) goto L_88;
      L_85:
      L_88:
        if (if-nez(p4)) goto L_85;
        p8.g(p4);
        if (if-eqz(gp0.g(..))) goto L_97;
      L_97:
      L_99:
      L_9a:
        if (if-eqz(8192)) goto L_a4;
      L_a1:
      L_a4:
        if (if-nez(p5)) goto L_a1;
        p8.g(p5);
        if (if-eqz(gp0.g(..))) goto L_b2;
      L_b2:
      L_b4:
      L_b6:
        if (if-eqz(0x10000)) goto L_c3;
      L_c3:
        if (if-nez(p9)) goto L_d9;
        p8.f(p6);
        if (if-eqz(gp0.f(..))) goto L_d4;
      L_d4:
      L_d6:
      L_d9:
      L_db:
        if (if-eqz(p6)) goto L_ec;
      L_ec:
        if (if-nez(p6)) goto L_106;
        p6.h(p7);
        if (if-eqz(gp0.h(..))) goto L_fd;
      L_fd:
      L_ff:
      L_101:
      L_106:
      L_10b:
        if (if-ne(p7, 4793490)) goto L_12c;
        p6.F();
        if (if-nez(gp0.F(..))) goto L_11e;
      L_11e:
        p6.Y();
      L_12c:
        if (if-eqz(v3)) goto L_133;
      L_133:
      L_135:
        if (if-eqz(p4)) goto L_139;
      L_139:
        if (if-eqz(p6)) goto L_13d;
      L_13d:
        if (if-eqz(1024)) goto L_140;
      L_140:
        if (if-eqz(8192)) goto L_143;
      L_143:
        if (if-eqz(0x10000)) goto L_14c;
        ku0.a.getClass();
      L_14c:
      L_14e:
        if (if-eqz(p7)) goto L_154;
      L_154:
      L_156:
        ku0.a.getClass();
        Intrinsics.c(p6, g26.f0);
        if (if-eqz(Intrinsics.c(..))) goto L_165;
      L_163:
      L_165:
      L_168:
        VideoViewKt.Video(TextureVideoView$ScaleType.FIT, p0, 1, 0, 0, 0, p3, p7, p6, v20, 0);
      L_19a:
        p6.u();
        if (if-eqz(gp0.u(..))) goto L_1a9;
        new VideoViewKt$VideoView$1(p0, p3, 1, 0, 0, 0, p6, p7, p9, p10);
        d = new VideoViewKt$VideoView$1(..);
      L_1a9:
        return;
    }

    public static final void access$Video(TextureVideoView$ScaleType p0, String p1, boolean p2, boolean p3, boolean p4, boolean p5, av3 p6, Function0 p7, yo0 p8, int p9, int p10) {
        VideoViewKt.Video(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_603 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_603
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_603 /* orig: a */ {
    public final int d;
    public MediaPlayerThreadOwner e;
    public Function2 i;
    public int v;
    public int w;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        MediaPlayerThreadOwner$prepare$1.e(e, i, v, w);
        return;
        MediaPlayerThreadOwner$prepare$1.c(e, i, v, w);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_604 (orig: b)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_604
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_604 /* orig: b */ {
    public MediaPlayerThreadOwner a;
    public Function2 b;

    public final void onPrepared(MediaPlayer p0) {
        MediaPlayerThreadOwner$prepare$1.b(a, b, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_605 (orig: c)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_605
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_605 /* orig: c */ {
    public MediaPlayerThreadOwner a;
    public Function2 b;

    public final void onVideoSizeChanged(MediaPlayer p0, int p1, int p2) {
        MediaPlayerThreadOwner$prepare$1.d(a, b, p0, p1, p2);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_606 (orig: d)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_606
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_606 /* orig: d */ {
    public MediaPlayerThreadOwner a;

    public final void onCompletion(MediaPlayer p0) {
        MediaPlayerThreadOwner$prepare$1.a(a, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_607 (orig: e)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_607
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_607 /* orig: e */ {
    public TextureVideoView d;

    public final void onGlobalLayout() {
        TextureVideoView.b(d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_608 (orig: f)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.video.AppClass_608
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class AppClass_608 /* orig: f */ {
    public TextureVideoView d;

    public final void onClick(View p0) {
        TextureVideoView.a(d, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$1 extends Lambda {
    public static final MediaPlayerThreadOwner$1 INSTANCE;

    static <clinit>() {
        new MediaPlayerThreadOwner$1();
        INSTANCE = new MediaPlayerThreadOwner$1(..);
        return;
    }

    public MediaPlayerThreadOwner$1() {
        new Lambda(0);
        return;
    }

    public final MediaPlayer invoke() {
        new MediaPlayer();
        return new MediaPlayer(..);
    }

    public Object invoke() {
        MediaPlayerThreadOwner$1.invoke();
        return MediaPlayerThreadOwner$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$Companion {
    private MediaPlayerThreadOwner$Companion() {
        new Object();
        return;
    }

    public MediaPlayerThreadOwner$Companion(DefaultConstructorMarker p0) {
        new MediaPlayerThreadOwner$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$PendingPlaybackState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$PendingPlaybackState {
    private final long commandId;
    private final boolean isPlaying;

    public MediaPlayerThreadOwner$PendingPlaybackState(boolean p0, long p1) {
        new Object();
        isPlaying = p0;
        commandId = p1;
        return;
    }

    public static MediaPlayerThreadOwner$PendingPlaybackState copy$default(MediaPlayerThreadOwner$PendingPlaybackState p0, boolean p1, long p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(isPlaying, commandId, v3);
        return MediaPlayerThreadOwner$PendingPlaybackState.copy(..);
    }

    public final boolean component1() {
        return isPlaying;
    }

    public final long component2() {
        return commandId;
    }

    public final MediaPlayerThreadOwner$PendingPlaybackState copy(boolean p0, long p1) {
        new MediaPlayerThreadOwner$PendingPlaybackState(p0, p1, v3);
        return new MediaPlayerThreadOwner$PendingPlaybackState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(isPlaying, isPlaying)) goto L_13;
        return 0;
      L_13:
        if (if-eqz(commandId)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public final long getCommandId() {
        return commandId;
    }

    public int hashCode() {
        Boolean.hashCode(isPlaying);
        Long.hashCode(commandId, v2);
        return Long.hashCode(..);
    }

    public final boolean isPlaying() {
        return isPlaying;
    }

    public String toString() {
        new StringBuilder("PendingPlaybackState(isPlaying=");
        new StringBuilder(..).append(isPlaying);
        new StringBuilder(..).append(", commandId=");
        new StringBuilder(..).append(commandId, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$PlaybackSnapshot
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$PlaybackSnapshot {
    private final int audioSessionId;
    private final int currentPositionMs;
    private final int durationMs;
    private final boolean isPlaying;
    private final boolean prepared;

    public MediaPlayerThreadOwner$PlaybackSnapshot() {
        new MediaPlayerThreadOwner$PlaybackSnapshot(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public MediaPlayerThreadOwner$PlaybackSnapshot(boolean p0, int p1, int p2, boolean p3, int p4) {
        new Object();
        prepared = p0;
        durationMs = p1;
        currentPositionMs = p2;
        isPlaying = p3;
        audioSessionId = p4;
        return;
    }

    public MediaPlayerThreadOwner$PlaybackSnapshot(boolean p0, int p1, int p2, boolean p3, int p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_15;
      L_15:
        if (if-eqz(p5)) goto L_1a;
      L_1a:
        new MediaPlayerThreadOwner$PlaybackSnapshot(0, 0, 0, 0, 0);
        return;
    }

    public static MediaPlayerThreadOwner$PlaybackSnapshot copy$default(MediaPlayerThreadOwner$PlaybackSnapshot p0, boolean p1, int p2, int p3, boolean p4, int p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(prepared, durationMs, currentPositionMs, isPlaying, audioSessionId);
        return MediaPlayerThreadOwner$PlaybackSnapshot.copy(..);
    }

    public final boolean component1() {
        return prepared;
    }

    public final int component2() {
        return durationMs;
    }

    public final int component3() {
        return currentPositionMs;
    }

    public final boolean component4() {
        return isPlaying;
    }

    public final int component5() {
        return audioSessionId;
    }

    public final MediaPlayerThreadOwner$PlaybackSnapshot copy(boolean p0, int p1, int p2, boolean p3, int p4) {
        new MediaPlayerThreadOwner$PlaybackSnapshot(p0, p1, p2, p3, p4);
        return new MediaPlayerThreadOwner$PlaybackSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(prepared, prepared)) goto L_13;
        return 0;
      L_13:
        if (if-eq(durationMs, durationMs)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(currentPositionMs, currentPositionMs)) goto L_21;
        return 0;
      L_21:
        if (if-eq(isPlaying, isPlaying)) goto L_28;
        return 0;
      L_28:
        if (if-eq(audioSessionId, audioSessionId)) goto L_2f;
        return 0;
      L_2f:
        return 1;
    }

    public final int getAudioSessionId() {
        return audioSessionId;
    }

    public final int getCurrentPositionMs() {
        return currentPositionMs;
    }

    public final int getDurationMs() {
        return durationMs;
    }

    public final boolean getPrepared() {
        return prepared;
    }

    public int hashCode() {
        Boolean.hashCode(prepared);
        sx2.a(durationMs, Boolean.hashCode(..), 31);
        sx2.a(currentPositionMs, sx2.a(..), 31);
        xp5.e(sx2.a(..), 31, isPlaying);
        Integer.hashCode(audioSessionId);
        return Integer.hashCode(..);
    }

    public final boolean isPlaying() {
        return isPlaying;
    }

    public String toString() {
        new StringBuilder("PlaybackSnapshot(prepared=");
        new StringBuilder(..).append(prepared);
        new StringBuilder(..).append(", durationMs=");
        new StringBuilder(..).append(durationMs);
        new StringBuilder(..).append(", currentPositionMs=");
        new StringBuilder(..).append(currentPositionMs);
        new StringBuilder(..).append(", isPlaying=");
        new StringBuilder(..).append(isPlaying);
        new StringBuilder(..).append(", audioSessionId=");
        db0.l(new StringBuilder(..), audioSessionId, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$pause$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$pause$1 extends Lambda {
    final long $commandId;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$pause$1(MediaPlayerThreadOwner p0, long p1) {
        this$0 = p0;
        $commandId = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$pause$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared();
        if (if-nez(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_18;
        Long.valueOf($commandId, v3);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
      L_18:
        MediaPlayerThreadOwner.access$getPlayer$p(this$0);
        if (if-nez(MediaPlayerThreadOwner.access$getPlayer$p(..))) goto L_2a;
        Long.valueOf($commandId, v3);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
      L_2a:
        MediaPlayer.isPlaying();
        if (if-eqz(MediaPlayer.isPlaying(..))) goto L_36;
        MediaPlayer.pause();
      L_36:
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getCurrentPositionMs();
        MediaPlayer.getCurrentPosition();
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, MediaPlayer.getCurrentPosition(..), 0, 0, 19, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this$0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        MediaPlayerThreadOwner.access$stopPositionTicker(this$0);
      L_55:
        new StringBuilder("Could not pause media player: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
      L_72:
        Long.valueOf($commandId, Logger.INSTANCE);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$positionTicker$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class MediaPlayerThreadOwner$positionTicker$1 {
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$positionTicker$1(MediaPlayerThreadOwner p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void run() {
        MediaPlayerThreadOwner.access$getReleased$p(this$0);
        if (if-eqz(MediaPlayerThreadOwner.access$getReleased$p(..))) goto L_f;
        MediaPlayerThreadOwner.access$setPositionTickerScheduled$p(this$0, 0);
        return;
      L_f:
        MediaPlayerThreadOwner.access$getPlayer$p(this$0);
        if (if-eqz(MediaPlayerThreadOwner.access$getPlayer$p(..))) goto L_57;
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared();
        if (if-nez(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_22;
      L_22:
        MediaPlayer.isPlaying();
      L_29:
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getCurrentPositionMs();
        MediaPlayer.getCurrentPosition();
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, MediaPlayer.getCurrentPosition(..), 0, 0, 19, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this$0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        if (if-eqz(0)) goto L_53;
        MediaPlayerThreadOwner.access$getWorkerHandler$p(this$0);
        Handler.postDelayed(this, 250L, 0);
      L_53:
        MediaPlayerThreadOwner.access$setPositionTickerScheduled$p(MediaPlayerThreadOwner.access$getWorkerHandler$p(..), 0);
      L_56:
        return;
      L_57:
        MediaPlayerThreadOwner.access$setPositionTickerScheduled$p(this$0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$prepare$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$prepare$1 extends Lambda {
    final Function2 $onPrepared;
    final Function2 $onVideoSizeChanged;
    final Uri $uri;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$prepare$1(MediaPlayerThreadOwner p0, Uri p1, Function2 p2, Function2 p3) {
        this$0 = p0;
        $uri = p1;
        $onPrepared = p2;
        $onVideoSizeChanged = p3;
        new Lambda(0);
        return;
    }

    public static void a(MediaPlayerThreadOwner p0, MediaPlayer p1) {
        MediaPlayerThreadOwner$prepare$1.invoke$lambda$14$lambda$13(p0, p1);
        return;
    }

    public static void b(MediaPlayerThreadOwner p0, Function2 p1, MediaPlayer p2) {
        MediaPlayerThreadOwner$prepare$1.invoke$lambda$14$lambda$8(p0, p1, p2);
        return;
    }

    public static void c(MediaPlayerThreadOwner p0, Function2 p1, int p2, int p3) {
        MediaPlayerThreadOwner$prepare$1.invoke$lambda$14$lambda$8$lambda$7(p0, p1, p2, p3);
        return;
    }

    public static void d(MediaPlayerThreadOwner p0, Function2 p1, MediaPlayer p2, int p3, int p4) {
        MediaPlayerThreadOwner$prepare$1.invoke$lambda$14$lambda$10(p0, p1, p2, p3, p4);
        return;
    }

    public static void e(MediaPlayerThreadOwner p0, Function2 p1, int p2, int p3) {
        MediaPlayerThreadOwner$prepare$1.invoke$lambda$14$lambda$10$lambda$9(p0, p1, p2, p3);
        return;
    }

    private static final void invoke$lambda$14$lambda$10(MediaPlayerThreadOwner p0, Function2 p1, MediaPlayer p2, int p3, int p4) {
        MediaPlayerThreadOwner.access$getReleased$p(p0);
        if (if-eqz(MediaPlayerThreadOwner.access$getReleased$p(..))) goto L_7;
        return;
      L_7:
        MediaPlayerThreadOwner.access$getMainHandler$p(p0);
        new a(1);
        e = p0;
        i = p1;
        v = p3;
        w = p4;
        VarHandle.storeStoreFence();
        Handler.post(new a(..));
        return;
    }

    private static final void invoke$lambda$14$lambda$10$lambda$9(MediaPlayerThreadOwner p0, Function2 p1, int p2, int p3) {
        MediaPlayerThreadOwner.access$getReleased$p(p0);
        if (if-nez(MediaPlayerThreadOwner.access$getReleased$p(..))) goto L_11;
        Integer.valueOf(p2);
        Integer.valueOf(p3);
        p1.invoke(Integer.valueOf(..), Integer.valueOf(..));
      L_11:
        return;
    }

    private static final void invoke$lambda$14$lambda$13(MediaPlayerThreadOwner p0, MediaPlayer p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(p0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getDurationMs();
        p1.getCurrentPosition();
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, MediaPlayer.getCurrentPosition(..), 0, 0, 19, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(p0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        MediaPlayerThreadOwner.clearPendingPlaybackState$default(p0, 0, 1, 0);
        MediaPlayerThreadOwner.access$stopPositionTicker(p0);
        return;
    }

    private static final void invoke$lambda$14$lambda$8(MediaPlayerThreadOwner p0, Function2 p1, MediaPlayer p2) {
        MediaPlayerThreadOwner.access$getReleased$p(p0);
        if (if-eqz(MediaPlayerThreadOwner.access$getReleased$p(..))) goto L_7;
      L_7:
        if (if-nez(p2)) goto L_a;
      L_9:
        return;
      L_a:
        p2.getVideoWidth();
      L_11:
        p2.getVideoHeight();
      L_17:
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(p0);
        p2.getDuration();
      L_22:
        p2.getCurrentPosition();
      L_29:
        MediaPlayerThreadOwner$PlaybackSnapshot.getAudioSessionId();
        p2.getAudioSessionId();
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 1, 0, 0, 0, MediaPlayer.getAudioSessionId(..), 8, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(p0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        MediaPlayerThreadOwner.access$getMainHandler$p(p0);
        new a(0);
        e = p0;
        i = p1;
        v = 0;
        w = 0;
        VarHandle.storeStoreFence();
        Handler.post(new a(..));
        return;
    }

    private static final void invoke$lambda$14$lambda$8$lambda$7(MediaPlayerThreadOwner p0, Function2 p1, int p2, int p3) {
        MediaPlayerThreadOwner.access$getReleased$p(p0);
        if (if-nez(MediaPlayerThreadOwner.access$getReleased$p(..))) goto L_11;
        Integer.valueOf(p2);
        Integer.valueOf(p3);
        p1.invoke(Integer.valueOf(..), Integer.valueOf(..));
      L_11:
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$prepare$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.clearPendingPlaybackState$default(this$0, 0, 1, 0);
        MediaPlayerThreadOwner.access$ensurePlayer(this$0);
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, 0, 0, 0, 16, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this$0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        MediaPlayerThreadOwner.access$stopPositionTicker(this$0);
        MediaPlayer.reset();
        MediaPlayerThreadOwner.access$getCurrentSurface$p(this$0);
        if (if-eqz(MediaPlayerThreadOwner.access$getCurrentSurface$p(..))) goto L_3c;
        MediaPlayer.setSurface(MediaPlayerThreadOwner.access$getCurrentSurface$p(..));
      L_3c:
        Logger.INSTANCE.w("TextureVideoView: Preparing media player without a surface.Audio may play before video is attached.");
      L_43:
        MediaPlayerThreadOwner.access$getLooping$p(this$0);
        MediaPlayer.setLooping(MediaPlayerThreadOwner.access$getLooping$p(..));
        MediaPlayerThreadOwner.access$getMuteAudio$p(this$0);
        if (if-eqz(MediaPlayerThreadOwner.access$getMuteAudio$p(..))) goto L_54;
        MediaPlayer.setVolume(0, 0);
      L_54:
        new Object();
        a = this$0;
        b = $onPrepared;
        VarHandle.storeStoreFence();
        MediaPlayer.setOnPreparedListener(new Object(..));
        new Object();
        a = this$0;
        b = $onVideoSizeChanged;
        VarHandle.storeStoreFence();
        MediaPlayer.setOnVideoSizeChangedListener(new Object(..));
        new Object();
        a = this$0;
        VarHandle.storeStoreFence();
        MediaPlayer.setOnCompletionListener(new Object(..));
        MediaPlayerThreadOwner.access$getAppContext$p(this$0);
        MediaPlayer.setDataSource(MediaPlayerThreadOwner.access$getAppContext$p(..), $uri);
        MediaPlayer.prepareAsync();
        return;
        new StringBuilder("Could not prepare media player: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), MediaPlayerThreadOwner.access$ensurePlayer(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$safely$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class MediaPlayerThreadOwner$safely$1 extends Lambda {
    public static final MediaPlayerThreadOwner$safely$1 INSTANCE;

    static <clinit>() {
        new MediaPlayerThreadOwner$safely$1();
        INSTANCE = new MediaPlayerThreadOwner$safely$1(..);
        return;
    }

    public MediaPlayerThreadOwner$safely$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        MediaPlayerThreadOwner$safely$1.invoke(p0);
        return MediaPlayerThreadOwner$safely$1.invoke(..);
    }

    public final Void invoke(Exception p0) {
        p0.getClass();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$seekTo$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$seekTo$1 extends Lambda {
    final int $positionMs;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$seekTo$1(MediaPlayerThreadOwner p0, int p1) {
        this$0 = p0;
        $positionMs = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$seekTo$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared();
        if (if-eqz(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_53;
        if (if-gez($positionMs)) goto L_11;
      L_11:
        MediaPlayerThreadOwner.access$getPlayer$p(this$0);
        if (if-nez(MediaPlayerThreadOwner.access$getPlayer$p(..))) goto L_1a;
      L_1a:
        MediaPlayer.seekTo($positionMs);
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, $positionMs, 0, 0, 27, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this$0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        return;
        new StringBuilder("Could not seek media player: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), MediaPlayerThreadOwner.access$getPlayer$p(..));
      L_53:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$setLooping$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$setLooping$1 extends Lambda {
    final boolean $loop;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$setLooping$1(MediaPlayerThreadOwner p0, boolean p1) {
        this$0 = p0;
        $loop = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$setLooping$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.access$setLooping$p(this$0, $loop);
        MediaPlayerThreadOwner.access$getPlayer$p(this$0);
        if (if-eqz(MediaPlayerThreadOwner.access$getPlayer$p(..))) goto L_36;
        MediaPlayer.setLooping($loop);
        new StringBuilder("Could not set looping mode: ");
        $loop.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), $loop);
      L_33:
      L_36:
      L_37:
        if (if-nez(0)) goto L_40;
        Logger.INSTANCE.w("TextureVideoView: Looping was set before media player initialization. Value cached for prepare.");
      L_40:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$setSurface$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$setSurface$1 extends Lambda {
    final Surface $surface;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$setSurface$1(MediaPlayerThreadOwner p0, Surface p1) {
        this$0 = p0;
        $surface = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$setSurface$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.access$setSurfaceInternal(this$0, $surface);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.MediaPlayerThreadOwner$start$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class MediaPlayerThreadOwner$start$1 extends Lambda {
    final long $commandId;
    final MediaPlayerThreadOwner this$0;

    public MediaPlayerThreadOwner$start$1(MediaPlayerThreadOwner p0, long p1) {
        this$0 = p0;
        $commandId = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        MediaPlayerThreadOwner$start$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared();
        if (if-nez(MediaPlayerThreadOwner$PlaybackSnapshot.getPrepared(..))) goto L_18;
        Long.valueOf($commandId, v3);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
      L_18:
        MediaPlayerThreadOwner.access$getPlayer$p(this$0);
        if (if-nez(MediaPlayerThreadOwner.access$getPlayer$p(..))) goto L_2a;
        Long.valueOf($commandId, v3);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
      L_2a:
        MediaPlayer.start();
        MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(this$0);
        MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(MediaPlayerThreadOwner.access$getPlaybackSnapshot$p(..), 0, 0, 0, 1, 0, 23, 0);
        MediaPlayerThreadOwner.access$setPlaybackSnapshot$p(this$0, MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
        MediaPlayerThreadOwner.access$startPositionTicker(this$0);
        new StringBuilder("Could not start media player: ");
        Throwable.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        "TextureVideoView: ".concat(StringBuilder.toString(..));
        Logger.INSTANCE.e(String.concat(..), MediaPlayerThreadOwner$PlaybackSnapshot.copy$default(..));
      L_62:
        Long.valueOf($commandId, Logger.INSTANCE);
        MediaPlayerThreadOwner.access$clearPendingPlaybackState(this$0, Long.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class TextureVideoView$1 {
    final TextureVideoView this$0;

    public TextureVideoView$1(TextureVideoView p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onSurfaceTextureAvailable(SurfaceTexture p0, int p1, int p2) {
        p0.getClass();
        TextureVideoView.access$getReleased$p(this$0);
        if (if-eqz(TextureVideoView.access$getReleased$p(..))) goto L_c;
        return;
      L_c:
        TextureVideoView.access$takeAttachedSurface(this$0);
        if (if-eqz(TextureVideoView.access$takeAttachedSurface(..))) goto L_1d;
        TextureVideoView.access$getPlayerOwner$p(this$0);
        MediaPlayerThreadOwner.clearSurfaceBlocking(TextureVideoView.access$takeAttachedSurface(..));
      L_1d:
        new Surface(p0);
        TextureVideoView.access$setAttachedSurface$p(this$0, new Surface(..));
        TextureVideoView.access$getPlayerOwner$p(this$0);
        TextureVideoView.access$getAttachedSurface$p(this$0);
        MediaPlayerThreadOwner.setSurface(TextureVideoView.access$getAttachedSurface$p(..));
        TextureVideoView.access$getViewTreeObserverListening$p(this$0);
        if (if-nez(TextureVideoView.access$getViewTreeObserverListening$p(..))) goto L_53;
        this$0.getViewTreeObserver();
        TextureVideoView.access$getLayoutListener$p(this$0);
        View.getViewTreeObserver(..).addOnGlobalLayoutListener(TextureVideoView.access$getLayoutListener$p(..));
        TextureVideoView.access$setViewTreeObserverListening$p(this$0, 1);
      L_53:
        TextureVideoView.access$getPrepared$p(this$0);
        if (if-eqz(TextureVideoView.access$getPrepared$p(..))) goto L_77;
        TextureVideoView.access$getResumePosMs$p(this$0);
        TextureVideoView.access$safeSeekTo(this$0, TextureVideoView.access$getResumePosMs$p(..));
        TextureVideoView.access$getResumePlayWhenReady$p(this$0);
        if (if-eqz(TextureVideoView.access$getResumePlayWhenReady$p(..))) goto L_71;
        this$0.start();
      L_71:
        TextureVideoView.access$applySizing(this$0);
        return;
      L_77:
        TextureVideoView.access$prepareIfNeeded(this$0);
        return;
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture p0) {
        p0.getClass();
        TextureVideoView.access$takeAttachedSurface(this$0);
        TextureVideoView.access$getReleased$p(this$0);
        if (if-nez(TextureVideoView.access$getReleased$p(..))) goto L_39;
        this$0.isPlaying();
        TextureVideoView.access$setResumePlayWhenReady$p(this$0, TextureVideoView.isPlaying(..));
        this$0.getCurrentPosition();
        TextureVideoView.access$setResumePosMs$p(this$0, TextureVideoView.getCurrentPosition(..));
        TextureVideoView.access$getPrepared$p(this$0);
        if (if-eqz(TextureVideoView.access$getPrepared$p(..))) goto L_30;
        this$0.pause();
      L_30:
        TextureVideoView.access$getPlayerOwner$p(this$0);
        MediaPlayerThreadOwner.clearSurfaceBlocking(TextureVideoView.access$takeAttachedSurface(..));
      L_39:
        return 1;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture p0, int p1, int p2) {
        p0.getClass();
        TextureVideoView.access$applySizing(this$0);
        return;
    }

    public void onSurfaceTextureUpdated(SurfaceTexture p0) {
        p0.getClass();
        TextureVideoView.access$getFirstFrameRendered$p(this$0);
        if (if-nez(TextureVideoView.access$getFirstFrameRendered$p(..))) goto L_24;
        TextureVideoView.access$getPrepared$p(this$0);
        if (if-eqz(TextureVideoView.access$getPrepared$p(..))) goto L_24;
        TextureVideoView.access$setFirstFrameRendered$p(this$0, 1);
        TextureVideoView.access$getOnReadyCallback$p(this$0);
        if (if-eqz(TextureVideoView.access$getOnReadyCallback$p(..))) goto L_24;
        Function0.invoke();
      L_24:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$PlaybackState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class TextureVideoView$PlaybackState {
    public static final int $stable;
    private final boolean playWhenReady;
    private final int positionMs;

    public TextureVideoView$PlaybackState(int p0, boolean p1) {
        new Object();
        positionMs = p0;
        playWhenReady = p1;
        return;
    }

    public final boolean getPlayWhenReady() {
        return playWhenReady;
    }

    public final int getPositionMs() {
        return positionMs;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$ScaleType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class TextureVideoView$ScaleType extends Enum {
    private static final TextureVideoView$ScaleType[] $VALUES;
    public static final TextureVideoView$ScaleType FILL;
    public static final TextureVideoView$ScaleType FIT;

    private static final TextureVideoView$ScaleType[] $values() {
        return v0;
    }

    static <clinit>() {
        new TextureVideoView$ScaleType("FIT", 0);
        FIT = new TextureVideoView$ScaleType(..);
        new TextureVideoView$ScaleType("FILL", 1);
        FILL = new TextureVideoView$ScaleType(..);
        TextureVideoView$ScaleType.$values();
        $VALUES = TextureVideoView$ScaleType.$values(..);
        return;
    }

    private TextureVideoView$ScaleType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static TextureVideoView$ScaleType valueOf(String p0) {
        Enum.valueOf(TextureVideoView$ScaleType.class, p0);
        return Enum.valueOf(..);
    }

    public static TextureVideoView$ScaleType[] values() {
        TextureVideoView$ScaleType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$prepareIfNeeded$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class TextureVideoView$prepareIfNeeded$1 extends Lambda {
    final int $requestId;
    final TextureVideoView this$0;

    public TextureVideoView$prepareIfNeeded$1(TextureVideoView p0, int p1) {
        this$0 = p0;
        $requestId = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p0.intValue();
        p1.intValue();
        TextureVideoView$prepareIfNeeded$1.invoke(Number.intValue(..), Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(int p0, int p1) {
        TextureVideoView.access$getReleased$p(this$0);
        if (if-nez(TextureVideoView.access$getReleased$p(..))) goto L_6d;
        TextureVideoView.access$getPrepareRequestId$p(this$0);
        if (if-eq($requestId, TextureVideoView.access$getPrepareRequestId$p(..))) goto L_13;
      L_13:
        TextureVideoView.access$setPrepared$p(this$0, 1);
        TextureVideoView.access$setVideoWidth$p(this$0, p0);
        TextureVideoView.access$setVideoHeight$p(this$0, p1);
        TextureVideoView.access$applySizing(this$0);
        TextureVideoView.access$getResumePosMs$p(this$0);
        if (if-lez(TextureVideoView.access$getResumePosMs$p(..))) goto L_3a;
        TextureVideoView.access$getResumePosMs$p(this$0);
        TextureVideoView.access$safeSeekTo(this$0, TextureVideoView.access$getResumePosMs$p(..));
      L_3a:
        TextureVideoView.access$getResumePosMs$p(this$0);
        if (if-nez(TextureVideoView.access$getResumePosMs$p(..))) goto L_45;
        TextureVideoView.access$safeSeekTo(this$0, 1);
      L_45:
        TextureVideoView.access$getAutoStart$p(this$0);
        if (if-nez(TextureVideoView.access$getAutoStart$p(..))) goto L_55;
        TextureVideoView.access$getResumePlayWhenReady$p(this$0);
        if (if-eqz(TextureVideoView.access$getResumePlayWhenReady$p(..))) goto L_5a;
      L_55:
        this$0.start();
      L_5a:
        TextureVideoView.access$getShowControls$p(this$0);
        if (if-eqz(TextureVideoView.access$getShowControls$p(..))) goto L_6d;
        TextureVideoView.access$getController$p(this$0);
        if (if-eqz(TextureVideoView.access$getController$p(..))) goto L_6d;
        MediaController.show();
      L_6d:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$prepareIfNeeded$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class TextureVideoView$prepareIfNeeded$2 extends Lambda {
    final int $requestId;
    final TextureVideoView this$0;

    public TextureVideoView$prepareIfNeeded$2(TextureVideoView p0, int p1) {
        this$0 = p0;
        $requestId = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p0.intValue();
        p1.intValue();
        TextureVideoView$prepareIfNeeded$2.invoke(Number.intValue(..), Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(int p0, int p1) {
        TextureVideoView.access$getReleased$p(this$0);
        if (if-nez(TextureVideoView.access$getReleased$p(..))) goto L_22;
        TextureVideoView.access$getPrepareRequestId$p(this$0);
        if (if-eq($requestId, TextureVideoView.access$getPrepareRequestId$p(..))) goto L_13;
      L_13:
        TextureVideoView.access$setVideoWidth$p(this$0, p0);
        TextureVideoView.access$setVideoHeight$p(this$0, p1);
        TextureVideoView.access$applySizing(this$0);
      L_22:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$1 extends Lambda {
    public static final VideoComponentState$1 INSTANCE;

    static <clinit>() {
        new VideoComponentState$1();
        INSTANCE = new VideoComponentState$1(..);
        return;
    }

    public VideoComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentState$1.invoke();
        return VideoComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$aspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$aspectRatio$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$aspectRatio$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final AspectRatio invoke() {
        this$0.getSize();
        VideoComponentState.getSize(..).getHeight();
        if (if-eqz(v2)) goto L_3b;
        VideoComponentState.getSize(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_24;
        VideoComponentState.access$getVideoAspectRatio(this$0);
        new AspectRatio(VideoComponentState.access$getVideoAspectRatio(..), 1);
        return new AspectRatio(..);
      L_24:
        if (if-eqz(Size.getHeight(..))) goto L_32;
        VideoComponentState.access$getVideoAspectRatio(VideoComponentState.access$getVideoAspectRatio(..));
        new AspectRatio(VideoComponentState.access$getVideoAspectRatio(..), 1);
        return new AspectRatio(..);
      L_32:
        if (if-eqz(VideoComponentState.access$getVideoAspectRatio(..))) goto L_37;
        return 0;
      L_37:
        ra0.d();
        return 0;
      L_3b:
        if (if-eqz(v2)) goto L_60;
        new AspectRatio(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_52;
        VideoComponentState.access$getVideoAspectRatio(VideoComponentState.access$getVideoAspectRatio(..));
        new AspectRatio(VideoComponentState.access$getVideoAspectRatio(..), 0);
        return new AspectRatio(..);
      L_52:
        if (if-eqz(VideoComponentState.access$getVideoAspectRatio(..))) goto L_57;
        return 0;
      L_57:
        if (if-eqz(VideoComponentState.access$getVideoAspectRatio(..))) goto L_5c;
        return 0;
      L_5c:
        ra0.d();
        return 0;
      L_60:
        if (if-eqz(VideoComponentState.access$getVideoAspectRatio(..))) goto L_97;
        new AspectRatio(..).getWidth();
        if (if-eqz(new AspectRatio(..))) goto L_6d;
        return 0;
      L_6d:
        if (if-eqz(new AspectRatio(..))) goto L_72;
        return 0;
      L_72:
        if (if-eqz(new AspectRatio(..))) goto L_93;
        Size.getWidth(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        0.getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        new AspectRatio(SizeConstraint$Fixed.getValue-pVg5ArA(..), 1);
        return new AspectRatio(..);
      L_93:
        ra0.d();
        return ba4.s(..);
      L_97:
        ra0.d();
        return ba4.s(..);
    }

    public Object invoke() {
        VideoComponentState$aspectRatio$2.invoke();
        return VideoComponentState$aspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$border$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$border$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$border$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BorderStyles invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedVideoPartial.getBorder();
        if (if-nez(PresentedVideoPartial.getBorder(..))) goto L_f;
      L_f:
        return PresentedVideoPartial.getBorder(..);
      L_10:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getBorder();
        return VideoComponentStyle.getBorder(..);
    }

    public Object invoke() {
        VideoComponentState$border$2.invoke();
        return VideoComponentState$border$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$contentScale$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$contentScale$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$contentScale$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentState$contentScale$2.invoke();
        return VideoComponentState$contentScale$2.invoke(..);
    }

    public final ku0 invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_1c;
        PresentedVideoPartial.getPartial(..).getFitMode();
        if (if-eqz(PartialVideoComponent.getFitMode(..))) goto L_1c;
        FitModeKt.toContentScale(PartialVideoComponent.getFitMode(..));
        if (if-nez(FitModeKt.toContentScale(..))) goto L_1b;
      L_1b:
        return FitModeKt.toContentScale(..);
      L_1c:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getContentScale();
        return VideoComponentStyle.getContentScale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$fallbackAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$fallbackAspectRatio$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$fallbackAspectRatio$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final AspectRatio invoke() {
        VideoComponentState.access$getImageAspectRatio(this$0);
        if (if-eqz(VideoComponentState.access$getImageAspectRatio(..))) goto L_98;
        Number.floatValue();
        this$0.getSize();
        VideoComponentState.getSize(..).getHeight();
        if (if-eqz(v3)) goto L_3d;
        VideoComponentState.getSize(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_2a;
        new AspectRatio(Number.floatValue(..), 1);
        return new AspectRatio(..);
      L_2a:
        if (if-eqz(Size.getHeight(..))) goto L_34;
        new AspectRatio(Number.floatValue(..), 1);
        return new AspectRatio(..);
      L_34:
        if (if-eqz(new AspectRatio(..))) goto L_39;
        return 0;
      L_39:
        ra0.d();
        return 0;
      L_3d:
        if (if-eqz(v3)) goto L_5e;
        new AspectRatio(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_50;
        new AspectRatio(Number.floatValue(..), 0);
        return new AspectRatio(..);
      L_50:
        if (if-eqz(Number.floatValue(..))) goto L_55;
        return 0;
      L_55:
        if (if-eqz(new AspectRatio(..))) goto L_5a;
        return 0;
      L_5a:
        ra0.d();
        return 0;
      L_5e:
        if (if-eqz(Number.floatValue(..))) goto L_95;
        new AspectRatio(..).getWidth();
        if (if-eqz(Number.floatValue(..))) goto L_6b;
        return 0;
      L_6b:
        if (if-eqz(Number.floatValue(..))) goto L_70;
        return 0;
      L_70:
        if (if-eqz(Number.floatValue(..))) goto L_91;
        Size.getWidth(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        Size.getHeight(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        new AspectRatio(SizeConstraint$Fixed.getValue-pVg5ArA(..), 1);
        return new AspectRatio(..);
      L_91:
        ra0.d();
        return ba4.s(..);
      L_95:
        ra0.d();
      L_98:
        return ba4.s(..);
    }

    public Object invoke() {
        VideoComponentState$fallbackAspectRatio$2.invoke();
        return VideoComponentState$fallbackAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$fallbackImageUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$fallbackImageUrls$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$fallbackImageUrls$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ThemeImageUrls invoke() {
        VideoComponentState.access$getLocaleProvider$p(this$0);
        Function0.invoke();
        LocalizationKt.toLocaleId(Function0.invoke(..));
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_1e;
        PresentedVideoPartial.getFallbackSources();
        if (if-nez(PresentedVideoPartial.getFallbackSources(..))) goto L_28;
      L_1e:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getFallbackSources();
      L_28:
        if (if-eqz(VideoComponentStyle.getFallbackSources(..))) goto L_3d;
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getValue();
        Map.getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        return Map.getOrDefault(..);
      L_3d:
        return 0;
    }

    public Object invoke() {
        VideoComponentState$fallbackImageUrls$2.invoke();
        return VideoComponentState$fallbackImageUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$fallbackUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$fallbackUrls$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$fallbackUrls$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ImageUrls invoke() {
        VideoComponentState.access$getDarkMode(this$0);
        if (if-eqz(VideoComponentState.access$getDarkMode(..))) goto L_27;
        VideoComponentState.access$getFallbackImageUrls(this$0);
        if (if-eqz(VideoComponentState.access$getFallbackImageUrls(..))) goto L_19;
        ThemeImageUrls.getDark();
        if (if-nez(ThemeImageUrls.getDark(..))) goto L_18;
      L_18:
        return ThemeImageUrls.getDark(..);
      L_19:
        VideoComponentState.access$getFallbackImageUrls(this$0);
        if (if-eqz(VideoComponentState.access$getFallbackImageUrls(..))) goto L_26;
        ThemeImageUrls.getLight();
        return ThemeImageUrls.getLight(..);
      L_26:
        return 0;
      L_27:
        VideoComponentState.access$getFallbackImageUrls(this$0);
        if (if-eqz(VideoComponentState.access$getFallbackImageUrls(..))) goto L_32;
        ThemeImageUrls.getLight();
        return ThemeImageUrls.getLight(..);
      L_32:
        return 0;
    }

    public Object invoke() {
        VideoComponentState$fallbackUrls$2.invoke();
        return VideoComponentState$fallbackUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$imageAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$imageAspectRatio$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$imageAspectRatio$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        this$0.getFallbackUrls();
        if (if-nez(VideoComponentState.getFallbackUrls(..))) goto L_a;
        return 0;
      L_a:
        0.getWidth-pVg5ArA();
        ba4.s(ImageUrls.getWidth-pVg5ArA(..));
        0.getHeight-pVg5ArA();
        ba4.s(ImageUrls.getHeight-pVg5ArA(..));
        Float.valueOf(ba4.s(..));
        return Float.valueOf(..);
    }

    public Object invoke() {
        VideoComponentState$imageAspectRatio$2.invoke();
        return VideoComponentState$imageAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$margin$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$margin$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_1f;
        PresentedVideoPartial.getPartial(..).getMargin();
        if (if-eqz(PartialVideoComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialVideoComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getMargin();
        return VideoComponentStyle.getMargin(..);
    }

    public Object invoke() {
        VideoComponentState$margin$2.invoke();
        return VideoComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$marginAdjustedAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$marginAdjustedAspectRatio$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$marginAdjustedAspectRatio$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final AspectRatio invoke() {
        this$0.getSizePlusMargin();
        Size.getHeight();
        if (if-eqz(v1)) goto L_44;
        Size.getWidth();
        if (if-eqz(v1)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(1)) goto L_1f;
        return 0;
      L_1f:
        if (if-eqz(1)) goto L_40;
        Size.getWidth(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        Size.getHeight(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        new AspectRatio(SizeConstraint$Fixed.getValue-pVg5ArA(..), 1);
        return new AspectRatio(..);
      L_40:
        ra0.d();
        return 0;
      L_44:
        if (if-eqz(SizeConstraint$Fixed.getValue-pVg5ArA(..))) goto L_49;
      L_49:
      L_4b:
        if (if-eqz(1)) goto L_4e;
        return 0;
      L_4e:
        ra0.d();
        return 0;
    }

    public Object invoke() {
        VideoComponentState$marginAdjustedAspectRatio$2.invoke();
        return VideoComponentState$marginAdjustedAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$overlay$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$overlay$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$overlay$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedVideoPartial.getOverlay();
        if (if-nez(PresentedVideoPartial.getOverlay(..))) goto L_f;
      L_f:
        return PresentedVideoPartial.getOverlay(..);
      L_10:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getOverlay();
        return VideoComponentStyle.getOverlay(..);
    }

    public Object invoke() {
        VideoComponentState$overlay$2.invoke();
        return VideoComponentState$overlay$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$padding$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$padding$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_1f;
        PresentedVideoPartial.getPartial(..).getPadding();
        if (if-eqz(PartialVideoComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialVideoComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getPadding();
        return VideoComponentStyle.getPadding(..);
    }

    public Object invoke() {
        VideoComponentState$padding$2.invoke();
        return VideoComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$presentedPartial$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$presentedPartial$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedVideoPartial invoke() {
        VideoComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(VideoComponentState.access$getWindowSize(..));
        VideoComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getOverrides();
        VideoComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        VideoComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        VideoComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        new ConditionContext(0, Function0.invoke(..), 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(VideoComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        VideoComponentState$presentedPartial$2.invoke();
        return VideoComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$shadow$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$shadow$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ShadowStyles invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedVideoPartial.getShadow();
        if (if-nez(PresentedVideoPartial.getShadow(..))) goto L_f;
      L_f:
        return PresentedVideoPartial.getShadow(..);
      L_10:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getShadow();
        return VideoComponentStyle.getShadow(..);
    }

    public Object invoke() {
        VideoComponentState$shadow$2.invoke();
        return VideoComponentState$shadow$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$shape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$shape$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$shape$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_1c;
        PresentedVideoPartial.getPartial(..).getMaskShape();
        if (if-eqz(PartialVideoComponent.getMaskShape(..))) goto L_1c;
        ShapeKt.toShape(PartialVideoComponent.getMaskShape(..));
        if (if-nez(ShapeKt.toShape(..))) goto L_1b;
      L_1b:
        return ShapeKt.toShape(..);
      L_1c:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getShape();
        return VideoComponentStyle.getShape(..);
    }

    public Object invoke() {
        VideoComponentState$shape$2.invoke();
        return VideoComponentState$shape$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$size$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$size$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_14;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_14;
        PresentedVideoPartial.getPartial(..).getSize();
        if (if-nez(PartialVideoComponent.getSize(..))) goto L_1e;
      L_14:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getSize();
      L_1e:
        this$0.getVideoUrls();
        VideoComponentState.access$getDensity(this$0);
        VideoComponentState.access$adjustForVideo(this$0, VideoComponentStyle.getSize(..), VideoComponentState.getVideoUrls(..), VideoComponentState.access$getDensity(..));
        return VideoComponentState.access$adjustForVideo(..);
    }

    public Object invoke() {
        VideoComponentState$size$2.invoke();
        return VideoComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$sizePlusMargin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$sizePlusMargin$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$sizePlusMargin$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        this$0.getSize();
        this$0.getMargin();
        VideoComponentState.access$getLayoutDirection(this$0);
        SizeKt.addMargin(VideoComponentState.getSize(..), VideoComponentState.getMargin(..), VideoComponentState.access$getLayoutDirection(..));
        return SizeKt.addMargin(..);
    }

    public Object invoke() {
        VideoComponentState$sizePlusMargin$2.invoke();
        return VideoComponentState$sizePlusMargin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$themeVideoUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$themeVideoUrls$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$themeVideoUrls$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ThemeVideoUrls invoke() {
        VideoComponentState.access$getLocaleProvider$p(this$0);
        Function0.invoke();
        LocalizationKt.toLocaleId(Function0.invoke(..));
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_34;
        PresentedVideoPartial.getSources();
        if (if-eqz(PresentedVideoPartial.getSources(..))) goto L_34;
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        PresentedVideoPartial.getSources(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        PresentedVideoPartial.getSources(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        if (if-nez(Map.getOrDefault(..))) goto L_33;
      L_33:
        return Map.getOrDefault(..);
      L_34:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getSources();
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        VideoComponentStyle.getSources(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        VideoComponentStyle.getSources(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        return Map.getOrDefault(..);
    }

    public Object invoke() {
        VideoComponentState$themeVideoUrls$2.invoke();
        return VideoComponentState$themeVideoUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$videoAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$videoAspectRatio$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$videoAspectRatio$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        this$0.getVideoUrls();
        VideoComponentState.getVideoUrls(..).getWidth-pVg5ArA();
        ba4.s(VideoUrls.getWidth-pVg5ArA(..));
        this$0.getVideoUrls();
        VideoComponentState.getVideoUrls(..).getHeight-pVg5ArA();
        ba4.s(VideoUrls.getHeight-pVg5ArA(..));
        Float.valueOf(ba4.s(..));
        return Float.valueOf(..);
    }

    public Object invoke() {
        VideoComponentState$videoAspectRatio$2.invoke();
        return VideoComponentState$videoAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$videoUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$videoUrls$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$videoUrls$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final VideoUrls invoke() {
        VideoComponentState.access$getDarkMode(this$0);
        if (if-eqz(VideoComponentState.access$getDarkMode(..))) goto L_20;
        VideoComponentState.access$getThemeVideoUrls(this$0);
        ThemeVideoUrls.getDark();
        if (if-nez(ThemeVideoUrls.getDark(..))) goto L_1f;
        VideoComponentState.access$getThemeVideoUrls(this$0);
      L_1a:
        ThemeVideoUrls.getLight();
        return ThemeVideoUrls.getLight(..);
      L_1f:
        return ThemeVideoUrls.getDark(..);
      L_20:
        VideoComponentState.access$getThemeVideoUrls(this$0);
    }

    public Object invoke() {
        VideoComponentState$videoUrls$2.invoke();
        return VideoComponentState$videoUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentState$visible$2 extends Lambda {
    final VideoComponentState this$0;

    public VideoComponentState$visible$2(VideoComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        VideoComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(VideoComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedVideoPartial.getPartial();
        if (if-eqz(PresentedVideoPartial.getPartial(..))) goto L_19;
        PresentedVideoPartial.getPartial(..).getVisible();
        if (if-eqz(PartialVideoComponent.getVisible(..))) goto L_19;
        PartialVideoComponent.getVisible(..).booleanValue();
      L_19:
        VideoComponentState.access$getStyle$p(this$0);
        VideoComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(VideoComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        VideoComponentState$visible$2.invoke();
        return VideoComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1.invoke();
        return VideoComponentStateKt$rememberUpdatedVideoComponentState$1$1.invoke(..);
    }

    public final vh3 invoke() {
        $paywallState.getLocale();
        return PaywallState$Loaded$Components.getLocale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1.invoke();
        return VideoComponentStateKt$rememberUpdatedVideoComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        $paywallState.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1.invoke();
        return VideoComponentStateKt$rememberUpdatedVideoComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1.invoke();
        return VideoComponentStateKt$rememberUpdatedVideoComponentState$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1.invoke();
        return VideoComponentStateKt$rememberUpdatedVideoComponentState$5$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$1 extends Lambda {
    public static final VideoComponentViewKt$VideoComponentView$1 INSTANCE;

    static <clinit>() {
        new VideoComponentViewKt$VideoComponentView$1();
        INSTANCE = new VideoComponentViewKt$VideoComponentView$1(..);
        return;
    }

    public VideoComponentViewKt$VideoComponentView$1() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, AspectRatio p1) {
        p0.getClass();
        p1.getClass();
        AspectRatioKt.aspectRatio(p0, p1);
        return AspectRatioKt.aspectRatio(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$VideoComponentView$1.invoke(p0, p1);
        return VideoComponentViewKt$VideoComponentView$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$2$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public VideoComponentViewKt$VideoComponentView$2$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        VideoComponentViewKt.access$VideoComponentView$lambda$3($composeShape$delegate);
        ShadowKt.shadow(p0, p1, VideoComponentViewKt.access$VideoComponentView$lambda$3(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$VideoComponentView$2$1.invoke(p0, p1);
        return VideoComponentViewKt$VideoComponentView$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$3$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public VideoComponentViewKt$VideoComponentView$3$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        VideoComponentViewKt.access$VideoComponentView$lambda$3($composeShape$delegate);
        BorderKt.border(p0, p1, VideoComponentViewKt.access$VideoComponentView$lambda$3(..));
        p1.getWidth-D9Ej5fM();
        qa7.Q(BorderKt.border(..), BorderStyle.getWidth-D9Ej5fM(..));
        return qa7.Q(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$VideoComponentView$3$1.invoke(p0, p1);
        return VideoComponentViewKt$VideoComponentView$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$4$1 extends Lambda {
    final uy3 $isVisible$delegate;
    final View $view;

    public VideoComponentViewKt$VideoComponentView$4$1(View p0, uy3 p1) {
        $view = p0;
        $isVisible$delegate = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VideoComponentViewKt$VideoComponentView$4$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(t53 p0) {
        p0.getClass();
        ls2.g(p0, 1);
        $view.getWidth();
        $view.getHeight();
        VideoComponentViewKt.isVisibleInViewport(ls2.g(..), View.getWidth(..), View.getHeight(..));
        VideoComponentViewKt.access$VideoComponentView$lambda$6($isVisible$delegate, VideoComponentViewKt.isVisibleInViewport(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$5$1 extends FunctionReferenceImpl {
    public static final VideoComponentViewKt$VideoComponentView$5$1 INSTANCE;

    static <clinit>() {
        new VideoComponentViewKt$VideoComponentView$5$1();
        INSTANCE = new VideoComponentViewKt$VideoComponentView$5$1(..);
        return;
    }

    public VideoComponentViewKt$VideoComponentView$5$1() {
        new FunctionReferenceImpl(2, AspectRatioKt.class, "aspectRatio", "aspectRatio(Landroidx/compose/ui/Modifier;Lcom/revenuecat/purchases/ui/revenuecatui/components/modifier/AspectRatio;)Landroidx/compose/ui/Modifier;", 1);
        return;
    }

    public final av3 invoke(av3 p0, AspectRatio p1) {
        p0.getClass();
        p1.getClass();
        AspectRatioKt.aspectRatio(p0, p1);
        return AspectRatioKt.aspectRatio(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$VideoComponentView$5$1.invoke(p0, p1);
        return VideoComponentViewKt$VideoComponentView$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$5$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$5$2 extends AdaptedFunctionReference {
    public static final VideoComponentViewKt$VideoComponentView$5$2 INSTANCE;

    static <clinit>() {
        new VideoComponentViewKt$VideoComponentView$5$2();
        INSTANCE = new VideoComponentViewKt$VideoComponentView$5$2(..);
        return;
    }

    public VideoComponentViewKt$VideoComponentView$5$2() {
        new AdaptedFunctionReference(2, OverlayKt.class, "overlay", "overlay(Landroidx/compose/ui/Modifier;Lcom/revenuecat/purchases/ui/revenuecatui/components/properties/ColorStyle;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", 1);
        return;
    }

    public final av3 invoke(av3 p0, ColorStyle p1) {
        p0.getClass();
        p1.getClass();
        OverlayKt.overlay$default(p0, p1, 0, 2, 0);
        return OverlayKt.overlay$default(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$VideoComponentView$5$2.invoke(p0, p1);
        return VideoComponentViewKt$VideoComponentView$5$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$5$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$5$3$1 extends Lambda {
    final uy3 $videoReady$delegate;

    public VideoComponentViewKt$VideoComponentView$5$3$1(uy3 p0) {
        $videoReady$delegate = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentViewKt$VideoComponentView$5$3$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        VideoComponentViewKt.access$VideoComponentView$lambda$9($videoReady$delegate, 1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$6
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$6 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final FileRepository $repository;
    final PaywallState$Loaded$Components $state;
    final VideoComponentStyle $style;

    public VideoComponentViewKt$VideoComponentView$6(VideoComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, FileRepository p3, int p4, int p5) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $repository = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VideoComponentViewKt$VideoComponentView$6.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VideoComponentViewKt.VideoComponentView($style, $state, $modifier, $repository, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$VideoComponentView$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$VideoComponentView$composeShape$2$1 extends Lambda {
    final VideoComponentState $videoState;

    public VideoComponentViewKt$VideoComponentView$composeShape$2$1(VideoComponentState p0) {
        $videoState = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $videoState.getShape();
        if (if-nez(VideoComponentState.getShape(..))) goto L_a;
      L_a:
        return np3.O;
    }

    public Object invoke() {
        VideoComponentViewKt$VideoComponentView$composeShape$2$1.invoke();
        return VideoComponentViewKt$VideoComponentView$composeShape$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$cacheVideo$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$cacheVideo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public VideoComponentViewKt$cacheVideo$1(nv0 p0) {
        new ContinuationImpl(p0);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        VideoComponentViewKt.cacheVideo(0, 0, 0, this);
        return VideoComponentViewKt.cacheVideo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$rememberVideoContentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$rememberVideoContentState$1$1 extends SuspendLambda {
    final FileRepository $repository;
    final VideoUrls $videoUrls;
    private Object L$0;
    int label;

    public VideoComponentViewKt$rememberVideoContentState$1$1(VideoUrls p0, FileRepository p1, nv0 p2) {
        $videoUrls = p0;
        $repository = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new VideoComponentViewKt$rememberVideoContentState$1$1($videoUrls, $repository, p1);
        L$0 = p0;
        return new VideoComponentViewKt$rememberVideoContentState$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1.invoke(p0, p1);
        return VideoComponentViewKt$rememberVideoContentState$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1.create(p0, p1);
        VideoComponentViewKt$rememberVideoContentState$1$1.invokeSuspend(Unit.a);
        return VideoComponentViewKt$rememberVideoContentState$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_42;
        b.b(p0);
        new VideoComponentViewKt$rememberVideoContentState$1$1$1($videoUrls, $repository, 0);
        BuildersKt.d(L$0, 0, 0, new VideoComponentViewKt$rememberVideoContentState$1$1$1(..), 3);
        $videoUrls.getUrlLowRes();
        if (if-eqz(VideoUrls.getUrlLowRes(..))) goto L_3f;
        $videoUrls.getUrl();
        VideoUrls.getUrlLowRes(..).equals(VideoUrls.getUrl(..));
        if (if-nez(Object.equals(..))) goto L_30;
      L_30:
      L_31:
        if (if-eqz(0)) goto L_3f;
        new VideoComponentViewKt$rememberVideoContentState$1$1$3$1(0, $videoUrls, $repository, 0);
        BuildersKt.d(L$0, 0, 0, new VideoComponentViewKt$rememberVideoContentState$1$1$3$1(..), 3);
      L_3f:
        return Unit.a;
      L_42:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$rememberVideoContentState$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$rememberVideoContentState$1$1$1 extends SuspendLambda {
    final FileRepository $repository;
    final VideoUrls $videoUrls;
    int label;

    public VideoComponentViewKt$rememberVideoContentState$1$1$1(VideoUrls p0, FileRepository p1, nv0 p2) {
        $videoUrls = p0;
        $repository = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new VideoComponentViewKt$rememberVideoContentState$1$1$1($videoUrls, $repository, p1);
        return new VideoComponentViewKt$rememberVideoContentState$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1$1.invoke(p0, p1);
        return VideoComponentViewKt$rememberVideoContentState$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1$1.create(p0, p1);
        VideoComponentViewKt$rememberVideoContentState$1$1$1.invokeSuspend(Unit.a);
        return VideoComponentViewKt$rememberVideoContentState$1$1$1.invokeSuspend(..);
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
        $videoUrls.getUrl();
        $videoUrls.getChecksum();
        label = 1;
        VideoComponentViewKt.cacheVideo(VideoUrls.getUrl(..), VideoUrls.getChecksum(..), $repository, 0);
        if (if-ne(VideoComponentViewKt.cacheVideo(..), CoroutineSingletons.d)) goto L_2e;
        return CoroutineSingletons.d;
      L_2e:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$rememberVideoContentState$1$1$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$rememberVideoContentState$1$1$3$1 extends SuspendLambda {
    final URL $it;
    final FileRepository $repository;
    final VideoUrls $videoUrls;
    int label;

    public VideoComponentViewKt$rememberVideoContentState$1$1$3$1(URL p0, VideoUrls p1, FileRepository p2, nv0 p3) {
        $it = p0;
        $videoUrls = p1;
        $repository = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new VideoComponentViewKt$rememberVideoContentState$1$1$3$1($it, $videoUrls, $repository, p1);
        return new VideoComponentViewKt$rememberVideoContentState$1$1$3$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1$3$1.invoke(p0, p1);
        return VideoComponentViewKt$rememberVideoContentState$1$1$3$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        VideoComponentViewKt$rememberVideoContentState$1$1$3$1.create(p0, p1);
        VideoComponentViewKt$rememberVideoContentState$1$1$3$1.invokeSuspend(Unit.a);
        return VideoComponentViewKt$rememberVideoContentState$1$1$3$1.invokeSuspend(..);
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
        $videoUrls.getChecksumLowRes();
        label = 1;
        VideoComponentViewKt.cacheVideo($it, VideoUrls.getChecksumLowRes(..), $repository, 0);
        if (if-ne(VideoComponentViewKt.cacheVideo(..), CoroutineSingletons.d)) goto L_2a;
        return CoroutineSingletons.d;
      L_2a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1 extends Lambda {
    final FileRepository $repository;
    final VideoUrls $videoUrls;

    public VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1(VideoUrls p0, FileRepository p1) {
        $videoUrls = p0;
        $repository = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1.invoke();
        return VideoComponentViewKt$rememberVideoContentState$videoUrl$1$1.invoke(..);
    }

    public final URI invoke() {
        VideoComponentViewKt.resolveVideoUrl($videoUrls, $repository);
        return VideoComponentViewKt.resolveVideoUrl(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoPlaybackState$Creator
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoPlaybackState$Creator {
    public VideoPlaybackState$Creator() {
        new Object();
        return;
    }

    public final VideoPlaybackState createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_11;
      L_11:
      L_12:
        new VideoPlaybackState(Parcel.readInt(..), 0);
        return new VideoPlaybackState(..);
    }

    public Object createFromParcel(Parcel p0) {
        VideoPlaybackState$Creator.createFromParcel(p0);
        return VideoPlaybackState$Creator.createFromParcel(..);
    }

    public final VideoPlaybackState[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        VideoPlaybackState$Creator.newArray(p0);
        return VideoPlaybackState$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$1$1 extends SuspendLambda {
    final boolean $autoPlay;
    final uy3 $videoView;
    int label;

    public VideoViewKt$Video$1$1(uy3 p0, boolean p1, nv0 p2) {
        $videoView = p0;
        $autoPlay = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new VideoViewKt$Video$1$1($videoView, $autoPlay, p1);
        return new VideoViewKt$Video$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        VideoViewKt$Video$1$1.invoke(p0, p1);
        return VideoViewKt$Video$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        VideoViewKt$Video$1$1.create(p0, p1);
        VideoViewKt$Video$1$1.create(..).invokeSuspend(Unit.a);
        return VideoViewKt$Video$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_1e;
        b.b(p0);
        $videoView.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_1b;
        zt5.getValue(..).setAutoStart($autoPlay);
        zt5.getValue(..).startIfNeeded();
      L_1b:
        return Unit.a;
      L_1e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$2$1 extends Lambda {
    final String $key;
    final Map $savedState;
    final uy3 $videoView;

    public VideoViewKt$Video$2$1(uy3 p0, Map p1, String p2) {
        $videoView = p0;
        $savedState = p1;
        $key = p2;
        new Lambda(1);
        return;
    }

    public final ae1 invoke(be1 p0) {
        p0.getClass();
        new VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1($videoView, $savedState, $key);
        return new VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1(..);
    }

    public Object invoke(Object p0) {
        VideoViewKt$Video$2$1.invoke(p0);
        return VideoViewKt$Video$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

public final class VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1 {
    final String $key$inlined;
    final Map $savedState$inlined;
    final uy3 $videoView$inlined;

    public VideoViewKt$Video$2$1$invoke$$inlined$onDispose$1(uy3 p0, Map p1, String p2) {
        $videoView$inlined = p0;
        $savedState$inlined = p1;
        $key$inlined = p2;
        new Object();
        return;
    }

    public void dispose() {
        $videoView$inlined.getValue();
        if (if-eqz(zt5.getValue(..))) goto L_22;
        zt5.getValue(..).getPlaybackState();
        TextureVideoView$PlaybackState.getPositionMs();
        TextureVideoView$PlaybackState.getPlayWhenReady();
        new VideoPlaybackState(TextureVideoView$PlaybackState.getPositionMs(..), TextureVideoView$PlaybackState.getPlayWhenReady(..));
        $savedState$inlined.put($key$inlined, new VideoPlaybackState(..));
      L_22:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$3$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$3$1$1 extends Lambda {
    final boolean $autoPlay;
    final String $key;
    final boolean $loop;
    final boolean $muteAudio;
    final Function0 $onReady;
    final Map $savedState;
    final TextureVideoView$ScaleType $scaleType;
    final boolean $showControls;
    final String $videoUri;
    final uy3 $videoView;

    public VideoViewKt$Video$3$1$1(Map p0, String p1, boolean p2, String p3, boolean p4, boolean p5, uy3 p6, TextureVideoView$ScaleType p7, boolean p8, Function0 p9) {
        $savedState = p0;
        $key = p1;
        $autoPlay = p2;
        $videoUri = p3;
        $showControls = p4;
        $muteAudio = p5;
        $videoView = p6;
        $scaleType = p7;
        $loop = p8;
        $onReady = p9;
        new Lambda(1);
        return;
    }

    public final TextureVideoView invoke(Context p0) {
        p0.getClass();
        $savedState.get($key);
        if (if-nez(Map.get(..))) goto L_17;
        new VideoPlaybackState(0, $autoPlay);
      L_17:
        new VideoPlaybackState(..).getPositionMs();
        new VideoPlaybackState(..).getPositionMs();
        Math.max(VideoPlaybackState.getPositionMs(..), VideoPlaybackState.getPositionMs(..));
        if (if-lez(Math.max(..))) goto L_2a;
        new VideoPlaybackState(..).getPlayWhenReady();
      L_2a:
      L_2c:
        Uri.parse($videoUri);
        new TextureVideoView(p0, 0, $showControls, $muteAudio, 2, 0);
        $videoView.setValue(new TextureVideoView(..));
        new TextureVideoView(..).setScaleType($scaleType);
        new TextureVideoView(..).setLooping($loop);
        new TextureVideoView(..).setAutoStart($autoPlay);
        new TextureVideoView(..).setOnReadyCallback($onReady);
        new TextureVideoView(..).setVideoURI(Uri.parse(..));
        if (if-lez(Math.max(..))) goto L_63;
        new TextureVideoView$PlaybackState(Math.max(..), $autoPlay);
        new TextureVideoView(..).setPlaybackState(new TextureVideoView$PlaybackState(..));
      L_63:
        return new TextureVideoView(..);
    }

    public Object invoke(Object p0) {
        VideoViewKt$Video$3$1$1.invoke(p0);
        return VideoViewKt$Video$3$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$3$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$3$2$1 extends Lambda {
    final String $key;
    final Map $savedState;
    final uy3 $videoView;

    public VideoViewKt$Video$3$2$1(uy3 p0, Map p1, String p2) {
        $videoView = p0;
        $savedState = p1;
        $key = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VideoViewKt$Video$3$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(TextureVideoView p0) {
        p0.getClass();
        p0.getPlaybackState();
        TextureVideoView$PlaybackState.getPositionMs();
        TextureVideoView$PlaybackState.getPlayWhenReady();
        new VideoPlaybackState(TextureVideoView$PlaybackState.getPositionMs(..), TextureVideoView$PlaybackState.getPlayWhenReady(..));
        $savedState.put($key, new VideoPlaybackState(..));
        p0.release();
        $videoView.setValue(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$3$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$3$3$1 extends Lambda {
    final Function0 $onReady;
    final uy3 $videoView;

    public VideoViewKt$Video$3$3$1(uy3 p0, Function0 p1) {
        $videoView = p0;
        $onReady = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        VideoViewKt$Video$3$3$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(TextureVideoView p0) {
        p0.getClass();
        $videoView.setValue(p0);
        p0.setOnReadyCallback($onReady);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$4 extends Lambda {
    final int $$changed;
    final int $$default;
    final boolean $autoPlay;
    final boolean $loop;
    final av3 $modifier;
    final boolean $muteAudio;
    final Function0 $onReady;
    final TextureVideoView$ScaleType $scaleType;
    final boolean $showControls;
    final String $videoUri;

    public VideoViewKt$Video$4(TextureVideoView$ScaleType p0, String p1, boolean p2, boolean p3, boolean p4, boolean p5, av3 p6, Function0 p7, int p8, int p9) {
        $scaleType = p0;
        $videoUri = p1;
        $showControls = p2;
        $autoPlay = p3;
        $loop = p4;
        $muteAudio = p5;
        $modifier = p6;
        $onReady = p7;
        $$changed = p8;
        $$default = p9;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VideoViewKt$Video$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VideoViewKt.access$Video($scaleType, $videoUri, $showControls, $autoPlay, $loop, $muteAudio, $modifier, $onReady, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$Video$savedState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$Video$savedState$1 extends Lambda {
    public static final VideoViewKt$Video$savedState$1 INSTANCE;

    static <clinit>() {
        new VideoViewKt$Video$savedState$1();
        INSTANCE = new VideoViewKt$Video$savedState$1(..);
        return;
    }

    public VideoViewKt$Video$savedState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        VideoViewKt$Video$savedState$1.invoke();
        return VideoViewKt$Video$savedState$1.invoke(..);
    }

    public final Map invoke() {
        new LinkedHashMap();
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.video.VideoViewKt$VideoView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.video;

final class VideoViewKt$VideoView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final boolean $autoPlay;
    final ku0 $contentScale;
    final boolean $loop;
    final av3 $modifier;
    final boolean $muteAudio;
    final Function0 $onReady;
    final boolean $showControls;
    final String $videoUri;

    public VideoViewKt$VideoView$1(String p0, av3 p1, boolean p2, boolean p3, boolean p4, boolean p5, ku0 p6, Function0 p7, int p8, int p9) {
        $videoUri = p0;
        $modifier = p1;
        $showControls = p2;
        $autoPlay = p3;
        $loop = p4;
        $muteAudio = p5;
        $contentScale = p6;
        $onReady = p7;
        $$changed = p8;
        $$default = p9;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VideoViewKt$VideoView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VideoViewKt.VideoView($videoUri, $modifier, $showControls, $autoPlay, $loop, $muteAudio, $contentScale, $onReady, p0, ec4.S(..), $$default);
        return;
    }

}

