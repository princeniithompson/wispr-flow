// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.style (76 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.BadgeStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class BadgeStyle {
    public static final int $stable;
    private final TwoDimensionalAlignment alignment;
    private final StackComponentStyle stackStyle;
    private final Badge$Style style;

    public BadgeStyle(StackComponentStyle p0, Badge$Style p1, TwoDimensionalAlignment p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        stackStyle = p0;
        style = p1;
        alignment = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stackStyle, stackStyle);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(style, style)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(alignment, alignment)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final TwoDimensionalAlignment getAlignment() {
        return alignment;
    }

    public final StackComponentStyle getStackStyle() {
        return stackStyle;
    }

    public final Badge$Style getStyle() {
        return style;
    }

    public int hashCode() {
        stackStyle.hashCode();
        style.hashCode();
        alignment.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BadgeStyle(stackStyle=");
        new StringBuilder(..).append(stackStyle);
        new StringBuilder(..).append(", style=");
        new StringBuilder(..).append(style);
        new StringBuilder(..).append(", alignment=");
        new StringBuilder(..).append(alignment);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.BadgeStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class BadgeStyleKt {
    public static final Result toBadgeStyle(Badge p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        p0.getStack();
        p1.invoke(Badge.getStack(..));
        if (if-eqz(Badge.getStack(..))) goto L_2f;
        Function1.invoke(..).getValue();
        p0.getStyle();
        p0.getAlignment();
        new BadgeStyle(Result$Success.getValue(..), Badge.getStyle(..), Badge.getAlignment(..));
        new Result$Success(new BadgeStyle(..));
        return new Result$Success(..);
      L_2f:
        if (if-eqz(new Result$Success(..))) goto L_34;
        return Result$Success.getValue(..);
      L_34:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle {
    public static final int $stable;
    private final ButtonComponentStyle$Action action;
    private final String componentId;
    private final String componentName;
    private final Size size;
    private final StackComponentStyle stackComponentStyle;
    private final PaywallTransition transition;
    private final boolean visible;

    public ButtonComponentStyle(StackComponentStyle p0, ButtonComponentStyle$Action p1, PaywallTransition p2, String p3, String p4) {
        p0.getClass();
        p1.getClass();
        new Object();
        stackComponentStyle = p0;
        action = p1;
        transition = p2;
        componentName = p3;
        componentId = p4;
        p0.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p0.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public ButtonComponentStyle(StackComponentStyle p0, ButtonComponentStyle$Action p1, PaywallTransition p2, String p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        new ButtonComponentStyle(p0, p1, 0, 0, 0);
        return;
    }

    public static ButtonComponentStyle copy$default(ButtonComponentStyle p0, StackComponentStyle p1, ButtonComponentStyle$Action p2, PaywallTransition p3, String p4, String p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(stackComponentStyle, action, transition, componentName, componentId);
        return ButtonComponentStyle.copy(..);
    }

    public final StackComponentStyle component1() {
        return stackComponentStyle;
    }

    public final ButtonComponentStyle$Action component2() {
        return action;
    }

    public final PaywallTransition component3() {
        return transition;
    }

    public final String component4() {
        return componentName;
    }

    public final String component5() {
        return componentId;
    }

    public final ButtonComponentStyle copy(StackComponentStyle p0, ButtonComponentStyle$Action p1, PaywallTransition p2, String p3, String p4) {
        p0.getClass();
        p1.getClass();
        new ButtonComponentStyle(p0, p1, p2, p3, p4);
        return new ButtonComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stackComponentStyle, stackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(action, action);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(transition, transition);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(componentId, componentId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final ButtonComponentStyle$Action getAction() {
        return action;
    }

    public final String getComponentId() {
        return componentId;
    }

    public final String getComponentName() {
        return componentName;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStackComponentStyle() {
        return stackComponentStyle;
    }

    public final PaywallTransition getTransition() {
        return transition;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        stackComponentStyle.hashCode();
        action.hashCode();
        if (if-nez(transition)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        if (if-nez(componentName)) goto L_25;
      L_25:
        0.hashCode();
      L_29:
        if (if-nez(componentId)) goto L_31;
      L_31:
        componentId.hashCode();
      L_35:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ButtonComponentStyle(stackComponentStyle=");
        new StringBuilder(..).append(stackComponentStyle);
        new StringBuilder(..).append(", action=");
        new StringBuilder(..).append(action);
        new StringBuilder(..).append(", transition=");
        new StringBuilder(..).append(transition);
        new StringBuilder(..).append(", componentName=");
        new StringBuilder(..).append(componentName);
        new StringBuilder(..).append(", componentId=");
        sx2.r(new StringBuilder(..), componentId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.CarouselComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class CarouselComponentStyle {
    public static final int $stable;
    private final CarouselComponent$AutoAdvancePages autoAdvance;
    private final BackgroundStyles background;
    private final BorderStyles border;
    private final String componentName;
    private final int initialPageIndex;
    private final boolean loop;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final cd4 padding;
    private final ya pageAlignment;
    private final List pageContextNames;
    private final CarouselComponentStyle$PageControlStyles pageControl;
    private final float pagePeek;
    private final float pageSpacing;
    private final List pages;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final ShadowStyles shadow;
    private final Shape shape;
    private final Size size;
    private final Integer tabIndex;
    private final boolean visible;

    private CarouselComponentStyle(List p0, List p1, int p2, ya p3, boolean p4, Size p5, float p6, float p7, BackgroundStyles p8, cd4 p9, cd4 p10, Shape p11, BorderStyles p12, ShadowStyles p13, CarouselComponentStyle$PageControlStyles p14, boolean p15, CarouselComponent$AutoAdvancePages p16, Package p17, ResolvedOffer p18, Integer p19, OfferEligibility p20, List p21, String p22) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p21.getClass();
        new Object();
        pages = p0;
        pageContextNames = p1;
        initialPageIndex = p2;
        pageAlignment = p3;
        visible = p4;
        size = p5;
        pagePeek = p6;
        pageSpacing = p7;
        background = p8;
        padding = p9;
        margin = p10;
        shape = p11;
        border = p12;
        shadow = p13;
        pageControl = p14;
        loop = p15;
        autoAdvance = p16;
        rcPackage = p17;
        resolvedOffer = p18;
        tabIndex = p19;
        offerEligibility = p20;
        overrides = p21;
        componentName = p22;
        return;
    }

    public CarouselComponentStyle(List p0, List p1, int p2, ya p3, boolean p4, Size p5, float p6, float p7, BackgroundStyles p8, cd4 p9, cd4 p10, Shape p11, BorderStyles p12, ShadowStyles p13, CarouselComponentStyle$PageControlStyles p14, boolean p15, CarouselComponent$AutoAdvancePages p16, Package p17, ResolvedOffer p18, Integer p19, OfferEligibility p20, List p21, String p22, int p23, DefaultConstructorMarker p24) {
        if (if-eqz(0x40000)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(0x100000)) goto L_15;
      L_15:
      L_17:
        if (if-eqz(0x400000)) goto L_20;
      L_20:
      L_22:
        new CarouselComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public CarouselComponentStyle(List p0, List p1, int p2, ya p3, boolean p4, Size p5, float p6, float p7, BackgroundStyles p8, cd4 p9, cd4 p10, Shape p11, BorderStyles p12, ShadowStyles p13, CarouselComponentStyle$PageControlStyles p14, boolean p15, CarouselComponent$AutoAdvancePages p16, Package p17, ResolvedOffer p18, Integer p19, OfferEligibility p20, List p21, String p22, DefaultConstructorMarker p23) {
        new CarouselComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static CarouselComponentStyle copy-myaEN6I$default(CarouselComponentStyle p0, List p1, List p2, int p3, ya p4, boolean p5, Size p6, float p7, float p8, BackgroundStyles p9, cd4 p10, cd4 p11, Shape p12, BorderStyles p13, ShadowStyles p14, CarouselComponentStyle$PageControlStyles p15, boolean p16, CarouselComponent$AutoAdvancePages p17, Package p18, ResolvedOffer p19, Integer p20, OfferEligibility p21, List p22, String p23, int p24, Object p25) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v9)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v10)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v11)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v13)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v14)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v15)) goto L_80;
      L_80:
      L_82:
        if (if-eqz(p1)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(32768)) goto L_97;
      L_97:
      L_99:
        if (if-eqz(0x10000)) goto L_a4;
      L_a4:
      L_a6:
        if (if-eqz(0x20000)) goto L_b1;
      L_b1:
      L_b3:
        if (if-eqz(0x40000)) goto L_be;
      L_be:
      L_c0:
        if (if-eqz(0x80000)) goto L_cb;
      L_cb:
      L_cd:
        if (if-eqz(0x100000)) goto L_d8;
      L_d8:
      L_da:
        if (if-eqz(0x200000)) goto L_e5;
      L_e5:
      L_e7:
        if (if-eqz(0x400000)) goto L_122;
      L_f5:
      L_122:
      L_127:
        p0.copy-myaEN6I(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return CarouselComponentStyle.copy-myaEN6I(..);
    }

    public final List component1() {
        return pages;
    }

    public final cd4 component10() {
        return padding;
    }

    public final cd4 component11() {
        return margin;
    }

    public final Shape component12() {
        return shape;
    }

    public final BorderStyles component13() {
        return border;
    }

    public final ShadowStyles component14() {
        return shadow;
    }

    public final CarouselComponentStyle$PageControlStyles component15() {
        return pageControl;
    }

    public final boolean component16() {
        return loop;
    }

    public final CarouselComponent$AutoAdvancePages component17() {
        return autoAdvance;
    }

    public final Package component18() {
        return rcPackage;
    }

    public final ResolvedOffer component19() {
        return resolvedOffer;
    }

    public final List component2() {
        return pageContextNames;
    }

    public final Integer component20() {
        return tabIndex;
    }

    public final OfferEligibility component21() {
        return offerEligibility;
    }

    public final List component22() {
        return overrides;
    }

    public final String component23() {
        return componentName;
    }

    public final int component3() {
        return initialPageIndex;
    }

    public final ya component4() {
        return pageAlignment;
    }

    public final boolean component5() {
        return visible;
    }

    public final Size component6() {
        return size;
    }

    public final float component7-D9Ej5fM() {
        return pagePeek;
    }

    public final float component8-D9Ej5fM() {
        return pageSpacing;
    }

    public final BackgroundStyles component9() {
        return background;
    }

    public final CarouselComponentStyle copy-myaEN6I(List p0, List p1, int p2, ya p3, boolean p4, Size p5, float p6, float p7, BackgroundStyles p8, cd4 p9, cd4 p10, Shape p11, BorderStyles p12, ShadowStyles p13, CarouselComponentStyle$PageControlStyles p14, boolean p15, CarouselComponent$AutoAdvancePages p16, Package p17, ResolvedOffer p18, Integer p19, OfferEligibility p20, List p21, String p22) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p21.getClass();
        new CarouselComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new CarouselComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-nez(v0)) goto L_a;
      L_a:
        Intrinsics.c(pages, pages);
        if (if-nez(Intrinsics.c(..))) goto L_18;
      L_18:
        Intrinsics.c(pageContextNames, pageContextNames);
        if (if-nez(Intrinsics.c(..))) goto L_24;
      L_24:
        if (if-eq(initialPageIndex, initialPageIndex)) goto L_2c;
      L_2c:
        Intrinsics.c(pageAlignment, pageAlignment);
        if (if-nez(Intrinsics.c(..))) goto L_38;
      L_38:
        if (if-eq(visible, visible)) goto L_40;
      L_40:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_4c;
      L_4c:
        bf1.d(pagePeek, pagePeek);
        if (if-nez(bf1.d(..))) goto L_58;
      L_58:
        bf1.d(pageSpacing, pageSpacing);
        if (if-nez(bf1.d(..))) goto L_64;
      L_64:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_70;
      L_70:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
      L_7c:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_88;
      L_88:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_94;
      L_94:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_a0;
      L_a0:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_ab;
      L_ab:
        Intrinsics.c(pageControl, pageControl);
        if (if-nez(Intrinsics.c(..))) goto L_b6;
      L_b6:
        if (if-eq(loop, loop)) goto L_bd;
      L_bd:
        Intrinsics.c(autoAdvance, autoAdvance);
        if (if-nez(Intrinsics.c(..))) goto L_c8;
      L_c8:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_d3;
      L_d3:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_de;
      L_de:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_e9;
      L_e9:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_f4;
      L_f4:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_ff;
      L_ff:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_10b;
      L_109:
        return 0;
      L_10b:
        return 1;
    }

    public final CarouselComponent$AutoAdvancePages getAutoAdvance() {
        return autoAdvance;
    }

    public final BackgroundStyles getBackground() {
        return background;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final String getComponentName() {
        return componentName;
    }

    public final int getInitialPageIndex() {
        return initialPageIndex;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public final ya getPageAlignment() {
        return pageAlignment;
    }

    public final List getPageContextNames() {
        return pageContextNames;
    }

    public final CarouselComponentStyle$PageControlStyles getPageControl() {
        return pageControl;
    }

    public final float getPagePeek-D9Ej5fM() {
        return pagePeek;
    }

    public final float getPageSpacing-D9Ej5fM() {
        return pageSpacing;
    }

    public final List getPages() {
        return pages;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public Size getSize() {
        return size;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        pages.hashCode();
        xp5.d(Object.hashCode(..), 31, pageContextNames);
        sx2.a(initialPageIndex, xp5.d(..), 31);
        db0.a(sx2.a(..), 31, a);
        xp5.e(db0.a(..), 31, visible);
        size.hashCode();
        db0.a(Size.hashCode(..), 31, pagePeek);
        db0.a(db0.a(..), 31, pageSpacing);
        if (if-nez(background)) goto L_40;
      L_40:
        0.hashCode();
      L_44:
        padding.hashCode();
        margin.hashCode();
        shape.hashCode();
        if (if-nez(border)) goto L_64;
      L_64:
        0.hashCode();
      L_68:
        if (if-nez(shadow)) goto L_70;
      L_70:
        0.hashCode();
      L_74:
        if (if-nez(pageControl)) goto L_7c;
      L_7c:
        0.hashCode();
      L_80:
        xp5.e(Object.hashCode(..), 31, loop);
        if (if-nez(autoAdvance)) goto L_8e;
      L_8e:
        0.hashCode();
      L_92:
        if (if-nez(rcPackage)) goto L_9a;
      L_9a:
        0.hashCode();
      L_9e:
        if (if-nez(resolvedOffer)) goto L_a6;
      L_a6:
        0.hashCode();
      L_aa:
        if (if-nez(tabIndex)) goto L_b2;
      L_b2:
        0.hashCode();
      L_b6:
        if (if-nez(offerEligibility)) goto L_be;
      L_be:
        0.hashCode();
      L_c2:
        xp5.d(xp5.e(..), 31, overrides);
        if (if-nez(componentName)) goto L_cf;
      L_cf:
        componentName.hashCode();
      L_d3:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("CarouselComponentStyle(pages=");
        new StringBuilder(..).append(pages);
        new StringBuilder(..).append(", pageContextNames=");
        new StringBuilder(..).append(pageContextNames);
        new StringBuilder(..).append(", initialPageIndex=");
        new StringBuilder(..).append(initialPageIndex);
        new StringBuilder(..).append(", pageAlignment=");
        new StringBuilder(..).append(pageAlignment);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", pagePeek=");
        g.q(pagePeek, new StringBuilder(..), ", pageSpacing=");
        g.q(pageSpacing, new StringBuilder(..), ", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", pageControl=");
        new StringBuilder(..).append(pageControl);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", autoAdvance=");
        new StringBuilder(..).append(autoAdvance);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", componentName=");
        sx2.r(new StringBuilder(..), componentName, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public abstract class ComponentStyle {
    public abstract Size getSize() {
        // native or abstract
    }

    public abstract boolean getVisible() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.CountdownComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class CountdownComponentStyle {
    public static final int $stable;
    private final CountdownComponent$CountFrom countFrom;
    private final StackComponentStyle countdownStackComponentStyle;
    private final Date date;
    private final StackComponentStyle endStackComponentStyle;
    private final StackComponentStyle fallbackStackComponentStyle;
    private final Size size;
    private final boolean visible;

    public CountdownComponentStyle(Date p0, CountdownComponent$CountFrom p1, StackComponentStyle p2, StackComponentStyle p3, StackComponentStyle p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        date = p0;
        countFrom = p1;
        countdownStackComponentStyle = p2;
        endStackComponentStyle = p3;
        fallbackStackComponentStyle = p4;
        p2.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p2.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(countFrom, countFrom)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(countdownStackComponentStyle, countdownStackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(endStackComponentStyle, endStackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(fallbackStackComponentStyle, fallbackStackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        return countFrom;
    }

    public final StackComponentStyle getCountdownStackComponentStyle() {
        return countdownStackComponentStyle;
    }

    public final Date getDate() {
        return date;
    }

    public final StackComponentStyle getEndStackComponentStyle() {
        return endStackComponentStyle;
    }

    public final StackComponentStyle getFallbackStackComponentStyle() {
        return fallbackStackComponentStyle;
    }

    public Size getSize() {
        return size;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        date.hashCode();
        countFrom.hashCode();
        countdownStackComponentStyle.hashCode();
        if (if-nez(endStackComponentStyle)) goto L_21;
      L_21:
        0.hashCode();
      L_25:
        if (if-nez(fallbackStackComponentStyle)) goto L_2d;
      L_2d:
        fallbackStackComponentStyle.hashCode();
      L_31:
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CountdownComponentStyle(date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(", countFrom=");
        new StringBuilder(..).append(countFrom);
        new StringBuilder(..).append(", countdownStackComponentStyle=");
        new StringBuilder(..).append(countdownStackComponentStyle);
        new StringBuilder(..).append(", endStackComponentStyle=");
        new StringBuilder(..).append(endStackComponentStyle);
        new StringBuilder(..).append(", fallbackStackComponentStyle=");
        new StringBuilder(..).append(fallbackStackComponentStyle);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.HeaderComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class HeaderComponentStyle {
    public static final int $stable;
    private final Size size;
    private final StackComponentStyle stackComponentStyle;
    private final boolean visible;

    public HeaderComponentStyle(StackComponentStyle p0) {
        p0.getClass();
        new Object();
        stackComponentStyle = p0;
        p0.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p0.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public static HeaderComponentStyle copy$default(HeaderComponentStyle p0, StackComponentStyle p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stackComponentStyle);
        return HeaderComponentStyle.copy(..);
    }

    public final StackComponentStyle component1() {
        return stackComponentStyle;
    }

    public final HeaderComponentStyle copy(StackComponentStyle p0) {
        p0.getClass();
        new HeaderComponentStyle(p0);
        return new HeaderComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stackComponentStyle, stackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStackComponentStyle() {
        return stackComponentStyle;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        stackComponentStyle.hashCode();
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("HeaderComponentStyle(stackComponentStyle=");
        new StringBuilder(..).append(stackComponentStyle);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.IconComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class IconComponentStyle {
    public static final int $stable;
    private final String baseUrl;
    private final ColorStyles color;
    private final IconComponent$Formats formats;
    private final IconComponentStyle$Background iconBackground;
    private final String iconName;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Size size;
    private final Integer tabIndex;
    private final boolean visible;

    public IconComponentStyle(String p0, String p1, IconComponent$Formats p2, boolean p3, Size p4, ColorStyles p5, cd4 p6, cd4 p7, IconComponentStyle$Background p8, Package p9, ResolvedOffer p10, Integer p11, OfferEligibility p12, List p13) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        p13.getClass();
        new Object();
        baseUrl = p0;
        iconName = p1;
        formats = p2;
        visible = p3;
        size = p4;
        color = p5;
        padding = p6;
        margin = p7;
        iconBackground = p8;
        rcPackage = p9;
        resolvedOffer = p10;
        tabIndex = p11;
        offerEligibility = p12;
        overrides = p13;
        return;
    }

    public IconComponentStyle(String p0, String p1, IconComponent$Formats p2, boolean p3, Size p4, ColorStyles p5, cd4 p6, cd4 p7, IconComponentStyle$Background p8, Package p9, ResolvedOffer p10, Integer p11, OfferEligibility p12, List p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(p14)) goto L_2c;
      L_11:
      L_2c:
      L_2f:
        new IconComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public final String getBaseUrl() {
        return baseUrl;
    }

    public final ColorStyles getColor() {
        return color;
    }

    public final IconComponent$Formats getFormats() {
        return formats;
    }

    public final IconComponentStyle$Background getIconBackground() {
        return iconBackground;
    }

    public final String getIconName() {
        return iconName;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Size getSize() {
        return size;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.IconComponentStyleKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class IconComponentStyleKt {
    public static final Result toBackground(IconComponent$IconBackground p0, Map p1) {
        p0.getClass();
        p1.getClass();
        p0.getColor();
        ColorStyleKt.toColorStyles(IconComponent$IconBackground.getColor(..), p1);
        p0.getBorder();
        if (if-eqz(IconComponent$IconBackground.getBorder(..))) goto L_1a;
        BorderStyleKt.toBorderStyles(IconComponent$IconBackground.getBorder(..), p1);
      L_1a:
      L_1b:
        ResultKt.orSuccessfullyNull(0);
        p0.getShadow();
        if (if-eqz(IconComponent$IconBackground.getShadow(..))) goto L_29;
        ShadowStyleKt.toShadowStyles(IconComponent$IconBackground.getShadow(..), p1);
      L_29:
        ResultKt.orSuccessfullyNull(ShadowStyleKt.toShadowStyles(..));
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_5f;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_5f:
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Error(..).getShape();
        new IconComponentStyle$Background(Result$Success.getValue(..), IconComponent$IconBackground.getShape(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(new IconComponentStyle$Background(..));
        return new Result$Success(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ImageComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ImageComponentStyle {
    public static final int $stable;
    private final BorderStyles border;
    private final ku0 contentScale;
    private final boolean ignoreTopWindowInsets;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final ColorStyles overlay;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final ShadowStyles shadow;
    private final ek5 shape;
    private final Size size;
    private final NonEmptyMap sources;
    private final Integer tabIndex;
    private final boolean visible;

    public ImageComponentStyle(NonEmptyMap p0, boolean p1, Size p2, cd4 p3, cd4 p4, ek5 p5, BorderStyles p6, ShadowStyles p7, ColorStyles p8, ku0 p9, Package p10, ResolvedOffer p11, Integer p12, OfferEligibility p13, List p14, boolean p15) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p9.getClass();
        p14.getClass();
        new Object();
        sources = p0;
        visible = p1;
        size = p2;
        padding = p3;
        margin = p4;
        shape = p5;
        border = p6;
        shadow = p7;
        overlay = p8;
        contentScale = p9;
        rcPackage = p10;
        resolvedOffer = p11;
        tabIndex = p12;
        offerEligibility = p13;
        overrides = p14;
        ignoreTopWindowInsets = p15;
        return;
    }

    public ImageComponentStyle(NonEmptyMap p0, boolean p1, Size p2, cd4 p3, cd4 p4, ek5 p5, BorderStyles p6, ShadowStyles p7, ColorStyles p8, ku0 p9, Package p10, ResolvedOffer p11, Integer p12, OfferEligibility p13, List p14, boolean p15, int p16, DefaultConstructorMarker p17) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_12;
      L_12:
      L_14:
        if (if-eqz(p16)) goto L_3a;
      L_1d:
      L_3a:
      L_3d:
        new ImageComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static ImageComponentStyle copy$default(ImageComponentStyle p0, NonEmptyMap p1, boolean p2, Size p3, cd4 p4, cd4 p5, ek5 p6, BorderStyles p7, ShadowStyles p8, ColorStyles p9, ku0 p10, Package p11, ResolvedOffer p12, Integer p13, OfferEligibility p14, List p15, boolean p16, int p17, Object p18) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v9)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v10)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v11)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v13)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v14)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v15)) goto L_80;
      L_80:
      L_82:
        if (if-eqz(p1)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(p17)) goto L_b9;
      L_98:
      L_b9:
      L_bc:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return ImageComponentStyle.copy(..);
    }

    public final NonEmptyMap component1() {
        return sources;
    }

    public final ku0 component10() {
        return contentScale;
    }

    public final Package component11() {
        return rcPackage;
    }

    public final ResolvedOffer component12() {
        return resolvedOffer;
    }

    public final Integer component13() {
        return tabIndex;
    }

    public final OfferEligibility component14() {
        return offerEligibility;
    }

    public final List component15() {
        return overrides;
    }

    public final boolean component16() {
        return ignoreTopWindowInsets;
    }

    public final boolean component2() {
        return visible;
    }

    public final Size component3() {
        return size;
    }

    public final cd4 component4() {
        return padding;
    }

    public final cd4 component5() {
        return margin;
    }

    public final ek5 component6() {
        return shape;
    }

    public final BorderStyles component7() {
        return border;
    }

    public final ShadowStyles component8() {
        return shadow;
    }

    public final ColorStyles component9() {
        return overlay;
    }

    public final ImageComponentStyle copy(NonEmptyMap p0, boolean p1, Size p2, cd4 p3, cd4 p4, ek5 p5, BorderStyles p6, ShadowStyles p7, ColorStyles p8, ku0 p9, Package p10, ResolvedOffer p11, Integer p12, OfferEligibility p13, List p14, boolean p15) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p9.getClass();
        p14.getClass();
        new ImageComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new ImageComponentStyle(..);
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
        if (if-eq(visible, visible)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(overlay, overlay);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        if (if-eq(ignoreTopWindowInsets, ignoreTopWindowInsets)) goto L_b4;
        return 0;
      L_b4:
        return 1;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final boolean getIgnoreTopWindowInsets() {
        return ignoreTopWindowInsets;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final ColorStyles getOverlay() {
        return overlay;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final ek5 getShape() {
        return shape;
    }

    public Size getSize() {
        return size;
    }

    public final NonEmptyMap getSources() {
        return sources;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        sources.hashCode();
        xp5.e(NonEmptyMap.hashCode(..), 31, visible);
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        if (if-nez(shape)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(border)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(shadow)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        if (if-nez(overlay)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        contentScale.hashCode();
        if (if-nez(rcPackage)) goto L_66;
      L_66:
        0.hashCode();
      L_6a:
        if (if-nez(resolvedOffer)) goto L_72;
      L_72:
        0.hashCode();
      L_76:
        if (if-nez(tabIndex)) goto L_7e;
      L_7e:
        0.hashCode();
      L_82:
        if (if-nez(offerEligibility)) goto L_89;
      L_89:
        offerEligibility.hashCode();
      L_8d:
        xp5.d(Object.hashCode(..), 31, overrides);
        Boolean.hashCode(ignoreTopWindowInsets);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ImageComponentStyle(sources=");
        new StringBuilder(..).append(sources);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", overlay=");
        new StringBuilder(..).append(overlay);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", ignoreTopWindowInsets=");
        sx2.s(new StringBuilder(..), ignoreTopWindowInsets, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.PackageComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class PackageComponentStyle {
    public static final int $stable;
    private final String componentName;
    private final boolean isSelectable;
    private final boolean isSelectedByDefault;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Size size;
    private final StackComponentStyle stackComponentStyle;
    private final Integer tabIndex;
    private final boolean visible;

    public PackageComponentStyle(Package p0, boolean p1, String p2, StackComponentStyle p3, boolean p4, ResolvedOffer p5, boolean p6, List p7, OfferEligibility p8) {
        p0.getClass();
        p3.getClass();
        p7.getClass();
        new Object();
        rcPackage = p0;
        isSelectedByDefault = p1;
        componentName = p2;
        stackComponentStyle = p3;
        isSelectable = p4;
        resolvedOffer = p5;
        visible = p6;
        overrides = p7;
        offerEligibility = p8;
        p3.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public PackageComponentStyle(Package p0, boolean p1, String p2, StackComponentStyle p3, boolean p4, ResolvedOffer p5, boolean p6, List p7, OfferEligibility p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_10;
      L_10:
        new PackageComponentStyle(p0, p1, 0, p3, p4, 0, p6, p7, 0);
        return;
    }

    public static PackageComponentStyle copy$default(PackageComponentStyle p0, Package p1, boolean p2, String p3, StackComponentStyle p4, boolean p5, ResolvedOffer p6, boolean p7, List p8, OfferEligibility p9, int p10, Object p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_c;
      L_c:
        if (if-eqz(p11)) goto L_12;
      L_12:
        if (if-eqz(p11)) goto L_18;
      L_18:
        if (if-eqz(p11)) goto L_1e;
      L_1e:
        if (if-eqz(p11)) goto L_24;
      L_24:
        if (if-eqz(p11)) goto L_2a;
      L_2a:
        if (if-eqz(p11)) goto L_30;
      L_30:
        if (if-eqz(p10)) goto L_36;
      L_36:
        p0.copy(rcPackage, isSelectedByDefault, componentName, stackComponentStyle, isSelectable, resolvedOffer, visible, overrides, offerEligibility);
        return PackageComponentStyle.copy(..);
    }

    public final Package component1() {
        return rcPackage;
    }

    public final boolean component2() {
        return isSelectedByDefault;
    }

    public final String component3() {
        return componentName;
    }

    public final StackComponentStyle component4() {
        return stackComponentStyle;
    }

    public final boolean component5() {
        return isSelectable;
    }

    public final ResolvedOffer component6() {
        return resolvedOffer;
    }

    public final boolean component7() {
        return visible;
    }

    public final List component8() {
        return overrides;
    }

    public final OfferEligibility component9() {
        return offerEligibility;
    }

    public final PackageComponentStyle copy(Package p0, boolean p1, String p2, StackComponentStyle p3, boolean p4, ResolvedOffer p5, boolean p6, List p7, OfferEligibility p8) {
        p0.getClass();
        p3.getClass();
        p7.getClass();
        new PackageComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return new PackageComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(isSelectedByDefault, isSelectedByDefault)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(stackComponentStyle, stackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        if (if-eq(isSelectable, isSelectable)) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        if (if-eq(visible, visible)) goto L_4d;
        return 0;
      L_4d:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_58;
        return 0;
      L_58:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_63;
        return 0;
      L_63:
        return 1;
    }

    public final String getComponentName() {
        return componentName;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStackComponentStyle() {
        return stackComponentStyle;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public final String getUniqueId() {
        PackageComponentStyle.getResolvedOffer();
        if (if-eqz(v1)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_19;
        0.getOption();
        if (if-eqz(ResolvedOffer$ConfiguredOffer.getOption(..))) goto L_19;
        SubscriptionOption.getId();
      L_19:
        if (if-eqz(SubscriptionOption.getId(..))) goto L_38;
        new StringBuilder();
        PackageComponentStyle.getRcPackage();
        Package.getIdentifier();
        new StringBuilder(..).append(Package.getIdentifier(..));
        new StringBuilder(..).append(58);
        new StringBuilder(..).append(SubscriptionOption.getId(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_38:
        StringBuilder.toString(..).getRcPackage();
        Package.getIdentifier();
        return Package.getIdentifier(..);
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        rcPackage.hashCode();
        xp5.e(Package.hashCode(..), 31, isSelectedByDefault);
        if (if-nez(componentName)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        stackComponentStyle.hashCode();
        xp5.e(StackComponentStyle.hashCode(..), 31, isSelectable);
        if (if-nez(resolvedOffer)) goto L_30;
      L_30:
        0.hashCode();
      L_34:
        xp5.e(xp5.e(..), 31, visible);
        xp5.d(xp5.e(..), 31, overrides);
        if (if-nez(offerEligibility)) goto L_47;
      L_47:
        offerEligibility.hashCode();
      L_4b:
        return xp5.d(..);
    }

    public final boolean isSelectable() {
        return isSelectable;
    }

    public final boolean isSelectedByDefault() {
        return isSelectedByDefault;
    }

    public String toString() {
        new StringBuilder("PackageComponentStyle(rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", isSelectedByDefault=");
        new StringBuilder(..).append(isSelectedByDefault);
        new StringBuilder(..).append(", componentName=");
        new StringBuilder(..).append(componentName);
        new StringBuilder(..).append(", stackComponentStyle=");
        new StringBuilder(..).append(stackComponentStyle);
        new StringBuilder(..).append(", isSelectable=");
        new StringBuilder(..).append(isSelectable);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StackComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StackComponentStyle {
    public static final int $stable;
    private final boolean applyBottomWindowInsets;
    private final boolean applyHorizontalWindowInsets;
    private final boolean applyTopWindowInsets;
    private final BackgroundStyles background;
    private final BadgeStyle badge;
    private final BorderStyles border;
    private final List children;
    private final CountdownComponent$CountFrom countFrom;
    private final Date countdownDate;
    private final Dimension dimension;
    private final boolean ignoreHeaderHeight;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Orientation scrollOrientation;
    private final ShadowStyles shadow;
    private final Shape shape;
    private final Size size;
    private final float spacing;
    private final Integer tabIndex;
    private final boolean visible;

    private StackComponentStyle(List p0, Dimension p1, boolean p2, Size p3, float p4, BackgroundStyles p5, cd4 p6, cd4 p7, Shape p8, BorderStyles p9, ShadowStyles p10, BadgeStyle p11, Orientation p12, Package p13, ResolvedOffer p14, Integer p15, OfferEligibility p16, Date p17, CountdownComponent$CountFrom p18, List p19, boolean p20, boolean p21, boolean p22, boolean p23) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p18.getClass();
        p19.getClass();
        new Object();
        children = p0;
        dimension = p1;
        visible = p2;
        size = p3;
        spacing = p4;
        background = p5;
        padding = p6;
        margin = p7;
        shape = p8;
        border = p9;
        shadow = p10;
        badge = p11;
        scrollOrientation = p12;
        rcPackage = p13;
        resolvedOffer = p14;
        tabIndex = p15;
        offerEligibility = p16;
        countdownDate = p17;
        countFrom = p18;
        overrides = p19;
        applyTopWindowInsets = p20;
        ignoreHeaderHeight = p21;
        applyBottomWindowInsets = p22;
        applyHorizontalWindowInsets = p23;
        return;
    }

    public StackComponentStyle(List p0, Dimension p1, boolean p2, Size p3, float p4, BackgroundStyles p5, cd4 p6, cd4 p7, Shape p8, BorderStyles p9, ShadowStyles p10, BadgeStyle p11, Orientation p12, Package p13, ResolvedOffer p14, Integer p15, OfferEligibility p16, Date p17, CountdownComponent$CountFrom p18, List p19, boolean p20, boolean p21, boolean p22, boolean p23, int p24, DefaultConstructorMarker p25) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(0x10000)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(0x100000)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(0x200000)) goto L_29;
      L_29:
      L_2b:
        if (if-eqz(0x400000)) goto L_33;
      L_33:
      L_35:
        if (if-eqz(p24)) goto L_3d;
      L_3d:
      L_3f:
        new StackComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public StackComponentStyle(List p0, Dimension p1, boolean p2, Size p3, float p4, BackgroundStyles p5, cd4 p6, cd4 p7, Shape p8, BorderStyles p9, ShadowStyles p10, BadgeStyle p11, Orientation p12, Package p13, ResolvedOffer p14, Integer p15, OfferEligibility p16, Date p17, CountdownComponent$CountFrom p18, List p19, boolean p20, boolean p21, boolean p22, boolean p23, DefaultConstructorMarker p24) {
        new StackComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static StackComponentStyle copy-h6c5tkY$default(StackComponentStyle p0, List p1, Dimension p2, boolean p3, Size p4, float p5, BackgroundStyles p6, cd4 p7, cd4 p8, Shape p9, BorderStyles p10, ShadowStyles p11, BadgeStyle p12, Orientation p13, Package p14, ResolvedOffer p15, Integer p16, OfferEligibility p17, Date p18, CountdownComponent$CountFrom p19, List p20, boolean p21, boolean p22, boolean p23, boolean p24, int p25, Object p26) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v9)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v10)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v11)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v13)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v14)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v15)) goto L_80;
      L_80:
      L_82:
        if (if-eqz(p1)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(32768)) goto L_97;
      L_97:
      L_99:
        if (if-eqz(0x10000)) goto L_a4;
      L_a4:
      L_a6:
        if (if-eqz(0x20000)) goto L_b1;
      L_b1:
      L_b3:
        if (if-eqz(0x40000)) goto L_be;
      L_be:
      L_c0:
        if (if-eqz(0x80000)) goto L_cb;
      L_cb:
      L_cd:
        if (if-eqz(0x100000)) goto L_d8;
      L_d8:
      L_da:
        if (if-eqz(0x200000)) goto L_e5;
      L_e5:
      L_e7:
        if (if-eqz(0x400000)) goto L_f2;
      L_f2:
      L_f4:
        if (if-eqz(0x800000)) goto L_131;
      L_102:
      L_131:
      L_136:
        p0.copy-h6c5tkY(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return StackComponentStyle.copy-h6c5tkY(..);
    }

    public final List component1() {
        return children;
    }

    public final BorderStyles component10() {
        return border;
    }

    public final ShadowStyles component11() {
        return shadow;
    }

    public final BadgeStyle component12() {
        return badge;
    }

    public final Orientation component13() {
        return scrollOrientation;
    }

    public final Package component14() {
        return rcPackage;
    }

    public final ResolvedOffer component15() {
        return resolvedOffer;
    }

    public final Integer component16() {
        return tabIndex;
    }

    public final OfferEligibility component17() {
        return offerEligibility;
    }

    public final Date component18() {
        return countdownDate;
    }

    public final CountdownComponent$CountFrom component19() {
        return countFrom;
    }

    public final Dimension component2() {
        return dimension;
    }

    public final List component20() {
        return overrides;
    }

    public final boolean component21() {
        return applyTopWindowInsets;
    }

    public final boolean component22() {
        return ignoreHeaderHeight;
    }

    public final boolean component23() {
        return applyBottomWindowInsets;
    }

    public final boolean component24() {
        return applyHorizontalWindowInsets;
    }

    public final boolean component3() {
        return visible;
    }

    public final Size component4() {
        return size;
    }

    public final float component5-D9Ej5fM() {
        return spacing;
    }

    public final BackgroundStyles component6() {
        return background;
    }

    public final cd4 component7() {
        return padding;
    }

    public final cd4 component8() {
        return margin;
    }

    public final Shape component9() {
        return shape;
    }

    public final StackComponentStyle copy-h6c5tkY(List p0, Dimension p1, boolean p2, Size p3, float p4, BackgroundStyles p5, cd4 p6, cd4 p7, Shape p8, BorderStyles p9, ShadowStyles p10, BadgeStyle p11, Orientation p12, Package p13, ResolvedOffer p14, Integer p15, OfferEligibility p16, Date p17, CountdownComponent$CountFrom p18, List p19, boolean p20, boolean p21, boolean p22, boolean p23) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p18.getClass();
        p19.getClass();
        new StackComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new StackComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-nez(v0)) goto L_a;
      L_a:
        Intrinsics.c(children, children);
        if (if-nez(Intrinsics.c(..))) goto L_18;
      L_18:
        Intrinsics.c(dimension, dimension);
        if (if-nez(Intrinsics.c(..))) goto L_24;
      L_24:
        if (if-eq(visible, visible)) goto L_2c;
      L_2c:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_38;
      L_38:
        bf1.d(spacing, spacing);
        if (if-nez(bf1.d(..))) goto L_44;
      L_44:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_50;
      L_50:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
      L_5c:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_68;
      L_68:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_74;
      L_74:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_80;
      L_80:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
      L_8c:
        Intrinsics.c(badge, badge);
        if (if-nez(Intrinsics.c(..))) goto L_98;
      L_98:
        if (if-eq(scrollOrientation, scrollOrientation)) goto L_a0;
      L_a0:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_ab;
      L_ab:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_b6;
      L_b6:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_c1;
      L_c1:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_cc;
      L_cc:
        Intrinsics.c(countdownDate, countdownDate);
        if (if-nez(Intrinsics.c(..))) goto L_d7;
      L_d7:
        if (if-eq(countFrom, countFrom)) goto L_de;
      L_de:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_e9;
      L_e9:
        if (if-eq(applyTopWindowInsets, applyTopWindowInsets)) goto L_f0;
      L_f0:
        if (if-eq(ignoreHeaderHeight, ignoreHeaderHeight)) goto L_f7;
      L_f7:
        if (if-eq(applyBottomWindowInsets, applyBottomWindowInsets)) goto L_fe;
      L_fe:
        if (if-eq(applyHorizontalWindowInsets, applyHorizontalWindowInsets)) goto L_106;
      L_104:
        return 0;
      L_106:
        return 1;
    }

    public final boolean getApplyBottomWindowInsets() {
        return applyBottomWindowInsets;
    }

    public final boolean getApplyHorizontalWindowInsets() {
        return applyHorizontalWindowInsets;
    }

    public final boolean getApplyTopWindowInsets() {
        return applyTopWindowInsets;
    }

    public final BackgroundStyles getBackground() {
        return background;
    }

    public final BadgeStyle getBadge() {
        return badge;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final List getChildren() {
        return children;
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        return countFrom;
    }

    public final Date getCountdownDate() {
        return countdownDate;
    }

    public final Dimension getDimension() {
        return dimension;
    }

    public final boolean getIgnoreHeaderHeight() {
        return ignoreHeaderHeight;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final Orientation getScrollOrientation() {
        return scrollOrientation;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public Size getSize() {
        return size;
    }

    public final float getSpacing-D9Ej5fM() {
        return spacing;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        children.hashCode();
        dimension.hashCode();
        xp5.e(Object.hashCode(..), 31, visible);
        size.hashCode();
        db0.a(Size.hashCode(..), 31, spacing);
        if (if-nez(background)) goto L_2c;
      L_2c:
        0.hashCode();
      L_30:
        padding.hashCode();
        margin.hashCode();
        shape.hashCode();
        if (if-nez(border)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(shadow)) goto L_5c;
      L_5c:
        0.hashCode();
      L_60:
        if (if-nez(badge)) goto L_68;
      L_68:
        0.hashCode();
      L_6c:
        if (if-nez(scrollOrientation)) goto L_74;
      L_74:
        0.hashCode();
      L_78:
        if (if-nez(rcPackage)) goto L_80;
      L_80:
        0.hashCode();
      L_84:
        if (if-nez(resolvedOffer)) goto L_8c;
      L_8c:
        0.hashCode();
      L_90:
        if (if-nez(tabIndex)) goto L_98;
      L_98:
        0.hashCode();
      L_9c:
        if (if-nez(offerEligibility)) goto L_a4;
      L_a4:
        0.hashCode();
      L_a8:
        if (if-nez(countdownDate)) goto L_af;
      L_af:
        countdownDate.hashCode();
      L_b3:
        countFrom.hashCode();
        xp5.d(Object.hashCode(..), 31, overrides);
        xp5.e(xp5.d(..), 31, applyTopWindowInsets);
        xp5.e(xp5.e(..), 31, ignoreHeaderHeight);
        xp5.e(xp5.e(..), 31, applyBottomWindowInsets);
        Boolean.hashCode(applyHorizontalWindowInsets);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StackComponentStyle(children=");
        new StringBuilder(..).append(children);
        new StringBuilder(..).append(", dimension=");
        new StringBuilder(..).append(dimension);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", spacing=");
        g.q(spacing, new StringBuilder(..), ", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", badge=");
        new StringBuilder(..).append(badge);
        new StringBuilder(..).append(", scrollOrientation=");
        new StringBuilder(..).append(scrollOrientation);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", countdownDate=");
        new StringBuilder(..).append(countdownDate);
        new StringBuilder(..).append(", countFrom=");
        new StringBuilder(..).append(countFrom);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", applyTopWindowInsets=");
        new StringBuilder(..).append(applyTopWindowInsets);
        new StringBuilder(..).append(", ignoreHeaderHeight=");
        new StringBuilder(..).append(ignoreHeaderHeight);
        new StringBuilder(..).append(", applyBottomWindowInsets=");
        new StringBuilder(..).append(applyBottomWindowInsets);
        new StringBuilder(..).append(", applyHorizontalWindowInsets=");
        sx2.s(new StringBuilder(..), applyHorizontalWindowInsets, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StickyFooterComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StickyFooterComponentStyle {
    public static final int $stable;
    private final Size size;
    private final StackComponentStyle stackComponentStyle;
    private final boolean visible;

    public StickyFooterComponentStyle(StackComponentStyle p0) {
        p0.getClass();
        new Object();
        stackComponentStyle = p0;
        p0.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p0.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public static StickyFooterComponentStyle copy$default(StickyFooterComponentStyle p0, StackComponentStyle p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stackComponentStyle);
        return StickyFooterComponentStyle.copy(..);
    }

    public final StackComponentStyle component1() {
        return stackComponentStyle;
    }

    public final StickyFooterComponentStyle copy(StackComponentStyle p0) {
        p0.getClass();
        new StickyFooterComponentStyle(p0);
        return new StickyFooterComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stackComponentStyle, stackComponentStyle);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStackComponentStyle() {
        return stackComponentStyle;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        stackComponentStyle.hashCode();
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StickyFooterComponentStyle(stackComponentStyle=");
        new StringBuilder(..).append(stackComponentStyle);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StyleFactory {
    public static final int $stable = 0;
    public static final StyleFactory$Companion Companion = null;
    private static final Shape$Rectangle DEFAULT_SHAPE = null;
    private static final float DEFAULT_SPACING = 0.0f;
    private static final boolean DEFAULT_VISIBILITY = true;
    private final Map colorAliases;
    private final Map fontAliases;
    private final NonEmptyMap localizations;
    private final Offering offering;
    private final boolean stripRules;
    private final NonEmptyMap variableLocalizations;

    static <clinit>() {
        new StyleFactory$Companion(0);
        Companion = new StyleFactory$Companion(..);
        new Shape$Rectangle(0, 1, 0);
        DEFAULT_SHAPE = new Shape$Rectangle(..);
        return;
    }

    public StyleFactory(NonEmptyMap p0, Map p1, Map p2, NonEmptyMap p3, Offering p4, boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        localizations = p0;
        colorAliases = p1;
        fontAliases = p2;
        variableLocalizations = p3;
        offering = p4;
        stripRules = p5;
        return;
    }

    public StyleFactory(NonEmptyMap p0, Map p1, Map p2, NonEmptyMap p3, Offering p4, boolean p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        new StyleFactory(p0, p1, p2, p3, p4, 0);
        return;
    }

    public static final Result access$createBackgroundStyles(StyleFactory p0, Background p1, ColorScheme p2) {
        p0.createBackgroundStyles(p1, p2);
        return StyleFactory.createBackgroundStyles(..);
    }

    public static final Result access$createStackComponentStyle(StyleFactory p0, StyleFactory$StyleFactoryScope p1, StackComponent p2) {
        p0.createStackComponentStyle(p1, p2);
        return StyleFactory.createStackComponentStyle(..);
    }

    public static final Result access$createTabsComponentStyleTab(StyleFactory p0, StyleFactory$StyleFactoryScope p1, TabsComponent$Tab p2, TabControlStyle p3, int p4) {
        p0.createTabsComponentStyleTab(p1, p2, p3, p4);
        return StyleFactory.createTabsComponentStyleTab(..);
    }

    public static final Result access$createTabsComponentStyleTabControl(StyleFactory p0, StyleFactory$StyleFactoryScope p1, TabsComponent$TabControl p2) {
        p0.createTabsComponentStyleTabControl(p1, p2);
        return StyleFactory.createTabsComponentStyleTabControl(..);
    }

    public static final Result access$createTabsComponentStyleTabs(StyleFactory p0, StyleFactory$StyleFactoryScope p1, List p2, TabControlStyle p3) {
        p0.createTabsComponentStyleTabs(p1, p2, p3);
        return StyleFactory.createTabsComponentStyleTabs(..);
    }

    public static final Map access$getColorAliases$p(StyleFactory p0) {
        return colorAliases;
    }

    public static final Shape$Rectangle access$getDEFAULT_SHAPE$cp() {
        return StyleFactory.DEFAULT_SHAPE;
    }

    public static final Map access$getFontAliases$p(StyleFactory p0) {
        return fontAliases;
    }

    public static final NonEmptyMap access$getLocalizations$p(StyleFactory p0) {
        return localizations;
    }

    public static final boolean access$getStripRules$p(StyleFactory p0) {
        return stripRules;
    }

    public static final Result access$withLocalizedOverrides-TDPsjl0(StyleFactory p0, ThemeImageUrls p1, String p2) {
        p0.withLocalizedOverrides-TDPsjl0(p1, p2);
        return StyleFactory.withLocalizedOverrides-TDPsjl0(..);
    }

    public static final Result access$withLocalizedOverrides-TDPsjl0(StyleFactory p0, ThemeVideoUrls p1, String p2) {
        p0.withLocalizedOverrides-TDPsjl0(p1, p2);
        return StyleFactory.withLocalizedOverrides-TDPsjl0(..);
    }

    private final Result buttonComponentStyleUrlDestination-xW_dp2A(String p0, ButtonComponent$UrlMethod p1, String p2) {
        LocalizationKt.stringForAllLocales-7v81vok(localizations, p0);
        if (if-eqz(p0)) goto L_1e;
        Result$Success.getValue();
        new ButtonComponentStyle$Action$NavigateTo$Destination$Url(Result$Success.getValue(..), p1, p2);
        new Result$Success(new ButtonComponentStyle$Action$NavigateTo$Destination$Url(..));
      L_1e:
        if (if-eqz(new ButtonComponentStyle$Action$NavigateTo$Destination$Url(..))) goto L_5b;
      L_22:
        if (if-eqz(new ButtonComponentStyle$Action$NavigateTo$Destination$Url(..))) goto L_52;
        new Result$Success(..).getValue();
        Result$Success.getValue(..).getMethod();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_4b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4b;
        if (if-eq(Enum.ordinal(..), 3)) goto L_4b;
        if (if-ne(Enum.ordinal(..), 4)) goto L_47;
      L_47:
        ra0.d();
        return 0;
      L_4b:
      L_4c:
        new Result$Success(4);
        return new Result$Success(..);
      L_52:
        if (if-eqz(Enum.ordinal(..))) goto L_57;
        return new Result$Success(..);
      L_57:
        ra0.d();
        return 4;
      L_5b:
        ra0.d();
        return 4;
    }

    private final Result convertAction(StyleFactory$StyleFactoryScope p0, ButtonComponent$Action p1) {
        if (if-eqz(v0)) goto L_c;
        new Result$Success(ButtonComponentStyle$Action$NavigateBack.INSTANCE);
        return new Result$Success(..);
      L_c:
        if (if-eqz(v0)) goto L_18;
        new Result$Success(ButtonComponentStyle$Action$RestorePurchases.INSTANCE);
        return new Result$Success(..);
      L_18:
        if (if-eqz(v0)) goto L_5e;
        p1.getDestination();
        if (if-eqz(v0)) goto L_38;
        ButtonComponent$Destination$Sheet.getStack();
        if (if-nez(ButtonComponent$Destination$Sheet.getStack(..))) goto L_38;
        new Result$Success(ButtonComponentStyle$Action$NoOp.INSTANCE);
        return new Result$Success(..);
      L_38:
        new Result$Success(..).convertDestination(ButtonComponentStyle$Action$NoOp.INSTANCE, ButtonComponent$Action$NavigateTo.getDestination(..));
        if (if-eqz(ButtonComponentStyle$Action$NoOp.INSTANCE)) goto L_55;
        StyleFactory.convertDestination(..).getValue();
        if (if-eqz(Result$Success.getValue(..))) goto L_4f;
        new ButtonComponentStyle$Action$NavigateTo(Result$Success.getValue(..));
      L_4f:
        new Result$Success(new ButtonComponentStyle$Action$NavigateTo(..));
        return new Result$Success(..);
      L_55:
        if (if-eqz(ButtonComponentStyle$Action$NoOp.INSTANCE)) goto L_5a;
        return new Result$Success(..);
      L_5a:
        ra0.d();
        return new ButtonComponentStyle$Action$NavigateTo(..);
      L_5e:
        if (if-eqz(new Result$Success(..))) goto L_6a;
        new Result$Success(ButtonComponentStyle$Action$WorkflowTrigger.INSTANCE);
        return new Result$Success(..);
      L_6a:
        if (if-eqz(new Result$Success(..))) goto L_76;
        new Result$Success(ButtonComponentStyle$Action$CloseWorkflow.INSTANCE);
        return new Result$Success(..);
      L_76:
        if (if-eqz(new Result$Success(..))) goto L_80;
        new Result$Success(new ButtonComponentStyle$Action$NavigateTo(..));
        return new Result$Success(..);
      L_80:
        ra0.d();
        return new ButtonComponentStyle$Action$NavigateTo(..);
    }

    private final Result convertDestination(StyleFactory$StyleFactoryScope p0, ButtonComponent$Destination p1) {
        if (if-eqz(v0)) goto L_c;
        new Result$Success(ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter.INSTANCE);
        return new Result$Success(..);
      L_c:
        if (if-eqz(v0)) goto L_21;
        p1.getUrlLid-z7Tp-4o();
        p1.getMethod();
        new Result$Success(..).buttonComponentStyleUrlDestination-xW_dp2A(ButtonComponent$Destination$PrivacyPolicy.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$PrivacyPolicy.getMethod(..), "navigate_to_privacy_policy");
        return StyleFactory.buttonComponentStyleUrlDestination-xW_dp2A(..);
      L_21:
        if (if-eqz("navigate_to_privacy_policy")) goto L_36;
        ButtonComponent$Destination$Terms.getUrlLid-z7Tp-4o();
        ButtonComponent$Destination$Terms.getMethod();
        StyleFactory.buttonComponentStyleUrlDestination-xW_dp2A(ButtonComponent$Destination$Terms.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$Terms.getMethod(..), "navigate_to_terms");
        return StyleFactory.buttonComponentStyleUrlDestination-xW_dp2A(..);
      L_36:
        if (if-eqz("navigate_to_terms")) goto L_4b;
        ButtonComponent$Destination$Url.getUrlLid-z7Tp-4o();
        ButtonComponent$Destination$Url.getMethod();
        StyleFactory.buttonComponentStyleUrlDestination-xW_dp2A(ButtonComponent$Destination$Url.getUrlLid-z7Tp-4o(..), ButtonComponent$Destination$Url.getMethod(..), "navigate_to_url");
        return StyleFactory.buttonComponentStyleUrlDestination-xW_dp2A(..);
      L_4b:
        if (if-eqz("navigate_to_url")) goto L_dd;
        ButtonComponent$Destination$Sheet.getStack();
        if (if-nez(ButtonComponent$Destination$Sheet.getStack(..))) goto L_65;
        Logger.INSTANCE.e("Sheet destination reached convertDestination without a stack.");
        new Result$Success(0);
        return new Result$Success(..);
      L_65:
        new Result$Success(..).createStackComponentStyle("Sheet destination reached convertDestination without a stack.", ButtonComponent$Destination$Sheet.getStack(..));
        if (if-eqz(ButtonComponent$Destination$Sheet.getStack(..))) goto L_83;
        Result$Success.getValue();
        StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(Result$Success.getValue(..), 1);
        new Result$Success(StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(..));
      L_83:
        if (if-eqz(new Result$Success(..))) goto L_d9;
      L_87:
        if (if-eqz(new Result$Success(..))) goto L_a0;
        new Result$Success(..).getValue();
        StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(Result$Success.getValue(..), 1);
        new Result$Success(StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(..));
      L_a0:
        if (if-eqz(new Result$Success(..))) goto L_d5;
      L_a4:
        if (if-eqz(new Result$Success(..))) goto L_cc;
        new Result$Success(..).getValue();
        ButtonComponent$Destination$Sheet.getId();
        ButtonComponent$Destination$Sheet.getName();
        ButtonComponent$Destination$Sheet.getBackgroundBlur();
        ButtonComponent$Destination$Sheet.getSize();
        new ButtonComponentStyle$Action$NavigateTo$Destination$Sheet(ButtonComponent$Destination$Sheet.getId(..), ButtonComponent$Destination$Sheet.getName(..), Result$Success.getValue(..), ButtonComponent$Destination$Sheet.getBackgroundBlur(..), ButtonComponent$Destination$Sheet.getSize(..));
        new Result$Success(new ButtonComponentStyle$Action$NavigateTo$Destination$Sheet(..));
        return new Result$Success(..);
      L_cc:
        if (if-eqz(new Result$Success(..))) goto L_d1;
        return new Result$Success(..);
      L_d1:
        ra0.d();
        return ButtonComponent$Destination$Sheet.getId(..);
      L_d5:
        ra0.d();
        return ButtonComponent$Destination$Sheet.getId(..);
      L_d9:
        ra0.d();
        return ButtonComponent$Destination$Sheet.getId(..);
      L_dd:
        if (if-eqz(new Result$Success(..))) goto L_e7;
        new Result$Success(ButtonComponent$Destination$Sheet.getId(..));
        return new Result$Success(..);
      L_e7:
        ra0.d();
        return ButtonComponent$Destination$Sheet.getId(..);
    }

    private final Result convertPurchaseButtonMethod(StyleFactory$StyleFactoryScope p0, PurchaseButtonComponent$Method p1) {
        if (if-nez(p1)) goto L_15;
        p0.getRcPackage();
        p0.getResolvedOffer();
        new ButtonComponentStyle$Action$PurchasePackage(StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..));
        new Result$Success(new ButtonComponentStyle$Action$PurchasePackage(..));
        return new Result$Success(..);
      L_15:
        if (if-eqz(StyleFactory$StyleFactoryScope.getRcPackage(..))) goto L_2c;
        StyleFactory$StyleFactoryScope.getRcPackage();
        StyleFactory$StyleFactoryScope.getResolvedOffer();
        new ButtonComponentStyle$Action$PurchasePackage(StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..));
        new Result$Success(new ButtonComponentStyle$Action$PurchasePackage(..));
        return new Result$Success(..);
      L_2c:
        if (if-eqz(StyleFactory$StyleFactoryScope.getRcPackage(..))) goto L_54;
        StyleFactory$StyleFactoryScope.getRcPackage();
        PurchaseButtonComponent$Method$WebCheckout.getAutoDismiss();
        if (if-eqz(PurchaseButtonComponent$Method$WebCheckout.getAutoDismiss(..))) goto L_45;
        Boolean.booleanValue();
      L_45:
        PurchaseButtonComponent$Method$WebCheckout.getOpenMethod();
        if (if-nez(PurchaseButtonComponent$Method$WebCheckout.getOpenMethod(..))) goto L_4d;
      L_4d:
        new ButtonComponentStyle$Action$WebCheckout(StyleFactory$StyleFactoryScope.getRcPackage(..), Boolean.booleanValue(..), ButtonComponent$UrlMethod.EXTERNAL_BROWSER);
        new Result$Success(new ButtonComponentStyle$Action$WebCheckout(..));
        return new Result$Success(..);
      L_54:
        if (if-eqz(new ButtonComponentStyle$Action$WebCheckout(..))) goto L_77;
        PurchaseButtonComponent$Method$WebProductSelection.getAutoDismiss();
        if (if-eqz(PurchaseButtonComponent$Method$WebProductSelection.getAutoDismiss(..))) goto L_68;
        Boolean.booleanValue();
      L_68:
        PurchaseButtonComponent$Method$WebProductSelection.getOpenMethod();
        if (if-nez(PurchaseButtonComponent$Method$WebProductSelection.getOpenMethod(..))) goto L_70;
      L_70:
        new ButtonComponentStyle$Action$WebProductSelection(Boolean.booleanValue(..), ButtonComponent$UrlMethod.EXTERNAL_BROWSER);
        new Result$Success(new ButtonComponentStyle$Action$WebProductSelection(..));
        return new Result$Success(..);
      L_77:
        if (if-eqz(PurchaseButtonComponent$Method$WebProductSelection.getAutoDismiss(..))) goto L_dd;
        PurchaseButtonComponent$Method$CustomWebCheckout.getCustomUrl();
        PurchaseButtonComponent$CustomUrl.getUrlLid-z7Tp-4o();
        LocalizationKt.stringForAllLocales-7v81vok(localizations, PurchaseButtonComponent$CustomUrl.getUrlLid-z7Tp-4o(..));
        if (if-eqz(PurchaseButtonComponent$CustomUrl.getUrlLid-z7Tp-4o(..))) goto L_d4;
        Result$Success.getValue();
        PurchaseButtonComponent$Method$CustomWebCheckout.getAutoDismiss();
        if (if-eqz(PurchaseButtonComponent$Method$CustomWebCheckout.getAutoDismiss(..))) goto L_a5;
        Boolean.booleanValue();
      L_a5:
        PurchaseButtonComponent$Method$CustomWebCheckout.getOpenMethod();
        if (if-nez(PurchaseButtonComponent$Method$CustomWebCheckout.getOpenMethod(..))) goto L_ae;
      L_ae:
        StyleFactory$StyleFactoryScope.getRcPackage();
        PurchaseButtonComponent$Method$CustomWebCheckout.getCustomUrl();
        PurchaseButtonComponent$CustomUrl.getPackageParam();
        PurchaseButtonComponent$Method$CustomWebCheckout.getCustomUrl();
        PurchaseButtonComponent$CustomUrl.getAppUserIdParam();
        PurchaseButtonComponent$Method$CustomWebCheckout.getCustomUrl();
        PurchaseButtonComponent$CustomUrl.getEnvParam();
        new ButtonComponentStyle$Action$CustomWebCheckout(Result$Success.getValue(..), Boolean.booleanValue(..), ButtonComponent$UrlMethod.EXTERNAL_BROWSER, StyleFactory$StyleFactoryScope.getRcPackage(..), PurchaseButtonComponent$CustomUrl.getPackageParam(..), PurchaseButtonComponent$CustomUrl.getAppUserIdParam(..), PurchaseButtonComponent$CustomUrl.getEnvParam(..));
        new Result$Success(new ButtonComponentStyle$Action$CustomWebCheckout(..));
        return new Result$Success(..);
      L_d4:
        if (if-eqz(new ButtonComponentStyle$Action$WebProductSelection(..))) goto L_d9;
        return new Result$Success(..);
      L_d9:
        ra0.d();
        return new ButtonComponentStyle$Action$CustomWebCheckout(..);
      L_dd:
        if (if-eqz(new Result$Success(..))) goto L_fb;
        Logger.INSTANCE.e("Unknown purchase button method. Defaulting to purchasing current/default package.");
        StyleFactory$StyleFactoryScope.getRcPackage();
        StyleFactory$StyleFactoryScope.getResolvedOffer();
        new ButtonComponentStyle$Action$PurchasePackage(StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..));
        new Result$Success(new ButtonComponentStyle$Action$PurchasePackage(..));
        return new Result$Success(..);
      L_fb:
        ra0.d();
        return new ButtonComponentStyle$Action$CustomWebCheckout(..);
    }

    public static Result create$default(StyleFactory p0, PaywallComponent p1, boolean p2, boolean p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        p0.create(p1, 1, 0, 0);
        return StyleFactory.create(..);
    }

    private final Result createBackgroundStyles(Background p0, ColorScheme p1) {
        if (if-eqz(p0)) goto L_c;
        BackgroundStyleKt.toBackgroundStyles(p0, colorAliases);
        if (if-nez(BackgroundStyleKt.toBackgroundStyles(..))) goto L_b;
      L_b:
        return BackgroundStyleKt.toBackgroundStyles(..);
      L_c:
        if (if-eqz(p1)) goto L_3b;
        ColorStyleKt.toColorStyles(p1, colorAliases);
        if (if-eqz(ColorStyleKt.toColorStyles(..))) goto L_3b;
        if (if-eqz(p1)) goto L_31;
        ColorStyleKt.toColorStyles(..).getValue();
        BackgroundStyles$Color.constructor-impl(Result$Success.getValue(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new Result$Success(BackgroundStyles$Color.box-impl(..));
      L_31:
        if (if-eqz(p1)) goto L_37;
      L_37:
        ra0.d();
        return BackgroundStyles$Color.box-impl(..);
      L_3b:
        ResultKt.orSuccessfullyNull(BackgroundStyles$Color.box-impl(..));
        return ResultKt.orSuccessfullyNull(..);
    }

    private final Result createButtonComponentStyleOrNull(StyleFactory$StyleFactoryScope p0, ButtonComponent p1) {
        p1.getStack();
        StyleFactory.createStackComponentStyle(p0, ButtonComponent.getStack(..));
        p1.getAction();
        StyleFactory.convertAction(p0, ButtonComponent.getAction(..));
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_48;
        new Result$Error(sx2.d(..));
      L_48:
        Object.getClass();
        Result$Success.getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        if (if-eqz(Result$Success.getValue(..))) goto L_8c;
        p1.getTransition();
        p1.getName();
        p1.getId();
        new ButtonComponentStyle(Result$Success.getValue(..), Result$Success.getValue(..), ButtonComponent.getTransition(..), ButtonComponent.getName(..), ButtonComponent.getId(..));
      L_8c:
      L_8d:
        new Result$Success(0);
      L_92:
        if (if-eqz(Result$Success.getValue(..))) goto L_c9;
        new Result$Success(..).getValue();
        if (if-eqz(Result$Success.getValue(..))) goto L_a4;
        Result$Success.getValue(..).getAction();
      L_a4:
        if (if-eqz(Result$Success.getValue(..))) goto L_c3;
        Result$Success.getValue(..).getComponentId();
        if (if-nez(ButtonComponentStyle.getComponentId(..))) goto L_c3;
        p1.getName();
        new PaywallValidationError$WorkflowButtonMissingComponentId(ButtonComponent.getName(..));
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$WorkflowButtonMissingComponentId(..), ButtonComponent.getName(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
        return new Result$Error(..);
      L_c3:
        new Result$Success(new Result$Error(..));
        return new Result$Success(..);
      L_c9:
        if (if-eqz(new Result$Success(..))) goto L_ce;
        return new Result$Error(..);
      L_ce:
        ra0.d();
        return ButtonComponentStyle.getAction(..);
    }

    private final Result createCarouselComponentStyle(StyleFactory$StyleFactoryScope p0, CarouselComponent p1) {
        p1.getOverrides();
        new StyleFactory$createCarouselComponentStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(CarouselComponent.getOverrides(..), stripRules, new StyleFactory$createCarouselComponentStyle$1(..));
        if (if-eqz(stripRules)) goto L_19;
      L_19:
        if (if-eqz(stripRules)) goto L_1fd;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_31:
        p1.getPages();
        ok0.p(CarouselComponent.getPages(..), 10);
        new ArrayList(ok0.p(..));
        CarouselComponent.getPages(..).iterator();
      L_44:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5a;
        Iterable.iterator(..).next();
        StyleFactory.createStackComponentStyle(p0, Iterator.next(..));
        new ArrayList(..).add(StyleFactory.createStackComponentStyle(..));
      L_5a:
        new ArrayList();
        new ArrayList();
        new ArrayList(..).iterator();
      L_6a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9c;
        Iterable.iterator(..).next();
        if (if-eqz(v8)) goto L_8c;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_6a;
        Iterator.next(..).getValue();
        new ArrayList(..).add(Result$Success.getValue(..));
      L_8c:
        if (if-eqz(List.isEmpty(..))) goto L_6a;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_9c:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_a9;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_a9:
        new Result$Success(new Result$Error(..));
      L_af:
        p1.getBorder();
        if (if-eqz(CarouselComponent.getBorder(..))) goto L_bc;
        BorderStyleKt.toBorderStyles(CarouselComponent.getBorder(..), colorAliases);
      L_bc:
      L_bd:
        ResultKt.orSuccessfullyNull(0);
        p1.getShadow();
        if (if-eqz(CarouselComponent.getShadow(..))) goto L_ce;
        ShadowStyleKt.toShadowStyles(CarouselComponent.getShadow(..), colorAliases);
      L_ce:
      L_cf:
        ResultKt.orSuccessfullyNull(0);
        p1.getBackground();
        p1.getBackgroundColor();
        StyleFactory.createBackgroundStyles(CarouselComponent.getBackground(..), CarouselComponent.getBackgroundColor(..));
        p1.getPageControl();
        if (if-eqz(CarouselComponent.getPageControl(..))) goto L_eb;
        PageControlExtensionsKt.toPageControlStyles(CarouselComponent.getPageControl(..), colorAliases);
      L_eb:
        ResultKt.orSuccessfullyNull(PageControlExtensionsKt.toPageControlStyles(..));
        sx2.d(v0);
        if (if-eqz(sx2.d(..))) goto L_ff;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_ff:
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        p1.getPages();
        ok0.p(CarouselComponent.getPages(..), 10);
        new ArrayList(ok0.p(..));
        CarouselComponent.getPages(..).iterator();
      L_157:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_16b;
        Iterable.iterator(..).next();
        Iterator.next(..).getName();
        new ArrayList(..).add(StackComponent.getName(..));
      L_16b:
        p1.getInitialPageIndex();
        if (if-eqz(CarouselComponent.getInitialPageIndex(..))) goto L_179;
        Integer.intValue();
      L_179:
      L_17a:
        p1.getPageAlignment();
        AlignmentKt.toAlignment(CarouselComponent.getPageAlignment(..));
        p1.getVisible();
        if (if-eqz(CarouselComponent.getVisible(..))) goto L_190;
        CarouselComponent.getVisible(..).booleanValue();
      L_190:
      L_192:
        p1.getSize();
        p1.getPagePeek();
        if (if-eqz(CarouselComponent.getPagePeek(..))) goto L_1a5;
        CarouselComponent.getPagePeek(..).intValue();
      L_1a5:
      L_1a7:
        p1.getPageSpacing();
        if (if-eqz(CarouselComponent.getPageSpacing(..))) goto L_1b1;
        CarouselComponent.getPageSpacing(..).floatValue();
      L_1b1:
        p1.getPadding();
        PaddingKt.toPaddingValues(CarouselComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(CarouselComponent.getMargin(..), 1);
        p1.getShape();
        if (if-nez(CarouselComponent.getShape(..))) goto L_1cb;
      L_1cb:
        p1.getLoop();
        if (if-eqz(CarouselComponent.getLoop(..))) goto L_1d7;
        CarouselComponent.getLoop(..).booleanValue();
      L_1d7:
        p1.getAutoAdvance();
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        p1.getName();
        new CarouselComponentStyle(Result$Success.getValue(..), new ArrayList(..), 0, AlignmentKt.toAlignment(..), 1, CarouselComponent.getSize(..), 0, Float.floatValue(..), Result$Success.getValue(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), StyleFactory.DEFAULT_SHAPE, Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(new CarouselComponentStyle(..));
        return new Result$Success(..);
      L_1fd:
        ra0.d();
        return Float.floatValue(..);
    }

    private final Result createCountdownComponentStyle(StyleFactory$StyleFactoryScope p0, CountdownComponent p1) {
        p1.getStyle();
        CountdownComponent.getStyle(..).getDate();
        p1.getCountFrom();
        new StyleFactory$createCountdownComponentStyle$1(this, p1);
        p0.withCountdown(CountdownComponent$CountdownStyle.getDate(..), CountdownComponent.getCountFrom(..), new StyleFactory$createCountdownComponentStyle$1(..));
        return StyleFactory$StyleFactoryScope.withCountdown(..);
    }

    private final Result createHeaderComponentStyle(StyleFactory$StyleFactoryScope p0, HeaderComponent p1) {
        new StyleFactory$createHeaderComponentStyle$1(this, p1);
        p0.withSelectedScope(0, 0, new StyleFactory$createHeaderComponentStyle$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
    }

    private final Result createIconComponentStyle(StyleFactory$StyleFactoryScope p0, IconComponent p1) {
        p1.getOverrides();
        new StyleFactory$createIconComponentStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(IconComponent.getOverrides(..), stripRules, new StyleFactory$createIconComponentStyle$1(..));
        if (if-eqz(stripRules)) goto L_18;
      L_18:
        if (if-eqz(stripRules)) goto L_ff;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_30:
        p1.getColor();
        if (if-eqz(IconComponent.getColor(..))) goto L_3d;
        ColorStyleKt.toColorStyles(IconComponent.getColor(..), colorAliases);
      L_3d:
      L_3e:
        ResultKt.orSuccessfullyNull(0);
        p1.getIconBackground();
        if (if-eqz(IconComponent.getIconBackground(..))) goto L_4e;
        IconComponentStyleKt.toBackground(IconComponent.getIconBackground(..), colorAliases);
      L_4e:
        ResultKt.orSuccessfullyNull(IconComponentStyleKt.toBackground(..));
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_83;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_83:
        new Result$Error(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p1.getBaseUrl();
        p1.getIconName();
        p1.getFormats();
        p1.getVisible();
        if (if-eqz(IconComponent.getVisible(..))) goto L_d1;
        IconComponent.getVisible(..).booleanValue();
      L_d1:
      L_d2:
        p1.getSize();
        p1.getPadding();
        PaddingKt.toPaddingValues(IconComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(IconComponent.getMargin(..), 1);
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        new IconComponentStyle(IconComponent.getBaseUrl(..), IconComponent.getIconName(..), IconComponent.getFormats(..), 1, IconComponent.getSize(..), Result$Success.getValue(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), Result$Success.getValue(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..), StyleFactory$StyleFactoryScope.getOfferEligibility(..), Result$Success.getValue(..));
        new Result$Success(new IconComponentStyle(..));
        return new Result$Success(..);
      L_ff:
        ra0.d();
        return Result$Success.getValue(..);
    }

    private final Result createImageComponentStyle(StyleFactory$StyleFactoryScope p0, ImageComponent p1) {
        p1.getSource();
        p1.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.withLocalizedOverrides-TDPsjl0(ImageComponent.getSource(..), ImageComponent.getOverrideSourceLid-sa7TU9Q(..));
        p1.getOverrides();
        new StyleFactory$createImageComponentStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(ImageComponent.getOverrides(..), stripRules, new StyleFactory$createImageComponentStyle$1(..));
        if (if-eqz(stripRules)) goto L_24;
      L_24:
        if (if-eqz(stripRules)) goto L_12e;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_3c:
        p1.getColorOverlay();
        if (if-eqz(ImageComponent.getColorOverlay(..))) goto L_49;
        ColorStyleKt.toColorStyles(ImageComponent.getColorOverlay(..), colorAliases);
      L_49:
      L_4a:
        ResultKt.orSuccessfullyNull(0);
        p1.getBorder();
        if (if-eqz(ImageComponent.getBorder(..))) goto L_5b;
        BorderStyleKt.toBorderStyles(ImageComponent.getBorder(..), colorAliases);
      L_5b:
      L_5c:
        ResultKt.orSuccessfullyNull(0);
        p1.getShadow();
        if (if-eqz(ImageComponent.getShadow(..))) goto L_6d;
        ShadowStyleKt.toShadowStyles(ImageComponent.getShadow(..), colorAliases);
      L_6d:
      L_6e:
        ResultKt.orSuccessfullyNull(0);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_99;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_99:
        Object.getClass();
        Result$Success.getValue();
        new Result$Error(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        p1.getVisible();
        if (if-eqz(ImageComponent.getVisible(..))) goto L_e9;
        ImageComponent.getVisible(..).booleanValue();
      L_e9:
      L_ea:
        p1.getSize();
        p1.getPadding();
        PaddingKt.toPaddingValues(ImageComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(ImageComponent.getMargin(..), 1);
        p1.getMaskShape();
        if (if-eqz(ImageComponent.getMaskShape(..))) goto L_108;
        ShapeKt.toShape(ImageComponent.getMaskShape(..));
      L_108:
        p1.getFitMode();
        FitModeKt.toContentScale(ImageComponent.getFitMode(..));
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        p0.getIgnoreTopWindowInsets();
        new ImageComponentStyle(Result$Success.getValue(..), 1, ImageComponent.getSize(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), ShapeKt.toShape(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), FitModeKt.toContentScale(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..), StyleFactory$StyleFactoryScope.getOfferEligibility(..), Result$Success.getValue(..));
        new Result$Success(new ImageComponentStyle(..));
        return new Result$Success(..);
      L_12e:
        ra0.d();
        return ShapeKt.toShape(..);
    }

    private final Result createInternal(StyleFactory$StyleFactoryScope p0, PaywallComponent p1) {
        p0.recordComponent(p1);
        if (if-eqz(v0)) goto L_e;
        StyleFactory.createButtonComponentStyleOrNull(p0, p1);
        return StyleFactory.createButtonComponentStyleOrNull(..);
      L_e:
        if (if-eqz(v0)) goto L_19;
        StyleFactory.createImageComponentStyle(p0, p1);
        return StyleFactory.createImageComponentStyle(..);
      L_19:
        if (if-eqz(v0)) goto L_24;
        StyleFactory.createPackageComponentStyle(p0, p1);
        return StyleFactory.createPackageComponentStyle(..);
      L_24:
        if (if-eqz(v0)) goto L_2f;
        StyleFactory.createPurchaseButtonComponentStyle(p0, p1);
        return StyleFactory.createPurchaseButtonComponentStyle(..);
      L_2f:
        if (if-eqz(v0)) goto L_3a;
        StyleFactory.createStackComponentStyle(p0, p1);
        return StyleFactory.createStackComponentStyle(..);
      L_3a:
        if (if-eqz(v0)) goto L_45;
        StyleFactory.createHeaderComponentStyle(p0, p1);
        return StyleFactory.createHeaderComponentStyle(..);
      L_45:
        if (if-eqz(v0)) goto L_50;
        StyleFactory.createStickyFooterComponentStyle(p0, p1);
        return StyleFactory.createStickyFooterComponentStyle(..);
      L_50:
        if (if-eqz(v0)) goto L_5b;
        StyleFactory.createTextComponentStyle(p0, p1);
        return StyleFactory.createTextComponentStyle(..);
      L_5b:
        if (if-eqz(v0)) goto L_66;
        StyleFactory.createIconComponentStyle(p0, p1);
        return StyleFactory.createIconComponentStyle(..);
      L_66:
        if (if-eqz(v0)) goto L_71;
        StyleFactory.createTimelineComponentStyle(p0, p1);
        return StyleFactory.createTimelineComponentStyle(..);
      L_71:
        if (if-eqz(v0)) goto L_7c;
        StyleFactory.createCarouselComponentStyle(p0, p1);
        return StyleFactory.createCarouselComponentStyle(..);
      L_7c:
        if (if-eqz(v0)) goto L_87;
        StyleFactory.createTabControlButtonComponentStyle(p0, p1);
        return StyleFactory.createTabControlButtonComponentStyle(..);
      L_87:
        if (if-eqz(v0)) goto L_92;
        StyleFactory.createTabControlToggleComponentStyle(p0, p1);
        return StyleFactory.createTabControlToggleComponentStyle(..);
      L_92:
        if (if-eqz(v0)) goto L_a8;
        p0.getTabControl();
        NonEmptyListKt.nonEmptyListOf(PaywallValidationError$TabControlNotInTab.INSTANCE, 0);
        ResultKt.errorIfNull(StyleFactory$StyleFactoryScope.getTabControl(..), NonEmptyListKt.nonEmptyListOf(..));
        return ResultKt.errorIfNull(..);
      L_a8:
        if (if-eqz(v0)) goto L_b3;
        ResultKt.errorIfNull(..).createTabsComponentStyle(NonEmptyListKt.nonEmptyListOf(..), 0);
        return StyleFactory.createTabsComponentStyle(..);
      L_b3:
        if (if-eqz(v0)) goto L_be;
        StyleFactory.createVideoComponentStyle(NonEmptyListKt.nonEmptyListOf(..), 0);
        return StyleFactory.createVideoComponentStyle(..);
      L_be:
        if (if-eqz(v0)) goto L_c9;
        new Result$Success(0);
        return new Result$Success(..);
      L_c9:
        if (if-eqz(v0)) goto L_d4;
        new Result$Success(..).createWebViewComponentStyle(NonEmptyListKt.nonEmptyListOf(..), 0);
        return StyleFactory.createWebViewComponentStyle(..);
      L_d4:
        if (if-eqz(v0)) goto L_df;
        StyleFactory.createCountdownComponentStyle(NonEmptyListKt.nonEmptyListOf(..), 0);
        return StyleFactory.createCountdownComponentStyle(..);
      L_df:
        ra0.d();
        return 0;
    }

    private final Result createPackageComponentStyle(StyleFactory$StyleFactoryScope p0, PackageComponent p1) {
        p1.getPackageId();
        StyleFactory.getPackageOrNull(offering, PackageComponent.getPackageId(..));
        new Result$Success(StyleFactory.getPackageOrNull(..));
        new Result$Success(..).getValue();
        if (if-nez(Result$Success.getValue(..))) goto L_60;
        offering.getIdentifier();
        p1.getPackageId();
        offering.getAvailablePackages();
        ok0.p(Offering.getAvailablePackages(..), 10);
        new ArrayList(ok0.p(..));
        Offering.getAvailablePackages(..).iterator();
      L_38:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        Iterable.iterator(..).next();
        Iterator.next(..).getIdentifier();
        new ArrayList(..).add(Package.getIdentifier(..));
      L_4c:
        new PaywallValidationError$MissingPackage(Offering.getIdentifier(..), PackageComponent.getPackageId(..), new ArrayList(..));
        PaywallValidationError$MissingPackage.getMessage();
        Logger.INSTANCE.w(PaywallValidationError$MissingPackage.getMessage(..));
        new Result$Success(0);
        return new Result$Success(..);
      L_60:
        PackageComponent.getPackageId(..).getPlayStoreOffer();
        PromoOfferResolver.INSTANCE.resolve(Package.getIdentifier(..), PackageComponent.getPlayStoreOffer(..));
        PackageComponent.getPackageId(..).getOverrides();
        PresentedPartialKt.toPresentedOverrides(PackageComponent.getOverrides(..), stripRules, StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1.INSTANCE);
        if (if-eqz(stripRules)) goto L_7c;
      L_7c:
        if (if-eqz(stripRules)) goto L_d7;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_95:
        PackageExtensionsKt.calculateOfferEligibility(PromoOfferResolver.resolve(..), Package.getIdentifier(..));
        PackageComponent.getPackageId(..).isSelectedByDefault();
        PackageComponent.getPackageId(..).getVisible();
        if (if-eqz(PackageComponent.getVisible(..))) goto L_aa;
        PackageComponent.getVisible(..).booleanValue();
      L_aa:
      L_ab:
        if (if-eqz(v6)) goto L_b3;
      L_b3:
      L_b4:
        if (if-eqz(0)) goto L_bd;
        0.getValue();
      L_bd:
      L_be:
        if (if-nez(0)) goto L_c2;
      L_c2:
        new PaywallState$Loaded$Components$AvailablePackages$Info(Package.getIdentifier(..), PackageComponent.isSelectedByDefault(..), PromoOfferResolver.resolve(..), 1, EmptyList.d, PackageExtensionsKt.calculateOfferEligibility(..));
        new StyleFactory$createPackageComponentStyle$1$1(new Result$Error(..), new Result$Success(..), PackageComponent.getPackageId(..), Package.getIdentifier(..), PromoOfferResolver.resolve(..), PackageExtensionsKt.calculateOfferEligibility(..));
        Logger.INSTANCE.withSelectedScope(new PaywallState$Loaded$Components$AvailablePackages$Info(..), 0, new StyleFactory$createPackageComponentStyle$1$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
      L_d7:
        ra0.d();
        return 0;
    }

    private final Result createPurchaseButtonComponentStyle(StyleFactory$StyleFactoryScope p0, PurchaseButtonComponent p1) {
        p1.getStack();
        StyleFactory.createStackComponentStyle(p0, PurchaseButtonComponent.getStack(..));
        p1.getMethod();
        if (if-nez(PurchaseButtonComponent.getMethod(..))) goto L_1a;
        p1.getAction();
        if (if-eqz(PurchaseButtonComponent.getAction(..))) goto L_19;
        PurchaseButtonComponent$Action.toMethod();
      L_19:
      L_1a:
        StyleFactory.convertPurchaseButtonMethod(p0, 0);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_55;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_55:
        Object.getClass();
        Result$Success.getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p1.getName();
        new ButtonComponentStyle(Result$Success.getValue(..), Result$Success.getValue(..), 0, PurchaseButtonComponent.getName(..), 0, 20, 0);
        new Result$Success(new ButtonComponentStyle(..));
        return new Result$Success(..);
    }

    private final Result createStackComponentStyle(StyleFactory$StyleFactoryScope p0, StackComponent p1) {
        p1.getOverrides();
        new StyleFactory$createStackComponentStyle$1(this, p0);
        PresentedPartialKt.toPresentedOverrides(StackComponent.getOverrides(..), stripRules, new StyleFactory$createStackComponentStyle$1(..));
        if (if-eqz(stripRules)) goto L_1a;
      L_1a:
        if (if-eqz(stripRules)) goto L_1e6;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_33:
        p1.getComponents();
        ok0.p(StackComponent.getComponents(..), 10);
        new ArrayList(ok0.p(..));
        StackComponent.getComponents(..).iterator();
      L_46:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5a;
        Iterable.iterator(..).next();
        StyleFactory.createInternal(p0, Iterator.next(..));
        new ArrayList(..).add(StyleFactory.createInternal(..));
      L_5a:
        new ArrayList();
        new ArrayList();
        new ArrayList(..).iterator();
      L_68:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9a;
        ArrayList.iterator(..).next();
        if (if-eqz(v8)) goto L_8a;
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_68;
        Iterator.next(..).getValue();
        new ArrayList(..).add(Result$Success.getValue(..));
      L_8a:
        if (if-eqz(ArrayList.isEmpty(..))) goto L_68;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_9a:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_a6;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_a6:
        new Result$Success(new Result$Error(..));
      L_ac:
        if (if-eqz(new Result$Success(..))) goto L_c3;
        new Result$Success(..).getValue();
        CollectionsKt.L(Result$Success.getValue(..));
        new Result$Success(CollectionsKt.L(..));
      L_c3:
        if (if-eqz(new Result$Success(..))) goto L_1e2;
      L_c8:
        p1.getBadge();
        if (if-eqz(StackComponent.getBadge(..))) goto L_d8;
        new StyleFactory$createStackComponentStyle$6(this, p0);
        BadgeStyleKt.toBadgeStyle(StackComponent.getBadge(..), new StyleFactory$createStackComponentStyle$6(..));
      L_d8:
      L_d9:
        ResultKt.orSuccessfullyNull(0);
        p1.getBackground();
        p1.getBackgroundColor();
        StyleFactory.createBackgroundStyles(StackComponent.getBackground(..), StackComponent.getBackgroundColor(..));
        p1.getBorder();
        if (if-eqz(StackComponent.getBorder(..))) goto L_f6;
        BorderStyleKt.toBorderStyles(StackComponent.getBorder(..), colorAliases);
      L_f6:
      L_f7:
        ResultKt.orSuccessfullyNull(0);
        p1.getShadow();
        if (if-eqz(StackComponent.getShadow(..))) goto L_108;
        ShadowStyleKt.toShadowStyles(StackComponent.getShadow(..), colorAliases);
      L_108:
      L_109:
        ResultKt.orSuccessfullyNull(0);
        sx2.d(v0);
        if (if-eqz(sx2.d(..))) goto L_11d;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_11d:
        new Result$Error(..).getValue();
        CollectionsKt.L(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        p1.getDimension();
        p1.getVisible();
        if (if-eqz(StackComponent.getVisible(..))) goto L_176;
        StackComponent.getVisible(..).booleanValue();
      L_176:
      L_177:
        p1.getSize();
        p1.getSpacing();
        if (if-eqz(StackComponent.getSpacing(..))) goto L_187;
        StackComponent.getSpacing(..).floatValue();
      L_185:
      L_187:
      L_189:
        p1.getPadding();
        PaddingKt.toPaddingValues(StackComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(StackComponent.getMargin(..), 1);
        p1.getShape();
        if (if-nez(StackComponent.getShape(..))) goto L_1a1;
      L_1a1:
        p1.getOverflow();
        if (if-eqz(StackComponent.getOverflow(..))) goto L_1b1;
        p1.getDimension();
        OverflowExtensionsKt.toOrientation(StackComponent.getOverflow(..), StackComponent.getDimension(..));
      L_1b1:
        new Result$Error(..).getRcPackage();
        new Result$Error(..).getResolvedOffer();
        new Result$Error(..).getTabControlIndex();
        new Result$Error(..).getOfferEligibility();
        new Result$Error(..).getCountdownDate();
        new Result$Error(..).getCountFrom();
        new Result$Error(..).getApplyTopWindowInsets();
        new StackComponentStyle(Result$Success.getValue(..), StackComponent.getDimension(..), 1, StackComponent.getSize(..), Float.floatValue(..), Result$Success.getValue(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), StyleFactory.DEFAULT_SHAPE, Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), OverflowExtensionsKt.toOrientation(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..));
        new Result$Success(new StackComponentStyle(..));
        return new Result$Success(..);
      L_1e2:
        ra0.d();
        return OverflowExtensionsKt.toOrientation(..);
      L_1e6:
        ra0.d();
        return OverflowExtensionsKt.toOrientation(..);
    }

    private final Result createStickyFooterComponentStyle(StyleFactory$StyleFactoryScope p0, StickyFooterComponent p1) {
        new StyleFactory$createStickyFooterComponentStyle$1(this, p1);
        p0.withSelectedScope(0, 0, new StyleFactory$createStickyFooterComponentStyle$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
    }

    private final Result createTabControlButtonComponentStyle(StyleFactory$StyleFactoryScope p0, TabControlButtonComponent p1) {
        p1.getTabIndex();
        Integer.valueOf(TabControlButtonComponent.getTabIndex(..));
        new StyleFactory$createTabControlButtonComponentStyle$1(this, p1);
        p0.withSelectedScope(0, Integer.valueOf(..), new StyleFactory$createTabControlButtonComponentStyle$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
    }

    private final Result createTabControlToggleComponentStyle(StyleFactory$StyleFactoryScope p0, TabControlToggleComponent p1) {
        p1.getThumbColorOn();
        ColorStyleKt.toColorStyles(TabControlToggleComponent.getThumbColorOn(..), colorAliases);
        p1.getThumbColorOff();
        ColorStyleKt.toColorStyles(TabControlToggleComponent.getThumbColorOff(..), colorAliases);
        p1.getTrackColorOn();
        ColorStyleKt.toColorStyles(TabControlToggleComponent.getTrackColorOn(..), colorAliases);
        p1.getTrackColorOff();
        ColorStyleKt.toColorStyles(TabControlToggleComponent.getTrackColorOff(..), colorAliases);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_55;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_55:
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p1.getDefaultValue();
        if (if-eqz(TabControlToggleComponent.getDefaultValue(..))) goto L_9c;
        Integer.valueOf(1);
      L_9c:
        Integer.valueOf(0);
      L_a0:
        p0.setDefaultTabIndex(Integer.valueOf(..));
        p0.getEnclosingTabsComponentName();
        if (if-nez(StyleFactory$StyleFactoryScope.getEnclosingTabsComponentName(..))) goto L_af;
        p1.getName();
      L_af:
        new TabControlToggleComponentStyle(Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), TabControlToggleComponent.getName(..));
        new Result$Success(new TabControlToggleComponentStyle(..));
        return new Result$Success(..);
    }

    private final Result createTabsComponentStyle(StyleFactory$StyleFactoryScope p0, TabsComponent p1) {
        p1.getName();
        p1.getTabs();
        p1.getDefaultTabId();
        new StyleFactory$createTabsComponentStyle$1(this, p1);
        p0.withTabsInteractionContext(TabsComponent.getName(..), TabsComponent.getTabs(..), TabsComponent.getDefaultTabId(..), new StyleFactory$createTabsComponentStyle$1(..));
        return StyleFactory$StyleFactoryScope.withTabsInteractionContext(..);
    }

    private final Result createTabsComponentStyleTab(StyleFactory$StyleFactoryScope p0, TabsComponent$Tab p1, TabControlStyle p2, int p3) {
        new StyleFactory$createTabsComponentStyleTab$1(p3, p2, this, p1);
        p0.withSelectedScope(0, 0, new StyleFactory$createTabsComponentStyleTab$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
    }

    private final Result createTabsComponentStyleTabControl(StyleFactory$StyleFactoryScope p0, TabsComponent$TabControl p1) {
        new StyleFactory$createTabsComponentStyleTabControl$1(p1, this);
        p0.withSelectedScope(0, 0, new StyleFactory$createTabsComponentStyleTabControl$1(..));
        return StyleFactory$StyleFactoryScope.withSelectedScope(..);
    }

    private final Result createTabsComponentStyleTabs(StyleFactory$StyleFactoryScope p0, List p1, TabControlStyle p2) {
        NonEmptyListKt.toNonEmptyListOrNull(p1);
        NonEmptyListKt.nonEmptyListOf(PaywallValidationError$TabsComponentWithoutTabs.INSTANCE, 0);
        ResultKt.errorIfNull(NonEmptyListKt.toNonEmptyListOrNull(..), NonEmptyListKt.nonEmptyListOf(..));
        if (if-eqz(NonEmptyListKt.nonEmptyListOf(..))) goto L_2b;
        ResultKt.errorIfNull(..).getValue();
        new StyleFactory$createTabsComponentStyleTabs$1$1(this, p0, p2);
        Result$Success.getValue(..).mapIndexed(new StyleFactory$createTabsComponentStyleTabs$1$1(..));
        NonEmptyListKt.flatten(NonEmptyList.mapIndexed(..));
        return NonEmptyListKt.flatten(..);
      L_2b:
        if (if-eqz(NonEmptyListKt.flatten(..))) goto L_30;
        return Result$Success.getValue(..);
      L_30:
        ra0.d();
        return 0;
    }

    private final Result createTextComponentStyle(StyleFactory$StyleFactoryScope p0, TextComponent p1) {
        p1.getText-z7Tp-4o();
        LocalizationKt.stringForAllLocalesOrEmpty-7v81vok(localizations, TextComponent.getText-z7Tp-4o(..));
        new Result$Success(LocalizationKt.stringForAllLocalesOrEmpty-7v81vok(..));
        p1.getOverrides();
        new StyleFactory$createTextComponentStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(TextComponent.getOverrides(..), stripRules, new StyleFactory$createTextComponentStyle$1(..));
        if (if-eqz(stripRules)) goto L_27;
      L_27:
        if (if-eqz(stripRules)) goto L_175;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_3f:
        p1.getColor();
        ColorStyleKt.toColorStyles(TextComponent.getColor(..), colorAliases);
        p1.getBackgroundColor();
        if (if-eqz(TextComponent.getBackgroundColor(..))) goto L_56;
        ColorStyleKt.toColorStyles(TextComponent.getBackgroundColor(..), colorAliases);
      L_56:
      L_57:
        ResultKt.orSuccessfullyNull(0);
        p1.getFontName-ARcRonI();
        if (if-eqz(TextComponent.getFontName-ARcRonI(..))) goto L_6e;
        FontSpecKt.getFontSpec-pDyximM(fontAliases, TextComponent.getFontName-ARcRonI(..));
        if (if-eqz(FontSpecKt.getFontSpec-pDyximM(..))) goto L_6e;
        FontSpecKt.recoverFromFontAliasError(FontSpecKt.getFontSpec-pDyximM(..));
      L_6e:
      L_6f:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(fontAliases)) goto L_78;
      L_78:
        if (if-eqz(fontAliases)) goto L_171;
        ResultKt.orSuccessfullyNull(..).getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), ResultKt.orSuccessfullyNull(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_8f:
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_b6;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_b6:
        new Result$Success(..).getValue();
        new Result$Error(..).getValue();
        ColorStyleKt.toColorStyles(..).getClass();
        ColorStyleKt.toColorStyles(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        p1.getFontWeightInt();
        if (if-eqz(TextComponent.getFontWeightInt(..))) goto L_100;
        TextComponent.getFontWeightInt(..).intValue();
        new b22(Number.intValue(..));
      L_fe:
      L_100:
        p1.getFontWeight();
        FontKt.toFontWeight(TextComponent.getFontWeight(..));
      L_109:
        p1.getFontSize();
        p1.getHorizontalAlignment();
        AlignmentKt.toTextAlign(TextComponent.getHorizontalAlignment(..));
        a36.a(AlignmentKt.toTextAlign(..));
        p1.getHorizontalAlignment();
        AlignmentKt.toAlignment(TextComponent.getHorizontalAlignment(..));
        p1.getVisible();
        if (if-eqz(TextComponent.getVisible(..))) goto L_130;
        TextComponent.getVisible(..).booleanValue();
      L_130:
      L_132:
        p1.getSize();
        p1.getPadding();
        PaddingKt.toPaddingValues(TextComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(TextComponent.getMargin(..), 1);
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        p0.getCountdownDate();
        p0.getCountFrom();
        p1.getName();
        new TextComponentStyle(Result$Success.getValue(..), Result$Success.getValue(..), TextComponent.getFontSize(..), new b22(..), Result$Success.getValue(..), a36.a(..), AlignmentKt.toAlignment(..), Result$Success.getValue(..), 1, TextComponent.getSize(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..));
        new Result$Success(new TextComponentStyle(..));
        return new Result$Success(..);
      L_171:
        ra0.d();
        return Result$Success.getValue(..);
      L_175:
        ra0.d();
        return Result$Success.getValue(..);
    }

    private final Result createTimelineComponentItemStyle(StyleFactory$StyleFactoryScope p0, TimelineComponent$Item p1) {
        p1.getOverrides();
        new StyleFactory$createTimelineComponentItemStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(TimelineComponent$Item.getOverrides(..), stripRules, new StyleFactory$createTimelineComponentItemStyle$1(..));
        if (if-eqz(stripRules)) goto L_1a;
      L_1a:
        if (if-eqz(stripRules)) goto L_110;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_32:
        p1.getTitle();
        StyleFactory.createTextComponentStyle(p0, TimelineComponent$Item.getTitle(..));
        p1.getDescription();
        if (if-eqz(TimelineComponent$Item.getDescription(..))) goto L_45;
        StyleFactory.createTextComponentStyle(p0, TimelineComponent$Item.getDescription(..));
      L_45:
      L_46:
        ResultKt.orSuccessfullyNull(0);
        p1.getIcon();
        StyleFactory.createIconComponentStyle(p0, TimelineComponent$Item.getIcon(..));
        p1.getConnector();
        if (if-eqz(TimelineComponent$Item.getConnector(..))) goto L_65;
        TimelineComponent$Connector.getColor();
        if (if-eqz(TimelineComponent$Connector.getColor(..))) goto L_65;
        ColorStyleKt.toColorStyles(TimelineComponent$Connector.getColor(..), colorAliases);
      L_65:
      L_66:
        ResultKt.orSuccessfullyNull(0);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_91;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_91:
        new Result$Error(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        p1.getConnector();
        if (if-eqz(TimelineComponent$Item.getConnector(..))) goto L_e9;
        if (if-eqz(Result$Success.getValue(..))) goto L_e9;
        TimelineComponent$Connector.getWidth();
        TimelineComponent$Connector.getMargin();
        PaddingKt.toPaddingValues(TimelineComponent$Connector.getMargin(..), 1);
        new TimelineComponentStyle$ConnectorStyle(TimelineComponent$Connector.getWidth(..), PaddingKt.toPaddingValues(..), Result$Success.getValue(..));
      L_e9:
        p1.getVisible();
        if (if-eqz(TimelineComponent$Item.getVisible(..))) goto L_f6;
        Boolean.booleanValue();
      L_f6:
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        new TimelineComponentStyle$ItemStyle(Result$Success.getValue(..), Boolean.booleanValue(..), Result$Success.getValue(..), Result$Success.getValue(..), new TimelineComponentStyle$ConnectorStyle(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..), StyleFactory$StyleFactoryScope.getOfferEligibility(..), Result$Success.getValue(..));
        new Result$Success(new TimelineComponentStyle$ItemStyle(..));
        return new Result$Success(..);
      L_110:
        ra0.d();
        return new TimelineComponentStyle$ConnectorStyle(..);
    }

    private final Result createTimelineComponentStyle(StyleFactory$StyleFactoryScope p0, TimelineComponent p1) {
        p1.getOverrides();
        PresentedPartialKt.toPresentedOverrides(TimelineComponent.getOverrides(..), stripRules, StyleFactory$createTimelineComponentStyle$1.INSTANCE);
        if (if-eqz(stripRules)) goto L_14;
      L_14:
        if (if-eqz(stripRules)) goto L_156;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), stripRules);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_2c:
        p1.getItems();
        ok0.p(TimelineComponent.getItems(..), 10);
        new ArrayList(ok0.p(..));
        TimelineComponent.getItems(..).iterator();
      L_3f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Iterable.iterator(..).next();
        StyleFactory.createTimelineComponentItemStyle(p0, Iterator.next(..));
        new ArrayList(..).add(StyleFactory.createTimelineComponentItemStyle(..));
      L_55:
        new ArrayList();
        new ArrayList();
        new ArrayList(..).iterator();
      L_65:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_97;
        Iterable.iterator(..).next();
        if (if-eqz(v7)) goto L_87;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_65;
        Iterator.next(..).getValue();
        new ArrayList(..).add(Result$Success.getValue(..));
      L_87:
        if (if-eqz(List.isEmpty(..))) goto L_65;
        Result$Success.getValue(..).getValue();
        new ArrayList(..).addAll(Result$Error.getValue(..));
      L_97:
        NonEmptyListKt.toNonEmptyListOrNull(new ArrayList(..));
        if (if-eqz(NonEmptyListKt.toNonEmptyListOrNull(..))) goto L_a3;
        new Result$Error(NonEmptyListKt.toNonEmptyListOrNull(..));
      L_a3:
        new Result$Success(new Result$Error(..));
      L_a9:
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_df;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_df:
        new Result$Error(..).getValue();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        p1.getItemSpacing();
        p1.getTextSpacing();
        p1.getColumnGutter();
        p1.getIconAlignment();
        p1.getVisible();
        if (if-eqz(TimelineComponent.getVisible(..))) goto L_128;
        TimelineComponent.getVisible(..).booleanValue();
      L_128:
      L_129:
        p1.getSize();
        p1.getPadding();
        PaddingKt.toPaddingValues(TimelineComponent.getPadding(..), 1);
        p1.getMargin();
        PaddingKt.toPaddingValues(TimelineComponent.getMargin(..), 1);
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        new TimelineComponentStyle(TimelineComponent.getItemSpacing(..), TimelineComponent.getTextSpacing(..), TimelineComponent.getColumnGutter(..), TimelineComponent.getIconAlignment(..), 1, TimelineComponent.getSize(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), Result$Success.getValue(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..), StyleFactory$StyleFactoryScope.getOfferEligibility(..), Result$Success.getValue(..));
        new Result$Success(new TimelineComponentStyle(..));
        return new Result$Success(..);
      L_156:
        ra0.d();
        return 0;
    }

    private final Result createVideoComponentStyle(StyleFactory$StyleFactoryScope p0, VideoComponent p1) {
        p1.getSource();
        p1.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.withLocalizedOverrides-TDPsjl0(VideoComponent.getSource(..), VideoComponent.getOverrideSourceLid-sa7TU9Q(..));
        p1.getFallbackSource();
        if (if-eqz(VideoComponent.getFallbackSource(..))) goto L_1e;
        p1.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.withLocalizedOverrides-TDPsjl0(VideoComponent.getFallbackSource(..), VideoComponent.getOverrideSourceLid-sa7TU9Q(..));
      L_1e:
      L_1f:
        ResultKt.orSuccessfullyNull(0);
        p1.getOverrides();
        if (if-eqz(VideoComponent.getOverrides(..))) goto L_59;
        new StyleFactory$createVideoComponentStyle$1(this);
        PresentedPartialKt.toPresentedOverrides(VideoComponent.getOverrides(..), stripRules, new StyleFactory$createVideoComponentStyle$1(..));
        if (if-eqz(PresentedPartialKt.toPresentedOverrides(..))) goto L_59;
        if (if-eqz(stripRules)) goto L_3b;
      L_3b:
        if (if-eqz(stripRules)) goto L_55;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_55:
        ra0.d();
        return 0;
      L_59:
      L_5a:
        ResultKt.orSuccessfullyNull(0);
        p1.getColorOverlay();
        if (if-eqz(VideoComponent.getColorOverlay(..))) goto L_6b;
        ColorStyleKt.toColorStyles(VideoComponent.getColorOverlay(..), colorAliases);
      L_6b:
      L_6c:
        ResultKt.orSuccessfullyNull(0);
        p1.getBorder();
        if (if-eqz(VideoComponent.getBorder(..))) goto L_7d;
        BorderStyleKt.toBorderStyles(VideoComponent.getBorder(..), colorAliases);
      L_7d:
      L_7e:
        ResultKt.orSuccessfullyNull(0);
        p1.getShadow();
        if (if-eqz(VideoComponent.getShadow(..))) goto L_8f;
        ShadowStyleKt.toShadowStyles(VideoComponent.getShadow(..), colorAliases);
      L_8f:
      L_90:
        ResultKt.orSuccessfullyNull(0);
        sx2.d(v0);
        if (if-eqz(sx2.d(..))) goto L_a4;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_a4:
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        p1.getVisible();
        if (if-eqz(VideoComponent.getVisible(..))) goto L_fb;
        VideoComponent.getVisible(..).booleanValue();
      L_fb:
      L_fc:
        p1.getSize();
        p1.getPadding();
        if (if-eqz(VideoComponent.getPadding(..))) goto L_112;
        PaddingKt.toPaddingValues(VideoComponent.getPadding(..), 1);
        if (if-nez(PaddingKt.toPaddingValues(..))) goto L_10f;
      L_10f:
      L_112:
        qa7.b(0, 0, 3);
      L_117:
        p1.getMargin();
        if (if-eqz(VideoComponent.getMargin(..))) goto L_127;
        PaddingKt.toPaddingValues(VideoComponent.getMargin(..), 1);
        if (if-nez(PaddingKt.toPaddingValues(..))) goto L_124;
      L_124:
      L_127:
        qa7.b(0, 0, 3);
      L_12c:
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        if (if-nez(Result$Success.getValue(..))) goto L_140;
      L_140:
        p1.getShowControls();
        p1.getAutoplay();
        p1.getLoop();
        p1.getMuteAudio();
        p1.getMaskShape();
        if (if-eqz(VideoComponent.getMaskShape(..))) goto L_15c;
        ShapeKt.toShape(VideoComponent.getMaskShape(..));
      L_15c:
        p1.getFitMode();
        FitModeKt.toContentScale(VideoComponent.getFitMode(..));
        p0.getIgnoreTopWindowInsets();
        new VideoComponentStyle(Result$Success.getValue(..), Result$Success.getValue(..), VideoComponent.getShowControls(..), VideoComponent.getAutoplay(..), VideoComponent.getLoop(..), VideoComponent.getMuteAudio(..), VideoComponent.getSize(..), 1, PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), ShapeKt.toShape(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), FitModeKt.toContentScale(..));
        new Result$Success(new VideoComponentStyle(..));
        return new Result$Success(..);
    }

    private final Result createWebViewComponentStyle(StyleFactory$StyleFactoryScope p0, WebViewComponent p1) {
        p1.getOverrides();
        PresentedPartialKt.toPresentedOverrides(WebViewComponent.getOverrides(..), stripRules, StyleFactory$createWebViewComponentStyle$1.INSTANCE);
        if (if-eqz(WebViewComponent.getOverrides(..))) goto L_12;
      L_12:
        if (if-eqz(WebViewComponent.getOverrides(..))) goto L_7a;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_2b:
        if (if-eqz(new Result$Error(..))) goto L_71;
        new Result$Error(..).getValue();
        p1.getUrl();
        p1.getVisible();
        if (if-eqz(WebViewComponent.getVisible(..))) goto L_4a;
        WebViewComponent.getVisible(..).booleanValue();
      L_48:
      L_4a:
      L_4c:
        p1.getSize();
        p1.getId();
        p0.getRcPackage();
        p0.getResolvedOffer();
        p0.getTabControlIndex();
        p0.getOfferEligibility();
        p0.getIgnoreTopWindowInsets();
        new WebViewComponentStyle(WebViewComponent.getUrl(..), Boolean.booleanValue(..), WebViewComponent.getSize(..), WebViewComponent.getId(..), Result$Success.getValue(..), StyleFactory$StyleFactoryScope.getRcPackage(..), StyleFactory$StyleFactoryScope.getResolvedOffer(..), StyleFactory$StyleFactoryScope.getTabControlIndex(..), StyleFactory$StyleFactoryScope.getOfferEligibility(..), StyleFactory$StyleFactoryScope.getIgnoreTopWindowInsets(..));
        new Result$Success(new WebViewComponentStyle(..));
        return new Result$Success(..);
      L_71:
        if (if-eqz(p0)) goto L_76;
        return new Result$Success(..);
      L_76:
        ra0.d();
        return WebViewComponent.getUrl(..);
      L_7a:
        ra0.d();
        return WebViewComponent.getUrl(..);
    }

    private final Package getPackageOrNull(Offering p0, String p1) {
        p0.getPackage(p1);
        return Offering.getPackage(..);
        return 0;
    }

    private final Result withLocalizedOverrides-TDPsjl0(ThemeImageUrls p0, String p1) {
        if (if-eqz(p1)) goto L_a;
        LocalizationKt.imageForAllLocales-7v81vok(localizations, p1);
      L_a:
      L_b:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(localizations)) goto L_3a;
        ResultKt.orSuccessfullyNull(..).getValue();
        localizations.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), p0);
        if (if-nez(Result$Success.getValue(..))) goto L_30;
        c.c();
      L_30:
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), c.c(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_3a:
        if (if-eqz(NonEmptyMapKt.nonEmptyMapOf(..))) goto L_3f;
        return c.c(..);
      L_3f:
        ra0.d();
        return new Pair(..);
    }

    private final Result withLocalizedOverrides-TDPsjl0(ThemeVideoUrls p0, String p1) {
        if (if-eqz(p1)) goto L_a;
        LocalizationKt.videoForAllLocales-7v81vok(localizations, p1);
      L_a:
      L_b:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(localizations)) goto L_3a;
        ResultKt.orSuccessfullyNull(..).getValue();
        localizations.getEntry();
        NonEmptyMap.getEntry(..).getKey();
        new Pair(Map$Entry.getKey(..), p0);
        if (if-nez(Result$Success.getValue(..))) goto L_30;
        c.c();
      L_30:
        NonEmptyMapKt.nonEmptyMapOf(new Pair(..), c.c(..));
        new Result$Success(NonEmptyMapKt.nonEmptyMapOf(..));
        return new Result$Success(..);
      L_3a:
        if (if-eqz(NonEmptyMapKt.nonEmptyMapOf(..))) goto L_3f;
        return c.c(..);
      L_3f:
        ra0.d();
        return new Pair(..);
    }

    public final Result create(PaywallComponent p0, boolean p1, boolean p2, boolean p3) {
        p0.getClass();
        new StyleFactory$StyleFactoryScope(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        StyleFactory.createInternal(new StyleFactory$StyleFactoryScope(..), p0);
        if (if-eqz(0)) goto L_47;
        StyleFactory.createInternal(..).getValue();
        if (if-eqz(Result$Success.getValue(..))) goto L_35;
        new Result$Success(Result$Success.getValue(..));
      L_35:
        new PaywallValidationError$RootComponentUnsupportedProperties(new Result$Success(..));
        NonEmptyListKt.nonEmptyListOf(new PaywallValidationError$RootComponentUnsupportedProperties(..), 0);
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_47:
        if (if-eqz(NonEmptyListKt.nonEmptyListOf(..))) goto L_d7;
      L_4b:
        if (if-eqz(NonEmptyListKt.nonEmptyListOf(..))) goto L_63;
        new Result$Error(..).getValue();
        if (if-eqz(p1)) goto L_5d;
        StyleFactory$StyleFactoryScope.applyTopWindowInsetsIfNotYetApplied(Result$Success.getValue(..));
      L_5d:
        new Result$Success(StyleFactory$StyleFactoryScope.applyTopWindowInsetsIfNotYetApplied(..));
      L_63:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyTopWindowInsetsIfNotYetApplied(..))) goto L_d3;
      L_67:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyTopWindowInsetsIfNotYetApplied(..))) goto L_7f;
        new Result$Success(..).getValue();
        StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(Result$Success.getValue(..), p2);
        new Result$Success(StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(..));
      L_7f:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(..))) goto L_cf;
      L_83:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyBottomWindowInsetsIfNecessary(..))) goto L_9b;
        new Result$Success(..).getValue();
        StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(Result$Success.getValue(..), p3);
        new Result$Success(StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(..));
      L_9b:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(..))) goto L_cb;
      L_9f:
        if (if-eqz(StyleFactory$StyleFactoryScope.applyHorizontalWindowInsetsIfNecessary(..))) goto L_c2;
        new Result$Success(..).getValue();
        StyleFactory$StyleFactoryScope.getPackages();
        StyleFactory$StyleFactoryScope.getDefaultTabIndex();
        StyleFactory$StyleFactoryScope.getHeroImageDetected();
        new StyleFactory$StyleResult(Result$Success.getValue(..), StyleFactory$StyleFactoryScope.getPackages(..), StyleFactory$StyleFactoryScope.getDefaultTabIndex(..), StyleFactory$StyleFactoryScope.getHeroImageDetected(..));
        new Result$Success(new StyleFactory$StyleResult(..));
        return new Result$Success(..);
      L_c2:
        if (if-eqz(new Result$Success(..))) goto L_c7;
        return new StyleFactory$StyleResult(..);
      L_c7:
        ra0.d();
        return StyleFactory$StyleFactoryScope.getDefaultTabIndex(..);
      L_cb:
        ra0.d();
        return StyleFactory$StyleFactoryScope.getDefaultTabIndex(..);
      L_cf:
        ra0.d();
        return StyleFactory$StyleFactoryScope.getDefaultTabIndex(..);
      L_d3:
        ra0.d();
        return StyleFactory$StyleFactoryScope.getDefaultTabIndex(..);
      L_d7:
        ra0.d();
        return StyleFactory$StyleFactoryScope.getDefaultTabIndex(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabControlButtonComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabControlButtonComponentStyle {
    public static final int $stable;
    private final Size size;
    private final StackComponentStyle stack;
    private final String tabButtonName;
    private final Map tabContextNamesById;
    private final String tabId;
    private final List tabIdsOrdered;
    private final int tabIndex;
    private final String tabsComponentName;
    private final int tabsDefaultTabIndex;
    private final boolean visible;

    public TabControlButtonComponentStyle(int p0, String p1, StackComponentStyle p2, String p3, String p4, List p5, Map p6, int p7) {
        p1.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        tabIndex = p0;
        tabId = p1;
        stack = p2;
        tabsComponentName = p3;
        tabButtonName = p4;
        tabIdsOrdered = p5;
        tabContextNamesById = p6;
        tabsDefaultTabIndex = p7;
        p2.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p2.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public TabControlButtonComponentStyle(int p0, String p1, StackComponentStyle p2, String p3, String p4, List p5, Map p6, int p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_11;
      L_11:
        if (if-eqz(p9)) goto L_19;
        c.c();
      L_19:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        new TabControlButtonComponentStyle(p0, p1, p2, 0, 0, EmptyList.d, c.c(..), 0);
        return;
    }

    public static TabControlButtonComponentStyle copy$default(TabControlButtonComponentStyle p0, int p1, String p2, StackComponentStyle p3, String p4, String p5, List p6, Map p7, int p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_12;
      L_12:
        if (if-eqz(p10)) goto L_18;
      L_18:
        if (if-eqz(p10)) goto L_1e;
      L_1e:
        if (if-eqz(p10)) goto L_24;
      L_24:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_30;
      L_30:
        p0.copy(tabIndex, tabId, stack, tabsComponentName, tabButtonName, tabIdsOrdered, tabContextNamesById, tabsDefaultTabIndex);
        return TabControlButtonComponentStyle.copy(..);
    }

    public final int component1() {
        return tabIndex;
    }

    public final String component2() {
        return tabId;
    }

    public final StackComponentStyle component3() {
        return stack;
    }

    public final String component4() {
        return tabsComponentName;
    }

    public final String component5() {
        return tabButtonName;
    }

    public final List component6() {
        return tabIdsOrdered;
    }

    public final Map component7() {
        return tabContextNamesById;
    }

    public final int component8() {
        return tabsDefaultTabIndex;
    }

    public final TabControlButtonComponentStyle copy(int p0, String p1, StackComponentStyle p2, String p3, String p4, List p5, Map p6, int p7) {
        p1.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        new TabControlButtonComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7);
        return new TabControlButtonComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(tabIndex, tabIndex)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(tabId, tabId);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(tabsComponentName, tabsComponentName);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(tabButtonName, tabButtonName);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(tabIdsOrdered, tabIdsOrdered);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(tabContextNamesById, tabContextNamesById);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        if (if-eq(tabsDefaultTabIndex, tabsDefaultTabIndex)) goto L_5c;
        return 0;
      L_5c:
        return 1;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStack() {
        return stack;
    }

    public final String getTabButtonName() {
        return tabButtonName;
    }

    public final Map getTabContextNamesById() {
        return tabContextNamesById;
    }

    public final String getTabId() {
        return tabId;
    }

    public final List getTabIdsOrdered() {
        return tabIdsOrdered;
    }

    public final int getTabIndex() {
        return tabIndex;
    }

    public final String getTabsComponentName() {
        return tabsComponentName;
    }

    public final int getTabsDefaultTabIndex() {
        return tabsDefaultTabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        Integer.hashCode(tabIndex);
        xp5.f(Integer.hashCode(..), tabId, 31);
        stack.hashCode();
        if (if-nez(tabsComponentName)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(tabButtonName)) goto L_29;
      L_29:
        tabButtonName.hashCode();
      L_2d:
        xp5.d(StackComponentStyle.hashCode(..), 31, tabIdsOrdered);
        xp5.h(tabContextNamesById, xp5.d(..), 31);
        Integer.hashCode(tabsDefaultTabIndex);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TabControlButtonComponentStyle(tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", tabId=");
        new StringBuilder(..).append(tabId);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", tabsComponentName=");
        new StringBuilder(..).append(tabsComponentName);
        new StringBuilder(..).append(", tabButtonName=");
        new StringBuilder(..).append(tabButtonName);
        new StringBuilder(..).append(", tabIdsOrdered=");
        new StringBuilder(..).append(tabIdsOrdered);
        new StringBuilder(..).append(", tabContextNamesById=");
        new StringBuilder(..).append(tabContextNamesById);
        new StringBuilder(..).append(", tabsDefaultTabIndex=");
        db0.l(new StringBuilder(..), tabsDefaultTabIndex, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabControlStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public abstract class TabControlStyle {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabControlToggleComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabControlToggleComponentStyle {
    public static final int $stable;
    private final String componentName;
    private final Size size;
    private final ColorStyles thumbColorOff;
    private final ColorStyles thumbColorOn;
    private final ColorStyles trackColorOff;
    private final ColorStyles trackColorOn;
    private final boolean visible;

    public TabControlToggleComponentStyle(ColorStyles p0, ColorStyles p1, ColorStyles p2, ColorStyles p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        thumbColorOn = p0;
        thumbColorOff = p1;
        trackColorOn = p2;
        trackColorOff = p3;
        componentName = p4;
        visible = 1;
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        size = new Size(..);
        return;
    }

    public TabControlToggleComponentStyle(ColorStyles p0, ColorStyles p1, ColorStyles p2, ColorStyles p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        new TabControlToggleComponentStyle(p0, p1, p2, p3, 0);
        return;
    }

    public final String getComponentName() {
        return componentName;
    }

    public Size getSize() {
        return size;
    }

    public final ColorStyles getThumbColorOff() {
        return thumbColorOff;
    }

    public final ColorStyles getThumbColorOn() {
        return thumbColorOn;
    }

    public final ColorStyles getTrackColorOff() {
        return trackColorOff;
    }

    public final ColorStyles getTrackColorOn() {
        return trackColorOn;
    }

    public boolean getVisible() {
        return visible;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabsComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabsComponentStyle {
    public static final int $stable;
    private final BackgroundStyles background;
    private final BorderStyles border;
    private final TabControlStyle control;
    private final cd4 margin;
    private final List overrides;
    private final cd4 padding;
    private final ShadowStyles shadow;
    private final Shape shape;
    private final Size size;
    private final List stateUpdates;
    private final NonEmptyList tabs;
    private final boolean visible;

    public TabsComponentStyle(boolean p0, Size p1, cd4 p2, cd4 p3, BackgroundStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, TabControlStyle p8, NonEmptyList p9, List p10, List p11) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        visible = p0;
        size = p1;
        padding = p2;
        margin = p3;
        background = p4;
        shape = p5;
        border = p6;
        shadow = p7;
        control = p8;
        tabs = p9;
        overrides = p10;
        stateUpdates = p11;
        return;
    }

    public TabsComponentStyle(boolean p0, Size p1, cd4 p2, cd4 p3, BackgroundStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, TabControlStyle p8, NonEmptyList p9, List p10, List p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(p12)) goto L_1f;
      L_8:
      L_1f:
      L_22:
        new TabsComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static TabsComponentStyle copy$default(TabsComponentStyle p0, boolean p1, Size p2, cd4 p3, cd4 p4, BackgroundStyles p5, Shape p6, BorderStyles p7, ShadowStyles p8, TabControlStyle p9, NonEmptyList p10, List p11, List p12, int p13, Object p14) {
        if (if-eqz(p14)) goto L_6;
      L_6:
        if (if-eqz(p14)) goto L_c;
      L_c:
        if (if-eqz(p14)) goto L_12;
      L_12:
        if (if-eqz(p14)) goto L_18;
      L_18:
        if (if-eqz(p14)) goto L_1e;
      L_1e:
        if (if-eqz(p14)) goto L_24;
      L_24:
        if (if-eqz(p14)) goto L_2a;
      L_2a:
        if (if-eqz(p14)) goto L_30;
      L_30:
        if (if-eqz(p14)) goto L_36;
      L_36:
        if (if-eqz(p14)) goto L_3c;
      L_3c:
        if (if-eqz(p14)) goto L_42;
      L_42:
        if (if-eqz(p13)) goto L_48;
      L_48:
        p0.copy(visible, size, padding, margin, background, shape, border, shadow, control, tabs, overrides, stateUpdates);
        return TabsComponentStyle.copy(..);
    }

    public final boolean component1() {
        return visible;
    }

    public final NonEmptyList component10() {
        return tabs;
    }

    public final List component11() {
        return overrides;
    }

    public final List component12() {
        return stateUpdates;
    }

    public final Size component2() {
        return size;
    }

    public final cd4 component3() {
        return padding;
    }

    public final cd4 component4() {
        return margin;
    }

    public final BackgroundStyles component5() {
        return background;
    }

    public final Shape component6() {
        return shape;
    }

    public final BorderStyles component7() {
        return border;
    }

    public final ShadowStyles component8() {
        return shadow;
    }

    public final TabControlStyle component9() {
        return control;
    }

    public final TabsComponentStyle copy(boolean p0, Size p1, cd4 p2, cd4 p3, BackgroundStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, TabControlStyle p8, NonEmptyList p9, List p10, List p11) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new TabsComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return new TabsComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(visible, visible)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(background, background);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(control, control);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(tabs, tabs);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(stateUpdates, stateUpdates);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        return 1;
    }

    public final BackgroundStyles getBackground() {
        return background;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final TabControlStyle getControl() {
        return control;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public Size getSize() {
        return size;
    }

    public final List getStateUpdates() {
        return stateUpdates;
    }

    public final NonEmptyList getTabs() {
        return tabs;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        Boolean.hashCode(visible);
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        if (if-nez(background)) goto L_28;
      L_28:
        0.hashCode();
      L_2c:
        shape.hashCode();
        if (if-nez(border)) goto L_3c;
      L_3c:
        0.hashCode();
      L_40:
        if (if-nez(shadow)) goto L_48;
      L_48:
        0.hashCode();
      L_4c:
        control.hashCode();
        tabs.hashCode();
        xp5.d(NonEmptyList.hashCode(..), 31, overrides);
        if (if-nez(stateUpdates)) goto L_69;
      L_69:
        stateUpdates.hashCode();
      L_6d:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("TabsComponentStyle(visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", background=");
        new StringBuilder(..).append(background);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", control=");
        new StringBuilder(..).append(control);
        new StringBuilder(..).append(", tabs=");
        new StringBuilder(..).append(tabs);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", stateUpdates=");
        db0.q(new StringBuilder(..), stateUpdates, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TextComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TextComponentStyle {
    public static final int $stable;
    private final ColorStyles backgroundColor;
    private final ColorStyles color;
    private final String componentName;
    private final CountdownComponent$CountFrom countFrom;
    private final Date countdownDate;
    private final int fontSize;
    private final FontSpec fontSpec;
    private final b22 fontWeight;
    private final xa horizontalAlignment;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Size size;
    private final Integer tabIndex;
    private final a36 textAlign;
    private final NonEmptyMap texts;
    private final NonEmptyMap variableLocalizations;
    private final boolean visible;

    private TextComponentStyle(NonEmptyMap p0, ColorStyles p1, int p2, b22 p3, FontSpec p4, a36 p5, xa p6, ColorStyles p7, boolean p8, Size p9, cd4 p10, cd4 p11, Package p12, ResolvedOffer p13, Integer p14, OfferEligibility p15, Date p16, CountdownComponent$CountFrom p17, NonEmptyMap p18, List p19, String p20) {
        p0.getClass();
        p1.getClass();
        p6.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p17.getClass();
        p18.getClass();
        p19.getClass();
        new Object();
        texts = p0;
        color = p1;
        fontSize = p2;
        fontWeight = p3;
        fontSpec = p4;
        textAlign = p5;
        horizontalAlignment = p6;
        backgroundColor = p7;
        visible = p8;
        size = p9;
        padding = p10;
        margin = p11;
        rcPackage = p12;
        resolvedOffer = p13;
        tabIndex = p14;
        offerEligibility = p15;
        countdownDate = p16;
        countFrom = p17;
        variableLocalizations = p18;
        overrides = p19;
        componentName = p20;
        return;
    }

    public TextComponentStyle(NonEmptyMap p0, ColorStyles p1, int p2, b22 p3, FontSpec p4, a36 p5, xa p6, ColorStyles p7, boolean p8, Size p9, cd4 p10, cd4 p11, Package p12, ResolvedOffer p13, Integer p14, OfferEligibility p15, Date p16, CountdownComponent$CountFrom p17, NonEmptyMap p18, List p19, String p20, int p21, DefaultConstructorMarker p22) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(32768)) goto L_15;
      L_15:
      L_17:
        if (if-eqz(p21)) goto L_1f;
      L_1f:
      L_21:
        new TextComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public TextComponentStyle(NonEmptyMap p0, ColorStyles p1, int p2, b22 p3, FontSpec p4, a36 p5, xa p6, ColorStyles p7, boolean p8, Size p9, cd4 p10, cd4 p11, Package p12, ResolvedOffer p13, Integer p14, OfferEligibility p15, Date p16, CountdownComponent$CountFrom p17, NonEmptyMap p18, List p19, String p20, DefaultConstructorMarker p21) {
        new TextComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public final ColorStyles getBackgroundColor() {
        return backgroundColor;
    }

    public final ColorStyles getColor() {
        return color;
    }

    public final String getComponentName() {
        return componentName;
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        return countFrom;
    }

    public final Date getCountdownDate() {
        return countdownDate;
    }

    public final int getFontSize() {
        return fontSize;
    }

    public final FontSpec getFontSpec() {
        return fontSpec;
    }

    public final b22 getFontWeight() {
        return fontWeight;
    }

    public final xa getHorizontalAlignment() {
        return horizontalAlignment;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Size getSize() {
        return size;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public final a36 getTextAlign-buA522U() {
        return textAlign;
    }

    public final NonEmptyMap getTexts() {
        return texts;
    }

    public final NonEmptyMap getVariableLocalizations() {
        return variableLocalizations;
    }

    public boolean getVisible() {
        return visible;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TimelineComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TimelineComponentStyle {
    public static final int $stable;
    private final int columnGutter;
    private final TimelineComponent$IconAlignment iconAlignment;
    private final int itemSpacing;
    private final List items;
    private final cd4 margin;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Size size;
    private final Integer tabIndex;
    private final int textSpacing;
    private final boolean visible;

    public TimelineComponentStyle(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, boolean p4, Size p5, cd4 p6, cd4 p7, List p8, Package p9, ResolvedOffer p10, Integer p11, OfferEligibility p12, List p13) {
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p13.getClass();
        new Object();
        itemSpacing = p0;
        textSpacing = p1;
        columnGutter = p2;
        iconAlignment = p3;
        visible = p4;
        size = p5;
        padding = p6;
        margin = p7;
        items = p8;
        rcPackage = p9;
        resolvedOffer = p10;
        tabIndex = p11;
        offerEligibility = p12;
        overrides = p13;
        return;
    }

    public TimelineComponentStyle(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, boolean p4, Size p5, cd4 p6, cd4 p7, List p8, Package p9, ResolvedOffer p10, Integer p11, OfferEligibility p12, List p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(p14)) goto L_2c;
      L_11:
      L_2c:
      L_2f:
        new TimelineComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static TimelineComponentStyle copy$default(TimelineComponentStyle p0, int p1, int p2, int p3, TimelineComponent$IconAlignment p4, boolean p5, Size p6, cd4 p7, cd4 p8, List p9, Package p10, ResolvedOffer p11, Integer p12, OfferEligibility p13, List p14, int p15, Object p16) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v3)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v4)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(v5)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(v6)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(v7)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(v8)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(v9)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v10)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(v11)) goto L_62;
      L_62:
      L_64:
        if (if-eqz(v12)) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(v13)) goto L_74;
      L_74:
      L_76:
        if (if-eqz(p15)) goto L_9a;
      L_7e:
      L_9a:
      L_9d:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p13);
        return TimelineComponentStyle.copy(..);
    }

    public final int component1() {
        return itemSpacing;
    }

    public final Package component10() {
        return rcPackage;
    }

    public final ResolvedOffer component11() {
        return resolvedOffer;
    }

    public final Integer component12() {
        return tabIndex;
    }

    public final OfferEligibility component13() {
        return offerEligibility;
    }

    public final List component14() {
        return overrides;
    }

    public final int component2() {
        return textSpacing;
    }

    public final int component3() {
        return columnGutter;
    }

    public final TimelineComponent$IconAlignment component4() {
        return iconAlignment;
    }

    public final boolean component5() {
        return visible;
    }

    public final Size component6() {
        return size;
    }

    public final cd4 component7() {
        return padding;
    }

    public final cd4 component8() {
        return margin;
    }

    public final List component9() {
        return items;
    }

    public final TimelineComponentStyle copy(int p0, int p1, int p2, TimelineComponent$IconAlignment p3, boolean p4, Size p5, cd4 p6, cd4 p7, List p8, Package p9, ResolvedOffer p10, Integer p11, OfferEligibility p12, List p13) {
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p13.getClass();
        new TimelineComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return new TimelineComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(itemSpacing, itemSpacing)) goto L_13;
        return 0;
      L_13:
        if (if-eq(textSpacing, textSpacing)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(columnGutter, columnGutter)) goto L_21;
        return 0;
      L_21:
        if (if-eq(iconAlignment, iconAlignment)) goto L_28;
        return 0;
      L_28:
        if (if-eq(visible, visible)) goto L_2f;
        return 0;
      L_2f:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_3a;
        return 0;
      L_3a:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_45;
        return 0;
      L_45:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_50;
        return 0;
      L_50:
        Intrinsics.c(items, items);
        if (if-nez(Intrinsics.c(..))) goto L_5b;
        return 0;
      L_5b:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_66;
        return 0;
      L_66:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_71;
        return 0;
      L_71:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
        return 0;
      L_7c:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_87;
        return 0;
      L_87:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_92;
        return 0;
      L_92:
        return 1;
    }

    public final int getColumnGutter() {
        return columnGutter;
    }

    public final TimelineComponent$IconAlignment getIconAlignment() {
        return iconAlignment;
    }

    public final int getItemSpacing() {
        return itemSpacing;
    }

    public final List getItems() {
        return items;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Size getSize() {
        return size;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public final int getTextSpacing() {
        return textSpacing;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        Integer.hashCode(itemSpacing);
        sx2.a(textSpacing, Integer.hashCode(..), 31);
        sx2.a(columnGutter, sx2.a(..), 31);
        iconAlignment.hashCode();
        xp5.e(Object.hashCode(..), 31, visible);
        size.hashCode();
        padding.hashCode();
        margin.hashCode();
        xp5.d(Object.hashCode(..), 31, items);
        if (if-nez(rcPackage)) goto L_48;
      L_48:
        0.hashCode();
      L_4c:
        if (if-nez(resolvedOffer)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(tabIndex)) goto L_60;
      L_60:
        0.hashCode();
      L_64:
        if (if-nez(offerEligibility)) goto L_6b;
      L_6b:
        offerEligibility.hashCode();
      L_6f:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TimelineComponentStyle(itemSpacing=");
        new StringBuilder(..).append(itemSpacing);
        new StringBuilder(..).append(", textSpacing=");
        new StringBuilder(..).append(textSpacing);
        new StringBuilder(..).append(", columnGutter=");
        new StringBuilder(..).append(columnGutter);
        new StringBuilder(..).append(", iconAlignment=");
        new StringBuilder(..).append(iconAlignment);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", items=");
        new StringBuilder(..).append(items);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.VideoComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class VideoComponentStyle {
    public static final int $stable;
    private final boolean autoplay;
    private final BorderStyles border;
    private final ku0 contentScale;
    private final NonEmptyMap fallbackSources;
    private final boolean ignoreTopWindowInsets;
    private final boolean loop;
    private final cd4 margin;
    private final boolean muteAudio;
    private final OfferEligibility offerEligibility;
    private final ColorStyles overlay;
    private final List overrides;
    private final cd4 padding;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final ShadowStyles shadow;
    private final ek5 shape;
    private final boolean showControls;
    private final Size size;
    private final NonEmptyMap sources;
    private final Integer tabIndex;
    private final boolean visible;

    public VideoComponentStyle(NonEmptyMap p0, NonEmptyMap p1, boolean p2, boolean p3, boolean p4, boolean p5, Size p6, boolean p7, cd4 p8, cd4 p9, ek5 p10, BorderStyles p11, ShadowStyles p12, ColorStyles p13, ku0 p14, Package p15, ResolvedOffer p16, Integer p17, OfferEligibility p18, boolean p19, List p20) {
        p0.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p14.getClass();
        p20.getClass();
        new Object();
        sources = p0;
        fallbackSources = p1;
        showControls = p2;
        autoplay = p3;
        loop = p4;
        muteAudio = p5;
        size = p6;
        visible = p7;
        padding = p8;
        margin = p9;
        shape = p10;
        border = p11;
        shadow = p12;
        overlay = p13;
        contentScale = p14;
        rcPackage = p15;
        resolvedOffer = p16;
        tabIndex = p17;
        offerEligibility = p18;
        ignoreTopWindowInsets = p19;
        overrides = p20;
        return;
    }

    public VideoComponentStyle(NonEmptyMap p0, NonEmptyMap p1, boolean p2, boolean p3, boolean p4, boolean p5, Size p6, boolean p7, cd4 p8, cd4 p9, ek5 p10, BorderStyles p11, ShadowStyles p12, ColorStyles p13, ku0 p14, Package p15, ResolvedOffer p16, Integer p17, OfferEligibility p18, boolean p19, List p20, int p21, DefaultConstructorMarker p22) {
        if (if-eqz(0x10000)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(0x40000)) goto L_15;
      L_15:
      L_17:
        if (if-eqz(0x80000)) goto L_47;
      L_20:
      L_47:
      L_4a:
        new VideoComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static VideoComponentStyle copy$default(VideoComponentStyle p0, NonEmptyMap p1, NonEmptyMap p2, boolean p3, boolean p4, boolean p5, boolean p6, Size p7, boolean p8, cd4 p9, cd4 p10, ek5 p11, BorderStyles p12, ShadowStyles p13, ColorStyles p14, ku0 p15, Package p16, ResolvedOffer p17, Integer p18, OfferEligibility p19, boolean p20, List p21, int p22, Object p23) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v9)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v10)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v11)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v13)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v14)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v15)) goto L_80;
      L_80:
      L_82:
        if (if-eqz(p1)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(32768)) goto L_97;
      L_97:
      L_99:
        if (if-eqz(0x10000)) goto L_a4;
      L_a4:
      L_a6:
        if (if-eqz(0x20000)) goto L_b1;
      L_b1:
      L_b3:
        if (if-eqz(0x40000)) goto L_be;
      L_be:
      L_c0:
        if (if-eqz(0x80000)) goto L_cb;
      L_cb:
      L_cd:
        if (if-eqz(0x100000)) goto L_104;
      L_db:
      L_104:
      L_109:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return VideoComponentStyle.copy(..);
    }

    public final NonEmptyMap component1() {
        return sources;
    }

    public final cd4 component10() {
        return margin;
    }

    public final ek5 component11() {
        return shape;
    }

    public final BorderStyles component12() {
        return border;
    }

    public final ShadowStyles component13() {
        return shadow;
    }

    public final ColorStyles component14() {
        return overlay;
    }

    public final ku0 component15() {
        return contentScale;
    }

    public final Package component16() {
        return rcPackage;
    }

    public final ResolvedOffer component17() {
        return resolvedOffer;
    }

    public final Integer component18() {
        return tabIndex;
    }

    public final OfferEligibility component19() {
        return offerEligibility;
    }

    public final NonEmptyMap component2() {
        return fallbackSources;
    }

    public final boolean component20() {
        return ignoreTopWindowInsets;
    }

    public final List component21() {
        return overrides;
    }

    public final boolean component3() {
        return showControls;
    }

    public final boolean component4() {
        return autoplay;
    }

    public final boolean component5() {
        return loop;
    }

    public final boolean component6() {
        return muteAudio;
    }

    public final Size component7() {
        return size;
    }

    public final boolean component8() {
        return visible;
    }

    public final cd4 component9() {
        return padding;
    }

    public final VideoComponentStyle copy(NonEmptyMap p0, NonEmptyMap p1, boolean p2, boolean p3, boolean p4, boolean p5, Size p6, boolean p7, cd4 p8, cd4 p9, ek5 p10, BorderStyles p11, ShadowStyles p12, ColorStyles p13, ku0 p14, Package p15, ResolvedOffer p16, Integer p17, OfferEligibility p18, boolean p19, List p20) {
        p0.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p14.getClass();
        p20.getClass();
        new VideoComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new VideoComponentStyle(..);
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
        Intrinsics.c(fallbackSources, fallbackSources);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(showControls, showControls)) goto L_29;
        return 0;
      L_29:
        if (if-eq(autoplay, autoplay)) goto L_30;
        return 0;
      L_30:
        if (if-eq(loop, loop)) goto L_37;
        return 0;
      L_37:
        if (if-eq(muteAudio, muteAudio)) goto L_3e;
        return 0;
      L_3e:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_49;
        return 0;
      L_49:
        if (if-eq(visible, visible)) goto L_50;
        return 0;
      L_50:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_5b;
        return 0;
      L_5b:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_66;
        return 0;
      L_66:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_71;
        return 0;
      L_71:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_7c;
        return 0;
      L_7c:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_87;
        return 0;
      L_87:
        Intrinsics.c(overlay, overlay);
        if (if-nez(Intrinsics.c(..))) goto L_92;
        return 0;
      L_92:
        Intrinsics.c(contentScale, contentScale);
        if (if-nez(Intrinsics.c(..))) goto L_9d;
        return 0;
      L_9d:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_a8;
        return 0;
      L_a8:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_b3;
        return 0;
      L_b3:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_be;
        return 0;
      L_be:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_c9;
        return 0;
      L_c9:
        if (if-eq(ignoreTopWindowInsets, ignoreTopWindowInsets)) goto L_d0;
        return 0;
      L_d0:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_db;
        return 0;
      L_db:
        return 1;
    }

    public final boolean getAutoplay() {
        return autoplay;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final ku0 getContentScale() {
        return contentScale;
    }

    public final NonEmptyMap getFallbackSources() {
        return fallbackSources;
    }

    public final boolean getIgnoreTopWindowInsets() {
        return ignoreTopWindowInsets;
    }

    public final boolean getLoop() {
        return loop;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public final boolean getMuteAudio() {
        return muteAudio;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final ColorStyles getOverlay() {
        return overlay;
    }

    public final List getOverrides() {
        return overrides;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final ek5 getShape() {
        return shape;
    }

    public final boolean getShowControls() {
        return showControls;
    }

    public Size getSize() {
        return size;
    }

    public final NonEmptyMap getSources() {
        return sources;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        sources.hashCode();
        if (if-nez(fallbackSources)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        xp5.e(NonEmptyMap.hashCode(..), 31, showControls);
        xp5.e(xp5.e(..), 31, autoplay);
        xp5.e(xp5.e(..), 31, loop);
        xp5.e(xp5.e(..), 31, muteAudio);
        size.hashCode();
        xp5.e(Size.hashCode(..), 31, visible);
        padding.hashCode();
        margin.hashCode();
        if (if-nez(shape)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        if (if-nez(border)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        if (if-nez(shadow)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(overlay)) goto L_76;
      L_76:
        0.hashCode();
      L_7a:
        contentScale.hashCode();
        if (if-nez(rcPackage)) goto L_8a;
      L_8a:
        0.hashCode();
      L_8e:
        if (if-nez(resolvedOffer)) goto L_96;
      L_96:
        0.hashCode();
      L_9a:
        if (if-nez(tabIndex)) goto L_a2;
      L_a2:
        0.hashCode();
      L_a6:
        if (if-nez(offerEligibility)) goto L_ad;
      L_ad:
        offerEligibility.hashCode();
      L_b1:
        xp5.e(Object.hashCode(..), 31, ignoreTopWindowInsets);
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("VideoComponentStyle(sources=");
        new StringBuilder(..).append(sources);
        new StringBuilder(..).append(", fallbackSources=");
        new StringBuilder(..).append(fallbackSources);
        new StringBuilder(..).append(", showControls=");
        new StringBuilder(..).append(showControls);
        new StringBuilder(..).append(", autoplay=");
        new StringBuilder(..).append(autoplay);
        new StringBuilder(..).append(", loop=");
        new StringBuilder(..).append(loop);
        new StringBuilder(..).append(", muteAudio=");
        new StringBuilder(..).append(muteAudio);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", overlay=");
        new StringBuilder(..).append(overlay);
        new StringBuilder(..).append(", contentScale=");
        new StringBuilder(..).append(contentScale);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", ignoreTopWindowInsets=");
        new StringBuilder(..).append(ignoreTopWindowInsets);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.WebViewComponentStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class WebViewComponentStyle {
    public static final int $stable;
    private final String componentId;
    private final boolean ignoreTopWindowInsets;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Size size;
    private final Integer tabIndex;
    private final String url;
    private final boolean visible;

    public WebViewComponentStyle(String p0, boolean p1, Size p2, String p3, List p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, boolean p9) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        url = p0;
        visible = p1;
        size = p2;
        componentId = p3;
        overrides = p4;
        rcPackage = p5;
        resolvedOffer = p6;
        tabIndex = p7;
        offerEligibility = p8;
        ignoreTopWindowInsets = p9;
        return;
    }

    public WebViewComponentStyle(String p0, boolean p1, Size p2, String p3, List p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, boolean p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_b;
      L_b:
        if (if-eqz(p10)) goto L_10;
      L_10:
        new WebViewComponentStyle(p0, p1, p2, p3, p4, p5, 0, p7, 0, 0);
        return;
    }

    public static WebViewComponentStyle copy$default(WebViewComponentStyle p0, String p1, boolean p2, Size p3, String p4, List p5, Package p6, ResolvedOffer p7, Integer p8, OfferEligibility p9, boolean p10, int p11, Object p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_c;
      L_c:
        if (if-eqz(p12)) goto L_12;
      L_12:
        if (if-eqz(p12)) goto L_18;
      L_18:
        if (if-eqz(p12)) goto L_1e;
      L_1e:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p12)) goto L_2a;
      L_2a:
        if (if-eqz(p12)) goto L_30;
      L_30:
        if (if-eqz(p12)) goto L_36;
      L_36:
        if (if-eqz(p11)) goto L_3c;
      L_3c:
        p0.copy(url, visible, size, componentId, overrides, rcPackage, resolvedOffer, tabIndex, offerEligibility, ignoreTopWindowInsets);
        return WebViewComponentStyle.copy(..);
    }

    public final String component1() {
        return url;
    }

    public final boolean component10() {
        return ignoreTopWindowInsets;
    }

    public final boolean component2() {
        return visible;
    }

    public final Size component3() {
        return size;
    }

    public final String component4() {
        return componentId;
    }

    public final List component5() {
        return overrides;
    }

    public final Package component6() {
        return rcPackage;
    }

    public final ResolvedOffer component7() {
        return resolvedOffer;
    }

    public final Integer component8() {
        return tabIndex;
    }

    public final OfferEligibility component9() {
        return offerEligibility;
    }

    public final WebViewComponentStyle copy(String p0, boolean p1, Size p2, String p3, List p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, boolean p9) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new WebViewComponentStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return new WebViewComponentStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(visible, visible)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(componentId, componentId);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        if (if-eq(ignoreTopWindowInsets, ignoreTopWindowInsets)) goto L_72;
        return 0;
      L_72:
        return 1;
    }

    public final String getComponentId() {
        return componentId;
    }

    public final boolean getIgnoreTopWindowInsets() {
        return ignoreTopWindowInsets;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Size getSize() {
        return size;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public final String getUrl() {
        return url;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        url.hashCode();
        xp5.e(String.hashCode(..), 31, visible);
        size.hashCode();
        xp5.f(Size.hashCode(..), componentId, 31);
        xp5.d(xp5.f(..), 31, overrides);
        if (if-nez(rcPackage)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(resolvedOffer)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(tabIndex)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(offerEligibility)) goto L_4d;
      L_4d:
        offerEligibility.hashCode();
      L_51:
        Boolean.hashCode(ignoreTopWindowInsets);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebViewComponentStyle(url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(", componentId=");
        new StringBuilder(..).append(componentId);
        new StringBuilder(..).append(", overrides=");
        new StringBuilder(..).append(overrides);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", ignoreTopWindowInsets=");
        sx2.s(new StringBuilder(..), ignoreTopWindowInsets, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public abstract class ButtonComponentStyle$Action {
    public static String access$getDescription$jd(ButtonComponentStyle$Action p0) {
        p0.getDescription();
        return ButtonComponentStyle$Action.getDescription(..);
    }

    public String getDescription() {
        return "unknown";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$CloseWorkflow
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$CloseWorkflow {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$CloseWorkflow INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$CloseWorkflow();
        INSTANCE = new ButtonComponentStyle$Action$CloseWorkflow(..);
        return;
    }

    private ButtonComponentStyle$Action$CloseWorkflow() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$CustomWebCheckout
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$CustomWebCheckout {
    public static final int $stable = 8;
    private final String appUserIdParam;
    private final boolean autoDismiss;
    private final String envParam;
    private final ButtonComponent$UrlMethod openMethod;
    private final String packageParam;
    private final Package rcPackage;
    private final NonEmptyMap urls;

    public ButtonComponentStyle$Action$CustomWebCheckout(NonEmptyMap p0, boolean p1, ButtonComponent$UrlMethod p2, Package p3, String p4, String p5, String p6) {
        p0.getClass();
        p2.getClass();
        new Object();
        urls = p0;
        autoDismiss = p1;
        openMethod = p2;
        rcPackage = p3;
        packageParam = p4;
        appUserIdParam = p5;
        envParam = p6;
        return;
    }

    public ButtonComponentStyle$Action$CustomWebCheckout(NonEmptyMap p0, boolean p1, ButtonComponent$UrlMethod p2, Package p3, String p4, String p5, String p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        new ButtonComponentStyle$Action$CustomWebCheckout(p0, p1, p2, p3, p4, 0, 0);
        return;
    }

    public static ButtonComponentStyle$Action$CustomWebCheckout copy$default(ButtonComponentStyle$Action$CustomWebCheckout p0, NonEmptyMap p1, boolean p2, ButtonComponent$UrlMethod p3, Package p4, String p5, String p6, String p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(urls, autoDismiss, openMethod, rcPackage, packageParam, appUserIdParam, envParam);
        return ButtonComponentStyle$Action$CustomWebCheckout.copy(..);
    }

    public final NonEmptyMap component1() {
        return urls;
    }

    public final boolean component2() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component3() {
        return openMethod;
    }

    public final Package component4() {
        return rcPackage;
    }

    public final String component5() {
        return packageParam;
    }

    public final String component6() {
        return appUserIdParam;
    }

    public final String component7() {
        return envParam;
    }

    public final ButtonComponentStyle$Action$CustomWebCheckout copy(NonEmptyMap p0, boolean p1, ButtonComponent$UrlMethod p2, Package p3, String p4, String p5, String p6) {
        p0.getClass();
        p2.getClass();
        new ButtonComponentStyle$Action$CustomWebCheckout(p0, p1, p2, p3, p4, p5, p6);
        return new ButtonComponentStyle$Action$CustomWebCheckout(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(urls, urls);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(autoDismiss, autoDismiss)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(openMethod, openMethod)) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(packageParam, packageParam);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(appUserIdParam, appUserIdParam);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(envParam, envParam);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        return 1;
    }

    public final String getAppUserIdParam() {
        return appUserIdParam;
    }

    public final boolean getAutoDismiss() {
        return autoDismiss;
    }

    public String getDescription() {
        return "custom_web_checkout";
    }

    public final String getEnvParam() {
        return envParam;
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public final String getPackageParam() {
        return packageParam;
    }

    public final Package getRcPackage() {
        return rcPackage;
    }

    public final NonEmptyMap getUrls() {
        return urls;
    }

    public int hashCode() {
        urls.hashCode();
        xp5.e(NonEmptyMap.hashCode(..), 31, autoDismiss);
        openMethod.hashCode();
        if (if-nez(rcPackage)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(packageParam)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(appUserIdParam)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(envParam)) goto L_41;
      L_41:
        envParam.hashCode();
      L_45:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomWebCheckout(urls=");
        new StringBuilder(..).append(urls);
        new StringBuilder(..).append(", autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", packageParam=");
        new StringBuilder(..).append(packageParam);
        new StringBuilder(..).append(", appUserIdParam=");
        new StringBuilder(..).append(appUserIdParam);
        new StringBuilder(..).append(", envParam=");
        sx2.r(new StringBuilder(..), envParam, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$DefaultImpls {
    public static String getDescription(ButtonComponentStyle$Action p0) {
        ButtonComponentStyle$Action.access$getDescription$jd(p0);
        return ButtonComponentStyle$Action.access$getDescription$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateBack
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NavigateBack {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$NavigateBack INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$NavigateBack();
        INSTANCE = new ButtonComponentStyle$Action$NavigateBack(..);
        return;
    }

    private ButtonComponentStyle$Action$NavigateBack() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateTo
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NavigateTo {
    public static final int $stable = 8;
    private final ButtonComponentStyle$Action$NavigateTo$Destination destination;

    public ButtonComponentStyle$Action$NavigateTo(ButtonComponentStyle$Action$NavigateTo$Destination p0) {
        p0.getClass();
        new Object();
        destination = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(destination, destination);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final ButtonComponentStyle$Action$NavigateTo$Destination getDestination() {
        return destination;
    }

    public int hashCode() {
        destination.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("NavigateTo(destination=");
        new StringBuilder(..).append(destination);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateTo$Destination
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public abstract class ButtonComponentStyle$Action$NavigateTo$Destination {
}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter();
        INSTANCE = new ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter(..);
        return;
    }

    private ButtonComponentStyle$Action$NavigateTo$Destination$CustomerCenter() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateTo$Destination$Sheet
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NavigateTo$Destination$Sheet {
    public static final int $stable;
    private final boolean backgroundBlur;
    private final String id;
    private final String name;
    private final Size size;
    private final ComponentStyle stack;

    public ButtonComponentStyle$Action$NavigateTo$Destination$Sheet(String p0, String p1, ComponentStyle p2, boolean p3, Size p4) {
        p0.getClass();
        p2.getClass();
        new Object();
        id = p0;
        name = p1;
        stack = p2;
        backgroundBlur = p3;
        size = p4;
        return;
    }

    public static ButtonComponentStyle$Action$NavigateTo$Destination$Sheet copy$default(ButtonComponentStyle$Action$NavigateTo$Destination$Sheet p0, String p1, String p2, ComponentStyle p3, boolean p4, Size p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(id, name, stack, backgroundBlur, size);
        return ButtonComponentStyle$Action$NavigateTo$Destination$Sheet.copy(..);
    }

    public final String component1() {
        return id;
    }

    public final String component2() {
        return name;
    }

    public final ComponentStyle component3() {
        return stack;
    }

    public final boolean component4() {
        return backgroundBlur;
    }

    public final Size component5() {
        return size;
    }

    public final ButtonComponentStyle$Action$NavigateTo$Destination$Sheet copy(String p0, String p1, ComponentStyle p2, boolean p3, Size p4) {
        p0.getClass();
        p2.getClass();
        new ButtonComponentStyle$Action$NavigateTo$Destination$Sheet(p0, p1, p2, p3, p4);
        return new ButtonComponentStyle$Action$NavigateTo$Destination$Sheet(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(backgroundBlur, backgroundBlur)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(size, size);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final boolean getBackgroundBlur() {
        return backgroundBlur;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final Size getSize() {
        return size;
    }

    public final ComponentStyle getStack() {
        return stack;
    }

    public int hashCode() {
        id.hashCode();
        if (if-nez(name)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        stack.hashCode();
        xp5.e(Object.hashCode(..), 31, backgroundBlur);
        if (if-nez(size)) goto L_29;
      L_29:
        size.hashCode();
      L_2d:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("Sheet(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(", backgroundBlur=");
        new StringBuilder(..).append(backgroundBlur);
        new StringBuilder(..).append(", size=");
        new StringBuilder(..).append(size);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NavigateTo$Destination$Url
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NavigateTo$Destination$Url {
    public static final int $stable = 8;
    private final String componentInteractionValue;
    private final ButtonComponent$UrlMethod method;
    private final NonEmptyMap urls;

    public ButtonComponentStyle$Action$NavigateTo$Destination$Url(NonEmptyMap p0, ButtonComponent$UrlMethod p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        urls = p0;
        method = p1;
        componentInteractionValue = p2;
        return;
    }

    public ButtonComponentStyle$Action$NavigateTo$Destination$Url(NonEmptyMap p0, ButtonComponent$UrlMethod p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        new ButtonComponentStyle$Action$NavigateTo$Destination$Url(p0, p1, "navigate_to_url");
        return;
    }

    public static ButtonComponentStyle$Action$NavigateTo$Destination$Url copy$default(ButtonComponentStyle$Action$NavigateTo$Destination$Url p0, NonEmptyMap p1, ButtonComponent$UrlMethod p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(urls, method, componentInteractionValue);
        return ButtonComponentStyle$Action$NavigateTo$Destination$Url.copy(..);
    }

    public final NonEmptyMap component1() {
        return urls;
    }

    public final ButtonComponent$UrlMethod component2() {
        return method;
    }

    public final String component3() {
        return componentInteractionValue;
    }

    public final ButtonComponentStyle$Action$NavigateTo$Destination$Url copy(NonEmptyMap p0, ButtonComponent$UrlMethod p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new ButtonComponentStyle$Action$NavigateTo$Destination$Url(p0, p1, p2);
        return new ButtonComponentStyle$Action$NavigateTo$Destination$Url(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(urls, urls);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(method, method)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(componentInteractionValue, componentInteractionValue);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getComponentInteractionValue() {
        return componentInteractionValue;
    }

    public final ButtonComponent$UrlMethod getMethod() {
        return method;
    }

    public final NonEmptyMap getUrls() {
        return urls;
    }

    public int hashCode() {
        urls.hashCode();
        method.hashCode();
        componentInteractionValue.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Url(urls=");
        new StringBuilder(..).append(urls);
        new StringBuilder(..).append(", method=");
        new StringBuilder(..).append(method);
        new StringBuilder(..).append(", componentInteractionValue=");
        sx2.r(new StringBuilder(..), componentInteractionValue, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$NoOp
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$NoOp {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$NoOp INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$NoOp();
        INSTANCE = new ButtonComponentStyle$Action$NoOp(..);
        return;
    }

    private ButtonComponentStyle$Action$NoOp() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$PurchasePackage
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$PurchasePackage {
    public static final int $stable = 8;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;

    public ButtonComponentStyle$Action$PurchasePackage(Package p0, ResolvedOffer p1) {
        new Object();
        rcPackage = p0;
        resolvedOffer = p1;
        return;
    }

    public ButtonComponentStyle$Action$PurchasePackage(Package p0, ResolvedOffer p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ButtonComponentStyle$Action$PurchasePackage(p0, 0);
        return;
    }

    public static ButtonComponentStyle$Action$PurchasePackage copy$default(ButtonComponentStyle$Action$PurchasePackage p0, Package p1, ResolvedOffer p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(rcPackage, resolvedOffer);
        return ButtonComponentStyle$Action$PurchasePackage.copy(..);
    }

    public final Package component1() {
        return rcPackage;
    }

    public final ResolvedOffer component2() {
        return resolvedOffer;
    }

    public final ButtonComponentStyle$Action$PurchasePackage copy(Package p0, ResolvedOffer p1) {
        new ButtonComponentStyle$Action$PurchasePackage(p0, p1);
        return new ButtonComponentStyle$Action$PurchasePackage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public String getDescription() {
        return "in_app_checkout";
    }

    public final Package getRcPackage() {
        return rcPackage;
    }

    public final ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public int hashCode() {
        if (if-nez(rcPackage)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(resolvedOffer)) goto L_12;
      L_12:
        resolvedOffer.hashCode();
      L_16:
        return Package.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PurchasePackage(rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$RestorePurchases
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$RestorePurchases {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$RestorePurchases INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$RestorePurchases();
        INSTANCE = new ButtonComponentStyle$Action$RestorePurchases(..);
        return;
    }

    private ButtonComponentStyle$Action$RestorePurchases() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$WebCheckout
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$WebCheckout {
    public static final int $stable = 8;
    private final boolean autoDismiss;
    private final ButtonComponent$UrlMethod openMethod;
    private final Package rcPackage;

    public ButtonComponentStyle$Action$WebCheckout(Package p0, boolean p1, ButtonComponent$UrlMethod p2) {
        p2.getClass();
        new Object();
        rcPackage = p0;
        autoDismiss = p1;
        openMethod = p2;
        return;
    }

    public static ButtonComponentStyle$Action$WebCheckout copy$default(ButtonComponentStyle$Action$WebCheckout p0, Package p1, boolean p2, ButtonComponent$UrlMethod p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(rcPackage, autoDismiss, openMethod);
        return ButtonComponentStyle$Action$WebCheckout.copy(..);
    }

    public final Package component1() {
        return rcPackage;
    }

    public final boolean component2() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component3() {
        return openMethod;
    }

    public final ButtonComponentStyle$Action$WebCheckout copy(Package p0, boolean p1, ButtonComponent$UrlMethod p2) {
        p2.getClass();
        new ButtonComponentStyle$Action$WebCheckout(p0, p1, p2);
        return new ButtonComponentStyle$Action$WebCheckout(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(autoDismiss, autoDismiss)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(openMethod, openMethod)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final boolean getAutoDismiss() {
        return autoDismiss;
    }

    public String getDescription() {
        return "web_checkout";
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public final Package getRcPackage() {
        return rcPackage;
    }

    public int hashCode() {
        if (if-nez(rcPackage)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        xp5.e(Package.hashCode(..), 31, autoDismiss);
        openMethod.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebCheckout(rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$WebProductSelection
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$WebProductSelection {
    public static final int $stable;
    private final boolean autoDismiss;
    private final ButtonComponent$UrlMethod openMethod;

    public ButtonComponentStyle$Action$WebProductSelection(boolean p0, ButtonComponent$UrlMethod p1) {
        p1.getClass();
        new Object();
        autoDismiss = p0;
        openMethod = p1;
        return;
    }

    public static ButtonComponentStyle$Action$WebProductSelection copy$default(ButtonComponentStyle$Action$WebProductSelection p0, boolean p1, ButtonComponent$UrlMethod p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(autoDismiss, openMethod);
        return ButtonComponentStyle$Action$WebProductSelection.copy(..);
    }

    public final boolean component1() {
        return autoDismiss;
    }

    public final ButtonComponent$UrlMethod component2() {
        return openMethod;
    }

    public final ButtonComponentStyle$Action$WebProductSelection copy(boolean p0, ButtonComponent$UrlMethod p1) {
        p1.getClass();
        new ButtonComponentStyle$Action$WebProductSelection(p0, p1);
        return new ButtonComponentStyle$Action$WebProductSelection(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(autoDismiss, autoDismiss)) goto L_13;
        return 0;
      L_13:
        if (if-eq(openMethod, openMethod)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final boolean getAutoDismiss() {
        return autoDismiss;
    }

    public String getDescription() {
        return "web_product_selection";
    }

    public final ButtonComponent$UrlMethod getOpenMethod() {
        return openMethod;
    }

    public int hashCode() {
        Boolean.hashCode(autoDismiss);
        openMethod.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebProductSelection(autoDismiss=");
        new StringBuilder(..).append(autoDismiss);
        new StringBuilder(..).append(", openMethod=");
        new StringBuilder(..).append(openMethod);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle$Action$WorkflowTrigger
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class ButtonComponentStyle$Action$WorkflowTrigger {
    public static final int $stable;
    public static final ButtonComponentStyle$Action$WorkflowTrigger INSTANCE;

    static <clinit>() {
        new ButtonComponentStyle$Action$WorkflowTrigger();
        INSTANCE = new ButtonComponentStyle$Action$WorkflowTrigger(..);
        return;
    }

    private ButtonComponentStyle$Action$WorkflowTrigger() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.CarouselComponentStyle$IndicatorStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class CarouselComponentStyle$IndicatorStyles {
    public static final int $stable;
    private final ColorStyles color;
    private final float height;
    private final ColorStyles strokeColor;
    private final bf1 strokeWidth;
    private final float width;

    private CarouselComponentStyle$IndicatorStyles(float p0, float p1, ColorStyles p2, ColorStyles p3, bf1 p4) {
        p2.getClass();
        new Object();
        width = p0;
        height = p1;
        color = p2;
        strokeColor = p3;
        strokeWidth = p4;
        return;
    }

    public CarouselComponentStyle$IndicatorStyles(float p0, float p1, ColorStyles p2, ColorStyles p3, bf1 p4, DefaultConstructorMarker p5) {
        new CarouselComponentStyle$IndicatorStyles(p0, p1, p2, p3, p4);
        return;
    }

    public static CarouselComponentStyle$IndicatorStyles copy-EwDJqH8$default(CarouselComponentStyle$IndicatorStyles p0, float p1, float p2, ColorStyles p3, ColorStyles p4, bf1 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy-EwDJqH8(width, height, color, strokeColor, strokeWidth);
        return CarouselComponentStyle$IndicatorStyles.copy-EwDJqH8(..);
    }

    public final float component1-D9Ej5fM() {
        return width;
    }

    public final float component2-D9Ej5fM() {
        return height;
    }

    public final ColorStyles component3() {
        return color;
    }

    public final ColorStyles component4() {
        return strokeColor;
    }

    public final bf1 component5-lTKBWiU() {
        return strokeWidth;
    }

    public final CarouselComponentStyle$IndicatorStyles copy-EwDJqH8(float p0, float p1, ColorStyles p2, ColorStyles p3, bf1 p4) {
        p2.getClass();
        new CarouselComponentStyle$IndicatorStyles(p0, p1, p2, p3, p4, 0);
        return new CarouselComponentStyle$IndicatorStyles(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_3;
      L_3:
        if (if-nez(v0)) goto L_8;
      L_8:
        bf1.d(width, width);
        if (if-nez(bf1.d(..))) goto L_15;
      L_15:
        bf1.d(height, height);
        if (if-nez(bf1.d(..))) goto L_20;
      L_20:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_2b;
      L_2b:
        Intrinsics.c(strokeColor, strokeColor);
        if (if-nez(Intrinsics.c(..))) goto L_36;
      L_36:
        Intrinsics.c(strokeWidth, strokeWidth);
        if (if-nez(Intrinsics.c(..))) goto L_42;
      L_40:
        return 0;
      L_42:
        return 1;
    }

    public final ColorStyles getColor() {
        return color;
    }

    public final float getHeight-D9Ej5fM() {
        return height;
    }

    public final ColorStyles getStrokeColor() {
        return strokeColor;
    }

    public final bf1 getStrokeWidth-lTKBWiU() {
        return strokeWidth;
    }

    public final float getWidth-D9Ej5fM() {
        return width;
    }

    public int hashCode() {
        Float.hashCode(width);
        db0.a(Float.hashCode(..), 31, height);
        color.hashCode();
        if (if-nez(strokeColor)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(strokeWidth)) goto L_29;
      L_29:
        Float.hashCode(d);
      L_2f:
        return ColorStyles.hashCode(..);
    }

    public String toString() {
        new StringBuilder("IndicatorStyles(width=");
        g.q(width, new StringBuilder(..), ", height=");
        g.q(height, new StringBuilder(..), ", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(", strokeColor=");
        new StringBuilder(..).append(strokeColor);
        new StringBuilder(..).append(", strokeWidth=");
        new StringBuilder(..).append(strokeWidth);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.CarouselComponentStyle$PageControlStyles
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class CarouselComponentStyle$PageControlStyles {
    public static final int $stable;
    private final CarouselComponentStyle$IndicatorStyles active;
    private final ColorStyles backgroundColor;
    private final BorderStyles border;
    private final CarouselComponentStyle$IndicatorStyles default;
    private final cd4 margin;
    private final cd4 padding;
    private final CarouselComponent$PageControl$Position position;
    private final ShadowStyles shadow;
    private final Shape shape;
    private final float spacing;

    private CarouselComponentStyle$PageControlStyles(CarouselComponent$PageControl$Position p0, float p1, cd4 p2, cd4 p3, ColorStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, CarouselComponentStyle$IndicatorStyles p8, CarouselComponentStyle$IndicatorStyles p9) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        new Object();
        position = p0;
        spacing = p1;
        padding = p2;
        margin = p3;
        backgroundColor = p4;
        shape = p5;
        border = p6;
        shadow = p7;
        active = p8;
        default = p9;
        return;
    }

    public CarouselComponentStyle$PageControlStyles(CarouselComponent$PageControl$Position p0, float p1, cd4 p2, cd4 p3, ColorStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, CarouselComponentStyle$IndicatorStyles p8, CarouselComponentStyle$IndicatorStyles p9, DefaultConstructorMarker p10) {
        new CarouselComponentStyle$PageControlStyles(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static CarouselComponentStyle$PageControlStyles copy-jfnsLPA$default(CarouselComponentStyle$PageControlStyles p0, CarouselComponent$PageControl$Position p1, float p2, cd4 p3, cd4 p4, ColorStyles p5, Shape p6, BorderStyles p7, ShadowStyles p8, CarouselComponentStyle$IndicatorStyles p9, CarouselComponentStyle$IndicatorStyles p10, int p11, Object p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_c;
      L_c:
        if (if-eqz(p12)) goto L_12;
      L_12:
        if (if-eqz(p12)) goto L_18;
      L_18:
        if (if-eqz(p12)) goto L_1e;
      L_1e:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p12)) goto L_2a;
      L_2a:
        if (if-eqz(p12)) goto L_30;
      L_30:
        if (if-eqz(p12)) goto L_36;
      L_36:
        if (if-eqz(p11)) goto L_3c;
      L_3c:
        p0.copy-jfnsLPA(position, spacing, padding, margin, backgroundColor, shape, border, shadow, active, default);
        return CarouselComponentStyle$PageControlStyles.copy-jfnsLPA(..);
    }

    public final CarouselComponent$PageControl$Position component1() {
        return position;
    }

    public final CarouselComponentStyle$IndicatorStyles component10() {
        return default;
    }

    public final float component2-D9Ej5fM() {
        return spacing;
    }

    public final cd4 component3() {
        return padding;
    }

    public final cd4 component4() {
        return margin;
    }

    public final ColorStyles component5() {
        return backgroundColor;
    }

    public final Shape component6() {
        return shape;
    }

    public final BorderStyles component7() {
        return border;
    }

    public final ShadowStyles component8() {
        return shadow;
    }

    public final CarouselComponentStyle$IndicatorStyles component9() {
        return active;
    }

    public final CarouselComponentStyle$PageControlStyles copy-jfnsLPA(CarouselComponent$PageControl$Position p0, float p1, cd4 p2, cd4 p3, ColorStyles p4, Shape p5, BorderStyles p6, ShadowStyles p7, CarouselComponentStyle$IndicatorStyles p8, CarouselComponentStyle$IndicatorStyles p9) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        p9.getClass();
        new CarouselComponentStyle$PageControlStyles(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, 0);
        return new CarouselComponentStyle$PageControlStyles(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
      L_4:
        if (if-nez(v0)) goto L_a;
      L_a:
        if (if-eq(position, position)) goto L_13;
      L_13:
        bf1.d(spacing, spacing);
        if (if-nez(bf1.d(..))) goto L_1e;
      L_1e:
        Intrinsics.c(padding, padding);
        if (if-nez(Intrinsics.c(..))) goto L_29;
      L_29:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_34;
      L_34:
        Intrinsics.c(backgroundColor, backgroundColor);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
      L_3f:
        Intrinsics.c(shape, shape);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
      L_4a:
        Intrinsics.c(border, border);
        if (if-nez(Intrinsics.c(..))) goto L_55;
      L_55:
        Intrinsics.c(shadow, shadow);
        if (if-nez(Intrinsics.c(..))) goto L_60;
      L_60:
        Intrinsics.c(active, active);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
      L_6b:
        Intrinsics.c(default, default);
        if (if-nez(Intrinsics.c(..))) goto L_77;
      L_75:
        return 0;
      L_77:
        return 1;
    }

    public final CarouselComponentStyle$IndicatorStyles getActive() {
        return active;
    }

    public final ColorStyles getBackgroundColor() {
        return backgroundColor;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final CarouselComponentStyle$IndicatorStyles getDefault() {
        return default;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public final cd4 getPadding() {
        return padding;
    }

    public final CarouselComponent$PageControl$Position getPosition() {
        return position;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final Shape getShape() {
        return shape;
    }

    public final float getSpacing-D9Ej5fM() {
        return spacing;
    }

    public int hashCode() {
        position.hashCode();
        db0.a(Object.hashCode(..), 31, spacing);
        padding.hashCode();
        margin.hashCode();
        if (if-nez(backgroundColor)) goto L_26;
      L_26:
        0.hashCode();
      L_2a:
        shape.hashCode();
        if (if-nez(border)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(shadow)) goto L_45;
      L_45:
        shadow.hashCode();
      L_49:
        active.hashCode();
        default.hashCode();
        return CarouselComponentStyle$IndicatorStyles.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PageControlStyles(position=");
        new StringBuilder(..).append(position);
        new StringBuilder(..).append(", spacing=");
        g.q(spacing, new StringBuilder(..), ", padding=");
        new StringBuilder(..).append(padding);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", backgroundColor=");
        new StringBuilder(..).append(backgroundColor);
        new StringBuilder(..).append(", shape=");
        new StringBuilder(..).append(shape);
        new StringBuilder(..).append(", border=");
        new StringBuilder(..).append(border);
        new StringBuilder(..).append(", shadow=");
        new StringBuilder(..).append(shadow);
        new StringBuilder(..).append(", active=");
        new StringBuilder(..).append(active);
        new StringBuilder(..).append(", default=");
        new StringBuilder(..).append(default);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.IconComponentStyle$Background
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class IconComponentStyle$Background {
    public static final int $stable;
    private final BorderStyles border;
    private final ColorStyles color;
    private final ShadowStyles shadow;
    private final MaskShape shape;

    public IconComponentStyle$Background(ColorStyles p0, MaskShape p1, BorderStyles p2, ShadowStyles p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        color = p0;
        shape = p1;
        border = p2;
        shadow = p3;
        return;
    }

    public IconComponentStyle$Background(ColorStyles p0, MaskShape p1, BorderStyles p2, ShadowStyles p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        new IconComponentStyle$Background(p0, p1, 0, 0);
        return;
    }

    public final BorderStyles getBorder() {
        return border;
    }

    public final ColorStyles getColor() {
        return color;
    }

    public final ShadowStyles getShadow() {
        return shadow;
    }

    public final MaskShape getShape() {
        return shape;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StyleFactory$Companion {
    private StyleFactory$Companion() {
        new Object();
        return;
    }

    public StyleFactory$Companion(DefaultConstructorMarker p0) {
        new StyleFactory$Companion();
        return;
    }

    public final Shape$Rectangle getDEFAULT_SHAPE$revenuecatui_defaultsRelease() {
        StyleFactory.access$getDEFAULT_SHAPE$cp();
        return StyleFactory.access$getDEFAULT_SHAPE$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$StyleFactoryScope
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$StyleFactoryScope {
    private CountdownComponent$CountFrom countFrom;
    private final Map countPredicates;
    private final Map countValues;
    private Date countdownDate;
    private Integer defaultTabIndex;
    private Map enclosingTabContextNamesById;
    private String enclosingTabsComponentName;
    private int enclosingTabsDefaultTabIndexForInteraction;
    private List enclosingTabsOrderedTabIds;
    private PaywallState$Loaded$Components$AvailablePackages$Info packageInfo;
    private final Map packagesByTab;
    private final List packagesOutsideTabs;
    private TabControlStyle tabControl;
    private Integer tabControlIndex;
    private Integer tabIndex;
    private final StyleFactory$StyleFactoryScope$WindowInsetsState windowInsetsState;

    public StyleFactory$StyleFactoryScope() {
        new StyleFactory$StyleFactoryScope(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public StyleFactory$StyleFactoryScope(PaywallState$Loaded$Components$AvailablePackages$Info p0, TabControlStyle p1, Integer p2, Integer p3, String p4, List p5, Map p6, int p7, Date p8, CountdownComponent$CountFrom p9, Map p10, Map p11) {
        p5.getClass();
        p6.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        new Object();
        packageInfo = p0;
        tabControl = p1;
        tabControlIndex = p2;
        tabIndex = p3;
        enclosingTabsComponentName = p4;
        enclosingTabsOrderedTabIds = p5;
        enclosingTabContextNamesById = p6;
        enclosingTabsDefaultTabIndexForInteraction = p7;
        countdownDate = p8;
        countFrom = p9;
        countPredicates = p10;
        countValues = p11;
        new StyleFactory$StyleFactoryScope$WindowInsetsState();
        windowInsetsState = new StyleFactory$StyleFactoryScope$WindowInsetsState(..);
        new ArrayList();
        packagesOutsideTabs = new ArrayList(..);
        new LinkedHashMap();
        packagesByTab = new LinkedHashMap(..);
        return;
    }

    public StyleFactory$StyleFactoryScope(PaywallState$Loaded$Components$AvailablePackages$Info p0, TabControlStyle p1, Integer p2, Integer p3, String p4, List p5, Map p6, int p7, Date p8, CountdownComponent$CountFrom p9, Map p10, Map p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_b;
      L_b:
        if (if-eqz(p13)) goto L_10;
      L_10:
        if (if-eqz(p13)) goto L_15;
      L_15:
        if (if-eqz(p13)) goto L_1a;
      L_1a:
        if (if-eqz(p13)) goto L_20;
      L_20:
        if (if-eqz(p13)) goto L_28;
        c.c();
      L_28:
        if (if-eqz(p13)) goto L_2d;
      L_2d:
        if (if-eqz(p13)) goto L_32;
      L_32:
        if (if-eqz(p13)) goto L_38;
      L_38:
        if (if-eqz(p13)) goto L_41;
        new LinkedHashMap();
      L_41:
        if (if-eqz(p12)) goto L_4a;
        new LinkedHashMap();
      L_4a:
        new StyleFactory$StyleFactoryScope(0, 0, 0, 0, 0, EmptyList.d, c.c(..), 0, 0, CountdownComponent$CountFrom.DAYS, new LinkedHashMap(..), new LinkedHashMap(..));
        return;
    }

    public static final Map access$getCountPredicates$p(StyleFactory$StyleFactoryScope p0) {
        return countPredicates;
    }

    public static final Map access$getCountValues$p(StyleFactory$StyleFactoryScope p0) {
        return countValues;
    }

    private final Map component11() {
        return countPredicates;
    }

    private final Map component12() {
        return countValues;
    }

    public static StyleFactory$StyleFactoryScope copy$default(StyleFactory$StyleFactoryScope p0, PaywallState$Loaded$Components$AvailablePackages$Info p1, TabControlStyle p2, Integer p3, Integer p4, String p5, List p6, Map p7, int p8, Date p9, CountdownComponent$CountFrom p10, Map p11, Map p12, int p13, Object p14) {
        if (if-eqz(p14)) goto L_6;
      L_6:
        if (if-eqz(p14)) goto L_c;
      L_c:
        if (if-eqz(p14)) goto L_12;
      L_12:
        if (if-eqz(p14)) goto L_18;
      L_18:
        if (if-eqz(p14)) goto L_1e;
      L_1e:
        if (if-eqz(p14)) goto L_24;
      L_24:
        if (if-eqz(p14)) goto L_2a;
      L_2a:
        if (if-eqz(p14)) goto L_30;
      L_30:
        if (if-eqz(p14)) goto L_36;
      L_36:
        if (if-eqz(p14)) goto L_3c;
      L_3c:
        if (if-eqz(p14)) goto L_42;
      L_42:
        if (if-eqz(p13)) goto L_48;
      L_48:
        p0.copy(packageInfo, tabControl, tabControlIndex, tabIndex, enclosingTabsComponentName, enclosingTabsOrderedTabIds, enclosingTabContextNamesById, enclosingTabsDefaultTabIndexForInteraction, countdownDate, countFrom, countPredicates, countValues);
        return StyleFactory$StyleFactoryScope.copy(..);
    }

    private static Object getApplyTopWindowInsets$delegate(StyleFactory$StyleFactoryScope p0) {
        new PropertyReference(windowInsetsState, StyleFactory$StyleFactoryScope$WindowInsetsState.class, "applyTopWindowInsets", "getApplyTopWindowInsets()Z", 0);
        f35.a.mutableProperty0(new PropertyReference(..));
        return g35.mutableProperty0(..);
    }

    private static Object getIgnoreTopWindowInsets$delegate(StyleFactory$StyleFactoryScope p0) {
        new PropertyReference(windowInsetsState, StyleFactory$StyleFactoryScope$WindowInsetsState.class, "ignoreTopWindowInsets", "getIgnoreTopWindowInsets()Z", 0);
        f35.a.mutableProperty0(new PropertyReference(..));
        return g35.mutableProperty0(..);
    }

    private final void recordPackage(PaywallState$Loaded$Components$AvailablePackages$Info p0) {
        if (if-nez(tabIndex)) goto L_a;
        packagesOutsideTabs.add(p0);
        return;
      L_a:
        packagesByTab.get(tabIndex);
        if (if-nez(Map.get(..))) goto L_1a;
        new ArrayList();
        packagesByTab.put(tabIndex, new ArrayList(..));
      L_1a:
        new ArrayList(..).add(p0);
        return;
    }

    public final ComponentStyle applyBottomWindowInsetsIfNecessary(ComponentStyle p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_77;
        if (if-eqz(v1)) goto L_3b;
        StackComponentStyle.copy-h6c5tkY$default(p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
      L_3b:
        if (if-eqz(v1)) goto L_74;
        StickyFooterComponentStyle.getStackComponentStyle();
        StackComponentStyle.copy-h6c5tkY$default(StickyFooterComponentStyle.getStackComponentStyle(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        StickyFooterComponentStyle.copy(StackComponentStyle.copy-h6c5tkY$default(..));
      L_74:
        StickyFooterComponentStyle.copy(..).getClass();
      L_77:
        return StickyFooterComponentStyle.copy(..);
    }

    public final ComponentStyle applyHorizontalWindowInsetsIfNecessary(ComponentStyle p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_b1;
        if (if-eqz(v1)) goto L_3b;
        StackComponentStyle.copy-h6c5tkY$default(p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
      L_3b:
        if (if-eqz(v1)) goto L_75;
        StickyFooterComponentStyle.getStackComponentStyle();
        StackComponentStyle.copy-h6c5tkY$default(StickyFooterComponentStyle.getStackComponentStyle(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        StickyFooterComponentStyle.copy(StackComponentStyle.copy-h6c5tkY$default(..));
      L_75:
        if (if-eqz(StackComponentStyle.copy-h6c5tkY$default(..))) goto L_ae;
        StickyFooterComponentStyle.copy(..).getStackComponentStyle();
        StackComponentStyle.copy-h6c5tkY$default(HeaderComponentStyle.getStackComponentStyle(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        StickyFooterComponentStyle.copy(..).copy(StackComponentStyle.copy-h6c5tkY$default(..));
      L_ae:
        HeaderComponentStyle.copy(..).getClass();
      L_b1:
        return HeaderComponentStyle.copy(..);
    }

    public final ComponentStyle applyTopWindowInsetsIfNotYetApplied(ComponentStyle p0) {
        p0.getClass();
        if (if-eqz(v2)) goto L_42;
        windowInsetsState.getTopWindowInsetsApplied();
        StackComponentStyle.copy-h6c5tkY$default(p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return StackComponentStyle.copy-h6c5tkY$default(..);
      L_42:
        if (if-eqz(v2)) goto L_83;
        p0.getStackComponentStyle();
        windowInsetsState.getTopWindowInsetsApplied();
        StackComponentStyle.copy-h6c5tkY$default(HeaderComponentStyle.getStackComponentStyle(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        p0.copy(StackComponentStyle.copy-h6c5tkY$default(..));
        return HeaderComponentStyle.copy(..);
      L_83:
        return p0;
    }

    public final PaywallState$Loaded$Components$AvailablePackages$Info component1() {
        return packageInfo;
    }

    public final CountdownComponent$CountFrom component10() {
        return countFrom;
    }

    public final TabControlStyle component2() {
        return tabControl;
    }

    public final Integer component3() {
        return tabControlIndex;
    }

    public final Integer component4() {
        return tabIndex;
    }

    public final String component5() {
        return enclosingTabsComponentName;
    }

    public final List component6() {
        return enclosingTabsOrderedTabIds;
    }

    public final Map component7() {
        return enclosingTabContextNamesById;
    }

    public final int component8() {
        return enclosingTabsDefaultTabIndexForInteraction;
    }

    public final Date component9() {
        return countdownDate;
    }

    public final StyleFactory$StyleFactoryScope copy(PaywallState$Loaded$Components$AvailablePackages$Info p0, TabControlStyle p1, Integer p2, Integer p3, String p4, List p5, Map p6, int p7, Date p8, CountdownComponent$CountFrom p9, Map p10, Map p11) {
        p5.getClass();
        p6.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        new StyleFactory$StyleFactoryScope(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return new StyleFactory$StyleFactoryScope(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packageInfo, packageInfo);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(tabControl, tabControl);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(tabControlIndex, tabControlIndex);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(enclosingTabsComponentName, enclosingTabsComponentName);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(enclosingTabsOrderedTabIds, enclosingTabsOrderedTabIds);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(enclosingTabContextNamesById, enclosingTabContextNamesById);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        if (if-eq(enclosingTabsDefaultTabIndexForInteraction, enclosingTabsDefaultTabIndexForInteraction)) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(countdownDate, countdownDate);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        if (if-eq(countFrom, countFrom)) goto L_72;
        return 0;
      L_72:
        Intrinsics.c(countPredicates, countPredicates);
        if (if-nez(Intrinsics.c(..))) goto L_7d;
        return 0;
      L_7d:
        Intrinsics.c(countValues, countValues);
        if (if-nez(Intrinsics.c(..))) goto L_88;
        return 0;
      L_88:
        return 1;
    }

    public final boolean getApplyTopWindowInsets() {
        windowInsetsState.getApplyTopWindowInsets();
        return StyleFactory$StyleFactoryScope$WindowInsetsState.getApplyTopWindowInsets(..);
    }

    public final CountdownComponent$CountFrom getCountFrom() {
        return countFrom;
    }

    public final Date getCountdownDate() {
        return countdownDate;
    }

    public final Integer getDefaultTabIndex() {
        return defaultTabIndex;
    }

    public final Map getEnclosingTabContextNamesById() {
        return enclosingTabContextNamesById;
    }

    public final String getEnclosingTabsComponentName() {
        return enclosingTabsComponentName;
    }

    public final int getEnclosingTabsDefaultTabIndexForInteraction() {
        return enclosingTabsDefaultTabIndexForInteraction;
    }

    public final List getEnclosingTabsOrderedTabIds() {
        return enclosingTabsOrderedTabIds;
    }

    public final boolean getHeroImageDetected() {
        windowInsetsState.getHeroImageDetected();
        return StyleFactory$StyleFactoryScope$WindowInsetsState.getHeroImageDetected(..);
    }

    public final boolean getIgnoreTopWindowInsets() {
        windowInsetsState.getIgnoreTopWindowInsets();
        return StyleFactory$StyleFactoryScope$WindowInsetsState.getIgnoreTopWindowInsets(..);
    }

    public final OfferEligibility getOfferEligibility() {
        if (if-eqz(packageInfo)) goto L_11;
        packageInfo.getResolvedOffer();
        packageInfo.getPkg();
        PackageExtensionsKt.calculateOfferEligibility(PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..), PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..));
        return PackageExtensionsKt.calculateOfferEligibility(..);
      L_11:
        return 0;
    }

    public final PaywallState$Loaded$Components$AvailablePackages$Info getPackageInfo() {
        return packageInfo;
    }

    public final PaywallState$Loaded$Components$AvailablePackages getPackages() {
        new PaywallState$Loaded$Components$AvailablePackages(packagesOutsideTabs, packagesByTab);
        return new PaywallState$Loaded$Components$AvailablePackages(..);
    }

    public final Package getRcPackage() {
        if (if-eqz(packageInfo)) goto L_9;
        packageInfo.getPkg();
        return PaywallState$Loaded$Components$AvailablePackages$Info.getPkg(..);
      L_9:
        return 0;
    }

    public final ResolvedOffer getResolvedOffer() {
        if (if-eqz(packageInfo)) goto L_9;
        packageInfo.getResolvedOffer();
        return PaywallState$Loaded$Components$AvailablePackages$Info.getResolvedOffer(..);
      L_9:
        return 0;
    }

    public final TabControlStyle getTabControl() {
        return tabControl;
    }

    public final Integer getTabControlIndex() {
        return tabControlIndex;
    }

    public final Integer getTabIndex() {
        return tabIndex;
    }

    public final StyleFactory$StyleFactoryScope$WindowInsetsState getWindowInsetsState() {
        return windowInsetsState;
    }

    public int hashCode() {
        if (if-nez(packageInfo)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(tabControl)) goto L_14;
      L_14:
        0.hashCode();
      L_18:
        if (if-nez(tabControlIndex)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(tabIndex)) goto L_2c;
      L_2c:
        0.hashCode();
      L_30:
        if (if-nez(enclosingTabsComponentName)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        xp5.d(PaywallState$Loaded$Components$AvailablePackages$Info.hashCode(..), 31, enclosingTabsOrderedTabIds);
        xp5.h(enclosingTabContextNamesById, xp5.d(..), 31);
        sx2.a(enclosingTabsDefaultTabIndexForInteraction, xp5.h(..), 31);
        if (if-nez(countdownDate)) goto L_55;
      L_55:
        countdownDate.hashCode();
      L_59:
        countFrom.hashCode();
        xp5.h(countPredicates, Object.hashCode(..), 31);
        countValues.hashCode();
        return Object.hashCode(..);
    }

    public final void recordComponent(PaywallComponent p0) {
        p0.getClass();
        countPredicates.entrySet();
        Map.entrySet(..).iterator();
      L_d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_59;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).intValue();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).invoke(p0);
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_d;
        Integer.valueOf(Number.intValue(..));
        countValues.get(Integer.valueOf(..));
        if (if-eqz(Map.get(..))) goto L_48;
        Map.get(..).intValue();
      L_48:
      L_49:
        Integer.valueOf(Number.intValue(..));
        Integer.valueOf(0);
        countValues.put(Integer.valueOf(..), Integer.valueOf(..));
      L_59:
        windowInsetsState.handleHeaderMediaViewWindowInsets(p0);
        return;
    }

    public final void setCountFrom(CountdownComponent$CountFrom p0) {
        p0.getClass();
        countFrom = p0;
        return;
    }

    public final void setCountdownDate(Date p0) {
        countdownDate = p0;
        return;
    }

    public final void setDefaultTabIndex(Integer p0) {
        defaultTabIndex = p0;
        return;
    }

    public final void setEnclosingTabContextNamesById(Map p0) {
        p0.getClass();
        enclosingTabContextNamesById = p0;
        return;
    }

    public final void setEnclosingTabsComponentName(String p0) {
        enclosingTabsComponentName = p0;
        return;
    }

    public final void setEnclosingTabsDefaultTabIndexForInteraction(int p0) {
        enclosingTabsDefaultTabIndexForInteraction = p0;
        return;
    }

    public final void setEnclosingTabsOrderedTabIds(List p0) {
        p0.getClass();
        enclosingTabsOrderedTabIds = p0;
        return;
    }

    public final void setPackageInfo(PaywallState$Loaded$Components$AvailablePackages$Info p0) {
        packageInfo = p0;
        return;
    }

    public final void setTabControl(TabControlStyle p0) {
        tabControl = p0;
        return;
    }

    public final void setTabControlIndex(Integer p0) {
        tabControlIndex = p0;
        return;
    }

    public final void setTabIndex(Integer p0) {
        tabIndex = p0;
        return;
    }

    public String toString() {
        new StringBuilder("StyleFactoryScope(packageInfo=");
        new StringBuilder(..).append(packageInfo);
        new StringBuilder(..).append(", tabControl=");
        new StringBuilder(..).append(tabControl);
        new StringBuilder(..).append(", tabControlIndex=");
        new StringBuilder(..).append(tabControlIndex);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", enclosingTabsComponentName=");
        new StringBuilder(..).append(enclosingTabsComponentName);
        new StringBuilder(..).append(", enclosingTabsOrderedTabIds=");
        new StringBuilder(..).append(enclosingTabsOrderedTabIds);
        new StringBuilder(..).append(", enclosingTabContextNamesById=");
        new StringBuilder(..).append(enclosingTabContextNamesById);
        new StringBuilder(..).append(", enclosingTabsDefaultTabIndexForInteraction=");
        new StringBuilder(..).append(enclosingTabsDefaultTabIndexForInteraction);
        new StringBuilder(..).append(", countdownDate=");
        new StringBuilder(..).append(countdownDate);
        new StringBuilder(..).append(", countFrom=");
        new StringBuilder(..).append(countFrom);
        new StringBuilder(..).append(", countPredicates=");
        new StringBuilder(..).append(countPredicates);
        new StringBuilder(..).append(", countValues=");
        xp5.o(new StringBuilder(..), countValues, 41);
        return xp5.o(..);
    }

    public final StyleFactory$StyleFactoryScope$WithCount withCount(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(this);
        Map.keySet();
        CollectionsKt.W(Map.keySet(..));
        if (if-eqz(CollectionsKt.W(..))) goto L_1d;
        CollectionsKt.W(..).intValue();
      L_1d:
      L_1e:
        Integer.valueOf(-1);
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(this);
        Map.put(Integer.valueOf(..), p0);
        Integer.valueOf(-1);
        StyleFactory$StyleFactoryScope.access$getCountValues$p(this);
        Integer.valueOf(0);
        Map.put(Integer.valueOf(..), Integer.valueOf(..));
        p1.invoke(this);
        StyleFactory$StyleFactoryScope.access$getCountValues$p(this);
        Integer.valueOf(-1);
        c.d(StyleFactory$StyleFactoryScope.access$getCountValues$p(..), Integer.valueOf(..));
        c.d(..).intValue();
        new StyleFactory$StyleFactoryScope$WithCount(Function1.invoke(..), Number.intValue(..));
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(this);
        Integer.valueOf(-1);
        Map.remove(Integer.valueOf(..));
        StyleFactory$StyleFactoryScope.access$getCountValues$p(this);
        Integer.valueOf(-1);
        Map.remove(Integer.valueOf(..));
        return new StyleFactory$StyleFactoryScope$WithCount(..);
    }

    public final Object withCountdown(Date p0, CountdownComponent$CountFrom p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        StyleFactory$StyleFactoryScope.copy$default(this, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        countdownDate = p0;
        countFrom = p1;
        p2.invoke(this);
        countdownDate = countdownDate;
        countFrom = countFrom;
        return Function1.invoke(..);
    }

    public final Object withSelectedScope(PaywallState$Loaded$Components$AvailablePackages$Info p0, Integer p1, Function1 p2) {
        p2.getClass();
        if (if-eqz(p0)) goto L_a;
        StyleFactory$StyleFactoryScope.recordPackage(p0);
      L_a:
        StyleFactory$StyleFactoryScope.copy$default(this, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        packageInfo = p0;
        tabControlIndex = p1;
        p2.invoke(this);
        packageInfo = packageInfo;
        tabControlIndex = tabControlIndex;
        return Function1.invoke(..);
    }

    public final Object withTabControl(TabControlStyle p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        StyleFactory$StyleFactoryScope.copy$default(this, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        tabControl = p0;
        p1.invoke(this);
        tabControl = tabControl;
        return Function1.invoke(..);
    }

    public final Object withTabIndex(int p0, Function1 p1) {
        p1.getClass();
        StyleFactory$StyleFactoryScope.copy$default(this, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        Integer.valueOf(p0);
        tabIndex = Integer.valueOf(..);
        p1.invoke(this);
        tabIndex = tabIndex;
        return Function1.invoke(..);
    }

    public final Object withTabsInteractionContext(String p0, List p1, String p2, Function1 p3) {
        p1.getClass();
        p3.getClass();
        if (if-eqz(p0)) goto L_18;
        StringsKt.N(p0);
        if (if-nez(StringsKt.N(..))) goto L_18;
      L_18:
      L_19:
        enclosingTabsComponentName = 0;
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_2a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3e;
        Iterable.iterator(..).next();
        Iterator.next(..).getId();
        new ArrayList(..).add(TabsComponent$Tab.getId(..));
      L_3e:
        enclosingTabsOrderedTabIds = new ArrayList(..);
        new ArrayList();
        p1.iterator();
      L_49:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_76;
        Iterable.iterator(..).next();
        Iterator.next(..).getName();
        if (if-eqz(TabsComponent$Tab.getName(..))) goto L_6f;
        StringsKt.N(TabsComponent$Tab.getName(..));
        if (if-nez(StringsKt.N(..))) goto L_62;
      L_62:
      L_63:
        if (if-eqz(0)) goto L_6f;
        Iterator.next(..).getId();
        new Pair(TabsComponent$Tab.getId(..), 0);
      L_6f:
      L_70:
        if (if-eqz(0)) goto L_49;
        new ArrayList(..).add(0);
      L_76:
        c.o(new ArrayList(..));
        enclosingTabContextNamesById = c.o(..);
        if (if-eqz(p2)) goto L_b8;
        StringsKt.N(p2);
        if (if-nez(StringsKt.N(..))) goto L_86;
      L_86:
      L_87:
        if (if-eqz(0)) goto L_b8;
        p1.iterator();
      L_8e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a9;
        List.iterator(..).next();
        Iterator.next(..).getId();
        Intrinsics.c(TabsComponent$Tab.getId(..), 0);
        if (if-eqz(Intrinsics.c(..))) goto L_a6;
      L_a6:
      L_a9:
      L_aa:
        Integer.valueOf(-1);
        if (if-ne(-1, -1)) goto L_b1;
      L_b1:
      L_b2:
        if (if-eqz(Integer.valueOf(..))) goto L_b8;
        Integer.valueOf(..).intValue();
      L_b8:
        enclosingTabsDefaultTabIndexForInteraction = Integer.intValue(..);
        p3.invoke(this);
        enclosingTabsComponentName = enclosingTabsComponentName;
        enclosingTabsOrderedTabIds = enclosingTabsOrderedTabIds;
        enclosingTabContextNamesById = enclosingTabContextNamesById;
        enclosingTabsDefaultTabIndexForInteraction = enclosingTabsDefaultTabIndexForInteraction;
        return Function1.invoke(..);
        enclosingTabsComponentName = enclosingTabsComponentName;
        enclosingTabsOrderedTabIds = enclosingTabsOrderedTabIds;
        enclosingTabContextNamesById = enclosingTabContextNamesById;
        enclosingTabsDefaultTabIndexForInteraction = enclosingTabsDefaultTabIndexForInteraction;
        throw Function1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$StyleFactoryScope$WindowInsetsState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$StyleFactoryScope$WindowInsetsState {
    private boolean applyTopWindowInsets;
    private boolean heroImageDetected;
    private boolean ignoreTopWindowInsets;
    private boolean stillLookingForHeaderMedia;
    private boolean topWindowInsetsApplied;

    public StyleFactory$StyleFactoryScope$WindowInsetsState() {
        new Object();
        stillLookingForHeaderMedia = 1;
        return;
    }

    private final boolean isFill(SizeConstraint p0) {
        if (if-eqz(this)) goto L_6;
        return 1;
      L_6:
        if (if-eqz(this)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(1)) goto L_11;
        return 0;
      L_11:
        ra0.d();
        return 0;
    }

    private final boolean isHeaderMedia(PaywallComponent p0) {
        if (if-eqz(v0)) goto L_13;
        p0.getSize();
        ImageComponent.getSize(..).getWidth();
        StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(Size.getWidth(..));
        return StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(..);
      L_13:
        if (if-eqz(v0)) goto L_26;
        Size.getWidth(..).getSize();
        VideoComponent.getSize(..).getWidth();
        StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(Size.getWidth(..));
        return StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(..);
      L_26:
        if (if-eqz(v0)) goto L_39;
        Size.getWidth(..).getSize();
        WebViewComponent.getSize(..).getWidth();
        StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(Size.getWidth(..));
        return StyleFactory$StyleFactoryScope$WindowInsetsState.isFill(..);
      L_39:
        return 0;
    }

    public final boolean getApplyTopWindowInsets() {
        applyTopWindowInsets = 0;
        return applyTopWindowInsets;
    }

    public final boolean getHeroImageDetected() {
        return heroImageDetected;
    }

    public final boolean getIgnoreTopWindowInsets() {
        ignoreTopWindowInsets = 0;
        return ignoreTopWindowInsets;
    }

    public final boolean getTopWindowInsetsApplied() {
        return topWindowInsetsApplied;
    }

    public final void handleHeaderMediaViewWindowInsets(PaywallComponent p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_3f;
        if (if-eqz(stillLookingForHeaderMedia)) goto L_3e;
        p0.getDimension();
        if (if-eqz(v3)) goto L_2f;
        p0.getComponents();
        CollectionsKt.firstOrNull(StackComponent.getComponents(..));
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_2a;
        StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(CollectionsKt.firstOrNull(..));
        if (if-ne(StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..), 1)) goto L_2a;
      L_2a:
        topWindowInsetsApplied = 1;
        heroImageDetected = 1;
      L_2f:
        if (if-eqz(StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..))) goto L_34;
      L_34:
      L_36:
        if (if-eqz(1)) goto L_3b;
      L_38:
        applyTopWindowInsets = 1;
        return;
      L_3b:
        ra0.d();
      L_3e:
        return;
      L_3f:
        if (if-eqz(StackComponent.getDimension(..))) goto L_45;
      L_45:
      L_47:
        if (if-eqz(1)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(1)) goto L_5d;
        if (if-eqz(stillLookingForHeaderMedia)) goto L_5a;
        StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..));
        ignoreTopWindowInsets = StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..);
        heroImageDetected = StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..);
      L_5a:
        stillLookingForHeaderMedia = 1;
        return;
      L_5d:
        if (if-nez(StyleFactory$StyleFactoryScope$WindowInsetsState.isHeaderMedia(..))) goto L_63;
        stillLookingForHeaderMedia = 1;
      L_63:
        return;
    }

    public final void setApplyTopWindowInsets(boolean p0) {
        applyTopWindowInsets = p0;
        return;
    }

    public final void setHeroImageDetected(boolean p0) {
        heroImageDetected = p0;
        return;
    }

    public final void setIgnoreTopWindowInsets(boolean p0) {
        ignoreTopWindowInsets = p0;
        return;
    }

    public final void setTopWindowInsetsApplied(boolean p0) {
        topWindowInsetsApplied = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$StyleFactoryScope$WithCount
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StyleFactory$StyleFactoryScope$WithCount {
    public static final int $stable;
    private final int count;
    private final Object value;

    public StyleFactory$StyleFactoryScope$WithCount(Object p0, int p1) {
        new Object();
        value = p0;
        count = p1;
        return;
    }

    public static StyleFactory$StyleFactoryScope$WithCount copy$default(StyleFactory$StyleFactoryScope$WithCount p0, Object p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(value, count);
        return StyleFactory$StyleFactoryScope$WithCount.copy(..);
    }

    public final Object component1() {
        return value;
    }

    public final int component2() {
        return count;
    }

    public final StyleFactory$StyleFactoryScope$WithCount copy(Object p0, int p1) {
        new StyleFactory$StyleFactoryScope$WithCount(p0, p1);
        return new StyleFactory$StyleFactoryScope$WithCount(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(count, count)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final int getCount() {
        return count;
    }

    public final Object getValue() {
        return value;
    }

    public int hashCode() {
        if (if-nez(value)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        Integer.hashCode(count);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WithCount(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", count=");
        db0.l(new StringBuilder(..), count, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$StyleResult
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class StyleFactory$StyleResult {
    public static final int $stable;
    private final PaywallState$Loaded$Components$AvailablePackages availablePackages;
    private final ComponentStyle componentStyle;
    private final Integer defaultTabIndex;
    private final boolean heroImageDetected;

    public StyleFactory$StyleResult(ComponentStyle p0, PaywallState$Loaded$Components$AvailablePackages p1, Integer p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        componentStyle = p0;
        availablePackages = p1;
        defaultTabIndex = p2;
        heroImageDetected = p3;
        return;
    }

    public StyleFactory$StyleResult(ComponentStyle p0, PaywallState$Loaded$Components$AvailablePackages p1, Integer p2, boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new StyleFactory$StyleResult(p0, p1, p2, 0);
        return;
    }

    public final PaywallState$Loaded$Components$AvailablePackages getAvailablePackages() {
        return availablePackages;
    }

    public final ComponentStyle getComponentStyle() {
        return componentStyle;
    }

    public final Integer getDefaultTabIndex() {
        return defaultTabIndex;
    }

    public final boolean getHeroImageDetected() {
        return heroImageDetected;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createCarouselComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createCarouselComponentStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createCarouselComponentStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialCarouselComponent p0) {
        p0.getClass();
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedCarouselPartial.Companion.invoke(p0, StyleFactory.access$getColorAliases$p(..));
        return PresentedCarouselPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createCarouselComponentStyle$1.invoke(p0);
        return StyleFactory$createCarouselComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createCountdownComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createCountdownComponentStyle$1 extends Lambda {
    final CountdownComponent $component;
    final StyleFactory this$0;

    public StyleFactory$createCountdownComponentStyle$1(StyleFactory p0, CountdownComponent p1) {
        this$0 = p0;
        $component = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        $component.getCountdownStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, CountdownComponent.getCountdownStack(..));
        $component.getEndStack();
        if (if-eqz(CountdownComponent.getEndStack(..))) goto L_1f;
        StyleFactory.access$createStackComponentStyle(this$0, p0, CountdownComponent.getEndStack(..));
      L_1f:
      L_20:
        ResultKt.orSuccessfullyNull(0);
        $component.getFallback();
        if (if-eqz(CountdownComponent.getFallback(..))) goto L_32;
        StyleFactory.access$createStackComponentStyle(this$0, p0, CountdownComponent.getFallback(..));
      L_32:
        ResultKt.orSuccessfullyNull(StyleFactory.access$createStackComponentStyle(..));
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_6a;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_6a:
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Error(..).getStyle();
        CountdownComponent.getStyle(..).getDate();
        new Result$Error(..).getCountFrom();
        new CountdownComponentStyle(CountdownComponent$CountdownStyle.getDate(..), CountdownComponent.getCountFrom(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..));
        new Result$Success(new CountdownComponentStyle(..));
        return new Result$Success(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createCountdownComponentStyle$1.invoke(p0);
        return StyleFactory$createCountdownComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createHeaderComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createHeaderComponentStyle$1 extends Lambda {
    final HeaderComponent $component;
    final StyleFactory this$0;

    public StyleFactory$createHeaderComponentStyle$1(StyleFactory p0, HeaderComponent p1) {
        this$0 = p0;
        $component = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        $component.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, HeaderComponent.getStack(..));
        if (if-eqz(p0)) goto L_26;
        Result$Success.getValue();
        new HeaderComponentStyle(Result$Success.getValue(..));
        new Result$Success(new HeaderComponentStyle(..));
        return new Result$Success(..);
      L_26:
        if (if-eqz(new HeaderComponentStyle(..))) goto L_2b;
        return new Result$Success(..);
      L_2b:
        ra0.d();
        return 0;
    }

    public Object invoke(Object p0) {
        StyleFactory$createHeaderComponentStyle$1.invoke(p0);
        return StyleFactory$createHeaderComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createIconComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createIconComponentStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createIconComponentStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialIconComponent p0) {
        p0.getClass();
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedIconPartial.Companion.invoke(p0, StyleFactory.access$getColorAliases$p(..));
        return PresentedIconPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createIconComponentStyle$1.invoke(p0);
        return StyleFactory$createIconComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createImageComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createImageComponentStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createImageComponentStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialImageComponent p0) {
        p0.getClass();
        p0.getSource();
        if (if-eqz(PartialImageComponent.getSource(..))) goto L_15;
        p0.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.access$withLocalizedOverrides-TDPsjl0(this$0, PartialImageComponent.getSource(..), PartialImageComponent.getOverrideSourceLid-sa7TU9Q(..));
      L_15:
      L_16:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(this$0)) goto L_33;
        ResultKt.orSuccessfullyNull(..).getValue();
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedImagePartial.Companion.invoke(p0, Result$Success.getValue(..), StyleFactory.access$getColorAliases$p(..));
        return PresentedImagePartial$Companion.invoke(..);
      L_33:
        if (if-eqz(PresentedImagePartial$Companion.invoke(..))) goto L_38;
        return Result$Success.getValue(..);
      L_38:
        ra0.d();
        return PresentedImagePartial.Companion;
    }

    public Object invoke(Object p0) {
        StyleFactory$createImageComponentStyle$1.invoke(p0);
        return StyleFactory$createImageComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createPackageComponentStyle$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createPackageComponentStyle$1$1 extends Lambda {
    final PackageComponent $component;
    final OfferEligibility $packageOfferEligibility;
    final Result $presentedOverridesResult;
    final Package $rcPackage;
    final ResolvedOffer $resolvedOffer;
    final StyleFactory this$0;

    public StyleFactory$createPackageComponentStyle$1$1(Result p0, StyleFactory p1, PackageComponent p2, Package p3, ResolvedOffer p4, OfferEligibility p5) {
        $presentedOverridesResult = p0;
        this$0 = p1;
        $component = p2;
        $rcPackage = p3;
        $resolvedOffer = p4;
        $packageOfferEligibility = p5;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(p0);
        Map.keySet();
        CollectionsKt.W(Map.keySet(..));
        if (if-eqz(CollectionsKt.W(..))) goto L_22;
        CollectionsKt.W(..).intValue();
      L_22:
      L_23:
        Integer.valueOf(-1);
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(p0);
        Map.put(Integer.valueOf(..), StyleFactory$createPackageComponentStyle$1$1$1.INSTANCE);
        Integer.valueOf(-1);
        StyleFactory$StyleFactoryScope.access$getCountValues$p(p0);
        Integer.valueOf(0);
        Map.put(Integer.valueOf(..), Integer.valueOf(..));
        $component.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, PackageComponent.getStack(..));
        StyleFactory$StyleFactoryScope.access$getCountValues$p(p0);
        Integer.valueOf(-1);
        c.d(StyleFactory$StyleFactoryScope.access$getCountValues$p(..), Integer.valueOf(..));
        c.d(..).intValue();
        new StyleFactory$StyleFactoryScope$WithCount(StyleFactory.access$createStackComponentStyle(..), Number.intValue(..));
        StyleFactory$StyleFactoryScope.access$getCountPredicates$p(p0);
        Integer.valueOf(-1);
        Map.remove(Integer.valueOf(..));
        StyleFactory$StyleFactoryScope.access$getCountValues$p(p0);
        Integer.valueOf(-1);
        Map.remove(Integer.valueOf(..));
        StyleFactory$StyleFactoryScope$WithCount.component1();
        StyleFactory$StyleFactoryScope$WithCount.component2();
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_c0;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_c0:
        $presentedOverridesResult.getClass();
        $presentedOverridesResult.getValue();
        Object.getClass();
        Result$Success.getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        new Result$Success(..).getValue();
        $component.isSelectedByDefault();
        $component.getName();
        if (if-nez(StyleFactory$StyleFactoryScope$WithCount.component2(..))) goto L_fd;
      L_fd:
      L_fe:
        $component.getVisible();
        if (if-eqz(PackageComponent.getVisible(..))) goto L_108;
        PackageComponent.getVisible(..).booleanValue();
      L_108:
        new PackageComponentStyle($rcPackage, PackageComponent.isSelectedByDefault(..), PackageComponent.getName(..), Result$Success.getValue(..), 0, $resolvedOffer, Boolean.booleanValue(..), Result$Success.getValue(..), new Result$Error(..));
        new Result$Success(new PackageComponentStyle(..));
        return new Result$Success(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createPackageComponentStyle$1$1.invoke(p0);
        return StyleFactory$createPackageComponentStyle$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createPackageComponentStyle$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createPackageComponentStyle$1$1$1 extends Lambda {
    public static final StyleFactory$createPackageComponentStyle$1$1$1 INSTANCE;

    static <clinit>() {
        new StyleFactory$createPackageComponentStyle$1$1$1();
        INSTANCE = new StyleFactory$createPackageComponentStyle$1$1$1(..);
        return;
    }

    public StyleFactory$createPackageComponentStyle$1$1$1() {
        new Lambda(1);
        return;
    }

    public final Boolean invoke(PaywallComponent p0) {
        p0.getClass();
        Boolean.valueOf(this);
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createPackageComponentStyle$1$1$1.invoke(p0);
        return StyleFactory$createPackageComponentStyle$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1 extends Lambda {
    public static final StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1 INSTANCE;

    static <clinit>() {
        new StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1();
        INSTANCE = new StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1(..);
        return;
    }

    public StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1() {
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialPackageComponent p0) {
        p0.getClass();
        PresentedPackagePartial.Companion.invoke(p0);
        return PresentedPackagePartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1.invoke(p0);
        return StyleFactory$createPackageComponentStyle$1$presentedOverridesResult$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createStackComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createStackComponentStyle$1 extends Lambda {
    final StyleFactory$StyleFactoryScope $this_createStackComponentStyle;
    final StyleFactory this$0;

    public StyleFactory$createStackComponentStyle$1(StyleFactory p0, StyleFactory$StyleFactoryScope p1) {
        this$0 = p0;
        $this_createStackComponentStyle = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialStackComponent p0) {
        p0.getClass();
        StyleFactory.access$getColorAliases$p(this$0);
        new StyleFactory$createStackComponentStyle$1$1(this$0, $this_createStackComponentStyle);
        PresentedStackPartial.Companion.invoke(p0, StyleFactory.access$getColorAliases$p(..), new StyleFactory$createStackComponentStyle$1$1(..));
        return PresentedStackPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createStackComponentStyle$1.invoke(p0);
        return StyleFactory$createStackComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createStackComponentStyle$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createStackComponentStyle$1$1 extends Lambda {
    final StyleFactory$StyleFactoryScope $this_createStackComponentStyle;
    final StyleFactory this$0;

    public StyleFactory$createStackComponentStyle$1$1(StyleFactory p0, StyleFactory$StyleFactoryScope p1) {
        this$0 = p0;
        $this_createStackComponentStyle = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StackComponent p0) {
        p0.getClass();
        StyleFactory.access$createStackComponentStyle(this$0, $this_createStackComponentStyle, p0);
        return StyleFactory.access$createStackComponentStyle(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createStackComponentStyle$1$1.invoke(p0);
        return StyleFactory$createStackComponentStyle$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createStackComponentStyle$6
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createStackComponentStyle$6 extends Lambda {
    final StyleFactory$StyleFactoryScope $this_createStackComponentStyle;
    final StyleFactory this$0;

    public StyleFactory$createStackComponentStyle$6(StyleFactory p0, StyleFactory$StyleFactoryScope p1) {
        this$0 = p0;
        $this_createStackComponentStyle = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StackComponent p0) {
        p0.getClass();
        StyleFactory.access$createStackComponentStyle(this$0, $this_createStackComponentStyle, p0);
        return StyleFactory.access$createStackComponentStyle(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createStackComponentStyle$6.invoke(p0);
        return StyleFactory$createStackComponentStyle$6.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createStickyFooterComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createStickyFooterComponentStyle$1 extends Lambda {
    final StickyFooterComponent $component;
    final StyleFactory this$0;

    public StyleFactory$createStickyFooterComponentStyle$1(StyleFactory p0, StickyFooterComponent p1) {
        this$0 = p0;
        $component = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        $component.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, StickyFooterComponent.getStack(..));
        if (if-eqz(p0)) goto L_26;
        Result$Success.getValue();
        new StickyFooterComponentStyle(Result$Success.getValue(..));
        new Result$Success(new StickyFooterComponentStyle(..));
        return new Result$Success(..);
      L_26:
        if (if-eqz(new StickyFooterComponentStyle(..))) goto L_2b;
        return new Result$Success(..);
      L_2b:
        ra0.d();
        return 0;
    }

    public Object invoke(Object p0) {
        StyleFactory$createStickyFooterComponentStyle$1.invoke(p0);
        return StyleFactory$createStickyFooterComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabControlButtonComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabControlButtonComponentStyle$1 extends Lambda {
    final TabControlButtonComponent $component;
    final StyleFactory this$0;

    public StyleFactory$createTabControlButtonComponentStyle$1(StyleFactory p0, TabControlButtonComponent p1) {
        this$0 = p0;
        $component = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        Integer.valueOf(0);
        p0.setDefaultTabIndex(Integer.valueOf(..));
        $component.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, TabControlButtonComponent.getStack(..));
        if (if-eqz(TabControlButtonComponent.getStack(..))) goto L_4d;
        Result$Success.getValue();
        $component.getTabIndex();
        $component.getTabId();
        p0.getEnclosingTabsComponentName();
        $component.getName();
        p0.getEnclosingTabsOrderedTabIds();
        p0.getEnclosingTabContextNamesById();
        p0.getEnclosingTabsDefaultTabIndexForInteraction();
        new TabControlButtonComponentStyle(TabControlButtonComponent.getTabIndex(..), TabControlButtonComponent.getTabId(..), Result$Success.getValue(..), StyleFactory$StyleFactoryScope.getEnclosingTabsComponentName(..), TabControlButtonComponent.getName(..), StyleFactory$StyleFactoryScope.getEnclosingTabsOrderedTabIds(..), StyleFactory$StyleFactoryScope.getEnclosingTabContextNamesById(..), StyleFactory$StyleFactoryScope.getEnclosingTabsDefaultTabIndexForInteraction(..));
        new Result$Success(new TabControlButtonComponentStyle(..));
        return new Result$Success(..);
      L_4d:
        if (if-eqz(new Result$Success(..))) goto L_52;
        return Result$Success.getValue(..);
      L_52:
        ra0.d();
        return 0;
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabControlButtonComponentStyle$1.invoke(p0);
        return StyleFactory$createTabControlButtonComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyle$1 extends Lambda {
    final TabsComponent $component;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyle$1(StyleFactory p0, TabsComponent p1) {
        this$0 = p0;
        $component = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        $component.getControl();
        StyleFactory.access$createTabsComponentStyleTabControl(this$0, p0, TabsComponent.getControl(..));
        if (if-eqz(v4)) goto L_184;
        Result$Success.getValue();
        $component.getDefaultTabId();
        if (if-eqz(TabsComponent.getDefaultTabId(..))) goto L_73;
        StringsKt.N(TabsComponent.getDefaultTabId(..));
        if (if-nez(StringsKt.N(..))) goto L_33;
      L_33:
      L_34:
        if (if-eqz(0)) goto L_73;
        $component.getTabs();
        TabsComponent.getTabs(..).iterator();
      L_3f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5a;
        List.iterator(..).next();
        Iterator.next(..).getId();
        Intrinsics.c(TabsComponent$Tab.getId(..), 0);
        if (if-eqz(Intrinsics.c(..))) goto L_57;
      L_57:
      L_5a:
      L_5b:
        Integer.valueOf(-1);
        Integer.valueOf(..).intValue();
        if (if-ne(Number.intValue(..), -1)) goto L_66;
      L_66:
        if (if-eqz(0)) goto L_73;
        0.intValue();
        Integer.valueOf(Number.intValue(..));
        p0.setDefaultTabIndex(Integer.valueOf(..));
      L_73:
        $component.getOverrides();
        StyleFactory.access$getStripRules$p(this$0);
        new StyleFactory$createTabsComponentStyle$1$1$5(this$0);
        PresentedPartialKt.toPresentedOverrides(TabsComponent.getOverrides(..), StyleFactory.access$getStripRules$p(..), new StyleFactory$createTabsComponentStyle$1$1$5(..));
        if (if-eqz(StyleFactory.access$getStripRules$p(..))) goto L_89;
      L_89:
        if (if-eqz(StyleFactory.access$getStripRules$p(..))) goto L_180;
        Result$Error.getValue();
        NonEmptyListKt.nonEmptyListOf(Result$Error.getValue(..), StyleFactory.access$getStripRules$p(..));
        new Result$Error(NonEmptyListKt.nonEmptyListOf(..));
      L_a1:
        $component.getTabs();
        StyleFactory.access$createTabsComponentStyleTabs(this$0, p0, TabsComponent.getTabs(..), Result$Success.getValue(..));
        $component.getBackground();
        $component.getBackgroundColor();
        StyleFactory.access$createBackgroundStyles(this$0, TabsComponent.getBackground(..), TabsComponent.getBackgroundColor(..));
        $component.getBorder();
        if (if-eqz(TabsComponent.getBorder(..))) goto L_c4;
        StyleFactory.access$getColorAliases$p(this$0);
        BorderStyleKt.toBorderStyles(TabsComponent.getBorder(..), StyleFactory.access$getColorAliases$p(..));
      L_c4:
      L_c5:
        ResultKt.orSuccessfullyNull(0);
        $component.getShadow();
        if (if-eqz(TabsComponent.getShadow(..))) goto L_d7;
        StyleFactory.access$getColorAliases$p(this$0);
        ShadowStyleKt.toShadowStyles(TabsComponent.getShadow(..), StyleFactory.access$getColorAliases$p(..));
      L_d7:
        ResultKt.orSuccessfullyNull(ShadowStyleKt.toShadowStyles(..));
        new Result$Success(Unit.a);
        sx2.d(6);
        if (if-eqz(sx2.d(..))) goto L_102;
        new Result$Error(sx2.d(..));
        return new Result$Error(..);
      L_102:
        new Result$Error(..).getValue();
        Object.getClass();
        Result$Success.getValue();
        Object.getClass();
        Result$Success.getValue();
        ResultKt.orSuccessfullyNull(..).getClass();
        ResultKt.orSuccessfullyNull(..).getValue();
        new Result$Error(..).getClass();
        new Result$Error(..).getValue();
        new Result$Success(..).getValue();
        $component.getVisible();
        if (if-eqz(TabsComponent.getVisible(..))) goto L_151;
        TabsComponent.getVisible(..).booleanValue();
      L_151:
      L_152:
        $component.getSize();
        $component.getPadding();
        PaddingKt.toPaddingValues(TabsComponent.getPadding(..), 1);
        $component.getMargin();
        PaddingKt.toPaddingValues(TabsComponent.getMargin(..), 1);
        $component.getShape();
        if (if-nez(TabsComponent.getShape(..))) goto L_172;
        StyleFactory.Companion.getDEFAULT_SHAPE$revenuecatui_defaultsRelease();
      L_172:
        $component.getStateUpdates();
        new TabsComponentStyle(1, TabsComponent.getSize(..), PaddingKt.toPaddingValues(..), PaddingKt.toPaddingValues(..), Result$Success.getValue(..), StyleFactory$Companion.getDEFAULT_SHAPE$revenuecatui_defaultsRelease(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), Result$Success.getValue(..), TabsComponent.getStateUpdates(..));
        new Result$Success(new TabsComponentStyle(..));
        return new Result$Success(..);
      L_180:
        ra0.d();
        return Result$Success.getValue(..);
      L_184:
        if (if-eqz(new Result$Success(..))) goto L_189;
        return Result$Success.getValue(..);
      L_189:
        ra0.d();
        return Result$Success.getValue(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyle$1.invoke(p0);
        return StyleFactory$createTabsComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyle$1$1$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyle$1$1$5 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyle$1$1$5(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialTabsComponent p0) {
        p0.getClass();
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedTabsPartial.Companion.invoke(p0, StyleFactory.access$getColorAliases$p(..));
        return PresentedTabsPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyle$1$1$5.invoke(p0);
        return StyleFactory$createTabsComponentStyle$1$1$5.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyleTab$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyleTab$1 extends Lambda {
    final TabsComponent$Tab $componentTab;
    final TabControlStyle $control;
    final int $tabIndex;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyleTab$1(int p0, TabControlStyle p1, StyleFactory p2, TabsComponent$Tab p3) {
        $tabIndex = p0;
        $control = p1;
        this$0 = p2;
        $componentTab = p3;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        new StyleFactory$createTabsComponentStyleTab$1$1($control, this$0, $componentTab);
        p0.withTabIndex($tabIndex, new StyleFactory$createTabsComponentStyleTab$1$1(..));
        return StyleFactory$StyleFactoryScope.withTabIndex(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyleTab$1.invoke(p0);
        return StyleFactory$createTabsComponentStyleTab$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyleTab$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyleTab$1$1 extends Lambda {
    final TabsComponent$Tab $componentTab;
    final TabControlStyle $control;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyleTab$1$1(TabControlStyle p0, StyleFactory p1, TabsComponent$Tab p2) {
        $control = p0;
        this$0 = p1;
        $componentTab = p2;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        new StyleFactory$createTabsComponentStyleTab$1$1$1(this$0, $componentTab);
        p0.withTabControl($control, new StyleFactory$createTabsComponentStyleTab$1$1$1(..));
        return StyleFactory$StyleFactoryScope.withTabControl(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyleTab$1$1.invoke(p0);
        return StyleFactory$createTabsComponentStyleTab$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyleTab$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyleTab$1$1$1 extends Lambda {
    final TabsComponent$Tab $componentTab;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyleTab$1$1$1(StyleFactory p0, TabsComponent$Tab p1) {
        this$0 = p0;
        $componentTab = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        $componentTab.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, TabsComponent$Tab.getStack(..));
        if (if-eqz(this$0)) goto L_2c;
        Result$Success.getValue();
        $componentTab.getId();
        new TabsComponentStyle$Tab(TabsComponent$Tab.getId(..), Result$Success.getValue(..));
        new Result$Success(new TabsComponentStyle$Tab(..));
        return new Result$Success(..);
      L_2c:
        if (if-eqz(new Result$Success(..))) goto L_31;
        return Result$Success.getValue(..);
      L_31:
        ra0.d();
        return 0;
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyleTab$1$1$1.invoke(p0);
        return StyleFactory$createTabsComponentStyleTab$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyleTabControl$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyleTabControl$1 extends Lambda {
    final TabsComponent$TabControl $componentControl;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyleTabControl$1(TabsComponent$TabControl p0, StyleFactory p1) {
        $componentControl = p0;
        this$0 = p1;
        new Lambda(1);
        return;
    }

    public final Result invoke(StyleFactory$StyleFactoryScope p0) {
        p0.getClass();
        if (if-eqz(v1)) goto L_36;
        $componentControl.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, p0, TabsComponent$TabControl$Buttons.getStack(..));
        if (if-eqz(p0)) goto L_2d;
        Result$Success.getValue();
        new TabControlStyle$Buttons(Result$Success.getValue(..));
        new Result$Success(new TabControlStyle$Buttons(..));
        return new Result$Success(..);
      L_2d:
        if (if-eqz(new TabControlStyle$Buttons(..))) goto L_32;
        return new Result$Success(..);
      L_32:
        ra0.d();
        return 0;
      L_36:
        if (if-eqz(v1)) goto L_66;
        TabsComponent$TabControl$Toggle.getStack();
        StyleFactory.access$createStackComponentStyle(this$0, new TabControlStyle$Buttons(..), TabsComponent$TabControl$Toggle.getStack(..));
        if (if-eqz(new TabControlStyle$Buttons(..))) goto L_5d;
        Result$Success.getValue();
        new TabControlStyle$Toggle(Result$Success.getValue(..));
        new Result$Success(new TabControlStyle$Toggle(..));
        return new Result$Success(..);
      L_5d:
        if (if-eqz(new TabControlStyle$Toggle(..))) goto L_62;
        return new Result$Success(..);
      L_62:
        ra0.d();
        return 0;
      L_66:
        ra0.d();
        return 0;
    }

    public Object invoke(Object p0) {
        StyleFactory$createTabsComponentStyleTabControl$1.invoke(p0);
        return StyleFactory$createTabsComponentStyleTabControl$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTabsComponentStyleTabs$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTabsComponentStyleTabs$1$1 extends Lambda {
    final TabControlStyle $control;
    final StyleFactory$StyleFactoryScope $this_createTabsComponentStyleTabs;
    final StyleFactory this$0;

    public StyleFactory$createTabsComponentStyleTabs$1$1(StyleFactory p0, StyleFactory$StyleFactoryScope p1, TabControlStyle p2) {
        this$0 = p0;
        $this_createTabsComponentStyleTabs = p1;
        $control = p2;
        new Lambda(2);
        return;
    }

    public final Result invoke(int p0, TabsComponent$Tab p1) {
        p1.getClass();
        StyleFactory.access$createTabsComponentStyleTab(this$0, $this_createTabsComponentStyleTabs, p1, $control, p0);
        return StyleFactory.access$createTabsComponentStyleTab(..);
    }

    public Object invoke(Object p0, Object p1) {
        p0.intValue();
        StyleFactory$createTabsComponentStyleTabs$1$1.invoke(Number.intValue(..), p1);
        return StyleFactory$createTabsComponentStyleTabs$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTextComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTextComponentStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createTextComponentStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialTextComponent p0) {
        p0.getClass();
        StyleFactory.access$getLocalizations$p(this$0);
        StyleFactory.access$getColorAliases$p(this$0);
        StyleFactory.access$getFontAliases$p(this$0);
        LocalizedTextPartial.Companion.invoke(p0, StyleFactory.access$getLocalizations$p(..), StyleFactory.access$getColorAliases$p(..), StyleFactory.access$getFontAliases$p(..));
        return LocalizedTextPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTextComponentStyle$1.invoke(p0);
        return StyleFactory$createTextComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTimelineComponentItemStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTimelineComponentItemStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createTimelineComponentItemStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialTimelineComponentItem p0) {
        p0.getClass();
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedTimelineItemPartial$Companion.invoke(p0, StyleFactory.access$getColorAliases$p(..));
        return PresentedTimelineItemPartial$Companion.invoke(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTimelineComponentItemStyle$1.invoke(p0);
        return StyleFactory$createTimelineComponentItemStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createTimelineComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createTimelineComponentStyle$1 extends Lambda {
    public static final StyleFactory$createTimelineComponentStyle$1 INSTANCE;

    static <clinit>() {
        new StyleFactory$createTimelineComponentStyle$1();
        INSTANCE = new StyleFactory$createTimelineComponentStyle$1(..);
        return;
    }

    public StyleFactory$createTimelineComponentStyle$1() {
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialTimelineComponent p0) {
        p0.getClass();
        new PresentedTimelinePartial(p0);
        new Result$Success(new PresentedTimelinePartial(..));
        return new Result$Success(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createTimelineComponentStyle$1.invoke(p0);
        return StyleFactory$createTimelineComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createVideoComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createVideoComponentStyle$1 extends Lambda {
    final StyleFactory this$0;

    public StyleFactory$createVideoComponentStyle$1(StyleFactory p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialVideoComponent p0) {
        p0.getClass();
        p0.getSource();
        if (if-eqz(PartialVideoComponent.getSource(..))) goto L_15;
        p0.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.access$withLocalizedOverrides-TDPsjl0(this$0, PartialVideoComponent.getSource(..), PartialVideoComponent.getOverrideSourceLid-sa7TU9Q(..));
      L_15:
      L_16:
        ResultKt.orSuccessfullyNull(0);
        if (if-eqz(this$0)) goto L_4f;
        ResultKt.orSuccessfullyNull(..).getValue();
        p0.getFallbackSource();
        if (if-eqz(PartialVideoComponent.getFallbackSource(..))) goto L_46;
        p0.getOverrideSourceLid-sa7TU9Q();
        StyleFactory.access$withLocalizedOverrides-TDPsjl0(this$0, PartialVideoComponent.getFallbackSource(..), PartialVideoComponent.getOverrideSourceLid-sa7TU9Q(..));
        if (if-eqz(StyleFactory.access$withLocalizedOverrides-TDPsjl0(..))) goto L_46;
        if (if-eqz(PartialVideoComponent.getOverrideSourceLid-sa7TU9Q(..))) goto L_46;
        Result$Success.getValue();
      L_46:
        StyleFactory.access$getColorAliases$p(this$0);
        PresentedVideoPartial.Companion.invoke(p0, Result$Success.getValue(..), Result$Success.getValue(..), StyleFactory.access$getColorAliases$p(..));
        return PresentedVideoPartial$Companion.invoke(..);
      L_4f:
        if (if-eqz(PresentedVideoPartial$Companion.invoke(..))) goto L_54;
        return Result$Success.getValue(..);
      L_54:
        ra0.d();
        return Result$Success.getValue(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createVideoComponentStyle$1.invoke(p0);
        return StyleFactory$createVideoComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.StyleFactory$createWebViewComponentStyle$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

final class StyleFactory$createWebViewComponentStyle$1 extends Lambda {
    public static final StyleFactory$createWebViewComponentStyle$1 INSTANCE;

    static <clinit>() {
        new StyleFactory$createWebViewComponentStyle$1();
        INSTANCE = new StyleFactory$createWebViewComponentStyle$1(..);
        return;
    }

    public StyleFactory$createWebViewComponentStyle$1() {
        new Lambda(1);
        return;
    }

    public final Result invoke(PartialWebViewComponent p0) {
        p0.getClass();
        new PresentedWebViewPartial(p0);
        new Result$Success(new PresentedWebViewPartial(..));
        return new Result$Success(..);
    }

    public Object invoke(Object p0) {
        StyleFactory$createWebViewComponentStyle$1.invoke(p0);
        return StyleFactory$createWebViewComponentStyle$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabControlStyle$Buttons
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabControlStyle$Buttons {
    public static final int $stable;
    private final Size size;
    private final StackComponentStyle stack;
    private final boolean visible;

    public TabControlStyle$Buttons(StackComponentStyle p0) {
        p0.getClass();
        new Object();
        stack = p0;
        p0.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p0.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public static TabControlStyle$Buttons copy$default(TabControlStyle$Buttons p0, StackComponentStyle p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stack);
        return TabControlStyle$Buttons.copy(..);
    }

    public final StackComponentStyle component1() {
        return stack;
    }

    public final TabControlStyle$Buttons copy(StackComponentStyle p0) {
        p0.getClass();
        new TabControlStyle$Buttons(p0);
        return new TabControlStyle$Buttons(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStack() {
        return stack;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Buttons(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabControlStyle$Toggle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabControlStyle$Toggle {
    public static final int $stable;
    private final Size size;
    private final StackComponentStyle stack;
    private final boolean visible;

    public TabControlStyle$Toggle(StackComponentStyle p0) {
        p0.getClass();
        new Object();
        stack = p0;
        p0.getVisible();
        visible = StackComponentStyle.getVisible(..);
        p0.getSize();
        size = StackComponentStyle.getSize(..);
        return;
    }

    public static TabControlStyle$Toggle copy$default(TabControlStyle$Toggle p0, StackComponentStyle p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(stack);
        return TabControlStyle$Toggle.copy(..);
    }

    public final StackComponentStyle component1() {
        return stack;
    }

    public final TabControlStyle$Toggle copy(StackComponentStyle p0) {
        p0.getClass();
        new TabControlStyle$Toggle(p0);
        return new TabControlStyle$Toggle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public Size getSize() {
        return size;
    }

    public final StackComponentStyle getStack() {
        return stack;
    }

    public boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        stack.hashCode();
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Toggle(stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TabsComponentStyle$Tab
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TabsComponentStyle$Tab {
    public static final int $stable;
    private final String id;
    private final StackComponentStyle stack;

    public TabsComponentStyle$Tab(String p0, StackComponentStyle p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        stack = p1;
        return;
    }

    public static TabsComponentStyle$Tab copy$default(TabsComponentStyle$Tab p0, String p1, StackComponentStyle p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(id, stack);
        return TabsComponentStyle$Tab.copy(..);
    }

    public final String component1() {
        return id;
    }

    public final StackComponentStyle component2() {
        return stack;
    }

    public final TabsComponentStyle$Tab copy(String p0, StackComponentStyle p1) {
        p0.getClass();
        p1.getClass();
        new TabsComponentStyle$Tab(p0, p1);
        return new TabsComponentStyle$Tab(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stack, stack);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getId() {
        return id;
    }

    public final StackComponentStyle getStack() {
        return stack;
    }

    public int hashCode() {
        id.hashCode();
        stack.hashCode();
        return StackComponentStyle.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Tab(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", stack=");
        new StringBuilder(..).append(stack);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TimelineComponentStyle$ConnectorStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TimelineComponentStyle$ConnectorStyle {
    public static final int $stable;
    private final ColorStyles color;
    private final cd4 margin;
    private final int width;

    public TimelineComponentStyle$ConnectorStyle(int p0, cd4 p1, ColorStyles p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        width = p0;
        margin = p1;
        color = p2;
        return;
    }

    public static TimelineComponentStyle$ConnectorStyle copy$default(TimelineComponentStyle$ConnectorStyle p0, int p1, cd4 p2, ColorStyles p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(width, margin, color);
        return TimelineComponentStyle$ConnectorStyle.copy(..);
    }

    public final int component1() {
        return width;
    }

    public final cd4 component2() {
        return margin;
    }

    public final ColorStyles component3() {
        return color;
    }

    public final TimelineComponentStyle$ConnectorStyle copy(int p0, cd4 p1, ColorStyles p2) {
        p1.getClass();
        p2.getClass();
        new TimelineComponentStyle$ConnectorStyle(p0, p1, p2);
        return new TimelineComponentStyle$ConnectorStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(width, width)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(margin, margin);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(color, color);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final ColorStyles getColor() {
        return color;
    }

    public final cd4 getMargin() {
        return margin;
    }

    public final int getWidth() {
        return width;
    }

    public int hashCode() {
        Integer.hashCode(width);
        margin.hashCode();
        color.hashCode();
        return ColorStyles.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ConnectorStyle(width=");
        new StringBuilder(..).append(width);
        new StringBuilder(..).append(", margin=");
        new StringBuilder(..).append(margin);
        new StringBuilder(..).append(", color=");
        new StringBuilder(..).append(color);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.style.TimelineComponentStyle$ItemStyle
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.style;

public final class TimelineComponentStyle$ItemStyle {
    public static final int $stable;
    private final TimelineComponentStyle$ConnectorStyle connector;
    private final TextComponentStyle description;
    private final IconComponentStyle icon;
    private final OfferEligibility offerEligibility;
    private final List overrides;
    private final Package rcPackage;
    private final ResolvedOffer resolvedOffer;
    private final Integer tabIndex;
    private final TextComponentStyle title;
    private final boolean visible;

    public TimelineComponentStyle$ItemStyle(TextComponentStyle p0, boolean p1, TextComponentStyle p2, IconComponentStyle p3, TimelineComponentStyle$ConnectorStyle p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, List p9) {
        p0.getClass();
        p3.getClass();
        p9.getClass();
        new Object();
        title = p0;
        visible = p1;
        description = p2;
        icon = p3;
        connector = p4;
        rcPackage = p5;
        resolvedOffer = p6;
        tabIndex = p7;
        offerEligibility = p8;
        overrides = p9;
        return;
    }

    public TimelineComponentStyle$ItemStyle(TextComponentStyle p0, boolean p1, TextComponentStyle p2, IconComponentStyle p3, TimelineComponentStyle$ConnectorStyle p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, List p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        new TimelineComponentStyle$ItemStyle(p0, p1, p2, p3, p4, p5, 0, p7, 0, p9);
        return;
    }

    public static TimelineComponentStyle$ItemStyle copy$default(TimelineComponentStyle$ItemStyle p0, TextComponentStyle p1, boolean p2, TextComponentStyle p3, IconComponentStyle p4, TimelineComponentStyle$ConnectorStyle p5, Package p6, ResolvedOffer p7, Integer p8, OfferEligibility p9, List p10, int p11, Object p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_c;
      L_c:
        if (if-eqz(p12)) goto L_12;
      L_12:
        if (if-eqz(p12)) goto L_18;
      L_18:
        if (if-eqz(p12)) goto L_1e;
      L_1e:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p12)) goto L_2a;
      L_2a:
        if (if-eqz(p12)) goto L_30;
      L_30:
        if (if-eqz(p12)) goto L_36;
      L_36:
        if (if-eqz(p11)) goto L_3c;
      L_3c:
        p0.copy(title, visible, description, icon, connector, rcPackage, resolvedOffer, tabIndex, offerEligibility, overrides);
        return TimelineComponentStyle$ItemStyle.copy(..);
    }

    public final TextComponentStyle component1() {
        return title;
    }

    public final List component10() {
        return overrides;
    }

    public final boolean component2() {
        return visible;
    }

    public final TextComponentStyle component3() {
        return description;
    }

    public final IconComponentStyle component4() {
        return icon;
    }

    public final TimelineComponentStyle$ConnectorStyle component5() {
        return connector;
    }

    public final Package component6() {
        return rcPackage;
    }

    public final ResolvedOffer component7() {
        return resolvedOffer;
    }

    public final Integer component8() {
        return tabIndex;
    }

    public final OfferEligibility component9() {
        return offerEligibility;
    }

    public final TimelineComponentStyle$ItemStyle copy(TextComponentStyle p0, boolean p1, TextComponentStyle p2, IconComponentStyle p3, TimelineComponentStyle$ConnectorStyle p4, Package p5, ResolvedOffer p6, Integer p7, OfferEligibility p8, List p9) {
        p0.getClass();
        p3.getClass();
        p9.getClass();
        new TimelineComponentStyle$ItemStyle(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return new TimelineComponentStyle$ItemStyle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(visible, visible)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(icon, icon);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(connector, connector);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(rcPackage, rcPackage);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(resolvedOffer, resolvedOffer);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(tabIndex, tabIndex);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(offerEligibility, offerEligibility);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(overrides, overrides);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        return 1;
    }

    public final TimelineComponentStyle$ConnectorStyle getConnector() {
        return connector;
    }

    public final TextComponentStyle getDescription() {
        return description;
    }

    public final IconComponentStyle getIcon() {
        return icon;
    }

    public OfferEligibility getOfferEligibility() {
        return offerEligibility;
    }

    public final List getOverrides() {
        return overrides;
    }

    public Package getRcPackage() {
        return rcPackage;
    }

    public ResolvedOffer getResolvedOffer() {
        return resolvedOffer;
    }

    public Integer getTabIndex() {
        return tabIndex;
    }

    public final TextComponentStyle getTitle() {
        return title;
    }

    public final boolean getVisible() {
        return visible;
    }

    public int hashCode() {
        title.hashCode();
        xp5.e(Object.hashCode(..), 31, visible);
        if (if-nez(description)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        icon.hashCode();
        if (if-nez(connector)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(rcPackage)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(resolvedOffer)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(tabIndex)) goto L_4e;
      L_4e:
        0.hashCode();
      L_52:
        if (if-nez(offerEligibility)) goto L_59;
      L_59:
        offerEligibility.hashCode();
      L_5d:
        overrides.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ItemStyle(title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", visible=");
        new StringBuilder(..).append(visible);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", icon=");
        new StringBuilder(..).append(icon);
        new StringBuilder(..).append(", connector=");
        new StringBuilder(..).append(connector);
        new StringBuilder(..).append(", rcPackage=");
        new StringBuilder(..).append(rcPackage);
        new StringBuilder(..).append(", resolvedOffer=");
        new StringBuilder(..).append(resolvedOffer);
        new StringBuilder(..).append(", tabIndex=");
        new StringBuilder(..).append(tabIndex);
        new StringBuilder(..).append(", offerEligibility=");
        new StringBuilder(..).append(offerEligibility);
        new StringBuilder(..).append(", overrides=");
        db0.q(new StringBuilder(..), overrides, 41);
        return db0.q(..);
    }

}

