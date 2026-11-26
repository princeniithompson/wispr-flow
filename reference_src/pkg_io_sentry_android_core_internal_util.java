// Package bundle: io.sentry.android.core.internal.util (14 classes)

// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_575 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_575
package io.sentry.android.core.internal.util;

public final class AppClass_575 /* orig: a */ {
    public final int d;
    public b e;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.P(0);
        e.A();
        if (if-ne(b.A(..), IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_44;
        O.set(0);
        b.R.a();
        b.S.iterator();
      L_25:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        ArrayList.iterator(..).next();
        Iterator.next(..).onLost(0);
      L_37:
        AutoClosableReentrantLock.a(..).close();
      L_3b:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(b.A(..));
      L_43:
        throw e;
      L_44:
        A.a();
        w.iterator();
      L_50:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_62;
        ArrayList.iterator(..).next();
        Iterator.next(..).g(b.A(..));
      L_62:
        AutoClosableReentrantLock.a(..).close();
        e.w();
        return;
      L_69:
        AutoClosableReentrantLock.a(..).close();
        e.addSuppressed(b.A(..));
      L_71:
        throw e;
        e.O(AutoClosableReentrantLock.a(..));
        return;
        e.w();
        return;
        e.O(1);
        b.R.a();
        b.S.clear();
        AutoClosableReentrantLock.a(..).close();
        b.P.a();
        Q = ArrayList.iterator(..);
        AutoClosableReentrantLock.a(..).close();
        d0.w.w(e);
        return;
        d0.w.close();
        e.addSuppressed(d0.w);
      L_a6:
        throw e;
        d0.w.close();
        e.addSuppressed(d0.w);
      L_b0:
        throw e;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_576 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_576
package io.sentry.android.core.internal.util;

public final class AppClass_576 /* orig: b */ {
    public static final AutoClosableReentrantLock P;
    public static ConnectivityManager Q;
    public static final AutoClosableReentrantLock R;
    public static final ArrayList S;
    public static final int[] T;
    public static final int[] U;
    public AutoClosableReentrantLock A;
    public ic B;
    public NetworkCapabilities L;
    public Network M;
    public long N;
    public AtomicBoolean O;
    public Context d;
    public v5 e;
    public h0 i;
    public c v;
    public ArrayList w;

    static <clinit>() {
        new ReentrantLock();
        P = new ReentrantLock(..);
        new ReentrantLock();
        R = new ReentrantLock(..);
        new ArrayList();
        S = new ArrayList(..);
        T = ArrayList.<init>(..);
        U = ArrayList.<init>(..);
        return;
    }

    public static String D(NetworkCapabilities p0) {
        p0.hasTransport(3);
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_a;
        return "ethernet";
      L_a:
        "ethernet".hasTransport(1);
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_14;
        return "wifi";
      L_14:
        "wifi".hasTransport(0);
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_1e;
        return "cellular";
      L_1e:
        return 0;
    }

    public static ConnectivityManager L(Context p0, r0 p1) {
        if (if-eqz(b.Q)) goto L_7;
        return b.Q;
      L_7:
        b.P.a();
        if (if-eqz(b.Q)) goto L_19;
        AutoClosableReentrantLock.a(..).close();
        return b.Q;
      L_19:
        b.Q.getSystemService("connectivity");
        Q = Context.getSystemService(..);
        if (if-nez(b.Q)) goto L_31;
        p1.f(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status", 0);
      L_31:
        AutoClosableReentrantLock.a(..).close();
        return b.Q;
      L_37:
        AutoClosableReentrantLock.a(..).close();
        b.Q.addSuppressed(p1);
      L_3f:
        throw b.Q;
    }

    public static boolean e(Context p0, r0 p1, h0 p2, ConnectivityManager$NetworkCallback p3) {
        p2.getClass();
        a.C(p0);
        if (if-nez(a.C(..))) goto L_14;
        p1.f(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", v0);
        return 0;
      L_14:
        b.R.a();
        b.S.add(0);
        AutoClosableReentrantLock.a(..).close();
        return 1;
        1.close();
        b.S.addSuppressed(1);
      L_2d:
        throw b.S;
    }

    public final IConnectionStatusProvider$ConnectionStatus A() {
        if (if-eqz(L)) goto L_35;
        if (if-nez(L)) goto L_a;
      L_a:
        L.hasCapability(12);
        i.getClass();
        if (if-eqz(NetworkCapabilities.hasCapability(..))) goto L_32;
        L.hasCapability(16);
        if (if-eqz(NetworkCapabilities.hasCapability(..))) goto L_32;
      L_22:
        if (if-ge(0, NetworkCapabilities.hasCapability(..))) goto L_32;
        L.hasTransport(v3);
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_2f;
        return IConnectionStatusProvider$ConnectionStatus.CONNECTED;
      L_2f:
      L_32:
        return IConnectionStatusProvider$ConnectionStatus.DISCONNECTED;
      L_35:
        e.getLogger();
        b.L(d, v5.getLogger(..));
        if (if-eqz(b.L(..))) goto L_87;
        e.getLogger();
        a.C(d);
        if (if-nez(a.C(..))) goto L_5d;
        r0.f(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", 0);
        return IConnectionStatusProvider$ConnectionStatus.NO_PERMISSION;
      L_5d:
        SentryLevel.INFO.getActiveNetworkInfo();
        if (if-nez(ConnectivityManager.getActiveNetworkInfo(..))) goto L_71;
        r0.f(SentryLevel.INFO, "NetworkInfo is null, there's no active network.", 0);
        return IConnectionStatusProvider$ConnectionStatus.DISCONNECTED;
      L_71:
        SentryLevel.INFO.isConnected();
        if (if-eqz(NetworkInfo.isConnected(..))) goto L_7a;
        return IConnectionStatusProvider$ConnectionStatus.CONNECTED;
      L_7a:
        return IConnectionStatusProvider$ConnectionStatus.DISCONNECTED;
      L_7d:
        r0.d(SentryLevel.WARNING, "Could not retrieve Connection Status", NetworkInfo.isConnected(..));
        return IConnectionStatusProvider$ConnectionStatus.UNKNOWN;
      L_87:
        return IConnectionStatusProvider$ConnectionStatus.UNKNOWN;
    }

    public final IConnectionStatusProvider$ConnectionStatus I() {
        Object.getClass();
        SystemClock.uptimeMillis();
        if (if-gez(SystemClock.uptimeMillis(..))) goto L_14;
      L_14:
        b.P(0);
      L_18:
        b.A();
        return b.A(..);
    }

    public final String K() {
        if (if-eqz(L)) goto L_9;
        b.D(L);
        return b.D(..);
      L_9:
        e.getLogger();
        b.L(d, v5.getLogger(..));
        if (if-nez(b.L(..))) goto L_1b;
      L_1b:
        a.C(d);
        if (if-nez(a.C(..))) goto L_2c;
        r0.f(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", b.L(..));
        return 0;
      L_2c:
        SentryLevel.INFO.getClass();
        b.L(..).getActiveNetwork();
        if (if-nez(ConnectivityManager.getActiveNetwork(..))) goto L_41;
        r0.f(SentryLevel.INFO, "Network is null and cannot check network status", b.L(..));
        return 0;
      L_41:
        b.L(..).getNetworkCapabilities(SentryLevel.INFO);
        if (if-nez(ConnectivityManager.getNetworkCapabilities(..))) goto L_51;
        r0.f(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type", b.L(..));
        return 0;
      L_51:
        SentryLevel.INFO.hasTransport(3);
        SentryLevel.INFO.hasTransport(1);
        SentryLevel.INFO.hasTransport(0);
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_64;
        return "ethernet";
      L_64:
        if (if-eqz(NetworkCapabilities.hasTransport(..))) goto L_69;
        return "wifi";
      L_69:
        if (if-eqz("wifi")) goto L_6e;
        return "cellular";
      L_6e:
        return 0;
      L_6f:
        r0.d(SentryLevel.ERROR, "Failed to retrieve network info", "cellular");
        return 0;
    }

    public final void N(Runnable p0) {
        e.getExecutorService();
        b1.submit(p0);
        return;
        e.getLogger();
        r0.d(SentryLevel.ERROR, "AndroidConnectionStatusProvider submit failed", p0);
        return;
    }

    public final void O(boolean p0) {
        A.a();
        if (if-eqz(p0)) goto L_10;
        w.clear();
      L_10:
        B = 0;
        if (if-eqz(B)) goto L_32;
        e.getLogger();
        b.L(d, v5.getLogger(..));
        if (if-nez(b.L(..))) goto L_26;
      L_26:
        b.L(..).unregisterNetworkCallback(B);
        r0.d(SentryLevel.WARNING, "unregisterNetworkCallback failed", B);
      L_32:
        L = 0;
        M = 0;
        N = 0L;
        AutoClosableReentrantLock.a(..).close();
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "Network callback unregistered", 0);
        return;
      L_4e:
        0.close();
        Throwable.addSuppressed(SentryLevel.DEBUG);
      L_56:
        throw v5.getLogger(..);
    }

    public final void P(NetworkCapabilities p0) {
        A.a();
        if (if-eqz(p0)) goto L_12;
        L = p0;
      L_12:
        a.C(d);
        if (if-nez(a.C(..))) goto L_3a;
        e.getLogger();
        r0.f(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", 0);
        L = 0;
        Object.getClass();
        SystemClock.uptimeMillis();
        N = SystemClock.uptimeMillis(..);
        AutoClosableReentrantLock.a(..).close();
        return;
      L_3a:
        i.getClass();
        e.getLogger();
        b.L(d, v5.getLogger(..));
        if (if-eqz(b.L(..))) goto L_5c;
        b.L(..).getActiveNetwork();
        if (if-eqz(ConnectivityManager.getActiveNetwork(..))) goto L_58;
        b.L(..).getNetworkCapabilities(ConnectivityManager.getActiveNetwork(..));
      L_58:
      L_59:
        L = 0;
      L_5c:
        L = 0;
      L_5e:
        Object.getClass();
        SystemClock.uptimeMillis();
        N = SystemClock.uptimeMillis(..);
        e.getLogger();
        new StringBuilder(SentryLevel.INFO);
        b.A();
        new StringBuilder(..).append(b.A(..));
        new StringBuilder(..).append(", Type: ");
        b.K();
        new StringBuilder(..).append(b.K(..));
        new StringBuilder(..).toString();
        r0.f(SentryLevel.DEBUG, StringBuilder.toString(..), 0);
      L_93:
        e.getLogger();
        r0.d(SentryLevel.WARNING, "Failed to update connection status cache", v5.getLogger(..));
        L = 0;
        Object.getClass();
        SystemClock.uptimeMillis();
        N = SystemClock.uptimeMillis(..);
      L_ad:
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(v);
      L_ba:
        throw this;
    }

    public final void close() {
        new a(0);
        e = this;
        VarHandle.storeStoreFence();
        b.N(new a(..));
        return;
    }

    public final void g() {
        if (if-eqz(B)) goto L_5;
        return;
      L_5:
        new a(3);
        e = this;
        VarHandle.storeStoreFence();
        b.N(new a(..));
        return;
    }

    public final boolean o0(l0 p0) {
        A.a();
        w.add(p0);
        AutoClosableReentrantLock.a(..).close();
        b.w();
        if (if-eqz(B)) goto L_17;
        return 1;
      L_17:
        return 0;
        AutoClosableReentrantLock.a(..).close();
        0.addSuppressed(p0);
      L_22:
        throw 0;
    }

    public final void p() {
        if (if-nez(B)) goto L_5;
        return;
      L_5:
        new a(2);
        e = this;
        VarHandle.storeStoreFence();
        b.N(new a(..));
        return;
    }

    public final void t0(l0 p0) {
        A.a();
        w.remove(p0);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        w.addSuppressed(p0);
      L_18:
        throw w;
    }

    public final String u() {
        Object.getClass();
        SystemClock.uptimeMillis();
        if (if-gez(SystemClock.uptimeMillis(..))) goto L_14;
      L_14:
        b.P(0);
      L_18:
        b.K();
        return b.K(..);
    }

    public final void w() {
        j0.h();
        if (if-nez(j0.h(..))) goto L_7;
      L_7:
        if (if-eqz(B)) goto L_c;
      L_b:
        return;
      L_c:
        A.a();
        if (if-eqz(B)) goto L_1a;
        AutoClosableReentrantLock.a(..).close();
        return;
      L_1a:
        new ic(this, 4);
        e.getLogger();
        i.getClass();
        b.L(d, v5.getLogger(..));
        if (if-nez(b.L(..))) goto L_35;
      L_35:
        a.C(d);
        if (if-nez(a.C(..))) goto L_45;
        r0.f(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", b.L(..));
      L_45:
        b.L(..).registerDefaultNetworkCallback(SentryLevel.INFO);
        B = SentryLevel.INFO;
        e.getLogger();
        r0.f(SentryLevel.DEBUG, "Network callback registered successfully", v5.getLogger(..));
        r0.d(SentryLevel.WARNING, "registerDefaultNetworkCallback failed", SentryLevel.DEBUG);
      L_64:
        e.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to register network callback", v5.getLogger(..));
      L_73:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_77:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_7f:
        throw v5.getLogger(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_577 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_577
package io.sentry.android.core.internal.util;

public final class AppClass_577 /* orig: c */ {
    public static final c d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public Object b(a p0) {
        StrictMode.getThreadPolicy();
        StrictMode.getVmPolicy();
        StrictMode.setThreadPolicy(StrictMode$ThreadPolicy.LAX);
        StrictMode.setVmPolicy(StrictMode$VmPolicy.LAX);
        p0.run();
        StrictMode.setThreadPolicy(StrictMode.getThreadPolicy(..));
        StrictMode.setVmPolicy(StrictMode.getVmPolicy(..));
        return a.run(..);
        StrictMode.setThreadPolicy(StrictMode.getThreadPolicy(..));
        StrictMode.setVmPolicy(StrictMode.getVmPolicy(..));
        throw a.run(..);
    }

    public void d(pk3 p0) {
        StrictMode.getThreadPolicy();
        StrictMode.getVmPolicy();
        StrictMode.setThreadPolicy(StrictMode$ThreadPolicy.LAX);
        StrictMode.setVmPolicy(StrictMode$VmPolicy.LAX);
        p0.run();
        StrictMode.setThreadPolicy(StrictMode.getThreadPolicy(..));
        StrictMode.setVmPolicy(StrictMode.getVmPolicy(..));
        return;
        StrictMode.setThreadPolicy(StrictMode.getThreadPolicy(..));
        StrictMode.setVmPolicy(StrictMode.getVmPolicy(..));
        throw p0;
    }

    public long getCurrentTimeMillis() {
        SystemClock.uptimeMillis();
        return SystemClock.uptimeMillis(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_578 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_578
package io.sentry.android.core.internal.util;

public final class AppClass_578 /* orig: d */ {
    public static final d a;
    public static long b;

    static <clinit>() {
        new Object();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new p(2);
        new Handler(..).post(new p(..));
        a = new Object(..);
        Process.myTid();
        b = Process.myTid(..);
        return;
    }

    public final boolean a() {
        Thread.currentThread();
        Thread.currentThread(..).getId();
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Looper.getThread(..).getId();
        if (if-nez(Looper.getThread(..))) goto L_1a;
        return 1;
      L_1a:
        return 0;
    }

    public final String b() {
        d.a();
        if (if-eqz(d.a(..))) goto L_9;
        return "main";
      L_9:
        Thread.currentThread();
        Thread.currentThread(..).getName();
        return Thread.getName(..);
    }

    public final long c() {
        Process.myTid();
        return v0;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_579 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_579
package io.sentry.android.core.internal.util;

public final class AppClass_579 /* orig: e */ {
    public static final e c;
    public AutoClosableReentrantLock a;
    public ArrayList b;

    static <clinit>() {
        new Object();
        new ReentrantLock();
        a = new ReentrantLock(..);
        new ArrayList();
        b = new ArrayList(..);
        VarHandle.storeStoreFence();
        c = new Object(..);
        return;
    }

    public final ArrayList a() {
        a.a();
        b.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_12;
        AutoClosableReentrantLock.a(..).close();
        return b;
      L_12:
        new File("/sys/devices/system/cpu");
        new File(..).listFiles();
        if (if-nez(File.listFiles(..))) goto L_2a;
        new ArrayList();
        AutoClosableReentrantLock.a(..).close();
        return new ArrayList(..);
      L_2a:
      L_2c:
        if (if-ge(0, "/sys/devices/system/cpu")) goto L_61;
        File.getName();
        File.getName(..).matches("cpu[0-9]+");
        if (if-nez(String.matches(..))) goto L_3d;
      L_3d:
        new File(v4, "cpufreq/cpuinfo_max_freq");
        a.O(new File(..));
        if (if-nez(a.O(..))) goto L_4b;
      L_4b:
        a.O(..).trim();
        Long.parseLong(String.trim(..));
        Integer.valueOf(Long.parseLong(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_5e:
      L_61:
        AutoClosableReentrantLock.a(..).close();
        return new ArrayList(..);
      L_65:
        AutoClosableReentrantLock.a(..).close();
        new ArrayList(..).addSuppressed(AutoClosableReentrantLock.a(..));
      L_6d:
        throw new ArrayList(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_580 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_580
package io.sentry.android.core.internal.util;

public final class AppClass_580 /* orig: f */ {
    public g d;
    public View e;

    public final void onGlobalLayout() {
        e.getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnDrawListener(d);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_581 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_581
package io.sentry.android.core.internal.util;

public final class AppClass_581 /* orig: g */ {
    public Handler d;
    public AtomicReference e;
    public Runnable i;

    public static void a(Activity p0, Runnable p1, h0 p2) {
        p0.getWindow();
        if (if-eqz(Activity.getWindow(..))) goto L_3b;
        Activity.getWindow(..).peekDecorView();
        if (if-eqz(Window.peekDecorView(..))) goto L_10;
        g.b(Window.peekDecorView(..), p1, p2);
        return;
      L_10:
        Activity.getWindow(..).getCallback();
        if (if-eqz(Window.getCallback(..))) goto L_1a;
      L_1a:
        new Object();
      L_1f:
        new q(2);
        e = Activity.getWindow(..);
        i = Window.getCallback(..);
        v = p1;
        w = p2;
        VarHandle.storeStoreFence();
        new h(new Object(..));
        e = new q(..);
        VarHandle.storeStoreFence();
        Activity.getWindow(..).setCallback(new h(..));
      L_3b:
        return;
    }

    public static void b(View p0, Runnable p1, h0 p2) {
        new Object();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        d = new Handler(..);
        new AtomicReference(p0);
        e = new AtomicReference(..);
        i = p1;
        VarHandle.storeStoreFence();
        p2.getClass();
        p0.getViewTreeObserver();
        View.getViewTreeObserver(..).addOnDrawListener(new Object(..));
        return;
    }

    public final void onDraw() {
        e.getAndSet(0);
        if (if-nez(AtomicReference.getAndSet(..))) goto L_c;
        return;
      L_c:
        AtomicReference.getAndSet(..).getViewTreeObserver();
        new Object();
        d = this;
        e = AtomicReference.getAndSet(..);
        VarHandle.storeStoreFence();
        View.getViewTreeObserver(..).addOnGlobalLayoutListener(new Object(..));
        d.postAtFrontOfQueue(i);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_582 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_582
package io.sentry.android.core.internal.util;

public final class AppClass_582 /* orig: h */ {
    public static final Charset d;
    public Context a;
    public String[] b;
    public Runtime c;

    static <clinit>() {
        Charset.forName("UTF-8");
        d = Charset.forName(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_583 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_583
package io.sentry.android.core.internal.util;

public final class AppClass_583 /* orig: i */ {
    public final int a;
    public Object b;
    public Object c;

    public i(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final void onPixelCopyFinished(int p0) {
        m.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_28;
        b.getLogger();
        r0.f(SentryLevel.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", 0);
      L_28:
        if (if-eqz(SentryLevel.DEBUG)) goto L_41;
        b.getLogger();
        Integer.valueOf(SentryLevel.DEBUG);
        r0.f(SentryLevel.INFO, "Failed to capture replay recording: %d", v6);
        j.set(0);
      L_41:
        l.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_5a;
        b.getLogger();
        r0.f(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", "Failed to capture replay recording: %d");
        j.set(0);
      L_5a:
        a.s(v5.getLogger(..), 0, b);
        a.U(v5.getLogger(..), a.s(..), b);
        new Object();
        d = "Failed to determine view hierarchy, not capturing";
        e = a.s(..);
        i = v5.getLogger(..);
        VarHandle.storeStoreFence();
        new c(new Object(..), "screenshot_recorder.mask");
        d.submit(new c(..));
      L_7c:
        return;
        if (if-nez(a.s(..))) goto L_88;
      L_88:
        b.set(1);
        c.countDown();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_584 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_584
package io.sentry.android.core.internal.util;

public final class AppClass_584 /* orig: j */ {
    public final int d;
    public n e;
    public Window i;

    public j(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        e.remove(i);
        if (if-eqz(CopyOnWriteArraySet.remove(..))) goto L_29;
        L.getClass();
        if (if-nez(M)) goto L_1b;
      L_1b:
        i.removeOnFrameMetricsAvailableListener(M);
        i.d(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", i);
      L_29:
        return;
        e.add(i);
        if (if-eqz(CopyOnWriteArraySet.add(..))) goto L_50;
        L.getClass();
        if (if-nez(M)) goto L_42;
      L_42:
        i.addOnFrameMetricsAvailableListener(M, v);
        i.d(SentryLevel.ERROR, "Failed to add frameMetricsAvailableListener", i);
      L_50:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_585 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_585
package io.sentry.android.core.internal.util;

public final class AppClass_585 /* orig: k */ {
    public r0 d;

    public final void uncaughtException(Thread p0, Throwable p1) {
        d.d(SentryLevel.ERROR, "Error during frames measurements.", p1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_586 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_586
package io.sentry.android.core.internal.util;

public final class AppClass_586 /* orig: l */ {
    public n a;
    public h0 b;

    public final void onFrameMetricsAvailable(Window p0, FrameMetrics p1, int p2) {
        System.nanoTime();
        b.getClass();
        p0.getContext();
        Window.getContext(..).getDisplay();
        Context.getDisplay(..).getRefreshRate();
        p1.getMetric(0);
        p1.getMetric(1);
        p1.getMetric(2);
        p1.getMetric(3);
        p1.getMetric(4);
        p1.getMetric(5);
        Math.max(0L, v9, v5, v6);
        d.getClass();
        p1.getMetric(10);
        if (if-gez(p1)) goto L_5d;
      L_5d:
        Math.max(FrameMetrics.getMetric(..), v14, Q, v4);
        if (if-nez(p1)) goto L_6a;
      L_6a:
        P = Math.max(..);
        Q = P;
        if (if-lez(1315859240)) goto L_7c;
      L_7c:
      L_7d:
        if (if-eqz(0)) goto L_88;
        if (if-lez(700000000L)) goto L_88;
      L_88:
      L_89:
        A.values();
        ConcurrentHashMap.values(..).iterator();
      L_93:
        Collection.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ab;
        Collection.iterator(..).next();
        Iterator.next(..).c(Math.max(..), 0, Q, v9, FrameMetrics.getMetric(..), FrameMetrics.getMetric(..), Math.max(..), FrameMetrics.getMetric(..), 0, 0, Display.getRefreshRate(..));
      L_ab:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_587 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_587
package io.sentry.android.core.internal.util;

public abstract class AppClass_587 /* orig: m */ {
    public abstract void c(long p0, long p1, long p2, long p3, boolean p4, boolean p5, float p6) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.android.core.internal.util.AppClass_588 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.android.core.internal.util.AppClass_588
package io.sentry.android.core.internal.util;

public final class AppClass_588 /* orig: n */ {
    public final ConcurrentHashMap A;
    public final boolean B;
    public final c L;
    public final l M;
    public Choreographer N;
    public final Field O;
    public long P;
    public long Q;
    public final h0 d;
    public final CopyOnWriteArraySet e;
    public final r0 i;
    public final Handler v;
    public WeakReference w;

    public n(Context p0, r0 p1, h0 p2) {
        new Object();
        new Object();
        new CopyOnWriteArraySet();
        e = new CopyOnWriteArraySet(..);
        new ConcurrentHashMap();
        A = new ConcurrentHashMap(..);
        B = 0;
        P = 0L;
        Q = 0L;
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_26;
      L_26:
        a.P(p1, "Logger is required");
        i = p1;
        a.P(p2, "BuildInfoProvider is required");
        d = p2;
        L = new Object(..);
        if (if-nez(new Object(..))) goto L_3b;
        return;
      L_3b:
        B = 1;
        new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
        new Object();
        d = p1;
        VarHandle.storeStoreFence();
        new HandlerThread(..).setUncaughtExceptionHandler(new Object(..));
        new HandlerThread(..).start();
        new HandlerThread(..).getLooper();
        new Handler(HandlerThread.getLooper(..));
        v = new Handler(..);
        Context.getApplicationContext(..).registerActivityLifecycleCallbacks(new Object(..));
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new q3(4);
        e = new Object(..);
        i = p1;
        VarHandle.storeStoreFence();
        new Handler(..).post(new q3(..));
        Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
        O = Class.getDeclaredField(..);
        Class.getDeclaredField(..).setAccessible(1);
        p1.d(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", Class.getDeclaredField(..));
      L_94:
        new Object();
        a = new Object(..);
        b = p2;
        VarHandle.storeStoreFence();
        M = new Object(..);
        return;
    }

    public final void a(String p0) {
        if (if-nez(B)) goto L_5;
      L_5:
        if (if-eqz(p0)) goto L_c;
        A.remove(p0);
      L_c:
        if (if-eqz(w)) goto L_17;
        w.get();
      L_17:
      L_18:
        if (if-eqz(0)) goto L_39;
        A.isEmpty();
        if (if-eqz(ConcurrentHashMap.isEmpty(..))) goto L_39;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new j(1);
        e = this;
        i = 0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new j(..));
      L_39:
        return;
    }

    public final void b() {
        if (if-eqz(w)) goto L_b;
        w.get();
      L_b:
      L_c:
        if (if-eqz(0)) goto L_39;
        if (if-nez(B)) goto L_13;
      L_13:
        A.isEmpty();
        if (if-eqz(ConcurrentHashMap.isEmpty(..))) goto L_1c;
      L_1c:
        if (if-eqz(v)) goto L_39;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new j(0);
        e = this;
        i = 0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new j(..));
      L_39:
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        return;
    }

    public final void onActivityPaused(Activity p0) {
        return;
    }

    public final void onActivityResumed(Activity p0) {
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        return;
    }

    public final void onActivityStarted(Activity p0) {
        p0.getWindow();
        if (if-eqz(w)) goto L_f;
        w.get();
        if (if-ne(Reference.get(..), Activity.getWindow(..))) goto L_f;
        return;
      L_f:
        new WeakReference(Activity.getWindow(..));
        w = new WeakReference(..);
        n.b();
        return;
    }

    public final void onActivityStopped(Activity p0) {
        p0.getWindow();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new j(1);
        e = this;
        i = Activity.getWindow(..);
        VarHandle.storeStoreFence();
        new Handler(..).post(new j(..));
        if (if-eqz(w)) goto L_2e;
        w.get();
        p0.getWindow();
        if (if-ne(Reference.get(..), Activity.getWindow(..))) goto L_2e;
        w = 0;
      L_2e:
        return;
    }

}

