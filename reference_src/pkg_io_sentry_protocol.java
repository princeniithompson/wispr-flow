// Package bundle: io.sentry.protocol (38 classes)

// ============================================================
// CLASS: io.sentry.protocol.DebugImage
// ============================================================
package io.sentry.protocol;

public final class DebugImage {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map unknown;
    private String uuid;

    public DebugImage() {
        new Object();
        return;
    }

    public static String access$002(DebugImage p0, String p1) {
        uuid = p1;
        return p1;
    }

    public static String access$102(DebugImage p0, String p1) {
        type = p1;
        return p1;
    }

    public static String access$202(DebugImage p0, String p1) {
        debugId = p1;
        return p1;
    }

    public static String access$302(DebugImage p0, String p1) {
        debugFile = p1;
        return p1;
    }

    public static String access$402(DebugImage p0, String p1) {
        codeId = p1;
        return p1;
    }

    public static String access$502(DebugImage p0, String p1) {
        codeFile = p1;
        return p1;
    }

    public static String access$602(DebugImage p0, String p1) {
        imageAddr = p1;
        return p1;
    }

    public static Long access$702(DebugImage p0, Long p1) {
        imageSize = p1;
        return p1;
    }

    public static String access$802(DebugImage p0, String p1) {
        arch = p1;
        return p1;
    }

    public String getArch() {
        return arch;
    }

    public String getCodeFile() {
        return codeFile;
    }

    public String getCodeId() {
        return codeId;
    }

    public String getDebugFile() {
        return debugFile;
    }

    public String getDebugId() {
        return debugId;
    }

    public String getImageAddr() {
        return imageAddr;
    }

    public Long getImageSize() {
        return imageSize;
    }

    public String getType() {
        return type;
    }

    public Map getUnknown() {
        return unknown;
    }

    public String getUuid() {
        return uuid;
    }

    public void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(uuid)) goto L_13;
        p0.q("uuid");
        p0.z(uuid);
      L_13:
        if (if-eqz(type)) goto L_21;
        p0.q("type");
        p0.z(type);
      L_21:
        if (if-eqz(debugId)) goto L_2f;
        p0.q("debug_id");
        p0.z(debugId);
      L_2f:
        if (if-eqz(debugFile)) goto L_3d;
        p0.q("debug_file");
        p0.z(debugFile);
      L_3d:
        if (if-eqz(codeId)) goto L_4b;
        p0.q("code_id");
        p0.z(codeId);
      L_4b:
        if (if-eqz(codeFile)) goto L_59;
        p0.q("code_file");
        p0.z(codeFile);
      L_59:
        if (if-eqz(imageAddr)) goto L_67;
        p0.q("image_addr");
        p0.z(imageAddr);
      L_67:
        if (if-eqz(imageSize)) goto L_75;
        p0.q("image_size");
        p0.y(imageSize);
      L_75:
        if (if-eqz(arch)) goto L_83;
        p0.q("arch");
        p0.z(arch);
      L_83:
        if (if-eqz(unknown)) goto L_a8;
        unknown.keySet();
        Map.keySet(..).iterator();
      L_8f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a8;
        Set.iterator(..).next();
        unknown.get(Iterator.next(..));
        p0.q(Iterator.next(..));
        p0.w(p1, Map.get(..));
      L_a8:
        p0.m();
        return;
    }

    public void setArch(String p0) {
        arch = p0;
        return;
    }

    public void setCodeFile(String p0) {
        codeFile = p0;
        return;
    }

    public void setCodeId(String p0) {
        codeId = p0;
        return;
    }

    public void setDebugFile(String p0) {
        debugFile = p0;
        return;
    }

    public void setDebugId(String p0) {
        debugId = p0;
        return;
    }

    public void setImageAddr(String p0) {
        imageAddr = p0;
        return;
    }

    public void setImageSize(long p0) {
        Long.valueOf(p0, v2);
        imageSize = Long.valueOf(..);
        return;
    }

    public void setImageSize(Long p0) {
        imageSize = p0;
        return;
    }

    public void setType(String p0) {
        type = p0;
        return;
    }

    public void setUnknown(Map p0) {
        unknown = p0;
        return;
    }

    public void setUuid(String p0) {
        uuid = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.TransactionNameSource
// ============================================================
package io.sentry.protocol;

public final class TransactionNameSource extends Enum {
    private static final TransactionNameSource[] $VALUES;
    public static final TransactionNameSource COMPONENT;
    public static final TransactionNameSource CUSTOM;
    public static final TransactionNameSource ROUTE;
    public static final TransactionNameSource TASK;
    public static final TransactionNameSource URL;
    public static final TransactionNameSource VIEW;

    private static TransactionNameSource[] $values() {
        return v0;
    }

    static <clinit>() {
        new TransactionNameSource("CUSTOM", 0);
        CUSTOM = new TransactionNameSource(..);
        new TransactionNameSource("URL", 1);
        URL = new TransactionNameSource(..);
        new TransactionNameSource("ROUTE", 2);
        ROUTE = new TransactionNameSource(..);
        new TransactionNameSource("VIEW", 3);
        VIEW = new TransactionNameSource(..);
        new TransactionNameSource("COMPONENT", 4);
        COMPONENT = new TransactionNameSource(..);
        new TransactionNameSource("TASK", 5);
        TASK = new TransactionNameSource(..);
        TransactionNameSource.$values();
        $VALUES = TransactionNameSource.$values(..);
        return;
    }

    private TransactionNameSource(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static TransactionNameSource valueOf(String p0) {
        Enum.valueOf(TransactionNameSource.class, p0);
        return Enum.valueOf(..);
    }

    public static TransactionNameSource[] values() {
        TransactionNameSource.$VALUES.clone();
        return TransactionNameSource[].clone(..);
    }

    public String apiName() {
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        return String.toLowerCase(..);
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_380 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_380
package io.sentry.protocol;

public final class AppClass_380 /* orig: a */ {
    public String A;
    public String B;
    public AbstractMap L;
    public List M;
    public String N;
    public Boolean O;
    public Boolean P;
    public List Q;
    public ConcurrentHashMap R;
    public String d;
    public Date e;
    public String i;
    public String v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-eqz(p0)) goto L_96;
        p0.getClass();
        if (if-eq(a.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(O, O);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(M, M);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(N, N);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(P, P);
        if (if-eqz(a.q(..))) goto L_96;
        a.q(Q, Q);
        if (if-eqz(a.q(..))) goto L_96;
      L_94:
        return 1;
      L_96:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v13);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("app_identifier");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("app_start_time");
        p0.w(p1, e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("device_app_hash");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("build_type");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("app_name");
        p0.z(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("app_version");
        p0.z(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("app_build");
        p0.z(B);
      L_67:
        if (if-eqz(L)) goto L_7b;
        L.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_7b;
        p0.q("permissions");
        p0.w(p1, L);
      L_7b:
        if (if-eqz(O)) goto L_89;
        p0.q("in_foreground");
        p0.x(O);
      L_89:
        if (if-eqz(M)) goto L_97;
        p0.q("view_names");
        p0.w(p1, M);
      L_97:
        if (if-eqz(N)) goto L_a5;
        p0.q("start_type");
        p0.z(N);
      L_a5:
        if (if-eqz(P)) goto L_b3;
        p0.q("is_split_apks");
        p0.x(P);
      L_b3:
        if (if-eqz(Q)) goto L_c7;
        Q.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_c7;
        p0.q("split_names");
        p0.w(p1, Q);
      L_c7:
        if (if-eqz(R)) goto L_e5;
        R.keySet();
        Map.keySet(..).iterator();
      L_d3:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e5;
        Set.iterator(..).next();
        xp5.A(R, Iterator.next(..), p0, Iterator.next(..), p1);
      L_e5:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_381 (orig: a0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_381
package io.sentry.protocol;

public final class AppClass_381 /* orig: a0 */ {
    public final int a;

    public a0(int p0) {
        a = p0;
        new Object();
        return;
    }

    public static a b(x1 p0, r0 p1) {
        p0.g();
        new a();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_150;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_45;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_3e;
        if (if-nez(0)) goto L_3a;
        new HashMap();
      L_3a:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_3e:
        p0.q0();
        e = x1.q0(..);
      L_45:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_149;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("payload");
        if (if-nez(String.equals(..))) goto L_90;
        x1.H0(..).equals("tag");
        if (if-nez(String.equals(..))) goto L_86;
        if (if-nez(0)) goto L_82;
        new ConcurrentHashMap();
      L_82:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_86:
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_8d;
      L_8d:
        i = "";
      L_90:
        p0.g();
      L_94:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_142;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("message");
        if (if-nez(String.equals(..))) goto L_b6;
      L_b6:
        x1.H0(..).equals("level");
        if (if-nez(String.equals(..))) goto L_c1;
      L_c1:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_ca;
      L_ca:
        x1.H0(..).equals("category");
        if (if-nez(String.equals(..))) goto L_d5;
      L_d5:
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_de;
      L_de:
        x1.H0(..).equals(10);
        if (if-nez(String.equals(..))) goto L_e7;
      L_e7:
      L_e8:
        if (if-nez(0)) goto L_f2;
        new ConcurrentHashMap();
      L_f2:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.L0();
        B = x1.L0(..);
        p0.K0();
        x1.K0(..).toUpperCase(Locale.ROOT);
        SentryLevel.valueOf(String.toUpperCase(..));
        L = SentryLevel.valueOf(..);
        p1.b(SentryLevel.DEBUG, SentryLevel.valueOf(..), "Error when deserializing SentryLevel", 0);
        p0.L();
        v = x1.L(..);
        p0.L0();
        A = x1.L0(..);
        p0.L0();
        w = x1.L0(..);
        p0.I0();
        a.K(x1.I0(..));
        if (if-eqz(a.K(..))) goto L_94;
        M = a.K(..);
      L_142:
        O = new ConcurrentHashMap(..);
        p0.w();
      L_149:
        P = new ConcurrentHashMap(..);
        p0.w();
      L_150:
        N = new HashMap(..);
        p0.w();
        return new a(..);
    }

    public static d c(x1 p0, r0 p1) {
        p0.g();
        new d();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_11c;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_45;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_3e;
        if (if-nez(0)) goto L_3a;
        new HashMap();
      L_3a:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_3e:
        p0.q0();
        e = x1.q0(..);
      L_45:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_115;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("pointerId");
        if (if-nez(String.equals(..))) goto L_7d;
      L_7d:
        x1.H0(..).equals("pointerType");
        if (if-nez(String.equals(..))) goto L_88;
      L_88:
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_91;
      L_91:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_9c;
      L_9c:
        x1.H0(..).equals("y");
        if (if-nez(String.equals(..))) goto L_a7;
      L_a7:
        x1.H0(..).equals("x");
        if (if-nez(String.equals(..))) goto L_b2;
      L_b2:
      L_b3:
        x1.H0(..).equals("source");
        if (if-eqz(String.equals(..))) goto L_d1;
        new a0(11);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        i = x1.J0(..);
      L_d1:
        if (if-nez(0)) goto L_d8;
        new HashMap();
      L_d8:
        p0.M0(p1, new HashMap(..), x1.J0(..));
        p0.Q();
        M = x1.Q(..);
        p0.Q();
        L = x1.Q(..);
        new a0(13);
        p0.J0(p1, new a0(..));
        v = x1.J0(..);
        p0.Q();
        w = x1.Q(..);
        p0.O();
        B = x1.O(..);
        p0.O();
        A = x1.O(..);
      L_115:
        O = new HashMap(..);
        p0.w();
      L_11c:
        N = new HashMap(..);
        p0.w();
        return new d(..);
    }

    public static f d(x1 p0, r0 p1) {
        p0.g();
        new f();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_bd;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_45;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_3e;
        if (if-nez(0)) goto L_3a;
        new HashMap();
      L_3a:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_3e:
        p0.q0();
        e = x1.q0(..);
      L_45:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_b6;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("pointerId");
        if (if-nez(String.equals(..))) goto L_af;
        x1.H0(..).equals("positions");
        if (if-nez(String.equals(..))) goto L_a1;
        x1.H0(..).equals("source");
        if (if-eqz(String.equals(..))) goto L_96;
        new a0(11);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        i = x1.J0(..);
      L_96:
        if (if-nez(0)) goto L_9d;
        new HashMap();
      L_9d:
        p0.M0(p1, new HashMap(..), x1.J0(..));
      L_a1:
        new a0(15);
        p0.f0(p1, new a0(..));
        w = x1.f0(..);
      L_af:
        p0.Q();
        v = x1.Q(..);
      L_b6:
        B = new HashMap(..);
        p0.w();
      L_bd:
        A = new HashMap(..);
        p0.w();
        return new f(..);
    }

    public static g e(x1 p0, r0 p1) {
        p0.g();
        new g();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_ce;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_45;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_3e;
        if (if-nez(0)) goto L_3a;
        new HashMap();
      L_3a:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_3e:
        p0.q0();
        e = x1.q0(..);
      L_45:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_c9;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("width");
        if (if-nez(String.equals(..))) goto L_7e;
      L_7e:
        x1.H0(..).equals("href");
        if (if-nez(String.equals(..))) goto L_89;
      L_89:
        x1.H0(..).equals("height");
        if (if-nez(String.equals(..))) goto L_94;
      L_94:
      L_95:
        if (if-nez(0)) goto L_9f;
        new ConcurrentHashMap();
      L_9f:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_aa;
      L_aa:
        x1.d0(..).intValue();
      L_ae:
        w = Integer.intValue(..);
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_b8;
      L_b8:
        i = "";
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_c2;
      L_c2:
        x1.d0(..).intValue();
      L_c6:
        v = Integer.intValue(..);
      L_c9:
        p0.w();
      L_ce:
        A = new HashMap(..);
        p0.w();
        return new g(..);
    }

    public static i f(x1 p0, r0 p1) {
        p0.g();
        new i();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_128;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_45;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_3e;
        if (if-nez(0)) goto L_3a;
        new HashMap();
      L_3a:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_3e:
        p0.q0();
        e = x1.q0(..);
      L_45:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_121;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("payload");
        if (if-nez(String.equals(..))) goto L_90;
        x1.H0(..).equals("tag");
        if (if-nez(String.equals(..))) goto L_86;
        if (if-nez(0)) goto L_82;
        new ConcurrentHashMap();
      L_82:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_86:
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_8d;
      L_8d:
        i = "";
      L_90:
        p0.g();
      L_94:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_11a;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals(10);
        if (if-nez(String.equals(..))) goto L_b3;
      L_b3:
        x1.H0(..).equals("op");
        if (if-nez(String.equals(..))) goto L_be;
      L_be:
        x1.H0(..).equals("startTimestamp");
        if (if-nez(String.equals(..))) goto L_c9;
      L_c9:
        x1.H0(..).equals("endTimestamp");
        if (if-nez(String.equals(..))) goto L_d4;
      L_d4:
        x1.H0(..).equals("description");
        if (if-nez(String.equals(..))) goto L_df;
      L_df:
      L_e0:
        if (if-nez(0)) goto L_ea;
        new ConcurrentHashMap();
      L_ea:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.I0();
        a.K(x1.I0(..));
        if (if-eqz(a.K(..))) goto L_94;
        L = a.K(..);
        p0.L0();
        v = x1.L0(..);
        p0.L();
        A = x1.L(..);
        p0.L();
        B = x1.L(..);
        p0.L0();
        w = x1.L0(..);
      L_11a:
        N = new ConcurrentHashMap(..);
        p0.w();
      L_121:
        O = new ConcurrentHashMap(..);
        p0.w();
      L_128:
        M = new HashMap(..);
        p0.w();
        return new i(..);
    }

    public static j g(x1 p0, r0 p1) {
        p0.g();
        new j();
      L_a:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_1f5;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_58;
        x1.H0(..).equals("type");
        if (if-nez(String.equals(..))) goto L_47;
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_40;
        if (if-nez(0)) goto L_3c;
        new HashMap();
      L_3c:
        p0.M0(p1, new HashMap(..), x1.H0(..));
      L_40:
        p0.q0();
        e = x1.q0(..);
      L_47:
        new a0(10);
        p0.J0(p1, new a0(..));
        a.P(x1.J0(..), "");
        d = x1.J0(..);
      L_58:
        p0.g();
      L_5c:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_1ee;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("payload");
        if (if-nez(String.equals(..))) goto L_90;
        x1.H0(..).equals("tag");
        if (if-nez(String.equals(..))) goto L_86;
        if (if-nez(0)) goto L_82;
        new ConcurrentHashMap();
      L_82:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
      L_86:
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_8d;
      L_8d:
        i = "";
      L_90:
        p0.g();
      L_94:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_1e7;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
        x1.H0(..).equals("frameRateType");
        if (if-nez(String.equals(..))) goto L_b8;
      L_b8:
        x1.H0(..).equals("encoding");
        if (if-nez(String.equals(..))) goto L_c6;
      L_c6:
        x1.H0(..).equals("frameRate");
        if (if-nez(String.equals(..))) goto L_d3;
      L_d3:
        x1.H0(..).equals("width");
        if (if-nez(String.equals(..))) goto L_e1;
      L_e1:
        x1.H0(..).equals("size");
        if (if-nez(String.equals(..))) goto L_ee;
      L_ee:
        x1.H0(..).equals("left");
        if (if-nez(String.equals(..))) goto L_f9;
      L_f9:
        x1.H0(..).equals("top");
        if (if-nez(String.equals(..))) goto L_104;
      L_104:
        x1.H0(..).equals("frameCount");
        if (if-nez(String.equals(..))) goto L_10f;
      L_10f:
        x1.H0(..).equals("container");
        if (if-nez(String.equals(..))) goto L_11a;
      L_11a:
        x1.H0(..).equals("height");
        if (if-nez(String.equals(..))) goto L_125;
      L_125:
        x1.H0(..).equals("segmentId");
        if (if-nez(String.equals(..))) goto L_130;
      L_130:
        x1.H0(..).equals("duration");
        if (if-nez(String.equals(..))) goto L_13b;
      L_13b:
      L_13c:
        if (if-nez(0)) goto L_146;
        new ConcurrentHashMap();
      L_146:
        p0.M0(p1, new ConcurrentHashMap(..), x1.H0(..));
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_152;
      L_152:
        P = "";
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_15d;
      L_15d:
        B = "";
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_168;
      L_168:
        x1.d0(..).intValue();
      L_16c:
        Q = Integer.intValue(..);
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_177;
      L_177:
        x1.d0(..).intValue();
      L_17b:
        N = Integer.intValue(..);
        p0.F0();
        if (if-nez(x1.F0(..))) goto L_188;
      L_188:
        0L.longValue();
      L_18c:
        w = Long.longValue(..);
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_197;
      L_197:
        x1.d0(..).intValue();
      L_19b:
        R = Integer.intValue(..);
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_1a6;
      L_1a6:
        x1.d0(..).intValue();
      L_1aa:
        S = Integer.intValue(..);
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_1b5;
      L_1b5:
        x1.d0(..).intValue();
      L_1b9:
        O = Integer.intValue(..);
        p0.L0();
        if (if-nez(x1.L0(..))) goto L_1c4;
      L_1c4:
        L = "";
        p0.d0();
        if (if-nez(x1.d0(..))) goto L_1cf;
      L_1cf:
        x1.d0(..).intValue();
      L_1d3:
        M = Integer.intValue(..);
        p0.Q();
        v = x1.Q(..);
        p0.q0();
        A = x1.q0(..);
      L_1e7:
        U = new ConcurrentHashMap(..);
        p0.w();
      L_1ee:
        V = new ConcurrentHashMap(..);
        p0.w();
      L_1f5:
        T = new HashMap(..);
        p0.w();
        return new j(..);
    }

    public final Object a(x1 p0, r0 p1) {
        a0.g(p0, p1);
        return a0.g(..);
        a0.f(p0, p1);
        return a0.f(..);
        a0.e(p0, p1);
        return a0.e(..);
        p0.g();
        new Object();
      L_41:
        p0.O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_ad;
        p0.H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_57:
        x1.H0(..).equals("timeOffset");
        if (if-nez(String.equals(..))) goto L_63;
      L_63:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_6d;
      L_6d:
        x1.H0(..).equals("y");
        if (if-nez(String.equals(..))) goto L_77;
      L_77:
        x1.H0(..).equals("x");
        if (if-nez(String.equals(..))) goto L_81;
      L_81:
      L_83:
        if (if-nez(0)) goto L_8d;
        new HashMap();
      L_8d:
        p0.M0(p1, new HashMap(..), x1.H0(..));
        p0.q0();
        v = x1.q0(..);
        p0.Q();
        d = x1.Q(..);
        p0.O();
        i = x1.O(..);
        p0.O();
        e = x1.O(..);
      L_ad:
        w = new HashMap(..);
        p0.w();
        return new Object(..);
        a0.d(p0, p1);
        return a0.d(..);
        RRWebInteractionEvent$InteractionType.values();
        p0.Q();
        return RRWebInteractionEvent$InteractionType.values(..);
        a0.c(p0, p1);
        return a0.c(..);
        RRWebIncrementalSnapshotEvent$IncrementalSource.values();
        x1.Q(..).Q();
        return RRWebIncrementalSnapshotEvent$IncrementalSource.values(..);
        RRWebEventType.values();
        x1.Q(..).Q();
        return RRWebEventType.values(..);
        a0.b(p0, p1);
        return a0.b(..);
        x1.Q(..).g();
        new Object();
      L_eb:
        x1.Q(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_11f;
        x1.Q(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("priority");
        if (if-nez(String.equals(..))) goto L_118;
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_111;
        if (if-nez(new HashMap(..))) goto L_10d;
        new HashMap();
      L_10d:
        x1.Q(..).M0(p1, new HashMap(..), x1.H0(..));
      L_111:
        x1.Q(..).L0();
        d = x1.L0(..);
      L_118:
        x1.Q(..).Q();
        e = x1.Q(..);
      L_11f:
        i = new HashMap(..);
        x1.Q(..).w();
        return new Object(..);
        x1.Q(..).g();
        new Object();
      L_12d:
        x1.Q(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_18a;
        x1.Q(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_143:
        x1.H0(..).equals("stack_id");
        if (if-nez(String.equals(..))) goto L_14f;
      L_14f:
        x1.H0(..).equals("timestamp");
        if (if-nez(String.equals(..))) goto L_159;
      L_159:
        x1.H0(..).equals("thread_id");
        if (if-nez(String.equals(..))) goto L_165;
      L_165:
      L_167:
        if (if-nez(new HashMap(..))) goto L_171;
        new HashMap();
      L_171:
        x1.Q(..).M0(p1, new HashMap(..), x1.H0(..));
        x1.Q(..).Q();
        e = x1.Q(..);
        x1.Q(..).L();
        d = x1.L(..);
        x1.Q(..).L0();
        i = x1.L0(..);
      L_18a:
        v = new HashMap(..);
        x1.Q(..).w();
        return new Object(..);
        new ArrayList();
        x1.Q(..).e();
      L_198:
        x1.Q(..).A();
        if (if-eqz(x1.A(..))) goto L_1bf;
        new ArrayList();
        x1.Q(..).e();
      L_1a6:
        x1.Q(..).A();
        if (if-eqz(x1.A(..))) goto L_1b8;
        x1.Q(..).Q();
        Integer.valueOf(x1.Q(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_1b8:
        x1.Q(..).p();
        new ArrayList(..).add(new ArrayList(..));
      L_1bf:
        x1.Q(..).p();
        return new ArrayList(..);
        x1.Q(..).g();
        new a();
      L_1cb:
        x1.Q(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_25f;
        x1.Q(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_1e1:
        x1.H0(..).equals("thread_metadata");
        if (if-nez(String.equals(..))) goto L_1ed;
      L_1ed:
        x1.H0(..).equals("samples");
        if (if-nez(String.equals(..))) goto L_1f9;
      L_1f9:
        x1.H0(..).equals("stacks");
        if (if-nez(String.equals(..))) goto L_205;
      L_205:
        x1.H0(..).equals("frames");
        if (if-nez(String.equals(..))) goto L_211;
      L_211:
      L_213:
        if (if-nez(new HashMap(..))) goto L_21d;
        new ConcurrentHashMap();
      L_21d:
        x1.Q(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
        new a0(8);
        x1.Q(..).G0(new ArrayList(..), new a0(..));
        if (if-eqz(x1.G0(..))) goto L_1cb;
        v = x1.G0(..);
        new a0(7);
        x1.Q(..).f0(new ArrayList(..), new a0(..));
        if (if-eqz(x1.f0(..))) goto L_1cb;
        d = x1.f0(..);
        new a0(6);
        x1.Q(..).J0(new ArrayList(..), new a0(..));
        if (if-eqz(x1.J0(..))) goto L_1cb;
        e = x1.J0(..);
        new a(27);
        x1.Q(..).f0(new ArrayList(..), new a(..));
        if (if-eqz(x1.f0(..))) goto L_1cb;
        i = x1.f0(..);
      L_25f:
        w = new ConcurrentHashMap(..);
        x1.Q(..).w();
        return new a(..);
        new Object();
        x1.Q(..).g();
      L_26d:
        x1.Q(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_367;
        x1.Q(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_283:
        x1.H0(..).equals("visibility");
        if (if-nez(String.equals(..))) goto L_290;
      L_290:
        x1.H0(..).equals("children");
        if (if-nez(String.equals(..))) goto L_29d;
      L_29d:
        x1.H0(..).equals("width");
        if (if-nez(String.equals(..))) goto L_2aa;
      L_2aa:
        x1.H0(..).equals("alpha");
        if (if-nez(String.equals(..))) goto L_2b6;
      L_2b6:
        x1.H0(..).equals(27);
        if (if-nez(String.equals(..))) goto L_2bf;
      L_2bf:
        x1.H0(..).equals("tag");
        if (if-nez(String.equals(..))) goto L_2ca;
      L_2ca:
        x1.H0(..).equals("y");
        if (if-nez(String.equals(..))) goto L_2d3;
      L_2d3:
        x1.H0(..).equals("x");
        if (if-nez(String.equals(..))) goto L_2dc;
      L_2dc:
        x1.H0(..).equals("height");
        if (if-nez(String.equals(..))) goto L_2e8;
      L_2e8:
        x1.H0(..).equals("identifier");
        if (if-nez(String.equals(..))) goto L_2f4;
      L_2f4:
        x1.H0(..).equals("rendering_system");
        if (if-nez(String.equals(..))) goto L_2fe;
      L_2fe:
      L_300:
        if (if-nez(new ConcurrentHashMap(..))) goto L_30a;
        new HashMap();
      L_30a:
        x1.Q(..).M0(new ArrayList(..), new HashMap(..), x1.H0(..));
        x1.Q(..).L0();
        M = x1.L0(..);
        x1.Q(..).f0(new ArrayList(..), new a(..));
        O = x1.f0(..);
        x1.Q(..).N();
        w = x1.N(..);
        x1.Q(..).N();
        N = x1.N(..);
        x1.Q(..).L0();
        e = x1.L0(..);
        x1.Q(..).L0();
        v = x1.L0(..);
        x1.Q(..).N();
        L = x1.N(..);
        x1.Q(..).N();
        B = x1.N(..);
        x1.Q(..).N();
        A = x1.N(..);
        x1.Q(..).L0();
        i = x1.L0(..);
        x1.Q(..).L0();
        d = x1.L0(..);
      L_367:
        x1.Q(..).w();
        P = new HashMap(..);
        return new Object(..);
        x1.Q(..).g();
      L_372:
        x1.Q(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_3ac;
        x1.Q(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("rendering_system");
        if (if-nez(String.equals(..))) goto L_3a6;
        x1.H0(..).equals("windows");
        if (if-nez(String.equals(..))) goto L_39b;
        if (if-nez(new HashMap(..))) goto L_396;
        new HashMap();
      L_396:
        x1.Q(..).M0(new ArrayList(..), new HashMap(..), x1.H0(..));
      L_39b:
        new a0(4);
        x1.Q(..).f0(new ArrayList(..), new a0(..));
      L_3a6:
        x1.Q(..).L0();
      L_3ac:
        x1.Q(..).w();
        new g0(x1.L0(..), x1.f0(..));
        i = new HashMap(..);
        return new g0(..);
        new g0(..).g();
        new Object();
      L_3c1:
        new g0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_4da;
        new g0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_3d7:
        x1.H0(..).equals("ip_address");
        if (if-nez(String.equals(..))) goto L_3e3;
      L_3e3:
        x1.H0(..).equals("email");
        if (if-nez(String.equals(..))) goto L_3ee;
      L_3ee:
        x1.H0(..).equals("name");
        if (if-nez(String.equals(..))) goto L_3f7;
      L_3f7:
        x1.H0(..).equals("data");
        if (if-nez(String.equals(..))) goto L_402;
      L_402:
        x1.H0(..).equals("geo");
        if (if-nez(String.equals(..))) goto L_40e;
      L_40e:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_418;
      L_418:
        x1.H0(..).equals("username");
        if (if-nez(String.equals(..))) goto L_424;
      L_424:
      L_426:
        if (if-nez(x1.L0(..))) goto L_430;
        new ConcurrentHashMap();
      L_430:
        new g0(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
        new g0(..).L0();
        v = x1.L0(..);
        new g0(..).L0();
        d = x1.L0(..);
        new g0(..).L0();
        w = x1.L0(..);
        new g0(..).I0();
        a.K(x1.I0(..));
        B = a.K(..);
        new g0(..).g();
        new Object();
      L_462:
        new g0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_4c1;
        new g0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_478:
        x1.H0(..).equals("country_code");
        if (if-nez(String.equals(..))) goto L_484;
      L_484:
        x1.H0(..).equals("city");
        if (if-nez(String.equals(..))) goto L_490;
      L_490:
        x1.H0(..).equals("region");
        if (if-nez(String.equals(..))) goto L_49c;
      L_49c:
      L_49e:
        if (if-nez(x1.L0(..))) goto L_4a8;
        new ConcurrentHashMap();
      L_4a8:
        new g0(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
        new g0(..).L0();
        e = x1.L0(..);
        new g0(..).L0();
        d = x1.L0(..);
        new g0(..).L0();
        i = x1.L0(..);
      L_4c1:
        v = new ConcurrentHashMap(..);
        new g0(..).w();
        A = new Object(..);
        new g0(..).L0();
        e = x1.L0(..);
        new g0(..).L0();
        i = x1.L0(..);
      L_4da:
        L = new ConcurrentHashMap(..);
        new g0(..).w();
        return new Object(..);
        new g0(..).g();
        Double.valueOf(0L, 7);
        new ArrayList();
        new HashMap();
        TransactionNameSource.CUSTOM.apiName();
        new e0(TransactionNameSource.apiName(..));
        new d4();
        new ArrayList();
        W = new ArrayList(..);
        new HashMap();
        X = new HashMap(..);
        T = "";
        U = Double.valueOf(..);
        V = x1.L0(..);
        new ArrayList(..).addAll(new ArrayList(..));
        new HashMap(..).putAll(new HashMap(..));
        new ArrayList(..).iterator();
      L_524:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_536;
        ArrayList.iterator(..).next();
        new HashMap(..).putAll(P);
      L_536:
        Y = new e0(..);
        VarHandle.storeStoreFence();
      L_53c:
        new g0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_663;
        new g0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_552:
        x1.H0(..).equals("transaction");
        if (if-nez(String.equals(..))) goto L_55e;
      L_55e:
        x1.H0(..).equals("transaction_info");
        if (if-nez(String.equals(..))) goto L_569;
      L_569:
        x1.H0(..).equals("spans");
        if (if-nez(String.equals(..))) goto L_574;
      L_574:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_57d;
      L_57d:
        x1.H0(..).equals(x1.L0(..));
        if (if-nez(String.equals(..))) goto L_587;
      L_587:
        x1.H0(..).equals("measurements");
        if (if-nez(String.equals(..))) goto L_593;
      L_593:
        x1.H0(..).equals("start_timestamp");
        if (if-nez(String.equals(..))) goto L_59f;
      L_59f:
      L_5a1:
        a.n(new d4(..), x1.H0(..), new g0(..), new ArrayList(..));
        if (if-nez(a.n(..))) goto L_53c;
        if (if-nez(x1.L0(..))) goto L_5b6;
        new ConcurrentHashMap();
      L_5b6:
        new g0(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
        new g0(..).L0();
        T = x1.L0(..);
        new g0(..).g();
      L_5c7:
        new g0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_5ee;
        new g0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).equals("source");
        if (if-nez(String.equals(..))) goto L_5e9;
        if (if-nez(x1.L0(..))) goto L_5e5;
        new ConcurrentHashMap();
      L_5e5:
        new g0(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
      L_5e9:
        new g0(..).L0();
      L_5ee:
        new e0(x1.L0(..));
        e = new ConcurrentHashMap(..);
        new g0(..).w();
        Y = new e0(..);
        new a(26);
        new g0(..).f0(new ArrayList(..), new a(..));
        if (if-eqz(x1.f0(..))) goto L_53c;
        W.addAll(x1.f0(..));
        new g0(..).N();
        if (if-eqz(x1.N(..))) goto L_53c;
        V = x1.N(..);
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_53c;
        x1.K(..).getTime();
        Double.valueOf(Date.getTime(..), "id");
        V = Double.valueOf(..);
        new g0(..).K0();
        new a(15);
        new g0(..).G0(new ArrayList(..), new a(..));
        if (if-eqz(x1.G0(..))) goto L_53c;
        new HashMap(..).putAll(x1.G0(..));
        new g0(..).N();
        if (if-eqz(x1.N(..))) goto L_53c;
        U = x1.N(..);
        p0.K(p1);
        if (if-eqz(x1.K(..))) goto L_53c;
        x1.K(..).getTime();
        Double.valueOf(Date.getTime(..), "id");
        U = Double.valueOf(..);
      L_663:
        Z = new ConcurrentHashMap(..);
        new g0(..).w();
        return new d4(..);
        new Object();
        new g0(..).g();
      L_672:
        new g0(..).O0();
        if (if-ne(x1.O0(..), JsonToken.NAME)) goto L_770;
        new g0(..).H0();
        x1.H0(..).getClass();
        x1.H0(..).hashCode();
      L_688:
        x1.H0(..).equals("stacktrace");
        if (if-nez(String.equals(..))) goto L_695;
      L_695:
        x1.H0(..).equals("current");
        if (if-nez(String.equals(..))) goto L_6a2;
      L_6a2:
        x1.H0(..).equals("crashed");
        if (if-nez(String.equals(..))) goto L_6ae;
      L_6ae:
        x1.H0(..).equals("state");
        if (if-nez(String.equals(..))) goto L_6b9;
      L_6b9:
        x1.H0(..).equals(Date.getTime(..));
        if (if-nez(String.equals(..))) goto L_6c2;
      L_6c2:
        x1.H0(..).equals("main");
        if (if-nez(String.equals(..))) goto L_6cd;
      L_6cd:
        x1.H0(..).equals("id");
        if (if-nez(String.equals(..))) goto L_6d6;
      L_6d6:
        x1.H0(..).equals("held_locks");
        if (if-nez(String.equals(..))) goto L_6e2;
      L_6e2:
        x1.H0(..).equals(15);
        if (if-nez(String.equals(..))) goto L_6ec;
      L_6ec:
        x1.H0(..).equals("daemon");
        if (if-nez(String.equals(..))) goto L_6f8;
      L_6f8:
      L_6fa:
        if (if-nez(x1.L0(..))) goto L_704;
        new ConcurrentHashMap();
      L_704:
        new g0(..).M0(new ArrayList(..), new ConcurrentHashMap(..), x1.H0(..));
        new a(28);
        new g0(..).J0(new ArrayList(..), new a(..));
        M = x1.J0(..);
        new g0(..).D();
        A = x1.D(..);
        new g0(..).D();
        w = x1.D(..);
        new g0(..).L0();
        v = x1.L0(..);
        new g0(..).L0();
        i = x1.L0(..);
        new g0(..).D();
        L = x1.D(..);
        new g0(..).F0();
        d = x1.F0(..);
        new e(12);
        new g0(..).G0(new ArrayList(..), new e(..));
        if (if-eqz(x1.G0(..))) goto L_672;
        new HashMap(x1.G0(..));
        N = new HashMap(..);
        new g0(..).d0();
        e = x1.d0(..);
        new g0(..).D();
        B = x1.D(..);
      L_770:
        O = new ConcurrentHashMap(..);
        new g0(..).w();
        return new Object(..);
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_382 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_382
package io.sentry.protocol;

public final class AppClass_382 /* orig: b */ {
    public String d;
    public String e;
    public ConcurrentHashMap i;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_27;
        p0.getClass();
        if (if-eq(b.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_27;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_27;
        return 1;
      L_27:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("version");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_3f;
        i.keySet();
        Map.keySet(..).iterator();
      L_2d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Set.iterator(..).next();
        xp5.A(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_3f:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_383 (orig: b0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_383
package io.sentry.protocol;

public final class AppClass_383 /* orig: b0 */ {
    public Boolean A;
    public Boolean B;
    public Boolean L;
    public z M;
    public Map N;
    public ConcurrentHashMap O;
    public Long d;
    public Integer e;
    public String i;
    public String v;
    public Boolean w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("id");
        p0.y(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("priority");
        p0.y(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("name");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("state");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("crashed");
        p0.x(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("current");
        p0.x(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("daemon");
        p0.x(B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("main");
        p0.x(L);
      L_75:
        if (if-eqz(M)) goto L_83;
        p0.q("stacktrace");
        p0.w(p1, M);
      L_83:
        if (if-eqz(N)) goto L_91;
        p0.q("held_locks");
        p0.w(p1, N);
      L_91:
        if (if-eqz(O)) goto L_af;
        O.keySet();
        Map.keySet(..).iterator();
      L_9d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_af;
        Set.iterator(..).next();
        xp5.A(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_af:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_384 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_384
package io.sentry.protocol;

public class AppClass_384 /* orig: c */ {
    public final ConcurrentHashMap d;
    public final AutoClosableReentrantLock e;

    public c() {
        new Object();
        new ConcurrentHashMap();
        d = new ConcurrentHashMap(..);
        new ReentrantLock();
        e = new ReentrantLock(..);
        return;
    }

    public c(c p0) {
        new Object();
        new ConcurrentHashMap();
        d = new ConcurrentHashMap(..);
        new ReentrantLock();
        e = new ReentrantLock(..);
        p0.b();
        c.b(..).iterator();
      L_19:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_380;
        Set.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_19;
        Iterator.next(..).getValue();
        Iterator.next(..).getKey();
        "app".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_8e;
        if (if-eqz(String.equals(..))) goto L_8e;
        new Object();
        B = B;
        d = d;
        w = w;
        e = e;
        A = A;
        v = v;
        i = i;
        a.K(L);
        L = a.K(..);
        O = O;
        if (if-eqz(M)) goto L_74;
        new ArrayList(M);
      L_74:
        M = new ArrayList(..);
        N = N;
        P = P;
        Q = Q;
        a.K(R);
        R = a.K(..);
        new Object(..).m(new Object(..));
      L_8e:
        new Object(..).getKey();
        "browser".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_ba;
        if (if-eqz(String.equals(..))) goto L_ba;
        new Object();
        d = d;
        e = e;
        a.K(i);
        i = a.K(..);
        new Object(..).n(new Object(..));
      L_ba:
        new Object(..).getKey();
        "device".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_179;
        if (if-eqz(String.equals(..))) goto L_179;
        new Object();
        d = d;
        e = e;
        i = i;
        v = v;
        w = w;
        A = A;
        M = M;
        N = N;
        O = O;
        P = P;
        Q = Q;
        R = R;
        S = S;
        T = T;
        U = U;
        V = V;
        W = W;
        X = X;
        Y = Y;
        Z = Z;
        a0 = a0;
        b0 = b0;
        c0 = c0;
        e0 = e0;
        g0 = g0;
        h0 = h0;
        L = L;
        if (if-eqz(B)) goto L_148;
        B.clone();
      L_148:
      L_149:
        B = new ArrayList(..);
        f0 = f0;
        if (if-eqz(d0)) goto L_15a;
        d0.clone();
      L_15a:
        d0 = TimeZone.clone(..);
        i0 = i0;
        j0 = j0;
        k0 = k0;
        l0 = l0;
        a.K(m0);
        m0 = a.K(..);
        new Object(..).o(new Object(..));
      L_179:
        new Object(..).getKey();
        "os".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_1b5;
        if (if-eqz(String.equals(..))) goto L_1b5;
        new Object();
        d = d;
        e = e;
        i = i;
        v = v;
        w = w;
        A = A;
        a.K(B);
        B = a.K(..);
        new Object(..).r(new Object(..));
      L_1b5:
        new Object(..).getKey();
        "runtime".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_1e5;
        if (if-eqz(String.equals(..))) goto L_1e5;
        new Object();
        d = d;
        e = e;
        i = i;
        a.K(v);
        v = a.K(..);
        new Object(..).t(new Object(..));
      L_1e5:
        new Object(..).getKey();
        "feedback".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_221;
        if (if-eqz(String.equals(..))) goto L_221;
        new Object();
        d = d;
        e = e;
        i = i;
        v = v;
        w = w;
        A = A;
        a.K(B);
        B = a.K(..);
        new Object(..).k(new Object(..), "feedback");
      L_221:
        new Object(..).getKey();
        "gpu".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_269;
        if (if-eqz(String.equals(..))) goto L_269;
        new Object();
        d = d;
        e = e;
        i = i;
        v = v;
        w = w;
        A = A;
        B = B;
        L = L;
        M = M;
        a.K(N);
        N = a.K(..);
        new Object(..).q(new Object(..));
      L_269:
        new Object(..).getKey();
        "trace".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_2e7;
        if (if-eqz(String.equals(..))) goto L_2e7;
        new Object();
        new ConcurrentHashMap();
        L = new ConcurrentHashMap(..);
        M = "manual";
        new ConcurrentHashMap();
        N = new ConcurrentHashMap(..);
        P = Instrumenter.SENTRY;
        d.i();
        R = d.i(..);
        S = u.e;
        d = d;
        e = e;
        i = i;
        new Object(..).a(v);
        w = w;
        A = A;
        B = B;
        a.K(L);
        if (if-eqz(a.K(..))) goto L_2c7;
        L = a.K(..);
      L_2c7:
        a.K(O);
        if (if-eqz(a.K(..))) goto L_2d1;
        O = a.K(..);
      L_2d1:
        Q = Q;
        a.K(N);
        if (if-eqz(a.K(..))) goto L_2df;
        N = a.K(..);
      L_2df:
        VarHandle.storeStoreFence();
        new Object(..).v(new Object(..));
      L_2e7:
        new Object(..).getKey();
        "profile".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_311;
        if (if-eqz(String.equals(..))) goto L_311;
        new Object();
        d = d;
        a.K(e);
        if (if-eqz(a.K(..))) goto L_30c;
        e = a.K(..);
      L_30c:
        new Object(..).k(new Object(..), "profile");
      L_311:
        new Object(..).getKey();
        "response".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_34d;
        if (if-eqz(String.equals(..))) goto L_34d;
        new Object();
        d = d;
        a.K(e);
        e = a.K(..);
        a.K(A);
        A = a.K(..);
        i = i;
        v = v;
        w = w;
        new Object(..).s(new Object(..));
      L_34d:
        new Object(..).getKey();
        "spring".equals(Map$Entry.getKey(..));
        if (if-eqz(String.equals(..))) goto L_375;
        if (if-eqz(String.equals(..))) goto L_375;
        new Object();
        d = d;
        a.K(e);
        e = a.K(..);
        new Object(..).u(new Object(..));
      L_375:
        new Object(..).getKey();
        new Object(..).k(a.K(..), Map$Entry.getKey(..));
      L_380:
        return;
    }

    public boolean a(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        d.containsKey(p0);
        return ConcurrentHashMap.containsKey(..);
    }

    public Set b() {
        d.entrySet();
        return ConcurrentHashMap.entrySet(..);
    }

    public Object c(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        d.get(p0);
        return ConcurrentHashMap.get(..);
    }

    public a d() {
        c.w(a.class, "app");
        return c.w(..);
    }

    public e e() {
        c.w(e.class, "device");
        return c.w(..);
    }

    public final boolean equals(Object p0) {
        if (if-eqz(p0)) goto L_11;
        if (if-eqz(v0)) goto L_11;
        d.equals(d);
        return ConcurrentHashMap.equals(..);
      L_11:
        return 0;
    }

    public g f() {
        c.w(g.class, "flags");
        return c.w(..);
    }

    public n g() {
        c.w(n.class, "os");
        return c.w(..);
    }

    public w h() {
        c.w(w.class, "runtime");
        return c.w(..);
    }

    public final int hashCode() {
        d.hashCode();
        return ConcurrentHashMap.hashCode(..);
    }

    public h6 i() {
        c.w(h6.class, "trace");
        return c.w(..);
    }

    public Enumeration j() {
        d.keys();
        return ConcurrentHashMap.keys(..);
    }

    public Object k(Object p0, String p1) {
        if (if-nez(p1)) goto L_4;
        return 0;
      L_4:
        if (if-nez(p0)) goto L_d;
        d.remove(p1);
        return ConcurrentHashMap.remove(..);
      L_d:
        ConcurrentHashMap.remove(..).put(p1, p0);
        return ConcurrentHashMap.put(..);
    }

    public void l(c p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        d.putAll(d);
        return;
    }

    public void m(a p0) {
        c.k(p0, "app");
        return;
    }

    public void n(b p0) {
        c.k(p0, "browser");
        return;
    }

    public void o(e p0) {
        c.k(p0, "device");
        return;
    }

    public void p(g p0) {
        c.k(p0, "flags");
        return;
    }

    public void q(j p0) {
        c.k(p0, "gpu");
        return;
    }

    public void r(n p0) {
        c.k(p0, "os");
        return;
    }

    public void s(q p0) {
        e.a();
        c.k(p0, "response");
        AutoClosableReentrantLock.a(..).close();
        return;
        AutoClosableReentrantLock.a(..).close();
        Throwable.addSuppressed(p0);
      L_18:
        throw this;
    }

    public void serialize(w2 p0, r0 p1) {
        p0.k();
        c.j();
        Collections.list(c.j(..));
        Collections.sort(Collections.list(..));
        Collections.list(..).iterator();
      L_14:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        List.iterator(..).next();
        c.c(Iterator.next(..));
        if (if-eqz(c.c(..))) goto L_14;
        p0.q(Iterator.next(..));
        p0.w(p1, c.c(..));
      L_2d:
        p0.m();
        return;
    }

    public void t(w p0) {
        c.k(p0, "runtime");
        return;
    }

    public void u(d0 p0) {
        c.k(p0, "spring");
        return;
    }

    public void v(h6 p0) {
        a.P(p0, "traceContext is required");
        c.k(p0, "trace");
        return;
    }

    public final Object w(Class p0, String p1) {
        c.c(p1);
        p0.isInstance(c.c(..));
        if (if-eqz(Class.isInstance(..))) goto L_f;
        p0.cast(c.c(..));
        return Class.cast(..);
      L_f:
        return 0;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_385 (orig: c0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_385
package io.sentry.protocol;

public final class AppClass_385 /* orig: c0 */ extends d4 {
    public String T;
    public Double U;
    public Double V;
    public ArrayList W;
    public HashMap X;
    public e0 Y;
    public ConcurrentHashMap Z;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(T)) goto L_17;
        p0.q("transaction");
        p0.z(T);
      L_17:
        p0.q("start_timestamp");
        a.o(U);
        p0.w(p1, a.o(..));
        if (if-eqz(V)) goto L_37;
        p0.q("timestamp");
        a.o(V);
        p0.w(p1, a.o(..));
      L_37:
        W.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_45;
        p0.q("spans");
        p0.w(p1, W);
      L_45:
        p0.q("type");
        p0.z("transaction");
        X.isEmpty();
        if (if-nez(HashMap.isEmpty(..))) goto L_5b;
        p0.q("measurements");
        p0.w(p1, X);
      L_5b:
        p0.q("transaction_info");
        p0.w(p1, Y);
        a.Q(this, p0, p1);
        if (if-eqz(Z)) goto L_86;
        Z.keySet();
        Map.keySet(..).iterator();
      L_74:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_86;
        Set.iterator(..).next();
        xp5.A(Z, Iterator.next(..), p0, Iterator.next(..), p1);
      L_86:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_386 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_386
package io.sentry.protocol;

public final class AppClass_386 /* orig: d */ {
    public r d;
    public List e;
    public HashMap i;

    public static d a(d p0, v5 p1) {
        new ArrayList();
        p1.getProguardUuid();
        if (if-eqz(v5.getProguardUuid(..))) goto L_1f;
        new DebugImage();
        new DebugImage(..).setType("proguard");
        p1.getProguardUuid();
        new DebugImage(..).setUuid(v5.getProguardUuid(..));
        new ArrayList(..).add(new DebugImage(..));
      L_1f:
        p1.getBundleIds();
        Set.iterator();
      L_27:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        Set.iterator(..).next();
        new DebugImage();
        new DebugImage(..).setType("jvm");
        new DebugImage(..).setDebugId(Iterator.next(..));
        new ArrayList(..).add(new DebugImage(..));
      L_44:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_61;
        if (if-nez(p0)) goto L_51;
        new Object();
      L_51:
        if (if-nez(e)) goto L_5d;
        new ArrayList(new ArrayList(..));
        e = new ArrayList(..);
        return new Object(..);
      L_5d:
        new ArrayList(..).addAll(new ArrayList(..));
        return new Object(..);
      L_61:
        return 0;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("sdk_info");
        p0.w(p1, d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("images");
        p0.w(p1, e);
      L_21:
        if (if-eqz(i)) goto L_3f;
        i.keySet();
        Map.keySet(..).iterator();
      L_2d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Set.iterator(..).next();
        xp5.z(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_3f:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_387 (orig: d0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_387
package io.sentry.protocol;

public final class AppClass_387 /* orig: d0 */ {
    public String[] d;
    public ConcurrentHashMap e;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_1a;
        p0.getClass();
        if (if-eq(d0.class, Object.getClass(..))) goto L_f;
      L_f:
        Arrays.equals(d, d);
        return Arrays.equals(..);
      L_1a:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(d);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("active_profiles");
        p0.w(p1, d);
      L_13:
        if (if-eqz(e)) goto L_31;
        e.keySet();
        Map.keySet(..).iterator();
      L_1f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Set.iterator(..).next();
        xp5.A(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_31:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_388 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_388
package io.sentry.protocol;

public final class AppClass_388 /* orig: e */ {
    public String A;
    public String[] B;
    public Float L;
    public Boolean M;
    public Boolean N;
    public Device$DeviceOrientation O;
    public Boolean P;
    public Long Q;
    public Long R;
    public Long S;
    public Boolean T;
    public Long U;
    public Long V;
    public Long W;
    public Long X;
    public Integer Y;
    public Integer Z;
    public Float a0;
    public Integer b0;
    public Date c0;
    public String d;
    public TimeZone d0;
    public String e;
    public String e0;
    public String f0;
    public String g0;
    public Float h0;
    public String i;
    public Integer i0;
    public Double j0;
    public String k0;
    public String l0;
    public ConcurrentHashMap m0;
    public String v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_15a;
        p0.getClass();
        if (if-eq(e.class, Object.getClass(..))) goto L_11;
      L_11:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_15a;
        Arrays.equals(B, B);
        if (if-eqz(Arrays.equals(..))) goto L_15a;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(M, M);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(N, N);
        if (if-eqz(a.q(..))) goto L_15a;
        if (if-ne(O, O)) goto L_15a;
        a.q(P, P);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(Q, Q);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(R, R);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(S, S);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(T, T);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(U, U);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(V, V);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(W, W);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(X, X);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(Y, Y);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(Z, Z);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(a0, a0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(b0, b0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(c0, c0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(e0, e0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(f0, f0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(g0, g0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(h0, h0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(i0, i0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(j0, j0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(k0, k0);
        if (if-eqz(a.q(..))) goto L_15a;
        a.q(l0, l0);
        if (if-eqz(a.q(..))) goto L_15a;
        return 1;
      L_15a:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        Arrays.hashCode(B);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("manufacturer");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("brand");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("family");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("model");
        p0.z(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("model_id");
        p0.z(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("archs");
        p0.w(p1, B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("battery_level");
        p0.y(L);
      L_75:
        if (if-eqz(M)) goto L_83;
        p0.q("charging");
        p0.x(M);
      L_83:
        if (if-eqz(N)) goto L_91;
        p0.q("online");
        p0.x(N);
      L_91:
        if (if-eqz(O)) goto L_9f;
        p0.q("orientation");
        p0.w(p1, O);
      L_9f:
        if (if-eqz(P)) goto L_ad;
        p0.q("simulator");
        p0.x(P);
      L_ad:
        if (if-eqz(Q)) goto L_bb;
        p0.q("memory_size");
        p0.y(Q);
      L_bb:
        if (if-eqz(R)) goto L_c9;
        p0.q("free_memory");
        p0.y(R);
      L_c9:
        if (if-eqz(S)) goto L_d7;
        p0.q("usable_memory");
        p0.y(S);
      L_d7:
        if (if-eqz(T)) goto L_e5;
        p0.q("low_memory");
        p0.x(T);
      L_e5:
        if (if-eqz(U)) goto L_f3;
        p0.q("storage_size");
        p0.y(U);
      L_f3:
        if (if-eqz(V)) goto L_101;
        p0.q("free_storage");
        p0.y(V);
      L_101:
        if (if-eqz(W)) goto L_10f;
        p0.q("external_storage_size");
        p0.y(W);
      L_10f:
        if (if-eqz(X)) goto L_11d;
        p0.q("external_free_storage");
        p0.y(X);
      L_11d:
        if (if-eqz(Y)) goto L_12b;
        p0.q("screen_width_pixels");
        p0.y(Y);
      L_12b:
        if (if-eqz(Z)) goto L_139;
        p0.q("screen_height_pixels");
        p0.y(Z);
      L_139:
        if (if-eqz(a0)) goto L_147;
        p0.q("screen_density");
        p0.y(a0);
      L_147:
        if (if-eqz(b0)) goto L_155;
        p0.q("screen_dpi");
        p0.y(b0);
      L_155:
        if (if-eqz(c0)) goto L_163;
        p0.q("boot_time");
        p0.w(p1, c0);
      L_163:
        if (if-eqz(d0)) goto L_171;
        p0.q("timezone");
        p0.w(p1, d0);
      L_171:
        if (if-eqz(e0)) goto L_17f;
        p0.q("id");
        p0.z(e0);
      L_17f:
        if (if-eqz(g0)) goto L_18d;
        p0.q("connection_type");
        p0.z(g0);
      L_18d:
        if (if-eqz(h0)) goto L_19b;
        p0.q("battery_temperature");
        p0.y(h0);
      L_19b:
        if (if-eqz(f0)) goto L_1a9;
        p0.q("locale");
        p0.z(f0);
      L_1a9:
        if (if-eqz(i0)) goto L_1b7;
        p0.q("processor_count");
        p0.y(i0);
      L_1b7:
        if (if-eqz(j0)) goto L_1c5;
        p0.q("processor_frequency");
        p0.y(j0);
      L_1c5:
        if (if-eqz(k0)) goto L_1d3;
        p0.q("cpu_description");
        p0.z(k0);
      L_1d3:
        if (if-eqz(l0)) goto L_1e1;
        p0.q("chipset");
        p0.z(l0);
      L_1e1:
        if (if-eqz(m0)) goto L_1ff;
        m0.keySet();
        Map.keySet(..).iterator();
      L_1ed:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ff;
        Set.iterator(..).next();
        xp5.A(m0, Iterator.next(..), p0, Iterator.next(..), p1);
      L_1ff:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_389 (orig: e0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_389
package io.sentry.protocol;

public final class AppClass_389 /* orig: e0 */ {
    public final String d;
    public ConcurrentHashMap e;

    public e0(String p0) {
        new Object();
        d = p0;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_11;
        p0.q("source");
        p0.w(p1, d);
      L_11:
        if (if-eqz(e)) goto L_2f;
        e.keySet();
        Map.keySet(..).iterator();
      L_1d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Set.iterator(..).next();
        xp5.A(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_2f:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_390 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_390
package io.sentry.protocol;

public final class AppClass_390 /* orig: f */ {
    public String d;
    public boolean e;
    public ConcurrentHashMap i;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-eqz(p0)) goto L_2e;
        p0.getClass();
        if (if-eq(f.class, Object.getClass(..))) goto L_e;
      L_e:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_2e;
        Boolean.valueOf(e);
        Boolean.valueOf(e);
        a.q(Boolean.valueOf(..), Boolean.valueOf(..));
        if (if-eqz(a.q(..))) goto L_2e;
      L_2c:
        return 1;
      L_2e:
        return 0;
    }

    public final int hashCode() {
        Boolean.valueOf(e);
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("flag");
        p0.z(d);
        p0.q("result");
        p0.A(e);
        if (if-eqz(i)) goto L_37;
        i.keySet();
        Map.keySet(..).iterator();
      L_25:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Set.iterator(..).next();
        xp5.A(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_37:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_391 (orig: f0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_391
package io.sentry.protocol;

public final class AppClass_391 /* orig: f0 */ {
    public i A;
    public ConcurrentHashMap B;
    public ConcurrentHashMap L;
    public String d;
    public String e;
    public String i;
    public String v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_3b;
        p0.getClass();
        if (if-eq(f0.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_3b;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_3b;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_3b;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_3b;
        return 1;
      L_3b:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v3);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("email");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("id");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("username");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("ip_address");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("name");
        p0.z(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("geo");
        A.serialize(p0, p1);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("data");
        p0.w(p1, B);
      L_67:
        if (if-eqz(L)) goto L_85;
        L.keySet();
        Map.keySet(..).iterator();
      L_73:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_85;
        Set.iterator(..).next();
        xp5.A(L, Iterator.next(..), p0, Iterator.next(..), p1);
      L_85:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_392 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_392
package io.sentry.protocol;

public final class AppClass_392 /* orig: g */ {
    public final List d;
    public ConcurrentHashMap e;

    public g(List p0) {
        new Object();
        d = p0;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_1a;
        p0.getClass();
        if (if-eq(g.class, Object.getClass(..))) goto L_f;
      L_f:
        a.q(d, d);
        return a.q(..);
      L_1a:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v0);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("values");
        p0.w(p1, d);
        if (if-eqz(e)) goto L_2d;
        e.keySet();
        Map.keySet(..).iterator();
      L_1b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Set.iterator(..).next();
        xp5.A(e, Iterator.next(..), p0, Iterator.next(..), p1);
      L_2d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_393 (orig: g0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_393
package io.sentry.protocol;

public final class AppClass_393 /* orig: g0 */ {
    public final String d;
    public final List e;
    public HashMap i;

    public g0(String p0, List p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_11;
        p0.q("rendering_system");
        p0.z(d);
      L_11:
        if (if-eqz(e)) goto L_1d;
        p0.q("windows");
        p0.w(p1, e);
      L_1d:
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
// CLASS: io.sentry.protocol.AppClass_394 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_394
package io.sentry.protocol;

public final class AppClass_394 /* orig: h */ {
    public String A;
    public AbstractMap B;
    public String d;
    public String e;
    public String i;
    public u v;
    public u w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_52;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_52;
      L_50:
        return 1;
      L_52:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v7);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("message");
        p0.z(d);
        if (if-eqz(e)) goto L_1d;
        p0.q("contact_email");
        p0.z(e);
      L_1d:
        if (if-eqz(i)) goto L_2b;
        p0.q("name");
        p0.z(i);
      L_2b:
        if (if-eqz(v)) goto L_39;
        p0.q("associated_event_id");
        u.serialize(p0, p1);
      L_39:
        if (if-eqz(w)) goto L_47;
        p0.q("replay_id");
        w.serialize(p0, p1);
      L_47:
        if (if-eqz(A)) goto L_55;
        p0.q("url");
        p0.z(A);
      L_55:
        if (if-eqz(B)) goto L_7a;
        B.keySet();
        Map.keySet(..).iterator();
      L_61:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7a;
        Set.iterator(..).next();
        B.get(Iterator.next(..));
        p0.q(Iterator.next(..));
        p0.w(p1, Map.get(..));
      L_7a:
        p0.m();
        return;
    }

    public final String toString() {
        new StringBuilder("Feedback{message='");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append("', contactEmail='");
        new StringBuilder(..).append(e);
        new StringBuilder(..).append("', name='");
        new StringBuilder(..).append(i);
        new StringBuilder(..).append("', associatedEventId=");
        new StringBuilder(..).append(v);
        new StringBuilder(..).append(", replayId=");
        new StringBuilder(..).append(w);
        new StringBuilder(..).append(", url='");
        new StringBuilder(..).append(A);
        new StringBuilder(..).append("', unknown=");
        new StringBuilder(..).append(B);
        new StringBuilder(..).append(125);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_395 (orig: h0)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_395
package io.sentry.protocol;

public final class AppClass_395 /* orig: h0 */ {
    public Double A;
    public Double B;
    public Double L;
    public String M;
    public Double N;
    public List O;
    public HashMap P;
    public String d;
    public String e;
    public String i;
    public String v;
    public Double w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("rendering_system");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("type");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("identifier");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("tag");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("width");
        p0.y(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("height");
        p0.y(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("x");
        p0.y(B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("y");
        p0.y(L);
      L_75:
        if (if-eqz(M)) goto L_83;
        p0.q("visibility");
        p0.z(M);
      L_83:
        if (if-eqz(N)) goto L_91;
        p0.q("alpha");
        p0.y(N);
      L_91:
        if (if-eqz(O)) goto L_a5;
        O.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_a5;
        p0.q("children");
        p0.w(p1, O);
      L_a5:
        if (if-eqz(P)) goto L_c3;
        P.keySet();
        Map.keySet(..).iterator();
      L_b1:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c3;
        Set.iterator(..).next();
        xp5.z(P, Iterator.next(..), p0, Iterator.next(..), p1);
      L_c3:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_396 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_396
package io.sentry.protocol;

public final class AppClass_396 /* orig: i */ {
    public String d;
    public String e;
    public String i;
    public ConcurrentHashMap v;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("city");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("country_code");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("region");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_4d;
        Map.keySet();
        Map.keySet(..).iterator();
      L_3b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4d;
        Set.iterator(..).next();
        xp5.A(v, Iterator.next(..), p0, Iterator.next(..), p1);
      L_4d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_397 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_397
package io.sentry.protocol;

public final class AppClass_397 /* orig: j */ {
    public String A;
    public Boolean B;
    public String L;
    public String M;
    public ConcurrentHashMap N;
    public String d;
    public Integer e;
    public String i;
    public String v;
    public Integer w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_6d;
        p0.getClass();
        if (if-eq(j.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_6d;
        a.q(M, M);
        if (if-eqz(a.q(..))) goto L_6d;
        return 1;
      L_6d:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v9);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("id");
        p0.y(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("vendor_id");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("vendor_name");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("memory_size");
        p0.y(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("api_type");
        p0.z(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("multi_threaded_rendering");
        p0.x(B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("version");
        p0.z(L);
      L_75:
        if (if-eqz(M)) goto L_83;
        p0.q("npot_support");
        p0.z(M);
      L_83:
        if (if-eqz(N)) goto L_a1;
        N.keySet();
        Map.keySet(..).iterator();
      L_8f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a1;
        Set.iterator(..).next();
        xp5.A(N, Iterator.next(..), p0, Iterator.next(..), p1);
      L_a1:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_398 (orig: k)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_398
package io.sentry.protocol;

public final class AppClass_398 /* orig: k */ {
    public final Number d;
    public final String e;
    public ConcurrentHashMap i;

    public k(Number p0, String p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("value");
        p0.y(d);
        if (if-eqz(e)) goto L_1b;
        p0.q("unit");
        p0.z(e);
      L_1b:
        if (if-eqz(i)) goto L_39;
        i.keySet();
        Map.keySet(..).iterator();
      L_27:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        Set.iterator(..).next();
        xp5.A(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_39:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_399 (orig: l)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_399
package io.sentry.protocol;

public final class AppClass_399 /* orig: l */ {
    public ConcurrentHashMap A;
    public Boolean B;
    public Integer L;
    public Integer M;
    public Boolean N;
    public HashMap O;
    public String d;
    public String e;
    public String i;
    public Boolean v;
    public AbstractMap w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("type");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("description");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("help_link");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("handled");
        p0.x(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("meta");
        p0.w(p1, w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("data");
        p0.w(p1, A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("synthetic");
        p0.x(B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("exception_id");
        p0.w(p1, L);
      L_75:
        if (if-eqz(M)) goto L_83;
        p0.q("parent_id");
        p0.w(p1, M);
      L_83:
        if (if-eqz(N)) goto L_91;
        p0.q("is_exception_group");
        p0.x(N);
      L_91:
        if (if-eqz(O)) goto L_af;
        O.keySet();
        Map.keySet(..).iterator();
      L_9d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_af;
        Set.iterator(..).next();
        xp5.z(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_af:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_400 (orig: m)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_400
package io.sentry.protocol;

public final class AppClass_400 /* orig: m */ {
    public String d;
    public String e;
    public List i;
    public ConcurrentHashMap v;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("formatted");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("message");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_35;
        i.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_35;
        p0.q("params");
        p0.w(p1, i);
      L_35:
        if (if-eqz(v)) goto L_53;
        Map.keySet();
        Map.keySet(..).iterator();
      L_41:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_53;
        Set.iterator(..).next();
        xp5.A(v, Iterator.next(..), p0, Iterator.next(..), p1);
      L_53:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_401 (orig: n)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_401
package io.sentry.protocol;

public final class AppClass_401 /* orig: n */ {
    public Boolean A;
    public ConcurrentHashMap B;
    public String d;
    public String e;
    public String i;
    public String v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_4f;
        p0.getClass();
        if (if-eq(n.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_4f;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_4f;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_4f;
        a.q(v, v);
        if (if-eqz(a.q(..))) goto L_4f;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_4f;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_4f;
        return 1;
      L_4f:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v6);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("version");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("raw_description");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("build");
        p0.z(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("kernel_version");
        p0.z(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("rooted");
        p0.x(A);
      L_59:
        if (if-eqz(B)) goto L_77;
        B.keySet();
        Map.keySet(..).iterator();
      L_65:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_77;
        Set.iterator(..).next();
        xp5.A(B, Iterator.next(..), p0, Iterator.next(..), p1);
      L_77:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_402 (orig: o)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_402
package io.sentry.protocol;

public final class AppClass_402 /* orig: o */ {
    public ConcurrentHashMap A;
    public ConcurrentHashMap B;
    public Long L;
    public ConcurrentHashMap M;
    public String N;
    public String O;
    public ConcurrentHashMap P;
    public String d;
    public String e;
    public String i;
    public Object v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-eqz(p0)) goto L_6c;
        p0.getClass();
        if (if-eq(o.class, Object.getClass(..))) goto L_e;
      L_e:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(e, e);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(w, w);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(A, A);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(N, N);
        if (if-eqz(a.q(..))) goto L_6c;
        a.q(O, O);
        if (if-eqz(a.q(..))) goto L_6c;
      L_6a:
        return 1;
      L_6c:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v9);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("url");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("method");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("query_string");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("data");
        p0.w(p1, v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("cookies");
        p0.z(w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("headers");
        p0.w(p1, A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("env");
        p0.w(p1, B);
      L_67:
        if (if-eqz(M)) goto L_75;
        p0.q("other");
        p0.w(p1, M);
      L_75:
        if (if-eqz(N)) goto L_83;
        p0.q("fragment");
        p0.w(p1, N);
      L_83:
        if (if-eqz(L)) goto L_91;
        p0.q("body_size");
        p0.w(p1, L);
      L_91:
        if (if-eqz(O)) goto L_9f;
        p0.q("api_target");
        p0.w(p1, O);
      L_9f:
        if (if-eqz(P)) goto L_bd;
        P.keySet();
        Map.keySet(..).iterator();
      L_ab:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bd;
        Set.iterator(..).next();
        xp5.A(P, Iterator.next(..), p0, Iterator.next(..), p1);
      L_bd:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_403 (orig: p)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_403
package io.sentry.protocol;

public abstract class AppClass_403 /* orig: p */ {
}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_404 (orig: q)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_404
package io.sentry.protocol;

public final class AppClass_404 /* orig: q */ {
    public ConcurrentHashMap A;
    public String d;
    public ConcurrentHashMap e;
    public Integer i;
    public Long v;
    public Object w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("cookies");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("headers");
        p0.w(p1, e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("status_code");
        p0.w(p1, i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("body_size");
        p0.w(p1, v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("data");
        p0.w(p1, w);
      L_4b:
        if (if-eqz(A)) goto L_69;
        A.keySet();
        Map.keySet(..).iterator();
      L_57:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_69;
        Set.iterator(..).next();
        xp5.A(A, Iterator.next(..), p0, Iterator.next(..), p1);
      L_69:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_405 (orig: r)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_405
package io.sentry.protocol;

public final class AppClass_405 /* orig: r */ {
    public String d;
    public Integer e;
    public Integer i;
    public Integer v;
    public HashMap w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("sdk_name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("version_major");
        p0.y(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("version_minor");
        p0.y(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("version_patchlevel");
        p0.y(v);
      L_3d:
        if (if-eqz(w)) goto L_5b;
        w.keySet();
        Map.keySet(..).iterator();
      L_49:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b;
        Set.iterator(..).next();
        xp5.z(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_5b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_406 (orig: s)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_406
package io.sentry.protocol;

public final class AppClass_406 /* orig: s */ {
    public String d;
    public String e;
    public CopyOnWriteArraySet i;
    public CopyOnWriteArraySet v;
    public HashMap w;

    public s(String p0, String p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final String a() {
        return d;
    }

    public final String b() {
        return e;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_27;
        p0.getClass();
        if (if-eq(s.class, Object.getClass(..))) goto L_10;
      L_10:
        d.equals(d);
        if (if-eqz(String.equals(..))) goto L_27;
        e.equals(e);
        if (if-eqz(String.equals(..))) goto L_27;
        return 1;
      L_27:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v1);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("name");
        p0.z(d);
        p0.q("version");
        p0.z(e);
        if (if-eqz(i)) goto L_1e;
      L_1e:
        x4.d();
      L_24:
        if (if-eqz(v)) goto L_29;
      L_29:
        x4.d();
      L_2f:
        b.isEmpty();
        if (if-nez(Set.isEmpty(..))) goto L_3d;
        p0.q("packages");
        p0.w(p1, b);
      L_3d:
        a.isEmpty();
        if (if-nez(Set.isEmpty(..))) goto L_4b;
        p0.q("integrations");
        p0.w(p1, a);
      L_4b:
        if (if-eqz(w)) goto L_69;
        w.keySet();
        Map.keySet(..).iterator();
      L_57:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_69;
        Set.iterator(..).next();
        xp5.z(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_69:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_407 (orig: t)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_407
package io.sentry.protocol;

public final class AppClass_407 /* orig: t */ {
    public l A;
    public HashMap B;
    public String d;
    public String e;
    public String i;
    public Long v;
    public z w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("type");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("value");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("module");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("thread_id");
        p0.y(v);
      L_3d:
        if (if-eqz(w)) goto L_4b;
        p0.q("stacktrace");
        p0.w(p1, w);
      L_4b:
        if (if-eqz(A)) goto L_59;
        p0.q("mechanism");
        p0.w(p1, A);
      L_59:
        if (if-eqz(B)) goto L_77;
        B.keySet();
        Map.keySet(..).iterator();
      L_65:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_77;
        Set.iterator(..).next();
        xp5.z(B, Iterator.next(..), p0, Iterator.next(..), p1);
      L_77:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_408 (orig: u)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_408
package io.sentry.protocol;

public final class AppClass_408 /* orig: u */ {
    public static final u e;
    public final e d;

    static <clinit>() {
        String.replace("-", "");
        new u(String.replace(..));
        e = new u(..);
        return;
    }

    public u() {
        new Object();
        new l(21);
        new e(new l(..));
        d = new e(..);
        return;
    }

    public u(String p0) {
        new Object();
        p0.equals("0000-0000");
        if (if-eqz(String.equals(..))) goto L_e;
      L_e:
      L_f:
        p0.length();
        if (if-eq(String.length(..), 32)) goto L_2b;
        p0.length();
        if (if-ne(String.length(..), 36)) goto L_20;
      L_20:
        String.concat(p0);
        ra0.j(String.concat(..));
        throw 0;
      L_2b:
        p0.length();
        if (if-ne(String.length(..), 36)) goto L_44;
        new j6(2);
        e = p0;
        VarHandle.storeStoreFence();
        new e(new j6(..));
        d = new e(..);
        return;
      L_44:
        new j6(3);
        e = p0;
        VarHandle.storeStoreFence();
        new e(new j6(..));
        d = new e(..);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_24;
        p0.getClass();
        if (if-eq(u.class, Object.getClass(..))) goto L_f;
      L_f:
        d.a();
        d.a();
        e.a(..).equals(e.a(..));
        return String.equals(..);
      L_24:
        return 0;
    }

    public final int hashCode() {
        d.a();
        e.a(..).hashCode();
        return String.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        u.toString();
        p0.z(u.toString(..));
        return;
    }

    public final String toString() {
        d.a();
        return e.a(..);
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_409 (orig: v)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_409
package io.sentry.protocol;

public final class AppClass_409 /* orig: v */ {
    public final String d;
    public final String e;
    public HashMap i;

    public v(String p0, String p1) {
        new Object();
        d = p0;
        e = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_27;
        p0.getClass();
        if (if-eq(v.class, Object.getClass(..))) goto L_10;
      L_10:
        Objects.equals(d, d);
        if (if-eqz(Objects.equals(..))) goto L_27;
        Objects.equals(e, e);
        if (if-eqz(Objects.equals(..))) goto L_27;
        return 1;
      L_27:
        return 0;
    }

    public final int hashCode() {
        Objects.hash(v1);
        return Objects.hash(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("name");
        p0.z(d);
        p0.q("version");
        p0.z(e);
        if (if-eqz(i)) goto L_37;
        i.keySet();
        Map.keySet(..).iterator();
      L_25:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Set.iterator(..).next();
        xp5.z(i, Iterator.next(..), p0, Iterator.next(..), p1);
      L_37:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_410 (orig: w)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_410
package io.sentry.protocol;

public final class AppClass_410 /* orig: w */ {
    public String d;
    public String e;
    public String i;
    public ConcurrentHashMap v;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.z(d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("version");
        p0.z(e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("raw_description");
        p0.z(i);
      L_2f:
        if (if-eqz(v)) goto L_4d;
        Map.keySet();
        Map.keySet(..).iterator();
      L_3b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4d;
        Set.iterator(..).next();
        xp5.A(v, Iterator.next(..), p0, Iterator.next(..), p1);
      L_4d:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_411 (orig: x)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_411
package io.sentry.protocol;

public final class AppClass_411 /* orig: x */ {
    public String A;
    public String B;
    public SpanStatus L;
    public String M;
    public Map N;
    public Map O;
    public Map P;
    public ConcurrentHashMap Q;
    public Double d;
    public Double e;
    public u i;
    public k6 v;
    public k6 w;

    public x(Double p0, Double p1, u p2, k6 p3, k6 p4, String p5, String p6, SpanStatus p7, String p8, Map p9, Map p10, Map p11) {
        new Object();
        d = p0;
        e = p1;
        i = p2;
        v = p3;
        w = p4;
        A = p5;
        B = p6;
        L = p7;
        M = p8;
        N = p9;
        P = p10;
        O = p11;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("start_timestamp");
        d.doubleValue();
        BigDecimal.valueOf(Double.doubleValue(..), v7);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        p0.w(p1, BigDecimal.setScale(..));
        if (if-eqz(e)) goto L_42;
        p0.q("timestamp");
        e.doubleValue();
        BigDecimal.valueOf(Double.doubleValue(..), v10);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        p0.w(p1, BigDecimal.setScale(..));
      L_42:
        p0.q("trace_id");
        p0.w(p1, i);
        p0.q("span_id");
        p0.w(p1, v);
        if (if-eqz(w)) goto L_60;
        p0.q("parent_span_id");
        p0.w(p1, w);
      L_60:
        p0.q("op");
        p0.z(A);
        if (if-eqz(B)) goto L_74;
        p0.q("description");
        p0.z(B);
      L_74:
        if (if-eqz(L)) goto L_7e;
        p0.q("status");
        p0.w(p1, L);
      L_7e:
        if (if-eqz(M)) goto L_88;
        p0.q("origin");
        p0.w(p1, M);
      L_88:
        N.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_96;
        p0.q("tags");
        p0.w(p1, N);
      L_96:
        if (if-eqz(O)) goto L_a4;
        p0.q("data");
        p0.w(p1, O);
      L_a4:
        P.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_b2;
        p0.q("measurements");
        p0.w(p1, P);
      L_b2:
        if (if-eqz(Q)) goto L_d0;
        Q.keySet();
        Map.keySet(..).iterator();
      L_be:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d0;
        Set.iterator(..).next();
        xp5.A(Q, Iterator.next(..), p0, Iterator.next(..), p1);
      L_d0:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_412 (orig: y)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_412
package io.sentry.protocol;

public final class AppClass_412 /* orig: y */ {
    public String A;
    public Integer B;
    public Integer L;
    public String M;
    public String N;
    public Boolean O;
    public String P;
    public Boolean Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public ConcurrentHashMap X;
    public String Y;
    public y4 Z;
    public List d;
    public List e;
    public Map i;
    public String v;
    public String w;

    public final boolean equals(Object p0) {
        if (if-eqz(p0)) goto L_ec;
        p0.getClass();
        if (if-eq(y.class, Object.getClass(..))) goto L_c;
      L_c:
        Objects.equals(d, d);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(e, e);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(i, i);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(v, v);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(w, w);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(A, A);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(B, B);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(L, L);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(M, M);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(N, N);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(O, O);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(P, P);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(Q, Q);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(R, R);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(S, S);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(T, T);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(U, U);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(V, V);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(W, W);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(X, X);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(Y, Y);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        Objects.equals(Z, Z);
        if (if-eqz(Objects.equals(..))) goto L_ec;
        return 1;
      L_ec:
        return 0;
    }

    public final int hashCode() {
        Objects.hash(v0);
        return Objects.hash(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(v)) goto L_13;
        p0.q("filename");
        p0.z(v);
      L_13:
        if (if-eqz(w)) goto L_21;
        p0.q("function");
        p0.z(w);
      L_21:
        if (if-eqz(A)) goto L_2f;
        p0.q("module");
        p0.z(A);
      L_2f:
        if (if-eqz(B)) goto L_3d;
        p0.q("lineno");
        p0.y(B);
      L_3d:
        if (if-eqz(L)) goto L_4b;
        p0.q("colno");
        p0.y(L);
      L_4b:
        if (if-eqz(M)) goto L_59;
        p0.q("abs_path");
        p0.z(M);
      L_59:
        if (if-eqz(N)) goto L_67;
        p0.q("context_line");
        p0.z(N);
      L_67:
        if (if-eqz(O)) goto L_75;
        p0.q("in_app");
        p0.x(O);
      L_75:
        if (if-eqz(P)) goto L_83;
        p0.q("package");
        p0.z(P);
      L_83:
        if (if-eqz(Q)) goto L_91;
        p0.q("native");
        p0.x(Q);
      L_91:
        if (if-eqz(R)) goto L_9f;
        p0.q("platform");
        p0.z(R);
      L_9f:
        if (if-eqz(S)) goto L_ad;
        p0.q("image_addr");
        p0.z(S);
      L_ad:
        if (if-eqz(T)) goto L_bb;
        p0.q("symbol_addr");
        p0.z(T);
      L_bb:
        if (if-eqz(U)) goto L_c9;
        p0.q("instruction_addr");
        p0.z(U);
      L_c9:
        if (if-eqz(V)) goto L_d7;
        p0.q("addr_mode");
        p0.z(V);
      L_d7:
        if (if-eqz(Y)) goto L_e5;
        p0.q("raw_function");
        p0.z(Y);
      L_e5:
        if (if-eqz(W)) goto L_f3;
        p0.q("symbol");
        p0.z(W);
      L_f3:
        if (if-eqz(Z)) goto L_101;
        p0.q("lock");
        p0.w(p1, Z);
      L_101:
        if (if-eqz(d)) goto L_115;
        d.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_115;
        p0.q("pre_context");
        p0.w(p1, d);
      L_115:
        if (if-eqz(e)) goto L_129;
        e.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_129;
        p0.q("post_context");
        p0.w(p1, e);
      L_129:
        if (if-eqz(i)) goto L_13d;
        i.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_13d;
        p0.q("vars");
        p0.w(p1, i);
      L_13d:
        if (if-eqz(X)) goto L_15b;
        X.keySet();
        Map.keySet(..).iterator();
      L_149:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_15b;
        Set.iterator(..).next();
        xp5.A(X, Iterator.next(..), p0, Iterator.next(..), p1);
      L_15b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.AppClass_413 (orig: z)
// ============================================================
// Original DEX symbol: io.sentry.protocol.AppClass_413
package io.sentry.protocol;

public final class AppClass_413 /* orig: z */ {
    public List d;
    public AbstractMap e;
    public Boolean i;
    public SentryStackTrace$InstructionAddressAdjustment v;
    public ConcurrentHashMap w;

    public z(List p0) {
        new Object();
        d = p0;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("frames");
        p0.w(p1, d);
      L_13:
        if (if-eqz(e)) goto L_21;
        p0.q("registers");
        p0.w(p1, e);
      L_21:
        if (if-eqz(i)) goto L_2f;
        p0.q("snapshot");
        p0.x(i);
      L_2f:
        if (if-eqz(v)) goto L_3d;
        p0.q("instruction_addr_adjustment");
        p0.w(p1, v);
      L_3d:
        if (if-eqz(w)) goto L_5b;
        w.keySet();
        Map.keySet(..).iterator();
      L_49:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b;
        Set.iterator(..).next();
        xp5.A(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_5b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.Device$DeviceOrientation
// ============================================================
package io.sentry.protocol;

public final class Device$DeviceOrientation extends Enum {
    private static final Device$DeviceOrientation[] $VALUES;
    public static final Device$DeviceOrientation LANDSCAPE;
    public static final Device$DeviceOrientation PORTRAIT;

    private static Device$DeviceOrientation[] $values() {
        return v0;
    }

    static <clinit>() {
        new Device$DeviceOrientation("PORTRAIT", 0);
        PORTRAIT = new Device$DeviceOrientation(..);
        new Device$DeviceOrientation("LANDSCAPE", 1);
        LANDSCAPE = new Device$DeviceOrientation(..);
        Device$DeviceOrientation.$values();
        $VALUES = Device$DeviceOrientation.$values(..);
        return;
    }

    private Device$DeviceOrientation(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static Device$DeviceOrientation valueOf(String p0) {
        Enum.valueOf(Device$DeviceOrientation.class, p0);
        return Enum.valueOf(..);
    }

    public static Device$DeviceOrientation[] values() {
        Device$DeviceOrientation.$VALUES.clone();
        return Device$DeviceOrientation[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Object.toString();
        Object.toString(..).toLowerCase(Locale.ROOT);
        p0.z(String.toLowerCase(..));
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.SentryStackTrace$InstructionAddressAdjustment
// ============================================================
package io.sentry.protocol;

public final class SentryStackTrace$InstructionAddressAdjustment extends Enum {
    private static final SentryStackTrace$InstructionAddressAdjustment[] $VALUES;
    public static final SentryStackTrace$InstructionAddressAdjustment ALL;
    public static final SentryStackTrace$InstructionAddressAdjustment ALL_BUT_FIRST;
    public static final SentryStackTrace$InstructionAddressAdjustment AUTO;
    public static final SentryStackTrace$InstructionAddressAdjustment NONE;

    private static SentryStackTrace$InstructionAddressAdjustment[] $values() {
        return v0;
    }

    static <clinit>() {
        new SentryStackTrace$InstructionAddressAdjustment("AUTO", 0);
        AUTO = new SentryStackTrace$InstructionAddressAdjustment(..);
        new SentryStackTrace$InstructionAddressAdjustment("ALL", 1);
        ALL = new SentryStackTrace$InstructionAddressAdjustment(..);
        new SentryStackTrace$InstructionAddressAdjustment("ALL_BUT_FIRST", 2);
        ALL_BUT_FIRST = new SentryStackTrace$InstructionAddressAdjustment(..);
        new SentryStackTrace$InstructionAddressAdjustment("NONE", 3);
        NONE = new SentryStackTrace$InstructionAddressAdjustment(..);
        SentryStackTrace$InstructionAddressAdjustment.$values();
        $VALUES = SentryStackTrace$InstructionAddressAdjustment.$values(..);
        return;
    }

    private SentryStackTrace$InstructionAddressAdjustment(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static SentryStackTrace$InstructionAddressAdjustment valueOf(String p0) {
        Enum.valueOf(SentryStackTrace$InstructionAddressAdjustment.class, p0);
        return Enum.valueOf(..);
    }

    public static SentryStackTrace$InstructionAddressAdjustment[] values() {
        SentryStackTrace$InstructionAddressAdjustment[].clone();
        return SentryStackTrace$InstructionAddressAdjustment[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Object.toString();
        Object.toString(..).toLowerCase(Locale.ROOT);
        p0.z(String.toLowerCase(..));
        return;
    }

}

