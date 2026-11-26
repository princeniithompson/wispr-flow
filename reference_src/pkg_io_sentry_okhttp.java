// Package bundle: io.sentry.okhttp (23 classes)

// ============================================================
// CLASS: io.sentry.okhttp.AppClass_371 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.okhttp.AppClass_371
package io.sentry.okhttp;

public final class AppClass_371 /* orig: a */ {
    public i45 a;
    public ConcurrentHashMap b;
    public f c;
    public f1 d;
    public o55 e;
    public o55 f;
    public d g;
    public AtomicBoolean h;
    public String i;
    public String j;

    public final void a(Function1 p0) {
        h.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_e;
      L_e:
        b.clear();
        new f0();
        new f0(..).d(a, "okHttp:request");
        if (if-eqz(e)) goto L_28;
        new f0(..).d(e, "okHttp:response");
      L_28:
        if (if-eqz(g)) goto L_31;
        new f0(..).d(g, "sentry:replayNetworkDetails");
      L_31:
        System.currentTimeMillis();
        Long.valueOf(System.currentTimeMillis(..), "sentry:replayNetworkDetails");
        c.d(Long.valueOf(..), "http.end_timestamp");
        s3.a.j(c, new f0(..));
        if (if-eqz(d)) goto L_4c;
        if (if-eqz(p0)) goto L_4c;
        p0.invoke(d);
      L_4c:
        if (if-eqz(f)) goto L_55;
        e.a(s3.a, d, f);
      L_55:
        if (if-eqz(d)) goto L_5a;
        d.e();
      L_5a:
        return;
    }

    public final void b(String p0, Function1 p1) {
        b.remove(p0);
        if (if-nez(ConcurrentHashMap.remove(..))) goto L_d;
      L_d:
        if (if-nez(d)) goto L_10;
      L_f:
        return;
      L_10:
        if (if-eqz(p1)) goto L_15;
        p1.invoke(d);
      L_15:
        y3.e();
        y3.e(..).m();
        y0.m(..).getDateProvider();
        h4.b();
        h4.b(..).c(ConcurrentHashMap.remove(..));
        Long.valueOf(g4.c(..), v2);
        d.r(Long.valueOf(..), p0);
        return;
    }

    public final void c(String p0) {
        if (if-nez(d)) goto L_5;
        return;
      L_5:
        y3.e();
        y3.e(..).m();
        y0.m(..).getDateProvider();
        h4.b();
        h4.b(..).getClass();
        b.put(p0, h4.b(..));
        return;
    }

    public final void d(String p0) {
        if (if-eqz(p0)) goto L_10;
        c.d(p0, "error_message");
        if (if-eqz(d)) goto L_10;
        d.r(p0, "error_message");
      L_10:
        return;
    }

    public final void e(i45 p0) {
        p0.getClass();
        a.L(i);
        if (if-nez(b)) goto L_1e;
      L_1e:
      L_1f:
        i = b;
        a.b();
        j = b;
        if (if-nez(d)) goto L_30;
      L_30:
        new StringBuilder();
        new StringBuilder(..).append(j);
        new StringBuilder(..).append(32);
        new StringBuilder(..).append(i);
        new StringBuilder(..).toString();
        d.f(StringBuilder.toString(..));
      L_4b:
        if (if-nez(d)) goto L_52;
      L_52:
        if (if-eqz(c)) goto L_57;
        d.r(c, "http.query");
      L_57:
        if (if-eqz(d)) goto L_5c;
        d.r(d, "http.fragment");
      L_5c:
        c.d(d, "host");
        c.d(ui2.b(..), "path");
        if (if-eqz(b)) goto L_6d;
        c.d(b, "url");
      L_6d:
        j.toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        c.d(String.toUpperCase(..), "method");
        if (if-eqz(c)) goto L_82;
        c.d(c, "http.query");
      L_82:
        if (if-eqz(d)) goto L_87;
        c.d(d, "http.fragment");
      L_87:
        if (if-eqz(d)) goto L_8e;
        d.r(i, "url");
      L_8e:
        if (if-eqz(d)) goto L_93;
        d.r(d, "host");
      L_93:
        if (if-eqz(d)) goto L_98;
        d.r(ui2.b(..), "path");
      L_98:
        if (if-eqz(d)) goto L_a8;
        j.toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        d.r(String.toUpperCase(..), "http.request.method");
      L_a8:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.AppClass_372 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.okhttp.AppClass_372
package io.sentry.okhttp;

public final class AppClass_372 /* orig: b */ extends go1 {
    public static final ConcurrentHashMap e;
    public final Function1 c;
    public go1 d;

    static <clinit>() {
        new ConcurrentHashMap();
        e = new ConcurrentHashMap(..);
        return;
    }

    public b(fo1 p0) {
        p0.getClass();
        new SentryOkHttpEventListener$2(p0);
        new Object();
        c = new SentryOkHttpEventListener$2(..);
        return;
    }

    public final void A(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.A(p0);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        ConcurrentHashMap.get(..).c("http.connection.response_body_ms");
        return;
    }

    public final void B(gb0 p0, IOException p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.B(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        p1.getMessage();
        ConcurrentHashMap.get(..).d(Throwable.getMessage(..));
        new SentryOkHttpEventListener$responseFailed$1(p1);
        ConcurrentHashMap.get(..).b("http.connection.response_headers_ms", new SentryOkHttpEventListener$responseFailed$1(..));
        new SentryOkHttpEventListener$responseFailed$2(p1);
        ConcurrentHashMap.get(..).b("http.connection.response_body_ms", new SentryOkHttpEventListener$responseFailed$2(..));
        return;
    }

    public final void C(gb0 p0, o55 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.C(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        e = p1;
        e.name();
        c.d(Enum.name(..), "protocol");
        Integer.valueOf(v);
        c.d(Integer.valueOf(..), "status_code");
        if (if-eqz(d)) goto L_44;
        e.name();
        d.r(Enum.name(..), "protocol");
      L_44:
        if (if-eqz(d)) goto L_4f;
        Integer.valueOf(v);
        d.r(Integer.valueOf(..), "http.response.status_code");
      L_4f:
        new SentryOkHttpEventListener$responseHeadersEnd$1(p1);
        ConcurrentHashMap.get(..).b("http.connection.response_headers_ms", new SentryOkHttpEventListener$responseHeadersEnd$1(..));
        return;
    }

    public final void D(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.D(p0);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        ConcurrentHashMap.get(..).c("http.connection.response_headers_ms");
        return;
    }

    public final void F(gb0 p0, o55 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.F(p0, p1);
      L_d:
        return;
    }

    public final void G(gb0 p0, bb2 p1) {
        if (if-eqz(d)) goto L_7;
        d.G(p0, p1);
      L_7:
        b.I();
        if (if-nez(b.I(..))) goto L_e;
      L_e:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_19;
      L_18:
        return;
      L_19:
        ConcurrentHashMap.get(..).b("http.connect.secure_connect_ms", 0);
        return;
    }

    public final void H(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.H(p0);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        ConcurrentHashMap.get(..).c("http.connect.secure_connect_ms");
        return;
    }

    public final boolean I() {
        if (if-nez(v0)) goto L_1c;
        if (if-eqz(d)) goto L_11;
        d.getClass();
        Object.getClass(..).getName();
      L_11:
      L_12:
        Object.equals(0);
        if (if-nez(Object.equals(..))) goto L_1c;
        return 1;
      L_1c:
        return 0;
    }

    public final void a(gb0 p0, o55 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.a(p0, p1);
      L_d:
        return;
    }

    public final void b(gb0 p0, o55 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.b(p0, p1);
      L_d:
        return;
    }

    public final void c(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.c(p0);
      L_a:
        return;
    }

    public final void d(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.d(p0);
      L_a:
        b.e.remove(p0);
        if (if-nez(ConcurrentHashMap.remove(..))) goto L_15;
        return;
      L_15:
        ConcurrentHashMap.remove(..).a(0);
        return;
    }

    public final void e(gb0 p0, IOException p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.e(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.remove(p0);
        if (if-nez(ConcurrentHashMap.remove(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        p1.getMessage();
        ConcurrentHashMap.remove(..).d(Throwable.getMessage(..));
        new SentryOkHttpEventListener$callFailed$1(p1);
        ConcurrentHashMap.remove(..).a(new SentryOkHttpEventListener$callFailed$1(..));
        return;
    }

    public final void f(gb0 p0) {
        p0.getClass();
        c.invoke(p0);
        d = SentryOkHttpEventListener$2.invoke(..);
        if (if-eqz(SentryOkHttpEventListener$2.invoke(..))) goto L_14;
        go1.f(p0);
      L_14:
        b.I();
        if (if-eqz(b.I(..))) goto L_a2;
        e.getClass();
        new Object();
        a = e;
        new ConcurrentHashMap();
        b = new ConcurrentHashMap(..);
        new AtomicBoolean(0);
        h = new AtomicBoolean(..);
        a.L(i);
        if (if-nez(b)) goto L_48;
      L_48:
        i = "unknown";
        j = b;
        if (if-eqz(g.a)) goto L_5b;
        y3.e();
        y3.e(..).n();
      L_5b:
        y3.e();
        y3.e(..).c();
      L_63:
        if (if-eqz(y0.c(..))) goto L_6d;
        y0.c(..).i("http.client");
      L_6d:
      L_6e:
        d = 0;
        if (if-eqz(0)) goto L_76;
        0.v();
      L_76:
        if (if-nez(f1.v(..))) goto L_79;
      L_79:
        M = "auto.http.okhttp";
      L_7d:
        new f();
        w = "http";
        B = "http";
        System.currentTimeMillis();
        Long.valueOf(System.currentTimeMillis(..), "http.client");
        new f(..).d(Long.valueOf(..), "http.start_timestamp");
        c = new f(..);
        new Object(..).e(e);
        VarHandle.storeStoreFence();
        b.e.put(p0, new Object(..));
      L_a2:
        return;
    }

    public final void g(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.g(p0);
      L_a:
        return;
    }

    public final void h(gb0 p0, InetSocketAddress p1, Proxy p2, Protocol p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(d)) goto L_10;
        d.h(p0, p1, p2, p3);
      L_10:
        b.I();
        if (if-nez(b.I(..))) goto L_17;
      L_17:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_22;
      L_21:
        return;
      L_22:
        if (if-eqz(p3)) goto L_2a;
        p3.name();
      L_2a:
      L_2b:
        if (if-eqz(0)) goto L_3b;
        c.d(0, "protocol");
        if (if-eqz(d)) goto L_3b;
        d.r(0, "protocol");
      L_3b:
        ConcurrentHashMap.get(..).b("http.connect_ms", 0);
        return;
    }

    public final void i(gb0 p0, InetSocketAddress p1, Proxy p2, Protocol p3, IOException p4) {
        p1.getClass();
        p2.getClass();
        if (if-eqz(d)) goto L_13;
        d.i(p0, p1, p2, 0, p4);
      L_13:
      L_15:
        b.I();
        if (if-nez(b.I(..))) goto L_1c;
      L_1c:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_27;
      L_26:
        return;
      L_27:
        p4.getMessage();
        ConcurrentHashMap.get(..).d(Throwable.getMessage(..));
        new SentryOkHttpEventListener$connectFailed$1(p4);
        ConcurrentHashMap.get(..).b("http.connect_ms", new SentryOkHttpEventListener$connectFailed$1(..));
        return;
    }

    public final void j(gb0 p0, InetSocketAddress p1, Proxy p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(d)) goto L_10;
        d.j(p0, p1, p2);
      L_10:
        b.I();
        if (if-nez(b.I(..))) goto L_17;
      L_17:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_22;
      L_21:
        return;
      L_22:
        ConcurrentHashMap.get(..).c("http.connect_ms");
        return;
    }

    public final void k(gb0 p0, fr0 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.k(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        ConcurrentHashMap.get(..).c("http.connection_ms");
        return;
    }

    public final void l(gb0 p0, fr0 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.l(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        ConcurrentHashMap.get(..).b("http.connection_ms", 0);
        return;
    }

    public final void o(gb0 p0, String p1, List p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(d)) goto L_10;
        d.o(p0, p1, p2);
      L_10:
        b.I();
        if (if-nez(b.I(..))) goto L_17;
      L_17:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_22;
      L_21:
        return;
      L_22:
        new SentryOkHttpEventListener$dnsEnd$1(p1, p2);
        ConcurrentHashMap.get(..).b("http.client.resolve_dns_ms", new SentryOkHttpEventListener$dnsEnd$1(..));
        return;
    }

    public final void p(gb0 p0, String p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.p(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        ConcurrentHashMap.get(..).c("http.client.resolve_dns_ms");
        return;
    }

    public final void s(gb0 p0, ui2 p1, List p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(d)) goto L_10;
        d.s(p0, p1, p2);
      L_10:
        b.I();
        if (if-nez(b.I(..))) goto L_17;
      L_17:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_22;
      L_21:
        return;
      L_22:
        new SentryOkHttpEventListener$proxySelectEnd$1(p2);
        ConcurrentHashMap.get(..).b("http.client.proxy_select_ms", new SentryOkHttpEventListener$proxySelectEnd$1(..));
        return;
    }

    public final void t(gb0 p0, ui2 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.t(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        ConcurrentHashMap.get(..).c("http.client.proxy_select_ms");
        return;
    }

    public final void u(gb0 p0, long p1) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.u(p0, p1, v5);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1c:
        new SentryOkHttpEventListener$requestBodyEnd$1(p1, v5);
        ConcurrentHashMap.get(..).b("http.connection.request_body_ms", new SentryOkHttpEventListener$requestBodyEnd$1(..));
        if (if-lez(new SentryOkHttpEventListener$requestBodyEnd$1(..))) goto L_44;
        Long.valueOf(p1, v5);
        c.d(Long.valueOf(..), "request_content_length");
        if (if-eqz(d)) goto L_44;
        Long.valueOf(p1, v5);
        d.r(Long.valueOf(..), "http.request_content_length");
      L_44:
        return;
    }

    public final void v(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.v(p0);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        ConcurrentHashMap.get(..).c("http.connection.request_body_ms");
        return;
    }

    public final void w(gb0 p0, IOException p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.w(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        p1.getMessage();
        ConcurrentHashMap.get(..).d(Throwable.getMessage(..));
        new SentryOkHttpEventListener$requestFailed$1(p1);
        ConcurrentHashMap.get(..).b("http.connection.request_headers_ms", new SentryOkHttpEventListener$requestFailed$1(..));
        new SentryOkHttpEventListener$requestFailed$2(p1);
        ConcurrentHashMap.get(..).b("http.connection.request_body_ms", new SentryOkHttpEventListener$requestFailed$2(..));
        return;
    }

    public final void x(gb0 p0, i45 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(d)) goto L_d;
        d.x(p0, p1);
      L_d:
        b.I();
        if (if-nez(b.I(..))) goto L_14;
      L_14:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1f;
      L_1e:
        return;
      L_1f:
        ConcurrentHashMap.get(..).b("http.connection.request_headers_ms", 0);
        return;
    }

    public final void y(gb0 p0) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.y(p0);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        ConcurrentHashMap.get(..).c("http.connection.request_headers_ms");
        return;
    }

    public final void z(gb0 p0, long p1) {
        p0.getClass();
        if (if-eqz(d)) goto L_a;
        d.z(p0, p1, v5);
      L_a:
        b.I();
        if (if-nez(b.I(..))) goto L_11;
      L_11:
        b.e.get(p0);
        if (if-nez(ConcurrentHashMap.get(..))) goto L_1c;
      L_1b:
        return;
      L_1c:
        if (if-lez(p0)) goto L_3a;
        Long.valueOf(p1, v5);
        c.d(Long.valueOf(..), "response_content_length");
        if (if-eqz(d)) goto L_3a;
        Long.valueOf(p1, v5);
        d.r(Long.valueOf(..), "http.response_content_length");
      L_3a:
        new SentryOkHttpEventListener$responseBodyEnd$1(p1, v5);
        ConcurrentHashMap.get(..).b("http.connection.response_body_ms", new SentryOkHttpEventListener$responseBodyEnd$1(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.AppClass_373 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.okhttp.AppClass_373
package io.sentry.okhttp;

public final class AppClass_373 /* orig: c */ {
    public d d;

    public c a(Object p0) {
        d.a(d, p0);
        return d.a(..);
    }

    public LinkedHashMap a(Object p0) {
        p0.getClass();
        d.getClass();
        d.d(c);
        return d.d(..);
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.AppClass_374 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.okhttp.AppClass_374
package io.sentry.okhttp;

public final class AppClass_374 /* orig: d */ {
    public y0 a;
    public List b;
    public List c;

    static <clinit>() {
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-okhttp", "8.30.0");
        return;
    }

    public static c a(d p0, o55 p1) {
        p1.getClass();
        a.m();
        y0.m(..).getLogger();
        Object.getClass();
        if (if-eqz(B)) goto L_5f;
        B.w();
        if (if-eqz(s55.w(..))) goto L_20;
      L_20:
      L_21:
        p1.w(153601L, v4);
        o55.w(..).e();
        if (if-eqz(s55.w(..))) goto L_3b;
        s55.w(..).a(Charsets.UTF_8);
        if (if-eqz(dq3.a(..))) goto L_3b;
        dq3.a(..).name();
      L_3b:
      L_3c:
        if (if-nez(0)) goto L_40;
      L_40:
        a.r(s55.e(..), 0, "UTF-8", v5.getLogger(..));
        return a.r(..);
      L_45:
        new StringBuilder("Failed to read http response body for Network Details: ");
        s55.e(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        a.r(..).f(SentryLevel.ERROR, StringBuilder.toString(..), 0);
      L_5f:
        return 0;
    }

    public static LinkedHashMap d(wb2 p0) {
        p0.getClass();
        new LinkedHashMap();
        p0.size();
      L_d:
        if (if-ge(0, wb2.size(..))) goto L_3d;
        p0.b(0);
        p0.d(0);
        new LinkedHashMap(..).get(wb2.b(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_37;
        new StringBuilder();
        new StringBuilder(..).append(LinkedHashMap.get(..));
        new StringBuilder(..).append("; ");
        new StringBuilder(..).append(wb2.d(..));
        new StringBuilder(..).toString();
        new LinkedHashMap(..).put(wb2.b(..), StringBuilder.toString(..));
      L_37:
        new LinkedHashMap(..).put(wb2.b(..), StringBuilder.toString(..));
      L_3a:
      L_3d:
        return new LinkedHashMap(..);
    }

    public final void b(i45 p0, Integer p1, o55 p2, long p3, d p4) {
        new f();
        a.L(i);
        w = "http";
        B = "http";
        if (if-eqz(b)) goto L_20;
        new f(..).d(b, "url");
      L_20:
        b.toUpperCase(Locale.ROOT);
        new f(..).d(String.toUpperCase(..), "method");
        if (if-eqz(c)) goto L_36;
        new f(..).d(c, "http.query");
      L_36:
        if (if-eqz(d)) goto L_41;
        new f(..).d(d, "http.fragment");
      L_41:
        if (if-eqz(p1)) goto L_6e;
        new f(..).d(p1, "status_code");
        p1.intValue();
        if (if-lt(Integer.intValue(..), a)) goto L_5a;
        if (if-gt(Integer.intValue(..), b)) goto L_5a;
      L_5a:
        SentryLevel.WARNING.intValue();
        if (if-lt(Integer.intValue(..), a)) goto L_6b;
        if (if-gt(Integer.intValue(..), b)) goto L_6b;
      L_6b:
      L_6c:
        M = 0;
      L_6e:
        if (if-eqz(d)) goto L_7b;
        d.a();
        Long.valueOf(n45.a(..), a);
      L_7b:
      L_7c:
        new SentryOkHttpInterceptor$sendBreadcrumb$1(new f(..));
        if (if-eqz(0)) goto L_90;
        0.longValue();
        if (if-eqz(Long.longValue(..))) goto L_90;
        SentryOkHttpInterceptor$sendBreadcrumb$1.invoke(0);
      L_90:
        if (if-eqz(p2)) goto L_9e;
        if (if-eqz(B)) goto L_9e;
        B.p();
        Long.valueOf(s55.p(..), new SentryOkHttpInterceptor$sendBreadcrumb$1(..));
      L_9e:
        new SentryOkHttpInterceptor$sendBreadcrumb$2(new f(..));
        if (if-eqz(Long.valueOf(..))) goto L_b0;
        Long.valueOf(..).longValue();
        if (if-eqz(new SentryOkHttpInterceptor$sendBreadcrumb$1(..))) goto L_b0;
        SentryOkHttpInterceptor$sendBreadcrumb$2.invoke(Long.valueOf(..));
      L_b0:
        new f0();
        new f0(..).d(p0, "okHttp:request");
        if (if-eqz(p2)) goto L_c1;
        new f0(..).d(p2, "okHttp:response");
      L_c1:
        if (if-eqz(p4)) goto L_c8;
        new f0(..).d(p4, "sentry:replayNetworkDetails");
      L_c8:
        Long.valueOf(p3, v12);
        new f(..).d(Long.valueOf(..), "http.start_timestamp");
        System.currentTimeMillis();
        Long.valueOf(System.currentTimeMillis(..), p3);
        new f(..).d(Long.valueOf(..), "http.end_timestamp");
        a.j(new f(..), new f0(..));
        return;
    }

    public final boolean c(o55 p0, i45 p1) {
        b.iterator();
      L_8:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2b;
        List.iterator(..).next();
        if (if-lt(v, a)) goto L_8;
        if (if-gt(v, b)) goto L_8;
        a.f(i, c);
        if (if-nez(a.f(..))) goto L_29;
      L_29:
        return 1;
      L_2b:
        return 0;
    }

    public final o55 intercept(mq2 p0) {
        p0.getClass();
        new Object();
        d = e;
        a.L(i);
        if (if-nez(b)) goto L_26;
      L_26:
        b.e.containsKey(a);
        if (if-eqz(ConcurrentHashMap.containsKey(..))) goto L_43;
        b.e.get(a);
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_41;
      L_41:
      L_43:
        if (if-eqz(g.a)) goto L_4c;
        a.n();
      L_4c:
        a.c();
      L_50:
        if (if-eqz(y0.c(..))) goto L_6e;
        new StringBuilder();
        new StringBuilder(..).append(b);
        new StringBuilder(..).append(32);
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        y0.c(..).y("http.client", StringBuilder.toString(..));
      L_6e:
      L_6f:
      L_70:
        System.currentTimeMillis();
        if (if-eqz(0)) goto L_7b;
        0.v();
      L_7b:
      L_7c:
        if (if-nez(0)) goto L_81;
      L_81:
        M = "auto.http.okhttp";
      L_83:
        if (if-nez(0)) goto L_86;
      L_86:
        if (if-eqz(c)) goto L_91;
        0.r(c, "http.query");
      L_91:
        if (if-eqz(d)) goto L_9c;
        0.r(d, "http.fragment");
      L_9c:
        if (if-eqz(0)) goto L_a0;
      L_a0:
      L_a1:
        a.m();
        y0.m(..).getSessionReplay();
        a.m();
        y0.m(..).getSessionReplay();
        if (if-eqz(o)) goto L_da;
        o.iterator();
      L_c5:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_da;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_c5;
        i.matches(Iterator.next(..));
        if (if-eqz(String.matches(..))) goto L_c5;
      L_da:
        if (if-nez(n)) goto L_dd;
      L_dd:
        n.iterator();
      L_e1:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_100;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_e1;
        i.matches(Iterator.next(..));
        if (if-eqz(String.matches(..))) goto L_e1;
        new Object();
        a = b;
        VarHandle.storeStoreFence();
      L_100:
      L_101:
        d.b();
        a.m();
        y0.m(..).getIgnoredSpanOrigins();
        i.a("auto.http.okhttp", v5.getIgnoredSpanOrigins(..));
        if (if-nez(i.a(..))) goto L_16f;
        d.getClass();
        c.f("baggage");
        a.T(a, i, wb2.f(..), 0);
        if (if-eqz(a.T(..))) goto L_16f;
        b.getClass();
        b.a();
        i45.b(..).a("sentry-trace", z5.a(..));
        if (if-eqz(c)) goto L_160;
        c.l("baggage");
        i45.b(..).a("baggage", b);
      L_155:
      L_15b:
      L_160:
        if (if-eqz(d)) goto L_16f;
        d.d();
        0.a("traceparent", k.d(..));
      L_16f:
        if (if-eqz(d)) goto L_181;
        d.a();
        Long.valueOf(n45.a(..), c);
      L_181:
      L_182:
        if (if-eqz(0)) goto L_1c8;
        a.m();
        y0.m(..).getSessionReplay();
        new l41(10);
        e = 0;
        i = new Object(..);
        v = this;
        VarHandle.storeStoreFence();
        a.m();
        y0.m(..).getSessionReplay();
        new Object();
        d = this;
        VarHandle.storeStoreFence();
        a.k(d, 0, p, new l41(..), q, new Object(..));
        e = a.k(..);
        c = b;
      L_1c8:
        new i45(0);
        d = new i45(..);
        p0.b(new i45(..));
        Integer.valueOf(v);
        if (if-eqz(0)) goto L_1ee;
        0.r(Integer.valueOf(..), "http.response.status_code");
      L_1e7:
      L_1ee:
        if (if-nez(0)) goto L_1f1;
      L_1f1:
        SpanStatus.fromHttpStatusCode(v);
        0.a(SpanStatus.fromHttpStatusCode(..));
      L_1f8:
        d.c(a05.b(..), d);
        if (if-eqz(d.c(..))) goto L_210;
        if (if-eqz(0)) goto L_209;
        if (if-eqz(0)) goto L_209;
        f = a05.b(..);
      L_209:
        e.a(a, d, a05.b(..));
      L_210:
        if (if-eqz(0)) goto L_219;
        0.e(d);
      L_219:
        if (if-eqz(0)) goto L_26a;
        if (if-eqz(B)) goto L_229;
        B.p();
        Long.valueOf(s55.p(..), a05.b(..));
      L_229:
      L_22a:
        a.m();
        y0.m(..).getSessionReplay();
        new Object();
        d = this;
        VarHandle.storeStoreFence();
        a.m();
        y0.m(..).getSessionReplay();
        new l(20);
        VarHandle.storeStoreFence();
        a.k(a05.b(..), 0, p, new Object(..), r, new l(..));
        Integer.valueOf(v);
        b = Integer.valueOf(..);
        f = a.k(..);
        d = b;
      L_26a:
        if (if-eqz(0)) goto L_26e;
        g = 0;
      L_26e:
        if (if-nez(0)) goto L_27b;
        if (if-eqz(0)) goto L_286;
        0.a(0);
      L_27b:
        if (if-nez(0)) goto L_281;
        0.e();
      L_281:
        if (if-eqz(0)) goto L_286;
        0.a(0);
      L_286:
        if (if-nez(0)) goto L_296;
        d.b(d, Integer.valueOf(..), a05.b(..), System.currentTimeMillis(..), 0, 0);
      L_296:
        return a05.b(..);
      L_2a6:
        if (if-eqz(0)) goto L_2b4;
        0.n(d);
        0.a(SpanStatus.INTERNAL_ERROR);
      L_2b4:
        throw d;
      L_2b5:
        if (if-eqz(a05.b(..))) goto L_2be;
        a05.b(..).e(d);
      L_2be:
        if (if-eqz(SpanStatus.INTERNAL_ERROR)) goto L_31b;
        if (if-eqz(0)) goto L_31b;
        if (if-eqz(B)) goto L_2d6;
        B.p();
        Long.valueOf(s55.p(..), 0);
      L_2d6:
      L_2d8:
        d.m();
        y0.m(..).getSessionReplay();
        new Object();
        d = this;
        VarHandle.storeStoreFence();
        d.m();
        y0.m(..).getSessionReplay();
        new l(20);
        VarHandle.storeStoreFence();
        a.k(SpanStatus.INTERNAL_ERROR, 0, p, new Object(..), r, new l(..));
        Integer.valueOf(Long.valueOf(..));
        b = Integer.valueOf(..);
        f = a.k(..);
        d = b;
      L_31b:
      L_31d:
        if (if-eqz(a05.b(..))) goto L_321;
        g = 0;
      L_321:
        if (if-nez(0)) goto L_32e;
        if (if-eqz(a05.b(..))) goto L_339;
        a05.b(..).a(0);
      L_32e:
        if (if-nez(System.currentTimeMillis(..))) goto L_334;
        0.e();
      L_334:
        if (if-eqz(a05.b(..))) goto L_339;
        a05.b(..).a(0);
      L_339:
        if (if-nez(System.currentTimeMillis(..))) goto L_349;
        d.b(d, 0, SpanStatus.INTERNAL_ERROR, 0, 0, 0);
      L_349:
        throw b;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.AppClass_375 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.okhttp.AppClass_375
package io.sentry.okhttp;

public abstract class AppClass_375 /* orig: e */ {
    public static void a(y0 p0, i45 p1, o55 p2) {
        p1.getClass();
        p2.getClass();
        a.L(i);
        new Object();
        d = "SentryOkHttpInterceptor";
        new StringBuilder("HTTP Client Error with status code: ");
        new StringBuilder(..).append(v);
        new StringBuilder(..).toString();
        new Exception(StringBuilder.toString(..));
        Thread.currentThread();
        new ExceptionMechanismException(new Object(..), new Exception(..), Thread.currentThread(..), 1);
        new q4(new ExceptionMechanismException(..));
        new f0();
        new f0(..).d(p1, "okHttp:request");
        new f0(..).d(p2, "okHttp:response");
        new Object();
        d = b;
        i = c;
        N = d;
        p0.m();
        y0.m(..).isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_77;
        c.a("Cookie");
      L_77:
      L_78:
        w = 0;
        e = b;
        e.b(p0, c);
        a.K(e.b(..));
        A = a.K(..);
        if (if-eqz(d)) goto L_95;
        d.a();
        Long.valueOf(n45.a(..), c);
      L_95:
      L_96:
        new SentryOkHttpUtils$captureClientError$sentryRequest$1$1(new Object(..));
        if (if-eqz(0)) goto L_aa;
        0.longValue();
        if (if-eqz(c)) goto L_aa;
        SentryOkHttpUtils$captureClientError$sentryRequest$1$1.invoke(0);
      L_aa:
        new Object();
        p0.m();
        y0.m(..).isSendDefaultPii();
        if (if-eqz(v5.isSendDefaultPii(..))) goto L_c0;
        A.a("Set-Cookie");
      L_c0:
      L_c1:
        d = 0;
        e.b(p0, A);
        a.K(e.b(..));
        e = a.K(..);
        Integer.valueOf(v);
        i = Integer.valueOf(..);
        if (if-eqz(B)) goto L_df;
        B.p();
        Long.valueOf(s55.p(..), c);
      L_df:
        new SentryOkHttpUtils$captureClientError$sentryResponse$1$1(new Object(..));
        if (if-eqz(Long.valueOf(..))) goto L_f1;
        Long.valueOf(..).longValue();
        if (if-eqz(Long.longValue(..))) goto L_f1;
        SentryOkHttpUtils$captureClientError$sentryResponse$1$1.invoke(Long.valueOf(..));
      L_f1:
        v = new Object(..);
        e.s(new Object(..));
        p0.v(new q4(..), new f0(..));
        return;
    }

    public static LinkedHashMap b(y0 p0, wb2 p1) {
        p0.m();
        y0.m(..).isSendDefaultPii();
        if (if-nez(v5.isSendDefaultPii(..))) goto L_c;
        return 0;
      L_c:
        new LinkedHashMap();
        p1.size();
      L_16:
        if (if-ge(0, wb2.size(..))) goto L_35;
        p1.b(0);
        wb2.b(..).toUpperCase(Locale.ROOT);
        a.a.contains(String.toUpperCase(..));
        if (if-eqz(List.contains(..))) goto L_2b;
      L_2b:
        p1.d(0);
        new LinkedHashMap(..).put(wb2.b(..), wb2.d(..));
      L_32:
      L_35:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$2
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$2 extends Lambda {
    public final fo1 d;

    public SentryOkHttpEventListener$2(fo1 p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        d.b(p0);
        return fo1.b(..);
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$callFailed$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$callFailed$1 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$callFailed$1(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.a(SpanStatus.INTERNAL_ERROR);
        p0.n(d);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$connectFailed$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$connectFailed$1 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$connectFailed$1(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.n(d);
        p0.a(SpanStatus.INTERNAL_ERROR);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$dnsEnd$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$dnsEnd$1 extends Lambda {
    public final String d;
    public final List e;

    public SentryOkHttpEventListener$dnsEnd$1(String p0, List p1) {
        d = p0;
        e = p1;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.r(d, "domain_name");
        e.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_26;
        CollectionsKt.S(e, 0, 0, 0, SentryOkHttpEventListener$dnsEnd$1$1.d, 31);
        p0.r(CollectionsKt.S(..), "dns_addresses");
      L_26:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$dnsEnd$1$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$dnsEnd$1$1 extends Lambda {
    public static final SentryOkHttpEventListener$dnsEnd$1$1 d;

    static <clinit>() {
        new Lambda(1);
        d = new Lambda(..);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.toString();
        InetAddress.toString(..).getClass();
        return InetAddress.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$proxySelectEnd$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$proxySelectEnd$1 extends Lambda {
    public final List d;

    public SentryOkHttpEventListener$proxySelectEnd$1(List p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        d.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_1f;
        CollectionsKt.S(d, 0, 0, 0, SentryOkHttpEventListener$proxySelectEnd$1$1.d, 31);
        p0.r(CollectionsKt.S(..), "proxies");
      L_1f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$proxySelectEnd$1$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$proxySelectEnd$1$1 extends Lambda {
    public static final SentryOkHttpEventListener$proxySelectEnd$1$1 d;

    static <clinit>() {
        new Lambda(1);
        d = new Lambda(..);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.toString();
        Proxy.toString(..).getClass();
        return Proxy.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$requestBodyEnd$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$requestBodyEnd$1 extends Lambda {
    public final long d;

    public SentryOkHttpEventListener$requestBodyEnd$1(long p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        if (if-lez(this)) goto L_16;
        Long.valueOf(d, v3);
        p0.r(Long.valueOf(..), "http.request_content_length");
      L_16:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$requestFailed$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$requestFailed$1 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$requestFailed$1(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.c();
        if (if-nez(f1.c(..))) goto L_15;
        p0.a(SpanStatus.INTERNAL_ERROR);
        p0.n(d);
      L_15:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$requestFailed$2
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$requestFailed$2 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$requestFailed$2(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.a(SpanStatus.INTERNAL_ERROR);
        p0.n(d);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$responseBodyEnd$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$responseBodyEnd$1 extends Lambda {
    public final long d;

    public SentryOkHttpEventListener$responseBodyEnd$1(long p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        if (if-lez(this)) goto L_16;
        Long.valueOf(d, v3);
        p0.r(Long.valueOf(..), "http.response_content_length");
      L_16:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$responseFailed$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$responseFailed$1 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$responseFailed$1(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.c();
        if (if-nez(f1.c(..))) goto L_15;
        p0.a(SpanStatus.INTERNAL_ERROR);
        p0.n(d);
      L_15:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$responseFailed$2
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$responseFailed$2 extends Lambda {
    public final IOException d;

    public SentryOkHttpEventListener$responseFailed$2(IOException p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        p0.a(SpanStatus.INTERNAL_ERROR);
        p0.n(d);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpEventListener$responseHeadersEnd$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpEventListener$responseHeadersEnd$1 extends Lambda {
    public final o55 d;

    public SentryOkHttpEventListener$responseHeadersEnd$1(o55 p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.getClass();
        Integer.valueOf(v);
        p0.r(Integer.valueOf(..), "http.response.status_code");
        p0.getStatus();
        if (if-nez(f1.getStatus(..))) goto L_1f;
        SpanStatus.fromHttpStatusCode(v);
        p0.a(SpanStatus.fromHttpStatusCode(..));
      L_1f:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpInterceptor$sendBreadcrumb$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpInterceptor$sendBreadcrumb$1 extends Lambda {
    public final f d;

    public SentryOkHttpInterceptor$sendBreadcrumb$1(f p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.longValue();
        Long.valueOf(Number.longValue(..), v1);
        d.d(Long.valueOf(..), "http.request_content_length");
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpInterceptor$sendBreadcrumb$2
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpInterceptor$sendBreadcrumb$2 extends Lambda {
    public final f d;

    public SentryOkHttpInterceptor$sendBreadcrumb$2(f p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.longValue();
        Long.valueOf(Number.longValue(..), v1);
        d.d(Long.valueOf(..), "http.response_content_length");
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpUtils$captureClientError$sentryRequest$1$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpUtils$captureClientError$sentryRequest$1$1 extends Lambda {
    public final o d;

    public SentryOkHttpUtils$captureClientError$sentryRequest$1$1(o p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.longValue();
        Long.valueOf(Number.longValue(..), v1);
        L = Long.valueOf(..);
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.sentry.okhttp.SentryOkHttpUtils$captureClientError$sentryResponse$1$1
// ============================================================
package io.sentry.okhttp;

final class SentryOkHttpUtils$captureClientError$sentryResponse$1$1 extends Lambda {
    public final q d;

    public SentryOkHttpUtils$captureClientError$sentryResponse$1$1(q p0) {
        d = p0;
        new Lambda(1);
        return;
    }

    public final Object invoke(Object p0) {
        p0.longValue();
        Long.valueOf(Number.longValue(..), v1);
        v = Long.valueOf(..);
        return Unit.a;
    }

}

