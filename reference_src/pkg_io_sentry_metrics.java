// Package bundle: io.sentry.metrics (6 classes)

// ============================================================
// CLASS: io.sentry.metrics.AppClass_365 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_365
package io.sentry.metrics;

public abstract class AppClass_365 /* orig: a */ {
    public abstract void d(String p0, f p1) {
        // native or abstract
    }

    public abstract void f(String p0, Double p1, f p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.metrics.AppClass_366 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_366
package io.sentry.metrics;

public abstract class AppClass_366 /* orig: b */ {
    public abstract void a(boolean p0) {
        // native or abstract
    }

    public abstract void b(long p0) {
        // native or abstract
    }

    public abstract void e(d5 p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.metrics.AppClass_367 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_367
package io.sentry.metrics;

public abstract class AppClass_367 /* orig: c */ {
    public abstract b c(v5 p0, le4 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.metrics.AppClass_368 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_368
package io.sentry.metrics;

public class AppClass_368 /* orig: d */ {
    public final AutoClosableReentrantLock A;
    public boolean B;
    public boolean L;
    public final q M;
    public final v5 d;
    public final le4 e;
    public final ConcurrentLinkedQueue i;
    public final t4 v;
    public Future w;

    public d(v5 p0, le4 p1) {
        new Object();
        new ReentrantLock();
        A = new ReentrantLock(..);
        B = 0;
        L = 0;
        new q();
        M = new q(..);
        d = p0;
        e = p1;
        new ConcurrentLinkedQueue();
        i = new ConcurrentLinkedQueue(..);
        new t4(p0);
        v = new t4(..);
        return;
    }

    public void a(boolean p0) {
        L = 1;
        if (if-eqz(p0)) goto L_1a;
        d.d(1, 1);
        new a(12);
        e = this;
        VarHandle.storeStoreFence();
        t4.submit(new a(..));
        return;
      L_1a:
        d.getShutdownTimeoutMillis();
        t4.c(v5.getShutdownTimeoutMillis(..), 12);
      L_25:
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_31;
        d.c();
      L_31:
        return;
    }

    public final void b(long p0) {
        d.d(1, 1);
        TimeUnit.MILLISECONDS.toNanos(p0, v5);
        a.tryAcquireSharedNanos(1, TimeUnit.toNanos(..), v5);
        return;
        d.getLogger();
        r0.d(SentryLevel.ERROR, "Failed to flush metrics events", TimeUnit.toNanos(..));
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        return;
    }

    public final void c() {
        new ArrayList(1000);
      L_7:
        i.poll();
        if (if-eqz(ConcurrentLinkedQueue.poll(..))) goto L_14;
        new ArrayList(..).add(ConcurrentLinkedQueue.poll(..));
      L_14:
        i.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_20;
        new ArrayList(..).size();
        if (if-lt(ArrayList.size(..), 1000)) goto L_7;
      L_20:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_5a;
        new e5(new ArrayList(..));
        e.getClass();
        e.q(new e5(..));
        e.B(le4.q(..), 0);
        e.getLogger();
        r0.b(SentryLevel.WARNING, le4.q(..), "Capturing metrics failed.", v6);
      L_4c:
        new ArrayList(..).size();
        if (if-ge(0, ArrayList.size(..))) goto L_5a;
        M.a();
      L_5a:
        return;
    }

    public final void d(boolean p0, boolean p1) {
        if (if-eqz(B)) goto L_7;
        if (if-nez(p0)) goto L_7;
        return;
      L_7:
        A.a();
        if (if-nez(p0)) goto L_22;
        if (if-eqz(w)) goto L_22;
        w.isDone();
        if (if-nez(Future.isDone(..))) goto L_22;
        w.isCancelled();
        if (if-eqz(Future.isCancelled(..))) goto L_52;
      L_22:
        B = 1;
        if (if-eqz(p1)) goto L_2a;
      L_2a:
      L_2c:
        new b2(8);
        e = this;
        VarHandle.storeStoreFence();
        t4.k(new b2(..), 8, v4);
        w = t4.k(..);
        B = 0;
        d.getLogger();
        r0.d(SentryLevel.WARNING, "Metrics batch processor flush task rejected", t4.k(..));
      L_52:
        AutoClosableReentrantLock.a(..).close();
        return;
      L_56:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(SentryLevel.WARNING);
      L_5e:
        throw v5.getLogger(..);
    }

    public final void e(d5 p0) {
        if (if-eqz(L)) goto L_5;
        return;
      L_5:
        M.b();
        if (if-lt(q.b(..), 10000)) goto L_1d;
        d.getClientReportRecorder();
        e.a(DiscardReason.QUEUE_OVERFLOW, DataCategory.TraceMetric);
        return;
      L_1d:
        M.c();
        i.offer(DiscardReason.QUEUE_OVERFLOW);
        d.d(0, 0);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.metrics.AppClass_369 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_369
package io.sentry.metrics;

public final class AppClass_369 /* orig: e */ {
    public static final e d;
    public static final e e;

    static <clinit>() {
        new Object();
        d = new Object(..);
        new Object();
        e = new Object(..);
        return;
    }

    public void a(boolean p0) {
        return;
    }

    public void b(long p0) {
        return;
    }

    public b c(v5 p0, le4 p1) {
        new d(p0, p1);
        return new d(..);
    }

    public void d(String p0, f p1) {
        return;
    }

    public void e(d5 p0) {
        return;
    }

    public void f(String p0, Double p1, f p2) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.metrics.AppClass_370 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.metrics.AppClass_370
package io.sentry.metrics;

public final class AppClass_370 /* orig: f */ {
    public b4 a;

}

