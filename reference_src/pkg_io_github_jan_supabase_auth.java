// Package bundle: io.github.jan.supabase.auth (34 classes)

// ============================================================
// CLASS: io.github.jan.supabase.auth.FlowType
// ============================================================
package io.github.jan.supabase.auth;

public final class FlowType extends Enum {
    public static final FlowType d;
    public static final FlowType e;
    public static final FlowType[] i;

    static <clinit>() {
        new Enum("IMPLICIT", 0);
        d = new Enum(..);
        new Enum("PKCE", 1);
        e = new Enum(..);
        i = Enum.<init>(..);
        a.a(Enum.<init>(..));
        return;
    }

    public static FlowType valueOf(String p0) {
        Enum.valueOf(FlowType.class, p0);
        return Enum.valueOf(..);
    }

    public static FlowType[] values() {
        FlowType.i.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SignOutScope
// ============================================================
package io.github.jan.supabase.auth;

public final class SignOutScope extends Enum {
    public static final SignOutScope[] d;

    static <clinit>() {
        new Enum("GLOBAL", 0);
        new Enum("LOCAL", 1);
        new Enum("OTHERS", 2);
        d = Enum.<init>(..);
        a.a(Enum.<init>(..));
        return;
    }

    public static SignOutScope valueOf(String p0) {
        Enum.valueOf(SignOutScope.class, p0);
        return Enum.valueOf(..);
    }

    public static SignOutScope[] values() {
        SignOutScope.d.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SupabaseInitializer
// ============================================================
package io.github.jan.supabase.auth;

public final class SupabaseInitializer {
    public SupabaseInitializer() {
        new Object();
        return;
    }

    public final List a() {
        return EmptyList.d;
    }

    public final Object b(Context p0) {
        p0.getClass();
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        return Context.getApplicationContext(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_024 (orig: a)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_024
package io.github.jan.supabase.auth;

public abstract class AppClass_024 /* orig: a */ {
    public static final Object a(vy5 p0, boolean p1, ContinuationImpl p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        e = e;
      L_13:
        new ContinuationImpl(p2);
      L_18:
        if (if-eqz(e)) goto L_32;
        if (if-ne(e, 1)) goto L_2c;
        b.b(d);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(d);
        if (if-eqz(0)) goto L_3d;
      L_3d:
      L_3e:
        Object.getClass();
      L_45:
        if (if-nez(0)) goto L_6d;
        c.a.getClass();
        a.get(b.b);
        if (if-nez(b.b)) goto L_5d;
      L_5d:
        if (if-eqz(0)) goto L_69;
        0.b();
        if (if-eqz(c.b(..))) goto L_69;
      L_69:
        if (if-nez(a)) goto L_6c;
        return 0;
      L_6c:
        return a;
      L_6d:
        return b.b;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_025 (orig: b)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_025
package io.github.jan.supabase.auth;

public final class AppClass_025 /* orig: b */ {
    public static final b a;
    public static final String b;
    public static final l81 c;

    static <clinit>() {
        new Object();
        a = new Object(..);
        b.j(Object.<init>(..));
        b.j(b.j(..));
        b = "auth";
        uy5.a(vy5.a, "Supabase-Auth");
        c = uy5.a(..);
        return;
    }

    public static d a(vy5 p0, pt p1) {
        p0.getClass();
        new Object();
        b = p0;
        c = p1;
        StateFlowKt.a(aj5.a);
        d = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        e = FlowKt.b(..);
        SharedFlowKt.b(1, 0, 0, 6);
        f = SharedFlowKt.b(..);
        FlowKt.a(SharedFlowKt.b(..));
        g = FlowKt.a(..);
        SupervisorKt.b();
        e.plus(SupervisorKt.b(..));
        CoroutineScopeKt.a(a.plus(..));
        h = CoroutineScopeKt.a(..);
        if (if-nez(b)) goto L_99;
        lf4.e(c);
        lf4.e(..).concat("-session");
        dz0.a();
        Object.getClass();
        new Object();
        a = String.concat(..);
        b = vj5.a;
        String.concat(..).equals("session");
        if (if-eqz(Object.equals(..))) goto L_6c;
      L_6c:
        dz0.a(..).f("session");
        dz0.a(..).f(String.concat(..));
        if (if-eqz(kc2.f(..))) goto L_7e;
        if (if-nez(kc2.f(..))) goto L_7e;
        dz0.a(..).g(String.concat(..), kc2.f(..));
        dz0.a(..).h("session");
      L_7e:
        tv0.a.getClass();
        new Object();
        a = dz0.a(..);
        b = tv0.a;
        VarHandle.storeStoreFence();
        c = new Object(..);
        VarHandle.storeStoreFence();
        ra0.p("Failed to create default settings for SettingsSessionManager. You might have to provide a custom settings instance or a custom session manager. Learn more at https://github.com/supabase-community/supabase-kt/wiki/Session-Saving");
        return 0;
      L_99:
        i = new Object(..);
        lf4.e(c);
        lf4.e(..).concat("-supabase_code_verifier");
        dz0.a();
        new l81(24);
        e = String.concat(..);
        String.concat(..).equals("supabase_code_verifier");
        if (if-eqz(Object.equals(..))) goto L_bd;
      L_bd:
        dz0.a(..).f("supabase_code_verifier");
        dz0.a(..).f(String.concat(..));
        if (if-eqz(kc2.f(..))) goto L_cf;
        if (if-nez(kc2.f(..))) goto L_cf;
        dz0.a(..).g(String.concat(..), kc2.f(..));
        dz0.a(..).h("supabase_code_verifier");
      L_cf:
        tv0.a.getClass();
        new Object();
        a = dz0.a(..);
        b = tv0.a;
        VarHandle.storeStoreFence();
        i = new Object(..);
        VarHandle.storeStoreFence();
        j = new l81(..);
        new FunctionReference(1, new Object(..), vk3.class, "resolveUrl", "resolveUrl(Ljava/lang/String;)Ljava/lang/String;", 0);
        new FunctionReference(2, new Object(..), vk3.class, "parseErrorResponse", "parseErrorResponse(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        new Object();
        b = new FunctionReference(..);
        c = new FunctionReference(..);
        d = p0;
        VarHandle.storeStoreFence();
        k = new Object(..);
        new yl3(3);
        e = new Object(..);
        VarHandle.storeStoreFence();
        l = new yl3(..);
        n = b;
        VarHandle.storeStoreFence();
        return new Object(..);
        ra0.p(new Object(..));
        return "parseErrorResponse";
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_026 (orig: c)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_026
package io.github.jan.supabase.auth;

public abstract class AppClass_026 /* orig: c */ {
    public static final b a;

    static <clinit>() {
        a = b.a;
        return;
    }

    public static Object a(c p0, xk6 p1, boolean p2, yi5 p3, ContinuationImpl p4, int p5) {
        if (if-eqz(v0)) goto L_5;
      L_5:
        if (if-eqz(p5)) goto L_b;
      L_b:
        p0.g(p1, 1, wi5.a, p4);
        return d.g(..);
    }

    public static Object c(c p0, String p1, String p2, boolean p3, ContinuationImpl p4) {
        if (if-eqz(v1)) goto L_18;
        if (if-eqz(v4)) goto L_18;
        N = N;
      L_16:
      L_18:
        new Auth$importAuthToken$1(p0, p4);
      L_20:
        if (if-eqz(N)) goto L_56;
        if (if-eq(N, 1)) goto L_3a;
        if (if-ne(N, 2)) goto L_34;
        b.b(L);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_56:
        b.b(B);
      L_65:
        gp2.a.b();
        dd0.l0(0L, 0, DurationUnit.v);
        ak0.b(..).c(dd0.l0(..), v13);
        new xk6(p1, p2, "", "", 0L, v13, "", 0, "", Instant.c(..));
        d = 0;
        e = 0;
        i = 0;
        v = 0;
        w = 0;
        A = 0;
        B = p3;
        N = 2;
        c.a(d, new xk6, p3, 0, p4, 4);
        if (if-ne(c.a(..), CoroutineSingletons.d)) goto L_9e;
        return CoroutineSingletons.d;
      L_9e:
        return Unit.a;
    }

    public xk6 b() {
        e.getValue();
        if (if-eqz(v0)) goto L_13;
        return a;
      L_13:
        return 0;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_027 (orig: d)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_027
package io.github.jan.supabase.auth;

public final class AppClass_027 /* orig: d */ {
    public static final int o;
    public vy5 b;
    public pt c;
    public MutableStateFlow d;
    public StateFlow e;
    public SharedFlowImpl f;
    public SharedFlow g;
    public ContextScope h;
    public si5 i;
    public l81 j;
    public e k;
    public yl3 l;
    public Job m;
    public a82 n;

    public static final Object d(d p0, xk6 p1, boolean p2, ContinuationImpl p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        w = w;
      L_13:
        new AuthImpl$handleExpiredSession$1(p0, p3);
      L_18:
        if (if-eqz(w)) goto L_39;
        if (if-eq(w, 1)) goto L_31;
        if (if-ne(w, 2)) goto L_2b;
        b.b(i);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(i);
      L_39:
        b.b(i);
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_54;
        b.c.F(LogLevel.d, 0, "Session expired. Refreshing session...");
      L_54:
        d = d;
        e = e;
        w = 1;
        d.l(b, new AuthImpl$handleExpiredSession$1(..));
        if (if-ne(d.l(..), CoroutineSingletons.d)) goto L_63;
      L_63:
        new ui5(d);
        d = 0;
        e = e;
        w = 2;
        d.g(d.l(..), e, new ui5(..), new AuthImpl$handleExpiredSession$1(..));
        if (if-ne(d.g(..), CoroutineSingletons.d)) goto L_77;
      L_76:
        return CoroutineSingletons.d;
      L_77:
        return Unit.a;
    }

    public static final Object e(d p0, Function1 p1, Function1 p2, Function2 p3, ContinuationImpl p4) {
        if (if-eqz(v2)) goto L_17;
        if (if-eqz(v5)) goto L_17;
        w = w;
      L_17:
        new AuthImpl$tryImportingSession$1(p0, p4);
      L_1c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
        b.b(i);
        b.b(i);
        b.b(i);
        b.b(i);
        b.b(i);
        b.b(i);
        b.b(i);
        d = d;
        e = e;
        w = 1;
        e.invoke(new AuthImpl$tryImportingSession$1(..));
        if (if-ne(AuthImpl$recreateSessionJob$1$1.invoke(..), CoroutineSingletons.d)) goto L_17b;
      L_74:
        nv0.getContext();
        JobKt.d(nv0.getContext(..));
        c.a.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_a6;
        new StringBuilder("Couldn't reach Supabase. Either the address doesn't exist or the network might not be on. Retrying in ");
        xh1.l(a, v1);
        new StringBuilder(..).append(xh1.l(..));
        new StringBuilder(..).append("...");
        new StringBuilder(..).toString();
        b.c.F(LogLevel.i, AuthImpl$recreateSessionJob$1$1.invoke(..), StringBuilder.toString(..));
      L_a6:
        new Object();
        a = AuthImpl$recreateSessionJob$1$1.invoke(..);
        VarHandle.storeStoreFence();
        d = d;
        e = 0;
        w = 6;
        e.invoke(new Object(..), new AuthImpl$tryImportingSession$1(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_bf;
      L_bf:
      L_c0:
        d = d;
        e = 0;
        w = 7;
        DelayKt.c(a, v1, new AuthImpl$tryImportingSession$1(..));
        if (if-ne(DelayKt.c(..), CoroutineSingletons.d)) goto L_cf;
      L_cf:
        d = 0;
        e = 0;
        w = 8;
        d.invoke(new AuthImpl$tryImportingSession$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_17b;
      L_df:
        if (if-gt(500, d)) goto L_151;
        if (if-ge(d, 600)) goto L_151;
        "...".getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_11c;
        new StringBuilder("Couldn't refresh session due to an internal server error. Retrying in ");
        xh1.l(a, v1);
        new StringBuilder(..).append(xh1.l(..));
        new StringBuilder(..).append(" (Status code ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(")...");
        new StringBuilder(..).toString();
        b.c.F(LogLevel.i, 8, StringBuilder.toString(..));
      L_11c:
        new Object();
        a = 8;
        VarHandle.storeStoreFence();
        d = d;
        e = 0;
        w = 2;
        e.invoke(new Object(..), new AuthImpl$tryImportingSession$1(..));
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_134;
      L_134:
      L_135:
        d = d;
        e = 0;
        w = 3;
        DelayKt.c(a, v1, new AuthImpl$tryImportingSession$1(..));
        if (if-ne(DelayKt.c(..), CoroutineSingletons.d)) goto L_143;
      L_143:
        d = 0;
        e = 0;
        w = 4;
        d.invoke(new AuthImpl$tryImportingSession$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_17b;
      L_151:
        new StringBuilder(..).getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_16d;
        sx2.i(StringBuilder.toString(..), "Couldn't refresh session. The refresh token may have been revoked. Clearing session (Status code ", ")... ");
        b.c.F(LogLevel.i, 4, sx2.i(..));
      L_16d:
        d = 0;
        e = 0;
        w = 5;
        Function1.invoke(..).f(new AuthImpl$tryImportingSession$1(..));
        if (if-ne(d.f(..), CoroutineSingletons.d)) goto L_17b;
      L_17b:
      L_17d:
        return Unit.a;
    }

    public final Object f(ContinuationImpl p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        i = i;
      L_13:
        new AuthImpl$clearSession$1(this, p0);
      L_18:
        if (if-eqz(i)) goto L_35;
        if (if-eq(i, 1)) goto L_31;
        if (if-ne(i, 2)) goto L_2a;
        b.b(d);
      L_2a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(d);
      L_35:
        b.b(d);
        i = 1;
        i.c(e, new AuthImpl$clearSession$1(..));
        if (if-ne(a.c(..), CoroutineSingletons.d)) goto L_4b;
      L_4b:
      L_4d:
        if (if-ne(Unit.a, CoroutineSingletons.d)) goto L_50;
      L_50:
        i = 2;
        i.deleteSession(new AuthImpl$clearSession$1(..));
        if (if-ne(si5.deleteSession(..), CoroutineSingletons.d)) goto L_5b;
      L_5a:
        return CoroutineSingletons.d;
      L_5b:
        new bj5(1);
        0.m(new bj5(..));
        0.n();
        return Unit.a;
    }

    public final Object g(xk6 p0, boolean p1, yi5 p2, ContinuationImpl p3) {
        if (if-eqz(v7)) goto L_21;
        if (if-eqz(v10)) goto L_21;
        w = w;
      L_21:
        new AuthImpl$importSession$1(this, p3);
      L_26:
        if (if-eqz(w)) goto L_50;
        if (if-eq(w, 1)) goto L_48;
        if (if-ne(w, 2)) goto L_42;
        b.b(i);
      L_42:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_48:
        b.b(i);
      L_50:
        b.b(i);
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("Importing session ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(" from ");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append(", auto refresh is set to ");
        sx2.s(new StringBuilder(..), e, 46);
        b.c.F(LogLevel.d, 0, sx2.s(..));
      L_84:
        if (if-nez(e)) goto L_e0;
        StringsKt.N(b);
        if (if-nez(StringsKt.N(..))) goto L_bd;
        if (if-eqz(StringsKt.N(..))) goto L_bd;
        d = d;
        e = e;
        w = d;
        i.saveSession(d, new AuthImpl$importSession$1(..));
        if (if-ne(si5.saveSession(..), CoroutineSingletons.d)) goto L_a4;
      L_a4:
      L_a6:
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_bf;
        b.c.F(LogLevel.d, 0, "Session saved to storage (no auto refresh)");
      L_bd:
      L_bf:
        new zi5(b.c, LogLevel.d);
        d.m(new zi5(..));
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_dd;
        b.c.F(LogLevel.d, 0, "Session imported successfully.");
      L_dd:
        return Unit.a;
      L_e0:
        dd0.l0(e, xh1.e, DurationUnit.v);
        xh1.j(dd0.l0(..), xh1.e, 0.19999999999999996, new StringBuilder(..));
        i.getClass();
        xh1.m(xh1.j(..), xh1.e);
        i.c(xh1.m(..), xh1.e);
        gp2.a.b();
        Instant.c(..).b(ak0.b(..));
        if (if-gtz(Instant.b(..))) goto L_136;
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_11d;
        e.F(LogLevel.d, 0, "Session is under the threshold date. Refreshing session...");
      L_11d:
      L_11e:
        if (if-eqz(m)) goto L_127;
        m.e(0);
      L_127:
        new AuthImpl$recreateSessionJob$1(0, "Session imported successfully.", new zi5(..), LogLevel.d, 0);
        BuildersKt.d(h, 0, 0, new AuthImpl$recreateSessionJob$1(..), 3);
        m = BuildersKt.d(..);
      L_136:
        d = new zi5(..);
        e = LogLevel.d;
        w = 2;
        0.saveSession(new zi5(..), 0);
        if (if-ne(si5.saveSession(..), CoroutineSingletons.d)) goto L_144;
      L_143:
        return CoroutineSingletons.d;
      L_144:
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_15b;
        b.c.F(LogLevel.d, 0, "Session saved to storage (auto refresh enabled)");
      L_15b:
        new zi5(new zi5(..), LogLevel.d);
        "Session imported successfully.".m(new zi5(..));
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_177;
        b.c.F(LogLevel.d, 0, "Session imported successfully. Starting auto refresh...");
      L_177:
      L_178:
        if (if-eqz(m)) goto L_181;
        m.e(0);
      L_181:
        new AuthImpl$recreateSessionJob$1(1, "Session imported successfully.", new zi5(..), LogLevel.d, 0);
        BuildersKt.d(h, 0, 0, new AuthImpl$recreateSessionJob$1(..), 3);
        m = BuildersKt.d(..);
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_19e;
        b.c.F(LogLevel.d, 0, "Auto refresh started.");
      L_19e:
        return Unit.a;
    }

    public final void h() {
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_1d;
        b.c.F(LogLevel.d, 0, "Initializing Auth plugin...");
      L_1d:
        new AuthImpl$init$2(this, 0);
        BuildersKt.d(h, 0, 0, new AuthImpl$init$2(..), 3);
        if (if-nez(d)) goto L_2b;
      L_2b:
        new SetupPlatformKt$addLifecycleCallbacks$1(A, this, h, 0);
        BuildersKt.d(h, MainDispatcherLoader.a, 0, new SetupPlatformKt$addLifecycleCallbacks$1(..), 2);
      L_3c:
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_4b;
        b.c.F(LogLevel.d, 0, "Initialized Auth plugin");
      L_4b:
        return;
    }

    public final boolean i() {
        if (if-eqz(m)) goto L_d;
        m.isActive();
        if (if-ne(Job.isActive(..), 1)) goto L_d;
        return 1;
      L_d:
        return 0;
    }

    public final Object j(boolean p0, ContinuationImpl p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        w = w;
      L_13:
        new AuthImpl$loadFromStorage$1(this, p1);
      L_18:
        if (if-eqz(w)) goto L_39;
        if (if-eq(w, 1)) goto L_33;
        if (if-ne(w, 2)) goto L_2c;
        b.b(i);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_33:
        b.b(i);
      L_39:
        b.b(i);
        d = d;
        w = 1;
        i.loadSession(new AuthImpl$loadFromStorage$1(..));
        if (if-ne(si5.loadSession(..), CoroutineSingletons.d)) goto L_49;
      L_49:
        if (if-eqz(si5.loadSession(..))) goto L_5e;
        e = si5.loadSession(..);
        d = d;
        w = 2;
        0.g(si5.loadSession(..), d, vi5.a, new AuthImpl$loadFromStorage$1(..));
        if (if-ne(d.g(..), CoroutineSingletons.d)) goto L_5c;
      L_5b:
        return CoroutineSingletons.d;
      L_5c:
      L_5d:
      L_5e:
        if (if-eqz(si5.loadSession(..))) goto L_61;
      L_61:
      L_62:
        Boolean.valueOf(0);
        return Boolean.valueOf(..);
    }

    public final Serializable k(a31 p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        v = v;
      L_13:
        new AuthImpl$parseErrorResponse$1(this, p1);
      L_18:
        if (if-eqz(v)) goto L_30;
        if (if-ne(v, 1)) goto L_2a;
        b.b(e);
      L_2a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_30:
        b.b(e);
        d = d;
        v = 1;
        a.a(d, Charsets.UTF_8, new AuthImpl$parseErrorResponse$1(..));
        if (if-ne(a.a(..), CoroutineSingletons.d)) goto L_40;
        return CoroutineSingletons.d;
      L_40:
        rl6.a.getClass();
        q82.Companion.serializer();
        rl6.a.b(a.a(..), m82.serializer(..));
        Object.getClass();
        LogLevel.e.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_87;
        g.l("Could not decode ", xu2.b(..), " as ");
        f35.a.getOrCreateKotlinClass(q82.class);
        g.l(..).append(g35.getOrCreateKotlinClass(..));
        g.l(..).append(46);
        g.l(..).toString();
        uy5.c.F(LogLevel.e, rl6.a, StringBuilder.toString(..));
      L_87:
      L_88:
        if (if-nez(0)) goto L_95;
        new q82("Unknown error", "", 0);
      L_95:
        Intrinsics.c(a, "weak_password");
        if (if-eqz(Intrinsics.c(..))) goto L_ba;
        if (if-eqz(c)) goto L_ab;
        if (if-nez(a)) goto L_ad;
      L_ab:
      L_ad:
        b.getClass();
        d.getClass();
        EmptyList.d.getClass();
        new AuthRestException("weak_password", b, d);
      L_ba:
        Intrinsics.c(a, "session_not_found");
        if (if-eqz(Intrinsics.c(..))) goto L_d8;
        new AuthImpl$checkErrorCodes$1(new AuthRestException(..), 0);
        BuildersKt.d(h, 0, 0, new AuthImpl$checkErrorCodes$1(..), 3);
        d.getClass();
        new AuthRestException("session_not_found", "Session not found. This can happen if the user was logged out or deleted.", d);
      L_d8:
        if (if-eqz(a)) goto L_e0;
        new AuthRestException(a, b, d);
      L_e0:
      L_e1:
        if (if-eqz(0)) goto L_e4;
        return 0;
      L_e4:
        d.e();
        Intrinsics.c(a31.e(..), pi2.O);
        if (if-eqz(Intrinsics.c(..))) goto L_fa;
        if (if-nez(a)) goto L_f6;
      L_f6:
        new RestException("Unauthorized", b, d);
      L_fa:
        Intrinsics.c(new RestException(..), pi2.N);
        if (if-eqz(Intrinsics.c(..))) goto L_10c;
        if (if-nez("Unauthorized")) goto L_108;
      L_108:
        new RestException("Bad Request", b, d);
      L_10c:
        Intrinsics.c(new RestException(..), pi2.P);
        if (if-eqz(Intrinsics.c(..))) goto L_11e;
        if (if-nez("Bad Request")) goto L_11a;
      L_11a:
        new RestException("Unprocessable Entity", b, d);
      L_11e:
        if (if-nez("Unprocessable Entity")) goto L_124;
      L_124:
        new RestException("Unknown Error", 0, d);
      L_127:
        return new RestException(..);
    }

    public final Object l(String p0, ContinuationImpl p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        v = v;
      L_13:
        new AuthImpl$refreshSession$1(this, p1);
      L_18:
        if (if-eqz(v)) goto L_3c;
        if (if-eq(v, 1)) goto L_34;
        if (if-ne(v, 2)) goto L_2e;
        b.b(e);
      L_2e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_34:
        b.b(e);
      L_3c:
        b.b(e);
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_57;
        b.c.F(LogLevel.d, 0, "Refreshing session");
      L_57:
        new LinkedHashMap();
        vv2.c(p0);
        Object.getClass();
        new LinkedHashMap(..).put("refresh_token", vv2.c(..));
        new Object();
        d = new LinkedHashMap(..);
        new n(4);
        e = lu0.a;
        i = new Object(..);
        VarHandle.storeStoreFence();
        d = 0;
        v = 1;
        b.invoke("token?grant_type=refresh_token");
        k.F(AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$2.invoke(..), new n(..), new AuthImpl$refreshSession$1(..));
        if (if-ne(e.F(..), CoroutineSingletons.d)) goto L_9a;
      L_9a:
        d = "Auth#refreshSession";
        v = 2;
        a.a(e.F(..), Charsets.UTF_8, new AuthImpl$refreshSession$1(..));
        if (if-ne(a.a(..), CoroutineSingletons.d)) goto L_ab;
      L_aa:
        return CoroutineSingletons.d;
      L_ab:
        if (if-eqz("Auth#refreshSession")) goto L_b8;
        " in ".concat("Auth#refreshSession");
      L_b8:
      L_b9:
        rl6.a.getClass();
        xk6.Companion.serializer();
        rl6.a.b(a.a(..), wk6.serializer(..));
        return xu2.b(..);
        g.l("Couldn't decode payload", xu2.b(..), " as ");
        f35.a.getOrCreateKotlinClass(xk6.class);
        g35.getOrCreateKotlinClass(..).getSimpleName();
        g.l(..).append(nz2.getSimpleName(..));
        g.l(..).append(". Input: ");
        d.r(a.a(..), "\n", "");
        g.l(..).append(d.r(..));
        g.l(..).toString();
        new Exception(StringBuilder.toString(..));
        throw new Exception(..);
    }

    public final void m(dj5 p0) {
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_25;
        new StringBuilder("Setting session status to ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        b.c.F(LogLevel.d, 0, StringBuilder.toString(..));
      L_25:
        d.setValue(p0);
        return;
    }

    public final void n() {
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_19;
        b.c.F(LogLevel.d, 0, "Stopping auto refresh for current session");
      L_19:
        if (if-eqz(m)) goto L_22;
        m.e(0);
      L_22:
        m = 0;
        return;
    }

    public final Object o(boolean p0, jy1 p1, ContinuationImpl p2) {
        if (if-eqz(v4)) goto L_1b;
        if (if-eqz(v7)) goto L_1b;
        A = A;
      L_1b:
        new AuthImpl$updateUser$1(this, p2);
      L_20:
        if (if-eqz(A)) goto L_62;
        if (if-eq(A, 1)) goto L_4e;
        if (if-eq(A, 2)) goto L_43;
        if (if-ne(A, 3)) goto L_3d;
        b.b(v);
      L_3d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_43:
        b.b(v);
      L_4e:
        b.b(v);
      L_62:
        b.b(d);
        n.getClass();
        new Object();
        a = 0;
        b = 0;
        c = 0;
        d = 0;
        e = 0;
        f = n;
        p1.invoke(new Object(..));
        if (if-eq(c, FlowType.e)) goto L_88;
      L_88:
        cy6.a.nextBytes(64);
        zy.e.getClass();
        zy.a(zy.g, 64);
        new AuthImpl$preparePKCEIfEnabled$1("call to 'resume' before 'invoke' with coroutine", zy.a(..), 0);
        BuildersKt.d(h, 0, 0, new AuthImpl$preparePKCEIfEnabled$1(..), 3);
        zy.a(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        w86.w(String.getBytes(..));
        w86.w(..).d("SHA-256");
        ByteString.d(..).s();
        zy.a(zy.g, ByteString.s(..));
        d.r(zy.a(..), "=", "");
      L_c9:
        new LinkedHashMap();
        rl6.a.getClass();
        al6.Companion.serializer();
        rl6.a.c(zk6.serializer(..), new Object(..));
        vv2.h(xu2.c(..));
        d.keySet();
        Map.keySet(..).iterator();
      L_ed:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_10c;
        Set.iterator(..).next();
        c.get(Iterator.next(..));
        c.get(..).getClass();
        Iterator.next(..).getClass();
        new LinkedHashMap(..).put(Iterator.next(..), c.get(..));
      L_10c:
        if (if-eqz(d.r(..))) goto L_12e;
        vv2.c(d.r(..));
        Object.getClass();
        new LinkedHashMap(..).put("code_challenge", vv2.c(..));
        vv2.c("s256");
        Object.getClass();
        new LinkedHashMap(..).put("code_challenge_method", vv2.c(..));
      L_12e:
        new c(new LinkedHashMap(..));
        new c(..).toString();
        new n(5);
        e = lu0.a;
        i = c.toString(..);
        VarHandle.storeStoreFence();
        e = 0;
        i = 0;
        d = p0;
        A = 1;
        b.invoke("user");
        k.F(AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$2.invoke(..), new n(..), new AuthImpl$updateUser$1(..));
        if (if-ne(e.F(..), CoroutineSingletons.d)) goto L_166;
      L_166:
        e = 0;
        i = 0;
        d = p0;
        A = 2;
        a.a(e.F(..), Charsets.UTF_8, new AuthImpl$updateUser$1(..));
        if (if-ne(a.a(..), CoroutineSingletons.d)) goto L_179;
      L_179:
      L_17e:
        rl6.a.getClass();
        pk6.Companion.serializer();
        rl6.a.b(a.a(..), mk6.serializer(..));
        if (if-eqz(p0)) goto L_1ff;
        i.getValue();
        if (if-eqz(StateFlow.getValue(..))) goto L_1ff;
        i.getValue();
        StateFlow.getValue(..).getClass();
        a.getClass();
        b.getClass();
        f.getClass();
        h.getClass();
        i.getClass();
        new xk6(a, b, c, d, e, v15, f, xu2.b(..), h, i);
        e = xu2.b(..);
        i = new xk6(..);
        d = p0;
        A = 3;
        i.saveSession(new xk6(..), new AuthImpl$updateUser$1(..));
        if (if-ne(si5.saveSession(..), CoroutineSingletons.d)) goto L_1e7;
      L_1e6:
        return CoroutineSingletons.d;
      L_1e7:
      L_1e9:
        new xk6(..).getClass();
        new Object();
        a = new xk6(..);
        VarHandle.storeStoreFence();
        new zi5(new xk6(..), new Object(..));
        d.m(new zi5(..));
        return xu2.b(..);
      L_1ff:
        return xu2.b(..);
        f35.a.getOrCreateKotlinClass(pk6.class);
        g35.getOrCreateKotlinClass(..).getSimpleName();
        d.r(xu2.b(..), "\n", "");
        new StringBuilder("Couldn't decode payload as ");
        new StringBuilder(..).append(nz2.getSimpleName(..));
        new StringBuilder(..).append(". Input: ");
        new StringBuilder(..).append(d.r(..));
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        throw new Exception(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_028 (orig: e)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_028
package io.github.jan.supabase.auth;

public final class AppClass_028 /* orig: e */ extends b {
    public final Object F(String p0, Function1 p1, ContinuationImpl p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        w = w;
      L_13:
        new AuthenticatedSupabaseApi$rawRequest$1(this, p2);
      L_18:
        if (if-eqz(w)) goto L_39;
        if (if-eq(w, 1)) goto L_31;
        if (if-ne(w, 2)) goto L_2b;
        b.b(i);
        return i;
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_31:
        b.b(i);
      L_39:
        b.b(i);
        d = d;
        e = e;
        w = 1;
        a.a(d, 1, new AuthenticatedSupabaseApi$rawRequest$1(..));
        if (if-ne(a.a(..), CoroutineSingletons.d)) goto L_4b;
      L_4b:
        if (if-eqz(a.a(..))) goto L_6a;
        new y(7);
        e = a.a(..);
        i = e;
        VarHandle.storeStoreFence();
        d = 0;
        e = 0;
        w = 2;
        b.E("call to 'resume' before 'invoke' with coroutine", d, new y(..), new AuthenticatedSupabaseApi$rawRequest$1(..));
        if (if-ne(b.E(..), CoroutineSingletons.d)) goto L_69;
      L_68:
        return CoroutineSingletons.d;
      L_69:
        return b.E(..);
      L_6a:
        ra0.p("No access token available");
        return 0;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_029 (orig: f)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_029
package io.github.jan.supabase.auth;

public final class AppClass_029 /* orig: f */ {
    public String a;
    public xu2 b;
    public a c;

    public final Object deleteSession(nv0 p0) {
        c.c(a, p0);
        if (if-ne(a.c(..), CoroutineSingletons.d)) goto L_d;
        return a.c(..);
      L_d:
        return Unit.a;
    }

    public final Object loadSession(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        i = i;
      L_13:
        new SettingsSessionManager$loadSession$1(this, p0);
      L_1a:
        if (if-eqz(i)) goto L_30;
        if (if-ne(i, 1)) goto L_2a;
        b.b(d);
      L_2a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_30:
        b.b(d);
        i = 1;
        c.a(a, new SettingsSessionManager$loadSession$1(..));
        if (if-ne(a.a(..), CoroutineSingletons.d)) goto L_40;
        return CoroutineSingletons.d;
      L_40:
        if (if-nez(a.a(..))) goto L_45;
      L_45:
        b.getClass();
        xk6.Companion.serializer();
        np3.H(wk6.serializer(..));
        b.b(a.a(..), np3.H(..));
        return xu2.b(..);
        nv0.getContext();
        JobKt.d(nv0.getContext(..));
        c.a.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_7d;
        b.c.F(LogLevel.i, xu2.b(..), "Failed to load session");
      L_7d:
        return 0;
    }

    public final Object saveSession(xk6 p0, nv0 p1) {
        b.getClass();
        xk6.Companion.serializer();
        b.d(wk6.serializer(..), p0);
        c.b(a, xu2.d(..), p1);
        if (if-ne(a.b(..), CoroutineSingletons.d)) goto L_20;
        return a.b(..);
      L_20:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AppClass_030 (orig: g)
// ============================================================
// Original DEX symbol: io.github.jan.supabase.auth.AppClass_030
package io.github.jan.supabase.auth;

public final class AppClass_030 /* orig: g */ {
    public d d;
    public CoroutineScope e;

    public final void onStart(ec3 p0) {
        p0.getClass();
        d.i();
        if (if-nez(d.i(..))) goto L_2f;
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_24;
        b.c.F(LogLevel.d, 0, "Trying to re-load session from storage...");
      L_24:
        new SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2(d, 0);
        BuildersKt.d(e, 0, 0, new SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2(..), 3);
      L_2f:
        return;
    }

    public final void onStop(ec3 p0) {
        p0.getClass();
        d.i();
        if (if-eqz(d.i(..))) goto L_2f;
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_24;
        b.c.F(LogLevel.d, 0, "Cancelling auto refresh because app is switching to the background");
      L_24:
        new SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2(d, 0);
        BuildersKt.d(e, 0, 0, new SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2(..), 3);
      L_2f:
        return;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AccessTokenKt$resolveAccessToken$1
// ============================================================
package io.github.jan.supabase.auth;

final class AccessTokenKt$resolveAccessToken$1 extends ContinuationImpl {
    public Object d;
    public int e;

    public final Object invokeSuspend(Object p0) {
        d = p0;
        e = e;
        a.a(0, 0, this);
        return a.a(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.Auth$importAuthToken$1
// ============================================================
package io.github.jan.supabase.auth;

final class Auth$importAuthToken$1 extends ContinuationImpl {
    public String A;
    public boolean B;
    public Object L;
    public final c M;
    public int N;
    public c d;
    public String e;
    public String i;
    public String v;
    public String w;

    public Auth$importAuthToken$1(c p0, ContinuationImpl p1) {
        M = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        L = p0;
        N = N;
        c.c(M, 0, 0, 0, this);
        return c.c(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$checkErrorCodes$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$checkErrorCodes$1 extends SuspendLambda {
    public int d;
    public final d e;

    public AuthImpl$checkErrorCodes$1(d p0, nv0 p1) {
        e = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AuthImpl$checkErrorCodes$1(e, p1);
        return new AuthImpl$checkErrorCodes$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        AuthImpl$checkErrorCodes$1.create(p0, p1);
        AuthImpl$checkErrorCodes$1.invokeSuspend(Unit.a);
        return AuthImpl$checkErrorCodes$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        c.a.getClass();
        LogLevel.i.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_2f;
        b.c.F(LogLevel.i, 0, "Received session not found api error. Clearing session...");
      L_2f:
        d = 1;
        e.f("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(d.f(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$clearSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$clearSession$1 extends ContinuationImpl {
    public Object d;
    public final d e;
    public int i;

    public AuthImpl$clearSession$1(d p0, ContinuationImpl p1) {
        e = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        d = p0;
        i = i;
        e.f(this);
        return d.f(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$handleExpiredSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$handleExpiredSession$1 extends ContinuationImpl {
    public xk6 d;
    public boolean e;
    public Object i;
    public final d v;
    public int w;

    public AuthImpl$handleExpiredSession$1(d p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        d.d(v, 0, 0, this);
        return d.d(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$importSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$importSession$1 extends ContinuationImpl {
    public xk6 d;
    public yi5 e;
    public Object i;
    public final d v;
    public int w;

    public AuthImpl$importSession$1(d p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        d.g(0, 0, 0, this);
        return d.g(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$init$2
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$init$2 extends SuspendLambda {
    public int d;
    public final d e;

    public AuthImpl$init$2(d p0, nv0 p1) {
        e = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AuthImpl$init$2(e, p1);
        return new AuthImpl$init$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        AuthImpl$init$2.create(p0, p1);
        AuthImpl$init$2.create(..).invokeSuspend(Unit.a);
        return AuthImpl$init$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_16;
        if (if-ne(d, 1)) goto L_10;
        b.b(p0);
      L_10:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_16:
        b.b(p0);
        c.a.getClass();
        LogLevel.e.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_31;
        b.c.F(LogLevel.e, 0, "Loading session from storage...");
      L_31:
        d = 1;
        e.j(1, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(d.j(..), CoroutineSingletons.d)) goto L_3a;
        return CoroutineSingletons.d;
      L_3a:
        d.j(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_5b;
        c.a.getClass();
        LogLevel.e.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_7c;
        b.c.F(LogLevel.e, 0, "Successfully loaded session from storage!");
      L_5b:
        c.a.getClass();
        LogLevel.e.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_73;
        b.c.F(LogLevel.e, 0, "No session found in storage.");
      L_73:
        new bj5(0);
        e.m(new bj5(..));
      L_7c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$loadFromStorage$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$loadFromStorage$1 extends ContinuationImpl {
    public boolean d;
    public xk6 e;
    public Object i;
    public final d v;
    public int w;

    public AuthImpl$loadFromStorage$1(d p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        d.j(0, this);
        return d.j(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$parseErrorResponse$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$parseErrorResponse$1 extends ContinuationImpl {
    public a31 d;
    public Object e;
    public final d i;
    public int v;

    public AuthImpl$parseErrorResponse$1(d p0, nv0 p1) {
        i = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        e = p0;
        v = v;
        i.k(0, this);
        return d.k(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$preparePKCEIfEnabled$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$preparePKCEIfEnabled$1 extends SuspendLambda {
    public int d;
    public final d e;
    public final String i;

    public AuthImpl$preparePKCEIfEnabled$1(d p0, String p1, nv0 p2) {
        e = p0;
        i = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AuthImpl$preparePKCEIfEnabled$1(e, i, p1);
        return new AuthImpl$preparePKCEIfEnabled$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        AuthImpl$preparePKCEIfEnabled$1.create(p0, p1);
        AuthImpl$preparePKCEIfEnabled$1.invokeSuspend(Unit.a);
        return AuthImpl$preparePKCEIfEnabled$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        np3.E(b);
        d = 1;
        i.b(e, i, 0);
        if (if-ne(a.b(..), CoroutineSingletons.d)) goto L_36;
      L_36:
      L_38:
        if (if-ne(Unit.a, CoroutineSingletons.d)) goto L_3b;
        return CoroutineSingletons.d;
      L_3b:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$recreateSessionJob$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$recreateSessionJob$1 extends SuspendLambda {
    public int d;
    public final boolean e;
    public final d i;
    public final xk6 v;
    public final yi5 w;

    public AuthImpl$recreateSessionJob$1(boolean p0, d p1, xk6 p2, yi5 p3, nv0 p4) {
        e = p0;
        i = p1;
        v = p2;
        w = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AuthImpl$recreateSessionJob$1(e, i, v, w, p1);
        return new AuthImpl$recreateSessionJob$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        AuthImpl$recreateSessionJob$1.create(p0, p1);
        AuthImpl$recreateSessionJob$1.invokeSuspend(Unit.a);
        return AuthImpl$recreateSessionJob$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_1f;
        if (if-eq(d, 1)) goto L_1a;
        if (if-ne(d, 2)) goto L_14;
        b.b(p0);
      L_14:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_1a:
        b.b(p0);
      L_1f:
        b.b(p0);
        if (if-eqz(e)) goto L_af;
        d = 1;
        dd0.l0(e, v7, DurationUnit.v);
        i.getClass();
        xh1.m(dd0.l0(..), v9);
        i.c(xh1.m(..), v9);
        dd0.l0(e, v7, DurationUnit.v);
        xh1.j(dd0.l0(..), v7, 0.8, v9);
        Instant.c(..).c(xh1.j(..), v7);
        gp2.a.b();
        Instant.c(..).getClass();
        ak0.b(..).getClass();
        dd0.l0(d, v7, DurationUnit.v);
        dd0.k0(e, DurationUnit.e);
        xh1.h(dd0.l0(..), v7, dd0.k0(..), v9);
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_a3;
        new StringBuilder("Refreshing session in ");
        xh1.l(xh1.h(..), v7);
        new StringBuilder(..).append(xh1.l(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        b.c.F(LogLevel.d, 0, StringBuilder.toString(..));
      L_a3:
        DelayKt.c(xh1.h(..), v7, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DelayKt.c(..), CoroutineSingletons.d)) goto L_aa;
      L_aa:
      L_ac:
        if (if-ne(Unit.a, CoroutineSingletons.d)) goto L_af;
      L_af:
        new AuthImpl$recreateSessionJob$1$1(i, v, 0);
        new AuthImpl$recreateSessionJob$1$2(i, v, w, 0);
        new AuthImpl$recreateSessionJob$1$3(i, v, 0);
        d = 2;
        d.e(i, new AuthImpl$recreateSessionJob$1$1(..), new AuthImpl$recreateSessionJob$1$2(..), new AuthImpl$recreateSessionJob$1$3(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(d.e(..), CoroutineSingletons.d)) goto L_cb;
      L_ca:
        return CoroutineSingletons.d;
      L_cb:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$recreateSessionJob$1$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$recreateSessionJob$1$1 extends SuspendLambda {
    public int d;
    public final d e;
    public final xk6 i;

    public AuthImpl$recreateSessionJob$1$1(d p0, xk6 p1, nv0 p2) {
        e = p0;
        i = p1;
        new SuspendLambda(1, p2);
        return;
    }

    public final nv0 create(nv0 p0) {
        new AuthImpl$recreateSessionJob$1$1(e, i, p0);
        return new AuthImpl$recreateSessionJob$1$1(..);
    }

    public final Object invoke(Object p0) {
        AuthImpl$recreateSessionJob$1$1.create(p0);
        AuthImpl$recreateSessionJob$1$1.invokeSuspend(Unit.a);
        return AuthImpl$recreateSessionJob$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        d = 1;
        d.d(e, i, 1, 0);
        if (if-ne(d.d(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$recreateSessionJob$1$2
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$recreateSessionJob$1$2 extends SuspendLambda {
    public int d;
    public final d e;
    public final xk6 i;
    public final yi5 v;

    public AuthImpl$recreateSessionJob$1$2(d p0, xk6 p1, yi5 p2, nv0 p3) {
        e = p0;
        i = p1;
        v = p2;
        new SuspendLambda(1, p3);
        return;
    }

    public final nv0 create(nv0 p0) {
        new AuthImpl$recreateSessionJob$1$2(e, i, v, p0);
        return new AuthImpl$recreateSessionJob$1$2(..);
    }

    public final Object invoke(Object p0) {
        AuthImpl$recreateSessionJob$1$2.create(p0);
        AuthImpl$recreateSessionJob$1$2.invokeSuspend(Unit.a);
        return AuthImpl$recreateSessionJob$1$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        d = 1;
        c.a(e, i, 0, v, 0, 2);
        if (if-ne(c.a(..), CoroutineSingletons.d)) goto L_29;
        return CoroutineSingletons.d;
      L_29:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$recreateSessionJob$1$3
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$recreateSessionJob$1$3 extends SuspendLambda {
    public Object d;
    public final d e;
    public final xk6 i;

    public AuthImpl$recreateSessionJob$1$3(d p0, xk6 p1, nv0 p2) {
        e = p0;
        i = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AuthImpl$recreateSessionJob$1$3(e, i, p1);
        d = p0;
        return new AuthImpl$recreateSessionJob$1$3(..);
    }

    public final Object invoke(Object p0, Object p1) {
        AuthImpl$recreateSessionJob$1$3.create(p0, p1);
        AuthImpl$recreateSessionJob$1$3.invokeSuspend(Unit.a);
        return AuthImpl$recreateSessionJob$1$3.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        gp2.a.b();
        i.b(ak0.b(..));
        if (if-gtz(Instant.b(..))) goto L_46;
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_36;
        b.c.F(LogLevel.d, 0, "Session expired while trying to refresh the session. Updating status...");
      L_36:
        d.getClass();
        new Object();
        a = d;
        VarHandle.storeStoreFence();
        e.m(new Object(..));
      L_46:
        d.getClass();
        new Object();
        a = d;
        VarHandle.storeStoreFence();
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_75;
        new StringBuilder("Emitting event ");
        new StringBuilder(..).append(new Object(..));
        new StringBuilder(..).toString();
        b.c.F(LogLevel.d, 0, StringBuilder.toString(..));
      L_75:
        f.b(new Object(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$refreshSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$refreshSession$1 extends ContinuationImpl {
    public String d;
    public Object e;
    public final d i;
    public int v;

    public AuthImpl$refreshSession$1(d p0, ContinuationImpl p1) {
        i = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        e = p0;
        v = v;
        i.l(0, this);
        return d.l(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$tryImportingSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$tryImportingSession$1 extends ContinuationImpl {
    public Function1 d;
    public Object e;
    public Object i;
    public final d v;
    public int w;

    public AuthImpl$tryImportingSession$1(d p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        d.e(v, 0, 0, 0, this);
        return d.e(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthImpl$updateUser$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthImpl$updateUser$1 extends ContinuationImpl {
    public int A;
    public boolean d;
    public pk6 e;
    public xk6 i;
    public Object v;
    public final d w;

    public AuthImpl$updateUser$1(d p0, ContinuationImpl p1) {
        w = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        v = p0;
        A = A;
        w.o(0, 0, this);
        return d.o(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthenticatedSupabaseApi$rawRequest$1
// ============================================================
package io.github.jan.supabase.auth;

final class AuthenticatedSupabaseApi$rawRequest$1 extends ContinuationImpl {
    public String d;
    public Function1 e;
    public Object i;
    public final e v;
    public int w;

    public AuthenticatedSupabaseApi$rawRequest$1(e p0, ContinuationImpl p1) {
        v = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        i = p0;
        w = w;
        e.F(0, 0, this);
        return e.F(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$2
// ============================================================
package io.github.jan.supabase.auth;

final class AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$2 extends FunctionReferenceImpl {
    public final Object invoke(Object p0) {
        p0.getClass();
        receiver.getClass();
        nf4.c(f);
        c.a.getClass();
        lf4.d(nf4.c(..), Object.getClass(..));
        StringsKt.N(p0);
        if (if-nez(StringsKt.N(..))) goto L_35;
        lf4.d(nf4.c(..), v3);
      L_35:
        nf4.c(..).c();
        return gi6.c(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$3
// ============================================================
package io.github.jan.supabase.auth;

final class AuthenticatedSupabaseApiKt$authenticatedSupabaseApi$3 extends FunctionReferenceImpl {
    public final Object invoke(Object p0, Object p1) {
        receiver.k(p0, p1);
        return d.k(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SettingsSessionManager$loadSession$1
// ============================================================
package io.github.jan.supabase.auth;

final class SettingsSessionManager$loadSession$1 extends ContinuationImpl {
    public Object d;
    public final f e;
    public int i;

    public SettingsSessionManager$loadSession$1(f p0, ContinuationImpl p1) {
        e = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        d = p0;
        i = i;
        e.loadSession(this);
        return f.loadSession(..);
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SetupPlatformKt$addLifecycleCallbacks$1
// ============================================================
package io.github.jan.supabase.auth;

final class SetupPlatformKt$addLifecycleCallbacks$1 extends SuspendLambda {
    public final Lifecycle d;
    public final d e;
    public final CoroutineScope i;

    public SetupPlatformKt$addLifecycleCallbacks$1(Lifecycle p0, d p1, CoroutineScope p2, nv0 p3) {
        d = p0;
        e = p1;
        i = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SetupPlatformKt$addLifecycleCallbacks$1(d, e, i, p1);
        return new SetupPlatformKt$addLifecycleCallbacks$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SetupPlatformKt$addLifecycleCallbacks$1.create(p0, p1);
        SetupPlatformKt$addLifecycleCallbacks$1.invokeSuspend(Unit.a);
        return SetupPlatformKt$addLifecycleCallbacks$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        new Object();
        d = e;
        e = i;
        VarHandle.storeStoreFence();
        d.addObserver(new Object(..));
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2
// ============================================================
package io.github.jan.supabase.auth;

final class SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2 extends SuspendLambda {
    public int d;
    public final d e;

    public SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2(d p0, nv0 p1) {
        e = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2(e, p1);
        return new SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2.create(p0, p1);
        SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2.invokeSuspend(Unit.a);
        return SetupPlatformKt$addLifecycleCallbacks$1$1$onStart$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        d = 1;
        e.j(1, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(d.j(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        d.j(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_45;
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_5d;
        b.c.F(LogLevel.d, 0, "No session found, not starting auto refresh");
      L_45:
        c.a.getClass();
        LogLevel.d.compareTo(e);
        if (if-ltz(Enum.compareTo(..))) goto L_5d;
        b.c.F(LogLevel.d, 0, "Session found, auto refresh started");
      L_5d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.github.jan.supabase.auth.SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2
// ============================================================
package io.github.jan.supabase.auth;

final class SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2 extends SuspendLambda {
    public final d d;

    public SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2(d p0, nv0 p1) {
        d = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2(d, p1);
        return new SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2(..);
    }

    public final Object invoke(Object p0, Object p1) {
        SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2.create(p0, p1);
        SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2.invokeSuspend(Unit.a);
        return SetupPlatformKt$addLifecycleCallbacks$1$1$onStop$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        d.n();
        d.m(aj5.a);
        return Unit.a;
    }

}

