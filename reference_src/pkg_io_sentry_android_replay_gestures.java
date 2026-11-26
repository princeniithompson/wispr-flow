// Package bundle: io.sentry.android.replay.gestures (3 classes)

// ============================================================
// CLASS: io.sentry.android.replay.gestures.AppClass_272 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.gestures.AppClass_272
package io.sentry.android.replay.gestures;

public final class AppClass_272 /* orig: a */ {
    public Window$Callback d;
    public v5 e;
    public ReplayIntegration i;

    public final boolean a(MotionEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchTouchEvent(p0);
        return Window$Callback.dispatchTouchEvent(..);
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchGenericMotionEvent(p0);
        return Window$Callback.dispatchGenericMotionEvent(..);
    }

    public final boolean dispatchKeyEvent(KeyEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchKeyEvent(p0);
        return Window$Callback.dispatchKeyEvent(..);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchKeyShortcutEvent(p0);
        return Window$Callback.dispatchKeyShortcutEvent(..);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchPopulateAccessibilityEvent(p0);
        return Window$Callback.dispatchPopulateAccessibilityEvent(..);
    }

    public final boolean dispatchTouchEvent(MotionEvent p0) {
        if (if-eqz(p0)) goto L_40;
        MotionEvent.obtainNoHistory(p0);
        MotionEvent.obtainNoHistory(..).getClass();
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_28;
        if (if-eq(a, ReplayState.STARTED)) goto L_21;
        if (if-ne(a, ReplayState.RESUMED)) goto L_28;
      L_21:
        if (if-eqz(Q)) goto L_28;
        Q.i(MotionEvent.obtainNoHistory(..));
      L_28:
        MotionEvent.obtainNoHistory(..).recycle();
        e.getLogger();
        r0.d(SentryLevel.ERROR, "Error dispatching touch event", Q);
        MotionEvent.obtainNoHistory(..).recycle();
        throw this;
      L_40:
        a.a(p0);
        return a.a(..);
    }

    public final boolean dispatchTrackballEvent(MotionEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.dispatchTrackballEvent(p0);
        return Window$Callback.dispatchTrackballEvent(..);
    }

    public final void onActionModeFinished(ActionMode p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onActionModeFinished(p0);
        return;
    }

    public final void onActionModeStarted(ActionMode p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onActionModeStarted(p0);
        return;
    }

    public final void onAttachedToWindow() {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onAttachedToWindow();
        return;
    }

    public final void onContentChanged() {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onContentChanged();
        return;
    }

    public final boolean onCreatePanelMenu(int p0, Menu p1) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onCreatePanelMenu(p0, p1);
        return Window$Callback.onCreatePanelMenu(..);
    }

    public final View onCreatePanelView(int p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onCreatePanelView(p0);
        return Window$Callback.onCreatePanelView(..);
    }

    public final void onDetachedFromWindow() {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onDetachedFromWindow();
        return;
    }

    public final boolean onMenuItemSelected(int p0, MenuItem p1) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onMenuItemSelected(p0, p1);
        return Window$Callback.onMenuItemSelected(..);
    }

    public final boolean onMenuOpened(int p0, Menu p1) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onMenuOpened(p0, p1);
        return Window$Callback.onMenuOpened(..);
    }

    public final void onPanelClosed(int p0, Menu p1) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onPanelClosed(p0, p1);
        return;
    }

    public final void onPointerCaptureChanged(boolean p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onPointerCaptureChanged(p0);
        return;
    }

    public final boolean onPreparePanel(int p0, View p1, Menu p2) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onPreparePanel(p0, p1, p2);
        return Window$Callback.onPreparePanel(..);
    }

    public final void onProvideKeyboardShortcuts(List p0, Menu p1, int p2) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onProvideKeyboardShortcuts(p0, p1, p2);
        return;
    }

    public final boolean onSearchRequested() {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onSearchRequested();
        return Window$Callback.onSearchRequested(..);
    }

    public final boolean onSearchRequested(SearchEvent p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onSearchRequested(p0);
        return Window$Callback.onSearchRequested(..);
    }

    public final void onWindowAttributesChanged(WindowManager$LayoutParams p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onWindowAttributesChanged(p0);
        return;
    }

    public final void onWindowFocusChanged(boolean p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        d.onWindowFocusChanged(p0);
        return;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onWindowStartingActionMode(p0);
        return Window$Callback.onWindowStartingActionMode(..);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0, int p1) {
        if (if-nez(d)) goto L_6;
        return 0;
      L_6:
        0.onWindowStartingActionMode(p0, p1);
        return Window$Callback.onWindowStartingActionMode(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.gestures.AppClass_273 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.gestures.AppClass_273
package io.sentry.android.replay.gestures;

public final class AppClass_273 /* orig: b */ {
    public v5 d;
    public ReplayIntegration e;
    public ArrayList i;
    public AutoClosableReentrantLock v;

    public final void a(View p0) {
        a.z(p0);
        if (if-nez(a.z(..))) goto L_17;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", 0);
        return;
      L_17:
        SentryLevel.DEBUG.getCallback();
        if (if-nez(v2)) goto L_32;
        new Object();
        d = Window.getCallback(..);
        e = 0;
        i = e;
        VarHandle.storeStoreFence();
        SentryLevel.DEBUG.setCallback(new Object(..));
      L_32:
        return;
    }

    public final void b() {
        AutoClosableReentrantLock.a();
        i.iterator();
      L_c:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        ArrayList.iterator(..).next();
        Iterator.next(..).get();
        if (if-eqz(Reference.get(..))) goto L_c;
        b.c(Reference.get(..));
      L_26:
        i.clear();
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_2e:
        throw 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        throw i;
    }

    public final void c(View p0) {
        a.z(p0);
        if (if-nez(a.z(..))) goto L_17;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Window was null in stopGestureTracking", 0);
        return;
      L_17:
        SentryLevel.DEBUG.getCallback();
        if (if-eqz(0)) goto L_26;
        SentryLevel.DEBUG.setCallback(d);
      L_26:
        return;
    }

    public final void e(View p0, boolean p1) {
        p0.getClass();
        AutoClosableReentrantLock.a();
        if (if-eqz(p1)) goto L_1b;
        new WeakReference(p0);
        i.add(new WeakReference(..));
        b.a(p0);
      L_1b:
        b.c(p0);
        new GestureRecorder$onRootViewsChanged$1$1(p0);
        sk0.x(i, new GestureRecorder$onRootViewsChanged$1$1(..));
      L_26:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_2b:
        throw 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        throw p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.gestures.GestureRecorder$onRootViewsChanged$1$1
// ============================================================
package io.sentry.android.replay.gestures;

final class GestureRecorder$onRootViewsChanged$1$1 extends Lambda {
    public final View d;

    public GestureRecorder$onRootViewsChanged$1$1(View p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.get();
        Intrinsics.c(Reference.get(..), d);
        Boolean.valueOf(Intrinsics.c(..));
        return Boolean.valueOf(..);
    }

}

