// Package bundle: io.sentry.hints (12 classes)

// ============================================================
// CLASS: io.sentry.hints.EventDropReason
// ============================================================
package io.sentry.hints;

public final class EventDropReason extends Enum {
    private static final EventDropReason[] $VALUES;
    public static final EventDropReason MULTITHREADED_DEDUPLICATION;

    private static EventDropReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new EventDropReason("MULTITHREADED_DEDUPLICATION", 0);
        MULTITHREADED_DEDUPLICATION = new EventDropReason(..);
        EventDropReason.$values();
        $VALUES = EventDropReason.$values(..);
        return;
    }

    private EventDropReason(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static EventDropReason valueOf(String p0) {
        Enum.valueOf(EventDropReason.class, p0);
        return Enum.valueOf(..);
    }

    public static EventDropReason[] values() {
        EventDropReason.$VALUES.clone();
        return EventDropReason[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_330 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_330
package io.sentry.hints;

public abstract class AppClass_330 /* orig: a */ {
    public abstract Long b() {
        // native or abstract
    }

    public abstract boolean c() {
        // native or abstract
    }

    public abstract String e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_331 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_331
package io.sentry.hints;

public abstract class AppClass_331 /* orig: b */ {
    public abstract boolean a() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_332 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_332
package io.sentry.hints;

public abstract class AppClass_332 /* orig: c */ {
    public final CountDownLatch d;
    public final long e;
    public final r0 i;

    public c(long p0, r0 p1) {
        new Object();
        e = p0;
        new CountDownLatch(1);
        d = new CountDownLatch(..);
        i = p1;
        return;
    }

    public final boolean d() {
        d.await(e, v2, TimeUnit.MILLISECONDS);
        return CountDownLatch.await(..);
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
        i.d(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", d);
        return 0;
    }

    public abstract boolean f(u p0) {
        // native or abstract
    }

    public abstract void g(u p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_333 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_333
package io.sentry.hints;

public abstract class AppClass_333 /* orig: d */ {
}


// ============================================================
// CLASS: io.sentry.hints.AppClass_334 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_334
package io.sentry.hints;

public abstract class AppClass_334 /* orig: e */ {
    public abstract boolean d() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_335 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_335
package io.sentry.hints;

public abstract class AppClass_335 /* orig: f */ {
}


// ============================================================
// CLASS: io.sentry.hints.AppClass_336 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_336
package io.sentry.hints;

public abstract class AppClass_336 /* orig: g */ {
    public abstract boolean a() {
        // native or abstract
    }

    public abstract void c(boolean p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_337 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_337
package io.sentry.hints;

public abstract class AppClass_337 /* orig: h */ {
}


// ============================================================
// CLASS: io.sentry.hints.AppClass_338 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_338
package io.sentry.hints;

public final class AppClass_338 /* orig: i */ {
    public static final Field e(r0 p0, String p1) {
        Class.forName(p1);
        Class.forName(..).getDeclaredField("tag");
        Class.getDeclaredField(..).setAccessible(1);
        return Class.getDeclaredField(..);
        db0.j("Could not load ", p1, ".tag field");
        p0.f(SentryLevel.WARNING, db0.j(..), 0);
        return 0;
    }

    public static boolean f(r0 p0, String p1) {
        i.k(p0, p1);
        if (if-eqz(i.k(..))) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public static boolean h(v5 p0, String p1) {
        if (if-eqz(p0)) goto L_7;
        p0.getLogger();
      L_7:
      L_8:
        i.f(0, p1);
        return i.f(..);
    }

    public static Class k(r0 p0, String p1) {
        Class.forName(p1);
        return Class.forName(..);
        if (if-eqz(Class.forName(..))) goto L_33;
        "Failed to initialize ".concat(p1);
        Class.forName(..).d(SentryLevel.ERROR, String.concat(..), v0);
        if (if-eqz(Class.forName(..))) goto L_33;
        String.concat(String.concat(..));
        Class.forName(..).d(SentryLevel.ERROR, String.concat(..), v0);
        if (if-eqz(Class.forName(..))) goto L_33;
        "Class not available: ".concat(String.concat(..));
        Class.forName(..).f(SentryLevel.INFO, String.concat(..), 0);
      L_33:
        return 0;
    }

    public void a(DiscardReason p0, DataCategory p1) {
        return;
    }

    public Object b(a p0) {
        p0.run();
        return a.run(..);
    }

    public void c(DiscardReason p0, DataCategory p1, long p2) {
        return;
    }

    public void d(pk3 p0) {
        p0.run();
        return;
    }

    public void g(DiscardReason p0, o4 p1) {
        return;
    }

    public c i(c p0) {
        return p0;
    }

    public void j(DiscardReason p0, c p1) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_339 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_339
package io.sentry.hints;

public abstract class AppClass_339 /* orig: j */ {
    public abstract void b(boolean p0) {
        // native or abstract
    }

    public abstract boolean e() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.hints.AppClass_340 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.hints.AppClass_340
package io.sentry.hints;

public abstract class AppClass_340 /* orig: k */ {
}

