// Package bundle: io.sentry.util.thread (3 classes)

// ============================================================
// CLASS: io.sentry.util.thread.AppClass_459 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.util.thread.AppClass_459
package io.sentry.util.thread;

public abstract class AppClass_459 /* orig: a */ {
    public abstract boolean a() {
        // native or abstract
    }

    public abstract String b() {
        // native or abstract
    }

    public abstract long c() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.util.thread.AppClass_460 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.util.thread.AppClass_460
package io.sentry.util.thread;

public final class AppClass_460 /* orig: b */ {
    public static final b a;

    static <clinit>() {
        new Object();
        a = new Object(..);
        return;
    }

    public final boolean a() {
        return 0;
    }

    public final String b() {
        return "";
    }

    public final long c() {
        return 0L;
    }

}


// ============================================================
// CLASS: io.sentry.util.thread.AppClass_461 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.util.thread.AppClass_461
package io.sentry.util.thread;

public final class AppClass_461 /* orig: c */ {
    public static final long a;
    public static final c b;

    static <clinit>() {
        Thread.currentThread();
        Thread.currentThread(..).getId();
        a = Thread.getId(..);
        new Object();
        b = new Object(..);
        return;
    }

    public final boolean a() {
        Thread.currentThread();
        Thread.currentThread(..).getId();
        if (if-nez(Thread.currentThread(..))) goto L_10;
        return 1;
      L_10:
        return 0;
    }

    public final String b() {
        Thread.currentThread();
        Thread.currentThread(..).getName();
        return Thread.getName(..);
    }

    public final long c() {
        Thread.currentThread();
        Thread.currentThread(..).getId();
        return Thread.getId(..);
    }

}

