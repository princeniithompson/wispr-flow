// Package bundle: io.sentry.android.fragment (5 classes)

// ============================================================
// CLASS: io.sentry.android.fragment.FragmentLifecycleIntegration
// ============================================================
package io.sentry.android.fragment;

public final class FragmentLifecycleIntegration {
    public final Application d;
    public final Set e;
    public final boolean i;
    public s3 v;
    public v5 w;

    static <clinit>() {
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-android-fragment", "8.30.0");
        return;
    }

    public FragmentLifecycleIntegration(Application p0) {
        p0.getClass();
        FragmentLifecycleState.Companion.getClass();
        FragmentLifecycleState.access$getStates$cp();
        new FragmentLifecycleIntegration(p0, FragmentLifecycleState.access$getStates$cp(..), 0);
        return;
    }

    public FragmentLifecycleIntegration(Application p0, Set p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        d = p0;
        e = p1;
        i = p2;
        return;
    }

    public FragmentLifecycleIntegration(Application p0, boolean p1, boolean p2) {
        p0.getClass();
        FragmentLifecycleState.Companion.getClass();
        FragmentLifecycleState.access$getStates$cp();
        if (if-eqz(p1)) goto L_f;
      L_f:
      L_10:
        if (if-nez(0)) goto L_14;
      L_14:
        new FragmentLifecycleIntegration(p0, EmptySet.d, p2);
        return;
    }

    public final void K(v5 p0) {
        v = s3.a;
        w = p0;
        d.registerActivityLifecycleCallbacks(this);
        p0.getLogger();
        r0.f(SentryLevel.DEBUG, "FragmentLifecycleIntegration installed.", 0);
        a.a("FragmentLifecycle");
        return;
    }

    public final void close() {
        d.unregisterActivityLifecycleCallbacks(this);
        if (if-eqz(w)) goto L_21;
        if (if-eqz(w)) goto L_1a;
        w.getLogger();
        r0.f(SentryLevel.DEBUG, "FragmentLifecycleIntegration removed.", 0);
        return;
      L_1a:
        Intrinsics.i("options");
        throw 0;
      L_21:
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_4e;
        0.getSupportFragmentManager();
        if (if-eqz(r32.getSupportFragmentManager(..))) goto L_4e;
        if (if-eqz(v)) goto L_48;
        e.getClass();
        new Object();
        a = v;
        b = e;
        c = i;
        new WeakHashMap();
        d = new WeakHashMap(..);
        VarHandle.storeStoreFence();
        new Object();
        a = new Object(..);
        VarHandle.storeStoreFence();
        e.add(new Object(..));
        return;
      L_48:
        Intrinsics.i("scopes");
        throw e;
      L_4e:
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        p0.getClass();
        return;
    }

    public final void onActivityPaused(Activity p0) {
        p0.getClass();
        return;
    }

    public final void onActivityResumed(Activity p0) {
        p0.getClass();
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public final void onActivityStarted(Activity p0) {
        p0.getClass();
        return;
    }

    public final void onActivityStopped(Activity p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.fragment.FragmentLifecycleState
// ============================================================
package io.sentry.android.fragment;

public final class FragmentLifecycleState extends Enum {
    private static final FragmentLifecycleState[] $VALUES;
    public static final FragmentLifecycleState ATTACHED;
    public static final FragmentLifecycleState CREATED;
    public static final a Companion;
    public static final FragmentLifecycleState DESTROYED;
    public static final FragmentLifecycleState DETACHED;
    public static final FragmentLifecycleState PAUSED;
    public static final FragmentLifecycleState RESUMED;
    public static final FragmentLifecycleState SAVE_INSTANCE_STATE;
    public static final FragmentLifecycleState STARTED;
    public static final FragmentLifecycleState STOPPED;
    public static final FragmentLifecycleState VIEW_CREATED;
    public static final FragmentLifecycleState VIEW_DESTROYED;
    private static final Set states;
    private final String breadcrumbName;

    private static final FragmentLifecycleState[] $values() {
        return v0;
    }

    static <clinit>() {
        new FragmentLifecycleState("ATTACHED", 0, "attached");
        ATTACHED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("SAVE_INSTANCE_STATE", 1, "save instance state");
        SAVE_INSTANCE_STATE = new FragmentLifecycleState(..);
        new FragmentLifecycleState("CREATED", 2, "created");
        CREATED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("VIEW_CREATED", 3, "view created");
        VIEW_CREATED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("STARTED", 4, "started");
        STARTED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("RESUMED", 5, "resumed");
        RESUMED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("PAUSED", 6, "paused");
        PAUSED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("STOPPED", 7, "stopped");
        STOPPED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("VIEW_DESTROYED", 8, "view destroyed");
        VIEW_DESTROYED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("DESTROYED", 9, "destroyed");
        DESTROYED = new FragmentLifecycleState(..);
        new FragmentLifecycleState("DETACHED", 10, "detached");
        DETACHED = new FragmentLifecycleState(..);
        FragmentLifecycleState.$values();
        $VALUES = FragmentLifecycleState.$values(..);
        new Object();
        Companion = new Object(..);
        new HashSet();
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        new HashSet(..).add(new FragmentLifecycleState(..));
        states = new HashSet(..);
        return;
    }

    private FragmentLifecycleState(String p0, int p1, String p2) {
        new Enum(p0, p1);
        breadcrumbName = p2;
        return;
    }

    public static final Set access$getStates$cp() {
        return FragmentLifecycleState.states;
    }

    public static FragmentLifecycleState valueOf(String p0) {
        Enum.valueOf(FragmentLifecycleState.class, p0);
        return Enum.valueOf(..);
    }

    public static FragmentLifecycleState[] values() {
        FragmentLifecycleState.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getBreadcrumbName$sentry_android_fragment_release() {
        return breadcrumbName;
    }

}


// ============================================================
// CLASS: io.sentry.android.fragment.AppClass_231 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.fragment.AppClass_231
package io.sentry.android.fragment;

public final class AppClass_231 /* orig: a */ {
}


// ============================================================
// CLASS: io.sentry.android.fragment.AppClass_232 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.fragment.AppClass_232
package io.sentry.android.fragment;

public final class AppClass_232 /* orig: b */ {
    public final int d;
    public Ref$ObjectRef e;

    public b(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void f(w0 p0) {
        p0.getClass();
        p0.r();
        new ArrayList(w0.r(..));
        d = new ArrayList(..);
        return;
        w0.r(..).getClass();
        w0.r(..).n();
        d = w0.n(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.fragment.AppFragment_233 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.fragment.AppFragment_233
package io.sentry.android.fragment;

public final class AppFragment_233 /* orig: c */ extends FragmentManager$FragmentLifecycleCallbacks {
    public s3 a;
    public Set b;
    public boolean c;
    public WeakHashMap d;

    public final void a(Fragment p0, FragmentLifecycleState p1) {
        b.contains(p1);
        if (if-nez(Set.contains(..))) goto L_9;
        return;
      L_9:
        new f();
        w = "navigation";
        p1.getBreadcrumbName$sentry_android_fragment_release();
        new f(..).d(FragmentLifecycleState.getBreadcrumbName$sentry_android_fragment_release(..), "state");
        p0.getClass();
        Object.getClass(..).getCanonicalName();
        if (if-nez(Class.getCanonicalName(..))) goto L_2d;
        p0.getClass();
        Object.getClass(..).getSimpleName();
      L_2d:
        new f(..).d(Class.getSimpleName(..), "screen");
        B = "ui.fragment.lifecycle";
        M = SentryLevel.INFO;
        new f0();
        new f0(..).d(p0, "android:fragment");
        a.j(new f(..), new f0(..));
        return;
    }

    public final void b(Fragment p0) {
        a.m();
        s3.m(..).isTracingEnabled();
        if (if-eqz(v5.isTracingEnabled(..))) goto L_32;
        if (if-eqz(c)) goto L_32;
        d.containsKey(p0);
        if (if-nez(WeakHashMap.containsKey(..))) goto L_19;
      L_19:
        d.get(p0);
        if (if-eqz(WeakHashMap.get(..))) goto L_32;
        WeakHashMap.get(..).getStatus();
        if (if-nez(f1.getStatus(..))) goto L_29;
      L_29:
        WeakHashMap.get(..).o(SpanStatus.OK);
        d.remove(p0);
      L_32:
        return;
    }

}

