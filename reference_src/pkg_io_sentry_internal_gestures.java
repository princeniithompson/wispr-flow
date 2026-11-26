// Package bundle: io.sentry.internal.gestures (3 classes)

// ============================================================
// CLASS: io.sentry.internal.gestures.AppClass_350 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.internal.gestures.AppClass_350
package io.sentry.internal.gestures;

public abstract class AppClass_350 /* orig: a */ {
    public abstract b a(View p0, float p1, float p2, UiElement$Type p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.sentry.internal.gestures.AppClass_351 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.internal.gestures.AppClass_351
package io.sentry.internal.gestures;

public final class AppClass_351 /* orig: b */ {
    public final WeakReference a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public b(View p0, String p1, String p2, String p3, String p4) {
        new Object();
        new WeakReference(p0);
        a = new WeakReference(..);
        b = p1;
        c = p2;
        d = p3;
        e = p4;
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_31;
        p0.getClass();
        if (if-eq(b.class, Object.getClass(..))) goto L_10;
      L_10:
        a.q(b, b);
        if (if-eqz(a.q(..))) goto L_31;
        a.q(c, c);
        if (if-eqz(a.q(..))) goto L_31;
        a.q(d, d);
        if (if-eqz(a.q(..))) goto L_31;
        return 1;
      L_31:
        return 0;
    }

    public final int hashCode() {
        Arrays.hashCode(v2);
        return Arrays.hashCode(..);
    }

}


// ============================================================
// CLASS: io.sentry.internal.gestures.UiElement$Type
// ============================================================
package io.sentry.internal.gestures;

public final class UiElement$Type extends Enum {
    private static final UiElement$Type[] $VALUES;
    public static final UiElement$Type CLICKABLE;
    public static final UiElement$Type SCROLLABLE;

    private static UiElement$Type[] $values() {
        return v0;
    }

    static <clinit>() {
        new UiElement$Type("CLICKABLE", 0);
        CLICKABLE = new UiElement$Type(..);
        new UiElement$Type("SCROLLABLE", 1);
        SCROLLABLE = new UiElement$Type(..);
        UiElement$Type.$values();
        $VALUES = UiElement$Type.$values(..);
        return;
    }

    private UiElement$Type(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static UiElement$Type valueOf(String p0) {
        Enum.valueOf(UiElement$Type.class, p0);
        return Enum.valueOf(..);
    }

    public static UiElement$Type[] values() {
        UiElement$Type.$VALUES.clone();
        return UiElement$Type[].clone(..);
    }

}

