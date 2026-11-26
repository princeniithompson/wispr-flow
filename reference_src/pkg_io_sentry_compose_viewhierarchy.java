// Package bundle: io.sentry.compose.viewhierarchy (1 classes)

// ============================================================
// CLASS: io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter
// ============================================================
package io.sentry.compose.viewhierarchy;

public final class ComposeViewHierarchyExporter {
    public final r0 a;
    public a b;
    public final AutoClosableReentrantLock c;

    public ComposeViewHierarchyExporter(r0 p0) {
        p0.getClass();
        new Object();
        a = p0;
        new ReentrantLock();
        c = new ReentrantLock(..);
        return;
    }

    public static void a(a p0, h0 p1, i p2) {
        p2.V();
        if (if-eqz(i.V(..))) goto L_88;
        new Object();
        p2.C();
        i.C(..).iterator();
      L_13:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        List.iterator(..).next();
        p0.a(a);
        if (if-eqz(a.a(..))) goto L_13;
        v = a.a(..);
      L_2a:
        ls2.f(c);
        Double.valueOf(v3, v4);
        B = Double.valueOf(..);
        Double.valueOf(v4, v5);
        L = Double.valueOf(..);
        Double.valueOf(b, d);
        A = Double.valueOf(..);
        Double.valueOf(c, a);
        w = Double.valueOf(..);
        if (if-nez(v)) goto L_5e;
      L_5e:
        e = "@Composable";
        if (if-nez(O)) goto L_6b;
        new ArrayList();
        O = new ArrayList(..);
      L_6b:
        O.getClass();
        O.add(new Object(..));
        p2.J();
      L_7a:
        if (if-ge(0, i)) goto L_88;
        ComposeViewHierarchyExporter.a(p0, new Object(..), d);
      L_88:
        return;
    }

}

