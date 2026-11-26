// Package bundle: io.sentry.compose.gestures (1 classes)

// ============================================================
// CLASS: io.sentry.compose.gestures.ComposeGestureTargetLocator
// ============================================================
package io.sentry.compose.gestures;

public final class ComposeGestureTargetLocator {
    public final r0 a;
    public a b;
    public final AutoClosableReentrantLock c;

    public ComposeGestureTargetLocator(r0 p0) {
        p0.getClass();
        new Object();
        a = p0;
        new ReentrantLock();
        c = new ReentrantLock(..);
        x4.d();
        x4.d(..).b("maven:io.sentry:sentry-compose", "8.30.0");
        return;
    }

    public final b a(View p0, float p1, float p2, UiElement$Type p3) {
        p3.getClass();
        if (if-nez(v3)) goto L_12;
      L_12:
        if (if-nez(b)) goto L_37;
        c.a();
        if (if-nez(b)) goto L_2d;
        new a(a);
        b = new a(..);
      L_2d:
        vy4.l(AutoClosableReentrantLock.a(..), 0);
      L_31:
        throw this;
        vy4.l(AutoClosableReentrantLock.a(..), this);
        throw this;
      L_37:
        Owner.getRoot();
        new LinkedList();
        new LinkedList(..).add(Owner.getRoot(..));
      L_47:
        new LinkedList(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_202;
        new LinkedList(..).poll();
        if (if-nez(LinkedList.poll(..))) goto L_56;
      L_56:
        LinkedList.poll(..).V();
        if (if-eqz(i.V(..))) goto L_1e9;
        c.getClass();
        if (if-nez(c)) goto L_6d;
        ls2.q(c);
      L_6d:
        ls2.q(..).m();
        ls2.q(..).m();
        ls2.q(..).D(c, 1);
        if (if-gez(v15)) goto L_8f;
      L_8f:
        if (if-lez(v15)) goto L_94;
      L_94:
        if (if-gez(0)) goto L_9b;
      L_9b:
        if (if-lez(0)) goto L_a0;
      L_a0:
        if (if-gez(v17)) goto L_a9;
      L_a9:
        if (if-lez(v17)) goto L_ae;
      L_ae:
      L_af:
        if (if-gez(t53.D(..))) goto L_b6;
      L_b6:
      L_b7:
        if (if-lez(d)) goto L_bc;
      L_bc:
      L_bd:
        if (if-nez(d)) goto L_c2;
      L_c2:
        if (if-nez(d)) goto L_ce;
      L_c6:
      L_ce:
        nx3.l(t53.m(..), t53.m(..));
        ls2.q(..).F(nx3.l(..), 0);
        nx3.l(0, t53.m(..));
        ls2.q(..).F(nx3.l(..), t53.m(..));
        nx3.l(0, d);
        ls2.q(..).F(nx3.l(..), 0);
        nx3.l(t53.m(..), d);
        ls2.q(..).F(nx3.l(..), d);
        f54.f(t53.F(..), v18);
        f54.f(t53.F(..), t53.m(..));
        f54.f(t53.F(..), ls2.q(..));
        f54.f(t53.F(..), 0);
        Math.min(f54.f(..), f54.f(..));
        Math.min(f54.f(..), Math.min(..));
        Math.min(f54.f(..), Math.min(..));
        Math.max(f54.f(..), f54.f(..));
        Math.max(f54.f(..), Math.max(..));
        Math.max(f54.f(..), Math.max(..));
        f54.g(t53.F(..), v18);
        f54.g(t53.F(..), t53.m(..));
        f54.g(t53.F(..), ls2.q(..));
        f54.g(t53.F(..), 0);
        Math.min(f54.g(..), f54.g(..));
        Math.min(f54.g(..), Math.min(..));
        Math.min(f54.g(..), Math.min(..));
        Math.max(f54.g(..), f54.g(..));
        Math.max(f54.g(..), Math.max(..));
        Math.max(f54.g(..), Math.max(..));
        new z05(Math.min(..), Math.min(..), Math.max(..), Math.max(..));
      L_14a:
        nx3.l(p1, p2);
        new z05(..).a(nx3.l(..), ls2.q(..));
        if (if-eqz(z05.a(..))) goto L_1ef;
        LinkedList.poll(..).C();
        i.C(..).size();
      L_160:
        if (if-ge(0, Collection.size(..))) goto L_1d5;
        i.C(..).get(0);
        b.getClass();
        b.a(a);
        if (if-eqz(a.a(..))) goto L_176;
      L_176:
        if (if-eqz(a.a(..))) goto L_1ae;
        a.A0();
        kg5.A0(..).iterator();
      L_186:
        SemanticsConfiguration.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d2;
        SemanticsConfiguration.iterator(..).next();
        Iterator.next(..).getKey();
        "ScrollBy".equals(a);
        if (if-eqz(Object.equals(..))) goto L_1a4;
      L_1a4:
        "OnClick".equals(a);
        if (if-eqz(Object.equals(..))) goto L_186;
      L_1ae:
        SemanticsConfiguration.iterator(..).getClass();
        Object.getClass(..).getName();
        Object.equals(Class.getName(..));
        if (if-nez(Object.equals(..))) goto L_1d1;
        Object.equals(Class.getName(..));
        if (if-eqz(Object.equals(..))) goto L_1c7;
      L_1c7:
        Object.equals(Class.getName(..));
        if (if-eqz(Object.equals(..))) goto L_1d2;
      L_1d1:
      L_1d2:
      L_1d5:
        if (if-eqz(1)) goto L_1dd;
        if (if-ne(p3, UiElement$Type.CLICKABLE)) goto L_1dd;
      L_1dd:
      L_1df:
        if (if-eqz(1)) goto L_1e7;
        if (if-ne(p3, UiElement$Type.SCROLLABLE)) goto L_1e7;
      L_1e7:
      L_1e9:
      L_1ef:
      L_1f1:
        LinkedList.poll(..).J();
        i.J(..).g();
        new LinkedList(..).addAll(xy3.g(..));
      L_202:
      L_208:
        if (if-nez(0)) goto L_20b;
      L_20a:
        return Collection.size(..);
      L_20b:
        new b(0, 0, 0, 0, "jetpack_compose");
        return new b(..);
    }

}

