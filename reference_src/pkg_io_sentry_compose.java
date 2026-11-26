// Package bundle: io.sentry.compose (1 classes)

// ============================================================
// CLASS: io.sentry.compose.AppClass_321 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.compose.AppClass_321
package io.sentry.compose;

public final class AppClass_321 /* orig: a */ {
    public final Field a;
    public final Field b;

    static <clinit>() {
        return;
    }

    public a(r0 p0) {
        p0.getClass();
        new Object();
        i.e(p0, "androidx.compose.ui.platform.TestTagElement");
        a = i.e(..);
        i.e(p0, "io.sentry.compose.SentryModifier$SentryTagModifierNodeElement");
        b = i.e(..);
        return;
    }

    public final String a(av3 p0) {
        p0.getClass();
        p0.getClass();
        Object.getClass(..).getName();
        Object.equals(Class.getName(..));
        if (if-eqz(Object.equals(..))) goto L_1e;
        if (if-eqz(a)) goto L_1e;
        a.get(p0);
        return Field.get(..);
      L_1e:
        Object.equals(Class.getName(..));
        if (if-eqz(Object.equals(..))) goto L_31;
        if (if-eqz(b)) goto L_31;
        b.get(p0);
        return Field.get(..);
      L_31:
        if (if-eqz(Field.get(..))) goto L_6e;
        p0.A0();
        kg5.A0(..).iterator();
      L_3f:
        SemanticsConfiguration.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        SemanticsConfiguration.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        "SentryTag".equals(a);
        if (if-nez(Object.equals(..))) goto L_67;
        "TestTag".equals(a);
        if (if-eqz(Object.equals(..))) goto L_3f;
      L_67:
        if (if-eqz(Object.equals(..))) goto L_3f;
        return Map$Entry.getValue(..);
      L_6e:
        return 0;
    }

}

