// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.stack (145 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.BadgeAlignmentProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class BadgeAlignmentProvider {
    private final Sequence values;

    public BadgeAlignmentProvider() {
        new Object();
        b.j(Object.<init>(..));
        CollectionsKt.F(b.j(..));
        values = CollectionsKt.F(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.DistributionProvider
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class DistributionProvider {
    private final Sequence values;

    public DistributionProvider() {
        new Object();
        FlexDistribution.values();
        yp.r(FlexDistribution.values(..));
        a.m(yp.r(..), DistributionProvider$values$1.INSTANCE);
        values = a.m(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class HorizontalStackKt {
    public static final void HorizontalStack-TN_CM5M(Size p0, Dimension$Horizontal p1, float p2, av3 p3, Function1 p4, yo0 p5, int p6, int p7) {
        Integer.valueOf(6);
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p5.g0(1637061974);
        if (if-eqz(1637061974)) goto L_29;
      L_29:
        if (if-nez(1637061974)) goto L_3a;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_37;
      L_37:
      L_38:
      L_3a:
      L_3b:
        if (if-eqz(v5)) goto L_42;
      L_42:
        if (if-nez(v5)) goto L_52;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4f;
      L_4f:
      L_51:
      L_52:
        if (if-eqz(16)) goto L_5b;
      L_5b:
        if (if-nez(16)) goto L_6a;
        p5.c(p2);
        if (if-eqz(gp0.c(..))) goto L_67;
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
        if (if-eqz(1024)) goto L_8c;
      L_8c:
        if (if-nez(1024)) goto L_9c;
        p5.h(p4);
        if (if-eqz(gp0.h(..))) goto L_99;
      L_99:
      L_9b:
      L_9c:
        if (if-ne(8192, 9362)) goto L_af;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_a9;
      L_a9:
        p5.Y();
      L_af:
        if (if-eqz(128)) goto L_b5;
      L_b5:
      L_b6:
        p1.getAlignment();
        AlignmentKt.toAlignment(Dimension$Horizontal.getAlignment(..));
        p1.getDistribution();
        DistributionKt.toHorizontalArrangement-3ABfNKs(Dimension$Horizontal.getDistribution(..), p2);
        m95.a(DistributionKt.toHorizontalArrangement-3ABfNKs(..), AlignmentKt.toAlignment(..), p5, 0);
        np3.F(p5);
        p5.l();
        b.d(p5, p3);
        Object.getClass();
        p5.i0();
        if (if-eqz(S)) goto L_e9;
        p5.k(d.b);
      L_e9:
        p5.r0();
      L_ec:
        ha4.z(p5, m95.a(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_10a;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_10d;
      L_10a:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_10d:
        ha4.z(p5, b.d(..), d.d);
        new HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1(p95.a);
        i13.E(-865996447, new HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1(..), p5);
        h.k(p4, p5);
        p1.getDistribution();
        HorizontalStackKt.HorizontalStack_TN_CM5M$lambda$2$lambda$0(h.k(..));
        p5.e0(-440704020);
        p5.f(Dimension$Horizontal.getDistribution(..));
        if (if-ne(p3, 256)) goto L_13d;
      L_13d:
      L_13e:
        p5.f(HorizontalStackKt.HorizontalStack_TN_CM5M$lambda$2$lambda$0(..));
        p5.Q();
        if (if-nez(0)) goto L_152;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_14f;
      L_14f:
      L_152:
        p1.getDistribution();
        p0.getWidth();
        new HorizontalStackScopeImpl(Dimension$Horizontal.getDistribution(..), p2, i13.E(..), Size.getWidth(..), 0);
        HorizontalStackKt.HorizontalStack_TN_CM5M$lambda$2$lambda$0(h.k(..));
        Function1.invoke(new HorizontalStackScopeImpl(..));
        p5.o0(new HorizontalStackScopeImpl(..));
      L_16d:
        p5.q(0);
        new HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1(new HorizontalStackScopeImpl(..), p1, i13.E(..));
        i13.E(-1884036483, new HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1(..), p5);
        i13.E(..).invoke(p5, Integer.valueOf(..));
        new HorizontalStackScopeImpl(..).getRowContent();
        u52.invoke(p95.a, p5, Integer.valueOf(..));
        i13.E(..).invoke(p5, Integer.valueOf(..));
        p5.q(1);
      L_190:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1a5;
        new HorizontalStackKt$HorizontalStack$2(p0, p1, p2, p3, p4, p6, p7);
        d = new HorizontalStackKt$HorizontalStack$2(..);
      L_1a5:
        return;
    }

    private static final Function1 HorizontalStack_TN_CM5M$lambda$2$lambda$0(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackScope
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public abstract class HorizontalStackScope {
    public abstract void items(List p0, w52 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackScopeImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class HorizontalStackScopeImpl {
    private final FlexDistribution distribution;
    private final u52 fillSpaceSpacer;
    private boolean hasAnyItemsWithFillWidth;
    private u52 rowContent;
    private final float spacing;
    private final SizeConstraint width;

    private HorizontalStackScopeImpl(FlexDistribution p0, float p1, u52 p2, SizeConstraint p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        distribution = p0;
        spacing = p1;
        fillSpaceSpacer = p2;
        width = p3;
        ComposableSingletons$HorizontalStackKt.getLambda-1$revenuecatui_defaultsRelease();
        rowContent = ComposableSingletons$HorizontalStackKt.getLambda-1$revenuecatui_defaultsRelease(..);
        return;
    }

    public HorizontalStackScopeImpl(FlexDistribution p0, float p1, u52 p2, SizeConstraint p3, DefaultConstructorMarker p4) {
        new HorizontalStackScopeImpl(p0, p1, p2, p3);
        return;
    }

    public static final FlexDistribution access$getDistribution$p(HorizontalStackScopeImpl p0) {
        return distribution;
    }

    public static final u52 access$getFillSpaceSpacer$p(HorizontalStackScopeImpl p0) {
        return fillSpaceSpacer;
    }

    public static final float access$getSpacing$p(HorizontalStackScopeImpl p0) {
        return spacing;
    }

    public final u52 getRowContent() {
        return rowContent;
    }

    public final boolean getShouldApplyFillSpacers() {
        if (if-nez(width)) goto L_c;
        if (if-nez(hasAnyItemsWithFillWidth)) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    public void items(List p0, w52 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p0)) goto L_11;
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_11;
      L_11:
        p0.iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getSize();
        ComponentStyle.getSize(..).getWidth();
        Intrinsics.c(Size.getWidth(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_15;
      L_32:
        hasAnyItemsWithFillWidth = 1;
        new HorizontalStackScopeImpl$items$2(p0, p1, this);
        new a(1, 1239185597, new HorizontalStackScopeImpl$items$2(..));
        rowContent = new a(..);
        return;
    }

    public final void setRowContent(u52 p0) {
        p0.getClass();
        rowContent = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class StackComponentState {
    public static final int $stable;
    private final boolean applyBottomWindowInsets;
    private final boolean applyHorizontalWindowInsets;
    private final boolean applyTopWindowInsets;
    private final zt5 background$delegate;
    private final zt5 badge$delegate;
    private final zt5 border$delegate;
    private final List children;
    private final Function0 customVariablesProvider;
    private final zt5 dimension$delegate;
    private final boolean ignoreHeaderHeight;
    private final uy3 layoutDirection$delegate;
    private final zt5 margin$delegate;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 padding$delegate;
    private final zt5 presentedPartial$delegate;
    private final zt5 scrollOrientation$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final zt5 shadow$delegate;
    private final zt5 shape$delegate;
    private final zt5 size$delegate;
    private final zt5 spacing$delegate;
    private final Function0 stateStoreProvider;
    private final StackComponentStyle style;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public StackComponentState(xu6 p0, LayoutDirection p1, StackComponentStyle p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7) {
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
        new StackComponentState$presentedPartial$2(new Object(..));
        h.e(new StackComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new StackComponentState$visible$2(new Object(..));
        h.e(new StackComponentState$visible$2(..));
        visible$delegate = h.e(..);
        p2.getChildren();
        children = StackComponentStyle.getChildren(..);
        p2.getApplyTopWindowInsets();
        applyTopWindowInsets = StackComponentStyle.getApplyTopWindowInsets(..);
        p2.getIgnoreHeaderHeight();
        ignoreHeaderHeight = StackComponentStyle.getIgnoreHeaderHeight(..);
        p2.getApplyBottomWindowInsets();
        applyBottomWindowInsets = StackComponentStyle.getApplyBottomWindowInsets(..);
        p2.getApplyHorizontalWindowInsets();
        applyHorizontalWindowInsets = StackComponentStyle.getApplyHorizontalWindowInsets(..);
        new StackComponentState$dimension$2(new Object(..));
        h.e(new StackComponentState$dimension$2(..));
        dimension$delegate = h.e(..);
        new StackComponentState$spacing$2(new Object(..));
        h.e(new StackComponentState$spacing$2(..));
        spacing$delegate = h.e(..);
        new StackComponentState$background$2(new Object(..));
        h.e(new StackComponentState$background$2(..));
        background$delegate = h.e(..);
        new StackComponentState$padding$2(new Object(..));
        h.e(new StackComponentState$padding$2(..));
        padding$delegate = h.e(..);
        new StackComponentState$margin$2(new Object(..));
        h.e(new StackComponentState$margin$2(..));
        margin$delegate = h.e(..);
        new StackComponentState$size$2(new Object(..));
        h.e(new StackComponentState$size$2(..));
        size$delegate = h.e(..);
        new StackComponentState$shape$2(new Object(..));
        h.e(new StackComponentState$shape$2(..));
        shape$delegate = h.e(..);
        new StackComponentState$border$2(new Object(..));
        h.e(new StackComponentState$border$2(..));
        border$delegate = h.e(..);
        new StackComponentState$shadow$2(new Object(..));
        h.e(new StackComponentState$shadow$2(..));
        shadow$delegate = h.e(..);
        new StackComponentState$badge$2(new Object(..));
        h.e(new StackComponentState$badge$2(..));
        badge$delegate = h.e(..);
        new StackComponentState$scrollOrientation$2(new Object(..));
        h.e(new StackComponentState$scrollOrientation$2(..));
        scrollOrientation$delegate = h.e(..);
        return;
    }

    public StackComponentState(xu6 p0, LayoutDirection p1, StackComponentStyle p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, Function0 p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(p8)) goto L_1d;
      L_13:
      L_1d:
      L_20:
        new StackComponentState(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final Size access$adjustForMargin(StackComponentState p0, Size p1, cd4 p2, LayoutDirection p3) {
        p0.adjustForMargin(p1, p2, p3);
        return StackComponentState.adjustForMargin(..);
    }

    public static final Function0 access$getCustomVariablesProvider$p(StackComponentState p0) {
        return customVariablesProvider;
    }

    public static final LayoutDirection access$getLayoutDirection(StackComponentState p0) {
        p0.getLayoutDirection();
        return StackComponentState.getLayoutDirection(..);
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(StackComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedStackPartial access$getPresentedPartial(StackComponentState p0) {
        p0.getPresentedPartial();
        return StackComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(StackComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getStateStoreProvider$p(StackComponentState p0) {
        return stateStoreProvider;
    }

    public static final StackComponentStyle access$getStyle$p(StackComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(StackComponentState p0) {
        p0.getWindowSize();
        return StackComponentState.getWindowSize(..);
    }

    private final Size adjustForMargin(Size p0, cd4 p1, LayoutDirection p2) {
        p0.getWidth();
        if (if-eqz(v0)) goto L_2d;
        Size.getWidth(..).getValue-pVg5ArA();
        qa7.l(p1, p2);
        ba4.g(qa7.l(..), v4);
        qa7.k(p1, p2);
        ba4.g(v4, v5);
        new SizeConstraint$Fixed(ba4.g(..), 0);
      L_2d:
        if (if-eqz(p2)) goto L_33;
      L_33:
      L_35:
        if (if-eqz(1)) goto L_75;
      L_37:
        p0.getHeight();
        if (if-eqz(1)) goto L_62;
        Size.getHeight(..).getValue-pVg5ArA();
        p1.d();
        ba4.g(cd4.d(..), 1);
        p1.a();
        ba4.g(cd4.a(..), p1);
        new SizeConstraint$Fixed(ba4.g(..), 0);
      L_62:
        if (if-eqz(p1)) goto L_67;
      L_67:
      L_69:
        if (if-eqz(1)) goto L_71;
      L_6b:
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        return new Size(..);
      L_71:
        ra0.d();
        return 0;
      L_75:
        ra0.d();
        return 0;
    }

    private final LayoutDirection getLayoutDirection() {
        layoutDirection$delegate.getValue();
        return zt5.getValue(..);
    }

    private final PresentedStackPartial getPresentedPartial() {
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

    public static void update$default(StackComponentState p0, xu6 p1, LayoutDirection p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        p0.update(0, 0);
        return;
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
        background$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BadgeStyle getBadge() {
        badge$delegate.getValue();
        return zt5.getValue(..);
    }

    public final BorderStyles getBorder() {
        border$delegate.getValue();
        return zt5.getValue(..);
    }

    public final List getChildren() {
        return children;
    }

    public final Dimension getDimension() {
        dimension$delegate.getValue();
        return zt5.getValue(..);
    }

    public final boolean getIgnoreHeaderHeight() {
        return ignoreHeaderHeight;
    }

    public final cd4 getMargin() {
        margin$delegate.getValue();
        return zt5.getValue(..);
    }

    public final cd4 getPadding() {
        padding$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Orientation getScrollOrientation() {
        scrollOrientation$delegate.getValue();
        return zt5.getValue(..);
    }

    public final ShadowStyles getShadow() {
        shadow$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Shape getShape() {
        shape$delegate.getValue();
        return zt5.getValue(..);
    }

    public final Size getSize() {
        size$delegate.getValue();
        return zt5.getValue(..);
    }

    public final float getSpacing-D9Ej5fM() {
        spacing$delegate.getValue();
        return d;
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0, LayoutDirection p1) {
        if (if-eqz(p0)) goto L_5;
        StackComponentState.setWindowSize(p0);
      L_5:
        if (if-eqz(p1)) goto L_a;
        StackComponentState.setLayoutDirection(p1);
      L_a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class StackComponentStateKt {
    public static final StackComponentState rememberUpdatedStackComponentState(StackComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-1712011381);
        p2.e0(998075719);
        if (if-le(998075719, 32)) goto L_25;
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
        new StackComponentStateKt$rememberUpdatedStackComponentState$1$1(p1);
        p2.o0(new StackComponentStateKt$rememberUpdatedStackComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(998077924);
        if (if-le(998075719, 32)) goto L_51;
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
        new StackComponentStateKt$rememberUpdatedStackComponentState$2$1(p1);
        p2.o0(new StackComponentStateKt$rememberUpdatedStackComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(998080300);
        if (if-le(998075719, 32)) goto L_7c;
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
        new StackComponentStateKt$rememberUpdatedStackComponentState$3$1(p1);
        p2.o0(new StackComponentStateKt$rememberUpdatedStackComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(998082633);
        if (if-le(998075719, 32)) goto L_a6;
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
        new StackComponentStateKt$rememberUpdatedStackComponentState$4$1(p1);
        p2.o0(new StackComponentStateKt$rememberUpdatedStackComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(998084702);
        if (if-le(998075719, 32)) goto L_d0;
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
        new StackComponentStateKt$rememberUpdatedStackComponentState$5$1(p1);
        p2.o0(new StackComponentStateKt$rememberUpdatedStackComponentState$5$1(..));
      L_e6:
        p2.q(0);
        StackComponentStateKt.rememberUpdatedStackComponentState(p0, new StackComponentStateKt$rememberUpdatedStackComponentState$1$1(..), new StackComponentStateKt$rememberUpdatedStackComponentState$2$1(..), new StackComponentStateKt$rememberUpdatedStackComponentState$3$1(..), new StackComponentStateKt$rememberUpdatedStackComponentState$4$1(..), new StackComponentStateKt$rememberUpdatedStackComponentState$5$1(..), p2, p1);
        p2.q(0);
        return StackComponentStateKt.rememberUpdatedStackComponentState(..);
    }

    private static final StackComponentState rememberUpdatedStackComponentState(StackComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, yo0 p6, int p7) {
        p6.e0(804341381);
        nf4.j(0, p6);
        a.a();
        p6.j(m.n);
        p6.e0(998106571);
        if (if-le(998106571, 4)) goto L_31;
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
        new StackComponentState(wu6.a(..), gp0.j(..), p0, p1, p2, p3, p4, p5);
        p6.o0(new StackComponentState(..));
      L_52:
        p6.q(0);
        new StackComponentState(..).update(wu6.a(..), gp0.j(..));
        p6.q(0);
        return new StackComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class StackComponentViewKt {
    private static final void MainStackComponent(StackComponentState p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3, float p4, av3 p5, Function0 p6, boolean p7, ay3 p8, BadgeStyle p9, boolean p10, u52 p11, yo0 p12, int p13, int p14, int p15) {
        p12.g0(-1697950038);
        if (if-eqz(-1697950038)) goto L_1b;
      L_1b:
        if (if-nez(-1697950038)) goto L_2a;
        p12.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v6)) goto L_34;
      L_31:
      L_34:
        if (if-nez(p1)) goto L_31;
        p12.f(p1);
        if (if-eqz(gp0.f(..))) goto L_43;
      L_43:
      L_45:
      L_46:
        if (if-eqz(16)) goto L_4f;
      L_4c:
      L_4f:
        if (if-nez(p2)) goto L_4c;
        p12.h(p2);
        if (if-eqz(gp0.h(..))) goto L_5e;
      L_5e:
      L_60:
      L_61:
        if (if-eqz(128)) goto L_68;
      L_68:
        if (if-nez(128)) goto L_81;
        if (if-nez(128)) goto L_75;
        p12.f(p3);
      L_75:
        p12.h(p3);
      L_79:
        if (if-eqz(gp0.h(..))) goto L_7e;
      L_7e:
      L_80:
      L_81:
        if (if-eqz(1024)) goto L_8a;
      L_87:
      L_8a:
        if (if-nez(p4)) goto L_87;
        p12.c(p4);
        if (if-eqz(gp0.c(..))) goto L_99;
      L_99:
      L_9b:
      L_9c:
        if (if-eqz(8192)) goto L_a6;
      L_a3:
      L_a6:
        if (if-nez(p5)) goto L_a3;
        p12.f(p5);
        if (if-eqz(gp0.f(..))) goto L_b4;
      L_b4:
      L_b6:
      L_b8:
        if (if-eqz(0x10000)) goto L_c3;
      L_c3:
        if (if-nez(0x180000)) goto L_d6;
        p12.h(p6);
        if (if-eqz(gp0.h(..))) goto L_d2;
      L_d2:
      L_d4:
      L_d6:
        if (if-eqz(v7)) goto L_e1;
      L_e1:
        if (if-nez(0xc00000)) goto L_f4;
        p12.g(p7);
        if (if-eqz(gp0.g(..))) goto L_f0;
      L_f0:
      L_f2:
      L_f4:
        if (if-eqz(v5)) goto L_ff;
      L_ff:
        if (if-nez(0x6000000)) goto L_112;
        p12.f(p8);
        if (if-eqz(gp0.f(..))) goto L_10e;
      L_10e:
      L_110:
      L_112:
        if (if-eqz(p8)) goto L_11f;
      L_11a:
      L_11f:
        if (if-nez(p8)) goto L_11a;
        p12.f(p9);
        if (if-eqz(gp0.f(..))) goto L_130;
      L_130:
      L_132:
      L_134:
        if (if-eqz(p9)) goto L_141;
      L_141:
        if (if-nez(p9)) goto L_157;
        p12.g(p10);
        if (if-eqz(gp0.g(..))) goto L_152;
      L_152:
      L_154:
      L_157:
      L_15d:
        if (if-eqz(p10)) goto L_168;
      L_163:
      L_168:
        if (if-nez(p10)) goto L_163;
        p12.h(p11);
        if (if-eqz(gp0.h(..))) goto L_179;
      L_179:
      L_17b:
      L_17d:
        if (if-ne(p11, 306783378)) goto L_1a6;
        if (if-ne(p11, 18)) goto L_1a6;
        p12.F();
        if (if-nez(gp0.F(..))) goto L_196;
      L_196:
        p12.Y();
      L_1a3:
      L_1a6:
        if (if-eqz(p11)) goto L_1ab;
      L_1ab:
        if (if-eqz(0x10000)) goto L_1ae;
      L_1ae:
        if (if-eqz(p6)) goto L_1b1;
      L_1b1:
        if (if-eqz(v5)) goto L_1b6;
      L_1b6:
      L_1b8:
        if (if-eqz(p9)) goto L_1bd;
      L_1bd:
      L_1bf:
        if (if-eqz(p10)) goto L_1c4;
      L_1c4:
      L_1c6:
        if (if-eqz(p11)) goto L_1ca;
      L_1ca:
      L_1cc:
        vg6.f(p8);
        new StackComponentViewKt$MainStackComponent$stack$1(p0, l, p10, p5, p9, p3);
        i13.E(-1884046896, new StackComponentViewKt$MainStackComponent$stack$1(..), p8);
        p0.getBackground();
        p8.e0(1234109811);
        if (if-nez(StackComponentState.getBackground(..))) goto L_203;
      L_203:
        BackgroundStyleKt.rememberBackgroundStyle(0, p8, 0);
      L_207:
        p8.q(0);
        p0.getShape();
        p8.e0(1234112175);
        p8.f(StackComponentState.getShape(..));
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_222;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_22e;
      L_222:
        new StackComponentViewKt$MainStackComponent$composeShape$2$1(p0);
        h.e(new StackComponentViewKt$MainStackComponent$composeShape$2$1(..));
        p8.o0(h.e(..));
      L_22e:
        p8.q(0);
        p0.getBorder();
        p8.e0(1234115915);
        if (if-nez(StackComponentState.getBorder(..))) goto L_245;
      L_245:
        BorderStyleKt.rememberBorderStyle(0, p8, 0);
      L_24a:
        p8.q(0);
        p8.e0(1234118015);
        if (if-eqz(p10)) goto L_264;
        p0.getShadow();
        if (if-nez(StackComponentState.getShadow(..))) goto L_25e;
      L_25e:
        ShadowStyleKt.rememberShadowStyle(0, p8, 0);
      L_264:
      L_266:
        p8.q(0);
        p8.e0(1234123102);
        p8.f(BackgroundStyleKt.rememberBackgroundStyle(..));
        p8.f(0);
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_287;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_284;
      L_284:
      L_287:
        p0.getMargin();
        qa7.P(xu3.d, StackComponentState.getMargin(..));
        new StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1(h.e(..));
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), 0, new StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1(..));
        new StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2(h.e(..));
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), BackgroundStyleKt.rememberBackgroundStyle(..), new StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2(..));
        p8.o0(ModifierExtensionsKt.applyIfNotNull(..));
      L_2a6:
        p8.q(0);
        p8.e0(1234131942);
        if (if-ne(1234131942, 4)) goto L_2b9;
      L_2b9:
      L_2ba:
        p8.f(BorderStyleKt.rememberBorderStyle(..));
        p8.Q();
        if (if-nez(0)) goto L_2ca;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2d6;
      L_2ca:
        new StackComponentViewKt$MainStackComponent$borderModifier$1$1(h.e(..));
        ModifierExtensionsKt.applyIfNotNull(xu3.d, BorderStyleKt.rememberBorderStyle(..), new StackComponentViewKt$MainStackComponent$borderModifier$1$1(..));
        p8.o0(ModifierExtensionsKt.applyIfNotNull(..));
      L_2d6:
        p8.q(0);
        p8.e0(1234139078);
        if (if-ne(1234131942, 4)) goto L_2e9;
      L_2e9:
      L_2ea:
        p8.f(BorderStyleKt.rememberBorderStyle(..));
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_2f7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_302;
      L_2f7:
        p0.getPadding();
        qa7.P(xu3.d, StackComponentState.getPadding(..));
        p8.o0(qa7.P(..));
      L_302:
        p8.q(0);
        p8.e0(1234143423);
        if (if-nez(p8)) goto L_32a;
        p8.e0(1234144074);
        p8.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_323;
        t40.d();
        p8.o0(t40.d(..));
      L_323:
        p8.q(0);
      L_32a:
      L_32d:
        p8.q(0);
        p8.e0(1234146360);
        if (if-eqz(0)) goto L_360;
        p8.j(mm2.a);
        e.b(xu3.d, p8, gp0.j(..), 1, 0, 0, 24);
      L_35c:
      L_360:
      L_366:
        p8.q(0);
        if (if-nez(p9)) goto L_568;
        if (if-nez(p11)) goto L_568;
        p8.e0(-395731805);
        if (if-eqz(-395731805)) goto L_3ec;
        p8.e0(-395763642);
        StackComponentViewKt.MainStackComponent$lambda$11(h.e(..));
        p0.getSize();
        SizeKt.size$default(xu3.d, StackComponentState.getSize(..), 0, 0, 6, 0);
        SizeKt.size$default(..).then(ModifierExtensionsKt.applyIfNotNull(..));
        StackComponentViewKt.MainStackComponent$lambda$11(h.e(..));
        nx3.w(av3.then(..), StackComponentViewKt.MainStackComponent$lambda$11(..));
        nx3.w(..).then(e.b(..));
        av3.then(..).then(ModifierExtensionsKt.applyIfNotNull(..));
        new StackComponentViewKt$MainStackComponent$1(i13.E(..), xu3.d, qa7.P(..), p0, l);
        i13.E(-609159577, new StackComponentViewKt$MainStackComponent$1, p8);
        WithOptionalBackgroundOverlayKt.WithOptionalBackgroundOverlay(p1, BackgroundStyleKt.rememberBackgroundStyle(..), av3.then(..), StackComponentViewKt.MainStackComponent$lambda$11(..), i13.E(..), p8, -609159577, 0);
        p8.q(0);
      L_3ec:
        if (if-eqz(xu3.d)) goto L_4f1;
        p8.e0(-394626624);
        e.b(xu3.d, 1, 0, 1, 0, xu3.d, 24);
        x40.d(StackComponentViewKt.MainStackComponent$lambda$11(..), 0);
        np3.F(p8);
        p8.l();
        b.d(p8, e.b(..));
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_43b;
        p8.k(d.b);
      L_43b:
        p8.r0();
      L_43e:
        ha4.z(p8, x40.d(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_45c;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_45f;
      L_45c:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_45f:
        ha4.z(p8, b.d(..), d.d);
        0.then(ModifierExtensionsKt.applyIfNotNull(..));
        av3.then(..).then(-609159577);
        p0.getApplyBottomWindowInsets();
        p8.e0(-957555681);
        p8.f(0);
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_482;
        if (if-ne(gp0.Q(..), 0)) goto L_48a;
      L_482:
        new StackComponentViewKt$MainStackComponent$2$1$1(0);
        p8.o0(new StackComponentViewKt$MainStackComponent$2$1$1(..));
      L_48a:
        p8.q(0);
        ModifierExtensionsKt.conditional(av3.then(..), StackComponentState.getApplyBottomWindowInsets(..), new StackComponentViewKt$MainStackComponent$2$1$1(..));
        p0.getApplyHorizontalWindowInsets();
        p8.e0(-957549181);
        p8.f(0);
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_4aa;
        if (if-ne(gp0.Q(..), 0)) goto L_4b2;
      L_4aa:
        new StackComponentViewKt$MainStackComponent$2$2$1(0);
        p8.o0(new StackComponentViewKt$MainStackComponent$2$2$1(..));
      L_4b2:
        p8.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), StackComponentState.getApplyHorizontalWindowInsets(..), new StackComponentViewKt$MainStackComponent$2$2$1(..));
        Integer.valueOf(390);
        i13.E(..).invoke(i13.E(..), ModifierExtensionsKt.conditional(..), p8, Integer.valueOf(..));
        -609159577.b();
        p0.getMargin();
        qa7.P(b50.b(..), StackComponentState.getMargin(..));
        StackComponentViewKt.MainStackComponent$lambda$11(h.e(..));
        nx3.w(qa7.P(..), StackComponentViewKt.MainStackComponent$lambda$11(..));
        p8.j(mm2.a);
        mm2.a(nx3.w(..), 1, gp0.j(..));
        x40.a(mm2.a(..), p8, 0);
        p8.q(1);
        p8.q(0);
      L_4f1:
        p8.e0(-392543393);
        gp0.f(..).then(new StackComponentViewKt$MainStackComponent$2$2$1(..));
        av3.then(..).then(-609159577);
        p0.getApplyBottomWindowInsets();
        p8.e0(1234270488);
        p8.f(gp0.j(..));
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_517;
        if (if-ne(gp0.Q(..), 0)) goto L_51f;
      L_517:
        new StackComponentViewKt$MainStackComponent$3$1(gp0.j(..));
        p8.o0(new StackComponentViewKt$MainStackComponent$3$1(..));
      L_51f:
        p8.q(0);
        ModifierExtensionsKt.conditional(av3.then(..), StackComponentState.getApplyBottomWindowInsets(..), new StackComponentViewKt$MainStackComponent$3$1(..));
        p0.getApplyHorizontalWindowInsets();
        p8.e0(1234276604);
        p8.f(gp0.j(..));
        p8.Q();
        if (if-nez(gp0.f(..))) goto L_53f;
        if (if-ne(gp0.Q(..), 0)) goto L_547;
      L_53f:
        new StackComponentViewKt$MainStackComponent$4$1(gp0.j(..));
        p8.o0(new StackComponentViewKt$MainStackComponent$4$1(..));
      L_547:
        p8.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), StackComponentState.getApplyHorizontalWindowInsets(..), new StackComponentViewKt$MainStackComponent$4$1(..));
        Integer.valueOf(gp0.j(..));
        i13.E(..).invoke(xu3.d, ModifierExtensionsKt.conditional(..), p8, Integer.valueOf(..));
        p8.q(0);
      L_561:
        p8.q(0);
      L_568:
        if (if-eqz(p9)) goto L_644;
        p8.e0(-391931112);
        xu3.d.then(new StackComponentViewKt$MainStackComponent$4$1(..));
        StackComponentViewKt.MainStackComponent$lambda$11(p11);
        nx3.w(av3.then(..), StackComponentViewKt.MainStackComponent$lambda$11(..));
        nx3.w(..).then(Integer.valueOf(..));
        av3.then(..).then(new StackComponentViewKt$MainStackComponent$2$2$1(..));
        x40.d(ModifierExtensionsKt.conditional(..), 0);
        np3.F(p8);
        p8.l();
        b.d(p8, av3.then(..));
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_5b2;
        p8.k(d.b);
      L_5b2:
        p8.r0();
      L_5b5:
        ha4.z(p8, x40.d(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_5d3;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_5d6;
      L_5d3:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_5d6:
        ha4.z(p8, b.d(..), d.d);
        new StackComponentViewKt$MainStackComponent$5$1(i13.E(..), xu3.d, 24);
        i13.E(-1179201261, new StackComponentViewKt$MainStackComponent$5$1(..), p8);
        WithOptionalBackgroundOverlayKt.WithOptionalBackgroundOverlay(p1, -609159577, 0, 0, i13.E(..), p8, -1179201261, 12);
        p9.getStackStyle();
        new StackComponentViewKt$MainStackComponent$5$2(0);
        p9.getAlignment();
        AlignmentKt.toAlignment(BadgeStyle.getAlignment(..));
        gp0.f(..).a(StackComponentState.getApplyHorizontalWindowInsets(..), AlignmentKt.toAlignment(..));
        StackComponentViewKt.StackComponentView(BadgeStyle.getStackStyle(..), p1, new StackComponentViewKt$MainStackComponent$5$2(..), b50.a(..), 0, 0, 0, 0, p3, p8, 24, 240);
        p8.q(1);
        p8.q(0);
      L_644:
        if (if-eqz(p11)) goto L_6e8;
        p8.e0(-391209277);
        xu3.d.then(0);
        StackComponentViewKt.MainStackComponent$lambda$11(p1);
        nx3.w(av3.then(..), StackComponentViewKt.MainStackComponent$lambda$11(..));
        nx3.w(..).then(p1);
        x40.d(1, 0);
        np3.F(p8);
        p8.l();
        b.d(p8, av3.then(..));
        Object.getClass();
        p8.i0();
        if (if-eqz(S)) goto L_683;
        p8.k(d.b);
      L_683:
        p8.r0();
      L_686:
        ha4.z(p8, x40.d(..), d.g);
        ha4.z(p8, gp0.l(..), d.f);
        if (if-nez(S)) goto L_6a4;
        p8.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_6a7;
      L_6a4:
        g.s(np3.F(..), p8, np3.F(..), d.j);
      L_6a7:
        ha4.z(p8, b.d(..), d.d);
        new StackComponentViewKt$MainStackComponent$6$1(0, xu3.d, 0, 24);
        i13.E(1368748244, new StackComponentViewKt$MainStackComponent$6$1(..), p8);
        WithOptionalBackgroundOverlayKt.WithOptionalBackgroundOverlay(p1, b50.a(..), 0, 0, i13.E(..), p8, 1368748244, 12);
        Integer.valueOf(i13.E(..));
        p11.invoke(gp0.f(..), p8, Integer.valueOf(..));
        p8.q(1);
        p8.q(0);
      L_6e8:
        p8.e0(-390844097);
        p8.q(0);
      L_6f1:
      L_6fe:
        p8.u();
        if (if-eqz(gp0.u(..))) goto L_720;
        new StackComponentViewKt$MainStackComponent$7(p0, p1, p2, p3, p4, Integer.valueOf(..), 0, 1, p8, p9, p10, p11, p13, p14, p15);
        d = new StackComponentViewKt$MainStackComponent$7(..);
      L_720:
        return;
    }

    private static final ek5 MainStackComponent$lambda$11(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void OverlaidBadge(a50 p0, StackComponentStyle p1, PaywallState$Loaded$Components p2, PaywallComponentInteractionTracker p3, TwoDimensionalAlignment p4, Float p5, av3 p6, yo0 p7, int p8, int p9) {
        p7.g0(945559375);
        if (if-eqz(0x80000000)) goto L_1d;
      L_1d:
        if (if-nez(0x80000000)) goto L_2c;
        p7.f(p0);
        if (if-eqz(gp0.f(..))) goto L_29;
      L_29:
      L_2a:
      L_2c:
      L_2d:
        if (if-eqz(v3)) goto L_36;
      L_33:
      L_36:
        if (if-nez(p1)) goto L_33;
        p7.f(p1);
        if (if-eqz(gp0.f(..))) goto L_45;
      L_45:
      L_47:
      L_48:
        if (if-eqz(16)) goto L_51;
      L_4e:
      L_51:
        if (if-nez(p2)) goto L_4e;
        p7.f(p2);
        if (if-eqz(gp0.f(..))) goto L_60;
      L_60:
      L_62:
      L_63:
        if (if-eqz(128)) goto L_6a;
      L_6a:
        if (if-nez(128)) goto L_83;
        if (if-nez(128)) goto L_77;
        p7.f(p3);
      L_77:
        p7.h(p3);
      L_7b:
        if (if-eqz(gp0.h(..))) goto L_80;
      L_80:
      L_82:
      L_83:
        if (if-eqz(1024)) goto L_8c;
      L_8c:
        if (if-nez(1024)) goto L_9b;
        p7.f(p4);
        if (if-eqz(gp0.f(..))) goto L_98;
      L_98:
      L_9a:
      L_9b:
        if (if-eqz(8192)) goto L_a5;
      L_a5:
        if (if-nez(8192)) goto L_b4;
        p7.f(p5);
        if (if-eqz(gp0.f(..))) goto L_b1;
      L_b1:
      L_b3:
      L_b4:
        if (if-eqz(0x10000)) goto L_be;
      L_bb:
      L_be:
        if (if-nez(p6)) goto L_bb;
        p7.f(p6);
        if (if-eqz(gp0.f(..))) goto L_cc;
      L_cc:
      L_ce:
      L_cf:
        if (if-ne(599187, 599186)) goto L_e5;
        p7.F();
        if (if-nez(gp0.F(..))) goto L_df;
      L_df:
        p7.Y();
      L_e5:
        if (if-eqz(0x10000)) goto L_ea;
      L_ea:
      L_eb:
        AlignmentKt.toAlignment(p4);
        p0.a(p6, AlignmentKt.toAlignment(..));
        p7.e0(-827702348);
        if (if-ne(57344, 16384)) goto L_103;
      L_103:
      L_104:
        if (if-ne(0x70000, p6)) goto L_10a;
      L_10a:
      L_10b:
        p7.Q();
        if (if-nez(0)) goto L_116;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_11e;
      L_116:
        new StackComponentViewKt$OverlaidBadge$1$1(p4, p5);
        p7.o0(new StackComponentViewKt$OverlaidBadge$1$1(..));
      L_11e:
        p7.q(0);
        mc7.y(a50.a(..), new StackComponentViewKt$OverlaidBadge$1$1(..));
        new StackComponentViewKt$OverlaidBadge$2(0);
        StackComponentViewKt.StackComponentView(p1, p2, new StackComponentViewKt$OverlaidBadge$2(..), mc7.y(..), 0, 0, 0, 0, p3, p7, 0, 240);
      L_150:
        p7.u();
        if (if-eqz(gp0.u(..))) goto L_169;
        new StackComponentViewKt$OverlaidBadge$3(p0, p1, p2, p3, p4, p5, p6, p8, p9);
        d = new StackComponentViewKt$OverlaidBadge$3(..);
      L_169:
        return;
    }

    public static final void StackComponentView(StackComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, Function0 p4, boolean p5, ay3 p6, float p7, PaywallComponentInteractionTracker p8, yo0 p9, int p10, int p11) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p9.g0(401418791);
        if (if-eqz(401418791)) goto L_24;
      L_24:
        if (if-nez(401418791)) goto L_33;
        p9.f(p0);
        if (if-eqz(gp0.f(..))) goto L_30;
      L_30:
      L_31:
      L_33:
      L_34:
        if (if-eqz(v5)) goto L_3b;
      L_3b:
        if (if-nez(v5)) goto L_4b;
        p9.f(p1);
        if (if-eqz(gp0.f(..))) goto L_48;
      L_48:
      L_4a:
      L_4b:
        if (if-eqz(16)) goto L_54;
      L_51:
      L_54:
        if (if-nez(p2)) goto L_51;
        p9.h(p2);
        if (if-eqz(gp0.h(..))) goto L_63;
      L_63:
      L_65:
      L_66:
        if (if-eqz(128)) goto L_6f;
      L_6c:
      L_6f:
        if (if-nez(p3)) goto L_6c;
        p9.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7e;
      L_7e:
      L_80:
      L_81:
        if (if-eqz(1024)) goto L_8a;
      L_87:
      L_8a:
        if (if-nez(p4)) goto L_87;
        p9.h(p4);
        if (if-eqz(gp0.h(..))) goto L_99;
      L_99:
      L_9b:
      L_9c:
        if (if-eqz(8192)) goto L_a6;
      L_a3:
      L_a6:
        if (if-nez(p5)) goto L_a3;
        p9.g(p5);
        if (if-eqz(gp0.g(..))) goto L_b4;
      L_b4:
      L_b6:
      L_b7:
        if (if-eqz(0x10000)) goto L_c2;
      L_c2:
        if (if-nez(0x180000)) goto L_d5;
        p9.f(p6);
        if (if-eqz(gp0.f(..))) goto L_d1;
      L_d1:
      L_d3:
      L_d5:
        if (if-eqz(p10)) goto L_e4;
      L_df:
      L_e4:
        if (if-nez(p10)) goto L_df;
        p9.c(p7);
        if (if-eqz(gp0.c(..))) goto L_f5;
      L_f5:
      L_f7:
      L_f9:
        if (if-eqz(p7)) goto L_104;
      L_ff:
      L_101:
      L_104:
        if (if-nez(0x6000000)) goto L_101;
        if (if-nez(0x8000000)) goto L_113;
        p9.f(p10);
      L_113:
        p9.h(p10);
      L_117:
        if (if-eqz(gp0.h(..))) goto L_11c;
      L_11c:
      L_11f:
        if (if-ne(p7, 38347922)) goto L_140;
        p9.F();
        if (if-nez(gp0.F(..))) goto L_132;
      L_132:
        p9.Y();
      L_140:
        if (if-eqz(p5)) goto L_145;
      L_145:
        if (if-eqz(p7)) goto L_14a;
      L_14a:
      L_14b:
        if (if-eqz(8192)) goto L_150;
      L_150:
      L_151:
        if (if-eqz(0x10000)) goto L_154;
      L_154:
      L_156:
        if (if-eqz(p7)) goto L_15b;
      L_15b:
      L_15d:
        if (if-eqz(p7)) goto L_167;
        new p70(9);
      L_167:
      L_169:
        StackComponentStateKt.rememberUpdatedStackComponentState(p0, p1, p9, 0x10000);
        StackComponentState.getVisible();
        if (if-nez(StackComponentState.getVisible(..))) goto L_18c;
        p9.u();
        if (if-eqz(gp0.u(..))) goto L_352;
        new StackComponentViewKt$StackComponentView$2(p0, p1, p4, xu3.d, p8, p5, p6, p7, p8, p10, p11);
        d = new StackComponentViewKt$StackComponentView$2(..);
        return;
      L_18c:
        StackComponentState.getBadge();
        if (if-eqz(StackComponentState.getBadge(..))) goto L_2eb;
        gp0.u(..).e0(1458007695);
        StackComponentState.getBadge(..).getStyle();
        BadgeStyle.getStyle(..).ordinal();
        if (if-eq(Enum.ordinal(..), xu3.d)) goto L_2a7;
        if (if-eq(Enum.ordinal(..), 2)) goto L_20f;
        if (if-eq(Enum.ordinal(..), 3)) goto L_1cc;
        gp0.u(..).e0(1460404243);
        gp0.u(..).q(0);
      L_1cc:
        gp0.u(..).e0(878377274);
        StackComponentViewKt.MainStackComponent(0, p1, p2, p8, p5, p6, p7, p8, p4, StackComponentState.getBadge(..), 0, 0, gp0.u(..), 0x70000, 0, 3072);
        gp0.u(..).q(0);
      L_20f:
        gp0.u(..).e0(1458572701);
        p1.getAlignment();
        BadgeStyle.getAlignment(..).ordinal();
        if (if-eq(Enum.ordinal(..), p5)) goto L_266;
        if (if-eq(Enum.ordinal(..), 2)) goto L_266;
        gp0.u(..).e0(878357819);
        p1.getStackStyle();
        p1.getAlignment();
        StackComponentViewKt.StackWithShortEdgeToEdgeBadge(0, p1, BadgeStyle.getStackStyle(..), BadgeStyle.getAlignment(..), p2, p8, p5, p6, p7, p8, p4, gp0.u(..), 2, 0x70000, 0);
        gp0.u(..).q(p4);
      L_266:
        gp0.u(..).e0(878339296);
        BadgeStyle.getStackStyle(..).getStackStyle();
        BadgeStyle.getStackStyle(..).getAlignment();
        StackComponentViewKt.isTop(BadgeStyle.getAlignment(..));
        StackComponentViewKt.StackWithLongEdgeToEdgeBadge(0, p1, BadgeStyle.getStackStyle(..), StackComponentViewKt.isTop(..), p2, p8, p5, p6, p7, p8, p4, gp0.u(..), p2, 0x70000, 0);
        gp0.u(..).q(p4);
      L_2a3:
        gp0.u(..).q(p4);
      L_2a7:
        gp0.u(..).e0(1458011198);
        p1.getStackStyle();
        p1.getAlignment();
        StackComponentViewKt.StackWithOverlaidBadge(p4, p1, BadgeStyle.getStackStyle(..), BadgeStyle.getAlignment(..), p2, p8, p5, p6, p7, p8, p4, gp0.u(..), p2, 0x70000, 0);
        gp0.u(..).q(p4);
      L_2e7:
        gp0.u(..).q(p4);
      L_2eb:
        gp0.u(..).e0(1460429105);
        StackComponentViewKt.MainStackComponent(p4, p1, p2, p8, p5, p6, p7, p8, p4, 0, 0, 0, gp0.u(..), 0x70000, 0, 3584);
        gp0.u(..).q(0);
      L_334:
      L_33b:
        gp0.u(..).u();
        if (if-eqz(gp0.u(..))) goto L_352;
        new StackComponentViewKt$StackComponentView$3(p0, p1, p2, p6, p7, p8, p4, p5, p8, p10, p11);
        d = new StackComponentViewKt$StackComponentView$3(..);
      L_352:
        return;
    }

    private static final void StackComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    private static final void StackComponentView_Preview_Children_Extend_Over_Parent(yo0 p0, int p1) {
        p0.g0(-1849301685);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        qa7.Q(xu3.d, 32.0f);
        nx3.q(qa7.Q(..), wk0.d, v3, np3.O);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_4f;
        p0.k(d.b);
      L_4f:
        p0.r0();
      L_52:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_70;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_73;
      L_70:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_73:
        ha4.z(p0, b.d(..), d.d);
        StackComponentViewKt.previewChildren(p0, 0);
        ColorStyle$Solid.constructor-impl(wk0.b, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
        new Shape$Rectangle(0, 1, 0);
        StackComponentViewKt.previewBadge$default(Badge$Style.Overlay, TwoDimensionalAlignment.TOP_TRAILING, new Shape$Rectangle(..), 0, 0, 24, 0);
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(StackComponentViewKt.previewChildren(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, new ShadowStyles(..), StackComponentViewKt.previewBadge$default(..), 0, 0, 0, 29694);
        a.c(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..));
        new Dimension$Horizontal(VerticalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.j, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        new StackComponentStyle(a.c(..), new Dimension$Horizontal(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_164:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_171;
        new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2(..);
      L_171:
        return;
    }

    private static final void StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow(yo0 p0, int p1) {
        p0.g0(1499195869);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Nested", 0, 0, 0, 0, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.f, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v8);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        new CornerRadiuses$Dp(Color(0x40100000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.b, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 24.0f, 0, 0, 0);
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, new ShadowStyles(..), 0, 0, 0, 0, 30742);
        a.c(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..));
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new gd4(0, 0, 0, 0);
        new gd4(32.0f, 32.0f, 32.0f, 32.0f);
        new CornerRadiuses$Dp(Color(0x40400000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.l, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0, 31766);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1(0);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1(..), 0, StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2.INSTANCE, 0, 0, 0, 0, p0, 24960, 488);
      L_130:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_13d;
        new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3(..);
      L_13d:
        return;
    }

    private static final void StackComponentView_Preview_ContentAlpha(yo0 p0, int p1) {
        p0.g0(-1355314342);
        if (if-nez(p1)) goto L_19;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_19:
        StackComponentViewKt.previewChildren(p0, 0);
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(StackComponentViewKt.previewChildren(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1(0);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1(..), 0, 0, 0, 0, 1058642330, 0, p0, 12583296, 376);
      L_5d:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_6a;
        new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2(..);
      L_6a:
        return;
    }

    private static final void StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children(yo0 p0, int p1) {
        p0.g0(-2040912590);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        ColorStyle$Solid.constructor-impl(wk0.j, v4);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v4);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.h, new SizeConstraint$Fit(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new SizeConstraint$Fit(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("SPACE_AROUND", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, new SizeConstraint$Fit(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new SizeConstraint$Fit(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v2);
        new Dimension$Horizontal(VerticalAlignment.CENTER, FlexDistribution.SPACE_AROUND);
        new SizeConstraint$Fixed(300, 0);
        new SizeConstraint$Fixed(300, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 300);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 300);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0, 1, 0);
        new StackComponentStyle(b.j(..), new Dimension$Horizontal(..), 1, new Size(..), 8.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
      L_145:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_152;
        new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2(..);
      L_152:
        return;
    }

    private static final void StackComponentView_Preview_Distribution_With_Spacing(Dimension p0, yo0 p1, int p2) {
        p1.g0(-2060177158);
        if (if-nez(-2060177158)) goto L_1d;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_19;
      L_19:
      L_1a:
      L_1d:
      L_1f:
        if (if-ne(p2, 2)) goto L_31;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2a;
      L_2a:
        p1.Y();
      L_31:
        if (if-eqz(gp0.F(..))) goto L_3f;
        p0.getDistribution();
      L_3d:
      L_3f:
        if (if-eqz(Dimension$Horizontal.getDistribution(..))) goto L_4b;
        p0.getDistribution();
      L_4b:
        if (if-eqz(Dimension$Vertical.getDistribution(..))) goto L_1ba;
      L_51:
        ColorStyle$Solid.constructor-impl(wk0.j, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        if (if-eqz(0)) goto L_a1;
        0.name();
        if (if-nez(Enum.name(..))) goto L_9f;
      L_9f:
      L_a1:
      L_a4:
        ColorStyle$Solid.constructor-impl(wk0.h, new SizeConstraint$Fit(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new SizeConstraint$Fit(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default(Enum.name(..), 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v1);
        new SizeConstraint$Fixed(300, 0);
        new SizeConstraint$Fixed(300, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0, 1, 0);
        new StackComponentStyle(b.j(..), p0, 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
      L_1aa:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_1b9;
        new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2(..);
      L_1b9:
        return;
      L_1ba:
        ra0.d();
        return;
    }

    private static final void StackComponentView_Preview_Distribution_Without_Spacing(Dimension p0, yo0 p1, int p2) {
        p1.g0(-1146712254);
        if (if-nez(-1146712254)) goto L_1d;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_19;
      L_19:
      L_1a:
      L_1d:
      L_1f:
        if (if-ne(p2, 2)) goto L_31;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2a;
      L_2a:
        p1.Y();
      L_31:
        if (if-eqz(gp0.F(..))) goto L_3f;
        p0.getDistribution();
      L_3d:
      L_3f:
        if (if-eqz(Dimension$Horizontal.getDistribution(..))) goto L_4b;
        p0.getDistribution();
      L_4b:
        if (if-eqz(Dimension$Vertical.getDistribution(..))) goto L_1ba;
      L_51:
        ColorStyle$Solid.constructor-impl(wk0.j, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        if (if-eqz(0)) goto L_a1;
        0.name();
        if (if-nez(Enum.name(..))) goto L_9f;
      L_9f:
      L_a1:
      L_a4:
        ColorStyle$Solid.constructor-impl(wk0.h, new SizeConstraint$Fit(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new SizeConstraint$Fit(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default(Enum.name(..), 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v1);
        new SizeConstraint$Fixed(300, 0);
        new SizeConstraint$Fixed(300, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fixed(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0, 1, 0);
        new StackComponentStyle(b.j(..), p0, 1, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
      L_1aa:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_1b9;
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2(..);
      L_1b9:
        return;
      L_1ba:
        ra0.d();
        return;
    }

    private static final void StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size(Dimension p0, yo0 p1, int p2) {
        p1.g0(585047730);
        if (if-nez(585047730)) goto L_1d;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_19;
      L_19:
      L_1a:
      L_1d:
      L_1f:
        if (if-ne(p2, 2)) goto L_31;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2a;
      L_2a:
        p1.Y();
      L_31:
        if (if-eqz(gp0.F(..))) goto L_3f;
        p0.getDistribution();
      L_3d:
      L_3f:
        if (if-eqz(Dimension$Horizontal.getDistribution(..))) goto L_4b;
        p0.getDistribution();
      L_4b:
        if (if-eqz(Dimension$Vertical.getDistribution(..))) goto L_1b8;
      L_51:
        ColorStyle$Solid.constructor-impl(wk0.j, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        if (if-eqz(0)) goto L_a1;
        0.name();
        if (if-nez(Enum.name(..))) goto L_9f;
      L_9f:
      L_a1:
      L_a4:
        ColorStyle$Solid.constructor-impl(wk0.h, new SizeConstraint$Fit(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), new SizeConstraint$Fit(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default(Enum.name(..), 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v1);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0, 1, 0);
        new StackComponentStyle(b.j(..), p0, 1, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
      L_1a8:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_1b7;
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2(..);
      L_1b7:
        return;
      L_1b8:
        ra0.d();
        return;
    }

    private static final void StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice(yo0 p0, int p1) {
        p0.g0(1538455354);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Inner content", 0, 0, 0, 0, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new gd4(12.0f, 12.0f, 12.0f, 12.0f);
        new gd4(0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.f, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        new CornerRadiuses$Dp(Color(0x40280000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        new CornerRadiuses$Dp(0L, 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        StackComponentViewKt.previewBadge$default(Badge$Style.EdgeToEdge, TwoDimensionalAlignment.TOP_TRAILING, new Shape$Rectangle(..), 0, 0, 24, 0);
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), 0, StackComponentViewKt.previewBadge$default(..), 0, 0, 0, 29718);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1(0);
        qa7.Q(xu3.d, 40.0f);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1(..), qa7.Q(..), 0, 0, 0, 0, 0, p0, 3456, 496);
      L_fa:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_107;
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2(..);
      L_107:
        return;
    }

    private static final void StackComponentView_Preview_EdgeToEdge_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        p1.g0(1687690690);
        if (if-nez(1687690690)) goto L_1e;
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
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, qa7.Q(..));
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
        new CornerRadiuses$Dp(Color(0x40340000), Intrinsics.c(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        StackComponentViewKt.previewChildren(p1, 0);
        StackComponentViewKt.previewBadge$default(Badge$Style.EdgeToEdge, p0, new Shape$Rectangle(..), 0, 0, 24, 0);
        ColorStyle$Solid.constructor-impl(wk0.b, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 0, 5.0f, 0);
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(StackComponentViewKt.previewChildren(..), 0, 0, 0, 0, 0, 0, 0, 0, 0, new ShadowStyles, StackComponentViewKt.previewBadge$default(..), 0, 0, 0, 29694);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1(0);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
        p1.q(1);
      L_f2:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_ff;
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2(..);
      L_ff:
        return;
    }

    private static final void StackComponentView_Preview_Horizontal(yo0 p0, int p1) {
        p0.g0(537558075);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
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
        StackComponentViewKt.previewChildren(p0, 0);
        new Dimension$Horizontal(VerticalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        ColorStyle$Solid.constructor-impl(wk0.j, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v8);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new gd4(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v21);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v21);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v22);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v22);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 30.0f, 0, 5.0f, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Horizontal(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_149:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_156;
        new StackComponentViewKt$StackComponentView_Preview_Horizontal$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Horizontal$2(..);
      L_156:
        return;
    }

    private static final void StackComponentView_Preview_HorizontalChildrenFillWidth(yo0 p0, int p1) {
        p0.g0(94466939);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        ColorStyle$Solid.constructor-impl(wk0.j, v3);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v3);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, 1);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 1);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v1);
        new Dimension$Horizontal(VerticalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 1);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 1);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0);
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new StackComponentStyle(b.j(..), new Dimension$Horizontal(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
      L_10f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_11c;
        new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2(..);
      L_11c:
        return;
    }

    private static final void StackComponentView_Preview_HorizontalDivider(yo0 p0, int p1) {
        p0.g0(1466582790);
        if (if-nez(p1)) goto L_18;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
      L_18:
        ol0.a(wo.f, g26.T, p0, 6);
        np3.F(p0);
        p0.l();
        b.d(p0, xu3.d);
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_41;
        p0.k(d.b);
      L_41:
        p0.r0();
      L_44:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_62;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_65;
      L_62:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_65:
        ha4.z(p0, b.d(..), d.d);
        h76.b("There should be a divider below this text.", 0, 0L, b.d(..), 0L, S, 0, 0L, v9, 0, 0L, v12, 0, 0, 0, 0);
        new SizeConstraint$Fixed(1, 0);
        new Size(SizeConstraint$Fill.INSTANCE, new SizeConstraint$Fixed(..));
        new Dimension$Vertical(HorizontalAlignment.LEADING, FlexDistribution.SPACE_BETWEEN);
        qa7.b(0, 40.0f, 1);
        dd0.e(200, 200, 200);
        ColorStyle$Solid.constructor-impl(dd0.e(..), S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(EmptyList.d, new Dimension$Vertical(..), 1, new Size(..), 0, BackgroundStyles$Color.box-impl(..), 0, qa7.b(..), 0, 0, 0, 0, 0, 0, 0, 32064);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1(0);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        h76.b("There should be a divider above this text.", 0, 0L, 0, 0L, 0, 0, 0L, 0, 0, 0L, 504, 0, 0, 0, 0);
        p0.q(1);
      L_132:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_141;
        new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2(..);
      L_141:
        return;
    }

    private static final void StackComponentView_Preview_NegativePaddingAndMarginClamped(yo0 p0, int p1) {
        p0.g0(99074730);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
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
        StackComponentViewKt.previewChildren(p0, 0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        ColorStyle$Solid.constructor-impl(wk0.j, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v8);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new Padding(Color(0xC0300000), v20, Color(0xC0300000), v22, Color(0xC0300000), v24, Color(0xC0300000), v26);
        PaddingKt.toPaddingValues$default(new Padding(..), 0, 1, 0);
        new Padding(Color(0xC0300000), Color(0xC0300000), Color(0xC0300000), Color(0xC0300000), Color(0xC0300000), Color(0xC0300000), Color(0xC0300000), v27);
        PaddingKt.toPaddingValues$default(new Padding(..), 0, 1, 0);
        new CornerRadiuses$Dp(Color(0x40340000), v8);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v9);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v9);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, Color(0xC0300000));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Color(0xC0300000));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), PaddingKt.toPaddingValues$default(..), PaddingKt.toPaddingValues$default(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_15f:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_16c;
        new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2(..);
      L_16c:
        return;
    }

    private static final void StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice(yo0 p0, int p1) {
        p0.g0(1034392508);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        PreviewHelpersKt.previewTextComponentStyle$default("Inner content", 0, 0, 0, 0, 0, 0, 0, 0, new Size(..), 0, 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new gd4(12.0f, 12.0f, 12.0f, 12.0f);
        new gd4(0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.f, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        new CornerRadiuses$Dp(Color(0x40280000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, 0);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        new CornerRadiuses$Dp(Color(0x40180000), 0);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        StackComponentViewKt.previewBadge$default(Badge$Style.Nested, TwoDimensionalAlignment.TOP_TRAILING, new Shape$Rectangle(..), 0, 0, 24, 0);
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(a.c(..), 0, 0, new Size(..), 0, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), 0, StackComponentViewKt.previewBadge$default(..), 0, 0, 0, 29718);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1(0);
        qa7.Q(xu3.d, 40.0f);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1(..), qa7.Q(..), 0, 0, 0, 0, 0, p0, 3456, 496);
      L_fa:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_107;
        new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2(..);
      L_107:
        return;
    }

    private static final void StackComponentView_Preview_Nested_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        p1.g0(-1890270268);
        if (if-nez(-1890270268)) goto L_1d;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_19;
      L_19:
      L_1a:
      L_1d:
      L_1f:
        if (if-ne(p2, 2)) goto L_30;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2a;
      L_2a:
        p1.Y();
      L_30:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, qa7.Q(..));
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
        new CornerRadiuses$Dp(Color(0x40340000), v12, Color(0x40340000), v14, Color(0x40340000), v16, Color(0x40340000), v18);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        StackComponentViewKt.previewChildren(p1, 0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Intrinsics.c(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(20.0f, 20.0f, 20.0f, 20.0f);
        new gd4(0, 0, 0, 0);
        new CornerRadiuses$Dp(Color(0x40340000), v7);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.j, v19);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v19);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new BorderStyles(10.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v23);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v23);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 0, 5.0f, 0);
        StackComponentViewKt.previewBadge$default(Badge$Style.Nested, p0, new Shape$Rectangle(..), 0, 0, 24, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), StackComponentViewKt.previewBadge$default(..), 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
        p1.q(1);
      L_17d:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_18c;
        new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2(..);
      L_18c:
        return;
    }

    private static final void StackComponentView_Preview_Overlay_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        p1.g0(1927454081);
        if (if-nez(1927454081)) goto L_1e;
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
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, qa7.Q(..));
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
        new CornerRadiuses$Dp(Color(0x40340000), v12, Color(0x40340000), v14, Color(0x40340000), v16, Color(0x40340000), v18);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        StackComponentViewKt.previewChildren(p1, 0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Intrinsics.c(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(12.0f, 12.0f, 12.0f, 12.0f);
        new gd4(12.0f, 12.0f, 12.0f, 12.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new Size(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v19);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v19);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new BorderStyles(10.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v20);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v20);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 0, 5.0f, 0);
        qa7.b(8.0f, 0, p1);
        StackComponentViewKt.previewBadge$default(Badge$Style.Overlay, p0, new Shape$Rectangle(..), 0, qa7.b(..), 8, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), StackComponentViewKt.previewBadge$default(..), 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
        p1.q(1);
      L_185:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_192;
        new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2(..);
      L_192:
        return;
    }

    private static final void StackComponentView_Preview_Pill_EdgeToEdge_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        p1.g0(1484368524);
        if (if-nez(1484368524)) goto L_1e;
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
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p1);
        p1.l();
        b.d(p1, qa7.Q(..));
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
        StackComponentViewKt.previewChildren(p1, 0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fixed(200, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fixed(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, np3.F(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), np3.F(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(0, 0, 0, 0);
        new gd4(0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v18);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v18);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v19);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v19);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, p1, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 0, 5.0f, 0);
        StackComponentViewKt.previewBadge$default(Badge$Style.EdgeToEdge, p0, Shape$Pill.INSTANCE, 0, 0, 24, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), Shape$Pill.INSTANCE, new BorderStyles(..), new ShadowStyles(..), StackComponentViewKt.previewBadge$default(..), 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p1, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1(..), 0, 0, 0, 0, 0, 0, p1, 384, 504);
        p1.q(1);
      L_15f:
        p1.u();
        if (if-eqz(gp0.u(..))) goto L_16c;
        new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2(p0, p2);
        d = new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2(..);
      L_16c:
        return;
    }

    private static final void StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll(yo0 p0, int p1) {
        p0.g0(-889520099);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new a(0, 10, 1);
        ok0.p(new a(..), 10);
        new ArrayList(ok0.p(..));
        new a(..).iterator();
      L_30:
        if (if-eqz(i)) goto L_9c;
        a.iterator(..).nextInt();
        xp5.j(rp2.nextInt(..), "Hello ");
        ColorStyle$Solid.constructor-impl(wk0.i, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v19, Color(0x40200000), v21, Color(0x40200000), v23, Color(0x40200000), v25);
        PreviewHelpersKt.previewTextComponentStyle$default(xp5.j(..), 0, 0, 0, 0, 0, 0, new ColorStyles(..), 1, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        new ArrayList(..).add(PreviewHelpersKt.previewTextComponentStyle$default(..));
      L_9c:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_c8;
        p0.k(d.b);
      L_c8:
        p0.r0();
      L_cb:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_e9;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_ec;
      L_e9:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_ec:
        ha4.z(p0, b.d(..), d.d);
        new Dimension$Horizontal(VerticalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, Integer.valueOf(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Integer.valueOf(..));
        ColorStyle$Solid.constructor-impl(wk0.j, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new gd4(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v12);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v12);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, new Size(..), 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v12);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v12);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, new Size(..), 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 5.0f, 0);
        new StackComponentStyle(new ArrayList(..), new Dimension$Horizontal(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, Orientation.e, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_1c4:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_1d1;
        new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2(..);
      L_1d1:
        return;
    }

    private static final void StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll(yo0 p0, int p1) {
        p0.g0(-99980615);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        new a(0, 30, 1);
        ok0.p(new a(..), 10);
        new ArrayList(ok0.p(..));
        new a(..).iterator();
      L_32:
        if (if-eqz(i)) goto L_9e;
        a.iterator(..).nextInt();
        xp5.j(rp2.nextInt(..), "Hello ");
        ColorStyle$Solid.constructor-impl(wk0.i, v7);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v7);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v19, Color(0x40200000), v21, Color(0x40200000), v23, Color(0x40200000), v25);
        PreviewHelpersKt.previewTextComponentStyle$default(xp5.j(..), 0, 0, 0, 0, 0, 0, new ColorStyles(..), 1, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        new ArrayList(..).add(PreviewHelpersKt.previewTextComponentStyle$default(..));
      L_9e:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_ca;
        p0.k(d.b);
      L_ca:
        p0.r0();
      L_cd:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        if (if-nez(S)) goto L_eb;
        p0.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_ee;
      L_eb:
        g.s(np3.F(..), p0, np3.F(..), d.j);
      L_ee:
        ha4.z(p0, b.d(..), d.d);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, Integer.valueOf(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Integer.valueOf(..));
        ColorStyle$Solid.constructor-impl(wk0.j, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new gd4(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v12);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v12);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, new Size(..), 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v12);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v12);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, new Size(..), 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
        new StackComponentStyle(new ArrayList(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, Orientation.d, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_1c6:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_1d3;
        new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2(..);
      L_1d3:
        return;
    }

    private static final void StackComponentView_Preview_Vertical(yo0 p0, int p1) {
        p0.g0(1372631849);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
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
        StackComponentViewKt.previewChildren(p0, 0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, S);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        ColorStyle$Solid.constructor-impl(wk0.j, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v8);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), new gd4(..));
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v21);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v21);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, v22);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v22);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 10.0f, 0, 3.0f, 0);
        new StackComponentStyle(StackComponentViewKt.previewChildren(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_Vertical$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_Vertical$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_149:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_156;
        new StackComponentViewKt$StackComponentView_Preview_Vertical$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_Vertical$2(..);
      L_156:
        return;
    }

    private static final void StackComponentView_Preview_VerticalChildrenFillHeight(yo0 p0, int p1) {
        p0.g0(89883392);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        ColorStyle$Solid.constructor-impl(wk0.j, v3);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v3);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), SizeConstraint$Fill.INSTANCE);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v6);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v6);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), SizeConstraint$Fill.INSTANCE);
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), 0, 0, 0, 0, 0, 0);
        b.j(v1);
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.START);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fixed(200, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fixed(..));
        ColorStyle$Solid.constructor-impl(wk0.g, 200);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 200);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new Shape$Rectangle(0, 1, 0);
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new StackComponentStyle(b.j(..), new Dimension$Vertical(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
      L_112:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_11f;
        new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2(..);
      L_11f:
        return;
    }

    private static final void StackComponentView_Preview_VerticalDivider(yo0 p0, int p1) {
        p0.g0(-843904936);
        if (if-nez(p1)) goto L_18;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_13;
      L_13:
        p0.Y();
      L_18:
        b.g(xu3.d, 100.0f);
        m95.a(wo.f, g26.Q, p0, 6);
        np3.F(p0);
        p0.l();
        b.d(p0, b.g(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_47;
        p0.k(d.b);
      L_47:
        p0.r0();
      L_4a:
        ha4.z(p0, m95.a(..), d.g);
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
        if (if-lez(d.d)) goto L_7c;
      L_7c:
        jn2.a("invalid weight; must be greater than zero");
      L_7f:
        if (if-lez(np3.F(..))) goto L_8b;
      L_8b:
      L_8c:
        new v63(1.0f, 1);
        h76.b("There should be a divider to the right of this text.", new v63(..), 0L, 1, 0L, 1, 0, 0L, 1.0f, 0, 0L, 1, 0, 0, 0, 0);
        new SizeConstraint$Fixed(1, 0);
        new Size(new SizeConstraint$Fixed(..), SizeConstraint$Fill.INSTANCE);
        new Dimension$Horizontal(VerticalAlignment.TOP, FlexDistribution.SPACE_BETWEEN);
        qa7.b(40.0f, 0, 2);
        dd0.e(200, 200, 200);
        ColorStyle$Solid.constructor-impl(dd0.e(..), 0L);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0L);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(EmptyList.d, new Dimension$Horizontal(..), 1, new Size(..), 0, BackgroundStyles$Color.box-impl(..), 0, qa7.b(..), 0, 0, 0, 0, 0, 0, 0, 32064);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1(0);
        StackComponentViewKt.StackComponentView(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..), PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        if (if-lez(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..))) goto L_147;
      L_147:
        jn2.a("invalid weight; must be greater than zero");
      L_14a:
        if (if-lez(PreviewHelpersKt.previewStackComponentStyle-7SJ-wSw$default(..))) goto L_153;
      L_153:
      L_154:
        new v63(1.0f, 1);
        h76.b("There should be a divider to the left of this text.", new v63(..), 0L, 0, 0L, 0, 0, 0L, 0, 0, 0L, 504, 0, 0, 0, 0);
        p0.q(1);
      L_17b:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_18a;
        new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2(..);
      L_18a:
        return;
    }

    private static final void StackComponentView_Preview_ZLayer(yo0 p0, int p1) {
        p0.g0(665263624);
        if (if-nez(p1)) goto L_1a;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_15;
      L_15:
        p0.Y();
      L_1a:
        qa7.Q(xu3.d, 32.0f);
        x40.d(g26.v, 0);
        np3.F(p0);
        p0.l();
        b.d(p0, qa7.Q(..));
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
        ColorStyle$Solid.constructor-impl(wk0.j, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), S);
        ColorStyle$Solid.constructor-impl(wk0.g, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v12);
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v16, Color(0x40200000), v18, Color(0x40200000), v20, Color(0x40200000), v22);
        new Padding(0L, Color(0x40200000), Color(0x40380000), Color(0x40200000), 0L, Color(0x40200000), Color(0x40380000), v23);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), new Padding(..), 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v30);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), 0, Color(0x40200000), 0, Color(0x40200000), new Padding(..), Color(0x40200000), 0);
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        b.j(v2);
        new Dimension$ZLayer(TwoDimensionalAlignment.BOTTOM_TRAILING);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        ColorStyle$Solid.constructor-impl(wk0.g, v8);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), wk0.g);
        ColorStyle$Solid.constructor-impl(wk0.j, Intrinsics.c(..));
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), Intrinsics.c(..));
        new ColorStyles(ColorStyle$Solid.box-impl(..), ColorStyle$Solid.box-impl(..));
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new gd4(16.0f, 16.0f, 16.0f, 16.0f);
        new CornerRadiuses$Dp(Color(0x40340000), v8);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ColorStyle$Solid.constructor-impl(wk0.i, v30);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 1);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new BorderStyles(2.0f, new ColorStyles(..), 0);
        ColorStyle$Solid.constructor-impl(wk0.b, 2.0f);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 2.0f);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new ShadowStyles(new ColorStyles(..), 20.0f, 5.0f, 5.0f, 0);
        new StackComponentStyle(b.j(..), new Dimension$ZLayer(..), 1, new Size(..), 16.0f, BackgroundStyles$Color.box-impl(..), new gd4(..), new gd4(..), new Shape$Rectangle(..), new BorderStyles(..), new ShadowStyles(..), 0, 0, 0, 0);
        PreviewHelpersKt.previewEmptyState(0, p0, 0, 1);
        new StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1(0);
        StackComponentViewKt.StackComponentView(new StackComponentStyle, PreviewHelpersKt.previewEmptyState(..), new StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1(..), 0, 0, 0, 0, 0, 0, p0, 384, 504);
        p0.q(1);
      L_1f6:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_203;
        new StackComponentViewKt$StackComponentView_Preview_ZLayer$2(p1);
        d = new StackComponentViewKt$StackComponentView_Preview_ZLayer$2(..);
      L_203:
        return;
    }

    private static final void StackWithLongEdgeToEdgeBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, boolean p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        p11.g0(-135480327);
        if (if-eqz(-135480327)) goto L_1b;
      L_1b:
        if (if-nez(-135480327)) goto L_2a;
        p11.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v6)) goto L_34;
      L_31:
      L_34:
        if (if-nez(p1)) goto L_31;
        p11.f(p1);
        if (if-eqz(gp0.f(..))) goto L_43;
      L_43:
      L_45:
      L_46:
        if (if-eqz(16)) goto L_4f;
      L_4c:
      L_4f:
        if (if-nez(p2)) goto L_4c;
        p11.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5e;
      L_5e:
      L_60:
      L_61:
        if (if-eqz(128)) goto L_6a;
      L_67:
      L_6a:
        if (if-nez(p3)) goto L_67;
        p11.g(p3);
        if (if-eqz(gp0.g(..))) goto L_79;
      L_79:
      L_7b:
      L_7c:
        if (if-eqz(1024)) goto L_83;
      L_83:
        if (if-nez(1024)) goto L_93;
        p11.h(p4);
        if (if-eqz(gp0.h(..))) goto L_90;
      L_90:
      L_92:
      L_93:
        if (if-eqz(8192)) goto L_9e;
      L_9e:
        if (if-nez(8192)) goto L_b7;
        if (if-nez(8192)) goto L_ab;
        p11.f(p5);
      L_ab:
        p11.h(p5);
      L_af:
        if (if-eqz(gp0.h(..))) goto L_b4;
      L_b4:
      L_b6:
      L_b7:
        if (if-eqz(0x10000)) goto L_c2;
      L_bf:
      L_c2:
        if (if-nez(p6)) goto L_bf;
        p11.c(p6);
        if (if-eqz(gp0.c(..))) goto L_d1;
      L_d1:
      L_d3:
      L_d5:
        if (if-eqz(v9)) goto L_e0;
      L_e0:
        if (if-nez(0xc00000)) goto L_f3;
        p11.f(p7);
        if (if-eqz(gp0.f(..))) goto L_ef;
      L_ef:
      L_f1:
      L_f3:
        if (if-eqz(v7)) goto L_fe;
      L_fe:
        if (if-nez(0x6000000)) goto L_111;
        p11.h(p8);
        if (if-eqz(gp0.h(..))) goto L_10d;
      L_10d:
      L_10f:
      L_111:
        if (if-eqz(v2)) goto L_11e;
      L_11b:
      L_11e:
        if (if-nez(0x30000000)) goto L_11b;
        p11.g(p9);
        if (if-eqz(gp0.g(..))) goto L_12d;
      L_12d:
      L_12f:
      L_132:
        if (if-eqz(v2)) goto L_141;
      L_141:
        if (if-nez(v2)) goto L_157;
        p11.f(p10);
        if (if-eqz(gp0.f(..))) goto L_152;
      L_152:
      L_154:
      L_157:
      L_15d:
        if (if-ne(p10, 306783378)) goto L_180;
        if (if-ne(p10, 2)) goto L_180;
        p11.F();
        if (if-nez(gp0.F(..))) goto L_173;
      L_173:
        p11.Y();
      L_17d:
      L_180:
        if (if-eqz(p8)) goto L_185;
      L_185:
        if (if-eqz(v7)) goto L_189;
      L_189:
      L_18b:
        if (if-eqz(v2)) goto L_18f;
      L_18f:
      L_191:
        if (if-eqz(p10)) goto L_196;
      L_196:
      L_198:
        p0.getShadow();
        p10.e0(-2045035647);
        if (if-nez(StackComponentState.getShadow(..))) goto L_1a7;
      L_1a7:
        ShadowStyleKt.rememberShadowStyle(0, p10, 0);
      L_1ab:
        p10.q(0);
        p0.getShape();
        p10.e0(-2045033531);
        p10.f(StackComponentState.getShape(..));
        p10.Q();
        if (if-nez(gp0.f(..))) goto L_1ca;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1d6;
      L_1ca:
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1(p0);
        h.e(new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1(..));
        p10.o0(h.e(..));
      L_1d6:
        p10.q(0);
        p10.e0(-2045028171);
        p10.f(h.e(..));
        p10.Q();
        if (if-nez(gp0.f(..))) goto L_1f0;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1f8;
      L_1f0:
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1(h.e(..));
        p10.o0(new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1(..));
      L_1f8:
        p10.q(0);
        ModifierExtensionsKt.applyIfNotNull(xu3.d, ShadowStyleKt.rememberShadowStyle(..), new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1(..));
        p10.e0(-2045019518);
        if (if-ne(-2045019518, 4)) goto L_20f;
      L_20f:
      L_210:
        if (if-ne(4, 32)) goto L_21a;
      L_21a:
      L_21b:
        p10.h(p4);
        if (if-eq(0x70000, 0x20000)) goto L_235;
        if (if-eqz(0x70000)) goto L_233;
        p10.h(p5);
        if (if-eqz(gp0.h(..))) goto L_233;
      L_233:
      L_235:
      L_236:
        if (if-ne(0x380000, 0x100000)) goto L_240;
      L_240:
      L_241:
        if (if-ne(0xe000000, 0x4000000)) goto L_24b;
      L_24b:
      L_24c:
        if (if-ne(0x70000000, 0x20000000)) goto L_256;
      L_256:
      L_257:
        if (if-ne(0, 4)) goto L_25f;
      L_25f:
      L_260:
        if (if-ne(0, 256)) goto L_269;
      L_269:
      L_26a:
        if (if-ne(p11, 2048)) goto L_273;
      L_273:
      L_274:
        p10.Q();
        if (if-nez(p11)) goto L_288;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_27f;
      L_27f:
      L_288:
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1(p0, p8, p4, p5, ModifierExtensionsKt.applyIfNotNull(..), p8, p9, p10, p10, p9);
        p10.o0(new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1(..));
      L_29e:
        p10.q(0);
        c.c(ModifierExtensionsKt.applyIfNotNull(..), new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1(..), p10, 0, 0);
      L_2ac:
        p10.u();
        if (if-eqz(gp0.u(..))) goto L_2cb;
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3(p0, p1, p2, p3, p4, p5, p6, p10, p8, p9, p10, p12, p13, p14);
        d = new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3(..);
      L_2cb:
        return;
    }

    private static final ek5 StackWithLongEdgeToEdgeBadge$lambda$5(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final void StackWithOverlaidBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        p11.g0(-2120090846);
        if (if-eqz(-2120090846)) goto L_1a;
      L_1a:
        if (if-nez(p0)) goto L_2b;
        p11.f(p0);
        if (if-eqz(gp0.f(..))) goto L_28;
      L_28:
      L_29:
      L_2b:
      L_2e:
        if (if-eqz(v8)) goto L_37;
      L_34:
      L_37:
        if (if-nez(p1)) goto L_34;
        p11.f(p1);
        if (if-eqz(gp0.f(..))) goto L_46;
      L_46:
      L_48:
      L_49:
        if (if-eqz(16)) goto L_52;
      L_4f:
      L_52:
        if (if-nez(p2)) goto L_4f;
        p11.f(p2);
        if (if-eqz(gp0.f(..))) goto L_61;
      L_61:
      L_63:
      L_64:
        if (if-eqz(128)) goto L_6d;
      L_6a:
      L_6d:
        if (if-nez(p3)) goto L_6a;
        p11.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7c;
      L_7c:
      L_7e:
      L_7f:
        if (if-eqz(1024)) goto L_88;
      L_85:
      L_88:
        if (if-nez(p4)) goto L_85;
        p11.h(p4);
        if (if-eqz(gp0.h(..))) goto L_97;
      L_97:
      L_99:
      L_9a:
        if (if-eqz(8192)) goto L_a2;
      L_a2:
        if (if-nez(8192)) goto L_bc;
        if (if-nez(0x40000)) goto L_b0;
        p11.f(p5);
      L_b0:
        p11.h(p5);
      L_b4:
        if (if-eqz(gp0.h(..))) goto L_b9;
      L_b9:
      L_bb:
      L_bc:
        if (if-eqz(0x10000)) goto L_c6;
      L_c3:
      L_c6:
        if (if-nez(p6)) goto L_c3;
        p11.c(p6);
        if (if-eqz(gp0.c(..))) goto L_d5;
      L_d5:
      L_d7:
      L_d8:
        if (if-eqz(0x80000)) goto L_e2;
      L_df:
      L_e2:
        if (if-nez(p7)) goto L_df;
        p11.f(p7);
        if (if-eqz(gp0.f(..))) goto L_f0;
      L_f0:
      L_f2:
      L_f3:
        if (if-eqz(0x400000)) goto L_fe;
      L_fe:
        if (if-nez(0x6000000)) goto L_111;
        p11.h(p8);
        if (if-eqz(gp0.h(..))) goto L_10d;
      L_10d:
      L_10f:
      L_111:
        if (if-eqz(v5)) goto L_11e;
      L_11b:
      L_11e:
        if (if-nez(p12)) goto L_11b;
        p11.g(p9);
        if (if-eqz(gp0.g(..))) goto L_12d;
      L_12d:
      L_12f:
      L_132:
        if (if-eqz(p12)) goto L_13b;
      L_13b:
        if (if-nez(v18)) goto L_14f;
        p11.f(p10);
        if (if-eqz(gp0.f(..))) goto L_14a;
      L_14a:
      L_14c:
      L_14f:
      L_151:
        if (if-ne(p10, 306783378)) goto L_173;
        if (if-ne(p10, 2)) goto L_173;
        p11.F();
        if (if-nez(gp0.F(..))) goto L_167;
      L_167:
        p11.Y();
      L_173:
        if (if-eqz(0x80000)) goto L_179;
      L_179:
      L_17a:
        if (if-eqz(0x400000)) goto L_180;
      L_180:
        if (if-eqz(v5)) goto L_184;
      L_184:
      L_186:
        if (if-eqz(p12)) goto L_18b;
      L_18b:
      L_18d:
        x40.d(g26.v, 0);
        np3.F(p11);
        p11.l();
        b.d(p11, p7);
        Object.getClass();
        p11.i0();
        if (if-eqz(S)) goto L_1b6;
        p11.k(d.b);
      L_1b6:
        p11.r0();
      L_1b9:
        ha4.z(p11, x40.d(..), d.g);
        ha4.z(p11, gp0.l(..), d.f);
        if (if-nez(S)) goto L_1d7;
        p11.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_1da;
      L_1d7:
        g.s(np3.F(..), p11, np3.F(..), d.j);
      L_1da:
        ha4.z(p11, b.d(..), d.d);
        StackComponentViewKt.MainStackComponent(p0, p7, p4, p5, p6, 0, 0, p9, p10, 0, 0, 0, p11, 0xe000000, 0, 3616);
        p11.j(m.h);
        p0.getBorder();
        if (if-eqz(StackComponentState.getBorder(..))) goto L_234;
        StackComponentState.getBorder(..).getWidth-D9Ej5fM();
        gp0.j(..).k0(BorderStyles.getWidth-D9Ej5fM(..));
        Float.valueOf(c81.k0(..));
      L_234:
        p0.getMargin();
        qa7.P(xu3.d, StackComponentState.getMargin(..));
        StackComponentViewKt.OverlaidBadge(b50.a, p2, p1, p5, p3, Float.valueOf(..), qa7.P(..), p11, p10, 0);
        p11.q(1);
      L_268:
        p11.u();
        if (if-eqz(gp0.u(..))) goto L_289;
        new StackComponentViewKt$StackWithOverlaidBadge$2(p0, p1, p2, p3, p4, p5, p6, p7, 0, p9, p10, p12, p13, p14);
        d = new StackComponentViewKt$StackWithOverlaidBadge$2(..);
      L_289:
        return;
    }

    private static final void StackWithShortEdgeToEdgeBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        p11.g0(-1943778097);
        if (if-eqz(-1943778097)) goto L_19;
      L_19:
        if (if-nez(-1943778097)) goto L_2a;
        p11.f(p0);
        if (if-eqz(gp0.f(..))) goto L_27;
      L_27:
      L_28:
      L_2a:
      L_2b:
        if (if-eqz(v3)) goto L_34;
      L_34:
        if (if-nez(v3)) goto L_46;
        p11.f(p1);
        if (if-eqz(gp0.f(..))) goto L_43;
      L_43:
      L_45:
      L_46:
        if (if-eqz(16)) goto L_4f;
      L_4c:
      L_4f:
        if (if-nez(p2)) goto L_4c;
        p11.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5e;
      L_5e:
      L_60:
      L_61:
        if (if-eqz(128)) goto L_6a;
      L_67:
      L_6a:
        if (if-nez(p3)) goto L_67;
        p11.f(p3);
        if (if-eqz(gp0.f(..))) goto L_79;
      L_79:
      L_7b:
      L_7c:
        if (if-eqz(1024)) goto L_85;
      L_82:
      L_85:
        if (if-nez(p4)) goto L_82;
        p11.h(p4);
        if (if-eqz(gp0.h(..))) goto L_94;
      L_94:
      L_96:
      L_97:
        if (if-eqz(8192)) goto L_9f;
      L_9f:
        if (if-nez(8192)) goto L_b9;
        if (if-nez(0x40000)) goto L_ad;
        p11.f(p5);
      L_ad:
        p11.h(p5);
      L_b1:
        if (if-eqz(gp0.h(..))) goto L_b6;
      L_b6:
      L_b8:
      L_b9:
        if (if-eqz(0x10000)) goto L_c3;
      L_c0:
      L_c3:
        if (if-nez(p6)) goto L_c0;
        p11.c(p6);
        if (if-eqz(gp0.c(..))) goto L_d2;
      L_d2:
      L_d4:
      L_d5:
        if (if-eqz(0x80000)) goto L_df;
      L_dc:
      L_df:
        if (if-nez(p7)) goto L_dc;
        p11.f(p7);
        if (if-eqz(gp0.f(..))) goto L_ed;
      L_ed:
      L_ef:
      L_f0:
        if (if-eqz(0x400000)) goto L_fb;
      L_fb:
        if (if-nez(0x6000000)) goto L_10e;
        p11.h(p8);
        if (if-eqz(gp0.h(..))) goto L_10a;
      L_10a:
      L_10c:
      L_10e:
        if (if-eqz(v1)) goto L_11b;
      L_116:
      L_11b:
        if (if-nez(p12)) goto L_116;
        p11.g(p9);
        if (if-eqz(gp0.g(..))) goto L_12c;
      L_12c:
      L_12e:
      L_130:
        if (if-eqz(p9)) goto L_13d;
      L_13d:
        if (if-nez(p9)) goto L_153;
        p11.f(p10);
        if (if-eqz(gp0.f(..))) goto L_14e;
      L_14e:
      L_150:
      L_153:
      L_159:
        if (if-ne(p10, 306783378)) goto L_17c;
        if (if-ne(p10, 2)) goto L_17c;
        p11.F();
        if (if-nez(gp0.F(..))) goto L_171;
      L_171:
        p11.Y();
      L_17c:
        if (if-eqz(0x80000)) goto L_181;
      L_181:
        if (if-eqz(0x400000)) goto L_186;
      L_186:
      L_187:
        if (if-eqz(v1)) goto L_18c;
      L_18c:
      L_18e:
        if (if-eqz(p10)) goto L_193;
      L_193:
      L_195:
        p2.getShape();
        StackComponentStyle.getShape(..).getCornerRadiuses();
        if (if-eqz(1)) goto L_1f4;
        p3.ordinal();
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1e4;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_1d7;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_1ca;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 6)) goto L_1bc;
        new CornerRadiuses$Percentage(0);
      L_1bc:
        new CornerRadiuses$Percentage(..).getTopLeading();
        new CornerRadiuses$Percentage(CornerRadiuses$Percentage.getTopLeading(..), 0, 0, 0);
      L_1c8:
      L_1ca:
        new CornerRadiuses$Percentage(..).getTopTrailing();
        new CornerRadiuses$Percentage(0, CornerRadiuses$Percentage.getTopTrailing(..), 0, 0);
      L_1d7:
        CornerRadiuses$Percentage.getBottomLeading();
        new CornerRadiuses$Percentage(0, 0, CornerRadiuses$Percentage.getBottomLeading(..), 0);
      L_1e4:
        CornerRadiuses$Percentage.getBottomTrailing();
        new CornerRadiuses$Percentage(0, 0, 0, CornerRadiuses$Percentage.getBottomTrailing(..));
      L_1f1:
      L_1f4:
        if (if-eqz(0)) goto L_2d5;
        p3.ordinal();
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_250;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_23c;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_228;
        if (if-eq(StackComponentViewKt$WhenMappings.$EnumSwitchMapping$0, 6)) goto L_214;
        new CornerRadiuses$Dp(0L, p2);
      L_214:
        new CornerRadiuses$Dp(..).getTopLeading();
        new CornerRadiuses$Dp(CornerRadiuses$Dp.getTopLeading(..), v22, 0L, v24, 0L, v26, 0L, v28);
      L_228:
        new CornerRadiuses$Dp(..).getTopTrailing();
        new CornerRadiuses$Dp(0L, 0L, CornerRadiuses$Dp.getTopTrailing(..), 0L, 0L, 0L, 0L, v29);
      L_23c:
        new CornerRadiuses$Dp(..).getBottomLeading();
        new CornerRadiuses$Dp(0L, CornerRadiuses$Dp.getTopTrailing(..), 0L, 0L, CornerRadiuses$Dp.getBottomLeading(..), 0L, 0L, v30);
      L_250:
        new CornerRadiuses$Dp(..).getBottomTrailing();
        new CornerRadiuses$Dp(0L, 0L, 0L, CornerRadiuses$Dp.getBottomLeading(..), 0L, 0L, CornerRadiuses$Dp.getBottomTrailing(..), v31);
      L_264:
        new StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1(p2, 0L, p3, p1, p9, p5);
        i13.E(1856366451, new StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1(..), p11);
        StackComponentViewKt.MainStackComponent(p0, p1, p4, p5, p10, xu3.d, p8, p9, p10, 0, 0, i13.E(..), p11, 1856366451, 48, 1536);
      L_2b3:
        p11.u();
        if (if-eqz(gp0.u(..))) goto L_2d4;
        new StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2(p0, p1, p2, p3, p4, p5, p6, xu3.d, p8, p9, p10, p12, p13, p14);
        d = new StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2(..);
      L_2d4:
        return;
      L_2d5:
        ra0.d();
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        StackComponentViewKt.StackComponentView$lambda$0(p0);
        return;
    }

    public static final void access$MainStackComponent(StackComponentState p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3, float p4, av3 p5, Function0 p6, boolean p7, ay3 p8, BadgeStyle p9, boolean p10, u52 p11, yo0 p12, int p13, int p14, int p15) {
        StackComponentViewKt.MainStackComponent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public static final ek5 access$MainStackComponent$lambda$11(zt5 p0) {
        StackComponentViewKt.MainStackComponent$lambda$11(p0);
        return StackComponentViewKt.MainStackComponent$lambda$11(..);
    }

    public static final void access$OverlaidBadge(a50 p0, StackComponentStyle p1, PaywallState$Loaded$Components p2, PaywallComponentInteractionTracker p3, TwoDimensionalAlignment p4, Float p5, av3 p6, yo0 p7, int p8, int p9) {
        StackComponentViewKt.OverlaidBadge(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static final void access$StackComponentView_Preview_Children_Extend_Over_Parent(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Children_Extend_Over_Parent(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_ContentAlpha(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_ContentAlpha(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Distribution_With_Spacing(Dimension p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Distribution_With_Spacing(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Distribution_Without_Spacing(Dimension p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Distribution_Without_Spacing(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size(Dimension p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_EdgeToEdge_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_EdgeToEdge_Badge(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Horizontal(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Horizontal(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_HorizontalChildrenFillWidth(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_HorizontalChildrenFillWidth(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_HorizontalDivider(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_HorizontalDivider(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_NegativePaddingAndMarginClamped(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_NegativePaddingAndMarginClamped(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Nested_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Nested_Badge(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Overlay_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Overlay_Badge(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Pill_EdgeToEdge_Badge(TwoDimensionalAlignment p0, yo0 p1, int p2) {
        StackComponentViewKt.StackComponentView_Preview_Pill_EdgeToEdge_Badge(p0, p1, p2);
        return;
    }

    public static final void access$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_Vertical(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_Vertical(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_VerticalChildrenFillHeight(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_VerticalChildrenFillHeight(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_VerticalDivider(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_VerticalDivider(p0, p1);
        return;
    }

    public static final void access$StackComponentView_Preview_ZLayer(yo0 p0, int p1) {
        StackComponentViewKt.StackComponentView_Preview_ZLayer(p0, p1);
        return;
    }

    public static final void access$StackWithLongEdgeToEdgeBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, boolean p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        StackComponentViewKt.StackWithLongEdgeToEdgeBadge(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final ek5 access$StackWithLongEdgeToEdgeBadge$lambda$5(zt5 p0) {
        StackComponentViewKt.StackWithLongEdgeToEdgeBadge$lambda$5(p0);
        return StackComponentViewKt.StackWithLongEdgeToEdgeBadge$lambda$5(..);
    }

    public static final void access$StackWithOverlaidBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        StackComponentViewKt.StackWithOverlaidBadge(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final void access$StackWithShortEdgeToEdgeBadge(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, yo0 p11, int p12, int p13, int p14) {
        StackComponentViewKt.StackWithShortEdgeToEdgeBadge(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final int access$getOverlaidBadgeOffsetY(int p0, TwoDimensionalAlignment p1, float p2) {
        StackComponentViewKt.getOverlaidBadgeOffsetY(p0, p1, p2);
        return StackComponentViewKt.getOverlaidBadgeOffsetY(..);
    }

    public static final boolean access$getShouldIgnoreTopWindowInsets(ComponentStyle p0) {
        StackComponentViewKt.getShouldIgnoreTopWindowInsets(p0);
        return StackComponentViewKt.getShouldIgnoreTopWindowInsets(..);
    }

    public static final av3 access$headerOrInsetsTopPadding(av3 p0, PaywallState$Loaded$Components p1, int p2) {
        StackComponentViewKt.headerOrInsetsTopPadding(p0, p1, p2);
        return StackComponentViewKt.headerOrInsetsTopPadding(..);
    }

    public static final nw0 access$makeAbsolute(nw0 p0, xk4 p1, c81 p2) {
        StackComponentViewKt.makeAbsolute(p0, p1, p2);
        return StackComponentViewKt.makeAbsolute(..);
    }

    private static final int getOverlaidBadgeOffsetY(int p0, TwoDimensionalAlignment p1, float p2) {
        p1.ordinal();
        ra0.d();
        return 0;
        return 0;
        gn3.b(0);
        return gn3.b(..);
        gn3.b(gn3.b(..));
        return gn3.b(..);
    }

    public static int getOverlaidBadgeOffsetY$default(int p0, TwoDimensionalAlignment p1, float p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        StackComponentViewKt.getOverlaidBadgeOffsetY(p0, p1, 0);
        return StackComponentViewKt.getOverlaidBadgeOffsetY(..);
    }

    private static final boolean getShouldIgnoreTopWindowInsets(ComponentStyle p0) {
        if (if-eqz(v0)) goto L_b;
        p0.getIgnoreTopWindowInsets();
        return ImageComponentStyle.getIgnoreTopWindowInsets(..);
      L_b:
        if (if-eqz(v0)) goto L_16;
        VideoComponentStyle.getIgnoreTopWindowInsets();
        return VideoComponentStyle.getIgnoreTopWindowInsets(..);
      L_16:
        if (if-eqz(v0)) goto L_21;
        WebViewComponentStyle.getIgnoreTopWindowInsets();
        return WebViewComponentStyle.getIgnoreTopWindowInsets(..);
      L_21:
        return 0;
    }

    public static final boolean getUsesAllAvailableSpace(FlexDistribution p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return 0;
        return 1;
    }

    private static final av3 headerOrInsetsTopPadding(av3 p0, PaywallState$Loaded$Components p1, int p2) {
        new StackComponentViewKt$headerOrInsetsTopPadding$1(p1, p2);
        mc7.y(p0, new StackComponentViewKt$headerOrInsetsTopPadding$1(..));
        return mc7.y(..);
    }

    private static final boolean isTop(TwoDimensionalAlignment p0) {
        p0.ordinal();
        ra0.d();
        return 0;
        return 0;
        return 1;
    }

    private static final nw0 makeAbsolute(nw0 p0, xk4 p1, c81 p2) {
        vb4.g(d, e);
        StackComponentViewKt.makeAbsolute-12SF9DM(p0, vb4.g(..), v1, p2);
        return StackComponentViewKt.makeAbsolute-12SF9DM(..);
    }

    private static final nw0 makeAbsolute-12SF9DM(nw0 p0, long p1, c81 p2) {
        p0.a(p1, v2, p2);
        new Object();
        a = nw0.a(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    private static final BadgeStyle previewBadge(Badge$Style p0, TwoDimensionalAlignment p1, Shape p2, cd4 p3, cd4 p4) {
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v14, Color(0x40200000), v16, Color(0x40200000), v18, Color(0x40200000), v20);
        PreviewHelpersKt.previewTextComponentStyle$default("Badge", 0, 0, 0, 0, 0, 0, 0, 0, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        a.c(PreviewHelpersKt.previewTextComponentStyle$default(..));
        new Dimension$Vertical(HorizontalAlignment.CENTER, FlexDistribution.CENTER);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        dd0.i0(wk0.h, 0);
        new ColorInfo$Gradient$Point(dd0.i0(..), 0);
        dd0.i0(wk0.j, 0);
        new ColorInfo$Gradient$Point(dd0.i0(..), 80.0f);
        b.j(ColorInfo$Gradient$Point.<init>(..));
        new ColorInfo$Gradient$Linear(45.0f, b.j(..));
        ColorStyleKt.toColorStyle(new ColorInfo$Gradient$Linear(..));
        new ColorStyles(ColorStyleKt.toColorStyle(..), 0, 2, 0);
        BackgroundStyles$Color.constructor-impl(new ColorStyles(..));
        BackgroundStyles$Color.box-impl(BackgroundStyles$Color.constructor-impl(..));
        new StackComponentStyle(a.c(..), new Dimension$Vertical(..), 1, new Size(..), 0, BackgroundStyles$Color.box-impl(..), p3, p4, p2, 0, 0, 0, 0, 0, 0);
        new BadgeStyle(new StackComponentStyle(..), p0, p1);
        return new BadgeStyle(..);
    }

    public static BadgeStyle previewBadge$default(Badge$Style p0, TwoDimensionalAlignment p1, Shape p2, cd4 p3, cd4 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_a;
        new gd4(0, 0, 0, 0);
      L_a:
        if (if-eqz(p5)) goto L_13;
        new gd4(0, 0, 0, 0);
      L_13:
        StackComponentViewKt.previewBadge(p0, p1, p2, new gd4(..), new gd4(..));
        return StackComponentViewKt.previewBadge(..);
    }

    private static final List previewChildren(yo0 p0, int p1) {
        p0.e0(-407337990);
        ColorStyle$Solid.constructor-impl(wk0.i, v21);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), v2);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), v24, Color(0x40200000), v26, Color(0x40200000), v28, Color(0x40200000), v30);
        PreviewHelpersKt.previewTextComponentStyle$default("Hello", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        ColorStyle$Solid.constructor-impl(wk0.i, v21);
        ColorStyle$Solid.box-impl(ColorStyle$Solid.constructor-impl(..), 0);
        new ColorStyles(ColorStyle$Solid.box-impl(..), 0, 2, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new SizeConstraint$Fit(0, 1, 0);
        new Size(new SizeConstraint$Fit(..), new SizeConstraint$Fit(..));
        new Padding(Color(0x40200000), new ColorStyles(..), Color(0x40200000), new Size(..), Color(0x40200000), 0, Color(0x40200000), 0);
        PreviewHelpersKt.previewTextComponentStyle$default("World", 0, 0, 0, 0, 0, 0, new ColorStyles(..), 0, new Size(..), new Padding(..), 0, 0, 0, 0, 0);
        b.j(v0);
        p0.q(0);
        return b.j(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class VerticalStackKt {
    public static final void VerticalStack-TN_CM5M(Size p0, Dimension$Vertical p1, float p2, av3 p3, Function1 p4, yo0 p5, int p6, int p7) {
        Integer.valueOf(6);
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p5.g0(1469174248);
        if (if-eqz(1469174248)) goto L_29;
      L_29:
        if (if-nez(1469174248)) goto L_3a;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_37;
      L_37:
      L_38:
      L_3a:
      L_3b:
        if (if-eqz(v5)) goto L_42;
      L_42:
        if (if-nez(v5)) goto L_52;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4f;
      L_4f:
      L_51:
      L_52:
        if (if-eqz(16)) goto L_5b;
      L_5b:
        if (if-nez(16)) goto L_6a;
        p5.c(p2);
        if (if-eqz(gp0.c(..))) goto L_67;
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
        if (if-eqz(1024)) goto L_8c;
      L_8c:
        if (if-nez(1024)) goto L_9c;
        p5.h(p4);
        if (if-eqz(gp0.h(..))) goto L_99;
      L_99:
      L_9b:
      L_9c:
        if (if-ne(8192, 9362)) goto L_af;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_a9;
      L_a9:
        p5.Y();
      L_af:
        if (if-eqz(128)) goto L_b5;
      L_b5:
      L_b6:
        p1.getDistribution();
        DistributionKt.toVerticalArrangement-3ABfNKs(Dimension$Vertical.getDistribution(..), p2);
        p1.getAlignment();
        AlignmentKt.toAlignment(Dimension$Vertical.getAlignment(..));
        ol0.a(DistributionKt.toVerticalArrangement-3ABfNKs(..), AlignmentKt.toAlignment(..), p5, 0);
        np3.F(p5);
        p5.l();
        b.d(p5, p3);
        Object.getClass();
        p5.i0();
        if (if-eqz(S)) goto L_e9;
        p5.k(d.b);
      L_e9:
        p5.r0();
      L_ec:
        ha4.z(p5, ol0.a(..), d.g);
        ha4.z(p5, gp0.l(..), d.f);
        if (if-nez(S)) goto L_10a;
        p5.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_10d;
      L_10a:
        g.s(np3.F(..), p5, np3.F(..), d.j);
      L_10d:
        ha4.z(p5, b.d(..), d.d);
        new VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1(ColumnScopeInstance.a);
        i13.E(482752801, new VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1(..), p5);
        h.k(p4, p5);
        p1.getDistribution();
        VerticalStackKt.VerticalStack_TN_CM5M$lambda$2$lambda$0(h.k(..));
        p5.e0(431520218);
        p5.f(Dimension$Vertical.getDistribution(..));
        if (if-ne(p3, 256)) goto L_13d;
      L_13d:
      L_13e:
        p5.f(VerticalStackKt.VerticalStack_TN_CM5M$lambda$2$lambda$0(..));
        p5.Q();
        if (if-nez(0)) goto L_152;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_14f;
      L_14f:
      L_152:
        p1.getDistribution();
        p0.getHeight();
        new VerticalStackScopeImpl(Dimension$Vertical.getDistribution(..), p2, i13.E(..), Size.getHeight(..), 0);
        VerticalStackKt.VerticalStack_TN_CM5M$lambda$2$lambda$0(h.k(..));
        Function1.invoke(new VerticalStackScopeImpl(..));
        p5.o0(new VerticalStackScopeImpl(..));
      L_16d:
        p5.q(0);
        new VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1(new VerticalStackScopeImpl(..), p1, i13.E(..));
        i13.E(-535287235, new VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1(..), p5);
        i13.E(..).invoke(p5, Integer.valueOf(..));
        new VerticalStackScopeImpl(..).getColumnContent();
        u52.invoke(ColumnScopeInstance.a, p5, Integer.valueOf(..));
        i13.E(..).invoke(p5, Integer.valueOf(..));
        p5.q(1);
      L_190:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1a5;
        new VerticalStackKt$VerticalStack$2(p0, p1, p2, p3, p4, p6, p7);
        d = new VerticalStackKt$VerticalStack$2(..);
      L_1a5:
        return;
    }

    private static final Function1 VerticalStack_TN_CM5M$lambda$2$lambda$0(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackScope
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public abstract class VerticalStackScope {
    public abstract void items(List p0, w52 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackScopeImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class VerticalStackScopeImpl {
    private u52 columnContent;
    private final FlexDistribution distribution;
    private final u52 fillSpaceSpacer;
    private boolean hasAnyItemsWithFillHeight;
    private final SizeConstraint height;
    private final float spacing;

    private VerticalStackScopeImpl(FlexDistribution p0, float p1, u52 p2, SizeConstraint p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        distribution = p0;
        spacing = p1;
        fillSpaceSpacer = p2;
        height = p3;
        ComposableSingletons$VerticalStackKt.getLambda-1$revenuecatui_defaultsRelease();
        columnContent = ComposableSingletons$VerticalStackKt.getLambda-1$revenuecatui_defaultsRelease(..);
        return;
    }

    public VerticalStackScopeImpl(FlexDistribution p0, float p1, u52 p2, SizeConstraint p3, DefaultConstructorMarker p4) {
        new VerticalStackScopeImpl(p0, p1, p2, p3);
        return;
    }

    public static final FlexDistribution access$getDistribution$p(VerticalStackScopeImpl p0) {
        return distribution;
    }

    public static final u52 access$getFillSpaceSpacer$p(VerticalStackScopeImpl p0) {
        return fillSpaceSpacer;
    }

    public static final float access$getSpacing$p(VerticalStackScopeImpl p0) {
        return spacing;
    }

    public final u52 getColumnContent() {
        return columnContent;
    }

    public final boolean getShouldApplyFillSpacers() {
        if (if-nez(height)) goto L_c;
        if (if-nez(hasAnyItemsWithFillHeight)) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    public void items(List p0, w52 p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p0)) goto L_11;
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_11;
      L_11:
        p0.iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getSize();
        ComponentStyle.getSize(..).getHeight();
        Intrinsics.c(Size.getHeight(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_15;
      L_32:
        hasAnyItemsWithFillHeight = 1;
        new VerticalStackScopeImpl$items$2(p0, p1, this);
        new a(1, 552023703, new VerticalStackScopeImpl$items$2(..));
        columnContent = new a(..);
        return;
    }

    public final void setColumnContent(u52 p0) {
        p0.getClass();
        columnContent = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.ComposableSingletons$HorizontalStackKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class ComposableSingletons$HorizontalStackKt {
    public static final ComposableSingletons$HorizontalStackKt INSTANCE;
    public static u52 lambda-1;

    static <clinit>() {
        new ComposableSingletons$HorizontalStackKt();
        INSTANCE = new ComposableSingletons$HorizontalStackKt(..);
        new a(0, -1840009934, ComposableSingletons$HorizontalStackKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        return;
    }

    public ComposableSingletons$HorizontalStackKt() {
        new Object();
        return;
    }

    public final u52 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$HorizontalStackKt.lambda-1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.ComposableSingletons$HorizontalStackKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class ComposableSingletons$HorizontalStackKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$HorizontalStackKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$HorizontalStackKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$HorizontalStackKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$HorizontalStackKt$lambda-1$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$HorizontalStackKt$lambda-1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(this, 16)) goto L_15;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p1.Y();
      L_15:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.ComposableSingletons$VerticalStackKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

public final class ComposableSingletons$VerticalStackKt {
    public static final ComposableSingletons$VerticalStackKt INSTANCE;
    public static u52 lambda-1;

    static <clinit>() {
        new ComposableSingletons$VerticalStackKt();
        INSTANCE = new ComposableSingletons$VerticalStackKt(..);
        new a(0, -988616884, ComposableSingletons$VerticalStackKt$lambda-1$1.INSTANCE);
        lambda-1 = new a(..);
        return;
    }

    public ComposableSingletons$VerticalStackKt() {
        new Object();
        return;
    }

    public final u52 getLambda-1$revenuecatui_defaultsRelease() {
        return ComposableSingletons$VerticalStackKt.lambda-1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.ComposableSingletons$VerticalStackKt$lambda-1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class ComposableSingletons$VerticalStackKt$lambda-1$1 extends Lambda {
    public static final ComposableSingletons$VerticalStackKt$lambda-1$1 INSTANCE;

    static <clinit>() {
        new ComposableSingletons$VerticalStackKt$lambda-1$1();
        INSTANCE = new ComposableSingletons$VerticalStackKt$lambda-1$1(..);
        return;
    }

    public ComposableSingletons$VerticalStackKt$lambda-1$1() {
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        ComposableSingletons$VerticalStackKt$lambda-1$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(rl0 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-ne(this, 16)) goto L_15;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_12;
      L_12:
        p1.Y();
      L_15:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.DistributionProvider$values$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class DistributionProvider$values$1 extends Lambda {
    public static final DistributionProvider$values$1 INSTANCE;

    static <clinit>() {
        new DistributionProvider$values$1();
        INSTANCE = new DistributionProvider$values$1(..);
        return;
    }

    public DistributionProvider$values$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        DistributionProvider$values$1.invoke(p0);
        return DistributionProvider$values$1.invoke(..);
    }

    public final Sequence invoke(FlexDistribution p0) {
        p0.getClass();
        new Dimension$Horizontal(VerticalAlignment.CENTER, p0);
        new Dimension$Vertical(HorizontalAlignment.CENTER, p0);
        yp.r(2);
        return yp.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1 extends Lambda {
    final Dimension$Horizontal $dimension;
    final u52 $fillSpaceSpacer;
    final HorizontalStackScopeImpl $scope;

    public HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1(HorizontalStackScopeImpl p0, Dimension$Horizontal p1, u52 p2) {
        $scope = p0;
        $dimension = p1;
        $fillSpaceSpacer = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        HorizontalStackKt$HorizontalStack$1$edgeSpacerIfNeeded$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $scope.getShouldApplyFillSpacers();
        if (if-eqz(HorizontalStackScopeImpl.getShouldApplyFillSpacers(..))) goto L_40;
        $dimension.getDistribution();
        if (if-eq(Dimension$Horizontal.getDistribution(..), FlexDistribution.SPACE_AROUND)) goto L_2f;
        $dimension.getDistribution();
        if (if-ne(Dimension$Horizontal.getDistribution(..), FlexDistribution.SPACE_EVENLY)) goto L_40;
      L_2f:
        Float.valueOf(1.0f);
        Integer.valueOf(54);
        $fillSpaceSpacer.invoke(Float.valueOf(..), p0, Integer.valueOf(..));
      L_40:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1 extends Lambda {
    final o95 $this_Row;

    public HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1(o95 p0) {
        $this_Row = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p0.floatValue();
        p2.intValue();
        HorizontalStackKt$HorizontalStack$1$fillSpaceSpacer$1.invoke(Number.floatValue(..), p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(float p0, yo0 p1, int p2) {
        if (if-nez(v0)) goto L_11;
        p1.c(p0);
        if (if-eqz(gp0.c(..))) goto L_f;
      L_f:
      L_10:
      L_11:
        if (if-ne(p2, 18)) goto L_25;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_21;
      L_21:
        p1.Y();
        return;
      L_25:
        $this_Row.a(xu3.d, p0);
        nf4.b(p1, o95.a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackKt$HorizontalStack$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class HorizontalStackKt$HorizontalStack$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function1 $content;
    final Dimension$Horizontal $dimension;
    final av3 $modifier;
    final Size $size;
    final float $spacing;

    public HorizontalStackKt$HorizontalStack$2(Size p0, Dimension$Horizontal p1, float p2, av3 p3, Function1 p4, int p5, int p6) {
        $size = p0;
        $dimension = p1;
        $spacing = p2;
        $modifier = p3;
        $content = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        HorizontalStackKt$HorizontalStack$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        HorizontalStackKt.HorizontalStack-TN_CM5M($size, $dimension, $spacing, $modifier, $content, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.HorizontalStackScopeImpl$items$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class HorizontalStackScopeImpl$items$2 extends Lambda {
    final w52 $itemContent;
    final List $items;
    final HorizontalStackScopeImpl this$0;

    public HorizontalStackScopeImpl$items$2(List p0, w52 p1, HorizontalStackScopeImpl p2) {
        $items = p0;
        $itemContent = p1;
        this$0 = p2;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        HorizontalStackScopeImpl$items$2.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v0)) goto L_15;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_13;
      L_13:
      L_14:
      L_15:
        if (if-ne(2, 18)) goto L_29;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_25;
      L_25:
        p1.Y();
        return;
      L_29:
        $items.iterator();
      L_35:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b1;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_ac;
        $items.size();
        if (if-ne(0, List.size(..))) goto L_50;
      L_50:
      L_51:
        Integer.valueOf(0);
        Integer.valueOf(0);
        $itemContent.invoke(p0, Integer.valueOf(..), Iterator.next(..), p1, Integer.valueOf(..));
        p1.e0(-855017838);
        HorizontalStackScopeImpl.access$getDistribution$p(this$0);
        StackComponentViewKt.getUsesAllAvailableSpace(HorizontalStackScopeImpl.access$getDistribution$p(..));
        if (if-eqz(StackComponentViewKt.getUsesAllAvailableSpace(..))) goto L_a5;
        if (if-nez(0)) goto L_a5;
        HorizontalStackScopeImpl.access$getSpacing$p(this$0);
        b.t(xu3.d, HorizontalStackScopeImpl.access$getSpacing$p(..), 0, 2);
        nf4.b(p1, b.t(..));
        this$0.getShouldApplyFillSpacers();
        if (if-eqz(HorizontalStackScopeImpl.getShouldApplyFillSpacers(..))) goto L_a5;
        HorizontalStackScopeImpl.access$getFillSpaceSpacer$p(this$0);
        HorizontalStackScopeImpl.access$getDistribution$p(this$0);
        if (if-ne(HorizontalStackScopeImpl.access$getDistribution$p(..), FlexDistribution.SPACE_AROUND)) goto L_98;
      L_98:
      L_9a:
        Float.valueOf(1.0f);
        Integer.valueOf(0);
        u52.invoke(Float.valueOf(..), p1, Integer.valueOf(..));
      L_a5:
        p1.q(0);
      L_ac:
        b.o();
        throw 0;
      L_b1:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$1 extends Lambda {
    public static final StackComponentState$1 INSTANCE;

    static <clinit>() {
        new StackComponentState$1();
        INSTANCE = new StackComponentState$1(..);
        return;
    }

    public StackComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StackComponentState$1.invoke();
        return StackComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$2 extends Lambda {
    public static final StackComponentState$2 INSTANCE;

    static <clinit>() {
        new StackComponentState$2();
        INSTANCE = new StackComponentState$2(..);
        return;
    }

    public StackComponentState$2() {
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        c.c();
        new PaywallStateStore(c.c(..));
        return new PaywallStateStore(..);
    }

    public Object invoke() {
        StackComponentState$2.invoke();
        return StackComponentState$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$background$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$background$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$background$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BackgroundStyles invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedStackPartial.getBackgroundStyles();
        if (if-nez(PresentedStackPartial.getBackgroundStyles(..))) goto L_f;
      L_f:
        return PresentedStackPartial.getBackgroundStyles(..);
      L_10:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getBackground();
        return StackComponentStyle.getBackground(..);
    }

    public Object invoke() {
        StackComponentState$background$2.invoke();
        return StackComponentState$background$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$badge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$badge$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$badge$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BadgeStyle invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedStackPartial.getBadgeStyle();
        if (if-nez(PresentedStackPartial.getBadgeStyle(..))) goto L_f;
      L_f:
        return PresentedStackPartial.getBadgeStyle(..);
      L_10:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getBadge();
        return StackComponentStyle.getBadge(..);
    }

    public Object invoke() {
        StackComponentState$badge$2.invoke();
        return StackComponentState$badge$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$border$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$border$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$border$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final BorderStyles invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedStackPartial.getBorderStyles();
        if (if-nez(PresentedStackPartial.getBorderStyles(..))) goto L_f;
      L_f:
        return PresentedStackPartial.getBorderStyles(..);
      L_10:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getBorder();
        return StackComponentStyle.getBorder(..);
    }

    public Object invoke() {
        StackComponentState$border$2.invoke();
        return StackComponentState$border$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$dimension$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$dimension$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$dimension$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Dimension invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_16;
        PresentedStackPartial.getPartial(..).getDimension();
        if (if-nez(PartialStackComponent.getDimension(..))) goto L_15;
      L_15:
        return PartialStackComponent.getDimension(..);
      L_16:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getDimension();
        return StackComponentStyle.getDimension(..);
    }

    public Object invoke() {
        StackComponentState$dimension$2.invoke();
        return StackComponentState$dimension$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$margin$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$margin$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$margin$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_1f;
        PresentedStackPartial.getPartial(..).getMargin();
        if (if-eqz(PartialStackComponent.getMargin(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialStackComponent.getMargin(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getMargin();
        return StackComponentStyle.getMargin(..);
    }

    public Object invoke() {
        StackComponentState$margin$2.invoke();
        return StackComponentState$margin$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$padding$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$padding$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$padding$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final cd4 invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_1f;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_1f;
        PresentedStackPartial.getPartial(..).getPadding();
        if (if-eqz(PartialStackComponent.getPadding(..))) goto L_1f;
        PaddingKt.toPaddingValues$default(PartialStackComponent.getPadding(..), 0, 1, 0);
        if (if-nez(PaddingKt.toPaddingValues$default(..))) goto L_1e;
      L_1e:
        return PaddingKt.toPaddingValues$default(..);
      L_1f:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getPadding();
        return StackComponentStyle.getPadding(..);
    }

    public Object invoke() {
        StackComponentState$padding$2.invoke();
        return StackComponentState$padding$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$presentedPartial$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$presentedPartial$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedStackPartial invoke() {
        StackComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(StackComponentState.access$getWindowSize(..));
        StackComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getOverrides();
        StackComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        StackComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        StackComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        StackComponentState.access$getStateStoreProvider$p(this$0);
        Function0.invoke();
        new StackComponentState$presentedPartial$2$1(Function0.invoke(..));
        new ConditionContext(0, Function0.invoke(..), new StackComponentState$presentedPartial$2$1(..));
        PresentedPartialKt.buildPresentedPartial(StackComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        StackComponentState$presentedPartial$2.invoke();
        return StackComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$presentedPartial$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$presentedPartial$2$1 extends FunctionReferenceImpl {
    public StackComponentState$presentedPartial$2$1(Object p0) {
        new FunctionReference(1, p0, PaywallStateStore.class, "currentValueOrDefault", "currentValueOrDefault(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", 0);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentState$presentedPartial$2$1.invoke(p0);
        return StackComponentState$presentedPartial$2$1.invoke(..);
    }

    public final d invoke(String p0) {
        p0.getClass();
        receiver.currentValueOrDefault(p0);
        return PaywallStateStore.currentValueOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$scrollOrientation$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$scrollOrientation$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$scrollOrientation$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Orientation invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_22;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_22;
        PresentedStackPartial.getPartial(..).getOverflow();
        if (if-eqz(PartialStackComponent.getOverflow(..))) goto L_22;
        this$0.getDimension();
        OverflowExtensionsKt.toOrientation(PartialStackComponent.getOverflow(..), StackComponentState.getDimension(..));
        if (if-nez(OverflowExtensionsKt.toOrientation(..))) goto L_21;
      L_21:
        return OverflowExtensionsKt.toOrientation(..);
      L_22:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getScrollOrientation();
        return StackComponentStyle.getScrollOrientation(..);
    }

    public Object invoke() {
        StackComponentState$scrollOrientation$2.invoke();
        return StackComponentState$scrollOrientation$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$shadow$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$shadow$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final ShadowStyles invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_10;
        PresentedStackPartial.getShadowStyles();
        if (if-nez(PresentedStackPartial.getShadowStyles(..))) goto L_f;
      L_f:
        return PresentedStackPartial.getShadowStyles(..);
      L_10:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getShadow();
        return StackComponentStyle.getShadow(..);
    }

    public Object invoke() {
        StackComponentState$shadow$2.invoke();
        return StackComponentState$shadow$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$shape$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$shape$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$shape$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Shape invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_16;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_16;
        PresentedStackPartial.getPartial(..).getShape();
        if (if-nez(PartialStackComponent.getShape(..))) goto L_15;
      L_15:
        return PartialStackComponent.getShape(..);
      L_16:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getShape();
        return StackComponentStyle.getShape(..);
    }

    public Object invoke() {
        StackComponentState$shape$2.invoke();
        return StackComponentState$shape$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$size$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$size$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Size invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_14;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_14;
        PresentedStackPartial.getPartial(..).getSize();
        if (if-nez(PartialStackComponent.getSize(..))) goto L_1e;
      L_14:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getSize();
      L_1e:
        this$0.getMargin();
        StackComponentState.access$getLayoutDirection(this$0);
        StackComponentState.access$adjustForMargin(this$0, StackComponentStyle.getSize(..), StackComponentState.getMargin(..), StackComponentState.access$getLayoutDirection(..));
        return StackComponentState.access$adjustForMargin(..);
    }

    public Object invoke() {
        StackComponentState$size$2.invoke();
        return StackComponentState$size$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$spacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$spacing$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$spacing$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StackComponentState$spacing$2.invoke-D9Ej5fM();
        bf1.b(StackComponentState$spacing$2.invoke-D9Ej5fM(..));
        return bf1.b(..);
    }

    public final float invoke-D9Ej5fM() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_19;
        PresentedStackPartial.getPartial(..).getSpacing();
        if (if-eqz(PartialStackComponent.getSpacing(..))) goto L_19;
        PartialStackComponent.getSpacing(..).floatValue();
        return Float.floatValue(..);
      L_19:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getSpacing-D9Ej5fM();
        return StackComponentStyle.getSpacing-D9Ej5fM(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentState$visible$2 extends Lambda {
    final StackComponentState this$0;

    public StackComponentState$visible$2(StackComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        StackComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(StackComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedStackPartial.getPartial();
        if (if-eqz(PresentedStackPartial.getPartial(..))) goto L_19;
        PresentedStackPartial.getPartial(..).getVisible();
        if (if-eqz(PartialStackComponent.getVisible(..))) goto L_19;
        PartialStackComponent.getVisible(..).booleanValue();
      L_19:
        StackComponentState.access$getStyle$p(this$0);
        StackComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(StackComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        StackComponentState$visible$2.invoke();
        return StackComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt$rememberUpdatedStackComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentStateKt$rememberUpdatedStackComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public StackComponentStateKt$rememberUpdatedStackComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        StackComponentStateKt$rememberUpdatedStackComponentState$1$1.invoke();
        return StackComponentStateKt$rememberUpdatedStackComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt$rememberUpdatedStackComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentStateKt$rememberUpdatedStackComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public StackComponentStateKt$rememberUpdatedStackComponentState$2$1(PaywallState$Loaded$Components p0) {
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
        StackComponentStateKt$rememberUpdatedStackComponentState$2$1.invoke();
        return StackComponentStateKt$rememberUpdatedStackComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt$rememberUpdatedStackComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentStateKt$rememberUpdatedStackComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public StackComponentStateKt$rememberUpdatedStackComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        StackComponentStateKt$rememberUpdatedStackComponentState$3$1.invoke();
        return StackComponentStateKt$rememberUpdatedStackComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt$rememberUpdatedStackComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentStateKt$rememberUpdatedStackComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public StackComponentStateKt$rememberUpdatedStackComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StackComponentStateKt$rememberUpdatedStackComponentState$4$1.invoke();
        return StackComponentStateKt$rememberUpdatedStackComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentStateKt$rememberUpdatedStackComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentStateKt$rememberUpdatedStackComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public StackComponentStateKt$rememberUpdatedStackComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        $paywallState.getStateStore();
        return PaywallState$Loaded$Components.getStateStore(..);
    }

    public Object invoke() {
        StackComponentStateKt$rememberUpdatedStackComponentState$5$1.invoke();
        return StackComponentStateKt$rememberUpdatedStackComponentState$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$1 extends Lambda {
    final av3 $innerShapeModifier;
    final av3 $modifier;
    final nt6 $safeDrawingInsets;
    final v52 $stack;
    final StackComponentState $stackState;

    public StackComponentViewKt$MainStackComponent$1(v52 p0, av3 p1, av3 p2, StackComponentState p3, nt6 p4) {
        $stack = p0;
        $modifier = p1;
        $innerShapeModifier = p2;
        $stackState = p3;
        $safeDrawingInsets = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$MainStackComponent$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $stackState.getApplyBottomWindowInsets();
        p0.e0(-957615809);
        p0.f($safeDrawingInsets);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_39;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_41;
      L_39:
        new StackComponentViewKt$MainStackComponent$1$1$1($safeDrawingInsets);
        p0.o0(new StackComponentViewKt$MainStackComponent$1$1$1(..));
      L_41:
        p0.q(0);
        ModifierExtensionsKt.conditional($innerShapeModifier, StackComponentState.getApplyBottomWindowInsets(..), new StackComponentViewKt$MainStackComponent$1$1$1(..));
        $stackState.getApplyHorizontalWindowInsets();
        p0.e0(-957609309);
        p0.f($safeDrawingInsets);
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_67;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6f;
      L_67:
        new StackComponentViewKt$MainStackComponent$1$2$1($safeDrawingInsets);
        p0.o0(new StackComponentViewKt$MainStackComponent$1$2$1(..));
      L_6f:
        p0.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), StackComponentState.getApplyHorizontalWindowInsets(..), new StackComponentViewKt$MainStackComponent$1$2$1(..));
        Integer.valueOf(384);
        $stack.invoke($modifier, ModifierExtensionsKt.conditional(..), p0, Integer.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$1$1$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$1$1$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 32);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$1$1$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$1$2$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$1$2$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, ba4.e);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$1$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$1$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$2$1$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$2$1$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 32);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$2$1$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$2$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$2$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$2$2$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$2$2$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, ba4.e);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$2$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$2$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$3$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$3$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 32);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$3$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$4$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$4$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, ba4.e);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$4$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$4$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$5$1 extends Lambda {
    final av3 $innerShapeModifier;
    final av3 $modifier;
    final v52 $stack;

    public StackComponentViewKt$MainStackComponent$5$1(v52 p0, av3 p1, av3 p2) {
        $stack = p0;
        $modifier = p1;
        $innerShapeModifier = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$MainStackComponent$5$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        Integer.valueOf(384);
        $stack.invoke($modifier, $innerShapeModifier, p0, Integer.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$5$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$5$2 extends SuspendLambda {
    int label;

    public StackComponentViewKt$MainStackComponent$5$2(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$MainStackComponent$5$2(p1);
        return new StackComponentViewKt$MainStackComponent$5$2(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$MainStackComponent$5$2.create(p0, p1);
        StackComponentViewKt$MainStackComponent$5$2.invokeSuspend(Unit.a);
        return StackComponentViewKt$MainStackComponent$5$2.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$MainStackComponent$5$2.invoke(p0, p1);
        return StackComponentViewKt$MainStackComponent$5$2.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$6$1 extends Lambda {
    final av3 $borderModifier;
    final av3 $innerShapeModifier;
    final av3 $modifier;
    final v52 $stack;

    public StackComponentViewKt$MainStackComponent$6$1(v52 p0, av3 p1, av3 p2, av3 p3) {
        $stack = p0;
        $modifier = p1;
        $borderModifier = p2;
        $innerShapeModifier = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$MainStackComponent$6$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $borderModifier.then($innerShapeModifier);
        Integer.valueOf(384);
        $stack.invoke($modifier, av3.then(..), p0, Integer.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$7
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$7 extends Lambda {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final BadgeStyle $nestedBadge;
    final Function0 $onStackClick;
    final u52 $overlay;
    final boolean $shouldApplyShadow;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$7(StackComponentState p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3, float p4, av3 p5, Function0 p6, boolean p7, ay3 p8, BadgeStyle p9, boolean p10, u52 p11, int p12, int p13, int p14) {
        $stackState = p0;
        $state = p1;
        $clickHandler = p2;
        $componentInteractionTracker = p3;
        $contentAlpha = p4;
        $modifier = p5;
        $onStackClick = p6;
        $enabled = p7;
        $interactionSource = p8;
        $nestedBadge = p9;
        $shouldApplyShadow = p10;
        $overlay = p11;
        $$changed = p12;
        $$changed1 = p13;
        $$default = p14;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$MainStackComponent$7.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ec4.S($$changed1);
        StackComponentViewKt.access$MainStackComponent($stackState, $state, $clickHandler, $componentInteractionTracker, $contentAlpha, $modifier, $onStackClick, $enabled, $interactionSource, $nestedBadge, $shouldApplyShadow, $overlay, p0, ec4.S(..), ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$borderModifier$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$borderModifier$1$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public StackComponentViewKt$MainStackComponent$borderModifier$1$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        StackComponentViewKt.access$MainStackComponent$lambda$11($composeShape$delegate);
        BorderKt.border(p0, p1, StackComponentViewKt.access$MainStackComponent$lambda$11(..));
        p1.getWidth-D9Ej5fM();
        qa7.Q(BorderKt.border(..), BorderStyle.getWidth-D9Ej5fM(..));
        return qa7.Q(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$MainStackComponent$borderModifier$1$1.invoke(p0, p1);
        return StackComponentViewKt$MainStackComponent$borderModifier$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$composeShape$2$1 extends Lambda {
    final StackComponentState $stackState;

    public StackComponentViewKt$MainStackComponent$composeShape$2$1(StackComponentState p0) {
        $stackState = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $stackState.getShape();
        ShapeKt.toShape(StackComponentState.getShape(..));
        return ShapeKt.toShape(..);
    }

    public Object invoke() {
        StackComponentViewKt$MainStackComponent$composeShape$2$1.invoke();
        return StackComponentViewKt$MainStackComponent$composeShape$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        StackComponentViewKt.access$MainStackComponent$lambda$11($composeShape$delegate);
        ShadowKt.shadow(p0, p1, StackComponentViewKt.access$MainStackComponent$lambda$11(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1.invoke(p0, p1);
        return StackComponentViewKt$MainStackComponent$outerShapeModifier$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2 extends Lambda {
    final zt5 $composeShape$delegate;

    public StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BackgroundStyle p1) {
        p0.getClass();
        p1.getClass();
        StackComponentViewKt.access$MainStackComponent$lambda$11($composeShape$delegate);
        BackgroundKt.background(p0, p1, StackComponentViewKt.access$MainStackComponent$lambda$11(..));
        return BackgroundKt.background(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2.invoke(p0, p1);
        return StackComponentViewKt$MainStackComponent$outerShapeModifier$1$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final nt6 $safeDrawingInsets;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$stack$1(StackComponentState p0, nt6 p1, float p2, PaywallState$Loaded$Components p3, Function2 p4, PaywallComponentInteractionTracker p5) {
        $stackState = p0;
        $safeDrawingInsets = p1;
        $contentAlpha = p2;
        $state = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        new Lambda(4);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3) {
        p3.intValue();
        StackComponentViewKt$MainStackComponent$stack$1.invoke(p0, p1, p2, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(av3 p0, av3 p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        if (if-nez(v2)) goto L_20;
        p2.f(p0);
        if (if-eqz(gp0.f(..))) goto L_1c;
      L_1c:
      L_1d:
      L_20:
      L_22:
        if (if-nez(v3)) goto L_36;
        p2.f(p1);
        if (if-eqz(gp0.f(..))) goto L_33;
      L_33:
      L_35:
      L_36:
        if (if-ne(p3, 146)) goto L_4b;
        p2.F();
        if (if-nez(gp0.F(..))) goto L_47;
      L_47:
        p2.Y();
        return;
      L_4b:
        $stackState.getScrollOrientation();
        p2.e0(-957953601);
        if (if-nez(StackComponentState.getScrollOrientation(..))) goto L_60;
      L_5e:
      L_60:
        u26.P(p2);
      L_65:
        p2.q(0);
        $stackState.getChildren();
        StackComponentState.getChildren(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_99;
        p2.e0(368497433);
        $stackState.getSize();
        SizeKt.size$default(p0, StackComponentState.getSize(..), 0, 0, 6, 0);
        SizeKt.size$default(..).then(p1);
        x40.a(av3.then(..), p2, 0);
        p2.q(0);
        return;
      L_99:
        p2.e0(368906075);
        $stackState.getDimension();
        if (if-eqz(0)) goto L_1be;
        p2.e0(368839084);
        $stackState.getChildren();
        if (if-eqz(StackComponentState.getChildren(..))) goto L_c1;
        StackComponentState.getChildren(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_c1;
      L_bf:
      L_c1:
        StackComponentState.getChildren(..).iterator();
      L_c5:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_bf;
        Iterable.iterator(..).next();
        Iterator.next(..).getSize();
        ComponentStyle.getSize(..).getWidth();
        Intrinsics.c(Size.getWidth(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_c5;
      L_e2:
        p2.e0(-957922940);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_f7;
        h.g(Boolean.FALSE);
        p2.o0(h.g(..));
      L_f7:
        p2.q(0);
        $stackState.getSize();
        $stackState.getSpacing-D9Ej5fM();
        $stackState.getSize();
        StackComponentState.getDimension(..).getAlignment();
        AlignmentKt.toAlignment(Dimension$Horizontal.getAlignment(..));
        SizeKt.size$default(p0, StackComponentState.getSize(..), 0, AlignmentKt.toAlignment(..), 2, 0);
        $stackState.getScrollOrientation();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), 0, StackComponentState.getScrollOrientation(..), StackComponentViewKt$MainStackComponent$stack$1$1.INSTANCE);
        av3.then(p1);
        p2.e0(-957900815);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_148;
        new StackComponentViewKt$MainStackComponent$stack$1$2$1(h.g(..));
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$2$1(..));
      L_148:
        p2.q(0);
        ModifierExtensionsKt.conditional(av3.then(..), 1, new StackComponentViewKt$MainStackComponent$stack$1$2$1(..));
        p2.e0(-957894527);
        p2.f($stackState);
        p2.f($safeDrawingInsets);
        p2.c($contentAlpha);
        p2.f($state);
        p2.h($clickHandler);
        p2.h($componentInteractionTracker);
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_194;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1a9;
      L_194:
        new StackComponentViewKt$MainStackComponent$stack$1$3$1($stackState, h.g(..), $safeDrawingInsets, $contentAlpha, $state, $clickHandler, $componentInteractionTracker);
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$3$1(..));
      L_1a9:
        p2.q(0);
        HorizontalStackKt.HorizontalStack-TN_CM5M(StackComponentState.getSize(..), StackComponentState.getDimension(..), StackComponentState.getSpacing-D9Ej5fM(..), ModifierExtensionsKt.conditional(..), new StackComponentViewKt$MainStackComponent$stack$1$3$1(..), p2, 0, 0);
        p2.q(0);
      L_1be:
        if (if-eqz($safeDrawingInsets)) goto L_2d5;
        p2.e0(371224131);
        $stackState.getChildren();
        if (if-eqz(StackComponentState.getChildren(..))) goto L_1d8;
        StackComponentState.getChildren(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1d8;
      L_1d6:
      L_1d8:
        StackComponentState.getChildren(..).iterator();
      L_1dc:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d6;
        Iterable.iterator(..).next();
        Iterator.next(..).getSize();
        ComponentStyle.getSize(..).getHeight();
        Intrinsics.c(Size.getHeight(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_1dc;
      L_1f9:
        p2.e0(-957851868);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_20e;
        h.g(Boolean.FALSE);
        p2.o0(h.g(..));
      L_20e:
        p2.q(0);
        $stackState.getSize();
        $stackState.getSpacing-D9Ej5fM();
        $stackState.getSize();
        gp0.f(..).getAlignment();
        AlignmentKt.toAlignment(Dimension$Vertical.getAlignment(..));
        SizeKt.size$default(p0, StackComponentState.getSize(..), AlignmentKt.toAlignment(..), 0, 4, 0);
        $stackState.getScrollOrientation();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size$default(..), 0, StackComponentState.getScrollOrientation(..), StackComponentViewKt$MainStackComponent$stack$1$4.INSTANCE);
        av3.then(new StackComponentViewKt$MainStackComponent$stack$1$3$1(..));
        p2.e0(-957829710);
        p2.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_25f;
        new StackComponentViewKt$MainStackComponent$stack$1$5$1(h.g(..));
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$5$1(..));
      L_25f:
        p2.q(0);
        ModifierExtensionsKt.conditional(av3.then(..), 1, new StackComponentViewKt$MainStackComponent$stack$1$5$1(..));
        p2.e0(-957823046);
        p2.f($stackState);
        p2.f($safeDrawingInsets);
        p2.c($contentAlpha);
        p2.f($state);
        p2.h($clickHandler);
        p2.h($componentInteractionTracker);
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_2ab;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_2c0;
      L_2ab:
        new StackComponentViewKt$MainStackComponent$stack$1$6$1($stackState, h.g(..), $safeDrawingInsets, $contentAlpha, $state, $clickHandler, $componentInteractionTracker);
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$6$1(..));
      L_2c0:
        p2.q(0);
        VerticalStackKt.VerticalStack-TN_CM5M(StackComponentState.getSize(..), gp0.f(..), StackComponentState.getSpacing-D9Ej5fM(..), ModifierExtensionsKt.conditional(..), new StackComponentViewKt$MainStackComponent$stack$1$6$1(..), p2, 0, 0);
        p2.q(0);
      L_2d5:
        if (if-eqz(StackComponentState.getSize(..))) goto L_446;
        p2.e0(373775679);
        p2.e0(-957767010);
        $stackState.getApplyTopWindowInsets();
        if (if-eqz(StackComponentState.getApplyTopWindowInsets(..))) goto L_307;
        $stackState.getIgnoreHeaderHeight();
        if (if-nez(StackComponentState.getIgnoreHeaderHeight(..))) goto L_307;
        p2.j(m.h);
        $safeDrawingInsets.a(gp0.j(..));
      L_307:
      L_308:
        p2.q(0);
        $stackState.getSize();
        gp0.f(..).getAlignment();
        AlignmentKt.toHorizontalAlignmentOrNull(Dimension$ZLayer.getAlignment(..));
        gp0.f(..).getAlignment();
        AlignmentKt.toVerticalAlignmentOrNull(Dimension$ZLayer.getAlignment(..));
        SizeKt.size(p0, StackComponentState.getSize(..), AlignmentKt.toHorizontalAlignmentOrNull(..), AlignmentKt.toVerticalAlignmentOrNull(..));
        $stackState.getScrollOrientation();
        ModifierExtensionsKt.applyIfNotNull(SizeKt.size(..), 0, StackComponentState.getScrollOrientation(..), StackComponentViewKt$MainStackComponent$stack$1$7.INSTANCE);
        av3.then(new StackComponentViewKt$MainStackComponent$stack$1$6$1(..));
        gp0.f(..).getAlignment();
        AlignmentKt.toAlignment(Dimension$ZLayer.getAlignment(..));
        x40.d(AlignmentKt.toAlignment(..), 0);
        np3.F(p2);
        p2.l();
        b.d(p2, av3.then(..));
        Object.getClass();
        p2.i0();
        if (if-eqz(S)) goto L_36d;
        p2.k(d.b);
      L_36d:
        p2.r0();
      L_370:
        ha4.z(p2, x40.d(..), d.g);
        ha4.z(p2, gp0.l(..), d.f);
        if (if-nez(S)) goto L_38e;
        p2.Q();
        Integer.valueOf(np3.F(..));
        Intrinsics.c(gp0.Q(..), Integer.valueOf(..));
        if (if-nez(Intrinsics.c(..))) goto L_391;
      L_38e:
        g.s(np3.F(..), p2, np3.F(..), d.j);
      L_391:
        ha4.z(p2, b.d(..), d.d);
        p2.e0(1798223283);
        $stackState.getChildren();
        StackComponentState.getChildren(..).iterator();
      L_3a4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43b;
        Iterable.iterator(..).next();
        $stackState.getApplyTopWindowInsets();
        if (if-eqz(StackComponentState.getApplyTopWindowInsets(..))) goto L_3be;
        StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(Iterator.next(..));
        if (if-nez(StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(..))) goto L_3be;
      L_3be:
      L_3bf:
        if (if-eqz(0)) goto L_3c9;
        $stackState.getIgnoreHeaderHeight();
        if (if-nez(StackComponentState.getIgnoreHeaderHeight(..))) goto L_3c9;
      L_3c9:
      L_3ca:
        p2.e0(194119182);
        p2.f($state);
        p2.d(0);
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_3e1;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3e9;
      L_3e1:
        new StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1($state, 0);
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1(..));
      L_3e9:
        p2.q(0);
        ModifierExtensionsKt.conditional(xu3.d, 0, new StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1(..));
        if (if-eqz(0)) goto L_3fe;
        $stackState.getIgnoreHeaderHeight();
        if (if-eqz(StackComponentState.getIgnoreHeaderHeight(..))) goto L_3fe;
      L_3fe:
      L_3ff:
        p2.e0(194134834);
        p2.f($safeDrawingInsets);
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_411;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_419;
      L_411:
        new StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1($safeDrawingInsets);
        p2.o0(new StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1(..));
      L_419:
        p2.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), 0, new StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1(..));
        zx6.g(ModifierExtensionsKt.conditional(..), $contentAlpha);
        ComponentViewKt.ComponentView(Iterator.next(..), $state, $clickHandler, zx6.g(..), $componentInteractionTracker, p2, 0, 0);
      L_43b:
        p2.q(0);
        p2.q(1);
        p2.q(0);
      L_446:
        p2.e0(376404448);
        p2.q(0);
      L_44f:
        p2.q(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$1 extends Lambda {
    public static final StackComponentViewKt$MainStackComponent$stack$1$1 INSTANCE;

    static <clinit>() {
        new StackComponentViewKt$MainStackComponent$stack$1$1();
        INSTANCE = new StackComponentViewKt$MainStackComponent$stack$1$1(..);
        return;
    }

    public StackComponentViewKt$MainStackComponent$stack$1$1() {
        new Lambda(3);
        return;
    }

    public final av3 invoke(av3 p0, yd5 p1, Orientation p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        ScrollableKt.scrollable(p0, p1, p2);
        return ScrollableKt.scrollable(..);
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        StackComponentViewKt$MainStackComponent$stack$1$1.invoke(p0, p1, p2);
        return StackComponentViewKt$MainStackComponent$stack$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$2$1 extends Lambda {
    final uy3 $mainAxisUnbounded;

    public StackComponentViewKt$MainStackComponent$stack$1$2$1(uy3 p0) {
        $mainAxisUnbounded = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        ModifierExtensionsKt.trackMainAxisUnbounded(p0, 1, $mainAxisUnbounded);
        return ModifierExtensionsKt.trackMainAxisUnbounded(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$3$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final uy3 $mainAxisUnbounded;
    final nt6 $safeDrawingInsets;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$stack$1$3$1(StackComponentState p0, uy3 p1, nt6 p2, float p3, PaywallState$Loaded$Components p4, Function2 p5, PaywallComponentInteractionTracker p6) {
        $stackState = p0;
        $mainAxisUnbounded = p1;
        $safeDrawingInsets = p2;
        $contentAlpha = p3;
        $state = p4;
        $clickHandler = p5;
        $componentInteractionTracker = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$3$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(HorizontalStackScope p0) {
        p0.getClass();
        $stackState.getChildren();
        new StackComponentViewKt$MainStackComponent$stack$1$3$1$1($mainAxisUnbounded, $stackState, $safeDrawingInsets, $contentAlpha, $state, $clickHandler, $componentInteractionTracker);
        new a(1, 1874260288, new StackComponentViewKt$MainStackComponent$stack$1$3$1$1(..));
        p0.items(StackComponentState.getChildren(..), new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$3$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$3$1$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final uy3 $mainAxisUnbounded;
    final nt6 $safeDrawingInsets;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$stack$1$3$1$1(uy3 p0, StackComponentState p1, nt6 p2, float p3, PaywallState$Loaded$Components p4, Function2 p5, PaywallComponentInteractionTracker p6) {
        $mainAxisUnbounded = p0;
        $stackState = p1;
        $safeDrawingInsets = p2;
        $contentAlpha = p3;
        $state = p4;
        $clickHandler = p5;
        $componentInteractionTracker = p6;
        new Lambda(5);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3, Object p4) {
        p1.intValue();
        p4.intValue();
        StackComponentViewKt$MainStackComponent$stack$1$3$1$1.invoke(p0, Number.intValue(..), p2, p3, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(o95 p0, int p1, ComponentStyle p2, yo0 p3, int p4) {
        p0.getClass();
        p2.getClass();
        if (if-nez(v0)) goto L_19;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_16;
      L_16:
      L_17:
      L_19:
      L_1a:
        if (if-nez(p1)) goto L_2d;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_2a;
      L_2a:
      L_2c:
      L_2d:
        if (if-ne(128, 1154)) goto L_41;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_3d;
      L_3d:
        p3.Y();
        return;
      L_41:
        p2.getSize();
        ComponentStyle.getSize(..).getWidth();
        Intrinsics.c(Size.getWidth(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_63;
        $mainAxisUnbounded.getValue();
        zt5.getValue(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_63;
      L_63:
      L_64:
        p3.e0(-1700346526);
        if (if-ne(-1700346526, 4)) goto L_73;
      L_73:
      L_74:
        p3.Q();
        if (if-nez(0)) goto L_7e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_86;
      L_7e:
        new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1(p0);
        p3.o0(new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1(..));
      L_86:
        p3.q(0);
        ModifierExtensionsKt.conditional(xu3.d, 0, new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1(..));
        $stackState.getApplyTopWindowInsets();
        if (if-eqz(StackComponentState.getApplyTopWindowInsets(..))) goto L_a0;
        StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(p2);
        if (if-nez(StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(..))) goto L_a0;
      L_a0:
      L_a1:
        p3.e0(-1700336911);
        p3.f($safeDrawingInsets);
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_b7;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bf;
      L_b7:
        new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1($safeDrawingInsets);
        p3.o0(new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1(..));
      L_bf:
        p3.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), 0, new StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1(..));
        zx6.g(ModifierExtensionsKt.conditional(..), $contentAlpha);
        ComponentViewKt.ComponentView(p2, $state, $clickHandler, zx6.g(..), $componentInteractionTracker, p3, v8, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1 extends Lambda {
    final o95 $this_items;

    public StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1(o95 p0) {
        $this_items = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        $this_items.a(xu3.d, 1.0f);
        return o95.a(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$3$1$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 16);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$3$1$1$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$4 extends Lambda {
    public static final StackComponentViewKt$MainStackComponent$stack$1$4 INSTANCE;

    static <clinit>() {
        new StackComponentViewKt$MainStackComponent$stack$1$4();
        INSTANCE = new StackComponentViewKt$MainStackComponent$stack$1$4(..);
        return;
    }

    public StackComponentViewKt$MainStackComponent$stack$1$4() {
        new Lambda(3);
        return;
    }

    public final av3 invoke(av3 p0, yd5 p1, Orientation p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        ScrollableKt.scrollable(p0, p1, p2);
        return ScrollableKt.scrollable(..);
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        StackComponentViewKt$MainStackComponent$stack$1$4.invoke(p0, p1, p2);
        return StackComponentViewKt$MainStackComponent$stack$1$4.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$5$1 extends Lambda {
    final uy3 $mainAxisUnbounded;

    public StackComponentViewKt$MainStackComponent$stack$1$5$1(uy3 p0) {
        $mainAxisUnbounded = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        ModifierExtensionsKt.trackMainAxisUnbounded(p0, 0, $mainAxisUnbounded);
        return ModifierExtensionsKt.trackMainAxisUnbounded(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$5$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$6$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final uy3 $mainAxisUnbounded;
    final nt6 $safeDrawingInsets;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$stack$1$6$1(StackComponentState p0, uy3 p1, nt6 p2, float p3, PaywallState$Loaded$Components p4, Function2 p5, PaywallComponentInteractionTracker p6) {
        $stackState = p0;
        $mainAxisUnbounded = p1;
        $safeDrawingInsets = p2;
        $contentAlpha = p3;
        $state = p4;
        $clickHandler = p5;
        $componentInteractionTracker = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$6$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(VerticalStackScope p0) {
        p0.getClass();
        $stackState.getChildren();
        new StackComponentViewKt$MainStackComponent$stack$1$6$1$1($mainAxisUnbounded, $stackState, $safeDrawingInsets, $contentAlpha, $state, $clickHandler, $componentInteractionTracker);
        new a(1, -21646243, new StackComponentViewKt$MainStackComponent$stack$1$6$1$1(..));
        p0.items(StackComponentState.getChildren(..), new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$6$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$6$1$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final uy3 $mainAxisUnbounded;
    final nt6 $safeDrawingInsets;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$MainStackComponent$stack$1$6$1$1(uy3 p0, StackComponentState p1, nt6 p2, float p3, PaywallState$Loaded$Components p4, Function2 p5, PaywallComponentInteractionTracker p6) {
        $mainAxisUnbounded = p0;
        $stackState = p1;
        $safeDrawingInsets = p2;
        $contentAlpha = p3;
        $state = p4;
        $clickHandler = p5;
        $componentInteractionTracker = p6;
        new Lambda(5);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2, Object p3, Object p4) {
        p1.intValue();
        p4.intValue();
        StackComponentViewKt$MainStackComponent$stack$1$6$1$1.invoke(p0, Number.intValue(..), p2, p3, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(rl0 p0, int p1, ComponentStyle p2, yo0 p3, int p4) {
        p0.getClass();
        p2.getClass();
        if (if-nez(v2)) goto L_1c;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_19;
      L_19:
      L_1a:
      L_1c:
      L_1d:
        if (if-nez(v4)) goto L_31;
        p3.d(p1);
        if (if-eqz(gp0.d(..))) goto L_2e;
      L_2e:
      L_30:
      L_31:
        if (if-nez(p4)) goto L_45;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_42;
      L_42:
      L_44:
      L_45:
        if (if-ne(128, 1170)) goto L_5a;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_56;
      L_56:
        p3.Y();
        return;
      L_5a:
        p2.getSize();
        ComponentStyle.getSize(..).getHeight();
        Intrinsics.c(Size.getHeight(..), SizeConstraint$Fill.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_7c;
        $mainAxisUnbounded.getValue();
        zt5.getValue(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_7c;
      L_7c:
      L_7d:
        p3.e0(-1700275230);
        if (if-ne(-1700275230, 4)) goto L_8d;
      L_8d:
      L_8e:
        p3.Q();
        if (if-nez(0)) goto L_98;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a0;
      L_98:
        new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1(p0);
        p3.o0(new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1(..));
      L_a0:
        p3.q(0);
        ModifierExtensionsKt.conditional(xu3.d, 0, new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1(..));
        $stackState.getApplyTopWindowInsets();
        if (if-eqz(StackComponentState.getApplyTopWindowInsets(..))) goto L_bc;
        if (if-nez(p1)) goto L_bc;
        StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(p2);
        if (if-nez(StackComponentViewKt.access$getShouldIgnoreTopWindowInsets(..))) goto L_bc;
      L_bc:
      L_bd:
        p3.e0(-1700254735);
        p3.f($safeDrawingInsets);
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_d3;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_db;
      L_d3:
        new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1($safeDrawingInsets);
        p3.o0(new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1(..));
      L_db:
        p3.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), 0, new StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1(..));
        zx6.g(ModifierExtensionsKt.conditional(..), $contentAlpha);
        ComponentViewKt.ComponentView(p2, $state, $clickHandler, zx6.g(..), $componentInteractionTracker, p3, v10, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1 extends Lambda {
    final rl0 $this_items;

    public StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1(rl0 p0) {
        $this_items = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        rl0.a($this_items, xu3.d, 1.0f);
        return rl0.a(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$6$1$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 16);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$6$1$1$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$7
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$7 extends Lambda {
    public static final StackComponentViewKt$MainStackComponent$stack$1$7 INSTANCE;

    static <clinit>() {
        new StackComponentViewKt$MainStackComponent$stack$1$7();
        INSTANCE = new StackComponentViewKt$MainStackComponent$stack$1$7(..);
        return;
    }

    public StackComponentViewKt$MainStackComponent$stack$1$7() {
        new Lambda(3);
        return;
    }

    public final av3 invoke(av3 p0, yd5 p1, Orientation p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        ScrollableKt.scrollable(p0, p1, p2);
        return ScrollableKt.scrollable(..);
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        StackComponentViewKt$MainStackComponent$stack$1$7.invoke(p0, p1, p2);
        return StackComponentViewKt$MainStackComponent$stack$1$7.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1 extends Lambda {
    final PaywallState$Loaded$Components $state;
    final int $topInsetPx;

    public StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1(PaywallState$Loaded$Components p0, int p1) {
        $state = p0;
        $topInsetPx = p1;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        StackComponentViewKt.access$headerOrInsetsTopPadding(p0, $state, $topInsetPx);
        return StackComponentViewKt.access$headerOrInsetsTopPadding(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$8$1$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1 extends Lambda {
    final nt6 $safeDrawingInsets;

    public StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1(nt6 p0) {
        $safeDrawingInsets = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        qa7.O($safeDrawingInsets, 16);
        ra7.Y(p0, qa7.O(..));
        return ra7.Y(..);
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1.invoke(p0);
        return StackComponentViewKt$MainStackComponent$stack$1$8$1$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$OverlaidBadge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$OverlaidBadge$1$1 extends Lambda {
    final TwoDimensionalAlignment $alignment;
    final Float $mainStackBorderWidthPx;

    public StackComponentViewKt$OverlaidBadge$1$1(TwoDimensionalAlignment p0, Float p1) {
        $alignment = p0;
        $mainStackBorderWidthPx = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        StackComponentViewKt$OverlaidBadge$1$1.invoke-3p2s80s(p0, p1, a, v1);
        return StackComponentViewKt$OverlaidBadge$1$1.invoke-3p2s80s(..);
    }

    public final rn3 invoke-3p2s80s(sn3 p0, nn3 p1, long p2) {
        p0.getClass();
        p1.getClass();
        p1.P(p2, v6);
        new StackComponentViewKt$OverlaidBadge$1$1$1(nn3.P(..), $alignment, $mainStackBorderWidthPx);
        sn3.j0(p0, d, e, new StackComponentViewKt$OverlaidBadge$1$1$1(..));
        return sn3.j0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$OverlaidBadge$1$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$OverlaidBadge$1$1$1 extends Lambda {
    final TwoDimensionalAlignment $alignment;
    final Float $mainStackBorderWidthPx;
    final xk4 $placeable;

    public StackComponentViewKt$OverlaidBadge$1$1$1(xk4 p0, TwoDimensionalAlignment p1, Float p2) {
        $placeable = p0;
        $alignment = p1;
        $mainStackBorderWidthPx = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$OverlaidBadge$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        p0.getClass();
        if (if-eqz($mainStackBorderWidthPx)) goto L_12;
        $mainStackBorderWidthPx.floatValue();
      L_12:
      L_13:
        StackComponentViewKt.access$getOverlaidBadgeOffsetY(e, $alignment, 0);
        h.q(p0, $placeable, 0, StackComponentViewKt.access$getOverlaidBadgeOffsetY(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$OverlaidBadge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$OverlaidBadge$2 extends SuspendLambda {
    int label;

    public StackComponentViewKt$OverlaidBadge$2(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$OverlaidBadge$2(p1);
        return new StackComponentViewKt$OverlaidBadge$2(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$OverlaidBadge$2.create(p0, p1);
        StackComponentViewKt$OverlaidBadge$2.invokeSuspend(Unit.a);
        return StackComponentViewKt$OverlaidBadge$2.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$OverlaidBadge$2.invoke(p0, p1);
        return StackComponentViewKt$OverlaidBadge$2.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$OverlaidBadge$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$OverlaidBadge$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final TwoDimensionalAlignment $alignment;
    final StackComponentStyle $badgeStack;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final Float $mainStackBorderWidthPx;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final a50 $this_OverlaidBadge;

    public StackComponentViewKt$OverlaidBadge$3(a50 p0, StackComponentStyle p1, PaywallState$Loaded$Components p2, PaywallComponentInteractionTracker p3, TwoDimensionalAlignment p4, Float p5, av3 p6, int p7, int p8) {
        $this_OverlaidBadge = p0;
        $badgeStack = p1;
        $state = p2;
        $componentInteractionTracker = p3;
        $alignment = p4;
        $mainStackBorderWidthPx = p5;
        $modifier = p6;
        $$changed = p7;
        $$default = p8;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$OverlaidBadge$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$OverlaidBadge($this_OverlaidBadge, $badgeStack, $state, $componentInteractionTracker, $alignment, $mainStackBorderWidthPx, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final Function0 $onStackClick;
    final PaywallState$Loaded$Components $state;
    final StackComponentStyle $style;

    public StackComponentViewKt$StackComponentView$2(StackComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, Function0 p4, boolean p5, ay3 p6, float p7, PaywallComponentInteractionTracker p8, int p9, int p10) {
        $style = p0;
        $state = p1;
        $clickHandler = p2;
        $modifier = p3;
        $onStackClick = p4;
        $enabled = p5;
        $interactionSource = p6;
        $contentAlpha = p7;
        $componentInteractionTracker = p8;
        $$changed = p9;
        $$default = p10;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.StackComponentView($style, $state, $clickHandler, $modifier, $onStackClick, $enabled, $interactionSource, $contentAlpha, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final Function0 $onStackClick;
    final PaywallState$Loaded$Components $state;
    final StackComponentStyle $style;

    public StackComponentViewKt$StackComponentView$3(StackComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, Function0 p4, boolean p5, ay3 p6, float p7, PaywallComponentInteractionTracker p8, int p9, int p10) {
        $style = p0;
        $state = p1;
        $clickHandler = p2;
        $modifier = p3;
        $onStackClick = p4;
        $enabled = p5;
        $interactionSource = p6;
        $contentAlpha = p7;
        $componentInteractionTracker = p8;
        $$changed = p9;
        $$default = p10;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.StackComponentView($style, $state, $clickHandler, $modifier, $onStackClick, $enabled, $interactionSource, $contentAlpha, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Children_Extend_Over_Parent$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Children_Extend_Over_Parent(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2 extends Lambda {
    public static final StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2 INSTANCE;

    static <clinit>() {
        new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2();
        INSTANCE = new StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2(..);
        return;
    }

    public StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Clickable_With_Overflowing_Child_Shadow(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_ContentAlpha$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_ContentAlpha$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_ContentAlpha(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Distribution_SpaceAround_With_Fill_Children(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2 extends Lambda {
    final int $$changed;
    final Dimension $dimension;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2(Dimension p0, int p1) {
        $dimension = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Distribution_With_Spacing$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Distribution_With_Spacing($dimension, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2 extends Lambda {
    final int $$changed;
    final Dimension $dimension;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2(Dimension p0, int p1) {
        $dimension = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Distribution_Without_Spacing($dimension, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2 extends Lambda {
    final int $$changed;
    final Dimension $dimension;

    public StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2(Dimension p0, int p1) {
        $dimension = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Distribution_Without_Spacing_Fit_Size($dimension, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_EdgeToEdgeBadge_Caller_Modifier_Applied_Twice(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2 extends Lambda {
    final int $$changed;
    final TwoDimensionalAlignment $alignment;

    public StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2(TwoDimensionalAlignment p0, int p1) {
        $alignment = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_EdgeToEdge_Badge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_EdgeToEdge_Badge($alignment, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Horizontal$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Horizontal$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Horizontal$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Horizontal$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Horizontal$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Horizontal(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_HorizontalChildrenFillWidth$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_HorizontalChildrenFillWidth(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_HorizontalDivider$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_HorizontalDivider(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_NegativePaddingAndMarginClamped$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_NegativePaddingAndMarginClamped(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_NestedBadge_Caller_Modifier_Applied_Twice(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Nested_Badge$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2 extends Lambda {
    final int $$changed;
    final TwoDimensionalAlignment $alignment;

    public StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2(TwoDimensionalAlignment p0, int p1) {
        $alignment = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Nested_Badge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Nested_Badge($alignment, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2 extends Lambda {
    final int $$changed;
    final TwoDimensionalAlignment $alignment;

    public StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2(TwoDimensionalAlignment p0, int p1) {
        $alignment = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Overlay_Badge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Overlay_Badge($alignment, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2 extends Lambda {
    final int $$changed;
    final TwoDimensionalAlignment $alignment;

    public StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2(TwoDimensionalAlignment p0, int p1) {
        $alignment = p0;
        $$changed = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Pill_EdgeToEdge_Badge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Pill_EdgeToEdge_Badge($alignment, p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Scroll_HorizontalStack_HorizontalScroll(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Scroll_VerticalStack_VerticalScroll(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Vertical$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Vertical$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_Vertical$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_Vertical$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_Vertical$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_Vertical$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_Vertical$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_Vertical$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_Vertical$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_Vertical$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_Vertical$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_Vertical$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_Vertical$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_Vertical$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_Vertical(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_VerticalChildrenFillHeight$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_VerticalChildrenFillHeight(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_VerticalDivider$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_VerticalDivider$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_VerticalDivider(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1 extends SuspendLambda {
    int label;

    public StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1(p1);
        return new StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1.create(p0, p1);
        StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1.invokeSuspend(Unit.a);
        return StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackComponentView_Preview_ZLayer$1$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackComponentView_Preview_ZLayer$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackComponentView_Preview_ZLayer$2 extends Lambda {
    final int $$changed;

    public StackComponentViewKt$StackComponentView_Preview_ZLayer$2(int p0) {
        $$changed = p0;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackComponentView_Preview_ZLayer$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        StackComponentViewKt.access$StackComponentView_Preview_ZLayer(p0, ec4.S(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1 extends Lambda {
    final zt5 $composeShape$delegate;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1(zt5 p0) {
        $composeShape$delegate = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ShadowStyle p1) {
        p0.getClass();
        p1.getClass();
        StackComponentViewKt.access$StackWithLongEdgeToEdgeBadge$lambda$5($composeShape$delegate);
        ShadowKt.shadow(p0, p1, StackComponentViewKt.access$StackWithLongEdgeToEdgeBadge$lambda$5(..));
        return ShadowKt.shadow(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1 extends Lambda {
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final Function0 $onStackClick;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;
    final boolean $topBadge;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1(StackComponentState p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3, float p4, Function0 p5, boolean p6, ay3 p7, StackComponentStyle p8, boolean p9) {
        $stackState = p0;
        $state = p1;
        $clickHandler = p2;
        $componentInteractionTracker = p3;
        $contentAlpha = p4;
        $onStackClick = p5;
        $enabled = p6;
        $interactionSource = p7;
        $badgeStack = p8;
        $topBadge = p9;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1.invoke-0kLqBqw(p0, a, v1);
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1.invoke-0kLqBqw(..);
    }

    public final rn3 invoke-0kLqBqw(wx5 p0, long p1) {
        p0.getClass();
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1($stackState, $state, $clickHandler, $componentInteractionTracker, $contentAlpha, $onStackClick, $enabled, $interactionSource);
        new a(1, -486719645, new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1(..));
        p0.f("stack", new a(..));
        CollectionsKt.N(wx5.f(..));
        CollectionsKt.N(..).P(p1, v12);
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1($badgeStack, $state, $clickHandler, $componentInteractionTracker);
        new a(1, 1588772072, new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1(..));
        p0.f("badge", new a(..));
        CollectionsKt.N(wx5.f(..));
        CollectionsKt.N(..).P(p1, v12);
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1($badgeStack, $stackState, $topBadge, nn3.P(..));
        new a(1, -1793203189, new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1(..));
        p0.f("background", new a(..));
        CollectionsKt.N(wx5.f(..));
        if (if-ltz(d)) goto L_81;
      L_81:
      L_82:
        if (if-ltz(e)) goto L_85;
      L_85:
      L_86:
        if (if-nez(0)) goto L_8e;
        nn2.a("width and height must be >= 0");
      L_8e:
        ht0.h(d, d, e, e);
        CollectionsKt.N(..).P(ht0.h(..), 0);
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1(nn3.P(..), $topBadge, nn3.P(..), nn3.P(..));
        sn3.j0(p0, d, e, new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1(..));
        return sn3.j0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1 extends Lambda {
    final xk4 $backgroundPlaceable;
    final xk4 $badgePlaceable;
    final xk4 $stackPlaceable;
    final boolean $topBadge;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1(xk4 p0, boolean p1, xk4 p2, xk4 p3) {
        $backgroundPlaceable = p0;
        $topBadge = p1;
        $badgePlaceable = p2;
        $stackPlaceable = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        p0.getClass();
        h.q(p0, $backgroundPlaceable, 0, 0);
        if (if-eqz($topBadge)) goto L_20;
        h.q(p0, $badgePlaceable, 0, 0);
        h.q(p0, $stackPlaceable, 0, e);
        return;
      L_20:
        h.q(p0, $stackPlaceable, 0, 0);
        h.q(p0, $badgePlaceable, 0, e);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1 extends Lambda {
    final StackComponentStyle $badgeStack;
    final xk4 $stackPlaceable;
    final StackComponentState $stackState;
    final boolean $topBadge;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1(StackComponentStyle p0, StackComponentState p1, boolean p2, xk4 p3) {
        $badgeStack = p0;
        $stackState = p1;
        $topBadge = p2;
        $stackPlaceable = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(v2, 2)) goto L_18;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_14;
      L_14:
        p0.Y();
        return;
      L_18:
        $badgeStack.getBackground();
        p0.e0(-711863226);
        if (if-nez(StackComponentStyle.getBackground(..))) goto L_2e;
      L_2e:
        BackgroundStyleKt.rememberBackgroundStyle(0, p0, 0);
      L_32:
        p0.q(0);
        $badgeStack.getBorder();
        p0.e0(-711860098);
        if (if-nez(StackComponentStyle.getBorder(..))) goto L_45;
      L_45:
        BorderStyleKt.rememberBorderStyle(0, p0, 0);
      L_49:
        p0.q(0);
        $badgeStack.getShadow();
        p0.e0(-711857218);
        if (if-nez(StackComponentStyle.getShadow(..))) goto L_5c;
      L_5c:
        ShadowStyleKt.rememberShadowStyle(0, p0, 0);
      L_60:
        p0.q(0);
        $badgeStack.getShape();
        StackComponentStyle.getShape(..).getCornerRadiuses();
        if (if-eqz(v9)) goto L_ce;
        p0.e0(-592528956);
        $badgeStack.getShape();
        ShapeKt.toShape(StackComponentStyle.getShape(..));
        if (if-eqz(v9)) goto L_88;
      L_88:
      L_89:
        if (if-nez(0)) goto L_8c;
      L_8c:
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(a, $stackPlaceable, gp0.j(..));
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(b, $stackPlaceable, gp0.j(..));
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(c, $stackPlaceable, gp0.j(..));
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(d, $stackPlaceable, gp0.j(..));
        new e95(StackComponentViewKt.access$makeAbsolute(..), StackComponentViewKt.access$makeAbsolute(..), StackComponentViewKt.access$makeAbsolute(..), StackComponentViewKt.access$makeAbsolute(..));
      L_c6:
        if (if-eqz(new e95(..))) goto L_c9;
      L_c9:
        p0.q(0);
      L_ce:
        if (if-eqz(new e95(..))) goto L_230;
        p0.e0(-591736751);
        $stackState.getShape();
        StackComponentState.getShape(..).getCornerRadiuses();
        if (if-eqz(StackComponentViewKt.access$makeAbsolute(..))) goto L_132;
        if (if-eqz($topBadge)) goto L_10e;
        d.getTopLeading();
        d.getTopTrailing();
        Shape.getCornerRadiuses(..).getBottomLeading();
        Shape.getCornerRadiuses(..).getBottomTrailing();
        new CornerRadiuses$Dp(CornerRadiuses$Dp.getTopLeading(..), StackComponentViewKt.access$makeAbsolute(..), CornerRadiuses$Dp.getTopTrailing(..), gp0.j(..), CornerRadiuses$Dp.getBottomLeading(..), v16, CornerRadiuses$Dp.getBottomTrailing(..), v18);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ShapeKt.toShape(new Shape$Rectangle(..));
      L_10e:
        Shape.getCornerRadiuses(..).getTopLeading();
        Shape.getCornerRadiuses(..).getTopTrailing();
        d.getBottomLeading();
        d.getBottomTrailing();
        new CornerRadiuses$Dp(CornerRadiuses$Dp.getTopLeading(..), StackComponentViewKt.access$makeAbsolute(..), CornerRadiuses$Dp.getTopTrailing(..), gp0.j(..), CornerRadiuses$Dp.getBottomLeading(..), v16, CornerRadiuses$Dp.getBottomTrailing(..), v18);
        new Shape$Rectangle(new CornerRadiuses$Dp(..));
        ShapeKt.toShape(new Shape$Rectangle(..));
      L_132:
        if (if-eqz(Shape.getCornerRadiuses(..))) goto L_22c;
        $stackState.getShape();
        ShapeKt.toShape(StackComponentState.getShape(..));
        if (if-eqz(new CornerRadiuses$Dp(..))) goto L_147;
      L_147:
      L_148:
        if (if-nez(new e95(..))) goto L_14c;
      L_14c:
        if (if-eqz($topBadge)) goto L_18f;
        p0.e0(0xFF59F141);
        d.getTopLeading();
        v27.d(CornerRadiuses$Dp.getTopLeading(..));
        d.getTopTrailing();
        v27.d(d);
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(c, $stackPlaceable, gp0.j(..));
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(d, $stackPlaceable, gp0.j(..));
        new e95(v27.d(..), v27.d(..), StackComponentViewKt.access$makeAbsolute(..), StackComponentViewKt.access$makeAbsolute(..));
        p0.q(0);
      L_18f:
        p0.e0(0xFF66BF24);
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(a, $stackPlaceable, gp0.j(..));
        p0.j(m.h);
        StackComponentViewKt.access$makeAbsolute(b, $stackPlaceable, gp0.j(..));
        CornerRadiuses$Dp.getBottomTrailing();
        v27.d($stackPlaceable);
        CornerRadiuses$Dp.getBottomLeading();
        v27.d(v27.d(..));
        new e95(StackComponentViewKt.access$makeAbsolute(..), StackComponentViewKt.access$makeAbsolute(..), v27.d(..), v27.d(..));
        p0.q(0);
      L_1cb:
        if (if-eqz(new e95(..))) goto L_1ce;
      L_1ce:
        p0.q(0);
      L_1d1:
        p0.e0(-711725787);
        p0.f($badgeStack);
        p0.f(BackgroundStyleKt.rememberBackgroundStyle(..));
        p0.f(BorderStyleKt.rememberBorderStyle(..));
        p0.f(ShadowStyleKt.rememberShadowStyle(..));
        p0.Q();
        if (if-nez(gp0.f(..))) goto L_1f8;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_21d;
      L_1f8:
        $badgeStack.getMargin();
        qa7.P(xu3.d, StackComponentStyle.getMargin(..));
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1(new e95(..));
        ModifierExtensionsKt.applyIfNotNull(qa7.P(..), BackgroundStyleKt.rememberBackgroundStyle(..), new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1(..));
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), new e95(..), StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2.INSTANCE);
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3($badgeStack);
        ModifierExtensionsKt.applyIfNotNull(ModifierExtensionsKt.applyIfNotNull(..), BorderStyleKt.rememberBorderStyle(..), new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3(..));
        p0.o0(ModifierExtensionsKt.applyIfNotNull(..));
      L_21d:
        p0.q(0);
        b.c.then(ModifierExtensionsKt.applyIfNotNull(..));
        x40.a(av3.then(..), p0, 0);
        return;
      L_22c:
        ra0.d();
        return;
      L_230:
        xp5.r(-712373002, p0, 0);
        throw xp5.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1 extends Lambda {
    final ek5 $backgroundShape;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1(ek5 p0) {
        $backgroundShape = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BackgroundStyle p1) {
        p0.getClass();
        p1.getClass();
        BackgroundKt.background(p0, p1, $backgroundShape);
        return BackgroundKt.background(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1.invoke(p0, p1);
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2 extends Lambda {
    public static final StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2 INSTANCE;

    static <clinit>() {
        new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2();
        INSTANCE = new StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2(..);
        return;
    }

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2() {
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, ek5 p1) {
        p0.getClass();
        p1.getClass();
        nx3.w(p0, p1);
        return nx3.w(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2.invoke(p0, p1);
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3 extends Lambda {
    final StackComponentStyle $badgeStack;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3(StackComponentStyle p0) {
        $badgeStack = p0;
        new Lambda(2);
        return;
    }

    public final av3 invoke(av3 p0, BorderStyle p1) {
        p0.getClass();
        p1.getClass();
        $badgeStack.getShape();
        ShapeKt.toShape(StackComponentStyle.getShape(..));
        BorderKt.border(p0, p1, ShapeKt.toShape(..));
        return BorderKt.border(..);
    }

    public Object invoke(Object p0, Object p1) {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3.invoke(p0, p1);
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$backgroundMeasurable$1$backgroundModifier$1$3.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1 extends Lambda {
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1(StackComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3) {
        $badgeStack = p0;
        $state = p1;
        $clickHandler = p2;
        $componentInteractionTracker = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$badgeMeasurable$1.invoke(p0, Number.intValue(..));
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
        $badgeStack.getSize();
        StackComponentStyle.getSize(..).getHeight();
        new Size(SizeConstraint$Fill.INSTANCE, Size.getHeight(..));
        new gd4(0, 0, 0, 0);
        StackComponentStyle.copy-h6c5tkY$default($badgeStack, 0, 0, 0, new Size(..), 0, 0, 0, new gd4(..), 0, 0, 0, 0, 0, 0, 0);
        StackComponentViewKt.StackComponentView(StackComponentStyle.copy-h6c5tkY$default(..), $state, $clickHandler, 0, 0, 0, 0, 0, $componentInteractionTracker, p0, 0, 248);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1 extends Lambda {
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final Function0 $onStackClick;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1(StackComponentState p0, PaywallState$Loaded$Components p1, Function2 p2, PaywallComponentInteractionTracker p3, float p4, Function0 p5, boolean p6, ay3 p7) {
        $stackState = p0;
        $state = p1;
        $clickHandler = p2;
        $componentInteractionTracker = p3;
        $contentAlpha = p4;
        $onStackClick = p5;
        $enabled = p6;
        $interactionSource = p7;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$2$1$stackMeasurable$1.invoke(p0, Number.intValue(..));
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
        StackComponentViewKt.access$MainStackComponent($stackState, $state, $clickHandler, $componentInteractionTracker, $contentAlpha, 0, $onStackClick, $enabled, $interactionSource, 0, 0, 0, p0, 0, 6, 2592);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3 extends Lambda {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final Function0 $onStackClick;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;
    final boolean $topBadge;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, boolean p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, int p11, int p12, int p13) {
        $stackState = p0;
        $state = p1;
        $badgeStack = p2;
        $topBadge = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        $contentAlpha = p6;
        $modifier = p7;
        $onStackClick = p8;
        $enabled = p9;
        $interactionSource = p10;
        $$changed = p11;
        $$changed1 = p12;
        $$default = p13;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ec4.S($$changed1);
        StackComponentViewKt.access$StackWithLongEdgeToEdgeBadge($stackState, $state, $badgeStack, $topBadge, $clickHandler, $componentInteractionTracker, $contentAlpha, $modifier, $onStackClick, $enabled, $interactionSource, p0, ec4.S(..), ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1 extends Lambda {
    final StackComponentState $stackState;

    public StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1(StackComponentState p0) {
        $stackState = p0;
        new Lambda(0);
        return;
    }

    public final ek5 invoke() {
        $stackState.getShape();
        ShapeKt.toShape(StackComponentState.getShape(..));
        return ShapeKt.toShape(..);
    }

    public Object invoke() {
        StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1.invoke();
        return StackComponentViewKt$StackWithLongEdgeToEdgeBadge$composeShape$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithOverlaidBadge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithOverlaidBadge$2 extends Lambda {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final TwoDimensionalAlignment $alignment;
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final Function0 $onStackClick;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$StackWithOverlaidBadge$2(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, int p11, int p12, int p13) {
        $stackState = p0;
        $state = p1;
        $badgeStack = p2;
        $alignment = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        $contentAlpha = p6;
        $modifier = p7;
        $onStackClick = p8;
        $enabled = p9;
        $interactionSource = p10;
        $$changed = p11;
        $$changed1 = p12;
        $$default = p13;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithOverlaidBadge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ec4.S($$changed1);
        StackComponentViewKt.access$StackWithOverlaidBadge($stackState, $state, $badgeStack, $alignment, $clickHandler, $componentInteractionTracker, $contentAlpha, $modifier, $onStackClick, $enabled, $interactionSource, p0, ec4.S(..), ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1 extends Lambda {
    final CornerRadiuses $adjustedCornerRadiuses;
    final TwoDimensionalAlignment $alignment;
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1(StackComponentStyle p0, CornerRadiuses p1, TwoDimensionalAlignment p2, PaywallState$Loaded$Components p3, Function2 p4, PaywallComponentInteractionTracker p5) {
        $badgeStack = p0;
        $adjustedCornerRadiuses = p1;
        $alignment = p2;
        $state = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        StackComponentViewKt$StackWithShortEdgeToEdgeBadge$1.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(a50 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v2)) goto L_1b;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_17;
      L_17:
      L_18:
      L_1b:
      L_1d:
        if (if-ne(p2, 18)) goto L_32;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_2e;
      L_2e:
        p1.Y();
        return;
      L_32:
        new Shape$Rectangle($adjustedCornerRadiuses);
        StackComponentStyle.copy-h6c5tkY$default($badgeStack, 0, 0, 0, 0, 0, 0, 0, 0, new Shape$Rectangle(..), 0, 0, 0, 0, 0, 0);
        AlignmentKt.toAlignment($alignment);
        p0.a(xu3.d, AlignmentKt.toAlignment(..));
        StackComponentViewKt.StackComponentView(StackComponentStyle.copy-h6c5tkY$default(..), $state, $clickHandler, a50.a(..), 0, 0, 0, 0, $componentInteractionTracker, p1, 0, 240);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2 extends Lambda {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final TwoDimensionalAlignment $alignment;
    final StackComponentStyle $badgeStack;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final float $contentAlpha;
    final boolean $enabled;
    final ay3 $interactionSource;
    final av3 $modifier;
    final Function0 $onStackClick;
    final StackComponentState $stackState;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2(StackComponentState p0, PaywallState$Loaded$Components p1, StackComponentStyle p2, TwoDimensionalAlignment p3, Function2 p4, PaywallComponentInteractionTracker p5, float p6, av3 p7, Function0 p8, boolean p9, ay3 p10, int p11, int p12, int p13) {
        $stackState = p0;
        $state = p1;
        $badgeStack = p2;
        $alignment = p3;
        $clickHandler = p4;
        $componentInteractionTracker = p5;
        $contentAlpha = p6;
        $modifier = p7;
        $onStackClick = p8;
        $enabled = p9;
        $interactionSource = p10;
        $$changed = p11;
        $$changed1 = p12;
        $$default = p13;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        StackComponentViewKt$StackWithShortEdgeToEdgeBadge$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        ec4.S($$changed1);
        StackComponentViewKt.access$StackWithShortEdgeToEdgeBadge($stackState, $state, $badgeStack, $alignment, $clickHandler, $componentInteractionTracker, $contentAlpha, $modifier, $onStackClick, $enabled, $interactionSource, p0, ec4.S(..), ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$headerOrInsetsTopPadding$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$headerOrInsetsTopPadding$1 extends Lambda {
    final int $fallbackInsetPx;
    final PaywallState$Loaded$Components $state;

    public StackComponentViewKt$headerOrInsetsTopPadding$1(PaywallState$Loaded$Components p0, int p1) {
        $state = p0;
        $fallbackInsetPx = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        StackComponentViewKt$headerOrInsetsTopPadding$1.invoke-3p2s80s(p0, p1, a, v1);
        return StackComponentViewKt$headerOrInsetsTopPadding$1.invoke-3p2s80s(..);
    }

    public final rn3 invoke-3p2s80s(sn3 p0, nn3 p1, long p2) {
        p0.getClass();
        p1.getClass();
        $state.getHeaderHeightPx();
        if (if-lez(PaywallState$Loaded$Components.getHeaderHeightPx(..))) goto L_15;
        $state.getHeaderHeightPx();
      L_15:
      L_17:
        ht0.j(0, PaywallState$Loaded$Components.getHeaderHeightPx(..), 1, p2, v7);
        p1.P(ht0.j(..), v7);
        new StackComponentViewKt$headerOrInsetsTopPadding$1$1(nn3.P(..), $fallbackInsetPx);
        sn3.j0(p0, d, e, new StackComponentViewKt$headerOrInsetsTopPadding$1$1(..));
        return sn3.j0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt$headerOrInsetsTopPadding$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class StackComponentViewKt$headerOrInsetsTopPadding$1$1 extends Lambda {
    final xk4 $placeable;
    final int $topPad;

    public StackComponentViewKt$headerOrInsetsTopPadding$1$1(xk4 p0, int p1) {
        $placeable = p0;
        $topPad = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        StackComponentViewKt$headerOrInsetsTopPadding$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(h p0) {
        p0.getClass();
        h.q(p0, $placeable, 0, $topPad);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1 extends Lambda {
    final Dimension$Vertical $dimension;
    final u52 $fillSpaceSpacer;
    final VerticalStackScopeImpl $scope;

    public VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1(VerticalStackScopeImpl p0, Dimension$Vertical p1, u52 p2) {
        $scope = p0;
        $dimension = p1;
        $fillSpaceSpacer = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VerticalStackKt$VerticalStack$1$edgeSpacerIfNeeded$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        if (if-ne(p1, 2)) goto L_13;
        p0.F();
        if (if-nez(gp0.F(..))) goto L_f;
      L_f:
        p0.Y();
        return;
      L_13:
        $scope.getShouldApplyFillSpacers();
        if (if-eqz(VerticalStackScopeImpl.getShouldApplyFillSpacers(..))) goto L_40;
        $dimension.getDistribution();
        if (if-eq(Dimension$Vertical.getDistribution(..), FlexDistribution.SPACE_AROUND)) goto L_2f;
        $dimension.getDistribution();
        if (if-ne(Dimension$Vertical.getDistribution(..), FlexDistribution.SPACE_EVENLY)) goto L_40;
      L_2f:
        Float.valueOf(1.0f);
        Integer.valueOf(54);
        $fillSpaceSpacer.invoke(Float.valueOf(..), p0, Integer.valueOf(..));
      L_40:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1 extends Lambda {
    final rl0 $this_Column;

    public VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1(rl0 p0) {
        $this_Column = p0;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p0.floatValue();
        p2.intValue();
        VerticalStackKt$VerticalStack$1$fillSpaceSpacer$1.invoke(Number.floatValue(..), p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(float p0, yo0 p1, int p2) {
        if (if-nez(v0)) goto L_11;
        p1.c(p0);
        if (if-eqz(gp0.c(..))) goto L_f;
      L_f:
      L_10:
      L_11:
        if (if-ne(p2, 18)) goto L_25;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_21;
      L_21:
        p1.Y();
        return;
      L_25:
        rl0.a($this_Column, xu3.d, p0);
        nf4.b(p1, rl0.a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackKt$VerticalStack$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class VerticalStackKt$VerticalStack$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function1 $content;
    final Dimension$Vertical $dimension;
    final av3 $modifier;
    final Size $size;
    final float $spacing;

    public VerticalStackKt$VerticalStack$2(Size p0, Dimension$Vertical p1, float p2, av3 p3, Function1 p4, int p5, int p6) {
        $size = p0;
        $dimension = p1;
        $spacing = p2;
        $modifier = p3;
        $content = p4;
        $$changed = p5;
        $$default = p6;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        VerticalStackKt$VerticalStack$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        VerticalStackKt.VerticalStack-TN_CM5M($size, $dimension, $spacing, $modifier, $content, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.stack.VerticalStackScopeImpl$items$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.stack;

final class VerticalStackScopeImpl$items$2 extends Lambda {
    final w52 $itemContent;
    final List $items;
    final VerticalStackScopeImpl this$0;

    public VerticalStackScopeImpl$items$2(List p0, w52 p1, VerticalStackScopeImpl p2) {
        $items = p0;
        $itemContent = p1;
        this$0 = p2;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p2.intValue();
        VerticalStackScopeImpl$items$2.invoke(p0, p1, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(rl0 p0, yo0 p1, int p2) {
        p0.getClass();
        if (if-nez(v0)) goto L_14;
        p1.f(p0);
        if (if-eqz(gp0.f(..))) goto L_12;
      L_12:
      L_13:
      L_14:
        if (if-ne(2, 18)) goto L_28;
        p1.F();
        if (if-nez(gp0.F(..))) goto L_24;
      L_24:
        p1.Y();
        return;
      L_28:
        $items.iterator();
      L_34:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b1;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_ac;
        $items.size();
        if (if-ne(0, List.size(..))) goto L_4f;
      L_4f:
      L_50:
        Integer.valueOf(0);
        Integer.valueOf(0);
        $itemContent.invoke(p0, Integer.valueOf(..), Iterator.next(..), p1, Integer.valueOf(..));
        p1.e0(-1867284315);
        VerticalStackScopeImpl.access$getDistribution$p(this$0);
        StackComponentViewKt.getUsesAllAvailableSpace(VerticalStackScopeImpl.access$getDistribution$p(..));
        if (if-eqz(StackComponentViewKt.getUsesAllAvailableSpace(..))) goto L_a5;
        if (if-nez(0)) goto L_a5;
        VerticalStackScopeImpl.access$getSpacing$p(this$0);
        b.h(xu3.d, VerticalStackScopeImpl.access$getSpacing$p(..), 0x7fc00000);
        nf4.b(p1, b.h(..));
        this$0.getShouldApplyFillSpacers();
        if (if-eqz(VerticalStackScopeImpl.getShouldApplyFillSpacers(..))) goto L_a5;
        VerticalStackScopeImpl.access$getFillSpaceSpacer$p(this$0);
        VerticalStackScopeImpl.access$getDistribution$p(this$0);
        if (if-ne(VerticalStackScopeImpl.access$getDistribution$p(..), FlexDistribution.SPACE_AROUND)) goto L_98;
      L_98:
      L_9a:
        Float.valueOf(1.0f);
        Integer.valueOf(0);
        u52.invoke(Float.valueOf(..), p1, Integer.valueOf(..));
      L_a5:
        p1.q(0);
      L_ac:
        b.o();
        throw 0;
      L_b1:
        return;
    }

}

