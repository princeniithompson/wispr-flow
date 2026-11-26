// Package bundle: io.sentry.protocol.profiling (3 classes)

// ============================================================
// CLASS: io.sentry.protocol.profiling.AppClass_414 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.protocol.profiling.AppClass_414
package io.sentry.protocol.profiling;

public final class AppClass_414 /* orig: a */ {
    public List d;
    public List e;
    public List i;
    public Map v;
    public ConcurrentHashMap w;

    public a() {
        new Object();
        new ArrayList();
        d = new ArrayList(..);
        new ArrayList();
        e = new ArrayList(..);
        new ArrayList();
        i = new ArrayList(..);
        new HashMap();
        v = new HashMap(..);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("samples");
        p0.w(p1, d);
        p0.q("stacks");
        p0.w(p1, e);
        p0.q("frames");
        p0.w(p1, i);
        p0.q("thread_metadata");
        p0.w(p1, v);
        if (if-eqz(w)) goto L_4b;
        w.keySet();
        Map.keySet(..).iterator();
      L_39:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        Set.iterator(..).next();
        xp5.A(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_4b:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.profiling.AppClass_415 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.protocol.profiling.AppClass_415
package io.sentry.protocol.profiling;

public final class AppClass_415 /* orig: b */ {
    public double d;
    public int e;
    public String i;
    public HashMap v;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("timestamp");
        BigDecimal.valueOf(d, v1);
        BigDecimal.valueOf(..).setScale(6, RoundingMode.DOWN);
        p0.w(p1, BigDecimal.setScale(..));
        p0.q("stack_id");
        Integer.valueOf(e);
        p0.w(p1, Integer.valueOf(..));
        if (if-eqz(i)) goto L_36;
        p0.q("thread_id");
        p0.w(p1, i);
      L_36:
        if (if-eqz(v)) goto L_54;
        Map.keySet();
        Map.keySet(..).iterator();
      L_42:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_54;
        Set.iterator(..).next();
        xp5.z(v, Iterator.next(..), p0, Iterator.next(..), p1);
      L_54:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.protocol.profiling.AppClass_416 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.protocol.profiling.AppClass_416
package io.sentry.protocol.profiling;

public final class AppClass_416 /* orig: c */ {
    public String d;
    public int e;
    public HashMap i;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        if (if-eqz(d)) goto L_13;
        p0.q("name");
        p0.w(p1, d);
      L_13:
        p0.q("priority");
        Integer.valueOf(e);
        p0.w(p1, Integer.valueOf(..));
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

