// Package bundle: io.sentry.clientreport (6 classes)

// ============================================================
// CLASS: io.sentry.clientreport.DiscardReason
// ============================================================
package io.sentry.clientreport;

public final class DiscardReason extends Enum {
    private static final DiscardReason[] $VALUES;
    public static final DiscardReason BACKPRESSURE;
    public static final DiscardReason BEFORE_SEND;
    public static final DiscardReason CACHE_OVERFLOW;
    public static final DiscardReason EVENT_PROCESSOR;
    public static final DiscardReason NETWORK_ERROR;
    public static final DiscardReason QUEUE_OVERFLOW;
    public static final DiscardReason RATELIMIT_BACKOFF;
    public static final DiscardReason SAMPLE_RATE;
    private final String reason;

    private static DiscardReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new DiscardReason("QUEUE_OVERFLOW", 0, "queue_overflow");
        QUEUE_OVERFLOW = new DiscardReason(..);
        new DiscardReason("CACHE_OVERFLOW", 1, "cache_overflow");
        CACHE_OVERFLOW = new DiscardReason(..);
        new DiscardReason("RATELIMIT_BACKOFF", 2, "ratelimit_backoff");
        RATELIMIT_BACKOFF = new DiscardReason(..);
        new DiscardReason("NETWORK_ERROR", 3, "network_error");
        NETWORK_ERROR = new DiscardReason(..);
        new DiscardReason("SAMPLE_RATE", 4, "sample_rate");
        SAMPLE_RATE = new DiscardReason(..);
        new DiscardReason("BEFORE_SEND", 5, "before_send");
        BEFORE_SEND = new DiscardReason(..);
        new DiscardReason("EVENT_PROCESSOR", 6, "event_processor");
        EVENT_PROCESSOR = new DiscardReason(..);
        new DiscardReason("BACKPRESSURE", 7, "backpressure");
        BACKPRESSURE = new DiscardReason(..);
        DiscardReason.$values();
        $VALUES = DiscardReason.$values(..);
        return;
    }

    private DiscardReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        reason = p2;
        return;
    }

    public static DiscardReason valueOf(String p0) {
        Enum.valueOf(DiscardReason.class, p0);
        return Enum.valueOf(..);
    }

    public static DiscardReason[] values() {
        DiscardReason.$VALUES.clone();
        return DiscardReason[].clone(..);
    }

    public String getReason() {
        return reason;
    }

}


// ============================================================
// CLASS: io.sentry.clientreport.AppClass_316 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.clientreport.AppClass_316
package io.sentry.clientreport;

public final class AppClass_316 /* orig: a */ {
    public final int a;

    public a(int p0) {
        a = p0;
        new Object();
        return;
    }

    public static a b(x1 p0, r0 p1) {
        p0.g();
        new Object();
      L_9:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_144;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("is_split_apks");
        if (if-nez(String.equals(..))) goto L_2c;
      L_2c:
        x1.H0(..).equals("app_build");
        if (if-nez(String.equals(..))) goto L_3a;
      L_3a:
        x1.H0(..).equals("app_name");
        if (if-nez(String.equals(..))) goto L_48;
      L_48:
        x1.H0(..).equals("permissions");
        if (if-nez(String.equals(..))) goto L_56;
      L_56:
        x1.H0(..).equals("app_start_time");
        if (if-nez(String.equals(..))) goto L_64;
      L_64:
        x1.H0(..).equals("app_identifier");
        if (if-nez(String.equals(..))) goto L_71;
      L_71:
        x1.H0(..).equals("build_type");
        if (if-nez(String.equals(..))) goto L_7c;
      L_7c:
        x1.H0(..).equals("in_foreground");
        if (if-nez(String.equals(..))) goto L_87;
      L_87:
        x1.H0(..).equals("app_version");
        if (if-nez(String.equals(..))) goto L_92;
      L_92:
        x1.H0(..).equals("view_names");
        if (if-nez(String.equals(..))) goto L_9d;
      L_9d:
        x1.H0(..).equals("start_type");
        if (if-nez(String.equals(..))) goto L_a8;
      L_a8:
        x1.H0(..).equals("device_app_hash");
        if (if-nez(String.equals(..))) goto L_b3;
      L_b3:
        x1.H0(..).equals("split_names");
        if (if-nez(String.equals(..))) goto L_be;
      L_be:
      L_bf:
        if (if-nez(0)) goto L_c9;
        new ConcurrentHashMap();
      L_c9:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.D();
        P = x1.D(..);
        p0.L0();
        B = x1.L0(..);
        p0.L0();
        w = x1.L0(..);
        p0.I0();
        a.K(x1.I0(..));
        L = a.K(..);
        p0.K(p1);
        e = x1.K(..);
        p0.L0();
        d = x1.L0(..);
        p0.L0();
        v = x1.L0(..);
        p0.D();
        O = x1.D(..);
        p0.L0();
        A = x1.L0(..);
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_9;
        M = x1.I0(..);
        p0.L0();
        N = x1.L0(..);
        p0.L0();
        i = x1.L0(..);
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_9;
        Q = x1.I0(..);
      L_144:
        R = new ConcurrentHashMap(..);
        p0.w();
        return new Object(..);
    }

    public static c c(x1 p0, r0 p1) {
        new c();
        p0.g();
      L_c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_330;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_2e:
        x1.H0(..).equals("runtime");
        if (if-nez(String.equals(..))) goto L_3a;
      L_3a:
        x1.H0(..).equals("browser");
        if (if-nez(String.equals(..))) goto L_46;
      L_46:
        x1.H0(..).equals("trace");
        if (if-nez(String.equals(..))) goto L_53;
      L_53:
        x1.H0(..).equals("flags");
        if (if-nez(String.equals(..))) goto L_60;
      L_60:
        x1.H0(..).equals("gpu");
        if (if-nez(String.equals(..))) goto L_6d;
      L_6d:
        x1.H0(..).equals("app");
        if (if-nez(String.equals(..))) goto L_78;
      L_78:
        x1.H0(..).equals("os");
        if (if-nez(String.equals(..))) goto L_83;
      L_83:
        x1.H0(..).equals("feedback");
        if (if-nez(String.equals(..))) goto L_8c;
      L_8c:
        x1.H0(..).equals("profile");
        if (if-nez(String.equals(..))) goto L_95;
      L_95:
        x1.H0(..).equals("response");
        if (if-nez(String.equals(..))) goto L_a0;
      L_a0:
        x1.H0(..).equals("spring");
        if (if-nez(String.equals(..))) goto L_ab;
      L_ab:
        x1.H0(..).equals("device");
        if (if-nez(String.equals(..))) goto L_b7;
      L_b7:
      L_b8:
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_c;
        new c(..).k(x1.I0(..), x1.H0(..));
        p0.g();
        new Object();
      L_d6:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_12d;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_ec:
        x1.H0(..).equals("version");
        if (if-nez(String.equals(..))) goto L_f5;
      L_f5:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_fe;
      L_fe:
        x1.H0(..).equals("raw_description");
        if (if-nez(String.equals(..))) goto L_109;
      L_109:
      L_10a:
        if (if-nez(0)) goto L_114;
        new ConcurrentHashMap();
      L_114:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.L0();
        e = x1.L0(..);
        p0.L0();
        d = x1.L0(..);
        p0.L0();
        i = x1.L0(..);
      L_12d:
        v = new ConcurrentHashMap(..);
        p0.w();
        new c(..).t(new Object(..));
        p0.g();
        new Object();
      L_141:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_175;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_16e;
        x1.H0(..).equals("version");
        if (if-nez(String.equals(..))) goto L_167;
        if (if-nez(0)) goto L_163;
        new ConcurrentHashMap();
      L_163:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_167:
        p0.L0();
        e = x1.L0(..);
      L_16e:
        p0.L0();
        d = x1.L0(..);
      L_175:
        i = new ConcurrentHashMap(..);
        p0.w();
        new c(..).n(new Object(..));
        e.b(p0, p1);
        new c(..).v(e.b(..));
        p0.g();
      L_18d:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_1bb;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("values");
        if (if-nez(String.equals(..))) goto L_1af;
        if (if-nez(0)) goto L_1ab;
        new ConcurrentHashMap();
      L_1ab:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_1af:
        new a(x1.L0(..));
        p0.f0(p1, new a(..));
      L_1bb:
        if (if-nez(x1.f0(..))) goto L_1c2;
        new ArrayList();
      L_1c2:
        new g(new ArrayList(..));
        e = new ConcurrentHashMap(..);
        p0.w();
        new c(..).p(new g(..));
        a.f(p0, p1);
        new c(..).q(a.f(..));
        a.b(p0, p1);
        new c(..).m(a.b(..));
        a.g(p0, p1);
        new c(..).r(a.g(..));
        a.e(p0, p1);
        new c(..).k(a.e(..), "feedback");
        p0.g();
        new c3(u.e);
      L_203:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_237;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("profiler_id");
        if (if-nez(String.equals(..))) goto L_225;
        if (if-nez(new ArrayList(..))) goto L_221;
        new ConcurrentHashMap();
      L_221:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_225:
        new a(23);
        p0.J0(p1, new a(..));
        if (if-eqz(x1.J0(..))) goto L_203;
        d = x1.J0(..);
      L_237:
        e = new ConcurrentHashMap(..);
        p0.w();
        new c(..).k(new c3(..), "profile");
        p0.g();
        new Object();
      L_24b:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_2d3;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_261:
        x1.H0(..).equals("body_size");
        if (if-nez(String.equals(..))) goto L_26c;
      L_26c:
        x1.H0(..).equals("cookies");
        if (if-nez(String.equals(..))) goto L_277;
      L_277:
        x1.H0(..).equals("headers");
        if (if-nez(String.equals(..))) goto L_282;
      L_282:
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_28d;
      L_28d:
        x1.H0(..).equals("status_code");
        if (if-nez(String.equals(..))) goto L_298;
      L_298:
      L_299:
        if (if-nez(new ArrayList(..))) goto L_2a3;
        new ConcurrentHashMap();
      L_2a3:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.F0();
        v = x1.F0(..);
        p0.L0();
        d = x1.L0(..);
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_24b;
        a.K(x1.I0(..));
        e = a.K(..);
        p0.I0();
        w = x1.I0(..);
        p0.d0();
        i = x1.d0(..);
      L_2d3:
        A = new ConcurrentHashMap(..);
        p0.w();
        new c(..).s(new Object(..));
        p0.g();
        new Object();
      L_2e7:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_31d;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("active_profiles");
        if (if-nez(String.equals(..))) goto L_309;
        if (if-nez(new ArrayList(..))) goto L_305;
        new ConcurrentHashMap();
      L_305:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_309:
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_2e7;
        x1.I0(..).size();
        x1.I0(..).toArray(List.size(..));
        d = List.size(..);
      L_31d:
        e = new ConcurrentHashMap(..);
        p0.w();
        new c(..).u(new Object(..));
        a.d(p0, p1);
        new c(..).o(a.d(..));
      L_330:
        p0.w();
        return new c(..);
    }

    public static e d(x1 p0, r0 p1) {
        p0.g();
        new Object();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_354;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("screen_height_pixels");
        if (if-nez(String.equals(..))) goto L_2f;
      L_2f:
        x1.H0(..).equals("free_storage");
        if (if-nez(String.equals(..))) goto L_3d;
      L_3d:
        x1.H0(..).equals("external_free_storage");
        if (if-nez(String.equals(..))) goto L_4b;
      L_4b:
        x1.H0(..).equals("charging");
        if (if-nez(String.equals(..))) goto L_59;
      L_59:
        x1.H0(..).equals("memory_size");
        if (if-nez(String.equals(..))) goto L_67;
      L_67:
        x1.H0(..).equals("usable_memory");
        if (if-nez(String.equals(..))) goto L_75;
      L_75:
        x1.H0(..).equals("storage_size");
        if (if-nez(String.equals(..))) goto L_83;
      L_83:
        x1.H0(..).equals("external_storage_size");
        if (if-nez(String.equals(..))) goto L_91;
      L_91:
        x1.H0(..).equals("screen_width_pixels");
        if (if-nez(String.equals(..))) goto L_9f;
      L_9f:
        x1.H0(..).equals("chipset");
        if (if-nez(String.equals(..))) goto L_ad;
      L_ad:
        x1.H0(..).equals("connection_type");
        if (if-nez(String.equals(..))) goto L_bb;
      L_bb:
        x1.H0(..).equals("processor_frequency");
        if (if-nez(String.equals(..))) goto L_c9;
      L_c9:
        x1.H0(..).equals("cpu_description");
        if (if-nez(String.equals(..))) goto L_d7;
      L_d7:
        x1.H0(..).equals("model");
        if (if-nez(String.equals(..))) goto L_e5;
      L_e5:
        x1.H0(..).equals("brand");
        if (if-nez(String.equals(..))) goto L_f3;
      L_f3:
        x1.H0(..).equals("archs");
        if (if-nez(String.equals(..))) goto L_101;
      L_101:
        x1.H0(..).equals("low_memory");
        if (if-nez(String.equals(..))) goto L_10f;
      L_10f:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_11d;
      L_11d:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_12b;
      L_12b:
        x1.H0(..).equals("free_memory");
        if (if-nez(String.equals(..))) goto L_139;
      L_139:
        x1.H0(..).equals("screen_dpi");
        if (if-nez(String.equals(..))) goto L_147;
      L_147:
        x1.H0(..).equals("screen_density");
        if (if-nez(String.equals(..))) goto L_155;
      L_155:
        x1.H0(..).equals("model_id");
        if (if-nez(String.equals(..))) goto L_163;
      L_163:
        x1.H0(..).equals("battery_level");
        if (if-nez(String.equals(..))) goto L_171;
      L_171:
        x1.H0(..).equals("online");
        if (if-nez(String.equals(..))) goto L_17e;
      L_17e:
        x1.H0(..).equals("locale");
        if (if-nez(String.equals(..))) goto L_18c;
      L_18c:
        x1.H0(..).equals("family");
        if (if-nez(String.equals(..))) goto L_199;
      L_199:
        x1.H0(..).equals("battery_temperature");
        if (if-nez(String.equals(..))) goto L_1a4;
      L_1a4:
        x1.H0(..).equals("orientation");
        if (if-nez(String.equals(..))) goto L_1af;
      L_1af:
        x1.H0(..).equals("processor_count");
        if (if-nez(String.equals(..))) goto L_1ba;
      L_1ba:
        x1.H0(..).equals("manufacturer");
        if (if-nez(String.equals(..))) goto L_1c5;
      L_1c5:
        x1.H0(..).equals("simulator");
        if (if-nez(String.equals(..))) goto L_1d0;
      L_1d0:
        x1.H0(..).equals("boot_time");
        if (if-nez(String.equals(..))) goto L_1db;
      L_1db:
        x1.H0(..).equals("timezone");
        if (if-nez(String.equals(..))) goto L_1e6;
      L_1e6:
      L_1e7:
        if (if-nez(0)) goto L_1f1;
        new ConcurrentHashMap();
      L_1f1:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.d0();
        Z = x1.d0(..);
        p0.F0();
        V = x1.F0(..);
        p0.F0();
        X = x1.F0(..);
        p0.D();
        M = x1.D(..);
        p0.F0();
        Q = x1.F0(..);
        p0.F0();
        S = x1.F0(..);
        p0.F0();
        U = x1.F0(..);
        p0.F0();
        W = x1.F0(..);
        p0.d0();
        Y = x1.d0(..);
        p0.L0();
        l0 = x1.L0(..);
        p0.L0();
        g0 = x1.L0(..);
        p0.N();
        j0 = x1.N(..);
        p0.L0();
        k0 = x1.L0(..);
        p0.L0();
        w = x1.L0(..);
        p0.L0();
        i = x1.L0(..);
        p0.I0();
        if (if-eqz(x1.I0(..))) goto L_a;
        x1.I0(..).size();
        x1.I0(..).toArray(List.size(..));
        B = List.size(..);
        p0.D();
        T = x1.D(..);
        p0.L0();
        d = x1.L0(..);
        p0.L0();
        e0 = x1.L0(..);
        p0.F0();
        R = x1.F0(..);
        p0.d0();
        b0 = x1.d0(..);
        p0.P();
        a0 = x1.P(..);
        p0.L0();
        A = x1.L0(..);
        p0.P();
        L = x1.P(..);
        p0.D();
        N = x1.D(..);
        p0.L0();
        f0 = x1.L0(..);
        p0.L0();
        v = x1.L0(..);
        p0.P();
        h0 = x1.P(..);
        new a(10);
        p0.J0(p1, new a(..));
        O = x1.J0(..);
        p0.d0();
        i0 = x1.d0(..);
        p0.L0();
        e = x1.L0(..);
        p0.D();
        P = x1.D(..);
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.STRING)) goto L_a;
        p0.K(p1);
        c0 = x1.K(..);
        p0.N0();
        if (if-eqz(x1.N0(..))) goto L_32c;
        TimeZone.getTimeZone(x1.N0(..));
      L_32c:
        e.K0();
        if (if-ne(a.K0(..), JsonToken.NULL)) goto L_33e;
        e.G0();
      L_33e:
        e.I0();
        TimeZone.getTimeZone(a.I0(..));
        p1.d(SentryLevel.ERROR, "Error when deserializing TimeZone", TimeZone.getTimeZone(..));
      L_350:
        d0 = TimeZone.getTimeZone(..);
      L_354:
        m0 = new ConcurrentHashMap(..);
        p0.w();
        return new Object(..);
    }

    public static h e(x1 p0, r0 p1) {
        p0.g();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_9c;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_22:
        x1.H0(..).equals("message");
        if (if-nez(String.equals(..))) goto L_2d;
      L_2d:
        x1.H0(..).equals("contact_email");
        if (if-nez(String.equals(..))) goto L_38;
      L_38:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_43;
      L_43:
        x1.H0(..).equals("url");
        if (if-nez(String.equals(..))) goto L_4e;
      L_4e:
        x1.H0(..).equals("replay_id");
        if (if-nez(String.equals(..))) goto L_59;
      L_59:
        x1.H0(..).equals("associated_event_id");
        if (if-nez(String.equals(..))) goto L_64;
      L_64:
        if (if-nez(0)) goto L_6e;
        new HashMap();
      L_6e:
        p0.M0(p1, new HashMap(..), x1.H0(..));
        p0.L0();
        p0.L0();
        p0.L0();
        p0.L0();
        p0.K0();
        new u(x1.K0(..));
        p0.K0();
        new u(x1.K0(..));
      L_9c:
        p0.w();
        if (if-eqz(x1.L0(..))) goto L_c4;
        new Object();
        x1.L0(..).length();
        if (if-le(String.length(..), 4096)) goto L_b5;
        x1.L0(..).substring(1, 4096);
        d = String.substring(..);
      L_b5:
        d = x1.L0(..);
      L_b7:
        e = x1.L0(..);
        i = x1.L0(..);
        v = new u(..);
        w = new u(..);
        A = x1.L0(..);
        B = new HashMap(..);
        return new Object(..);
      L_c4:
        new IllegalStateException("Missing required field \"message\"");
        String.substring(..).d(SentryLevel.ERROR, "Missing required field \"message\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
    }

    public static j f(x1 p0, r0 p1) {
        p0.g();
        new Object();
      L_9:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_de;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("memory_size");
        if (if-nez(String.equals(..))) goto L_2c;
      L_2c:
        x1.H0(..).equals("api_type");
        if (if-nez(String.equals(..))) goto L_39;
      L_39:
        x1.H0(..).equals("version");
        if (if-nez(String.equals(..))) goto L_44;
      L_44:
        x1.H0(..).equals("vendor_name");
        if (if-nez(String.equals(..))) goto L_4f;
      L_4f:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_5a;
      L_5a:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_65;
      L_65:
        x1.H0(..).equals("multi_threaded_rendering");
        if (if-nez(String.equals(..))) goto L_70;
      L_70:
        x1.H0(..).equals("vendor_id");
        if (if-nez(String.equals(..))) goto L_7b;
      L_7b:
        x1.H0(..).equals("npot_support");
        if (if-nez(String.equals(..))) goto L_86;
      L_86:
      L_87:
        if (if-nez(0)) goto L_91;
        new ConcurrentHashMap();
      L_91:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.d0();
        w = x1.d0(..);
        p0.L0();
        A = x1.L0(..);
        p0.L0();
        L = x1.L0(..);
        p0.L0();
        v = x1.L0(..);
        p0.L0();
        d = x1.L0(..);
        p0.d0();
        e = x1.d0(..);
        p0.D();
        B = x1.D(..);
        p0.L0();
        i = x1.L0(..);
        p0.L0();
        M = x1.L0(..);
      L_de:
        N = new ConcurrentHashMap(..);
        p0.w();
        return new Object(..);
    }

    public static n g(x1 p0, r0 p1) {
        p0.g();
        new Object();
      L_9:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_9d;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("kernel_version");
        if (if-nez(String.equals(..))) goto L_2a;
      L_2a:
        x1.H0(..).equals("version");
        if (if-nez(String.equals(..))) goto L_35;
      L_35:
        x1.H0(..).equals("build");
        if (if-nez(String.equals(..))) goto L_40;
      L_40:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_4b;
      L_4b:
        x1.H0(..).equals("raw_description");
        if (if-nez(String.equals(..))) goto L_56;
      L_56:
        x1.H0(..).equals("rooted");
        if (if-nez(String.equals(..))) goto L_61;
      L_61:
      L_62:
        if (if-nez(0)) goto L_6c;
        new ConcurrentHashMap();
      L_6c:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.L0();
        w = x1.L0(..);
        p0.L0();
        e = x1.L0(..);
        p0.L0();
        v = x1.L0(..);
        p0.L0();
        d = x1.L0(..);
        p0.L0();
        i = x1.L0(..);
        p0.D();
        A = x1.D(..);
      L_9d:
        B = new ConcurrentHashMap(..);
        p0.w();
        return new Object(..);
    }

    public static IllegalStateException h(r0 p0, String p1) {
        db0.j("Missing required field \"", p1, "\"");
        new IllegalStateException(db0.j(..));
        p0.d(SentryLevel.ERROR, db0.j(..), new IllegalStateException(..));
        return new IllegalStateException(..);
    }

    public static IllegalStateException i(r0 p0, String p1) {
        db0.j("Missing required field \"", p1, "\"");
        new IllegalStateException(db0.j(..));
        p0.d(SentryLevel.ERROR, db0.j(..), new IllegalStateException(..));
        return new IllegalStateException(..);
    }

    public static IllegalStateException j(r0 p0, String p1) {
        db0.j("Missing required field \"", p1, "\"");
        new IllegalStateException(db0.j(..));
        p0.d(SentryLevel.ERROR, db0.j(..), new IllegalStateException(..));
        return new IllegalStateException(..);
    }

    public final Object a(x1 p0, r0 p1) {
        p0.K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryStackTrace$InstructionAddressAdjustment.valueOf(String.toUpperCase(..));
        return SentryStackTrace$InstructionAddressAdjustment.valueOf(..);
        new Object();
        x1.g();
      L_46:
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_cd;
        x1.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_5c:
        x1.H0(..).equals("snapshot");
        if (if-nez(String.equals(..))) goto L_68;
      L_68:
        x1.H0(..).equals("registers");
        if (if-nez(String.equals(..))) goto L_73;
      L_73:
        x1.H0(..).equals("instruction_addr_adjustment");
        if (if-nez(String.equals(..))) goto L_7f;
      L_7f:
        x1.H0(..).equals("frames");
        if (if-nez(String.equals(..))) goto L_8a;
      L_8a:
      L_8c:
        if (if-nez(0)) goto L_96;
        new ConcurrentHashMap();
      L_96:
        x1.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        x1.D();
        i = x1.D(..);
        x1.I0();
        a.K(x1.I0(..));
        e = a.K(..);
        new a(29);
        x1.J0(p1, new a(..));
        v = x1.J0(..);
        new a(27);
        x1.f0(p1, new a(..));
        d = x1.f0(..);
      L_cd:
        w = new ConcurrentHashMap(..);
        x1.w();
        return new Object(..);
        new Object();
        x1.g();
      L_dd:
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_2c8;
        x1.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_f3:
        x1.H0(..).equals("platform");
        if (if-nez(String.equals(..))) goto L_100;
      L_100:
        x1.H0(..).equals("abs_path");
        if (if-nez(String.equals(..))) goto L_10d;
      L_10d:
        x1.H0(..).equals("function");
        if (if-nez(String.equals(..))) goto L_11a;
      L_11a:
        x1.H0(..).equals("context_line");
        if (if-nez(String.equals(..))) goto L_127;
      L_127:
        x1.H0(..).equals("addr_mode");
        if (if-nez(String.equals(..))) goto L_134;
      L_134:
        x1.H0(..).equals("pre_context");
        if (if-nez(String.equals(..))) goto L_141;
      L_141:
        x1.H0(..).equals("instruction_addr");
        if (if-nez(String.equals(..))) goto L_14e;
      L_14e:
        x1.H0(..).equals("colno");
        if (if-nez(String.equals(..))) goto L_15b;
      L_15b:
        x1.H0(..).equals("vars");
        if (if-nez(String.equals(..))) goto L_168;
      L_168:
        x1.H0(..).equals("lock");
        if (if-nez(String.equals(..))) goto L_176;
      L_176:
        x1.H0(..).equals("symbol_addr");
        if (if-nez(String.equals(..))) goto L_184;
      L_184:
        x1.H0(..).equals("filename");
        if (if-nez(String.equals(..))) goto L_192;
      L_192:
        x1.H0(..).equals("package");
        if (if-nez(String.equals(..))) goto L_1a0;
      L_1a0:
        x1.H0(..).equals("symbol");
        if (if-nez(String.equals(..))) goto L_1ad;
      L_1ad:
        x1.H0(..).equals("native");
        if (if-nez(String.equals(..))) goto L_1b9;
      L_1b9:
        x1.H0(..).equals(x1.f0(..));
        if (if-nez(String.equals(..))) goto L_1c3;
      L_1c3:
        x1.H0(..).equals("lineno");
        if (if-nez(String.equals(..))) goto L_1d0;
      L_1d0:
        x1.H0(..).equals("raw_function");
        if (if-nez(String.equals(..))) goto L_1dd;
      L_1dd:
        x1.H0(..).equals("in_app");
        if (if-nez(String.equals(..))) goto L_1e9;
      L_1e9:
        x1.H0(..).equals(27);
        if (if-nez(String.equals(..))) goto L_1f4;
      L_1f4:
        x1.H0(..).equals("post_context");
        if (if-nez(String.equals(..))) goto L_200;
      L_200:
      L_202:
        if (if-nez(0)) goto L_20c;
        new ConcurrentHashMap();
      L_20c:
        x1.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        x1.L0();
        R = x1.L0(..);
        x1.L0();
        M = x1.L0(..);
        x1.L0();
        w = x1.L0(..);
        x1.L0();
        N = x1.L0(..);
        x1.L0();
        V = x1.L0(..);
        x1.I0();
        d = x1.I0(..);
        x1.L0();
        U = x1.L0(..);
        x1.d0();
        L = x1.d0(..);
        x1.I0();
        i = x1.I0(..);
        new e(12);
        x1.J0(p1, new e(..));
        Z = x1.J0(..);
        x1.L0();
        T = x1.L0(..);
        x1.L0();
        v = x1.L0(..);
        x1.L0();
        P = x1.L0(..);
        x1.L0();
        W = x1.L0(..);
        x1.D();
        Q = x1.D(..);
        x1.L0();
        A = x1.L0(..);
        x1.d0();
        B = x1.d0(..);
        x1.L0();
        Y = x1.L0(..);
        x1.D();
        O = x1.D(..);
        x1.L0();
        S = x1.L0(..);
        x1.I0();
        e = x1.I0(..);
      L_2c8:
        X = new ConcurrentHashMap(..);
        x1.w();
        return new Object(..);
        x1.g();
      L_2e9:
        x1.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_44c;
        x1.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_2ff:
        x1.H0(..).equals("trace_id");
        if (if-nez(String.equals(..))) goto L_30c;
      L_30c:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_317;
      L_317:
        x1.H0(..).equals("tags");
        if (if-nez(String.equals(..))) goto L_324;
      L_324:
        x1.H0(..).equals(12);
        if (if-nez(String.equals(..))) goto L_32f;
      L_32f:
        x1.H0(..).equals("op");
        if (if-nez(String.equals(..))) goto L_33b;
      L_33b:
        x1.H0(..).equals("measurements");
        if (if-nez(String.equals(..))) goto L_346;
      L_346:
        x1.H0(..).equals("status");
        if (if-nez(String.equals(..))) goto L_351;
      L_351:
        x1.H0(..).equals("origin");
        if (if-nez(String.equals(..))) goto L_35d;
      L_35d:
        x1.H0(..).equals("start_timestamp");
        if (if-nez(String.equals(..))) goto L_369;
      L_369:
        x1.H0(..).equals("description");
        if (if-nez(String.equals(..))) goto L_374;
      L_374:
        x1.H0(..).equals("parent_span_id");
        if (if-nez(String.equals(..))) goto L_381;
      L_381:
        x1.H0(..).equals("span_id");
        if (if-nez(String.equals(..))) goto L_38d;
      L_38d:
      L_38f:
        if (if-nez(0)) goto L_39e;
        new ConcurrentHashMap();
      L_39e:
        x1.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        x1.K0();
        new u(x1.K0(..));
        x1.N();
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_3ca;
        x1.K(..).getTime();
        Double.valueOf(Date.getTime(..), x1.K0(..));
      L_3ca:
        x1.I0();
        x1.I0();
        x1.L0();
        new a(15);
        x1.G0(p1, new a(..));
        new e(24);
        x1.J0(p1, new e(..));
        x1.L0();
        x1.N();
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_424;
        x1.K(..).getTime();
        Double.valueOf(Date.getTime(..), 24);
      L_424:
        x1.L0();
        new e(23);
        x1.J0(p1, new e(..));
        x1.K0();
        new k6(x1.K0(..));
      L_44c:
        if (if-eqz(0)) goto L_488;
        if (if-eqz(new u(..))) goto L_481;
        if (if-eqz(new k6(..))) goto L_47a;
        if (if-eqz(x1.L0(..))) goto L_473;
        if (if-nez(x1.I0(..))) goto L_45b;
        new HashMap();
      L_45b:
        if (if-nez(x1.G0(..))) goto L_464;
        new HashMap();
      L_464:
        new x(0, 0, new u(..), new k6(..), x1.J0(..), x1.L0(..), x1.L0(..), x1.J0(..), x1.L0(..), new HashMap(..), new HashMap(..), x1.I0(..));
        Q = new ConcurrentHashMap(..);
        x1.w();
        return new x(..);
      L_473:
        a.j(new x(..), "op");
        throw a.j(..);
      L_47a:
        a.j(new x(..), "span_id");
        throw a.j(..);
      L_481:
        a.j(new x(..), "trace_id");
        throw a.j(..);
      L_488:
        a.j(new x(..), "start_timestamp");
        throw a.j(..);
        a.j(..).g();
        new Object();
      L_499:
        a.j(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_4f3;
        a.j(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_4af:
        x1.H0(..).equals(Color(0x408F4000));
        if (if-nez(String.equals(..))) goto L_4b9;
      L_4b9:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_4c3;
      L_4c3:
        x1.H0(..).equals("raw_description");
        if (if-nez(String.equals(..))) goto L_4ce;
      L_4ce:
      L_4d0:
        if (if-nez(new x(..))) goto L_4da;
        new ConcurrentHashMap();
      L_4da:
        a.j(..).M0(new x(..), new ConcurrentHashMap(..), x1.H0(..));
        a.j(..).L0();
        e = x1.L0(..);
        a.j(..).L0();
        d = x1.L0(..);
        a.j(..).L0();
        i = x1.L0(..);
      L_4f3:
        v = new ConcurrentHashMap(..);
        a.j(..).w();
        return new Object(..);
        a.j(..).g();
      L_500:
        a.j(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_530;
        a.j(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_52b;
        x1.H0(..).equals(Color(0x408F4000));
        if (if-nez(String.equals(..))) goto L_526;
        if (if-nez(new x(..))) goto L_522;
        new HashMap();
      L_522:
        a.j(..).M0(new x(..), new HashMap(..), x1.H0(..));
      L_526:
        a.j(..).K0();
      L_52b:
        a.j(..).K0();
      L_530:
        a.j(..).w();
        if (if-eqz(x1.K0(..))) goto L_54c;
        if (if-eqz(x1.K0(..))) goto L_53f;
        new v(x1.K0(..), x1.K0(..));
        i = new HashMap(..);
        return new v(..);
      L_53f:
        new IllegalStateException("Missing required field \"version\"");
        new x(..).d(SentryLevel.ERROR, "Missing required field \"version\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_54c:
        new IllegalStateException("Missing required field \"name\"");
        new x(..).d(SentryLevel.ERROR, "Missing required field \"name\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).K0();
        new u(x1.K0(..));
        return new u(..);
        new Object();
        x1.K0(..).g();
      L_56d:
        x1.K0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_614;
        x1.K0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_583:
        x1.H0(..).equals("stacktrace");
        if (if-nez(String.equals(..))) goto L_58f;
      L_58f:
        x1.H0(..).equals("mechanism");
        if (if-nez(String.equals(..))) goto L_59b;
      L_59b:
        x1.H0(..).equals(String.equals(..));
        if (if-nez(String.equals(..))) goto L_5a5;
      L_5a5:
        x1.H0(..).equals(x1.K0(..));
        if (if-nez(String.equals(..))) goto L_5ae;
      L_5ae:
        x1.H0(..).equals(new HashMap(..));
        if (if-nez(String.equals(..))) goto L_5b8;
      L_5b8:
        x1.H0(..).equals("thread_id");
        if (if-nez(String.equals(..))) goto L_5c3;
      L_5c3:
      L_5c5:
        if (if-nez(new x(..))) goto L_5cf;
        new HashMap();
      L_5cf:
        x1.K0(..).M0(new x(..), new HashMap(..), x1.H0(..));
        new a(28);
        x1.K0(..).J0(new x(..), new a(..));
        w = x1.J0(..);
        new a(16);
        x1.K0(..).J0(new x(..), new a(..));
        A = x1.J0(..);
        x1.K0(..).L0();
        e = x1.L0(..);
        x1.K0(..).L0();
        d = x1.L0(..);
        x1.K0(..).L0();
        i = x1.L0(..);
        x1.K0(..).F0();
        v = x1.F0(..);
      L_614:
        x1.K0(..).w();
        B = new HashMap(..);
        return new Object(..);
        new ArrayList();
        new ArrayList();
        x1.K0(..).g();
      L_62b:
        x1.K0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_6a2;
        x1.K0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_641:
        x1.H0(..).equals("integrations");
        if (if-nez(String.equals(..))) goto L_64d;
      L_64d:
        x1.H0(..).equals("packages");
        if (if-nez(String.equals(..))) goto L_658;
      L_658:
        x1.H0(..).equals(Color(0x408F4000));
        if (if-nez(String.equals(..))) goto L_662;
      L_662:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_66b;
      L_66b:
      L_66d:
        if (if-nez(new x(..))) goto L_677;
        new HashMap();
      L_677:
        x1.K0(..).M0(new x(..), new HashMap(..), x1.H0(..));
        x1.K0(..).I0();
        if (if-eqz(x1.I0(..))) goto L_62b;
        new ArrayList(..).addAll(x1.I0(..));
        new a(24);
        x1.K0(..).f0(new x(..), new a(..));
        if (if-eqz(x1.f0(..))) goto L_62b;
        new ArrayList(..).addAll(x1.f0(..));
        x1.K0(..).K0();
        x1.K0(..).K0();
      L_6a2:
        x1.K0(..).w();
        if (if-eqz(x1.K0(..))) goto L_6cc;
        if (if-eqz(x1.K0(..))) goto L_6bf;
        new s(x1.K0(..), x1.K0(..));
        new CopyOnWriteArraySet(new ArrayList(..));
        i = new CopyOnWriteArraySet(..);
        new CopyOnWriteArraySet(new ArrayList(..));
        v = new CopyOnWriteArraySet(..);
        w = new HashMap(..);
        return new s(..);
      L_6bf:
        new IllegalStateException("Missing required field \"version\"");
        new CopyOnWriteArraySet(..).d(SentryLevel.ERROR, "Missing required field \"version\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_6cc:
        new IllegalStateException("Missing required field \"name\"");
        new CopyOnWriteArraySet(..).d(SentryLevel.ERROR, "Missing required field \"name\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new Object();
        new IllegalStateException(..).g();
      L_6e3:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_753;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_6f9:
        x1.H0(..).equals("version_minor");
        if (if-nez(String.equals(..))) goto L_705;
      L_705:
        x1.H0(..).equals("version_major");
        if (if-nez(String.equals(..))) goto L_710;
      L_710:
        x1.H0(..).equals("version_patchlevel");
        if (if-nez(String.equals(..))) goto L_71c;
      L_71c:
        x1.H0(..).equals("sdk_name");
        if (if-nez(String.equals(..))) goto L_727;
      L_727:
      L_729:
        if (if-nez(new x(..))) goto L_733;
        new HashMap();
      L_733:
        new IllegalStateException(..).M0(new CopyOnWriteArraySet(..), new HashMap(..), x1.H0(..));
        new IllegalStateException(..).d0();
        i = x1.d0(..);
        new IllegalStateException(..).d0();
        e = x1.d0(..);
        new IllegalStateException(..).d0();
        v = x1.d0(..);
        new IllegalStateException(..).L0();
        d = x1.L0(..);
      L_753:
        new IllegalStateException(..).w();
        w = new HashMap(..);
        return new Object(..);
        new IllegalStateException(..).g();
        new Object();
      L_763:
        new IllegalStateException(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_87c;
        new IllegalStateException(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_779:
        x1.H0(..).equals("api_target");
        if (if-nez(String.equals(..))) goto L_786;
      L_786:
        x1.H0(..).equals("query_string");
        if (if-nez(String.equals(..))) goto L_793;
      L_793:
        x1.H0(..).equals("body_size");
        if (if-nez(String.equals(..))) goto L_7a0;
      L_7a0:
        x1.H0(..).equals("cookies");
        if (if-nez(String.equals(..))) goto L_7ac;
      L_7ac:
        x1.H0(..).equals("headers");
        if (if-nez(String.equals(..))) goto L_7b7;
      L_7b7:
        x1.H0(..).equals("other");
        if (if-nez(String.equals(..))) goto L_7c2;
      L_7c2:
        x1.H0(..).equals(24);
        if (if-nez(String.equals(..))) goto L_7cc;
      L_7cc:
        x1.H0(..).equals("url");
        if (if-nez(String.equals(..))) goto L_7d8;
      L_7d8:
        x1.H0(..).equals("env");
        if (if-nez(String.equals(..))) goto L_7e3;
      L_7e3:
        x1.H0(..).equals("method");
        if (if-nez(String.equals(..))) goto L_7ef;
      L_7ef:
        x1.H0(..).equals("fragment");
        if (if-nez(String.equals(..))) goto L_7fb;
      L_7fb:
      L_7fd:
        if (if-nez(new x(..))) goto L_807;
        new ConcurrentHashMap();
      L_807:
        new IllegalStateException(..).M0(new CopyOnWriteArraySet(..), new ConcurrentHashMap(..), x1.H0(..));
        new IllegalStateException(..).L0();
        O = x1.L0(..);
        new IllegalStateException(..).L0();
        i = x1.L0(..);
        new IllegalStateException(..).F0();
        L = x1.F0(..);
        new IllegalStateException(..).L0();
        w = x1.L0(..);
        new IllegalStateException(..).I0();
        if (if-eqz(x1.I0(..))) goto L_763;
        a.K(x1.I0(..));
        A = a.K(..);
        new IllegalStateException(..).I0();
        if (if-eqz(x1.I0(..))) goto L_763;
        a.K(x1.I0(..));
        M = a.K(..);
        new IllegalStateException(..).I0();
        v = x1.I0(..);
        new IllegalStateException(..).L0();
        d = x1.L0(..);
        new IllegalStateException(..).I0();
        if (if-eqz(x1.I0(..))) goto L_763;
        a.K(x1.I0(..));
        B = a.K(..);
        new IllegalStateException(..).L0();
        e = x1.L0(..);
        new IllegalStateException(..).L0();
        N = x1.L0(..);
      L_87c:
        P = new ConcurrentHashMap(..);
        new IllegalStateException(..).w();
        return new Object(..);
        a.g(p0, p1);
        return a.g(..);
        a.g(..).g();
        new Object();
      L_891:
        a.g(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_8f3;
        a.g(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_8a7:
        x1.H0(..).equals("formatted");
        if (if-nez(String.equals(..))) goto L_8b3;
      L_8b3:
        x1.H0(..).equals("message");
        if (if-nez(String.equals(..))) goto L_8bf;
      L_8bf:
        x1.H0(..).equals("params");
        if (if-nez(String.equals(..))) goto L_8ca;
      L_8ca:
      L_8cc:
        if (if-nez(new x(..))) goto L_8d6;
        new ConcurrentHashMap();
      L_8d6:
        a.g(..).M0(new CopyOnWriteArraySet(..), new ConcurrentHashMap(..), x1.H0(..));
        a.g(..).L0();
        d = x1.L0(..);
        a.g(..).L0();
        e = x1.L0(..);
        a.g(..).I0();
        if (if-eqz(x1.I0(..))) goto L_891;
        i = x1.I0(..);
      L_8f3:
        v = new ConcurrentHashMap(..);
        a.g(..).w();
        return new Object(..);
        new Object();
        a.g(..).g();
      L_903:
        a.g(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_9f8;
        a.g(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_919:
        x1.H0(..).equals("parent_id");
        if (if-nez(String.equals(..))) goto L_926;
      L_926:
        x1.H0(..).equals("help_link");
        if (if-nez(String.equals(..))) goto L_933;
      L_933:
        x1.H0(..).equals("is_exception_group");
        if (if-nez(String.equals(..))) goto L_93f;
      L_93f:
        x1.H0(..).equals("synthetic");
        if (if-nez(String.equals(..))) goto L_94a;
      L_94a:
        x1.H0(..).equals("handled");
        if (if-nez(String.equals(..))) goto L_955;
      L_955:
        x1.H0(..).equals(x1.f0(..));
        if (if-nez(String.equals(..))) goto L_95f;
      L_95f:
        x1.H0(..).equals("meta");
        if (if-nez(String.equals(..))) goto L_96b;
      L_96b:
        x1.H0(..).equals(24);
        if (if-nez(String.equals(..))) goto L_974;
      L_974:
        x1.H0(..).equals("exception_id");
        if (if-nez(String.equals(..))) goto L_980;
      L_980:
        x1.H0(..).equals("description");
        if (if-nez(String.equals(..))) goto L_98b;
      L_98b:
      L_98d:
        if (if-nez(new x(..))) goto L_997;
        new HashMap();
      L_997:
        a.g(..).M0(new CopyOnWriteArraySet(..), new HashMap(..), x1.H0(..));
        a.g(..).d0();
        M = x1.d0(..);
        a.g(..).L0();
        i = x1.L0(..);
        a.g(..).D();
        N = x1.D(..);
        a.g(..).D();
        B = x1.D(..);
        a.g(..).D();
        v = x1.D(..);
        a.g(..).L0();
        d = x1.L0(..);
        a.g(..).I0();
        a.K(x1.I0(..));
        w = a.K(..);
        a.g(..).I0();
        a.K(x1.I0(..));
        A = a.K(..);
        a.g(..).d0();
        L = x1.d0(..);
        a.g(..).L0();
        e = x1.L0(..);
      L_9f8:
        a.g(..).w();
        O = new HashMap(..);
        return new Object(..);
        a.g(..).g();
      L_a05:
        a.g(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_a39;
        a.g(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("unit");
        if (if-nez(String.equals(..))) goto L_a34;
        x1.H0(..).equals(0);
        if (if-nez(String.equals(..))) goto L_a2d;
        if (if-nez(new x(..))) goto L_a29;
        new ConcurrentHashMap();
      L_a29:
        a.g(..).M0(new CopyOnWriteArraySet(..), new ConcurrentHashMap(..), x1.H0(..));
      L_a2d:
        a.g(..).I0();
      L_a34:
        a.g(..).L0();
      L_a39:
        a.g(..).w();
        if (if-eqz(x1.I0(..))) goto L_a46;
        new k(x1.I0(..), x1.L0(..));
        i = new ConcurrentHashMap(..);
        return new k(..);
      L_a46:
        new IllegalStateException("Missing required field \"value\"");
        new CopyOnWriteArraySet(..).d(SentryLevel.ERROR, "Missing required field \"value\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        a.f(p0, p1);
        return a.f(..);
        a.f(..).g();
        new Object();
      L_a62:
        a.f(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_ac0;
        a.f(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_a78:
        x1.H0(..).equals("country_code");
        if (if-nez(String.equals(..))) goto L_a84;
      L_a84:
        x1.H0(..).equals("city");
        if (if-nez(String.equals(..))) goto L_a90;
      L_a90:
        x1.H0(..).equals("region");
        if (if-nez(String.equals(..))) goto L_a9b;
      L_a9b:
      L_a9d:
        if (if-nez(new x(..))) goto L_aa7;
        new ConcurrentHashMap();
      L_aa7:
        a.f(..).M0(new CopyOnWriteArraySet(..), new ConcurrentHashMap(..), x1.H0(..));
        a.f(..).L0();
        e = x1.L0(..);
        a.f(..).L0();
        d = x1.L0(..);
        a.f(..).L0();
        i = x1.L0(..);
      L_ac0:
        v = new ConcurrentHashMap(..);
        a.f(..).w();
        return new Object(..);
        a.e(p0, p1);
        return a.e(..);
        a.e(..).g();
      L_ad1:
        a.e(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_b07;
        a.e(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("result");
        if (if-nez(String.equals(..))) goto L_b00;
        x1.H0(..).equals("flag");
        if (if-nez(String.equals(..))) goto L_afb;
        if (if-nez(new x(..))) goto L_af7;
        new ConcurrentHashMap();
      L_af7:
        a.e(..).M0(new CopyOnWriteArraySet(..), new ConcurrentHashMap(..), x1.H0(..));
      L_afb:
        a.e(..).L0();
      L_b00:
        a.e(..).D();
      L_b07:
        if (if-eqz(x1.L0(..))) goto L_b2b;
        if (if-eqz(x1.D(..))) goto L_b1e;
        x1.D(..).booleanValue();
        new Object();
        d = x1.L0(..);
        e = Boolean.booleanValue(..);
        i = new ConcurrentHashMap(..);
        a.e(..).w();
        return new Object(..);
      L_b1e:
        new IllegalStateException("Missing required field \"result\"");
        new Object(..).d(SentryLevel.ERROR, "Missing required field \"result\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
      L_b2b:
        new IllegalStateException("Missing required field \"flag\"");
        new Object(..).d(SentryLevel.ERROR, "Missing required field \"flag\"", new IllegalStateException(..));
        throw new IllegalStateException(..);
        new IllegalStateException(..).K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        Device$DeviceOrientation.valueOf(String.toUpperCase(..));
        return Device$DeviceOrientation.valueOf(..);
        a.d(p0, p1);
        return a.d(..);
        new Object();
        a.d(..).g();
      L_b56:
        a.d(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_b9c;
        a.d(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("images");
        if (if-nez(String.equals(..))) goto L_b90;
        x1.H0(..).equals("sdk_info");
        if (if-nez(String.equals(..))) goto L_b80;
        if (if-nez(x1.D(..))) goto L_b7c;
        new HashMap();
      L_b7c:
        a.d(..).M0(new Object(..), new HashMap(..), x1.H0(..));
      L_b80:
        new a(20);
        a.d(..).J0(new Object(..), new a(..));
        d = x1.J0(..);
      L_b90:
        new a(SentryLevel.ERROR);
        a.d(..).f0(new Object(..), new a(..));
        e = x1.f0(..);
      L_b9c:
        a.d(..).w();
        i = new HashMap(..);
        return new Object(..);
        new DebugImage();
        a.d(..).g();
      L_bac:
        a.d(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_c89;
        a.d(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_bc2:
        x1.H0(..).equals("code_id");
        if (if-nez(String.equals(..))) goto L_bcf;
      L_bcf:
        x1.H0(..).equals("debug_id");
        if (if-nez(String.equals(..))) goto L_bdb;
      L_bdb:
        x1.H0(..).equals("uuid");
        if (if-nez(String.equals(..))) goto L_be6;
      L_be6:
        x1.H0(..).equals(String.equals(..));
        if (if-nez(String.equals(..))) goto L_bef;
      L_bef:
        x1.H0(..).equals("arch");
        if (if-nez(String.equals(..))) goto L_bfb;
      L_bfb:
        x1.H0(..).equals("code_file");
        if (if-nez(String.equals(..))) goto L_c07;
      L_c07:
        x1.H0(..).equals("image_size");
        if (if-nez(String.equals(..))) goto L_c12;
      L_c12:
        x1.H0(..).equals(x1.f0(..));
        if (if-nez(String.equals(..))) goto L_c1c;
      L_c1c:
        x1.H0(..).equals("debug_file");
        if (if-nez(String.equals(..))) goto L_c27;
      L_c27:
      L_c29:
        if (if-nez(x1.D(..))) goto L_c33;
        new HashMap();
      L_c33:
        a.d(..).M0(new Object(..), new HashMap(..), x1.H0(..));
        a.d(..).L0();
        DebugImage.access$402(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$202(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$002(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$102(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$802(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$502(new DebugImage(..), x1.L0(..));
        a.d(..).F0();
        DebugImage.access$702(new DebugImage(..), x1.F0(..));
        a.d(..).L0();
        DebugImage.access$602(new DebugImage(..), x1.L0(..));
        a.d(..).L0();
        DebugImage.access$302(new DebugImage(..), x1.L0(..));
      L_c89:
        a.d(..).w();
        new DebugImage(..).setUnknown(new HashMap(..));
        return new DebugImage(..);
        a.c(p0, p1);
        return a.c(..);
        a.c(..).g();
        new Object();
      L_c9f:
        a.c(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_cd3;
        a.c(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_ccc;
        x1.H0(..).equals(Color(0x408F4000));
        if (if-nez(String.equals(..))) goto L_cc5;
        if (if-nez(x1.D(..))) goto L_cc1;
        new ConcurrentHashMap();
      L_cc1:
        a.c(..).M0(new Object(..), new ConcurrentHashMap(..), x1.H0(..));
      L_cc5:
        a.c(..).L0();
        e = x1.L0(..);
      L_ccc:
        a.c(..).L0();
        d = x1.L0(..);
      L_cd3:
        i = new ConcurrentHashMap(..);
        a.c(..).w();
        return new Object(..);
        a.b(p0, p1);
        return a.b(..);
        a.b(..).g();
        Long.valueOf(0L, x1.L0(..));
        Integer.valueOf(0);
        new b(Long.valueOf(..), Integer.valueOf(..), 0L, x1.L0(..));
      L_cf2:
        a.b(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_d74;
        a.b(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_d08:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_d12;
      L_d12:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_d1c;
      L_d1c:
        x1.H0(..).equals("elapsed_since_start_ns");
        if (if-nez(String.equals(..))) goto L_d27;
      L_d27:
      L_d29:
        if (if-nez(x1.D(..))) goto L_d33;
        new ConcurrentHashMap();
      L_d33:
        a.b(..).M0(new Object(..), new ConcurrentHashMap(..), x1.H0(..));
        a.b(..).N();
        if (if-eqz(x1.N(..))) goto L_cf2;
        x1.N(..).doubleValue();
        v = Double.doubleValue(..);
        a.b(..).N();
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_d5f;
        x1.K(..).getTime();
        Double.valueOf(Date.getTime(..), 0);
      L_d5f:
      L_d61:
        if (if-eqz(x1.D(..))) goto L_cf2;
        x1.D(..).doubleValue();
        e = Double.doubleValue(..);
        a.b(..).L0();
        if (if-eqz(x1.L0(..))) goto L_cf2;
        i = x1.L0(..);
      L_d74:
        d = new ConcurrentHashMap(..);
        a.b(..).w();
        return new b(..);
        a.b(..).g();
        new ArrayList();
        new a("unknown", new ArrayList(..));
      L_d8b:
        a.b(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_dcc;
        a.b(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("values");
        if (if-nez(String.equals(..))) goto L_dbe;
        x1.H0(..).equals("unit");
        if (if-nez(String.equals(..))) goto L_db5;
        if (if-nez(x1.D(..))) goto L_db1;
        new ConcurrentHashMap();
      L_db1:
        a.b(..).M0(new Object(..), new ConcurrentHashMap(..), x1.H0(..));
      L_db5:
        a.b(..).L0();
        if (if-eqz(x1.L0(..))) goto L_d8b;
        e = x1.L0(..);
      L_dbe:
        new a(3);
        a.b(..).f0(new Object(..), new a(..));
        if (if-eqz(x1.f0(..))) goto L_d8b;
        i = x1.f0(..);
      L_dcc:
        d = new ConcurrentHashMap(..);
        a.b(..).w();
        return new a(..);
        a.b(..).g();
      L_dda:
        a.b(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_e32;
        a.b(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_df0:
        x1.H0(..).equals("category");
        if (if-nez(String.equals(..))) goto L_dfc;
      L_dfc:
        x1.H0(..).equals("reason");
        if (if-nez(String.equals(..))) goto L_e08;
      L_e08:
        x1.H0(..).equals("quantity");
        if (if-nez(String.equals(..))) goto L_e13;
      L_e13:
      L_e15:
        if (if-nez(x1.D(..))) goto L_e1f;
        new HashMap();
      L_e1f:
        a.b(..).M0(new Object(..), new HashMap(..), x1.H0(..));
        a.b(..).L0();
        a.b(..).L0();
        a.b(..).F0();
      L_e32:
        a.b(..).w();
        if (if-eqz(x1.L0(..))) goto L_e51;
        if (if-eqz(x1.L0(..))) goto L_e4a;
        if (if-eqz(x1.F0(..))) goto L_e43;
        new d(x1.L0(..), x1.L0(..), x1.F0(..));
        v = new HashMap(..);
        return new d(..);
      L_e43:
        a.i(new Object(..), "quantity");
        throw a.i(..);
      L_e4a:
        a.i(new Object(..), "category");
        throw a.i(..);
      L_e51:
        a.i(new Object(..), "reason");
        throw a.i(..);
        new ArrayList();
        a.i(..).g();
      L_e63:
        a.i(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_e9d;
        a.i(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("discarded_events");
        if (if-nez(String.equals(..))) goto L_e90;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_e8b;
        if (if-nez(x1.D(..))) goto L_e87;
        new HashMap();
      L_e87:
        a.i(..).M0(new Object(..), new HashMap(..), x1.H0(..));
      L_e8b:
        p0.K(p1);
      L_e90:
        new a(1);
        a.i(..).f0(new Object(..), new a(..));
        new ArrayList(..).addAll(x1.f0(..));
      L_e9d:
        a.i(..).w();
        if (if-eqz(x1.K(..))) goto L_eb7;
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_eb0;
        new b(x1.K(..), new ArrayList(..));
        i = new HashMap(..);
        return new b(..);
      L_eb0:
        a.h(new Object(..), "discarded_events");
        throw a.h(..);
      L_eb7:
        a.h(new Object(..), "timestamp");
        throw a.h(..);
    }

}


// ============================================================
// CLASS: io.sentry.clientreport.AppClass_317 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.clientreport.AppClass_317
package io.sentry.clientreport;

public final class AppClass_317 /* orig: b */ {
    public final Date d;
    public final ArrayList e;
    public HashMap i;

    public b(Date p0, ArrayList p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        a.B(d);
        p0.z(a.B(..));
        p0.q("discarded_events");
        p0.w(p1, e);
        if (if-eqz(i)) goto L_3b;
        i.keySet();
        Map.keySet(..).iterator();
      L_29:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b;
        Set.iterator(..).next();
        xp5.z(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_3b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.clientreport.AppClass_318 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.clientreport.AppClass_318
package io.sentry.clientreport;

public final class AppClass_318 /* orig: c */ {
    public final String a;
    public final String b;

    public c(String p0, String p1) {
        new Object();
        a = p0;
        b = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        a.q(a, a);
        if (if-eqz(a.q(..))) goto L_21;
        a.q(b, b);
        if (if-eqz(a.q(..))) goto L_21;
        return 1;
      L_21:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

}


// ============================================================
// CLASS: io.sentry.clientreport.AppClass_319 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.clientreport.AppClass_319
package io.sentry.clientreport;

public final class AppClass_319 /* orig: d */ {
    public final String d;
    public final String e;
    public final Long i;
    public HashMap v;

    public d(String p0, String p1, Long p2) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("reason");
        p0.z(d);
        p0.q("category");
        p0.z(e);
        p0.q("quantity");
        p0.y(i);
        if (if-eqz(v)) goto L_41;
        Map.keySet();
        Map.keySet(..).iterator();
      L_2f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41;
        Set.iterator(..).next();
        xp5.z(v, Iterator.next(..), p0, Iterator.next(..), p1);
      L_41:
        p0.m();
        return;
    }

    public final String toString() {
        new StringBuilder("DiscardedEvent{reason='");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append("', category='");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append("', quantity=");
        new StringBuilder(..).append(i);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.clientreport.AppClass_320 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.clientreport.AppClass_320
package io.sentry.clientreport;

public abstract class AppClass_320 /* orig: e */ {
    public abstract void a(DiscardReason p0, DataCategory p1) {
        // native or abstract
    }

    public abstract void c(DiscardReason p0, DataCategory p1, long p2) {
        // native or abstract
    }

    public abstract void g(DiscardReason p0, o4 p1) {
        // native or abstract
    }

    public abstract c i(c p0) {
        // native or abstract
    }

    public abstract void j(DiscardReason p0, c p1) {
        // native or abstract
    }

}

