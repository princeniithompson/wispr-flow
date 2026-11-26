// Package bundle: io.sentry.android.core.internal.gestures (9 classes)

// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_527 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_527
package io.sentry.android.core.internal.gestures;

public final class AppClass_527 /* orig: a */ {
    public e a;

    public final b a(View p0, float p1, float p2, UiElement$Type p3) {
        if (if-nez(p0)) goto L_5;
      L_5:
        if (if-ne(p3, UiElement$Type.CLICKABLE)) goto L_28;
        p0.isClickable();
        if (if-eqz(View.isClickable(..))) goto L_28;
        p0.getVisibility();
        if (if-nez(View.getVisibility(..))) goto L_28;
        g.b(p0);
        a.u(p0);
        new b(p0, a.u(..), g.b(..), 0, "old_view_system");
        return new b(..);
        return 0;
      L_28:
        if (if-ne(p3, UiElement$Type.SCROLLABLE)) goto L_7d;
        a.a();
        e.a(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_3e;
      L_3e:
        p0.getClass();
        ScrollingView.class.isAssignableFrom(Object.getClass(..));
      L_48:
        if (if-nez(Class.isAssignableFrom(..))) goto L_62;
        p0.getClass();
        AbsListView.class.isAssignableFrom(Object.getClass(..));
        if (if-nez(Class.isAssignableFrom(..))) goto L_62;
        p0.getClass();
        ScrollView.class.isAssignableFrom(Object.getClass(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_69;
      L_62:
        p0.getVisibility();
        if (if-nez(View.getVisibility(..))) goto L_69;
      L_69:
        if (if-eqz(1)) goto L_7d;
        g.b(p0);
        a.u(p0);
        new b(p0, a.u(..), g.b(..), 0, "old_view_system");
        return new b(..);
      L_7d:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_528 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_528
package io.sentry.android.core.internal.gestures;

public final class AppClass_528 /* orig: b */ {
    public final boolean dispatchGenericMotionEvent(MotionEvent p0) {
        return 0;
    }

    public final boolean dispatchKeyEvent(KeyEvent p0) {
        return 0;
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        return 0;
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent p0) {
        return 0;
    }

    public final boolean dispatchTouchEvent(MotionEvent p0) {
        return 0;
    }

    public final boolean dispatchTrackballEvent(MotionEvent p0) {
        return 0;
    }

    public final void onActionModeFinished(ActionMode p0) {
        return;
    }

    public final void onActionModeStarted(ActionMode p0) {
        return;
    }

    public final void onAttachedToWindow() {
        return;
    }

    public final void onContentChanged() {
        return;
    }

    public final boolean onCreatePanelMenu(int p0, Menu p1) {
        return 0;
    }

    public final View onCreatePanelView(int p0) {
        return 0;
    }

    public final void onDetachedFromWindow() {
        return;
    }

    public final boolean onMenuItemSelected(int p0, MenuItem p1) {
        return 0;
    }

    public final boolean onMenuOpened(int p0, Menu p1) {
        return 0;
    }

    public final void onPanelClosed(int p0, Menu p1) {
        return;
    }

    public final boolean onPreparePanel(int p0, View p1, Menu p2) {
        return 0;
    }

    public final boolean onSearchRequested() {
        return 0;
    }

    public final boolean onSearchRequested(SearchEvent p0) {
        return 0;
    }

    public final void onWindowAttributesChanged(WindowManager$LayoutParams p0) {
        return;
    }

    public final void onWindowFocusChanged(boolean p0) {
        return;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0) {
        return 0;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0, int p1) {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_529 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_529
package io.sentry.android.core.internal.gestures;

public abstract class AppClass_529 /* orig: c */ {
    public static final int[] a;

    static <clinit>() {
        SentryGestureListener$GestureType.values();
        a = SentryGestureListener$GestureType.values(..);
        Enum.ordinal();
        Enum.ordinal();
        Enum.ordinal();
        Enum.ordinal();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_530 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_530
package io.sentry.android.core.internal.gestures;

public final class AppClass_530 /* orig: d */ {
    public SentryGestureListener$GestureType a;
    public b b;
    public float c;
    public float d;

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_531 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_531
package io.sentry.android.core.internal.gestures;

public final class AppClass_531 /* orig: e */ {
    public SentryGestureListener$GestureType A;
    public final d B;
    public final WeakReference d;
    public final y0 e;
    public final SentryAndroidOptions i;
    public b v;
    public h1 w;

    public e(Activity p0, s3 p1, SentryAndroidOptions p2) {
        new Object();
        v = 0;
        w = 0;
        A = SentryGestureListener$GestureType.Unknown;
        new Object();
        a = SentryGestureListener$GestureType.Unknown;
        c = 0;
        d = 0;
        B = new Object(..);
        new WeakReference(p0);
        d = new WeakReference(..);
        e = p1;
        i = p2;
        return;
    }

    public final void a(b p0, SentryGestureListener$GestureType p1, Map p2, MotionEvent p3) {
        i.isEnableUserInteractionBreadcrumbs();
        if (if-nez(v5.isEnableUserInteractionBreadcrumbs(..))) goto L_9;
        return;
      L_9:
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_23;
        if (if-eq(Enum.ordinal(..), 2)) goto L_20;
        if (if-eq(Enum.ordinal(..), 3)) goto L_1d;
      L_1d:
      L_20:
      L_23:
      L_25:
        new f0();
        new f0(..).d(p3, "android:motionEvent");
        a.get();
        new f0(..).d(Reference.get(..), "android:view");
        new f();
        w = "user";
        "ui.".concat("click");
        B = String.concat(..);
        if (if-eqz(c)) goto L_58;
        new f(..).d(c, "view.id");
      L_58:
        if (if-eqz(b)) goto L_5f;
        new f(..).d(b, "view.class");
      L_5f:
        if (if-eqz(d)) goto L_66;
        new f(..).d(d, "view.tag");
      L_66:
        p2.entrySet();
        Map.entrySet(..).iterator();
      L_6e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8a;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        A.put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_8a:
        M = SentryLevel.INFO;
        e.j(new f(..), new f0(..));
        return;
    }

    public final View b(String p0) {
        d.get();
        if (if-nez(Reference.get(..))) goto L_22;
        i.getLogger();
        db0.j("Activity is null in ", p0, ". No breadcrumb captured.");
        r0.f(SentryLevel.DEBUG, db0.j(..), 0);
        return 0;
      L_22:
        SentryLevel.DEBUG.getWindow();
        if (if-nez(Activity.getWindow(..))) goto L_3a;
        v5.getLogger();
        db0.j("Window is null in ", db0.j(..), ". No breadcrumb captured.");
        r0.f(SentryLevel.DEBUG, db0.j(..), 0);
        return 0;
      L_3a:
        SentryLevel.DEBUG.getDecorView();
        if (if-nez(Window.getDecorView(..))) goto L_52;
        v5.getLogger();
        db0.j("DecorView is null in ", db0.j(..), ". No breadcrumb captured.");
        r0.f(SentryLevel.DEBUG, db0.j(..), 0);
        return 0;
      L_52:
        return SentryLevel.DEBUG;
    }

    public final void c(b p0, SentryGestureListener$GestureType p1) {
        if (if-ne(p1, A)) goto L_10;
        p0.equals(v);
        if (if-eqz(b.equals(..))) goto L_10;
      L_10:
      L_11:
        if (if-ne(p1, SentryGestureListener$GestureType.Click)) goto L_16;
      L_16:
        if (if-nez(0)) goto L_1a;
      L_18:
      L_1a:
      L_1b:
        i.isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_113;
        i.isEnableUserInteractionTracing();
        if (if-nez(v5.isEnableUserInteractionTracing(..))) goto L_2d;
      L_2d:
        d.get();
        if (if-nez(Reference.get(..))) goto L_45;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Activity is null, no transaction captured.", 0);
        return;
      L_45:
        if (if-eqz(c)) goto L_4a;
      L_4a:
        a.P(d, "UiElement.tag can't be null");
      L_51:
        if (if-eqz(w)) goto L_81;
        if (if-nez(0)) goto L_7c;
        w.c();
        if (if-nez(f1.c(..))) goto L_7c;
        i.getLogger();
        db0.j("The view with id: ", d, " already has an ongoing transaction assigned. Rescheduling finish");
        r0.f(SentryLevel.DEBUG, db0.j(..), 0);
        i.getIdleTimeout();
        if (if-eqz(v5.getIdleTimeout(..))) goto L_129;
        w.u();
        return;
      L_7c:
        w.d(SpanStatus.OK);
      L_81:
        new StringBuilder();
        Reference.get(..).getClass();
        Object.getClass(..).getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).append(".");
        new StringBuilder(..).append(d);
        new StringBuilder(..).toString();
        SentryLevel.DEBUG.ordinal();
        if (if-eq(c.a, " already has an ongoing transaction assigned. Rescheduling finish")) goto L_b6;
        if (if-eq(c.a, 2)) goto L_b3;
        if (if-eq(c.a, 3)) goto L_b0;
      L_b0:
      L_b3:
      L_b6:
      L_b8:
        "ui.action.".concat("click");
        new p6();
        g = " already has an ongoing transaction assigned. Rescheduling finish";
        i.getDeadlineTimeout();
        if (if-gtz(0L)) goto L_d2;
      L_d2:
        Long.valueOf(0, v8);
      L_d6:
        i = Long.valueOf(..);
        i.getIdleTimeout();
        h = v5.getIdleTimeout(..);
        b = " already has an ongoing transaction assigned. Rescheduling finish";
        new StringBuilder("auto.ui.gesture_listener.");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        e = StringBuilder.toString(..);
        new o6(StringBuilder.toString(..), TransactionNameSource.COMPONENT, String.concat(..), 0);
        e.w(new o6(..), new p6(..));
        new b6(3);
        i = w;
        e = y0.w(..);
        VarHandle.storeStoreFence();
        e.r(new b6(..));
        w = y0.w(..);
        v = v5.getIdleTimeout(..);
        A = SentryLevel.DEBUG;
        return;
      L_113:
        if (if-eqz(y0.w(..))) goto L_129;
        TransactionNameSource.COMPONENT.isEnableAutoTraceIdGeneration();
        if (if-eqz(SentryAndroidOptions.isEnableAutoTraceIdGeneration(..))) goto L_125;
        new l(24);
        e.r(new l(..));
      L_125:
        v = v5.getIdleTimeout(..);
        A = SentryLevel.DEBUG;
      L_129:
        return;
    }

    public final void d(SpanStatus p0) {
        if (if-eqz(w)) goto L_13;
        w.getStatus();
        if (if-nez(f1.getStatus(..))) goto L_10;
        w.o(p0);
      L_10:
        w.e();
      L_13:
        new e(6);
        e = this;
        VarHandle.storeStoreFence();
        e.r(new e(..));
        w = 0;
        if (if-eqz(v)) goto L_2c;
        v = 0;
      L_2c:
        A = SentryGestureListener$GestureType.Unknown;
        return;
    }

    public final boolean onDown(MotionEvent p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        b = 0;
        a = SentryGestureListener$GestureType.Unknown;
        c = 0;
        d = 0;
        p0.getX();
        c = MotionEvent.getX(..);
        p0.getY();
        d = MotionEvent.getY(..);
        return 0;
    }

    public final boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        a = SentryGestureListener$GestureType.Swipe;
        return 0;
    }

    public final void onLongPress(MotionEvent p0) {
        return;
    }

    public final boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        e.b("onScroll");
        if (if-eqz(e.b(..))) goto L_5b;
        if (if-nez(p0)) goto L_c;
      L_c:
        if (if-ne(a, SentryGestureListener$GestureType.Unknown)) goto L_5b;
        p0.getX();
        p0.getY();
        g.a(i, e.b(..), MotionEvent.getX(..), MotionEvent.getY(..), UiElement$Type.SCROLLABLE);
        if (if-nez(g.a(..))) goto L_38;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", MotionEvent.getX(..));
        a = SentryGestureListener$GestureType.Scroll;
        return 0;
      L_38:
        v5.getLogger();
        if (if-eqz(c)) goto L_43;
      L_43:
        a.P(d, "UiElement.tag can't be null");
      L_4a:
        "Scroll target found: ".concat(d);
        r0.f(SentryLevel.DEBUG, String.concat(..), "Scroll target found: ");
        b = SentryLevel.DEBUG;
        a = SentryGestureListener$GestureType.Scroll;
      L_5b:
        return 0;
    }

    public final void onShowPress(MotionEvent p0) {
        return;
    }

    public final boolean onSingleTapUp(MotionEvent p0) {
        e.b("onSingleTapUp");
        if (if-eqz(e.b(..))) goto L_36;
        if (if-nez(p0)) goto L_c;
      L_c:
        p0.getX();
        p0.getY();
        g.a(i, e.b(..), MotionEvent.getX(..), MotionEvent.getY(..), UiElement$Type.CLICKABLE);
        if (if-nez(g.a(..))) goto L_2c;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", MotionEvent.getX(..));
        return 0;
      L_2c:
        e.a("Unable to find click target. No breadcrumb captured.", SentryGestureListener$GestureType.Click, Collections.EMPTY_MAP, SentryLevel.DEBUG);
        e.c("Unable to find click target. No breadcrumb captured.", SentryGestureListener$GestureType.Click);
      L_36:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_532 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_532
package io.sentry.android.core.internal.gestures;

public final class AppClass_532 /* orig: f */ extends h {
    public i A;
    public Window$Callback e;
    public e i;
    public GestureDetectorCompat v;
    public v5 w;

    public final void a(MotionEvent p0) {
        a.onTouchEvent(p0);
        p0.getActionMasked();
        if (if-ne(MotionEvent.getActionMasked(..), 1)) goto L_7d;
        i.b("onUp");
        if (if-eqz(e.b(..))) goto L_7d;
        if (if-nez(b)) goto L_1f;
      L_1f:
        if (if-ne(a, SentryGestureListener$GestureType.Unknown)) goto L_36;
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", 0);
        return;
      L_36:
        SentryLevel.DEBUG.getX();
        SentryLevel.DEBUG.getY();
        Math.abs(MotionEvent.getX(..));
        Math.abs(MotionEvent.getY(..));
        if (if-lez(Math.abs(..))) goto L_5b;
        if (if-lez(MotionEvent.getX(..))) goto L_58;
      L_58:
      L_5b:
        if (if-lez("left")) goto L_62;
      L_62:
      L_64:
        Collections.singletonMap("direction", "up");
        e.a(b, a, Collections.singletonMap(..), SentryLevel.DEBUG);
        e.c(b, a);
        b = 0;
        a = SentryGestureListener$GestureType.Unknown;
        c = 0;
        d = 0;
      L_7d:
        return;
    }

    public final boolean dispatchTouchEvent(MotionEvent p0) {
        if (if-eqz(p0)) goto L_28;
        A.getClass();
        MotionEvent.obtain(p0);
        f.a(MotionEvent.obtain(..));
      L_10:
        MotionEvent.obtain(..).recycle();
        if (if-eqz(w)) goto L_10;
        w.getLogger();
        r0.d(SentryLevel.ERROR, "Error dispatching touch event", v2);
        MotionEvent.obtain(..).recycle();
        throw this;
      L_28:
        d.dispatchTouchEvent(p0);
        return Window$Callback.dispatchTouchEvent(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_533 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_533
package io.sentry.android.core.internal.gestures;

public abstract class AppClass_533 /* orig: g */ {
    public static final int[] a;

    static <clinit>() {
        a = 2;
        return;
    }

    public static b a(SentryAndroidOptions p0, View p1, float p2, float p3, UiElement$Type p4) {
        p0.getGestureTargetLocators();
        new LinkedList();
        new LinkedList(..).add(p1);
      L_d:
        new LinkedList(..).size();
        if (if-lez(LinkedList.size(..))) goto L_7d;
        new LinkedList(..).poll();
        if (if-nez(LinkedList.poll(..))) goto L_1c;
      L_1c:
        LinkedList.poll(..).getLocationOnScreen(g.a);
        LinkedList.poll(..).getWidth();
        LinkedList.poll(..).getHeight();
        if (if-ltz(v7)) goto L_d;
        if (if-gtz(v4)) goto L_d;
        if (if-ltz(v4)) goto L_d;
        if (if-gtz(g.a)) goto L_d;
        if (if-eqz(g.a)) goto L_5d;
      L_4d:
        LinkedList.poll(..).getChildCount();
        if (if-ge(0, ViewGroup.getChildCount(..))) goto L_5d;
        LinkedList.poll(..).getChildAt(0);
        new LinkedList(..).add(ViewGroup.getChildAt(..));
      L_5d:
        List.size();
        if (if-ge(0, List.size(..))) goto L_d;
        List.get(0);
        List.get(..).a(LinkedList.poll(..), p2, p3, p4);
        if (if-eqz(a.a(..))) goto L_7a;
        if (if-ne(p4, UiElement$Type.CLICKABLE)) goto L_75;
      L_75:
        if (if-ne(p4, UiElement$Type.SCROLLABLE)) goto L_7a;
        return a.a(..);
      L_7a:
      L_7d:
        return a.a(..);
    }

    public static String b(View p0) {
        p0.getId();
        if (if-eq(View.getId(..), -1)) goto L_24;
        if (if-nez(0xff000000)) goto L_12;
        if (if-nez(16777215)) goto L_24;
      L_12:
        p0.getContext();
        View.getContext(..).getResources();
        if (if-eqz(Context.getResources(..))) goto L_21;
        Context.getResources(..).getResourceEntryName(View.getId(..));
        return Resources.getResourceEntryName(..);
      L_21:
        return "";
      L_24:
        new Resources$NotFoundException();
        throw new Resources$NotFoundException(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.AppClass_534 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.gestures.AppClass_534
package io.sentry.android.core.internal.gestures;

public abstract class AppClass_534 /* orig: h */ {
    public final Window$Callback d;

    public h(Window$Callback p0) {
        new Object();
        d = p0;
        return;
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent p0) {
        d.dispatchGenericMotionEvent(p0);
        return Window$Callback.dispatchGenericMotionEvent(..);
    }

    public final boolean dispatchKeyEvent(KeyEvent p0) {
        d.dispatchKeyEvent(p0);
        return Window$Callback.dispatchKeyEvent(..);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent p0) {
        d.dispatchKeyShortcutEvent(p0);
        return Window$Callback.dispatchKeyShortcutEvent(..);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent p0) {
        d.dispatchPopulateAccessibilityEvent(p0);
        return Window$Callback.dispatchPopulateAccessibilityEvent(..);
    }

    public boolean dispatchTouchEvent(MotionEvent p0) {
        d.dispatchTouchEvent(p0);
        return Window$Callback.dispatchTouchEvent(..);
    }

    public final boolean dispatchTrackballEvent(MotionEvent p0) {
        d.dispatchTrackballEvent(p0);
        return Window$Callback.dispatchTrackballEvent(..);
    }

    public final void onActionModeFinished(ActionMode p0) {
        d.onActionModeFinished(p0);
        return;
    }

    public final void onActionModeStarted(ActionMode p0) {
        d.onActionModeStarted(p0);
        return;
    }

    public final void onAttachedToWindow() {
        d.onAttachedToWindow();
        return;
    }

    public void onContentChanged() {
        d.onContentChanged();
        return;
    }

    public final boolean onCreatePanelMenu(int p0, Menu p1) {
        d.onCreatePanelMenu(p0, p1);
        return Window$Callback.onCreatePanelMenu(..);
    }

    public final View onCreatePanelView(int p0) {
        d.onCreatePanelView(p0);
        return Window$Callback.onCreatePanelView(..);
    }

    public final void onDetachedFromWindow() {
        d.onDetachedFromWindow();
        return;
    }

    public final boolean onMenuItemSelected(int p0, MenuItem p1) {
        d.onMenuItemSelected(p0, p1);
        return Window$Callback.onMenuItemSelected(..);
    }

    public final boolean onMenuOpened(int p0, Menu p1) {
        d.onMenuOpened(p0, p1);
        return Window$Callback.onMenuOpened(..);
    }

    public final void onPanelClosed(int p0, Menu p1) {
        d.onPanelClosed(p0, p1);
        return;
    }

    public final boolean onPreparePanel(int p0, View p1, Menu p2) {
        d.onPreparePanel(p0, p1, p2);
        return Window$Callback.onPreparePanel(..);
    }

    public final boolean onSearchRequested() {
        d.onSearchRequested();
        return Window$Callback.onSearchRequested(..);
    }

    public final boolean onSearchRequested(SearchEvent p0) {
        d.onSearchRequested(p0);
        return Window$Callback.onSearchRequested(..);
    }

    public final void onWindowAttributesChanged(WindowManager$LayoutParams p0) {
        d.onWindowAttributesChanged(p0);
        return;
    }

    public final void onWindowFocusChanged(boolean p0) {
        d.onWindowFocusChanged(p0);
        return;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0) {
        d.onWindowStartingActionMode(p0);
        return Window$Callback.onWindowStartingActionMode(..);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode$Callback p0, int p1) {
        d.onWindowStartingActionMode(p0, p1);
        return Window$Callback.onWindowStartingActionMode(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.gestures.SentryGestureListener$GestureType
// ============================================================
package io.sentry.android.core.internal.gestures;

final class SentryGestureListener$GestureType extends Enum {
    private static final SentryGestureListener$GestureType[] $VALUES;
    public static final SentryGestureListener$GestureType Click;
    public static final SentryGestureListener$GestureType Scroll;
    public static final SentryGestureListener$GestureType Swipe;
    public static final SentryGestureListener$GestureType Unknown;

    private static SentryGestureListener$GestureType[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryGestureListener$GestureType("Click", 0);
        Click = new SentryGestureListener$GestureType(..);
        new SentryGestureListener$GestureType("Scroll", 1);
        Scroll = new SentryGestureListener$GestureType(..);
        new SentryGestureListener$GestureType("Swipe", 2);
        Swipe = new SentryGestureListener$GestureType(..);
        new SentryGestureListener$GestureType("Unknown", 3);
        Unknown = new SentryGestureListener$GestureType(..);
        SentryGestureListener$GestureType.$values();
        $VALUES = SentryGestureListener$GestureType.$values(..);
        return;
    }

    private SentryGestureListener$GestureType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryGestureListener$GestureType valueOf(String p0) {
        Enum.valueOf(SentryGestureListener$GestureType.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryGestureListener$GestureType[] values() {
        SentryGestureListener$GestureType[].clone();
        return SentryGestureListener$GestureType[].clone(..);
    }

}

