// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.carousel (57 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

public final class CarouselComponentState {
    public static final int $stable;
    private final zt5 autoAdvance$delegate;
    private final zt5 background$delegate;
    private final zt5 border$delegate;
    private final Function0 customVariablesProvider;
    private final zt5 initialPageIndex$delegate;
    private final zt5 loop$delegate;
    private final zt5 margin$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 pageAlignment$delegate;
    private final zt5 pageControl$delegate;
    private final zt5 pagePeek$delegate;
    private final zt5 pageSpacing$delegate;
    private final zt5 pages$delegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 shadow$delegate;
    private final zt5 shape$delegate;
    private final zt5 size$delegate;
    private final CarouselComponentStyle style;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public CarouselComponentState(xu6 p0, CarouselComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        style = p1;
        selectedPackageInfoProvider = p2;
        selectedTabIndexProvider = p3;
        selectedOfferEligibilityProvider = p4;
        customVariablesProvider = p5;
        h.g(p0);
        windowSize$delegate = h.g(..);
        new PackageAwareDelegate(p1, p2, p3, p4);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new CarouselComponentState$presentedPartial$2(new Object(..));
        h.e(new CarouselComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new CarouselComponentState$visible$2(new Object(..));
        h.e(new CarouselComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new CarouselComponentState$initialPageIndex$2(new Object(..));
        h.e(new CarouselComponentState$initialPageIndex$2(..));
        initialPageIndex$delegate = h.e(..);
        new CarouselComponentState$pages$2(new Object(..));
        h.e(new CarouselComponentState$pages$2(..));
        pages$delegate = h.e(..);
        new CarouselComponentState$pageAlignment$2(new Object(..));
        h.e(new CarouselComponentState$pageAlignment$2(..));
        pageAlignment$delegate = h.e(..);
        new CarouselComponentState$size$2(new Object(..));
        h.e(new CarouselComponentState$size$2(..));
        size$delegate = h.e(..);
        new CarouselComponentState$pagePeek$2(new Object(..));
        h.e(new CarouselComponentState$pagePeek$2(..));
        pagePeek$delegate = h.e(..);
        new CarouselComponentState$background$2(new Object(..));
        h.e(new CarouselComponentState$background$2(..));
        background$delegate = h.e(..);
        new CarouselComponentState$pageSpacing$2(new Object(..));
        h.e(new CarouselComponentState$pageSpacing$2(..));
        pageSpacing$delegate = h.e(..);
        new CarouselComponentState$padding$2(new Object(..));
        h.e(new CarouselComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new CarouselComponentState$margin$2(new Object(..));
        h.e(new CarouselComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new CarouselComponentState$shape$2(new Object(..));
        h.e(new CarouselComponentState$shape$2(..));
        shape$delegate = h.e(..);
        new CarouselComponentState$border$2(new Object(..));
        h.e(new CarouselComponentState$border$2(..));
        border$delegate = h.e(..);
        new CarouselComponentState$shadow$2(new Object(..));
        h.e(new CarouselComponentState$shadow$2(..));
        shadow$delegate = h.e(..);
        new CarouselComponentState$pageControl$2(new Object(..));
        h.e(new CarouselComponentState$pageControl$2(..));
        pageControl$delegate = h.e(..);
        new CarouselComponentState$loop$2(new Object(..));
        h.e(new CarouselComponentState$loop$2(..));
        loop$delegate = h.e(..);
        new CarouselComponentState$autoAdvance$2(new Object(..));
        h.e(new CarouselComponentState$autoAdvance$2(..));
        autoAdvance$delegate = h.e(..);
        return;
    }

    public CarouselComponentState(xu6 p0, CarouselComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        new CarouselComponentState(p0, p1, p2, p3, p4, CarouselComponentState$1.INSTANCE);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(CarouselComponentState p0) {
        return customVariablesProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(CarouselComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedCarouselPartial access$getPresentedPartial(CarouselComponentState p0) {
        p0.getPresentedPartial();
        return CarouselComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(CarouselComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final CarouselComponentStyle access$getStyle$p(CarouselComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(CarouselComponentState p0) {
        p0.getWindowSize();
        return CarouselComponentState.getWindowSize(..);
    }

    private final PresentedCarouselPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(CarouselComponentState p0, xu6 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.update(0);
        return;
    }

    public final CarouselComponent$AutoAdvancePages getAutoAdvance() {
        autoAdvance$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BackgroundStyles getBackground() {
        background$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BorderStyles getBorder() {
        border$delegate.getValue();
        return zt5.getValue(..);
    }

    public final int getInitialPageIndex() {
        initialPageIndex$delegate.getValue();
        zt5.getValue(..).intValue();
        return Number.intValue(..);
    }

    public final boolean getLoop() {
        loop$delegate.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getPadding() {
        padding$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ya getPageAlignment() {
        pageAlignment$delegate.getValue();
        return zt5.getValue(..);
    }

    public final CarouselComponentStyle$PageControlStyles getPageControl() {
        pageControl$delegate.getValue();
        return zt5.getValue(..);
    }

    public final float getPagePeek-D9Ej5fM() {
        pagePeek$delegate.getValue();
        return d;
    }

    public final float getPageSpacing-D9Ej5fM() {
        pageSpacing$delegate.getValue();
        return d;
    }

    public final List getPages() {
        pages$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ShadowStyles getShadow() {
        shadow$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ek5 getShape() {
        shape$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Size getSize() {
        size$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        if (if-eqz(p0)) goto L_5;
        CarouselComponentState.setWindowSize(p0);
      L_5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

public final class CarouselComponentStateKt {
    public static final CarouselComponentState rememberUpdatedCarouselComponentState(CarouselComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-2047489531);
        p2.e0(-1509855001);
        if (if-le(-1509855001, 32)) goto L_25;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_29;
      L_25:
        if (if-ne(gp0.f(..), 32)) goto L_2b;
      L_29:
      L_2b:
      L_2c:
        p2.Q();
        if (if-nez(0)) goto L_36;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3e;
      L_36:
        new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1(p1);
        p2.o0(new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(-1509852796);
        if (if-le(-1509855001, 32)) goto L_51;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_55;
      L_51:
        if (if-ne(gp0.f(..), 32)) goto L_57;
      L_55:
      L_57:
      L_58:
        p2.Q();
        if (if-nez(0)) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_60:
        new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1(p1);
        p2.o0(new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(-1509850420);
        if (if-le(-1509855001, 32)) goto L_7c;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_80;
      L_7c:
        if (if-ne(gp0.f(..), 32)) goto L_82;
      L_80:
      L_82:
      L_83:
        p2.Q();
        if (if-nez(0)) goto L_8b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_93;
      L_8b:
        new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1(p1);
        p2.o0(new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(-1509848087);
        if (if-le(-1509855001, 32)) goto L_a6;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_ac;
      L_a6:
        if (if-ne(gp0.f(..), 32)) goto L_ab;
      L_ab:
      L_ac:
        p2.Q();
        if (if-nez(0)) goto L_b4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bc;
      L_b4:
        new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1(p1);
        p2.o0(new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1(..));
      L_bc:
        p2.q(0);
        CarouselComponentStateKt.rememberUpdatedCarouselComponentState(p0, new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1(..), new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1(..), new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1(..), new CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1(..), p2, -1509848087);
        p2.q(0);
        return CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..);
    }

    private static final CarouselComponentState rememberUpdatedCarouselComponentState(CarouselComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, yo0 p5, int p6) {
        p5.e0(-1398867929);
        nf4.j(0, p5);
        a.a();
        p5.e0(-1509830013);
        if (if-le(-1509830013, 4)) goto L_26;
        p5.f(p0);
        if (if-nez(gp0.f(..))) goto L_2a;
      L_26:
        if (if-ne(p6, 4)) goto L_2c;
      L_2a:
      L_2c:
      L_2d:
        p5.Q();
        if (if-nez(0)) goto L_37;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_45;
      L_37:
        new CarouselComponentState(wu6.a(..), p0, p1, p2, p3, p4);
        p5.o0(new CarouselComponentState(..));
      L_45:
        p5.q(0);
        new CarouselComponentState(..).update(wu6.a(..));
        p5.q(0);
        return new CarouselComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

public final class CarouselComponentViewKt {
    public static final void CarouselComponentView(CarouselComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, yo0 p5, int p6, int p7) {
        Integer.valueOf(0);
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.g0(1295878738);
        if (if-eqz(1295878738)) goto L_28;
      L_28:
        if (if-nez(1295878738)) goto L_37;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_34;
      L_34:
      L_35:
      L_37:
      L_38:
        if (if-eqz(v4)) goto L_3f;
      L_3f:
        if (if-nez(v4)) goto L_4f;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4c;
      L_4c:
      L_4e:
      L_4f:
        if (if-eqz(16)) goto L_58;
      L_55:
      L_58:
        if (if-nez(p2)) goto L_55;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_67;
      L_67:
      L_69:
      L_6a:
        if (if-eqz(128)) goto L_73;
      L_70:
      L_73:
        if (if-nez(p3)) goto L_70;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_82;
      L_82:
      L_84:
      L_85:
        if (if-eqz(1024)) goto L_90;
      L_90:
        if (if-nez(p6)) goto L_ac;
        if (if-nez(p6)) goto L_a0;
        p5.f(p4);
      L_a0:
        p5.h(p4);
      L_a4:
        if (if-eqz(gp0.h(..))) goto L_a9;
      L_a9:
      L_ab:
      L_ac:
      L_ad:
        if (if-ne(p6, 9362)) goto L_c3;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_ba;
      L_ba:
        p5.Y();
      L_c3:
        if (if-eqz(128)) goto L_ca;
      L_ca:
      L_cc:
        if (if-eqz(1024)) goto L_d4;
        new p70(1);
      L_d4:
        CarouselComponentStateKt.rememberUpdatedCarouselComponentState(p0, p1, p4, new p70(..));
        CarouselComponentState.getVisible();
        if (if-nez(CarouselComponentState.getVisible(..))) goto L_f9;
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_438;
        new CarouselComponentViewKt$CarouselComponentView$2(p0, p1, p3, p3, new p70(..), p6, p7);
        d = new CarouselComponentViewKt$CarouselComponentView$2(..);
        return;
      L_f9:
        CarouselComponentState.getBackground();
        new p70(..).e0(481651206);
        if (if-nez(CarouselComponentState.getBackground(..))) goto L_10a;
      L_10a:
        BackgroundStyleKt.rememberBackgroundStyle(0, new p70(..), p7);
      L_10e:
        new p70(..).q(p7);
        CarouselComponentState.getBorder();
        new p70(..).e0(481653771);
        if (if-nez(CarouselComponentState.getBorder(..))) goto L_120;
      L_120:
        BorderStyleKt.rememberBorderStyle(0, new p70(..), p7);
      L_124:
        new p70(..).q(p7);
        CarouselComponentState.getShadow();
        new p70(..).e0(481656491);
        if (if-nez(CarouselComponentState.getShadow(..))) goto L_136;
      L_136:
        ShadowStyleKt.rememberShadowStyle(0, new p70(..), p7);
      L_13a:
        new p70(..).q(p7);
        p0.getPages();
        CarouselComponentStyle.getPages(..).size();
        CarouselComponentViewKt.getInitialPage(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        new p70(..).e0(481662967);
        new p70(..).f(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        new p70(..).d(List.size(..));
        new p70(..).Q();
        if (if-nez(gp0.f(..))) goto L_163;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_16b;
      L_163:
        new CarouselComponentViewKt$CarouselComponentView$pagerState$1$1(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..), List.size(..));
        new p70(..).o0(new CarouselComponentViewKt$CarouselComponentView$pagerState$1$1(..));
      L_16b:
        new p70(..).q(p7);
        se4.b(CarouselComponentViewKt.getInitialPage(..), new CarouselComponentViewKt$CarouselComponentView$pagerState$1$1(..), new p70(..), p7, 2);
        new p70(..).e0(481667918);
        new p70(..).Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_188;
        new ProgrammaticPageTrackingFlag();
        new p70(..).o0(new ProgrammaticPageTrackingFlag(..));
      L_188:
        new p70(..).q(p7);
        CarouselComponentState.getAutoAdvance();
        new p70(..).e0(481670516);
        if (if-nez(CarouselComponentState.getAutoAdvance(..))) goto L_1a3;
      L_1a0:
      L_1a3:
        CarouselComponentState.getLoop();
        CarouselComponentViewKt.EnableAutoAdvance(new p70(..), se4.b(..), CarouselComponentState.getLoop(..), List.size(..), new ProgrammaticPageTrackingFlag(..), new p70(..), 0);
      L_1b6:
        new p70(..).q(p7);
        new p70(..).e0(481678949);
        if (if-lez(List.size(..))) goto L_23e;
        Integer.valueOf(List.size(..));
        p0.getComponentName();
        p0.getPageContextNames();
        p0.getInitialPageIndex();
        Integer.valueOf(CarouselComponentStyle.getInitialPageIndex(..));
        new p70(..).e0(481686631);
        new p70(..).f(se4.b(..));
        new p70(..).h(CarouselComponentState.getLoop(..));
        new p70(..).d(List.size(..));
        if (if-ne(p3, 4)) goto L_1fb;
      L_1fb:
      L_1fc:
        if (if-eq(57344, 16384)) goto L_212;
        if (if-eqz(57344)) goto L_210;
        new p70(..).h(new p70(..));
        if (if-eqz(gp0.h(..))) goto L_210;
      L_210:
      L_212:
      L_213:
        new p70(..).Q();
        if (if-nez(gp0.f(..))) goto L_21c;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_21f;
      L_21c:
      L_21f:
      L_225:
        new CarouselComponentViewKt$CarouselComponentView$4$1(se4.b(..), CarouselComponentState.getLoop(..), List.size(..), new p70(..), p0, 0);
        new p70(..).o0(new CarouselComponentViewKt$CarouselComponentView$4$1(..));
      L_234:
        new p70(..).q(0);
        tj1.g(v1, new CarouselComponentViewKt$CarouselComponentView$4$1(..), new p70(..));
      L_23e:
      L_243:
        gp0.q(new p70(..));
        gp0.j(m.h);
        CarouselComponentState.getPages();
        gp0.e0(481753913);
        gp0.f(CarouselComponentState.getPages(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_267;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_265;
      L_265:
      L_267:
        new tg4(0);
        gp0.o0(new tg4(..));
      L_270:
        gp0.q(0);
        CarouselComponentState.getSize();
        CarouselComponentState.getSize(..).getHeight();
        CarouselComponentViewKt.CarouselComponentView$lambda$9(new tg4(..));
        CarouselComponentViewKt.fillPageModifierOrEmpty(Size.getHeight(..), CarouselComponentViewKt.CarouselComponentView$lambda$9(..), gp0.j(..));
        CarouselComponentState.getSize();
        SizeKt.size$default(p3, CarouselComponentState.getSize(..), 0, 0, 6, 0);
        CarouselComponentState.getMargin();
        qa7.P(SizeKt.size$default(..), CarouselComponentState.getMargin(..));
        gp0.e0(481764134);
        gp0.f(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_2b1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2b9;
      L_2b1:
        new CarouselComponentViewKt$CarouselComponentView$5$1(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.o0(new CarouselComponentViewKt$CarouselComponentView$5$1(..));
      L_2b9:
        gp0.q(0);
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), new ProgrammaticPageTrackingFlag(..), new CarouselComponentViewKt$CarouselComponentView$5$1(..));
        gp0.e0(481766890);
        gp0.f(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_2d7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2df;
      L_2d7:
        new CarouselComponentViewKt$CarouselComponentView$6$1(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.o0(new CarouselComponentViewKt$CarouselComponentView$6$1(..));
      L_2df:
        gp0.q(0);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), BackgroundStyleKt.rememberBackgroundStyle(..), new CarouselComponentViewKt$CarouselComponentView$6$1(..));
        CarouselComponentState.getShape();
        nx3.w(ModifierExtensionsKt.applyIfNotNull(..), CarouselComponentState.getShape(..));
        gp0.e0(481770793);
        gp0.f(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_303;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_30b;
      L_303:
        new CarouselComponentViewKt$CarouselComponentView$7$1(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..));
        gp0.o0(new CarouselComponentViewKt$CarouselComponentView$7$1(..));
      L_30b:
        gp0.q(0);
        ModifierExtensionsKt.applyIfNotNull(nx3.w(..), se4.b(..), new CarouselComponentViewKt$CarouselComponentView$7$1(..));
        CarouselComponentState.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), CarouselComponentState.getPadding(..));
        ol0.a(wo.c, g26.T, new CarouselComponentViewKt$CarouselComponentView$4$1(..), 0);
        np3.F(new CarouselComponentViewKt$CarouselComponentView$4$1(..));
        gp0.l();
        b.d(new CarouselComponentViewKt$CarouselComponentView$4$1(..), qa7.P(..));
        Object.getClass();
        gp0.i0();
        if (if-eqz(S)) goto L_343;
        gp0.k(d.b);
      L_343:
        gp0.r0();
      L_346:
        ha4.z(new CarouselComponentViewKt$CarouselComponentView$4$1(..), ol0.a(..), d.g);
        ha4.z(new CarouselComponentViewKt$CarouselComponentView$4$1(..), gp0.l(..), d.f);
        if (if-nez(S)) goto L_364;
        gp0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_367;
      L_364:
        g.s(np3.F(..), new CarouselComponentViewKt$CarouselComponentView$4$1(..), np3.F(..), d.j);
      L_367:
        ha4.z(new CarouselComponentViewKt$CarouselComponentView$4$1(..), b.d(..), d.d);
        new CarouselComponentViewKt$CarouselComponentView$8$pageControl$1(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..), ColumnScopeInstance.a, List.size(..), 0);
        gp0.e0(1820121854);
        CarouselComponentState.getPageControl();
        if (if-eqz(CarouselComponentState.getPageControl(..))) goto L_384;
        CarouselComponentStyle$PageControlStyles.getPosition();
      L_384:
      L_386:
        if (if-ne(0, CarouselComponent$PageControl$Position.TOP)) goto L_38d;
        Function2.invoke(new CarouselComponentViewKt$CarouselComponentView$4$1(..), gp0.u(..));
      L_38d:
        gp0.q(0);
        CarouselComponentState.getPagePeek-D9Ej5fM();
        CarouselComponentState.getPageSpacing-D9Ej5fM();
        qa7.b(CarouselComponentState.getPageSpacing-D9Ej5fM(..), 0, 2);
        CarouselComponentState.getPageSpacing-D9Ej5fM();
        CarouselComponentState.getPageAlignment();
        gp0.e0(1820141247);
        gp0.f(new tg4(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_3bc;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3c4;
      L_3bc:
        new CarouselComponentViewKt$CarouselComponentView$8$1$1(new tg4(..));
        gp0.o0(new CarouselComponentViewKt$CarouselComponentView$8$1$1(..));
      L_3c4:
        gp0.q(0);
        nx3.S(xu3.d, new CarouselComponentViewKt$CarouselComponentView$8$1$1(..));
        new CarouselComponentViewKt$CarouselComponentView$8$2(CarouselComponentStateKt.rememberUpdatedCarouselComponentState(..), List.size(..), CarouselComponentViewKt.fillPageModifierOrEmpty(..), p1, p2, new p70(..));
        i13.E(0x7FCEC63A, new CarouselComponentViewKt$CarouselComponentView$8$2(..), new CarouselComponentViewKt$CarouselComponentView$4$1(..));
        ce4.b(0, nx3.S(..), qa7.b(..), 0, List.size(..), CarouselComponentState.getPageSpacing-D9Ej5fM(..), CarouselComponentState.getPageAlignment(..), 0, 0, 0, 0, i13.E(..), new CarouselComponentViewKt$CarouselComponentView$4$1(..), 0);
        gp0.e0(1820155937);
        CarouselComponentState.getPageControl();
        if (if-eqz(CarouselComponentState.getPageControl(..))) goto L_40c;
        CarouselComponentStyle$PageControlStyles.getPosition();
      L_40c:
        if (if-ne(CarouselComponentStyle$PageControlStyles.getPosition(..), CarouselComponent$PageControl$Position.BOTTOM)) goto L_415;
        Function2.invoke(new CarouselComponentViewKt$CarouselComponentView$4$1(..), gp0.u(..));
      L_415:
        gp0.q(0);
        gp0.q(1);
      L_421:
        gp0.u();
        if (if-eqz(gp0.u(..))) goto L_438;
        new CarouselComponentViewKt$CarouselComponentView$9(p0, p1, p2, p3, new p70(..), p6, p7);
        d = new CarouselComponentViewKt$CarouselComponentView$9(..);
      L_438:
        return;
    }

    private static final void CarouselComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    private static final void CarouselComponentView$lambda$10(zx3 p0, int p1) {
        p0.l(p1);
        return;
    }

    private static final int CarouselComponentView$lambda$9(zx3 p0) {
        p0.k();
        return tg4.k(..);
    }

    private static final void CarouselComponentView_Loop_Preview(yo0 p0, int p1) {
        p0.g0(-172536871);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        nx3.q(xu3.d, wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_49;
        p0.k(d.b);
      L_49:
        p0.r0();
      L_4c:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6a;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6d;
      L_6a:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6d:
        ha4.z(p0, b.d(..), d.d);
        new CarouselComponent$AutoAdvancePages(1000, 500, CarouselComponent$AutoAdvancePages$TransitionType.FADE);
        CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(0, 0, 0, 0, 0, 0, 0, 0L, v15, 0, 0, 0, 0, 0, 0, 1);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1(0);
        CarouselComponentViewKt.CarouselComponentView(CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(..), PreviewHelpersKt.previewEmptyState(..), new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1(..), 0, 0, p0, 384, 24);
        p0.q(1);
      L_b7:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_c4;
        new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2(p1);
        d = new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2(..);
      L_c4:
        return;
    }

    private static final void CarouselComponentView_Preview(yo0 p0, int p1) {
        p0.g0(697064564);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        nx3.q(xu3.d, wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_49;
        p0.k(d.b);
      L_49:
        p0.r0();
      L_4c:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6a;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6d;
      L_6a:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6d:
        ha4.z(p0, b.d(..), d.d);
        CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(0, 0, 0, 0, 0, 0, 0, 0L, v15, 0, 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new CarouselComponentViewKt$CarouselComponentView_Preview$1$1(0);
        CarouselComponentViewKt.CarouselComponentView(CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(..), PreviewHelpersKt.previewEmptyState(..), new CarouselComponentViewKt$CarouselComponentView_Preview$1$1(..), 0, 0, p0, 384, 24);
        p0.q(1);
      L_ad:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_ba;
        new CarouselComponentViewKt$CarouselComponentView_Preview$2(p1);
        d = new CarouselComponentViewKt$CarouselComponentView_Preview$2(..);
      L_ba:
        return;
    }

    private static final void CarouselComponentView_Top_Preview(yo0 p0, int p1) {
        p0.g0(897820094);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        nx3.q(xu3.d, wk0.f, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_49;
        p0.k(d.b);
      L_49:
        p0.r0();
      L_4c:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6a;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6d;
      L_6a:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6d:
        ha4.z(p0, b.d(..), d.d);
        CarouselComponentViewKt.previewPageControl(CarouselComponent$PageControl$Position.TOP);
        CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(0, 0, 0, 0, 0, 0, 0, 0L, v15, 0, 0, 0, 0, 0, CarouselComponentViewKt.previewPageControl(..), 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1(0);
        CarouselComponentViewKt.CarouselComponentView(CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA$default(..), PreviewHelpersKt.previewEmptyState(..), new CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1(..), 0, 0, p0, 384, 24);
        p0.q(1);
      L_b1:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_be;
        new CarouselComponentViewKt$CarouselComponentView_Top_Preview$2(p1);
        d = new CarouselComponentViewKt$CarouselComponentView_Top_Preview$2(..);
      L_be:
        return;
    }

    private static final void EnableAutoAdvance(CarouselComponent$AutoAdvancePages p0, e p1, boolean p2, int p3, ProgrammaticPageTrackingFlag p4, yo0 p5, int p6) {
        p5.g0(1138617307);
        if (if-nez(1138617307)) goto L_1f;
        p5.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-nez(v2)) goto L_34;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_30;
      L_30:
      L_32:
      L_34:
      L_36:
        if (if-nez(16)) goto L_4a;
        p5.g(p2);
        if (if-eqz(gp0.g(..))) goto L_46;
      L_46:
      L_48:
      L_4a:
      L_4c:
        if (if-nez(128)) goto L_60;
        p5.d(p3);
        if (if-eqz(gp0.d(..))) goto L_5c;
      L_5c:
      L_5e:
      L_60:
      L_62:
        if (if-nez(1024)) goto L_72;
        p5.h(p4);
        if (if-eqz(gp0.h(..))) goto L_6f;
      L_6f:
      L_71:
      L_72:
        if (if-ne(8192, 9362)) goto L_83;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_7f;
      L_7f:
        p5.Y();
      L_83:
        p5.e0(907030462);
        p5.h(p0);
        if (if-ne(v13, 32)) goto L_97;
      L_97:
      L_98:
        if (if-ne(gp0.h(..), 256)) goto L_9f;
      L_9f:
      L_a0:
        if (if-ne(p6, 2048)) goto L_a6;
      L_a6:
      L_a7:
        p5.h(p4);
        p5.Q();
        if (if-nez(p6)) goto L_b8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_c4;
      L_b8:
        new CarouselComponentViewKt$EnableAutoAdvance$1$1(p0, p1, p2, p3, p4, 0);
        p5.o0(new CarouselComponentViewKt$EnableAutoAdvance$1$1(..));
      L_c4:
        p5.q(0);
        tj1.d(p5, Unit.a, new CarouselComponentViewKt$EnableAutoAdvance$1$1(..));
      L_cc:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_e4;
        new CarouselComponentViewKt$EnableAutoAdvance$2(p0, p1, p2, p3, p4, p6);
        d = new CarouselComponentViewKt$EnableAutoAdvance$2(..);
      L_e4:
        return;
    }

    private static final void Indicator(e p0, int p1, int p2, CarouselComponentStyle$PageControlStyles p3, yo0 p4, int p5) {
        p4.g0(-532758904);
        if (if-nez(-532758904)) goto L_23;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_20;
      L_20:
      L_21:
      L_23:
      L_24:
        if (if-nez(v6)) goto L_34;
        p4.d(p1);
        if (if-eqz(gp0.d(..))) goto L_31;
      L_31:
      L_33:
      L_34:
        if (if-nez(16)) goto L_44;
        p4.d(p2);
        if (if-eqz(gp0.d(..))) goto L_41;
      L_41:
      L_43:
      L_44:
        if (if-nez(128)) goto L_54;
        p4.f(p3);
        if (if-eqz(gp0.f(..))) goto L_51;
      L_51:
      L_53:
      L_54:
        if (if-ne(p5, 1170)) goto L_66;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_61;
      L_61:
        p4.Y();
      L_66:
        p4.e0(-106534697);
        p4.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_80;
        new CarouselComponentViewKt$Indicator$progress$2$1(p0, p2, p1);
        h.e(new CarouselComponentViewKt$Indicator$progress$2$1(..));
        p4.o0(h.e(..));
      L_80:
        sx2.g(-106506698, p4, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_98;
        new CarouselComponentViewKt$Indicator$targetWidth$2$1(p3, h.e(..));
        h.e(new CarouselComponentViewKt$Indicator$targetWidth$2$1(..));
        p4.o0(h.e(..));
      L_98:
        sx2.g(-106499560, p4, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_af;
        new CarouselComponentViewKt$Indicator$targetHeight$2$1(p3, h.e(..));
        h.e(new CarouselComponentViewKt$Indicator$targetHeight$2$1(..));
        p4.o0(h.e(..));
      L_af:
        sx2.g(-106492142, p4, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_c7;
        new CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1(p3, h.e(..));
        h.e(new CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1(..));
        p4.o0(h.e(..));
      L_c7:
        p4.q(0);
        CarouselComponentViewKt.Indicator$lambda$28(h.e(..));
        b.a(CarouselComponentViewKt.Indicator$lambda$28(..), 0, 0, p4, 0, 14);
        CarouselComponentViewKt.Indicator$lambda$30(h.e(..));
        b.a(CarouselComponentViewKt.Indicator$lambda$30(..), 0, 0, p4, 0, 14);
        p3.getDefault();
        CarouselComponentStyle$IndicatorStyles.getColor();
        ColorStyleKt.getForCurrentTheme(CarouselComponentStyle$IndicatorStyles.getColor(..), p4, 0);
        if (if-eqz(0)) goto L_f6;
      L_f6:
      L_f7:
        if (if-eqz(0)) goto L_fe;
        0.unbox-impl();
      L_fe:
      L_100:
        p3.getActive();
        CarouselComponentStyle$IndicatorStyles.getColor();
        ColorStyleKt.getForCurrentTheme(CarouselComponentStyle$IndicatorStyles.getColor(..), p4, 0);
        if (if-eqz(14)) goto L_113;
      L_113:
      L_114:
        if (if-eqz(0)) goto L_11b;
        0.unbox-impl();
      L_11b:
      L_11d:
        CarouselComponentViewKt.Indicator$lambda$26(h.e(..));
        dd0.U(wk0.l, 0, wk0.l, 14, CarouselComponentViewKt.Indicator$lambda$26(..));
        p3.getDefault();
        CarouselComponentStyle$IndicatorStyles.getStrokeColor();
        if (if-nez(CarouselComponentStyle$IndicatorStyles.getStrokeColor(..))) goto L_139;
        p3.getActive();
        CarouselComponentStyle$IndicatorStyles.getStrokeColor();
        if (if-eqz(CarouselComponentStyle$IndicatorStyles.getStrokeColor(..))) goto L_14e;
      L_139:
        p3.getDefault();
        CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU();
        if (if-nez(CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU(..))) goto L_150;
        p3.getActive();
        CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU();
        if (if-eqz(CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU(..))) goto L_14e;
      L_14e:
      L_150:
      L_151:
        p3.getDefault();
        CarouselComponentStyle$IndicatorStyles.getStrokeColor();
        p4.e0(-106463201);
        if (if-nez(CarouselComponentStyle$IndicatorStyles.getStrokeColor(..))) goto L_163;
      L_163:
        ColorStyleKt.getForCurrentTheme(0, p4, 0);
      L_167:
        p4.q(0);
        if (if-eqz(-106463201)) goto L_171;
      L_171:
      L_172:
        if (if-eqz(0)) goto L_179;
        0.unbox-impl();
      L_179:
      L_17b:
        p3.getActive();
        CarouselComponentStyle$IndicatorStyles.getStrokeColor();
        p4.e0(-106459745);
        if (if-nez(CarouselComponentStyle$IndicatorStyles.getStrokeColor(..))) goto L_18e;
      L_18e:
        ColorStyleKt.getForCurrentTheme(0, p4, 0);
      L_193:
        p4.q(0);
        if (if-eqz(0)) goto L_19d;
      L_19d:
      L_19e:
        if (if-eqz(0)) goto L_1a9;
        0.unbox-impl();
      L_1a4:
      L_1a9:
      L_1ac:
        CarouselComponentViewKt.Indicator$lambda$26(h.e(..));
        dd0.U(wk0.l, -106463201, ColorStyle$Solid.unbox-impl(..), p0, CarouselComponentViewKt.Indicator$lambda$26(..));
        CarouselComponentViewKt.Indicator$lambda$32(h.e(..));
        b.a(CarouselComponentViewKt.Indicator$lambda$32(..), 0, 0, p4, 0, 14);
        p3.getSpacing-D9Ej5fM();
        qa7.S(xu3.d, CarouselComponentStyle$PageControlStyles.getSpacing-D9Ej5fM(..), 0, 2);
        ShapeKt.toShape(Shape$Pill.INSTANCE);
        nx3.w(qa7.S(..), ShapeKt.toShape(..));
        nx3.q(nx3.w(..), dd0.U(..), p2, np3.O);
        CarouselComponentViewKt.Indicator$lambda$33(b.a(..));
        CarouselComponentViewKt.Indicator$lambda$34(b.a(..));
        b.p(nx3.q(..), CarouselComponentViewKt.Indicator$lambda$33(..), CarouselComponentViewKt.Indicator$lambda$34(..));
        p4.e0(-106445506);
        p4.f(b.a(..));
        p4.e(dd0.U(..), p0);
        p4.Q();
        if (if-nez(gp0.f(..))) goto L_20a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_212;
      L_20a:
        new CarouselComponentViewKt$Indicator$1$1(dd0.U(..), p0, b.a(..));
        p4.o0(new CarouselComponentViewKt$Indicator$1$1(..));
      L_212:
        p4.q(0);
        ModifierExtensionsKt.conditional(b.p(..), 1, new CarouselComponentViewKt$Indicator$1$1(..));
        x40.a(ModifierExtensionsKt.conditional(..), p4, 0);
      L_21f:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_232;
        new CarouselComponentViewKt$Indicator$2(p0, p1, p2, p3, p5);
        d = new CarouselComponentViewKt$Indicator$2(..);
      L_232:
        return;
    }

    private static final float Indicator$lambda$26(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private static final float Indicator$lambda$28(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final float Indicator$lambda$30(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final float Indicator$lambda$32(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final float Indicator$lambda$33(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final float Indicator$lambda$34(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final float Indicator$lambda$35(zt5 p0) {
        p0.getValue();
        return d;
    }

    private static final void PagerIndicator(rl0 p0, CarouselComponentStyle$PageControlStyles p1, int p2, e p3, av3 p4, yo0 p5, int p6, int p7) {
        p5.g0(736305479);
        if (if-eqz(0x80000000)) goto L_1b;
      L_1b:
        if (if-nez(0x80000000)) goto L_2a;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v5)) goto L_32;
      L_32:
        if (if-nez(v5)) goto L_42;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_3f;
      L_3f:
      L_41:
      L_42:
        if (if-eqz(16)) goto L_49;
      L_49:
        if (if-nez(16)) goto L_59;
        p5.d(p2);
        if (if-eqz(gp0.d(..))) goto L_56;
      L_56:
      L_58:
      L_59:
        if (if-eqz(128)) goto L_62;
      L_5f:
      L_62:
        if (if-nez(p3)) goto L_5f;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_71;
      L_71:
      L_73:
      L_74:
        if (if-eqz(1024)) goto L_7e;
      L_7a:
      L_7c:
      L_7e:
        if (if-nez(p4)) goto L_7a;
        p5.f(p4);
        if (if-eqz(gp0.f(..))) goto L_8d;
      L_8d:
      L_8f:
      L_91:
        if (if-ne(p6, 9362)) goto L_a4;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_9e;
      L_9e:
        p5.Y();
      L_a1:
      L_a4:
        if (if-eqz(1024)) goto L_a9;
      L_a9:
        p1.getBackgroundColor();
        p5.e0(740984634);
        if (if-nez(CarouselComponentStyle$PageControlStyles.getBackgroundColor(..))) goto L_b9;
      L_b9:
        ColorStyleKt.getForCurrentTheme(0, p5, 0);
      L_bd:
        p5.q(0);
        p1.getBorder();
        p5.e0(740986515);
        if (if-nez(CarouselComponentStyle$PageControlStyles.getBorder(..))) goto L_ce;
      L_ce:
        BorderStyleKt.rememberBorderStyle(0, p5, 0);
      L_d2:
        p5.q(0);
        p1.getShadow();
        p5.e0(740989171);
        if (if-nez(CarouselComponentStyle$PageControlStyles.getShadow(..))) goto L_e2;
      L_e2:
        ShadowStyleKt.rememberShadowStyle(CarouselComponentStyle$PageControlStyles.getShadow(..), p5, 0);
      L_e6:
        p5.q(0);
        p1.getShape();
        p5.e0(740991289);
        p5.f(CarouselComponentStyle$PageControlStyles.getShape(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_101;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_10d;
      L_101:
        new CarouselComponentViewKt$PagerIndicator$composeShape$2$1(p1);
        h.e(new CarouselComponentViewKt$PagerIndicator$composeShape$2$1(..));
        p5.o0(h.e(..));
      L_10d:
        p5.q(0);
        p0.b(xu3.d, g26.U);
        p1.getMargin();
        qa7.P(ColumnScopeInstance.b(..), CarouselComponentStyle$PageControlStyles.getMargin(..));
        p5.e0(740999175);
        p5.f(h.e(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_135;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_13d;
      L_135:
        new CarouselComponentViewKt$PagerIndicator$1$1(h.e(..));
        p5.o0(new CarouselComponentViewKt$PagerIndicator$1$1(..));
      L_13d:
        p5.q(0);
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), ShadowStyleKt.rememberShadowStyle(..), new CarouselComponentViewKt$PagerIndicator$1$1(..));
        p5.e0(741001707);
        p5.f(h.e(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_159;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_161;
      L_159:
        new CarouselComponentViewKt$PagerIndicator$2$1(h.e(..));
        p5.o0(new CarouselComponentViewKt$PagerIndicator$2$1(..));
      L_161:
        p5.q(0);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), ColorStyleKt.getForCurrentTheme(..), new CarouselComponentViewKt$PagerIndicator$2$1(..));
        p5.e0(741004071);
        p5.f(h.e(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_17d;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_185;
      L_17d:
        new CarouselComponentViewKt$PagerIndicator$3$1(h.e(..));
        p5.o0(new CarouselComponentViewKt$PagerIndicator$3$1(..));
      L_185:
        p5.q(0);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), BorderStyleKt.rememberBorderStyle(..), new CarouselComponentViewKt$PagerIndicator$3$1(..));
        p1.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), CarouselComponentStyle$PageControlStyles.getPadding(..));
        m95.a(wo.e, g26.R, p5, 54);
        np3.F(p5);
        p5.l();
        b.d(p5, qa7.P(..));
        Object.getClass();
        p5.i0();
        if (if-eqz(S)) goto L_1bf;
        p5.k(d.b);
      L_1bf:
        p5.r0();
      L_1c2:
        ha4.z(p5, m95.a(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1e0;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1e3;
      L_1e0:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_1e3:
        ha4.z(p5, b.d(..), d.d);
        p5.e0(-96725509);
      L_1ef:
        if (if-ge(0, p2)) goto L_20e;
        CarouselComponentViewKt.Indicator(p4, 0, p2, p1, p5, d.d);
      L_20e:
        p5.q(0);
        p5.q(1);
      L_218:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_22f;
        new CarouselComponentViewKt$PagerIndicator$5(p0, p1, p2, p3, p3, p6, p7);
        d = new CarouselComponentViewKt$PagerIndicator$5(..);
      L_22f:
        return;
    }

    private static final ek5 PagerIndicator$lambda$19(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    public static void a(PaywallComponentInteractionData p0) {
        CarouselComponentViewKt.CarouselComponentView$lambda$0(p0);
        return;
    }

    public static final void access$CarouselComponentView$lambda$10(zx3 p0, int p1) {
        CarouselComponentViewKt.CarouselComponentView$lambda$10(p0, p1);
        return;
    }

    public static final void access$CarouselComponentView_Loop_Preview(yo0 p0, int p1) {
        CarouselComponentViewKt.CarouselComponentView_Loop_Preview(p0, p1);
        return;
    }

    public static final void access$CarouselComponentView_Preview(yo0 p0, int p1) {
        CarouselComponentViewKt.CarouselComponentView_Preview(p0, p1);
        return;
    }

    public static final void access$CarouselComponentView_Top_Preview(yo0 p0, int p1) {
        CarouselComponentViewKt.CarouselComponentView_Top_Preview(p0, p1);
        return;
    }

    public static final void access$EnableAutoAdvance(CarouselComponent$AutoAdvancePages p0, e p1, boolean p2, int p3, ProgrammaticPageTrackingFlag p4, yo0 p5, int p6) {
        CarouselComponentViewKt.EnableAutoAdvance(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void access$Indicator(e p0, int p1, int p2, CarouselComponentStyle$PageControlStyles p3, yo0 p4, int p5) {
        CarouselComponentViewKt.Indicator(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final float access$Indicator$lambda$26(zt5 p0) {
        CarouselComponentViewKt.Indicator$lambda$26(p0);
        return CarouselComponentViewKt.Indicator$lambda$26(..);
    }

    public static final float access$Indicator$lambda$35(zt5 p0) {
        CarouselComponentViewKt.Indicator$lambda$35(p0);
        return CarouselComponentViewKt.Indicator$lambda$35(..);
    }

    public static final void access$PagerIndicator(rl0 p0, CarouselComponentStyle$PageControlStyles p1, int p2, e p3, av3 p4, yo0 p5, int p6, int p7) {
        CarouselComponentViewKt.PagerIndicator(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final ek5 access$PagerIndicator$lambda$19(zt5 p0) {
        CarouselComponentViewKt.PagerIndicator$lambda$19(p0);
        return CarouselComponentViewKt.PagerIndicator$lambda$19(..);
    }

    public static final av3 access$pageHeightModifier(SizeConstraint p0, av3 p1) {
        CarouselComponentViewKt.pageHeightModifier(p0, p1);
        return CarouselComponentViewKt.pageHeightModifier(..);
    }

    private static final av3 fillPageModifierOrEmpty(SizeConstraint p0, int p1, c81 p2) {
        if (if-eqz(p0)) goto L_11;
        if (if-lez(p1)) goto L_11;
        p2.b0(p1);
        b.g(xu3.d, c81.b0(..));
        return b.g(..);
      L_11:
        return xu3.d;
    }

    private static final int getInitialPage(CarouselComponentState p0) {
        p0.getLoop();
        if (if-eqz(CarouselComponentState.getLoop(..))) goto L_1d;
      L_9:
        p0.getPages();
        CarouselComponentState.getPages(..).size();
        p0.getInitialPageIndex();
        if (if-eq(List.size(..), CarouselComponentState.getInitialPageIndex(..))) goto L_1c;
      L_1c:
        return 1073741823;
      L_1d:
        p0.getInitialPageIndex();
        return CarouselComponentState.getInitialPageIndex(..);
    }

    public static final Integer nextAutoAdvanceTargetPage(boolean p0, int p1, int p2) {
        if (if-gtz(p1)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(p0)) goto L_d;
        Integer.valueOf(p2);
        return Integer.valueOf(..);
      L_d:
        if (if-lt(p2, p1)) goto L_12;
        return 0;
      L_12:
        Integer.valueOf(p2);
        return Integer.valueOf(..);
    }

    private static final av3 pageHeightModifier(SizeConstraint p0, av3 p1) {
        if (if-eqz(p0)) goto L_5;
        return p1;
      L_5:
        return xu3.d;
    }

    private static final CarouselComponentStyle previewCarouselComponentStyle-2XaYeUA(List p0, int p1, ya p2, boolean p3, Size p4, float p5, float p6, long p7, cd4 p8, cd4 p9, Shape p10, BorderStyles p11, ShadowStyles p12, CarouselComponentStyle$PageControlStyles p13, boolean p14, CarouselComponent$AutoAdvancePages p15) {
        p0.size();
        new ArrayList(List.size(..));
      L_a:
        if (if-ge(0, List.size(..))) goto L_13;
        new ArrayList(..).add(0);
      L_13:
        ColorStyle$Solid.constructor-impl(p7, v35);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v5);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new CarouselComponentStyle(p0, new ArrayList(..), p1, p2, p3, p4, p5, p6, BackgroundStyles$Color.box-impl(..), p8, p9, p10, p11, p12, p13);
        return new CarouselComponentStyle(..);
    }

    public static CarouselComponentStyle previewCarouselComponentStyle-2XaYeUA$default(List p0, int p1, ya p2, boolean p3, Size p4, float p5, float p6, long p7, cd4 p8, cd4 p9, Shape p10, BorderStyles p11, ShadowStyles p12, CarouselComponentStyle$PageControlStyles p13, boolean p14, CarouselComponent$AutoAdvancePages p15, int p16, Object p17) {
        if (if-eqz(v1)) goto L_b;
        CarouselComponentViewKt.previewPages();
      L_b:
      L_d:
        if (if-eqz(v2)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(v4)) goto L_1c;
      L_1c:
      L_1e:
        if (if-eqz(v5)) goto L_25;
      L_25:
      L_27:
        if (if-eqz(v7)) goto L_3c;
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
      L_3c:
      L_3e:
        if (if-eqz(new SizeConstraint$Fit(..))) goto L_45;
      L_45:
      L_47:
        if (if-eqz(new SizeConstraint$Fit(..))) goto L_4e;
      L_4e:
      L_50:
        if (if-eqz(v11)) goto L_57;
      L_57:
      L_59:
        if (if-eqz(v13)) goto L_64;
        new gd4(0, 0, 0, 0);
      L_64:
      L_66:
        if (if-eqz(v15)) goto L_71;
        qa7.b(0, 16.0f, 1);
      L_71:
      L_73:
        if (if-eqz(16.0f)) goto L_7d;
        new Shape$Rectangle(0, 1, 0);
      L_7d:
      L_7f:
        if (if-eqz(v3)) goto L_9f;
        ColorStyle$Solid.constructor-impl(wk0.i, v17);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v17);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
      L_9f:
      L_a5:
        if (if-eqz(2.0f)) goto L_d4;
        ColorStyle$Solid.constructor-impl(wk0.b, v18);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v18);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 5.0f, 0, 3.0f, 0);
      L_d4:
      L_d6:
        if (if-eqz(new ColorStyles(..))) goto L_e0;
        CarouselComponentViewKt.previewPageControl$default(0, 1, 0);
      L_e0:
      L_e2:
        if (if-eqz(0)) goto L_e8;
      L_e8:
      L_ea:
        if (if-eqz(p16)) goto L_f3;
      L_f3:
        CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA(2.0f, 2, p2, p3, p4, p5, p6, p7, 0, p8, p9, p10, p11, p12, p13, p14);
        return CarouselComponentViewKt.previewCarouselComponentStyle-2XaYeUA(..);
    }

    private static final StackComponentStyle previewPage-ecKwGiE(String p0, long p1, int p2) {
        PreviewHelpersKt.previewTextComponentStyle$default(p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.CENTER);
        new SizeConstraint$Fixed(p2, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fixed(..));
        ColorStyle$Solid.constructor-impl(p1, v29);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        qa7.b(0, 16.0f, 1);
        new gd4(0, 0, 0, 0);
        new Shape$Rectangle(0, 1, 0);
        new StackComponentStyle(a.c(..), new Dimension$Vertical(..), 1, new Size(..), 8.0f, BackgroundStyles$Color.box-impl(..), qa7.b(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        return new StackComponentStyle(..);
    }

    private static final CarouselComponentStyle$PageControlStyles previewPageControl(CarouselComponent$PageControl$Position p0) {
        new gd4(8.0f, 8.0f, 8.0f, 8.0f);
        new gd4(8.0f, 8.0f, 8.0f, 8.0f);
        ColorStyle$Solid.constructor-impl(wk0.h, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(4.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v9);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v9);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 8.0f, 8.0f, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 20.0f);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        bf1.b(2.0f);
        new CarouselComponentStyle$IndicatorStyles(14.0f, 10.0f, new ColorStyles(..), new ColorStyles(..), bf1.b(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.d, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new CarouselComponentStyle$IndicatorStyles(8.0f, 8.0f, new ColorStyles(..), 0, 0, 0);
        new CarouselComponentStyle$PageControlStyles(p0, 4.0f, new gd4(..), new gd4(..), new ColorStyles(..), Shape$Pill.INSTANCE, new BorderStyles(..), new ShadowStyles(..), new CarouselComponentStyle$IndicatorStyles(..), new CarouselComponentStyle$IndicatorStyles(..), 0);
        return new CarouselComponentStyle$PageControlStyles(..);
    }

    public static CarouselComponentStyle$PageControlStyles previewPageControl$default(CarouselComponent$PageControl$Position p0, int p1, Object p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        CarouselComponentViewKt.previewPageControl(CarouselComponent$PageControl$Position.BOTTOM);
        return CarouselComponentViewKt.previewPageControl(..);
    }

    private static final List previewPages() {
        CarouselComponentViewKt.previewPage-ecKwGiE("Page 1", wk0.g, v1, 200);
        CarouselComponentViewKt.previewPage-ecKwGiE("Page 2", wk0.h, "Page 1", 100);
        CarouselComponentViewKt.previewPage-ecKwGiE("Page 3", wk0.i, "Page 2", 300);
        CarouselComponentViewKt.previewPage-ecKwGiE("Page 4", wk0.j, "Page 3", 200);
        b.j(v0);
        return b.j(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.ProgrammaticPageTrackingFlag
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class ProgrammaticPageTrackingFlag {
    private boolean shouldSkipNextPageChange;

    public ProgrammaticPageTrackingFlag() {
        new Object();
        return;
    }

    public final void clear() {
        shouldSkipNextPageChange = 0;
        return;
    }

    public final boolean consumeShouldSkipPageChange() {
        shouldSkipNextPageChange = 0;
        return shouldSkipNextPageChange;
    }

    public final void markProgrammaticScrollStarted() {
        shouldSkipNextPageChange = 1;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$1 extends Lambda {
    public static final CarouselComponentState$1 INSTANCE;

    static <clinit>() {
        new CarouselComponentState$1();
        INSTANCE = new CarouselComponentState$1(..);
        return;
    }

    public CarouselComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentState$1.invoke();
        return CarouselComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$autoAdvance$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$autoAdvance$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$autoAdvance$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final CarouselComponent$AutoAdvancePages invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_16;
        PartialCarouselComponent.getAutoAdvance();
        if (if-nez(PartialCarouselComponent.getAutoAdvance(..))) goto L_15;
      L_15:
        return PartialCarouselComponent.getAutoAdvance(..);
      L_16:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getAutoAdvance();
        return CarouselComponentStyle.getAutoAdvance(..);
    }

    public Object invoke() {
        CarouselComponentState$autoAdvance$2.invoke();
        return CarouselComponentState$autoAdvance$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$background$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$background$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$background$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BackgroundStyles invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedCarouselPartial.getBackgroundStyles();
        if (if-nez(PresentedCarouselPartial.getBackgroundStyles(..))) goto L_f;
      L_f:
        return PresentedCarouselPartial.getBackgroundStyles(..);
      L_10:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getBackground();
        return CarouselComponentStyle.getBackground(..);
    }

    public Object invoke() {
        CarouselComponentState$background$2.invoke();
        return CarouselComponentState$background$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$border$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$border$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$border$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BorderStyles invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedCarouselPartial.getBorderStyles();
        if (if-nez(PresentedCarouselPartial.getBorderStyles(..))) goto L_f;
      L_f:
        return PresentedCarouselPartial.getBorderStyles(..);
      L_10:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getBorder();
        return CarouselComponentStyle.getBorder(..);
    }

    public Object invoke() {
        CarouselComponentState$border$2.invoke();
        return CarouselComponentState$border$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$initialPageIndex$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$initialPageIndex$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$initialPageIndex$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_19;
        PartialCarouselComponent.getInitialPageIndex();
        if (if-eqz(PartialCarouselComponent.getInitialPageIndex(..))) goto L_19;
        Integer.intValue();
      L_19:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getInitialPageIndex();
      L_23:
        Integer.valueOf(CarouselComponentStyle.getInitialPageIndex(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentState$initialPageIndex$2.invoke();
        return CarouselComponentState$initialPageIndex$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$loop$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$loop$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$loop$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_19;
        PartialCarouselComponent.getLoop();
        if (if-eqz(PartialCarouselComponent.getLoop(..))) goto L_19;
        PartialCarouselComponent.getLoop(..).booleanValue();
      L_19:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getLoop();
      L_23:
        Boolean.valueOf(CarouselComponentStyle.getLoop(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentState$loop$2.invoke();
        return CarouselComponentState$loop$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$margin$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$margin$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_1f;
        PartialCarouselComponent.getMargin();
        if (if-eqz(PartialCarouselComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialCarouselComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getMargin();
        return CarouselComponentStyle.getMargin(..);
    }

    public Object invoke() {
        CarouselComponentState$margin$2.invoke();
        return CarouselComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$padding$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$padding$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_1f;
        PartialCarouselComponent.getPadding();
        if (if-eqz(PartialCarouselComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialCarouselComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPadding();
        return CarouselComponentStyle.getPadding(..);
    }

    public Object invoke() {
        CarouselComponentState$padding$2.invoke();
        return CarouselComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$pageAlignment$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$pageAlignment$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$pageAlignment$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentState$pageAlignment$2.invoke();
        return CarouselComponentState$pageAlignment$2.invoke(..);
    }

    public final ya invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_1c;
        PartialCarouselComponent.getPageAlignment();
        if (if-eqz(PartialCarouselComponent.getPageAlignment(..))) goto L_1c;
        AlignmentKt.toAlignment(PartialCarouselComponent.getPageAlignment(..));
        if (if-nez(AlignmentKt.toAlignment(..))) goto L_1b;
      L_1b:
        return AlignmentKt.toAlignment(..);
      L_1c:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPageAlignment();
        return CarouselComponentStyle.getPageAlignment(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$pageControl$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$pageControl$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$pageControl$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final CarouselComponentStyle$PageControlStyles invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedCarouselPartial.getPageControlStyles();
        if (if-nez(PresentedCarouselPartial.getPageControlStyles(..))) goto L_f;
      L_f:
        return PresentedCarouselPartial.getPageControlStyles(..);
      L_10:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPageControl();
        return CarouselComponentStyle.getPageControl(..);
    }

    public Object invoke() {
        CarouselComponentState$pageControl$2.invoke();
        return CarouselComponentState$pageControl$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$pagePeek$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$pagePeek$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$pagePeek$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentState$pagePeek$2.invoke-D9Ej5fM();
        bf1.b(CarouselComponentState$pagePeek$2.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_1a;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_1a;
        PartialCarouselComponent.getPagePeek();
        if (if-eqz(PartialCarouselComponent.getPagePeek(..))) goto L_1a;
        Integer.intValue();
        return Integer.intValue(..);
      L_1a:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPagePeek-D9Ej5fM();
        return CarouselComponentStyle.getPagePeek-D9Ej5fM(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$pageSpacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$pageSpacing$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$pageSpacing$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentState$pageSpacing$2.invoke-D9Ej5fM();
        bf1.b(CarouselComponentState$pageSpacing$2.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_19;
        PartialCarouselComponent.getPageSpacing();
        if (if-eqz(PartialCarouselComponent.getPageSpacing(..))) goto L_19;
        Float.floatValue();
        return Float.floatValue(..);
      L_19:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPageSpacing-D9Ej5fM();
        return CarouselComponentStyle.getPageSpacing-D9Ej5fM(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$pages$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$pages$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$pages$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentState$pages$2.invoke();
        return CarouselComponentState$pages$2.invoke(..);
    }

    public final List invoke() {
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getPages();
        return CarouselComponentStyle.getPages(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$presentedPartial$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$presentedPartial$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedCarouselPartial invoke() {
        CarouselComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(CarouselComponentState.access$getWindowSize(..));
        CarouselComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getOverrides();
        CarouselComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        CarouselComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        CarouselComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        new ConditionContext(0, Function0.invoke(..), 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(CarouselComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        CarouselComponentState$presentedPartial$2.invoke();
        return CarouselComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$shadow$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$shadow$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ShadowStyles invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedCarouselPartial.getShadowStyles();
        if (if-nez(PresentedCarouselPartial.getShadowStyles(..))) goto L_f;
      L_f:
        return PresentedCarouselPartial.getShadowStyles(..);
      L_10:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getShadow();
        return CarouselComponentStyle.getShadow(..);
    }

    public Object invoke() {
        CarouselComponentState$shadow$2.invoke();
        return CarouselComponentState$shadow$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$shape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$shape$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$shape$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_1c;
        PartialCarouselComponent.getShape();
        if (if-eqz(PartialCarouselComponent.getShape(..))) goto L_1c;
        ShapeKt.toShape(PartialCarouselComponent.getShape(..));
        if (if-nez(ShapeKt.toShape(..))) goto L_1b;
      L_1b:
        return ShapeKt.toShape(..);
      L_1c:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getShape();
        ShapeKt.toShape(CarouselComponentStyle.getShape(..));
        return ShapeKt.toShape(..);
    }

    public Object invoke() {
        CarouselComponentState$shape$2.invoke();
        return CarouselComponentState$shape$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$size$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$size$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_16;
        PartialCarouselComponent.getSize();
        if (if-nez(PartialCarouselComponent.getSize(..))) goto L_15;
      L_15:
        return PartialCarouselComponent.getSize(..);
      L_16:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getSize();
        return CarouselComponentStyle.getSize(..);
    }

    public Object invoke() {
        CarouselComponentState$size$2.invoke();
        return CarouselComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentState$visible$2 extends Lambda {
    final CarouselComponentState this$0;

    public CarouselComponentState$visible$2(CarouselComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        CarouselComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(CarouselComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedCarouselPartial.getPartial();
        if (if-eqz(PresentedCarouselPartial.getPartial(..))) goto L_19;
        PartialCarouselComponent.getVisible();
        if (if-eqz(PartialCarouselComponent.getVisible(..))) goto L_19;
        Boolean.booleanValue();
      L_19:
        CarouselComponentState.access$getStyle$p(this$0);
        CarouselComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(CarouselComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentState$visible$2.invoke();
        return CarouselComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1.invoke();
        return CarouselComponentStateKt$rememberUpdatedCarouselComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        $paywallState.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1.invoke();
        return CarouselComponentStateKt$rememberUpdatedCarouselComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1.invoke();
        return CarouselComponentStateKt$rememberUpdatedCarouselComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1.invoke();
        return CarouselComponentStateKt$rememberUpdatedCarouselComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final CarouselComponentStyle $style;

    public CarouselComponentViewKt$CarouselComponentView$2(CarouselComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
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
        CarouselComponentViewKt$CarouselComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.CarouselComponentView($style, $state, $clickHandler, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$4$1 extends SuspendLambda {
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final int $pageCount;
    final e $pagerState;
    final ProgrammaticPageTrackingFlag $skipProgrammaticPageTracking;
    final CarouselComponentStyle $style;
    int label;

    public CarouselComponentViewKt$CarouselComponentView$4$1(e p0, ProgrammaticPageTrackingFlag p1, int p2, PaywallComponentInteractionTracker p3, CarouselComponentStyle p4, nv0 p5) {
        $pagerState = p0;
        $skipProgrammaticPageTracking = p1;
        $pageCount = p2;
        $componentInteractionTracker = p3;
        $style = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CarouselComponentViewKt$CarouselComponentView$4$1($pagerState, $skipProgrammaticPageTracking, $pageCount, $componentInteractionTracker, $style, p1);
        return new CarouselComponentViewKt$CarouselComponentView$4$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView$4$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView$4$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CarouselComponentViewKt$CarouselComponentView$4$1.create(p0, p1);
        CarouselComponentViewKt$CarouselComponentView$4$1.invokeSuspend(Unit.a);
        return CarouselComponentViewKt$CarouselComponentView$4$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        new Object();
        i.k();
        d = tg4.k(..);
        new CarouselComponentViewKt$CarouselComponentView$4$1$1($pagerState);
        h.l(new CarouselComponentViewKt$CarouselComponentView$4$1$1(..));
        new CarouselComponentViewKt$CarouselComponentView$4$1$2(new Object(..), $skipProgrammaticPageTracking, $pageCount, $componentInteractionTracker, $style);
        label = 1;
        h.l(..).collect(new CarouselComponentViewKt$CarouselComponentView$4$1$2(..), 0);
        if (if-ne(AbstractFlow.collect(..), CoroutineSingletons.d)) goto L_4d;
        return CoroutineSingletons.d;
      L_4d:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$4$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$4$1$1 extends Lambda {
    final e $pagerState;

    public CarouselComponentViewKt$CarouselComponentView$4$1$1(e p0) {
        $pagerState = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        i.k();
        Integer.valueOf(tg4.k(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentViewKt$CarouselComponentView$4$1$1.invoke();
        return CarouselComponentViewKt$CarouselComponentView$4$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$4$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$4$1$2 {
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final int $pageCount;
    final Ref$IntRef $previousPage;
    final ProgrammaticPageTrackingFlag $skipProgrammaticPageTracking;
    final CarouselComponentStyle $style;

    public CarouselComponentViewKt$CarouselComponentView$4$1$2(Ref$IntRef p0, ProgrammaticPageTrackingFlag p1, int p2, PaywallComponentInteractionTracker p3, CarouselComponentStyle p4) {
        $previousPage = p0;
        $skipProgrammaticPageTracking = p1;
        $pageCount = p2;
        $componentInteractionTracker = p3;
        $style = p4;
        new Object();
        return;
    }

    private static final String emit$pageName(CarouselComponentStyle p0, int p1) {
        p0.getPageContextNames();
        CollectionsKt.P(p1, CarouselComponentStyle.getPageContextNames(..));
        if (if-eqz(CollectionsKt.P(..))) goto L_14;
        StringsKt.N(CollectionsKt.P(..));
        if (if-nez(StringsKt.N(..))) goto L_14;
        return CollectionsKt.P(..);
      L_14:
        return 0;
    }

    public final Object emit(int p0, nv0 p1) {
        if (if-eq(p0, d)) goto L_42;
        $skipProgrammaticPageTracking.consumeShouldSkipPageChange();
        if (if-nez(ProgrammaticPageTrackingFlag.consumeShouldSkipPageChange(..))) goto L_3e;
        $style.getComponentName();
        $style.getInitialPageIndex();
        CarouselComponentViewKt$CarouselComponentView$4$1$2.emit$pageName($style, v3);
        CarouselComponentViewKt$CarouselComponentView$4$1$2.emit$pageName($style, v2);
        new CarouselPageChangeInteraction(CarouselComponentStyle.getComponentName(..), v2, v3, CarouselComponentStyle.getInitialPageIndex(..), CarouselComponentViewKt$CarouselComponentView$4$1$2.emit$pageName(..), CarouselComponentViewKt$CarouselComponentView$4$1$2.emit$pageName(..));
        PaywallComponentInteractionFactoriesKt.paywallCarouselPageChange(new CarouselPageChangeInteraction(..));
        $componentInteractionTracker.track(PaywallComponentInteractionFactoriesKt.paywallCarouselPageChange(..));
      L_3e:
        d = p0;
      L_42:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        p0.intValue();
        CarouselComponentViewKt$CarouselComponentView$4$1$2.emit(Number.intValue(..), p1);
        return CarouselComponentViewKt$CarouselComponentView$4$1$2.emit(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$5$1 extends Lambda {
    final CarouselComponentState $carouselState;

    public CarouselComponentViewKt$CarouselComponentView$5$1(CarouselComponentState p0) {
        $carouselState = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        $carouselState.getShape();
        ShadowKt.shadow(p0, p1, CarouselComponentState.getShape(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView$5$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$6$1 extends Lambda {
    final CarouselComponentState $carouselState;

    public CarouselComponentViewKt$CarouselComponentView$6$1(CarouselComponentState p0) {
        $carouselState = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BackgroundStyle p1) {
        p0.getClass();
        p1.getClass();
        $carouselState.getShape();
        BackgroundKt.background(p0, p1, CarouselComponentState.getShape(..));
        return BackgroundKt.background(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView$6$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView$6$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$7$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$7$1 extends Lambda {
    final CarouselComponentState $carouselState;

    public CarouselComponentViewKt$CarouselComponentView$7$1(CarouselComponentState p0) {
        $carouselState = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        $carouselState.getShape();
        BorderKt.border(p0, p1, CarouselComponentState.getShape(..));
        p1.getWidth-D9Ej5fM();
        qa7.Q(BorderKt.border(..), BorderStyle.getWidth-D9Ej5fM(..));
        return qa7.Q(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView$7$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView$7$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$8$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$8$1$1 extends Lambda {
    final zx3 $pagerHeightPx$delegate;

    public CarouselComponentViewKt$CarouselComponentView$8$1$1(zx3 p0) {
        $pagerHeightPx$delegate = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        CarouselComponentViewKt$CarouselComponentView$8$1$1.invoke-ozmzZPI(a, v1);
        return Unit.a;
    }

    public final void invoke-ozmzZPI(long p0) {
        CarouselComponentViewKt.access$CarouselComponentView$lambda$10($pagerHeightPx$delegate, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$8$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$8$2 extends Lambda {
    final CarouselComponentState $carouselState;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $fillPageModifier;
    final int $pageCount;
    final PaywallState$Loaded$Components $state;

    public CarouselComponentViewKt$CarouselComponentView$8$2(CarouselComponentState p0, int p1, av3 p2, PaywallState$Loaded$Components p3, Function2 p4, PaywallComponentInteractionTracker p5) {
        $carouselState = p0;
        $pageCount = p1;
        $fillPageModifier = p2;
        $state = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        p1.intValue();
        p3.intValue();
        CarouselComponentViewKt$CarouselComponentView$8$2.invoke(p0, Number.intValue(..), p2, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(je4 p0, int p1, yo0 p2, int p3) {
        p0.getClass();
        $carouselState.getPages();
        CarouselComponentState.getPages(..).get(p1);
        List.get(..).getSize();
        StackComponentStyle.getSize(..).getHeight();
        CarouselComponentViewKt.access$pageHeightModifier(Size.getHeight(..), $fillPageModifier);
        StackComponentViewKt.StackComponentView(List.get(..), $state, $clickHandler, CarouselComponentViewKt.access$pageHeightModifier(..), 0, 0, 0, 0, $componentInteractionTracker, p2, 0, 240);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$8$pageControl$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$8$pageControl$1 extends Lambda {
    final CarouselComponentState $carouselState;
    final int $pageCount;
    final e $pagerState;
    final rl0 $this_Column;

    public CarouselComponentViewKt$CarouselComponentView$8$pageControl$1(CarouselComponentState p0, rl0 p1, int p2, e p3) {
        $carouselState = p0;
        $this_Column = p1;
        $pageCount = p2;
        $pagerState = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$CarouselComponentView$8$pageControl$1.invoke(p0, Number.intValue(..));
        return CarouselComponentViewKt$CarouselComponentView$8$pageControl$1.invoke(..);
    }

    public final Unit invoke(yo0 p0, int p1) {
        p0.e0(-1232729786);
        $carouselState.getPageControl();
        if (if-nez(CarouselComponentState.getPageControl(..))) goto L_13;
      L_13:
        CarouselComponentViewKt.access$PagerIndicator($this_Column, CarouselComponentState.getPageControl(..), $pageCount, $pagerState, 0, p0, 0, 8);
      L_22:
        p0.q(0);
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$9
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$9 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final CarouselComponentStyle $style;

    public CarouselComponentViewKt$CarouselComponentView$9(CarouselComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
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
        CarouselComponentViewKt$CarouselComponentView$9.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.CarouselComponentView($style, $state, $clickHandler, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView$pagerState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView$pagerState$1$1 extends Lambda {
    final CarouselComponentState $carouselState;
    final int $pageCount;

    public CarouselComponentViewKt$CarouselComponentView$pagerState$1$1(CarouselComponentState p0, int p1) {
        $carouselState = p0;
        $pageCount = p1;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        $carouselState.getLoop();
        if (if-eqz(CarouselComponentState.getLoop(..))) goto L_c;
      L_c:
      L_e:
        Integer.valueOf($pageCount);
        return Integer.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentViewKt$CarouselComponentView$pagerState$1$1.invoke();
        return CarouselComponentViewKt$CarouselComponentView$pagerState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1 extends SuspendLambda {
    int label;

    public CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1(p1);
        return new CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1.create(p0, p1);
        CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1.invokeSuspend(Unit.a);
        return CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView_Loop_Preview$1$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_c;
        b.b(p0);
        return Unit.a;
      L_c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2 extends Lambda {
    final int $$changed;

    public CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$CarouselComponentView_Loop_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$CarouselComponentView_Loop_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Preview$1$1 extends SuspendLambda {
    int label;

    public CarouselComponentViewKt$CarouselComponentView_Preview$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CarouselComponentViewKt$CarouselComponentView_Preview$1$1(p1);
        return new CarouselComponentViewKt$CarouselComponentView_Preview$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        CarouselComponentViewKt$CarouselComponentView_Preview$1$1.create(p0, p1);
        CarouselComponentViewKt$CarouselComponentView_Preview$1$1.invokeSuspend(Unit.a);
        return CarouselComponentViewKt$CarouselComponentView_Preview$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView_Preview$1$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView_Preview$1$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_c;
        b.b(p0);
        return Unit.a;
      L_c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Preview$2 extends Lambda {
    final int $$changed;

    public CarouselComponentViewKt$CarouselComponentView_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$CarouselComponentView_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$CarouselComponentView_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1 extends SuspendLambda {
    int label;

    public CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1(p1);
        return new CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1.create(p0, p1);
        CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1.invokeSuspend(Unit.a);
        return CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1.invoke(p0, p1);
        return CarouselComponentViewKt$CarouselComponentView_Top_Preview$1$1.invoke(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_c;
        b.b(p0);
        return Unit.a;
      L_c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$CarouselComponentView_Top_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$CarouselComponentView_Top_Preview$2 extends Lambda {
    final int $$changed;

    public CarouselComponentViewKt$CarouselComponentView_Top_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$CarouselComponentView_Top_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$CarouselComponentView_Top_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$EnableAutoAdvance$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$EnableAutoAdvance$1$1 extends SuspendLambda {
    final CarouselComponent$AutoAdvancePages $autoAdvance;
    final int $pageCount;
    final e $pagerState;
    final boolean $shouldLoop;
    final ProgrammaticPageTrackingFlag $skipProgrammaticPageTracking;
    int label;

    public CarouselComponentViewKt$EnableAutoAdvance$1$1(CarouselComponent$AutoAdvancePages p0, e p1, boolean p2, int p3, ProgrammaticPageTrackingFlag p4, nv0 p5) {
        $autoAdvance = p0;
        $pagerState = p1;
        $shouldLoop = p2;
        $pageCount = p3;
        $skipProgrammaticPageTracking = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CarouselComponentViewKt$EnableAutoAdvance$1$1($autoAdvance, $pagerState, $shouldLoop, $pageCount, $skipProgrammaticPageTracking, p1);
        return new CarouselComponentViewKt$EnableAutoAdvance$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$EnableAutoAdvance$1$1.invoke(p0, p1);
        return CarouselComponentViewKt$EnableAutoAdvance$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CarouselComponentViewKt$EnableAutoAdvance$1$1.create(p0, p1);
        CarouselComponentViewKt$EnableAutoAdvance$1$1.invokeSuspend(Unit.a);
        return CarouselComponentViewKt$EnableAutoAdvance$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_1b;
        if (if-eq(label, 1)) goto L_17;
        if (if-ne(label, 2)) goto L_11;
        b.b(p0);
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_17:
        b.b(p0);
      L_1b:
        b.b(p0);
      L_1e:
        $autoAdvance.getMsTimePerPage();
        label = 1;
        DelayKt.b(v5, v6, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_2e;
      L_2e:
        k.b();
        if (if-nez(i.b(..))) goto L_1e;
        i.k();
        CarouselComponentViewKt.nextAutoAdvanceTargetPage($shouldLoop, $pageCount, tg4.k(..));
        if (if-eqz(CarouselComponentViewKt.nextAutoAdvanceTargetPage(..))) goto L_1e;
        $skipProgrammaticPageTracking.markProgrammaticScrollStarted();
        Integer.intValue();
        $autoAdvance.getMsTransitionTime();
        zx6.d0(CarouselComponent$AutoAdvancePages.getMsTransitionTime(..), 0, 0, 6);
        label = 2;
        e.g($pagerState, Integer.intValue(..), zx6.d0(..), "call to 'resume' before 'invoke' with coroutine", 2);
        if (if-ne(e.g(..), CoroutineSingletons.d)) goto L_1e;
      L_6d:
        return CoroutineSingletons.d;
        $skipProgrammaticPageTracking.clear();
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$EnableAutoAdvance$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$EnableAutoAdvance$2 extends Lambda {
    final int $$changed;
    final CarouselComponent$AutoAdvancePages $autoAdvance;
    final int $pageCount;
    final e $pagerState;
    final boolean $shouldLoop;
    final ProgrammaticPageTrackingFlag $skipProgrammaticPageTracking;

    public CarouselComponentViewKt$EnableAutoAdvance$2(CarouselComponent$AutoAdvancePages p0, e p1, boolean p2, int p3, ProgrammaticPageTrackingFlag p4, int p5) {
        $autoAdvance = p0;
        $pagerState = p1;
        $shouldLoop = p2;
        $pageCount = p3;
        $skipProgrammaticPageTracking = p4;
        $$changed = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$EnableAutoAdvance$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$EnableAutoAdvance($autoAdvance, $pagerState, $shouldLoop, $pageCount, $skipProgrammaticPageTracking, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$1$1 extends Lambda {
    final long $strokeColor;
    final zt5 $strokeWidth$delegate;

    public CarouselComponentViewKt$Indicator$1$1(long p0, zt5 p1) {
        $strokeColor = p0;
        $strokeWidth$delegate = p1;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        CarouselComponentViewKt.access$Indicator$lambda$35($strokeWidth$delegate);
        ShapeKt.toShape(Shape$Pill.INSTANCE);
        t40.j(p0, CarouselComponentViewKt.access$Indicator$lambda$35(..), $strokeColor, v2, ShapeKt.toShape(..));
        return t40.j(..);
    }

    public Object invoke(Object p0) {
        CarouselComponentViewKt$Indicator$1$1.invoke(p0);
        return CarouselComponentViewKt$Indicator$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$2 extends Lambda {
    final int $$changed;
    final CarouselComponentStyle$PageControlStyles $pageControl;
    final int $pageCount;
    final int $pageIndex;
    final e $pagerState;

    public CarouselComponentViewKt$Indicator$2(e p0, int p1, int p2, CarouselComponentStyle$PageControlStyles p3, int p4) {
        $pagerState = p0;
        $pageIndex = p1;
        $pageCount = p2;
        $pageControl = p3;
        $$changed = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$Indicator$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$Indicator($pagerState, $pageIndex, $pageCount, $pageControl, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$progress$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$progress$2$1 extends Lambda {
    final int $pageCount;
    final int $pageIndex;
    final e $pagerState;

    public CarouselComponentViewKt$Indicator$progress$2$1(e p0, int p1, int p2) {
        $pagerState = p0;
        $pageCount = p1;
        $pageIndex = p2;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        i.k();
        if (if-ne($pageIndex, tg4.k(..))) goto L_42;
        sg4.k();
        if (if-ltz(sg4.k(..))) goto L_35;
        sg4.k();
      L_35:
        sg4.k();
      L_42:
        if (if-ne(1.0f, v3)) goto L_63;
        sg4.k();
        if (if-ltz(sg4.k(..))) goto L_63;
        sg4.k();
      L_63:
        if (if-ne($pageIndex, sg4.k(..))) goto L_86;
        sg4.k();
        if (if-gez(sg4.k(..))) goto L_86;
        sg4.k();
      L_86:
        Float.valueOf(sg4.k(..));
        return Float.valueOf(..);
    }

    public Object invoke() {
        CarouselComponentViewKt$Indicator$progress$2$1.invoke();
        return CarouselComponentViewKt$Indicator$progress$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$targetHeight$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$targetHeight$2$1 extends Lambda {
    final CarouselComponentStyle$PageControlStyles $pageControl;
    final zt5 $progress$delegate;

    public CarouselComponentViewKt$Indicator$targetHeight$2$1(CarouselComponentStyle$PageControlStyles p0, zt5 p1) {
        $pageControl = p0;
        $progress$delegate = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentViewKt$Indicator$targetHeight$2$1.invoke-D9Ej5fM();
        bf1.b(CarouselComponentViewKt$Indicator$targetHeight$2$1.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        $pageControl.getDefault();
        CarouselComponentStyle$IndicatorStyles.getHeight-D9Ej5fM();
        $pageControl.getActive();
        CarouselComponentStyle$IndicatorStyles.getHeight-D9Ej5fM();
        CarouselComponentViewKt.access$Indicator$lambda$26($progress$delegate);
        fp2.K(CarouselComponentStyle$IndicatorStyles.getHeight-D9Ej5fM(..), CarouselComponentStyle$IndicatorStyles.getHeight-D9Ej5fM(..), CarouselComponentViewKt.access$Indicator$lambda$26(..));
        return fp2.K(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1 extends Lambda {
    final CarouselComponentStyle$PageControlStyles $pageControl;
    final zt5 $progress$delegate;

    public CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1(CarouselComponentStyle$PageControlStyles p0, zt5 p1) {
        $pageControl = p0;
        $progress$delegate = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1.invoke-D9Ej5fM();
        bf1.b(CarouselComponentViewKt$Indicator$targetStrokeWidth$2$1.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        $pageControl.getDefault();
        CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU();
        if (if-eqz(CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU(..))) goto L_10;
      L_10:
      L_11:
        $pageControl.getActive();
        CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU();
        if (if-eqz(CarouselComponentStyle$IndicatorStyles.getStrokeWidth-lTKBWiU(..))) goto L_1f;
      L_1f:
        CarouselComponentViewKt.access$Indicator$lambda$26($progress$delegate);
        fp2.K(0, d, CarouselComponentViewKt.access$Indicator$lambda$26(..));
        return fp2.K(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$Indicator$targetWidth$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$Indicator$targetWidth$2$1 extends Lambda {
    final CarouselComponentStyle$PageControlStyles $pageControl;
    final zt5 $progress$delegate;

    public CarouselComponentViewKt$Indicator$targetWidth$2$1(CarouselComponentStyle$PageControlStyles p0, zt5 p1) {
        $pageControl = p0;
        $progress$delegate = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        CarouselComponentViewKt$Indicator$targetWidth$2$1.invoke-D9Ej5fM();
        bf1.b(CarouselComponentViewKt$Indicator$targetWidth$2$1.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        $pageControl.getDefault();
        CarouselComponentStyle$IndicatorStyles.getWidth-D9Ej5fM();
        $pageControl.getActive();
        CarouselComponentStyle$IndicatorStyles.getWidth-D9Ej5fM();
        CarouselComponentViewKt.access$Indicator$lambda$26($progress$delegate);
        fp2.K(CarouselComponentStyle$IndicatorStyles.getWidth-D9Ej5fM(..), CarouselComponentStyle$IndicatorStyles.getWidth-D9Ej5fM(..), CarouselComponentViewKt.access$Indicator$lambda$26(..));
        return fp2.K(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$PagerIndicator$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$PagerIndicator$1$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public CarouselComponentViewKt$PagerIndicator$1$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponentViewKt.access$PagerIndicator$lambda$19($composeShape$delegate);
        ShadowKt.shadow(p0, p1, CarouselComponentViewKt.access$PagerIndicator$lambda$19(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$PagerIndicator$1$1.invoke(p0, p1);
        return CarouselComponentViewKt$PagerIndicator$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$PagerIndicator$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$PagerIndicator$2$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public CarouselComponentViewKt$PagerIndicator$2$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ColorStyle p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponentViewKt.access$PagerIndicator$lambda$19($composeShape$delegate);
        BackgroundKt.background(p0, p1, CarouselComponentViewKt.access$PagerIndicator$lambda$19(..));
        return BackgroundKt.background(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$PagerIndicator$2$1.invoke(p0, p1);
        return CarouselComponentViewKt$PagerIndicator$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$PagerIndicator$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$PagerIndicator$3$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public CarouselComponentViewKt$PagerIndicator$3$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        CarouselComponentViewKt.access$PagerIndicator$lambda$19($composeShape$delegate);
        BorderKt.border(p0, p1, CarouselComponentViewKt.access$PagerIndicator$lambda$19(..));
        return BorderKt.border(..);
    }

    public Object invoke(Object p0, Object p1) {
        CarouselComponentViewKt$PagerIndicator$3$1.invoke(p0, p1);
        return CarouselComponentViewKt$PagerIndicator$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$PagerIndicator$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$PagerIndicator$5 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final CarouselComponentStyle$PageControlStyles $pageControl;
    final int $pageCount;
    final e $pagerState;
    final rl0 $this_PagerIndicator;

    public CarouselComponentViewKt$PagerIndicator$5(rl0 p0, CarouselComponentStyle$PageControlStyles p1, int p2, e p3, av3 p4, int p5, int p6) {
        $this_PagerIndicator = p0;
        $pageControl = p1;
        $pageCount = p2;
        $pagerState = p3;
        $modifier = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        CarouselComponentViewKt$PagerIndicator$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        CarouselComponentViewKt.access$PagerIndicator($this_PagerIndicator, $pageControl, $pageCount, $pagerState, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.carousel.CarouselComponentViewKt$PagerIndicator$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.carousel;

final class CarouselComponentViewKt$PagerIndicator$composeShape$2$1 extends Lambda {
    final CarouselComponentStyle$PageControlStyles $pageControl;

    public CarouselComponentViewKt$PagerIndicator$composeShape$2$1(CarouselComponentStyle$PageControlStyles p0) {
        $pageControl = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $pageControl.getShape();
        ShapeKt.toShape(CarouselComponentStyle$PageControlStyles.getShape(..));
        return ShapeKt.toShape(..);
    }

    public Object invoke() {
        CarouselComponentViewKt$PagerIndicator$composeShape$2$1.invoke();
        return CarouselComponentViewKt$PagerIndicator$composeShape$2$1.invoke(..);
    }

}

