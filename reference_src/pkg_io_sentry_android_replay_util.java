// Package bundle: io.sentry.android.replay.util (7 classes)

// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_281 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_281
package io.sentry.android.replay.util;

public final class AppClass_281 /* orig: a */ extends Drawable {
    public static final int d;
    public static final int e;
    public Paint a;
    public Rect b;
    public List c;

    static <clinit>() {
        Color.argb(32, 255, 20, 20);
        d = Color.argb(..);
        Color.argb(128, 255, 20, 20);
        e = Color.argb(..);
        return;
    }

    public final void draw(Canvas p0) {
        p0.getClass();
        a.setTextSize(32.0f);
        a.setColor(0xff000000);
        a.setStrokeWidth(6.0f);
        c.iterator();
      L_1c:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_be;
        List.iterator(..).next();
        a.setColor(a.d);
        a.setStyle(Paint$Style.FILL);
        p0.drawRect(Iterator.next(..), a);
        a.setColor(a.e);
        a.setStyle(Paint$Style.STROKE);
        p0.drawRect(Iterator.next(..), a);
        new StringBuilder();
        new StringBuilder(..).append(left);
        new StringBuilder(..).append(47);
        new StringBuilder(..).append(top);
        new StringBuilder(..).toString();
        StringBuilder.toString(..).length();
        a.getTextBounds(StringBuilder.toString(..), 0, String.length(..), b);
        a.setColor(-1);
        a.setStyle(Paint$Style.STROKE);
        p0.drawText(StringBuilder.toString(..), left, top, a);
        a.setColor(0xff000000);
        a.setStyle(Paint$Style.FILL);
        p0.drawText(StringBuilder.toString(..), left, top, a);
        new StringBuilder();
        new StringBuilder(..).append(right);
        new StringBuilder(..).append(47);
        new StringBuilder(..).append(bottom);
        new StringBuilder(..).toString();
        StringBuilder.toString(..).length();
        a.getTextBounds(StringBuilder.toString(..), 0, String.length(..), b);
        b.width();
        b.height();
        a.setColor(-1);
        a.setStyle(Paint$Style.STROKE);
        p0.drawText(StringBuilder.toString(..), right, bottom, a);
        a.setColor(0xff000000);
        a.setStyle(Paint$Style.FILL);
        p0.drawText(StringBuilder.toString(..), right, bottom, a);
      L_be:
        return;
    }

    public final int getOpacity() {
        return -3;
    }

    public final void setAlpha(int p0) {
        return;
    }

    public final void setColorFilter(ColorFilter p0) {
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_282 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_282
package io.sentry.android.replay.util;

public final class AppClass_282 /* orig: b */ {
    public final ScheduledExecutorService d;
    public final v5 e;

    public b(ScheduledExecutorService p0, v5 p1) {
        p1.getClass();
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final boolean awaitTermination(long p0, TimeUnit p1) {
        d.awaitTermination(p0, v2, p1);
        return ExecutorService.awaitTermination(..);
    }

    public final void close() {
        ForkJoinPool.commonPool();
        if (if-ne(this, ForkJoinPool.commonPool(..))) goto L_7;
      L_7:
        d.isTerminated();
        if (if-nez(ExecutorService.isTerminated(..))) goto L_2e;
        b.shutdown();
      L_13:
        if (if-nez(ExecutorService.isTerminated(..))) goto L_25;
        d.awaitTermination(1L, v5, TimeUnit.DAYS);
        if (if-nez(0)) goto L_13;
        b.shutdownNow();
      L_25:
        if (if-eqz(1)) goto L_2e;
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
      L_2e:
        return;
    }

    public final void execute(Runnable p0) {
        d.execute(p0);
        return;
    }

    public final List invokeAll(Collection p0) {
        d.invokeAll(p0);
        return ExecutorService.invokeAll(..);
    }

    public final List invokeAll(Collection p0, long p1, TimeUnit p2) {
        d.invokeAll(p0, p1, v3, p2);
        return ExecutorService.invokeAll(..);
    }

    public final Object invokeAny(Collection p0) {
        d.invokeAny(p0);
        return ExecutorService.invokeAny(..);
    }

    public final Object invokeAny(Collection p0, long p1, TimeUnit p2) {
        d.invokeAny(p0, p1, v3, p2);
        return ExecutorService.invokeAny(..);
    }

    public final boolean isShutdown() {
        d.isShutdown();
        return ExecutorService.isShutdown(..);
    }

    public final boolean isTerminated() {
        d.isTerminated();
        return ExecutorService.isTerminated(..);
    }

    public final ScheduledFuture schedule(Runnable p0, long p1, TimeUnit p2) {
        d.schedule(p0, p1, v3, p2);
        return ScheduledExecutorService.schedule(..);
    }

    public final ScheduledFuture schedule(Callable p0, long p1, TimeUnit p2) {
        d.schedule(p0, p1, v3, p2);
        return ScheduledExecutorService.schedule(..);
    }

    public final ScheduledFuture scheduleAtFixedRate(Runnable p0, long p1, long p2, TimeUnit p3) {
        d.scheduleAtFixedRate(p0, p1, v3, p2, v5, p3);
        return ScheduledExecutorService.scheduleAtFixedRate(..);
    }

    public final ScheduledFuture scheduleWithFixedDelay(Runnable p0, long p1, long p2, TimeUnit p3) {
        d.scheduleWithFixedDelay(p0, p1, v3, p2, v5, p3);
        return ScheduledExecutorService.scheduleWithFixedDelay(..);
    }

    public final void shutdown() {
        d.isShutdown();
        if (if-nez(ExecutorService.isShutdown(..))) goto L_11;
        d.shutdown();
      L_11:
        e.getShutdownTimeoutMillis();
        d.awaitTermination(v5.getShutdownTimeoutMillis(..), v1, TimeUnit.MILLISECONDS);
        if (if-nez(ExecutorService.awaitTermination(..))) goto L_2f;
        b.shutdownNow();
        b.shutdownNow();
        Thread.currentThread();
        Thread.currentThread(..).interrupt();
      L_2f:
        return;
      L_31:
        throw Thread.currentThread(..);
    }

    public final List shutdownNow() {
        d.shutdownNow();
        return ExecutorService.shutdownNow(..);
    }

    public final Future submit(Runnable p0) {
        p0.getClass();
        Thread.currentThread();
        Thread.currentThread(..).getName();
        Thread.getName(..).getClass();
        d.t(Thread.getName(..), "SentryReplayIntegration", 0);
        if (if-eqz(d.t(..))) goto L_1c;
        p0.run();
        return 0;
      L_1c:
        new q3(10);
        e = p0;
        i = this;
        VarHandle.storeStoreFence();
        d.submit(new q3(..));
        return ExecutorService.submit(..);
        e.getLogger();
        new StringBuilder("Failed to submit task ");
        if (if-eqz("Failed to submit task ")) goto L_4a;
      L_4a:
      L_4c:
        db0.o(new StringBuilder(..), "", " to executor");
        r0.d(SentryLevel.ERROR, db0.o(..), d);
        return 0;
    }

    public final Future submit(Runnable p0, Object p1) {
        d.submit(p0, p1);
        return ExecutorService.submit(..);
    }

    public final Future submit(Callable p0) {
        d.submit(p0);
        return ExecutorService.submit(..);
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_283 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_283
package io.sentry.android.replay.util;

public final class AppClass_283 /* orig: c */ {
    public final String d;
    public final Runnable e;

    public c(Runnable p0, String p1) {
        p0.getClass();
        new Object();
        d = p1;
        e = p0;
        return;
    }

    public final void run() {
        e.run();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_284 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_284
package io.sentry.android.replay.util;

public abstract class AppClass_284 /* orig: d */ {
    public static final int[] a;

    static <clinit>() {
        SystemProperties$Property.values();
        SystemProperties$Property.SOC_MODEL.ordinal();
        Enum.ordinal();
        a = SystemProperties$Property.values(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_285 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_285
package io.sentry.android.replay.util;

public final class AppClass_285 /* orig: e */ {
    static <clinit>() {
        return;
    }

    public static String a(SystemProperties$Property p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_19;
        if (if-ne(Enum.ordinal(..), 2)) goto L_14;
      L_14:
        ra0.d();
        return 0;
      L_19:
      L_1b:
        Build.SOC_MODEL.getClass();
        return Build.SOC_MODEL;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.AppClass_286 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.util.AppClass_286
package io.sentry.android.replay.util;

public abstract class AppClass_286 /* orig: f */ {
    public abstract int a(int p0) {
        // native or abstract
    }

    public abstract float b(int p0, int p1) {
        // native or abstract
    }

    public abstract int c(int p0) {
        // native or abstract
    }

    public abstract int d() {
        // native or abstract
    }

    public abstract Integer e() {
        // native or abstract
    }

    public abstract int f(int p0) {
        // native or abstract
    }

    public abstract int g(int p0) {
        // native or abstract
    }

    public abstract int h(int p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.util.SystemProperties$Property
// ============================================================
package io.sentry.android.replay.util;

public final class SystemProperties$Property extends Enum {
    private static final qm1 $ENTRIES;
    private static final SystemProperties$Property[] $VALUES;
    public static final SystemProperties$Property SOC_MANUFACTURER;
    public static final SystemProperties$Property SOC_MODEL;

    private static final SystemProperties$Property[] $values() {
        return v0;
    }

    static <clinit>() {
        new SystemProperties$Property("SOC_MODEL", 0);
        SOC_MODEL = new SystemProperties$Property(..);
        new SystemProperties$Property("SOC_MANUFACTURER", 1);
        SOC_MANUFACTURER = new SystemProperties$Property(..);
        SystemProperties$Property.$values();
        $VALUES = SystemProperties$Property.$values(..);
        a.a(SystemProperties$Property.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private SystemProperties$Property(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return SystemProperties$Property.$ENTRIES;
    }

    public static SystemProperties$Property valueOf(String p0) {
        Enum.valueOf(SystemProperties$Property.class, p0);
        return Enum.valueOf(..);
    }

    public static SystemProperties$Property[] values() {
        SystemProperties$Property.$VALUES.clone();
        return Object.clone(..);
    }

}

