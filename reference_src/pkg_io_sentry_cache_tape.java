// Package bundle: io.sentry.cache.tape (7 classes)

// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_309 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_309
package io.sentry.cache.tape;

public final class AppClass_309 /* orig: a */ {
    public final boolean hasNext() {
        return 0;
    }

    public final Object next() {
        new NoSuchElementException("No elements in EmptyIterator!");
        throw new NoSuchElementException(..);
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_310 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_310
package io.sentry.cache.tape;

public final class AppClass_310 /* orig: b */ extends e {
    public final void D(Object p0) {
        return;
    }

    public final void L(int p0) {
        return;
    }

    public final void close() {
        return;
    }

    public final Iterator iterator() {
        new Object();
        return new Object(..);
    }

    public final int size() {
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_311 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_311
package io.sentry.cache.tape;

public final class AppClass_311 /* orig: c */ {
    public by4 d;
    public d e;

    public final boolean hasNext() {
        d.hasNext();
        return by4.hasNext(..);
    }

    public final Object next() {
        d.next();
        new ByteArrayInputStream(by4.next(..));
        new InputStreamReader(new ByteArrayInputStream(..), f.c);
        new BufferedReader(new InputStreamReader(..));
        a.getSerializer();
        d1.e(new BufferedReader(..), f.class);
        new BufferedReader(..).close();
        return d1.e(..);
        new BufferedReader(..).close();
        d1.e(..).addSuppressed(new BufferedReader(..));
      L_3e:
        throw d1.e(..);
      L_3f:
        a.getLogger();
        r0.b(SentryLevel.ERROR, d1.e(..), "Error reading entity from scope cache", 0);
        return 0;
    }

    public final void remove() {
        d.remove();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_312 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_312
package io.sentry.cache.tape;

public final class AppClass_312 /* orig: d */ extends e {
    public g d;
    public nq1 e;
    public d i;

    public final void D(Object p0) {
        e.reset();
        i.getClass();
        new OutputStreamWriter(e, f.c);
        new BufferedWriter(new OutputStreamWriter(..));
        a.getSerializer();
        d1.a(new BufferedWriter(..), p0);
        new BufferedWriter(..).close();
        e.e();
        e.size();
        d.getClass();
        if (if-eqz(nq1.e(..))) goto L_180;
        if (if-ltz(ByteArrayOutputStream.size(..))) goto L_17a;
        if (if-gt(ByteArrayOutputStream.size(..), p0)) goto L_17a;
        if (if-nez(O)) goto L_174;
        if (if-ne(N, -1)) goto L_4d;
      L_4d:
        if (if-ne(v, N)) goto L_54;
        d.G0(1);
      L_54:
        if (if-nez(v)) goto L_65;
      L_65:
        if (if-ltz(v18)) goto L_7c;
      L_7c:
      L_83:
        if (if-ltz(v10)) goto L_8b;
      L_8b:
        if (if-ltz(v10)) goto L_8b;
        d.setLength(i, v7);
        d.getChannel();
        RandomAccessFile.getChannel(..).force(1);
        d.K0(a, a);
        if (if-gtz(a)) goto L_d9;
        d.getChannel();
        RandomAccessFile.getChannel(..).position(i, v10);
        RandomAccessFile.getChannel(..).transferTo(32L, v20, v21, v22, RandomAccessFile.getChannel(..));
        if (if-nez(FileChannel.transferTo(..))) goto L_d3;
      L_d3:
        ra0.h("Copied insufficient number of bytes!");
        return;
      L_d9:
      L_db:
        if (if-gez(w)) goto L_ff;
        d.L0(v, i, RandomAccessFile.getChannel(..), a, v10, a, v12);
        new f(a, v12, b);
        A = new f(..);
      L_fd:
      L_ff:
        d.L0(v, i, RandomAccessFile.getChannel(..), a, v10, a, v12);
      L_106:
        i = v;
        if (if-eqz(M)) goto L_124;
      L_110:
        if (if-lez(RandomAccessFile.getChannel(..))) goto L_124;
        Math.min(0L, b, 4096L, a);
        d.J0(Math.min(..), 32L, i, g.P);
      L_124:
        if (if-nez(v)) goto L_12b;
      L_12b:
      L_12c:
        if (if-eqz(0)) goto L_131;
      L_12e:
      L_131:
        d.K0(a, Math.min(..));
      L_140:
        new f(32L, v12, ByteArrayOutputStream.size(..));
        g.M0(B, 0, ByteArrayOutputStream.size(..));
        d.J0(4, 32L, v12, B);
        d.J0(ByteArrayOutputStream.size(..), b, a, "Copied insufficient number of bytes!");
        if (if-eqz(0)) goto L_155;
      L_155:
      L_15a:
        d.L0(b, i, Math.min(..), a, v10, 32L, v12);
        A = new f(..);
        v = v;
        L = L;
        if (if-eqz(0)) goto L_173;
        w = new f(..);
      L_173:
        return;
      L_174:
        ra0.p("closed");
        return;
      L_17a:
        new IndexOutOfBoundsException();
        throw new IndexOutOfBoundsException(..);
      L_180:
        jl0.d("data == null");
        return;
        4.close();
        "data == null".addSuppressed("data == null");
      L_190:
        throw "data == null";
    }

    public final void L(int p0) {
        d.G0(p0);
        return;
    }

    public final void clear() {
        d.clear();
        return;
    }

    public final void close() {
        d.close();
        return;
    }

    public final Iterator iterator() {
        d.iterator();
        new Object();
        e = this;
        d = g.iterator(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final int size() {
        return v;
    }

    public final String toString() {
        new StringBuilder("FileObjectQueue{queueFile=");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_313 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_313
package io.sentry.cache.tape;

public abstract class AppClass_313 /* orig: e */ {
    public abstract void D(Object p0) {
        // native or abstract
    }

    public abstract void L(int p0) {
        // native or abstract
    }

    public void clear() {
        e.size();
        e.L(e.size(..));
        return;
    }

    public abstract int size() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_314 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_314
package io.sentry.cache.tape;

public final class AppClass_314 /* orig: f */ {
    public static final f c;
    public final long a;
    public final int b;

    static <clinit>() {
        new f(0L, v2, 0);
        c = new f(..);
        return;
    }

    public f(long p0, int p1) {
        new Object();
        a = p0;
        b = p1;
        return;
    }

    public final String toString() {
        new StringBuilder();
        f.class.getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).append("[position=");
        new StringBuilder(..).append(a, v2);
        new StringBuilder(..).append(", length=");
        db0.m(new StringBuilder(..), b, "]");
        return db0.m(..);
    }

}


// ============================================================
// CLASS: io.sentry.cache.tape.AppClass_315 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.cache.tape.AppClass_315
package io.sentry.cache.tape;

public final class AppClass_315 /* orig: g */ {
    public static final byte[] P;
    public f A;
    public byte[] B;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public RandomAccessFile d;
    public File e;
    public long i;
    public int v;
    public f w;

    static <clinit>() {
        P = 4096;
        return;
    }

    public static RandomAccessFile D(File p0) {
        p0.exists();
        if (if-nez(File.exists(..))) goto L_50;
        new StringBuilder();
        p0.getPath();
        new StringBuilder(..).append(File.getPath(..));
        new StringBuilder(..).append(".tmp");
        new StringBuilder(..).toString();
        new File(StringBuilder.toString(..));
        new RandomAccessFile(new File(..), "rwd");
        new RandomAccessFile(..).setLength(4096L, v4);
        new RandomAccessFile(..).seek(0L, v6);
        new RandomAccessFile(..).writeInt(-2147483647);
        new RandomAccessFile(..).writeLong(4096L, v4);
        new RandomAccessFile(..).close();
        new File(..).renameTo(p0);
        if (if-eqz(File.renameTo(..))) goto L_44;
      L_44:
        z92.g("Rename failed!");
        return 0;
        new RandomAccessFile(..).close();
        throw 0;
      L_50:
        new RandomAccessFile(0, "rwd");
        return new RandomAccessFile(..);
    }

    public static long F0(byte[] p0, int p1) {
        return v0;
    }

    public static void M0(byte[] p0, int p1, int p2) {
        return;
    }

    public static void N0(int p0, long p1, byte[] p2) {
        return;
    }

    public static int q0(byte[] p0, int p1) {
        return v0;
    }

    public final void G0(int p0) {
        if (if-ltz(p0)) goto L_92;
        if (if-nez(p0)) goto L_c;
      L_c:
        if (if-ne(p0, v)) goto L_14;
        g.clear();
        return;
      L_14:
        if (if-eqz(v)) goto L_8e;
        if (if-gt(p0, v)) goto L_7a;
      L_25:
        if (if-ge(0, p0)) goto L_43;
        g.K0(a, v5);
        g.I0(4, g.K0(..), v5, B);
        if (if-nez(g.I0(..))) goto L_3c;
      L_3c:
        g.q0(B, 0);
      L_43:
        g.L0(v, i, 0, g.K0(..), v5, a, v7);
        v = v;
        L = L;
        new f(g.K0(..), v5, g.q0(..));
        w = new f(..);
        if (if-eqz(M)) goto L_79;
      L_65:
        if (if-lez(M)) goto L_79;
        Math.min(0L, v15, 4096L, i);
        g.J0(Math.min(..), a, v10, g.P);
      L_79:
        return;
      L_7a:
        sx2.u(p0, "Cannot remove more elements (", ") than present in queue (");
        db0.m(sx2.u(..), v, ").");
        ra0.j(db0.m(..));
        return;
      L_8e:
        ag5.q();
        return;
      L_92:
        sx2.i(p0, "Cannot remove negative (", ") number of elements.");
        ra0.j(sx2.i(..));
        return;
    }

    public final void H0() {
        d.close();
        e.delete();
        g.D(e);
        d = g.D(..);
        g.d0();
        return;
    }

    public final boolean I0(int p0, long p1, byte[] p2) {
        g.K0(p1, v8);
        if (if-gtz(v1)) goto L_18;
        d.seek(g.K0(..), v8);
        d.readFully(p2, 0, p0);
      L_18:
        d.seek(d, v8);
        d.readFully(p2, 0, v1);
        d.seek(32L, i);
        d.readFully(p2, v1, p0);
      L_2f:
        return 1;
        1.H0();
        throw 1;
        1.H0();
      L_3a:
        return 0;
    }

    public final void J0(int p0, long p1, byte[] p2) {
        g.K0(p1, v8);
        if (if-gtz(v0)) goto L_18;
        d.seek(g.K0(..), v8);
        d.write(p2, 0, p0);
        return;
      L_18:
        d.seek(g.K0(..), v8);
        d.write(p2, 0, v0);
        d.seek(32L, i);
        d.write(p2, v0, p0);
        return;
    }

    public final long K0(long p0) {
        if (if-gez(this)) goto L_7;
        return p0;
      L_7:
        return p0;
    }

    public final f L(long p0) {
        if (if-nez(0L)) goto L_9;
      L_9:
        g.I0(4, p0, v5, B);
        if (if-nez(g.I0(..))) goto L_13;
      L_10:
        return f.c;
      L_13:
        g.q0(B, 0);
        new f(p0, v5, g.q0(..));
        return new f(..);
    }

    public final void L0(int p0, long p1, long p2, long p3) {
        d.seek(0L, v2);
        g.M0(B, 0, -2147483647);
        g.N0(4, p1, v6, B);
        g.M0(B, 12, p0);
        g.N0(16, p2, v8, B);
        g.N0(24, p3, v10, B);
        d.write(B, 0, 32);
        return;
    }

    public final void clear() {
        if (if-nez(O)) goto L_4b;
        g.L0(0, 4096L, v4, 0L, v6, 0L, v8);
        if (if-eqz(M)) goto L_24;
        d.seek(32L, 4096L);
        d.write(g.P, 0, 4064);
      L_24:
        v = 0;
        w = f.c;
        A = f.c;
        if (if-lez(f.c)) goto L_43;
        d.setLength(4096L, 0L);
        d.getChannel();
        RandomAccessFile.getChannel(..).force(1);
      L_43:
        i = 4096L;
        L = L;
        return;
      L_4b:
        ra0.p("closed");
        return;
    }

    public final void close() {
        O = 1;
        d.close();
        return;
    }

    public final void d0() {
        d.seek(0L, v2);
        d.readFully(B);
        g.F0(B, 4);
        i = g.F0(..);
        g.q0(B, 12);
        v = g.q0(..);
        g.F0(B, 16);
        g.F0(B, 24);
        d.length();
        if (if-gtz(i)) goto L_5d;
        if (if-lez(i)) goto L_4a;
        g.L(g.F0(..), v3);
        w = g.L(..);
        g.L(g.F0(..), B);
        A = g.L(..);
        return;
      L_4a:
        new StringBuilder("File is corrupt; length stored in header (");
        sx2.l(i, g.L(..), ") is invalid.", new StringBuilder(..));
        z92.g(sx2.l(..));
        return;
      L_5d:
        xp5.p(i, RandomAccessFile.length(..), "File is truncated. Expected length: ", ", Actual length: ");
        d.length();
        xp5.p(..).append(RandomAccessFile.length(..), v3);
        xp5.p(..).toString();
        new IOException(StringBuilder.toString(..));
        throw new IOException(..);
    }

    public final Iterator iterator() {
        new by4(1);
        w = this;
        e = 0;
        i = a;
        v = L;
        VarHandle.storeStoreFence();
        return new by4(..);
    }

    public final String toString() {
        new StringBuilder("QueueFile{file=");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", zero=");
        new StringBuilder(..).append(M);
        new StringBuilder(..).append(", length=");
        new StringBuilder(..).append(i, v2);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(v);
        new StringBuilder(..).append(", first=");
        new StringBuilder(..).append(w);
        new StringBuilder(..).append(", last=");
        new StringBuilder(..).append(A);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}

