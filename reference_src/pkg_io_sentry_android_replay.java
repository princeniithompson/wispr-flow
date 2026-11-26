// Package bundle: io.sentry.android.replay (47 classes)

// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration
// ============================================================
package io.sentry.android.replay;

public final class ReplayIntegration {
    public static final int V;
    public v A;
    public b B;
    public final y63 L;
    public final y63 M;
    public final y63 N;
    public final AtomicBoolean O;
    public final AtomicBoolean P;
    public b Q;
    public f3 R;
    public final d S;
    public final AutoClosableReentrantLock T;
    public final l U;
    public final Context d;
    public final d e;
    public IConnectionStatusProvider$ConnectionStatus i;
    public v5 v;
    public s3 w;

    static <clinit>() {
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-android-replay", "8.30.0");
        return;
    }

    public ReplayIntegration(Context p0) {
        p0.getClass();
        p0.getApplicationContext();
        if (if-nez(Context.getApplicationContext(..))) goto L_c;
      L_c:
      L_d:
        new Object();
        d = Context.getApplicationContext(..);
        e = d.d;
        i = IConnectionStatusProvider$ConnectionStatus.UNKNOWN;
        a.b(ReplayIntegration$random$2.d);
        L = a.b(..);
        a.b(ReplayIntegration$rootViewsSpy$2.d);
        M = a.b(..);
        new ReplayIntegration$replayExecutor$2(new Object(..));
        a.b(new ReplayIntegration$replayExecutor$2(..));
        N = a.b(..);
        new AtomicBoolean(0);
        O = new AtomicBoolean(..);
        new AtomicBoolean(0);
        P = new AtomicBoolean(..);
        R = k2.a;
        Looper.getMainLooper();
        Looper.getMainLooper(..).getClass();
        new d(4);
        new Handler(Looper.getMainLooper(..));
        b = new Handler(..);
        VarHandle.storeStoreFence();
        S = new d(..);
        new ReentrantLock();
        T = new ReentrantLock(..);
        new Object();
        a = ReplayState.INITIAL;
        U = new Object(..);
        return;
    }

    public final void A(Boolean p0) {
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_57;
        ReplayIntegration.P();
        if (if-nez(ReplayIntegration.P(..))) goto L_f;
      L_f:
        if (if-eqz(Q)) goto L_1b;
        Q.d();
      L_1b:
      L_1c:
        u.e.equals(0);
        if (if-eqz(u.equals(..))) goto L_3b;
        if (if-eqz(v)) goto L_35;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", 0);
        return;
      L_35:
        Intrinsics.i("options");
        throw 0;
      L_3b:
        if (if-eqz(Q)) goto L_4d;
        SentryLevel.DEBUG.equals(Boolean.TRUE);
        new ReplayIntegration$captureReplay$1("options");
        Q.a(new ReplayIntegration$captureReplay$1(..), Object.equals(..));
      L_4d:
        if (if-eqz(Q)) goto L_55;
        Q.b();
      L_55:
        Q = b.b(..);
      L_57:
        return;
    }

    public final void D(p p0) {
        if (if-nez(Q)) goto L_7;
        return;
      L_7:
        p0.g(DataCategory.All);
        if (if-nez(p.g(..))) goto L_1c;
        p0.g(DataCategory.Replay);
        if (if-eqz(p.g(..))) goto L_18;
      L_18:
        ReplayIntegration.q0();
        return;
      L_1c:
        ReplayIntegration.f0();
        return;
    }

    public final void K(v5 p0) {
        v = p0;
        p0.getSessionReplay();
        if (if-eqz(a)) goto L_16;
        a.doubleValue();
        if (if-lez(a)) goto L_16;
      L_16:
        p0.getSessionReplay();
        if (if-eqz(b)) goto L_f8;
        b.doubleValue();
        if (if-lez(b)) goto L_f8;
      L_26:
        w = s3.a;
        N.getValue();
        S.getClass();
        y63.getValue(..).getClass();
        new Object();
        d = p0;
        e = this;
        i = this;
        v = S;
        w = y63.getValue(..);
        new AtomicBoolean(0);
        A = new AtomicBoolean(..);
        new ArrayList();
        B = new ArrayList(..);
        new Point();
        L = new Point(..);
        new ReentrantLock();
        M = new ReentrantLock(..);
        new ReentrantLock();
        N = new ReentrantLock(..);
        new ReentrantLock();
        O = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        A = new Object(..);
        new Object();
        d = p0;
        e = this;
        new ArrayList();
        i = new ArrayList(..);
        new ReentrantLock();
        v = new ReentrantLock(..);
        VarHandle.storeStoreFence();
        B = new Object(..);
        O.set(1);
        p0.getConnectionStatusProvider();
        m0.o0(this);
        s3.a.h();
        if (if-eqz(s3.h(..))) goto L_ac;
        CopyOnWriteArrayList.add(this);
      L_ac:
        a.a("Replay");
        if (if-eqz(v)) goto L_f4;
        v5.getExecutorService();
        Object.getClass();
        if (if-eqz(v)) goto L_f0;
        new m(1);
        e = this;
        VarHandle.storeStoreFence();
        new p3(25);
        e = new m(..);
        v = v;
        i = "ReplayIntegration.finalize_previous_replay";
        VarHandle.storeStoreFence();
        b1.submit(new p3(..));
        return;
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", new p3(..));
        return;
      L_f0:
        Intrinsics.i("Failed to submit task ReplayIntegration.finalize_previous_replay to executor");
        throw SentryLevel.ERROR;
      L_f4:
        Intrinsics.i("Failed to submit task ReplayIntegration.finalize_previous_replay to executor");
        throw SentryLevel.ERROR;
      L_f8:
        v5.getLogger();
        r0.f(SentryLevel.INFO, "Session replay is disabled, no sample rate specified", "Failed to submit task ReplayIntegration.finalize_previous_replay to executor");
        return;
    }

    public final void L() {
        T.a();
        O.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_15;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_15:
        U.a(ReplayState.STARTED);
        if (if-nez(l.a(..))) goto L_3c;
        if (if-eqz(v)) goto L_38;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", l.a(..));
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_38:
        Intrinsics.i("options");
        throw 0;
      L_3c:
        L.getValue();
        if (if-eqz(v)) goto L_13b;
        v5.getSessionReplay();
        y63.getValue(..).getClass();
        if (if-eqz(a)) goto L_62;
        a.doubleValue();
        y63.getValue(..).c();
        if (if-ltz(y63.getValue(..))) goto L_62;
      L_62:
      L_63:
        if (if-nez(0)) goto L_9d;
        if (if-eqz(v)) goto L_99;
        v5.getSessionReplay();
        if (if-eqz(b)) goto L_7d;
        b.doubleValue();
        if (if-lez(b)) goto L_7d;
      L_7d:
      L_7e:
        if (if-nez(0)) goto L_9d;
        if (if-eqz(v)) goto L_95;
        v5.getLogger();
        r0.f(SentryLevel.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", 0);
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_95:
        Intrinsics.i("options");
        throw 0;
      L_99:
        Intrinsics.i("options");
        throw 0;
      L_9d:
        a = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified";
        if (if-eqz(0)) goto L_bb;
        if (if-eqz(v)) goto L_b7;
        N.getValue();
        new l(v, w, e, y63.getValue(..));
      L_b7:
        Intrinsics.i(e);
        throw 0;
      L_bb:
        if (if-eqz(v)) goto L_137;
        L.getValue();
        N.getValue();
        e.getClass();
        y63.getValue(..).getClass();
        y63.getValue(..).getClass();
        new b(v, w, e, y63.getValue(..));
        r = v;
        s = w;
        t = e;
        u = y63.getValue(..);
        new ArrayList();
        v = new ArrayList(..);
        VarHandle.storeStoreFence();
      L_f3:
        Q = new b(..);
        if (if-eqz(A)) goto L_fe;
        A.getAndSet(1);
      L_fe:
        if (if-eqz(Q)) goto L_10a;
        new u();
        Q.m(0, new u(..), 0);
      L_10a:
        if (if-eqz(A)) goto L_124;
        M.getValue();
        A.getClass();
        i.add(A);
      L_124:
        M.getValue();
        i.add(B);
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_137:
        Intrinsics.i(e);
        throw 0;
      L_13b:
        Intrinsics.i(e);
        throw 0;
      L_13f:
        throw B;
        vy4.l(AutoClosableReentrantLock.a(..), B);
        throw i;
    }

    public final f3 N() {
        return R;
    }

    public final void O(String p0) {
        if (if-eqz(v)) goto L_4f;
        v5.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_4e;
        new File(v5.getCacheDirPath(..));
        new File(..).listFiles();
        if (if-eqz(File.listFiles(..))) goto L_4e;
      L_18:
        if (if-ge(0, new File(..))) goto L_4e;
        File.getName();
        File.getName(..).getClass();
        d.t(File.getName(..), "replay_", 0);
        if (if-eqz(d.t(..))) goto L_4b;
        ReplayIntegration.p();
        ReplayIntegration.p(..).toString();
        u.toString(..).getClass();
        StringsKt.F(File.getName(..), u.toString(..), 0);
        if (if-nez(StringsKt.F(..))) goto L_4b;
        StringsKt.N(p0);
        if (if-nez(StringsKt.N(..))) goto L_48;
        StringsKt.F(File.getName(..), p0, 0);
        if (if-nez(StringsKt.F(..))) goto L_4b;
      L_48:
        a.m(v4);
      L_4b:
      L_4e:
        return;
      L_4f:
        Intrinsics.i("options");
        throw 0;
    }

    public final boolean P() {
        a.compareTo(ReplayState.STARTED);
        if (if-ltz(Enum.compareTo(..))) goto L_1a;
        a.compareTo(ReplayState.STOPPED);
        if (if-gez(Enum.compareTo(..))) goto L_1a;
        return 1;
      L_1a:
        return 0;
    }

    public final void Q(Bitmap p0) {
        p0.getClass();
        new Object();
        if (if-eqz(w)) goto L_19;
        new Object();
        d = new Object(..);
        VarHandle.storeStoreFence();
        w.r(new Object(..));
      L_19:
        if (if-eqz(Q)) goto L_25;
        new ReplayIntegration$onScreenshotRecorded$2(p0, new Object(..));
        Q.h(new ReplayIntegration$onScreenshotRecorded$2(..));
      L_25:
        if (if-eqz(Q)) goto L_5a;
        if (if-eq(i, IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_57;
        if (if-eqz(w)) goto L_45;
        w.h();
        if (if-eqz(s3.h(..))) goto L_45;
        s3.h(..).g(DataCategory.All);
        if (if-ne(p.g(..), 1)) goto L_45;
      L_45:
        if (if-eqz(w)) goto L_5a;
        w.h();
        if (if-eqz(s3.h(..))) goto L_5a;
        s3.h(..).g(DataCategory.Replay);
        if (if-ne(p.g(..), 1)) goto L_5a;
      L_57:
        ReplayIntegration.f0();
      L_5a:
        return;
    }

    public final void close() {
        T.a();
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_65;
        U.a(ReplayState.CLOSED);
        if (if-nez(l.a(..))) goto L_1a;
      L_1a:
        if (if-eqz(v)) goto L_5f;
        v5.getConnectionStatusProvider();
        m0.t0(this);
        if (if-eqz(w)) goto L_37;
        w.h();
        if (if-eqz(s3.h(..))) goto L_37;
        CopyOnWriteArrayList.remove(this);
      L_37:
        ReplayIntegration.stop();
        if (if-eqz(A)) goto L_41;
        A.close();
      L_41:
        A = 0;
        M.getValue();
        y63.getValue(..).close();
        N.getValue();
        y63.getValue(..).shutdown();
        a = ReplayState.CLOSED;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_5f:
        Intrinsics.i("options");
        throw 0;
      L_65:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_69:
        throw "options";
        vy4.l(AutoClosableReentrantLock.a(..), "options");
        throw U;
    }

    public final void d0(int p0, int p1) {
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_1c5;
        ReplayIntegration.P();
        if (if-nez(ReplayIntegration.P(..))) goto L_12;
      L_12:
        if (if-eqz(v)) goto L_1c1;
        v5.getSessionReplay();
        if (if-eqz(j)) goto L_1c5;
        if (if-eqz(v)) goto L_1bd;
        v5.getSessionReplay();
        Object.getClass();
        d.getClass();
        d.getResources();
        Context.getResources(..).getDisplayMetrics();
        gn3.b(density);
        if (if-gt(sizeScale, 8)) goto L_5a;
        Math.max(16, gn3.b(..));
      L_56:
      L_5a:
      L_5e:
        d.getResources();
        Context.getResources(..).getDisplayMetrics();
        gn3.b(density);
        if (if-gt(sizeScale, 8)) goto L_7f;
        Math.max(16, gn3.b(..));
      L_7d:
      L_7f:
      L_82:
        new q(Math.max(..), Math.max(..), v12, v13, f, bitRate);
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_1c5;
        ReplayIntegration.P();
        if (if-nez(ReplayIntegration.P(..))) goto L_a3;
      L_a3:
        if (if-eqz(Q)) goto L_aa;
        Q.g(new q(..));
      L_aa:
        if (if-eqz(A)) goto L_1ad;
        A.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_b8;
      L_b8:
        if (if-nez(P)) goto L_f1;
        N.a();
        if (if-nez(P)) goto L_e7;
        Object.getClass();
        new Object();
        d = d;
        e = v;
        new AtomicBoolean(1);
        w = new AtomicBoolean(..);
        VarHandle.storeStoreFence();
        P = new Object(..);
      L_e7:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
      L_eb:
        throw this;
        vy4.l(AutoClosableReentrantLock.a(..), this);
        throw this;
      L_f1:
        if (if-nez(P)) goto L_f6;
      L_f6:
        v = new q(..);
      L_f8:
        if (if-nez(P)) goto L_fe;
      L_fe:
        new Object();
        d = d;
        new AtomicBoolean(this);
        i = new AtomicBoolean(..);
        new Drawable();
        new Paint(this);
        a = new Paint(..);
        new Rect();
        b = new Rect(..);
        c = EmptyList.d;
        VarHandle.storeStoreFence();
        new AtomicBoolean(0);
        v = new AtomicBoolean(..);
        d.getSessionReplay();
        m.ordinal();
        if (if-eq(Enum.ordinal(..), this)) goto L_152;
        if (if-ne(Enum.ordinal(..), 2)) goto L_14e;
        new e(A, e, d, new q(..), new Drawable(..));
      L_14e:
        ra0.d();
        return;
      L_152:
        new c(A, e, d, new q(..));
      L_157:
        w = new c(..);
        VarHandle.storeStoreFence();
        i = new Object(..);
      L_15e:
        CollectionsKt.V(B);
        if (if-eqz(CollectionsKt.V(..))) goto L_16f;
        CollectionsKt.V(..).get();
      L_16f:
        if (if-eqz(Reference.get(..))) goto L_17c;
        if (if-eqz(P)) goto L_17c;
        if (if-eqz(i)) goto L_17c;
        i.a(Reference.get(..));
      L_17c:
        if (if-nez(P)) goto L_187;
      L_187:
        b.removeCallbacks(P);
      L_18a:
        if (if-nez(P)) goto L_196;
      L_196:
        0.postDelayed(P, 100L, new Drawable(..));
      L_19c:
        if (if-nez(Handler.postDelayed(..))) goto L_1ad;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", 0);
      L_1ad:
        if (if-ne(a, ReplayState.PAUSED)) goto L_1c5;
        if (if-eqz(A)) goto L_1c5;
        A.w();
        return;
      L_1bd:
        Intrinsics.i(ReplayState.PAUSED);
        throw "Failed to post the capture runnable, main looper is shutting down.";
      L_1c1:
        Intrinsics.i(ReplayState.PAUSED);
        throw "Failed to post the capture runnable, main looper is shutting down.";
      L_1c5:
        return;
    }

    public final void e() {
        P.set(0);
        ReplayIntegration.q0();
        return;
    }

    public final void f0() {
        T.a();
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_31;
        U.a(ReplayState.PAUSED);
        if (if-nez(l.a(..))) goto L_1a;
      L_1a:
        if (if-eqz(A)) goto L_24;
        A.w();
      L_24:
        if (if-eqz(Q)) goto L_2b;
        Q.j();
      L_2b:
        a = ReplayState.PAUSED;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_31:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_35:
        throw Q;
        vy4.l(AutoClosableReentrantLock.a(..), Q);
        throw U;
    }

    public final void g(IConnectionStatusProvider$ConnectionStatus p0) {
        p0.getClass();
        i = p0;
        if (if-nez(Q)) goto L_c;
        return;
      L_c:
        if (if-ne(p0, IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_14;
        ReplayIntegration.f0();
        return;
      L_14:
        ReplayIntegration.q0();
        return;
    }

    public final u p() {
        if (if-eqz(Q)) goto L_c;
        Q.d();
        if (if-nez(b.d(..))) goto L_b;
      L_b:
        return b.d(..);
      L_c:
        u.e.getClass();
        return u.e;
    }

    public final void pause() {
        P.set(1);
        ReplayIntegration.f0();
        return;
    }

    public final void q0() {
        T.a();
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_72;
        U.a(ReplayState.RESUMED);
        if (if-nez(l.a(..))) goto L_1a;
      L_1a:
        P.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_6e;
        if (if-eq(i, IConnectionStatusProvider$ConnectionStatus.DISCONNECTED)) goto L_6e;
        if (if-eqz(w)) goto L_3e;
        w.h();
        if (if-eqz(s3.h(..))) goto L_3e;
        s3.h(..).g(DataCategory.All);
        if (if-ne(p.g(..), 1)) goto L_3e;
      L_3e:
        if (if-eqz(w)) goto L_51;
        w.h();
        if (if-eqz(s3.h(..))) goto L_51;
        s3.h(..).g(DataCategory.Replay);
        if (if-ne(p.g(..), 1)) goto L_51;
      L_51:
        U.getClass();
        a = ReplayState.RESUMED;
        if (if-eqz(Q)) goto L_63;
        a.v();
        Q.l(a.v(..));
      L_63:
        if (if-eqz(A)) goto L_6a;
        A.A();
      L_6a:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_6e:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_72:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_76:
        throw A;
        vy4.l(AutoClosableReentrantLock.a(..), A);
        throw Q;
    }

    public final void stop() {
        T.a();
        O.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_6a;
        U.a(ReplayState.STOPPED);
        if (if-nez(l.a(..))) goto L_1a;
      L_1a:
        if (if-eqz(A)) goto L_34;
        M.getValue();
        A.getClass();
        i.remove(A);
      L_34:
        M.getValue();
        i.remove(B);
        if (if-eqz(A)) goto L_4d;
        A.reset();
      L_4d:
        if (if-eqz(A)) goto L_54;
        A.D();
      L_54:
        if (if-eqz(B)) goto L_5b;
        B.b();
      L_5b:
        if (if-eqz(Q)) goto L_62;
        Q.n();
      L_62:
        Q = 0;
        a = ReplayState.STOPPED;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_6a:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_6e:
        throw this;
        vy4.l(AutoClosableReentrantLock.a(..), this);
        throw U;
    }

    public final void w(a p0) {
        R = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayState
// ============================================================
package io.sentry.android.replay;

public final class ReplayState extends Enum {
    private static final qm1 $ENTRIES;
    private static final ReplayState[] $VALUES;
    public static final ReplayState CLOSED;
    public static final ReplayState INITIAL;
    public static final ReplayState PAUSED;
    public static final ReplayState RESUMED;
    public static final ReplayState STARTED;
    public static final ReplayState STOPPED;

    private static final ReplayState[] $values() {
        return v0;
    }

    static <clinit>() {
        new ReplayState("INITIAL", 0);
        INITIAL = new ReplayState(..);
        new ReplayState("STARTED", 1);
        STARTED = new ReplayState(..);
        new ReplayState("RESUMED", 2);
        RESUMED = new ReplayState(..);
        new ReplayState("PAUSED", 3);
        PAUSED = new ReplayState(..);
        new ReplayState("STOPPED", 4);
        STOPPED = new ReplayState(..);
        new ReplayState("CLOSED", 5);
        CLOSED = new ReplayState(..);
        ReplayState.$values();
        $VALUES = ReplayState.$values(..);
        a.a(ReplayState.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private ReplayState(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return ReplayState.$ENTRIES;
    }

    public static ReplayState valueOf(String p0) {
        Enum.valueOf(ReplayState.class, p0);
        return Enum.valueOf(..);
    }

    public static ReplayState[] values() {
        ReplayState.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_237 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_237
package io.sentry.android.replay;

public final class AppClass_237 /* orig: a */ {
    public static final y63 c;
    public static final HashSet d;
    public String a;
    public Map b;

    static <clinit>() {
        a.a(LazyThreadSafetyMode.i, DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2.d);
        c = a.a(..);
        new HashSet();
        new HashSet(..).add("status_code");
        new HashSet(..).add("method");
        new HashSet(..).add("response_content_length");
        new HashSet(..).add("request_content_length");
        new HashSet(..).add("http.response_content_length");
        new HashSet(..).add("http.request_content_length");
        d = new HashSet(..);
        return;
    }

    public final b a(f p0) {
        new LinkedHashMap();
        Intrinsics.c(B, "http");
        if (if-eqz(Intrinsics.c(..))) goto L_1f8;
        A.get("url");
        if (if-eqz(v5)) goto L_24;
      L_24:
      L_25:
        if (if-eqz(0)) goto L_3f6;
        0.length();
        if (if-nez(String.length(..))) goto L_2f;
      L_2f:
        A.getClass();
        A.containsKey("http.start_timestamp");
        if (if-eqz(Map.containsKey(..))) goto L_3f6;
        A.getClass();
        A.containsKey("http.end_timestamp");
        if (if-eqz(Map.containsKey(..))) goto L_3f6;
        A.get("http.start_timestamp");
        A.get("http.end_timestamp");
        new i();
        p0.c();
        f.c(..).getTime();
        e = Date.getTime(..);
        v = "resource.http";
        A.get("url");
        Map.get(..).getClass();
        w = Map.get(..);
        if (if-eqz(Map.get(..))) goto L_81;
        Map.get(..).doubleValue();
      L_7f:
      L_81:
        Number.doubleValue(..).getClass();
        Number.doubleValue(..).longValue();
      L_8c:
        A = Long.longValue(..);
        if (if-eqz(Long.longValue(..))) goto L_9a;
        Map.get(..).doubleValue();
      L_98:
      L_9a:
        Map.get(..).getClass();
        Map.get(..).longValue();
      L_a5:
        B = Long.longValue(..);
        new LinkedHashMap();
        b.remove(p0);
        if (if-eqz(Map.remove(..))) goto L_1a2;
        if (if-eqz(a)) goto L_bf;
        new LinkedHashMap(..).put("method", a);
      L_bf:
        if (if-eqz(b)) goto L_c8;
        new LinkedHashMap(..).put("statusCode", b);
      L_c8:
        if (if-eqz(c)) goto L_d1;
        new LinkedHashMap(..).put("requestBodySize", c);
      L_d1:
        if (if-eqz(d)) goto L_da;
        new LinkedHashMap(..).put("responseBodySize", d);
      L_da:
        if (if-eqz(e)) goto L_143;
        new LinkedHashMap();
        if (if-eqz(b)) goto L_fa;
        new LinkedHashMap(..).put("size", b);
      L_fa:
        if (if-eqz(c)) goto L_12f;
        new LinkedHashMap(..).put("body", e);
        if (if-eqz(i)) goto L_12f;
        ok0.p(i, 10);
        new ArrayList(ok0.p(..));
        i.iterator();
      L_118:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_12c;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        new ArrayList(..).add(NetworkBody$NetworkBodyWarning.getValue(..));
      L_12c:
        new LinkedHashMap(..).put("warnings", new ArrayList(..));
      L_12f:
        d.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_138;
        new LinkedHashMap(..).put("headers", d);
      L_138:
        new LinkedHashMap(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_143;
        new LinkedHashMap(..).put("request", new LinkedHashMap(..));
      L_143:
        if (if-eqz(f)) goto L_1a2;
        new LinkedHashMap();
        if (if-eqz(b)) goto L_159;
        new LinkedHashMap(..).put("size", b);
      L_159:
        if (if-eqz(c)) goto L_18e;
        new LinkedHashMap(..).put("body", e);
        if (if-eqz(i)) goto L_18e;
        ok0.p(i, 10);
        new ArrayList(ok0.p(..));
        i.iterator();
      L_177:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18b;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        new ArrayList(..).add(NetworkBody$NetworkBodyWarning.getValue(..));
      L_18b:
        new LinkedHashMap(..).put("warnings", new ArrayList(..));
      L_18e:
        d.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_197;
        new LinkedHashMap(..).put("headers", d);
      L_197:
        new LinkedHashMap(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_1a2;
        new LinkedHashMap(..).put("response", new LinkedHashMap(..));
      L_1a2:
        A.getClass();
        A.entrySet();
        Map.entrySet(..).iterator();
      L_1af:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f0;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a.d.contains(Map$Entry.getKey(..));
        if (if-eqz(HashSet.contains(..))) goto L_1af;
        Map$Entry.getKey(..).getClass();
        d.r(Map$Entry.getKey(..), "content_length", "body_size");
        StringsKt.a0(d.r(..), ".", d.r(..));
        a.c.getValue();
        y63.getValue(..).f(StringsKt.a0(..), DefaultReplayBreadcrumbConverter$snakeToCamelCase$1.d);
        new LinkedHashMap(..).put(Regex.f(..), Map$Entry.getValue(..));
      L_1f0:
        new ConcurrentHashMap(new LinkedHashMap(..));
        L = new ConcurrentHashMap(..);
        return new i(..);
      L_1f8:
        Intrinsics.c(w, "navigation");
        if (if-eqz(Intrinsics.c(..))) goto L_226;
        Intrinsics.c(B, "app.lifecycle");
        if (if-eqz(Intrinsics.c(..))) goto L_226;
        new StringBuilder("app.");
        A.get("state");
        new StringBuilder(..).append(Map.get(..));
        new StringBuilder(..).toString();
      L_222:
      L_226:
        Intrinsics.c(w, StringBuilder.toString(..));
        if (if-eqz(Intrinsics.c(..))) goto L_259;
        Intrinsics.c(B, "device.orientation");
        if (if-eqz(Intrinsics.c(..))) goto L_259;
        B.getClass();
        A.get("position");
        Intrinsics.c(Map.get(..), "landscape");
        if (if-nez(Intrinsics.c(..))) goto L_255;
        Intrinsics.c(Map.get(..), "portrait");
        if (if-eqz(Intrinsics.c(..))) goto L_3f6;
      L_255:
        new LinkedHashMap(..).put("position", Map.get(..));
      L_259:
        Intrinsics.c(w, B);
        if (if-eqz(Intrinsics.c(..))) goto L_2aa;
        A.get(Intrinsics.c(..));
        Intrinsics.c(Map.get(..), "resumed");
        if (if-eqz(Intrinsics.c(..))) goto L_28c;
        A.get("screen");
        if (if-eqz(A)) goto L_280;
      L_280:
      L_281:
        if (if-eqz("warnings")) goto L_28a;
        StringsKt.b0(46, "warnings", "warnings");
      L_28a:
      L_28c:
        46.getClass();
        46.containsKey("to");
        if (if-eqz(Map.containsKey(..))) goto L_28a;
        A.get("to");
        if (if-eqz(46)) goto L_28a;
      L_2a1:
        if (if-nez(Map.get(..))) goto L_2a5;
      L_2a5:
        new LinkedHashMap(..).put("to", Map.get(..));
      L_2aa:
        Intrinsics.c(B, "ui.click");
        if (if-eqz(Intrinsics.c(..))) goto L_2e9;
        A.get("view.id");
        if (if-nez(Map.get(..))) goto L_2d0;
        A.get("view.tag");
        if (if-nez(Map.get(..))) goto L_2d0;
        A.get("view.class");
      L_2d0:
        if (if-eqz("view.class")) goto L_2d7;
      L_2d7:
      L_2d8:
        if (if-nez("warnings")) goto L_2dc;
      L_2dc:
        A.getClass();
        new LinkedHashMap(..).putAll(A);
      L_2e9:
        Intrinsics.c(w, "system");
        if (if-eqz(Intrinsics.c(..))) goto L_35e;
        Intrinsics.c(B, "network.event");
        if (if-eqz(Intrinsics.c(..))) goto L_35e;
        A.get("action");
        Intrinsics.c(Map.get(..), "NETWORK_LOST");
        if (if-eqz(Intrinsics.c(..))) goto L_310;
      L_310:
        A.getClass();
        A.containsKey("network_type");
        if (if-eqz(Map.containsKey(..))) goto L_3f6;
        A.get("network_type");
        if (if-eqz("network.event")) goto L_32a;
      L_32a:
      L_32b:
        if (if-eqz("warnings")) goto L_3f6;
        "warnings".length();
        if (if-nez(String.length(..))) goto L_335;
      L_335:
        A.get("network_type");
      L_33b:
        new LinkedHashMap(..).put("to", Map.get(..));
        new LinkedHashMap(..).get("to");
        Intrinsics.c(a, LinkedHashMap.get(..));
        if (if-eqz(Intrinsics.c(..))) goto L_34c;
      L_34c:
        new LinkedHashMap(..).get("to");
        if (if-eqz(LinkedHashMap.get(..))) goto L_357;
      L_357:
      L_358:
        a = "warnings";
      L_35e:
        A.get("device.connectivity");
        Intrinsics.c(Map.get(..), "BATTERY_CHANGED");
        if (if-eqz(Intrinsics.c(..))) goto L_3b3;
        A.getClass();
        new LinkedHashMap();
        A.entrySet();
        Map.entrySet(..).iterator();
      L_37e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3ac;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), "level");
        if (if-nez(Intrinsics.c(..))) goto L_3a0;
        Intrinsics.c(Map$Entry.getKey(..), "charging");
        if (if-eqz(Intrinsics.c(..))) goto L_37e;
      L_3a0:
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_3ac:
        new LinkedHashMap(..).putAll(new LinkedHashMap(..));
      L_3b3:
        A.getClass();
        new LinkedHashMap(..).putAll(A);
      L_3c1:
        if (if-eqz(B)) goto L_3f6;
        B.length();
        if (if-nez(String.length(..))) goto L_3ca;
      L_3ca:
        new a();
        Map$Entry.getValue(..).c();
        f.c(..).getTime();
        e = Date.getTime(..);
        Map$Entry.getValue(..).c();
        f.c(..).getTime();
        v = Date.getTime(..);
        w = "default";
        A = B;
        B = v;
        L = M;
        new ConcurrentHashMap(new LinkedHashMap(..));
        M = new ConcurrentHashMap(..);
      L_3f6:
        return new a(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_238 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_238
package io.sentry.android.replay;

public final class AppClass_238 /* orig: b */ {
    public File a;
    public int b;
    public long c;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        a.equals(a);
        if (if-nez(Object.equals(..))) goto L_15;
      L_15:
        if (if-eq(b, b)) goto L_1c;
      L_1c:
        if (if-eqz(c)) goto L_26;
      L_24:
        return 0;
      L_26:
        return 1;
    }

    public final int hashCode() {
        a.hashCode();
        sx2.a(b, File.hashCode(..), 31);
        Long.hashCode(c, b);
        return Long.hashCode(..);
    }

    public final String toString() {
        new StringBuilder("GeneratedVideo(video=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", frameCount=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", duration=");
        new StringBuilder(..).append(c, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_239 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_239
package io.sentry.android.replay;

public final class AppClass_239 /* orig: c */ {
    public q a;
    public g b;
    public Date c;
    public int d;
    public long e;
    public SentryReplayEvent$ReplayType f;
    public String g;
    public List h;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_9;
      L_9:
        a.equals(a);
        if (if-nez(q.equals(..))) goto L_16;
      L_16:
        if (if-eq(b, b)) goto L_1d;
        return 0;
      L_1d:
        c.equals(c);
        if (if-nez(Object.equals(..))) goto L_28;
      L_28:
        if (if-eq(d, d)) goto L_2f;
      L_2f:
        if (if-eqz(d)) goto L_38;
      L_38:
        if (if-eq(f, f)) goto L_3f;
      L_3f:
        Intrinsics.c(g, g);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
      L_4a:
        h.equals(h);
        if (if-nez(Object.equals(..))) goto L_55;
      L_54:
        return 0;
      L_55:
        return 1;
    }

    public final int hashCode() {
        a.hashCode();
        b.hashCode();
        c.hashCode();
        sx2.a(d, Date.hashCode(..), 31);
        sx2.b(sx2.a(..), 31, e, v3);
        f.hashCode();
        if (if-nez(g)) goto L_33;
      L_33:
        0.hashCode();
      L_37:
        h.hashCode();
        return Object.hashCode(..);
    }

    public final String toString() {
        new StringBuilder("LastSegmentData(recorderConfig=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", cache=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", id=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", duration=");
        new StringBuilder(..).append(e, v2);
        new StringBuilder(..).append(", replayType=");
        new StringBuilder(..).append(f);
        new StringBuilder(..).append(", screenAtStart=");
        new StringBuilder(..).append(g);
        new StringBuilder(..).append(", events=");
        db0.q(new StringBuilder(..), h, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_240 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_240
package io.sentry.android.replay;

public abstract class AppClass_240 /* orig: d */ {
    public abstract void e(View p0, boolean p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_241 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_241
package io.sentry.android.replay;

public final class AppClass_241 /* orig: e */ {
    public g a;

    public final boolean accept(File p0, String p1) {
        p1.getClass();
        d.m(p1, ".jpg", 0);
        if (if-eqz(d.m(..))) goto L_37;
        new File(p0, p1);
        new File(..).getName();
        File.getName(..).getClass();
        StringsKt.P(File.getName(..), 0, 6, ".");
        if (if-ne(StringsKt.P(..), -1)) goto L_25;
      L_25:
        File.getName(..).substring(0, StringsKt.P(..));
      L_29:
        StringsKt.g0(String.substring(..));
        if (if-eqz(StringsKt.g0(..))) goto L_37;
        StringsKt.g0(..).longValue();
        a.e(new File(..), Long.longValue(..), StringsKt.P(..), 0);
      L_37:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_242 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_242
package io.sentry.android.replay;

public final class AppClass_242 /* orig: f */ {
    public final int d;

    public f(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        Long.valueOf(e, p0);
        Long.valueOf(e, p1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Comparable.compareTo(..);
        Long.valueOf(b, Long.valueOf(..));
        Long.valueOf(b, p1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_243 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_243
package io.sentry.android.replay;

public final class AppClass_243 /* orig: g */ {
    public final AutoClosableReentrantLock A;
    public c B;
    public final y63 L;
    public final ArrayList M;
    public final LinkedHashMap N;
    public final y63 O;
    public final v5 d;
    public final u e;
    public final AtomicBoolean i;
    public final AutoClosableReentrantLock v;
    public final AutoClosableReentrantLock w;

    public g(v5 p0, u p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        d = p0;
        e = p1;
        new AtomicBoolean(0);
        i = new AtomicBoolean(..);
        new ReentrantLock();
        v = new ReentrantLock(..);
        new ReentrantLock();
        w = new ReentrantLock(..);
        new ReentrantLock();
        A = new ReentrantLock(..);
        new ReplayCache$replayCacheDir$2(new Object(..));
        a.b(new ReplayCache$replayCacheDir$2(..));
        L = a.b(..);
        new ArrayList();
        M = new ArrayList(..);
        new LinkedHashMap();
        N = new LinkedHashMap(..);
        new ReplayCache$ongoingSegmentFile$2(new Object(..));
        a.b(new ReplayCache$ongoingSegmentFile$2(..));
        O = a.b(..);
        return;
    }

    public final String A(long p0) {
        new Object();
        A.a();
        new ReplayCache$rotate$1$1(p0, v6, this, new Object(..));
        sk0.x(M, new ReplayCache$rotate$1$1(..));
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return d;
        throw d;
        vy4.l(AutoClosableReentrantLock.a(..), d);
        throw p0;
    }

    public final void close() {
        AutoClosableReentrantLock.a();
        if (if-eqz(B)) goto L_10;
        B.c();
      L_10:
        B = 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        i.set(1);
        return;
      L_1d:
        throw i;
        vy4.l(1, i);
        throw 0;
    }

    public final void e(File p0, long p1, String p2) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        VarHandle.storeStoreFence();
        A.a();
        M.add(new Object(..));
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
        throw 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        throw p1;
    }

    public final void g(File p0) {
        p0.delete();
        if (if-nez(File.delete(..))) goto L_1e;
        d.getLogger();
        p0.getAbsolutePath();
        r0.f(SentryLevel.ERROR, "Failed to delete replay frame: %s", v3);
        return;
      L_1e:
        return;
      L_1f:
        d.getLogger();
        p0.getAbsolutePath();
        r0.b(SentryLevel.ERROR, v5.getLogger(..), "Failed to delete replay frame: %s", v5);
        return;
    }

    public final File p() {
        L.getValue();
        return y63.getValue(..);
    }

    public final void w(String p0, String p1) {
        w.a();
        i.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_17;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_17:
        O.getValue();
        if (if-eqz(y63.getValue(..))) goto L_2b;
        y63.getValue(..).exists();
        if (if-ne(File.exists(..), 1)) goto L_2b;
      L_2b:
        O.getValue();
        if (if-eqz(y63.getValue(..))) goto L_36;
        y63.getValue(..).createNewFile();
      L_36:
        N.isEmpty();
        if (if-eqz(AbstractMap.isEmpty(..))) goto L_95;
        O.getValue();
        if (if-eqz(y63.getValue(..))) goto L_95;
        new FileInputStream(y63.getValue(..));
        new InputStreamReader(new FileInputStream(..), Charsets.UTF_8);
        new BufferedReader(new InputStreamReader(..), 8192);
        nf4.p(new BufferedReader(..));
        nf4.p(..).iterator();
      L_5f:
        ks0.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8a;
        ks0.iterator(..).next();
        StringsKt.V(Iterator.next(..), v7, 2, 2);
        StringsKt.V(..).get(0);
        StringsKt.V(..).get(1);
        N.put(List.get(..), List.get(..));
      L_8a:
        new BufferedReader(..).close();
      L_8e:
        throw O;
        ra7.n(new BufferedReader(..), O);
        throw O;
      L_95:
        if (if-nez(O)) goto L_9b;
        N.remove(O);
      L_9b:
        N.put(O, O);
      L_9e:
        O.getValue();
        if (if-eqz(y63.getValue(..))) goto L_bf;
        N.entrySet();
        LinkedHashMap.entrySet(..).getClass();
        CollectionsKt.S(LinkedHashMap.entrySet(..), "\n", 0, 0, ReplayCache$persistSegmentValues$1$2.d, 30);
        tu1.c(y63.getValue(..), CollectionsKt.S(..));
      L_bf:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_c3:
        throw y63.getValue(..);
        vy4.l(AutoClosableReentrantLock.a(..), y63.getValue(..));
        throw O;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_244 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_244
package io.sentry.android.replay;

public final class AppClass_244 /* orig: h */ {
    public File a;
    public long b;
    public String c;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        a.equals(a);
        if (if-nez(Object.equals(..))) goto L_15;
      L_15:
        if (if-eqz(b)) goto L_1e;
      L_1e:
        Intrinsics.c(c, c);
        if (if-nez(Intrinsics.c(..))) goto L_2a;
      L_28:
        return 0;
      L_2a:
        return 1;
    }

    public final int hashCode() {
        a.hashCode();
        sx2.b(File.hashCode(..), 31, b, v3);
        if (if-nez(c)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return sx2.b(..);
    }

    public final String toString() {
        new StringBuilder("ReplayFrame(screenshot=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(b, v2);
        new StringBuilder(..).append(", screen=");
        sx2.r(new StringBuilder(..), c, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_245 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_245
package io.sentry.android.replay;

public final class AppClass_245 /* orig: i */ {
    public Ref$ObjectRef d;

    public final void f(w0 p0) {
        p0.getClass();
        p0.v();
        if (if-eqz(w0.v(..))) goto L_14;
        StringsKt.b0(46, w0.v(..), w0.v(..));
      L_14:
      L_15:
        d = 0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_246 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_246
package io.sentry.android.replay;

public final class AppClass_246 /* orig: j */ {
    public final boolean a() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_247 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_247
package io.sentry.android.replay;

public abstract class AppClass_247 /* orig: k */ {
    public static final int[] a;

    static <clinit>() {
        ReplayState.values();
        ReplayState.INITIAL.ordinal();
        ReplayState.STARTED.ordinal();
        ReplayState.RESUMED.ordinal();
        ReplayState.PAUSED.ordinal();
        ReplayState.STOPPED.ordinal();
        ReplayState.CLOSED.ordinal();
        a = ReplayState.values(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_248 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_248
package io.sentry.android.replay;

public final class AppClass_248 /* orig: l */ {
    public ReplayState a;

    public final boolean a(ReplayState p0) {
        p0.getClass();
        a.ordinal();
        ra0.d();
        return 0;
        return 0;
        if (if-eq(p0, ReplayState.STARTED)) goto L_22;
        if (if-ne(p0, ReplayState.CLOSED)) goto L_21;
      L_21:
        return 0;
      L_22:
        return 1;
        if (if-eq(p0, ReplayState.RESUMED)) goto L_31;
        if (if-eq(p0, ReplayState.STOPPED)) goto L_31;
        if (if-ne(p0, ReplayState.CLOSED)) goto L_30;
      L_30:
        return 0;
      L_31:
        return 1;
        if (if-eq(p0, ReplayState.PAUSED)) goto L_40;
        if (if-eq(p0, ReplayState.STOPPED)) goto L_40;
        if (if-ne(p0, ReplayState.CLOSED)) goto L_3f;
      L_3f:
        return 0;
      L_40:
        return 1;
        if (if-eq(p0, ReplayState.PAUSED)) goto L_4f;
        if (if-eq(p0, ReplayState.STOPPED)) goto L_4f;
        if (if-ne(p0, ReplayState.CLOSED)) goto L_4e;
      L_4e:
        return 0;
      L_4f:
        return 1;
        if (if-eq(p0, ReplayState.STARTED)) goto L_5a;
        if (if-ne(p0, ReplayState.CLOSED)) goto L_59;
      L_59:
        return 0;
      L_5a:
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_249 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_249
package io.sentry.android.replay;

public final class AppClass_249 /* orig: m */ {
    public final int d;
    public Closeable e;

    public m(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        if (if-eqz(v)) goto L_33c;
        v5.findPersistingScopeObserver();
        if (if-eqz(v5.findPersistingScopeObserver(..))) goto L_338;
        if (if-eqz(v)) goto L_330;
        f.b(v, "replay.json", String.class);
        if (if-nez(f.b(..))) goto L_2b;
      L_2b:
        new u(f.b(..));
        new u(..).equals(u.e);
        if (if-eqz(u.equals(..))) goto L_3d;
        e.O("");
      L_3d:
        if (if-eqz(v)) goto L_328;
        v5.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_6d;
        String.length();
        if (if-nez(String.length(..))) goto L_4f;
      L_4f:
        v5.getCacheDirPath();
        Object.getClass();
        new StringBuilder("replay_");
        new StringBuilder(..).append(new u(..));
        new StringBuilder(..).toString();
        new File(v5.getCacheDirPath(..), StringBuilder.toString(..));
        new File(..).mkdirs();
      L_6d:
        v5.getLogger();
        r0.f(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", "replay_");
      L_7b:
        new File(0, ".ongoing_segment");
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_a3;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", v10);
        a.m(0);
      L_a3:
        new LinkedHashMap();
        new FileInputStream(0);
        new InputStreamReader(new FileInputStream(..), Charsets.UTF_8);
        new BufferedReader(new InputStreamReader(..), 8192);
        nf4.p(new BufferedReader(..));
        nf4.p(..).iterator();
      L_c3:
        ks0.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f1;
        ks0.iterator(..).next();
        StringsKt.V(Iterator.next(..), v15, 2, 2);
        StringsKt.V(..).get(SentryLevel.DEBUG);
        StringsKt.V(..).get(1);
        new LinkedHashMap(..).put(List.get(..), List.get(..));
      L_f1:
        new BufferedReader(..).close();
        new LinkedHashMap(..).get("config.height");
        if (if-eqz(LinkedHashMap.get(..))) goto L_105;
        StringsKt.toIntOrNull(LinkedHashMap.get(..));
      L_105:
      L_107:
        new LinkedHashMap(..).get("config.width");
        if (if-eqz(LinkedHashMap.get(..))) goto L_116;
        StringsKt.toIntOrNull(LinkedHashMap.get(..));
      L_116:
      L_118:
        new LinkedHashMap(..).get("config.frame-rate");
        if (if-eqz(LinkedHashMap.get(..))) goto L_127;
        StringsKt.toIntOrNull(LinkedHashMap.get(..));
      L_127:
      L_129:
        new LinkedHashMap(..).get("config.bit-rate");
        if (if-eqz(LinkedHashMap.get(..))) goto L_138;
        StringsKt.toIntOrNull(LinkedHashMap.get(..));
      L_138:
      L_13a:
        new LinkedHashMap(..).get("segment.id");
        if (if-eqz(LinkedHashMap.get(..))) goto L_149;
        StringsKt.toIntOrNull(LinkedHashMap.get(..));
      L_149:
      L_14b:
        new LinkedHashMap(..).get("segment.timestamp");
        if (if-nez(LinkedHashMap.get(..))) goto L_156;
      L_156:
        a.x("");
      L_15d:
        new LinkedHashMap(..).get("replay.type");
        if (if-nez(LinkedHashMap.get(..))) goto L_168;
      L_168:
        SentryReplayEvent$ReplayType.valueOf("");
      L_16f:
        if (if-eqz(0)) goto L_28d;
        if (if-eqz(0)) goto L_28d;
        if (if-eqz(0)) goto L_28d;
        if (if-eqz(0)) goto L_28d;
        if (if-eqz(0)) goto L_28d;
        0.intValue();
        if (if-eq(Integer.intValue(..), -1)) goto L_188;
        if (if-eqz(0)) goto L_188;
        if (if-nez(0)) goto L_18d;
      L_188:
      L_18d:
        0.intValue();
        0.intValue();
        0.intValue();
        0.intValue();
        new q(Integer.intValue(..), Integer.intValue(..), 1.0f, 1.0f, Integer.intValue(..), Integer.intValue(..));
        new g(v5.getLogger(..), new u(..));
        new g(..).p();
        if (if-eqz(g.p(..))) goto L_1c0;
        new Object();
        a = new g(..);
        VarHandle.storeStoreFence();
        g.p(..).listFiles(new Object(..));
      L_1c0:
        M.isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_1e0;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", v8);
        a.m(0);
      L_1e0:
        0.size();
        if (if-le(ArrayList.size(..), 1)) goto L_1f1;
        new f(0);
        rk0.s(0, new f(..));
      L_1f1:
      L_1f2:
        if (if-ne(0, SentryReplayEvent$ReplayType.SESSION)) goto L_1fa;
        Integer.intValue();
      L_1fa:
        if (if-ne(0, SentryReplayEvent$ReplayType.SESSION)) goto L_1fd;
      L_1fd:
        CollectionsKt.N(0);
        a.w(b, v8);
        a.w(..).getClass();
      L_20c:
        CollectionsKt.U(0);
        a.w(..).getTime();
        0.intValue();
        new LinkedHashMap(..).get("replay.recording");
        if (if-eqz(LinkedHashMap.get(..))) goto L_25b;
        new StringReader(LinkedHashMap.get(..));
        v5.getSerializer();
        d1.e(new StringReader(..), i3.class);
        if (if-eqz(d1.e(..))) goto L_247;
      L_247:
      L_249:
        if (if-eqz(0)) goto L_256;
        e.getClass();
        new LinkedList(e);
      L_256:
      L_258:
        if (if-eqz(0)) goto L_25b;
      L_25b:
      L_25d:
        new LinkedHashMap(..).get("replay.screen-at-start");
        new f(1);
        CollectionsKt.i0(EmptyList.d, new f(..));
        CollectionsKt.i0(..).getClass();
        new Object();
        a = v5.getLogger(..);
        b = SentryLevel.DEBUG;
        c = a.w(..);
        d = Integer.intValue(..);
        e = b;
        f = 0;
        g = LinkedHashMap.get(..);
        h = CollectionsKt.i0(..);
        VarHandle.storeStoreFence();
      L_28d:
      L_291:
        new f(..).getLogger();
        r0.f(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", v8);
        a.m(CollectionsKt.U(..));
      L_2a5:
        if (if-nez(0)) goto L_2ac;
        e.O("");
      L_2ac:
        if (if-eqz(v)) goto L_31e;
        e.b(v, "breadcrumbs.json", List.class);
        if (if-eqz(v)) goto L_2c1;
      L_2c1:
      L_2c3:
        if (if-eqz(v)) goto L_31a;
        new LinkedList(h);
        g.a(w, v, e, 0, c, new u(..), d, b, a, f, b, e, f, g, 0, new LinkedList(..));
        if (if-eqz(h)) goto L_316;
        new Object();
        a.l(new Object(..));
        if (if-eqz(w)) goto L_316;
        g = b;
        w.t(a, a.l(..));
      L_316:
        e.O(f.b(..));
      L_31a:
        Intrinsics.i(f);
        throw 0;
      L_31e:
        Intrinsics.i(f);
        throw 0;
      L_322:
        throw b;
        ra7.n(0, b);
        throw e;
      L_328:
        Intrinsics.i(a.l(..));
        throw 0;
      L_330:
        Intrinsics.i(a.l(..));
        throw 0;
      L_338:
        e.O(a);
      L_33b:
        return;
      L_33c:
        Intrinsics.i(a.l(..));
        throw 0;
        d.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_34f;
      L_34f:
        new RootViewsSpy$Companion$install$1$1$1(e);
        s.b.getValue();
        if (if-eqz(y63.getValue(..))) goto L_376;
        s.c.getValue();
        if (if-eqz(y63.getValue(..))) goto L_376;
        y63.getValue(..).get(y63.getValue(..));
        Field.get(..).getClass();
        RootViewsSpy$Companion$install$1$1$1.invoke(Field.get(..));
        y63.getValue(..).set(y63.getValue(..), RootViewsSpy$Companion$install$1$1$1.invoke(..));
      L_376:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_250 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_250
package io.sentry.android.replay;

public final class AppClass_250 /* orig: n */ {
    public AtomicBoolean d;
    public AutoClosableReentrantLock e;
    public RootViewsSpy$listeners$1 i;
    public RootViewsSpy$delegatingViewList$1 v;

    public final void close() {
        d.set(1);
        i.clear();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_251 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_251
package io.sentry.android.replay;

public abstract class AppClass_251 /* orig: o */ {
    public static final int[] a;

    static <clinit>() {
        ScreenshotStrategyType.values();
        ScreenshotStrategyType.CANVAS.ordinal();
        ScreenshotStrategyType.PIXEL_COPY.ordinal();
        a = ScreenshotStrategyType.values(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_252 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_252
package io.sentry.android.replay;

public final class AppClass_252 /* orig: p */ {
    public v5 d;
    public WeakReference e;
    public AtomicBoolean i;
    public AtomicBoolean v;
    public f w;

    public final void a(View p0) {
        p0.getClass();
        if (if-eqz(e)) goto L_e;
        e.get();
      L_e:
      L_f:
        p.c(0);
        if (if-eqz(e)) goto L_19;
        e.clear();
      L_19:
        new WeakReference(p0);
        e = new WeakReference(..);
        p0.getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_38;
        p0.getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_31;
      L_31:
        p0.getViewTreeObserver();
        View.getViewTreeObserver(..).addOnDrawListener(this);
      L_38:
        AtomicBoolean.set(1);
        w.onContentChanged();
        return;
    }

    public final void b() {
        d.getSessionReplay();
        if (if-eqz(l)) goto L_27;
        d.getLogger();
        i.get();
        Boolean.valueOf(AtomicBoolean.get(..));
        r0.f(SentryLevel.DEBUG, "Capturing screenshot, isCapturing: %s", v6);
      L_27:
        i.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_44;
        d.getSessionReplay();
        if (if-eqz(l)) goto L_43;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", v);
      L_43:
        return;
      L_44:
        d.getSessionReplay();
        if (if-eqz(l)) goto L_6b;
        d.getLogger();
        AtomicBoolean.get();
        Boolean.valueOf(AtomicBoolean.get(..));
        f.a();
        Boolean.valueOf(f.a(..));
        r0.f(SentryLevel.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", v6);
      L_6b:
        AtomicBoolean.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_75;
        f.b();
        return;
      L_75:
        if (if-eqz(e)) goto L_80;
        e.get();
      L_80:
      L_81:
        if (if-eqz(0)) goto L_be;
        0.getWidth();
        if (if-lez(View.getWidth(..))) goto L_be;
        0.getHeight();
        if (if-lez(View.getHeight(..))) goto L_be;
        0.isShown();
        if (if-nez(View.isShown(..))) goto L_96;
      L_96:
        a.z(0);
        if (if-nez(a.z(..))) goto L_aa;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", v);
        return;
      L_aa:
        AtomicBoolean.set(0);
        f.c(v5.getLogger(..));
        return;
        d.getLogger();
        r0.d(SentryLevel.WARNING, "Failed to capture replay recording", v5.getLogger(..));
        return;
      L_be:
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", "Failed to capture replay recording");
        return;
    }

    public final void c(View p0) {
        d.getReplayController();
        Object.getClass();
        if (if-eqz(p0)) goto L_23;
        p0.getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_23;
        p0.getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_1c;
      L_1c:
        p0.getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnDrawListener(this);
      L_23:
        return;
    }

    public final void onDraw() {
        i.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_9;
        return;
      L_9:
        if (if-eqz(e)) goto L_14;
        e.get();
      L_14:
      L_15:
        if (if-eqz(0)) goto L_36;
        0.getWidth();
        if (if-lez(View.getWidth(..))) goto L_36;
        0.getHeight();
        if (if-lez(View.getHeight(..))) goto L_36;
        0.isShown();
        if (if-nez(View.isShown(..))) goto L_2a;
      L_2a:
        AtomicBoolean.set(1);
        w.onContentChanged();
        return;
      L_36:
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", 0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_253 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_253
package io.sentry.android.replay;

public final class AppClass_253 /* orig: q */ {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;

    public q(int p0, int p1, float p2, float p3, int p4, int p5) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        d = p3;
        e = p4;
        f = p5;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(a, a)) goto L_13;
        return 0;
      L_13:
        if (if-eq(b, b)) goto L_1a;
        return 0;
      L_1a:
        Float.compare(c, c);
        if (if-eqz(Float.compare(..))) goto L_25;
        return 0;
      L_25:
        Float.compare(d, d);
        if (if-eqz(Float.compare(..))) goto L_30;
        return 0;
      L_30:
        if (if-eq(e, e)) goto L_37;
        return 0;
      L_37:
        if (if-eq(f, f)) goto L_3e;
        return 0;
      L_3e:
        return 1;
    }

    public final int hashCode() {
        Integer.hashCode(a);
        sx2.a(b, Integer.hashCode(..), 31);
        db0.a(sx2.a(..), 31, c);
        db0.a(db0.a(..), 31, d);
        sx2.a(e, db0.a(..), 31);
        Integer.hashCode(f);
        return Integer.hashCode(..);
    }

    public final String toString() {
        new StringBuilder("ScreenshotRecorderConfig(recordingWidth=");
        new StringBuilder(..).append(a);
        new StringBuilder(..).append(", recordingHeight=");
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(", scaleFactorX=");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(", scaleFactorY=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(", frameRate=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", bitRate=");
        db0.l(new StringBuilder(..), f, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_254 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_254
package io.sentry.android.replay;

public abstract class AppClass_254 /* orig: r */ {
    public static final g a;

    static <clinit>() {
        new g("SentryPrivacy", SentryReplayModifiers$SentryPrivacy$1.d);
        a = new g(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_255 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_255
package io.sentry.android.replay;

public final class AppClass_255 /* orig: s */ {
    public static final y63 a;
    public static final y63 b;
    public static final y63 c;

    static <clinit>() {
        a.a(LazyThreadSafetyMode.i, WindowManagerSpy$windowManagerClass$2.d);
        a = a.a(..);
        a.a(LazyThreadSafetyMode.i, WindowManagerSpy$windowManagerInstance$2.d);
        b = a.a(..);
        a.a(LazyThreadSafetyMode.i, WindowManagerSpy$mViewsField$2.d);
        c = a.a(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_256 (orig: t)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_256
package io.sentry.android.replay;

public final class AppClass_256 /* orig: t */ {
    public v5 d;
    public d e;
    public p i;
    public q v;
    public AtomicBoolean w;

    public final void run() {
        w.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_21;
        d.getSessionReplay();
        if (if-eqz(l)) goto L_98;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Not capturing frames, recording is not running.", 0);
        return;
      L_21:
        v5.getSessionReplay();
        if (if-eqz(l)) goto L_39;
        v5.getLogger();
        r0.f(SentryLevel.DEBUG, "Capturing a frame.", v5);
      L_39:
        if (if-eqz(i)) goto L_4c;
        i.b();
      L_41:
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to capture a frame", i);
      L_4c:
        v5.getSessionReplay();
        if (if-eqz(l)) goto L_75;
        v5.getLogger();
        new StringBuilder("Posting the capture runnable again, frame rate is ");
        if (if-eqz(v)) goto L_69;
      L_69:
      L_6a:
        db0.m(new StringBuilder(..), 1, " fps.");
        r0.f(SentryLevel.DEBUG, db0.m(..), 1);
      L_75:
        if (if-eqz(v)) goto L_7d;
      L_7d:
        b.postDelayed(v5.getLogger(..), 1000L, 1);
        if (if-nez(Handler.postDelayed(..))) goto L_98;
        v5.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", 0);
      L_98:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_257 (orig: u)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_257
package io.sentry.android.replay;

public final class AppClass_257 /* orig: u */ {
    public v d;
    public View e;

    public final boolean onPreDraw() {
        CollectionsKt.V(B);
        if (if-eqz(CollectionsKt.V(..))) goto L_17;
        CollectionsKt.V(..).get();
      L_17:
      L_18:
        Intrinsics.c(e, 0);
        if (if-nez(Intrinsics.c(..))) goto L_3a;
        if (if-eqz(e)) goto L_89;
        e.getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_89;
        e.getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_32;
      L_32:
        e.getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnPreDrawListener(this);
        return 1;
      L_3a:
        View.getViewTreeObserver(..).getClass();
        View.getViewTreeObserver(..).getWidth();
        if (if-lez(View.getWidth(..))) goto L_89;
        View.getViewTreeObserver(..).getHeight();
        if (if-lez(View.getHeight(..))) goto L_89;
        View.getViewTreeObserver(..).getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_61;
        View.getViewTreeObserver(..).getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_5a;
      L_5a:
        View.getViewTreeObserver(..).getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnPreDrawListener(this);
      L_61:
        View.getViewTreeObserver(..).getWidth();
        if (if-eq(View.getWidth(..), x)) goto L_89;
        View.getViewTreeObserver(..).getHeight();
        if (if-eq(View.getHeight(..), y)) goto L_89;
        View.getViewTreeObserver(..).getWidth();
        View.getViewTreeObserver(..).getHeight();
        L.set(View.getWidth(..), View.getHeight(..));
        View.getViewTreeObserver(..).getWidth();
        View.getViewTreeObserver(..).getHeight();
        i.d0(View.getWidth(..), View.getHeight(..));
      L_89:
        return 1;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_258 (orig: v)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_258
package io.sentry.android.replay;

public final class AppClass_258 /* orig: v */ {
    public AtomicBoolean A;
    public ArrayList B;
    public Point L;
    public AutoClosableReentrantLock M;
    public AutoClosableReentrantLock N;
    public AutoClosableReentrantLock O;
    public t P;
    public HandlerThread Q;
    public Handler R;
    public v5 d;
    public ReplayIntegration e;
    public ReplayIntegration i;
    public d v;
    public b w;

    public final void A() {
        if (if-eqz(P)) goto L_6f;
        d.getSessionReplay();
        if (if-eqz(l)) goto L_1e;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Resuming the capture runnable.", v6);
      L_1e:
        if (if-eqz(i)) goto L_4c;
        if (if-eqz(e)) goto L_47;
        e.get();
        if (if-eqz(Reference.get(..))) goto L_47;
        Reference.get(..).getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_47;
        Reference.get(..).getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_40;
      L_40:
        Reference.get(..).getViewTreeObserver();
        View.getViewTreeObserver(..).addOnDrawListener(i);
      L_47:
        i.set(1);
      L_4c:
        w.getAndSet(1);
        b.removeCallbacks(P);
        b.post(P);
        if (if-nez(Handler.post(..))) goto L_6f;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is not ready.", b);
      L_6f:
        return;
    }

    public final void D() {
        if (if-eqz(P)) goto L_31;
        if (if-eqz(i)) goto L_2a;
        i.set(0);
        if (if-eqz(e)) goto L_1a;
        e.get();
      L_1a:
      L_1b:
        i.c(0);
        if (if-eqz(e)) goto L_25;
        e.clear();
      L_25:
        w.close();
      L_2a:
        i = 0;
        w.getAndSet(0);
      L_31:
        N.a();
        P = 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        A.set(0);
        return;
        throw A;
        vy4.l(AutoClosableReentrantLock.a(..), A);
        throw 0;
    }

    public final void close() {
        v.reset();
        if (if-nez(P)) goto L_e;
      L_e:
        b.removeCallbacks(P);
      L_11:
        O.a();
        if (if-eqz(R)) goto L_22;
        R.removeCallbacksAndMessages(0);
      L_22:
        if (if-eqz(Q)) goto L_29;
        Q.quitSafely();
      L_29:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        v.D();
        return;
      L_30:
        throw this;
        vy4.l(AutoClosableReentrantLock.a(..), this);
        throw Q;
    }

    public final void e(View p0, boolean p1) {
        p0.getClass();
        M.a();
        if (if-eqz(p1)) goto L_41;
        a.z(p0);
        if (if-nez(a.z(..))) goto L_28;
        d.getLogger();
        r0.f(SentryLevel.WARNING, "Root view does not have a phone window, skipping.", 0);
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_28:
        new WeakReference(SentryLevel.WARNING);
        B.add(new WeakReference(..));
        if (if-eqz(P)) goto L_3d;
        if (if-eqz(i)) goto L_3d;
        i.a(SentryLevel.WARNING);
      L_3d:
        v.g(SentryLevel.WARNING);
      L_41:
        if (if-eqz(P)) goto L_4c;
        if (if-eqz(i)) goto L_4c;
        i.c(SentryLevel.WARNING);
      L_4c:
        new WindowRecorder$onRootViewsChanged$1$1(SentryLevel.WARNING);
        sk0.x(B, new WindowRecorder$onRootViewsChanged$1$1(..));
        CollectionsKt.V(B);
        if (if-eqz(CollectionsKt.V(..))) goto L_67;
        CollectionsKt.V(..).get();
      L_67:
      L_68:
        if (if-eqz(0)) goto L_7e;
        SentryLevel.WARNING.equals(0);
        if (if-nez(Object.equals(..))) goto L_7e;
        if (if-eqz(P)) goto L_7b;
        if (if-eqz(i)) goto L_7b;
        i.a(0);
      L_7b:
        v.g(0);
      L_7e:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_82:
        throw v5.getLogger(..);
        vy4.l(AutoClosableReentrantLock.a(..), v5.getLogger(..));
        throw i;
    }

    public final void g(View p0) {
        p0.getClass();
        p0.getWidth();
        if (if-lez(View.getWidth(..))) goto L_3a;
        p0.getHeight();
        if (if-lez(View.getHeight(..))) goto L_3a;
        p0.getWidth();
        if (if-eq(View.getWidth(..), x)) goto L_5e;
        p0.getHeight();
        if (if-eq(View.getHeight(..), y)) goto L_5e;
        p0.getWidth();
        p0.getHeight();
        L.set(View.getWidth(..), View.getHeight(..));
        p0.getWidth();
        p0.getHeight();
        i.d0(View.getWidth(..), View.getHeight(..));
        return;
      L_3a:
        new Object();
        d = i;
        e = View.getHeight(..);
        VarHandle.storeStoreFence();
        View.getHeight(..).getViewTreeObserver();
        if (if-eqz(View.getViewTreeObserver(..))) goto L_5e;
        View.getHeight(..).getViewTreeObserver();
        View.getViewTreeObserver(..).isAlive();
        if (if-nez(ViewTreeObserver.isAlive(..))) goto L_57;
      L_57:
        View.getHeight(..).getViewTreeObserver();
        View.getViewTreeObserver(..).addOnPreDrawListener(new Object(..));
      L_5e:
        return;
    }

    public final Handler p() {
        if (if-nez(R)) goto L_3c;
        O.a();
        if (if-nez(R)) goto L_31;
        new HandlerThread("SentryReplayBackgroundProcessing");
        Q = new HandlerThread(..);
        if (if-eqz(Q)) goto L_21;
        Q.start();
      L_21:
        Q.getClass();
        Q.getLooper();
        new Handler(HandlerThread.getLooper(..));
        R = new Handler(..);
      L_31:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
      L_36:
        throw this;
        vy4.l(AutoClosableReentrantLock.a(..), this);
        throw 0;
      L_3c:
        R.getClass();
        return R;
    }

    public final void reset() {
        L.set(0, 0);
        M.a();
        B.iterator();
      L_12:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        ArrayList.iterator(..).next();
        if (if-eqz(P)) goto L_12;
        if (if-eqz(i)) goto L_12;
        Iterator.next(..).get();
        i.c(Reference.get(..));
      L_32:
        B.clear();
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return;
      L_3c:
        throw 0;
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        throw ArrayList.iterator(..);
    }

    public final void w() {
        if (if-eqz(P)) goto L_22;
        if (if-eqz(i)) goto L_1d;
        i.set(0);
        if (if-eqz(e)) goto L_19;
        e.get();
      L_19:
      L_1a:
        i.c(0);
      L_1d:
        w.getAndSet(0);
      L_22:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.AppClass_259 (orig: w)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.AppClass_259
package io.sentry.android.replay;

public abstract class AppClass_259 /* orig: w */ {
    public static final y63 a;
    public static final y63 b;

    static <clinit>() {
        a.a(LazyThreadSafetyMode.i, WindowSpy$decorViewClass$2.d);
        a = a.a(..);
        a.a(LazyThreadSafetyMode.i, WindowSpy$windowField$2.d);
        b = a.a(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2
// ============================================================
package io.sentry.android.replay;

final class DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2 extends Lambda {
    public static final DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        new Regex("_[a-z]");
        return new Regex(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$httpNetworkDetails$1
// ============================================================
package io.sentry.android.replay;

public final class DefaultReplayBreadcrumbConverter$httpNetworkDetails$1 extends LinkedHashMap {
    public final boolean containsKey(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.containsKey(p0);
        return AbstractMap.containsKey(..);
    }

    public final boolean containsValue(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.containsValue(p0);
        return LinkedHashMap.containsValue(..);
    }

    public final Object get(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.get(p0);
        return LinkedHashMap.get(..);
    }

    public final Object getOrDefault(Object p0, Object p1) {
        if (if-nez(v0)) goto L_5;
        return p1;
      L_5:
        LinkedHashMap.getOrDefault(p0, p1);
        return LinkedHashMap.getOrDefault(..);
    }

    public final Object remove(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.remove(p0);
        return AbstractMap.remove(..);
    }

    public final boolean remove(Object p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        if (if-nez(v0)) goto L_b;
        return 0;
      L_b:
        HashMap.remove(p0, p1);
        return HashMap.remove(..);
    }

    public final boolean removeEldestEntry(Map$Entry p0) {
        AbstractMap.size();
        if (if-le(AbstractMap.size(..), 32)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$snakeToCamelCase$1
// ============================================================
package io.sentry.android.replay;

final class DefaultReplayBreadcrumbConverter$snakeToCamelCase$1 extends Lambda {
    public static final DefaultReplayBreadcrumbConverter$snakeToCamelCase$1 d;

    static <clinit>() {
        new Lambda(1);
        d = new Lambda(..);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.getValue();
        pw5.C(MatchResult.getValue(..));
        String.valueOf(pw5.C(..));
        String.valueOf(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        return String.toUpperCase(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayCache$ongoingSegmentFile$2
// ============================================================
package io.sentry.android.replay;

final class ReplayCache$ongoingSegmentFile$2 extends Lambda {
    public final g d;

    public ReplayCache$ongoingSegmentFile$2(g p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.p();
        if (if-nez(g.p(..))) goto L_a;
        return 0;
      L_a:
        0.p();
        new File(g.p(..), ".ongoing_segment");
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_1e;
        new File(..).createNewFile();
      L_1e:
        return new File(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayCache$persistSegmentValues$1$2
// ============================================================
package io.sentry.android.replay;

final class ReplayCache$persistSegmentValues$1$2 extends Lambda {
    public static final ReplayCache$persistSegmentValues$1$2 d;

    static <clinit>() {
        new Lambda(1);
        d = new Lambda(..);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.getKey();
        p0.getValue();
        sx2.h(61, Map$Entry.getKey(..), Map$Entry.getValue(..));
        return sx2.h(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayCache$replayCacheDir$2
// ============================================================
package io.sentry.android.replay;

final class ReplayCache$replayCacheDir$2 extends Lambda {
    public final g d;

    public ReplayCache$replayCacheDir$2(g p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        d.getClass();
        e.getClass();
        d.getCacheDirPath();
        if (if-eqz(v5.getCacheDirPath(..))) goto L_37;
        String.length();
        if (if-nez(String.length(..))) goto L_19;
      L_19:
        d.getCacheDirPath();
        Object.getClass();
        new StringBuilder("replay_");
        new StringBuilder(..).append(e);
        new StringBuilder(..).toString();
        new File(v5.getCacheDirPath(..), StringBuilder.toString(..));
        new File(..).mkdirs();
        return new File(..);
      L_37:
        v5.getLogger();
        r0.f(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", 0);
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayCache$rotate$1$1
// ============================================================
package io.sentry.android.replay;

final class ReplayCache$rotate$1$1 extends Lambda {
    public final long d;
    public final g e;
    public final Ref$ObjectRef i;

    public ReplayCache$rotate$1$1(long p0, g p1, Ref$ObjectRef p2) {
        d = p0;
        e = p1;
        i = p2;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        if (if-gez(b)) goto L_17;
        e.g(a);
        return Boolean.TRUE;
      L_17:
        if (if-nez(d)) goto L_21;
        d = c;
      L_21:
        return Boolean.FALSE;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration$captureReplay$1
// ============================================================
package io.sentry.android.replay;

final class ReplayIntegration$captureReplay$1 extends Lambda {
    public final ReplayIntegration d;

    public ReplayIntegration$captureReplay$1(ReplayIntegration p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        if (if-nez(Q)) goto L_c;
      L_c:
        Q.e();
        Q.k(b.e(..));
      L_15:
        if (if-nez(Q)) goto L_1a;
      L_1a:
        Q.l(p0);
      L_1d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$2
// ============================================================
package io.sentry.android.replay;

final class ReplayIntegration$onScreenshotRecorded$2 extends Lambda {
    public final Bitmap d;
    public final Ref$ObjectRef e;

    public ReplayIntegration$onScreenshotRecorded$2(Bitmap p0, Ref$ObjectRef p1) {
        d = p0;
        e = p1;
        new Lambda(2);
        return;
    }

    public final Object invoke(Object p0, Object p1) {
        p1.longValue();
        p0.getClass();
        d.getClass();
        p0.p();
        if (if-eqz(g.p(..))) goto L_7c;
        d.isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_23;
      L_23:
        p0.p();
        if (if-eqz(g.p(..))) goto L_2c;
        g.p(..).mkdirs();
      L_2c:
        p0.p();
        new StringBuilder();
        new StringBuilder(..).append(Number.longValue(..), v1);
        new StringBuilder(..).append(".jpg");
        new StringBuilder(..).toString();
        new File(g.p(..), StringBuilder.toString(..));
        new File(..).createNewFile();
        d.isRecycled();
        if (if-eqz(Bitmap.isRecycled(..))) goto L_52;
      L_52:
        new FileOutputStream(new File(..));
        d.getSessionReplay();
        d.compress(Bitmap$CompressFormat.JPEG, screenshotQuality, new FileOutputStream(..));
        new FileOutputStream(..).flush();
        new FileOutputStream(..).close();
        p0.e(new File(..), Number.longValue(..), v1, d);
        throw d;
        ra7.n(new FileOutputStream(..), d);
        throw p0;
      L_7a:
        throw d;
      L_7c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration$random$2
// ============================================================
package io.sentry.android.replay;

final class ReplayIntegration$random$2 extends Lambda {
    public static final ReplayIntegration$random$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        new Random();
        return new Random(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration$replayExecutor$2
// ============================================================
package io.sentry.android.replay;

final class ReplayIntegration$replayExecutor$2 extends Lambda {
    public final ReplayIntegration d;

    public ReplayIntegration$replayExecutor$2(ReplayIntegration p0) {
        d = p0;
        new Lambda(0);
        return;
    }

    public final Object invoke() {
        new h0(2);
        Executors.newSingleThreadScheduledExecutor(new h0(..));
        Object.getClass();
        if (if-eqz(v)) goto L_19;
        new b(Executors.newSingleThreadScheduledExecutor(..), v);
        return new b(..);
      L_19:
        Intrinsics.i("options");
        throw 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.ReplayIntegration$rootViewsSpy$2
// ============================================================
package io.sentry.android.replay;

final class ReplayIntegration$rootViewsSpy$2 extends Lambda {
    public static final ReplayIntegration$rootViewsSpy$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        new Object();
        new AtomicBoolean(0);
        d = new AtomicBoolean(..);
        new ReentrantLock();
        e = new ReentrantLock(..);
        new RootViewsSpy$listeners$1(new Object(..));
        i = new RootViewsSpy$listeners$1(..);
        new RootViewsSpy$delegatingViewList$1(new Object(..));
        v = new RootViewsSpy$delegatingViewList$1(..);
        VarHandle.storeStoreFence();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new m(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        new Handler(..).postAtFrontOfQueue(new m(..));
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.RootViewsSpy$Companion$install$1$1$1
// ============================================================
package io.sentry.android.replay;

final class RootViewsSpy$Companion$install$1$1$1 extends Lambda {
    public final n d;

    public RootViewsSpy$Companion$install$1$1$1(n p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        e.a();
        RootViewsSpy$delegatingViewList$1.addAll(p0);
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        return v;
        throw v;
        vy4.l(AutoClosableReentrantLock.a(..), v);
        throw 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.RootViewsSpy$delegatingViewList$1
// ============================================================
package io.sentry.android.replay;

public final class RootViewsSpy$delegatingViewList$1 extends ArrayList {
    public final n d;

    public RootViewsSpy$delegatingViewList$1(n p0) {
        d = p0;
        new ArrayList();
        return;
    }

    public final boolean add(Object p0) {
        p0.getClass();
        i.iterator();
      L_d:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e;
        CopyOnWriteArrayList.iterator(..).next();
        Iterator.next(..).e(p0, 1);
      L_1e:
        ArrayList.add(p0);
        return ArrayList.add(..);
    }

    public final boolean addAll(Collection p0) {
        p0.getClass();
        i.iterator();
      L_b:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        CopyOnWriteArrayList.iterator(..).next();
        p0.iterator();
      L_1e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b;
        Iterable.iterator(..).next();
        Iterator.next(..).e(Iterator.next(..), 1);
      L_2f:
        ArrayList.addAll(p0);
        return ArrayList.addAll(..);
    }

    public final boolean contains(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.contains(p0);
        return ArrayList.contains(..);
    }

    public final int indexOf(Object p0) {
        if (if-nez(v0)) goto L_6;
        return -1;
      L_6:
        -1.indexOf(p0);
        return ArrayList.indexOf(..);
    }

    public final int lastIndexOf(Object p0) {
        if (if-nez(v0)) goto L_6;
        return -1;
      L_6:
        -1.lastIndexOf(p0);
        return ArrayList.lastIndexOf(..);
    }

    public final Object remove(int p0) {
        ArrayList.remove(p0);
        ArrayList.remove(..).getClass();
        i.iterator();
      L_11:
        CopyOnWriteArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_22;
        CopyOnWriteArrayList.iterator(..).next();
        Iterator.next(..).e(ArrayList.remove(..), 0);
      L_22:
        return ArrayList.remove(..);
    }

    public final boolean remove(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.remove(p0);
        return ArrayList.remove(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.RootViewsSpy$listeners$1
// ============================================================
package io.sentry.android.replay;

public final class RootViewsSpy$listeners$1 extends CopyOnWriteArrayList {
    public final n d;

    public RootViewsSpy$listeners$1(n p0) {
        d = p0;
        new CopyOnWriteArrayList();
        return;
    }

    public final boolean add(Object p0) {
        e.a();
        ArrayList.iterator();
      L_10:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25;
        ArrayList.iterator(..).next();
        if (if-eqz(p0)) goto L_10;
        p0.e(Iterator.next(..), 1);
      L_25:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
        CopyOnWriteArrayList.add(p0);
        return CopyOnWriteArrayList.add(..);
      L_2e:
        throw CopyOnWriteArrayList.add(..);
        vy4.l(AutoClosableReentrantLock.a(..), CopyOnWriteArrayList.add(..));
        throw p0;
    }

    public final boolean contains(Object p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
      L_6:
        if (if-nez(1)) goto L_a;
        return 0;
      L_a:
        0.contains(p0);
        return CopyOnWriteArrayList.contains(..);
    }

    public final int indexOf(Object p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
      L_6:
        if (if-nez(1)) goto L_a;
        return -1;
      L_a:
        -1.indexOf(p0);
        return CopyOnWriteArrayList.indexOf(..);
    }

    public final int lastIndexOf(Object p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
      L_6:
        if (if-nez(1)) goto L_a;
        return -1;
      L_a:
        -1.lastIndexOf(p0);
        return CopyOnWriteArrayList.lastIndexOf(..);
    }

    public final boolean remove(Object p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
      L_6:
        if (if-nez(1)) goto L_a;
        return 0;
      L_a:
        0.remove(p0);
        return CopyOnWriteArrayList.remove(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.SentryReplayModifiers$SentryPrivacy$1
// ============================================================
package io.sentry.android.replay;

final class SentryReplayModifiers$SentryPrivacy$1 extends Lambda {
    public static final SentryReplayModifiers$SentryPrivacy$1 d;

    static <clinit>() {
        new Lambda(2);
        d = new Lambda(..);
        return;
    }

    public final Object invoke(Object p0, Object p1) {
        p1.getClass();
        return p0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.WindowManagerSpy$mViewsField$2
// ============================================================
package io.sentry.android.replay;

final class WindowManagerSpy$mViewsField$2 extends Lambda {
    public static final WindowManagerSpy$mViewsField$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        s.a.getValue();
        if (if-eqz(y63.getValue(..))) goto L_17;
        y63.getValue(..).getDeclaredField("mViews");
        Class.getDeclaredField(..).setAccessible(1);
        return Class.getDeclaredField(..);
      L_17:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.WindowManagerSpy$windowManagerClass$2
// ============================================================
package io.sentry.android.replay;

final class WindowManagerSpy$windowManagerClass$2 extends Lambda {
    public static final WindowManagerSpy$windowManagerClass$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        Class.forName("android.view.WindowManagerGlobal");
        return Class.forName(..);
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.WindowManagerSpy$windowManagerInstance$2
// ============================================================
package io.sentry.android.replay;

final class WindowManagerSpy$windowManagerInstance$2 extends Lambda {
    public static final WindowManagerSpy$windowManagerInstance$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        s.a.getValue();
        if (if-eqz(y63.getValue(..))) goto L_1a;
        y63.getValue(..).getMethod("getInstance", 0);
        if (if-eqz(Class.getMethod(..))) goto L_1a;
        Class.getMethod(..).invoke(0, 0);
        return Method.invoke(..);
      L_1a:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.WindowRecorder$onRootViewsChanged$1$1
// ============================================================
package io.sentry.android.replay;

final class WindowRecorder$onRootViewsChanged$1$1 extends Lambda {
    public final View d;

    public WindowRecorder$onRootViewsChanged$1$1(View p0) {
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


// ============================================================
// CLASS: io.sentry.android.replay.WindowSpy$decorViewClass$2
// ============================================================
package io.sentry.android.replay;

final class WindowSpy$decorViewClass$2 extends Lambda {
    public static final WindowSpy$decorViewClass$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        Class.forName("com.android.internal.policy.DecorView");
        return Class.forName(..);
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.WindowSpy$windowField$2
// ============================================================
package io.sentry.android.replay;

final class WindowSpy$windowField$2 extends Lambda {
    public static final WindowSpy$windowField$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        w.a.getValue();
        if (if-eqz(y63.getValue(..))) goto L_19;
        y63.getValue(..).getDeclaredField("mWindow");
        Class.getDeclaredField(..).setAccessible(1);
        return Class.getDeclaredField(..);
        y63.getValue(..).toString();
      L_19:
        return 0;
    }

}

