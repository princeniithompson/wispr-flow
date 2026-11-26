// Package bundle: io.sentry.vendor.gson.internal.bind.util (1 classes)

// ============================================================
// CLASS: io.sentry.vendor.gson.internal.bind.util.AppClass_463 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.vendor.gson.internal.bind.util.AppClass_463
package io.sentry.vendor.gson.internal.bind.util;

public abstract class AppClass_463 /* orig: a */ {
    public static final TimeZone a;

    static <clinit>() {
        TimeZone.getTimeZone("UTC");
        a = TimeZone.getTimeZone(..);
        return;
    }

    public static boolean a(String p0, int p1, char p2) {
        p0.length();
        if (if-ge(p1, String.length(..))) goto L_e;
        p0.charAt(p1);
        if (if-ne(String.charAt(..), p2)) goto L_e;
        return 1;
      L_e:
        return 0;
    }

    public static void b(StringBuilder p0, int p1, int p2) {
        Integer.toString(p1);
        Integer.toString(..).length();
      L_9:
        if (if-lez(p2)) goto L_13;
        p0.append(48);
      L_13:
        p0.append(Integer.toString(..));
        return;
    }

    public static Date c(String p0, ParsePosition p1) {
        p1.getIndex();
        a.d(p0, ParsePosition.getIndex(..), v3);
        a.a(p0, v3, 45);
        if (if-eqz(a.a(..))) goto L_19;
      L_19:
        a.d(p0, v3, ParsePosition.getIndex(..));
        a.a(p0, ParsePosition.getIndex(..), 45);
        if (if-eqz(a.a(..))) goto L_27;
      L_27:
        a.d(p0, ParsePosition.getIndex(..), v3);
        a.a(p0, v3, 84);
        if (if-nez(a.a(..))) goto L_4a;
        p0.length();
        if (if-gt(String.length(..), v3)) goto L_4a;
        new GregorianCalendar(a.d(..), a.d(..), a.d(..));
        p1.setIndex(v3);
        new GregorianCalendar(..).getTime();
        return Calendar.getTime(..);
      L_4a:
        if (if-eqz(a.a(..))) goto L_e7;
        a.d(p0, v3, a.a(..));
        a.a(p0, a.a(..), 58);
        if (if-eqz(a.a(..))) goto L_63;
      L_63:
        a.d(p0, a.a(..), Calendar.getTime(..));
        a.a(p0, Calendar.getTime(..), 58);
        if (if-eqz(a.a(..))) goto L_72;
      L_72:
        p0.length();
        if (if-le(String.length(..), a.a(..))) goto L_df;
        p0.charAt(a.a(..));
        if (if-eq(String.charAt(..), 90)) goto L_df;
        if (if-eq(String.charAt(..), 43)) goto L_df;
        if (if-eq(String.charAt(..), 45)) goto L_df;
        a.d(p0, a.a(..), String.charAt(..));
        if (if-le(a.d(..), 59)) goto L_92;
        if (if-ge(a.d(..), 63)) goto L_92;
      L_92:
        a.a(p0, String.charAt(..), 46);
        if (if-eqz(a.a(..))) goto L_d9;
      L_9e:
        p0.length();
        if (if-ge(a.a(..), String.length(..))) goto L_bb;
        p0.charAt(a.a(..));
        if (if-lt(String.charAt(..), 48)) goto L_b6;
        if (if-le(String.charAt(..), 57)) goto L_b1;
      L_b1:
      L_b6:
      L_bb:
        p0.length();
      L_bf:
        Math.min(String.length(..), a.a(..));
        a.d(p0, String.charAt(..), Math.min(..));
        if (if-eq(Math.min(..), 1)) goto L_d2;
        if (if-eq(Math.min(..), 2)) goto L_cf;
      L_cf:
      L_d2:
      L_d4:
      L_d9:
      L_df:
      L_e4:
      L_e7:
      L_ea:
        p0.length();
        if (if-le(String.length(..), String.length(..))) goto L_1d3;
        p0.charAt(String.length(..));
        if (if-ne(String.charAt(..), 90)) goto L_fb;
      L_fb:
        if (if-eq(String.charAt(..), 43)) goto L_11e;
        if (if-ne(String.charAt(..), 45)) goto L_102;
      L_102:
        new StringBuilder();
        new StringBuilder(..).append("Invalid time zone indicator '");
        new StringBuilder(..).append(String.charAt(..));
        new StringBuilder(..).append("'");
        new StringBuilder(..).toString();
        new IndexOutOfBoundsException(StringBuilder.toString(..));
        throw new IndexOutOfBoundsException(..);
      L_11e:
        p0.substring(StringBuilder.toString(..));
        String.substring(..).length();
        if (if-lt(String.length(..), 5)) goto L_12a;
      L_12a:
        new StringBuilder();
        new StringBuilder(..).append(String.substring(..));
        new StringBuilder(..).append("00");
        new StringBuilder(..).toString();
      L_13b:
        StringBuilder.toString(..).length();
        "+0000".equals(StringBuilder.toString(..));
        if (if-nez(String.equals(..))) goto L_1a2;
        "+00:00".equals(StringBuilder.toString(..));
        if (if-eqz(String.equals(..))) goto L_151;
      L_151:
        new StringBuilder();
        new StringBuilder(..).append("GMT");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        TimeZone.getTimeZone(StringBuilder.toString(..));
        TimeZone.getTimeZone(..).getID();
        TimeZone.getID(..).equals(StringBuilder.toString(..));
        if (if-nez(String.equals(..))) goto L_1a2;
        TimeZone.getID(..).replace(":", "");
        String.replace(..).equals(StringBuilder.toString(..));
        if (if-eqz(String.equals(..))) goto L_17f;
      L_17f:
        new StringBuilder();
        new StringBuilder(..).append("Mismatching time zone indicator: ");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append(" given, resolves to ");
        TimeZone.getTimeZone(..).getID();
        new StringBuilder(..).append(TimeZone.getID(..));
        new StringBuilder(..).toString();
        new IndexOutOfBoundsException(StringBuilder.toString(..));
        throw new IndexOutOfBoundsException(..);
      L_1a2:
        new GregorianCalendar(TimeZone.getTimeZone(..));
        new GregorianCalendar(..).setLenient(0);
        new GregorianCalendar(..).set(1, TimeZone.getID(..));
        new GregorianCalendar(..).set(2, a.d(..));
        new GregorianCalendar(..).set(5, a.d(..));
        new GregorianCalendar(..).set(11, new IndexOutOfBoundsException(..));
        new GregorianCalendar(..).set(12, 0);
        new GregorianCalendar(..).set(13, 0);
        new GregorianCalendar(..).set(14, 0);
        p1.setIndex(StringBuilder.toString(..));
        new GregorianCalendar(..).getTime();
        return Calendar.getTime(..);
      L_1d3:
        new IllegalArgumentException("No time zone indicator");
        throw new IllegalArgumentException(..);
      L_1db:
        if (if-nez(p0)) goto L_1df;
      L_1df:
        xp5.i(34, "\"", 0);
      L_1e7:
        new IllegalArgumentException(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_1f3;
        Throwable.getMessage(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_20e;
      L_1f3:
        new StringBuilder("(");
        new IllegalArgumentException(..).getClass();
        Object.getClass(..).getName();
        new StringBuilder(..).append(Class.getName(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
      L_20e:
        sx2.p("Failed to parse date [", xp5.i(..), "]: ", StringBuilder.toString(..));
        p1.getIndex();
        new ParseException(sx2.p(..), ParsePosition.getIndex(..));
        new ParseException(..).initCause(new IllegalArgumentException(..));
        throw new ParseException(..);
    }

    public static int d(String p0, int p1, int p2) {
        if (if-ltz(p1)) goto L_51;
        p0.length();
        if (if-gt(p2, String.length(..))) goto L_51;
        if (if-gt(p1, p2)) goto L_51;
        if (if-ge(p1, p2)) goto L_2c;
        p0.charAt(p1);
        Character.digit(String.charAt(..), 10);
        if (if-ltz(Character.digit(..))) goto L_1e;
      L_1e:
        p0.substring(p1, p2);
        "Invalid number: ".concat(String.substring(..));
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
      L_2c:
      L_2e:
        if (if-ge(p1, p2)) goto L_4f;
        String.concat(..).charAt(p1);
        Character.digit(String.charAt(..), new NumberFormatException(..));
        if (if-ltz(Character.digit(..))) goto L_41;
      L_41:
        String.concat(..).substring(p1, p2);
        "Invalid number: ".concat(String.substring(..));
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
      L_4f:
        return String.concat(..);
      L_51:
        new NumberFormatException(String.concat(..));
        throw new NumberFormatException(..);
    }

}

