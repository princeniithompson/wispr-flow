// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent (39 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

public final class IconComponentState {
    public static final int $stable;
    private final zt5 backgroundColorStyles$delegate;
    private final zt5 baseUrl$delegate;
    private final zt5 border$delegate;
    private final Function0 customVariablesProvider;
    private final zt5 formats$delegate;
    private final zt5 iconBackground$delegate;
    private final zt5 iconName$delegate;
    private final uy3 layoutDirection$delegate;
    private final zt5 margin$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 shadow$delegate;
    private final zt5 shape$delegate;
    private final zt5 size$delegate;
    private final zt5 sizePlusMargin$delegate;
    private final Function0 stateStoreProvider;
    private final IconComponentStyle style;
    private final zt5 tintColor$delegate;
    private final zt5 url$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public IconComponentState(xu6 p0, LayoutDirection p1, IconComponentStyle p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new Object();
        style = p2;
        selectedPackageInfoProvider = p3;
        selectedTabIndexProvider = p4;
        selectedOfferEligibilityProvider = p5;
        customVariablesProvider = p6;
        stateStoreProvider = p7;
        h.g(p0);
        windowSize$delegate = h.g(..);
        h.g(p1);
        layoutDirection$delegate = h.g(..);
        new PackageAwareDelegate(p2, p3, p4, p5);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new IconComponentState$presentedPartial$2(new Object(..));
        h.e(new IconComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new IconComponentState$baseUrl$2(new Object(..));
        h.e(new IconComponentState$baseUrl$2(..));
        baseUrl$delegate = h.e(..);
        new IconComponentState$iconName$2(new Object(..));
        h.e(new IconComponentState$iconName$2(..));
        iconName$delegate = h.e(..);
        new IconComponentState$formats$2(new Object(..));
        h.e(new IconComponentState$formats$2(..));
        formats$delegate = h.e(..);
        new IconComponentState$iconBackground$2(new Object(..));
        h.e(new IconComponentState$iconBackground$2(..));
        iconBackground$delegate = h.e(..);
        new IconComponentState$visible$2(new Object(..));
        h.e(new IconComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new IconComponentState$url$2(new Object(..));
        h.e(new IconComponentState$url$2(..));
        url$delegate = h.e(..);
        new IconComponentState$size$2(new Object(..));
        h.e(new IconComponentState$size$2(..));
        size$delegate = h.e(..);
        new IconComponentState$padding$2(new Object(..));
        h.e(new IconComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new IconComponentState$margin$2(new Object(..));
        h.e(new IconComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new IconComponentState$sizePlusMargin$2(new Object(..));
        h.e(new IconComponentState$sizePlusMargin$2(..));
        sizePlusMargin$delegate = h.e(..);
        new IconComponentState$shape$2(new Object(..));
        h.e(new IconComponentState$shape$2(..));
        shape$delegate = h.e(..);
        new IconComponentState$border$2(new Object(..));
        h.e(new IconComponentState$border$2(..));
        border$delegate = h.e(..);
        new IconComponentState$shadow$2(new Object(..));
        h.e(new IconComponentState$shadow$2(..));
        shadow$delegate = h.e(..);
        new IconComponentState$backgroundColorStyles$2(new Object(..));
        h.e(new IconComponentState$backgroundColorStyles$2(..));
        backgroundColorStyles$delegate = h.e(..);
        new IconComponentState$tintColor$2(new Object(..));
        h.e(new IconComponentState$tintColor$2(..));
        tintColor$delegate = h.e(..);
        return;
    }

    public IconComponentState(xu6 p0, LayoutDirection p1, IconComponentStyle p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(p8)) goto L_1d;
      L_13:
      L_1d:
      L_20:
        new IconComponentState(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final String access$getBaseUrl(IconComponentState p0) {
        p0.getBaseUrl();
        return IconComponentState.getBaseUrl(..);
    }

    public static final Function0 access$getCustomVariablesProvider$p(IconComponentState p0) {
        return customVariablesProvider;
    }

    public static final IconComponent$Formats access$getFormats(IconComponentState p0) {
        p0.getFormats();
        return IconComponentState.getFormats(..);
    }

    public static final IconComponentStyle$Background access$getIconBackground(IconComponentState p0) {
        p0.getIconBackground();
        return IconComponentState.getIconBackground(..);
    }

    public static final LayoutDirection access$getLayoutDirection(IconComponentState p0) {
        p0.getLayoutDirection();
        return IconComponentState.getLayoutDirection(..);
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(IconComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedIconPartial access$getPresentedPartial(IconComponentState p0) {
        p0.getPresentedPartial();
        return IconComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(IconComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getStateStoreProvider$p(IconComponentState p0) {
        return stateStoreProvider;
    }

    public static final IconComponentStyle access$getStyle$p(IconComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(IconComponentState p0) {
        p0.getWindowSize();
        return IconComponentState.getWindowSize(..);
    }

    private final String getBaseUrl() {
        baseUrl$delegate.getValue();
        return zt5.getValue(..);
    }

    private final IconComponent$Formats getFormats() {
        formats$delegate.getValue();
        return zt5.getValue(..);
    }

    private final IconComponentStyle$Background getIconBackground() {
        iconBackground$delegate.getValue();
        return zt5.getValue(..);
    }

    private final String getIconName() {
        iconName$delegate.getValue();
        return zt5.getValue(..);
    }

    private final LayoutDirection getLayoutDirection() {
        layoutDirection$delegate.getValue();
        return zt5.getValue(..);
    }

    private final PresentedIconPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setLayoutDirection(LayoutDirection p0) {
        layoutDirection$delegate.setValue(p0);
        return;
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(IconComponentState p0, xu6 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.update(0);
        return;
    }

    public final ColorStyles getBackgroundColorStyles() {
        backgroundColorStyles$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BorderStyles getBorder() {
        border$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getPadding() {
        padding$delegate.getValue();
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

    public final Size getSizePlusMargin() {
        sizePlusMargin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ColorStyles getTintColor() {
        tintColor$delegate.getValue();
        return zt5.getValue(..);
    }

    public final String getUrl() {
        url$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        if (if-eqz(p0)) goto L_5;
        IconComponentState.setWindowSize(p0);
      L_5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

public final class IconComponentStateKt {
    public static final IconComponentState rememberUpdatedIconComponentState(IconComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-153323417);
        p2.e0(1960799878);
        if (if-le(1960799878, 32)) goto L_25;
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
        new IconComponentStateKt$rememberUpdatedIconComponentState$1$1(p1);
        p2.o0(new IconComponentStateKt$rememberUpdatedIconComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(1960802083);
        if (if-le(1960799878, 32)) goto L_51;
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
        new IconComponentStateKt$rememberUpdatedIconComponentState$2$1(p1);
        p2.o0(new IconComponentStateKt$rememberUpdatedIconComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(1960804459);
        if (if-le(1960799878, 32)) goto L_7c;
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
        new IconComponentStateKt$rememberUpdatedIconComponentState$3$1(p1);
        p2.o0(new IconComponentStateKt$rememberUpdatedIconComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(1960806792);
        if (if-le(1960799878, 32)) goto L_a6;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_aa;
      L_a6:
        if (if-ne(gp0.f(..), 32)) goto L_ac;
      L_aa:
      L_ac:
      L_ad:
        p2.Q();
        if (if-nez(0)) goto L_b5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bd;
      L_b5:
        new IconComponentStateKt$rememberUpdatedIconComponentState$4$1(p1);
        p2.o0(new IconComponentStateKt$rememberUpdatedIconComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(1960808861);
        if (if-le(1960799878, 32)) goto L_d0;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_d6;
      L_d0:
        if (if-ne(gp0.f(..), 32)) goto L_d5;
      L_d5:
      L_d6:
        p2.Q();
        if (if-nez(0)) goto L_de;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e6;
      L_de:
        new IconComponentStateKt$rememberUpdatedIconComponentState$5$1(p1);
        p2.o0(new IconComponentStateKt$rememberUpdatedIconComponentState$5$1(..));
      L_e6:
        p2.q(0);
        IconComponentStateKt.rememberUpdatedIconComponentState(p0, new IconComponentStateKt$rememberUpdatedIconComponentState$1$1(..), new IconComponentStateKt$rememberUpdatedIconComponentState$2$1(..), new IconComponentStateKt$rememberUpdatedIconComponentState$3$1(..), new IconComponentStateKt$rememberUpdatedIconComponentState$4$1(..), new IconComponentStateKt$rememberUpdatedIconComponentState$5$1(..), p2, p1);
        p2.q(0);
        return IconComponentStateKt.rememberUpdatedIconComponentState(..);
    }

    private static final IconComponentState rememberUpdatedIconComponentState(IconComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, yo0 p6, int p7) {
        p6.e0(-2063363887);
        nf4.j(0, p6);
        a.a();
        p6.j(m.n);
        p6.e0(1960830633);
        if (if-le(1960830633, 4)) goto L_31;
        p6.f(p0);
        if (if-nez(gp0.f(..))) goto L_35;
      L_31:
        if (if-ne(gp0.f(..), 4)) goto L_37;
      L_35:
      L_37:
      L_38:
        p6.Q();
        if (if-nez(0)) goto L_42;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_52;
      L_42:
        new IconComponentState(wu6.a(..), gp0.j(..), p0, p1, p2, p3, p4, p5);
        p6.o0(new IconComponentState(..));
      L_52:
        p6.q(0);
        new IconComponentState(..).update(wu6.a(..));
        p6.q(0);
        return new IconComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

public final class IconComponentViewKt {
    public static final void IconComponentView(IconComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, yo0 p3, int p4, int p5) {
        p0.getClass();
        p1.getClass();
        p3.g0(1519361895);
        if (if-eqz(1519361895)) goto L_1d;
      L_1d:
        if (if-nez(1519361895)) goto L_2c;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_29;
      L_29:
      L_2a:
      L_2c:
      L_2d:
        if (if-eqz(v3)) goto L_34;
      L_34:
        if (if-nez(v3)) goto L_44;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_41;
      L_41:
      L_43:
      L_44:
        if (if-eqz(16)) goto L_4d;
      L_4a:
      L_4d:
        if (if-nez(p2)) goto L_4a;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5c;
      L_5c:
      L_5e:
      L_5f:
        if (if-ne(128, 146)) goto L_72;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_6c;
      L_6c:
        p3.Y();
      L_72:
        if (if-eqz(p2)) goto L_78;
      L_78:
      L_79:
        IconComponentStateKt.rememberUpdatedIconComponentState(p0, p1, p3, p4);
        IconComponentState.getVisible();
        if (if-nez(IconComponentState.getVisible(..))) goto L_96;
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_250;
        new IconComponentViewKt$IconComponentView$1(p0, p1, p2, p4, p5);
        d = new IconComponentViewKt$IconComponentView$1(..);
        return;
      L_96:
        IconComponentState.getBorder();
        p3.e0(237806200);
        if (if-nez(IconComponentState.getBorder(..))) goto L_a6;
      L_a6:
        BorderStyleKt.rememberBorderStyle(0, p3, 0);
      L_aa:
        p3.q(0);
        IconComponentState.getShadow();
        p3.e0(237808792);
        if (if-nez(IconComponentState.getShadow(..))) goto L_bb;
      L_bb:
        ShadowStyleKt.rememberShadowStyle(0, p3, 0);
      L_bf:
        p3.q(0);
        IconComponentState.getShape();
        p3.e0(237810914);
        p3.f(IconComponentState.getShape(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_da;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e6;
      L_da:
        new IconComponentViewKt$IconComponentView$composeShape$2$1(new IconComponentViewKt$IconComponentView$1(..));
        h.e(new IconComponentViewKt$IconComponentView$composeShape$2$1(..));
        p3.o0(h.e(..));
      L_e6:
        p3.q(0);
        IconComponentState.getBackgroundColorStyles();
        p3.e0(237815391);
        if (if-nez(IconComponentState.getBackgroundColorStyles(..))) goto L_f9;
      L_f9:
        ColorStyleKt.getForCurrentTheme(0, p3, 0);
      L_fd:
        p3.q(0);
        IconComponentState.getTintColor();
        p3.e0(237817215);
        if (if-nez(IconComponentState.getTintColor(..))) goto L_10d;
      L_10d:
        ColorStyleKt.getForCurrentTheme(IconComponentState.getTintColor(..), p3, 0);
      L_111:
        p3.q(0);
        p3.e0(237818634);
        p3.f(ColorStyleKt.getForCurrentTheme(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_126;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_132;
      L_126:
        new IconComponentViewKt$IconComponentView$colorFilter$2$1(ColorStyleKt.getForCurrentTheme(..));
        h.e(new IconComponentViewKt$IconComponentView$colorFilter$2$1(..));
        p3.o0(h.e(..));
      L_132:
        p3.q(0);
        IconComponentState.getSizePlusMargin();
        SizeKt.size$default(p2, IconComponentState.getSizePlusMargin(..), 0, 0, 6, 0);
        IconComponentState.getMargin();
        qa7.P(SizeKt.size$default(..), IconComponentState.getMargin(..));
        x40.d(g26.v, 0);
        np3.F(p3);
        p3.l();
        b.d(p3, qa7.P(..));
        Object.getClass();
        p3.i0();
        if (if-eqz(S)) goto L_171;
        p3.k(d.b);
      L_171:
        p3.r0();
      L_174:
        ha4.z(p3, x40.d(..), d.g);
        ha4.z(p3, gp0.l(..), d.f);
        if (if-nez(S)) goto L_192;
        p3.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_195;
      L_192:
        g.s(np3.F(..), p3, np3.F(..), d.j);
      L_195:
        ha4.z(p3, b.d(..), d.d);
        IconComponentState.getUrl();
        IconComponentState.getSize();
        SizeKt.size$default(xu3.d, IconComponentState.getSize(..), 0, 0, 6, 0);
        p3.e0(-181261845);
        p3.f(h.e(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_1bd;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1c5;
      L_1bd:
        new IconComponentViewKt$IconComponentView$2$1$1(h.e(..));
        p3.o0(new IconComponentViewKt$IconComponentView$2$1$1(..));
      L_1c5:
        p3.q(0);
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), ShadowStyleKt.rememberShadowStyle(..), new IconComponentViewKt$IconComponentView$2$1$1(..));
        p3.e0(-181259345);
        p3.f(h.e(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_1e1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1e9;
      L_1e1:
        new IconComponentViewKt$IconComponentView$2$2$1(h.e(..));
        p3.o0(new IconComponentViewKt$IconComponentView$2$2$1(..));
      L_1e9:
        p3.q(0);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), ColorStyleKt.getForCurrentTheme(..), new IconComponentViewKt$IconComponentView$2$2$1(..));
        IconComponentViewKt.IconComponentView$lambda$3(h.e(..));
        nx3.w(ModifierExtensionsKt.applyIfNotNull(..), IconComponentViewKt.IconComponentView$lambda$3(..));
        p3.e0(-181255701);
        p3.f(h.e(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_20d;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_215;
      L_20d:
        new IconComponentViewKt$IconComponentView$2$3$1(h.e(..));
        p3.o0(new IconComponentViewKt$IconComponentView$2$3$1(..));
      L_215:
        p3.q(0);
        ModifierExtensionsKt.applyIfNotNull(nx3.w(..), BorderStyleKt.rememberBorderStyle(..), new IconComponentViewKt$IconComponentView$2$3$1(..));
        IconComponentState.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), IconComponentState.getPadding(..));
        IconComponentViewKt.IconComponentView$lambda$5(h.e(..));
        RemoteImageKt.RemoteImage(IconComponentState.getUrl(..), qa7.P(..), 0, 0, 0, 0, 0, IconComponentViewKt.IconComponentView$lambda$5(..), p3, 0, 124);
        p3.q(1);
      L_23b:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_250;
        new IconComponentViewKt$IconComponentView$3(p0, p1, p2, p4, p5);
        d = new IconComponentViewKt$IconComponentView$3(..);
      L_250:
        return;
    }

    private static final ek5 IconComponentView$lambda$3(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final yk0 IconComponentView$lambda$5(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void IconComponentView_Margin_Preview(yo0 p0, int p1) {
        p0.g0(-178260139);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        PreviewHelpersKt.previewImageLoader(0, p0, 0, 1);
        ComposableSingletons$IconComponentViewKt.getLambda-2$revenuecatui_defaultsRelease();
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), ComposableSingletons$IconComponentViewKt.getLambda-2$revenuecatui_defaultsRelease(..), p0, 48);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new IconComponentViewKt$IconComponentView_Margin_Preview$1(p1);
        d = new IconComponentViewKt$IconComponentView_Margin_Preview$1(..);
      L_33:
        return;
    }

    private static final void IconComponentView_Preview(yo0 p0, int p1) {
        p0.g0(1522961854);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        PreviewHelpersKt.previewImageLoader(0, p0, 0, 1);
        ComposableSingletons$IconComponentViewKt.getLambda-1$revenuecatui_defaultsRelease();
        ImagePreviewsKt.ProvidePreviewImageLoader(PreviewHelpersKt.previewImageLoader(..), ComposableSingletons$IconComponentViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p0, 48);
      L_26:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_33;
        new IconComponentViewKt$IconComponentView_Preview$1(p1);
        d = new IconComponentViewKt$IconComponentView_Preview$1(..);
      L_33:
        return;
    }

    public static final ek5 access$IconComponentView$lambda$3(zt5 p0) {
        IconComponentViewKt.IconComponentView$lambda$3(p0);
        return IconComponentViewKt.IconComponentView$lambda$3(..);
    }

    public static final void access$IconComponentView_Margin_Preview(yo0 p0, int p1) {
        IconComponentViewKt.IconComponentView_Margin_Preview(p0, p1);
        return;
    }

    public static final void access$IconComponentView_Preview(yo0 p0, int p1) {
        IconComponentViewKt.IconComponentView_Preview(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.ComposableSingletons$IconComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

public final class ComposableSingletons$IconComponentViewKt {
    public static final ComposableSingletons$IconComponentViewKt INSTANCE;
    public static Function2 lambda-1;
    public static Function2 lambda-2;

    static <clinit>() {
        new ComposableSingletons$IconComponentViewKt();
        INSTANCE = new ComposableSingletons$IconComponentViewKt(..);
        new a(0, -994446119, ComposableSingletons$IconComponentViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        new a(0, -1847956518, ComposableSingletons$IconComponentViewKt$lambda-2$1.INSTANCE);
        lambda-2 = new a(..);
        return;
    }

    public ComposableSingletons$IconComponentViewKt() {
        new Object();
        return;
    }

    public final Function2 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$IconComponentViewKt.lambda-1;
    }

    public final Function2 getLambda-2$revenuecatui_defaultsRelease() {
        return ComposableSingletons$IconComponentViewKt.lambda-2;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.ComposableSingletons$IconComponentViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class ComposableSingletons$IconComponentViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$IconComponentViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$IconComponentViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$IconComponentViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$IconComponentViewKt$lambda-1$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$IconComponentViewKt$lambda-1$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(this, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.e, v1, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_47;
        p0.k(d.b);
      L_47:
        p0.r0();
      L_4a:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_68;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6b;
      L_68:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6b:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        PreviewHelpersKt.previewIconComponentStyle(new Size(..), 0, 0, 0, 0, 0, 0, 0, 0, p0, 6, 510);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        IconComponentViewKt.IconComponentView(PreviewHelpersKt.previewIconComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.ComposableSingletons$IconComponentViewKt$lambda-2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class ComposableSingletons$IconComponentViewKt$lambda-2$1 extends Lambda {
    public static final ComposableSingletons$IconComponentViewKt$lambda-2$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$IconComponentViewKt$lambda-2$1();
        INSTANCE = new ComposableSingletons$IconComponentViewKt$lambda-2$1(..);
        return;
    }

    public ComposableSingletons$IconComponentViewKt$lambda-2$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$IconComponentViewKt$lambda-2$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(this, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.e, v1, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_47;
        p0.k(d.b);
      L_47:
        p0.r0();
      L_4a:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_68;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6b;
      L_68:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_6b:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new gd4(100.0f, 100.0f, 100.0f, 100.0f);
        PreviewHelpersKt.previewIconComponentStyle(new Size(..), 0, 0, 0, 0, new gd4(..), 0, 0, 0, p0, 196614, 478);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        IconComponentViewKt.IconComponentView(PreviewHelpersKt.previewIconComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$1 extends Lambda {
    public static final IconComponentState$1 INSTANCE;

    static <clinit>() {
        new IconComponentState$1();
        INSTANCE = new IconComponentState$1(..);
        return;
    }

    public IconComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentState$1.invoke();
        return IconComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$2 extends Lambda {
    public static final IconComponentState$2 INSTANCE;

    static <clinit>() {
        new IconComponentState$2();
        INSTANCE = new IconComponentState$2(..);
        return;
    }

    public IconComponentState$2() {
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        c.c();
        new PaywallStateStore(c.c(..));
        return new PaywallStateStore(..);
    }

    public Object invoke() {
        IconComponentState$2.invoke();
        return IconComponentState$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$backgroundColorStyles$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$backgroundColorStyles$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$backgroundColorStyles$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        IconComponentState.access$getIconBackground(this$0);
        if (if-eqz(IconComponentState.access$getIconBackground(..))) goto L_d;
        IconComponentStyle$Background.getColor();
        return IconComponentStyle$Background.getColor(..);
      L_d:
        return 0;
    }

    public Object invoke() {
        IconComponentState$backgroundColorStyles$2.invoke();
        return IconComponentState$backgroundColorStyles$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$baseUrl$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$baseUrl$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$baseUrl$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentState$baseUrl$2.invoke();
        return IconComponentState$baseUrl$2.invoke(..);
    }

    public final String invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_16;
        PresentedIconPartial.getPartial(..).getBaseUrl();
        if (if-nez(PartialIconComponent.getBaseUrl(..))) goto L_15;
      L_15:
        return PartialIconComponent.getBaseUrl(..);
      L_16:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getBaseUrl();
        return IconComponentStyle.getBaseUrl(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$border$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$border$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$border$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BorderStyles invoke() {
        IconComponentState.access$getIconBackground(this$0);
        if (if-eqz(IconComponentState.access$getIconBackground(..))) goto L_d;
        IconComponentStyle$Background.getBorder();
        return IconComponentStyle$Background.getBorder(..);
      L_d:
        return 0;
    }

    public Object invoke() {
        IconComponentState$border$2.invoke();
        return IconComponentState$border$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$formats$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$formats$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$formats$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final IconComponent$Formats invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_16;
        PresentedIconPartial.getPartial(..).getFormats();
        if (if-nez(PartialIconComponent.getFormats(..))) goto L_15;
      L_15:
        return PartialIconComponent.getFormats(..);
      L_16:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getFormats();
        return IconComponentStyle.getFormats(..);
    }

    public Object invoke() {
        IconComponentState$formats$2.invoke();
        return IconComponentState$formats$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$iconBackground$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$iconBackground$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$iconBackground$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final IconComponentStyle$Background invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedIconPartial.getBackground();
        if (if-nez(PresentedIconPartial.getBackground(..))) goto L_f;
      L_f:
        return PresentedIconPartial.getBackground(..);
      L_10:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getIconBackground();
        return IconComponentStyle.getIconBackground(..);
    }

    public Object invoke() {
        IconComponentState$iconBackground$2.invoke();
        return IconComponentState$iconBackground$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$iconName$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$iconName$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$iconName$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentState$iconName$2.invoke();
        return IconComponentState$iconName$2.invoke(..);
    }

    public final String invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_16;
        PresentedIconPartial.getPartial(..).getIconName();
        if (if-nez(PartialIconComponent.getIconName(..))) goto L_15;
      L_15:
        return PartialIconComponent.getIconName(..);
      L_16:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getIconName();
        return IconComponentStyle.getIconName(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$margin$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$margin$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_1f;
        PresentedIconPartial.getPartial(..).getMargin();
        if (if-eqz(PartialIconComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialIconComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getMargin();
        return IconComponentStyle.getMargin(..);
    }

    public Object invoke() {
        IconComponentState$margin$2.invoke();
        return IconComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$padding$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$padding$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_1f;
        PresentedIconPartial.getPartial(..).getPadding();
        if (if-eqz(PartialIconComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialIconComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getPadding();
        return IconComponentStyle.getPadding(..);
    }

    public Object invoke() {
        IconComponentState$padding$2.invoke();
        return IconComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$presentedPartial$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$presentedPartial$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedIconPartial invoke() {
        IconComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(IconComponentState.access$getWindowSize(..));
        IconComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getOverrides();
        IconComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        IconComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        IconComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        IconComponentState.access$getStateStoreProvider$p(this$0);
        Function0.invoke();
        new IconComponentState$presentedPartial$2$1(Function0.invoke(..));
        new ConditionContext(0, Function0.invoke(..), new IconComponentState$presentedPartial$2$1(..));
        PresentedPartialKt.buildPresentedPartial(IconComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        IconComponentState$presentedPartial$2.invoke();
        return IconComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$presentedPartial$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$presentedPartial$2$1 extends FunctionReferenceImpl {
    public IconComponentState$presentedPartial$2$1(Object p0) {
        new FunctionReference(1, p0, PaywallStateStore.class, "currentValueOrDefault", "currentValueOrDefault(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", 0);
        return;
    }

    public Object invoke(Object p0) {
        IconComponentState$presentedPartial$2$1.invoke(p0);
        return IconComponentState$presentedPartial$2$1.invoke(..);
    }

    public final d invoke(String p0) {
        p0.getClass();
        receiver.currentValueOrDefault(p0);
        return PaywallStateStore.currentValueOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$shadow$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$shadow$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ShadowStyles invoke() {
        IconComponentState.access$getIconBackground(this$0);
        if (if-eqz(IconComponentState.access$getIconBackground(..))) goto L_d;
        IconComponentStyle$Background.getShadow();
        return IconComponentStyle$Background.getShadow(..);
      L_d:
        return 0;
    }

    public Object invoke() {
        IconComponentState$shadow$2.invoke();
        return IconComponentState$shadow$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$shape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$shape$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$shape$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        IconComponentState.access$getIconBackground(this$0);
        if (if-eqz(IconComponentState.access$getIconBackground(..))) goto L_13;
        IconComponentStyle$Background.getShape();
        if (if-eqz(IconComponentStyle$Background.getShape(..))) goto L_13;
        ShapeKt.toShape(IconComponentStyle$Background.getShape(..));
        return ShapeKt.toShape(..);
      L_13:
        return 0;
    }

    public Object invoke() {
        IconComponentState$shape$2.invoke();
        return IconComponentState$shape$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$size$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$size$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_16;
        PresentedIconPartial.getPartial(..).getSize();
        if (if-nez(PartialIconComponent.getSize(..))) goto L_15;
      L_15:
        return PartialIconComponent.getSize(..);
      L_16:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getSize();
        return IconComponentStyle.getSize(..);
    }

    public Object invoke() {
        IconComponentState$size$2.invoke();
        return IconComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$sizePlusMargin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$sizePlusMargin$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$sizePlusMargin$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        this$0.getSize();
        this$0.getMargin();
        IconComponentState.access$getLayoutDirection(this$0);
        SizeKt.addMargin(IconComponentState.getSize(..), IconComponentState.getMargin(..), IconComponentState.access$getLayoutDirection(..));
        return SizeKt.addMargin(..);
    }

    public Object invoke() {
        IconComponentState$sizePlusMargin$2.invoke();
        return IconComponentState$sizePlusMargin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$tintColor$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$tintColor$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$tintColor$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedIconPartial.getColorStyles();
        if (if-nez(PresentedIconPartial.getColorStyles(..))) goto L_f;
      L_f:
        return PresentedIconPartial.getColorStyles(..);
      L_10:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getColor();
        return IconComponentStyle.getColor(..);
    }

    public Object invoke() {
        IconComponentState$tintColor$2.invoke();
        return IconComponentState$tintColor$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$url$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$url$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$url$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentState$url$2.invoke();
        return IconComponentState$url$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        IconComponentState.access$getBaseUrl(this$0);
        new StringBuilder(..).append(IconComponentState.access$getBaseUrl(..));
        new StringBuilder(..).append(47);
        IconComponentState.access$getFormats(this$0);
        IconComponent$Formats.getWebp();
        new StringBuilder(..).append(IconComponent$Formats.getWebp(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentState$visible$2 extends Lambda {
    final IconComponentState this$0;

    public IconComponentState$visible$2(IconComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        IconComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(IconComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedIconPartial.getPartial();
        if (if-eqz(PresentedIconPartial.getPartial(..))) goto L_19;
        PresentedIconPartial.getPartial(..).getVisible();
        if (if-eqz(PartialIconComponent.getVisible(..))) goto L_19;
        PartialIconComponent.getVisible(..).booleanValue();
      L_19:
        IconComponentState.access$getStyle$p(this$0);
        IconComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(IconComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        IconComponentState$visible$2.invoke();
        return IconComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt$rememberUpdatedIconComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentStateKt$rememberUpdatedIconComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public IconComponentStateKt$rememberUpdatedIconComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        IconComponentStateKt$rememberUpdatedIconComponentState$1$1.invoke();
        return IconComponentStateKt$rememberUpdatedIconComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt$rememberUpdatedIconComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentStateKt$rememberUpdatedIconComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public IconComponentStateKt$rememberUpdatedIconComponentState$2$1(PaywallState$Loaded$Components p0) {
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
        IconComponentStateKt$rememberUpdatedIconComponentState$2$1.invoke();
        return IconComponentStateKt$rememberUpdatedIconComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt$rememberUpdatedIconComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentStateKt$rememberUpdatedIconComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public IconComponentStateKt$rememberUpdatedIconComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        IconComponentStateKt$rememberUpdatedIconComponentState$3$1.invoke();
        return IconComponentStateKt$rememberUpdatedIconComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt$rememberUpdatedIconComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentStateKt$rememberUpdatedIconComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public IconComponentStateKt$rememberUpdatedIconComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentStateKt$rememberUpdatedIconComponentState$4$1.invoke();
        return IconComponentStateKt$rememberUpdatedIconComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentStateKt$rememberUpdatedIconComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentStateKt$rememberUpdatedIconComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public IconComponentStateKt$rememberUpdatedIconComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        $paywallState.getStateStore();
        return PaywallState$Loaded$Components.getStateStore(..);
    }

    public Object invoke() {
        IconComponentStateKt$rememberUpdatedIconComponentState$5$1.invoke();
        return IconComponentStateKt$rememberUpdatedIconComponentState$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final IconComponentStyle $style;

    public IconComponentViewKt$IconComponentView$1(IconComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        IconComponentViewKt$IconComponentView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        IconComponentViewKt.IconComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$2$1$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public IconComponentViewKt$IconComponentView$2$1$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        IconComponentViewKt.access$IconComponentView$lambda$3($composeShape$delegate);
        ShadowKt.shadow(p0, p1, IconComponentViewKt.access$IconComponentView$lambda$3(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        IconComponentViewKt$IconComponentView$2$1$1.invoke(p0, p1);
        return IconComponentViewKt$IconComponentView$2$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$2$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$2$2$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public IconComponentViewKt$IconComponentView$2$2$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ColorStyle p1) {
        p0.getClass();
        p1.getClass();
        IconComponentViewKt.access$IconComponentView$lambda$3($composeShape$delegate);
        BackgroundKt.background(p0, p1, IconComponentViewKt.access$IconComponentView$lambda$3(..));
        return BackgroundKt.background(..);
    }

    public Object invoke(Object p0, Object p1) {
        IconComponentViewKt$IconComponentView$2$2$1.invoke(p0, p1);
        return IconComponentViewKt$IconComponentView$2$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$2$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$2$3$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public IconComponentViewKt$IconComponentView$2$3$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        IconComponentViewKt.access$IconComponentView$lambda$3($composeShape$delegate);
        BorderKt.border(p0, p1, IconComponentViewKt.access$IconComponentView$lambda$3(..));
        return BorderKt.border(..);
    }

    public Object invoke(Object p0, Object p1) {
        IconComponentViewKt$IconComponentView$2$3$1.invoke(p0, p1);
        return IconComponentViewKt$IconComponentView$2$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final IconComponentStyle $style;

    public IconComponentViewKt$IconComponentView$3(IconComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        IconComponentViewKt$IconComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        IconComponentViewKt.IconComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$colorFilter$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$colorFilter$2$1 extends Lambda {
    final ColorStyle $tintColor;

    public IconComponentViewKt$IconComponentView$colorFilter$2$1(ColorStyle p0) {
        $tintColor = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IconComponentViewKt$IconComponentView$colorFilter$2$1.invoke();
        return IconComponentViewKt$IconComponentView$colorFilter$2$1.invoke(..);
    }

    public final yk0 invoke() {
        if (if-eqz(v0)) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_2e;
        0.unbox-impl();
        dd0.i0(ColorStyle$Solid.unbox-impl(..), 0);
        v27.X(5);
        new BlendModeColorFilter(dd0.i0(..), v27.X(..));
        new Object();
        a = new BlendModeColorFilter(..);
        b = ColorStyle$Solid.unbox-impl(..);
        c = 5;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_2e:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView$composeShape$2$1 extends Lambda {
    final IconComponentState $iconState;

    public IconComponentViewKt$IconComponentView$composeShape$2$1(IconComponentState p0) {
        $iconState = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $iconState.getShape();
        if (if-nez(IconComponentState.getShape(..))) goto L_a;
      L_a:
        return np3.O;
    }

    public Object invoke() {
        IconComponentViewKt$IconComponentView$composeShape$2$1.invoke();
        return IconComponentViewKt$IconComponentView$composeShape$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView_Margin_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView_Margin_Preview$1 extends Lambda {
    final int $$changed;

    public IconComponentViewKt$IconComponentView_Margin_Preview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        IconComponentViewKt$IconComponentView_Margin_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        IconComponentViewKt.access$IconComponentView_Margin_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent.IconComponentViewKt$IconComponentView_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.iconcomponent;

final class IconComponentViewKt$IconComponentView_Preview$1 extends Lambda {
    final int $$changed;

    public IconComponentViewKt$IconComponentView_Preview$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        IconComponentViewKt$IconComponentView_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        IconComponentViewKt.access$IconComponentView_Preview(p0, ec4.S(..));
        return;
    }

}

