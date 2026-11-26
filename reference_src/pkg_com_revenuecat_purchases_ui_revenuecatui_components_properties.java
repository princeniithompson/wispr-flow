// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.properties (51 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class BackgroundStyle {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyleKt {
    private static final void Background_Preview_ColorGradientLinear(yo0 p0, int p1) {
        p0.g0(1587277957);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        dd0.i0(wk0.g, v5);
        new ColorInfo$Gradient$Point(dd0.i0(..), 0);
        dd0.i0(wk0.h, v6);
        new ColorInfo$Gradient$Point(dd0.i0(..), 50.0f);
        dd0.i0(wk0.i, v7);
        new ColorInfo$Gradient$Point(dd0.i0(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(90.0f, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        BackgroundStyle$Color.constructor-impl(ColorStyleKt.toColorStyle(..));
        BackgroundStyle$Color.box-impl(BackgroundStyle$Color.constructor-impl(..));
        BackgroundKt.background$default(b.k(..), BackgroundStyle$Color.box-impl(..), 0, 2, 0);
        x40.a(BackgroundKt.background$default(..), p0, 0);
      L_66:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_73;
        new BackgroundStyleKt$Background_Preview_ColorGradientLinear$1(p1);
        d = new BackgroundStyleKt$Background_Preview_ColorGradientLinear$1(..);
      L_73:
        return;
    }

    private static final void Background_Preview_ColorGradientRadial(yo0 p0, int p1) {
        p0.g0(1823976651);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        dd0.i0(wk0.g, v5);
        new ColorInfo$Gradient$Point(dd0.i0(..), 0);
        dd0.i0(wk0.h, v6);
        new ColorInfo$Gradient$Point(dd0.i0(..), 50.0f);
        dd0.i0(wk0.i, v7);
        new ColorInfo$Gradient$Point(dd0.i0(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Radial(b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Radial(..));
        BackgroundStyle$Color.constructor-impl(ColorStyleKt.toColorStyle(..));
        BackgroundStyle$Color.box-impl(BackgroundStyle$Color.constructor-impl(..));
        BackgroundKt.background$default(b.k(..), BackgroundStyle$Color.box-impl(..), 0, 2, 0);
        x40.a(BackgroundKt.background$default(..), p0, 0);
      L_64:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_71;
        new BackgroundStyleKt$Background_Preview_ColorGradientRadial$1(p1);
        d = new BackgroundStyleKt$Background_Preview_ColorGradientRadial$1(..);
      L_71:
        return;
    }

    private static final void Background_Preview_ColorHex(yo0 p0, int p1) {
        p0.g0(529543697);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        ColorStyle$Solid.constructor-impl(wk0.g, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        BackgroundStyle$Color.constructor-impl(ColorStyle$Solid.box-impl(..));
        BackgroundStyle$Color.box-impl(BackgroundStyle$Color.constructor-impl(..));
        BackgroundKt.background$default(b.k(..), BackgroundStyle$Color.box-impl(..), 0, 2, 0);
        x40.a(BackgroundKt.background$default(..), p0, 0);
      L_39:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_46;
        new BackgroundStyleKt$Background_Preview_ColorHex$1(p1);
        d = new BackgroundStyleKt$Background_Preview_ColorHex$1(..);
      L_46:
        return;
    }

    public static final void access$Background_Preview_ColorGradientLinear(yo0 p0, int p1) {
        BackgroundStyleKt.Background_Preview_ColorGradientLinear(p0, p1);
        return;
    }

    public static final void access$Background_Preview_ColorGradientRadial(yo0 p0, int p1) {
        BackgroundStyleKt.Background_Preview_ColorGradientRadial(p0, p1);
        return;
    }

    public static final void access$Background_Preview_ColorHex(yo0 p0, int p1) {
        BackgroundStyleKt.Background_Preview_ColorHex(p0, p1);
        return;
    }

    public static final void access$rememberAsyncImagePainter$lambda$8(uy3 p0, CachePolicy p1) {
        BackgroundStyleKt.rememberAsyncImagePainter$lambda$8(p0, p1);
        return;
    }

    private static final al2 getImageRequest(Context p0, String p1, CachePolicy p2) {
        new wk2(p0);
        c = p1;
        m = p2;
        l = p2;
        new wk2(..).a();
        return wk2.a(..);
    }

    private static final AsyncImagePainter rememberAsyncImagePainter(ImageUrls p0, ku0 p1, yo0 p2, int p3) {
        p2.e0(618155120);
        p2.e0(756630819);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_20;
        h.g(CachePolicy.i);
        p2.o0(h.g(..));
      L_20:
        p2.q(0);
        p2.j(g.b);
        ImagePreviewsKt.getLocalPreviewImageLoader();
        p2.j(ImagePreviewsKt.getLocalPreviewImageLoader(..));
        HelperFunctionsKt.isInPreviewMode(p2, 0);
        if (if-eqz(HelperFunctionsKt.isInPreviewMode(..))) goto L_40;
      L_40:
      L_41:
        p2.e0(756637784);
        if (if-nez(0)) goto L_71;
        p2.e0(756639303);
        p2.f(gp0.j(..));
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_5b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6b;
      L_5b:
        gp0.j(..).getApplicationContext();
        Context.getApplicationContext(..).getClass();
        PaywallImageLoader.INSTANCE.get(Context.getApplicationContext(..));
        p2.o0(PaywallImageLoader.get(..));
      L_6b:
        p2.q(0);
      L_71:
        p2.q(0);
        p0.getWebp();
        BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(h.g(..));
        p2.e0(756642802);
        p2.f(gp0.j(..));
        p2.f(ImageUrls.getWebp(..));
        p2.f(BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(..));
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_98;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_ae;
      L_98:
        p0.getWebp();
        ImageUrls.getWebp(..).toString();
        URL.toString(..).getClass();
        BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(h.g(..));
        BackgroundStyleKt.getImageRequest(gp0.j(..), URL.toString(..), BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(..));
        p2.o0(BackgroundStyleKt.getImageRequest(..));
      L_ae:
        p2.q(0);
        p2.e0(756651218);
        if (if-eqz(HelperFunctionsKt.isInPreviewMode(..))) goto L_c8;
        if (if-eqz(gp0.j(..))) goto L_c8;
        ImagePreviewsKt.getPreviewPlaceholderBlocking(PaywallImageLoader.get(..), BackgroundStyleKt.getImageRequest(..));
      L_c6:
      L_c8:
        ImageUrls.getWebpLowRes();
        ImageUrls.getWebpLowRes(..).toString();
        URL.toString(..).getClass();
        BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(h.g(..));
        BackgroundStyleKt.getImageRequest(gp0.j(..), URL.toString(..), BackgroundStyleKt.rememberAsyncImagePainter$lambda$7(..));
        b.c(BackgroundStyleKt.getImageRequest(..), PaywallImageLoader.get(..), 0, 0, p1, p2, BackgroundStyleKt.getImageRequest(..), 740);
      L_eb:
        sx2.g(756667368, p2, 0);
        if (if-ne(sx2.g(..), xo0.a)) goto L_fc;
        new BackgroundStyleKt$rememberAsyncImagePainter$1$1(h.g(..));
        p2.o0(new BackgroundStyleKt$rememberAsyncImagePainter$1$1(..));
      L_fc:
        p2.q(0);
        b.c(BackgroundStyleKt.getImageRequest(..), PaywallImageLoader.get(..), 0, new BackgroundStyleKt$rememberAsyncImagePainter$1$1(..), p1, p2, BackgroundStyleKt.getImageRequest(..), 608);
        p2.q(0);
        return b.c(..);
    }

    private static final CachePolicy rememberAsyncImagePainter$lambda$7(uy3 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void rememberAsyncImagePainter$lambda$8(uy3 p0, CachePolicy p1) {
        p0.setValue(p1);
        return;
    }

    public static final BackgroundStyle rememberBackgroundStyle(BackgroundStyles p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(1019071422);
        if (if-eqz(1019071422)) goto L_67;
        p1.e0(-1590463609);
        p0.unbox-impl();
        ColorStyleKt.getForCurrentTheme(BackgroundStyles$Color.unbox-impl(..), p1, 0);
        p1.e0(779980906);
        if (if-le(779980906, 4)) goto L_37;
        p1.f(p0);
        if (if-nez(gp0.f(..))) goto L_3d;
      L_37:
        if (if-ne(gp0.f(..), 4)) goto L_3c;
      L_3c:
      L_3d:
        p1.f(ColorStyleKt.getForCurrentTheme(..));
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_4a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_55;
      L_4a:
        BackgroundStyle$Color.constructor-impl(ColorStyleKt.getForCurrentTheme(..));
        BackgroundStyle$Color.box-impl(BackgroundStyle$Color.constructor-impl(..));
        p1.o0(BackgroundStyle$Color.box-impl(..));
      L_55:
        BackgroundStyle$Color.box-impl(..).unbox-impl();
        p1.q(0);
        p1.q(0);
        BackgroundStyle$Color.box-impl(BackgroundStyle$Color.unbox-impl(..));
      L_67:
        if (if-eqz(ColorStyleKt.getForCurrentTheme(..))) goto L_ca;
        p1.e0(-1590240161);
        BackgroundStyle$Color.box-impl(..).getColorOverlay();
        p1.e0(779987289);
        if (if-nez(BackgroundStyles$Image.getColorOverlay(..))) goto L_81;
      L_81:
        ColorStyleKt.getForCurrentTheme(0, p1, 0);
      L_85:
        p1.q(0);
        BackgroundStyle$Color.box-impl(..).getSources();
        ThemeImageUrlsKt.getUrlsForCurrentTheme(BackgroundStyles$Image.getSources(..), p1, 0);
        BackgroundStyle$Color.box-impl(..).getContentScale();
        BackgroundStyleKt.rememberAsyncImagePainter(ThemeImageUrlsKt.getUrlsForCurrentTheme(..), BackgroundStyles$Image.getContentScale(..), p1, 0);
        p1.e0(779993198);
        p1.f(ColorStyleKt.getForCurrentTheme(..));
        p1.f(ThemeImageUrlsKt.getUrlsForCurrentTheme(..));
        p1.f(BackgroundStyleKt.rememberAsyncImagePainter(..));
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_b4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_c0;
      L_b4:
        BackgroundStyle$Color.box-impl(..).getContentScale();
        new BackgroundStyle$Image(BackgroundStyleKt.rememberAsyncImagePainter(..), BackgroundStyles$Image.getContentScale(..), ColorStyleKt.getForCurrentTheme(..));
        p1.o0(new BackgroundStyle$Image(..));
      L_c0:
        p1.q(0);
        p1.q(0);
      L_ca:
        if (if-eqz(gp0.f(..))) goto L_124;
        p1.e0(-1589703303);
        p1.e0(780003665);
        if (if-le(780003665, new BackgroundStyle$Image(..))) goto L_e6;
        p1.f(new BackgroundStyle$Image(..));
        if (if-nez(gp0.f(..))) goto L_ec;
      L_e6:
        if (if-ne(ColorStyleKt.getForCurrentTheme(..), new BackgroundStyle$Image(..))) goto L_eb;
      L_eb:
      L_ec:
        p1.Q();
        if (if-nez(0)) goto L_f4;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_117;
      L_f4:
        new BackgroundStyle$Image(..).getSources();
        new BackgroundStyle$Image(..).getFallbackImage();
        new BackgroundStyle$Image(..).getLoop();
        new BackgroundStyle$Image(..).getMuteAudio();
        new BackgroundStyle$Image(..).getContentScale();
        new BackgroundStyle$Image(..).getColorOverlay();
        new BackgroundStyle$Video(BackgroundStyles$Video.getSources(..), BackgroundStyles$Video.getFallbackImage(..), BackgroundStyles$Video.getLoop(..), BackgroundStyles$Video.getMuteAudio(..), BackgroundStyles$Video.getContentScale(..), BackgroundStyles$Video.getColorOverlay(..));
        p1.o0(new BackgroundStyle$Video(..));
      L_117:
        p1.q(0);
        p1.q(0);
      L_120:
        p1.q(0);
        return new BackgroundStyle$Video(..);
      L_124:
        xp5.r(779791050, p1, 0);
        throw xp5.r(..);
    }

    public static final Result toBackgroundStyles(Background p0, Map p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_38;
        p0.getValue();
        ColorStyleKt.toColorStyles(Background$Color.getValue(..), p1);
        if (if-eqz(p1)) goto L_2f;
        ColorStyleKt.toColorStyles(..).getValue();
        BackgroundStyles$Color.constructor-impl(Result$Success.getValue(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new Result$Success(BackgroundStyles$Color.box-impl(..));
        return new Result$Success(..);
      L_2f:
        if (if-eqz(new Result$Success(..))) goto L_34;
        return BackgroundStyles$Color.box-impl(..);
      L_34:
        ra0.d();
        return 0;
      L_38:
        if (if-eqz(v0)) goto L_7a;
        BackgroundStyles$Color.box-impl(..).getColorOverlay();
        if (if-eqz(Background$Image.getColorOverlay(..))) goto L_49;
        ColorStyleKt.toColorStyles(Background$Image.getColorOverlay(..), new Result$Success(..));
      L_49:
      L_4a:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(Background$Image.getColorOverlay(..))) goto L_71;
        ResultKt.orSuccessfullyNull(..).getValue();
        BackgroundStyles$Color.box-impl(..).getValue();
        BackgroundStyles$Color.box-impl(..).getFitMode();
        FitModeKt.toContentScale(Background$Image.getFitMode(..));
        new BackgroundStyles$Image(Background$Image.getValue(..), FitModeKt.toContentScale(..), Result$Success.getValue(..));
        new Result$Success(new BackgroundStyles$Image(..));
        return new Result$Success(..);
      L_71:
        if (if-eqz(new Result$Success(..))) goto L_76;
        return Result$Success.getValue(..);
      L_76:
        ra0.d();
        return Background$Image.getValue(..);
      L_7a:
        if (if-eqz(new BackgroundStyles$Image(..))) goto L_c9;
        new Result$Success(..).getColorOverlay();
        if (if-eqz(Background$Video.getColorOverlay(..))) goto L_8b;
        ColorStyleKt.toColorStyles(Background$Video.getColorOverlay(..), Result$Success.getValue(..));
      L_8b:
      L_8c:
        ResultKt.orSuccessfullyNull(Background$Image.getValue(..));
        if (if-eqz(Background$Video.getColorOverlay(..))) goto L_c0;
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getFallbackImage();
        new Result$Success(..).getLoop();
        new Result$Success(..).getMuteAudio();
        new Result$Success(..).getFitMode();
        FitModeKt.toContentScale(Background$Video.getFitMode(..));
        new BackgroundStyles$Video(Background$Video.getValue(..), Background$Video.getFallbackImage(..), Background$Video.getLoop(..), Background$Video.getMuteAudio(..), FitModeKt.toContentScale(..), Result$Success.getValue(..));
        new Result$Success(new BackgroundStyles$Video(..));
        return new Result$Success(..);
      L_c0:
        if (if-eqz(new Result$Success(..))) goto L_c5;
        return Result$Success.getValue(..);
      L_c5:
        ra0.d();
        return Background$Video.getValue(..);
      L_c9:
        if (if-eqz(Result$Success.getValue(..))) goto L_e1;
        new PaywallValidationError$UnsupportedBackgroundType(new Result$Success(..));
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$UnsupportedBackgroundType(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
        return new Result$Error(..);
      L_e1:
        ra0.d();
        return Background$Video.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class BackgroundStyles {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BorderStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BorderStyle {
    public static final int $stable;
    private final ColorStyle color;
    private final float width;

    private BorderStyle(float p0, ColorStyle p1) {
        p1.getClass();
        new Object();
        width = p0;
        color = p1;
        return;
    }

    public BorderStyle(float p0, ColorStyle p1, DefaultConstructorMarker p2) {
        new BorderStyle(p0, p1);
        return;
    }

    public static BorderStyle copy-D5KLDUw$default(BorderStyle p0, float p1, ColorStyle p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-D5KLDUw(width, color);
        return BorderStyle.copy-D5KLDUw(..);
    }

    public final float component1-D9Ej5fM() {
        return width;
    }

    public final ColorStyle component2() {
        return color;
    }

    public final BorderStyle copy-D5KLDUw(float p0, ColorStyle p1) {
        p1.getClass();
        new BorderStyle(p0, p1, 0);
        return new BorderStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        bf1.d(width, width);
        if (if-nez(bf1.d(..))) goto L_15;
      L_15:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_21;
      L_1f:
        return 0;
      L_21:
        return 1;
    }

    public final ColorStyle getColor() {
        return color;
    }

    public final float getWidth-D9Ej5fM() {
        return width;
    }

    public int hashCode() {
        Float.hashCode(width);
        color.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BorderStyle(width=");
        g.q(width, new StringBuilder(..), ", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BorderStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BorderStyleKt {
    public static final BorderStyle rememberBorderStyle(BorderStyles p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(1521770814);
        p0.getColors();
        ColorStyleKt.getForCurrentTheme(BorderStyles.getColors(..), p1, 0);
        p1.e0(1248885673);
        p1.f(ColorStyleKt.getForCurrentTheme(..));
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_28;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_35;
      L_28:
        p0.getWidth-D9Ej5fM();
        new BorderStyle(BorderStyles.getWidth-D9Ej5fM(..), ColorStyleKt.getForCurrentTheme(..), 0);
        p1.o0(new BorderStyle(..));
      L_35:
        p1.q(0);
        p1.q(0);
        return new BorderStyle(..);
    }

    public static final Result toBorderStyles(Border p0, Map p1) {
        p0.getClass();
        p1.getClass();
        p0.getColor();
        ColorStyleKt.toColorStyles(Border.getColor(..), p1);
        if (if-eqz(Border.getColor(..))) goto L_2b;
        ColorStyleKt.toColorStyles(..).getValue();
        p0.getWidth();
        new BorderStyles(p0, Result$Success.getValue(..), 0);
        new Result$Success(new BorderStyles(..));
        return new Result$Success(..);
      L_2b:
        if (if-eqz(new Result$Success(..))) goto L_30;
        return Result$Success.getValue(..);
      L_30:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BorderStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BorderStyles {
    public static final int $stable;
    private final ColorStyles colors;
    private final float width;

    private BorderStyles(float p0, ColorStyles p1) {
        p1.getClass();
        new Object();
        width = p0;
        colors = p1;
        return;
    }

    public BorderStyles(float p0, ColorStyles p1, DefaultConstructorMarker p2) {
        new BorderStyles(p0, p1);
        return;
    }

    public static BorderStyles copy-D5KLDUw$default(BorderStyles p0, float p1, ColorStyles p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy-D5KLDUw(width, colors);
        return BorderStyles.copy-D5KLDUw(..);
    }

    public final float component1-D9Ej5fM() {
        return width;
    }

    public final ColorStyles component2() {
        return colors;
    }

    public final BorderStyles copy-D5KLDUw(float p0, ColorStyles p1) {
        p1.getClass();
        new BorderStyles(p0, p1, 0);
        return new BorderStyles(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        bf1.d(width, width);
        if (if-nez(bf1.d(..))) goto L_15;
      L_15:
        Intrinsics.c(colors, colors);
        if (if-nez(Intrinsics.c(..))) goto L_21;
      L_1f:
        return 0;
      L_21:
        return 1;
    }

    public final ColorStyles getColors() {
        return colors;
    }

    public final float getWidth-D9Ej5fM() {
        return width;
    }

    public int hashCode() {
        Float.hashCode(width);
        colors.hashCode();
        return ColorStyles.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BorderStyles(width=");
        g.q(width, new StringBuilder(..), ", colors=");
        new StringBuilder(..).append(colors);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class ColorStyle {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ColorStyleKt {
    private static final float PERCENT_SCALE = 100.0f;

    private static final void LinearGradient_Preview_Rectangle(yo0 p0, int p1) {
        p0.g0(-2011369738);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.l(xu3.d, 300.0f, 100.0f);
        Float.valueOf(0);
        wk0.a(wk0.j, v3);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(0.5f);
        wk0.a(wk0.g, v5);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.i, v6);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 45.0f, 0, 4, 0);
        nx3.p(b.l(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.a(nx3.p(..), p0, 0);
      L_66:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_73;
        new ColorStyleKt$LinearGradient_Preview_Rectangle$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Rectangle$1(..);
      L_73:
        return;
    }

    private static final void LinearGradient_Preview_Rectangle_OrangeCyan(yo0 p0, int p1) {
        p0.g0(-123893266);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.l(xu3.d, 300.0f, 55.0f);
        Float.valueOf(1058642330);
        dd0.e(255, 165, 0);
        wk0.a(dd0.e(..), 165);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.k, v6);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 135.0f, 0, 4, 0);
        nx3.p(b.l(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.a(nx3.p(..), p0, 0);
      L_5d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_6a;
        new ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1(..);
      L_6a:
        return;
    }

    private static final void LinearGradient_Preview_Rectangle_RedBlue(yo0 p0, int p1) {
        p0.g0(1224320034);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.l(xu3.d, 300.0f, 55.0f);
        Float.valueOf(0);
        wk0.a(wk0.g, v3);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.i, v5);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 45.0f, 0, 4, 0);
        nx3.p(b.l(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.a(nx3.p(..), p0, 0);
      L_55:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_62;
        new ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1(..);
      L_62:
        return;
    }

    private static final void LinearGradient_Preview_Rectangle_Template014Button(yo0 p0, int p1) {
        p0.g0(1429933954);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.l(xu3.d, 300.0f, 55.0f);
        Float.valueOf(0);
        dd0.e(1, 1, 87);
        wk0.a(dd0.e(..), 1);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1055622431);
        dd0.e(35, 35, 151);
        wk0.a(dd0.e(..), v5);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        dd0.e(221, 2, 92);
        wk0.a(dd0.e(..), 221);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 8.0f, 0, 4, 0);
        f95.a();
        nx3.p(b.l(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), f95.a(..), 4);
        x40.a(nx3.p(..), p0, 0);
      L_7c:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_89;
        new ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1(..);
      L_89:
        return;
    }

    private static final void LinearGradient_Preview_Square(yo0 p0, int p1) {
        p0.g0(1721100010);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 200.0f);
        Float.valueOf(0);
        wk0.a(wk0.j, v3);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(0.5f);
        wk0.a(wk0.g, v5);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.i, v6);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 45.0f, 0, 4, 0);
        nx3.p(b.k(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.a(nx3.p(..), p0, 0);
      L_64:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_71;
        new ColorStyleKt$LinearGradient_Preview_Square$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Square$1(..);
      L_71:
        return;
    }

    private static final void LinearGradient_Preview_Square_BluePink(yo0 p0, int p1) {
        p0.g0(1487537977);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        b.k(xu3.d, 100.0f);
        Float.valueOf(0);
        wk0.a(wk0.i, v3);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        dd0.e(255, 192, 203);
        wk0.a(dd0.e(..), 255);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), 70.0f, 0, 4, 0);
        nx3.p(b.k(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.a(nx3.p(..), p0, 0);
      L_5b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_68;
        new ColorStyleKt$LinearGradient_Preview_Square_BluePink$1(p1);
        d = new ColorStyleKt$LinearGradient_Preview_Square_BluePink$1(..);
      L_68:
        return;
    }

    private static final void LinearGradient_Preview_SquaresDegrees(float p0, yo0 p1, int p2) {
        p1.g0(-1866931670);
        if (if-nez(-1866931670)) goto L_1f;
        p1.c(p0);
        if (if-eqz(gp0.c(..))) goto L_1c;
      L_1c:
      L_1d:
      L_1f:
      L_20:
        if (if-ne(p2, 2)) goto L_30;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2b;
      L_2b:
        p1.Y();
      L_30:
        b.k(xu3.d, 100.0f);
        Float.valueOf(0);
        wk0.a(wk0.g, v7);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.f, v9);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Pair.<init>(..), p0, 0, 4, 0);
        nx3.p(b.k(..), ColorStyleKt.relativeLinearGradient-3YTHUZs$default(..), 0, 6);
        x40.d(g26.L, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, nx3.p(..));
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_8c;
        p1.k(d.b);
      L_8c:
        p1.r0();
      L_8f:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        if (if-nez(S)) goto L_ad;
        p1.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_b0;
      L_ad:
        g.s(np3.F(..), p1, np3.F(..), d.j);
      L_b0:
        ha4.z(p1, b.d(..), d.d);
        new StringBuilder();
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append("deg");
        new StringBuilder(..).toString();
        h76.b(StringBuilder.toString(..), 0, 0L, np3.F(..), 0L, Integer.valueOf(..), 0, 0L, v10, 0, 0L, v13, 0, 0, 0, 0);
        p1.q(1);
      L_ee:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_fb;
        new ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2(p0, p2);
        d = new ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2(..);
      L_fb:
        return;
    }

    private static final void RadialGradient_Preview(yo0 p0, int p1) {
        p0.g0(1776704032);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_16:
        b.l(xu3.d, 300.0f, 100.0f);
        Float.valueOf(0);
        wk0.a(wk0.g, v3);
        new Pair(Float.valueOf(..), wk0.a(..));
        Float.valueOf(1.0f);
        wk0.a(wk0.f, v5);
        new Pair(Float.valueOf(..), wk0.a(..));
        ColorStyleKt.radialGradient-P_Vx-Ks$default(Pair.<init>(..), 0L, v7, 0, 0, 14, 0);
        nx3.p(b.l(..), ColorStyleKt.radialGradient-P_Vx-Ks$default(..), 0, 6);
        x40.d(g26.L, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.p(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_7b;
        p0.k(d.b);
      L_7b:
        p0.r0();
      L_7e:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_9c;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_9f;
      L_9c:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_9f:
        ha4.z(p0, b.d(..), d.d);
        p0.q(1);
      L_a8:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_b5;
        new ColorStyleKt$RadialGradient_Preview$2(p1);
        d = new ColorStyleKt$RadialGradient_Preview$2(..);
      L_b5:
        return;
    }

    public static final void access$LinearGradient_Preview_Rectangle(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Rectangle(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_Rectangle_OrangeCyan(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Rectangle_OrangeCyan(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_Rectangle_RedBlue(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Rectangle_RedBlue(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_Rectangle_Template014Button(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Rectangle_Template014Button(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_Square(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Square(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_Square_BluePink(yo0 p0, int p1) {
        ColorStyleKt.LinearGradient_Preview_Square_BluePink(p0, p1);
        return;
    }

    public static final void access$LinearGradient_Preview_SquaresDegrees(float p0, yo0 p1, int p2) {
        ColorStyleKt.LinearGradient_Preview_SquaresDegrees(p0, p1, p2);
        return;
    }

    public static final void access$RadialGradient_Preview(yo0 p0, int p1) {
        ColorStyleKt.RadialGradient_Preview(p0, p1);
        return;
    }

    public static final ColorStyle getForCurrentTheme(ColorStyles p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(-375069960);
        ls2.z(p1);
        if (if-eqz(ls2.z(..))) goto L_17;
        p0.getDark();
        if (if-nez(ColorStyles.getDark(..))) goto L_1b;
      L_17:
        p0.getLight();
      L_1b:
        p1.q(0);
        return ColorStyles.getLight(..);
    }

    private static final GradientBrush radialGradient-P_Vx-Ks(Pair[] p0, long p1, float p2, int p3) {
        Arrays.copyOf(p0, v1);
        new RadialGradient(Arrays.copyOf(..), p1, v3, p2, p3, 0);
        return new RadialGradient(..);
    }

    public static GradientBrush radialGradient-P_Vx-Ks$default(Pair[] p0, long p1, float p2, int p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_9;
      L_9:
        if (if-eqz(p5)) goto L_f;
      L_f:
        if (if-eqz(p4)) goto L_14;
      L_14:
        ColorStyleKt.radialGradient-P_Vx-Ks(p0, 0x7fc000007fc00000L, v2, 0x7f800000, 0);
        return ColorStyleKt.radialGradient-P_Vx-Ks(..);
    }

    private static final GradientBrush relativeLinearGradient-3YTHUZs(Pair[] p0, float p1, int p2) {
        new ArrayList(v0);
      L_8:
        if (if-ge(0, v0)) goto L_1c;
        wk0.a(a, v5);
        new ArrayList(..).add(wk0.a(..));
      L_1c:
        new ArrayList(v0);
      L_22:
        if (if-ge(0, v0)) goto L_38;
        d.floatValue();
        Float.valueOf(Number.floatValue(..));
        new ArrayList(..).add(Float.valueOf(..));
      L_38:
        new RelativeLinearGradient(new ArrayList(..), new ArrayList(..), p1, p2, 0);
        return new RelativeLinearGradient(..);
    }

    public static GradientBrush relativeLinearGradient-3YTHUZs$default(Pair[] p0, float p1, int p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        ColorStyleKt.relativeLinearGradient-3YTHUZs(p0, p1, 0);
        return ColorStyleKt.relativeLinearGradient-3YTHUZs(..);
    }

    private static final Pair[] toColorStops(List p0) {
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b;
        Iterable.iterator(..).next();
        Iterator.next(..).getPercent();
        Float.valueOf(ColorInfo$Gradient$Point.getPercent(..));
        Iterator.next(..).getColor();
        dd0.d(ColorInfo$Gradient$Point.getColor(..));
        wk0.a(dd0.d(..), v4);
        new Pair(Float.valueOf(..), wk0.a(..));
        new ArrayList(..).add(new Pair(..));
      L_3b:
        new ArrayList(..).toArray(0);
        return Collection.toArray(..);
    }

    public static final ColorStyle toColorStyle(ColorInfo$Gradient p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_24;
        p0.getPoints();
        ColorStyleKt.toColorStops(ColorInfo$Gradient$Linear.getPoints(..));
        Arrays.copyOf(ColorStyleKt.toColorStops(..), v2);
        p0.getDegrees();
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Arrays.copyOf(..), ColorInfo$Gradient$Linear.getDegrees(..), 0, 4, 0);
      L_24:
        if (if-eqz(Arrays.copyOf(..))) goto L_4e;
        ColorInfo$Gradient$Radial.getPoints();
        ColorStyleKt.toColorStops(ColorInfo$Gradient$Radial.getPoints(..));
        Arrays.copyOf(ColorStyleKt.toColorStops(..), Arrays.copyOf(..));
        ColorStyleKt.radialGradient-P_Vx-Ks$default(Arrays.copyOf(..), 0L, 0, 0, 0, 14, 0);
      L_45:
        ColorStyle$Gradient.constructor-impl(ColorStyleKt.radialGradient-P_Vx-Ks$default(..));
        ColorStyle$Gradient.box-impl(ColorStyle$Gradient.constructor-impl(..));
        return ColorStyle$Gradient.box-impl(..);
      L_4e:
        ra0.d();
        return 0L;
    }

    public static final Result toColorStyle(ColorInfo p0, Map p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_6b;
        p0.getValue-671NwFM();
        ColorAlias.box-impl(ColorInfo$Alias.getValue-671NwFM(..));
        p1.get(ColorAlias.box-impl(..));
        if (if-eqz(Map.get(..))) goto L_2d;
        if (if-eqz(p2)) goto L_24;
      L_1f:
        Map.get(..).getLight();
      L_24:
        ColorScheme.getLight(..).getDark();
        if (if-nez(ColorScheme.getDark(..))) goto L_2b;
      L_2b:
      L_2d:
      L_2e:
        if (if-eqz(ColorScheme.getDark(..))) goto L_34;
      L_34:
      L_36:
        if (if-eqz(1)) goto L_3d;
        ColorStyleKt.toColorStyle(0, p1, p2);
        return ColorStyleKt.toColorStyle(..);
      L_3d:
        if (if-eqz(p1)) goto L_56;
        ColorStyleKt.toColorStyle(..).getValue-671NwFM();
        0.getValue-671NwFM();
        new PaywallValidationError$AliasedColorIsAlias(ColorInfo$Alias.getValue-671NwFM(..), ColorInfo$Alias.getValue-671NwFM(..), 0);
        new Result$Error(new PaywallValidationError$AliasedColorIsAlias(..));
        return new Result$Error(..);
      L_56:
        if (if-nez(ColorInfo$Alias.getValue-671NwFM(..))) goto L_67;
        ColorInfo$Alias.getValue-671NwFM(..).getValue-671NwFM();
        new PaywallValidationError$MissingColorAlias(ColorInfo$Alias.getValue-671NwFM(..), 0);
        new Result$Error(new PaywallValidationError$MissingColorAlias(..));
        return new Result$Error(..);
      L_67:
        ra0.d();
        return 0;
      L_6b:
        if (if-eqz(new Result$Error(..))) goto L_87;
        ColorInfo$Alias.getValue-671NwFM(..).getValue();
        dd0.d(ColorInfo$Hex.getValue(..));
        ColorStyle$Solid.constructor-impl(dd0.d(..), 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new Result$Success(ColorStyle$Solid.box-impl(..));
        return new Result$Success(..);
      L_87:
        if (if-eqz(new Result$Success(..))) goto L_de;
        if (if-eqz(new PaywallValidationError$MissingColorAlias(..))) goto L_ad;
        ColorStyle$Solid.box-impl(..).getPoints();
        ColorStyleKt.toColorStops(ColorInfo$Gradient$Linear.getPoints(..));
        Arrays.copyOf(ColorStyleKt.toColorStops(..), ColorStyle$Solid.constructor-impl(..));
        ColorStyle$Solid.box-impl(..).getDegrees();
        ColorStyleKt.relativeLinearGradient-3YTHUZs$default(Arrays.copyOf(..), ColorInfo$Gradient$Linear.getDegrees(..), 0, 4, 0);
      L_ad:
        if (if-eqz(Arrays.copyOf(..))) goto L_da;
        ColorInfo$Gradient$Radial.getPoints();
        ColorStyleKt.toColorStops(ColorInfo$Gradient$Radial.getPoints(..));
        Arrays.copyOf(ColorStyleKt.toColorStops(..), Arrays.copyOf(..));
        ColorStyleKt.radialGradient-P_Vx-Ks$default(Arrays.copyOf(..), 0L, 4, 0, 0, 14, 0);
      L_ce:
        ColorStyle$Gradient.constructor-impl(ColorStyleKt.radialGradient-P_Vx-Ks$default(..));
        ColorStyle$Gradient.box-impl(ColorStyle$Gradient.constructor-impl(..));
        new Result$Success(ColorStyle$Gradient.box-impl(..));
        return new Result$Success(..);
      L_da:
        ra0.d();
        return 0L;
      L_de:
        ra0.d();
        return 0L;
    }

    public static final Result toColorStyles(ColorScheme p0, Map p1) {
        p0.getClass();
        p1.getClass();
        p0.getLight();
        ColorStyleKt.toColorStyle(ColorScheme.getLight(..), p1, 1);
        if (if-eqz(v2)) goto L_16;
      L_16:
        if (if-eqz(v2)) goto L_c7;
        ColorStyleKt.toColorStyle(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), v2);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_2e:
        p0.getDark();
        if (if-eqz(ColorScheme.getDark(..))) goto L_39;
        ColorStyleKt.toColorStyle(ColorScheme.getDark(..), p1, 0);
      L_39:
      L_3a:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(p1)) goto L_43;
      L_43:
        if (if-eqz(p1)) goto L_c3;
        ResultKt.orSuccessfullyNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), p1);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_5b:
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_90;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_90:
        new Result$Error(..).getValue();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new ColorStyles(Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(new ColorStyles(..));
        return new Result$Success(..);
      L_c3:
        ra0.d();
        return Result$Success.getValue(..);
      L_c7:
        ra0.d();
        return Result$Success.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ColorStyles {
    public static final int $stable;
    private final ColorStyle dark;
    private final ColorStyle light;

    public ColorStyles(ColorStyle p0, ColorStyle p1) {
        p0.getClass();
        new Object();
        light = p0;
        dark = p1;
        return;
    }

    public ColorStyles(ColorStyle p0, ColorStyle p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ColorStyles(p0, 0);
        return;
    }

    public static ColorStyles copy$default(ColorStyles p0, ColorStyle p1, ColorStyle p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(light, dark);
        return ColorStyles.copy(..);
    }

    public final ColorStyle component1() {
        return light;
    }

    public final ColorStyle component2() {
        return dark;
    }

    public final ColorStyles copy(ColorStyle p0, ColorStyle p1) {
        p0.getClass();
        new ColorStyles(p0, p1);
        return new ColorStyles(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(light, light);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(dark, dark);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final ColorStyle getDark() {
        return dark;
    }

    public final ColorStyle getLight() {
        return light;
    }

    public int hashCode() {
        light.hashCode();
        if (if-nez(dark)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ColorStyles(light=");
        new StringBuilder(..).append(light);
        new StringBuilder(..).append(", dark=");
        new StringBuilder(..).append(dark);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.DegreesProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class DegreesProvider {
    private final Sequence values;

    public DegreesProvider() {
        new Object();
        Float.valueOf(0);
        Float.valueOf(90.0f);
        Float.valueOf(180.0f);
        Float.valueOf(-90.0f);
        yp.r(v0);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FileTypefaceLoader
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class FileTypefaceLoader {
    public abstract Typeface load(File p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class FontSpec {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpecKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpecKt {
    private static final x82 GoogleFontsProvider;

    static <clinit>() {
        new x82(R$array.com_google_android_gms_fonts_certs, "com.google.android.gms.fonts", "com.google.android.gms");
        GoogleFontsProvider = new x82(..);
        return;
    }

    private static final FontSpec determineFontSpec(ResourceProvider p0, UiConfig$AppConfig$FontsConfig p1, Map p2, Map p3) {
        p1.getAndroid();
        if (if-eqz(v0)) goto L_14;
        UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts.getValue();
        new FontSpec$Google(UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts.getValue(..));
        return new FontSpec$Google(..);
      L_14:
        if (if-eqz(v0)) goto L_71;
        FontSpecKt.getGenericFontSpec(UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts.getValue(..));
        if (if-eqz(FontSpecKt.getGenericFontSpec(..))) goto L_22;
        return FontSpecKt.getGenericFontSpec(..);
      L_22:
        UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..))) goto L_41;
        UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily();
        p2.get(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..));
        if (if-eqz(Map.get(..))) goto L_36;
      L_34:
      L_36:
        UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily();
        p3.get(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..));
      L_41:
        if (if-nez(Map.get(..))) goto L_70;
        FontSpecKt.getDownloadedFontSpec(new FontSpec$Google(..), UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts.getValue(..));
        if (if-eqz(FontSpecKt.getDownloadedFontSpec(..))) goto L_4a;
        return FontSpecKt.getDownloadedFontSpec(..);
      L_4a:
        UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue();
        new FontSpec$System(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder("Could not find a font resource named `");
        UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue();
        new StringBuilder(..).append(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        new StringBuilder(..).append("`. Assuming it's an OEM system font. If it isn't, make sure the font exists in the `res/font` folder. See for more info: https://developer.android.com/develop/ui/views/text-and-emoji/fonts-in-xml");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return new FontSpec$System(..);
      L_70:
        return Map.get(..);
      L_71:
        ra0.d();
        return Map.get(..);
    }

    public static final Map determineFontSpecs(Map p0, ResourceProvider p1) {
        p0.getClass();
        p1.getClass();
        p0.values();
        CollectionsKt.q0(Map.values(..));
        new ArrayList();
        CollectionsKt.q0(..).iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Iterable.iterator(..).next();
        Iterator.next(..).getAndroid();
        if (if-eqz(v4)) goto L_33;
      L_33:
      L_34:
        if (if-eqz(0)) goto L_41;
        0.getFamily();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..))) goto L_41;
        new Pair(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getFamily(..), 0);
      L_41:
        if (if-eqz(new Pair(..))) goto L_1b;
        new ArrayList(..).add(new Pair(..));
      L_47:
        new LinkedHashMap();
        new ArrayList(..).iterator();
      L_50:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_78;
        Iterable.iterator(..).next();
        new LinkedHashMap(..).get(d);
        if (if-nez(Map.get(..))) goto L_6e;
        new ArrayList();
        new LinkedHashMap(..).put(d, new ArrayList(..));
      L_6e:
        new ArrayList(..).add(e);
      L_78:
        new ArrayList();
        new LinkedHashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_85:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b0;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        FontSpecKt.toFontSpecResource(Map$Entry.getValue(..), p1);
        if (if-eqz(FontSpecKt.toFontSpecResource(..))) goto L_a9;
        new Pair(Map$Entry.getKey(..), FontSpecKt.toFontSpecResource(..));
      L_a9:
      L_aa:
        if (if-eqz(new Pair(..))) goto L_85;
        new ArrayList(..).add(new Pair(..));
      L_b0:
        ok0.p(new ArrayList(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_bf;
      L_bf:
        new LinkedHashMap(16);
        new ArrayList(..).iterator();
      L_c8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e0;
        Iterable.iterator(..).next();
        new LinkedHashMap(..).put(d, e);
      L_e0:
        new LinkedHashMap();
        new LinkedHashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_ed:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_10f;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        new LinkedHashMap(..).containsKey(Map$Entry.getKey(..));
        if (if-nez(Map.containsKey(..))) goto L_ed;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_10f:
        new ArrayList();
        new LinkedHashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_11c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_147;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        FontSpecKt.toFontSpecAsset(Map$Entry.getValue(..), p1);
        if (if-eqz(FontSpecKt.toFontSpecAsset(..))) goto L_140;
        new Pair(Map$Entry.getKey(..), FontSpecKt.toFontSpecAsset(..));
      L_140:
      L_141:
        if (if-eqz(new Pair(..))) goto L_11c;
        new ArrayList(..).add(new Pair(..));
      L_147:
        ok0.p(new ArrayList(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_152;
      L_152:
        new LinkedHashMap(16);
        new ArrayList(..).iterator();
      L_15b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_173;
        Iterable.iterator(..).next();
        new LinkedHashMap(..).put(d, e);
      L_173:
        p0.values();
        CollectionsKt.q0(Map.values(..));
        ok0.p(CollectionsKt.q0(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_18c;
      L_18c:
      L_18d:
        new LinkedHashMap(um3.a(..));
        CollectionsKt.q0(..).iterator();
      L_194:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1a9;
        Iterable.iterator(..).next();
        FontSpecKt.determineFontSpec(p1, Iterator.next(..), new LinkedHashMap(..), new LinkedHashMap(..));
        new LinkedHashMap(..).put(Iterator.next(..), FontSpecKt.determineFontSpec(..));
      L_1a9:
        p0.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_1c0:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e0;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        c.d(new LinkedHashMap(..), Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), c.d(..));
      L_1e0:
        return new LinkedHashMap(..);
    }

    private static final FontSpec$Downloaded getDownloadedFontSpec(ResourceProvider p0, UiConfig$AppConfig$FontsConfig$FontInfo$Name p1) {
        p0.getCachedFontFamilyOrStartDownload(p1);
        if (if-eqz(ResourceProvider.getCachedFontFamilyOrStartDownload(..))) goto L_c;
        new FontSpec$Downloaded(ResourceProvider.getCachedFontFamilyOrStartDownload(..));
        return new FontSpec$Downloaded(..);
      L_c:
        return 0;
    }

    public static final Result getFontSpec-pDyximM(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        FontAlias.box-impl(p1);
        p0.get(FontAlias.box-impl(..));
        if (if-eqz(Map.get(..))) goto L_18;
        new Result$Success(Map.get(..));
        return new Result$Success(..);
      L_18:
        new PaywallValidationError$MissingFontAlias(new Result$Success(..), 0);
        new Result$Error(new PaywallValidationError$MissingFontAlias(..));
        return new Result$Error(..);
    }

    private static final FontSpec$Generic getGenericFontSpec(UiConfig$AppConfig$FontsConfig$FontInfo$Name p0) {
        p0.getValue();
        Intrinsics.c(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..), "sans-serif");
        if (if-eqz(Intrinsics.c(..))) goto L_f;
        return FontSpec$Generic$SansSerif.INSTANCE;
      L_f:
        Intrinsics.c(FontSpec$Generic$SansSerif.INSTANCE, "serif");
        if (if-eqz(Intrinsics.c(..))) goto L_1a;
        return FontSpec$Generic$Serif.INSTANCE;
      L_1a:
        Intrinsics.c(FontSpec$Generic$Serif.INSTANCE, "monospace");
        if (if-eqz(Intrinsics.c(..))) goto L_25;
        return FontSpec$Generic$Monospace.INSTANCE;
      L_25:
        return 0;
    }

    public static final Result recoverFromFontAliasError(Result p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_8;
        return p0;
      L_8:
        if (if-eqz(v0)) goto L_5c;
        p0.getValue();
        if (if-eqz(v0)) goto L_2c;
        Result$Error.getValue(..).getAlias-BejUyPs();
        StringsKt.N(PaywallValidationError$MissingFontAlias.getAlias-BejUyPs(..));
        if (if-eqz(StringsKt.N(..))) goto L_2c;
        new Result$Success(0);
        return new Result$Success(..);
      L_2c:
        if (if-eqz(v0)) goto L_56;
        new StringBuilder("Font named '");
        new Result$Success(..).getAlias-BejUyPs();
        FontAlias.toString-impl(PaywallValidationError$MissingFontAlias.getAlias-BejUyPs(..));
        new StringBuilder(..).append(FontAlias.toString-impl(..));
        new StringBuilder(..).append("' was not found in the font config. Try re-adding it in the Paywall editor.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        new Result$Success(0);
        return new Result$Success(..);
      L_56:
        new Result$Error(new Result$Success(..));
        return new Result$Error(..);
      L_5c:
        ra0.d();
        return 0;
    }

    public static final x02 resolve-RetOiIg(FontSpec p0, b22 p1, int p2) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v0)) goto L_11;
        p0.getFontFamily();
        return FontSpec$Resource.getFontFamily(..);
      L_11:
        if (if-eqz(v0)) goto L_1c;
        FontSpec$Resource.getFontFamily(..).getFontFamily();
        return FontSpec$Asset.getFontFamily(..);
      L_1c:
        if (if-eqz(v0)) goto L_64;
        FontSpec$Asset.getFontFamily(..).getName();
        FontSpec$Google.getName(..).length();
        if (if-lez(String.length(..))) goto L_5e;
        new a22(v6);
        new xd(2, hc2.c0, new a22(..));
        a = FontSpec$Google.getName(..);
        b = FontSpecKt.GoogleFontsProvider;
        c = p1;
        d = p2;
        e = 1;
        VarHandle.storeStoreFence();
        Arrays.asList(FontSpec$Google.getName(..));
        Arrays.asList(..).getClass();
        new c12(Arrays.asList(..));
        return new c12(..);
      L_5e:
        ra0.j("name cannot be empty");
        return new xd(..);
      L_64:
        if (if-eqz(FontSpecKt.GoogleFontsProvider)) goto L_8d;
        "name cannot be empty".equals(FontSpec$Generic$SansSerif.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_73;
        return x02.e;
      L_73:
        x02.e.equals(FontSpec$Generic$Serif.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_7e;
        return x02.i;
      L_7e:
        x02.i.equals(FontSpec$Generic$Monospace.INSTANCE);
        if (if-eqz(Object.equals(..))) goto L_89;
        return x02.v;
      L_89:
        ra0.d();
        return new xd(..);
      L_8d:
        if (if-eqz(FontSpecKt.GoogleFontsProvider)) goto L_f7;
        x02.v.getDownloadedFontFamily();
        DownloadedFontFamily.getFonts();
        DownloadedFontFamily.getFonts(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_a4;
        return x02.d;
      L_a4:
        x02.d.getDownloadedFontFamily();
        DownloadedFontFamily.getFonts();
        ok0.p(DownloadedFontFamily.getFonts(..), 10);
        new ArrayList(ok0.p(..));
        DownloadedFontFamily.getFonts(..).iterator();
      L_bb:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f1;
        Iterable.iterator(..).next();
        Iterator.next(..).getFile();
        DownloadedFont.getFile(..).getPath();
        new File(File.getPath(..));
        Iterator.next(..).getWeight();
        new b22(DownloadedFont.getWeight(..));
        Iterator.next(..).getStyle();
        FontSpecKt.toComposeFontStyle(DownloadedFont.getStyle(..));
        LocalFileFontKt.localFileFont-Ej4NQ78$default(new File(..), new b22(..), FontSpecKt.toComposeFontStyle(..), 0, 8, 0);
        new ArrayList(..).add(LocalFileFontKt.localFileFont-Ej4NQ78$default(..));
      L_f1:
        new c12(new ArrayList(..));
        return new c12(..);
      L_f7:
        if (if-eqz(new File(..))) goto L_135;
        new c12(..).getName();
        FontSpec$System.getName(..).length();
        if (if-lez(String.length(..))) goto L_108;
      L_108:
        mn2.a("name may not be empty");
      L_10d:
        new a22(new b22(..));
        new xd(FontSpecKt.toComposeFontStyle(..), ow2.L, new a22(..));
        a = FontSpec$System.getName(..);
        b = new ArrayList(..);
        c = LocalFileFontKt.localFileFont-Ej4NQ78$default(..);
        VarHandle.storeStoreFence();
        Arrays.asList(FontSpec$System.getName(..));
        Arrays.asList(..).getClass();
        new c12(Arrays.asList(..));
        return new c12(..);
      L_135:
        ra0.d();
        return new xd(..);
    }

    private static final int toComposeFontStyle(FontStyle p0) {
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_14;
        if (if-ne(Enum.ordinal(..), 2)) goto L_f;
        return 1;
      L_f:
        ra0.d();
        return 0;
      L_14:
        return 0;
    }

    private static final List toFontResourceIdAndData(List p0, ResourceProvider p1) {
        new LinkedHashSet();
        new ArrayList();
        p0.iterator();
      L_e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_67;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        new LinkedHashSet(..).contains(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        if (if-eqz(Set.contains(..))) goto L_26;
      L_26:
        Iterator.next(..).getValue();
        p1.getResourceIdentifier(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..), "font");
        Integer.valueOf(ResourceProvider.getResourceIdentifier(..));
        if (if-eqz(ResourceProvider.getResourceIdentifier(..))) goto L_37;
      L_37:
      L_38:
        if (if-eqz(0)) goto L_61;
        Iterator.next(..).getValue();
        new LinkedHashSet(..).add(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        0.intValue();
        Integer.valueOf(Number.intValue(..));
        Iterator.next(..).getWeight();
        Iterator.next(..).getStyle();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..))) goto L_5d;
        FontSpecKt.toComposeFontStyle(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..));
        v12.a(FontSpecKt.toComposeFontStyle(..));
      L_5d:
        new Triple(Integer.valueOf(..), UiConfig$AppConfig$FontsConfig$FontInfo$Name.getWeight(..), v12.a(..));
      L_61:
        if (if-eqz(new Triple(..))) goto L_e;
        new ArrayList(..).add(new Triple(..));
      L_67:
        return new ArrayList(..);
    }

    private static final FontSpec$Asset toFontSpecAsset(List p0, ResourceProvider p1) {
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        new ArrayList(..).add(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
      L_23:
        p1.getAssetFontPaths(new ArrayList(..));
        p1.getAssetManager();
        if (if-eqz(ResourceProvider.getAssetFontPaths(..))) goto L_87;
        if (if-nez(ResourceProvider.getAssetManager(..))) goto L_31;
      L_31:
        new ArrayList();
        p0.iterator();
      L_3a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7c;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        Map.get(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getValue(..));
        if (if-nez(Map.get(..))) goto L_54;
      L_54:
        0.getWeight();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getWeight(..))) goto L_64;
        Number.intValue();
        new b22(Number.intValue(..));
      L_64:
      L_66:
        0.getStyle();
        if (if-eqz(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..))) goto L_71;
        FontSpecKt.toComposeFontStyle(UiConfig$AppConfig$FontsConfig$FontInfo$Name.getStyle(..));
      L_71:
      L_72:
        o40.d(Map.get(..), ResourceProvider.getAssetManager(..), b22.L, 0);
      L_76:
        if (if-eqz(o40.d(..))) goto L_3a;
        new ArrayList(..).add(o40.d(..));
      L_7c:
        new c12(new ArrayList(..));
        new FontSpec$Asset(new c12(..));
        return new FontSpec$Asset(..);
      L_87:
        return 0;
    }

    private static final FontSpec$Resource toFontSpecResource(List p0, ResourceProvider p1) {
        FontSpecKt.toFontResourceIdAndData(p0, p1);
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_c;
        return 0;
      L_c:
        0.size();
        if (if-ne(List.size(..), 1)) goto L_2d;
        CollectionsKt.N(0);
        d.intValue();
        p1.getXmlFontFamily(Number.intValue(..));
        if (if-eqz(ResourceProvider.getXmlFontFamily(..))) goto L_2d;
        new FontSpec$Resource(ResourceProvider.getXmlFontFamily(..));
        return new FontSpec$Resource(..);
      L_2d:
        ok0.p(new FontSpec$Resource(..), 10);
        new ArrayList(ok0.p(..));
        new FontSpec$Resource(..).iterator();
      L_3c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_74;
        Iterable.iterator(..).next();
        d.intValue();
        if (if-eqz(e)) goto L_60;
        e.intValue();
        new b22(Number.intValue(..));
      L_60:
      L_62:
        if (if-eqz(i)) goto L_6b;
      L_6b:
      L_6c:
        dd0.g(Number.intValue(..), b22.L, 0);
        new ArrayList(..).add(dd0.g(..));
      L_74:
        new c12(new ArrayList(..));
        new FontSpec$Resource(new c12(..));
        return new FontSpec$Resource(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.GradientBrush
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class GradientBrush extends ak5 {
    public static final int $stable;

    public GradientBrush() {
        new ak5();
        return;
    }

    public abstract List getColors$revenuecatui_defaultsRelease() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.LocalFileFont
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class LocalFileFont extends xd {
    private final File file;
    private final FileTypefaceLoader fileTypefaceLoader;
    private final int style;
    private final b22 weight;

    private LocalFileFont(File p0, b22 p1, int p2, FileTypefaceLoader p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        dz0.b(p1, p2, v2);
        new xd(0, LocalFileFontTypefaceLoader.INSTANCE, dz0.b(..));
        file = p0;
        weight = p1;
        style = p2;
        fileTypefaceLoader = p3;
        return;
    }

    public LocalFileFont(File p0, b22 p1, int p2, FileTypefaceLoader p3, DefaultConstructorMarker p4) {
        new LocalFileFont(p0, p1, p2, p3);
        return;
    }

    public final File getFile() {
        return file;
    }

    public final FileTypefaceLoader getFileTypefaceLoader() {
        return fileTypefaceLoader;
    }

    public int getStyle-_-LCdwA() {
        return style;
    }

    public b22 getWeight() {
        return weight;
    }

    public String toString() {
        new StringBuilder("LocalFileFont(file=");
        new StringBuilder(..).append(file);
        new StringBuilder(..).append(", weight=");
        LocalFileFont.getWeight();
        new StringBuilder(..).append(LocalFileFont.getWeight(..));
        new StringBuilder(..).append(", style=");
        LocalFileFont.getStyle-_-LCdwA();
        v12.b(LocalFileFont.getStyle-_-LCdwA(..));
        new StringBuilder(..).append(v12.b(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.LocalFileFontKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class LocalFileFontKt {
    private static final FileTypefaceLoader DefaultFileTypefaceLoader;

    static <clinit>() {
        new z92(23);
        DefaultFileTypefaceLoader = new z92(..);
        return;
    }

    private static final Typeface DefaultFileTypefaceLoader$lambda$0(File p0) {
        p0.getClass();
        new Typeface$Builder(p0);
        new Typeface$Builder(..).build();
        return Typeface$Builder.build(..);
    }

    public static Typeface a(File p0) {
        LocalFileFontKt.DefaultFileTypefaceLoader$lambda$0(p0);
        return LocalFileFontKt.DefaultFileTypefaceLoader$lambda$0(..);
    }

    public static final xd localFileFont-Ej4NQ78(File p0, b22 p1, int p2, FileTypefaceLoader p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new LocalFileFont(p0, p1, p2, p3, 0);
        return new LocalFileFont(..);
    }

    public static xd localFileFont-Ej4NQ78$default(File p0, b22 p1, int p2, FileTypefaceLoader p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        LocalFileFontKt.localFileFont-Ej4NQ78(p0, p1, p2, LocalFileFontKt.DefaultFileTypefaceLoader);
        return LocalFileFontKt.localFileFont-Ej4NQ78(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.LocalFileFontTypefaceLoader
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class LocalFileFontTypefaceLoader {
    public static final LocalFileFontTypefaceLoader INSTANCE;

    static <clinit>() {
        new LocalFileFontTypefaceLoader();
        INSTANCE = new LocalFileFontTypefaceLoader(..);
        return;
    }

    private LocalFileFontTypefaceLoader() {
        new Object();
        return;
    }

    private final Typeface fallbackTypeface(LocalFileFont p0, String p1) {
        new StringBuilder("Failed to load downloaded font from ");
        p0.getFile();
        LocalFileFont.getFile(..).getPath();
        new StringBuilder(..).append(File.getPath(..));
        new StringBuilder(..).append(" (");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("). Falling back to default typeface.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        LocalFileFontTypefaceLoader.fallbackTypeface(p0);
        return LocalFileFontTypefaceLoader.fallbackTypeface(..);
    }

    private final Typeface fallbackTypeface(xd p0) {
        p0.getWeight();
        p0.getStyle-_-LCdwA();
        if (if-ne(v02.getStyle-_-LCdwA(..), 1)) goto L_10;
      L_10:
      L_11:
        Typeface.create(Typeface.DEFAULT, d, 0);
        Typeface.create(..).getClass();
        return Typeface.create(..);
    }

    public Object awaitLoad(Context p0, xd p1, nv0 p2) {
        LocalFileFontTypefaceLoader.loadBlocking(p0, p1);
        return LocalFileFontTypefaceLoader.loadBlocking(..);
    }

    public Typeface loadBlocking(Context p0, xd p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p0)) goto L_e;
      L_e:
      L_f:
        if (if-nez(0)) goto L_36;
        new StringBuilder("Expected font to be LocalFileFont, but was ");
        p1.getClass();
        Object.getClass(..).getSimpleName();
        new StringBuilder(..).append(Class.getSimpleName(..));
        new StringBuilder(..).append(". Falling back to default typeface.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.e(StringBuilder.toString(..));
        LocalFileFontTypefaceLoader.fallbackTypeface(p1);
        return LocalFileFontTypefaceLoader.fallbackTypeface(..);
      L_36:
        Logger.INSTANCE.getFileTypefaceLoader();
        Logger.INSTANCE.getFile();
        FileTypefaceLoader.load(LocalFileFont.getFile(..));
        if (if-nez(FileTypefaceLoader.load(..))) goto L_4d;
        LocalFileFontTypefaceLoader.fallbackTypeface(Logger.INSTANCE, "loader returned null");
        return LocalFileFontTypefaceLoader.fallbackTypeface(..);
      L_4d:
        return "loader returned null";
      L_4e:
        "loader returned null".getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_5c;
        "loader returned null".getClass();
        Object.getClass(..).getSimpleName();
      L_5c:
        LocalFileFontTypefaceLoader.fallbackTypeface(Logger.INSTANCE, Class.getSimpleName(..));
        return LocalFileFontTypefaceLoader.fallbackTypeface(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.RadialGradient
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class RadialGradient extends GradientBrush {
    private final long center;
    private final Pair[] colorStopsArray;
    private final List colors;
    private final float radius;
    private final int tileMode;

    private RadialGradient(Pair[] p0, long p1, float p2, int p3) {
        p0.getClass();
        new GradientBrush();
        center = p1;
        radius = p2;
        tileMode = p3;
        colorStopsArray = p0;
        new ArrayList(v5);
      L_16:
        if (if-ge(0, v5)) goto L_2a;
        wk0.a(a, v1);
        new ArrayList(..).add(wk0.a(..));
      L_2a:
        colors = new ArrayList(..);
        return;
    }

    public RadialGradient(Pair[] p0, long p1, float p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_9;
      L_9:
        if (if-eqz(0x7fc000007fc00000L)) goto L_10;
      L_10:
        if (if-eqz(0x7fc000007fc00000L)) goto L_16;
      L_16:
        new RadialGradient(p0, 0x7fc000007fc00000L, v3, 0x7f800000, 0, 0);
        return;
    }

    public RadialGradient(Pair[] p0, long p1, float p2, int p3, DefaultConstructorMarker p4) {
        new RadialGradient(p0, p1, v3, p2, p3);
        return;
    }

    public Shader createShader-uvyYCjk(long p0) {
        if (if-nez(0x7f800000)) goto L_17;
        cn5.e(p0, v11);
        cn5.c(p0, v11);
        Math.max(cn5.e(..), cn5.c(..));
      L_17:
        f54.c(center, 2.0f, 0x7fc000007fc00000L, v3);
        if (if-eqz(f54.c(..))) goto L_2a;
        vb4.A(p0, v11);
      L_2a:
      L_2c:
        new ArrayList(0x7fc000007fc00000L);
      L_37:
        if (if-ge(0, 0x7fc000007fc00000L)) goto L_4b;
        wk0.a(a, v7);
        new ArrayList(..).add(wk0.a(..));
      L_4b:
        new ArrayList(0);
      L_55:
        if (if-ge(0, 0)) goto L_6b;
        d.floatValue();
        Float.valueOf(Number.floatValue(..));
        new ArrayList(..).add(Float.valueOf(..));
      L_6b:
        ls2.Q(new ArrayList(..), new ArrayList(..));
        Float.intBitsToFloat(32);
        Float.intBitsToFloat(center);
        new ArrayList(..).size();
      L_8f:
        if (if-ge(0, ArrayList.size(..))) goto L_a2;
        new ArrayList(..).get(0);
        dd0.i0(a, v8);
      L_a2:
        ls2.B(new ArrayList(..), new ArrayList(..));
        vy4.F(tileMode);
        new RadialGradient(Float.intBitsToFloat(..), Float.intBitsToFloat(..), Math.max(..), Float.intBitsToFloat(..), ls2.B(..), vy4.F(..));
        return new RadialGradient(..);
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_2a;
        Arrays.equals(colorStopsArray, colorStopsArray);
        if (if-eqz(Arrays.equals(..))) goto L_2a;
        f54.c(center, colorStopsArray, center, v3);
        if (if-eqz(f54.c(..))) goto L_2a;
        if (if-nez(radius)) goto L_2a;
        if (if-ne(tileMode, tileMode)) goto L_2a;
        return 1;
      L_2a:
        return 0;
    }

    public List getColors$revenuecatui_defaultsRelease() {
        return colors;
    }

    public int hashCode() {
        Arrays.hashCode(colorStopsArray);
        Long.hashCode(center, v2);
        Float.hashCode(radius);
        Integer.hashCode(tileMode);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RadialGradient(colorStops=");
        Arrays.toString(colorStopsArray);
        Arrays.toString(..).getClass();
        new StringBuilder(..).append(Arrays.toString(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.RelativeLinearGradient
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class RelativeLinearGradient extends GradientBrush {
    private final List colors;
    private final float degrees;
    private final float radians;
    private final List stops;
    private final int tileMode;

    private RelativeLinearGradient(List p0, List p1, float p2, int p3) {
        p0.getClass();
        new GradientBrush();
        colors = p0;
        stops = p1;
        tileMode = p3;
        degrees = 90.0f;
        Math.toRadians(90.0f, 360.0f);
        radians = Math.toRadians(..);
        return;
    }

    public RelativeLinearGradient(List p0, List p1, float p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(0)) goto L_b;
      L_b:
        new RelativeLinearGradient(p0, 0, p2, 0, 0);
        return;
    }

    public RelativeLinearGradient(List p0, List p1, float p2, int p3, DefaultConstructorMarker p4) {
        new RelativeLinearGradient(p0, p1, p2, p3);
        return;
    }

    public Shader createShader-uvyYCjk(long p0) {
        cn5.e(p0, v15);
        Math.pow(cn5.e(..), v1, Color(0x40000000), v3);
        cn5.c(p0, v15);
        Math.pow(v4, v5, Color(0x40000000), v3);
        Math.sqrt(Math.pow(..), Math.pow(..));
        cn5.e(p0, v15);
        Math.acos(cn5.e(..), Color(0x40000000));
        if (if-lez(90.0f)) goto L_36;
        if (if-ltz(180.0f)) goto L_42;
      L_36:
        if (if-lez(270.0f)) goto L_4a;
        if (if-gez(degrees)) goto L_4a;
      L_42:
      L_48:
      L_4a:
      L_4d:
        Math.cos(Math.acos(..), radians);
        Math.abs(Math.cos(..));
        Math.cos(radians, radians);
        Math.sin(radians, radians);
        vb4.A(p0, v15);
        nx3.l(v4, Math.abs(..));
        f54.i(vb4.A(..), radians, nx3.l(..), v5);
        vb4.A(p0, v15);
        nx3.l(Math.cos(..), Math.abs(..));
        f54.i(vb4.A(..), v15, nx3.l(..), Math.cos(..));
        RelativeLinearGradient.getColors$revenuecatui_defaultsRelease();
        nf4.a(f54.i(..), v7, f54.i(..), v9, RelativeLinearGradient.getColors$revenuecatui_defaultsRelease(..), stops, tileMode);
        return nf4.a(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(colors, colors);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stops, stops);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-ne(tileMode, tileMode)) goto L_29;
        return 1;
      L_29:
        return 0;
    }

    public List getColors$revenuecatui_defaultsRelease() {
        return colors;
    }

    public int hashCode() {
        colors.hashCode();
        if (if-nez(stops)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        Integer.hashCode(tileMode);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RelativeLinearGradient(colors=");
        new StringBuilder(..).append(colors);
        new StringBuilder(..).append(", stops=");
        new StringBuilder(..).append(stops);
        new StringBuilder(..).append(", tileMode=");
        lb4.J(tileMode);
        new StringBuilder(..).append(lb4.J(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ShadowStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ShadowStyle {
    public static final int $stable;
    private final ColorStyle color;
    private final float radius;
    private final float x;
    private final float y;

    private ShadowStyle(ColorStyle p0, float p1, float p2, float p3) {
        p0.getClass();
        new Object();
        color = p0;
        radius = p1;
        x = p2;
        y = p3;
        return;
    }

    public ShadowStyle(ColorStyle p0, float p1, float p2, float p3, DefaultConstructorMarker p4) {
        new ShadowStyle(p0, p1, p2, p3);
        return;
    }

    public static ShadowStyle copy-qQh39rQ$default(ShadowStyle p0, ColorStyle p1, float p2, float p3, float p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy-qQh39rQ(color, radius, x, y);
        return ShadowStyle.copy-qQh39rQ(..);
    }

    public final ColorStyle component1() {
        return color;
    }

    public final float component2-D9Ej5fM() {
        return radius;
    }

    public final float component3-D9Ej5fM() {
        return x;
    }

    public final float component4-D9Ej5fM() {
        return y;
    }

    public final ShadowStyle copy-qQh39rQ(ColorStyle p0, float p1, float p2, float p3) {
        p0.getClass();
        new ShadowStyle(p0, p1, p2, p3, 0);
        return new ShadowStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_15;
      L_15:
        bf1.d(radius, radius);
        if (if-nez(bf1.d(..))) goto L_20;
      L_20:
        bf1.d(x, x);
        if (if-nez(bf1.d(..))) goto L_2b;
      L_2b:
        bf1.d(y, y);
        if (if-nez(bf1.d(..))) goto L_37;
      L_35:
        return 0;
      L_37:
        return 1;
    }

    public final ColorStyle getColor() {
        return color;
    }

    public final float getRadius-D9Ej5fM() {
        return radius;
    }

    public final float getX-D9Ej5fM() {
        return x;
    }

    public final float getY-D9Ej5fM() {
        return y;
    }

    public int hashCode() {
        color.hashCode();
        db0.a(Object.hashCode(..), 31, radius);
        db0.a(db0.a(..), 31, x);
        Float.hashCode(y);
        return Float.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ShadowStyle(color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", radius=");
        g.q(radius, new StringBuilder(..), ", x=");
        g.q(x, new StringBuilder(..), ", y=");
        bf1.e(y);
        new StringBuilder(..).append(bf1.e(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ShadowStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ShadowStyleKt {
    public static final ShadowStyle rememberShadowStyle(ShadowStyles p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(1695935038);
        p0.getColors();
        ColorStyleKt.getForCurrentTheme(ShadowStyles.getColors(..), p1, 0);
        p1.e0(-634727445);
        p1.f(ColorStyleKt.getForCurrentTheme(..));
        p1.Q();
        if (if-nez(gp0.f(..))) goto L_28;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3d;
      L_28:
        p0.getRadius-D9Ej5fM();
        p0.getX-D9Ej5fM();
        p0.getY-D9Ej5fM();
        new ShadowStyle(ColorStyleKt.getForCurrentTheme(..), ShadowStyles.getRadius-D9Ej5fM(..), ShadowStyles.getX-D9Ej5fM(..), ShadowStyles.getY-D9Ej5fM(..), 0);
        p1.o0(new ShadowStyle(..));
      L_3d:
        p1.q(0);
        p1.q(0);
        return new ShadowStyle(..);
    }

    public static final Result toShadowStyles(Shadow p0, Map p1) {
        p0.getClass();
        p1.getClass();
        p0.getColor();
        ColorStyleKt.toColorStyles(Shadow.getColor(..), p1);
        if (if-eqz(Shadow.getColor(..))) goto L_36;
        ColorStyleKt.toColorStyles(..).getValue();
        p0.getRadius();
        p0.getX();
        p0.getY();
        new ShadowStyles(Result$Success.getValue(..), Shadow.getRadius(..), Shadow.getX(..), v4, 0);
        new Result$Success(new ShadowStyles(..));
        return new Result$Success(..);
      L_36:
        if (if-eqz(new Result$Success(..))) goto L_3b;
        return Result$Success.getValue(..);
      L_3b:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ShadowStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ShadowStyles {
    public static final int $stable;
    private final ColorStyles colors;
    private final float radius;
    private final float x;
    private final float y;

    private ShadowStyles(ColorStyles p0, float p1, float p2, float p3) {
        p0.getClass();
        new Object();
        colors = p0;
        radius = p1;
        x = p2;
        y = p3;
        return;
    }

    public ShadowStyles(ColorStyles p0, float p1, float p2, float p3, DefaultConstructorMarker p4) {
        new ShadowStyles(p0, p1, p2, p3);
        return;
    }

    public static ShadowStyles copy-qQh39rQ$default(ShadowStyles p0, ColorStyles p1, float p2, float p3, float p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy-qQh39rQ(colors, radius, x, y);
        return ShadowStyles.copy-qQh39rQ(..);
    }

    public final ColorStyles component1() {
        return colors;
    }

    public final float component2-D9Ej5fM() {
        return radius;
    }

    public final float component3-D9Ej5fM() {
        return x;
    }

    public final float component4-D9Ej5fM() {
        return y;
    }

    public final ShadowStyles copy-qQh39rQ(ColorStyles p0, float p1, float p2, float p3) {
        p0.getClass();
        new ShadowStyles(p0, p1, p2, p3, 0);
        return new ShadowStyles(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        Intrinsics.c(colors, colors);
        if (if-nez(Intrinsics.c(..))) goto L_15;
      L_15:
        bf1.d(radius, radius);
        if (if-nez(bf1.d(..))) goto L_20;
      L_20:
        bf1.d(x, x);
        if (if-nez(bf1.d(..))) goto L_2b;
      L_2b:
        bf1.d(y, y);
        if (if-nez(bf1.d(..))) goto L_37;
      L_35:
        return 0;
      L_37:
        return 1;
    }

    public final ColorStyles getColors() {
        return colors;
    }

    public final float getRadius-D9Ej5fM() {
        return radius;
    }

    public final float getX-D9Ej5fM() {
        return x;
    }

    public final float getY-D9Ej5fM() {
        return y;
    }

    public int hashCode() {
        colors.hashCode();
        db0.a(ColorStyles.hashCode(..), 31, radius);
        db0.a(db0.a(..), 31, x);
        Float.hashCode(y);
        return Float.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ShadowStyles(colors=");
        new StringBuilder(..).append(colors);
        new StringBuilder(..).append(", radius=");
        g.q(radius, new StringBuilder(..), ", x=");
        g.q(x, new StringBuilder(..), ", y=");
        bf1.e(y);
        new StringBuilder(..).append(bf1.e(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyle$Color
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyle$Color {
    private final ColorStyle color;

    private BackgroundStyle$Color(ColorStyle p0) {
        new Object();
        color = p0;
        return;
    }

    public static final BackgroundStyle$Color box-impl(ColorStyle p0) {
        new BackgroundStyle$Color(p0);
        return new BackgroundStyle$Color(..);
    }

    public static ColorStyle constructor-impl(ColorStyle p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(ColorStyle p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, BackgroundStyle$Color.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(ColorStyle p0, ColorStyle p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(ColorStyle p0) {
        p0.hashCode();
        return Object.hashCode(..);
    }

    public static String toString-impl(ColorStyle p0) {
        new StringBuilder("Color(color=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        BackgroundStyle$Color.equals-impl(color, p0);
        return BackgroundStyle$Color.equals-impl(..);
    }

    public final ColorStyle getColor() {
        return color;
    }

    public int hashCode() {
        BackgroundStyle$Color.hashCode-impl(color);
        return BackgroundStyle$Color.hashCode-impl(..);
    }

    public String toString() {
        BackgroundStyle$Color.toString-impl(color);
        return BackgroundStyle$Color.toString-impl(..);
    }

    public final ColorStyle unbox-impl() {
        return color;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyle$Image
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyle$Image {
    public static final int $stable = 8;
    private final ColorStyle colorOverlay;
    private final ku0 contentScale;
    private final mf4 painter;

    public BackgroundStyle$Image(mf4 p0, ku0 p1, ColorStyle p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        painter = p0;
        contentScale = p1;
        colorOverlay = p2;
        return;
    }

    public static BackgroundStyle$Image copy$default(BackgroundStyle$Image p0, mf4 p1, ku0 p2, ColorStyle p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(painter, contentScale, colorOverlay);
        return BackgroundStyle$Image.copy(..);
    }

    public final mf4 component1() {
        return painter;
    }

    public final ku0 component2() {
        return contentScale;
    }

    public final ColorStyle component3() {
        return colorOverlay;
    }

    public final BackgroundStyle$Image copy(mf4 p0, ku0 p1, ColorStyle p2) {
        p0.getClass();
        p1.getClass();
        new BackgroundStyle$Image(p0, p1, p2);
        return new BackgroundStyle$Image(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(painter, painter);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final ColorStyle getColorOverlay() {
        return colorOverlay;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final mf4 getPainter() {
        return painter;
    }

    public int hashCode() {
        painter.hashCode();
        contentScale.hashCode();
        if (if-nez(colorOverlay)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Image(painter=");
        new StringBuilder(..).append(painter);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyle$Video
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyle$Video {
    public static final int $stable;
    private final ColorStyles colorOverlay;
    private final ku0 contentScale;
    private final ThemeImageUrls fallbackImage;
    private final boolean loop;
    private final boolean muteAudio;
    private final ThemeVideoUrls sources;

    public BackgroundStyle$Video(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, ku0 p4, ColorStyles p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new Object();
        sources = p0;
        fallbackImage = p1;
        loop = p2;
        muteAudio = p3;
        contentScale = p4;
        colorOverlay = p5;
        return;
    }

    public static BackgroundStyle$Video copy$default(BackgroundStyle$Video p0, ThemeVideoUrls p1, ThemeImageUrls p2, boolean p3, boolean p4, ku0 p5, ColorStyles p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(sources, fallbackImage, loop, muteAudio, contentScale, colorOverlay);
        return BackgroundStyle$Video.copy(..);
    }

    public final ThemeVideoUrls component1() {
        return sources;
    }

    public final ThemeImageUrls component2() {
        return fallbackImage;
    }

    public final boolean component3() {
        return loop;
    }

    public final boolean component4() {
        return muteAudio;
    }

    public final ku0 component5() {
        return contentScale;
    }

    public final ColorStyles component6() {
        return colorOverlay;
    }

    public final BackgroundStyle$Video copy(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, ku0 p4, ColorStyles p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new BackgroundStyle$Video(p0, p1, p2, p3, p4, p5);
        return new BackgroundStyle$Video(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(sources, sources);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fallbackImage, fallbackImage);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(loop, loop)) goto L_29;
        return 0;
      L_29:
        if (if-eq(muteAudio, muteAudio)) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        return 1;
    }

    public final ColorStyles getColorOverlay() {
        return colorOverlay;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final ThemeImageUrls getFallbackImage() {
        return fallbackImage;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final boolean getMuteAudio() {
        return muteAudio;
    }

    public final ThemeVideoUrls getSources() {
        return sources;
    }

    public int hashCode() {
        sources.hashCode();
        fallbackImage.hashCode();
        xp5.e(ThemeImageUrls.hashCode(..), 31, loop);
        xp5.e(xp5.e(..), 31, muteAudio);
        contentScale.hashCode();
        if (if-nez(colorOverlay)) goto L_2b;
      L_2b:
        0.hashCode();
      L_2f:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Video(sources=");
        new StringBuilder(..).append(sources);
        new StringBuilder(..).append(", fallbackImage=");
        new StringBuilder(..).append(fallbackImage);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt$Background_Preview_ColorGradientLinear$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class BackgroundStyleKt$Background_Preview_ColorGradientLinear$1 extends Lambda {
    final int $$changed;

    public BackgroundStyleKt$Background_Preview_ColorGradientLinear$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BackgroundStyleKt$Background_Preview_ColorGradientLinear$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BackgroundStyleKt.access$Background_Preview_ColorGradientLinear(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt$Background_Preview_ColorGradientRadial$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class BackgroundStyleKt$Background_Preview_ColorGradientRadial$1 extends Lambda {
    final int $$changed;

    public BackgroundStyleKt$Background_Preview_ColorGradientRadial$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BackgroundStyleKt$Background_Preview_ColorGradientRadial$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BackgroundStyleKt.access$Background_Preview_ColorGradientRadial(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt$Background_Preview_ColorHex$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class BackgroundStyleKt$Background_Preview_ColorHex$1 extends Lambda {
    final int $$changed;

    public BackgroundStyleKt$Background_Preview_ColorHex$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        BackgroundStyleKt$Background_Preview_ColorHex$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        BackgroundStyleKt.access$Background_Preview_ColorHex(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt$rememberAsyncImagePainter$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class BackgroundStyleKt$rememberAsyncImagePainter$1$1 extends Lambda {
    final uy3 $cachePolicy$delegate;

    public BackgroundStyleKt$rememberAsyncImagePainter$1$1(uy3 p0) {
        $cachePolicy$delegate = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BackgroundStyleKt$rememberAsyncImagePainter$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(AsyncImagePainter$State$Error p0) {
        p0.getClass();
        Logger.INSTANCE.w("AsyncImagePainter failed to load. Will try again disabling cache");
        BackgroundStyleKt.access$rememberAsyncImagePainter$lambda$8($cachePolicy$delegate, CachePolicy.v);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyles$Color
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyles$Color {
    private final ColorStyles color;

    private BackgroundStyles$Color(ColorStyles p0) {
        new Object();
        color = p0;
        return;
    }

    public static final BackgroundStyles$Color box-impl(ColorStyles p0) {
        new BackgroundStyles$Color(p0);
        return new BackgroundStyles$Color(..);
    }

    public static ColorStyles constructor-impl(ColorStyles p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(ColorStyles p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, BackgroundStyles$Color.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(ColorStyles p0, ColorStyles p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(ColorStyles p0) {
        p0.hashCode();
        return ColorStyles.hashCode(..);
    }

    public static String toString-impl(ColorStyles p0) {
        new StringBuilder("Color(color=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        BackgroundStyles$Color.equals-impl(color, p0);
        return BackgroundStyles$Color.equals-impl(..);
    }

    public final ColorStyles getColor() {
        return color;
    }

    public int hashCode() {
        BackgroundStyles$Color.hashCode-impl(color);
        return BackgroundStyles$Color.hashCode-impl(..);
    }

    public String toString() {
        BackgroundStyles$Color.toString-impl(color);
        return BackgroundStyles$Color.toString-impl(..);
    }

    public final ColorStyles unbox-impl() {
        return color;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyles$Image
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyles$Image {
    public static final int $stable;
    private final ColorStyles colorOverlay;
    private final ku0 contentScale;
    private final ThemeImageUrls sources;

    public BackgroundStyles$Image(ThemeImageUrls p0, ku0 p1, ColorStyles p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        sources = p0;
        contentScale = p1;
        colorOverlay = p2;
        return;
    }

    public static BackgroundStyles$Image copy$default(BackgroundStyles$Image p0, ThemeImageUrls p1, ku0 p2, ColorStyles p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(sources, contentScale, colorOverlay);
        return BackgroundStyles$Image.copy(..);
    }

    public final ThemeImageUrls component1() {
        return sources;
    }

    public final ku0 component2() {
        return contentScale;
    }

    public final ColorStyles component3() {
        return colorOverlay;
    }

    public final BackgroundStyles$Image copy(ThemeImageUrls p0, ku0 p1, ColorStyles p2) {
        p0.getClass();
        p1.getClass();
        new BackgroundStyles$Image(p0, p1, p2);
        return new BackgroundStyles$Image(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(sources, sources);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final ColorStyles getColorOverlay() {
        return colorOverlay;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final ThemeImageUrls getSources() {
        return sources;
    }

    public int hashCode() {
        sources.hashCode();
        contentScale.hashCode();
        if (if-nez(colorOverlay)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Image(sources=");
        new StringBuilder(..).append(sources);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyles$Video
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class BackgroundStyles$Video {
    public static final int $stable;
    private final ColorStyles colorOverlay;
    private final ku0 contentScale;
    private final ThemeImageUrls fallbackImage;
    private final boolean loop;
    private final boolean muteAudio;
    private final ThemeVideoUrls sources;

    public BackgroundStyles$Video(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, ku0 p4, ColorStyles p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new Object();
        sources = p0;
        fallbackImage = p1;
        loop = p2;
        muteAudio = p3;
        contentScale = p4;
        colorOverlay = p5;
        return;
    }

    public static BackgroundStyles$Video copy$default(BackgroundStyles$Video p0, ThemeVideoUrls p1, ThemeImageUrls p2, boolean p3, boolean p4, ku0 p5, ColorStyles p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(sources, fallbackImage, loop, muteAudio, contentScale, colorOverlay);
        return BackgroundStyles$Video.copy(..);
    }

    public final ThemeVideoUrls component1() {
        return sources;
    }

    public final ThemeImageUrls component2() {
        return fallbackImage;
    }

    public final boolean component3() {
        return loop;
    }

    public final boolean component4() {
        return muteAudio;
    }

    public final ku0 component5() {
        return contentScale;
    }

    public final ColorStyles component6() {
        return colorOverlay;
    }

    public final BackgroundStyles$Video copy(ThemeVideoUrls p0, ThemeImageUrls p1, boolean p2, boolean p3, ku0 p4, ColorStyles p5) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new BackgroundStyles$Video(p0, p1, p2, p3, p4, p5);
        return new BackgroundStyles$Video(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(sources, sources);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(fallbackImage, fallbackImage);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(loop, loop)) goto L_29;
        return 0;
      L_29:
        if (if-eq(muteAudio, muteAudio)) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(colorOverlay, colorOverlay);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        return 1;
    }

    public final ColorStyles getColorOverlay() {
        return colorOverlay;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final ThemeImageUrls getFallbackImage() {
        return fallbackImage;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final boolean getMuteAudio() {
        return muteAudio;
    }

    public final ThemeVideoUrls getSources() {
        return sources;
    }

    public int hashCode() {
        sources.hashCode();
        fallbackImage.hashCode();
        xp5.e(ThemeImageUrls.hashCode(..), 31, loop);
        xp5.e(xp5.e(..), 31, muteAudio);
        contentScale.hashCode();
        if (if-nez(colorOverlay)) goto L_2b;
      L_2b:
        0.hashCode();
      L_2f:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Video(sources=");
        new StringBuilder(..).append(sources);
        new StringBuilder(..).append(", fallbackImage=");
        new StringBuilder(..).append(fallbackImage);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", colorOverlay=");
        new StringBuilder(..).append(colorOverlay);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyle$Gradient
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ColorStyle$Gradient {
    private final GradientBrush brush;

    private ColorStyle$Gradient(GradientBrush p0) {
        new Object();
        brush = p0;
        return;
    }

    public static final ColorStyle$Gradient box-impl(GradientBrush p0) {
        new ColorStyle$Gradient(p0);
        return new ColorStyle$Gradient(..);
    }

    public static GradientBrush constructor-impl(GradientBrush p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(GradientBrush p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, ColorStyle$Gradient.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(GradientBrush p0, GradientBrush p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(GradientBrush p0) {
        p0.hashCode();
        return Object.hashCode(..);
    }

    public static String toString-impl(GradientBrush p0) {
        new StringBuilder("Gradient(brush=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        ColorStyle$Gradient.equals-impl(brush, p0);
        return ColorStyle$Gradient.equals-impl(..);
    }

    public final GradientBrush getBrush() {
        return brush;
    }

    public int hashCode() {
        ColorStyle$Gradient.hashCode-impl(brush);
        return ColorStyle$Gradient.hashCode-impl(..);
    }

    public String toString() {
        ColorStyle$Gradient.toString-impl(brush);
        return ColorStyle$Gradient.toString-impl(..);
    }

    public final GradientBrush unbox-impl() {
        return brush;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyle$Solid
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class ColorStyle$Solid {
    private final long color;

    private ColorStyle$Solid(long p0) {
        new Object();
        color = p0;
        return;
    }

    public static final ColorStyle$Solid box-impl(long p0) {
        new ColorStyle$Solid(p0, v2);
        return new ColorStyle$Solid(..);
    }

    public static long constructor-impl(long p0) {
        return p0;
    }

    public static boolean equals-impl(long p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        wk0.d(p0, v5, ColorStyle$Solid.unbox-impl(..), v3);
        if (if-nez(wk0.d(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(long p0, long p1) {
        wk0.d(p0, v1, p1, v3);
        return wk0.d(..);
    }

    public static int hashCode-impl(long p0) {
        Long.hashCode(p0, v2);
        return Long.hashCode(..);
    }

    public static String toString-impl(long p0) {
        new StringBuilder("Solid(color=");
        wk0.j(p0, v3);
        new StringBuilder(..).append(wk0.j(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public boolean equals(Object p0) {
        ColorStyle$Solid.equals-impl(color, v1, p0);
        return ColorStyle$Solid.equals-impl(..);
    }

    public final long getColor-0d7_KjU() {
        return color;
    }

    public int hashCode() {
        ColorStyle$Solid.hashCode-impl(color, v1);
        return ColorStyle$Solid.hashCode-impl(..);
    }

    public String toString() {
        ColorStyle$Solid.toString-impl(color, v1);
        return ColorStyle$Solid.toString-impl(..);
    }

    public final long unbox-impl() {
        return color;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Rectangle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Rectangle$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Rectangle$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Rectangle$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Rectangle(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Rectangle_OrangeCyan$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Rectangle_OrangeCyan(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Rectangle_RedBlue$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Rectangle_RedBlue(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Rectangle_Template014Button$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Rectangle_Template014Button(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Square$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Square$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Square$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Square$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Square(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_Square_BluePink$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_Square_BluePink$1 extends Lambda {
    final int $$changed;

    public ColorStyleKt$LinearGradient_Preview_Square_BluePink$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_Square_BluePink$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_Square_BluePink(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2 extends Lambda {
    final int $$changed;
    final float $degrees;

    public ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2(float p0, int p1) {
        $degrees = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$LinearGradient_Preview_SquaresDegrees$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$LinearGradient_Preview_SquaresDegrees($degrees, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyleKt$RadialGradient_Preview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

final class ColorStyleKt$RadialGradient_Preview$2 extends Lambda {
    final int $$changed;

    public ColorStyleKt$RadialGradient_Preview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ColorStyleKt$RadialGradient_Preview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ColorStyleKt.access$RadialGradient_Preview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Asset
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Asset {
    public static final int $stable;
    private final x02 fontFamily;

    public FontSpec$Asset(x02 p0) {
        p0.getClass();
        new Object();
        fontFamily = p0;
        return;
    }

    public static FontSpec$Asset copy$default(FontSpec$Asset p0, x02 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(fontFamily);
        return FontSpec$Asset.copy(..);
    }

    public final x02 component1() {
        return fontFamily;
    }

    public final FontSpec$Asset copy(x02 p0) {
        p0.getClass();
        new FontSpec$Asset(p0);
        return new FontSpec$Asset(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(fontFamily, fontFamily);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final x02 getFontFamily() {
        return fontFamily;
    }

    public int hashCode() {
        fontFamily.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Asset(fontFamily=");
        new StringBuilder(..).append(fontFamily);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Downloaded
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Downloaded {
    public static final int $stable = 8;
    private final DownloadedFontFamily downloadedFontFamily;

    public FontSpec$Downloaded(DownloadedFontFamily p0) {
        p0.getClass();
        new Object();
        downloadedFontFamily = p0;
        return;
    }

    public static FontSpec$Downloaded copy$default(FontSpec$Downloaded p0, DownloadedFontFamily p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(downloadedFontFamily);
        return FontSpec$Downloaded.copy(..);
    }

    public final DownloadedFontFamily component1() {
        return downloadedFontFamily;
    }

    public final FontSpec$Downloaded copy(DownloadedFontFamily p0) {
        p0.getClass();
        new FontSpec$Downloaded(p0);
        return new FontSpec$Downloaded(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(downloadedFontFamily, downloadedFontFamily);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final DownloadedFontFamily getDownloadedFontFamily() {
        return downloadedFontFamily;
    }

    public int hashCode() {
        downloadedFontFamily.hashCode();
        return DownloadedFontFamily.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Downloaded(downloadedFontFamily=");
        new StringBuilder(..).append(downloadedFontFamily);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Generic
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public abstract class FontSpec$Generic {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Generic$Monospace
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Generic$Monospace {
    public static final int $stable;
    public static final FontSpec$Generic$Monospace INSTANCE;

    static <clinit>() {
        new FontSpec$Generic$Monospace();
        INSTANCE = new FontSpec$Generic$Monospace(..);
        return;
    }

    private FontSpec$Generic$Monospace() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Generic$SansSerif
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Generic$SansSerif {
    public static final int $stable;
    public static final FontSpec$Generic$SansSerif INSTANCE;

    static <clinit>() {
        new FontSpec$Generic$SansSerif();
        INSTANCE = new FontSpec$Generic$SansSerif(..);
        return;
    }

    private FontSpec$Generic$SansSerif() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Generic$Serif
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Generic$Serif {
    public static final int $stable;
    public static final FontSpec$Generic$Serif INSTANCE;

    static <clinit>() {
        new FontSpec$Generic$Serif();
        INSTANCE = new FontSpec$Generic$Serif(..);
        return;
    }

    private FontSpec$Generic$Serif() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Google
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Google {
    public static final int $stable;
    private final String name;

    public FontSpec$Google(String p0) {
        p0.getClass();
        new Object();
        name = p0;
        return;
    }

    public static FontSpec$Google copy$default(FontSpec$Google p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(name);
        return FontSpec$Google.copy(..);
    }

    public final String component1() {
        return name;
    }

    public final FontSpec$Google copy(String p0) {
        p0.getClass();
        new FontSpec$Google(p0);
        return new FontSpec$Google(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getName() {
        return name;
    }

    public int hashCode() {
        name.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Google(name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$Resource
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$Resource {
    public static final int $stable;
    private final x02 fontFamily;

    public FontSpec$Resource(x02 p0) {
        p0.getClass();
        new Object();
        fontFamily = p0;
        return;
    }

    public static FontSpec$Resource copy$default(FontSpec$Resource p0, x02 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(fontFamily);
        return FontSpec$Resource.copy(..);
    }

    public final x02 component1() {
        return fontFamily;
    }

    public final FontSpec$Resource copy(x02 p0) {
        p0.getClass();
        new FontSpec$Resource(p0);
        return new FontSpec$Resource(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(fontFamily, fontFamily);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final x02 getFontFamily() {
        return fontFamily;
    }

    public int hashCode() {
        fontFamily.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Resource(fontFamily=");
        new StringBuilder(..).append(fontFamily);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.properties.FontSpec$System
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.properties;

public final class FontSpec$System {
    public static final int $stable;
    private final String name;

    public FontSpec$System(String p0) {
        p0.getClass();
        new Object();
        name = p0;
        return;
    }

    public static FontSpec$System copy$default(FontSpec$System p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(name);
        return FontSpec$System.copy(..);
    }

    public final String component1() {
        return name;
    }

    public final FontSpec$System copy(String p0) {
        p0.getClass();
        new FontSpec$System(p0);
        return new FontSpec$System(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getName() {
        return name;
    }

    public int hashCode() {
        name.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("System(name=");
        sx2.r(new StringBuilder(..), name, 41);
        return sx2.r(..);
    }

}

