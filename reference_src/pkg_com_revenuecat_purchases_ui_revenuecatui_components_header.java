// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.header (2 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.header.HeaderComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.header;

public final class HeaderComponentViewKt {
    public static final void HeaderComponentView(HeaderComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, yo0 p4, int p5, int p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.g0(912420189);
        if (if-eqz(912420189)) goto L_1e;
      L_1e:
        if (if-nez(912420189)) goto L_2f;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2c;
      L_2c:
      L_2d:
      L_2f:
      L_30:
        if (if-eqz(v2)) goto L_39;
      L_36:
      L_39:
        if (if-nez(p1)) goto L_36;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_48;
      L_48:
      L_4a:
      L_4b:
        if (if-eqz(16)) goto L_54;
      L_51:
      L_54:
        if (if-nez(p2)) goto L_51;
        p4.h(p2);
        if (if-eqz(gp0.h(..))) goto L_63;
      L_63:
      L_65:
      L_66:
        if (if-eqz(128)) goto L_6f;
      L_6c:
      L_6f:
        if (if-nez(p3)) goto L_6c;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7e;
      L_7e:
      L_80:
      L_81:
        if (if-ne(1024, 1170)) goto L_93;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_8e;
      L_8e:
        p4.Y();
      L_93:
        if (if-eqz(p3)) goto L_99;
      L_99:
      L_9a:
        p0.getStackComponentStyle();
        StackComponentViewKt.StackComponentView(HeaderComponentStyle.getStackComponentStyle(..), p1, p2, p3, 0, 0, 0, 0, 0, p4, p5, 496);
      L_af:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_c2;
        new HeaderComponentViewKt$HeaderComponentView$1(p0, p1, p2, p3, p5, p6);
        d = new HeaderComponentViewKt$HeaderComponentView$1(..);
      L_c2:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.header.HeaderComponentViewKt$HeaderComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.header;

final class HeaderComponentViewKt$HeaderComponentView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final HeaderComponentStyle $style;

    public HeaderComponentViewKt$HeaderComponentView$1(HeaderComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, int p4, int p5) {
        $style = p0;
        $state = p1;
        $clickHandler = p2;
        $modifier = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        HeaderComponentViewKt$HeaderComponentView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        HeaderComponentViewKt.HeaderComponentView($style, $state, $clickHandler, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}

