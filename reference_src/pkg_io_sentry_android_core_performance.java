// Package bundle: io.sentry.android.core.performance (7 classes)

// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_589 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_589
package io.sentry.android.core.performance;

public final class AppClass_589 /* orig: a */ {
    public String a;
    public g4 b;
    public g4 c;
    public f1 d;
    public f1 e;

    public static f1 a(f1 p0, String p1, g4 p2) {
        p0.q("activity.load", p1, p2, Instrumenter.SENTRY);
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Looper.getThread(..).getId();
        Long.valueOf(Thread.getId(..), p2);
        f1.q(..).r(Long.valueOf(..), "thread.id");
        f1.q(..).r("main", "thread.name");
        f1.q(..).r(Boolean.TRUE, "ui.contributes_to_ttid");
        f1.q(..).r(Boolean.TRUE, "ui.contributes_to_ttfd");
        return f1.q(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_590 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_590
package io.sentry.android.core.performance;

public final class AppClass_590 /* orig: b */ {
    public e d;
    public e e;

    public final int compareTo(Object p0) {
        Long.compare(i, v1, i, v3);
        if (if-nez(Long.compare(..))) goto L_1d;
        Long.compare(i, v1, i, p0);
        return Long.compare(..);
      L_1d:
        return i;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_591 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_591
package io.sentry.android.core.performance;

public final class AppClass_591 /* orig: c */ {
    public final int d;
    public d e;

    public c(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        Q.get();
        if (if-nez(AtomicInteger.get(..))) goto L_34;
        e = 0;
        if (if-eqz(L)) goto L_26;
        M.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_26;
        L.close();
        L = 0;
      L_26:
        if (if-eqz(M)) goto L_34;
        if (if-eqz(M)) goto L_34;
        M.a(1);
        M = 0;
      L_34:
        return;
        e.f();
        return;
        e.f();
        return;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new c(3);
        e = e;
        VarHandle.storeStoreFence();
        new Handler(..).post(new c(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_592 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_592
package io.sentry.android.core.performance;

public final class AppClass_592 /* orig: d */ {
    public static long S;
    public static d T;
    public static final AutoClosableReentrantLock U;
    public final HashMap A;
    public final ArrayList B;
    public w L;
    public h M;
    public n6 N;
    public boolean O;
    public boolean P;
    public final AtomicInteger Q;
    public final AtomicBoolean R;
    public AppStartMetrics$AppStartType d;
    public boolean e;
    public final e i;
    public final e v;
    public final e w;

    static <clinit>() {
        SystemClock.uptimeMillis();
        S = SystemClock.uptimeMillis(..);
        new ReentrantLock();
        U = new ReentrantLock(..);
        return;
    }

    public d() {
        new Object();
        d = AppStartMetrics$AppStartType.UNKNOWN;
        L = 0;
        M = 0;
        N = 0;
        O = 0;
        P = 1;
        new AtomicInteger();
        Q = new AtomicInteger(..);
        new AtomicBoolean(0);
        R = new AtomicBoolean(..);
        new Object();
        i = new Object(..);
        new Object();
        v = new Object(..);
        new Object();
        w = new Object(..);
        new HashMap();
        A = new HashMap(..);
        new ArrayList();
        B = new ArrayList(..);
        j0.h();
        e = j0.h(..);
        return;
    }

    public static d b() {
        if (if-nez(d.T)) goto L_25;
        d.U.a();
        if (if-nez(d.T)) goto L_18;
        new d();
        T = new d(..);
      L_18:
        AutoClosableReentrantLock.a(..).close();
      L_1c:
        AutoClosableReentrantLock.a(..).close();
        new d(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_24:
        throw new d(..);
      L_25:
        return d.T;
    }

    public static void c(xc2 p0) {
        SystemClock.uptimeMillis();
        d.b();
        if (if-nez(v)) goto L_24;
        p0.getClass();
        Object.getClass(..).getName();
        Class.getName(..).concat(".onCreate");
        d = String.concat(..);
        v = SystemClock.uptimeMillis(..);
      L_24:
        return;
    }

    public static void d(ContentProvider p0) {
        SystemClock.uptimeMillis();
        new Object();
        new Object(..).d(SystemClock.uptimeMillis(..), v1);
        d.b();
        A.put(p0, new Object(..));
        return;
    }

    public static void e(ContentProvider p0) {
        SystemClock.uptimeMillis();
        d.b();
        A.get(p0);
        if (if-eqz(HashMap.get(..))) goto L_2c;
        if (if-nez(v)) goto L_2c;
        p0.getClass();
        Object.getClass(..).getName();
        Class.getName(..).concat(".onCreate");
        d = String.concat(..);
        v = SystemClock.uptimeMillis(..);
      L_2c:
        return;
    }

    public final e a(SentryAndroidOptions p0) {
        if (if-eq(d, AppStartMetrics$AppStartType.UNKNOWN)) goto L_35;
        if (if-eqz(e)) goto L_35;
        p0.isEnablePerformanceV2();
        if (if-eqz(SentryAndroidOptions.isEnablePerformanceV2(..))) goto L_24;
        i.c();
        if (if-eqz(e.c(..))) goto L_24;
        i.b();
        if (if-gtz(e.b(..))) goto L_24;
        return i;
      L_24:
        e.c();
        if (if-eqz(e.c(..))) goto L_35;
        e.b();
        if (if-gtz(e.c(..))) goto L_35;
        return v;
      L_35:
        new Object();
        return new Object(..);
    }

    public final void f() {
        R.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_27;
        d.b();
        Object.getClass();
        SystemClock.uptimeMillis();
        v = SystemClock.uptimeMillis(..);
        i.getClass();
        SystemClock.uptimeMillis();
        v = SystemClock.uptimeMillis(..);
      L_27:
        return;
      L_29:
        throw i;
    }

    public final void g(Application p0) {
        if (if-eqz(O)) goto L_5;
        return;
      L_5:
        O = 1;
        if (if-nez(e)) goto L_15;
        j0.h();
        if (if-eqz(j0.h(..))) goto L_14;
      L_14:
      L_15:
        e = 0;
        p0.registerActivityLifecycleCallbacks(d.T);
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new c(0);
        e = this;
        VarHandle.storeStoreFence();
        new Handler(..).post(new c(..));
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        k0.b.a(p0);
        Q.incrementAndGet();
        if (if-ne(AtomicInteger.incrementAndGet(..), 1)) goto L_67;
        R.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_67;
        SystemClock.uptimeMillis();
        if (if-eqz(e)) goto L_36;
        if (if-lez(i)) goto L_2c;
      L_2c:
        if (if-nez(p1)) goto L_31;
      L_31:
      L_33:
        d = AppStartMetrics$AppStartType.WARM;
      L_36:
        d = AppStartMetrics$AppStartType.WARM;
        P = 1;
        d = 0;
        i = 0L;
        v = 0L;
        e = 0L;
        SystemClock.uptimeMillis();
        i = SystemClock.uptimeMillis(..);
        System.currentTimeMillis();
        e = System.currentTimeMillis(..);
        AppStartMetrics$AppStartType.WARM.d(SystemClock.uptimeMillis(..), v2);
        S = SystemClock.uptimeMillis(..);
        A.clear();
        d = 0;
        i = 0L;
        v = 0L;
        e = 0L;
      L_67:
        e = 1;
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        if (if-eqz(a)) goto L_f;
        a.get();
        if (if-eq(Reference.get(..), p0)) goto L_f;
      L_f:
        a = 0;
      L_12:
        Q.decrementAndGet();
        if (if-nez(AtomicInteger.decrementAndGet(..))) goto L_2b;
        p0.isChangingConfigurations();
        if (if-nez(Activity.isChangingConfigurations(..))) goto L_2b;
        e = 0;
        P = 1;
        R.set(0);
      L_2b:
        return;
    }

    public final void onActivityPaused(Activity p0) {
        if (if-eqz(a)) goto L_f;
        a.get();
        if (if-eq(Reference.get(..), p0)) goto L_f;
        return;
      L_f:
        a = 0;
        return;
    }

    public final void onActivityResumed(Activity p0) {
        k0.b.a(p0);
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        k0.b.a(p0);
        R.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_e;
        return;
      L_e:
        p0.getWindow();
        if (if-eqz(Activity.getWindow(..))) goto L_2a;
        new c(1);
        e = this;
        VarHandle.storeStoreFence();
        new h0(i2.d);
        g.a(p0, new c(..), new h0(..));
        return;
      L_2a:
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new c(2);
        e = new h0(..);
        VarHandle.storeStoreFence();
        new Handler(..).post(new c(..));
        return;
    }

    public final void onActivityStopped(Activity p0) {
        if (if-eqz(a)) goto L_f;
        a.get();
        if (if-eq(Reference.get(..), p0)) goto L_f;
        return;
      L_f:
        a = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_593 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_593
package io.sentry.android.core.performance;

public final class AppClass_593 /* orig: e */ {
    public String d;
    public long e;
    public long i;
    public long v;

    public final long b() {
        if (if-eqz(v4)) goto L_c;
        return v;
      L_c:
        return i;
    }

    public final boolean c() {
        if (if-eqz(this)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public final int compareTo(Object p0) {
        Long.compare(e, v1, e, p0);
        return Long.compare(..);
    }

    public final void d(long p0) {
        i = p0;
        SystemClock.uptimeMillis();
        System.currentTimeMillis();
        e = System.currentTimeMillis(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppClass_594 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.core.performance.AppClass_594
package io.sentry.android.core.performance;

public final class AppClass_594 /* orig: f */ extends h {
    public q e;

    public final void onContentChanged() {
        h.onContentChanged();
        e.run();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.performance.AppStartMetrics$AppStartType
// ============================================================
package io.sentry.android.core.performance;

public final class AppStartMetrics$AppStartType extends Enum {
    private static final AppStartMetrics$AppStartType[] $VALUES;
    public static final AppStartMetrics$AppStartType COLD;
    public static final AppStartMetrics$AppStartType UNKNOWN;
    public static final AppStartMetrics$AppStartType WARM;

    private static AppStartMetrics$AppStartType[] $values() {
        return v0;
    }

    static <clinit>() {
        new AppStartMetrics$AppStartType("UNKNOWN", 0);
        UNKNOWN = new AppStartMetrics$AppStartType(..);
        new AppStartMetrics$AppStartType("COLD", 1);
        COLD = new AppStartMetrics$AppStartType(..);
        new AppStartMetrics$AppStartType("WARM", 2);
        WARM = new AppStartMetrics$AppStartType(..);
        AppStartMetrics$AppStartType.$values();
        $VALUES = AppStartMetrics$AppStartType.$values(..);
        return;
    }

    private AppStartMetrics$AppStartType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static AppStartMetrics$AppStartType valueOf(String p0) {
        Enum.valueOf(AppStartMetrics$AppStartType.class, p0);
        return Enum.valueOf(..);
    }

    public static AppStartMetrics$AppStartType[] values() {
        AppStartMetrics$AppStartType.$VALUES.clone();
        return AppStartMetrics$AppStartType[].clone(..);
    }

}

