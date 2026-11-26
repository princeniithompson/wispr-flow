// Package bundle: io.sentry.backpressure (3 classes)

// ============================================================
// CLASS: io.sentry.backpressure.AppClass_300 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.backpressure.AppClass_300
package io.sentry.backpressure;

public final class AppClass_300 /* orig: a */ {
    public v5 d;
    public s3 e;
    public int i;
    public Future v;
    public AutoClosableReentrantLock w;

    public final int a() {
        return i;
    }

    public final void b(int p0) {
        d.getExecutorService();
        b1.isClosed();
        if (if-nez(b1.isClosed(..))) goto L_37;
        w.a();
        b1.k(this, v2, v3);
        v = b1.k(..);
        d.getLogger();
        r0.d(SentryLevel.WARNING, "Backpressure monitor reschedule task rejected", b1.k(..));
      L_2a:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_2e:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(b1.k(..));
      L_36:
        throw v5.getLogger(..);
      L_37:
        return;
    }

    public final void close() {
        if (if-eqz(v)) goto L_1c;
        w.a();
        Future.cancel(1);
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_1b:
        throw v;
      L_1c:
        return;
    }

    public final void run() {
        e.d();
        if (if-eqz(s3.d(..))) goto L_1f;
        if (if-lez(i)) goto L_1c;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", v4);
      L_1c:
        i = 0;
      L_1f:
        if (if-ge(SentryLevel.DEBUG, 10)) goto L_3c;
        i = SentryLevel.DEBUG;
        v5.getLogger();
        Integer.valueOf(i);
        r0.f(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", v2);
      L_3c:
        a.b(10000);
        return;
    }

    public final void start() {
        a.b(500);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.backpressure.AppClass_301 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.backpressure.AppClass_301
package io.sentry.backpressure;

public abstract class AppClass_301 /* orig: b */ {
    public abstract int a() {
        // native or abstract
    }

    public abstract void close() {
        // native or abstract
    }

    public abstract void start() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.backpressure.AppClass_302 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.backpressure.AppClass_302
package io.sentry.backpressure;

public final class AppClass_302 /* orig: c */ {
    public static final c d;

    static <clinit>() {
        new Object();
        d = new Object(..);
        return;
    }

    public final int a() {
        return 0;
    }

    public final void close() {
        return;
    }

    public final void start() {
        return;
    }

}

