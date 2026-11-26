// Package bundle: io.github.jan.supabase.network (4 classes)

// ============================================================
// CLASS: io.github.jan.supabase.network.AppClass_596 (orig: a)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.network.AppClass_596
package io.github.jan.supabase.network;

public final class AppClass_596 /* orig: a */ extends ma4 {
    public String b;
    public long c;
    public q44 d;
    public a e;

    public final void E(eh2 p0, List p1) {
        new y43(0);
        e = this;
        VarHandle.storeStoreFence();
        p0.b(g41.b, new y43(..));
        new ch2(18);
        p0.b(b.d, new ch2(..));
        new y43(1);
        e = this;
        VarHandle.storeStoreFence();
        p0.b(i.b, new y43(..));
        p1.iterator();
      L_30:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        Iterator.next(..).invoke(p0);
      L_40:
        return;
    }

    public final Object F(String p0, Function1 p1, ContinuationImpl p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        w = w;
      L_13:
        new KtorSupabaseHttpClient$request$1(this, p2);
      L_18:
        if (if-eqz(w)) goto L_3d;
        if (if-ne(w, 1)) goto L_37;
        b.b(i);
      L_37:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3d:
        b.b(i);
        new ci2();
        e.getClass();
        hi6.b(a, e);
        d.invoke(new ci2(..));
        lf4.i(a);
        Object.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_7b;
        new StringBuilder("Starting ");
        g.h(new StringBuilder(..), a, " request to endpoint ", lf4.i(..));
        uy5.c.F(LogLevel.d, 0, g.h(..));
      L_7b:
        new ci2();
        hi6.b(a, e);
        d.invoke(new ci2(..));
        new b(new ci2(..), e);
        d = new ci2(..);
        e = lf4.i(..);
        w = 1;
        new b(..).b(new KtorSupabaseHttpClient$request$1(..));
        if (if-ne(b.b(..), CoroutineSingletons.d)) goto L_9c;
        return CoroutineSingletons.d;
      L_9c:
      L_9f:
        b.b(..).d();
        b.b(..).c();
        dd0.l0(M, CoroutineSingletons.d, DurationUnit.i);
        Object.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_e5;
        new StringBuilder();
        xp5.x(new StringBuilder(..), a, " request to endpoint ", lf4.i(..), " successfully finished in ");
        xh1.l(dd0.l0(..), CoroutineSingletons.d);
        new StringBuilder(..).append(xh1.l(..));
        new StringBuilder(..).toString();
        uy5.c.F(LogLevel.d, 0, StringBuilder.toString(..));
      L_e5:
        return b.b(..);
      L_f4:
        Object.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_123;
        new StringBuilder();
        xp5.x(new StringBuilder(..), a, " request to endpoint ", LogLevel.d, " failed with exception ");
        uy5.c.getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        uy5.c.F(LogLevel.i, uy5.c, StringBuilder.toString(..));
      L_123:
        uy5.c.getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_12d;
      L_12d:
        b.b(..).getClass();
        new StringBuilder("HTTP request to ");
        a.c();
        new StringBuilder(..).append(gi6.c(..));
        new StringBuilder(..).append(" (");
        g.h(new StringBuilder(..), a, ") failed with message: ", "");
        new IOException(g.h(..));
        throw new IOException(..);
      L_153:
        Object.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_178;
        new StringBuilder();
        db0.p(new StringBuilder(..), a, " request to endpoint ", new IOException(..), " was cancelled");
        uy5.c.F(LogLevel.i, 0, db0.p(..));
      L_178:
        throw g.h(..);
      L_179:
        Object.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_1a5;
        new StringBuilder();
        xp5.x(new StringBuilder(..), a, " request to endpoint ", db0.p(..), " timed out after ");
        sx2.l(c, db0.p(..), " ms", new StringBuilder(..));
        uy5.c.F(LogLevel.i, 0, sx2.l(..));
      L_1a5:
        throw uy5.c;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.network.AppClass_597 (orig: b)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.network.AppClass_597
package io.github.jan.supabase.network;

public abstract class AppClass_597 /* orig: b */ extends ma4 {
    public Function1 b;
    public Function2 c;
    public vy5 d;

    public static Object E(e p0, String p1, y p2, ContinuationImpl p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        v = v;
      L_13:
        new SupabaseApi$rawRequest$1(p0, p3);
      L_18:
        if (if-eqz(v)) goto L_37;
        if (if-eq(v, 1)) goto L_31;
        if (if-eq(v, 2)) goto L_2d;
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2d:
        b.b(e);
      L_31:
        b.b(e);
      L_37:
        b.b(e);
        d = d;
        v = 1;
        g.F(p1, p2, new SupabaseApi$rawRequest$1(..));
        if (if-ne(a.F(..), CoroutineSingletons.d)) goto L_4b;
      L_4b:
        a.F(..).e();
        a31.e(..).getClass();
        if (if-gt(200, d)) goto L_60;
        if (if-ge(d, 300)) goto L_60;
      L_60:
        if (if-eqz(c)) goto L_72;
        d = 0;
        v = 2;
        c.invoke(a.F(..), new SupabaseApi$rawRequest$1(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_6f;
      L_6e:
        return CoroutineSingletons.d;
      L_6f:
        throw Function2.invoke(..);
      L_72:
        return Function2.invoke(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.network.KtorSupabaseHttpClient$request$1
// ============================================================
package io.github.jan.supabase.network;

final class KtorSupabaseHttpClient$request$1 extends ContinuationImpl {
    public ci2 d;
    public String e;
    public Object i;
    public final a v;
    public int w;

    public KtorSupabaseHttpClient$request$1(a p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        a.F(0, 0, this);
        return a.F(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.network.SupabaseApi$rawRequest$1
// ============================================================
package io.github.jan.supabase.network;

final class SupabaseApi$rawRequest$1 extends ContinuationImpl {
    public e d;
    public Object e;
    public final e i;
    public int v;

    public SupabaseApi$rawRequest$1(e p0, ContinuationImpl p1) {
        i = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        e = p0;
        v = v;
        b.E(i, 0, 0, this);
        return b.E(..);
    }

}

