// Package bundle: io.sentry.rrweb (13 classes)

// ============================================================
// CLASS: io.sentry.rrweb.RRWebEventType
// ============================================================
package io.sentry.rrweb;

public final class RRWebEventType extends Enum {
    private static final RRWebEventType[] $VALUES;
    public static final RRWebEventType Custom;
    public static final RRWebEventType DomContentLoaded;
    public static final RRWebEventType FullSnapshot;
    public static final RRWebEventType IncrementalSnapshot;
    public static final RRWebEventType Load;
    public static final RRWebEventType Meta;
    public static final RRWebEventType Plugin;

    private static RRWebEventType[] $values() {
        return v0;
    }

    static <clinit>() {
        new RRWebEventType("DomContentLoaded", 0);
        DomContentLoaded = new RRWebEventType(..);
        new RRWebEventType("Load", 1);
        Load = new RRWebEventType(..);
        new RRWebEventType("FullSnapshot", 2);
        FullSnapshot = new RRWebEventType(..);
        new RRWebEventType("IncrementalSnapshot", 3);
        IncrementalSnapshot = new RRWebEventType(..);
        new RRWebEventType("Meta", 4);
        Meta = new RRWebEventType(..);
        new RRWebEventType("Custom", 5);
        Custom = new RRWebEventType(..);
        new RRWebEventType("Plugin", 6);
        Plugin = new RRWebEventType(..);
        RRWebEventType.$values();
        $VALUES = RRWebEventType.$values(..);
        return;
    }

    private RRWebEventType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RRWebEventType valueOf(String p0) {
        Enum.valueOf(RRWebEventType.class, p0);
        return Enum.valueOf(..);
    }

    public static RRWebEventType[] values() {
        RRWebEventType.$VALUES.clone();
        return RRWebEventType[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.ordinal();
        p0.v(v0, v1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_417 (orig: a)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_417
package io.sentry.rrweb;

public final class AppClass_417 /* orig: a */ extends b {
    public String A;
    public String B;
    public SentryLevel L;
    public ConcurrentHashMap M;
    public HashMap N;
    public ConcurrentHashMap O;
    public ConcurrentHashMap P;
    public String i;
    public double v;
    public String w;

    public a() {
        new b(RRWebEventType.Custom);
        i = "breadcrumb";
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v3);
        p0.q("data");
        p0.k();
        p0.q("tag");
        p0.z(i);
        p0.q("payload");
        p0.k();
        if (if-eqz(w)) goto L_3f;
        p0.q("type");
        p0.z(w);
      L_3f:
        p0.q("timestamp");
        BigDecimal.valueOf(v, "timestamp");
        p0.w(p1, BigDecimal.valueOf(..));
        if (if-eqz(A)) goto L_59;
        p0.q("category");
        p0.z(A);
      L_59:
        if (if-eqz(B)) goto L_67;
        p0.q("message");
        p0.z(B);
      L_67:
        if (if-eqz(L)) goto L_75;
        p0.q("level");
        p0.w(p1, L);
      L_75:
        if (if-eqz(M)) goto L_81;
        p0.q("data");
        p0.w(p1, M);
      L_81:
        if (if-eqz(O)) goto L_9f;
        O.keySet();
        Map.keySet(..).iterator();
      L_8d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9f;
        Set.iterator(..).next();
        xp5.A(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_9f:
        p0.m();
        if (if-eqz(P)) goto L_c0;
        P.keySet();
        Map.keySet(..).iterator();
      L_ae:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c0;
        Set.iterator(..).next();
        xp5.A(P, Iterator.next(..), p0, Iterator.next(..), p1);
      L_c0:
        p0.m();
        if (if-eqz(N)) goto L_e1;
        N.keySet();
        Map.keySet(..).iterator();
      L_cf:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e1;
        Set.iterator(..).next();
        xp5.z(N, Iterator.next(..), p0, Iterator.next(..), p1);
      L_e1:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_418 (orig: b)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_418
package io.sentry.rrweb;

public abstract class AppClass_418 /* orig: b */ {
    public RRWebEventType d;
    public long e;

    public b(RRWebEventType p0) {
        new Object();
        d = p0;
        System.currentTimeMillis();
        e = System.currentTimeMillis(..);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-nez(v1)) goto L_1b;
        if (if-ne(d, d)) goto L_1b;
        return 1;
      L_1b:
        return 0;
    }

    public int hashCode() {
        Long.valueOf(e, v2);
        Arrays.hashCode(v3);
        return Arrays.hashCode(..);
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_419 (orig: c)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_419
package io.sentry.rrweb;

public abstract class AppClass_419 /* orig: c */ extends b {
    public RRWebIncrementalSnapshotEvent$IncrementalSource i;

    public c(RRWebIncrementalSnapshotEvent$IncrementalSource p0) {
        new b(RRWebEventType.IncrementalSnapshot);
        i = p0;
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_420 (orig: d)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_420
package io.sentry.rrweb;

public final class AppClass_420 /* orig: d */ extends c {
    public float A;
    public float B;
    public int L;
    public int M;
    public HashMap N;
    public HashMap O;
    public RRWebInteractionEvent$InteractionType v;
    public int w;

    public d() {
        new c(RRWebIncrementalSnapshotEvent$IncrementalSource.MouseInteraction);
        L = 2;
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v2);
        p0.q("data");
        p0.k();
        p0.q("source");
        p0.w(p1, i);
        p0.q("type");
        p0.w(p1, v);
        p0.q("id");
        p0.v(w, i);
        p0.q("x");
        p0.u(A, i);
        p0.q("y");
        p0.u(B, i);
        p0.q("pointerType");
        p0.v(L, i);
        p0.q("pointerId");
        p0.v(M, i);
        if (if-eqz(O)) goto L_88;
        O.keySet();
        Map.keySet(..).iterator();
      L_76:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_88;
        Set.iterator(..).next();
        xp5.z(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_88:
        p0.m();
        if (if-eqz(N)) goto L_a9;
        N.keySet();
        Map.keySet(..).iterator();
      L_97:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a9;
        Set.iterator(..).next();
        xp5.z(N, Iterator.next(..), p0, Iterator.next(..), p1);
      L_a9:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_421 (orig: e)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_421
package io.sentry.rrweb;

public final class AppClass_421 /* orig: e */ {
    public int d;
    public float e;
    public float i;
    public long v;
    public HashMap w;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("id");
        p0.v(d, v1);
        p0.q("x");
        p0.u(e, v1);
        p0.q("y");
        p0.u(i, v1);
        p0.q("timeOffset");
        p0.v(v, v1);
        if (if-eqz(w)) goto L_4e;
        w.keySet();
        Map.keySet(..).iterator();
      L_3c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4e;
        Set.iterator(..).next();
        xp5.z(w, Iterator.next(..), p0, Iterator.next(..), p1);
      L_4e:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_422 (orig: f)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_422
package io.sentry.rrweb;

public final class AppClass_422 /* orig: f */ extends c {
    public HashMap A;
    public HashMap B;
    public int v;
    public List w;

    public f() {
        new c(RRWebIncrementalSnapshotEvent$IncrementalSource.TouchMove);
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v1);
        p0.q("data");
        p0.k();
        p0.q("source");
        p0.w(p1, i);
        if (if-eqz(w)) goto L_3f;
        w.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_3f;
        p0.q("positions");
        p0.w(p1, w);
      L_3f:
        p0.q("pointerId");
        p0.v(v, v1);
        if (if-eqz(B)) goto L_68;
        B.keySet();
        Map.keySet(..).iterator();
      L_56:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_68;
        Set.iterator(..).next();
        xp5.z(B, Iterator.next(..), p0, Iterator.next(..), p1);
      L_68:
        p0.m();
        if (if-eqz(A)) goto L_89;
        A.keySet();
        Map.keySet(..).iterator();
      L_77:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_89;
        Set.iterator(..).next();
        xp5.z(A, Iterator.next(..), p0, Iterator.next(..), p1);
      L_89:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_423 (orig: g)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_423
package io.sentry.rrweb;

public final class AppClass_423 /* orig: g */ extends b {
    public HashMap A;
    public String i;
    public int v;
    public int w;

    public g() {
        new b(RRWebEventType.Meta);
        i = "";
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_30;
        p0.getClass();
        if (if-eq(g.class, Object.getClass(..))) goto L_10;
      L_10:
        b.equals(p0);
        if (if-nez(b.equals(..))) goto L_17;
        return 0;
      L_17:
        if (if-ne(v, v)) goto L_30;
        if (if-ne(w, w)) goto L_30;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_30;
        return 1;
      L_30:
        return 0;
    }

    public final int hashCode() {
        b.hashCode();
        Integer.valueOf(b.hashCode(..));
        Integer.valueOf(v);
        Integer.valueOf(w);
        Arrays.hashCode(v3);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v1);
        p0.q("data");
        p0.k();
        p0.q("href");
        p0.z(i);
        p0.q("height");
        p0.v(v, v1);
        p0.q("width");
        p0.v(w, v1);
        if (if-eqz(A)) goto L_5f;
        A.keySet();
        Map.keySet(..).iterator();
      L_4d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        Set.iterator(..).next();
        xp5.z(A, Iterator.next(..), p0, Iterator.next(..), p1);
      L_5f:
        p0.m();
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_424 (orig: h)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_424
package io.sentry.rrweb;

public final class AppClass_424 /* orig: h */ extends b {
    public String i;
    public HashMap v;

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v1);
        p0.q("data");
        p0.k();
        p0.q("tag");
        p0.z(i);
        p0.q("payload");
        p0.k();
        if (if-eqz(v)) goto L_56;
        HashMap.keySet();
        HashMap.keySet(..).iterator();
      L_3f:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Set.iterator(..).next();
        HashMap.get(Iterator.next(..));
        p0.q(Iterator.next(..));
        p0.w(p1, HashMap.get(..));
      L_56:
        p0.m();
        p0.m();
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_425 (orig: i)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_425
package io.sentry.rrweb;

public final class AppClass_425 /* orig: i */ extends b {
    public double A;
    public double B;
    public ConcurrentHashMap L;
    public HashMap M;
    public ConcurrentHashMap N;
    public ConcurrentHashMap O;
    public String i;
    public String v;
    public String w;

    public i() {
        new b(RRWebEventType.Custom);
        i = "performanceSpan";
        return;
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v1);
        p0.q("data");
        p0.k();
        p0.q("tag");
        p0.z(i);
        p0.q("payload");
        p0.k();
        if (if-eqz(v)) goto L_41;
        p0.q("op");
        p0.z(v);
      L_41:
        if (if-eqz(w)) goto L_4f;
        p0.q("description");
        p0.z(w);
      L_4f:
        p0.q("startTimestamp");
        BigDecimal.valueOf(A, v2);
        p0.w(p1, BigDecimal.valueOf(..));
        p0.q("endTimestamp");
        BigDecimal.valueOf(B, v2);
        p0.w(p1, BigDecimal.valueOf(..));
        if (if-eqz(L)) goto L_77;
        p0.q("data");
        p0.w(p1, L);
      L_77:
        if (if-eqz(N)) goto L_95;
        N.keySet();
        Map.keySet(..).iterator();
      L_83:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_95;
        Set.iterator(..).next();
        xp5.A(N, Iterator.next(..), p0, Iterator.next(..), p1);
      L_95:
        p0.m();
        if (if-eqz(O)) goto L_b6;
        O.keySet();
        Map.keySet(..).iterator();
      L_a4:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b6;
        Set.iterator(..).next();
        xp5.A(O, Iterator.next(..), p0, Iterator.next(..), p1);
      L_b6:
        p0.m();
        if (if-eqz(M)) goto L_d7;
        M.keySet();
        Map.keySet(..).iterator();
      L_c5:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d7;
        Set.iterator(..).next();
        xp5.z(M, Iterator.next(..), p0, Iterator.next(..), p1);
      L_d7:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.AppClass_426 (orig: j)
// ============================================================
// Original DEX symbol: io.sentry.rrweb.AppClass_426
package io.sentry.rrweb;

public final class AppClass_426 /* orig: j */ extends b {
    public long A;
    public String B;
    public String L;
    public int M;
    public int N;
    public int O;
    public String P;
    public int Q;
    public int R;
    public int S;
    public HashMap T;
    public ConcurrentHashMap U;
    public ConcurrentHashMap V;
    public String i;
    public int v;
    public long w;

    public j() {
        new b(RRWebEventType.Custom);
        B = "h264";
        L = "mp4";
        P = "constant";
        i = "video";
        return;
    }

    public final boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_7c;
        p0.getClass();
        if (if-eq(j.class, Object.getClass(..))) goto L_10;
      L_10:
        b.equals(p0);
        if (if-nez(b.equals(..))) goto L_17;
        return 0;
      L_17:
        if (if-ne(v, v)) goto L_7c;
        if (if-nez(w)) goto L_7c;
        if (if-nez(A)) goto L_7c;
        if (if-ne(M, M)) goto L_7c;
        if (if-ne(N, N)) goto L_7c;
        if (if-ne(O, O)) goto L_7c;
        if (if-ne(Q, Q)) goto L_7c;
        if (if-ne(R, R)) goto L_7c;
        if (if-ne(S, S)) goto L_7c;
        a.q(i, i);
        if (if-eqz(a.q(..))) goto L_7c;
        a.q(B, B);
        if (if-eqz(a.q(..))) goto L_7c;
        a.q(L, L);
        if (if-eqz(a.q(..))) goto L_7c;
        a.q(P, P);
        if (if-eqz(a.q(..))) goto L_7c;
        return 1;
      L_7c:
        return 0;
    }

    public final int hashCode() {
        b.hashCode();
        Integer.valueOf(b.hashCode(..));
        Integer.valueOf(v);
        Long.valueOf(w, v5);
        Long.valueOf(A, v6);
        Integer.valueOf(M);
        Integer.valueOf(N);
        Integer.valueOf(O);
        Integer.valueOf(Q);
        Integer.valueOf(R);
        Integer.valueOf(S);
        Arrays.hashCode(v15);
        return Arrays.hashCode(..);
    }

    public final void serialize(w2 p0, r0 p1) {
        p0.k();
        p0.q("type");
        p0.w(p1, d);
        p0.q("timestamp");
        p0.v(e, v1);
        p0.q("data");
        p0.k();
        p0.q("tag");
        p0.z(i);
        p0.q("payload");
        p0.k();
        p0.q("segmentId");
        p0.v(v, v1);
        p0.q("size");
        p0.v(w, v1);
        p0.q("duration");
        p0.v(A, v1);
        p0.q("encoding");
        p0.z(B);
        p0.q("container");
        p0.z(L);
        p0.q("height");
        p0.v(M, v1);
        p0.q("width");
        p0.v(N, v1);
        p0.q("frameCount");
        p0.v(O, v1);
        p0.q("frameRate");
        p0.v(Q, v1);
        p0.q("frameRateType");
        p0.z(P);
        p0.q("left");
        p0.v(R, v1);
        p0.q("top");
        p0.v(S, v1);
        if (if-eqz(U)) goto L_d0;
        U.keySet();
        Map.keySet(..).iterator();
      L_be:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_d0;
        Set.iterator(..).next();
        xp5.A(U, Iterator.next(..), p0, Iterator.next(..), p1);
      L_d0:
        p0.m();
        if (if-eqz(V)) goto L_f1;
        V.keySet();
        Map.keySet(..).iterator();
      L_df:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f1;
        Set.iterator(..).next();
        xp5.A(V, Iterator.next(..), p0, Iterator.next(..), p1);
      L_f1:
        p0.m();
        if (if-eqz(T)) goto L_112;
        T.keySet();
        Map.keySet(..).iterator();
      L_100:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_112;
        Set.iterator(..).next();
        xp5.z(T, Iterator.next(..), p0, Iterator.next(..), p1);
      L_112:
        p0.m();
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.RRWebIncrementalSnapshotEvent$IncrementalSource
// ============================================================
package io.sentry.rrweb;

public final class RRWebIncrementalSnapshotEvent$IncrementalSource extends Enum {
    private static final RRWebIncrementalSnapshotEvent$IncrementalSource[] $VALUES;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource AdoptedStyleSheet;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource CanvasMutation;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource CustomElement;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Drag;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Font;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Input;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Log;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource MediaInteraction;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource MouseInteraction;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource MouseMove;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Mutation;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Scroll;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource Selection;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource StyleDeclaration;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource StyleSheetRule;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource TouchMove;
    public static final RRWebIncrementalSnapshotEvent$IncrementalSource ViewportResize;

    private static RRWebIncrementalSnapshotEvent$IncrementalSource[] $values() {
        return v0;
    }

    static <clinit>() {
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Mutation", 0);
        Mutation = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("MouseMove", 1);
        MouseMove = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("MouseInteraction", 2);
        MouseInteraction = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Scroll", 3);
        Scroll = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("ViewportResize", 4);
        ViewportResize = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Input", 5);
        Input = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("TouchMove", 6);
        TouchMove = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("MediaInteraction", 7);
        MediaInteraction = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("StyleSheetRule", 8);
        StyleSheetRule = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("CanvasMutation", 9);
        CanvasMutation = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Font", 10);
        Font = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Log", 11);
        Log = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Drag", 12);
        Drag = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("StyleDeclaration", 13);
        StyleDeclaration = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("Selection", 14);
        Selection = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("AdoptedStyleSheet", 15);
        AdoptedStyleSheet = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        new RRWebIncrementalSnapshotEvent$IncrementalSource("CustomElement", 16);
        CustomElement = new RRWebIncrementalSnapshotEvent$IncrementalSource(..);
        RRWebIncrementalSnapshotEvent$IncrementalSource.$values();
        $VALUES = RRWebIncrementalSnapshotEvent$IncrementalSource.$values(..);
        return;
    }

    private RRWebIncrementalSnapshotEvent$IncrementalSource(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RRWebIncrementalSnapshotEvent$IncrementalSource valueOf(String p0) {
        Enum.valueOf(RRWebIncrementalSnapshotEvent$IncrementalSource.class, p0);
        return Enum.valueOf(..);
    }

    public static RRWebIncrementalSnapshotEvent$IncrementalSource[] values() {
        RRWebIncrementalSnapshotEvent$IncrementalSource[].clone();
        return RRWebIncrementalSnapshotEvent$IncrementalSource[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.ordinal();
        p0.v(v0, v1);
        return;
    }

}


// ============================================================
// CLASS: io.sentry.rrweb.RRWebInteractionEvent$InteractionType
// ============================================================
package io.sentry.rrweb;

public final class RRWebInteractionEvent$InteractionType extends Enum {
    private static final RRWebInteractionEvent$InteractionType[] $VALUES;
    public static final RRWebInteractionEvent$InteractionType Blur;
    public static final RRWebInteractionEvent$InteractionType Click;
    public static final RRWebInteractionEvent$InteractionType ContextMenu;
    public static final RRWebInteractionEvent$InteractionType DblClick;
    public static final RRWebInteractionEvent$InteractionType Focus;
    public static final RRWebInteractionEvent$InteractionType MouseDown;
    public static final RRWebInteractionEvent$InteractionType MouseUp;
    public static final RRWebInteractionEvent$InteractionType TouchCancel;
    public static final RRWebInteractionEvent$InteractionType TouchEnd;
    public static final RRWebInteractionEvent$InteractionType TouchMove_Departed;
    public static final RRWebInteractionEvent$InteractionType TouchStart;

    private static RRWebInteractionEvent$InteractionType[] $values() {
        return v0;
    }

    static <clinit>() {
        new RRWebInteractionEvent$InteractionType("MouseUp", 0);
        MouseUp = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("MouseDown", 1);
        MouseDown = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("Click", 2);
        Click = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("ContextMenu", 3);
        ContextMenu = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("DblClick", 4);
        DblClick = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("Focus", 5);
        Focus = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("Blur", 6);
        Blur = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("TouchStart", 7);
        TouchStart = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("TouchMove_Departed", 8);
        TouchMove_Departed = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("TouchEnd", 9);
        TouchEnd = new RRWebInteractionEvent$InteractionType(..);
        new RRWebInteractionEvent$InteractionType("TouchCancel", 10);
        TouchCancel = new RRWebInteractionEvent$InteractionType(..);
        RRWebInteractionEvent$InteractionType.$values();
        $VALUES = RRWebInteractionEvent$InteractionType.$values(..);
        return;
    }

    private RRWebInteractionEvent$InteractionType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RRWebInteractionEvent$InteractionType valueOf(String p0) {
        Enum.valueOf(RRWebInteractionEvent$InteractionType.class, p0);
        return Enum.valueOf(..);
    }

    public static RRWebInteractionEvent$InteractionType[] values() {
        RRWebInteractionEvent$InteractionType[].clone();
        return RRWebInteractionEvent$InteractionType[].clone(..);
    }

    public void serialize(w2 p0, r0 p1) {
        Enum.ordinal();
        p0.v(v0, v1);
        return;
    }

}

