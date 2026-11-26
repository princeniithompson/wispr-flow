// Package bundle: io.customer.messaginginapp.gist.data.model.adapters (4 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.adapters.Iso8601DateAdapter
// ============================================================
package io.customer.messaginginapp.gist.data.model.adapters;

public final class Iso8601DateAdapter extends TypeAdapter {
    public static final Iso8601DateAdapter$Companion Companion;
    private static final Iso8601DateAdapter$Companion$formatterWithMillis$1 formatterWithMillis;
    private static final Iso8601DateAdapter$Companion$formatterWithoutMillis$1 formatterWithoutMillis;

    static <clinit>() {
        new Iso8601DateAdapter$Companion(0);
        Companion = new Iso8601DateAdapter$Companion(..);
        new Iso8601DateAdapter$Companion$formatterWithMillis$1();
        formatterWithMillis = new Iso8601DateAdapter$Companion$formatterWithMillis$1(..);
        new Iso8601DateAdapter$Companion$formatterWithoutMillis$1();
        formatterWithoutMillis = new Iso8601DateAdapter$Companion$formatterWithoutMillis$1(..);
        return;
    }

    public Iso8601DateAdapter() {
        new Object();
        return;
    }

    public static CharSequence a(MatchResult p0) {
        Iso8601DateAdapter.normalizeFractionalSeconds$lambda$0(p0);
        return Iso8601DateAdapter.normalizeFractionalSeconds$lambda$0(..);
    }

    private final String normalizeFractionalSeconds(String p0) {
        new Regex("\\.\\d+Z");
        new ch2(12);
        new Regex(..).f(p0, new ch2(..));
        return Regex.f(..);
        return p0;
    }

    private static final CharSequence normalizeFractionalSeconds$lambda$0(MatchResult p0) {
        p0.getClass();
        p0.getValue();
        p0.getValue();
        MatchResult.getValue(..).length();
        MatchResult.getValue(..).substring(1, String.length(..));
        String.substring(..).length();
        if (if-lt(String.length(..), 3)) goto L_21;
        pw5.D(3, String.substring(..));
      L_21:
        pw5.D(..).length();
        if (if-gt(3, String.length(..))) goto L_31;
        pw5.D(..).length();
        pw5.D(..).subSequence(0, String.length(..));
      L_31:
        new StringBuilder(3);
        new StringBuilder(..).append(String.subSequence(..));
        String.subSequence(..).length();
        if (if-gt(String.length(..), 3)) goto L_4a;
      L_40:
        new StringBuilder(..).append(48);
        if (if-eq(String.length(..), 3)) goto L_4a;
      L_4a:
      L_4b:
        new StringBuilder(..).toString();
      L_4f:
        db0.j(".", Object.toString(..), "Z");
        return db0.j(..);
    }

    public Object read(ww2 p0) {
        Iso8601DateAdapter.read(p0);
        return Iso8601DateAdapter.read(..);
    }

    public Date read(ww2 p0) {
        p0.getClass();
        p0.N0();
        if (if-ne(ww2.N0(..), JsonToken.M)) goto L_10;
        p0.J0();
        return 0;
      L_10:
        p0.L0();
        ww2.L0(..).getClass();
        StringsKt.N(ww2.L0(..));
        if (if-eqz(StringsKt.N(..))) goto L_1e;
        return 0;
      L_1e:
        Iso8601DateAdapter.normalizeFractionalSeconds(ww2.L0(..));
        ThreadLocal.get();
        if (if-eqz(ThreadLocal.get(..))) goto L_31;
        ThreadLocal.get(..).parse(Iso8601DateAdapter.normalizeFractionalSeconds(..));
        return DateFormat.parse(..);
      L_31:
        return 0;
        ThreadLocal.get();
        if (if-eqz(ThreadLocal.get(..))) goto L_40;
        ThreadLocal.get(..).parse(ww2.L0(..));
      L_40:
        return DateFormat.parse(..);
    }

    public void write(px2 p0, Object p1) {
        Iso8601DateAdapter.write(p0, p1);
        return;
    }

    public void write(px2 p0, Date p1) {
        p0.getClass();
        ThreadLocal.get();
        if (if-eqz(p1)) goto L_18;
        if (if-nez(ThreadLocal.get(..))) goto L_10;
      L_10:
        ThreadLocal.get(..).format(p1);
        p0.H0(DateFormat.format(..));
        return;
      L_18:
        p0.N();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.adapters.Iso8601DateAdapter$Companion
// ============================================================
package io.customer.messaginginapp.gist.data.model.adapters;

public final class Iso8601DateAdapter$Companion {
    private Iso8601DateAdapter$Companion() {
        new Object();
        return;
    }

    public Iso8601DateAdapter$Companion(DefaultConstructorMarker p0) {
        new Iso8601DateAdapter$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.adapters.Iso8601DateAdapter$Companion$formatterWithMillis$1
// ============================================================
package io.customer.messaginginapp.gist.data.model.adapters;

public final class Iso8601DateAdapter$Companion$formatterWithMillis$1 extends ThreadLocal {
    public Iso8601DateAdapter$Companion$formatterWithMillis$1() {
        new ThreadLocal();
        return;
    }

    public Object initialValue() {
        Iso8601DateAdapter$Companion$formatterWithMillis$1.initialValue();
        return Iso8601DateAdapter$Companion$formatterWithMillis$1.initialValue(..);
    }

    public SimpleDateFormat initialValue() {
        new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        TimeZone.getTimeZone("UTC");
        new SimpleDateFormat(..).setTimeZone(TimeZone.getTimeZone(..));
        return new SimpleDateFormat(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.data.model.adapters.Iso8601DateAdapter$Companion$formatterWithoutMillis$1
// ============================================================
package io.customer.messaginginapp.gist.data.model.adapters;

public final class Iso8601DateAdapter$Companion$formatterWithoutMillis$1 extends ThreadLocal {
    public Iso8601DateAdapter$Companion$formatterWithoutMillis$1() {
        new ThreadLocal();
        return;
    }

    public Object initialValue() {
        Iso8601DateAdapter$Companion$formatterWithoutMillis$1.initialValue();
        return Iso8601DateAdapter$Companion$formatterWithoutMillis$1.initialValue(..);
    }

    public SimpleDateFormat initialValue() {
        new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        TimeZone.getTimeZone("UTC");
        new SimpleDateFormat(..).setTimeZone(TimeZone.getTimeZone(..));
        return new SimpleDateFormat(..);
    }

}

