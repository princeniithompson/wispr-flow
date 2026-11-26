// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.image (57 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

public final class ImageComponentState {
    public static final int $stable;
    private final zt5 aspectRatio$delegate;
    private final zt5 border$delegate;
    private final zt5 contentScale$delegate;
    private final Function0 customVariablesProvider;
    private final uy3 darkMode$delegate;
    private final uy3 density$delegate;
    private final zt5 imageAspectRatio$delegate;
    private final zt5 imageUrls$delegate;
    private final uy3 layoutDirection$delegate;
    private final Function0 localeProvider;
    private final zt5 margin$delegate;
    private final zt5 marginAdjustedAspectRatio$delegate;
    private final zt5 overlay$delegate;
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
    private final ImageComponentStyle style;
    private final zt5 themeImageUrls$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public ImageComponentState(xu6 p0, c81 p1, boolean p2, LayoutDirection p3, ImageComponentStyle p4, Function0 p5, Function0 p6, Function0 p7, Function0 p8, Function0 p9, Function0 p10) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        style = p4;
        localeProvider = p5;
        selectedPackageInfoProvider = p6;
        selectedTabIndexProvider = p7;
        selectedOfferEligibilityProvider = p8;
        customVariablesProvider = p9;
        stateStoreProvider = p10;
        h.g(p0);
        windowSize$delegate = h.g(..);
        h.g(p1);
        density$delegate = h.g(..);
        Boolean.valueOf(p2);
        h.g(Boolean.valueOf(..));
        darkMode$delegate = h.g(..);
        h.g(p3);
        layoutDirection$delegate = h.g(..);
        new PackageAwareDelegate(p4, p6, p7, p8);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new ImageComponentState$presentedPartial$2(new Object(..));
        h.e(new ImageComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new ImageComponentState$themeImageUrls$2(new Object(..));
        h.e(new ImageComponentState$themeImageUrls$2(..));
        themeImageUrls$delegate = h.e(..);
        new ImageComponentState$visible$2(new Object(..));
        h.e(new ImageComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new ImageComponentState$imageUrls$2(new Object(..));
        h.e(new ImageComponentState$imageUrls$2(..));
        imageUrls$delegate = h.e(..);
        new ImageComponentState$imageAspectRatio$2(new Object(..));
        h.e(new ImageComponentState$imageAspectRatio$2(..));
        imageAspectRatio$delegate = h.e(..);
        new ImageComponentState$size$2(new Object(..));
        h.e(new ImageComponentState$size$2(..));
        size$delegate = h.e(..);
        new ImageComponentState$aspectRatio$2(new Object(..));
        h.e(new ImageComponentState$aspectRatio$2(..));
        aspectRatio$delegate = h.e(..);
        new ImageComponentState$padding$2(new Object(..));
        h.e(new ImageComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new ImageComponentState$margin$2(new Object(..));
        h.e(new ImageComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new ImageComponentState$sizePlusMargin$2(new Object(..));
        h.e(new ImageComponentState$sizePlusMargin$2(..));
        sizePlusMargin$delegate = h.e(..);
        new ImageComponentState$marginAdjustedAspectRatio$2(new Object(..));
        h.e(new ImageComponentState$marginAdjustedAspectRatio$2(..));
        marginAdjustedAspectRatio$delegate = h.e(..);
        new ImageComponentState$shape$2(new Object(..));
        h.e(new ImageComponentState$shape$2(..));
        shape$delegate = h.e(..);
        new ImageComponentState$border$2(new Object(..));
        h.e(new ImageComponentState$border$2(..));
        border$delegate = h.e(..);
        new ImageComponentState$shadow$2(new Object(..));
        h.e(new ImageComponentState$shadow$2(..));
        shadow$delegate = h.e(..);
        new ImageComponentState$overlay$2(new Object(..));
        h.e(new ImageComponentState$overlay$2(..));
        overlay$delegate = h.e(..);
        new ImageComponentState$contentScale$2(new Object(..));
        h.e(new ImageComponentState$contentScale$2(..));
        contentScale$delegate = h.e(..);
        return;
    }

    public ImageComponentState(xu6 p0, c81 p1, boolean p2, LayoutDirection p3, ImageComponentStyle p4, Function0 p5, Function0 p6, Function0 p7, Function0 p8, Function0 p9, Function0 p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(p11)) goto L_26;
      L_13:
      L_26:
      L_29:
        new ImageComponentState(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static final Size access$adjustForImage(ImageComponentState p0, Size p1, ImageUrls p2, c81 p3) {
        p0.adjustForImage(p1, p2, p3);
        return ImageComponentState.adjustForImage(..);
    }

    public static final Function0 access$getCustomVariablesProvider$p(ImageComponentState p0) {
        return customVariablesProvider;
    }

    public static final boolean access$getDarkMode(ImageComponentState p0) {
        p0.getDarkMode();
        return ImageComponentState.getDarkMode(..);
    }

    public static final c81 access$getDensity(ImageComponentState p0) {
        p0.getDensity();
        return ImageComponentState.getDensity(..);
    }

    public static final float access$getImageAspectRatio(ImageComponentState p0) {
        p0.getImageAspectRatio();
        return ImageComponentState.getImageAspectRatio(..);
    }

    public static final LayoutDirection access$getLayoutDirection(ImageComponentState p0) {
        p0.getLayoutDirection();
        return ImageComponentState.getLayoutDirection(..);
    }

    public static final Function0 access$getLocaleProvider$p(ImageComponentState p0) {
        return localeProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(ImageComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedImagePartial access$getPresentedPartial(ImageComponentState p0) {
        p0.getPresentedPartial();
        return ImageComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(ImageComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getStateStoreProvider$p(ImageComponentState p0) {
        return stateStoreProvider;
    }

    public static final ImageComponentStyle access$getStyle$p(ImageComponentState p0) {
        return style;
    }

    public static final ThemeImageUrls access$getThemeImageUrls(ImageComponentState p0) {
        p0.getThemeImageUrls();
        return ImageComponentState.getThemeImageUrls(..);
    }

    public static final xu6 access$getWindowSize(ImageComponentState p0) {
        p0.getWindowSize();
        return ImageComponentState.getWindowSize(..);
    }

    private final SizeConstraint adjustDimension-yOCu0fQ(SizeConstraint p0, SizeConstraint p1, int p2, int p3, c81 p4) {
        if (if-eqz(this)) goto L_46;
        if (if-eqz(this)) goto L_18;
        p4.b0(p2);
        ba4.g(c81.b0(..), p0);
        new SizeConstraint$Fixed(ba4.g(..), 0);
        return new SizeConstraint$Fixed(..);
      L_18:
        if (if-eqz(ba4.g(..))) goto L_1d;
        return new SizeConstraint$Fixed(..);
      L_1d:
        if (if-eqz(ba4.g(..))) goto L_42;
        p4.b0(p3);
        p1.getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        p4.c0(ba4.s(..));
        ba4.g(c81.c0(..), ba4.s(..));
        new SizeConstraint$Fixed(ba4.g(..), 0);
        return new SizeConstraint$Fixed(..);
      L_42:
        ra0.d();
        return 0;
      L_46:
        if (if-eqz(ba4.g(..))) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(1)) goto L_51;
        return new SizeConstraint$Fixed(..);
      L_51:
        ra0.d();
        return 0;
    }

    private final Size adjustForImage(Size p0, ImageUrls p1, c81 p2) {
        p0.getWidth();
        p0.getHeight();
        p1.getWidth-pVg5ArA();
        p1.getHeight-pVg5ArA();
        ImageComponentState.adjustDimension-yOCu0fQ(Size.getWidth(..), Size.getHeight(..), ImageUrls.getWidth-pVg5ArA(..), ImageUrls.getHeight-pVg5ArA(..), p2);
        p0.getHeight();
        p0.getWidth();
        p1.getHeight-pVg5ArA();
        p1.getWidth-pVg5ArA();
        ImageComponentState.adjustDimension-yOCu0fQ(Size.getHeight(..), Size.getWidth(..), ImageUrls.getHeight-pVg5ArA(..), ImageUrls.getWidth-pVg5ArA(..), p2);
        new Size(ImageComponentState.adjustDimension-yOCu0fQ(..), ImageComponentState.adjustDimension-yOCu0fQ(..));
        return new Size(..);
    }

    private final boolean getDarkMode() {
        darkMode$delegate.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    private final c81 getDensity() {
        density$delegate.getValue();
        return zt5.getValue(..);
    }

    private final float getImageAspectRatio() {
        imageAspectRatio$delegate.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    private final LayoutDirection getLayoutDirection() {
        layoutDirection$delegate.getValue();
        return zt5.getValue(..);
    }

    private final PresentedImagePartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final ThemeImageUrls getThemeImageUrls() {
        themeImageUrls$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setDarkMode(boolean p0) {
        Boolean.valueOf(p0);
        darkMode$delegate.setValue(Boolean.valueOf(..));
        return;
    }

    private final void setDensity(c81 p0) {
        density$delegate.setValue(p0);
        return;
    }

    private final void setLayoutDirection(LayoutDirection p0) {
        layoutDirection$delegate.setValue(p0);
        return;
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(ImageComponentState p0, xu6 p1, c81 p2, Boolean p3, LayoutDirection p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p5)) goto L_15;
      L_15:
        p0.update(0, 0, 0, 0);
        return;
    }

    public final AspectRatio getAspectRatio() {
        aspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BorderStyles getBorder() {
        border$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ku0 getContentScale() {
        contentScale$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ImageUrls getImageUrls() {
        imageUrls$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final AspectRatio getMarginAdjustedAspectRatio() {
        marginAdjustedAspectRatio$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ColorStyles getOverlay() {
        overlay$delegate.getValue();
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

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0, c81 p1, Boolean p2, LayoutDirection p3) {
        if (if-eqz(p0)) goto L_5;
        ImageComponentState.setWindowSize(p0);
      L_5:
        if (if-eqz(p1)) goto L_a;
        ImageComponentState.setDensity(p1);
      L_a:
        if (if-eqz(p2)) goto L_13;
        p2.booleanValue();
        ImageComponentState.setDarkMode(Boolean.booleanValue(..));
      L_13:
        if (if-eqz(p3)) goto L_18;
        ImageComponentState.setLayoutDirection(p3);
      L_18:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

public final class ImageComponentStateKt {
    public static final ImageComponentState rememberUpdatedImageComponentState(ImageComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-2056019880);
        p2.e0(1344448282);
        if (if-le(1344448282, 32)) goto L_25;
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
        new ImageComponentStateKt$rememberUpdatedImageComponentState$1$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(1344450183);
        if (if-le(1344448282, 32)) goto L_51;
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
        new ImageComponentStateKt$rememberUpdatedImageComponentState$2$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(1344452388);
        if (if-le(1344448282, 32)) goto L_7c;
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
        new ImageComponentStateKt$rememberUpdatedImageComponentState$3$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(1344454764);
        if (if-le(1344448282, 32)) goto L_a6;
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
        new ImageComponentStateKt$rememberUpdatedImageComponentState$4$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(1344457097);
        if (if-le(1344448282, 32)) goto L_d0;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_d4;
      L_d0:
        if (if-ne(gp0.f(..), 32)) goto L_d6;
      L_d4:
      L_d6:
      L_d7:
        p2.Q();
        if (if-nez(0)) goto L_df;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e7;
      L_df:
        new ImageComponentStateKt$rememberUpdatedImageComponentState$5$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$5$1(..));
      L_e7:
        p2.q(0);
        p2.e0(1344459166);
        if (if-le(1344448282, 32)) goto L_fb;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_101;
      L_fb:
        if (if-ne(gp0.f(..), 32)) goto L_100;
      L_100:
      L_101:
        p2.Q();
        if (if-nez(0)) goto L_109;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_111;
      L_109:
        new ImageComponentStateKt$rememberUpdatedImageComponentState$6$1(p1);
        p2.o0(new ImageComponentStateKt$rememberUpdatedImageComponentState$6$1(..));
      L_111:
        p2.q(0);
        ImageComponentStateKt.rememberUpdatedImageComponentState(p0, new ImageComponentStateKt$rememberUpdatedImageComponentState$1$1(..), new ImageComponentStateKt$rememberUpdatedImageComponentState$2$1(..), new ImageComponentStateKt$rememberUpdatedImageComponentState$3$1(..), new ImageComponentStateKt$rememberUpdatedImageComponentState$4$1(..), new ImageComponentStateKt$rememberUpdatedImageComponentState$5$1(..), new ImageComponentStateKt$rememberUpdatedImageComponentState$6$1(..), p2, p1);
        p2.q(0);
        return ImageComponentStateKt.rememberUpdatedImageComponentState(..);
    }

    private static final ImageComponentState rememberUpdatedImageComponentState(ImageComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, yo0 p7, int p8) {
        p7.e0(-1531990806);
        nf4.j(0, p7);
        a.a();
        p7.j(m.h);
        ls2.z(p7);
        p7.j(m.n);
        p7.e0(1344484806);
        if (if-le(1344484806, 4)) goto L_3e;
        p7.f(p0);
        if (if-nez(gp0.f(..))) goto L_42;
      L_3e:
        if (if-ne(gp0.f(..), 4)) goto L_44;
      L_42:
      L_44:
      L_45:
        p7.Q();
        if (if-nez(0)) goto L_4f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_64;
      L_4f:
        new ImageComponentState(wu6.a(..), gp0.j(..), ls2.z(..), gp0.j(..), p0, p1, p2, p3, p4, p5, p6);
        p7.o0(new ImageComponentState(..));
      L_64:
        p7.q(0);
        Boolean.valueOf(ls2.z(..));
        new ImageComponentState(..).update(wu6.a(..), gp0.j(..), Boolean.valueOf(..), gp0.j(..));
        p7.q(0);
        return new ImageComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

public final class ImageComponentViewKt {
    public static final void ImageComponentView(ImageComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, yo0 p3, int p4, int p5) {
        p0.getClass();
        p1.getClass();
        p3.g0(-818730302);
        if (if-eqz(-818730302)) goto L_1d;
      L_1d:
        if (if-nez(-818730302)) goto L_2c;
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
        ImageComponentStateKt.rememberUpdatedImageComponentState(p0, p1, p3, p4);
        ImageComponentState.getVisible();
        if (if-eqz(ImageComponentState.getVisible(..))) goto L_1fc;
        ImageComponentState.getOverlay();
        p3.e0(-747768360);
        if (if-nez(ImageComponentState.getOverlay(..))) goto L_95;
      L_95:
        ColorStyleKt.getForCurrentTheme(0, p3, 0);
      L_99:
        p3.q(0);
        ImageComponentState.getBorder();
        p3.e0(-747766383);
        if (if-nez(ImageComponentState.getBorder(..))) goto L_aa;
      L_aa:
        BorderStyleKt.rememberBorderStyle(0, p3, 0);
      L_ae:
        p3.q(0);
        ImageComponentState.getShadow();
        p3.e0(-747763631);
        if (if-nez(ImageComponentState.getShadow(..))) goto L_be;
      L_be:
        ShadowStyleKt.rememberShadowStyle(ImageComponentState.getShadow(..), p3, 0);
      L_c2:
        p3.q(0);
        ImageComponentState.getShape();
        p3.e0(-747761379);
        p3.f(ImageComponentState.getShape(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_dd;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e9;
      L_dd:
        new ImageComponentViewKt$ImageComponentView$composeShape$2$1(ImageComponentStateKt.rememberUpdatedImageComponentState(..));
        h.e(new ImageComponentViewKt$ImageComponentView$composeShape$2$1(..));
        p3.o0(h.e(..));
      L_e9:
        p3.q(0);
        ImageComponentState.getSizePlusMargin();
        SizeKt.size$default(p2, ImageComponentState.getSizePlusMargin(..), 0, 0, 6, 0);
        ImageComponentState.getMarginAdjustedAspectRatio();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), ImageComponentState.getMarginAdjustedAspectRatio(..), ImageComponentViewKt$ImageComponentView$1.INSTANCE);
        ImageComponentState.getMargin();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), ImageComponentState.getMargin(..));
        p3.e0(-747743675);
        p3.f(h.e(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_124;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_12c;
      L_124:
        new ImageComponentViewKt$ImageComponentView$2$1(h.e(..));
        p3.o0(new ImageComponentViewKt$ImageComponentView$2$1(..));
      L_12c:
        p3.q(0);
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), ShadowStyleKt.rememberShadowStyle(..), new ImageComponentViewKt$ImageComponentView$2$1(..));
        ImageComponentViewKt.ImageComponentView$lambda$3(h.e(..));
        nx3.w(ModifierExtensionsKt.applyIfNotNull(..), ImageComponentViewKt.ImageComponentView$lambda$3(..));
        p3.e0(-747740137);
        p3.f(h.e(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_14f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_157;
      L_14f:
        new ImageComponentViewKt$ImageComponentView$3$1(h.e(..));
        p3.o0(new ImageComponentViewKt$ImageComponentView$3$1(..));
      L_157:
        p3.q(0);
        ModifierExtensionsKt.applyIfNotNull(nx3.w(..), BorderStyleKt.rememberBorderStyle(..), new ImageComponentViewKt$ImageComponentView$3$1(..));
        x40.d(g26.v, 0);
        np3.F(p3);
        p3.l();
        b.d(p3, ModifierExtensionsKt.applyIfNotNull(..));
        Object.getClass();
        p3.i0();
        if (if-eqz(S)) goto L_184;
        p3.k(d.b);
      L_184:
        p3.r0();
      L_187:
        ha4.z(p3, x40.d(..), d.g);
        ha4.z(p3, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1a5;
        p3.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1a8;
      L_1a5:
        g.s(np3.F(..), p3, np3.F(..), d.j);
      L_1a8:
        ha4.z(p3, b.d(..), d.d);
        ImageComponentState.getImageUrls();
        ImageComponentState.getImageUrls(..).getWebp();
        ImageUrls.getWebp(..).toString();
        URL.toString(..).getClass();
        ImageComponentState.getSize();
        SizeKt.size$default(xu3.d, ImageComponentState.getSize(..), 0, 0, 6, 0);
        ImageComponentState.getAspectRatio();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), ImageComponentState.getAspectRatio(..), ImageComponentViewKt$ImageComponentView$4$1.INSTANCE);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), ColorStyleKt.getForCurrentTheme(..), ImageComponentViewKt$ImageComponentView$4$2.INSTANCE);
        ImageComponentState.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), ImageComponentState.getPadding(..));
        ImageComponentState.getImageUrls();
        ImageComponentState.getImageUrls(..).getWebpLowRes();
        ImageUrls.getWebpLowRes(..).toString();
        ImageComponentState.getContentScale();
        RemoteImageKt.RemoteImage(URL.toString(..), qa7.P(..), URL.toString(..), ImageComponentState.getContentScale(..), 0, 0, 0, 0, p3, 0, 240);
        p3.q(1);
      L_1fc:
      L_1fe:
      L_200:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_20f;
        new ImageComponentViewKt$ImageComponentView$5(p0, p1, 0, p4, p5);
        d = new ImageComponentViewKt$ImageComponentView$5(..);
      L_20f:
        return;
    }

    private static final ek5 ImageComponentView$lambda$3(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview(yo0 p0, int p1) {
        p0.g0(-1105161640);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(100, 100);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(-1367814797, new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview(yo0 p0, int p1) {
        p0.g0(1217970940);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(100, 100);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(955317783, new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Preview(PreviewParameters p0, yo0 p1, int p2) {
        p1.g0(-1427202611);
        if (if-nez(-1427202611)) goto L_18;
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
        p0.getImageWidth-pVg5ArA();
        p0.getImageHeight-pVg5ArA();
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(PreviewParameters.getImageWidth-pVg5ArA(..), PreviewParameters.getImageHeight-pVg5ArA(..));
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p1, 0);
        new ImageComponentViewKt$ImageComponentView_Preview$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0);
        i13.E(-463386670, new ImageComponentViewKt$ImageComponentView_Preview$1(..), p1);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p1, 48);
      L_4a:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_57;
        new ImageComponentViewKt$ImageComponentView_Preview$2(p0, p2);
        d = new ImageComponentViewKt$ImageComponentView_Preview$2(..);
      L_57:
        return;
    }

    private static final void ImageComponentView_Preview_FixedFixedFitMargin(yo0 p0, int p1) {
        p0.g0(1911339503);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(96, 96);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(-1199303222, new ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Preview_LinearGradient(yo0 p0, int p1) {
        p0.g0(246381111);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(400, 400);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(1985929596, new ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Preview_Margin_Padding(yo0 p0, int p1) {
        p0.g0(-370346004);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(400, 400);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(1369202481, new ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Preview_MaskShape(MaskShape p0, yo0 p1, int p2) {
        p1.g0(916782022);
        if (if-nez(916782022)) goto L_18;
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
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(400, 200);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p1, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0);
        i13.E(-569034613, new ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1(..), p1);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p1, 48);
      L_46:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_53;
        new ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2(p0, p2);
        d = new ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2(..);
      L_53:
        return;
    }

    private static final void ImageComponentView_Preview_RadialGradient(yo0 p0, int p1) {
        p0.g0(1728211453);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(400, 400);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(-827207358, new ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2(..);
      L_3e:
        return;
    }

    private static final void ImageComponentView_Preview_SmallerContainer(yo0 p0, int p1) {
        p0.g0(-1125682689);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        ImageComponentViewKt.previewThemeImageUrls-feOb9K0(400, 400);
        ImageComponentViewKt.previewImageLoader(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..), p0, 0);
        new ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1(ImageComponentViewKt.previewThemeImageUrls-feOb9K0(..));
        i13.E(-161866748, new ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1(..), p0);
        ImagePreviewsKt.ProvidePreviewImageLoader(ImageComponentViewKt.previewImageLoader(..), i13.E(..), p0, 48);
      L_31:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_3e;
        new ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2(p1);
        d = new ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2(..);
      L_3e:
        return;
    }

    public static final ek5 access$ImageComponentView$lambda$3(zt5 p0) {
        ImageComponentViewKt.ImageComponentView$lambda$3(p0);
        return ImageComponentViewKt.ImageComponentView$lambda$3(..);
    }

    public static final void access$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Preview(PreviewParameters p0, yo0 p1, int p2) {
        ImageComponentViewKt.ImageComponentView_Preview(p0, p1, p2);
        return;
    }

    public static final void access$ImageComponentView_Preview_FixedFixedFitMargin(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Preview_FixedFixedFitMargin(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Preview_LinearGradient(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Preview_LinearGradient(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Preview_Margin_Padding(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Preview_Margin_Padding(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Preview_MaskShape(MaskShape p0, yo0 p1, int p2) {
        ImageComponentViewKt.ImageComponentView_Preview_MaskShape(p0, p1, p2);
        return;
    }

    public static final void access$ImageComponentView_Preview_RadialGradient(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Preview_RadialGradient(p0, p1);
        return;
    }

    public static final void access$ImageComponentView_Preview_SmallerContainer(yo0 p0, int p1) {
        ImageComponentViewKt.ImageComponentView_Preview_SmallerContainer(p0, p1);
        return;
    }

    public static final ImageComponentStyle access$previewImageComponentStyle(ThemeImageUrls p0, Size p1, FitMode p2, MaskShape p3, boolean p4, ColorStyles p5, cd4 p6, cd4 p7, BorderStyles p8, ShadowStyles p9, yo0 p10, int p11, int p12) {
        ImageComponentViewKt.previewImageComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return ImageComponentViewKt.previewImageComponentStyle(..);
    }

    public static final int access$toRgbColor(String p0) {
        ImageComponentViewKt.toRgbColor(p0);
        return ImageComponentViewKt.toRgbColor(..);
    }

    private static final ImageComponentStyle previewImageComponentStyle(ThemeImageUrls p0, Size p1, FitMode p2, MaskShape p3, boolean p4, ColorStyles p5, cd4 p6, cd4 p7, BorderStyles p8, ShadowStyles p9, yo0 p10, int p11, int p12) {
        p10.e0(-1478132064);
        if (if-eqz(-1478132064)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1c;
      L_1c:
      L_1e:
        if (if-eqz(1)) goto L_2a;
        new gd4(0, 0, 0, 0);
      L_2a:
      L_2c:
        if (if-eqz(new gd4(..))) goto L_37;
        new gd4(0, 0, 0, 0);
      L_37:
      L_39:
        if (if-eqz(new gd4(..))) goto L_56;
        ColorStyle$Solid.constructor-impl(wk0.k, v10);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v10);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
      L_56:
      L_58:
        if (if-eqz(p12)) goto L_84;
        ColorStyle$Solid.constructor-impl(wk0.b, v14);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v14);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
      L_84:
      L_86:
        LocaleId.constructor-impl("en_US");
        LocaleId.box-impl(LocaleId.constructor-impl(..));
        new Pair(LocaleId.box-impl(..), p0);
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), p0);
        ShapeKt.toShape(p3);
        FitModeKt.toContentScale(p2);
        new ImageComponentStyle(NonEmptyMapKt.nonEmptyMapOf(..), p4, p1, p6, p7, ShapeKt.toShape(..), p8, 0, p5, FitModeKt.toContentScale(..), 0, 0, 0, 0, EmptyList.d);
        p10.q(0);
        return new ImageComponentStyle(..);
    }

    private static final pk2 previewImageLoader(ImageUrls p0, int p1, yo0 p2, int p3, int p4) {
        p2.e0(-536172673);
        if (if-eqz(-536172673)) goto L_13;
      L_13:
      L_15:
        p2.j(g.b);
        new a(gp0.j(..));
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        p2.e0(-2000729967);
        p2.h(gp0.j(..));
        if (if-le(v11, 32)) goto L_55;
        p2.d(p1);
        if (if-nez(gp0.d(..))) goto L_59;
      L_55:
        if (if-ne(gp0.d(..), 32)) goto L_5b;
      L_59:
      L_5b:
      L_5c:
        if (if-le(0, 4)) goto L_6a;
        p2.f(p0);
        if (if-nez(gp0.f(..))) goto L_70;
      L_6a:
        if (if-ne(gp0.f(..), 4)) goto L_6f;
      L_6f:
      L_70:
        p2.Q();
        if (if-nez(gp0.h(..))) goto L_7b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_83;
      L_7b:
        new ImageComponentViewKt$previewImageLoader$1$1$1(gp0.j(..), p1, p0);
        p2.o0(new ImageComponentViewKt$previewImageLoader$1$1$1(..));
      L_83:
        p2.q(0);
        new ArrayList(..).add(new ImageComponentViewKt$previewImageLoader$1$1$1(..));
        nx3.g0(new ArrayList(..));
        nx3.g0(new ArrayList(..));
        nx3.g0(new ArrayList(..));
        nx3.g0(new ArrayList(..));
        nx3.g0(new ArrayList(..));
        new qn0(nx3.g0(..), nx3.g0(..), nx3.g0(..), nx3.g0(..), nx3.g0(..));
        d = new qn0(..);
        new a(..).a();
        p2.q(0);
        return a.a(..);
    }

    private static final pk2 previewImageLoader(ThemeImageUrls p0, yo0 p1, int p2) {
        p1.e0(-845849021);
        ThemeImageUrlsKt.getUrlsForCurrentTheme(p0, p1, p2);
        ImageComponentViewKt.previewImageLoader(ThemeImageUrlsKt.getUrlsForCurrentTheme(..), 0, p1, 0, 2);
        p1.q(0);
        return ImageComponentViewKt.previewImageLoader(..);
    }

    private static final ThemeImageUrls previewThemeImageUrls-feOb9K0(int p0, int p1) {
        new URL("https://preview");
        new URL("https://preview");
        new URL("https://preview");
        new ImageUrls(new URL(..), new URL(..), new URL(..), p0, p1, 0);
        new ThemeImageUrls(new ImageUrls(..), 0, 2, 0);
        return new ThemeImageUrls(..);
    }

    public static final Bitmap toBitmap-gd2BlFg(Drawable p0, int p1, int p2, int p3) {
        p0.getClass();
        p0.getBounds();
        Drawable.getBounds(..).getClass();
        Bitmap.createBitmap(p1, p2, Bitmap$Config.ARGB_8888);
        Bitmap.createBitmap(..).getClass();
        new Canvas(Bitmap.createBitmap(..));
        new Canvas(..).drawColor(p3);
        p0.setBounds(0, 0, p1, p2);
        p0.draw(new Canvas(..));
        p0.setBounds(left, top, right, bottom);
        return Bitmap.createBitmap(..);
    }

    private static final int toRgbColor(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.MaskShapeProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class MaskShapeProvider {
    private final Sequence values;

    public MaskShapeProvider() {
        new Object();
        new CornerRadiuses$Dp(Color(0x403E0000), v3, Color(0x40490000), v5, Color(0x40340000), v7, Color(0x40440000), v9);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        yp.r(4);
        values = yp.r(..);
        return;
    }

    public int getCount() {
        vs4.getCount();
        return vs4.getCount(..);
    }

    public String getDisplayName(int p0) {
        return 0;
    }

    public Sequence getValues() {
        return values;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.PreviewParameters
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class PreviewParameters {
    private final FitMode fitMode;
    private final int imageHeight;
    private final int imageWidth;
    private final Size viewSize;

    private PreviewParameters(int p0, int p1, Size p2, FitMode p3) {
        p2.getClass();
        p3.getClass();
        new Object();
        imageWidth = p0;
        imageHeight = p1;
        viewSize = p2;
        fitMode = p3;
        return;
    }

    public PreviewParameters(int p0, int p1, Size p2, FitMode p3, DefaultConstructorMarker p4) {
        new PreviewParameters(p0, p1, p2, p3);
        return;
    }

    public final FitMode getFitMode() {
        return fitMode;
    }

    public final int getImageHeight-pVg5ArA() {
        return imageHeight;
    }

    public final int getImageWidth-pVg5ArA() {
        return imageWidth;
    }

    public final Size getViewSize() {
        return viewSize;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.PreviewParametersProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class PreviewParametersProvider {
    private final Sequence values;

    public PreviewParametersProvider() {
        new Object();
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FILL, 0);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FIT, 0);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(50, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FILL, 0);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fixed(50, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FIT, 0);
        new SizeConstraint$Fixed(50, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FILL, 0);
        new SizeConstraint$Fixed(50, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FIT, 0);
        new SizeConstraint$Fixed(72, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FILL, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fixed(72, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fixed(..));
        new PreviewParameters(100, 100, new Size(..), FitMode.FILL, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        new PreviewParameters(1909, 1306, new Size(..), FitMode.FIT, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), SizeConstraint$Fill.INSTANCE);
        new PreviewParameters(1306, 1909, new Size(..), FitMode.FIT, 0);
        yp.r(PreviewParameters.<init>(..));
        values = yp.r(..);
        return;
    }

    public int getCount() {
        vs4.getCount();
        return vs4.getCount(..);
    }

    public String getDisplayName(int p0) {
        return 0;
    }

    public Sequence getValues() {
        return values;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$1 extends Lambda {
    public static final ImageComponentState$1 INSTANCE;

    static <clinit>() {
        new ImageComponentState$1();
        INSTANCE = new ImageComponentState$1(..);
        return;
    }

    public ImageComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ImageComponentState$1.invoke();
        return ImageComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$2 extends Lambda {
    public static final ImageComponentState$2 INSTANCE;

    static <clinit>() {
        new ImageComponentState$2();
        INSTANCE = new ImageComponentState$2(..);
        return;
    }

    public ImageComponentState$2() {
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        c.c();
        new PaywallStateStore(c.c(..));
        return new PaywallStateStore(..);
    }

    public Object invoke() {
        ImageComponentState$2.invoke();
        return ImageComponentState$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$aspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$aspectRatio$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$aspectRatio$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final AspectRatio invoke() {
        this$0.getSize();
        ImageComponentState.getSize(..).getHeight();
        if (if-eqz(v2)) goto L_3b;
        ImageComponentState.getSize(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_24;
        ImageComponentState.access$getImageAspectRatio(this$0);
        new AspectRatio(ImageComponentState.access$getImageAspectRatio(..), 1);
        return new AspectRatio(..);
      L_24:
        if (if-eqz(Size.getHeight(..))) goto L_32;
        ImageComponentState.access$getImageAspectRatio(ImageComponentState.access$getImageAspectRatio(..));
        new AspectRatio(ImageComponentState.access$getImageAspectRatio(..), 1);
        return new AspectRatio(..);
      L_32:
        if (if-eqz(ImageComponentState.access$getImageAspectRatio(..))) goto L_37;
        return 0;
      L_37:
        ra0.d();
        return 0;
      L_3b:
        if (if-eqz(v2)) goto L_60;
        new AspectRatio(..).getWidth();
        if (if-eqz(Size.getHeight(..))) goto L_52;
        ImageComponentState.access$getImageAspectRatio(ImageComponentState.access$getImageAspectRatio(..));
        new AspectRatio(ImageComponentState.access$getImageAspectRatio(..), 0);
        return new AspectRatio(..);
      L_52:
        if (if-eqz(ImageComponentState.access$getImageAspectRatio(..))) goto L_57;
        return 0;
      L_57:
        if (if-eqz(ImageComponentState.access$getImageAspectRatio(..))) goto L_5c;
        return 0;
      L_5c:
        ra0.d();
        return 0;
      L_60:
        if (if-eqz(ImageComponentState.access$getImageAspectRatio(..))) goto L_97;
        new AspectRatio(..).getWidth();
        if (if-eqz(new AspectRatio(..))) goto L_6d;
        return 0;
      L_6d:
        if (if-eqz(new AspectRatio(..))) goto L_72;
        return 0;
      L_72:
        if (if-eqz(new AspectRatio(..))) goto L_93;
        Size.getWidth(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        0.getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        new AspectRatio(SizeConstraint$Fixed.getValue-pVg5ArA(..), 1);
        return new AspectRatio(..);
      L_93:
        ra0.d();
        return ba4.s(..);
      L_97:
        ra0.d();
        return ba4.s(..);
    }

    public Object invoke() {
        ImageComponentState$aspectRatio$2.invoke();
        return ImageComponentState$aspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$border$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$border$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$border$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BorderStyles invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedImagePartial.getBorder();
        if (if-nez(PresentedImagePartial.getBorder(..))) goto L_f;
      L_f:
        return PresentedImagePartial.getBorder(..);
      L_10:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getBorder();
        return ImageComponentStyle.getBorder(..);
    }

    public Object invoke() {
        ImageComponentState$border$2.invoke();
        return ImageComponentState$border$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$contentScale$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$contentScale$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$contentScale$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ImageComponentState$contentScale$2.invoke();
        return ImageComponentState$contentScale$2.invoke(..);
    }

    public final ku0 invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_1c;
        PresentedImagePartial.getPartial(..).getFitMode();
        if (if-eqz(PartialImageComponent.getFitMode(..))) goto L_1c;
        FitModeKt.toContentScale(PartialImageComponent.getFitMode(..));
        if (if-nez(FitModeKt.toContentScale(..))) goto L_1b;
      L_1b:
        return FitModeKt.toContentScale(..);
      L_1c:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getContentScale();
        return ImageComponentStyle.getContentScale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$imageAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$imageAspectRatio$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$imageAspectRatio$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Float invoke() {
        this$0.getImageUrls();
        ImageComponentState.getImageUrls(..).getWidth-pVg5ArA();
        ba4.s(ImageUrls.getWidth-pVg5ArA(..));
        this$0.getImageUrls();
        ImageComponentState.getImageUrls(..).getHeight-pVg5ArA();
        ba4.s(ImageUrls.getHeight-pVg5ArA(..));
        Float.valueOf(ba4.s(..));
        return Float.valueOf(..);
    }

    public Object invoke() {
        ImageComponentState$imageAspectRatio$2.invoke();
        return ImageComponentState$imageAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$imageUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$imageUrls$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$imageUrls$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ImageUrls invoke() {
        ImageComponentState.access$getDarkMode(this$0);
        if (if-eqz(ImageComponentState.access$getDarkMode(..))) goto L_20;
        ImageComponentState.access$getThemeImageUrls(this$0);
        ThemeImageUrls.getDark();
        if (if-nez(ThemeImageUrls.getDark(..))) goto L_1f;
        ImageComponentState.access$getThemeImageUrls(this$0);
      L_1a:
        ThemeImageUrls.getLight();
        return ThemeImageUrls.getLight(..);
      L_1f:
        return ThemeImageUrls.getDark(..);
      L_20:
        ImageComponentState.access$getThemeImageUrls(this$0);
    }

    public Object invoke() {
        ImageComponentState$imageUrls$2.invoke();
        return ImageComponentState$imageUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$margin$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$margin$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_1f;
        PresentedImagePartial.getPartial(..).getMargin();
        if (if-eqz(PartialImageComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialImageComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getMargin();
        return ImageComponentStyle.getMargin(..);
    }

    public Object invoke() {
        ImageComponentState$margin$2.invoke();
        return ImageComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$marginAdjustedAspectRatio$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$marginAdjustedAspectRatio$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$marginAdjustedAspectRatio$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final AspectRatio invoke() {
        this$0.getSizePlusMargin();
        Size.getHeight();
        if (if-eqz(v1)) goto L_44;
        Size.getWidth();
        if (if-eqz(v1)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(1)) goto L_1f;
        return 0;
      L_1f:
        if (if-eqz(1)) goto L_40;
        Size.getWidth(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        Size.getHeight(..).getValue-pVg5ArA();
        ba4.s(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        new AspectRatio(SizeConstraint$Fixed.getValue-pVg5ArA(..), 1);
        return new AspectRatio(..);
      L_40:
        ra0.d();
        return 0;
      L_44:
        if (if-eqz(SizeConstraint$Fixed.getValue-pVg5ArA(..))) goto L_49;
      L_49:
      L_4b:
        if (if-eqz(1)) goto L_4e;
        return 0;
      L_4e:
        ra0.d();
        return 0;
    }

    public Object invoke() {
        ImageComponentState$marginAdjustedAspectRatio$2.invoke();
        return ImageComponentState$marginAdjustedAspectRatio$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$overlay$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$overlay$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$overlay$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedImagePartial.getOverlay();
        if (if-nez(PresentedImagePartial.getOverlay(..))) goto L_f;
      L_f:
        return PresentedImagePartial.getOverlay(..);
      L_10:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getOverlay();
        return ImageComponentStyle.getOverlay(..);
    }

    public Object invoke() {
        ImageComponentState$overlay$2.invoke();
        return ImageComponentState$overlay$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$padding$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$padding$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_1f;
        PresentedImagePartial.getPartial(..).getPadding();
        if (if-eqz(PartialImageComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialImageComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getPadding();
        return ImageComponentStyle.getPadding(..);
    }

    public Object invoke() {
        ImageComponentState$padding$2.invoke();
        return ImageComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$presentedPartial$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$presentedPartial$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedImagePartial invoke() {
        ImageComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(ImageComponentState.access$getWindowSize(..));
        ImageComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getOverrides();
        ImageComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        ImageComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        ImageComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        ImageComponentState.access$getStateStoreProvider$p(this$0);
        Function0.invoke();
        new ImageComponentState$presentedPartial$2$1(Function0.invoke(..));
        new ConditionContext(0, Function0.invoke(..), new ImageComponentState$presentedPartial$2$1(..));
        PresentedPartialKt.buildPresentedPartial(ImageComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        ImageComponentState$presentedPartial$2.invoke();
        return ImageComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$presentedPartial$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$presentedPartial$2$1 extends FunctionReferenceImpl {
    public ImageComponentState$presentedPartial$2$1(Object p0) {
        new FunctionReference(1, p0, PaywallStateStore.class, "currentValueOrDefault", "currentValueOrDefault(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", 0);
        return;
    }

    public Object invoke(Object p0) {
        ImageComponentState$presentedPartial$2$1.invoke(p0);
        return ImageComponentState$presentedPartial$2$1.invoke(..);
    }

    public final d invoke(String p0) {
        p0.getClass();
        receiver.currentValueOrDefault(p0);
        return PaywallStateStore.currentValueOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$shadow$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$shadow$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ShadowStyles invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedImagePartial.getShadow();
        if (if-nez(PresentedImagePartial.getShadow(..))) goto L_f;
      L_f:
        return PresentedImagePartial.getShadow(..);
      L_10:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getShadow();
        return ImageComponentStyle.getShadow(..);
    }

    public Object invoke() {
        ImageComponentState$shadow$2.invoke();
        return ImageComponentState$shadow$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$shape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$shape$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$shape$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_1c;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_1c;
        PresentedImagePartial.getPartial(..).getMaskShape();
        if (if-eqz(PartialImageComponent.getMaskShape(..))) goto L_1c;
        ShapeKt.toShape(PartialImageComponent.getMaskShape(..));
        if (if-nez(ShapeKt.toShape(..))) goto L_1b;
      L_1b:
        return ShapeKt.toShape(..);
      L_1c:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getShape();
        return ImageComponentStyle.getShape(..);
    }

    public Object invoke() {
        ImageComponentState$shape$2.invoke();
        return ImageComponentState$shape$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$size$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$size$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_14;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_14;
        PresentedImagePartial.getPartial(..).getSize();
        if (if-nez(PartialImageComponent.getSize(..))) goto L_1e;
      L_14:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getSize();
      L_1e:
        this$0.getImageUrls();
        ImageComponentState.access$getDensity(this$0);
        ImageComponentState.access$adjustForImage(this$0, ImageComponentStyle.getSize(..), ImageComponentState.getImageUrls(..), ImageComponentState.access$getDensity(..));
        return ImageComponentState.access$adjustForImage(..);
    }

    public Object invoke() {
        ImageComponentState$size$2.invoke();
        return ImageComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$sizePlusMargin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$sizePlusMargin$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$sizePlusMargin$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        this$0.getSize();
        this$0.getMargin();
        ImageComponentState.access$getLayoutDirection(this$0);
        SizeKt.addMargin(ImageComponentState.getSize(..), ImageComponentState.getMargin(..), ImageComponentState.access$getLayoutDirection(..));
        return SizeKt.addMargin(..);
    }

    public Object invoke() {
        ImageComponentState$sizePlusMargin$2.invoke();
        return ImageComponentState$sizePlusMargin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$themeImageUrls$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$themeImageUrls$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$themeImageUrls$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ThemeImageUrls invoke() {
        ImageComponentState.access$getLocaleProvider$p(this$0);
        Function0.invoke();
        LocalizationKt.toLocaleId(Function0.invoke(..));
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_34;
        PresentedImagePartial.getSources();
        if (if-eqz(PresentedImagePartial.getSources(..))) goto L_34;
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        PresentedImagePartial.getSources(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        PresentedImagePartial.getSources(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        if (if-nez(Map.getOrDefault(..))) goto L_33;
      L_33:
        return Map.getOrDefault(..);
      L_34:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getSources();
        LocaleId.box-impl(LocalizationKt.toLocaleId(..));
        ImageComponentStyle.getSources(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        ImageComponentStyle.getSources(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        return Map.getOrDefault(..);
    }

    public Object invoke() {
        ImageComponentState$themeImageUrls$2.invoke();
        return ImageComponentState$themeImageUrls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentState$visible$2 extends Lambda {
    final ImageComponentState this$0;

    public ImageComponentState$visible$2(ImageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        ImageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(ImageComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedImagePartial.getPartial();
        if (if-eqz(PresentedImagePartial.getPartial(..))) goto L_19;
        PresentedImagePartial.getPartial(..).getVisible();
        if (if-eqz(PartialImageComponent.getVisible(..))) goto L_19;
        PartialImageComponent.getVisible(..).booleanValue();
      L_19:
        ImageComponentState.access$getStyle$p(this$0);
        ImageComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(ImageComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        ImageComponentState$visible$2.invoke();
        return ImageComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ImageComponentStateKt$rememberUpdatedImageComponentState$1$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$1$1.invoke(..);
    }

    public final vh3 invoke() {
        $paywallState.getLocale();
        return PaywallState$Loaded$Components.getLocale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        ImageComponentStateKt$rememberUpdatedImageComponentState$2$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$3$1(PaywallState$Loaded$Components p0) {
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
        ImageComponentStateKt$rememberUpdatedImageComponentState$3$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        ImageComponentStateKt$rememberUpdatedImageComponentState$4$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ImageComponentStateKt$rememberUpdatedImageComponentState$5$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$5$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentStateKt$rememberUpdatedImageComponentState$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentStateKt$rememberUpdatedImageComponentState$6$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public ImageComponentStateKt$rememberUpdatedImageComponentState$6$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        $paywallState.getStateStore();
        return PaywallState$Loaded$Components.getStateStore(..);
    }

    public Object invoke() {
        ImageComponentStateKt$rememberUpdatedImageComponentState$6$1.invoke();
        return ImageComponentStateKt$rememberUpdatedImageComponentState$6$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$1 extends Lambda {
    public static final ImageComponentViewKt$ImageComponentView$1 INSTANCE;

    static <clinit>() {
        new ImageComponentViewKt$ImageComponentView$1();
        INSTANCE = new ImageComponentViewKt$ImageComponentView$1(..);
        return;
    }

    public ImageComponentViewKt$ImageComponentView$1() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, AspectRatio p1) {
        p0.getClass();
        p1.getClass();
        AspectRatioKt.aspectRatio(p0, p1);
        return AspectRatioKt.aspectRatio(..);
    }

    public Object invoke(Object p0, Object p1) {
        ImageComponentViewKt$ImageComponentView$1.invoke(p0, p1);
        return ImageComponentViewKt$ImageComponentView$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$2$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public ImageComponentViewKt$ImageComponentView$2$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        ImageComponentViewKt.access$ImageComponentView$lambda$3($composeShape$delegate);
        ShadowKt.shadow(p0, p1, ImageComponentViewKt.access$ImageComponentView$lambda$3(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        ImageComponentViewKt$ImageComponentView$2$1.invoke(p0, p1);
        return ImageComponentViewKt$ImageComponentView$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$3$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public ImageComponentViewKt$ImageComponentView$3$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        ImageComponentViewKt.access$ImageComponentView$lambda$3($composeShape$delegate);
        BorderKt.border(p0, p1, ImageComponentViewKt.access$ImageComponentView$lambda$3(..));
        p1.getWidth-D9Ej5fM();
        qa7.Q(BorderKt.border(..), BorderStyle.getWidth-D9Ej5fM(..));
        return qa7.Q(..);
    }

    public Object invoke(Object p0, Object p1) {
        ImageComponentViewKt$ImageComponentView$3$1.invoke(p0, p1);
        return ImageComponentViewKt$ImageComponentView$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$4$1 extends Lambda {
    public static final ImageComponentViewKt$ImageComponentView$4$1 INSTANCE;

    static <clinit>() {
        new ImageComponentViewKt$ImageComponentView$4$1();
        INSTANCE = new ImageComponentViewKt$ImageComponentView$4$1(..);
        return;
    }

    public ImageComponentViewKt$ImageComponentView$4$1() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, AspectRatio p1) {
        p0.getClass();
        p1.getClass();
        AspectRatioKt.aspectRatio(p0, p1);
        return AspectRatioKt.aspectRatio(..);
    }

    public Object invoke(Object p0, Object p1) {
        ImageComponentViewKt$ImageComponentView$4$1.invoke(p0, p1);
        return ImageComponentViewKt$ImageComponentView$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$4$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$4$2 extends Lambda {
    public static final ImageComponentViewKt$ImageComponentView$4$2 INSTANCE;

    static <clinit>() {
        new ImageComponentViewKt$ImageComponentView$4$2();
        INSTANCE = new ImageComponentViewKt$ImageComponentView$4$2(..);
        return;
    }

    public ImageComponentViewKt$ImageComponentView$4$2() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ColorStyle p1) {
        p0.getClass();
        p1.getClass();
        OverlayKt.overlay$default(p0, p1, 0, 2, 0);
        return OverlayKt.overlay$default(..);
    }

    public Object invoke(Object p0, Object p1) {
        ImageComponentViewKt$ImageComponentView$4$2.invoke(p0, p1);
        return ImageComponentViewKt$ImageComponentView$4$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$5 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final ImageComponentStyle $style;

    public ImageComponentViewKt$ImageComponentView$5(ImageComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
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
        ImageComponentViewKt$ImageComponentView$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.ImageComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView$composeShape$2$1 extends Lambda {
    final ImageComponentState $imageState;

    public ImageComponentViewKt$ImageComponentView$composeShape$2$1(ImageComponentState p0) {
        $imageState = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $imageState.getShape();
        if (if-nez(ImageComponentState.getShape(..))) goto L_a;
      L_a:
        return np3.O;
    }

    public Object invoke() {
        ImageComponentViewKt$ImageComponentView$composeShape$2$1.invoke();
        return ImageComponentViewKt$ImageComponentView$composeShape$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, gp0.F(..), np3.O);
        b.c(nx3.q(..), 1.0f);
        b.s(b.c(..), 200.0f);
        qa7.Q(b.s(..), 20.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_5d;
        p0.k(d.b);
      L_5d:
        p0.r0();
      L_60:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7e;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_81;
      L_7e:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_81:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        new MaskShape$Rectangle(0, 1, 0);
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FILL, new MaskShape$Rectangle(..), 0, 0, 0, 0, 0, 0, p0, 3504, 1008);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Bigger_Container_Fill_Fit_FitModeFill_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, gp0.F(..), np3.O);
        b.e(nx3.q(..), 1.0f);
        b.g(b.e(..), 200.0f);
        qa7.Q(b.g(..), 20.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_5d;
        p0.k(d.b);
      L_5d:
        p0.r0();
      L_60:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_7e;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_81;
      L_7e:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_81:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), SizeConstraint$Fill.INSTANCE);
        new MaskShape$Rectangle(0, 1, 0);
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FILL, new MaskShape$Rectangle(..), 0, 0, 0, 0, 0, 0, p0, 3504, 1008);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Bigger_Container_Fit_Fill_FitModeFill_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview$1 extends Lambda {
    final PreviewParameters $parameters;
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview$1(ThemeImageUrls p0, PreviewParameters p1) {
        $themeImageUrls = p0;
        $parameters = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, gp0.F(..), np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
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
        $parameters.getViewSize();
        $parameters.getFitMode();
        new CornerRadiuses$Dp(Color(0x40340000), Integer.valueOf(..), Color(0x40340000), v8, Color(0x40340000), v10, Color(0x40340000), v12);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, PreviewParameters.getViewSize(..), PreviewParameters.getFitMode(..), new MaskShape$Rectangle(..), 0, 0, 0, 0, 0, 0, p0, 3072, 1008);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview$2 extends Lambda {
    final int $$changed;
    final PreviewParameters $parameters;

    public ImageComponentViewKt$ImageComponentView_Preview$2(PreviewParameters p0, int p1) {
        $parameters = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview($parameters, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, gp0.F(..), np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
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
        new SizeConstraint$Fixed(24, 0);
        new SizeConstraint$Fixed(24, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new MaskShape$Rectangle(0, 1, 0);
        qa7.d(0, 11);
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, new MaskShape$Rectangle(..), 0, 0, 0, qa7.d(..), 0, 0, p0, 918556080, 112);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_FixedFixedFitMargin$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_FixedFixedFitMargin(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, v5, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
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
        new SizeConstraint$Fixed(400, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        new CornerRadiuses$Dp(Color(0x40340000), v18, Color(0x40340000), v20, Color(0x40340000), v22, Color(0x40340000), v24);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v10);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v10);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(10.0f, new ColorStyles(..), 0);
        Color.parseColor("#88FF0000");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 0);
        Color.parseColor("#8800FF00");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 50.0f);
        Color.parseColor("#880000FF");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(0, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        new ColorStyles(ColorStyleKt.toColorStyle(..), 0, 2, 0);
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, new MaskShape$Rectangle(..), 0, new ColorStyles(..), 0, 0, new BorderStyles(..), 0, p0, 3504, 720);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_LinearGradient$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_LinearGradient(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        b.g(xu3.d, 200.0f);
        nx3.q(b.g(..), wk0.d, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_51;
        p0.k(d.b);
      L_51:
        p0.r0();
      L_54:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_72;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_75;
      L_72:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_75:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fixed(400, 0);
        new SizeConstraint$Fixed(400, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new gd4(20.0f, 20.0f, 20.0f, 20.0f);
        new gd4(20.0f, 20.0f, 20.0f, 20.0f);
        new CornerRadiuses$Dp(Color(0x40340000), v18, Color(0x40340000), v20, Color(0x40340000), v22, Color(0x40340000), v24);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, new MaskShape$Rectangle(..), 0, 0, new gd4(..), new gd4(..), 0, 0, p0, 819465648, 304);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_Margin_Padding$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_Margin_Padding(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1 extends Lambda {
    final MaskShape $maskShape;
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1(ThemeImageUrls p0, MaskShape p1) {
        $themeImageUrls = p0;
        $maskShape = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_MaskShape$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_17;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
        return;
      L_17:
        nx3.q(xu3.d, wk0.i, gp0.F(..), np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4d;
        p0.k(d.b);
      L_4d:
        p0.r0();
      L_50:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6e;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_71;
      L_6e:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_71:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fixed(400, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, $maskShape, 0, 0, 0, 0, 0, 0, p0, 432, 1008);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2 extends Lambda {
    final int $$changed;
    final MaskShape $maskShape;

    public ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2(MaskShape p0, int p1) {
        $maskShape = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_MaskShape$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_MaskShape($maskShape, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        nx3.q(xu3.d, wk0.g, v5, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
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
        new SizeConstraint$Fixed(400, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        new CornerRadiuses$Dp(Color(0x40340000), v18, Color(0x40340000), v20, Color(0x40340000), v22, Color(0x40340000), v24);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        Color.parseColor("#88FF0000");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 0);
        Color.parseColor("#8800FF00");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 50.0f);
        Color.parseColor("#880000FF");
        new ColorInfo$Gradient$Point(Color.parseColor(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Radial(b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Radial(..));
        new ColorStyles(ColorStyleKt.toColorStyle(..), 0, 2, 0);
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, new MaskShape$Rectangle(..), 0, new ColorStyles(..), 0, 0, 0, 0, p0, 3504, 976);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_RadialGradient$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_RadialGradient(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1 extends Lambda {
    final ThemeImageUrls $themeImageUrls;

    public ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1(ThemeImageUrls p0) {
        $themeImageUrls = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v0, 2)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
        return;
      L_15:
        b.g(xu3.d, 200.0f);
        nx3.q(b.g(..), wk0.i, v2, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_51;
        p0.k(d.b);
      L_51:
        p0.r0();
      L_54:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_72;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_75;
      L_72:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_75:
        ha4.z(p0, b.d(..), d.d);
        new SizeConstraint$Fixed(400, 0);
        new SizeConstraint$Fixed(400, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        new CornerRadiuses$Dp(Color(0x40340000), Integer.valueOf(..), Color(0x40340000), v8, Color(0x40340000), v10, Color(0x40340000), v12);
        new MaskShape$Rectangle(new CornerRadiuses$Dp(..));
        ImageComponentViewKt.access$previewImageComponentStyle($themeImageUrls, new Size(..), FitMode.FIT, new MaskShape$Rectangle(..), 0, 0, 0, 0, 0, 0, p0, 3504, 1008);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        ImageComponentViewKt.ImageComponentView(ImageComponentViewKt.access$previewImageComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), 0, p0, 0, 4);
        p0.q(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2 extends Lambda {
    final int $$changed;

    public ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ImageComponentViewKt$ImageComponentView_Preview_SmallerContainer$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ImageComponentViewKt.access$ImageComponentView_Preview_SmallerContainer(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.image.ImageComponentViewKt$previewImageLoader$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.image;

final class ImageComponentViewKt$previewImageLoader$1$1$1 {
    final Context $context;
    final ImageUrls $imageUrls;
    final int $resource;

    public ImageComponentViewKt$previewImageLoader$1$1$1(Context p0, int p1, ImageUrls p2) {
        $context = p0;
        $resource = p1;
        $imageUrls = p2;
        new Object();
        return;
    }

    public final Object intercept(nq2 p0, nv0 p1) {
        a.getResources();
        $context.getDrawable($resource);
        Context.getDrawable(..).getClass();
        $imageUrls.getWidth-pVg5ArA();
        $imageUrls.getHeight-pVg5ArA();
        new StringBuilder();
        $imageUrls.getOriginal();
        new StringBuilder(..).append(ImageUrls.getOriginal(..));
        new StringBuilder(..).append(58);
        $imageUrls.getWidth-pVg5ArA();
        uh6.c(ImageUrls.getWidth-pVg5ArA(..));
        new StringBuilder(..).append(uh6.c(..));
        $imageUrls.getHeight-pVg5ArA();
        uh6.c(ImageUrls.getHeight-pVg5ArA(..));
        new StringBuilder(..).append(uh6.c(..));
        new StringBuilder(..).toString();
        ImageComponentViewKt.access$toRgbColor(StringBuilder.toString(..));
        ImageComponentViewKt.toBitmap-gd2BlFg(Context.getDrawable(..), ImageUrls.getWidth-pVg5ArA(..), ImageUrls.getHeight-pVg5ArA(..), ImageComponentViewKt.access$toRgbColor(..));
        new BitmapDrawable(Context.getResources(..), ImageComponentViewKt.toBitmap-gd2BlFg(..));
        new ty5(new BitmapDrawable(..), d);
        return new ty5(..);
    }

}

