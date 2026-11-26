// Package bundle: io.sentry.instrumentation.file (5 classes)

// ============================================================
// CLASS: io.sentry.instrumentation.file.AppClass_341 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.instrumentation.file.AppClass_341
package io.sentry.instrumentation.file;

public abstract class AppClass_341 /* orig: a */ {
    public abstract Object call() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.instrumentation.file.AppClass_342 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.instrumentation.file.AppClass_342
package io.sentry.instrumentation.file;

public final class AppClass_342 /* orig: b */ {
    public final f1 a;
    public final File b;
    public final v5 c;
    public SpanStatus d;
    public long e;
    public final s f;

    public b(f1 p0, File p1, v5 p2) {
        new Object();
        d = SpanStatus.OK;
        a = p0;
        b = p1;
        c = p2;
        new s(p2);
        f = new s(..);
        x4.d();
        x4.d(..).a("FileIO");
        return;
    }

    public final void a(Closeable p0) {
        p0.close();
        b.b();
        return;
        d = SpanStatus.INTERNAL_ERROR;
        if (if-eqz(a)) goto L_15;
        a.n(p0);
      L_15:
        throw p0;
      L_16:
        b.b();
        throw p0;
    }

    public final void b() {
        if (if-eqz(a)) goto L_ab;
        j.a(e, v2);
        if (if-eqz(b)) goto L_7a;
        j.a(e, v5);
        c.isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_3a;
        new StringBuilder();
        b.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(j.a(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
      L_3a:
        b.getName();
        File.getName(..).lastIndexOf(46);
        if (if-lez(String.lastIndexOf(..))) goto L_61;
        b.getName();
        File.getName(..).length();
        if (if-ge(String.lastIndexOf(..), String.length(..))) goto L_61;
        b.getName();
        File.getName(..).substring(String.lastIndexOf(..));
        db0.k("***", String.substring(..), " (", StringBuilder.toString(..), ")");
      L_61:
        db0.j("*** (", db0.k(..), ")");
      L_67:
        a.f(db0.j(..));
        c.isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_7d;
        b.getAbsolutePath();
        a.r(File.getAbsolutePath(..), "file.path");
      L_7a:
        a.f("file.path");
      L_7d:
        Long.valueOf(e, File.getAbsolutePath(..));
        a.r(Long.valueOf(..), "file.size");
        c.getThreadChecker();
        a.a();
        Boolean.valueOf(a.a(..));
        a.r(Boolean.valueOf(..), "blocked_main_thread");
        if (if-eqz(a.a(..))) goto L_a6;
        f.b();
        a.r(s.b(..), "call_stack");
      L_a6:
        a.o(d);
      L_ab:
        return;
    }

    public final Object c(a p0) {
        p0.call();
        if (if-eqz(v0)) goto L_1b;
        a.call(..).intValue();
        if (if-eq(Integer.intValue(..), -1)) goto L_31;
        e = e;
        return a.call(..);
      L_1b:
        if (if-eqz(Integer.intValue(..))) goto L_31;
        a.call(..).longValue();
        if (if-eqz(-1L)) goto L_31;
        e = e;
      L_31:
        return a.call(..);
      L_32:
        d = SpanStatus.INTERNAL_ERROR;
        if (if-eqz(a)) goto L_3d;
        a.n(a.call(..));
      L_3d:
        throw a.call(..);
    }

}


// ============================================================
// CLASS: io.sentry.instrumentation.file.AppClass_343 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.instrumentation.file.AppClass_343
package io.sentry.instrumentation.file;

public final class AppClass_343 /* orig: c */ {
    public final int d;
    public byte[] e;
    public int i;
    public int v;
    public Closeable w;

    public c(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final Object call() {
        d.write(e, i, v);
        Integer.valueOf(v);
        return Integer.valueOf(..);
        d.read(e, i, v);
        Integer.valueOf(FileInputStream.read(..));
        return Integer.valueOf(..);
    }

}


// ============================================================
// CLASS: io.sentry.instrumentation.file.AppClass_344 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.instrumentation.file.AppClass_344
package io.sentry.instrumentation.file;

public final class AppClass_344 /* orig: d */ extends FileInputStream {
    public FileInputStream d;
    public b e;

    public final void close() {
        e.a(d);
        FileInputStream.close();
        return;
    }

    public final int read() {
        new AtomicInteger(0);
        new b6(6);
        i = this;
        e = new AtomicInteger(..);
        VarHandle.storeStoreFence();
        e.c(new b6(..));
        new AtomicInteger(..).get();
        return AtomicInteger.get(..);
    }

    public final int read(byte[] p0) {
        new b6(5);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        e.c(new b6(..));
        b.c(..).intValue();
        return Integer.intValue(..);
    }

    public final int read(byte[] p0, int p1, int p2) {
        new c(0);
        w = this;
        e = p0;
        i = p1;
        v = p2;
        VarHandle.storeStoreFence();
        e.c(new c(..));
        b.c(..).intValue();
        return Integer.intValue(..);
    }

    public final long skip(long p0) {
        new y95(2);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        e.c(new y95(..));
        b.c(..).longValue();
        return Long.longValue(..);
    }

}


// ============================================================
// CLASS: io.sentry.instrumentation.file.AppClass_345 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.instrumentation.file.AppClass_345
package io.sentry.instrumentation.file;

public final class AppClass_345 /* orig: e */ extends FileOutputStream {
    public final FileOutputStream d;
    public final b e;

    public e(t4 p0) {
        FileOutputStream.getFD();
        new FileOutputStream(FileOutputStream.getFD(..));
        new b(i, e, d);
        e = new b(..);
        d = v;
        return;
        new FileNotFoundException("No file descriptor");
        throw new FileNotFoundException(..);
    }

    public static t4 e(File p0, FileOutputStream p1, boolean p2) {
        if (if-eqz(g.a)) goto L_d;
        y3.e();
        y3.e(..).n();
      L_d:
        y3.e();
        y3.e(..).c();
      L_15:
        if (if-eqz(y0.c(..))) goto L_1e;
        y0.c(..).i("file.write");
      L_1e:
      L_1f:
        y3.e();
        y3.e(..).m();
        new Object();
        e = p0;
        i = 0;
        v = p1;
        d = y0.m(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final void close() {
        e.a(d);
        FileOutputStream.close();
        return;
    }

    public final void write(int p0) {
        new Object();
        e = this;
        d = p0;
        VarHandle.storeStoreFence();
        e.c(new Object(..));
        return;
    }

    public final void write(byte[] p0) {
        new b6(7);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        e.c(new b6(..));
        return;
    }

    public final void write(byte[] p0, int p1, int p2) {
        new c(1);
        w = this;
        e = p0;
        i = p1;
        v = p2;
        VarHandle.storeStoreFence();
        e.c(new c(..));
        return;
    }

}

