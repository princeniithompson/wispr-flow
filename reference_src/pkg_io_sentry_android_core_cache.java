// Package bundle: io.sentry.android.core.cache (2 classes)

// ============================================================
// CLASS: io.sentry.android.core.cache.AppClass_525 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.core.cache.AppClass_525
package io.sentry.android.core.cache;

public final class AppClass_525 /* orig: a */ {
    public final Class a;
    public final String b;
    public final String c;
    public final l d;

    public a(Class p0, String p1, String p2, l p3) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        d = p3;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.core.cache.AppClass_526 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.core.cache.AppClass_526
package io.sentry.android.core.cache;

public final class AppClass_526 /* orig: b */ extends c {
    public static final List O;
    public c N;

    static <clinit>() {
        new l(16);
        new a(y.class, "ANR", "last_anr_report", new l(..));
        new l(17);
        new a(g1.class, "Tombstone", "last_tombstone_report", new l(..));
        Arrays.asList(a.<init>(..));
        O = Arrays.asList(..);
        return;
    }

    public static Long j(v5 p0, String p1, String p2) {
        p0.getCacheDirPath();
        new StringBuilder("Cache dir path should be set for getting ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append("s reported");
        new StringBuilder(..).toString();
        a.P(v5.getCacheDirPath(..), StringBuilder.toString(..));
        new File(v5.getCacheDirPath(..), p1);
        a.O(new File(..));
        if (if-eqz(a.O(..))) goto L_6b;
        a.O(..).equals("null");
        if (if-eqz(String.equals(..))) goto L_2e;
      L_2e:
        a.O(..).trim();
        Long.parseLong(String.trim(..));
        Long.valueOf(Long.parseLong(..), v3);
        return Long.valueOf(..);
        if (if-eqz(String.equals(..))) goto L_5a;
        Long.valueOf(..).getLogger();
        db0.j("Last ", p2, " marker does not exist. %s.");
        new File(..).getAbsolutePath();
        r0.f(SentryLevel.DEBUG, db0.j(..), v0);
      L_5a:
        v5.getLogger();
        db0.j("Error reading last ", db0.j(..), " marker");
        r0.d(SentryLevel.ERROR, db0.j(..), SentryLevel.DEBUG);
      L_6b:
        return 0;
    }

    public final boolean p(c p0, f0 p1) {
        c.p(p0, p1);
        d.b();
        p1.b("sentry:typeCheckHint");
        q6.class.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_74;
        e.c();
        if (if-eqz(e.c(..))) goto L_74;
        N.getClass();
        SystemClock.uptimeMillis();
        d.getStartupCrashDurationThresholdMillis();
        if (if-gtz(v)) goto L_74;
        d.getLogger();
        Long.valueOf(SystemClock.uptimeMillis(..), v7);
        r0.f(SentryLevel.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", v6);
        d.getOutboxPath();
        if (if-nez(v5.getOutboxPath(..))) goto L_5d;
        d.getLogger();
        r0.f(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file will not be written", v6);
      L_5d:
        new File("Outbox path is null, the startup crash marker file will not be written", "startup_crash");
        new File(..).createNewFile();
        v5.getLogger();
        r0.d(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", "Outbox path is null, the startup crash marker file will not be written");
      L_74:
        b.O.iterator();
      L_7a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_137;
        List.iterator(..).next();
        new l41(8);
        e = Iterator.next(..);
        i = d;
        v = this;
        VarHandle.storeStoreFence();
        p1.b("sentry:typeCheckHint");
        p1.b("sentry:typeCheckHint");
        a.isInstance(f0.b(..));
        if (if-eqz(Class.isInstance(..))) goto L_7a;
        if (if-eqz(f0.b(..))) goto L_7a;
        Long.valueOf(v, v9);
        Long.valueOf(v, v9);
      L_cc:
        i.getLogger();
        r0.f(SentryLevel.DEBUG, "Writing last reported %s marker with timestamp %d", v10);
        d.getCacheDirPath();
        if (if-nez(v5.getCacheDirPath(..))) goto L_f9;
        d.getLogger();
        db0.j("Cache dir path is null, the ", b, " marker will not be written");
        r0.f(SentryLevel.DEBUG, db0.j(..), " marker will not be written");
      L_f9:
        new File(v5.getCacheDirPath(..), db0.j(..));
        new FileOutputStream(new File(..));
        String.valueOf(v5.getLogger(..));
        String.valueOf(..).getBytes(c.M);
        new FileOutputStream(..).write(String.getBytes(..));
        new FileOutputStream(..).flush();
        new FileOutputStream(..).close();
        new FileOutputStream(..).close();
        String.getBytes(..).addSuppressed(new FileOutputStream(..));
      L_123:
        throw String.getBytes(..);
      L_124:
        " marker will not be written".getLogger();
        db0.j("Error writing the ", b, " marker to the disk");
        r0.d(SentryLevel.ERROR, db0.j(..), String.getBytes(..));
      L_137:
        return c.p(..);
    }

}

