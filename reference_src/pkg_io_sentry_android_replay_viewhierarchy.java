// Package bundle: io.sentry.android.replay.viewhierarchy (6 classes)

// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.AppClass_290 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.viewhierarchy.AppClass_290
package io.sentry.android.replay.viewhierarchy;

public abstract class AppClass_290 /* orig: a */ {
    public static final y63 a;
    public static boolean b;
    public static WeakReference c;

    static <clinit>() {
        a.b(ComposeViewHierarchyNode$getSemanticsConfigurationMethod$2.d);
        a = a.b(..);
        return;
    }

    public static e a(i p0, e p1, boolean p2, v5 p3) {
        p0.V();
        if (if-eqz(i.V(..))) goto L_354;
        p0.U();
        if (if-eqz(i.U(..))) goto L_354;
        if (if-eqz(p2)) goto L_23;
        ls2.q(c);
        new WeakReference(ls2.q(..));
        c = new WeakReference(..);
      L_23:
        if (if-eqz(a.c)) goto L_30;
        a.c.get();
      L_30:
      L_31:
        c.getClass();
        if (if-nez(0)) goto L_3a;
        ls2.q(c);
      L_3a:
        ls2.q(..).m();
        ls2.q(..).m();
        ls2.q(..).D(c, 1);
        if (if-gez(v11)) goto L_5c;
      L_5c:
        if (if-lez(v11)) goto L_61;
      L_61:
        if (if-gez(v12)) goto L_68;
      L_68:
        if (if-lez(v12)) goto L_6d;
      L_6d:
        if (if-gez(v13)) goto L_74;
      L_74:
        if (if-lez(v13)) goto L_79;
      L_79:
      L_7a:
        if (if-gez(0)) goto L_81;
      L_81:
      L_82:
        if (if-lez(d)) goto L_87;
      L_87:
      L_88:
        if (if-nez(d)) goto L_8d;
      L_8d:
        if (if-nez(d)) goto L_9b;
      L_91:
        new Rect();
      L_9b:
        nx3.l(t53.m(..), t53.m(..));
        ls2.q(..).F(nx3.l(..), v13);
        nx3.l(new Rect(..), t53.m(..));
        ls2.q(..).F(nx3.l(..), t53.m(..));
        nx3.l(new Rect(..), d);
        ls2.q(..).F(nx3.l(..), v15);
        nx3.l(t53.m(..), d);
        ls2.q(..).F(nx3.l(..), d);
        f54.f(t53.F(..), v13);
        f54.f(t53.F(..), t53.m(..));
        f54.f(t53.F(..), d);
        f54.f(t53.F(..), v15);
        Math.min(f54.f(..), f54.f(..));
        Math.min(f54.f(..), Math.min(..));
        Math.min(f54.f(..), Math.min(..));
        Math.max(f54.f(..), f54.f(..));
        Math.max(f54.f(..), Math.max(..));
        Math.max(f54.f(..), Math.max(..));
        f54.g(t53.F(..), v13);
        f54.g(t53.F(..), t53.m(..));
        f54.g(t53.F(..), d);
        f54.g(t53.F(..), v15);
        Math.min(f54.g(..), f54.g(..));
        Math.min(f54.g(..), Math.min(..));
        Math.min(f54.g(..), Math.min(..));
        Math.max(f54.g(..), f54.g(..));
        Math.max(f54.g(..), Math.max(..));
        Math.max(f54.g(..), Math.max(..));
        new Rect(Math.max(..), f54.g(..), Math.max(..), Math.max(..));
      L_117:
        a.b(p0);
        p0.getOuterCoordinator$ui_release();
        i.getOuterCoordinator$ui_release(..).i1();
        if (if-nez(NodeCoordinator.i1(..))) goto L_140;
        if (if-eqz(a.b(..))) goto L_132;
        d.c(d.o);
        if (if-nez(qy3.c(..))) goto L_140;
      L_132:
        new Rect(..).height();
        if (if-lez(Rect.height(..))) goto L_140;
        new Rect(..).width();
        if (if-lez(Rect.width(..))) goto L_140;
      L_140:
      L_141:
        if (if-eqz(a.b(..))) goto L_14f;
        d.c(a.k);
        if (if-ne(qy3.c(..), 1)) goto L_150;
      L_14f:
      L_150:
        if (if-eqz(a.b(..))) goto L_15e;
        d.c(d.F);
        if (if-ne(qy3.c(..), 1)) goto L_15e;
      L_15c:
      L_15e:
      L_15f:
        if (if-eqz(a.b(..))) goto L_16c;
        d.c(d.B);
        if (if-ne(qy3.c(..), 1)) goto L_16c;
      L_16c:
        if (if-eqz(0)) goto L_276;
      L_16e:
        if (if-eqz(0)) goto L_178;
        a.c(a.b(..), 0, p3);
        if (if-eqz(a.c(..))) goto L_178;
      L_178:
      L_179:
        new ArrayList();
        if (if-eqz(a.b(..))) goto L_196;
        b.a(a.b(..), a.a);
        if (if-eqz(b.a(..))) goto L_196;
        if (if-eqz(b)) goto L_196;
        b.invoke(new ArrayList(..));
      L_196:
        p0.C();
        i.C(..).size();
      L_1a2:
        if (if-ge(0, Collection.size(..))) goto L_1f1;
        i.C(..).get(0);
        a.getClass();
        Object.getClass(..).getName();
        StringsKt.F(Class.getName(..), "Text", 0);
        if (if-eqz(StringsKt.F(..))) goto L_1e5;
        a.getClass();
        Object.getClass(..).getDeclaredField("color");
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).get(a);
        if (if-eqz(a)) goto L_1d5;
      L_1d5:
      L_1d7:
        if (if-eqz(0)) goto L_1e2;
        0.a();
        wk0.a(dl0.a(..), a);
      L_1e2:
      L_1e5:
        StringsKt.F(1, "Fill", 0);
        if (if-eqz(StringsKt.F(..))) goto L_1ee;
      L_1ee:
      L_1f1:
        CollectionsKt.firstOrNull(new ArrayList(..));
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_208;
        if (if-eqz(b)) goto L_208;
        b.b();
        wk0.a(c86.b(..), 1);
      L_208:
      L_20a:
        if (if-eqz(0)) goto L_215;
        if (if-nez(Collection.size(..))) goto L_215;
      L_215:
      L_216:
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_227;
        if (if-eqz(b)) goto L_227;
        h86.a(b, 1);
      L_227:
      L_229:
        if (if-nez(0)) goto L_22e;
      L_22e:
        h86.b(a, v15, h86.c, 1);
      L_234:
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_249;
        if (if-nez(0)) goto L_249;
        if (if-nez(h86.b(..))) goto L_249;
        new Object();
        b = CollectionsKt.firstOrNull(..);
        a = 1;
        VarHandle.storeStoreFence();
      L_249:
      L_24b:
        if (if-eqz(0)) goto L_25b;
        dd0.i0(a, 1);
        Integer.valueOf(dd0.i0(..));
      L_25b:
      L_25d:
        p0.H();
        p0.r();
        new d(0, 0, 0, 0, i.H(..), i.r(..), c, p1, 0, new Rect(..));
      L_273:
      L_276:
        0.C();
        i.C(..).size();
      L_27f:
        if (if-ge(0, Collection.size(..))) goto L_2b7;
        i.C(..).get(0);
        a.getClass();
        Object.getClass(..).getName();
        StringsKt.F(Class.getName(..), "Painter", 0);
        if (if-eqz(StringsKt.F(..))) goto L_2b4;
        a.getClass();
        Object.getClass(..).getDeclaredField("painter");
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).get(a);
        if (if-eqz("painter")) goto L_2b7;
      L_2b4:
      L_2b7:
        if (if-eqz(Field.get(..))) goto L_2fd;
        if (if-eqz(i.H(..))) goto L_2c4;
        a.c(new d(..), 1, new d(..));
        if (if-eqz(a.c(..))) goto L_2c4;
      L_2c4:
      L_2c5:
        0.H();
        0.r();
        if (if-eqz(0)) goto L_2f4;
        Field.get(..).getClass();
        Object.getClass(..).getName();
        StringsKt.F(Class.getName(..), "Vector", 0);
        if (if-nez(StringsKt.F(..))) goto L_2f4;
        StringsKt.F(Class.getName(..), "Color", 0);
        if (if-nez(StringsKt.F(..))) goto L_2f4;
        StringsKt.F(Class.getName(..), "Brush", 0);
        if (if-nez(StringsKt.F(..))) goto L_2f4;
      L_2f2:
      L_2f4:
      L_2f6:
        new e(i.H(..), i.r(..), c, 0, c, i.r(..));
      L_2fd:
        if (if-eqz(c)) goto L_307;
        a.c(new e(..), c, i.H(..));
        if (if-eqz(a.c(..))) goto L_307;
      L_307:
      L_308:
        i.r(..).H();
        i.r(..).r();
        new e(i.H(..), i.r(..), c, 0, c, i.r(..));
      L_319:
        return i.H(..);
        if (if-nez(a.b)) goto L_32f;
        b = 1;
        i.H(..).getLogger();
        r0.b(SentryLevel.ERROR, new e(..), "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.8.0.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it.", c);
      L_32f:
        i.r(..).H();
        p0.r();
        p0.getOuterCoordinator$ui_release();
        i.getOuterCoordinator$ui_release(..).i1();
        if (if-nez(NodeCoordinator.i1(..))) goto L_34f;
        i.r(..).height();
        if (if-lez(Rect.height(..))) goto L_34f;
        i.r(..).width();
      L_34f:
        new e(i.H(..), i.r(..), c, 0, 1, i.r(..));
        return new e(..);
      L_354:
        return 0;
    }

    public static final SemanticsConfiguration b(i p0) {
        p0.getClass();
        a.a.getValue();
        if (if-eqz(y63.getValue(..))) goto L_15;
        y63.getValue(..).invoke(p0, 0);
        return Method.invoke(..);
      L_15:
        Method.invoke(..).getCollapsedSemantics$ui_release();
        return i.getCollapsedSemantics$ui_release(..);
    }

    public static boolean c(SemanticsConfiguration p0, boolean p1, v5 p2) {
        if (if-eqz(p0)) goto L_b;
        b.a(p0, r.a);
      L_b:
      L_c:
        Intrinsics.c(0, "unmask");
        if (if-eqz(Intrinsics.c(..))) goto L_15;
      L_15:
        Intrinsics.c(0, "mask");
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
        return 1;
      L_1f:
        if (if-eqz(p1)) goto L_24;
      L_24:
        if (if-eqz("android.widget.ImageView")) goto L_43;
        d.c(d.B);
        if (if-nez(qy3.c(..))) goto L_40;
        d.c(a.k);
        if (if-nez(qy3.c(..))) goto L_40;
        d.c(d.F);
        if (if-eqz(qy3.c(..))) goto L_43;
      L_40:
      L_43:
      L_45:
        p2.getSessionReplay();
        d.contains("android.view.View");
        if (if-eqz(CopyOnWriteArraySet.contains(..))) goto L_53;
      L_51:
        return 0;
      L_53:
        p2.getSessionReplay();
        c.contains(0);
        return CopyOnWriteArraySet.contains(..);
    }

    public static void d(i p0, e p1, boolean p2, v5 p3) {
        p0.getChildren$ui_release();
        i.getChildren$ui_release(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_b;
        return;
      L_b:
        i.getChildren$ui_release(..).size();
        new ArrayList(List.size(..));
        i.getChildren$ui_release(..).size();
      L_1a:
        if (if-ge(0, Collection.size(..))) goto L_31;
        i.getChildren$ui_release(..).get(0);
        a.a(List.get(..), p1, p2, p3);
        if (if-eqz(a.a(..))) goto L_2e;
        new ArrayList(..).add(a.a(..));
        a.d(List.get(..), a.a(..), 0, p3);
      L_2e:
      L_31:
        f = new ArrayList(..);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.AppClass_291 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.viewhierarchy.AppClass_291
package io.sentry.android.replay.viewhierarchy;

public final class AppClass_291 /* orig: b */ extends e {
}


// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.AppClass_292 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.viewhierarchy.AppClass_292
package io.sentry.android.replay.viewhierarchy;

public final class AppClass_292 /* orig: c */ extends e {
}


// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.AppClass_293 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.viewhierarchy.AppClass_293
package io.sentry.android.replay.viewhierarchy;

public final class AppClass_293 /* orig: d */ extends e {
    public final f g;
    public final Integer h;
    public final int i;
    public final int j;

    public d(f p0, Integer p1, int p2, int p3, int p4, int p5, float p6, e p7, boolean p8, Rect p9) {
        new e(p4, p5, p6, p7, p8, p9);
        g = p0;
        h = p1;
        i = p2;
        j = p3;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.AppClass_294 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.android.replay.viewhierarchy.AppClass_294
package io.sentry.android.replay.viewhierarchy;

public abstract class AppClass_294 /* orig: e */ {
    public final int a;
    public final int b;
    public final float c;
    public final boolean d;
    public final Rect e;
    public ArrayList f;

    public e(int p0, int p1, float p2, e p3, boolean p4, Rect p5) {
        new Object();
        a = p0;
        b = p1;
        c = p2;
        d = p4;
        e = p5;
        return;
    }

    public final void a(Function1 p0) {
        p0.invoke(this);
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_24;
        if (if-eqz(f)) goto L_24;
        f.iterator();
      L_14:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24;
        ArrayList.iterator(..).next();
        Iterator.next(..).a(p0);
      L_24:
        return;
    }

}


// ============================================================
// CLASS: io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode$getSemanticsConfigurationMethod$2
// ============================================================
package io.sentry.android.replay.viewhierarchy;

final class ComposeViewHierarchyNode$getSemanticsConfigurationMethod$2 extends Lambda {
    public static final ComposeViewHierarchyNode$getSemanticsConfigurationMethod$2 d;

    static <clinit>() {
        new Lambda(0);
        d = new Lambda(..);
        return;
    }

    public final Object invoke() {
        i.class.getDeclaredMethod("G", 0);
        Class.getDeclaredMethod(..).setAccessible(1);
        return Class.getDeclaredMethod(..);
        return 0;
    }

}

