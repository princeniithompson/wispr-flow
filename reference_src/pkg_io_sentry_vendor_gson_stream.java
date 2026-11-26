// Package bundle: io.sentry.vendor.gson.stream (4 classes)

// ============================================================
// CLASS: io.sentry.vendor.gson.stream.JsonToken
// ============================================================
package io.sentry.vendor.gson.stream;

public final class JsonToken extends Enum {
    private static final JsonToken[] $VALUES;
    public static final JsonToken BEGIN_ARRAY;
    public static final JsonToken BEGIN_OBJECT;
    public static final JsonToken BOOLEAN;
    public static final JsonToken END_ARRAY;
    public static final JsonToken END_DOCUMENT;
    public static final JsonToken END_OBJECT;
    public static final JsonToken NAME;
    public static final JsonToken NULL;
    public static final JsonToken NUMBER;
    public static final JsonToken STRING;

    private static JsonToken[] $values() {
        return v0;
    }

    static <clinit>() {
        new JsonToken("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = new JsonToken(..);
        new JsonToken("END_ARRAY", 1);
        END_ARRAY = new JsonToken(..);
        new JsonToken("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = new JsonToken(..);
        new JsonToken("END_OBJECT", 3);
        END_OBJECT = new JsonToken(..);
        new JsonToken("NAME", 4);
        NAME = new JsonToken(..);
        new JsonToken("STRING", 5);
        STRING = new JsonToken(..);
        new JsonToken("NUMBER", 6);
        NUMBER = new JsonToken(..);
        new JsonToken("BOOLEAN", 7);
        BOOLEAN = new JsonToken(..);
        new JsonToken("NULL", 8);
        NULL = new JsonToken(..);
        new JsonToken("END_DOCUMENT", 9);
        END_DOCUMENT = new JsonToken(..);
        JsonToken.$values();
        $VALUES = JsonToken.$values(..);
        return;
    }

    private JsonToken(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static JsonToken valueOf(String p0) {
        Enum.valueOf(JsonToken.class, p0);
        return Enum.valueOf(..);
    }

    public static JsonToken[] values() {
        JsonToken.$VALUES.clone();
        return JsonToken[].clone(..);
    }

}


// ============================================================
// CLASS: io.sentry.vendor.gson.stream.MalformedJsonException
// ============================================================
package io.sentry.vendor.gson.stream;

public final class MalformedJsonException extends IOException {
    private static final long serialVersionUID = 1L;

}


// ============================================================
// CLASS: io.sentry.vendor.gson.stream.AppClass_464 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.vendor.gson.stream.AppClass_464
package io.sentry.vendor.gson.stream;

public final class AppClass_464 /* orig: a */ {
    public int A;
    public int B;
    public int L;
    public long M;
    public int N;
    public String O;
    public int[] P;
    public int Q;
    public String[] R;
    public int[] S;
    public final Reader d;
    public boolean e;
    public final char[] i;
    public int v;
    public int w;

    public a(Reader p0) {
        new Object();
        e = 0;
        i = 1024;
        v = 0;
        w = 0;
        A = 0;
        B = 0;
        L = 0;
        P = v2;
        Q = 1;
        R = 0;
        S = 0;
        d = p0;
        return;
    }

    public final void A() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 4)) goto L_1f;
        Q = 4;
        L = 0;
        return;
      L_1f:
        new StringBuilder("Expected END_ARRAY but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return;
    }

    public final void D() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 2)) goto L_23;
        Q = v2;
        L = 0;
        return;
      L_23:
        new StringBuilder("Expected END_OBJECT but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return;
    }

    public final int F0(boolean p0) {
      L_4:
        if (if-ne(v, w)) goto L_27;
        v = v;
        a.K(1);
        if (if-nez(a.K(..))) goto L_23;
        if (if-nez(p0)) goto L_13;
        return -1;
      L_13:
        -1.O();
        "End of input".concat(a.O(..));
        new EOFException(String.concat(..));
        throw new EOFException(..);
      L_23:
      L_27:
        if (if-ne(v5, 10)) goto L_3a;
        A = A;
        B = v3;
      L_3a:
        if (if-eq(v5, 32)) goto L_d6;
        if (if-eq(v5, 13)) goto L_d6;
        if (if-ne(v5, 9)) goto L_48;
      L_48:
        if (if-ne(v5, 47)) goto L_c1;
        v = v3;
        if (if-ne(v3, w)) goto L_5f;
        v = A;
        String.concat(..).K(2);
        v = v;
        if (if-nez(a.K(..))) goto L_5f;
      L_5f:
        String.concat(..).p();
        if (if-eq(v, 42)) goto L_79;
        if (if-eq(v, 47)) goto L_6d;
      L_6c:
        return v5;
      L_6d:
        v = v;
        String.concat(..).O0();
      L_79:
        v = v;
      L_7d:
        if (if-le(v, w)) goto L_92;
        String.concat(..).K(2);
        if (if-eqz(a.K(..))) goto L_8b;
      L_8b:
        String.concat(..).P0("Unterminated comment");
        throw 0;
      L_92:
        if (if-ne(w, 10)) goto L_a2;
        A = A;
        B = v;
      L_a2:
      L_a3:
        if (if-ge(0, 2)) goto L_bb;
        "*/".charAt(0);
        if (if-eq(v, String.charAt(..))) goto L_b8;
      L_b2:
        v = v;
      L_b8:
      L_bb:
      L_c1:
        if (if-ne(v5, 35)) goto L_d3;
        v = String.charAt(..);
        0.p();
        0.O0();
      L_d3:
        v = String.charAt(..);
        return v5;
      L_d6:
    }

    public final void G0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 7)) goto L_1b;
        L = 0;
        return;
      L_1b:
        new StringBuilder("Expected null but was ");
        Q.K0();
        new StringBuilder(..).append(a.K0(..));
        Q.O();
        l.k(new StringBuilder(..), a.O(..));
        return;
    }

    public final String H0(char p0) {
      L_2:
      L_6:
      L_8:
        if (if-ge(v, w)) goto L_5b;
        if (if-ne(v, p0)) goto L_29;
        v = v8;
        if (if-nez(0)) goto L_21;
        new String(i, v, v8);
        return new String(..);
      L_21:
        0.append(i, v, v8);
        0.toString();
        return StringBuilder.toString(..);
      L_29:
        if (if-ne(v, 92)) goto L_4e;
        v = v8;
        if (if-nez(0)) goto L_3f;
        Math.max(v8, 16);
        new StringBuilder(Math.max(..));
      L_3f:
        new StringBuilder(..).append(i, v, v);
        StringBuilder.toString(..).M0();
        new StringBuilder(..).append(a.M0(..));
      L_4e:
        if (if-ne(v, 10)) goto L_59;
        A = A;
        B = v8;
      L_59:
      L_5b:
        if (if-nez(new StringBuilder(..))) goto L_6b;
        Math.max(new StringBuilder(..), 10);
        new StringBuilder(Math.max(..));
      L_6b:
        new StringBuilder(..).append(i, w, new StringBuilder(..));
        v = v8;
        StringBuilder.toString(..).K(1);
        if (if-eqz(a.K(..))) goto L_79;
      L_79:
        StringBuilder.toString(..).P0("Unterminated string");
        throw 0;
    }

    public final String I0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 10)) goto L_11;
        a.J0();
      L_11:
        if (if-ne(a.J0(..), 8)) goto L_1c;
        a.H0(39);
      L_1c:
        if (if-ne(a.H0(..), 9)) goto L_27;
        a.H0(34);
      L_27:
        if (if-ne(a.H0(..), 11)) goto L_31;
        O = 0;
      L_31:
        if (if-ne(O, 15)) goto L_3c;
        Long.toString(M, 15);
      L_3c:
        if (if-ne(Long.toString(..), 16)) goto L_62;
        new String(i, v, N);
        v = v;
      L_52:
        L = 0;
        return new String(..);
      L_62:
        new StringBuilder("Expected a string but was ");
        Q.K0();
        new StringBuilder(..).append(a.K0(..));
        Q.O();
        l.k(new StringBuilder(..), a.O(..));
        return N;
    }

    public final String J0() {
      L_2:
      L_3:
        if (if-ge(v, w)) goto L_4c;
        if (if-eq(v, 9)) goto L_58;
        if (if-eq(v, 10)) goto L_58;
        if (if-eq(v, 12)) goto L_58;
        if (if-eq(v, 13)) goto L_58;
        if (if-eq(v, 32)) goto L_58;
        if (if-eq(v, 35)) goto L_48;
        if (if-eq(v, 44)) goto L_58;
        if (if-eq(v, 47)) goto L_48;
        if (if-eq(v, 61)) goto L_48;
        if (if-eq(v, 123)) goto L_58;
        if (if-eq(v, 125)) goto L_58;
        if (if-eq(v, 58)) goto L_58;
        if (if-eq(v, 59)) goto L_48;
      L_48:
        a.p();
      L_4c:
        if (if-ge(0, v)) goto L_5a;
        a.K(v);
        if (if-eqz(a.K(..))) goto L_58;
      L_58:
      L_5a:
        if (if-nez(0)) goto L_67;
        Math.max(0, 16);
        new StringBuilder(Math.max(..));
      L_67:
        new StringBuilder(..).append(i, v, 0);
        v = v;
        a.K(1);
        if (if-nez(a.K(..))) goto L_2;
      L_78:
        if (if-nez(new StringBuilder(..))) goto L_82;
        new String(i, v, 0);
      L_82:
        new String(..).append(i, v, 0);
        new String(..).toString();
      L_89:
        v = v;
        return StringBuilder.toString(..);
    }

    public final boolean K(int p0) {
        B = B;
        if (if-eq(w, v)) goto L_15;
        w = w;
        System.arraycopy(i, v, i, 0, w);
      L_15:
        w = 0;
      L_17:
        v = 0;
      L_19:
        d.read(i, w, v);
        if (if-eq(Reader.read(..), -1)) goto L_4b;
        w = w;
        if (if-nez(A)) goto L_48;
        if (if-nez(B)) goto L_48;
        if (if-lez(w)) goto L_48;
        if (if-ne(v5, 65279)) goto L_48;
        v = v;
        B = B;
      L_48:
        if (if-lt(w, p0)) goto L_19;
        return 1;
      L_4b:
        return 0;
    }

    public final JsonToken K0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        ag5.g();
        return 0;
        return JsonToken.END_DOCUMENT;
        return JsonToken.NUMBER;
        return JsonToken.NAME;
        return JsonToken.STRING;
        return JsonToken.NULL;
        return JsonToken.BOOLEAN;
        return JsonToken.END_ARRAY;
        return JsonToken.BEGIN_ARRAY;
        return JsonToken.END_OBJECT;
        return JsonToken.BEGIN_OBJECT;
    }

    public final boolean L() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-eq(a.w(..), 2)) goto L_10;
        if (if-eq(a.w(..), 4)) goto L_10;
        return 1;
      L_10:
        return 0;
    }

    public final void L0(int p0) {
        if (if-ne(Q, v2)) goto L_21;
        Arrays.copyOf(P, Q);
        P = Arrays.copyOf(..);
        Arrays.copyOf(S, Q);
        S = Arrays.copyOf(..);
        Arrays.copyOf(R, Q);
        R = Arrays.copyOf(..);
      L_21:
        Q = v2;
        return;
    }

    public final char M0() {
        if (if-ne(v, w)) goto L_15;
        a.K(1);
        if (if-eqz(a.K(..))) goto L_11;
      L_11:
        a.P0("Unterminated escape sequence");
        throw 0;
      L_15:
        v = w;
        if (if-eq(v6, 10)) goto L_ba;
        if (if-eq(v6, 34)) goto L_b9;
        if (if-eq(v6, 39)) goto L_b9;
        if (if-eq(v6, 47)) goto L_b9;
        if (if-eq(v6, 92)) goto L_b9;
        if (if-eq(v6, 98)) goto L_b6;
        if (if-eq(v6, 102)) goto L_b3;
        if (if-eq(v6, 110)) goto L_b2;
        if (if-eq(v6, 114)) goto L_af;
        if (if-eq(v6, 116)) goto L_ac;
        if (if-ne(v6, 117)) goto L_a6;
        if (if-le(v, w)) goto L_5d;
        a.K(4);
        if (if-eqz(a.K(..))) goto L_59;
      L_59:
        a.P0("Unterminated escape sequence");
        throw 0;
      L_5d:
      L_62:
        if (if-ge(v, 0)) goto L_a0;
        if (if-lt(w, 48)) goto L_76;
        if (if-gt(w, 57)) goto L_76;
      L_73:
      L_76:
        if (if-lt(w, 97)) goto L_7f;
        if (if-gt(w, 102)) goto L_7f;
      L_7f:
        if (if-lt(w, 65)) goto L_8d;
        if (if-gt(w, 70)) goto L_8d;
      L_8a:
      L_8d:
        new String(i, v, 4);
        "\\u".concat(new String(..));
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
      L_a0:
        v = v;
        return 0;
      L_a6:
        String.concat(..).P0("Invalid escape sequence");
        throw 0;
      L_ac:
        return 9;
      L_af:
        return 13;
      L_b2:
        return 70;
      L_b3:
        return 12;
      L_b6:
        return 8;
      L_b9:
        return 4;
      L_ba:
        A = A;
        B = new String(..);
        return 4;
    }

    public final boolean N(char p0) {
        if (if-eq(p0, 9)) goto L_3c;
        if (if-eq(p0, 10)) goto L_3c;
        if (if-eq(p0, 12)) goto L_3c;
        if (if-eq(p0, 13)) goto L_3c;
        if (if-eq(p0, 32)) goto L_3c;
        if (if-eq(p0, 35)) goto L_39;
        if (if-eq(p0, 44)) goto L_3c;
        if (if-eq(p0, 47)) goto L_39;
        if (if-eq(p0, 61)) goto L_39;
        if (if-eq(p0, 123)) goto L_3c;
        if (if-eq(p0, 125)) goto L_3c;
        if (if-eq(p0, 58)) goto L_3c;
        if (if-eq(p0, 59)) goto L_39;
        return 1;
      L_39:
        1.p();
      L_3c:
        return 0;
    }

    public final void N0(char p0) {
      L_0:
      L_4:
        if (if-ge(v, w)) goto L_2d;
        if (if-ne(v, p0)) goto L_12;
        v = v3;
        return;
      L_12:
        if (if-ne(v, 92)) goto L_20;
        v = v3;
        a.M0();
      L_20:
        if (if-ne(v, 10)) goto L_2b;
        A = A;
        B = v3;
      L_2b:
      L_2d:
        v = v3;
        a.K(1);
        if (if-eqz(a.K(..))) goto L_36;
      L_36:
        a.P0("Unterminated string");
        throw 0;
    }

    public final String O() {
        sx2.x(" at line ", A, v, " column ", " path ");
        new StringBuilder("$");
      L_1e:
        if (if-ge(0, Q)) goto L_56;
        if (if-eq(P, 1)) goto L_42;
        if (if-eq(P, 2)) goto L_42;
        if (if-eq(P, 3)) goto L_33;
        if (if-eq(P, 4)) goto L_33;
        if (if-eq(P, 5)) goto L_33;
      L_33:
        new StringBuilder(..).append(46);
        if (if-eqz(R)) goto L_53;
        new StringBuilder(..).append(R);
      L_42:
        new StringBuilder(..).append(91);
        new StringBuilder(..).append(S);
        new StringBuilder(..).append(93);
      L_53:
      L_56:
        new StringBuilder(..).toString();
        sx2.x(..).append(StringBuilder.toString(..));
        sx2.x(..).toString();
        return StringBuilder.toString(..);
    }

    public final void O0() {
      L_0:
        if (if-lt(v, w)) goto L_d;
        a.K(1);
        if (if-eqz(a.K(..))) goto L_27;
      L_d:
        v = w;
        if (if-ne(v, 10)) goto L_23;
        A = A;
        B = w;
        return;
      L_23:
        if (if-ne(A, 13)) goto L_0;
      L_27:
        return;
    }

    public final boolean P() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 5)) goto L_1a;
        L = 0;
        return 1;
      L_1a:
        if (if-ne(S, 6)) goto L_2a;
        L = 0;
        return 0;
      L_2a:
        new StringBuilder("Expected a boolean but was ");
        Q.K0();
        new StringBuilder(..).append(a.K0(..));
        Q.O();
        l.k(new StringBuilder(..), a.O(..));
        return 0;
    }

    public final void P0(String p0) {
        a.O();
        p0.concat(a.O(..));
        new IOException(String.concat(..));
        throw new IOException(..);
    }

    public final double Q() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 15)) goto L_1f;
        L = 0;
        return M;
      L_1f:
        if (if-ne(M, 16)) goto L_3a;
        new String(i, v, N);
        O = new String(..);
        v = v;
      L_3a:
        if (if-eq(v, 8)) goto L_69;
        if (if-ne(v, 9)) goto L_43;
      L_43:
        if (if-ne(v, 10)) goto L_4e;
        a.J0();
        O = a.J0(..);
      L_4e:
        if (if-ne(a.J0(..), 11)) goto L_51;
      L_51:
        new StringBuilder("Expected a double but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return 0L;
      L_69:
        if (if-ne(0L, a.K0(..))) goto L_6e;
      L_6e:
      L_70:
        a.O(..).H0(34);
        O = a.H0(..);
      L_76:
        L = 11;
        Double.parseDouble(O);
        if (if-nez(e)) goto L_aa;
        Double.isNaN(Double.parseDouble(..), a.K0(..));
        if (if-nez(Double.isNaN(..))) goto L_8f;
        Double.isInfinite(Double.parseDouble(..), a.K0(..));
        if (if-nez(Double.isInfinite(..))) goto L_8f;
      L_8f:
        a.O(..).O();
        new StringBuilder("JSON forbids NaN and infinities: ");
        new StringBuilder(..).append(Double.parseDouble(..), a.K0(..));
        new StringBuilder(..).append(a.O(..));
        new StringBuilder(..).toString();
        new IOException(StringBuilder.toString(..));
        throw new IOException(..);
      L_aa:
        O = 0;
        L = new IOException(..);
        return Double.parseDouble(..);
    }

    public final void close() {
        L = 0;
        Q = 1;
        d.close();
        return;
    }

    public final int d0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 15)) goto L_41;
        if (if-nez(M)) goto L_26;
        L = 0;
        return v4;
      L_26:
        Q.O();
        new StringBuilder("Expected an int but was ");
        new StringBuilder(..).append(M, 0);
        new StringBuilder(..).append(a.O(..));
        new StringBuilder(..).toString();
        new NumberFormatException(StringBuilder.toString(..));
        throw new NumberFormatException(..);
      L_41:
        if (if-ne(new NumberFormatException(..), 16)) goto L_5a;
        new String(i, v, N);
        O = new String(..);
        v = v;
      L_5a:
        if (if-eq(v, 8)) goto L_7b;
        if (if-eq(v, 9)) goto L_7b;
        if (if-ne(v, 10)) goto L_67;
      L_67:
        new StringBuilder("Expected an int but was ");
        StringBuilder.toString(..).K0();
        new StringBuilder(..).append(a.K0(..));
        StringBuilder.toString(..).O();
        l.k(new StringBuilder(..), a.O(..));
        return 0;
      L_7b:
        if (if-ne(new StringBuilder(..), a.K0(..))) goto L_84;
        a.O(..).J0();
        O = a.J0(..);
      L_84:
        if (if-ne(a.J0(..), 8)) goto L_89;
      L_89:
      L_8b:
        a.O(..).H0(34);
        O = a.H0(..);
      L_91:
        Integer.parseInt(O);
        L = 0;
        return Integer.parseInt(..);
      L_a6:
        L = 11;
        Double.parseDouble(O);
        if (if-nez(Double.parseDouble(..))) goto L_c8;
        O = 0;
        L = 0;
        return Q;
      L_c8:
        Q.O();
        z92.h("Expected an int but was ", O, a.O(..));
        return 0;
    }

    public final void e() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 3)) goto L_1a;
        a.L0(1);
        L = 0;
        return;
      L_1a:
        new StringBuilder("Expected BEGIN_ARRAY but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return;
    }

    public final long f0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 15)) goto L_1e;
        L = 0;
        return M;
      L_1e:
        if (if-ne(M, 16)) goto L_3b;
        new String(i, v, N);
        O = new String(..);
        v = v;
      L_3b:
        if (if-eq(v, 8)) goto L_5c;
        if (if-eq(v, 9)) goto L_5c;
        if (if-ne(v, 10)) goto L_48;
      L_48:
        new StringBuilder("Expected a long but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return 0L;
      L_5c:
        if (if-ne(new StringBuilder(..), a.K0(..))) goto L_65;
        a.O(..).J0();
        O = a.J0(..);
      L_65:
        if (if-ne(a.J0(..), 8)) goto L_6a;
      L_6a:
      L_6c:
        a.O(..).H0(34);
        O = a.H0(..);
      L_72:
        Long.parseLong(O);
        L = 0;
        return Long.parseLong(..);
      L_87:
        L = 11;
        Double.parseDouble(O);
        if (if-nez(Double.parseDouble(..))) goto L_a9;
        O = 0;
        L = 0;
        return S;
      L_a9:
        Q.O();
        z92.h("Expected a long but was ", O, a.O(..));
        return 0L;
    }

    public final void g() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 1)) goto L_13;
        a.L0(3);
        L = 0;
        return;
      L_13:
        new StringBuilder("Expected BEGIN_OBJECT but was ");
        a.K0();
        new StringBuilder(..).append(a.K0(..));
        a.O();
        l.k(new StringBuilder(..), a.O(..));
        return;
    }

    public final void p() {
        if (if-eqz(e)) goto L_5;
        return;
      L_5:
        a.P0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw 0;
    }

    public final String q0() {
        if (if-nez(L)) goto L_8;
        a.w();
      L_8:
        if (if-ne(a.w(..), 14)) goto L_11;
        a.J0();
      L_11:
        if (if-ne(a.J0(..), 12)) goto L_1c;
        a.H0(39);
      L_1c:
        if (if-ne(a.H0(..), 13)) goto L_32;
        a.H0(34);
      L_26:
        L = 0;
        return a.H0(..);
      L_32:
        new StringBuilder("Expected a name but was ");
        Q.K0();
        new StringBuilder(..).append(a.K0(..));
        Q.O();
        l.k(new StringBuilder(..), a.O(..));
        return 0;
    }

    public final String toString() {
        a.class.getSimpleName();
        a.O();
        Class.getSimpleName(..).concat(a.O(..));
        return String.concat(..);
    }

    public final int w() {
        if (if-ne(v4, 1)) goto L_25;
      L_25:
        if (if-ne(v4, 2)) goto L_3f;
        a.F0(1);
        if (if-eq(a.F0(..), 44)) goto L_df;
        if (if-eq(a.F0(..), 59)) goto L_3a;
        if (if-ne(a.F0(..), 93)) goto L_34;
        L = 4;
        return 4;
      L_34:
        a.P0("Unterminated array");
        throw 0;
      L_3a:
        a.p();
      L_3f:
        if (if-eq(v4, 3)) goto L_45;
        if (if-ne(v4, 5)) goto L_49;
      L_45:
      L_49:
        if (if-ne(v4, 4)) goto L_7b;
        a.F0(1);
        if (if-eq(a.F0(..), 58)) goto L_df;
        if (if-ne(a.F0(..), 61)) goto L_75;
        a.p();
        if (if-lt(v, w)) goto L_68;
        a.K(1);
        if (if-eqz(a.K(..))) goto L_df;
      L_68:
        if (if-ne(w, 62)) goto L_df;
        v = v;
      L_75:
        a.P0("Expected ':'");
        throw 0;
      L_7b:
        if (if-ne(v4, 6)) goto L_c1;
        if (if-eqz(e)) goto L_b9;
        a.F0(1);
        v = w;
        if (if-le(4, w)) goto L_97;
        a.K(5);
        if (if-nez(a.K(..))) goto L_97;
      L_97:
        if (if-ne(w, 41)) goto L_b9;
        if (if-ne(w, 93)) goto L_b9;
        if (if-ne(w, 62)) goto L_b9;
        if (if-ne(w, 39)) goto L_b9;
        if (if-eq(v, 10)) goto L_b4;
      L_b4:
        v = v;
      L_b9:
      L_c1:
        if (if-ne(v4, 7)) goto L_db;
        a.F0(0);
        if (if-ne(a.F0(..), -1)) goto L_d2;
        L = 17;
        return 17;
      L_d2:
        a.p();
        v = v;
      L_db:
        if (if-eq(v4, 8)) goto L_2ad;
      L_df:
        a.F0(1);
        if (if-eq(a.F0(..), 34)) goto L_2a8;
        if (if-eq(a.F0(..), 39)) goto L_2a0;
        if (if-eq(a.F0(..), 44)) goto L_288;
        if (if-eq(a.F0(..), 59)) goto L_288;
        if (if-eq(a.F0(..), 91)) goto L_285;
        if (if-eq(a.F0(..), 93)) goto L_27f;
        if (if-eq(a.F0(..), 123)) goto L_27c;
        v = v;
        if (if-eq(v, 116)) goto L_127;
        if (if-ne(v, 84)) goto L_107;
      L_107:
        if (if-eq(v, 102)) goto L_121;
        if (if-ne(v, 70)) goto L_110;
      L_110:
        if (if-eq(v, 110)) goto L_11b;
        if (if-ne(v, 78)) goto L_119;
      L_119:
      L_11b:
      L_121:
      L_127:
      L_12c:
        "true".length();
      L_131:
        if (if-ge(1, String.length(..))) goto L_158;
        if (if-lt(v, w)) goto L_143;
        a.K(v);
        if (if-nez(a.K(..))) goto L_143;
      L_143:
        "true".charAt(1);
        if (if-eq(v, String.charAt(..))) goto L_155;
        "TRUE".charAt(1);
        if (if-eq(v, String.charAt(..))) goto L_155;
      L_155:
      L_158:
        if (if-lt(v, String.charAt(..))) goto L_163;
        a.K("true");
        if (if-eqz(a.K(..))) goto L_16f;
      L_163:
        a.N(v);
        if (if-eqz(a.N(..))) goto L_16f;
      L_16f:
        v = v;
        L = 5;
      L_177:
        if (if-eqz(5)) goto L_17a;
        return 5;
      L_17a:
      L_187:
        if (if-ne(1, w)) goto L_1a0;
        if (if-ne(0, v)) goto L_191;
      L_18e:
      L_191:
        a.K(v);
        if (if-nez(a.K(..))) goto L_19c;
      L_199:
      L_19c:
      L_1a0:
        if (if-eq(0, 43)) goto L_25b;
        if (if-eq(0, 69)) goto L_252;
        if (if-eq(0, 101)) goto L_252;
        if (if-eq(0, 45)) goto L_247;
        if (if-eq(0, 46)) goto L_241;
        if (if-lt(0, 48)) goto L_206;
        if (if-le(0, 57)) goto L_1c1;
      L_1c1:
        if (if-eq(0, 1)) goto L_1c5;
        if (if-nez(0)) goto L_1c7;
      L_1c5:
      L_1c7:
        if (if-ne(0, 2)) goto L_1f1;
        if (if-nez(2)) goto L_1cf;
      L_1cf:
        if (if-gtz(0xf333333333333334L)) goto L_1ea;
        if (if-nez(0xf333333333333334L)) goto L_1e8;
        if (if-gez(0xf333333333333334L)) goto L_1e8;
      L_1e8:
      L_1ea:
      L_1eb:
      L_1f1:
        if (if-ne(0, 3)) goto L_1f7;
      L_1f7:
        if (if-eq(4, 5)) goto L_1fc;
        if (if-ne(4, 6)) goto L_25f;
      L_1fc:
      L_1ff:
      L_206:
        a.N(1);
        if (if-nez(a.N(..))) goto L_18e;
      L_20d:
        if (if-ne(2, 6)) goto L_232;
        if (if-eqz(1)) goto L_21a;
        if (if-nez(a.N(..))) goto L_21c;
        if (if-eqz(0)) goto L_21a;
      L_21a:
      L_21c:
        if (if-nez(a.N(..))) goto L_222;
        if (if-nez(0)) goto L_21a;
      L_222:
        if (if-eqz(0)) goto L_225;
      L_225:
      L_226:
        M = 10L;
        v = v;
        L = 15;
      L_232:
        if (if-eq(2, 2)) goto L_23a;
        if (if-eq(2, 4)) goto L_23a;
        if (if-ne(2, 7)) goto L_18e;
      L_23a:
        N = 0;
        L = 16;
      L_241:
        if (if-ne(2, 2)) goto L_18e;
      L_247:
        if (if-nez(3)) goto L_24e;
      L_24e:
        if (if-ne(1, 5)) goto L_18e;
      L_250:
      L_252:
        if (if-eq(6, 2)) goto L_259;
        if (if-ne(6, 4)) goto L_18e;
      L_259:
      L_25b:
        if (if-ne(5, 5)) goto L_18e;
      L_25f:
      L_263:
        if (if-eqz(4)) goto L_266;
        return 4;
      L_266:
        a.N(v);
        if (if-eqz(a.N(..))) goto L_276;
        a.p();
        L = 10;
        return 10;
      L_276:
        a.P0("Expected value");
        throw 0;
      L_27c:
        L = 1;
        return 1;
      L_27f:
        if (if-ne(1, 1)) goto L_288;
        L = 4;
        return 4;
      L_285:
        L = 3;
        return 3;
      L_288:
        if (if-eq(1, 1)) goto L_294;
        if (if-ne(1, 2)) goto L_28e;
      L_28e:
        a.P0("Unexpected value");
        throw 0;
      L_294:
        a.p();
        v = v;
        L = 7;
        return 7;
      L_2a0:
        a.p();
        L = 8;
        return 8;
      L_2a8:
        L = 9;
        return 9;
      L_2ad:
        ra0.p("JsonReader is closed");
        return 0;
      L_2b5:
        if (if-ne(1, 5)) goto L_2d0;
        "JsonReader is closed".F0(1);
        if (if-eq(a.F0(..), 44)) goto L_2d0;
        if (if-eq(a.F0(..), 10L)) goto L_2cd;
        if (if-ne(a.F0(..), 4)) goto L_2c7;
        L = 2;
        return 2;
      L_2c7:
        "JsonReader is closed".P0("Unterminated object");
        throw 0;
      L_2cd:
        "JsonReader is closed".p();
      L_2d0:
        "JsonReader is closed".F0(1);
        if (if-eq(a.F0(..), 34)) goto L_308;
        if (if-eq(a.F0(..), 2)) goto L_300;
        if (if-eq(a.F0(..), 4)) goto L_2f6;
        "JsonReader is closed".p();
        v = v;
        "JsonReader is closed".N(a.F0(..));
        if (if-eqz(a.N(..))) goto L_2f2;
        L = 14;
        return 14;
      L_2f2:
        "JsonReader is closed".P0("Expected name");
        throw 0;
      L_2f6:
        if (if-eq(v, 5)) goto L_2fc;
        L = 2;
        return 2;
      L_2fc:
        "JsonReader is closed".P0("Expected name");
        throw 0;
      L_300:
        "JsonReader is closed".p();
        L = 12;
        return 12;
      L_308:
        L = 13;
        return 13;
    }

}


// ============================================================
// CLASS: io.sentry.vendor.gson.stream.AppClass_465 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.vendor.gson.stream.AppClass_465
package io.sentry.vendor.gson.stream;

public final class AppClass_465 /* orig: b */ {
    public static final String[] M;
    public boolean A;
    public String B;
    public boolean L;
    public Writer d;
    public int[] e;
    public int i;
    public String v;
    public String w;

    static <clinit>() {
        M = 128;
      L_7:
        if (if-gt(0, 31)) goto L_20;
        Integer.valueOf(0);
        String.format("\\u%04x", v2);
      L_20:
        b.M.clone();
        return;
    }

    public final int A() {
        if (if-eqz(i)) goto L_b;
        return e;
      L_b:
        ra0.p("JsonWriter is closed.");
        return 0;
    }

    public final void D(String p0) {
        d.write(34);
        p0.length();
      L_d:
        if (if-ge(0, String.length(..))) goto L_3a;
        p0.charAt(0);
        if (if-ge(String.charAt(..), 128)) goto L_1e;
        if (if-nez(String.charAt(..))) goto L_2b;
      L_1e:
        if (if-ne(String.charAt(..), 8232)) goto L_25;
      L_25:
        if (if-ne("\\u2028", 8233)) goto L_37;
      L_2b:
        if (if-ge(0, 0)) goto L_32;
        d.write(p0, 0, 8233);
      L_32:
        d.write("\\u2029");
      L_37:
      L_3a:
        if (if-ge(0, String.length(..))) goto L_40;
        d.write(p0, 0, String.length(..));
      L_40:
        d.write(34);
        return;
    }

    public final void K() {
        if (if-eqz(B)) goto L_30;
        b.A();
        if (if-ne(b.A(..), 5)) goto L_13;
        d.write(44);
      L_13:
        if (if-ne(d, 3)) goto L_2b;
      L_16:
        b.p();
        b.D(B);
        B = 0;
        return;
      L_2b:
        ra0.p("Nesting problem.");
      L_30:
        return;
    }

    public final void close() {
        d.close();
        if (if-gt(i, 1)) goto L_18;
        if (if-ne(i, 1)) goto L_14;
        if (if-ne(i, 7)) goto L_18;
      L_14:
        i = 0;
        return;
      L_18:
        z92.g("Incomplete document");
        return;
    }

    public final void e() {
        b.A();
        if (if-eq(b.A(..), 1)) goto L_45;
        if (if-eq(b.A(..), 2)) goto L_3c;
        if (if-eq(b.A(..), 4)) goto L_2e;
        if (if-eq(b.A(..), 6)) goto L_26;
        if (if-ne(b.A(..), 7)) goto L_20;
        if (if-eqz(A)) goto L_1a;
      L_1a:
        ra0.p("JSON must have only one top-level value.");
        return;
      L_20:
        ra0.p("Nesting problem.");
        return;
      L_26:
        return;
      L_2e:
        e.append(w);
        return;
      L_3c:
        e.append(44);
        i.p();
        return;
      L_45:
        i.p();
        return;
    }

    public final void flush() {
        if (if-eqz(i)) goto L_a;
        d.flush();
        return;
      L_a:
        ra0.p("JsonWriter is closed.");
        return;
    }

    public final void g(char p0, int p1, int p2) {
        b.A();
        if (if-eq(b.A(..), p2)) goto L_f;
        if (if-ne(b.A(..), p1)) goto L_9;
      L_9:
        ra0.p("Nesting problem.");
        return;
      L_f:
        if (if-nez(B)) goto L_24;
        i = i;
        if (if-ne(b.A(..), p2)) goto L_1e;
        "Nesting problem.".p();
      L_1e:
        d.write(p0);
        return;
      L_24:
        ts3.x(B, "Dangling name: ");
        return;
    }

    public final void p() {
        if (if-nez(v)) goto L_7;
      L_7:
        d.write(10);
      L_f:
        if (if-ge(1, i)) goto L_19;
        d.write(v);
      L_19:
        return;
    }

    public final void w() {
        if (if-eqz(B)) goto L_10;
        if (if-eqz(L)) goto L_c;
        b.K();
      L_c:
        B = 0;
        return;
      L_10:
        b.e();
        d.write("null");
        return;
    }

}

