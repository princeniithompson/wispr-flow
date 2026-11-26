// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.pkg (14 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

public final class PackageComponentState {
    public static final int $stable;
    private final Function0 customVariablesProvider;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final PackageComponentStyle style;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public PackageComponentState(xu6 p0, PackageComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5) {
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
        new PackageComponentState$presentedPartial$2(new Object(..));
        h.e(new PackageComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new PackageComponentState$visible$2(new Object(..));
        h.e(new PackageComponentState$visible$2(..));
        visible$delegate = h.e(..);
        return;
    }

    public PackageComponentState(xu6 p0, PackageComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        new PackageComponentState(p0, p1, p2, p3, p4, PackageComponentState$1.INSTANCE);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(PackageComponentState p0) {
        return customVariablesProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(PackageComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedPackagePartial access$getPresentedPartial(PackageComponentState p0) {
        p0.getPresentedPartial();
        return PackageComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(PackageComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final PackageComponentStyle access$getStyle$p(PackageComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(PackageComponentState p0) {
        p0.getWindowSize();
        return PackageComponentState.getWindowSize(..);
    }

    private final PresentedPackagePartial getPresentedPartial() {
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

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        p0.getClass();
        PackageComponentState.setWindowSize(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

public final class PackageComponentStateKt {
    public static final PackageComponentState rememberUpdatedPackageComponentState(PackageComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-392176557);
        p2.e0(-861985823);
        if (if-le(-861985823, 32)) goto L_25;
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
        new PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1(p1);
        p2.o0(new PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(-861983618);
        if (if-le(-861985823, 32)) goto L_51;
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
        new PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1(p1);
        p2.o0(new PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(-861981242);
        if (if-le(-861985823, 32)) goto L_7c;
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
        new PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1(p1);
        p2.o0(new PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(-861978909);
        if (if-le(-861985823, 32)) goto L_a6;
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
        new PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1(p1);
        p2.o0(new PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1(..));
      L_bc:
        p2.q(0);
        PackageComponentStateKt.rememberUpdatedPackageComponentState(p0, new PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1(..), new PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1(..), new PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1(..), new PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1(..), p2, -861978909);
        p2.q(0);
        return PackageComponentStateKt.rememberUpdatedPackageComponentState(..);
    }

    private static final PackageComponentState rememberUpdatedPackageComponentState(PackageComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, yo0 p5, int p6) {
        p5.e0(-1956826183);
        nf4.j(0, p5);
        a.a();
        p5.e0(-861959940);
        if (if-le(-861959940, 4)) goto L_26;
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
        new PackageComponentState(wu6.a(..), p0, p1, p2, p3, p4);
        p5.o0(new PackageComponentState(..));
      L_45:
        p5.q(0);
        new PackageComponentState(..).update(wu6.a(..));
        p5.q(0);
        return new PackageComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

public final class PackageComponentViewKt {
    public static final void PackageComponentView(PackageComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, yo0 p5, int p6, int p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.g0(1721763196);
        if (if-eqz(1721763196)) goto L_25;
      L_25:
        if (if-nez(1721763196)) goto L_34;
        p5.f(p0);
        if (if-eqz(gp0.f(..))) goto L_31;
      L_31:
      L_32:
      L_34:
      L_35:
        if (if-eqz(v7)) goto L_3e;
      L_3e:
        if (if-nez(v7)) goto L_4d;
        p5.f(p1);
        if (if-eqz(gp0.f(..))) goto L_4a;
      L_4a:
      L_4c:
      L_4d:
        if (if-eqz(16)) goto L_54;
      L_54:
        if (if-nez(16)) goto L_64;
        p5.h(p2);
        if (if-eqz(gp0.h(..))) goto L_61;
      L_61:
      L_63:
      L_64:
        if (if-eqz(128)) goto L_6d;
      L_6a:
      L_6d:
        if (if-nez(p3)) goto L_6a;
        p5.f(p3);
        if (if-eqz(gp0.f(..))) goto L_7c;
      L_7c:
      L_7e:
      L_7f:
        if (if-eqz(1024)) goto L_8b;
      L_8b:
        if (if-nez(v14)) goto L_a3;
        if (if-nez(v14)) goto L_98;
        p5.f(p4);
      L_98:
        p5.h(p4);
      L_9c:
        if (if-eqz(gp0.h(..))) goto L_a0;
      L_a0:
      L_a2:
      L_a3:
        if (if-ne(8192, 9362)) goto L_b9;
        p5.F();
        if (if-nez(gp0.F(..))) goto L_b0;
      L_b0:
        p5.Y();
      L_b9:
        if (if-eqz(128)) goto L_be;
      L_be:
        if (if-eqz(1024)) goto L_c7;
        new p70(8);
      L_c7:
        PackageComponentStateKt.rememberUpdatedPackageComponentState(p0, p1, p5, p0);
        PackageComponentState.getVisible();
        if (if-nez(PackageComponentState.getVisible(..))) goto L_e9;
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1e9;
        new PackageComponentViewKt$PackageComponentView$2(p0, p1, p2, xu3.d, new p70(..), p6, p7);
        d = new PackageComponentViewKt$PackageComponentView$2(..);
        return;
      L_e9:
        p1.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_f7;
        PaywallState$Loaded$Components$SelectedPackageInfo.getUniqueId();
      L_f7:
      L_f8:
        p0.getUniqueId();
        p5.e0(-1617515408);
        p5.f(0);
        p5.f(PackageComponentStyle.getUniqueId(..));
        p5.Q();
        if (if-nez(gp0.f(..))) goto L_119;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_136;
      L_119:
        p1.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_124;
        PaywallState$Loaded$Components$SelectedPackageInfo.getUniqueId();
      L_124:
      L_125:
        p0.getUniqueId();
        Intrinsics.c(0, PackageComponentStyle.getUniqueId(..));
        Boolean.valueOf(Intrinsics.c(..));
        p5.o0(Boolean.valueOf(..));
      L_136:
        Boolean.valueOf(..).booleanValue();
        p5.q(0);
        p0.getStackComponentStyle();
        p5.e0(-1617496077);
        p0.isSelectable();
        if (if-eqz(PackageComponentStyle.isSelectable(..))) goto L_18f;
        p5.e0(-1617494943);
        if (if-eq(57344, 16384)) goto L_169;
        if (if-eqz(57344)) goto L_167;
        p5.h(new PackageComponentViewKt$PackageComponentView$2(..));
        if (if-eqz(gp0.h(..))) goto L_167;
      L_167:
      L_169:
      L_16b:
        if (if-ne(p7, new p70(..))) goto L_170;
      L_170:
      L_171:
        if (if-ne(1024, gp0.u(..))) goto L_177;
      L_177:
      L_178:
        p5.Q();
        if (if-nez(1)) goto L_181;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_189;
      L_181:
        new PackageComponentViewKt$PackageComponentView$3$1(new PackageComponentViewKt$PackageComponentView$2(..), p0, p1);
        p5.o0(new PackageComponentViewKt$PackageComponentView$3$1(..));
      L_189:
        p5.q(0);
      L_18f:
      L_190:
        p5.q(0);
        p5.e0(-1617507471);
        if (if-ne(p7, new p70(..))) goto L_19c;
      L_19c:
      L_19e:
        p5.h(p2);
        p5.Q();
        if (if-nez(gp0.h(..))) goto L_1ac;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_1b5;
      L_1ac:
        new PackageComponentViewKt$PackageComponentView$4$1(p0, p2, 0);
        p5.o0(new PackageComponentViewKt$PackageComponentView$4$1(..));
      L_1b5:
        p5.q(0);
        StackComponentViewKt.StackComponentView(PackageComponentStyle.getStackComponentStyle(..), p1, new PackageComponentViewKt$PackageComponentView$4$1(..), xu3.d, 0, Boolean.booleanValue(..), 0, 0, new PackageComponentViewKt$PackageComponentView$2(..), p5, 0, 192);
      L_1d4:
        p5.u();
        if (if-eqz(gp0.u(..))) goto L_1e9;
        new PackageComponentViewKt$PackageComponentView$5(p0, p1, p2, xu3.d, new PackageComponentViewKt$PackageComponentView$2(..), p6, p7);
        d = new PackageComponentViewKt$PackageComponentView$5(..);
      L_1e9:
        return;
    }

    private static final void PackageComponentView$lambda$0(PaywallComponentInteractionData p0) {
        p0.getClass();
        return;
    }

    public static void a(PaywallComponentInteractionData p0) {
        PackageComponentViewKt.PackageComponentView$lambda$0(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentState$1 extends Lambda {
    public static final PackageComponentState$1 INSTANCE;

    static <clinit>() {
        new PackageComponentState$1();
        INSTANCE = new PackageComponentState$1(..);
        return;
    }

    public PackageComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PackageComponentState$1.invoke();
        return PackageComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentState$presentedPartial$2 extends Lambda {
    final PackageComponentState this$0;

    public PackageComponentState$presentedPartial$2(PackageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedPackagePartial invoke() {
        PackageComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(PackageComponentState.access$getWindowSize(..));
        PackageComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        PackageComponentState.access$getStyle$p(this$0);
        PackageComponentStyle.getOverrides();
        PackageComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        PackageComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        PackageComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        new ConditionContext(0, Function0.invoke(..), 0, 4, 0);
        PresentedPartialKt.buildPresentedPartial(PackageComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        PackageComponentState$presentedPartial$2.invoke();
        return PackageComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentState$visible$2 extends Lambda {
    final PackageComponentState this$0;

    public PackageComponentState$visible$2(PackageComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        PackageComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(PackageComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedPackagePartial.getPartial();
        if (if-eqz(PresentedPackagePartial.getPartial(..))) goto L_19;
        PartialPackageComponent.getVisible();
        if (if-eqz(PartialPackageComponent.getVisible(..))) goto L_19;
        Boolean.booleanValue();
      L_19:
        PackageComponentState.access$getStyle$p(this$0);
        PackageComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(PackageComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        PackageComponentState$visible$2.invoke();
        return PackageComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1.invoke();
        return PackageComponentStateKt$rememberUpdatedPackageComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1(PaywallState$Loaded$Components p0) {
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
        PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1.invoke();
        return PackageComponentStateKt$rememberUpdatedPackageComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1.invoke();
        return PackageComponentStateKt$rememberUpdatedPackageComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1.invoke();
        return PackageComponentStateKt$rememberUpdatedPackageComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentViewKt$PackageComponentView$2 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final PackageComponentStyle $style;

    public PackageComponentViewKt$PackageComponentView$2(PackageComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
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
        PackageComponentViewKt$PackageComponentView$2.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PackageComponentViewKt.PackageComponentView($style, $state, $clickHandler, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentViewKt$PackageComponentView$3$1 extends Lambda {
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final PaywallState$Loaded$Components $state;
    final PackageComponentStyle $style;

    public PackageComponentViewKt$PackageComponentView$3$1(PaywallComponentInteractionTracker p0, PackageComponentStyle p1, PaywallState$Loaded$Components p2) {
        $componentInteractionTracker = p0;
        $style = p1;
        $state = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PackageComponentViewKt$PackageComponentView$3$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $style.getComponentName();
        $style.getRcPackage();
        $state.getSelectedPackageInfo();
        if (if-eqz(PaywallState$Loaded$Components.getSelectedPackageInfo(..))) goto L_1b;
        PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage();
      L_1b:
      L_1c:
        $state.defaultPackageForPackageRowAnalytics();
        PaywallComponentInteractionFactoriesKt.paywallPackageRowSelection(PackageComponentStyle.getComponentName(..), PackageComponentStyle.getRcPackage(..), 0, PaywallState$Loaded$Components.defaultPackageForPackageRowAnalytics(..));
        $componentInteractionTracker.track(PaywallComponentInteractionFactoriesKt.paywallPackageRowSelection(..));
        $style.getUniqueId();
        $state.update(PackageComponentStyle.getUniqueId(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentViewKt$PackageComponentView$4$1 extends SuspendLambda {
    final Function2 $clickHandler;
    final PackageComponentStyle $style;
    Object L$0;
    int label;

    public PackageComponentViewKt$PackageComponentView$4$1(PackageComponentStyle p0, Function2 p1, nv0 p2) {
        $style = p0;
        $clickHandler = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new PackageComponentViewKt$PackageComponentView$4$1($style, $clickHandler, p1);
        L$0 = p0;
        return new PackageComponentViewKt$PackageComponentView$4$1(..);
    }

    public final Object invoke(PaywallAction p0, nv0 p1) {
        PackageComponentViewKt$PackageComponentView$4$1.create(p0, p1);
        PackageComponentViewKt$PackageComponentView$4$1.invokeSuspend(Unit.a);
        return PackageComponentViewKt$PackageComponentView$4$1.invokeSuspend(..);
    }

    public Object invoke(Object p0, Object p1) {
        PackageComponentViewKt$PackageComponentView$4$1.invoke(p0, p1);
        return PackageComponentViewKt$PackageComponentView$4$1.invoke(..);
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
        $style.isSelectable();
        if (if-nez(PackageComponentStyle.isSelectable(..))) goto L_2e;
        label = 1;
        $clickHandler.invoke(L$0, 0);
        if (if-ne(Function2.invoke(..), CoroutineSingletons.d)) goto L_2e;
        return CoroutineSingletons.d;
      L_2e:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$5
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

final class PackageComponentViewKt$PackageComponentView$5 extends Lambda {
    final int $$changed;
    final int $$default;
    final Function2 $clickHandler;
    final PaywallComponentInteractionTracker $componentInteractionTracker;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final PackageComponentStyle $style;

    public PackageComponentViewKt$PackageComponentView$5(PackageComponentStyle p0, PaywallState$Loaded$Components p1, Function2 p2, av3 p3, PaywallComponentInteractionTracker p4, int p5, int p6) {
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
        PackageComponentViewKt$PackageComponentView$5.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        PackageComponentViewKt.PackageComponentView($style, $state, $clickHandler, $modifier, $componentInteractionTracker, p0, ec4.S(..), $$default);
        return;
    }

}

