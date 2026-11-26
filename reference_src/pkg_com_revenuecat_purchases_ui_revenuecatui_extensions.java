// Package bundle: com.revenuecat.purchases.ui.revenuecatui.extensions (21 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.AnimationsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class AnimationsKt {
    public static final float packageButtonActionInProgressOpacityAnimation(PaywallViewModel p0, yo0 p1, int p2) {
        p0.getClass();
        p1.e0(-1704661559);
        p0.getActionInProgress();
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_21;
      L_1f:
      L_21:
      L_24:
        UIConstant.INSTANCE.defaultAnimation();
        b.b(1053609165, UIConstant.defaultAnimation(..), "Package button action in progress alpha", p1, 3072, 20);
        AnimationsKt.packageButtonActionInProgressOpacityAnimation$lambda$0(b.b(..));
        p1.q(0);
        return AnimationsKt.packageButtonActionInProgressOpacityAnimation$lambda$0(..);
    }

    private static final float packageButtonActionInProgressOpacityAnimation$lambda$0(zt5 p0) {
        p0.getValue();
        zt5.getValue(..).floatValue();
        return Number.floatValue(..);
    }

    public static final long packageButtonColorAnimation-9z6LAg8(PaywallState$Loaded$Legacy p0, TemplateConfiguration$PackageInfo p1, long p2, long p3, yo0 p4, int p5) {
        p0.getClass();
        p1.getClass();
        p4.e0(792231715);
        p0.getSelectedPackage();
        zt5.getValue();
        p1.equals(zt5.getValue(..));
        if (if-eqz(TemplateConfiguration$PackageInfo.equals(..))) goto L_1d;
      L_1d:
      L_1e:
        UIConstant.INSTANCE.defaultAnimation();
        new StringBuilder("Package button selected color: ");
        p1.getRcPackage();
        Package.getIdentifier();
        new StringBuilder(..).append(Package.getIdentifier(..));
        new StringBuilder(..).toString();
        k.a(p3, StringBuilder.toString(..), UIConstant.defaultAnimation(..), StringBuilder.toString(..), p4, 0, 8);
        AnimationsKt.packageButtonColorAnimation_9z6LAg8$lambda$1(k.a(..));
        p4.q(0);
        return AnimationsKt.packageButtonColorAnimation_9z6LAg8$lambda$1(..);
    }

    private static final long packageButtonColorAnimation_9z6LAg8$lambda$1(zt5 p0) {
        p0.getValue();
        return a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.IntSizeExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class IntSizeExtensionsKt {
    public static final float getAspectRatio-ozmzZPI(long p0) {
        return 32;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class ModifierExtensionsKt {
    public static final av3 applyIfNotNull(av3 p0, Object p1, Object p2, u52 p3) {
        p0.getClass();
        p3.getClass();
        if (if-eqz(p1)) goto L_16;
        if (if-eqz(p2)) goto L_16;
        p3.invoke(xu3.d, p1, p2);
        p0.then(u52.invoke(..));
      L_16:
        return av3.then(..);
    }

    public static final av3 applyIfNotNull(av3 p0, Object p1, Function2 p2) {
        p0.getClass();
        p2.getClass();
        if (if-eqz(p1)) goto L_14;
        p2.invoke(xu3.d, p1);
        p0.then(Function2.invoke(..));
      L_14:
        return av3.then(..);
    }

    public static final av3 conditional(av3 p0, boolean p1, Function1 p2) {
        p0.getClass();
        p2.getClass();
        if (if-eqz(p1)) goto L_14;
        p2.invoke(xu3.d);
        p0.then(Function1.invoke(..));
      L_14:
        return av3.then(..);
    }

    public static final av3 trackMainAxisUnbounded(av3 p0, boolean p1, uy3 p2) {
        p0.getClass();
        p2.getClass();
        new ModifierExtensionsKt$trackMainAxisUnbounded$1(p2, p1);
        mc7.y(p0, new ModifierExtensionsKt$trackMainAxisUnbounded$1(..));
        return mc7.y(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.OverflowExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class OverflowExtensionsKt {
    public static final Orientation toOrientation(StackComponent$Overflow p0, Dimension p1) {
        p0.getClass();
        p1.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2f;
        if (if-ne(Enum.ordinal(..), 2)) goto L_2c;
        if (if-eqz(Enum.ordinal(..))) goto L_1c;
        return Orientation.e;
      L_1c:
        if (if-eqz(Orientation.e)) goto L_23;
        return Orientation.d;
      L_23:
        if (if-eqz(Orientation.d)) goto L_28;
        return 0;
      L_28:
        ra0.d();
        return 0;
      L_2c:
        ra0.d();
      L_2f:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PackageExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PackageExtensionsKt {
    public static final OfferEligibility calculateOfferEligibility(ResolvedOffer p0, Package p1) {
        p1.getClass();
        if (if-eqz(p0)) goto L_18;
        p0.isPromoOffer();
        if (if-eqz(ResolvedOffer.isPromoOffer(..))) goto L_18;
        PackageExtensionsKt.promoOfferEligibility(p0);
        Intrinsics.c(PackageExtensionsKt.promoOfferEligibility(..), OfferEligibility$PromoOfferIneligible.INSTANCE);
        if (if-nez(Intrinsics.c(..))) goto L_18;
        return PackageExtensionsKt.promoOfferEligibility(..);
      L_18:
        PackageExtensionsKt.getIntroOfferEligibility(p1);
        return PackageExtensionsKt.getIntroOfferEligibility(..);
    }

    public static final OfferEligibility getIntroOfferEligibility(Package p0) {
        p0.getClass();
        p0.getProduct();
        Package.getProduct(..).getDefaultOption();
        if (if-eqz(StoreProduct.getDefaultOption(..))) goto L_18;
        StoreProduct.getDefaultOption(..).getPricingPhases();
        if (if-eqz(SubscriptionOption.getPricingPhases(..))) goto L_18;
        List.size();
      L_18:
      L_19:
        if (if-eq(0, 1)) goto L_26;
        if (if-eq(0, 2)) goto L_23;
        return OfferEligibility$Ineligible.INSTANCE;
      L_23:
        return OfferEligibility$IntroOfferMultiple.INSTANCE;
      L_26:
        return OfferEligibility$IntroOfferSingle.INSTANCE;
    }

    public static final OfferEligibility getOfferEligibility(TemplateConfiguration$PackageInfo p0) {
        p0.getClass();
        p0.getRcPackage();
        PackageExtensionsKt.getIntroOfferEligibility(TemplateConfiguration$PackageInfo.getRcPackage(..));
        return PackageExtensionsKt.getIntroOfferEligibility(..);
    }

    public static final boolean isMonthly(Package p0) {
        p0.getClass();
        p0.getProduct();
        Package.getProduct(..).getPeriod();
        if (if-eqz(StoreProduct.getPeriod(..))) goto L_1e;
        StoreProduct.getPeriod(..).getUnit();
        if (if-ne(Period.getUnit(..), Period$Unit.MONTH)) goto L_1e;
        StoreProduct.getPeriod(..).getValue();
        if (if-ne(Period.getValue(..), 1)) goto L_1e;
        return 1;
      L_1e:
        return 0;
    }

    public static final boolean isSubscription(Package p0) {
        p0.getClass();
        p0.getProduct();
        Package.getProduct(..).getType();
        if (if-ne(StoreProduct.getType(..), ProductType.SUBS)) goto L_11;
        return 1;
      L_11:
        return 0;
    }

    private static final OfferEligibility promoOfferEligibility(ResolvedOffer p0) {
        p0.getSubscriptionOption();
        if (if-eqz(ResolvedOffer.getSubscriptionOption(..))) goto L_11;
        SubscriptionOption.getPricingPhases();
        if (if-eqz(SubscriptionOption.getPricingPhases(..))) goto L_11;
        List.size();
      L_11:
      L_12:
        if (if-eq(0, 1)) goto L_1f;
        if (if-eq(0, 2)) goto L_1c;
        return OfferEligibility$PromoOfferIneligible.INSTANCE;
      L_1c:
        return OfferEligibility$PromoOfferMultiple.INSTANCE;
      L_1f:
        return OfferEligibility$PromoOfferSingle.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaddingValuesKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PaddingValuesKt {
    public static final float calculateHorizontalPadding(cd4 p0, LayoutDirection p1) {
        p0.getClass();
        p1.getClass();
        qa7.l(p0, p1);
        qa7.k(p0, p1);
        return qa7.k(..);
    }

    public static final float calculateVerticalPadding(cd4 p0) {
        p0.getClass();
        p0.d();
        p0.a();
        return cd4.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PageControlExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PageControlExtensionsKt {
    public static final Result toPageControlStyles(CarouselComponent$PageControl p0, Map p1) {
        p0.getClass();
        p1.getClass();
        p0.getActive();
        CarouselComponent$PageControl$Indicator.getColor();
        ColorStyleKt.toColorStyles(CarouselComponent$PageControl$Indicator.getColor(..), p1);
        p0.getDefault();
        CarouselComponent$PageControl$Indicator.getColor();
        ColorStyleKt.toColorStyles(CarouselComponent$PageControl$Indicator.getColor(..), p1);
        p0.getBackgroundColor();
        if (if-eqz(CarouselComponent$PageControl.getBackgroundColor(..))) goto L_2c;
        ColorStyleKt.toColorStyles(CarouselComponent$PageControl.getBackgroundColor(..), p1);
      L_2c:
      L_2d:
        ResultKt.orSuccessfullyNull(0);
        p0.getBorder();
        if (if-eqz(CarouselComponent$PageControl.getBorder(..))) goto L_3c;
        BorderStyleKt.toBorderStyles(CarouselComponent$PageControl.getBorder(..), p1);
      L_3c:
      L_3d:
        ResultKt.orSuccessfullyNull(0);
        p0.getShadow();
        if (if-eqz(CarouselComponent$PageControl.getShadow(..))) goto L_4c;
        ShadowStyleKt.toShadowStyles(CarouselComponent$PageControl.getShadow(..), p1);
      L_4c:
      L_4d:
        ResultKt.orSuccessfullyNull(0);
        p0.getActive();
        CarouselComponent$PageControl$Indicator.getStrokeColor();
        if (if-eqz(CarouselComponent$PageControl$Indicator.getStrokeColor(..))) goto L_60;
        ColorStyleKt.toColorStyles(CarouselComponent$PageControl$Indicator.getStrokeColor(..), p1);
      L_60:
      L_61:
        ResultKt.orSuccessfullyNull(0);
        p0.getDefault();
        CarouselComponent$PageControl$Indicator.getStrokeColor();
        if (if-eqz(CarouselComponent$PageControl$Indicator.getStrokeColor(..))) goto L_74;
        ColorStyleKt.toColorStyles(CarouselComponent$PageControl$Indicator.getStrokeColor(..), p1);
      L_74:
      L_75:
        ResultKt.orSuccessfullyNull(0);
        sx2.d(v1);
        if (if-eqz(sx2.d(..))) goto L_89;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_89:
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        p0.getPosition();
        p0.getSpacing();
        if (if-eqz(CarouselComponent$PageControl.getSpacing(..))) goto L_f6;
        Integer.intValue();
      L_f3:
      L_f6:
      L_f8:
        p0.getPadding();
        PaddingKt.toPaddingValues$default(CarouselComponent$PageControl.getPadding(..), 0, 1, 0);
        p0.getMargin();
        PaddingKt.toPaddingValues$default(CarouselComponent$PageControl.getMargin(..), 0, 1, 0);
        p0.getShape();
        if (if-nez(CarouselComponent$PageControl.getShape(..))) goto L_116;
        StyleFactory.Companion.getDEFAULT_SHAPE$revenuecatui_defaultsRelease();
      L_116:
        p0.getActive();
        CarouselComponent$PageControl$Indicator.getWidth-pVg5ArA();
        p0.getActive();
        CarouselComponent$PageControl$Indicator.getHeight-pVg5ArA();
        p0.getActive();
        CarouselComponent$PageControl$Indicator.getStrokeWidth-0hXNFcg();
        if (if-eqz(CarouselComponent$PageControl$Indicator.getStrokeWidth-0hXNFcg(..))) goto L_140;
        bf1.b(d);
      L_140:
      L_142:
        new CarouselComponentStyle$IndicatorStyles(v15, CarouselComponent$PageControl$Indicator.getHeight-pVg5ArA(..), Result$Success.getValue(..), Result$Success.getValue(..), 0, 0);
        p0.getDefault();
        CarouselComponent$PageControl$Indicator.getWidth-pVg5ArA();
        p0.getDefault();
        CarouselComponent$PageControl$Indicator.getHeight-pVg5ArA();
        p0.getDefault();
        CarouselComponent$PageControl$Indicator.getStrokeWidth-0hXNFcg();
        if (if-eqz(CarouselComponent$PageControl$Indicator.getStrokeWidth-0hXNFcg(..))) goto L_170;
        bf1.b(d);
      L_170:
        new CarouselComponentStyle$IndicatorStyles(v10, v11, Result$Success.getValue(..), Result$Success.getValue(..), bf1.b(..), 0);
        new CarouselComponentStyle$PageControlStyles(CarouselComponent$PageControl.getPosition(..), Integer.intValue(..), PaddingKt.toPaddingValues$default(..), PaddingKt.toPaddingValues$default(..), Result$Success.getValue(..), StyleFactory$Companion.getDEFAULT_SHAPE$revenuecatui_defaultsRelease(..), Result$Success.getValue(..), Result$Success.getValue(..), new CarouselComponentStyle$IndicatorStyles(..), new CarouselComponentStyle$IndicatorStyles(..), 0);
        new Result$Success(new CarouselComponentStyle$PageControlStyles);
        return new Result$Success(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PaywallDataExtensionsKt {
    public static final void DefaultPaywallFooterCondensedPreview(yo0 p0, int p1) {
        p0.g0(-1110154474);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new PaywallOptions$Builder(PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1.INSTANCE);
        new PaywallOptions$Builder(..).build();
        PaywallDataExtensionsKt.getDefaultPreviewOffering(p0, 0);
        new MockViewModel(PaywallMode.FOOTER_CONDENSED, PaywallDataExtensionsKt.getDefaultPreviewOffering(..), 0, 0, 0, 0, 60, 0);
        InternalPaywallKt.InternalPaywall(PaywallOptions$Builder.build(..), new MockViewModel(..), p0, 0, 0);
      L_36:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_43;
        new PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2(p1);
        d = new PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2(..);
      L_43:
        return;
    }

    public static final void DefaultPaywallFooterPreview(yo0 p0, int p1) {
        p0.g0(1073266441);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new PaywallOptions$Builder(PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1.INSTANCE);
        new PaywallOptions$Builder(..).build();
        PaywallDataExtensionsKt.getDefaultPreviewOffering(p0, 0);
        new MockViewModel(PaywallMode.FOOTER, PaywallDataExtensionsKt.getDefaultPreviewOffering(..), 0, 0, 0, 0, 60, 0);
        InternalPaywallKt.InternalPaywall(PaywallOptions$Builder.build(..), new MockViewModel(..), p0, 0, 0);
      L_36:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_43;
        new PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2(p1);
        d = new PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2(..);
      L_43:
        return;
    }

    public static final void DefaultPaywallPreview(yo0 p0, int p1) {
        p0.g0(1231396708);
        if (if-nez(p1)) goto L_15;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_11;
      L_11:
        p0.Y();
      L_15:
        new PaywallOptions$Builder(PaywallDataExtensionsKt$DefaultPaywallPreview$1.INSTANCE);
        new PaywallOptions$Builder(..).build();
        PaywallDataExtensionsKt.getDefaultPreviewOffering(p0, 0);
        new MockViewModel(0, PaywallDataExtensionsKt.getDefaultPreviewOffering(..), 0, 0, 0, 0, 61, 0);
        InternalPaywallKt.InternalPaywall(PaywallOptions$Builder.build(..), new MockViewModel(..), p0, 0, 0);
      L_35:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_42;
        new PaywallDataExtensionsKt$DefaultPaywallPreview$2(p1);
        d = new PaywallDataExtensionsKt$DefaultPaywallPreview$2(..);
      L_42:
        return;
    }

    private static final PaywallColor asPaywallColor-8_81llA(long p0) {
        dd0.i0(p0, v2);
        new PaywallColor(dd0.i0(..));
        return new PaywallColor(..);
    }

    public static final PaywallData createDefault(PaywallData$Companion p0, List p1, fl0 p2, ResourceProvider p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Iterable.iterator(..).next();
        Iterator.next(..).getIdentifier();
        new ArrayList(..).add(Package.getIdentifier(..));
      L_31:
        PaywallDataExtensionsKt.createDefaultForIdentifiers(PaywallData.Companion, new ArrayList(..), p2, p3);
        return PaywallDataExtensionsKt.createDefaultForIdentifiers(..);
    }

    public static final PaywallData createDefaultForIdentifiers(PaywallData$Companion p0, List p1, fl0 p2, ResourceProvider p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        PaywallDataExtensionsKt.getDefaultTemplate(PaywallData.Companion);
        PaywallTemplate.getId();
        PaywallDataExtensionsKt.getDefaultBackgroundPlaceholder(PaywallData.Companion);
        PaywallDataExtensionsKt.getDefaultAppIconPlaceholder(PaywallData.Companion);
        new PaywallData$Configuration$Images(0, PaywallDataExtensionsKt.getDefaultBackgroundPlaceholder(..), PaywallDataExtensionsKt.getDefaultAppIconPlaceholder(..), 1, 0);
        PaywallDataExtensionsKt.defaultColors(PaywallData.Companion, p2);
        new PaywallData$Configuration(p1, 0, new PaywallData$Configuration$Images(..), 0, PaywallDataExtensionsKt.defaultColors(..), 0, 0, 1, 1, 0, 0, 1642, 0);
        p3.getLocale();
        ResourceProvider.getLocale(..).toString();
        PaywallDataExtensionsKt.defaultLocalization(PaywallData.Companion, p3);
        new Pair(Locale.toString(..), PaywallDataExtensionsKt.defaultLocalization(..));
        um3.b(new Pair(..));
        PaywallDataExtensionsKt.getDefaultTemplateBaseURL(PaywallData.Companion);
        PaywallDataExtensionsKt.getRevisionID(PaywallData.Companion);
        PaywallDataExtensionsKt.getZeroDecimalPlaceCountries(PaywallData.Companion);
        new PaywallData(0, PaywallTemplate.getId(..), new PaywallData$Configuration(..), PaywallDataExtensionsKt.getDefaultTemplateBaseURL(..), PaywallDataExtensionsKt.getRevisionID(..), um3.b(..), 0, PaywallDataExtensionsKt.getZeroDecimalPlaceCountries(..), 0, 321, 0);
        return new PaywallData(..);
    }

    private static final PaywallData$Configuration$ColorInformation defaultColors(PaywallData$Companion p0, fl0 p1) {
        PaywallDataExtensionsKt.getThemeColors(p1);
        new PaywallData$Configuration$ColorInformation(PaywallDataExtensionsKt.getThemeColors(..), PaywallDataExtensionsKt.getThemeColors(..));
        return new PaywallData$Configuration$ColorInformation(..);
    }

    private static final PaywallData$LocalizedConfiguration defaultLocalization(PaywallData$Companion p0, ResourceProvider p1) {
        p1.getString(R$string.continue_cta, v3);
        p1.getString(R$string.default_offer_details_with_intro_offer, 0);
        new PaywallData$LocalizedConfiguration("{{ app_name }}", 0, ResourceProvider.getString(..), 0, 0, "{{ total_price_and_per_month }}", ResourceProvider.getString(..), 0, "{{ sub_period }}", 0, 0, 0, 3738, 0);
        return new PaywallData$LocalizedConfiguration(..);
    }

    public static final String getDefaultAppIconPlaceholder(PaywallData$Companion p0) {
        p0.getClass();
        return "revenuecatui_default_paywall_app_icon";
    }

    public static final String getDefaultBackgroundPlaceholder(PaywallData$Companion p0) {
        p0.getClass();
        return "revenuecatui_default_paywall_background";
    }

    private static final Offering getDefaultPreviewOffering(yo0 p0, int p1) {
        p0.e0(-363130030);
        TestData$Packages.INSTANCE.getWeekly();
        TestData$Packages.INSTANCE.getMonthly();
        TestData$Packages.INSTANCE.getAnnual();
        b.j(v14);
        p0.j(gl0.a);
        new MockResourceProvider(0, 0, 0, 0, 0, 31, 0);
        PaywallDataExtensionsKt.createDefault(PaywallData.Companion, b.j(..), gp0.j(..), new MockResourceProvider(..));
        c.c();
        new Offering("Template2", "", c.c(..), b.j(..), PaywallDataExtensionsKt.createDefault(..), 0, 0, 96, 0);
        p0.q(0);
        return new Offering(..);
    }

    public static final PaywallTemplate getDefaultTemplate(PaywallData$Companion p0) {
        p0.getClass();
        return PaywallTemplate.TEMPLATE_2;
    }

    private static final URL getDefaultTemplateBaseURL(PaywallData$Companion p0) {
        new URL("https://");
        return new URL(..);
    }

    private static final int getRevisionID(PaywallData$Companion p0) {
        return -1;
    }

    private static final PaywallData$Configuration$Colors getThemeColors(fl0 p0) {
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(n, v3);
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(u, v4);
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(f, v5);
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(n, v7);
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(a, v8);
        PaywallDataExtensionsKt.asPaywallColor-8_81llA(e, v10);
        new PaywallData$Configuration$Colors(PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), 0, 0, PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), 0, PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), PaywallDataExtensionsKt.asPaywallColor-8_81llA(..), 0, 0, 0, 0, 0, 0);
        return new PaywallData$Configuration$Colors(..);
    }

    private static final List getZeroDecimalPlaceCountries(PaywallData$Companion p0) {
        return EmptyList.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PeriodExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PeriodExtensionsKt {
    public static final MeasureUnit getMeasureUnit(Period$Unit p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2a;
        if (if-eq(Enum.ordinal(..), 2)) goto L_27;
        if (if-eq(Enum.ordinal(..), 3)) goto L_24;
        if (if-eq(Enum.ordinal(..), 4)) goto L_21;
        if (if-ne(Enum.ordinal(..), 5)) goto L_1c;
        return 0;
      L_1c:
        ra0.d();
        return 0;
      L_21:
        return MeasureUnit.YEAR;
      L_24:
        return MeasureUnit.MONTH;
      L_27:
        return MeasureUnit.WEEK;
      L_2a:
        return MeasureUnit.DAY;
    }

    private static final String localized(Period p0, Locale p1, MeasureFormat$FormatWidth p2) {
        PeriodExtensionsKt.localizedPeriod(p0, p1, p2);
        p0.getValue();
        if (if-ne(Period.getValue(..), 1)) goto L_21;
        d.t(PeriodExtensionsKt.localizedPeriod(..), "1", 0);
        if (if-eqz(d.t(..))) goto L_21;
        String.substring(1);
        StringsKt.h0(String.substring(..));
        StringsKt.h0(..).toString();
        return Object.toString(..);
      L_21:
        return PeriodExtensionsKt.localizedPeriod(..);
    }

    public static final String localizedAbbreviatedPeriod(Period p0, Locale p1) {
        p0.getClass();
        p1.getClass();
        PeriodExtensionsKt.localized(p0, p1, MeasureFormat$FormatWidth.SHORT);
        return PeriodExtensionsKt.localized(..);
    }

    public static final String localizedPeriod(Period p0, Locale p1, MeasureFormat$FormatWidth p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        MeasureFormat.getInstance(p1, p2);
        p0.getValue();
        Integer.valueOf(Period.getValue(..));
        p0.getUnit();
        PeriodExtensionsKt.getMeasureUnit(Period.getUnit(..));
        new Measure(Integer.valueOf(..), PeriodExtensionsKt.getMeasureUnit(..));
        MeasureFormat.getInstance(..).format(new Measure(..));
        Format.format(..).getClass();
        return Format.format(..);
    }

    public static String localizedPeriod$default(Period p0, Locale p1, MeasureFormat$FormatWidth p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        PeriodExtensionsKt.localizedPeriod(p0, p1, MeasureFormat$FormatWidth.WIDE);
        return PeriodExtensionsKt.localizedPeriod(..);
    }

    public static final String localizedUnitPeriod(Period p0, Locale p1) {
        p0.getClass();
        p1.getClass();
        PeriodExtensionsKt.localized(p0, p1, MeasureFormat$FormatWidth.WIDE);
        return PeriodExtensionsKt.localized(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PriceExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class PriceExtensionsKt {
    public static final String localized(Price p0, Locale p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p2)) goto L_13;
        VariableDataProviderKt.endsIn00Cents(p0);
        if (if-eqz(VariableDataProviderKt.endsIn00Cents(..))) goto L_13;
        VariableDataProviderKt.getTruncatedFormatted(p0, p1);
        return VariableDataProviderKt.getTruncatedFormatted(..);
      L_13:
        VariableDataProviderKt.getFormatted(VariableDataProviderKt.getTruncatedFormatted(..), p1);
        return VariableDataProviderKt.getFormatted(..);
    }

    public static final String localizedPerPeriod(Price p0, Period p1, Locale p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        PriceExtensionsKt.localized(p0, p2, p3);
        PeriodExtensionsKt.localizedAbbreviatedPeriod(p1, p2);
        sx2.h(47, PriceExtensionsKt.localized(..), PeriodExtensionsKt.localizedAbbreviatedPeriod(..));
        return sx2.h(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.SizeConstraintExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class SizeConstraintExtensionsKt {
    public static final bf1 dpOrNull(SizeConstraint p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_13;
        p0.getValue-pVg5ArA();
        bf1.b(SizeConstraint$Fixed.getValue-pVg5ArA(..));
        return bf1.b(..);
      L_13:
        if (if-eqz(v0)) goto L_19;
        return 0;
      L_19:
        if (if-eqz(bf1.b(..))) goto L_1e;
        return 0;
      L_1e:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.TypographyExtensionsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class TypographyExtensionsKt {
    public static final eh6 copyWithFontProvider(eh6 p0, FontProvider p1) {
        p0.getClass();
        p1.getClass();
        TypographyExtensionsKt.modifyFontIfNeeded(a, TypographyType.DISPLAY_LARGE, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(b, TypographyType.DISPLAY_MEDIUM, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(c, TypographyType.DISPLAY_SMALL, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(d, TypographyType.HEADLINE_LARGE, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(e, TypographyType.HEADLINE_MEDIUM, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(f, TypographyType.HEADLINE_SMALL, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(g, TypographyType.TITLE_LARGE, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(h, TypographyType.TITLE_MEDIUM, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(i, TypographyType.TITLE_SMALL, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(j, TypographyType.BODY_LARGE, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(k, TypographyType.BODY_MEDIUM, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(l, TypographyType.BODY_SMALL, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(m, TypographyType.LABEL_LARGE, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(n, TypographyType.LABEL_MEDIUM, p1);
        TypographyExtensionsKt.modifyFontIfNeeded(o, TypographyType.LABEL_SMALL, p1);
        new eh6(TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..), TypographyExtensionsKt.modifyFontIfNeeded(..));
        return new eh6(..);
    }

    private static final c86 modifyFontIfNeeded(c86 p0, TypographyType p1, FontProvider p2) {
        p2.getFont(p1);
        if (if-nez(FontProvider.getFont(..))) goto L_7;
        return p0;
      L_7:
        c86.a(p0, 0L, v2, 0L, v4, 0, FontProvider.getFont(..), 0L, v8, 0L, v10, 0, 16777183);
        return c86.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.UrisKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

public final class UrisKt {
    public static final void openUriOrElse(Context p0, String p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        Uri.parse(p1);
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        p0.startActivity(new Intent(..));
        return;
        p2.invoke(p0);
        return;
        p2.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt$trackMainAxisUnbounded$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class ModifierExtensionsKt$trackMainAxisUnbounded$1 extends Lambda {
    final boolean $isHorizontal;
    final uy3 $unboundedState;

    public ModifierExtensionsKt$trackMainAxisUnbounded$1(uy3 p0, boolean p1) {
        $unboundedState = p0;
        $isHorizontal = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        ModifierExtensionsKt$trackMainAxisUnbounded$1.invoke-3p2s80s(p0, p1, a, v1);
        return ModifierExtensionsKt$trackMainAxisUnbounded$1.invoke-3p2s80s(..);
    }

    public final rn3 invoke-3p2s80s(sn3 p0, nn3 p1, long p2) {
        p0.getClass();
        p1.getClass();
        if (if-eqz($isHorizontal)) goto L_1c;
        ft0.e(p2, v7);
        if (if-nez(ft0.e(..))) goto L_29;
        ft0.k(p2, v7);
        if (if-nez(ft0.k(..))) goto L_29;
      L_1a:
      L_1c:
        ft0.d(p2, v7);
        if (if-nez(ft0.d(..))) goto L_29;
        ft0.j(p2, v7);
        if (if-nez(ft0.j(..))) goto L_29;
      L_29:
        Boolean.valueOf(1);
        $unboundedState.setValue(Boolean.valueOf(..));
        p1.P(p2, v7);
        new ModifierExtensionsKt$trackMainAxisUnbounded$1$1(nn3.P(..));
        sn3.j0(p0, d, e, new ModifierExtensionsKt$trackMainAxisUnbounded$1$1(..));
        return sn3.j0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt$trackMainAxisUnbounded$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class ModifierExtensionsKt$trackMainAxisUnbounded$1$1 extends Lambda {
    final xk4 $placeable;

    public ModifierExtensionsKt$trackMainAxisUnbounded$1$1(xk4 p0) {
        $placeable = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        ModifierExtensionsKt$trackMainAxisUnbounded$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        p0.getClass();
        p0.j($placeable, 0, 0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1 extends Lambda {
    public static final PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1 INSTANCE;

    static <clinit>() {
        new PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1();
        INSTANCE = new PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1(..);
        return;
    }

    public PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2 extends Lambda {
    final int $$changed;

    public PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallDataExtensionsKt$DefaultPaywallFooterCondensedPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PaywallDataExtensionsKt.DefaultPaywallFooterCondensedPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1 extends Lambda {
    public static final PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1 INSTANCE;

    static <clinit>() {
        new PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1();
        INSTANCE = new PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1(..);
        return;
    }

    public PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallDataExtensionsKt$DefaultPaywallFooterPreview$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2 extends Lambda {
    final int $$changed;

    public PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallDataExtensionsKt$DefaultPaywallFooterPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PaywallDataExtensionsKt.DefaultPaywallFooterPreview(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallPreview$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallPreview$1 extends Lambda {
    public static final PaywallDataExtensionsKt$DefaultPaywallPreview$1 INSTANCE;

    static <clinit>() {
        new PaywallDataExtensionsKt$DefaultPaywallPreview$1();
        INSTANCE = new PaywallDataExtensionsKt$DefaultPaywallPreview$1(..);
        return;
    }

    public PaywallDataExtensionsKt$DefaultPaywallPreview$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallDataExtensionsKt$DefaultPaywallPreview$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.extensions.PaywallDataExtensionsKt$DefaultPaywallPreview$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.extensions;

final class PaywallDataExtensionsKt$DefaultPaywallPreview$2 extends Lambda {
    final int $$changed;

    public PaywallDataExtensionsKt$DefaultPaywallPreview$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        PaywallDataExtensionsKt$DefaultPaywallPreview$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PaywallDataExtensionsKt.DefaultPaywallPreview(p0, ec4.S(..));
        return;
    }

}

