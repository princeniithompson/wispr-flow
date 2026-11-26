// Package bundle: io.sentry.profilemeasurements (2 classes)

// ============================================================
// CLASS: io.sentry.profilemeasurements.AppClass_376 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.profilemeasurements.AppClass_376
package io.sentry.profilemeasurements;

public final class AppClass_376 /* orig: a */ {
    public ConcurrentHashMap d;
    public String e;
    public Collection i;

    public a(String p0, AbstractCollection p1) {
        new Object();
        e = p0;
        i = p1;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-eqz(p0)) goto L_3a;
        p0.getClass();
        if (if-eq(a.class, Object.getClass(..))) goto L_e;
      L_e:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_3a;
        e.equals(e);
        if (if-eqz(String.equals(..))) goto L_3a;
        new ArrayList(i);
        new ArrayList(i);
        new ArrayList(..).equals(new ArrayList(..));
        if (if-eqz(ArrayList.equals(..))) goto L_3a;
      L_38:
        return 1;
      L_3a:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v2);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("unit");
        p0.w(p1, e);
        p0.q("values");
        p0.w(p1, i);
        if (if-eqz(d)) goto L_37;
        d.keySet();
        Map.keySet(..).iterator();
      L_25:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Set.iterator(..).next();
        xp5.A(d, Iterator.next(..), p0, Iterator.next(..), p1);
      L_37:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.profilemeasurements.AppClass_377 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.profilemeasurements.AppClass_377
package io.sentry.profilemeasurements;

public final class AppClass_377 /* orig: b */ {
    public ConcurrentHashMap d;
    public double e;
    public String i;
    public double v;

    public b(Long p0, Number p1, long p2) {
        new Object();
        p0.toString();
        i = Long.toString(..);
        p1.doubleValue();
        v = Number.doubleValue(..);
        e = Number.doubleValue(..);
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-eqz(p0)) goto L_36;
        p0.getClass();
        if (if-eq(b.class, Object.getClass(..))) goto L_e;
      L_e:
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_36;
        i.equals(i);
        if (if-eqz(String.equals(..))) goto L_36;
        if (if-nez(v)) goto L_36;
        if (if-nez(e)) goto L_36;
      L_34:
        return 1;
      L_36:
        return 0;
    }

    public final int hashCode() {
        Double.valueOf(v, v3);
        Arrays.hashCode(v4);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("value");
        Double.valueOf(v, v1);
        p0.w(p1, Double.valueOf(..));
        p0.q("elapsed_since_start_ns");
        p0.w(p1, i);
        p0.q("timestamp");
        BigDecimal.valueOf(e, v1);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        p0.w(p1, BigDecimal.setScale(..));
        if (if-eqz(d)) goto L_50;
        d.keySet();
        Map.keySet(..).iterator();
      L_3e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_50;
        Set.iterator(..).next();
        xp5.A(d, Iterator.next(..), p0, Iterator.next(..), p1);
      L_50:
        p0.m();
        return;
    }

}

