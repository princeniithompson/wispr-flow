// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.text (49 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

public final class TextComponentState {
    public static final int $stable;
    private final zt5 applicablePackage$delegate;
    private final zt5 backgroundColor$delegate;
    private final zt5 color$delegate;
    private final uy3 countdownTime$delegate;
    private final Function0 customVariablesProvider;
    private final zt5 fontFamily$delegate;
    private final zt5 fontSize$delegate;
    private final zt5 fontSpec$delegate;
    private final zt5 fontWeight$delegate;
    private final zt5 horizontalAlignment$delegate;
    private final zt5 localeId$delegate;
    private final Function0 localeProvider;
    private final zt5 localizedVariableKeys$delegate;
    private final zt5 margin$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 size$delegate;
    private final Function0 stateStoreProvider;
    private final TextComponentStyle style;
    private final zt5 subscriptionOption$delegate;
    private final zt5 text$delegate;
    private final zt5 textAlign$delegate;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public TextComponentState(xu6 p0, TextComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new Object();
        style = p1;
        localeProvider = p2;
        selectedPackageInfoProvider = p3;
        selectedTabIndexProvider = p4;
        selectedOfferEligibilityProvider = p5;
        customVariablesProvider = p6;
        stateStoreProvider = p7;
        h.g(p0);
        windowSize$delegate = h.g(..);
        new PackageAwareDelegate(p1, p3, p4, p5);
        packageAwareDelegate = new PackageAwareDelegate(..);
        h.g(0);
        countdownTime$delegate = h.g(..);
        new TextComponentState$localeId$2(new Object(..));
        h.e(new TextComponentState$localeId$2(..));
        localeId$delegate = h.e(..);
        new TextComponentState$applicablePackage$2(new Object(..));
        h.e(new TextComponentState$applicablePackage$2(..));
        applicablePackage$delegate = h.e(..);
        new TextComponentState$subscriptionOption$2(new Object(..));
        h.e(new TextComponentState$subscriptionOption$2(..));
        subscriptionOption$delegate = h.e(..);
        new TextComponentState$presentedPartial$2(new Object(..));
        h.e(new TextComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new TextComponentState$visible$2(new Object(..));
        h.e(new TextComponentState$visible$2(..));
        visible$delegate = h.e(..);
        new TextComponentState$text$2(new Object(..));
        h.e(new TextComponentState$text$2(..));
        text$delegate = h.e(..);
        new TextComponentState$localizedVariableKeys$2(new Object(..));
        h.e(new TextComponentState$localizedVariableKeys$2(..));
        localizedVariableKeys$delegate = h.e(..);
        new TextComponentState$color$2(new Object(..));
        h.e(new TextComponentState$color$2(..));
        color$delegate = h.e(..);
        new TextComponentState$fontSize$2(new Object(..));
        h.e(new TextComponentState$fontSize$2(..));
        fontSize$delegate = h.e(..);
        new TextComponentState$fontWeight$2(new Object(..));
        h.e(new TextComponentState$fontWeight$2(..));
        fontWeight$delegate = h.e(..);
        new TextComponentState$fontSpec$2(new Object(..));
        h.e(new TextComponentState$fontSpec$2(..));
        fontSpec$delegate = h.e(..);
        new TextComponentState$fontFamily$2(new Object(..));
        h.e(new TextComponentState$fontFamily$2(..));
        fontFamily$delegate = h.e(..);
        new TextComponentState$textAlign$2(new Object(..));
        h.e(new TextComponentState$textAlign$2(..));
        textAlign$delegate = h.e(..);
        new TextComponentState$horizontalAlignment$2(new Object(..));
        h.e(new TextComponentState$horizontalAlignment$2(..));
        horizontalAlignment$delegate = h.e(..);
        new TextComponentState$backgroundColor$2(new Object(..));
        h.e(new TextComponentState$backgroundColor$2(..));
        backgroundColor$delegate = h.e(..);
        new TextComponentState$size$2(new Object(..));
        h.e(new TextComponentState$size$2(..));
        size$delegate = h.e(..);
        new TextComponentState$padding$2(new Object(..));
        h.e(new TextComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new TextComponentState$margin$2(new Object(..));
        h.e(new TextComponentState$margin$2(..));
        margin$delegate = h.e(..);
        return;
    }

    public TextComponentState(xu6 p0, TextComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(p8)) goto L_1d;
      L_13:
      L_1d:
      L_20:
        new TextComponentState(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(TextComponentState p0) {
        return customVariablesProvider;
    }

    public static final FontSpec access$getFontSpec(TextComponentState p0) {
        p0.getFontSpec();
        return TextComponentState.getFontSpec(..);
    }

    public static final String access$getLocaleId-uqtKvyA(TextComponentState p0) {
        p0.getLocaleId-uqtKvyA();
        return TextComponentState.getLocaleId-uqtKvyA(..);
    }

    public static final Function0 access$getLocaleProvider$p(TextComponentState p0) {
        return localeProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(TextComponentState p0) {
        return packageAwareDelegate;
    }

    public static final LocalizedTextPartial access$getPresentedPartial(TextComponentState p0) {
        p0.getPresentedPartial();
        return TextComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(TextComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getStateStoreProvider$p(TextComponentState p0) {
        return stateStoreProvider;
    }

    public static final TextComponentStyle access$getStyle$p(TextComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(TextComponentState p0) {
        p0.getWindowSize();
        return TextComponentState.getWindowSize(..);
    }

    private final FontSpec getFontSpec() {
        fontSpec$delegate.getValue();
        return zt5.getValue(..);
    }

    private final String getLocaleId-uqtKvyA() {
        localeId$delegate.getValue();
        zt5.getValue(..).unbox-impl();
        return LocaleId.unbox-impl(..);
    }

    private final LocalizedTextPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setCountdownTime(CountdownTime p0) {
        countdownTime$delegate.setValue(p0);
        return;
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(TextComponentState p0, xu6 p1, CountdownTime p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_d;
        p0.getCountdownTime();
      L_d:
        p0.update(0, TextComponentState.getCountdownTime(..));
        return;
    }

    public final Package getApplicablePackage() {
        applicablePackage$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ColorStyles getBackgroundColor() {
        backgroundColor$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ColorStyles getColor() {
        color$delegate.getValue();
        return zt5.getValue(..);
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        style.getCountFrom();
        return TextComponentStyle.getCountFrom(..);
    }

    public final CountdownTime getCountdownTime() {
        countdownTime$delegate.getValue();
        return zt5.getValue(..);
    }

    public final x02 getFontFamily() {
        fontFamily$delegate.getValue();
        return zt5.getValue(..);
    }

    public final int getFontSize() {
        fontSize$delegate.getValue();
        zt5.getValue(..).intValue();
        return Number.intValue(..);
    }

    public final b22 getFontWeight() {
        fontWeight$delegate.getValue();
        return zt5.getValue(..);
    }

    public final xa getHorizontalAlignment() {
        horizontalAlignment$delegate.getValue();
        return zt5.getValue(..);
    }

    public final NonEmptyMap getLocalizedVariableKeys() {
        localizedVariableKeys$delegate.getValue();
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

    public final Size getSize() {
        size$delegate.getValue();
        return zt5.getValue(..);
    }

    public final SubscriptionOption getSubscriptionOption() {
        subscriptionOption$delegate.getValue();
        return zt5.getValue(..);
    }

    public final String getText() {
        text$delegate.getValue();
        return zt5.getValue(..);
    }

    public final a36 getTextAlign-buA522U() {
        textAlign$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0, CountdownTime p1) {
        if (if-eqz(p0)) goto L_5;
        TextComponentState.setWindowSize(p0);
      L_5:
        TextComponentState.setCountdownTime(p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

public final class TextComponentStateKt {
    public static final TextComponentState rememberUpdatedTextComponentState(TextComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-2051788968);
        p2.e0(466369332);
        if (if-le(466369332, 32)) goto L_25;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$1$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(466371233);
        if (if-le(466369332, 32)) goto L_51;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$2$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(466373438);
        if (if-le(466369332, 32)) goto L_7c;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$3$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(466375814);
        if (if-le(466369332, 32)) goto L_a6;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$4$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(466378147);
        if (if-le(466369332, 32)) goto L_d0;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$5$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$5$1(..));
      L_e7:
        p2.q(0);
        p2.e0(466380216);
        if (if-le(466369332, 32)) goto L_fb;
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
        new TextComponentStateKt$rememberUpdatedTextComponentState$6$1(p1);
        p2.o0(new TextComponentStateKt$rememberUpdatedTextComponentState$6$1(..));
      L_111:
        p2.q(0);
        TextComponentStateKt.rememberUpdatedTextComponentState(p0, new TextComponentStateKt$rememberUpdatedTextComponentState$1$1(..), new TextComponentStateKt$rememberUpdatedTextComponentState$2$1(..), new TextComponentStateKt$rememberUpdatedTextComponentState$3$1(..), new TextComponentStateKt$rememberUpdatedTextComponentState$4$1(..), new TextComponentStateKt$rememberUpdatedTextComponentState$5$1(..), new TextComponentStateKt$rememberUpdatedTextComponentState$6$1(..), p2, p1);
        p2.q(0);
        return TextComponentStateKt.rememberUpdatedTextComponentState(..);
    }

    private static final TextComponentState rememberUpdatedTextComponentState(TextComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, yo0 p7, int p8) {
        p7.e0(673316258);
        nf4.j(0, p7);
        a.a();
        p0.getCountdownDate();
        p7.e0(466401973);
        if (if-nez(TextComponentStyle.getCountdownDate(..))) goto L_24;
      L_24:
        CountdownComponentStateKt.rememberCountdownState(0, p7, 0);
      L_28:
        p7.q(0);
        p7.e0(466404635);
        if (if-le(466404635, 4)) goto L_3e;
        p7.f(p0);
        if (if-nez(gp0.f(..))) goto L_42;
      L_3e:
        if (if-ne(gp0.f(..), 4)) goto L_44;
      L_42:
      L_44:
      L_45:
        p7.Q();
        if (if-nez(0)) goto L_4f;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_63;
      L_4f:
        new TextComponentState(wu6.a(..), p0, p1, p2, p3, p4, p5, p6);
        p7.o0(new TextComponentState(..));
      L_63:
        p7.q(0);
        if (if-eqz(CountdownComponentStateKt.rememberCountdownState(..))) goto L_6e;
        CountdownState.getCountdownTime();
      L_6e:
        new TextComponentState(..).update(wu6.a(..), CountdownState.getCountdownTime(..));
        p7.q(0);
        return new TextComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

public final class TextComponentViewKt {
    public static final void TextComponentView(TextComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, PaywallComponentInteractionTracker p3, yo0 p4, int p5, int p6) {
        p0.getClass();
        p1.getClass();
        p4.g0(-1685119235);
        if (if-eqz(-1685119235)) goto L_1f;
      L_1f:
        if (if-nez(-1685119235)) goto L_2e;
        p4.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2b;
      L_2b:
      L_2c:
      L_2e:
      L_2f:
        if (if-eqz(v6)) goto L_36;
      L_36:
        if (if-nez(v6)) goto L_46;
        p4.f(p1);
        if (if-eqz(gp0.f(..))) goto L_43;
      L_43:
      L_45:
      L_46:
        if (if-eqz(16)) goto L_4f;
      L_4c:
      L_4f:
        if (if-nez(p2)) goto L_4c;
        p4.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5e;
      L_5e:
      L_60:
      L_61:
        if (if-eqz(128)) goto L_68;
      L_68:
        if (if-nez(v10)) goto L_81;
        if (if-nez(v10)) goto L_75;
        p4.f(p3);
      L_75:
        p4.h(p3);
      L_79:
        if (if-eqz(gp0.h(..))) goto L_7e;
      L_7e:
      L_80:
      L_81:
        if (if-ne(1024, 1170)) goto L_95;
        p4.F();
        if (if-nez(gp0.F(..))) goto L_8e;
      L_8e:
        p4.Y();
      L_92:
      L_95:
        if (if-eqz(16)) goto L_9b;
      L_9b:
      L_9c:
        if (if-eqz(128)) goto L_a5;
        new p70(14);
      L_a5:
        TextComponentStateKt.rememberUpdatedTextComponentState(p0, p1, p4, p2);
        TextComponentViewKt.rememberProcessedText(p1, TextComponentStateKt.rememberUpdatedTextComponentState(..), p4, 14);
        TextComponentState.getColor();
        ColorStyleKt.getForCurrentTheme(TextComponentState.getColor(..), p4, 0);
        TextComponentState.getBackgroundColor();
        p4.e0(-1877995118);
        if (if-nez(TextComponentState.getBackgroundColor(..))) goto L_c9;
      L_c9:
        ColorStyleKt.getForCurrentTheme(TextComponentState.getBackgroundColor(..), p4, 0);
      L_ce:
        p4.q(0);
        if (if-eqz(ColorStyleKt.getForCurrentTheme(..))) goto L_dd;
        ColorStyleKt.getForCurrentTheme(..).unbox-impl();
      L_dd:
        if (if-eqz(ColorStyle$Solid.unbox-impl(..))) goto L_259;
      L_e3:
        if (if-eqz(ColorStyleKt.getForCurrentTheme(..))) goto L_111;
        p4.e0(-1877980351);
        p4.j(h76.a);
        c86.a(gp0.j(..), 0L, v19, 0L, v21, 0, 0, 0L, v25, h86.c, v27, 0, 16646143);
        p4.q(0);
      L_111:
        if (if-eqz(ColorStyleKt.getForCurrentTheme(..))) goto L_250;
        p4.e0(1912271483);
        p4.j(h76.a);
        c86.a(..).unbox-impl();
        a.b();
        if (if-eqz(c)) goto L_19a;
      L_19a:
      L_19c:
        if (if-nez(ColorStyle$Gradient.unbox-impl(..))) goto L_1a5;
      L_1a0:
      L_1a5:
        new v50(ColorStyle$Gradient.unbox-impl(..), v66.b(..));
      L_1ab:
        new ir5(u66.a, b, v25, c, d, e, f, g, h, v32, i, j, k, l, v37);
        if (if-eqz(c)) goto L_1c5;
      L_1ba:
      L_1c5:
      L_1c8:
        new vf4(a, b, h86.c, v21, d, 0, f, g, h, i);
        new c86(new ir5(..), new vf4(..), c);
        p4.q(0);
      L_1d6:
        TextComponentState.getVisible();
        if (if-eqz(TextComponentState.getVisible(..))) goto L_92;
        p4.j(m.r);
        p0.getComponentName();
        p4.e0(-1877968912);
        p4.f(gp0.j(..));
        if (if-eq(b, 2048)) goto L_205;
        if (if-eqz(p3)) goto L_203;
        p4.f(new p70(..));
        if (if-eqz(gp0.f(..))) goto L_203;
      L_203:
      L_205:
      L_206:
        p4.f(TextComponentStyle.getComponentName(..));
        p4.Q();
        if (if-nez(1)) goto L_216;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_21e;
      L_216:
        new TextComponentViewKt$TextComponentView$trackingUriHandler$1$1(new p70(..), p0, gp0.j(..));
        p4.o0(new TextComponentViewKt$TextComponentView$trackingUriHandler$1$1(..));
      L_21e:
        p4.q(0);
        m.r.a(new TextComponentViewKt$TextComponentView$trackingUriHandler$1$1(..));
        new TextComponentViewKt$TextComponentView$2(p2, TextComponentStateKt.rememberUpdatedTextComponentState(..), ColorStyleKt.getForCurrentTheme(..), TextComponentViewKt.rememberProcessedText(..), wk0.m, v16, new c86(..));
        i13.E(-88192040, new TextComponentViewKt$TextComponentView$2(..), p4);
        nx3.f(mu5.a(..), i13.E(..), p4, 56);
      L_23b:
        p4.u();
        if (if-eqz(gp0.u(..))) goto L_24f;
        new TextComponentViewKt$TextComponentView$3(p0, p1, p2, i13.E(..), p5, p6);
        d = new TextComponentViewKt$TextComponentView$3(..);
      L_24f:
        return;
      L_250:
        xp5.r(-1878117789, p2, 0);
        throw xp5.r(..);
      L_259:
        ra0.d();
        return;
    }

    private static final void TextComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    private static final void TextComponentView_Preview_Customizations(yo0 p0, int p1) {
        p0.g0(1310256028);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        dd0.e(255, 0, 0);
        ColorStyle$Solid.constructor-impl(dd0.e(..), v4);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v4);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        dd0.e(222, 222, 222);
        ColorStyle$Solid.constructor-impl(dd0.e(..), v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v15);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new Padding(Color(0x40240000), v16, Color(0x40240000), v18, Color(0x40340000), v20, Color(0x40340000), v22);
        new Padding(Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40240000), v23);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 13, FontWeight.BLACK, 0, HorizontalAlignment.LEADING, HorizontalAlignment.LEADING, new ColorStyles(..), 0, 0, new Padding(..), new Padding(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_89:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_96;
        new TextComponentViewKt$TextComponentView_Preview_Customizations$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_Customizations$1(..);
      L_96:
        return;
    }

    private static final void TextComponentView_Preview_Default(yo0 p0, int p1) {
        p0.g0(1838187961);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_56:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_63;
        new TextComponentViewKt$TextComponentView_Preview_Default$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_Default$1(..);
      L_63:
        return;
    }

    private static final void TextComponentView_Preview_FontSize(yo0 p0, int p1) {
        p0.g0(793345132);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 28, 0, 0, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_65:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_72;
        new TextComponentViewKt$TextComponentView_Preview_FontSize$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_FontSize$1(..);
      L_72:
        return;
    }

    private static final void TextComponentView_Preview_HeadingXlExtraBold(yo0 p0, int p1) {
        p0.g0(-1682911299);
        if (if-nez(p1)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
      L_16:
        ComposableSingletons$TextComponentViewKt.getLambda-2$revenuecatui_defaultsRelease();
        dn3.b(0, 0, 0, ComposableSingletons$TextComponentViewKt.getLambda-2$revenuecatui_defaultsRelease(..), p0, 3072, 7);
      L_25:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_32;
        new TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1(..);
      L_32:
        return;
    }

    private static final void TextComponentView_Preview_HorizontalAlignment(yo0 p0, int p1) {
        p0.g0(-43764709);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 0, 0, 0, 0, HorizontalAlignment.TRAILING, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        b.t(xu3.d, 400.0f, 0, 2);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), b.t(..), 0, p0, 384, 8);
      L_6f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_7c;
        new TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1(..);
      L_7c:
        return;
    }

    private static final void TextComponentView_Preview_LinearGradient(yo0 p0, int p1) {
        p0.g0(702292295);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        dd0.i0(wk0.k, v4);
        new ColorInfo$Gradient$Point(dd0.i0(..), 10.0f);
        dd0.e(0, 102, 255);
        dd0.i0(dd0.e(..), v10);
        new ColorInfo$Gradient$Point(dd0.i0(..), 30.0f);
        dd0.e(160, 0, 160);
        dd0.i0(dd0.e(..), v10);
        new ColorInfo$Gradient$Point(dd0.i0(..), 80.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(135.0f, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        new ColorStyles(ColorStyleKt.toColorStyle(..), 0, 2, 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v15);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40240000), v18, Color(0x40240000), v20, Color(0x40340000), v22, Color(0x40340000), v24);
        new Padding(Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40240000), v25);
        PreviewHelpersKt.previewTextComponentStyle$default("Do not allow people to dim your shine because they are blinded. Tell them to put some sunglasses on.", new ColorStyles(..), 15, FontWeight.MEDIUM, 0, HorizontalAlignment.LEADING, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), new Padding(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_cd:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_da;
        new TextComponentViewKt$TextComponentView_Preview_LinearGradient$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_LinearGradient$1(..);
      L_da:
        return;
    }

    private static final void TextComponentView_Preview_Markdown(yo0 p0, int p1) {
        p0.g0(1145662669);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, **bold**, *italic* or _italic2_ with ~strikethrough~, ~~strikethrough2~~ and `monospace`. Click [here](https://revenuecat.com)", new ColorStyles(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_56:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_63;
        new TextComponentViewKt$TextComponentView_Preview_Markdown$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_Markdown$1(..);
      L_63:
        return;
    }

    private static final void TextComponentView_Preview_MonospaceFont(yo0 p0, int p1) {
        p0.g0(-744412312);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 0, 0, FontSpec$Generic$Monospace.INSTANCE, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_65:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_72;
        new TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1(..);
      L_72:
        return;
    }

    private static final void TextComponentView_Preview_RadialGradient(yo0 p0, int p1) {
        p0.g0(261376653);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        dd0.i0(wk0.k, v4);
        new ColorInfo$Gradient$Point(dd0.i0(..), 10.0f);
        dd0.e(0, 102, 255);
        dd0.i0(dd0.e(..), v10);
        new ColorInfo$Gradient$Point(dd0.i0(..), 80.0f);
        dd0.e(160, 0, 160);
        dd0.i0(dd0.e(..), v10);
        new ColorInfo$Gradient$Point(dd0.i0(..), 100.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Radial(b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Radial(..));
        new ColorStyles(ColorStyleKt.toColorStyle(..), 0, 2, 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v15);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v15);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40240000), v18, Color(0x40240000), v20, Color(0x40340000), v22, Color(0x40340000), v24);
        new Padding(Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40340000), Color(0x40240000), Color(0x40340000), Color(0x40240000), v25);
        PreviewHelpersKt.previewTextComponentStyle$default("Do not allow people to dim your shine because they are blinded. Tell them to put some sunglasses on.", new ColorStyles(..), 15, FontWeight.MEDIUM, 0, HorizontalAlignment.LEADING, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), new Padding(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_cb:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_d8;
        new TextComponentViewKt$TextComponentView_Preview_RadialGradient$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_RadialGradient$1(..);
      L_d8:
        return;
    }

    private static final void TextComponentView_Preview_SansSerifFont(yo0 p0, int p1) {
        p0.g0(570489761);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 0, 0, FontSpec$Generic$SansSerif.INSTANCE, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_65:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_72;
        new TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1(..);
      L_72:
        return;
    }

    private static final void TextComponentView_Preview_SerifFont(yo0 p0, int p1) {
        p0.g0(2065783982);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        ColorStyle$Solid.constructor-impl(wk0.b, v2);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello, world", new ColorStyles(..), 0, 0, FontSpec$Generic$Serif.INSTANCE, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
      L_65:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_72;
        new TextComponentViewKt$TextComponentView_Preview_SerifFont$1(p1);
        d = new TextComponentViewKt$TextComponentView_Preview_SerifFont$1(..);
      L_72:
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        TextComponentViewKt.TextComponentView$lambda$0(p0);
        return;
    }

    public static final void access$TextComponentView_Preview_Customizations(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_Customizations(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_Default(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_Default(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_FontSize(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_FontSize(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_HeadingXlExtraBold(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_HeadingXlExtraBold(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_HorizontalAlignment(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_HorizontalAlignment(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_LinearGradient(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_LinearGradient(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_Markdown(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_Markdown(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_MonospaceFont(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_MonospaceFont(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_RadialGradient(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_RadialGradient(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_SansSerifFont(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_SansSerifFont(p0, p1);
        return;
    }

    public static final void access$TextComponentView_Preview_SerifFont(yo0 p0, int p1) {
        TextComponentViewKt.TextComponentView_Preview_SerifFont(p0, p1);
        return;
    }

    public static final Double access$discountPercentage(Long p0, Long p1) {
        TextComponentViewKt.discountPercentage(p0, p1);
        return TextComponentViewKt.discountPercentage(..);
    }

    private static final Double discountPercentage(Long p0, Long p1) {
        if (if-eqz(p0)) goto L_26;
        if (if-eqz(p1)) goto L_26;
        p1.longValue();
        p0.longValue();
        if (if-gtz(Long.longValue(..))) goto L_11;
      L_11:
        p1.longValue();
        p0.longValue();
        p1.longValue();
        Double.valueOf(Long.longValue(..), v1);
        return Double.valueOf(..);
      L_26:
        return 0;
    }

    private static final String rememberProcessedText(PaywallState$Loaded$Components p0, TextComponentState p1, yo0 p2, int p3) {
        p2.e0(-2070949083);
        p2.e0(1040310122);
        if (if-le(1040310122, 4)) goto L_1d;
        p2.f(p0);
        if (if-nez(gp0.f(..))) goto L_21;
      L_1d:
        if (if-ne(gp0.f(..), 4)) goto L_23;
      L_21:
      L_23:
      L_24:
        if (if-le(4, 32)) goto L_32;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_38;
      L_32:
        if (if-ne(p3, 32)) goto L_37;
      L_37:
      L_38:
        p2.Q();
        if (if-nez(p3)) goto L_44;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_50;
      L_44:
        new TextComponentViewKt$rememberProcessedText$processedText$2$1(p0, p1);
        h.e(new TextComponentViewKt$rememberProcessedText$processedText$2$1(..));
        p2.o0(h.e(..));
      L_50:
        p2.q(0);
        TextComponentViewKt.rememberProcessedText$lambda$3(h.e(..));
        p2.q(0);
        return TextComponentViewKt.rememberProcessedText$lambda$3(..);
    }

    private static final String rememberProcessedText$lambda$3(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.ComposableSingletons$TextComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

public final class ComposableSingletons$TextComponentViewKt {
    public static final ComposableSingletons$TextComponentViewKt INSTANCE;
    public static Function2 lambda-1;
    public static Function2 lambda-2;

    static <clinit>() {
        new ComposableSingletons$TextComponentViewKt();
        INSTANCE = new ComposableSingletons$TextComponentViewKt(..);
        new a(0, 765510784, ComposableSingletons$TextComponentViewKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        new a(0, 55915153, ComposableSingletons$TextComponentViewKt$lambda-2$1.INSTANCE);
        lambda-2 = new a(..);
        return;
    }

    public ComposableSingletons$TextComponentViewKt() {
        new Object();
        return;
    }

    public final Function2 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$TextComponentViewKt.lambda-1;
    }

    public final Function2 getLambda-2$revenuecatui_defaultsRelease() {
        return ComposableSingletons$TextComponentViewKt.lambda-2;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.ComposableSingletons$TextComponentViewKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class ComposableSingletons$TextComponentViewKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$TextComponentViewKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$TextComponentViewKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$TextComponentViewKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$TextComponentViewKt$lambda-1$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$TextComponentViewKt$lambda-1$1.invoke(p0, Number.intValue(..));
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
        ColorStyle$Solid.constructor-impl(wk0.b, v3);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v3);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        PreviewHelpersKt.previewTextComponentStyle$default("Experience Pro today!", new ColorStyles(..), 34, FontWeight.EXTRA_BOLD, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        TextComponentViewKt.TextComponentView(PreviewHelpersKt.previewTextComponentStyle$default(..), PreviewHelpersKt.previewEmptyState(..), 0, 0, p0, 0, 12);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.ComposableSingletons$TextComponentViewKt$lambda-2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class ComposableSingletons$TextComponentViewKt$lambda-2$1 extends Lambda {
    public static final ComposableSingletons$TextComponentViewKt$lambda-2$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$TextComponentViewKt$lambda-2$1();
        INSTANCE = new ComposableSingletons$TextComponentViewKt$lambda-2$1(..);
        return;
    }

    public ComposableSingletons$TextComponentViewKt$lambda-2$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        ComposableSingletons$TextComponentViewKt$lambda-2$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(this, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        p0.j(h76.a);
        c86.a(gp0.j(..), wk0.i, v2, 0L, v4, 0, 0, 0L, v8, 0L, v10, 0, 16777214);
        ComposableSingletons$TextComponentViewKt.getLambda-1$revenuecatui_defaultsRelease();
        h76.a(c86.a(..), ComposableSingletons$TextComponentViewKt.getLambda-1$revenuecatui_defaultsRelease(..), p0, 48);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$1 extends Lambda {
    public static final TextComponentState$1 INSTANCE;

    static <clinit>() {
        new TextComponentState$1();
        INSTANCE = new TextComponentState$1(..);
        return;
    }

    public TextComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$1.invoke();
        return TextComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$2 extends Lambda {
    public static final TextComponentState$2 INSTANCE;

    static <clinit>() {
        new TextComponentState$2();
        INSTANCE = new TextComponentState$2(..);
        return;
    }

    public TextComponentState$2() {
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        c.c();
        new PaywallStateStore(c.c(..));
        return new PaywallStateStore(..);
    }

    public Object invoke() {
        TextComponentState$2.invoke();
        return TextComponentState$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$applicablePackage$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$applicablePackage$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$applicablePackage$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Package invoke() {
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getRcPackage();
        if (if-nez(TextComponentStyle.getRcPackage(..))) goto L_21;
        TextComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_1f;
        Function0.invoke(..).getRcPackage();
        return PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..);
      L_1f:
        return 0;
      L_21:
        return TextComponentStyle.getRcPackage(..);
    }

    public Object invoke() {
        TextComponentState$applicablePackage$2.invoke();
        return TextComponentState$applicablePackage$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$backgroundColor$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$backgroundColor$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$backgroundColor$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_10;
        LocalizedTextPartial.getBackgroundColor();
        if (if-nez(LocalizedTextPartial.getBackgroundColor(..))) goto L_f;
      L_f:
        return LocalizedTextPartial.getBackgroundColor(..);
      L_10:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getBackgroundColor();
        return TextComponentStyle.getBackgroundColor(..);
    }

    public Object invoke() {
        TextComponentState$backgroundColor$2.invoke();
        return TextComponentState$backgroundColor$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$color$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$color$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$color$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ColorStyles invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_10;
        LocalizedTextPartial.getColor();
        if (if-nez(LocalizedTextPartial.getColor(..))) goto L_f;
      L_f:
        return LocalizedTextPartial.getColor(..);
      L_10:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getColor();
        return TextComponentStyle.getColor(..);
    }

    public Object invoke() {
        TextComponentState$color$2.invoke();
        return TextComponentState$color$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$fontFamily$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$fontFamily$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$fontFamily$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$fontFamily$2.invoke();
        return TextComponentState$fontFamily$2.invoke(..);
    }

    public final x02 invoke() {
        TextComponentState.access$getFontSpec(this$0);
        if (if-eqz(TextComponentState.access$getFontSpec(..))) goto L_1a;
        this$0.getFontWeight();
        if (if-nez(TextComponentState.getFontWeight(..))) goto L_14;
      L_14:
        FontSpecKt.resolve-RetOiIg(TextComponentState.access$getFontSpec(..), b22.L, 0);
        return FontSpecKt.resolve-RetOiIg(..);
      L_1a:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$fontSize$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$fontSize$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$fontSize$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_19;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_19;
        LocalizedTextPartial.getPartial(..).getFontSize();
        if (if-eqz(PartialTextComponent.getFontSize(..))) goto L_19;
        PartialTextComponent.getFontSize(..).intValue();
      L_19:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getFontSize();
      L_23:
        Integer.valueOf(TextComponentStyle.getFontSize(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        TextComponentState$fontSize$2.invoke();
        return TextComponentState$fontSize$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$fontSpec$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$fontSpec$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$fontSpec$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final FontSpec invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_10;
        LocalizedTextPartial.getFontSpec();
        if (if-nez(LocalizedTextPartial.getFontSpec(..))) goto L_f;
      L_f:
        return LocalizedTextPartial.getFontSpec(..);
      L_10:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getFontSpec();
        return TextComponentStyle.getFontSpec(..);
    }

    public Object invoke() {
        TextComponentState$fontSpec$2.invoke();
        return TextComponentState$fontSpec$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$fontWeight$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$fontWeight$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$fontWeight$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final b22 invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_2e;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_2e;
        LocalizedTextPartial.getPartial(..).getFontWeightInt();
        if (if-eqz(PartialTextComponent.getFontWeightInt(..))) goto L_1e;
        Number.intValue();
        new b22(Number.intValue(..));
      L_1e:
        Number.intValue(..).getFontWeight();
        if (if-eqz(PartialTextComponent.getFontWeight(..))) goto L_29;
        FontKt.toFontWeight(PartialTextComponent.getFontWeight(..));
      L_29:
      L_2a:
        if (if-nez(0)) goto L_2d;
      L_2d:
        return 0;
      L_2e:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getFontWeight();
        return TextComponentStyle.getFontWeight(..);
    }

    public Object invoke() {
        TextComponentState$fontWeight$2.invoke();
        return TextComponentState$fontWeight$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$horizontalAlignment$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$horizontalAlignment$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$horizontalAlignment$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$horizontalAlignment$2.invoke();
        return TextComponentState$horizontalAlignment$2.invoke(..);
    }

    public final xa invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_1c;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_1c;
        LocalizedTextPartial.getPartial(..).getHorizontalAlignment();
        if (if-eqz(PartialTextComponent.getHorizontalAlignment(..))) goto L_1c;
        AlignmentKt.toAlignment(PartialTextComponent.getHorizontalAlignment(..));
        if (if-nez(AlignmentKt.toAlignment(..))) goto L_1b;
      L_1b:
        return AlignmentKt.toAlignment(..);
      L_1c:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getHorizontalAlignment();
        return TextComponentStyle.getHorizontalAlignment(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$localeId$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$localeId$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$localeId$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$localeId$2.invoke-uqtKvyA();
        LocaleId.box-impl(TextComponentState$localeId$2.invoke-uqtKvyA(..));
        return LocaleId.box-impl(..);
    }

    public final String invoke-uqtKvyA() {
        TextComponentState.access$getLocaleProvider$p(this$0);
        Function0.invoke();
        LocalizationKt.toLocaleId(Function0.invoke(..));
        return LocalizationKt.toLocaleId(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$localizedVariableKeys$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$localizedVariableKeys$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$localizedVariableKeys$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final NonEmptyMap invoke() {
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getVariableLocalizations();
        TextComponentState.access$getLocaleId-uqtKvyA(this$0);
        LocalizationKt.getBestMatch-64pKzr8(TextComponentStyle.getVariableLocalizations(..), TextComponentState.access$getLocaleId-uqtKvyA(..));
        if (if-nez(LocalizationKt.getBestMatch-64pKzr8(..))) goto L_22;
        NonEmptyMap.getEntry();
        NonEmptyMap.getEntry(..).getValue();
      L_22:
        return Map$Entry.getValue(..);
    }

    public Object invoke() {
        TextComponentState$localizedVariableKeys$2.invoke();
        return TextComponentState$localizedVariableKeys$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$margin$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$margin$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_1f;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_1f;
        LocalizedTextPartial.getPartial(..).getMargin();
        if (if-eqz(PartialTextComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialTextComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getMargin();
        return TextComponentStyle.getMargin(..);
    }

    public Object invoke() {
        TextComponentState$margin$2.invoke();
        return TextComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$padding$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$padding$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_1f;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_1f;
        LocalizedTextPartial.getPartial(..).getPadding();
        if (if-eqz(PartialTextComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialTextComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getPadding();
        return TextComponentStyle.getPadding(..);
    }

    public Object invoke() {
        TextComponentState$padding$2.invoke();
        return TextComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$presentedPartial$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$presentedPartial$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final LocalizedTextPartial invoke() {
        TextComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(TextComponentState.access$getWindowSize(..));
        TextComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getOverrides();
        TextComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        TextComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        TextComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        TextComponentState.access$getStateStoreProvider$p(this$0);
        Function0.invoke();
        new TextComponentState$presentedPartial$2$1(Function0.invoke(..));
        new ConditionContext(0, Function0.invoke(..), new TextComponentState$presentedPartial$2$1(..));
        PresentedPartialKt.buildPresentedPartial(TextComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        TextComponentState$presentedPartial$2.invoke();
        return TextComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$presentedPartial$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$presentedPartial$2$1 extends FunctionReferenceImpl {
    public TextComponentState$presentedPartial$2$1(Object p0) {
        new FunctionReference(1, p0, PaywallStateStore.class, "currentValueOrDefault", "currentValueOrDefault(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", 0);
        return;
    }

    public Object invoke(Object p0) {
        TextComponentState$presentedPartial$2$1.invoke(p0);
        return TextComponentState$presentedPartial$2$1.invoke(..);
    }

    public final d invoke(String p0) {
        p0.getClass();
        receiver.currentValueOrDefault(p0);
        return PaywallStateStore.currentValueOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$size$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$size$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_16;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_16;
        LocalizedTextPartial.getPartial(..).getSize();
        if (if-nez(PartialTextComponent.getSize(..))) goto L_15;
      L_15:
        return PartialTextComponent.getSize(..);
      L_16:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getSize();
        return TextComponentStyle.getSize(..);
    }

    public Object invoke() {
        TextComponentState$size$2.invoke();
        return TextComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$subscriptionOption$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$subscriptionOption$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$subscriptionOption$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final SubscriptionOption invoke() {
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getResolvedOffer();
        if (if-eqz(TextComponentStyle.getResolvedOffer(..))) goto L_14;
        ResolvedOffer.getSubscriptionOption();
        if (if-nez(ResolvedOffer.getSubscriptionOption(..))) goto L_13;
      L_13:
        return ResolvedOffer.getSubscriptionOption(..);
      L_14:
        TextComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_2d;
        Function0.invoke(..).getResolvedOffer();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getResolvedOffer(..))) goto L_2d;
        ResolvedOffer.getSubscriptionOption();
        return ResolvedOffer.getSubscriptionOption(..);
      L_2d:
        return 0;
    }

    public Object invoke() {
        TextComponentState$subscriptionOption$2.invoke();
        return TextComponentState$subscriptionOption$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$text$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$text$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$text$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$text$2.invoke();
        return TextComponentState$text$2.invoke(..);
    }

    public final String invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_2a;
        LocalizedTextPartial.getTexts();
        if (if-eqz(LocalizedTextPartial.getTexts(..))) goto L_2a;
        TextComponentState.access$getLocaleId-uqtKvyA(this$0);
        LocaleId.box-impl(TextComponentState.access$getLocaleId-uqtKvyA(..));
        LocalizedTextPartial.getTexts(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        LocalizedTextPartial.getTexts(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        if (if-nez(Map.getOrDefault(..))) goto L_29;
      L_29:
        return Map.getOrDefault(..);
      L_2a:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getTexts();
        TextComponentState.access$getLocaleId-uqtKvyA(this$0);
        LocaleId.box-impl(TextComponentState.access$getLocaleId-uqtKvyA(..));
        TextComponentStyle.getTexts(..).getEntry();
        NonEmptyMap.getEntry(..).getValue();
        TextComponentStyle.getTexts(..).getOrDefault(LocaleId.box-impl(..), Map$Entry.getValue(..));
        return Map.getOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$textAlign$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$textAlign$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$textAlign$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentState$textAlign$2.invoke-buA522U();
        return TextComponentState$textAlign$2.invoke-buA522U(..);
    }

    public final a36 invoke-buA522U() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_1d;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_1d;
        LocalizedTextPartial.getPartial(..).getHorizontalAlignment();
        if (if-eqz(PartialTextComponent.getHorizontalAlignment(..))) goto L_1d;
        AlignmentKt.toTextAlign(PartialTextComponent.getHorizontalAlignment(..));
        a36.a(AlignmentKt.toTextAlign(..));
        return a36.a(..);
      L_1d:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getTextAlign-buA522U();
        return TextComponentStyle.getTextAlign-buA522U(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentState$visible$2 extends Lambda {
    final TextComponentState this$0;

    public TextComponentState$visible$2(TextComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        TextComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(TextComponentState.access$getPresentedPartial(..))) goto L_19;
        LocalizedTextPartial.getPartial();
        if (if-eqz(LocalizedTextPartial.getPartial(..))) goto L_19;
        LocalizedTextPartial.getPartial(..).getVisible();
        if (if-eqz(PartialTextComponent.getVisible(..))) goto L_19;
        PartialTextComponent.getVisible(..).booleanValue();
      L_19:
        TextComponentState.access$getStyle$p(this$0);
        TextComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(TextComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        TextComponentState$visible$2.invoke();
        return TextComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentStateKt$rememberUpdatedTextComponentState$1$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$1$1.invoke(..);
    }

    public final vh3 invoke() {
        $paywallState.getLocale();
        return PaywallState$Loaded$Components.getLocale(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        TextComponentStateKt$rememberUpdatedTextComponentState$2$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$3$1(PaywallState$Loaded$Components p0) {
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
        TextComponentStateKt$rememberUpdatedTextComponentState$3$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        TextComponentStateKt$rememberUpdatedTextComponentState$4$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentStateKt$rememberUpdatedTextComponentState$5$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$5$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentStateKt$rememberUpdatedTextComponentState$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentStateKt$rememberUpdatedTextComponentState$6$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public TextComponentStateKt$rememberUpdatedTextComponentState$6$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        $paywallState.getStateStore();
        return PaywallState$Loaded$Components.getStateStore(..);
    }

    public Object invoke() {
        TextComponentStateKt$rememberUpdatedTextComponentState$6$1.invoke();
        return TextComponentStateKt$rememberUpdatedTextComponentState$6$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView$2 extends Lambda {
    final ColorStyle $backgroundColorStyle;
    final long $color;
    final av3 $modifier;
    final String $text;
    final TextComponentState $textState;
    final c86 $textStyle;

    public TextComponentViewKt$TextComponentView$2(av3 p0, TextComponentState p1, ColorStyle p2, String p3, long p4, c86 p5) {
        $modifier = p0;
        $textState = p1;
        $backgroundColorStyle = p2;
        $text = p3;
        $color = p4;
        $textStyle = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v1, 2)) goto L_16;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p0.Y();
        return;
      L_16:
        $textState.getSize();
        $textState.getHorizontalAlignment();
        SizeKt.size$default($modifier, TextComponentState.getSize(..), TextComponentState.getHorizontalAlignment(..), 0, 4, 0);
        $textState.getMargin();
        qa7.P(SizeKt.size$default(..), TextComponentState.getMargin(..));
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), $backgroundColorStyle, TextComponentViewKt$TextComponentView$2$1.INSTANCE);
        $textState.getPadding();
        qa7.P(ModifierExtensionsKt.applyIfNotNull(..), TextComponentState.getPadding(..));
        $textState.getFontSize();
        ba4.j(TextComponentState.getFontSize(..));
        $textState.getFontWeight();
        $textState.getFontFamily();
        $textState.getHorizontalAlignment();
        $textState.getTextAlign-buA522U();
        MarkdownKt.Markdown-DkhmgE0($text, qa7.P(..), $color, 0, $textStyle, ba4.j(..), v9, TextComponentState.getFontWeight(..), TextComponentState.getFontFamily(..), TextComponentState.getHorizontalAlignment(..), TextComponentState.getTextAlign-buA522U(..), 0, 0, 0, p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView$2$1 extends Lambda {
    public static final TextComponentViewKt$TextComponentView$2$1 INSTANCE;

    static <clinit>() {
        new TextComponentViewKt$TextComponentView$2$1();
        INSTANCE = new TextComponentViewKt$TextComponentView$2$1(..);
        return;
    }

    public TextComponentViewKt$TextComponentView$2$1() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ColorStyle p1) {
        p0.getClass();
        p1.getClass();
        BackgroundKt.background$default(p0, p1, 0, 2, 0);
        return BackgroundKt.background$default(..);
    }

    public Object invoke(Object p0, Object p1) {
        TextComponentViewKt$TextComponentView$2$1.invoke(p0, p1);
        return TextComponentViewKt$TextComponentView$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final TextComponentStyle $style;

    public TextComponentViewKt$TextComponentView$3(TextComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, PaywallComponentInteractionTracker p3, int p4, int p5) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $componentInteractionTracker = p3;
        $$changed = p4;
        $$default = p5;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.TextComponentView($style, $state, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView$trackingUriHandler$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

public final class TextComponentViewKt$TextComponentView$trackingUriHandler$1$1 {
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final TextComponentStyle $style;
    final ck6 $uriHandler;

    public TextComponentViewKt$TextComponentView$trackingUriHandler$1$1(PaywallComponentInteractionTracker p0, TextComponentStyle p1, ck6 p2) {
        $componentInteractionTracker = p0;
        $style = p1;
        $uriHandler = p2;
        new Object();
        return;
    }

    public void openUri(String p0) {
        p0.getClass();
        $style.getComponentName();
        new PaywallComponentInteractionData(PaywallComponentType.TEXT, TextComponentStyle.getComponentName(..), "navigate_to_url", p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        $componentInteractionTracker.track(new PaywallComponentInteractionData(..));
        $uriHandler.openUri(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_Customizations$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_Customizations$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_Customizations$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_Customizations$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_Customizations(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_Default$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_Default$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_Default$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_Default$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_Default(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_FontSize$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_FontSize$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_FontSize$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_FontSize$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_FontSize(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_HeadingXlExtraBold$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_HeadingXlExtraBold(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_HorizontalAlignment$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_HorizontalAlignment(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_LinearGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_LinearGradient$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_LinearGradient$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_LinearGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_LinearGradient(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_Markdown$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_Markdown$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_Markdown$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_Markdown$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_Markdown(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_MonospaceFont$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_MonospaceFont(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_RadialGradient$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_RadialGradient$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_RadialGradient$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_RadialGradient$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_RadialGradient(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_SansSerifFont$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_SansSerifFont(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$TextComponentView_Preview_SerifFont$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$TextComponentView_Preview_SerifFont$1 extends Lambda {
    final int $$changed;

    public TextComponentViewKt$TextComponentView_Preview_SerifFont$1(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        TextComponentViewKt$TextComponentView_Preview_SerifFont$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        TextComponentViewKt.access$TextComponentView_Preview_SerifFont(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.text.TextComponentViewKt$rememberProcessedText$processedText$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.text;

final class TextComponentViewKt$rememberProcessedText$processedText$2$1 extends Lambda {
    final PaywallState$Loaded$Components $state;
    final TextComponentState $textState;

    public TextComponentViewKt$rememberProcessedText$processedText$2$1(PaywallState$Loaded$Components p0, TextComponentState p1) {
        $state = p0;
        $textState = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        TextComponentViewKt$rememberProcessedText$processedText$2$1.invoke();
        return TextComponentViewKt$rememberProcessedText$processedText$2$1.invoke(..);
    }

    public final String invoke() {
        $state.getLocale();
        LocalizationKt.toJavaLocale(PaywallState$Loaded$Components.getLocale(..));
        $state.getCurrencyLocale();
        LocalizationKt.toJavaLocale(PaywallState$Loaded$Components.getCurrencyLocale(..));
        $textState.getApplicablePackage();
        if (if-eqz(TextComponentState.getApplicablePackage(..))) goto L_48;
        Package.getProduct();
        StoreProduct.pricePerMonth$default(Package.getProduct(..), 0, 1, 0);
        if (if-eqz(StoreProduct.pricePerMonth$default(..))) goto L_34;
        Price.getAmountMicros();
        Long.valueOf(Price.getAmountMicros(..), v6);
      L_34:
        $state.getMostExpensivePricePerMonthMicros();
        TextComponentViewKt.access$discountPercentage(Long.valueOf(..), PaywallState$Loaded$Components.getMostExpensivePricePerMonthMicros(..));
        $state.getShowPricesWithDecimals();
        new VariableProcessor$PackageContext(TextComponentViewKt.access$discountPercentage(..), PaywallState$Loaded$Components.getShowPricesWithDecimals(..));
      L_48:
      L_49:
        $textState.getText();
        $textState.getLocalizedVariableKeys();
        $state.getVariableConfig();
        $state.getVariableDataProvider();
        $textState.getSubscriptionOption();
        $state.getCurrentDate();
        $textState.getCountdownTime();
        $textState.getCountFrom();
        $state.getCustomVariables();
        $state.getDefaultCustomVariables();
        VariableProcessorV2.INSTANCE.processVariables(TextComponentState.getText(..), TextComponentState.getLocalizedVariableKeys(..), PaywallState$Loaded$Components.getVariableConfig(..), PaywallState$Loaded$Components.getVariableDataProvider(..), TextComponentViewKt.access$discountPercentage(..), TextComponentState.getApplicablePackage(..), TextComponentState.getSubscriptionOption(..), LocalizationKt.toJavaLocale(..), LocalizationKt.toJavaLocale(..), PaywallState$Loaded$Components.getCurrentDate(..), TextComponentState.getCountdownTime(..), TextComponentState.getCountFrom(..), PaywallState$Loaded$Components.getCustomVariables(..), PaywallState$Loaded$Components.getDefaultCustomVariables(..));
        return VariableProcessorV2.processVariables(..);
    }

}

