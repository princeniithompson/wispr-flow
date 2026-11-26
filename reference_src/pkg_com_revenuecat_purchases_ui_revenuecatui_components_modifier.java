// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.modifier (36 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.AspectRatio
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class AspectRatio {
    public static final int $stable;
    private final boolean matchHeightConstraintsFirst;
    private final float ratio;

    public AspectRatio(float p0, boolean p1) {
        new Object();
        ratio = p0;
        matchHeightConstraintsFirst = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Float.compare(ratio, ratio);
        if (if-eqz(Float.compare(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(matchHeightConstraintsFirst, matchHeightConstraintsFirst)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return matchHeightConstraintsFirst;
    }

    public final float getRatio() {
        return ratio;
    }

    public int hashCode() {
        Float.hashCode(ratio);
        Boolean.hashCode(matchHeightConstraintsFirst);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AspectRatio(ratio=");
        new StringBuilder(..).append(ratio);
        new StringBuilder(..).append(", matchHeightConstraintsFirst=");
        sx2.s(new StringBuilder(..), matchHeightConstraintsFirst, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.AspectRatioKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class AspectRatioKt {
    public static final av3 aspectRatio(av3 p0, AspectRatio p1) {
        p0.getClass();
        p1.getClass();
        p1.getRatio();
        p1.getMatchHeightConstraintsFirst();
        u26.f(xu3.d, AspectRatio.getRatio(..), AspectRatio.getMatchHeightConstraintsFirst(..));
        p0.then(u26.f(..));
        return av3.then(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BackgroundKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class BackgroundKt {
    public static final av3 background(av3 p0, BackgroundStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_18;
        p1.unbox-impl();
        BackgroundKt.background(p0, BackgroundStyle$Color.unbox-impl(..), p2);
        return BackgroundKt.background(..);
      L_18:
        if (if-eqz(v0)) goto L_31;
        nx3.w(BackgroundKt.background(..), p2);
        BackgroundStyle$Color.unbox-impl(..).getPainter();
        BackgroundStyle$Color.unbox-impl(..).getContentScale();
        BackgroundKt.drawImageBehind(nx3.w(..), BackgroundStyle$Image.getPainter(..), BackgroundStyle$Image.getContentScale(..), g26.w);
        return BackgroundKt.drawImageBehind(..);
      L_31:
        if (if-eqz(BackgroundStyle$Image.getContentScale(..))) goto L_36;
        return BackgroundKt.drawImageBehind(..);
      L_36:
        ra0.d();
        return 0;
    }

    public static final av3 background(av3 p0, ColorStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_18;
        p1.unbox-impl();
        nx3.q(p0, ColorStyle$Solid.unbox-impl(..), v1, p2);
        return nx3.q(..);
      L_18:
        if (if-eqz(ColorStyle$Solid.unbox-impl(..))) goto L_27;
        p1.unbox-impl();
        nx3.o(nx3.q(..), ColorStyle$Gradient.unbox-impl(..), p2);
        return nx3.o(..);
      L_27:
        ra0.d();
        return 0;
    }

    public static av3 background$default(av3 p0, BackgroundStyle p1, ek5 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        BackgroundKt.background(p0, p1, np3.O);
        return BackgroundKt.background(..);
    }

    public static av3 background$default(av3 p0, ColorStyle p1, ek5 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        BackgroundKt.background(p0, p1, np3.O);
        return BackgroundKt.background(..);
    }

    private static final av3 drawImageBehind(av3 p0, mf4 p1, ku0 p2, za p3) {
        new BackgroundKt$drawImageBehind$1(p1, p2, p3);
        qa7.y(p0, new BackgroundKt$drawImageBehind$1(..));
        return qa7.y(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class BorderKt {
    private static final void Border_Preview_LinearGradient(ek5 p0, yo0 p1, int p2) {
        p1.g0(-1213727402);
        if (if-nez(-1213727402)) goto L_18;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-ne(p2, 2)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
      L_28:
        b.k(xu3.d, 100.0f);
        nx3.q(b.k(..), wk0.g, v2, np3.O);
        dd0.i0(wk0.k, v5);
        new ColorInfo$Gradient$Point(dd0.i0(..), 10.0f);
        dd0.e(0, 102, 255);
        dd0.i0(dd0.e(..), 255);
        new ColorInfo$Gradient$Point(dd0.i0(..), 30.0f);
        dd0.e(160, 0, 160);
        dd0.i0(dd0.e(..), v10);
        new ColorInfo$Gradient$Point(dd0.i0(..), 80.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(135.0f, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        new BorderStyle(10.0f, ColorStyleKt.toColorStyle(..), 0);
        BorderKt.border(nx3.q(..), new BorderStyle(..), p0);
        x40.a(BorderKt.border(..), p1, 0);
      L_8a:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_97;
        new BorderKt$Border_Preview_LinearGradient$1(p0, p2);
        d = new BorderKt$Border_Preview_LinearGradient$1(..);
      L_97:
        return;
    }

    private static final void Border_Preview_LinearGradientCircle(yo0 p0, int p1) {
        p0.g0(-873280999);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        BorderKt.Border_Preview_LinearGradient(f95.a, p0, 0);
      L_1b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_28;
        new BorderKt$Border_Preview_LinearGradientCircle$1(p1);
        d = new BorderKt$Border_Preview_LinearGradientCircle$1(..);
      L_28:
        return;
    }

    private static final void Border_Preview_LinearGradientSquare(yo0 p0, int p1) {
        p0.g0(328570534);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        BorderKt.Border_Preview_LinearGradient(np3.O, p0, 6);
      L_1b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_28;
        new BorderKt$Border_Preview_LinearGradientSquare$1(p1);
        d = new BorderKt$Border_Preview_LinearGradientSquare$1(..);
      L_28:
        return;
    }

    private static final void Border_Preview_RadialGradient(ek5 p0, yo0 p1, int p2) {
        p1.g0(-1379549156);
        if (if-nez(-1379549156)) goto L_18;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-ne(p2, 2)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
      L_28:
        b.k(xu3.d, 100.0f);
        nx3.q(b.k(..), wk0.g, v2, np3.O);
        dd0.i0(wk0.k, v5);
        new ColorInfo$Gradient$Point(dd0.i0(..), 80.0f);
        dd0.e(0, 102, 255);
        dd0.i0(dd0.e(..), 255);
        new ColorInfo$Gradient$Point(dd0.i0(..), 90.0f);
        dd0.e(160, 0, 160);
        dd0.i0(dd0.e(..), v9);
        new ColorInfo$Gradient$Point(dd0.i0(..), 96.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Radial(b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Radial(..));
        new BorderStyle(10.0f, ColorStyleKt.toColorStyle(..), 0);
        BorderKt.border(nx3.q(..), new BorderStyle(..), p0);
        x40.a(BorderKt.border(..), p1, 0);
      L_8a:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_97;
        new BorderKt$Border_Preview_RadialGradient$1(p0, p2);
        d = new BorderKt$Border_Preview_RadialGradient$1(..);
      L_97:
        return;
    }

    private static final void Border_Preview_RadialGradientCircle(yo0 p0, int p1) {
        p0.g0(-1718788077);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        BorderKt.Border_Preview_RadialGradient(f95.a, p0, 0);
      L_1b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_28;
        new BorderKt$Border_Preview_RadialGradientCircle$1(p1);
        d = new BorderKt$Border_Preview_RadialGradientCircle$1(..);
      L_28:
        return;
    }

    private static final void Border_Preview_RadialGradientSquare(yo0 p0, int p1) {
        p0.g0(-516936544);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        BorderKt.Border_Preview_RadialGradient(np3.O, p0, 6);
      L_1b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_28;
        new BorderKt$Border_Preview_RadialGradientSquare$1(p1);
        d = new BorderKt$Border_Preview_RadialGradientSquare$1(..);
      L_28:
        return;
    }

    private static final void Border_Preview_Solid(yo0 p0, int p1) {
        p0.g0(-1171018009);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        nx3.q(b.k(..), wk0.g, v2, np3.O);
        ColorStyle$Solid.constructor-impl(wk0.i, np3.O);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), np3.O);
        new BorderStyle(10.0f, ColorStyle$Solid.box-impl(..), 0);
        BorderKt.border$default(nx3.q(..), new BorderStyle(..), 0, 2, 0);
        x40.a(BorderKt.border$default(..), p0, 6);
      L_40:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4d;
        new BorderKt$Border_Preview_Solid$1(p1);
        d = new BorderKt$Border_Preview_Solid$1(..);
      L_4d:
        return;
    }

    private static final void Border_Preview_SolidCircle(yo0 p0, int p1) {
        p0.g0(2094328983);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        nx3.q(b.k(..), wk0.g, v2, np3.O);
        ColorStyle$Solid.constructor-impl(wk0.i, np3.O);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), np3.O);
        new BorderStyle(10.0f, ColorStyle$Solid.box-impl(..), 0);
        BorderKt.border(nx3.q(..), new BorderStyle(..), f95.a);
        x40.a(BorderKt.border(..), p0, 0);
      L_41:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4e;
        new BorderKt$Border_Preview_SolidCircle$1(p1);
        d = new BorderKt$Border_Preview_SolidCircle$1(..);
      L_4e:
        return;
    }

    private static final void Border_Preview_SolidThin(yo0 p0, int p1) {
        p0.g0(471558496);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        nx3.q(b.k(..), wk0.g, v2, np3.O);
        ColorStyle$Solid.constructor-impl(wk0.i, np3.O);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), np3.O);
        new BorderStyle(2.0f, ColorStyle$Solid.box-impl(..), 0);
        BorderKt.border$default(nx3.q(..), new BorderStyle(..), 0, 2, 0);
        x40.a(BorderKt.border$default(..), p0, 6);
      L_40:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_4d;
        new BorderKt$Border_Preview_SolidThin$1(p1);
        d = new BorderKt$Border_Preview_SolidThin$1(..);
      L_4d:
        return;
    }

    public static final void access$Border_Preview_LinearGradient(ek5 p0, yo0 p1, int p2) {
        BorderKt.Border_Preview_LinearGradient(p0, p1, p2);
        return;
    }

    public static final void access$Border_Preview_LinearGradientCircle(yo0 p0, int p1) {
        BorderKt.Border_Preview_LinearGradientCircle(p0, p1);
        return;
    }

    public static final void access$Border_Preview_LinearGradientSquare(yo0 p0, int p1) {
        BorderKt.Border_Preview_LinearGradientSquare(p0, p1);
        return;
    }

    public static final void access$Border_Preview_RadialGradient(ek5 p0, yo0 p1, int p2) {
        BorderKt.Border_Preview_RadialGradient(p0, p1, p2);
        return;
    }

    public static final void access$Border_Preview_RadialGradientCircle(yo0 p0, int p1) {
        BorderKt.Border_Preview_RadialGradientCircle(p0, p1);
        return;
    }

    public static final void access$Border_Preview_RadialGradientSquare(yo0 p0, int p1) {
        BorderKt.Border_Preview_RadialGradientSquare(p0, p1);
        return;
    }

    public static final void access$Border_Preview_Solid(yo0 p0, int p1) {
        BorderKt.Border_Preview_Solid(p0, p1);
        return;
    }

    public static final void access$Border_Preview_SolidCircle(yo0 p0, int p1) {
        BorderKt.Border_Preview_SolidCircle(p0, p1);
        return;
    }

    public static final void access$Border_Preview_SolidThin(yo0 p0, int p1) {
        BorderKt.Border_Preview_SolidThin(p0, p1);
        return;
    }

    public static final av3 border(av3 p0, BorderStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getWidth-D9Ej5fM();
        p1.getColor();
        BorderKt.border-ziNgDLE(p0, BorderStyle.getWidth-D9Ej5fM(..), BorderStyle.getColor(..), p2);
        return BorderKt.border-ziNgDLE(..);
    }

    public static av3 border$default(av3 p0, BorderStyle p1, ek5 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        BorderKt.border(p0, p1, np3.O);
        return BorderKt.border(..);
    }

    public static final av3 border-ziNgDLE(av3 p0, float p1, ColorStyle p2, ek5 p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        if (if-eqz(v0)) goto L_18;
        p2.unbox-impl();
        t40.j(p0, p1, ColorStyle$Solid.unbox-impl(..), v1, p3);
        return t40.j(..);
      L_18:
        if (if-eqz(ColorStyle$Solid.unbox-impl(..))) goto L_27;
        p2.unbox-impl();
        t40.k(t40.j(..), p1, ColorStyle$Gradient.unbox-impl(..), p3);
        return t40.k(..);
      L_27:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.OverlayKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class OverlayKt {
    public static final av3 overlay(av3 p0, ColorStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new OverlayKt$overlay$1(p2, p1);
        qa7.x(p0, new OverlayKt$overlay$1(..));
        return qa7.x(..);
    }

    public static av3 overlay$default(av3 p0, ColorStyle p1, ek5 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        OverlayKt.overlay(p0, p1, np3.O);
        return OverlayKt.overlay(..);
    }

    public static final av3 underlay(av3 p0, ColorStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new OverlayKt$underlay$1(p2, p1);
        qa7.w(p0, new OverlayKt$underlay$1(..));
        return qa7.w(..);
    }

    public static av3 underlay$default(av3 p0, ColorStyle p1, ek5 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        OverlayKt.underlay(p0, p1, np3.O);
        return OverlayKt.underlay(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ScrollableKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class ScrollableKt {
    public static final av3 scrollable(av3 p0, yd5 p1, Orientation p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p2.ordinal();
        if (if-eqz(Enum.ordinal(..))) goto L_1f;
        if (if-ne(Enum.ordinal(..), 1)) goto L_1a;
        u26.R(xu3.d, p1, 1, 0);
      L_1a:
        ra0.d();
        return 0;
      L_1f:
        u26.R(xu3.d, u26.R(..), 1, 1);
      L_23:
        0.then(u26.R(..));
        return av3.then(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class ShadowKt {
    private static final void Shadow_Preview_Circle(yo0 p0, int p1) {
        p0.g0(1888265500);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        b.k(xu3.d, 100.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, d.d);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), d.d);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 0, 5.0f, 5.0f, 0);
        ShadowKt.shadow(b.k(..), new ShadowStyle(..), f95.a);
        nx3.q(ShadowKt.shadow(..), wk0.g, d.d, f95.a);
        x40.a(nx3.q(..), p0, 0);
        p0.q(1);
      L_99:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_a6;
        new ShadowKt$Shadow_Preview_Circle$2(p1);
        d = new ShadowKt$Shadow_Preview_Circle$2(..);
      L_a6:
        return;
    }

    private static final void Shadow_Preview_CircleAlpha(yo0 p0, int p1) {
        p0.g0(524710378);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        b.k(xu3.d, 100.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, d.d);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), d.d);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 0, 5.0f, 5.0f, 0);
        ShadowKt.shadow(b.k(..), new ShadowStyle(..), f95.a);
        wk0.c(0.5f, wk0.g, d.d);
        nx3.q(ShadowKt.shadow(..), wk0.c(..), d.d, f95.a);
        x40.a(nx3.q(..), p0, 0);
        p0.q(1);
      L_9f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_ac;
        new ShadowKt$Shadow_Preview_CircleAlpha$2(p1);
        d = new ShadowKt$Shadow_Preview_CircleAlpha$2(..);
      L_ac:
        return;
    }

    private static final void Shadow_Preview_Gradient_CustomShape(yo0 p0, int p1) {
        p0.g0(2006972301);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        f95.a();
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4b;
        p0.k(d.b);
      L_4b:
        p0.r0();
      L_4e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6f;
      L_6c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6f:
        ha4.z(p0, b.d(..), d.d);
        dd0.i0(wk0.g, Intrinsics.c(..));
        new ColorInfo$Gradient$Point(dd0.i0(..), 10.0f);
        dd0.i0(wk0.h, Integer.valueOf(..));
        new ColorInfo$Gradient$Point(dd0.i0(..), 50.0f);
        dd0.i0(wk0.i, S);
        new ColorInfo$Gradient$Point(dd0.i0(..), 90.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(90.0f, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        new ShadowStyle(ColorStyleKt.toColorStyle(..), 9.5f, 0, 6.0f, 0);
        ShadowKt.shadow(xu3.d, new ShadowStyle(..), f95.a(..));
        nx3.q(ShadowKt.shadow(..), wk0.b, b.j(..), f95.a(..));
        qa7.R(nx3.q(..), 24.0f, 16.0f);
        p0.j(fh6.a);
        h76.b("GET UNLIMITED RGB", qa7.R(..), wk0.f, 16.0f, 0L, new ColorInfo$Gradient$Point(..), 0, 0L, 90.0f, 0, 0L, 9.5f, 0, 0, 0, 0);
        p0.q(1);
      L_fa:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_107;
        new ShadowKt$Shadow_Preview_Gradient_CustomShape$2(p1);
        d = new ShadowKt$Shadow_Preview_Gradient_CustomShape$2(..);
      L_107:
        return;
    }

    private static final void Shadow_Preview_Margin(yo0 p0, int p1) {
        p0.g0(-1769512070);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new gd4(8.0f, 16.0f, 4.0f, 24.0f);
        b.l(xu3.d, 100.0f, 200.0f);
        ol0.a(wo.e, g26.U, p0, 54);
        np3.F(p0);
        p0.l();
        b.d(p0, b.l(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_5b;
        p0.k(d.b);
      L_5b:
        p0.r0();
      L_5e:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_7f;
      L_7c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_7f:
        ha4.z(p0, b.d(..), d.d);
        qa7.P(xu3.d, new gd4(..));
        b.l(qa7.P(..), 50.0f, 50.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 20.0f, 0, 5.0f, 0);
        ShadowKt.shadow(b.l(..), new ShadowStyle(..), np3.O);
        nx3.q(ShadowKt.shadow(..), wk0.g, S, np3.O);
        t40.j(nx3.q(..), 2.0f, wk0.i, ColorStyle$Solid.box-impl(..), np3.O);
        qa7.Q(t40.j(..), 16.0f);
        x40.a(qa7.Q(..), p0, 0);
        qa7.P(xu3.d, new gd4(..));
        b.l(qa7.P(..), 50.0f, 50.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 50.0f);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 20.0f, 0, 5.0f, 0);
        ShadowKt.shadow(b.l(..), new ShadowStyle(..), np3.O);
        nx3.q(ShadowKt.shadow(..), wk0.g, S, np3.O);
        t40.j(nx3.q(..), 2.0f, wk0.i, ColorStyle$Solid.box-impl(..), np3.O);
        qa7.Q(t40.j(..), 16.0f);
        x40.a(qa7.Q(..), p0, 0);
        p0.q(1);
      L_f4:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_101;
        new ShadowKt$Shadow_Preview_Margin$2(p1);
        d = new ShadowKt$Shadow_Preview_Margin$2(..);
      L_101:
        return;
    }

    private static final void Shadow_Preview_Square(yo0 p0, int p1) {
        p0.g0(-1204850263);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        b.k(xu3.d, 100.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, d.d);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), d.d);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 20.0f, 10.0f, 5.0f, 0);
        ShadowKt.shadow(b.k(..), new ShadowStyle(..), np3.O);
        nx3.q(ShadowKt.shadow(..), wk0.g, d.d, np3.O);
        x40.a(nx3.q(..), p0, 0);
        p0.q(1);
      L_9b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_a8;
        new ShadowKt$Shadow_Preview_Square$2(p1);
        d = new ShadowKt$Shadow_Preview_Square$2(..);
      L_a8:
        return;
    }

    private static final void Shadow_Preview_SquareAlpha(yo0 p0, int p1) {
        p0.g0(1511945597);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        b.k(xu3.d, 100.0f);
        ColorStyle$Solid.constructor-impl(wk0.b, d.d);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), d.d);
        new ShadowStyle(ColorStyle$Solid.box-impl(..), 20.0f, 10.0f, 5.0f, 0);
        ShadowKt.shadow(b.k(..), new ShadowStyle(..), np3.O);
        wk0.c(0.5f, wk0.g, d.d);
        nx3.q(ShadowKt.shadow(..), wk0.c(..), d.d, np3.O);
        x40.a(nx3.q(..), p0, 0);
        p0.q(1);
      L_a1:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_ae;
        new ShadowKt$Shadow_Preview_SquareAlpha$2(p1);
        d = new ShadowKt$Shadow_Preview_SquareAlpha$2(..);
      L_ae:
        return;
    }

    public static final void access$Shadow_Preview_Circle(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_Circle(p0, p1);
        return;
    }

    public static final void access$Shadow_Preview_CircleAlpha(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_CircleAlpha(p0, p1);
        return;
    }

    public static final void access$Shadow_Preview_Gradient_CustomShape(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_Gradient_CustomShape(p0, p1);
        return;
    }

    public static final void access$Shadow_Preview_Margin(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_Margin(p0, p1);
        return;
    }

    public static final void access$Shadow_Preview_Square(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_Square(p0, p1);
        return;
    }

    public static final void access$Shadow_Preview_SquareAlpha(yo0 p0, int p1) {
        ShadowKt.Shadow_Preview_SquareAlpha(p0, p1);
        return;
    }

    public static final lh4 access$toPath-Xbl9iGQ(ek5 p0, long p1, LayoutDirection p2, c81 p3, f54 p4) {
        ShadowKt.toPath-Xbl9iGQ(p0, p1, v2, p2, p3, p4);
        return ShadowKt.toPath-Xbl9iGQ(..);
    }

    private static final void addOutline-0AR0LA0(lh4 p0, kb4 p1, long p2) {
        if (if-eqz(v3)) goto L_13;
        a.j(p2, v2);
        lh4.a(p0, z05.j(..));
        return;
      L_13:
        if (if-eqz(v3)) goto L_57;
        Float.intBitsToFloat(32);
        Float.intBitsToFloat(p2);
        Float.intBitsToFloat(32);
        Float.intBitsToFloat(p2);
        new z85(Float.intBitsToFloat(..), Float.intBitsToFloat(..), c, d, e, 4294967295L, f, v9, g, v11, h, v13);
        lh4.c(p0, new z85(..));
        return;
      L_57:
        if (if-eqz(new z85(..))) goto L_66;
        p0.d(a, new z85(..), Float.intBitsToFloat(..));
      L_66:
        return;
    }

    public static final av3 shadow(av3 p0, ShadowStyle p1, ek5 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new ShadowKt$shadow$1(p1, p2);
        qa7.w(p0, new ShadowKt$shadow$1(..));
        return qa7.w(..);
    }

    private static final lh4 toPath-Xbl9iGQ(ek5 p0, long p1, LayoutDirection p2, c81 p3, f54 p4) {
        p0.createOutline-Pq9zytI(p1, v2, p2, p3);
        if (if-nez(p4)) goto L_e;
        ef.a();
        lb4.l(ef.a(..), ek5.createOutline-Pq9zytI(..));
        return ef.a(..);
      L_e:
        ef.a();
        ShadowKt.addOutline-0AR0LA0(ef.a(..), ek5.createOutline-Pq9zytI(..), a, p2);
        return ef.a(..);
    }

    public static lh4 toPath-Xbl9iGQ$default(ek5 p0, long p1, LayoutDirection p2, c81 p3, f54 p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        ShadowKt.toPath-Xbl9iGQ(p0, p1, v2, p2, p3, 0);
        return ShadowKt.toPath-Xbl9iGQ(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

public final class SizeKt {
    private static final void Size_Preview(Size p0, yo0 p1, int p2) {
        p1.g0(229743802);
        if (if-nez(229743802)) goto L_1e;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1b;
      L_1b:
      L_1c:
      L_1e:
      L_1f:
        if (if-ne(p2, 2)) goto L_30;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2a;
      L_2a:
        p1.Y();
      L_30:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, b.k(..));
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_5d;
        p1.k(d.b);
      L_5d:
        p1.r0();
      L_60:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7e;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_81;
      L_7e:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_81:
        ha4.z(p1, b.d(..), d.d);
        nx3.q(xu3.d, wk0.g, np3.F(..), np3.O);
        SizeKt.size$default(nx3.q(..), p0, 0, 0, 6, 0);
        x40.d(g26.L, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, SizeKt.size$default(..));
        p1.i0();
        if (if-eqz(S)) goto L_b1;
        p1.k(d.b);
      L_b1:
        p1.r0();
      L_b4:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_cc;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_cf;
      L_cc:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_cf:
        ha4.z(p1, b.d(..), d.d);
        h76.b("Hello world!", 0, 0L, d.b, 0L, d.f, 0, 0L, v15, 0, 0L, v18, 0, 0, 0, 0);
        p1.q(1);
        p1.q(1);
      L_101:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_10e;
        new SizeKt$Size_Preview$2(p0, p2);
        d = new SizeKt$Size_Preview$2(..);
      L_10e:
        return;
    }

    private static final void Size_Preview_FillFill(yo0 p0, int p1) {
        p0.g0(-1104053776);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new Size(SizeConstraint$Fill.INSTANCE, SizeConstraint$Fill.INSTANCE);
        SizeKt.Size_Preview(new Size(..), p0, 6);
      L_20:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_2d;
        new SizeKt$Size_Preview_FillFill$1(p1);
        d = new SizeKt$Size_Preview_FillFill$1(..);
      L_2d:
        return;
    }

    private static final void Size_Preview_FillFit(yo0 p0, int p1) {
        p0.g0(1057098538);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        SizeKt.Size_Preview(new Size(..), p0, 6);
      L_27:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_34;
        new SizeKt$Size_Preview_FillFit$1(p1);
        d = new SizeKt$Size_Preview_FillFit$1(..);
      L_34:
        return;
    }

    private static final void Size_Preview_FitFill(yo0 p0, int p1) {
        p0.g0(464684496);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), SizeConstraint$Fill.INSTANCE);
        SizeKt.Size_Preview(new Size(..), p0, 6);
      L_27:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_34;
        new SizeKt$Size_Preview_FitFill$1(p1);
        d = new SizeKt$Size_Preview_FitFill$1(..);
      L_34:
        return;
    }

    private static final void Size_Preview_FitFit(yo0 p0, int p1) {
        p0.g0(692061002);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        SizeKt.Size_Preview(new Size(..), p0, 6);
      L_2a:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_37;
        new SizeKt$Size_Preview_FitFit$1(p1);
        d = new SizeKt$Size_Preview_FitFit$1(..);
      L_37:
        return;
    }

    private static final void Size_Preview_FixedFixed(yo0 p0, int p1) {
        p0.g0(-729326102);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new SizeConstraint$Fixed(50, 0);
        new SizeConstraint$Fixed(50, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        SizeKt.Size_Preview(new Size(..), p0, 0);
      L_2d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3a;
        new SizeKt$Size_Preview_FixedFixed$1(p1);
        d = new SizeKt$Size_Preview_FixedFixed$1(..);
      L_3a:
        return;
    }

    private static final void Size_Preview_HorizontalAlignment(yo0 p0, int p1) {
        p0.g0(-1277946437);
        if (if-nez(p1)) goto L_18;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
      L_18:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        nx3.q(xu3.d, wk0.g, Integer.valueOf(..), np3.O);
        b.n(nx3.q(..), 150.0f);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        SizeKt.size$default(b.n(..), new Size(..), g26.V, 0, 4, 0);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, SizeKt.size$default(..));
        p0.i0();
        if (if-eqz(S)) goto L_b3;
        p0.k(d.b);
      L_b3:
        p0.r0();
      L_b6:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_ce;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_d1;
      L_ce:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_d1:
        ha4.z(p0, b.d(..), d.d);
        h76.b("Hello world!", 0, 0L, Intrinsics.c(..), 0L, Integer.valueOf(..), 0, 0L, d.b, 0, 0L, S, 0, 0, 0, 0);
        p0.q(1);
        p0.q(1);
      L_113:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_122;
        new SizeKt$Size_Preview_HorizontalAlignment$2(p1);
        d = new SizeKt$Size_Preview_HorizontalAlignment$2(..);
      L_122:
        return;
    }

    private static final void Size_Preview_VerticalAlignment(yo0 p0, int p1) {
        p0.g0(450739689);
        if (if-nez(p1)) goto L_18;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
      L_18:
        b.k(xu3.d, 200.0f);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, b.k(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_45;
        p0.k(d.b);
      L_45:
        p0.r0();
      L_48:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_66;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_69;
      L_66:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_69:
        ha4.z(p0, b.d(..), d.d);
        nx3.q(xu3.d, wk0.g, Integer.valueOf(..), np3.O);
        b.j(nx3.q(..), 150.0f);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        SizeKt.size$default(b.j(..), new Size(..), 0, g26.S, 2, 0);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, SizeKt.size$default(..));
        p0.i0();
        if (if-eqz(S)) goto L_b3;
        p0.k(d.b);
      L_b3:
        p0.r0();
      L_b6:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_ce;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_d1;
      L_ce:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_d1:
        ha4.z(p0, b.d(..), d.d);
        h76.b("Hello world!", 0, 0L, Intrinsics.c(..), 0L, Integer.valueOf(..), 0, 0L, d.b, 0, 0L, S, 0, 0, 0, 0);
        p0.q(1);
        p0.q(1);
      L_113:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_122;
        new SizeKt$Size_Preview_VerticalAlignment$2(p1);
        d = new SizeKt$Size_Preview_VerticalAlignment$2(..);
      L_122:
        return;
    }

    public static final void access$Size_Preview(Size p0, yo0 p1, int p2) {
        SizeKt.Size_Preview(p0, p1, p2);
        return;
    }

    public static final void access$Size_Preview_FillFill(yo0 p0, int p1) {
        SizeKt.Size_Preview_FillFill(p0, p1);
        return;
    }

    public static final void access$Size_Preview_FillFit(yo0 p0, int p1) {
        SizeKt.Size_Preview_FillFit(p0, p1);
        return;
    }

    public static final void access$Size_Preview_FitFill(yo0 p0, int p1) {
        SizeKt.Size_Preview_FitFill(p0, p1);
        return;
    }

    public static final void access$Size_Preview_FitFit(yo0 p0, int p1) {
        SizeKt.Size_Preview_FitFit(p0, p1);
        return;
    }

    public static final void access$Size_Preview_FixedFixed(yo0 p0, int p1) {
        SizeKt.Size_Preview_FixedFixed(p0, p1);
        return;
    }

    public static final void access$Size_Preview_HorizontalAlignment(yo0 p0, int p1) {
        SizeKt.Size_Preview_HorizontalAlignment(p0, p1);
        return;
    }

    public static final void access$Size_Preview_VerticalAlignment(yo0 p0, int p1) {
        SizeKt.Size_Preview_VerticalAlignment(p0, p1);
        return;
    }

    public static final av3 size(av3 p0, Size p1, xa p2, ya p3) {
        p0.getClass();
        p1.getClass();
        p1.getWidth();
        if (if-eqz(v1)) goto L_1d;
        if (if-nez(p2)) goto L_18;
      L_18:
        b.x(xu3.d, g26.U, 2);
      L_1d:
        if (if-eqz(b.x(..))) goto L_26;
        b.e(xu3.d, 1.0f);
      L_26:
        if (if-eqz(b.e(..))) goto L_6b;
        Size.getWidth(..).getValue-pVg5ArA();
        b.s(xu3.d, SizeConstraint$Fixed.getValue-pVg5ArA(..));
      L_35:
        p1.getHeight();
        if (if-eqz(Size.getWidth(..))) goto L_46;
        if (if-nez(p3)) goto L_41;
      L_41:
        b.v(xu3.d, g26.R, 2);
      L_46:
        if (if-eqz(g26.R)) goto L_4f;
        b.c(xu3.d, 1.0f);
      L_4f:
        if (if-eqz(g26.R)) goto L_67;
        b.c(..).getValue-pVg5ArA();
        b.g(xu3.d, SizeConstraint$Fixed.getValue-pVg5ArA(..));
      L_5e:
        p0.then(b.s(..));
        av3.then(..).then(b.g(..));
        return av3.then(..);
      L_67:
        ra0.d();
        return 0;
      L_6b:
        ra0.d();
        return 0;
    }

    public static av3 size$default(av3 p0, Size p1, xa p2, ya p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        SizeKt.size(p0, p1, 0, 0);
        return SizeKt.size(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BackgroundKt$drawImageBehind$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BackgroundKt$drawImageBehind$1 extends Lambda {
    final za $alignment;
    final ku0 $contentScale;
    final mf4 $painter;

    public BackgroundKt$drawImageBehind$1(mf4 p0, ku0 p1, za p2) {
        $painter = p0;
        $contentScale = p1;
        $alignment = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BackgroundKt$drawImageBehind$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(au0 p0) {
        p0.getClass();
        $painter.h();
        if (if-eqz(0x7fc000007fc00000L)) goto L_26;
        cn5.e(mf4.h(..), v1);
        Math.abs(cn5.e(..));
        if (if-gtz(Math.abs(..))) goto L_26;
        cn5.e(mf4.h(..), v1);
      L_26:
        d.b();
        cn5.e(lg1.b(..), v5);
      L_33:
        if (if-eqz(0x7fc000007fc00000L)) goto L_46;
        cn5.c(mf4.h(..), v1);
        Math.abs(cn5.c(..));
        if (if-gtz(Math.abs(..))) goto L_46;
        cn5.c(mf4.h(..), v1);
      L_46:
        d.b();
        cn5.c(lg1.b(..), v1);
      L_53:
        vb4.g(cn5.e(..), cn5.c(..));
        d.b();
        cn5.e(lg1.b(..), v5);
        if (if-nez(cn5.e(..))) goto L_6a;
      L_6a:
        d.b();
        cn5.c(lg1.b(..), v7);
        if (if-nez(cn5.c(..))) goto L_7a;
      L_76:
      L_78:
      L_7a:
        d.b();
        $contentScale.a(0L, v1, lg1.b(..), 0L);
        qc4.z(0L, v1, ku0.a(..), lg1.b(..));
      L_89:
        cn5.e(0L, v7);
        gn3.b(cn5.e(..));
        cn5.c(0L, v7);
        gn3.b(cn5.c(..));
        o40.g(gn3.b(..), gn3.b(..));
        d.b();
        cn5.e(lg1.b(..), gn3.b(..));
        gn3.b(cn5.e(..));
        d.b();
        cn5.c(lg1.b(..), lg1.b(..));
        gn3.b(cn5.c(..));
        o40.g(gn3.b(..), gn3.b(..));
        p0.getLayoutDirection();
        $alignment.a(o40.g(..), v10, o40.g(..), v12, h63.getLayoutDirection(..));
        e.R(v10, gn3.b(..));
        $painter.g(p0, 0L, v7, 1.0f, 0);
        e.R(p0, za.a(..));
        p0.a();
        return;
        e.R(za.a(..), gn3.b(..));
        throw za.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_LinearGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_LinearGradient$1 extends Lambda {
    final int $$changed;
    final ek5 $shape;

    public BorderKt$Border_Preview_LinearGradient$1(ek5 p0, int p1) {
        $shape = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_LinearGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_LinearGradient($shape, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_LinearGradientCircle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_LinearGradientCircle$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_LinearGradientCircle$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_LinearGradientCircle$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_LinearGradientCircle(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_LinearGradientSquare$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_LinearGradientSquare$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_LinearGradientSquare$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_LinearGradientSquare$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_LinearGradientSquare(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_RadialGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_RadialGradient$1 extends Lambda {
    final int $$changed;
    final ek5 $shape;

    public BorderKt$Border_Preview_RadialGradient$1(ek5 p0, int p1) {
        $shape = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_RadialGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_RadialGradient($shape, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_RadialGradientCircle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_RadialGradientCircle$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_RadialGradientCircle$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_RadialGradientCircle$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_RadialGradientCircle(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_RadialGradientSquare$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_RadialGradientSquare$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_RadialGradientSquare$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_RadialGradientSquare$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_RadialGradientSquare(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_Solid$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_Solid$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_Solid$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_Solid$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_Solid(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_SolidCircle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_SolidCircle$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_SolidCircle$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_SolidCircle$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_SolidCircle(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.BorderKt$Border_Preview_SolidThin$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class BorderKt$Border_Preview_SolidThin$1 extends Lambda {
    final int $$changed;

    public BorderKt$Border_Preview_SolidThin$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BorderKt$Border_Preview_SolidThin$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BorderKt.access$Border_Preview_SolidThin(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.OverlayKt$overlay$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class OverlayKt$overlay$1 extends Lambda {
    final ColorStyle $color;
    final ek5 $shape;

    public OverlayKt$overlay$1(ek5 p0, ColorStyle p1) {
        $shape = p0;
        $color = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OverlayKt$overlay$1.invoke(p0);
        return OverlayKt$overlay$1.invoke(..);
    }

    public final kg1 invoke(c p0) {
        p0.getClass();
        d.b();
        d.getLayoutDirection();
        $shape.createOutline-Pq9zytI(y60.b(..), v2, y60.getLayoutDirection(..), p0);
        new OverlayKt$overlay$1$1($color, ek5.createOutline-Pq9zytI(..));
        p0.c(new OverlayKt$overlay$1$1(..));
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.OverlayKt$overlay$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class OverlayKt$overlay$1$1 extends Lambda {
    final ColorStyle $color;
    final kb4 $outline;

    public OverlayKt$overlay$1$1(ColorStyle p0, kb4 p1) {
        $color = p0;
        $outline = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OverlayKt$overlay$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(au0 p0) {
        p0.getClass();
        p0.a();
        if (if-eqz(v1)) goto L_1e;
        $color.unbox-impl();
        lb4.t(p0, $outline, ColorStyle$Solid.unbox-impl(..), v3, 0, 60);
        return;
      L_1e:
        if (if-eqz($outline)) goto L_30;
        $color.unbox-impl();
        lb4.s(p0, $outline, ColorStyle$Gradient.unbox-impl(..), 0, 60);
      L_30:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.OverlayKt$underlay$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class OverlayKt$underlay$1 extends Lambda {
    final ColorStyle $color;
    final ek5 $shape;

    public OverlayKt$underlay$1(ek5 p0, ColorStyle p1) {
        $shape = p0;
        $color = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OverlayKt$underlay$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(lg1 p0) {
        p0.getClass();
        p0.b();
        p0.getLayoutDirection();
        $shape.createOutline-Pq9zytI(lg1.b(..), v2, lg1.getLayoutDirection(..), p0);
        if (if-eqz($shape)) goto L_25;
        $color.unbox-impl();
        lb4.t(p0, ek5.createOutline-Pq9zytI(..), ColorStyle$Solid.unbox-impl(..), v7, 0, 60);
        return;
      L_25:
        if (if-eqz(p0)) goto L_36;
        $color.unbox-impl();
        lb4.s(p0, ek5.createOutline-Pq9zytI(..), ColorStyle$Gradient.unbox-impl(..), 0, 60);
      L_36:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_Circle$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_Circle$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_Circle$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_Circle$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_Circle(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_CircleAlpha$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_CircleAlpha$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_CircleAlpha$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_CircleAlpha$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_CircleAlpha(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_Gradient_CustomShape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_Gradient_CustomShape$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_Gradient_CustomShape$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_Gradient_CustomShape$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_Gradient_CustomShape(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_Margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_Margin$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_Margin$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_Margin$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_Margin(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_Square$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_Square$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_Square$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_Square$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_Square(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$Shadow_Preview_SquareAlpha$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$Shadow_Preview_SquareAlpha$2 extends Lambda {
    final int $$changed;

    public ShadowKt$Shadow_Preview_SquareAlpha$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ShadowKt$Shadow_Preview_SquareAlpha$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ShadowKt.access$Shadow_Preview_SquareAlpha(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.ShadowKt$shadow$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class ShadowKt$shadow$1 extends Lambda {
    final ShadowStyle $shadow;
    final ek5 $shape;

    public ShadowKt$shadow$1(ShadowStyle p0, ek5 p1) {
        $shadow = p0;
        $shape = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ShadowKt$shadow$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(lg1 p0) {
        p0.getClass();
        $shadow.getX-D9Ej5fM();
        p0.k0(ShadowStyle.getX-D9Ej5fM(..));
        $shadow.getY-D9Ej5fM();
        p0.k0(ShadowStyle.getY-D9Ej5fM(..));
        nx3.l(c81.k0(..), c81.k0(..));
        p0.b();
        p0.getLayoutDirection();
        f54.a(nx3.l(..), c81.k0(..));
        ShadowKt.access$toPath-Xbl9iGQ($shape, lg1.b(..), v4, lg1.getLayoutDirection(..), p0, f54.a(..));
        vr0.g();
        $shadow.getColor();
        if (if-eqz($shape)) goto L_4b;
        $shadow.getColor();
        ShadowStyle.getColor(..).unbox-impl();
        xb6.o(ColorStyle$Solid.unbox-impl(..), $shape);
      L_4b:
        if (if-eqz(ColorStyle$Solid.unbox-impl(..))) goto L_62;
        $shadow.getColor();
        ShadowStyle.getColor(..).unbox-impl();
        p0.b();
        ColorStyle$Gradient.unbox-impl(..).applyTo-Pq9zytI(lg1.b(..), lg1.b(..), vr0.g(..), 1.0f);
      L_62:
        $shadow.getRadius-D9Ej5fM();
        bf1.d(ShadowStyle.getRadius-D9Ej5fM(..), 0);
        if (if-nez(bf1.d(..))) goto L_83;
        $shadow.getRadius-D9Ej5fM();
        p0.k0(ShadowStyle.getRadius-D9Ej5fM(..));
        new BlurMaskFilter(c81.k0(..), BlurMaskFilter$Blur.NORMAL);
        e.setMaskFilter(new BlurMaskFilter(..));
      L_83:
        p0.n0();
        lg1.n0(..).v();
        dj0.v(..).o();
        p0.b();
        p0.getLayoutDirection();
        ShadowKt.toPath-Xbl9iGQ$default($shape, lg1.b(..), new BlurMaskFilter(..), lg1.getLayoutDirection(..), p0, 0, 8, 0);
        dj0.v(..).n(ShadowKt.toPath-Xbl9iGQ$default(..), 0);
        dj0.v(..).k(ShadowKt.access$toPath-Xbl9iGQ(..), vr0.g(..));
        dj0.v(..).f();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview$2 extends Lambda {
    final int $$changed;
    final Size $size;

    public SizeKt$Size_Preview$2(Size p0, int p1) {
        $size = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview($size, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_FillFill$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_FillFill$1 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_FillFill$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_FillFill$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_FillFill(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_FillFit$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_FillFit$1 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_FillFit$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_FillFit$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_FillFit(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_FitFill$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_FitFill$1 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_FitFill$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_FitFill$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_FitFill(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_FitFit$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_FitFit$1 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_FitFit$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_FitFit$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_FitFit(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_FixedFixed$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_FixedFixed$1 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_FixedFixed$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_FixedFixed$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_FixedFixed(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_HorizontalAlignment$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_HorizontalAlignment$2 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_HorizontalAlignment$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_HorizontalAlignment$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_HorizontalAlignment(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt$Size_Preview_VerticalAlignment$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.modifier;

final class SizeKt$Size_Preview_VerticalAlignment$2 extends Lambda {
    final int $$changed;

    public SizeKt$Size_Preview_VerticalAlignment$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        SizeKt$Size_Preview_VerticalAlignment$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        SizeKt.access$Size_Preview_VerticalAlignment(p0, ec4.S(..));
        return;
    }

}

