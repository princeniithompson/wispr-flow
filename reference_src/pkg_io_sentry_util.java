// Package bundle: io.sentry.util (13 classes)

// ============================================================
// CLASS: io.sentry.util.AutoClosableReentrantLock
// ============================================================
package io.sentry.util;

public final class AutoClosableReentrantLock extends ReentrantLock {
    private static final long serialVersionUID = -3283069816958445549L;

    public final q a() {
        ReentrantLock.lock();
        new q(1);
        e = this;
        VarHandle.storeStoreFence();
        return new q(..);
    }

}


// ============================================================
// CLASS: io.sentry.util.Random
// ============================================================
package io.sentry.util;

public final class Random {
    public static final AtomicLong i = null;
    private static final long serialVersionUID = -4257915988930727506L;
    public long d;
    public final long e;

    static <clinit>() {
        System.nanoTime();
        new AtomicLong(System.nanoTime(..), v2);
        i = new AtomicLong(..);
        return;
    }

    public Random() {
        Random.a();
        Random.a();
        new Object();
        e = Random.a(..);
        d = Random.a(..);
        return;
    }

    public static long a() {
      L_0:
        Random.i.get();
        Random.i.compareAndSet(AtomicLong.get(..), v2, 12, v4);
        if (if-eqz(AtomicLong.compareAndSet(..))) goto L_0;
        return 12;
    }

    public final void b(byte[] p0) {
      L_1:
        if (if-ge(0, v1)) goto L_29;
        d = d;
      L_29:
        return;
    }

    public final double c() {
        d = d;
        return d;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_446 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_446
package io.sentry.util;

public abstract class AppClass_446 /* orig: a */ {
    public static final List a;
    public static final j0 b;
    public static final j0 c;

    static <clinit>() {
        Arrays.asList(v0);
        a = Arrays.asList(..);
        Arrays.asList(v0);
        new j0(400, 499);
        b = new j0(..);
        new j0(500, 599);
        c = new j0(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_447 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_447
package io.sentry.util;

public final class AppClass_447 /* orig: b */ extends Writer {
    public long d;

    public b() {
        new Writer();
        d = 0L;
        return;
    }

    public static int e(char p0) {
        if (if-gt(p0, 127)) goto L_6;
        return 1;
      L_6:
        if (if-gt(1, 2047)) goto L_c;
        return 2;
      L_c:
        Character.isSurrogate(1);
        if (if-eqz(Character.isSurrogate(..))) goto L_13;
        return 2;
      L_13:
        return 3;
    }

    public final void close() {
        return;
    }

    public final void flush() {
        return;
    }

    public final void write(int p0) {
        b.e(p0);
        d = d;
        return;
    }

    public final void write(String p0, int p1, int p2) {
      L_1:
        if (if-ge(p1, v1)) goto L_16;
        p0.charAt(p1);
        b.e(String.charAt(..));
        d = d;
      L_16:
        return;
    }

    public final void write(char[] p0, int p1, int p2) {
      L_1:
        if (if-ge(p1, v1)) goto L_14;
        b.e(v3);
        d = d;
      L_14:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_448 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_448
package io.sentry.util;

public abstract class AppClass_448 /* orig: c */ {
    public static final Charset a;

    static <clinit>() {
        Charset.forName("UTF-8");
        a = Charset.forName(..);
        return;
    }

    public static long a(d1 p0, r0 p1, y1 p2) {
        new b();
        p0.a(new b(..), p2);
        return d;
        p1.d(SentryLevel.ERROR, "Could not calculate size of serializable", d);
        return 0L;
    }

    public static HashMap b(Calendar p0) {
        new HashMap();
        p0.get(1);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("year", Integer.valueOf(..));
        p0.get(2);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("month", Integer.valueOf(..));
        p0.get(5);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("dayOfMonth", Integer.valueOf(..));
        p0.get(11);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("hourOfDay", Integer.valueOf(..));
        p0.get(12);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("minute", Integer.valueOf(..));
        p0.get(13);
        Integer.valueOf(Calendar.get(..));
        new HashMap(..).put("second", Integer.valueOf(..));
        return new HashMap(..);
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_449 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_449
package io.sentry.util;

public abstract class AppClass_449 /* orig: d */ {
    public abstract Object c() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_450 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_450
package io.sentry.util;

public final class AppClass_450 /* orig: e */ {
    public Object a;
    public final d b;
    public final AutoClosableReentrantLock c;

    public e(d p0) {
        new Object();
        a = 0;
        new ReentrantLock();
        c = new ReentrantLock(..);
        b = p0;
        return;
    }

    public final Object a() {
        if (if-nez(a)) goto L_26;
        c.a();
        if (if-nez(a)) goto L_19;
        b.c();
        a = d.c(..);
      L_19:
        AutoClosableReentrantLock.a(..).close();
      L_1d:
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(AutoClosableReentrantLock.a(..));
      L_25:
        throw this;
      L_26:
        return a;
    }

    public final void b(Object p0) {
        c.a();
        a = p0;
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_15:
        throw this;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_451 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_451
package io.sentry.util;

public final class AppClass_451 /* orig: f */ {
    public WeakReference a;
    public String b;

}


// ============================================================
// CLASS: io.sentry.util.AppClass_452 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_452
package io.sentry.util;

public abstract class AppClass_452 /* orig: g */ {
    public static final boolean a;
    public static final boolean b;

    static <clinit>() {
        System.getProperty("java.vendor");
        "The Android Project".equals(System.getProperty(..));
        a = String.equals(..);
        a = 0;
      L_12:
        System.getProperty("java.specification.version");
        if (if-eqz(System.getProperty(..))) goto L_2e;
        Double.valueOf(System.getProperty(..));
        Double.valueOf(..).doubleValue();
        if (if-ltz(Double.doubleValue(..))) goto L_2a;
      L_2a:
      L_2b:
        b = 0;
      L_2e:
        b = 0;
        b = 0;
      L_33:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_453 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_453
package io.sentry.util;

public abstract class AppClass_453 /* orig: h */ {
    public static final pg a;

    static <clinit>() {
        new pg(4);
        a = new pg(..);
        return;
    }

    public static Random a() {
        h.a.get();
        return ThreadLocal.get(..);
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_454 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_454
package io.sentry.util;

public abstract class AppClass_454 /* orig: i */ {
    public static final ConcurrentHashMap a;

    static <clinit>() {
        new ConcurrentHashMap();
        a = new ConcurrentHashMap(..);
        return;
    }

    public static boolean a(String p0, List p1) {
        if (if-eqz(p0)) goto L_69;
        if (if-eqz(p1)) goto L_69;
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_c;
      L_c:
        i.a.containsKey(p0);
        if (if-eqz(ConcurrentHashMap.containsKey(..))) goto L_1f;
        i.a.get(p0);
        ConcurrentHashMap.get(..).booleanValue();
        return Boolean.booleanValue(..);
      L_1f:
        p1.iterator();
      L_23:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3e;
        List.iterator(..).next();
        a.equalsIgnoreCase(Boolean.booleanValue(..));
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_23;
        i.a.put(Boolean.booleanValue(..), Boolean.TRUE);
        return 1;
      L_3e:
        Boolean.TRUE.iterator();
      L_42:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        List.iterator(..).next();
        if (if-nez(b)) goto L_54;
      L_54:
        0.matcher(Boolean.booleanValue(..));
        Pattern.matcher(..).matches();
      L_5c:
        if (if-eqz(Matcher.matches(..))) goto L_42;
        i.a.put(Boolean.booleanValue(..), Boolean.TRUE);
        return 1;
      L_64:
        i.a.put(Boolean.booleanValue(..), Boolean.FALSE);
      L_69:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_455 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_455
package io.sentry.util;

public abstract class AppClass_455 /* orig: j */ {
    public static final Charset a;
    public static final Pattern b;

    static <clinit>() {
        Charset.forName("UTF-8");
        a = Charset.forName(..);
        Pattern.compile("[\\W_]+");
        b = Pattern.compile(..);
        return;
    }

    public static String a(long p0) {
        if (if-gez(-1000L)) goto L_1e;
        if (if-gez(-1000L)) goto L_1e;
        new StringBuilder();
        new StringBuilder(..).append(p0, v6);
        new StringBuilder(..).append(" B");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_1e:
        new StringCharacterIterator("kMGTPE");
      L_25:
        if (if-lez(-999950L)) goto L_54;
        if (if-ltz(999950L)) goto L_34;
      L_34:
        Double.valueOf(StringBuilder.toString(..), v6);
        new StringCharacterIterator(..).current();
        Character.valueOf(StringCharacterIterator.current(..));
        String.format(Locale.ROOT, "%.1f %cB", v5);
        return String.format(..);
      L_54:
        new StringCharacterIterator(..).next();
    }

    public static String b(String p0) {
        if (if-eqz(p0)) goto L_2c;
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_9;
      L_9:
        new StringBuilder();
        p0.substring(0, 1);
        String.substring(..).toUpperCase(Locale.ROOT);
        new StringBuilder(..).append(String.toUpperCase(..));
        p0.substring(1);
        String.substring(..).toLowerCase(Locale.ROOT);
        new StringBuilder(..).append(String.toLowerCase(..));
        new StringBuilder(..).toString();
      L_2c:
        return StringBuilder.toString(..);
    }

    public static String c(List p0) {
        new StringBuilder();
        p0.iterator();
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        new StringBuilder(..).append(Iterator.next(..));
      L_18:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        new StringBuilder(..).append(",");
        Iterable.iterator(..).next();
        new StringBuilder(..).append(Iterator.next(..));
      L_2d:
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public static String d(String p0) {
        if (if-eqz(p0)) goto L_1a;
        p0.startsWith("\"");
        if (if-eqz(String.startsWith(..))) goto L_1a;
        p0.endsWith("\"");
        if (if-eqz(String.endsWith(..))) goto L_1a;
        p0.length();
        p0.substring(1, String.length(..));
      L_1a:
        return String.substring(..);
    }

}


// ============================================================
// CLASS: io.sentry.util.AppClass_456 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.util.AppClass_456
package io.sentry.util;

public abstract class AppClass_456 /* orig: k */ {
    public static final char[] a;

    static <clinit>() {
        a = 16;
        Arrays.fill(128, -1L, v2);
        return;
    }

    public static void a(char[] p0, long p1) {
        return;
    }

}

