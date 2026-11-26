// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter (2 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter.StickyFooterComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter;

public final class StickyFooterComponentViewKt {
    public static final void StickyFooterComponentView(StickyFooterComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.g0(639569730);
        if (if-eqz(639569730)) goto L_21;
      L_21:
        if (if-nez(p0)) goto L_32;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2f;
      L_2f:
      L_30:
      L_32:
      L_35:
        if (if-eqz(v4)) goto L_3e;
      L_3e:
        if (if-nez(v4)) goto L_50;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4d;
      L_4d:
      L_4f:
      L_50:
        if (if-eqz(16)) goto L_59;
      L_59:
        if (if-nez(16)) goto L_6b;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_68;
      L_68:
      L_6a:
      L_6b:
        if (if-eqz(128)) goto L_74;
      L_71:
      L_74:
        if (if-nez(p3)) goto L_71;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_83;
      L_83:
      L_85:
      L_86:
        if (if-eqz(1024)) goto L_8d;
      L_8d:
        if (if-nez(v10)) goto L_a8;
        if (if-nez(32768)) goto L_9c;
        p5.f(p4);
      L_9c:
        p5.h(p4);
      L_a0:
        if (if-eqz(gp0.h(..))) goto L_a5;
      L_a5:
      L_a7:
      L_a8:
        if (if-ne(8192, 9362)) goto L_bd;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_b5;
      L_b5:
        p5.Y();
      L_bd:
        if (if-eqz(p3)) goto L_c3;
      L_c3:
      L_c4:
        if (if-eqz(1024)) goto L_cd;
        new p70(10);
      L_cd:
        p0.getStackComponentStyle();
        StackComponentViewKt.StackComponentView(StickyFooterComponentStyle.getStackComponentStyle(..), p1, p2, p4, 0, 0, 0, 0, new p70(..), p5, v17, 240);
      L_e8:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_fc;
        new StickyFooterComponentViewKt$StickyFooterComponentView$2(p0, p1, p2, p4, new p70(..), p6, p7);
        d = new StickyFooterComponentViewKt$StickyFooterComponentView$2(..);
      L_fc:
        return;
    }

    private static final void StickyFooterComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        StickyFooterComponentViewKt.StickyFooterComponentView$lambda$0(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter.StickyFooterComponentViewKt$StickyFooterComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stickyfooter;

final class StickyFooterComponentViewKt$StickyFooterComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final StickyFooterComponentStyle $style;

    public StickyFooterComponentViewKt$StickyFooterComponentView$2(StickyFooterComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
        $style = p0;
        $state = p1;
        $clickHandler = p2;
        $modifier = p3;
        $componentInteractionTracker = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StickyFooterComponentViewKt$StickyFooterComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StickyFooterComponentViewKt.StickyFooterComponentView($style, $state, $clickHandler, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}

